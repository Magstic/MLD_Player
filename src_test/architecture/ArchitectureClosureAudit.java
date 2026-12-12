package architecture;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

/** Checks dependency direction across production packages and the Swing UI. */
public final class ArchitectureClosureAudit {
    private static final Pattern PACKAGE = Pattern.compile("(?m)^\\s*package\\s+([\\w.]+);");
    private static final Pattern IMPORT = Pattern.compile("(?m)^\\s*import\\s+(?:static\\s+)?([\\w.]+\\*?);");
    private static final Set<String> SWING = set("java", "java.awt", "javax.swing", "export", "playback");

    private ArchitectureClosureAudit() {
    }

    public static void main(String[] args) throws Exception {
        Path sourceRoot = Paths.get(System.getProperty("mld.audit.sourceDir", "src"));
        Map<String, Set<String>> allowed = new HashMap<String, Set<String>>();
        allowed.put("mld.format", set("java"));
        allowed.put("mld.decode", set("java", "mld.format"));
        allowed.put("mld.semantic", set("java", "mld.decode", "mld.format"));
        allowed.put("mld.compile", set("java", "midi", "mld.decode", "mld.format", "mld.semantic"));
        allowed.put("mld.api", set("java", "javax.sound.midi", "audio", "midi", "mld.compile", "mld.semantic"));
        allowed.put("midi", set("java", "javax.sound.midi", "mld.semantic"));
        allowed.put("audio", set("java", "mld.semantic"));
        allowed.put("normalize", set("java", "mld.decode"));
        allowed.put("playback", set(
                "java", "javax.sound.midi", "javax.sound.sampled", "audio", "midi", "mld.semantic"));
        allowed.put("export", set(
                "java", "javax.sound.midi", "javax.sound.sampled", "audio", "midi", "mld.compile",
                "mld.format", "mld.semantic"));
        allowed.put("main", set(
                "java", "javax.swing", "java.awt", "audio", "export", "midi",
                "mld.compile", "mld.decode", "mld.format", "mld.semantic", "normalize", "playback"));

        try (Stream<Path> paths = Files.walk(sourceRoot)) {
            Iterator<Path> sources = paths.filter(path -> path.toString().endsWith(".java")).iterator();
            if (!sources.hasNext()) throw new AssertionError("No production sources under " + sourceRoot);
            while (sources.hasNext()) {
                auditDependencies(sources.next(), allowed);
            }
        }
        System.out.println("ArchitectureClosureAudit: PASS");
    }

    private static void auditDependencies(Path source, Map<String, Set<String>> allowed) throws IOException {
        String text = new String(Files.readAllBytes(source), StandardCharsets.UTF_8);
        Matcher declaration = PACKAGE.matcher(text);
        if (!declaration.find()) throw new AssertionError("Missing package in " + source);
        String area = declaration.group(1);
        Set<String> prefixes = allowed.get(area);
        if (prefixes == null) throw new AssertionError("Unclassified production package: " + area);

        Set<String> imports = new HashSet<String>();
        Matcher matcher = IMPORT.matcher(text);
        while (matcher.find()) {
            String name = matcher.group(1);
            imports.add(name);
            if (area.equals("main") && (name.startsWith("javax.swing.") || name.startsWith("java.awt."))) {
                prefixes = SWING;
            }
        }
        for (String name : imports) {
            if ((name.startsWith("java.awt.") && !prefixes.contains("java.awt"))
                    || !matchesAny(name, prefixes)) {
                throw new AssertionError("Forbidden dependency in " + source + ": " + name);
            }
        }
    }

    private static boolean matchesAny(String imported, Set<String> prefixes) {
        for (String prefix : prefixes) {
            if (imported.equals(prefix) || imported.startsWith(prefix + ".")) {
                return true;
            }
        }
        return false;
    }

    private static Set<String> set(String... values) {
        return new HashSet<String>(Arrays.asList(values));
    }
}
