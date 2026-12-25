/*
 * Decompiled with CFR 0.152.
 */
public final class fo
extends fm {
    public static byte a = 0;
    public static byte b = 1;
    public static byte c = (byte)2;
    public static byte d = (byte)3;
    public static byte e = (byte)4;
    public static byte f = (byte)6;
    public static byte g = (byte)7;
    public static byte h = (byte)7;
    public static byte i = (byte)8;
    public static byte j = (byte)9;
    public static byte k = (byte)11;
    public static byte l = (byte)12;
    public static byte m = (byte)13;
    public static byte n = (byte)14;
    public static byte o = (byte)15;
    public static byte p = (byte)16;
    public static byte q = (byte)17;
    public static byte r = (byte)18;
    private static byte H = 0;
    private static byte I = 1;
    public static byte s = (byte)2;
    private static byte J = 0;
    private static byte bv = 1;
    public static boolean t;
    public static short u;
    public static short v;
    public static short w;
    public static short x;
    public static short y;
    public static short z;
    public static short A;
    public static short B;
    public static boolean C;
    private int bw;
    private int bx = 6;
    private int by = 6;
    private int bz;
    private int bA = 60;
    private int bB = 0;
    private int bC = 0;
    private dz bD;
    private String bE = "";
    private et bF = new et("TabShopNew vecShop");
    public eb D = null;
    private byte bG;
    public static short E;
    public boolean F = false;
    private byte bH;
    public static byte G;
    private bt bI;
    private bt bJ;
    private bt bK;
    private bt bL;
    private bt bM;
    private bt bN;
    private bt bO;
    private bt bP;
    private bt bQ;
    private bt bR;
    private bt bS;
    private bt bT;
    private bt bU;
    private bt bV;
    private bt bW;
    private bt bX;
    private bt bY;
    private bt bZ;
    private bt ca;
    private bt cb;
    private bt cc;
    private bt cd;
    private bt ce;
    private bt cf;
    private bt cg;
    private bt ch;
    private bt ci;
    private bt cj;
    private bt ck;
    private bt cl;
    private bt cm;
    private bt cn;
    private bt co;
    private bt cp;
    private bt cq;
    private bt cr;
    private bt cs;
    private bt ct;
    private bt cu;
    private bt cv;
    private bt cw;
    private bt cx;
    private bt cy;
    private bt cz;
    private bt cA;
    private bt cB;
    private bt cC;
    private bt cD;
    private bt cE;
    private dz cF;
    private bp cG;
    private et cH = new et("list cmd");
    private byte cI = 0;
    private String cJ = "";
    private boolean cK;

    static {
        y = 1;
        B = 0;
        C = false;
        E = 0;
        new el();
    }

    public fo(et et2, byte by2, String string, int n2, byte by3) {
        this.K = by2;
        this.cK = false;
        this.V = this.L + fm.aM + fm.aN * 3;
        this.W = 0 + fu.Y / 5 + fm.aM + 1;
        this.bx = fm.S / fm.aM;
        this.bz = fm.T / fm.aM;
        this.bA = et2.c();
        if (this.bA % this.bx != 0) {
            this.bA += this.bx - this.bA % this.bx;
        }
        if (this.K == 0 || this.K == 16) {
            this.bF = bw.V;
            if (this.bA < bq.x) {
                this.bA = bq.x;
            }
        } else if (this.K == 15) {
            this.bF = bw.aa;
        } else if (this.K == 9) {
            this.bF = bw.W;
            if (this.bA < bq.y) {
                this.bA = bq.y;
            }
        } else if (this.K == 13) {
            this.bF = bw.X;
            if (this.bA < bq.z) {
                this.bA = bq.y;
            }
        } else if (this.K == 12) {
            this.bF = bw.Y;
        } else {
            this.bF = et2;
            this.cK = true;
        }
        this.bA = 42;
        this.bH = 0;
        G = (byte)(bq.x / 42);
        if (this.K == 13) {
            G = (byte)(bq.z / 42);
        }
        if (this.cK) {
            this.bA = this.bF.c();
        }
        this.by = (this.bA - 1) / this.bx + 1;
        this.X = string;
        this.bw = n2;
        this.cI = by3;
        if (by3 == l) {
            this.bG = (byte)2;
        }
        if (by3 == m || by3 == p) {
            this.bG = (byte)5;
        }
        if (string == null || string.length() == 0) {
            this.X = "Name Tab";
        }
        this.bI = new bt(df.al, 0, this);
        this.bJ = new bt(df.bk, 6, this);
        this.aT = new bt(df.ag, -1, this);
        if (fu.B) {
            this.aT.a = df.aa;
        }
        this.bK = new bt(df.al, 2, this);
        this.bL = new bt(df.al, 3, this);
        this.bM = new bt(df.bO, 4, this);
        this.bN = new bt(df.bO, 5, this);
        this.bO = new bt(df.Z, 7, this);
        this.bP = new bt(df.aR, 8, this);
        this.bQ = new bt(df.bF, 11, this);
        this.bR = new bt(df.bF, 10, this);
        this.bS = new bt(df.dS, 13, this);
        this.bT = new bt(df.dT, 14, this);
        this.bU = new bt(df.dS, 15, this);
        this.bV = new bt(df.dT, 16, this);
        this.bW = new bt(df.dW, 17, this);
        this.bX = new bt(df.eh, 20, this);
        this.bY = new bt(df.dS, 21, this);
        this.bZ = new bt(df.ab, 22, this);
        this.ca = new bt(df.fl, 23, this);
        this.cb = new bt(df.fy, 24, this);
        this.cc = new bt(df.fw, 3, this);
        this.cd = new bt(df.fS, 25, this);
        this.ce = new bt(df.bk, 26, this);
        this.cf = new bt(df.fJ, 27, this);
        new bt(df.bL, 28, this);
        this.cg = new bt(df.fJ, 29, this);
        this.ch = new bt(df.ge, 30, this);
        this.ci = new bt(String.valueOf(df.al) + " 1", 31, this);
        this.cj = new bt(String.valueOf(df.al) + " 10", 32, this);
        this.ck = new bt(String.valueOf(df.al) + " 30", 33, this);
        this.cl = new bt(df.R, 36, this);
        this.co = new bt(df.Q, 37, this);
        this.cn = new bt(df.Q, 38, this);
        this.cp = new bt(df.dS, 39, this);
        this.cq = new bt(df.K, 0, this);
        this.cm = new bt(df.J, 40, this);
        this.cr = new bt(df.D, 41, this);
        this.cs = new bt(df.D, 42, this);
        this.ct = new bt(df.z, 44, this);
        this.cu = new bt(df.z, 45, this);
        this.cv = new bt(df.al, 46, this);
        this.cw = new bt(df.at, 47, this);
        this.cx = new bt(df.x, 48, this);
        this.cy = new bt(df.fs, 49, this);
        this.cz = new bt(df.t, 52, this);
        this.cA = new bt(df.dS, 53, this);
        this.cC = new bt(df.Q, 54, this);
        this.cB = new bt(df.D, 55, this);
        this.cD = new bt(df.dy, 56, this);
        this.cE = new bt(df.e, 57, this);
        this.b();
    }

    public final void a(String string) {
        this.cJ = string;
        this.bI.a = string;
        this.bL.a = string;
    }

    public final void b() {
        this.bB = fu.B ? -1 : 0;
        fm.bi = 0;
        int n2 = 0;
        if (this.K == 0 || this.K == 16) {
            if (C) {
                bw.V = ak.e(bw.V);
                C = false;
            }
            n2 = bw.V.c();
        } else {
            n2 = this.K == 15 ? bw.aa.c() : (this.K == 9 ? bw.W.c() : (this.K == 12 ? bw.Y.c() : (this.K == 13 ? bw.X.c() : this.bF.c())));
        }
        p.e.a(0, this.by * fm.aM - fm.T - fm.aN + 8, 0, 0);
        this.cG = new bp(this.V, this.W, fm.S, fm.T, 0, 0, p.e.f);
        this.aY = null;
        if (n2 == 0) {
            fm.aO = 0;
        } else if (!fu.B) {
            if (this.K == 8) {
                this.aa = this.cI == e ? this.bO : (this.cI == h ? this.cc : this.bI);
            } else if (this.K == 9 || this.K == 15) {
                if (bw.W.c() > 0) {
                    this.aa = this.bO;
                }
            } else if (this.K == 12) {
                if (bw.Y.c() > 0) {
                    this.aa = this.bO;
                }
            } else if (this.K == 0 || this.K == 16) {
                if (bw.V.c() > 0) {
                    this.aa = this.bO;
                }
            } else if (this.K == 13 && bw.X.c() > 0) {
                this.aa = this.bO;
            }
            this.Z = this.aT;
        }
        this.bH = 0;
        super.b();
    }

    public final void c() {
        fm.aO = 0;
        this.bB = 0;
        super.c();
    }

    public final void a(int n2, Object object) {
        String cfr_ignored_0 = "commandPointer index = " + n2;
        et et2 = this.K == 15 ? bw.aa : (this.K == 0 || this.K == 16 ? bw.V : (this.K == 9 ? bw.W : (this.K == 13 ? bw.X : (this.K == 12 ? bw.Y : this.bF))));
        if (this.bB < 0 && n2 > 0) {
            return;
        }
        if (fm.aU == 0) {
            fm.bi = 0;
        }
        switch (n2) {
            case 43: {
                Object object2 = (j)et2.a(this.bB);
                if (object2 != null) {
                    object = (fi)object;
                    int n3 = 0;
                    short s2 = 1;
                    try {
                        if (object != null) {
                            n3 = ((fi)object).a;
                            s2 = ((fi)object).c;
                        }
                    }
                    catch (Exception exception) {
                        fu.a(df.A);
                        return;
                    }
                    short s3 = (short)((bw)object2).O;
                    Object object3 = new fi(s3, n3, s2, ((bw)object2).u);
                    bw.ab.a(object3);
                    if (((bw)object2).u == 4) {
                        object3 = new j();
                        new j().O = ((bw)object2).O;
                        ((bw)object3).t = ((bw)object2).t;
                        ((bw)object3).g = ((bw)object2).g;
                        ((bw)object3).L = ((bw)object2).L;
                        ((bw)object3).K = ((bw)object2).K;
                        ((bw)object3).u = ((bw)object2).u;
                        ((bw)object3).q = ((bw)object2).q;
                        ((bw)object3).Q = ((bw)object2).Q;
                        ((bw)object3).x = ((bw)object2).Q;
                        ((bw)object3).y = ((bw)object2).Q;
                        if (((bw)object2).h != null) {
                            ((j)object3).a(((bw)object2).h);
                        }
                        ((bw)object2).C = 0;
                        object2 = object3;
                        ((bw)object3).K = s2;
                        bw.aa.a(object2);
                    } else if (((bw)object2).u == 7) {
                        object3 = new j();
                        new j().g = ((bw)object2).g;
                        ((bw)object3).t = ((bw)object2).t;
                        ((bw)object3).O = ((bw)object2).O;
                        ((bw)object3).u = ((bw)object2).u;
                        ((bw)object3).q = ((bw)object2).q;
                        ((bw)object3).Q = ((bw)object2).Q;
                        ((bw)object3).P = ((bw)object2).P;
                        ((bw)object3).x = ((bw)object2).x;
                        ((bw)object3).y = ((bw)object2).y;
                        ((bw)object3).h = ((bw)object2).h;
                        ((bw)object3).A = ((bw)object2).A;
                        if (((bw)object2).h != null) {
                            ((j)object3).a(((bw)object2).h);
                        }
                        ((bw)object3).C = (byte)2;
                        object2 = object3;
                        ((bw)object3).K = s2;
                        bw.aa.a(object2);
                    } else {
                        bw.aa.a(object2);
                    }
                }
                if (this.cH != null) {
                    this.cH.d();
                }
                fu.j();
            }
        }
    }

    public final void a(int n2, int n3) {
        Object object = null;
        String cfr_ignored_0 = "commandPointer index = " + n2;
        object = ((fm)object7).K == 15 ? bw.aa : (((fm)object7).K == 0 || ((fm)object7).K == 16 ? bw.V : (((fm)object7).K == 9 ? bw.W : (((fm)object7).K == 13 ? bw.X : (((fm)object7).K == 12 ? bw.Y : ((fo)object7).bF))));
        if (((fo)object7).bB < 0 && n2 > 0) {
            return;
        }
        if (fm.aU == 0) {
            fm.bi = 0;
        }
        switch (n2) {
            case -1: {
                ((fo)object7).c();
                return;
            }
            case 0: {
                object = (bw)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).b()) {
                    return;
                }
                if (((fo)object7).cI == o && (!fu.B || fu.B && dx.h)) {
                    ((fo)object7).cv.a();
                    return;
                }
                if (((bw)object).T != "") {
                    fu.c(((bw)object).T, ((fo)object7).bL);
                    return;
                }
                if (((bw)object).u == 4 || ((bw)object).u == 7) {
                    ((fo)object7).cF = new dz();
                    ((fo)object7).cF.a(df.aL, ((fo)object7).bK, true, -1, ((bw)object).q, df.aZ, ((bw)object).e());
                    fu.s = ((fo)object7).cF;
                    return;
                }
                if (((bw)object).u == 3) {
                    ((fo)object7).bL.a = df.al;
                    fu.c(String.valueOf(df.aG) + "1 " + ((bw)object).g + ". " + df.cz + ((bw)object).q + ((bw)object).e() + "?", ((fo)object7).bL);
                    return;
                }
                if (((bw)object).u == 6) {
                    if (((bw)object).q > 0L) {
                        ((fo)object7).bL.a = df.al;
                        fu.c(String.valueOf(df.aG) + ((bw)object).g + ". " + df.cz + ((bw)object).q + ((bw)object).e() + "?", ((fo)object7).bL);
                        return;
                    }
                    if (((bw)object).t == cn.g.cb) {
                        fu.a(df.dK);
                        return;
                    }
                    ((fo)object7).bL.a = df.bk;
                    fu.c(df.bj, ((fo)object7).bL);
                    return;
                }
                if (((bw)object).u != 8) break;
                ((fo)object7).bL.a = df.Z;
                fu.c(df.ey, ((fo)object7).bL);
                return;
            }
            case 1: {
                bw bw2 = (bw)((et)object).a(((fo)object7).bB);
                if (bw2 == null) {
                    return;
                }
                fu.c(df.bj, new bt(df.bk, 6, (cg)object7));
                return;
            }
            case 2: {
                j j2 = (j)((et)object).a(((fo)object7).bB);
                if (j2 == null) {
                    return;
                }
                n3 = 0;
                try {
                    n3 = Integer.parseInt(((fo)object7).cF.a.j());
                }
                catch (Exception exception) {
                    n3 = 1;
                }
                q.a().a((byte)((fo)object7).bw, (short)j2.O, (short)n3);
                fu.j();
                return;
            }
            case 3: 
            case 31: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).b()) {
                    return;
                }
                q.a().a((byte)((fo)object7).bw, (short)((bw)object).O, (short)1);
                fu.j();
                return;
            }
            case 4: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).b()) {
                    return;
                }
                fu.c(String.valueOf(df.aK) + ((bw)object).g + "?", ((fo)object7).bN);
                return;
            }
            case 5: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).b()) {
                    return;
                }
                q.a().a((byte)((bw)object).u, (short)((bw)object).O, (byte)0);
                fm.bi = 0;
                fu.j();
                return;
            }
            case 6: {
                Object object2 = (j)((et)object).a(((fo)object7).bB);
                if (object2 == null) {
                    return;
                }
                if (((bw)object2).u == 5) {
                    fu.a(df.fM);
                    return;
                }
                if (((bw)object2).u == 4) {
                    if (((bw)object2).L > 1 || bq.s[((bw)object2).L].b <= 0) {
                        if (cn.q.d(2, 4) && ((bw)object2).L == 0) {
                            ++cn.q.b;
                            cn.q.g();
                        }
                        if (((bw)object2).L >= 2 || (((bw)object2).L != 0 || cn.g.br != cn.g.bs) && (((bw)object2).L != 1 || cn.g.bt != cn.g.bu)) {
                            if (((bw)object2).L == bw.c) {
                                if (!cn.g.e_()) {
                                    cn.b();
                                    cn.i();
                                }
                            } else {
                                q.a().e((short)((bw)object2).O);
                                if (((bw)object2).L < 2) {
                                    bq.s[((bw)object2).L].b = 2000;
                                    bq.s[((bw)object2).L].c = 2000;
                                    bq.s[((bw)object2).L].a = dx.a();
                                }
                            }
                        }
                    }
                } else {
                    n2 = 0;
                    if (((bw)object2).R < 12) {
                        n2 = fp.l[((bw)object2).R];
                    }
                    if (n2 == -1) {
                        fe fe2;
                        Object object3;
                        object2 = new et("TabShopNew menu");
                        bt bt2 = new bt(df.aI, 12, 0, (cg)object7);
                        Object object4 = (bw)bw.U.a("3");
                        if (object4 != null && (object3 = bk.d((short)((bw)object4).t)) != null && ((fe)object3).a != null) {
                            if (((fe)object3).b == 0 || ((fe)object3).c == 0) {
                                ((fe)object3).c = (short)aq.b(((fe)object3).a.a);
                                ((fe)object3).b = (short)aq.a(((fe)object3).a.a);
                            }
                            object4 = new ce(((fe)object3).a, ((fe)object3).b, ((fe)object3).c);
                            bt2.a((ce)object4);
                        }
                        object3 = new bt(df.aJ, 12, 1, (cg)object7);
                        object4 = (bw)bw.U.a("9");
                        if (object4 != null && (fe2 = bk.d((short)((bw)object4).t)) != null && fe2.a != null) {
                            if (fe2.b == 0 || fe2.c == 0) {
                                fe2.c = (short)aq.b(fe2.a.a);
                                fe2.b = (short)aq.a(fe2.a.a);
                            }
                            object = new ce(fe2.a, fe2.b, fe2.c);
                            ((bt)object3).a((ce)object);
                        }
                        ((et)object2).a(bt2);
                        ((et)object2).a(object3);
                        fu.p.a((et)object2, 2, df.cV, false, null);
                    } else {
                        if (((bw)object2).u == 7) {
                            q.a().h((short)((bw)object2).O);
                        } else {
                            q.a().b((byte)((bw)object2).O, (byte)n2);
                        }
                        if (cn.q.d(3, 4)) {
                            ++cn.q.b;
                            cn.q.g();
                        }
                    }
                }
                fm.bi = 0;
                if (cn.q.d(2, 5) || cn.q.d(3, 5)) break;
                fu.j();
                return;
            }
            case 7: {
                object = (bw)((et)object).a(((fo)object7).bB);
                if (object == null) {
                    return;
                }
                new et("TabShopNew menu2");
                et et2 = null;
                et2 = super.a((bw)object);
                String string = df.bi;
                if (((fo)object7).cI == e) {
                    string = df.ez;
                }
                fu.p.a(et2, 2, string, false, null);
                if (!cn.q.d(2, 9) && !cn.q.d(2, 4) && !cn.q.d(3, 4)) break;
                fr.c = true;
                return;
            }
            case 8: {
                et et3 = new et("TabShopNew menu3");
                int n4 = 0;
                while (n4 < 5) {
                    bt bt3 = !fu.B ? (fj.h ? new bt(String.valueOf(df.ah) + cf.A[n4], 9, n4, (cg)object7) : new bt(String.valueOf(df.ah) + cf.z[n4], 9, n4, (cg)object7)) : new bt(String.valueOf(df.cf) + (n4 + 1), 9, n4, (cg)object7);
                    et3.a(bt3);
                    ++n4;
                }
                fu.p.a(et3, 2, df.aR, false, null);
                if (cn.q.a < 0 || !cn.q.d(2, 9)) break;
                cn.q.b = 10;
                fr.c = true;
                return;
            }
            case 9: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).L > 1) {
                    return;
                }
                if (n3 == 2) {
                    fu.a(df.dQ);
                    return;
                }
                bq.w[bq.d][n3].a(((bw)object).O, ao.f, ((bw)object).L);
                y.f();
                if (cn.q.a < 0 || !cn.q.d(2, 9) && !cn.q.d(2, 10)) break;
                cn.q.b = 11;
                cn.q.g();
                return;
            }
            case 10: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).b()) {
                    return;
                }
                q.a().a((byte)((bw)object).u, (short)((bw)object).O, (byte)1);
                if (fu.B) {
                    ((fo)object7).bB = -1;
                }
                fm.bi = 0;
                fu.j();
                return;
            }
            case 11: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).b()) {
                    return;
                }
                int n5 = 0;
                if (((bw)object).u == 3) {
                    n5 = (1 + ((bw)object).S / w) * v * (100 + ((bw)object).N * x) / 100;
                    if (n5 > z) {
                        n5 = z;
                    }
                } else {
                    n5 = ((bw)object).u == 5 ? ((bw)object).K * y : u;
                }
                if (((bw)object).u == 3) {
                    if (((bw)object).N == 0) {
                        n5 = 1;
                    }
                    if (((bw)object).N == 1) {
                        n5 = 3;
                    }
                }
                fu.c(String.valueOf(df.bG) + ((bw)object).g + "? " + df.cz + n5 + " " + df.bP + ".", ((fo)object7).bR);
                return;
            }
            case 12: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null) break;
                if (n3 == 0) {
                    q.a().b((byte)((bw)object).O, (byte)3);
                    return;
                }
                if (n3 != 1) break;
                q.a().b((byte)((bw)object).O, (byte)9);
                return;
            }
            case 13: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object != null) {
                    int n6 = 1;
                    if (((bw)object).u == 4 || ((bw)object).u == 7) {
                        try {
                            n6 = Integer.parseInt(((fo)object7).cF.a.j());
                        }
                        catch (Exception exception) {
                            n6 = 1;
                        }
                    }
                    q.a().a((byte)0, (short)((bw)object).O, (byte)((bw)object).u, (short)n6);
                    if (fu.B) {
                        ((fo)object7).bB = -1;
                    }
                }
                fu.j();
                return;
            }
            case 14: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object != null) {
                    int n7 = 1;
                    if (((bw)object).u == 4 || ((bw)object).u == 7) {
                        try {
                            n7 = Integer.parseInt(((fo)object7).cF.a.j());
                        }
                        catch (Exception exception) {
                            n7 = 1;
                        }
                    }
                    q.a().a(I, (short)((bw)object).O, (byte)((bw)object).u, (short)n7);
                    if (fu.B) {
                        ((fo)object7).bB = -1;
                    }
                }
                fu.j();
                return;
            }
            case 15: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).u != 4 && ((bw)object).u != 7) break;
                ((fo)object7).cF = new dz();
                ((fo)object7).cF.a(df.dU, ((fo)object7).bS, true, df.em);
                fu.s = ((fo)object7).cF;
                return;
            }
            case 16: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).u != 4 && ((bw)object).u != 7) break;
                ((fo)object7).cF = new dz();
                ((fo)object7).cF.a(df.dV, ((fo)object7).bT, true, df.dy);
                fu.s = ((fo)object7).cF;
                return;
            }
            case 17: {
                et et4 = new et("TabShopNew menusell");
                et4.a(new bt(df.dY, 19, 0, (cg)object7));
                et4.a(new bt(df.dX, 19, 1, (cg)object7));
                fu.p.a(et4, 2, df.bF, false, null);
                return;
            }
            case 18: {
                int n8 = 0;
                while (n8 < bw.V.c()) {
                    j j3 = (j)bw.V.a(n8);
                    if (n3 == 0) {
                        if (j3.u == 3 && j3.N == 0 && j3.z == 0) {
                            q.a().a((byte)j3.u, (short)j3.O, (byte)1);
                        }
                    } else if (n3 == 1 && j3.u == 3 && j3.N == 1 && j3.z == 0) {
                        q.a().a((byte)j3.u, (short)j3.O, (byte)1);
                    }
                    ++n8;
                }
                if (fu.B) {
                    ((fo)object7).bB = -1;
                }
                fu.j();
                return;
            }
            case 19: {
                int n9 = 0;
                int n10 = 0;
                while (n10 < bw.V.c()) {
                    object = (j)bw.V.a(n10);
                    if (n3 == 0) {
                        if (((bw)object).u == 3 && ((bw)object).N == 0) {
                            ++n9;
                        }
                    } else if (n3 == 1 && ((bw)object).u == 3 && ((bw)object).N == 1) {
                        ++n9;
                    }
                    ++n10;
                }
                if (n9 == 0) {
                    if (n3 == 0) {
                        fu.a(df.dZ);
                        return;
                    }
                    if (n3 != 1) break;
                    fu.a(df.ea);
                    return;
                }
                if (n3 == 0) {
                    fu.c(String.valueOf(df.bG) + n9 + df.eb, new bt(df.bF, 18, 0, (cg)object7));
                    return;
                }
                if (n3 != 1) break;
                fu.c(String.valueOf(df.bG) + n9 + df.ec, new bt(df.bF, 18, 1, (cg)object7));
                return;
            }
            case 20: {
                object = (j)bw.V.a(((fo)object7).bB);
                if (object == null) break;
                q.a().b((byte)0, (short)((bw)object).O, (byte)((bw)object).u);
                if (fm.aU <= 0) break;
                ((fo)object7).bB = -1;
                fm.bi = 0;
                return;
            }
            case 21: {
                object = (j)bw.V.a(((fo)object7).bB);
                if (object == null) break;
                byte by2 = fa.f(((bw)object).O) ? (byte)6 : 1;
                q.a().b(by2, (short)((bw)object).O, (byte)((bw)object).u);
                if (fm.aU <= 0) break;
                ((fo)object7).bB = -1;
                fm.bi = 0;
                return;
            }
            case 22: {
                q.a().i((byte)8);
                fu.a(df.aH, new bt(df.aa, -1));
                return;
            }
            case 23: {
                object = (j)bw.V.a(((fo)object7).bB);
                if (object == null) break;
                q.a().b((byte)0, (short)((bw)object).O);
                return;
            }
            case 24: {
                object = (j)bw.V.a(((fo)object7).bB);
                if (object == null) break;
                q.a().a((byte)2, 0, (short)((bw)object).O);
                return;
            }
            case 25: {
                object = (bw)((et)object).a(((fo)object7).bB);
                if (object != null) {
                    boolean bl2 = false;
                    q.a().b(bv, (short)((bw)object).O, (byte)((bw)object).u, (short)1);
                    String cfr_ignored_1 = "ap trung " + ((bw)object).O + " " + ((bw)object).u + " " + 1;
                    if (fu.B) {
                        ((fo)object7).bB = -1;
                    }
                }
                fu.j();
                return;
            }
            case 26: {
                object = (bw)((et)object).a(((fo)object7).bB);
                if (object != null) {
                    boolean bl3 = false;
                    q.a().b((byte)0, (short)((bw)object).O, (byte)((bw)object).u, (short)1);
                    if (fu.B) {
                        ((fo)object7).bB = -1;
                    }
                }
                fu.j();
                return;
            }
            case 27: {
                if (((fo)object7).D == null) {
                    return;
                }
                object = (bw)((et)object).a(((fo)object7).bB);
                q.a().a((short)((fo)object7).D.O, (short)((bw)object).O, (byte)((bw)object).u, ah.j);
                return;
            }
            case 28: {
                object = (bw)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).u != 9) break;
                fu.a((eb)object, (byte)0);
                return;
            }
            case 29: {
                object = (bw)bw.X.a(((fo)object7).bB);
                if (object != null && ((bw)object).u == 9) {
                    fu.a((eb)object, (byte)0);
                }
                et et5 = new et("TabShopNew vectab");
                object = new fo(bw.V, 0, df.fJ, -1, j);
                new fo(bw.V, 0, df.fJ, -1, j).D = ah.i;
                et5.a(object);
                fu.x = new ev();
                new ev().a = 0;
                fu.x.a(et5);
                fu.x.a(fu.a);
                return;
            }
            case 30: {
                object = (j)bw.V.a(((fo)object7).bB);
                if (object == null) break;
                q.a().b((byte)4, (short)((bw)object).O, (byte)((bw)object).u);
                if (fm.aU <= 0) break;
                ((fo)object7).bB = -1;
                fm.bi = 0;
                return;
            }
            case 32: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).b()) {
                    return;
                }
                et et6 = new et("TabShopNew menu4");
                String string = String.valueOf(df.aG) + " " + 10 + " " + ((bw)object).g + " " + df.cz + " " + ((bw)object).q * 10L + " " + (((bw)object).Q == 0 ? df.bP : df.bQ);
                et6.a(new bt(df.gb, 34, 10, (cg)object7));
                et6.a(new bt(df.at, 35, (cg)object7));
                fu.a(string, et6);
                return;
            }
            case 33: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).b()) {
                    return;
                }
                et et7 = new et("TabShopNew menu5");
                String string = String.valueOf(df.aG) + " " + 30 + " " + ((bw)object).g + " " + df.cz + " " + ((bw)object).q * 30L + " " + (((bw)object).Q == 0 ? df.bP : df.bQ);
                et7.a(new bt(df.gb, 34, 30, (cg)object7));
                et7.a(new bt(df.at, 35, (cg)object7));
                fu.a(string, et7);
                return;
            }
            case 34: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null || ((bw)object).b()) {
                    return;
                }
                q.a().a((byte)((fo)object7).bw, (short)((bw)object).O, (short)n3);
                fu.j();
                return;
            }
            case 35: {
                fu.j();
                return;
            }
            case 36: 
            case 40: {
                j j4 = (j)bw.V.a(((fo)object7).bB);
                if (j4 == null) break;
                c.l = j4;
                c.J = 1;
                if (fm.aU <= 0) break;
                ((fo)object7).bB = -1;
                fm.bi = 0;
                return;
            }
            case 37: {
                j j5 = (j)bw.V.a(((fo)object7).bB);
                if (j5 == null) break;
                if (c.G.c() > ((fo)object7).bG) {
                    fu.a(df.O);
                    return;
                }
                c.a(j5);
                if (fm.aU <= 0) break;
                ((fo)object7).bB = -1;
                fm.bi = 0;
                return;
            }
            case 38: {
                c.G.d();
                c.l = null;
                j j6 = (j)bw.V.a(((fo)object7).bB);
                if (j6 == null) break;
                if (j6.K < ((fo)object7).bG) {
                    fu.a(df.N);
                    return;
                }
                n3 = 0;
                while (n3 < ((fo)object7).bG) {
                    c.a(j6);
                    if (fm.aU > 0) {
                        ((fo)object7).bB = -1;
                        fm.bi = 0;
                    }
                    ++n3;
                }
                return;
            }
            case 39: {
                object = (j)((et)object).a(((fo)object7).bB);
                if (object == null) {
                    return;
                }
                if (((fo)object7).cI == l) {
                    if (!c.b((bw)object)) break;
                    c.a((bw)object);
                    return;
                }
                if (((fo)object7).cI != m) break;
                c.G.d();
                return;
            }
            case 41: {
                ((fo)object7).cF = new dz();
                String[] stringArray = new String[]{df.C};
                ((fo)object7).cF.a(stringArray, ((fo)object7).cs, (short)-1, (short)0, df.D);
                fu.s = ((fo)object7).cF;
                return;
            }
            case 42: {
                Object object5 = (j)((et)object).a(((fo)object7).bB);
                if (object5 == null) {
                    return;
                }
                n3 = 1;
                int n11 = 1;
                Object object6 = ((fo)object7).cF.b();
                try {
                    if (((String[])object6).length == 1) {
                        if (object6[0] != null) {
                            n3 = Integer.parseInt(object6[0]);
                        }
                    } else if (((String[])object6).length == 2) {
                        if (object6[0] != null) {
                            n3 = Integer.parseInt(object6[0]);
                        }
                        if (object6[1] != null) {
                            n11 = Integer.parseInt(object6[1]);
                        }
                    }
                }
                catch (Exception exception) {
                    fu.a(df.A);
                    return;
                }
                object6 = String.valueOf(df.B) + ((bw)object5).g + " " + df.cz + " " + j.a((long)n3) + " " + df.bP + " ?";
                if (n11 > 1) {
                    object6 = String.valueOf(df.B) + " " + n11 + " " + ((bw)object5).g + " " + df.cz + " " + j.a((long)n3) + " " + df.bP + " ?";
                }
                object5 = new fi();
                new fi().a = n3;
                ((fi)object5).c = (short)n11;
                et et8 = new et();
                et8.a(new bt(df.gb, 43, object5, (cg)object7));
                et8.a(new bt(df.at, 35, (cg)object7));
                fu.a((String)object6, et8);
                return;
            }
            case 44: {
                ((fo)object7).cF = new dz();
                ((fo)object7).cF.a(df.y, ((fo)object7).cu, false, -1, 0L, "");
                fu.s = ((fo)object7).cF;
                return;
            }
            case 45: {
                q.a().a(0, bw.ab, ((fo)object7).cF.a.j(), (short)0, 0, (byte)0);
                fu.j();
                if (((fo)object7).cH == null) break;
                ((fo)object7).cH.d();
                ((fo)object7).cH.a(((fo)object7).cx);
                ((fm)object7).b(((fo)object7).cH);
                return;
            }
            case 46: {
                Object object7 = (j)((et)object).a(((fo)object7).bB);
                if (object7 == null) break;
                if (((bw)object7).u == 3) {
                    q.a().a(2, null, "", E, ((bw)object7).O, (byte)((bw)object7).u);
                    return;
                }
                if (((bw)object7).u == 7) {
                    q.a().a(2, null, "", E, ((bw)object7).O, (byte)((bw)object7).u);
                    return;
                }
                if (((bw)object7).u != 4) break;
                q.a().a(2, null, "", E, ((bw)object7).O, (byte)((bw)object7).u);
                return;
            }
            case 47: {
                bw.ab.d();
                bw.aa.d();
                return;
            }
            case 48: {
                q.a().a(4, null, "", (short)0, 0, (byte)0);
                return;
            }
            case 49: {
                ((fo)object7).bD = new dz();
                ((fo)object7).bD.a(df.fi, new bt(df.av, 50, (cg)object7), false, df.fr);
                fu.s = ((fo)object7).bD;
                return;
            }
            case 50: {
                ((fo)object7).bE = ((fo)object7).bD.a.j();
                if (((fo)object7).bE == null || ((fo)object7).bE.length() <= 0) break;
                fu.c(String.valueOf(df.fh) + " (" + df.fk + B + " " + df.bQ + ")" + df.fq + "\n" + ((fo)object7).bE, new bt(df.av, 51, (cg)object7));
                return;
            }
            case 51: {
                q.a().b(((fo)object7).bE);
                fu.j();
                return;
            }
            case 52: {
                j j7 = (j)bw.V.a(((fo)object7).bB);
                if (j7 != null) {
                    if (c.l != null) {
                        c.l = null;
                    }
                    q.a().c((byte)0, (short)j7.O, (byte)j7.u);
                }
                ((fo)object7).cH.d();
                return;
            }
            case 53: {
                j j8 = (j)bw.V.a(((fo)object7).bB);
                if (j8 != null) {
                    q.a().c((byte)1, (short)j8.O, (byte)j8.u);
                }
                ((fo)object7).cH.d();
                return;
            }
            case 54: {
                j j9 = (j)bw.V.a(((fo)object7).bB);
                if (j9 != null) {
                    c.l = j9;
                    q.a().c((byte)0, (short)j9.O, (byte)j9.u);
                }
                ((fo)object7).cH.d();
                return;
            }
            case 55: {
                ((fo)object7).cF = new dz();
                String[] stringArray = new String[]{df.C, df.fa};
                ((fo)object7).cF.a(stringArray, ((fo)object7).cs, (short)-1, (short)0, df.D);
                fu.s = ((fo)object7).cF;
                return;
            }
            case 56: {
                ((fo)object7).bH = (byte)(((fo)object7).bH + 1);
                if (((fo)object7).bH > G - 1) {
                    ((fo)object7).bH = 0;
                }
                if (fu.B) break;
                if (((fo)object7).bH == 0) {
                    ((fo)object7).bB = 0;
                }
                if (((fo)object7).bH != 1) break;
                ((fo)object7).bB = 42;
                return;
            }
            case 57: {
                Object object7 = (j)((et)object).a(((fo)object7).bB);
                if (object7 == null) break;
                q.a().b((byte)6, (byte)((bw)object7).u, (short)((bw)object7).O);
            }
        }
    }

    private et a(bw bw2) {
        et et2 = new et("TabShopNew menu7");
        if (this.K == 9 && (G = (byte)(bq.y / 42)) == 1 && bw.W.c() > 42) {
            G = (byte)2;
        }
        if (this.K == 0) {
            G = (byte)(bq.x / 42);
        }
        if (this.K != 8 && G > 1) {
            et2.a(this.cD);
        }
        if (this.cI == r) {
            et2.a(this.cC);
            return et2;
        }
        if (this.cI == q) {
            return et2;
        }
        if (this.cI == r) {
            return et2;
        }
        if (cn.g.e_()) {
            et2.a(this.cx);
            et2.a(this.cy);
            return et2;
        }
        if (this.cI == o) {
            et2.a(this.cv);
            return et2;
        }
        if (this.K == 15) {
            et2.a(this.ct);
            et2.a(this.cw);
            return et2;
        }
        if (this.K == 16) {
            if (bw.aa.c() > 0) {
                int n2 = 0;
                while (n2 < bw.aa.c()) {
                    j j2 = (j)bw.aa.a(n2);
                    if (j2.O == bw2.O) {
                        return et2;
                    }
                    ++n2;
                }
            }
            if (bw2.u == 3) {
                et2.a(this.cr);
            } else {
                et2.a(this.cB);
            }
        } else if (this.K == 0 && !this.F) {
            if (this.cI == o) {
                et2.a(this.cv);
            } else if (this.cI == n) {
                if (bw2.u == 7 && bw2.A == bw.b) {
                    et2.a(this.co);
                }
                if (bw2.u == 3) {
                    et2.a(this.cm);
                }
            } else if (this.cI == p) {
                if (bw2.u == 7) {
                    if (c.G.c() > 0) {
                        j j3 = (j)c.G.a(0);
                        if (j3.O == bw2.O) {
                            et2.a(this.cA);
                            return et2;
                        }
                    }
                    et2.a(this.cz);
                }
            } else if (this.cI == m) {
                if (bw2.u == 7 && bw2.A == bw.a) {
                    if (!c.b(bw2)) {
                        et2.a(this.cn);
                    }
                    if (c.b(bw2)) {
                        et2.a(this.cp);
                    }
                }
            } else if (this.cI == l) {
                if (bw2.u == 3) {
                    if (!(t || c.l != null && c.l.O == bw2.O && c.l.u == bw2.u)) {
                        et2.a(this.cl);
                    }
                } else if (bw2.u == 7 && bw2.A == 49) {
                    et2.a(this.co);
                    if (c.b(bw2)) {
                        et2.a(this.cp);
                    }
                }
            } else if (this.cI == d) {
                if (bw2.u == 3) {
                    if (!t) {
                        if (c.l == null || c.l.O != bw2.O || c.l.u != bw2.u) {
                            et2.a(this.bX);
                        } else {
                            et2.a(this.bY);
                        }
                    }
                } else if (bw2.u == 7) {
                    if (bw2.A == 11) {
                        if (!t) {
                            if (!c.D) {
                                c.I = bw2;
                                et2.a(this.bX);
                            } else {
                                et2.a(this.bY);
                            }
                        }
                    } else if (fa.f((short)bw2.O) && t) {
                        if (c.l == null || c.l.O != bw2.O || c.l.u != bw2.u) {
                            et2.a(this.ch);
                        } else {
                            et2.a(this.bY);
                        }
                    }
                }
            } else if (this.cI == f) {
                if (bw2.u == 3) {
                    et2.a(this.ca);
                }
            } else if (this.cI == c) {
                if (bw2.u != 5) {
                    if (bw2.u == 4 || bw2.u == 7) {
                        et2.a(this.bV);
                    } else {
                        et2.a(this.bT);
                    }
                }
            } else if (this.cI == i) {
                if (bw2.u == 3 && bw2.R == 14) {
                    et2.a(this.cd);
                }
            } else if (this.cI == g) {
                if (bw2.u == 3 && bw2.R == 7) {
                    et2.a(this.cb);
                }
            } else if (this.cI == j) {
                et2.a(this.cf);
            } else {
                if (fu.a == fu.w && bw2.x == 1) {
                    et2.a(this.bQ);
                    if (bw2.u == 3) {
                        et2.a(this.bW);
                    }
                }
                if (fu.a != fu.w) {
                    et2.a(this.bJ);
                    if (bw2.u == 4 && bw2.L < 2) {
                        et2.a(this.bP);
                    }
                }
                if (fu.a == fu.v) {
                    et2.a(this.bM);
                }
            }
        } else if (this.K == 9) {
            if (bw2.u == 4 || bw2.u == 7) {
                et2.a(this.bU);
            } else {
                et2.a(this.bS);
            }
        } else if (this.K != 15) {
            if (this.K == 13) {
                if (this.cI == i && bw2.u == 9) {
                    et2.a(this.cg);
                    et2.a(this.ce);
                }
            } else if (this.K == 12) {
                et2.a(this.bJ);
            } else {
                et et3;
                this.bI.a = df.al;
                if (this.bw == er.a) {
                    this.bI.a = this.cJ;
                }
                if (bw2.u == 6 && bw2.q <= 0L) {
                    this.bI.a = df.bk;
                }
                if (this.cI == h) {
                    et2.a(this.cc);
                } else if (!(this.cI == k || this.F || (bw2 = (bw)(et3 = this.bF).a(this.bB)) == null && bw2.b())) {
                    if (bw2.u == 4 || bw2.u == 7) {
                        et2.a(this.ci);
                        et2.a(this.cj);
                        et2.a(this.ck);
                        et2.a(this.cq);
                    } else {
                        et2.a(this.bI);
                    }
                }
                if (this.cI == e) {
                    this.bI.a = df.Z;
                    et2.a(this.bZ);
                }
            }
        }
        if (this.K == 0) {
            et2.a(this.cE);
        }
        return et2;
    }

    /*
     * Unable to fully structure code
     */
    public final void a(bx var1_1) {
        var2_2 = this.K == 15 ? bw.aa : (this.K == 0 || this.K == 16 ? bw.V : (this.K == 9 ? bw.W : (this.K == 13 ? bw.X : (this.K == 12 ? bw.Y : this.bF))));
        fu.a(var1_1);
        var1_1.d(this.V - fm.aN, this.W, fm.S + (fm.aN << 1), fm.T - fm.aN / 2 + 1);
        var1_1.a(-p.e.a, -p.e.b);
        var3_3 = var2_2.c();
        if (var3_3 > 42) {
            var3_3 = 42;
        }
        if (this.cK) {
            var3_3 = this.bF.c();
        }
        var4_4 = var3_3 * this.bH;
        var5_5 = 0;
        while (var5_5 < var3_3) {
            block37: {
                var6_9 = (bw)var2_2.a(var5_5 + var4_4);
                if (var6_9 == null) break block37;
                if (var6_9.u != 7) ** GOTO lbl22
                var7_11 = bw.b(var6_9.O);
                if (var7_11 == null) {
                    bw.c(var6_9.O);
                } else {
                    var6_9.a(var7_11.g, var7_11.t, 7, var6_9.q, var6_9.Q, var7_11.h, (short)var7_11.P, var7_11.A, var7_11.x, var7_11.y);
                    var6_9.d(var7_11.N);
lbl22:
                    // 2 sources

                    var6_9.a(var1_1, this.V + fm.aM / 2 + var5_5 % this.bx * fm.aM, this.W + fm.aM / 2 + var5_5 / this.bx * fm.aM, fm.aM, 0, 0);
                }
                if (var6_9.p > 0) {
                    var1_1.a(cg.am, 0, 0, fm.aM - 1, fm.aM - 1, 0, this.V + fm.aM / 2 + var5_5 % this.bx * fm.aM, this.W + fm.aM / 2 + var5_5 / this.bx * fm.aM, 3);
                }
                if (this.K == 16 && !cn.g.e_() && bw.aa.c() > 0) {
                    var7_12 = 0;
                    while (var7_12 < bw.aa.c()) {
                        var8_14 = (j)bw.aa.a(var7_12);
                        if (var8_14.O == var6_9.O) {
                            var1_1.a(-2737107);
                            var1_1.b(this.V + fm.aM / 2 + var5_5 % this.bx * fm.aM - fm.aM / 2 + 4, this.W + fm.aM / 2 + var5_5 / this.bx * fm.aM - fm.aM / 2 + 4, fm.aM - 8, fm.aM - 8);
                        }
                        ++var7_12;
                    }
                }
                if (this.cI == fo.r || this.cI == fo.p || this.cI == fo.l || this.cI == fo.m || this.cI == fo.n) {
                    if (c.l != null && var6_9.O == c.l.O && var6_9.u == c.l.u) {
                        var1_1.a(-397307);
                        var1_1.b(this.V + fm.aM / 2 + var5_5 % this.bx * fm.aM - fm.aM / 2 + 4, this.W + fm.aM / 2 + var5_5 / this.bx * fm.aM - fm.aM / 2 + 4, fm.aM - 8, fm.aM - 8);
                    }
                    if (c.G.c() > 0) {
                        var7_13 = 0;
                        while (var7_13 < c.G.c()) {
                            var8_14 = (j)c.G.a(var7_13);
                            var1_1.a(-397307);
                            if (var8_14 != null && (var6_9.A == bw.a || var6_9.A == bw.b || this.cI == fo.p) && var6_9.O == var8_14.O && var6_9.u == var8_14.u) {
                                var1_1.b(this.V + fm.aM / 2 + var5_5 % this.bx * fm.aM - fm.aM / 2 + 4, this.W + fm.aM / 2 + var5_5 / this.bx * fm.aM - fm.aM / 2 + 4, fm.aM - 8, fm.aM - 8);
                            }
                            ++var7_13;
                        }
                    }
                } else if (this.cI == fo.d) {
                    if (c.l != null && (var6_9.O == c.l.O && var6_9.u == c.l.u || var6_9.u == 7 && var6_9.A == 11 && c.D)) {
                        var1_1.a(-397307);
                        var1_1.b(this.V + fm.aM / 2 + var5_5 % this.bx * fm.aM - fm.aM / 2 + 4, this.W + fm.aM / 2 + var5_5 / this.bx * fm.aM - fm.aM / 2 + 4, fm.aM - 8, fm.aM - 8);
                    }
                } else if (this.cI == fo.f) {
                    if (c.n != null && var6_9.O == c.n.O && var6_9.u == c.n.u) {
                        var1_1.a(-397307);
                        var1_1.b(this.V + fm.aM / 2 + var5_5 % this.bx * fm.aM - fm.aM / 2 + 4, this.W + fm.aM / 2 + var5_5 / this.bx * fm.aM - fm.aM / 2 + 4, fm.aM - 8, fm.aM - 8);
                    }
                    if (c.m != null && var6_9.O == c.m.O && var6_9.u == c.m.u) {
                        var1_1.a(-2737107);
                        var1_1.b(this.V + fm.aM / 2 + var5_5 % this.bx * fm.aM - fm.aM / 2 + 4, this.W + fm.aM / 2 + var5_5 / this.bx * fm.aM - fm.aM / 2 + 4, fm.aM - 8, fm.aM - 8);
                    }
                } else if (this.cI == fo.g && c.o != null && var6_9.O == c.o.O && var6_9.u == c.o.u) {
                    var1_1.a(-397307);
                    var1_1.b(this.V + fm.aM / 2 + var5_5 % this.bx * fm.aM - fm.aM / 2 + 4, this.W + fm.aM / 2 + var5_5 / this.bx * fm.aM - fm.aM / 2 + 4, fm.aM - 8, fm.aM - 8);
                }
                if (var6_9.u == 4 && var6_9.L < 2 && this.K == 0 && bq.s[var6_9.L].b > 0) {
                    var1_1.a(cg.am, 0, 0, fm.aM - 1, fm.aM - 1, 0, this.V + fm.aM / 2 + var5_5 % this.bx * fm.aM, this.W + fm.aM / 2 + var5_5 / this.bx * fm.aM, 3);
                }
            }
            ++var5_5;
        }
        var1_1.a(fm.bf[1]);
        var1_1.b(this.V, this.W, fm.S, fm.aM * this.by);
        var5_5 = 0;
        while (var5_5 < this.bx / 2) {
            var1_1.b(this.V + fm.aM + (var5_5 * fm.aM << 1), this.W, fm.aM, fm.aM * this.by);
            ++var5_5;
        }
        var5_5 = 0;
        while (var5_5 < this.by / 2) {
            var1_1.b(this.V, this.W + fm.aM + (var5_5 * fm.aM << 1), fm.S, fm.aM);
            ++var5_5;
        }
        if (this.bB > -1 && fm.aO == 1) {
            var1_1.a(fm.bf[2]);
            var1_1.b(this.V + (this.bB - this.bH * 42) % this.bx * fm.aM + 1, this.W + (this.bB - this.bH * 42) / this.bx * fm.aM + 1, fm.aM - 2, fm.aM - 2);
            var1_1.a(fm.bf[3]);
            var1_1.b(this.V + (this.bB - this.bH * 42) % this.bx * fm.aM, this.W + (this.bB - this.bH * 42) / this.bx * fm.aM, fm.aM, fm.aM);
        }
        if (!fu.p.a && fu.s == null && fu.t == null && fm.aO == 1 && fm.bi > fm.aX) {
            this.a(var1_1, false);
            if (this.cH != null) {
                var5_5 = 0;
                while (var5_5 < this.cH.c()) {
                    var6_9 = (bt)this.cH.a(var5_5);
                    var6_9.a(var1_1, var6_9.h, var6_9.i);
                    ++var5_5;
                }
            }
        }
        if (cn.q.a >= 0) {
            var5_6 = null;
            if (this.bB > -1 && fm.aO == 1) {
                var5_6 = (bw)var2_2.a(this.bB);
            }
            if (!fu.p.a && fu.s == null && fu.t == null) {
                cn.q.a(var1_1, var5_6, this.K);
            }
        }
        if (!fu.D && this.cI == fo.b) {
            var5_7 = null;
            if (this.bB > -1 && fm.aO == 1) {
                var5_7 = (bw)var2_2.a(this.bB);
            }
            var6_10 = cn.g.cb;
            if (var5_7 != null) {
                var6_10 = var5_7.t;
            }
            fm.a(var1_1, var6_10);
        }
        if (!cn.g.e_() && this.K == 15 && this.bB >= 0 && this.bB < bw.ab.c() && (var5_8 = (fi)bw.ab.a(this.bB)) != null) {
            o.k.a(var1_1, String.valueOf(df.bb) + ": " + j.a((long)var5_8.a) + " " + df.bP, this.V, this.W + fm.aM * 6, 0, false);
        }
    }

    public final void a() {
        if (this.K != 0 && this.K != 16 && this.K != 9 && this.K != 13 && this.bH != 0) {
            this.bH = 0;
        }
        if (cn.q.a > 0) {
            cn.q.h();
        }
        if (fm.aO == 1) {
            if (this.aY != null) {
                this.aY.c();
            }
            if (fu.B) {
                this.cG.c();
            } else {
                p.e.a();
            }
            Object object = this.K == 15 ? bw.aa : (this.K == 0 || this.K == 16 ? bw.V : (this.K == 9 ? bw.W : (this.K == 12 ? bw.Y : this.bF)));
            if (((et)object).c() == 0) {
                fm.aO = 0;
                return;
            }
            if (this.bB >= ((et)object).c()) {
                if (fu.B) {
                    this.bB = -1;
                    this.cH = null;
                } else {
                    this.bB = ((et)object).c() - 1;
                }
            }
            if (this.K != e) {
                int n2 = this.bB;
                Object object2 = object;
                object = this;
                if (fm.bi < fm.aX + 2 && ++fm.bi == fm.aX) {
                    super.f();
                }
                if (((fm)object).bj == null && n2 >= 0 && n2 < ((et)object2).c()) {
                    object2 = (bw)((et)object2).a(n2);
                    if (((bw)object2).u != 5) {
                        if (((bw)object2).k == null) {
                            if (((bw)object2).o % 100 == 3) {
                                if (((fm)object).K == 0 || ((fm)object).K == 16) {
                                    q.a().a((byte)0, (byte)((bw)object2).O);
                                }
                                ++((bw)object2).o;
                            } else {
                                ++((bw)object2).o;
                            }
                        } else {
                            ((fm)object).bu = ((bw)object2).J;
                            ((fm)object).bj = ((bw)object2).k;
                            ((fm)object).bm = ((bw)object2).m;
                            super.b((bw)object2);
                        }
                    }
                }
            }
        } else {
            fm.bi = 0;
        }
        if (this.bH == 0 && this.bB > 42 && !this.cK) {
            this.bB = -1;
        }
    }

    public final void d() {
        block21: {
            boolean bl2;
            int n2;
            et et2;
            block24: {
                block23: {
                    block22: {
                        et2 = this.K == 15 ? bw.aa : (this.K == 0 || this.K == 16 ? bw.V : (this.K == 9 ? bw.W : (this.K == 12 ? bw.Y : this.bF)));
                        if (fm.aO != 1) break block21;
                        n2 = this.bB;
                        bl2 = false;
                        if (this.aY != null) {
                            if (fu.am[2]) {
                                this.aY.e = this.aY.e > 0 ? (this.aY.e -= fu.ac) : 0;
                                fu.d(2);
                            } else if (fu.am[8]) {
                                this.aY.e = this.aY.e < this.aY.g ? (this.aY.e += fu.ac) : this.aY.g;
                                fu.d(8);
                            }
                        } else if (fu.am[2]) {
                            this.bB -= this.bx;
                            fu.d(2);
                            bl2 = true;
                        } else if (fu.am[8]) {
                            this.bB += this.bx;
                            fu.d(8);
                            bl2 = true;
                        }
                        if (!fu.am[4]) break block22;
                        if (this.bB % this.bx == 0 && this.bH == 0) {
                            fm.aO = 0;
                        } else {
                            --this.bB;
                        }
                        if (this.bH == 1 && this.bB == 41) {
                            this.bH = (byte)(this.bH - 1);
                        }
                        if (this.bH == 2 && this.bB == 82) {
                            this.bH = (byte)(this.bH - 1);
                        }
                        fu.d(4);
                        break block23;
                    }
                    if (!fu.am[6]) break block24;
                    ++this.bB;
                    fu.d(6);
                    if (G > 1 && this.bB > 0 && this.bB % 42 == 0) {
                        this.bH = (byte)(this.bH + 1);
                        if (this.bH > G - 1) {
                            this.bH = 0;
                            this.bB = 0;
                        }
                    }
                }
                bl2 = true;
            }
            if (bl2) {
                this.aY = null;
                this.bB = cg.a(this.bB, et2.c() - 1, false);
                if (!(fu.B || this.K != 0 && this.K != 16 && this.K != 9 && this.K != 15)) {
                    this.aa = this.bO;
                }
                ev.g = 10;
            }
            if (n2 != this.bB) {
                p.e.a(0, (this.bB / this.bx - 1) * fm.aM);
                fm.bi = 0;
            }
        }
        super.d();
    }

    private void f() {
        try {
            j j2;
            this.bj = null;
            this.bk = null;
            this.bl = null;
            Object object = this.K == 15 ? bw.aa : (this.K == 0 || this.K == 16 ? bw.V : (this.K == 9 ? bw.W : (this.K == 12 ? bw.Y : this.bF)));
            if (this.bB >= ((et)object).c() || this.bB < 0) {
                if (this.bB > ((et)object).c() - 1) {
                    this.bB = ((et)object).c() - 1;
                }
                fm.bi = 0;
                return;
            }
            if ((object = (bw)((et)object).a(this.bB)) != null && ((bw)object).b()) {
                fm.bi = 0;
                return;
            }
            if (((bw)object).u == 9) {
                ah.i = (eb)object;
                this.R = true;
            } else {
                this.R = false;
            }
            this.bp = ((bw)object).g;
            this.br = ((bw)object).N;
            if (((bw)object).u == 7 && (j2 = bw.b(((bw)object).O)) != null) {
                this.br = j2.N;
                if (this.K == 15 && ((bw)object).H) {
                    this.bl = ((bw)object).l;
                    this.bo = ((bw)object).n;
                }
            }
            this.bu = ((bw)object).J;
            if (((bw)object).u == 3 || this.K == 8) {
                this.bl = ((bw)object).l;
                this.bo = ((bw)object).n;
            }
            this.aY = null;
            if (fm.aU > 0) {
                int n2 = 1;
                this.bj = ((bw)object).k;
                this.bm = ((bw)object).m;
                if (((bw)object).k != null) {
                    n2 = 1 + this.bj.length;
                }
                if (((bw)object).l != null) {
                    n2 += ((bw)object).l.length;
                }
                if (n2 * fu.ac > fm.U - this.bC) {
                    this.aY = new bp(fm.aV, fm.aW, fm.aU, fm.U, 0, 0, n2 * fu.ac - (fm.U - this.bC));
                } else if (fu.B) {
                    this.aY = new bp(fm.aV, fm.aW, fm.aU, fm.U, 0, 0, 0);
                }
                this.c((bw)object);
                return;
            }
            this.bq = ((bw)object).s;
            this.b((bw)object);
            if (this.bB % this.bx < 2) {
                this.bs = this.V + fm.aM / 2 + this.bB % this.bx * fm.aM;
                return;
            }
            if (this.bB % this.bx < 5) {
                this.bs = this.V + fm.aM / 2 + this.bB % this.bx * fm.aM - this.bq / 2;
                return;
            }
            this.bs = this.V + fm.aM / 2 + this.bB % this.bx * fm.aM - this.bq;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void b(bw bw2) {
        int n2 = 0;
        if (p.e.b > 0) {
            n2 = p.e.b / fm.aM;
        }
        int n3 = 1;
        this.bj = bw2.k;
        this.bu = bw2.J;
        this.bm = bw2.m;
        if (bw2.k != null) {
            n3 = 1 + this.bj.length;
        }
        if (bw2.l != null) {
            n3 += bw2.l.length;
        }
        if (this.bB / this.bx < this.bz / 2 + n2) {
            this.bt = this.W + (this.bB / this.bx + 1) * fm.aM + 2;
            if (this.bt - p.e.b + (n3 + 1) * fu.ac > fu.Y - (fu.ab - 5)) {
                this.bt = fu.Y - (fu.ab - 5) - ((n3 + 1) * fu.ac - p.e.b);
            }
        } else if (dx.h) {
            n2 = this.bB;
            if (this.bH > 0) {
                n2 -= 42;
            }
            this.bt = this.W + (n2 / this.bx + 1) * fm.aM + 2;
            if (this.bt - p.e.b + (n3 + 1) * fu.ac > fu.Y - (fu.ab - 5)) {
                this.bt = fu.Y - (fu.ab - 5) - ((n3 + 1) * fu.ac - p.e.b);
            }
        } else {
            this.bt = this.W + (this.bB / this.bx + 1) * fm.aM - 7 - n3 * fu.ac - p.e.b;
            if (this.bt - p.e.b < 6) {
                this.bt = 6 + p.e.b;
            }
        }
        if (dx.h && this.bt >= fu.Y / 4) {
            this.bt = fu.Y / 2;
        }
        if ((n3 + 1) * fu.ac > fm.U - this.bC) {
            this.aY = new bp(this.bs, this.bt, this.bq, fm.U, 0, 0, (n3 + 1) * fu.ac - (fm.U - this.bC));
        }
        this.c(bw2);
    }

    private void c(bw bw2) {
        if (this.K == 0 && bw2.u == 3 && (bw2.M == 4 || bw2.M == cn.g.bx) && bw2.R < 12) {
            int n2;
            Object object;
            int n3;
            int n4 = fp.l[bw2.R];
            Object object2 = null;
            if (n4 == -1) {
                n4 = 0;
                n3 = 0;
                bw bw3 = (bw)bw.U.a("3");
                object = (bw)bw.U.a("9");
                if (bw3 == null) {
                    object2 = object;
                } else if (object == null) {
                    object2 = bw3;
                } else {
                    n2 = 0;
                    while (n2 < bw3.j.length) {
                        n4 += bw3.j[n2].b;
                        ++n2;
                    }
                    n2 = 0;
                    while (n2 < ((bw)object).j.length) {
                        n3 += ((bw)object).j[n2].b;
                        ++n2;
                    }
                    object2 = n4 >= n3 ? object : bw3;
                }
            } else {
                object2 = (bw)bw.U.a("" + n4);
            }
            if (object2 != null && ((bw)object2).R == bw2.R && this.bj != null && ((bw)object2).J.c() <= 0) {
                this.bk = new String[this.bj.length];
                this.bn = new int[this.bj.length];
                n4 = 0;
                while (n4 < this.bk.length) {
                    this.bk[n4] = "";
                    this.bn[n4] = 0;
                    n3 = 0;
                    while (n3 < ((bw)object2).j.length) {
                        if (bw2.j[n4].a == ((bw)object2).j[n3].a) {
                            int n5 = bw2.j[n4].b - ((bw)object2).j[n3].b;
                            if (n5 >= 0) {
                                this.bn[n4] = 5;
                                this.bk[n4] = "+";
                            } else {
                                this.bk[n4] = "-";
                                this.bn[n4] = 6;
                            }
                            int n6 = n4;
                            this.bk[n6] = String.valueOf(this.bk[n6]) + bw.a((int)bw.f[bw2.j[n4].a], ak.e(n5));
                            object = String.valueOf(bw.d[bw2.j[n4].a]) + ": " + bw.a((int)bw.f[bw2.j[n4].a], bw2.j[n4].b);
                            n2 = o.i.a(String.valueOf(object) + " " + this.bk[n4]);
                            if (this.bq >= n2 + 10) break;
                            this.bq = n2 + 10;
                            break;
                        }
                        ++n3;
                    }
                    ++n4;
                }
            }
        }
    }

    public final void e() {
        int n2 = 0;
        if (this.aY != null && fu.c(this.aY.c, this.aY.d, this.aY.a, this.aY.b)) {
            this.aY.a();
            n2 = 1;
        }
        if (fu.B && n2 == 0) {
            this.cG.a();
            p.e.b = this.cG.f;
        }
        if (fu.b(this.V, this.W, this.bx * fm.aM, fm.T - fm.aN / 2) && n2 == 0) {
            n2 = (fu.af - this.V) / fm.aM + (fu.ag - this.W + p.e.b) / fm.aM * this.bx;
            int n3 = 0;
            n3 = this.K == 15 ? bw.aa.c() : (this.K == 0 || this.K == 16 ? bw.V.c() : (this.K == 9 ? bw.W.c() : (this.K == 12 ? bw.Y.c() : (this.K == 13 ? bw.X.c() : this.bF.c()))));
            if (n2 >= 0 && n2 < n3) {
                fu.T = false;
                n3 = this.bB;
                if (this.bH == 1) {
                    n3 -= 42;
                }
                if (n2 == n3) {
                    if (fm.aU == 0) {
                        if (this.K == 0 || this.K == 16 || this.K == 9 || this.K == 15 || this.K == 12 || this.K == 8 && this.cI == e || this.K == 13) {
                            this.bO.a();
                        } else if (this.cI == h) {
                            this.cc.a();
                        } else {
                            this.bI.a();
                        }
                    }
                } else {
                    fm.bi = 0;
                    this.bB = n2 + 42 * this.bH;
                    if (this.bH == 0 && this.bB == 42) {
                        this.bB = -1;
                    }
                    if (this.bH == 1 && this.bB == 84) {
                        this.bB = -1;
                    }
                    if (this.bH == 3 && this.bB == 126) {
                        this.bB = -1;
                    }
                    if (this.cK) {
                        this.bB = n2;
                    }
                    fo fo2 = this;
                    if (fm.aU > 0 && fu.B) {
                        fo2.bC = 0;
                        Object object = fo2.K == 15 ? bw.aa : (fo2.K == 0 || fo2.K == 16 ? bw.V : (fo2.K == 9 ? bw.W : fo2.bF));
                        if (fo2.bB >= 0 && fo2.bB < ((et)object).c()) {
                            object = (bw)((et)object).a(fo2.bB);
                            fo2.cH = fo2.a((bw)object);
                            fo2.b(fo2.cH);
                            fo2.bC = (fo2.cH.c() + 1) / 2 * bt.k;
                        }
                    }
                    this.aY = null;
                }
                if (fm.aO != 1) {
                    fm.aO = 1;
                }
            } else {
                this.bB = -1;
                fm.bi = 0;
                this.aY = null;
            }
        }
        if (this.cH != null && fm.aO == 1 && fm.bi > fm.aX) {
            int n4 = 0;
            while (n4 < this.cH.c()) {
                bt bt2 = (bt)this.cH.a(n4);
                bt2.b();
                ++n4;
            }
        }
        super.e();
    }
}

