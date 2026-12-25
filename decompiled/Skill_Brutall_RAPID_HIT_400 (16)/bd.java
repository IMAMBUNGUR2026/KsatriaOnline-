/*
 * Decompiled with CFR 0.152.
 */
public final class bd
extends fa {
    private short a;
    private short b;
    private short c;
    private short d;
    private short e;
    private int f;
    private int g;
    private int h;
    private int i = -1;
    private int j = -1;
    private int k;
    private int l;
    private bm m = null;
    private aq n;
    private ce o;
    private byte p = (byte)127;
    private byte[] q;
    private byte r;

    public bd(byte by2, short s2, short s3, byte by3, byte by4, byte by5, String string, String string2, short s4, short s5, byte by6, byte by7, byte[] byArray, byte[] byArray2, byte[] byArray3) {
        this.a = by2;
        this.aY = s2;
        this.aZ = s3;
        this.k = by3;
        this.l = by4;
        this.f = by5;
        this.cB = string2;
        this.cC = string;
        this.b = by6;
        this.c = by7;
        this.d = s4;
        this.e = s5;
        this.cL = false;
        this.cK = false;
        String cfr_ignored_0 = "npc_server" + this.a;
        this.n = aq.a(byArray2);
        this.o = new ce(this.n, aq.a(this.n.a), aq.b(this.n.a) / this.f);
        this.q = byArray3;
        fu.q.b(this.d - 12, this.e, this.b, this.c);
        if (this.a != this.p) {
            this.m = new bm(this.a, 0, this.cB, this.aY, this.aZ);
            this.m.bx = 1;
            this.m.cG = 0;
            this.m.a((int)byArray[12], (int)byArray[13], (int)byArray[14]);
            this.m.b(byArray);
            ey.a(new fl(by2, this.aY, this.aZ));
            this.q();
            this.m.aY = this.aY + this.k;
            this.m.aZ = this.aZ + this.l;
            this.m.bf = this.m.aY;
            this.m.bg = this.m.aZ;
            this.be = aq.b(this.n.a) + this.m.be - 10;
            this.br = 100;
            this.bs = 100;
            this.by = 1;
        }
    }

    public final void a(byte by2, short s2, short s3, byte by3, byte by4, byte by5, String string, String string2, short s4, short s5, byte by6, byte by7, byte[] byArray, byte[] byArray2, byte[] byArray3) {
        this.m = null;
        this.n = null;
        this.o = null;
        this.a = by2;
        this.aY = s2;
        this.aZ = s3;
        this.k = by3;
        this.l = by4;
        this.f = by5;
        this.cB = string2;
        this.cC = string;
        this.b = by6;
        this.c = by7;
        this.d = s4;
        this.e = s5;
        this.cL = false;
        this.cK = false;
        String cfr_ignored_0 = "npc_server" + this.a;
        this.n = aq.a(byArray2);
        this.o = new ce(this.n, aq.a(this.n.a), aq.b(this.n.a) / this.f);
        this.q = byArray3;
        fu.q.b(this.d - 12, this.e, this.b, this.c);
        if (this.a != this.p) {
            this.m = new bm(this.a, 0, this.cB, this.aY, this.aZ);
            this.m.bx = 1;
            this.m.cG = 0;
            this.m.a((int)byArray[12], (int)byArray[13], (int)byArray[14]);
            this.m.b(byArray);
            ey.a(new fl(by2, this.aY, this.aZ));
            this.q();
            this.m.aY = this.aY + this.k;
            this.m.aZ = this.aZ + this.l;
            this.m.bf = this.m.aY;
            this.m.bg = this.m.aZ;
            this.be = aq.b(this.n.a) + this.m.be - 10;
        }
    }

    public final void a(bx bx2) {
        if (this.o != null) {
            this.o.b(this.q[this.r], this.aY, this.aZ, 0, 33, bx2);
        }
        if (this.m != null) {
            this.m.a(bx2);
            this.a(bx2, 2);
        }
    }

    public final void a(bx bx2, int n2) {
        o o2 = null;
        o2 = fm.a(n2);
        o2.a(bx2, this.cC, this.m.aY, this.m.aZ - 70, 2, false);
    }

    public final void a() {
        this.r = (byte)(this.r + 1);
        if (this.r > this.q.length - 1) {
            this.r = 0;
        }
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
        if (this.i >= 0 && fu.aj % this.j == 0 && fa.c(this) && this.i == 44) {
            int n2 = 0;
            int n3 = 0;
            while (n3 < cn.j.c()) {
                fa fa2 = (fa)cn.j.a(n3);
                if (fa2.cu == 0 && fa.c(this.aY, this.aZ, fa2.aY, fa2.aZ) <= 120) {
                    ++n2;
                }
                ++n3;
            }
        }
    }

    public final void a(bx bx2, int n2, int n3) {
        fe fe2 = bk.a(this.a);
        if (fe2.a != null) {
            if (this.g <= 0) {
                if (this.bd < 0) {
                    this.be = aq.b(fe2.a.a) / this.f;
                    this.bd = aq.a(fe2.a.a);
                }
                this.g = this.bd;
                this.h = this.be;
                if (this.g > 26) {
                    this.g = 26;
                }
                if (this.h > 26) {
                    this.h = 26;
                }
            }
            bx2.a(fe2.a, this.bd / 2 - this.g / 2, 0, this.g, this.h, 0, n2, n3, 3);
        }
    }

    public final void b(bx bx2, int n2, int n3) {
        fe fe2 = bk.a((short)((fa)((Object)fe2)).cT);
        if (fe2.a != null) {
            bx2.a(fe2.a, n2, n3, 40);
        }
    }

    public final boolean b() {
        return this.a != this.p;
    }

    public final boolean i_() {
        return this.a != this.p;
    }

    public final void b(bx bx2) {
    }

    public final boolean j_() {
        return true;
    }

    public final int j() {
        return this.a;
    }

    public final void k() {
        if (this.i_()) {
            boolean bl2;
            Object object;
            et et2;
            block12: {
                ex ex2;
                fa.a(cn.g, this);
                if (this.co == 0) {
                    q.a().a((byte)this.a);
                    return;
                }
                et2 = new et("NPCserver menu");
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
                        break block12;
                    }
                    ++n2;
                }
                n2 = 0;
                while (n2 < ex.b.c()) {
                    ex2 = (ex)ex.b.a(n2);
                    if (ex2.g == ((fa)object).ct) {
                        bl2 = true;
                        break block12;
                    }
                    ++n2;
                }
                n2 = 0;
                while (n2 < ex.c.c()) {
                    ex2 = (ex)ex.c.a(n2);
                    if (ex2.g == ((fa)object).ct) {
                        bl2 = true;
                        break block12;
                    }
                    ++n2;
                }
                n2 = 0;
                while (n2 < ex.d.c()) {
                    ex2 = (ex)ex.d.a(n2);
                    if (ex2.g == ((fa)object).ct) {
                        bl2 = true;
                        break block12;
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

    private void q() {
        switch (this.ct) {
            case -21: 
            case -5: {
                this.i = 43;
                this.j = 150;
                return;
            }
            case -36: 
            case -20: 
            case -3: {
                this.i = 44;
                this.j = 150;
            }
        }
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
                bd bd2 = this;
                et et2 = new et("NPCserver menu2");
                int n4 = 0;
                while (n4 < ex.a.c()) {
                    object = (ex)ex.a.a(n4);
                    if (((ex)object).h == bd2.ct) {
                        object = new bt(((ex)object).k, 0, n4, (cg)bd2);
                        ((bt)object).a(cg.aF, 1, 1);
                        et2.a(object);
                    }
                    ++n4;
                }
                n4 = 0;
                while (n4 < ex.b.c()) {
                    object = (ex)ex.b.a(n4);
                    if (((ex)object).g == bd2.ct) {
                        object = new bt(((ex)object).k, 1, n4, (cg)bd2);
                        ((bt)object).a(cg.aF, 1, 3);
                        et2.a(object);
                    }
                    ++n4;
                }
                n4 = 0;
                while (n4 < ex.c.c()) {
                    object = (ex)ex.c.a(n4);
                    if (((ex)object).g == bd2.ct) {
                        object = new bt(((ex)object).k, 2, n4, (cg)bd2);
                        ((bt)object).a(cg.aF, 1, 2);
                        et2.a(object);
                    }
                    ++n4;
                }
                n4 = 0;
                while (n4 < ex.d.c()) {
                    object = (ex)ex.d.a(n4);
                    if (((ex)object).g == bd2.ct) {
                        object = new bt(((ex)object).k, 3, n4, (cg)bd2);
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
}

