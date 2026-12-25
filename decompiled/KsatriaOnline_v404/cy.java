/*
 * Decompiled with CFR 0.152.
 */
public class cy
extends de {
    public static ci a = new ci();
    public static bi b = new bi();
    public static o c = new o();
    int d;
    int e;
    int f = 180;
    int g;
    int h;
    int i;
    int j;
    int k;
    int l;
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
    dw x = new dw();
    public static byte y = 0;
    public static byte z = 1;
    public static byte A = (byte)100;
    byte B;
    int C = dw.aa;
    int D = 0;
    aw E;

    public void a(de de2) {
        super.a(de2);
        if (!eq.I) {
            this.j = 0;
            this.E = (aw)c.a("" + (this.j + this.D));
        } else {
            this.j = -1;
        }
        this.x.ap = null;
        this.E = null;
    }

    public cy() {
        if (eq.K) {
            this.f = 160;
        }
        this.i = 12;
        this.g = 6;
        this.h = 2;
        this.d = eq.ag - this.f / 2;
        this.e = eq.ah - this.f / 2;
        if (!eq.I) {
            this.e -= en.x / 2;
        }
        this.k = this.d + this.f / 2 - this.g * this.C / 2;
        this.l = this.e + this.f / 3 * 2;
        this.m = new en(fq.ac, -1);
        this.n = new en(fq.aa, 0);
        this.o = new en(fq.ci, 0);
        this.p = new en(fq.bk, 1);
        this.q = new en(fq.cj, 2);
        this.r = new en(fq.bp, 3);
        this.t = new en(fq.fo, 4);
        this.s = new en(fq.ce, 1);
        if (eq.I) {
            this.s.a(this.d + this.f / 2, this.e + this.f + en.x / 2, null, this.s.a);
            this.m.a(this.d + this.f - 12, this.e + 10, dg.N, "");
        }
        this.u = new en(fq.at, 0, this);
        this.w = new en(fq.s, 1, this);
        this.v = new en(fq.r, 2, this);
        if (eq.I) {
            this.w.a(this.d + en.w / 2, this.l - en.x / 2, dg.P, this.w.a);
            this.v.a(this.d + en.w / 2, this.l - en.x / 2, dg.P, this.v.a);
        }
        if (!eq.I) {
            this.gU = this.w;
        }
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (this.aV.aV != null) {
                    this.aV.a(this.aV.aV);
                    break;
                }
                this.aV.a();
                break;
            }
            case 0: {
                this.b();
                break;
            }
            case 1: {
                gq.a().c((byte)1, cy.b.cX);
            }
        }
        super.b(n2, n3);
    }

    public void a(int n2, int n3) {
        aw aw2 = (aw)c.a("" + (this.j + this.D));
        switch (n2) {
            case 0: {
                if (aw2 == null) break;
                gq.a().a(5, null, "", (short)cy.b.cP, aw2.V, (byte)0);
                s.b("send buy fastion item to sv " + aw2.V + " " + cy.b.cP);
                break;
            }
            case 1: {
                this.D = 12;
                if (eq.I) break;
                this.gU = this.v;
                break;
            }
            case 2: {
                this.D = 0;
                if (eq.I) break;
                this.gU = this.w;
            }
        }
    }

    public void c(int n2, int n3) {
        switch (n2) {
            case 1: {
                gq.a().a((byte)0, cy.b.cX);
                break;
            }
            case 0: {
                eq.i.a(cy.b.cX, "", "", (byte)0, true);
                eq.j();
                break;
            }
            case 2: {
                gq.a().b((byte)1, cy.b.cX);
                break;
            }
            case 3: {
                gq.a().a((byte)0, cy.b.cX, (byte)0, (short)0, 0);
                break;
            }
            case 4: {
                gq.a().c((byte)0, cy.b.cX);
                break;
            }
        }
        super.c(n2, n3);
    }

    public void a(byte by2) {
        if (eq.I) {
            this.gU = null;
        }
        this.B = by2;
        if (by2 == z) {
            if (!eq.I) {
                this.gT = this.m;
                this.gU = this.s;
                this.gS = this.n;
            } else {
                this.gU = this.s;
                this.gT = this.m;
            }
        } else {
            this.B = y;
            if (!eq.I) {
                this.gT = this.m;
                this.gS = this.n;
            } else {
                this.gT = this.m;
            }
        }
    }

    private void b() {
        t t2 = new t("Info_Other_Player menu");
        t2.a(this.o);
        t2.a(this.p);
        if (cl.S == null || cl.S.b.a() < 5) {
            t2.a(this.q);
        }
        t2.a(this.r);
        if (this.B == y && gd.N != 1) {
            t2.a(this.t);
        }
        eq.t.a(t2, 2, fq.ar, false, null);
    }

    public void b(n n2) {
        int n3;
        int n4;
        this.aV.b(n2);
        if (eq.b != this) {
            return;
        }
        eq.a(n2);
        int n5 = this.e;
        int n6 = this.d;
        this.a(n2, n6, n5, this.f, this.f, cy.b.cX);
        n6 += 10;
        n5 += eq.ai + 2;
        if (cy.b.dm != null) {
            b.b(n2, n6 - 10 + this.f / 2, n5 + 7, -2);
            n5 += this.i;
        }
        m.x.a(n2, fq.ai + cy.b.bM, n6, n5, 0, false);
        m.x.a(n2, "HP: " + cy.b.bD + "/" + cy.b.bE, n6, n5 += this.i, 0, false);
        n5 += this.i;
        if (a != null) {
            a.a(n2, this.d + this.f / 2 + 30, this.e + 90 - dw.aa / 2 + 5, dw.aa, dw.aa / 2, 0, 0);
        }
        b.c(n2, this.d + this.f / 2, this.e + 90, 0);
        for (n4 = 0; n4 < eh.aS; n4 = (int)((byte)(n4 + 1))) {
            n3 = this.k + n4 % this.g * this.C;
            int n7 = this.l + n4 / this.g * this.C;
            aw aw2 = (aw)c.a("" + (n4 + this.D));
            if (aw2 != null) {
                if (aw2.V > -1) {
                    aw2.a(n2, n3 + dw.aa / 2, n7 + dw.aa / 2, dw.aa, 0, 0);
                } else if (this.D < 12) {
                    n2.a(dw.af[6], 0, n4 * 20, 20, 20, 0, n3 + dw.aa / 2, n7 + dw.aa / 2, 3, false);
                }
            } else if (this.D < 12) {
                n2.a(dw.af[6], 0, n4 * 20, 20, 20, 0, n3 + dw.aa / 2, n7 + dw.aa / 2, 3, false);
            }
            n2.a(dw.ax[4]);
            n2.b(n3, n7, this.C, this.C, false);
        }
        n2.a(dw.ax[3]);
        if (this.j >= 0) {
            n4 = this.k + this.j % this.g * this.C;
            n3 = this.l + this.j / this.g * this.C;
            n2.b(n4, n3, this.C, this.C, false);
            n2.a(dw.ax[2]);
            n2.b(n4 + 1, n3 + 1, this.C - 2, this.C - 2, false);
        }
        if (eq.I) {
            if (this.D < 12) {
                this.w.a(n2, this.d + en.w / 2, this.l - en.x / 2);
            } else {
                this.v.a(n2, this.d + en.w / 2, this.l - en.x / 2);
            }
        }
        if (!eq.t.a && eq.x == null && dw.aC > dw.ao) {
            this.x.b(n2, false);
        }
        super.b(n2);
    }

    public void h() {
        if (eq.I) {
            if (this.D < 12) {
                this.w.c();
            } else {
                this.v.c();
            }
        }
        if (b == null) {
            this.m.a();
        }
        this.aV.h();
        if (this.x.ap != null) {
            this.x.ap.d();
        }
        if (this.E != null) {
            this.a(this.E);
        }
        if (this.x != null) {
            this.x.h();
        }
    }

    public void a(aw aw2) {
        if (dw.aC < dw.ao + 2 && ++dw.aC == dw.ao) {
            this.b(aw2);
        }
        if (this.x.aD == null && aw2 != null && aw2.u != 5) {
            if (aw2.k == null) {
                if (aw2.o % 100 == 3) {
                    if (this.x.a == 0) {
                        gq.a().a((byte)0, (byte)aw2.V);
                    }
                    ++aw2.o;
                } else {
                    ++aw2.o;
                }
            } else {
                this.x.aO = aw2.M;
                this.x.aD = aw2.k;
                this.x.aG = aw2.m;
                this.c(aw2);
            }
        }
    }

    public void a_() {
        int n2 = this.j;
        if (this.x.ap != null) {
            if (eq.ax[2]) {
                this.x.ap.h = this.x.ap.h > 0 ? (this.x.ap.h -= eq.aj) : 0;
                eq.g(2);
            } else if (eq.ax[8]) {
                this.x.ap.h = this.x.ap.h < this.x.ap.l ? (this.x.ap.h += eq.aj) : this.x.ap.l;
                eq.g(8);
            }
        } else if (eq.ax[2]) {
            if (this.j >= this.g) {
                this.j -= this.g;
            }
            eq.g(2);
        } else if (eq.ax[8]) {
            if (this.j < eh.aS - this.g) {
                this.j += this.g;
            }
            eq.g(8);
        }
        if (eq.ax[4]) {
            --this.j;
            eq.g(4);
        } else if (eq.ax[6]) {
            ++this.j;
            eq.g(6);
        }
        if (n2 != this.j) {
            if (this.j >= 0) {
                this.j = (byte)this.a(this.j, eh.aS - 1, false);
                dw.aC = 0;
                this.E = (aw)c.a("" + (this.j + this.D));
            } else {
                this.j = -1;
            }
            this.x.ap = null;
        }
        super.a_();
    }

    public void b(aw aw2) {
        if (this.j < 0) {
            dw.aC = 0;
            return;
        }
        this.x.aD = null;
        this.x.aE = null;
        this.x.aF = null;
        int n2 = this.j;
        if (aw2 == null) {
            dw.aC = 0;
            return;
        }
        if (aw2.f()) {
            dw.aC = 0;
            return;
        }
        this.x.aK = aw2.s;
        this.x.aM = this.k + n2 % this.g * this.C + dw.aa / 2 - this.x.aK / 2;
        if (this.x.aM < 0) {
            this.x.aM = 0;
        }
        if (this.x.aM + this.x.aK > eq.ae) {
            this.x.aM = eq.ae - this.x.aK;
        }
        this.c(aw2);
        this.x.aJ = aw2.g;
        this.x.aF = aw2.l;
        this.x.aI = aw2.n;
        this.x.aL = aw2.U;
        this.x.aO = aw2.M;
    }

    public void c(aw aw2) {
        int n2 = 2;
        this.x.aD = aw2.k;
        this.x.aO = aw2.M;
        this.x.aG = aw2.m;
        if (aw2.k != null) {
            n2 += aw2.k.length;
        }
        if (aw2.l != null) {
            n2 += aw2.l.length;
        }
        int n3 = this.j;
        this.x.aN = this.l + (n3 / this.g + 1) * this.C;
        if (eq.I) {
            if (this.x.aN + n2 * eq.aj > eq.af) {
                this.x.aN = eq.af - n2 * eq.aj;
            }
        } else if (this.x.aN + n2 * eq.aj > eq.af - en.x) {
            this.x.aN = eq.af - en.x - n2 * eq.aj;
        }
        if (this.B == z && eq.I && this.x.aN + n2 * eq.aj > this.e + this.f) {
            this.x.aN = this.e + this.f - n2 * eq.aj;
        }
        this.x.ap = null;
        if ((n2 + 1) * eq.aj > dw.W) {
            this.x.ap = new dt(this.x.aM, this.x.aN, this.x.aK, dw.W, 0, 0, (n2 + 1) * eq.aj - dw.W);
        }
        if (aw2.G == 1) {
            this.x.aK += en.w / 2;
            this.x.au = this.u;
        } else {
            this.x.au = null;
            this.x.ay = 0;
            this.x.az = 0;
        }
    }

    public void b_() {
        boolean bl2 = false;
        if (this.x.ap != null && eq.c(this.x.ap.e, this.x.ap.f, this.x.ap.a, this.x.ap.c)) {
            this.x.ap.b();
        }
        if (!bl2) {
            if (eq.b(this.k, this.l, this.C * this.g, this.C * this.h)) {
                eq.aa = false;
                byte by2 = (byte)((eq.ap - this.k) / this.C + (eq.aq - this.l) / this.C * this.g);
                if (by2 >= 0 && by2 < eh.aS && by2 != this.j) {
                    this.j = by2;
                    dw.aC = 0;
                    this.E = (aw)c.a("" + (this.j + this.D));
                    this.x.ap = null;
                }
            }
            if (eq.aa && eq.c(this.d + this.f / 2 - 25, this.e + 90 - 60, 50, 70)) {
                this.n.a();
                eq.aa = false;
            }
        }
        super.b_();
    }
}

