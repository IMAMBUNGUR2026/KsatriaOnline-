/*
 * Decompiled with CFR 0.152.
 */
public class s
extends au {
    public boolean a;
    public static el b = new el();
    public static byte[][][] c;
    public static byte[][][] d;
    public static byte[][][] e;
    public static byte[][][] f;
    public static byte[][][] g;
    protected eo[] h = new eo[]{new eo(13 * cs.l, 12 * cs.l), new eo(11 * cs.l, 21 * cs.l), new eo(22 * cs.l, 20 * cs.l), new eo(23 * cs.l, 16 * cs.l), new eo(16 * cs.l, 14 * cs.l), new eo(13 * cs.l, 22 * cs.l)};
    private boolean U;
    protected boolean i;
    protected byte j;
    protected byte k;
    protected byte l;
    protected byte m;
    protected int n;
    protected int o;
    protected int p;
    protected int q;
    protected int r;
    public int s;
    private int V = 6;
    public short t;
    public byte u;
    protected et v = new et("Pet wayPoint");
    protected fa w;
    public static el x;
    public static byte[] y;

    static {
        byte[][][] byArrayArray = new byte[5][][];
        byte[][] byArrayArray2 = new byte[3][];
        byte[] byArray = new byte[8];
        byArray[4] = 1;
        byArray[5] = 1;
        byArray[6] = 1;
        byArray[7] = 1;
        byArrayArray2[0] = byArray;
        byte[] byArray2 = new byte[8];
        byArray2[4] = 1;
        byArray2[5] = 1;
        byArray2[6] = 1;
        byArray2[7] = 1;
        byArrayArray2[1] = byArray2;
        byte[] byArray3 = new byte[8];
        byArray3[4] = 1;
        byArray3[5] = 1;
        byArray3[6] = 1;
        byArray3[7] = 1;
        byArrayArray2[2] = byArray3;
        byArrayArray[0] = byArrayArray2;
        byte[][] byArrayArray3 = new byte[3][];
        byte[] byArray4 = new byte[8];
        byArray4[4] = 1;
        byArray4[5] = 1;
        byArray4[6] = 1;
        byArray4[7] = 1;
        byArrayArray3[0] = byArray4;
        byte[] byArray5 = new byte[8];
        byArray5[4] = 1;
        byArray5[5] = 1;
        byArray5[6] = 1;
        byArray5[7] = 1;
        byArrayArray3[1] = byArray5;
        byte[] byArray6 = new byte[8];
        byArray6[4] = 1;
        byArray6[5] = 1;
        byArray6[6] = 1;
        byArray6[7] = 1;
        byArrayArray3[2] = byArray6;
        byArrayArray[1] = byArrayArray3;
        byArrayArray[2] = new byte[][]{{2, 2, 2, 2, 2, 3, 3, 3}, {2, 2, 2, 2, 2, 3, 3, 3}, {2, 2, 2, 2, 2, 3, 3, 3}};
        byArrayArray[3] = new byte[][]{{2, 2, 2, 2, 2, 3, 3, 3}, {2, 2, 2, 2, 2, 3, 3, 3}, {2, 2, 2, 2, 2, 3, 3, 3}};
        byte[][] byArrayArray4 = new byte[3][];
        byte[] byArray7 = new byte[8];
        byArray7[4] = 1;
        byArray7[5] = 1;
        byArray7[6] = 1;
        byArray7[7] = 1;
        byArrayArray4[0] = byArray7;
        byte[] byArray8 = new byte[8];
        byArray8[4] = 1;
        byArray8[5] = 1;
        byArray8[6] = 1;
        byArray8[7] = 1;
        byArrayArray4[1] = byArray8;
        byte[] byArray9 = new byte[8];
        byArray9[4] = 1;
        byArray9[5] = 1;
        byArray9[6] = 1;
        byArray9[7] = 1;
        byArrayArray4[2] = byArray9;
        byArrayArray[4] = byArrayArray4;
        c = byArrayArray;
        byte[][][] byArrayArray5 = new byte[5][][];
        byte[][] byArrayArray6 = new byte[3][];
        byte[] byArray10 = new byte[8];
        byArray10[4] = 1;
        byArray10[5] = 1;
        byArray10[6] = 1;
        byArray10[7] = 1;
        byArrayArray6[0] = byArray10;
        byte[] byArray11 = new byte[8];
        byArray11[4] = 1;
        byArray11[5] = 1;
        byArray11[6] = 1;
        byArray11[7] = 1;
        byArrayArray6[1] = byArray11;
        byte[] byArray12 = new byte[8];
        byArray12[4] = 1;
        byArray12[5] = 1;
        byArray12[6] = 1;
        byArray12[7] = 1;
        byArrayArray6[2] = byArray12;
        byArrayArray5[0] = byArrayArray6;
        byArrayArray5[1] = new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4}, {2, 2, 2, 3, 3, 3, 4, 4}, {2, 2, 2, 3, 3, 3, 4, 4}};
        byArrayArray5[2] = new byte[][]{{5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5, 1, 1}};
        byArrayArray5[3] = new byte[][]{{5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5, 1, 1}};
        byArrayArray5[4] = new byte[][]{{6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}};
        d = byArrayArray5;
        e = new byte[][][]{new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5}}, new byte[][]{{5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5, 1, 1}}, new byte[][]{{6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}}};
        byte[][][] byArrayArray7 = new byte[][][]{new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5}}, new byte[][]{{5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 1, 1}, {5, 5, 5, 5, 5, 5, 1, 1}}, new byte[][]{{6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}}};
        f = new byte[][][]{new byte[][]{{1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{5, 2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {5, 5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 5}}, new byte[][]{{6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}}};
        g = new byte[][][]{new byte[][]{{1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}, {1, 1, 1, 1, 1}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {2, 2, 2, 3, 3, 3, 4, 4, 3, 3}}, new byte[][]{{5, 2, 2, 2, 3, 3, 3, 4, 4, 3, 3}, {5, 5, 5, 5, 5, 5, 5}, {5, 5, 5, 5, 5, 5, 5}}, new byte[][]{{6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}, {6, 6, 6, 6, 6, 6, 6, 6}}};
        x = new el();
        byte[] byArray13 = new byte[6];
        byArray13[0] = 2;
        byArray13[1] = 1;
        byArray13[3] = 2;
        byArray13[5] = 1;
        y = byArray13;
    }

    public static s a(short s2, int n2, byte by2, byte by3) {
        s s3 = null;
        byte by4 = 0;
        by4 = y[s2];
        switch (by4) {
            case 0: {
                s3 = new fy(s2, n2, by2, by3, by4);
                break;
            }
            case 1: 
            case 2: {
                s3 = new gb(s2, n2, by2, by3, by4);
                break;
            }
            case 3: {
                s3 = new av(s2, n2, by2, by3, by4);
            }
        }
        return s3;
    }

    public static s a(fa fa2, short s2, byte by2, byte by3) {
        s s3 = null;
        byte by4 = 0;
        by4 = y[s2];
        switch (by4) {
            case 0: {
                s3 = new fy(fa2, s2, by2, by3, by4);
                break;
            }
            case 1: 
            case 2: {
                s3 = new gb(fa2, s2, by2, by3, by4);
                break;
            }
            case 3: {
                s3 = new av(fa2, s2, by2, by3, by4);
            }
        }
        return s3;
    }

    public s() {
    }

    public s(short s2, byte by2, byte by3, byte by4) {
        this.N = by2;
        this.j = by3;
        this.i = false;
        this.dh = new dh();
        this.u = by4;
        switch (this.u) {
            case 0: {
                this.z = d;
                return;
            }
            case 1: {
                this.z = e;
                return;
            }
            case 2: {
                this.z = f;
            }
        }
    }

    public final void c() {
        this.v.d();
    }

    public final void a(byte by2) {
        this.k = by2;
    }

    protected void f_() {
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
            s s2;
            int n2;
            if (this.w.cF == 1 && fa.c(this.aY, this.aZ, this.q, this.r) > 40) {
                n2 = 1;
                s2 = this;
                this.k = n2;
            }
            if (this.w.cF == 0 && fa.c(this.aY, this.aZ, this.q, this.r) > this.C << 1) {
                n2 = 3;
                s2 = this;
                this.k = (byte)n2;
                return;
            }
        } else {
            int n3 = fa.c(this.aY, this.aZ, cn.g.aY, cn.g.aZ);
            if (n3 < 80 && n3 > 40 && ak.f(6) == 0) {
                int n4 = 6;
                s s3 = this;
                this.k = (byte)n4;
            }
        }
    }

    protected void g() {
        this.bi = this.w.bi;
        this.cF = 1;
        if (fa.c(this.o, this.p, this.q, this.r) > 40) {
            eo eo2 = new eo(this.q, this.r);
            this.o = this.q;
            this.p = this.r;
            this.v.a(eo2);
        } else if (fa.c(this.aY, this.aZ, this.F, this.G) < 40) {
            this.v.d();
            int n2 = 4;
            s s2 = this;
            this.k = (byte)n2;
        }
        if (this.v.a(0) != null) {
            this.bf = ((eo)this.v.a((int)0)).a;
            this.bg = ((eo)this.v.a((int)0)).b;
            this.h();
        }
    }

    public final void h() {
        super.h();
        if (!(this.k == 3 || this.w.cG != 1 && this.w.cG != 0 || this.a)) {
            this.s += this.V;
            if (this.V > 0) {
                this.cG = 3;
            }
            if (this.V < 0) {
                this.cG = 2;
            }
            if (this.s + this.V >= 48 && this.V > 0 || this.s + this.V < -48 && this.V < 0) {
                this.V = -this.V;
            }
        }
    }

    public final void b(byte by2) {
        try {
            ((s)((Object)exception2)).m = by2;
            ((fa)((Object)exception2)).cU = true;
            ((au)((Object)exception2)).P = fu.ak;
            ((s)((Object)exception2)).n = 0;
            ((s)((Object)exception2)).U = false;
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    protected void i() {
        if (this.i) {
            this.i = false;
            int n2 = 4;
            v0.k = (byte)n2;
        }
    }

    protected void g_() {
        this.bi = this.w.bi;
        this.bf = this.w.aY;
        this.bg = this.w.aZ;
        this.h();
        if (fa.c(this.aY, this.aZ, this.F, this.G) < 40 && this.w.cF != 2) {
            byte by2;
            v0.k = by2 = 0;
        }
    }

    protected final void h_() {
        this.bb = 0;
        this.bc = 0;
        this.cF = this.u == 1 || this.u == 2 ? 1 : 0;
        if (this.w != null) {
            if (this.w.cF == 0) {
                byte by2;
                this.v.d();
                v0.k = by2 = 0;
                return;
            }
            if (this.w.cF == 1 && fa.c(this.aY, this.aZ, this.F, this.G) > 40) {
                byte by3;
                this.v.d();
                v1.k = by3 = 1;
            }
        }
    }

    public final void l() {
        if (this.Q != null && this.Q.c() > 0) {
            switch (this.m) {
                case 0: {
                    cn.a(10, this.aY, this.aZ);
                    int n2 = 0;
                    while (n2 < this.Q.c()) {
                        bf bf2 = (bf)this.Q.a(n2);
                        Object object = fa.a(bf2.a, bf2.b);
                        if (object != null && bf2.c > 0) {
                            cn.a("-" + bf2.c, ((fa)object).aY, ((fa)object).aZ - ((fa)object).be, 0, this.w.ct);
                        }
                        object = new et("Pet target");
                        ((et)object).a(bf2);
                        cn.a(89, this.w.ct, this.w.cu, (et)object);
                        ++n2;
                    }
                    ++this.n;
                    return;
                }
                case 1: {
                    cn.a(51, this.aY, this.aZ - 8);
                    int n3 = 0;
                    while (n3 < this.Q.c()) {
                        bf bf3 = (bf)this.Q.a(n3);
                        Object object = fa.a(bf3.a, bf3.b);
                        if (object != null && bf3.c > 0) {
                            cn.a("-" + bf3.c, ((fa)object).aY, ((fa)object).aZ - ((fa)object).be, 0, this.w.ct);
                        }
                        object = new et("Pet target2");
                        ((et)object).a(bf3);
                        cn.a(92, this.w.ct, this.w.cu, (et)object);
                        ++n3;
                    }
                    ++this.n;
                    return;
                }
                case 2: {
                    cn.a(50, this.ct, (byte)9, this.Q);
                    ++this.n;
                    return;
                }
                case 3: {
                    cn.a(91, this.ct, this.cu, this.Q);
                    ++this.n;
                    return;
                }
                case 4: {
                    cn.a(90, this.ct, this.cu, this.Q);
                    ++this.n;
                    return;
                }
                case 5: {
                    cn.a(81, this.aY, this.aZ - 20, 200, (short)0, (byte)0);
                    ++this.n;
                    return;
                }
                case 10: {
                    int n4 = 0;
                    while (n4 < this.Q.c()) {
                        bf bf4 = (bf)this.Q.a(n4);
                        fa fa2 = fa.a(bf4.a, bf4.b);
                        if (fa2 != null && bf4.c > 0) {
                            cn.a("-" + bf4.c, fa2.aY, fa2.aZ - fa2.be, 0, this.w.ct);
                        }
                        ++n4;
                    }
                    break;
                }
            }
        }
    }

    public void a() {
        try {
            super.a();
            s s2 = this;
            if (++s2.ba > s2.z[s2.cF][s2.cG > 2 ? 2 : s2.cG].length - 1) {
                s2.ba = 0;
                if (s2.cF == 3 || s2.cF == 2) {
                    s2.cF = 0;
                    s2.bb = 0;
                    s2.bc = 0;
                    s2.i = true;
                }
            }
            int n2 = fu.q.a(this.aY + this.bb, this.aZ + this.bc);
            this.g(this.M, n2);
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
            if ((this.u == 1 || this.u == 2) && this.cF != 0 && this.t < 50) {
                this.t = (short)(this.t + 3);
            }
            switch (this.k) {
                case 0: {
                    this.f_();
                    break;
                }
                case 1: {
                    this.g();
                    break;
                }
                case 2: {
                    this.i();
                    break;
                }
                case 3: {
                    this.g_();
                    break;
                }
                case 4: {
                    this.h_();
                    break;
                }
                case 6: {
                    byte by2;
                    s s3 = this;
                    this.bi = 3;
                    s3.cF = 1;
                    s3.bf = cn.g.aY;
                    s3.bg = cn.g.aZ;
                    s3.h();
                    if (fa.c(s3.aY, s3.aZ, s3.bf, s3.bg) >= 40) break;
                    v0.k = by2 = 0;
                }
            }
            if (this.k != this.l) {
                this.l = this.k;
                return;
            }
        }
        catch (Exception exception) {}
    }

    public final boolean a(fa fa2) {
        return this.w.equals(fa2);
    }
}

