/*
 * Decompiled with CFR 0.152.
 */
public final class ed
extends p {
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    public String a = "";
    private static int[] r;
    public int b = -1;
    public int[] g = new int[2];
    private static j[][] s;
    public byte h = (byte)-1;
    private boolean t = false;
    private fm u;
    private aw v = new aw();
    public bt i;
    private bt w;
    private bt x;
    private bt y;
    private dz z;
    private dz A;
    private bp B;
    private cj[] C = new cj[2];
    public String[] j = new String[2];
    private boolean D = false;

    public final void c() {
        this.a(fu.a);
    }

    public final void a(p p2) {
        this.c = p2;
        super.a(p2.c);
        this.u.aY = null;
    }

    public final void b(int n2, int n3) {
        switch (n2) {
            case 6: {
                fu.c(df.ct, new bt(df.aZ, 1, this));
                break;
            }
            case 7: {
                this.g();
                break;
            }
            case 8: {
                q.a().a((byte)6, "", (byte)0, (short)0, 0);
                break;
            }
            case 9: {
                ed ed2 = this;
                et et2 = new et("Buy_sell_scr menu");
                et2.a(ed2.x);
                et2.a(ed2.w);
                if (!fu.B) {
                    et2.a(ed2.y);
                }
                fu.p.a(et2, 2, df.Z, false, null);
            }
        }
        fu.m();
        super.b(n2, n3);
    }

    public final void a_(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (this.h == -1) {
                    this.h = 1;
                    this.Y = null;
                    this.aa = null;
                } else if (this.h == 0) {
                    this.h = (byte)2;
                    this.Y = null;
                    this.aa = null;
                }
                q.a().a((byte)4, "", (byte)0, (short)0, 0);
                fm.bi = 0;
                return;
            }
            case 1: {
                this.z.a(df.cp, new bt(df.cq, 0, this), true, df.aZ);
                fu.s = this.z;
            }
        }
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                n2 = 0;
                try {
                    n2 = Integer.parseInt(this.z.a.j());
                }
                catch (Exception exception) {
                    n2 = 0;
                }
                if (n2 < 0) break;
                if ((long)n2 <= cn.g.bC) {
                    this.g[0] = n2;
                    q.a().a((byte)7, "", (byte)0, (short)0, n2);
                    fu.j();
                    return;
                }
                fu.a(df.cs);
                return;
            }
            case 1: {
                q.a().a((byte)5, "", (byte)0, (short)0, 0);
                fu.j();
                return;
            }
            case 2: {
                String string = this.A.a.j();
                if (string == null || string.length() == 0) {
                    return;
                }
                q.a().a((byte)9, string, (byte)0, (short)0, 0);
                this.j[0] = string;
                this.A.a.b("");
                return;
            }
            case 3: {
                this.A.a(String.valueOf(df.en) + this.a, new bt(df.av, 2, this), false, df.aZ);
                fu.s = this.A;
            }
        }
    }

    public final void a(String string) {
        cn.g.O();
        this.i = new bt(df.aZ, 6);
        this.w = new bt(df.ba, 0);
        this.x = new bt(df.co, 1);
        this.y = new bt(df.av, 3, this);
        if (!fu.B) {
            this.aa = new bt(df.Z, 7);
        }
        this.Y = new bt(df.Y, 9);
        this.Z = new bt(df.at, 8);
        this.k = fm.aM << 3;
        r = new int[9];
        int n2 = 0;
        while (n2 < r.length) {
            ed.r[n2] = -1;
            ++n2;
        }
        s = new j[2][];
        n2 = 0;
        while (n2 < s.length) {
            ed.s[n2] = new j[9];
            ++n2;
        }
        this.g[0] = 0;
        this.g[1] = 0;
        this.z = new dz();
        this.A = new dz();
        this.C[0] = null;
        this.C[1] = null;
        this.a((j)null);
        ed.a(null, (byte)0, (byte)0);
        this.a = string;
        this.l = 0;
        this.m = 0;
        this.n = bw.V.c();
        this.o = fm.aM * 9 + fu.ab / 2 + 2;
        this.p = fu.Z - this.k / 2;
        this.q = fu.aa - fu.ab / 2 - this.o / 2 + 2;
        if (this.q < 0) {
            this.o = (fm.aM << 3) + 6;
            n2 = bt.k;
            if (fu.B) {
                n2 = 20;
            }
            this.q = fu.aa - this.o / 2 - n2 / 2;
            this.D = true;
        }
        this.v.a(0, ((this.n - 1) / 3 - 6 + 1) * fm.aM, 0, 0);
        this.B = new bp(this.p + (fm.aM << 2) - fm.aM / 2, this.q + fu.ab + fm.aM - fm.aM / 2, fm.aM << 2, fm.aM * 6, 0, 0, this.v.f);
        if (this.n < 18) {
            this.n = 18;
        }
        this.h = (byte)-1;
        this.u = new fm();
        fm.bi = 0;
        this.b();
        if (fu.B) {
            ce ce2 = new ce(cf.k[1], 25, 25);
            if (this.D) {
                this.y.a(this.p + 15, this.q + fu.ab / 2 + 1, ce2, "");
                return;
            }
            this.y.a(this.p + this.k - 25, this.q + 20, ce2, "");
        }
    }

    public final void b() {
        if (fu.B) {
            if (this.D) {
                if (this.Y != null && this.aa != null && this.Z != null) {
                    this.aa.a(fu.Z, this.q + this.o + 10, cf.v, this.aa.a);
                    this.Y.a(fu.Z - 66, this.q + this.o + 10, cf.v, this.Y.a);
                    this.Z.a(fu.Z + 66, this.q + this.o + 10, cf.v, this.Z.a);
                    return;
                }
                if (this.Y != null) {
                    this.Y.a(fu.Z - this.k / 4, this.q + this.o + 10, cf.v, this.Y.a);
                }
                if (this.aa != null) {
                    this.aa.a(fu.Z, this.q + this.o + 10, cf.v, this.aa.a);
                }
                if (this.Z != null) {
                    this.Z.a(fu.Z + this.k / 4, this.q + this.o + 10, cf.v, this.Z.a);
                    return;
                }
            } else {
                if (this.Y != null && this.aa != null && this.Z != null) {
                    this.aa.a(fu.Z, this.q + this.o, null, this.aa.a);
                    this.Y.a(fu.Z - 80, this.q + this.o, null, this.Y.a);
                    this.Z.a(fu.Z + 80, this.q + this.o, null, this.Z.a);
                    return;
                }
                if (this.Y != null) {
                    this.Y.a(fu.Z - 50, this.q + this.o, null, this.Y.a);
                }
                if (this.aa != null) {
                    this.aa.a(fu.Z, this.q + this.o, null, this.aa.a);
                }
                if (this.Z != null) {
                    this.Z.a(fu.Z + 50, this.q + this.o, null, this.Z.a);
                }
            }
        }
    }

    public final void a(bx bx2) {
        int n2;
        if (this.c != null) {
            this.c.a(bx2);
        }
        if (fu.a != this) {
            return;
        }
        fu.a(bx2);
        int n3 = this.q;
        int n4 = this.p + fm.aM;
        cg.b(bx2, this.p, this.q, this.k, this.o, 0);
        if (!this.D) {
            if (fu.C) {
                fm.c(bx2, fu.Z - 32, n3 + 8, 64, 14, 2);
            } else {
                n2 = 0;
                while (n2 < 2) {
                    bx2.a(fm.aP[2], 0, 0, 32, 14, 0, fu.Z - 32 + (n2 << 5), n3 + 8, 0);
                    ++n2;
                }
            }
            o.f.a(bx2, df.aZ, fu.Z, n3 + 9, 2, true);
            n3 = this.q + fu.ab;
        }
        if (fu.B && this.h != 2) {
            this.y.a(bx2, this.y.h, this.y.i);
        }
        int n5 = n3;
        n2 = n4;
        bx bx3 = bx2;
        ed ed2 = this;
        bx3.a(-4478311);
        cg.a(bx3, n2 + fm.aM * 3, n5 + fm.aM, fm.aM * 3, fm.aM * 6, (byte)2);
        cg.a(bx3, n2, n5 + fm.aM, fm.aM * 3, fm.aM * 6, (byte)1);
        bx3.b(n2, n5 + fm.aM, fm.aM * 6, fm.aM * 6);
        bx3.a(-4478311);
        int n6 = 0;
        if (fu.D) {
            n6 = 2;
        }
        o.c.a(bx3, cn.g.cB, n2 + (ed2.D ? 5 : 0), n5 + fm.aM / 4, 0, true);
        if (ed2.b == 0) {
            o.h.a(bx3, "- Ok -", n2 + fm.aM * 3, n5 + fm.aM / 4, 2, true);
        }
        o.c.a(bx3, ed2.a, n2, n5 + fm.aM / 4 + fm.aM * 7 - n6, 0, true);
        if (ed2.b == 1) {
            o.h.a(bx3, "- Ok -", n2 + fm.aM * 3, n5 + fm.aM / 4 + fm.aM * 7 - n6, 2, true);
        }
        if (ed2.g[0] > 0) {
            o.i.a(bx3, String.valueOf(ed2.g[0]) + " $", n2 + fm.aM * 6, n5 + fm.aM / 4, 1, true);
        }
        if (ed2.g[1] > 0) {
            o.i.a(bx3, String.valueOf(ed2.g[1]) + " $", n2 + fm.aM * 6, n5 + fm.aM / 4 + fm.aM * 7 - n6, 1, true);
        }
        bx3.d(n2, n5 + fm.aM, fm.aM * 6, fm.aM * 6);
        bx3.a(0, -ed2.v.b);
        if (ed2.h == -1 || ed2.h == 0) {
            n6 = 0;
            while (n6 < bw.V.c()) {
                j j2 = (j)bw.V.a(n6);
                if (j2.u == 7) {
                    j j3 = bw.b(j2.O);
                    if (j3 != null) {
                        j3.a(bx3, n2 + fm.aM * 3 + fm.aM / 2 + n6 % 3 * fm.aM, n5 + fm.aM + fm.aM / 2 + n6 / 3 * fm.aM, fm.aM, 0, 0);
                    } else {
                        bw.c(j2.O);
                    }
                } else {
                    j2.a(bx3, n2 + fm.aM * 3 + fm.aM / 2 + n6 % 3 * fm.aM, n5 + fm.aM + fm.aM / 2 + n6 / 3 * fm.aM, fm.aM, 0, 0);
                }
                if (j2.y == 0) {
                    bx3.a(cg.am, 0, 0, fm.aM - 1, fm.aM - 1, 0, n2 + fm.aM * 3 + fm.aM / 2 + n6 % 3 * fm.aM, n5 + fm.aM + fm.aM / 2 + n6 / 3 * fm.aM, 3);
                }
                ++n6;
            }
            bx3.a(-2737107);
            n6 = 0;
            while (n6 < r.length) {
                if (r[n6] >= 0) {
                    bx3.b(n2 + fm.aM * 3 + r[n6] % 3 * fm.aM + 3, n5 + fm.aM + r[n6] / 3 * fm.aM + 3, fm.aM - 6, fm.aM - 6);
                }
                ++n6;
            }
        }
        bx3.a(-4478311);
        bx3.b(n2 + (fm.aM << 2), n5 + fm.aM, fm.aM, fm.aM * (ed2.n / 3));
        n6 = 0;
        while (n6 < ed2.n / 3 + 1) {
            bx3.a(n2 + fm.aM * 3, n5 + fm.aM + fm.aM * n6, n2 + fm.aM * 3 + fm.aM * 3, n5 + fm.aM + fm.aM * n6);
            ++n6;
        }
        bx3.a(-1);
        if (!ed2.t && ed2.h < 1 && ed2.l >= 0) {
            bx3.b(n2 + fm.aM * (3 + ed2.l % 3) + 1, n5 + fm.aM * (ed2.l / 3 + 1) + 1, fm.aM - 2, fm.aM - 2);
        }
        fu.a(bx3);
        n6 = 0;
        while (n6 < s[0].length) {
            j j4;
            int n7 = n2 + fm.aM / 2 + n6 % 3 * fm.aM;
            int n8 = n5 + fm.aM + fm.aM / 2 + n6 / 3 * fm.aM;
            if (s[0][n6] != null) {
                if (ed.s[0][n6].u == 7) {
                    j4 = bw.b(ed.s[0][n6].O);
                    if (j4 != null) {
                        if (ed.s[0][n6].h == null) {
                            ed.s[0][n6].g = j4.g;
                            s[0][n6].a(j4.h);
                            ed.s[0][n6].h = j4.h;
                        }
                    } else {
                        bw.c(ed.s[0][n6].O);
                    }
                    s[0][n6].a(bx3, n7, n8, fm.aM, 0, 0);
                } else {
                    s[0][n6].a(bx3, n7, n8, fm.aM, 0, 0);
                }
            }
            if (ed2.h > 0) {
                bx3.a(-2737107);
                bx3.b(n7 - fm.aM / 2 + 1, n8 - fm.aM / 2 + 1, fm.aM - 2, fm.aM - 2);
            }
            n7 = n2 + fm.aM / 2 + n6 % 3 * fm.aM;
            n8 = n5 + (fm.aM << 2) + fm.aM / 2 + n6 / 3 * fm.aM;
            if (s[1][n6] != null) {
                if (ed.s[1][n6].u == 7) {
                    j4 = bw.b(ed.s[1][n6].O);
                    if (j4 != null) {
                        if (ed.s[1][n6].h == null) {
                            ed.s[1][n6].g = j4.g;
                            ed.s[1][n6].h = j4.h;
                            s[1][n6].a(j4.h);
                        }
                    } else {
                        bw.c(ed.s[1][n6].O);
                    }
                    s[1][n6].a(bx3, n7, n8, fm.aM, 0, 0);
                } else {
                    s[1][n6].a(bx3, n7, n8, fm.aM, 0, 0);
                }
            }
            if (ed2.h == 0 || ed2.h == 2) {
                bx3.a(-2737107);
                bx3.b(n7 - fm.aM / 2 + 1, n8 - fm.aM / 2 + 1, fm.aM - 2, fm.aM - 2);
            }
            ++n6;
        }
        bx3.a(-4478311);
        n6 = 0;
        while (n6 < 3) {
            bx3.b(n2, n5 + fm.aM + (fm.aM << 1) * n6, fm.aM * (3 + (n6 == 3 ? 3 : 0)), fm.aM);
            ++n6;
        }
        bx3.b(n2 + fm.aM, n5 + fm.aM, fm.aM, fm.aM * 6);
        bx3.a(0);
        bx3.c(n2 + fm.aM * 3, n5 + fm.aM + 1, 1, fm.aM * 6 - 1);
        bx3.c(n2 + 1, n5 + (fm.aM << 2), fm.aM * 3, 1);
        bx3.a(-1);
        if (ed2.t && ed2.m >= 0) {
            bx3.b(n2 + fm.aM * (ed2.m % 3) + 1, n5 + fm.aM * (ed2.m / 3 + 4) + 1, fm.aM - 2, fm.aM - 2);
        }
        if (!fu.p.a && fu.s == null && fm.bi > fm.aX) {
            bx3.a(0, -ed2.v.b);
            ed2.u.b(bx3, false);
        }
        fu.a(bx3);
        fu.a(bx2);
        n2 = 0;
        while (n2 < this.C.length) {
            if (this.C[n2] != null) {
                this.C[n2].a(bx2);
            }
            ++n2;
        }
        super.a(bx2);
    }

    private void a(j j2) {
        if (j2 == null) {
            int n2 = 0;
            while (n2 < s[0].length) {
                ed.s[0][n2] = null;
                ++n2;
            }
            return;
        }
        int n3 = 0;
        while (n3 < s[0].length) {
            if (s[0][n3] != null && ed.s[0][n3].u == j2.u && ed.s[0][n3].O == j2.O) {
                q.a().a((byte)3, "", (byte)j2.u, (short)j2.O, 0);
                ed.s[0][n3] = null;
                ed.r[n3] = -1;
                return;
            }
            ++n3;
        }
        n3 = 0;
        while (n3 < s[0].length) {
            if (s[0][n3] == null) {
                ed.s[0][n3] = j2;
                q.a().a((byte)2, "", (byte)j2.u, (short)j2.O, 0);
                ed.r[n3] = this.l;
                return;
            }
            ++n3;
        }
    }

    public final void a() {
        this.c.a();
        if (this.u.aY != null) {
            this.u.aY.c();
        }
        if (fu.B) {
            this.B.c();
        } else {
            this.v.a();
        }
        int n2 = 0;
        while (n2 < this.C.length) {
            if (this.C[n2] != null && this.C[n2].b()) {
                this.C[n2] = null;
            }
            ++n2;
        }
        n2 = 0;
        while (n2 < this.j.length) {
            if (this.j[n2] != null) {
                String string = this.j[n2];
                byte by2 = (byte)n2;
                ed ed2 = this;
                if (string != null && string.length() != 0) {
                    if (ed2.C[by2] == null) {
                        ed2.C[by2] = new cj();
                    }
                    ed2.C[by2].a(string, true);
                    int n3 = ed2.q;
                    if (!ed2.D) {
                        n3 = ed2.q + fu.ab;
                    }
                    int n4 = ed2.p + fm.aM;
                    if (by2 == 0) {
                        ed2.C[by2].b = 1;
                        ed2.C[by2].d(n4 + fm.aM, n3 + fm.aM + ed2.C[by2].a);
                    } else {
                        ed2.C[by2].d(n4 + fm.aM, n3 + fm.aM * 7);
                    }
                }
                this.j[n2] = null;
            }
            ++n2;
        }
    }

    public final void d() {
        int n2;
        if (this.h >= 1) {
            this.t = true;
        }
        if (this.t) {
            n2 = this.m;
            if (this.u.aY != null) {
                if (fu.am[2]) {
                    this.u.aY.e = this.u.aY.e > 0 ? (this.u.aY.e -= fu.ac) : 0;
                    fu.d(2);
                } else if (fu.am[8]) {
                    this.u.aY.e = this.u.aY.e < this.u.aY.g ? (this.u.aY.e += fu.ac) : this.u.aY.g;
                    fu.d(8);
                }
            } else if (fu.am[2]) {
                this.m -= 3;
                fu.d(2);
            } else if (fu.am[8]) {
                this.m += 3;
                fu.d(8);
            }
            if (fu.am[4]) {
                --this.m;
                fu.d(4);
            } else if (fu.am[6]) {
                if (this.m % 3 == 2 && this.h < 1) {
                    this.t = false;
                    fm.bi = 0;
                } else {
                    ++this.m;
                }
                fu.d(6);
            }
            this.m = cg.a(this.m, 8, false);
            if (this.m != n2) {
                fm.bi = 0;
                this.u.aY = null;
            }
        } else {
            n2 = this.l;
            if (this.u.aY != null) {
                if (fu.am[2]) {
                    this.u.aY.e = this.u.aY.e > 0 ? (this.u.aY.e -= fu.ac) : 0;
                    fu.d(2);
                } else if (fu.am[8]) {
                    this.u.aY.e = this.u.aY.e < this.u.aY.g ? (this.u.aY.e += fu.ac) : this.u.aY.g;
                    fu.d(8);
                }
            } else if (fu.am[2]) {
                this.l -= 3;
                fu.d(2);
            } else if (fu.am[8]) {
                this.l += 3;
                fu.d(8);
            }
            if (fu.am[4]) {
                if (this.l % 3 == 0) {
                    this.t = true;
                    fm.bi = 0;
                } else {
                    --this.l;
                }
                fu.d(4);
            } else if (fu.am[6]) {
                ++this.l;
                fu.d(6);
            }
            if (!fu.B) {
                this.l = cg.a(this.l, bw.V.c() - 1, false);
            }
            if (this.l < -1) {
                this.l = -1;
            } else if (this.l > bw.V.c() - 1) {
                this.l = bw.V.c();
            }
            if (this.l != n2 && this.l >= 0) {
                this.v.a(0, (this.l / 3 - 3) * fm.aM);
                fm.bi = 0;
            }
        }
        n2 = this.l;
        if (this.t) {
            n2 = this.m;
        }
        Object object = !this.t ? (j)bw.V.a(n2) : s[1][n2];
        j j2 = object;
        object = this;
        if (fm.bi < fm.aX + 2 && ++fm.bi == fm.aX) {
            j j3 = j2;
            Object object2 = object;
            ((ed)object).u.bj = null;
            ((ed)object2).u.bk = null;
            ((ed)object2).u.bl = null;
            if (j3 == null) {
                fm.bi = 0;
            } else if (j3.b()) {
                fm.bi = 0;
            } else {
                ((ed)object2).u.bq = j3.s;
                if (((ed)object2).t) {
                    ((ed)object2).u.bs = ((ed)object2).p + (fm.aM << 2) + 3;
                    if (((ed)object2).u.bs + ((ed)object2).u.bq > fu.X - 3) {
                        ((ed)object2).u.bs = fu.X - 3 - ((ed)object2).u.bq;
                    }
                } else {
                    ((ed)object2).u.bs = ((ed)object2).p + (fm.aM << 2) - ((ed)object2).u.bq - 3;
                    if (((ed)object2).u.bs < 3) {
                        ((ed)object2).u.bs = 3;
                    }
                }
                super.b(j3);
                ((ed)object2).u.bp = j3.g;
                ((ed)object2).u.bl = j3.l;
                ((ed)object2).u.bo = j3.n;
                ((ed)object2).u.br = j3.N;
            }
        }
        if (((ed)object).u.bj == null && j2 != null && j2.u != 5) {
            if (j2.k == null) {
                if (j2.o % 100 == 3) {
                    if (((ed)object).u.K == 0) {
                        q.a().a((byte)0, (byte)j2.O);
                    }
                    ++j2.o;
                } else {
                    ++j2.o;
                }
            } else {
                ((ed)object).u.bj = j2.k;
                ((ed)object).u.bm = j2.m;
                super.b(j2);
            }
        }
        super.d();
    }

    public final void e() {
        int n2 = this.p + fm.aM;
        int n3 = this.q + fm.aM;
        if (!this.D) {
            n3 += fu.ab;
        }
        boolean bl2 = false;
        if (this.u.aY != null && fu.c(this.u.aY.c, this.u.aY.d, this.u.aY.a, this.u.aY.b)) {
            this.u.aY.a();
            bl2 = true;
        }
        if (!bl2) {
            if (fu.U) {
                fm.bi = 0;
            }
            if (fu.B) {
                this.B.a();
                this.v.b = this.B.f;
            }
            if (this.h < 1 && fu.b(n2 + 3 * fm.aM, n3, 3 * fm.aM, 6 * fm.aM)) {
                n2 = (fu.af - (n2 + 3 * fm.aM)) / fm.aM + (this.v.b + fu.ag - n3) / fm.aM * 3;
                n3 = 0;
                n3 = bw.V.c();
                if (this.t) {
                    this.l = -1;
                }
                this.t = false;
                if (n2 >= 0 && n2 < n3) {
                    fu.T = false;
                    if (n2 == this.l) {
                        this.g();
                    } else {
                        this.l = n2;
                        fm.bi = 0;
                        this.u.aY = null;
                    }
                } else {
                    this.l = -1;
                    fm.bi = 0;
                    this.u.aY = null;
                }
                fu.T = false;
            } else if (fu.b(n2, n3 + 3 * fm.aM, 3 * fm.aM, 3 * fm.aM)) {
                n2 = (fu.af - n2) / fm.aM + (fu.ag - (n3 + 3 * fm.aM)) / fm.aM * 3;
                if (!this.t) {
                    fm.bi = 0;
                }
                this.t = true;
                if (n2 >= 0 && n2 < 9) {
                    fu.T = false;
                    if (n2 != this.m) {
                        this.m = n2;
                        fm.bi = 0;
                    }
                } else {
                    this.m = -1;
                    fm.bi = 0;
                }
                fu.T = false;
            }
        }
        if (fu.B && this.h != 2) {
            this.y.b();
        }
        super.e();
    }

    public static void a(j j2, byte by2, byte by3) {
        if (j2 == null) {
            by2 = 0;
            while (by2 < s.length) {
                ed.s[1][by2] = null;
                by2 = (byte)(by2 + 1);
            }
            return;
        }
        if (by2 == 3) {
            by2 = 0;
            while (by2 < s[by3].length) {
                if (s[by3][by2] != null && ed.s[by3][by2].u == j2.u && ed.s[by3][by2].O == j2.O) {
                    ed.s[by3][by2] = null;
                    if (by3 == 0) {
                        ed.r[by2] = -1;
                    }
                    return;
                }
                by2 = (byte)(by2 + 1);
            }
            return;
        }
        if (by2 == 2) {
            by2 = 0;
            while (by2 < s[by3].length) {
                if (s[by3][by2] == null) {
                    ed.s[by3][by2] = j2;
                    return;
                }
                by2 = (byte)(by2 + 1);
            }
        }
    }

    private void b(j j2) {
        int n2 = 1;
        this.u.bj = j2.k;
        this.u.bm = j2.m;
        if (j2.k != null) {
            n2 = 1 + this.u.bj.length;
        }
        if (j2.l != null) {
            n2 += j2.l.length;
        }
        int n3 = this.l;
        int n4 = 0;
        if (this.t) {
            n3 = this.m + 9;
            n4 = this.v.b;
        }
        this.u.bt = (n3 / 3 + 1) * fm.aM - n2 * fu.ac + this.q + fu.ab + n4;
        if (this.u.bt - this.v.b < 3) {
            this.u.bt = 3 + this.v.b;
        }
        this.u.aY = null;
        if ((n2 + 1) * fu.ac > fm.U) {
            this.u.aY = new bp(this.u.bs, this.u.bt, this.u.bq, fm.U, 0, 0, (n2 + 1) * fu.ac - fm.U);
        }
    }

    private void g() {
        j j2 = (j)bw.V.a(this.l);
        if (j2.y == 0) {
            fu.a(df.cP);
            return;
        }
        this.a(j2);
    }
}

