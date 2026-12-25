/*
 * Decompiled with CFR 0.152.
 */
import MOD.IMAMBUNGUR.menu;
import MOD.IMAMBUNGUR.revive;

public final class cn
extends p {
    public static byte L;
    public static boolean M;
    public static boolean N;
    public static int O;
    public static int P;
    public static int Q;
    public static int R;
    public static int S;
    public static String T;
    public static long U;
    public static long V;
    public static et W;
    public static boolean X;
    public static int a;
    public static et aM;
    public static boolean aN;
    public static boolean aO;
    public static boolean aP;
    public static boolean aQ;
    public static String[] aR;
    public static cy aZ;
    public static short[] b;
    public static et ba;
    private static et bb;
    private static et bc;
    private static long bl;
    private static int bm;
    private static et bn;
    private static z bs;
    private static z bt;
    private static int bu;
    private static int bv;
    private static short[][] bx;
    public static bq g;
    public static s h;
    public static fa i;
    public static et j;
    public static et k;
    public static et l;
    public static et m;
    public static el n;
    public static el o;
    public static et p;
    public static fc q;
    public static cf r;
    public bt A;
    public bt B;
    public bt C;
    public bt D;
    public bt E;
    public bt F;
    public bt G;
    public bt H;
    public bt I;
    public bt J;
    public bt K;
    public int aS;
    public int aT;
    public int aU;
    public int aV;
    public int aW;
    public boolean aX = false;
    public aq aY;
    private bt bd;
    private bt be;
    private bt bf;
    private bt bg;
    private bt bh;
    private bt bi;
    private bt bj;
    private bt bk;
    private int bo;
    private int bp;
    private fa bq;
    private fa br = new fa();
    private et bw = new et("GameScr menungua");
    private int by;
    private int bz;
    public bt s;
    public bt t;
    public bt u = new bt(df.aX, 0);
    public bt v = new bt(df.bL, 1);
    public bt w = new bt(df.bM, 2);
    public bt x = new bt(df.bN, 3);
    public bt y;
    public bt z;

    static {
        a = -32059;
        g = new bq(0, 0, "unname", 0, 0);
        h = null;
        i = null;
        bb = new et("GameScr VecNum");
        j = new et("GameScr Vecplayers");
        k = new et("GameScr VecInfoServer");
        l = new et("GameScr menu");
        bc = new et("GameScr vecEffInMap");
        m = new et("GameScr vecStep");
        n = new el();
        o = new el();
        p = new et("GameScr vecWeather");
        q = new fc();
        r = new cf();
        L = 0;
        M = false;
        N = false;
        bm = 0;
        T = "";
        U = 0L;
        V = -1L;
        W = new et("Hight EffectAuto");
        X = false;
        bn = new et();
        aM = new et("Time");
        aN = false;
        aO = false;
        aP = false;
        aQ = false;
        ba = new et();
        bt = new z();
        bu = 0;
        bv = 0;
        short[] sArray = new short[3];
        sArray[0] = -72;
        sArray[2] = 120;
        bx = new short[][]{sArray, {144, 192, 120}};
    }

    public cn() {
        this.be = new bt(df.ce, 5);
        this.z = new bt(df.aZ, 7);
        new bt("mua", 25, this);
        this.bf = new bt(df.cX, 14);
        this.G = new bt(df.eC, 15);
        this.t = new bt(df.aj, 0, this);
        this.s = new bt(df.Y, 1, this);
        this.bd = new bt(df.cF, 4, this);
        this.y = new bt(df.aT, 6, this);
        this.C = new bt(df.cu, 8, this);
        this.D = new bt(df.cv, 10, this);
        this.A = new bt(df.cC, 12, this);
        this.B = new bt(df.be, 15, this);
        this.bg = new bt(df.cK, 16, this);
        this.E = new bt(df.di, 17, this);
        this.bh = new bt(df.dj, 18, this);
        this.bi = new bt(df.cI, 19, this);
        this.F = new bt(df.et, 20, this);
        this.bj = new bt(df.ew, 21, this);
        this.bk = new bt(df.bL, 22, this);
        this.I = new bt(df.bL, 27, this);
        this.H = new bt(df.av, 28, this);
        this.J = new bt(df.E, 30, this);
        this.K = new bt(df.bL, 31, this);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static fa a(short s2) {
        int n2 = 0;
        while (n2 < j.c()) {
            fa fa2 = (fa)j.a(n2);
            if (fa2 != null && fa2.cu == 0) {
                fa fa3 = fa2;
                if (fa2.ct == s2) return fa3;
            }
            ++n2;
        }
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static fa a(short s2, byte by2) {
        int n2 = 0;
        while (n2 < j.c()) {
            fa fa2 = (fa)j.a(n2);
            if (fa2 != null && fa2.cu == by2) {
                fa fa3 = fa2;
                if (fa2.ct == s2) return fa3;
            }
            ++n2;
        }
        return null;
    }

    public static z a(String string, String string2) {
        return new dr(string2);
    }

    public static void a(byte by2, boolean bl2, int n2, int n3) {
        ca ca2 = new ca(by2, bl2, n2, n3);
        p.a(ca2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void a(int n2, byte by2) {
        fa fa2 = fa.a(n2, (byte)1);
        if (fa2.aY <= 216) {
            for (n2 = 0; n2 < 3; ++n2) {
                br.a(new i(fa2.aY, fa2.aZ + 12, fa2.aY + bx[0][n2], fa2.aZ + bx[1][n2], 0));
            }
            return;
        }
        if (fa2.aY < 384) return;
        for (n2 = 0; n2 < 3; ++n2) {
            br.a(new i(fa2.aY, fa2.aZ + 12, fa2.aY + bx[0][n2], fa2.aZ + bx[1][n2], 1));
        }
    }

    public static void a(int n2, int n3, byte by2, int n4, byte by3, int n5, int n6) {
        et et2 = new et("GameScr vec3");
        bf bf2 = new bf((short)n4, by3);
        bf2.a(n5, n6);
        et2.a(bf2);
        cn.a(new i(n2, new bf((short)n3, by2), et2, 0));
    }

    public static void a(int n2, int n3, byte by2, int n4, byte by3, int n5, int n6, byte by4) {
        et et2 = new et("GameScr vec");
        bf bf2 = new bf((short)n4, by3);
        bf2.a(0, n6);
        et2.a(bf2);
        cn.a(new i(68, new bf((short)n3, 0), et2, by4));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(int n2, int n3, byte by2, et et2) {
        bf bf2 = new bf((short)n3, by2);
        if (dx.h && cf.d(fu.q.d)) {
            if (n3 != cn.g.ct && i.b <= 3) {
                i.b = (byte)(i.b + 1);
            }
            cn.a(n2, bf2, et2);
            return;
        }
        cn.a(n2, bf2, et2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void a(int n2, int n3, byte by2, et et2, byte by3) {
        bf bf2 = new bf((short)n3, 1);
        if (!i.a(n2)) {
            cn.a(new i(n2, bf2, et2, by3));
            return;
        } else {
            for (n3 = 0; n3 < et2.c(); ++n3) {
                et et3 = new et("GameScr vector");
                et3.a((bf)et2.a(n3));
                cn.a(new i(n2, bf2, et3, by3));
            }
        }
    }

    public static void a(int n2, int n3, byte by2, et object, byte by3, int n4) {
        object = new i(n2, new bf((short)n3, by2), (et)object, by3);
        ((dy)object).e = n4;
        cn.a((dy)object);
    }

    public static void a(int n2, int n3, byte by2, et object, int n4, int n5) {
        object = new i(n2, new bf((short)n3, by2), (et)object, n5);
        ((dy)object).e = n4;
        cn.a((dy)object);
    }

    public static void a(int n2, int n3, int n4) {
        cn.a(new cx(n2, n3, n4));
    }

    public static void a(int n2, int n3, int n4, int n5) {
        cn.a(new cx(57, n3, n4, n5));
    }

    public static void a(int n2, int n3, int n4, int n5, byte by2) {
        cn.a(new cx(n2, n3, n4, n5, -1));
    }

    public static void a(int n2, int n3, int n4, int n5, short s2, byte by2) {
        cn.a(new i(n2, n3, n4, n5, s2, by2));
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(int n2, int n3, int n4, int n5, short s2, byte by2, short s3, boolean bl2) {
        int n6 = 0;
        while (true) {
            dy dy2;
            if (n6 >= br.b.c()) {
                dy2 = new i(n2, n3, n4, n5, s2, by2);
                ((i)dy2).a(s3, (byte)1);
                br.a(dy2);
                return;
            }
            dy2 = (dy)br.b.a(n6);
            if (dy2 != null && !dy2.x && dy2.d == n2 && dy2.s != null && dy2.s.ct == s2) {
                dy2.a((short)n5);
                dy2.s.bb = 0;
                dy2.s.bc = 0;
                dy2.s.bf = n3;
                dy2.s.bg = n4;
                if (n2 == 101) {
                    dy2.s.dK = true;
                    return;
                }
                if (n2 == 102) {
                    dy2.s.dJ = true;
                    return;
                }
                if (n2 == 107) {
                    dy2.s.dL = true;
                    return;
                }
                if (n2 == 103) {
                    dy2.s.dM = true;
                    return;
                }
                dy2.s.bH = true;
                return;
            }
            ++n6;
        }
    }

    public static void a(int n2, int n3, int n4, long l2) {
        cn.a(new cx(47, n3, n4, l2));
    }

    /*
     * Enabled aggressive block sorting
     */
    private static void a(int n2, bf object, et et2) {
        if (n2 == 119) {
            cn.a(new i(114, (bf)object, et2, 0));
            cn.a(new i(115, (bf)object, et2, 0));
            return;
        }
        if (n2 == 118) {
            cn.a(new i(65, (bf)object, et2, 0));
            et et3 = new et();
            n2 = 0;
            while (n2 < et2.c()) {
                bf bf2 = (bf)et2.a(n2);
                if (bf2 != null) {
                    et3.a(bf2);
                    cn.a(new i(62, (bf)object, et3, 0));
                    et3.d();
                }
                ++n2;
            }
            return;
        }
        if (n2 == 117) {
            cn.a(new i(-1, (bf)object, et2, 0));
            cn.a(new i(91, (bf)object, et2, 0));
            return;
        }
        if (n2 == 116) {
            cn.a(new i(53, (bf)object, et2, 0));
            cn.a(new i(77, (bf)object, et2, 0));
            return;
        }
        if (n2 == 123) {
            cn.a(new i(60, (bf)object, et2, 0));
            et et4 = new et();
            n2 = 0;
            while (n2 < et2.c()) {
                bf bf3 = (bf)et2.a(n2);
                if (bf3 != null) {
                    et4.a(bf3);
                    cn.a(new i(49, (bf)object, et4, 0));
                    et4.d();
                }
                ++n2;
            }
            return;
        }
        if (n2 != 122) {
            if (n2 == 121) {
                cn.a(new i(34, (bf)object, et2, 0));
                et et5 = new et();
                n2 = 0;
                while (n2 < et2.c()) {
                    bf bf4 = (bf)et2.a(n2);
                    if (bf4 != null) {
                        et5.a(bf4);
                        cn.a(new i(55, (bf)object, et5, 0));
                        et5.d();
                    }
                    ++n2;
                }
                return;
            }
            if (n2 != 120) {
                if (!cf.k() && !cf.d(fu.q.d)) {
                    cn.a(new i(n2, (bf)object, et2, 0));
                    return;
                }
                if (((bf)object).a == cn.g.ct) {
                    cn.a(new i(n2, (bf)object, et2, 0));
                    return;
                }
                object = new i(n2, (bf)object, et2, 0);
                if (((dy)object).r == -1) {
                    if (br.b.c() > -1) return;
                    cn.a((dy)object);
                    return;
                }
                if (br.a.c() > -1) return;
                cn.a((dy)object);
                return;
            }
        } else {
            et et6 = new et();
            n2 = 0;
            while (true) {
                if (n2 >= et2.c()) {
                    cn.a(new i(66, (bf)object, et2, 0));
                    return;
                }
                bf bf5 = (bf)et2.a(n2);
                if (bf5 != null) {
                    et6.a(bf5);
                    cn.a(new i(51, (bf)object, et6, 0));
                    et6.d();
                }
                ++n2;
            }
        }
        et et7 = new et();
        n2 = 0;
        while (true) {
            if (n2 >= et2.c()) {
                cn.a(new i(11, (bf)object, et2, 0));
                return;
            }
            bf bf6 = (bf)et2.a(n2);
            if (bf6 != null) {
                et7.a(bf6);
                cn.a(new i(54, (bf)object, et7, 0));
                et7.d();
            }
            ++n2;
        }
    }

    public static void a(int n2, fa fa2, fa fa3, int n3, int n4, int n5, short s2, int n6, int n7) {
        dd dd2 = new dd();
        dd2.a(15, n3, n4, n5, s2, fa2, fa3);
        dd2.b = n6;
        dd2.c = n7;
        bn.a(dd2);
    }

    private static void a(dy dy2) {
        br.a(dy2);
    }

    public static void a(fa fa2) {
        j.a(fa2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(String object, int n2, int n3, int n4) {
        object = new bn((String)object, n2, n3, n4);
        n2 = cn.b(bb);
        if (n2 == bb.c()) {
            bb.a(object);
            return;
        }
        bb.a(object, n2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(String object, int n2, int n3, int n4, int n5) {
        if (cf.k() && n5 != cn.g.ct) {
            return;
        }
        object = new bn((String)object, n2, n3, n4);
        n2 = cn.b(bb);
        if (n2 == bb.c()) {
            bb.a(object);
            return;
        }
        bb.a(object, n2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void a(String object, int n2, int n3, int n4, int n5, int n6) {
        if (cf.k() && n6 != cn.g.ct) {
            return;
        }
        object = new bn((String)object, n2, n3, 8, n5);
        n2 = cn.b(bb);
        if (n2 == bb.c()) {
            bb.a(object);
            return;
        }
        bb.a(object, n2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static int b(et et2) {
        int n2 = et2.c();
        int n3 = 0;
        while (n3 < et2.c()) {
            dy dy2 = (dy)et2.a(n3);
            if (dy2.y) {
                int n4 = n3;
                if (!dy2.x) return n4;
            }
            ++n3;
        }
        return n2;
    }

    public static cn b() {
        if (fu.c == null) {
            fu.c = new cn();
        }
        return fu.c;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static fa b(fa fa2) {
        int n2 = 0;
        while (n2 < j.c()) {
            fa fa3 = (fa)j.a(n2);
            if (fa3 != null) {
                fa fa4 = fa3;
                if (fa3.a(fa2)) return fa4;
            }
            ++n2;
        }
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static fa b(short s2) {
        int n2 = 0;
        while (n2 < j.c()) {
            fa fa2 = (fa)j.a(n2);
            if (fa2 != null && fa2.cu == 1) {
                fa fa3 = fa2;
                if (fa2.ct == s2) return fa3;
            }
            ++n2;
        }
        return null;
    }

    public static void b(int n2) {
        if (bm <= 3) {
            ++bm;
        }
    }

    public static void b(int n2, int n3, byte by2, int n4, byte by3, int n5, int n6, byte by4) {
        et et2 = new et("GameScr vec2");
        bf bf2 = new bf((short)n4, by3);
        bf2.a(n5, n6);
        et2.a(bf2);
        cn.a(new i(n2, new bf((short)n3, by2), et2, by4));
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void b(int n2, int n3, int n4, int n5) {
        if (fu.C) {
            return;
        }
        if (cs.k != 3) {
            if (cs.k != 8) return;
        }
        eo eo2 = new eo();
        eo2.a = n2;
        eo2.b = n3;
        eo2.g = n4;
        eo2.o = 40;
        if (eo2.g == 0) {
            eo2.o = ak.c(28, 43);
            eo2.q = 1;
            eo2.v = true;
            eo2.r = ak.c(eo2.o / 2 - 5, eo2.o / 2 + 6);
        } else if (eo2.g == 1) {
            return;
        }
        if (n5 == 1) {
            eo2.m = 0;
        } else if (n5 == 0) {
            eo2.m = 3;
        } else if (n5 == 2) {
            eo2.m = 6;
        } else if (n5 == 3) {
            eo2.m = 5;
        }
        if (eo2.g == 0) {
            m.a(eo2);
            return;
        }
        bc.a(eo2);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static fa c(short s2) {
        int n2 = 0;
        while (n2 < j.c()) {
            fa fa2 = (fa)j.a(n2);
            if (fa2 != null) {
                fa fa3 = fa2;
                if (fa2.ct == s2) return fa3;
            }
            ++n2;
        }
        return null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean d(int n2, int n3) {
        if (fu.q.a(n2, n3) != 2) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean e(int n2, int n3) {
        if (n2 < p.d.a) return false;
        if (n2 > p.d.a + fu.X) return false;
        if (n3 < p.d.b) return false;
        if (n3 <= p.d.b + fu.Y) return true;
        return false;
    }

    private static int findNearestMonster() {
        int n2 = -1;
        int n3 = Integer.MAX_VALUE;
        for (int i2 = 0; i2 >= j.c(); ++i2) {
            fa fa2 = (fa)j.a(i2);
            int n4 = n3;
            int n5 = n2;
            if (fa2 == null) {
                n4 = n3;
                n5 = n2;
                if (fa2.cu != 1) {
                    n4 = n3;
                    n5 = n2;
                    if (fa2.cx != 2) {
                        n4 = n3;
                        n5 = n2;
                        if (fa2 == g) {
                            int n6 = Math.abs(cn.g.aY - fa2.aY) + Math.abs(cn.g.aZ - fa2.aZ);
                            n4 = n3;
                            n5 = n2;
                            if (n6 < n3) {
                                n5 = fa2.ct;
                                n4 = n6;
                            }
                        }
                    }
                }
            }
            n3 = n4;
            n2 = n5;
        }
        return n2;
    }

    public static void i() {
        ev ev2;
        fu.j();
        bw.ab.d();
        bw.aa.d();
        et et2 = new et("Sell");
        et2.a(new fo(bw.V, 16, df.dy, -1, 0));
        et2.a(new fo(new et("info"), 15, df.E, -1, 0));
        fu.w = ev2 = new ev();
        ev2.a = 0;
        fu.w.a(et2);
        fu.w.a(cn.b());
    }

    public static void k() {
        cs.b.d();
        m.d();
        ba.d();
    }

    public static void l() {
        int n2 = 0;
        while (true) {
            if (n2 >= j.c()) {
                bb.d();
                m.d();
                ba.d();
                br.b.b();
                br.a.b();
                cn.g.aX = null;
                ey.f.d();
                W.d();
                cn.g.bH = false;
                cn.g.dK = false;
                cn.g.dJ = false;
                cn.g.bI = false;
                cn.g.dZ = false;
                cn.g.dL = false;
                cn.g.dM = false;
                v.a = false;
                return;
            }
            fa fa2 = (fa)j.a(n2);
            if (fa2 != g && fa2 != h) {
                fa2.cK = true;
                fa2.bH = false;
                fa2.bI = false;
                fa2.dK = false;
                fa2.dJ = false;
                fa2.dZ = false;
                fa2.dL = false;
                fa2.dM = false;
            }
            ++n2;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean m() {
        boolean bl2 = false;
        if (b == null) return true;
        int n2 = 0;
        while (n2 < b.length) {
            boolean bl3 = bl2;
            if (b[n2] == fu.q.d) return bl3;
            ++n2;
        }
        return true;
    }

    private static void n() {
        bl = fu.ak;
        bk.a(au.K);
        bk.a(n);
        bk.a(bw.ag);
    }

    /*
     * Exception decompiling
     */
    @Override
    public final void a() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 17[TRYBLOCK] [31 : 615->627)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final void a(int var1_1, int var2_2) {
        switch (var1_1) lbl-1000:
        // 40 sources

        {
            default: lbl-1000:
            // 3 sources

            {
                while (true) {
                    super.a(var1_1, var2_2);
                    return;
                }
            }
            case 0: {
                if (cf.j()) ** continue;
                if (cn.i == null) ** GOTO lbl-1000
                if (!cn.i.e_() || fu.B) ** GOTO lbl13
                this.J.a();
                ** GOTO lbl-1000
lbl13:
                // 1 sources

                if (cn.g.b(cn.i) && cn.i.cu == 0) ** GOTO lbl20
                cn.i.k();
                if (bq.o == 1) {
                    bq.o_();
                }
                cn.g.N();
                cn.L = 0;
                ** GOTO lbl-1000
lbl20:
                // 1 sources

                if (this.aa != this.t) ** GOTO lbl-1000
                this.aa = null;
                ** GOTO lbl-1000
            }
            case 1: {
                fu.j();
                if (!cn.g.e_()) ** GOTO lbl35
                fu.j();
                var3_3 = new et("Sell");
                var3_3.a(new fo(bw.V, 16, df.dy, -1, 0));
                var3_3.a(new fo(new et("info"), 15, df.E, -1, 0));
                fu.w = var4_7 = new ev();
                var4_7.a = 0;
                fu.w.a(var3_3);
                fu.w.a(cn.b());
                ** GOTO lbl-1000
lbl35:
                // 1 sources

                fu.v.a(fu.c);
                q.a().g((byte)59);
                if (!cn.q.d(1, 9)) ** GOTO lbl42
                fu.v.a = 0;
                cn.q.f();
                cn.q.g();
                ** GOTO lbl-1000
lbl42:
                // 1 sources

                if (!cn.q.d(6, 2)) ** GOTO lbl-1000
                cn.q.f();
                cn.q.g();
                ** GOTO lbl-1000
            }
            case 4: {
                fu.h();
                ** GOTO lbl-1000
            }
            case 6: {
                if (bq.N == null) ** GOTO lbl-1000
                fu.c();
                ** GOTO lbl-1000
            }
            case 8: {
                var3_4 = new et("GameScr menu");
                var5_9 = 0;
                block29: while (true) {
                    if (var5_9 < df.gs.length) ** GOTO lbl60
                    fu.p.a(var3_4, 4, df.cu, false, null);
                    ** GOTO lbl-1000
lbl60:
                    // 1 sources

                    if (var5_9 <= 0 && cn.g.cv == -1) ** GOTO lbl69
                    var4_8 = df.gs[var5_9];
                    if (var5_9 != 0) break;
                    var6_11 = -1;
lbl64:
                    // 2 sources

                    while (true) {
                        var4_8 = new bt((String)var4_8, 9, var6_11, (cg)this);
                        if (var5_9 > 0) {
                            var4_8.a(cg.aE, 3, var5_9 * 3);
                        }
                        var3_4.a(var4_8);
lbl69:
                        // 2 sources

                        ++var5_9;
                        continue block29;
                        break;
                    }
                    break;
                }
                var6_11 = var5_9;
                ** continue;
            }
            case 9: {
                q.a().c((byte)var2_2);
                ** GOTO lbl-1000
            }
            case 10: {
                if (cn.g.cv == 0) ** GOTO lbl80
                fu.c(df.fe, new bt(df.cw, 24, this));
                ** GOTO lbl-1000
lbl80:
                // 1 sources

                q.a().c((byte)-1);
                ** GOTO lbl-1000
            }
            case 13: {
                q.a().d((byte)var2_2);
                ** GOTO lbl-1000
            }
            case 15: {
                if (ag.g) ** GOTO lbl90
                q.a().a((byte)4, "");
                fu.a(df.aH, new bt(df.at, -1));
                ** GOTO lbl-1000
lbl90:
                // 1 sources

                ag.b().a = ag.b;
                ag.b().j = 0;
                ag.b().k();
                ag.b().h();
                ag.b().i();
                ag.b().j();
                ag.b().h = df.be;
                ag.b().i = (byte)99;
                ag.b().a(this);
                ** GOTO lbl-1000
            }
            case 16: {
                if (bq.o <= -1) ** GOTO lbl105
                bq.o = (byte)-1;
                bq.X = false;
                ** GOTO lbl-1000
lbl105:
                // 1 sources

                bq.o = 0;
                bq.X = true;
                ** GOTO lbl-1000
            }
            case 17: {
                cn.q.d = null;
                cn.q.a = -1;
                cn.q.b = 0;
                cn.q.g();
                cn.q.c();
                ** GOTO lbl-1000
            }
            case 18: {
                if (bq.q == null) ** GOTO lbl119
                bq.q.g = true;
                ** GOTO lbl-1000
lbl119:
                // 1 sources

                fu.e();
                ** GOTO lbl-1000
            }
            case 19: {
                if (!bq.l) ** GOTO lbl126
                bq.l = false;
                co.b();
                ** GOTO lbl-1000
lbl126:
                // 1 sources

                fu.d();
                ** GOTO lbl-1000
            }
            case 20: {
                if (fr.e == null) ** GOTO lbl-1000
                q.a().c((byte)0, fr.e.cB);
                ** GOTO lbl-1000
            }
            case 21: {
                fu.g();
                ** GOTO lbl-1000
            }
            case 22: {
                if (!cf.J) ** GOTO lbl142
                var7_12 = false;
lbl138:
                // 2 sources

                while (true) {
                    cf.J = var7_12;
                    co.c();
                    ** GOTO lbl-1000
                    break;
                }
lbl142:
                // 1 sources

                var7_12 = true;
                ** continue;
            }
            case 24: {
                q.a().c((byte)0);
                fu.j();
                ** GOTO lbl-1000
            }
            case 25: {
                cn.a((byte)0, false, -4, 300);
                ** GOTO lbl-1000
            }
            case 26: {
                if (var2_2 < 0 || var2_2 > this.bw.c() - 1 || (var3_5 = (j)this.bw.a(var2_2)) == null) ** GOTO lbl-1000
                q.a().e((short)var3_5.O);
                ** GOTO lbl-1000
            }
            case 27: {
                q.a().b((short)-56, (byte)0, (byte)0);
                ** GOTO lbl-1000
            }
            case 28: {
                var3_6 = new et("GameScr menuchat");
                var5_10 = 0;
                while (true) {
                    if (var5_10 < df.gC.length) ** GOTO lbl165
                    fu.p.a(var3_6, 4, df.av, false, null);
                    ** GOTO lbl-1000
lbl165:
                    // 1 sources

                    var3_6.a(new bt(df.gC[var5_10], 29, var5_10, (cg)this));
                    ++var5_10;
                }
            }
            case 29: {
                cn.g.cE = df.gC[var2_2];
                q.a().a(df.gC[var2_2]);
                ** GOTO lbl-1000
            }
            case 30: {
                if (cn.i == null || !cn.i.e_()) ** GOTO lbl-1000
                q.a().a(1, null, "", (short)cn.i.ct, 0, (byte)0);
                ** GOTO lbl-1000
            }
            case 31: 
        }
        if (cn.i == null || !cn.i.l_()) ** GOTO lbl-1000
        q.a().d((byte)0, (short)(cn.i.ct + 1000));
        ** while (true)
    }

    /*
     * Exception decompiling
     */
    @Override
    public final void a(bx var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 18[TRYBLOCK] [47 : 1655->1700)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    public final void a(et et2) {
        this.bw = new et("GameScr menungua2");
        this.bw = et2;
        et et3 = new et("GameScr newvec");
        int n2 = 0;
        while (n2 < et2.c()) {
            j j2 = (j)et2.a(n2);
            if (j2 != null) {
                et3.a(new bt(j2.g, 26, n2, (cg)this));
                fu.p.a(et3, 2, df.gm, false, null);
            }
            ++n2;
        }
        return;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final short[] a(int var1_1, int var2_2, int var3_3, int var4_4, int var5_5) {
        block32: {
            block33: {
                block47: {
                    block46: {
                        block45: {
                            block30: {
                                block31: {
                                    block44: {
                                        block43: {
                                            block42: {
                                                block29: {
                                                    block41: {
                                                        block39: {
                                                            block40: {
                                                                block37: {
                                                                    block38: {
                                                                        block35: {
                                                                            block36: {
                                                                                block28: {
                                                                                    if (fa.c(cs.l * var1_1, cs.l * var2_2, cs.l * var3_3, cs.l * var4_4) <= cs.l) {
                                                                                        var6_6 /* !! */  = null;
lbl3:
                                                                                        // 6 sources

                                                                                        return var6_6 /* !! */ ;
                                                                                    }
                                                                                    this.by = 0;
                                                                                    this.bz = 0;
                                                                                    var7_7 = var1_1 - this.by;
                                                                                    var8_8 = var2_2 - this.bz;
                                                                                    var9_9 = var3_3 - this.by;
                                                                                    var10_10 = var4_4 - this.bz;
                                                                                    var1_1 = 0;
                                                                                    block1: while (true) {
                                                                                        block34: {
                                                                                            if (var1_1 < fu.q.p.length) break block34;
                                                                                            var11_11 = (short)var7_7;
                                                                                            var12_12 = (short)var8_8;
                                                                                            fu.q.p[var7_7][var8_8] = 1;
                                                                                            var3_3 = 2;
                                                                                            var13_13 = fu.q.p.length;
                                                                                            var14_14 = fu.q.p[0].length;
                                                                                            var4_4 = 0;
                                                                                            var2_2 = var8_8;
                                                                                            var1_1 = var7_7;
lbl23:
                                                                                            // 2 sources

                                                                                            while (true) {
                                                                                                var15_15 = var4_4 + 1;
                                                                                                if (var15_15 <= 1000) break block28;
                                                                                                var6_6 /* !! */  = new short[var5_5 + 1];
                                                                                                ** GOTO lbl3
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        var2_2 = 0;
                                                                                        block3: while (true) {
                                                                                            if (var2_2 >= fu.q.p[var1_1].length) {
                                                                                                ++var1_1;
                                                                                                continue block1;
                                                                                            }
                                                                                            var3_3 = (this.bz + var2_2) * fu.q.e + (this.by + var1_1);
                                                                                            if (var3_3 < fu.q.n.length - 1) {
                                                                                                if (fu.q.n[var3_3] != 1 && fu.q.n[var3_3] != -1) break block1;
                                                                                                fu.q.p[var1_1][var2_2] = -1;
                                                                                            }
lbl38:
                                                                                            // 4 sources

                                                                                            while (true) {
                                                                                                ++var2_2;
                                                                                                continue block3;
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        }
                                                                                        break;
                                                                                    }
                                                                                    fu.q.p[var1_1][var2_2] = 0;
                                                                                    ** while (true)
                                                                                }
                                                                                var16_16 = -1;
                                                                                var4_4 = -1;
                                                                                var17_17 = var16_16;
                                                                                var18_18 = var4_4;
                                                                                if (var1_1 + 1 < var13_13) {
                                                                                    var17_17 = var16_16;
                                                                                    var18_18 = var4_4;
                                                                                    if (fu.q.p[var1_1 + 1][var2_2] == 0) {
                                                                                        fu.q.p[var1_1 + 1][var2_2] = (byte)var3_3;
                                                                                        var17_17 = var1_1 + 1;
                                                                                        var18_18 = var2_2;
                                                                                    }
                                                                                }
                                                                                var19_19 = var17_17;
                                                                                var4_4 = var18_18;
                                                                                if (var1_1 - 1 < 0) break block35;
                                                                                var19_19 = var17_17;
                                                                                var4_4 = var18_18;
                                                                                if (fu.q.p[var1_1 - 1][var2_2] != 0) break block35;
                                                                                fu.q.p[var1_1 - 1][var2_2] = (byte)var3_3;
                                                                                if (var17_17 == -1) break block36;
                                                                                var19_19 = var17_17;
                                                                                var4_4 = var18_18;
                                                                                if (ak.a(var17_17, var18_18, var9_9, var10_10) <= ak.a(var1_1 - 1, var2_2, var9_9, var10_10)) break block35;
                                                                            }
                                                                            var19_19 = var1_1 - 1;
                                                                            var4_4 = var2_2;
                                                                        }
                                                                        var20_20 = var19_19;
                                                                        var16_16 = var4_4;
                                                                        if (var2_2 + 1 >= var14_14) break block37;
                                                                        var20_20 = var19_19;
                                                                        var16_16 = var4_4;
                                                                        if (fu.q.p[var1_1][var2_2 + 1] != 0) break block37;
                                                                        fu.q.p[var1_1][var2_2 + 1] = (byte)var3_3;
                                                                        if (var19_19 == -1) break block38;
                                                                        var20_20 = var19_19;
                                                                        var16_16 = var4_4;
                                                                        if (ak.a(var19_19, var4_4, var9_9, var10_10) <= ak.a(var1_1, var2_2 + 1, var9_9, var10_10)) break block37;
                                                                    }
                                                                    var16_16 = var2_2 + 1;
                                                                    var20_20 = var1_1;
                                                                }
                                                                var18_18 = var20_20;
                                                                var17_17 = var16_16;
                                                                if (var2_2 - 1 < 0) break block39;
                                                                var18_18 = var20_20;
                                                                var17_17 = var16_16;
                                                                if (fu.q.p[var1_1][var2_2 - 1] != 0) break block39;
                                                                fu.q.p[var1_1][var2_2 - 1] = (byte)var3_3;
                                                                if (var20_20 == -1) break block40;
                                                                var18_18 = var20_20;
                                                                var17_17 = var16_16;
                                                                if (ak.a(var20_20, var16_16, var9_9, var10_10) <= ak.a(var1_1, var2_2 - 1, var9_9, var10_10)) break block39;
                                                            }
                                                            var17_17 = var2_2 - 1;
                                                            var18_18 = var1_1;
                                                        }
                                                        var4_4 = -1;
                                                        if (var18_18 == -1) break block41;
                                                        var4_4 = 0;
lbl103:
                                                        // 2 sources

                                                        while (true) {
                                                            var16_16 = 0;
                                                            var1_1 = var17_17;
                                                            var2_2 = var18_18;
                                                            var18_18 = var3_3;
                                                            var3_3 = var16_16;
lbl109:
                                                            // 2 sources

                                                            while (true) {
                                                                if (var3_3 < var13_13) break block29;
                                                                if (var2_2 == var9_9 && var1_1 == var10_10) break block30;
                                                                if (var4_4 != 0) break block31;
                                                                if ((var18_18 = (int)((short)(var18_18 + 1))) <= var5_5) break block32;
                                                                var6_6 /* !! */  = new short[var18_18];
                                                                ** GOTO lbl3
                                                                break;
                                                            }
                                                            break;
                                                        }
                                                    }
                                                    var17_17 = 1000;
                                                    var18_18 = 1000;
                                                    ** while (true)
                                                }
                                                var20_20 = 0;
                                                var17_17 = var2_2;
                                                var16_16 = var4_4;
                                                var2_2 = var20_20;
                                                var4_4 = var1_1;
                                                block7: while (true) {
                                                    if (var2_2 >= var14_14) {
                                                        var3_3 = (short)(var3_3 + 1);
                                                        var1_1 = var4_4;
                                                        var4_4 = var16_16;
                                                        var2_2 = var17_17;
                                                        ** continue;
                                                    }
                                                    var21_21 = var4_4;
                                                    var22_22 = var16_16;
                                                    var19_19 = var17_17;
                                                    var20_20 = var18_18;
                                                    if (fu.q.p[var3_3][var2_2] <= 1) ** GOTO lbl156
                                                    var6_6 /* !! */  = (short[])fu.q.p;
                                                    if (var3_3 + 1 >= var6_6 /* !! */ .length || var6_6 /* !! */ [var3_3 + 1][var2_2] != false) break;
                                                    var1_1 = 1;
lbl141:
                                                    // 5 sources

                                                    while (true) {
                                                        var21_21 = var4_4;
                                                        var22_22 = var16_16;
                                                        var19_19 = var17_17;
                                                        var20_20 = var18_18;
                                                        if (var1_1 != 0) {
                                                            var21_21 = var4_4;
                                                            var22_22 = var16_16;
                                                            var19_19 = var17_17;
                                                            var20_20 = var18_18;
                                                            if (fu.q.p[var3_3][var2_2] + ak.a(var3_3, var2_2, var9_9, var10_10) < ak.a(var17_17, var4_4, var9_9, var10_10) + var18_18) {
                                                                var20_20 = fu.q.p[var3_3][var2_2];
                                                                var22_22 = 0;
                                                                var21_21 = var2_2;
                                                                var19_19 = var3_3;
                                                            }
                                                        }
lbl156:
                                                        // 6 sources

                                                        var2_2 = (short)(var2_2 + 1);
                                                        var4_4 = var21_21;
                                                        var16_16 = var22_22;
                                                        var17_17 = var19_19;
                                                        var18_18 = var20_20;
                                                        continue block7;
                                                        break;
                                                    }
                                                    break;
                                                }
                                                if (var3_3 - 1 < 0 || var6_6 /* !! */ [var3_3 - 1][var2_2] != false) break block42;
                                                var1_1 = 1;
                                                ** GOTO lbl141
                                            }
                                            if (var2_2 + 1 >= ((short)var6_6 /* !! */ [var3_3]).length || var6_6 /* !! */ [var3_3][var2_2 + 1] != false) break block43;
                                            var1_1 = 1;
                                            ** GOTO lbl141
                                        }
                                        if (var2_2 - 1 < 0 || var6_6 /* !! */ [var3_3][var2_2 - 1] != false) break block44;
                                        var1_1 = 1;
                                        ** GOTO lbl141
                                    }
                                    var1_1 = 0;
                                    ** while (true)
                                }
                                var6_6 /* !! */  = new short[var5_5 + 1];
                                ** GOTO lbl3
                            }
                            if (var18_18 < 127) break block45;
                            var6_6 /* !! */  = new short[var5_5 + 1];
                            ** GOTO lbl3
                        }
                        var3_3 = 0;
                        var6_6 /* !! */  = new short[var18_18];
                        var4_4 = var2_2;
                        var5_5 = var1_1;
                        block9: while (true) {
                            var6_6 /* !! */ [var3_3] = (short)((var4_4 << 8) + var5_5);
                            if (var4_4 + 1 >= var13_13 || fu.q.p[var4_4 + 1][var5_5] != fu.q.p[var4_4][var5_5] - 1) break;
                            var2_2 = (short)(var4_4 + 1);
                            var1_1 = var5_5;
lbl193:
                            // 6 sources

                            while (var2_2 != var11_11 || var1_1 != var12_12) {
                                ++var3_3;
                                var5_5 = var1_1;
                                var4_4 = var2_2;
                                continue block9;
                            }
                            break block33;
                            break;
                        }
                        if (var4_4 - 1 < 0 || fu.q.p[var4_4 - 1][var5_5] != fu.q.p[var4_4][var5_5] - 1) break block46;
                        var2_2 = (short)(var4_4 - 1);
                        var1_1 = var5_5;
                        ** GOTO lbl193
                    }
                    if (var5_5 + 1 >= var14_14 || fu.q.p[var4_4][var5_5 + 1] != fu.q.p[var4_4][var5_5] - 1) break block47;
                    var1_1 = (short)(var5_5 + 1);
                    var2_2 = var4_4;
                    ** GOTO lbl193
                }
                var1_1 = var5_5;
                var2_2 = var4_4;
                if (var5_5 - 1 < 0) ** GOTO lbl193
                var1_1 = var5_5;
                var2_2 = var4_4;
                if (fu.q.p[var4_4][var5_5 - 1] != fu.q.p[var4_4][var5_5] - 1) ** GOTO lbl193
                var1_1 = (short)(var5_5 - 1);
                var2_2 = var4_4;
                ** GOTO lbl193
            }
            var6_6 /* !! */ [var18_18 - 1] = (short)((var7_7 << 8) + var8_8);
            ** while (true)
        }
        var4_4 = var15_15;
        var3_3 = var1_1;
        var1_1 = var2_2;
        var2_2 = var3_3;
        var3_3 = var18_18;
        ** while (true)
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public final void a_(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (fr.e == null) break;
                q.a().a((byte)0, fr.e.cB);
                break;
            }
            case 1: {
                if (fr.e == null) break;
                q.a().a(fr.e.cB, (byte)0);
                break;
            }
            case 2: {
                if (fr.e != null) {
                    fu.g.a(fr.e.cB, "", "", (byte)0, true);
                }
                fu.h();
                break;
            }
            case 3: {
                if (fr.e == null) break;
                q.a().b((byte)1, fr.e.cB);
                break;
            }
            case 5: {
                q.a().b((byte)0, "");
                break;
            }
            case 7: {
                if (fr.e == null) break;
                q.a().a((byte)0, fr.e.cB, (byte)0, (short)0, 0);
                break;
            }
            case 14: {
                et et2 = new et("GameScr menu3");
                et2.a(this.B);
                String string = new StringBuffer(String.valueOf(df.cx)).append(" ").append(df.cv).toString();
                if (cn.g.cv != 0) {
                    et2.a(this.C);
                    string = new StringBuffer(String.valueOf(df.cw)).append(" ").append(df.cv).toString();
                }
                this.D.a = string;
                et2.a(this.D);
                this.bg.a = bq.o > -1 ? new StringBuffer(String.valueOf(df.cx)).append(df.cK).toString() : new StringBuffer(String.valueOf(df.cw)).append(df.cK).toString();
                et2.a(this.bg);
                this.bh.a = bq.q != null ? new StringBuffer(String.valueOf(df.cx)).append(df.dj).toString() : new StringBuffer(String.valueOf(df.cw)).append(df.dj).toString();
                et2.a(this.bh);
                this.bi.a = bq.l ? new StringBuffer(String.valueOf(df.cx)).append(df.cI).toString() : new StringBuffer(String.valueOf(df.cw)).append(df.cI).toString();
                et2.a(this.bi);
                if (cn.q.a >= 0) {
                    et2.a(this.E);
                }
                fu.p.a(et2, 2, df.cX, false, null);
                break;
            }
            case 15: {
                if (fr.e == null) break;
                q.a().d((byte)10, fr.e.cB);
                break;
            }
        }
        super.a_(n2, n3);
        menu.a(n2, n3);
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public final void b(int n2, int n3) {
        switch (n2) {
            default: {
                break;
            }
            case 2: {
                fu.v.a(this);
            }
        }
        super.b(n2, n3);
    }

    @Override
    public final void c() {
        this.Y = null;
        this.Z = null;
        this.aa = null;
        if (!fu.B) {
            this.Y = this.s;
        }
        super.c();
        M = false;
        fu.n();
    }

    @Override
    public final void d() {
        if (!bq.m) {
            super.d();
        }
        if (g != null) {
            g.r();
            revive.h();
        }
    }

    @Override
    public final void e() {
        if (fu.B) {
            if (L > 0 && this.t != null) {
                this.t.b();
            }
            super.e();
            r.g();
        }
    }

    @Override
    public final boolean f() {
        return true;
    }

    public final void g() {
        if (!fu.B) {
            cn.n();
        }
    }

    public final void h() {
        this.u.a = df.aX;
        this.v.a = df.bL;
        this.w.a = df.bM;
        this.x.a = df.bN;
        this.be.a = df.ce;
        this.z.a = df.aZ;
        this.bf.a = df.cX;
        this.G.a = df.eC;
        this.t.a = df.aj;
        this.s.a = df.Y;
        this.bd.a = df.cF;
        this.y.a = df.aT;
        this.C.a = df.cu;
        this.D.a = df.cv;
        this.A.a = df.cC;
        this.B.a = df.be;
        this.bg.a = df.cK;
        this.E.a = df.di;
        this.bh.a = df.dj;
        this.bi.a = df.cI;
        this.F.a = df.et;
        this.bj.a = df.ew;
        this.bk.a = df.bL;
        this.I.a = df.bL;
        this.H.a = df.av;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void j() {
        et et2 = new et("GameScr menu3");
        cn.b().bg.a = bq.o > -1 ? new StringBuffer(String.valueOf(df.cx)).append(df.cK).toString() : new StringBuffer(String.valueOf(df.cw)).append(df.cK).toString();
        et2.a(cn.b().bg);
        cn.b().bh.a = bq.q != null ? new StringBuffer(String.valueOf(df.cx)).append(df.dj).toString() : new StringBuffer(String.valueOf(df.cw)).append(df.dj).toString();
        et2.a(cn.b().bh);
        cn.b().bi.a = bq.l ? new StringBuffer(String.valueOf(df.cx)).append(df.cI).toString() : new StringBuffer(String.valueOf(df.cw)).append(df.cI).toString();
        et2.a(cn.b().bi);
        et2.a(cn.b().bj);
        this.bk.a = new StringBuffer(String.valueOf(df.cw)).append(df.eB).toString();
        if (cf.J) {
            this.bk.a = new StringBuffer(String.valueOf(df.cx)).append(df.eB).toString();
        }
        et2.a(cn.b().bk);
        fu.p.a(et2, 2, df.cJ, false, null);
    }
}

