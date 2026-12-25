/*
 * Decompiled with CFR 0.152.
 */
public class ef
extends dw {
    int aQ;
    int aR;
    int aS;
    int aT;
    int aU = 20;
    int aV = 0;
    int aW = 30;
    en aX;
    en aY;
    en aZ;
    en ba;
    int bb = 0;
    ds bc;
    dt bd;
    String be = "";

    public ef(String string) {
        this.a = (byte)2;
        this.Z = string;
        if (eq.I) {
            this.aU = 22;
        }
        if (eq.af <= 200) {
            this.aU = 18;
        }
        this.aV = this.aU - 20;
        this.X = this.D + dw.aa + dw.ab * 3;
        this.Y = this.E + eq.af / 5 + dw.aa;
        this.aQ = dw.U / 4;
        this.b();
        this.ak = new en(fq.al, -1, this);
        if (eq.I) {
            this.ak.a = fq.ac;
        }
        this.aX = new en(fq.aL, 0, this);
        this.ba = new en(fq.aM, 3, this);
        this.aY = new en(fq.aM, 1, this);
        this.aZ = new en(fq.aM, 2, this);
    }

    public void b() {
        int n2 = this.Y + 4 + eq.aj + this.aU * fq.hv.length + 2;
        int n3 = dw.V - (eq.aj + 2 + this.aU * fq.hv.length);
        this.aS = cx.g.Q.length * eq.aj - n3 + 5;
        this.bd = new dt(this.X, n2, dw.U, n3, 0, 0, this.aS);
        if (dw.al > 0) {
            this.bd.e = dw.am;
            this.bd.f = dw.an + dw.aa;
            this.bd.a = dw.al;
            this.bd.c = dw.V - dw.aa;
            this.bd.l = cx.g.Q.length * eq.aj - this.G + dw.aa + 10;
        }
        if (this.aS < 0) {
            this.aS = 0;
        }
        de.aX.a(0, this.bd.l, 0, 0);
        if (!eq.I) {
            this.gT = this.ak;
            if (cl.w > 0) {
                this.gU = this.aX;
            }
        }
        this.bb = 0;
        super.b();
        if (eq.K) {
            for (int i2 = 0; i2 < cx.g.Q.length; ++i2) {
                bf bf2 = cx.g.Q[i2];
                if (bf2.a >= 23 && bf2.a <= 26) continue;
                this.be = this.be + aw.d[bf2.a] + ": " + aw.a((int)aw.f[bf2.a], bf2.b) + "\n";
            }
        }
    }

    public void c() {
        dw.ac = 0;
        this.aR = 0;
        super.c();
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                if (cl.w == 1) {
                    eq.c(fq.aW + fq.hv[this.aR] + fq.cE + this.d(1), this.aZ);
                    break;
                }
                if (cl.w <= 0) break;
                this.bc = new ds();
                this.bc.a(fq.aX + fq.hv[this.aR] + " (" + fq.aY + cl.w + ") ", this.ba, true, fq.bX);
                eq.x = this.bc;
                break;
            }
            case 1: {
                short s2 = 0;
                try {
                    s2 = Short.parseShort(this.bc.a.l());
                }
                catch (Exception exception) {
                    s2 = 0;
                }
                if (s2 < 1) {
                    return;
                }
                if (s2 > cl.w) {
                    eq.a(fq.dh + cl.w);
                    break;
                }
                gq.a().a((byte)0, (byte)this.aR, s2);
                eq.l();
                if (!cx.s.c_(7, 6)) break;
                ++cx.s.b;
                cx.s.e();
                break;
            }
            case 2: {
                gq.a().a((byte)0, (byte)this.aR, (short)1);
                if (cx.s.c_(7, 6)) {
                    ++cx.s.b;
                }
                eq.l();
                break;
            }
            case 3: {
                short s3 = 0;
                try {
                    s3 = Short.parseShort(this.bc.a.l());
                }
                catch (Exception exception) {
                    s3 = 0;
                }
                if (s3 < 1) {
                    return;
                }
                if (s3 > cl.w) {
                    eq.a(fq.dh + cl.w);
                    break;
                }
                eq.c(s3 + fq.cF + fq.hv[this.aR] + fq.cE + this.d(s3), this.aY);
            }
        }
        super.a(n2, n3);
    }

    public void b(n n2) {
        int n3;
        int n4;
        int n5;
        int n6 = this.Y + 4;
        int n7 = this.X + 4;
        m.x.a(n2, fq.au + cl.w, n7, n6, 0, false);
        n6 += eq.aj + 2;
        for (n5 = 0; n5 < fq.hv.length; ++n5) {
            n4 = this.X + this.aQ - this.aQ / 4 + this.aW;
            n3 = n6 + this.aU * n5 + this.aV;
            if (eq.J) {
                dw.a(n2, n4 + 2 - this.aV / 2, n3 - 1 - this.aV / 2, 24 + this.aV, 13 + this.aV, 4);
            } else {
                n2.a(dw.af[12], 0, 0, 24 + this.aV, 13 + this.aV, 0, n4 + 2 - this.aV / 2, n3 - 1 - this.aV / 2, 0, false);
            }
            m.s.a(n2, fq.hv[n5] + ":", n4 - this.aV / 2 - this.aW - this.aQ / 2 - (eq.K ? 4 : 0), n3, 0, true);
            m.s.a(n2, cl.y[0][n5] + "", n4 + 14, n3, 2, true);
            if (cl.y[1][n5] <= 0) continue;
            m.o.a(n2, "+" + cl.y[1][n5], n4 + 26 + this.aV, n3, 0, false);
        }
        n2.a(dw.ax[3]);
        if (!(this.aR == 4 || this.bb <= 0 && eq.I || dw.ac != 1)) {
            n5 = this.X + this.aQ - this.aQ / 4 + this.aW + 2 - this.aV / 2;
            n4 = n6 + this.aU * this.aR + this.aV / 2 - 1;
            n2.b(n5, n4, 24 + this.aV, 13 + this.aV, false);
        }
        n6 += this.aU * fq.hv.length;
        n5 = dw.am;
        n4 = dw.an + dw.aa + 4;
        n3 = dw.al;
        int n8 = this.G - dw.aa - 6;
        if (dw.al > 0) {
            m.s.a(n2, fq.ch, dw.am + dw.al / 2, dw.an + dw.aa / 4, 2, false);
        }
        n2.e();
        n2.b(n5, n4, n3, n8);
        if (dw.al > 0) {
            eq.a(n2);
            n2.a(dw.am, dw.an + dw.aa + 4, dw.al, this.G - dw.aa - 6);
            n2.a(dw.am, dw.an + dw.aa);
            n2.a(0, -de.aX.c);
            n7 = 4;
            n6 = 4;
        } else {
            if (!eq.K && this.aR == 4) {
                if (de.aX.c > 0) {
                    n2.a(dw.af[7], 0, 0, 13, 8, 0, this.X + dw.U - 16, n6 - 2 + eq.at % 3, 0, false);
                }
                if (de.aX.c < de.aX.g) {
                    n2.a(dw.af[7], 0, 8, 13, 8, 0, this.X + dw.U - 16, this.Y + dw.V - 10 - eq.at % 3, 0, false);
                }
            }
            if (!eq.K) {
                n2.a(this.X, n6 - 5, dw.U, this.Y + dw.V - n6 + 3);
                n5 = this.X;
                n4 = n6 - 5;
                n3 = dw.U;
                n8 = this.Y + dw.V - n6 + 3;
                n2.a(0, -de.aX.c);
            }
        }
        if (!eq.K) {
            for (int i2 = 0; i2 < cx.g.Q.length; ++i2) {
                int n9;
                Object object;
                bf bf2 = cx.g.Q[i2];
                if (bf2.a >= 23 && bf2.a <= 26) continue;
                m m2 = m.x;
                m2 = dw.b(aw.e[bf2.a]);
                String string = aw.d[bf2.a] + ": " + aw.a((int)aw.f[bf2.a], bf2.b);
                m2.a(n2, string, n7, n6, 0, true);
                int n10 = 0;
                if (cx.g.dD != null) {
                    for (int i3 = 0; i3 < cx.g.dD.a(); ++i3) {
                        object = (ba)cx.g.dD.a(i3);
                        if (((ba)object).r == null) continue;
                        for (n9 = 0; n9 < ((ba)object).r.length; ++n9) {
                            if (bf2.a != ((ba)object).r[n9].a) continue;
                            n10 += ((ba)object).r[n9].b;
                        }
                    }
                }
                if (n10 != 0) {
                    String string2 = "";
                    object = m.C;
                    if (n10 > 0) {
                        string2 = " +" + aw.a((int)aw.f[bf2.a], n10);
                    } else {
                        string2 = " " + aw.a((int)aw.f[bf2.a], n10);
                        object = m.A;
                    }
                    n9 = m.x.a(string);
                    ((m)object).a(n2, " " + string2, n7 + n9, n6, 0, true);
                }
                n6 += eq.aj;
            }
        } else {
            m.s.a(n2, fq.ch, n7 + dw.U / 2, n6 - eq.aj / 2, 2, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
    }

    public void h() {
        if (eq.I) {
            this.bd.d();
            this.bd.b();
            de.aX.c = this.bd.i;
        } else {
            de.aX.a();
        }
        if (!eq.I) {
            if (cl.w > 0 && this.aR != 4) {
                if (this.gU == null) {
                    this.gU = this.aX;
                }
            } else if (this.gU != null) {
                this.gU = null;
            }
        }
        if (this.bb > 0 && eq.x == null) {
            --this.bb;
        }
    }

    public void a_() {
        if (dw.ac == 1) {
            if (this.aR == 4) {
                if (eq.K) {
                    this.aR = 3;
                    eq.b(this.be, fq.ch);
                } else if (eq.ax[2]) {
                    this.aT -= eq.aj;
                    if (this.aT < 0) {
                        this.aR = 3;
                    }
                    eq.g(2);
                    de.aX.c(0, this.aT);
                } else if (eq.ax[8]) {
                    this.aT += eq.aj;
                    if (this.aT > this.aS) {
                        this.aT = this.aS;
                    }
                    eq.g(8);
                    de.aX.c(0, this.aT);
                }
            } else {
                if (eq.ax[2]) {
                    --this.aR;
                    eq.g(2);
                } else if (eq.ax[8]) {
                    ++this.aR;
                    eq.g(8);
                } else if (eq.ax[4] || eq.ax[6]) {
                    dw.ac = 0;
                    eq.g(4);
                    eq.g(6);
                }
                int n2 = fq.hv.length - 1;
                if (this.aS > 0) {
                    ++n2;
                }
                this.aR = this.a(this.aR, n2, false);
                this.aT = 0;
            }
        }
        super.a_();
    }

    public void b_() {
        if (eq.aa) {
            for (int i2 = 0; i2 < 4; ++i2) {
                int n2 = this.X + this.aQ - this.aQ / 4 + this.aW;
                int n3 = this.Y + eq.aj + 4 + this.aU * i2 + this.aV + 2;
                if (!eq.c(n2 - 2 - this.aV / 2, n3 - 5 - this.aV / 2, 32 + this.aV, 21 + this.aV)) continue;
                this.aR = i2;
                this.aX.a();
                eq.aa = false;
                this.bb = 10;
                break;
            }
        }
        super.b_();
    }

    public String d(int n2) {
        String string = "";
        switch (this.aR) {
            case 0: {
                string = string + "\n" + fq.dI + this.e(2, n2);
                string = string + "\n" + fq.dJ + this.e(20, n2);
                if (cx.g.bK == 0) {
                    string = string + "\n" + fq.dK + "+" + 4 * n2;
                    string = string + "\n" + fq.dL + "+" + 4 * n2;
                    break;
                }
                if (cx.g.bK != 1) break;
                string = string + "\n" + fq.dK + "+" + 4 * n2;
                string = string + "\n" + fq.dM + "+" + 4 * n2;
                break;
            }
            case 1: {
                string = string + "\n" + fq.dO + this.e(2, n2);
                string = string + "\n" + fq.dP + this.e(10, n2);
                if (cx.g.bK == 3) {
                    string = string + "\n" + fq.dP + "+" + 22 * n2;
                    break;
                }
                if (cx.g.bK == 1) {
                    string = string + "\n" + fq.dP + "+" + 22 * n2;
                    break;
                }
                string = string + "\n" + fq.dP + "+" + 20 * n2;
                break;
            }
            case 2: {
                string = string + "\n" + fq.el + this.e(2, n2);
                if (cx.g.bK == 0) {
                    string = string + "\n" + fq.em + "+" + 320 * n2;
                    break;
                }
                if (cx.g.bK == 2) {
                    string = string + "\n" + fq.em + "+" + 310 * n2;
                    string = string + "\n" + fq.bG + "+" + 1 * n2;
                    break;
                }
                string = string + "\n" + fq.em + "+" + 300 * n2;
                if (cx.g.bK != 2) break;
                string = string + "\n" + fq.en + this.e(5, n2);
                break;
            }
            case 3: {
                string = string + "\n" + fq.eo + this.e(2, n2);
                if (cx.g.bK == 2) {
                    string = string + "\n" + fq.bG + "+" + 11 * n2;
                    string = string + "\n" + fq.dK + "+" + 4 * n2;
                    string = string + "\n" + fq.ep + "+" + 4 * n2;
                    string = string + "\n" + fq.dK + this.e(18, n2);
                    string = string + "\n" + fq.ep + this.e(18, n2);
                    break;
                }
                if (cx.g.bK == 3) {
                    string = string + "\n" + fq.bG + "+" + 11 * n2;
                    string = string + "\n" + fq.dK + "+" + 4 * n2;
                    string = string + "\n" + fq.dN + "+" + 4 * n2;
                    string = string + "\n" + fq.dK + this.e(18, n2);
                    string = string + "\n" + fq.dN + this.e(18, n2);
                    break;
                }
                string = string + "\n" + fq.bG + "+" + 10 * n2;
            }
        }
        return string;
    }

    public String e(int n2, int n3) {
        String string = "";
        int n4 = n2 * n3;
        string = n4 % 100 == 0 ? "+" + n4 / 100 + "%" : (n4 % 10 == 0 ? "+" + n4 / 100 + "." + n4 % 100 / 10 + "%" : "+" + n4 / 100 + "." + n4 % 100 / 10 + "" + n4 % 10 + "%");
        return string;
    }
}

