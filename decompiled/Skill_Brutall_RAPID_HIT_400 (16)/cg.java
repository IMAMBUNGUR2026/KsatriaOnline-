/*
 * Decompiled with CFR 0.152.
 */
public class cg {
    public bt Y;
    public bt Z;
    public bt aa;
    public static aq[] ab = new aq[4];
    public static int ac;
    public static aq[] ad;
    public static aq ae;
    public static aq af;
    public static aq ag;
    public static aq ah;
    public static aq ai;
    public static aq aj;
    public static aq ak;
    public static aq al;
    public static aq am;
    public static aq an;
    public static aq ao;
    public static aq ap;
    public static aq aq;
    public static aq ar;
    public static aq as;
    public static aq at;
    public static aq au;
    public static aq av;
    public static aq aw;
    public static aq ax;
    public static aq ay;
    public static aq az;
    public static aq aA;
    public static aq aB;
    public static ce aC;
    public static ce aD;
    public static ce aE;
    public static ce aF;
    public static ce aG;
    public static ce aH;
    public static ce aI;
    public static ce aJ;
    public static ce aK;
    public static int[] aL;
    private static int[] a;

    static {
        ad = new aq[3];
        aL = new int[]{-12052464, -477112, -6778760, -2043720, -6649744};
        a = new int[]{-8902126, -460632, -11467264, -477112, -477112};
    }

    public void a(bx bx2) {
        fu.a(bx2);
        if (fu.s == null && !fu.p.a) {
            this.c(bx2);
        }
    }

    public void a() {
    }

    public void e(int n2) {
    }

    public final void c(bx bx2) {
        if (fu.D) {
            fu.a(bx2);
            if (this.Y != null) {
                this.Y.a(bx2, fu.ad, fu.Y - bt.k / 2 - 1);
            }
            if (this.Z != null) {
                this.Z.a(bx2, fu.X - fu.ad, fu.Y - bt.k / 2 - 1);
            }
            if (this.aa != null) {
                this.aa.a(bx2, fu.Z, fu.Y - bt.k / 2 - 1);
            }
            return;
        }
        if (this.Y != null) {
            this.Y.a(bx2, fu.ad, fu.Y - bt.k / 2 - 1);
        }
        if (this.Z != null) {
            this.Z.a(bx2, fu.X - fu.ad, fu.Y - bt.k / 2 - 1);
        }
        if (this.aa != null) {
            this.aa.a(bx2, fu.Z, fu.Y - bt.k / 2 - 1);
        }
    }

    public final void d(bx bx2) {
        if (fu.p.a || fu.s != null) {
            return;
        }
        fu.a(bx2);
        if (fu.D) {
            if (this.Y != null) {
                o.f.a(bx2, this.Y.a, 27, fu.Y - fu.ab / 2 + 1, 2, false);
            }
            if (this.Z != null) {
                o.f.a(bx2, this.Z.a, fu.X - 27, fu.Y - fu.ab / 2 + 1, 2, false);
            }
            if (this.aa != null) {
                o.f.a(bx2, this.aa.a, fu.Z, fu.Y - fu.ab / 2 + 1, 2, false);
            }
            return;
        }
        if (this.Y != null) {
            cg.a(bx2, this.Y.a, 30, fu.Y - fu.ab / 2 - 4, 2);
        }
        if (this.Z != null) {
            cg.a(bx2, this.Z.a, fu.X - 30, fu.Y - fu.ab / 2 - 4, 2);
        }
        if (this.aa != null) {
            cg.a(bx2, this.aa.a, fu.Z, fu.Y - fu.ab / 2 - 4, 2);
        }
    }

    public void b(int n2, int n3) {
    }

    public void a_(int n2, int n3) {
    }

    public void a(int n2, int n3) {
    }

    public void a(int n2, Object object) {
    }

