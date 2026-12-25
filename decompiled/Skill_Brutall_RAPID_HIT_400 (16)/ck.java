/*
 * Decompiled with CFR 0.152.
 */
public final class ck
extends p {
    private int g;
    private int h;
    private int i;
    private int j = 0;
    private int k;
    private int l;
    private int m;
    private int[][] n = new int[][]{{222, 263}, {266, 213}, {266, 213}, {238, 205}, {225, 197}, {201, 195}, {201, 195}, {329, 182}, {317, 161}, {305, 151}, {305, 151}, {362, 189}, {387, 195}, {415, 191}, {415, 191}, {372, 165}, {386, 148}, {390, 134}, {345, 161}};
    public static String[] a = null;
    public static ce b;
    private aw o = new aw();
    private int p;
    private int q;
    private int r;
    private int s;
    private boolean t;

    public final void a(p p2) {
        fu.a(df.fK);
    }

    public final void c() {
        ck ck2 = p2;
        p p2 = fu.a;
        p2 = ck2;
        fu.a(df.fK);
    }

    public ck() {
        this.g = (fu.X - 480) / 2;
        this.h = (fu.Y - 320) / 2;
        if (this.g < 0) {
            this.g = 0;
        }
        if (this.h < 0) {
            this.h = 0;
        }
        this.o.a(480 - fu.X, 320 - fu.Y, 0, 0);
        this.k = this.n[1][0];
        this.l = this.n[1][1];
        this.o.a = this.k - fu.Z;
        this.o.b = this.l - fu.aa;
        if (this.o.a < 0) {
            this.o.a = 0;
        }
        if (this.o.a > this.o.e) {
            this.o.a = this.o.e;
        }
        if (this.o.b < 0) {
            this.o.b = 0;
        }
        if (this.o.b > this.o.f) {
            this.o.b = this.o.f;
        }
        this.o.c = this.o.a;
        this.o.d = this.o.b;
        bt bt2 = new bt(df.aa, -1);
        if (!fu.B) {
            this.Y = new bt(df.Z, 0);
        } else {
            bt2.a(cf.q.a / 2, fu.Y - cf.q.b / 2, cf.q, bt2.a);
        }
        this.Z = bt2;
    }

    public final void b(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (this.c == fu.v) {
                    this.c.a(this.c.c);
                    break;
                }
                this.c.c();
            }
        }
        super.b(n2, n3);
    }

    public final void a(int n2, int n3) {
        super.a(n2, n3);
    }

    public final void a(bx bx2) {
        bx2.a(-11181978);
        bx2.c(0, 0, fu.X, fu.Y);
        bx2.a(-this.o.a, -this.o.b);
        bx2.a(null, this.g, this.h, 0);
        if (this.j == -1 && (!fu.B || fu.R || fu.U)) {
            o.c.a(bx2, a[this.m], this.o.a + fu.X - 5, this.o.b + 4, 1, false);
            o.f.a(bx2, a[this.m], this.o.a + fu.X - 4, this.o.b + 5, 1, false);
        }
        b.b(fu.aj / 2 % ck.b.c, this.g - 1, this.h - 1, 0, 3, bx2);
        if (!fu.B) {
            bx2.a(cg.ak, this.g + this.k, this.h + this.l - this.i, 33);
        }
        if (!fu.p.a && fu.s == null) {
            if (fu.B) {
                super.a(bx2);
                return;
            }
            this.d(bx2);
        }
    }

    public final void a() {
        ck ck2 = this;
        if (fu.am[4] || fu.am[24]) {
            ck2.k = ck2.k > 10 ? (ck2.k -= 5) : 5;
            ck2.j = 3;
            if (ck2.o.e > 0) {
                ck2.o.c -= 5;
            }
        } else if (fu.am[6] || fu.am[26]) {
            ck2.k = ck2.k < 470 ? (ck2.k += 5) : 475;
            ck2.j = 3;
            if (ck2.o.e > 0) {
                ck2.o.c += 5;
            }
        } else if (fu.am[2] || fu.am[22]) {
            ck2.l = ck2.l > 10 ? (ck2.l -= 5) : 5;
            ck2.j = 3;
            if (ck2.o.f > 0) {
                ck2.o.d -= 5;
            }
        } else if (fu.am[8] || fu.am[28]) {
            ck2.l = ck2.l < 315 ? (ck2.l += 5) : 320;
            ck2.j = 3;
            if (ck2.o.f > 0) {
                ck2.o.d += 5;
            }
        }
        super.d();
        if (this.j > 0) {
            --this.j;
            if (this.j == 1) {
                int n2 = 0;
                while (n2 < this.n.length) {
                    if (ak.e(this.n[n2][0] - this.k) <= 6 && ak.e(this.n[n2][1] - this.l) <= 6) {
                        this.k = this.n[n2][0];
                        this.l = this.n[n2][1];
                        this.m = n2;
                        this.j = -1;
                        break;
                    }
                    ++n2;
                }
            }
        }
        this.i = this.j < 0 ? fu.aj % 4 : 0;
        this.o.a();
    }

    public final void e() {
        super.e();
        if (fu.U) {
            if (!this.t) {
                this.p = fu.af;
                this.q = fu.ag;
                this.r = this.o.a;
                this.s = this.o.b;
                this.t = true;
            } else {
                this.o.a = this.r - (fu.af - this.p);
                this.o.b = this.s - (fu.ag - this.q);
                if (this.o.a < 0) {
                    this.o.a = 0;
                }
                if (this.o.a > this.o.e) {
                    this.o.a = this.o.e;
                }
                if (this.o.b < 0) {
                    this.o.b = 0;
                }
                if (this.o.b > this.o.f) {
                    this.o.b = this.o.f;
                }
                this.o.c = this.o.a;
                this.o.d = this.o.b;
            }
        }
        if (fu.S || !fu.U) {
            this.t = false;
            this.p = 0;
            this.q = 0;
        }
        if (fu.R || fu.U) {
            this.k = fu.af + this.o.a - this.g;
            this.l = fu.ag + this.o.b - this.h;
        }
        int n2 = 0;
        while (n2 < this.n.length) {
            if (ak.e(this.n[n2][0] - this.k) <= 8 && ak.e(this.n[n2][1] - this.l) <= 8) {
                this.m = n2;
                this.j = -1;
                return;
            }
            ++n2;
        }
        this.j = 3;
    }
}

