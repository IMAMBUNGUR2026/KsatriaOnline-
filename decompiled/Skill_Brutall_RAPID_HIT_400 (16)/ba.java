/*
 * Decompiled with CFR 0.152.
 */
public final class ba
extends au {
    private byte a;
    private byte b = 0;
    private byte[][][] c = new byte[][][]{new byte[][]{{7, 7, 7, 8, 8, 8, 9, 9, 9, 6, 6, 6, 6}, {12, 12, 12, 13, 13, 13, 14, 14, 14, 11, 11, 11, 11}, {2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 1}, {2, 2, 2, 3, 3, 3, 4, 4, 4, 1, 1, 1, 1}}, new byte[][]{{7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9, 6, 6, 6, 6}, {12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 11, 11, 11, 11}, {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 1, 1, 1, 1}, {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 1, 1, 1, 1}}, new byte[][]{{7, 7, 7, 7, 8, 8, 8, 8, 9, 9, 9, 9, 6, 6, 6, 6}, {12, 12, 12, 12, 13, 13, 13, 13, 14, 14, 14, 14, 11, 11, 11, 11}, {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 1, 1, 1, 1}, {2, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 1, 1, 1, 1}}};
    private byte[][] d;
    private byte[] e;
    private byte f;
    private byte g;
    private byte h;
    private byte i;

    public ba(int n2, int n3, int n4, String string, int n5, int n6, int n7, int n8) {
        byte[][] byArrayArray = new byte[4][];
        byArrayArray[0] = new byte[]{5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6};
        byArrayArray[1] = new byte[]{10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 11, 11, 11, 11, 11, 11, 11, 11, 11, 11};
        byte[] byArray = new byte[20];
        byArray[10] = 1;
        byArray[11] = 1;
        byArray[12] = 1;
        byArray[13] = 1;
        byArray[14] = 1;
        byArray[15] = 1;
        byArray[16] = 1;
        byArray[17] = 1;
        byArray[18] = 1;
        byArray[19] = 1;
        byArrayArray[2] = byArray;
        byte[] byArray2 = new byte[20];
        byArray2[10] = 1;
        byArray2[11] = 1;
        byArray2[12] = 1;
        byArray2[13] = 1;
        byArray2[14] = 1;
        byArray2[15] = 1;
        byArray2[16] = 1;
        byArray2[17] = 1;
        byArray2[18] = 1;
        byArray2[19] = 1;
        byArrayArray[3] = byArray2;
        this.d = byArrayArray;
        this.e = new byte[]{-11, -7, -4};
        this.h = 0;
        this.i = 0;
        this.di = 14;
        this.ct = n2;
        this.B = n3;
        this.cu = 1;
        this.cB = string;
        this.aY = n5;
        this.aZ = n6;
        this.be = -1;
        this.bd = -1;
        this.bs = n7;
        this.by = (short)n8;
        this.b = (byte)2;
        this.cF = 0;
        this.M = 0;
        this.f = (byte)3;
        this.g = (byte)5;
        this.N = this.f * this.g;
        this.cY = dx.a();
    }

    public final boolean l_() {
        return true;
    }

    public final void d(int n2) {
        this.bi = n2;
        this.a = (byte)n2;
        this.h = (byte)(n2 + 1);
    }

    public final String f() {
        return this.R;
    }

    public final void a(bx bx2) {
        fe fe2 = bk.c((short)this.B);
        if (fe2 != null && !this.bI && fe2.a != null) {
            this.i = this.cG == 3 ? (byte)2 : (this.cG == 2 ? (byte)-2 : (byte)0);
            if (this.bd < 0) {
                this.bd = aq.a(fe2.a.a) / this.f;
                this.be = aq.b(fe2.a.a) / this.g;
                this.bq = this.be / 2;
            }
            if (this.ef >= 0 && this.ef < this.N) {
                int n2 = 0;
                int n3 = 0;
                n2 = this.ef / this.g * this.bd;
                n3 = this.ef % this.g * this.be;
                if (this.cV) {
                    bx2.a(fe2.a, n2, n3, this.bd, this.be, this.cG > 2 ? 2 : 0, this.aY, this.aZ - this.bo - this.bj + this.bk, 33);
                    bx2.a(fa.dd, 0, (this.cF != 0 ? 2 : 0) * 17 + fu.aj / 2 % 2 * 17, 28, 17, 0, this.aY + this.i, this.aZ + this.bk - 8, 3);
                } else {
                    fa.c(bx2, this.aY + this.i, this.aZ - this.bo + this.e[this.b]);
                    bx2.a(fe2.a, n2, n3, this.bd, this.be, this.cG > 2 ? 2 : 0, this.aY, this.aZ - this.bo - this.bj + this.bk, 33);
                }
            }
        }
        o.j.a(bx2, this.R.equals("") ? this.cB : this.R, this.aY, this.aZ - this.be - 8 - (this.bI ? 5 : 0), 2, false);
        super.a(bx2);
    }

    public final void a() {
        long l2;
        long l3;
        super.a();
        ba ba2 = this;
        ba2.eg = (byte)(ba2.eg + 1);
        if (ba2.cF == 0) {
            if (ba2.eg > ba2.d[ba2.cG].length - 1) {
                ba2.eg = 0;
            }
            ba2.ef = ba2.d[ba2.cG][ba2.eg];
        } else if (ba2.cF == 1) {
            if (ba2.eg > ba2.c[ba2.b][ba2.cG].length - 1) {
                ba2.eg = 0;
            }
            ba2.ef = ba2.c[ba2.b][ba2.cG][ba2.eg];
        }
        int n2 = fu.q.a(this.aY + this.bb, this.aZ + this.bc);
        this.g(this.M, n2);
        if (!this.H() || this.bH) {
            return;
        }
        if (!this.cW && (l3 = (l2 = dx.a()) - this.cY) >= 5000L) {
            this.cY = l2;
            q.a().c((short)this.ct);
        }
        if (this.bb == 0 && this.bc == 0) {
            this.cF = 0;
        }
        if (fa.c(this.aY, this.aZ, this.bf, this.bg) >= cs.l * 3 && fa.c(this.aY, this.aZ, this.bf, this.bg) <= cs.l << 2) {
            this.a = this.h;
        }
        if (fa.c(this.aY, this.aZ, this.bf, this.bg) < cs.l * 3) {
            this.bi = (byte)(this.h - 1);
        }
        if (this.a > 1) {
            if (this.ef == 3 || this.ef == 8 || this.ef == 13) {
                this.bi = this.a - 1;
                return;
            }
            this.bi = this.a;
        }
    }

    public final void a(String string) {
        this.R = string;
    }
}

