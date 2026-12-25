/*
 * Decompiled with CFR 0.152.
 */
public class eb {
    int a;
    int b;
    int c;
    int d;
    int e;
    int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public int s;
    public int t;
    public static eb u;
    private int E;
    private int F;
    public int[] v = new int[3];
    public boolean w;
    public boolean x;
    private int G;
    public int y;
    public int z;
    public int A;
    public int B;
    public boolean C = true;
    public boolean D;

    public void a() {
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = 0;
        this.k = 0;
        this.l = 0;
        this.m = 0;
        this.n = 0;
        this.s = 0;
        this.t = 0;
        this.q = 0;
        this.r = 0;
    }

    public void a(n n2, int n3, int n4, int n5, int n6) {
        n2.a(n3, n4, n5, n6 - 1);
        n2.a(-n2.a(), -n2.b());
        n2.a(-this.i, -this.j);
    }

    public void a(n n2) {
        n2.a(this.o + 1, this.p + 1, this.q - 2, this.r - 2);
        n2.a(-n2.a(), -n2.b());
        n2.a(-this.i, -this.j);
    }

    public ec b() {
        if (this.C) {
            return this.e();
        }
        return this.f();
    }

    private ec e() {
        int n2;
        int n3;
        int n4 = this.o;
        int n5 = this.p;
        int n6 = this.q;
        int n7 = this.r;
        if (eq.Y) {
            if (!this.w && eq.a(n4, n5, n6, n7)) {
                for (n3 = 0; n3 < this.v.length; ++n3) {
                    this.v[0] = eq.aq;
                }
                this.F = eq.aq;
                this.w = true;
                this.y = -1;
                this.x = this.G != 0;
                this.G = 0;
            } else if (this.w) {
                ++this.E;
                if (this.E > 5 && this.F == eq.aq && !this.x) {
                    this.F = -1000;
                    if (this.B > 1) {
                        n3 = (this.h + eq.aq - n5) / this.z;
                        n2 = (this.g + eq.ap - n4) / this.z;
                        this.y = n3 * this.B + n2;
                    } else {
                        this.y = (this.h + eq.aq - n5) / this.z;
                    }
                }
                if ((n3 = eq.aq - this.v[0]) != 0 && this.y != -1) {
                    this.y = -1;
                }
                for (n2 = this.v.length - 1; n2 > 0; --n2) {
                    this.v[n2] = this.v[n2 - 1];
                }
                this.v[0] = eq.aq;
                this.h -= n3;
                if (this.h < 0) {
                    this.h = 0;
                }
                if (this.h > this.t) {
                    this.h = this.t;
                }
                if (this.j < 0 || this.j > this.t) {
                    n3 /= 2;
                }
                this.j -= n3;
            }
        }
        n3 = 0;
        if (eq.Z && this.w) {
            n2 = eq.aq - this.v[0];
            eq.Z = false;
            if (Math.abs(n2) < 20 && Math.abs(eq.aq - this.F) < 20 && !this.x) {
                this.G = 0;
                this.h = this.j;
                this.F = -1000;
                if (this.B > 1) {
                    int n8 = (this.h + eq.aq - n5) / this.z;
                    int n9 = (this.g + eq.ap - n4) / this.z;
                    this.y = n8 * this.B + n9;
                } else {
                    this.y = (this.h + eq.aq - n5) / this.z;
                }
                this.E = 0;
                n3 = 1;
            } else if (this.y != -1 && this.E > 5) {
                this.E = 0;
                n3 = 1;
            } else if (this.y == -1 && !this.x) {
                if (this.j < 0) {
                    this.h = 0;
                } else if (this.j > this.t) {
                    this.h = this.t;
                } else {
                    int n10 = eq.aq - this.v[0] + (this.v[0] - this.v[1]) + (this.v[1] - this.v[2]);
                    n10 = n10 > 10 ? 10 : (n10 < -10 ? -10 : 0);
                    this.G = -n10 * 100;
                }
            }
            this.w = false;
            this.E = 0;
            eq.Z = false;
        }
        ec ec2 = new ec();
        ec2.b = this.y;
        ec2.c = n3;
        ec2.a = this.w;
        return ec2;
    }

