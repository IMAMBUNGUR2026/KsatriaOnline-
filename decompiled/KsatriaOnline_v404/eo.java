/*
 * Decompiled with CFR 0.152.
 */
public class eo
extends de {
    public static o a = new o();
    int b;
    int c;
    int d = 230;
    int e;
    int f;
    int g;
    int h;
    int i;
    int j;
    en k;
    en l;
    en m;
    en n;
    en o;
    en p;
    en q;
    en r;
    en s;
    en t;
    dw u = new dw();
    public static byte v = 0;
    public static byte w = 1;
    public static byte x = (byte)100;
    byte y;
    int z = dw.aa;
    int A = 0;
    public String B = "";
    public short C;
    public String D = "";
    public String[] E;
    aw F;

    public void a(de de2) {
        if (eq.b != this) {
            super.a(de2);
        }
        if (!eq.I) {
            this.h = 0;
            this.F = (aw)a.a("" + (this.h + this.A));
        } else {
            this.h = -1;
        }
        this.u.ap = null;
        this.F = null;
    }

    public eo() {
        if (eq.K) {
            this.d = 160;
        }
        this.g = 12;
        this.e = 6;
        this.f = 2;
        this.b = eq.ag - this.d / 2;
        this.c = eq.ah - this.d / 2;
        if (!eq.I) {
            this.c -= en.x / 2;
        }
        this.i = this.b + this.d / 2 - this.e * this.z / 2;
        this.j = this.c + this.d / 3 * 2;
        this.k = new en(fq.ac, -1);
        this.l = new en(fq.aa, 0);
        this.m = new en(fq.ci, 0);
        this.n = new en(fq.bk, 1);
        this.o = new en(fq.cj, 2);
        this.p = new en(fq.bp, 3);
        this.r = new en(fq.fo, 4);
        this.q = new en(fq.ce, 1);
        this.t = new en(fq.ab, 5, this);
        if (eq.I) {
            this.q.a(this.b + this.d / 2, this.c + this.d + en.x / 2, null, this.q.a);
            this.k.a(this.b + this.d - 12, this.c + 10, dg.N, "");
        }
        this.s = new en(fq.at, 0, this);
        this.gU = this.t;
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
        }
        super.b(n2, n3);
    }

    public void a(int n2, int n3) {
        aw aw2 = (aw)a.a("" + (this.h + this.A));
        switch (n2) {
            case 5: {
                gq.a().p((byte)1);
                break;
            }
            case 0: {
                break;
            }
            case 1: {
                break;
            }
        }
    }

    public void c(int n2, int n3) {
        switch (n2) {
            case 1: {
                break;
            }
            case 0: {
                eq.j();
                break;
            }
            case 2: {
                break;
            }
            case 3: {
                break;
            }
            case 4: {
                break;
            }
        }
        super.c(n2, n3);
    }

    public void a(byte by2) {
        this.y = by2;
        if (by2 != w) {
            this.y = v;
            if (!eq.I) {
                this.gT = this.k;
                this.gS = this.l;
            } else {
                this.gT = this.k;
            }
        }
    }

    private void b() {
        t t2 = new t("Info_Other_Player menu");
        t2.a(this.m);
        t2.a(this.n);
        if (cl.S == null || cl.S.b.a() < 5) {
            t2.a(this.o);
        }
        t2.a(this.p);
        if (this.y == v && gd.N != 1) {
            t2.a(this.r);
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
        int n5 = this.c;
        int n6 = this.b;
        this.a(n2, n6, n5, this.d, this.d, this.aY);
        m.x.a(n2, fq.ai + this.C + " + " + this.D, n6 += 3, n5 += eq.ai + 2, 0, false);
        n5 += this.g;
        if (this.E != null) {
            for (n4 = 0; n4 < this.E.length; ++n4) {
                m.x.a(n2, this.E[n4], n6, n5 + this.g * n4, 0, false);
            }
        }
        cx.g.c(n2, n6 + this.d / 2 + 65, n5 + 60);
        for (n4 = 0; n4 < eh.aS; n4 = (int)((byte)(n4 + 1))) {
            n3 = this.i + n4 % this.e * this.z;
            int n7 = this.j + n4 / this.e * this.z;
            aw aw2 = (aw)a.a("" + (n4 + this.A));
            if (aw2 != null && aw2.V > -1) {
                aw2.a(n2, n3 + dw.aa / 2, n7 + dw.aa / 2, dw.aa, 0, 0);
            }
            n2.a(dw.ax[4]);
            n2.b(n3, n7, this.z, this.z, false);
        }
        n2.a(dw.ax[3]);
        if (this.h >= 0) {
            n4 = this.i + this.h % this.e * this.z;
            n3 = this.j + this.h / this.e * this.z;
            n2.b(n4, n3, this.z, this.z, false);
            n2.a(dw.ax[2]);
            n2.b(n4 + 1, n3 + 1, this.z - 2, this.z - 2, false);
        }
        if (!eq.t.a && eq.x == null && dw.aC > dw.ao) {
            this.u.b(n2, false);
        }
        super.b(n2);
    }

    public void h() {
        this.aV.h();
        if (this.u.ap != null) {
            this.u.ap.d();
        }
        if (this.F != null) {
            this.a(this.F);
        }
        if (this.u != null) {
            this.u.h();
        }
    }

    public void a(aw aw2) {
        if (dw.aC < dw.ao + 2 && ++dw.aC == dw.ao) {
            this.b(aw2);
        }
        if (this.u.aD == null && aw2 != null && aw2.u != 5) {
            if (aw2.k == null) {
                if (aw2.o % 100 == 3) {
                    if (this.u.a == 0) {
                        gq.a().a((byte)0, (byte)aw2.V);
                    }
                    ++aw2.o;
                } else {
                    ++aw2.o;
                }
            } else {
                this.u.aO = aw2.M;
                this.u.aD = aw2.k;
                this.u.aG = aw2.m;
                this.c(aw2);
            }
        }
    }

    public void a_() {
        int n2 = this.h;
        if (this.u.ap != null) {
            if (eq.ax[2]) {
                this.u.ap.h = this.u.ap.h > 0 ? (this.u.ap.h -= eq.aj) : 0;
                eq.g(2);
            } else if (eq.ax[8]) {
                this.u.ap.h = this.u.ap.h < this.u.ap.l ? (this.u.ap.h += eq.aj) : this.u.ap.l;
                eq.g(8);
            }
        } else if (eq.ax[2]) {
            if (this.h >= this.e) {
                this.h -= this.e;
            }
            eq.g(2);
        } else if (eq.ax[8]) {
            if (this.h < eh.aS - this.e) {
                this.h += this.e;
            }
            eq.g(8);
        }
        if (eq.ax[4]) {
            --this.h;
            eq.g(4);
        } else if (eq.ax[6]) {
            ++this.h;
            eq.g(6);
        }
        if (n2 != this.h) {
            if (this.h >= 0) {
                this.h = (byte)this.a(this.h, eh.aS - 1, false);
                dw.aC = 0;
                this.F = (aw)a.a("" + (this.h + this.A));
            } else {
                this.h = -1;
            }
            this.u.ap = null;
        }
        super.a_();
    }

    public void b(aw aw2) {
        if (this.h < 0) {
            dw.aC = 0;
            return;
        }
        this.u.aD = null;
        this.u.aE = null;
        this.u.aF = null;
        int n2 = this.h;
        if (aw2 == null) {
            dw.aC = 0;
            return;
        }
        if (aw2.f()) {
            dw.aC = 0;
            return;
        }
        this.u.aK = aw2.s;
        this.u.aM = this.i + n2 % this.e * this.z + dw.aa / 2 - this.u.aK / 2;
        if (this.u.aM < 0) {
            this.u.aM = 0;
        }
        if (this.u.aM + this.u.aK > eq.ae) {
            this.u.aM = eq.ae - this.u.aK;
        }
        this.c(aw2);
        this.u.aJ = aw2.g;
        this.u.aF = aw2.l;
        this.u.aI = aw2.n;
        this.u.aL = aw2.U;
        this.u.aO = aw2.M;
    }

    public void c(aw aw2) {
        int n2 = 2;
        this.u.aD = aw2.k;
        this.u.aO = aw2.M;
        this.u.aG = aw2.m;
        if (aw2.k != null) {
            n2 += aw2.k.length;
        }
        if (aw2.l != null) {
            n2 += aw2.l.length;
        }
        int n3 = this.h;
        this.u.aN = this.j + (n3 / this.e + 1) * this.z;
        if (eq.I) {
            if (this.u.aN + n2 * eq.aj > eq.af) {
                this.u.aN = eq.af - n2 * eq.aj;
            }
        } else if (this.u.aN + n2 * eq.aj > eq.af - en.x) {
            this.u.aN = eq.af - en.x - n2 * eq.aj;
        }
        if (this.y == w && eq.I && this.u.aN + n2 * eq.aj > this.c + this.d) {
            this.u.aN = this.c + this.d - n2 * eq.aj;
        }
        this.u.ap = null;
        if ((n2 + 1) * eq.aj > dw.W) {
            this.u.ap = new dt(this.u.aM, this.u.aN, this.u.aK, dw.W, 0, 0, (n2 + 1) * eq.aj - dw.W);
        }
        if (aw2.G == 1) {
            this.u.aK += en.w / 2;
            this.u.au = this.s;
        } else {
            this.u.au = null;
            this.u.ay = 0;
            this.u.az = 0;
        }
    }

    public void b_() {
        boolean bl2 = false;
        if (this.u.ap != null && eq.c(this.u.ap.e, this.u.ap.f, this.u.ap.a, this.u.ap.c)) {
            this.u.ap.b();
        }
        if (!bl2 && eq.b(this.i, this.j, this.z * this.e, this.z * this.f)) {
            eq.aa = false;
            byte by2 = (byte)((eq.ap - this.i) / this.z + (eq.aq - this.j) / this.z * this.e);
            if (by2 >= 0 && by2 < eh.aS && by2 != this.h) {
                this.h = by2;
                dw.aC = 0;
                this.F = (aw)a.a("" + (this.h + this.A));
                this.u.ap = null;
            }
        }
        super.b_();
    }
}

