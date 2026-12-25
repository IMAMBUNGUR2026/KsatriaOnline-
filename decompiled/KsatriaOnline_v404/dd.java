/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public class dd
extends de {
    int a;
    public static String b = "";
    public static boolean c = false;

    public dd() {
        try {
            byte[] byArray = ez.a("listServer");
            boolean bl2 = false;
            if (byArray != null) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                b = dataInputStream.readUTF();
                byte[] byArray2 = ez.a("isIndexServer");
                if (byArray2 == null) {
                    bl2 = true;
                }
            } else {
                b = TemMidlet.connectHTTP(eq.W);
                bl2 = true;
            }
            dd.a(b, bl2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void b(n n2) {
        n2.a(0);
        n2.c(0, 0, eq.ae, eq.af, false);
    }

    public void b() {
    }

    public void h() {
        ++this.a;
        if (this.a > 60) {
            this.a = 0;
            eq.d.a();
        }
    }

    public static void a(String string, boolean bl2) {
        if (eq.P == 0 || eq.P == 1 || eq.P == 3 || eq.P == 4 || eq.P == 5 || eq.P == 6) {
            return;
        }
        if (eq.P == 2) {
            dd.f();
            eq.r = new fr();
            return;
        }
        if (string == null || string.length() == 0) {
            return;
        }
        if (b.a) {
            return;
        }
        dd.a(string);
        String[] stringArray = m.a(string.trim(), ",");
        boolean bl3 = eq.L;
        s.c = new String[stringArray.length - 1][2];
        eq.T = new int[stringArray.length - 1];
        eq.U = new int[stringArray.length - 1];
        if (bl2) {
            eq.P = (byte)(stringArray.length - 1);
        }
        for (int i2 = 0; i2 < stringArray.length - 1; ++i2) {
            String[] stringArray2 = m.a(stringArray[i2].trim(), ":");
            s.c[i2][0] = stringArray2[0];
            s.c[i2][1] = stringArray2[1];
            eq.T[i2] = Short.parseShort(stringArray2[2]);
            eq.U[i2] = Byte.parseByte(stringArray2[3].trim());
            if (!bl2 || eq.U[i2] != TemMidlet.langServer || !eq.L) continue;
            eq.P = (byte)i2;
        }
        eq.L = eq.U[eq.P] == 0;
        dd.f();
    }

    public static void f() {
        bl.h = "";
        dc.r = 1;
        if (eq.ae < 200 || eq.af < 200) {
            dc.r = (byte)2;
        } else if (eq.I && eq.ae < 380 && eq.ae > 315 && eq.ae < 380) {
            dc.r = (byte)2;
        }
        eq.a(fq.aQ, null);
        if (!eq.L) {
            eq.r = new fr();
            dc.t = s.k ? p.c("/interface/logoeip.png") : p.c("/interface/logoe.png");
        } else {
            eq.r = new fq();
            dc.t = s.k ? p.c("/interface/logoip.png") : p.c("/interface/logo.png");
        }
        a.a();
        b.a();
        da.b().f();
        eq.a();
        dm.l = null;
        eq.l();
    }

    public static void a(String string) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeUTF(string);
            ez.a("listServer", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

