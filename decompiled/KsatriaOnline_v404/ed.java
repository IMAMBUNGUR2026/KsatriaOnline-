/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;

public class ed
extends dw {
    t aQ = new t("TabConfig vecConfig");
    int aR;
    int aS;
    int aT;
    int aU;
    en aV;
    en aW;
    en aX;
    en aY;
    en aZ;
    en ba;
    en bb;
    en bc;
    en bd;
    en be;
    en bf;
    en bg;
    en bh;
    en bi;
    public static en bj;
    public static en bk;
    public static en bl;
    public static en bm;
    public static en bn;
    dv bo;
    ds bp;
    String bq = "";

    public ed(String string, t t2, byte by2) {
        this.a = by2;
        this.Z = string;
        this.aQ = t2;
        this.X = this.D + dw.aa + dw.ab * 3;
        this.Y = this.E + eq.af / 5 + dw.aa;
        this.aR = dw.U / 2;
        this.aS = dw.U - dw.ab * 2;
        if (this.aS > 130) {
            this.aS = 130;
        }
        this.aU = eq.ai;
        if (eq.I) {
            this.aU = 28;
        }
        this.ak = new en(fq.al, -1, this);
        this.aV = new en(fq.ab, 0, this);
        this.aW = new en(fq.do, 4, this);
        bk = new en(fq.dB, 7, this);
        this.aY = new en(fq.cu, 10, this);
        this.aZ = new en(fq.dq, 11, this);
        this.ba = new en(fq.dG, 12, this);
        bj = new en(fq.fk, 13, this);
        bl = new en(fq.fA, 14, this);
        this.bb = new en(fq.gd, 15, this);
        this.bc = new en(fq.gq, 16, this);
        this.bd = new en(fq.ev + " " + fq.cm, 19, this);
        bm = new en(fq.hm + "", 37, this);
        if (r.a) {
            this.be = new en(fq.gG, 36, this);
        }
        this.bf = new en(fq.w, 40, this);
        this.bg = new en(fq.e, 45, this);
        this.bh = new en(fq.c, 46, this);
        this.bi = new en(fq.b, 47, this);
        this.bi.a = dg.aA == 0 ? fq.b : fq.a;
        this.b();
    }

    public void b() {
        t t2 = new t("TabConfig mcmdTest");
        if (eq.I) {
            if (cx.s.a >= 0) {
                t2.a(cx.b().M);
            }
            t2.a(this.aY);
            if (cx.g.dm != null) {
                t2.a(bl);
            }
            if (cl.S != null) {
                t2.a(cx.b().D);
            }
            t2.a(this.bc);
            if (r.a) {
                t2.a(this.be);
            }
            if (c.a) {
                t2.a(bn);
            }
            if (cx.g.fn != -1) {
                t2.a(bm);
            }
        } else if (this.a == 7) {
            String string = fq.dc + " " + fq.da;
            if (cx.g.cR != 0) {
                string = fq.db + " " + fq.da;
            }
            cx.b().L.a = string;
            t2.a(cx.b().K);
            t2.a(cx.b().L);
            t2.a(this.aZ);
            if (cx.s.a >= 0) {
                t2.a(cx.b().M);
            }
            t2.a(this.aY);
            if (cx.g.bM >= 10) {
                t2.a(this.bd);
            }
            t2.a(this.aW);
        } else if (this.a == 11) {
            t2.a(cx.b().I);
            ed.bj.a = fq.fk;
            if (dg.t > 0) {
                ed.bj.a = fq.fk + "*";
            }
            t2.a(bj);
            if (cx.g.dm != null) {
                t2.a(bl);
            }
            if (cl.S != null) {
                t2.a(cx.b().D);
            }
            t2.a(cx.b().G);
            t2.a(this.bb);
            t2.a(this.bc);
            if (cx.g.fn != -1) {
                t2.a(bm);
            }
        }
        t2.a(this.bf);
        t2.a(this.bg);
        t2.a(this.bh);
        if (!s.l) {
            t2.a(this.bi);
        }
        this.aQ = t2;
        int n2 = this.aQ.a() * this.aU - dw.V;
        if (n2 < 0) {
            n2 = 0;
        }
        this.aT = 0;
        if (!eq.I) {
            this.gT = this.ak;
            this.gS = this.aV;
        } else {
            this.aT = -1;
        }
        this.bo = new dv(this.X, this.Y, dw.U, dw.V, this.aU, this.aQ.a(), n2, this.aT, this.aQ);
        de.aX.a(0, n2, 0, 0);
        super.b();
    }

    public void c() {
        dw.ac = 0;
        this.aT = 0;
        super.c();
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                en en2;
                if (this.aT <= -1 || (en2 = (en)this.aQ.a(this.aT)) == null) break;
                if (en2.d != null) {
                    en2.d.a();
                    break;
                }
                if (en2.e != null) {
                    en2.e.a((int)en2.f, en2.g);
                    break;
                }
                eq.b.c(en2.f, en2.g);
                break;
            }
            case 4: {
                cx.g.ad();
                e.a().c();
                eq.d.a();
                cx.g = new cl(0, 0, "unname", 0, 0);
                go.c = 0L;
                go.d = false;
                go.b = false;
                dy.aT = false;
                break;
            }
            case 6: {
                er.a();
                break;
            }
            case 7: {
                dg.ax = !dg.ax;
                bl.c();
                ed.bk.a = dg.ax ? fq.dB + fq.dC : fq.dB + fq.dD;
                eq.aa = false;
                dg.m();
                break;
            }
            case 9: {
                gq.a().d((byte)n3);
                break;
            }
            case 10: {
                eq.b(fq.dZ, fq.cu);
                break;
            }
            case 11: {
                cx.b().q();
                break;
            }
            case 13: {
                eq.j.f();
                eq.j.a(eq.b);
                break;
            }
            case 14: {
                if (cx.g.dm == null) break;
                gq.a().b((byte)15, cx.g.dm.b);
                eq.a(fq.aN, new en(fq.ac, -1));
                break;
            }
            case 15: {
                gh.b().a();
                break;
            }
            case 16: {
                this.bp = new ds();
                this.bp.a(fq.gf, new en(fq.aE, 17, this), false, fq.gq);
                eq.x = this.bp;
                break;
            }
            case 17: {
                this.bq = this.bp.a.l();
                if (this.bq == null || this.bq.length() <= 0) break;
                eq.c(fq.ge + " (" + fq.gh + el.bz + " " + fq.cm + ")" + fq.gp + "\n" + this.bq, new en(fq.aE, 18, this));
                break;
            }
            case 18: {
                gq.a().c(this.bq);
                eq.l();
                break;
            }
            case 19: {
                if (s.h()) {
                    t t2 = new t("Menu2 vec2");
                    for (int i2 = 0; i2 < TemMidlet.google_listGems.length; ++i2) {
                        en en3 = new en(TemMidlet.google_listGems[i2], 20, i2, (ey)this);
                        en3.a(ey.hD, 1, 1);
                        t2.a(en3);
                    }
                    eq.t.a(t2, 2, fq.ev, false, null);
                    break;
                }
                if (TemMidlet.currentIAPStore == 1) {
                    t t3 = new t("TabConfig vec");
                    for (int i3 = 0; i3 < TemMidlet.listGems.length; ++i3) {
                        en en4 = new en(TemMidlet.listGems[i3], 20, i3, (ey)this);
                        en4.a(ey.hD, 1, 1);
                        t3.a(en4);
                    }
                    eq.t.a(t3, 2, fq.ev, false, null);
                    break;
                }
                if (TemMidlet.currentIAPStore == 2) {
                    if (b.a) {
                        if (eq.S > 0) {
                            t t4 = new t("Menu2 vec2");
                            for (int i4 = 0; i4 < TemMidlet.google_listGems.length; ++i4) {
                                en en5 = new en(TemMidlet.google_listGems[i4], 20, i4, (ey)this);
                                en5.a(ey.hD, 1, 1);
                                t4.a(en5);
                            }
                            eq.t.a(t4, 2, fq.ev, false, null);
                            return;
                        }
                        if (eq.S <= 0) {
                            eq.a(fq.l);
                            return;
                        }
                    }
                    t t5 = new t("TabConfig vec2");
                    for (int i5 = 0; i5 < TemMidlet.google_listGems.length; ++i5) {
                        en en6 = new en(TemMidlet.google_listGems[i5], 20, i5, (ey)this);
                        en6.a(ey.hD, 1, 1);
                        t5.a(en6);
                    }
                    eq.t.a(t5, 2, fq.ev, false, null);
                    break;
                }
                gq.a().i((byte)-56);
                eq.a(fq.aQ);
                break;
            }
            case 20: {
                if (s.h()) {
                    TemMidlet.makePurchase(TemMidlet.google_productIds[n3]);
                    break;
                }
                if (TemMidlet.currentIAPStore == 1) {
                    if (TemMidlet.isBlockNOKIAStore) {
                        eq.a("Comming soon !");
                        break;
                    }
                    if (TemMidlet.isBlockNOKIAStore) break;
                    eq.a(fq.aQ, new en(fq.ac, -1));
                    TemMidlet.makePurchase(TemMidlet.productIds[0]);
                    break;
                }
                if (TemMidlet.currentIAPStore != 2) break;
                TemMidlet.makePurchase(TemMidlet.google_productIds[n3]);
                break;
            }
            case 36: {
                eq.h();
                break;
            }
            case 37: {
                t t6 = new t("TabConfig vec3");
                t6.a(new en(fq.hf, 38, this));
                t6.a(new en(fq.aC, 39, this));
                eq.a(fq.hn, t6);
                break;
            }
            case 38: {
                gq.a().j((byte)-1);
                this.i();
                break;
            }
            case 39: {
                this.i();
                break;
            }
            case 40: {
                if (!s.l) {
                    if (!cx.ao) {
                        t t7 = new t();
                        en en7 = new en(fq.hf, 41, this);
                        en en8 = new en(fq.hg, 42, this);
                        t7.a(en7);
                        t7.a(en8);
                        eq.a(fq.q, t7);
                        break;
                    }
                    t t8 = new t();
                    en en9 = new en(fq.hf, 43, this);
                    en en10 = new en(fq.hg, 42, this);
                    t8.a(en9);
                    t8.a(en10);
                    eq.a(fq.p, t8);
                    break;
                }
                if (!cx.ao && !cx.ap) {
                    t t9 = new t();
                    en en11 = new en(fq.m, 41, this);
                    en en12 = new en(fq.n, 44, this);
                    t9.a(en11);
                    t9.a(en12);
                    eq.t.a(t9, 2, fq.w, false, null);
                    break;
                }
                t t10 = new t();
                en en13 = new en(fq.hf, 43, this);
                en en14 = new en(fq.hg, 42, this);
                t10.a(en13);
                t10.a(en14);
                eq.a(fq.p, t10);
                break;
            }
            case 41: {
                cx.ao = true;
                this.bf.a = fq.o;
                eq.l();
                break;
            }
            case 42: {
                eq.l();
                break;
            }
            case 43: {
                cx.ao = false;
                cx.ap = false;
                this.bf.a = fq.w;
                eq.l();
                break;
            }
            case 44: {
                cx.ap = true;
                this.bf.a = fq.o;
                eq.l();
                break;
            }
            case 45: {
                gq.a().d((byte)5, (byte)0);
                break;
            }
            case 46: {
                if (bi.cA == 0) {
                    bi.cA = 1;
                    this.bh.a = fq.d;
                    break;
                }
                bi.cA = 0;
                this.bh.a = fq.c;
                break;
            }
            case 47: {
                if (dg.aA == 0) {
                    dg.aA = 1;
                    this.bi.a = fq.a;
                    dg.p = 85;
                    dg.ab[1][0] = 38;
                } else {
                    dg.aA = 0;
                    this.bi.a = fq.b;
                    dg.p = 55;
                    dg.ab[1][0] = 8;
                }
                dg.b();
                ez.c();
            }
        }
    }

    public void i() {
        if (eq.x != null) {
            eq.x = null;
        } else {
            eq.y = null;
        }
    }

    public void b(n n2) {
        n2.a(this.X, this.Y, dw.U, dw.V);
        n2.e();
        n2.b(this.X, this.Y, dw.U, dw.V);
        n2.a(0, -this.bo.i);
        if (dw.ac == 1 && this.aT > -1) {
            this.a(n2);
        }
        for (int i2 = 0; i2 < this.aQ.a(); ++i2) {
            en en2 = (en)this.aQ.a(i2);
            m.s.a(n2, en2.a, this.X + this.aR, this.Y + this.aU / 2 + i2 * this.aU - 6, 2, true);
            if (i2 >= this.aQ.a() - 1) continue;
            n2.a(dw.ax[4]);
            n2.c(this.X + 8, this.Y + (i2 + 1) * this.aU - 1, dw.U - 16, 1, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
    }

    public void a(n n2) {
        n2.a(dw.ax[5]);
        n2.c(this.X + this.aR - this.aS / 2 - 1, this.Y + this.aT * this.aU + this.aU / 2 - 11, this.aS + 2, 22, false);
        if (eq.J) {
            dw.a(n2, this.X + this.aR - this.aS / 2, this.Y + this.aT * this.aU + this.aU / 2 - 10, this.aS, 20, 4);
        } else {
            for (int i2 = 0; i2 <= this.aS / 24; ++i2) {
                int n3 = this.X + this.aR - this.aS / 2 + 24 * i2;
                if (i2 == this.aS / 24) {
                    n3 = this.X + this.aR + this.aS / 2 - 24;
                }
                n2.a(dw.af[8], 0, 0, 24, 20, 0, n3, this.Y + this.aT * this.aU + this.aU / 2 - 10, 0, false);
            }
        }
    }

    public void h() {
        de.aX.a();
        if (dw.ac == 1) {
            if (eq.t.a || eq.x != null || eq.y != null || eq.b != eq.B) {
                return;
            }
            this.bo.c();
            this.aT = this.bo.g;
            if (this.aT >= this.aQ.a()) {
                this.aT = -1;
                this.bo.g = -1;
            }
        }
    }

    public void a_() {
        if (dw.ac == 1 && (eq.ax[4] || eq.ax[6])) {
            dw.ac = 0;
            this.aT = 0;
            eq.g(4);
            eq.g(6);
        }
        super.a_();
    }
}

