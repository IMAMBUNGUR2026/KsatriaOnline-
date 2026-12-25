/*
 * Decompiled with CFR 0.152.
 */
import MOD.IMAMBUNGUR.menu;

public final class cf {
    public static String[] A;
    public static int[][] B;
    public static int C;
    public static int D;
    public static int E;
    public static boolean I;
    public static boolean J;
    public static boolean K;
    public static byte L;
    public static int M;
    public static boolean N;
    public static int O;
    public static int[] P;
    public static int[] Q;
    public static long R;
    public static int S;
    public static int T;
    public static ce U;
    public static byte X;
    public static int Y;
    public static String Z;
    private static int aA;
    private static int aB;
    private static int aC;
    private static int aD;
    private static int aE;
    private static int aF;
    private static int aG;
    private static int aJ;
    private static et aQ;
    private static int aR;
    private static int aS;
    private static boolean aT;
    private static int ai;
    private static int aj;
    private static aq[] ak;
    private static aq[] al;
    private static int[] ao;
    private static int[][] ap;
    private static int[][] aq;
    private static int[][] ar;
    private static int as;
    private static int at;
    private static int au;
    private static int av;
    private static int aw;
    private static int ax;
    private static String ay;
    private static int az;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static int j;
    public static aq[] k;
    public static aq l;
    public static aq m;
    public static aq n;
    public static ce o;
    public static ce p;
    public static ce q;
    public static ce r;
    public static ce s;
    public static ce t;
    public static ce u;
    public static ce v;
    public static ce w;
    public static ce x;
    public static ce[] y;
    public static int[] z;
    public String F;
    public String G;
    public String H;
    public boolean V;
    public dr W;
    public short a = (short)-1;
    private int aH;
    private int aI;
    private fn aK;
    private long aL;
    private int aM;
    private short[] aN;
    private int aO;
    private boolean aP;
    private byte[] aU;
    private short[] aV;
    private byte[] aW;
    private byte[] aX;
    private int aY;
    private int aZ;
    private int aa = 0;
    private int ab = 0;
    private int ac = 0;
    private int ad = 0;
    private int ae = 2;
    private int af = 2;
    private int ag;
    private int ah = 22;
    private int[] am;
    private int[] an;
    public short b = (short)-1;
    public int c;
    public int d;

    static {
        e = 55;
        f = fu.Y - 55;
        j = 30;
        ao = new int[]{1, 3, 7, 9};
        z = new int[]{1, 3, 5, 7, 9};
        A = new String[]{"R", "T", "Y", "U", "I"};
        ap = dx.a(4, 2);
        aq = dx.a(4, 2);
        B = dx.a(5, 2);
        ar = dx.a(5, 2);
        as = 0;
        ay = "";
        D = fu.X - 35;
        E = fu.Y - 50;
        az = 24;
        aA = 50;
        aB = 285;
        aC = 50;
        aD = fu.Z - 60;
        aE = fu.Y - fu.ab - 14;
        I = false;
        J = true;
        K = false;
        M = 0;
        N = true;
        P = new int[3];
        Q = new int[3];
        aQ = new et("PaintInfoGameScr vecfocus");
        X = 0;
        Y = -1;
    }

