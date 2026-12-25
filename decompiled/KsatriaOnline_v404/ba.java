/*
 * Decompiled with CFR 0.152.
 */
public class ba {
    long a;
    boolean b = false;
    boolean c = false;
    int d;
    int e;
    int f;
    int g;
    int h;
    int i;
    int j;
    long k;
    public boolean l = false;
    public int m;
    public int n;
    public short o;
    public byte[] p = new byte[]{0, 0, 0, 1, 1, 1, 2, 2, 2};
    public byte q;
    public bf[] r = null;
    public bf[] s = null;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 2;
    public static final int w = 3;
    public static final int x = 4;
    public static final int y = 5;
    public static final int z = 6;
    public static final int A = 7;
    public static final int B = 8;
    public static final int C = 9;
    public static final int D = 10;
    public static final byte E = 11;
    public static final byte F = 12;
    public static final byte G = 13;
    public static final byte H = 14;
    fd I;
    t J = new t("MainBuff VecEff");

    public ba(int n2, int n3) {
        this.m = n2;
        this.k = s.a() + (long)(n3 * 1000);
        switch (this.m) {
            case 11: {
                this.I = new fd(149);
                break;
            }
            case 12: {
                this.I = new fd(147);
                break;
            }
            case 13: {
                this.I = new fd(146);
                break;
            }
            case 14: {
                this.I = new fd(148);
                break;
            }
        }
    }

    public void a(long l2) {
        this.k = s.a() + l2 * 1000L;
    }

    public ba(int n2, int n3, int n4) {
        this.m = n2;
        this.n = n4;
        this.a = eq.au;
        this.h = n3;
        this.d = 0;
        this.e = 0;
        this.j = ez.g(9);
        switch (n2) {
            case 0: 
            case 2: 
            case 5: 
            case 7: {
                this.I = new fd(88);
                break;
            }
            case 1: 
            case 3: 
            case 6: 
            case 8: {
                this.I = new fd(89);
                break;
            }
            case 9: {
                this.b = true;
                break;
            }
            case 4: {
                this.b = true;
                if (n4 == 3) {
                    this.I = new fd(81);
                    this.j = 0;
                } else {
                    this.I = new fd(80);
                    this.j = n4;
                    if (n4 > 3) {
                        --this.j;
                    }
                }
                for (int i2 = 0; i2 < 3; ++i2) {
                    fn fn2 = new fn();
                    fn2.c = ez.h(16);
                    fn2.d = ez.h(10);
                    if (n4 == 3) {
                        fn2.k = ez.h(3);
                        fn2.l = ez.h(2);
                    }
                    this.J.a(fn2);
                }
                break;
            }
            default: {
                this.l = true;
            }
        }
    }

    public void a(n n2, int n3, int n4) {
        if (this.l) {
            return;
        }
        switch (this.m) {
            case 0: 
            case 1: 
            case 5: 
            case 6: 
            case 10: {
                if (this.I == null) {
                    return;
                }
                this.I.c(2 - (eq.at + this.j) / 3 % this.I.c, n3 + this.d, n4 + this.e, 0, 3, n2);
                break;
            }
            case 2: 
            case 3: 
            case 7: 
            case 8: {
                if (this.I == null) {
                    return;
                }
                this.I.c((eq.at + this.j) / 3 % this.I.c, n3 + this.d, n4 + this.e, 0, 3, n2);
                break;
            }
            case 4: {
                if (this.I == null || this.J == null) {
                    return;
                }
                for (int i2 = 0; i2 < this.J.a(); ++i2) {
                    fn fn2 = (fn)this.J.a(i2);
                    if (fn2 == null) continue;
                    this.I.c(this.j * 3 + fn2.p % this.I.c, n3 + fn2.c, n4 + fn2.d, 0, 3, n2);
                }
                break;
            }
            case 9: {
                for (int i3 = this.J.a() - 1; i3 >= 0; --i3) {
                    fg fg2 = (fg)this.J.a(i3);
                    if (fg2 == null) continue;
                    int n5 = 0;
                    n5 = ac.bH[0][fg2.i];
                    n2.a(n5);
                    n2.a(fg2.a, fg2.b, fg2.c, fg2.d, false);
                    if (!fg2.j) continue;
                    n2.a(fg2.a + 1, fg2.b, fg2.c + 1, fg2.d, false);
                }
                this.f = n3;
                this.g = n4;
                break;
            }
            case 11: 
            case 12: 
            case 13: 
            case 14: {
                if (this.I == null) break;
                this.I.c(this.p[this.q], n3, n4 - 2, 0, 3, n2);
            }
        }
    }

