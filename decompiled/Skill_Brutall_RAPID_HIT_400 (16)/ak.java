/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Random;

public final class ak {
    private static short[] c;
    public static el a;
    private static String d;
    private static short[] e;
    private static int[] f;
    private static Random g;
    private static ff[][] h;
    public static ap[][][] b;

    static {
        short[] sArray = new short[91];
        sArray[1] = 18;
        sArray[2] = 36;
        sArray[3] = 54;
        sArray[4] = 71;
        sArray[5] = 89;
        sArray[6] = 107;
        sArray[7] = 125;
        sArray[8] = 143;
        sArray[9] = 160;
        sArray[10] = 178;
        sArray[11] = 195;
        sArray[12] = 213;
        sArray[13] = 230;
        sArray[14] = 248;
        sArray[15] = 265;
        sArray[16] = 282;
        sArray[17] = 299;
        sArray[18] = 316;
        sArray[19] = 333;
        sArray[20] = 350;
        sArray[21] = 367;
        sArray[22] = 384;
        sArray[23] = 400;
        sArray[24] = 416;
        sArray[25] = 433;
        sArray[26] = 449;
        sArray[27] = 465;
        sArray[28] = 481;
        sArray[29] = 496;
        sArray[30] = 512;
        sArray[31] = 527;
        sArray[32] = 543;
        sArray[33] = 558;
        sArray[34] = 573;
        sArray[35] = 587;
        sArray[36] = 602;
        sArray[37] = 616;
        sArray[38] = 630;
        sArray[39] = 644;
        sArray[40] = 658;
        sArray[41] = 672;
        sArray[42] = 685;
        sArray[43] = 698;
        sArray[44] = 711;
        sArray[45] = 724;
        sArray[46] = 737;
        sArray[47] = 749;
        sArray[48] = 761;
        sArray[49] = 773;
        sArray[50] = 784;
        sArray[51] = 796;
        sArray[52] = 807;
        sArray[53] = 818;
        sArray[54] = 828;
        sArray[55] = 839;
        sArray[56] = 849;
        sArray[57] = 859;
        sArray[58] = 868;
        sArray[59] = 878;
        sArray[60] = 887;
        sArray[61] = 896;
        sArray[62] = 904;
        sArray[63] = 912;
        sArray[64] = 920;
        sArray[65] = 928;
        sArray[66] = 935;
        sArray[67] = 943;
        sArray[68] = 949;
        sArray[69] = 956;
        sArray[70] = 962;
        sArray[71] = 968;
        sArray[72] = 974;
        sArray[73] = 979;
        sArray[74] = 984;
        sArray[75] = 989;
        sArray[76] = 994;
        sArray[77] = 998;
        sArray[78] = 1002;
        sArray[79] = 1005;
        sArray[80] = 1008;
        sArray[81] = 1011;
        sArray[82] = 1014;
        sArray[83] = 1016;
        sArray[84] = 1018;
        sArray[85] = 1020;
        sArray[86] = 1022;
        sArray[87] = 1023;
        sArray[88] = 1023;
        sArray[89] = 1024;
        sArray[90] = 1024;
        c = sArray;
        a = new el();
        d = "region_Rms";
        e = new short[91];
        f = new int[91];
        int n2 = 0;
        while (n2 <= 90) {
            ak.e[n2] = c[90 - n2];
            ak.f[n2] = e[n2] == 0 ? Integer.MAX_VALUE : (c[n2] << 10) / e[n2];
            ++n2;
        }
        g = new Random();
        h = new ff[7][];
        n2 = 0;
        while (n2 < h.length) {
            ak.h[n2] = new ff[256];
            ++n2;
        }
        b = new ap[4][5][3];
    }

    public static final int a(int n2) {
        if (n2 >= 0 && n2 < 90) {
            return c[n2];
        }
        if (n2 >= 90 && n2 < 180) {
            return c[180 - n2];
        }
        if (n2 >= 180 && n2 < 270) {
            return -c[n2 - 180];
        }
        return -c[360 - n2];
    }

