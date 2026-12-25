/*
 * Decompiled with CFR 0.152.
 */
public class dv {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    private int u;
    private int v;
    private int w;
    private int[] x = new int[3];
    private boolean y;
    private boolean z;
    private int A;
    t n;
    en o = null;
    public int p;
    int q = 0;
    boolean r = false;
    int s;
    int t;

    public dv(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, t t2) {
        this.e = n2;
        this.f = n3;
        this.a = n4;
        this.c = n5;
        this.b = n6;
        this.d = n7;
        this.g = n9;
        this.l = n8;
        this.n = t2;
    }

    public dv(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, en en2) {
        this.e = n2;
        this.f = n3;
        this.a = n4;
        this.c = n5;
        this.b = n6;
        this.d = n7;
        this.g = n9;
        this.l = n8;
        this.o = en2;
    }

    public void a() {
        boolean bl2 = false;
        if (eq.av[2] || eq.av[4]) {
            bl2 = true;
            --this.g;
            if (this.g < 0) {
                this.g = this.d - 1;
            }
            eq.f(2);
            eq.f(4);
        } else if (eq.av[8] || eq.av[6]) {
            bl2 = true;
            ++this.g;
            if (this.g > this.d - 1) {
                this.g = 0;
            }
            eq.f(6);
            eq.f(8);
        }
        if (bl2) {
            this.h = (this.g + 1) * this.b - this.c / 2;
            if (this.h > this.l) {
                this.h = this.l;
            }
            if (this.h < 0) {
                this.h = 0;
            }
            if (this.g == this.d - 1 || this.g == 0) {
                this.i = this.h;
            }
        }
        this.d();
    }

    private void d() {
        int n2;
        en en2;
        if (eq.ax[5] && this.o == null && this.n != null && (en2 = (en)this.n.a(this.g)) != null) {
            if (en2.d != null) {
                en2.d.a();
            } else if (en2.e != null) {
                en2.e.a((int)en2.f, en2.g);
            } else {
                eq.b.c(en2.f, en2.g);
            }
            eq.o();
            eq.n();
        }
        if (eq.Y) {
            if (!this.y && eq.a(this.e, this.f, this.a, this.c)) {
                for (int i2 = 0; i2 < this.x.length; ++i2) {
                    this.x[0] = eq.aq;
                }
                this.w = eq.aq;
                this.y = true;
                this.z = this.A != 0;
                this.A = 0;
            } else if (this.y) {
                int n3;
                ++this.u;
                if (this.u > 5 && this.w == eq.aq && !this.z) {
                    this.w = -1000;
                    this.g = (this.h + eq.aq - this.f) / this.b;
                }
                if ((n3 = eq.aq - this.x[0]) != 0 && this.g != -1) {
                    this.g = -1;
                }
                for (n2 = this.x.length - 1; n2 > 0; --n2) {
                    this.x[n2] = this.x[n2 - 1];
                }
                this.x[0] = eq.aq;
                this.h -= n3;
                if (this.h < 0) {
                    this.h = 0;
                }
                if (this.h > this.l) {
                    this.h = this.l;
                }
                if (this.i < 0 || this.i > this.l) {
                    n3 /= 2;
                }
                this.i -= n3;
            }
        }
        if (eq.ac && this.y) {
            int n4 = eq.aq - this.x[0];
            eq.ac = false;
            if (ez.f(n4) < 20 && ez.f(eq.aq - this.w) < 20 && !this.z) {
                this.A = 0;
                this.h = this.i;
                this.w = -1000;
                this.g = (this.h + eq.aq - this.f) / this.b;
                this.u = 0;
                this.v = 5;
            } else if (this.g != -1 && this.u > 5) {
                this.u = 0;
                this.v = 1;
            } else if (this.g == -1 && !this.z) {
                if (this.i < 0) {
                    this.h = 0;
                } else if (this.i > this.l) {
                    this.h = this.l;
                } else {
                    n2 = eq.aq - this.x[0] + (this.x[0] - this.x[1]) + (this.x[1] - this.x[2]);
                    n2 = n2 > 10 ? 10 : (n2 < -10 ? -10 : 0);
                    this.A = -n2 * 100;
                }
            }
            this.y = false;
            this.u = 0;
            eq.ac = false;
        }
    }

    public void b() {
        if (this.A != 0 && !this.y) {
            this.h += this.A / 100;
            if (this.h < 0) {
                this.h = 0;
            } else if (this.h > this.l) {
                this.h = this.l;
            } else {
                this.i = this.h;
            }
            this.A = this.A * 9 / 10;
            if (this.A < 100 && this.A > -100) {
                this.A = 0;
            }
        }
        if (this.i != this.h && !this.y) {
            this.s = this.h - this.i << 2;
            this.t += this.s;
            this.i += this.t >> 4;
            this.t &= 0xF;
        }
    }

    public void c() {
        this.b();
        this.a();
        if (this.m != 0) {
            this.m >>= 1;
            if (this.m < 0) {
                this.m = 0;
            }
        }
        if (this.v > 0) {
            --this.v;
            if (this.v == 0 && this.g >= 0) {
                en en2;
                if (this.o != null) {
                    this.o.a();
                } else if (this.n != null && (en2 = (en)this.n.a(this.g)) != null) {
                    if (en2.d != null) {
                        en2.d.a();
                    } else if (en2.e != null) {
                        en2.e.a((int)en2.f, en2.g);
                    } else {
                        eq.b.c(en2.f, en2.g);
                    }
                    eq.o();
                    eq.n();
                }
                eq.o();
                eq.n();
                eq.ad = true;
                eq.aa = false;
                r.b(42, r.b);
            }
        }
    }
}

