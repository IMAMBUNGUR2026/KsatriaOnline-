/*
 * Decompiled with CFR 0.152.
 */
public class ey {
    public en gS;
    public en gT;
    public en gU;
    public static p[] gV = new p[4];
    public static int gW;
    public static p[] gX;
    public static p gY;
    public static p gZ;
    public static p ha;
    public static p hb;
    public static p hc;
    public static p hd;
    public static p he;
    public static p hf;
    public static p hg;
    public static p hh;
    public static p hi;
    public static p hj;
    public static p hk;
    public static p hl;
    public static p hm;
    public static p hn;
    public static p ho;
    public static p hp;
    public static p hq;
    public static p hr;
    public static p hs;
    public static p ht;
    public static p hu;
    public static p hv;
    public static p hw;
    public static fd hx;
    public static fd hy;
    public static fd hz;
    public static fd hA;
    public static fd hB;
    public static fd hC;
    public static fd hD;
    public static fd hE;
    public static fd hF;
    public static fd hG;
    public static fd hH;
    public static p[] hI;
    public static final int hJ = -6517641;
    public static int[] hK;
    static int[] hL;

    public void b(n n2) {
        eq.a(n2);
        if (eq.x == null && !eq.t.a) {
            this.k(n2);
        }
    }

    public void h() {
    }

    public void b_(int n2) {
    }

    public void k(n n2) {
        if (eq.K) {
            this.m(n2);
        } else {
            if (this.gS != null) {
                this.gS.a(n2, eq.an, eq.af - en.x / 2 - 1);
            }
            if (this.gT != null) {
                this.gT.a(n2, eq.ae - eq.an, eq.af - en.x / 2 - 1);
            }
            if (this.gU != null) {
                this.gU.a(n2, eq.ag, eq.af - en.x / 2 - 1);
            }
        }
    }

    public void l(n n2) {
        if (eq.t.a || eq.x != null) {
            return;
        }
        eq.a(n2);
        if (eq.K) {
            this.n(n2);
        } else {
            if (this.gS != null) {
                ey.a(n2, this.gS.a, 30, eq.af - eq.ai / 2 - 4, 2);
            }
            if (this.gT != null) {
                ey.a(n2, this.gT.a, eq.ae - 30, eq.af - eq.ai / 2 - 4, 2);
            }
            if (this.gU != null) {
                ey.a(n2, this.gU.a, eq.ag, eq.af - eq.ai / 2 - 4, 2);
            }
        }
    }

    public void m(n n2) {
        eq.a(n2);
        if (this.gS != null) {
            this.gS.a(n2, eq.an, eq.af - en.x / 2 - 1);
        }
        if (this.gT != null) {
            this.gT.a(n2, eq.ae - eq.an, eq.af - en.x / 2 - 1);
        }
        if (this.gU != null) {
            this.gU.a(n2, eq.ag, eq.af - en.x / 2 - 1);
        }
    }

    public void n(n n2) {
        if (this.gS != null) {
            m.s.a(n2, this.gS.a, 27, eq.af - eq.ai / 2 + 1, 2, false);
        }
        if (this.gT != null) {
            m.s.a(n2, this.gT.a, eq.ae - 27, eq.af - eq.ai / 2 + 1, 2, false);
        }
        if (this.gU != null) {
            m.s.a(n2, this.gU.a, eq.ag, eq.af - eq.ai / 2 + 1, 2, false);
        }
    }

    public void b(int n2, int n3) {
    }

    public void c(int n2, int n3) {
    }

    public void a(int n2, int n3) {
    }

    public void a(int n2, Object object) {
    }

    public void a(n n2, int n3, int n4, int n5, int n6, boolean bl2) {
        n2.a(0);
        n2.c(n3, n4, n5, n6, false);
        n2.a(-15703219);
        if (bl2) {
            n2.a(-1);
        }
        n2.c(n3 + 2, n4 + 2, n5 - 4, n6 - 4, false);
    }

    public void b(n n2, int n3, int n4, int n5, int n6) {
        n2.a(0);
        n2.c(n3, n4, n5, n6, false);
        n2.a(-15703219);
        n2.c(n3 + 2, n4 + 2, n5 - 4, n6 - 4, false);
    }

