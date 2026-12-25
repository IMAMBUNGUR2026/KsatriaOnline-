/*
 * Decompiled with CFR 0.152.
 */
public final class ag
extends p {
    private static ag k;
    public et a = new et("List_server vecListServer");
    public static et b;
    public static boolean g;
    private int l;
    private int m;
    private int n;
    private int o = 50;
    private int p = 0;
    private int q;
    private int r;
    private int s = 0;
    private int t = 0;
    private int u;
    private int v;
    private bt w;
    private bt x;
    private bt y;
    private bt z;
    private bt A;
    private bt B;
    private bt C;
    private bt D;
    private bt E;
    private bt F;
    private bt G;
    private bt H;
    private bt I;
    private bt J;
    private bt K;
    private bp L;
    public String h;
    public byte i;
    public byte j;
    private byte[] M;
    private byte N;

    static {
        b = new et("List_server vecMyFriend");
        new et("List_server vecMyFriend");
        g = false;
    }

    public static ag b() {
        if (k == null) {
            k = new ag();
            return k;
        }
        return k;
    }

    public ag() {
        int[][] nArrayArray = new int[][]{{6, 20}, {22, 18}, {38, 20}, {14, 8}, {30, 8}};
        byte[] byArray = new byte[4];
        byArray[1] = 1;
        byArray[2] = 2;
        byArray[3] = 1;
        this.M = byArray;
        this.N = 0;
        this.z = new bt(df.aa, -1);
        this.w = new bt(df.bM, 1, this);
        this.x = new bt(df.Y, 3, this);
        this.y = new bt(df.bL, 4, this);
        this.B = new bt(df.dl, 5, this);
        this.A = new bt(df.dm, 6, this);
        this.C = new bt(df.V, 0, this);
        this.D = new bt(df.V, 2, this);
        this.E = new bt(df.eN, 7, this);
        this.F = new bt(df.eT, 8, this);
        this.G = new bt(df.bL, 10, this);
        this.H = new bt(df.eH, 11, this);
        this.I = new bt(df.fb, 12, this);
        this.J = new bt(df.ff, 13, this);
        this.K = new bt(df.et, 14, this);
    }

    public final void g() {
        this.z.a = df.aa;
        this.w.a = df.bM;
        this.x.a = df.Y;
        this.y.a = df.bL;
        this.B.a = df.dl;
        this.A.a = df.dm;
        this.C.a = df.V;
        this.D.a = df.V;
        this.E.a = df.eN;
        this.F.a = df.eT;
        this.G.a = df.bL;
        this.H.a = df.eH;
        this.I.a = df.fb;
        this.J.a = df.ff;
        this.K.a = df.et;
    }

    public final void c() {
        this.a(fu.a);
    }

    public final void a(byte by2) {
        this.j = by2;
        this.o = 50;
        if (this.j == 2) {
            this.o = 70;
        }
        this.u = fu.X / 4 * 3;
        this.v = fu.Y / 5 << 2;
        if (this.u < 160) {
            this.u = 160;
        } else if (this.u > 280) {
            this.u = 280;
        }
        if (this.v < 210) {
            this.v = 210;
        } else if (this.v > 280) {
            this.v = 280;
        }
        this.s = fu.Z - this.u / 2;
        this.t = fu.aa - this.v / 2;
        this.l = 0;
        this.p = (this.v - fu.ab) / this.o + 3;
        if (this.a.c() > 0) {
            this.i();
            p.e.a(0, this.a.c() * this.o - this.v + fu.ab + 10, 0, 0);
            this.L = new bp(this.s, this.t, this.u, this.v, this.o, 0, p.e.f);
            this.q = 0;
            this.r = this.p;
            if (this.r > this.a.c()) {
                this.r = this.a.c();
            }
            this.j();
        }
        if (fu.B) {
            this.z.a(this.s + this.u - 12, this.t + 10, cf.t, "");
        }
        this.Z = this.z;
    }

    public final void b(int n2, int n3) {
        switch (n2) {
            case -1: {
                if (this.c == fu.v) {
                    this.c.a(this.c.c);
                    break;
                }
                this.c.c();
            }
        }
        super.b(n2, n3);
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                fa fa2 = (fa)b.a(((ag)object).l);
                q.a().a((byte)3, fa2.cB);
                b.b(((ag)object).l);
                if (((ag)object).l > 0) {
                    --((ag)object).l;
                }
                if (b.c() == 0) {
                    ((cg)object).Y = null;
                    ((cg)object).aa = null;
                }
                fu.j();
                return;
            }
            case 2: {
                fu.c(df.bc, ((ag)object).C);
                return;
            }
            case 1: {
                Object object = (fa)((ag)object).a.a(((ag)object).l);
                if (object == null || ((fa)object).bD == -1) break;
                fu.g.a(((fa)object).cB, "", "", (byte)0, true);
                fu.h();
                return;
            }
            case 3: {
                if (((ag)object).j == 1 || ((ag)object).j == 0 || ((ag)object).j == 6) {
                    fa fa3;
                    fa fa4;
                    et et2 = new et("List_server menu");
                    if (((ag)object).j == 0) {
                        et2.a(((ag)object).w);
                        et2.a(((ag)object).D);
                        et2.a(((ag)object).J);
                    }
                    if (((ag)object).j != 6 && ((ag)object).l >= 0 && ((ag)object).l < ((ag)object).a.c() && (fa4 = (fa)((ag)object).a.a(((ag)object).l)) != null && fa4.cw == 1 && fa4.bD != -1 && fa4.cB.compareTo(cn.g.cB) != 0) {
                        et2.a(((ag)object).y);
                    }
                    if (((ag)object).j == 6 && (fa3 = (fa)((ag)object).a.a(((ag)object).l)) != null && fa3.bD != -1 && fa3.cB.compareTo(cn.g.cB) != 0) {
                        et2.a(((ag)object).y);
                        et2.a(((ag)object).K);
                    }
                    if (((ag)object).i != 99) {
                        if (((ag)object).i != 0) {
                            ((ag)object).B.a = String.valueOf(df.dl) + ak.e(((ag)object).i);
                            et2.a(((ag)object).B);
                        }
                        if (((ag)object).i >= 0) {
                            ((ag)object).A.a = String.valueOf(df.dm) + (((ag)object).i + 2);
                            et2.a(((ag)object).A);
                        }
                    }
                    fu.p.a(et2, 2, df.cG, false, null);
                    return;
                }
                if (((ag)object).j == 5 || ((ag)object).j == 4) {
                    if (((ag)object).l >= 0 && ((ag)object).l < ((ag)object).a.c()) {
                        fa fa5 = (fa)((ag)object).a.a(((ag)object).l);
                        if (fa5.cB.compareTo(cn.g.cB) != 0) {
                            et et3 = new et("List_server menu3");
                            if (((ag)object).j == 4) {
                                if (cn.g.cO.o >= 125) {
                                    et3.a(((ag)object).E);
                                    if (cn.g.cO.o >= 126) {
                                        et3.a(((ag)object).F);
                                    }
                                }
                                et3.a(((ag)object).I);
                            }
                            if (fa5 != null && fa5.cw == 1 && fa5.bD != -1 && fa5.cB.compareTo(cn.g.cB) != 0) {
                                et3.a(((ag)object).y);
                                et3.a(((ag)object).w);
                            }
                            fu.p.a(et3, 2, df.cX, false, null);
                        }
                    }
                    return;
                }
                if (((ag)object).j != 3) break;
                if (((ag)object).l >= 0 && ((ag)object).l < ((ag)object).a.c()) {
                    en en2 = (en)((ag)object).a.a(((ag)object).l);
                    if (en2.k != -1) {
                        et et4 = new et("List_server menu2");
                        et4.a(((ag)object).G);
                        et4.a(((ag)object).H);
                        fu.p.a(et4, 2, df.eF, false, null);
                    }
                }
                return;
            }
            case 4: {
                if (((ag)object).l < 0 || ((ag)object).l >= ((ag)object).a.c()) {
                    return;
                }
                fa fa6 = (fa)((ag)object).a.a(((ag)object).l);
                if (fa6 == null || fa6.bD == -1) break;
                if (((ag)object).j == 6) {
                    q.a().a(fa6.cB, fx.i);
                    return;
                }
                q.a().a(fa6.cB, (byte)0);
                return;
            }
            case 5: {
                q.a().e((byte)(ak.e(((ag)object).i) - 1));
                fu.a(df.aH, new bt(df.at, -1));
                return;
            }
            case 6: {
                q.a().e((byte)ak.e(((ag)object).i + 1));
                fu.a(df.aH, new bt(df.at, -1));
                return;
            }
            case 7: {
                fa fa7;
                if (((ag)object).l >= 0 && ((ag)object).l < ((ag)object).a.c() && (fa7 = (fa)((ag)object).a.a(((ag)object).l)) != null) {
                    et et5 = new et("List_server menu4");
                    if (cn.g.cO.o == 127) {
                        et5.a(new bt(df.gy[1], 9, 126, (cg)object));
                    }
                    if (cn.g.cO.o >= 126) {
                        et5.a(new bt(df.gy[2], 9, 125, (cg)object));
                    }
                    if (cn.g.cO.o >= 125) {
                        et5.a(new bt(df.gy[3], 9, 124, (cg)object));
                        et5.a(new bt(df.gy[4], 9, 123, (cg)object));
                        et5.a(new bt(df.gy[5], 9, 122, (cg)object));
                    }
                    fu.p.a(et5, 2, fa7.cB, false, null);
                }
                return;
            }
            case 8: {
                Object object = (fa)((ag)object).a.a(((ag)object).l);
                if (object == null) break;
                q.a().f((byte)18, ((fa)object).cB);
                return;
            }
            case 9: {
                Object object = (fa)((ag)object).a.a(((ag)object).l);
                if (object != null) {
                    q.a().a((byte)4, (byte)n3, ((fa)object).cB);
                }
                fu.a(df.aH);
                return;
            }
            case 10: {
                Object object = (en)((ag)object).a.a(((ag)object).l);
                if (object == null || ((en)object).k == -1) break;
                q.a().b((byte)15, ((en)object).b);
                fu.a(df.aE, new bt(df.aa, -1));
                return;
            }
            case 11: {
                Object object = (en)((ag)object).a.a(((ag)object).l);
                if (object == null || ((en)object).k == -1) break;
                q.a().b((byte)13, ((en)object).b);
                fu.a(df.aE, new bt(df.aa, -1));
                return;
            }
            case 12: {
                Object object = (fa)((ag)object).a.a(((ag)object).l);
                if (object == null) break;
                q.a().e((byte)14, ((fa)object).cB);
                fu.a(df.aE, new bt(df.aa, -1));
                return;
            }
            case 13: {
                q.a().a((byte)4, "");
                fu.a(df.aH, new bt(df.at, -1));
                return;
            }
            case 14: {
                if (((ag)object).l < 0 || ((ag)object).l >= ((ag)object).a.c()) {
                    return;
                }
                Object object = (fa)((ag)object).a.a(((ag)object).l);
                if (object == null || ((fa)object).bD == -1) break;
                q.a().h((byte)0, ((fa)object).cB);
            }
        }
    }

    public final void a(bx bx2) {
        if (this.c != null) {
            this.c.a(bx2);
        }
        if (fu.a != this) {
            return;
        }
        fu.a(bx2);
        cg.a(bx2, this.s, this.t, this.u, this.v, this.h);
        bx2.a(this.s, this.t + fu.ab);
        bx2.d(3, 0, this.u, this.v - fu.ab);
        if (this.a == null) {
            return;
        }
        if (this.a.c() > 0) {
            if (this.j == 3) {
                int n2 = 5;
                bx bx3 = bx2;
                ag ag2 = this;
                bx3.a(-6517641);
                bx3.c(3, -p.e.b + 5 + ag2.l * ag2.o + 1, ag2.u - 6, ag2.o - 1);
                bx3.a(0, -p.e.b);
                n2 = 5 + ag2.q * ag2.o;
                int n3 = ag2.q;
                while (n3 < ag2.r) {
                    en en2 = (en)ag2.a.a(n3);
                    if (en2.k == -1) {
                        o.f.a(bx3, en2.c, 20, n2 + 5, 0, true);
                        n2 += ag2.o;
                    } else {
                        fe fe2 = bk.i(en2.a);
                        if (fe2.a != null) {
                            if (aq.b(fe2.a.a) / 18 == 3) {
                                if (fu.aj % 6 == 0) {
                                    int n4 = ag2.M.length;
                                    if (n4 == 0) {
                                        n4 = 1;
                                    }
                                    ag2.N = (byte)((ag2.N + 1) % n4);
                                }
                                bx3.a(fe2.a, 0, ag2.M[ag2.N] * 18, 18, 18, 0, 9, n2 + 11, 3);
                            } else {
                                bx3.a(fe2.a, 9, n2 + 11, 3);
                            }
                        }
                        if (cn.g.cO != null && cn.g.cO.c.compareTo(en2.c) == 0) {
                            cg.a(bx3, String.valueOf(en2.c) + " - " + en2.d, 20, n2 + 5, 0);
                        } else {
                            o.f.a(bx3, String.valueOf(en2.c) + " - " + en2.d, 20, n2 + 5, 0, true);
                        }
                        o.j.a(bx3, en2.e, 10, n2 + 20, 0, true);
                        if (en2.k < 4) {
                            o.f.a(bx3, String.valueOf(df.dN) + " " + df.gx[en2.k], 10, n2 + 35, 0, true);
                        } else {
                            o.j.a(bx3, String.valueOf(df.dN) + " " + (en2.k + 1), 10, n2 + 35, 0, true);
                        }
                        n2 += ag2.o;
                        if (n3 < ag2.a.c() - 1) {
                            bx3.a(cg.aL[4]);
                            bx3.c(4, n2, ag2.u - 8, 1);
                        }
                    }
                    ++n3;
                }
            } else {
                this.a(bx2, 5);
            }
        } else if (this.j == 0) {
            o.j.a(bx2, df.bf, this.u / 2, 5, 2, true);
        } else {
            o.j.a(bx2, df.dn, this.u / 2, 5, 2, true);
        }
        if (!fu.p.a && fu.s == null && fu.a == this && !d.b && fu.t == null) {
            super.a(bx2);
        }
    }

    private void a(bx bx2, int n2) {
        bx2.a(-6517641);
        bx2.c(3, -p.e.b + 5 + this.l * this.o + 1, this.u - 6, this.o - 1);
        bx2.a(0, -p.e.b);
        n2 = 5 + this.q * this.o;
        int n3 = this.q;
        while (n3 < this.r) {
            if (n3 >= 0 && n3 < this.a.c()) {
                fa fa2 = (fa)this.a.a(n3);
                if (fa2.bD == -1) {
                    fa2.i(bx2, 50, n2 + 5);
                    n2 += this.o;
                    if (n3 < this.a.c() - 1) {
                        bx2.a(cg.aL[4]);
                        bx2.c(4, n2, this.u - 8, 1);
                    }
                } else {
                    fa2.b(bx2, 20, n2 + 40, 0);
                    int n4 = n2 + 10;
                    int n5 = 40;
                    int n6 = fa2.cw;
                    Object object = bx2;
                    int n7 = 0;
                    if (n6 == 0) {
                        n7 = 2;
                    }
                    cf.s.b(n7, 40, n4, 0, 3, (bx)object);
                    if (fa2.cB.compareTo(cn.g.cB) == 0) {
                        object = fa2.c(" - ");
                        n6 = 0;
                        if (fa2.cO != null) {
                            n6 = 16;
                            fa2.a(bx2, 59, n2 + 5 + 6, -1);
                        }
                        cg.a(bx2, (String)object, n6 + 50, n2 + 5, 0, 0);
                    } else {
                        fa2.i(bx2, 50, n2 + 5);
                    }
                    n5 = 40;
                    if (n3 == this.l) {
                        bx2.d(35, p.e.b, this.u - 40, this.v - fu.ab);
                        n5 = 40 - this.m;
                    }
                    if (this.j == 6) {
                        if (fa2.bD < 4) {
                            o.f.a(bx2, String.valueOf(df.dN) + " " + df.gx[fa2.bD], n5, n2 + 35, 0, true);
                        } else {
                            o.j.a(bx2, String.valueOf(df.dN) + " " + (fa2.bD + 1), n5, n2 + 35, 0, true);
                        }
                        o.j.a(bx2, fa2.cD, n5, n2 + 20, 0, true);
                    } else {
                        if (this.j == 4 || this.j == 5) {
                            o.j.a(bx2, String.valueOf(df.ad) + fa2.by, n5, n2 + 20, 0, true);
                            o.j.a(bx2, en.a(fa2.cO.o), n5, n2 + 35, 0, true);
                        } else {
                            o.j.a(bx2, fa2.cD, n5, n2 + 20, 0, true);
                        }
                        if (this.j == 1) {
                            if (fa2.bD < 4) {
                                o.f.a(bx2, String.valueOf(df.dN) + " " + df.gx[fa2.bD], n5, n2 + 35, 0, true);
                            } else {
                                o.j.a(bx2, String.valueOf(df.dN) + " " + (fa2.bD + 1), n5, n2 + 35, 0, true);
                            }
                        }
                    }
                    if (n3 == this.l) {
                        bx2.d(5, p.e.b, this.u - 10, this.v - fu.ab);
                    }
                    n2 += this.o;
                    if (n3 < this.a.c() - 1) {
                        bx2.a(cg.aL[4]);
                        bx2.c(4, n2, this.u - 8, 1);
                    }
                }
            }
            ++n3;
        }
    }

    public final void a() {
        this.c.a();
        if (this.n > 0) {
            this.m += 2;
            if (this.m > this.n) {
                this.m = 0;
            }
        }
        if (this.a.c() > 0) {
            if (fu.B && this.L != null) {
                this.L.c();
            } else {
                p.e.a();
            }
            if (p.e.b != p.e.d) {
                this.h();
                return;
            }
        } else if (this.aa != null || this.Y != null) {
            this.aa = null;
            this.Y = null;
        }
    }

    public final void d() {
        if (this.a.c() > 0) {
            int n2 = this.l--;
            if (fu.am[2]) {
                fu.d(2);
            } else if (fu.am[8]) {
                ++this.l;
                fu.d(8);
            }
            this.l = cg.a(this.l, this.a.c() - 1, false);
            if (n2 != this.l) {
                this.i();
                p.e.a(0, this.l * this.o - this.v / 2 + 40 + fu.ab);
            }
        }
        super.d();
    }

    public final void e() {
        if (this.a.c() > 0) {
            if (fu.b(this.s, this.t + fu.ab, this.u, this.v - fu.ab)) {
                int n2 = (p.e.b + fu.ag - this.t - fu.ab) / this.o;
                if (n2 >= 0 && n2 < this.a.c()) {
                    fu.T = false;
                    if (n2 == this.l) {
                        this.x.a();
                    } else {
                        this.l = n2;
                        this.i();
                    }
                } else {
                    this.l = 0;
                }
                fu.T = false;
            }
            if (fu.B && this.L != null) {
                this.L.a();
                p.e.b = this.L.f;
            }
        }
        super.e();
    }

    public final void h() {
        this.q = p.e.b / this.o - 1;
        if (this.q < 0) {
            this.q = 0;
        }
        this.r = this.q + this.p;
        if (this.r > this.a.c()) {
            this.r = this.a.c();
            this.q = this.r - this.p;
            if (this.q < 0) {
                this.q = 0;
            }
        }
    }

    public final void i() {
        if (this.a == null || this.l == -1 || this.l > this.a.c() - 1) {
            return;
        }
        this.m = 0;
        String string = "";
        int n2 = 40;
        if (this.j == 3) {
            en en2 = (en)this.a.a(this.l);
            if (en2.k != -1) {
                string = en2.e;
            }
            n2 = 20;
        } else {
            fa fa2 = (fa)this.a.a(this.l);
            string = fa2.cD;
        }
        if (this.j == 2) {
            n2 = 50;
        }
        this.n = o.i.a(string) - (this.u - n2) + 5;
        if (this.n > 0) {
            this.n += 25;
        }
    }

    public final void j() {
        if (this.a.c() > 0 && !fu.B) {
            this.Y = this.x;
            if (this.j == 0) {
                this.aa = this.w;
            }
        }
    }

    public final void k() {
        p.e.a(0, this.a.c() * this.o - this.v + fu.ab + 10, 0, 0);
        this.L = new bp(this.s, this.t, this.u, this.v, this.o, 0, p.e.f);
    }
}

