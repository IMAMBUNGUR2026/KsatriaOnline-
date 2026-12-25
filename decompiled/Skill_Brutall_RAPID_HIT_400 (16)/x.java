/*
 * Decompiled with CFR 0.152.
 */
public final class x
extends p {
    private int j = 50;
    private int k;
    public static et a = new et("PaintInfoGameScr VecSelectChar");
    private int[][] l = dx.a(3, 2);
    private boolean m = false;
    private boolean n = false;
    public static int b = -1;
    public static boolean g = false;
    public static boolean h = false;
    public static boolean i = false;
    private bt o;
    private byte[] p;
    private byte q;
    private bm r;
    private int s;

    public x() {
        byte[] byArray = new byte[4];
        byArray[1] = 1;
        byArray[2] = 2;
        byArray[3] = 1;
        this.p = byArray;
        this.q = 0;
        this.r = null;
        this.s = 0;
        if (!fu.B) {
            this.aa = new bt(df.Z, 0);
        }
        this.o = new bt(df.bS, 1);
        if (fu.B) {
            this.o.a(cf.q.a / 2, fu.Y - cf.q.b / 2, cf.q, this.o.a);
        }
        this.Y = this.o;
    }

    public final void c() {
        this.s = 0;
        this.r = null;
        this.m = false;
        this.n = false;
        bq.k = false;
        cn.j.d();
        super.c();
        g = false;
        fu.A.a();
        cf.a(dx.b[fu.I][0]);
        fu.O = 0L;
    }

    public final void b(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.g();
                break;
            }
            case 1: {
                fu.b.c();
                l.a().c();
                cn.g = new bq(0, 0, "unname", 0, 0);
            }
        }
        super.b(n2, n3);
    }

    public final void b() {
        this.o.a = df.bS;
    }

    public final void a(bx bx2) {
        gc.a(bx2);
        if (bs.m != null) {
            bx2.a(bs.m, fu.Z, fu.aa - 60, 3);
        }
        gc.c(bx2);
        cf.a(bx2, dx.b[fu.I][0]);
        gc.d(bx2);
        gc.b(bx2);
        int n2 = 0;
        while (n2 < 3) {
            if (n2 < a.c()) {
                bm bm2 = (bm)a.a(n2);
                bm2.c(bx2, -1);
                o.c.a(bx2, String.valueOf(df.ad) + bm2.by, bm2.aY, bm2.aZ - bm2.be - 10, 2, false);
                this.a(bx2, bm2.cB, bm2.aY, bm2.aZ - bm2.be, n2, bm2.cO);
            } else {
                this.a(bx2, df.ak, this.l[n2][0], this.l[n2][1], n2, null);
            }
            ++n2;
        }
        super.a(bx2);
        if (h) {
            bx2.a(0);
            bx2.c(0, 0, fu.X, fu.Y);
            if (bs.m != null) {
                bx2.a(bs.m, fu.Z, fu.aa - 16, 3);
                bx2.a(cg.an, 0, fu.aj % 12 << 4, 16, 16, 0, fu.Z, fu.aa + aq.b(bs.m.a) / 2 - 9, 3);
            }
        }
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
    }

    public final void a() {
        bm bm2;
        cn.r.e();
        if (bs.k < 20 && (bs.k += 4) > 20) {
            bs.k = 20;
        }
        if (this.s > 0) {
            ++this.s;
            if (this.s == 18) {
                this.r.ba = 0;
                this.r.cF = 1;
            }
        }
        if (!fu.B) {
            this.aa.a = this.k > a.c() - 1 ? df.ac : df.Z;
        }
        if (ah.k) {
            x x2 = this;
            bm2 = (bm)a.a(x2.k);
            co.b = true;
            b = bm2.ct;
            q.a().a((byte)0, b);
            eh.h = false;
            fu.d.c();
            x2.n = true;
            cn.q.a = -1;
            q.a().a((byte)1, (byte)2, (byte[])null);
            q.a().a((byte)1, (byte)1, (byte[])null);
            h = false;
            ah.k = false;
        }
        int n2 = 0;
        while (n2 < a.c()) {
            bm2 = (bm)a.a(n2);
            if (bm2.cF == 2) {
                bm2.dg.a(bm2);
            } else if (bm2.cF == 1) {
                ++bm2.ba;
                if (bm2.ba > bm2.cf.length - 1) {
                    bm2.ba = 0;
                }
                bm2.ce = bm2.cf[bm2.ba];
                if (this.m && !this.n) {
                    bm bm3 = (bm)a.a(this.k);
                    co.b = true;
                    b = bm3.ct;
                    q.a().a((byte)0, b);
                    eh.h = false;
                    fu.d.c();
                    this.n = true;
                    cn.q.a = -1;
                    q.a().a((byte)1, (byte)2, (byte[])null);
                    q.a().a((byte)1, (byte)1, (byte[])null);
                    h = false;
                    bv.b = 0L;
                    bv.c = false;
                    bv.a = false;
                    ah.k = false;
                }
                bm2.aZ += bm2.bc;
            } else {
                bm2.J();
            }
            bm2.K();
            ++n2;
        }
        gc.b();
        if (h && i) {
            this.g();
            i = false;
        }
    }

    public final void d() {
        if (h) {
            return;
        }
        if (!this.m) {
            if (fu.am[4]) {
                --this.k;
                fu.m();
            } else if (fu.am[6]) {
                ++this.k;
                fu.m();
            }
            this.k = cg.a(this.k, 2, true);
            super.d();
        }
    }

    public final void a(et et2) {
        a.d();
        a = et2;
        int n2 = 0;
        while (n2 < 3) {
            int n3 = fu.Z - 80 + n2 * 80;
            int n4 = fu.Y - 60 - n2 % 2 * 25;
            if (n2 < a.c()) {
                bm bm2 = (bm)a.a(n2);
                int n5 = fu.Z - 80 + n2 * 80;
                int n6 = fu.Y - 60 - n2 % 2 * 25;
                bm2.aY = n5;
                bm2.aZ = n6;
            }
            this.l[n2][0] = n3;
            this.l[n2][1] = n4;
            ++n2;
        }
    }

    private void a(bx bx2, String object, int n2, int n3, int n4, en en2) {
        o.c.a(bx2, (String)object, n2 - 1, n3 - 25, 2, false);
        o.c.a(bx2, (String)object, n2 + 1, n3 - 25, 2, false);
        o.c.a(bx2, (String)object, n2 - 1, n3 - 24, 2, false);
        o.c.a(bx2, (String)object, n2 + 1, n3 - 24, 2, false);
        o.c.a(bx2, (String)object, n2 - 1, n3 - 23, 2, false);
        o.c.a(bx2, (String)object, n2 + 1, n3 - 23, 2, false);
        o.c.a(bx2, (String)object, n2, n3 - 25, 2, false);
        o.c.a(bx2, (String)object, n2, n3 - 23, 2, false);
        o.f.a(bx2, (String)object, n2, n3 - 24, 2, false);
        if (en2 != null) {
            object = bk.i(en2.a);
            if (((fe)object).a != null) {
                int n5 = (o.f.a(en2.c) + 11) / 2;
                if (((fe)object).a != null) {
                    if (aq.b(((fe)object).a.a) / 18 == 3) {
                        if (fu.aj % 6 == 0) {
                            int n6 = this.p.length;
                            if (n6 == 0) {
                                n6 = 1;
                            }
                            this.q = (byte)((this.q + 1) % n6);
                        }
                        bx2.a(((fe)object).a, 0, this.p[this.q] * 18, 18, 18, 0, n2 - n5 + 6, n3 - 32, 3);
                    } else {
                        bx2.a(((fe)object).a, n2 - n5 + 6, n3 - 32, 3);
                    }
                    bw.r.a(n2 - n5 + 6, n3 - 32 - 1, en2.a(), 14, bx2, 0);
                }
                o.f.a(bx2, en2.c, n2 - n5 + 15, n3 - 32 - 6, 0, false);
                n3 -= 18;
            }
        }
        if (n4 == this.k && !this.m && !fu.B) {
            bx2.a(cg.ak, n2, n3 - 35 + fu.aj % 5, 3);
        }
    }

    public final void e() {
        if (h) {
            return;
        }
        if (fu.T && !this.m) {
            int n2 = 0;
            while (n2 < this.l.length) {
                if (fu.c(this.l[n2][0] - 5, this.l[n2][1] - 65, 50, 90)) {
                    this.k = n2;
                    this.g();
                    this.k = cg.a(this.k, 2, true);
                    fu.T = false;
                    break;
                }
                ++n2;
            }
        }
        super.e();
    }

    private void g() {
        if (this.k > a.c() - 1) {
            fu.j = new eq();
            fu.j.a((byte)this.k);
            return;
        }
        this.m = true;
        this.s = 1;
        this.r = (bm)a.a(this.k);
        this.r.cF = 2;
        this.r.ba = 0;
        this.r.t();
        this.r.dg.a(this.r.bx == 3 ? 16 : 1);
        this.r.cG = 0;
    }
}

