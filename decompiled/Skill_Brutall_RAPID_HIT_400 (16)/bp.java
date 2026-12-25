/*
 * Decompiled with CFR 0.152.
 */
public final class bp {
    public int a;
    public int b;
    public int c;
    public int d;
    private int h;
    public int e;
    public int f;
    public int g;
    private int i;
    private int j;
    private int[] k = new int[3];
    private boolean l;
    private boolean m;
    private int n;
    private int o;
    private int p;

    public bp(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        this.c = n2;
        this.d = n3;
        this.a = n4;
        this.b = n5;
        this.g = n8;
    }

    public final void a() {
        int n2;
        int n3;
        if (fu.R) {
            if (!this.l && fu.a(this.c, this.d, this.a, this.b)) {
                n3 = 0;
                while (n3 < this.k.length) {
                    this.k[0] = fu.ag;
                    ++n3;
                }
                this.j = fu.ag;
                this.l = true;
                this.m = this.n != 0;
                this.n = 0;
            } else if (this.l) {
                ++this.i;
                if (this.i > 5 && this.j == fu.ag && !this.m) {
                    this.j = -1000;
                }
                if ((n3 = fu.ag - this.k[0]) != 0 && this.h != -1) {
                    this.h = -1;
                }
                n2 = this.k.length - 1;
                while (n2 > 0) {
                    this.k[n2] = this.k[n2 - 1];
                    --n2;
                }
                this.k[0] = fu.ag;
                this.e -= n3;
                if (this.e < 0) {
                    this.e = 0;
                }
                if (this.e > this.g) {
                    this.e = this.g;
                }
                if (this.f < 0 || this.f > this.g) {
                    n3 /= 2;
                }
                this.f -= n3;
            }
        }
        if (fu.V && this.l) {
            n3 = fu.ag - this.k[0];
            fu.V = false;
            if (ak.e(n3) < 20 && ak.e(fu.ag - this.j) < 20 && !this.m && fu.T) {
                this.n = 0;
                this.e = this.f;
                this.j = -1000;
                this.i = 0;
            } else if (this.h != -1 && this.i > 5) {
                this.i = 0;
            } else if (this.h == -1 && !this.m) {
                if (this.f < 0) {
                    this.e = 0;
                } else if (this.f > this.g) {
                    this.e = this.g;
                } else {
                    n2 = fu.ag - this.k[0] + (this.k[0] - this.k[1]) + (this.k[1] - this.k[2]);
                    n2 = n2 > 10 ? 10 : (n2 < -10 ? -10 : 0);
                    this.n = -n2 * 100;
                }
            }
            this.l = false;
            this.i = 0;
            fu.V = false;
        }
    }

    public final void b() {
        int n2;
        int n3;
        if (fu.R) {
            if (!this.l && fu.a(this.c, this.d, this.a, this.b)) {
                n3 = 0;
                while (n3 < this.k.length) {
                    this.k[0] = fu.af;
                    ++n3;
                }
                this.j = fu.af;
                this.l = true;
                this.m = this.n != 0;
                this.n = 0;
            } else if (this.l) {
                ++this.i;
                if (this.i > 5 && this.j == fu.af && !this.m) {
                    this.j = -1000;
                }
                if ((n3 = fu.af - this.k[0]) != 0 && this.h != -1) {
                    this.h = -1;
                }
                n2 = this.k.length - 1;
                while (n2 > 0) {
                    this.k[n2] = this.k[n2 - 1];
                    --n2;
                }
                this.k[0] = fu.af;
                this.e -= n3;
                if (this.e < 0) {
                    this.e = 0;
                }
                if (this.e > this.g) {
                    this.e = this.g;
                }
                if (this.f < 0 || this.f > this.g) {
                    n3 /= 2;
                }
                this.f -= n3;
            }
        }
        if (fu.V && this.l) {
            n3 = fu.af - this.k[0];
            fu.V = false;
            if (ak.e(n3) < 20 && ak.e(fu.af - this.j) < 20 && !this.m && fu.T) {
                this.n = 0;
                this.e = this.f;
                this.j = -1000;
                this.i = 0;
            } else if (this.h != -1 && this.i > 5) {
                this.i = 0;
            } else if (this.h == -1 && !this.m) {
                if (this.f < 0) {
                    this.e = 0;
                } else if (this.f > this.g) {
                    this.e = this.g;
                } else {
                    n2 = fu.af - this.k[0] + (this.k[0] - this.k[1]) + (this.k[1] - this.k[2]);
                    n2 = n2 > 10 ? 10 : (n2 < -10 ? -10 : 0);
                    this.n = -n2 * 100;
                }
            }
            this.l = false;
            this.i = 0;
            fu.V = false;
        }
    }

    public final void c() {
        if (this.n != 0 && !this.l) {
            this.e += this.n / 100;
            if (this.e < 0) {
                this.e = 0;
            } else if (this.e > this.g) {
                this.e = this.g;
            } else {
                this.f = this.e;
            }
            this.n = this.n * 9 / 10;
            if (this.n < 100 && this.n > -100) {
                this.n = 0;
            }
        }
        if (this.f != this.e && !this.l) {
            this.o = this.e - this.f << 2;
            this.p += this.o;
            this.f += this.p >> 4;
            this.p &= 0xF;
        }
    }
}

