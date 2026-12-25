/*
 * Decompiled with CFR 0.152.
 */
public final class bm
extends fa {
    private cj a;

    public bm(int n2, byte by2, String string, int n3, int n4) {
        super(n2, by2, string, n3, n4);
        byte[] byArray = new byte[]{-1, 1};
        this.bi = 6;
        this.be = 40;
        this.bd = 30;
        this.br = 0;
        this.bs = 0;
        this.bt = 0;
        this.bu = 0;
        this.bn = 1;
        this.bo = 2;
        this.dg = new dt();
        this.dh = new dh();
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (n3 < 0 || n3 > ex.a.c()) break;
                ex ex2 = (ex)ex.a.a(n3);
                ex2.b();
                break;
            }
            case 1: {
                if (n3 < 0 || n3 > ex.b.c()) break;
                ex ex3 = (ex)ex.b.a(n3);
                ex3.b();
                break;
            }
            case 2: {
                if (n3 < 0 || n3 > ex.c.c()) break;
                ex ex4 = (ex)ex.c.a(n3);
                ex4.c();
                break;
            }
            case 3: {
                if (n3 < 0 || n3 > ex.d.c()) break;
                ex ex5 = (ex)ex.d.a(n3);
                ex5.c();
                break;
            }
            case 4: {
                q.a().a((byte)this.ct);
                break;
            }
            case 5: {
                Object object;
                bm bm2 = this;
                et et2 = new et("Other_Player menu3");
                int n4 = 0;
                while (n4 < ex.a.c()) {
                    object = (ex)ex.a.a(n4);
                    if (((ex)object).h == bm2.ct) {
                        object = new bt(((ex)object).k, 0, n4, (cg)bm2);
                        ((bt)object).a(cg.aF, 1, 1);
                        et2.a(object);
                    }
                    ++n4;
                }
                n4 = 0;
                while (n4 < ex.b.c()) {
                    object = (ex)ex.b.a(n4);
                    if (((ex)object).g == bm2.ct) {
                        object = new bt(((ex)object).k, 1, n4, (cg)bm2);
                        ((bt)object).a(cg.aF, 1, 3);
                        et2.a(object);
                    }
                    ++n4;
                }
                n4 = 0;
                while (n4 < ex.c.c()) {
                    object = (ex)ex.c.a(n4);
                    if (((ex)object).g == bm2.ct) {
                        object = new bt(((ex)object).k, 2, n4, (cg)bm2);
                        ((bt)object).a(cg.aF, 1, 2);
                        et2.a(object);
                    }
                    ++n4;
                }
                n4 = 0;
                while (n4 < ex.d.c()) {
                    object = (ex)ex.d.a(n4);
                    if (((ex)object).g == bm2.ct) {
                        object = new bt(((ex)object).k, 3, n4, (cg)bm2);
                        ((bt)object).a(cg.aF, 1, 2);
                        et2.a(object);
                    }
                    ++n4;
                }
                if (et2.c() == 0) {
                    fu.m();
                    fu.l();
                    fu.p.f();
                    break;
                }
                fu.p.f();
                fu.m();
                fu.l();
                fu.p.a(et2, 2, df.au, false, null);
            }
        }
        super.a(n2, n3);
    }

    public final void a(bx bx2, int n2) {
        if (cf.j()) {
            return;
        }
        byte by2 = cn.g.cv;
        boolean bl2 = true;
        if (cn.r.c(fu.q.d) && this.cv == by2) {
            bl2 = false;
        }
        String string = this.cB;
        o o2 = null;
        o2 = fm.a(n2);
        n2 = 1;
        int n3 = 0;
        if (this.cy == 1) {
            if (this.cv > 0) {
                n2 = 0;
            }
            n3 = 5;
        }
        int n4 = 18;
        if (cf.I) {
            n4 = 12;
        }
        if (this.di == 7) {
            n4 += 8;
        }
        if (this.cp && cf.I) {
            n4 += 6;
        }
        if (this.aS != -1) {
            n2 = 0;
        }
        if (n2 != 0 && !this.dP) {
            o2.a(bx2, string, this.aY, this.aZ - this.bo - this.bj + this.bk - (this.bI ? 5 : 0) - this.be - n4 - this.eb - this.bw, 2, false);
        }
        if (this.cu == 0 && this.cy == 1 && n2 != 0 && !this.cM) {
            o2.a(bx2, df.ft, this.aY, this.aZ - this.bo - this.bj + this.bk - (this.bI ? 5 : 0) - this.be - (n4 += 10) - this.eb - this.bw, 2, false);
        }
        if (this.cu == 2 && this.dk == null) {
            cg.aF.b(this.cn, this.aY - 6, this.aZ - this.bo - this.bj + this.bk - this.be - n4 - 18 - 4 + fu.aj / 2 % 4, 0, bx2);
        }
        n2 = 0;
        if (bq.N != null && this.cX || this.bG || this.di == 7) {
            int n5 = 44;
            if (this.cu == 2 || this.di == 7) {
                n5 = this.be + 5;
            }
            bx2.a(-8714722);
            bx2.c(this.aY - 20, this.aZ - this.bo - this.bj + this.bk - n5 - n4 - this.eb - this.bw, 40, 3);
            bx2.a(-579511);
            bx2.c(this.aY - 20, this.aZ - this.bo - this.bj + this.bk - n5 - n4 - this.eb - this.bw, 40 * this.br / this.bs, 3);
            n2 += 5;
        }
        if (this.cO != null && this.cy != 1 && !this.dP) {
            this.a(bx2, this.aY - 1, this.aZ - this.bo - this.bj + this.bk - this.be - n4 - 8 - n2 - this.eb - this.bw, 2);
            n2 += 16;
        }
        if (this.cv >= 0 && this.cu == 0 && bl2 && !this.E()) {
            cg.aE.b(this.cv * 3 + fu.aj / 3 % 3, this.aY, this.aZ - this.bj + this.bk - this.bo - (n2 += 59) + 18 - n4 + n3 - this.eb - this.bw, 0, 33, bx2);
        }
    }

    public final void a(bx bx2) {
        if (dx.h) {
            if (this.cu == 0) {
                if (cn.aN) {
                    this.b(bx2, 0);
                    this.k(bx2);
                    return;
                }
                if (cn.aO) {
                    this.a(bx2, 0);
                    this.k(bx2);
                    return;
                }
            }
        } else if (this.cu == 0 && cn.aN) {
            this.b(bx2, 0);
            this.k(bx2);
            return;
        }
        if (this.cu == 2 && this.cS != -1) {
            this.g(bx2);
        } else {
            this.c(bx2, 0);
        }
        this.j(bx2);
        this.k(bx2);
    }

    private void k(bx bx2) {
        if (this.a != null && !this.a.d.equals("")) {
            this.a.a(bx2);
        }
    }

    public final void a(bx bx2, int n2, int n3) {
        if (cf.j()) {
            return;
        }
        super.a(bx2, n2, n3);
    }

    public final void a() {
        this.I();
        this.S();
        this.J();
        if (this.a != null) {
            this.a.d(this.aY, this.aZ - this.be - 30);
        }
        if (this.cz != -1) {
            if (ak.e(this.aY - this.bl) <= this.bi + this.Q() && ak.e(this.aZ - this.bm) <= this.bi + this.Q()) {
                ++this.bE;
                this.cN = null;
                this.dh.a(this, this.cR, this.cz, (byte)-1);
                if (this.bE > 5) {
                    this.dh.b();
                    this.bE = 0;
                    this.cz = -1;
                }
            }
        } else {
            this.bE = 0;
        }
        if (!fa.c(this) && !fa.d(this.bf, this.bg, this.bd, this.be)) {
            this.aY = this.bf;
            this.aZ = this.bg;
            this.bb = 0;
            this.bc = 0;
            if (this.cF != 4) {
                this.cF = 0;
            }
            return;
        }
        this.L();
        int n2 = fu.q.a(this.aY + this.bb, this.aZ + this.bc);
        this.g(1, n2);
        this.K();
        this.R();
        super.a();
        if (this.dq && this.cJ < 70) {
            int n3;
            int n4;
            ++this.cJ;
            if (ak.f(3) == 1) {
                if (ak.f(2) == 1) {
                    cs.t = 103;
                }
                n2 = ak.c(1, 3);
                n4 = 0;
                while (n4 < n2) {
                    n3 = ak.g(25);
                    int n5 = ak.g(30);
                    cn.a(36, this.aY + n3, this.aZ + n5 - this.be / 2);
                    if (ak.f(3) == 1) {
                        cn.a(9, this.aY + n3, this.aZ + n5 - this.be / 2);
                    }
                    ++n4;
                }
            }
            if (this.cJ >= 70) {
                n2 = 0;
                while (n2 < 6) {
                    n4 = ak.g(25);
                    n3 = ak.g(30);
                    cn.a(36, this.aY + n4, this.aZ + n3 - this.be / 2);
                    if (ak.f(3) == 1) {
                        cn.a(9, this.aY + n4, this.aZ + n3 - this.be / 2);
                    }
                    ++n2;
                }
                cn.a(81, this.aY, this.aZ - 20, 200, (short)0, (byte)0);
                this.cK = true;
                this.dq = false;
            }
        }
    }

    public final int j() {
        return this.dN;
    }

    public final void k() {
        if (this.i_()) {
            boolean bl2;
            Object object;
            et et2;
            block18: {
                ex ex2;
                if (this.cp) {
                    return;
                }
                fa.a(cn.g, this);
                if (this.co == 0) {
                    q.a().a(this.dN);
                    return;
                }
                et2 = new et("Other_Player menu");
                if (this.cC.length() > 0) {
                    object = new bt(this.cC, 4, this);
                    et2.a(object);
                }
                object = this;
                int n2 = 0;
                while (n2 < ex.a.c()) {
                    ex2 = (ex)ex.a.a(n2);
                    if (ex2.h == ((fa)object).ct) {
                        bl2 = true;
                        break block18;
                    }
                    ++n2;
                }
                n2 = 0;
                while (n2 < ex.b.c()) {
                    ex2 = (ex)ex.b.a(n2);
                    if (ex2.g == ((fa)object).ct) {
                        bl2 = true;
                        break block18;
                    }
                    ++n2;
                }
                n2 = 0;
                while (n2 < ex.c.c()) {
                    ex2 = (ex)ex.c.a(n2);
                    if (ex2.g == ((fa)object).ct) {
                        bl2 = true;
                        break block18;
                    }
                    ++n2;
                }
                n2 = 0;
                while (n2 < ex.d.c()) {
                    ex2 = (ex)ex.d.a(n2);
                    if (ex2.g == ((fa)object).ct) {
                        bl2 = true;
                        break block18;
                    }
                    ++n2;
                }
                bl2 = false;
            }
            if (bl2) {
                object = new bt(df.au, 5, this);
                et2.a(object);
            }
            fu.p.a(et2, 2, df.aj, false, null);
            return;
        }
        if (this.cu == 0 && this.cy == 0) {
            Object object;
            et et3 = new et("Other_Player menu2");
            et3.a(cn.b().w);
            et3.a(cn.b().u);
            et3.a(cn.b().v);
            if (bq.N == null || bq.N.b.c() < 5) {
                et3.a(cn.b().x);
            }
            et3.a(cn.b().z);
            if (cs.w != 1 && cs.w != 2) {
                et3.a(cn.b().F);
            }
            if (cn.g.cO != null) {
                object = cn.g.cO;
                if (((en)object).o == 127 || ((en)object).o == 126) {
                    et3.a(cn.b().G);
                }
            }
            object = this.P();
            ((et)object).b(this, 0);
            fu.p.a(et3, 2, df.aj, true, (et)object);
        }
    }

    public final void c(int n2, int n3) {
        aa aa2 = new aa((byte)n2, n3);
        this.dw.a(aa2);
    }

    public final void k_() {
        this.a = null;
    }

    public final void b(String string) {
        if (this.a == null) {
            this.a = new cj();
        }
        this.a.a(string, this.cL);
        this.a.d(this.aY, this.aZ - this.be - 30);
    }

    public final boolean e_() {
        return this.a != null;
    }

    public final boolean b() {
        return this.dS == 1;
    }

    public final boolean n() {
        return this.dT == 1;
    }
}