    public void a(n n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        n2.a(n7);
        n2.c(n3, n4, n5, n6, false);
        n2.a(n8);
        n2.c(n3 + 2, n4 + 2, n5 - 4, n6 - 4, false);
    }

    public static void b(n n2, int n3, int n4, int n5, int n6, int n7) {
        if (n5 < 35) {
            n5 = 35;
        }
        int n8 = (n5 - 6) / 32;
        int n9 = (n6 - 6) / 32;
        if (n6 % 2 != 0) {
            ++n6;
        }
        if (eq.J) {
            if (n7 > 2) {
                n7 = n7 == 8 || n7 == 12 ? 4 : 3;
            }
            n2.a(hL[0]);
            n2.c(n3, n4, n5, n6, false);
            n2.a(hL[4]);
            n2.b(n3 + 1, n4 + 1, n5 - 3, n6 - 3, false);
            dw.a(n2, n3 + 3, n4 + 3, n5 - 6, n6 - 6, n7);
        } else {
            if (n6 < 32) {
                for (int i2 = 0; i2 <= n8; ++i2) {
                    for (int i3 = 0; i3 <= n9; ++i3) {
                        if (i2 == n8) {
                            if (i3 == n9) {
                                n2.a(dw.af[n7], 0, 0, 32, n6, 0, n3 - 3 + n5 - 32, n4, 0, false);
                                continue;
                            }
                            n2.a(dw.af[n7], 0, 0, 32, n6, 0, n3 - 3 + n5 - 32, n4 + 3 + 32 * i3, 0, false);
                            continue;
                        }
                        if (i3 == n9) {
                            n2.a(dw.af[n7], 0, 0, 32, n6, 0, n3 + 3 + i2 * 32, n4, 0, false);
                            continue;
                        }
                        n2.a(dw.af[n7], 0, 0, 32, n6, 0, n3 + 3 + i2 * 32, n4 + 3 + 32 * i3, 0, false);
                    }
                }
            } else {
                for (int i4 = 0; i4 <= n8; ++i4) {
                    for (int i5 = 0; i5 <= n9; ++i5) {
                        if (i4 == n8) {
                            if (i5 == n9) {
                                n2.a(dw.af[n7], n3 - 3 + n5 - 32, n4 - 3 + n6 - 32, 0, false);
                                continue;
                            }
                            n2.a(dw.af[n7], n3 - 3 + n5 - 32, n4 + 3 + 32 * i5, 0, false);
                            continue;
                        }
                        if (i5 == n9) {
                            n2.a(dw.af[n7], n3 + 3 + i4 * 32, n4 - 3 + n6 - 32, 0, false);
                            continue;
                        }
                        n2.a(dw.af[n7], n3 + 3 + i4 * 32, n4 + 3 + 32 * i5, 0, false);
                    }
                }
            }
            n2.a(hc, 0, 0, 5, 5, 0, n3, n4, 0, false);
            n2.a(hc, 0, 5, 5, 5, 0, n3 + n5 - 5, n4, 0, false);
            n2.a(hc, 0, 15, 5, 5, 0, n3, n4 + n6 - 5, 0, false);
            n2.a(hc, 0, 10, 5, 5, 0, n3 + n5 - 5, n4 + n6 - 5, 0, false);
            n2.a(hL[0]);
            n2.c(n3 + 3, n4, n5 - 6, 1, false);
            n2.c(n3, n4 + 3, 1, n6 - 6, false);
            n2.a(hL[1]);
            n2.c(n3 + 3, n4 + 1, n5 - 6, 1, false);
            n2.c(n3 + 1, n4 + 3, 1, n6 - 6, false);
            n2.a(hL[2]);
            n2.c(n3 + 3, n4 + 2, n5 - 6, 1, false);
            n2.c(n3 + 2, n4 + 3, 1, n6 - 6, false);
            n2.a(hL[2]);
            n2.c(n3 + 3, n4 + n6 - 1, n5 - 6, 1, false);
            n2.c(n3 + n5 - 1, n4 + 3, 1, n6 - 6, false);
            n2.a(hL[4]);
            n2.c(n3 + 3, n4 + n6 - 2, n5 - 6, 1, false);
            n2.c(n3 + n5 - 2, n4 + 3, 1, n6 - 6, false);
            n2.a(hL[0]);
            n2.c(n3 + 3, n4 + n6 - 3, n5 - 6, 1, false);
            n2.c(n3 + n5 - 3, n4 + 3, 1, n6 - 6, false);
        }
    }

