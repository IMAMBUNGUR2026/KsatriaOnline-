/*
 * Decompiled with CFR 0.152.
 */
public final class bg
extends fm {
    private et e = new et("TabConfig vecConfig");
    private int f;
    private int g;
    private int h;
    private int i;
    private bt j;
    private bt k;
    private bt l;
    private bt m;
    private bt n;
    private bt o;
    private bt p;
    private bt q;
    private bt r;
    private bt s;
    private bt t;
    public static bt a;
    public static bt b;
    public static bt c;
    public static bt d;
    private e u;
    private dz v;
    private String w = "";

    public bg(String string, et et2, byte by2) {
        this.K = by2;
        this.X = string;
        this.e = et2;
        this.V = this.L + fm.aM + fm.aN * 3;
        this.W = 0 + fu.Y / 5 + fm.aM;
        this.f = fm.S / 2;
        this.g = fm.S - (fm.aN << 1);
        if (this.g > 130) {
            this.g = 130;
        }
        this.i = fu.ab;
        if (fu.B) {
            this.i = 28;
        }
        this.aT = new bt(df.ag, -1, this);
        this.j = new bt(df.Z, 0, this);
        this.k = new bt(df.cH, 4, this);
        b = new bt(df.cS, 7, this);
        this.l = new bt(df.bU, 10, this);
        this.m = new bt(df.cJ, 11, this);
        new bt(df.cX, 12, this);
        a = new bt(df.ep, 13, this);
        c = new bt(df.eF, 14, this);
        this.n = new bt(df.fg, 15, this);
        this.o = new bt(df.fr, 16, this);
        this.p = new bt(String.valueOf(df.dJ) + " " + df.bQ, 19, this);
        d = new bt(String.valueOf(df.gh), 37, this);
        this.q = new bt(df.v, 40, this);
        this.r = new bt(df.e, 45, this);
        this.s = new bt(df.c, 46, this);
        this.t = new bt(df.b, 47, this);
        this.t.a = cf.L == 0 ? df.b : df.a;
        this.b();
    }

    public final void b() {
        et et2 = new et("TabConfig mcmdTest");
        if (fu.B) {
            if (cn.q.a >= 0) {
                et2.a(cn.b().E);
            }
            et2.a(this.l);
            if (cn.g.cO != null) {
                et2.a(c);
            }
            if (bq.N != null) {
                et2.a(cn.b().y);
            }
            et2.a(this.o);
            if (cn.g.ee != -1) {
                et2.a(d);
            }
        } else if (this.K == 7) {
            String string = String.valueOf(df.cx) + " " + df.cv;
            if (cn.g.cv != 0) {
                string = String.valueOf(df.cw) + " " + df.cv;
            }
            cn.b().D.a = string;
            et2.a(cn.b().C);
            et2.a(cn.b().D);
            et2.a(this.m);
            if (cn.q.a >= 0) {
                et2.a(cn.b().E);
            }
            et2.a(this.l);
            if (cn.g.by >= 10) {
                et2.a(this.p);
            }
            et2.a(this.k);
        } else if (this.K == 11) {
            et2.a(cn.b().B);
            bg.a.a = df.ep;
            if (cf.i > 0) {
                bg.a.a = String.valueOf(df.ep) + "*";
            }
            et2.a(a);
            if (cn.g.cO != null) {
                et2.a(c);
            }
            if (bq.N != null) {
                et2.a(cn.b().y);
            }
            et2.a(cn.b().A);
            et2.a(this.n);
            et2.a(this.o);
            if (cn.g.ee != -1) {
                et2.a(d);
            }
        }
        et2.a(this.q);
        et2.a(this.r);
        et2.a(this.s);
        if (!dx.h) {
            et2.a(this.t);
        }
        this.e = et2;
        int n2 = this.e.c() * this.i - fm.T;
        if (n2 < 0) {
            n2 = 0;
        }
        this.h = 0;
        if (!fu.B) {
            this.Z = this.aT;
            this.Y = this.j;
        } else {
            this.h = -1;
        }
        this.u = new e(this.V, this.W, fm.S, fm.T, this.i, this.e.c(), n2, this.h, this.e);
        p.e.a(0, n2, 0, 0);
        super.b();
    }

    public final void c() {
        fm.aO = 0;
        this.h = 0;
        super.c();
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                ((bg)object).c();
                return;
            }
            case 0: {
                bt bt2;
                if (((bg)object).h <= -1 || (bt2 = (bt)((bg)object).e.a(((bg)object).h)) == null || bt2.c != null) break;
                if (bt2.d != null) {
                    bt2.d.a((int)bt2.e, bt2.f);
                    return;
                }
                fu.a.a_(bt2.e, bt2.f);
                return;
            }
            case 4: {
                cn.g.N();
                l.a().c();
                fu.b.c();
                cn.g = new bq(0, 0, "unname", 0, 0);
                bv.b = 0L;
                bv.c = false;
                bv.a = false;
                ah.k = false;
                return;
            }
            case 6: {
                k.a();
                return;
            }
            case 7: {
                cf.I = !cf.I;
                co.c();
                bg.b.a = cf.I ? String.valueOf(df.cS) + df.cT : String.valueOf(df.cS) + df.cU;
                fu.T = false;
                cf.i();
                return;
            }
            case 9: {
                q.a().c((byte)n3);
                return;
            }
            case 10: {
                fu.b(df.dp, df.bU);
                return;
            }
            case 11: {
                cn.b().j();
                return;
            }
            case 13: {
                fu.h.g();
                fu.h.a(fu.a);
                return;
            }
            case 14: {
                if (cn.g.cO == null) break;
                q.a().b((byte)15, cn.g.cO.b);
                fu.a(df.aE, new bt(df.aa, -1));
                return;
            }
            case 15: {
                az.b().c();
                return;
            }
            case 16: {
                ((bg)object).v = new dz();
                ((bg)object).v.a(df.fi, new bt(df.av, 17, (cg)object), false, df.fr);
                fu.s = ((bg)object).v;
                return;
            }
            case 17: {
                ((bg)object).w = ((bg)object).v.a.j();
                if (((bg)object).w == null || ((bg)object).w.length() <= 0) break;
                fu.c(String.valueOf(df.fh) + " (" + df.fk + fo.B + " " + df.bQ + ")" + df.fq + "\n" + ((bg)object).w, new bt(df.av, 18, (cg)object));
                return;
            }
            case 18: {
                q.a().b(((bg)object).w);
                fu.j();
                return;
            }
            case 19: {
                q.a().g((byte)-56);
                fu.a(df.aH);
                return;
            }
            case 20: {
                return;
            }
            case 36: {
                fu.f();
                return;
            }
            case 37: {
                et et2 = new et("TabConfig vec3");
                et2.a(new bt(df.gb, 38, (cg)object));
                et2.a(new bt(df.at, 39, (cg)object));
                fu.a(df.gi, et2);
                return;
            }
            case 38: {
                q.a().h((byte)-1);
                bg.f();
                return;
            }
            case 39: {
                bg.f();
                return;
            }
            case 40: {
                Object object;
                if (!dx.h) {
                    if (!cn.aN) {
                        et et3 = new et();
                        bt bt3 = new bt(df.gb, 41, (cg)object);
                        object = new bt(df.gc, 42, (cg)object);
                        et3.a(bt3);
                        et3.a(object);
                        fu.a(df.q, et3);
                        return;
                    }
                    et et4 = new et();
                    bt bt4 = new bt(df.gb, 43, (cg)object);
                    object = new bt(df.gc, 42, (cg)object);
                    et4.a(bt4);
                    et4.a(object);
                    fu.a(df.p, et4);
                    return;
                }
                if (!cn.aN && !cn.aO) {
                    et et5 = new et();
                    bt bt5 = new bt(df.m, 41, (cg)object);
                    object = new bt(df.n, 44, (cg)object);
                    et5.a(bt5);
                    et5.a(object);
                    fu.p.a(et5, 2, df.v, false, null);
                    return;
                }
                et et6 = new et();
                bt bt6 = new bt(df.gb, 43, (cg)object);
                object = new bt(df.gc, 42, (cg)object);
                et6.a(bt6);
                et6.a(object);
                fu.a(df.p, et6);
                return;
            }
            case 41: {
                cn.aN = true;
                ((bg)object).q.a = df.o;
                fu.j();
                return;
            }
            case 42: {
                fu.j();
                return;
            }
            case 43: {
                cn.aN = false;
                cn.aO = false;
                ((bg)object).q.a = df.v;
                fu.j();
                return;
            }
            case 44: {
                cn.aO = true;
                ((bg)object).q.a = df.o;
                fu.j();
                return;
            }
            case 45: {
                q.a().d((byte)5, (byte)0);
                return;
            }
            case 46: {
                if (fa.cg == 0) {
                    fa.cg = 1;
                    ((bg)object).s.a = df.d;
                    return;
                }
                fa.cg = 0;
                ((bg)object).s.a = df.c;
                return;
            }
            case 47: {
                if (cf.L == 0) {
                    cf.L = 1;
                    ((bg)object).t.a = df.a;
                    cf.e = 85;
                    cf.B[1][0] = 38;
                } else {
                    cf.L = 0;
                    ((bg)object).t.a = df.b;
                    cf.e = 55;
                    cf.B[1][0] = 8;
                }
                cf.b();
                ak.c();
            }
        }
    }

    private static void f() {
        if (fu.s != null) {
            fu.s = null;
            return;
        }
        fu.t = null;
    }

    public final void a(bx bx2) {
        Object object;
        bx2.d(this.V, this.W, fm.S, fm.T);
        bx2.a(0, -this.u.b);
        if (fm.aO == 1 && this.h > -1) {
            object = bx2;
            bg bg2 = this;
            ((bx)object).a(fm.bf[5]);
            ((bx)object).c(bg2.V + bg2.f - bg2.g / 2 - 1, bg2.W + bg2.h * bg2.i + bg2.i / 2 - 11, bg2.g + 2, 22);
            if (fu.C) {
                fm.c((bx)object, bg2.V + bg2.f - bg2.g / 2, bg2.W + bg2.h * bg2.i + bg2.i / 2 - 10, bg2.g, 20, 4);
            } else {
                int n2 = 0;
                while (n2 <= bg2.g / 24) {
                    int n3 = bg2.V + bg2.f - bg2.g / 2 + n2 * 24;
                    if (n2 == bg2.g / 24) {
                        n3 = bg2.V + bg2.f + bg2.g / 2 - 24;
                    }
                    ((bx)object).a(fm.aP[8], 0, 0, 24, 20, 0, n3, bg2.W + bg2.h * bg2.i + bg2.i / 2 - 10, 0);
                    ++n2;
                }
            }
        }
        int n4 = 0;
        while (n4 < this.e.c()) {
            object = (bt)this.e.a(n4);
            o.f.a(bx2, ((bt)object).a, this.V + this.f, this.W + this.i / 2 + n4 * this.i - 6, 2, true);
            if (n4 < this.e.c() - 1) {
                bx2.a(fm.bf[4]);
                bx2.c(this.V + 8, this.W + (n4 + 1) * this.i - 1, fm.S - 16, 1);
            }
            ++n4;
        }
    }

    public final void a() {
        p.e.a();
        if (fm.aO == 1) {
            if (fu.p.a || fu.s != null || fu.t != null || fu.a != fu.v) {
                return;
            }
            this.u.a();
            this.h = this.u.a;
            if (this.h >= this.e.c()) {
                this.h = -1;
                this.u.a = -1;
            }
        }
    }

    public final void d() {
        if (fm.aO == 1 && (fu.am[4] || fu.am[6])) {
            fm.aO = 0;
            this.h = 0;
            fu.d(4);
            fu.d(6);
        }
        super.d();
    }
}

