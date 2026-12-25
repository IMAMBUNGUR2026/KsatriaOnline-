/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;

public final class di
implements Runnable {
    public static et a = new et("SaveImageRMS vecSaveImage");
    private static et b = new et("SaveImageRMS vecSaveCharPart");

    public final void run() {
        while (true) {
            Object object;
            boolean bl2 = false;
            while (b.c() > 0) {
                bl2 = true;
                object = (cw)b.a(0);
                try {
                    ak.a("img_data_char_" + 0 + "_" + 0, ((cw)object).a().toByteArray());
                }
                catch (Exception exception) {
                    // empty catch block
                }
                b.b(0);
            }
            if (bl2) {
                object = new ByteArrayOutputStream();
                DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)object);
                try {
                    dataOutputStream.writeShort(fu.J);
                    ak.a("isIndexPart", ((ByteArrayOutputStream)object).toByteArray());
                    dataOutputStream.close();
                }
                catch (Exception exception) {}
            }
            if (a.c() <= 0) break;
            try {
                object = (an)a.a(0);
                bk.a(((an)object).b, ((an)object).a);
                a.b(0);
            }
            catch (Exception exception) {}
        }
    }

    public final void a() {
        new Thread(this).start();
    }
}