    public static void c(n n2, int n3, int n4, int n5, int n6, int n7) {
        if (eq.J) {
            ey.b(n2, n3, n4, n5, n6, n7);
        } else {
            int n8 = (n5 - 6) / 32;
            int n9 = (n6 - 6) / 32;
            if (n6 % 2 != 0) {
                ++n6;
            }
            for (int i2 = 0; i2 <= n8; ++i2) {
                for (int i3 = 0; i3 <= n9; ++i3) {
                    if (i3 > 1 && i3 < n9 - 1 && i2 != 0 && i2 != n8) continue;
                    if (i2 == n8) {
                        if (i3 == n9) {
                            n2.a(dw.af[n7], n3 - 3 + n5 - 32, n4 - 3 + n6 - 32, 0, false);
                            continue;
                        }
                        n2.a(dw.af[n7], n3 - 3 + n5 - 32, n4 + 3 + 32 * i3, 0, false);
                        continue;
                    }
                    if (i3 == n9) {
                        n2.a(dw.af[n7], n3 + 3 + i2 * 32, n4 - 3 + n6 - 32, 0, false);
                        continue;
                    }
                    n2.a(dw.af[n7], n3 + 3 + i2 * 32, n4 + 3 + 32 * i3, 0, false);
                }
            }
            n2.a(hc, 0, 0, 5, 5, 0, n3, n4, 0, false);
            n2.a(hc, 0, 5, 5, 5, 0, n3 + n5 - 5, n4, 0, false);
            n2.a(hc, 0, 15, 5, 5, 0, n3, n4 + n6 - 5, 0, false);
            n2.a(hc, 0, 10, 5, 5, 0, n3 + n5 - 5, n4 + n6 - 5, 0, false);
            n2.a(hL[0]);
            n2.c(n3 + 3, n4, n5 - 6, 1, false);
            n2.c(n3, n4 + 3, 1, n6 - 6, false);
            n2.a(hL[1]);
            n2.c(n3 + 3, n4 + 1, n5 - 6, 1, false);
            n2.c(n3 + 1, n4 + 3, 1, n6 - 6, false);
            n2.a(hL[2]);
            n2.c(n3 + 3, n4 + 2, n5 - 6, 1, false);
            n2.c(n3 + 2, n4 + 3, 1, n6 - 6, false);
            n2.a(hL[2]);
            n2.c(n3 + 3, n4 + n6 - 1, n5 - 6, 1, false);
            n2.c(n3 + n5 - 1, n4 + 3, 1, n6 - 6, false);
            n2.a(hL[4]);
            n2.c(n3 + 3, n4 + n6 - 2, n5 - 6, 1, false);
            n2.c(n3 + n5 - 2, n4 + 3, 1, n6 - 6, false);
            n2.a(hL[0]);
            n2.c(n3 + 3, n4 + n6 - 3, n5 - 6, 1, false);
            n2.c(n3 + n5 - 3, n4 + 3, 1, n6 - 6, false);
        }
    }

