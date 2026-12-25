/*
 * Decompiled with CFR 0.152.
 */
public class eg
extends dw {
    public static final byte aQ = 0;
    public static final byte aR = 1;
    private final int aU = 20;
    private final int aV = 30;
    private final int aW = 16;
    private int aX;
    private int aY;
    private int aZ = 12;
    private int ba = 140;
    private int bb = 6;
    private int bc = 6;
    private int bd;
    private int be = 60;
    private int bf = 0;
    private int bg;
    private int bh;
    private int bi;
    private int bj;
    private static boolean bk;
    private static boolean bl;
    private boolean bm;
    private boolean bn;
    public static boolean aS;
    private fu[] bo;
    private fu[] bp;
    private fu[] bq;
    private fu br;
    private static en bs;
    private static en bt;
    private static en bu;
    private static en bv;
    private static en bw;
    private static t bx;
    private t by = new t("TabLottery vecEffEnd");
    private t bz = new t("TabLottery vecRewardList");
    private int[] bA = new int[]{-1, -1, -1, -1};
    private fu bB;
    private fu bC;
    private fu bD;
    private fu bE;
    private float bF;
    private float bG;
    private float bH;
    private int bI;
    private int bJ;
    private static byte bK;
    private static byte bL;
    private int bM;
    private dt bN;
    public static boolean aT;

    public static void a(byte by2) {
        bK = by2;
        eg.i();
    }

    public static void b(byte by2) {
        bL = by2;
    }

    private static void i() {
        if (eq.I) {
            bx.b();
            if (bK == 0) {
                bx.a(bt);
            } else if (bk) {
                bx.a(bu);
                bx.a(bv);
            } else if (!bl) {
                bx.a(bs);
            }
        }
    }

    public eg(String string, t t2, byte by2) {
        this.Z = string;
        bk = false;
        bl = false;
        this.bm = false;
        aS = false;
        this.bn = true;
        aT = false;
        this.bg = 0;
        this.bF = 0.0f;
        this.bG = 1.0f;
        this.bH = 1.0f;
        this.bh = -1;
        this.bi = -1;
        this.bM = -1;
        bL = (byte)-1;
        this.bz = t2;
        bK = by2;
        this.a = 0;
        this.X = this.D + dw.aa + dw.ab * 3;
        this.Y = this.E + eq.af / 5 + dw.aa;
        this.aX = (dw.U - 8) / 32;
        this.aY = (dw.V - 8) / 32;
        this.bq = new fu[5];
        this.bq[0] = new fu(this.X + dw.U / 2 - 52, this.Y + dw.V / 2 - 16);
        this.bq[1] = new fu(this.X + dw.U / 2 - 32, this.Y + dw.V / 2 + 45);
        this.bq[2] = new fu(this.X + dw.U / 2 + 32, this.Y + dw.V / 2 + 45);
        this.bq[3] = new fu(this.X + dw.U / 2 + 52, this.Y + dw.V / 2 - 16);
        this.bq[4] = new fu(this.X + dw.U / 2, this.Y + dw.V / 2 - 52);
        this.bo = new fu[5];
        this.bo[0] = new fu(this.X + dw.U / 2 - 52, this.Y + dw.V / 2 - 16);
        this.bo[1] = new fu(this.X + dw.U / 2 - 32, this.Y + dw.V / 2 + 45);
        this.bo[2] = new fu(this.X + dw.U / 2 + 32, this.Y + dw.V / 2 + 45);
        this.bo[3] = new fu(this.X + dw.U / 2 + 52, this.Y + dw.V / 2 - 16);
        this.bo[4] = new fu(this.X + dw.U / 2, this.Y + dw.V / 2 - 52);
        this.bp = new fu[5];
        this.bp[0] = new fu(this.X + dw.U / 2 - 52, this.Y + dw.V / 2 - 16);
        this.bp[1] = new fu(this.X + dw.U / 2 - 32, this.Y + dw.V / 2 + 45);
        this.bp[2] = new fu(this.X + dw.U / 2 + 32, this.Y + dw.V / 2 + 45);
        this.bp[3] = new fu(this.X + dw.U / 2 + 52, this.Y + dw.V / 2 - 16);
        this.bp[4] = new fu(this.X + dw.U / 2, this.Y + dw.V / 2 - 52);
        this.br = new fu(this.X + dw.U / 2, this.Y + dw.V / 2);
        bs = new en(fq.gX, 0, this);
        bt = new en(fq.ab, 1, this);
        bu = new en(fq.ha, 2, this);
        bv = new en(fq.gY, 4, this);
        bw = new en(fq.ab, 3, this);
        this.ak = new en(fq.al, -1, this);
        if (eq.I) {
            this.ak.a = fq.ac;
        }
        if (dw.al > 0) {
            int n2 = dw.an + this.G;
            int n3 = dw.am;
            if (dw.aq) {
                bs.a(n3 + dw.al / 2, n2 - 10, dg.P, eg.bs.a);
                bt.a(n3 + dw.al / 2, n2 - 10, dg.P, eg.bt.a);
                bu.a(n3 + dw.al / 2 - 30, n2 - 10, dg.P, eg.bu.a);
                bv.a(n3 + dw.al / 2 + 30, n2 - 10, dg.P, eg.bv.a);
            } else {
                bs.a(n3 + dw.al / 2, n2 - 15, null, eg.bs.a);
                bt.a(n3 + dw.al / 2, n2 - 15, null, eg.bt.a);
                bu.a(n3 + dw.al / 2 - 42, n2 - 15, null, eg.bu.a);
                bv.a(n3 + dw.al / 2 + 42, n2 - 15, null, eg.bv.a);
            }
        } else if (eq.I) {
            bs.a(en.w / 2 + 2, eq.af - en.x / 2 - 2, null, eg.bs.a);
            bt.a(en.w / 2 + 2, eq.af - en.x / 2 - 2, null, eg.bt.a);
            bu.a(en.w / 2 + 2 - 42, eq.af - en.x / 2 - 2, null, eg.bu.a);
            bv.a(en.w / 2 + 2 + 42, eq.af - en.x / 2 - 2, null, eg.bv.a);
        }
        this.b();
    }

    public void b() {
        this.bN = new dt(this.X, this.Y, dw.U, dw.V, 0, 0, de.aX.g);
        eg.i();
        if (!eq.I) {
            this.gU = bt;
            this.gT = this.ak;
        }
        this.by.b();
        this.ar = p.c("/interface/rebuild.img");
    }

    public void b(n n2) {
        if (bK == 0) {
            this.a(n2);
        } else if (bK == 1) {
            this.c(n2);
            m.s.a(n2, fq.hs, this.X + 5, this.Y + 5, 0, false);
        }
    }

    private void a(n n2) {
        try {
            Object object;
            int n3;
            eq.a(n2);
            n2.a(this.X - dw.ab, this.Y, dw.U + dw.ab * 2, dw.V - dw.ab / 2 + 1);
            n2.e();
            n2.b(this.X - dw.ab, this.Y, dw.U + dw.ab * 2, dw.V - dw.ab / 2 + 1);
            n2.a(-de.aX.b, -de.aX.c);
            for (n3 = 0; n3 < this.bz.a(); ++n3) {
                object = (aw)this.bz.a(n3);
                if (object == null) continue;
                if (((aw)object).u == 7) {
                    bg bg2 = aw.c(((aw)object).V);
                    if (bg2 != null) {
                        ((aw)object).a(bg2.g, bg2.t, 7, bg2.q, bg2.Z, bg2.h, (short)bg2.Y, bg2.B, (short)1, bg2.y, bg2.z);
                        ((aw)object).a(n2, this.X + dw.aa / 2 + n3 % this.bb * dw.aa, this.Y + dw.aa / 2 + n3 / this.bb * dw.aa, dw.aa, 0, 0);
                        if (((aw)object).p <= 0) continue;
                        n2.a(ey.hh, 0, 0, dw.aa - 1, dw.aa - 1, 0, this.X + dw.aa / 2 + n3 % this.bb * dw.aa, this.Y + dw.aa / 2 + n3 / this.bb * dw.aa, 3, true);
                        continue;
                    }
                    aw.d(((aw)object).V);
                    continue;
                }
                ((aw)object).a(n2, this.X + dw.aa / 2 + n3 % this.bb * dw.aa, this.Y + dw.aa / 2 + n3 / this.bb * dw.aa, dw.aa, 0, 0);
                if (((aw)object).p <= 0) continue;
                n2.a(ey.hh, 0, 0, dw.aa - 1, dw.aa - 1, 0, this.X + dw.aa / 2 + n3 % this.bb * dw.aa, this.Y + dw.aa / 2 + n3 / this.bb * dw.aa, 3, true);
            }
            n2.a(dw.ax[1]);
            n2.b(this.X, this.Y, dw.U, dw.aa * this.bc, true);
            for (n3 = 0; n3 < this.bb / 2; ++n3) {
                n2.b(this.X + dw.aa + n3 * dw.aa * 2, this.Y, (int)dw.aa, dw.aa * this.bc, true);
            }
            for (n3 = 0; n3 < this.bc / 2; ++n3) {
                n2.b(this.X, this.Y + dw.aa + n3 * dw.aa * 2, dw.U, (int)dw.aa, true);
            }
            if (this.bj > -1 && dw.ac == 1) {
                n2.a(dw.ax[2]);
                n2.b(this.X + this.bj % this.bb * dw.aa + 1, this.Y + this.bj / this.bb * dw.aa + 1, dw.aa - 2, dw.aa - 2, true);
                n2.a(dw.ax[3]);
                n2.b(this.X + this.bj % this.bb * dw.aa, this.Y + this.bj / this.bb * dw.aa, (int)dw.aa, (int)dw.aa, true);
            }
            n.a(n2);
            n2.d();
            n2.c();
            if (!eq.t.a && eq.x == null && eq.y == null && dw.ac == 1 && dw.aC > dw.ao) {
                this.a(n2, false);
                if (bx != null) {
                    for (n3 = 0; n3 < bx.a(); ++n3) {
                        object = (en)bx.a(n3);
                        ((en)object).a(n2, ((en)object).r, ((en)object).s);
                    }
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    private void c(n n2) {
        try {
            Object object;
            int n3;
            n2.c(this.X + 2, this.Y + 2, dw.U - 4, dw.V - 4, true);
            if (eq.J) {
                dw.a(n2, this.X + 4, this.Y + 4, dw.U - 8, dw.V - 8, 4);
            } else {
                this.d(n2);
            }
            n2.a(this.ar, this.X + dw.U / 2 - 54, this.Y + dw.V / 2 - 52, 0, true);
            n2.a(this.ar, 0, 0, 54, 105, 2, this.X + dw.U / 2, this.Y + dw.V / 2 - 52, 0, true);
            aw aw2 = (aw)this.bz.a(this.bj);
            if (aS || aw2 != null) {
                // empty if block
            }
            for (n3 = 0; n3 < this.bp.length; ++n3) {
                if (this.bM == -1) {
                    n2.a(ey.hp, (int)this.bp[n3].a, (int)this.bp[n3].b, 3, true);
                } else if (aT) {
                    if (bL == n3) {
                        n2.a(ey.hk, (int)this.bq[n3].a, (int)this.bq[n3].b, 3, true);
                        aw2.a(n2, (int)this.bq[n3].a, (int)this.bq[n3].b, 20, 0, 0);
                    } else {
                        n2.a(ey.hp, (int)this.bq[n3].a, (int)this.bq[n3].b, 3, true);
                    }
                } else if (bL == n3) {
                    n2.a(ey.hk, (int)this.bq[n3].a, (int)this.bq[n3].b, 3, true);
                    aw2.a(n2, (int)this.bq[n3].a, (int)this.bq[n3].b, 20, 0, 0);
                } else {
                    if (this.bM == n3) continue;
                    n2.a(ey.hp, (int)this.bq[n3].a, (int)this.bq[n3].b, 3, true);
                }
                if (eq.I || !this.bm || this.bi <= -1) continue;
                if (bi.cB == 0) {
                    bi.cB = p.a(bi.dy.a);
                    bi.cC = p.b(bi.dy.a) / 10;
                }
                n2.a(bi.dy, 0, 0, bi.cB, bi.cC, 0, (int)this.bq[this.bi].a, (int)this.bq[this.bi].b - eq.at % 5 - 10, 3, true);
            }
            for (n3 = 0; n3 < this.by.a(); ++n3) {
                object = (ae)this.by.a(n3);
                ((ae)object).a(n2);
            }
            if (!(eq.t.a || eq.x != null || eq.y != null || dw.ac != 1 && dw.al <= 0 || bx == null)) {
                for (n3 = 0; n3 < bx.a(); ++n3) {
                    object = (en)bx.a(n3);
                    ((en)object).a(n2, ((en)object).r, ((en)object).s);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void d(n n2) {
        for (int i2 = 0; i2 <= this.aX; ++i2) {
            for (int i3 = 0; i3 <= this.aY; ++i3) {
                this.aZ = 12;
                if (i3 == 0) {
                    this.aZ = 12;
                }
                if (i2 == this.aX) {
                    if (i3 == this.aY) {
                        n2.a(dw.af[this.aZ], this.X + 4 + (dw.U - 8) - 32, this.Y + 4 + dw.V - 8 - 32, 0, true);
                        continue;
                    }
                    n2.a(dw.af[this.aZ], this.X + 4 + (dw.U - 8) - 32, this.Y + 4 + i3 * 32, 0, true);
                    continue;
                }
                if (i3 == this.aY) {
                    n2.a(dw.af[this.aZ], this.X + 4 + i2 * 32, this.Y + 4 + dw.V - 8 - 32, 0, true);
                    continue;
                }
                n2.a(dw.af[this.aZ], this.X + 4 + i2 * 32, this.Y + 4 + i3 * 32, 0, true);
            }
        }
    }

    public void h() {
        try {
            if (bK == 0) {
                if (dw.ac == 1) {
                    if (this.ap != null) {
                        this.ap.d();
                    }
                    if (eq.I) {
                        this.bN.d();
                    } else {
                        de.aX.a();
                    }
                    t t2 = this.bz;
                    if (t2.a() == 0) {
                        dw.ac = 0;
                        return;
                    }
                    this.a(t2, this.bj);
                } else {
                    dw.aC = 0;
                }
            } else if (bK == 1) {
                for (int i2 = 0; i2 < this.by.a(); ++i2) {
                    ae ae2 = (ae)this.by.a(i2);
                    ae2.d();
                    if (!ae2.dt) continue;
                    this.by.d(ae2);
                }
                if (this.bh > -1) {
                    z z2 = new z(34, (int)this.bq[this.bh].a, (int)this.bq[this.bh].b);
                    this.by.a(z2);
                    gq.a().d((byte)2, (byte)this.bh);
                    this.bM = this.bh;
                    this.bh = -1;
                    this.bm = false;
                    bk = true;
                    eg.i();
                }
                if (!aS) {
                    fu fu2 = fu.b(this.br, this.bo[bL]);
                    fu2.b();
                    this.bH += 0.5f;
                    this.br.a(fu2.a * this.bH, fu2.b * this.bH);
                    if (this.a(this.br, this.bo[bL])) {
                        bL = (byte)-1;
                        aS = true;
                    }
                }
                if (this.bg >= 30) {
                    bl = false;
                }
                if (bl) {
                    eq.aa = false;
                    this.bn = true;
                    this.bm = true;
                    if (this.bn) {
                        int n2 = 0;
                        int n3 = 2;
                        if (this.bg > 16) {
                            n2 = ez.d(0, 2);
                        }
                        n3 = n2 == 0 ? 2 : 4;
                        int n4 = 0;
                        while (n4 < n3) {
                            boolean bl2 = false;
                            int n5 = ez.d(0, 5);
                            for (int i3 = 0; i3 < this.bA.length; ++i3) {
                                if (n5 != this.bA[i3]) continue;
                                bl2 = true;
                            }
                            if (bl2) continue;
                            this.bA[n4] = n5;
                            ++n4;
                        }
                        this.bB = fu.b(this.bp[this.bA[0]], this.bp[this.bA[1]]);
                        this.bC = fu.b(this.bp[this.bA[1]], this.bp[this.bA[0]]);
                        this.bB.b();
                        this.bC.b();
                        if (this.bA[2] > -1 && this.bA[3] > -1) {
                            this.bD = fu.b(this.bp[this.bA[2]], this.bp[this.bA[3]]);
                            this.bE = fu.b(this.bp[this.bA[3]], this.bp[this.bA[2]]);
                            this.bD.b();
                            this.bE.b();
                        }
                        this.bn = false;
                        this.bF = this.bg < 16 ? (float)this.bg : 16.0f;
                    } else {
                        if (this.bF < 16.0f) {
                            this.bF += this.bG;
                        }
                        this.bp[this.bA[0]].a(this.bB.a * this.bF, this.bB.b * this.bF);
                        this.bp[this.bA[1]].a(this.bC.a * this.bF, this.bC.b * this.bF);
                        if (this.bA[2] > -1 && this.bA[3] > -1) {
                            this.bp[this.bA[2]].a(this.bD.a * this.bF, this.bD.b * this.bF);
                            this.bp[this.bA[3]].a(this.bE.a * this.bF, this.bE.b * this.bF);
                        }
                        if (this.a(this.bp[this.bA[0]], this.bo[this.bA[1]])) {
                            this.bp[this.bA[0]].a(this.bo[this.bA[1]]);
                            this.bp[this.bA[1]].a(this.bo[this.bA[0]]);
                            this.bo[this.bA[0]].a(this.bp[this.bA[0]]);
                            this.bo[this.bA[1]].a(this.bp[this.bA[1]]);
                            if (this.bA[2] > -1 && this.bA[3] > -1) {
                                this.bp[this.bA[2]].a(this.bo[this.bA[3]]);
                                this.bp[this.bA[3]].a(this.bo[this.bA[2]]);
                                this.bo[this.bA[2]].a(this.bp[this.bA[2]]);
                                this.bo[this.bA[3]].a(this.bp[this.bA[3]]);
                            }
                            if (this.bg == 29) {
                                this.bm = true;
                                this.bi = 0;
                                if (!eq.I) {
                                    this.gU = bw;
                                }
                            }
                            this.bn = true;
                            ++this.bg;
                            for (int i4 = 0; i4 < this.bA.length; ++i4) {
                                this.bA[i4] = -1;
                            }
                        }
                    }
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void a(t t2, int n2) {
        if (dw.aC < dw.ao + 2 && ++dw.aC == dw.ao) {
            this.g();
        }
        if (this.aD == null && n2 >= 0 && n2 < t2.a()) {
            aw aw2 = (aw)t2.a(n2);
            if (aw2.u != 5) {
                if (aw2.k == null) {
                    if (aw2.o % 100 == 3) {
                        if (this.a == 0) {
                            gq.a().a((byte)0, (byte)aw2.V);
                        }
                        ++aw2.o;
                    } else {
                        ++aw2.o;
                    }
                } else {
                    this.aD = aw2.k;
                    this.aG = aw2.m;
                    this.a(aw2);
                }
            }
        }
    }

    public void a(aw aw2) {
        int n2 = 0;
        if (de.aX.c > 0) {
            n2 = de.aX.c / dw.aa;
        }
        int n3 = 1;
        this.aD = aw2.k;
        this.aG = aw2.m;
        if (aw2.k != null) {
            n3 += this.aD.length;
        }
        if (aw2.l != null) {
            n3 += aw2.l.length;
        }
        if (this.bj / this.bb < this.bd / 2 + n2) {
            this.aN = this.Y + (this.bj / this.bb + 1) * dw.aa + 2;
            if (this.aN - de.aX.c + (n3 + 1) * eq.aj > eq.af - (eq.ai - 5)) {
                this.aN = eq.af - (eq.ai - 5) - ((n3 + 1) * eq.aj - de.aX.c);
            }
        } else {
            this.aN = this.Y + this.bj / this.bb * dw.aa - 7 - n3 * eq.aj - de.aX.c;
            if (this.aN - de.aX.c < 6) {
                this.aN = 6 + de.aX.c;
            }
        }
        if ((n3 + 1) * eq.aj > dw.W - this.bf) {
            this.ap = new dt(this.aM, this.aN, this.aK, dw.W, 0, 0, (n3 + 1) * eq.aj - (dw.W - this.bf));
        }
    }

    public void g() {
        t t2 = this.bz;
        this.aD = null;
        this.aE = null;
        this.aF = null;
        if (this.bj >= t2.a() || this.bj < 0) {
            if (this.bj > t2.a() - 1) {
                this.bj = t2.a() - 1;
            }
            dw.aC = 0;
            return;
        }
        aw aw2 = (aw)t2.a(this.bj);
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
        this.aJ = aw2.g;
        this.aL = aw2.U;
        if (aw2.u == 3 || this.a == 8) {
            this.aF = aw2.l;
            this.aI = aw2.n;
        }
        this.ap = null;
        if (dw.al > 0) {
            int n2 = 1;
            this.aD = aw2.k;
            this.aG = aw2.m;
            if (aw2.k != null) {
                n2 += this.aD.length;
            }
            if (aw2.l != null) {
                n2 += aw2.l.length;
            }
            if (n2 * eq.aj > dw.W) {
                this.ap = new dt(dw.am, dw.an, dw.al, dw.W, 0, 0, n2 * eq.aj - dw.W);
            } else if (eq.I) {
                this.ap = new dt(dw.am, dw.an, dw.al, dw.W, 0, 0, 0);
            }
            return;
        }
        this.aK = aw2.s;
        this.a(aw2);
        this.aM = this.bj % this.bb < 2 ? this.X + dw.aa / 2 + this.bj % this.bb * dw.aa : (this.bj % this.bb < 5 ? this.X + dw.aa / 2 + this.bj % this.bb * dw.aa - this.aK / 2 : this.X + dw.aa / 2 + this.bj % this.bb * dw.aa - this.aK);
    }

    public void c() {
        dw.ac = 0;
        super.c();
    }

    private boolean a(fu fu2, fu fu3) {
        float f2 = fu.a(fu2, fu3);
        return f2 < 20.0f;
    }

    public void a_() {
        t t2 = this.bz;
        if (dw.ac == 1) {
            int n2 = this.bj;
            boolean bl2 = false;
            if (bK == 1) {
                if (this.bm) {
                    if (eq.ax[4]) {
                        --this.bi;
                        if (this.bi < 0) {
                            this.bi = 4;
                        }
                        eq.g(4);
                    } else if (eq.ax[6]) {
                        ++this.bi;
                        if (this.bi > 4) {
                            this.bi = 0;
                        }
                        eq.g(6);
                    }
                }
            } else {
                if (this.ap != null) {
                    if (eq.ax[2]) {
                        this.ap.h = this.ap.h > 0 ? (this.ap.h -= eq.aj) : 0;
                        eq.g(2);
                    } else if (eq.ax[8]) {
                        this.ap.h = this.ap.h < this.ap.l ? (this.ap.h += eq.aj) : this.ap.l;
                        eq.g(8);
                    }
                } else if (eq.ax[2]) {
                    this.bj -= this.bb;
                    eq.g(2);
                    bl2 = true;
                } else if (eq.ax[8]) {
                    this.bj += this.bb;
                    eq.g(8);
                    bl2 = true;
                }
                if (eq.ax[4]) {
                    if (this.bj % this.bb == 0) {
                        dw.ac = 0;
                    } else {
                        --this.bj;
                    }
                    eq.g(4);
                    bl2 = true;
                } else if (eq.ax[6]) {
                    ++this.bj;
                    eq.g(6);
                    bl2 = true;
                }
                if (bl2) {
                    this.ap = null;
                    this.bj = this.a(this.bj, t2.a() - 1, false);
                    if (eq.I || this.a == 0 || this.a == 9) {
                        // empty if block
                    }
                    dl.g = 10;
                }
                if (n2 != this.bj) {
                    de.aX.c(0, (this.bj / this.bb - 1) * dw.aa);
                    dw.aC = 0;
                }
            }
        }
        super.a_();
    }

    public void b_() {
        int n2;
        int n3;
        if (bK == 1) {
            n3 = p.a(ey.hp.a);
            n2 = p.b(ey.hp.a);
            if (this.bm) {
                for (int i2 = 0; i2 < this.bo.length; ++i2) {
                    if (!eq.b((int)this.bq[i2].a - n3 / 2, (int)this.bq[i2].b - n2 / 2, n3, n2)) continue;
                    this.bh = i2;
                    eq.aa = false;
                    break;
                }
            }
        } else if (bK == 0) {
            n3 = 0;
            if (this.ap != null && eq.c(this.ap.e, this.ap.f, this.ap.a, this.ap.c)) {
                this.ap.b();
                n3 = 1;
            }
            if (eq.I && n3 == 0) {
                this.bN.b();
                de.aX.c = this.bN.i;
            }
            if (eq.b(this.X, this.Y, this.bb * dw.aa, dw.V - dw.ab / 2) && n3 == 0) {
                n2 = (eq.ap - this.X) / dw.aa + (eq.aq - this.Y + de.aX.c) / dw.aa * this.bb;
                if (n2 >= 0 && n2 < this.bz.a()) {
                    eq.aa = false;
                    dw.aC = 0;
                    this.bj = n2;
                    if (dw.ac != 1) {
                        dw.ac = 1;
                    }
                } else {
                    dw.aC = 0;
                    this.bj = -1;
                }
            }
        }
        if (!(bx == null || eq.t.a || eq.x != null || eq.y != null || dw.ac != 1 && dw.al <= 0)) {
            for (n3 = 0; n3 < bx.a(); ++n3) {
                en en2 = (en)bx.a(n3);
                en2.c();
            }
        }
        super.b_();
    }

    public void b(int n2, int n3) {
        super.b(n2, n3);
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (bk) {
                    eq.e.a();
                    break;
                }
                this.c();
                break;
            }
            case 0: {
                if (bl || this.bm) {
                    return;
                }
                bl = true;
                this.bg = 0;
                this.bF = 0.0f;
                if (!eq.I) {
                    this.gU = null;
                    this.gT = null;
                    this.gS = null;
                }
                eg.i();
                break;
            }
            case 1: {
                if (bk) break;
                gq.a().d((byte)1, (byte)this.bj);
                if (eq.I) break;
                this.gU = bs;
                this.gT = null;
                this.gS = null;
                break;
            }
            case 2: {
                gq.a().d((byte)0, (byte)0);
                break;
            }
            case 3: {
                this.bh = this.bi;
                if (eq.I) break;
                this.gU = bv;
                this.gS = bu;
                this.ak.a = fq.ac;
                this.gT = this.ak;
                break;
            }
            case 4: {
                gq.a().d((byte)1, (byte)this.bj);
                if (!eq.I) {
                    this.gU = bs;
                    this.gT = null;
                    this.gS = null;
                }
                bk = false;
                bl = false;
                this.bm = false;
                this.bn = true;
                aT = false;
                this.bg = 0;
                this.bh = -1;
                this.bi = -1;
                this.bM = -1;
                bL = (byte)-1;
                this.bH = 1.0f;
                this.br = new fu(this.X + dw.U / 2, this.Y + dw.V / 2);
            }
        }
        super.a(n2, n3);
    }

    static {
        bx = new t("TabLottery vecListCmd");
    }
}