    public static void a(bx bx2, int n2, int n3, int n4, int n5, int n6) {
        if (n4 < 35) {
            n4 = 35;
        }
        int n7 = (n4 - 6) / 32;
        int n8 = (n5 - 6) / 32;
        if (n5 % 2 != 0) {
            ++n5;
        }
        if (fu.C) {
            if (n6 > 2) {
                n6 = n6 == 8 || n6 == 12 ? 4 : 3;
            }
            bx2.a(a[0]);
            bx2.c(n2, n3, n4, n5);
            bx2.a(a[4]);
            bx2.b(n2 + 1, n3 + 1, n4 - 3, n5 - 3);
            fm.c(bx2, n2 + 3, n3 + 3, n4 - 6, n5 - 6, n6);
            return;
        }
        if (n5 < 32) {
            int n9 = 0;
            while (n9 <= n7) {
                int n10 = 0;
                while (n10 <= n8) {
                    if (n9 == n7) {
                        if (n10 == n8) {
                            bx2.a(fm.aP[n6], 0, 0, 32, n5, 0, n2 - 3 + n4 - 32, n3, 0);
                        } else {
                            bx2.a(fm.aP[n6], 0, 0, 32, n5, 0, n2 - 3 + n4 - 32, n3 + 3 + n10 * 32, 0);
                        }
                    } else if (n10 == n8) {
                        bx2.a(fm.aP[n6], 0, 0, 32, n5, 0, n2 + 3 + (n9 << 5), n3, 0);
                    } else {
                        bx2.a(fm.aP[n6], 0, 0, 32, n5, 0, n2 + 3 + (n9 << 5), n3 + 3 + n10 * 32, 0);
                    }
                    ++n10;
                }
                ++n9;
            }
        } else {
            int n11 = 0;
            while (n11 <= n7) {
                int n12 = 0;
                while (n12 <= n8) {
                    if (n11 == n7) {
                        if (n12 == n8) {
                            bx2.a(fm.aP[n6], n2 - 3 + n4 - 32, n3 - 3 + n5 - 32, 0);
                        } else {
                            bx2.a(fm.aP[n6], n2 - 3 + n4 - 32, n3 + 3 + n12 * 32, 0);
                        }
                    } else if (n12 == n8) {
                        bx2.a(fm.aP[n6], n2 + 3 + (n11 << 5), n3 - 3 + n5 - 32, 0);
                    } else {
                        bx2.a(fm.aP[n6], n2 + 3 + (n11 << 5), n3 + 3 + n12 * 32, 0);
                    }
                    ++n12;
                }
                ++n11;
            }
        }
        bx2.a(ai, 0, 0, 5, 5, 0, n2, n3, 0);
        bx2.a(ai, 0, 5, 5, 5, 0, n2 + n4 - 5, n3, 0);
        bx2.a(ai, 0, 15, 5, 5, 0, n2, n3 + n5 - 5, 0);
        bx2.a(ai, 0, 10, 5, 5, 0, n2 + n4 - 5, n3 + n5 - 5, 0);
        bx2.a(a[0]);
        bx2.c(n2 + 3, n3, n4 - 6, 1);
        bx2.c(n2, n3 + 3, 1, n5 - 6);
        bx2.a(a[1]);
        bx2.c(n2 + 3, n3 + 1, n4 - 6, 1);
        bx2.c(n2 + 1, n3 + 3, 1, n5 - 6);
        bx2.a(a[2]);
        bx2.c(n2 + 3, n3 + 2, n4 - 6, 1);
        bx2.c(n2 + 2, n3 + 3, 1, n5 - 6);
        bx2.a(a[2]);
        bx2.c(n2 + 3, n3 + n5 - 1, n4 - 6, 1);
        bx2.c(n2 + n4 - 1, n3 + 3, 1, n5 - 6);
        bx2.a(a[4]);
        bx2.c(n2 + 3, n3 + n5 - 2, n4 - 6, 1);
        bx2.c(n2 + n4 - 2, n3 + 3, 1, n5 - 6);
        bx2.a(a[0]);
        bx2.c(n2 + 3, n3 + n5 - 3, n4 - 6, 1);
        bx2.c(n2 + n4 - 3, n3 + 3, 1, n5 - 6);
    }

