/*
 * Decompiled with CFR 0.152.
 */
public class dh
extends de {
    int a = 50;
    int b = 80;
    int c;
    int d;
    int e;
    public static t f = new t("PaintInfoGameScr VecSelectChar");
    int[][] g = s.a(3, 2);
    boolean h = false;
    boolean i = false;
    public static int j = -1;
    public static boolean k = false;
    public static boolean l = false;
    public static boolean m = false;
    int[] n = new int[0];
    en o;
    int p = 0;
    public byte[] q = new byte[]{0, 1, 2, 1};
    public byte r = 0;
    cd s = null;
    int t = 0;

    public dh() {
        this.d = (eq.ae - this.a * 3) / 4;
        this.b();
    }

    public void a() {
        r.f();
        if (dc.y == 0) {
            r.a(0, r.c, true);
        } else {
            r.a(1, r.c, true);
        }
        this.t = 0;
        this.s = null;
        this.h = false;
        this.i = false;
        cl.k = false;
        cx.k.b();
        super.a();
        k = false;
        eq.H.a();
        cx.t.a(s.c[eq.P][0]);
        eq.V = 0L;
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.i();
                break;
            }
            case 1: {
                eq.d.a();
                e.a().c();
                cx.g = new cl(0, 0, "unname", 0, 0);
            }
        }
        super.b(n2, n3);
    }

    public void b() {
        if (!eq.I) {
            this.gU = new en(fq.ab, 0);
        }
        this.o = new en(fq.co, 1);
        if (eq.I) {
            this.o.a(dg.J.a / 2, eq.af - dg.J.b / 2, dg.J, this.o.a);
        }
        this.gS = this.o;
    }

    public void f() {
        this.o.a = fq.co;
    }

    public void b(n n2) {
        eu.a(n2);
        if (dc.t != null) {
            n2.a(dc.t, eq.ag, eq.ah - 60, 3, false);
        }
        eu.h(n2);
        cx.t.a(n2, s.c[eq.P][0]);
        eu.i(n2);
        eu.g(n2);
        for (int i2 = 0; i2 < 3; ++i2) {
            if (i2 < f.a()) {
                cd cd2 = (cd)f.a(i2);
                cd2.c(n2, -1);
                m.p.a(n2, fq.ai + cd2.bM, cd2.bg, cd2.bh - cd2.bm - 10, 2, false);
                this.a(n2, cd2.cX, cd2.bg, cd2.bh - cd2.bm, i2, cd2.dm);
                continue;
            }
            this.a(n2, fq.as, this.g[i2][0], this.g[i2][1], i2, null);
        }
        eu.b(n2);
        super.b(n2);
        if (l) {
            n2.a(0);
            n2.c(0, 0, eq.ae, eq.af, false);
            if (dc.t != null) {
                n2.a(dc.t, eq.ag, eq.ah - 16, 3, false);
                n2.a(ey.hi, 0, eq.at % 12 * 16, 16, 16, 0, eq.ag, eq.ah + p.b(dc.t.a) / 2 - 9, 3, false);
            }
        }
        if (dg.bm == 0) {
            if (!s.q) {
                n2.a(ey.hw, 0, 0, 0, false);
            }
        } else if (dg.bm == 1) {
            dg.m(n2);
        }
        if (dc.k) {
            m.y.a(n2, fq.H, eq.ae, 0, 1, false);
            n2.a(16514362);
            n2.c(eq.ae - dc.z + (s.q ? 14 : 0), 10, dc.z, 1, false);
        }
    }

    public void h() {
        cx.t.g();
        if (dc.q < 20 && (dc.q += 4) > 20) {
            dc.q = 20;
        }
        if (this.t > 0) {
            ++this.t;
            if (this.t == 18) {
                this.s.bi = 0;
                this.s.db = 1;
            }
        }
        if (!eq.I) {
            this.gU.a = this.c > f.a() - 1 ? fq.ah : fq.ab;
        }
        if (dy.aT) {
            this.g();
        }
        for (int i2 = 0; i2 < f.a(); ++i2) {
            cd cd2 = (cd)f.a(i2);
            if (cd2.db == 2) {
                cd2.dE.a(cd2);
            } else if (cd2.db == 1) {
                ++cd2.bi;
                if (cd2.bi > cd2.cy.length - 1) {
                    cd2.bi = 0;
                }
                cd2.cv = cd2.cy[cd2.bi];
                if (this.h && !this.i) {
                    cd cd3 = (cd)f.a(this.c);
                    bl.g = true;
                    j = cd3.cP;
                    gq.a().a((byte)0, j);
                    db.d = false;
                    eq.f.a();
                    this.i = true;
                    cx.s.a = -1;
                    gq.a().a((byte)1, (byte)2, (byte[])null);
                    gq.a().a((byte)1, (byte)1, (byte[])null);
                    l = false;
                    go.c = 0L;
                    go.d = false;
                    go.b = false;
                    dy.aT = false;
                }
                cd2.bh += cd2.bk;
            } else {
                cd2.R();
            }
            cd2.T();
        }
        eu.b();
        if (l && m) {
            this.i();
            m = false;
        }
    }

    public void g() {
        cd cd2 = (cd)f.a(this.c);
        bl.g = true;
        j = cd2.cP;
        gq.a().a((byte)0, j);
        db.d = false;
        eq.f.a();
        this.i = true;
        cx.s.a = -1;
        gq.a().a((byte)1, (byte)2, (byte[])null);
        gq.a().a((byte)1, (byte)1, (byte[])null);
        l = false;
        dy.aT = false;
    }

    public void a_() {
        if (l) {
            return;
        }
        if (!this.h) {
            if (eq.ax[4]) {
                --this.c;
                eq.o();
            } else if (eq.ax[6]) {
                ++this.c;
                eq.o();
            }
            this.c = this.a(this.c, 2, true);
            super.a_();
        }
    }

    public void a(t t2) {
        f.b();
        if (t2 != null) {
            f = t2;
        }
        for (int i2 = 0; i2 < 3; ++i2) {
            int n2 = eq.ag - 80 + i2 * 80;
            int n3 = eq.af - 60 - i2 % 2 * 25;
            if (i2 < f.a()) {
                cd cd2 = (cd)f.a(i2);
                int n4 = eq.ag - 80 + i2 * 80;
                int n5 = eq.af - 60 - i2 % 2 * 25;
                cd2.bg = n4;
                cd2.bh = n5;
            }
            this.g[i2][0] = n2;
            this.g[i2][1] = n3;
        }
    }

    private void a(n n2, String string, int n3, int n4, int n5, bb bb2) {
        m.p.a(n2, string, n3 - 1, n4 - 25, 2, false);
        m.p.a(n2, string, n3 + 1, n4 - 25, 2, false);
        m.p.a(n2, string, n3 - 1, n4 - 24, 2, false);
        m.p.a(n2, string, n3 + 1, n4 - 24, 2, false);
        m.p.a(n2, string, n3 - 1, n4 - 23, 2, false);
        m.p.a(n2, string, n3 + 1, n4 - 23, 2, false);
        m.p.a(n2, string, n3, n4 - 25, 2, false);
        m.p.a(n2, string, n3, n4 - 23, 2, false);
        m.s.a(n2, string, n3, n4 - 24, 2, false);
        if (bb2 != null) {
            fi fi2 = ca.i(bb2.a);
            if (fi2.a != null) {
                int n6 = (m.s.a(bb2.c) + 11) / 2;
                if (fi2.a != null) {
                    if (p.b(fi2.a.a) / 18 == 3) {
                        if (eq.at % 6 == 0) {
                            int n7 = this.q.length;
                            if (n7 == 0) {
                                n7 = 1;
                            }
                            this.r = (byte)((this.r + 1) % n7);
                        }
                        n2.a(fi2.a, 0, this.q[this.r] * 18, 18, 18, 0, n3 - n6 + 6, n4 - 32, 3, true);
                    } else {
                        n2.a(fi2.a, n3 - n6 + 6, n4 - 32, 3, false);
                    }
                    aw.r.a(n3 - n6 + 6, n4 - 32 - 1, bb2.b(), 14, n2, 0);
                }
                m.s.a(n2, bb2.c, n3 - n6 + 15, n4 - 32 - 6, 0, false);
                n4 -= 18;
            }
        }
        if (n5 == this.c && !this.h && !eq.I) {
            n2.a(ey.hf, n3, n4 - 35 + eq.at % 5, 3, false);
        }
    }

    public void b_() {
        if (l) {
            return;
        }
        if (eq.aa && !this.h) {
            for (int i2 = 0; i2 < this.g.length; ++i2) {
                if (!eq.c(this.g[i2][0] - 5, this.g[i2][1] - 65, 50, 90)) continue;
                this.c = i2;
                this.i();
                this.c = this.a(this.c, 2, true);
                eq.aa = false;
                break;
            }
        }
        super.b_();
    }

    public void i() {
        if (this.c > f.a() - 1) {
            r.b(41, r.b);
            eq.l = new cv();
            eq.l.a((byte)this.c);
        } else {
            this.h = true;
            this.t = 1;
            this.s = (cd)f.a(this.c);
            this.s.db = 2;
            this.s.bi = 0;
            this.s.n();
            this.s.dE.a(this.s.bK == 3 ? 16 : 1);
            this.s.dc = 0;
            if (this.s.bK == 2 || this.s.bK == 3) {
                r.b(16, r.b);
            } else {
                r.b(6, r.b);
            }
        }
    }

    public void d_() {
        this.o.a();
    }
}

