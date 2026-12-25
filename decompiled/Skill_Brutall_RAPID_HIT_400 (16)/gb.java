/*
 * Decompiled with CFR 0.152.
 */
public final class gb
extends s {
    private byte U;
    private int V;
    private int W;
    private int X;
    private int ej;

    public gb(fa fa2, short s2, byte by2, byte by3, byte by4) {
        super(s2, by2, by3, by4);
        byte[] byArray = new byte[3];
        byArray[1] = 5;
        byArray[2] = 5;
        this.U = 0;
        this.V = 0;
        this.W = 0;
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
        this.t = (short)50;
        if (by3 == 3 || by3 == 9) {
            this.U = 0;
            return;
        }
        this.U = (byte)6;
    }

    public gb(short s2, int n2, byte by2, byte by3, byte by4) {
        super(s2, by2, by3, by4);
        byte[] byArray = new byte[3];
        byArray[1] = 5;
        byArray[2] = 5;
        this.U = 0;
        this.V = 0;
        this.W = 0;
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
        this.k = 0;
        this.A = ak.c(200, 250);
        this.M = 3;
        this.D = 10;
        this.O = 0;
        this.t = (short)50;
        if (by3 == 3 || by3 == 9) {
            this.U = 0;
            return;
        }
        this.U = (byte)6;
    }

    protected final void f_() {
        switch (this.u) {
            case 2: {
                this.bi = 1;
                if (this.cF == 1) {
                    if ((this.dV > this.A || fa.c(this.aY + this.bb, this.aZ + this.bc, this.F, this.G) >= this.C) && this.t >= 50) {
                        if (this.T > 20 && !this.cV) {
                            this.dV = 0;
                            this.bb = 0;
                            this.bc = 0;
                            this.cF = 0;
                            this.T = 0;
                        }
                        if (this.T <= 20) {
                            ++this.T;
                        }
                    }
                } else if (this.cF == 0) {
                    this.bb = 0;
                    this.bc = 0;
                    if (this.t >= 0) {
                        this.t = (short)(this.t - 5);
                    }
                    if (fu.aj % 30 == 0) {
                        this.cG = ak.f(4);
                    }
                    if (this.dV > this.A && this.t <= 0) {
                        this.dV = 0;
                        this.c(this.bi);
                        this.cF = 1;
                    }
                }
                if (this.w != null) {
                    if (this.w.cF == 1) {
                        if (fa.c(this.aY, this.aZ, this.q, this.r) <= 40) break;
                        this.a((byte)1);
                        return;
                    }
                    if (this.w.cF != 0 || fa.c(this.aY, this.aZ, this.q, this.r) <= this.C << 1) break;
                    this.a((byte)3);
                    return;
                }
                int n2 = fa.c(this.aY, this.aZ, cn.g.aY, cn.g.aZ);
                if (n2 >= 80 || n2 <= 40 || ak.f(6) != 0) break;
                this.a((byte)6);
                return;
            }
            case 1: {
                this.bi = 1;
                if (this.cF == 1) {
                    if (this.dV > this.A || ak.f(16) == 0 || fa.c(this.aY + this.bb, this.aZ + this.bc, this.F, this.G) >= this.C) {
                        this.dV = 0;
                        this.cF = 0;
                        this.bb = 0;
                        this.bc = 0;
                    }
                } else if (this.cF == 0) {
                    this.bb = 0;
                    this.bc = 0;
                    if (this.dV > this.A / 2 || ak.f(12) == 0) {
                        this.dV = 0;
                        this.cF = 1;
                        this.cG = ak.f(4);
                        this.c(this.bi);
                    }
                }
                if (this.w != null) {
                    if (this.w.cF == 1 && fa.c(this.aY, this.aZ, this.q, this.r) > 40) {
                        this.a((byte)1);
                    }
                    if (this.w.cF != 0 || fa.c(this.aY, this.aZ, this.q, this.r) <= this.C << 1) break;
                    this.a((byte)3);
                    return;
                }
                int n3 = fa.c(this.aY, this.aZ, cn.g.aY, cn.g.aZ);
                if (n3 >= 80 || n3 <= 40 || ak.f(6) != 0) break;
                this.a((byte)6);
            }
        }
    }

    public final void a(bx bx2) {
        try {
            this.f(bx2, this.aY, this.aZ);
            this.f(bx2);
            if (this.k == 1 && (this.cG == 1 || this.cG == 0)) {
                this.cG = this.cH;
            }
            fe fe2 = bk.l(this.j);
            if (fe2.a != null) {
                if (this.bd < 0) {
                    this.be = aq.b(fe2.a.a) / this.N;
                    this.bd = aq.a(fe2.a.a) / 2;
                }
                bx2.a(fa.db, this.aY + this.s, this.aZ - this.U, 3);
                if (this.cV && this.t <= 0) {
                    bx2.a(fe2.a, this.V, this.W, this.bd, this.be, this.cG > 2 ? 2 : 0, this.aY + this.s, this.aZ + this.bk + 8, 33);
                    bx2.a(fa.dd, 0, (this.cF != 0 ? 2 : 0) * 17 + fu.aj / 2 % 2 * 17, 28, 17, 0, this.aY + this.s, this.aZ + this.bk - 8, 3);
                } else {
                    bx2.a(fe2.a, this.V, this.W, this.bd, this.be, this.cG > 2 ? 2 : 0, this.aY + this.s, this.aZ - this.t, 33);
                }
            }
            this.e(bx2);
            this.g(bx2, this.aY, this.aZ);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    protected final void i() {
        this.bi = 12;
        if (this.Q != null && this.Q.c() > 0) {
            Object object = (bf)this.Q.a(this.n);
            object = fa.a(((bf)object).a, ((bf)object).b);
            if (object == null || ((fa)object).br <= 0) {
                this.cU = false;
                this.a((byte)4);
                return;
            }
            this.bf = ((fa)object).aY;
            this.bg = ((fa)object).aZ;
            this.h();
            if (fa.c(this.aY + this.bb, this.aZ + this.bc, ((fa)object).aY, ((fa)object).aZ) < 30) {
                if (this.t >= 15) {
                    this.t = (short)(this.t - 15);
                }
                this.ba = 4;
                if (this.t <= 15) {
                    this.l();
                    this.a((byte)4);
                    return;
                }
            } else if (this.t <= 50) {
                this.t = (short)(this.t + 5);
            }
        }
    }

    public final void a() {
        this.X = this.cF;
        if (this.X > this.z.length - 1) {
            this.X = 0;
        }
        if (this.ba > this.z[this.X][this.cG > 2 ? 2 : this.cG].length - 1) {
            this.ba = 0;
        }
        this.ej = this.z[this.X][this.cG > 2 ? 2 : this.cG][this.ba] / 3;
        this.V = (this.ej > 1 ? 1 : this.ej) * this.bd;
        this.ej = this.z[this.X][this.cG > 2 ? 2 : this.cG][this.ba];
        this.W = this.ej % 3 * this.be;
        if (this.V == -1) {
            this.V = 0;
        }
        if (this.W == -1) {
            this.W = 0;
        }
        if (this.t <= 0) {
            this.W = 0;
            this.V = 0;
        }
        if ((this.bb < 0 && this.bc > 0 || this.bb > 0 && this.bc > 0) && this.k == 0 && this.t >= 30) {
            this.ba = 3;
            this.bb = this.bb < 0 ? -3 : 3;
            this.bc = this.bc < 0 ? -3 : 3;
        }
        super.a();
    }
}

