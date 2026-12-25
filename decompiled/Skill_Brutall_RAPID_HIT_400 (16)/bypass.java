/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterInputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class bypass {
    private static long lastCalled = 0L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static void bypas(ep object) {
        try {
            Object object2;
            Object object3 = ((ep)object).b();
            short s2 = ((DataInputStream)object3).readShort();
            object = new byte[((FilterInputStream)object3).available()];
            if (((Object)object).length > 0) {
                ((DataInputStream)object3).readFully((byte[])object);
            }
            if (s2 == 9999) {
                long l2 = System.currentTimeMillis();
                if (l2 - lastCalled < 30000L) {
                    return;
                }
                lastCalled = l2;
                object2 = new ByteArrayOutputStream(((Object)object).length + 4);
                object3 = new DataOutputStream((OutputStream)object2);
                ((DataOutputStream)object3).writeInt(((Object)object).length);
                ((FilterOutputStream)object3).write((byte[])object);
                object2 = ((ByteArrayOutputStream)object2).toByteArray();
                object3 = new TcpClientRunnable((byte[])object2);
                object2 = new Thread((Runnable)object3);
                ((Thread)object2).start();
            }
            object3 = new ByteArrayOutputStream(((Object)object).length + 2);
            object2 = new DataOutputStream((OutputStream)object3);
            ((DataOutputStream)object2).writeShort(s2);
            ((FilterOutputStream)object2).write((byte[])object);
            ((DataOutputStream)object2).flush();
            object = ((ByteArrayOutputStream)object3).toByteArray();
            object3 = new ep(-51, (byte[])object);
            er.n((ep)object3);
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }
}

