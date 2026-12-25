/*
 * Decompiled with CFR 0.152.
 */
public final class eq
extends p {
    private int a = 180;
    private int b = 160;
    private fj g;
    private static et h = new et("CreateChar VecDefaultchar");
    private int i;
    private int j;
    private int k = 0;
    private int l = 0;
    private int m;
    private int n;
    private byte o;
    private et p;
    private bt q;
    private bt r;
    private bt s;
    private bt t;
    private bt u;
    private int v;

    public final void a(byte by2) {
        this.o = by2;
        super.c();
    }

    public eq() {
        int n2;
        byte[][] byArrayArray = new byte[][]{{8, 9}, {10, 11}};
        byte[][] byArrayArray2 = new byte[2][];
        byte[] byArray = new byte[2];
        byArray[1] = 1;
        byArrayArray2[0] = byArray;
        byArrayArray2[1] = new byte[]{2, 3};
        this.m = 2;
        this.n = 2;
        this.o = 0;
        this.p = new et("CreateChar veccmd");
        if (fu.B) {
            this.b = 182;
            this.a = 200;
        }
        h.d();
        this.aa = new bt(df.ac, 0);
        this.u = new bt(df.ag, 1);
        if (fu.B) {
            n2 = bt.j / 2;
            if (n2 < this.a / 4) {
                n2 = this.a / 4;
            }
            this.aa.a(fu.Z - n2, fu.aa + this.b / 2 + 4, null, this.aa.a);
            this.u.a(fu.Z + n2, fu.aa + this.b / 2 + 4, null, this.u.a);
        }
        this.Y = this.u;
        n2 = 0;
        while (n2 < 4) {
            bm bm2 = new bm(n2, 0, "", 0, 0);
            new bm(n2, 0, "", 0, 0).bx = (byte)n2;
            bm2.bZ = n2;
            bm2.bY = n2;
            bm2.bW = -1;
            bm2.bX = 0;
            bm2.cb = n2;
            bm2.bU = bm2.ca = n2 + 8;
            bm2.cG = 0;
            bm2.cc = -1;
            bm2.aY = this.a / 5 + n2 * this.a / 4;
            bm2.aZ = this.b / 5 << 1;
            bm2.dX = 0;
            h.a(bm2);
            ++n2;
        }
        this.l = ak.f(4);
        this.k = 0;
        p.e.a(h.c() * this.a / 4, 0, this.l * this.a / 4, 0);
        this.g = new fj(fu.Z - this.a / 2 + this.a / 5 - 25, fu.aa - this.b / 2 + this.b / 2 + 10, 60);
        if (!fu.B) {
            this.g.a(true);
            return;
        }
        this.q = new bt(df.gp[this.l], 0, this);
        this.p.a(this.q);
        bm bm3 = (bm)h.a(this.l);
        this.r = new bt(df.gH[this.l / 2][bm3.cb % this.m], 1, this);
        this.p.a(this.r);
        int n3 = bm3.ca;
        if (n3 < 8) {
            n3 = bm3.bU;
        }
        this.s = new bt(df.gI[0][n3 - 8], 2, this);
        this.p.a(this.s);
        this.t = new bt(df.gI[1][bm3.bX], 3, this);
        this.p.a(this.t);
        int n4 = fu.Z - this.a / 2;
        n3 = fu.aa - this.b / 2 - fu.ab / 2;
        int n5 = 0;
        while (n5 < this.p.c()) {
            bt bt2 = (bt)this.p.a(n5);
            bt2.a(n4 + (this.a / 3 << 1), n3 + this.b / 5 * (n5 + 1) + 5, cf.v, bt2.a);
            ++n5;
        }
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.k = 0;
                ++this.l;
                this.i = 0;
                if (this.l == 4) {
                    p.e.a = -this.a / 4;
                }
                this.l = cg.a(this.l, df.gp.length - 1, true);
                p.e.c = this.l * this.a / 4;
                this.q.a = df.gp[this.l];
                bm bm2 = (bm)h.a(this.l);
                this.r.a = df.gH[this.l / 2][bm2.cb % this.m];
                return;
            }
            case 1: 
            case 2: 
            case 3: {
                this.k = n2;
                this.b(1);
            }
        }
    }

    public final void b(int n2, int n3) {
        switch (n2) {
            case 0: {
                String string = this.g.j();
                if (string.length() < 6) {
                    fu.a(df.af);
                    break;
                }
                bm bm2 = (bm)h.a(this.l);
                q.a().a(bm2.bx, string, (byte)bm2.cb, (byte)bm2.bU, (byte)bm2.bX);
                fu.a(df.aH, null);
                break;
            }
            case 1: {
                if (x.a.c() == 0) {
                    fu.b.c();
                    l.a().c();
                    cn.g = new bq(0, 0, "unname", 0, 0);
                    break;
                }
                fu.i.c();
            }
        }
        super.b(n2, n3);
    }

    public final void a(bx bx2) {
        gc.a(bx2);
        cg.a(bx2, fu.Z - this.a / 2, fu.aa - this.b / 2 - fu.ab / 2, this.a, this.b, true, (byte)0);
        bx2.a(fu.Z - this.a / 2, fu.aa - this.b / 2 - fu.ab / 2);
        Object object = (bm)h.a(this.l);
        int n2 = 0;
        while (n2 < df.go.length) {
            o.c.a(bx2, df.go[n2], this.a / 3 << 1, this.b / 5 * n2 + this.b / 10, 2, false);
            ++n2;
        }
        if (!fu.B) {
            cg.a(bx2, df.gp[this.l], this.a / 3 << 1, this.b / 5, 2, 2);
            cg.a(bx2, df.gH[this.l / 2][((fa)object).cb % this.m], this.a / 3 << 1, this.b / 5 << 1, 2, 2);
            n2 = ((fa)object).ca;
            if (n2 < 8) {
                n2 = ((fa)object).bU;
            }
            cg.a(bx2, df.gI[0][n2 - 8], this.a / 3 << 1, this.b / 5 * 3, 2, 2);
            cg.a(bx2, df.gI[1][((fa)object).bX], this.a / 3 << 1, this.b / 5 << 2, 2, 2);
        }
        if (!fu.B) {
            bx2.a(fa.cZ, 0, 0, 11, 9, 5, (this.a / 3 << 1) - 35 - this.j / 2 % 4, this.b / 5 * (this.k + 1) + 4, 3);
            bx2.a(fa.cZ, 0, 0, 11, 9, 6, (this.a / 3 << 1) + 35 + this.j / 2 % 4, this.b / 5 * (this.k + 1) + 4, 3);
        }
        o.i.a(bx2, df.ae, this.a / 5 + 4, this.b / 2 + 5, 2, false);
        bx2.d(8, 2, (this.a / 5 << 1) - 12, this.b - 4);
        bx2.a(-p.e.a, 0);
        n2 = 0;
        while (n2 < h.c()) {
            object = (bm)h.a(n2);
            if (n2 == 0) {
                ((fa)object).b(bx2, ((fa)object).aY + this.a / 4 * h.c(), ((fa)object).aZ, ((fa)object).cG);
            }
            if (n2 == h.c() - 1) {
                ((fa)object).b(bx2, ((fa)object).aY - this.a / 4 * h.c(), ((fa)object).aZ, ((fa)object).cG);
            }
            ((fa)object).c(bx2, -1);
            if (((fa)object).cF == 2) {
                ((fa)object).dg.a((fa)object);
            } else if (((fa)object).cF == 1) {
                ++((fa)object).ba;
                if (((fa)object).ba > ((fa)object).cf.length - 1) {
                    ((fa)object).ba = 0;
                }
                ((fa)object).ce = ((fa)object).cf[((fa)object).ba];
            } else {
                ((fa)object).J();
            }
            ((fa)object).K();
            ++n2;
        }
        fu.a(bx2);
        n2 = 0;
        while (n2 < this.p.c()) {
            object = (bt)this.p.a(n2);
            ((bt)object).a(bx2, ((bt)object).h, ((bt)object).i);
            ++n2;
        }
        this.g.a(bx2);
        if (cf.X == 0) {
            bx2.a(cg.aB, 0, 0, 0);
        } else if (cf.X == 1) {
            cf.j(bx2);
        }
        if (bs.b) {
            o.k.a(bx2, df.G, fu.X, 0, 1, false);
            bx2.a(16514362);
            bx2.c(fu.X - bs.q, 10, bs.q, 1);
        }
        super.a(bx2);
    }

    public final void a() {
        if (bs.k < 20 && (bs.k += 4) > 20) {
            bs.k = 20;
        }
        if (this.i == 0) {
            bm bm2 = (bm)h.a(this.l);
            ((bm)h.a(this.l)).cG = 0;
        } else if (this.i == 30 || this.i == 10) {
            bm bm3 = (bm)h.a(this.l);
            ((bm)h.a(this.l)).cF = 2;
            bm3.ba = 0;
            bm3.t();
            bm3.dg.a(bm3.bx);
        } else if (this.i == 50) {
            bm bm4 = (bm)h.a(this.l);
            ((bm)h.a(this.l)).cF = 1;
            bm4.ba = 0;
        } else if (this.i > 80) {
            bm bm5 = (bm)h.a(this.l);
            this.i = 1;
            bm5.cF = 0;
            bm5.ba = 0;
            ++bm5.cG;
            bm5.cG %= 4;
        }
        ++this.i;
        this.g.a();
        ++this.j;
        p.e.b();
        p.e.b();
        gc.b();
    }

    public final void d() {
        if (fu.am[4]) {
            if (this.k == 0) {
                --this.l;
                this.i = 0;
            } else {
                this.b(-1);
            }
            fu.d(4);
            this.g.g = this.g.j().length() + 1;
        } else if (fu.am[6]) {
            if (this.k == 0) {
                ++this.l;
                this.i = 0;
            } else {
                this.b(1);
            }
            fu.d(6);
            this.g.g = this.g.j().length() + 1;
        } else if (fu.am[2]) {
            --this.k;
            fu.d(2);
        } else if (fu.am[8]) {
            ++this.k;
            fu.d(8);
        }
        this.k = cg.a(this.k, df.go.length - 1, true);
        if (this.l == 4) {
            p.e.a = -this.a / 4;
        } else if (this.l == -1) {
            p.e.a = 4 * this.a / 4;
        }
        this.l = cg.a(this.l, df.gp.length - 1, true);
        p.e.c = this.l * this.a / 4;
        this.Z = this.g.f() ? this.g.b() : null;
        if (fu.al[3]) {
            this.v = (this.v + 1) % 4;
        }
        super.d();
    }

    private void b(int n2) {
        bm bm2 = (bm)h.a(this.l);
        switch (this.k) {
            case 1: {
                bm2.cb += n2;
                bm2.cb = this.l / this.m * this.m + cg.a(bm2.cb - this.l / this.m * this.m, this.m - 1, true);
                if (!fu.B) break;
                this.r.a = df.gH[this.l / 2][bm2.cb % this.m];
                return;
            }
            case 2: {
                bm2.ca += n2;
                bm2.bU = bm2.ca = 8 + this.l / this.n * this.n + cg.a(bm2.ca - 8 - this.l / this.n * this.n, this.n - 1, true);
                if (!fu.B) break;
                n2 = bm2.ca;
                if (n2 < 8) {
                    n2 = bm2.bU;
                }
                this.s.a = df.gI[0][n2 - 8];
                return;
            }
            case 3: {
                bm2.bX += n2;
                bm2.bX = cg.a(bm2.bX, df.gI[1].length - 1, true);
                if (!fu.B) break;
                this.t.a = df.gI[1][bm2.bX];
            }
        }
    }

    public final void a(int n2) {
        if (this.g.f()) {
            this.g.b(n2);
        }
        super.a(n2);
    }

    public final void e() {
        this.g.g();
        int n2 = 0;
        while (n2 < this.p.c()) {
            bt bt2 = (bt)this.p.a(n2);
            bt2.b();
            ++n2;
        }
        super.e();
    }
}

