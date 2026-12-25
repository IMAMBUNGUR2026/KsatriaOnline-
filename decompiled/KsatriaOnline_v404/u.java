/*
 * Decompiled with CFR 0.152.
 */
public class u
extends ae {
    public static final byte a = 0;
    public static final byte b = 1;
    public static final byte c = 2;
    public static final byte d = 3;
    public static final byte e = 4;
    public static final byte f = 5;
    public byte g = 0;
    public int h = 0;
    public int i;
    public int j;
    public int k;
    public t l = new t("AnimateEffect list");
    public boolean m;
    private static int t = 5;
    private static int u;
    private static int v;
    public p n;
    public p[] o;
    int p;
    int q;
    int r;
    int s;

    public void a() {
    }

    public void b() {
        this.m = true;
    }

    public u(byte by2, boolean bl2, int n2, int n3) {
        this.i = n3;
        this.j = (int)(eq.au / 1000L);
        this.g = by2;
        int n4 = 1;
        switch (by2) {
            case 0: {
                break;
            }
            case 1: {
                n4 = 3;
                this.n = p.c("/efleaf.img");
                break;
            }
            case 2: {
                n4 = 2;
                this.n = p.c("/efsnow.img");
                break;
            }
            case 3: {
                this.n = p.c("/efhoa.img");
                break;
            }
            case 4: {
                n4 = 12;
                break;
            }
            case 5: {
                this.m = true;
                return;
            }
        }
        this.h = n2 > 0 ? n2 : (n2 == -1 ? eq.ae * eq.af / (8 * n4 * 200) : (n2 == -2 ? eq.ae * eq.af / (6 * n4 * 200) : (n2 == -3 ? eq.ae * eq.af / (3 * n4 * 200) : (n2 == -4 ? eq.ae * eq.af / (2 * n4 * 200) : 10))));
        if (by2 != 4) {
            for (int i2 = 0; i2 < this.h; ++i2) {
                fn fn2 = null;
                if (bl2) {
                    fn2 = new fn((de.aW.b - eq.ag + ez.g(eq.ae * 2)) * 10, (de.aW.c - eq.af * 2 + ez.g(eq.af * 2)) * 10);
                } else {
                    fn2 = new fn();
                    this.a(fn2);
                }
                fn2.h = by2 == 2 || this.g == 3 ? ez.g(3) : ez.g(4);
                if (by2 == 5) {
                    fn2.k = ez.d(2, 8);
                    fn2.l = ez.d(2, 12);
                }
                fn2.j = 16 + ez.g(3) * 4;
                fn2.f = ez.d(-1, 1);
                fn2.i = ez.g(fn2.j);
                fn2.r = ez.g(2);
                fn2.o = by2 == 2 ? (int)((byte)ez.g(6)) : (by2 == 1 ? (int)((byte)ez.g(4)) : (int)((byte)ez.g(20)));
                this.l.a(fn2);
            }
        }
    }

    public void a(n n2) {
        eq.a(n2);
        n2.a(-de.aW.b, -de.aW.c);
        switch (this.g) {
            case 0: {
                this.f(n2);
                break;
            }
            case 1: {
                this.e(n2);
                break;
            }
            case 3: {
                this.d(n2);
                break;
            }
            case 2: {
                this.c(n2);
                break;
            }
            case 5: {
                this.b(n2);
            }
        }
    }

    private void b(n n2) {
        if (this.o != null) {
            for (int i2 = 0; i2 < this.l.a(); ++i2) {
                fn fn2 = (fn)this.l.a(i2);
                if (fn2.c / 10 <= de.aW.b - this.p / 2 || fn2.c / 10 >= de.aW.b + eq.ae + this.p / 2 || fn2.d / 10 <= de.aW.c - this.q / 2) continue;
                n2.a(this.o[fn2.r], fn2.c / 10, fn2.d / 10, 3, false);
            }
        }
    }

    private void c(n n2) {
        if (this.n != null) {
            for (int i2 = 0; i2 < this.h; ++i2) {
                fn fn2 = (fn)this.l.a(i2);
                if (fn2.c / 10 <= de.aW.b || fn2.c / 10 >= de.aW.b + eq.ae || fn2.d / 10 <= de.aW.c) continue;
                n2.a(this.n, 0, 7 * fn2.o, 7, 7, 0, fn2.c / 10, fn2.d / 10, 3, false);
            }
        }
    }

    private void d(n n2) {
        int n3 = 0;
        if (this.n != null) {
            for (int i2 = 0; i2 < this.h; ++i2) {
                fn fn2 = (fn)this.l.a(i2);
                if (fn2.c / 10 <= de.aW.b || fn2.c / 10 >= de.aW.b + eq.ae || fn2.d / 10 <= de.aW.c) continue;
                n3 = 2 - fn2.h + 1;
                if (n3 < 2) {
                    n3 = fn2.o / 10;
                }
                n2.a(this.n, 0, n3 * 10, 10, 10, 0, fn2.c / 10, fn2.d / 10, 3, false);
                ++fn2.o;
                if (fn2.o < 20) continue;
                fn2.o = 0;
            }
        }
    }

    private void e(n n2) {
        if (this.n != null) {
            for (int i2 = 0; i2 < this.h; ++i2) {
                fn fn2 = (fn)this.l.a(i2);
                if (fn2.c / 10 <= de.aW.b || fn2.c / 10 >= de.aW.b + eq.ae || fn2.d / 10 <= de.aW.c) continue;
                if (ez.g(6) == 0) {
                    fn2.o = (byte)ez.g(4);
                }
                n2.a(this.n, 0, fn2.o * 10, 16, 10, 0, fn2.c / 10, fn2.d / 10, 3, false);
            }
        }
    }

    private void f(n n2) {
        n2.a(-2236963);
        for (int i2 = 0; i2 < this.h; ++i2) {
            fn fn2 = (fn)this.l.a(i2);
            if (fn2.c / 10 <= de.aW.b || fn2.c / 10 >= de.aW.b + eq.ae || fn2.d / 10 <= de.aW.c) continue;
            n2.c(fn2.c / 10, fn2.d / 10, 1, fn2.h + 2, false);
        }
    }

    public static void c() {
        int n2 = 1;
        if (eq.at % 6 == 3) {
            n2 = ez.g(15);
        }
        if (n2 == 0 && t == 5) {
            t = 5 + ez.g(20);
            u = 50 + ez.g(100);
        }
        if (u > 0) {
            --u;
        }
        if (u == 0 && t > 5 && eq.at % 4 == 2) {
            --t;
        }
    }

    public void d() {
        if (this.i > 0 && eq.au / 1000L - (long)this.j > (long)this.i) {
            this.m = true;
        }
        switch (this.g) {
            case 0: {
                this.j();
                break;
            }
            case 1: {
                this.i();
                break;
            }
            case 3: {
                this.h();
                break;
            }
            case 2: {
                this.g();
                break;
            }
            case 4: {
                this.f();
                break;
            }
            case 5: {
                this.e();
            }
        }
    }

    private void e() {
        for (int i2 = 0; i2 < this.l.a(); ++i2) {
            fn fn2 = (fn)this.l.a(i2);
            fn2.d += fn2.l;
            fn2.c += fn2.k * v;
            if (fn2.d / 10 >= de.aW.c - eq.ag && fn2.d / 10 <= de.aW.c + (eq.af + eq.ah) && fn2.c / 10 >= de.aW.b - eq.ag && fn2.c / 10 <= de.aW.b + eq.ae + eq.ag) continue;
            this.l.d(fn2);
            --i2;
        }
        if (this.i > 0 && eq.au / 1000L - (long)this.j > (long)this.i) {
            return;
        }
        if (!this.m && ez.g(350) < this.k) {
            fn fn3 = null;
            fn3 = new fn();
            this.a(fn3);
            fn3.h = ez.g(4);
            fn3.j = 16 + ez.g(3) * 4;
            fn3.f = ez.d(-1, 1);
            fn3.i = ez.g(fn3.j);
            fn3.r = ez.g(2);
            fn3.o = (byte)ez.g(20);
            fn3.k = ez.d(2, 8);
            fn3.l = ez.d(2, 12);
            this.l.a(fn3);
        }
    }

    private void f() {
        if (ez.g(250) < this.h) {
            int n2 = ez.d(1, 3);
            cx.a(86, 0, 0, 0, (short)0, (byte)n2);
        }
    }

    private void g() {
        for (int i2 = 0; i2 < this.h; ++i2) {
            fn fn2 = (fn)this.l.a(i2);
            fn2.d += (fn2.h + 4) * 3;
            fn2.c += (fn2.h + 1) * 2 + t * v;
            if (fn2.d / 10 >= de.aW.c - eq.ag && fn2.d / 10 <= de.aW.c + (eq.af + eq.ah) - (4 - fn2.h) * 50 && fn2.c / 10 >= de.aW.b - eq.ag && fn2.c / 10 <= de.aW.b + eq.ae + eq.ag || ez.g(40) != 0) continue;
            this.a(fn2);
        }
    }

    private void h() {
        for (int i2 = 0; i2 < this.h; ++i2) {
            fn fn2 = (fn)this.l.a(i2);
            fn2.d += (fn2.h + 2) * 5;
            fn2.c += (fn2.h + 1) * 2 + t * v;
            if (fn2.d / 10 >= de.aW.c - eq.ag && fn2.d / 10 <= de.aW.c + (eq.af + eq.ah) - (4 - fn2.h) * 50 && fn2.c / 10 >= de.aW.b - eq.ag && fn2.c / 10 <= de.aW.b + eq.ae + eq.ag) continue;
            this.a(fn2);
        }
    }

    private void i() {
        for (int i2 = 0; i2 < this.h; ++i2) {
            fn fn2 = (fn)this.l.a(i2);
            fn2.d += 15;
            fn2.c += fn2.f * 10 + t * v;
            ++fn2.i;
            if (fn2.i >= fn2.j) {
                fn2.i = 0;
            }
            if (fn2.d / 10 >= de.aW.c - eq.ag && fn2.d / 10 <= de.aW.c + (eq.af + eq.ah) - (4 - fn2.h) * 50 && fn2.c / 10 >= de.aW.b - eq.ag && fn2.c / 10 <= de.aW.b + eq.ae + eq.ag) continue;
            this.a(fn2);
        }
    }

    private void j() {
        for (int i2 = 0; i2 < this.h; ++i2) {
            fn fn2 = (fn)this.l.a(i2);
            fn2.d += (fn2.h + 1) * 15 + (3 - fn2.h) * 3;
            ++fn2.e;
            fn2.c += (3 - fn2.h + 1) * 2 + t * v;
            if (fn2.d / 10 >= de.aW.c - eq.ag && fn2.d / 10 <= de.aW.c + (eq.af + eq.ah) - (4 - fn2.h) * 50 && fn2.c / 10 >= de.aW.b - eq.ag && fn2.c / 10 <= de.aW.b + eq.ae + eq.ag) continue;
            this.a(fn2);
        }
    }

    private void a(fn fn2) {
        if (this.m) {
            this.l.d(fn2);
            this.h = this.l.a();
            if (this.l.a() == 0) {
                this.a();
            }
        } else {
            if (this.g == 5) {
                fn2.d = (de.aW.c - eq.ah + ez.g(eq.af / 2)) * 10;
                fn2.c = v > 0 ? (de.aW.b - eq.ag + ez.g(eq.ae)) * 10 : (de.aW.b + eq.ag + ez.g(eq.ae)) * 10;
                fn2.r = ez.g(2);
                fn2.k = ez.d(2, 8);
                fn2.l = ez.d(2, 12);
            } else {
                fn2.d = (de.aW.c - eq.ah + ez.g(eq.af * 2)) * 10;
                fn2.c = (de.aW.b - eq.ag + ez.g(eq.ae * 2)) * 10;
            }
            fn2.h = this.g == 2 || this.g == 3 ? ez.g(3) : (this.g == 0 ? ez.d(1, 5) : ez.g(4));
        }
    }

    static {
        v = ez.h(2);
    }
}

