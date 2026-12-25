/*
 * Decompiled with CFR 0.152.
 */
public class dg {
    public short a = (short)-1;
    public short b = (short)-1;
    int c = 0;
    int d = 0;
    int e = 0;
    int f = 0;
    int g = 2;
    int h = 2;
    int i;
    int j;
    public int k;
    public int l;
    public int m;
    public int n = 22;
    boolean o;
    public static int p = 55;
    public static int q = eq.af - 55;
    public static int r;
    public static int s;
    public static int t;
    public static int u;
    public static int v;
    public static int w;
    public static int x;
    public static int y;
    public static p[] z;
    public static p[] A;
    public static p[] B;
    public static p C;
    public static p D;
    public static p E;
    public static p F;
    public static p G;
    public static fd H;
    public static fd I;
    public static fd J;
    public static fd K;
    public static fd L;
    public static fd M;
    public static fd N;
    public static fd O;
    public static fd P;
    public static fd Q;
    public static fd R;
    public static fd[] S;
    int[] T = new int[]{2, 0, 3, 1};
    int[] U = new int[]{4, 6, 2, 8};
    public static int[] V;
    public static int[] W;
    public static String[] X;
    int[] Y = new int[]{100, 101, 102, 103};
    public static int[][] Z;
    public static int[][] aa;
    public static int[][] ab;
    public static int[][] ac;
    public static int ad;
    public static int ae;
    public static int af;
    public static int ag;
    public static int ah;
    public static int ai;
    public static int aj;
    public static String ak;
    public static int al;
    public static int am;
    public static int an;
    public static int ao;
    static int ap;
    static int aq;
    static int ar;
    static int as;
    public String at = null;
    public String au;
    public String av;
    int aw = 0;
    public static boolean ax;
    public static boolean ay;
    public static boolean az;
    public static byte aA;
    public static int aB;
    public static boolean aC;
    public static long aD;
    public static int aE;
    static int aF;
    static int aG;
    static int aH;
    public static int aI;
    public static int[] aJ;
    public static int[] aK;
    public static long aL;
    public static int aM;
    public static int aN;
    int aO = 0;
    int aP;
    int aQ;
    public static int aR;
    bd aS = null;
    private long bp = -1L;
    private int bq = 0;
    public short[] aT;
    int aU;
    int aV;
    int aW;
    boolean aX = true;
    public static t aY;
    public static int aZ;
    public static int ba;
    public static boolean bb;
    byte[] bc = new byte[]{0, 0, 0, 0};
    short[] bd = new short[]{0, 0, 0, 0};
    short be = 0;
    byte[] bf = new byte[]{1, 4, 5, 2, 0};
    public static fd bg;
    byte[] bh = new byte[]{3, 2, 0, 1, 4};
    public boolean bi = false;
    public x bj;
    int bk = 0;
    int bl = 0;
    public static byte bm;
    public static int bn;
    public static String bo;

    public static void a() {
        v = eq.ae * 2 / 3 - 63;
        w = eq.ag - eq.ag / 3;
        u = eq.af / 4 - (eq.I ? 75 : 30);
        if (u < 1) {
            u = 1;
        }
        aE = eq.ae - 52;
        aF = 0;
        aG = 2;
        aH = 60;
        r = 70;
        s = 45;
        if (eq.I) {
            dg.c();
            aE = eq.ag;
        }
        aR = 130;
    }

    public static void b() {
        aa = s.a(4, 2);
        for (int i2 = 0; i2 < aa.length; ++i2) {
            dg.aa[i2][0] = p + (i2 < 2 ? -x + x * 2 * (i2 % 2) : 0);
            dg.aa[i2][1] = q + (i2 > 1 ? -x + x * 2 * (i2 % 2) : 0);
        }
    }

    public static void c() {
        int n2;
        an = 32;
        int n3 = ap;
        for (n2 = 0; n2 < Z.length; ++n2) {
            dg.Z[n2][0] = al + ez.b(ez.e(n3)) * aq / 1000;
            dg.Z[n2][1] = am + ez.a(ez.e(n3)) * aq / 1000;
            n3 -= 45;
        }
        ar = eq.ae - an * 6;
        as = eq.af - 24;
        dg.ab[0][0] = 8;
        dg.ab[0][1] = 43;
        dg.ab[1][0] = aA == 0 ? 8 : 38;
        dg.ab[1][1] = 73;
        dg.ab[2][0] = eq.ae - 27;
        dg.ab[2][1] = eq.af - 145;
        dg.ab[3][0] = eq.ae - 27;
        dg.ab[3][1] = eq.af - 175;
        if (s.j) {
            dg.ab[3][0] = eq.ae - 60;
            dg.ab[3][1] = eq.af - 146;
        }
        dg.ab[4][0] = eq.ag - 20;
        dg.ab[4][1] = eq.af - 16;
        dg.m();
        r = 45;
        s = 45;
        B = new p[5];
        for (n2 = 0; n2 < B.length; ++n2) {
            dg.B[n2] = p.c("/point/other_" + n2 + ".img");
            dg.ac[n2][0] = p.a(dg.B[n2].a);
            dg.ac[n2][1] = p.b(dg.B[n2].a) / 2;
        }
        z = new p[3];
        for (n2 = 0; n2 < z.length; ++n2) {
            if (n2 == 1) continue;
            dg.z[n2] = p.c("/point/move_" + n2 + ".img");
        }
        for (n2 = 0; n2 < aa.length; ++n2) {
            dg.aa[n2][0] = p + (n2 < 2 ? -x + x * 2 * (n2 % 2) : 0);
            dg.aa[n2][1] = q + (n2 > 1 ? -x + x * 2 * (n2 % 2) : 0);
        }
        A = new p[2];
        for (n2 = 0; n2 < A.length; ++n2) {
            dg.A[n2] = p.c("/point/fire_" + n2 + ".img");
        }
        H = new fd(p.c("/point/close.img"), 14, 14);
        N = new fd(p.c("/point/closemenu.img"), 21, 21);
        J = new fd(p.c("/point/buttonback.png"), 57, 30);
        K = new fd(p.c("/point/buttonmenu.img"), 32, 32);
        L = new fd(p.c("/point/button.img"), 80, 30);
        P = new fd(p.c("/point/button2.img"), 60, 19);
        Q = new fd(p.c("/point/contact.img"), 26, 26);
        S = new fd[11];
        for (n2 = 0; n2 < S.length; ++n2) {
            dg.S[n2] = new fd(p.c("/point/quick_" + n2 + ".png"), 30, 30);
        }
        G = p.c("/point/backquick.img");
        F = p.c("/interface/move.img");
    }

    public static void a(n n2, boolean bl2) {
        int n3;
        aI = bl2 ? 0 : 10;
        n2.a(ey.gX[0], 0, 0, aJ[0], aK[0], 0, eq.ae - aJ[0] + aI, -aI, 0, false);
        n2.a(ey.gX[0], 0, 0, aJ[0], aK[0], 1, eq.ae - aJ[0] + aI, eq.af - aK[0] + aI, 0, false);
        n2.a(ey.gX[0], 0, 0, aJ[0], aK[0], 2, -aI, -aI, 0, false);
        n2.a(ey.gX[0], 0, 0, aJ[0], aK[0], 4, -aI, eq.af - aK[0] + aI, 0, false);
        int n4 = (eq.ae + aI - 2 * aJ[0]) / aJ[1] + 1;
        for (n3 = 0; n3 < n4; ++n3) {
            n2.a(ey.gX[1], 0, 0, aJ[1], aK[1], 0, aJ[0] + aJ[1] * n3 - aI, -aI, 0, false);
            n2.a(ey.gX[1], 0, 0, aJ[1], aK[1], 1, aJ[0] + aJ[1] * n3 - aI, eq.af - aK[1] + aI, 0, false);
        }
        n3 = (eq.ae + aI - 2 * aK[0]) / aK[2] + 1;
        for (int i2 = 0; i2 < n3; ++i2) {
            n2.a(ey.gX[2], 0, 0, aJ[2], aK[2], 0, -aI, aK[0] + aK[2] * i2 - aI, 0, false);
            n2.a(ey.gX[2], 0, 0, aJ[2], aK[2], 2, eq.ae - aJ[2] + aI, aK[0] + aK[2] * i2 - aI, 0, false);
        }
    }