    public static final int b(int n2) {
        if (n2 >= 0 && n2 < 90) {
            return e[n2];
        }
        if (n2 >= 90 && n2 < 180) {
            return -e[180 - n2];
        }
        if (n2 >= 180 && n2 < 270) {
            return -e[n2 - 180];
        }
        return e[360 - n2];
    }

    public static final int c(int n2) {
        if (n2 >= 0 && n2 < 90) {
            return f[n2];
        }
        if (n2 >= 90 && n2 < 180) {
            return -f[180 - n2];
        }
        if (n2 >= 180 && n2 < 270) {
            return f[n2 - 180];
        }
        return -f[360 - n2];
    }

    public static final int a(int n2, int n3) {
        int n4;
        block6: {
            int n5;
            block7: {
                block5: {
                    block4: {
                        int n6;
                        if (n2 == 0) break block5;
                        n4 = Math.abs((n3 << 10) / n2);
                        int n7 = 0;
                        while (n7 <= 90) {
                            if (f[n7] >= n4) {
                                n6 = n7;
                                break block4;
                            }
                            ++n7;
                        }
                        n6 = n4 = 0;
                    }
                    if (n3 >= 0 && n2 < 0) {
                        n4 = 180 - n4;
                    }
                    if (n3 < 0 && n2 < 0) {
                        n4 += 180;
                    }
                    if (n3 >= 0 || n2 < 0) break block6;
                    n5 = 360 - n4;
                    break block7;
                }
                n5 = n3 > 0 ? 90 : 270;
            }
            n4 = n5;
        }
        return n4;
    }

    public static final int d(int n2) {
        if (n2 >= 360) {
            n2 %= 360;
        }
        if (n2 < 0) {
            n2 = 360 + n2 % 360;
        }
        return n2;
    }

    public static int e(int n2) {
        if (n2 < 0) {
            return -n2;
        }
        return n2;
    }

    public static int f(int n2) {
        return g.nextInt(n2);
    }

    public static int g(int n2) {
        int n3 = 0;
        while (n3 == 0) {
            n3 = g.nextInt() % n2;
        }
        return n3;
    }

    public static int b(int n2, int n3) {
        n2 += g.nextInt(n3 - n2);
        n3 = 2;
        if (g.nextInt(n3) == 0) {
            n2 = -n2;
        }
        return n2;
    }

    public static int c(int n2, int n3) {
        return n2 + g.nextInt(n3 - n2);
    }

    public static int h(int n2) {
        int n3;
        if (n2 <= 0) {
            return 0;
        }
        int n4 = (n2 + 1) / 2;
        while (Math.abs((n3 = n4) - (n4 = n4 / 2 + n2 / (n4 * 2))) > 1) {
        }
        return n4;
    }

    public static float a(float f2) {
        float f3;
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        float f4 = (f2 + 1.0f) / 2.0f;
        while (Math.abs((f3 = f4) - (f4 = f4 / 2.0f + f2 / (f4 * 2.0f))) > 1.0f) {
        }
        return f4;
    }

    public static int a(int n2, int n3, int n4, int n5) {
        return ak.e(n2 - n4) + ak.e(n3 - n5);
    }

    public static void a(et et2) {
        ak.a(et2, 0, et2.c() - 1);
    }

