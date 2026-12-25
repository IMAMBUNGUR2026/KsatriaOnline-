/*
 * Decompiled with CFR 0.152.
 */
public class cv
extends de {
    int a = 180;
    int b = 160;
    j c;
    public static t d = new t("CreateChar VecDefaultchar");
    public static final int e = 0;
    int f;
    int g;
    int h;
    int i = 0;
    int j = 0;
    byte[] k;
    byte[][] l = s.c(4, 3);
    byte[][] m = new byte[][]{{8, 9}, {10, 11}};
    byte[][] n = new byte[][]{{0, 1}, {2, 3}};
    int o = 2;
    int p = 2;
    byte q = 0;
    t r = new t("CreateChar veccmd");
    en s;
    en t;
    en u;
    en v;
    en w;
    int x;

    public void a(byte by2) {
        r.f();
        if (dc.y == 0) {
            r.a(0, r.c, true);
        } else {
            r.a(1, r.c, true);
        }
        this.q = by2;
        super.a();
    }

    public cv() {
        if (eq.I) {
            this.b = 182;
            this.a = 200;
        }
        this.b();
    }

    public void b() {
        int n2;
        d.b();
        this.gU = new en(fq.ah, 0);
        this.w = new en(fq.al, 1);
        if (eq.I) {
            n2 = en.w / 2;
            if (n2 < this.a / 4) {
                n2 = this.a / 4;
            }
            this.gU.a(eq.ag - n2, eq.ah + this.b / 2 + 4, null, this.gU.a);
            this.w.a(eq.ag + n2, eq.ah + this.b / 2 + 4, null, this.w.a);
        }
        this.gS = this.w;
        for (n2 = 0; n2 < 4; ++n2) {
            cd cd2 = new cd(n2, 0, "", 0, 0);
            cd2.bK = (byte)n2;
            cd2.cq = n2;
            cd2.cp = n2;
            cd2.cn = -1;
            cd2.co = 0;
            cd2.cs = n2;
            cd2.ck = cd2.cr = 8 + n2;
            cd2.dc = 0;
            cd2.ct = -1;
            cd2.bg = this.a / 5 + n2 * this.a / 4;
            cd2.bh = this.b / 5 * 2;
            cd2.fb = 0;
            d.a(cd2);
        }
        this.k = new byte[4];
        this.j = ez.g(4);
        this.i = 0;
        de.aX.a(d.a() * this.a / 4, 0, this.j * this.a / 4, 0);
        this.c = new j(eq.ag - this.a / 2 + this.a / 5 - 25, eq.ah - this.b / 2 + this.b / 2 + 10, 60);
        if (!eq.I) {
            this.c.a(true);
        } else {
            this.s = new en(fq.hu[this.j], 0, this);
            this.r.a(this.s);
            cd cd3 = (cd)d.a(this.j);
            this.t = new en(fq.hN[this.j / 2][cd3.cs % this.o], 1, this);
            this.r.a(this.t);
            int n3 = cd3.cr;
            if (n3 < 8) {
                n3 = cd3.ck;
            }
            this.u = new en(fq.hO[0][n3 - 8], 2, this);
            this.r.a(this.u);
            this.v = new en(fq.hO[1][cd3.co], 3, this);
            this.r.a(this.v);
            int n4 = eq.ag - this.a / 2;
            int n5 = eq.ah - this.b / 2 - eq.ai / 2;
            for (int i2 = 0; i2 < this.r.a(); ++i2) {
                en en2 = (en)this.r.a(i2);
                en2.a(n4 + this.a / 3 * 2, n5 + this.b / 5 * (i2 + 1) + 5, dg.P, en2.a);
            }
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.i = 0;
                ++this.j;
                this.g = 0;
                if (this.j == 4) {
                    de.aX.b = -this.a / 4;
                }
                this.j = this.a(this.j, fq.hu.length - 1, true);
                de.aX.d = this.j * this.a / 4;
                this.s.a = fq.hu[this.j];
                cd cd2 = (cd)d.a(this.j);
                this.t.a = fq.hN[this.j / 2][cd2.cs % this.o];
                break;
            }
            case 1: 
            case 2: 
            case 3: {
                this.i = n2;
                this.a(1);
            }
        }
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case 0: {
                String string = this.c.l();
                if (string.length() < 6) {
                    eq.a(fq.ak);
                    break;
                }
                cd cd2 = (cd)d.a(this.j);
                gq.a().a(cd2.bK, string, (byte)cd2.cs, (byte)cd2.ck, (byte)cd2.co, this.q);
                eq.a(fq.aQ, null);
                break;
            }
            case 1: {
                if (dh.f.a() == 0) {
                    eq.d.a();
                    e.a().c();
                    cx.g = new cl(0, 0, "unname", 0, 0);
                    break;
                }
                eq.k.a();
            }
        }
        super.b(n2, n3);
    }

    public void b(n n2) {
        Object object;
        int n3;
        eu.a(n2);
        eu.b(n2);
        ey.a(n2, eq.ag - this.a / 2, eq.ah - this.b / 2 - eq.ai / 2, this.a, this.b, true, (byte)0);
        n2.a(eq.ag - this.a / 2, eq.ah - this.b / 2 - eq.ai / 2);
        cd cd2 = (cd)d.a(this.j);
        for (n3 = 0; n3 < fq.ht.length; ++n3) {
            m.p.a(n2, fq.ht[n3], this.a / 3 * 2, this.b / 5 * n3 + this.b / 10, 2, false);
        }
        if (!eq.I) {
            ey.a(n2, fq.hu[this.j], this.a / 3 * 2, this.b / 5, 2, 2);
            ey.a(n2, fq.hN[this.j / 2][cd2.cs % this.o], this.a / 3 * 2, this.b / 5 * 2, 2, 2);
            n3 = cd2.cr;
            if (n3 < 8) {
                n3 = cd2.ck;
            }
            ey.a(n2, fq.hO[0][n3 - 8], this.a / 3 * 2, this.b / 5 * 3, 2, 2);
            ey.a(n2, fq.hO[1][cd2.co], this.a / 3 * 2, this.b / 5 * 4, 2, 2);
        }
        if (!eq.I) {
            n2.a(bi.dx, 0, 0, 11, 9, 5, this.a / 3 * 2 - 35 - this.h / 2 % 4, this.b / 5 * (this.i + 1) + 4, 3, false);
            n2.a(bi.dx, 0, 0, 11, 9, 6, this.a / 3 * 2 + 35 + this.h / 2 % 4, this.b / 5 * (this.i + 1) + 4, 3, false);
        }
        m.w.a(n2, fq.aj, this.a / 5 + 4, this.b / 2 + 5, 2, false);
        n2.a(8, 2, this.a / 5 * 2 - 12, this.b - 4);
        n.a(n2);
        n2.e();
        n2.b(eq.ag - this.a / 2, eq.ah - this.b / 2 - eq.ai / 2);
        n2.b(8, 2, this.a / 5 * 2 - 12, this.b - 4);
        n2.a(-de.aX.b, 0);
        for (n3 = 0; n3 < d.a(); ++n3) {
            object = (cd)d.a(n3);
            if (n3 == 0) {
                ((bi)object).c(n2, ((bi)object).bg + this.a / 4 * d.a(), ((bi)object).bh, ((bi)object).dc);
            }
            if (n3 == d.a() - 1) {
                ((bi)object).c(n2, ((bi)object).bg - this.a / 4 * d.a(), ((bi)object).bh, ((bi)object).dc);
            }
            ((bi)object).c(n2, -1);
            if (((bi)object).db == 2) {
                ((bi)object).dE.a((bi)object);
            } else if (((bi)object).db == 1) {
                ++((bi)object).bi;
                if (((bi)object).bi > ((bi)object).cy.length - 1) {
                    ((bi)object).bi = 0;
                }
                ((bi)object).cv = ((bi)object).cy[((bi)object).bi];
            } else {
                ((bi)object).R();
            }
            ((bi)object).T();
        }
        n.a(n2);
        n2.d();
        eq.a(n2);
        for (n3 = 0; n3 < this.r.a(); ++n3) {
            object = (en)this.r.a(n3);
            ((en)object).a(n2, ((en)object).r, ((en)object).s);
        }
        this.c.b(n2);
        n2.c();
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
        super.b(n2);
    }

    public void h() {
        if (dc.q < 20 && (dc.q += 4) > 20) {
            dc.q = 20;
        }
        if (this.g == 0) {
            cd cd2 = (cd)d.a(this.j);
            cd2.dc = 0;
        } else if (this.g == 30 || this.g == 10) {
            cd cd3 = (cd)d.a(this.j);
            cd3.db = 2;
            cd3.bi = 0;
            cd3.n();
            cd3.dE.a(cd3.bK);
        } else if (this.g == 50) {
            cd cd4 = (cd)d.a(this.j);
            cd4.db = 1;
            cd4.bi = 0;
        } else if (this.g > 80) {
            cd cd5 = (cd)d.a(this.j);
            this.g = 1;
            cd5.db = 0;
            cd5.bi = 0;
            ++cd5.dc;
            cd5.dc %= 4;
        }
        ++this.g;
        this.c.h();
        ++this.h;
        de.aX.b();
        de.aX.b();
        eu.b();
    }

    public void a_() {
        if (eq.ax[4]) {
            if (this.i == 0) {
                --this.j;
                this.g = 0;
            } else {
                this.a(-1);
            }
            eq.g(4);
            this.c.z = this.c.l().length() + 1;
        } else if (eq.ax[6]) {
            if (this.i == 0) {
                ++this.j;
                this.g = 0;
            } else {
                this.a(1);
            }
            eq.g(6);
            this.c.z = this.c.l().length() + 1;
        } else if (eq.ax[2]) {
            --this.i;
            eq.g(2);
        } else if (eq.ax[8]) {
            ++this.i;
            eq.g(8);
        }
        this.i = this.a(this.i, fq.ht.length - 1, true);
        if (this.j == 4) {
            de.aX.b = -this.a / 4;
        } else if (this.j == -1) {
            de.aX.b = 4 * this.a / 4;
        }
        this.j = this.a(this.j, fq.hu.length - 1, true);
        de.aX.d = this.j * this.a / 4;
        this.gT = this.c.f() ? this.c.a() : null;
        if (eq.av[3]) {
            this.x = (this.x + 1) % 4;
        }
        super.a_();
    }

    public void a(int n2) {
        cd cd2 = (cd)d.a(this.j);
        switch (this.i) {
            case 1: {
                cd2.cs += n2;
                cd2.cs = this.j / this.o * this.o + this.a(cd2.cs - this.j / this.o * this.o, this.o - 1, true);
                if (!eq.I) break;
                this.t.a = fq.hN[this.j / 2][cd2.cs % this.o];
                break;
            }
            case 2: {
                cd2.cr += n2;
                cd2.ck = cd2.cr = 8 + this.j / this.p * this.p + this.a(cd2.cr - 8 - this.j / this.p * this.p, this.p - 1, true);
                if (!eq.I) break;
                int n3 = cd2.cr;
                if (n3 < 8) {
                    n3 = cd2.ck;
                }
                this.u.a = fq.hO[0][n3 - 8];
                break;
            }
            case 3: {
                cd2.co += n2;
                cd2.co = this.a(cd2.co, fq.hO[1].length - 1, true);
                if (!eq.I) break;
                this.v.a = fq.hO[1][cd2.co];
            }
        }
    }

    public void b(int n2) {
        if (this.c.f()) {
            this.c.d(n2);
        }
        super.b(n2);
    }

    public void b_() {
        this.c.g();
        for (int i2 = 0; i2 < this.r.a(); ++i2) {
            en en2 = (en)this.r.a(i2);
            en2.c();
        }
        super.b_();
    }

    public void d_() {
        this.w.a();
    }
}