    public void a(n n2) {
        if (af == 0) {
            int n3 = as + aB;
            if (cx.i != null && cx.i.cT == 2) {
                for (int i2 = 0; i2 < 5; ++i2) {
                    n2.a(ey.hk, ar + i2 * an, n3 - 5, 0, false);
                    if (!eq.I && j.E) {
                        ey.a(n2, X[i2] + "", ar + i2 * an + 11, n3, 2);
                        continue;
                    }
                    ey.a(n2, W[i2] + "", ar + i2 * an + 11, n3, 2);
                }
                return;
            }
            n3 = 5 - aB;
            for (int i3 = 0; i3 < cl.z[0].length; ++i3) {
                n2.a(ey.hk, ar + i3 * an, as - n3, 0, false);
                fw fw2 = cl.z[cl.d][i3];
                ap ap2 = null;
                if (fw2.c == fw.f) {
                    gb gb2 = fz.e(fw2.a);
                    if (gb2 != null) {
                        gb2.a(n2, ar + i3 * an + 11, as - n3 + 11, 3);
                    }
                    ap2 = cl.u[fw2.a];
                } else if (fw2.c == fw.g && fl.e) {
                    aw aw2 = aw.a(4, fw2.a);
                    if (aw2 != null && aw2.O < 2) {
                        aw2.a(n2, ar + i3 * an + 11, as + 11 - n3, dw.aa, 0, 3);
                        ap2 = cl.v[aw2.O];
                    } else {
                        fw2.a(0, fw.e, (byte)0);
                        bg.a((byte)1, false);
                        bg.a((byte)0, false);
                    }
                }
                if (fw2.c != fw.e && ap2 != null && ap2.d > 0) {
                    if (ap2.c > 0) {
                        int n4 = ap2.c * 20 / ap2.d;
                        if (n4 < 1) {
                            n4 = 1;
                        }
                        n2.a(ey.hh, 0, 0, 20, n4, 0, ar + i3 * an + 1, as + 1 - n3, 0, false);
                        int n5 = ap2.c / 1000;
                        String string = "";
                        string = n5 == 0 ? "0." + ap2.c % 1000 / 100 : "" + n5;
                        m.s.a(n2, string, ar + i3 * an + 11, as + 5 - n3, 2, false);
                    } else if (ap2.c > -150) {
                        n2.a(-1118516);
                        n2.b(ar + i3 * an + 1, as - n3 + 1, 20, 20, 4, 4, false);
                    }
                }
                if (eq.I) continue;
                if (j.E) {
                    m.s.a(n2, X[i3] + "", ar + i3 * an + 12, as - n3 - 11, 2, false);
                    continue;
                }
                m.s.a(n2, W[i3] + "", ar + i3 * an + 12, as - n3 - 11, 2, false);
            }
        } else {
            this.o(n2);
        }
    }

    public void b(n n2) {
        for (int i2 = 0; i2 < cx.g.dD.a(); ++i2) {
            ba ba2 = (ba)cx.g.dD.a(i2);
        }
    }

    private void o(n n2) {
        for (int i2 = 0; i2 < 10; ++i2) {
            Object object;
            int n3 = -5;
            int n4 = cl.d;
            if (i2 < 5) {
                n3 = af * 8;
            } else {
                n3 = 64 - af * 8;
                n4 = cl.d == 0 ? 1 : 0;
            }
            n2.a(ey.hk, ar + i2 % 5 * an - 1, n3 + as - 1, 0, false);
            fw fw2 = cl.z[n4][i2 % 5];
            if (fw2.c == fw.f) {
                object = fz.e(fw2.a);
                ((gb)object).a(n2, ar + i2 % 5 * an + 11, n3 + as + 11, 3);
                continue;
            }
            if (fw2.c != fw.g || (object = aw.a(4, fw2.a)) == null) continue;
            ((aw)object).a(n2, ar + i2 % 5 * an + 11, n3 + as + 11, dw.aa, 0, 3);
        }
    }

    public void a(n n2, int n3, int n4) {
        if (!this.n()) {
            return;
        }
        eq.a(n2);
        if (this.a != -1) {
            bi bi2 = cx.a(this.a, (byte)0);
            if (bi2 != null) {
                int n5;
                int n6 = eq.ae / 2 - 20;
                int n7 = n6 / (aM / 2);
                if (n7 < 0) {
                    n7 = 1;
                }
                if (n7 == 1) {
                    n2.a(ey.ht, 0, 0, aM, 9, 0, n3, n4 + 3, 0, false);
                } else {
                    n2.a(ey.ht, 0, 0, aM - 2, 9, 0, n3, n4 + 3, 0, true);
                    n2.a(ey.ht, 2, 0, aM - 2, 9, 0, n3 + n6 - (aM - 2) + 2, n4 + 3, 0, true);
                    n5 = (n6 - (aM - 2) * 2) / 5;
                    if (n5 <= 0) {
                        n5 = 1;
                    }
                    for (int i2 = 0; i2 < n5 + 1; ++i2) {
                        n2.a(ey.ht, 10, 0, 15, 9, 0, n3 + aM - 4 + i2 * 5, n4 + 3, 0, true);
                    }
                }
                if (bi2.bD > 0) {
                    long l2 = bi2.bE;
                    long l3 = bi2.bD;
                    long l4 = n6;
                    long l5 = l3 * l4;
                    n5 = (int)(l5 / l2);
                    int n8 = n6 + 1;
                    n2.a(n3, n4 + 4, n8 - (n6 - n5), 7);
                    n2.e();
                    n2.b(n3, n4 + 4, n8 - (n6 - n5), 7);
                    int n9 = n6 / (aN / 2);
                    if (n9 < 0) {
                        n9 = 1;
                    }
                    if (n9 == 1) {
                        n2.a(ey.hb, 0, 0, aN, 7, 0, n3 + 1, n4 + 4, 0, true);
                    } else {
                        n2.a(ey.hb, 0, 0, aN - 2, 7, 0, n3 + 1, n4 + 4, 0, true);
                        n2.a(ey.hb, 2, 0, aN - 2, 7, 0, n3 + 1 + n6 - (aN - 2), n4 + 4, 0, true);
                        int n10 = (n6 - (aN - 2) * 2) / 5;
                        if (n10 <= 0) {
                            n10 = 1;
                        }
                        for (int i3 = 0; i3 < n10 + 1; ++i3) {
                            n2.a(ey.hb, 10, 0, 15, 7, 0, n3 + aN - 2 + i3 * 5, n4 + 4, 0, true);
                        }
                    }
                }
                if (bi2.bF > 0) {
                    // empty if block
                }
                n2.d();
                n2.c();
                eq.a(n2);
                ey.a(n2, bi2.cX.toUpperCase() + " Lv: " + bi2.bM, n3 + 2, n4 + 24 - 10, 0, (byte)0);
                if (!bi2.dS) {
                    m.x.a(n2, bi2.bD + "/" + bi2.bE, n6 / 2, n4 + 2, 2, true);
                } else {
                    m m2 = m.x;
                    if (bi.dU > 5) {
                        m2 = m.A;
                    }
                    m2.a(n2, bi2.bD + "/" + bi2.bE, n6 / 2, n4 + 2, 2, true);
                }
                if (aL - s.a() / 1000L > 0L) {
                    long l6 = aL - s.a() / 1000L;
                    n2.a(ey.hd, 0, 0, 140, 20, 0, eq.ae / 2, n4 + 35, 3, false);
                    m.x.a(n2, fq.I + l6, eq.ae / 2, n4 + 30, 2, false);
                }
            }
        } else {
            int n11;
            int n12;
            int n13;
            int n14;
            long l7;
            long l8;
            long l9;
            int n15;
            int n16 = eq.ae / 2 - 20;
            int n17 = n16 / (aM / 2);
            if (n17 < 0) {
                n17 = 1;
            }
            if (n17 == 1) {
                n2.a(ey.ht, 0, 0, aM, 9, 0, n3, n4 + 3, 0, false);
                n2.a(ey.ht, 0, 9, aM, 9, 0, n3, n4 + 15, 0, false);
            } else {
                n2.a(ey.ht, 0, 0, aM - 2, 9, 0, n3, n4 + 3, 0, true);
                n2.a(ey.ht, 0, 9, aM - 2, 9, 0, n3, n4 + 15, 0, true);
                n2.a(ey.ht, 2, 0, aM - 2, 9, 0, n3 + n16 - (aM - 2) + 2, n4 + 3, 0, true);
                n2.a(ey.ht, 2, 9, aM - 2, 9, 0, n3 + n16 - (aM - 2) + 2, n4 + 15, 0, true);
                n15 = (n16 - (aM - 2) * 2) / 5;
                if (n15 <= 0) {
                    n15 = 1;
                }
                for (int i4 = 0; i4 < n15 + 1; ++i4) {
                    n2.a(ey.ht, 10, 0, 15, 9, 0, n3 + aM - 4 + i4 * 5, n4 + 3, 0, true);
                    n2.a(ey.ht, 10, 9, 15, 9, 0, n3 + aM - 4 + i4 * 5, n4 + 15, 0, true);
                }
            }
            if (cx.g.bD > 0) {
                long l10 = cx.g.bE;
                l9 = cx.g.bD;
                l8 = n16;
                l7 = l9 * l8;
                n15 = (int)(l7 / l10);
                n14 = n16 + 1;
                n2.a(n3, n4 + 4, n14 - (n16 - n15), 7);
                n2.e();
                n2.b(n3, n4 + 4, n14 - (n16 - n15), 7);
                n13 = n16 / (aN / 2);
                if (n13 < 0) {
                    n13 = 1;
                }
                if (n13 == 1) {
                    n2.a(ey.hb, 0, 0, aN, 7, 0, n3 + 1, n4 + 4, 0, true);
                } else {
                    n2.a(ey.hb, 0, 0, aN - 2, 7, 0, n3 + 1, n4 + 4, 0, true);
                    n2.a(ey.hb, 2, 0, aN - 2, 7, 0, n3 + 1 + n16 - (aN - 2), n4 + 4, 0, true);
                    n12 = (n16 - (aN - 2) * 2) / 5;
                    if (n12 <= 0) {
                        n12 = 1;
                    }
                    for (n11 = 0; n11 < n12 + 1; ++n11) {
                        n2.a(ey.hb, 10, 0, 15, 7, 0, n3 + aN - 2 + n11 * 5, n4 + 4, 0, true);
                    }
                }
                n2.d();
            }
            if (cx.g.bF > 0) {
                long l11 = cx.g.bG;
                l9 = cx.g.bF;
                l8 = n16;
                l7 = l9 * l8;
                n14 = n16 + 2;
                n15 = (int)(l7 / l11);
                n2.a(n3, n4 + 16, n14 - (n16 - n15), 7);
                n2.e();
                n2.b(n3, n4 + 16, n14 - (n16 - n15), 7);
                n13 = n16 / (aN / 2);
                if (n13 < 0) {
                    n13 = 1;
                }
                if (n13 == 1) {
                    n2.a(ey.hb, 0, 7, aN, 7, 0, n3 + 1, n4 + 16, 0, true);
                } else {
                    n2.a(ey.hb, 0, 7, aN - 2, 7, 0, n3 + 1, n4 + 16, 0, true);
                    n2.a(ey.hb, 2, 7, aN - 2, 7, 0, n3 + 1 + n16 - (aN - 2), n4 + 16, 0, true);
                    n12 = (n16 - (aN - 2) * 2) / 5;
                    if (n12 <= 0) {
                        n12 = 1;
                    }
                    for (n11 = 0; n11 < n12 + 1; ++n11) {
                        n2.a(ey.hb, 10, 7, 15, 7, 0, n3 + aN - 2 + n11 * 5, n4 + 16, 0, true);
                    }
                }
                n2.d();
            }
            n2.c();
            eq.a(n2);
            ey.a(n2, cx.g.cX.toUpperCase() + " Lv: " + cx.g.bM, n3 + 2, n4 + 24, 0, (byte)0);
            if (!cx.g.dS) {
                m.x.a(n2, cx.g.bD + "/" + cx.g.bE, n16 / 2, n4 + 2, 2, true);
            } else {
                m m3 = m.x;
                if (bi.dU > 5) {
                    m3 = m.A;
                }
                m3.a(n2, cx.g.bD + "/" + cx.g.bE, n16 / 2, n4 + 2, 2, true);
            }
            if (!cx.g.dR) {
                m.x.a(n2, cx.g.bF + "/" + cx.g.bG, n16 / 2, n4 + 14, 2, false);
            } else {
                m m4 = m.x;
                if (bi.dU > 5) {
                    m4 = m.B;
                }
                m4.a(n2, cx.g.bF + "/" + cx.g.bG, n16 / 2, n4 + 14, 2, true);
            }
            if (aL - s.a() / 1000L > 0L) {
                long l12 = aL - s.a() / 1000L;
                n2.a(ey.hd, 0, 0, 140, 20, 0, eq.ae / 2, n4 + 35, 3, false);
                m.x.a(n2, fq.I + l12, eq.ae / 2, n4 + 30, 2, false);
            }
        }
    }

