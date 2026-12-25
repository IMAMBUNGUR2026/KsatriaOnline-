/*
 * Decompiled with CFR 0.152.
 */
public final class ga {
    int a;
    int b;
    int c;
    int d;
    int e;
    int f;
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
    private int q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    private int[] w = new int[3];
    private boolean x;
    private boolean y;
    private int z;
    private int A;
    private int B;
    private int C;
    private boolean D = true;
    private boolean E;

    public final void a(bx bx2, int n2, int n3, int n4, int n5) {
        bx2.d(n2, n3, n4, n5 - 1);
        bx2.a(-bx2.a(), -bx2.b());
        bx2.a(-this.i, -this.j);
    }

    public final cq a() {
        if (this.D) {
            int n2 = this.o;
            int n3 = this.p;
            int n4 = this.q;
            int n5 = this.r;
            if (fu.R) {
                if (!this.x && fu.a(n2, n3, n4, n5)) {
                    n4 = 0;
                    while (n4 < this.w.length) {
                        this.w[0] = fu.ag;
                        ++n4;
                    }
                    this.v = fu.ag;
                    this.x = true;
                    this.A = -1;
                    this.y = this.z != 0;
                    this.z = 0;
                } else if (this.x) {
                    ++this.u;
                    if (this.u > 5 && this.v == fu.ag && !this.y) {
                        this.v = -1000;
                        if (this.C > 1) {
                            n4 = (this.h + fu.ag - n3) / this.B;
                            n5 = (this.g + fu.af - n2) / this.B;
                            this.A = n4 * this.C + n5;
                        } else {
                            this.A = (this.h + fu.ag - n3) / this.B;
                        }
                    }
                    if ((n4 = fu.ag - this.w[0]) != 0 && this.A != -1) {
                        this.A = -1;
                    }
                    n5 = this.w.length - 1;
                    while (n5 > 0) {
                        this.w[n5] = this.w[n5 - 1];
                        --n5;
                    }
                    this.w[0] = fu.ag;
                    this.h -= n4;
                    if (this.h < 0) {
                        this.h = 0;
                    }
                    if (this.h > this.t) {
                        this.h = this.t;
                    }
                    if (this.j < 0 || this.j > this.t) {
                        n4 /= 2;
                    }
                    this.j -= n4;
                }
            }
            n4 = 0;
            if (fu.S && this.x) {
                n5 = fu.ag - this.w[0];
                fu.S = false;
                if (Math.abs(n5) < 20 && Math.abs(fu.ag - this.v) < 20 && !this.y) {
                    this.z = 0;
                    this.h = this.j;
                    this.v = -1000;
                    if (this.C > 1) {
                        n3 = (this.h + fu.ag - n3) / this.B;
                        n2 = (this.g + fu.af - n2) / this.B;
                        this.A = n3 * this.C + n2;
                    } else {
                        this.A = (this.h + fu.ag - n3) / this.B;
                    }
                    this.u = 0;
                    n4 = 1;
                } else if (this.A != -1 && this.u > 5) {
                    this.u = 0;
                    n4 = 1;
                } else if (this.A == -1 && !this.y) {
                    if (this.j < 0) {
                        this.h = 0;
                    } else if (this.j > this.t) {
                        this.h = this.t;
                    } else {
                        n3 = fu.ag - this.w[0] + (this.w[0] - this.w[1]) + (this.w[1] - this.w[2]);
                        n3 = n3 > 10 ? 10 : (n3 < -10 ? -10 : 0);
                        this.z = -n3 * 100;
                    }
                }
                this.x = false;
                this.u = 0;
                fu.S = false;
            }
            cq cq2 = new cq();
            new cq().b = n4;
            cq2.a = this.x;
            return cq2;
        }
        int n6 = this.o;
        int n7 = this.p;
        int n8 = this.q;
        int n9 = this.r;
        if (fu.R) {
            if (!this.x && fu.a(n6, n7, n8, n9)) {
                n8 = 0;
                while (n8 < this.w.length) {
                    this.w[0] = fu.af;
                    ++n8;
                }
                this.v = fu.af;
                this.x = true;
                this.A = -1;
                this.y = this.z != 0;
                this.z = 0;
            } else if (this.x) {
                ++this.u;
                if (this.u > 5 && this.v == fu.af && !this.y) {
                    this.v = -1000;
                    this.A = (this.g + fu.af - n6) / this.B;
                }
                if ((n8 = fu.af - this.w[0]) != 0 && this.A != -1) {
                    this.A = -1;
                }
                n9 = this.w.length - 1;
                while (n9 > 0) {
                    this.w[n9] = this.w[n9 - 1];
                    --n9;
                }
                this.w[0] = fu.af;
                this.g -= n8;
                if (this.g < 0) {
                    this.g = 0;
                }
                if (this.g > this.s) {
                    this.g = this.s;
                }
                if (this.i < 0 || this.i > this.s) {
                    n8 /= 2;
                }
                this.i -= n8;
            }
        }
        n8 = 0;
        if (fu.S && this.x) {
            n9 = fu.af - this.w[0];
            fu.S = false;
            if (Math.abs(n9) < 20 && Math.abs(fu.af - this.v) < 20 && !this.y) {
                this.z = 0;
                this.g = this.i;
                this.v = -1000;
                this.A = (this.g + fu.af - n6) / this.B;
                this.u = 0;
                n8 = 1;
            } else if (this.A != -1 && this.u > 5) {
                this.u = 0;
                n8 = 1;
            } else if (this.A == -1 && !this.y) {
                if (this.i < 0) {
                    this.g = 0;
                } else if (this.i > this.s) {
                    this.g = this.s;
                } else {
                    n7 = fu.af - this.w[0] + (this.w[0] - this.w[1]) + (this.w[1] - this.w[2]);
                    n7 = n7 > 10 ? 10 : (n7 < -10 ? -10 : 0);
                    this.z = -n7 * 100;
                }
            }
            this.x = false;
            this.u = 0;
            fu.S = false;
        }
        cq cq3 = new cq();
        new cq().b = n8;
        cq3.a = this.x;
        return cq3;
    }

