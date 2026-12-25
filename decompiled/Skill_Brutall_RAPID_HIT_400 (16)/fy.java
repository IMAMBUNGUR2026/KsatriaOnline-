/*
 * Decompiled with CFR 0.152.
 */
public final class fy
extends s {
    public fy(fa fa2, short s2, byte by2, byte by3, byte by4) {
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
        this.C = 60;
        this.cG = 0;
        this.bi = 4;
        this.cF = 0;
        this.k = 0;
        this.A = ak.c(50, 70);
        this.M = 0;
        this.D = 30;
        this.O = 0;
    }

    public fy(short s2, int n2, byte by2, byte by3, byte by4) {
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
        this.C = 120;
        this.cG = 0;
        this.bi = 4;
        this.cF = 0;
        this.k = 0;
        this.A = ak.c(50, 70);
        this.M = 3;
        this.D = 200;
        this.O = 0;
    }

    public final void a(bx bx2) {
        try {
            int n2;
            this.f(bx2, this.aY, this.aZ);
            this.f(bx2);
            fe fe2 = bk.l(this.j);
            if (this.k == 1 && (this.cG == 1 || this.cG == 0)) {
                this.cG = this.cH;
            }
            if ((n2 = this.cF) > this.z.length - 1) {
                n2 = 0;
            }
            if (this.ba > this.z[n2][this.cG > 2 ? 2 : this.cG].length - 1) {
                this.ba = 0;
            }
            if (fe2.a != null) {
                if (this.bd < 0) {
                    this.be = aq.b(fe2.a.a) / this.N;
                    this.bd = aq.a(fe2.a.a) / 2;
                }
                int n3 = 0;
                int n4 = 0;
                n3 = this.z[n2][this.cG > 2 ? 2 : this.cG][this.ba] / 3 * this.bd;
                n4 = this.z[n2][this.cG > 2 ? 2 : this.cG][this.ba] % 3 * this.be;
                if (this.cV) {
                    bx2.a(fe2.a, n3, n4, this.bd, this.be, this.cG > 2 ? 2 : 0, this.aY + this.s, this.aZ + this.bk + 4, 33);
                    bx2.a(fa.dd, 0, (n2 != 0 ? 2 : 0) * 17 + fu.aj / 2 % 2 * 17, 28, 17, 0, this.aY + 1 + this.s, this.aZ + this.bk - 4, 3);
                } else {
                    bx2.a(fe2.a, n3, n4, this.bd, this.be, this.cG > 2 ? 2 : 0, this.aY + this.s, this.aZ, 33);
                }
            }
            this.e(bx2);
            this.g(bx2, this.aY, this.aZ);
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            exception2.toString();
            return;
        }
    }

    protected final void i() {
        if (this.dn == null) {
            this.dn = new dp(2);
        }
        this.bi = 9;
        if (this.Q != null && this.Q.c() > 0) {
            bf bf2 = (bf)this.Q.a(this.n);
            fa fa2 = fa.a(bf2.a, bf2.b);
            if (fa2 == null) {
                this.cU = false;
                return;
            }
            if (fa.c(this.aY + this.bb, this.aZ + this.bc, fa2.aY, fa2.aZ) > this.D && fa2.br > 0) {
                this.bf = fa2.aY;
                this.bg = fa2.aZ;
                this.h();
                return;
            }
            if (fu.ak - this.P > (long)this.O) {
                this.cQ = bf2.a;
                bf2.g = this.dn;
                this.t();
                this.l();
                this.O = 200;
                this.P = fu.ak;
                if (this.m == 2) {
                    if (this.n >= this.Q.c() - 1) {
                        this.i = false;
                        this.a((byte)4);
                        this.n = 0;
                        return;
                    }
                } else if (this.m == 5 && this.n == 3) {
                    this.i = false;
                    this.a((byte)4);
                    this.n = 0;
                }
            }
        }
    }
}