    public static void b(bx bx2, int n2, int n3, int n4, int n5, int n6) {
        if (fu.C) {
            cg.a(bx2, n2, n3, n4, n5, n6);
            return;
        }
        int n7 = (n4 - 6) / 32;
        int n8 = (n5 - 6) / 32;
        if (n5 % 2 != 0) {
            ++n5;
        }
        int n9 = 0;
        while (n9 <= n7) {
            int n10 = 0;
            while (n10 <= n8) {
                if (n10 <= 1 || n10 >= n8 - 1 || n9 == 0 || n9 == n7) {
                    if (n9 == n7) {
                        if (n10 == n8) {
                            bx2.a(fm.aP[n6], n2 - 3 + n4 - 32, n3 - 3 + n5 - 32, 0);
                        } else {
                            bx2.a(fm.aP[n6], n2 - 3 + n4 - 32, n3 + 3 + n10 * 32, 0);
                        }
                    } else if (n10 == n8) {
                        bx2.a(fm.aP[n6], n2 + 3 + (n9 << 5), n3 - 3 + n5 - 32, 0);
                    } else {
                        bx2.a(fm.aP[n6], n2 + 3 + (n9 << 5), n3 + 3 + n10 * 32, 0);
                    }
                }
                ++n10;
            }
            ++n9;
        }
        bx2.a(ai, 0, 0, 5, 5, 0, n2, n3, 0);
        bx2.a(ai, 0, 5, 5, 5, 0, n2 + n4 - 5, n3, 0);
        bx2.a(ai, 0, 15, 5, 5, 0, n2, n3 + n5 - 5, 0);
        bx2.a(ai, 0, 10, 5, 5, 0, n2 + n4 - 5, n3 + n5 - 5, 0);
        bx2.a(a[0]);
        bx2.c(n2 + 3, n3, n4 - 6, 1);
        bx2.c(n2, n3 + 3, 1, n5 - 6);
        bx2.a(a[1]);
        bx2.c(n2 + 3, n3 + 1, n4 - 6, 1);
        bx2.c(n2 + 1, n3 + 3, 1, n5 - 6);
        bx2.a(a[2]);
        bx2.c(n2 + 3, n3 + 2, n4 - 6, 1);
        bx2.c(n2 + 2, n3 + 3, 1, n5 - 6);
        bx2.a(a[2]);
        bx2.c(n2 + 3, n3 + n5 - 1, n4 - 6, 1);
        bx2.c(n2 + n4 - 1, n3 + 3, 1, n5 - 6);
        bx2.a(a[4]);
        bx2.c(n2 + 3, n3 + n5 - 2, n4 - 6, 1);
        bx2.c(n2 + n4 - 2, n3 + 3, 1, n5 - 6);
        bx2.a(a[0]);
        bx2.c(n2 + 3, n3 + n5 - 3, n4 - 6, 1);
        bx2.c(n2 + n4 - 3, n3 + 3, 1, n5 - 6);
    }