    public final void b() {
        int n2 = this.o;
        int n3 = this.p;
        int n4 = this.q;
        int n5 = this.r;
        if (fu.a(n2, n3, n4, n5) && fu.B && !this.E) {
            this.E = true;
        }
        if (this.z != 0 && !this.x) {
            if (this.D) {
                this.h += this.z / 100;
                if (this.h < 0) {
                    this.h = 0;
                } else if (this.h > this.t) {
                    this.h = this.t;
                } else {
                    this.j = this.h;
                }
            } else {
                this.g += this.z / 100;
                if (this.g < 0) {
                    this.g = 0;
                } else if (this.g > this.s) {
                    this.g = this.s;
                } else {
                    this.i = this.g;
                }
            }
            this.z = this.z * 9 / 10;
            if (this.z < 100 && this.z > -100) {
                this.z = 0;
            }
        }
        if (this.i != this.g && !this.x) {
            this.k = this.g - this.i << 2;
            this.m += this.k;
            this.i += this.m >> 4;
            this.m &= 0xF;
        }
        if (this.j != this.h && !this.x) {
            this.l = this.h - this.j << 2;
            this.n += this.l;
            this.j += this.n >> 4;
            this.n &= 0xF;
        }
    }

    public final void a(int n2, int n3, int n4, int n5, int n6, int n7, boolean bl2, int n8) {
        this.o = n4;
        this.p = n5;
        this.B = n3;
        this.q = n6;
        this.r = n7;
        this.D = true;
        this.C = 1;
        this.t = n2 * n3 - n7;
        if (this.t < 0) {
            this.t = 0;
        }
        if (this.s < 0) {
            this.s = 0;
        }
    }
}