    public void b(n n2, int n3, int n4) {
        if (!this.n()) {
            return;
        }
        if (this.b != -1) {
            bi bi2 = cx.a(this.b, (byte)0);
            if (bi2 != null) {
                int n5;
                eq.a(n2);
                int n6 = eq.ae / 2 - 20;
                int n7 = n6 / (aM / 2);
                if (n7 < 0) {
                    n7 = 1;
                }
                if (n7 == 1) {
                    n2.a(ey.ht, 0, 0, aM, 9, 0, n3, n4 + 3, 0, true);
                } else {
                    n2.a(ey.ht, 0, 0, aM - 2, 9, 0, n3, n4 + 3, 0, true);
                    n2.a(ey.ht, 2, 0, aM - 2, 9, 0, eq.ae - aM, n4 + 3, 0, true);
                    n5 = (n6 - (aM - 2) * 2) / 5;
                    if (n5 <= 0) {
                        n5 = 1;
                    }
                    for (int i2 = 0; i2 < n5 + 1; ++i2) {
                        n2.a(ey.ht, 10, 0, 15, 9, 0, n3 + aM - 4 + i2 * 5, n4 + 3, 0, true);
                    }
                }
                if (bi2.bD > 0) {
                    long l2 = bi2.bE;
                    long l3 = bi2.bD;
                    long l4 = n6;
                    long l5 = l3 * l4;
                    n5 = (int)(l5 / l2);
                    n2.a(n3 + (n6 - n5), n4 + 4, eq.ae / 2 - (n6 - n5), 7);
                    n2.e();
                    n2.b(n3 + (n6 - n5), n4 + 4, eq.ae / 2 - (n6 - n5), 7);
                    int n8 = n6 / (aN / 2);
                    if (n8 < 0) {
                        n8 = 1;
                    }
                    if (n8 == 1) {
                        n2.a(ey.hb, 0, 0, aN, 7, 0, n3 + 1, n4 + 4, 0, true);
                    } else {
                        n2.a(ey.hb, 0, 0, aN - 2, 7, 0, n3 + 1, n4 + 4, 0, true);
                        n2.a(ey.hb, 2, 0, aN - 2, 7, 0, eq.ae - aM, n4 + 4, 0, true);
                        int n9 = (n6 - (aN - 2) * 2) / 5;
                        if (n9 <= 0) {
                            n9 = 1;
                        }
                        for (int i3 = 0; i3 < n9 + 1; ++i3) {
                            n2.a(ey.hb, 10, 0, 15, 7, 0, n3 + aN - 2 + i3 * 5, n4 + 4, 0, true);
                        }
                    }
                }
                if (bi2.bF <= 0 || bi2.bG > 0) {
                    // empty if block
                }
                n2.d();
                n2.c();
                eq.a(n2);
                ey.a(n2, bi2.cX.toUpperCase() + " Lv: " + bi2.bM, n3 + n6 - 2, n4 + 24 - 10, 1, (byte)0);
                if (!bi2.dS) {
                    m.x.a(n2, bi2.bD + "/" + bi2.bE, n3 + n6 / 2, n4 + 2, 2, true);
                } else {
                    m m2 = m.x;
                    if (bi.dU > 5) {
                        m2 = m.A;
                    }
                    m2.a(n2, bi2.bD + "/" + bi2.bE, n3 + n6 / 2, n4 + 2, 2, true);
                }
            }
        } else {
            int n10;
            int n11;
            int n12;
            long l6;
            long l7;
            long l8;
            int n13;
            if (cx.i == null || cx.i != null && cx.i.cQ != 0) {
                return;
            }
            eq.a(n2);
            int n14 = eq.ae / 2 - 20;
            int n15 = n14 / (aM / 2);
            if (n15 < 0) {
                n15 = 1;
            }
            if (n15 == 1) {
                n2.a(ey.ht, 0, 0, aM, 9, 0, n3, n4 + 3, 0, true);
                n2.a(ey.ht, 0, 9, aM, 9, 0, n3, n4 + 15, 0, false);
            } else {
                n2.a(ey.ht, 0, 0, aM - 2, 9, 0, n3, n4 + 3, 0, true);
                n2.a(ey.ht, 0, 9, aM - 2, 9, 0, n3, n4 + 15, 0, true);
                n2.a(ey.ht, 2, 0, aM - 2, 9, 0, eq.ae - aM, n4 + 3, 0, true);
                n2.a(ey.ht, 2, 9, aM - 2, 9, 0, eq.ae - aM, n4 + 15, 0, true);
                n13 = (n14 - (aM - 2) * 2) / 5;
                if (n13 <= 0) {
                    n13 = 1;
                }
                for (int i4 = 0; i4 < n13 + 1; ++i4) {
                    n2.a(ey.ht, 10, 0, 15, 9, 0, n3 + aM - 4 + i4 * 5, n4 + 3, 0, true);
                    n2.a(ey.ht, 10, 9, 15, 9, 0, n3 + aM - 4 + i4 * 5, n4 + 15, 0, true);
                }
            }
            if (cx.i.bD > 0) {
                long l9 = cx.i.bE;
                l8 = cx.i.bD;
                l7 = n14;
                l6 = l8 * l7;
                n13 = (int)(l6 / l9);
                n2.a(n3 + (n14 - n13), n4 + 4, eq.ae / 2 - (n14 - n13), 7);
                n2.e();
                n2.b(n3 + (n14 - n13), n4 + 4, eq.ae / 2 - (n14 - n13), 7);
                n12 = n14 / (aN / 2);
                if (n12 < 0) {
                    n12 = 1;
                }
                if (n12 == 1) {
                    n2.a(ey.hb, 0, 0, aN, 7, 0, n3 + 1, n4 + 4, 0, true);
                } else {
                    n2.a(ey.hb, 0, 0, aN - 2, 7, 0, n3 + 1, n4 + 4, 0, true);
                    n2.a(ey.hb, 2, 0, aN - 2, 7, 0, eq.ae - aM, n4 + 4, 0, true);
                    n11 = (n14 - (aN - 2) * 2) / 5;
                    if (n11 <= 0) {
                        n11 = 1;
                    }
                    for (n10 = 0; n10 < n11 + 1; ++n10) {
                        n2.a(ey.hb, 10, 0, 15, 7, 0, n3 + aN - 2 + n10 * 5, n4 + 4, 0, true);
                    }
                }
                n2.d();
            }
            if (cx.i.bF > 0 && cx.i.bG > 0) {
                long l10 = cx.i.bG;
                l8 = cx.i.bF;
                l7 = n14;
                l6 = l8 * l7;
                n13 = (int)(l6 / l10);
                n2.a(n3 + (n14 - n13), n4 + 16, eq.ae / 2 - (n14 - n13), 7);
                n2.e();
                n2.b(n3 + (n14 - n13), n4 + 16, eq.ae / 2 - (n14 - n13), 7);
                n12 = n14 / (aN / 2);
                if (n12 < 0) {
                    n12 = 1;
                }
                if (n12 == 1) {
                    n2.a(ey.hb, 0, 7, aN, 7, 0, n3 + 1, n4 + 16, 0, true);
                } else {
                    n2.a(ey.hb, 0, 7, aN - 2, 7, 0, n3 + 1, n4 + 16, 0, true);
                    n2.a(ey.hb, 2, 7, aN - 2, 7, 0, eq.ae - aM, n4 + 16, 0, true);
                    n11 = (n14 - (aN - 2) * 2) / 5;
                    if (n11 <= 0) {
                        n11 = 1;
                    }
                    for (n10 = 0; n10 < n11 + 1; ++n10) {
                        n2.a(ey.hb, 10, 7, 15, 7, 0, n3 + aN - 2 + n10 * 5, n4 + 16, 0, true);
                    }
                }
                n2.d();
            }
            n2.c();
            eq.a(n2);
            ey.a(n2, cx.i.cX.toUpperCase() + " Lv: " + cx.i.bM, n3 + n14 - 2, n4 + 24, 1, (byte)0);
            if (!cx.i.dS) {
                m.x.a(n2, cx.i.bD + "/" + cx.i.bE, n3 + n14 / 2, n4 + 2, 2, true);
            } else {
                m m3 = m.x;
                if (bi.dU > 5) {
                    m3 = m.A;
                }
                m3.a(n2, cx.i.bD + "/" + cx.i.bE, n3 + n14 / 2, n4 + 2, 2, true);
            }
            if (!cx.i.dR) {
                m.x.a(n2, cx.i.bF + "/" + cx.i.bG, n3 + n14 / 2, n4 + 14, 2, false);
            } else {
                m m4 = m.x;
                if (bi.dU > 5) {
                    m4 = m.B;
                }
                m4.a(n2, cx.i.bF + "/" + cx.i.bG, n3 + n14 / 2, n4 + 14, 2, true);
            }
        }
    }

