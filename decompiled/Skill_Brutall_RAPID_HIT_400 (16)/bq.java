/*
 * Decompiled with CFR 0.152.
 */
import MOD.IMAMBUNGUR.menu;

public final class bq
extends fa {
    public static byte A;
    public static byte[] E;
    public static int[] H;
    public static int[] I;
    public static int[] J;
    public static w N;
    public static int O;
    public static int P;
    public static int Q;
    public static int R;
    public static int S;
    public static short[] T;
    public static boolean V;
    public static int W;
    public static boolean X;
    public static bt a;
    public static bt b;
    public static bt c;
    public static int d;
    public static int e;
    private static boolean ej;
    private static byte eo;
    private static short eq;
    private static int er;
    private static int es;
    private static byte et;
    private static byte eu;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static long j;
    public static boolean k;
    public static boolean l;
    public static boolean m;
    public static boolean n;
    public static byte o;
    public static byte p;
    public static be q;
    public static ad[] r;
    public static ad[] s;
    public static int t;
    public static int u;
    public static int[][] v;
    public static ao[][] w;
    public static short x;
    public static short y;
    public static short z;
    public boolean B;
    public boolean C;
    public int D;
    public int F = 1000000;
    public int G = 1000000;
    public String[] K = new String[5];
    public cz[] L;
    public ex M;
    public y U;
    private byte ek;
    private long el;
    private cj em;
    private int en;
    private long ep;
    private int ev = 0;

    static {
        d = 0;
        e = 0;
        f = 21;
        g = 0;
        h = 0;
        i = 0;
        k = false;
        l = false;
        m = false;
        n = true;
        o = 1;
        p = 0;
        ej = false;
        r = new ad[f];
        s = new ad[3];
        t = 0;
        u = 0;
        v = dx.a(2, 4);
        w = new ao[3][];
        x = (short)42;
        y = (short)20;
        z = (short)24;
        A = 0;
        int n2 = 0;
        while (true) {
            if (n2 >= w.length) {
                H = new int[f];
                I = new int[f];
                J = new int[f];
                O = -1;
                P = -1;
                Q = 0;
                R = -1;
                S = -1;
                T = new short[0];
                eo = 0;
                eq = 0;
                er = 0;
                et = (byte)-1;
                eu = 0;
                V = false;
                W = 0;
                X = false;
                return;
            }
            bq.w[n2] = new ao[5];
            ++n2;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public bq(int n2, byte by2, String object, int n3, int n4) {
        super(n2, (byte)0, (String)object, n3, n4);
        N = null;
        this.cu = 0;
        this.be = 40;
        this.bd = 30;
        this.bi = 6;
        this.cB = object;
        this.bh = 140;
        a = new bt(df.ab, 0, this);
        b = object = new bt(df.cd, 1, this);
        ((bt)object).a(bt.j / 2, fu.Y - bt.k / 2 - 2, null, bq.b.a);
        c = object = new bt(df.bD, 2, this);
        ((bt)object).a(fu.X - bt.j / 2, fu.Y - bt.k / 2 - 2, null, bq.c.a);
        this.dg = new dt();
        this.dh = new dh();
        k = false;
        this.bn = 1;
        this.bo = 2;
        n2 = 0;
        while (true) {
            if (n2 >= r.length) break;
            bq.r[n2] = new ad();
            bq.r[n2].b = 0;
            bq.r[n2].a = dx.a();
            ++n2;
        }
        n2 = 0;
        while (true) {
            if (n2 >= s.length) {
                this.el = dx.a();
                this.D = -1;
                return;
            }
            bq.s[n2] = new ad();
            bq.s[n2].b = 0;
            bq.s[n2].a = dx.a();
            ++n2;
        }
    }

    /*
     * Unable to fully structure code
     */
    private void W() {
        block11: {
            block12: {
                block15: {
                    block29: {
                        block14: {
                            block13: {
                                block26: {
                                    block28: {
                                        block27: {
                                            block25: {
                                                block24: {
                                                    block23: {
                                                        block22: {
                                                            block21: {
                                                                block20: {
                                                                    if (cn.i != null && cn.i.cx == 2) lbl-1000:
                                                                    // 10 sources

                                                                    {
                                                                        return;
                                                                    }
                                                                    bq.a(0);
                                                                    if (!bq.V) ** GOTO lbl9
                                                                    var1_1 = 0;
                                                                    block1: while (true) {
                                                                        block17: {
                                                                            block19: {
                                                                                block18: {
                                                                                    block16: {
                                                                                        if (var1_1 < cn.j.c()) break block16;
lbl9:
                                                                                        // 2 sources

                                                                                        var2_3 = -1;
                                                                                        var3_4 = -1;
                                                                                        var4_5 = 0;
                                                                                        var5_2 = null;
lbl13:
                                                                                        // 2 sources

                                                                                        while (true) {
                                                                                            if (var4_5 < cn.j.c()) break block1;
                                                                                            if (var5_2 == null) ** GOTO lbl-1000
                                                                                            cn.i = var5_2;
                                                                                            if (fu.B) ** GOTO lbl-1000
                                                                                            if (var5_2.cu != 2 && (cn.i.cu != 0 || this.b(cn.i) || this.cv != -1 && this.cv != 10 && !cs.a())) break block11;
                                                                                            cn.b().aa = cn.b().t;
                                                                                            ** GOTO lbl-1000
                                                                                            break;
                                                                                        }
                                                                                    }
                                                                                    var5_2 = (fa)cn.j.a(var1_1);
                                                                                    if (cn.r.c(fu.q.d) && var5_2.cv == this.cv && var5_2.cu == 0 || !var5_2.i_() || cn.i != null && var5_2 == cn.i) break block17;
                                                                                    this.ev = var1_1;
                                                                                    cn.i = var5_2;
                                                                                    if (fu.B) break block18;
                                                                                    if (var5_2.cu != 2 && (cn.i == null || cn.i.cu != 0 || this.b(cn.i) || this.cv != -1 && this.cv != 10 && !cs.a())) break block19;
                                                                                    cn.b().aa = cn.b().t;
                                                                                }
lbl30:
                                                                                // 3 sources

                                                                                while (true) {
                                                                                    bq.V = false;
                                                                                    ** GOTO lbl-1000
                                                                                    break;
                                                                                }
                                                                            }
                                                                            if (cn.b().aa != cn.b().t) ** GOTO lbl30
                                                                            cn.b().aa = null;
                                                                            ** continue;
                                                                        }
                                                                        ++var1_1;
                                                                    }
                                                                    var6_6 = (fa)cn.j.a(var4_5);
                                                                    var7_7 = var2_3;
                                                                    var8_8 = var3_4;
                                                                    var9_9 = var5_2;
                                                                    if (var6_6 == cn.g) break block12;
                                                                    if (var6_6.cF != 4) break block20;
                                                                    var7_7 = var2_3;
                                                                    var8_8 = var3_4;
                                                                    var9_9 = var5_2;
                                                                    if (var6_6.cu != 0) break block12;
                                                                }
                                                                if (!cs.a()) break block21;
                                                                var1_1 = 1;
lbl53:
                                                                // 9 sources

                                                                while (true) {
                                                                    var7_7 = var2_3;
                                                                    var8_8 = var3_4;
                                                                    var9_9 = var5_2;
                                                                    if (var1_1 == 0) break block12;
                                                                    var7_7 = var2_3;
                                                                    var8_8 = var3_4;
                                                                    var9_9 = var5_2;
                                                                    if (var6_6.cu == 9) break block12;
                                                                    var7_7 = var2_3;
                                                                    var8_8 = var3_4;
                                                                    var9_9 = var5_2;
                                                                    if (var6_6.cu == 10) break block12;
                                                                    var7_7 = var2_3;
                                                                    var8_8 = var3_4;
                                                                    var9_9 = var5_2;
                                                                    if (var6_6.x()) break block12;
                                                                    var7_7 = var2_3;
                                                                    var8_8 = var3_4;
                                                                    var9_9 = var5_2;
                                                                    if (var6_6.bI) break block12;
                                                                    var7_7 = var2_3;
                                                                    var8_8 = var3_4;
                                                                    var9_9 = var5_2;
                                                                    if (!var6_6.b()) break block12;
                                                                    if (cf.e(fu.q.d) && var6_6.cu == 0) {
                                                                        var7_7 = var2_3;
                                                                        var8_8 = var3_4;
                                                                        var9_9 = var5_2;
                                                                        if (!var6_6.e_()) break block12;
                                                                    }
                                                                    if (var6_6.cu == 4 || var6_6.cu == 3 || var6_6.cu == 5 || var6_6.cu == 7) break block13;
                                                                    var1_1 = 0;
lbl85:
                                                                    // 2 sources

                                                                    while (true) {
                                                                        if (var1_1 != 0) {
                                                                            var7_7 = var2_3;
                                                                            var8_8 = var3_4;
                                                                            var9_9 = var5_2;
                                                                            if (bq.q != null) break block12;
                                                                        }
                                                                        if (cn.i == null || var6_6 != cn.i) break block14;
                                                                        var1_1 = var4_5;
                                                                        var10_10 = var5_2;
                                                                        var11_11 = var2_3;
lbl95:
                                                                        // 4 sources

                                                                        while (true) {
                                                                            var7_7 = var11_11;
                                                                            var8_8 = var1_1;
                                                                            var9_9 = var10_10;
                                                                            if (var1_1 < 0) break block12;
                                                                            var7_7 = var11_11;
                                                                            var8_8 = var1_1;
                                                                            var9_9 = var10_10;
                                                                            if (var11_11 <= var1_1) break block12;
                                                                            this.ev = var4_5;
                                                                            cn.i = var10_10;
                                                                            if (!fu.B) {
                                                                                if (var10_10.cu != 2 && (cn.i.cu != 0 || this.b(cn.i) || this.cv != -1 && this.cv != 10 && !cs.a())) break block15;
                                                                                cn.b().aa = cn.b().t;
                                                                            }
                                                                            ** GOTO lbl-1000
                                                                            break;
                                                                        }
                                                                        break;
                                                                    }
                                                                    break;
                                                                }
                                                            }
                                                            if (var6_6.cu != 2) break block22;
                                                            var1_1 = 1;
                                                            ** GOTO lbl53
                                                        }
                                                        if (this.cv != -1 && this.cv != 10) break block23;
                                                        var1_1 = 1;
                                                        ** GOTO lbl53
                                                    }
                                                    if (var6_6.cu != 1 || var6_6.di != 7) break block24;
                                                    var1_1 = 1;
                                                    ** GOTO lbl53
                                                }
                                                if (!var6_6.D()) break block25;
                                                var1_1 = 1;
                                                ** GOTO lbl53
                                            }
                                            if (var6_6.cu != 0) break block26;
                                            if (var6_6.cv != 0 && var6_6.cv != 10) break block27;
                                            var1_1 = 1;
                                            ** GOTO lbl53
                                        }
                                        if (var6_6.cv == this.cv || var6_6.cv == -1) break block28;
                                        var1_1 = 1;
                                        ** GOTO lbl53
                                    }
                                    if (this.cv != 0) break block26;
                                    var1_1 = 1;
                                    ** GOTO lbl53
                                }
                                var1_1 = 0;
                                ** while (true)
                            }
                            var1_1 = 1;
                            ** while (true)
                        }
                        if (var5_2 == null) break block29;
                        var11_11 = var2_3;
                        var1_1 = var3_4;
                        var10_10 = var5_2;
                        if (var3_4 < 0) ** GOTO lbl95
                    }
                    var11_11 = var2_3;
                    var1_1 = var3_4;
                    var10_10 = var5_2;
                    if (fa.c(var6_6.aY, var6_6.aZ, this.aY, this.aZ) >= this.bh) ** GOTO lbl95
                    var10_10 = var6_6;
                    var11_11 = var4_5;
                    var1_1 = var3_4;
                    ** while (true)
                }
                if (cn.b().aa != cn.b().t) ** GOTO lbl-1000
                cn.b().aa = null;
                ** GOTO lbl-1000
            }
            ++var4_5;
            var2_3 = var7_7;
            var3_4 = var8_8;
            var5_2 = var9_9;
            ** while (true)
        }
        if (cn.b().aa != cn.b().t) ** GOTO lbl-1000
        cn.b().aa = null;
        ** while (true)
    }

    /*
     * Enabled aggressive block sorting
     */
    private void X() {
        if (o == 0) {
            o = 1;
            R = this.aY;
            S = this.aZ;
            h = 60;
            X = true;
            return;
        }
        if (o != -1) return;
        fu.al[25] = true;
        fu.al[5] = true;
        o = 1;
        R = this.aY;
        S = this.aZ;
        h = 60;
        X = false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static void a(int n2) {
        if (o != -1 && (o = X ? (byte)0 : (byte)-1) == 0) {
            R = -1;
            S = -1;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private boolean a(int n2, int n3, fa object) {
        if (object == null) {
            this.cN = null;
            this.cQ = this.ct;
            object = new et("Player vec3");
            ((et)object).a(new bf((short)this.ct, this.cu));
            this.dh.a(this, (et)object, n3, (byte)-1);
            return true;
        }
        if (n2 == 2) {
            this.cN = null;
            this.cQ = this.ct;
            et et2 = new et("Player vec4");
            object = ((fa)object).cF == 4 || ((fa)object).cu == 2 || this.cv == 0 || ((fa)object).cv == 0 || ((fa)object).cv == 10 || ((fa)object).cv != -1 && this.cv != -1 && this.cv != ((fa)object).cv ? new bf((short)this.ct, this.cu) : new bf((short)((fa)object).ct, ((fa)object).cu);
            et2.a(object);
            this.dh.a(this, et2, n3, (byte)-1);
            return true;
        }
        if (n2 == 1) {
            this.cN = null;
            this.cQ = this.ct;
            object = new et("Player vec5");
            ((et)object).a(new bf((short)this.ct, this.cu));
            this.dh.a(this, (et)object, n3, (byte)-1);
            return true;
        }
        if (n2 != 3) return false;
        if (((fa)object).cF == 4) return false;
        if (((fa)object).cu == 2) return false;
        if (!this.b((fa)object)) return false;
        this.cN = null;
        this.cQ = ((fa)object).ct;
        et et3 = new et("Player vec6");
        et3.a(new bf((short)((fa)object).ct, ((fa)object).cu));
        this.dh.a(this, et3, n3, (byte)-1);
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private boolean j(int n2, int n3) {
        boolean bl2;
        boolean bl3 = false;
        if (I[n2] - 1 < 0) {
            bl2 = bl3;
            if (n3 < 0) return bl2;
            if (n3 == 2) {
                w[d][n3].a(0, 0, (byte)0);
                return bl3;
            }
            bq.w[bq.d][n3].b = ao.d;
            return bl3;
        }
        bl2 = bl3;
        if (bq.r[n2].b > 0) return bl2;
        n3 = ct.c((int)n2).k[bq.I[n2] + bq.J[n2] - 1].a;
        bl2 = bl3;
        if (this.bt < n3) return bl2;
        if (this.ee == 0) {
            fu.c(df.U);
            return bl3;
        }
        bl2 = bl3;
        if (this.cz == n2) return bl2;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void o_() {
        if (X) {
            o = menu.auto;
            return;
        }
        o = (byte)-1;
    }

    public static void s() {
        int n2 = 0;
        while (n2 < r.length) {
            if (bq.r[n2].d) {
                bq.r[n2].b = 0;
            }
            ++n2;
        }
        return;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final et a(int n2, fa fa2) {
        ew ew2;
        byte by2;
        et et2;
        int n3;
        int n4;
        block6: {
            n4 = 1;
            n3 = 1;
            et2 = new et("Player vec7");
            et2.a(new bf((short)fa2.ct, fa2.cu));
            by2 = fa2.cu;
            ew2 = ct.c(n2);
            if (I[ew2.b] == 0) return et2;
            if (ew2.e != 1) break block6;
            this.dh.g = this.bx;
            if (ew2.k[bq.I[ew2.b] + bq.J[ew2.b] - 1].j <= 0 || by2 != 0 && ew2.g != 3) return et2;
            n2 = n3;
            for (n4 = 0; n4 < cn.j.c(); ++n4) {
                block7: {
                    fa fa3;
                    block8: {
                        block9: {
                            fa3 = (fa)cn.j.a(n4);
                            n3 = n2;
                            if (fa3.ct == fa2.ct) break block7;
                            n3 = n2;
                            if (fa3 == cn.g) break block7;
                            n3 = n2;
                            if (by2 != fa3.cu) break block7;
                            n3 = n2;
                            if (fa3.cF == 4) break block7;
                            if (by2 != 0) break block8;
                            if (ew2.g != 3) break block9;
                            n3 = n2;
                            if (!this.b(fa3)) break block7;
                        }
                        if (ew2.g != 2) break block8;
                        n3 = n2;
                        if (this.b(fa3)) break block7;
                    }
                    et2.a(new bf((short)fa3.ct, fa3.cu));
                    n3 = n2 + 1;
                    if (n3 >= ew2.k[bq.I[ew2.b] + bq.J[ew2.b] - 1].j) return et2;
                }
                n2 = n3;
            }
            return et2;
        }
        if (ew2.k[bq.I[ew2.b] + bq.J[ew2.b] - 1].j <= 1) return et2;
        n3 = 0;
        n2 = n4;
        for (n4 = n3; n4 < cn.j.c(); ++n4) {
            block10: {
                fa fa4;
                block11: {
                    fa4 = (fa)cn.j.a(n4);
                    n3 = n2;
                    if (fa4.ct == fa2.ct) break block10;
                    n3 = n2;
                    if (fa4 == cn.g) break block10;
                    n3 = n2;
                    if (by2 != fa4.cu) break block10;
                    n3 = n2;
                    if (fa4.cF == 4) break block10;
                    if (by2 != 0) break block11;
                    n3 = n2;
                    if (!this.b(fa4)) break block10;
                }
                et2.a(new bf((short)fa4.ct, fa4.cu));
                n3 = n2 + 1;
                if (n3 >= ew2.k[bq.I[ew2.b] + bq.J[ew2.b] - 1].j) return et2;
            }
            n2 = n3;
        }
        return et2;
    }

    /*
     * Exception decompiling
     */
    @Override
    public final void a() {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 16[TRYBLOCK] [57 : 1898->2007)] java.lang.Exception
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

    public final void a(byte by2, boolean bl2) {
        this.ek = (byte)4;
        this.C = bl2;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final void a(int var1_1, int var2_2) {
        switch (var1_1) lbl-1000:
        // 5 sources

        {
            default: lbl-1000:
            // 2 sources

            {
                return;
            }
            case 0: {
                this.W();
                ** GOTO lbl-1000
            }
            case 1: {
                q.a().b((byte)1);
                fu.a(df.aH);
                ** GOTO lbl-1000
            }
            case 2: {
                fu.c(df.bE, new bt(bq.c.a, 3, this));
                ** GOTO lbl-1000
            }
            case 3: {
                q.a().b((byte)0);
            }
            case 5: {
                fu.j();
                ** GOTO lbl-1000
            }
            case 4: 
        }
        q.a().a(4, null, "", (short)0, 0, (byte)0);
        ** while (true)
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(int n2, boolean bl2) {
        Object object;
        menu.lastOwnAtkTick = fu.aj;
        fu.n();
        if (this.cF != 4 && cn.i != null && cn.i.cu == 1 && cn.i.cx == 2) {
            if (n2 < 0) return;
            if (n2 > 5) return;
            q.a().f((byte)n2);
            return;
        }
        if (cn.i != null && cn.i.cu == 1) {
            if (cn.i.D()) {
                if (cn.i.f().equals(this.cB)) {
                    cn.b().I.a();
                    return;
                }
                if (!cn.i.f().equals(this.cB)) {
                    if (this.cv != 0) {
                        if (!this.E()) return;
                    }
                    if (this.cv == 11) {
                        if (!cn.i.C()) return;
                    } else if (this.cv == 12 ? !cn.i.B() : this.cv == 13 && !cn.i.C()) {
                        return;
                    }
                }
            }
            if (cn.i.l_()) {
                cn.b().K.a();
                return;
            }
        }
        if (n2 == -1) {
            object = new ao();
            ((ao)object).a(0, 0, (byte)0);
        } else {
            object = w[d][n2];
        }
        if (((ao)object).b == ao.f) {
            object = bw.a(4, ((ao)object).a);
            if (object != null && ((bw)object).L < 2) {
                if (bq.s[((bw)object).L].b > 0) return;
                if (((bw)object).L == 0) {
                    if (this.br == this.bs) return;
                }
                if (((bw)object).L == 1) {
                    if (this.bt == this.bu) return;
                }
                q.a().e((short)((bw)object).O);
                bq.s[((bw)object).L].b = 2000;
                bq.s[((bw)object).L].c = 2000;
                bq.s[((bw)object).L].a = dx.a();
                return;
            }
            if (cn.i == null) return;
            if (cn.i.cu != 2) return;
            if (n2 != 2) return;
            cn.b().t.a();
            return;
        }
        if (cn.i == null) {
            if (((ao)object).b != 0) return;
            if (!this.j(((ao)object).a, n2)) return;
            Object object2 = ct.c(((ao)object).a);
            if (((ew)object2).e != 1) return;
            if (((ew)object2).g != 1) {
                if (((ew)object2).g != 2) return;
            }
            this.cN = null;
            this.cQ = this.ct;
            object2 = new et("Player vec");
            ((et)object2).a(new bf((short)this.ct, this.cu));
            this.dh.a(this, (et)object2, ((ao)object).a, (byte)-1);
            return;
        }
        if (cn.i.cu == 3 || cn.i.cu == 4 || cn.i.cu == 5 || cn.i.cu == 7) {
            if (cn.i.dy) return;
            q.a().a((short)cn.i.ct, cn.i.cu);
            cn.i.dy = true;
            return;
        }
        if (cn.i.cu == 2 && n2 == 2) {
            cn.b().t.a();
            return;
        }
        if (this.cF == 2 || this.cF == 4 || this.M != null || this.bF) {
            if (this.cF != 4) return;
            if (cn.i.cu != 0) return;
            if (n2 != 2) return;
            if (this.cv != -1 && this.cv != 10) {
                if (!cs.a()) return;
            }
            cn.b().t.a();
            return;
        }
        if (((ao)object).b == 0 && this.j(((ao)object).a, n2)) {
            ew ew2 = ct.c(((ao)object).a);
            if (ew2.e == 1) {
                if (this.a((int)ew2.g, (int)((ao)object).a, cn.i)) return;
            } else if (ew2.e == 0 && cn.i.cF != 4 && cn.i.cu != 2) {
                if (this.b(cn.i)) {
                    n2 = ((ao)object).a;
                    this.cN = null;
                    if (cn.i == null) return;
                    this.cQ = cn.i.ct;
                    object = new et("Player vec8");
                    ((et)object).a(new bf((short)cn.i.ct, cn.i.cu));
                    this.dh.a(this, (et)object, n2, (byte)-1);
                    System.currentTimeMillis();
                    if (cn.i.cu != 1) return;
                    if (o != 0) return;
                    o = 1;
                    X = true;
                    R = this.aY;
                    S = this.aZ;
                    return;
                }
                if (cn.i.cu == 1 && cn.i.di == 7 && this.cO != null && cn.i.cO != null && this.cO.b == cn.i.cO.b) {
                    object = new et("Player vec2");
                    ((et)object).a(new bf((short)cn.i.ct, cn.i.cu));
                    q.a().a((et)object, (byte)0);
                    if (o != 1) return;
                    bq.o_();
                    return;
                }
            }
        }
        if (cn.i == null) return;
        if (cn.i.cu != 0) return;
        if (n2 != 2) return;
        if (this.b(cn.i)) return;
        if (cn.i.e_()) {
            cn.b().J.a();
            return;
        }
        if (this.cv != -1 && this.cv != 10) {
            if (!cs.a()) return;
        }
        cn.b().t.a();
    }

    @Override
    public final void a(bx bx2) {
        this.c(bx2, 100);
        this.j(bx2);
        if (this.em != null && !this.em.d.equals("")) {
            this.em.a(bx2);
        }
    }

    @Override
    public final void b(bx bx2, int n2, int n3) {
    }

    @Override
    public final void b(String string) {
        if (this.em == null) {
            this.em = new cj();
        }
        this.em.a(string, this.cL);
        this.em.d(this.aY, this.aZ - this.be - 30);
    }

    /*
     * Unable to fully structure code
     */
    public final boolean b(fa var1_1) {
        block14: {
            block8: {
                block11: {
                    block10: {
                        block9: {
                            block7: {
                                block6: {
                                    var2_2 = true;
                                    if (var1_1.n()) {
                                        var3_3 = var2_2;
lbl4:
                                        // 22 sources

                                        return var3_3;
                                    }
                                    if (var1_1.x() || cs.a() || var1_1 == null || this.dJ || this.bI) break block6;
                                    var3_3 = var2_2;
                                    if (var1_1.dK) ** GOTO lbl4
                                    var3_3 = var2_2;
                                    if (var1_1.dZ) ** GOTO lbl4
                                    if (var1_1.cu != 0 || var1_1.cy != 1) break block7;
                                    if (var1_1.cv >= 1 && var1_1.cv <= 9 && this.cv >= 1 && this.cv <= 9 && var1_1.cv == this.cv) break block6;
                                    var3_3 = var2_2;
                                    if (var1_1.cO == null) ** GOTO lbl4
                                    var3_3 = var2_2;
                                    if (cn.g.cO == null) ** GOTO lbl4
                                    var3_3 = var2_2;
                                    if (var1_1.cO.b != cn.g.cO.b) ** GOTO lbl4
                                }
lbl20:
                                // 8 sources

                                while (true) {
                                    var3_3 = false;
                                    ** GOTO lbl4
                                    break;
                                }
                            }
                            if (this.cF == 4 || var1_1.cF == 4) ** GOTO lbl20
                            if (var1_1.cu != 0) break block8;
                            if (var1_1.cv >= 1 && var1_1.cv <= 9 && this.cv >= 1 && this.cv <= 9 && var1_1.cv == this.cv || this.cA >= 2000) ** GOTO lbl20
                            if (this.cv != 12) break block9;
                            var3_3 = var2_2;
                            if (var1_1.cv == 13) ** GOTO lbl4
                            var3_3 = var2_2;
                            if (var1_1.cv == 11) ** GOTO lbl4
                        }
                        if (this.cv == 12 && var1_1.cv == 12) ** GOTO lbl20
                        if (this.cv != 13) break block10;
                        var3_3 = var2_2;
                        if (var1_1.cv == 12) ** GOTO lbl4
                    }
                    if (this.cv == 13 && (var1_1.cv == 13 || var1_1.cv == 11)) ** GOTO lbl20
                    if (this.cv != 11) break block11;
                    var3_3 = var2_2;
                    if (var1_1.cv == 12) ** GOTO lbl4
                }
                if (this.cv == 11 && (var1_1.cv == 11 || var1_1.cv == 13)) ** GOTO lbl20
                if (this.cv != 10) ** GOTO lbl53
                var4_4 = (short)var1_1.ct;
                var5_5 = 0;
                while (true) {
                    block12: {
                        if (var5_5 < bq.T.length) break block12;
                        var5_5 = 0;
lbl50:
                        // 2 sources

                        while (true) {
                            block13: {
                                var3_3 = var2_2;
                                if (var5_5 != 0) ** GOTO lbl4
lbl53:
                                // 2 sources

                                var3_3 = var2_2;
                                if (var1_1.cv == 0) ** GOTO lbl4
                                var3_3 = var2_2;
                                if (var1_1.cv == 10) ** GOTO lbl4
                                if (var1_1.cv == -1 || this.cv == -1 || this.cv == var1_1.cv) break block13;
                                var3_3 = var2_2;
                                if (this.cv != 10) ** GOTO lbl4
                            }
                            if (var1_1.by <= 10 || this.cv != 0) ** GOTO lbl20
                            var3_3 = var2_2;
                            ** GOTO lbl4
                            break;
                        }
                    }
                    if (var4_4 == bq.T[var5_5]) {
                        var5_5 = 1;
                        ** continue;
                    }
                    ++var5_5;
                }
            }
            if (bq.e > 0) break block14;
            fu.c(df.do);
            var3_3 = false;
            ** GOTO lbl4
        }
        var3_3 = var2_2;
        if (var1_1.cu != 1) ** GOTO lbl4
        var3_3 = var2_2;
        if (var1_1.di != 7) ** GOTO lbl4
        var3_3 = var2_2;
        if (this.cO == null) ** GOTO lbl4
        var3_3 = var2_2;
        if (var1_1.cO == null) ** GOTO lbl4
        if (this.cO.b != var1_1.cO.b) ** break;
        ** while (true)
        var3_3 = var2_2;
        ** while (true)
    }

    @Override
    public final void c(int n2, int n3) {
        aa aa2 = new aa((byte)n2, n3);
        this.dw.a(aa2);
    }

    @Override
    public final boolean c_() {
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void d(int n2, int n3) {
        if (n2 != 35) {
            if (H[n3] != n2) return;
            Object object = ct.c((int)n3).k[I[n3] + J[n3] - 1];
            bq.r[n3].b = ((fd)object).a();
            bq.r[n3].c = ((fd)object).a();
            bq.r[n3].a = dx.a();
            if (((fd)object).a > 0) {
                this.bt -= ((fd)object).a;
            }
            if ((object = ct.c(n3)) == null) return;
            if (((ew)object).e != 0) return;
            bq.r[n3].d = true;
            return;
        }
        n2 = 0;
        while (n2 < H.length) {
            bq.r[n2].b = 2000;
            bq.r[n2].c = 2000;
            bq.r[n2].a = dx.a();
            ++n2;
        }
        return;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final boolean e_() {
        if (this.em == null) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public final void h() {
        if (this.e_()) {
            this.bf = this.aY;
            this.bg = this.aZ;
            this.cN = null;
            et et2 = new et();
            et2.a(new bt(df.gb, 4, this));
            et2.a(new bt(df.at, 5, this));
            fu.a(df.w, et2);
            return;
        }
        if (!this.H() || this.bH) {
            this.bf = this.aY;
            this.bg = this.aZ;
            return;
        }
        if (this.dZ) return;
        if (this.aY != this.bf) {
            this.bc = 0;
            this.cF = 1;
            if (ak.e(this.aY - this.bf) > this.bi + this.Q()) {
                if (this.aY > this.bf) {
                    this.bb = -(this.bi + this.Q());
                    this.cH = this.cG;
                    this.cG = 2;
                    return;
                }
                this.bb = this.bi + this.Q();
                this.cH = this.cG;
                this.cG = 3;
                return;
            }
            if (ak.e(this.aY - this.bf) < this.bi + this.Q()) {
                if (this.aY > this.bf) {
                    this.bb = -ak.e(this.aY - this.bf);
                    this.cH = this.cG;
                    this.cG = 2;
                    return;
                }
                this.bb = ak.e(this.aY - this.bf);
                this.cH = this.cG;
                this.cG = 3;
                return;
            }
            if (this.aY > this.bf) {
                this.bb = -(this.bi + this.Q());
                this.cH = this.cG;
                this.cG = 2;
                return;
            }
            this.bb = this.bi + this.Q();
            this.cH = this.cG;
            this.cG = 3;
            return;
        }
        if (this.aZ == this.bg) {
            this.bb = 0;
            this.bc = 0;
            this.cF = 0;
            return;
        }
        this.bb = 0;
        this.cF = 1;
        if (ak.e(this.aZ - this.bg) > this.bi + this.Q()) {
            if (this.aZ > this.bg) {
                this.bc = -(this.bi + this.Q());
                this.cH = this.cG;
                this.cG = 1;
                return;
            }
            this.bc = this.bi + this.Q();
            this.cH = this.cG;
            this.cG = 0;
            return;
        }
        if (ak.e(this.aZ - this.bg) < this.bi + this.Q()) {
            if (this.aZ > this.bg) {
                this.bc = -ak.e(this.aZ - this.bg);
                this.cH = this.cG;
                this.cG = 1;
                return;
            }
            this.bc = ak.e(this.aZ - this.bg);
            this.cH = this.cG;
            this.cG = 0;
            return;
        }
        if (this.aZ > this.bg) {
            this.bc = -(this.bi + this.Q());
            this.cH = this.cG;
            this.cG = 1;
            return;
        }
        this.bc = this.bi + this.Q();
        this.cH = this.cG;
        this.cG = 0;
    }

    @Override
    public final void k_() {
        this.em = null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void m_() {
        block14: {
            block15: {
                block12: {
                    block13: {
                        if (cn.i == null) {
                            return;
                        }
                        if (cn.i.cx == 2) return;
                        if (cn.i.i_()) {
                            cn.b().t.a();
                            if (o == 1) {
                                bq.o_();
                            }
                            fu.T = false;
                            return;
                        }
                        if (cn.i.cu != 0) break block12;
                        if (!this.b(cn.i)) break block13;
                        if (bq.w[bq.d][bq.eo].b == 0) break block14;
                        break block15;
                    }
                    if (cn.i.e_()) {
                        cn.b().J.a();
                        return;
                    }
                    if (this.cv != -1 && this.cv != 10) {
                        if (!cs.a()) return;
                    }
                    cn.b().t.a(cn.i.aY - p.d.a, cn.i.aZ - p.d.b - cn.i.be - 30, cf.w, "");
                    cn.b().t.l = cn.i.ct;
                    cn.L = (byte)60;
                    return;
                }
                if (cn.i.cu == 4 || cn.i.cu == 3 || cn.i.cu == 5 || cn.i.cu == 7) {
                    if (cn.i.dy) return;
                    q.a().a((short)cn.i.ct, cn.i.cu);
                    cn.i.dy = true;
                    return;
                }
                if (cn.i.cu != 1) return;
                if (cn.i.cF == 4) return;
                if (cn.i.l_()) {
                    cn.b().K.a();
                    return;
                }
                if (!cn.i.D()) {
                    this.X();
                    return;
                }
                if (!cn.i.D()) return;
                if (cn.i.f().equals(this.cB)) {
                    cn.b().I.a();
                    return;
                }
                if (cn.i.f().equals(this.cB)) return;
                if (this.cv == 0) {
                    this.X();
                    return;
                }
                if (this.cv != 11 && this.cv != 13) {
                    if (this.cv != 12) return;
                    if (!cn.i.B()) return;
                    this.X();
                    return;
                }
                if (!cn.i.C()) return;
                this.X();
                return;
            }
            for (int i2 = 0; i2 < w[d].length; ++i2) {
                if (bq.w[bq.d][i2].b != 0) continue;
                eo = (byte)i2;
                if (o != 1) break;
                bq.o_();
                break;
            }
        }
        this.a((int)eo, false);
    }

    public final void n_() {
        N = null;
        this.M = null;
        this.dk = null;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void p() {
        Object object = new fo(bw.V, 0, df.dy, -1, 0);
        et et2 = new et("Player (init) v");
        et2.a(object);
        et2.a(new af(df.dq));
        et2.a(new m(df.dr));
        this.U = new y(df.ds);
        et2.a(this.U);
        et2.a(new ds());
        object = new et("Player mcmdTest");
        if (fu.B) {
            et2.a(new bg(df.dv, (et)object, 11));
        } else {
            et2.a(new bg(df.du, (et)object, 7));
            et2.a(new bg(df.dv, (et)object, 11));
        }
        fu.v.a(et2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void q() {
        if (!X) {
            o = (byte)-1;
            return;
        }
        int n2 = this.bh * 3 / 2;
        fa fa2 = null;
        for (n2 = 0; n2 < cn.j.c(); ++n2) {
            fa fa3 = (fa)cn.j.a(n2);
            fa fa4 = fa2;
            if (fa3 != null) {
                fa4 = fa2;
                if (fa3.cF != 4) {
                    fa4 = fa2;
                    if (!fa3.dy) {
                        fa4 = fa2;
                        if (fa3.cu == 1) {
                            fa4 = fa2;
                            if (!fa3.x()) {
                                fa2 = fa3;
                                if (fa3.cx == 2) break;
                                fa4 = fa3;
                            }
                        }
                    }
                }
            }
            fa2 = fa4;
        }
        if (fa2 != null) {
            cf.K = true;
            cn.i = fa2;
            eq = 0;
            return;
        }
        cf.K = false;
        eq = (short)(eq + 1);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void r() {
        block35: {
            block34: {
                if (!this.H()) {
                    return;
                }
                if (cs.i == cs.j) return;
                if (m) return;
                if (this.M == null) break block34;
                if (!fu.p.a) {
                    int n2;
                    es = n2 = es + 1;
                    if (n2 > 100) {
                        this.M = null;
                        cn.b().aa = null;
                        fu.m();
                        fu.T = false;
                    }
                    break block35;
                } else {
                    es = 0;
                }
                break block35;
            }
            if (this.cF != 4 && !this.bF) {
                if (!(this.bH || this.dK || this.dJ || this.dZ || this.bI || this.cF == 2 || this.cF == 3)) {
                    this.bb = 0;
                    this.bc = 0;
                    if (fu.e(2)) {
                        if (!this.e_()) {
                            this.cF = 1;
                            this.cG = 2;
                            this.bb = -(this.bi + this.Q());
                            this.bc = 0;
                            this.u();
                            bq.a(0);
                        } else {
                            et et2 = new et();
                            et2.a(new bt(df.gb, 4, this));
                            et2.a(new bt(df.at, 5, this));
                            fu.a(df.w, et2);
                        }
                    } else if (fu.e(3)) {
                        if (!this.e_()) {
                            this.cF = 1;
                            this.cG = 3;
                            this.bb = this.bi + this.Q();
                            this.bc = 0;
                            this.u();
                            bq.a(0);
                        } else {
                            et et3 = new et();
                            et3.a(new bt(df.gb, 4, this));
                            et3.a(new bt(df.at, 5, this));
                            fu.a(df.w, et3);
                        }
                    } else if (fu.e(1)) {
                        if (!this.e_()) {
                            this.cF = 1;
                            this.cG = 1;
                            this.bc = -(this.bi + this.Q());
                            this.bb = 0;
                            this.u();
                            bq.a(0);
                        } else {
                            et et4 = new et();
                            et4.a(new bt(df.gb, 4, this));
                            et4.a(new bt(df.at, 5, this));
                            fu.a(df.w, et4);
                        }
                    } else if (fu.e(0)) {
                        if (!this.e_()) {
                            this.cF = 1;
                            this.cG = 0;
                            this.bc = this.bi + this.Q();
                            this.bb = 0;
                            this.u();
                            bq.a(0);
                        } else {
                            et et5 = new et();
                            et5.a(new bt(df.gb, 4, this));
                            et5.a(new bt(df.at, 5, this));
                            fu.a(df.w, et5);
                        }
                    }
                    er = this.bb == 0 && this.bc == 0 ? ++er : 0;
                }
                if (fu.am[10] && !fu.B) {
                    fu.d(10);
                    boolean bl2 = !d.b;
                    d.b = bl2;
                }
                if (fu.am[11] && !fu.B) {
                    fu.d(11);
                    fu.h.g();
                    fu.h.a(fu.a);
                }
            }
            if (fu.al[21]) {
                this.a(0, true);
            } else if (fu.al[23]) {
                this.a(1, true);
            } else if (fu.am[5] || fu.al[25]) {
                this.a(2, true);
            } else if (fu.al[27]) {
                this.a(3, true);
            } else if (fu.al[29]) {
                this.a(4, true);
            }
        }
        if (!fu.am[20]) return;
        if ((cn.i == null || cn.i.cx != 2) && cf.C == 0) {
            cf.C = 1;
        }
        fu.d(20);
    }

    public final void u() {
        if (this.cz != -1) {
            this.cz = -1;
            this.cN = null;
            this.bf = this.aY;
            this.bg = this.aZ;
            this.cl = 0;
            this.cm = 0;
        }
    }

    public final void v() {
        o = 1;
        R = this.aY;
        S = this.aZ;
        h = 60;
        X = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean y() {
        boolean bl2;
        boolean bl3 = false;
        if (cn.i == null) {
            return bl3;
        }
        if (cn.i.cu == 2) {
            return true;
        }
        if (cn.i.cu == 1) {
            bl2 = bl3;
            if (cn.i.cO == null) return bl2;
            bl2 = bl3;
            if (cn.g.cO == null) return bl2;
            bl2 = bl3;
            if (cn.i.cO.b != cn.g.cO.b) return bl2;
        }
        bl2 = bl3;
        if (this.b(cn.i)) return bl2;
        return true;
    }
}

