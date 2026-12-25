/*
 * Decompiled with CFR 0.152.
 */
public class ct
extends de {
    int a;
    int b;
    int c;
    int d;
    int e;
    int f;
    int g;
    int h;
    int i;
    public static final byte j = 0;
    public static final byte k = 1;
    public static final byte l = 2;
    public static final byte m = 3;
    public static final byte n = 4;
    public static final byte o = 5;
    public String p = "";
    public static int[] q;
    public int r = -1;
    public int[] s = new int[2];
    public static bg[][] t;
    public byte u = (byte)-1;
    boolean v = false;
    dw w;
    int x = 0;
    fv y = new fv();
    public en z;
    public en A;
    public en B;
    public en C;
    ds D;
    ds E;
    dt F;
    public dz[] G = new dz[2];
    public String[] H = new String[2];
    boolean I = false;
    boolean J = false;
    int K = 0;

    public void a() {
        s.c("goi ham show kia");
        this.a(eq.b);
    }

    public void a(de de2) {
        this.aV = de2;
        super.a(de2.aV);
        this.w.ap = null;
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case 6: {
                eq.c(fq.cX, new en(fq.bp, 1, this));
                break;
            }
            case 7: {
                this.f();
                break;
            }
            case 8: {
                gq.a().a((byte)6, "", (byte)0, (short)0, 0);
                break;
            }
            case 9: {
                this.c();
            }
        }
        eq.o();
        super.b(n2, n3);
    }

    public void c(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (this.u == -1) {
                    this.u = 1;
                    this.gS = null;
                    this.gU = null;
                } else if (this.u == 0) {
                    this.u = (byte)2;
                    this.gS = null;
                    this.gU = null;
                }
                gq.a().a((byte)4, "", (byte)0, (short)0, 0);
                dw.aC = 0;
                break;
            }
            case 1: {
                this.D.a(fq.cT, new en(fq.cU, 0, this), true, fq.bp);
                eq.x = this.D;
                break;
            }
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                int n4 = 0;
                try {
                    n4 = Integer.parseInt(this.D.a.l());
                }
                catch (Exception exception) {
                    n4 = 0;
                }
                if (n4 < 0) break;
                if ((long)n4 <= cx.g.bR) {
                    this.s[0] = n4;
                    gq.a().a((byte)7, "", (byte)0, (short)0, n4);
                    eq.l();
                    break;
                }
                eq.a(fq.cW);
                break;
            }
            case 1: {
                gq.a().a((byte)5, "", (byte)0, (short)0, 0);
                eq.l();
                break;
            }
            case 2: {
                String string = this.E.a.l();
                if (string == null || string.length() == 0) {
                    return;
                }
                gq.a().a((byte)9, string, (byte)0, (short)0, 0);
                this.H[0] = string;
                this.E.a.b("");
                break;
            }
            case 3: {
                this.E.a(fq.fi + this.p, new en(fq.aE, 2, this), false, fq.bp);
                eq.x = this.E;
            }
        }
    }

    public void a(String string) {
        int n2;
        cx.g.ae();
        this.z = new en(fq.bp, 6);
        this.A = new en(fq.bq, 0);
        this.B = new en(fq.cS, 1);
        this.C = new en(fq.aE, 3, this);
        if (!eq.I) {
            this.gU = new en(fq.ab, 7);
        }
        this.gS = new en(fq.aa, 9);
        this.gT = new en(fq.aC, 8);
        this.a = dw.aa * 8;
        q = new int[9];
        for (n2 = 0; n2 < q.length; ++n2) {
            ct.q[n2] = -1;
        }
        t = new bg[2][];
        for (n2 = 0; n2 < t.length; ++n2) {
            ct.t[n2] = new bg[9];
        }
        this.s[0] = 0;
        this.s[1] = 0;
        this.D = new ds();
        this.E = new ds();
        this.G[0] = null;
        this.G[1] = null;
        this.a((bg)null);
        ct.a(null, (byte)0, (byte)0);
        this.p = string;
        this.b = 0;
        this.c = 0;
        this.d = aw.ai.a();
        this.e = dw.aa * 9 + eq.ai / 2 + 2;
        this.f = eq.ag - this.a / 2;
        this.g = eq.ah - eq.ai / 2 - this.e / 2 + 2;
        if (this.g < 0) {
            this.e = dw.aa * 8 + 6;
            n2 = en.x;
            if (eq.I) {
                n2 = 20;
            }
            this.g = eq.ah - this.e / 2 - n2 / 2;
            this.I = true;
        }
        this.h = (this.a - 6) / 32;
        this.i = (this.e - 6) / 32;
        this.y.a(0, ((this.d - 1) / 3 - 6 + 1) * dw.aa, 0, 0);
        this.F = new dt(this.f + dw.aa * 4 - dw.aa / 2, this.g + eq.ai + dw.aa - dw.aa / 2, dw.aa * 4, dw.aa * 6, 0, 0, this.y.g);
        if (this.d < 18) {
            this.d = 18;
        }
        this.u = (byte)-1;
        this.w = new dw();
        dw.aC = 0;
        this.b();
        if (eq.I) {
            fd fd2 = new fd(dg.B[1], 25, 25);
            if (this.I) {
                this.C.a(this.f + 15, this.g + eq.ai / 2 + 1, fd2, "");
            } else {
                this.C.a(this.f + this.a - 25, this.g + 20, fd2, "");
            }
        }
    }

    public void b() {
        if (eq.I) {
            if (this.I) {
                if (this.gS != null && this.gU != null && this.gT != null) {
                    this.gU.a(eq.ag, this.g + this.e + 10, dg.P, this.gU.a);
                    this.gS.a(eq.ag - 66, this.g + this.e + 10, dg.P, this.gS.a);
                    this.gT.a(eq.ag + 66, this.g + this.e + 10, dg.P, this.gT.a);
                } else {
                    if (this.gS != null) {
                        this.gS.a(eq.ag - this.a / 4, this.g + this.e + 10, dg.P, this.gS.a);
                    }
                    if (this.gU != null) {
                        this.gU.a(eq.ag, this.g + this.e + 10, dg.P, this.gU.a);
                    }
                    if (this.gT != null) {
                        this.gT.a(eq.ag + this.a / 4, this.g + this.e + 10, dg.P, this.gT.a);
                    }
                }
            } else if (this.gS != null && this.gU != null && this.gT != null) {
                this.gU.a(eq.ag, this.g + this.e, null, this.gU.a);
                this.gS.a(eq.ag - 80, this.g + this.e, null, this.gS.a);
                this.gT.a(eq.ag + 80, this.g + this.e, null, this.gT.a);
            } else {
                if (this.gS != null) {
                    this.gS.a(eq.ag - 50, this.g + this.e, null, this.gS.a);
                }
                if (this.gU != null) {
                    this.gU.a(eq.ag, this.g + this.e, null, this.gU.a);
                }
                if (this.gT != null) {
                    this.gT.a(eq.ag + 50, this.g + this.e, null, this.gT.a);
                }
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
        int n4 = this.g;
        int n5 = this.f + dw.aa;
        ey.c(n2, this.f, this.g, this.a, this.e, 0);
        if (!this.I) {
            if (eq.J) {
                dw.a(n2, eq.ag - 32, n4 + 8, 64, 14, 2);
            } else {
                for (n3 = 0; n3 < 2; ++n3) {
                    n2.a(dw.af[2], 0, 0, 32, 14, 0, eq.ag - 32 + n3 * 32, n4 + 8, 0, true);
                }
            }
            m.s.a(n2, fq.bp, eq.ag, n4 + 9, 2, true);
            n4 = this.g + eq.ai;
        }
        if (eq.I && this.u != 2) {
            this.C.a(n2, this.C.r, this.C.s);
        }
        this.a(n2, n5, n4);
        eq.a(n2);
        for (n3 = 0; n3 < this.G.length; ++n3) {
            if (this.G[n3] == null) continue;
            this.G[n3].b(n2);
        }
        super.b(n2);
    }

    public void a(n n2, int n3, int n4) {
        int n5;
        n2.a(-4478311);
        ey.a(n2, n3 + dw.aa * 3, n4 + dw.aa, dw.aa * 3, dw.aa * 6, (byte)2);
        ey.a(n2, n3, n4 + dw.aa, dw.aa * 3, dw.aa * 6, (byte)1);
        n2.b(n3, n4 + dw.aa, dw.aa * 6, dw.aa * 6, true);
        n2.a(-4478311);
        int n6 = 0;
        if (eq.K) {
            n6 = 2;
        }
        m.p.a(n2, cx.g.cX, n3 + (this.I ? 5 : 0), n4 + dw.aa / 4, 0, true);
        if (this.r == 0) {
            m.u.a(n2, "- Ok -", n3 + dw.aa * 3, n4 + dw.aa / 4, 2, true);
        }
        m.p.a(n2, this.p, n3, n4 + dw.aa / 4 + dw.aa * 7 - n6, 0, true);
        if (this.r == 1) {
            m.u.a(n2, "- Ok -", n3 + dw.aa * 3, n4 + dw.aa / 4 + dw.aa * 7 - n6, 2, true);
        }
        if (this.s[0] > 0) {
            m.w.a(n2, this.s[0] + " $", n3 + dw.aa * 6, n4 + dw.aa / 4, 1, true);
        }
        if (this.s[1] > 0) {
            m.w.a(n2, this.s[1] + " $", n3 + dw.aa * 6, n4 + dw.aa / 4 + dw.aa * 7 - n6, 1, true);
        }
        n2.a(n3, n4 + dw.aa, dw.aa * 6, dw.aa * 6);
        n2.a(0, -this.y.c);
        if (this.u == -1 || this.u == 0) {
            for (n5 = 0; n5 < aw.ai.a(); ++n5) {
                bg bg2 = (bg)aw.ai.a(n5);
                if (bg2.u == 7) {
                    bg bg3 = aw.c(bg2.V);
                    if (bg3 != null) {
                        bg3.a(n2, n3 + dw.aa * 3 + dw.aa / 2 + n5 % 3 * dw.aa, n4 + dw.aa + dw.aa / 2 + n5 / 3 * dw.aa, dw.aa, 0, 0);
                    } else {
                        aw.d(bg2.V);
                    }
                } else {
                    bg2.a(n2, n3 + dw.aa * 3 + dw.aa / 2 + n5 % 3 * dw.aa, n4 + dw.aa + dw.aa / 2 + n5 / 3 * dw.aa, dw.aa, 0, 0);
                }
                if (bg2.z != 0) continue;
                n2.a(ey.hh, 0, 0, dw.aa - 1, dw.aa - 1, 0, n3 + dw.aa * 3 + dw.aa / 2 + n5 % 3 * dw.aa, n4 + dw.aa + dw.aa / 2 + n5 / 3 * dw.aa, 3, true);
            }
            n2.a(-2737107);
            for (n5 = 0; n5 < q.length; ++n5) {
                if (q[n5] < 0) continue;
                n2.b(n3 + dw.aa * 3 + q[n5] % 3 * dw.aa + 3, n4 + dw.aa + q[n5] / 3 * dw.aa + 3, dw.aa - 6, dw.aa - 6, true);
            }
        }
        n2.a(-4478311);
        n2.b(n3 + dw.aa * 4, n4 + dw.aa, (int)dw.aa, dw.aa * (this.d / 3), true);
        for (n5 = 0; n5 < this.d / 3 + 1; ++n5) {
            n2.a(n3 + dw.aa * 3, n4 + dw.aa + dw.aa * n5, n3 + dw.aa * 3 + dw.aa * 3, n4 + dw.aa + dw.aa * n5, true);
        }
        n2.a(-1);
        if (!this.v && this.u < 1 && this.b >= 0) {
            n2.b(n3 + dw.aa * (3 + this.b % 3) + 1, n4 + dw.aa * (this.b / 3 + 1) + 1, dw.aa - 2, dw.aa - 2, true);
        }
        eq.a(n2);
        for (n5 = 0; n5 < t[0].length; ++n5) {
            bg bg4;
            int n7 = n3 + dw.aa / 2 + n5 % 3 * dw.aa;
            int n8 = n4 + dw.aa + dw.aa / 2 + n5 / 3 * dw.aa;
            if (t[0][n5] != null) {
                if (ct.t[0][n5].u == 7) {
                    bg4 = aw.c(ct.t[0][n5].V);
                    if (bg4 != null) {
                        if (ct.t[0][n5].h == null) {
                            ct.t[0][n5].g = bg4.g;
                            t[0][n5].a(bg4.h);
                            ct.t[0][n5].h = bg4.h;
                        }
                    } else {
                        aw.d(ct.t[0][n5].V);
                    }
                    t[0][n5].a(n2, n7, n8, dw.aa, 0, 0);
                } else {
                    t[0][n5].a(n2, n7, n8, dw.aa, 0, 0);
                }
            }
            if (this.u > 0) {
                n2.a(-2737107);
                n2.b(n7 - dw.aa / 2 + 1, n8 - dw.aa / 2 + 1, dw.aa - 2, dw.aa - 2, true);
            }
            n7 = n3 + dw.aa / 2 + n5 % 3 * dw.aa;
            n8 = n4 + dw.aa * 4 + dw.aa / 2 + n5 / 3 * dw.aa;
            if (t[1][n5] != null) {
                if (ct.t[1][n5].u == 7) {
                    bg4 = aw.c(ct.t[1][n5].V);
                    if (bg4 != null) {
                        if (ct.t[1][n5].h == null) {
                            ct.t[1][n5].g = bg4.g;
                            ct.t[1][n5].h = bg4.h;
                            t[1][n5].a(bg4.h);
                        }
                    } else {
                        aw.d(ct.t[1][n5].V);
                    }
                    t[1][n5].a(n2, n7, n8, dw.aa, 0, 0);
                } else {
                    t[1][n5].a(n2, n7, n8, dw.aa, 0, 0);
                }
            }
            if (this.u != 0 && this.u != 2) continue;
            n2.a(-2737107);
            n2.b(n7 - dw.aa / 2 + 1, n8 - dw.aa / 2 + 1, dw.aa - 2, dw.aa - 2, true);
        }
        n2.a(-4478311);
        for (n5 = 0; n5 < 3; ++n5) {
            n2.b(n3, n4 + dw.aa + dw.aa * 2 * n5, dw.aa * (3 + (n5 == 3 ? 3 : 0)), (int)dw.aa, true);
        }
        n2.b(n3 + dw.aa, n4 + dw.aa, (int)dw.aa, dw.aa * 6, true);
        n2.a(0);
        n2.c(n3 + dw.aa * 3, n4 + dw.aa + 1, 1, dw.aa * 6 - 1, true);
        n2.c(n3 + 1, n4 + dw.aa * 4, dw.aa * 3, 1, true);
        n2.a(-1);
        if (this.v && this.c >= 0) {
            n2.b(n3 + dw.aa * (this.c % 3) + 1, n4 + dw.aa * (this.c / 3 + 4) + 1, dw.aa - 2, dw.aa - 2, true);
        }
        n2.c();
        if (!eq.t.a && eq.x == null && dw.aC > dw.ao) {
            n2.a(0, -this.y.c);
            this.w.b(n2, false);
        }
        eq.a(n2);
    }

    public void c() {
        t t2 = new t("Buy_sell_scr menu");
        t2.a(this.B);
        t2.a(this.A);
        if (!eq.I) {
            t2.a(this.C);
        }
        eq.t.a(t2, 2, fq.ab, false, null);
    }

    public void a(bg bg2) {
        if (bg2 == null) {
            for (int i2 = 0; i2 < t[0].length; ++i2) {
                ct.t[0][i2] = null;
            }
        } else {
            int n2;
            for (n2 = 0; n2 < t[0].length; ++n2) {
                if (t[0][n2] == null || ct.t[0][n2].u != bg2.u || ct.t[0][n2].V != bg2.V) continue;
                gq.a().a((byte)3, "", (byte)bg2.u, (short)bg2.V, 0);
                ct.t[0][n2] = null;
                ct.q[n2] = -1;
                return;
            }
            for (n2 = 0; n2 < t[0].length; ++n2) {
                if (t[0][n2] != null) continue;
                ct.t[0][n2] = bg2;
                gq.a().a((byte)2, "", (byte)bg2.u, (short)bg2.V, 0);
                ct.q[n2] = this.b;
                return;
            }
        }
    }

    public void h() {
        int n2;
        this.aV.h();
        if (this.w.ap != null) {
            this.w.ap.d();
        }
        if (eq.I) {
            this.F.d();
        } else {
            this.y.a();
        }
        for (n2 = 0; n2 < this.G.length; ++n2) {
            if (this.G[n2] == null || !this.G[n2].a()) continue;
            this.G[n2] = null;
        }
        for (n2 = 0; n2 < this.H.length; ++n2) {
            if (this.H[n2] == null) continue;
            this.a((byte)n2, this.H[n2]);
            this.H[n2] = null;
        }
    }

    public void a_() {
        int n2;
        if (this.u >= 1) {
            this.v = true;
        }
        if (this.v) {
            n2 = this.c;
            if (this.w.ap != null) {
                if (eq.ax[2]) {
                    this.w.ap.h = this.w.ap.h > 0 ? (this.w.ap.h -= eq.aj) : 0;
                    eq.g(2);
                } else if (eq.ax[8]) {
                    this.w.ap.h = this.w.ap.h < this.w.ap.l ? (this.w.ap.h += eq.aj) : this.w.ap.l;
                    eq.g(8);
                }
            } else if (eq.ax[2]) {
                this.c -= 3;
                eq.g(2);
            } else if (eq.ax[8]) {
                this.c += 3;
                eq.g(8);
            }
            if (eq.ax[4]) {
                --this.c;
                eq.g(4);
            } else if (eq.ax[6]) {
                if (this.c % 3 == 2 && this.u < 1) {
                    this.v = false;
                    dw.aC = 0;
                } else {
                    ++this.c;
                }
                eq.g(6);
            }
            this.c = this.a(this.c, 8, false);
            if (this.c != n2) {
                dw.aC = 0;
                this.w.ap = null;
            }
        } else {
            n2 = this.b;
            if (this.w.ap != null) {
                if (eq.ax[2]) {
                    this.w.ap.h = this.w.ap.h > 0 ? (this.w.ap.h -= eq.aj) : 0;
                    eq.g(2);
                } else if (eq.ax[8]) {
                    this.w.ap.h = this.w.ap.h < this.w.ap.l ? (this.w.ap.h += eq.aj) : this.w.ap.l;
                    eq.g(8);
                }
            } else if (eq.ax[2]) {
                this.b -= 3;
                eq.g(2);
            } else if (eq.ax[8]) {
                this.b += 3;
                eq.g(8);
            }
            if (eq.ax[4]) {
                if (this.b % 3 == 0) {
                    this.v = true;
                    dw.aC = 0;
                } else {
                    --this.b;
                }
                eq.g(4);
            } else if (eq.ax[6]) {
                ++this.b;
                eq.g(6);
            }
            if (!eq.I) {
                this.b = this.a(this.b, aw.ai.a() - 1, false);
            }
            if (this.b < -1) {
                this.b = -1;
            } else if (this.b > aw.ai.a() - 1) {
                this.b = aw.ai.a();
            }
            if (this.b != n2 && this.b >= 0) {
                this.y.c(0, (this.b / 3 - 3) * dw.aa);
                dw.aC = 0;
            }
        }
        int n3 = this.b;
        if (this.v) {
            n3 = this.c;
        }
        bg bg2 = !this.v ? (bg)aw.ai.a(n3) : t[1][n3];
        this.b(bg2);
        super.a_();
    }

    public void b_() {
        int n2 = this.f + dw.aa;
        int n3 = this.g + dw.aa;
        if (!this.I) {
            n3 += eq.ai;
        }
        boolean bl2 = false;
        if (this.w.ap != null && eq.c(this.w.ap.e, this.w.ap.f, this.w.ap.a, this.w.ap.c)) {
            this.w.ap.b();
            bl2 = true;
        }
        if (!bl2) {
            if (eq.ab) {
                dw.aC = 0;
            }
            if (eq.I) {
                this.F.b();
                this.y.c = this.F.i;
            }
            if (this.u < 1 && eq.b(n2 + 3 * dw.aa, n3, 3 * dw.aa, 6 * dw.aa)) {
                int n4 = (eq.ap - (n2 + 3 * dw.aa)) / dw.aa + (this.y.c + eq.aq - n3) / dw.aa * 3;
                int n5 = 0;
                n5 = aw.ai.a();
                if (this.v) {
                    this.b = -1;
                }
                this.v = false;
                if (n4 >= 0 && n4 < n5) {
                    eq.aa = false;
                    if (n4 == this.b) {
                        this.f();
                    } else {
                        this.b = n4;
                        dw.aC = 0;
                        this.w.ap = null;
                    }
                } else {
                    this.b = -1;
                    dw.aC = 0;
                    this.w.ap = null;
                }
                eq.aa = false;
            } else if (eq.b(n2, n3 + 3 * dw.aa, 3 * dw.aa, 3 * dw.aa)) {
                int n6 = (eq.ap - n2) / dw.aa + (eq.aq - (n3 + 3 * dw.aa)) / dw.aa * 3;
                int n7 = 0;
                n7 = 9;
                if (!this.v) {
                    dw.aC = 0;
                }
                this.v = true;
                if (n6 >= 0 && n6 < n7) {
                    eq.aa = false;
                    if (n6 != this.c) {
                        this.c = n6;
                        dw.aC = 0;
                    }
                } else {
                    this.c = -1;
                    dw.aC = 0;
                }
                eq.aa = false;
            }
        }
        if (eq.I && this.u != 2) {
            this.C.c();
        }
        super.b_();
    }

    public static void a(bg bg2, byte by2, byte by3) {
        block5: {
            block6: {
                block4: {
                    if (bg2 != null) break block4;
                    for (int i2 = 0; i2 < t.length; ++i2) {
                        ct.t[1][i2] = null;
                    }
                    break block5;
                }
                if (by2 != 3) break block6;
                for (int i3 = 0; i3 < t[by3].length; ++i3) {
                    if (t[by3][i3] == null || ct.t[by3][i3].u != bg2.u || ct.t[by3][i3].V != bg2.V) continue;
                    ct.t[by3][i3] = null;
                    if (by3 == 0) {
                        ct.q[i3] = -1;
                    }
                    return;
                }
                break block5;
            }
            if (by2 != 2) break block5;
            for (int i4 = 0; i4 < t[by3].length; ++i4) {
                if (t[by3][i4] != null) continue;
                ct.t[by3][i4] = bg2;
                return;
            }
        }
    }

    public void b(bg bg2) {
        if (dw.aC < dw.ao + 2 && ++dw.aC == dw.ao) {
            this.c(bg2);
        }
        if (this.w.aD == null && bg2 != null && bg2.u != 5) {
            if (bg2.k == null) {
                if (bg2.o % 100 == 3) {
                    if (this.w.a == 0) {
                        gq.a().a((byte)0, (byte)bg2.V);
                    }
                    ++bg2.o;
                } else {
                    ++bg2.o;
                }
            } else {
                this.w.aD = bg2.k;
                this.w.aG = bg2.m;
                this.d(bg2);
            }
        }
    }

    public void c(bg bg2) {
        this.w.aD = null;
        this.w.aE = null;
        this.w.aF = null;
        if (bg2 == null) {
            dw.aC = 0;
            return;
        }
        if (bg2.f()) {
            dw.aC = 0;
            return;
        }
        this.w.aK = bg2.s;
        if (this.v) {
            this.w.aM = this.f + dw.aa * 4 + 3;
            if (this.w.aM + this.w.aK > eq.ae - 3) {
                this.w.aM = eq.ae - 3 - this.w.aK;
            }
        } else {
            this.w.aM = this.f + dw.aa * 4 - this.w.aK - 3;
            if (this.w.aM < 3) {
                this.w.aM = 3;
            }
        }
        this.d(bg2);
        this.w.aJ = bg2.g;
        this.w.aF = bg2.l;
        this.w.aI = bg2.n;
        this.w.aL = bg2.U;
    }

    public void d(bg bg2) {
        int n2 = 1;
        this.w.aD = bg2.k;
        this.w.aG = bg2.m;
        if (bg2.k != null) {
            n2 += this.w.aD.length;
        }
        if (bg2.l != null) {
            n2 += bg2.l.length;
        }
        int n3 = this.b;
        int n4 = 0;
        if (this.v) {
            n3 = this.c + 9;
            n4 = this.y.c;
        }
        this.w.aN = (n3 / 3 + 1) * dw.aa - n2 * eq.aj + this.g + eq.ai + n4;
        if (this.w.aN - this.y.c < 3) {
            this.w.aN = 3 + this.y.c;
        }
        this.w.ap = null;
        if ((n2 + 1) * eq.aj > dw.W) {
            this.w.ap = new dt(this.w.aM, this.w.aN, this.w.aK, dw.W, 0, 0, (n2 + 1) * eq.aj - dw.W);
        }
    }

    public void f() {
        bg bg2 = (bg)aw.ai.a(this.b);
        if (bg2.z == 0) {
            eq.a(fq.dy);
            return;
        }
        this.a(bg2);
    }

    public int a(int n2) {
        int n3 = 0;
        if (n2 > 5000000) {
            n3 = (n2 - 5000000) * 30 / 100 + 1250000;
        } else if (n2 > 5000000) {
            n3 = (n2 - 5000000) * 30 / 100 + 1250000;
        }
        return n3;
    }

    public void a(byte by2, String string) {
        if (string == null || string.length() == 0) {
            return;
        }
        if (this.G[by2] == null) {
            this.G[by2] = new dz();
        }
        this.G[by2].a(string, true);
        int n2 = this.g;
        if (!this.I) {
            n2 = this.g + eq.ai;
        }
        int n3 = this.f + dw.aa;
        if (by2 == 0) {
            this.G[by2].g = 1;
            this.G[by2].d(n3 + dw.aa, n2 + dw.aa + this.G[by2].d);
        } else {
            this.G[by2].d(n3 + dw.aa, n2 + dw.aa * 7);
        }
    }
}

