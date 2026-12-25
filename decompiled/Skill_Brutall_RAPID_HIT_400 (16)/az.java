/*
 * Decompiled with CFR 0.152.
 */
public final class az
extends p {
    private int a;
    private int b;
    private int g;
    private int h;
    private int i;
    private int j;
    private int k;
    private aw l = new aw();
    private bt m;
    private aq n;
    private byte o = (byte)-1;
    private boolean p = true;

    public static az b() {
        if (fu.o == null) {
            fu.o = new az();
        }
        return fu.o;
    }

    public final void c() {
        this.p = true;
        this.c = fu.c;
        az az2 = this;
        this.m = new bt(df.ag, -1, az2);
        az2.a = fu.r.a;
        az2.b = fu.r.b;
        az2.g = fu.q.e;
        az2.h = fu.q.f;
        if (az2.g > fu.X - fu.ab) {
            az2.g = fu.X - fu.ab;
        }
        if (az2.h > fu.Y - fu.ab) {
            az2.h = fu.Y - fu.ab;
        }
        az2.i = (az2.g - az2.a) / 5;
        az2.j = (az2.h - az2.b) / 5;
        if (fu.B) {
            az2.k = 3;
            az2.n = ey.a(az2.k);
        } else {
            az2.k = ey.c;
            az2.n = ey.e;
        }
        az2.o = (byte)-1;
        super.c();
        if (this.a == this.g && this.b == this.h) {
            this.p = false;
        }
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (!this.p) {
                    this.o = (byte)2;
                    return;
                }
                if (this.o != 0) break;
                this.o = 1;
            }
        }
    }

    public final void a(bx bx2) {
        Object object;
        int n2;
        this.c.a(bx2);
        if (cn.r.c(fu.q.d)) {
            fu.a(bx2);
            bx2.e(0, 0, fu.X, fu.Y);
        }
        if (fu.B) {
            bx2.a(fu.X - this.a * this.k, 0);
        } else {
            bx2.a(fu.X - this.a * this.k - 3, fu.Y - 23 - this.b * this.k);
        }
        bx2.a(-9164782);
        bx2.c(-3, -3, this.a * this.k + 6, this.b * this.k + 6);
        bx2.a(-470164);
        bx2.c(-2, -2, this.a * this.k + 4, this.b * this.k + 4);
        bx2.a(-12052464);
        bx2.c(-1, -1, this.a * this.k + 2, this.b * this.k + 2);
        bx2.d(0, 0, this.a * this.k, this.b * this.k);
        if (this.n != null) {
            bx2.a(this.n, 0, 0, 0);
        }
        if (cs.w == 2) {
            n2 = 0;
            while (n2 < cn.j.c()) {
                object = (fa)cn.j.a(n2);
                if (((fa)object).cu == 1) {
                    cg.aD.b(11, ((fa)object).aY / cs.l * this.k, ((fa)object).aZ / cs.l * this.k, 0, 3, bx2);
                }
                ++n2;
            }
        }
        n2 = 0;
        while (n2 < ey.f.c()) {
            object = (fl)ey.f.a(n2);
            cg.aD.b(((fl)object).d + 4, ((fl)object).b / cs.l * this.k, ((fl)object).c / cs.l * this.k, 0, 3, bx2);
            ++n2;
        }
        cg.aD.b(cn.g.cF == 4 ? 9 : cn.g.cG, cn.g.aY / cs.l * this.k, cn.g.aZ / cs.l * this.k, 0, 3, bx2);
        bx2.a(-16776961);
        if (bq.N != null) {
            n2 = 0;
            while (n2 < bq.N.b.c()) {
                object = (aj)bq.N.b.a(n2);
                if (((aj)object).b.compareTo(cn.g.cB) != 0 && ((aj)object).d == fu.q.d) {
                    cg.aD.b(10, ((aj)object).e / cs.l * this.k, ((aj)object).f / cs.l * this.k, 0, 3, bx2);
                }
                ++n2;
            }
        }
        if (ey.g != null && ey.g.p == fu.q.d) {
            n2 = ey.g.a;
            int n3 = ey.g.b;
            if (n2 < this.l.a + 3) {
                n2 = this.l.a + 3;
            }
            if (n2 > this.l.a + this.a * this.k - 3) {
                n2 = this.l.a + this.a * this.k - 3;
            }
            if (n3 < this.l.b + 3) {
                n3 = this.l.b + 3;
            }
            if (n3 > this.l.b + this.b * this.k - 3) {
                n3 = this.l.b + this.b * this.k - 3;
            }
            ck.b.b(fu.aj / 2 % ck.b.c, n2, n3, 0, 3, bx2);
        }
        fu.a(bx2);
        if (cn.r.c(fu.q.d)) {
            cn.r.a(bx2, 10, 40, 20, 20);
        }
        cn.r.c(bx2, fu.X, 0);
    }

    public final void a() {
        if (this.o == 2) {
            this.n = null;
            this.c.c();
        } else if (this.o == 1) {
            if (this.a > fu.r.a) {
                this.a -= this.i << 1;
                if (this.a <= fu.r.a) {
                    this.a = fu.r.a;
                    this.o = (byte)2;
                }
            }
            if (this.b > fu.r.b) {
                this.b -= this.j << 1;
                if (this.b <= fu.r.b) {
                    this.b = fu.r.b;
                    this.o = (byte)2;
                }
            }
        } else {
            if (this.a < this.g) {
                this.a += this.i;
                if (this.a >= this.g) {
                    this.a = this.g;
                    this.o = 0;
                }
            }
            if (this.b < this.h) {
                this.b += this.j;
                if (this.b >= this.h) {
                    this.b = this.h;
                    this.o = 0;
                }
            }
        }
        this.c.a();
        int n2 = 0;
        while (n2 < fu.am.length) {
            if (fu.am[n2]) {
                this.m.a();
                fu.d(n2);
                return;
            }
            ++n2;
        }
    }

    public final void e() {
        if (fu.R) {
            this.m.a();
        }
    }
}

