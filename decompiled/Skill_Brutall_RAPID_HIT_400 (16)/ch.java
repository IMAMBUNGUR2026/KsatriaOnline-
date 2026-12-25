/*
 * Decompiled with CFR 0.152.
 */
public final class ch
extends bz {
    private static int[] d;
    private int e;
    public static final int[] b;
    public static final byte[] c;

    static {
        int[] nArray = new int[18];
        nArray[1] = 15;
        nArray[2] = 37;
        nArray[3] = 52;
        nArray[4] = 75;
        nArray[5] = 105;
        nArray[6] = 127;
        nArray[7] = 142;
        nArray[8] = 165;
        nArray[9] = 195;
        nArray[10] = 217;
        nArray[11] = 232;
        nArray[12] = 255;
        nArray[13] = 285;
        nArray[14] = 307;
        nArray[15] = 322;
        nArray[16] = 345;
        nArray[17] = 370;
        d = nArray;
        byte[][] byArrayArray = new byte[][]{new byte[0], new byte[0]};
        int[] nArray2 = new int[16];
        nArray2[3] = 7;
        nArray2[4] = 6;
        nArray2[5] = 6;
        nArray2[6] = 6;
        nArray2[7] = 2;
        nArray2[8] = 2;
        nArray2[9] = 3;
        nArray2[10] = 3;
        nArray2[11] = 4;
        nArray2[12] = 5;
        nArray2[13] = 5;
        nArray2[14] = 5;
        nArray2[15] = 1;
        b = nArray2;
        byte[] byArray = new byte[25];
        byArray[1] = 1;
        byArray[2] = 2;
        byArray[3] = 1;
        byArray[5] = 1;
        byArray[6] = 2;
        byArray[7] = 1;
        byArray[9] = 1;
        byArray[10] = 2;
        byArray[11] = 1;
        byArray[13] = 1;
        byArray[14] = 2;
        byArray[15] = 1;
        byArray[17] = 1;
        byArray[18] = 2;
        byArray[19] = 1;
        byArray[21] = 1;
        byArray[22] = 2;
        byArray[23] = 1;
        c = byArray;
    }

    public final void a(bx bx2) {
    }

    public static int a(int n2) {
        int n3 = 0;
        while (n3 < d.length - 1) {
            if (n2 >= d[n3] && n2 <= d[n3 + 1]) {
                if (n3 >= 16) {
                    return 0;
                }
                return n3;
            }
            ++n3;
        }
        return 0;
    }

    public final void a() {
        ++this.e;
        if (this.e >= (null).length) {
            this.e = (null).length;
        }
        if (this.e == (null).length) {
            v0.a = true;
            return;
        }
    }
}

