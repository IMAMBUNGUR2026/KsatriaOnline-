/*
 * Decompiled with CFR 0.152.
 */
public class gh
extends de {
    int a;
    int b;
    int c;
    int d;
    int e;
    int f;
    int g;
    fv h = new fv();
    en i;
    public p j;
    byte k = (byte)-1;
    boolean l = true;

    public static gh b() {
        if (eq.q == null) {
            eq.q = new gh();
        }
        return eq.q;
    }

    public void a() {
        this.l = true;
        this.aV = eq.e;
        this.f();
        super.a();
        if (this.a == this.c && this.b == this.d) {
            this.l = false;
        }
    }

    public void f() {
        this.i = new en(fq.al, -1, this);
        this.a = eq.v.a;
        this.b = eq.v.b;
        this.c = eq.u.o;
        this.d = eq.u.p;
        if (this.c > eq.ae - eq.ai) {
            this.c = eq.ae - eq.ai;
        }
        if (this.d > eq.af - eq.ai) {
            this.d = eq.af - eq.ai;
        }
        this.e = (this.c - this.a) / 5;
        this.f = (this.d - this.b) / 5;
        if (eq.I) {
            this.g = 3;
            this.j = gg.a(this.g);
        } else {
            this.g = gg.c;
            this.j = gg.e;
        }
        this.k = (byte)-1;
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (!this.l) {
                    this.k = (byte)2;
                    return;
                }
                if (this.k != 0) break;
                this.k = 1;
            }
        }
    }

    public void b(n n2) {
        Object object;
        int n3;
        this.aV.b(n2);
        if (cx.t.i(eq.u.m)) {
            eq.a(n2);
            n2.e(0, 0, eq.ae, eq.af, 0, 60, false);
        }
        if (eq.I) {
            n2.a(eq.ae - this.a * this.g, 0);
        } else {
            n2.a(eq.ae - this.a * this.g - 3, eq.af - 23 - this.b * this.g);
        }
        n2.a(-9164782);
        n2.c(-3, -3, this.a * this.g + 6, this.b * this.g + 6, false);
        n2.a(-470164);
        n2.c(-2, -2, this.a * this.g + 4, this.b * this.g + 4, false);
        n2.a(-12052464);
        n2.c(-1, -1, this.a * this.g + 2, this.b * this.g + 2, false);
        n2.a(0, 0, this.a * this.g, this.b * this.g);
        if (this.j != null) {
            n2.a(this.j, 0, 0, 0, false);
        }
        if (gd.N == 2) {
            for (n3 = 0; n3 < cx.k.a(); ++n3) {
                object = (bi)cx.k.a(n3);
                if (((bi)object).cQ != 1) continue;
                ey.hy.b(11, ((bi)object).bg / gd.C * this.g, ((bi)object).bh / gd.C * this.g, 0, 3, n2);
            }
        }
        for (n3 = 0; n3 < gg.f.a(); ++n3) {
            object = (by)gg.f.a(n3);
            ey.hy.b(((by)object).d + 4, ((by)object).b / gd.C * this.g, ((by)object).c / gd.C * this.g, 0, 3, n2);
        }
        ey.hy.b(cx.g.db == 4 ? 9 : cx.g.dc, cx.g.bg / gd.C * this.g, cx.g.bh / gd.C * this.g, 0, 3, n2);
        n2.a(-16776961);
        if (cl.S != null) {
            for (n3 = 0; n3 < cl.S.b.a(); ++n3) {
                object = (cb)cl.S.b.a(n3);
                if (((cb)object).b.compareTo(cx.g.cX) == 0 || ((cb)object).d != eq.u.m) continue;
                ey.hy.b(10, ((cb)object).e / gd.C * this.g, ((cb)object).f / gd.C * this.g, 0, 3, n2);
            }
        }
        if (gg.g != null && gg.g.r == eq.u.m) {
            n3 = gg.g.c;
            int n4 = gg.g.d;
            if (n3 < this.h.b + 3) {
                n3 = this.h.b + 3;
            }
            if (n3 > this.h.b + this.a * this.g - 3) {
                n3 = this.h.b + this.a * this.g - 3;
            }
            if (n4 < this.h.c + 3) {
                n4 = this.h.c + 3;
            }
            if (n4 > this.h.c + this.b * this.g - 3) {
                n4 = this.h.c + this.b * this.g - 3;
            }
            dm.m.b(eq.at / 2 % dm.m.c, n3, n4, 0, 3, n2);
        }
        n2.c();
        eq.a(n2);
        if (cx.t.i(eq.u.m)) {
            cx.t.a(n2, 10, 40, 20, 20);
        }
        cx.t.c(n2, eq.ae, 0);
    }

    public void h() {
        if (this.k == 2) {
            this.j = null;
            this.aV.a();
        } else if (this.k == 1) {
            if (this.a > eq.v.a) {
                this.a -= this.e * 2;
                if (this.a <= eq.v.a) {
                    this.a = eq.v.a;
                    this.k = (byte)2;
                }
            }
            if (this.b > eq.v.b) {
                this.b -= this.f * 2;
                if (this.b <= eq.v.b) {
                    this.b = eq.v.b;
                    this.k = (byte)2;
                }
            }
        } else {
            if (this.a < this.c) {
                this.a += this.e;
                if (this.a >= this.c) {
                    this.a = this.c;
                    this.k = 0;
                }
            }
            if (this.b < this.d) {
                this.b += this.f;
                if (this.b >= this.d) {
                    this.b = this.d;
                    this.k = 0;
                }
            }
        }
        this.aV.h();
        for (int i2 = 0; i2 < eq.ax.length; ++i2) {
            if (!eq.ax[i2]) continue;
            this.i.a();
            eq.g(i2);
            break;
        }
    }

    public void b_() {
        if (eq.Y) {
            this.i.a();
        }
    }
}

