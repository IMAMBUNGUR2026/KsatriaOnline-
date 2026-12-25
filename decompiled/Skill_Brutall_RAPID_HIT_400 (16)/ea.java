/*
 * Decompiled with CFR 0.152.
 */
public final class ea {
    private byte b;
    private byte[] c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private eo[] q;
    private aq[] r;
    private aq[] s;
    private int t;
    public int a;

    public final void a(byte by2, short s2) {
        this.b = by2;
        this.l = s2;
        if (fu.C) {
            this.t = -9784873;
            this.a = -9784873;
            return;
        }
        switch (this.b) {
            case 1: {
                this.d = 256;
                this.f = fu.q.e * cs.l / this.d + 1;
                this.t = -8725531;
                this.a = -8725531;
                this.h = 92;
                this.i = 85;
                this.j = 110;
                this.m = this.l - (this.h + this.i + this.j);
                this.k = fu.X / this.d + 1;
                this.r = new aq[3];
                this.r[0] = aq.a("/bg/bg1_0.img");
                this.r[1] = aq.a("/bg/bg1_1.img");
                this.r[2] = aq.a("/bg/bg1_2.img");
                this.n = (this.m + 30) / 2;
                break;
            }
            case 2: {
                this.d = 120;
                this.f = fu.q.e * cs.l / this.d + 1;
                this.t = -10836481;
                this.a = -11759720;
                this.h = 72;
                this.i = 28;
                this.j = 77;
                this.m = this.l - (this.h + this.i + this.j);
                this.k = fu.X / this.d + 1;
                this.r = new aq[5];
                this.r[0] = aq.a("/bg/bg2_0.img");
                this.r[1] = aq.a("/bg/bg2_1.img");
                this.r[2] = aq.a("/bg/bg2_20.img");
                this.r[3] = aq.a("/bg/bg2_21.img");
                this.r[4] = aq.a("/bg/bg2_22.img");
                this.c = new byte[this.f];
                by2 = 0;
                while (by2 < this.f) {
                    this.c[by2] = (byte)ak.f(3);
                    by2 = (byte)(by2 + 1);
                }
                this.n = 25;
                break;
            }
            case 3: {
                this.d = 253;
                this.e = 96;
                this.f = fu.q.e * cs.l / this.d + 1;
                this.g = fu.q.e * cs.l / this.e + 1;
                this.t = -9784873;
                this.a = -9784873;
                this.h = 108;
                this.i = 72;
                this.p = (this.l - 120) / this.i;
                if (this.p > 5) {
                    this.p = 5;
                }
                this.m = this.l - (this.h + this.i * this.p);
                this.k = fu.X / this.d + 1;
                this.o = fu.X / this.e + 1;
                this.r = new aq[2];
                this.r[0] = aq.a("/bg/bg3_0.img");
                this.r[1] = aq.a("/bg/bg3_1.img");
                this.n = (this.m + 30) / 2;
            }
        }
        this.q = new eo[fu.q.e * cs.l / 250 + 1];
        by2 = 0;
        while (by2 < this.q.length) {
            this.q[by2] = new eo();
            this.q[by2].a = 125 + ak.g(125) + by2 * 250;
            this.q[by2].b = this.n + ak.g(this.n);
            this.q[by2].i = -ak.c(1, 3);
            this.q[by2].p = ak.c(0, 2);
            by2 = (byte)(by2 + 1);
        }
        this.s = new aq[2];
        this.s[0] = aq.a("/bg/may0.img");
        this.s[1] = aq.a("/bg/may1.img");
    }

    public final void a(bx bx2) {
        if (fu.C) {
            if (p.d.b <= this.l) {
                bx2.a(this.t);
                bx2.c(p.d.a, p.d.b, fu.X, fu.Y);
            }
            return;
        }
        int n2 = 0;
        n2 = 0;
        int n3 = 0;
        n3 = 0;
        switch (this.b) {
            case 1: {
                n2 = p.d.a / this.d;
                n3 = n2 + this.k + 1;
                if (n3 > this.f) {
                    n3 = this.f;
                }
                if (p.d.b <= this.m) {
                    bx2.a(this.t);
                    bx2.c(p.d.a, p.d.b, fu.X, this.m);
                }
                while (n2 < n3) {
                    if (p.d.b <= this.h + this.m) {
                        bx2.a(this.r[0], n2 * this.d, this.m, 0);
                    }
                    if (p.d.b <= this.i + this.h + this.m) {
                        bx2.a(this.r[1], n2 * this.d, this.h + this.m, 0);
                    }
                    if (p.d.b <= this.i + this.h + this.j + this.m) {
                        bx2.a(this.r[2], n2 * this.d, this.h + this.i + this.m, 0);
                    }
                    ++n2;
                }
                break;
            }
            case 2: {
                n2 = p.d.a / this.d;
                if (n2 < 0) {
                    n2 = 0;
                }
                if ((n3 = n2 + this.k + 1) > this.f) {
                    n3 = this.f;
                }
                if (p.d.b <= this.m) {
                    bx2.a(this.t);
                    bx2.c(p.d.a, p.d.b, fu.X, this.m);
                }
                while (n2 < n3) {
                    if (p.d.b <= this.h + this.m) {
                        bx2.a(this.r[0], n2 * this.d, this.m, 0);
                    }
                    if (p.d.b <= this.i + this.h + this.m) {
                        bx2.a(this.r[1], n2 * this.d, this.h + this.m, 0);
                    }
                    if (p.d.b <= this.i + this.h + this.j + this.m) {
                        bx2.a(this.r[2 + this.c[n2]], n2 * this.d, this.h + this.i + this.m, 0);
                    }
                    ++n2;
                }
                break;
            }
            case 3: {
                if (p.d.b <= this.m) {
                    bx2.a(this.t);
                    bx2.c(p.d.a, p.d.b, fu.X, this.m);
                }
                if ((n2 = p.d.a / this.e) < 0) {
                    n2 = 0;
                }
                if ((n3 = n2 + this.o + 1) > this.g) {
                    n3 = this.g;
                }
                while (n2 < n3) {
                    int n4 = 0;
                    while (n4 < this.p) {
                        bx2.a(this.r[1], n2 * this.e, this.m + this.h + n4 * this.i, 0);
                        ++n4;
                    }
                    ++n2;
                }
                n2 = p.d.a / this.d;
                if (n2 < 0) {
                    n2 = 0;
                }
                if ((n3 = n2 + this.k + 1) > this.f) {
                    n3 = this.f;
                }
                while (n2 < n3) {
                    if (p.d.b <= this.h + this.m) {
                        bx2.a(this.r[0], n2 * this.d, this.m, 0);
                    }
                    ++n2;
                }
                break;
            }
        }
        n2 = 0;
        while (n2 < this.q.length) {
            if (p.d.b - 10 <= this.q[n2].b) {
                bx2.a(this.s[this.q[n2].p], this.q[n2].a, this.q[n2].b, 6);
            }
            ++n2;
        }
    }

    public final void a() {
        if (fu.C) {
            return;
        }
        int n2 = 0;
        while (n2 < this.q.length) {
            this.q[n2].a += this.q[n2].i;
            if (this.q[n2].a < -80) {
                this.q[n2].a = fu.q.e * cs.l + ak.g(125);
                this.q[n2].b = this.n + ak.g(this.n);
                this.q[n2].i = -ak.c(1, 3);
                this.q[n2].p = ak.c(0, 2);
            }
            ++n2;
        }
    }
}

