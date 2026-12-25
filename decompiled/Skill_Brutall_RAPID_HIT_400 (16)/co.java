/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

public final class co {
    public static boolean a = false;
    public static boolean b = true;
    public static String c = "";

    public static void a() {
        q.a().a((byte)1, (byte)0, (byte[])null);
        co.a((byte)0, null);
    }

    public static void a(byte by2, byte[] byArray) {
        switch (by2) {
            case 0: {
                if (cn.g == null) break;
                y.a(byArray);
                return;
            }
            case 1: {
                cn.q.b(byArray);
                fu.d.g = true;
                if (fu.E || f.a || cn.q.a <= 0 && cn.q.b <= -5) break;
                cn.N = true;
                fu.j();
                bq.m = false;
                return;
            }
            case 2: {
                cn.q.a(byArray);
                a = true;
                return;
            }
            case 3: {
                int n2;
                if (byArray == null) break;
                Object object = byArray;
                c = "";
                boolean bl2 = false;
                bq.l = object[0] == 1;
                ah.e[0] = object[1];
                ah.e[1] = object[2];
                if (bq.l && cf.J) {
                    bl2 = true;
                    c = String.valueOf(c) + df.cI + "\n  +" + df.gt[0] + ah.e[0] + "%\n  +" + df.gt[1] + ah.e[1] + "%";
                }
                if ((n2 = object[3] == 1 ? 1 : 0) != 0) {
                    bq.q = new be(object[4], object[5], object[6]);
                }
                if (n2 != 0 && cf.J) {
                    if (bl2) {
                        c = String.valueOf(c) + "\n";
                    } else {
                        bl2 = true;
                    }
                    c = String.valueOf(c) + df.dj + "\n  +" + df.gw[0] + ": " + df.gL[0][bq.q.a];
                    c = String.valueOf(c) + "\n  +" + df.gw[1] + ": " + df.gL[1][bq.q.b];
                    c = String.valueOf(c) + "\n  +" + df.gw[2] + ": " + df.gL[2][bq.q.c];
                }
                bq.p = object[7];
                n2 = ah.b;
                if (((byte[])object).length - 7 >= n2) {
                    n2 -= ak.e(n2 - (((byte[])object).length - 7)) + 1;
                }
                int n3 = 0;
                while (n3 < n2) {
                    ah.f[n3][1] = object[n3 + 8];
                    ++n3;
                }
                if (bq.p == 1 && cf.J) {
                    if (bl2) {
                        c = String.valueOf(c) + "\n";
                    }
                    c = String.valueOf(c) + df.ew;
                    n3 = 0;
                    while (n3 < n2) {
                        if (ah.f[n3][1] == 1) {
                            object = (ew)y.a.a(ah.f[n3][2]);
                            c = String.valueOf(c) + "\n  " + object.c;
                        }
                        ++n3;
                    }
                }
                if (c.length() > 0 && b && fu.a == fu.c) {
                    b = false;
                    fu.b(String.valueOf(df.cK) + "\n  " + c, df.cJ);
                }
                return;
            }
            case 4: {
                if (byArray == null) break;
                if (fu.B) {
                    cf.I = byArray[0] == 1;
                    cf.i();
                }
                if (byArray.length <= 1) break;
                cf.J = byArray[1] == 1;
            }
        }
    }

    public static void b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(bq.l ? 1 : 0);
            dataOutputStream.writeByte(ah.e[0]);
            dataOutputStream.writeByte(ah.e[1]);
            dataOutputStream.writeByte(bq.q == null ? 0 : 1);
            if (bq.q == null) {
                dataOutputStream.writeByte(0);
                dataOutputStream.writeByte(0);
                dataOutputStream.writeByte(0);
            } else {
                dataOutputStream.writeByte(bq.q.a);
                dataOutputStream.writeByte(bq.q.b);
                dataOutputStream.writeByte(bq.q.c);
            }
            dataOutputStream.writeByte(bq.p);
            int n2 = 0;
            while (n2 < ah.b) {
                dataOutputStream.writeByte(ah.f[n2][1]);
                ++n2;
            }
            ak.a((byte)3, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void c() {
        byte[] byArray = new byte[2];
        byte[] byArray2 = byArray;
        byArray[0] = (byte)(cf.I ? 1 : 0);
        byArray2[1] = (byte)(cf.J ? 1 : 0);
        try {
            ak.a((byte)4, byArray2);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}