    public void a(n n2, int n3, int n4, boolean bl2, m m2) {
        m m3;
        int n5;
        if (this.n()) {
            return;
        }
        if (bl2) {
            n2.a(ey.gZ, 0, 0, 16, 42, 0, n3 + 1, n4 + 2, 0, false);
            n2.a(ey.gZ, 0, 84, 16, 42, 0, n3 + 96, n4 + 2, 24, false);
            for (n5 = 0; n5 < 4; ++n5) {
                n2.a(ey.gZ, 0, 42, 16, 42, 0, n3 + 17 + 16 * n5, n4 + 2, 0, false);
            }
            n3 += 8;
            n4 += 4;
        }
        n2.a(ey.ha, n3 + 2, n4 + 3, 0, false);
        n2.a(ey.ht, 0, 0, 62, 9, 0, n3 + 19, n4 + 3, 0, false);
        n2.a(ey.ht, 0, 9, 62, 9, 0, n3 + 19, n4 + 15, 0, false);
        n5 = 0;
        int n6 = 0;
        if (cx.g.bD > 0) {
            n5 = cx.g.bD * 60 / cx.g.bE;
            if (n5 <= 0) {
                n5 = 1;
            } else if (n5 > 60) {
                n5 = 60;
            }
            n2.a(ey.hb, 0, 0, n5, 7, 0, n3 + 20, n4 + 4, 0, false);
        }
        if (cx.g.bF > 0) {
            n6 = cx.g.bF * 60 / cx.g.bG;
            if (n6 <= 0) {
                n6 = 1;
            } else if (n6 > 60) {
                n6 = 60;
            }
            n2.a(ey.hb, 0, 7, n6, 7, 0, n3 + 20, n4 + 16, 0, false);
        }
        m2.a(n2, "Lv." + cx.g.bM + " + " + cx.g.bN / 10 + "," + cx.g.bN % 10 + "%", n3 + 3, n4 + 24, 0, false);
        int n7 = 0;
        if (cx.g.bN > 0) {
            n7 = cx.g.bN / 10 * 77 / 100;
            n2.a(-13263058);
            n2.c(n3 + 3, n4 + 35, n7, 2, false);
        }
        if (!cx.g.dS) {
            m.x.a(n2, cx.g.bD + "/" + cx.g.bE, n3 + 50, n4 + 2, 2, false);
        } else {
            m3 = m.x;
            if (bi.dU > 5) {
                m3 = m.A;
            }
            m3.a(n2, cx.g.bD + "/" + cx.g.bE, n3 + 50, n4 + 2, 2, false);
        }
        if (!cx.g.dR) {
            m.x.a(n2, cx.g.bF + "/" + cx.g.bG, n3 + 50, n4 + 14, 2, false);
        } else {
            m3 = m.x;
            if (bi.dU > 5) {
                m3 = m.B;
            }
            m3.a(n2, cx.g.bF + "/" + cx.g.bG, n3 + 50, n4 + 14, 2, false);
        }
    }

    public void c(n n2) {
        int n3;
        eq.a(n2);
        int n4 = u;
        int n5 = 0;
        if (eq.I) {
            n5 = 25;
        }
        if (this.at != null) {
            n2.a(eq.ag - v / 2, n4, v - n5, 20);
            n2.e();
            n2.b(eq.ag - v / 2, n4, v - n5, 20);
            for (n3 = 0; n3 < v / 140 + 1; ++n3) {
                if (n3 == v / 140) {
                    n2.a(ey.hd, 0, 0, v % 140, 20, 0, eq.ag - v / 2 + n3 * 140, n4, 0, false);
                    continue;
                }
                n2.a(ey.hd, eq.ag - v / 2 + n3 * 140, n4, 0, false);
            }
            m.y.a(n2, this.at, eq.ag + v / 2 - this.c, n4 + 4, 0, true);
            n4 += this.n;
            n2.d();
            n2.c();
        }
        if (this.av != null) {
            n2.a(eq.ag - v / 2, n4, v - n5, 20);
            n2.e();
            n2.b(eq.ag - v / 2, n4, v - n5, 20);
            for (n3 = 0; n3 < v / 140 + 1; ++n3) {
                if (n3 == v / 140) {
                    n2.a(ey.hd, 0, 0, v % 140, 20, 0, eq.ag - v / 2 + n3 * 140, n4, 0, false);
                    continue;
                }
                n2.a(ey.hd, eq.ag - v / 2 + n3 * 140, n4, 0, false);
            }
            m.s.a(n2, this.av, eq.ag + v / 2 - this.d, n4 + 4, 0, true);
            n4 += this.n;
            n2.d();
            n2.c();
        }
        if (this.au != null) {
            n2.a(eq.ag - 70, n4, 140, 20);
            n2.e();
            n2.b(eq.ag - 70, n4, 140, 20);
            n2.a(ey.hd, eq.ag - 70, n4 + this.m, 0, false);
            m.x.a(n2, this.au, eq.ag, n4 + 4 + this.m, 2, true);
            n2.d();
            n2.c();
        }
        eq.a(n2);
    }

    public void d(n n2) {
        int n3 = 102;
        int n4 = 8 - aB;
        if (eq.K) {
            n3 = 90;
            n4 = 7 - aB;
        }
        if (cl.w > 0 && !this.n()) {
            O.b(eq.at / 4 % 2, n3, n4, 0, 3, n2);
        }
        if (cl.x > 0 && !this.n()) {
            O.b(2 + eq.at / 4 % 2, n3, n4 + 14, 0, 3, n2);
        }
        if (cl.p > -1) {
            n2.a(D, n3 + 1, n4 + 28, 3, false);
        }
        if (cl.D == 1) {
            if (eq.at % 200 < 100) {
                n2.a(E, n3 + 1, n4 + 42, 3, false);
            } else {
                m.C.a(n2, this.d(), n3 - 7, n4 + 36, 0, false);
            }
        }
    }

    public String d() {
        if (cl.g > 0 && (eq.au - cl.j) / 1000L > 60L) {
            cl.j += 60000L;
            --cl.g;
        }
        return dg.a(cl.g);
    }

    public static String a(int n2) {
        if (n2 >= 60) {
            return n2 / 60 + "h" + n2 % 60 + "'";
        }
        return n2 + "'";
    }

    public static String b(int n2) {
        String string = n2 / 60 + "'";
        return string;
    }

