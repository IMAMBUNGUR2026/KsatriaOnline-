/*
 * Decompiled with CFR 0.152.
 */
public class df
extends de {
    private static df M;
    boolean a;
    public static p b;
    public static int c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static int j;
    public static int k;
    public static int l;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    public static int q;
    public static int r;
    public static int s;
    private static int N;
    private static int O;
    public static int t;
    public static int u;
    public static int v;
    public static int w;
    public static int x;
    public static int y;
    public static int z;
    public static int A;
    public static int B;
    public static int[] C;
    public static int[] D;
    public static String[] E;
    int F;
    int G;
    int H;
    int I;
    boolean J = false;
    int K;
    int L;

    public df() {
        this.gU = new en(fq.ac, 0, this);
    }

    protected void b() {
        int n2 = eq.u.m;
        if (n2 > C.length) {
            n2 = C.length - 1;
        }
        int n3 = p.a(gg.e.a);
        this.H = (eq.ae - n3) / 2;
        this.I = (eq.af - 20 - p.b(gg.e.a)) / 2;
        if (this.H < 0) {
            this.H = 0;
        }
        if (this.I < 0) {
            this.I = 0;
        }
        if (this.a) {
            q = n3 + 20 - eq.ae;
            r = p.b(gg.e.a) + 40 - eq.af;
            this.F = n3 + 20;
            this.G = n3 + 40;
            if (this.G < eq.af - 26) {
                this.G = eq.af - 26;
            }
            if (this.F < eq.ae) {
                this.F = eq.ae;
            }
            e = this.H + cx.g.bg / 12;
            f = this.I + cx.g.bh / 12;
        } else {
            q = 340 - eq.ae;
            r = 340 - eq.af;
            e = C[n2] + N;
            f = D[n2] + O;
            this.F = 330 + N;
            this.G = 310 + O;
        }
        this.F -= 10;
        this.G -= 10;
        if (q < 0) {
            q = 0;
        }
        if (r < 0) {
            r = 0;
        }
        p = 0;
        o = 0;
        j = 0;
        i = 0;
        i = e - eq.ag;
        j = f - eq.ah;
    }

    public static df f() {
        if (M == null) {
            M = new df();
        }
        return M;
    }

    public void a() {
        super.a();
        this.gU = new en(fq.ac, 0, this);
        if (b == null) {
            b = p.c("/wm.png");
            c = p.a(df.b.a);
            d = p.a(df.b.a);
        }
        if (eq.ae > c) {
            N = eq.ae / 2 - c / 2;
        }
        if (eq.af > d) {
            O = eq.af / 2 - d / 2;
        }
        this.b();
        df.g();
        System.gc();
        E = fq.hK;
    }

    public void b(n n2) {
        int n3;
        int n4;
        n2.a(0);
        n2.c(0, 0, eq.ae, eq.af, false);
        n2.a(10, 10);
        n2.a(-o, -p);
        if (eq.ae > c && eq.af > d) {
            n2.a(b, eq.ag, eq.ah, A, false);
        } else if (eq.ae > c) {
            n2.a(b, eq.ag, 0, u, false);
        } else if (eq.af > d) {
            n2.a(b, 0, eq.ah, B, false);
        } else {
            n2.a(b, 0, 0, 0, false);
        }
        if (eq.u.m < E.length && eq.u.m >= 0) {
            n4 = 0;
            if (C[eq.u.m] != 1 || D[eq.u.m] != 1) {
                n4 = C[eq.u.m] < 100 ? 0 : (C[eq.u.m] > 200 ? 1 : 2);
                n2.a(ey.hg, 0, eq.at % 3 * 10, 10, 10, 0, C[eq.u.m] + N, D[eq.u.m] + O, 3, false);
            }
            n3 = 0;
            if (C[eq.u.m] != 1 || D[eq.u.m] != 1) {
                n3 = D[eq.u.m] - 20;
                m.p.a(n2, E[eq.u.m], C[eq.u.m] + N + 1, D[eq.u.m] + O - 20 + 1, n4, false);
                m.q.a(n2, E[eq.u.m], C[eq.u.m] + N, D[eq.u.m] + O - 20, n4, false);
            }
            if (g >= 0 && (s < 0 && eq.u.m != g || s >= 0 && g != s)) {
                n4 = C[g] < 100 ? 0 : (C[g] > 200 ? 1 : 2);
                int n5 = C[g];
                int n6 = D[g] - 20;
                if (n6 > n3 && n6 - n3 < 30) {
                    n6 += 40;
                }
                if (n6 < n3 && n3 - n6 < 20) {
                    n6 -= 5;
                }
                m.p.a(n2, E[g], n5 + N + 1, n6 + O + 1, n4, false);
                m.q.a(n2, E[g], n5 + N, n6 + O, n4, false);
            }
        }
        if (!eq.I) {
            n2.a(dw.af[5], 0, 0, 10, 10, 0, e - 2, f, 0, false);
        } else if (g >= 0) {
            n4 = C[g] - 9;
            n3 = D[g];
            n2.a(dw.af[5], 0, 0, 10, 10, 0, n4 + N, n3 + O, 0, false);
        }
        n2.a(-n2.a(), -n2.b());
        super.b(n2);
    }

    public void a_() {
        super.a_();
        if (++h > 10000) {
            h = 0;
        }
        if (o != i || p != j) {
            k = i - o << 1;
            l = j - p << 1;
            m &= 0xF;
            p += (n += l) >> 4;
            n &= 0xF;
            if ((o += (m += k) >> 4) < 0) {
                o = 0;
            }
            if (o > q) {
                o = q;
            }
            if (p < 0) {
                p = 0;
            }
            if (p > r) {
                p = r;
            }
        }
        boolean bl2 = false;
        if (eq.ax[2]) {
            if ((f -= 4) < O - 10) {
                f = O - 10;
            }
            bl2 = true;
        }
        if (eq.ax[8]) {
            if ((f += 4) > this.G) {
                f = this.G;
            }
            bl2 = true;
        }
        if (eq.ax[4]) {
            if ((e -= 4) < N - 10) {
                e = N - 10;
            }
            bl2 = true;
        }
        if (eq.ax[6]) {
            if ((e += 4) > this.F) {
                e = this.F;
            }
            bl2 = true;
        }
        if (bl2) {
            i = e - eq.ag;
            j = f - eq.ah;
            df.g();
        }
        if (eq.ac && eq.aq < eq.af - t) {
            eq.ac = false;
            this.J = true;
            this.K = eq.ap;
            this.L = eq.aq;
        } else if (eq.Y && this.J) {
            j -= eq.aq - this.L;
            if ((i -= eq.ap - this.K) < 0) {
                i = 0;
            }
            if (j < 0) {
                j = 0;
            }
            if (i > q) {
                i = q;
            }
            if (j > r) {
                j = r;
            }
            o = i;
            p = j;
            this.K = eq.ap;
            this.L = eq.aq;
        }
        if (eq.Z) {
            int n2 = eq.ar - eq.ap;
            int n3 = eq.as - eq.aq;
            if (n2 < 10 && n3 < 10) {
                e = o + eq.ar - 8;
                f = p + eq.as - 8;
                df.g();
            }
            this.J = false;
            eq.Z = false;
        }
        if (eq.I && eq.ae >= 320) {
            this.gU.r = eq.ae / 2 - 35;
        }
    }

    private static void g() {
        g = -1;
        int n2 = 10;
        if (!eq.I) {
            n2 = 13;
        }
        for (int i2 = 0; i2 < C.length; ++i2) {
            if (ez.f(e - (C[i2] + N)) >= n2 || ez.f(f - (D[i2] + O)) >= n2) continue;
            g = i2;
            break;
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                b = null;
                cx.b().a();
                break;
            }
            case 1: {
                this.a = !this.a;
                this.b();
                break;
            }
        }
    }

    static {
        b = null;
        N = 0;
        O = 0;
        t = 22;
        u = 17;
        v = 20;
        w = 24;
        x = 33;
        y = 36;
        z = 40;
        A = 3;
        B = 6;
        C = new int[]{108, 111, 131, 93, 76, 58, 39, 102, 83, 66, 49, 121, 135, 154, 160, 100, 94, 80, 128, 73, 100, 88, 53, 83, 73, 127, 109, 89, 72, 171, 172, 185, 202, 134, 117, 157, 135, 99, 102, 122, 139, 156, 47, 44, 28, 23, 0, 47, 87, 0, 133, 159, 23, 207, 207, 239, 226, 207, 207, 168, 182, 217, 23, 71, 24, 88, 25, 66, 99, 40, 47, 28, 64, 47, 47, 67, 83, 98, 111, 128, 0, 0, 117, 219, 191, 219, 241, 218, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
        D = new int[]{247, 233, 220, 235, 236, 238, 237, 216, 212, 216, 205, 210, 204, 203, 182, 196, 180, 172, 183, 117, 144, 130, 134, 146, 134, 162, 160, 160, 160, 141, 125, 114, 116, 145, 144, 147, 128, 118, 98, 96, 88, 75, 149, 165, 165, 181, 0, 118, 224, 0, 235, 59, 200, 201, 187, 162, 167, 129, 143, 171, 171, 166, 217, 57, 62, 60, 83, 92, 72, 92, 69, 43, 42, 35, 18, 14, 8, 14, 28, 27, 0, 0, 132, 116, 96, 71, 94, 94, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1};
    }
}

