package mld.format;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.List;

import mld.compile.MldCompilation;
import mld.compile.MldCompiler;
import mld.decode.DecodedTrack;
import mld.decode.MachineDependentEvent;
import mld.decode.NoteEvent;
import mld.decode.ReservedEvent;
import mld.decode.ResourceEvent;
import mld.decode.TrackDecoder;
import mld.decode.TrackEvent;

/** Regression coverage for the immutable format/decode foundation. */
public final class FormatDecodeFoundationAudit {
    private FormatDecodeFoundationAudit() {}
    public static void main(String[] args) throws Exception {
        byte[] source=fixture(); MldDocument document=new MldReader().read(source);
        eq("magic","melo",document.magic); eq("track count",1,document.trackCount); eq("parsed track count",1,document.tracks.size());
        byte[] trailingSource=append(source,new byte[]{0,0,(byte)0xB1,(byte)0x94,0,0,0,1,0x0D,0,0,0x07,(byte)0xD0,(byte)0xFF,(byte)0xD8,(byte)0xFF,(byte)0xE0,0,0x10});
        MldDocument trailingDocument=new MldReader().read(trailingSource);
        eq("trailing bytes ignored",document.topLevelChunks.size(),trailingDocument.topLevelChunks.size()); eq("trailing raw bytes retained",trailingSource.length,trailingDocument.rawLength());
        expectReadFailure("declared size before fixed header",withDeclaredSize(source,4));
        expectReadFailure("declared size beyond physical EOF",withDeclaredSize(source,(source.length-8)+1));
        expectReadFailure("chunk may not cross logical end",withDeclaredSize(source,(source.length-8)-1));
        auditOpaqueCodeChunk(source);
        auditCuePointPlayback();
        eq("first note chunk wins",1,document.noteExtraBytes); eq("info chunk view",4,document.infoChunks().size()); eq("last title text","Second",clean(document.lastInfoText("titl")));
        byte originalMagic=document.copyRawBytes()[0]; source[0]=0; eq("input mutation isolation",originalMagic&0xFF,document.copyRawBytes()[0]&0xFF);
        byte[] rawCopy=document.copyRawBytes(); rawCopy[0]=0; eq("raw copy isolation",originalMagic&0xFF,document.copyRawBytes()[0]&0xFF);
        TopLevelChunk title=document.firstTopLevelChunk("titl"); byte[] titlePayload=title.copyPayload(); int titleByte=titlePayload[0]&0xFF; titlePayload[0]=0; eq("top-level payload isolation",titleByte,title.payloadByte(0));
        TrackChunk trackChunk=document.tracks.get(0); byte[] trackPayload=trackChunk.copyPayload(); int firstTrackByte=trackPayload[0]&0xFF; trackPayload[0]=0x7F; eq("track payload isolation",firstTrackByte,trackChunk.copyPayload()[0]&0xFF);
        DecodedTrack decoded=new TrackDecoder().decode(document,trackChunk); eq("decoded event count",3,decoded.events.size()); eq("resource count",1,decoded.resourceCount); eq("machine count",1,decoded.machineCount); eq("system count",1,decoded.systemCount);
        ResourceEvent resource=require(decoded.events,0,ResourceEvent.class); eq("resource body",0x55,resource.bodyByte(0)); byte[] resourceBody=resource.copyBody(); resourceBody[0]=0; eq("resource body isolation",0x55,resource.bodyByte(0));
        MachineDependentEvent machine=require(decoded.events,1,MachineDependentEvent.class); eq("machine payload length",2,machine.payloadLength()); eq("machine payload prefix",0x71,machine.payloadByte(0)); byte[] machinePayload=machine.copyPayload(); machinePayload[0]=0; eq("machine payload isolation",0x71,machine.payloadByte(0));
        assertNoPublicByteArrays(MldDocument.class,TopLevelChunk.class,TrackChunk.class,ResourceEvent.class,MachineDependentEvent.class,ReservedEvent.class);
        System.out.println("FormatDecodeFoundationAudit: PASS");
    }

    private static void auditCuePointPlayback() throws Exception {
        MldCompilation playback = new MldCompiler().compile(cuePointFixture(11));
        List<DecodedTrack> tracks = playback.getDecodedTracks();
        eq("cue leaves track numbering intact", 3, tracks.size());
        NoteEvent cueNote = require(tracks.get(0).events, 0, NoteEvent.class);
        eq("cue skips earlier configuration and notes", 2, tracks.get(0).events.size());
        eq("cue retains the source event index", 3, cueNote.eventIndex);
        eq("cue starts with the first event's own delta", 3, cueNote.rawTick);
        eq("inactive cue track stays empty", 0, tracks.get(1).events.size());
        eq("zero cue starts at the beginning", 2, tracks.get(2).events.get(0).rawTick);
        eq("only active cue notes are projected to MIDI", 2, playback.getMidiPlan().notes.size());
        eq("only active cue notes are compiled", 2, playback.getNativeProgram().melody.notes.size());
        for (int offset : new int[] {10, 18, 40}) {
            try {
                new MldCompiler().compile(cuePointFixture(offset));
                fail("cue offset " + offset, "expected an invalid cue point");
            } catch (IOException expected) {
                if (!expected.getMessage().contains("Invalid cue point")) throw expected;
            }
        }
    }

