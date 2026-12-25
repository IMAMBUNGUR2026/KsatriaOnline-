/*
 * Decompiled with CFR 0.152.
 */
public class fm
extends cg {
    public byte K;
    private static byte a = (byte)13;
    public int L;
    public int M;
    private int b;
    public int N;
    private int c;
    private int d;
    private int e;
    private int f;
    public int O;
    public int P;
    private int g;
    private int h;
    private int i;
    private static int j;
    private static int k;
    public boolean Q = false;
    public boolean R = false;
    public static int S;
    public static int T;
    public static int U;
    int V;
    int W;
    public String X = "";
    public static byte aM;
    public static byte aN;
    public static byte aO;
    public static aq[] aP;
    public static aq aQ;
    public static aq aR;
    public static aq aS;
    private static fm l;
    bt aT;
    public static int aU;
    public static int aV;
    public static int aW;
    public static int aX;
    public bp aY = null;
    public static boolean aZ;
    aq ba;
    public boolean bb;
    public bt bc;
    public boolean bd = false;
    public boolean be;
    public static int[] bf;
    public int bg = 0;
    public int bh = 0;
    private static String m;
    private static String[] n;
    public static int bi;
    public String[] bj;
    public String[] bk;
    public String[] bl = null;
    public int[] bm;
    public int[] bn;
    public int[] bo;
    public String bp;
    public int bq;
    public int br;
    public int bs;
    public int bt;
    public et bu = new et("MainTabNew moreInfoconten");
    private static int[] o;

    static {
        aM = (byte)20;
        aO = 0;
        aP = new aq[15];
        aU = 0;
        aX = 15;
        aZ = false;
        bf = new int[]{-5727870, -4543854, -477112, -1315861, -5859456, -3689060, -4807282, -9411756, -1845826, -5267575, -460632};
        m = "";
        n = new String[2];
        o = new int[]{-2701394, -6517641, -9411756, -7832985, -11844807};
    }

    public static fm g() {
        if (l == null) {
            l = new fm();
        }
        return l;
    }

    public fm() {
        if (fu.B) {
            aM = (byte)26;
        } else if (fu.X >= 240) {
            aM = (byte)24;
        }
        if (fu.Y < 240 && aM > 24) {
            aM = (byte)24;
        }
        U = fu.Y - (fu.ab << 1);
        aN = (byte)(aM / 5);
        j = fu.X / 32 + 1;
        k = fu.Y / 32 + 1;
        int n2 = fu.X / aM;
        if (n2 > 9) {
            n2 = 9;
        }
        int n3 = (fu.Y / 5 << 2) - fu.ab / 2;
        if (fu.B) {
            n3 += fu.ab / 2;
        }
        if ((n3 /= aM) > 8) {
            n3 = 8;
        }
        this.b = (n2 - 1) * aM - aN * 3 + (fu.D ? aN : (byte)0);
        this.N = n3 * aM + aN;
        if (this.N % 2 != 0) {
            --this.N;
        }
        if (fu.B) {
            if (fu.X >= 380) {
                aU = 170;
                aX = 5;
                U = this.N - aM - aN;
                this.L = (fu.X - n2 * aM - aU) / 2;
                aV = fu.X - this.L - aU;
                aW = 0 + fu.Y / 5;
            } else if (fu.X > 315) {
                aZ = true;
                if (bs.l == 1) {
                    bs.l = (byte)2;
                }
                n2 = 8;
                this.b = 7 * aM - aN * 3;
                aU = 130;
                aX = 5;
                U = this.N - aM - aN;
                aV = fu.X - this.L - aU + 5;
                aW = 0 + fu.Y / 5;
            }
        }
        if (aZ) {
            this.L = -5;
            aV = this.L + this.b + aM + (aN << 1);
            aU = fu.X - aV;
        } else {
            this.L = (fu.X - n2 * aM - aU) / 2;
        }
        this.M = 0;
        this.c = this.b / 32;
        this.d = this.N / 32;
        S = this.b / aM * aM;
        T = (this.N / aM - 1) * aM;
        this.h = S / 32;
        this.i = T / 32;
        this.e = fu.X - (this.L - 9) - 72;
        if (fu.B && this.e > fu.X - 112) {
            this.e = fu.X - 112;
        }
        this.f = 5;
        if (fu.D) {
            this.f = 2;
        }
        this.O = 0;
        this.P = fu.Y / 10 - 21;
        if (fu.D) {
            this.P += 4;
        }
        this.g = aN + aM;
        if (this.g > 32) {
            this.g = 32;
        }
    }

    public void b() {
    }

    public void a(String string) {
    }

    public void c() {
        p.e.a(0, 0, 0, 0);
        if (fu.B) {
            if (fu.a == fu.v) {
                if (fu.v.c != null && fu.v.c != fu.v && fu.v.c != fu.w) {
                    fu.v.c.c();
                    return;
                }
                fu.c.c();
                return;
            }
            if (fu.a == fu.w) {
                if (fu.v.c != null && fu.v.c != fu.v && fu.v.c != fu.w) {
                    fu.w.c.c();
                    return;
                }
                fu.c.c();
                return;
            }
            if (fu.a == fu.x) {
                if (fu.x.c != null) {
                    fu.x.c.c();
                    return;
                }
                fu.c.c();
            }
        }
    }

    public final void e(int n2) {
    }

    public static void a(bx bx2, int n2) {
        fu.a(bx2);
        cn.g.c(bx2, fu.Z, fu.Y / 10 + 15, n2);
    }

    public final void a(bx bx2, String string, int n2, et et2, boolean n3) {
        int n4;
        int n5 = et2.c();
        if (fu.C) {
            fm.c(bx2, 0, 0, fu.X, fu.Y, 0);
            fm.c(bx2, this.e, this.f, 66, 32, 1);
            fm.c(bx2, this.L + aM + (aN << 1), 0 + fu.Y / 5, this.b, this.N, 1);
        } else {
            int n6;
            n4 = 0;
            while (n4 < j) {
                n6 = 0;
                while (n6 < k) {
                    bx2.a(aP[0], n4 << 5, n6 << 5, 0);
                    ++n6;
                }
                ++n4;
            }
            n4 = 0;
            while (n4 < 3) {
                bx2.a(aP[1], this.e + n4 * 22, this.f, 0);
                ++n4;
            }
            n4 = 0;
            while (n4 <= this.c) {
                n6 = 0;
                while (n6 <= this.d) {
                    if (n4 == 0 || n4 == this.c || n6 == this.d || n6 == 0) {
                        if (n4 == this.c) {
                            if (n6 == this.d) {
                                bx2.a(aP[1], this.L + aM + (aN << 1) + this.b - 32, 0 + fu.Y / 5 + this.N - 32, 0);
                            } else {
                                bx2.a(aP[1], this.L + aM + (aN << 1) + this.b - 32, 0 + (n6 << 5) + fu.Y / 5, 0);
                            }
                        } else if (n6 == this.d) {
                            bx2.a(aP[1], this.L + aM + (aN << 1) + (n4 << 5), 0 + fu.Y / 5 + this.N - 32, 0);
                        } else {
                            bx2.a(aP[1], this.L + aM + (aN << 1) + (n4 << 5), 0 + (n6 << 5) + fu.Y / 5, 0);
                        }
                    }
                    ++n6;
                }
                ++n4;
            }
        }
        cg.a(bx2, string, this.L + aM + (aN << 1) + this.b / 2, 0 + fu.Y / 5 + aM / 2 - 6, 2);
        cn.r.a(bx2, 0, 0, !fu.D, fu.D ? o.i : o.j);
        bx2.a(aP[4], 0, 0, 14, 14, 0, this.e + 4, this.f + 2, 0);
        bx2.a(aP[4], 0, 14, 14, 14, 0, this.e + 4, this.f + 17, 0);
        if (n3 != 0) {
            cf.x.b(10, this.e - 12, this.f + 10, 0, 3, bx2);
            if (cn.g.cO != null) {
                o.j.a(bx2, j.a(cn.g.cO.n), this.e + 19, this.f + 3, 0, false);
                o.j.a(bx2, j.a((long)cn.g.cO.l), this.e + 19, this.f + 18, 0, false);
            }
        } else {
            o.j.a(bx2, j.a(cn.g.bC), this.e + 19, this.f + 3, 0, false);
            o.j.a(bx2, j.a(cn.g.bB), this.e + 19, this.f + 18, 0, false);
        }
        if (fu.C) {
            fm.c(bx2, this.L + aN, 0 + fu.Y / 5 + aM * n2, aN + aM, aM, 1);
        } else if (aN + aM > 32) {
            bx2.a(aP[1], 0, 0, aM, aM, 0, this.L + aN, 0 + fu.Y / 5 + aM * n2, 0);
            bx2.a(aP[1], 0, 0, aN, aM, 0, this.L + aN + aM, 0 + fu.Y / 5 + aM * n2, 0);
        } else {
            bx2.a(aP[1], 0, 0, aN + aM, aM, 0, this.L + aN, 0 + fu.Y / 5 + aM * n2, 0);
        }
        if (!fu.B && aO == 0) {
            bx2.a(bf[3]);
            bx2.b(this.L + aN + 1, 0 + fu.Y / 5 + aM * n2 + 1, aN + aM - 3, aM - 5);
        }
        bx2.a(bf[0]);
        n4 = 0;
        while (n4 < n5) {
            fm fm2 = (fm)et2.a(n4);
            int n7 = 0;
            if (n4 != n2) {
                bx2.b(this.L + aN, 0 + fu.Y / 5 + aM * n4, aN + aM, aM);
            } else if (aO == 0 || fu.B) {
                n7 = -1 + fu.aj / 2 % 3;
            }
            n3 = fm2.K;
            if (n3 > a) {
                n3 = this.K;
            }
            bx2.a(aP[3], 0, n3 << 4, 16, 16, 0, this.L + aN + aN / 2 + aM / 2 + n7, 0 + fu.Y / 5 + aM / 2 + aM * n4, 3);
            if (fm2.K == 2 && bq.t > 0) {
                cf.u.b(fu.aj / 4 % 2, this.L + aN + aN / 2 + aM + n7 - 4, 0 + fu.Y / 5 + aM + aM * n4 - 6, 0, 3, bx2);
            } else if (fm2.K == 3 && bq.u > 0) {
                cf.u.b(2 + fu.aj / 4 % 2, this.L + aN + aN / 2 + aM + n7 - 4, 0 + fu.Y / 5 + aM + aM * n4 - 6, 0, 3, bx2);
            }
            ++n4;
        }
        if (fu.C) {
            fm.c(bx2, this.L + aM + aN * 3, 0 + fu.Y / 5 + aM, S, T, 2);
        } else {
            n4 = 0;
            while (n4 <= this.h) {
                int n8 = 0;
                while (n8 <= this.i) {
                    if (n4 == this.h) {
                        if (n8 == this.i) {
                            bx2.a(aP[2], this.L + aM + aN * 3 + S - 32, 0 + fu.Y / 5 + aM + T - 32, 0);
                        } else {
                            bx2.a(aP[2], this.L + aM + aN * 3 + S - 32, 0 + fu.Y / 5 + aM + (n8 << 5), 0);
                        }
                    } else if (n8 == this.i) {
                        bx2.a(aP[2], this.L + aM + aN * 3 + (n4 << 5), 0 + fu.Y / 5 + aM + T - 32, 0);
                    } else {
                        bx2.a(aP[2], this.L + aM + aN * 3 + (n4 << 5), 0 + fu.Y / 5 + aM + (n8 << 5), 0);
                    }
                    ++n8;
                }
                ++n4;
            }
        }
        if (aU > 0) {
            fu.a(bx2);
            if (fu.C) {
                fm.c(bx2, aV, aW, aU, this.N, 12);
            } else {
                int n9 = aU / 32;
                int n10 = this.N / 32;
                n3 = 0;
                while (n3 <= n9) {
                    n2 = 0;
                    while (n2 <= n10) {
                        if (n3 == n9) {
                            if (n2 == n10) {
                                bx2.a(aP[12], aV + aU - 32, aW + this.N - 32, 0);
                            } else {
                                bx2.a(aP[12], aV + aU - 32, aW + (n2 << 5), 0);
                            }
                        } else if (n2 == n10) {
                            bx2.a(aP[12], aV + (n3 << 5), aW + this.N - 32, 0);
                        } else {
                            bx2.a(aP[12], aV + (n3 << 5), aW + (n2 << 5), 0);
                        }
                        ++n2;
                    }
                    ++n3;
                }
            }
            int n11 = aV;
            while (n11 < aV + aU) {
                bx2.c(n11, aW + aM, 4, 1);
                n11 += 6;
            }
        }
    }

    public final void a(bx bx2, boolean bl2) {
        if (aU > 0) {
            this.c(bx2, bl2);
            return;
        }
        this.b(bx2, bl2);
    }

    public final void b(bx bx2, boolean bl2) {
        int n2;
        ev.g = 10;
        bx2.d(-bx2.a(), -bx2.b(), fu.X, fu.Y);
        bx2.a();
        bx2.b();
        int n3 = 1;
        if (this.bj != null) {
            n3 = this.bj.length;
        }
        if (this.bl != null) {
            n3 += this.bl.length;
        }
        if (this.bu != null && this.bu.c() > 0 && this.bl == null) {
            ++n3;
        }
        if ((n3 = (n3 + 1) * fu.ac + 8) > U) {
            n3 = U;
        }
        if (this.bs + this.bq > fu.X) {
            this.bs = fu.X / 2 - this.bq / 2;
        }
        int n4 = this.bt;
        bx2.a(bf[10]);
        bx2.c(this.bs - 1, n4 - 1, this.bq + 2, n3 + 2);
        bx2.a(bf[2]);
        bx2.c(this.bs, n4, this.bq + 1, n3 + 1);
        if (fu.C) {
            fm.c(bx2, this.bs, n4, this.bq, n3, 4);
        } else {
            n2 = this.bq / 32;
            int n5 = n3 / 32;
            int n6 = 0;
            while (n6 <= n2) {
                int n7 = 0;
                while (n7 <= n5) {
                    if (n6 == n2) {
                        if (n7 == n5) {
                            bx2.a(aP[12], this.bs + this.bq - 32, n4 + n3 - 32, 0);
                        } else {
                            bx2.a(aP[12], this.bs + this.bq - 32, n4 + (n7 << 5), 0);
                        }
                    } else if (n7 == n5) {
                        bx2.a(aP[12], this.bs + (n6 << 5), n4 + n3 - 32, 0);
                    } else {
                        bx2.a(aP[12], this.bs + (n6 << 5), n4 + (n7 << 5), 0);
                    }
                    ++n7;
                }
                ++n6;
            }
        }
        bx2.d(this.bs + 1, n4 + 1, this.bq - 2, n3 - 2);
        if (!bl2 && this.bp != null) {
            n2 = n4 + 2;
            if (this.bj == null && dx.h) {
                n2 = n4 + 6;
            }
            fm.a(bx2, this.bs + this.bq / 2, n2, this.bq, this.bp, this.br);
        }
        if (!bl2 && this.aY != null) {
            bx2.d(this.bs, n4 + fu.ac, this.bq, U - fu.ac - 20);
            bx2.a(0, -this.aY.f);
        }
        if (this.bl != null) {
            n2 = 0;
            while (n2 < this.bl.length) {
                fm.a(this.bo[n2]).a(bx2, this.bl[n2], this.bs + 4, (n4 += fu.ac) + 2, 0, true);
                ++n2;
            }
        }
        if (this.bl == null && this.bu.c() > 0) {
            n4 += fu.ac;
        }
        n2 = 0;
        while (n2 < this.bu.c()) {
            dm dm2 = (dm)this.bu.a(n2);
            if (dm2 != null) {
                if (this.bl != null) {
                    bw.r.a(this.bs + 4 + this.bl[0].length() * 5 + 3 + n2 * 15, n4 - fu.ac / 2 + (this.bl.length == 1 ? fu.ac : 0), 13, 13, bx2, 0);
                } else {
                    bw.r.a(this.bs + 4 + 16 + n2 * 15, n4 + fu.ac - 8, 13, 13, bx2, 0);
                }
                if (dm2.a != -1) {
                    j j2 = bw.b(dm2.a);
                    if (j2 != null) {
                        if (this.bl != null && this.bl[0] != null) {
                            j2.b(bx2, this.bs + 4 + this.bl[0].length() * 5 + 3 + n2 * 15 + 1, n4 - fu.ac / 2 + 1 + (this.bl.length == 1 ? fu.ac : 0), 21, 1, 0);
                        } else {
                            j2.b(bx2, this.bs + 4 + 16 + n2 * 15, n4 + fu.ac + 1 - 8, 21, 1, 0);
                        }
                    } else {
                        bw.c(dm2.a);
                    }
                }
            }
            ++n2;
        }
        if (this.bj != null) {
            n2 = 0;
            while (n2 < this.bj.length) {
                if (this.bj[n2] != null) {
                    o o2 = null;
                    o2 = this.bm != null ? fm.a(this.bm[n2]) : o.j;
                    o2.a(bx2, this.bj[n2], this.bs + 4, n4 + 2 + (n2 + 1) * fu.ac, 0, true);
                    if (this.bk != null) {
                        int n8 = o2.a(this.bj[n2]) + 5;
                        o2 = fm.a(this.bn[n2]);
                        o2.a(bx2, this.bk[n2], this.bs + n8 + 4, n4 + 2 + (n2 + 1) * fu.ac, 0, true);
                    }
                }
                ++n2;
            }
        } else if (!bl2) {
            if (this.bp != null) {
                n2 = n4 + 2;
                if (this.bj == null && dx.h) {
                    n2 = n4 + 6;
                }
                fm.a(bx2, this.bs + this.bq / 2, n2, this.bq, this.bp, this.br);
            }
        } else if (this.bp != null) {
            fm.a(bx2, this.bs + this.bq / 2, n4 + fu.ac / 4, this.bq, this.bp, this.br);
        }
        if (this.bc != null) {
            this.bc.a(bx2, this.bs + this.bq - bt.j / 2, n4 + n3 - bt.k);
            if (this.bg == 0 || this.bh == 0) {
                this.bg = this.bs + this.bq - bt.j / 2;
                this.bh = n4 + n3 - bt.k;
            }
        }
        fu.a(bx2);
    }

    public void a() {
        if (this.bc != null) {
            if (this.bg != 0 && this.bh != 0) {
                this.bc.a(this.bg, this.bh, cf.r, this.bc.a);
            }
            if (fu.B) {
                this.bc.b();
                return;
            }
            if (fu.al[5]) {
                fu.al[5] = false;
                this.bc.a();
            }
        }
    }

    public final void c(bx bx2, boolean n2) {
        ev.g = 10;
        fu.a(bx2);
        int n3 = aV;
        int n4 = aW;
        int n5 = n3 + 1;
        int n6 = n4 + 1;
        int n7 = aU - 2;
        int n8 = this.N - 2;
        boolean bl2 = false;
        if (!n2) {
            fm.a(bx2, n3 + aU / 2, n4 + aM / 2 - 5, aU, this.bp, this.br);
            if (this.aY != null) {
                bx2.d(n3, n4 + aM + 2, aU, U - aM - 2);
                n5 = n3;
                n6 = n4 + aM + 2;
                n7 = aU;
                n8 = U - aM - 2;
                bl2 = true;
            }
            n4 += aM - fu.ac + fu.ac / 4;
        }
        bx2.d(n5, n6, n7, n8);
        if (bl2) {
            bx2.a(0, -this.aY.f);
        }
        if (this.bl != null) {
            n5 = 0;
            while (n5 < this.bl.length) {
                fm.a(this.bo[n5]).a(bx2, this.bl[n5], n3 + 4, (n4 += fu.ac) + 2, 0, true);
                ++n5;
            }
        }
        if (this.bl == null && this.bu.c() > 0) {
            n4 += fu.ac;
        }
        n5 = 0;
        while (n5 < this.bu.c()) {
            dm dm2 = (dm)this.bu.a(n5);
            if (dm2 != null) {
                if (this.bo != null) {
                    bw.r.a(n3 + 4 + this.bl[0].length() * 5 + 3 + n5 * 15, n4 - fu.ac / 2 + (this.bl.length == 1 ? fu.ac : 0), 13, 13, bx2, 0);
                } else {
                    bw.r.a(n3 + 4 + 16 + n5 * 15, n4 - fu.ac / 2 + fu.ac, 13, 13, bx2, 0);
                }
                if (dm2.a != -1) {
                    j j2 = bw.b(dm2.a);
                    if (j2 != null) {
                        if (this.bl != null && this.bl[0] != null) {
                            j2.b(bx2, n3 + 4 + this.bl[0].length() * 5 + 3 + n5 * 15 + 1, n4 - fu.ac / 2 + 1 + (this.bl.length == 1 ? fu.ac : 0), 21, 1, 0);
                        } else {
                            j2.b(bx2, n3 + 4 + 16 + n5 * 15, n4 - fu.ac / 2 + fu.ac + 1, 21, 1, 0);
                        }
                    } else {
                        bw.c(dm2.a);
                    }
                }
            }
            ++n5;
        }
        if (this.bj != null) {
            eb eb2 = ah.i;
            if (this.R && eb2 != null) {
                o.j.a(bx2, String.valueOf(df.ad) + eb2.S + " + " + eb2.ap / 10 + "," + eb2.ap % 10 + "%", n3 + 4, (n4 += fu.ac) + 2, 0, true);
                n4 += fu.ac;
                int n9 = eb2.aq / 24;
                int n10 = eb2.aq % 24;
                n2 = (int)((long)eb2.F - eb2.a() / 60000L);
                if (n2 > 0) {
                    o.m.a(bx2, String.valueOf(df.fz) + " " + cf.a(n2), n3 + 4, n4 + 2, 0, true);
                    n4 += fu.ac;
                }
                o.j.a(bx2, String.valueOf(df.fI) + n9 + "d " + n10 + "h", n3 + 4, n4 + 2, 0, true);
                n4 += fu.ac;
                if (eb2.au != null) {
                    fm.a(bw.e[eb2.au.a]).a(bx2, String.valueOf(bw.d[eb2.au.a]) + ": " + eb2.au.b + "-" + eb2.au.c, n3 + 4, n4 + 2, 0, true);
                }
                o.j.a(bx2, String.valueOf(df.fJ) + ": " + eb2.ar + "/" + eb2.as, n3 + 4, (n4 += fu.ac) + 2, 0, true);
                n4 += fu.ac;
                int n11 = 0;
                while (n11 < df.gB.length) {
                    o.j.a(bx2, String.valueOf(df.gB[n11]) + ": " + eb2.av[n11] + "/" + eb2.at, n3 + 4, n4 + 2, 0, true);
                    n4 += fu.ac;
                    ++n11;
                }
                n11 = 0;
                while (n11 < eb2.j.length) {
                    if (eb2.j[n11].a > 6) {
                        String string = String.valueOf(bw.d[eb2.j[n11].a]) + ": " + bw.a((int)bw.f[eb2.j[n11].a], eb2.j[n11].b);
                        fm.a(bw.e[eb2.j[n11].a]).a(bx2, string, n3 + 4, n4 + 2, 0, true);
                        n4 += fu.ac;
                    }
                    ++n11;
                }
            } else {
                int n12 = 0;
                while (n12 < this.bj.length) {
                    if (this.bj[n12] != null) {
                        o o2 = null;
                        o2 = this.bm != null ? fm.a(this.bm[n12]) : o.j;
                        o2.a(bx2, this.bj[n12], n3 + 4, n4 + 2 + (n12 + 1) * fu.ac, 0, true);
                        if (this.bk != null) {
                            n2 = o2.a(this.bj[n12]) + 5;
                            o2 = fm.a(this.bn[n12]);
                            o2.a(bx2, this.bk[n12], n3 + n2 + 4, n4 + 2 + (n12 + 1) * fu.ac, 0, true);
                        }
                    }
                    ++n12;
                }
            }
        } else if (n2) {
            o.f.a(bx2, this.bp, n3 + aU / 2, n4 + aM / 2 - 5, 2, true);
        }
        fu.a(bx2);
    }

    public static void a(bx bx2, int n2, int n3, int n4, String string, int n5) {
        if (o.c.a(string) <= n4) {
            o o2 = fm.b(n5);
            o2.a(bx2, string, n2, n3, 2, true);
            return;
        }
        if (m.compareTo(string.trim()) != 0) {
            String string2 = string;
            m = string2.trim();
            n = new String[2];
            int n6 = 0;
            while (n6 < n.length) {
                fm.n[n6] = "";
                ++n6;
            }
            String[] stringArray = o.a(m, " ");
            int n7 = 0;
            while (n7 < stringArray.length) {
                if (n7 <= stringArray.length / 2) {
                    n[0] = String.valueOf(n[0]) + stringArray[n7];
                    if (n7 < stringArray.length / 2) {
                        n[0] = String.valueOf(n[0]) + " ";
                    }
                } else {
                    n[1] = String.valueOf(n[1]) + stringArray[n7];
                    if (n7 < stringArray.length - 1) {
                        n[1] = String.valueOf(n[1]) + " ";
                    }
                }
                ++n7;
            }
        }
        o o3 = fm.a(n5);
        o3.a(bx2, n[0], n2, n3 - 6, 2, true);
        o3.a(bx2, n[1], n2, n3 + 6, 2, true);
    }

    public static o a(int n2) {
        int n3 = n2;
        if (n2 >= 20 && n2 < 30) {
            n3 = n2 - 20;
        } else if (n2 >= 30 && n2 < 40) {
            n3 = n2 - 30;
        } else if (n2 >= 40 && n2 < 50) {
            n3 = n2 - 40;
        }
        switch (n3) {
            case 0: {
                return o.j;
            }
            case 1: {
                return o.n;
            }
            case 2: {
                return o.k;
            }
            case 3: {
                return o.p;
            }
            case 4: {
                return o.l;
            }
            case 5: {
                return o.o;
            }
            case 6: {
                return o.m;
            }
            case 7: {
                return o.i;
            }
            case 8: {
                return o.r;
            }
        }
        return o.j;
    }

    public static o b(int n2) {
        int n3 = n2;
        if (n2 >= 20 && n2 < 30) {
            n3 = n2 - 20;
        } else if (n2 >= 30 && n2 < 40) {
            n3 = n2 - 30;
        } else if (n2 >= 40 && n2 < 50) {
            n3 = n2 - 40;
        }
        switch (n3) {
            case 0: {
                return o.f;
            }
            case 1: {
                return o.b;
            }
            case 2: {
                return o.d;
            }
            case 3: {
                return o.e;
            }
            case 4: {
                return o.a;
            }
            case 5: {
                return o.g;
            }
            case 7: {
                return o.c;
            }
            case 8: {
                return o.r;
            }
        }
        return o.f;
    }

    public final void b(et et2) {
        if (et2 == null) {
            return;
        }
        int n2 = et2.c();
        if (n2 == 0) {
            return;
        }
        int n3 = aW + this.N;
        int n4 = aV;
        if (n2 == 1) {
            bt bt2 = (bt)et2.a(0);
            if (aZ) {
                bt2.a(n4 + aU / 2, n3 - 10, cf.v, bt2.a);
                return;
            }
            bt2.a(n4 + aU / 2, n3 - 15, null, bt2.a);
            return;
        }
        if (n2 == 2) {
            bt bt3 = (bt)et2.a(0);
            if (aZ) {
                bt3.a(n4 + aU / 4, n3 - 10, cf.v, bt3.a);
            } else {
                bt3.a(n4 + aU / 4, n3 - 15, null, bt3.a);
            }
            bt bt4 = (bt)et2.a(1);
            if (aZ) {
                bt4.a(n4 + aU / 4 * 3 + 2, n3 - 10, cf.v, bt4.a);
                return;
            }
            bt4.a(n4 + aU / 4 * 3 + 2, n3 - 15, null, bt4.a);
            return;
        }
        int n5 = 0;
        while (n5 < n2) {
            bt bt5 = (bt)et2.a(n5);
            if (n5 == n2 - 1 && n2 % 2 == 1) {
                if (aZ) {
                    bt5.a(n4 + aU / 2, n3 - 10, cf.v, bt5.a);
                } else {
                    bt5.a(n4 + aU / 2, n3 - 15 - (n2 - 1) / 2 * 30 + n5 / 2 * 30, null, bt5.a);
                }
            } else if (aZ) {
                bt5.a(n4 + aU / 4 + n5 % 2 * (aU / 2 + 2), n3 - 10 - (n2 - 1) / 2 * 22 + n5 / 2 * 22, cf.v, bt5.a);
            } else {
                bt5.a(n4 + aU / 4 + n5 % 2 * (aU / 2 + 2), n3 - 15 - (n2 - 1) / 2 * 30 + n5 / 2 * 30, null, bt5.a);
            }
            ++n5;
        }
    }

    public static void c(bx bx2, int n2, int n3, int n4, int n5, int n6) {
        bx2.a(o[n6]);
        bx2.c(n2, n3, n4, n5);
    }
}

