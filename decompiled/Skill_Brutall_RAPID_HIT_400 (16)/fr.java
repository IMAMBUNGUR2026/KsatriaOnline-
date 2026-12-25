/*
 * Decompiled with CFR 0.152.
 */
public final class fr
extends cg {
    public boolean a;
    private et g;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private static int p;
    private static int q;
    private static int r;
    private static int s;
    private int t;
    private int u;
    private String v = "";
    private String[] w;
    public ei b;
    public static boolean c;
    private static boolean x;
    private static boolean y;
    private static boolean z;
    public static byte d;
    private et A;
    public static fa e;
    private int B;
    private int C;
    public static int f;
    private byte D;
    private byte E = 0;
    private int F;
    private int G;
    private boolean H = false;
    private int I;
    private boolean J = false;
    private bt K;
    private bt L;
    private int M;
    private int N;
    private int O;
    private int P;
    private int Q;
    private int[] R = new int[3];
    private boolean S;
    private boolean T;
    private int U;
    private int V;
    private int W;
    private int X;

    static {
        c = false;
        x = false;
        y = true;
        z = true;
        e = null;
    }

    public final void a(et et2, int n2, String object, boolean n3, et object2) {
        z = false;
        this.H = false;
        this.U = 0;
        this.b = null;
        this.Z = null;
        d = 0;
        x = n3;
        this.A = object2;
        this.i = 0;
        if (x && (this.A == null || this.A.c() == 0)) {
            return;
        }
        this.v = object;
        c = false;
        this.h = 0;
        this.t = n2;
        if (et2 == null || et2.c() == 0) {
            return;
        }
        this.g = et2;
        this.a = true;
        if (n2 == -1) {
            this.g.a(new bt(df.aa, 1, this));
            this.o = 0;
            this.l = 60;
            this.m = 60;
            n2 = 0;
            while (n2 < et2.c()) {
                object = (bt)et2.a(n2);
                n3 = o.k.a(((bt)object).a);
                if (n3 > this.l - 8) {
                    ((bt)object).b = o.d.a(((bt)object).a, this.l - 8);
                }
                ++n2;
            }
            this.O = et2.c() * this.l - 1;
            if (this.O > fu.X - 2) {
                this.O = fu.X - 2;
            }
            this.j = fu.Z - this.O / 2;
            if (this.j < 1) {
                this.j = 1;
            }
            this.k = fu.Y - this.m - (fu.ab + 1);
            if (fu.B) {
                this.k -= 3;
            }
            this.k += 27;
            this.n = this.k;
            r = this.g.c() * this.l - fu.X;
            if (r < 0) {
                r = 0;
            }
            p = 0;
            q = 0;
            s = 50;
        } else {
            if (x) {
                e = (fa)this.A.a(0);
            }
            this.l = fu.ab;
            if (fu.B) {
                this.l = 32;
            }
            this.u = fu.Y / 4 * 3 / this.l - (n3 != 0 ? 2 : 1);
            if (fu.B) {
                ++this.u;
            }
            this.O = fu.X / 3;
            if (this.O < o.f.a((String)object) + 30) {
                this.O = o.f.a((String)object) + 30;
            }
            this.o = fu.ab;
            if (n3 != 0) {
                this.o += this.l;
            }
            n2 = 120;
            int n4 = 30;
            if (n3 != 0) {
                n4 = 50;
            }
            n3 = 0;
            while (n3 < et2.c()) {
                object2 = (bt)et2.a(n3);
                int n5 = o.f.a(((bt)object2).a) + n4;
                if (n5 > n2) {
                    n2 = n5;
                }
                ++n3;
            }
            if (this.O < n2) {
                this.O = n2;
            }
            if (this.O > fu.X) {
                this.O = fu.X;
            }
            p = 0;
            q = 0;
            bt bt2 = null;
            bt2 = fu.B ? new bt(df.aa, 1, this) : new bt(df.ag, 1, this);
            if (et2.c() > this.u) {
                this.m = this.u * this.l + 8;
                r = (et2.c() - this.u) * this.l;
            } else {
                this.m = et2.c() * this.l + 8;
                r = 0;
            }
            this.i();
            this.n = this.k;
            if (fu.B) {
                bt2.a(this.j + this.O - 11, this.k - this.o + fu.ab / 2 - 2, cf.t, "");
            }
            this.Z = bt2;
        }
        if (fu.B) {
            this.h = -1;
        }
        z = true;
        this.h();
    }

    public final void b(et et2, int n2, String string, boolean n3, et et3) {
        this.H = true;
        z = false;
        this.U = 0;
        this.b = null;
        this.Z = null;
        d = 0;
        x = false;
        this.A = null;
        this.i = 0;
        if (x && (this.A == null || this.A.c() == 0)) {
            return;
        }
        this.v = string;
        c = false;
        this.h = 0;
        this.t = 2;
        if (et2.c() == 0) {
            return;
        }
        this.g = et2;
        this.a = true;
        if (x) {
            e = (fa)this.A.a(0);
        }
        this.l = fu.ab;
        if (fu.B) {
            this.l = 32;
        }
        this.u = fu.Y / 4 * 3 / this.l - 1;
        if (fu.B) {
            ++this.u;
        }
        this.O = fu.X / 3;
        if (this.O < o.f.a(string) + 30) {
            this.O = o.f.a(string) + 30;
        }
        this.o = fu.ab;
        n2 = 120;
        int n4 = 0;
        while (n4 < et2.c()) {
            bt bt2 = (bt)et2.a(n4);
            n3 = o.f.a(bt2.a) + 30;
            if (n3 > n2) {
                n2 = n3;
            }
            ++n4;
        }
        if (this.O < n2) {
            this.O = n2;
        }
        if (this.O > fu.X) {
            this.O = fu.X;
        }
        p = 0;
        q = 0;
        bt bt3 = null;
        bt3 = fu.B ? new bt(df.aa, 1, this) : new bt(df.ag, 1, this);
        if (et2.c() > this.u) {
            this.m = this.u * this.l + 8;
            r = (et2.c() - this.u) * this.l;
        } else {
            this.m = et2.c() * this.l + 8;
            r = 0;
        }
        this.i();
        this.n = this.k;
        if (fu.B) {
            bt3.a(this.j + this.O - 11, this.k - this.o + fu.ab / 2 - 2, cf.t, "");
        }
        this.Z = bt3;
        if (fu.B) {
            this.h = -1;
        }
        z = true;
        this.h();
    }

    public final void a(et et2, int n2, int n3, int n4, String object) {
        z = false;
        this.H = false;
        this.U = 0;
        this.Z = null;
        this.b = null;
        x = false;
        this.A = null;
        this.v = object;
        c = false;
        d = 0;
        this.h = 0;
        this.B = n3;
        this.C = n4;
        this.t = 2;
        this.a = true;
        this.g = new et("Menu2 menuItem2");
        this.l = fu.ab;
        if (fu.B) {
            this.l = 32;
        }
        this.u = fu.Y / 4 * 3 / this.l - 1;
        if (fu.B) {
            ++this.u;
        }
        this.O = fu.X / 3;
        this.o = this.l;
        n2 = 120;
        if (120 < o.f.a((String)object) + 30) {
            n2 = o.f.a((String)object) + 30;
        }
        n3 = 0;
        while (n3 < et2.c()) {
            bt bt2 = (bt)et2.a(n3);
            object = new bt(bt2.a, 2, this);
            n4 = o.f.a(bt2.a) + 20;
            if (n4 > n2) {
                n2 = n4;
            }
            this.g.a(object);
            ++n3;
        }
        bt bt3 = null;
        bt3 = fu.B ? new bt(df.aa, 1, this) : new bt(df.ag, 1, this);
        this.O = n2;
        if (this.O > fu.X) {
            this.O = fu.X;
        }
        if (this.g.c() > this.u) {
            this.m = this.u * this.l + 8;
            r = (this.g.c() - this.u) * this.l;
        } else {
            this.m = this.g.c() * this.l + 8;
            r = 0;
        }
        p = 0;
        q = 0;
        this.i();
        this.n = this.k;
        if (fu.B) {
            bt3.a(this.j + this.O - 11, this.k - this.o + fu.ab / 2 - 2, cf.t, "");
        }
        this.Z = bt3;
        if (fu.B) {
            this.h = -1;
        }
        z = true;
        this.h();
    }

    public final void a(et et2, String string, int n2, byte by2, boolean bl2, int n3) {
        z = false;
        this.H = false;
        this.U = 0;
        this.Z = null;
        d = 1;
        this.i = 0;
        this.v = string;
        c = false;
        x = false;
        this.C = n2;
        f = n2;
        this.D = by2;
        this.I = n3;
        this.h = 0;
        this.g = et2 == null || et2.c() == 0 ? new et("Menu2 menuItem3") : et2;
        this.a = true;
        this.l = fu.ab;
        if (fu.B) {
            this.l = 32;
        }
        this.u = 0;
        this.O = fu.X - 10;
        if (this.O > 300) {
            this.O = 300;
        }
        this.w = o.i.a(string, this.O - 20);
        this.o = fu.ab;
        p = 0;
        q = 0;
        int n4 = this.w.length;
        if (!bl2) {
            this.g.a(new bt(df.aa, 1, this));
        } else if (n4 == 1) {
            n4 = 2;
        }
        this.m = (n4 + 2) * fu.ac + ((this.g.c() - 1) / 2 + 1) * (bt.k + 5) + 5;
        r = 0;
        this.j = fu.Z - this.O / 2;
        this.n = this.k = fu.Y - this.m - 10;
        this.b = new ei();
        this.b.a(string, 0, this.j + 10, this.k + 10 + fu.ac, this.O - 20, o.j);
        fr fr2 = this;
        int n5 = fr2.g.c();
        if (n5 == 1) {
            fr2.M = fr2.j + fr2.O / 2;
            fr2.N = 0;
        } else {
            fr2.N = 20;
            fr2.M = fr2.j + fr2.O / 2 - fr2.N / 2 - bt.j / 2;
        }
        n2 = 0;
        while (n2 < n5) {
            bt bt2 = (bt)fr2.g.a(n2);
            if (n5 == 3 && n2 == 2) {
                bt2.a(fr2.j + fr2.O / 2, fr2.k + fr2.m - bt.k - (n5 - 1) / 2 * (bt.k + 5) + 7 + n2 / 2 * (bt.k + 5), null, bt2.a);
            } else {
                bt2.a(fr2.M + n2 % 2 * (bt.j + fr2.N), fr2.k + fr2.m - bt.k - (n5 - 1) / 2 * (bt.k + 5) + 7 + n2 / 2 * (bt.k + 5), null, bt2.a);
            }
            if (n2 == 0) {
                bt2.g = true;
            }
            ++n2;
        }
        if (fu.B) {
            this.h = -1;
        }
        z = true;
        this.h();
    }

    public final void b() {
        this.J = cf.I;
        this.E = 1;
        z = false;
        this.H = false;
        this.U = 0;
        this.Z = null;
        d = (byte)2;
        this.i = 0;
        this.v = "";
        c = false;
        x = false;
        this.h = 0;
        this.O = fu.X - 40;
        this.a = true;
        this.l = 40;
        p = 0;
        q = 0;
        this.F = 0;
        this.m = 40;
        this.G = (byte)(this.O / this.m);
        this.g = new et("Menu2 menuItems");
        bt bt2 = new bt(df.cJ, 3, 2, (cg)this);
        bt bt3 = new bt(df.cv, 4, 4, (cg)this);
        bt bt4 = new bt(df.cu, 5, 3, (cg)this);
        bt bt5 = new bt(df.ep, 6, 0, (cg)this);
        bt bt6 = new bt(df.be, 7, 1, (cg)this);
        this.L = new bt(df.gm, 14, 10, (cg)this);
        this.K = new bt(String.valueOf(df.cU) + "/" + df.cT, 8, 5, (cg)this);
        bt bt7 = new bt(df.dJ, 11, 9, (cg)this);
        bt bt8 = new bt(df.cH, 12, 8, (cg)this);
        this.g.a(this.L);
        this.g.a(bt5);
        this.g.a(bt6);
        if (cn.g.cO != null) {
            bt5 = new bt(df.eF, 9, 6, (cg)this);
            this.g.a(bt5);
        }
        if (bq.N != null) {
            bt5 = new bt(df.aT, 10, 7, (cg)this);
            this.g.a(bt5);
        }
        this.g.a(bt2);
        this.g.a(bt4);
        this.g.a(bt7);
        this.g.a(bt3);
        this.g.a(this.K);
        this.g.a(bt8);
        if (this.G > this.g.c()) {
            this.G = this.g.c();
        }
        this.O = this.G * this.m;
        r = 0;
        this.j = !this.J ? fu.Z - this.O / 2 : 20;
        this.n = this.k = fu.Y - 40;
        if (fu.B) {
            this.h = -1;
        }
        z = true;
        int n2 = 0;
        while (n2 < this.g.c()) {
            bt2 = (bt)this.g.a(n2);
            bt2.b(this.j + this.m / 2 + n2 * this.m, this.k + this.m / 2, cf.y[bt2.f], bt2.a, 0, -32);
            ++n2;
        }
        r = (this.g.c() - this.G) * this.m;
        this.h = -1;
        this.h();
    }

    private void h() {
        int n2 = 0;
        while (n2 < this.R.length) {
            this.R[n2] = 0;
            ++n2;
        }
        this.P = 0;
        this.Q = 0;
        this.S = false;
        this.T = false;
        this.U = 0;
        this.V = 0;
    }

    private void i() {
        switch (this.t) {
            case 0: {
                this.j = 2;
                this.k = fu.Y - fu.ab - this.m - 2;
                if (!fu.B) break;
                this.k += fu.ab;
                return;
            }
            case 1: {
                this.j = fu.X - this.O - 2;
                this.k = fu.Y - fu.ab - this.m - 2;
                if (!fu.B) break;
                this.k += fu.ab;
                return;
            }
            case 2: 
            case 4: {
                this.j = fu.Z - this.O / 2;
                this.k = fu.Y / 2 - this.m / 2 - 2 + this.l / 2 + 6;
                return;
            }
            case 3: {
                this.j = 2;
                this.k = 2;
            }
        }
    }

    public final void a(int n2, int n3) {
        Object object = bw.V;
        switch (n2) {
            case 0: {
                this.a = false;
                object = (bt)this.g.a(this.h);
                fr.a((bt)object);
                break;
            }
            case 2: {
                q.a().b((short)this.C, (byte)this.B, (byte)this.h);
                this.a = false;
                fu.T = false;
                break;
            }
            case 3: {
                this.a = false;
                cn.b().j();
                break;
            }
            case 4: {
                this.a = false;
                cn.b().D.a();
                break;
            }
            case 5: {
                this.a = false;
                cn.b().C.a();
                break;
            }
            case 6: {
                this.a = false;
                bg.a.a();
                break;
            }
            case 7: {
                cn.b().B.a();
                break;
            }
            case 8: {
                bg.b.a();
                break;
            }
            case 9: {
                bg.c.a();
                break;
            }
            case 10: {
                cn.b().y.a();
                break;
            }
            case 11: {
                q.a().g((byte)-56);
                fu.a(df.aH);
                break;
            }
            case 12: {
                cn.g.N();
                l.a().c();
                fu.b.c();
                cn.g = new bq(0, 0, "unname", 0, 0);
                break;
            }
            case 20: {
                break;
            }
            case 1: {
                this.f();
                break;
            }
            case 13: {
                break;
            }
            case 14: {
                et et2 = new et("Menu2 vecngua");
                this.a = false;
                if (cn.g.ee != -1) {
                    bg.d.a();
                    break;
                }
                int n4 = 0;
                while (n4 < ((et)object).c()) {
                    short s2;
                    j j2 = (j)((et)object).a(n4);
                    if (j2 != null && j2.u == 4 && ((s2 = (short)j2.O) == 62 || s2 == 63 || s2 == 64 || s2 == 65 || s2 == 66)) {
                        et2.a(j2);
                    }
                    ++n4;
                }
                if (et2.c() > 0) {
                    cn.b().a(et2);
                    break;
                }
                fu.a(df.S);
            }
        }
        super.a(n2, n3);
    }

    public final void c() {
        int n2;
        if (!y) {
            return;
        }
        if (!this.a) {
            return;
        }
        boolean bl2 = false;
        if (x) {
            if (fu.al[2]) {
                bl2 = true;
                --this.h;
                if (this.h < 0) {
                    this.h = this.g.c() - 1;
                }
                fu.c(2);
            } else if (fu.al[8]) {
                bl2 = true;
                ++this.h;
                if (this.h > this.g.c() - 1) {
                    this.h = 0;
                }
                fu.c(8);
            }
            n2 = this.i--;
            if (fu.al[4]) {
                fu.c(4);
            }
            if (fu.al[6]) {
                ++this.i;
                fu.c(6);
            }
            this.i = cg.a(this.i, this.A.c() - 1, true);
            if (this.i != n2) {
                e = (fa)this.A.a(this.i);
            }
        } else if (d == 1) {
            n2 = this.h;
            if (fu.am[4] || fu.am[2]) {
                --this.h;
                fu.d(4);
                fu.d(2);
            } else if (fu.am[6] || fu.am[8]) {
                ++this.h;
                fu.d(6);
                fu.d(8);
            }
            this.h = cg.a(this.h, this.g.c() - 1, false);
            if (n2 != this.h) {
                n2 = 0;
                while (n2 < this.g.c()) {
                    bt bt2 = (bt)this.g.a(n2);
                    bt2.g = n2 == this.h;
                    ++n2;
                }
            }
            if (fu.am[5]) {
                fu.d(5);
                if (this.h < this.g.c() && this.h >= 0) {
                    ((bt)this.g.a(this.h)).a();
                }
            }
        } else if (d == 0) {
            if (fu.al[2] || fu.al[4]) {
                bl2 = true;
                --this.h;
                if (this.h < 0) {
                    this.h = this.g.c() - 1;
                }
                fu.c(2);
                fu.c(4);
            } else if (fu.al[8] || fu.al[6]) {
                bl2 = true;
                ++this.h;
                if (this.h > this.g.c() - 1) {
                    this.h = 0;
                }
                fu.c(6);
                fu.c(8);
            }
        }
        if (bl2) {
            p = this.t == -1 ? this.h * this.l + this.l - fu.X / 2 : (this.h + 1) * this.l - this.m / 2;
            if (p > r) {
                p = r;
            }
            if (p < 0) {
                p = 0;
            }
            if (this.h == this.g.c() - 1 || this.h == 0) {
                q = p;
            }
        }
        if (d == 0) {
            if (this.t == -1) {
                this.j();
            } else {
                fr fr2 = this;
                if (fu.al[5]) {
                    fu.m();
                    fu.l();
                    fr2.f();
                    bt bt3 = (bt)fr2.g.a(fr2.h);
                    fr.a(bt3);
                } else if (fu.al[12]) {
                    fu.m();
                    fu.l();
                    fr2.f();
                    bt bt4 = (bt)fr2.g.a(fr2.h);
                    fr.a(bt4);
                }
                if (fu.T && x) {
                    int n3 = fr2.i--;
                    if (fu.c(fr2.j + 13 - 14, fr2.n - fr2.o + fu.ab + fr2.l / 2 - 14, 28, 28)) {
                        fu.T = false;
                    }
                    if (fu.c(fr2.j + fr2.O - 13 - 14, fr2.n - fr2.o + fu.ab + fr2.l / 2 - 14, 28, 28)) {
                        ++fr2.i;
                        fu.T = false;
                    }
                    fr2.i = cg.a(fr2.i, fr2.A.c() - 1, true);
                    if (fr2.i != n3) {
                        e = (fa)fr2.A.a(fr2.i);
                    }
                }
                if (fu.R) {
                    if (!fr2.S && fu.a(fr2.j, fr2.k, fr2.O, fr2.m)) {
                        int n4 = 0;
                        while (n4 < fr2.R.length) {
                            fr2.R[0] = fu.ag;
                            ++n4;
                        }
                        fr2.Q = fu.ag;
                        fr2.S = true;
                        fr2.T = fr2.V != 0;
                        fr2.V = 0;
                    } else if (fr2.S) {
                        int n5;
                        ++fr2.P;
                        if (fr2.P > 5 && fr2.Q == fu.ag && !fr2.T) {
                            fr2.Q = -1000;
                            fr2.h = (p + fu.ag - fr2.k) / fr2.l;
                        }
                        if ((n5 = fu.ag - fr2.R[0]) != 0 && fr2.h != -1) {
                            fr2.h = -1;
                        }
                        int n6 = fr2.R.length - 1;
                        while (n6 > 0) {
                            fr2.R[n6] = fr2.R[n6 - 1];
                            --n6;
                        }
                        fr2.R[0] = fu.ag;
                        if ((p -= n5) < 0) {
                            p = 0;
                        }
                        if (p > r) {
                            p = r;
                        }
                        if (q < 0 || q > r) {
                            n5 /= 2;
                        }
                        q -= n5;
                    }
                }
                if (fu.V && fr2.S) {
                    int n7 = fu.ag - fr2.R[0];
                    fu.V = false;
                    if (ak.e(n7) < 20 && ak.e(fu.ag - fr2.Q) < 20 && !fr2.T && fu.T) {
                        fr2.V = 0;
                        p = q;
                        fr2.Q = -1000;
                        fr2.h = (p + fu.ag - fr2.k) / fr2.l;
                        fr2.P = 0;
                        fr2.U = 1;
                    } else if (fr2.h != -1 && fr2.P > 5) {
                        fr2.P = 0;
                        fr2.U = 1;
                    } else if (fr2.h == -1 && !fr2.T) {
                        if (q < 0) {
                            p = 0;
                        } else if (q > r) {
                            p = r;
                        } else {
                            int n8 = fu.ag - fr2.R[0] + (fr2.R[0] - fr2.R[1]) + (fr2.R[1] - fr2.R[2]);
                            n8 = n8 > 10 ? 10 : (n8 < -10 ? -10 : 0);
                            fr2.V = -n8 * 100;
                        }
                    }
                    fr2.S = false;
                    fr2.P = 0;
                    fu.V = false;
                }
                if (fu.S && fr2.S) {
                    fr2.S = false;
                }
            }
            if (fu.T && !fu.c(this.j - 5, this.n - 5 - this.o, this.O + 10, this.m + 10 + this.o) && !this.H) {
                this.f();
            }
        } else if (d == 2) {
            this.j();
            if (fu.T && !fu.c(this.j - 5, this.k - 5, this.O + 10, this.m + 10)) {
                this.E = (byte)-1;
            }
        }
        super.d();
    }

    private void j() {
        int n2;
        int n3;
        if (fu.R) {
            if (!this.S && fu.a(this.j, this.k, this.O, this.m)) {
                n3 = 0;
                while (n3 < this.R.length) {
                    this.R[0] = fu.af;
                    ++n3;
                }
                this.Q = fu.af;
                this.S = true;
                this.T = this.V != 0;
                this.V = 0;
            } else if (this.S) {
                ++this.P;
                if (this.P > 5 && this.Q == fu.af && !this.T) {
                    this.Q = -1000;
                    this.h = (p + fu.af - this.j) / this.l;
                }
                if ((n3 = fu.af - this.R[0]) != 0 && this.h != -1) {
                    this.h = -1;
                }
                n2 = this.R.length - 1;
                while (n2 > 0) {
                    this.R[n2] = this.R[n2 - 1];
                    --n2;
                }
                this.R[0] = fu.af;
                if ((p -= n3) < 0) {
                    p = 0;
                }
                if (p > r) {
                    p = r;
                }
                if (q < 0 || q > r) {
                    n3 /= 2;
                }
                q -= n3;
            }
        }
        if (fu.V && this.S) {
            n3 = fu.af - this.R[0];
            fu.V = false;
            if (ak.e(n3) < 20 && ak.e(fu.af - this.Q) < 20 && !this.T) {
                this.V = 0;
                p = q;
                this.Q = -1000;
                this.h = (p + fu.af - this.j) / this.l;
                this.P = 0;
                this.U = 1;
            } else if (this.h != -1 && this.P > 5) {
                this.P = 0;
                this.U = 1;
            } else if (this.h == -1 && !this.T) {
                if (q < 0) {
                    p = 0;
                } else if (q > r) {
                    p = r;
                } else {
                    n2 = fu.af - this.R[0] + (this.R[0] - this.R[1]) + (this.R[1] - this.R[2]);
                    n2 = n2 > 10 ? 10 : (n2 < -10 ? -10 : 0);
                    this.V = -n2 * 100;
                }
            }
            this.S = false;
            this.P = 0;
            fu.V = false;
        }
        if (fu.S && this.S) {
            this.S = false;
        }
    }

    public final void b(bx bx2) {
        fu.a(bx2);
        if (!z) {
            return;
        }
        if (d == 1) {
            int n2 = this.j + 6;
            int n3 = this.k + 8;
            cg.a(bx2, this.j, this.n, this.O, this.m, 12);
            fa fa2 = fa.a(this.C, this.D);
            if (fa2 != null) {
                fa2.b(bx2, this.j + this.O - 10, this.k);
                cg.a(bx2, fa2.cB, n2 + 10, n3, 0);
                if (this.b != null) {
                    this.b.a(bx2, this.I);
                }
                fu.a(bx2);
                n2 = 0;
                while (n2 < this.g.c()) {
                    bt bt2 = (bt)this.g.a(n2);
                    bt2.a(bx2, bt2.h, bt2.i);
                    ++n2;
                }
            }
            return;
        }
        if (d == 0) {
            int n4;
            int n5;
            cg.a(bx2, this.j - 6, this.n - this.o - 6, this.O + 12, this.m + this.o + 12, 0);
            cg.a(bx2, this.j, this.n, this.O, this.m, (byte)2);
            o.c.a(bx2, this.v, this.j + this.O / 2, this.n - this.o + fu.ab / 4, 2, true);
            if (x) {
                if (fu.C) {
                    fm.c(bx2, this.j, this.k - this.o + fu.ab + 2, this.O, this.l - 4, 1);
                } else {
                    n5 = 0;
                    while (n5 <= this.O / 32) {
                        if (n5 < this.O / 32) {
                            bx2.a(fm.aP[1], 0, 0, 32, this.l - 4, 0, this.j + (n5 << 5), this.n - this.o + fu.ab + 2, 0);
                        } else {
                            bx2.a(fm.aP[1], 0, 0, 32, this.l - 4, 0, this.j + this.O - 32, this.n - this.o + fu.ab + 2, 0);
                        }
                        ++n5;
                    }
                }
                if (this.A.c() > 1) {
                    bx2.a(fm.aP[7], 0, 16, 13, 8, 6, this.j + 8 - fu.aj % 3, this.n - this.o + fu.ab + this.l / 2, 3);
                    bx2.a(fm.aP[7], 0, 24, 13, 8, 6, this.j + this.O - 8 + fu.aj % 3, this.n - this.o + fu.ab + this.l / 2, 3);
                }
                cg.a(bx2, fr.e.cB, this.j + this.O / 2 + 13, this.n - this.o + fu.ab + this.l / 4 + 3, 2, 2);
                n5 = o.c.a(fr.e.cB) / 2 + 1;
                e.a(bx2, this.j + this.O / 2 - n5 - 2, this.n - this.o + fu.ab + this.l / 4 + 8);
            }
            if (!y) {
                return;
            }
            if (this.t == -1) {
                bx2.d(this.j + 2, this.n + 2, this.O - 4, this.m - 4);
                bx2.a(-q, 0);
                n5 = 0;
                while (n5 < this.g.c()) {
                    if (n5 == this.h) {
                        bx2.a(cg.aL[3]);
                        bx2.a(this.j + n5 * this.l + 3, this.n + 3, this.l - 8, this.m - 6, 6, 6);
                    }
                    String[] stringArray = ((bt)this.g.a((int)n5)).b;
                    if (((bt)this.g.a((int)n5)).b == null) {
                        stringArray = new String[]{((bt)this.g.a((int)n5)).a};
                    }
                    int n6 = this.n + (this.m - stringArray.length * 14) / 2 + 1;
                    int n7 = 0;
                    while (n7 < stringArray.length) {
                        if (n5 == this.h) {
                            o.f.a(bx2, stringArray[n7], this.j + n5 * this.l + this.l / 2 - 1, n6 + n7 * 14, 2, true);
                        } else {
                            o.c.a(bx2, stringArray[n7], this.j + n5 * this.l + this.l / 2 - 1, n6 + n7 * 14, 2, true);
                        }
                        ++n7;
                    }
                    ++n5;
                }
                return;
            }
            bx2.d(this.j + 3, this.k + 3, this.O - 6, this.m - 6);
            bx2.a(0, -q);
            bx2.a(cg.aL[4]);
            if (this.t == 2 || this.t == 4) {
                n5 = 0;
                while (n5 < this.g.c() - 1) {
                    bx2.a(cg.aL[4]);
                    bx2.c(this.j + 8, this.k + 3 + this.l + n5 * this.l, this.O - 16, 1);
                    ++n5;
                }
            }
            if ((n5 = q / this.l - 1) < 0) {
                n5 = 0;
            }
            if ((n4 = n5 + this.u + 2) > this.g.c() && (n5 = (n4 = this.g.c()) - this.u - 2) < 0) {
                n5 = 0;
            }
            if (this.h > -1) {
                cg.a(bx2, this.j + 3, this.k + 3 + this.h * this.l, this.O - 6, this.l + 1);
            }
            int n8 = n5;
            while (n8 < n4) {
                bt bt3 = (bt)this.g.a(n8);
                if (this.t == 2) {
                    bt3.c(bx2, this.j + this.O / 2, this.k + 6 + this.l / 4 + n8 * this.l, 2);
                } else if (this.t == 0 || this.t == 3) {
                    bt3.c(bx2, this.j + 6, this.k + 6 + this.l / 4 + n8 * this.l, 0);
                } else if (this.t == 1) {
                    bt3.c(bx2, this.j + this.O - 6, this.k + 6 + this.l / 4 + n8 * this.l, 1);
                } else if (this.t == 4) {
                    bt3.c(bx2, this.j + 10, this.k + 6 + this.l / 4 + n8 * this.l, 0);
                }
                ++n8;
            }
            fu.a(bx2);
            if (cn.q.a >= 0 && c && (n8 = cn.q.i()) >= 0) {
                fc.a(bx2, this.j - 6 - 70, this.k + 16 + n8 * this.l - fu.ac, 70, fu.ac, -1, df.gv);
                bx2.a(cg.ak, 0, 0, 12, 16, 4, this.j + 4 + fu.aj / 2 % 4, this.k + 14 + n8 * this.l, 10);
            }
            if (!this.H) {
                this.c(bx2);
                return;
            }
        } else if (d == 2) {
            bt bt4;
            int n9;
            if (this.J) {
                bx2.a(cf.k[4], 0, 0, 20, 16, 0, this.j - 20, this.k + this.m - 16, 0);
                bx2.a(cf.k[4], 20, 0, 20, 16, 0, this.j + this.F, this.k + this.m - 16, 0);
                if (this.F == this.m) {
                    bx2.a(cf.n, 20, 0, 20, 40, 2, this.j, this.k, 0);
                    bx2.a(cf.n, 20, 0, 20, 40, 0, this.j + 20, this.k, 0);
                } else {
                    n9 = 0;
                    while (n9 < this.F) {
                        if (n9 == 0) {
                            bx2.a(cf.n, 0, 0, 40, 40, 2, this.j, this.k, 0);
                        } else if (n9 + this.m >= this.F) {
                            bx2.a(cf.n, 0, 0, 40, 40, 0, this.j + n9, this.k, 0);
                        } else {
                            bx2.a(cf.n, 0, 20, 40, 40, 0, this.j + n9, this.k, 0);
                        }
                        n9 += this.m;
                    }
                }
                bx2.d(this.j + 5, this.k - 20, this.F - 10, this.m + 20);
            } else {
                bx2.a(cf.k[4], 0, 0, 20, 16, 0, this.j + this.O / 2 - this.F / 2 - 20, this.k + this.m - 16, 0);
                bx2.a(cf.k[4], 20, 0, 20, 16, 0, this.j + this.O / 2 + this.F / 2, this.k + this.m - 16, 0);
                if (this.F == this.m) {
                    bx2.a(cf.n, 20, 0, 20, 40, 2, this.j + this.O / 2 - 20, this.k, 0);
                    bx2.a(cf.n, 20, 0, 20, 40, 0, this.j + this.O / 2, this.k, 0);
                } else {
                    n9 = 0;
                    while (n9 < this.F) {
                        if (n9 == 0) {
                            bx2.a(cf.n, 0, 0, 40, 40, 2, this.j + this.O / 2 - this.F / 2 + n9, this.k, 0);
                        } else if (n9 + this.m >= this.F) {
                            bx2.a(cf.n, 0, 0, 40, 40, 0, this.j + this.O / 2 - this.F / 2 + n9, this.k, 0);
                        } else {
                            bx2.a(cf.n, 0, 20, 40, 40, 0, this.j + this.O / 2 - this.F / 2 + n9, this.k, 0);
                        }
                        n9 += this.m;
                    }
                }
                bx2.d(this.j + this.O / 2 - this.F / 2 + 5, this.k - 20, this.F - 10, this.m + 20);
            }
            bx2.a(-q, 0);
            n9 = 0;
            while (n9 < this.g.c()) {
                bt4 = (bt)this.g.a(n9);
                bt4.a(bx2, bt4.h, bt4.i);
                ++n9;
            }
            fu.a(bx2);
            bx2.a(-q, 0);
            n9 = 0;
            while (n9 < this.g.c()) {
                bt4 = (bt)this.g.a(n9);
                bt4.b(bx2, bt4.h, bt4.i, 2);
                ++n9;
            }
        }
    }

    public final void f() {
        this.a = false;
        this.H = false;
        fu.T = false;
        fu.V = false;
        fu.W = true;
    }

    public final void g() {
        if (this.E > 0) {
            this.E = (byte)(this.E + 1);
            if (this.F < this.O) {
                this.F += this.m;
                if (this.F >= this.O) {
                    this.F = this.O;
                    this.E = 0;
                }
            }
        } else if (this.E < 0) {
            this.E = (byte)(this.E - 1);
            if (this.F > 0) {
                this.F -= this.m;
                if (this.F <= 0) {
                    this.F = 0;
                    this.E = 0;
                    this.f();
                }
            }
        }
        if (!z) {
            return;
        }
        fr fr2 = this;
        if (fr2.V != 0 && !fr2.S) {
            if ((p += fr2.V / 100) < 0) {
                p = 0;
            } else if (p > r) {
                p = r;
            } else {
                q = p;
            }
            fr2.V = fr2.V * 9 / 10;
            if (fr2.V < 100 && fr2.V > -100) {
                fr2.V = 0;
            }
        }
        if (q != p && !fr2.S) {
            fr2.W = p - q << 2;
            fr2.X += fr2.W;
            q += fr2.X >> 4;
            fr2.X &= 0xF;
        }
        if (d == 1) {
            if (this.b != null) {
                this.b.b();
            }
            int n2 = 0;
            while (n2 < this.g.c()) {
                bt bt2 = (bt)this.g.a(n2);
                bt2.b();
                ++n2;
            }
        } else if (d == 2 && !fu.U && this.E == 0) {
            int n3 = 0;
            while (n3 < this.g.c()) {
                bt bt3 = (bt)this.g.a(n3);
                bt3.b(q, 0);
                ++n3;
            }
        }
        if (this.n > this.k) {
            int n4 = this.n - this.k >> 1;
            if (n4 < 1) {
                n4 = 1;
            }
            this.n -= n4;
        }
        if (s != 0 && (s >>= 1) < 0) {
            s = 0;
        }
        if (this.U > 0) {
            --this.U;
            if (this.U == 0) {
                this.a = false;
                if (this.h >= 0) {
                    bt bt4 = (bt)this.g.a(this.h);
                    fr.a(bt4);
                    fu.m();
                    fu.l();
                    fu.W = true;
                    fu.T = false;
                }
            }
        }
        super.e();
    }

    private static void a(bt bt2) {
        if (bt2 != null) {
            if (bt2.c == null) {
                if (bt2.d != null) {
                    bt2.d.a((int)bt2.e, bt2.f);
                } else {
                    fu.a.a_(bt2.e, bt2.f);
                }
            }
            fu.T = false;
        }
    }
}

