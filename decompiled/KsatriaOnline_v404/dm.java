/*
 * Decompiled with CFR 0.152.
 */
public class dm
extends de {
    int a;
    int b;
    int c;
    int d = 0;
    public static byte e = (byte)5;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    int[][] k = new int[][]{{222, 263}, {266, 213}, {266, 213}, {238, 205}, {225, 197}, {201, 195}, {201, 195}, {329, 182}, {317, 161}, {305, 151}, {305, 151}, {362, 189}, {387, 195}, {415, 191}, {415, 191}, {372, 165}, {386, 148}, {390, 134}, {345, 161}};
    public static String[] l = null;
    public static fd m;
    fv n = new fv();
    int o;
    int p;
    int q;
    int r;
    boolean s;

    public void a(de de2) {
        eq.a(fq.gL);
    }

    public void a() {
        this.a(eq.b);
    }

    public dm() {
        this.a = (eq.ae - 480) / 2;
        this.b = (eq.af - 320) / 2;
        if (this.a < 0) {
            this.a = 0;
        }
        if (this.b < 0) {
            this.b = 0;
        }
        this.n.a(480 - eq.ae, 320 - eq.af, 0, 0);
        this.f = this.k[1][0];
        this.g = this.k[1][1];
        this.n.b = this.f - eq.ag;
        this.n.c = this.g - eq.ah;
        if (this.n.b < 0) {
            this.n.b = 0;
        }
        if (this.n.b > this.n.f) {
            this.n.b = this.n.f;
        }
        if (this.n.c < 0) {
            this.n.c = 0;
        }
        if (this.n.c > this.n.g) {
            this.n.c = this.n.g;
        }
        this.n.d = this.n.b;
        this.n.e = this.n.c;
        en en2 = new en(fq.ac, -1);
        if (!eq.I) {
            this.gS = new en(fq.ab, 0);
        } else {
            en2.a(dg.J.a / 2, eq.af - dg.J.b / 2, dg.J, en2.a);
        }
        this.gT = en2;
    }

    public void a(int n2) {
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (this.aV == eq.B) {
                    this.aV.a(this.aV.aV);
                    break;
                }
                this.aV.a();
                break;
            }
        }
        super.b(n2, n3);
    }

    public void a(int n2, int n3) {
        switch (n2) {
            default: 
        }
        super.a(n2, n3);
    }

    public void b(n n2) {
        n2.a(-11181978);
        n2.c(0, 0, eq.ae, eq.af, false);
        n2.a(-this.n.b, -this.n.c);
        n2.a(ey.he, this.a, this.b, 0, false);
        if (this.d == -1 && (!eq.I || eq.Y || eq.ab)) {
            m.p.a(n2, l[this.h], this.n.b + eq.ae - 5, this.n.c + 4, 1, false);
            m.s.a(n2, l[this.h], this.n.b + eq.ae - 4, this.n.c + 5, 1, false);
        }
        m.b(eq.at / 2 % dm.m.c, this.a + this.i - 1, this.b + this.j - 1, 0, 3, n2);
        if (!eq.I) {
            n2.a(ey.hf, this.a + this.f, this.b + this.g - this.c, 33, false);
        }
        if (!eq.t.a && eq.x == null) {
            if (eq.I) {
                super.b(n2);
            } else {
                this.l(n2);
            }
        }
    }

    public void h() {
        this.b();
        if (this.d > 0) {
            --this.d;
            if (this.d == 1) {
                for (int i2 = 0; i2 < this.k.length; ++i2) {
                    if (ez.f(this.k[i2][0] - this.f) > 6 || ez.f(this.k[i2][1] - this.g) > 6) continue;
                    this.f = this.k[i2][0];
                    this.g = this.k[i2][1];
                    this.h = i2;
                    this.d = -1;
                    break;
                }
            }
        }
        this.c = this.d < 0 ? eq.at % 4 : 0;
        this.n.a();
    }

    public void b() {
        if (eq.ax[4] || eq.ax[24]) {
            this.f = this.f > 10 ? (this.f -= 5) : 5;
            this.d = 3;
            if (this.n.f > 0) {
                this.n.d -= 5;
            }
        } else if (eq.ax[6] || eq.ax[26]) {
            this.f = this.f < 470 ? (this.f += 5) : 475;
            this.d = 3;
            if (this.n.f > 0) {
                this.n.d += 5;
            }
        } else if (eq.ax[2] || eq.ax[22]) {
            this.g = this.g > 10 ? (this.g -= 5) : 5;
            this.d = 3;
            if (this.n.g > 0) {
                this.n.e -= 5;
            }
        } else if (eq.ax[8] || eq.ax[28]) {
            this.g = this.g < 315 ? (this.g += 5) : 320;
            this.d = 3;
            if (this.n.g > 0) {
                this.n.e += 5;
            }
        }
        super.a_();
    }

    public void b_() {
        super.b_();
        if (eq.ab) {
            if (!this.s) {
                this.o = eq.ap;
                this.p = eq.aq;
                this.q = this.n.b;
                this.r = this.n.c;
                this.s = true;
            } else {
                this.n.b = this.q - (eq.ap - this.o);
                this.n.c = this.r - (eq.aq - this.p);
                if (this.n.b < 0) {
                    this.n.b = 0;
                }
                if (this.n.b > this.n.f) {
                    this.n.b = this.n.f;
                }
                if (this.n.c < 0) {
                    this.n.c = 0;
                }
                if (this.n.c > this.n.g) {
                    this.n.c = this.n.g;
                }
                this.n.d = this.n.b;
                this.n.e = this.n.c;
            }
        }
        if (eq.Z || !eq.ab) {
            this.s = false;
            this.o = 0;
            this.p = 0;
        }
        if (eq.Y || eq.ab) {
            this.f = eq.ap + this.n.b - this.a;
            this.g = eq.aq + this.n.c - this.b;
        }
        for (int i2 = 0; i2 < this.k.length; ++i2) {
            if (ez.f(this.k[i2][0] - this.f) > 8 || ez.f(this.k[i2][1] - this.g) > 8) continue;
            this.h = i2;
            this.d = -1;
            return;
        }
        this.d = 3;
    }
}

