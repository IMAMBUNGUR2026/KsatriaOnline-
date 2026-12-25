/*
 * Decompiled with CFR 0.152.
 */
public class da
extends de {
    public static da a;
    public t b = new t("List_server vecListServer");
    public static t c;
    public static t d;
    public static boolean e;
    public static final byte f = 0;
    public static final byte g = 1;
    public static final byte h = 2;
    public static final byte i = 3;
    public static final byte j = 4;
    public static final byte k = 5;
    public static final byte l = 6;
    int m;
    int n;
    int o;
    int p = 50;
    int q = 0;
    int r;
    int s;
    int t = 0;
    int u = 0;
    int v;
    int w;
    en x;
    en y;
    en z;
    en A;
    en B;
    en C;
    en D;
    en E;
    en F;
    en G;
    en H;
    en I;
    en J;
    en K;
    en L;
    dt M;
    public String N;
    public byte O;
    public byte P;
    int[][] Q = new int[][]{{6, 20}, {22, 18}, {38, 20}, {14, 8}, {30, 8}};
    public byte[] R = new byte[]{0, 1, 2, 1};
    public byte S = 0;
    boolean T = false;
    int U = 0;

    public static da b() {
        if (a == null) {
            a = new da();
            return a;
        }
        return a;
    }

    public da() {
        this.A = new en(fq.ac, -1);
        this.x = new en(fq.ci, 1, this);
        this.y = new en(fq.aa, 3, this);
        this.z = new en(fq.ch, 4, this);
        this.C = new en(fq.dU, 5, this);
        this.B = new en(fq.dV, 6, this);
        this.D = new en(fq.W, 0, this);
        this.E = new en(fq.W, 2, this);
        this.F = new en(fq.fK, 7, this);
        this.G = new en(fq.fQ, 8, this);
        this.H = new en(fq.ch, 10, this);
        this.I = new en(fq.fE, 11, this);
        this.J = new en(fq.fY, 12, this);
        this.K = new en(fq.gc, 13, this);
        this.L = new en(fq.fo, 14, this);
    }

    public void f() {
        this.A.a = fq.ac;
        this.x.a = fq.ci;
        this.y.a = fq.aa;
        this.z.a = fq.ch;
        this.C.a = fq.dU;
        this.B.a = fq.dV;
        this.D.a = fq.W;
        this.E.a = fq.W;
        this.F.a = fq.fK;
        this.G.a = fq.fQ;
        this.H.a = fq.ch;
        this.I.a = fq.fE;
        this.J.a = fq.fY;
        this.K.a = fq.gc;
        this.L.a = fq.fo;
    }

    public void a() {
        s.c("goi ham show kia");
        this.a(eq.b);
    }

    public void a(byte by2) {
        this.P = by2;
        this.p = 50;
        if (this.P == 2) {
            this.p = 70;
        }
        this.v = eq.ae / 4 * 3;
        this.w = eq.af / 5 * 4;
        if (this.v < 160) {
            this.v = 160;
        } else if (this.v > 280) {
            this.v = 280;
        }
        if (this.w < 210) {
            this.w = 210;
        } else if (this.w > 280) {
            this.w = 280;
        }
        this.t = eq.ag - this.v / 2;
        this.u = eq.ah - this.w / 2;
        this.m = 0;
        this.q = (this.w - eq.ai) / this.p + 3;
        if (this.b.a() > 0) {
            this.j();
            de.aX.a(0, this.b.a() * this.p - this.w + eq.ai + 10, 0, 0);
            this.M = new dt(this.t, this.u, this.v, this.w, this.p, 0, de.aX.g);
            this.r = 0;
            this.s = this.q;
            if (this.s > this.b.a()) {
                this.s = this.b.a();
            }
            this.k();
        }
        if (eq.I) {
            this.A.a(this.t + this.v - 12, this.u + 10, dg.N, "");
        }
        this.gT = this.A;
    }

    private void m() {
        if (this.m >= 0 && this.m < this.b.a()) {
            bi bi2 = (bi)this.b.a(this.m);
            if (bi2 == null) {
                return;
            }
            t t2 = new t("List_server menu4");
            if (cx.g.dm.o == 127) {
                t2.a(new en(fq.hD[1], 9, 126, (ey)this));
            }
            if (cx.g.dm.o >= 126) {
                t2.a(new en(fq.hD[2], 9, 125, (ey)this));
            }
            if (cx.g.dm.o >= 125) {
                t2.a(new en(fq.hD[3], 9, 124, (ey)this));
                t2.a(new en(fq.hD[4], 9, 123, (ey)this));
                t2.a(new en(fq.hD[5], 9, 122, (ey)this));
            }
            eq.t.a(t2, 2, bi2.cX, false, null);
        }
    }

    private void n() {
        if (this.m >= 0 && this.m < this.b.a()) {
            bb bb2 = (bb)this.b.a(this.m);
            if (bb2.k == -1) {
                return;
            }
            t t2 = new t("List_server menu2");
            t2.a(this.H);
            t2.a(this.I);
            eq.t.a(t2, 2, fq.fA, false, null);
        }
    }

    private void o() {
        if (this.m >= 0 && this.m < this.b.a()) {
            bi bi2 = (bi)this.b.a(this.m);
            if (bi2.cX.compareTo(cx.g.cX) == 0) {
                return;
            }
            t t2 = new t("List_server menu3");
            if (this.P == 4) {
                if (cx.g.dm.o >= 125) {
                    t2.a(this.F);
                    if (cx.g.dm.o >= 126) {
                        t2.a(this.G);
                    }
                }
                t2.a(this.J);
            }
            if (bi2 != null && bi2.cS == 1 && bi2.bS != -1 && bi2.cX.compareTo(cx.g.cX) != 0) {
                t2.a(this.z);
                t2.a(this.x);
            }
            eq.t.a(t2, 2, fq.dG, false, null);
        }
    }

    public void g() {
        bi bi2;
        t t2 = new t("List_server menu");
        if (this.P == 0) {
            t2.a(this.x);
            t2.a(this.E);
            t2.a(this.K);
        }
        if (this.P != 6 && this.m >= 0 && this.m < this.b.a() && (bi2 = (bi)this.b.a(this.m)) != null && bi2.cS == 1 && bi2.bS != -1 && bi2.cX.compareTo(cx.g.cX) != 0) {
            t2.a(this.z);
        }
        if (this.P == 6 && (bi2 = (bi)this.b.a(this.m)) != null && bi2.bS != -1 && bi2.cX.compareTo(cx.g.cX) != 0) {
            t2.a(this.z);
            t2.a(this.L);
        }
        if (this.O != 99) {
            if (this.O != 0) {
                this.C.a = fq.dU + ez.f(this.O);
                t2.a(this.C);
            }
            if (this.O >= 0) {
                this.B.a = fq.dV + (this.O + 2);
                t2.a(this.B);
            }
        }
        eq.t.a(t2, 2, fq.dn, false, null);
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (this.aV == eq.B) {
                    this.aV.a(this.aV.aV);
                    break;
                }
                this.aV.a();
            }
        }
        super.b(n2, n3);
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                bi bi2 = (bi)c.a(this.m);
                gq.a().a((byte)3, bi2.cX);
                c.b(this.m);
                if (this.m > 0) {
                    --this.m;
                }
                if (c.a() == 0) {
                    this.gS = null;
                    this.gU = null;
                }
                eq.l();
                break;
            }
            case 2: {
                eq.c(fq.bu, this.D);
                break;
            }
            case 1: {
                bi bi3 = (bi)this.b.a(this.m);
                if (bi3 == null || bi3.bS == -1) break;
                eq.i.a(bi3.cX, "", "", (byte)0, true);
                eq.j();
                break;
            }
            case 3: {
                if (this.P == 1 || this.P == 0 || this.P == 6) {
                    this.g();
                    break;
                }
                if (this.P == 5 || this.P == 4) {
                    this.o();
                    break;
                }
                if (this.P != 3) break;
                this.n();
                break;
            }
            case 4: {
                if (this.m < 0 || this.m >= this.b.a()) {
                    return;
                }
                bi bi4 = (bi)this.b.a(this.m);
                if (bi4 == null || bi4.bS == -1) break;
                if (this.P == 6) {
                    gq.a().a(bi4.cX, cy.A);
                    break;
                }
                gq.a().a(bi4.cX, cy.y);
                break;
            }
            case 5: {
                gq.a().f((byte)(ez.f(this.O) - 1));
                eq.a(fq.aQ, new en(fq.aC, -1));
                break;
            }
            case 6: {
                gq.a().f((byte)ez.f(this.O + 1));
                eq.a(fq.aQ, new en(fq.aC, -1));
                break;
            }
            case 7: {
                this.m();
                break;
            }
            case 8: {
                bi bi5 = (bi)this.b.a(this.m);
                if (bi5 == null) break;
                gq.a().f((byte)18, bi5.cX);
                break;
            }
            case 9: {
                bi bi6 = (bi)this.b.a(this.m);
                if (bi6 != null) {
                    gq.a().a((byte)4, (byte)n3, bi6.cX);
                }
                eq.a(fq.aQ);
                break;
            }
            case 10: {
                bb bb2 = (bb)this.b.a(this.m);
                if (bb2 == null || bb2.k == -1) break;
                gq.a().b((byte)15, bb2.b);
                eq.a(fq.aN, new en(fq.ac, -1));
                break;
            }
            case 11: {
                bb bb3 = (bb)this.b.a(this.m);
                if (bb3 == null || bb3.k == -1) break;
                gq.a().b((byte)13, bb3.b);
                eq.a(fq.aN, new en(fq.ac, -1));
                break;
            }
            case 12: {
                bi bi7 = (bi)this.b.a(this.m);
                if (bi7 == null) break;
                gq.a().e((byte)14, bi7.cX);
                eq.a(fq.aN, new en(fq.ac, -1));
                break;
            }
            case 13: {
                gq.a().a((byte)4, "");
                eq.a(fq.aQ, new en(fq.aC, -1));
                break;
            }
            case 14: {
                if (this.m < 0 || this.m >= this.b.a()) {
                    return;
                }
                bi bi8 = (bi)this.b.a(this.m);
                if (bi8 == null || bi8.bS == -1) break;
                gq.a().h((byte)0, bi8.cX);
            }
        }
    }

    public void b(n n2) {
        if (this.aV != null) {
            this.aV.b(n2);
        }
        if (eq.b != this) {
            return;
        }
        eq.a(n2);
        this.a(n2, this.t, this.u, this.v, this.w, this.N);
        n2.a(this.t, this.u + eq.ai);
        n2.a(3, 0, this.v, this.w - eq.ai);
        n.a(n2);
        n2.e();
        n2.b(this.t, this.u + eq.ai);
        n2.b(3, 0, this.v, this.w - eq.ai);
        int n3 = 5;
        if (this.b == null) {
            return;
        }
        if (this.b.a() > 0) {
            if (this.P == 3) {
                this.b(n2, n3);
            } else {
                this.a(n2, n3);
            }
        } else if (this.P == 0) {
            m.x.a(n2, fq.bx, this.v / 2, n3, 2, true);
        } else {
            m.x.a(n2, fq.dW, this.v / 2, n3, 2, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
        if (!eq.t.a && eq.x == null && eq.b == this && !do.c && eq.y == null) {
            super.b(n2);
        }
    }

    private void b(n n2, int n3) {
        n2.a(-6517641);
        n2.c(3, -de.aX.c + n3 + this.m * this.p + 1, this.v - 6, this.p - 1, true);
        n2.a(0, -de.aX.c);
        n3 += this.r * this.p;
        for (int i2 = this.r; i2 < this.s; ++i2) {
            int n4;
            bb bb2 = (bb)this.b.a(i2);
            if (bb2.k == -1) {
                m.s.a(n2, bb2.c, 20, n3 + 5, 0, true);
                n3 += this.p;
                continue;
            }
            fi fi2 = ca.i(bb2.a);
            if (fi2.a != null) {
                if (p.b(fi2.a.a) / 18 == 3) {
                    if (eq.at % 6 == 0) {
                        n4 = this.R.length;
                        if (n4 == 0) {
                            n4 = 1;
                        }
                        this.S = (byte)((this.S + 1) % n4);
                    }
                    n2.a(fi2.a, 0, this.R[this.S] * 18, 18, 18, 0, 9, n3 + 11, 3, true);
                } else {
                    n2.a(fi2.a, 9, n3 + 11, 3, true);
                }
            }
            if (cx.g.dm != null && cx.g.dm.c.compareTo(bb2.c) == 0) {
                ey.a(n2, bb2.c + " - " + bb2.d, 20, n3 + 5, 0);
            } else {
                m.s.a(n2, bb2.c + " - " + bb2.d, 20, n3 + 5, 0, true);
            }
            n4 = 10;
            m.x.a(n2, bb2.e, n4, 20 + n3, 0, true);
            if (bb2.k < 4) {
                m.s.a(n2, fq.ez + " " + fq.hC[bb2.k], n4, 35 + n3, 0, true);
            } else {
                m.x.a(n2, fq.ez + " " + (bb2.k + 1), n4, 35 + n3, 0, true);
            }
            n3 += this.p;
            if (i2 >= this.b.a() - 1) continue;
            n2.a(ey.hK[4]);
            n2.c(4, n3, this.v - 8, 1, true);
        }
    }

    public void a(n n2, int n3) {
        n2.a(-6517641);
        n2.c(3, -de.aX.c + n3 + this.m * this.p + 1, this.v - 6, this.p - 1, true);
        n2.a(0, -de.aX.c);
        n3 += this.r * this.p;
        for (int i2 = this.r; i2 < this.s; ++i2) {
            if (i2 < 0 || i2 >= this.b.a()) continue;
            bi bi2 = (bi)this.b.a(i2);
            if (bi2.bS == -1) {
                bi2.a(n2, 50, 5 + n3, true);
                n3 += this.p;
                if (i2 >= this.b.a() - 1) continue;
                n2.a(ey.hK[4]);
                n2.c(4, n3, this.v - 8, 1, true);
                continue;
            }
            bi2.c(n2, 20, 40 + n3, 0);
            this.a(n2, bi2.cS, 40, 10 + n3);
            if (bi2.cX.compareTo(cx.g.cX) == 0) {
                String string = bi2.a(" - ");
                int n4 = 0;
                if (bi2.dm != null) {
                    n4 = 16;
                    bi2.b(n2, 50 + n4 - 7, 5 + n3 + 6, -1);
                }
                ey.a(n2, string, 50 + n4, 5 + n3, 0, 0);
            } else {
                bi2.a(n2, 50, 5 + n3, true);
            }
            int n5 = 40;
            if (i2 == this.m) {
                n2.a(35, de.aX.c, this.v - 40, this.w - eq.ai);
                n5 -= this.n;
            }
            if (this.P == 6) {
                if (bi2.bS < 4) {
                    m.s.a(n2, fq.ez + " " + fq.hC[bi2.bS], n5, 35 + n3, 0, true);
                } else {
                    m.x.a(n2, fq.ez + " " + (bi2.bS + 1), n5, 35 + n3, 0, true);
                }
                m.x.a(n2, bi2.cZ, n5, 20 + n3, 0, true);
            } else {
                if (this.P == 4 || this.P == 5) {
                    m.x.a(n2, fq.ai + bi2.bM, n5, 20 + n3, 0, true);
                    m.x.a(n2, bb.a(bi2.dm.o), n5, 35 + n3, 0, true);
                } else {
                    m.x.a(n2, bi2.cZ, n5, 20 + n3, 0, true);
                }
                if (this.P == 1) {
                    if (bi2.bS < 4) {
                        m.s.a(n2, fq.ez + " " + fq.hC[bi2.bS], n5, 35 + n3, 0, true);
                    } else {
                        m.x.a(n2, fq.ez + " " + (bi2.bS + 1), n5, 35 + n3, 0, true);
                    }
                }
            }
            n2.c();
            if (i2 == this.m) {
                n2.a(5, de.aX.c, this.v - 10, this.w - eq.ai);
            }
            n3 += this.p;
            if (i2 < this.b.a() - 1) {
                n2.a(ey.hK[4]);
                n2.c(4, n3, this.v - 8, 1, true);
            }
            n2.c();
        }
    }

    public void a(n n2, int n3, int n4, int n5, int n6) {
        n2.a(0);
        n2.c(n5, n6 + 1, 62, 7, true);
        n2.c(n5 + 1, n6, 60, 1, true);
        n2.c(n5 + 1, n6 + 8, 60, 1, true);
        if (n4 > 0) {
            int n7 = n4 * 60 / n3;
            if (n7 <= 0) {
                n7 = 1;
            } else if (n7 > 60) {
                n7 = 60;
            }
            n2.a(-14436849);
            n2.c(n5 + 1, n6, n7, 1, true);
        }
        m.x.a(n2, n4 + "/" + n3, n5 + 31, n6 + 4, 2, true);
    }

    private void a(n n2, byte by2, int n3, int n4) {
        int n5 = 0;
        if (by2 == 0) {
            n5 = 2;
        }
        dg.M.b(n5, n3, n4, 0, 3, n2);
    }

    public void h() {
        this.aV.h();
        if (this.o > 0) {
            this.n += 2;
            if (this.n > this.o) {
                this.n = 0;
            }
        }
        if (this.b.a() > 0) {
            if (eq.I && this.M != null) {
                this.M.d();
            } else {
                de.aX.a();
            }
            if (de.aX.c != de.aX.e) {
                this.i();
            }
        } else if (this.gU != null || this.gS != null) {
            this.gU = null;
            this.gS = null;
        }
    }

    public void a_() {
        if (this.b.a() > 0) {
            int n2 = this.m--;
            if (eq.ax[2]) {
                eq.g(2);
            } else if (eq.ax[8]) {
                ++this.m;
                eq.g(8);
            }
            this.m = this.a(this.m, this.b.a() - 1, false);
            if (n2 != this.m) {
                this.j();
                de.aX.c(0, this.m * this.p - this.w / 2 + 40 + eq.ai);
            }
        }
        super.a_();
    }

    public void b_() {
        if (this.b.a() > 0) {
            if (eq.b(this.t, this.u + eq.ai, this.v, this.w - eq.ai)) {
                int n2 = (de.aX.c + eq.aq - this.u - eq.ai) / this.p;
                if (n2 >= 0 && n2 < this.b.a()) {
                    eq.aa = false;
                    if (n2 == this.m) {
                        this.y.a();
                    } else {
                        this.m = n2;
                        this.j();
                    }
                } else {
                    this.m = 0;
                }
                eq.aa = false;
            }
            if (eq.I && this.M != null) {
                this.M.b();
                de.aX.c = this.M.i;
            }
        }
        super.b_();
    }

    public void i() {
        this.r = de.aX.c / this.p - 1;
        if (this.r < 0) {
            this.r = 0;
        }
        this.s = this.r + this.q;
        if (this.s > this.b.a()) {
            this.s = this.b.a();
            this.r = this.s - this.q;
            if (this.r < 0) {
                this.r = 0;
            }
        }
    }

    public void j() {
        if (this.b == null || this.m == -1 || this.m > this.b.a() - 1) {
            return;
        }
        this.n = 0;
        String string = "";
        int n2 = 40;
        if (this.P == 3) {
            bb bb2 = (bb)this.b.a(this.m);
            if (bb2.k != -1) {
                string = bb2.e;
            }
            n2 = 20;
        } else {
            bi bi2 = (bi)this.b.a(this.m);
            string = bi2.cZ;
        }
        if (this.P == 2) {
            n2 = 50;
        }
        this.o = m.w.a(string) - (this.v - n2) + 5;
        if (this.o > 0) {
            this.o += 25;
        }
    }

    public void k() {
        if (this.b.a() > 0 && !eq.I) {
            this.gS = this.y;
            if (this.P == 0) {
                this.gU = this.x;
            }
        }
    }

    public void l() {
        de.aX.a(0, this.b.a() * this.p - this.w + eq.ai + 10, 0, 0);
        this.M = new dt(this.t, this.u, this.v, this.w, this.p, 0, de.aX.g);
    }

    static {
        c = new t("List_server vecMyFriend");
        d = new t("List_server vecMyFriend");
        e = false;
    }
}

