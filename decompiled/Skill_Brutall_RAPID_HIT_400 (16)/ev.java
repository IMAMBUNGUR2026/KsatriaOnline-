/*
 * Decompiled with CFR 0.152.
 */
public final class ev
extends p {
    public int a = 0;
    public et b = new et("TabScreenNew VecTabScreen");
    private static bt j;
    public static int g;
    public static int h;
    public static int i;

    static {
        g = 0;
    }

    public ev() {
        j = new bt(df.aa, 0, this);
        h = fu.X - 20;
        i = 17;
        if (fu.B) {
            j.a(h, i, cf.t, "");
        }
    }

    public static void b() {
        if (!fu.B) {
            ev.j.a = df.aa;
        }
    }

    public final void c() {
    }

    public final void a(p p2) {
        g = 10;
        if (cn.q.d(6, 2)) {
            this.a = 2;
        }
        if (fu.B) {
            fm.aO = 1;
            fm fm2 = this.g();
            fm2.b();
            fm.bi = 0;
            this.Z = j;
        } else {
            fm.aO = 0;
        }
        super.c();
        fu.a.c = p2;
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (this.c == null || this.c == fu.a || fu.a == fu.v) {
                    fu.c.c();
                } else {
                    this.c.a(this.c.c);
                }
                if (!cn.q.d(4, 9)) break;
                cn.q.f();
                cn.q.g();
            }
        }
    }

    public final void a(et et2) {
        this.b.d();
        this.b = et2;
    }

    public final void a(bx bx2) {
        fm fm2 = this.g();
        fu.a(bx2);
        fm.g().a(bx2, fm2.X, this.a, this.b, false);
        fm2.a(bx2);
        fu.a(bx2);
        if (!fu.p.a && fu.s == null && fu.t == null && fu.a == this) {
            if (fu.B) {
                super.c(bx2);
            } else if (fm.aO == 0) {
                this.d(bx2);
            } else {
                fm2.d(bx2);
            }
        } else {
            g = 10;
        }
        if (cn.q.a >= 0 && !fu.p.a && fu.s == null && fu.t == null && fm2.K != 0) {
            cn.q.a(bx2, null, fm2.K);
        }
    }

    public final void a() {
        if (this.c == fu.c) {
            this.c.a();
        }
        fm fm2 = this.g();
        if (!fu.p.a && fu.s == null && fu.a == this) {
            fm2.a();
        }
        if (fu.p.a || fu.s != null) {
            g = 10;
            return;
        }
        if (g > 0) {
            --g;
        }
    }

    private fm g() {
        return (fm)this.b.a(this.a);
    }

    public final void d() {
        if (fu.p.a || fu.s != null || fu.t != null) {
            return;
        }
        if (fm.aO == 0) {
            g = 10;
            this.Y = null;
            this.aa = null;
            this.Z = j;
            int n2 = this.a--;
            if (fu.am[2]) {
                fu.m();
                if (c.H) {
                    c.n = null;
                    c.m = null;
                    c.o = null;
                    c.H = false;
                }
            } else if (fu.am[8]) {
                ++this.a;
                fu.m();
                if (c.H) {
                    c.n = null;
                    c.m = null;
                    c.o = null;
                    c.H = false;
                }
            } else if (fu.am[4] || fu.am[6]) {
                fu.m();
                fu.l();
                this.h();
            }
            this.a = cg.a(this.a, this.b.c() - 1, true);
            if (n2 != this.a) {
                p.e.b = 0;
            }
            fm fm2 = this.g();
            if (fm2.K == 7 || fm2.K == 11) {
                fm2.b();
            }
            if (cn.q.d(3, 8)) {
                if (fm2.K == 1) {
                    fm2.b();
                    cn.q.f();
                    cn.q.g();
                }
            } else if (cn.q.d(7, 9)) {
                if (fm2.K == 3) {
                    fm2.b();
                    cn.q.f();
                    cn.q.g();
                }
            } else if (cn.q.d(9, 1) && fm2.K == 4) {
                fm2.b();
                ++cn.q.b;
                cn.q.g();
            }
            super.d();
            return;
        }
        fm fm3 = this.g();
        if (!fu.p.a && fu.s == null) {
            fm3.d();
        }
    }

    public final void e() {
        if (fu.p.a || fu.s != null || fu.t != null) {
            return;
        }
        fm fm2 = this.g();
        if (fm2.K == 10 && c.B != 0) {
            return;
        }
        int n2 = fm.g().L;
        fm.g();
        if (fu.b(n2, 0 + fu.Y / 5, fm.aM + (fm.aN << 1), fm.aM * this.b.c())) {
            fm.g();
            int n3 = (fu.ag - (0 + fu.Y / 5)) / fm.aM;
            n3 = cg.a(n3, this.b.c() - 1, false);
            if (n3 != this.a) {
                if (c.H) {
                    c.n = null;
                    c.m = null;
                    c.o = null;
                    c.H = false;
                }
                g = 10;
                this.a = n3;
                this.h();
                fm2 = this.g();
                if (cn.q.d(3, 8)) {
                    if (fm2.K == 1) {
                        cn.q.f();
                        cn.q.g();
                    }
                } else if (cn.q.d(7, 9)) {
                    if (fm2.K == 3) {
                        cn.q.f();
                        cn.q.g();
                    }
                } else if (cn.q.d(9, 1) && fm2.K == 4) {
                    ++cn.q.b;
                    cn.q.g();
                }
            }
            fu.T = false;
        }
        fm2.e();
        super.e();
    }

    private void h() {
        fm.aO = 1;
        cg cg2 = cg2.g();
        ((fm)cg2).b();
    }

    public final void a(int n2) {
        fm fm2 = this.g();
        fm2.e(n2);
        super.a(n2);
    }
}

