/*
 * Decompiled with CFR 0.152.
 */
public class eh
extends dw {
    int aQ;
    int aR;
    public static int aS = 12;
    int aT;
    int aU;
    public static int aV = 0;
    byte aW;
    int aX;
    int aY;
    public static bf[] aZ;
    public static bf[] ba;
    int[] bb;
    t bc = new t("TabMySeftNew vecItemMenu");
    public static String[] bd;
    boolean be = false;
    int bf;
    int bg;
    int bh;
    int bi;
    int bj;
    boolean bk = false;
    t bl = new t("vec List cmd");
    private byte bw;
    en bm;
    en bn;
    en bo;
    en bp;
    en bq;
    en br;
    en bs;
    en bt;
    dt bu;
    int bv = dw.aa;

    public eh(String string) {
        this.a = 1;
        if (eq.K) {
            aV = 10;
        }
        this.X = this.D + dw.aa + dw.ab * 3;
        this.Y = this.E + eq.af / 5 + dw.aa;
        this.aT = dw.V / 12;
        this.aU = dw.U / 5;
        this.aQ = dw.U / dw.aa;
        if (this.aQ > 6) {
            this.aQ = 6;
        }
        this.aX = this.X + dw.U / 2 - this.aQ * dw.aa / 2 + (eq.K ? 0 : this.aQ / 2);
        this.aY = this.Y + this.aT * 10 - dw.aa;
        this.aR = aS / this.aQ;
        this.Z = string;
        if (string == null || string.length() == 0) {
            this.Z = "Name Tab";
        }
        this.bo = new en(fq.ac, -2, this);
        this.ak = new en(fq.al, -1, this);
        if (eq.I) {
            this.ak.a = fq.ac;
        }
        this.bm = new en(fq.aJ, 0, this);
        this.bn = new en(fq.aK, 1, this);
        this.bp = new en(fq.ch, 2, this);
        this.bq = new en(fq.gK, 3, this);
        this.br = new en(fq.s, 4, this);
        this.bs = new en(fq.r, 5, this);
        this.bt = new en(fq.hV, 6, this);
        if (!eq.I) {
            this.gS = this.br;
        }
        this.bw = 0;
    }

    public void b() {
        this.aW = eq.I ? (byte)-1 : (byte)0;
        this.be = false;
        this.ap = null;
        if (!eq.I) {
            this.gT = this.ak;
            this.gU = this.bm;
        }
        dw.aC = 0;
        super.b();
    }

    public void c() {
        dw.ac = 0;
        this.aW = eq.I ? (byte)-1 : (byte)0;
        super.c();
    }

    public void a(int n2, int n3) {
        if (this.aW == -1 && n2 != -1) {
            return;
        }
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                s.a("Command pointer tab myself index = " + n2);
                int n4 = fl.U[this.aW + this.bw];
                aw aw2 = (aw)aw.ah.a("" + (this.aW + this.bw));
                if (aw2 == null) {
                    if (n4 == -2) {
                        return;
                    }
                    if (n4 == -1) {
                        n4 = cx.g.bK == 2 ? 11 : (cx.g.bK == 3 ? 10 : 8 + cx.g.bK);
                    }
                } else {
                    n4 = aw2.ab;
                }
                if (n4 == 14) {
                    if (aw2 != null) {
                        eq.a((ci)aw2, (byte)1);
                    }
                    return;
                }
                this.d(n4);
                if (this.bc != null && this.bc.a() > 0) {
                    dl.g = 10;
                    this.bf = this.bc.a();
                    if (this.bf > this.aQ) {
                        this.bf = this.aQ;
                    }
                    int n5 = this.aX + this.aW % this.aQ * this.bv - this.bf * this.bv / 2 + dw.aa / 2;
                    int n6 = this.aY + this.aW / this.aQ * this.bv + dw.aa + dw.ab;
                    if (n5 < this.X + dw.ab * 2) {
                        n5 = this.X + dw.ab * 2;
                    } else if (n5 + this.bf * this.bv + dw.ab > this.X + dw.U - dw.ab) {
                        n5 = this.X + dw.U - dw.ab - (this.bf * this.bv + dw.ab);
                    }
                    if (n6 + dw.aa + dw.ab * 2 > eq.af - eq.ai / 2) {
                        n6 = eq.af - eq.ai / 2 - dw.aa - dw.ab * 2;
                    }
                    this.bh = n5;
                    this.bi = n6;
                    de.aX.b((this.bc.a() - this.bf) * this.bv, 0, 0, 0);
                    this.bu = new dt(this.bh, this.bi, this.bf * this.bv, this.bv, 0, 0, (this.bc.a() - this.bf) * this.bv);
                    this.be = true;
                    aZ = null;
                    ba = null;
                    if (!eq.I) {
                        this.gU = this.bn;
                        this.gT = !eq.I ? this.bo : null;
                    }
                    dw.aC = 0;
                    break;
                }
                if (!eq.I) {
                    this.gT = this.ak;
                    this.gU = this.bm;
                }
                this.be = false;
                eq.a(fq.aV);
                break;
            }
            case 1: {
                aw aw3 = (aw)this.bc.a(this.bg);
                if (aw3.f()) {
                    return;
                }
                gq.a().b((byte)aw3.V, this.aW);
                dw.aC = 0;
                dl.g = 10;
                if (!eq.I) {
                    this.gT = this.ak;
                    this.gU = this.bm;
                }
                this.be = false;
                this.bc.b();
                this.bg = 0;
                break;
            }
            case -2: {
                dw.aC = 0;
                dl.g = 10;
                if (!eq.I) {
                    this.gT = this.ak;
                    this.gU = this.bm;
                }
                this.be = false;
                this.bc.b();
                this.bg = 0;
                break;
            }
            case 2: {
                aw aw4 = (aw)aw.ah.a("" + this.aW);
                if (aw4 == null || aw4.u != 9) break;
                eq.a((ci)aw4, (byte)1);
                break;
            }
            case 3: {
                aw aw5 = (aw)aw.ah.a("" + this.aW);
                if (aw5 != null && aw5.u == 9) {
                    eq.a((ci)aw5, (byte)1);
                }
                t t2 = new t("TabMySeftNew vecItemMenu");
                el el2 = new el(aw.ai, 0, fq.gK, -1, el.ba);
                el2.bM = dy.aL;
                t2.a(el2);
                eq.D = new dl();
                eq.D.a = 0;
                eq.D.a(t2);
                eq.D.a(eq.b);
                break;
            }
            case 4: {
                this.bw = (byte)12;
                if (eq.I) {
                    this.bl = this.a((aw)null);
                    this.a(this.bl);
                }
                if (eq.I && (!s.l || !eq.I)) break;
                this.gS = this.bs;
                break;
            }
            case 5: {
                this.bw = 0;
                if (eq.I) {
                    this.bl = this.a((aw)null);
                    this.a(this.bl);
                }
                if (eq.I && (!s.l || !eq.I)) break;
                this.gS = this.br;
                break;
            }
            case 6: {
                gq.a().p((byte)0);
            }
        }
        super.a(n2, n3);
    }

    public void b(n n2) {
        int n3;
        cx.g.c(n2, this.X + this.aU + aV / 2, this.Y + this.aT * 5 / 2 + 15, 0);
        n2.a(dw.ax[1]);
        if (!eq.K) {
            n2.c(this.X + this.aU / 4, this.Y + this.aT * 6 - this.aT / 2, this.aU * 2 - this.aU / 2 + aV, 1, false);
            n2.c(this.X + this.aU * 2 + aV + this.aU / 4, this.Y + this.aT * 6 - this.aT / 2, this.aU * 2 + aV + this.aU / 2, 1, false);
        }
        n2.c(this.X + this.aU * 2 + aV, this.Y + this.aT / 4, 1, this.aT * 8 - this.aT / 2, false);
        m.z.a(n2, "" + cx.g.cW, this.X + 15, this.Y + this.aT * 6 - this.aT / 2 + 4 - (eq.K ? 8 : 0), 0, false);
        m.z.a(n2, "" + cl.e, this.X + 15, this.Y + this.aT * 6 - this.aT / 2 + eq.aj + 4 - (eq.K ? 12 : 0), 0, false);
        n2.a(dw.ah, this.X + 4, this.Y + this.aT * 6 - this.aT / 2 + 4 - (eq.K ? 8 : 0), 0, false);
        n2.a(dw.ag, this.X + 4, this.Y + this.aT * 6 - this.aT / 2 + eq.aj + 4 - (eq.K ? 12 : 0), 0, false);
        if (!eq.K) {
            for (n3 = 0; n3 < 5; ++n3) {
                n2.a(dw.af[5], 0, n3 * 10, 10, 10, 0, this.X + this.aU * 2 + aV + 10 + n3 % 3 * this.aU + 3, this.Y + this.aT * 6 - this.aT / 2 + 9 + n3 / 3 * this.aT, 10, false);
                String string = "";
                if (this.be) {
                    if (ba != null) {
                        string = bd[n3] + "";
                    }
                } else {
                    string = cx.g.P[n3];
                }
                m.x.a(n2, string, this.X + this.aU * 2 + aV + 14 + n3 % 3 * this.aU, this.Y + this.aT * 6 - this.aT / 2 + 3 + n3 / 3 * this.aT, 0, false);
            }
        }
        this.c(n2);
        n2.a(dw.ax[4]);
        for (n3 = 0; n3 < aS; n3 = (int)((byte)(n3 + 1))) {
            int n4 = this.aX + n3 % this.aQ * this.bv;
            int n5 = this.aY + n3 / this.aQ * this.bv;
            aw aw2 = (aw)aw.ah.a("" + (n3 + this.bw));
            if (aw2 != null) {
                if (aw2.V > -1) {
                    aw2.a(n2, n4 + dw.aa / 2, n5 + dw.aa / 2, dw.aa, 0, 0);
                } else if (this.bw <= 0) {
                    n2.a(dw.af[6], 0, n3 * 20, 20, 20, 0, n4 + dw.aa / 2, n5 + dw.aa / 2, 3, false);
                }
            } else if (this.bw <= 0) {
                n2.a(dw.af[6], 0, n3 * 20, 20, 20, 0, n4 + dw.aa / 2, n5 + dw.aa / 2, 3, false);
            }
            n2.a(dw.ax[4]);
            n2.b(n4, n5, this.bv, this.bv, false);
        }
        n2.a(dw.ax[3]);
        if (dw.ac == 1 && this.aW >= 0) {
            n3 = this.aX + this.aW % this.aQ * this.bv;
            int n6 = this.aY + this.aW / this.aQ * this.bv;
            n2.b(n3, n6, this.bv, this.bv, false);
            n2.a(dw.ax[2]);
            n2.b(n3 + 1, n6 + 1, this.bv - 2, this.bv - 2, false);
        }
        if (this.be) {
            if (ba != null) {
                this.a(n2, this.X + this.aU * 2 + 4 + aV, this.Y + 4, ba, this.bk);
            } else {
                m.x.a(n2, fq.aN, this.X + this.aU * 2 + 4 + aV, this.Y + 4, 0, false);
            }
        } else {
            this.a(n2, this.X + this.aU * 2 + 4 + aV, this.Y + 4, cx.g.Q, true);
        }
        if (dw.ac == 1) {
            if ((dw.aC > dw.ao || this.be && dw.aC > 5) && !eq.t.a && eq.x == null) {
                this.a(n2, dw.al > 0 ? false : this.be);
            }
            if (this.be) {
                this.a(n2);
            }
        }
        if (this.bl != null) {
            for (n3 = 0; n3 < this.bl.a(); ++n3) {
                en en2 = (en)this.bl.a(n3);
                en2.a(n2, en2.r, en2.s);
            }
        }
    }

    public void a(n n2) {
        int n3 = this.bc.a();
        int n4 = dw.aa + dw.ab * 2;
        if (n4 < 32) {
            n4 = 32;
        }
        ey.b(n2, this.bh - this.bf / 2 - dw.ab, this.bi - dw.ab, this.bf * dw.aa + dw.ab * 2, n4, 12);
        n2.a(this.bh + (n3 == 1 ? 1 : 0), this.bi, this.bf * this.bv + 2, dw.aa + dw.ab * 2);
        n2.e();
        n2.b(this.bh + (n3 == 1 ? 1 : 0), this.bi, this.bf * this.bv + 2, dw.aa + dw.ab * 2);
        n2.a(-de.aX.b, 0);
        for (int i2 = 0; i2 < n3; ++i2) {
            aw aw2 = (aw)this.bc.a(i2);
            aw2.a(n2, this.bh + i2 * this.bv + dw.aa / 2 + (n3 == 1 ? 1 : 0), this.bi + dw.aa / 2, dw.aa, 0, 0);
        }
        if (n3 > 0) {
            n2.a(dw.ax[2]);
            n2.b(this.bh + this.bg * this.bv + (n3 == 1 ? 1 : 0), this.bi + 1, this.bv, this.bv, false);
        }
        n.a(n2);
        n2.d();
        n2.c();
        eq.a(n2);
    }

    public void a(n n2, int n3, int n4, bf[] bfArray, boolean bl2) {
        if (bfArray != null) {
            for (int i2 = 0; i2 < bfArray.length; ++i2) {
                int n5;
                Object object;
                bf bf2 = bfArray[i2];
                if (bf2 == null || bf2.a > 4 && bf2.a != 40 && bf2.a != 14 || bf2.b == 0) continue;
                m m2 = m.x;
                m2 = !bl2 ? m.w : dw.b(aw.e[bf2.a]);
                String string = aw.d[bf2.a] + ": " + aw.a((int)aw.f[bf2.a], bf2.b);
                m2.a(n2, string, n3, n4, 0, false);
                int n6 = 0;
                if (cx.g.dD != null && !eq.K) {
                    for (int i3 = 0; i3 < cx.g.dD.a(); ++i3) {
                        object = (ba)cx.g.dD.a(i3);
                        if (((ba)object).r == null) continue;
                        for (n5 = 0; n5 < ((ba)object).r.length; ++n5) {
                            if (bf2.a != ((ba)object).r[n5].a) continue;
                            n6 += ((ba)object).r[n5].b;
                        }
                    }
                }
                if (n6 != 0) {
                    String string2 = "";
                    object = m.C;
                    if (n6 > 0) {
                        string2 = " +" + aw.a((int)aw.f[bf2.a], n6);
                    } else {
                        string2 = " " + aw.a((int)aw.f[bf2.a], n6);
                        object = m.A;
                    }
                    n5 = m.x.a(string);
                    ((m)object).a(n2, " " + string2, n3 + n5, n4, 0, false);
                }
                n4 += eq.aj;
            }
        }
    }

    public void h() {
        if (dw.ac == 1) {
            if (this.ap != null) {
                this.ap.d();
            }
            if (this.be) {
                if (eq.I) {
                    this.bu.d();
                } else {
                    de.aX.a();
                }
            }
            this.i();
        } else {
            dw.aC = 0;
        }
        cx.g.T();
    }

    public void i() {
        if (this.aW == -1) {
            return;
        }
        if (dw.aC < dw.ao + 2) {
            ++dw.aC;
            if (this.be) {
                if (dw.aC == 5) {
                    this.g();
                }
            } else if (dw.aC == dw.ao) {
                this.g();
            }
        } else if (this.be && !this.bk) {
            if (aZ == null) {
                bg bg2;
                ++this.bj;
                if (this.bj % 100 == 3 && (bg2 = (bg)this.bc.a(this.bg)) != null) {
                    gq.a().a(this.aW, (byte)bg2.V);
                }
            } else {
                this.bb = new int[aZ.length];
                block0: for (int i2 = 0; i2 < aZ.length; ++i2) {
                    bf bf2 = aZ[i2];
                    this.bb[i2] = 0;
                    for (int i3 = 0; i3 < cx.g.Q.length; ++i3) {
                        bf bf3 = cx.g.Q[i2];
                        if (bf2.a != bf3.a) continue;
                        if (bf2.b > bf3.b) {
                            this.bb[i2] = 2;
                            continue block0;
                        }
                        if (bf2.b >= bf3.b) continue block0;
                        this.bb[i2] = 3;
                        continue block0;
                    }
                }
                this.bk = true;
            }
        }
    }

    public void a_() {
        if (dw.ac == 1) {
            if (this.be) {
                if (this.ap != null) {
                    if (eq.ax[2]) {
                        this.ap.h = this.ap.h > 0 ? (this.ap.h -= eq.aj) : 0;
                        eq.g(2);
                    } else if (eq.ax[8]) {
                        this.ap.h = this.ap.h < this.ap.l ? (this.ap.h += eq.aj) : this.ap.l;
                        eq.g(8);
                    }
                }
                int n2 = this.bg--;
                if (eq.ax[4]) {
                    eq.g(4);
                } else if (eq.ax[6]) {
                    ++this.bg;
                    eq.g(6);
                }
                this.bg = this.a(this.bg, this.bc.a() - 1, true);
                if (n2 != this.bg) {
                    de.aX.c(this.bg * this.bv - this.bf * this.bv / 2, 0);
                    dw.aC = 0;
                }
            } else {
                byte by2 = this.aW;
                if (this.ap != null) {
                    if (eq.ax[2]) {
                        this.ap.h = this.ap.h > 0 ? (this.ap.h -= eq.aj) : 0;
                        eq.g(2);
                    } else if (eq.ax[8]) {
                        this.ap.h = this.ap.h < this.ap.l ? (this.ap.h += eq.aj) : this.ap.l;
                        eq.g(8);
                    }
                } else if (eq.ax[2]) {
                    if (this.aW >= this.aQ) {
                        this.aW = (byte)(this.aW - this.aQ);
                    }
                    eq.g(2);
                } else if (eq.ax[8]) {
                    if (this.aW < aS - this.aQ) {
                        this.aW = (byte)(this.aW + this.aQ);
                    }
                    eq.g(8);
                }
                if (eq.ax[4]) {
                    if (this.aW % this.aQ == 0) {
                        dw.ac = 0;
                    } else {
                        this.aW = (byte)(this.aW - 1);
                    }
                    eq.g(4);
                } else if (eq.ax[6]) {
                    this.aW = (byte)(this.aW + 1);
                    eq.g(6);
                }
                if (this.aW >= 0) {
                    this.aW = (byte)this.a(this.aW, aS - 1, false);
                } else {
                    this.aW = (byte)-1;
                    this.bl = null;
                }
                if (by2 != this.aW) {
                    dw.aC = 0;
                    this.ap = null;
                }
            }
        }
        super.a_();
    }

    public void g() {
        if (this.aW == -1 && !this.be) {
            return;
        }
        aw aw2 = null;
        aw2 = this.be ? (aw)this.bc.a(this.bg) : (aw)aw.ah.a("" + (this.aW + this.bw));
        if (aw2 == null) {
            dw.aC = 0;
            return;
        }
        if (aw2.f()) {
            dw.aC = 0;
            return;
        }
        if (aw2.u == 9) {
            dy.aL = (ci)aw2;
            this.T = true;
        } else {
            this.T = false;
        }
        int n2 = 0;
        this.aD = aw2.k;
        this.aO = aw2.M;
        this.aF = aw2.l;
        this.aI = aw2.n;
        this.aG = aw2.m;
        this.aJ = aw2.g;
        this.aL = aw2.U;
        if (this.be) {
            aZ = null;
            this.bj = 0;
            this.bk = false;
            int n3 = m.s.a(aw2.g) + 8;
            if (n3 < 40) {
                n3 = 40;
            }
            this.aK = n3;
        }
        this.ap = null;
        if (dw.al > 0) {
            n2 = this.aD == null ? ++n2 : (n2 += this.aD.length);
            if (this.aF != null) {
                n2 += this.aF.length;
            }
            if (n2 * eq.aj > dw.W) {
                this.ap = new dt(dw.am, dw.an, dw.al, dw.W, 0, 0, n2 * eq.aj - dw.W + 4 * eq.aj);
            } else if (eq.I) {
                this.ap = new dt(dw.am, dw.an, dw.al, dw.W, 0, 0, 4 * eq.aj);
            }
            return;
        }
        n2 = this.aD == null ? ++n2 : (n2 += this.aD.length);
        if (this.aF != null) {
            n2 += this.aF.length;
        }
        if (this.be) {
            this.aN = this.bi - eq.aj * 2 + dw.ab / 2;
            this.aE = null;
            this.aD = null;
            this.aF = null;
            this.aM = this.bh + this.bf * dw.aa / 2 - this.aK / 2;
        } else {
            this.aN = this.aY + this.aW / this.aQ * dw.aa - 9 - (n2 + 1) * eq.aj;
            this.aK = aw2.s;
            this.aM = this.aW % this.aQ < 2 ? this.aX + dw.aa / 2 + this.aW % this.aQ * dw.aa : (this.aW % this.aQ < 4 ? this.aX + dw.aa / 2 + this.aW % this.aQ * dw.aa - 45 : this.aX + dw.aa / 2 + this.aW % this.aQ * dw.aa - 90);
        }
        if (this.aN + de.aX.c < 2) {
            this.aN = 2 - de.aX.c;
        }
        if ((n2 + 1) * eq.aj > dw.W) {
            this.ap = new dt(this.aM, this.aN, this.aK, dw.W, 0, 0, (n2 + 1) * eq.aj - dw.W);
        }
    }

    public void d(int n2) {
        this.bc.b();
        for (int i2 = 0; i2 < aw.ai.a(); ++i2) {
            aw aw2 = (aw)aw.ai.a(i2);
            if (aw2.u != 3 || aw2.ab != n2 || aw2.T != cx.g.bK && aw2.T <= 3) continue;
            this.bc.a(aw2);
        }
    }

    public void b_() {
        Object object;
        int n2;
        boolean bl2 = false;
        if (this.be) {
            if (this.ap != null && eq.c(this.ap.e, this.ap.f, this.ap.a, this.ap.c)) {
                this.ap.b();
                bl2 = true;
            }
            if (eq.I && !bl2) {
                this.bu.c();
                de.aX.b = this.bu.i;
            }
            if (eq.aa && !bl2) {
                if (eq.c(this.bh, this.bi, this.bv * this.bf, dw.aa)) {
                    n2 = (byte)((de.aX.b + eq.ap - this.bh) / this.bv);
                    if (n2 >= 0 && n2 < this.bc.a()) {
                        if (n2 == this.bg) {
                            this.bn.a();
                        } else {
                            this.bg = n2;
                            dw.aC = 0;
                        }
                        this.ap = null;
                    }
                    eq.aa = false;
                } else if (!eq.c(0, eq.af - eq.ai, eq.ae, eq.ai)) {
                    this.bo.a();
                    eq.aa = false;
                }
            }
        } else {
            if (this.ap != null && eq.c(this.ap.e, this.ap.f, this.ap.a, this.ap.c)) {
                this.ap.b();
                bl2 = true;
            }
            if (eq.b(this.aX, this.aY, this.bv * this.aQ, this.bv * this.aR) && !bl2) {
                eq.aa = false;
                n2 = (byte)((eq.ap - this.aX) / this.bv + (eq.aq - this.aY) / this.bv * this.aQ);
                if (n2 >= 0 && n2 < aS) {
                    if (n2 == this.aW) {
                        this.bm.a();
                    } else {
                        this.aW = (byte)n2;
                        dw.aC = 0;
                        if (this.aW >= 0) {
                            object = (aw)aw.ah.a("" + (this.aW + this.bw));
                            if (object != null) {
                                if (dw.al > 0) {
                                    this.bl = this.a((aw)object);
                                    this.a(this.bl);
                                }
                            } else if (this.bw > 0) {
                                this.bl = this.a((aw)object);
                                this.a(this.bl);
                            }
                        }
                    }
                    this.ap = null;
                    if (dw.ac != 1) {
                        dw.ac = 1;
                    }
                }
            }
        }
        if (this.bl != null) {
            for (n2 = 0; n2 < this.bl.a(); ++n2) {
                object = (en)this.bl.a(n2);
                if (object == null) continue;
                ((en)object).c();
            }
        }
        super.b_();
    }

    public t a(aw aw2) {
        t t2 = new t("TabMySeftNew menu");
        if (this.bw <= 0) {
            t2.a(this.br);
        } else if (this.bw > 0) {
            t2.a(this.bs);
        }
        if (aw2 != null && aw2.ab == 14) {
            t2.a(this.bq);
        }
        if (this.aW == 9 && this.bw == 12) {
            t2.a(this.bt);
        }
        return t2;
    }

    public void c(n n2) {
        if (!eq.K) {
            int n3 = 5;
            n2.a(dw.ai, 0, 0, 10, 9, 0, this.X + this.aU * 2 + aV + 10 + n3 % 3 * this.aU + 3, this.Y + this.aT * 6 - this.aT / 2 + 9 + n3 / 3 * this.aT, 10, false);
            m.z.a(n2, "" + cl.i, this.X + this.aU * 2 + aV + 14 + n3 % 3 * this.aU, this.Y + this.aT * 6 - this.aT / 2 + 3 + n3 / 3 * this.aT, 0, false);
        } else {
            m.z.a(n2, "" + cl.i, this.X + 15, this.Y + this.aT * 6 - this.aT / 2 + 2 * eq.aj + 3 - (eq.K ? 16 : 0), 0, false);
            n2.a(dw.ai, this.X + 4, this.Y + this.aT * 6 - this.aT / 2 + 2 * eq.aj + 4 - (eq.K ? 16 : 0), 0, false);
        }
    }

    static {
        bd = new String[5];
    }
}

