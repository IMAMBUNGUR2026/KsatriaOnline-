/*
 * Decompiled with CFR 0.152.
 */
public class fz {
    public static fz n;
    int o;
    int p;
    public static final byte q = 5;
    public static final byte r = 6;
    public static final byte s = 14;
    public static final byte t = 15;
    public static final byte u = 18;
    public static final byte v = 19;
    public static final byte w = 20;
    public static final byte x = 21;
    public static final byte y = 22;
    public static final byte z = 23;
    public static final byte A = 24;
    public static final byte B = 27;
    public static final byte C = 31;
    public static final byte D = 34;
    public static final byte E = 35;
    public static final byte F = 36;
    public static final byte G = 37;
    public static final byte H = 39;
    public static final byte I = 40;
    public static final byte J = 41;
    public static final byte K = 42;
    public static final byte L = 43;
    public static final byte M = 44;
    public static final byte N = 45;
    public static final byte O = 46;
    public static final byte P = 47;
    public static final byte Q = 48;
    public static final byte R = 49;
    public static final byte S = 50;
    public static final byte T = 51;
    public static final byte U = 52;
    public static final byte V = 53;
    public static final byte W = 54;
    public static final byte X = 55;
    public static final byte Y = 56;
    public static final byte Z = 57;
    public static final byte aa = 58;
    public static final byte ab = 59;
    public static final byte ac = 60;
    public static final byte ad = 61;
    public static final byte ae = 62;
    public static final byte af = 63;
    public static final byte ag = 64;
    public static final byte ah = 65;
    public static final byte ai = 66;
    public static final byte aj = 67;
    public static final byte ak = 68;
    public static final byte al = 69;
    public static int[][] am;
    public static int[][] an;
    static int[] ao;
    static int[] ap;
    static int[] aq;
    public static int[] ar;

    public static fz i() {
        if (n == null) {
            n = new fz();
        }
        return n;
    }

    public static void j() {
        ar = new int[ap.length];
        fz.ar[5] = 11;
        fz.ar[6] = 12;
        fz.ar[14] = 20;
        fz.ar[15] = 21;
        fz.ar[18] = 22;
        fz.ar[19] = 23;
        fz.ar[20] = 25;
        fz.ar[21] = 26;
        fz.ar[22] = 27;
        fz.ar[23] = 28;
        fz.ar[24] = 31;
        fz.ar[27] = 34;
        fz.ar[31] = 38;
        fz.ar[34] = 40;
        fz.ar[35] = 38;
        fz.ar[36] = 46;
        fz.ar[37] = 47;
        fz.ar[39] = 49;
        fz.ar[40] = 51;
        fz.ar[41] = 52;
        fz.ar[42] = 53;
        fz.ar[43] = 54;
        fz.ar[44] = 55;
        fz.ar[45] = 57;
        fz.ar[46] = 59;
        fz.ar[47] = 60;
        fz.ar[48] = 61;
        fz.ar[49] = 62;
        fz.ar[50] = 82;
        fz.ar[51] = 64;
        fz.ar[52] = 65;
        fz.ar[53] = 66;
        fz.ar[54] = 110;
        fz.ar[55] = 112;
        fz.ar[56] = 109;
        fz.ar[57] = 111;
        fz.ar[58] = 0;
        fz.ar[59] = 0;
        fz.ar[60] = 0;
        fz.ar[61] = 0;
        fz.ar[62] = 119;
        fz.ar[63] = 118;
        fz.ar[64] = 116;
        fz.ar[65] = 117;
        fz.ar[66] = 123;
        fz.ar[67] = 122;
        fz.ar[68] = 120;
        fz.ar[69] = 121;
    }

    public static void c(int n2) {
        cl.M = new int[em.bd.a()];
        for (int i2 = 0; i2 < cl.M.length; ++i2) {
            cl.M[i2] = am[n2][i2];
        }
    }

    public int a(bi bi2, bi bi3) {
        int n2 = bi2.bg - bi3.bg;
        int n3 = bi2.bh - bi3.bh;
        int n4 = ez.f(n2) > ez.f(n3) ? (n2 > 0 ? 2 : 3) : (n3 > 0 ? 1 : 0);
        return n4;
    }

    public static int d(int n2) {
        gb gb2 = fz.e(n2);
        if (gb2 != null) {
            return gb2.i;
        }
        return 50;
    }

    public static gb e(int n2) {
        for (int i2 = 0; i2 < em.bd.a(); ++i2) {
            gb gb2 = (gb)em.bd.a(i2);
            if (gb2.b != n2) continue;
            return gb2;
        }
        return null;
    }

    static {
        am = new int[][]{{15, 23, 41, 21, 5, 42, 43, 42, 5, 0, 0, 0, 0, 45, 45, 0, 0, 54, 58, 64, 68}, {15, 44, 36, 22, 37, 27, 34, 27, 14, 0, 0, 0, 0, 45, 45, 0, 0, 55, 60, 65, 69}, {31, 46, 20, 39, 51, 6, 48, 47, 48, 0, 0, 0, 0, 45, 45, 0, 0, 56, 61, 62, 66}, {31, 19, 18, 24, 40, 49, 50, 52, 53, 0, 0, 0, 0, 45, 45, 0, 0, 57, 59, 63, 67}, {0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 70, 70, 70, 70}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45, 45}};
        an = new int[][]{{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 5, 0, 0, 0, 0, 0, 0, 9, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 6, 0, 0, 0, 0, 0, 0, 9, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 2, 7, 0, 0, 0, 0, 0, 0, 9, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 3, 8, 0, 0, 0, 0, 0, 0, 9, 0, 0, 0}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 28, 29, 30, 31}, {0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, {10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10}};
        ao = new int[]{200, 60, 200, 50, 200, 110, 110, 70, 100, 200, 200, 200, 200, 200, 110, 60, 30, 110, 110, 110, 110, 110, 75, 60, 110, 100, 120, 110, 160, 140, 120, 70, 60, 100, 110, 50, 60, 110, 110, 110, 110, 60, 110, 110, 60, 120, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110, 110};
        ap = new int[]{0, 0, 0, 0, 0, 5, 7, 0, 0, 0, 0, 0, 0, 0, 7, 0, 0, 0, 16, 16, 1, 5, 1, 1, 11, 2, 5, 4, 10, 7, 0, 0, 0, 12, 7, 14, 1, 5, 0, 5, 6, 1, 7, 7, 1, 9, 1, 7, 2, 13, 11, 5, 10, 10, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
        aq = new int[]{5, 5, 5, 5, 5, 11, 15, 5, 5, 5, 5, 5, 5, 5, 15, 5, 5, 5, 9, 9, 9, 11, 9, 9, 11, 5, 5, 9, 5, 5, 5, 5, 5, 5, 15, 5, 9, 11, 5, 11, 11, 9, 15, 15, 9, 5, 9, 15, 15, 11, 11, 11, 20, 20, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5};
    }
}

