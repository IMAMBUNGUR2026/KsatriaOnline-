/*
 * Decompiled with CFR 0.152.
 */
public final class af
extends fm {
    private int f;
    private int g;
    public static int a = 12;
    private int h;
    private int i;
    public static int b = 0;
    private byte j;
    private int k;
    private int l;
    public static cz[] c;
    public static cz[] d;
    private int[] m;
    private et n = new et("TabMySeftNew vecItemMenu");
    public static String[] e;
    private boolean o = false;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private boolean u = false;
    private et v = new et("vec List cmd");
    private byte w;
    private bt x;
    private bt y;
    private bt z;
    private bt A;
    private bt B;
    private bt C;
    private bt D;
    private bp E;
    private int F = fm.aM;

    static {
        e = new String[5];
    }

    public af(String string) {
        this.K = 1;
        if (fu.D) {
            b = 10;
        }
        this.V = this.L + fm.aM + fm.aN * 3;
        this.W = 0 + fu.Y / 5 + fm.aM;
        this.h = fm.T / 12;
        this.i = fm.S / 5;
        this.f = fm.S / fm.aM;
        if (this.f > 6) {
            this.f = 6;
        }
        this.k = this.V + fm.S / 2 - this.f * fm.aM / 2 + (fu.D ? 0 : this.f / 2);
        this.l = this.W + this.h * 10 - fm.aM;
        this.g = a / this.f;
        this.X = string;
        if (string == null || string.length() == 0) {
            this.X = "Name Tab";
        }
        this.z = new bt(df.aa, -2, this);
        this.aT = new bt(df.ag, -1, this);
        if (fu.B) {
            this.aT.a = df.aa;
        }
        this.x = new bt(df.aA, 0, this);
        this.y = new bt(df.aB, 1, this);
        new bt(df.bL, 2, this);
        this.A = new bt(df.fJ, 3, this);
        this.B = new bt(df.s, 4, this);
        this.C = new bt(df.r, 5, this);
        this.D = new bt(df.gP, 6, this);
        if (!fu.B) {
            this.Y = this.B;
        }
        this.w = 0;
    }

    public final void b() {
        this.j = fu.B ? (byte)-1 : (byte)0;
        this.o = false;
        this.aY = null;
        if (!fu.B) {
            this.Z = this.aT;
            this.aa = this.x;
        }
        fm.bi = 0;
        super.b();
    }

    public final void c() {
        fm.aO = 0;
        this.j = fu.B ? (byte)-1 : (byte)0;
        super.c();
    }

    public final void a(int n2, int n3) {
        if (this.j == -1 && n2 != -1) {
            return;
        }
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                String cfr_ignored_0 = "Command pointer tab myself index = " + n2;
                int n4 = fp.k[this.j + this.w];
                bw bw2 = (bw)bw.U.a("" + (this.j + this.w));
                if (bw2 == null) {
                    if (n4 == -2) {
                        return;
                    }
                    if (n4 == -1) {
                        n4 = cn.g.bx == 2 ? 11 : (cn.g.bx == 3 ? 10 : 8 + cn.g.bx);
                    }
                } else {
                    n4 = bw2.R;
                }
                if (n4 == 14) {
                    if (bw2 != null) {
                        fu.a((eb)bw2, (byte)1);
                    }
                    return;
                }
                this.c(n4);
                if (this.n != null && this.n.c() > 0) {
                    ev.g = 10;
                    this.p = this.n.c();
                    if (this.p > this.f) {
                        this.p = this.f;
                    }
                    int n5 = this.k + this.j % this.f * this.F - this.p * this.F / 2 + fm.aM / 2;
                    n4 = this.l + this.j / this.f * this.F + fm.aM + fm.aN;
                    if (n5 < this.V + (fm.aN << 1)) {
                        n5 = this.V + (fm.aN << 1);
                    } else if (n5 + this.p * this.F + fm.aN > this.V + fm.S - fm.aN) {
                        n5 = this.V + fm.S - fm.aN - (this.p * this.F + fm.aN);
                    }
                    if (n4 + fm.aM + (fm.aN << 1) > fu.Y - fu.ab / 2) {
                        n4 = fu.Y - fu.ab / 2 - fm.aM - (fm.aN << 1);
                    }
                    this.r = n5;
                    this.s = n4;
                    n5 = 0;
                    n5 = 0;
                    n5 = 0;
                    n4 = (this.n.c() - this.p) * this.F;
                    aw aw2 = p.e;
                    p.e.e = n4;
                    aw2.f = 0;
                    if (aw2.f < 0) {
                        aw2.f = 0;
                    }
                    if (aw2.e < 0) {
                        aw2.e = 0;
                    }
                    aw2.c = 0;
                    aw2.d = 0;
                    this.E = new bp(this.r, this.s, this.p * this.F, this.F, 0, 0, (this.n.c() - this.p) * this.F);
                    this.o = true;
                    c = null;
                    d = null;
                    if (!fu.B) {
                        this.aa = this.y;
                        this.Z = !fu.B ? this.z : null;
                    }
                    fm.bi = 0;
                    break;
                }
                if (!fu.B) {
                    this.Z = this.aT;
                    this.aa = this.x;
                }
                this.o = false;
                fu.a(df.aM);
                break;
            }
            case 1: {
                bw bw3 = (bw)this.n.a(this.q);
                if (bw3.b()) {
                    return;
                }
                q.a().b((byte)bw3.O, this.j);
                fm.bi = 0;
                ev.g = 10;
                if (!fu.B) {
                    this.Z = this.aT;
                    this.aa = this.x;
                }
                this.o = false;
                this.n.d();
                this.q = 0;
                break;
            }
            case -2: {
                fm.bi = 0;
                ev.g = 10;
                if (!fu.B) {
                    this.Z = this.aT;
                    this.aa = this.x;
                }
                this.o = false;
                this.n.d();
                this.q = 0;
                break;
            }
            case 2: {
                bw bw4 = (bw)bw.U.a("" + this.j);
                if (bw4 == null || bw4.u != 9) break;
                fu.a((eb)bw4, (byte)1);
                break;
            }
            case 3: {
                Object object = (bw)bw.U.a("" + this.j);
                if (object != null && ((bw)object).u == 9) {
                    fu.a((eb)object, (byte)1);
                }
                object = new et("TabMySeftNew vecItemMenu");
                fo fo2 = new fo(bw.V, 0, df.fJ, -1, fo.j);
                new fo(bw.V, 0, df.fJ, -1, fo.j).D = ah.i;
                ((et)object).a(fo2);
                fu.x = new ev();
                new ev().a = 0;
                fu.x.a((et)object);
                fu.x.a(fu.a);
                break;
            }
            case 4: {
                this.w = (byte)12;
                if (fu.B) {
                    this.v = this.a((bw)null);
                    this.b(this.v);
                }
                if (fu.B && (!dx.h || !fu.B)) break;
                this.Y = this.C;
                break;
            }
            case 5: {
                this.w = 0;
                if (fu.B) {
                    this.v = this.a((bw)null);
                    this.b(this.v);
                }
                if (fu.B && (!dx.h || !fu.B)) break;
                this.Y = this.B;
                break;
            }
            case 6: {
                q.a().n((byte)0);
            }
        }
        super.a(n2, n3);
    }

    public final void a(bx bx2) {
        Object object;
        cn.g.b(bx2, this.V + this.i + b / 2, this.W + this.h * 5 / 2 + 15, 0);
        bx2.a(fm.bf[1]);
        if (!fu.D) {
            bx2.c(this.V + this.i / 4, this.W + this.h * 6 - this.h / 2, (this.i << 1) - this.i / 2 + b, 1);
            bx2.c(this.V + (this.i << 1) + b + this.i / 4, this.W + this.h * 6 - this.h / 2, (this.i << 1) + b + this.i / 2, 1);
        }
        bx2.c(this.V + (this.i << 1) + b, this.W + this.h / 4, 1, (this.h << 3) - this.h / 2);
        o.l.a(bx2, "" + cn.g.cA, this.V + 15, this.W + this.h * 6 - this.h / 2 + 4 - (fu.D ? 8 : 0), 0, false);
        o.l.a(bx2, "" + bq.e, this.V + 15, this.W + this.h * 6 - this.h / 2 + fu.ac + 4 - (fu.D ? 12 : 0), 0, false);
        bx2.a(fm.aR, this.V + 4, this.W + this.h * 6 - this.h / 2 + 4 - (fu.D ? 8 : 0), 0);
        bx2.a(fm.aQ, this.V + 4, this.W + this.h * 6 - this.h / 2 + fu.ac + 4 - (fu.D ? 12 : 0), 0);
        if (!fu.D) {
            int n2 = 0;
            while (n2 < 5) {
                bx2.a(fm.aP[5], 0, n2 * 10, 10, 10, 0, this.V + (this.i << 1) + b + 10 + n2 % 3 * this.i + 3, this.W + this.h * 6 - this.h / 2 + 9 + n2 / 3 * this.h, 10);
                object = "";
                if (this.o) {
                    if (d != null) {
                        object = String.valueOf(e[n2]);
                    }
                } else {
                    object = cn.g.K[n2];
                }
                o.j.a(bx2, (String)object, this.V + (this.i << 1) + b + 14 + n2 % 3 * this.i, this.W + this.h * 6 - this.h / 2 + 3 + n2 / 3 * this.h, 0, false);
                ++n2;
            }
        }
        object = bx2;
        af af2 = this;
        if (!fu.D) {
            ((bx)object).a(fm.aS, 0, 0, 10, 9, 0, af2.V + (af2.i << 1) + b + 10 + 2 * af2.i + 3, af2.W + af2.h * 6 - af2.h / 2 + 9 + 1 * af2.h, 10);
            o.l.a((bx)object, "" + bq.i, af2.V + (af2.i << 1) + b + 14 + 2 * af2.i, af2.W + af2.h * 6 - af2.h / 2 + 3 + 1 * af2.h, 0, false);
        } else {
            o.l.a((bx)object, "" + bq.i, af2.V + 15, af2.W + af2.h * 6 - af2.h / 2 + 2 * fu.ac + 3 - (fu.D ? 16 : 0), 0, false);
            ((bx)object).a(fm.aS, af2.V + 4, af2.W + af2.h * 6 - af2.h / 2 + 2 * fu.ac + 4 - (fu.D ? 16 : 0), 0);
        }
        bx2.a(fm.bf[4]);
        int n3 = 0;
        while (n3 < a) {
            int n4 = this.k + n3 % this.f * this.F;
            int n5 = this.l + n3 / this.f * this.F;
            bw bw2 = (bw)bw.U.a("" + (n3 + this.w));
            if (bw2 != null) {
                if (bw2.O > -1) {
                    bw2.a(bx2, n4 + fm.aM / 2, n5 + fm.aM / 2, fm.aM, 0, 0);
                } else if (this.w <= 0) {
                    bx2.a(fm.aP[6], 0, n3 * 20, 20, 20, 0, n4 + fm.aM / 2, n5 + fm.aM / 2, 3);
                }
            } else if (this.w <= 0) {
                bx2.a(fm.aP[6], 0, n3 * 20, 20, 20, 0, n4 + fm.aM / 2, n5 + fm.aM / 2, 3);
            }
            bx2.a(fm.bf[4]);
            bx2.b(n4, n5, this.F, this.F);
            n3 = (byte)(n3 + 1);
        }
        bx2.a(fm.bf[3]);
        if (fm.aO == 1 && this.j >= 0) {
            n3 = this.k + this.j % this.f * this.F;
            int n6 = this.l + this.j / this.f * this.F;
            bx2.b(n3, n6, this.F, this.F);
            bx2.a(fm.bf[2]);
            bx2.b(n3 + 1, n6 + 1, this.F - 2, this.F - 2);
        }
        if (this.o) {
            if (d != null) {
                af.a(bx2, this.V + (this.i << 1) + 4 + b, this.W + 4, d, this.u);
            } else {
                o.j.a(bx2, df.aE, this.V + (this.i << 1) + 4 + b, this.W + 4, 0, false);
            }
        } else {
            af.a(bx2, this.V + (this.i << 1) + 4 + b, this.W + 4, cn.g.L, true);
        }
        if (fm.aO == 1) {
            if ((fm.bi > fm.aX || this.o && fm.bi > 5) && !fu.p.a && fu.s == null) {
                this.a(bx2, fm.aU > 0 ? false : this.o);
            }
            if (this.o) {
                this.b(bx2);
            }
        }
        if (this.v != null) {
            n3 = 0;
            while (n3 < this.v.c()) {
                bt bt2 = (bt)this.v.a(n3);
                bt2.a(bx2, bt2.h, bt2.i);
                ++n3;
            }
        }
    }

    private void b(bx bx2) {
        int n2 = this.n.c();
        int n3 = fm.aM + (fm.aN << 1);
        if (n3 < 32) {
            n3 = 32;
        }
        cg.a(bx2, this.r - this.p / 2 - fm.aN, this.s - fm.aN, this.p * fm.aM + (fm.aN << 1), n3, 12);
        bx2.d(this.r + (n2 == 1 ? 1 : 0), this.s, this.p * this.F + 2, fm.aM + (fm.aN << 1));
        bx2.a(-p.e.a, 0);
        n3 = 0;
        while (n3 < n2) {
            bw bw2 = (bw)this.n.a(n3);
            bw2.a(bx2, this.r + n3 * this.F + fm.aM / 2 + (n2 == 1 ? 1 : 0), this.s + fm.aM / 2, fm.aM, 0, 0);
            ++n3;
        }
        if (n2 > 0) {
            bx2.a(fm.bf[2]);
            bx2.b(this.r + this.q * this.F + (n2 == 1 ? 1 : 0), this.s + 1, this.F, this.F);
        }
        fu.a(bx2);
    }

    private static void a(bx bx2, int n2, int n3, cz[] czArray, boolean bl2) {
        if (czArray != null) {
            int n4 = 0;
            while (n4 < czArray.length) {
                cz cz2 = czArray[n4];
                if (cz2 != null && (cz2.a <= 4 || cz2.a == 40 || cz2.a == 14) && cz2.b != 0) {
                    int n5;
                    Object object;
                    o o2 = null;
                    o2 = !bl2 ? o.i : fm.a(bw.e[cz2.a]);
                    String string = String.valueOf(bw.d[cz2.a]) + ": " + bw.a((int)bw.f[cz2.a], cz2.b);
                    o2.a(bx2, string, n2, n3, 0, false);
                    int n6 = 0;
                    if (cn.g.df != null && !fu.D) {
                        int n7 = 0;
                        while (n7 < cn.g.df.c()) {
                            object = (ej)cn.g.df.a(n7);
                            if (((ej)object).l != null) {
                                n5 = 0;
                                while (n5 < ((ej)object).l.length) {
                                    if (cz2.a == ((ej)object).l[n5].a) {
                                        n6 += ((ej)object).l[n5].b;
                                    }
                                    ++n5;
                                }
                            }
                            ++n7;
                        }
                    }
                    if (n6 != 0) {
                        String string2 = null;
                        object = o.o;
                        if (n6 > 0) {
                            string2 = " +" + bw.a((int)bw.f[cz2.a], n6);
                        } else {
                            string2 = " " + bw.a((int)bw.f[cz2.a], n6);
                            object = o.m;
                        }
                        n5 = o.j.a(string);
                        ((o)object).a(bx2, " " + string2, n2 + n5, n3, 0, false);
                    }
                    n3 += fu.ac;
                }
                ++n4;
            }
        }
    }

    public final void a() {
        if (fm.aO == 1) {
            if (this.aY != null) {
                this.aY.c();
            }
            if (this.o) {
                if (fu.B) {
                    this.E.c();
                } else {
                    p.e.a();
                }
            }
            if (this.j != -1) {
                if (fm.bi < fm.aX + 2) {
                    ++fm.bi;
                    if (this.o) {
                        if (fm.bi == 5) {
                            this.f();
                        }
                    } else if (fm.bi == fm.aX) {
                        this.f();
                    }
                } else if (this.o && !this.u) {
                    if (c == null) {
                        j j2;
                        ++this.t;
                        if (this.t % 100 == 3 && (j2 = (j)this.n.a(this.q)) != null) {
                            q.a().a(this.j, (byte)j2.O);
                        }
                    } else {
                        this.m = new int[c.length];
                        int n2 = 0;
                        while (n2 < c.length) {
                            cz cz2 = c[n2];
                            this.m[n2] = 0;
                            int n3 = 0;
                            while (n3 < cn.g.L.length) {
                                cz cz3 = cn.g.L[n2];
                                if (cz2.a == cz3.a) {
                                    if (cz2.b > cz3.b) {
                                        this.m[n2] = 2;
                                        break;
                                    }
                                    if (cz2.b >= cz3.b) break;
                                    this.m[n2] = 3;
                                    break;
                                }
                                ++n3;
                            }
                            ++n2;
                        }
                        this.u = true;
                    }
                }
            }
        } else {
            fm.bi = 0;
        }
        cn.g.K();
    }

    public final void d() {
        if (fm.aO == 1) {
            if (this.o) {
                if (this.aY != null) {
                    if (fu.am[2]) {
                        this.aY.e = this.aY.e > 0 ? (this.aY.e -= fu.ac) : 0;
                        fu.d(2);
                    } else if (fu.am[8]) {
                        this.aY.e = this.aY.e < this.aY.g ? (this.aY.e += fu.ac) : this.aY.g;
                        fu.d(8);
                    }
                }
                int n2 = this.q--;
                if (fu.am[4]) {
                    fu.d(4);
                } else if (fu.am[6]) {
                    ++this.q;
                    fu.d(6);
                }
                this.q = cg.a(this.q, this.n.c() - 1, true);
                if (n2 != this.q) {
                    p.e.a(this.q * this.F - this.p * this.F / 2, 0);
                    fm.bi = 0;
                }
            } else {
                byte by2 = this.j;
                if (this.aY != null) {
                    if (fu.am[2]) {
                        this.aY.e = this.aY.e > 0 ? (this.aY.e -= fu.ac) : 0;
                        fu.d(2);
                    } else if (fu.am[8]) {
                        this.aY.e = this.aY.e < this.aY.g ? (this.aY.e += fu.ac) : this.aY.g;
                        fu.d(8);
                    }
                } else if (fu.am[2]) {
                    if (this.j >= this.f) {
                        this.j = (byte)(this.j - this.f);
                    }
                    fu.d(2);
                } else if (fu.am[8]) {
                    if (this.j < a - this.f) {
                        this.j = (byte)(this.j + this.f);
                    }
                    fu.d(8);
                }
                if (fu.am[4]) {
                    if (this.j % this.f == 0) {
                        fm.aO = 0;
                    } else {
                        this.j = (byte)(this.j - 1);
                    }
                    fu.d(4);
                } else if (fu.am[6]) {
                    this.j = (byte)(this.j + 1);
                    fu.d(6);
                }
                if (this.j >= 0) {
                    this.j = (byte)cg.a(this.j, a - 1, false);
                } else {
                    this.j = (byte)-1;
                    this.v = null;
                }
                if (by2 != this.j) {
                    fm.bi = 0;
                    this.aY = null;
                }
            }
        }
        super.d();
    }

    private void f() {
        if (this.j == -1 && !this.o) {
            return;
        }
        bw bw2 = null;
        bw2 = this.o ? (bw)this.n.a(this.q) : (bw)bw.U.a("" + (this.j + this.w));
        if (bw2 == null) {
            fm.bi = 0;
            return;
        }
        if (bw2.b()) {
            fm.bi = 0;
            return;
        }
        if (bw2.u == 9) {
            ah.i = (eb)bw2;
            this.R = true;
        } else {
            this.R = false;
        }
        int n2 = 0;
        this.bj = bw2.k;
        this.bu = bw2.J;
        this.bl = bw2.l;
        this.bo = bw2.n;
        this.bm = bw2.m;
        this.bp = bw2.g;
        this.br = bw2.N;
        if (this.o) {
            c = null;
            this.t = 0;
            this.u = false;
            int n3 = o.f.a(bw2.g) + 8;
            if (n3 < 40) {
                n3 = 40;
            }
            this.bq = n3;
        }
        this.aY = null;
        if (fm.aU > 0) {
            n2 = this.bj == null ? ++n2 : 0 + this.bj.length;
            if (this.bl != null) {
                n2 += this.bl.length;
            }
            if (n2 * fu.ac > fm.U) {
                this.aY = new bp(fm.aV, fm.aW, fm.aU, fm.U, 0, 0, n2 * fu.ac - fm.U + 4 * fu.ac);
                return;
            }
            if (fu.B) {
                this.aY = new bp(fm.aV, fm.aW, fm.aU, fm.U, 0, 0, 4 * fu.ac);
            }
            return;
        }
        n2 = this.bj == null ? ++n2 : 0 + this.bj.length;
        if (this.bl != null) {
            n2 += this.bl.length;
        }
        if (this.o) {
            this.bt = this.s - (fu.ac << 1) + fm.aN / 2;
            this.bk = null;
            this.bj = null;
            this.bl = null;
            this.bs = this.r + this.p * fm.aM / 2 - this.bq / 2;
        } else {
            this.bt = this.l + this.j / this.f * fm.aM - 9 - (n2 + 1) * fu.ac;
            this.bq = bw2.s;
            this.bs = this.j % this.f < 2 ? this.k + fm.aM / 2 + this.j % this.f * fm.aM : (this.j % this.f < 4 ? this.k + fm.aM / 2 + this.j % this.f * fm.aM - 45 : this.k + fm.aM / 2 + this.j % this.f * fm.aM - 90);
        }
        if (this.bt + p.e.b < 2) {
            this.bt = 2 - p.e.b;
        }
        if ((n2 + 1) * fu.ac > fm.U) {
            this.aY = new bp(this.bs, this.bt, this.bq, fm.U, 0, 0, (n2 + 1) * fu.ac - fm.U);
        }
    }

    private void c(int n2) {
        this.n.d();
        int n3 = 0;
        while (n3 < bw.V.c()) {
            bw bw2 = (bw)bw.V.a(n3);
            if (bw2.u == 3 && bw2.R == n2 && (bw2.M == cn.g.bx || bw2.M > 3)) {
                this.n.a(bw2);
            }
            ++n3;
        }
    }

    public final void e() {
        Object object;
        int n2 = 0;
        if (this.o) {
            if (this.aY != null && fu.c(this.aY.c, this.aY.d, this.aY.a, this.aY.b)) {
                this.aY.a();
                n2 = 1;
            }
            if (fu.B && n2 == 0) {
                this.E.b();
                p.e.a = this.E.f;
            }
            if (fu.T && n2 == 0) {
                if (fu.c(this.r, this.s, this.F * this.p, fm.aM)) {
                    byte by2 = (byte)((p.e.a + fu.af - this.r) / this.F);
                    n2 = by2;
                    if (by2 >= 0 && n2 < this.n.c()) {
                        if (n2 == this.q) {
                            this.y.a();
                        } else {
                            this.q = n2;
                            fm.bi = 0;
                        }
                        this.aY = null;
                    }
                    fu.T = false;
                } else if (!fu.c(0, fu.Y - fu.ab, fu.X, fu.ab)) {
                    this.z.a();
                    fu.T = false;
                }
            }
        } else {
            if (this.aY != null && fu.c(this.aY.c, this.aY.d, this.aY.a, this.aY.b)) {
                this.aY.a();
                n2 = 1;
            }
            if (fu.b(this.k, this.l, this.F * this.f, this.F * this.g) && n2 == 0) {
                fu.T = false;
                byte by3 = (byte)((fu.af - this.k) / this.F + (fu.ag - this.l) / this.F * this.f);
                n2 = by3;
                if (by3 >= 0 && n2 < a) {
                    if (n2 == this.j) {
                        this.x.a();
                    } else {
                        this.j = (byte)n2;
                        fm.bi = 0;
                        if (this.j >= 0) {
                            object = (bw)bw.U.a("" + (this.j + this.w));
                            if (object != null) {
                                if (fm.aU > 0) {
                                    this.v = this.a((bw)object);
                                    this.b(this.v);
                                }
                            } else if (this.w > 0) {
                                this.v = this.a((bw)object);
                                this.b(this.v);
                            }
                        }
                    }
                    this.aY = null;
                    if (fm.aO != 1) {
                        fm.aO = 1;
                    }
                }
            }
        }
        if (this.v != null) {
            n2 = 0;
            while (n2 < this.v.c()) {
                object = (bt)this.v.a(n2);
                if (object != null) {
                    ((bt)object).b();
                }
                ++n2;
            }
        }
        super.e();
    }

    private et a(bw bw2) {
        et et2 = new et("TabMySeftNew menu");
        if (this.w <= 0) {
            et2.a(this.B);
        } else if (this.w > 0) {
            et2.a(this.C);
        }
        if (bw2 != null && bw2.R == 14) {
            et2.a(this.A);
        }
        if (this.j == 9 && this.w == 12) {
            et2.a(this.D);
        }
        return et2;
    }
}

