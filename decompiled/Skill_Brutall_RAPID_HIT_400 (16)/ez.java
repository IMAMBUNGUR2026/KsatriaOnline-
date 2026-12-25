/*
 * Decompiled with CFR 0.152.
 */
public final class ez
extends fa {
    private short a;
    private int b;
    private int c;
    private int d;
    private int e = -1;
    private int f = -1;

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
                ez ez2 = this;
                et et2 = new et("NPC menu2");
                int n4 = 0;
                while (n4 < ex.a.c()) {
                    object = (ex)ex.a.a(n4);
                    if (((ex)object).h == ez2.ct) {
                        object = new bt(((ex)object).k, 0, n4, (cg)ez2);
                        ((bt)object).a(cg.aF, 1, 1);
                        et2.a(object);
                    }
                    ++n4;
                }
                n4 = 0;
                while (n4 < ex.b.c()) {
                    object = (ex)ex.b.a(n4);
                    if (((ex)object).g == ez2.ct) {
                        object = new bt(((ex)object).k, 1, n4, (cg)ez2);
                        ((bt)object).a(cg.aF, 1, 3);
                        et2.a(object);
                    }
                    ++n4;
                }
                n4 = 0;
                while (n4 < ex.c.c()) {
                    object = (ex)ex.c.a(n4);
                    if (((ex)object).g == ez2.ct) {
                        object = new bt(((ex)object).k, 2, n4, (cg)ez2);
                        ((bt)object).a(cg.aF, 1, 2);
                        et2.a(object);
                    }
                    ++n4;
                }
                n4 = 0;
                while (n4 < ex.d.c()) {
                    object = (ex)ex.d.a(n4);
                    if (((ex)object).g == ez2.ct) {
                        object = new bt(((ex)object).k, 3, n4, (cg)ez2);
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

    public ez(String string, String string2, byte by2, byte by3, short s2, short s3, byte by4, byte by5, byte by6) {
        this.cB = string;
        this.cC = string2;
        this.ct = by2;
        this.a = by3;
        this.aY = s2 + 12;
        this.aZ = s3;
        this.b = by6;
        this.br = 100;
        this.bs = 100;
        this.bo = 0;
        fu.q.a(s2, s3 - 24, by4, by5);
        switch (this.ct) {
            case -21: 
            case -5: {
                this.e = 43;
                this.f = 150;
                return;
            }
            case -36: 
            case -20: 
            case -3: {
                this.e = 44;
                this.f = 150;
            }
        }
    }

    public final void a(bx bx2) {
        if (this.a != -1) {
            fe fe2 = bk.a(this.a);
            if (fe2.a != null) {
                if (this.bd == 0) {
                    this.be = aq.b(fe2.a.a) / this.b;
                    this.bd = aq.a(fe2.a.a);
                }
                bx2.a(fe2.a, 0, fu.aj / 7 % this.b * this.be, this.bd, this.be, 0, this.aY, this.aZ, 33);
            }
        }
        if (cn.i == null || cn.i != null && this != cn.i || cf.I) {
            this.a(bx2, 0);
        }
    }

    public final void a() {
        int n2;
        int n3;
        if (this.cE != null) {
            this.a(this.cE, true);
            this.cE = null;
        }
        if (this.dk != null) {
            this.dk.d(this.aY, this.aZ - this.be - 30);
            if (this.dk.b()) {
                this.dk = null;
            }
        }
        if (this.dq && this.cJ < 70) {
            int n4;
            ++this.cJ;
            if (ak.f(3) == 1) {
                if (ak.f(2) == 1) {
                    cs.t = 103;
                }
                n3 = ak.c(1, 3);
                n2 = 0;
                while (n2 < n3) {
                    n4 = ak.g(25);
                    int n5 = ak.g(30);
                    cn.a(36, this.aY + n4, this.aZ + n5 - this.be / 2);
                    if (ak.f(3) == 1) {
                        cn.a(9, this.aY + n4, this.aZ + n5 - this.be / 2);
                    }
                    ++n2;
                }
            }
            if (this.cJ >= 70) {
                n3 = 0;
                while (n3 < 6) {
                    n2 = ak.g(25);
                    n4 = ak.g(30);
                    cn.a(36, this.aY + n2, this.aZ + n4 - this.be / 2);
                    if (ak.f(3) == 1) {
                        cn.a(9, this.aY + n2, this.aZ + n4 - this.be / 2);
                    }
                    ++n3;
                }
                cn.a(81, this.aY, this.aZ - 20, 200, (short)0, (byte)0);
                this.cK = true;
                this.dq = false;
            }
        }
        if (this.e >= 0 && fu.aj % this.f == 0 && fa.c(this) && this.e == 44) {
            n3 = 0;
            n2 = 0;
            while (n2 < cn.j.c()) {
                fa fa2 = (fa)cn.j.a(n2);
                if (fa2.cu == 0 && fa.c(this.aY, this.aZ, fa2.aY, fa2.aZ) <= 120) {
                    ++n3;
                }
                ++n2;
            }
        }
    }

    public final void a(bx bx2, int n2, int n3) {
        fe fe2 = bk.a(this.a);
        if (fe2.a != null) {
            if (this.c <= 0) {
                if (this.bd < 0) {
                    this.be = aq.b(fe2.a.a) / this.b;
                    this.bd = aq.a(fe2.a.a);
                }
                this.c = this.bd;
                this.d = this.be;
                if (this.c > 26) {
                    this.c = 26;
                }
                if (this.d > 26) {
                    this.d = 26;
                }
            }
            bx2.a(fe2.a, this.bd / 2 - this.c / 2, 0, this.c, this.d, 0, n2, n3, 3);
        }
    }

    public final void b(bx bx2, int n2, int n3) {
        fe fe2 = bk.a((short)((fa)((Object)fe2)).cT);
        if (fe2.a != null) {
            bx2.a(fe2.a, n2, n3, 40);
        }
    }

    public final boolean i_() {
        return true;
    }

    public final void k() {
        boolean bl2;
        Object object;
        et et2;
        block11: {
            ex ex2;
            fa.a(cn.g, this);
            if (this.co == 0) {
                q.a().a((byte)this.ct);
                return;
            }
            et2 = new et("NPC menu");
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
                    break block11;
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < ex.b.c()) {
                ex2 = (ex)ex.b.a(n2);
                if (ex2.g == ((fa)object).ct) {
                    bl2 = true;
                    break block11;
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < ex.c.c()) {
                ex2 = (ex)ex.c.a(n2);
                if (ex2.g == ((fa)object).ct) {
                    bl2 = true;
                    break block11;
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < ex.d.c()) {
                ex2 = (ex)ex.d.a(n2);
                if (ex2.g == ((fa)object).ct) {
                    bl2 = true;
                    break block11;
                }
                ++n2;
            }
            bl2 = false;
        }
        if (bl2) {
            object = new bt(df.au, 5, this);
            et2.a(object);
        }
        fu.p.a(et2, this.cD, this.ct, (byte)2, false, 0);
    }
}

