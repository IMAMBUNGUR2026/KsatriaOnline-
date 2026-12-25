/*
 * Decompiled with CFR 0.152.
 */
public final class ac
extends au {
    private int a = 0;
    private static byte[][][] b;
    private static byte[][][] c;
    private static byte[][][] d;

    static {
        byte[][][] byArrayArray = new byte[5][][];
        byte[][] byArrayArray2 = new byte[3][];
        byte[] byArray = new byte[6];
        byArray[2] = 1;
        byArray[3] = 1;
        byArray[4] = 2;
        byArray[5] = 2;
        byArrayArray2[0] = byArray;
        byte[] byArray2 = new byte[6];
        byArray2[0] = 1;
        byArray2[1] = 1;
        byArray2[4] = 2;
        byArray2[5] = 2;
        byArrayArray2[1] = byArray2;
        byte[] byArray3 = new byte[6];
        byArray3[0] = 2;
        byArray3[1] = 2;
        byArray3[4] = 1;
        byArray3[5] = 1;
        byArrayArray2[2] = byArray3;
        byArrayArray[0] = byArrayArray2;
        byte[][] byArrayArray3 = new byte[3][];
        byte[] byArray4 = new byte[6];
        byArray4[2] = 1;
        byArray4[3] = 1;
        byArray4[4] = 2;
        byArray4[5] = 2;
        byArrayArray3[0] = byArray4;
        byte[] byArray5 = new byte[6];
        byArray5[0] = 1;
        byArray5[1] = 1;
        byArray5[4] = 2;
        byArray5[5] = 2;
        byArrayArray3[1] = byArray5;
        byte[] byArray6 = new byte[6];
        byArray6[0] = 2;
        byArray6[1] = 2;
        byArray6[4] = 1;
        byArray6[5] = 1;
        byArrayArray3[2] = byArray6;
        byArrayArray[1] = byArrayArray3;
        byArrayArray[2] = new byte[][]{{2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}};
        byArrayArray[3] = new byte[][]{{4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}};
        byArrayArray[4] = new byte[][]{{4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}};
        b = byArrayArray;
        byte[][][] byArrayArray4 = new byte[5][][];
        byte[][] byArrayArray5 = new byte[3][];
        byte[] byArray7 = new byte[8];
        byArray7[2] = 1;
        byArray7[3] = 1;
        byArray7[6] = 2;
        byArray7[7] = 2;
        byArrayArray5[0] = byArray7;
        byte[] byArray8 = new byte[8];
        byArray8[0] = 1;
        byArray8[1] = 1;
        byArray8[4] = 2;
        byArray8[5] = 2;
        byArrayArray5[1] = byArray8;
        byte[] byArray9 = new byte[8];
        byArray9[0] = 2;
        byArray9[1] = 2;
        byArray9[4] = 1;
        byArray9[5] = 1;
        byArrayArray5[2] = byArray9;
        byArrayArray4[0] = byArrayArray5;
        byte[][] byArrayArray6 = new byte[3][];
        byte[] byArray10 = new byte[8];
        byArray10[2] = 1;
        byArray10[3] = 1;
        byArray10[6] = 2;
        byArray10[7] = 2;
        byArrayArray6[0] = byArray10;
        byte[] byArray11 = new byte[8];
        byArray11[0] = 1;
        byArray11[1] = 1;
        byArray11[4] = 2;
        byArray11[5] = 2;
        byArrayArray6[1] = byArray11;
        byte[] byArray12 = new byte[8];
        byArray12[0] = 2;
        byArray12[1] = 2;
        byArray12[4] = 1;
        byArray12[5] = 1;
        byArrayArray6[2] = byArray12;
        byArrayArray4[1] = byArrayArray6;
        byArrayArray4[2] = new byte[][]{{2, 2, 2, 2, 3, 3, 3, 3}, {2, 2, 2, 2, 3, 3, 3, 3}, {2, 2, 2, 2, 3, 3, 3, 3}};
        byArrayArray4[3] = new byte[][]{{4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4}};
        byArrayArray4[4] = new byte[][]{{4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4, 4, 4}};
        c = byArrayArray4;
        byte[][][] byArrayArray7 = new byte[5][][];
        byte[][] byArrayArray8 = new byte[3][];
        byte[] byArray13 = new byte[6];
        byArray13[2] = 1;
        byArray13[3] = 1;
        byArray13[4] = 2;
        byArray13[5] = 2;
        byArrayArray8[0] = byArray13;
        byte[] byArray14 = new byte[6];
        byArray14[0] = 1;
        byArray14[1] = 1;
        byArray14[4] = 2;
        byArray14[5] = 2;
        byArrayArray8[1] = byArray14;
        byte[] byArray15 = new byte[6];
        byArray15[0] = 2;
        byArray15[1] = 2;
        byArray15[4] = 1;
        byArray15[5] = 1;
        byArrayArray8[2] = byArray15;
        byArrayArray7[0] = byArrayArray8;
        byte[][] byArrayArray9 = new byte[3][];
        byte[] byArray16 = new byte[6];
        byArray16[2] = 1;
        byArray16[3] = 1;
        byArray16[4] = 2;
        byArray16[5] = 2;
        byArrayArray9[0] = byArray16;
        byte[] byArray17 = new byte[6];
        byArray17[0] = 1;
        byArray17[1] = 1;
        byArray17[4] = 2;
        byArray17[5] = 2;
        byArrayArray9[1] = byArray17;
        byte[] byArray18 = new byte[6];
        byArray18[0] = 2;
        byArray18[1] = 2;
        byArray18[4] = 1;
        byArray18[5] = 1;
        byArrayArray9[2] = byArray18;
        byArrayArray7[1] = byArrayArray9;
        byArrayArray7[2] = new byte[][]{{2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}, {2, 2, 2, 3, 3, 3}};
        byArrayArray7[3] = new byte[][]{{4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}};
        byArrayArray7[4] = new byte[][]{{4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}, {4, 4, 4, 4, 4, 4}};
        d = byArrayArray7;
    }

    public ac(int n2, int n3, int n4, String string, int n5, int n6, int n7, int n8) {
        this.dx = 0;
        this.di = n4;
        this.cu = 1;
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
        this.cG = 0;
        this.M = 0;
        this.be = -1;
        this.bd = -1;
        this.N = 5;
        this.bi = 3;
        this.C = 70;
        this.bn = 0;
        this.bo = -2;
        this.A = ak.c(60, 85);
        this.D = 50;
        switch (n4) {
            case 5: 
            case 19: {
                this.z = c;
                break;
            }
            case 3: {
                this.z = b;
                break;
            }
            case 8: {
                this.z = b;
                this.D = 80;
                break;
            }
            case 10: {
                this.z = d;
            }
        }
        this.cY = dx.a();
    }

    public final void a(bx bx2) {
        if (!this.dj) {
            if (this.cx == 2 && fa.de != null) {
                cg.a(bx2, fa.dp, this.aY, this.aZ - this.bj - this.a - this.be - 20 - 30, 2);
                bx2.a(fa.de, this.aY, this.aZ - this.bj - this.J - this.be - 20, 33);
            }
            this.f(bx2, this.aY, this.aZ);
            this.h(bx2, this.aY, this.aZ);
            this.f(bx2);
            fe fe2 = bk.c((short)this.B);
            int n2 = this.cF;
            if (n2 > this.z.length - 1) {
                n2 = 0;
            }
            if (this.ba > this.z[n2][this.cG > 2 ? 2 : this.cG].length - 1) {
                this.ba = 0;
            }
            bx2.a(fa.db, this.aY, this.aZ - this.bj - this.a, 3);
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
                int n3 = 0;
                int n4 = this.z[n2][this.cG > 2 ? 2 : this.cG][this.ba] * this.be;
                if (this.B > 92) {
                    n3 = this.z[n2][this.cG > 2 ? 2 : this.cG][this.ba] / 3 * this.bd;
                    n4 = this.z[n2][this.cG > 2 ? 2 : this.cG][this.ba] % 3 * this.be;
                }
                bx2.a(fe2.a, n3, n4, this.bd, this.be, this.cG > 2 ? 2 : 0, this.aY, this.aZ - 8 - this.bj - this.J, 33);
                this.dR = true;
            } else {
                this.dR = false;
            }
            this.a(bx2, this.aY - 1, this.aZ - this.bo - this.bj + this.bk - this.be - 20, 2);
            this.g(bx2, this.aY, this.aZ);
            this.e(bx2);
            super.a(bx2);
        }
    }

    public final void a() {
        long l2;
        long l3;
        super.a();
        if (!this.cW && (l3 = (l2 = dx.a()) - this.cY) >= 5000L) {
            this.cY = l2;
            q.a().c((short)this.ct);
        }
        this.I();
        this.a_();
        if (this.cF == 4) {
            this.a += 3;
            if (this.a > 11) {
                this.a = 11;
            }
        } else {
            this.a = 0;
        }
        if (!this.H() || this.bH) {
            return;
        }
        this.b_();
        if (this.cF != 4 && this.cF != 3 && this.cF != 2) {
            if (this.cU && !this.dq) {
                if (this.E > 0) {
                    if (!this.dE) {
                        this.p();
                    }
                } else if (!this.u()) {
                    this.q();
                }
            } else if (!this.dE) {
                this.o();
            }
        }
        int n2 = fu.q.a(this.aY + this.bb, this.aZ + this.bc);
        if (!this.dE) {
            this.g(this.M, n2);
        }
        if (this.cx == 2 && fa.de == null) {
            if (this.dm > 0) {
                --this.dm;
            }
            if (this.dm <= 0) {
                q.a().d((short)9999);
                this.dm = 120;
            }
        }
    }
}

