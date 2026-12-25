/*
 * Decompiled with CFR 0.152.
 */
public class el
extends dw {
    public static byte aQ = 0;
    public static byte aR = 1;
    public static byte aS = (byte)2;
    public static byte aT = (byte)3;
    public static byte aU = (byte)4;
    public static byte aV = (byte)5;
    public static byte aW = (byte)6;
    public static byte aX = (byte)7;
    public static byte aY = (byte)7;
    public static byte aZ = (byte)8;
    public static byte ba = (byte)9;
    public static byte bb = (byte)10;
    public static byte bc = (byte)11;
    public static byte bd = (byte)12;
    public static byte be = (byte)13;
    public static byte bf = (byte)14;
    public static byte bg = (byte)15;
    public static byte bh = (byte)16;
    public static byte bi = (byte)17;
    public static byte bj = (byte)18;
    public static byte bk = (byte)19;
    public static byte bl = (byte)-1;
    public static byte bm = 0;
    public static byte bn = 1;
    public static byte bo = (byte)2;
    public static byte bp = 0;
    public static byte bq = 1;
    public static boolean br;
    public static short bs;
    public static short bt;
    public static short bu;
    public static short bv;
    public static short bw;
    public static short bx;
    public static short by;
    public static short bz;
    public static boolean bA;
    int bB;
    int bC = 6;
    int bD = 6;
    int bE;
    int bF = 60;
    int bG = 0;
    int bH = 0;
    ds bI;
    String bJ = "";
    t bK = new t("TabShopNew vecShop");
    public static int bL;
    public ci bM = null;
    public byte bN;
    public static short bO;
    public boolean bP = false;
    private byte cY;
    public static byte bQ;
    public static o bR;
    en bS;
    en bT;
    en bU;
    en bV;
    en bW;
    en bX;
    en bY;
    en bZ;
    en ca;
    en cb;
    en cc;
    en cd;
    en ce;
    en cf;
    en cg;
    en ch;
    en ci;
    en cj;
    en ck;
    en cl;
    en cm;
    en cn;
    en co;
    en cp;
    en cq;
    en cr;
    en cs;
    en ct;
    en cu;
    en cv;
    en cw;
    en cx;
    en cy;
    en cz;
    en cA;
    en cB;
    en cC;
    en cD;
    en cE;
    en cF;
    en cG;
    en cH;
    en cI;
    en cJ;
    en cK;
    en cL;
    en cM;
    en cN;
    en cO;
    en cP;
    en cQ;
    en cR;
    ds cS;
    dt cT;
    t cU = new t("list cmd");
    byte cV = 0;
    String cW = "";
    boolean cX;

    public el(t t2, byte by2, String string, int n2, byte by3) {
        this.a = by2;
        this.cX = false;
        this.X = this.D + dw.aa + dw.ab * 3;
        this.Y = this.E + eq.af / 5 + dw.aa + 1;
        this.bC = dw.U / dw.aa;
        this.bE = dw.V / dw.aa;
        this.bF = t2.a();
        if (this.bF % this.bC != 0) {
            this.bF += this.bC - this.bF % this.bC;
        }
        if (this.a == 0 || this.a == 16) {
            this.bK = aw.ai;
            if (this.bF < cl.A) {
                this.bF = cl.A;
            }
        } else if (this.a == 15) {
            this.bK = aw.an;
        } else if (this.a == 9) {
            this.bK = aw.aj;
            if (this.bF < cl.B) {
                this.bF = cl.B;
            }
        } else if (this.a == 13) {
            this.bK = aw.ak;
            if (this.bF < cl.C) {
                this.bF = cl.B;
            }
        } else if (this.a == 12) {
            this.bK = aw.al;
        } else {
            this.bK = t2;
            bL = n2;
            this.cX = true;
        }
        this.bF = 42;
        this.cY = 0;
        bQ = (byte)(cl.A / 42);
        if (this.a == 13) {
            bQ = (byte)(cl.C / 42);
        }
        if (this.cX) {
            this.bF = this.bK.a();
        }
        this.bD = (this.bF - 1) / this.bC + 1;
        this.Z = string;
        this.bB = n2;
        this.cV = by3;
        if (by3 == bd) {
            this.bN = (byte)2;
        }
        if (by3 == be || by3 == bh) {
            this.bN = (byte)5;
        }
        if (string == null || string.length() == 0) {
            this.Z = "Name Tab";
        }
        this.bS = new en(fq.at, 0, this);
        this.bT = new en(fq.bC, 6, this);
        this.ak = new en(fq.al, -1, this);
        if (eq.I) {
            this.ak.a = fq.ac;
        }
        this.bU = new en(fq.at, 2, this);
        this.bV = new en(fq.at, 3, this);
        this.bW = new en(fq.ck, 4, this);
        this.bX = new en(fq.ck, 5, this);
        this.bY = new en(fq.ab, 7, this);
        this.bZ = new en(fq.ba, 8, this);
        this.ca = new en(fq.ca, 11, this);
        this.cb = new en(fq.ca, 10, this);
        this.cc = new en(fq.eL, 13, this);
        this.cd = new en(fq.eM, 14, this);
        this.ce = new en(fq.eL, 15, this);
        this.cf = new en(fq.eM, 16, this);
        this.cg = new en(fq.eP, 17, this);
        this.ch = new en(fq.fa, 20, this);
        this.ci = new en(fq.eL, 21, this);
        this.cj = new en(fq.af, 22, this);
        this.ck = new en(fq.gi, 23, this);
        this.cl = new en(fq.gy, 24, this);
        this.cm = new en(fq.gv, 3, this);
        this.cn = new en(fq.gT, 25, this);
        this.co = new en(fq.bC, 26, this);
        this.cp = new en(fq.gK, 27, this);
        this.cq = new en(fq.ch, 28, this);
        this.cr = new en(fq.gK, 29, this);
        this.ct = new en(fq.hi, 30, this);
        this.cu = new en(fq.at + " 1", 31, this);
        this.cv = new en(fq.at + " 10", 32, this);
        this.cw = new en(fq.at + " 30", 33, this);
        this.cx = new en(fq.S, 36, this);
        this.cA = new en(fq.R, 37, this);
        this.cz = new en(fq.R, 38, this);
        this.cB = new en(fq.eL, 39, this);
        this.cC = new en(fq.L, 0, this);
        this.cy = new en(fq.K, 40, this);
        this.cD = new en(fq.E, 41, this);
        this.cE = new en(fq.E, 42, this);
        this.cF = new en(fq.A, 44, this);
        this.cG = new en(fq.A, 45, this);
        this.cH = new en(fq.at, 46, this);
        this.cI = new en(fq.aC, 47, this);
        this.cJ = new en(fq.y, 48, this);
        this.cK = new en(fq.gr, 49, this);
        this.cM = new en(fq.u, 52, this);
        this.cN = new en(fq.eL, 53, this);
        this.cP = new en(fq.R, 54, this);
        this.cO = new en(fq.E, 55, this);
        this.cQ = new en(fq.ek, 56, this);
        this.cR = new en(fq.e, 57, this);
        this.b();
    }

    public static boolean a(String string, t t2) {
        try {
            if (eq.C == null || eq.b != eq.C) {
                return false;
            }
            t t3 = eq.C.b;
            for (int i2 = 0; i2 < t3.a(); ++i2) {
                int n2;
                Object object = t3.a(i2);
                if (!(object instanceof el)) continue;
                el el2 = (el)object;
                if (el2.cV != bk || el2.bB != gr.C || el2.Z == null || !el2.Z.equals(string)) continue;
                el2.bK.b();
                for (n2 = 0; n2 < t2.a(); ++n2) {
                    el2.bK.a(t2.a(n2));
                }
                n2 = el2.bF;
                el2.bF = el2.bK.a();
                el2.bD = (el2.bF - 1) / el2.bC + 1;
                if (el2.bD < 1) {
                    el2.bD = 1;
                }
                if (n2 != el2.bF) {
                    de.aX.a(0, el2.bD * dw.aa - dw.V - dw.ab + 8, 0, 0);
                }
                if (el2.bG >= el2.bK.a()) {
                    el2.bG = el2.bK.a() - 1;
                }
                el2.aD = null;
                el2.aF = null;
                el2.ap = null;
                dw.aC = 0;
                return true;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        return false;
    }

    public void a(String string) {
        this.cW = string;
        this.bS.a = string;
        this.bV.a = string;
    }

    public void b() {
        this.bG = eq.I ? -1 : 0;
        dw.aC = 0;
        int n2 = 0;
        if (this.a == 0 || this.a == 16) {
            if (bA) {
                aw.ai = ez.e(aw.ai);
                bA = false;
            }
            n2 = aw.ai.a();
        } else {
            n2 = this.a == 15 ? aw.an.a() : (this.a == 9 ? aw.aj.a() : (this.a == 12 ? aw.al.a() : (this.a == 13 ? aw.ak.a() : this.bK.a())));
        }
        de.aX.a(0, this.bD * dw.aa - dw.V - dw.ab + 8, 0, 0);
        this.cT = new dt(this.X, this.Y, dw.U, dw.V, 0, 0, de.aX.g);
        this.ap = null;
        if (n2 == 0) {
            dw.ac = 0;
        } else if (!eq.I) {
            if (this.a == 8) {
                this.gU = this.cV == aU ? this.bY : (this.cV == aY ? this.cm : this.bS);
            } else if (this.a == 9 || this.a == 15) {
                if (aw.aj.a() > 0) {
                    this.gU = this.bY;
                }
            } else if (this.a == 12) {
                if (aw.al.a() > 0) {
                    this.gU = this.bY;
                }
            } else if (this.a == 0 || this.a == 16) {
                if (aw.ai.a() > 0) {
                    this.gU = this.bY;
                }
            } else if (this.a == 13 && aw.ak.a() > 0) {
                this.gU = this.bY;
            }
            this.gT = this.ak;
        }
        this.cY = 0;
        super.b();
    }

    public void c() {
        dw.ac = 0;
        this.bG = 0;
        super.c();
    }

    public void a(int n2, Object object) {
        Object var3_3 = null;
        s.a("commandPointer index = " + n2);
        t t2 = this.a == 15 ? aw.an : (this.a == 0 || this.a == 16 ? aw.ai : (this.a == 9 ? aw.aj : (this.a == 13 ? aw.ak : (this.a == 12 ? aw.al : this.bK))));
        if (this.bG < 0 && n2 > 0) {
            return;
        }
        if (dw.al == 0) {
            dw.aC = 0;
        }
        switch (n2) {
            case 43: {
                bg bg2 = (bg)t2.a(this.bG);
                if (bg2 != null) {
                    cs cs2 = (cs)object;
                    int n3 = 0;
                    short s2 = 1;
                    try {
                        if (cs2 != null) {
                            n3 = cs2.a;
                            s2 = cs2.c;
                        }
                    }
                    catch (Exception exception) {
                        eq.a(fq.B);
                        n3 = 0;
                        return;
                    }
                    short s3 = (short)bg2.V;
                    cs cs3 = new cs(s3, n3, s2, bg2.u);
                    aw.ao.a(cs3);
                    if (bg2.u == 4) {
                        bg bg3 = bg2.l();
                        bg3.N = s2;
                        aw.an.a(bg3);
                    } else if (bg2.u == 7) {
                        bg bg4 = bg2.n();
                        bg4.N = s2;
                        aw.an.a(bg4);
                    } else {
                        aw.an.a(bg2);
                    }
                }
                if (this.cU != null) {
                    this.cU.b();
                }
                eq.l();
                break;
            }
            case 41: {
                break;
            }
        }
        if (object != null) {
            object = null;
        }
    }

    public void a(int n2, int n3) {
        aw aw2 = null;
        s.a("commandPointer index = " + n2);
        t t2 = this.a == 15 ? aw.an : (this.a == 0 || this.a == 16 ? aw.ai : (this.a == 9 ? aw.aj : (this.a == 13 ? aw.ak : (this.a == 12 ? aw.al : this.bK))));
        if (this.bG < 0 && n2 > 0) {
            return;
        }
        if (dw.al == 0) {
            dw.aC = 0;
        }
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                aw2 = (aw)t2.a(this.bG);
                if (aw2 == null || aw2.f()) {
                    return;
                }
                if (this.cV == bg && (!eq.I || eq.I && s.l)) {
                    this.cH.a();
                    return;
                }
                if (aw2.ad != "") {
                    eq.c(aw2.ad, this.bV);
                    return;
                }
                if (aw2.u == 4 || aw2.u == 7) {
                    this.cS = new ds();
                    this.cS.a(fq.aU, this.bU, true, -1, aw2.q, fq.bp, aw2.j());
                    eq.x = this.cS;
                    break;
                }
                if (aw2.u == 3) {
                    this.bV.a = fq.at;
                    eq.c(fq.aP + "1 " + aw2.g + ". " + fq.de + aw2.q + aw2.j() + "?", this.bV);
                    break;
                }
                if (aw2.u == 11) {
                    if (aw2.af == 2) {
                        String string = aw2.g;
                        if (aw2.ag != null && aw2.ag.length() > 0) {
                            string = string + ": " + aw2.ag;
                        }
                        eq.a(string);
                        break;
                    }
                    gq.a().a(gr.C, (short)aw2.V, (short)1);
                    break;
                }
                if (aw2.u == 6) {
                    if (aw2.q > 0L) {
                        this.bV.a = fq.at;
                        eq.c(fq.aP + aw2.g + ". " + fq.de + aw2.q + aw2.j() + "?", this.bV);
                        break;
                    }
                    if (aw2.t == cx.g.cs) {
                        eq.a(fq.ew);
                        break;
                    }
                    this.bV.a = fq.bC;
                    eq.c(fq.bB, this.bV);
                    break;
                }
                if (aw2.u != 8) break;
                this.bV.a = fq.ab;
                eq.c(fq.ft, this.bV);
                break;
            }
            case 1: {
                aw aw3 = (aw)t2.a(this.bG);
                if (aw3 == null) {
                    return;
                }
                eq.c(fq.bB, new en(fq.bC, 6, this));
                break;
            }
            case 2: {
                bg bg2 = (bg)t2.a(this.bG);
                if (bg2 == null) {
                    return;
                }
                int n4 = 1;
                try {
                    n4 = Integer.parseInt(this.cS.a.l());
                }
                catch (Exception exception) {
                    n4 = 1;
                }
                gq.a().a((byte)this.bB, (short)bg2.V, (short)n4);
                eq.l();
                break;
            }
            case 3: 
            case 31: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null || aw2.f()) {
                    return;
                }
                gq.a().a((byte)this.bB, (short)aw2.V, (short)1);
                eq.l();
                break;
            }
            case 4: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null || aw2.f()) {
                    return;
                }
                eq.c(fq.aT + aw2.g + "?", this.bX);
                break;
            }
            case 5: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null || aw2.f()) {
                    return;
                }
                gq.a().a((byte)aw2.u, (short)aw2.V, (byte)0);
                dw.aC = 0;
                eq.l();
                break;
            }
            case 6: {
                bg bg3 = (bg)t2.a(this.bG);
                if (bg3 == null) {
                    return;
                }
                if (bg3.u == 5) {
                    eq.a(fq.gN);
                    return;
                }
                if (bg3.u == 4) {
                    if (bg3.O > 1 || cl.v[bg3.O].c <= 0) {
                        if (cx.s.c_(2, 4) && bg3.O == 0) {
                            ++cx.s.b;
                            cx.s.e();
                        }
                        if (bg3.O >= 2 || (bg3.O != 0 || cx.g.bD != cx.g.bE) && (bg3.O != 1 || cx.g.bF != cx.g.bG)) {
                            if (bg3.O == aw.c) {
                                if (!cx.g.aw()) {
                                    cx.b().k();
                                }
                            } else {
                                gq.a().f((short)bg3.V);
                                if (bg3.O < 2) {
                                    cl.v[bg3.O].c = 2000;
                                    cl.v[bg3.O].d = 2000;
                                    cl.v[bg3.O].b = s.a();
                                }
                            }
                        }
                    }
                } else {
                    int n5 = 0;
                    if (bg3.ab < 12) {
                        n5 = fl.V[bg3.ab];
                    }
                    if (n5 == -1) {
                        fi fi2;
                        Object object;
                        Object object2;
                        t t3 = new t("TabShopNew menu");
                        en en2 = new en(fq.aR, 12, 0, (ey)this);
                        aw aw4 = (aw)aw.ah.a("3");
                        if (aw4 != null && (object2 = ca.d((short)aw4.t)) != null && ((fi)object2).a != null) {
                            if (((fi)object2).b == 0 || ((fi)object2).c == 0) {
                                ((fi)object2).c = (short)p.b(((fi)object2).a.a);
                                ((fi)object2).b = (short)p.a(((fi)object2).a.a);
                            }
                            object = new fd(((fi)object2).a, ((fi)object2).b, ((fi)object2).c);
                            en2.a((fd)object);
                        }
                        object2 = new en(fq.aS, 12, 1, (ey)this);
                        object = (aw)aw.ah.a("9");
                        if (object != null && (fi2 = ca.d((short)((aw)object).t)) != null && fi2.a != null) {
                            if (fi2.b == 0 || fi2.c == 0) {
                                fi2.c = (short)p.b(fi2.a.a);
                                fi2.b = (short)p.a(fi2.a.a);
                            }
                            fd fd2 = new fd(fi2.a, fi2.b, fi2.c);
                            ((en)object2).a(fd2);
                        }
                        t3.a(en2);
                        t3.a(object2);
                        eq.t.a(t3, 2, fq.dE, false, null);
                    } else {
                        if (bg3.u == 7) {
                            gq.a().i((short)bg3.V);
                        } else {
                            gq.a().b((byte)bg3.V, (byte)n5);
                        }
                        if (cx.s.c_(3, 4)) {
                            ++cx.s.b;
                            cx.s.e();
                        }
                    }
                }
                dw.aC = 0;
                if (cx.s.c_(2, 5) || cx.s.c_(3, 5)) break;
                eq.l();
                break;
            }
            case 7: {
                aw2 = (aw)t2.a(this.bG);
                if (aw2 == null) {
                    return;
                }
                t t4 = new t("TabShopNew menu2");
                t4 = this.a(aw2);
                String string = fq.bA;
                if (this.cV == aU) {
                    string = fq.fu;
                }
                eq.t.a(t4, 2, string, false, null);
                if (!cx.s.c_(2, 9) && !cx.s.c_(2, 4) && !cx.s.c_(3, 4)) break;
                fm.v = true;
                break;
            }
            case 8: {
                t t5 = new t("TabShopNew menu3");
                for (int i2 = 0; i2 < 5; ++i2) {
                    en en3 = !eq.I ? (j.E ? new en(fq.ap + dg.X[i2], 9, i2, (ey)this) : new en(fq.ap + dg.W[i2], 9, i2, (ey)this)) : new en(fq.cI + (i2 + 1), 9, i2, (ey)this);
                    t5.a(en3);
                }
                eq.t.a(t5, 2, fq.ba, false, null);
                if (cx.s.a < 0 || !cx.s.c_(2, 9)) break;
                cx.s.b = 10;
                fm.v = true;
                break;
            }
            case 9: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null || aw2.O > 1) {
                    return;
                }
                if (n3 == 2) {
                    eq.a(fq.eJ);
                    return;
                }
                cl.z[cl.d][n3].a(aw2.V, fw.g, aw2.O);
                em.j();
                if (cx.s.a < 0 || !cx.s.c_(2, 9) && !cx.s.c_(2, 10)) break;
                cx.s.b = 11;
                cx.s.e();
                break;
            }
            case 10: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null || aw2.f()) {
                    return;
                }
                gq.a().a((byte)aw2.u, (short)aw2.V, (byte)1);
                if (eq.I) {
                    this.bG = -1;
                }
                dw.aC = 0;
                eq.l();
                break;
            }
            case 11: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null || aw2.f()) {
                    return;
                }
                int n6 = 0;
                if (aw2.u == 3) {
                    n6 = (1 + aw2.ac / bu) * bt * (100 + aw2.U * bv) / 100;
                    if (n6 > bx) {
                        n6 = bx;
                    }
                } else {
                    n6 = aw2.u == 5 ? aw2.N * bw : bs;
                }
                if (aw2.u == 3) {
                    if (aw2.U == 0) {
                        n6 = 1;
                    }
                    if (aw2.U == 1) {
                        n6 = 3;
                    }
                }
                eq.c(fq.cb + aw2.g + "? " + fq.de + n6 + " " + fq.cl + ".", this.cb);
                break;
            }
            case 12: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null) break;
                if (n3 == 0) {
                    gq.a().b((byte)aw2.V, (byte)3);
                    break;
                }
                if (n3 != 1) break;
                gq.a().b((byte)aw2.V, (byte)9);
                break;
            }
            case 13: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 != null) {
                    int n7 = 1;
                    if (aw2.u == 4 || aw2.u == 7) {
                        try {
                            n7 = Integer.parseInt(this.cS.a.l());
                        }
                        catch (Exception exception) {
                            n7 = 1;
                        }
                    }
                    gq.a().a(bm, (short)aw2.V, (byte)aw2.u, (short)n7);
                    if (eq.I) {
                        this.bG = -1;
                    }
                }
                eq.l();
                break;
            }
            case 14: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 != null) {
                    int n8 = 1;
                    if (aw2.u == 4 || aw2.u == 7) {
                        try {
                            n8 = Integer.parseInt(this.cS.a.l());
                        }
                        catch (Exception exception) {
                            n8 = 1;
                        }
                    }
                    gq.a().a(bn, (short)aw2.V, (byte)aw2.u, (short)n8);
                    if (eq.I) {
                        this.bG = -1;
                    }
                }
                eq.l();
                break;
            }
            case 15: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null || aw2.u != 4 && aw2.u != 7) break;
                this.cS = new ds();
                this.cS.a(fq.eN, this.cc, true, fq.fg);
                eq.x = this.cS;
                break;
            }
            case 16: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null || aw2.u != 4 && aw2.u != 7) break;
                this.cS = new ds();
                this.cS.a(fq.eO, this.cd, true, fq.ek);
                eq.x = this.cS;
                break;
            }
            case 17: {
                t t6 = new t("TabShopNew menusell");
                t6.a(new en(fq.eR, 19, 0, (ey)this));
                t6.a(new en(fq.eQ, 19, 1, (ey)this));
                eq.t.a(t6, 2, fq.ca, false, null);
                break;
            }
            case 18: {
                for (int i3 = 0; i3 < aw.ai.a(); ++i3) {
                    bg bg4 = (bg)aw.ai.a(i3);
                    if (n3 == 0) {
                        if (bg4.u != 3 || bg4.U != 0 || bg4.A != 0) continue;
                        gq.a().a((byte)bg4.u, (short)bg4.V, (byte)1);
                        continue;
                    }
                    if (n3 != 1 || bg4.u != 3 || bg4.U != 1 || bg4.A != 0) continue;
                    gq.a().a((byte)bg4.u, (short)bg4.V, (byte)1);
                }
                if (eq.I) {
                    this.bG = -1;
                }
                eq.l();
                break;
            }
            case 19: {
                int n9 = 0;
                for (int i4 = 0; i4 < aw.ai.a(); ++i4) {
                    bg bg5 = (bg)aw.ai.a(i4);
                    if (n3 == 0) {
                        if (bg5.u != 3 || bg5.U != 0) continue;
                        ++n9;
                        continue;
                    }
                    if (n3 != 1 || bg5.u != 3 || bg5.U != 1) continue;
                    ++n9;
                }
                if (n9 == 0) {
                    if (n3 == 0) {
                        eq.a(fq.eS);
                        break;
                    }
                    if (n3 != 1) break;
                    eq.a(fq.eT);
                    break;
                }
                if (n3 == 0) {
                    eq.c(fq.cb + n9 + fq.eU, new en(fq.ca, 18, 0, (ey)this));
                    break;
                }
                if (n3 != 1) break;
                eq.c(fq.cb + n9 + fq.eV, new en(fq.ca, 18, 1, (ey)this));
                break;
            }
            case 20: {
                aw2 = (bg)aw.ai.a(this.bG);
                if (aw2 == null) break;
                gq.a().b((byte)0, (short)aw2.V, (byte)aw2.u);
                if (dw.al <= 0) break;
                this.bG = -1;
                dw.aC = 0;
                break;
            }
            case 21: {
                aw2 = (bg)aw.ai.a(this.bG);
                if (aw2 == null) break;
                byte by2 = bi.c(aw2.V) ? (byte)6 : 1;
                gq.a().b(by2, (short)aw2.V, (byte)aw2.u);
                if (dw.al <= 0) break;
                this.bG = -1;
                dw.aC = 0;
                break;
            }
            case 22: {
                gq.a().k((byte)8);
                eq.a(fq.aQ, new en(fq.ac, -1));
                break;
            }
            case 23: {
                aw2 = (bg)aw.ai.a(this.bG);
                if (aw2 == null) break;
                gq.a().b((byte)0, (short)aw2.V);
                break;
            }
            case 24: {
                aw2 = (bg)aw.ai.a(this.bG);
                if (aw2 == null) break;
                gq.a().a((byte)2, 0, (short)aw2.V);
                break;
            }
            case 25: {
                s.a("Deposit pet ------- ");
                aw2 = (aw)t2.a(this.bG);
                if (aw2 != null) {
                    int n10 = 1;
                    gq.a().b(bq, (short)aw2.V, (byte)aw2.u, (short)n10);
                    s.b("ap trung " + aw2.V + " " + aw2.u + " " + n10);
                    if (eq.I) {
                        this.bG = -1;
                    }
                }
                eq.l();
                break;
            }
            case 26: {
                s.a("withdraw pet ------- ");
                aw2 = (aw)t2.a(this.bG);
                if (aw2 != null) {
                    boolean bl2 = true;
                    gq.a().b(bp, (short)aw2.V, (byte)aw2.u, (short)(bl2 ? 1 : 0));
                    if (eq.I) {
                        this.bG = -1;
                    }
                } else {
                    s.b("null cmnr");
                }
                eq.l();
                break;
            }
            case 27: {
                if (this.bM == null) {
                    return;
                }
                aw2 = (aw)t2.a(this.bG);
                gq.a().a((short)this.bM.V, (short)aw2.V, (byte)aw2.u, dy.aM);
                break;
            }
            case 28: {
                aw2 = (aw)t2.a(this.bG);
                if (aw2 == null || aw2.u != 9) break;
                eq.a((ci)aw2, (byte)0);
                break;
            }
            case 29: {
                aw2 = (aw)aw.ak.a(this.bG);
                if (aw2 != null && aw2.u == 9) {
                    eq.a((ci)aw2, (byte)0);
                }
                t t7 = new t("TabShopNew vectab");
                el el2 = new el(aw.ai, 0, fq.gK, -1, ba);
                el2.bM = dy.aL;
                t7.a(el2);
                eq.D = new dl();
                eq.D.a = 0;
                eq.D.a(t7);
                eq.D.a(eq.b);
                break;
            }
            case 30: {
                aw2 = (bg)aw.ai.a(this.bG);
                if (aw2 == null) break;
                gq.a().b((byte)4, (short)aw2.V, (byte)aw2.u);
                if (dw.al <= 0) break;
                this.bG = -1;
                dw.aC = 0;
                break;
            }
            case 32: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null || aw2.f()) {
                    return;
                }
                t t8 = new t("TabShopNew menu4");
                String string = fq.aP + " " + 10 + " " + aw2.g + " " + fq.de + " " + aw2.q * 10L + " " + (aw2.Z == 0 ? fq.cl : fq.cm);
                t8.a(new en(fq.hf, 34, 10, (ey)this));
                t8.a(new en(fq.aC, 35, this));
                eq.a(string, t8);
                break;
            }
            case 33: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null || aw2.f()) {
                    return;
                }
                t t9 = new t("TabShopNew menu5");
                String string = fq.aP + " " + 30 + " " + aw2.g + " " + fq.de + " " + aw2.q * 30L + " " + (aw2.Z == 0 ? fq.cl : fq.cm);
                t9.a(new en(fq.hf, 34, 30, (ey)this));
                t9.a(new en(fq.aC, 35, this));
                eq.a(string, t9);
                break;
            }
            case 34: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null || aw2.f()) {
                    return;
                }
                gq.a().a((byte)this.bB, (short)aw2.V, (short)n3);
                eq.l();
                break;
            }
            case 35: {
                eq.l();
                break;
            }
            case 36: 
            case 40: {
                bg bg6 = (bg)aw.ai.a(this.bG);
                if (bg6 == null) break;
                ek.bm = bg6;
                ek.bZ = 1;
                if (dw.al <= 0) break;
                this.bG = -1;
                dw.aC = 0;
                break;
            }
            case 37: {
                bg bg7 = (bg)aw.ai.a(this.bG);
                if (bg7 == null) break;
                if (ek.bQ.a() > this.bN) {
                    eq.a(fq.P);
                    return;
                }
                ek.b(bg7);
                if (dw.al <= 0) break;
                this.bG = -1;
                dw.aC = 0;
                break;
            }
            case 38: {
                ek.bQ.b();
                ek.bm = null;
                bg bg8 = (bg)aw.ai.a(this.bG);
                if (bg8 == null) break;
                if (bg8.N < this.bN) {
                    eq.a(fq.O);
                    return;
                }
                for (int i5 = 0; i5 < this.bN; ++i5) {
                    ek.b(bg8);
                    if (dw.al <= 0) continue;
                    this.bG = -1;
                    dw.aC = 0;
                }
                break;
            }
            case 39: {
                aw2 = (bg)t2.a(this.bG);
                if (aw2 == null) {
                    return;
                }
                if (this.cV == bd) {
                    if (!ek.b(aw2)) break;
                    ek.a(aw2);
                    break;
                }
                if (this.cV != be) break;
                ek.bQ.b();
                break;
            }
            case 41: {
                this.cS = new ds();
                String[] stringArray = new String[]{fq.D};
                this.cS.a(stringArray, this.cE, (short)-1, (short)0, fq.E);
                eq.x = this.cS;
                break;
            }
            case 42: {
                bg bg9 = (bg)t2.a(this.bG);
                if (bg9 == null) {
                    return;
                }
                int n11 = 1;
                int n12 = 1;
                String[] stringArray = this.cS.b();
                if (stringArray != null) {
                    try {
                        if (stringArray.length == 1) {
                            if (stringArray[0] != null) {
                                n11 = Integer.parseInt(stringArray[0]);
                            }
                        } else if (stringArray.length == 2) {
                            if (stringArray[0] != null) {
                                n11 = Integer.parseInt(stringArray[0]);
                            }
                            if (stringArray[1] != null) {
                                n12 = Integer.parseInt(stringArray[1]);
                            }
                        }
                    }
                    catch (Exception exception) {
                        eq.a(fq.B);
                        n11 = 1;
                        return;
                    }
                }
                String string = fq.C + bg9.g + " " + fq.de + " " + bg.a((long)n11) + " " + fq.cl + " ?";
                if (n12 > 1) {
                    string = fq.C + " " + n12 + " " + bg9.g + " " + fq.de + " " + bg.a((long)n11) + " " + fq.cl + " ?";
                }
                cs cs2 = new cs();
                cs2.a = n11;
                cs2.c = (short)n12;
                t t10 = new t();
                t10.a(new en(fq.hf, 43, cs2, (ey)this));
                t10.a(new en(fq.aC, 35, this));
                eq.a(string, t10);
                break;
            }
            case 44: {
                this.cS = new ds();
                this.cS.a(fq.z, this.cG, false, -1, 0L, "");
                eq.x = this.cS;
                break;
            }
            case 45: {
                gq.a().a(0, aw.ao, this.cS.a.l(), (short)0, 0, (byte)0);
                eq.l();
                if (this.cU == null) break;
                this.cU.b();
                this.cU.a(this.cJ);
                this.a(this.cU);
                break;
            }
            case 46: {
                bg bg10 = (bg)t2.a(this.bG);
                if (bg10 == null) break;
                if (bg10.u == 3) {
                    gq.a().a(2, null, "", bO, bg10.V, (byte)bg10.u);
                    break;
                }
                if (bg10.u == 7) {
                    gq.a().a(2, null, "", bO, bg10.V, (byte)bg10.u);
                    break;
                }
                if (bg10.u != 4) break;
                gq.a().a(2, null, "", bO, bg10.V, (byte)bg10.u);
                break;
            }
            case 47: {
                aw.ao.b();
                aw.an.b();
                break;
            }
            case 48: {
                gq.a().a(4, null, "", (short)0, 0, (byte)0);
                break;
            }
            case 49: {
                this.bI = new ds();
                this.bI.a(fq.gf, new en(fq.aE, 50, this), false, fq.gq);
                eq.x = this.bI;
                break;
            }
            case 50: {
                this.bJ = this.bI.a.l();
                if (this.bJ == null || this.bJ.length() <= 0) break;
                eq.c(fq.ge + " (" + fq.gh + bz + " " + fq.cm + ")" + fq.gp + "\n" + this.bJ, new en(fq.aE, 51, this));
                break;
            }
            case 51: {
                gq.a().c(this.bJ);
                eq.l();
                break;
            }
            case 52: {
                bg bg11 = (bg)aw.ai.a(this.bG);
                if (bg11 != null) {
                    if (ek.bm != null) {
                        ek.bm = null;
                    }
                    gq.a().c((byte)0, (short)bg11.V, (byte)bg11.u);
                }
                this.cU.b();
                break;
            }
            case 53: {
                bg bg12 = (bg)aw.ai.a(this.bG);
                if (bg12 != null) {
                    gq.a().c((byte)1, (short)bg12.V, (byte)bg12.u);
                }
                this.cU.b();
                break;
            }
            case 54: {
                bg bg13 = (bg)aw.ai.a(this.bG);
                if (bg13 != null) {
                    ek.bm = bg13;
                    gq.a().c((byte)0, (short)bg13.V, (byte)bg13.u);
                }
                this.cU.b();
                break;
            }
            case 55: {
                this.cS = new ds();
                String[] stringArray = new String[]{fq.D, fq.fX};
                this.cS.a(stringArray, this.cE, (short)-1, (short)0, fq.E);
                eq.x = this.cS;
                break;
            }
            case 56: {
                this.cY = (byte)(this.cY + 1);
                if (this.cY > bQ - 1) {
                    this.cY = 0;
                }
                if (eq.I) break;
                if (this.cY == 0) {
                    this.bG = 0;
                }
                if (this.cY != 1) break;
                this.bG = 42;
                break;
            }
            case 57: {
                bg bg14 = (bg)t2.a(this.bG);
                if (bg14 == null) break;
                gq.a().b((byte)6, (byte)bg14.u, (short)bg14.V);
            }
        }
    }

    public t a(aw aw2) {
        t t2 = new t("TabShopNew menu7");
        if (this.a == 9 && (bQ = (byte)(cl.B / 42)) == 1 && aw.aj.a() > 42) {
            bQ = (byte)2;
        }
        if (this.a == 0) {
            bQ = (byte)(cl.A / 42);
        }
        if (this.a != 8 && bQ > 1) {
            t2.a(this.cQ);
        }
        if (this.cV == bj) {
            t2.a(this.cP);
            return t2;
        }
        if (this.cV == bi) {
            return t2;
        }
        if (this.cV == bj) {
            return t2;
        }
        if (cx.g.aw()) {
            t2.a(this.cJ);
            t2.a(this.cK);
            return t2;
        }
        if (this.cV == bg) {
            t2.a(this.cH);
            return t2;
        }
        if (this.a == 15) {
            t2.a(this.cF);
            t2.a(this.cI);
            return t2;
        }
        if (this.a == 16) {
            if (aw.an.a() > 0) {
                for (int i2 = 0; i2 < aw.an.a(); ++i2) {
                    bg bg2 = (bg)aw.an.a(i2);
                    if (bg2.V != aw2.V) continue;
                    return t2;
                }
            }
            if (aw2.u == 3) {
                t2.a(this.cD);
            } else {
                t2.a(this.cO);
            }
        } else if (this.a == 0 && !this.bP) {
            if (this.cV == bg) {
                t2.a(this.cH);
            } else if (this.cV == bf) {
                if (aw2.u == 7 && aw2.B == aw.b) {
                    t2.a(this.cA);
                }
                if (aw2.u == 3) {
                    t2.a(this.cy);
                }
            } else if (this.cV == bh) {
                if (aw2.u == 7) {
                    if (ek.bQ.a() > 0) {
                        bg bg3 = (bg)ek.bQ.a(0);
                        if (bg3.V == aw2.V) {
                            t2.a(this.cN);
                            return t2;
                        }
                    }
                    t2.a(this.cM);
                }
            } else if (this.cV == be) {
                if (aw2.u == 7 && aw2.B == aw.a) {
                    if (!ek.b(aw2)) {
                        t2.a(this.cz);
                    }
                    if (ek.b(aw2)) {
                        t2.a(this.cB);
                    }
                }
            } else if (this.cV == bd) {
                if (aw2.u == 3) {
                    if (!(br || ek.bm != null && ek.bm.V == aw2.V && ek.bm.u == aw2.u)) {
                        t2.a(this.cx);
                    }
                } else if (aw2.u == 7 && aw2.B == 49) {
                    t2.a(this.cA);
                    if (ek.b(aw2)) {
                        t2.a(this.cB);
                    }
                }
            } else if (this.cV == aT) {
                if (aw2.u == 3) {
                    if (!br) {
                        if (ek.bm == null || ek.bm.V != aw2.V || ek.bm.u != aw2.u) {
                            t2.a(this.ch);
                        } else {
                            t2.a(this.ci);
                        }
                    }
                } else if (aw2.u == 7) {
                    if (aw2.B == 11) {
                        if (!br) {
                            if (!ek.bE) {
                                ek.bW = aw2;
                                t2.a(this.ch);
                            } else {
                                t2.a(this.ci);
                            }
                        }
                    } else if (bi.c((short)aw2.V) && br) {
                        if (ek.bm == null || ek.bm.V != aw2.V || ek.bm.u != aw2.u) {
                            t2.a(this.ct);
                        } else {
                            t2.a(this.ci);
                        }
                    }
                }
            } else if (this.cV == aW) {
                if (aw2.u == 3) {
                    t2.a(this.ck);
                }
            } else if (this.cV == aS) {
                if (aw2.u != 5) {
                    if (aw2.u == 4 || aw2.u == 7) {
                        t2.a(this.cf);
                    } else {
                        t2.a(this.cd);
                    }
                }
            } else if (this.cV == aZ) {
                if (aw2.u == 3 && aw2.ab == 14) {
                    t2.a(this.cn);
                }
            } else if (this.cV == aX) {
                if (aw2.u == 3 && aw2.ab == 7) {
                    t2.a(this.cl);
                }
            } else if (this.cV == ba) {
                t2.a(this.cp);
            } else {
                if (eq.b == eq.C && aw2.y == 1) {
                    t2.a(this.ca);
                    if (aw2.u == 3) {
                        t2.a(this.cg);
                    }
                }
                if (eq.b != eq.C) {
                    t2.a(this.bT);
                    if (aw2.u == 4 && aw2.O < 2) {
                        t2.a(this.bZ);
                    }
                }
                if (eq.b == eq.B) {
                    t2.a(this.bW);
                }
            }
        } else if (this.a == 9) {
            if (aw2.u == 4 || aw2.u == 7) {
                t2.a(this.ce);
            } else {
                t2.a(this.cc);
            }
        } else if (this.a != 15) {
            if (this.a == 13) {
                if (this.cV == aZ && aw2.u == 9) {
                    t2.a(this.cr);
                    t2.a(this.co);
                }
            } else if (this.a == 12) {
                t2.a(this.bT);
            } else {
                t t3;
                this.bS.a = fq.at;
                if (this.bB == gr.g) {
                    this.bS.a = this.cW;
                }
                if (aw2.u == 6 && aw2.q <= 0L) {
                    this.bS.a = fq.bC;
                }
                if (aw2.u == 11 && aw2.af > 0) {
                    this.bS.a = fq.bC;
                }
                if (this.cV == aY) {
                    t2.a(this.cm);
                } else if (!(this.cV == bc || this.bP || (aw2 = (aw)(t3 = this.bK).a(this.bG)) == null && aw2.f())) {
                    if (aw2.u == 4 || aw2.u == 7) {
                        t2.a(this.cu);
                        t2.a(this.cv);
                        t2.a(this.cw);
                        t2.a(this.cC);
                    } else {
                        t2.a(this.bS);
                    }
                }
                if (this.cV == aU) {
                    this.bS.a = fq.ab;
                    t2.a(this.cj);
                }
            }
        }
        if (this.a == 0) {
            t2.a(this.cR);
        }
        return t2;
    }

    public void b(n n2) {
        cs cs2;
        Object object;
        int n3;
        t t2 = this.a == 15 ? aw.an : (this.a == 0 || this.a == 16 ? aw.ai : (this.a == 9 ? aw.aj : (this.a == 13 ? aw.ak : (this.a == 12 ? aw.al : this.bK))));
        eq.a(n2);
        n2.a(this.X - dw.ab, this.Y, dw.U + dw.ab * 2, dw.V - dw.ab / 2 + 1);
        n2.e();
        n2.b(this.X - dw.ab, this.Y, dw.U + dw.ab * 2, dw.V - dw.ab / 2 + 1);
        n2.a(-de.aX.b, -de.aX.c);
        int n4 = t2.a();
        if (n4 > 42) {
            n4 = 42;
        }
        if (this.cX) {
            n4 = this.bK.a();
        }
        int n5 = n4 * this.cY;
        for (n3 = 0; n3 < n4; ++n3) {
            bg bg2;
            object = (aw)t2.a(n3 + n5);
            if (object == null) continue;
            if (((aw)object).u == 7) {
                bg bg3 = aw.c(((aw)object).V);
                if (bg3 != null) {
                    ((aw)object).a(bg3.g, bg3.t, 7, ((aw)object).q, ((aw)object).Z, bg3.h, (short)bg3.Y, bg3.B, (short)1, bg3.y, bg3.z);
                    ((aw)object).f(bg3.U);
                    ((aw)object).a(n2, this.X + dw.aa / 2 + n3 % this.bC * dw.aa, this.Y + dw.aa / 2 + n3 / this.bC * dw.aa, dw.aa, 0, 0);
                } else {
                    aw.d(((aw)object).V);
                }
            } else {
                ((aw)object).a(n2, this.X + dw.aa / 2 + n3 % this.bC * dw.aa, this.Y + dw.aa / 2 + n3 / this.bC * dw.aa, dw.aa, 0, 0);
            }
            if (((aw)object).p > 0) {
                n2.a(ey.hh, 0, 0, dw.aa - 1, dw.aa - 1, 0, this.X + dw.aa / 2 + n3 % this.bC * dw.aa, this.Y + dw.aa / 2 + n3 / this.bC * dw.aa, 3, true);
            }
            if (this.a == 16 && !cx.g.aw() && aw.an.a() > 0) {
                for (int i2 = 0; i2 < aw.an.a(); ++i2) {
                    bg2 = (bg)aw.an.a(i2);
                    if (bg2.V != ((aw)object).V) continue;
                    n2.a(-2737107);
                    n2.b(this.X + dw.aa / 2 + n3 % this.bC * dw.aa - dw.aa / 2 + 4, this.Y + dw.aa / 2 + n3 / this.bC * dw.aa - dw.aa / 2 + 4, dw.aa - 8, dw.aa - 8, true);
                }
            }
            if (this.cV == bj || this.cV == bh || this.cV == bd || this.cV == be || this.cV == bf) {
                if (ek.bm != null && ((aw)object).V == ek.bm.V && ((aw)object).u == ek.bm.u) {
                    n2.a(-397307);
                    n2.b(this.X + dw.aa / 2 + n3 % this.bC * dw.aa - dw.aa / 2 + 4, this.Y + dw.aa / 2 + n3 / this.bC * dw.aa - dw.aa / 2 + 4, dw.aa - 8, dw.aa - 8, true);
                }
                if (ek.bQ.a() > 0) {
                    for (int i3 = 0; i3 < ek.bQ.a(); ++i3) {
                        bg2 = (bg)ek.bQ.a(i3);
                        n2.a(-397307);
                        if (bg2 == null || ((aw)object).B != aw.a && ((aw)object).B != aw.b && this.cV != bh || ((aw)object).V != bg2.V || ((aw)object).u != bg2.u) continue;
                        n2.b(this.X + dw.aa / 2 + n3 % this.bC * dw.aa - dw.aa / 2 + 4, this.Y + dw.aa / 2 + n3 / this.bC * dw.aa - dw.aa / 2 + 4, dw.aa - 8, dw.aa - 8, true);
                    }
                }
            } else if (this.cV == aT) {
                if (ek.bm != null && (((aw)object).V == ek.bm.V && ((aw)object).u == ek.bm.u || ((aw)object).u == 7 && ((aw)object).B == 11 && ek.bE)) {
                    n2.a(-397307);
                    n2.b(this.X + dw.aa / 2 + n3 % this.bC * dw.aa - dw.aa / 2 + 4, this.Y + dw.aa / 2 + n3 / this.bC * dw.aa - dw.aa / 2 + 4, dw.aa - 8, dw.aa - 8, true);
                }
            } else if (this.cV == aW) {
                if (ek.bo != null && ((aw)object).V == ek.bo.V && ((aw)object).u == ek.bo.u) {
                    n2.a(-397307);
                    n2.b(this.X + dw.aa / 2 + n3 % this.bC * dw.aa - dw.aa / 2 + 4, this.Y + dw.aa / 2 + n3 / this.bC * dw.aa - dw.aa / 2 + 4, dw.aa - 8, dw.aa - 8, true);
                }
                if (ek.bn != null && ((aw)object).V == ek.bn.V && ((aw)object).u == ek.bn.u) {
                    n2.a(-2737107);
                    n2.b(this.X + dw.aa / 2 + n3 % this.bC * dw.aa - dw.aa / 2 + 4, this.Y + dw.aa / 2 + n3 / this.bC * dw.aa - dw.aa / 2 + 4, dw.aa - 8, dw.aa - 8, true);
                }
            } else if (this.cV == aX && ek.bp != null && ((aw)object).V == ek.bp.V && ((aw)object).u == ek.bp.u) {
                n2.a(-397307);
                n2.b(this.X + dw.aa / 2 + n3 % this.bC * dw.aa - dw.aa / 2 + 4, this.Y + dw.aa / 2 + n3 / this.bC * dw.aa - dw.aa / 2 + 4, dw.aa - 8, dw.aa - 8, true);
            }
            if (((aw)object).u != 4 || ((aw)object).O >= 2 || this.a != 0 || cl.v[((aw)object).O].c <= 0) continue;
            n2.a(ey.hh, 0, 0, dw.aa - 1, dw.aa - 1, 0, this.X + dw.aa / 2 + n3 % this.bC * dw.aa, this.Y + dw.aa / 2 + n3 / this.bC * dw.aa, 3, false);
        }
        n2.a(dw.ax[1]);
        n2.b(this.X, this.Y, dw.U, dw.aa * this.bD, true);
        for (n3 = 0; n3 < this.bC / 2; ++n3) {
            n2.b(this.X + dw.aa + n3 * dw.aa * 2, this.Y, (int)dw.aa, dw.aa * this.bD, true);
        }
        for (n3 = 0; n3 < this.bD / 2; ++n3) {
            n2.b(this.X, this.Y + dw.aa + n3 * dw.aa * 2, dw.U, (int)dw.aa, true);
        }
        if (this.bG > -1 && dw.ac == 1) {
            n2.a(dw.ax[2]);
            n2.b(this.X + (this.bG - this.cY * 42) % this.bC * dw.aa + 1, this.Y + (this.bG - this.cY * 42) / this.bC * dw.aa + 1, dw.aa - 2, dw.aa - 2, true);
            n2.a(dw.ax[3]);
            n2.b(this.X + (this.bG - this.cY * 42) % this.bC * dw.aa, this.Y + (this.bG - this.cY * 42) / this.bC * dw.aa, (int)dw.aa, (int)dw.aa, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
        if (!eq.t.a && eq.x == null && eq.y == null && dw.ac == 1 && dw.aC > dw.ao) {
            this.a(n2, false);
            if (this.cU != null) {
                for (n3 = 0; n3 < this.cU.a(); ++n3) {
                    object = (en)this.cU.a(n3);
                    ((en)object).a(n2, ((en)object).r, ((en)object).s);
                }
            }
        }
        if (cx.s.a >= 0) {
            aw aw2 = null;
            if (this.bG > -1 && dw.ac == 1) {
                aw2 = (aw)t2.a(this.bG);
            }
            if (!eq.t.a && eq.x == null && eq.y == null) {
                cx.s.a(n2, aw2, this.a);
            }
        }
        if (this.cV == bk) {
            aw aw3 = null;
            if (this.bG > -1 && this.bG < t2.a() && dw.ac == 1) {
                aw3 = (aw)t2.a(this.bG);
            }
            this.bS.a = aw3 != null && aw3.u == 11 ? (aw3.af > 0 ? fq.bC : fq.at) : fq.at;
            if (!eq.K) {
                eq.a(n2);
                if (aw3 != null && aw3.u == 11) {
                    cx.g.a(n2, eq.ag, eq.af / 10 + 15, aw3.ae, aw3.t);
                } else {
                    cx.g.a(n2, eq.ag, eq.af / 10 + 15, -1, -1);
                }
            }
        }
        if (!eq.K && this.cV == aR) {
            aw aw4 = null;
            if (this.bG > -1 && dw.ac == 1) {
                aw4 = (aw)t2.a(this.bG);
            }
            int n6 = cx.g.cs;
            if (aw4 != null) {
                n6 = aw4.t;
            }
            this.a(n2, n6);
        }
        if (!cx.g.aw() && this.a == 15 && this.bG >= 0 && this.bG < aw.ao.a() && (cs2 = (cs)aw.ao.a(this.bG)) != null) {
            m.y.a(n2, fq.bt + ": " + bg.a((long)cs2.a) + " " + fq.cl, this.X, this.Y + dw.aa * 6, 0, false);
        }
    }

    public void h() {
        if (this.a != aQ && this.a != 16 && this.a != 9 && this.a != 13 && this.cY != 0) {
            this.cY = 0;
        }
        if (cx.s.a > 0) {
            cx.s.g();
        }
        if (dw.ac == 1) {
            if (this.ap != null) {
                this.ap.d();
            }
            if (eq.I) {
                this.cT.d();
            } else {
                de.aX.a();
            }
            t t2 = this.a == 15 ? aw.an : (this.a == 0 || this.a == 16 ? aw.ai : (this.a == 9 ? aw.aj : (this.a == 12 ? aw.al : this.bK)));
            if (t2.a() == 0) {
                dw.ac = 0;
                return;
            }
            if (this.bG >= t2.a()) {
                if (eq.I) {
                    this.bG = -1;
                    this.cU = null;
                } else {
                    this.bG = t2.a() - 1;
                }
            }
            if (this.a != aU) {
                this.a(t2, this.bG);
            }
        } else {
            dw.aC = 0;
        }
        if (this.cY == 0 && this.bG > 42 && !this.cX) {
            this.bG = -1;
        }
    }

    public void a(t t2, int n2) {
        if (dw.aC < dw.ao + 2 && ++dw.aC == dw.ao) {
            this.g();
        }
        if (this.aD == null && n2 >= 0 && n2 < t2.a()) {
            aw aw2 = (aw)t2.a(n2);
            if (aw2.u != 5) {
                if (aw2.k == null) {
                    if (aw2.o % 100 == 3) {
                        if (this.a == 0 || this.a == 16) {
                            gq.a().a((byte)0, (byte)aw2.V);
                        }
                        ++aw2.o;
                    } else {
                        ++aw2.o;
                    }
                } else {
                    this.aO = aw2.M;
                    this.aD = aw2.k;
                    this.aG = aw2.m;
                    this.b(aw2);
                }
            }
        }
    }

    public void a_() {
        t t2 = this.a == 15 ? aw.an : (this.a == 0 || this.a == 16 ? aw.ai : (this.a == 9 ? aw.aj : (this.a == 12 ? aw.al : this.bK)));
        if (dw.ac == 1) {
            int n2 = this.bG;
            boolean bl2 = false;
            if (this.ap != null) {
                if (eq.ax[2]) {
                    this.ap.h = this.ap.h > 0 ? (this.ap.h -= eq.aj) : 0;
                    eq.g(2);
                } else if (eq.ax[8]) {
                    this.ap.h = this.ap.h < this.ap.l ? (this.ap.h += eq.aj) : this.ap.l;
                    eq.g(8);
                }
            } else if (eq.ax[2]) {
                this.bG -= this.bC;
                eq.g(2);
                bl2 = true;
            } else if (eq.ax[8]) {
                this.bG += this.bC;
                eq.g(8);
                bl2 = true;
            }
            if (eq.ax[4]) {
                if (this.bG % this.bC == 0 && this.cY == 0) {
                    dw.ac = 0;
                } else {
                    --this.bG;
                }
                if (this.cY == 1 && this.bG == 41) {
                    this.cY = (byte)(this.cY - 1);
                }
                if (this.cY == 2 && this.bG == 82) {
                    this.cY = (byte)(this.cY - 1);
                }
                eq.g(4);
                bl2 = true;
            } else if (eq.ax[6]) {
                ++this.bG;
                eq.g(6);
                if (bQ > 1 && this.bG > 0 && this.bG % 42 == 0) {
                    this.cY = (byte)(this.cY + 1);
                    if (this.cY > bQ - 1) {
                        this.cY = 0;
                        this.bG = 0;
                    }
                }
                bl2 = true;
            }
            if (bl2) {
                this.ap = null;
                this.bG = this.a(this.bG, t2.a() - 1, false);
                if (!(eq.I || this.a != 0 && this.a != 16 && this.a != 9 && this.a != 15)) {
                    this.gU = this.bY;
                }
                dl.g = 10;
            }
            if (n2 != this.bG) {
                de.aX.c(0, (this.bG / this.bC - 1) * dw.aa);
                dw.aC = 0;
            }
        }
        super.a_();
    }

    public void g() {
        try {
            bg bg2;
            this.aD = null;
            this.aE = null;
            this.aF = null;
            t t2 = this.a == 15 ? aw.an : (this.a == 0 || this.a == 16 ? aw.ai : (this.a == 9 ? aw.aj : (this.a == 12 ? aw.al : this.bK)));
            if (this.bG >= t2.a() || this.bG < 0) {
                if (this.bG > t2.a() - 1) {
                    this.bG = t2.a() - 1;
                }
                dw.aC = 0;
                return;
            }
            aw aw2 = (aw)t2.a(this.bG);
            if (aw2 != null && aw2.f()) {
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
            if (aw2.u == 7 && (bg2 = aw.c(aw2.V)) != null) {
                this.aL = bg2.U;
                if (this.a == 15 && aw2.K) {
                    this.aF = aw2.l;
                    this.aI = aw2.n;
                }
            }
            this.aO = aw2.M;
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
                if (n2 * eq.aj > dw.W - this.bH) {
                    this.ap = new dt(dw.am, dw.an, dw.al, dw.W, 0, 0, n2 * eq.aj - (dw.W - this.bH));
                } else if (eq.I) {
                    this.ap = new dt(dw.am, dw.an, dw.al, dw.W, 0, 0, 0);
                }
                this.c(aw2);
                return;
            }
            this.aK = aw2.s;
            this.b(aw2);
            this.aM = this.bG % this.bC < 2 ? this.X + dw.aa / 2 + this.bG % this.bC * dw.aa : (this.bG % this.bC < 5 ? this.X + dw.aa / 2 + this.bG % this.bC * dw.aa - this.aK / 2 : this.X + dw.aa / 2 + this.bG % this.bC * dw.aa - this.aK);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void b(aw aw2) {
        int n2 = 0;
        if (de.aX.c > 0) {
            n2 = de.aX.c / dw.aa;
        }
        int n3 = 1;
        this.aD = aw2.k;
        this.aO = aw2.M;
        this.aG = aw2.m;
        if (aw2.k != null) {
            n3 += this.aD.length;
        }
        if (aw2.l != null) {
            n3 += aw2.l.length;
        }
        if (this.bG / this.bC < this.bE / 2 + n2) {
            this.aN = this.Y + (this.bG / this.bC + 1) * dw.aa + 2;
            if (this.aN - de.aX.c + (n3 + 1) * eq.aj > eq.af - (eq.ai - 5)) {
                this.aN = eq.af - (eq.ai - 5) - ((n3 + 1) * eq.aj - de.aX.c);
            }
        } else if (s.l) {
            int n4 = this.bG;
            if (this.cY > 0) {
                n4 -= 42;
            }
            this.aN = this.Y + (n4 / this.bC + 1) * dw.aa + 2;
            if (this.aN - de.aX.c + (n3 + 1) * eq.aj > eq.af - (eq.ai - 5)) {
                this.aN = eq.af - (eq.ai - 5) - ((n3 + 1) * eq.aj - de.aX.c);
            }
        } else {
            this.aN = this.Y + (this.bG / this.bC + 1) * dw.aa - 7 - n3 * eq.aj - de.aX.c;
            if (this.aN - de.aX.c < 6) {
                this.aN = 6 + de.aX.c;
            }
        }
        if (s.l && this.aN >= eq.af / 4) {
            this.aN = eq.af / 2;
        }
        if ((n3 + 1) * eq.aj > dw.W - this.bH) {
            this.ap = new dt(this.aM, this.aN, this.aK, dw.W, 0, 0, (n3 + 1) * eq.aj - (dw.W - this.bH));
        }
        this.c(aw2);
    }

    public void c(aw aw2) {
        if (this.a == 0 && aw2.u == 3 && (aw2.T == 4 || aw2.T == cx.g.bK) && aw2.ab < 12) {
            int n2;
            Object object;
            int n3;
            int n4;
            byte by2 = (byte)fl.V[aw2.ab];
            Object object2 = null;
            if (by2 == -1) {
                n4 = 0;
                n3 = 0;
                aw aw3 = (aw)aw.ah.a("3");
                object = (aw)aw.ah.a("9");
                if (aw3 == null) {
                    object2 = object;
                } else if (object == null) {
                    object2 = aw3;
                } else {
                    for (n2 = 0; n2 < aw3.j.length; ++n2) {
                        n4 += aw3.j[n2].b;
                    }
                    for (n2 = 0; n2 < ((aw)object).j.length; ++n2) {
                        n3 += ((aw)object).j[n2].b;
                    }
                    object2 = n4 >= n3 ? object : aw3;
                }
            } else {
                object2 = (aw)aw.ah.a("" + by2);
            }
            if (object2 != null && ((aw)object2).ab == aw2.ab && this.aD != null && ((aw)object2).M.a() <= 0) {
                this.aE = new String[this.aD.length];
                this.aH = new int[this.aD.length];
                block2: for (n4 = 0; n4 < this.aE.length; ++n4) {
                    this.aE[n4] = "";
                    this.aH[n4] = 0;
                    for (n3 = 0; n3 < ((aw)object2).j.length; ++n3) {
                        if (aw2.j[n4].a != ((aw)object2).j[n3].a) continue;
                        int n5 = aw2.j[n4].b - ((aw)object2).j[n3].b;
                        if (n5 >= 0) {
                            this.aH[n4] = 5;
                            this.aE[n4] = "+";
                        } else {
                            this.aE[n4] = "-";
                            this.aH[n4] = 6;
                        }
                        int n6 = n4;
                        this.aE[n6] = this.aE[n6] + aw.a((int)aw.f[aw2.j[n4].a], ez.f(n5));
                        object = aw.d[aw2.j[n4].a] + ": " + aw.a((int)aw.f[aw2.j[n4].a], aw2.j[n4].b);
                        n2 = m.w.a((String)object + " " + this.aE[n4]);
                        if (this.aK >= n2 + 10) continue block2;
                        this.aK = n2 + 10;
                        continue block2;
                    }
                }
            }
        }
    }

    public void b_() {
        int n2;
        boolean bl2 = false;
        if (this.ap != null && eq.c(this.ap.e, this.ap.f, this.ap.a, this.ap.c)) {
            this.ap.b();
            bl2 = true;
        }
        if (eq.I && !bl2) {
            this.cT.b();
            de.aX.c = this.cT.i;
        }
        if (eq.b(this.X, this.Y, this.bC * dw.aa, dw.V - dw.ab / 2) && !bl2) {
            n2 = (eq.ap - this.X) / dw.aa + (eq.aq - this.Y + de.aX.c) / dw.aa * this.bC;
            int n3 = 0;
            n3 = this.a == 15 ? aw.an.a() : (this.a == 0 || this.a == 16 ? aw.ai.a() : (this.a == 9 ? aw.aj.a() : (this.a == 12 ? aw.al.a() : (this.a == 13 ? aw.ak.a() : this.bK.a()))));
            if (n2 >= 0 && n2 < n3) {
                eq.aa = false;
                int n4 = this.bG;
                if (this.cY == 1) {
                    n4 -= 42;
                }
                if (n2 == n4) {
                    if (dw.al == 0) {
                        if (this.a == 0 || this.a == 16 || this.a == 9 || this.a == 15 || this.a == 12 || this.a == 8 && this.cV == aU || this.a == 13) {
                            this.bY.a();
                        } else if (this.cV == aY) {
                            this.cm.a();
                        } else {
                            this.bS.a();
                        }
                    }
                } else {
                    dw.aC = 0;
                    this.bG = n2 + 42 * this.cY;
                    if (this.cY == 0 && this.bG == 42) {
                        this.bG = -1;
                    }
                    if (this.cY == 1 && this.bG == 84) {
                        this.bG = -1;
                    }
                    if (this.cY == 3 && this.bG == 126) {
                        this.bG = -1;
                    }
                    if (this.cX) {
                        this.bG = n2;
                    }
                    this.i();
                    this.ap = null;
                }
                if (dw.ac != 1) {
                    dw.ac = 1;
                }
            } else {
                this.bG = -1;
                dw.aC = 0;
                this.ap = null;
            }
        }
        if (this.cU != null && dw.ac == 1 && dw.aC > dw.ao) {
            for (n2 = 0; n2 < this.cU.a(); ++n2) {
                en en2 = (en)this.cU.a(n2);
                en2.c();
            }
        }
        super.b_();
    }

    public void i() {
        if (dw.al > 0 && eq.I) {
            this.bH = 0;
            t t2 = this.a == 15 ? aw.an : (this.a == 0 || this.a == 16 ? aw.ai : (this.a == 9 ? aw.aj : this.bK));
            if (this.bG >= 0 && this.bG < t2.a()) {
                aw aw2 = (aw)t2.a(this.bG);
                this.cU = this.a(aw2);
                this.a(this.cU);
                this.bH = (this.cU.a() + 1) / 2 * en.x;
            }
        }
    }

    public void b(t t2) {
        this.bK.b();
        this.bK = t2;
    }

    static {
        bw = 1;
        bz = 0;
        bA = false;
        bL = -1;
        bO = 0;
        bR = new o();
    }
}

