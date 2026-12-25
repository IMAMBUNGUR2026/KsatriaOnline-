/*
 * Decompiled with CFR 0.152.
 */
public final class av
extends s {
    private byte U;
    private int V;
    private int W;
    private boolean X;
    private int ej;
    private int ek = 0;

    public av(fa fa2, short s2, byte by2, byte by3, byte by4) {
        super(s2, by2, by3, by4);
        this.w = fa2;
        this.cu = (byte)9;
        this.ct = fa2.ct;
        this.F = fa2.aY;
        this.G = fa2.aZ;
        this.aY = fa2.aY;
        this.aZ = fa2.aZ;
        this.o = fa2.aY;
        this.p = fa2.aZ;
        this.bd = -1;
        this.be = -1;
        this.C = 48;
        this.cG = 0;
        this.bi = 4;
        this.cF = 0;
        this.k = 0;
        this.A = ak.c(200, 250);
        this.M = 0;
        this.D = 10;
        this.O = 0;
        this.a = true;
    }

    public av(short s2, int n2, byte by2, byte by3, byte by4) {
        super(s2, by2, by3, by4);
        this.w = null;
        this.cu = (byte)9;
        this.ct = n2;
        s2 = (short)this.h[ak.f((int)this.h.length)].a;
        n2 = this.h[ak.f((int)this.h.length)].b;
        this.F = s2;
        this.G = n2;
        this.aY = s2;
        this.aZ = n2;
        this.o = s2;
        this.p = n2;
        this.bd = -1;
        this.be = -1;
        this.C = 48;
        this.cG = 0;
        this.bi = 4;
        this.cF = 0;
        this.U = 0;
        this.k = 0;
        this.A = ak.c(200, 250);
        this.M = 3;
        this.D = 10;
        this.O = 0;
        this.a = true;
    }

    public av() {
    }

    public final void a(bx bx2) {
        Object object = new et();
        et et2 = (et)s.b.a("" + this.j);
        if (et2 != null) {
            object = et2;
        }
        if (((et)object).c() == 0) {
            return;
        }
        try {
            object = (fb)((et)object).a(0);
            if (object != null) {
                this.f(bx2, this.aY, this.aZ);
                int n2 = this.U;
                if (this.k == 2 && this.X) {
                    n2 = 3;
                }
                int n3 = 0;
                int n4 = this.cF;
                Object object2 = this;
                Object object3 = new et();
                object2 = (et)s.b.a("" + ((s)object2).j);
                if (object2 != null) {
                    object3 = object2;
                }
                if ((object2 = (fb)((et)object3).a(0)) != null && ((fb)object2).a <= -5) {
                    n3 = 35;
                    bx2.a(fa.db, this.aY, this.aZ - 6, 3);
                } else {
                    if (!this.cV) {
                        bx2.a(fa.db, this.aY, this.aZ, 3);
                    }
                    if (this.cV) {
                        bx2.a(fa.dd, 0, (n4 != 0 ? 2 : 0) * 17 + fu.aj / 2 % 2 * 17, 28, 17, 0, this.aY + 1 + this.s, this.aZ + this.bk - 4, 3);
                    }
                }
                fe fe2 = bk.l(this.j);
                object2 = (et)s.b.a("" + this.j);
                if (object2 != null && fe2 != null && fe2.a != null) {
                    ((fb)object).a(bx2, ((fb)object).a(this.ce, n2, this.V), this.aY, this.aZ - n3, this.W, fe2.a);
                }
                this.g(bx2, this.aY, this.aZ);
                return;
            }
        }
        catch (Exception exception) {}
    }

    public final void a() {
        av av2 = this;
        et et2 = new et();
        Object object = (et)s.b.a("" + av2.j);
        if (object != null) {
            et2 = object;
        }
        object = null;
        if (et2.c() > 0) {
            object = (fb)et2.a(0);
            int n2 = av2.U;
            if (av2.k == 2 && av2.X) {
                n2 = 3;
            }
            av2.ce = (byte)((av2.ce + 1) % ((fb)object).a((int)n2, (int)av2.V).a.length);
            if (av2.ek == 0) {
                av2.ek = ((fb)object).a((int)3, (int)av2.V).a.length;
            }
        }
        try {
            super.a();
            int n3 = fu.q.a(this.aY + this.bb, this.aZ + this.bc);
            this.g(this.M, n3);
            if (this.w != null) {
                if (fa.c(this.aY, this.aZ, this.bf, this.bg) <= 10) {
                    this.v.b(0);
                }
                this.F = this.w.aY;
                this.G = this.w.aZ;
                this.q = this.w.aY;
                this.r = this.w.aZ;
            }
            ++this.dV;
            switch (this.k) {
                case 0: {
                    this.f_();
                    break;
                }
                case 1: {
                    this.U = (byte)2;
                    this.g();
                    break;
                }
                case 2: {
                    this.i();
                    break;
                }
                case 3: {
                    this.U = (byte)2;
                    this.g_();
                    break;
                }
                case 4: {
                    this.U = 0;
                    this.h_();
                }
            }
            if (this.k != this.l) {
                this.l = this.k;
                return;
            }
        }
        catch (Exception exception) {}
    }

    protected final void g_() {
        this.bi = this.w.bi;
        this.bf = this.w.aY;
        this.bg = this.w.aZ;
        this.d(this.bf, this.bg);
        this.h();
        if (fa.c(this.aY, this.aZ, this.F, this.G) < 40 && this.w.cF != 2) {
            this.a((byte)0);
        }
    }

    protected final void i() {
        this.bi = 12;
        if (this.Q != null && this.Q.c() > 0) {
            Object object = (bf)this.Q.a(0);
            object = fa.a(((bf)object).a, ((bf)object).b);
            if (object == null) {
                this.cU = false;
                this.a((byte)4);
                return;
            }
            if (fa.c(this.aY + this.bb, this.aZ + this.bc, ((fa)object).aY, ((fa)object).aZ) > 30 && !this.X && ((fa)object).br > 0) {
                this.bf = ((fa)object).aY;
                this.bg = ((fa)object).aZ;
                this.d(this.bf, this.bg);
                this.h();
                this.U = (byte)2;
            } else {
                this.X = true;
            }
            ++this.ej;
            if (this.ej > this.ek && this.X) {
                try {
                    this.d(((fa)object).aY, ((fa)object).aZ);
                    switch (this.m) {
                        case 11: {
                            int n2 = 0;
                            while (n2 < this.Q.c()) {
                                fa fa2;
                                bf bf2 = (bf)this.Q.a(n2);
                                if (bf2 != null && (fa2 = fa.a(bf2.a, bf2.b)) != null) {
                                    cn.a(15, this, fa2, this.aY, this.aZ, -1 * bf2.c, (short)163, 163, 24);
                                }
                                ++n2;
                            }
                            break;
                        }
                        case 12: {
                            int n3 = 0;
                            while (n3 < this.Q.c()) {
                                fa fa3;
                                bf bf3 = (bf)this.Q.a(n3);
                                if (bf3 != null && (fa3 = fa.a(bf3.a, bf3.b)) != null) {
                                    cn.a(57, 21, fa3.aY, fa3.aZ);
                                    cn.a("-" + bf3.c, fa3.aY, fa3.aZ - fa3.be, 2, fa3.ct);
                                }
                                ++n3;
                            }
                            break;
                        }
                    }
                }
                catch (Exception exception) {}
                this.ej = 0;
                this.X = false;
                this.a((byte)4);
            }
        }
    }

    protected final void f_() {
        this.bi = 1;
        if (this.cF == 1) {
            if (this.dV > this.A || ak.f(16) == 0 || fa.c(this.aY + this.bb, this.aZ + this.bc, this.F, this.G) >= this.C) {
                this.dV = 0;
                this.cF = 0;
                this.U = 0;
                this.bb = 0;
                this.bc = 0;
            }
        } else if (this.cF == 0) {
            this.bb = 0;
            this.bc = 0;
            if (this.dV > this.A / 2 || ak.f(12) == 0) {
                this.dV = 0;
                this.cF = 1;
                this.U = (byte)2;
                this.cG = ak.f(4);
                this.c(this.bi);
            }
        }
        if (this.w != null) {
            if (this.w.cF == 1 && fa.c(this.aY, this.aZ, this.q, this.r) > 40) {
                this.a((byte)1);
            }
            if (this.w.cF == 0 && fa.c(this.aY, this.aZ, this.q, this.r) > this.C << 1) {
                this.a((byte)3);
                return;
            }
        } else {
            int n2 = fa.c(this.aY, this.aZ, cn.g.aY, cn.g.aZ);
            if (n2 < 80 && n2 > 40 && ak.f(6) == 0) {
                this.a((byte)6);
            }
        }
    }

    public final void c(int n2) {
        int n3 = ak.g(3);
        if (ak.e(n3) > 1) {
            --n2;
        }
        switch (this.cG) {
            case 1: {
                this.bc = -n2;
                this.bb = n3;
                break;
            }
            case 0: {
                this.bc = n2;
                this.bb = n3;
                break;
            }
            case 2: {
                this.bc = n3;
                this.bb = -n2;
                break;
            }
            case 3: {
                this.bc = n3;
                this.bb = n2;
            }
        }
        if (this.bb == 0 && ak.f(3) == 0) {
            this.dV = 0;
            this.cF = 0;
            this.bb = 0;
            this.bc = 0;
            this.U = 0;
        }
        this.cG = this.bb > 0 ? 3 : 2;
        this.V = (byte)(this.aZ > this.bg ? 1 : 0);
        this.W = (byte)(this.aY - this.bf > 0 ? 0 : 2);
        this.W = 0;
        if (this.cG == 3) {
            this.W = 2;
            return;
        }
        if (this.cG != 2) {
            if (this.cG == 0) {
                this.V = 0;
                return;
            }
            if (this.cG == 1) {
                this.V = 1;
            }
        }
    }

    protected final void g() {
        this.bi = this.w.bi;
        this.cF = 1;
        if (fa.c(this.o, this.p, this.q, this.r) > 40) {
            eo eo2 = new eo(this.q, this.r);
            this.o = this.q;
            this.p = this.r;
            this.v.a(eo2);
        } else if (fa.c(this.aY, this.aZ, this.F, this.G) < 40) {
            this.v.d();
            this.a((byte)4);
        }
        if (this.v.a(0) != null) {
            this.bf = ((eo)this.v.a((int)0)).a;
            this.bg = ((eo)this.v.a((int)0)).b;
            this.d(this.bf, this.bg);
            this.h();
        }
    }

    private void d(int n2, int n3) {
        this.V = (byte)(this.aZ > n3 ? 1 : 0);
        this.W = (byte)(this.aY - n2 > 0 ? 0 : 2);
        this.W = 0;
        if (this.cG == 3) {
            this.W = 2;
            return;
        }
        if (this.cG != 2) {
            if (this.cG == 0) {
                this.V = 0;
                return;
            }
            if (this.cG == 1) {
                this.V = 1;
            }
        }
    }
}

