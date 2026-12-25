/*
 * Decompiled with CFR 0.152.
 */
public class cu
extends de {
    public static boolean a = true;
    int b;
    int c;
    int d;
    int e;
    int f = 0;
    bb g;
    String[] h;
    String[] i;
    byte j;
    public static final byte k = 0;
    public static final byte l = 1;
    en m;
    en n;
    en o;
    en p;
    en q;
    en r;
    en s;
    en t;
    en u;
    en v;
    en w;
    en x;
    en y;
    en z;
    en A;
    ds B;
    dt C;
    fv D = new fv();
    public byte[] E = new byte[]{0, 1, 2, 1};
    public byte F = 0;

    public cu() {
        if (eq.I) {
            this.f = en.x;
        }
        this.a(180);
    }

    public void a(int n2) {
        this.d = n2;
        this.e = n2;
        if (this.e > eq.af - 20) {
            this.e = eq.af - 20;
        }
        if (this.d > eq.ae - 20) {
            this.d = eq.ae - 20;
        }
        this.b = eq.ag - this.d / 2;
        this.c = eq.ah - this.e / 2;
    }

    public void a(de de2) {
        super.a(de2);
        eq.l();
    }

    public void a(bb bb2, byte by2) {
        this.j = by2;
        this.g = bb2;
        if (this.g == null) {
            this.aV.a(this.aV.aV);
            return;
        }
        this.b();
        this.w = new en(fq.ac, -1, this);
        this.o = new en(fq.fE, 2, this);
        if (by2 == 1) {
            this.o.a = fq.fO;
            this.gS = this.o;
        } else if (by2 == 0) {
            this.m = new en(fq.aa, 0, this);
            this.p = new en(fq.fF + fq.cl, 3, this);
            this.q = new en(fq.fF + fq.cm, 4, this);
            this.r = new en(fq.ch + " " + fq.bQ, 6, this);
            this.s = new en(fq.dG, 7, this);
            this.t = new en(fq.fI, 8, this);
            this.u = new en(fq.fJ, 9, this);
            this.v = new en(fq.fK, 2, this);
            this.x = new en(fq.fR, 11, this);
            this.y = new en(fq.fU, 12, this);
            this.z = new en(fq.fV, 13, this);
            this.A = new en(fq.ek + " " + fq.fA, 14, this);
            this.gS = this.m;
        }
        this.gT = this.w;
        if (eq.I) {
            this.gS.a(this.b + this.d / 2, this.c + this.d - en.x / 2 - 4, dg.L, this.gS.a);
            this.gT.a(this.b + this.d - 12, this.c + 10, dg.N, "");
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.aV.a(this.aV.aV);
                break;
            }
            case 0: {
                t t2 = new t("Clan_Screen menu");
                if (this.j == 1) {
                    t2.a(this.o);
                    t2.a(this.n);
                } else if (this.j == 0) {
                    if (cx.g.dm == null || cx.g.dm.W) {
                        this.aV.a(this.aV.aV);
                        eq.a(fq.fW);
                        return;
                    }
                    t2.a(this.o);
                    t2.a(this.r);
                    t2.a(this.y);
                    if (cx.g.dm.c()) {
                        t2.a(this.s);
                        t2.a(this.A);
                    }
                    t2.a(this.p);
                    t2.a(this.q);
                    if (cx.g.dm.o != 127) {
                        t2.a(this.x);
                    }
                }
                eq.t.a(t2, 2, fq.dG, false, null);
                break;
            }
            case 1: {
                gq.a().b((byte)0, this.g.b);
                eq.a(fq.cy);
                break;
            }
            case 2: {
                gq.a().b((byte)13, this.g.b);
                eq.a(fq.aN, new en(fq.ac, -1));
                break;
            }
            case 3: {
                this.B = new ds();
                this.B.a(fq.fG, new en(fq.fF, 5, 6, (ey)this), true, fq.fF + fq.cl);
                eq.x = this.B;
                break;
            }
            case 4: {
                this.B = new ds();
                this.B.a(fq.fH, new en(fq.fF, 5, 7, (ey)this), true, fq.fF + fq.cm);
                eq.x = this.B;
                break;
            }
            case 5: {
                int n4 = 0;
                try {
                    n4 = Integer.parseInt(this.B.a.l());
                }
                catch (Exception exception) {
                    return;
                }
                if (n4 <= 0) break;
                gq.a().c((byte)n3, n4);
                eq.a(fq.aQ);
                break;
            }
            case 6: {
                gq.a().e((byte)14, cx.g.cX);
                eq.a(fq.aN, new en(fq.ac, -1));
                break;
            }
            case 7: {
                if (cx.g.dm == null || cx.g.dm.W) {
                    this.aV.a(this.aV.aV);
                    eq.a(fq.fW);
                    return;
                }
                if (cx.g.dm.o == 127) {
                    t t3 = new t("Clan_Screen menu2");
                    t3.a(this.v);
                    t3.a(this.t);
                    t3.a(this.u);
                    t3.a(this.z);
                    eq.t.a(t3, 2, fq.dG, false, null);
                    break;
                }
                this.v.a();
                break;
            }
            case 8: {
                this.B = new ds();
                this.B.a(fq.fL, new en(fq.aJ, 10, 16, (ey)this), false, fq.aJ + " " + fq.fM);
                eq.x = this.B;
                break;
            }
            case 9: {
                this.B = new ds();
                this.B.a(fq.fL, new en(fq.aJ, 10, 17, (ey)this), false, fq.aJ + " " + fq.fN);
                eq.x = this.B;
                break;
            }
            case 10: {
                String string = this.B.a.l();
                if (string == null) break;
                gq.a().g((byte)n3, string);
                eq.a(fq.aQ);
                break;
            }
            case 11: {
                eq.c(fq.gB, new en(fq.fR, 15, this));
                break;
            }
            case 12: {
                eq.i.a(fq.fT, "", "", (byte)0, true);
                eq.j();
                break;
            }
            case 13: {
                this.B = new ds();
                this.B.a(fq.fL, new en(fq.aJ, 10, 2, (ey)this), false, fq.aJ + " " + fq.fs);
                eq.x = this.B;
                break;
            }
            case 14: {
                gq.a().l((byte)21);
                eq.a(fq.aQ);
                break;
            }
            case 15: {
                gq.a().f((byte)18, cx.g.cX);
                this.aV.a(this.aV.aV);
            }
        }
    }

    public void b(n n2) {
        int n3;
        if (this.aV != null) {
            this.aV.b(n2);
        }
        if (eq.b != this) {
            return;
        }
        eq.a(n2);
        int n4 = this.c;
        int n5 = this.b;
        this.a(n2, n5, n4, this.d, this.e, fq.fA);
        n5 += 5;
        n2.a(this.b, n4 += eq.ai + 2, this.d, this.e - eq.ai - this.f - 5);
        n2.e();
        n2.b(this.b, n4, this.d, this.e - eq.ai - this.f - 5);
        n2.a(0, -this.D.c);
        ey.a(n2, this.g.d, this.b + this.d / 2, n4 + 4, 2);
        m.s.a(n2, fq.fB, n5, n4 += eq.aj + eq.aj / 2, 0, true);
        fi fi2 = ca.i(this.g.a);
        if (fi2.a != null) {
            if (p.b(fi2.a.a) / 18 == 3) {
                if (eq.at % 6 == 0) {
                    n3 = this.E.length;
                    if (n3 == 0) {
                        n3 = 1;
                    }
                    this.F = (byte)((this.F + 1) % n3);
                }
                n2.a(fi2.a, 0, this.E[this.F] * 18, 18, 18, 0, n5 + 70, n4 + 6, 3, true);
            } else {
                n2.a(fi2.a, n5 + 70, n4 + 6, 3, true);
            }
        }
        m.s.a(n2, this.g.c, n5 + 78, n4, 0, true);
        m.s.a(n2, fq.ai + this.g.j + " +" + this.g.m / 10 + "," + this.g.m % 10 + "%" + "    " + fq.ez + ": " + this.g.k, n5, n4 += eq.aj, 0, true);
        m.s.a(n2, fq.j + this.g.h + "/" + this.g.i, n5, n4 += eq.aj, 0, true);
        m.s.a(n2, fq.hD[0] + ": " + this.g.f, n5, n4 += eq.aj, 0, true);
        n4 += eq.aj;
        for (n3 = 0; n3 < this.h.length; ++n3) {
            m.x.a(n2, this.h[n3], n5, n4, 0, true);
            n4 += eq.aj;
        }
        m.s.a(n2, fq.fZ + bg.a(this.g.n), n5, n4, 0, true);
        m.s.a(n2, fq.ga + bg.a((long)this.g.l), n5, n4 += eq.aj, 0, true);
        if (this.g.r != null) {
            for (n3 = 0; n3 < this.g.r.length; ++n3) {
                n4 += 20;
                fi2 = ca.j(this.g.r[n3].a);
                if (fi2.a != null) {
                    n2.a(fi2.a, n5 + 9, n4 + 5, 3, true);
                }
                m.y.a(n2, this.g.r[n3].b + "", n5 + 16, n4 + 4, 2, true);
                m.s.a(n2, ": " + this.g.r[n3].c, n5 + 22, n4, 0, true);
            }
            n4 += 5;
        }
        n4 += eq.aj;
        for (n3 = 0; n3 < this.i.length; ++n3) {
            m.x.a(n2, this.i[n3], n5, n4, 0, true);
            n4 += eq.aj;
        }
        n.a(n2);
        n2.d();
        n2.c();
        if (eq.b == this && !eq.t.a && eq.x == null && eq.y == null) {
            super.b(n2);
        }
    }

    public void b() {
        if (this.g.e.length() > 100) {
            this.a(220);
        } else if (this.g.g.length() > 100) {
            this.a(220);
        }
        this.h = m.x.b(this.g.e, this.d - 10);
        this.i = m.x.b(this.g.g, this.d - 10);
        int n2 = eq.ai + 2 + (6 + this.i.length + this.h.length) * eq.aj;
        if (this.g.r != null) {
            n2 += 20 * this.g.r.length + 5;
        }
        this.C = n2 > this.e - eq.ai - this.f - 5 ? new dt(this.b, this.c, this.d, this.e, 0, 0, n2 - (this.e - eq.ai - this.f - 5)) : new dt(this.b, this.c, this.d, this.e, 0, 0, 0);
        this.D.a(0, this.C.l, 0, 0);
        a = false;
    }

    public void h() {
        if (this.aV != null) {
            this.aV.h();
        }
        if (a) {
            this.b();
            a = false;
        }
        if (eq.I) {
            this.C.d();
            this.D.c = this.C.i;
        } else {
            this.D.a();
        }
        super.h();
    }

    public void a_() {
        if (this.D.g > 0) {
            if (eq.ax[2]) {
                if (this.D.e > 0) {
                    this.D.e -= eq.aj;
                }
                if (this.D.e < 0) {
                    this.D.e = 0;
                }
                eq.g(2);
            } else if (eq.ax[8]) {
                if (this.D.e < this.D.g) {
                    this.D.e += eq.aj;
                }
                if (this.D.e > this.D.g) {
                    this.D.e = this.D.g;
                }
                eq.g(2);
            }
        }
        super.a_();
    }

    public void b_() {
        if (eq.I) {
            this.C.b();
        }
        super.b_();
    }
}

