/*
 * Decompiled with CFR 0.152.
 */
public final class aa {
    private byte a;
    private byte b;
    private byte c;
    private byte d;
    private int e;
    private byte f;
    private int g;
    private int h;
    private long i;
    private int j;
    private int k;
    private int l;
    private static byte[][] m;
    private int n;

    static {
        byte[][] byArrayArray = new byte[3][];
        byte[] byArray = new byte[29];
        byArray[1] = 1;
        byArray[2] = 2;
        byArray[3] = 3;
        byArray[4] = 4;
        byArray[5] = 3;
        byArray[6] = 2;
        byArray[7] = 1;
        byArray[9] = 1;
        byArray[10] = 2;
        byArray[11] = 3;
        byArray[12] = 4;
        byArray[13] = 3;
        byArray[14] = 2;
        byArray[15] = 1;
        byArray[17] = 1;
        byArray[18] = 2;
        byArray[19] = 3;
        byArray[20] = 4;
        byArray[21] = 3;
        byArray[22] = 2;
        byArray[23] = 1;
        byArray[25] = 1;
        byArray[26] = 2;
        byArray[27] = 3;
        byArray[28] = 4;
        byArrayArray[0] = byArray;
        byte[] byArray2 = new byte[24];
        byArray2[3] = 1;
        byArray2[4] = 1;
        byArray2[5] = 1;
        byArray2[6] = 2;
        byArray2[7] = 2;
        byArray2[8] = 2;
        byArray2[9] = 3;
        byArray2[10] = 3;
        byArray2[11] = 3;
        byArray2[15] = 1;
        byArray2[16] = 1;
        byArray2[17] = 1;
        byArray2[18] = 2;
        byArray2[19] = 2;
        byArray2[20] = 2;
        byArray2[21] = 3;
        byArray2[22] = 3;
        byArray2[23] = 3;
        byArrayArray[1] = byArray2;
        byte[] byArray3 = new byte[20];
        byArray3[2] = 1;
        byArray3[3] = 1;
        byArray3[4] = 2;
        byArray3[5] = 2;
        byArray3[6] = 1;
        byArray3[7] = 3;
        byArray3[8] = 3;
        byArray3[9] = 3;
        byArray3[12] = 1;
        byArray3[13] = 1;
        byArray3[14] = 2;
        byArray3[15] = 2;
        byArray3[16] = 1;
        byArray3[17] = 3;
        byArray3[18] = 3;
        byArray3[19] = 3;
        byArrayArray[2] = byArray3;
        m = byArrayArray;
    }

    public aa(byte by2, int n2) {
        this.e = n2;
        this.f = by2;
        this.i = dx.a();
        switch (this.f) {
            case 0: {
                this.k = 5;
                this.l = -25;
                this.j = 1;
                return;
            }
            case 1: {
                this.k = 0;
                this.l = -12;
                this.j = 2;
                return;
            }
            case 2: {
                this.k = 5;
                this.l = 0;
                this.j = 3;
            }
        }
    }

    public final void a(bx bx2, int n2, int n3) {
        aq aq2 = ay.a(this.e);
        if (aq2 != null && aq2.a != null) {
            if (this.g == 0 || this.h == 0) {
                this.g = i.a[this.e][0];
                this.h = i.a[this.e][1];
            }
            if (this.i - dx.a() < 0L) {
                switch (this.f) {
                    case 0: {
                        if (this.n == 0) {
                            bx2.a(aq2, 0, this.c * this.h, this.g, this.h, 0, n2 + this.k, n3 + this.l, 3);
                            return;
                        }
                        bx2.a(aq2, 0, this.d * this.h, this.g, this.h, 0, n2 - this.k, n3 + this.l, 3);
                        return;
                    }
                    case 1: {
                        bx2.a(aq2, 0, this.c * this.h, this.g, this.h, 0, n2 + this.k, n3 + this.l, 3);
                        return;
                    }
                    case 2: {
                        bx2.a(aq2, 0, this.c * this.h, this.g, this.h, 0, n2 + this.k, n3 + this.l, 3);
                        bx2.a(aq2, 0, this.d * this.h, this.g, this.h, 0, n2 - this.k, n3 + this.l, 3);
                    }
                }
            }
        }
    }

    public final void a() {
        if (this.i - dx.a() < 0L) {
            switch (this.f) {
                case 0: {
                    if (fu.aj % 2 == 0) {
                        this.a = (byte)(this.a + 1);
                    }
                    if (this.a > m[this.f].length - 1) {
                        this.a = 0;
                        this.j = ak.f(10);
                        this.i = (long)(this.j * 1000) + dx.a();
                        this.n = this.j % 2 == 0 ? 0 : 1;
                    }
                    this.c = m[this.f][this.a];
                    if (fu.aj % 4 == 0) {
                        this.b = (byte)(this.b + 1);
                    }
                    if (this.b > m[this.f].length - 1) {
                        this.b = 0;
                    }
                    this.d = m[this.f][this.b];
                    return;
                }
                case 1: {
                    this.a = (byte)(this.a + 1);
                    if (this.a > m[this.f].length - 1) {
                        this.a = 0;
                        this.j = ak.f(10);
                        this.i = (long)(this.j * 1000) + dx.a();
                    }
                    this.c = m[this.f][this.a];
                    return;
                }
                case 2: {
                    if (fu.aj % 2 == 0) {
                        this.a = (byte)(this.a + 1);
                    }
                    if (this.a > m[this.f].length - 1) {
                        this.a = 0;
                        this.j = ak.f(10);
                        this.i = (long)(this.j * 1000) + dx.a();
                    }
                    this.c = m[this.f][this.a];
                    if (fu.aj % 3 == 0) {
                        this.b = (byte)(this.b + 1);
                    }
                    if (this.b > m[this.f].length - 1) {
                        this.b = 0;
                    }
                    this.d = m[this.f][this.b];
                }
            }
        }
    }
}

