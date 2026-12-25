/*
 * Decompiled with CFR 0.152.
 */
public class eu {
    public static final int a = 10;
    public static p b = new p();
    public static p c = new p();
    public static p[] d = new p[3];
    public static p e = new p();
    public static p f = new p();
    public static fd g;
    public static fu[] h;
    public static fu[] i;
    public static int[] j;
    public static int[] k;
    public static int l;
    private static int n;
    private static int o;
    private static int p;
    private static int q;
    private static int r;
    private static int s;
    private static int t;
    private static int u;
    private static int v;
    private static int w;
    public static int[] m;

    public static void a() {
        int n2;
        eu.c();
        o = p.a(eu.b.a);
        p = p.b(eu.b.a);
        n = eq.ae / o;
        s = p.a(eu.c.a);
        t = p.b(eu.c.a);
        q = eq.ae / s;
        r = (eq.af - (l + p)) / t;
        v = p.a(eu.d[0].a);
        w = p.b(eu.d[0].a);
        u = eq.ae / v;
        for (n2 = 0; n2 < h.length; ++n2) {
            eu.h[n2] = new fu();
            eu.h[n2].a = ez.d(0, eq.ae);
            eu.h[n2].b = ez.g(6) * 10;
            eu.j[n2] = ez.d(1, 3);
            eu.k[n2] = ez.d(0, 2);
        }
        for (n2 = 0; n2 < i.length; ++n2) {
            eu.i[n2] = new fu();
            eu.i[n2].a = eq.ag - 80 + n2 * 80;
            eu.i[n2].b = eq.af - 50 - n2 % 2 * 25;
        }
        m = new int[u + 2];
        for (n2 = 0; n2 < m.length; ++n2) {
            eu.m[n2] = n2 * v - p.a(eu.d[0].a);
        }
    }

    public static void a(n n2) {
        if (b == null || c == null || f == null) {
            eu.c();
        } else {
            eu.d(n2);
            eu.c(n2);
            eu.e(n2);
            eu.f(n2);
        }
        n2.a(eq.ag - eq.u.Y * gd.C / 2, eq.af - eq.u.Z * gd.C);
        eq.a(n2);
    }

    public static void b(n n2) {
    }

    public static void c(n n2) {
        n2.a(e, 10, l + p / 2, 0, false);
    }

    public static void d(n n2) {
        n2.a(-11835756);
        n2.c(0, 0, eq.ae, l, false);
        for (int i2 = 0; i2 < n + 1; ++i2) {
            n2.a(b, i2 * o, l, 0, false);
        }
    }

    public static void e(n n2) {
        int n3 = l + p;
        for (int i2 = 0; i2 < q + 1; ++i2) {
            for (int i3 = 0; i3 < r + 1; ++i3) {
                n2.a(c, i2 * s, i3 * t + n3, 0, false);
            }
        }
    }

    public static void f(n n2) {
        for (int i2 = 0; i2 < 4; ++i2) {
            n2.a(d[j[i2]], (int)eu.h[i2].a, (int)eu.h[i2].b, 0, false);
        }
    }

    public static void g(n n2) {
        int n3 = eq.af - w;
        for (int i2 = 0; i2 < m.length; ++i2) {
            n2.a(d[0], m[i2], n3, 0, false);
        }
    }

    public static void h(n n2) {
        for (int i2 = 4; i2 < h.length; ++i2) {
            n2.a(d[j[i2]], (int)eu.h[i2].a, (int)eu.h[i2].b, 0, false);
        }
    }

    public static void i(n n2) {
        for (int i2 = 0; i2 < i.length; ++i2) {
            n2.a(f, (int)eu.i[i2].a, (int)eu.i[i2].b, 3, false);
        }
    }

    public static void b() {
        int n2;
        for (n2 = 0; n2 < h.length; ++n2) {
            eu.k[n2] = 1;
            eu.h[n2].a += (float)k[n2];
            if (!(eu.h[n2].a > (float)eq.ae)) continue;
            eu.h[n2].a = -p.a(eu.d[1].a);
            eu.h[n2].b = ez.g(6) * 10;
            eu.j[n2] = ez.d(1, 3);
            eu.k[n2] = ez.d(1, 2);
        }
        n2 = -1;
        int n3 = -1;
        for (int i2 = 0; i2 < m.length; ++i2) {
            int n4 = i2;
            m[n4] = m[n4] + 2;
            if (m[i2] <= eq.ae) continue;
            int n5 = i2 + 1;
            if (n5 > m.length - 1) {
                n5 = 0;
            }
            if (n2 != -1) continue;
            n2 = i2;
            n3 = n5;
        }
        if (n2 != -1 && n3 != -1) {
            eu.m[n2] = m[n3] - v;
            n2 = -1;
            n3 = -1;
        }
    }

    public static void c() {
        b = p.c("/bg/sky.img");
        c = p.c("/bg/sea.img");
        for (int i2 = 0; i2 < d.length; ++i2) {
            eu.d[i2] = p.c("/bg/cloud" + i2 + ".img");
        }
        e = p.c("/bg/boat.img");
        f = p.c("/bg/floating.img");
        if (g == null) {
            g = new fd(p.c("/bg/seabg.png"), 24, 24);
        }
    }

    public static void d() {
        for (int i2 = 0; i2 < d.length; ++i2) {
            if (d[i2] != null) continue;
            eu.d[i2] = p.c("/bg/cloud" + i2 + ".img");
        }
    }

    public static void j(n n2) {
        for (int i2 = 0; i2 < 4; ++i2) {
            n2.a(d[j[i2]], (int)eu.h[i2].a, (int)eu.h[i2].b + eq.af / 2, 0, false);
        }
    }

    public static void k(n n2) {
        for (int i2 = 0; i2 < eq.ae / 24 + 1; ++i2) {
            for (int i3 = 0; i3 < eq.af / 24 + 1; ++i3) {
                g.b(eq.at % 14 < 7 ? 1 : 0, i2 * 24, i3 * 24, 0, n2);
            }
        }
    }

    static {
        h = new fu[7];
        i = new fu[3];
        j = new int[7];
        k = new int[7];
        l = 70;
        m = new int[3];
    }
}

