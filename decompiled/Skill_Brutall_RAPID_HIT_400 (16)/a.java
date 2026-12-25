/*
 * Decompiled with CFR 0.152.
 */
public final class a
extends au {
    private int a = 0;
    private boolean b = false;
    private static byte[] c;
    private static byte[][] d;
    private int e = 0;
    private int f;

    static {
        byte[] byArray = new byte[14];
        byArray[1] = 1;
        byArray[2] = 2;
        byArray[3] = 3;
        byArray[4] = 4;
        byArray[5] = 5;
        byArray[6] = 5;
        byArray[7] = 5;
        byArray[8] = 5;
        byArray[9] = 4;
        byArray[10] = 3;
        byArray[11] = 2;
        byArray[12] = 1;
        c = byArray;
        byte[][] byArrayArray = new byte[2][];
        byArrayArray[0] = new byte[8];
        byte[] byArray2 = new byte[8];
        byArray2[2] = -1;
        byArray2[3] = -1;
        byArray2[6] = 1;
        byArray2[7] = 1;
        byArrayArray[1] = byArray2;
        d = byArrayArray;
    }

    public a(int n2, int n3, int n4, String string, int n5, int n6, int n7, int n8) {
        this.cu = 1;
        this.di = n4;
        this.ct = n2;
        this.B = n3;
        this.F = n5;
        this.G = n6;
        this.aY = n5;
        this.aZ = n6;
        this.cB = string;
        this.bs = n7;
        this.br = n7;
        this.by = (short)n8;
        this.M = 1;
        this.cG = 0;
        this.N = 6;
        this.be = -1;
        this.bd = -1;
        this.bo = -2;
    }

    public final void a(bx bx2) {
        if (!this.dj) {
            fe fe2 = bk.c((short)this.B);
            if (fe2.a != null) {
                if (this.bd < 0) {
                    if (this.B <= 92) {
                        this.be = aq.b(fe2.a.a) / this.N;
                        this.bd = aq.a(fe2.a.a);
                    } else {
                        this.be = aq.b(fe2.a.a) / 3;
                        this.bd = aq.a(fe2.a.a) / 2;
                    }
                }
                int n2 = 0;
                int n3 = c[this.ba / 3] * this.be;
                if (this.B > 92) {
                    n2 = c[this.ba / 3] / 3 * this.bd;
                    n3 = c[this.ba / 3] % 3 * this.be;
                }
                if (this.b) {
                    if (this.bR > 0) {
                        bx2.a(fe2.a, n2, n3, this.bd, this.f, 0, this.aY, this.aZ - this.be / 2, 33);
                        bx2.a(fe2.a, n2, n3 + this.be - this.f, this.bd, this.f, 0, this.aY, this.aZ - this.be / 2 + this.f, 33);
                    }
                } else {
                    bx2.a(fe2.a, n2, n3, this.bd, this.be, 0, this.aY + d[0][this.a / 3], this.aZ + d[1][this.a / 3], 33);
                }
            }
            if (this.cF != 4 && !this.b) {
                this.a(bx2, 0);
            }
        }
    }

    public final void a() {
        this.a_();
        if (this.cF != 4) {
            if (this.b) {
                ++this.bR;
                this.f += 2;
                if (this.f >= (this.be - 1) / 2) {
                    this.b = false;
                    this.bR = 0;
                    this.f = 10;
                }
            }
            ++this.ba;
            if (this.ba / 3 > c.length - 1) {
                this.ba = 0;
            }
            ++this.a;
            if (this.a / 3 > d[0].length - 1) {
                this.a = 0;
            }
        }
        super.a();
    }

    public final void a_() {
        if (this.cF == 4) {
            if (ak.f(3) == 1) {
                if (ak.f(2) == 1) {
                    cs.t = 103;
                }
                int n2 = ak.c(1, 3);
                int n3 = 0;
                while (n3 < n2) {
                    int n4 = ak.g(20);
                    int n5 = ak.g(30);
                    cn.a(36, this.aY + n4, this.aZ + n5 - this.be / 2);
                    if (ak.f(3) == 1) {
                        cn.a(9, this.aY + n4, this.aZ + n5 - this.be / 2);
                    }
                    ++n3;
                }
            }
            if (this.dA >= 0 && (fu.ak - this.aW) / 1000L > (long)(this.dA - 1)) {
                this.r();
                this.b = true;
                this.bR = 0;
                this.f = 10;
                cn.a(81, this.aY, this.aZ - 20, 200, (short)0, (byte)0);
                cn.a(39, this.aY, this.aZ - this.be / 2);
                return;
            }
        } else if (this.br <= 0) {
            this.br = 0;
            this.cF = 4;
            this.M();
            this.aW = fu.ak;
        }
    }
}