    public static void a(bx bx2, int n2, int n3, int n4, int n5, boolean n6, byte by2) {
        if (fu.C) {
            cg.a(bx2, n2, n3, n4, n5, (int)by2);
            return;
        }
        if (n5 < 32) {
            n5 = 32;
        }
        bx2.a(aL[0]);
        bx2.c(n2 + ac - 2, n3 + 3, n4 - 2 * ac + 4, n5 - 5);
        bx2.c(n2 + 4, n3 + ac - 2, n4 - 8, n5 - 2 * ac + 4);
        bx2.a(aL[1]);
        bx2.c(n2 + ac - 2, n3 + 4, n4 - 2 * ac + 4, n5 - 7);
        bx2.c(n2 + 5, n3 + ac - 2, n4 - 10, n5 - 2 * ac + 4);
        bx2.a(aL[0]);
        bx2.c(n2 + ac - 2, n3 + 5, n4 - 2 * ac + 4, n5 - 9);
        bx2.c(n2 + 6, n3 + ac - 2, n4 - 12, n5 - 2 * ac + 4);
        bx2.a(aL[2]);
        bx2.c(n2 + 7, n3 + 6, n4 - 14, n5 - 12);
        n6 = 0;
        while (n6 <= (n4 - 15) / 32) {
            int n7 = 0;
            while (n7 <= (n5 - 11) / 32) {
                if (n6 == (n4 - 15) / 32) {
                    if (n7 == (n5 - 11) / 32) {
                        bx2.a(fm.aP[by2], n2 + n4 - 39, n3 + n5 - 37, 0);
                    } else {
                        bx2.a(fm.aP[by2], n2 + n4 - 39, n3 + 7 + (n7 << 5), 0);
                    }
                } else if (n7 == (n5 - 11) / 32) {
                    bx2.a(fm.aP[by2], n2 + 8 + (n6 << 5), n3 + n5 - 37, 0);
                } else {
                    bx2.a(fm.aP[by2], n2 + 8 + (n6 << 5), n3 + 7 + (n7 << 5), 0);
                }
                ++n7;
            }
            ++n6;
        }
        bx2.a(ab[0], n2, n3, 0);
        bx2.a(ab[0], 0, 0, ac, ac, 2, n2 + n4 - ac, n3, 0);
        bx2.a(ab[1], n2 + 2, n3 + n5 - ac, 0);
        bx2.a(ab[1], 0, 0, 30, 30, 2, n2 + n4 - 32, n3 + n5 - ac, 0);
        bx2.a(ab[2], n2 + n4 / 2, n3 + 2, 3);
    }

    public static void a(bx bx2, int n2, int n3, int n4, int n5, byte by2) {
        if (n5 % 2 == 1) {
            ++n5;
        }
        if (fu.C) {
            if (by2 > 2) {
                by2 = by2 == 8 || by2 == 12 ? (byte)4 : (byte)3;
            }
            fm.c(bx2, n2, n3, n4, n5, by2);
            return;
        }
        int n6 = 0;
        while (n6 <= n4 / 32) {
            int n7 = 0;
            while (n7 <= n5 / 32) {
                if (n6 == n4 / 32) {
                    if (n7 == n5 / 32) {
                        bx2.a(fm.aP[by2], n2 + n4 - 32, n3 + n5 - 32, 0);
                    } else {
                        bx2.a(fm.aP[by2], n2 + n4 - 32, n3 + (n7 << 5), 0);
                    }
                } else if (n7 == n5 / 32) {
                    bx2.a(fm.aP[by2], n2 + (n6 << 5), n3 + n5 - 32, 0);
                } else {
                    bx2.a(fm.aP[by2], n2 + (n6 << 5), n3 + (n7 << 5), 0);
                }
                ++n7;
            }
            ++n6;
        }
    }

    public static void a(bx bx2, int n2, int n3, int n4, int n5, boolean bl2) {
        bx2.a(-4155296);
        if (bl2) {
            bx2.a(-132648);
        }
        bx2.a(ae, 0, bl2 ? 30 : 0, 4, 15, 0, n2, n3, 0);
        bx2.a(ae, 0, (bl2 ? 30 : 0) + 15, 4, 15, 0, n2 + n4 - 4, n3 + n5 - 15, 0);
        bx2.a(ae, 0, (bl2 ? 30 : 0) + 11, 4, 4, 0, n2, n3 + n5 - 4, 0);
        bx2.a(ae, 0, (bl2 ? 30 : 0) + 15, 4, 4, 0, n2 + n4 - 4, n3, 0);
        bx2.c(n2 + 4, n3, n4 - 8, n5);
        bx2.c(n2, n3 + 4, n4, n5 - 8);
    }

