/*
 * Decompiled with CFR 0.152.
 */
public class bh
extends bi {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 4;
    public static final int f = 5;
    public static final int g = 6;
    public static final int h = 7;
    public static final int i = 8;
    public static final int j = 9;
    public static final int k = 10;
    public static final int l = 12;
    public static final int m = 13;
    public static final int n = 14;
    public static final int o = 15;
    public static final int p = 101;
    public static final int q = 83;
    public static final int r = 84;
    public static final int s = 16;
    public static final int t = 17;
    public static final int u = 18;
    public static final int v = 19;
    byte[][][] w;
    public int x;
    public int y;
    public int z;
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    int H;
    int I;
    int J;
    int K;
    int L;
    public static o M = new o();
    public static t N = new t("MainMonster VecCatalogyMonSter");
    public int O;
    public int P;
    public int Q;
    int R;
    int S;
    int T;
    int U;
    public int V;
    public int W = 0;
    public long X;
    public t Y = null;
    public byte Z;
    public String aa = "";
    public static short[] ab = new short[]{104, 103, 105, 106, 135};
    int ac;

    public void a(byte by2) {
    }

    public void a(int n2) {
    }

    public void a(boolean bl2) {
    }

    public boolean c_() {
        for (int i2 = 0; i2 < ab.length; ++i2) {
            if (this.y != ab[i2]) continue;
            return true;
        }
        return false;
    }

    public void a(long l2) {
    }

    public static void a(int n2, int n3, int n4, int n5) {
        al al2 = bh.b(n5);
        if (al2 == null) {
            s.b("khong lay dc catalogy " + n5);
        }
        switch (al2.d) {
            case 0: 
            case 1: 
            case 2: 
            case 4: 
            case 6: 
            case 9: {
                cx.a(new bs(n2, al2.a, al2.d, al2.e, n3, n4, al2.c, al2.b));
                break;
            }
            case 3: 
            case 5: 
            case 8: 
            case 10: {
                cx.a(new bq(n2, al2.a, al2.d, al2.e, n3, n4, al2.c, al2.b));
                break;
            }
            case 7: {
                cx.a(new br(n2, al2.a, al2.d, al2.e, n3, n4, al2.c, al2.b));
                break;
            }
            case 12: {
                cx.a(new bs(n2, al2.a, 12, al2.e, n3, n4, al2.c, al2.b));
                break;
            }
            case 13: {
                if (al2.a == 110) {
                    cx.a(new bt(n2, al2.a, 13, al2.e, n3, n4, al2.c, al2.b));
                    break;
                }
                cx.a(new bp(n2, al2.a, 13, al2.e, n3, n4, al2.c, al2.b));
                break;
            }
            case 14: {
                cx.a(new bu(n2, al2.a, 14, al2.e, n3, n4, al2.c, al2.b));
                break;
            }
            case 15: {
                cx.a(new bo(n2, al2.a, 14, al2.e, n3, n4, al2.c, al2.b));
                break;
            }
            case 16: {
                cx.a(new bs(n2, al2.a, 16, al2.e, n3, n4, al2.c, al2.b));
                break;
            }
            case 17: {
                cx.a(new bs(n2, al2.a, 17, al2.e, n3, n4, al2.c, al2.b));
                break;
            }
            case 19: {
                cx.a(new bq(n2, al2.a, 19, al2.e, n3, n4, al2.c, al2.b));
                break;
            }
            case 18: {
                cx.a(new bs(n2, al2.a, 18, al2.e, n3, n4, al2.c, al2.b));
                break;
            }
            default: {
                cx.a(new bs(n2, al2.a, 0, al2.e, n3, n4, al2.c, al2.b));
            }
        }
    }

    public void a_(n n2, int n3, int n4) {
        fi fi2 = ca.c((short)this.y);
        if (fi2.a != null) {
            if (this.R <= 0) {
                if (this.bl < 0) {
                    this.bm = p.b(fi2.a.a) / this.T;
                    this.bl = p.a(fi2.a.a);
                }
                this.R = this.bl;
                this.S = this.bm;
                if (this.R > 26) {
                    this.R = 26;
                }
                if (this.S > 26) {
                    this.S = 26;
                }
            }
            n2.a(fi2.a, this.bl / 2 - this.R / 2, 0, this.R, this.S, 0, n3, n4, 3, false);
        }
    }

    public void h() {
        if (this.dH && this.db != 4) {
            this.db = 4;
            this.be = eq.au;
        }
        if (this.eg && this.ef) {
            this.U();
        }
        this.Q();
        super.h();
    }

    public void b(n n2) {
        this.d(n2);
        this.d(n2, this.bg, this.bh);
    }

    public void b() {
        if (this.fh) {
            return;
        }
        ++this.bi;
        if (this.bi > this.w[this.db][this.dc > 2 ? 2 : this.dc].length - 1) {
            this.bi = 0;
            if (this.db == 3) {
                this.db = 0;
                this.bj = 0;
                this.bk = 0;
            }
            if (this.db == 2) {
                if (!this.c_()) {
                    this.db = 0;
                    this.bj = 0;
                    this.bk = 0;
                } else {
                    if (this.Z >= 0) {
                        this.Z = (byte)(this.Z - 1);
                    }
                    if (this.Z <= 0) {
                        this.db = 0;
                        this.bj = 0;
                        this.bk = 0;
                    }
                }
            }
        }
        if (this.db == 1 && this.bj == 0 && this.bk == 0) {
            this.db = 0;
            this.bi = 0;
        }
        if (this.C > 0) {
            --this.C;
        }
        if (!(!this.dH && this.db != 4 || this.cT != 3 && this.cT != 4)) {
            ++this.z;
            if (this.z > 600) {
                this.dg = true;
            }
        }
    }

    public static al b(int n2) {
        for (int i2 = 0; i2 < N.a(); ++i2) {
            al al2 = (al)N.a(i2);
            if (al2.a != n2) continue;
            return al2;
        }
        return null;
    }

    public void c() {
        if (this.cT == 5) {
            return;
        }
        if (this.ai() || this.aj()) {
            return;
        }
        if (this.el || this.bX || this.bY || this.em || this.en || this.fh) {
            return;
        }
        if (this.cT == 3 || this.cT == 4) {
            this.bn = this.F;
            this.bo = this.G;
            this.U();
            if (bi.c(this.bg, this.bh, this.bn, this.bo) <= gd.C / 2 && this.dQ) {
                if (this.cT == 3) {
                    cx.a(36, this.bg, this.bh - this.bm / 2);
                    gd.K = 103;
                } else if (this.cT == 4) {
                    for (int i2 = 0; i2 < 3; ++i2) {
                        int n2 = this.bm;
                        int n3 = this.bl;
                        if (this.bm <= 1) {
                            n2 = 40;
                        }
                        if (n3 <= 1) {
                            n3 = 40;
                        }
                        cx.a(36, this.bg + ez.h(n3 / 2), this.bh - this.bm / 2 + ez.h(n2 / 2));
                    }
                    gd.K = 110;
                }
                this.dg = true;
                this.dQ = false;
            }
        } else if (bi.c(this.bg, this.bh, this.D, this.E) > this.A + this.A / 2) {
            if (!bi.a(this) && !this.d(this.D, this.E, this.bl, this.bm)) {
                this.bg = this.D;
                this.bh = this.E;
                this.bn = this.D;
                this.bo = this.E;
            } else {
                this.bn = this.D;
                this.bo = this.E;
                this.U();
            }
        } else {
            if (!bi.a(this) && !this.d(this.D, this.E, this.bl, this.bm)) {
                this.bg = this.D;
                this.bh = this.E;
                this.bn = this.D;
                this.bo = this.E;
                return;
            }
            ++this.eY;
            if (this.db != 4) {
                if (this.dL > 0) {
                    this.eY = 0;
                    this.db = 0;
                    this.bj = 0;
                    this.bk = 0;
                    --this.dL;
                } else if (bi.c(this.bg + this.bj, this.bh + this.bk, cx.g.bg, cx.g.bh) < 50) {
                    if (this.db == 1) {
                        if (this.eY > this.x / 2 || ez.g(12) == 0 || bi.c(this.bg + this.bj, this.bh + this.bk, this.D, this.E) >= this.A - this.bq) {
                            this.eY = 0;
                            this.db = 0;
                            this.bj = 0;
                            this.bk = 0;
                            this.dc = this.bg > cx.g.bg ? 2 : 3;
                        }
                    } else if (this.db == 0 || ez.g(30) == 0) {
                        this.bj = 0;
                        this.bk = 0;
                        if (this.eY > this.x) {
                            this.eY = 0;
                            this.db = 1;
                            this.dc = ez.g(4);
                            this.p(this.bq - 2);
                        }
                        this.dc = this.bg > cx.g.bg ? 2 : 3;
                    }
                } else if (this.db == 1) {
                    if (this.eY > this.x || ez.g(16) == 0 || bi.c(this.bg + this.bj, this.bh + this.bk, this.D, this.E) >= this.A - this.bq) {
                        this.eY = 0;
                        this.db = 0;
                        this.bj = 0;
                        this.bk = 0;
                    }
                } else if (this.db == 0) {
                    this.bj = 0;
                    this.bk = 0;
                    if (this.eY > this.x / 2 || ez.g(12) == 0) {
                        this.eY = 0;
                        this.db = 1;
                        this.dc = ez.g(4);
                        this.p(this.bq);
                    }
                }
                if (bi.c(this.bg, this.bh, this.D, this.E) > this.A) {
                    int n4;
                    int n5 = ez.f(this.bg - this.D);
                    this.dc = n5 > (n4 = ez.f(this.bh - this.E)) ? (this.bg > this.D ? 2 : 3) : (this.bh > this.E ? 1 : 0);
                    this.p(this.bq);
                }
            }
        }
    }

    public void d() {
        if (this.cT == 5) {
            return;
        }
        ++this.eY;
        if (this.db != 4) {
            if (this.db == 1) {
                if (this.eY > this.x || ez.g(16) == 0) {
                    this.eY = 0;
                    this.db = 0;
                    this.bj = 0;
                    this.bk = 0;
                    bi bi2 = bi.a(this.do, (byte)0);
                    if (bi2 != null) {
                        this.dc = this.bg > bi2.bg ? 2 : 3;
                    }
                }
            } else if (this.db == 0) {
                this.bj = 0;
                this.bk = 0;
                if (this.eY > this.x / 2 || ez.g(12) == 0) {
                    this.eY = 0;
                    this.db = 1;
                    this.dc = ez.g(4);
                    this.o(this.bq);
                }
            }
        }
    }

    public void e() {
        if (this.cT == 5) {
            return;
        }
        if (this.bX) {
            return;
        }
        if (this.bY) {
            return;
        }
        if (this.Y != null && this.Y.a() > 0) {
            cc cc2 = (cc)this.Y.a(0);
            if (eq.au - this.X > (long)this.V) {
                this.do = cc2.a;
                cc2.h = this.dN;
                this.n();
                this.m();
            } else {
                bi bi2 = bi.a(cc2.a, cc2.b);
                if (bi2 == null) {
                    this.ds = false;
                    return;
                }
                this.bn = bi2.bg;
                this.bo = bi2.bh;
                int n2 = cc2.h.d;
                if (bi.c(this.bg + this.bj, this.bh + this.bk, bi2.bg, bi2.bh) <= n2) {
                    this.do = cc2.a;
                    this.n();
                    this.m();
                } else if (ez.f(this.bg - this.bn) >= 4 || ez.f(this.bh - this.bo) >= 4) {
                    this.aa();
                }
            }
        } else {
            bi bi3 = bi.a(this.do, (byte)0);
            if (bi3 == null) {
                this.ds = false;
                return;
            }
            this.bn = bi3.bg;
            this.bo = bi3.bh;
            if (bi.c(this.bg + this.bj, this.bh + this.bk, bi3.bg, bi3.bh) <= this.B) {
                this.bj = 0;
                this.bk = 0;
                this.db = 0;
                this.bn = this.bg;
                this.bo = this.bh;
                if (ez.g(30) == 0) {
                    this.C = 20;
                }
                this.dc = this.bg > bi3.bg ? 2 : 3;
            } else if (ez.f(this.bg - this.bn) >= 4 || ez.f(this.bh - this.bo) >= 4) {
                this.aa();
            }
        }
    }

    public void f() {
        if (this.Y != null && this.Y.a() > 0) {
            cc cc2 = (cc)this.Y.a(0);
            if (eq.au - this.X > (long)this.V) {
                this.do = cc2.a;
                cc2.h = this.dN;
                this.n();
                this.m();
            } else {
                bi bi2 = bi.a(cc2.a, cc2.b);
                if (bi2 == null) {
                    this.ds = false;
                    return;
                }
                this.bn = bi2.bg;
                this.bo = bi2.bh;
                if (bi.c(this.bg + this.bj, this.bh + this.bk, bi2.bg, bi2.bh) <= cc2.h.d) {
                    this.do = cc2.a;
                    this.n();
                    this.m();
                } else if (ez.f(this.bg - this.bn) >= 4 || ez.f(this.bh - this.bo) >= 4) {
                    this.aa();
                }
            }
        }
    }

    public void g() {
        this.j();
        this.ds = false;
        this.ab();
        this.P = 0;
        this.C = 0;
        this.Q = 5;
        this.bi = 0;
        this.db = 0;
        this.eY = 0;
        this.dH = false;
        this.H = 0;
        this.I = 0;
        this.bD = this.bE;
        this.dD.b();
        this.K = 0;
        this.J = 0;
    }

    public void i() {
        if (this.db == 4) {
            ++this.P;
            if (eq.at % 10 == 0 && this.ec >= 0 && this.dH && (eq.au - this.be) / 1000L > (long)this.ec) {
                this.g();
            }
            if (!this.dH) {
                this.bg += this.H;
                this.bh += this.I;
                if (this.J > 0) {
                    this.J -= 3;
                    if (this.J <= 0 && this.K > 2) {
                        this.K -= 2;
                        this.J = this.K;
                        if (ez.f(this.H) > 1) {
                            this.H -= this.H / ez.f(this.H);
                        }
                        if (ez.f(this.I) > 1) {
                            this.I -= this.I / ez.f(this.I);
                        }
                    }
                } else {
                    this.H >>= 1;
                    this.I >>= 1;
                }
                if (this.P >= this.Q) {
                    cx.a(11, this.bg, this.bh - this.bm / 4);
                    if (!this.ai() || !this.aj()) {
                        this.dH = true;
                    } else if (this.dZ < -10) {
                        this.dH = true;
                    }
                }
            }
            if (this.ai() || this.aj() || this.dG == 16) {
                --this.dZ;
                if (this.dZ > 0 && this.df < 70) {
                    int n2;
                    int n3;
                    int n4;
                    ++this.df;
                    if (ez.g(3) == 1) {
                        if (ez.g(2) == 1) {
                            gd.K = 103;
                        }
                        n4 = ez.d(1, 3);
                        for (n3 = 0; n3 < n4; ++n3) {
                            n2 = ez.h(25);
                            int n5 = ez.h(30);
                            cx.a(36, this.bg + n2, this.bh + n5 - this.bm / 3 + 10);
                            if (ez.g(3) != 1) continue;
                            cx.a(9, this.bg + n2, this.bh + n5 - this.bm / 3 + 10);
                        }
                    }
                    if (this.df >= 70) {
                        for (n4 = 0; n4 < 6; ++n4) {
                            n3 = ez.h(25);
                            n2 = ez.h(30);
                            cx.a(36, this.bg + n3, this.bh + n2 - this.bm / 3 + 10);
                            if (ez.g(3) != 1) continue;
                            cx.a(9, this.bg + n3, this.bh + n2 - this.bm / 2 + 10);
                        }
                        this.dg = true;
                    }
                }
            }
        } else if (this.bD <= 0) {
            this.bD = 0;
            this.db = 4;
            this.be = eq.au;
            this.ab();
        }
    }

    public void j() {
        boolean bl2;
        int n2 = 0;
        if (this.dG == 7) {
            this.bg = this.D;
            this.bh = this.E;
            return;
        }
        do {
            this.bg = this.D + ez.h(48);
            this.bh = this.E + ez.h(48);
            int n3 = eq.u.a(this.bg, this.bh);
            boolean bl3 = bl2 = n3 != 1 && n3 != -1;
            if (++n2 <= 15) continue;
            bl2 = true;
            this.bg = this.D;
            this.bh = this.E;
        } while (!bl2);
    }

    public void b(int n2, int n3, int n4, int n5) {
        this.be = eq.au;
        this.db = 4;
        this.bj = 0;
        this.bk = 0;
        this.H = n2;
        this.I = n3;
        this.J = n5;
        this.K = n5;
        this.Q = n4;
        this.dH = false;
        if (this.ai() || this.aj() || this.dG == 16) {
            this.H = 0;
            this.I = 0;
            this.J = 0;
            this.K = 0;
        }
    }

    public void k() {
        this.bj = 0;
        this.bk = 0;
        this.bn = this.bg;
        this.bo = this.bh;
    }

    public void l() {
        if (this.Y != null && this.Y.a() > 0) {
            cc cc2 = (cc)this.Y.a(0);
            cc2.h = this.dN;
        }
        this.m();
    }

    public void m() {
        if (this.Y != null && this.Y.a() > 0) {
            cc cc2 = (cc)this.Y.a(0);
            if (cc2 != null && cc2.h != null) {
                if (cc2.h.a == 124) {
                    cx.b(cc2.h.a, this.cP, (byte)1, this.Y, cc2.h.b);
                } else {
                    cx.a((int)cc2.h.a, this.cP, (byte)1, this.Y, cc2.h.b);
                }
            }
            this.Y = null;
        }
    }

    public void n() {
        this.db = 2;
        this.Z = (byte)ez.d(3, 5);
        this.ad();
        this.bi = 0;
    }

    public void o() {
    }

    public boolean p() {
        return this.dG == 17 || this.dG == 19 || this.dG == 18;
    }
}

