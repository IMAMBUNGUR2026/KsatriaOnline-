/*
 * Decompiled with CFR 0.152.
 */
public final class ds
extends fm {
    private ga c = new ga();
    private int d;
    private int e;
    private int f;
    static ds a;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k = 0;
    private bt l;
    private bt m;
    private bt n;
    private bt o;
    private int p;
    private int q;
    public static String[] b;
    private et r = new et("TabQuest vecListCmd");
    private ex s;
    private boolean t = false;
    private int u = 0;

    static {
        b = null;
    }

    public ds() {
        this.K = (byte)4;
        a = this;
        this.X = "";
        this.j = fu.ac;
        if (fu.B) {
            this.j = fu.ab;
        }
        this.V = this.L + fm.aM + fm.aN * 3;
        this.W = 0 + fu.Y / 5 + fm.aM;
        this.b();
        this.l = new bt(df.az, 0, this);
        this.m = new bt(df.ay, 1, this);
        this.n = new bt(df.ag, -1, this);
        this.o = new bt(df.at, 2, this);
        int n2 = fm.aW + this.N;
        int n3 = fm.aV;
        this.o.a(n3 + fm.aU / 2, n2 - 15, null, this.o.a);
        if (fm.aZ) {
            this.o.a(this.o.h, n2 - 10, cf.v, this.o.a);
        }
        if (fu.B) {
            this.n.a = df.aa;
        }
    }

    public final void b() {
        this.a(true);
        this.g = (fm.S - (this.h << 1)) / 2;
        if (!fu.B) {
            this.Z = this.n;
        }
        this.bp = null;
        this.bj = null;
        this.bl = null;
        this.s = null;
        this.aY = null;
        super.b();
    }

    public final void c() {
        fm.aO = 0;
        this.d = 0;
        super.c();
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                r.b().c();
                break;
            }
            case 1: {
                ex ex2 = this.f();
                if (ex2 == null) break;
                fu.a(ex2);
                break;
            }
            case -1: {
                this.c();
                break;
            }
            case 2: {
                if (this.s == null) {
                    return;
                }
                fu.c(String.valueOf(df.aF) + this.s.k, new bt(df.at, 3, this));
                break;
            }
            case 3: {
                if (this.s == null) {
                    return;
                }
                q.a().a((short)this.s.f, (byte)(!this.s.j ? 1 : 0), (byte)2);
                this.a(true);
                fu.j();
            }
        }
        super.a(n2, n3);
    }

    private ex f() {
        ex ex2;
        block12: {
            int n2;
            block11: {
                Object var1_3 = null;
                n2 = ex.c.c();
                if (this.d < 0 || this.d >= n2 + ex.d.c()) {
                    return null;
                }
                if (this.d >= n2) break block11;
                ex2 = (ex)ex.c.a(this.d);
                ((ex)ex.c.a(this.d)).n = ex2.l;
                if (ex2.e == 0 || ex2.e == 1) {
                    ex2.n = String.valueOf(ex2.n) + "\n " + df.cO;
                    int n3 = 0;
                    while (n3 < ex2.o.length) {
                        String string = "";
                        if (ex2.e == 1) {
                            db db2 = au.b(ex2.o[n3]);
                            if (db2 != null) {
                                string = db2.e;
                            }
                        } else if (b != null) {
                            string = b[ex2.o[n3]];
                        }
                        ex2.n = String.valueOf(ex2.n) + "\n " + string + (string.equals("") ? "" : ": ") + ex2.q[n3] + "/" + ex2.p[n3];
                        ++n3;
                    }
                }
                break block12;
            }
            ex2 = (ex)ex.d.a(this.d - n2);
            ((ex)ex.d.a(this.d - n2)).n = ex2.l;
            if (ex2.e != 0 && ex2.e != 1) break block12;
            ex2.n = String.valueOf(ex2.n) + "\n " + df.cO;
            int n4 = 0;
            while (n4 < ex2.o.length) {
                String string = null;
                if (ex2.e == 1) {
                    db db3;
                    string = "";
                    if (au.b(ex2.o[n4]) != null && (db3 = au.b(ex2.o[n4])) != null) {
                        string = db3.e;
                    }
                } else {
                    string = b[ex2.o[n4]];
                }
                ex2.n = String.valueOf(ex2.n) + "\n " + string + (string.equals("") ? "" : ": ") + ex2.q[n4] + "/" + ex2.p[n4];
                ++n4;
            }
        }
        return ex2;
    }

    private void h() {
        if (fm.aU == 0) {
            return;
        }
        this.r.d();
        this.s = this.f();
        if (this.s != null) {
            this.bp = this.s.k;
            this.bj = o.j.a(this.s.n, fm.aU - 8);
            int n2 = this.s.n.length() * fu.ac - (fm.U - (bt.k << 1));
            if (n2 < 0) {
                n2 = 0;
            }
            this.aY = new bp(fm.aV, fm.aW, fm.aU, fm.U, 0, 0, n2);
            if (fu.B) {
                this.r.a(this.o);
            }
            this.bl = null;
            return;
        }
        this.bp = null;
        this.bj = null;
        this.bl = null;
        this.s = null;
    }

    public final void a(bx bx2) {
        int n2;
        int n3 = this.L + fm.aM + fm.aN * 3 + this.g;
        int n4 = 0 + fu.Y / 5 + fm.aN;
        if (this.k == 0) {
            ds.a(bx2, n3 + this.h, n4 - 1, this.h);
            o.j.a(bx2, df.gA[1], n3 + this.h + this.h / 2, n4 + fm.aM / 2 - 7, 2, false);
        } else {
            ds.a(bx2, n3, n4 - 1, this.h);
            o.j.a(bx2, df.gA[0], n3 + this.h / 2, n4 + fm.aM / 2 - 7, 2, false);
            n3 += this.h;
        }
        this.i = n3;
        int n5 = this.h;
        int n6 = n4 - 1;
        int n7 = this.i;
        Object object = bx2;
        if (fu.C) {
            fm.c((bx)object, n7, n6, n5, 32, 2);
        } else {
            n2 = 0;
            while (n2 <= n5 / 32) {
                if (n2 == 0) {
                    ((bx)object).a(fm.aP[9], n7, n6, 0);
                } else if (n2 == n5 / 32) {
                    ((bx)object).a(fm.aP[9], 0, 0, 32, 32, 2, n7 + n5 - 32, n6, 0);
                } else {
                    ((bx)object).a(fm.aP[2], n7 + (n2 << 5), n6, 0);
                }
                ++n2;
            }
        }
        object = o.f;
        if (fm.aO == 0) {
            object = o.j;
        }
        ((o)object).a(bx2, df.gA[this.k], this.i + this.h / 2, n4 + fm.aM / 2 - 7, 2, false);
        bx2.d(this.V, this.W, fm.S, fm.T);
        bx2.a(0, -p.e.b);
        n4 = this.W + 4;
        int n8 = this.V + 4;
        n5 = 0;
        if (this.e == 0) {
            n6 = n4 + fm.aN;
            n7 = n8 + fm.S / 2 - 4;
            bx bx3 = bx2;
            o.j.a(bx3, df.fu, n7, n6, 2, false);
            n4 += this.j;
        } else if (this.k == 1) {
            n7 = 0;
            while (n7 < ex.b.c()) {
                if (fm.aO == 1 && this.d == n7) {
                    bx2.a(cg.ak, 0, 0, 12, 16, 4, n8 - fu.aj % 3, n4, 0);
                }
                ex ex2 = (ex)ex.b.a(n7);
                o.f.a(bx2, ex2.k, n8 + 18, n4, 0, true);
                if (fm.aO == 1 && this.d == n7) {
                    n2 = 0;
                    while (n2 < ex2.m.length) {
                        o.j.a(bx2, ex2.m[n2], n8 + 25, n4 += fu.ac, 0, true);
                        ++n2;
                    }
                }
                n4 += this.j;
                ++n5;
                ++n7;
            }
        } else {
            if (ex.c.c() > 0) {
                cg.a(bx2, df.ao, n8, n4, 0);
                n4 += this.j;
                n7 = 0;
                while (n7 < ex.c.c()) {
                    if (fm.aO == 1 && this.d == n5) {
                        bx2.a(cg.ak, 0, 0, 12, 16, 4, n8 - fu.aj % 3, n4, 0);
                    }
                    ex ex3 = (ex)ex.c.a(n7);
                    o.f.a(bx2, ex3.k, n8 + 18, n4, 0, false);
                    n4 += this.j;
                    ++n5;
                    ++n7;
                }
            }
            if (ex.d.c() > 0) {
                cg.a(bx2, df.ap, n8, n4, 0);
                n4 += this.j;
                n7 = 0;
                while (n7 < ex.d.c()) {
                    ex ex4 = (ex)ex.d.a(n7);
                    if (fm.aO == 1 && this.d == n5) {
                        bx2.a(cg.ak, 0, 0, 12, 16, 4, n8 - fu.aj % 3, n4, 0);
                    }
                    o.f.a(bx2, ex4.k, n8 + 18, n4, 0, false);
                    n4 += this.j;
                    ++n5;
                    ++n7;
                }
            }
        }
        n4 += this.j / 2;
        if (fm.aO == 1 && this.d == n5) {
            bx2.a(fm.bf[3]);
            bx2.c(this.V + fm.S / 2 - 49, n4 - 1, 98, 18);
        }
        this.p = this.V + fm.S / 2 - 48;
        this.q = n4;
        if (fu.C) {
            fm.c(bx2, this.p, this.q, 96, 16, 4);
        } else {
            n7 = 0;
            while (n7 < 4) {
                bx2.a(fm.aP[8], 0, 0, 24, 16, 0, this.p + n7 * 24, this.q, 0);
                ++n7;
            }
        }
        o.j.a(bx2, df.aq, this.V + fm.S / 2, n4 + 2, 2, false);
        if (fm.aU > 0 && fm.aO == 1 && this.bp != null) {
            bx bx4 = bx2;
            ds ds2 = this;
            ev.g = 10;
            fu.a(bx4);
            n5 = fm.aV;
            n4 = n2 = fm.aW;
            fm.a(bx4, n5 + fm.aU / 2, n4 + fm.aM / 2 - 5, fm.aU, ds2.bp, ds2.br);
            bx4.d(n5 + 1, n4 + 1, fm.aU - 2, ds2.N - 2);
            fu.a(bx4);
            ds2.c.a(ds2.bj.length + 2, fu.ac + 2, n5, (n4 += fm.aM - fu.ac + fu.ac / 4) + fm.aM + 2 - (fu.ac << 1), fm.aU, fm.U + fu.ac, true, 1);
            ds2.c.a(bx4, n5, n4 + fm.aM + 2 - fu.ac, fm.aU, fm.U - fm.aM - 2 - bt.k / 2);
            if (ds2.bj != null) {
                n6 = 0;
                while (n6 < ds2.bj.length) {
                    if (ds2.bj[n6] != null) {
                        o o2 = null;
                        o2 = ds2.bm != null ? fm.a(ds2.bm[n6]) : o.j;
                        o2.a(bx4, ds2.bj[n6], n5 + 4, n4 + 2 + (n6 + 1) * fu.ac, 0, true);
                        if (ds2.bk != null) {
                            int n9 = o2.a(ds2.bj[n6]) + 5;
                            o2 = fm.a(ds2.bn[n6]);
                            o2.a(bx4, ds2.bk[n6], n5 + n9 + 4, n4 + 2 + (n6 + 1) * fu.ac, 0, true);
                        }
                    }
                    ++n6;
                }
            }
            fu.a(bx4);
            if (this.r != null) {
                int n10 = 0;
                while (n10 < this.r.c()) {
                    bt bt2 = (bt)this.r.a(n10);
                    bt2.a(bx2, bt2.h, bt2.i);
                    ++n10;
                }
            }
        }
    }

    private static void a(bx bx2, int n2, int n3, int n4) {
        if (fu.C) {
            fm.c(bx2, n2, n3, n4, fm.aM - fm.aN + 1, 3);
            return;
        }
        int n5 = 0;
        while (n5 <= n4 / 32) {
            if (n5 == 0) {
                bx2.a(fm.aP[11], 0, 0, 32, fm.aM - fm.aN + 1, 0, n2, n3, 0);
            } else if (n5 == n4 / 32) {
                bx2.a(fm.aP[11], 0, 0, 32, fm.aM - fm.aN + 1, 2, n2 + n4 - 32, n3, 0);
            } else {
                bx2.a(fm.aP[10], 0, 0, 32, fm.aM - fm.aN + 1, 0, n2 + (n5 << 5), n3, 0);
            }
            ++n5;
        }
    }

    public final void a() {
        cq cq2 = this.c.a();
        if (!cq2.a) {
            cq2.getClass();
        }
        this.c.b();
        p.e.a();
        super.a();
    }

    public final void d() {
        if (fm.aO == 1) {
            int n2 = this.d--;
            if (fu.am[2]) {
                fu.d(2);
            } else if (fu.am[8]) {
                ++this.d;
                fu.d(8);
            }
            if (fu.am[4]) {
                if (this.k == 0) {
                    fm.aO = 0;
                    this.d = 0;
                } else {
                    this.k = 0;
                    this.a(true);
                }
                fu.d(4);
            } else if (fu.am[6]) {
                if (this.k == 1) {
                    this.k = 0;
                    this.a(true);
                } else {
                    this.k = 1;
                    this.a(true);
                }
                fu.d(6);
            }
            this.d = this.e > 0 ? cg.a(this.d, this.e, true) : 0;
            this.h();
            if (this.k == 1) {
                if (!fu.B) {
                    if (this.d < this.e) {
                        if (this.aa != null) {
                            this.aa = null;
                        }
                    } else if (this.aa != this.l) {
                        this.aa = this.l;
                        ev.g = 10;
                    }
                    if (this.Y != null) {
                        this.Y = null;
                    }
                }
                if (n2 != this.d) {
                    this.a(false);
                    if (this.d == this.e) {
                        p.e.a(0, p.e.f);
                    } else {
                        ex ex2 = (ex)ex.b.a(this.d);
                        p.e.a(0, this.d * this.j + ex2.m.length * fu.ac - fm.T / 2);
                    }
                }
            } else if (this.d < this.e) {
                if (!fu.B) {
                    if (this.aa != this.m) {
                        this.aa = this.m;
                        ev.g = 10;
                    }
                    if (n2 != this.d) {
                        p.e.a(0, (this.d + 2) * this.j - fm.T / 2);
                    }
                }
            } else if (this.aa != this.l && !fu.B) {
                this.aa = this.l;
                ev.g = 10;
                if (n2 != this.d) {
                    p.e.a(0, p.e.f);
                }
                if (this.Y != null) {
                    this.Y = null;
                }
            }
        }
        super.d();
    }

    public final void a(boolean bl2) {
        ev.g = 10;
        int n2 = 0;
        if (this.k == 0) {
            this.e = ex.c.c() + ex.d.c();
            n2 = this.e + (ex.c.c() > 0 ? 1 : 0) + (ex.d.c() > 0 ? 1 : 0) + 2;
        } else {
            this.e = ex.b.c();
            if (this.d < this.e) {
                ex ex2 = (ex)ex.b.a(this.d);
                n2 = this.e + 2 + ex2.m.length;
            } else {
                n2 = this.e + 2;
            }
        }
        this.f = n2 * this.j - fm.T + 5;
        if (this.f < 0) {
            this.f = 0;
        }
        this.h = fm.aM * 3;
        if (bl2) {
            p.e.a(0, this.f, 0, 0);
            return;
        }
        p.e.f = this.f;
    }

    public final void e() {
        int n2;
        int n3;
        if (fu.T) {
            n3 = this.L + fm.aM + fm.aN * 3 + this.g;
            n2 = 0 + fu.Y / 5 + fm.aN;
            if (fu.c(n3, n2, this.h, fm.aM - fm.aN + 1)) {
                if (this.k != 0) {
                    this.k = 0;
                    this.a(true);
                }
                fu.T = false;
            } else if (fu.c(n3 + this.h, n2, this.h, fm.aM - fm.aN + 1)) {
                if (this.k != 1) {
                    this.k = 1;
                    this.a(true);
                }
                fu.T = false;
            }
        }
        if (fu.T && fu.c(this.p, this.q - p.e.b - 4, 96, 24)) {
            fu.T = false;
            this.l.a();
        }
        if (this.e > 0) {
            if (fu.b(this.V, this.W, fm.S, fm.T)) {
                if (this.k == 0) {
                    n3 = this.W + 4 + this.j;
                    n2 = (fu.ag - n3 + p.e.b) / this.j;
                    if (ex.c.c() > 0 && ex.d.c() > 0) {
                        if (n2 == ex.c.c()) {
                            n2 = -1;
                        } else if (n2 > ex.c.c()) {
                            --n2;
                        }
                    }
                    if (n2 > -1 && n2 <= this.e) {
                        if (n2 == this.d) {
                            if (fm.aU == 0 && this.d < this.e) {
                                this.m.a();
                            }
                        } else {
                            this.d = n2;
                            this.d = cg.a(this.d, this.e, false);
                        }
                        fu.T = false;
                    }
                    this.h();
                } else {
                    n3 = (fu.ag - this.W + p.e.b) / this.j;
                    if (n3 < this.d) {
                        this.d = n3;
                    } else if (this.d < this.e) {
                        ex ex2 = (ex)ex.b.a(this.d);
                        n3 = this.W + this.d * this.j + ex2.m.length * fu.ac;
                        if (n3 < fu.ag + p.e.b) {
                            this.d = n3 = (fu.ag + p.e.b - n3) / this.j + this.d;
                            this.d = cg.a(this.d, this.e, false);
                            fu.T = false;
                        }
                    }
                    this.h();
                }
            }
            if (fu.U) {
                if (this.f > 0 && fu.ah > this.V && fu.ah < this.V + fm.S && fu.ai > this.W && fu.ai < this.W + fm.T) {
                    if (!this.t) {
                        this.t = true;
                        this.u = p.e.b;
                    } else {
                        p.e.d = this.u + fu.ai - fu.ag;
                        if (p.e.d > p.e.f) {
                            p.e.d = p.e.f;
                        }
                        if (p.e.d < 0) {
                            p.e.d = 0;
                        }
                        ev.g = 10;
                    }
                }
            } else {
                this.t = false;
                this.u = 0;
            }
            if (this.r != null && fm.aO == 1 && this.bp != null) {
                n3 = 0;
                while (n3 < this.r.c()) {
                    bt bt2 = (bt)this.r.a(n3);
                    bt2.b();
                    ++n3;
                }
            }
        }
        super.e();
    }
}

