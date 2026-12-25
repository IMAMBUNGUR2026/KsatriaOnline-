/*
 * Decompiled with CFR 0.152.
 */
public class cd
extends bi {
    private dz b;
    byte[] a = new byte[]{-1, 1};

    public cd(int n2, byte by2, String string, int n3, int n4) {
        super(n2, by2, string, n3, n4);
        this.bq = 6;
        this.bm = 40;
        this.bl = 30;
        this.bD = 0;
        this.bE = 0;
        this.bF = 0;
        this.bG = 0;
        this.bx = 1;
        this.by = 2;
        this.dE = new gc();
        this.dF = new fx();
        this.bO = 0;
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (n3 < 0 || n3 > bk.i.a()) break;
                bk bk2 = (bk)bk.i.a(n3);
                bk2.a();
                break;
            }
            case 1: {
                if (n3 < 0 || n3 > bk.j.a()) break;
                bk bk3 = (bk)bk.j.a(n3);
                bk3.a();
                break;
            }
            case 2: {
                if (n3 < 0 || n3 > bk.k.a()) break;
                bk bk4 = (bk)bk.k.a(n3);
                bk4.b();
                break;
            }
            case 3: {
                if (n3 < 0 || n3 > bk.l.a()) break;
                bk bk5 = (bk)bk.l.a(n3);
                bk5.b();
                break;
            }
            case 4: {
                gq.a().b((byte)this.cP);
                break;
            }
            case 5: {
                this.c();
            }
        }
        super.a(n2, n3);
    }

    public void d(n n2, int n3) {
        if (cx.t.n()) {
            return;
        }
        byte by2 = cx.g.cR;
        boolean bl2 = true;
        if (cx.t.i(eq.u.m) && this.cR == by2) {
            bl2 = false;
        }
        String string = this.cX;
        m m2 = m.x;
        m2 = dw.b(n3);
        boolean bl3 = true;
        int n4 = 0;
        if (this.cU == 1) {
            if (this.cR > 0) {
                bl3 = false;
            }
            n4 = 5;
        }
        int n5 = 18;
        if (dg.ax) {
            n5 = 12;
        }
        if (this.dG == 7) {
            n5 += 8;
        }
        if (this.cL && dg.ax) {
            n5 += 6;
        }
        if (this.aZ != -1) {
            bl3 = false;
        }
        if (bl3 && !this.eu) {
            m2.a(n2, string, this.bg, this.bh - this.by - this.br + this.bt - (this.bY ? 5 : 0) - this.bm - n5 - this.fk - this.bI, 2, false);
        }
        if (this.cQ == 0 && this.cU == 1 && bl3 && !this.dk) {
            m2.a(n2, fq.gs, this.bg, this.bh - this.by - this.br + this.bt - (this.bY ? 5 : 0) - this.bm - (n5 += 10) - this.fk - this.bI, 2, false);
        }
        if (this.cQ == 2 && this.dI == null) {
            ey.hB.b(this.cJ, this.bg - 6, this.bh - this.by - this.br + this.bt - this.bm - n5 - 18 - 4 + eq.at / 2 % 4, 0, n2);
        }
        int n6 = 0;
        if (cl.S != null && this.dv || this.bW || this.dG == 7) {
            int n7 = 44;
            if (this.cQ == 2 || this.dG == 7) {
                n7 = this.bm + 5;
            }
            n2.a(-8714722);
            n2.c(this.bg - 20, this.bh - this.by - this.br + this.bt - n7 - n5 - this.fk - this.bI, 40, 3, false);
            n2.a(-579511);
            n2.c(this.bg - 20, this.bh - this.by - this.br + this.bt - n7 - n5 - this.fk - this.bI, 40 * this.bD / this.bE, 3, false);
            n6 += 5;
        }
        if (this.dm != null && this.cU != 1 && !this.eu) {
            this.b(n2, this.bg - 1, this.bh - this.by - this.br + this.bt - this.bm - n5 - 8 - n6 - this.fk - this.bI, 2);
            n6 += 16;
        }
        if (this.cR >= 0 && this.cQ == 0 && bl2 && !this.v()) {
            ey.hz.b(this.cR * 3 + eq.at / 3 % 3, this.bg, this.bh - this.br + this.bt - this.by - (n6 += 59) + 18 - n5 + n4 - this.fk - this.bI, 0, 33, n2);
        }
    }

    public void b(n n2) {
        int n3 = 0;
        if (s.l) {
            if (this.cQ == 0) {
                if (cx.ao) {
                    this.b(n2, n3);
                    this.b(n2, this.bg, this.bh);
                    return;
                }
                if (cx.ap) {
                    this.d(n2, n3);
                    this.b(n2, this.bg, this.bh);
                    return;
                }
            }
        } else if (this.cQ == 0 && cx.ao) {
            this.b(n2, n3);
            this.b(n2, this.bg, this.bh);
            return;
        }
        if (this.cQ == 2) {
            if (this.dq == -1) {
                this.c(n2, n3);
            } else {
                this.a(n2, n3);
            }
        } else {
            this.c(n2, n3);
        }
        this.j(n2);
        this.b(n2, this.bg, this.bh);
    }

    public void b(n n2, int n3, int n4) {
        if (this.b != null && !this.b.i.equals("")) {
            this.b.b(n2);
        }
    }

    public void a_(n n2, int n3, int n4) {
        if (cx.t.n()) {
            return;
        }
        super.a_(n2, n3, n4);
    }

    public void h() {
        this.Q();
        this.ax();
        this.R();
        if (this.b != null) {
            this.b.d(this.bg, this.bh - this.bm - 30);
        }
        if (this.cV != -1) {
            if (ez.f(this.bg - this.bv) <= this.bq + this.aq() && ez.f(this.bh - this.bw) <= this.bq + this.aq()) {
                ++this.bU;
                this.dl = null;
                this.dF.a(this, this.dp, this.cV, (byte)-1);
                if (this.bU > 5) {
                    this.dF.b();
                    this.bU = 0;
                    this.cV = -1;
                }
            }
        } else {
            this.bU = 0;
        }
        if (!bi.a(this) && !this.d(this.bn, this.bo, this.bl, this.bm)) {
            this.bg = this.bn;
            this.bh = this.bo;
            this.bj = 0;
            this.bk = 0;
            if (this.db != 4) {
                this.db = 0;
            }
            return;
        }
        this.X();
        int n2 = eq.u.a(this.bg + this.bj, this.bh + this.bk);
        this.d(1, n2);
        this.T();
        this.av();
        super.h();
        if (this.dQ && this.df < 70) {
            int n3;
            int n4;
            ++this.df;
            if (ez.g(3) == 1) {
                if (ez.g(2) == 1) {
                    gd.K = 103;
                }
                n2 = ez.d(1, 3);
                for (n4 = 0; n4 < n2; ++n4) {
                    n3 = ez.h(25);
                    int n5 = ez.h(30);
                    cx.a(36, this.bg + n3, this.bh + n5 - this.bm / 2);
                    if (ez.g(3) != 1) continue;
                    cx.a(9, this.bg + n3, this.bh + n5 - this.bm / 2);
                }
            }
            if (this.df >= 70) {
                for (n2 = 0; n2 < 6; ++n2) {
                    n4 = ez.h(25);
                    n3 = ez.h(30);
                    cx.a(36, this.bg + n4, this.bh + n3 - this.bm / 2);
                    if (ez.g(3) != 1) continue;
                    cx.a(9, this.bg + n4, this.bh + n3 - this.bm / 2);
                }
                cx.a(81, this.bg, this.bh - 20, 200, (short)0, (byte)0);
                this.dg = true;
                this.dQ = false;
            }
        }
    }

    public void h(int n2, int n3) {
        if (ez.f(this.bg - n2) > 2) {
            this.bk = 0;
            this.db = 1;
            if (ez.f(this.bg - n2) > this.bq + this.aq()) {
                if (this.bg > n2) {
                    this.bj = -(this.bq + this.aq());
                    this.dc = 2;
                } else {
                    this.bj = this.bq + this.aq();
                    this.dc = 3;
                }
            } else {
                this.bj = n2 - this.bg;
            }
        } else if (ez.f(this.bh - n3) > 2) {
            this.bj = 0;
            this.db = 1;
            if (ez.f(this.bh - n3) > this.bq + this.aq()) {
                if (this.bh > n3) {
                    this.bk = -(this.bq + this.aq());
                    this.dc = 1;
                } else {
                    this.bk = this.bq + this.aq();
                    this.dc = 0;
                }
            } else {
                this.bk = n3 - this.bh;
            }
        } else {
            this.bj = 0;
            this.bk = 0;
        }
    }

    public int al() {
        return this.es;
    }

    public void ac() {
        if (this.ak()) {
            en en2;
            if (this.cL) {
                return;
            }
            bi.a(cx.g, this);
            if (this.cK == 0) {
                gq.a().b((byte)this.al());
                return;
            }
            t t2 = new t("Other_Player menu");
            if (this.cY.length() > 0) {
                en2 = new en(this.cY, 4, this);
                t2.a(en2);
            }
            if (this.b()) {
                en2 = new en(fq.aD, 5, this);
                t2.a(en2);
            }
            eq.t.a(t2, 2, fq.ar, false, null);
        } else if (this.cQ == 0 && this.cU == 0) {
            t t3 = new t("Other_Player menu2");
            t3.a(cx.b().z);
            t3.a(cx.b().x);
            t3.a(cx.b().y);
            if (cl.S == null || cl.S.b.a() < 5) {
                t3.a(cx.b().A);
            }
            t3.a(cx.b().E);
            if (gd.N != 1 && gd.N != 2) {
                t3.a(cx.b().P);
            }
            if (cx.g.dm != null && cx.g.dm.a()) {
                t3.a(cx.b().S);
            }
            t t4 = this.ag();
            t4.b(this, 0);
            eq.t.a(t3, 2, fq.ar, true, t4);
        }
    }

    public boolean b() {
        bk bk2;
        int n2;
        for (n2 = 0; n2 < bk.i.a(); ++n2) {
            bk2 = (bk)bk.i.a(n2);
            if (bk2.p != this.cP) continue;
            return true;
        }
        for (n2 = 0; n2 < bk.j.a(); ++n2) {
            bk2 = (bk)bk.j.a(n2);
            if (bk2.o != this.cP) continue;
            return true;
        }
        for (n2 = 0; n2 < bk.k.a(); ++n2) {
            bk2 = (bk)bk.k.a(n2);
            if (bk2.o != this.cP) continue;
            return true;
        }
        for (n2 = 0; n2 < bk.l.a(); ++n2) {
            bk2 = (bk)bk.l.a(n2);
            if (bk2.o != this.cP) continue;
            return true;
        }
        return false;
    }

    public void c() {
        en en2;
        bk bk2;
        int n2;
        t t2 = new t("Other_Player menu3");
        for (n2 = 0; n2 < bk.i.a(); ++n2) {
            bk2 = (bk)bk.i.a(n2);
            if (bk2.p != this.cP) continue;
            en2 = new en(bk2.u, 0, n2, (ey)this);
            en2.a(ey.hB, 1, 1);
            t2.a(en2);
        }
        for (n2 = 0; n2 < bk.j.a(); ++n2) {
            bk2 = (bk)bk.j.a(n2);
            if (bk2.o != this.cP) continue;
            en2 = new en(bk2.u, 1, n2, (ey)this);
            en2.a(ey.hB, 1, 3);
            t2.a(en2);
        }
        for (n2 = 0; n2 < bk.k.a(); ++n2) {
            bk2 = (bk)bk.k.a(n2);
            if (bk2.o != this.cP) continue;
            en2 = new en(bk2.u, 2, n2, (ey)this);
            en2.a(ey.hB, 1, 2);
            t2.a(en2);
        }
        for (n2 = 0; n2 < bk.l.a(); ++n2) {
            bk2 = (bk)bk.l.a(n2);
            if (bk2.o != this.cP) continue;
            en2 = new en(bk2.u, 3, n2, (ey)this);
            en2.a(ey.hB, 1, 2);
            t2.a(en2);
        }
        if (t2.a() == 0) {
            eq.o();
            eq.n();
            eq.t.k();
        } else {
            eq.t.k();
            eq.o();
            eq.n();
            eq.t.a(t2, 2, fq.aD, false, null);
        }
    }

    public void g(int n2, int n3) {
        y y2 = new y((byte)n2, n3);
        this.dX.a(y2);
    }

    public void au() {
        this.b = null;
    }

    public void b(String string) {
        if (this.b == null) {
            this.b = new dz();
        }
        this.b.a(string, this.dj);
        this.b.d(this.bg, this.bh - this.bm - 30);
    }

    public boolean aw() {
        return this.b != null;
    }

    public boolean am() {
        return this.ex == 1;
    }

    public boolean aE() {
        return this.ey == 1;
    }
}

