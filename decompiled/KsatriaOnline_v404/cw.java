/*
 * Decompiled with CFR 0.152.
 */
public class cw
extends de {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    en n;
    en o;
    public static t p = new t("EventScreen vecListEvent");
    public static t q = new t("EventScreen vecEventShow");
    public static t r = new t("EventScreen cmdList");
    fv s = new fv();
    dt t;
    int u;
    int v;

    public cw() {
        this.n = new en(fq.aI, 2, 0, (ey)this);
        this.o = new en(fq.gM, 2, 1, (ey)this);
        this.a = eq.ai + 5;
        this.b = eq.ae / 4 * 3;
        if (this.b > 180) {
            this.b = 180;
        }
    }

    public void b() {
        this.n.a = fq.aI;
        this.o.a = fq.gM;
    }

    public void a(de de2) {
        super.a(de2);
        dg.t = 0;
    }

    public void f() {
        for (int i2 = 0; i2 < p.a(); ++i2) {
            bd bd2 = (bd)p.a(i2);
            if (!bd2.m) continue;
            p.d(bd2);
            --i2;
        }
        this.d = en.x * 3 / 2;
        if (eq.I) {
            this.d = 0;
        }
        this.c = (eq.af / 4 * 3 - (10 + eq.ai)) / this.a + 1;
        this.e = this.a * this.c + 10 + eq.ai;
        this.c += 2;
        this.f = 0;
        this.g = this.c;
        if (this.g > p.a()) {
            this.g = p.a();
        }
        this.h = eq.ag - this.b / 2;
        this.i = eq.ah - this.e / 2 - eq.ai / 2;
        this.j = (this.b - 6) / 32;
        this.k = (this.e - 6) / 32;
        this.g();
    }

    private void g() {
        r.b();
        en en2 = new en(fq.ac, -1, this);
        if (eq.I) {
            en2.a(this.h + this.b - 12, this.i + 10, dg.N, "");
            r.a(en2);
        } else {
            if (p.a() > 0) {
                en en3 = new en(fq.aa, 1, this);
                r.a(en3);
            }
            r.a(en2);
            this.a(0);
            this.gT = en2;
        }
        this.s.a(0, this.a * p.a() - (this.e - eq.ai - this.d), 0, 0);
        this.t = new dt(this.h, this.i, this.b, this.e, 0, 0, this.s.g);
        if (this.l >= p.a()) {
            this.l = eq.I ? -1 : 0;
        }
    }

    public void a(int n2) {
        this.m = 0;
        if (r.a() > 0) {
            int n3 = r.a();
            if (n3 == 1) {
                this.u = this.h + this.b / 2;
                this.v = 0;
            } else if (n3 == 2) {
                this.v = 20;
                this.u = this.h + this.b / 2 - this.v / 2 - en.w / 2;
            } else {
                this.v = 20;
                this.u = this.h + this.b / 2 - this.v / 2 - en.w / 2;
            }
            for (int i2 = 0; i2 < n3; ++i2) {
                en en2 = (en)r.a(i2);
                en2.h = false;
                if (n3 == 3 && i2 == 2) {
                    en2.a(this.h + this.b / 2, this.i + this.e - en.x - (n3 - 1) / 2 * (en.x + 5) + 7 + i2 / 2 * (en.x + 5) + n2, null, en2.a);
                } else {
                    en2.a(this.u + i2 % 2 * (en.w + this.v), this.i + this.e - en.x - (n3 - 1) / 2 * (en.x + 5) + 7 + i2 / 2 * (en.x + 5) + n2, null, en2.a);
                }
                if (i2 != 0) continue;
                en2.h = true;
            }
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.aV.a(this.aV.aV);
                break;
            }
            case 1: {
                if (this.l < 0 || this.l >= p.a()) {
                    return;
                }
                if (this.l > 0) {
                    t t2 = new t("EventScreen vec");
                    t2.a(this.n);
                    t2.a(this.o);
                    eq.t.a(t2, 2, fq.fk, false, null);
                    break;
                }
                this.n.a();
                break;
            }
            case 2: {
                if (this.l < 0 || this.l >= p.a()) {
                    return;
                }
                boolean bl2 = false;
                if (n3 == 1) {
                    bl2 = true;
                }
                bd bd2 = (bd)p.a(this.l);
                this.a(bl2, bd2);
            }
        }
    }

    public void b(n n2) {
        Object object;
        int n3;
        if (this.aV != null) {
            this.aV.b(n2);
        }
        if (eq.b != this) {
            return;
        }
        eq.a(n2);
        this.a(n2, this.h, this.i, this.b, this.e, fq.fk);
        int n4 = this.i + eq.ai + 3;
        if (p.a() > 0) {
            n2.a(this.h + 4, n4, this.b - 8, this.e - eq.ai - this.d - 6);
            n2.e();
            n2.b(this.h + 4, n4, this.b - 8, this.e - eq.ai - this.d - 6);
            n2.a(0, -this.s.c);
            if (this.l >= 0) {
                n2.a(-4873075);
                n2.c(this.h + 4, n4 - 2 + this.l * this.a, this.b - 8, this.a - 1, true);
            }
            n4 += this.a * this.f;
            for (n3 = this.f; n3 < this.g; ++n3) {
                if (n3 < 0 && n3 >= p.a()) continue;
                object = (bd)p.a(n3);
                int n5 = 0;
                if (((bd)object).c == 1 && eq.at % 20 > 9) {
                    n5 = 1;
                }
                dg.R.b(((bd)object).b * 2 + 1 - n5, this.h + 20, n4 + this.a / 2 - 2, 0, 3, n2);
                if (eq.I && n3 > 0) {
                    dg.H.b(0, this.h + this.b - 20, n4 + this.a / 2 - 2, 0, 3, n2);
                }
                m.s.a(n2, ((bd)object).e, this.h + 35, n4 + 1, 0, true);
                m.x.a(n2, ((bd)object).f, this.h + 42, n4 + 13, 0, true);
                n4 += this.a;
                if (n3 >= p.a() - 1) continue;
                n2.a(ey.hK[4]);
                n2.c(this.h + 6, n4 - 3, this.b - 12, 1, true);
            }
            n.a(n2);
            n2.d();
            n2.c();
        } else {
            m.x.a(n2, fq.fj, this.h + this.b / 2, n4 + 3, 2, true);
        }
        eq.a(n2);
        if (r != null) {
            for (n3 = 0; n3 < r.a(); ++n3) {
                object = (en)r.a(n3);
                ((en)object).a(n2, ((en)object).r, ((en)object).s);
            }
        }
        this.l(n2);
    }

    public void h() {
        if (eq.b == this) {
            this.aV.h();
        }
        int n2 = this.s.c;
        if (eq.I) {
            this.t.d();
        } else {
            this.s.a();
        }
        super.h();
        int n3 = p.a();
        for (int i2 = 0; i2 < p.a(); ++i2) {
            bd bd2 = (bd)p.a(i2);
            if (!bd2.m) continue;
            p.d(bd2);
            --i2;
        }
        if (this.l < 0 || this.l >= p.a()) {
            this.l = eq.I ? -1 : 0;
        }
        if (this.s.c != n2 || n3 != p.a()) {
            this.f = this.s.c / this.a;
            this.g = this.f + this.c;
            if (this.g > p.a()) {
                this.g = p.a();
                this.f = this.g - this.c;
            }
            if (this.f < 0) {
                this.f = 0;
            }
        }
    }

    public void a_() {
        if (p.a() > 0) {
            if (eq.ax[2]) {
                --this.l;
                eq.g(2);
            } else if (eq.ax[8]) {
                ++this.l;
                eq.g(8);
            }
            this.l = this.a(this.l, p.a() - 1, true);
            this.s.c(0, this.l * this.a - (this.e / 2 - eq.ai - this.d));
        } else if (r.a() > 1) {
            r.b();
            r.a(new en(fq.ac, -1, this));
            this.a(0);
            this.l = 0;
        }
        if (r != null) {
            int n2 = r.a();
            if (!eq.I && n2 > 0) {
                int n3 = this.m--;
                if (eq.ax[4]) {
                    eq.g(4);
                } else if (eq.ax[6]) {
                    ++this.m;
                    eq.g(6);
                }
                this.m = this.a(this.m, n2 - 1, false);
                if (n3 != this.m) {
                    for (int i2 = 0; i2 < n2; ++i2) {
                        en en2 = (en)r.a(i2);
                        en2.h = i2 == this.m;
                    }
                }
            }
        }
        if (eq.ax[5]) {
            eq.g(5);
            if (r != null && this.m < r.a()) {
                ((en)r.a(this.m)).a();
            }
        }
        super.a_();
    }

    public void b_() {
        int n2;
        if (eq.I) {
            this.t.b();
            this.s.c = this.t.i;
        }
        if (p.a() > 0 && eq.b(this.h, this.i + eq.ai, this.b, this.e - eq.ai) && (n2 = (eq.aq - (this.i + eq.ai)) / this.a) >= 0 && n2 <= p.a() - 1) {
            this.l = n2;
            this.l = this.a(this.l, p.a() - 1, false);
            boolean bl2 = false;
            if (eq.b(this.h + this.b - 30, this.i + eq.ai, 30, this.e - eq.ai) && this.l > 0) {
                bl2 = true;
            }
            bd bd2 = (bd)p.a(this.l);
            this.a(bl2, bd2);
            eq.aa = false;
        }
        if (r != null) {
            for (n2 = 0; n2 < r.a(); ++n2) {
                en en2 = (en)r.a(n2);
                en2.c();
            }
        }
    }

    public void a(boolean bl2, bd bd2) {
        if (bl2) {
            bd2.m = true;
            return;
        }
        t t2 = null;
        if (dg.t > 0) {
            --dg.t;
        }
        switch (bd2.b) {
            case 0: {
                dx.b(bd2.e);
                eq.j();
                bd2.c = 0;
                break;
            }
            case 1: {
                t2 = new t("EventScreen vec2");
                t2.a(new en(fq.ce, 1, 1, (ey)bd2));
                t2.a(new en(fq.cf, 1, 2, (ey)bd2));
                t2.a(new en(fq.ac, -1));
                eq.a(bd2.e + fq.cd, t2);
                bd2.c = 0;
                break;
            }
            case 2: {
                t2 = new t("EventScreen vec3");
                t2.a(new en(fq.ce, 2, 1, (ey)bd2));
                t2.a(new en(fq.cf, 2, 0, (ey)bd2));
                t2.a(new en(fq.ac, -1));
                eq.a(bd2.e + fq.cJ, t2);
                bd2.c = 0;
                break;
            }
            case 3: {
                t2 = new t("EventScreen vec4");
                t2.a(new en(fq.ce, 3, 1, (ey)bd2));
                t2.a(new en(fq.cf, 3, 0, (ey)bd2));
                t2.a(new en(fq.ac, -1));
                eq.a(bd2.e + fq.cP, t2);
                bd2.c = 0;
                break;
            }
            case 4: {
                t2 = new t("EventScreen vec5");
                t2.a(new en(fq.ce, 4, 1, (ey)bd2));
                t2.a(new en(fq.ch, 4, 2, (ey)bd2));
                t2.a(new en(fq.aC, 4, 0, (ey)bd2));
                eq.a(bd2.e + fq.fp + bd2.d + " " + fq.cl + ".", t2);
                bd2.c = 0;
                break;
            }
            case 5: {
                t2 = new t("EventScreen vec6");
                t2.a(new en(fq.ce, 5, 1, (ey)bd2));
                t2.a(new en(fq.ac, -1));
                eq.a(bd2.e + fq.fy, t2);
                bd2.c = 0;
            }
        }
    }

    public static bd a(String string, byte by2) {
        for (int i2 = 0; i2 < p.a(); ++i2) {
            bd bd2 = (bd)p.a(i2);
            if (bd2.m) {
                p.d(bd2);
                --i2;
                continue;
            }
            if (bd2.b != by2 || bd2.e.compareTo(string) != 0) continue;
            return bd2;
        }
        return null;
    }

    public static bd b(String string, byte by2) {
        for (int i2 = 0; i2 < q.a(); ++i2) {
            bd bd2 = (bd)q.a(i2);
            if (bd2.b != by2 || bd2.e.compareTo(string) != 0) continue;
            return bd2;
        }
        return null;
    }

    public static int c(String string, byte by2) {
        for (int i2 = 0; i2 < p.a(); ++i2) {
            bd bd2 = (bd)p.a(i2);
            if (bd2.b != by2 || bd2.e.compareTo(string) != 0) continue;
            return i2;
        }
        return -1;
    }

    public void a(String string, byte by2, String string2, int n2) {
        bd bd2 = cw.a(string, by2);
        if (bd2 == null) {
            bd2 = new bd(0, by2, string, string2);
            p.a(bd2);
            this.g();
            this.f = this.s.c / this.a;
            this.g = this.f + this.c;
            if (this.g > p.a()) {
                this.g = p.a();
                this.f = this.g - this.c;
            }
            if (this.f < 0) {
                this.f = 0;
            }
        } else if (by2 == 0) {
            bd2.f = string2;
        }
        if (string.compareTo(fq.dg) != 0) {
            ++dg.t;
            bd2.c = 1;
            bd2.d = n2;
            if (by2 != 0 || string.compareTo(fq.fT) != 0 && string.compareTo(fq.fS) != 0) {
                bd bd3 = cw.b(string, by2);
                if (bd3 == null) {
                    bd bd4 = new bd(bd2.a, bd2.b, bd2.e, bd2.f);
                    q.a(bd4);
                } else if (by2 == 0) {
                    bd3.f = bd2.f;
                }
            }
        }
    }
}

