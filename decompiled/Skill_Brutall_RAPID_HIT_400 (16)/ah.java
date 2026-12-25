/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;

public final class ah
extends da {
    private static int N;
    private static int P;
    private static byte[] S;
    public static int a;
    private static int aV;
    private static int aW;
    public static byte b;
    public static ce c;
    public static int d;
    public static int[] e;
    public static int[][] f;
    public static int g;
    public static int h;
    public static eb i;
    public static byte j;
    public static boolean k;
    private boolean A = false;
    private boolean B = false;
    private et C = new et("MsgChat cmdList");
    private bt D = new bt(df.aa, -1, this);
    private bt E = new bt(df.at, 10, this);
    private bt F;
    private bt G;
    private bt H;
    private aw I = new aw();
    private bp J;
    private int K = 0;
    private int L;
    private int M = 0;
    private ex O;
    private int Q = -1;
    private byte[] R = new byte[3];
    private int T = 0;
    private o U = o.j;
    private byte V;
    private int W = 1;
    private short X = 0;
    private long aM = 0L;
    private int aN = 0;
    private int aO;
    private int[][] aP;
    private j[] aQ;
    private int aR;
    private int aS = 0;
    private int aT = 0;
    private byte aU = 0;
    private int aX;
    private int aY;
    private String r;
    private String s = "";
    private String t;
    private int u = 0;
    private int v;
    private int w;
    private int x;
    private int y;
    private byte z;

    static {
        b = 0;
        d = 52;
        N = 0;
        P = 0;
        e = new int[]{50, 50};
        S = null;
        new et("MsgDiaLog vecListEvent");
        j = 0;
        k = false;
    }

    /*
     * Enabled aggressive block sorting
     */
    private void a(int n2) {
        this.y = 0;
        if (this.C.c() > 0) {
            int n3 = this.C.c();
            if (n3 == 1) {
                this.aX = this.n + this.l / 2;
                this.aY = 0;
            } else {
                this.aY = 10;
                this.aX = this.n + this.l / 2 - this.aY / 2 - bt.j / 2;
            }
            for (int i2 = 0; i2 < n3; ++i2) {
                int n4;
                int n5;
                int n6;
                int n7;
                int n8;
                int n9;
                int n10;
                int n11;
                int n12;
                int n13;
                int n14;
                bt bt2 = (bt)this.C.a(i2);
                bt2.g = false;
                if (n3 == 3 && i2 == 2) {
                    n14 = this.n;
                    n13 = this.l / 2;
                    n12 = this.o;
                    n11 = this.m;
                    n10 = bt.k;
                    n9 = (n3 - 1) / 2;
                    n8 = bt.k;
                    n7 = this.M;
                    n6 = i2 / 2;
                    n5 = bt.k;
                    n4 = this.B ? 4 : 0;
                    bt2.a(n14 + n13, (n5 + 5) * n6 + (n12 + n11 - n10 - (n8 + 5) * n9 + 7 - n7) - n4 + n2, null, bt2.a);
                } else {
                    n5 = this.aX;
                    n9 = bt.j;
                    n7 = this.aY;
                    n6 = this.o;
                    n12 = this.m;
                    n10 = bt.k;
                    int n15 = (n3 - 1) / 2;
                    n8 = bt.k;
                    n13 = this.M;
                    n11 = i2 / 2;
                    n14 = bt.k;
                    n4 = this.B ? 4 : 0;
                    bt2.a(n5 + (n9 + n7) * (i2 % 2), (n14 + 5) * n11 + (n6 + n12 - n10 - (n8 + 5) * n15 + 7 - n13) - n4 + n2, null, bt2.a);
                }
                if (i2 != 0) continue;
                bt2.g = true;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    private static void b(int var0) {
        block4: {
            var1_1 = 0;
            if (ah.f[var0][1] != 0) break block4;
            if (bq.I[ah.f[var0][0]] > 0) {
                ah.f[var0][1] = 1;
                bq.p = 1;
lbl6:
                // 4 sources

                while (true) {
                    co.b();
                    return;
                }
            }
            fu.a(df.bl);
            ** GOTO lbl6
        }
        ah.f[var0][1] = 0;
        bq.p = 0;
        var0 = var1_1;
        while (true) {
            if (var0 >= ah.f.length) ** GOTO lbl6
            if (ah.f[var0][1] == 1) {
                bq.p = 1;
                ** continue;
            }
            ++var0;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private static void b(bx bx2, int n2, int n3, int n4, int n5) {
        bx2.a(-14078674);
        bx2.c(n3 - 4, n4 + 1, aV + 2, aW);
        bx2.c(n3 - 4 + 1, n4, aV, 1);
        bx2.c(n3 - 4 + 1, n4 + 1 + aW, aV, 1);
        bx2.a(-13749709);
        bx2.c(n3 - 4 + 1, n4 + 1, aV, aW);
        if (n2 * 100 / n5 > 0) {
            int n6 = n2 * 100 / n5 * aV / 100;
            if (n6 <= 0) {
                n5 = 1;
            } else {
                n5 = n6;
                if (n6 > aV) {
                    n5 = aV;
                }
            }
            bx2.a(-6437568);
            bx2.c(n3 - 4 + 1, n4 + 1, n5, aW);
        }
        o.f.a(bx2, new StringBuffer(String.valueOf(n2)).toString(), n3 + aV / 2, n4, 2, true);
    }

    private void j() {
        cn.g.O();
        this.Y = null;
        this.Z = null;
        this.aa = null;
        this.C.d();
    }

    /*
     * Enabled aggressive block sorting
     */
    private void k() {
        if (bq.N == null) {
            return;
        }
        aj aj2 = (aj)bq.N.b.a(this.x);
        if (aj2.b.compareTo(cn.g.cB) == 0) return;
        et et2 = new et("MsgDiaLog menu");
        et2.a(new bt(df.aX, 9, this));
        et2.a(new bt(df.bM, 14, this));
        if (cn.g.cB.compareTo(bq.N.a) == 0) {
            String string;
            String string2 = string = aj2.b;
            if (string.length() > 8) {
                string2 = new StringBuffer(String.valueOf(string.substring(0, 7))).append("...").toString();
            }
            et2.a(new bt(new StringBuffer(String.valueOf(df.bm)).append(string2).append(" ").append(df.aV).toString(), 6, this));
        }
        fu.p.a(et2, 2, aj2.b, false, null);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void l() {
        if (fu.s != null) {
            fu.s = null;
            return;
        }
        fu.t = null;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final void a() {
        block49: {
            block46: {
                block36: {
                    block48: {
                        block47: {
                            block43: {
                                block44: {
                                    block42: {
                                        block41: {
                                            block32: {
                                                block40: {
                                                    block33: {
                                                        block35: {
                                                            block34: {
                                                                block39: {
                                                                    block30: {
                                                                        block31: {
                                                                            block38: {
                                                                                block37: {
                                                                                    var1_1 = 0;
                                                                                    var2_2 = 0;
                                                                                    if (!this.A) break block37;
                                                                                    ++this.u;
                                                                                    if (this.u <= 1200) break block37;
                                                                                    if (!l.a().b() || fu.a == fu.b || fu.a == fu.d) break block38;
                                                                                    fu.a(df.bY);
                                                                                }
lbl9:
                                                                                // 2 sources

                                                                                while (true) {
                                                                                    if (this.p == 6 || this.p == 14) {
                                                                                        this.J.c();
                                                                                    }
                                                                                    if (!bv.a || bv.b - dx.a() > 0L) ** GOTO lbl32
                                                                                    bv.a = true;
                                                                                    bv.b = dx.a() + 30000L;
                                                                                    if (!fu.a.f()) break block30;
                                                                                    if (!x.g) ** GOTO lbl29
                                                                                    fu.b.c();
                                                                                    if (ak.a("user_pass") == null) break block31;
                                                                                    bs.i();
lbl21:
                                                                                    // 2 sources

                                                                                    while (true) {
                                                                                        fu.o();
                                                                                        q.a().a(bs.g.j(), bs.h.j(), k.a, "0", "0", "0", x.b, cs.u);
                                                                                        ah.k = true;
                                                                                        cn.g.n_();
                                                                                        if (ck.a == null || ds.b == null) {
                                                                                            q.a().g((byte)61);
                                                                                        }
                                                                                        ah.l();
lbl29:
                                                                                        // 5 sources

                                                                                        while (true) {
                                                                                            fu.a(df.bT, new bt(df.aa, 7));
                                                                                            fu.O = dx.a();
lbl32:
                                                                                            // 2 sources

                                                                                            this.d();
                                                                                            this.e();
                                                                                            if (this.p != 2) break block32;
                                                                                            if (bq.N == null) break block33;
                                                                                            if (bq.N.b.c() == ah.a && ah.a != -1) ** GOTO lbl57
                                                                                            ah.a = bq.N.b.c();
                                                                                            this.m = this.K * ah.a + ah.d - 10 + fu.ab;
                                                                                            var2_2 = fu.aa;
                                                                                            var3_6 = fu.ab;
                                                                                            var1_1 = this.m / 2;
                                                                                            if (!fu.B) break block34;
                                                                                            var4_7 = fu.ab;
lbl44:
                                                                                            // 2 sources

                                                                                            while (true) {
                                                                                                this.o = var4_7 + (var2_2 - var3_6 - var1_1);
                                                                                                this.C.d();
                                                                                                var5_3 = new bt(df.aj, 4);
                                                                                                this.F = new bt(df.aV, 8);
                                                                                                if (cn.g.cB.compareTo(bq.N.a) == 0) {
                                                                                                    this.F.a = df.cX;
                                                                                                }
                                                                                                var6_10 = this.D;
                                                                                                if (!fu.B) break block35;
                                                                                                this.C.a(this.F);
                                                                                                this.a(4);
                                                                                                var6_10.a(this.n + this.l - 12, this.o + 10, cf.t, "");
                                                                                                this.C.a(var6_10);
lbl57:
                                                                                                // 3 sources

                                                                                                while (true) {
                                                                                                    if (ah.N > 0) {
                                                                                                        --ah.N;
                                                                                                    }
lbl60:
                                                                                                    // 14 sources

                                                                                                    return;
                                                                                                }
                                                                                                break;
                                                                                            }
                                                                                            break;
                                                                                        }
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                }
                                                                            }
                                                                            var5_3 = new et("MsgDiaLog vec");
                                                                            if (x.g && fu.a != fu.b) {
                                                                                var5_3.a(new bt(df.cM, 0));
                                                                            }
                                                                            var5_3.a(new bt(df.bS, 6));
                                                                            fu.a(df.cl, (et)var5_3);
                                                                            bv.a = true;
                                                                            bv.b = dx.a() + 30000L;
                                                                            ** while (true)
                                                                        }
                                                                        fu.b.c();
                                                                        ah.l();
                                                                        ** GOTO lbl29
                                                                    }
                                                                    if (ak.a("user_pass") == null) break block39;
                                                                    try {
                                                                        bs.i();
                                                                    }
                                                                    catch (Exception var5_5) {
                                                                        ** continue;
                                                                    }
lbl79:
                                                                    // 2 sources

                                                                    while (true) {
                                                                        fu.o();
                                                                        q.a().a(bs.g.j(), bs.h.j(), k.a, "0", "0", "0", x.b, cs.u);
                                                                        ah.k = true;
                                                                        cn.g.n_();
                                                                        if (ck.a == null || ds.b == null) {
                                                                            q.a().g((byte)61);
                                                                        }
                                                                        ah.l();
                                                                        ** GOTO lbl29
                                                                        break;
                                                                    }
                                                                }
                                                                fu.b.c();
                                                                ah.l();
                                                                ** while (true)
                                                            }
                                                            var4_7 = 0;
                                                            ** while (true)
                                                        }
                                                        this.C.a(this.F);
                                                        this.C.a(var5_3);
                                                        this.a(4);
                                                        this.Z = var6_10;
                                                        ** while (true)
                                                    }
                                                    this.C.d();
                                                    var5_3 = this.D;
                                                    if (!fu.B) break block40;
                                                    var5_3.a(this.n + this.l - 6, this.o + 4, cf.t, "");
                                                    this.C.a(var5_3);
                                                    ** GOTO lbl60
                                                }
                                                this.Z = var5_3;
                                                ** GOTO lbl60
                                            }
                                            if (this.p != 3 && this.p != 6 && this.p != 14) break block41;
                                            this.I.a();
                                            ** GOTO lbl60
                                        }
                                        if (this.p != 9) break block42;
                                        if ((fu.ak - this.aM) / 1000L <= 1L) ** GOTO lbl60
                                        this.aM += 1000L;
                                        this.X = (short)(this.X - 1);
                                        if (this.X > 0) ** GOTO lbl60
                                        this.D.a();
                                        ** GOTO lbl60
                                    }
                                    if (this.p != 10) break block43;
                                    ++this.aO;
                                    if (this.aN != 0) break block44;
                                    var4_8 = var2_2;
                                    if (this.aO == 30) {
                                        this.aO = 0;
                                        this.aN = 1;
                                        var4_8 = var2_2;
                                    }
lbl132:
                                    // 6 sources

                                    while (true) {
                                        if (var4_8 >= c.E.c()) ** GOTO lbl60
                                        var5_3 = (dy)c.E.a(var4_8);
                                        var5_3.a();
                                        if (var5_3.y) {
                                            c.E.d(var5_3);
                                        }
                                        ++var4_8;
                                        continue;
                                        break;
                                    }
                                }
                                var4_8 = var2_2;
                                if (this.aN != 1) ** GOTO lbl132
                                if (this.aO != 1) ** GOTO lbl147
                                var4_8 = 0;
                                while (true) {
                                    block45: {
                                        if (var4_8 < this.aP.length - 1) break block45;
lbl147:
                                        // 2 sources

                                        var4_8 = var2_2;
                                        if (this.aO < 16) ** GOTO lbl132
                                        this.aN = 2;
                                        this.aO = 0;
                                        this.C.a(this.D);
                                        this.a(0);
                                        c.a(33, this.aP[this.aP.length - 1][0], this.aP[this.aP.length - 1][1]);
                                        c.a(34, this.aP[this.aP.length - 1][0], this.aP[this.aP.length - 1][1]);
                                        var4_8 = var2_2;
                                        ** continue;
                                    }
                                    c.a(41, this.aP[var4_8][0], this.aP[var4_8][1], this.aP[this.aP.length - 1][0], this.aP[this.aP.length - 1][1], 1);
                                    ++var4_8;
                                }
                            }
                            if (this.p != 11) break block46;
                            ++this.aO;
                            var4_9 = var1_1;
                            if (this.aN != 0) ** GOTO lbl182
                            if (this.aS < 0 || this.aO % 5 != 1) break block47;
                            c.a(34, this.aP[this.aS][0], this.aP[this.aS][1]);
                            if (this.aS >= this.aQ.length - 1) break block48;
                            ++this.aS;
                        }
lbl171:
                        // 2 sources

                        while (true) {
                            var4_9 = var1_1;
                            if (this.aO > 5) {
                                var4_9 = var1_1;
                                if (this.aO % 5 == 1) {
                                    if (this.aU == 0) {
                                        c.a(33, this.aP[this.aT][0], this.aP[this.aT][1]);
                                    }
                                    this.aQ[this.aT].x = 1;
                                    if (this.aT >= this.aQ.length - 1) break block36;
                                    ++this.aT;
                                    var4_9 = var1_1;
                                }
                            }
lbl182:
                            // 7 sources

                            while (true) {
                                if (var4_9 >= c.E.c()) ** GOTO lbl60
                                var5_3 = (dy)c.E.a(var4_9);
                                var5_3.a();
                                if (var5_3.y) {
                                    c.E.d(var5_3);
                                }
                                ++var4_9;
                                continue;
                                break;
                            }
                            break;
                        }
                    }
                    this.aS = -1;
                    ** while (true)
                }
                this.aT = -1;
                this.aS = -1;
                this.aO = 0;
                this.aN = 1;
                this.C.a(this.D);
                this.a(0);
                var4_9 = var1_1;
                ** while (true)
            }
            if (this.p != 12) ** GOTO lbl60
            if (!l.a().b()) break block49;
            if (ah.h >= ah.g && fu.aj % 40 == 20) {
                fu.a(df.fD);
            }
            ** GOTO lbl60
        }
        fu.b(df.cl, new bt(df.bS, -1));
        ** while (true)
        catch (Exception var5_4) {
            ** continue;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public final void a(int n2, int n3) {
        fu.m();
        fu.l();
        switch (n2) {
            case -1: {
                ah.l();
                return;
            }
            case 6: {
                if (bq.N == null) return;
                aj aj2 = (aj)bq.N.b.a(this.x);
                q.a().b((byte)3, aj2.b);
                return;
            }
            case 7: {
                ah.l();
                q.a().b((byte)4, "");
                return;
            }
            case 8: {
                ah.l();
                q.a().b((byte)5, "");
                return;
            }
            case 9: {
                if (bq.N == null) return;
                aj aj3 = (aj)bq.N.b.a(this.x);
                q.a().a((byte)0, aj3.b);
                return;
            }
            case 2: {
                if (bq.N == null) return;
                if (this.x < 0) return;
                if (this.x >= bq.N.b.c()) return;
                aj aj4 = (aj)bq.N.b.a(this.x);
                fu.c(new StringBuffer(String.valueOf(df.bg)).append(aj4.b).append("?").toString(), new bt(df.aY, 0, this));
                return;
            }
            case 3: {
                if (bq.N == null) return;
                if (this.x < 0) return;
                if (this.x >= bq.N.b.c()) return;
                fu.c(df.bh, new bt(df.aY, 1, this));
                return;
            }
            case 10: {
                if (this.O == null) return;
                fu.c(new StringBuffer(String.valueOf(df.aF)).append(this.O.k).toString(), new bt(df.at, 11, this));
                return;
            }
            case 11: {
                if (this.O == null) return;
                q q2 = q.a();
                short s2 = (short)this.O.f;
                n2 = this.O.j ? 0 : 1;
                q2.a(s2, (byte)n2, (byte)2);
                ds.a.a(true);
                if (cn.q.d(9, 0)) return;
                ah.l();
                ah.l();
                return;
            }
            case 12: {
                if (this.s.length() <= 0) return;
                TemMidlet.b(this.s);
                return;
            }
            case 14: {
                if (bq.N == null) return;
                aj aj5 = (aj)bq.N.b.a(this.x);
                fu.g.a(aj5.b, "", "", (byte)0, true);
                fu.h();
                return;
            }
            case 15: {
                fu.g.a(df.aT, "", "", (byte)0, true);
                fu.h();
                return;
            }
            case 16: {
                ev ev2;
                et et2 = new et("MsgChat vec");
                fo fo2 = new fo(bw.V, 0, df.fJ, -1, fo.j);
                fo2.D = i;
                et2.a(fo2);
                fu.x = ev2 = new ev();
                ev2.a = 0;
                fu.x.a(et2);
                fu.x.a(fu.a);
                return;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final void a(bx var1_1) {
        fu.a((bx)var1_1);
        block0 : switch (this.p) lbl-1000:
        // 16 sources

        {
            default: {
                fu.a((bx)var1_1);
                if (this.C == null) ** GOTO lbl9
                var2_2 = 0;
lbl7:
                // 2 sources

                while (true) {
                    if (var2_2 < this.C.c()) break block0;
lbl9:
                    // 3 sources

                    return;
                }
            }
            case 0: {
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, 12);
                var2_2 = 0;
                while (true) {
                    if (var2_2 < this.q.length) ** GOTO lbl19
                    if (this.A) {
                        ah.c.b(this.u % ah.c.c, fu.Z, this.o + 25 + this.q.length * 15, 0, 3, (bx)var1_1);
                    }
                    ** GOTO lbl-1000
lbl19:
                    // 1 sources

                    this.U.a((bx)var1_1, this.q[var2_2], fu.X / 2, this.o + 12 + var2_2 * 15, 2, true);
                    ++var2_2;
                }
            }
            case 1: {
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, true, (byte)0);
                if (!fu.C) ** GOTO lbl37
                fm.c((bx)var1_1, fu.Z - 32, this.o + 11, 64, 14, 2);
                while (true) {
                    o.f.a((bx)var1_1, df.au, fu.Z, this.o + 12, 2, false);
                    o.c.a((bx)var1_1, this.r, this.n + 10, this.o + 27, 0, true);
                    var1_1.d(this.n + 3, this.o + 39, this.l - 6, this.m - 55 - bt.k * this.W);
                    var1_1.a(0, -this.I.b);
                    var2_2 = 0;
lbl32:
                    // 2 sources

                    while (true) {
                        if (var2_2 < this.q.length) ** GOTO lbl43
                        if (fu.B) ** GOTO lbl-1000
                        this.d((bx)var1_1);
                        ** GOTO lbl-1000
                        break;
                    }
                    break;
                }
lbl37:
                // 1 sources

                var2_2 = 0;
                while (true) {
                    if (var2_2 >= 2) ** continue;
                    var1_1.a(fm.aP[2], 0, 0, 32, 14, 0, fu.Z - 32 + (var2_2 << 5), this.o + 11, 0);
                    ++var2_2;
                }
lbl43:
                // 1 sources

                o.i.a((bx)var1_1, this.q[var2_2], this.n + 11, this.o + 27 + (var2_2 + 1) * fu.ac, 0, true);
                ++var2_2;
                ** continue;
            }
            case 2: {
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, df.aT);
                var3_3 = this.o + fu.ab + 3;
                if (bq.N == null) ** GOTO lbl87
                if (!fu.B || ah.N > 0) {
                    var1_1.a(-4873075);
                    var1_1.c(this.n + 9, var3_3 - 2 + this.x * this.K, this.l - 17, this.K - 1);
                }
                if (bq.N == null) ** GOTO lbl57
                var2_2 = 0;
                block23: while (true) {
                    if (var2_2 < bq.N.b.c()) ** GOTO lbl60
lbl57:
                    // 3 sources

                    while (true) {
                        super.a((bx)var1_1);
                        ** GOTO lbl-1000
                        break;
                    }
lbl60:
                    // 1 sources

                    var4_4 = (aj)bq.N.b.a(var2_2);
                    if (var4_4.b.compareTo(bq.N.a) != 0) break;
                    cg.a((bx)var1_1, new StringBuffer(String.valueOf(var4_4.b)).append(" ").append(df.ai).append(var4_4.a).toString(), this.n + 11, var3_3, 0, (byte)7, (byte)0);
lbl63:
                    // 2 sources

                    while (true) {
                        if (var4_4.b.compareTo(cn.g.cB) == 0) {
                            var4_4.g = cn.g.br;
                            var4_4.h = cn.g.bs;
                        }
                        var1_1.a(0);
                        var1_1.c(this.n + 11, var3_3 + 14 - 2, 42, 4);
                        var1_1.a(-8714722);
                        var1_1.c(this.n + 12, var3_3 + 15 - 2, 40, 2);
                        var1_1.a(-579511);
                        var1_1.c(this.n + 12, var3_3 + 15 - 2, var4_4.g * 40 / var4_4.h, 2);
                        var6_6 = var5_5 = "map";
                        if (ck.a != null) {
                            var6_6 = var5_5;
                            if (var4_4.d < ck.a.length) {
                                var6_6 = ck.a[var4_4.d];
                            }
                        }
                        o.j.a((bx)var1_1, new StringBuffer(String.valueOf(var6_6)).append(" - ").append(df.cD).append(var4_4.c + 1).toString(), this.n + 11, var3_3 + 20 - 4, 0, true);
                        var3_3 += this.K;
                        if (var2_2 < bq.N.b.c() - 1) {
                            var1_1.a(cg.aL[4]);
                            var1_1.c(this.n + 12, var3_3 - 3, this.l - 24, 1);
                        }
                        ++var2_2;
                        continue block23;
                        break;
                    }
                    break;
                }
                o.f.a((bx)var1_1, new StringBuffer(String.valueOf(var4_4.b)).append(" ").append(df.ai).append(var4_4.a).toString(), this.n + 11, var3_3, 0, true);
                ** continue;
lbl87:
                // 1 sources

                var5_5 = o.i;
                var6_6 = df.aU;
                var2_2 = this.n;
                var5_5.a((bx)var1_1, (String)var6_6, this.l / 2 + var2_2, var3_3, 2, true);
                ** continue;
            }
            case 4: {
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, df.cJ);
                var3_3 = this.o + this.K + 11;
                var7_7 = this.n;
                if (!fu.B) ** GOTO lbl110
                var2_2 = 10;
lbl98:
                // 2 sources

                while (true) {
                    var7_7 = var7_7 + 30 - var2_2;
                    var1_1.a(fm.bf[0]);
                    var2_2 = 0;
lbl102:
                    // 2 sources

                    while (true) {
                        if (var2_2 < df.gt.length) ** GOTO lbl112
                        o.j.a((bx)var1_1, df.gu[ah.P], var7_7, var3_3, 0, true);
                        if (!fu.B) {
                            var1_1.a(cg.ak, 0, 0, 12, 16, 4, var7_7 - 4 + fu.aj % 3, this.o + this.K + 17 + this.x * this.K, 10);
                        }
                        fu.a((bx)var1_1);
                        this.c((bx)var1_1);
                        ** GOTO lbl-1000
                        break;
                    }
                    break;
                }
lbl110:
                // 1 sources

                var2_2 = 0;
                ** continue;
lbl112:
                // 1 sources

                o.j.a((bx)var1_1, df.gt[var2_2], var7_7, var3_3, 0, true);
                var8_8 = o.i.a(df.gt[0]);
                var1_1.c(var7_7 + var8_8, var3_3 - 3, 35, 18);
                o.j.a((bx)var1_1, new StringBuffer("  ").append(ah.e[var2_2]).append("%").toString(), var7_7 + 3 + var8_8, var3_3, 0, true);
                var3_3 += this.K;
                ++var2_2;
                ** continue;
            }
            case 5: {
                fc.a((bx)var1_1, this.n, this.o, this.l, this.m, this.Q, this.q);
                ** GOTO lbl-1000
            }
            case 6: {
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, this.t);
                var1_1.d(this.n, this.o + fu.ab + 2, this.l, this.m - fu.ab - bt.k - 8);
                var1_1.a(0, -this.J.f);
                var2_2 = 0;
                block28: while (true) {
                    if (var2_2 < this.q.length) ** GOTO lbl132
                    if (!fu.B) {
                        this.d((bx)var1_1);
                    }
                    ** GOTO lbl-1000
lbl132:
                    // 1 sources

                    var6_6 = this.q[var2_2];
                    var3_3 = 0;
                    if (!var6_6.contains("##GRN##")) break;
                    var3_3 = 1;
                    var5_5 = o.o;
                    var6_6 = var6_6.replace("##GRN##", "");
lbl138:
                    // 2 sources

                    while (true) {
                        var7_7 = this.n;
                        var9_9 = this.o;
                        var10_10 = fu.ab;
                        var7_7 = var8_8 = var7_7 + 8;
                        if (var3_3 != 0) {
                            var7_7 = var8_8 + 10;
                        }
                        var5_5.a((bx)var1_1, (String)var6_6, var7_7, var9_9 + var10_10 + 2 + fu.ac * var2_2, 0, true);
                        ++var2_2;
                        continue block28;
                        break;
                    }
                    break;
                }
                var5_5 = o.j;
                ** continue;
            }
            case 7: {
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, df.cJ);
                var3_3 = this.o + this.K + 11;
                var7_7 = this.n;
                if (!fu.B) ** GOTO lbl171
                var2_2 = 10;
lbl156:
                // 2 sources

                while (true) {
                    var7_7 = var7_7 + 30 - var2_2;
                    var1_1.a(fm.bf[3]);
                    var2_2 = 0;
lbl160:
                    // 2 sources

                    while (true) {
                        if (var2_2 < df.gw.length) ** GOTO lbl173
                        if (!fu.B) {
                            var6_6 = cg.ak;
                            var2_2 = fu.aj;
                            var3_3 = this.o;
                            var8_8 = this.K;
                            var1_1.a((aq)var6_6, 0, 0, 12, 16, 4, var2_2 % 3 + (var7_7 - 4), this.x * this.K + (var3_3 + var8_8 + 17), 10);
                        }
                        fu.a((bx)var1_1);
                        this.c((bx)var1_1);
                        ** GOTO lbl-1000
                        break;
                    }
                    break;
                }
lbl171:
                // 1 sources

                var2_2 = 0;
                ** continue;
lbl173:
                // 1 sources

                o.f.a((bx)var1_1, df.gw[var2_2], var7_7, var3_3, 0, true);
                var8_8 = o.f.a(df.gw[var2_2]);
                o.j.a((bx)var1_1, new StringBuffer("< ").append(df.gL[var2_2][this.R[var2_2]]).append(" >").toString(), var7_7 + 3 + var8_8, var3_3, 0, true);
                var3_3 += this.K;
                ++var2_2;
                ** continue;
            }
            case 8: {
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, df.cJ);
                var7_7 = this.o + fu.ab + this.K;
                var3_3 = this.n + this.T / 2;
                if (!fu.B) {
                    var1_1.a(-1054968);
                    var1_1.c(var3_3 - 12 + this.x * this.T, var7_7 - 12, 24, 24);
                }
                var2_2 = 0;
                while (true) {
                    if (var2_2 < ah.b) ** GOTO lbl192
                    fu.a((bx)var1_1);
                    this.c((bx)var1_1);
                    ** GOTO lbl-1000
lbl192:
                    // 1 sources

                    ((ew)y.a.a(ah.f[var2_2][2])).a((bx)var1_1, var3_3, var7_7, 3);
                    if (ah.f[var2_2][1] == 0) {
                        var1_1.a(cg.am, 0, 0, 20, 20, 0, var3_3, var7_7, 3);
                    }
                    var3_3 += this.T;
                    ++var2_2;
                }
            }
            case 9: {
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, 12);
                var2_2 = 0;
                block33: while (true) {
                    if (var2_2 >= this.q.length) ** GOTO lbl-1000
                    if (var2_2 != this.q.length - 1) ** GOTO lbl215
                    var5_5 = this.U;
                    var4_4 = new StringBuffer(String.valueOf(this.q[var2_2])).append(" ");
                    if (this.X <= 0) break;
                    var6_6 = new StringBuffer(String.valueOf(this.X)).toString();
lbl208:
                    // 2 sources

                    while (true) {
                        var5_5.a((bx)var1_1, var4_4.append((String)var6_6).append("'.").toString(), fu.X / 2, this.o + 12 + var2_2 * 15, 2, true);
lbl210:
                        // 2 sources

                        while (true) {
                            ++var2_2;
                            continue block33;
                            break;
                        }
                        break;
                    }
                    break;
                }
                var6_6 = "";
                ** continue;
lbl215:
                // 1 sources

                this.U.a((bx)var1_1, this.q[var2_2], fu.X / 2, this.o + 12 + var2_2 * 15, 2, true);
                ** continue;
            }
            case 10: {
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, this.t);
                if (this.aN >= 2) ** GOTO lbl235
                var2_2 = 0;
                while (true) {
                    if (var2_2 < this.aP.length) ** GOTO lbl232
                    if (this.aN == 0) {
                        // empty if block
                    }
lbl225:
                    // 5 sources

                    while (true) {
                        var2_2 = 0;
                        while (true) {
                            if (var2_2 >= c.E.c()) ** GOTO lbl-1000
                            ((dy)c.E.a(var2_2)).a((bx)var1_1);
                            ++var2_2;
                        }
                        break;
                    }
lbl232:
                    // 1 sources

                    var1_1.a(cg.ap, this.aP[var2_2][0], this.aP[var2_2][1], 3);
                    ++var2_2;
                }
lbl235:
                // 1 sources

                if (this.aN != 2) ** GOTO lbl225
                var2_2 = 0;
                while (true) {
                    if (var2_2 >= this.q.length) {
                        var2_2 = this.aP.length - 1;
                        var1_1.a(cg.ap, this.aP[var2_2][0], this.aP[var2_2][1], 3);
                        ** continue;
                    }
                    o.j.a((bx)var1_1, this.q[var2_2], this.n + 8, this.o + fu.ab + 2 + fu.ac * var2_2, 0, true);
                    ++var2_2;
                }
            }
            case 11: {
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, this.t);
                if (this.q == null) ** GOTO lbl251
                var2_2 = 0;
                block40: while (true) {
                    if (var2_2 < this.q.length) ** GOTO lbl263
lbl251:
                    // 2 sources

                    var2_2 = 0;
lbl252:
                    // 2 sources

                    while (true) {
                        if (var2_2 < this.aP.length) break block40;
                        var2_2 = 0;
lbl255:
                        // 2 sources

                        while (true) {
                            if (var2_2 < this.aQ.length) ** GOTO lbl270
                            var2_2 = 0;
                            while (true) {
                                if (var2_2 >= c.E.c()) ** GOTO lbl-1000
                                ((dy)c.E.a(var2_2)).a((bx)var1_1);
                                ++var2_2;
                            }
                            break;
                        }
                        break;
                    }
lbl263:
                    // 1 sources

                    o.j.a((bx)var1_1, this.q[var2_2], this.n + 8, this.o + fu.ab + 2 + fu.ac * var2_2, 0, true);
                    ++var2_2;
                }
                if (this.aS == -1 || var2_2 <= this.aS) {
                    var1_1.a(cg.ap, this.aP[var2_2][0], this.aP[var2_2][1], 3);
                }
                ++var2_2;
                ** continue;
lbl270:
                // 1 sources

                if (this.aQ[var2_2].x == 0) ** GOTO lbl275
                this.aQ[var2_2].a((bx)var1_1, this.aP[var2_2][0], this.aP[var2_2][1], 21, 1, 0);
                if (this.V != 0) ** GOTO lbl278
                if (this.aQ[var2_2].u == 3) {
                    fm.b(this.aQ[var2_2].N).a((bx)var1_1, this.aQ[var2_2].g, this.aP[var2_2][0], this.aP[var2_2][1] + 14, 2, true);
                }
lbl275:
                // 6 sources

                while (true) {
                    ++var2_2;
                    ** continue;
                    break;
                }
lbl278:
                // 1 sources

                if (var2_2 != 1) ** GOTO lbl275
                fm.b(this.aQ[var2_2].N).a((bx)var1_1, this.aQ[var2_2].g, this.aP[var2_2][0], this.aP[var2_2][1] + 14, 2, true);
                ** continue;
            }
            case 12: {
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, this.t);
                var2_2 = 0;
                while (true) {
                    if (var2_2 < this.q.length) ** GOTO lbl308
                    var8_8 = this.n + this.l / 2 - ah.aV / 2;
                    var10_10 = ah.aW - 10;
                    var7_7 = this.o + this.m - var10_10 - 25 - 5;
                    var1_1.a(2698542);
                    var1_1.c(var8_8 - 4, var7_7 + 15, ah.aV + 2, var10_10);
                    var1_1.c(var8_8 - 4 + 1, var7_7 + 14, ah.aV, 1);
                    var1_1.c(var8_8 - 4 + 1, var7_7 + 15 + var10_10, ah.aV, 1);
                    var1_1.a(0x2E3233);
                    var1_1.c(var8_8 - 4 + 1, var7_7 + 15, ah.aV, var10_10);
                    if (ah.g <= 0 || ah.h <= 0) ** GOTO lbl302
                    var3_3 = ah.h * ah.aV / ah.g;
                    if (var3_3 > 0) break;
                    var2_2 = 1;
lbl299:
                    // 3 sources

                    while (true) {
                        var1_1.a(-6437568);
                        var1_1.c(var8_8 - 4 + 1, var7_7 + 15, var2_2, var10_10);
lbl302:
                        // 2 sources

                        var2_2 = ah.h * 100 / ah.g;
                        var5_5 = o.f;
                        var6_6 = new StringBuffer(String.valueOf(var2_2)).append("%").toString();
                        var2_2 = this.n;
                        var5_5.a((bx)var1_1, (String)var6_6, this.l / 2 + var2_2, var7_7, 2, true);
                        ** GOTO lbl-1000
                        break;
                    }
lbl308:
                    // 1 sources

                    o.j.a((bx)var1_1, this.q[var2_2], this.n + 8, this.o + fu.ab + 4 + fu.ac * var2_2, 0, true);
                    ++var2_2;
                }
                var2_2 = var3_3;
                if (var3_3 <= ah.aV) ** GOTO lbl299
                var2_2 = ah.aV;
                ** continue;
            }
            case 13: {
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, df.fG);
                var3_3 = this.o;
                var7_7 = this.K;
                var8_8 = this.n;
                if (!fu.B) ** GOTO lbl335
                var2_2 = 10;
lbl322:
                // 2 sources

                while (true) {
                    var2_2 = var8_8 + 30 - var2_2;
                    var1_1.a(fm.bf[3]);
                    if (df.gz.length < 0) ** GOTO lbl337
                    if (!fu.B) {
                        var6_6 = cg.ak;
                        var3_3 = fu.aj;
                        var8_8 = this.o;
                        var7_7 = this.K;
                        var1_1.a((aq)var6_6, 0, 0, 12, 16, 4, var3_3 % 3 + (var2_2 - 4), this.x * this.K + (var8_8 + var7_7 + 17), 10);
                    }
                    fu.a((bx)var1_1);
                    this.c((bx)var1_1);
                    ** GOTO lbl-1000
                    break;
                }
lbl335:
                // 1 sources

                var2_2 = 0;
                ** continue;
lbl337:
                // 1 sources

                o.f.a((bx)var1_1, df.gz[0], var2_2, var3_3 + var7_7 + 11, 0, true);
                o.f.a(df.gz[0]);
                var1_1 = o.j;
                new StringBuffer("< ");
                throw new NullPointerException();
            }
            case 14: {
                if (ah.i == null) ** continue;
                cg.a((bx)var1_1, this.n, this.o, this.l, this.m, this.t);
                var2_2 = this.o + (this.K << 1);
                var8_8 = this.n + 10;
                var1_1.d(this.n, this.o + fu.ab + 2, this.l, this.m - fu.ab - bt.k - 8);
                var1_1.a(0, -this.J.f);
                ah.i.b((bx)var1_1, var8_8 + fm.aM / 2, fm.aM / 2 + var2_2 + fm.aM / 4, fm.aM / 2, 1);
                o.j.a((bx)var1_1, new StringBuffer(String.valueOf(df.ad)).append(ah.i.S).append(" + ").append(ah.i.ap / 10).append(",").append(ah.i.ap % 10).append("%").toString(), var8_8 + 40, var2_2, 0, true);
                var3_3 = var2_2 + fu.ac;
                var7_7 = ah.i.aq / 24;
                var2_2 = ah.i.aq;
                o.j.a((bx)var1_1, new StringBuffer(String.valueOf(df.fI)).append(var7_7).append("d ").append(var2_2 % 24).append("h").toString(), var8_8 + 40, var3_3, 0, true);
                var2_2 = var3_3 + fu.ac;
                fm.a(bw.e[ah.i.au.a]).a((bx)var1_1, new StringBuffer(String.valueOf(bw.d[ah.i.au.a])).append(": ").append(ah.i.au.b).append("-").append(ah.i.au.c).toString(), var8_8 + 40, var2_2, 0, true);
                o.j.a((bx)var1_1, df.fJ, var8_8 + 8, var2_2 += this.K, 0, true);
                ah.b((bx)var1_1, ah.i.ar, var8_8 + 65, var2_2 + 1, ah.i.as);
                var2_2 += this.K;
                var3_3 = 0;
                block48: while (true) {
                    if (var3_3 < df.gB.length) ** GOTO lbl372
                    var3_3 = 0;
                    var7_7 = var2_2;
lbl367:
                    // 2 sources

                    while (true) {
                        if (var3_3 < ah.i.j.length) break block48;
                        fu.a((bx)var1_1);
                        this.c((bx)var1_1);
                        ** GOTO lbl-1000
                        break;
                    }
lbl372:
                    // 1 sources

                    o.j.a((bx)var1_1, df.gB[var3_3], var8_8 + 8, var2_2, 0, true);
                    ah.b((bx)var1_1, ah.i.av[var3_3], var8_8 + 65, var2_2 + 1, ah.i.at);
                    var2_2 += this.K;
                    ++var3_3;
                }
                var2_2 = var7_7;
                if (ah.i.j[var3_3].a > 6) {
                    var6_6 = new StringBuffer(String.valueOf(bw.d[ah.i.j[var3_3].a])).append(": ").append(bw.a((int)bw.f[ah.i.j[var3_3].a], ah.i.j[var3_3].b)).toString();
                    fm.a(bw.e[ah.i.j[var3_3].a]).a((bx)var1_1, (String)var6_6, var8_8 + 8, var7_7, 0, true);
                    var2_2 = var7_7 + this.K;
                }
                ++var3_3;
                var7_7 = var2_2;
                ** continue;
            }
        }
        var6_6 = (bt)this.C.a(var2_2);
        var6_6.a((bx)var1_1, var6_6.h, var6_6.i);
        ++var2_2;
        ** while (true)
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(eb eb2, byte by2) {
        if (by2 != -1) {
            j = by2;
        }
        i = eb2;
        this.t = eb2.g;
        this.K = fu.ac;
        this.j();
        this.A = false;
        this.B = false;
        this.p = 14;
        this.l = fu.X - 30;
        aW = 8;
        if (this.l > 200) {
            this.l = 200;
        }
        aV = this.l / 2;
        this.H = new bt(df.fJ, 16, this);
        this.C = new et("MsgDiaLog cmdList");
        this.C.a(this.H);
        int n2 = (eb2.k.length + 7) * fu.ac + d + 10;
        if (n2 > fu.Y - (fu.ab << 1)) {
            this.m = fu.Y - (fu.ab << 1);
            this.n = fu.Z - this.l / 2;
            this.o = fu.aa - this.m / 2;
            this.J = new bp(this.n, this.o, this.l, this.m, 0, 0, n2 - this.m);
        } else {
            this.m = n2;
            this.n = fu.Z - this.l / 2;
            this.o = fu.aa - this.m / 2;
            this.J = new bp(this.n, this.o, this.l, this.m, 0, 0, 0);
        }
        if (fu.B) {
            this.a(4);
        }
        this.C.a(this.D);
        if (fu.B) {
            this.D.a(this.n + this.l - 12, this.o + 10, cf.t, "");
            return;
        }
        this.a(0);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(ex ex2) {
        this.j();
        this.M = 2;
        this.r = ex2.k;
        this.O = ex2;
        this.B = true;
        o.f.a(this.r);
        this.A = false;
        this.p = 1;
        this.W = 2;
        this.l = fu.X / 5 << 2;
        if (this.l > 200) {
            this.l = 200;
        }
        bt bt2 = new bt(df.aq, 3);
        this.C.a(bt2);
        this.C.a(this.E);
        this.C.a(this.D);
        if (!fu.B) {
            this.Z = new bt(df.ag, -1, this);
        }
        this.q = o.j.a(ex2.n, this.l - 20);
        int n2 = fu.ac;
        int n3 = this.q.length;
        int n4 = d;
        int n5 = this.C.c() > 2 ? bt.k + 5 : 0;
        this.m = n5 + (n2 * (n3 + 1) + n4 + 15);
        if (!fu.B && this.m > fu.Y * 6 / 7) {
            this.m = fu.Y * 6 / 7;
        }
        this.I.a(0, fu.ac * (this.q.length + 1) + 45 - this.m + bt.k * this.W, 0, 0);
        this.n = fu.Z - this.l / 2;
        this.o = fu.aa - this.m / 2;
        this.a(4);
    }

    public final void a(String string, bt bt2) {
        this.j();
        this.A = true;
        this.B = false;
        this.p = 0;
        this.l = fu.X - 30;
        if (this.l > 200) {
            this.l = 200;
        }
        this.C = new et("MsgChat cmdList7");
        this.L = 0;
        if (bt2 != null) {
            this.C.a(bt2);
            this.L = bt.k;
        }
        this.q = this.U.a(string, this.l - 20);
        this.m = this.q.length * 15 + d + this.L;
        this.n = fu.Z - this.l / 2;
        this.o = fu.Y - (fu.ab << 1) - this.m - 5;
        this.a(0);
    }

    public final void a(String string, bt bt2, int n2, int n3, int n4, int n5) {
        this.j();
        if (bt2 == null) {
            fu.s = null;
        }
        this.A = false;
        this.B = false;
        this.p = 5;
        this.l = n5;
        this.G = bt2;
        this.C = new et("MsgChat cmdlist");
        this.G.a(fu.Z, fu.Y - bt.k / 2, null, this.G.a);
        this.C.a(this.G);
        this.q = o.j.a(string, this.l - 4);
        this.m = fu.ac * this.q.length;
        this.n = n2;
        this.o = n3;
        if (n4 == 5 || n4 == 3 || n4 == 4 || n4 == 6) {
            this.o += this.m;
        }
        if (n4 == 8) {
            this.n -= this.l;
        }
        this.Q = n4;
    }

    public final void a(String string, bt bt2, boolean bl2) {
        int n2;
        this.j();
        if (bt2 == null) {
            fu.s = null;
        }
        this.A = false;
        this.B = false;
        this.p = 0;
        this.l = fu.X - 30;
        if (this.l > 200) {
            this.l = 200;
        }
        this.C = new et("MsgChat cmdlist2");
        this.C.a(bt2);
        if (!bl2) {
            this.C.a(this.D);
        }
        if (this.l < bt.j * (n2 = this.C.c()) + (n2 - 1) * 10 + 10) {
            this.l = n2 * bt.j + (n2 - 1) * 10 + 10;
        }
        if (this.l > fu.X) {
            this.l = fu.X;
        }
        this.q = this.U.a(string, this.l - 20);
        this.m = this.q.length * 15 + d;
        this.n = fu.Z - this.l / 2;
        this.o = fu.Y - (fu.ab << 1) - this.m - 5;
        this.a(0);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(String string, bt bt2, boolean bl2, String string2) {
        int n2;
        int n3 = 0;
        this.j();
        this.t = string2;
        this.A = false;
        this.B = false;
        this.p = 6;
        this.l = fu.X - 30;
        if (this.l > 200) {
            this.l = 200;
        }
        this.C = new et("MsgChat cmdlist4");
        this.C.a(bt2);
        if (!fu.B) {
            new bt(df.ag, -1, this);
            this.Z = bt2;
        }
        if (this.l < bt.j * (n2 = this.C.c()) + (n2 - 1) * 10 + 10) {
            this.l = n2 * bt.j + (n2 - 1) * 10 + 10;
        }
        if (this.l > fu.X) {
            this.l = fu.X;
        }
        this.q = o.j.a(string, this.l - 20);
        this.m = fu.ac * (this.q.length + 1) + bt.k + 20;
        if (this.m > fu.Y - fu.ab) {
            this.m = fu.Y - fu.ab;
            this.n = fu.Z - this.l / 2;
            this.o = fu.aa - this.m / 2;
            this.J = new bp(this.n, this.o, this.l, this.m, 0, 0, fu.ac * (this.q.length + 1) + bt.k + 20 - this.m);
        } else {
            this.n = fu.Z - this.l / 2;
            this.o = fu.aa - this.m / 2;
            this.J = new bp(this.n, this.o, this.l, this.m, 0, 0, 0);
        }
        if (fu.B) {
            n3 = 4;
        }
        this.a(n3);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(String string, et et2) {
        this.j();
        if (et2 == null || et2.c() <= 0) {
            fu.s = null;
        }
        this.A = false;
        this.B = false;
        this.p = 0;
        this.C = et2;
        this.l = fu.X - 30;
        if (this.l > 200) {
            this.l = 200;
        }
        int n2 = this.C.c();
        if (this.l < bt.j * 2 + 10) {
            this.l = bt.j * 2 + 10;
        }
        if (this.l > fu.X) {
            this.l = fu.X;
        }
        int n3 = this.C.c() > 2 ? bt.k : 0;
        this.q = this.U.a(string, this.l - 20);
        this.m = n3 + (this.q.length * 15 + d);
        this.n = fu.Z - this.l / 2;
        int n4 = fu.Y;
        int n5 = fu.ab;
        int n6 = this.m;
        n3 = n2 > 2 ? bt.k + 5 : 0;
        this.o = n3 + (n4 - (n5 << 1) - n6 - 5);
        this.a(0);
    }

    public final void a(String string, String object) {
        this.j();
        this.s = object;
        this.A = false;
        this.B = false;
        this.p = 0;
        this.l = fu.X - 30;
        if (this.l > 200) {
            this.l = 200;
        }
        this.C = new et("MsgChat cmdlist3");
        object = new bt(df.gb, 12, this);
        this.C.a(object);
        this.C.a(this.D);
        int n2 = this.C.c();
        if (this.l < bt.j * n2 + (n2 - 1) * 10 + 10) {
            this.l = n2 * bt.j + (n2 - 1) * 10 + 10;
        }
        if (this.l > fu.X) {
            this.l = fu.X;
        }
        this.q = this.U.a(string, this.l - 20);
        this.m = this.q.length * 15 + d;
        this.n = fu.Z - this.l / 2;
        this.o = fu.Y - (fu.ab << 1) - this.m - 5;
        this.a(0);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(String string, String string2, int n2, int n3, byte by2) {
        this.j();
        this.M = 2;
        this.v = n2;
        this.w = n3;
        this.z = by2;
        this.B = true;
        bt bt2 = new bt(df.ar, 2);
        if (n3 == 1) {
            bt2.a = df.as;
            this.C.a(bt2);
        } else {
            this.C.a(bt2);
            bt2 = new bt(df.aa, 1);
            if (by2 == 1) {
                this.C.a(bt2);
            }
        }
        this.r = string2;
        o.f.a(string2);
        this.A = false;
        this.p = 1;
        this.W = 1;
        this.l = fu.X / 5 << 2;
        if (this.l > 200) {
            this.l = 200;
        }
        this.q = o.j.a(string, this.l - 20);
        int n4 = fu.ac;
        int n5 = this.q.length;
        n3 = d;
        n2 = this.C.c() > 2 ? bt.k + 5 : 0;
        this.m = n2 + (n4 * (n5 + 1) + n3 + 20);
        if (this.m > fu.Y / 2 + 10) {
            this.m = fu.Y / 2 + 10;
        }
        this.I.a(0, fu.ac * (this.q.length + 1) + 30 - this.m, 0, 0);
        this.n = fu.Z - this.l / 2;
        this.o = fu.aa - fu.ab - this.m / 2;
        this.a(0);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(String string, j[] jArray, String string2, byte by2, byte by3) {
        c.E.d();
        this.j();
        this.A = false;
        this.B = false;
        this.V = by3;
        this.aU = by2;
        this.t = string;
        this.aQ = jArray;
        this.aN = 0;
        this.aO = 0;
        this.aS = 0;
        this.aT = 0;
        this.p = 11;
        this.l = fu.X - 30;
        if (this.l > 240) {
            this.l = 240;
        }
        this.q = string2 != null ? this.U.a(string2, this.l - 20) : null;
        this.C = new et("MsgDiaLog cmdList3");
        this.m = d + 60;
        if (this.q != null) {
            this.m += this.q.length * fu.ac;
        }
        this.n = fu.Z - this.l / 2;
        this.o = fu.aa - this.m / 2;
        this.aR = 55;
        if (this.aR * (jArray.length - 1) > this.l - 30) {
            this.aR = 30;
        }
        int n2 = jArray.length % 2 == 0 ? this.aR / 2 : 0;
        int n3 = (jArray.length - 1) / 2;
        int n4 = this.aR;
        int n5 = this.aQ.length;
        this.aP = new int[n5][2];
        n5 = 0;
        while (n5 < this.aP.length) {
            this.aP[n5][0] = this.n + this.l / 2 - (n3 * n4 + n2) + this.aR * n5;
            this.aP[n5][1] = this.o + this.m - fu.ab - 45;
            ++n5;
        }
        return;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b() {
        this.j();
        N = 0;
        this.A = false;
        this.B = true;
        this.p = 2;
        this.K = fu.ab + 5;
        this.l = fu.X / 4 * 3;
        if (this.l > 180) {
            this.l = 180;
        }
        a = bq.N != null ? bq.N.b.c() : 0;
        this.m = this.K * a + d - 10 + fu.ab;
        bt bt2 = new bt(df.aj, 4);
        this.F = new bt(df.cX, 8);
        this.n = fu.Z - this.l / 2;
        int n2 = fu.aa;
        int n3 = fu.ab;
        int n4 = this.m / 2;
        int n5 = fu.B ? fu.ab : 0;
        this.o = n5 + (n2 - n3 - n4);
        bt bt3 = this.D;
        if (fu.B) {
            this.C.a(this.F);
            this.a(4);
            bt3.a(this.n + this.l - 12, this.o + 10, cf.t, "");
            this.C.a(bt3);
            return;
        }
        this.C.a(this.F);
        this.C.a(bt2);
        this.a(0);
        this.Z = bt3;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    public final void b(int var1_1, int var2_2) {
        var3_3 = true;
        fu.m();
        fu.l();
        switch (var1_1) lbl-1000:
        // 5 sources

        {
            default: {
                ah.l();
lbl7:
                // 14 sources

                return;
            }
            case -1: 
            case 7: {
                ah.l();
                bv.b = 0L;
                bv.a = false;
                bv.c = false;
                ah.k = false;
                ** GOTO lbl7
            }
            case 6: {
                cn.g.n_();
                fu.b.c();
                ah.l();
                bv.b = 0L;
                bv.a = false;
                bv.c = false;
                ah.k = false;
                ** GOTO lbl7
            }
            case 0: {
                if (fu.a == fu.b || fu.a == fu.d) ** GOTO lbl49
                if (!x.g) ** GOTO lbl39
                fu.b.c();
                if (ak.a("user_pass") == null) ** GOTO lbl45
                bs.i();
lbl32:
                // 2 sources

                while (true) {
                    fu.o();
                    q.a().a(bs.g.j(), bs.h.j(), k.a, "0", "0", "0", x.b, cs.u);
                    cn.g.n_();
                    if (ck.a == null || ds.b == null) {
                        q.a().g((byte)61);
                    }
                    ah.l();
lbl39:
                    // 3 sources

                    while (true) {
                        bv.b = 0L;
                        bv.a = false;
                        bv.c = false;
                        ah.k = false;
                        ** GOTO lbl7
                        break;
                    }
                    break;
                }
lbl45:
                // 1 sources

                fu.b.c();
lbl46:
                // 3 sources

                while (true) {
                    ah.l();
                    ** continue;
                    break;
                }
lbl49:
                // 1 sources

                if (fu.a == fu.b) ** GOTO lbl46
                fu.b.c();
                ** continue;
            }
            case 2: {
                q.a().a((short)this.v, this.z, (byte)this.w);
                ** GOTO lbl-1000
            }
            case 1: {
                ah.l();
                ** GOTO lbl7
            }
            case 3: {
                fu.e.a(fu.c);
                ** GOTO lbl-1000
            }
            case 4: {
                this.k();
                ** GOTO lbl7
            }
            case 5: {
                bq.l = true;
                bq.w[bq.d][4].b = ao.d;
                bq.w[bq.d][3].b = ao.d;
                if (ah.P != 0) ** GOTO lbl79
                var4_4 = false;
lbl70:
                // 2 sources

                while (true) {
                    j.a((byte)1, var4_4);
                    var4_4 = var3_3;
                    if (ah.P == 0) {
                        var4_4 = false;
                    }
                    j.a((byte)0, var4_4);
                    co.b();
                    y.f();
                    ** GOTO lbl-1000
                    break;
                }
lbl79:
                // 1 sources

                var4_4 = true;
                ** continue;
            }
            case 8: {
                if (bq.N == null) ** GOTO lbl7
                if (cn.g.cB.compareTo(bq.N.a) != 0) ** GOTO lbl98
                if (bq.N != null) {
                    var5_5 = (aj)bq.N.b.a(this.x);
                    var6_8 = new et("MsgChat menu2");
                    if (var5_5.b.compareTo(cn.g.cB) != 0) {
                        var7_9 = var5_5.b;
                        var5_5 = var7_9;
                        if (var7_9.length() > 8) {
                            var5_5 = new StringBuffer(String.valueOf(var7_9.substring(0, 7))).append("...").toString();
                        }
                        var6_8.a(new bt(new StringBuffer(String.valueOf(df.bm)).append(" ").append((String)var5_5).append(" ").append(df.aV).toString(), 6, this));
                    }
                    var6_8.a(new bt(df.aV, 8, this));
                    var6_8.a(new bt(df.aW, 7, this));
                    var6_8.a(new bt(df.fj, 15, this));
                    fu.p.a(var6_8, 2, df.cX, false, null);
                }
                ** GOTO lbl7
lbl98:
                // 1 sources

                var5_6 = new et("MsgChat menu");
                var5_6.a(new bt(df.aV, 8, this));
                var5_6.a(new bt(df.fj, 15, this));
                fu.p.a(var5_6, 2, df.cX, false, null);
                ** GOTO lbl7
            }
            case 9: {
                var1_1 = -1;
                if (this.R[0] < (byte)(df.gL[0].length - 1)) {
                    var1_1 = this.R[0];
                }
                bq.q = new be((byte)var1_1, this.R[1], this.R[2]);
                co.b();
                ** GOTO lbl-1000
            }
            case 10: {
                if (this.x < 0 || this.x >= ah.b) ** GOTO lbl7
                ah.b(this.x);
                ** GOTO lbl7
            }
            case 11: {
                ah.l();
                ** GOTO lbl7
            }
            case 15: {
                ah.l();
                q.a().k((byte)var1_1);
                ** GOTO lbl7
            }
            case 16: 
        }
        ah.l();
        cn.g.N();
        l.a().c();
        fu.b.c();
        cn.g = new bq(0, 0, "unname", 0, 0);
        x.h = false;
        x.i = false;
        ** while (true)
        catch (Exception var5_7) {
            ** continue;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void c() {
        this.j();
        N = 0;
        this.A = false;
        this.B = false;
        this.p = 4;
        this.K = fu.ab;
        this.l = fu.X;
        if (this.l > 220) {
            this.l = 220;
        }
        this.m = this.K * 3 + d + fu.ab - 5;
        if (!fu.B) {
            this.m -= bt.k;
        }
        bt bt2 = new bt("Ok", 5);
        this.n = fu.Z - this.l / 2;
        this.o = fu.aa - fu.ab - this.m / 2;
        bt bt3 = this.D;
        if (fu.B) {
            bt3.a(this.n + this.l - 12, this.o + 10, cf.t, "");
            this.C.a(bt3);
            bt2.a(this.n + this.l / 2, this.o + this.m - bt.k + 7 - this.M, null, bt2.a);
            this.C.a(bt2);
            return;
        }
        this.Z = bt3;
        this.Y = bt2;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public final void d() {
        int n2;
        Object object;
        block65: {
            block71: {
                block70: {
                    block69: {
                        block68: {
                            block67: {
                                block66: {
                                    if (this.p != 1) break block66;
                                    this.I.a();
                                    if (fu.am[2]) {
                                        object = this.I;
                                        ((aw)object).d -= fu.ac;
                                        if (this.I.d < 0) {
                                            this.I.d = 0;
                                        }
                                        fu.d(2);
                                        break block65;
                                    } else if (fu.am[8]) {
                                        object = this.I;
                                        ((aw)object).d += fu.ac;
                                        if (this.I.d > this.I.f) {
                                            this.I.d = this.I.f;
                                        }
                                        fu.d(8);
                                    }
                                    break block65;
                                }
                                if (this.p != 2) break block67;
                                if (bq.N != null) {
                                    if (fu.am[2]) {
                                        --this.x;
                                        fu.d(2);
                                    } else if (fu.am[8]) {
                                        ++this.x;
                                        fu.d(8);
                                    }
                                    this.x = cg.a(this.x, bq.N.b.c() - 1, true);
                                    break block65;
                                } else {
                                    this.Y = null;
                                }
                                break block65;
                            }
                            if (this.p != 6 && this.p != 14) break block68;
                            if (fu.am[2]) {
                                object = this.J;
                                ((bp)object).e -= fu.ac;
                                fu.d(2);
                            } else if (fu.am[8]) {
                                object = this.J;
                                ((bp)object).e += fu.ac;
                                fu.d(8);
                            }
                            if (this.J.e > this.J.g) {
                                this.J.e = this.J.g;
                            }
                            if (this.J.e < 0) {
                                this.J.e = 0;
                            }
                            break block65;
                        }
                        if (this.p != 4) break block69;
                        if (fu.am[2]) {
                            --this.x;
                            fu.d(2);
                        } else if (fu.am[8]) {
                            ++this.x;
                            fu.d(8);
                        }
                        this.x = cg.a(this.x, 2, true);
                        if (fu.am[4]) {
                            switch (this.x) {
                                case 0: {
                                    if (e[0] <= 10) break;
                                    object = e;
                                    object[0] = object[0] - 10;
                                    break;
                                }
                                case 1: {
                                    if (e[1] <= 10) break;
                                    object = e;
                                    object[1] = object[1] - 10;
                                    break;
                                }
                                case 2: {
                                    if (P != 1) break;
                                    P = 0;
                                    break;
                                }
                            }
                            fu.d(4);
                            break block65;
                        } else if (fu.am[6]) {
                            switch (this.x) {
                                case 0: {
                                    if (e[0] >= 90) break;
                                    object = e;
                                    object[0] = object[0] + 10;
                                    break;
                                }
                                case 1: {
                                    if (e[1] >= 90) break;
                                    object = e;
                                    object[1] = object[1] + 10;
                                    break;
                                }
                                case 2: {
                                    if (P != 0) break;
                                    P = 1;
                                    break;
                                }
                            }
                            fu.d(6);
                        }
                        break block65;
                    }
                    if (this.p != 7) break block70;
                    if (fu.am[2]) {
                        --this.x;
                        fu.d(2);
                    } else if (fu.am[8]) {
                        ++this.x;
                        fu.d(8);
                    }
                    this.x = cg.a(this.x, 2, true);
                    if (fu.am[4]) {
                        if (this.R[this.x] == 0) {
                            this.R[this.x] = (byte)(df.gL[this.x].length - 1);
                        } else {
                            object = this.R;
                            n2 = this.x;
                            object[n2] = (byte)(object[n2] - true);
                        }
                        fu.d(4);
                        break block65;
                    } else if (fu.am[6]) {
                        if (this.R[this.x] == (byte)(df.gL[this.x].length - 1)) {
                            this.R[this.x] = 0;
                        } else {
                            object = this.R;
                            n2 = this.x;
                            object[n2] = (byte)(object[n2] + true);
                        }
                        fu.d(6);
                    }
                    break block65;
                }
                if (this.p != 13) break block71;
                if (fu.am[2]) {
                    --this.x;
                    fu.d(2);
                } else if (fu.am[8]) {
                    ++this.x;
                    fu.d(8);
                }
                this.x = cg.a(this.x, 1, true);
                if (fu.am[4]) {
                    if (this.R[this.x] == 0) {
                        this.R[this.x] = 1;
                    } else {
                        object = this.R;
                        n2 = this.x;
                        object[n2] = (byte)(object[n2] - true);
                    }
                    fu.d(4);
                    break block65;
                } else if (fu.am[6]) {
                    if (this.R[this.x] == 1) {
                        this.R[this.x] = 0;
                    } else {
                        object = this.R;
                        n2 = this.x;
                        object[n2] = (byte)(object[n2] + true);
                    }
                    fu.d(6);
                }
                break block65;
            }
            if (this.p == 8) {
                if (fu.am[4]) {
                    --this.x;
                    fu.d(4);
                } else if (fu.am[6]) {
                    ++this.x;
                    fu.d(6);
                }
                this.x = cg.a(this.x, b - 1, true);
            }
        }
        if (this.C != null) {
            int n3 = this.C.c();
            if (!fu.B && n3 > 0) {
                n2 = this.y--;
                if (fu.am[4]) {
                    fu.d(4);
                } else if (fu.am[6]) {
                    ++this.y;
                    fu.d(6);
                }
                this.y = cg.a(this.y, n3 - 1, false);
                if (this.w == 2 && (bt)this.C.a(this.y) == this.D) {
                    this.y = 0;
                }
                if (n2 != this.y) {
                    for (n2 = 0; n2 < n3; ++n2) {
                        object = (bt)this.C.a(n2);
                        ((bt)object).g = n2 == this.y;
                    }
                }
            }
        }
        if (fu.am[5]) {
            fu.d(5);
            if (this.C != null && this.y < this.C.c()) {
                ((bt)this.C.a(this.y)).a();
            }
        }
        super.d();
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    public final void e() {
        block14: {
            block32: {
                block31: {
                    block30: {
                        block24: {
                            block29: {
                                block27: {
                                    block28: {
                                        block25: {
                                            block26: {
                                                block18: {
                                                    block16: {
                                                        block23: {
                                                            block21: {
                                                                block22: {
                                                                    block20: {
                                                                        block15: {
                                                                            block19: {
                                                                                block17: {
                                                                                    var1_1 = 10;
                                                                                    if (this.p != 2) break block17;
                                                                                    if (bq.N != null && fu.b(this.n, this.o + fu.ab, this.l, this.m - fu.ab) && (var2_2 = (fu.ag - (this.o + fu.ab)) / this.K) >= 0 && var2_2 <= bq.N.b.c() - 1) {
                                                                                        this.x = var2_2;
                                                                                        this.x = cg.a(this.x, bq.N.b.c() - 1, false);
                                                                                        ah.N = 3;
                                                                                        this.k();
                                                                                        fu.T = false;
                                                                                    }
lbl9:
                                                                                    // 17 sources

                                                                                    while (true) {
                                                                                        if (this.C == null) ** GOTO lbl14
                                                                                        var2_2 = 0;
lbl12:
                                                                                        // 2 sources

                                                                                        while (true) {
                                                                                            if (var2_2 < this.C.c()) break block14;
lbl14:
                                                                                            // 2 sources

                                                                                            return;
                                                                                        }
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                if (this.p != 4) break block18;
                                                                                var3_3 = this.o + this.K + 11;
                                                                                var4_4 = this.n;
                                                                                if (!fu.B) break block19;
                                                                                var2_2 = 10;
lbl21:
                                                                                // 2 sources

                                                                                while (fu.b(var2_2 = var4_4 + 30 - var2_2 + o.i.a(df.gt[0]), var3_3 - 5, 40, 20)) {
                                                                                    if (ah.e[0] >= 90) break block15;
                                                                                    var5_5 /* !! */  = (byte[])ah.e;
                                                                                    var5_5 /* !! */ [0] = var5_5 /* !! */ [0] + 10;
lbl25:
                                                                                    // 2 sources

                                                                                    while (true) {
                                                                                        fu.T = false;
                                                                                        ** GOTO lbl9
                                                                                        break;
                                                                                    }
                                                                                }
                                                                                break block20;
                                                                            }
                                                                            var2_2 = 0;
                                                                            ** GOTO lbl21
                                                                        }
                                                                        ah.e[0] = 10;
                                                                        ** while (true)
                                                                    }
                                                                    if (!fu.b(var2_2, this.K + var3_3 - 5, 40, 20)) break block21;
                                                                    if (ah.e[1] >= 90) break block22;
                                                                    var5_5 /* !! */  = (byte[])ah.e;
                                                                    var5_5 /* !! */ [1] = var5_5 /* !! */ [1] + 10;
lbl40:
                                                                    // 2 sources

                                                                    while (true) {
                                                                        fu.T = false;
                                                                        ** GOTO lbl9
                                                                        break;
                                                                    }
                                                                }
                                                                ah.e[1] = 10;
                                                                ** while (true)
                                                            }
                                                            var4_4 = this.n;
                                                            if (!fu.B) break block23;
                                                            var2_2 = var1_1;
lbl50:
                                                            // 2 sources

                                                            while (true) {
                                                                if (!fu.b(var4_4 + 30 - var2_2, (this.K << 1) + var3_3, 120, 20)) ** GOTO lbl9
                                                                if (ah.P != 0) break block16;
                                                                ah.P = 1;
lbl54:
                                                                // 2 sources

                                                                while (true) {
                                                                    fu.T = false;
                                                                    ** GOTO lbl9
                                                                    break;
                                                                }
                                                                break;
                                                            }
                                                        }
                                                        var2_2 = 0;
                                                        ** while (true)
                                                    }
                                                    ah.P = 0;
                                                    ** while (true)
                                                }
                                                if (this.p != 7) break block24;
                                                var1_1 = this.n;
                                                var2_2 = this.o + this.K + 11;
                                                if (!fu.b(var1_1, var2_2 - 4, this.l, 20)) break block25;
                                                if (this.R[0] != (byte)(df.gL[0].length - 1)) break block26;
                                                this.R[0] = 0;
lbl70:
                                                // 2 sources

                                                while (true) {
                                                    fu.T = false;
                                                    ** GOTO lbl9
                                                    break;
                                                }
                                            }
                                            var5_5 /* !! */  = this.R;
                                            var5_5 /* !! */ [0] = (byte)(var5_5 /* !! */ [0] + 1);
                                            ** while (true)
                                        }
                                        if (!fu.b(var1_1, this.K + var2_2 - 4, this.l, 20)) break block27;
                                        if (this.R[1] != (byte)(df.gL[1].length - 1)) break block28;
                                        this.R[1] = 0;
lbl81:
                                        // 2 sources

                                        while (true) {
                                            fu.T = false;
                                            ** GOTO lbl9
                                            break;
                                        }
                                    }
                                    var5_5 /* !! */  = this.R;
                                    var5_5 /* !! */ [1] = (byte)(var5_5 /* !! */ [1] + 1);
                                    ** while (true)
                                }
                                if (!fu.b(var1_1, var2_2 + (this.K << 1), this.l, 20)) ** GOTO lbl9
                                if (this.R[2] != (byte)(df.gL[2].length - 1)) break block29;
                                this.R[2] = 0;
lbl92:
                                // 2 sources

                                while (true) {
                                    fu.T = false;
                                    ** GOTO lbl9
                                    break;
                                }
                            }
                            var5_5 /* !! */  = this.R;
                            var5_5 /* !! */ [2] = (byte)(var5_5 /* !! */ [2] + 1);
                            ** while (true)
                        }
                        if (this.p != 13) break block30;
                        var2_2 = this.n;
                        var1_1 = this.o + this.K + 11;
                        if (fu.b(var2_2, var1_1 - 4, this.l, 20)) {
                            throw new NullPointerException();
                        }
                        if (!fu.b(var2_2, var1_1 + this.K - 4, this.l, 20)) ** GOTO lbl9
                        throw new NullPointerException();
                    }
                    if (this.p != 6 && this.p != 14) break block31;
                    this.J.a();
                    ** GOTO lbl9
                }
                if (this.p != 8) break block32;
                var6_6 = this.o;
                var7_7 = fu.ab;
                var3_3 = this.K;
                var4_4 = this.n;
                var1_1 = this.T / 2;
                var2_2 = 0;
                while (true) {
                    block33: {
                        if (var2_2 >= ah.b) ** GOTO lbl9
                        if (!fu.b(this.T * var2_2 + (var1_1 + var4_4) - 20, var6_6 + var7_7 + var3_3 - 20, 40, 40)) break block33;
                        fu.T = false;
                        ah.b(var2_2);
                        ** GOTO lbl9
                    }
                    ++var2_2;
                }
            }
            if (this.p != 5 || !fu.b(0, 0, fu.X, fu.Y)) ** GOTO lbl9
            this.G.a();
            fu.T = false;
            ** while (true)
        }
        ((bt)this.C.a(var2_2)).b();
        ++var2_2;
        ** while (true)
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void f() {
        this.j();
        N = 0;
        this.A = false;
        this.B = false;
        this.p = 7;
        this.K = fu.ab;
        this.l = fu.X;
        if (this.l > 220) {
            this.l = 220;
        }
        this.m = this.K * 3 + d - 5 + fu.ab;
        if (!fu.B) {
            this.m -= bt.k;
        }
        bt bt2 = new bt("Ok", 9);
        this.n = fu.Z - this.l / 2;
        this.o = fu.aa - fu.ab - this.m / 2;
        bt bt3 = this.D;
        if (fu.B) {
            bt3.a(this.n + this.l - 12, this.o + 10, cf.t, "");
            this.C.a(bt3);
            bt2.a(this.n + this.l / 2, this.o + this.m - bt.k + 7 - this.M, null, bt2.a);
            this.C.a(bt2);
            return;
        }
        this.Z = bt3;
        this.Y = bt2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void g() {
        this.j();
        N = 0;
        this.A = false;
        this.B = false;
        this.p = 13;
        this.K = fu.ab;
        this.l = fu.X;
        if (this.l > 180) {
            this.l = 180;
        }
        this.m = (this.K << 1) + d - 5 + fu.ab;
        if (!fu.B) {
            this.m -= bt.k;
        }
        bt bt2 = new bt("Ok", 11);
        this.n = fu.Z - this.l / 2;
        this.o = fu.aa - this.m / 2;
        bt bt3 = this.D;
        if (fu.B) {
            bt3.a(this.n + this.l - 12, this.o + 10, cf.t, "");
            this.C.a(bt3);
            bt2.a(this.n + this.l / 2, this.o + this.m - bt.k + 7 - this.M, null, bt2.a);
            this.C.a(bt2);
            return;
        }
        this.Z = bt3;
        this.Y = bt2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void h() {
        this.j();
        N = 0;
        this.A = false;
        this.B = false;
        this.p = 8;
        this.K = fu.ab;
        this.l = b * 60;
        if (this.l > 220) {
            this.l = 220;
        }
        this.T = this.l / b;
        this.m = (this.K << 1) + fu.ab;
        this.n = fu.Z - this.l / 2;
        this.o = fu.aa - fu.ab - this.m / 2;
        if (fu.B) {
            this.D.a(this.n + this.l - 12, this.o + 10, cf.t, "");
            this.C.a(this.D);
            return;
        }
        this.Y = new bt(df.Z, 10);
        this.Z = this.D;
    }

    public final void i() {
        this.t = df.ff;
        h = 0;
        g = 20;
        this.j();
        this.A = false;
        this.B = false;
        this.p = 12;
        this.l = fu.X - 30;
        if (this.l > 240) {
            this.l = 240;
        }
        aV = this.l / 4 * 3;
        aW = 16;
        this.C = new et("MsgDiaLog cmdList4");
        this.q = this.U.a(df.fC, this.l - 20);
        this.m = d + 30;
        this.n = fu.Z - this.l / 2;
        this.o = fu.aa - this.m / 2;
    }
}