    public static void a(bx bx2, int n2, int n3, int n4, int n5) {
        bx2.a(-6517641);
        bx2.c(n2, n3, n4, n5);
    }

    public static void a(bx bx2, int n2, int n3, int n4, int n5, String string) {
        cg.b(bx2, n2 - 6, n3 - 6, n4 + 12, n5 + 12, 0);
        cg.a(bx2, n2, n3 + fu.ab, n4, n5 - fu.ab, (byte)2);
        fm.a(bx2, n2 + n4 / 2, n3 + fu.ab / 4, n4, string, 7);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int a(int n2, int n3, boolean bl2) {
        if (n2 < 0) {
            if (bl2) return n3;
            return 0;
        }
        if (n2 <= n3) return n2;
        if (!bl2) return n3;
        return 0;
    }

    public void d() {
        if (fu.am[5]) {
            if (this.aa != null) {
                fu.c(5);
                fu.d(5);
                this.aa.a();
                return;
            }
        } else if (fu.am[12]) {
            if (this.Y != null) {
                fu.c(12);
                fu.d(12);
                this.Y.a();
                return;
            }
        } else if (fu.am[13] && this.Z != null) {
            fu.c(13);
            fu.d(13);
            this.Z.a();
        }
    }

    public void e() {
        if (fu.B) {
            if (this.Y != null) {
                if (this.Y.c()) {
                    this.Y.b();
                } else if (fu.b(0, fu.Y - fu.ab - 5, fu.ad << 1, fu.ab + 10)) {
                    this.Y.a();
                }
            }
            if (this.Z != null) {
                if (this.Z.c()) {
                    this.Z.b();
                } else if (fu.b(fu.X - (fu.ad << 1), fu.Y - fu.ab - 5, fu.ad << 1, fu.ab + 10)) {
                    this.Z.a();
                }
            }
            if (this.aa != null) {
                if (this.aa.c()) {
                    this.aa.b();
                    return;
                }
                if (fu.b(fu.Z - fu.ad, fu.Y - fu.ab - 5, fu.ad << 1, fu.ab + 10)) {
                    this.aa.a();
                }
            }
        }
    }

    public static void a(bx bx2, String string, int n2, int n3, int n4) {
        o.c.a(bx2, string, n2 + 1, n3 + 1, n4, true);
        o.f.a(bx2, string, n2, n3, n4, true);
    }

    public static void a(bx bx2, String string, int n2, int n3, int n4, byte by2) {
        o.c.a(bx2, string, n2 + 1, n3 + 1, n4, true);
        fm.b(by2).a(bx2, string, n2, n3, n4, true);
    }

    public static void a(bx bx2, String string, int n2, int n3, int n4, byte by2, byte by3) {
        fm.b(7).a(bx2, string, n2 + 1, n3 + 1, n4, true);
        fm.b(by3).a(bx2, string, n2, n3, n4, true);
    }

    public static void a(bx bx2, String string, int n2, int n3, int n4, int n5) {
        if (n5 == 2) {
            o.c.a(bx2, string, n2 + 1, n3 + 1, n4, true);
        } else {
            o.c.a(bx2, string, n2 - 1, n3 - 1, n4, true);
            o.c.a(bx2, string, n2 - 1, n3 + 1, n4, true);
            o.c.a(bx2, string, n2 + 1, n3 - 1, n4, true);
            o.c.a(bx2, string, n2 + 1, n3 + 1, n4, true);
            o.c.a(bx2, string, n2 - 1, n3, n4, true);
            o.c.a(bx2, string, n2 + 1, n3, n4, true);
            o.c.a(bx2, string, n2, n3 - 1, n4, true);
            o.c.a(bx2, string, n2, n3 + 1, n4, true);
        }
        fm.b(n5).a(bx2, string, n2, n3, n4, false);
    }
}

