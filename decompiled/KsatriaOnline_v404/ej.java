/*
 * Decompiled with CFR 0.152.
 */
public class ej
extends dw {
    eb aQ = new eb();
    int aR;
    int aS;
    int aT;
    static ej aU;
    int aV;
    int aW;
    int aX;
    int aY;
    int aZ = 0;
    en ba;
    en bb;
    en bc;
    en bd;
    int be;
    int bf;
    public static String[] bg;
    t bh = new t("TabQuest vecListCmd");
    bk bi;
    boolean bj = false;
    int bk = 0;

    public ej(String string) {
        this.a = (byte)4;
        aU = this;
        this.Z = "";
        this.aY = eq.aj;
        if (eq.I) {
            this.aY = eq.ai;
        }
        this.X = this.D + dw.aa + dw.ab * 3;
        this.Y = this.E + eq.af / 5 + dw.aa;
        this.b();
        this.ba = new en(fq.aI, 0, this);
        this.bb = new en(fq.aH, 1, this);
        this.bc = new en(fq.al, -1, this);
        this.bd = new en(fq.aC, 2, this);
        int n2 = dw.an + this.G;
        int n3 = dw.am;
        this.bd.a(n3 + dw.al / 2, n2 - 15, null, this.bd.a);
        if (dw.aq) {
            this.bd.a(this.bd.r, n2 - 10, dg.P, this.bd.a);
        }
        if (eq.I) {
            this.bc.a = fq.ac;
        }
    }

    public void b() {
        this.a(true);
        this.aV = (dw.U - this.aW * 2) / 2;
        if (!eq.I) {
            this.gT = this.bc;
        }
        this.aJ = null;
        this.aD = null;
        this.aF = null;
        this.bi = null;
        this.ap = null;
        super.b();
    }

    public void c() {
        dw.ac = 0;
        this.aR = 0;
        super.c();
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                df.f().a();
                break;
            }
            case 1: {
                bk bk2 = this.i();
                if (bk2 == null) break;
                eq.a(bk2);
                break;
            }
            case -1: {
                this.c();
                break;
            }
            case 2: {
                if (this.bi == null) {
                    return;
                }
                eq.c(fq.aO + this.bi.u, new en(fq.aC, 3, this));
                break;
            }
            case 3: {
                if (this.bi == null) {
                    return;
                }
                gq.a().a((short)this.bi.n, (byte)(!this.bi.t ? 1 : 0), (byte)2);
                s.b("huy nhiem vu ");
                this.a(true);
                eq.l();
            }
        }
        super.a(n2, n3);
    }

    public bk i() {
        bk bk2;
        block12: {
            int n2;
            block11: {
                bk2 = null;
                n2 = bk.k.a();
                if (this.aR < 0 || this.aR >= n2 + bk.l.a()) {
                    return null;
                }
                if (this.aR >= n2) break block11;
                bk2 = (bk)bk.k.a(this.aR);
                bk2.C = bk2.w;
                if (bk2.m == 0 || bk2.m == 1) {
                    bk2.C = bk2.C + "\n " + fq.dx;
                    for (int i2 = 0; i2 < bk2.D.length; ++i2) {
                        String string = "";
                        if (bk2.m == 1) {
                            al al2 = bh.b(bk2.D[i2]);
                            if (al2 != null) {
                                string = al2.e;
                            }
                        } else if (bg != null) {
                            string = bg[bk2.D[i2]];
                        }
                        bk2.C = bk2.C + "\n " + string + (string.equals("") ? "" : ": ") + bk2.F[i2] + "/" + bk2.E[i2];
                    }
                }
                break block12;
            }
            bk2 = (bk)bk.l.a(this.aR - n2);
            bk2.C = bk2.w;
            if (bk2.m != 0 && bk2.m != 1) break block12;
            bk2.C = bk2.C + "\n " + fq.dx;
            for (int i3 = 0; i3 < bk2.D.length; ++i3) {
                String string = "";
                if (bk2.m == 1) {
                    al al3;
                    string = "";
                    if (bh.b(bk2.D[i3]) != null && (al3 = bh.b(bk2.D[i3])) != null) {
                        string = al3.e;
                    }
                } else {
                    string = bg[bk2.D[i3]];
                }
                bk2.C = bk2.C + "\n " + string + (string.equals("") ? "" : ": ") + bk2.F[i3] + "/" + bk2.E[i3];
            }
        }
        return bk2;
    }

    public void j() {
        if (dw.al == 0) {
            return;
        }
        this.bh.b();
        this.bi = this.i();
        if (this.bi != null) {
            this.aJ = this.bi.u;
            this.aD = m.x.b(this.bi.C, dw.al - 8);
            int n2 = this.bi.C.length() * eq.aj - (dw.W - en.x * 2);
            if (n2 < 0) {
                n2 = 0;
            }
            this.ap = new dt(dw.am, dw.an, dw.al, dw.W, 0, 0, n2);
            if (eq.I) {
                this.bh.a(this.bd);
            }
            this.aF = null;
        } else {
            this.aJ = null;
            this.aD = null;
            this.aF = null;
            this.bi = null;
        }
    }

    public void b(n n2) {
        Object object;
        int n3;
        int n4 = this.D + dw.aa + dw.ab * 3 + this.aV;
        int n5 = this.E + eq.af / 5 + dw.ab;
        if (this.aZ == 0) {
            this.b(n2, n4 + this.aW, n5 - 1, this.aW);
            m.x.a(n2, fq.hF[1], n4 + this.aW + this.aW / 2, n5 + dw.aa / 2 - 7, 2, false);
        } else {
            this.b(n2, n4, n5 - 1, this.aW);
            m.x.a(n2, fq.hF[0], n4 + this.aW / 2, n5 + dw.aa / 2 - 7, 2, false);
            n4 += this.aW;
        }
        this.aX = n4;
        this.a(n2, this.aX, n5 - 1, this.aW);
        m m2 = m.s;
        if (dw.ac == 0) {
            m2 = m.x;
        }
        m2.a(n2, fq.hF[this.aZ], this.aX + this.aW / 2, n5 + dw.aa / 2 - 7, 2, false);
        n2.a(this.X, this.Y, dw.U, dw.V);
        n2.a(0, -de.aX.c);
        n5 = this.Y + 4;
        n4 = this.X + 4;
        int n6 = 0;
        if (this.aS == 0) {
            this.a(n2, n4 + dw.U / 2 - 4, n5 + dw.ab);
            n5 += this.aY;
        } else if (this.aZ == 1) {
            for (n3 = 0; n3 < bk.j.a(); ++n3) {
                if (dw.ac == 1 && this.aR == n3) {
                    n2.a(ey.hf, 0, 0, 12, 16, 4, n4 - eq.at % 3, n5, 0, true);
                }
                object = (bk)bk.j.a(n3);
                m.s.a(n2, ((bk)object).u, n4 + 18, n5, 0, true);
                if (dw.ac == 1 && this.aR == n3) {
                    for (int i2 = 0; i2 < ((bk)object).z.length; ++i2) {
                        m.x.a(n2, ((bk)object).z[i2], n4 + 25, n5 += eq.aj, 0, true);
                    }
                }
                n5 += this.aY;
                ++n6;
            }
        } else {
            if (bk.k.a() > 0) {
                ey.a(n2, fq.ax, n4, n5, 0);
                n5 += this.aY;
                for (n3 = 0; n3 < bk.k.a(); ++n3) {
                    if (dw.ac == 1 && this.aR == n6) {
                        n2.a(ey.hf, 0, 0, 12, 16, 4, n4 - eq.at % 3, n5, 0, false);
                    }
                    object = (bk)bk.k.a(n3);
                    m.s.a(n2, ((bk)object).u, n4 + 18, n5, 0, false);
                    n5 += this.aY;
                    ++n6;
                }
            }
            if (bk.l.a() > 0) {
                ey.a(n2, fq.ay, n4, n5, 0);
                n5 += this.aY;
                for (n3 = 0; n3 < bk.l.a(); ++n3) {
                    object = (bk)bk.l.a(n3);
                    if (dw.ac == 1 && this.aR == n6) {
                        n2.a(ey.hf, 0, 0, 12, 16, 4, n4 - eq.at % 3, n5, 0, false);
                    }
                    m.s.a(n2, ((bk)object).u, n4 + 18, n5, 0, false);
                    n5 += this.aY;
                    ++n6;
                }
            }
        }
        n5 += this.aY / 2;
        if (dw.ac == 1 && this.aR == n6) {
            n2.a(dw.ax[3]);
            n2.c(this.X + dw.U / 2 - 49, n5 - 1, 98, 18, false);
        }
        this.be = this.X + dw.U / 2 - 48;
        this.bf = n5;
        if (eq.J) {
            dw.a(n2, this.be, this.bf, 96, 16, 4);
        } else {
            for (n3 = 0; n3 < 4; ++n3) {
                n2.a(dw.af[8], 0, 0, 24, 16, 0, this.be + 24 * n3, this.bf, 0, false);
            }
        }
        m.x.a(n2, fq.az, this.X + dw.U / 2, n5 + 2, 2, false);
        if (dw.al > 0 && dw.ac == 1 && this.aJ != null) {
            this.a(n2);
            if (this.bh != null) {
                for (n3 = 0; n3 < this.bh.a(); ++n3) {
                    object = (en)this.bh.a(n3);
                    ((en)object).a(n2, ((en)object).r, ((en)object).s);
                }
            }
        }
        n2.c();
    }

    public void a(n n2) {
        int n3;
        int n4 = 4;
        dl.g = 10;
        eq.a(n2);
        int n5 = dw.am;
        int n6 = n3 = dw.an;
        dw.a(n2, n5 + dw.al / 2, n6 + dw.aa / 2 - 5, dw.al, this.aJ, this.aL);
        n2.a(n5 + 1, n6 + 1, dw.al - 2, this.G - 2);
        n2.e();
        n2.b(n5, n6 + dw.aa + 2 - eq.aj + (dw.aa - eq.aj + eq.aj / 4), dw.al, dw.W - dw.aa - 2 - en.x / 2);
        eq.a(n2);
        this.aQ.a(this.aD.length + 2, eq.aj + 2, n5, (n6 += dw.aa - eq.aj + eq.aj / 4) + dw.aa + 2 - eq.aj * 2, dw.al, dw.W + eq.aj, true, 1);
        this.aQ.a(n2, n5, n6 + dw.aa + 2 - eq.aj, dw.al, dw.W - dw.aa - 2 - en.x / 2);
        if (this.aD != null) {
            for (int i2 = 0; i2 < this.aD.length; ++i2) {
                if (this.aD[i2] == null) continue;
                m m2 = null;
                m2 = this.aG != null ? dw.b(this.aG[i2]) : m.x;
                m2.a(n2, this.aD[i2], n5 + n4, n6 + 2 + (i2 + 1) * eq.aj, 0, true);
                if (this.aE == null) continue;
                int n7 = m2.a(this.aD[i2]) + 5;
                m2 = dw.b(this.aH[i2]);
                m2.a(n2, this.aE[i2], n5 + n7 + n4, n6 + 2 + (i2 + 1) * eq.aj, 0, true);
            }
        }
        n.a(n2);
        n2.d();
        n2.c();
        eq.a(n2);
    }

    public void a(n n2, int n3, int n4, int n5) {
        if (eq.J) {
            dw.a(n2, n3, n4, n5, 32, 2);
        } else {
            for (int i2 = 0; i2 <= n5 / 32; ++i2) {
                if (i2 == 0) {
                    n2.a(dw.af[9], n3, n4, 0, false);
                    continue;
                }
                if (i2 == n5 / 32) {
                    n2.a(dw.af[9], 0, 0, 32, 32, 2, n3 + n5 - 32, n4, 0, false);
                    continue;
                }
                n2.a(dw.af[2], n3 + i2 * 32, n4, 0, false);
            }
        }
    }

    public void b(n n2, int n3, int n4, int n5) {
        if (eq.J) {
            dw.a(n2, n3, n4, n5, dw.aa - dw.ab + 1, 3);
        } else {
            for (int i2 = 0; i2 <= n5 / 32; ++i2) {
                if (i2 == 0) {
                    n2.a(dw.af[11], 0, 0, 32, dw.aa - dw.ab + 1, 0, n3, n4, 0, false);
                    continue;
                }
                if (i2 == n5 / 32) {
                    n2.a(dw.af[11], 0, 0, 32, dw.aa - dw.ab + 1, 2, n3 + n5 - 32, n4, 0, false);
                    continue;
                }
                n2.a(dw.af[10], 0, 0, 32, dw.aa - dw.ab + 1, 0, n3 + i2 * 32, n4, 0, false);
            }
        }
    }

    public void h() {
        ec ec2 = this.aQ.b();
        if (ec2.a || ec2.c) {
            // empty if block
        }
        if (ec2.c || eq.e(5)) {
            // empty if block
        }
        this.aQ.c();
        de.aX.a();
        super.h();
    }

    public void a_() {
        if (dw.ac == 1) {
            int n2 = this.aR--;
            if (eq.ax[2]) {
                eq.g(2);
            } else if (eq.ax[8]) {
                ++this.aR;
                eq.g(8);
            }
            if (eq.ax[4]) {
                if (this.aZ == 0) {
                    dw.ac = 0;
                    this.aR = 0;
                } else {
                    this.aZ = 0;
                    this.a(true);
                }
                eq.g(4);
            } else if (eq.ax[6]) {
                if (this.aZ == 1) {
                    this.aZ = 0;
                    this.a(true);
                } else {
                    this.aZ = 1;
                    this.a(true);
                }
                eq.g(6);
            }
            this.aR = this.aS > 0 ? this.a(this.aR, this.aS, true) : 0;
            this.j();
            if (this.aZ == 1) {
                if (!eq.I) {
                    if (this.aR < this.aS) {
                        if (this.gU != null) {
                            this.gU = null;
                        }
                    } else if (this.gU != this.ba) {
                        this.gU = this.ba;
                        dl.g = 10;
                    }
                    if (this.gS != null) {
                        this.gS = null;
                    }
                }
                if (n2 != this.aR) {
                    this.a(false);
                    if (this.aR == this.aS) {
                        de.aX.c(0, de.aX.g);
                    } else {
                        bk bk2 = (bk)bk.j.a(this.aR);
                        de.aX.c(0, this.aR * this.aY + bk2.z.length * eq.aj - dw.V / 2);
                    }
                }
            } else if (this.aR < this.aS) {
                if (!eq.I) {
                    if (this.gU != this.bb) {
                        this.gU = this.bb;
                        dl.g = 10;
                    }
                    if (n2 != this.aR) {
                        de.aX.c(0, (this.aR + 2) * this.aY - dw.V / 2);
                    }
                }
            } else if (this.gU != this.ba && !eq.I) {
                this.gU = this.ba;
                dl.g = 10;
                if (n2 != this.aR) {
                    de.aX.c(0, de.aX.g);
                }
                if (this.gS != null) {
                    this.gS = null;
                }
            }
        }
        super.a_();
    }

    public void a(boolean bl2) {
        dl.g = 10;
        int n2 = 0;
        if (this.aZ == 0) {
            this.aS = bk.k.a() + bk.l.a();
            n2 = this.aS + (bk.k.a() > 0 ? 1 : 0) + (bk.l.a() > 0 ? 1 : 0) + 2;
        } else {
            this.aS = bk.j.a();
            if (this.aR < this.aS) {
                bk bk2 = (bk)bk.j.a(this.aR);
                n2 = this.aS + 2 + bk2.z.length;
            } else {
                n2 = this.aS + 2;
            }
        }
        this.aT = n2 * this.aY - dw.V + 5;
        if (this.aT < 0) {
            this.aT = 0;
        }
        this.aW = dw.aa * 3;
        if (bl2) {
            de.aX.a(0, this.aT, 0, 0);
        } else {
            de.aX.g = this.aT;
        }
    }

    private void a(n n2, int n3, int n4) {
        m.x.a(n2, fq.gt, n3, n4, 2, false);
    }

    public void b_() {
        int n2;
        int n3;
        if (eq.aa) {
            n3 = this.D + dw.aa + dw.ab * 3 + this.aV;
            n2 = this.E + eq.af / 5 + dw.ab;
            if (eq.c(n3, n2, this.aW, dw.aa - dw.ab + 1)) {
                if (this.aZ != 0) {
                    this.aZ = 0;
                    this.a(true);
                }
                eq.aa = false;
            } else if (eq.c(n3 + this.aW, n2, this.aW, dw.aa - dw.ab + 1)) {
                if (this.aZ != 1) {
                    this.aZ = 1;
                    this.a(true);
                }
                eq.aa = false;
            }
        }
        if (eq.aa && eq.c(this.be, this.bf - de.aX.c - 4, 96, 24)) {
            eq.aa = false;
            this.ba.a();
        }
        if (this.aS > 0) {
            if (eq.b(this.X, this.Y, dw.U, dw.V)) {
                if (this.aZ == 0) {
                    n3 = this.Y + 4 + this.aY;
                    n2 = (eq.aq - n3 + de.aX.c) / this.aY;
                    if (bk.k.a() > 0 && bk.l.a() > 0) {
                        if (n2 == bk.k.a()) {
                            n2 = -1;
                        } else if (n2 > bk.k.a()) {
                            --n2;
                        }
                    }
                    if (n2 > -1 && n2 <= this.aS) {
                        if (n2 == this.aR) {
                            if (dw.al == 0 && this.aR < this.aS) {
                                this.bb.a();
                            }
                        } else {
                            this.aR = n2;
                            this.aR = this.a(this.aR, this.aS, false);
                        }
                        eq.aa = false;
                    }
                    this.j();
                } else {
                    n3 = (eq.aq - this.Y + de.aX.c) / this.aY;
                    if (n3 < this.aR) {
                        this.aR = n3;
                    } else if (this.aR < this.aS) {
                        bk bk2 = (bk)bk.j.a(this.aR);
                        int n4 = this.Y + this.aR * this.aY + bk2.z.length * eq.aj;
                        if (n4 < eq.aq + de.aX.c) {
                            this.aR = n3 = (eq.aq + de.aX.c - n4) / this.aY + this.aR;
                            this.aR = this.a(this.aR, this.aS, false);
                            eq.aa = false;
                        }
                    }
                    this.j();
                }
            }
            if (eq.ab) {
                if (this.aT > 0 && eq.ar > this.X && eq.ar < this.X + dw.U && eq.as > this.Y && eq.as < this.Y + dw.V) {
                    if (!this.bj) {
                        this.bj = true;
                        this.bk = de.aX.c;
                    } else {
                        de.aX.e = this.bk + eq.as - eq.aq;
                        if (de.aX.e > de.aX.g) {
                            de.aX.e = de.aX.g;
                        }
                        if (de.aX.e < 0) {
                            de.aX.e = 0;
                        }
                        dl.g = 10;
                    }
                }
            } else {
                this.bj = false;
                this.bk = 0;
            }
            if (this.bh != null && dw.ac == 1 && this.aJ != null) {
                for (n3 = 0; n3 < this.bh.a(); ++n3) {
                    en en2 = (en)this.bh.a(n3);
                    en2.c();
                }
            }
        }
        super.b_();
    }

    static {
        bg = null;
    }
}