    public void a() {
        if (!this.l) {
            if (!this.c) {
                if (this.m == 4) {
                    if (ez.g(2) == 0) {
                        fn fn2 = new fn();
                        fn2.c = ez.h(16);
                        fn2.d = ez.h(10);
                        if (this.n == 3) {
                            fn2.k = ez.h(3);
                            fn2.l = ez.h(2);
                        }
                        this.J.a(fn2);
                    }
                    for (int i2 = 0; i2 < this.J.a(); ++i2) {
                        fn fn3 = (fn)this.J.a(i2);
                        fn3.a();
                        if (fn3.p < 3) continue;
                        this.J.d(fn3);
                        --i2;
                    }
                } else if (this.m == 9) {
                    if (eq.at % 2 == 0) {
                        this.b();
                    }
                    for (int i3 = 0; i3 < this.J.a(); ++i3) {
                        fg fg2 = (fg)this.J.a(i3);
                        fg2.a();
                        if (fg2.g < fg2.h) continue;
                        this.J.d(fg2);
                        --i3;
                    }
                } else if (this.m > 10 && this.m < 15) {
                    this.q = (byte)(this.q + 1);
                    if (this.q > this.p.length - 1) {
                        this.q = 0;
                    }
                    if (this.k - s.a() < 0L) {
                        this.l = true;
                    }
                }
                if (eq.at % 10 == 0 && this.m < 11 && eq.au - this.a > (long)this.h) {
                    this.l = true;
                }
            }
            if (this.s != null) {
                this.r = this.s;
                this.s = null;
            }
        }
    }

    public static void a(int n2, int n3, bi bi2) {
        for (int i2 = 0; i2 < bi2.dD.a(); ++i2) {
            ba ba2 = (ba)bi2.dD.a(i2);
            if (ba2.m != 4 || ba2.n != n2) continue;
            ba2.a = eq.au;
            ba2.h = n3 * 1000;
            return;
        }
        bi2.b(4, n3 * 1000, n2);
    }

    public static ba a(int n2, int n3) {
        for (int i2 = 0; i2 < cx.g.dD.a(); ++i2) {
            ba ba2 = (ba)cx.g.dD.a(i2);
            if (ba2.m != n2 || ba2.n != n3) continue;
            return ba2;
        }
        return null;
    }

    public void b() {
        int n2 = ez.d(1, 4);
        for (int i2 = 0; i2 < n2; ++i2) {
            fg fg2 = new fg();
            int n3 = ez.d(3, 12);
            int n4 = 0;
            if (n3 <= 5) {
                fg2.h = 16;
                n4 = 2;
            } else if (n3 <= 8) {
                n4 = 4;
                fg2.h = 12;
            } else {
                n4 = 5;
                fg2.h = 9;
            }
            fg2.j = ez.g(5) == 0;
            int n5 = this.f + ez.h(15);
            int n6 = this.g - ez.h(10);
            fg2.a(n5, n6, n5, n6 - n3, 0, -n4, fg2.j);
            fg2.i = ez.g(3);
            this.J.a(fg2);
        }
    }

    public void c() {
        if (this.I != null) {
            this.I.a();
        }
    }
}

