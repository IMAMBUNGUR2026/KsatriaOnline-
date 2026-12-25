/*
 * Decompiled with CFR 0.152.
 */
public class dx
extends du {
    int a;
    int b;
    int c;
    int d;
    int e;
    byte f = (byte)5;
    static int g = 0;
    int h;
    public static t i = new t("MsgChat vecChatTab");
    static String[] j;
    public static dn k;
    public static en l;
    public static en m;
    public static en n;
    public static en o;
    public static en p;
    public static en q;
    boolean r;
    boolean s;
    eb B = new eb();
    dt C;
    fv D = new fv();
    int E = dw.aa;
    int F = dw.ab;
    int G;
    int H;
    int I;

    public dx() {
        this.t = eq.ae / 4 * 3;
        if (this.t < 160) {
            this.t = 160;
        } else if (this.t > 240) {
            this.t = 240;
        }
        this.u = eq.af - en.x * 2 - 16;
        if (this.u > 240) {
            this.u = 240;
        }
        this.I = (this.u - 3 * this.E) / eq.aj + 5;
        this.v = eq.ag - this.t / 2;
        this.w = eq.ah - this.u / 2;
        this.D.a(0, 0, 0, 0);
        this.a = this.E * 3;
        if (this.a > 70) {
            this.a = 70;
        }
        if (this.E < 20) {
            this.f = (byte)4;
        }
        this.b = (this.t - this.a - 20) / (this.E - 1) + 1;
        this.c = g - this.b / 2;
        if (this.c < 0) {
            this.c = 0;
        }
        this.d = this.c + this.b;
        if (this.d > i.a()) {
            this.d = i.a();
        }
        this.e = (this.t - (this.b - 1) * (this.E - 1) - this.a) / 2;
        l = new en(fq.aE, 0, this);
        m = new en(fq.aG, 1, this);
        n = new en(fq.dl, -1, this);
        o = new en(fq.aa, 2, this);
        p = new en(fq.ce, 3, this);
        q = new en(fq.cf, 4, this);
        this.C = new dt(this.v, this.w + this.E, this.t, this.u - 3 * this.E, 0, 0, 0);
        this.B.a(this.v + this.t - 6, this.w + this.E + 10, this.u - this.E - j.b() - 25, dw.ax[9]);
        this.b();
    }

    public void a() {
        dx.l.a = fq.aE;
        dx.m.a = fq.aG;
        dx.n.a = fq.dl;
        dx.o.a = fq.aa;
        dx.p.a = fq.ce;
        dx.q.a = fq.cf;
    }

    public void b() {
        if (i.a() != 0) {
            if (k == null && i.a() > 0) {
                if (g < 0 || g >= i.a()) {
                    g = 0;
                }
                k = (dn)i.a(g);
                this.g();
            }
            if (k != null) {
                this.g();
            }
            if (eq.I) {
                o.a(this.v + this.t - 12, this.w - 14, dg.N, "");
            }
            this.gS = o;
        }
    }

    public void c() {
        g = 0;
        this.D.a(0, 0, 0, 0);
        this.C = new dt(this.v, this.w + this.E, this.a, this.u - 3 * this.E, 0, 0, 0);
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                eq.l();
                break;
            }
            case 0: {
                k.a(cx.g.cX);
                break;
            }
            case 1: {
                if (g < 0 || g >= i.a()) {
                    return;
                }
                dn dn2 = (dn)i.a(g);
                if (dn2 == null) break;
                bd bd2 = cw.a(dn2.b, (byte)0);
                if (bd2 != null) {
                    bd2.m = true;
                }
                i.b(g);
                if (g > 0) {
                    --g;
                }
                if (i.a() == 0) {
                    k = null;
                    this.gS = null;
                    this.gU = null;
                    this.gT = n;
                    break;
                }
                this.g();
                break;
            }
            case 2: {
                if (eq.I && i.a() == 1) {
                    eq.l();
                    return;
                }
                t t2 = new t("MsgChat menu");
                if (g > 0) {
                    t2.a(m);
                }
                t2.a(n);
                eq.t.a(t2, 2, fq.ci, false, null);
                break;
            }
            case 3: {
                gq.a().a((byte)1, dx.k.c);
                m.a();
                break;
            }
            case 4: {
                gq.a().a((byte)2, dx.k.c);
                m.a();
                break;
            }
        }
        super.a(n2, n3);
    }

    public void b(n n2) {
        eq.a(n2);
        ey.c(n2, this.v - 10, this.w - eq.ai - 6, this.t + 20, this.u + eq.ai + 12, 0);
        this.a(n2);
        ey.a(n2, fq.ci, this.v + this.t / 2, this.w - eq.ai + eq.ai / 4, 2, 0);
        int n3 = this.v + this.e;
        int n4 = this.w + this.F;
        if (i.a() > 0 && k != null) {
            Object object;
            int n5;
            if (this.c > 0) {
                n2.a(dw.af[13], 0, this.r && eq.at % 6 < 3 ? 16 : 0, 13, 8, 6, n3 - 6, n4 + this.F * 2, 3, true);
            }
            n2.a(dw.ax[7]);
            for (n5 = this.c; n5 < g; ++n5) {
                object = (dn)i.a(n5);
                this.a(n2, n3, n4, this.E, this.E, ((dn)object).e, (int)((dn)object).d);
                m.w.a(n2, j[n5], n3 + this.E / 2, n4 + this.E / 2 - 7, 2, true);
                n3 += this.E - 1;
            }
            this.h = n3;
            n3 += this.a - 1;
            for (n5 = g + 1; n5 < this.d; ++n5) {
                object = (dn)i.a(n5);
                this.a(n2, n3, n4, this.E, this.E, ((dn)object).e, (int)((dn)object).d);
                m.w.a(n2, j[n5], n3 + this.E / 2, n4 + this.E / 2 - 7, 2, true);
                n3 += this.E - 1;
            }
            if (this.d < i.a()) {
                n2.a(dw.af[13], 0, this.s && eq.at % 6 < 3 ? 24 : 8, 13, 8, 6, n3 + 7, n4 + this.F * 2, 3, true);
            }
            this.a(n2, this.h, n4 - 1, this.a);
            String string = "";
            string = m.s.a(dx.k.b) < this.a - 4 ? dx.k.b : dx.k.b.substring(0, (this.f - 1) * 2) + "..";
            object = m.s;
            ((m)object).a(n2, string, this.h + this.a / 2, n4 + this.E / 2 - 7, 2, true);
            n2.a(this.v, n4 += this.E, this.t, this.u - this.E - 7 - (dx.k.g == 0 ? 17 : 0));
            n2.e();
            n2.b(this.v, n4, this.t, this.u - this.E - 7 - (dx.k.g == 0 ? 17 : 0));
            n2.a(0, -this.D.c);
            this.G = this.D.c / eq.aj - 2;
            if (this.G < 0) {
                this.G = 0;
            }
            this.H = this.G + this.I;
            for (int i2 = this.G; i2 <= this.H; ++i2) {
                if (i2 >= dx.k.a.a() || i2 < 0) continue;
                bm bm2 = (bm)dx.k.a.a(i2);
                dw.b(bm2.b).a(n2, bm2.a, this.v + this.F, n4 + 2 + i2 * eq.aj, 0, true);
            }
            n.a(n2);
            n2.d();
            n2.c();
            eq.a(n2);
            if (this.D.g > 0) {
                this.B.b(n2);
            }
            if (dx.k.g == 0) {
                dx.k.f.b(n2);
            }
        } else {
            m.x.a(n2, fq.aF, this.v + this.t / 2, (n4 += this.E) + 2, 2, true);
        }
        super.b(n2);
    }

    public void a_() {
        if (i.a() > 0 && k != null) {
            int n2 = g++;
            if (eq.ax[4]) {
                if (g != 0) {
                    --g;
                }
                eq.g(4);
            } else if (eq.ax[6]) {
                eq.g(6);
            }
            g = this.a(g, i.a() - 1, true);
            if (eq.ax[2]) {
                this.D.e -= eq.aj;
                if (this.D.e < 0) {
                    this.D.e = 0;
                }
                eq.g(2);
            } else if (eq.ax[8]) {
                this.D.e += eq.aj;
                if (this.D.e > this.D.g) {
                    this.D.e = this.D.g;
                }
                eq.g(8);
            }
            if (n2 != g) {
                this.g();
            }
        }
        super.a_();
    }

    public void h() {
        if (eq.I) {
            this.C.b();
            this.D.c = this.C.i;
        }
        this.r = false;
        this.s = false;
        if (i.a() > 0 && k != null) {
            for (int i2 = 0; i2 < i.a(); ++i2) {
                if (i2 >= this.c && i2 < this.d) continue;
                dn dn2 = (dn)i.a(i2);
                if (!dn2.e) continue;
                if (i2 < this.c) {
                    this.r = true;
                    continue;
                }
                this.s = true;
            }
            if (i.a() == 0) {
                g = 0;
            }
            if (this.D.g > 0) {
                this.B.a(this.D.c, this.D.g);
            }
            if (eq.I) {
                this.C.d();
            } else {
                this.D.a();
                this.D.a();
            }
            if (dx.k.g == 0) {
                dx.k.f.h();
            }
        } else if (k == null && i.a() > 0) {
            g = 0;
            k = (dn)i.a(g);
            this.g();
        }
        this.a_();
        this.b_();
        super.h();
    }

    public void b_(int n2) {
        if (i.a() > 0 && k != null && dx.k.g == 0) {
            dx.k.f.d(n2);
        }
        super.b_(n2);
    }

    public static void f() {
        j = new String[i.a()];
        for (int i2 = 0; i2 < j.length; ++i2) {
            dn dn2 = (dn)i.a(i2);
            dx.j[i2] = dn2.b.length() <= 4 ? dn2.b : dn2.b.substring(0, 4);
        }
    }

    public void b(int n2) {
        if (eq.I) {
            this.C.l = dx.k.k;
            if (this.C.i + this.u / 4 > this.C.l && this.C.l > 0) {
                this.C.h += eq.aj * n2;
            }
        } else {
            this.D.g = dx.k.k;
            if (this.D.c + this.u / 4 > this.D.g) {
                this.D.e += eq.aj * n2;
            }
        }
    }

    public void g() {
        k = (dn)i.a(g);
        if (this.gS == null) {
            this.gS = o;
        }
        if (dx.k.g == 0) {
            dx.k.f.b("");
            if (!eq.I) {
                dx.k.f.a(true);
                this.gU = l;
                this.gT = dx.k.f.a();
            }
        } else if (dx.k.g == 2) {
            this.gU = p;
            this.gT = q;
        } else {
            this.gU = null;
            this.gT = null;
        }
        if (dx.k.d > 0) {
            dx.k.d = (byte)-1;
            dx.k.e = false;
        }
        if (dx.k.k > 0) {
            int n2 = dx.k.k - this.u / 4;
            if (n2 < 0) {
                n2 = 0;
            }
            if (eq.I) {
                this.C.l = dx.k.k;
                this.C.h = dx.k.k;
            } else {
                this.D.a(0, dx.k.k, 0, n2);
                this.D.e = dx.k.k;
            }
        } else if (!eq.I) {
            this.D.a(0, 0, 0, 0);
        } else {
            this.C.l = 0;
            this.C.h = 0;
        }
        this.c = g - this.b / 2;
        if (this.c < 0) {
            this.c = 0;
        }
        this.d = this.c + this.b;
        if (this.d > i.a()) {
            this.d = i.a();
            this.c = this.d - this.b;
            if (this.c < 0) {
                this.c = 0;
            }
        }
        dx.f();
        dl.g = 10;
    }

    public void b_() {
        if (i.a() > 0 && k != null) {
            if (dx.k.g == 0) {
                dx.k.f.g();
            }
            if (eq.aa) {
                int n2 = this.v;
                int n3 = this.w;
                int n4 = n2 + this.e;
                int n5 = n4 + (this.b - 1) * (this.E - 1) + this.a;
                int n6 = g;
                if (eq.c(this.v, n3, this.t, this.E)) {
                    if (eq.ap < this.h && eq.ap > n4) {
                        n6 = g + (eq.ap - this.h) / (this.E - 1) - 1;
                        dl.g = 10;
                    } else if (eq.ap > this.h + this.a && eq.ap < n5) {
                        n6 = g + (eq.ap - this.h - this.a) / (this.E - 1) + 1;
                    } else if (eq.ap < n4) {
                        n6 = g - this.b;
                    } else if (eq.ap > n5) {
                        n6 = g + this.b;
                    }
                }
                if ((n6 = this.a(n6, i.a() - 1, false)) != g) {
                    g = n6;
                    this.g();
                    eq.aa = false;
                    dl.g = 10;
                }
            }
        }
        super.b_();
    }

    public void a(String string, String string2, String string3, byte by2, boolean bl2) {
        String[] stringArray;
        for (int i2 = 0; i2 < i.a(); ++i2) {
            stringArray = (String[])i.a(i2);
            if (stringArray.b.compareTo(string) != 0) continue;
            if (bl2) {
                g = i2;
            }
            if (string3.length() > 0) {
                stringArray.a(string2 + string3, string);
                String[] stringArray2 = m.x.b(string3, eq.j.b / 5 * 2);
                eq.j.a(string, (byte)0, stringArray2[0], 0);
            }
            return;
        }
        dn dn2 = new dn(string, by2);
        if (by2 == 0) {
            dn2.a(fq.bv + string, string);
        }
        if (string3.length() > 0) {
            dn2.a(string2 + string3, string);
            stringArray = m.x.b(string3, eq.j.b / 2);
            eq.j.a(string, (byte)0, stringArray[0], 0);
        }
        i.a(dn2);
        this.i();
        if (bl2) {
            g = i.a() - 1;
        }
    }

    public void i() {
        dx.f();
        this.c = g - this.b / 2;
        if (this.c < 0) {
            this.c = 0;
        }
        this.d = this.c + this.b;
        if (this.d > i.a()) {
            this.d = i.a();
            this.c = this.d - this.b;
            if (this.c < 0) {
                this.c = 0;
            }
        }
    }

    public void a(n n2, int n3, int n4, int n5, int n6, boolean bl2, int n7) {
        if (bl2 && (n7 + eq.at) % 8 < 4) {
            dl.g = 10;
            if (eq.J) {
                dw.a(n2, n3 + 1, n4 + 1, n5 - 2, n6 - this.F - 1, 3);
            } else {
                n2.a(dw.af[10], 0, 0, n5 - 2, n6 - this.F - 1, 0, n3 + 1, n4 + 1, 0, true);
            }
        }
        n2.c(n3, n4 + 1, 1, n6 - 1, true);
        n2.c(n3 + 1, n4, n5 - 2, 1, true);
        n2.c(n3 + n5 - 1, n4 + 1, 1, n6 - 1, true);
    }

    public void a(n n2, int n3, int n4, int n5) {
        if (eq.J) {
            dw.a(n2, n3, n4, n5, 32, 2);
        } else {
            for (int i2 = 0; i2 <= n5 / 32; ++i2) {
                if (i2 == 0) {
                    n2.a(dw.af[9], n3, n4, 0, true);
                    continue;
                }
                if (i2 == n5 / 32) {
                    n2.a(dw.af[9], 0, 0, 32, 32, 2, n3 + n5 - 32, n4, 0, true);
                    continue;
                }
                n2.a(dw.af[2], n3 + i2 * 32, n4, 0, true);
            }
        }
    }

    public void a(n n2) {
        if (eq.J) {
            dw.a(n2, this.v, this.w + this.E, this.t, this.u - this.E, 2);
        } else {
            int n3 = this.u - this.E;
            int n4 = this.t / 32;
            int n5 = n3 / 32;
            for (int i2 = 0; i2 <= n4; ++i2) {
                for (int i3 = 0; i3 <= n5; ++i3) {
                    if (i2 == n4) {
                        if (i3 == n5) {
                            n2.a(dw.af[2], this.v + this.t - 32, this.w + this.u - 32, 0, true);
                            continue;
                        }
                        n2.a(dw.af[2], this.v + this.t - 32, this.w + this.E + i3 * 32, 0, true);
                        continue;
                    }
                    if (i3 == n5) {
                        n2.a(dw.af[2], this.v + i2 * 32, this.w + this.u - 32, 0, true);
                        continue;
                    }
                    n2.a(dw.af[2], this.v + i2 * 32, this.w + this.E + i3 * 32, 0, true);
                }
            }
        }
    }

    public boolean a(String string) {
        for (int i2 = 0; i2 < i.a(); ++i2) {
            dn dn2 = (dn)i.a(i2);
            if (dn2.g != 2 || dn2.c.compareTo(string) != 0) continue;
            return false;
        }
        return true;
    }

    public static void c(int n2) {
        if (eq.y != eq.i && i != null && n2 >= 0 && n2 < i.a()) {
            g = n2;
        }
    }

    public static void b(String string) {
        for (int i2 = 0; i2 < i.a(); ++i2) {
            dn dn2 = (dn)i.a(i2);
            if (dn2.b.compareTo(string) != 0) continue;
            g = i2;
            break;
        }
    }

    public void j() {
        for (int i2 = 0; i2 < i.a(); ++i2) {
            dn dn2 = (dn)i.a(i2);
            int n2 = dn2.a.a();
            if (n2 <= 80) continue;
            for (int i3 = 0; i3 < n2 - 80; ++i3) {
                dn2.a.b(i2);
            }
            dn2.a();
        }
    }
}

