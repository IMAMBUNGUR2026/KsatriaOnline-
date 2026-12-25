/*
 * Decompiled with CFR 0.152.
 */
public final class dj
extends p {
    public static el a = new el();
    private int i;
    private int j;
    private int k = 230;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private bt r;
    private bt s;
    private bt t;
    private bt u;
    private bt v;
    private bt w;
    private bt x;
    private bt y;
    private bt z;
    private bt A;
    private fm B = new fm();
    private static byte C = 0;
    private static byte D = 1;
    private byte E;
    private int F = fm.aM;
    private int G = 0;
    public short b;
    public String g = "";
    public String[] h;
    private bw H;

    public final void a(p p2) {
        if (fu.a != this) {
            super.a(p2);
        }
        if (!fu.B) {
            this.o = 0;
            this.H = (bw)a.a("" + this.o);
        } else {
            this.o = -1;
        }
        this.B.aY = null;
        this.H = null;
    }

    public dj() {
        if (fu.D) {
            this.k = 160;
        }
        this.n = 12;
        this.l = 6;
        this.m = 2;
        this.i = fu.Z - this.k / 2;
        this.j = fu.aa - this.k / 2;
        if (!fu.B) {
            this.j -= bt.k / 2;
        }
        this.p = this.i + this.k / 2 - this.l * this.F / 2;
        this.q = this.j + (this.k / 3 << 1);
        this.r = new bt(df.aa, -1);
        this.s = new bt(df.Y, 0);
        this.t = new bt(df.bM, 0);
        this.u = new bt(df.aX, 1);
        this.v = new bt(df.bN, 2);
        this.w = new bt(df.aZ, 3);
        this.y = new bt(df.et, 4);
        this.x = new bt(df.bJ, 1);
        this.A = new bt(df.Z, 5, this);
        if (fu.B) {
            this.x.a(this.i + this.k / 2, this.j + this.k + bt.k / 2, null, this.x.a);
            this.r.a(this.i + this.k - 12, this.j + 10, cf.t, "");
        }
        this.z = new bt(df.al, 0, this);
        this.aa = this.A;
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
                dj dj2 = this;
                et et2 = new et("Info_Other_Player menu");
                et2.a(dj2.t);
                et2.a(dj2.u);
                if (bq.N == null || bq.N.b.c() < 5) {
                    et2.a(dj2.v);
                }
                et2.a(dj2.w);
                if (dj2.E == 0 && cs.w != 1) {
                    et2.a(dj2.y);
                }
                fu.p.a(et2, 2, df.aj, false, null);
            }
        }
        super.b(n2, n3);
    }

    public final void a(int n2, int n3) {
        a.a("" + this.o);
        switch (n2) {
            case 5: {
                q.a().n((byte)1);
            }
        }
    }

    public final void a_(int n2, int n3) {
        switch (n2) {
            case 1: {
                break;
            }
            case 0: {
                fu.h();
            }
        }
        super.a_(n2, n3);
    }

    public final void a(byte by2) {
        this.E = by2;
        if (by2 != D) {
            this.E = 0;
            if (!fu.B) {
                this.Z = this.r;
                this.Y = this.s;
                return;
            }
            this.Z = this.r;
        }
    }

    public final void a(bx bx2) {
        int n2;
        this.c.a(bx2);
        if (fu.a != this) {
            return;
        }
        fu.a(bx2);
        int n3 = this.j;
        int n4 = this.i;
        cg.a(bx2, n4, n3, this.k, this.k, this.f);
        o.j.a(bx2, String.valueOf(df.ad) + this.b + " + " + this.g, n4 += 3, n3 += fu.ab + 2, 0, false);
        n3 += this.n;
        if (this.h != null) {
            n2 = 0;
            while (n2 < this.h.length) {
                o.j.a(bx2, this.h[n2], n4, n3 + this.n * n2, 0, false);
                ++n2;
            }
        }
        cn.g.d(bx2, n4 + this.k / 2 + 65, n3 + 60);
        n2 = 0;
        while (n2 < af.a) {
            n3 = this.p + n2 % this.l * this.F;
            n4 = this.q + n2 / this.l * this.F;
            bw bw2 = (bw)a.a("" + n2);
            if (bw2 != null && bw2.O > -1) {
                bw2.a(bx2, n3 + fm.aM / 2, n4 + fm.aM / 2, fm.aM, 0, 0);
            }
            bx2.a(fm.bf[4]);
            bx2.b(n3, n4, this.F, this.F);
            n2 = (byte)(n2 + 1);
        }
        bx2.a(fm.bf[3]);
        if (this.o >= 0) {
            n2 = this.p + this.o % this.l * this.F;
            n3 = this.q + this.o / this.l * this.F;
            bx2.b(n2, n3, this.F, this.F);
            bx2.a(fm.bf[2]);
            bx2.b(n2 + 1, n3 + 1, this.F - 2, this.F - 2);
        }
        if (!fu.p.a && fu.s == null && fm.bi > fm.aX) {
            this.B.b(bx2, false);
        }
        super.a(bx2);
    }

    public final void a() {
        this.c.a();
        if (this.B.aY != null) {
            this.B.aY.c();
        }
        if (this.H != null) {
            bw bw2 = this.H;
            dj dj2 = this;
            if (fm.bi < fm.aX + 2 && ++fm.bi == fm.aX) {
                bw bw3 = bw2;
                dj dj3 = dj2;
                if (dj3.o < 0) {
                    fm.bi = 0;
                } else {
                    dj3.B.bj = null;
                    dj3.B.bk = null;
                    dj3.B.bl = null;
                    int n2 = dj3.o;
                    if (bw3 == null) {
                        fm.bi = 0;
                    } else if (bw3.b()) {
                        fm.bi = 0;
                    } else {
                        dj3.B.bq = bw3.s;
                        dj3.B.bs = dj3.p + n2 % dj3.l * dj3.F + fm.aM / 2 - dj3.B.bq / 2;
                        if (dj3.B.bs < 0) {
                            dj3.B.bs = 0;
                        }
                        if (dj3.B.bs + dj3.B.bq > fu.X) {
                            dj3.B.bs = fu.X - dj3.B.bq;
                        }
                        dj3.a(bw3);
                        dj3.B.bp = bw3.g;
                        dj3.B.bl = bw3.l;
                        dj3.B.bo = bw3.n;
                        dj3.B.br = bw3.N;
                        dj3.B.bu = bw3.J;
                    }
                }
            }
            if (dj2.B.bj == null && bw2 != null && bw2.u != 5) {
                if (bw2.k == null) {
                    if (bw2.o % 100 == 3) {
                        if (dj2.B.K == 0) {
                            q.a().a((byte)0, (byte)bw2.O);
                        }
                        ++bw2.o;
                    } else {
                        ++bw2.o;
                    }
                } else {
                    dj2.B.bu = bw2.J;
                    dj2.B.bj = bw2.k;
                    dj2.B.bm = bw2.m;
                    dj2.a(bw2);
                }
            }
        }
        if (this.B != null) {
            this.B.a();
        }
    }

    public final void d() {
        int n2 = this.o;
        if (this.B.aY != null) {
            if (fu.am[2]) {
                this.B.aY.e = this.B.aY.e > 0 ? (this.B.aY.e -= fu.ac) : 0;
                fu.d(2);
            } else if (fu.am[8]) {
                this.B.aY.e = this.B.aY.e < this.B.aY.g ? (this.B.aY.e += fu.ac) : this.B.aY.g;
                fu.d(8);
            }
        } else if (fu.am[2]) {
            if (this.o >= this.l) {
                this.o -= this.l;
            }
            fu.d(2);
        } else if (fu.am[8]) {
            if (this.o < af.a - this.l) {
                this.o += this.l;
            }
            fu.d(8);
        }
        if (fu.am[4]) {
            --this.o;
            fu.d(4);
        } else if (fu.am[6]) {
            ++this.o;
            fu.d(6);
        }
        if (n2 != this.o) {
            if (this.o >= 0) {
                this.o = (byte)cg.a(this.o, af.a - 1, false);
                fm.bi = 0;
                this.H = (bw)a.a("" + this.o);
            } else {
                this.o = -1;
            }
            this.B.aY = null;
        }
        super.d();
    }

    private void a(bw bw2) {
        int n2 = 2;
        this.B.bj = bw2.k;
        this.B.bu = bw2.J;
        this.B.bm = bw2.m;
        if (bw2.k != null) {
            n2 = 2 + bw2.k.length;
        }
        if (bw2.l != null) {
            n2 += bw2.l.length;
        }
        int n3 = this.o;
        this.B.bt = this.q + (n3 / this.l + 1) * this.F;
        if (fu.B) {
            if (this.B.bt + n2 * fu.ac > fu.Y) {
                this.B.bt = fu.Y - n2 * fu.ac;
            }
        } else if (this.B.bt + n2 * fu.ac > fu.Y - bt.k) {
            this.B.bt = fu.Y - bt.k - n2 * fu.ac;
        }
        if (this.E == D && fu.B && this.B.bt + n2 * fu.ac > this.j + this.k) {
            this.B.bt = this.j + this.k - n2 * fu.ac;
        }
        this.B.aY = null;
        if ((n2 + 1) * fu.ac > fm.U) {
            this.B.aY = new bp(this.B.bs, this.B.bt, this.B.bq, fm.U, 0, 0, (n2 + 1) * fu.ac - fm.U);
        }
        if (bw2.E == 1) {
            this.B.bq += bt.j / 2;
            this.B.bc = this.z;
            return;
        }
        this.B.bc = null;
        this.B.bg = 0;
        this.B.bh = 0;
    }

    public final void e() {
        if (this.B.aY != null && fu.c(this.B.aY.c, this.B.aY.d, this.B.aY.a, this.B.aY.b)) {
            this.B.aY.a();
        }
        if (fu.b(this.p, this.q, this.F * this.l, this.F * this.m)) {
            fu.T = false;
            byte by2 = (byte)((fu.af - this.p) / this.F + (fu.ag - this.q) / this.F * this.l);
            if (by2 >= 0 && by2 < af.a && by2 != this.o) {
                this.o = by2;
                fm.bi = 0;
                this.H = (bw)a.a("" + this.o);
                this.B.aY = null;
            }
        }
        super.e();
    }
}

