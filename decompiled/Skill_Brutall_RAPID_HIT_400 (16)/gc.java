/*
 * Decompiled with CFR 0.152.
 */
public final class gc {
    private static aq a = new aq();
    private static aq b = new aq();
    private static aq[] c = new aq[3];
    private static aq d = new aq();
    private static aq e = new aq();
    private static ce f;
    private static cp[] g;
    private static cp[] h;
    private static int[] i;
    private static int[] j;
    private static int k;
    private static int l;
    private static int m;
    private static int n;
    private static int o;
    private static int p;
    private static int q;
    private static int r;
    private static int s;
    private static int t;
    private static int u;
    private static int[] v;

    static {
        g = new cp[7];
        h = new cp[3];
        i = new int[7];
        j = new int[7];
        k = 70;
        v = new int[3];
    }

    public static void a() {
        gc.c();
        m = aq.a(gc.a.a);
        n = aq.b(gc.a.a);
        l = fu.X / m;
        q = aq.a(gc.b.a);
        r = aq.b(gc.b.a);
        o = fu.X / q;
        p = (fu.Y - (k + n)) / r;
        t = aq.a(gc.c[0].a);
        u = aq.b(gc.c[0].a);
        s = fu.X / t;
        int n2 = 0;
        while (n2 < g.length) {
            gc.g[n2] = new cp();
            gc.g[n2].a = ak.c(0, fu.X);
            gc.g[n2].b = ak.f(6) * 10;
            gc.i[n2] = ak.c(1, 3);
            gc.j[n2] = ak.c(0, 2);
            ++n2;
        }
        n2 = 0;
        while (n2 < h.length) {
            gc.h[n2] = new cp();
            gc.h[n2].a = fu.Z - 80 + n2 * 80;
            gc.h[n2].b = fu.Y - 50 - n2 % 2 * 25;
            ++n2;
        }
        v = new int[s + 2];
        n2 = 0;
        while (n2 < v.length) {
            gc.v[n2] = n2 * t - aq.a(gc.c[0].a);
            ++n2;
        }
    }

    public static void a(bx bx2) {
        if (a == null || b == null || e == null) {
            gc.c();
        } else {
            bx bx3 = bx2;
            bx3.a(-11835756);
            bx3.c(0, 0, fu.X, k);
            int n2 = 0;
            while (n2 < l + 1) {
                bx3.a(a, n2 * m, k, 0);
                ++n2;
            }
            bx3 = bx2;
            bx3.a(d, 10, k + n / 2, 0);
            bx3 = bx2;
            n2 = k + n;
            int n3 = 0;
            while (n3 < o + 1) {
                int n4 = 0;
                while (n4 < p + 1) {
                    bx3.a(b, n3 * q, n4 * r + n2, 0);
                    ++n4;
                }
                ++n3;
            }
            bx3 = bx2;
            n2 = 0;
            while (n2 < 4) {
                bx3.a(c[i[n2]], (int)gc.g[n2].a, (int)gc.g[n2].b, 0);
                ++n2;
            }
        }
        bx2.a(fu.Z - 0 * cs.l / 2, fu.Y - 0 * cs.l);
        fu.a(bx2);
    }

    public static void b(bx bx2) {
        int n2 = fu.Y - u;
        int n3 = 0;
        while (n3 < v.length) {
            bx2.a(c[0], v[n3], n2, 0);
            ++n3;
        }
    }

    public static void c(bx bx2) {
        int n2 = 4;
        while (n2 < g.length) {
            bx2.a(c[i[n2]], (int)gc.g[n2].a, (int)gc.g[n2].b, 0);
            ++n2;
        }
    }

    public static void d(bx bx2) {
        int n2 = 0;
        while (n2 < h.length) {
            bx2.a(e, (int)gc.h[n2].a, (int)gc.h[n2].b, 3);
            ++n2;
        }
    }

    public static void b() {
        int n2 = 0;
        while (n2 < g.length) {
            gc.j[n2] = 1;
            gc.g[n2].a += (float)j[n2];
            if (gc.g[n2].a > (float)fu.X) {
                gc.g[n2].a = -aq.a(gc.c[1].a);
                gc.g[n2].b = ak.f(6) * 10;
                gc.i[n2] = ak.c(1, 3);
                gc.j[n2] = ak.c(1, 2);
            }
            ++n2;
        }
        n2 = -1;
        int n3 = -1;
        int n4 = 0;
        while (n4 < v.length) {
            int n5 = n4;
            v[n5] = v[n5] + 2;
            if (v[n4] > fu.X) {
                int n6 = n4 + 1;
                if (n6 > v.length - 1) {
                    n6 = 0;
                }
                if (n2 == -1) {
                    n2 = n4;
                    n3 = n6;
                }
            }
            ++n4;
        }
        if (n2 != -1 && n3 != -1) {
            gc.v[n2] = v[n3] - t;
        }
    }

    public static void c() {
        a = aq.a("/bg/sky.img");
        b = aq.a("/bg/sea.img");
        int n2 = 0;
        while (n2 < c.length) {
            gc.c[n2] = aq.a("/bg/cloud" + n2 + ".img");
            ++n2;
        }
        d = aq.a("/bg/boat.img");
        e = aq.a("/bg/floating.img");
        if (f == null) {
            f = new ce(aq.a("/bg/seabg.png"), 24, 24);
        }
    }

    public static void e(bx bx2) {
        int n2 = 0;
        while (n2 < 4) {
            bx2.a(c[i[n2]], (int)gc.g[n2].a, (int)gc.g[n2].b + fu.Y / 2, 0);
            ++n2;
        }
    }

    public static void f(bx bx2) {
        int n2 = 0;
        while (n2 < fu.X / 24 + 1) {
            int n3 = 0;
            while (n3 < fu.Y / 24 + 1) {
                f.b(fu.aj % 14 < 7 ? 1 : 0, n2 * 24, n3 * 24, 0, bx2);
                ++n3;
            }
            ++n2;
        }
    }
}