    public void e() {
        if (cx.l.a() > 0) {
            if (this.at == null) {
                int n2;
                this.at = (String)cx.l.a(0);
                if (this.at != null && this.at.trim().length() > 0) {
                    eq.i.a(fq.dg, fq.gr, this.at, (byte)1, false);
                }
                this.g = (n2 = cx.l.a()) < 2 ? 2 : (n2 < 5 ? 3 : 4);
                this.c = 0;
                this.e = m.x.a(this.at) + v;
                if (this.e < v) {
                    this.e = v;
                }
            } else {
                if (this.c >= this.e) {
                    ++this.i;
                    this.i = 0;
                    this.at = null;
                    cx.l.b(0);
                }
                this.c += this.g;
            }
        }
    }

    public void f() {
        if (cx.m.a() > 0) {
            if (this.av == null) {
                this.av = (String)cx.m.a(0);
                int n2 = cx.m.a();
                this.h = n2 < 2 ? 2 : (n2 < 5 ? 3 : 4);
                this.d = 0;
                this.f = m.s.a(this.av) + v;
                if (this.f < v) {
                    this.f = v;
                }
            } else {
                if (this.d >= this.f) {
                    this.j = 0;
                    this.av = null;
                    cx.m.b(0);
                }
                this.d += this.h;
            }
        }
    }

    public void e(n n2) {
        if (this.n()) {
            return;
        }
        if (!az && ax) {
            return;
        }
        if (cx.i != null) {
            int n3;
            int n4 = 0;
            int n5 = aF - aB + 2;
            n4 = aE;
            if (this.o()) {
                n4 = eq.ae - 62;
                n5 = aF - aB + 2 + eq.aj;
            }
            bi bi2 = cx.i;
            if (bi2.cQ == 3) {
                ey.a(n2, bi2.cX, n4 + 48, n5 + 2, 1, bi2.cO);
            } else if (bi2.cQ == 0 || bi2.cQ == 1) {
                if (bi2.dm != null && bi2.cU == 0) {
                    n3 = m.s.a(bi2.cX) + 1;
                    bi2.b(n2, n4 + 48 - n3 / 2, n5 + 7, 2);
                    n5 += 12;
                }
                if (bi2.cQ == 1) {
                    n3 = bi2.cO;
                    ey.a(n2, bi2.cX, n4 + 48, n5 + 2, 1, (byte)7, (byte)n3);
                } else {
                    ey.a(n2, bi2.cX, n4 + 48, n5 + 2, 1);
                }
                ey.a(n2, fq.aq + bi2.bM, n4 + 48, (n5 += 10) + 2, 1, (byte)7, bi2.cO);
            } else {
                ey.a(n2, bi2.cX, n4 + 48, n5 + 2, 1);
            }
            if (bi2.cQ == 0 || bi2.cQ == 1 || bi2.cQ == 2) {
                n2.a(ey.hu, n4 - 4, n5 + 14, 0, false);
                n3 = 0;
                if (bi2.bE > 0 && bi2.bD > 0) {
                    long l2 = 50L;
                    long l3 = bi2.bD;
                    long l4 = l2 * l3;
                    n3 = (int)(l4 / (long)bi2.bE);
                    if (n3 <= 0) {
                        n3 = 1;
                    } else if (n3 > 50) {
                        n3 = 50;
                    }
                    n2.a(ey.hv, 0, 0, n3 + 1, 7, 0, n4 - 4, n5 + 14, 0, false);
                }
                m.x.a(n2, bi2.bD + "/" + bi2.bE, n4 + 48, n5 + 20, 1, false);
            }
        }
    }

    public void g() {
        if (this.au != null) {
            ++this.k;
            if (this.k >= 120) {
                this.k = 0;
                this.au = null;
            }
            if (this.m > 0) {
                this.m -= 2;
            }
        }
        if (!eq.I && af > 0 && ++af > 8) {
            af = 0;
            if (++cl.d > 2) {
                cl.d = 0;
            }
        }
        if (ag > 0) {
            if (ag == 20) {
                ai = 10;
            } else if (ag < 20 && ai > -20) {
                ai -= 4;
            }
            if (aj > -30) {
                aj += ai;
            } else {
                ag = 0;
            }
        }
    }

    public void h() {
        if (cw.q.a() > 0) {
            if (this.aS == null) {
                this.aS = (bd)cw.q.a(0);
                this.aO = 100;
                this.aQ = 0;
            } else {
                --this.aO;
                if (this.aO <= 0) {
                    this.aS = null;
                    cw.q.b(0);
                }
                if (this.aQ < 35) {
                    this.aQ += 10;
                }
                if (this.aQ > 35) {
                    this.aQ = 35;
                }
            }
            if (eq.b(eq.ag - aR / 2, 0, aR, 35)) {
                bd bd2 = cw.a(this.aS.e, (byte)this.aS.b);
                if (bd2 != null) {
                    eq.j.a(false, bd2);
                }
                if (this.aO > 40) {
                    this.aO = 40;
                }
                eq.aa = false;
            }
            if (eq.ax[11]) {
                eq.g(11);
                int n2 = cw.c(this.aS.e, (byte)this.aS.b);
                if (n2 >= 0) {
                    eq.j.l = n2;
                }
                eq.j.f();
                eq.j.a(eq.b);
            }
        } else if (this.aQ > 0) {
            this.aQ -= 20;
        }
    }

    public void f(n n2) {
        if (this.aS != null || this.aQ > 0) {
            eq.a(n2);
            int n3 = eq.ag - aR / 2;
            int n4 = 2;
            if (eq.at % 16 > 7) {
                n4 = 12;
            }
            ey.c(n2, n3, -5, aR, this.aQ + 5, n4);
            if (this.aS != null) {
                R.b(this.aS.b * 2, n3 + 20, -35 + this.aQ + 17 + 3, 0, 3, n2);
                m.s.a(n2, this.aS.e, n3 + 35, -35 + this.aQ + 5, 0, false);
                m.x.a(n2, this.aS.f, n3 + 42, -35 + this.aQ + 18, 0, false);
            }
        }
    }

