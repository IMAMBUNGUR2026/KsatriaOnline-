/*
 * Decompiled with CFR 0.152.
 */
public class ee
extends dw {
    public static int[][] aQ;
    int aR = 22;
    int aS;
    int aT;
    en aU;
    dt aV;
    t aW;
    public static t aX;
    boolean aY = false;
    public int aZ = 21;
    int[] ba = new int[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1};
    int bb = 4;
    int bc;

    public ee(String string) {
        int n2;
        this.aZ = aw.ai.a();
        this.a = (byte)-1;
        this.Z = string;
        this.X = this.D + dw.aa + dw.ab * 3 + dw.U % 8 / 2;
        this.Y = this.E + eq.af / 5 + dw.aa;
        aQ = s.a(this.aZ, 2);
        int n3 = this.Y + dw.aa / 2 + eq.aj;
        for (n2 = 0; n2 < this.aZ; ++n2) {
            if (n2 == 0) {
                ee.aQ[n2][0] = this.X + dw.U / 2;
                ee.aQ[n2][1] = n3;
                n3 += this.aR * 2;
                continue;
            }
            ee.aQ[n2][1] = n3;
            if (n2 % 2 == 1) {
                ee.aQ[n2][0] = this.X + dw.U / 4;
                continue;
            }
            ee.aQ[n2][0] = this.X + dw.U / 4 * 3;
            n3 += this.aR * 2;
        }
        this.ak = new en(fq.ac, -1, this);
        this.aU = new en(fq.aA, 6, this);
        this.bc = dw.U / 8;
        aX = aw.ai;
        this.b();
        if (!eq.I) {
            this.gU = this.aU;
        }
        this.ba = new int[this.aZ];
        for (n2 = 0; n2 < this.aZ; ++n2) {
            this.ba[n2] = 0;
        }
        this.ba[0] = 1;
        this.ba[this.aZ - 1] = -1;
        this.ba[this.aZ - 2] = -1;
    }

    public void b() {
        dw.aC = 0;
        int n2 = aQ[this.aZ - 1][1] - this.Y + this.aR - dw.V + 5;
        de.aX.a(0, n2, 0, 0);
        this.aV = new dt(this.X, this.Y + eq.aj + 2, dw.U, dw.V - eq.aj - 2, 0, 0, de.aX.g);
        if (!eq.I) {
            this.gT = this.ak;
        }
        this.aS = eq.I ? -1 : 0;
        this.ap = null;
    }

    public void c() {
        dw.aC = 0;
        this.aS = eq.I ? -1 : 0;
        super.c();
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 6: {
                s.b("nh\u1eadn " + this.aS);
            }
        }
        super.a(n2, n3);
    }

    public void b(n n2) {
        int n3;
        m.x.a(n2, fq.av + cl.x, this.X + 2, this.Y + 3, 0, true);
        if ((!eq.t.a && eq.x == null || dw.al > 0) && dw.aC > dw.ao && this.aW != null) {
            for (n3 = 0; n3 < this.aW.a(); ++n3) {
                en en2 = (en)this.aW.a(n3);
                en2.a(n2, en2.r, en2.s);
            }
        }
        n2.a(this.X, this.Y + eq.aj + 2, dw.U, dw.V - 2 - eq.aj);
        n2.e();
        n2.b(this.X, this.Y + eq.aj + 2, dw.U, dw.V - 2 - eq.aj);
        n2.a(0, -de.aX.c);
        n3 = this.aZ;
        for (int i2 = 0; i2 < n3; ++i2) {
            this.b(n2, i2);
            n2.a(-8688548);
            n2.c(aQ[i2][0] - this.aR / 2 - 2 + 2, aQ[i2][1] - 2 + 2, 22, 22, true);
            aw aw2 = (aw)aX.a(i2);
            if (aw2 != null) {
                aw2.a(n2, aQ[i2][0] - this.aR / 2 - 2 + 13, aQ[i2][1] - 2 + 13, 22, 0, 0);
            }
            n2.a(ey.hk, aQ[i2][0] - this.aR / 2 - 2 + 2, aQ[i2][1] - 2 + 2, 0, true);
            if (i2 != this.aS || dw.ac != 1) continue;
            n2.a(ey.hs, aQ[i2][0] - this.aR / 2 - 2, aQ[i2][1] - 2, 0, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
        if ((!eq.t.a && eq.x == null || dw.al > 0) && dw.aC > dw.ao) {
            this.a(n2, false);
        }
    }

    public void b(n n2, int n3) {
        n2.a(dw.ax[6]);
        if (this.ba[n3] == 0) {
            n2.c(aQ[n3][0], aQ[n3][1] + this.aR, 1, this.bb * 2 + this.aR, true);
        } else if (this.ba[n3] == 1) {
            n2.c(aQ[n3][0], aQ[n3][1] + this.aR, 1, this.aR / 2, true);
            n2.c(aQ[n3][0] - 2 * this.bc, aQ[n3][1] + this.aR + this.aR / 2, this.bc * 4 + 1, 1, true);
            n2.c(aQ[n3][0] - 2 * this.bc, aQ[n3][1] + this.aR + this.aR / 2 + 1, 1, this.aR / 2, true);
            n2.c(aQ[n3][0] + 2 * this.bc, aQ[n3][1] + this.aR + this.aR / 2 + 1, 1, this.aR / 2, true);
        } else if (this.ba[n3] == 2) {
            n2.c(aQ[n3][0], aQ[n3][1] + this.aR, 1, this.bb / 2, true);
            n2.c(aQ[n3][0] - this.bc, aQ[n3][1] + this.aR + this.bb / 2, this.bc * 2 + 1, 1, true);
            n2.c(aQ[n3][0] - this.bc, aQ[n3][1] + this.aR + this.bb / 2 + 1, 1, this.bb / 2 + 4, true);
            n2.c(aQ[n3][0] + this.bc, aQ[n3][1] + this.aR + this.bb / 2 + 1, 1, this.bb / 2 + 4, true);
        }
    }

    public void h() {
        try {
            if (dw.ac == 1) {
                if (this.ap != null) {
                    this.ap.d();
                }
                if (dw.aC < dw.ao + 2 && ++dw.aC == dw.ao) {
                    this.g();
                }
                if (eq.I) {
                    this.aV.d();
                } else {
                    de.aX.a();
                    if (this.aN < de.aX.c + 4) {
                        this.aN = de.aX.c + 4;
                    }
                }
            } else {
                dw.aC = 0;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void a_() {
        int n2 = this.aS;
        if (eq.ax[5]) {
            System.out.println("nhan thuong " + this.aS);
            eq.o();
        }
        if (eq.ax[13]) {
            this.c();
            eq.e.a();
            eq.o();
        }
        if (eq.ax[2] || eq.ax[8] || eq.ax[4] || eq.ax[6]) {
            dl.g = 10;
            if (this.aS == -1) {
                eq.o();
                this.aS = 0;
                return;
            }
        }
        if (this.ap != null) {
            if (eq.ax[2]) {
                this.ap.h = this.ap.h > 0 ? (this.ap.h -= eq.aj) : 0;
                eq.g(2);
            } else if (eq.ax[8]) {
                this.ap.h = this.ap.h < this.ap.l ? (this.ap.h += eq.aj) : this.ap.l;
                eq.g(8);
            }
        } else if (eq.ax[2]) {
            this.aS -= 2;
            if (this.aS < 0) {
                this.aS = 0;
            }
            dl.g = 10;
            eq.g(2);
        } else if (eq.ax[8]) {
            dl.g = 10;
            this.aS += 2;
            if (this.aS > aX.a() - 1) {
                this.aS = aX.a() - 1;
            }
            eq.g(8);
        }
        if (eq.ax[4]) {
            dl.g = 10;
            --this.aS;
            if (this.aS <= 0) {
                this.aS = 0;
            }
            eq.g(4);
        } else if (eq.ax[6]) {
            dl.g = 10;
            if (this.aS < aX.a() - 1) {
                ++this.aS;
            }
            eq.g(6);
        }
        if (this.aS < 0) {
            this.aS = -1;
            return;
        }
        this.aS = this.a(this.aS, this.aZ - 1, false);
        aw aw2 = null;
        if (this.aS != n2 && this.aS >= 0 && this.aS <= aX.a() - 1) {
            this.ap = null;
            this.j();
            dw.aC = 0;
            de.aX.c(0, aQ[this.aS][1] - this.Y - dw.V / 2);
            aw2 = (aw)aX.a(this.aS);
        }
        super.a_();
    }

    public void g() {
        try {
            int n2;
            if (this.aS >= aX.a() || this.aS == -1) {
                dw.aC = 0;
                return;
            }
            this.aD = null;
            this.aE = null;
            this.aF = null;
            if (this.aS >= this.aZ || this.aS == -1) {
                dw.aC = 0;
                return;
            }
            aw aw2 = (aw)aX.a(this.aS);
            if (aw2 == null) {
                this.aD = null;
                this.aF = null;
                this.ap = null;
                return;
            }
            this.aJ = aw2.g;
            this.aD = aw2.k;
            this.aG = aw2.m;
            this.aF = null;
            this.ap = null;
            if (dw.al > 0) {
                int n3 = this.aD.length;
                if (n3 * eq.aj > dw.W - this.aT) {
                    this.ap = new dt(dw.am, dw.an, dw.al, dw.W, 0, 0, n3 * eq.aj - (dw.W - this.aT));
                } else if (eq.I) {
                    this.ap = new dt(dw.am, dw.an, dw.al, dw.W - this.aT, 0, 0, 0);
                }
                this.j();
                return;
            }
            int n4 = aQ[this.aS][0];
            this.aM = n4 - 45;
            if (this.aM < 2) {
                this.aM = 2;
            } else if (this.aM + 92 > eq.ae) {
                this.aM = eq.ae - 92;
            }
            this.aK = 130;
            int n5 = aQ[this.aS][1] - de.aX.c;
            this.aN = n5 < this.Y + dw.V / 2 ? n5 + this.aR + 2 + de.aX.c : n5 + 1 - eq.aj * (this.aD.length + 1) - this.aR / 2 + de.aX.c;
            if (this.aN - de.aX.c + (this.aD.length + 1) * eq.aj + 8 > eq.af - eq.ai) {
                this.aN = eq.af - eq.ai - ((this.aD.length + 1) * eq.aj + 8 - de.aX.c);
            }
            if (this.aN < de.aX.c) {
                this.aN = de.aX.c;
            }
            if ((n2 = this.aD.length) * eq.aj > dw.W) {
                this.ap = new dt(this.aM, this.aN, this.aK, dw.W, 0, 0, n2 * eq.aj - dw.W);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public void b_() {
        Object object;
        int n2;
        boolean bl2 = false;
        if (this.ap != null && eq.c(this.ap.e, this.ap.f, this.ap.a, this.ap.c)) {
            this.ap.b();
            bl2 = true;
        }
        if (eq.I && !bl2) {
            this.aV.b();
            de.aX.c = this.aV.i;
        }
        if (eq.b(this.X, this.Y, dw.U, dw.V) && !bl2) {
            for (n2 = 0; n2 < aQ.length; ++n2) {
                if (!eq.c(aQ[n2][0] - this.aR / 2 - 2, aQ[n2][1] - 2 - de.aX.c, this.aR + 4, this.aR + 4)) continue;
                if (n2 != this.aS) {
                    this.ap = null;
                    this.aS = n2;
                    dw.aC = 0;
                } else if (dw.al == 0) {
                    if (this.aS == -1) {
                        return;
                    }
                    object = new t("TabSkillsNew vecmenu2");
                    object = this.i();
                    if (object != null && ((t)object).a() > 0) {
                        eq.t.a((t)object, 2, fq.bX, false, null);
                    }
                }
                eq.aa = false;
                this.j();
                break;
            }
            if (dw.al == 0) {
                dw.aC = 0;
            }
            eq.aa = false;
        }
        if (this.aW != null && dw.aC > dw.ao) {
            for (n2 = 0; n2 < this.aW.a(); ++n2) {
                object = (en)this.aW.a(n2);
                ((en)object).c();
            }
        }
        super.b_();
    }

    public t i() {
        t t2 = new t("TabSkillsNew menu2");
        t2.a(this.aU);
        this.aT = (t2.a() + 1) / 2 * en.x;
        return t2;
    }

    public void j() {
        if (dw.al > 0 && eq.I && this.aS >= 0) {
            this.aW = this.i();
            this.a(this.aW);
        }
    }

    static {
        aX = new t();
    }
}

