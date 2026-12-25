/*
 * Decompiled with CFR 0.152.
 */
public class ek
extends dw {
    byte aQ = 0;
    public static byte aR = 0;
    public static byte aS = 1;
    public static byte aT = (byte)2;
    public static byte aU = (byte)3;
    public static byte aV = (byte)4;
    public static byte aW = (byte)5;
    public static byte aX = (byte)6;
    public static byte aY = 0;
    public static byte aZ = 1;
    public static byte ba = (byte)2;
    public static String[] bb = new String[]{"", "", "", "", ""};
    public static byte[] bc = new byte[]{0, 0, 0, 0, 0};
    int bd;
    int be;
    int bf = 12;
    int bg = 140;
    int[][] bh;
    public static String[] bi;
    int bj;
    int bk;
    public static dp[] bl;
    public static bg bm;
    public static bg bn;
    public static bg bo;
    public static bg bp;
    public static int[] bq;
    public static short[] br;
    public static int[] bs;
    public static dp[] bt;
    public static int bu;
    public static int bv;
    public static String bw;
    public static int bx;
    public static short by;
    public static short bz;
    public static String bA;
    public static String bB;
    public static byte bC;
    public static byte bD;
    public static boolean bE;
    public static boolean bF;
    en bG;
    en bH;
    en bI;
    en bJ;
    en bK;
    en bL;
    en bM;
    public static t bN;
    public static String bO;
    t bP = new t("TabRebuildItem vecListCmd");
    public static t bQ;
    public static boolean bR;
    public byte bS;
    public static boolean bT;
    eb bU = new eb();
    public boolean bV = false;
    public static aw bW;
    int bX;
    long bY;
    public static byte bZ;

    public ek(String string, byte by2) {
        bT = false;
        this.as = false;
        this.ar = null;
        this.aQ = by2;
        this.a = (byte)10;
        this.Z = string;
        this.X = this.D + dw.aa + dw.ab * 3;
        this.Y = this.E + eq.af / 5 + dw.aa;
        this.bd = (dw.U - 8) / 32;
        this.be = (dw.V - 8) / 32;
        if (dw.al > 0) {
            this.bg = dw.al;
            this.bj = dw.am;
            this.bk = dw.an + dw.aa / 2;
        } else {
            this.bj = this.X + dw.U / 2 - this.bg / 2;
            this.bk = this.Y + 4;
            if (this.bk > eq.af - eq.ai - 150 - eq.ai) {
                this.bk = eq.af - eq.ai - 150 - eq.ai;
            }
        }
        if (eq.K) {
            this.bk = eq.af - eq.ai - 150 - eq.ai;
        }
        this.ak = new en(fq.al, -1, this);
        this.bH = new en(fq.ch, 1, this);
        if (eq.I) {
            this.ak.a = fq.ac;
        }
        if (this.aQ == aR || this.aQ == aU || this.aQ == aW || this.aQ == aV || this.aQ == aX) {
            this.bh = s.a(6, 2);
            this.bh[4][0] = this.X + dw.U / 2;
            this.bh[4][1] = this.Y + dw.V / 2 - 52;
            this.bh[2][0] = this.X + dw.U / 2 + 52;
            this.bh[2][1] = this.Y + dw.V / 2 - 16;
            this.bh[1][0] = this.X + dw.U / 2 + 32;
            this.bh[1][1] = this.Y + dw.V / 2 + 45;
            this.bh[3][0] = this.X + dw.U / 2 - 32;
            this.bh[3][1] = this.Y + dw.V / 2 + 45;
            this.bh[0][0] = this.X + dw.U / 2 - 52;
            this.bh[0][1] = this.Y + dw.V / 2 - 16;
            this.bh[5][0] = this.X + dw.U / 2;
            this.bh[5][1] = this.Y + dw.V / 2;
            bE = false;
            this.gT = null;
            bF = false;
            this.bG = new en(fq.fa, 0, this);
            this.bM = new en(fq.i, 9, this);
            if (dw.al > 0) {
                int n2 = dw.an + this.G;
                int n3 = dw.am;
                if (dw.aq) {
                    this.bG.a(n3 + dw.al / 2, n2 - 10, dg.P, this.bG.a);
                    this.bM.a(n3 + dw.al / 2, n2 - 10, dg.P, this.bM.a);
                } else {
                    this.bG.a(n3 + dw.al / 2, n2 - 15, null, this.bG.a);
                    this.bM.a(n3 + dw.al / 2, n2 - 15, null, this.bM.a);
                }
            } else if (eq.I) {
                this.bG.a(en.w / 2 + 2, eq.af - en.x / 2 - 2, null, this.bG.a);
                this.bM.a(en.w / 2 + 2, eq.af - en.x / 2 - 2, null, this.bM.a);
                this.bH.a(eq.ae - en.w / 2 - 2, eq.af - en.x / 2 - 2, null, this.bH.a);
            }
        } else if (this.aQ == aS) {
            this.bh = s.a(2, 2);
            this.bh[1][0] = this.X + dw.U / 2 + 52;
            this.bh[1][1] = this.Y + dw.V / 2 - 16;
            this.bh[0][0] = this.X + dw.U / 2 - 52;
            this.bh[0][1] = this.Y + dw.V / 2 - 16;
            this.bJ = new en(fq.gi, 3, this);
            if (dw.al > 0) {
                int n4 = dw.an + this.G;
                int n5 = dw.am;
                if (dw.aq) {
                    this.bJ.a(n5 + dw.al / 2, n4 - 10, dg.P, this.bJ.a);
                } else {
                    this.bJ.a(n5 + dw.al / 2, n4 - 15, null, this.bJ.a);
                }
            } else if (eq.I) {
                this.bJ.a(en.w / 2 + 2, eq.af - en.x / 2 - 2, null, this.bJ.a);
                this.bH.a(eq.ae - en.w / 2 - 2, eq.af - en.x / 2 - 2, null, this.bH.a);
            }
        } else if (this.aQ == aT) {
            this.bh = s.a(7, 2);
            this.bh[1][0] = this.X + dw.U / 2;
            this.bh[1][1] = this.Y + dw.V / 2 - 52;
            this.bh[5][0] = this.X + dw.U / 2 + 46;
            this.bh[5][1] = this.Y + dw.V / 2 - 26;
            this.bh[2][0] = this.X + dw.U / 2 + 46;
            this.bh[2][1] = this.Y + dw.V / 2 + 26;
            this.bh[4][0] = this.X + dw.U / 2;
            this.bh[4][1] = this.Y + dw.V / 2 + 52;
            this.bh[0][0] = this.X + dw.U / 2 - 46;
            this.bh[0][1] = this.Y + dw.V / 2 + 26;
            this.bh[3][0] = this.X + dw.U / 2 - 46;
            this.bh[3][1] = this.Y + dw.V / 2 - 26;
            this.bh[6][0] = this.X + dw.U / 2;
            this.bh[6][1] = this.Y + dw.V / 2;
            this.bK = new en(fq.gy, 4, this);
            if (dw.al > 0) {
                int n6 = dw.an + this.G;
                int n7 = dw.am;
                if (dw.aq) {
                    this.bK.a(n7 + dw.al / 2, n6 - 10, dg.P, this.bK.a);
                } else {
                    this.bK.a(n7 + dw.al / 2, n6 - 15, null, this.bK.a);
                }
            } else if (eq.I) {
                this.bK.a(en.w / 2 + 2, eq.af - en.x / 2 - 2, null, this.bK.a);
                this.bH.a(eq.ae - en.w / 2 - 2, eq.af - en.x / 2 - 2, null, this.bH.a);
            }
        }
        this.b();
        if (this.aQ == aW || this.aQ == aV || this.aQ == aU || this.aQ == aR || this.aQ == aS || this.aQ == aX) {
            this.ar = p.c("/interface/rebuild.img");
        } else if (this.aQ == aT) {
            this.ar = p.c("/interface/rebuild2.img");
        }
    }

    public void g() {
        this.aD = null;
        this.aE = null;
        this.aF = null;
        if (bm != null && ek.bm.g != null) {
            this.aJ = ek.bm.g;
        }
        this.ap = null;
        if (bm != null) {
            int n2 = 1;
            this.aD = ek.bm.k;
            this.aO = ek.bm.M;
            this.aF = ek.bm.l;
            this.aI = ek.bm.n;
            this.aG = ek.bm.m;
            this.aL = ek.bm.U;
            if (ek.bm.k != null) {
                n2 += this.aD.length;
            }
            if (ek.bm.l != null) {
                n2 += ek.bm.l.length;
            }
            if (n2 * eq.aj > dw.W - 30) {
                this.ap = new dt(dw.am, dw.an, dw.al, dw.W, 0, 0, n2 * eq.aj - (dw.W - 30));
            } else if (eq.I) {
                this.ap = new dt(dw.am, dw.an, dw.al, dw.W, 0, 0, 0);
            }
            return;
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: 
            case 9: {
                if (n2 == 9) {
                    bT = true;
                }
                if (this.aQ == aX) {
                    if (this.aw && bm != null) {
                        gq.a().c((byte)4, (short)ek.bm.V, (byte)ek.bm.u);
                        bQ.b();
                        return;
                    }
                    if (this.av) {
                        gq.a().o((byte)3);
                        bQ.b();
                        break;
                    }
                    if (bQ.a() > 0) {
                        bg bg2 = (bg)bQ.a(0);
                        if (bg2 == null) break;
                        gq.a().c((byte)2, (short)bg2.V, (byte)bg2.u);
                        bQ.b();
                        break;
                    }
                    eq.a(fq.v);
                    break;
                }
                if (this.aQ == aW) {
                    int n4 = -1;
                    if (bm != null && bQ.a() > 0) {
                        bg bg3 = (bg)bQ.a(0);
                        if (bg3 != null) {
                            n4 = bg3.V;
                        }
                        gq.a().a(ba, ek.bm.V, n4, -1, -1);
                        break;
                    }
                    eq.a(fq.J);
                    break;
                }
                if (this.aQ == aV) {
                    if (bQ.a() > 0) {
                        bg bg4 = (bg)bQ.a(0);
                        if (bg4 == null) break;
                        gq.a().a(aZ, bg4.V, -1, -1, -1);
                        break;
                    }
                    eq.a(fq.M);
                    break;
                }
                if (this.aQ == aU) {
                    if (bm != null && bQ.a() > 0) {
                        int[] nArray = new int[]{-1, -1, -1};
                        for (int i2 = 0; i2 < bQ.a(); ++i2) {
                            bg bg5 = (bg)bQ.a(i2);
                            if (bg5 == null) continue;
                            nArray[i2] = bg5.V;
                        }
                        gq.a().a(aY, ek.bm.V, nArray[0], nArray[1], nArray[2]);
                        break;
                    }
                    eq.a(fq.Q);
                    break;
                }
                if (bm == null) break;
                String string = "";
                int n5 = 0;
                t t2 = new t("TabRebuildItem menu");
                if (ek.bl[ek.bm.A].e != 0) {
                    t2.a(new en(fq.cl, 2, 0, (ey)this));
                    string = fq.ff + bg.a((long)ek.bl[ek.bm.A].e) + " " + fq.cl + "?";
                    ++n5;
                }
                if (ek.bl[ek.bm.A].f != 0) {
                    t2.a(new en(fq.cm, 2, 1, (ey)this));
                    string = fq.ff + ek.bl[ek.bm.A].f + " " + fq.cm + "?";
                    ++n5;
                }
                if (n5 == 2) {
                    string = fq.fb + bg.a((long)ek.bl[ek.bm.A].e) + " " + fq.cl + fq.fc + ek.bl[ek.bm.A].f + " " + fq.cm + "?";
                }
                eq.t.a(t2, string, fm.H, (byte)2, false, 0);
                break;
            }
            case 1: {
                if (dw.al != 0) break;
                bF = bm != null && (this.aQ == aR || this.aQ == aU) || bn != null && bo != null && this.aQ == aS || this.aQ == aT && bt != null || this.aQ == aX ? !bF : false;
                if (bF) {
                    if (!eq.I) {
                        this.bH.a = fq.ac;
                        break;
                    }
                    this.bH.a(this.bj + this.bg - 12, this.bk + 10, dg.N, "");
                    break;
                }
                if (!eq.I) {
                    this.bH.a = fq.ch;
                    break;
                }
                this.bH.a = fq.ch;
                this.bH.a(eq.ae - en.w / 2, eq.af - en.x / 2, null, this.bH.a);
                break;
            }
            case 2: {
                if (bm == null) break;
                eq.t.k();
                gq.a().b((byte)2, (short)0, (byte)n3);
                if (dw.al == 0) {
                    bF = false;
                    if (!eq.I) {
                        this.bH.a = fq.ch;
                    } else {
                        this.bH.a = fq.ch;
                        this.bH.a(eq.ae - en.w / 2, eq.af - en.x / 2, null, this.bH.a);
                    }
                }
                eq.a(fq.aQ, new en(fq.ac, -1));
                break;
            }
            case 3: {
                if (bo == null || bn == null) break;
                gq.a().b((byte)1, (short)0);
                eq.a(fq.aQ, new en(fq.ac, -1));
                break;
            }
            case 4: {
                t t3 = new t("TabRebuildItem menu2");
                String string = "";
                if (bp == null) {
                    string = fq.gw + this.Z + "? " + fq.gh + ": " + bg.a((long)bu) + " " + fq.cl + ", " + fq.cc + by + ", " + fq.gu + dg.a(bv) + ".";
                    t3.a(new en(fq.gv, 5, 0, (ey)this));
                } else {
                    string = fq.gE + bw + "? " + fq.gh + ": " + bg.a((long)bu) + " " + fq.cl + ", " + fq.cc + by + ", " + fq.gu + dg.a(bv) + ".";
                    t3.a(new en(fq.gy, 6, 0, (ey)this));
                }
                eq.t.a(t3, string, fm.H, (byte)2, false, 0);
                break;
            }
            case 5: {
                eq.t.k();
                gq.a().a((byte)1, bx, (short)0);
                break;
            }
            case 6: {
                eq.t.k();
                if (bp == null) break;
                gq.a().a((byte)3, bx, (short)ek.bp.V);
                break;
            }
            case 7: {
                eq.t.k();
                gq.a().b((byte)5, (short)ek.bm.V, (byte)ek.bm.u);
                if (dw.al == 0) {
                    bF = false;
                    if (!eq.I) {
                        this.bH.a = fq.ch;
                    } else {
                        this.bH.a = fq.ch;
                        this.bH.a(eq.ae - en.w / 2, eq.af - en.x / 2, null, this.bH.a);
                    }
                }
                eq.a(fq.aQ, new en(fq.ac, -1));
            }
        }
        super.a(n2, n3);
    }

    public void b() {
        this.bH.a = fq.ch;
        if (this.aQ == aR || this.aQ == aU || this.aQ == aV || this.aQ == aW || this.aQ == aX) {
            this.p();
        } else if (this.aQ == aS) {
            this.o();
        } else if (this.aQ == aT) {
            this.q();
        }
    }

    private void o() {
        dw.aC = 0;
        if (dw.al > 0) {
            bF = true;
        }
        if (!eq.I) {
            if (bn != null && bo != null && !bR) {
                this.gS = this.bH;
                this.gU = this.bJ;
            }
            this.gT = this.ak;
        } else {
            this.bP.b();
            if (!bR && bn != null && bo != null) {
                if (dw.al > 0) {
                    this.bP.a(this.bJ);
                } else {
                    this.bP.a(this.bH);
                    this.bP.a(this.bJ);
                }
            }
        }
        this.ap = null;
        bN.b();
        bC = 0;
        bD = (byte)-1;
        if (bR) {
            bo = null;
            bn = null;
            bR = false;
        }
        if (bn == null && bo == null) {
            eq.t.a(null, fq.gl, fm.H, (byte)2, false, 0);
        }
    }

    private void p() {
        bT = false;
        dw.aC = 0;
        if (dw.al > 0) {
            bF = true;
        }
        if (!eq.I) {
            if (bm != null || this.aQ == aV || this.aQ == aX) {
                this.gS = this.bH;
                this.gU = this.bG;
            }
            this.gT = this.ak;
        } else {
            this.bP.b();
            if (bm != null) {
                if (dw.al > 0) {
                    this.bP.a(this.bG);
                } else {
                    this.bP.a(this.bH);
                    this.bP.a(this.bG);
                }
            }
            if (this.aQ == aV) {
                this.bP.a(this.bG);
                this.bG.a = fq.N;
            }
            if (this.aQ == aX) {
                this.bP.a(this.bG);
                this.bG.a = fq.u;
            }
        }
        this.ap = null;
        bN.b();
        bC = 0;
        bD = 0;
        if (bm == null && this.aQ != aV && this.aQ != aX) {
            String string = this.as ? fq.hh : fq.fe;
            eq.t.a(null, string, fm.H, (byte)2, false, 0);
        }
    }

    private void q() {
        dw.aC = 0;
        if (dw.al > 0) {
            bF = true;
        }
        if (!eq.I) {
            if (!bR && bt != null) {
                this.gS = this.bH;
                this.bK.a = fq.gy;
                if (bp == null) {
                    this.bK.a = fq.gv;
                }
                this.gU = this.bK;
            }
            this.gT = this.ak;
        } else {
            this.bP.b();
            if (!bR && bt != null) {
                this.bK.a = fq.gy;
                if (bp == null) {
                    this.bK.a = fq.gv;
                }
                if (dw.al > 0) {
                    this.bP.a(this.bK);
                } else {
                    this.bP.a(this.bH);
                    this.bP.a(this.bK);
                }
            }
        }
        this.ap = null;
        bN.b();
        bC = 0;
        bD = 0;
        if (bR) {
            bp = null;
            bR = false;
        }
    }

    public void c() {
        if (dw.al == 0) {
            bF = false;
        }
        dw.aC = 0;
        dw.ac = 0;
        bN.b();
        super.c();
    }

    public void b(n n2) {
        Object object;
        int n3;
        if (bC == 0 && !eq.I && dw.ac == 1) {
            n2.c(this.X + 2, this.Y + 2, dw.U - 4, dw.V - 4, false);
        }
        if (eq.J) {
            dw.a(n2, this.X + 4, this.Y + 4, dw.U - 8, dw.V - 8, 4);
        } else {
            this.g(n2);
        }
        n2.a(this.ar, this.X + dw.U / 2 - 54, this.Y + dw.V / 2 - 52, 0, false);
        n2.a(this.ar, 0, 0, 54, 105, 2, this.X + dw.U / 2, this.Y + dw.V / 2 - 52, 0, false);
        if (this.aQ == aX) {
            this.a(n2);
        } else if (this.aQ == aW) {
            this.e(n2);
        } else if (this.aQ == aV) {
            this.c(n2);
        } else if (this.aQ == aU) {
            this.d(n2);
        } else if (this.aQ == aR) {
            this.f(n2);
        } else if (this.aQ == aS) {
            this.h(n2);
        } else if (this.aQ == aT) {
            this.i(n2);
        }
        for (n3 = 0; n3 < bN.a(); ++n3) {
            object = (ae)bN.a(n3);
            ((ae)object).a(n2);
        }
        if (bF || dw.al > 0) {
            this.a(n2, this.bj, this.bk);
        }
        if (!(eq.t.a || eq.x != null || eq.y != null || dw.ac != 1 && dw.al <= 0 || this.bP == null)) {
            for (n3 = 0; n3 < this.bP.a(); ++n3) {
                object = (en)this.bP.a(n3);
                ((en)object).a(n2, ((en)object).r, ((en)object).s);
            }
        }
    }

    private void i(n n2) {
        for (int i2 = 0; i2 < this.bh.length; ++i2) {
            if (eq.J) {
                dw.a(n2, this.bh[i2][0] - 10, this.bh[i2][1] - 10, 20, 20, 2);
            } else {
                n2.a(dw.af[2], 0, 0, 20, 20, 0, this.bh[i2][0], this.bh[i2][1], 3, false);
            }
            if (i2 == 6) {
                if (bp != null) {
                    bp.a(n2, this.bh[6][0], this.bh[6][1], 21, 1, 0);
                    if (bC == 0) {
                        m.x.a(n2, "Lv " + ek.bp.A, this.bh[6][0], this.bh[6][1] - 22, 2, false);
                    }
                }
            } else if (bt != null && i2 < bt.length && bC == 0) {
                bg bg2 = aw.c(ek.bt[i2].a);
                if (bg2 != null) {
                    bg2.a(n2, this.bh[i2][0], this.bh[i2][1], 21, 0, 0);
                    if (bs[i2] >= ek.bt[i2].b) {
                        m.x.a(n2, "" + ek.bt[i2].b, this.bh[i2][0], this.bh[i2][1] + 11, 2, false);
                    } else {
                        m.A.a(n2, "" + ek.bt[i2].b, this.bh[i2][0], this.bh[i2][1] + 11, 2, false);
                    }
                } else {
                    aw.d(ek.bt[i2].a);
                }
            }
            n2.a(ey.hk, this.bh[i2][0], this.bh[i2][1], 3, false);
        }
    }

    public static void b(bg bg2) {
        bQ.a(bg2);
    }

    public static void a(aw aw2) {
        for (int i2 = 0; i2 < bQ.a(); ++i2) {
            bg bg2 = (bg)bQ.a(i2);
            if (bg2 == null || bg2.V != aw2.V) continue;
            bQ.d(bg2);
        }
    }

    public static boolean b(aw aw2) {
        for (int i2 = 0; i2 < bQ.a(); ++i2) {
            bg bg2 = (bg)bQ.a(i2);
            if (bg2 == null || bg2.V != aw2.V) continue;
            return true;
        }
        return false;
    }

    public void a(n n2) {
        bg bg2;
        int n3;
        for (n3 = 0; n3 < this.bh.length; ++n3) {
            if (bC != 0 && n3 != 5) continue;
            if (eq.J) {
                dw.a(n2, this.bh[n3][0] - 10, this.bh[n3][1] - 10, 20, 20, 2);
            } else {
                n2.a(dw.af[2], 0, 0, 20, 20, 0, this.bh[n3][0], this.bh[n3][1], 3, false);
            }
            if (bm != null && n3 == 5 && (bC != 5 || this.bY > 15L)) {
                if (ek.bm.u == 7) {
                    bg2 = aw.c(ek.bm.V);
                    if (bg2 != null) {
                        bg2.a(n2, this.bh[n3][0], this.bh[n3][1], 21, 1, 0);
                    } else {
                        aw.d(ek.bm.V);
                    }
                } else {
                    bm.a(n2, this.bh[n3][0], this.bh[n3][1], 21, 1, 0);
                }
            }
            n2.a(ey.hk, this.bh[n3][0], this.bh[n3][1], 3, false);
        }
        for (n3 = 0; n3 < bQ.a(); ++n3) {
            bg2 = (bg)bQ.a(n3);
            if (bg2 == null) continue;
            bg bg3 = aw.c(bg2.V);
            if (bg3 != null) {
                bg3.c(n2, this.bh[n3][0], this.bh[n3][1], 21, 0, 0);
            } else {
                aw.d(bg2.V);
            }
            if (bb[n3].equals("")) continue;
        }
    }

    public void c(n n2) {
        bg bg2;
        int n3;
        for (n3 = 0; n3 < this.bh.length; ++n3) {
            if (bC != 0 && n3 != 5) continue;
            if (eq.J) {
                dw.a(n2, this.bh[n3][0] - 10, this.bh[n3][1] - 10, 20, 20, 2);
            } else {
                n2.a(dw.af[2], 0, 0, 20, 20, 0, this.bh[n3][0], this.bh[n3][1], 3, false);
            }
            if (bm != null && n3 == 5 && (bC != 5 || this.bY > 15L)) {
                bg2 = aw.c(ek.bm.V);
                if (bg2 != null) {
                    bg2.a(n2, this.bh[n3][0], this.bh[n3][1], 21, 1, 0);
                } else {
                    aw.d(ek.bm.V);
                }
            }
            n2.a(ey.hk, this.bh[n3][0], this.bh[n3][1], 3, false);
        }
        for (n3 = 0; n3 < bQ.a(); ++n3) {
            bg2 = (bg)bQ.a(n3);
            if (bg2 == null) continue;
            bg2.c(n2, this.bh[n3][0], this.bh[n3][1], 21, 0, 0);
        }
    }

    public void i() {
        if (bm != null && bZ > 0) {
            this.g();
        }
        if (bZ > 0) {
            bZ = (byte)(bZ - 1);
        }
        if (bC == 1) {
            if (dw.al == 0) {
                bF = false;
            }
            eq.l();
            if (!eq.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            if (bm != null) {
                bN.b();
                int n2 = ek.bm.A;
                if (n2 > 14) {
                    n2 = 14;
                }
                for (int i2 = 0; i2 < ek.bl[n2].g.length; ++i2) {
                    if (ek.bl[n2].g[i2] <= 0) continue;
                    ek.a(31, this.bh[i2][0], this.bh[i2][1], this.bh[5][0], this.bh[5][1], 1);
                }
                if (bE) {
                    ek.a(31, this.bh[4][0], this.bh[4][1], this.bh[5][0], this.bh[5][1], 1);
                }
            }
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (eq.au - this.bY > 12000L) {
                    this.bY = eq.au;
                    this.a(29, this.bh[5][0], this.bh[5][1], 12100);
                }
                if (eq.au - this.bY > 3700L && (bD == 3 || bD == 4)) {
                    bC = bD;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            r.b(26, r.b);
            bN.b();
            ek.a(32, this.bh[5][0], this.bh[5][1] - 11);
            ek.a(33, this.bh[5][0], this.bh[5][1]);
            ek.a(34, this.bh[5][0], this.bh[5][1]);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 4) {
            r.b(27, r.b);
            bN.b();
            ek.a(11, this.bh[5][0], this.bh[5][1]);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 5) {
            ++this.bY;
            if (bN.a() == 0 || this.bY >= 100L) {
                eq.t.a(null, bO, fm.H, (byte)2, false, 0);
                this.bY = 0L;
                bC = (byte)6;
                this.bV = true;
            }
        } else if (bC == 6) {
            if (ek.bm.A == 15) {
                bm = null;
            }
            if (this.as && bm != null) {
                bm = null;
            }
            bC = 0;
            if (!eq.I) {
                this.gS = this.bH;
                this.gU = this.bG;
                dw.ac = 0;
            } else {
                this.bP.b();
                if (bm != null) {
                    if (dw.al > 0) {
                        this.bP.a(this.bG);
                    } else {
                        this.bP.a(this.bH);
                        this.bP.a(this.bG);
                    }
                }
            }
        }
    }

    public void j() {
        if (bC == 1) {
            if (dw.al == 0) {
                bF = false;
            }
            eq.l();
            if (!eq.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            if (bm != null) {
                bN.b();
                for (int i2 = 0; i2 < ek.bl[ek.bm.A].g.length; ++i2) {
                    if (ek.bl[ek.bm.A].g[i2] <= 0) continue;
                    ek.a(31, this.bh[i2][0], this.bh[i2][1], this.bh[5][0], this.bh[5][1], 1);
                }
                if (bE) {
                    ek.a(31, this.bh[4][0], this.bh[4][1], this.bh[5][0], this.bh[5][1], 1);
                }
            }
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (eq.au - this.bY > 12000L) {
                    this.bY = eq.au;
                    this.a(29, this.bh[5][0], this.bh[5][1], 12100);
                }
                if (eq.au - this.bY > 3700L && (bD == 3 || bD == 4)) {
                    bC = bD;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            r.b(26, r.b);
            bN.b();
            ek.a(32, this.bh[5][0], this.bh[5][1] - 11);
            ek.a(33, this.bh[5][0], this.bh[5][1]);
            ek.a(34, this.bh[5][0], this.bh[5][1]);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 5) {
            ++this.bY;
            if (bN.a() == 0 || this.bY >= 100L) {
                eq.t.a(null, bO, fm.H, (byte)2, false, 0);
                this.bY = 0L;
                bC = (byte)6;
                this.bV = true;
            }
        } else if (bC == 6) {
            if (ek.bm.A == 15) {
                bm = null;
            }
            if (this.as && bm != null) {
                bm = null;
            }
            bC = 0;
            if (!eq.I) {
                this.gS = this.bH;
                this.gU = this.bG;
                dw.ac = 0;
            } else {
                this.bP.b();
                if (bm != null) {
                    if (dw.al > 0) {
                        this.bP.a(this.bG);
                    } else {
                        this.bP.a(this.bH);
                        this.bP.a(this.bG);
                    }
                }
            }
        }
    }

    public void d(n n2) {
        int n3;
        for (n3 = 0; n3 < this.bh.length; ++n3) {
            if (bC != 0 && n3 != 5) continue;
            if (eq.J) {
                dw.a(n2, this.bh[n3][0] - 10, this.bh[n3][1] - 10, 20, 20, 2);
            } else {
                n2.a(dw.af[2], 0, 0, 20, 20, 0, this.bh[n3][0], this.bh[n3][1], 3, false);
            }
            if (bm != null && n3 == 5 && (bC != 5 || this.bY > 15L)) {
                bm.a(n2, this.bh[n3][0], this.bh[n3][1], 21, 1, 0);
            }
            n2.a(ey.hk, this.bh[n3][0], this.bh[n3][1], 3, false);
        }
        for (n3 = 0; n3 < bQ.a(); ++n3) {
            bg bg2 = (bg)bQ.a(n3);
            if (bg2 == null) continue;
            bg2.c(n2, this.bh[n3][0], this.bh[n3][1], 21, 0, 0);
        }
    }

    public void e(n n2) {
        int n3;
        for (n3 = 0; n3 < this.bh.length; ++n3) {
            if (bC != 0 && n3 != 5) continue;
            if (eq.J) {
                dw.a(n2, this.bh[n3][0] - 10, this.bh[n3][1] - 10, 20, 20, 2);
            } else {
                n2.a(dw.af[2], 0, 0, 20, 20, 0, this.bh[n3][0], this.bh[n3][1], 3, false);
            }
            if (bm != null && n3 == 5 && (bC != 5 || this.bY > 15L)) {
                bm.a(n2, this.bh[n3][0], this.bh[n3][1], 21, 1, 0);
            }
            n2.a(ey.hk, this.bh[n3][0], this.bh[n3][1], 3, false);
        }
        for (n3 = 0; n3 < bQ.a(); ++n3) {
            bg bg2 = (bg)bQ.a(n3);
            if (bg2 == null) continue;
            bg2.c(n2, this.bh[n3][0], this.bh[n3][1], 21, 0, 0);
        }
    }

    public void f(n n2) {
        for (int i2 = 0; i2 < this.bh.length; ++i2) {
            if (bC != 0 && i2 != 5) continue;
            if (eq.J) {
                dw.a(n2, this.bh[i2][0] - 10, this.bh[i2][1] - 10, 20, 20, 2);
            } else {
                n2.a(dw.af[2], 0, 0, 20, 20, 0, this.bh[i2][0], this.bh[i2][1], 3, false);
            }
            if (bm != null) {
                bg bg2;
                if (this.as) {
                    if (i2 < 5) {
                        bm.a(n2, this.bh[i2][0], this.bh[i2][1], 21, 1, 0);
                    } else if (ek.bm.az != null) {
                        bg2 = aw.c(ek.bm.az.V);
                        if (bg2 != null) {
                            bg2.a(n2, this.bh[i2][0], this.bh[i2][1], 21, 1, 0);
                        } else {
                            aw.d(ek.bm.az.V);
                        }
                    }
                } else if (i2 < 5) {
                    bg2 = aw.c(br[i2]);
                    if (bg2 != null) {
                        if (bg2.B == 11 && bE || i2 < 4 && ek.bl[ek.bm.A].g[i2] > 0) {
                            if (bg2.B == 11 && bE && bW != null) {
                                bW.b(n2, this.bh[i2][0], this.bh[i2][1], 21, 0, 0);
                            } else {
                                bg2.b(n2, this.bh[i2][0], this.bh[i2][1], 21, 0, 0);
                            }
                        }
                    } else {
                        aw.d(br[i2]);
                    }
                } else if (i2 == 5) {
                    if (bC != 5 || this.bY > 15L) {
                        bm.a(n2, this.bh[i2][0], this.bh[i2][1], 21, 1, 0);
                    }
                    if (bC == 0) {
                        m.x.a(n2, "Lv " + ek.bm.A, this.bh[i2][0], this.bh[i2][1] - 22, 2, false);
                    }
                }
            }
            n2.a(ey.hk, this.bh[i2][0], this.bh[i2][1], 3, false);
            if (bm == null) continue;
            if (i2 < 4 && ek.bl[ek.bm.A].g[i2] > bq[i2]) {
                n2.a(ey.hl, this.bh[i2][0], this.bh[i2][1], 3, false);
                continue;
            }
            if (i2 != 5 || bC != 5 || bD != 4) continue;
            n2.a(ey.hl, this.bh[i2][0], this.bh[i2][1], 3, false);
        }
    }

    public void g(n n2) {
        for (int i2 = 0; i2 <= this.bd; ++i2) {
            for (int i3 = 0; i3 <= this.be; ++i3) {
                this.bf = 12;
                if (i3 == 0) {
                    this.bf = 12;
                }
                if (i2 == this.bd) {
                    if (i3 == this.be) {
                        n2.a(dw.af[this.bf], this.X + 4 + (dw.U - 8) - 32, this.Y + 4 + dw.V - 8 - 32, 0, false);
                        continue;
                    }
                    n2.a(dw.af[this.bf], this.X + 4 + (dw.U - 8) - 32, this.Y + 4 + i3 * 32, 0, false);
                    continue;
                }
                if (i3 == this.be) {
                    n2.a(dw.af[this.bf], this.X + 4 + i2 * 32, this.Y + 4 + dw.V - 8 - 32, 0, false);
                    continue;
                }
                n2.a(dw.af[this.bf], this.X + 4 + i2 * 32, this.Y + 4 + i3 * 32, 0, false);
            }
        }
    }

    public void a(n n2, int n3, int n4) {
        if (this.aQ == aX) {
            this.c(n2, n3, n4);
            if (bm == null && this.av || bm != null && this.aw) {
                this.d(n2, n3, n4 - 10);
            }
        } else if (this.aQ == aV) {
            this.e(n2, n3, n4);
        } else if (this.aQ == aU || this.aQ == aW) {
            this.b(n2, n3, n4);
        } else if (this.aQ == aR) {
            this.f(n2, n3, n4);
        } else if (this.aQ == aS) {
            if (!bR) {
                this.i(n2, n3, n4);
            }
        } else if (this.aQ == aT) {
            this.h(n2, n3, n4);
        }
    }

    private void h(n n2, int n3, int n4) {
        if (bt == null) {
            return;
        }
        int n5 = eq.aj;
        if (dw.al > 0) {
            dw.a(n2, n3 + dw.al / 2, n4 - dw.aa / 4, dw.al, bw, 5);
            n4 += dw.aa - eq.aj + eq.aj / 4;
            n3 += 4;
        } else {
            this.a(n2, n3, n4, this.bg, 150, bw);
            n4 += eq.ai + 2;
            n3 += 4;
        }
        m.x.a(n2, fq.cc + by, n3, n4, 0, false);
        m.x.a(n2, fq.gu + dg.a(bv), n3, n4 += n5, 0, false);
        n4 += n5;
        for (int i2 = 0; i2 < bt.length; ++i2) {
            bg bg2 = aw.c(ek.bt[i2].a);
            if (bg2 != null) {
                m m2 = m.x;
                if (ek.bt[i2].b > bs[i2]) {
                    m2 = m.A;
                }
                if (bg2.g != null) {
                    m2.a(n2, bg2.g, n3 + 4, n4, 0, false);
                }
                m2.a(n2, ek.bt[i2].b + "/" + bs[i2], n3 + this.bg / 2 + 10, n4, 0, false);
                n4 += n5;
                continue;
            }
            aw.d(ek.bt[i2].a);
        }
    }

    private void i(n n2, int n3, int n4) {
        if (bn == null || bo == null) {
            return;
        }
        int n5 = eq.aj;
        if (dw.al > 0) {
            m.s.a(n2, fq.gi, n3 + dw.al / 2, n4 - dw.aa / 4, 2, false);
            n4 += dw.aa - eq.aj + eq.aj / 4;
            n3 += 4;
        } else {
            this.a(n2, n3, n4, this.bg, 100, fq.gi);
            n4 += eq.ai + 2;
            n3 += 4;
        }
        dw.b(ek.bn.U).a(n2, ek.bn.g, n3, n4, 0, false);
        dw.b(ek.bo.U).a(n2, ek.bo.g, n3, n4 += n5, 0, false);
        m.x.a(n2, fq.go, n3, n4 += n5, 0, false);
        m.s.a(n2, ek.bn.A - 2 + " > " + ek.bn.A, n3, n4 += n5, 0, false);
    }

    public void b(n n2, int n3, int n4) {
        if (bm == null) {
            return;
        }
        this.c(n2, false);
    }

    public void c(n n2, int n3, int n4) {
        if (bm == null) {
            return;
        }
        if (dw.al > 0 && ek.bm.g != null) {
            dw.a(n2, n3 + dw.al / 2, n4 - dw.aa / 4, dw.al, ek.bm.g, ek.bm.U);
            n4 += dw.aa - eq.aj + eq.aj / 4;
            n3 += 4;
        } else {
            if (ek.bm.g != null) {
                this.a(n2, n3, n4, this.bg, 150, ek.bm.g);
            }
            n4 += eq.ai + 2;
            n3 += 4;
        }
    }

    public void d(n n2, int n3, int n4) {
        int n5 = eq.aj - 2;
        if (dw.al > 0) {
            n4 += dw.aa - eq.aj + eq.aj / 4;
            n3 += 4;
        } else {
            String string = fq.ch;
            if (bm != null && ek.bm.g != null) {
                string = ek.bm.g;
            }
            this.a(n2, n3, n4, this.bg, 150, string);
            n4 += eq.ai + 2;
            n3 += 4;
        }
        n4 += n5;
        int n6 = 0;
        if (!eq.I) {
            n6 = 20;
        }
        eq.a(n2);
        if (eq.I) {
            this.bU.a(bQ.a() + 2, eq.aj + 2, n3, n4 - eq.aj * 2, this.bg, n5 * (bQ.a() + 2) * 2, true, 1);
            this.bU.a(n2, n3, n4, this.bg, n5 * (bQ.a() + 2) * 2);
        }
        m.s.a(n2, fq.eX, n3, n4 - n6, 0, false);
        n4 += n5;
        for (int i2 = 0; i2 < bQ.a(); ++i2) {
            bg bg2 = (bg)bQ.a(i2);
            if (bg2 == null) continue;
            bg bg3 = aw.c(bg2.V);
            if (bg3 != null) {
                m m2 = m.C;
                if (bg3.g != null && !bg3.g.equals("")) {
                    dw.c(bg3.U).a(n2, bg3.g, n3 + 4, n4 - n6, 0, true);
                }
                if (bc[i2] == 0) {
                    m2 = m.A;
                }
                m.x.a(n2, fq.fX + " ", n3 + 4, (n4 += n5) - n6, 0, true);
                m2.a(n2, bb[i2], n3 + 50, n4 - n6, 0, true);
                n4 += n5;
                continue;
            }
            aw.d(bg2.V);
        }
        eq.a(n2);
    }

    public void e(n n2, int n3, int n4) {
        if (bm == null) {
            return;
        }
        if (dw.al > 0 && ek.bm.g != null) {
            dw.a(n2, n3 + dw.al / 2, n4 - dw.aa / 4, dw.al, ek.bm.g, ek.bm.U);
            n4 += dw.aa - eq.aj + eq.aj / 4;
            n3 += 4;
        } else {
            if (ek.bm.g != null) {
                this.a(n2, n3, n4, this.bg, 150, ek.bm.g);
            }
            n4 += eq.ai + 2;
            n3 += 4;
        }
    }

    public void f(n n2, int n3, int n4) {
        if (bm == null) {
            return;
        }
        int n5 = eq.aj - 2;
        if (dw.al > 0) {
            if (ek.bm.g != null) {
                dw.a(n2, n3 + dw.al / 2, n4 - dw.aa / 4, dw.al, ek.bm.g, ek.bm.U);
            }
            if (ek.bm.A >= 15) {
                return;
            }
            n4 += dw.aa - eq.aj + eq.aj / 4;
            n3 += 4;
        } else {
            this.a(n2, n3, n4, this.bg, 150, ek.bm.g);
            n4 += eq.ai + 2;
            n3 += 4;
        }
        if (this.as) {
            if (ek.bm.az == null) {
                return;
            }
            String[] stringArray = null;
            int n6 = 0;
            int n7 = m.o.a(ek.bm.L[0]);
            stringArray = m.o.b(ek.bm.L[0], dw.al == 0 ? (this.bd - 1) * 32 : dw.al);
            n6 = stringArray.length;
            for (int i2 = 0; i2 < n6; ++i2) {
                m.o.a(n2, stringArray[i2], n3, n4, 0, false);
                n4 += n5;
            }
            m.s.a(n2, fq.eW, n3, n4, 0, false);
            m.x.a(n2, ek.bm.L[1], n3 + 4, n4 += n5 - 2, 0, false);
            return;
        }
        if (ek.bm.A < 15) {
            m.o.a(n2, "+" + ek.bm.A + " > +" + (ek.bm.A + 1), n3, n4, 0, false);
        }
        m.s.a(n2, fq.eX, n3, n4 += n5, 0, false);
        n4 += n5;
        for (int i3 = 0; i3 < ek.bl[ek.bm.A].g.length; ++i3) {
            bg bg2;
            m m2 = m.x;
            if (ek.bl[ek.bm.A].g[i3] > bq[i3]) {
                m2 = m.A;
            }
            if ((bg2 = aw.c(br[i3])) != null) {
                ek.bi[i3] = bg2.g;
            } else {
                aw.d(br[i3]);
            }
            if (bi[i3] != null) {
                m2.a(n2, bi[i3], n3 + 4, n4, 0, false);
            }
            m2.a(n2, ek.bl[ek.bm.A].g[i3] + "/" + bq[i3], n3 + this.bg / 2 + 10, n4, 0, false);
            n4 += n5;
        }
        m.s.a(n2, fq.eY, n3, n4, 0, false);
        m.x.a(n2, bA, n3 + 4, n4 += n5, 0, false);
        m.s.a(n2, fq.eW, n3, n4 += n5, 0, false);
        this.g(n2, n3, n4 += n5 - 2);
    }

    public void g(n n2, int n3, int n4) {
        if (ek.bl[ek.bm.A].e == 0) {
            m.x.a(n2, ek.bl[ek.bm.A].f + " " + fq.cm, n3 + 4, n4, 0, false);
            return;
        }
        if (ek.bl[ek.bm.A].f == 0) {
            m.x.a(n2, ek.bl[ek.bm.A].e + " " + fq.cl, n3 + 4, n4, 0, false);
            return;
        }
        m.x.a(n2, ek.bl[ek.bm.A].e + " " + fq.cl + fq.eZ + ek.bl[ek.bm.A].f + " " + fq.cm, n3 + 4, n4, 0, false);
    }

    public void h(n n2) {
        for (int i2 = 0; i2 < this.bh.length; ++i2) {
            if (eq.J) {
                dw.a(n2, this.bh[i2][0] - 10, this.bh[i2][1] - 10, 20, 20, 2);
            } else {
                n2.a(dw.af[2], 0, 0, 20, 20, 0, this.bh[i2][0], this.bh[i2][1], 3, false);
            }
            if (bn != null && i2 == 0) {
                bn.a(n2, this.bh[0][0], this.bh[0][1], 21, 1, 0);
                if (bC == 0) {
                    m.x.a(n2, "Lv " + ek.bn.A, this.bh[0][0], this.bh[0][1] - 22, 2, false);
                }
            }
            if (bo != null && i2 == 1) {
                bo.a(n2, this.bh[1][0], this.bh[1][1], 21, 1, 0);
                if (bC == 0) {
                    m.x.a(n2, "Lv " + ek.bo.A, this.bh[1][0], this.bh[1][1] - 22, 2, false);
                }
            }
            n2.a(ey.hk, this.bh[i2][0], this.bh[i2][1], 3, false);
        }
    }

    public void a_() {
        if (bC != 0) {
            return;
        }
        if (eq.ax[4] || eq.ax[6]) {
            dw.ac = 0;
            eq.o();
        }
        super.a_();
    }

    public void h() {
        if (this.aQ == aR) {
            this.m();
            if (this.as) {
                this.bG.a = fq.hi;
                this.bG.f = (byte)7;
            } else {
                this.bG.a = fq.fa;
                this.bG.f = 0;
            }
        } else if (this.aQ == aS) {
            this.s();
        } else if (this.aQ == aT) {
            this.r();
        } else if (this.aQ == aU) {
            this.k();
            this.bG.a = fq.S;
            this.bG.f = 0;
        } else if (this.aQ == aV) {
            this.j();
            this.bG.a = fq.N;
            this.bG.f = 0;
        } else if (this.aQ == aW) {
            this.l();
            this.bG.a = fq.K;
            this.bG.f = 0;
        } else if (this.aQ == aX) {
            this.i();
            ec ec2 = this.bU.b();
            if (ec2.a || ec2.c) {
                // empty if block
            }
            if (ec2.c || eq.e(5)) {
                // empty if block
            }
            this.bU.c();
            this.bG.a = fq.u;
            this.bG.f = 0;
        }
        for (int i2 = 0; i2 < bN.a(); ++i2) {
            ae ae2 = (ae)bN.a(i2);
            ae2.d();
            if (!ae2.dt) continue;
            bN.d(ae2);
        }
    }

    private void r() {
        if (bC == 1) {
            if (dw.al == 0) {
                bF = false;
            }
            eq.l();
            if (!eq.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            if (bt != null) {
                bN.b();
                for (int i2 = 0; i2 < bt.length; ++i2) {
                    ek.a(31, this.bh[i2][0], this.bh[i2][1], this.bh[6][0], this.bh[6][1], 1);
                }
            }
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (eq.au - this.bY > 12000L) {
                    this.bY = eq.au;
                    this.a(29, this.bh[6][0], this.bh[6][1], 12100);
                }
                if (eq.au - this.bY > 3700L) {
                    bC = (byte)3;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            r.b(26, r.b);
            bN.b();
            if (bp != null) {
                ek.a(32, this.bh[6][0], this.bh[6][1] - 11);
            }
            ek.a(33, this.bh[6][0], this.bh[6][1]);
            ek.a(34, this.bh[6][0], this.bh[6][1]);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 5) {
            ++this.bY;
            bg bg2 = (bg)aw.a(3, bz);
            bp = bg2 != null ? bg.a(bg2.V, bg2.i, bg2.t, bg2.A, bg2.U, bg2.T, bg2.u, bg2.j, bg2.ab, false, bg2.v, bg2.q, (short)bg2.ac, bg2.y, bg2.z, bg2.p, (byte)0, (byte)0) : null;
            if (bN.a() == 0 || this.bY >= 100L) {
                eq.t.a(null, bO, fm.H, (byte)2, false, 0);
                this.bY = 0L;
                bC = (byte)6;
            }
        } else if (bC == 6) {
            bt = null;
            bR = true;
            bC = 0;
            if (!eq.I) {
                this.gS = null;
                this.gU = null;
                dw.ac = 0;
            } else {
                this.bP.b();
            }
        }
    }

    private void s() {
        if (bC == 1) {
            if (bn == null || bo == null) {
                bC = 0;
                return;
            }
            if (dw.al == 0) {
                bF = false;
            }
            eq.l();
            if (!eq.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            bN.b();
            ek.a(37, this.bh[0][0], this.bh[0][1], this.bh[1][0], this.bh[1][1], (int)ek.bn.A);
            this.bX = ek.bn.A * 120;
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (this.bY == 10L) {
                    this.bY = eq.au;
                    this.a(29, this.bh[1][0], this.bh[1][1], 1200 + this.bX);
                }
                if (eq.au - this.bY > (long)(2000 + this.bX)) {
                    bN.b();
                    bC = (byte)3;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            bg bg2;
            r.b(26, r.b);
            eq.t.a(null, bO, fm.H, (byte)2, false, 0);
            if (bn != null) {
                bg2 = (bg)aw.a(ek.bn.u, (short)ek.bn.V);
                bn = bg2 != null ? bg.a(bg2.V, bg2.i, bg2.t, bg2.A, bg2.U, bg2.T, bg2.u, bg2.j, bg2.ab, false, bg2.v, bg2.q, (short)bg2.ac, bg2.y, bg2.z, bg2.p, (byte)0, (byte)0) : null;
            }
            if (bo != null) {
                bg2 = (bg)aw.a(ek.bo.u, (short)ek.bo.V);
                bo = bg2 != null ? bg.a(bg2.V, bg2.i, bg2.t, bg2.A, bg2.U, bg2.T, bg2.u, bg2.j, bg2.ab, false, bg2.v, bg2.q, (short)bg2.ac, bg2.y, bg2.z, bg2.p, (byte)0, (byte)0) : null;
            }
            bC = 0;
            bR = true;
            this.bP.b();
            bF = false;
            this.gU = null;
            this.gS = null;
        }
    }

    public void k() {
        if (bm != null && bZ > 0) {
            this.g();
        }
        if (bZ > 0) {
            bZ = (byte)(bZ - 1);
        }
        if (bC == 1) {
            if (dw.al == 0) {
                bF = false;
            }
            eq.l();
            if (!eq.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            if (bm != null) {
                bN.b();
                int n2 = ek.bm.A;
                if (n2 > 14) {
                    n2 = 14;
                }
                for (int i2 = 0; i2 < ek.bl[n2].g.length; ++i2) {
                    if (ek.bl[n2].g[i2] <= 0) continue;
                    ek.a(31, this.bh[i2][0], this.bh[i2][1], this.bh[5][0], this.bh[5][1], 1);
                }
                if (bE) {
                    ek.a(31, this.bh[4][0], this.bh[4][1], this.bh[5][0], this.bh[5][1], 1);
                }
            }
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (eq.au - this.bY > 12000L) {
                    this.bY = eq.au;
                    this.a(29, this.bh[5][0], this.bh[5][1], 12100);
                }
                if (eq.au - this.bY > 3700L && (bD == 3 || bD == 4)) {
                    bC = bD;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            r.b(26, r.b);
            bN.b();
            ek.a(32, this.bh[5][0], this.bh[5][1] - 11);
            ek.a(33, this.bh[5][0], this.bh[5][1]);
            ek.a(34, this.bh[5][0], this.bh[5][1]);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 4) {
            r.b(27, r.b);
            bN.b();
            ek.a(11, this.bh[5][0], this.bh[5][1]);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 5) {
            ++this.bY;
            bg bg2 = (bg)aw.a(ek.bm.u, (short)ek.bm.V);
            if (!this.as) {
                bm = bg2 != null ? bg.a(bg2.V, bg2.i, bg2.t, bg2.A, bg2.U, bg2.T, bg2.u, bg2.j, bg2.ab, false, bg2.v, bg2.q, (short)bg2.ac, bg2.y, bg2.z, bg2.p, (byte)0, (byte)0) : null;
            }
            bA = bB;
            if (bN.a() == 0 || this.bY >= 100L) {
                eq.t.a(null, bO, fm.H, (byte)2, false, 0);
                this.bY = 0L;
                bC = (byte)6;
            }
            bZ = 1;
        } else if (bC == 6) {
            if (ek.bm.A == 15) {
                bm = null;
            }
            if (this.as && bm != null) {
                bm = null;
            }
            bC = 0;
            if (!eq.I) {
                this.gS = this.bH;
                this.gU = this.bG;
                dw.ac = 0;
            } else {
                this.bP.b();
                if (bm != null) {
                    if (dw.al > 0) {
                        this.bP.a(this.bG);
                    } else {
                        this.bP.a(this.bH);
                        this.bP.a(this.bG);
                    }
                }
            }
        }
    }

    public void l() {
        if (bm != null && bZ > 0) {
            this.g();
        }
        if (bZ > 0) {
            bZ = (byte)(bZ - 1);
        }
        if (bC == 1) {
            if (dw.al == 0) {
                bF = false;
            }
            eq.l();
            if (!eq.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            if (bm != null) {
                bN.b();
                int n2 = ek.bm.A;
                if (n2 > 14) {
                    n2 = 14;
                }
                for (int i2 = 0; i2 < ek.bl[n2].g.length; ++i2) {
                    if (ek.bl[n2].g[i2] <= 0) continue;
                    ek.a(31, this.bh[i2][0], this.bh[i2][1], this.bh[5][0], this.bh[5][1], 1);
                }
                if (bE) {
                    ek.a(31, this.bh[4][0], this.bh[4][1], this.bh[5][0], this.bh[5][1], 1);
                }
            }
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (eq.au - this.bY > 12000L) {
                    this.bY = eq.au;
                    this.a(29, this.bh[5][0], this.bh[5][1], 12100);
                }
                if (eq.au - this.bY > 3700L && (bD == 3 || bD == 4)) {
                    bC = bD;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            r.b(26, r.b);
            bN.b();
            ek.a(32, this.bh[5][0], this.bh[5][1] - 11);
            ek.a(33, this.bh[5][0], this.bh[5][1]);
            ek.a(34, this.bh[5][0], this.bh[5][1]);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 4) {
            r.b(27, r.b);
            bN.b();
            ek.a(11, this.bh[5][0], this.bh[5][1]);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 5) {
            ++this.bY;
            bg bg2 = (bg)aw.a(ek.bm.u, (short)ek.bm.V);
            if (!this.as) {
                bm = bg2 != null ? bg.a(bg2.V, bg2.i, bg2.t, bg2.A, bg2.U, bg2.T, bg2.u, bg2.j, bg2.ab, false, bg2.v, bg2.q, (short)bg2.ac, bg2.y, bg2.z, bg2.p, (byte)0, (byte)0) : null;
            }
            bA = bB;
            if (bN.a() == 0 || this.bY >= 100L) {
                eq.t.a(null, bO, fm.H, (byte)2, false, 0);
                this.bY = 0L;
                bC = (byte)6;
            }
            bZ = 1;
        } else if (bC == 6) {
            if (ek.bm.A == 15) {
                bm = null;
            }
            if (this.as && bm != null) {
                bm = null;
            }
            bC = 0;
            if (!eq.I) {
                this.gS = this.bH;
                this.gU = this.bG;
                dw.ac = 0;
            } else {
                this.bP.b();
                if (bm != null) {
                    if (dw.al > 0) {
                        this.bP.a(this.bG);
                    } else {
                        this.bP.a(this.bH);
                        this.bP.a(this.bG);
                    }
                }
            }
        }
    }

    public void m() {
        if (bT && bC == 2) {
            bC = bD;
            this.bY = 0L;
        }
        if (bC == 1) {
            if (dw.al == 0) {
                bF = false;
            }
            eq.l();
            if (!eq.I) {
                this.gS = null;
                this.gU = null;
            } else {
                this.bP.b();
            }
            if (bm != null) {
                bN.b();
                for (int i2 = 0; i2 < ek.bl[ek.bm.A].g.length; ++i2) {
                    if (ek.bl[ek.bm.A].g[i2] <= 0) continue;
                    ek.a(31, this.bh[i2][0], this.bh[i2][1], this.bh[5][0], this.bh[5][1], 1);
                }
                if (bE) {
                    ek.a(31, this.bh[4][0], this.bh[4][1], this.bh[5][0], this.bh[5][1], 1);
                }
            }
            bC = (byte)2;
            this.bY = 0L;
        } else if (bC == 2) {
            if (this.bY < 10L) {
                ++this.bY;
                if (this.bY == 10L) {
                    r.b(24, r.b);
                }
            } else {
                if (eq.au - this.bY > 12000L) {
                    this.bY = eq.au;
                    this.a(29, this.bh[5][0], this.bh[5][1], 12100);
                }
                if (eq.au - this.bY > 3700L && (bD == 3 || bD == 4)) {
                    bC = bD;
                    this.bY = 0L;
                }
            }
        } else if (bC == 3) {
            r.b(26, r.b);
            bN.b();
            ek.a(32, this.bh[5][0], this.bh[5][1] - 11);
            ek.a(33, this.bh[5][0], this.bh[5][1]);
            ek.a(34, this.bh[5][0], this.bh[5][1]);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 4) {
            r.b(27, r.b);
            bN.b();
            ek.a(11, this.bh[5][0], this.bh[5][1]);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            this.a(69, this.bh[5][0], this.bh[5][1] - 11, 300);
            bC = (byte)5;
            this.bY = 0L;
        } else if (bC == 5) {
            ++this.bY;
            bg bg2 = (bg)aw.a(ek.bm.u, (short)ek.bm.V);
            if (!this.as) {
                bm = bg2 != null ? bg.a(bg2.V, bg2.i, bg2.t, bg2.A, bg2.U, bg2.T, bg2.u, bg2.j, bg2.ab, false, bg2.v, bg2.q, (short)bg2.ac, bg2.y, bg2.z, bg2.p, (byte)0, (byte)0) : null;
            }
            bA = bB;
            if (bN.a() == 0 || this.bY >= 100L) {
                if (!bT) {
                    eq.t.a(null, bO, fm.H, (byte)2, false, 0);
                } else if (bD == 3) {
                    eq.c(fq.g);
                } else if (bD == 4) {
                    eq.c(fq.h);
                }
                this.bY = 0L;
                bC = (byte)6;
            }
        } else if (bC == 6) {
            bT = false;
            if (ek.bm.A == 15) {
                bm = null;
            }
            if (this.as && bm != null) {
                bm = null;
            }
            bC = 0;
            if (bE) {
                this.n();
            }
            if (!eq.I) {
                this.gS = this.bH;
                this.gU = this.bG;
                dw.ac = 0;
            } else {
                this.bP.b();
                if (bm != null) {
                    if (dw.al > 0) {
                        this.bP.a(this.bG);
                    } else {
                        this.bP.a(this.bH);
                        this.bP.a(this.bG);
                    }
                }
            }
        }
    }

    public void b_() {
        if (bC != 0) {
            return;
        }
        if (!(this.bP == null || eq.t.a || eq.x != null || eq.y != null || dw.ac != 1 && dw.al <= 0)) {
            for (int i2 = 0; i2 < this.bP.a(); ++i2) {
                en en2 = (en)this.bP.a(i2);
                en2.c();
            }
        }
        super.b_();
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        z z2 = new z(n2, n3, n4, n5, n6, n7);
        bN.a(z2);
    }

    public static void a(int n2, int n3, int n4) {
        z z2 = new z(n2, n3, n4);
        bN.a(z2);
    }

    public void a(int n2, int n3, int n4, int n5) {
        ac ac2 = new ac(n2, n3, n4, n5, 0, 0);
        bN.a(ac2);
    }

    public void n() {
        for (int i2 = 0; i2 < aw.ai.a(); ++i2) {
            bg bg2 = (bg)aw.ai.a(i2);
            if (bg2.u != 7 || bg2.B != 11 || bW == null || ek.bW.V != bg2.V) continue;
            gq.a().b((byte)0, (short)bg2.V, (byte)bg2.u);
            return;
        }
        bE = false;
    }

    static {
        bu = 0;
        bw = "";
        bx = 0;
        by = 0;
        bz = 0;
        bA = "test nao";
        bC = 0;
        bD = 0;
        bE = false;
        bN = new t("TabRebuildItem vecEffRe");
        bO = "";
        bQ = new t("TabRebuildItem vecGem");
        bR = false;
        bT = false;
        bW = null;
        bZ = 0;
    }
}

