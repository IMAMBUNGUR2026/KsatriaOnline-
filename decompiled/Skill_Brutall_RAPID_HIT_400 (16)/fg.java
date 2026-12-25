/*
 * Decompiled with CFR 0.152.
 */
public final class fg
extends p {
    private int i;
    public int a;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    public int b;
    private int q;
    private bt r;
    private bt s;
    public static et g = new et("EventScreen vecListEvent");
    public static et h = new et("EventScreen vecEventShow");
    private static et t = new et("EventScreen cmdList");
    private aw u = new aw();
    private bp v;
    private int w;
    private int x;

    public fg() {
        this.r = new bt(df.az, 2, 0, (cg)this);
        this.s = new bt(df.fL, 2, 1, (cg)this);
        this.i = fu.ab + 5;
        this.a = fu.X / 4 * 3;
        if (this.a > 180) {
            this.a = 180;
        }
    }

    public final void b() {
        this.r.a = df.az;
        this.s.a = df.fL;
    }

    public final void a(p p2) {
        super.a(p2);
        cf.i = 0;
    }

    public final void g() {
        int n2 = 0;
        while (n2 < g.c()) {
            fn fn2 = (fn)g.a(n2);
            if (fn2.g) {
                g.d(fn2);
                --n2;
            }
            ++n2;
        }
        this.k = bt.k * 3 / 2;
        if (fu.B) {
            this.k = 0;
        }
        this.j = (fu.Y / 4 * 3 - (10 + fu.ab)) / this.i + 1;
        this.l = this.i * this.j + 10 + fu.ab;
        this.j += 2;
        this.m = 0;
        this.n = this.j;
        if (this.n > g.c()) {
            this.n = g.c();
        }
        this.o = fu.Z - this.a / 2;
        this.p = fu.aa - this.l / 2 - fu.ab / 2;
        this.h();
    }

    private void h() {
        t.d();
        bt bt2 = new bt(df.aa, -1, this);
        if (fu.B) {
            bt2.a(this.o + this.a - 12, this.p + 10, cf.t, "");
            t.a(bt2);
        } else {
            if (g.c() > 0) {
                bt bt3 = new bt(df.Y, 1, this);
                t.a(bt3);
            }
            t.a(bt2);
            this.b(0);
            this.Z = bt2;
        }
        this.u.a(0, this.i * g.c() - (this.l - fu.ab - this.k), 0, 0);
        this.v = new bp(this.o, this.p, this.a, this.l, 0, 0, this.u.f);
        if (this.b >= g.c()) {
            if (fu.B) {
                this.b = -1;
                return;
            }
            this.b = 0;
        }
    }

    private void b(int n2) {
        this.q = 0;
        if (t.c() > 0) {
            n2 = t.c();
            if (n2 == 1) {
                this.w = this.o + this.a / 2;
                this.x = 0;
            } else {
                this.x = 20;
                this.w = this.o + this.a / 2 - this.x / 2 - bt.j / 2;
            }
            int n3 = 0;
            while (n3 < n2) {
                bt bt2 = (bt)t.a(n3);
                ((bt)t.a(n3)).g = false;
                if (n2 == 3 && n3 == 2) {
                    bt2.a(this.o + this.a / 2, this.p + this.l - bt.k - (n2 - 1) / 2 * (bt.k + 5) + 7 + n3 / 2 * (bt.k + 5), null, bt2.a);
                } else {
                    bt2.a(this.w + n3 % 2 * (bt.j + this.x), this.p + this.l - bt.k - (n2 - 1) / 2 * (bt.k + 5) + 7 + n3 / 2 * (bt.k + 5), null, bt2.a);
                }
                if (n3 == 0) {
                    bt2.g = true;
                }
                ++n3;
            }
        }
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                cg2.c.a(cg2.c.c);
                return;
            }
            case 1: {
                if (cg2.b < 0 || cg2.b >= g.c()) {
                    return;
                }
                if (cg2.b > 0) {
                    et et2 = new et("EventScreen vec");
                    et2.a(cg2.r);
                    et2.a(cg2.s);
                    fu.p.a(et2, 2, df.ep, false, null);
                    return;
                }
                cg2.r.a();
                return;
            }
            case 2: {
                if (cg2.b < 0 || cg2.b >= g.c()) {
                    return;
                }
                n2 = 0;
                if (n3 == 1) {
                    n2 = 1;
                }
                cg cg2 = (fn)g.a(cg2.b);
                fg.a(n2 != 0, (fn)cg2);
            }
        }
    }

    public final void a(bx bx2) {
        Object object;
        int n2;
        if (this.c != null) {
            this.c.a(bx2);
        }
        if (fu.a != this) {
            return;
        }
        fu.a(bx2);
        cg.a(bx2, this.o, this.p, this.a, this.l, df.ep);
        int n3 = this.p + fu.ab + 3;
        if (g.c() > 0) {
            bx2.d(this.o + 4, n3, this.a - 8, this.l - fu.ab - this.k - 6);
            bx2.a(0, -this.u.b);
            if (this.b >= 0) {
                bx2.a(-4873075);
                bx2.c(this.o + 4, n3 - 2 + this.b * this.i, this.a - 8, this.i - 1);
            }
            n3 += this.i * this.m;
            n2 = this.m;
            while (n2 < this.n) {
                if (n2 >= 0 || n2 < g.c()) {
                    object = (fn)g.a(n2);
                    int n4 = 0;
                    if (((fn)object).c == 1 && fu.aj % 20 > 9) {
                        n4 = 1;
                    }
                    cf.x.b((((fn)object).b << 1) + 1 - n4, this.o + 20, n3 + this.i / 2 - 2, 0, 3, bx2);
                    if (fu.B && n2 > 0) {
                        cf.o.b(0, this.o + this.a - 20, n3 + this.i / 2 - 2, 0, 3, bx2);
                    }
                    o.f.a(bx2, ((fn)object).e, this.o + 35, n3 + 1, 0, true);
                    o.j.a(bx2, ((fn)object).f, this.o + 42, n3 + 13, 0, true);
                    n3 += this.i;
                    if (n2 < g.c() - 1) {
                        bx2.a(cg.aL[4]);
                        bx2.c(this.o + 6, n3 - 3, this.a - 12, 1);
                    }
                }
                ++n2;
            }
        } else {
            o.j.a(bx2, df.eo, this.o + this.a / 2, n3 + 3, 2, true);
        }
        fu.a(bx2);
        if (t != null) {
            n2 = 0;
            while (n2 < t.c()) {
                object = (bt)t.a(n2);
                ((bt)object).a(bx2, ((bt)object).h, ((bt)object).i);
                ++n2;
            }
        }
        this.d(bx2);
    }

    public final void a() {
        if (fu.a == this) {
            this.c.a();
        }
        int n2 = this.u.b;
        if (fu.B) {
            this.v.c();
        } else {
            this.u.a();
        }
        super.a();
        int n3 = g.c();
        int n4 = 0;
        while (n4 < g.c()) {
            fn fn2 = (fn)g.a(n4);
            if (fn2.g) {
                g.d(fn2);
                --n4;
            }
            ++n4;
        }
        if (this.b < 0 || this.b >= g.c()) {
            this.b = fu.B ? -1 : 0;
        }
        if (this.u.b != n2 || n3 != g.c()) {
            this.m = this.u.b / this.i;
            this.n = this.m + this.j;
            if (this.n > g.c()) {
                this.n = g.c();
                this.m = this.n - this.j;
            }
            if (this.m < 0) {
                this.m = 0;
            }
        }
    }

    public final void d() {
        if (g.c() > 0) {
            if (fu.am[2]) {
                --this.b;
                fu.d(2);
            } else if (fu.am[8]) {
                ++this.b;
                fu.d(8);
            }
            this.b = cg.a(this.b, g.c() - 1, true);
            this.u.a(0, this.b * this.i - (this.l / 2 - fu.ab - this.k));
        } else if (t.c() > 1) {
            t.d();
            t.a(new bt(df.aa, -1, this));
            this.b(0);
            this.b = 0;
        }
        if (t != null) {
            int n2 = t.c();
            if (!fu.B && n2 > 0) {
                int n3 = this.q--;
                if (fu.am[4]) {
                    fu.d(4);
                } else if (fu.am[6]) {
                    ++this.q;
                    fu.d(6);
                }
                this.q = cg.a(this.q, n2 - 1, false);
                if (n3 != this.q) {
                    n3 = 0;
                    while (n3 < n2) {
                        bt bt2 = (bt)t.a(n3);
                        bt2.g = n3 == this.q;
                        ++n3;
                    }
                }
            }
        }
        if (fu.am[5]) {
            fu.d(5);
            if (t != null && this.q < t.c()) {
                ((bt)t.a(this.q)).a();
            }
        }
        super.d();
    }

    public final void e() {
        int n2;
        if (fu.B) {
            cg2.v.a();
            cg2.u.b = cg2.v.f;
        }
        if (g.c() > 0 && fu.b(cg2.o, cg2.p + fu.ab, cg2.a, cg2.l - fu.ab) && (n2 = (fu.ag - (cg2.p + fu.ab)) / cg2.i) >= 0 && n2 <= g.c() - 1) {
            cg2.b = n2;
            cg2.b = cg.a(cg2.b, g.c() - 1, false);
            boolean bl2 = false;
            if (fu.b(cg2.o + cg2.a - 30, cg2.p + fu.ab, 30, cg2.l - fu.ab) && cg2.b > 0) {
                bl2 = true;
            }
            cg cg2 = (fn)g.a(cg2.b);
            fg.a(bl2, (fn)cg2);
            fu.T = false;
        }
        if (t != null) {
            n2 = 0;
            while (n2 < t.c()) {
                bt bt2 = (bt)t.a(n2);
                bt2.b();
                ++n2;
            }
        }
    }

    public static void a(boolean bl2, fn fn2) {
        if (bl2) {
            fn2.g = true;
            return;
        }
        et et2 = null;
        if (cf.i > 0) {
            --cf.i;
        }
        switch (fn2.b) {
            case 0: {
                eu.a(fn2.e);
                fu.h();
                fn2.c = 0;
                return;
            }
            case 1: {
                et2 = new et("EventScreen vec2");
                et2.a(new bt(df.bJ, 1, 1, (cg)fn2));
                et2.a(new bt(df.bK, 1, 2, (cg)fn2));
                et2.a(new bt(df.aa, -1));
                fu.a(String.valueOf(fn2.e) + df.bI, et2);
                fn2.c = 0;
                return;
            }
            case 2: {
                et2 = new et("EventScreen vec3");
                et2.a(new bt(df.bJ, 2, 1, (cg)fn2));
                et2.a(new bt(df.bK, 2, 0, (cg)fn2));
                et2.a(new bt(df.aa, -1));
                fu.a(String.valueOf(fn2.e) + df.cg, et2);
                fn2.c = 0;
                return;
            }
            case 3: {
                et2 = new et("EventScreen vec4");
                et2.a(new bt(df.bJ, 3, 1, (cg)fn2));
                et2.a(new bt(df.bK, 3, 0, (cg)fn2));
                et2.a(new bt(df.aa, -1));
                fu.a(String.valueOf(fn2.e) + df.cm, et2);
                fn2.c = 0;
                return;
            }
            case 4: {
                et2 = new et("EventScreen vec5");
                et2.a(new bt(df.bJ, 4, 1, (cg)fn2));
                et2.a(new bt(df.bL, 4, 2, (cg)fn2));
                et2.a(new bt(df.at, 4, 0, (cg)fn2));
                fu.a(String.valueOf(fn2.e) + df.eu + fn2.d + " " + df.bP + ".", et2);
                fn2.c = 0;
                return;
            }
            case 5: {
                et2 = new et("EventScreen vec6");
                et2.a(new bt(df.bJ, 5, 1, (cg)fn2));
                et2.a(new bt(df.aa, -1));
                fu.a(String.valueOf(fn2.e) + df.eD, et2);
                fn2.c = 0;
            }
        }
    }

    public static fn a(String string, byte by2) {
        int n2 = 0;
        while (n2 < g.c()) {
            fn fn2 = (fn)g.a(n2);
            if (fn2.g) {
                g.d(fn2);
                --n2;
            } else if (fn2.b == by2 && fn2.e.compareTo(string) == 0) {
                return fn2;
            }
            ++n2;
        }
        return null;
    }

    public static int b(String string, byte by2) {
        int n2 = 0;
        while (n2 < g.c()) {
            fn fn2 = (fn)g.a(n2);
            if (fn2.b == by2 && fn2.e.compareTo(string) == 0) {
                return n2;
            }
            ++n2;
        }
        return -1;
    }

    public final void a(String string, byte by2, String string2, int n2) {
        fn fn2 = fg.a(string, by2);
        if (fn2 == null) {
            fn2 = new fn(0, by2, string, string2);
            g.a(fn2);
            ((fg)object2).h();
            ((fg)object2).m = ((fg)object2).u.b / ((fg)object2).i;
            ((fg)object2).n = ((fg)object2).m + ((fg)object2).j;
            if (((fg)object2).n > g.c()) {
                ((fg)object2).n = g.c();
                ((fg)object2).m = ((fg)object2).n - ((fg)object2).j;
            }
            if (((fg)object2).m < 0) {
                ((fg)object2).m = 0;
            }
        } else if (by2 == 0) {
            fn2.f = string2;
        }
        if (string.compareTo(df.cA) != 0) {
            ++cf.i;
            fn2.c = 1;
            fn2.d = n2;
            if (by2 != 0 || string.compareTo(df.eW) != 0 && string.compareTo(df.eV) != 0) {
                Object object;
                Object object2;
                block11: {
                    byte by3 = by2;
                    object2 = string;
                    int n3 = 0;
                    while (n3 < h.c()) {
                        fn fn3 = (fn)h.a(n3);
                        if (fn3.b == by3 && fn3.e.compareTo((String)object2) == 0) {
                            object = fn3;
                            break block11;
                        }
                        ++n3;
                    }
                    object = object2 = null;
                }
                if (object == null) {
                    object2 = new fn(fn2.a, fn2.b, fn2.e, fn2.f);
                    h.a(object2);
                    return;
                }
                if (by2 == 0) {
                    ((fn)object2).f = fn2.f;
                }
            }
        }
    }
}