    public cf() {
        Object[] objectArray = new int[4];
        objectArray[0] = 2;
        objectArray[2] = 3;
        objectArray[3] = 1;
        this.am = objectArray;
        this.an = new int[]{4, 6, 2, 8};
        this.F = null;
        this.aH = 0;
        this.aK = null;
        this.aL = -1L;
        this.aM = 0;
        this.aP = true;
        this.aU = new byte[4];
        this.aV = new short[4];
        objectArray = new byte[5];
        objectArray[0] = 1;
        objectArray[1] = 4;
        objectArray[2] = 5;
        objectArray[3] = 2;
        this.aW = (byte[])objectArray;
        objectArray = new byte[5];
        objectArray[0] = 3;
        objectArray[1] = 2;
        objectArray[3] = 1;
        objectArray[4] = 4;
        this.aX = (byte[])objectArray;
        this.V = false;
        this.aY = 0;
        this.aZ = 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String a(int n2) {
        if (n2 < 60) return new StringBuffer(String.valueOf(n2)).append("'").toString();
        return new StringBuffer(String.valueOf(n2 / 60)).append("h").append(n2 % 60).append("'").toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void a() {
        int n2 = 0;
        aj = (fu.X << 1) / 3 - 63;
        int n3 = fu.Y / 4;
        int n4 = fu.B ? 75 : 30;
        ai = n4 = n3 - n4;
        if (n4 < 1) {
            ai = 1;
        }
        O = fu.X - 52;
        aF = 0;
        g = 70;
        h = 45;
        if (fu.B) {
            az = 32;
            n3 = aB;
            n4 = 0;
            while (true) {
                if (n4 >= ap.length) break;
                cf.ap[n4][0] = D + ak.b(ak.d(n3)) * aC / 1000;
                cf.ap[n4][1] = E + ak.a(ak.d(n3)) * aC / 1000;
                n3 -= 45;
                ++n4;
            }
            aD = fu.X - az * 6;
            aE = fu.Y - 24;
            cf.B[0][0] = 8;
            cf.B[0][1] = 43;
            cf.B[1][0] = L == 0 ? 8 : 38;
            cf.B[1][1] = 73;
            cf.B[2][0] = fu.X - 27;
            cf.B[2][1] = fu.Y - 145;
            cf.B[3][0] = fu.X - 27;
            cf.B[3][1] = fu.Y - 175;
            cf.B[4][0] = fu.Z - 20;
            cf.B[4][1] = fu.Y - 16;
            cf.i();
            g = 45;
            h = 45;
            k = new aq[5];
            n4 = 0;
            while (true) {
                if (n4 >= k.length) break;
                cf.k[n4] = aq.a(new StringBuffer("/point/other_").append(n4).append(".img").toString());
                cf.ar[n4][0] = aq.a(cf.k[n4].a);
                cf.ar[n4][1] = aq.b(cf.k[n4].a) / 2;
                ++n4;
            }
            ak = new aq[3];
            n4 = 0;
            while (true) {
                if (n4 >= ak.length) break;
                if (n4 != 1) {
                    cf.ak[n4] = aq.a(new StringBuffer("/point/move_").append(n4).append(".img").toString());
                }
                ++n4;
            }
            n4 = 0;
            while (true) {
                if (n4 >= aq.length) break;
                int[] nArray = aq[n4];
                int n5 = e;
                n3 = n4 < 2 ? -j + (j << 1) * (n4 % 2) : 0;
                nArray[0] = n3 + n5;
                nArray = aq[n4];
                n5 = f;
                n3 = n4 > 1 ? -j + (j << 1) * (n4 % 2) : 0;
                nArray[1] = n3 + n5;
                ++n4;
            }
            al = new aq[2];
            n4 = 0;
            while (true) {
                if (n4 >= al.length) break;
                cf.al[n4] = aq.a(new StringBuffer("/point/fire_").append(n4).append(".img").toString());
                ++n4;
            }
            o = new ce(aq.a("/point/close.img"), 14, 14);
            t = new ce(aq.a("/point/closemenu.img"), 21, 21);
            q = new ce(aq.a("/point/buttonback.png"), 57, 30);
            new ce(aq.a("/point/buttonmenu.img"), 32, 32);
            r = new ce(aq.a("/point/button.img"), 80, 30);
            v = new ce(aq.a("/point/button2.img"), 60, 19);
            w = new ce(aq.a("/point/contact.img"), 26, 26);
            y = new ce[11];
            n4 = n2;
            while (true) {
                if (n4 >= y.length) {
                    n = aq.a("/point/backquick.img");
                    aq.a("/interface/move.img");
                    O = fu.Z;
                    break;
                }
                cf.y[n4] = new ce(aq.a(new StringBuffer("/point/quick_").append(n4).append(".png").toString()), 30, 30);
                ++n4;
            }
        }
        aJ = 130;
    }

    public static void a(bx bx2, String string) {
        if (au > 0) {
            --au;
            cg.a(bx2, fu.Z - av / 2 - 10, ax, av + 20, 20, 12);
            o.f.a(bx2, string, fu.Z, ax + 4, 2, false);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void a(bx bx2, boolean bl2) {
        aG = bl2 ? 0 : 10;
        bx2.a(cg.ad[0], 0, 0, P[0], Q[0], 0, fu.X - P[0] + aG, -aG, 0);
        bx2.a(cg.ad[0], 0, 0, P[0], Q[0], 1, fu.X - P[0] + aG, fu.Y - Q[0] + aG, 0);
        bx2.a(cg.ad[0], 0, 0, P[0], Q[0], 2, -aG, -aG, 0);
        bx2.a(cg.ad[0], 0, 0, P[0], Q[0], 4, -aG, fu.Y - Q[0] + aG, 0);
        int n2 = (fu.X + aG - P[0] * 2) / P[1];
        int n3 = 0;
        while (true) {
            if (n3 >= n2 + 1) break;
            bx2.a(cg.ad[1], 0, 0, P[1], Q[1], 0, P[0] + P[1] * n3 - aG, -aG, 0);
            bx2.a(cg.ad[1], 0, 0, P[1], Q[1], 1, P[0] + P[1] * n3 - aG, fu.Y - Q[1] + aG, 0);
            ++n3;
        }
        n2 = (fu.X + aG - Q[0] * 2) / Q[2];
        n3 = 0;
        while (n3 < n2 + 1) {
            bx2.a(cg.ad[2], 0, 0, P[2], Q[2], 0, -aG, Q[0] + Q[2] * n3 - aG, 0);
            bx2.a(cg.ad[2], 0, 0, P[2], Q[2], 2, fu.X - P[2] + aG, Q[0] + Q[2] * n3 - aG, 0);
            ++n3;
        }
        return;
    }

    public static void a(String string) {
        au = 80;
        av = o.f.a(string);
        ax = fu.Y / 8;
        aw = 0;
        if (av < 80) {
            av = 80;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void b() {
        aq = dx.a(4, 2);
        int n2 = 0;
        while (n2 < aq.length) {
            int[] nArray = aq[n2];
            int n3 = e;
            int n4 = n2 < 2 ? -j + (j << 1) * (n2 % 2) : 0;
            nArray[0] = n4 + n3;
            nArray = aq[n2];
            n3 = f;
            n4 = n2 > 1 ? -j + (j << 1) * (n2 % 2) : 0;
            nArray[1] = n4 + n3;
            ++n2;
        }
        return;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean b(int n2) {
        if (n2 == 61) return true;
        if (n2 == 60) return true;
        if (n2 == 58) return true;
        if (n2 == 56) return true;
        if (n2 != 54) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean d(int n2) {
        if (n2 == 60) return true;
        if (n2 == 58) return true;
        if (n2 == 56) return true;
        if (n2 != 54) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean e(int n2) {
        if (n2 != 82) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    private void f(int n2) {
        switch (n2) {
            case -4: {
                if (cf.k()) return;
                az.b().c();
                return;
            }
            case -3: {
                if (bq.t > 0) {
                    fu.v.a(fu.a);
                    fu.v.a = 2;
                    return;
                }
                if (bq.u <= 0) return;
                fu.v.a(fu.a);
                fu.v.a = 3;
                return;
            }
            case -1: {
                if (i <= 0) return;
                fu.h.g();
                fu.h.a(fu.a);
                return;
            }
            case 0: {
                if (cn.M) {
                    cn.M = false;
                    return;
                }
                cn.b().s.a();
                return;
            }
            case 1: {
                if (dx.a() - this.aL <= 500L) {
                    d.b().c();
                    this.aL = -1L;
                    this.aM = 0;
                    return;
                }
                cn.b().H.a();
                this.aL = -1L;
                this.aM = 0;
                return;
            }
            case 2: {
                if (cn.i != null) {
                    if (cn.i.cx == 2) return;
                }
                if (C != 0) return;
                C = 1;
                return;
            }
            case 3: {
                if (cn.i == null) return;
                bq.a.a();
                return;
            }
            case 4: {
                if (d.b) return;
                fu.p.b();
                return;
            }
            case 5: {
                cn.b().H.a();
                return;
            }
        }
    }

    public static void g(bx bx2) {
        if (au > 0) {
            --au;
            cg.a(bx2, fu.Z - av / 2 - 10, ax, av + 20, 35, 12);
            o.f.a(bx2, ay, fu.Z, ax + 7, 2, false);
            o.j.a(bx2, new StringBuffer("- ").append(df.cD).append(cs.b()).append(" -").toString(), fu.Z, ax + 20, 2, false);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean g(int n2) {
        if (n2 == 59) return true;
        if (n2 == 57) return true;
        if (n2 == 55) return true;
        if (n2 != 53) return false;
        return true;
    }

    public static void h() {
        au = 80;
        ay = "map";
        if (ck.a != null && fu.q.d < ck.a.length) {
            ay = ck.a[fu.q.d];
        }
        av = o.f.a(ay);
        ax = fu.Y / 8;
        aw = 0;
        if (av < 80) {
            av = 80;
        }
    }

    public static void h(bx bx2) {
        if (aT && aR >= 0) {
            cg.a(bx2, new StringBuffer(String.valueOf(df.gf)).append(aR).append("s").toString(), 70 - fu.X, B[0][1] + 15, 0);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void i() {
        if (I) {
            cf.B[2][1] = fu.Y - 31;
            cf.B[4][0] = 0;
            return;
        }
        cf.B[2][1] = fu.Y - 145;
        cf.B[4][0] = fu.Z - 20;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void j(bx bx2) {
        if (X == 0) {
            return;
        }
        fu.a(bx2);
        int n2 = 110;
        if (fu.a != fu.c) {
            n2 = 0;
        }
        int n3 = o.j.a("18+ Ch\u01a1i qu\u00e1 180 ph\u00fat m\u1ed7i ng\u00e0y s\u1ebd h\u1ea1i s\u1ee9c kh\u1ecfe.");
        bx2.b(0);
        bx2.c(n2, 0, n3, 12);
        o.j.a(bx2, "18+ Ch\u01a1i qu\u00e1 180 ph\u00fat m\u1ed7i ng\u00e0y s\u1ebd h\u1ea1i s\u1ee9c kh\u1ecfe.", n2, 0, 0, false);
    }

    public static boolean j() {
        return cn.aP;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean k() {
        if (fu.q.d == 83) return true;
        if (fu.q.d == 84) return true;
        if (fu.q.d == 85) return true;
        if (fu.q.d == 86) return true;
        if (fu.q.d == 87) return true;
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void l() {
        block4: {
            block3: {
                if (!aT) break block3;
                if (aR < 0) break block4;
                aR = (int)((long)aS - dx.a() / 1000L);
            }
            return;
        }
        aT = false;
        aR = 0;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static void l(bx bx2) {
        int n2 = 0;
        while (n2 < 10) {
            int n3;
            int n4 = bq.d;
            if (n2 < 5) {
                n3 = C << 3;
            } else {
                n3 = 64 - (C << 3);
                n4 = bq.d == 0 ? 1 : 0;
            }
            bx2.a(cg.ap, aD + n2 % 5 * az - 1, aE + n3 - 1, 0);
            Object object = bq.w[n4][n2 % 5];
            if (((ao)object).b == 0) {
                ct.c(((ao)object).a).a(bx2, aD + n2 % 5 * az + 11, n3 + aE + 11, 3);
            } else if (((ao)object).b == ao.f && (object = bw.a(4, ((ao)object).a)) != null) {
                ((bw)object).a(bx2, aD + n2 % 5 * az + 11, n3 + aE + 11, fm.aM, 0, 3);
            }
            ++n2;
        }
        return;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static void m(bx bx2) {
        int n2;
        int n3 = n2 = aB;
        if (C > 0) {
            n3 = n2 - C * 30;
        }
        int n4 = 0;
        n2 = n3;
        while (n4 < 8) {
            int n5 = D + ak.b(ak.d(n2)) * aC / 1000;
            int n6 = E + ak.a(ak.d(n2)) * aC / 1000;
            bx2.a(cg.ap, n5, n6, 3);
            n3 = bq.d;
            if (n4 > 3) {
                n3 = bq.d == 0 ? 1 : 0;
            }
            Object object = bq.w[n3];
            n3 = n4 % 4 > 1 ? 1 : 0;
            if ((object = object[n3 + n4 % 4]) != null && ((ao)object).b == 0) {
                ct.c(((ao)object).a).a(bx2, n5, n6, 3);
            } else if (object != null && ((ao)object).b == ao.f && (object = bw.a(4, ((ao)object).a)) != null) {
                ((bw)object).a(bx2, n5, n6, fm.aM, 0, 3);
            }
            ++n4;
            n2 -= 45;
        }
        return;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(byte by2, byte by3, short s2) {
        int n2 = 2;
        if (by2 == -1) {
            return;
        }
        if (by2 == 4) {
            n2 = 1;
        } else if (by2 != 5) {
            n2 = by2 == 2 ? 3 : 0;
        }
        if (by3 != -1) {
            this.aU[n2] = by3;
        }
        if (s2 == -1) return;
        this.aV[n2] = s2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a(int n2, long l2, int n3) {
        if (cf.g(n2)) {
            aT = true;
            aS = (int)(l2 / 1000L + (long)30);
            return;
        }
        aT = false;
        aR = 0;
    }

    /*
     * Unable to fully structure code
     */
    public final void a(bx var1_1) {
        block17: {
            block16: {
                block14: {
                    block15: {
                        block18: {
                            block19: {
                                if (cf.C != 0) break block17;
                                var2_2 = cf.aE;
                                if (cn.i != null && cn.i.cx == 2) {
                                    var3_3 = 0;
                                    block0: while (true) {
                                        if (var3_3 >= 5) lbl-1000:
                                        // 3 sources

                                        {
                                            return;
                                        }
                                        var1_1.a(cg.ap, cf.aD + cf.az * var3_3, var2_2 - 5, 0);
                                        if (fu.B || !fj.h) break;
                                        cg.a(var1_1, new StringBuffer(String.valueOf(cf.A[var3_3])).toString(), cf.aD + cf.az * var3_3 + 11, var2_2, 2);
lbl12:
                                        // 2 sources

                                        while (true) {
                                            ++var3_3;
                                            continue block0;
                                            break;
                                        }
                                        break;
                                    }
                                    cg.a(var1_1, new StringBuffer(String.valueOf(cf.z[var3_3])).toString(), cf.aD + cf.az * var3_3 + 11, var2_2, 2);
                                    ** continue;
                                }
                                var3_4 = 0;
                                block3: while (true) {
                                    if (var3_4 >= bq.w[0].length) ** GOTO lbl-1000
                                    var1_1.a(cg.ap, cf.aD + cf.az * var3_4, cf.aE - 5, 0);
                                    var4_5 = bq.w[bq.d][var3_4];
                                    if (var4_5.b != 0) break;
                                    var5_6 = ct.c(var4_5.a);
                                    if (var5_6 != null) {
                                        var5_6.a(var1_1, cf.aD + cf.az * var3_4 + 11, cf.aE - 5 + 11, 3);
                                    }
                                    var5_6 = bq.r[var4_5.a];
lbl27:
                                    // 3 sources

                                    while (true) {
                                        if (var4_5.b == ao.d || var5_6 == null || var5_6.c <= 0) ** GOTO lbl39
                                        if (var5_6.b <= 0) break block14;
                                        var2_2 = var6_7 = var5_6.b * 20 / var5_6.c;
                                        if (var6_7 < 1) {
                                            var2_2 = 1;
                                        }
                                        var1_1.a(cg.am, 0, 0, 20, var2_2, 0, cf.aD + cf.az * var3_4 + 1, cf.aE + 1 - 5, 0);
                                        var2_2 = var5_6.b / 1000;
                                        if (var2_2 != 0) break block15;
                                        var5_6 = new StringBuffer("0.").append(var5_6.b % 1000 / 100).toString();
lbl37:
                                        // 2 sources

                                        while (true) {
                                            o.f.a(var1_1, (String)var5_6, cf.aD + cf.az * var3_4 + 11, cf.aE + 5 - 5, 2, false);
lbl39:
                                            // 4 sources

                                            while (true) {
                                                if (!fu.B) {
                                                    if (!fj.h) break block16;
                                                    o.f.a(var1_1, new StringBuffer(String.valueOf(cf.A[var3_4])).toString(), cf.aD + cf.az * var3_4 + 12, cf.aE - 5 - 11, 2, false);
                                                }
lbl43:
                                                // 4 sources

                                                while (true) {
                                                    ++var3_4;
                                                    continue block3;
                                                    break;
                                                }
                                                break;
                                            }
                                            break;
                                        }
                                        break;
                                    }
                                    break;
                                }
                                if (var4_5.b != ao.f || !fp.d) break block18;
                                var5_6 = bw.a(4, var4_5.a);
                                if (var5_6 == null || var5_6.L >= 2) break block19;
                                var5_6.a(var1_1, cf.aD + cf.az * var3_4 + 11, cf.aE + 11 - 5, fm.aM, 0, 3);
                                var5_6 = bq.s[var5_6.L];
                                ** GOTO lbl27
                            }
                            var4_5.a(0, ao.d, (byte)0);
                            j.a((byte)1, false);
                            j.a((byte)0, false);
                        }
                        var5_6 = null;
                        ** while (true)
                    }
                    var5_6 = new StringBuffer().append(var2_2).toString();
                    ** while (true)
                }
                if (var5_6.b <= -150) ** GOTO lbl39
                var1_1.a(-1118516);
                var1_1.a(cf.aD + cf.az * var3_4 + 1, cf.aE - 5 + 1, 20, 20, 4, 4);
                ** while (true)
            }
            o.f.a(var1_1, new StringBuffer(String.valueOf(cf.z[var3_4])).toString(), cf.aD + cf.az * var3_4 + 12, cf.aE - 5 - 11, 2, false);
            ** while (true)
        }
        cf.l(var1_1);
        ** while (true)
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(bx bx2, int n2, int n3) {
        o o2;
        long l2;
        int n4;
        if (!cn.aP) {
            return;
        }
        fu.a(bx2);
        if (this.a != -1) {
            long l3;
            int n5;
            fa fa2 = cn.a(this.a, (byte)0);
            if (fa2 == null) return;
            int n6 = fu.X / 2 - 20;
            n2 = n5 = n6 / (S / 2);
            if (n5 < 0) {
                n2 = 1;
            }
            if (n2 == 1) {
                bx2.a(cg.ay, 0, 0, S, 9, 0, 0, n3 + 3, 0);
            } else {
                bx2.a(cg.ay, 0, 0, S - 2, 9, 0, 0, n3 + 3, 0);
                bx2.a(cg.ay, 2, 0, S - 2, 9, 0, n6 + 0 - (S - 2) + 2, n3 + 3, 0);
                n2 = (n6 - (S - 2 << 1)) / 5;
                if (n2 <= 0) {
                    n2 = 1;
                }
                for (n5 = 0; n5 < n2 + 1; ++n5) {
                    bx2.a(cg.ay, 10, 0, 15, 9, 0, S + 0 - 4 + n5 * 5, n3 + 3, 0);
                }
            }
            if (fa2.br > 0) {
                l3 = fa2.bs;
                bx2.d(0, n3 + 4, n6 + 1 - (n6 - (int)((long)fa2.br * (long)n6 / l3)), 7);
                n2 = n5 = n6 / (T / 2);
                if (n5 < 0) {
                    n2 = 1;
                }
                if (n2 == 1) {
                    bx2.a(cg.ah, 0, 0, T, 7, 0, 1, n3 + 4, 0);
                } else {
                    bx2.a(cg.ah, 0, 0, T - 2, 7, 0, 1, n3 + 4, 0);
                    bx2.a(cg.ah, 2, 0, T - 2, 7, 0, n6 + 1 - (T - 2), n3 + 4, 0);
                    n2 = (n6 - (T - 2 << 1)) / 5;
                    if (n2 <= 0) {
                        n2 = 1;
                    }
                    for (n5 = 0; n5 < n2 + 1; ++n5) {
                        bx2.a(cg.ah, 10, 0, 15, 7, 0, T + 0 - 2 + n5 * 5, n3 + 4, 0);
                    }
                }
            }
            fa2.getClass();
            fu.a(bx2);
            cg.a(bx2, new StringBuffer(String.valueOf(fa2.cB.toUpperCase())).append(" Lv: ").append(fa2.by).toString(), 2, n3 + 24 - 10, 0, (byte)0);
            if (!fa2.ds) {
                o.j.a(bx2, new StringBuffer(String.valueOf(fa2.br)).append("/").append(fa2.bs).toString(), n6 / 2, n3 + 2, 2, true);
            } else {
                o o3 = o.j;
                if (fa.dt > 5) {
                    o3 = o.m;
                }
                o3.a(bx2, new StringBuffer(String.valueOf(fa2.br)).append("/").append(fa2.bs).toString(), n6 / 2, n3 + 2, 2, true);
            }
            if (R - dx.a() / 1000L <= 0L) return;
            l3 = R;
            long l4 = dx.a() / 1000L;
            bx2.a(cg.aj, 0, 0, 140, 20, 0, fu.X / 2, n3 + 35, 3);
            o.j.a(bx2, new StringBuffer(String.valueOf(df.H)).append(l3 - l4).toString(), fu.X / 2, n3 + 30, 2, false);
            return;
        }
        int n7 = fu.X / 2 - 20;
        n2 = n4 = n7 / (S / 2);
        if (n4 < 0) {
            n2 = 1;
        }
        if (n2 == 1) {
            bx2.a(cg.ay, 0, 0, S, 9, 0, 0, n3 + 3, 0);
            bx2.a(cg.ay, 0, 9, S, 9, 0, 0, n3 + 15, 0);
        } else {
            bx2.a(cg.ay, 0, 0, S - 2, 9, 0, 0, n3 + 3, 0);
            bx2.a(cg.ay, 0, 9, S - 2, 9, 0, 0, n3 + 15, 0);
            bx2.a(cg.ay, 2, 0, S - 2, 9, 0, n7 + 0 - (S - 2) + 2, n3 + 3, 0);
            bx2.a(cg.ay, 2, 9, S - 2, 9, 0, n7 + 0 - (S - 2) + 2, n3 + 15, 0);
            n2 = (n7 - (S - 2 << 1)) / 5;
            if (n2 <= 0) {
                n2 = 1;
            }
            for (n4 = 0; n4 < n2 + 1; ++n4) {
                bx2.a(cg.ay, 10, 0, 15, 9, 0, S + 0 - 4 + n4 * 5, n3 + 3, 0);
                bx2.a(cg.ay, 10, 9, 15, 9, 0, S + 0 - 4 + n4 * 5, n3 + 15, 0);
            }
        }
        if (cn.g.br > 0) {
            l2 = cn.g.bs;
            bx2.d(0, n3 + 4, n7 + 1 - (n7 - (int)((long)cn.g.br * (long)n7 / l2)), 7);
            n2 = n4 = n7 / (T / 2);
            if (n4 < 0) {
                n2 = 1;
            }
            if (n2 == 1) {
                bx2.a(cg.ah, 0, 0, T, 7, 0, 1, n3 + 4, 0);
            } else {
                bx2.a(cg.ah, 0, 0, T - 2, 7, 0, 1, n3 + 4, 0);
                bx2.a(cg.ah, 2, 0, T - 2, 7, 0, n7 + 1 - (T - 2), n3 + 4, 0);
                n2 = (n7 - (T - 2 << 1)) / 5;
                if (n2 <= 0) {
                    n2 = 1;
                }
                for (n4 = 0; n4 < n2 + 1; ++n4) {
                    bx2.a(cg.ah, 10, 0, 15, 7, 0, T + 0 - 2 + n4 * 5, n3 + 4, 0);
                }
            }
        }
        if (cn.g.bt > 0) {
            l2 = cn.g.bu;
            bx2.d(0, n3 + 16, n7 + 2 - (n7 - (int)((long)cn.g.bt * (long)n7 / l2)), 7);
            n2 = n4 = n7 / (T / 2);
            if (n4 < 0) {
                n2 = 1;
            }
            if (n2 == 1) {
                bx2.a(cg.ah, 0, 7, T, 7, 0, 1, n3 + 16, 0);
            } else {
                bx2.a(cg.ah, 0, 7, T - 2, 7, 0, 1, n3 + 16, 0);
                bx2.a(cg.ah, 2, 7, T - 2, 7, 0, n7 + 1 - (T - 2), n3 + 16, 0);
                n2 = (n7 - (T - 2 << 1)) / 5;
                if (n2 <= 0) {
                    n2 = 1;
                }
                for (n4 = 0; n4 < n2 + 1; ++n4) {
                    bx2.a(cg.ah, 10, 7, 15, 7, 0, T + 0 - 2 + n4 * 5, n3 + 16, 0);
                }
            }
        }
        fu.a(bx2);
        cg.a(bx2, new StringBuffer(String.valueOf(cn.g.cB.toUpperCase())).append(" Lv: ").append(cn.g.by).toString(), 2, n3 + 24, 0, (byte)0);
        if (!cn.g.ds) {
            o.j.a(bx2, new StringBuffer(String.valueOf(cn.g.br)).append("/").append(cn.g.bs).toString(), n7 / 2, n3 + 2, 2, true);
        } else {
            o2 = o.j;
            if (fa.dt > 5) {
                o2 = o.m;
            }
            o2.a(bx2, new StringBuffer(String.valueOf(cn.g.br)).append("/").append(cn.g.bs).toString(), n7 / 2, n3 + 2, 2, true);
        }
        if (!cn.g.dr) {
            o.j.a(bx2, new StringBuffer(String.valueOf(cn.g.bt)).append("/").append(cn.g.bu).toString(), n7 / 2, n3 + 14, 2, false);
        } else {
            o2 = o.j;
            if (fa.dt > 5) {
                o2 = o.n;
            }
            o2.a(bx2, new StringBuffer(String.valueOf(cn.g.bt)).append("/").append(cn.g.bu).toString(), n7 / 2, n3 + 14, 2, true);
        }
        if (R - dx.a() / 1000L <= 0L) return;
        long l5 = R;
        l2 = dx.a() / 1000L;
        bx2.a(cg.aj, 0, 0, 140, 20, 0, fu.X / 2, n3 + 35, 3);
        o.j.a(bx2, new StringBuffer(String.valueOf(df.H)).append(l5 - l2).toString(), fu.X / 2, n3 + 30, 2, false);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(bx bx2, int n2, int n3, int n4, int n5) {
        cg.a(bx2, df.gg, 5, 0, 0);
        U.b(this.aX[4], 10, 20, 0, 3, bx2);
        cg.a(bx2, new StringBuffer().append(cn.g.dH).toString(), 30, 17, 0);
        n2 = 0;
        while (n2 < this.aU.length) {
            if (this.aU[n2] > 0) {
                cg.aE.b(this.aW[n2] * 3 + fu.aj / 3 % 3, 10, n2 * 20 + 40 + 2, 0, 3, bx2);
            } else {
                cg.aE.b(this.aW[4] * 3 + fu.aj / 3 % 3, 10, n2 * 20 + 40, 0, 3, bx2);
            }
            U.b(this.aX[n2], 30, n2 * 20 + 40 - 2, 0, 3, bx2);
            cg.a(bx2, new StringBuffer().append(this.aU[n2]).toString(), 40, n2 * 20 + 40 - 3, 0);
            bx2.a(fm.aP[3], 0, 32, 16, 16, 0, 70, n2 * 20 + 40, 3);
            cg.a(bx2, new StringBuffer().append(this.aV[n2]).toString(), 80, n2 * 20 + 40 - 3, 0);
            ++n2;
        }
        return;
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    public final void a(bx bx2, int n2, int n3, boolean bl2, o o2) {
        if (cn.aP) {
            return;
        }
        int n4 = n2;
        int n5 = n3;
        boolean bl3 = true;
        while (true) {
            block20: {
                block19: {
                    block18: {
                        if (!bl3 || (bl3 = false)) break block18;
                        if (!bl2) break block19;
                        bx2.a(cg.af, 0, 0, 16, 42, 0, 1, n3 + 2, 0);
                        bx2.a(cg.af, 0, 84, 16, 42, 0, 96, n3 + 2, 24);
                        n5 = 0;
                    }
                    if (n5 < 4) break block20;
                    n4 = n2 + 8;
                    n5 = n3 + 4;
                }
                bx2.a(cg.ag, n4 + 2, n5 + 3, 0);
                bx2.a(cg.ay, 0, 0, 62, 9, 0, n4 + 19, n5 + 3, 0);
                bx2.a(cg.ay, 0, 9, 62, 9, 0, n4 + 19, n5 + 15, 0);
                if (cn.g.br > 0) {
                    n3 = cn.g.br * 60 / cn.g.bs;
                    if (n3 <= 0) {
                        n2 = 1;
                    } else {
                        n2 = n3;
                        if (n3 > 60) {
                            n2 = 60;
                        }
                    }
                    bx2.a(cg.ah, 0, 0, n2, 7, 0, n4 + 20, n5 + 4, 0);
                }
                if (cn.g.bt > 0) {
                    n3 = cn.g.bt * 60 / cn.g.bu;
                    if (n3 <= 0) {
                        n2 = 1;
                    } else {
                        n2 = n3;
                        if (n3 > 60) {
                            n2 = 60;
                        }
                    }
                    bx2.a(cg.ah, 0, 7, n2, 7, 0, n4 + 20, n5 + 16, 0);
                }
                o2.a(bx2, new StringBuffer("Lv.").append(cn.g.by).append(" + ").append(cn.g.bz / 10).append(",").append(cn.g.bz % 10).append("%").toString(), n4 + 3, n5 + 24, 0, false);
                if (cn.g.bz > 0) {
                    n2 = cn.g.bz / 10 * 77 / 100;
                    bx2.a(-13263058);
                    bx2.c(n4 + 3, n5 + 35, n2, 2);
                }
                if (!cn.g.ds) {
                    o.j.a(bx2, new StringBuffer(String.valueOf(cn.g.br)).append("/").append(cn.g.bs).toString(), n4 + 50, n5 + 2, 2, false);
                } else {
                    o2 = o.j;
                    if (fa.dt > 5) {
                        o2 = o.m;
                    }
                    o2.a(bx2, new StringBuffer(String.valueOf(cn.g.br)).append("/").append(cn.g.bs).toString(), n4 + 50, n5 + 2, 2, false);
                }
                if (cn.g.dr) break;
                o.j.a(bx2, new StringBuffer(String.valueOf(cn.g.bt)).append("/").append(cn.g.bu).toString(), n4 + 50, n5 + 14, 2, false);
                return;
            }
            bx2.a(cg.af, 0, 42, 16, 42, 0, n5 * 16 + 17, n3 + 2, 0);
            ++n5;
        }
        o2 = o.j;
        if (fa.dt > 5) {
            o2 = o.n;
        }
        o2.a(bx2, new StringBuffer(String.valueOf(cn.g.bt)).append("/").append(cn.g.bu).toString(), n4 + 50, n5 + 14, 2, false);
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     */
    public final void b(bx bx2) {
        int n2;
        block10: {
            fu.a(bx2);
            n2 = ai;
            int n3 = fu.B ? 25 : 0;
            int n4 = n2;
            boolean bl2 = true;
            while (true) {
                block13: {
                    block12: {
                        block11: {
                            if (!bl2 || (bl2 = false)) break block11;
                            if (this.F == null) break block12;
                            bx2.d(fu.Z - aj / 2, n2, aj - n3, 20);
                            n4 = 0;
                        }
                        if (n4 < aj / 140 + 1) break block13;
                        o.k.a(bx2, this.F, fu.Z + aj / 2 - this.aa, n2 + 4, 0, true);
                        n4 = n2 + this.ah;
                    }
                    n2 = n4;
                    if (this.H != null) {
                        break;
                    }
                    break block10;
                }
                if (n4 == aj / 140) {
                    bx2.a(cg.aj, 0, 0, aj % 140, 20, 0, fu.Z - aj / 2 + n4 * 140, n2, 0);
                } else {
                    bx2.a(cg.aj, fu.Z - aj / 2 + n4 * 140, n2, 0);
                }
                ++n4;
            }
            bx2.d(fu.Z - aj / 2, n4, aj - n3, 20);
            n3 = 0;
            while (true) {
                if (n3 >= aj / 140 + 1) {
                    o.f.a(bx2, this.H, fu.Z + aj / 2 - this.ab, n4 + 4, 0, true);
                    n2 = n4 + this.ah;
                    break;
                }
                if (n3 == aj / 140) {
                    bx2.a(cg.aj, 0, 0, aj % 140, 20, 0, fu.Z - aj / 2 + n3 * 140, n4, 0);
                } else {
                    bx2.a(cg.aj, fu.Z - aj / 2 + n3 * 140, n4, 0);
                }
                ++n3;
            }
        }
        if (this.G != null) {
            bx2.d(fu.Z - 70, n2, 140, 20);
            bx2.a(cg.aj, fu.Z - 70, this.d + n2, 0);
            o.j.a(bx2, this.G, fu.Z, n2 + 4 + this.d, 2, true);
        }
        fu.a(bx2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b(bx bx2, int n2, int n3) {
        o o2;
        long l2;
        int n4;
        if (!cn.aP) {
            return;
        }
        if (this.b != -1) {
            int n5;
            fa fa2 = cn.a(this.b, (byte)0);
            if (fa2 == null) return;
            fu.a(bx2);
            int n6 = fu.X / 2 - 20;
            int n7 = n5 = n6 / (S / 2);
            if (n5 < 0) {
                n7 = 1;
            }
            if (n7 == 1) {
                bx2.a(cg.ay, 0, 0, S, 9, 0, n2, n3 + 3, 0);
            } else {
                bx2.a(cg.ay, 0, 0, S - 2, 9, 0, n2, n3 + 3, 0);
                bx2.a(cg.ay, 2, 0, S - 2, 9, 0, fu.X - S, n3 + 3, 0);
                n7 = (n6 - (S - 2 << 1)) / 5;
                if (n7 <= 0) {
                    n7 = 1;
                }
                for (n5 = 0; n5 < n7 + 1; ++n5) {
                    bx2.a(cg.ay, 10, 0, 15, 9, 0, S + n2 - 4 + n5 * 5, n3 + 3, 0);
                }
            }
            if (fa2.br > 0) {
                long l3 = fa2.bs;
                n7 = (int)((long)fa2.br * (long)n6 / l3);
                bx2.d(n6 - n7 + n2, n3 + 4, fu.X / 2 - (n6 - n7), 7);
                n7 = n5 = n6 / (T / 2);
                if (n5 < 0) {
                    n7 = 1;
                }
                if (n7 == 1) {
                    bx2.a(cg.ah, 0, 0, T, 7, 0, n2 + 1, n3 + 4, 0);
                } else {
                    bx2.a(cg.ah, 0, 0, T - 2, 7, 0, n2 + 1, n3 + 4, 0);
                    bx2.a(cg.ah, 2, 0, T - 2, 7, 0, fu.X - S, n3 + 4, 0);
                    n7 = (n6 - (T - 2 << 1)) / 5;
                    if (n7 <= 0) {
                        n7 = 1;
                    }
                    for (n5 = 0; n5 < n7 + 1; ++n5) {
                        bx2.a(cg.ah, 10, 0, 15, 7, 0, T + n2 - 2 + n5 * 5, n3 + 4, 0);
                    }
                }
            }
            if (fa2.bt > 0) {
                fa2.getClass();
            }
            fu.a(bx2);
            cg.a(bx2, new StringBuffer(String.valueOf(fa2.cB.toUpperCase())).append(" Lv: ").append(fa2.by).toString(), n2 + n6 - 2, n3 + 24 - 10, 1, (byte)0);
            if (!fa2.ds) {
                o.j.a(bx2, new StringBuffer(String.valueOf(fa2.br)).append("/").append(fa2.bs).toString(), n2 + n6 / 2, n3 + 2, 2, true);
                return;
            }
            o o3 = o.j;
            if (fa.dt > 5) {
                o3 = o.m;
            }
            o3.a(bx2, new StringBuffer(String.valueOf(fa2.br)).append("/").append(fa2.bs).toString(), n2 + n6 / 2, n3 + 2, 2, true);
            return;
        }
        if (cn.i == null) return;
        if (cn.i != null) {
            if (cn.i.cu != 0) return;
        }
        fu.a(bx2);
        int n8 = fu.X / 2 - 20;
        int n9 = n4 = n8 / (S / 2);
        if (n4 < 0) {
            n9 = 1;
        }
        if (n9 == 1) {
            bx2.a(cg.ay, 0, 0, S, 9, 0, n2, n3 + 3, 0);
            bx2.a(cg.ay, 0, 9, S, 9, 0, n2, n3 + 15, 0);
        } else {
            bx2.a(cg.ay, 0, 0, S - 2, 9, 0, n2, n3 + 3, 0);
            bx2.a(cg.ay, 0, 9, S - 2, 9, 0, n2, n3 + 15, 0);
            bx2.a(cg.ay, 2, 0, S - 2, 9, 0, fu.X - S, n3 + 3, 0);
            bx2.a(cg.ay, 2, 9, S - 2, 9, 0, fu.X - S, n3 + 15, 0);
            n9 = (n8 - (S - 2 << 1)) / 5;
            if (n9 <= 0) {
                n9 = 1;
            }
            for (n4 = 0; n4 < n9 + 1; ++n4) {
                bx2.a(cg.ay, 10, 0, 15, 9, 0, S + n2 - 4 + n4 * 5, n3 + 3, 0);
                bx2.a(cg.ay, 10, 9, 15, 9, 0, S + n2 - 4 + n4 * 5, n3 + 15, 0);
            }
        }
        if (cn.i.br > 0) {
            l2 = cn.i.bs;
            n9 = (int)((long)cn.i.br * (long)n8 / l2);
            bx2.d(n8 - n9 + n2, n3 + 4, fu.X / 2 - (n8 - n9), 7);
            n9 = n4 = n8 / (T / 2);
            if (n4 < 0) {
                n9 = 1;
            }
            if (n9 == 1) {
                bx2.a(cg.ah, 0, 0, T, 7, 0, n2 + 1, n3 + 4, 0);
            } else {
                bx2.a(cg.ah, 0, 0, T - 2, 7, 0, n2 + 1, n3 + 4, 0);
                bx2.a(cg.ah, 2, 0, T - 2, 7, 0, fu.X - S, n3 + 4, 0);
                n9 = (n8 - (T - 2 << 1)) / 5;
                if (n9 <= 0) {
                    n9 = 1;
                }
                for (n4 = 0; n4 < n9 + 1; ++n4) {
                    bx2.a(cg.ah, 10, 0, 15, 7, 0, T + n2 - 2 + n4 * 5, n3 + 4, 0);
                }
            }
        }
        if (cn.i.bt > 0 && cn.i.bu > 0) {
            l2 = cn.i.bu;
            n9 = (int)((long)cn.i.bt * (long)n8 / l2);
            bx2.d(n8 - n9 + n2, n3 + 16, fu.X / 2 - (n8 - n9), 7);
            n9 = n4 = n8 / (T / 2);
            if (n4 < 0) {
                n9 = 1;
            }
            if (n9 == 1) {
                bx2.a(cg.ah, 0, 7, T, 7, 0, n2 + 1, n3 + 16, 0);
            } else {
                bx2.a(cg.ah, 0, 7, T - 2, 7, 0, n2 + 1, n3 + 16, 0);
                bx2.a(cg.ah, 2, 7, T - 2, 7, 0, fu.X - S, n3 + 16, 0);
                n9 = (n8 - (T - 2 << 1)) / 5;
                if (n9 <= 0) {
                    n9 = 1;
                }
                for (n4 = 0; n4 < n9 + 1; ++n4) {
                    bx2.a(cg.ah, 10, 7, 15, 7, 0, T + n2 - 2 + n4 * 5, n3 + 16, 0);
                }
            }
        }
        fu.a(bx2);
        cg.a(bx2, new StringBuffer(String.valueOf(cn.i.cB.toUpperCase())).append(" Lv: ").append(cn.i.by).toString(), n2 + n8 - 2, n3 + 24, 1, (byte)0);
        if (!cn.i.ds) {
            o.j.a(bx2, new StringBuffer(String.valueOf(cn.i.br)).append("/").append(cn.i.bs).toString(), n2 + n8 / 2, n3 + 2, 2, true);
        } else {
            o2 = o.j;
            if (fa.dt > 5) {
                o2 = o.m;
            }
            o2.a(bx2, new StringBuffer(String.valueOf(cn.i.br)).append("/").append(cn.i.bs).toString(), n2 + n8 / 2, n3 + 2, 2, true);
        }
        if (!cn.i.dr) {
            o.j.a(bx2, new StringBuffer(String.valueOf(cn.i.bt)).append("/").append(cn.i.bu).toString(), n2 + n8 / 2, n3 + 14, 2, false);
            return;
        }
        o2 = o.j;
        if (fa.dt > 5) {
            o2 = o.n;
        }
        o2.a(bx2, new StringBuffer(String.valueOf(cn.i.bt)).append("/").append(cn.i.bu).toString(), n2 + n8 / 2, n3 + 14, 2, true);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void c() {
        if (cn.k.c() <= 0) return;
        if (this.F == null) {
            int n2;
            this.F = (String)cn.k.a(0);
            if (this.F != null && this.F.trim().length() > 0) {
                fu.g.a(df.cA, menu.wc(), this.F, (byte)1, false);
            }
            this.ae = (n2 = cn.k.c()) < 2 ? 2 : (n2 < 5 ? 3 : 4);
            this.aa = 0;
            this.ac = o.j.a(this.F) + aj;
            if (this.ac >= aj) return;
            this.ac = aj;
            return;
        }
        if (this.aa >= this.ac) {
            ++this.ag;
            this.ag = 0;
            this.F = null;
            cn.k.b(0);
        }
        this.aa += this.ae;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void c(bx bx2) {
        int n2;
        int n3;
        block10: {
            block9: {
                n3 = 102;
                n2 = 8;
                if (fu.D) {
                    n3 = 90;
                    n2 = 7;
                }
                if (bq.t > 0 && !cn.aP) {
                    u.b(fu.aj / 4 % 2, n3, n2, 0, 3, bx2);
                }
                if (bq.u > 0 && !cn.aP) {
                    u.b(fu.aj / 4 % 2 + 2, n3, n2 + 14, 0, 3, bx2);
                }
                if (bq.o > -1) {
                    bx2.a(l, n3 + 1, n2 + 28, 3);
                }
                if (bq.A != 1) break block9;
                if (fu.aj % 200 >= 100) break block10;
                bx2.a(m, n3 + 1, n2 + 42, 3);
            }
            return;
        }
        o o2 = o.o;
        if (bq.g > 0 && (fu.ak - bq.j) / 1000L > 60L) {
            bq.j += 60000L;
            --bq.g;
        }
        o2.a(bx2, cf.a(bq.g), n3 - 7, n2 + 36, 0, false);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void c(bx bx2, int n2, int n3) {
        if (cn.aP) {
            return;
        }
        this.aY = cn.g.aY / cs.l;
        this.aZ = cn.g.aZ / cs.l;
        o.k.a(bx2, new StringBuffer(String.valueOf(this.aY)).append(":").append(this.aZ).toString(), n2, 0, 1, false);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final boolean c(int n2) {
        if (cf.b(n2)) return true;
        if (cf.g(n2)) return true;
        return false;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void d() {
        if (cn.l.c() <= 0) return;
        if (this.H == null) {
            this.H = (String)cn.l.a(0);
            int n2 = cn.l.c();
            this.af = n2 < 2 ? 2 : (n2 < 5 ? 3 : 4);
            this.ab = 0;
            this.ad = o.f.a(this.H) + aj;
            if (this.ad >= aj) return;
            this.ad = aj;
            return;
        }
        if (this.ab >= this.ad) {
            this.H = null;
            cn.l.b(0);
        }
        this.ab += this.af;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void d(bx bx2) {
        int n2;
        int n3;
        if (cn.aP) {
            return;
        }
        if (!K) {
            if (I) return;
        }
        if (cn.i == null) return;
        int n4 = O;
        if (cf.k()) {
            n3 = fu.X;
            n2 = fu.ac + 2;
            n4 = n3 - 62;
        } else {
            n2 = 2;
        }
        fa fa2 = cn.i;
        if (fa2.cu == 3) {
            cg.a(bx2, fa2.cB, n4 + 48, n2 + 2, 1, fa2.cs);
        } else if (fa2.cu == 0 || fa2.cu == 1) {
            if (fa2.cO != null && fa2.cy == 0) {
                fa2.a(bx2, n4 + 48 - (o.f.a(fa2.cB) + 1) / 2, n2 + 7, 2);
                n2 += 12;
            }
            if (fa2.cu == 1) {
                byte by2 = fa2.cs;
                cg.a(bx2, fa2.cB, n4 + 48, n2 + 2, 1, (byte)7, by2);
            } else {
                cg.a(bx2, fa2.cB, n4 + 48, n2 + 2, 1);
            }
            cg.a(bx2, new StringBuffer(String.valueOf(df.ai)).append(fa2.by).toString(), n4 + 48, (n2 += 10) + 2, 1, (byte)7, fa2.cs);
        } else {
            cg.a(bx2, fa2.cB, n4 + 48, n2 + 2, 1);
        }
        if (fa2.cu != 0 && fa2.cu != 1) {
            if (fa2.cu != 2) return;
        }
        bx2.a(cg.az, n4 - 4, n2 + 14, 0);
        if (fa2.bs > 0 && fa2.br > 0) {
            int n5 = (int)(50L * (long)fa2.br / (long)fa2.bs);
            if (n5 <= 0) {
                n3 = 1;
            } else {
                n3 = n5;
                if (n5 > 50) {
                    n3 = 50;
                }
            }
            bx2.a(cg.aA, 0, 0, n3 + 1, 7, 0, n4 - 4, n2 + 14, 0);
        }
        o.j.a(bx2, new StringBuffer(String.valueOf(fa2.br)).append("/").append(fa2.bs).toString(), n4 + 48, n2 + 20, 1, false);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void e() {
        if (this.G != null) {
            ++this.c;
            if (this.c >= 120) {
                this.c = 0;
                this.G = null;
            }
            if (this.d > 0) {
                this.d -= 2;
            }
        }
        if (!fu.B && C > 0) {
            int n2;
            C = n2 = C + 1;
            if (n2 > 8) {
                C = 0;
                bq.d = n2 = bq.d + 1;
                if (n2 > 2) {
                    bq.d = 0;
                }
            }
        }
        if (au <= 0) return;
        if (au == 20) {
            aw = 10;
        } else if (au < 20 && aw > -20) {
            aw -= 4;
        }
        if (ax > -30) {
            ax += aw;
            return;
        }
        au = 0;
    }

    public final void e(bx bx2) {
        if (this.aK != null || this.aI > 0) {
            fu.a(bx2);
            int n2 = fu.Z - aJ / 2;
            int n3 = 2;
            if (fu.aj % 16 > 7) {
                n3 = 12;
            }
            cg.b(bx2, n2, -5, aJ, this.aI + 5, n3);
            if (this.aK != null) {
                x.b(this.aK.b << 1, n2 + 20, this.aI - 35 + 17 + 3, 0, 3, bx2);
                o.f.a(bx2, this.aK.e, n2 + 35, this.aI - 35 + 5, 0, false);
                o.j.a(bx2, this.aK.f, n2 + 42, this.aI - 35 + 18, 0, false);
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void f() {
        if (fg.h.c() <= 0) {
            if (this.aI <= 0) return;
            this.aI -= 20;
            return;
        }
        if (this.aK == null) {
            this.aK = (fn)fg.h.a(0);
            this.aH = 100;
            this.aI = 0;
        } else {
            --this.aH;
            if (this.aH <= 0) {
                this.aK = null;
                fg.h.b(0);
            }
            if (this.aI < 35) {
                this.aI += 10;
            }
            if (this.aI > 35) {
                this.aI = 35;
            }
        }
        if (fu.b(fu.Z - aJ / 2, 0, aJ, 35)) {
            fn fn2 = fg.a(this.aK.e, (byte)this.aK.b);
            if (fn2 != null) {
                fg.a(false, fn2);
            }
            if (this.aH > 40) {
                this.aH = 40;
            }
            fu.T = false;
        }
        if (!fu.am[11]) return;
        fu.d(11);
        int n2 = fg.b(this.aK.e, (byte)this.aK.b);
        if (n2 >= 0) {
            fu.h.b = n2;
        }
        fu.h.g();
        fu.h.a(fu.a);
    }

    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final void f(bx bx2) {
        int n2;
        block54: {
            Object object;
            int n3;
            int n4;
            int n5;
            block53: {
                block51: {
                    block50: {
                        bw bw2;
                        ao ao2;
                        block52: {
                            if (!fu.B) {
                                return;
                            }
                            n2 = 0;
                            while (true) {
                                if (n2 >= B.length) {
                                    if (cn.g.cF == 4) return;
                                    if (!I) break;
                                    this.a(bx2);
                                    return;
                                }
                                if (n2 != 3 || !I) {
                                    n4 = n5 = 0;
                                    if (as > 0) {
                                        n4 = n5;
                                        if (at == n2 + 100) {
                                            n4 = 1;
                                        }
                                    }
                                    if (cn.g.cF != 4) {
                                        int n6;
                                        n3 = B[n2][0];
                                        int n7 = B[n2][1];
                                        if (n2 == 0 || n2 == 1 || n2 == 4) {
                                            // empty if block
                                        }
                                        n5 = n6 = 1;
                                        if (n2 == 0) {
                                            n5 = n6;
                                            if (cn.g.by > 10) {
                                                n5 = 0;
                                            }
                                        }
                                        if (n5 != 0) {
                                            if (n2 != 1) {
                                                bx2.a(k[n2], 0, ar[n2][1] * n4, ar[n2][0], ar[n2][1], 0, n3, n7, 0);
                                            } else {
                                                bx2.a(k[n2], 0, 0, ar[n2][0], ar[n2][1], 0, n3, n7, 0);
                                                if (this.aL != -1L && dx.a() - this.aL >= 100L) {
                                                    if (fu.aj % 2 == 0) {
                                                        ++this.aM;
                                                    }
                                                    if (this.aM >= ar[n2][1]) {
                                                        this.aM = ar[n2][1];
                                                    }
                                                }
                                                bx2.d(n3, n7, ar[n2][0], this.aM);
                                                bx2.a(k[n2], 0, ar[n2][1], ar[n2][0], ar[n2][1], 0, n3, n7, 0);
                                                fu.a(bx2);
                                            }
                                        }
                                    }
                                }
                                ++n2;
                            }
                            bx2.a(ak[0], e, f, 3);
                            n2 = 0;
                            while (true) {
                                if (n2 >= 4) {
                                    n2 = as > 0 && at == 5 ? 1 : 0;
                                    bx2.a(cg.ap, D, E, 3);
                                    if (C != 0) break block50;
                                    if (cn.i == null || cn.i.cx != 2) break;
                                    break block51;
                                }
                                if (as > 0 && this.an[n2] == at) {
                                    aq aq2 = ak[2];
                                    n5 = this.am[n2];
                                    n4 = n2 > 1 ? 4 : 0;
                                    bx2.a(aq2, 0, 0, 32, 56, n5 + n4, aq[n2][0], aq[n2][1], 3);
                                }
                                ++n2;
                            }
                            ao2 = bq.w[bq.d][2];
                            if (!cn.g.y()) break block52;
                            bx2.a(cg.at, D, E, 3);
                            break block53;
                        }
                        if (ao2 != null && ao2.b == 0) {
                            ew ew2 = ct.c(ao2.a);
                            if (ew2 != null) {
                                ew2.a(bx2, D, E, 3);
                            }
                            break block53;
                        } else if (ao2 != null && ao2.b == ao.f && (bw2 = bw.a(4, ao2.a)) != null) {
                            bw2.a(bx2, D, E, fm.aM, 0, 3);
                        }
                        break block53;
                    }
                    cf.m(bx2);
                    break block54;
                }
                n2 = 0;
                while (n2 < 5) {
                    int n8;
                    n4 = n5 = 0;
                    if (as > 0) {
                        n4 = n5;
                        if (at == z[n2]) {
                            n4 = 1;
                        }
                    }
                    if (n2 == 2) {
                        n5 = D;
                        n8 = E;
                    } else {
                        int[][] nArray = ap;
                        n5 = n2 > 2 ? 1 : 0;
                        n8 = nArray[n2 - n5][0];
                        int[][] nArray2 = ap;
                        n5 = n2 > 2 ? 1 : 0;
                        int n9 = nArray2[n2 - n5][1];
                        n5 = n8;
                        n8 = n9;
                    }
                    bx2.a(al[1], 0, n4, 50, 50, 0, n5, n8, 3);
                    bx2.a(cg.ap, n5, n8, 3);
                    cg.a(bx2, new StringBuffer(String.valueOf(z[n2])).toString(), n5, n8 - 5, 2);
                    ++n2;
                }
                return;
            }
            n4 = 0;
            while (n4 < ap.length) {
                int n10;
                n5 = n10 = 0;
                if (as > 0) {
                    n5 = n10;
                    if (at == ao[n4]) {
                        n5 = 1;
                    }
                }
                bx2.a(al[1], 0, n5 * 50, 50, 50, 0, ap[n4][0], ap[n4][1], 3);
                bx2.a(cg.ap, ap[n4][0], ap[n4][1], 3);
                ao[] aoArray = bq.w[bq.d];
                n5 = n4 > 1 ? 1 : 0;
                object = aoArray[n5 + n4];
                if (object != null && ((ao)object).b == 0) {
                    ew ew3 = ct.c(((ao)object).a);
                    if (ew3 != null) {
                        ew3.a(bx2, ap[n4][0], ap[n4][1], 3);
                    }
                } else if (object != null && ((ao)object).b == ao.f && fp.d) {
                    bw bw3 = bw.a(4, ((ao)object).a);
                    if (bw3 != null) {
                        if (fp.d) {
                            bw3.a(bx2, ap[n4][0], ap[n4][1], fm.aM, 0, 3);
                        }
                    } else {
                        ((ao)object).a(0, ao.d, (byte)0);
                        j.a((byte)1, false);
                        j.a((byte)0, false);
                    }
                }
                ++n4;
            }
            for (n4 = 0; n4 < 5; ++n4) {
                void var8_29;
                bw bw4;
                int n11;
                ao ao3 = bq.w[bq.d][n4];
                if (ao3 == null || ao3.b == ao.d) continue;
                if (n4 == 2) {
                    n11 = D;
                    n5 = E;
                } else {
                    object = ap;
                    n5 = n4 > 2 ? 1 : 0;
                    n11 = object[n4 - n5][0];
                    object = ap;
                    n5 = n4 > 2 ? 1 : 0;
                    n5 = object[n4 - n5][1];
                }
                if (ao3 != null && ao3.b == 0) {
                    ad ad2 = bq.r[ao3.a];
                } else if (ao3 != null && ao3.b == ao.f && fp.d && (bw4 = bw.a(4, ao3.a)) != null && bw4.L < 2) {
                    ad ad3 = bq.s[bw4.L];
                } else {
                    Object var8_37 = null;
                }
                if (var8_29 == null || var8_29.c <= 0) continue;
                if (var8_29.b > 0) {
                    void var8_31;
                    int n12 = n3 = var8_29.b * 20 / var8_29.c;
                    if (n3 < 1) {
                        n12 = 1;
                    }
                    bx2.a(cg.am, 0, 0, 20, n12, 0, n11 - 10, n5 - 10, 0);
                    n12 = var8_29.b / 1000;
                    if (n12 == 0) {
                        String string = new StringBuffer("0.").append(var8_29.b % 1000 / 100).toString();
                    } else {
                        String string = new StringBuffer().append(n12).toString();
                    }
                    o.f.a(bx2, (String)var8_31, n11, n5 - 5, 2, false);
                    continue;
                }
                if (var8_29.b <= -150) continue;
                bx2.a(-1118516);
                bx2.a(n11 - 10, n5 - 10, 20, 20, 4, 4);
            }
        }
        bx2.a(al[0], 0, n2 * 50, 50, 50, 0, D, E, 3);
    }

    /*
     * Unable to fully structure code
     */
    public final void g() {
        block69: {
            block88: {
                block70: {
                    block62: {
                        block61: {
                            block93: {
                                block64: {
                                    block91: {
                                        block92: {
                                            block65: {
                                                block67: {
                                                    block66: {
                                                        block63: {
                                                            block68: {
                                                                block60: {
                                                                    block86: {
                                                                        block81: {
                                                                            block85: {
                                                                                block84: {
                                                                                    block82: {
                                                                                        block71: {
                                                                                            block80: {
                                                                                                block59: {
                                                                                                    block78: {
                                                                                                        block58: {
                                                                                                            block57: {
                                                                                                                block75: {
                                                                                                                    block72: {
                                                                                                                        block74: {
                                                                                                                            block73: {
                                                                                                                                if (cf.as > 0) {
                                                                                                                                    --cf.as;
                                                                                                                                }
                                                                                                                                if (cf.C > 0) {
                                                                                                                                    cf.C = var1_1 = cf.C + 1;
                                                                                                                                    if (var1_1 > 6) {
                                                                                                                                        cf.C = 0;
                                                                                                                                        bq.d = var1_1 = bq.d + 1;
                                                                                                                                        if (var1_1 > 2) {
                                                                                                                                            bq.d = 0;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                if (cs.i == cs.j) lbl-1000:
                                                                                                                                // 6 sources

                                                                                                                                {
                                                                                                                                    return;
                                                                                                                                }
                                                                                                                                var2_2 = 1;
                                                                                                                                if (!fu.T) break block71;
                                                                                                                                if (!cf.I) break block72;
                                                                                                                                if (!fu.c(cf.aD + 11 - cf.az / 2, cf.aE + 11 - cf.az / 2, cf.az * 5, cf.az)) ** GOTO lbl67
                                                                                                                                var3_3 = (fu.af - cf.aD + 11) / cf.az;
                                                                                                                                fu.T = false;
                                                                                                                                if (var3_3 < 0 || var3_3 >= bq.w[bq.d].length) ** GOTO lbl67
                                                                                                                                var4_4 = bq.w[bq.d][var3_3];
                                                                                                                                if (!cf.I) break block73;
                                                                                                                                if (var4_4.b != 0) break block74;
                                                                                                                                if (cn.i != null) {
                                                                                                                                    cn.g.a(var3_3, false);
                                                                                                                                }
                                                                                                                            }
lbl26:
                                                                                                                            // 2 sources

                                                                                                                            while (true) {
                                                                                                                                cf.as = 3;
                                                                                                                                var1_1 = 0;
lbl29:
                                                                                                                                // 4 sources

                                                                                                                                while (fu.T) {
                                                                                                                                    var3_3 = 0;
lbl31:
                                                                                                                                    // 2 sources

                                                                                                                                    while (true) {
                                                                                                                                        if (var3_3 < cf.B.length) break block57;
                                                                                                                                        var3_3 = var1_1;
lbl34:
                                                                                                                                        // 2 sources

                                                                                                                                        while (true) {
                                                                                                                                            fm.g();
                                                                                                                                            if (!fu.c(0, fm.g().P, 90, 35)) break block58;
                                                                                                                                            fu.T = false;
                                                                                                                                            this.f(0);
                                                                                                                                            ** GOTO lbl-1000
                                                                                                                                            break;
                                                                                                                                        }
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                }
                                                                                                                                ** GOTO lbl105
                                                                                                                                break;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        if (var3_3 == 2) {
                                                                                                                            cf.at = 5;
lbl45:
                                                                                                                            // 2 sources

                                                                                                                            while (true) {
                                                                                                                                fu.al[cf.at + 20] = true;
                                                                                                                                ** continue;
                                                                                                                                break;
                                                                                                                            }
                                                                                                                        }
                                                                                                                        var4_4 = cf.ao;
                                                                                                                        var1_1 = var3_3;
                                                                                                                        if (var3_3 > 1) {
                                                                                                                            var1_1 = var3_3 - 1;
                                                                                                                        }
                                                                                                                        cf.at = (int)var4_4[var1_1];
                                                                                                                        ** while (true)
                                                                                                                    }
                                                                                                                    if (!fu.c(cf.D - cf.aA / 2, cf.E - cf.aA / 2, cf.aA, cf.aA)) break block75;
                                                                                                                    fu.T = false;
                                                                                                                    cf.at = 5;
                                                                                                                    cf.as = 3;
                                                                                                                    fu.al[25] = true;
                                                                                                                    fu.al[5] = true;
                                                                                                                    var1_1 = 0;
                                                                                                                    ** GOTO lbl29
                                                                                                                }
                                                                                                                var1_1 = 0;
                                                                                                                while (true) {
                                                                                                                    block77: {
                                                                                                                        block76: {
                                                                                                                            if (var1_1 < cf.ap.length) break block76;
lbl67:
                                                                                                                            // 3 sources

                                                                                                                            var1_1 = 1;
                                                                                                                            ** GOTO lbl29
                                                                                                                        }
                                                                                                                        if (!fu.c(cf.ap[var1_1][0] - cf.az / 2, cf.ap[var1_1][1] - cf.az / 2, cf.az, cf.az)) break block77;
                                                                                                                        fu.T = false;
                                                                                                                        cf.at = cf.ao[var1_1];
                                                                                                                        fu.al[cf.at + 20] = true;
                                                                                                                        cf.as = 3;
                                                                                                                        var1_1 = 0;
                                                                                                                        ** GOTO lbl29
                                                                                                                    }
                                                                                                                    ++var1_1;
                                                                                                                }
                                                                                                            }
                                                                                                            if ((var3_3 != 3 || !cf.I) && fu.c(cf.B[var3_3][0] - 2, cf.B[var3_3][1] - 2, cf.ar[var3_3][0] + 4, cf.ar[var3_3][1] + 4)) {
                                                                                                                fu.T = false;
                                                                                                                if (var3_3 == 1 && this.aL == -1L) {
                                                                                                                    this.aL = dx.a();
                                                                                                                }
                                                                                                                this.f(var3_3);
                                                                                                                var3_3 = 0;
                                                                                                                ** continue;
                                                                                                            }
                                                                                                            ++var3_3;
                                                                                                            ** while (true)
                                                                                                        }
                                                                                                        if (fu.c(cf.g - 4, cf.h - 4, 24, 20)) {
                                                                                                            fu.T = false;
                                                                                                            this.f(-1);
                                                                                                        }
                                                                                                        if (!fu.c(fu.X - 50, fu.r.b * ey.c - 8, 50, 30)) break block78;
                                                                                                        fu.T = false;
                                                                                                        this.f(-2);
lbl97:
                                                                                                        // 3 sources

                                                                                                        while (true) {
                                                                                                            if (fu.c(95, 0, 24, 40)) {
                                                                                                                fu.T = false;
                                                                                                                this.f(-3);
                                                                                                            }
                                                                                                            var1_1 = 0;
lbl102:
                                                                                                            // 2 sources

                                                                                                            while (true) {
                                                                                                                if (var1_1 < cs.a.c()) break block59;
                                                                                                                var1_1 = var3_3;
lbl105:
                                                                                                                // 11 sources

                                                                                                                while (true) {
                                                                                                                    block79: {
                                                                                                                        if (var1_1 == 0) break block79;
                                                                                                                        if (!fu.T) ** GOTO lbl268
                                                                                                                        if (cf.I || !fu.c(cf.D - cf.aC - 25, cf.E - cf.aC - 25, (cf.aC << 1) + 50, (cf.aC << 1) + 50) && !fu.c(cf.e - cf.j - 30, cf.f - cf.j - 30, (cf.j << 1) + 60, (cf.j << 1) + 60) || cn.g.cF == 4) break block60;
                                                                                                                        fu.T = false;
                                                                                                                        fu.R = false;
                                                                                                                    }
lbl112:
                                                                                                                    // 6 sources

                                                                                                                    while (true) {
                                                                                                                        if (!cf.I || fu.a != fu.c) ** GOTO lbl-1000
                                                                                                                        if (!fu.U) break block61;
                                                                                                                        if (!(cn.M || ak.e(fu.af - fu.ah) <= 36 && ak.e(fu.ag - fu.ai) <= 36)) {
                                                                                                                            cn.M = true;
                                                                                                                        }
                                                                                                                        cn.O = fu.af - fu.ah;
                                                                                                                        cn.P = fu.ag - fu.ai;
                                                                                                                        cn.S = 40;
                                                                                                                        ** GOTO lbl-1000
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    break;
                                                                                                                }
                                                                                                                break;
                                                                                                            }
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                    if (!fu.c(fu.X - fu.r.a * ey.c, 0, fu.r.a * ey.c, fu.r.b * ey.c) || cn.aP) ** GOTO lbl97
                                                                                                    fu.T = false;
                                                                                                    this.f(-4);
                                                                                                    ** while (true)
                                                                                                }
                                                                                                var4_4 = (eo)cs.a.a(var1_1);
                                                                                                if (!fu.c(var4_4.a - p.d.a - 12, var4_4.b - p.d.b - 12, 24, 24)) break block80;
                                                                                                cn.g.bf = cn.g.aY;
                                                                                                cn.g.bg = cn.g.aZ;
                                                                                                this.aN = fu.c.a(var4_4.a / cs.l, var4_4.b / cs.l, cn.g.aY / cs.l, cn.g.aZ / cs.l, 16);
                                                                                                if (this.aN != null && this.aN.length > 16) {
                                                                                                    this.aN = null;
                                                                                                }
                                                                                                cn.g.cN = this.aN;
                                                                                                bq.O = var4_4.a;
                                                                                                bq.P = var4_4.b;
                                                                                                bq.Q = 9;
                                                                                                fu.T = false;
                                                                                                var1_1 = var3_3;
                                                                                                if (bq.o == 1) {
                                                                                                    bq.o_();
                                                                                                    var1_1 = var3_3;
                                                                                                }
                                                                                                ** GOTO lbl105
                                                                                            }
                                                                                            ++var1_1;
                                                                                            ** while (true)
                                                                                        }
                                                                                        if (cf.I) break block81;
                                                                                        if (fu.R) break block82;
                                                                                        var1_1 = var2_2;
                                                                                        if (!fu.U) ** GOTO lbl105
                                                                                    }
                                                                                    var1_1 = 0;
                                                                                    block11: while (true) {
                                                                                        block83: {
                                                                                            if (var1_1 < cf.B.length) break block83;
lbl156:
                                                                                            // 2 sources

                                                                                            while (true) {
                                                                                                var1_1 = var2_2;
                                                                                                if (!fu.d(cf.e - cf.j * 2, cf.f - cf.j * 2, cf.j << 2, cf.j << 2)) ** GOTO lbl105
                                                                                                var1_1 = ak.a(fu.af - cf.e, fu.ag - cf.f);
                                                                                                if (var1_1 <= 45 || var1_1 > 135) break block11;
                                                                                                var1_1 = 3;
lbl162:
                                                                                                // 4 sources

                                                                                                while (true) {
                                                                                                    fu.m();
                                                                                                    fu.R = true;
                                                                                                    fu.T = false;
                                                                                                    cf.at = this.an[var1_1];
                                                                                                    fu.am[cf.at] = true;
                                                                                                    cf.as = 3;
                                                                                                    var1_1 = var3_3 = 0;
                                                                                                    if (bq.o != 1) ** GOTO lbl105
                                                                                                    bq.o_();
                                                                                                    var1_1 = var3_3;
                                                                                                    ** GOTO lbl105
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            }
                                                                                        }
                                                                                        if (fu.c(cf.B[var1_1][0] - 4, cf.B[var1_1][1] - 4, cf.ar[var1_1][0] + 8, cf.ar[var1_1][1] + 8)) {
                                                                                            if (var1_1 == 1 && this.aL == -1L) {
                                                                                                this.aL = dx.a();
                                                                                            }
                                                                                            cf.at = var1_1 + 100;
                                                                                            cf.as = 3;
                                                                                            ** continue;
                                                                                        }
                                                                                        ++var1_1;
                                                                                    }
                                                                                    if (var1_1 <= 135 || var1_1 > 225) break block84;
                                                                                    var1_1 = 0;
                                                                                    ** GOTO lbl162
                                                                                }
                                                                                if (var1_1 <= 225 || var1_1 > 315) break block85;
                                                                                var1_1 = 2;
                                                                                ** GOTO lbl162
                                                                            }
                                                                            var1_1 = 1;
                                                                            ** while (true)
                                                                        }
                                                                        var1_1 = var2_2;
                                                                        if (!cf.I) ** GOTO lbl105
                                                                        if (fu.R) break block86;
                                                                        var1_1 = var2_2;
                                                                        if (!fu.U) ** GOTO lbl105
                                                                    }
                                                                    var3_3 = 0;
                                                                    while (true) {
                                                                        var1_1 = var2_2;
                                                                        if (var3_3 >= cf.B.length) ** GOTO lbl105
                                                                        if (fu.c(cf.B[var3_3][0] - 4, cf.B[var3_3][1] - 4, cf.ar[var3_3][0] + 8, cf.ar[var3_3][1] + 8)) {
                                                                            if (var3_3 == 1 && this.aL == -1L) {
                                                                                this.aL = dx.a();
                                                                            }
                                                                            cf.at = var3_3 + 100;
                                                                            cf.as = 3;
                                                                            var1_1 = var2_2;
                                                                            ** continue;
                                                                        }
                                                                        ++var3_3;
                                                                    }
                                                                }
                                                                var5_5 = fu.af + p.d.a;
                                                                var6_6 = fu.ag + p.d.b;
                                                                var7_7 = null;
                                                                if (cn.i != null && cn.i.cx == 2) ** GOTO lbl239
                                                                var7_7 = null;
                                                                var4_4 = null;
                                                                var1_1 = 40;
                                                                var3_3 = 0;
                                                                var2_2 = 0;
                                                                block15: while (true) {
                                                                    block87: {
                                                                        if (var2_2 < cn.j.c()) break block87;
                                                                        if (var3_3 == 0 || var7_7 != null) break block62;
                                                                        cf.aQ.d();
lbl227:
                                                                        // 2 sources

                                                                        while (true) {
                                                                            if (var4_4 == null) break block63;
                                                                            cf.aQ.a(var4_4);
lbl230:
                                                                            // 3 sources

                                                                            while (true) {
                                                                                var7_7 = var4_4;
                                                                                if (var4_4 != null) {
                                                                                    var7_7 = var4_4;
                                                                                    if (var4_4.cu != 1) {
                                                                                        var7_7 = var4_4;
                                                                                        if (bq.o == 1) {
                                                                                            bq.o_();
                                                                                            var7_7 = var4_4;
                                                                                        }
                                                                                    }
                                                                                }
lbl239:
                                                                                // 8 sources

                                                                                if (!this.aP || !fu.B) break block64;
                                                                                if (var7_7 == null) break block65;
                                                                                if (!var7_7.b() || cf.e(fu.q.d) && !var7_7.e_() && var7_7.cu == 0) ** GOTO lbl112
                                                                                var7_7.dl = 5;
                                                                                cn.i = var7_7;
                                                                                fu.T = false;
                                                                                cn.g.m_();
                                                                                cf.K = true;
                                                                                var2_2 = cn.g.ct;
                                                                                var3_3 = cn.i.ct;
                                                                                var8_12 = cn.i.cu;
                                                                                var9_8 = cn.i.br;
                                                                                if (cn.i.cu != 1) break block66;
                                                                                var1_1 = 0;
lbl253:
                                                                                // 2 sources

                                                                                while (true) {
                                                                                    cn.a(68, var2_2, (byte)0, var3_3, var8_12, 0, var9_8, (byte)var1_1);
                                                                                    this.aN = null;
                                                                                    if (fu.T) {
                                                                                        var1_1 = fu.q.a(var5_5, var6_6);
                                                                                        if (var1_1 == -1 || var1_1 == 1) break block67;
                                                                                        cn.g.bf = cn.g.aY;
                                                                                        cn.g.bg = cn.g.aZ;
                                                                                        this.aN = fu.c.a(var5_5 / cs.l, var6_6 / cs.l, cn.g.aY / cs.l, cn.g.aZ / cs.l, 100);
                                                                                        if (this.aN != null && this.aN.length > 100) {
                                                                                            this.aN = null;
                                                                                        }
                                                                                        this.aO = 3;
                                                                                        fu.T = false;
                                                                                        bq.O = var5_5;
                                                                                        bq.P = var6_6;
                                                                                    }
lbl268:
                                                                                    // 8 sources

                                                                                    while (true) {
                                                                                        if (!cf.I || this.aO <= 0) ** GOTO lbl112
                                                                                        if (this.aO == 1 && this.aN != null && cn.g.cF != 4 && cn.g.cF != 2 && cn.g.M == null) {
                                                                                            cn.g.cl = 0;
                                                                                            cn.g.cm = 0;
                                                                                            if (cn.g.cN != null) {
                                                                                                cn.g.cI = 1;
                                                                                            }
                                                                                            cn.g.u();
                                                                                            cn.g.cN = this.aN;
                                                                                            this.aN = null;
                                                                                            bq.Q = 9;
                                                                                            if (bq.h <= 0 && bq.o == 1) {
                                                                                                bq.o_();
                                                                                            }
                                                                                        }
                                                                                        --this.aO;
                                                                                        ** GOTO lbl112
                                                                                        break;
                                                                                    }
                                                                                    break;
                                                                                }
                                                                                break;
                                                                            }
                                                                            break;
                                                                        }
                                                                    }
                                                                    var10_9 = (fa)cn.j.a(var2_2);
                                                                    if (!cn.r.c(fu.q.d)) break;
                                                                    if ((var10_9.cv == cn.g.cv || var10_9 == null || var10_9 == cn.g || var10_9.cu == 9 || var10_9.x() || var10_9.cu == 10 || var10_9.bI) && var10_9.cu != 2) lbl-1000:
                                                                    // 4 sources

                                                                    {
                                                                        while (true) {
                                                                            ++var2_2;
                                                                            continue block15;
                                                                            break;
                                                                        }
                                                                    }
                                                                    break block68;
                                                                    break;
                                                                }
                                                                if (var10_9 == null || var10_9 == cn.g || var10_9.cu == 9 || var10_9.bI || var10_9.cu == 10 || var10_9.x()) ** GOTO lbl-1000
                                                            }
                                                            if (var10_9.cF == 4 && var10_9.cu == 1 || (var11_10 = fa.c(var5_5, var6_6, var10_9.aY, var10_9.aZ - var10_9.be / 4)) >= var1_1 && (!cs.a() || var10_9.cu != 2 || var11_10 >= 40 || !bq.V)) ** GOTO lbl-1000
                                                            if (var3_3 != 0) break block88;
                                                            var3_3 = 1;
                                                            var12_11 = var10_9;
lbl297:
                                                            // 2 sources

                                                            while (true) {
                                                                var9_8 = 0;
                                                                while (true) {
                                                                    block90: {
                                                                        block89: {
                                                                            if (var9_8 < cf.aQ.c()) break block89;
                                                                            var9_8 = 1;
lbl302:
                                                                            // 2 sources

                                                                            while (var9_8 != 0) {
                                                                                var4_4 = var10_9;
                                                                                var1_1 = var11_10;
lbl305:
                                                                                // 2 sources

                                                                                while (var10_9.cu == 2 && bq.V) {
                                                                                    cf.aQ.a(var4_4);
                                                                                    bq.V = false;
                                                                                    bq.W = 0;
                                                                                    ** GOTO lbl230
                                                                                }
                                                                                break block69;
                                                                            }
                                                                            break block70;
                                                                        }
                                                                        var4_4 = (fa)cf.aQ.a(var9_8);
                                                                        if (var4_4 == null || var10_9.ct != var4_4.ct) break block90;
                                                                        var9_8 = 0;
                                                                        ** GOTO lbl302
                                                                    }
                                                                    ++var9_8;
                                                                }
                                                                break;
                                                            }
                                                        }
                                                        cf.aQ.d();
                                                        ** while (true)
                                                    }
                                                    var1_1 = 1;
                                                    ** while (true)
                                                }
                                                this.aN = null;
                                                ** GOTO lbl268
                                            }
                                            if (cn.g.cF == 4) ** GOTO lbl112
                                            var1_1 = fu.q.a(var5_5, var6_6);
                                            if (var1_1 == -1 || var1_1 == 1) break block91;
                                            cn.g.bf = cn.g.aY;
                                            cn.g.bg = cn.g.aZ;
                                            this.aN = fu.c.a(var5_5 / cs.l, var6_6 / cs.l, cn.g.aY / cs.l, cn.g.aZ / cs.l, 100);
                                            if (this.aN != null && this.aN.length > 100) {
                                                this.aN = null;
                                            }
                                            if (cn.g.cN == null) break block92;
                                            this.aO = 1;
lbl340:
                                            // 2 sources

                                            while (true) {
                                                fu.T = false;
                                                bq.O = var5_5;
                                                bq.P = var6_6;
                                                ** GOTO lbl268
                                                break;
                                            }
                                        }
                                        this.aO = 3;
                                        ** while (true)
                                    }
                                    this.aN = null;
lbl350:
                                    // 3 sources

                                    while (true) {
                                        fu.T = false;
                                        ** GOTO lbl268
                                        break;
                                    }
                                }
                                if (!(cf.I || var7_7 == null || var7_7.cu == 9 || var7_7.cu == 10 || var7_7.x() || var7_7.bI)) ** break;
                                ** while (true)
                                cf.aQ.d();
                                if (cn.i != var7_7) break block93;
                                if (bq.w[bq.d][2].b == 0) {
                                    fu.al[25] = true;
                                    fu.al[5] = true;
                                }
                                this.aO = 0;
                                this.aN = null;
                                ** GOTO lbl350
                            }
                            if (var7_7.b()) ** break;
                            ** while (true)
                            var7_7.dl = 5;
                            cn.i = var7_7;
                            ** while (true)
                        }
                        if (!fu.R) ** GOTO lbl-1000
                        cn.Q = p.d.a;
                        cn.R = p.d.b;
                        cn.O = 0;
                        cn.P = 0;
                        ** while (true)
                    }
                    var4_4 = var7_7;
                    ** while (true)
                }
                var4_4 = var7_7;
                ** GOTO lbl305
            }
            var12_11 = var4_4;
            ** while (true)
        }
        var7_7 = var4_4;
        var4_4 = var12_11;
        ** while (true)
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void i(bx bx2) {
        if (fu.q.d == 19) {
            if (this.W == null) {
                this.W = new dr(50, 1080, 96, 0, 0, 1, 0);
                return;
            }
            this.W.a();
            if (!this.V) {
                this.W.a(bx2);
                return;
            }
            dr dr2 = this.W;
            dr2.h += 2;
            this.W.a(bx2);
            cn.g.bk = 0;
            cn.g.cF = 0;
            cn.g.cG = 3;
            cn.g.aY = this.W.h + 30;
            cn.g.aZ = this.W.i - 40;
            cn.g.J();
            cn.g.c(bx2, -1);
            if (this.W.h <= 1200) return;
            n.b().a = 1;
            n.b().c();
            return;
        }
        if (fu.q.d != 67) return;
        if (this.W == null) {
            this.W = new dr(50, 360, 672, 0, 0, 1, 0);
            return;
        }
        this.W.a();
        if (!this.V) {
            this.W.a(bx2);
            return;
        }
        dr dr3 = this.W;
        dr3.h += 2;
        this.W.a(bx2);
        cn.g.bk = 0;
        cn.g.cF = 0;
        cn.g.cG = 3;
        cn.g.aY = this.W.h + 30;
        cn.g.aZ = this.W.i - 40;
        cn.g.J();
        cn.g.c(bx2, -1);
        if (this.W.h <= 480) return;
        n.b().a = (byte)3;
        n.b().c();
    }

    public final void k(bx bx2) {
        if (cf.k() && Y != -1) {
            fe fe2 = bk.i((short)Y);
            if (fe2.a != null) {
                cg.a(bx2, Z.toUpperCase(), fu.X / 2, 5, 2, (byte)0);
                bx2.a(fe2.a, fu.X / 2 + o.i.a(Z), 10, 3);
            }
        }
    }

    public final void m() {
        this.W = null;
        this.V = false;
    }
}

