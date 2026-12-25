/*
 * Decompiled with CFR 0.152.
 */
public class dw
extends ey {
    public byte a;
    public static byte b = (byte)13;
    public static final byte c = 0;
    public static final byte d = 1;
    public static final byte e = 2;
    public static final byte f = 3;
    public static final byte g = 4;
    public static final byte h = 5;
    public static final byte i = 6;
    public static final byte j = 7;
    public static final byte k = 8;
    public static final byte l = 9;
    public static final byte m = 10;
    public static final byte n = 11;
    public static final byte o = 12;
    public static final byte p = 13;
    public static final byte q = 14;
    public static final byte r = 15;
    public static final byte s = 16;
    public static final byte t = 17;
    public static final byte u = 0;
    public static final byte v = 1;
    public static final byte w = 2;
    public static final byte x = 3;
    public static final byte y = 4;
    public static final byte z = 5;
    public static final byte A = 6;
    public static final byte B = 7;
    public static final byte C = 8;
    public int D;
    public int E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public int P;
    public static int Q;
    public static int R;
    public boolean S = false;
    public boolean T = false;
    public static int U;
    public static int V;
    public static int W;
    int X;
    int Y;
    public String Z = "";
    public static byte aa;
    public static byte ab;
    public static byte ac;
    public static final byte ad = 0;
    public static final byte ae = 1;
    public static p[] af;
    public static p ag;
    public static p ah;
    public static p ai;
    public static dw aj;
    en ak;
    public static int al;
    public static int am;
    public static int an;
    public static int ao;
    public dt ap = null;
    public static boolean aq;
    p ar;
    public boolean as;
    public boolean at;
    public en au;
    public boolean av = false;
    public boolean aw;
    public static int[] ax;
    public int ay = 0;
    public int az = 0;
    static String aA;
    static String[] aB;
    public static int aC;
    public String[] aD;
    public String[] aE;
    public String[] aF = null;
    public int[] aG;
    public int[] aH;
    public int[] aI;
    public String aJ;
    public int aK;
    public int aL;
    public int aM;
    public int aN;
    public t aO = new t("MainTabNew moreInfoconten");
    static int[] aP;

    public static dw a() {
        if (aj == null) {
            aj = new dw();
        }
        return aj;
    }

    public dw() {
        int n2;
        if (eq.I) {
            aa = (byte)26;
        } else if (eq.ae >= 240) {
            aa = (byte)24;
        }
        if (eq.af < 240 && aa > 24) {
            aa = (byte)24;
        }
        W = eq.af - eq.ai * 2;
        ab = (byte)(aa / 5);
        Q = eq.ae / 32 + 1;
        R = eq.af / 32 + 1;
        int n3 = eq.ae / aa;
        if (n3 > 9) {
            n3 = 9;
        }
        int n4 = eq.af / 5 * 4 - eq.ai / 2;
        if (eq.I) {
            n4 += eq.ai / 2;
        }
        if ((n2 = n4 / aa) > 8) {
            n2 = 8;
        }
        this.F = (n3 - 1) * aa - ab * 3 + (eq.K ? ab : (byte)0);
        this.G = n2 * aa + ab;
        if (this.G % 2 != 0) {
            --this.G;
        }
        if (eq.I) {
            if (eq.ae >= 380) {
                al = 170;
                ao = 5;
                W = this.G - aa - ab;
                this.D = (eq.ae - n3 * aa - al) / 2;
                am = eq.ae - this.D - al;
                an = this.E + eq.af / 5;
            } else if (eq.ae > 315) {
                aq = true;
                if (dc.r == 1) {
                    dc.r = (byte)2;
                }
                n3 = 8;
                this.F = (n3 - 1) * aa - ab * 3;
                al = 130;
                ao = 5;
                W = this.G - aa - ab;
                am = eq.ae - this.D - al + 5;
                an = this.E + eq.af / 5;
            }
        }
        if (aq) {
            this.D = -5;
            am = this.D + this.F + aa + ab * 2;
            al = eq.ae - am;
        } else {
            this.D = (eq.ae - n3 * aa - al) / 2;
        }
        this.E = 0;
        this.H = this.F / 32;
        this.I = this.G / 32;
        U = this.F / aa * aa;
        V = (this.G / aa - 1) * aa;
        this.O = U / 32;
        this.P = V / 32;
        this.J = eq.ae - (this.D - 9) - 72;
        if (eq.I && this.J > eq.ae - 112) {
            this.J = eq.ae - 112;
        }
        this.K = 5;
        if (eq.K) {
            this.K = 2;
        }
        this.L = 0;
        this.M = eq.af / 10 - 21;
        if (eq.K) {
            this.M += 4;
        }
        this.N = ab + aa;
        if (this.N > 32) {
            this.N = 32;
        }
    }

    public void b() {
    }

    public void a(String string) {
    }

    public void c() {
        de.aX.a(0, 0, 0, 0);
        if (eq.I) {
            if (eq.b == eq.B) {
                if (eq.B.aV != null && eq.B.aV != eq.B && eq.B.aV != eq.C) {
                    eq.B.aV.a();
                } else {
                    eq.e.a();
                }
            } else if (eq.b == eq.C) {
                if (eq.B.aV != null && eq.B.aV != eq.B && eq.B.aV != eq.C) {
                    eq.C.aV.a();
                } else {
                    eq.e.a();
                }
            } else if (eq.b == eq.D) {
                if (eq.D.aV != null) {
                    eq.D.aV.a();
                } else {
                    eq.e.a();
                }
            }
        }
    }

    public void b_(int n2) {
    }

    public void a(n n2, int n3) {
        eq.a(n2);
        cx.g.d(n2, eq.ag, eq.af / 10 + 15, n3);
    }

    public void a(n n2, String string, int n3, t t2, boolean bl2) {
        int n4;
        int n5;
        int n6;
        int n7 = t2.a();
        if (eq.J) {
            dw.a(n2, 0, 0, eq.ae, eq.af, 0);
            dw.a(n2, this.J, this.K, 66, 32, 1);
            dw.a(n2, this.D + aa + ab * 2, this.E + eq.af / 5, this.F, this.G, 1);
        } else {
            int n8;
            for (n6 = 0; n6 < Q; ++n6) {
                for (n8 = 0; n8 < R; ++n8) {
                    n2.a(af[0], n6 * 32, n8 * 32, 0, false);
                }
            }
            for (n6 = 0; n6 < 3; ++n6) {
                n2.a(af[1], this.J + 22 * n6, this.K, 0, false);
            }
            for (n6 = 0; n6 <= this.H; ++n6) {
                for (n8 = 0; n8 <= this.I; ++n8) {
                    if (n6 != 0 && n6 != this.H && n8 != this.I && n8 != 0) continue;
                    if (n6 == this.H) {
                        if (n8 == this.I) {
                            n2.a(af[1], this.D + aa + ab * 2 + this.F - 32, this.E + eq.af / 5 + this.G - 32, 0, false);
                            continue;
                        }
                        n2.a(af[1], this.D + aa + ab * 2 + this.F - 32, this.E + n8 * 32 + eq.af / 5, 0, false);
                        continue;
                    }
                    if (n8 == this.I) {
                        n2.a(af[1], this.D + aa + ab * 2 + n6 * 32, this.E + eq.af / 5 + this.G - 32, 0, false);
                        continue;
                    }
                    n2.a(af[1], this.D + aa + ab * 2 + n6 * 32, this.E + n8 * 32 + eq.af / 5, 0, false);
                }
            }
        }
        ey.a(n2, string, this.D + aa + ab * 2 + this.F / 2, this.E + eq.af / 5 + aa / 2 - 6, 2);
        cx.t.a(n2, 0, 0, !eq.K, eq.K ? m.w : m.x);
        n2.a(af[4], 0, 0, 14, 14, 0, this.J + 4, this.K + 2, 0, false);
        n2.a(af[4], 0, 14, 14, 14, 0, this.J + 4, this.K + 17, 0, false);
        if (bl2) {
            dg.R.b(10, this.J - 12, this.K + 10, 0, 3, n2);
            if (cx.g.dm != null) {
                m.x.a(n2, bg.a(cx.g.dm.n), this.J + 19, this.K + 3, 0, false);
                m.x.a(n2, bg.a((long)cx.g.dm.l), this.J + 19, this.K + 18, 0, false);
            }
        } else {
            m.x.a(n2, bg.a(cx.g.bR), this.J + 19, this.K + 3, 0, false);
            m.x.a(n2, bg.a(cx.g.bQ), this.J + 19, this.K + 18, 0, false);
        }
        if (eq.J) {
            dw.a(n2, this.D + ab, this.E + eq.af / 5 + aa * n3, ab + aa, (int)aa, 1);
        } else if (ab + aa > 32) {
            n2.a(af[1], 0, 0, aa, aa, 0, this.D + ab, this.E + eq.af / 5 + aa * n3, 0, false);
            n2.a(af[1], 0, 0, ab, aa, 0, this.D + ab + aa, this.E + eq.af / 5 + aa * n3, 0, false);
        } else {
            n2.a(af[1], 0, 0, ab + aa, aa, 0, this.D + ab, this.E + eq.af / 5 + aa * n3, 0, false);
        }
        if (!eq.I && ac == 0) {
            n2.a(ax[3]);
            n2.b(this.D + ab + 1, this.E + eq.af / 5 + aa * n3 + 1, ab + aa - 3, aa - 5, false);
        }
        n2.a(ax[0]);
        for (n6 = 0; n6 < n7; ++n6) {
            dw dw2 = (dw)t2.a(n6);
            n5 = 0;
            if (n6 != n3) {
                n2.b(this.D + ab, this.E + eq.af / 5 + aa * n6, ab + aa, (int)aa, false);
            } else if (ac == 0 || eq.I) {
                n5 = -1 + eq.at / 2 % 3;
            }
            n4 = dw2.a;
            if (n4 > b) {
                n4 = this.a;
            }
            n2.a(af[3], 0, n4 * 16, 16, 16, 0, this.D + ab + ab / 2 + aa / 2 + n5, this.E + eq.af / 5 + aa / 2 + aa * n6, 3, false);
            if (dw2.a == 2 && cl.w > 0) {
                dg.O.b(eq.at / 4 % 2, this.D + ab + ab / 2 + aa + n5 - 4, this.E + eq.af / 5 + aa + aa * n6 - 6, 0, 3, n2);
                continue;
            }
            if (dw2.a != 3 || cl.x <= 0) continue;
            dg.O.b(2 + eq.at / 4 % 2, this.D + ab + ab / 2 + aa + n5 - 4, this.E + eq.af / 5 + aa + aa * n6 - 6, 0, 3, n2);
        }
        if (eq.J) {
            dw.a(n2, this.D + aa + ab * 3, this.E + eq.af / 5 + aa, U, V, 2);
        } else {
            for (n6 = 0; n6 <= this.O; ++n6) {
                for (int i2 = 0; i2 <= this.P; ++i2) {
                    if (n6 == this.O) {
                        if (i2 == this.P) {
                            n2.a(af[2], this.D + aa + ab * 3 + U - 32, this.E + eq.af / 5 + aa + V - 32, 0, false);
                            continue;
                        }
                        n2.a(af[2], this.D + aa + ab * 3 + U - 32, this.E + eq.af / 5 + aa + i2 * 32, 0, false);
                        continue;
                    }
                    if (i2 == this.P) {
                        n2.a(af[2], this.D + aa + ab * 3 + n6 * 32, this.E + eq.af / 5 + aa + V - 32, 0, false);
                        continue;
                    }
                    n2.a(af[2], this.D + aa + ab * 3 + n6 * 32, this.E + eq.af / 5 + aa + i2 * 32, 0, false);
                }
            }
        }
        if (al > 0) {
            eq.a(n2);
            n6 = 12;
            if (eq.J) {
                dw.a(n2, am, an, al, this.G, n6);
            } else {
                int n9 = al / 32;
                n5 = this.G / 32;
                for (n4 = 0; n4 <= n9; ++n4) {
                    for (int i3 = 0; i3 <= n5; ++i3) {
                        n6 = 12;
                        if (i3 == 0) {
                            n6 = 12;
                        }
                        if (n4 == n9) {
                            if (i3 == n5) {
                                n2.a(af[n6], am + al - 32, an + this.G - 32, 0, false);
                                continue;
                            }
                            n2.a(af[n6], am + al - 32, an + i3 * 32, 0, false);
                            continue;
                        }
                        if (i3 == n5) {
                            n2.a(af[n6], am + n4 * 32, an + this.G - 32, 0, false);
                            continue;
                        }
                        n2.a(af[n6], am + n4 * 32, an + i3 * 32, 0, false);
                    }
                }
            }
            for (int i4 = am; i4 < am + al; i4 += 6) {
                n2.c(i4, an + aa, 4, 1, false);
            }
        }
    }

    public void a(n n2, boolean bl2) {
        if (al > 0) {
            this.c(n2, bl2);
        } else {
            this.b(n2, bl2);
        }
    }

    public void b(n n2, boolean bl2) {
        int n3;
        int n4;
        int n5;
        int n6 = 4;
        dl.g = 10;
        n2.a(-n2.a(), -n2.b(), eq.ae, eq.af);
        n.a(n2);
        n2.e();
        n2.b(-n2.a(), -n2.b(), eq.ae, eq.af);
        int n7 = 1;
        if (this.aD != null) {
            n7 = this.aD.length;
        }
        if (this.aF != null) {
            n7 += this.aF.length;
        }
        if (this.aO != null && this.aO.a() > 0 && this.aF == null) {
            ++n7;
        }
        if ((n5 = (n7 + 1) * eq.aj + 8) > W) {
            n5 = W;
        }
        if (this.aM + this.aK > eq.ae) {
            this.aM = eq.ae / 2 - this.aK / 2;
        }
        int n8 = this.aN;
        n2.a(ax[10]);
        n2.c(this.aM - 1, n8 - 1, this.aK + 2, n5 + 2, true);
        n2.a(ax[2]);
        n2.c(this.aM, n8, this.aK + 1, n5 + 1, true);
        if (eq.J) {
            dw.a(n2, this.aM, n8, this.aK, n5, 4);
        } else {
            n4 = this.aK / 32;
            int n9 = n5 / 32;
            for (n3 = 0; n3 <= n4; ++n3) {
                for (int i2 = 0; i2 <= n9; ++i2) {
                    if (n3 == n4) {
                        if (i2 == n9) {
                            n2.a(af[12], this.aM + this.aK - 32, n8 + n5 - 32, 0, true);
                            continue;
                        }
                        n2.a(af[12], this.aM + this.aK - 32, n8 + i2 * 32, 0, true);
                        continue;
                    }
                    if (i2 == n9) {
                        n2.a(af[12], this.aM + n3 * 32, n8 + n5 - 32, 0, true);
                        continue;
                    }
                    n2.a(af[12], this.aM + n3 * 32, n8 + i2 * 32, 0, true);
                }
            }
        }
        n2.d();
        n2.a(this.aM + 1, n8 + 1, this.aK - 2, n5 - 2);
        if (!bl2 && this.aJ != null) {
            n4 = n8 + 2;
            if (this.aD == null && s.l) {
                n4 = n8 + 6;
            }
            dw.a(n2, this.aM + this.aK / 2, n4, this.aK, this.aJ, this.aL);
        }
        n2.e();
        n2.b(this.aM + 1, n8 + 1 + 13, this.aK - 2, n5 - 2 - 13);
        if (!bl2 && this.ap != null) {
            n2.a(this.aM, n8 + eq.aj, this.aK, W - eq.aj - 20);
            n2.a(0, -this.ap.i);
        }
        if (this.aF != null) {
            for (n4 = 0; n4 < this.aF.length; ++n4) {
                dw.b(this.aI[n4]).a(n2, this.aF[n4], this.aM + n6, (n8 += eq.aj) + 2, 0, true);
            }
        }
        if (this.aF == null && this.aO.a() > 0) {
            n8 += eq.aj;
        }
        for (n4 = 0; n4 < this.aO.a(); ++n4) {
            ff ff2 = (ff)this.aO.a(n4);
            if (ff2 == null) continue;
            if (this.aF != null) {
                aw.r.a(this.aM + n6 + this.aF[0].length() * 5 + 3 + 15 * n4, n8 - eq.aj / 2 + (this.aF.length == 1 ? eq.aj : 0), 13, 13, n2, 0);
            } else {
                aw.r.a(this.aM + n6 + 16 + 15 * n4, n8 + eq.aj - 8, 13, 13, n2, 0);
            }
            if (ff2.a == -1) continue;
            bg bg2 = aw.c(ff2.a);
            if (bg2 != null) {
                if (this.aF != null && this.aF[0] != null) {
                    bg2.d(n2, this.aM + n6 + this.aF[0].length() * 5 + 3 + 15 * n4 + 1, n8 - eq.aj / 2 + 1 + (this.aF.length == 1 ? eq.aj : 0), 21, 1, 0);
                    continue;
                }
                bg2.d(n2, this.aM + n6 + 16 + 15 * n4, n8 + eq.aj + 1 - 8, 21, 1, 0);
                continue;
            }
            aw.d(ff2.a);
        }
        if (this.aD != null) {
            for (n4 = 0; n4 < this.aD.length; ++n4) {
                if (this.aD[n4] == null) continue;
                m m2 = null;
                m2 = this.aG != null ? dw.b(this.aG[n4]) : m.x;
                m2.a(n2, this.aD[n4], this.aM + n6, n8 + 2 + (n4 + 1) * eq.aj, 0, true);
                if (this.aE == null) continue;
                n3 = m2.a(this.aD[n4]) + 5;
                m2 = dw.b(this.aH[n4]);
                m2.a(n2, this.aE[n4], this.aM + n3 + n6, n8 + 2 + (n4 + 1) * eq.aj, 0, true);
            }
        } else if (!bl2) {
            if (this.aJ != null) {
                n4 = n8 + 2;
                if (this.aD == null && s.l) {
                    n4 = n8 + 6;
                }
                dw.a(n2, this.aM + this.aK / 2, n4, this.aK, this.aJ, this.aL);
            }
        } else if (this.aJ != null) {
            dw.a(n2, this.aM + this.aK / 2, n8 + eq.aj / 4, this.aK, this.aJ, this.aL);
        }
        if (this.au != null) {
            this.au.a(n2, this.aM + this.aK - en.w / 2, n8 + n5 - en.x);
            if (this.ay == 0 || this.az == 0) {
                this.ay = this.aM + this.aK - en.w / 2;
                this.az = n8 + n5 - en.x;
            }
        }
        n.a(n2);
        n2.d();
        n2.c();
        eq.a(n2);
    }

    public void f() {
        if (this.au != null) {
            if (this.ay != 0 && this.az != 0) {
                this.au.a(this.ay, this.az, dg.L, this.au.a);
            }
            if (eq.I) {
                this.au.c();
            } else if (eq.av[5]) {
                eq.av[5] = false;
                this.au.a();
            }
        }
    }

    public void h() {
        this.f();
    }

    public void c(n n2, boolean bl2) {
        Object object;
        int n3;
        int n4;
        int n5 = 4;
        dl.g = 10;
        eq.a(n2);
        int n6 = am;
        int n7 = n4 = an;
        int n8 = n6 + 1;
        int n9 = n7 + 1;
        int n10 = al - 2;
        int n11 = this.G - 2;
        boolean bl3 = false;
        if (!bl2) {
            dw.a(n2, n6 + al / 2, n7 + aa / 2 - 5, al, this.aJ, this.aL);
            if (this.ap != null) {
                n2.a(n6, n7 + aa + 2, al, W - aa - 2);
                n8 = n6;
                n9 = n7 + aa + 2;
                n10 = al;
                n11 = W - aa - 2;
                bl3 = true;
            }
            n7 += aa - eq.aj + eq.aj / 4;
        }
        n2.a(n8, n9, n10, n11);
        n2.e();
        n2.b(n8, n9, n10, n11);
        if (bl3) {
            n2.a(0, -this.ap.i);
        }
        if (this.aF != null) {
            for (n3 = 0; n3 < this.aF.length; ++n3) {
                dw.b(this.aI[n3]).a(n2, this.aF[n3], n6 + n5, (n7 += eq.aj) + 2, 0, true);
            }
        }
        if (this.aF == null && this.aO.a() > 0) {
            n7 += eq.aj;
        }
        for (n3 = 0; n3 < this.aO.a(); ++n3) {
            ff ff2 = (ff)this.aO.a(n3);
            if (ff2 == null) continue;
            if (this.aI != null) {
                aw.r.a(n6 + n5 + this.aF[0].length() * 5 + 3 + 15 * n3, n7 - eq.aj / 2 + (this.aF.length == 1 ? eq.aj : 0), 13, 13, n2, 0);
            } else {
                aw.r.a(n6 + n5 + 16 + 15 * n3, n7 - eq.aj / 2 + eq.aj, 13, 13, n2, 0);
            }
            if (ff2.a == -1) continue;
            object = aw.c(ff2.a);
            if (object != null) {
                if (this.aF != null && this.aF[0] != null) {
                    ((bg)object).d(n2, n6 + n5 + this.aF[0].length() * 5 + 3 + 15 * n3 + 1, n7 - eq.aj / 2 + 1 + (this.aF.length == 1 ? eq.aj : 0), 21, 1, 0);
                    continue;
                }
                ((bg)object).d(n2, n6 + n5 + 16 + 15 * n3, n7 - eq.aj / 2 + eq.aj + 1, 21, 1, 0);
                continue;
            }
            aw.d(ff2.a);
        }
        if (this.aD != null) {
            ci ci2 = dy.aL;
            if (this.T && ci2 != null) {
                int n12;
                m.x.a(n2, fq.ai + ci2.ac + " + " + ci2.aE / 10 + "," + ci2.aE % 10 + "%", n6 + n5, (n7 += eq.aj) + 2, 0, true);
                n7 += eq.aj;
                int n13 = ci2.aF / 24;
                int n14 = ci2.aF % 24;
                int n15 = (int)((long)ci2.H - ci2.c() / 60000L);
                if (n15 > 0) {
                    m.A.a(n2, fq.gz + " " + dg.a(n15), n6 + n5, n7 + 2, 0, true);
                    n7 += eq.aj;
                }
                m.x.a(n2, fq.gI + n13 + "d " + n14 + "h", n6 + n5, n7 + 2, 0, true);
                n7 += eq.aj;
                if (ci2.aO != null) {
                    dw.b(aw.e[ci2.aO.a]).a(n2, aw.d[ci2.aO.a] + ": " + ci2.aO.b + "-" + ci2.aO.c, n6 + n5, n7 + 2, 0, true);
                }
                m.x.a(n2, fq.gK + ": " + ci2.aH + "/" + ci2.aI, n6 + n5, (n7 += eq.aj) + 2, 0, true);
                n7 += eq.aj;
                for (n12 = 0; n12 < fq.hG.length; ++n12) {
                    m.x.a(n2, fq.hG[n12] + ": " + ci2.aP[n12] + "/" + ci2.aN, n6 + n5, n7 + 2, 0, true);
                    n7 += eq.aj;
                }
                for (n12 = 0; n12 < ci2.j.length; ++n12) {
                    if (ci2.j[n12].a <= 6) continue;
                    String string = aw.d[ci2.j[n12].a] + ": " + aw.a((int)aw.f[ci2.j[n12].a], ci2.j[n12].b);
                    dw.b(aw.e[ci2.j[n12].a]).a(n2, string, n6 + n5, n7 + 2, 0, true);
                    n7 += eq.aj;
                }
            } else {
                for (int i2 = 0; i2 < this.aD.length; ++i2) {
                    if (this.aD[i2] == null) continue;
                    object = null;
                    object = this.aG != null ? dw.b(this.aG[i2]) : m.x;
                    ((m)object).a(n2, this.aD[i2], n6 + n5, n7 + 2 + (i2 + 1) * eq.aj, 0, true);
                    if (this.aE == null) continue;
                    int n16 = ((m)object).a(this.aD[i2]) + 5;
                    object = dw.b(this.aH[i2]);
                    ((m)object).a(n2, this.aE[i2], n6 + n16 + n5, n7 + 2 + (i2 + 1) * eq.aj, 0, true);
                }
            }
        } else if (bl2) {
            m.s.a(n2, this.aJ, n6 + al / 2, n7 + aa / 2 - 5, 2, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
        eq.a(n2);
    }

    public static void a(n n2, int n3, int n4, int n5, String string, int n6) {
        if (m.p.a(string) <= n5) {
            m m2 = dw.c(n6);
            m2.a(n2, string, n3, n4, 2, true);
        } else {
            if (aA.compareTo(string.trim()) != 0) {
                dw.b(string);
            }
            m m3 = dw.b(n6);
            m3.a(n2, aB[0], n3, n4 - 6, 2, true);
            m3.a(n2, aB[1], n3, n4 + 6, 2, true);
        }
    }

    public static void b(String string) {
        aA = string.trim();
        aB = new String[2];
        for (int i2 = 0; i2 < aB.length; ++i2) {
            dw.aB[i2] = "";
        }
        String[] stringArray = m.a(aA, " ");
        for (int i3 = 0; i3 < stringArray.length; ++i3) {
            if (i3 <= stringArray.length / 2) {
                aB[0] = aB[0] + stringArray[i3];
                if (i3 >= stringArray.length / 2) continue;
                aB[0] = aB[0] + " ";
                continue;
            }
            aB[1] = aB[1] + stringArray[i3];
            if (i3 >= stringArray.length - 1) continue;
            aB[1] = aB[1] + " ";
        }
    }

    public static m b(int n2) {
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
                return m.x;
            }
            case 1: {
                return m.B;
            }
            case 2: {
                return m.y;
            }
            case 3: {
                return m.D;
            }
            case 4: {
                return m.z;
            }
            case 5: {
                return m.C;
            }
            case 6: {
                return m.A;
            }
            case 7: {
                return m.w;
            }
            case 8: {
                return m.K;
            }
        }
        return m.x;
    }

    public static m c(int n2) {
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
                return m.s;
            }
            case 1: {
                return m.o;
            }
            case 2: {
                return m.q;
            }
            case 3: {
                return m.r;
            }
            case 4: {
                return m.n;
            }
            case 5: {
                return m.t;
            }
            case 7: {
                return m.p;
            }
            case 8: {
                return m.K;
            }
        }
        return m.s;
    }

    public void g() {
    }

    public void a(bg bg2) {
    }

    public void d(int n2, int n3) {
        ff ff2 = new ff(n2, n3);
        this.aO.a(ff2);
    }

    public void a(t t2) {
        if (t2 == null) {
            return;
        }
        int n2 = t2.a();
        if (n2 == 0) {
            return;
        }
        int n3 = an + this.G;
        int n4 = am;
        if (n2 == 1) {
            en en2 = (en)t2.a(0);
            if (aq) {
                en2.a(n4 + al / 2, n3 - 10, dg.P, en2.a);
            } else {
                en2.a(n4 + al / 2, n3 - 15, null, en2.a);
            }
        } else if (n2 == 2) {
            en en3 = (en)t2.a(0);
            if (aq) {
                en3.a(n4 + al / 4, n3 - 10, dg.P, en3.a);
            } else {
                en3.a(n4 + al / 4, n3 - 15, null, en3.a);
            }
            en en4 = (en)t2.a(1);
            if (aq) {
                en4.a(n4 + al / 4 * 3 + 2, n3 - 10, dg.P, en4.a);
            } else {
                en4.a(n4 + al / 4 * 3 + 2, n3 - 15, null, en4.a);
            }
        } else {
            for (int i2 = 0; i2 < n2; ++i2) {
                en en5 = (en)t2.a(i2);
                if (i2 == n2 - 1 && n2 % 2 == 1) {
                    if (aq) {
                        en5.a(n4 + al / 2, n3 - 10, dg.P, en5.a);
                        continue;
                    }
                    en5.a(n4 + al / 2, n3 - 15 - (n2 - 1) / 2 * 30 + i2 / 2 * 30, null, en5.a);
                    continue;
                }
                if (aq) {
                    en5.a(n4 + al / 4 + i2 % 2 * (al / 2 + 2), n3 - 10 - (n2 - 1) / 2 * 22 + i2 / 2 * 22, dg.P, en5.a);
                    continue;
                }
                en5.a(n4 + al / 4 + i2 % 2 * (al / 2 + 2), n3 - 15 - (n2 - 1) / 2 * 30 + i2 / 2 * 30, null, en5.a);
            }
        }
    }

    public static void a(n n2, int n3, int n4, int n5, int n6, int n7) {
        n2.a(aP[n7]);
        n2.c(n3, n4, n5, n6, false);
    }

    static {
        aa = (byte)20;
        ac = 0;
        af = new p[15];
        al = 0;
        ao = 15;
        aq = false;
        ax = new int[]{-5727870, -4543854, -477112, -1315861, -5859456, -3689060, -4807282, -9411756, -1845826, -5267575, -460632};
        aA = "";
        aB = new String[2];
        aP = new int[]{-2701394, -6517641, -9411756, -7832985, -11844807};
    }
}

