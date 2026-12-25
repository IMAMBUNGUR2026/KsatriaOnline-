/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

public final class u
extends p {
    private int b;
    public static String a = "";

    public u() {
        Object object;
        try {
            object = ak.a("listServer");
            boolean bl2 = false;
            if (object != null) {
                object = new ByteArrayInputStream((byte[])object);
                object = new DataInputStream((InputStream)object);
                a = ((DataInputStream)object).readUTF();
                byte[] byArray = ak.a("isIndexServer");
                object = byArray;
                if (byArray == null) {
                    bl2 = true;
                }
            } else {
                a = TemMidlet.c(fu.P);
                bl2 = true;
            }
            u.a(a, bl2);
            return;
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void a(bx bx2) {
        bx2.a(0);
        bx2.c(0, 0, fu.X, fu.Y);
    }

    public final void a() {
        ++this.b;
        if (this.b > 60) {
            this.b = 0;
            fu.b.c();
        }
    }

    public static void a(String stringArray, boolean bl2) {
        if (fu.I == 0 || fu.I == 1 || fu.I == 3 || fu.I == 4 || fu.I == 5 || fu.I == 6) {
            return;
        }
        if (fu.I == 2) {
            u.b();
            new eg();
            return;
        }
        if (stringArray == null || stringArray.length() == 0) {
            return;
        }
        if (cd.a) {
            return;
        }
        String[] stringArray2 = stringArray;
        String[] stringArray3 = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream((OutputStream)stringArray3);
        try {
            dataOutputStream.writeUTF((String)stringArray2);
            ak.a("listServer", stringArray3.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {}
        stringArray = o.a(stringArray.trim(), ",");
        dx.b = new String[stringArray.length - 1][2];
        fu.M = new int[stringArray.length - 1];
        fu.N = new int[stringArray.length - 1];
        if (bl2) {
            fu.I = (byte)(stringArray.length - 1);
        }
        int n2 = 0;
        while (n2 < stringArray.length - 1) {
            stringArray3 = o.a(stringArray[n2].trim(), ":");
            dx.b[n2][0] = stringArray3[0];
            dx.b[n2][1] = stringArray3[1];
            fu.M[n2] = Short.parseShort(stringArray3[2]);
            fu.N[n2] = Byte.parseByte(stringArray3[3].trim());
            if (bl2 && fu.N[n2] == 0 && fu.E) {
                fu.I = (byte)n2;
            }
            ++n2;
        }
        fu.E = fu.N[fu.I] == 0;
        u.b();
    }

    public static void b() {
        co.c = "";
        bs.l = 1;
        if (fu.X < 200 || fu.Y < 200) {
            bs.l = (byte)2;
        } else if (fu.B && fu.X < 380 && fu.X > 315 && fu.X < 380) {
            bs.l = (byte)2;
        }
        fu.a(df.aH, null);
        if (!fu.E) {
            new eg();
            bs.m = aq.a("/interface/logoe.png");
        } else {
            new df();
            bs.m = aq.a("/interface/logo.png");
        }
        f.a();
        cd.a();
        ag.b().g();
        fu.a();
        ck.a = null;
        fu.j();
    }
}