    public void g(n n2) {
        int n3;
        int n4;
        int n5;
        int n6;
        int n7;
        if (!eq.I) {
            return;
        }
        for (n7 = 0; n7 < ab.length; ++n7) {
            if (n7 == 3 && ax) continue;
            n6 = 0;
            if (ad > 0 && ae == 100 + n7) {
                n6 = 1;
            }
            if (cx.g.db == 4) continue;
            n5 = ab[n7][0];
            n4 = ab[n7][1];
            if (n7 == 0) {
                n4 -= aB;
            } else if (n7 == 1) {
                n5 -= aB;
            } else if (n7 == 4) {
                n4 += aB;
            } else {
                n5 += aB;
            }
            n3 = 1;
            if (n7 == 0 && cx.g.bM > 10) {
                n3 = 0;
            }
            if (n3 == 0) continue;
            if (n7 != 1) {
                n2.a(B[n7], 0, n6 * ac[n7][1], ac[n7][0], ac[n7][1], 0, n5, n4, 0, false);
                continue;
            }
            n2.a(B[n7], 0, 0, ac[n7][0], ac[n7][1], 0, n5, n4, 0, true);
            if (this.bp != -1L && s.a() - this.bp >= 100L) {
                if (eq.at % 2 == 0) {
                    ++this.bq;
                }
                if (this.bq >= ac[n7][1]) {
                    this.bq = ac[n7][1];
                }
            }
            n2.a(n5, n4, ac[n7][0], this.bq);
            n2.e();
            n2.b(n5, n4, ac[n7][0], this.bq);
            n2.a(B[n7], 0, ac[n7][1], ac[n7][0], ac[n7][1], 0, n5, n4, 0, true);
            n2.d();
            eq.a(n2);
        }
        if (cx.g.db == 4) {
            return;
        }
        if (ax) {
            this.a(n2);
        } else {
            n2.a(z[0], p - aB, q, 3, false);
            for (n7 = 0; n7 < 4; ++n7) {
                if (ad <= 0 || this.U[n7] != ae) continue;
                n2.a(z[2], 0, 0, 32, 56, this.T[n7] + (n7 > 1 ? 4 : 0), aa[n7][0] - aB, aa[n7][1], 3, false);
            }
            n7 = 0;
            if (ad > 0 && ae == 5) {
                n7 = 1;
            }
            n2.a(ey.hk, al + aB, am, 3, false);
            if (af == 0) {
                int n8;
                aw aw2;
                if (cx.i != null && cx.i.cT == 2) {
                    for (n6 = 0; n6 < 5; ++n6) {
                        n5 = 0;
                        if (ad > 0 && ae == W[n6]) {
                            n5 = 1;
                        }
                        n4 = 0;
                        n3 = 0;
                        if (n6 == 2) {
                            n4 = al + aB;
                            n3 = am;
                        } else {
                            n4 = Z[n6 - (n6 > 2 ? 1 : 0)][0] + aB;
                            n3 = Z[n6 - (n6 > 2 ? 1 : 0)][1];
                        }
                        n2.a(A[1], 0, n5, 50, 50, 0, n4, n3, 3, false);
                        n2.a(ey.hk, n4, n3, 3, false);
                        ey.a(n2, W[n6] + "", n4, n3 - 5, 2);
                    }
                    return;
                }
                fw fw2 = cl.z[cl.d][2];
                if (cx.g.aJ()) {
                    n2.a(ey.ho, al + aB, am, 3, false);
                } else if (fw2 != null && fw2.c == fw.f) {
                    gb gb2 = fz.e(fw2.a);
                    if (gb2 != null) {
                        gb2.a(n2, al + aB, am, 3);
                    }
                } else if (fw2 != null && fw2.c == fw.g && (aw2 = aw.a(4, fw2.a)) != null) {
                    aw2.a(n2, al + aB, am, dw.aa, 0, 3);
                }
                for (n8 = 0; n8 < Z.length; ++n8) {
                    Object object;
                    n4 = 0;
                    if (ad > 0 && ae == V[n8]) {
                        n4 = 1;
                    }
                    n2.a(A[1], 0, n4 * 50, 50, 50, 0, Z[n8][0] + aB, Z[n8][1], 3, false);
                    n2.a(ey.hk, Z[n8][0] + aB, Z[n8][1], 3, false);
                    fw2 = cl.z[cl.d][n8 + (n8 > 1 ? 1 : 0)];
                    if (fw2 != null && fw2.c == fw.f) {
                        object = fz.e(fw2.a);
                        if (object == null) continue;
                        ((gb)object).a(n2, Z[n8][0] + aB, Z[n8][1], 3);
                        continue;
                    }
                    if (fw2 == null || fw2.c != fw.g || !fl.e) continue;
                    object = aw.a(4, fw2.a);
                    if (object != null) {
                        if (!fl.e) continue;
                        ((aw)object).a(n2, Z[n8][0] + aB, Z[n8][1], dw.aa, 0, 3);
                        continue;
                    }
                    fw2.a(0, fw.e, (byte)0);
                    bg.a((byte)1, false);
                    bg.a((byte)0, false);
                }
                for (n8 = 0; n8 < 5; ++n8) {
                    aw aw3;
                    fw fw3 = cl.z[cl.d][n8];
                    if (fw3 == null || fw3.c == fw.e) continue;
                    int n9 = 0;
                    int n10 = 0;
                    if (n8 == 2) {
                        n9 = al + aB;
                        n10 = am;
                    } else {
                        n9 = Z[n8 - (n8 > 2 ? 1 : 0)][0] + aB;
                        n10 = Z[n8 - (n8 > 2 ? 1 : 0)][1];
                    }
                    ap ap2 = null;
                    if (fw3 != null && fw3.c == fw.f) {
                        ap2 = cl.u[fw3.a];
                    } else if (fw3 != null && fw3.c == fw.g && fl.e && (aw3 = aw.a(4, fw3.a)) != null && aw3.O < 2) {
                        ap2 = cl.v[aw3.O];
                    }
                    if (ap2 == null || ap2.d <= 0) continue;
                    if (ap2.c > 0) {
                        int n11 = ap2.c * 20 / ap2.d;
                        if (n11 < 1) {
                            n11 = 1;
                        }
                        n2.a(ey.hh, 0, 0, 20, n11, 0, n9 - 10, n10 - 10, 0, false);
                        int n12 = ap2.c / 1000;
                        String string = "";
                        string = n12 == 0 ? "0." + ap2.c % 1000 / 100 : "" + n12;
                        m.s.a(n2, string, n9, n10 - 5, 2, false);
                        continue;
                    }
                    if (ap2.c <= -150) continue;
                    n2.a(-1118516);
                    n2.b(n9 - 10, n10 - 10, 20, 20, 4, 4, false);
                }
            } else {
                this.h(n2);
            }
            n2.a(A[0], 0, n7 * 50, 50, 50, 0, al + aB, am, 3, false);
        }
    }

    public void i() {
        boolean bl2;
        block39: {
            block40: {
                Object object;
                int n2;
                block42: {
                    block41: {
                        if (ad > 0) {
                            --ad;
                        }
                        if (af > 0 && ++af > 6) {
                            af = 0;
                            if (++cl.d > 2) {
                                cl.d = 0;
                            }
                        }
                        if (gd.x == gd.z) {
                            return;
                        }
                        bl2 = true;
                        if (!eq.aa) break block40;
                        if (!ax) break block41;
                        if (!eq.c(ar + 11 - an / 2, as + 11 - an / 2, 5 * an, an)) break block42;
                        n2 = (eq.ap - ar + 11) / an;
                        eq.aa = false;
                        if (n2 >= 0 && n2 < cl.z[cl.d].length) {
                            object = cl.z[cl.d][n2];
                            if (ax) {
                                if (((fw)object).c == fw.f) {
                                    if (cx.i != null) {
                                        cx.g.a(n2, false);
                                    }
                                } else {
                                    ae = n2 == 2 ? 5 : V[n2 > 1 ? n2 - 1 : n2];
                                    eq.av[20 + dg.ae] = true;
                                }
                            }
                            ad = 3;
                            bl2 = false;
                        }
                        break block42;
                    }
                    if (eq.c(al - ao / 2, am - ao / 2, ao, ao)) {
                        eq.aa = false;
                        ae = 5;
                        ad = 3;
                        eq.av[25] = true;
                        eq.av[5] = true;
                        bl2 = false;
                    } else {
                        for (n2 = 0; n2 < Z.length; ++n2) {
                            if (!eq.c(Z[n2][0] - an / 2, Z[n2][1] - an / 2, an, an)) continue;
                            eq.aa = false;
                            ae = V[n2];
                            eq.av[20 + dg.ae] = true;
                            ad = 3;
                            bl2 = false;
                            break;
                        }
                    }
                }
                if (eq.aa) {
                    for (n2 = 0; n2 < ab.length; ++n2) {
                        if (n2 == 3 && ax || !eq.c(ab[n2][0] - 2, ab[n2][1] - 2, ac[n2][0] + 4, ac[n2][1] + 4)) continue;
                        eq.aa = false;
                        if (n2 == 1 && this.bp == -1L) {
                            this.bp = s.a();
                        }
                        this.c(n2);
                        bl2 = false;
                        break;
                    }
                    if (eq.c(dw.a().L, dw.a().M, 90, 35)) {
                        eq.aa = false;
                        this.c(0);
                        bl2 = false;
                        return;
                    }
                    if (eq.c(r - 4, s - 4, 24, 20)) {
                        eq.aa = false;
                        this.c(-1);
                    }
                    if (eq.c(eq.ae - 50, eq.v.b * gg.c - 8, 50, 30)) {
                        eq.aa = false;
                        this.c(-2);
                    } else if (eq.c(eq.ae - eq.v.a * gg.c, 0, eq.v.a * gg.c, eq.v.b * gg.c) && !this.n()) {
                        eq.aa = false;
                        this.c(-4);
                    }
                    if (eq.c(95, 0, 24, 40)) {
                        eq.aa = false;
                        this.c(-3);
                    }
                    for (n2 = 0; n2 < gd.j.a(); ++n2) {
                        object = (fn)gd.j.a(n2);
                        int n3 = ((fn)object).c - de.aW.b;
                        int n4 = ((fn)object).d - de.aW.c;
                        if (!eq.c(n3 - 12, n4 - 12, 24, 24)) continue;
                        cx.g.bn = cx.g.bg;
                        cx.g.bo = cx.g.bh;
                        this.aT = eq.e.a(((fn)object).c / gd.C, ((fn)object).d / gd.C, cx.g.bg / gd.C, cx.g.bh / gd.C, 16);
                        if (this.aT != null && this.aT.length > 16) {
                            this.aT = null;
                        }
                        cx.g.dl = this.aT;
                        cl.T = ((fn)object).c;
                        cl.U = ((fn)object).d;
                        cl.V = 9;
                        eq.aa = false;
                        if (cl.p != 1) break block39;
                        cl.aK();
                        break block39;
                    }
                }
                break block39;
            }
            if (!ax) {
                if (eq.Y || eq.ab) {
                    int n5;
                    for (n5 = 0; n5 < ab.length; ++n5) {
                        if (!eq.c(ab[n5][0] - 4, ab[n5][1] - 4, ac[n5][0] + 8, ac[n5][1] + 8)) continue;
                        if (n5 == 1 && this.bp == -1L) {
                            this.bp = s.a();
                        }
                        ae = 100 + n5;
                        ad = 3;
                        break;
                    }
                    if (eq.d(p - 2 * x, q - 2 * x, x * 4, x * 4)) {
                        n5 = ez.a(eq.ap - p, eq.aq - q);
                        int n6 = 0;
                        n6 = n5 > 45 && n5 <= 135 ? 3 : (n5 > 135 && n5 <= 225 ? 0 : (n5 > 225 && n5 <= 315 ? 2 : 1));
                        eq.o();
                        eq.Y = true;
                        eq.aa = false;
                        ae = this.U[n6];
                        eq.ax[dg.ae] = true;
                        ad = 3;
                        bl2 = false;
                        if (cl.p == 1) {
                            cl.aK();
                        }
                    }
                }
            } else if (ax && (eq.Y || eq.ab)) {
                for (int i2 = 0; i2 < ab.length; ++i2) {
                    if (!eq.c(ab[i2][0] - 4, ab[i2][1] - 4, ac[i2][0] + 8, ac[i2][1] + 8)) continue;
                    if (i2 == 1 && this.bp == -1L) {
                        this.bp = s.a();
                    }
                    ae = 100 + i2;
                    ad = 3;
                    break;
                }
            }
        }
        if (bl2) {
            this.j();
        }
        if (ax && eq.b == eq.e) {
            if (eq.ab) {
                if (!(cx.Z || ez.f(eq.ap - eq.ar) <= 36 && ez.f(eq.aq - eq.as) <= 36)) {
                    cx.Z = true;
                }
                cx.ab = eq.ap - eq.ar;
                cx.ac = eq.aq - eq.as;
                cx.af = 40;
            } else if (eq.Y) {
                cx.ad = de.aW.b;
                cx.ae = de.aW.c;
                cx.ab = 0;
                cx.ac = 0;
            }
        }
    }