    public static void a(n n2, int n3, int n4, int n5, int n6, boolean bl2, byte by2) {
        if (eq.J) {
            ey.b(n2, n3, n4, n5, n6, by2);
        } else {
            if (n6 < 32) {
                n6 = 32;
            }
            n2.a(hK[0]);
            n2.c(n3 + gW - 2, n4 + 3, n5 - 2 * gW + 4, n6 - 5, false);
            n2.c(n3 + 4, n4 + gW - 2, n5 - 8, n6 - 2 * gW + 4, false);
            n2.a(hK[1]);
            n2.c(n3 + gW - 2, n4 + 4, n5 - 2 * gW + 4, n6 - 7, false);
            n2.c(n3 + 5, n4 + gW - 2, n5 - 10, n6 - 2 * gW + 4, false);
            n2.a(hK[0]);
            n2.c(n3 + gW - 2, n4 + 5, n5 - 2 * gW + 4, n6 - 9, false);
            n2.c(n3 + 6, n4 + gW - 2, n5 - 12, n6 - 2 * gW + 4, false);
            n2.a(hK[2]);
            n2.c(n3 + 7, n4 + 6, n5 - 14, n6 - 12, false);
            for (int i2 = 0; i2 <= (n5 - 15) / 32; ++i2) {
                for (int i3 = 0; i3 <= (n6 - 11) / 32; ++i3) {
                    if (i2 == (n5 - 15) / 32) {
                        if (i3 == (n6 - 11) / 32) {
                            n2.a(dw.af[by2], n3 + n5 - 39, n4 + n6 - 37, 0, false);
                            continue;
                        }
                        n2.a(dw.af[by2], n3 + n5 - 39, n4 + 7 + i3 * 32, 0, false);
                        continue;
                    }
                    if (i3 == (n6 - 11) / 32) {
                        n2.a(dw.af[by2], n3 + 8 + i2 * 32, n4 + n6 - 37, 0, false);
                        continue;
                    }
                    n2.a(dw.af[by2], n3 + 8 + i2 * 32, n4 + 7 + i3 * 32, 0, false);
                }
            }
            n2.a(gV[0], n3, n4, 0, false);
            n2.a(gV[0], 0, 0, gW, gW, 2, n3 + n5 - gW, n4, 0, false);
            n2.a(gV[1], n3 + 2, n4 + n6 - gW, 0, false);
            n2.a(gV[1], 0, 0, 30, 30, 2, n3 + n5 - 32, n4 + n6 - gW, 0, false);
            if (bl2) {
                n2.a(gV[2], n3 + n5 / 2, n4 + 2, 3, false);
            }
        }
    }

    public static void a(n n2, int n3, int n4, int n5, int n6, byte by2) {
        if (n6 % 2 == 1) {
            ++n6;
        }
        if (eq.J) {
            if (by2 > 2) {
                by2 = by2 == 8 || by2 == 12 ? (byte)4 : (byte)3;
            }
            dw.a(n2, n3, n4, n5, n6, (int)by2);
        } else {
            for (int i2 = 0; i2 <= n5 / 32; ++i2) {
                for (int i3 = 0; i3 <= n6 / 32; ++i3) {
                    if (i2 == n5 / 32) {
                        if (i3 == n6 / 32) {
                            n2.a(dw.af[by2], n3 + n5 - 32, n4 + n6 - 32, 0, false);
                            continue;
                        }
                        n2.a(dw.af[by2], n3 + n5 - 32, n4 + i3 * 32, 0, false);
                        continue;
                    }
                    if (i3 == n6 / 32) {
                        n2.a(dw.af[by2], n3 + i2 * 32, n4 + n6 - 32, 0, false);
                        continue;
                    }
                    n2.a(dw.af[by2], n3 + i2 * 32, n4 + i3 * 32, 0, false);
                }
            }
        }
    }

    public static void a(int n2, int n3, int n4, int n5, int n6, n n7) {
        n7.a(n6);
        n7.c(n2, n3, n4, n5, false);
    }

    public static void b(n n2, int n3, int n4, int n5, int n6, boolean bl2) {
        n2.a(-4155296);
        if (bl2) {
            n2.a(-132648);
        }
        n2.a(gY, 0, bl2 ? 30 : 0, 4, 15, 0, n3, n4, 0, true);
        n2.a(gY, 0, (bl2 ? 30 : 0) + 15, 4, 15, 0, n3 + n5 - 4, n4 + n6 - 15, 0, true);
        n2.a(gY, 0, (bl2 ? 30 : 0) + 11, 4, 4, 0, n3, n4 + n6 - 4, 0, true);
        n2.a(gY, 0, (bl2 ? 30 : 0) + 15, 4, 4, 0, n3 + n5 - 4, n4, 0, true);
        n2.c(n3 + 4, n4, n5 - 8, n6, true);
        n2.c(n3, n4 + 4, n5, n6 - 8, true);
    }

