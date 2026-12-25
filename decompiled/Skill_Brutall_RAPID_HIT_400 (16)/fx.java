/*
 * Decompiled with CFR 0.152.
 */
public final class fx
extends p {
    public static eb a = new eb();
    public static fa b = new fa();
    public static el g = new el();
    private int j;
    private int k;
    private int l = 180;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private bt s;
    private bt t;
    private bt u;
    private bt v;
    private bt w;
    private bt x;
    private bt y;
    private bt z;
    private bt A;
    private bt B;
    private bt C;
    private fm D = new fm();
    public static byte h = 0;
    private static byte E = 1;
    public static byte i = (byte)100;
    private byte F;
    private int G = fm.aM;
    private int H = 0;
    private bw I;

    public final void a(p p2) {
        super.a(p2);
        if (!fu.B) {
            this.p = 0;
            this.I = (bw)g.a("" + (this.p + this.H));
        } else {
            this.p = -1;
        }
        this.D.aY = null;
        this.I = null;
    }

    public fx() {
        if (fu.D) {
            this.l = 160;
        }
        this.o = 12;
        this.m = 6;
        this.n = 2;
        this.j = fu.Z - this.l / 2;
        this.k = fu.aa - this.l / 2;
        if (!fu.B) {
            this.k -= bt.k / 2;
        }
        this.q = this.j + this.l / 2 - this.m * this.G / 2;
        this.r = this.k + (this.l / 3 << 1);
        this.s = new bt(df.aa, -1);
        this.t = new bt(df.Y, 0);
        this.u = new bt(df.bM, 0);
        this.v = new bt(df.aX, 1);
        this.w = new bt(df.bN, 2);
        this.x = new bt(df.aZ, 3);
        this.z = new bt(df.et, 4);
        this.y = new bt(df.bJ, 1);
        if (fu.B) {
            this.y.a(this.j + this.l / 2, this.k + this.l + bt.k / 2, null, this.y.a);
            this.s.a(this.j + this.l - 12, this.k + 10, cf.t, "");
        }
        this.A = new bt(df.al, 0, this);
        this.C = new bt(df.s, 1, this);
        this.B = new bt(df.r, 2, this);
        if (fu.B) {
            this.C.a(this.j + bt.j / 2, this.r - bt.k / 2, cf.v, this.C.a);
            this.B.a(this.j + bt.j / 2, this.r - bt.k / 2, cf.v, this.B.a);
        }
        if (!fu.B) {
            this.aa = this.C;
        }
    }

    public final void b(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (this.c.c != null) {
                    this.c.a(this.c.c);
                    break;
                }
                this.c.c();
                break;
            }
            case 0: {
                fx fx2 = this;
                et et2 = new et("Info_Other_Player menu");
                et2.a(fx2.u);
                et2.a(fx2.v);
                if (bq.N == null || bq.N.b.c() < 5) {
                    et2.a(fx2.w);
                }
                et2.a(fx2.x);
                if (fx2.F == 0 && cs.w != 1) {
                    et2.a(fx2.z);
                }
                fu.p.a(et2, 2, df.aj, false, null);
                break;
            }
            case 1: {
                q.a().c((byte)1, fx.b.cB);
            }
        }
        super.b(n2, n3);
    }

    public final void a(int n2, int n3) {
        bw bw2 = (bw)g.a("" + (this.p + this.H));
        switch (n2) {
            case 0: {
                if (bw2 == null) break;
                q.a().a(5, null, "", (short)fx.b.ct, bw2.O, (byte)0);
                String cfr_ignored_0 = "send buy fastion item to sv " + bw2.O + " " + fx.b.ct;
                return;
            }
            case 1: {
                this.H = 12;
                if (fu.B) break;
                this.aa = this.B;
                return;
            }
            case 2: {
                this.H = 0;
                if (fu.B) break;
                this.aa = this.C;
            }
        }
    }

    public final void a_(int n2, int n3) {
        switch (n2) {
            case 1: {
                q.a().a((byte)0, fx.b.cB);
                break;
            }
            case 0: {
                fu.g.a(fx.b.cB, "", "", (byte)0, true);
                fu.h();
                break;
            }
            case 2: {
                q.a().b((byte)1, fx.b.cB);
                break;
            }
            case 3: {
                q.a().a((byte)0, fx.b.cB, (byte)0, (short)0, 0);
                break;
            }
            case 4: {
                q.a().c((byte)0, fx.b.cB);
            }
        }
        super.a_(n2, n3);
    }

    public final void a(byte by2) {
        if (fu.B) {
            this.aa = null;
        }
        this.F = by2;
        if (by2 == E) {
            if (!fu.B) {
                this.Z = this.s;
                this.aa = this.y;
                this.Y = this.t;
                return;
            }
            this.aa = this.y;
        } else {
            this.F = 0;
            if (!fu.B) {
                this.Z = this.s;
                this.Y = this.t;
                return;
            }
        }
        this.Z = this.s;
    }

    public final void a(bx bx2) {
        this.c.a(bx2);
        if (fu.a != this) {
            return;
        }
        fu.a(bx2);
        int n2 = this.k;
        int n3 = this.j;
        cg.a(bx2, n3, n2, this.l, this.l, fx.b.cB);
        n3 += 10;
        n2 += fu.ab + 2;
        if (fx.b.cO != null) {
            b.a(bx2, n3 - 10 + this.l / 2, n2 + 7, -2);
            n2 += this.o;
        }
        o.j.a(bx2, String.valueOf(df.ad) + fx.b.by, n3, n2, 0, false);
        o.j.a(bx2, "HP: " + fx.b.br + "/" + fx.b.bs, n3, n2 += this.o, 0, false);
        if (a != null) {
            a.b(bx2, this.j + this.l / 2 + 30, this.k + 90 - fm.aM / 2 + 5, fm.aM / 2, 0);
        }
        b.b(bx2, this.j + this.l / 2, this.k + 90, 0);
        n2 = 0;
        while (n2 < af.a) {
            n3 = this.q + n2 % this.m * this.G;
            int n4 = this.r + n2 / this.m * this.G;
            bw bw2 = (bw)g.a("" + (n2 + this.H));
            if (bw2 != null) {
                if (bw2.O > -1) {
                    bw2.a(bx2, n3 + fm.aM / 2, n4 + fm.aM / 2, fm.aM, 0, 0);
                } else if (this.H < 12) {
                    bx2.a(fm.aP[6], 0, n2 * 20, 20, 20, 0, n3 + fm.aM / 2, n4 + fm.aM / 2, 3);
                }
            } else if (this.H < 12) {
                bx2.a(fm.aP[6], 0, n2 * 20, 20, 20, 0, n3 + fm.aM / 2, n4 + fm.aM / 2, 3);
            }
            bx2.a(fm.bf[4]);
            bx2.b(n3, n4, this.G, this.G);
            n2 = (byte)(n2 + 1);
        }
        bx2.a(fm.bf[3]);
        if (this.p >= 0) {
            n2 = this.q + this.p % this.m * this.G;
            n3 = this.r + this.p / this.m * this.G;
            bx2.b(n2, n3, this.G, this.G);
            bx2.a(fm.bf[2]);
            bx2.b(n2 + 1, n3 + 1, this.G - 2, this.G - 2);
        }
        if (fu.B) {
            if (this.H < 12) {
                this.C.a(bx2, this.j + bt.j / 2, this.r - bt.k / 2);
            } else {
                this.B.a(bx2, this.j + bt.j / 2, this.r - bt.k / 2);
            }
        }
        if (!fu.p.a && fu.s == null && fm.bi > fm.aX) {
            this.D.b(bx2, false);
        }
        super.a(bx2);
    }

    public final void a() {
        if (fu.B) {
            if (this.H < 12) {
                this.C.b();
            } else {
                this.B.b();
            }
        }
        if (b == null) {
            this.s.a();
        }
        this.c.a();
        if (this.D.aY != null) {
            this.D.aY.c();
        }
        if (this.I != null) {
            bw bw2 = this.I;
            fx fx2 = this;
            if (fm.bi < fm.aX + 2 && ++fm.bi == fm.aX) {
                bw bw3 = bw2;
                fx fx3 = fx2;
                if (fx3.p < 0) {
                    fm.bi = 0;
                } else {
                    fx3.D.bj = null;
                    fx3.D.bk = null;
                    fx3.D.bl = null;
                    int n2 = fx3.p;
                    if (bw3 == null) {
                        fm.bi = 0;
                    } else if (bw3.b()) {
                        fm.bi = 0;
                    } else {
                        fx3.D.bq = bw3.s;
                        fx3.D.bs = fx3.q + n2 % fx3.m * fx3.G + fm.aM / 2 - fx3.D.bq / 2;
                        if (fx3.D.bs < 0) {
                            fx3.D.bs = 0;
                        }
                        if (fx3.D.bs + fx3.D.bq > fu.X) {
                            fx3.D.bs = fu.X - fx3.D.bq;
                        }
                        fx3.a(bw3);
                        fx3.D.bp = bw3.g;
                        fx3.D.bl = bw3.l;
                        fx3.D.bo = bw3.n;
                        fx3.D.br = bw3.N;
                        fx3.D.bu = bw3.J;
                    }
                }
            }
            if (fx2.D.bj == null && bw2 != null && bw2.u != 5) {
                if (bw2.k == null) {
                    if (bw2.o % 100 == 3) {
                        if (fx2.D.K == 0) {
                            q.a().a((byte)0, (byte)bw2.O);
                        }
                        ++bw2.o;
                    } else {
                        ++bw2.o;
                    }
                } else {
                    fx2.D.bu = bw2.J;
                    fx2.D.bj = bw2.k;
                    fx2.D.bm = bw2.m;
                    fx2.a(bw2);
                }
            }
        }
        if (this.D != null) {
            this.D.a();
        }
    }

    public final void d() {
        int n2 = this.p;
        if (this.D.aY != null) {
            if (fu.am[2]) {
                this.D.aY.e = this.D.aY.e > 0 ? (this.D.aY.e -= fu.ac) : 0;
                fu.d(2);
            } else if (fu.am[8]) {
                this.D.aY.e = this.D.aY.e < this.D.aY.g ? (this.D.aY.e += fu.ac) : this.D.aY.g;
                fu.d(8);
            }
        } else if (fu.am[2]) {
            if (this.p >= this.m) {
                this.p -= this.m;
            }
            fu.d(2);
        } else if (fu.am[8]) {
            if (this.p < af.a - this.m) {
                this.p += this.m;
            }
            fu.d(8);
        }
        if (fu.am[4]) {
            --this.p;
            fu.d(4);
        } else if (fu.am[6]) {
            ++this.p;
            fu.d(6);
        }
        if (n2 != this.p) {
            if (this.p >= 0) {
                this.p = (byte)cg.a(this.p, af.a - 1, false);
                fm.bi = 0;
                this.I = (bw)g.a("" + (this.p + this.H));
            } else {
                this.p = -1;
            }
            this.D.aY = null;
        }
        super.d();
    }

    private void a(bw bw2) {
        int n2 = 2;
        this.D.bj = bw2.k;
        this.D.bu = bw2.J;
        this.D.bm = bw2.m;
        if (bw2.k != null) {
            n2 = 2 + bw2.k.length;
        }
        if (bw2.l != null) {
            n2 += bw2.l.length;
        }
        int n3 = this.p;
        this.D.bt = this.r + (n3 / this.m + 1) * this.G;
        if (fu.B) {
            if (this.D.bt + n2 * fu.ac > fu.Y) {
                this.D.bt = fu.Y - n2 * fu.ac;
            }
        } else if (this.D.bt + n2 * fu.ac > fu.Y - bt.k) {
            this.D.bt = fu.Y - bt.k - n2 * fu.ac;
        }
        if (this.F == E && fu.B && this.D.bt + n2 * fu.ac > this.k + this.l) {
            this.D.bt = this.k + this.l - n2 * fu.ac;
        }
        this.D.aY = null;
        if ((n2 + 1) * fu.ac > fm.U) {
            this.D.aY = new bp(this.D.bs, this.D.bt, this.D.bq, fm.U, 0, 0, (n2 + 1) * fu.ac - fm.U);
        }
        if (bw2.E == 1) {
            this.D.bq += bt.j / 2;
            this.D.bc = this.A;
            return;
        }
        this.D.bc = null;
        this.D.bg = 0;
        this.D.bh = 0;
    }

    public final void e() {
        if (this.D.aY != null && fu.c(this.D.aY.c, this.D.aY.d, this.D.aY.a, this.D.aY.b)) {
            this.D.aY.a();
        }
        if (fu.b(this.q, this.r, this.G * this.m, this.G * this.n)) {
            fu.T = false;
            byte by2 = (byte)((fu.af - this.q) / this.G + (fu.ag - this.r) / this.G * this.m);
            if (by2 >= 0 && by2 < af.a && by2 != this.p) {
                this.p = by2;
                fm.bi = 0;
                this.I = (bw)g.a("" + (this.p + this.H));
                this.D.aY = null;
            }
        }
        if (fu.T && fu.c(this.j + this.l / 2 - 25, this.k + 90 - 60, 50, 70)) {
            this.t.a();
            fu.T = false;
        }
        super.e();
    }
}

