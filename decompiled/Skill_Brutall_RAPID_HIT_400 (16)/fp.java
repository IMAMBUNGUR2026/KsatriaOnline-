/*
 * Decompiled with CFR 0.152.
 */
public final class fp {
    public int a;
    public int b;
    public String c;
    private int q;
    public static boolean d = true;
    public int e;
    public int[] f;
    public byte g;
    public long h;
    public byte i;
    public String j;
    public static int[] k;
    public static int[] l;
    public static el m;
    public static el n;
    public static el o;
    public static el p;

    static {
        int[] nArray = new int[25];
        nArray[0] = -1;
        nArray[2] = 3;
        nArray[3] = 4;
        nArray[4] = 5;
        nArray[5] = 12;
        nArray[6] = 2;
        nArray[7] = 1;
        nArray[8] = 6;
        nArray[9] = 4;
        nArray[10] = 7;
        nArray[11] = -2;
        nArray[12] = -2;
        nArray[13] = -2;
        nArray[14] = -2;
        nArray[15] = -2;
        nArray[16] = -2;
        nArray[17] = -2;
        nArray[18] = -2;
        nArray[19] = -2;
        nArray[20] = -2;
        nArray[21] = -2;
        nArray[22] = -2;
        nArray[23] = -2;
        nArray[24] = -2;
        k = nArray;
        int[] nArray2 = new int[13];
        nArray2[0] = 1;
        nArray2[1] = 7;
        nArray2[2] = 6;
        nArray2[3] = 2;
        nArray2[4] = -1;
        nArray2[5] = 4;
        nArray2[6] = 8;
        nArray2[7] = 10;
        nArray2[12] = 5;
        l = nArray2;
        m = new el();
        n = new el();
        new el();
        o = new el();
        p = new el();
    }

    public fp() {
    }

    public fp(short s2, String string, byte by2, byte by3, byte by4, short s3, int[] nArray, byte[] byArray) {
        this.a = s2;
        this.b = s3;
        this.c = string;
        this.e = by2;
        this.f = nArray;
    }

    public fp(short s2, short s3, long l2, String string, String string2, byte by2, byte by3, byte by4, short s4, boolean bl2) {
        this.a = s2;
        this.b = s3;
        this.h = l2;
        this.c = string;
        this.j = string2;
        this.i = by2;
        this.g = by3;
    }

    public static void a(int n2, et et2) {
        int n3 = 0;
        while (n3 < et2.c()) {
            bw bw2 = (bw)et2.a(n3);
            if (bw2.u == n2) {
                et2.d(bw2);
                --n3;
            }
            ++n3;
        }
    }

    public static fp a(short s2) {
        fp fp2 = (fp)o.a("" + s2);
        if (fp2 == null) {
            fp2 = new fp();
            o.a("" + s2, fp2);
            q.a().f(s2);
        }
        if (fp2.c == null) {
            ++fp2.q;
            if (fp2.q >= 200) {
                q.a().f(s2);
                fp2.q = 0;
            }
        }
        return fp2;
    }

    public static fp b(short s2) {
        fp fp2 = (fp)m.a("" + s2);
        return fp2;
    }
}