    public void c(n n2, int n3, int n4, int n5, int n6) {
        n2.a(-6517641);
        n2.c(n3, n4, n5, n6, false);
    }

    public void a(n n2, int n3, int n4, int n5, int n6, String string) {
        ey.c(n2, n3 - 6, n4 - 6, n5 + 12, n6 + 12, 0);
        ey.a(n2, n3, n4 + eq.ai, n5, n6 - eq.ai, (byte)2);
        dw.a(n2, n3 + n5 / 2, n4 + eq.ai / 4, n5, string, 7);
    }

    public int a(int n2, int n3, boolean bl2) {
        if (n2 < 0) {
            n2 = bl2 ? n3 : 0;
        } else if (n2 > n3) {
            n2 = bl2 ? 0 : n3;
        }
        return n2;
    }

    public void a_() {
        if (eq.ax[5]) {
            if (this.gU != null) {
                eq.f(5);
                eq.g(5);
                this.gU.a();
            }
        } else if (eq.ax[12]) {
            if (this.gS != null) {
                eq.f(12);
                eq.g(12);
                this.gS.a();
            }
        } else if (eq.ax[13] && this.gT != null) {
            eq.f(13);
            eq.g(13);
            this.gT.a();
        }
    }

    public void b_() {
        if (eq.I) {
            if (this.gS != null) {
                if (this.gS.d()) {
                    this.gS.c();
                } else if (eq.b(0, eq.af - eq.ai - 5, eq.an * 2, eq.ai + 10)) {
                    this.gS.a();
                }
            }
            if (this.gT != null) {
                if (this.gT.d()) {
                    this.gT.c();
                } else if (eq.b(eq.ae - eq.an * 2, eq.af - eq.ai - 5, eq.an * 2, eq.ai + 10)) {
                    this.gT.a();
                }
            }
            if (this.gU != null) {
                if (this.gU.d()) {
                    this.gU.c();
                } else if (eq.b(eq.ag - eq.an, eq.af - eq.ai - 5, eq.an * 2, eq.ai + 10)) {
                    this.gU.a();
                }
            }
        }
    }

    public static void a(n n2, String string, int n3, int n4, int n5) {
        m.p.a(n2, string, n3 + 1, n4 + 1, n5, true);
        m.s.a(n2, string, n3, n4, n5, true);
    }

    public static void a(n n2, String string, int n3, int n4, int n5, byte by2) {
        m.p.a(n2, string, n3 + 1, n4 + 1, n5, true);
        dw.c(by2).a(n2, string, n3, n4, n5, true);
    }

    public static void a(n n2, String string, int n3, int n4, int n5, byte by2, byte by3) {
        dw.c(by2).a(n2, string, n3 + 1, n4 + 1, n5, true);
        dw.c(by3).a(n2, string, n3, n4, n5, true);
    }

    public static void a(n n2, String string, int n3, int n4, int n5, int n6) {
        if (n6 == 2) {
            m.p.a(n2, string, n3 + 1, n4 + 1, n5, true);
        } else {
            m.p.a(n2, string, n3 - 1, n4 - 1, n5, true);
            m.p.a(n2, string, n3 - 1, n4 + 1, n5, true);
            m.p.a(n2, string, n3 + 1, n4 - 1, n5, true);
            m.p.a(n2, string, n3 + 1, n4 + 1, n5, true);
            m.p.a(n2, string, n3 - 1, n4, n5, true);
            m.p.a(n2, string, n3 + 1, n4, n5, true);
            m.p.a(n2, string, n3, n4 - 1, n5, true);
            m.p.a(n2, string, n3, n4 + 1, n5, true);
        }
        dw.c(n6).a(n2, string, n3, n4, n5, false);
    }

    static {
        gX = new p[3];
        hI = new p[2];
        hK = new int[]{-12052464, -477112, -6778760, -2043720, -6649744};
        hL = new int[]{-8902126, -460632, -11467264, -477112, -477112};
    }
}

