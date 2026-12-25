/*
 * Decompiled with CFR 0.152.
 */
public final class bb
extends fm {
    private int c;
    private int d;
    private int e = 12;
    private int f = 6;
    private int g = 6;
    private int h = 0;
    private int i;
    private int j;
    private int k;
    private int l;
    private static boolean m;
    private static boolean n;
    private boolean o;
    private boolean p;
    public static boolean a;
    private cp[] q;
    private cp[] r;
    private cp[] s;
    private cp t;
    private static bt u;
    private static bt v;
    private static bt w;
    private static bt x;
    private static bt y;
    private static et z;
    private et A = new et("TabLottery vecEffEnd");
    private et B = new et("TabLottery vecRewardList");
    private int[] C = new int[]{-1, -1, -1, -1};
    private cp D;
    private cp E;
    private cp F;
    private cp G;
    private float H;
    private float I;
    private float J;
    private static byte bv;
    private static byte bw;
    private int bx;
    private bp by;
    public static boolean b;

    static {
        z = new et("TabLottery vecListCmd");
    }

    public static void a(byte by2) {
        bv = 1;
        bb.f();
    }

    public static void b(byte by2) {
        bw = by2;
    }

    private static void f() {
        if (fu.B) {
            z.d();
            if (bv == 0) {
                z.a(v);
                return;
            }
            if (m) {
                z.a(w);
                z.a(x);
                return;
            }
            if (!n) {
                z.a(u);
            }
        }
    }

    public bb(String string, et et2, byte by2) {
        this.X = string;
        m = false;
        n = false;
        this.o = false;
        a = false;
        this.p = true;
        b = false;
        this.i = 0;
        this.H = 0.0f;
        this.I = 1.0f;
        this.J = 1.0f;
        this.j = -1;
        this.k = -1;
        this.bx = -1;
        bw = (byte)-1;
        this.B = et2;
        bv = 0;
        this.K = 0;
        this.V = this.L + fm.aM + fm.aN * 3;
        this.W = 0 + fu.Y / 5 + fm.aM;
        this.c = (fm.S - 8) / 32;
        this.d = (fm.T - 8) / 32;
        this.s = new cp[5];
        this.s[0] = new cp(this.V + fm.S / 2 - 52, this.W + fm.T / 2 - 16);
        this.s[1] = new cp(this.V + fm.S / 2 - 32, this.W + fm.T / 2 + 45);
        this.s[2] = new cp(this.V + fm.S / 2 + 32, this.W + fm.T / 2 + 45);
        this.s[3] = new cp(this.V + fm.S / 2 + 52, this.W + fm.T / 2 - 16);
        this.s[4] = new cp(this.V + fm.S / 2, this.W + fm.T / 2 - 52);
        this.q = new cp[5];
        this.q[0] = new cp(this.V + fm.S / 2 - 52, this.W + fm.T / 2 - 16);
        this.q[1] = new cp(this.V + fm.S / 2 - 32, this.W + fm.T / 2 + 45);
        this.q[2] = new cp(this.V + fm.S / 2 + 32, this.W + fm.T / 2 + 45);
        this.q[3] = new cp(this.V + fm.S / 2 + 52, this.W + fm.T / 2 - 16);
        this.q[4] = new cp(this.V + fm.S / 2, this.W + fm.T / 2 - 52);
        this.r = new cp[5];
        this.r[0] = new cp(this.V + fm.S / 2 - 52, this.W + fm.T / 2 - 16);
        this.r[1] = new cp(this.V + fm.S / 2 - 32, this.W + fm.T / 2 + 45);
        this.r[2] = new cp(this.V + fm.S / 2 + 32, this.W + fm.T / 2 + 45);
        this.r[3] = new cp(this.V + fm.S / 2 + 52, this.W + fm.T / 2 - 16);
        this.r[4] = new cp(this.V + fm.S / 2, this.W + fm.T / 2 - 52);
        this.t = new cp(this.V + fm.S / 2, this.W + fm.T / 2);
        u = new bt(df.fV, 0, this);
        v = new bt(df.Z, 1, this);
        w = new bt(df.fX, 2, this);
        x = new bt(df.fW, 4, this);
        y = new bt(df.Z, 3, this);
        this.aT = new bt(df.ag, -1, this);
        if (fu.B) {
            this.aT.a = df.aa;
        }
        if (fm.aU > 0) {
            int n2 = fm.aW + this.N;
            int n3 = fm.aV;
            if (fm.aZ) {
                u.a(n3 + fm.aU / 2, n2 - 10, cf.v, bb.u.a);
                v.a(n3 + fm.aU / 2, n2 - 10, cf.v, bb.v.a);
                w.a(n3 + fm.aU / 2 - 30, n2 - 10, cf.v, bb.w.a);
                x.a(n3 + fm.aU / 2 + 30, n2 - 10, cf.v, bb.x.a);
            } else {
                u.a(n3 + fm.aU / 2, n2 - 15, null, bb.u.a);
                v.a(n3 + fm.aU / 2, n2 - 15, null, bb.v.a);
                w.a(n3 + fm.aU / 2 - 42, n2 - 15, null, bb.w.a);
                x.a(n3 + fm.aU / 2 + 42, n2 - 15, null, bb.x.a);
            }
        } else if (fu.B) {
            u.a(bt.j / 2 + 2, fu.Y - bt.k / 2 - 2, null, bb.u.a);
            v.a(bt.j / 2 + 2, fu.Y - bt.k / 2 - 2, null, bb.v.a);
            w.a(bt.j / 2 + 2 - 42, fu.Y - bt.k / 2 - 2, null, bb.w.a);
            x.a(bt.j / 2 + 2 + 42, fu.Y - bt.k / 2 - 2, null, bb.x.a);
        }
        this.b();
    }

    public final void b() {
        this.by = new bp(this.V, this.W, fm.S, fm.T, 0, 0, p.e.f);
        bb.f();
        if (!fu.B) {
            this.aa = v;
            this.Z = this.aT;
        }
        this.A.d();
        this.ba = aq.a("/interface/rebuild.img");
    }

    public final void a(bx bx2) {
        block42: {
            if (bv == 0) {
                block41: {
                    bx bx3 = bx2;
                    bb bb2 = this;
                    try {
                        Object object;
                        fu.a(bx3);
                        bx3.d(bb2.V - fm.aN, bb2.W, fm.S + (fm.aN << 1), fm.T - fm.aN / 2 + 1);
                        bx3.a(-p.e.a, -p.e.b);
                        int n2 = 0;
                        while (n2 < bb2.B.c()) {
                            object = (bw)bb2.B.a(n2);
                            if (object != null) {
                                if (((bw)object).u == 7) {
                                    j j2 = bw.b(((bw)object).O);
                                    if (j2 != null) {
                                        ((bw)object).a(j2.g, j2.t, 7, j2.q, j2.Q, j2.h, (short)j2.P, j2.A, j2.x, j2.y);
                                        ((bw)object).a(bx3, bb2.V + fm.aM / 2 + n2 % bb2.f * fm.aM, bb2.W + fm.aM / 2 + n2 / bb2.f * fm.aM, fm.aM, 0, 0);
                                        if (((bw)object).p > 0) {
                                            bx3.a(cg.am, 0, 0, fm.aM - 1, fm.aM - 1, 0, bb2.V + fm.aM / 2 + n2 % bb2.f * fm.aM, bb2.W + fm.aM / 2 + n2 / bb2.f * fm.aM, 3);
                                        }
                                    } else {
                                        bw.c(((bw)object).O);
                                    }
                                } else {
                                    ((bw)object).a(bx3, bb2.V + fm.aM / 2 + n2 % bb2.f * fm.aM, bb2.W + fm.aM / 2 + n2 / bb2.f * fm.aM, fm.aM, 0, 0);
                                    if (((bw)object).p > 0) {
                                        bx3.a(cg.am, 0, 0, fm.aM - 1, fm.aM - 1, 0, bb2.V + fm.aM / 2 + n2 % bb2.f * fm.aM, bb2.W + fm.aM / 2 + n2 / bb2.f * fm.aM, 3);
                                    }
                                }
                            }
                            ++n2;
                        }
                        bx3.a(fm.bf[1]);
                        bx3.b(bb2.V, bb2.W, fm.S, fm.aM * bb2.g);
                        n2 = 0;
                        while (n2 < bb2.f / 2) {
                            bx3.b(bb2.V + fm.aM + (n2 * fm.aM << 1), bb2.W, fm.aM, fm.aM * bb2.g);
                            ++n2;
                        }
                        n2 = 0;
                        while (n2 < bb2.g / 2) {
                            bx3.b(bb2.V, bb2.W + fm.aM + (n2 * fm.aM << 1), fm.S, fm.aM);
                            ++n2;
                        }
                        if (bb2.l > -1 && fm.aO == 1) {
                            bx3.a(fm.bf[2]);
                            bx3.b(bb2.V + bb2.l % bb2.f * fm.aM + 1, bb2.W + bb2.l / bb2.f * fm.aM + 1, fm.aM - 2, fm.aM - 2);
                            bx3.a(fm.bf[3]);
                            bx3.b(bb2.V + bb2.l % bb2.f * fm.aM, bb2.W + bb2.l / bb2.f * fm.aM, fm.aM, fm.aM);
                        }
                        if (fu.p.a || fu.s != null || fu.t != null || fm.aO != 1 || fm.bi <= fm.aX) break block41;
                        bb2.a(bx3, false);
                        if (z == null) break block41;
                        n2 = 0;
                        while (n2 < z.c()) {
                            object = (bt)z.a(n2);
                            ((bt)object).a(bx3, ((bt)object).h, ((bt)object).i);
                            ++n2;
                        }
                        break block42;
                    }
                    catch (Exception exception) {}
                }
                return;
            }
            if (bv != 1) break block42;
            bx bx4 = bx2;
            bb bb3 = this;
            try {
                Object object;
                bx4.c(bb3.V + 2, bb3.W + 2, fm.S - 4, fm.T - 4);
                if (fu.C) {
                    fm.c(bx4, bb3.V + 4, bb3.W + 4, fm.S - 8, fm.T - 8, 4);
                } else {
                    bx bx5 = bx4;
                    object = bb3;
                    int n3 = 0;
                    while (n3 <= ((bb)object).c) {
                        int n4 = 0;
                        while (n4 <= ((bb)object).d) {
                            ((bb)object).e = 12;
                            if (n4 == 0) {
                                ((bb)object).e = 12;
                            }
                            if (n3 == ((bb)object).c) {
                                if (n4 == ((bb)object).d) {
                                    bx5.a(fm.aP[((bb)object).e], ((fm)object).V + 4 + (fm.S - 8) - 32, ((fm)object).W + 4 + fm.T - 8 - 32, 0);
                                } else {
                                    bx5.a(fm.aP[((bb)object).e], ((fm)object).V + 4 + (fm.S - 8) - 32, ((fm)object).W + 4 + (n4 << 5), 0);
                                }
                            } else if (n4 == ((bb)object).d) {
                                bx5.a(fm.aP[((bb)object).e], ((fm)object).V + 4 + (n3 << 5), ((fm)object).W + 4 + fm.T - 8 - 32, 0);
                            } else {
                                bx5.a(fm.aP[((bb)object).e], ((fm)object).V + 4 + (n3 << 5), ((fm)object).W + 4 + (n4 << 5), 0);
                            }
                            ++n4;
                        }
                        ++n3;
                    }
                }
                bx4.a(bb3.ba, bb3.V + fm.S / 2 - 54, bb3.W + fm.T / 2 - 52, 0);
                bx4.a(bb3.ba, 0, 0, 54, 105, 2, bb3.V + fm.S / 2, bb3.W + fm.T / 2 - 52, 0);
                object = (bw)bb3.B.a(bb3.l);
                int n5 = 0;
                while (n5 < bb3.r.length) {
                    block47: {
                        block44: {
                            block46: {
                                block45: {
                                    block43: {
                                        if (bb3.bx != -1) break block43;
                                        bx4.a(cg.au, (int)bb3.r[n5].a, (int)bb3.r[n5].b, 3);
                                        break block44;
                                    }
                                    if (!b) break block45;
                                    if (bw == n5) {
                                        bx4.a(cg.ap, (int)bb3.s[n5].a, (int)bb3.s[n5].b, 3);
                                        ((bw)object).a(bx4, (int)bb3.s[n5].a, (int)bb3.s[n5].b, 20, 0, 0);
                                    } else {
                                        bx4.a(cg.au, (int)bb3.s[n5].a, (int)bb3.s[n5].b, 3);
                                    }
                                    break block44;
                                }
                                if (bw != n5) break block46;
                                bx4.a(cg.ap, (int)bb3.s[n5].a, (int)bb3.s[n5].b, 3);
                                ((bw)object).a(bx4, (int)bb3.s[n5].a, (int)bb3.s[n5].b, 20, 0, 0);
                                break block44;
                            }
                            if (bb3.bx == n5) break block47;
                            bx4.a(cg.au, (int)bb3.s[n5].a, (int)bb3.s[n5].b, 3);
                        }
                        if (!fu.B && bb3.o && bb3.k > -1) {
                            if (fa.ch == 0) {
                                fa.ch = aq.a(fa.da.a);
                                fa.ci = aq.b(fa.da.a) / 10;
                            }
                            bx4.a(fa.da, 0, 0, fa.ch, fa.ci, 0, (int)bb3.s[bb3.k].a, (int)bb3.s[bb3.k].b - fu.aj % 5 - 10, 3);
                        }
                    }
                    ++n5;
                }
                n5 = 0;
                while (n5 < bb3.A.c()) {
                    dy dy2 = (dy)bb3.A.a(n5);
                    dy2.a(bx4);
                    ++n5;
                }
                if (!(fu.p.a || fu.s != null || fu.t != null || fm.aO != 1 && fm.aU <= 0 || z == null)) {
                    n5 = 0;
                    while (n5 < z.c()) {
                        bt bt2 = (bt)z.a(n5);
                        bt2.a(bx4, bt2.h, bt2.i);
                        ++n5;
                    }
                }
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
            o.f.a(bx2, df.gn, this.V + 5, this.W + 5, 0, false);
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a() {
        try {
            if (bv == 0) {
                if (fm.aO == 1) {
                    if (this.aY != null) {
                        this.aY.c();
                    }
                    if (fu.B) {
                        this.by.c();
                    } else {
                        p.e.a();
                    }
                    Object object = this.B;
                    if (((et)object).c() == 0) {
                        fm.aO = 0;
                        return;
                    }
                    int n2 = this.l;
                    if (fm.bi < fm.aX + 2 && ++fm.bi == fm.aX) {
                        bb bb2 = this;
                        Object object2 = bb2.B;
                        bb2.bj = null;
                        bb2.bk = null;
                        bb2.bl = null;
                        if (bb2.l >= ((et)object2).c() || bb2.l < 0) {
                            if (bb2.l > ((et)object2).c() - 1) {
                                bb2.l = ((et)object2).c() - 1;
                            }
                            fm.bi = 0;
                        } else if (((bw)(object2 = (bw)((et)object2).a(bb2.l))).b()) {
                            fm.bi = 0;
                        } else {
                            if (((bw)object2).u == 9) {
                                ah.i = (eb)object2;
                                bb2.R = true;
                            } else {
                                bb2.R = false;
                            }
                            bb2.bp = ((bw)object2).g;
                            bb2.br = ((bw)object2).N;
                            if (((bw)object2).u == 3 || bb2.K == 8) {
                                bb2.bl = ((bw)object2).l;
                                bb2.bo = ((bw)object2).n;
                            }
                            bb2.aY = null;
                            if (fm.aU > 0) {
                                int n3 = 1;
                                bb2.bj = ((bw)object2).k;
                                bb2.bm = ((bw)object2).m;
                                if (((bw)object2).k != null) {
                                    n3 = 1 + bb2.bj.length;
                                }
                                if (((bw)object2).l != null) {
                                    n3 += ((bw)object2).l.length;
                                }
                                if (n3 * fu.ac > fm.U) {
                                    bb2.aY = new bp(fm.aV, fm.aW, fm.aU, fm.U, 0, 0, n3 * fu.ac - fm.U);
                                } else if (fu.B) {
                                    bb2.aY = new bp(fm.aV, fm.aW, fm.aU, fm.U, 0, 0, 0);
                                }
                            } else {
                                bb2.bq = ((bw)object2).s;
                                bb2.a((bw)object2);
                                bb2.bs = bb2.l % bb2.f < 2 ? bb2.V + fm.aM / 2 + bb2.l % bb2.f * fm.aM : (bb2.l % bb2.f < 5 ? bb2.V + fm.aM / 2 + bb2.l % bb2.f * fm.aM - bb2.bq / 2 : bb2.V + fm.aM / 2 + bb2.l % bb2.f * fm.aM - bb2.bq);
                            }
                        }
                    }
                    if (this.bj != null || n2 < 0 || n2 >= ((et)object).c()) return;
                    object = (bw)((et)object).a(n2);
                    if (((bw)object).u == 5) return;
                    if (((bw)object).k == null) {
                        if (((bw)object).o % 100 == 3) {
                            if (this.K == 0) {
                                q.a().a((byte)0, (byte)((bw)object).O);
                            }
                            ++((bw)object).o;
                            return;
                        } else {
                            ++((bw)object).o;
                        }
                        return;
                    }
                    this.bj = ((bw)object).k;
                    this.bm = ((bw)object).m;
                    this.a((bw)object);
                    return;
                }
                fm.bi = 0;
                return;
            }
            if (bv != 1) return;
            int n4 = 0;
            while (n4 < this.A.c()) {
                dy dy2 = (dy)this.A.a(n4);
                dy2.a();
                if (dy2.y) {
                    this.A.d(dy2);
                }
                ++n4;
            }
            if (this.j > -1) {
                cx cx2 = new cx(34, (int)this.s[this.j].a, (int)this.s[this.j].b);
                this.A.a(cx2);
                q.a().d((byte)2, (byte)this.j);
                this.bx = this.j;
                this.j = -1;
                this.o = false;
                m = true;
                bb.f();
            }
            if (!a) {
                cp cp2 = cp.a(this.t, this.q[bw]);
                cp2.a();
                this.J += 0.5f;
                this.t.a(cp2.a * this.J, cp2.b * this.J);
                if (bb.a(this.t, this.q[bw])) {
                    bw = (byte)-1;
                    a = true;
                }
            }
            if (this.i >= 30) {
                n = false;
            }
            if (!n) return;
            fu.T = false;
            this.p = true;
            this.o = true;
            if (this.p) {
                int n5 = 0;
                int n6 = 0;
                if (this.i > 16) {
                    n5 = ak.c(0, 2);
                }
                n6 = n5 == 0 ? 2 : 4;
                n5 = 0;
                while (n5 < n6) {
                    boolean bl2 = false;
                    int n7 = ak.c(0, 5);
                    int n8 = 0;
                    while (n8 < this.C.length) {
                        if (n7 == this.C[n8]) {
                            bl2 = true;
                        }
                        ++n8;
                    }
                    if (bl2) continue;
                    this.C[n5] = n7;
                    ++n5;
                }
                this.D = cp.a(this.r[this.C[0]], this.r[this.C[1]]);
                this.E = cp.a(this.r[this.C[1]], this.r[this.C[0]]);
                this.D.a();
                this.E.a();
                if (this.C[2] > -1 && this.C[3] > -1) {
                    this.F = cp.a(this.r[this.C[2]], this.r[this.C[3]]);
                    this.G = cp.a(this.r[this.C[3]], this.r[this.C[2]]);
                    this.F.a();
                    this.G.a();
                }
                this.p = false;
                this.H = this.i < 16 ? this.i : 16;
                return;
            }
            if (this.H < 16.0f) {
                this.H += this.I;
            }
            this.r[this.C[0]].a(this.D.a * this.H, this.D.b * this.H);
            this.r[this.C[1]].a(this.E.a * this.H, this.E.b * this.H);
            if (this.C[2] > -1 && this.C[3] > -1) {
                this.r[this.C[2]].a(this.F.a * this.H, this.F.b * this.H);
                this.r[this.C[3]].a(this.G.a * this.H, this.G.b * this.H);
            }
            if (!bb.a(this.r[this.C[0]], this.q[this.C[1]])) return;
            this.r[this.C[0]].a(this.q[this.C[1]]);
            this.r[this.C[1]].a(this.q[this.C[0]]);
            this.q[this.C[0]].a(this.r[this.C[0]]);
            this.q[this.C[1]].a(this.r[this.C[1]]);
            if (this.C[2] > -1 && this.C[3] > -1) {
                this.r[this.C[2]].a(this.q[this.C[3]]);
                this.r[this.C[3]].a(this.q[this.C[2]]);
                this.q[this.C[2]].a(this.r[this.C[2]]);
                this.q[this.C[3]].a(this.r[this.C[3]]);
            }
            if (this.i == 29) {
                this.o = true;
                this.k = 0;
                if (!fu.B) {
                    this.aa = y;
                }
            }
            this.p = true;
            ++this.i;
            int n9 = 0;
            while (n9 < this.C.length) {
                this.C[n9] = -1;
                ++n9;
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
        }
    }

    private void a(bw bw2) {
        int n2 = 0;
        if (p.e.b > 0) {
            n2 = p.e.b / fm.aM;
        }
        int n3 = 1;
        this.bj = bw2.k;
        this.bm = bw2.m;
        if (bw2.k != null) {
            n3 = 1 + this.bj.length;
        }
        if (bw2.l != null) {
            n3 += bw2.l.length;
        }
        if (this.l / this.f < n2 + 0) {
            this.bt = this.W + (this.l / this.f + 1) * fm.aM + 2;
            if (this.bt - p.e.b + (n3 + 1) * fu.ac > fu.Y - (fu.ab - 5)) {
                this.bt = fu.Y - (fu.ab - 5) - ((n3 + 1) * fu.ac - p.e.b);
            }
        } else {
            this.bt = this.W + this.l / this.f * fm.aM - 7 - n3 * fu.ac - p.e.b;
            if (this.bt - p.e.b < 6) {
                this.bt = 6 + p.e.b;
            }
        }
        if ((n3 + 1) * fu.ac > fm.U) {
            this.aY = new bp(this.bs, this.bt, this.bq, fm.U, 0, 0, (n3 + 1) * fu.ac - fm.U);
        }
    }

    public final void c() {
        fm.aO = 0;
        super.c();
    }

    private static boolean a(cp cp2, cp cp3) {
        float f2;
        float f3 = cp3.a - cp2.a;
        float f4 = cp3.b - cp2.b;
        f4 = ak.a(f3 * f3 + f4 * f4);
        return f2 < 20.0f;
    }

    public final void d() {
        et et2 = this.B;
        if (fm.aO == 1) {
            int n2 = this.l;
            boolean bl2 = false;
            if (bv == 1) {
                if (this.o) {
                    if (fu.am[4]) {
                        --this.k;
                        if (this.k < 0) {
                            this.k = 4;
                        }
                        fu.d(4);
                    } else if (fu.am[6]) {
                        ++this.k;
                        if (this.k > 4) {
                            this.k = 0;
                        }
                        fu.d(6);
                    }
                }
            } else {
                if (this.aY != null) {
                    if (fu.am[2]) {
                        this.aY.e = this.aY.e > 0 ? (this.aY.e -= fu.ac) : 0;
                        fu.d(2);
                    } else if (fu.am[8]) {
                        this.aY.e = this.aY.e < this.aY.g ? (this.aY.e += fu.ac) : this.aY.g;
                        fu.d(8);
                    }
                } else if (fu.am[2]) {
                    this.l -= this.f;
                    fu.d(2);
                    bl2 = true;
                } else if (fu.am[8]) {
                    this.l += this.f;
                    fu.d(8);
                    bl2 = true;
                }
                if (fu.am[4]) {
                    if (this.l % this.f == 0) {
                        fm.aO = 0;
                    } else {
                        --this.l;
                    }
                    fu.d(4);
                    bl2 = true;
                } else if (fu.am[6]) {
                    ++this.l;
                    fu.d(6);
                    bl2 = true;
                }
                if (bl2) {
                    this.aY = null;
                    this.l = cg.a(this.l, et2.c() - 1, false);
                    ev.g = 10;
                }
                if (n2 != this.l) {
                    p.e.a(0, (this.l / this.f - 1) * fm.aM);
                    fm.bi = 0;
                }
            }
        }
        super.d();
    }

    public final void e() {
        int n2;
        int n3;
        if (bv == 1) {
            n3 = aq.a(cg.au.a);
            n2 = aq.b(cg.au.a);
            if (this.o) {
                int n4 = 0;
                while (n4 < this.q.length) {
                    if (fu.b((int)this.s[n4].a - n3 / 2, (int)this.s[n4].b - n2 / 2, n3, n2)) {
                        this.j = n4;
                        fu.T = false;
                        break;
                    }
                    ++n4;
                }
            }
        } else if (bv == 0) {
            n3 = 0;
            if (this.aY != null && fu.c(this.aY.c, this.aY.d, this.aY.a, this.aY.b)) {
                this.aY.a();
                n3 = 1;
            }
            if (fu.B && n3 == 0) {
                this.by.a();
                p.e.b = this.by.f;
            }
            if (fu.b(this.V, this.W, this.f * fm.aM, fm.T - fm.aN / 2) && n3 == 0) {
                n2 = (fu.af - this.V) / fm.aM + (fu.ag - this.W + p.e.b) / fm.aM * this.f;
                if (n2 >= 0 && n2 < this.B.c()) {
                    fu.T = false;
                    fm.bi = 0;
                    this.l = n2;
                    if (fm.aO != 1) {
                        fm.aO = 1;
                    }
                } else {
                    fm.bi = 0;
                    this.l = -1;
                }
            }
        }
        if (!(z == null || fu.p.a || fu.s != null || fu.t != null || fm.aO != 1 && fm.aU <= 0)) {
            n3 = 0;
            while (n3 < z.c()) {
                bt bt2 = (bt)z.a(n3);
                bt2.b();
                ++n3;
            }
        }
        super.e();
    }

    public final void b(int n2, int n3) {
        super.b(n2, n3);
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (m) {
                    fu.c.c();
                    break;
                }
                this.c();
                break;
            }
            case 0: {
                if (n || this.o) {
                    return;
                }
                n = true;
                this.i = 0;
                this.H = 0.0f;
                if (!fu.B) {
                    this.aa = null;
                    this.Z = null;
                    this.Y = null;
                }
                bb.f();
                break;
            }
            case 1: {
                if (m) break;
                q.a().d((byte)1, (byte)this.l);
                if (fu.B) break;
                this.aa = u;
                this.Z = null;
                this.Y = null;
                break;
            }
            case 2: {
                q.a().d((byte)0, (byte)0);
                break;
            }
            case 3: {
                this.j = this.k;
                if (fu.B) break;
                this.aa = x;
                this.Y = w;
                this.aT.a = df.aa;
                this.Z = this.aT;
                break;
            }
            case 4: {
                q.a().d((byte)1, (byte)this.l);
                if (!fu.B) {
                    this.aa = u;
                    this.Z = null;
                    this.Y = null;
                }
                m = false;
                n = false;
                this.o = false;
                this.p = true;
                b = false;
                this.i = 0;
                this.j = -1;
                this.k = -1;
                this.bx = -1;
                bw = (byte)-1;
                this.J = 1.0f;
                this.t = new cp(this.V + fm.S / 2, this.W + fm.T / 2);
            }
        }
        super.a(n2, n3);
    }
}

