/*
 * Decompiled with CFR 0.152.
 */
public final class c
extends fm {
    private byte bv = 0;
    public static byte a = 0;
    public static byte b = 1;
    public static byte c = (byte)2;
    public static byte d = (byte)3;
    public static byte e = (byte)4;
    public static byte f = (byte)5;
    public static byte g = (byte)6;
    private static byte bw = 0;
    private static byte bx = 1;
    private static byte by = (byte)2;
    public static String[] h = new String[]{"", "", "", "", ""};
    public static byte[] i = new byte[5];
    private int bz;
    private int bA;
    private int bB = 12;
    private int bC = 140;
    private int[][] bD;
    public static String[] j;
    private int bE;
    private int bF;
    public static b[] k;
    public static j l;
    public static j m;
    public static j n;
    public static j o;
    public static int[] p;
    public static short[] q;
    public static int[] r;
    public static b[] s;
    public static int t;
    public static int u;
    public static String v;
    public static int w;
    public static short x;
    public static short y;
    public static String z;
    public static String A;
    public static byte B;
    public static byte C;
    public static boolean D;
    private static boolean bG;
    private bt bH;
    private bt bI;
    private bt bJ;
    private bt bK;
    private bt bL;
    public static et E;
    public static String F;
    private et bM = new et("TabRebuildItem vecListCmd");
    public static et G;
    public static boolean H;
    private static boolean bN;
    private ga bO = new ga();
    public static bw I;
    private int bP;
    private long bQ;
    public static byte J;

    static {
        t = 0;
        v = "";
        w = 0;
        x = 0;
        y = 0;
        z = "test nao";
        B = 0;
        C = 0;
        D = false;
        E = new et("TabRebuildItem vecEffRe");
        F = "";
        G = new et("TabRebuildItem vecGem");
        H = false;
        bN = false;
        I = null;
        J = 0;
    }

    public c(String string, byte by2) {
        bN = false;
        this.bb = false;
        this.ba = null;
        this.bv = by2;
        this.K = (byte)10;
        this.X = string;
        this.V = this.L + fm.aM + fm.aN * 3;
        this.W = 0 + fu.Y / 5 + fm.aM;
        this.bz = (fm.S - 8) / 32;
        this.bA = (fm.T - 8) / 32;
        if (fm.aU > 0) {
            this.bC = fm.aU;
            this.bE = fm.aV;
            this.bF = fm.aW + fm.aM / 2;
        } else {
            this.bE = this.V + fm.S / 2 - this.bC / 2;
            this.bF = this.W + 4;
            if (this.bF > fu.Y - fu.ab - 150 - fu.ab) {
                this.bF = fu.Y - fu.ab - 150 - fu.ab;
            }
        }
        if (fu.D) {
            this.bF = fu.Y - fu.ab - 150 - fu.ab;
        }
        this.aT = new bt(df.ag, -1, this);
        this.bI = new bt(df.bL, 1, this);
        if (fu.B) {
            this.aT.a = df.aa;
        }
        if (this.bv == 0 || this.bv == d || this.bv == f || this.bv == e || this.bv == g) {
            this.bD = dx.a(6, 2);
            this.bD[4][0] = this.V + fm.S / 2;
            this.bD[4][1] = this.W + fm.T / 2 - 52;
            this.bD[2][0] = this.V + fm.S / 2 + 52;
            this.bD[2][1] = this.W + fm.T / 2 - 16;
            this.bD[1][0] = this.V + fm.S / 2 + 32;
            this.bD[1][1] = this.W + fm.T / 2 + 45;
            this.bD[3][0] = this.V + fm.S / 2 - 32;
            this.bD[3][1] = this.W + fm.T / 2 + 45;
            this.bD[0][0] = this.V + fm.S / 2 - 52;
            this.bD[0][1] = this.W + fm.T / 2 - 16;
            this.bD[5][0] = this.V + fm.S / 2;
            this.bD[5][1] = this.W + fm.T / 2;
            D = false;
            this.Z = null;
            bG = false;
            this.bH = new bt(df.eh, 0, this);
            this.bL = new bt(df.i, 9, this);
            if (fm.aU > 0) {
                int n2 = fm.aW + this.N;
                by2 = (byte)fm.aV;
                if (fm.aZ) {
                    this.bH.a(by2 + fm.aU / 2, n2 - 10, cf.v, this.bH.a);
                    this.bL.a(by2 + fm.aU / 2, n2 - 10, cf.v, this.bL.a);
                } else {
                    this.bH.a(by2 + fm.aU / 2, n2 - 15, null, this.bH.a);
                    this.bL.a(by2 + fm.aU / 2, n2 - 15, null, this.bL.a);
                }
            } else if (fu.B) {
                this.bH.a(bt.j / 2 + 2, fu.Y - bt.k / 2 - 2, null, this.bH.a);
                this.bL.a(bt.j / 2 + 2, fu.Y - bt.k / 2 - 2, null, this.bL.a);
                this.bI.a(fu.X - bt.j / 2 - 2, fu.Y - bt.k / 2 - 2, null, this.bI.a);
            }
        } else if (this.bv == b) {
            this.bD = dx.a(2, 2);
            this.bD[1][0] = this.V + fm.S / 2 + 52;
            this.bD[1][1] = this.W + fm.T / 2 - 16;
            this.bD[0][0] = this.V + fm.S / 2 - 52;
            this.bD[0][1] = this.W + fm.T / 2 - 16;
            this.bJ = new bt(df.fl, 3, this);
            if (fm.aU > 0) {
                int n3 = fm.aW + this.N;
                by2 = (byte)fm.aV;
                if (fm.aZ) {
                    this.bJ.a(by2 + fm.aU / 2, n3 - 10, cf.v, this.bJ.a);
                } else {
                    this.bJ.a(by2 + fm.aU / 2, n3 - 15, null, this.bJ.a);
                }
            } else if (fu.B) {
                this.bJ.a(bt.j / 2 + 2, fu.Y - bt.k / 2 - 2, null, this.bJ.a);
                this.bI.a(fu.X - bt.j / 2 - 2, fu.Y - bt.k / 2 - 2, null, this.bI.a);
            }
        } else if (this.bv == c) {
            this.bD = dx.a(7, 2);
            this.bD[1][0] = this.V + fm.S / 2;
            this.bD[1][1] = this.W + fm.T / 2 - 52;
            this.bD[5][0] = this.V + fm.S / 2 + 46;
            this.bD[5][1] = this.W + fm.T / 2 - 26;
            this.bD[2][0] = this.V + fm.S / 2 + 46;
            this.bD[2][1] = this.W + fm.T / 2 + 26;
            this.bD[4][0] = this.V + fm.S / 2;
            this.bD[4][1] = this.W + fm.T / 2 + 52;
            this.bD[0][0] = this.V + fm.S / 2 - 46;
            this.bD[0][1] = this.W + fm.T / 2 + 26;
            this.bD[3][0] = this.V + fm.S / 2 - 46;
            this.bD[3][1] = this.W + fm.T / 2 - 26;
            this.bD[6][0] = this.V + fm.S / 2;
            this.bD[6][1] = this.W + fm.T / 2;
            this.bK = new bt(df.fy, 4, this);
            if (fm.aU > 0) {
                int n4 = fm.aW + this.N;
                by2 = (byte)fm.aV;
                if (fm.aZ) {
                    this.bK.a(by2 + fm.aU / 2, n4 - 10, cf.v, this.bK.a);
                } else {
                    this.bK.a(by2 + fm.aU / 2, n4 - 15, null, this.bK.a);
                }
            } else if (fu.B) {
                this.bK.a(bt.j / 2 + 2, fu.Y - bt.k / 2 - 2, null, this.bK.a);
                this.bI.a(fu.X - bt.j / 2 - 2, fu.Y - bt.k / 2 - 2, null, this.bI.a);
            }
        }
        this.b();
        if (this.bv == f || this.bv == e || this.bv == d || this.bv == 0 || this.bv == b || this.bv == g) {
            this.ba = aq.a("/interface/rebuild.img");
            return;
        }
        if (this.bv == c) {
            this.ba = aq.a("/interface/rebuild2.img");
        }
    }

    private void f() {
        this.bj = null;
        this.bk = null;
        this.bl = null;
        if (l != null && c.l.g != null) {
            this.bp = c.l.g;
        }
        this.aY = null;
        if (l != null) {
            int n2 = 1;
            this.bj = c.l.k;
            this.bu = c.l.J;
            this.bl = c.l.l;
            this.bo = c.l.n;
            this.bm = c.l.m;
            this.br = c.l.N;
            if (c.l.k != null) {
                n2 = 1 + this.bj.length;
            }
            if (c.l.l != null) {
                n2 += c.l.l.length;
            }
            if (n2 * fu.ac > fm.U - 30) {
                this.aY = new bp(fm.aV, fm.aW, fm.aU, fm.U, 0, 0, n2 * fu.ac - (fm.U - 30));
                return;
            }
            if (fu.B) {
                this.aY = new bp(fm.aV, fm.aW, fm.aU, fm.U, 0, 0, 0);
            }
            return;
        }
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: 
            case 9: {
                if (n2 == 9) {
                    bN = true;
                }
                if (this.bv == g) {
                    if (this.be && l != null) {
                        q.a().c((byte)4, (short)c.l.O, (byte)c.l.u);
                        G.d();
                        return;
                    }
                    if (this.bd) {
                        q.a().m((byte)3);
                        G.d();
                        break;
                    }
                    if (G.c() > 0) {
                        j j2 = (j)G.a(0);
                        if (j2 == null) break;
                        q.a().c((byte)2, (short)j2.O, (byte)j2.u);
                        G.d();
                        break;
                    }
                    fu.a(df.u);
                    break;
                }
                if (this.bv == f) {
                    int n4 = -1;
                    if (l != null && G.c() > 0) {
                        j j3 = (j)G.a(0);
                        if (j3 != null) {
                            n4 = j3.O;
                        }
                        q.a().a(by, c.l.O, n4, -1, -1);
                        break;
                    }
                    fu.a(df.I);
                    break;
                }
                if (this.bv == e) {
                    if (G.c() > 0) {
                        j j4 = (j)G.a(0);
                        if (j4 == null) break;
                        q.a().a(bx, j4.O, -1, -1, -1);
                        break;
                    }
                    fu.a(df.L);
                    break;
                }
                if (this.bv == d) {
                    if (l != null && G.c() > 0) {
                        int[] nArray = new int[]{-1, -1, -1};
                        int n5 = 0;
                        while (n5 < G.c()) {
                            j j5 = (j)G.a(n5);
                            if (j5 != null) {
                                nArray[n5] = j5.O;
                            }
                            ++n5;
                        }
                        q.a().a((byte)0, c.l.O, nArray[0], nArray[1], nArray[2]);
                        break;
                    }
                    fu.a(df.P);
                    break;
                }
                if (l == null) break;
                String string = "";
                int n6 = 0;
                et et2 = new et("TabRebuildItem menu");
                if (c.k[c.l.z].c != 0) {
                    et2.a(new bt(df.bP, 2, 0, (cg)this));
                    string = String.valueOf(df.el) + j.a((long)c.k[c.l.z].c) + " " + df.bP + "?";
                    ++n6;
                }
                if (c.k[c.l.z].d != 0) {
                    et2.a(new bt(df.bQ, 2, 1, (cg)this));
                    string = String.valueOf(df.el) + c.k[c.l.z].d + " " + df.bQ + "?";
                    ++n6;
                }
                if (n6 == 2) {
                    string = String.valueOf(df.ei) + j.a((long)c.k[c.l.z].c) + " " + df.bP + df.ej + c.k[c.l.z].d + " " + df.bQ + "?";
                }
                fu.p.a(et2, string, fr.f, (byte)2, false, 0);
                break;
            }
            case 1: {
                if (fm.aU != 0) break;
                bG = l != null && (this.bv == 0 || this.bv == d) || m != null && n != null && this.bv == b || this.bv == c && s != null || this.bv == g ? !bG : false;
                if (bG) {
                    if (!fu.B) {
                        this.bI.a = df.aa;
                        break;
                    }
                    this.bI.a(this.bE + this.bC - 12, this.bF + 10, cf.t, "");
                    break;
                }
                if (!fu.B) {
                    this.bI.a = df.bL;
                    break;
                }
                this.bI.a = df.bL;
                this.bI.a(fu.X - bt.j / 2, fu.Y - bt.k / 2, null, this.bI.a);
                break;
            }
            case 2: {
                if (l == null) break;
                fu.p.f();
                q.a().b((byte)2, (short)0, (byte)n3);
                if (fm.aU == 0) {
                    bG = false;
                    if (!fu.B) {
                        this.bI.a = df.bL;
                    } else {
                        this.bI.a = df.bL;
                        this.bI.a(fu.X - bt.j / 2, fu.Y - bt.k / 2, null, this.bI.a);
                    }
                }
                fu.a(df.aH, new bt(df.aa, -1));
                break;
            }
            case 3: {
                if (n == null || m == null) break;
                q.a().b((byte)1, (short)0);
                fu.a(df.aH, new bt(df.aa, -1));
                break;
            }
            case 4: {
                et et3 = new et("TabRebuildItem menu2");
                String string = null;
                if (o == null) {
                    string = String.valueOf(df.fx) + this.X + "? " + df.fk + ": " + j.a((long)t) + " " + df.bP + ", " + df.bH + x + ", " + df.fv + cf.a(u) + ".";
                    et3.a(new bt(df.fw, 5, 0, (cg)this));
                } else {
                    string = String.valueOf(df.fE) + v + "? " + df.fk + ": " + j.a((long)t) + " " + df.bP + ", " + df.bH + x + ", " + df.fv + cf.a(u) + ".";
                    et3.a(new bt(df.fy, 6, 0, (cg)this));
                }
                fu.p.a(et3, string, fr.f, (byte)2, false, 0);
                break;
            }
            case 5: {
                fu.p.f();
                q.a().a((byte)1, w, (short)0);
                break;
            }
            case 6: {
                fu.p.f();
                if (o == null) break;
                q.a().a((byte)3, w, (short)c.o.O);
                break;
            }
            case 7: {
                fu.p.f();
                q.a().b((byte)5, (short)c.l.O, (byte)c.l.u);
                if (fm.aU == 0) {
                    bG = false;
                    if (!fu.B) {
                        this.bI.a = df.bL;
                    } else {
                        this.bI.a = df.bL;
                        this.bI.a(fu.X - bt.j / 2, fu.Y - bt.k / 2, null, this.bI.a);
                    }
                }
                fu.a(df.aH, new bt(df.aa, -1));
            }
        }
        super.a(n2, n3);
    }

    public final void b() {
        ((c)((Object)string)).bI.a = df.bL;
        if (((c)((Object)string)).bv == 0 || ((c)((Object)string)).bv == d || ((c)((Object)string)).bv == e || ((c)((Object)string)).bv == f || ((c)((Object)string)).bv == g) {
            bN = false;
            fm.bi = 0;
            if (fm.aU > 0) {
                bG = true;
            }
            if (!fu.B) {
                if (l != null || ((c)((Object)string)).bv == e || ((c)((Object)string)).bv == g) {
                    ((cg)((Object)string)).Y = ((c)((Object)string)).bI;
                    ((cg)((Object)string)).aa = ((c)((Object)string)).bH;
                }
                ((cg)((Object)string)).Z = ((fm)((Object)string)).aT;
            } else {
                ((c)((Object)string)).bM.d();
                if (l != null) {
                    if (fm.aU > 0) {
                        ((c)((Object)string)).bM.a(((c)((Object)string)).bH);
                    } else {
                        ((c)((Object)string)).bM.a(((c)((Object)string)).bI);
                        ((c)((Object)string)).bM.a(((c)((Object)string)).bH);
                    }
                }
                if (((c)((Object)string)).bv == e) {
                    ((c)((Object)string)).bM.a(((c)((Object)string)).bH);
                    ((c)((Object)string)).bH.a = df.M;
                }
                if (((c)((Object)string)).bv == g) {
                    ((c)((Object)string)).bM.a(((c)((Object)string)).bH);
                    ((c)((Object)string)).bH.a = df.t;
                }
            }
            ((fm)((Object)string)).aY = null;
            E.d();
            B = 0;
            C = 0;
            if (l == null && ((c)((Object)string)).bv != e && ((c)((Object)string)).bv != g) {
                String string = ((fm)((Object)string)).bb ? df.gd : df.ek;
                fu.p.a(null, string, fr.f, (byte)2, false, 0);
            }
            return;
        }
        if (((c)((Object)string)).bv == b) {
            fm.bi = 0;
            if (fm.aU > 0) {
                bG = true;
            }
            if (!fu.B) {
                if (m != null && n != null && !H) {
                    ((cg)((Object)string)).Y = ((c)((Object)string)).bI;
                    ((cg)((Object)string)).aa = ((c)((Object)string)).bJ;
                }
                ((cg)((Object)string)).Z = ((fm)((Object)string)).aT;
            } else {
                ((c)((Object)string)).bM.d();
                if (!H && m != null && n != null) {
                    if (fm.aU > 0) {
                        ((c)((Object)string)).bM.a(((c)((Object)string)).bJ);
                    } else {
                        ((c)((Object)string)).bM.a(((c)((Object)string)).bI);
                        ((c)((Object)string)).bM.a(((c)((Object)string)).bJ);
                    }
                }
            }
            ((fm)((Object)string)).aY = null;
            E.d();
            B = 0;
            C = (byte)-1;
            if (H) {
                n = null;
                m = null;
                H = false;
            }
            if (m == null && n == null) {
                fu.p.a(null, df.fo, fr.f, (byte)2, false, 0);
            }
            return;
        }
        if (((c)((Object)string)).bv == c) {
            fm.bi = 0;
            if (fm.aU > 0) {
                bG = true;
            }
            if (!fu.B) {
                if (!H && s != null) {
                    ((cg)((Object)string)).Y = ((c)((Object)string)).bI;
                    ((c)((Object)string)).bK.a = df.fy;
                    if (o == null) {
                        ((c)((Object)string)).bK.a = df.fw;
                    }
                    ((cg)((Object)string)).aa = ((c)((Object)string)).bK;
                }
                ((cg)((Object)string)).Z = ((fm)((Object)string)).aT;
            } else {
                ((c)((Object)string)).bM.d();
                if (!H && s != null) {
                    ((c)((Object)string)).bK.a = df.fy;
                    if (o == null) {
                        ((c)((Object)string)).bK.a = df.fw;
                    }
                    if (fm.aU > 0) {
                        ((c)((Object)string)).bM.a(((c)((Object)string)).bK);
                    } else {
                        ((c)((Object)string)).bM.a(((c)((Object)string)).bI);
                        ((c)((Object)string)).bM.a(((c)((Object)string)).bK);
                    }
                }
            }
            ((fm)((Object)string)).aY = null;
            E.d();
            B = 0;
            C = 0;
            if (H) {
                o = null;
                H = false;
            }
        }
    }

    public final void c() {
        if (fm.aU == 0) {
            bG = false;
        }
        fm.bi = 0;
        fm.aO = 0;
        E.d();
        super.c();
    }

    public final void a(bx bx2) {
        Object object;
        int n2;
        c c2;
        Object object2;
        if (B == 0 && !fu.B && fm.aO == 1) {
            bx2.c(this.V + 2, this.W + 2, fm.S - 4, fm.T - 4);
        }
        if (fu.C) {
            fm.c(bx2, this.V + 4, this.W + 4, fm.S - 8, fm.T - 8, 4);
        } else {
            object2 = bx2;
            c2 = this;
            n2 = 0;
            while (n2 <= c2.bz) {
                int n3 = 0;
                while (n3 <= c2.bA) {
                    c2.bB = 12;
                    if (n3 == 0) {
                        c2.bB = 12;
                    }
                    if (n2 == c2.bz) {
                        if (n3 == c2.bA) {
                            ((bx)object2).a(fm.aP[c2.bB], c2.V + 4 + (fm.S - 8) - 32, c2.W + 4 + fm.T - 8 - 32, 0);
                        } else {
                            ((bx)object2).a(fm.aP[c2.bB], c2.V + 4 + (fm.S - 8) - 32, c2.W + 4 + (n3 << 5), 0);
                        }
                    } else if (n3 == c2.bA) {
                        ((bx)object2).a(fm.aP[c2.bB], c2.V + 4 + (n2 << 5), c2.W + 4 + fm.T - 8 - 32, 0);
                    } else {
                        ((bx)object2).a(fm.aP[c2.bB], c2.V + 4 + (n2 << 5), c2.W + 4 + (n3 << 5), 0);
                    }
                    ++n3;
                }
                ++n2;
            }
        }
        bx2.a(this.ba, this.V + fm.S / 2 - 54, this.W + fm.T / 2 - 52, 0);
        bx2.a(this.ba, 0, 0, 54, 105, 2, this.V + fm.S / 2, this.W + fm.T / 2 - 52, 0);
        if (this.bv == g) {
            object2 = bx2;
            c2 = this;
            n2 = 0;
            while (n2 < c2.bD.length) {
                if (B == 0 || n2 == 5) {
                    if (fu.C) {
                        fm.c((bx)object2, c2.bD[n2][0] - 10, c2.bD[n2][1] - 10, 20, 20, 2);
                    } else {
                        ((bx)object2).a(fm.aP[2], 0, 0, 20, 20, 0, c2.bD[n2][0], c2.bD[n2][1], 3);
                    }
                    if (l != null && n2 == 5 && (B != 5 || c2.bQ > 15L)) {
                        if (c.l.u == 7) {
                            j j2 = bw.b(c.l.O);
                            if (j2 != null) {
                                j2.a((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 1, 0);
                            } else {
                                bw.c(c.l.O);
                            }
                        } else {
                            l.a((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 1, 0);
                        }
                    }
                    ((bx)object2).a(cg.ap, c2.bD[n2][0], c2.bD[n2][1], 3);
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < G.c()) {
                j j3 = (j)G.a(n2);
                if (j3 != null) {
                    object = bw.b(j3.O);
                    if (object != null) {
                        ((j)object).c((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 0, 0);
                    } else {
                        bw.c(j3.O);
                    }
                    h[n2].equals("");
                }
                ++n2;
            }
        } else if (this.bv == f) {
            object2 = bx2;
            c2 = this;
            n2 = 0;
            while (n2 < c2.bD.length) {
                if (B == 0 || n2 == 5) {
                    if (fu.C) {
                        fm.c((bx)object2, c2.bD[n2][0] - 10, c2.bD[n2][1] - 10, 20, 20, 2);
                    } else {
                        ((bx)object2).a(fm.aP[2], 0, 0, 20, 20, 0, c2.bD[n2][0], c2.bD[n2][1], 3);
                    }
                    if (l != null && n2 == 5 && (B != 5 || c2.bQ > 15L)) {
                        l.a((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 1, 0);
                    }
                    ((bx)object2).a(cg.ap, c2.bD[n2][0], c2.bD[n2][1], 3);
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < G.c()) {
                j j4 = (j)G.a(n2);
                if (j4 != null) {
                    j4.c((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 0, 0);
                }
                ++n2;
            }
        } else if (this.bv == e) {
            object2 = bx2;
            c2 = this;
            n2 = 0;
            while (n2 < c2.bD.length) {
                if (B == 0 || n2 == 5) {
                    if (fu.C) {
                        fm.c((bx)object2, c2.bD[n2][0] - 10, c2.bD[n2][1] - 10, 20, 20, 2);
                    } else {
                        ((bx)object2).a(fm.aP[2], 0, 0, 20, 20, 0, c2.bD[n2][0], c2.bD[n2][1], 3);
                    }
                    if (l != null && n2 == 5 && (B != 5 || c2.bQ > 15L)) {
                        j j5 = bw.b(c.l.O);
                        if (j5 != null) {
                            j5.a((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 1, 0);
                        } else {
                            bw.c(c.l.O);
                        }
                    }
                    ((bx)object2).a(cg.ap, c2.bD[n2][0], c2.bD[n2][1], 3);
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < G.c()) {
                j j6 = (j)G.a(n2);
                if (j6 != null) {
                    j6.c((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 0, 0);
                }
                ++n2;
            }
        } else if (this.bv == d) {
            object2 = bx2;
            c2 = this;
            n2 = 0;
            while (n2 < c2.bD.length) {
                if (B == 0 || n2 == 5) {
                    if (fu.C) {
                        fm.c((bx)object2, c2.bD[n2][0] - 10, c2.bD[n2][1] - 10, 20, 20, 2);
                    } else {
                        ((bx)object2).a(fm.aP[2], 0, 0, 20, 20, 0, c2.bD[n2][0], c2.bD[n2][1], 3);
                    }
                    if (l != null && n2 == 5 && (B != 5 || c2.bQ > 15L)) {
                        l.a((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 1, 0);
                    }
                    ((bx)object2).a(cg.ap, c2.bD[n2][0], c2.bD[n2][1], 3);
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < G.c()) {
                j j7 = (j)G.a(n2);
                if (j7 != null) {
                    j7.c((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 0, 0);
                }
                ++n2;
            }
        } else if (this.bv == 0) {
            object2 = bx2;
            c2 = this;
            n2 = 0;
            while (n2 < c2.bD.length) {
                if (B == 0 || n2 == 5) {
                    if (fu.C) {
                        fm.c((bx)object2, c2.bD[n2][0] - 10, c2.bD[n2][1] - 10, 20, 20, 2);
                    } else {
                        ((bx)object2).a(fm.aP[2], 0, 0, 20, 20, 0, c2.bD[n2][0], c2.bD[n2][1], 3);
                    }
                    if (l != null) {
                        if (c2.bb) {
                            if (n2 < 5) {
                                l.a((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 1, 0);
                            } else if (c.l.ak != null) {
                                j j8 = bw.b(c.l.ak.O);
                                if (j8 != null) {
                                    j8.a((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 1, 0);
                                } else {
                                    bw.c(c.l.ak.O);
                                }
                            }
                        } else if (n2 < 5) {
                            j j9 = bw.b(q[n2]);
                            if (j9 != null) {
                                if (j9.A == 11 && D || n2 < 4 && c.k[c.l.z].e[n2] > 0) {
                                    if (j9.A == 11 && D && I != null) {
                                        I.a((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 0);
                                    } else {
                                        j9.a((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 0);
                                    }
                                }
                            } else {
                                bw.c(q[n2]);
                            }
                        } else if (n2 == 5) {
                            if (B != 5 || c2.bQ > 15L) {
                                l.a((bx)object2, c2.bD[n2][0], c2.bD[n2][1], 21, 1, 0);
                            }
                            if (B == 0) {
                                o.j.a((bx)object2, "Lv " + c.l.z, c2.bD[n2][0], c2.bD[n2][1] - 22, 2, false);
                            }
                        }
                    }
                    ((bx)object2).a(cg.ap, c2.bD[n2][0], c2.bD[n2][1], 3);
                    if (l != null) {
                        if (n2 < 4 && c.k[c.l.z].e[n2] > p[n2]) {
                            ((bx)object2).a(cg.aq, c2.bD[n2][0], c2.bD[n2][1], 3);
                        } else if (n2 == 5 && B == 5 && C == 4) {
                            ((bx)object2).a(cg.aq, c2.bD[n2][0], c2.bD[n2][1], 3);
                        }
                    }
                }
                ++n2;
            }
        } else if (this.bv == b) {
            this.e(bx2);
        } else if (this.bv == c) {
            this.b(bx2);
        }
        int n4 = 0;
        while (n4 < E.c()) {
            object2 = (dy)E.a(n4);
            ((dy)object2).a(bx2);
            ++n4;
        }
        if (bG || fm.aU > 0) {
            Object object3;
            int n5;
            int n6;
            int n7 = this.bF;
            n2 = this.bE;
            object2 = bx2;
            c c3 = this;
            if (c3.bv == g) {
                n6 = n7;
                n5 = n2;
                object3 = object2;
                object = c3;
                if (l != null) {
                    if (fm.aU > 0 && c.l.g != null) {
                        fm.a((bx)object3, n5 + fm.aU / 2, n6 - fm.aM / 4, fm.aU, c.l.g, c.l.N);
                    } else if (c.l.g != null) {
                        cg.a((bx)object3, n5, n6, ((c)object).bC, 150, c.l.g);
                    }
                }
                if (l == null && c3.bd || l != null && c3.be) {
                    c3.b((bx)object2, n2, n7 - 10);
                }
            } else if (c3.bv == e) {
                n6 = n7;
                n5 = n2;
                object3 = object2;
                object = c3;
                if (l != null) {
                    if (fm.aU > 0 && c.l.g != null) {
                        fm.a((bx)object3, n5 + fm.aU / 2, n6 - fm.aM / 4, fm.aU, c.l.g, c.l.N);
                    } else if (c.l.g != null) {
                        cg.a((bx)object3, n5, n6, ((c)object).bC, 150, c.l.g);
                    }
                }
            } else if (c3.bv == d || c3.bv == f) {
                object3 = object2;
                object = c3;
                if (l != null) {
                    ((fm)object).c((bx)object3, false);
                }
            } else if (c3.bv == 0) {
                c3.c((bx)object2, n2, n7);
            } else if (c3.bv == b) {
                if (!H) {
                    n6 = n7;
                    n5 = n2;
                    object3 = object2;
                    object = c3;
                    if (m != null && n != null) {
                        int n8 = fu.ac;
                        if (fm.aU > 0) {
                            o.f.a((bx)object3, df.fl, n5 + fm.aU / 2, n6 - fm.aM / 4, 2, false);
                            n6 += fm.aM - fu.ac + fu.ac / 4;
                            n5 += 4;
                        } else {
                            cg.a((bx)object3, n5, n6, ((c)object).bC, 100, df.fl);
                            n6 += fu.ab + 2;
                            n5 += 4;
                        }
                        fm.a(c.m.N).a((bx)object3, c.m.g, n5, n6, 0, false);
                        fm.a(c.n.N).a((bx)object3, c.n.g, n5, n6 += n8, 0, false);
                        o.j.a((bx)object3, df.fp, n5, n6 += n8, 0, false);
                        o.f.a((bx)object3, String.valueOf(c.m.z - 2) + " > " + c.m.z, n5, n6 += n8, 0, false);
                    }
                }
            } else if (c3.bv == c) {
                c3.a((bx)object2, n2, n7);
            }
        }
        if (!(fu.p.a || fu.s != null || fu.t != null || fm.aO != 1 && fm.aU <= 0 || this.bM == null)) {
            int n9 = 0;
            while (n9 < this.bM.c()) {
                object2 = (bt)this.bM.a(n9);
                ((bt)object2).a(bx2, ((bt)object2).h, ((bt)object2).i);
                ++n9;
            }
        }
    }

    private void b(bx bx2) {
        int n2 = 0;
        while (n2 < this.bD.length) {
            if (fu.C) {
                fm.c(bx2, this.bD[n2][0] - 10, this.bD[n2][1] - 10, 20, 20, 2);
            } else {
                bx2.a(fm.aP[2], 0, 0, 20, 20, 0, this.bD[n2][0], this.bD[n2][1], 3);
            }
            if (n2 == 6) {
                if (o != null) {
                    o.a(bx2, this.bD[6][0], this.bD[6][1], 21, 1, 0);
                    if (B == 0) {
                        o.j.a(bx2, "Lv " + c.o.z, this.bD[6][0], this.bD[6][1] - 22, 2, false);
                    }
                }
            } else if (s != null && n2 < s.length && B == 0) {
                j j2 = bw.b(c.s[n2].a);
                if (j2 != null) {
                    j2.a(bx2, this.bD[n2][0], this.bD[n2][1], 21, 0, 0);
                    if (r[n2] >= c.s[n2].b) {
                        o.j.a(bx2, "" + c.s[n2].b, this.bD[n2][0], this.bD[n2][1] + 11, 2, false);
                    } else {
                        o.m.a(bx2, "" + c.s[n2].b, this.bD[n2][0], this.bD[n2][1] + 11, 2, false);
                    }
                } else {
                    bw.c(c.s[n2].a);
                }
            }
            bx2.a(cg.ap, this.bD[n2][0], this.bD[n2][1], 3);
            ++n2;
        }
    }

    public static void a(j j2) {
        G.a(j2);
    }

    public static void a(bw bw2) {
        int n2 = 0;
        while (n2 < G.c()) {
            j j2 = (j)G.a(n2);
            if (j2 != null && j2.O == bw2.O) {
                G.d(j2);
            }
            ++n2;
        }
    }

    public static boolean b(bw bw2) {
        int n2 = 0;
        while (n2 < G.c()) {
            j j2 = (j)G.a(n2);
            if (j2 != null && j2.O == bw2.O) {
                return true;
            }
            ++n2;
        }
        return false;
    }

    private void a(bx bx2, int n2, int n3) {
        if (s == null) {
            return;
        }
        int n4 = fu.ac;
        if (fm.aU > 0) {
            fm.a(bx2, n2 + fm.aU / 2, n3 - fm.aM / 4, fm.aU, v, 5);
            n3 += fm.aM - fu.ac + fu.ac / 4;
            n2 += 4;
        } else {
            cg.a(bx2, n2, n3, this.bC, 150, v);
            n3 += fu.ab + 2;
            n2 += 4;
        }
        o.j.a(bx2, String.valueOf(df.bH) + x, n2, n3, 0, false);
        o.j.a(bx2, String.valueOf(df.fv) + cf.a(u), n2, n3 += n4, 0, false);
        n3 += n4;
        int n5 = 0;
        while (n5 < s.length) {
            j j2 = bw.b(c.s[n5].a);
            if (j2 != null) {
                o o2 = o.j;
                if (c.s[n5].b > r[n5]) {
                    o2 = o.m;
                }
                if (j2.g != null) {
                    o2.a(bx2, j2.g, n2 + 4, n3, 0, false);
                }
                o2.a(bx2, String.valueOf(c.s[n5].b) + "/" + r[n5], n2 + this.bC / 2 + 10, n3, 0, false);
                n3 += n4;
            } else {
                bw.c(c.s[n5].a);
            }
            ++n5;
        }
    }

    private void b(bx bx2, int n2, int n3) {
        int n4 = fu.ac - 2;
        if (fm.aU > 0) {
            n3 += fm.aM - fu.ac + fu.ac / 4;
            n2 += 4;
        } else {
            String string = df.bL;
            if (l != null && c.l.g != null) {
                string = c.l.g;
            }
            cg.a(bx2, n2, n3, this.bC, 150, string);
            n3 += fu.ab + 2;
            n2 += 4;
        }
        n3 += n4;
        int n5 = 0;
        if (!fu.B) {
            n5 = 20;
        }
        fu.a(bx2);
        if (fu.B) {
            this.bO.a(G.c() + 2, fu.ac + 2, n2, n3 - (fu.ac << 1), this.bC, n4 * (G.c() + 2) << 1, true, 1);
            this.bO.a(bx2, n2, n3, this.bC, n4 * (G.c() + 2) << 1);
        }
        o.f.a(bx2, df.ee, n2, n3 - n5, 0, false);
        n3 += n4;
        int n6 = 0;
        while (n6 < G.c()) {
            Object object = (j)G.a(n6);
            if (object != null) {
                j j2 = bw.b(((bw)object).O);
                if (j2 != null) {
                    object = o.o;
                    if (j2.g != null && !j2.g.equals("")) {
                        fm.b(j2.N).a(bx2, j2.g, n2 + 4, n3 - n5, 0, true);
                    }
                    if (i[n6] == 0) {
                        object = o.m;
                    }
                    o.j.a(bx2, String.valueOf(df.fa) + " ", n2 + 4, (n3 += n4) - n5, 0, true);
                    ((o)object).a(bx2, h[n6], n2 + 50, n3 - n5, 0, true);
                    n3 += n4;
                } else {
                    bw.c(((bw)object).O);
                }
            }
            ++n6;
        }
        fu.a(bx2);
    }

    private void c(bx bx2, int n2, int n3) {
        if (l == null) {
            return;
        }
        int n4 = fu.ac - 2;
        if (fm.aU > 0) {
            if (c.l.g != null) {
                fm.a(bx2, n2 + fm.aU / 2, n3 - fm.aM / 4, fm.aU, c.l.g, c.l.N);
            }
            if (c.l.z >= 15) {
                return;
            }
            n3 += fm.aM - fu.ac + fu.ac / 4;
            n2 += 4;
        } else {
            cg.a(bx2, n2, n3, ((c)((Object)bx3)).bC, 150, c.l.g);
            n3 += fu.ab + 2;
            n2 += 4;
        }
        if (((fm)((Object)bx3)).bb) {
            if (c.l.ak == null) {
                return;
            }
            String[] stringArray = null;
            int n5 = 0;
            o.b.a(c.l.I[0]);
            boolean bl2 = false;
            stringArray = o.b.a(c.l.I[0], fm.aU == 0 ? ((c)((Object)bx3)).bz - 1 << 5 : fm.aU);
            n5 = stringArray.length;
            int n6 = 0;
            while (n6 < n5) {
                o.b.a(bx2, stringArray[n6], n2, n3, 0, false);
                n3 += n4;
                ++n6;
            }
            o.f.a(bx2, df.ed, n2, n3, 0, false);
            o.j.a(bx2, c.l.I[1], n2 + 4, n3 += n4 - 2, 0, false);
            return;
        }
        if (c.l.z < 15) {
            o.b.a(bx2, "+" + c.l.z + " > +" + (c.l.z + 1), n2, n3, 0, false);
        }
        o.f.a(bx2, df.ee, n2, n3 += n4, 0, false);
        n3 += n4;
        int n7 = 0;
        while (n7 < c.k[c.l.z].e.length) {
            j j2;
            o o2 = o.j;
            if (c.k[c.l.z].e[n7] > p[n7]) {
                o2 = o.m;
            }
            if ((j2 = bw.b(q[n7])) != null) {
                c.j[n7] = j2.g;
            } else {
                bw.c(q[n7]);
            }
            if (j[n7] != null) {
                o2.a(bx2, j[n7], n2 + 4, n3, 0, false);
            }
            o2.a(bx2, String.valueOf(c.k[c.l.z].e[n7]) + "/" + p[n7], n2 + ((c)((Object)bx3)).bC / 2 + 10, n3, 0, false);
            n3 += n4;
            ++n7;
        }
        o.f.a(bx2, df.ef, n2, n3, 0, false);
        o.j.a(bx2, z, n2 + 4, n3 += n4, 0, false);
        o.f.a(bx2, df.ed, n2, n3 += n4, 0, false);
        int n8 = n2;
        n2 = n3 += n4 - 2;
        int n9 = n8;
        bx bx3 = bx2;
        if (c.k[c.l.z].c == 0) {
            o.j.a(bx3, String.valueOf(c.k[c.l.z].d) + " " + df.bQ, n9 + 4, n2, 0, false);
            return;
        }
        if (c.k[c.l.z].d == 0) {
            o.j.a(bx3, String.valueOf(c.k[c.l.z].c) + " " + df.bP, n9 + 4, n2, 0, false);
            return;
        }
        o.j.a(bx3, String.valueOf(c.k[c.l.z].c) + " " + df.bP + df.eg + c.k[c.l.z].d + " " + df.bQ, n9 + 4, n2, 0, false);
    }

    private void e(bx bx2) {
        int n2 = 0;
        while (n2 < this.bD.length) {
            if (fu.C) {
                fm.c(bx2, this.bD[n2][0] - 10, this.bD[n2][1] - 10, 20, 20, 2);
            } else {
                bx2.a(fm.aP[2], 0, 0, 20, 20, 0, this.bD[n2][0], this.bD[n2][1], 3);
            }
            if (m != null && n2 == 0) {
                m.a(bx2, this.bD[0][0], this.bD[0][1], 21, 1, 0);
                if (B == 0) {
                    o.j.a(bx2, "Lv " + c.m.z, this.bD[0][0], this.bD[0][1] - 22, 2, false);
                }
            }
            if (n != null && n2 == 1) {
                n.a(bx2, this.bD[1][0], this.bD[1][1], 21, 1, 0);
                if (B == 0) {
                    o.j.a(bx2, "Lv " + c.n.z, this.bD[1][0], this.bD[1][1] - 22, 2, false);
                }
            }
            bx2.a(cg.ap, this.bD[n2][0], this.bD[n2][1], 3);
            ++n2;
        }
    }

    public final void d() {
        if (B != 0) {
            return;
        }
        if (fu.am[4] || fu.am[6]) {
            fm.aO = 0;
            fu.m();
        }
        super.d();
    }

    public final void a() {
        int n2;
        Object object;
        if (((c)((Object)dy2)).bv == 0) {
            object = dy2;
            if (bN && B == 2) {
                B = C;
                ((c)object).bQ = 0L;
            }
            if (B == 1) {
                if (fm.aU == 0) {
                    bG = false;
                }
                fu.j();
                if (!fu.B) {
                    ((cg)object).Y = null;
                    ((cg)object).aa = null;
                } else {
                    ((c)object).bM.d();
                }
                if (l != null) {
                    E.d();
                    int n3 = 0;
                    while (n3 < c.k[c.l.z].e.length) {
                        if (c.k[c.l.z].e[n3] > 0) {
                            c.a(31, ((c)object).bD[n3][0], ((c)object).bD[n3][1], ((c)object).bD[5][0], ((c)object).bD[5][1], 1);
                        }
                        ++n3;
                    }
                    if (D) {
                        c.a(31, ((c)object).bD[4][0], ((c)object).bD[4][1], ((c)object).bD[5][0], ((c)object).bD[5][1], 1);
                    }
                }
                B = (byte)2;
                ((c)object).bQ = 0L;
            } else if (B == 2) {
                if (((c)object).bQ < 10L) {
                    ++((c)object).bQ;
                    if (((c)object).bQ == 10L) {
                        // empty if block
                    }
                } else {
                    if (fu.ak - ((c)object).bQ > 12000L) {
                        ((c)object).bQ = fu.ak;
                        c.a(29, ((c)object).bD[5][0], ((c)object).bD[5][1], 12100);
                    }
                    if (fu.ak - ((c)object).bQ > 3700L && (C == 3 || C == 4)) {
                        B = C;
                        ((c)object).bQ = 0L;
                    }
                }
            } else if (B == 3) {
                E.d();
                c.a(32, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11);
                c.a(33, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                c.a(34, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                B = (byte)5;
                ((c)object).bQ = 0L;
            } else if (B == 4) {
                E.d();
                c.a(11, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                c.a(69, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11, 300);
                c.a(69, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11, 300);
                B = (byte)5;
                ((c)object).bQ = 0L;
            } else if (B == 5) {
                ++((c)object).bQ;
                j j2 = (j)bw.a(c.l.u, (short)c.l.O);
                if (!((fm)object).bb) {
                    l = j2 != null ? j.a(j2.O, j2.i, j2.t, j2.z, j2.N, j2.M, j2.u, j2.j, j2.R, false, j2.v, j2.q, (short)j2.S, j2.x, j2.y, j2.p, (byte)0, (byte)0) : null;
                }
                z = A;
                if (E.c() == 0 || ((c)object).bQ >= 100L) {
                    if (!bN) {
                        fu.p.a(null, F, fr.f, (byte)2, false, 0);
                    } else if (C == 3) {
                        fu.c(df.g);
                    } else if (C == 4) {
                        fu.c(df.h);
                    }
                    ((c)object).bQ = 0L;
                    B = (byte)6;
                }
            } else if (B == 6) {
                block232: {
                    bN = false;
                    if (c.l.z == 15) {
                        l = null;
                    }
                    if (((fm)object).bb && l != null) {
                        l = null;
                    }
                    B = 0;
                    if (D) {
                        n2 = 0;
                        while (n2 < bw.V.c()) {
                            j j3 = (j)bw.V.a(n2);
                            if (j3.u == 7 && j3.A == 11 && I != null && c.I.O == j3.O) {
                                q.a().b((byte)0, (short)j3.O, (byte)j3.u);
                                break block232;
                            }
                            ++n2;
                        }
                        D = false;
                    }
                }
                if (!fu.B) {
                    ((cg)object).Y = ((c)object).bI;
                    ((cg)object).aa = ((c)object).bH;
                    fm.aO = 0;
                } else {
                    ((c)object).bM.d();
                    if (l != null) {
                        if (fm.aU > 0) {
                            ((c)object).bM.a(((c)object).bH);
                        } else {
                            ((c)object).bM.a(((c)object).bI);
                            ((c)object).bM.a(((c)object).bH);
                        }
                    }
                }
            }
            if (((fm)((Object)dy2)).bb) {
                ((c)((Object)dy2)).bH.a = df.ge;
                ((c)((Object)dy2)).bH.e = (byte)7;
            } else {
                ((c)((Object)dy2)).bH.a = df.eh;
                ((c)((Object)dy2)).bH.e = 0;
            }
        } else if (((c)((Object)dy2)).bv == b) {
            object = dy2;
            if (B == 1) {
                if (m == null || n == null) {
                    B = 0;
                } else {
                    if (fm.aU == 0) {
                        bG = false;
                    }
                    fu.j();
                    if (!fu.B) {
                        ((cg)object).Y = null;
                        ((cg)object).aa = null;
                    } else {
                        ((c)object).bM.d();
                    }
                    E.d();
                    c.a(37, ((c)object).bD[0][0], ((c)object).bD[0][1], ((c)object).bD[1][0], ((c)object).bD[1][1], (int)c.m.z);
                    ((c)object).bP = c.m.z * 120;
                    B = (byte)2;
                    ((c)object).bQ = 0L;
                }
            } else if (B == 2) {
                if (((c)object).bQ < 10L) {
                    ++((c)object).bQ;
                    if (((c)object).bQ == 10L) {
                        // empty if block
                    }
                } else {
                    if (((c)object).bQ == 10L) {
                        ((c)object).bQ = fu.ak;
                        c.a(29, ((c)object).bD[1][0], ((c)object).bD[1][1], 1200 + ((c)object).bP);
                    }
                    if (fu.ak - ((c)object).bQ > (long)(2000 + ((c)object).bP)) {
                        E.d();
                        B = (byte)3;
                        ((c)object).bQ = 0L;
                    }
                }
            } else if (B == 3) {
                j j4;
                fu.p.a(null, F, fr.f, (byte)2, false, 0);
                if (m != null) {
                    j4 = (j)bw.a(c.m.u, (short)c.m.O);
                    m = j4 != null ? j.a(j4.O, j4.i, j4.t, j4.z, j4.N, j4.M, j4.u, j4.j, j4.R, false, j4.v, j4.q, (short)j4.S, j4.x, j4.y, j4.p, (byte)0, (byte)0) : null;
                }
                if (n != null) {
                    j4 = (j)bw.a(c.n.u, (short)c.n.O);
                    n = j4 != null ? j.a(j4.O, j4.i, j4.t, j4.z, j4.N, j4.M, j4.u, j4.j, j4.R, false, j4.v, j4.q, (short)j4.S, j4.x, j4.y, j4.p, (byte)0, (byte)0) : null;
                }
                B = 0;
                H = true;
                ((c)object).bM.d();
                bG = false;
                ((cg)object).aa = null;
                ((cg)object).Y = null;
            }
        } else if (((c)((Object)dy2)).bv == c) {
            object = dy2;
            if (B == 1) {
                if (fm.aU == 0) {
                    bG = false;
                }
                fu.j();
                if (!fu.B) {
                    ((cg)object).Y = null;
                    ((cg)object).aa = null;
                } else {
                    ((c)object).bM.d();
                }
                if (s != null) {
                    E.d();
                    int n4 = 0;
                    while (n4 < s.length) {
                        c.a(31, ((c)object).bD[n4][0], ((c)object).bD[n4][1], ((c)object).bD[6][0], ((c)object).bD[6][1], 1);
                        ++n4;
                    }
                }
                B = (byte)2;
                ((c)object).bQ = 0L;
            } else if (B == 2) {
                if (((c)object).bQ < 10L) {
                    ++((c)object).bQ;
                    if (((c)object).bQ == 10L) {
                        // empty if block
                    }
                } else {
                    if (fu.ak - ((c)object).bQ > 12000L) {
                        ((c)object).bQ = fu.ak;
                        c.a(29, ((c)object).bD[6][0], ((c)object).bD[6][1], 12100);
                    }
                    if (fu.ak - ((c)object).bQ > 3700L) {
                        B = (byte)3;
                        ((c)object).bQ = 0L;
                    }
                }
            } else if (B == 3) {
                E.d();
                if (o != null) {
                    c.a(32, ((c)object).bD[6][0], ((c)object).bD[6][1] - 11);
                }
                c.a(33, ((c)object).bD[6][0], ((c)object).bD[6][1]);
                c.a(34, ((c)object).bD[6][0], ((c)object).bD[6][1]);
                B = (byte)5;
                ((c)object).bQ = 0L;
            } else if (B == 5) {
                ++((c)object).bQ;
                j j5 = (j)bw.a(3, y);
                o = j5 != null ? j.a(j5.O, j5.i, j5.t, j5.z, j5.N, j5.M, j5.u, j5.j, j5.R, false, j5.v, j5.q, (short)j5.S, j5.x, j5.y, j5.p, (byte)0, (byte)0) : null;
                if (E.c() == 0 || ((c)object).bQ >= 100L) {
                    fu.p.a(null, F, fr.f, (byte)2, false, 0);
                    ((c)object).bQ = 0L;
                    B = (byte)6;
                }
            } else if (B == 6) {
                s = null;
                H = true;
                B = 0;
                if (!fu.B) {
                    ((cg)object).Y = null;
                    ((cg)object).aa = null;
                    fm.aO = 0;
                } else {
                    ((c)object).bM.d();
                }
            }
        } else if (((c)((Object)dy2)).bv == d) {
            object = dy2;
            if (l != null && J > 0) {
                ((c)object).f();
            }
            if (J > 0) {
                J = (byte)(J - 1);
            }
            if (B == 1) {
                if (fm.aU == 0) {
                    bG = false;
                }
                fu.j();
                if (!fu.B) {
                    ((cg)object).Y = null;
                    ((cg)object).aa = null;
                } else {
                    ((c)object).bM.d();
                }
                if (l != null) {
                    E.d();
                    int n5 = c.l.z;
                    if (n5 > 14) {
                        n5 = 14;
                    }
                    n2 = 0;
                    while (n2 < c.k[n5].e.length) {
                        if (c.k[n5].e[n2] > 0) {
                            c.a(31, ((c)object).bD[n2][0], ((c)object).bD[n2][1], ((c)object).bD[5][0], ((c)object).bD[5][1], 1);
                        }
                        ++n2;
                    }
                    if (D) {
                        c.a(31, ((c)object).bD[4][0], ((c)object).bD[4][1], ((c)object).bD[5][0], ((c)object).bD[5][1], 1);
                    }
                }
                B = (byte)2;
                ((c)object).bQ = 0L;
            } else if (B == 2) {
                if (((c)object).bQ < 10L) {
                    ++((c)object).bQ;
                    if (((c)object).bQ == 10L) {
                        // empty if block
                    }
                } else {
                    if (fu.ak - ((c)object).bQ > 12000L) {
                        ((c)object).bQ = fu.ak;
                        c.a(29, ((c)object).bD[5][0], ((c)object).bD[5][1], 12100);
                    }
                    if (fu.ak - ((c)object).bQ > 3700L && (C == 3 || C == 4)) {
                        B = C;
                        ((c)object).bQ = 0L;
                    }
                }
            } else if (B == 3) {
                E.d();
                c.a(32, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11);
                c.a(33, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                c.a(34, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                B = (byte)5;
                ((c)object).bQ = 0L;
            } else if (B == 4) {
                E.d();
                c.a(11, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                c.a(69, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11, 300);
                c.a(69, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11, 300);
                B = (byte)5;
                ((c)object).bQ = 0L;
            } else if (B == 5) {
                ++((c)object).bQ;
                j j6 = (j)bw.a(c.l.u, (short)c.l.O);
                if (!((fm)object).bb) {
                    l = j6 != null ? j.a(j6.O, j6.i, j6.t, j6.z, j6.N, j6.M, j6.u, j6.j, j6.R, false, j6.v, j6.q, (short)j6.S, j6.x, j6.y, j6.p, (byte)0, (byte)0) : null;
                }
                z = A;
                if (E.c() == 0 || ((c)object).bQ >= 100L) {
                    fu.p.a(null, F, fr.f, (byte)2, false, 0);
                    ((c)object).bQ = 0L;
                    B = (byte)6;
                }
                J = 1;
            } else if (B == 6) {
                if (c.l.z == 15) {
                    l = null;
                }
                if (((fm)object).bb && l != null) {
                    l = null;
                }
                B = 0;
                if (!fu.B) {
                    ((cg)object).Y = ((c)object).bI;
                    ((cg)object).aa = ((c)object).bH;
                    fm.aO = 0;
                } else {
                    ((c)object).bM.d();
                    if (l != null) {
                        if (fm.aU > 0) {
                            ((c)object).bM.a(((c)object).bH);
                        } else {
                            ((c)object).bM.a(((c)object).bI);
                            ((c)object).bM.a(((c)object).bH);
                        }
                    }
                }
            }
            ((c)((Object)dy2)).bH.a = df.R;
            ((c)((Object)dy2)).bH.e = 0;
        } else if (((c)((Object)dy2)).bv == e) {
            object = dy2;
            if (B == 1) {
                if (fm.aU == 0) {
                    bG = false;
                }
                fu.j();
                if (!fu.B) {
                    ((cg)object).Y = null;
                    ((cg)object).aa = null;
                } else {
                    ((c)object).bM.d();
                }
                if (l != null) {
                    E.d();
                    int n6 = 0;
                    while (n6 < c.k[c.l.z].e.length) {
                        if (c.k[c.l.z].e[n6] > 0) {
                            c.a(31, ((c)object).bD[n6][0], ((c)object).bD[n6][1], ((c)object).bD[5][0], ((c)object).bD[5][1], 1);
                        }
                        ++n6;
                    }
                    if (D) {
                        c.a(31, ((c)object).bD[4][0], ((c)object).bD[4][1], ((c)object).bD[5][0], ((c)object).bD[5][1], 1);
                    }
                }
                B = (byte)2;
                ((c)object).bQ = 0L;
            } else if (B == 2) {
                if (((c)object).bQ < 10L) {
                    ++((c)object).bQ;
                    if (((c)object).bQ == 10L) {
                        // empty if block
                    }
                } else {
                    if (fu.ak - ((c)object).bQ > 12000L) {
                        ((c)object).bQ = fu.ak;
                        c.a(29, ((c)object).bD[5][0], ((c)object).bD[5][1], 12100);
                    }
                    if (fu.ak - ((c)object).bQ > 3700L && (C == 3 || C == 4)) {
                        B = C;
                        ((c)object).bQ = 0L;
                    }
                }
            } else if (B == 3) {
                E.d();
                c.a(32, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11);
                c.a(33, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                c.a(34, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                B = (byte)5;
                ((c)object).bQ = 0L;
            } else if (B == 5) {
                ++((c)object).bQ;
                if (E.c() == 0 || ((c)object).bQ >= 100L) {
                    fu.p.a(null, F, fr.f, (byte)2, false, 0);
                    ((c)object).bQ = 0L;
                    B = (byte)6;
                }
            } else if (B == 6) {
                if (c.l.z == 15) {
                    l = null;
                }
                if (((fm)object).bb && l != null) {
                    l = null;
                }
                B = 0;
                if (!fu.B) {
                    ((cg)object).Y = ((c)object).bI;
                    ((cg)object).aa = ((c)object).bH;
                    fm.aO = 0;
                } else {
                    ((c)object).bM.d();
                    if (l != null) {
                        if (fm.aU > 0) {
                            ((c)object).bM.a(((c)object).bH);
                        } else {
                            ((c)object).bM.a(((c)object).bI);
                            ((c)object).bM.a(((c)object).bH);
                        }
                    }
                }
            }
            ((c)((Object)dy2)).bH.a = df.M;
            ((c)((Object)dy2)).bH.e = 0;
        } else if (((c)((Object)dy2)).bv == f) {
            object = dy2;
            if (l != null && J > 0) {
                ((c)object).f();
            }
            if (J > 0) {
                J = (byte)(J - 1);
            }
            if (B == 1) {
                if (fm.aU == 0) {
                    bG = false;
                }
                fu.j();
                if (!fu.B) {
                    ((cg)object).Y = null;
                    ((cg)object).aa = null;
                } else {
                    ((c)object).bM.d();
                }
                if (l != null) {
                    E.d();
                    int n7 = c.l.z;
                    if (n7 > 14) {
                        n7 = 14;
                    }
                    n2 = 0;
                    while (n2 < c.k[n7].e.length) {
                        if (c.k[n7].e[n2] > 0) {
                            c.a(31, ((c)object).bD[n2][0], ((c)object).bD[n2][1], ((c)object).bD[5][0], ((c)object).bD[5][1], 1);
                        }
                        ++n2;
                    }
                    if (D) {
                        c.a(31, ((c)object).bD[4][0], ((c)object).bD[4][1], ((c)object).bD[5][0], ((c)object).bD[5][1], 1);
                    }
                }
                B = (byte)2;
                ((c)object).bQ = 0L;
            } else if (B == 2) {
                if (((c)object).bQ < 10L) {
                    ++((c)object).bQ;
                    if (((c)object).bQ == 10L) {
                        // empty if block
                    }
                } else {
                    if (fu.ak - ((c)object).bQ > 12000L) {
                        ((c)object).bQ = fu.ak;
                        c.a(29, ((c)object).bD[5][0], ((c)object).bD[5][1], 12100);
                    }
                    if (fu.ak - ((c)object).bQ > 3700L && (C == 3 || C == 4)) {
                        B = C;
                        ((c)object).bQ = 0L;
                    }
                }
            } else if (B == 3) {
                E.d();
                c.a(32, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11);
                c.a(33, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                c.a(34, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                B = (byte)5;
                ((c)object).bQ = 0L;
            } else if (B == 4) {
                E.d();
                c.a(11, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                c.a(69, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11, 300);
                c.a(69, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11, 300);
                B = (byte)5;
                ((c)object).bQ = 0L;
            } else if (B == 5) {
                ++((c)object).bQ;
                j j7 = (j)bw.a(c.l.u, (short)c.l.O);
                if (!((fm)object).bb) {
                    l = j7 != null ? j.a(j7.O, j7.i, j7.t, j7.z, j7.N, j7.M, j7.u, j7.j, j7.R, false, j7.v, j7.q, (short)j7.S, j7.x, j7.y, j7.p, (byte)0, (byte)0) : null;
                }
                z = A;
                if (E.c() == 0 || ((c)object).bQ >= 100L) {
                    fu.p.a(null, F, fr.f, (byte)2, false, 0);
                    ((c)object).bQ = 0L;
                    B = (byte)6;
                }
                J = 1;
            } else if (B == 6) {
                if (c.l.z == 15) {
                    l = null;
                }
                if (((fm)object).bb && l != null) {
                    l = null;
                }
                B = 0;
                if (!fu.B) {
                    ((cg)object).Y = ((c)object).bI;
                    ((cg)object).aa = ((c)object).bH;
                    fm.aO = 0;
                } else {
                    ((c)object).bM.d();
                    if (l != null) {
                        if (fm.aU > 0) {
                            ((c)object).bM.a(((c)object).bH);
                        } else {
                            ((c)object).bM.a(((c)object).bI);
                            ((c)object).bM.a(((c)object).bH);
                        }
                    }
                }
            }
            ((c)((Object)dy2)).bH.a = df.J;
            ((c)((Object)dy2)).bH.e = 0;
        } else if (((c)((Object)dy2)).bv == g) {
            object = dy2;
            if (l != null && J > 0) {
                ((c)object).f();
            }
            if (J > 0) {
                J = (byte)(J - 1);
            }
            if (B == 1) {
                if (fm.aU == 0) {
                    bG = false;
                }
                fu.j();
                if (!fu.B) {
                    ((cg)object).Y = null;
                    ((cg)object).aa = null;
                } else {
                    ((c)object).bM.d();
                }
                if (l != null) {
                    E.d();
                    int n8 = c.l.z;
                    if (n8 > 14) {
                        n8 = 14;
                    }
                    n2 = 0;
                    while (n2 < c.k[n8].e.length) {
                        if (c.k[n8].e[n2] > 0) {
                            c.a(31, ((c)object).bD[n2][0], ((c)object).bD[n2][1], ((c)object).bD[5][0], ((c)object).bD[5][1], 1);
                        }
                        ++n2;
                    }
                    if (D) {
                        c.a(31, ((c)object).bD[4][0], ((c)object).bD[4][1], ((c)object).bD[5][0], ((c)object).bD[5][1], 1);
                    }
                }
                B = (byte)2;
                ((c)object).bQ = 0L;
            } else if (B == 2) {
                if (((c)object).bQ < 10L) {
                    ++((c)object).bQ;
                    if (((c)object).bQ == 10L) {
                        // empty if block
                    }
                } else {
                    if (fu.ak - ((c)object).bQ > 12000L) {
                        ((c)object).bQ = fu.ak;
                        c.a(29, ((c)object).bD[5][0], ((c)object).bD[5][1], 12100);
                    }
                    if (fu.ak - ((c)object).bQ > 3700L && (C == 3 || C == 4)) {
                        B = C;
                        ((c)object).bQ = 0L;
                    }
                }
            } else if (B == 3) {
                E.d();
                c.a(32, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11);
                c.a(33, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                c.a(34, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                B = (byte)5;
                ((c)object).bQ = 0L;
            } else if (B == 4) {
                E.d();
                c.a(11, ((c)object).bD[5][0], ((c)object).bD[5][1]);
                c.a(69, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11, 300);
                c.a(69, ((c)object).bD[5][0], ((c)object).bD[5][1] - 11, 300);
                B = (byte)5;
                ((c)object).bQ = 0L;
            } else if (B == 5) {
                ++((c)object).bQ;
                if (E.c() == 0 || ((c)object).bQ >= 100L) {
                    fu.p.a(null, F, fr.f, (byte)2, false, 0);
                    ((c)object).bQ = 0L;
                    B = (byte)6;
                }
            } else if (B == 6) {
                if (c.l.z == 15) {
                    l = null;
                }
                if (((fm)object).bb && l != null) {
                    l = null;
                }
                B = 0;
                if (!fu.B) {
                    ((cg)object).Y = ((c)object).bI;
                    ((cg)object).aa = ((c)object).bH;
                    fm.aO = 0;
                } else {
                    ((c)object).bM.d();
                    if (l != null) {
                        if (fm.aU > 0) {
                            ((c)object).bM.a(((c)object).bH);
                        } else {
                            ((c)object).bM.a(((c)object).bI);
                            ((c)object).bM.a(((c)object).bH);
                        }
                    }
                }
            }
            object = ((c)((Object)dy2)).bO.a();
            if (!((cq)object).a) {
                object.getClass();
            }
            ((c)((Object)dy2)).bO.b();
            ((c)((Object)dy2)).bH.a = df.t;
            ((c)((Object)dy2)).bH.e = 0;
        }
        int n9 = 0;
        while (n9 < E.c()) {
            dy dy2 = (dy)E.a(n9);
            dy2.a();
            if (dy2.y) {
                E.d(dy2);
            }
            ++n9;
        }
    }

    public final void e() {
        if (B != 0) {
            return;
        }
        if (!(this.bM == null || fu.p.a || fu.s != null || fu.t != null || fm.aO != 1 && fm.aU <= 0)) {
            int n2 = 0;
            while (n2 < this.bM.c()) {
                bt bt2 = (bt)this.bM.a(n2);
                bt2.b();
                ++n2;
            }
        }
        super.e();
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, int n7) {
        cx cx2 = new cx(n2, n3, n4, n5, n6, n7);
        E.a(cx2);
    }

    public static void a(int n2, int n3, int n4) {
        cx cx2 = new cx(n2, n3, n4);
        E.a(cx2);
    }

    private static void a(int n2, int n3, int n4, int n5) {
        i i2 = new i(n2, n3, n4, n5, 0, 0);
        E.a(i2);
    }
}

