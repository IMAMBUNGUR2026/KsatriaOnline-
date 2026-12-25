/*
 * Decompiled with CFR 0.152.
 */
public class dj
extends de {
    String[] a;
    int b;
    int c;
    int d = 0;
    int e;
    ea f = new ea();
    public static int[] g = null;
    private en h;

    public static void b() {
        g = !eq.L && !a.a ? new int[]{0, 0, 0} : new int[]{0, 0};
    }

    public void f() {
        if (this.h == null) {
            this.h = new en(fq.af, -1, this);
            this.h.a = fq.af;
            this.h.a(eq.ag, eq.af - en.x, null, this.h.a);
            this.gU = this.h;
        }
    }

    public void g() {
        this.f();
        if (this.d >= g.length) {
            eq.e.a();
            eq.ao = eq.ah;
            this.d = 0;
            if (bk.i != null) {
                for (int i2 = 0; i2 < bk.i.a(); ++i2) {
                    bk bk2 = (bk)bk.i.a(i2);
                    bk2.a();
                    cx.g.dc = 1;
                }
            }
            return;
        }
        int n2 = 220;
        if (n2 > eq.ae) {
            n2 = eq.ae - 10;
        }
        if (g[this.d] == 0) {
            this.a = m.s.b(fq.hw[this.d], n2);
            this.b = 180 + this.a.length * eq.aj;
            this.e = 1;
            if (this.a.length < 4) {
                this.e = 2;
            }
        } else {
            this.f.a(fq.hw[this.d], 0, eq.ag - n2 / 2, eq.ah, 220, m.s);
        }
        ++this.d;
    }

    public void b(n n2) {
        n2.a(0);
        n2.c(0, 0, eq.ae, eq.af, false);
        n2.a(0, eq.ah - 90, eq.ae, 180);
        if (this.a != null) {
            for (int i2 = 0; i2 < this.a.length; ++i2) {
                m.s.a(n2, this.a[i2], eq.ag, eq.ah + 80 + i2 * eq.aj - this.c, 2, true);
            }
        } else if (this.f.e != null) {
            this.f.a(n2);
            eq.a(n2);
            ey.a(n2, fq.af, eq.ag, eq.af - eq.ai / 2 - 4, 2);
        }
        n2.c();
        super.b(n2);
    }

    public void h() {
        if (this.a != null) {
            this.c += this.e;
            if (this.c > this.b) {
                this.a = null;
                this.g();
                this.c = 0;
            }
        } else if (this.f.e != null) {
            this.f.c();
        }
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.d = g.length;
                this.g();
            }
        }
    }

    public void a_() {
        if (eq.av[5]) {
            this.d = g.length;
            this.g();
            eq.f(5);
        }
        if (this.f.e != null) {
            if (eq.ax[5] && this.f.b()) {
                this.f.e = null;
                this.g();
                eq.g(5);
            }
            super.a_();
        }
    }
}