    public void j() {
        if (eq.aa) {
            if (!ax && (eq.c(al - aq - 25, am - aq - 25, aq * 2 + 50, aq * 2 + 50) || eq.c(p - x - 30, q - x - 30, x * 2 + 60, x * 2 + 60)) && cx.g.db != 4) {
                eq.aa = false;
                eq.Y = false;
                return;
            }
            int n2 = eq.ap + de.aW.b;
            int n3 = eq.aq + de.aW.c;
            bi bi2 = null;
            if (!(cx.i != null && cx.i.cT == 2 || bi.c(n2, n3, cx.g.bg, cx.g.bh) > cx.g.bp - 15 && cx.g.db != 4 || (bi2 = this.a(n2, n3)) == null || bi2.cQ == 1 || cl.p != 1)) {
                cl.aK();
            }
            if (this.aX && eq.I) {
                if (bi2 != null) {
                    if (!bi2.am()) {
                        return;
                    }
                    if (dg.k(eq.u.m) && !bi2.aw() && bi2.cQ == 0) {
                        return;
                    }
                    bi2.dL = 5;
                    cx.i = bi2;
                    eq.aa = false;
                    if (bi.c(bi2.bg, bi2.bh, cx.g.bg, cx.g.bh) <= cx.g.bp) {
                        cx.g.aH();
                        az = true;
                        cx.a(68, cx.g.cP, (byte)0, cx.i.cP, cx.i.cQ, 0, cx.i.bD, (byte)(cx.i.cQ != 1 ? 1 : 0));
                        this.aT = null;
                    }
                    if (eq.aa) {
                        int n4 = eq.u.a(n2, n3);
                        if (n4 != -1 && n4 != 1) {
                            cx.g.bn = cx.g.bg;
                            cx.g.bo = cx.g.bh;
                            this.aT = eq.e.a(n2 / gd.C, n3 / gd.C, cx.g.bg / gd.C, cx.g.bh / gd.C, 100);
                            if (this.aT != null && this.aT.length > 100) {
                                this.aT = null;
                            }
                            this.aU = 3;
                            eq.aa = false;
                            cl.T = n2;
                            cl.U = n3;
                        } else {
                            this.aT = null;
                        }
                    }
                } else {
                    if (cx.g.db == 4) {
                        return;
                    }
                    int n5 = eq.u.a(n2, n3);
                    if (n5 != -1 && n5 != 1) {
                        cx.g.bn = cx.g.bg;
                        cx.g.bo = cx.g.bh;
                        this.aT = eq.e.a(n2 / gd.C, n3 / gd.C, cx.g.bg / gd.C, cx.g.bh / gd.C, 100);
                        if (this.aT != null && this.aT.length > 100) {
                            this.aT = null;
                        }
                        this.aU = cx.g.dl != null ? 1 : 3;
                        eq.aa = false;
                        cl.T = n2;
                        cl.U = n3;
                    } else {
                        this.aT = null;
                        eq.aa = false;
                    }
                }
            } else if (!(ax || bi2 == null || bi2.cQ == 9 || bi2.cQ == 10 || bi2.w() || bi2.bY)) {
                aY.b();
                if (cx.i == bi2) {
                    if (cl.z[cl.d][2].c == fw.f) {
                        eq.av[25] = true;
                        eq.av[5] = true;
                    }
                    this.aU = 0;
                    this.aT = null;
                } else {
                    if (!bi2.am()) {
                        return;
                    }
                    bi2.dL = 5;
                    cx.i = bi2;
                }
                eq.aa = false;
            }
        }
        if (ax && this.aU > 0) {
            if (this.aU == 1 && this.aT != null && cx.g.db != 4 && cx.g.db != 2 && cx.g.R == null) {
                cx.g.cG = 0;
                cx.g.cH = 0;
                if (cx.g.dl != null) {
                    cx.g.de = 1;
                }
                cx.g.m();
                cx.g.dl = this.aT;
                this.aT = null;
                cl.V = 9;
                if (cl.h <= 0 && cl.p == 1) {
                    cl.aK();
                }
            }
            --this.aU;
        }
    }

    public bi a(int n2, int n3) {
        bi bi2 = null;
        bi bi3 = null;
        int n4 = 40;
        boolean bl2 = false;
        for (int i2 = 0; i2 < cx.k.a(); ++i2) {
            int n5;
            bi bi4 = (bi)cx.k.a(i2);
            if (!cx.t.i(eq.u.m) ? bi4 == null || bi4 == cx.g || bi4.cQ == 9 || bi4.bY || bi4.cQ == 10 || bi4.ah() || bi4.w() : (bi4.cR == cx.g.cR || bi4 == null || bi4 == cx.g || bi4.cQ == 9 || bi4.w() || bi4.cQ == 10 || bi4.bY) && bi4.cQ != 2) continue;
            if (bi4.db == 4 && bi4.cQ == 1 || (n5 = bi.c(n2, n3, bi4.bg, bi4.bh - bi4.bm / 4)) >= n4 && (!eq.u.a() || bi4.cQ != 2 || n5 >= 40 || !cl.fV)) continue;
            if (!bl2) {
                bl2 = true;
                bi3 = bi4;
            }
            boolean bl3 = true;
            for (int i3 = 0; i3 < aY.a(); ++i3) {
                bi bi5 = (bi)aY.a(i3);
                if (bi5 == null || bi4.cP != bi5.cP) continue;
                bl3 = false;
                break;
            }
            if (bl3) {
                bi2 = bi4;
                n4 = n5;
            }
            if (bi4.cQ != 2 || !cl.fV) continue;
            aY.a(bi2);
            cl.fV = false;
            cl.fW = 0;
            return bi2;
        }
        if (bl2 && bi2 == null) {
            aY.b();
            bi2 = bi3;
        }
        if (bi2 != null) {
            aY.a(bi2);
        } else {
            aY.b();
        }
        return bi2;
    }

    public void h(n n2) {
        int n3 = ap;
        if (af > 0) {
            n3 -= af * 30;
        }
        for (int i2 = 0; i2 < 8; ++i2) {
            Object object;
            fw fw2;
            int n4 = al + ez.b(ez.e(n3)) * aq / 1000 + aB;
            int n5 = am + ez.a(ez.e(n3)) * aq / 1000;
            n2.a(ey.hk, n4, n5, 3, false);
            int n6 = cl.d;
            if (i2 > 3) {
                n6 = cl.d == 0 ? 1 : 0;
            }
            if ((fw2 = cl.z[n6][i2 % 4 + (i2 % 4 > 1 ? 1 : 0)]) != null && fw2.c == fw.f) {
                object = fz.e(fw2.a);
                ((gb)object).a(n2, n4, n5, 3);
            } else if (fw2 != null && fw2.c == fw.g && (object = aw.a(4, fw2.a)) != null) {
                ((aw)object).a(n2, n4, n5, dw.aa, 0, 3);
            }
            n3 -= 45;
        }
    }

    public void c(int n2) {
        switch (n2) {
            case -4: {
                if (this.o()) break;
                gh.b().a();
                r.b(41, r.b);
                break;
            }
            case -3: {
                if (cl.w > 0) {
                    r.b(41, r.b);
                    eq.B.a(eq.b);
                    eq.B.a = 2;
                    return;
                }
                if (cl.x <= 0) break;
                r.b(41, r.b);
                eq.B.a(eq.b);
                eq.B.a = 3;
                return;
            }
            case -2: {
                break;
            }
            case -1: {
                if (t <= 0) break;
                r.b(41, r.b);
                eq.j.f();
                eq.j.a(eq.b);
                break;
            }
            case 0: {
                if (cx.Z) {
                    cx.Z = false;
                    break;
                }
                cx.b().u.a();
                break;
            }
            case 1: {
                r.b(41, r.b);
                if (s.a() - this.bp <= 500L) {
                    do.a().b();
                    this.bp = -1L;
                    this.bq = 0;
                    break;
                }
                cx.b().T.a();
                this.bp = -1L;
                this.bq = 0;
                break;
            }
            case 2: {
                if (cx.i != null && cx.i.cT == 2 || af != 0) break;
                r.b(41, r.b);
                af = 1;
                break;
            }
            case 3: {
                if (cx.i == null) break;
                cl.a.a();
                break;
            }
            case 4: {
                if (do.c) break;
                eq.t.a();
                break;
            }
            case 5: {
                r.b(41, r.b);
                cx.b().T.a();
            }
        }
    }