    private static byte[] cuePointFixture(int offset) throws Exception {
        ByteArrayOutputStream chunks = new ByteArrayOutputStream();
        DataOutputStream out = new DataOutputStream(chunks);
        ByteArrayOutputStream cue = new ByteArrayOutputStream();
        DataOutputStream offsets = new DataOutputStream(cue);
        offsets.writeInt(offset);
        offsets.writeInt(-1);
        offsets.writeInt(0);
        writeBe16Chunk(out, "cuep", cue.toByteArray());
        writeBe32Chunk(out, "trac", new byte[] {
                0, (byte)0xFF, (byte)0xC3, 70,
                30, 5, 10,
                0, (byte)0xFF, (byte)0xDC, 1,
                3, 9, 6,
                6, (byte)0xFF, (byte)0xDF, 0
        });
        writeBe32Chunk(out, "trac", new byte[] {0, 20, 3, 3, (byte)0xFF, (byte)0xDF, 0});
        writeBe32Chunk(out, "trac", new byte[] {2, 15, 2, 2, (byte)0xFF, (byte)0xDF, 0});
        ByteArrayOutputStream file = new ByteArrayOutputStream();
        DataOutputStream data = new DataOutputStream(file);
        data.writeBytes("melo");
        data.writeInt(chunks.size() + 5);
        data.writeShort(21);
        data.write(new byte[] {1, 1, 3});
        chunks.writeTo(data);
        return file.toByteArray();
    }

    private static void auditOpaqueCodeChunk(byte[] source) throws IOException {
        int trackOffset = new MldReader().read(source).tracks.get(0).offset;
        byte[] chunk = {'c', 'o', 'd', 'e', 0, 4, 0, 0, (byte)0xFD, (byte)0xE9};
        byte[] framed = new byte[source.length + chunk.length];
        System.arraycopy(source, 0, framed, 0, trackOffset);
        System.arraycopy(chunk, 0, framed, trackOffset, chunk.length);
        System.arraycopy(source, trackOffset, framed, trackOffset + chunk.length, source.length - trackOffset);
        framed = withDeclaredSize(framed, framed.length - 8);

        MldDocument document = new MldReader().read(framed);
        TopLevelChunk code = document.firstTopLevelChunk("code");
        eq("code stays binary", null, code.decodedText);
        eq("code retains payload size", 4, code.payloadLength());
        eq("code retains binary byte", 0xFD, code.payloadByte(2));
        TrackChunk track = document.tracks.get(0);
        eq("track follows code payload", trackOffset + chunk.length, track.offset);
        eq("track still decodes", 3, new TrackDecoder().decode(document, track).events.size());
    }
    private static byte[] fixture() throws Exception { ByteArrayOutputStream chunks=new ByteArrayOutputStream(); DataOutputStream out=new DataOutputStream(chunks); writeBe16Chunk(out,"titl","First".getBytes(StandardCharsets.US_ASCII)); writeBe16Chunk(out,"titl","Second".getBytes(StandardCharsets.US_ASCII)); writeBe16Chunk(out,"note",new byte[]{0,1}); writeBe16Chunk(out,"note",new byte[]{0,2}); writeBe16Chunk(out,"cuep",new byte[]{0,0,0,0}); writeBe32Chunk(out,"trac",new byte[]{0,0x7F,(byte)0x80,0x55,0,(byte)0xFF,(byte)0xFF,0,2,0x71,(byte)0x84,0,(byte)0xFF,(byte)0xDF,0}); out.flush(); byte[] cb=chunks.toByteArray(); ByteArrayOutputStream fb=new ByteArrayOutputStream(); DataOutputStream f=new DataOutputStream(fb); f.writeBytes("melo"); f.writeInt(5+cb.length); f.writeShort(0); f.writeByte(1); f.writeByte(1); f.writeByte(1); f.write(cb); f.flush(); return fb.toByteArray(); }
    private static byte[] append(byte[] source,byte[] trailing){byte[] result=new byte[source.length+trailing.length];System.arraycopy(source,0,result,0,source.length);System.arraycopy(trailing,0,result,source.length,trailing.length);return result;}
    private static byte[] withDeclaredSize(byte[] source,int size){byte[] result=source.clone();result[4]=(byte)(size>>>24);result[5]=(byte)(size>>>16);result[6]=(byte)(size>>>8);result[7]=(byte)size;return result;}
    private static void expectReadFailure(String label,byte[] source)throws Exception{try{new MldReader().read(source);fail(label,"expected IOException");}catch(IOException expected){}}
    private static void writeBe16Chunk(DataOutputStream out,String id,byte[] payload)throws Exception{out.writeBytes(id);out.writeShort(payload.length);out.write(payload);} private static void writeBe32Chunk(DataOutputStream out,String id,byte[] payload)throws Exception{out.writeBytes(id);out.writeInt(payload.length);out.write(payload);}
    private static String clean(String value){return value==null?null:value.replace("\u0000","").trim();}
    private static <T extends TrackEvent> T require(List<TrackEvent> events,int index,Class<T> type){TrackEvent event=events.get(index);if(!type.isInstance(event))fail("event type","expected "+type.getSimpleName()+" at "+index+", got "+event.getClass().getSimpleName());return type.cast(event);}
    private static void assertNoPublicByteArrays(Class<?>... types){for(Class<?> type:types)for(Field field:type.getFields())if(field.getType()==byte[].class&&Modifier.isPublic(field.getModifiers()))fail("byte-array boundary",type.getName()+"."+field.getName()+" is public");}
    private static void eq(String label,int expected,int actual){if(expected!=actual)fail(label,"expected "+expected+", got "+actual);} private static void eq(String label,String expected,String actual){if(expected==null?actual!=null:!expected.equals(actual))fail(label,"expected "+expected+", got "+actual);} private static void fail(String label,String detail){throw new AssertionError(label+": "+detail);}
}