    private ec f() {
        int n2;
        int n3;
        int n4 = this.o;
        int n5 = this.p;
        int n6 = this.q;
        int n7 = this.r;
        if (eq.Y) {
            if (!this.w && eq.a(n4, n5, n6, n7)) {
                for (n3 = 0; n3 < this.v.length; ++n3) {
                    this.v[0] = eq.ap;
                }
                this.F = eq.ap;
                this.w = true;
                this.y = -1;
                this.x = this.G != 0;
                this.G = 0;
            } else if (this.w) {
                ++this.E;
                if (this.E > 5 && this.F == eq.ap && !this.x) {
                    this.F = -1000;
                    this.y = (this.g + eq.ap - n4) / this.z;
                }
                if ((n3 = eq.ap - this.v[0]) != 0 && this.y != -1) {
                    this.y = -1;
                }
                for (n2 = this.v.length - 1; n2 > 0; --n2) {
                    this.v[n2] = this.v[n2 - 1];
                }
                this.v[0] = eq.ap;
                this.g -= n3;
                if (this.g < 0) {
                    this.g = 0;
                }
                if (this.g > this.s) {
                    this.g = this.s;
                }
                if (this.i < 0 || this.i > this.s) {
                    n3 /= 2;
                }
                this.i -= n3;
            }
        }
        n3 = 0;
        if (eq.Z && this.w) {
            n2 = eq.ap - this.v[0];
            eq.Z = false;
            if (Math.abs(n2) < 20 && Math.abs(eq.ap - this.F) < 20 && !this.x) {
                this.G = 0;
                this.g = this.i;
                this.F = -1000;
                this.y = (this.g + eq.ap - n4) / this.z;
                this.E = 0;
                n3 = 1;
            } else if (this.y != -1 && this.E > 5) {
                this.E = 0;
                n3 = 1;
            } else if (this.y == -1 && !this.x) {
                if (this.i < 0) {
                    this.g = 0;
                } else if (this.i > this.s) {
                    this.g = this.s;
                } else {
                    int n8 = eq.ap - this.v[0] + (this.v[0] - this.v[1]) + (this.v[1] - this.v[2]);
                    n8 = n8 > 10 ? 10 : (n8 < -10 ? -10 : 0);
                    this.G = -n8 * 100;
                }
            }
            this.w = false;
            this.E = 0;
            eq.Z = false;
        }
        ec ec2 = new ec();
        ec2.b = this.y;
        ec2.c = n3;
        ec2.a = this.w;
        return ec2;
    }

    public void c() {
        int n2 = this.o;
        int n3 = this.p;
        int n4 = this.q;
        int n5 = this.r;
        if (eq.a(n2, n3, n4, n5) && eq.I && !this.D) {
            this.D = true;
        }
        if (this.G != 0 && !this.w) {
            if (this.C) {
                this.h += this.G / 100;
                if (this.h < 0) {
                    this.h = 0;
                } else if (this.h > this.t) {
                    this.h = this.t;
                } else {
                    this.j = this.h;
                }
            } else {
                this.g += this.G / 100;
                if (this.g < 0) {
                    this.g = 0;
                } else if (this.g > this.s) {
                    this.g = this.s;
                } else {
                    this.i = this.g;
                }
            }
            this.G = this.G * 9 / 10;
            if (this.G < 100 && this.G > -100) {
                this.G = 0;
            }
        }
        if (this.i != this.g && !this.w) {
            this.k = this.g - this.i << 2;
            this.m += this.k;
            this.i += this.m >> 4;
            this.m &= 0xF;
        }
        if (this.j != this.h && !this.w) {
            this.l = this.h - this.j << 2;
            this.n += this.l;
            this.j += this.n >> 4;
            this.n &= 0xF;
        }
    }

    public void a(int n2, int n3, int n4, int n5, int n6, int n7, boolean bl2, int n8) {
        this.o = n4;
        this.p = n5;
        this.z = n3;
        this.A = n2;
        this.q = n6;
        this.r = n7;
        this.C = bl2;
        this.B = n8;
        if (bl2) {
            this.t = n2 * n3 - n7;
        } else {
            this.s = n2 * n3 - n6;
        }
        if (this.t < 0) {
            this.t = 0;
        }
        if (this.s < 0) {
            this.s = 0;
        }
    }

    public void a(int n2) {
        if (this.C) {
            this.h = n2 -= (this.r - this.z * 2) / 2;
            if (this.h < 0) {
                this.h = 0;
            }
            if (this.h > this.t) {
                this.h = this.t;
            }
        } else {
            this.g = n2 -= (this.q - this.z) / 2;
            if (this.g < 0) {
                this.g = 0;
            }
            if (this.g > this.s) {
                this.g = this.s;
            }
        }
    }

    public void b(int n2) {
        if (n2 > 0) {
            this.h += this.z;
        } else if (n2 < 0) {
            this.h -= 20;
        }
        if (this.h < 0) {
            this.h = 0;
        }
        if (this.h > this.t) {
            this.h = this.t;
        }
    }

    public static eb d() {
        if (u == null) {
            u = new eb();
        }
        return u;
    }

    public void a(int n2, int n3, int n4, int n5) {
        this.a = n2;
        this.b = n3;
        this.c = n4;
        this.d = n5;
        this.f = n4 - dw.aa;
    }

    public void b(n n2) {
        n2.a(this.d);
        n2.c(this.a - 2, this.b - 1, 3, 1, true);
        n2.c(this.a - 3, this.b, 1, this.c - 1, true);
        n2.c(this.a + 1, this.b, 1, this.c - 1, true);
        n2.c(this.a - 2, this.b + this.c - 1, 3, 1, true);
        n2.c(this.a - 2, this.b + this.e, 3, dw.aa, true);
    }

    public void a(int n2, int n3) {
        this.e = n2 * this.f / n3;
    }
}