    public void i(n n2) {
        if (cl.S != null) {
            for (int i2 = 0; i2 < cl.S.b.a(); ++i2) {
                cb cb2 = (cb)cl.S.b.a(i2);
                if (cb2.b.compareTo(cx.g.cX) != 0 && !cb2.i) continue;
            }
        }
    }

    public void j(n n2) {
        if (ag > 0) {
            --ag;
            ey.b(n2, eq.ag - ah / 2 - 10, aj, ah + 20, 35, 12);
            m.s.a(n2, ak, eq.ag, aj + 7, 2, false);
            m.x.a(n2, "- " + fq.dj + gd.d() + " -", eq.ag, aj + 20, 2, false);
        }
    }

    public void a(n n2, String string) {
        if (ag > 0) {
            --ag;
            ey.b(n2, eq.ag - ah / 2 - 10, aj, ah + 20, 20, 12);
            m.s.a(n2, string, eq.ag, aj + 4, 2, false);
        }
    }

    public void a(String string) {
        ag = 80;
        ah = m.s.a(string);
        aj = eq.af / 8;
        ai = 0;
        if (ah < 80) {
            ah = 80;
        }
    }

    public static void k() {
        ag = 80;
        ak = "map";
        if (dm.l != null && eq.u.m < dm.l.length) {
            ak = dm.l[eq.u.m];
        }
        ah = m.s.a(ak);
        aj = eq.af / 8;
        ai = 0;
        if (ah < 80) {
            ah = 80;
        }
    }

    public void l() {
        if (aC) {
            if (eq.K) {
                if ((eq.au - aD) / 1000L > 15L) {
                    aC = false;
                }
            } else if ((eq.au - aD) / 1000L > 2L) {
                aC = false;
            }
            if (aB > 0 && (aB -= 20) < 0) {
                aB = 0;
            }
        } else if (aB < 100) {
            aB += 10;
        }
    }

    public static void m() {
        if (ax) {
            dg.ab[2][1] = eq.af - 31;
            dg.ab[4][0] = 0;
        } else {
            dg.ab[2][1] = eq.af - 145;
            dg.ab[4][0] = eq.ag - 20;
        }
    }

    public boolean d(int n2) {
        return n2 == 59 || n2 == 57 || n2 == 55 || n2 == 53;
    }

    public boolean e(int n2) {
        return n2 == 61 || n2 == 60 || n2 == 58 || n2 == 56 || n2 == 54;
    }

    public boolean f(int n2) {
        return n2 == 50;
    }

    public boolean g(int n2) {
        return n2 == 51 || n2 >= 37 && n2 <= 41;
    }

    public boolean h(int n2) {
        return n2 == 52 || n2 == 62 || n2 >= 42 && n2 <= 45;
    }

    public boolean i(int n2) {
        return this.e(n2) || this.d(n2);
    }

    public boolean n() {
        return cx.aq;
    }

    public boolean o() {
        return eq.u.m == 83 || eq.u.m == 84 || eq.u.m == 85 || eq.u.m == 86 || eq.u.m == 87;
    }

    public boolean j(int n2) {
        return n2 == 60 || n2 == 58 || n2 == 56 || n2 == 54;
    }

    public void a(int n2, long l2, int n3) {
        if (this.d(n2)) {
            bb = true;
            ba = (int)(l2 / 1000L + (long)n3);
        } else {
            bb = false;
            aZ = 0;
        }
    }

    public void p() {
        if (bb) {
            if (aZ >= 0) {
                aZ = (int)((long)ba - s.a() / 1000L);
            } else {
                bb = false;
                aZ = 0;
            }
        }
    }

    public void k(n n2) {
        if (bb && aZ >= 0) {
            ey.a(n2, fq.hk + aZ + "s", 70 - eq.ae, ab[0][1] + 15, 0);
        }
    }

    public void a(byte by2, byte by3, short s2) {
        if (by2 == -1) {
            return;
        }
        int n2 = 0;
        n2 = by2 == 4 ? 1 : (by2 == 5 ? 2 : (by2 == 2 ? 3 : 0));
        if (by3 != -1) {
            this.bc[n2] = by3;
        }
        if (s2 != -1) {
            this.bd[n2] = s2;
        }
    }

    public void a(n n2, int n3, int n4, int n5, int n6) {
        ey.a(n2, fq.hl, n3 - 5, n4 - 2 * n6, 0);
        bg.b(this.bh[4], n3, n4 - n6, 0, 3, n2);
        ey.a(n2, "" + cx.g.ej, n3 + n5, n4 - n6 - 3, 0);
        for (int i2 = 0; i2 < this.bc.length; ++i2) {
            if (this.bc[i2] > 0) {
                ey.hz.b(this.bf[i2] * 3 + eq.at / 3 % 3, n3, n4 + i2 * n6 + 2, 0, 3, n2);
            } else {
                ey.hz.b(this.bf[4] * 3 + eq.at / 3 % 3, n3, n4 + i2 * n6, 0, 3, n2);
            }
            bg.b(this.bh[i2], n3 + n5, n4 + i2 * n6 - 2, 0, 3, n2);
            ey.a(n2, "" + this.bc[i2], n3 + n5 + 10, n4 + i2 * n6 - 3, 0);
            n2.a(dw.af[3], 0, 32, 16, 16, 0, n3 + 3 * n5, n4 + i2 * n6, 3, false);
            ey.a(n2, "" + this.bd[i2], n3 + 3 * n5 + 10, n4 + i2 * n6 - 3, 0);
        }
    }

    public void q() {
        this.bj = null;
        this.bi = false;
    }

    public void l(n n2) {
        if (eq.u.m == 19) {
            if (this.bj == null) {
                this.bj = new x(50, 1080, 96, 0, 0, 1, 0);
            } else {
                this.bj.d();
                if (!this.bi) {
                    this.bj.b(n2);
                } else {
                    this.bj.H += 2;
                    this.bj.b(n2);
                    cx.g.bt = 0;
                    cx.g.db = 0;
                    cx.g.dc = 3;
                    cx.g.bg = this.bj.H + 30;
                    cx.g.bh = this.bj.I - 40;
                    cx.g.R();
                    cx.g.c(n2, -1);
                    if (this.bj.H > 1200) {
                        di.b().c = 1;
                        di.b().a();
                    }
                }
            }
        } else if (eq.u.m == 67) {
            if (this.bj == null) {
                this.bj = new x(50, 360, 672, 0, 0, 1, 0);
            } else {
                this.bj.d();
                if (!this.bi) {
                    this.bj.b(n2);
                } else {
                    this.bj.H += 2;
                    this.bj.b(n2);
                    cx.g.bt = 0;
                    cx.g.db = 0;
                    cx.g.dc = 3;
                    cx.g.bg = this.bj.H + 30;
                    cx.g.bh = this.bj.I - 40;
                    cx.g.R();
                    cx.g.c(n2, -1);
                    if (this.bj.H > 480) {
                        di.b().c = (byte)3;
                        di.b().a();
                    }
                }
            }
        }
    }

    public static boolean k(int n2) {
        return n2 == 82;
    }

    public void c(n n2, int n3, int n4) {
        if (this.n()) {
            return;
        }
        this.bk = cx.g.bg / gd.C;
        this.bl = cx.g.bh / gd.C;
        m.y.a(n2, this.bk + ":" + this.bl, n3, n4, 1, false);
    }

    public static void m(n n2) {
        if (bm == 0) {
            return;
        }
        eq.a(n2);
        int n3 = 110;
        if (eq.b != eq.e) {
            n3 = 0;
        }
        int n4 = m.x.a("18+ Ch\u01a1i qu\u00e1 180 ph\u00fat m\u1ed7i ng\u00e0y s\u1ebd h\u1ea1i s\u1ee9c kh\u1ecfe.");
        n2.a(0, 0.6f);
        n2.c(n3, 0, n4, 12, false);
        m.x.a(n2, "18+ Ch\u01a1i qu\u00e1 180 ph\u00fat m\u1ed7i ng\u00e0y s\u1ebd h\u1ea1i s\u1ee9c kh\u1ecfe.", n3, 0, 0, false);
    }

    public void n(n n2) {
        if (this.o() && bn != -1) {
            fi fi2 = ca.i((short)bn);
            if (fi2.a != null) {
                ey.a(n2, bo.toUpperCase(), eq.ae / 2, 5, 2, (byte)0);
                n2.a(fi2.a, eq.ae / 2 + m.w.a(bo), 10, 3, false);
            }
        }
    }

    static {
        x = 30;
        y = 38;
        V = new int[]{1, 3, 7, 9};
        W = new int[]{1, 3, 5, 7, 9};
        X = new String[]{"R", "T", "Y", "U", "I"};
        Z = s.a(4, 2);
        aa = s.a(4, 2);
        ab = s.a(5, 2);
        ac = s.a(5, 2);
        ad = 0;
        ak = "";
        al = eq.ae - 35;
        am = eq.af - 50;
        an = 24;
        ao = 50;
        ap = 285;
        aq = 50;
        ar = eq.ag - 60;
        as = eq.af - eq.ai - 14;
        ax = false;
        ay = true;
        az = false;
        aB = 0;
        aC = true;
        aD = 0L;
        aJ = new int[3];
        aK = new int[3];
        aY = new t("PaintInfoGameScr vecfocus");
        bm = 0;
        bn = -1;
    }
}