    private static void a(et et2, int n2, int n3) {
        if (n3 - n2 <= 0) {
            return;
        }
        try {
            fa fa2 = (fa)et2.a(n3);
            int n4 = fa2.bp;
            n4 = ak.a(et2, n2, n3, n4);
            ak.a(et2, n2, n4 - 1);
            ak.a(et2, n4 + 1, n3);
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    private static int a(et object, int n2, int n3, int n4) {
        --n2;
        int n5 = n3;
        try {
            while (true) {
                if (((fa)((et)object).a((int)(++n2))).bp < n4) {
                    continue;
                }
                while (n5 > 0 && ((fa)((et)object).a((int)(--n5))).bp > n4) {
                }
                if (n2 >= n5) break;
                ak.b((et)object, n2, n5);
            }
            ak.b((et)object, n2, n3);
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
        }
        return n2;
    }

    private static void b(et et2, int n2, int n3) {
        Object object = et2.a(n3);
        if (((fa)et2.a((int)n3)).bp != ((fa)et2.a((int)n2)).bp) {
            et2.a(et2.a(n2), n3);
            et2.a(object, n2);
        }
    }

    public static void b(et et2) {
        ak.c(et2, 0, et2.c() - 1);
    }

    private static void c(et et2, int n2, int n3) {
        if (n3 - n2 <= 0) {
            return;
        }
        try {
            z z2 = (z)et2.a(n3);
            int n4 = z2.i;
            n4 = ak.b(et2, n2, n3, n4);
            ak.c(et2, n2, n4 - 1);
            ak.c(et2, n4 + 1, n3);
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    private static int b(et object, int n2, int n3, int n4) {
        --n2;
        int n5 = n3;
        try {
            while (true) {
                if (((z)((et)object).a((int)(++n2))).i < n4) {
                    continue;
                }
                while (n5 > 0 && ((z)((et)object).a((int)(--n5))).i > n4) {
                }
                if (n2 >= n5) break;
                ak.d((et)object, n2, n5);
            }
            ak.d((et)object, n2, n3);
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
        }
        return n2;
    }

    private static void d(et et2, int n2, int n3) {
        Object object = et2.a(n3);
        if (((z)et2.a((int)n3)).i != ((z)et2.a((int)n2)).i) {
            et2.a(et2.a(n2), n3);
            et2.a(object, n2);
        }
    }

    public static cz[] a(cz[] czArray) {
        int n2 = czArray.length;
        int n3 = 0;
        while (n3 < n2 - 1) {
            int n4 = n3;
            int n5 = n3 + 1;
            while (n5 < n2) {
                if (czArray[n5].a < czArray[n4].a) {
                    n4 = n5;
                }
                ++n5;
            }
            if (n4 != n3) {
                cz cz2 = czArray[n3];
                czArray[n3] = czArray[n4];
                czArray[n4] = cz2;
            }
            ++n3;
        }
        return czArray;
    }

    public static et c(et et2) {
        int n2 = et2.c();
        int n3 = 0;
        while (n3 < n2 - 1) {
            int n4 = n3;
            int n5 = n3 + 1;
            while (n5 < n2) {
                if (((ew)et2.a((int)n5)).b < ((ew)et2.a((int)n4)).b) {
                    n4 = n5;
                }
                ++n5;
            }
            if (n4 != n3) {
                ak.e(et2, n3, n4);
            }
            ++n3;
        }
        return et2;
    }

    public static et d(et et2) {
        int n2 = et2.c();
        int n3 = 0;
        while (n3 < n2 - 1) {
            int n4 = n3;
            int n5 = n3 + 1;
            while (n5 < n2) {
                if (((ew)et2.a((int)n5)).i < ((ew)et2.a((int)n4)).i) {
                    n4 = n5;
                }
                ++n5;
            }
            if (n4 != n3) {
                ak.e(et2, n3, n4);
            }
            ++n3;
        }
        return et2;
    }

    private static void e(et et2, int n2, int n3) {
        Object object = et2.a(n3);
        if (((ew)et2.a((int)n3)).i != ((ew)et2.a((int)n2)).i) {
            et2.a(et2.a(n2), n3);
            et2.a(object, n2);
        }
    }

    public static et e(et et2) {
        int n2 = et2.c();
        int n3 = 0;
        while (n3 < n2 - 1) {
            int n4 = n3;
            int n5 = n3 + 1;
            while (n5 < n2) {
                if (((j)et2.a((int)n5)).C < ((j)et2.a((int)n4)).C) {
                    n4 = n5;
                }
                ++n5;
            }
            if (n4 != n3) {
                int n6 = n4;
                n4 = n3;
                et et3 = et2;
                Object object = et3.a(n6);
                et3.a(et3.a(n4), n6);
                et3.a(object, n4);
            }
            ++n3;
        }
        return et2;
    }

    public static int a(InputStream object) {
        byte[] byArray = new byte[1];
        try {
            ((InputStream)object).read(byArray, 0, 1);
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
        }
        return byArray[0];
    }

    public static void a() {
        if (h == null) {
            return;
        }
        int n2 = 0;
        while (n2 < h.length) {
            int n3 = 0;
            while (n3 < h[n2].length) {
                if (h[n2][n3] != null && (fu.ak - ak.h[n2][n3].b) / 1000L > 60L) {
                    ak.h[n2][n3] = null;
                }
                ++n3;
            }
            ++n2;
        }
    }

    public static synchronized ff d(int n2, int n3) {
        if (h[n2][n3] == null) {
            ak.h[n2][n3] = new ff((byte)n2, (short)n3);
        }
        return h[n2][n3];
    }

    public static void a(int n2, int n3, int n4) {
        block18: {
            try {
                InputStream inputStream;
                Object object;
                Object object2;
                fa.dY[n2][n3][n4] = new am();
                if (dx.j) {
                    object2 = new String[]{"kiem/", "songkiem/", "phapsu/", "sung/"};
                    object = null;
                    try {
                        object = aq.a("/weapon/" + object2[n2] + n3 + ".img");
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    if (object != null && ((aq)object).a != null) {
                        inputStream = null;
                        try {
                            inputStream = aq.b("/weapon/" + object2[n2] + n3 + "_data");
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        if (inputStream != null) {
                            fa.dY[n2][n3][n4].a = object;
                            int n5 = 0;
                            while (n5 < 4) {
                                int n6 = 0;
                                while (n6 < 3) {
                                    fa.dY[n2][n3][n4].b[n5][n6][0] = (byte)inputStream.read();
                                    fa.dY[n2][n3][n4].b[n5][n6][1] = (byte)inputStream.read();
                                    ++n6;
                                }
                                fa.dY[n2][n3][n4].c[n5][0] = (byte)inputStream.read();
                                fa.dY[n2][n3][n4].c[n5][1] = (byte)inputStream.read();
                                ++n5;
                            }
                            fa.dY[n2][n3][n4].d = aq.b(fa.dY[n2][n3][n4].a.a);
                            return;
                        }
                    }
                }
                if ((object2 = (String[])a.a(String.valueOf(n2) + "_" + n3)) == null) {
                    object2 = new cw();
                    a.a(String.valueOf(n2) + "_" + n3, object2);
                    object2.b = fu.ak;
                    ak.a((byte)n2, (short)n3);
                    fa.dY[n2][n3][n4] = null;
                    break block18;
                }
                if (object2.a != null) {
                    fa.dY[n2][n3][n4].a = object2.a;
                    inputStream = new ByteArrayInputStream(object2.c);
                    object = new DataInputStream(inputStream);
                    dq.a();
                    try {
                        int n7 = 0;
                        while (n7 < 4) {
                            int n8 = 0;
                            while (n8 < 3) {
                                fa.dY[n2][n3][n4].b[n7][n8][0] = (byte)((InputStream)object).read();
                                fa.dY[n2][n3][n4].b[n7][n8][1] = (byte)((InputStream)object).read();
                                ++n8;
                            }
                            fa.dY[n2][n3][n4].c[n7][0] = (byte)((InputStream)object).read();
                            fa.dY[n2][n3][n4].c[n7][1] = (byte)((InputStream)object).read();
                            ++n7;
                        }
                        fa.dY[n2][n3][n4].d = aq.b(fa.dY[n2][n3][n4].a.a);
                    }
                    catch (Exception exception) {}
                    a.a(object2);
                    break block18;
                }
                if ((fu.ak - object2.b) / 1000L >= 15L) {
                    ak.a((byte)n2, (short)n3);
                }
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
        }
        dq.a();
    }

    private static void a(byte by2, short s2) {
        cw cw2 = (cw)a.a(String.valueOf(by2) + "_" + s2);
        if (cw2 != null) {
            cw2.b = fu.ak;
        }
        q.a().a((byte)(by2 + 50), s2);
    }

    public static ap b(int n2, int n3, int n4) {
        try {
            Object object = new String[]{"kiem/", "songkiem/", "phapsu/", "sung/"};
            ak.b[n2][n3][n4] = new ap();
            ak.b[n2][n3][n4].g = aq.a("/wps/" + object[n2] + n3 + ".img");
            object = aq.b("/wps/" + object[n2] + n3 + "_data");
            int n5 = 0;
            while (n5 < 4) {
                int n6 = 0;
                while (n6 < 8) {
                    ak.b[n2][n3][n4].a[n5][n6] = ((InputStream)object).read();
                    ak.b[n2][n3][n4].b[n5][n6] = ((InputStream)object).read();
                    ak.b[n2][n3][n4].c[n5][n6] = ak.a((InputStream)object);
                    ak.b[n2][n3][n4].d[n5][n6] = ak.a((InputStream)object);
                    ak.b[n2][n3][n4].e[n5][n6] = ((InputStream)object).read();
                    ak.b[n2][n3][n4].f[n5][n6] = ((InputStream)object).read();
                    ++n6;
                }
                ++n5;
            }
            dq.a();
        }
        catch (IOException iOException) {
            ak.b[n2][n3][n4] = null;
            iOException.printStackTrace();
        }
        return b[n2][n3][n4];
    }

    public static am c(int n2, int n3, int n4) {
        if (fa.dY[n2][n3][0] == null) {
            du.a.a(n2, n3, 0);
        }
        return fa.dY[n2][n3][0];
    }

    public static void a(String string, byte[] byArray) {
        TemMidlet.a(string, byArray);
    }

    public static byte[] a(String string) {
        return TemMidlet.a(string);
    }

    public static void a(byte by2, byte[] byArray) {
        q.a().a((byte)0, by2, byArray);
    }

    public static boolean b(String string) {
        return string.compareTo("isLowDevice") != 0 && string.compareTo("isQty") != 0 && string.compareTo("user_pass") != 0 && string.compareTo("isIndexPart") != 0 && string.compareTo("isIndexServer") != 0;
    }

    public static void b() {
        try {
            Object object = "taitho";
            byte[] byArray = TemMidlet.a("taitho");
            object = byArray;
            if (byArray != null) {
                object = new ByteArrayInputStream((byte[])object);
                cf.L = ((DataInputStream)(object = new DataInputStream((InputStream)object))).readByte();
                if (cf.L == 0) {
                    cf.e = 55;
                    return;
                }
                cf.e = 85;
                return;
            }
        }
        catch (Exception exception) {}
    }

    public static void c() {
        try {
            Object object = new ByteArrayOutputStream();
            Object object2 = new DataOutputStream((OutputStream)object);
            ((DataOutputStream)object2).writeByte(cf.L);
            object2 = ((ByteArrayOutputStream)object).toByteArray();
            object = "taitho";
            TemMidlet.a("taitho", (byte[])object2);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void d() {
        try {
            Object object = new ByteArrayOutputStream();
            Object object2 = new DataOutputStream((OutputStream)object);
            ((DataOutputStream)object2).writeByte(dx.d);
            object2 = ((ByteArrayOutputStream)object).toByteArray();
            object = d;
            TemMidlet.a((String)object, (byte[])object2);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}

