/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

public class bl {
    public static final byte a = 0;
    public static final byte b = 1;
    public static final byte c = 2;
    public static final byte d = 3;
    public static final byte e = 4;
    public static boolean f = false;
    public static boolean g = true;
    public static String h = "";

    public static void a() {
        gq.a().a((byte)1, (byte)0, (byte[])null);
        bl.a((byte)0, null);
    }

    public static void a(byte by2, byte[] byArray) {
        switch (by2) {
            case 0: {
                if (cx.g == null) break;
                em.a(byArray);
                break;
            }
            case 1: {
                cx.s.b(byArray);
                eq.f.c = true;
                if (eq.L || a.a || cx.s.a <= 0 && cx.s.b <= -5) break;
                cx.aa = true;
                eq.l();
                cl.m = false;
                break;
            }
            case 2: {
                cx.s.a(byArray);
                f = true;
                break;
            }
            case 3: {
                if (byArray == null) break;
                bl.a(byArray);
                break;
            }
            case 4: {
                if (byArray == null) break;
                if (eq.I) {
                    dg.ax = byArray[0] == 1;
                    dg.m();
                }
                if (byArray.length <= 1) break;
                dg.ay = byArray[1] == 1;
            }
        }
    }

    public static void a(byte[] byArray) {
        int n2;
        boolean bl2;
        h = "";
        boolean bl3 = false;
        cl.l = byArray[0] == 1;
        dy.ag[0] = byArray[1];
        dy.ag[1] = byArray[2];
        if (cl.l && dg.ay) {
            bl3 = true;
            h = h + fq.dp + "\n  +" + fq.hy[0] + dy.ag[0] + "%\n  +" + fq.hy[1] + dy.ag[1] + "%";
        }
        boolean bl4 = bl2 = byArray[3] == 1;
        if (bl2) {
            cl.r = new ak(byArray[4], byArray[5], byArray[6]);
        }
        if (bl2 && dg.ay) {
            if (bl3) {
                h = h + "\n";
            } else {
                bl3 = true;
            }
            h = h + fq.dS + "\n  +" + fq.hB[0] + ": " + fq.hR[0][cl.r.a];
            h = h + "\n  +" + fq.hB[1] + ": " + fq.hR[1][cl.r.b];
            h = h + "\n  +" + fq.hB[2] + ": " + fq.hR[2][cl.r.c];
        }
        cl.q = byArray[7];
        int n3 = dy.r;
        if (byArray.length - 7 >= n3) {
            n3 -= ez.f(n3 - (byArray.length - 7)) + 1;
        }
        for (n2 = 0; n2 < n3; ++n2) {
            dy.ap[n2][1] = byArray[8 + n2];
        }
        if (cl.q == 1 && dg.ay) {
            if (bl3) {
                h = h + "\n";
            } else {
                bl3 = true;
            }
            h = h + fq.fr;
            for (n2 = 0; n2 < n3; ++n2) {
                if (dy.ap[n2][1] != 1) continue;
                gb gb2 = (gb)em.bd.a(dy.ap[n2][2]);
                h = h + "\n  " + gb2.c;
            }
        }
        if (h.length() > 0 && g && eq.b == eq.e) {
            g = false;
            eq.b(fq.dr + "\n  " + h, fq.dq);
        }
    }

    public static void b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(cl.l ? 1 : 0);
            dataOutputStream.writeByte(dy.ag[0]);
            dataOutputStream.writeByte(dy.ag[1]);
            dataOutputStream.writeByte(cl.r == null ? 0 : 1);
            if (cl.r == null) {
                dataOutputStream.writeByte(0);
                dataOutputStream.writeByte(0);
                dataOutputStream.writeByte(0);
            } else {
                dataOutputStream.writeByte(cl.r.a);
                dataOutputStream.writeByte(cl.r.b);
                dataOutputStream.writeByte(cl.r.c);
            }
            dataOutputStream.writeByte(cl.q);
            for (int i2 = 0; i2 < dy.r; ++i2) {
                dataOutputStream.writeByte(dy.ap[i2][1]);
            }
            ez.a((byte)3, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static void c() {
        byte[] byArray = new byte[]{(byte)(dg.ax ? 1 : 0), (byte)(dg.ay ? 1 : 0)};
        try {
            ez.a((byte)4, byArray);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

