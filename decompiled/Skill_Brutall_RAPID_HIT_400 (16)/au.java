/*
 * Decompiled with CFR 0.152.
 */
public class au
extends fa {
    byte[][][] z;
    public int A;
    public int B;
    private int a;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    private int b;
    private int c;
    int J;
    private int d;
    public static el K = new el();
    public static et L = new et("MainMonster VecCatalogyMonSter");
    public int M;
    private int e;
    private int f;
    private int g;
    private int h;
    int N;
    public int O;
    public long P;
    public et Q = null;
    private byte i;
    public String R = "";
    public static short[] S = new short[]{104, 103, 105, 106, 135};
    int T;

    public void a(int n2) {
    }

    public final boolean m() {
        int n2 = 0;
        while (n2 < S.length) {
            if (this.B == S[n2]) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    public void a(long l2) {
    }

    public static void a(int n2, int n3, int n4, int n5) {
        db db2 = au.b(n5);
        if (db2 == null) {
            String cfr_ignored_0 = "khong lay dc catalogy " + n5;
        }
        switch (db2.d) {
            case 0: 
            case 1: 
            case 2: 
            case 4: 
            case 6: 
            case 9: {
                cn.a(new cc(n2, db2.a, db2.d, db2.e, n3, n4, db2.c, db2.b));
                return;
            }
            case 3: 
            case 5: 
            case 8: 
            case 10: {
                cn.a(new ac(n2, db2.a, db2.d, db2.e, n3, n4, db2.c, db2.b));
                return;
            }
            case 7: {
                cn.a(new a(n2, db2.a, db2.d, db2.e, n3, n4, db2.c, db2.b));
                return;
            }
            case 12: {
                cn.a(new cc(n2, db2.a, 12, db2.e, n3, n4, db2.c, db2.b));
                return;
            }
            case 13: {
                if (db2.a == 110) {
                    cn.a(new cu(n2, db2.a, 13, db2.e, n3, n4, db2.c, db2.b));
                    return;
                }
                cn.a(new fv(n2, db2.a, 13, db2.e, n3, n4, db2.c, db2.b));
                return;
            }
            case 14: {
                cn.a(new cv(n2, db2.a, 14, db2.e, n3, n4, db2.c, db2.b));
                return;
            }
            case 15: {
                cn.a(new ba(n2, db2.a, 14, db2.e, n3, n4, db2.c, db2.b));
                return;
            }
            case 16: {
                cn.a(new cc(n2, db2.a, 16, db2.e, n3, n4, db2.c, db2.b));
                return;
            }
            case 17: {
                cn.a(new cc(n2, db2.a, 17, db2.e, n3, n4, db2.c, db2.b));
                return;
            }
            case 19: {
                cn.a(new ac(n2, db2.a, 19, db2.e, n3, n4, db2.c, db2.b));
                return;
            }
            case 18: {
                cn.a(new cc(n2, db2.a, 18, db2.e, n3, n4, db2.c, db2.b));
                return;
            }
        }
        cn.a(new cc(n2, db2.a, 0, db2.e, n3, n4, db2.c, db2.b));
    }

    public final void a(bx bx2, int n2, int n3) {
        fe fe2 = bk.c((short)this.B);
        if (fe2.a != null) {
            if (this.g <= 0) {
                if (this.bd < 0) {
                    this.be = aq.b(fe2.a.a) / this.N;
                    this.bd = aq.a(fe2.a.a);
                }
                this.g = this.bd;
                this.h = this.be;
                if (this.g > 26) {
                    this.g = 26;
                }
                if (this.h > 26) {
                    this.h = 26;
                }
            }
            bx2.a(fe2.a, this.bd / 2 - this.g / 2, 0, this.g, this.h, 0, n2, n3, 3);
        }
    }

    public void a() {
        if (this.dj && this.cF != 4) {
            this.cF = 4;
            this.aW = fu.ak;
        }
        if (this.dE && this.dD) {
            this.h();
        }
        this.I();
        super.a();
    }

    public void a(bx bx2) {
        this.h(bx2);
        this.e(bx2, this.aY, this.aZ);
    }

    public void b_() {
        if (this.dZ) {
            return;
        }
        ++this.ba;
        if (this.ba > this.z[this.cF][this.cG > 2 ? 2 : this.cG].length - 1) {
            this.ba = 0;
            if (this.cF == 3) {
                this.cF = 0;
                this.bb = 0;
                this.bc = 0;
            }
            if (this.cF == 2) {
                if (!this.m()) {
                    this.cF = 0;
                    this.bb = 0;
                    this.bc = 0;
                } else {
                    if (this.i >= 0) {
                        this.i = (byte)(this.i - 1);
                    }
                    if (this.i <= 0) {
                        this.cF = 0;
                        this.bb = 0;
                        this.bc = 0;
                    }
                }
            }
        }
        if (this.cF == 1 && this.bb == 0 && this.bc == 0) {
            this.cF = 0;
            this.ba = 0;
        }
        if (this.E > 0) {
            --this.E;
        }
        if (!(!this.dj && this.cF != 4 || this.cx != 3 && this.cx != 4)) {
            ++this.a;
            if (this.a > 600) {
                this.cK = true;
            }
        }
    }

    public static db b(int n2) {
        int n3 = 0;
        while (n3 < L.c()) {
            db db2 = (db)L.a(n3);
            if (db2.a == n2) {
                return db2;
            }
            ++n3;
        }
        return null;
    }

    public final void o() {
        if (this.cx == 5) {
            return;
        }
        if (this.q_() || this.w()) {
            return;
        }
        if (this.dJ || this.bH || this.bI || this.dK || this.dL || this.dZ) {
            return;
        }
        if (this.cx == 3 || this.cx == 4) {
            this.bf = this.H;
            this.bg = this.I;
            this.h();
            if (fa.c(this.aY, this.aZ, this.bf, this.bg) <= cs.l / 2 && this.dq) {
                if (this.cx == 3) {
                    cn.a(36, this.aY, this.aZ - this.be / 2);
                    cs.t = 103;
                } else if (this.cx == 4) {
                    int n2 = 0;
                    while (n2 < 3) {
                        int n3 = this.be;
                        int n4 = this.bd;
                        if (this.be <= 1) {
                            n3 = 40;
                        }
                        if (n4 <= 1) {
                            n4 = 40;
                        }
                        cn.a(36, this.aY + ak.g(n4 / 2), this.aZ - this.be / 2 + ak.g(n3 / 2));
                        ++n2;
                    }
                    cs.t = 110;
                }
                this.cK = true;
                this.dq = false;
                return;
            }
        } else {
            if (fa.c(this.aY, this.aZ, this.F, this.G) > this.C + this.C / 2) {
                if (!fa.c(this) && !fa.d(this.F, this.G, this.bd, this.be)) {
                    this.aY = this.F;
                    this.aZ = this.G;
                    this.bf = this.F;
                    this.bg = this.G;
                    return;
                }
                this.bf = this.F;
                this.bg = this.G;
                this.h();
                return;
            }
            if (!fa.c(this) && !fa.d(this.F, this.G, this.bd, this.be)) {
                this.aY = this.F;
                this.aZ = this.G;
                this.bf = this.F;
                this.bg = this.G;
                return;
            }
            ++this.dV;
            if (this.cF != 4) {
                if (this.dl > 0) {
                    this.dV = 0;
                    this.cF = 0;
                    this.bb = 0;
                    this.bc = 0;
                    --this.dl;
                } else if (fa.c(this.aY + this.bb, this.aZ + this.bc, cn.g.aY, cn.g.aZ) < 50) {
                    if (this.cF == 1) {
                        if (this.dV > this.A / 2 || ak.f(12) == 0 || fa.c(this.aY + this.bb, this.aZ + this.bc, this.F, this.G) >= this.C - this.bi) {
                            this.dV = 0;
                            this.cF = 0;
                            this.bb = 0;
                            this.bc = 0;
                            this.cG = this.aY > cn.g.aY ? 2 : 3;
                        }
                    } else if (this.cF == 0 || ak.f(30) == 0) {
                        this.bb = 0;
                        this.bc = 0;
                        if (this.dV > this.A) {
                            this.dV = 0;
                            this.cF = 1;
                            this.cG = ak.f(4);
                            this.c(this.bi - 2);
                        }
                        this.cG = this.aY > cn.g.aY ? 2 : 3;
                    }
                } else if (this.cF == 1) {
                    if (this.dV > this.A || ak.f(16) == 0 || fa.c(this.aY + this.bb, this.aZ + this.bc, this.F, this.G) >= this.C - this.bi) {
                        this.dV = 0;
                        this.cF = 0;
                        this.bb = 0;
                        this.bc = 0;
                    }
                } else if (this.cF == 0) {
                    this.bb = 0;
                    this.bc = 0;
                    if (this.dV > this.A / 2 || ak.f(12) == 0) {
                        this.dV = 0;
                        this.cF = 1;
                        this.cG = ak.f(4);
                        this.c(this.bi);
                    }
                }
                if (fa.c(this.aY, this.aZ, this.F, this.G) > this.C) {
                    int n5;
                    int n6 = ak.e(this.aY - this.F);
                    this.cG = n6 > (n5 = ak.e(this.aZ - this.G)) ? (this.aY > this.F ? 2 : 3) : (this.aZ > this.G ? 1 : 0);
                    this.c(this.bi);
                }
            }
        }
    }

    public final void p() {
        if (this.cx == 5) {
            return;
        }
        ++this.dV;
        if (this.cF != 4) {
            if (this.cF == 1) {
                if (this.dV > this.A || ak.f(16) == 0) {
                    this.dV = 0;
                    this.cF = 0;
                    this.bb = 0;
                    this.bc = 0;
                    fa fa2 = fa.a(this.cQ, (byte)0);
                    if (fa2 != null) {
                        if (this.aY > fa2.aY) {
                            this.cG = 2;
                            return;
                        }
                        this.cG = 3;
                        return;
                    }
                }
            } else if (this.cF == 0) {
                this.bb = 0;
                this.bc = 0;
                if (this.dV > this.A / 2 || ak.f(12) == 0) {
                    this.dV = 0;
                    this.cF = 1;
                    this.cG = ak.f(4);
                    this.h(this.bi);
                }
            }
        }
    }

    public void q() {
        if (this.cx == 5) {
            return;
        }
        if (this.bH) {
            return;
        }
        if (this.bI) {
            return;
        }
        if (this.Q != null && this.Q.c() > 0) {
            bf bf2 = (bf)this.Q.a(0);
            if (fu.ak - this.P > (long)this.O) {
                this.cQ = bf2.a;
                bf2.g = this.dn;
                this.t();
                this.s();
                return;
            }
            fa fa2 = fa.a(bf2.a, bf2.b);
            if (fa2 == null) {
                this.cU = false;
                return;
            }
            this.bf = fa2.aY;
            this.bg = fa2.aZ;
            int n2 = bf2.g.c;
            if (fa.c(this.aY + this.bb, this.aZ + this.bc, fa2.aY, fa2.aZ) <= n2) {
                this.cQ = bf2.a;
                this.t();
                this.s();
                return;
            }
            if (ak.e(this.aY - this.bf) >= 4 || ak.e(this.aZ - this.bg) >= 4) {
                this.p_();
                return;
            }
        } else {
            fa fa3 = fa.a(this.cQ, (byte)0);
            if (fa3 == null) {
                this.cU = false;
                return;
            }
            this.bf = fa3.aY;
            this.bg = fa3.aZ;
            if (fa.c(this.aY + this.bb, this.aZ + this.bc, fa3.aY, fa3.aZ) <= this.D) {
                this.bb = 0;
                this.bc = 0;
                this.cF = 0;
                this.bf = this.aY;
                this.bg = this.aZ;
                if (ak.f(30) == 0) {
                    this.E = 20;
                }
                if (this.aY > fa3.aY) {
                    this.cG = 2;
                    return;
                }
                this.cG = 3;
                return;
            }
            if (ak.e(this.aY - this.bf) >= 4 || ak.e(this.aZ - this.bg) >= 4) {
                this.p_();
            }
        }
    }

    public final void r() {
        au au2 = this;
        int n2 = 0;
        if (au2.di == 7) {
            au2.aY = au2.F;
            au2.aZ = au2.G;
        } else {
            int n3;
            do {
                au2.aY = au2.F + ak.g(48);
                au2.aZ = au2.G + ak.g(48);
                n3 = fu.q.a(au2.aY, au2.aZ);
                int n4 = n3 = n3 != 1 && n3 != -1 ? 1 : 0;
                if (++n2 <= 15) continue;
                n3 = 1;
                au2.aY = au2.F;
                au2.aZ = au2.G;
            } while (n3 == 0);
        }
        this.cU = false;
        this.M();
        this.e = 0;
        this.E = 0;
        this.f = 5;
        this.ba = 0;
        this.cF = 0;
        this.dV = 0;
        this.dj = false;
        this.b = 0;
        this.c = 0;
        this.br = this.bs;
        this.df.d();
        this.d = 0;
        this.J = 0;
    }

    public void a_() {
        if (this.cF == 4) {
            ++this.e;
            if (fu.aj % 10 == 0 && this.dA >= 0 && this.dj && (fu.ak - this.aW) / 1000L > (long)this.dA) {
                this.r();
            }
            if (!this.dj) {
                this.aY += this.b;
                this.aZ += this.c;
                if (this.J > 0) {
                    this.J -= 3;
                    if (this.J <= 0 && this.d > 2) {
                        this.d -= 2;
                        this.J = this.d;
                        if (ak.e(this.b) > 1) {
                            this.b -= this.b / ak.e(this.b);
                        }
                        if (ak.e(this.c) > 1) {
                            this.c -= this.c / ak.e(this.c);
                        }
                    }
                } else {
                    this.b >>= 1;
                    this.c >>= 1;
                }
                if (this.e >= this.f) {
                    cn.a(11, this.aY, this.aZ - this.be / 4);
                    if (!this.q_() || !this.w()) {
                        this.dj = true;
                    } else if (this.dx < -10) {
                        this.dj = true;
                    }
                }
            }
            if (this.q_() || this.w() || this.di == 16) {
                --this.dx;
                if (this.dx > 0 && this.cJ < 70) {
                    int n2;
                    int n3;
                    int n4;
                    ++this.cJ;
                    if (ak.f(3) == 1) {
                        if (ak.f(2) == 1) {
                            cs.t = 103;
                        }
                        n4 = ak.c(1, 3);
                        n3 = 0;
                        while (n3 < n4) {
                            n2 = ak.g(25);
                            int n5 = ak.g(30);
                            cn.a(36, this.aY + n2, this.aZ + n5 - this.be / 3 + 10);
                            if (ak.f(3) == 1) {
                                cn.a(9, this.aY + n2, this.aZ + n5 - this.be / 3 + 10);
                            }
                            ++n3;
                        }
                    }
                    if (this.cJ >= 70) {
                        n4 = 0;
                        while (n4 < 6) {
                            n3 = ak.g(25);
                            n2 = ak.g(30);
                            cn.a(36, this.aY + n3, this.aZ + n2 - this.be / 3 + 10);
                            if (ak.f(3) == 1) {
                                cn.a(9, this.aY + n3, this.aZ + n2 - this.be / 2 + 10);
                            }
                            ++n4;
                        }
                        this.cK = true;
                        return;
                    }
                }
            }
        } else if (this.br <= 0) {
            this.br = 0;
            this.cF = 4;
            this.aW = fu.ak;
            this.M();
        }
    }

    public final void b(int n2, int n3, int n4, int n5) {
        this.aW = fu.ak;
        this.cF = 4;
        this.bb = 0;
        this.bc = 0;
        this.b = n2;
        this.c = n3;
        this.J = n5;
        this.d = n5;
        this.f = n4;
        this.dj = false;
        if (this.q_() || this.w() || this.di == 16) {
            this.b = 0;
            this.c = 0;
            this.J = 0;
            this.d = 0;
        }
    }

    public final void s() {
        if (this.Q != null && this.Q.c() > 0) {
            bf bf2 = (bf)this.Q.a(0);
            if (bf2 != null && bf2.g != null) {
                if (bf2.g.a == 124) {
                    cn.a(this.ct, (byte)1);
                } else {
                    cn.a((int)bf2.g.a, this.ct, (byte)1, this.Q, bf2.g.b);
                }
            }
            this.Q = null;
        }
    }

    public final void t() {
        this.cF = 2;
        this.i = (byte)ak.c(3, 5);
        this.N();
        this.ba = 0;
    }

    public final boolean u() {
        return this.di == 17 || this.di == 19 || this.di == 18;
    }
}

