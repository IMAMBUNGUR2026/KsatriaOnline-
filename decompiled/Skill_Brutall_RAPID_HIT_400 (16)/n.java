/*
 * Decompiled with CFR 0.152.
 */
public final class n
extends p {
    private static n g;
    private byte h = (byte)-1;
    public byte a = 1;
    private dr i;
    private int j = 1;
    private short k;
    private long l;
    private long m;
    private long n;
    private long o;
    public boolean b;
    private bt p;
    private int q;
    private int r;
    private long s = 0L;

    public static n b() {
        if (g == null) {
            g = new n();
        }
        return g;
    }

    public final void a(short s2) {
        this.b = false;
        this.Y = null;
        this.Z = null;
        this.aa = this.p = new bt(df.gj, -1, this);
        this.o = dx.a();
        this.k = s2;
        this.n = this.o + (long)(s2 * 1000);
        this.q = 0;
        this.r = (fu.Y << 1) / 3;
        this.j = 0;
        this.h = (byte)50;
        this.i = new dr(this.h, 0, this.r, 0, 0, 1, 0);
        this.s = s2 * 1000 / (fu.X + 120);
    }

    public final void a() {
        cs.a(this.o, (int)this.k);
        gc.b();
        n n2 = this;
        this.m = dx.a();
        if (!n2.b) {
            if (n2.m - n2.l >= n2.s) {
                ++n2.j;
                n2.l = n2.m;
            }
            if (n2.n - dx.a() <= 0L) {
                n2.n = dx.a() + 20000L;
                q.a().l(n2.a);
            }
        } else {
            n2.j += 2;
            if (0 + n2.j >= fu.X) {
                n2.n = dx.a() + 20000L;
                q.a().l(n2.a);
            }
        }
        if (n2.i != null) {
            n2.i.a();
            n2.i.h = n2.j;
        }
        if (this.b || this.n - dx.a() <= 10000L) {
            this.aa = null;
        }
        cn.g.bk = 0;
        cn.g.cF = 0;
        cn.g.aY = 0 + this.j + 30;
        cn.g.aZ = this.r - 40;
        cn.g.cG = 3;
        cn.g.J();
        super.a();
    }

    public final void a(bx bx2) {
        if (fu.a != this) {
            return;
        }
        bx2.a(-13286542);
        bx2.c(0, 0, fu.X, fu.Y);
        gc.f(bx2);
        bx bx3 = bx2;
        n n2 = this;
        if (n2.i != null) {
            n2.i.a(bx3);
        }
        cn.g.c(bx2, -1);
        gc.e(bx2);
        super.a(bx2);
    }

    public final void c() {
        this.c = fu.c;
        super.c();
        fu.n();
        cn.r.m();
    }

    public final void d() {
        super.d();
    }

    public final void e() {
        super.e();
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                q.a().l((byte)2);
            }
        }
    }
}

