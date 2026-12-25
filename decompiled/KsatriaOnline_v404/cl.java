/*
 * Decompiled with CFR 0.152.
 */
public class cl
extends bi {
    public static en a;
    public static en b;
    public static en c;
    public static int d;
    public static int e;
    public static int f;
    public static int g;
    public static int h;
    public static int i;
    public static long j;
    public static boolean k;
    public static boolean l;
    public static boolean m;
    public static boolean n;
    public static boolean o;
    public static byte p;
    public static byte q;
    public static ak r;
    public static boolean s;
    public static long t;
    public static ap[] u;
    public static ap[] v;
    public static int w;
    public static int x;
    public static int[][] y;
    public static fw[][] z;
    public static short A;
    public static short B;
    public static short C;
    public static byte D;
    public byte E;
    public long F;
    public boolean G;
    public boolean H;
    public int I;
    public static byte[] J;
    private dz fY;
    public int K = 1000000;
    public int L = 1000000;
    public static int[] M;
    public static int[] N;
    public static int[] O;
    public String[] P = new String[5];
    public bf[] Q;
    public bk R;
    public static bj S;
    public static int T;
    public static int U;
    public static int V;
    public static int W;
    public static int X;
    public static int Y;
    public static short[] Z;
    public em aa;
    int ab;
    public static byte ac;
    long fJ;
    public static short fK;
    int fL;
    int fM;
    int fN;
    int fO = 0;
    public static int fP;
    public static int fQ;
    public static int fR;
    public static byte fS;
    public static byte fT;
    int fU = 0;
    public static boolean fV;
    public static int fW;
    public static boolean fX;

    public boolean r() {
        return true;
    }

    public void b() {
        this.K = 1000000;
        this.L = 1000000;
    }

    public cl(int n2, byte by2, String string, int n3, int n4) {
        super(n2, by2, string, n3, n4);
        int n5;
        S = null;
        this.cQ = 0;
        this.bm = 40;
        this.bl = 30;
        this.bq = 6;
        this.cX = string;
        this.bp = 140;
        a = new en(fq.af, 0, this);
        b = new en(fq.cG, 1, this);
        b.a(en.w / 2, eq.af - en.x / 2 - 2, null, cl.b.a);
        c = new en(fq.bY, 2, this);
        c.a(eq.ae - en.w / 2, eq.af - en.x / 2 - 2, null, cl.c.a);
        this.dE = new gc();
        this.dF = new fx();
        k = false;
        this.bx = 1;
        this.by = 2;
        for (n5 = 0; n5 < u.length; ++n5) {
            cl.u[n5] = new ap();
            cl.u[n5].c = 0;
            cl.u[n5].b = s.a();
        }
        for (n5 = 0; n5 < v.length; ++n5) {
            cl.v[n5] = new ap();
            cl.v[n5].c = 0;
            cl.v[n5].b = s.a();
        }
        this.F = s.a();
        this.I = -1;
    }

    public void c() {
        el el2 = new el(aw.ai, 0, fq.ek, -1, el.aQ);
        t t2 = new t("Player (init) v");
        t2.a(el2);
        eh eh2 = new eh(fq.ea);
        t2.a(eh2);
        ef ef2 = new ef(fq.eb);
        t2.a(ef2);
        this.aa = new em(fq.ec);
        t2.a(this.aa);
        ej ej2 = new ej(fq.ed);
        t2.a(ej2);
        t t3 = new t("Player mcmdTest");
        if (eq.I) {
            ed ed2 = new ed(fq.ef, t3, 11);
            t2.a(ed2);
        } else {
            ed ed3 = new ed(fq.ee, t3, 7);
            t2.a(ed3);
            ed ed4 = new ed(fq.ef, t3, 11);
            t2.a(ed4);
        }
        eq.B.a(t2);
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.i();
                break;
            }
            case 1: {
                gq.a().c((byte)1);
                eq.a(fq.aQ);
                break;
            }
            case 2: {
                eq.c(fq.bZ, new en(cl.c.a, 3, this));
                break;
            }
            case 3: {
                gq.a().c((byte)0);
                eq.l();
                break;
            }
            case 4: {
                gq.a().a(4, null, "", (short)0, 0, (byte)0);
                break;
            }
            case 5: {
                eq.l();
            }
        }
    }

    public void a(byte by2, boolean bl2) {
        this.E = by2;
        this.H = bl2;
    }

    public void b(n n2) {
        this.c(n2, 100);
        this.j(n2);
        this.b(n2, this.bg, this.bh);
    }

    public void b(n n2, int n3, int n4) {
        if (this.fY != null && !this.fY.i.equals("")) {
            this.fY.b(n2);
        }
    }

    public void h(n n2, int n3, int n4) {
    }

    public void h() {
        try {
            if (this.bZ && this.bj == 0 && this.bk == 0) {
                this.bZ = false;
            }
            if (this.bZ) {
                if (this.bj != 0) {
                    this.bj = 0;
                }
                if (this.bk != 0) {
                    this.bk = 0;
                }
                this.cw = ez.d(0, 4);
            }
            this.R();
            if (this.R == null) {
                this.g();
            }
            this.b(true);
            this.aL();
            this.T();
            if (S != null && S.a()) {
                S = null;
            }
            this.k();
            this.Q();
            if (h > 0) {
                --h;
            }
            if (!(this.bj == 0 && this.bk == 0 || this.bV || eq.at % 3 != 0)) {
                if (!this.dt && !this.ca) {
                    if (this.dc == 2) {
                        cx.b(this.bg + ez.c(0, 3), this.bh + ez.c(0, 3) + s.m, 0, this.dc);
                    } else if (this.dc == 3) {
                        cx.b(this.bg + ez.c(0, 3), this.bh + ez.c(0, 3) - s.m, 0, this.dc);
                    } else {
                        cx.b(this.bg + ez.c(0, 3), this.bh + ez.c(0, 3), 0, this.dc);
                    }
                } else {
                    cx.b(this.bg, this.bh, 1, this.dc);
                }
            }
            this.av();
            this.ax();
            if (this.fY != null) {
                this.fY.d(this.bg, this.bh - this.bm - 30);
            }
            super.h();
            if (this.E > 0) {
                this.G = true;
                this.E = (byte)(this.E - 1);
            } else {
                this.G = false;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    private void aL() {
        if (l && this.db != 4 && eq.at % 5 == 0) {
            aw aw2;
            fw fw2;
            if (this.bD * 100 / this.bE < dy.ag[0]) {
                fw2 = z[d][4];
                if (fw2.c == fw.g && fw2.d == 0 && (aw2 = aw.a(4, fw2.a)) != null && aw2.O < 2 && cl.v[aw2.O].c <= 0) {
                    gq.a().f((short)aw2.V);
                    cl.v[aw2.O].c = 2000;
                    cl.v[aw2.O].d = 2000;
                    cl.v[aw2.O].b = s.a();
                }
            }
            if (this.bF * 100 / this.bG < dy.ag[1] && (fw2 = z[d][3]) != null && fw2.c == fw.g && fw2.d == 1 && (aw2 = aw.a(4, fw2.a)) != null && cl.v[aw2.O].c <= 0) {
                gq.a().f((short)aw2.V);
                cl.v[aw2.O].c = 2000;
                cl.v[aw2.O].d = 2000;
                cl.v[aw2.O].b = s.a();
            }
        }
        if (this.cV != -1) {
            if (ez.f(this.bg - this.bv) <= 4 && ez.f(this.bh - this.bw) <= 4) {
                ++this.bU;
                this.dl = null;
                this.dF.a(this, this.dp, this.cV, (byte)-1);
                if (this.bU > 5) {
                    this.dF.b();
                    this.bU = 0;
                    this.cV = -1;
                }
            }
            if (this.dl == null && (ez.f(this.bg - this.bv) > 4 || ez.f(this.bh - this.bw) > 4)) {
                this.X();
            }
        } else {
            this.bU = 0;
        }
        if (this.bD <= 0 && this.db != 4) {
            this.ad();
            this.db = 4;
            if (gd.N == 1) {
                cx.b().gU = c;
                c.a(eq.ag, eq.af - en.x / 2 - 2, null, cl.c.a);
            } else if (gd.N == 2) {
                cx.b().gU = b;
                b.a(eq.ag, eq.af - en.x / 2 - 2, null, cl.b.a);
            } else if (!cx.t.n()) {
                cx.b().gS = b;
                cx.b().gT = c;
                b.a(en.w / 2, eq.af - en.x / 2 - 2, null, cl.b.a);
                c.a(eq.ae - en.w / 2, eq.af - en.x / 2 - 2, null, cl.c.a);
            }
            cx.a(11, this.bg, this.bh);
        }
        if (this.R == null) {
            if (this.db == 4 && !cx.t.n()) {
                if (gd.N == 1) {
                    if (cx.b().gU != c) {
                        cx.b().gU = c;
                        c.a(eq.ag, eq.af - en.x / 2 - 2, null, cl.c.a);
                    }
                } else if (gd.N == 2) {
                    if (cx.b().gU != b) {
                        cx.b().gU = b;
                        b.a(eq.ag, eq.af - en.x / 2 - 2, null, cl.b.a);
                    }
                } else {
                    if (cx.b().gS != b) {
                        cx.b().gS = b;
                        b.a(en.w / 2, eq.af - en.x / 2 - 2, null, cl.b.a);
                    }
                    if (cx.b().gT != c) {
                        cx.b().gT = c;
                        c.a(eq.ae - en.w / 2, eq.af - en.x / 2 - 2, null, cl.c.a);
                    }
                }
            } else if (eq.I) {
                if (gd.N == 1) {
                    if (cx.b().gU == c) {
                        cx.b().gU = null;
                    }
                } else if (gd.N == 2) {
                    if (cx.b().gU == b) {
                        cx.b().gU = null;
                    }
                } else {
                    if (cx.b().gS == b) {
                        cx.b().gS = null;
                    }
                    if (cx.b().gT == c) {
                        cx.b().gT = null;
                    }
                }
            } else {
                if (this.gU == b) {
                    this.gU = null;
                }
                if (cx.b().gT == null || cx.b().gT != a) {
                    cx.b().gT = a;
                }
                if (cx.b().gS != cx.b().u) {
                    cx.b().gS = cx.b().u;
                }
            }
        }
        if (this.dl != null && !this.bZ) {
            if (this.bX) {
                return;
            }
            if (ez.f(this.bg - this.bn) <= 6 && ez.f(this.bh - this.bo) <= 6) {
                if (this.de > this.dl.length - 1) {
                    this.de = 0;
                    this.dl = null;
                    fQ = 0;
                    this.cG = 0;
                    this.cH = 0;
                } else {
                    if (this.de == this.dl.length - 1 && this.cG > 0 && this.cH > 0) {
                        this.bn = this.cG;
                        this.bo = this.cH;
                    } else {
                        byte by2 = (byte)(this.dl[this.de] >> 8);
                        byte by3 = (byte)(this.dl[this.de] & 0xFF);
                        this.bn = by2 * gd.C + gd.C / 2;
                        this.bo = by3 * gd.C + gd.C / 2;
                    }
                    ++this.de;
                }
            }
            this.U();
        } else {
            if (!n) {
                n = true;
                this.cD = this.bg;
                this.cE = this.bh;
            }
            if (m && !cx.s.c_(0, -4) && !cx.s.c_(0, -2)) {
                m = false;
            }
        }
        int n2 = bi.c(this.cD, this.cE, this.bg, this.bh);
        boolean bl2 = false;
        if (s.a() - this.F > 250L && fQ <= 0) {
            bl2 = true;
        }
        if (this.dl != null && s.a() - this.F > 250L) {
            bl2 = true;
        }
        if (bl2 || fQ > 20 && n2 >= 5 && this.dl == null) {
            if (n && !this.fh) {
                gq.a().a((short)this.bg, (short)this.bh);
                this.F = s.a();
            }
            this.cD = this.bg;
            this.cE = this.bh;
            this.cF = 0;
        }
        if (r != null && eq.at % 5 == 0) {
            this.aM();
        }
        if (p == 1 && this.dl == null) {
            if (e <= 0) {
                p = 0;
            }
            if (p == 1) {
                this.ab = this.db == 0 ? ++this.ab : 0;
                if (this.ab > 500) {
                    eq.c(fq.bc);
                    this.cV = -1;
                    this.do = -1;
                    this.dp = null;
                    this.ab = 0;
                    this.aF();
                }
            }
            if (this.db != 2 && this.db != 4 && (bi.c(this.bg, this.bh, X, Y) > this.bp * 3 / 2 || fK > 100)) {
                this.bn = this.bg;
                this.bo = this.bh;
                this.cG = X;
                this.cH = Y;
                this.dl = eq.e.a(this.cG / gd.C, this.cH / gd.C, this.bg / gd.C, this.bh / gd.C, 20);
                T = -1;
                U = -1;
                if (this.dl != null && this.dl.length > 20) {
                    this.dl = null;
                }
            }
            if (this.dl == null && this.db != 2 && this.db != 4) {
                this.d();
            }
            if (this.db == 4) {
                cl.aK();
            }
        }
        if (cx.i != null) {
            fS = cx.i.cQ;
            fT = 0;
        } else if (fT < 20) {
            fT = (byte)(fT + 1);
        }
        if ((this.bj != 0 || this.bk != 0) && fW < 5) {
            fW = 10;
        }
        if (!fV && fW > 5 && ++fW > 60) {
            fV = true;
            fW = 0;
        }
        if (p == 1 && cx.i != null && bi.c(X, Y, cx.i.bg, cx.i.bh) > 240) {
            this.e();
        }
    }

    private void aM() {
        int n2;
        if (eq.at % 200 == 0) {
            n2 = aw.ai.a();
            if (s) {
                if (n2 < A) {
                    s = false;
                } else {
                    eq.c(fq.es);
                    if (cx.i != null && (cx.i.cQ == 4 || cx.i.cQ == 3 || cx.i.cQ == 5 || cx.i.cQ == 7 || cx.i.cQ == 3)) {
                        this.i();
                    }
                }
            } else if (n2 >= A) {
                s = true;
            }
        }
        for (n2 = 0; n2 < cx.k.a(); ++n2) {
            bi bi2 = (bi)cx.k.a(n2);
            if (bi2 == null || bi2.ea || bi2.cQ != 4 && bi2.cQ != 3 && bi2.cQ != 5 && bi2.cQ != 7) continue;
            if (this.g(bi2) && bi.c(this.bg, this.bh, bi2.bg, bi2.bh) < this.bp) {
                gq.a().a((short)bi2.cP, bi2.cQ);
            }
            bi2.ea = true;
        }
    }

    public boolean c(bi bi2) {
        return bi2.cQ == 4 || bi2.cQ == 3 || bi2.cQ == 5 || bi2.cQ == 7;
    }

    private boolean g(bi bi2) {
        switch (bi2.cQ) {
            case 3: {
                if (s) {
                    return false;
                }
                if (cl.r.a == -1) {
                    return false;
                }
                if (bi2.cO < cl.r.a) break;
                return true;
            }
            case 4: {
                if (bi2.cO == 0) {
                    if (cl.r.c != ak.e && cl.r.c != ak.d) break;
                    return true;
                }
                if (bi2.cO == 1) {
                    if (cl.r.c != ak.f && cl.r.c != ak.d) break;
                    return true;
                }
                if (bi2.cO == 2) {
                    return true;
                }
                if (bi2.cO == 6) {
                    return true;
                }
                return true;
            }
            case 5: 
            case 7: {
                return true;
            }
        }
        return false;
    }

    public void d() {
        Object object;
        int n2;
        if (!fx.g()) {
            return;
        }
        long l2 = System.currentTimeMillis();
        bi bi2 = cx.i;
        if (bi2 == null || bi2.db == 4 || bi2.cQ != 1 || bi2.ea || bi2.dH) {
            if (bi2 != null && bi2.dH) {
                cx.i = null;
            }
            this.e();
        }
        if (cx.i == null || cx.i.cQ != 1 || cx.i.cT == 2) {
            return;
        }
        if (q == 1 && (l2 - this.fJ) / (long)fx.m > 2L) {
            this.fJ = l2;
            for (n2 = 0; n2 < dy.r; ++n2) {
                if (dy.ap[n2][1] == 0 || !this.h(dy.ap[n2][0], -1)) continue;
                object = fz.e(dy.ap[n2][0]);
                if (((gb)object).e != 1) continue;
                this.a((int)((gb)object).g, dy.ap[n2][0], cx.i);
            }
        }
        if (ac < z[0].length - 1) {
            for (n2 = ac + 1; n2 < z[0].length; ++n2) {
                object = z[d][n2];
                if (((fw)object).c != fw.f || !this.h(((fw)object).a, -1)) continue;
                this.a(n2, false);
                t = l2;
                ac = (byte)n2;
                return;
            }
        }
        if (ac > 0) {
            for (n2 = 0; n2 <= ac; ++n2) {
                object = z[d][n2];
                if (((fw)object).c != fw.f || !this.h(((fw)object).a, -1)) continue;
                this.a(n2, false);
                t = l2;
                ac = (byte)n2;
                return;
            }
        }
        if (this.h(0, -1)) {
            this.a(-1, false);
            t = l2;
        }
    }

    public void e() {
        if (!fX) {
            p = (byte)-1;
            return;
        }
        int n2 = this.bp * 3 / 2;
        bi bi2 = null;
        for (int i2 = 0; i2 < cx.k.a(); ++i2) {
            int n3;
            bi bi3 = (bi)cx.k.a(i2);
            if (bi3 == null || bi3.db == 4 || bi3.ea || bi3.cQ != 1 || bi3.w() || (n3 = bi.c(this.bg, this.bh, bi3.bg, bi3.bh)) >= n2 && bi3.cT != 2) continue;
            n2 = n3;
            bi2 = bi3;
            if (bi3.cT == 2) break;
        }
        if (bi2 != null) {
            dg.az = true;
            cx.i = bi2;
            fK = 0;
        } else {
            dg.az = false;
            fK = (short)(fK + 1);
        }
    }

    public void f() {
        if (!this.N()) {
            return;
        }
        if (gd.x == gd.z) {
            return;
        }
        if (m) {
            return;
        }
        if (this.R != null) {
            if (!eq.t.a) {
                if (++fR > 100) {
                    this.R = null;
                    cx.b().gU = null;
                    eq.o();
                    eq.aa = false;
                }
            } else {
                fR = 0;
            }
        } else {
            if (this.db != 4 && !this.bV) {
                if (!(this.bX || this.em || this.el || this.fh || this.bY || this.db == 2 || this.db == 3)) {
                    this.bj = 0;
                    this.bk = 0;
                    if (eq.h(2)) {
                        if (!this.aw()) {
                            this.db = 1;
                            this.dc = 2;
                            this.bj = -(this.bq + this.aq());
                            this.bk = 0;
                            this.m();
                            this.a(0);
                        } else {
                            t t2 = new t();
                            t2.a(new en(fq.hf, 4, this));
                            t2.a(new en(fq.aC, 5, this));
                            eq.a(fq.x, t2);
                        }
                    } else if (eq.h(3)) {
                        if (!this.aw()) {
                            this.db = 1;
                            this.dc = 3;
                            this.bj = this.bq + this.aq();
                            this.bk = 0;
                            this.m();
                            this.a(0);
                        } else {
                            t t3 = new t();
                            t3.a(new en(fq.hf, 4, this));
                            t3.a(new en(fq.aC, 5, this));
                            eq.a(fq.x, t3);
                        }
                    } else if (eq.h(1)) {
                        if (!this.aw()) {
                            this.db = 1;
                            this.dc = 1;
                            this.bk = -(this.bq + this.aq());
                            this.bj = 0;
                            this.m();
                            this.a(0);
                        } else {
                            t t4 = new t();
                            t4.a(new en(fq.hf, 4, this));
                            t4.a(new en(fq.aC, 5, this));
                            eq.a(fq.x, t4);
                        }
                    } else if (eq.h(0)) {
                        if (!this.aw()) {
                            this.db = 1;
                            this.dc = 0;
                            this.bk = this.bq + this.aq();
                            this.bj = 0;
                            this.m();
                            this.a(0);
                        } else {
                            t t5 = new t();
                            t5.a(new en(fq.hf, 4, this));
                            t5.a(new en(fq.aC, 5, this));
                            eq.a(fq.x, t5);
                        }
                    }
                    fQ = this.bj == 0 && this.bk == 0 ? ++fQ : 0;
                }
                if (eq.ax[10] && !eq.I) {
                    eq.g(10);
                    boolean bl2 = do.c = !do.c;
                }
                if (eq.ax[11] && !eq.I) {
                    eq.g(11);
                    eq.j.f();
                    eq.j.a(eq.b);
                }
            }
            if (eq.av[21]) {
                this.a(0, true);
            } else if (eq.av[23]) {
                this.a(1, true);
            } else if (eq.ax[5] || eq.av[25]) {
                this.a(2, true);
            } else if (eq.av[27]) {
                this.a(3, true);
            } else if (eq.av[29]) {
                this.a(4, true);
            }
        }
        if (eq.ax[20]) {
            if ((cx.i == null || cx.i.cT != 2) && dg.af == 0) {
                dg.af = 1;
            }
            eq.g(20);
        }
    }

    public void g() {
        if (p == 1) {
            return;
        }
        if (cx.i != null && (cx.i.cT == 2 || cx.i.w())) {
            return;
        }
        if (cx.i != null) {
            if (cx.i.db == 4 && cx.i.cQ != 0 || bi.c(cx.i.bg, cx.i.bh, this.bg, this.bh) > this.bp + 20 || cx.i.dH && cx.i.cQ == 1) {
                if (!cx.t.n()) {
                    cx.i = null;
                    dg.az = false;
                }
            } else if (!(eq.I || cx.i.cQ != 2 && (cx.i.cQ != 0 || this.e(cx.i) || cx.b().gU == cx.b().v || this.cR != -1 && this.cR != 10 && !eq.u.a()))) {
                cx.b().gU = cx.b().v;
            }
        }
        if (cx.i == null) {
            int n2;
            if (cx.b().gU != null) {
                cx.b().gU = null;
            }
            if (this.fU > (n2 = cx.k.a()) - 1) {
                this.fU = n2 - 1;
            }
            int n3 = 1000;
            int n4 = -1;
            bi bi2 = null;
            for (int i2 = 0; i2 < n2; ++i2) {
                int n5 = 0;
                bi bi3 = (bi)cx.k.a((i2 + this.fU) % n2);
                if (bi3 != null) {
                    n5 = bi.c(bi3.bg, bi3.bh, this.bg, this.bh);
                }
                if (n5 > this.bp) continue;
                int n6 = this.b(bi3.cQ);
                if (bi3.cP == cx.g.cP || bi3.db == 4 && bi3.cQ != 0 || bi3.dg || n6 < n4 || bi3.dH && bi3.cQ == 1 || bi3.cQ == 9 || bi3.w() || bi3.bY || n5 >= this.bp && (bi2 == null || bi2.cQ != 0 && bi2.cQ != 2 || bi3.cQ != 3 && bi3.cQ != 1 && bi3.cQ != 4 && bi3.cQ != 5 && bi3.cQ != 7) || n5 >= n3 && n6 <= n4 || (bi3.cQ == 0 || bi3.cQ == 2) && fT < 20 && fS != 0 && fS != 2) continue;
                bi2 = bi3;
                n3 = n5;
                this.fU = i2;
                n4 = n6;
            }
            if (bi2 != null) {
                if (!bi2.am()) {
                    return;
                }
                cx.i = bi2;
                if (!eq.I) {
                    if (cx.i != null && cx.i.cQ == 2 || cx.i.cQ == 0 && !this.e(cx.i) && (this.cR == -1 || this.cR == 10 || eq.u.a())) {
                        cx.b().gU = cx.b().v;
                    } else if (cx.b().gU == cx.b().v) {
                        cx.b().gU = null;
                    }
                    cx.b().gT = a;
                }
            } else if (cx.b().gT == a) {
                cx.b().gT = null;
            }
        }
    }

    public boolean d(bi bi2) {
        if (eq.u.a()) {
            return true;
        }
        if (bi2.cQ == 2) {
            return true;
        }
        if (this.cR == -1 || this.cR == 10) {
            return true;
        }
        if (bi2.cQ == 1 && bi2.dG == 7) {
            return true;
        }
        if (bi2.s()) {
            return true;
        }
        if (bi2.cQ != 0) {
            return false;
        }
        if (bi2.cR == 0 || bi2.cR == 10) {
            return true;
        }
        if (bi2.cR != this.cR && bi2.cR != -1) {
            return true;
        }
        return this.cR == 0;
    }

    private int b(int n2) {
        int n3 = -1;
        switch (n2) {
            case 0: 
            case 2: {
                n3 = 0;
                break;
            }
            case 1: {
                n3 = 1;
                break;
            }
            case 3: 
            case 4: 
            case 5: 
            case 7: {
                n3 = 2;
            }
        }
        return n3;
    }

    public void i() {
        bi bi2;
        int n2;
        if (cx.i != null && cx.i.cT == 2) {
            return;
        }
        this.a(0);
        bi bi3 = null;
        int n3 = -1;
        int n4 = -1;
        if (fV) {
            for (n2 = 0; n2 < cx.k.a(); ++n2) {
                bi2 = (bi)cx.k.a(n2);
                if (cx.t.i(eq.u.m) && bi2.cR == this.cR && bi2.cQ == 0 || !bi2.ak()) continue;
                if (cx.i != null && bi2 == cx.i) {
                    n4 = n2;
                    continue;
                }
                if (bi3 != null && n4 < 0 || bi.c(bi2.bg, bi2.bh, this.bg, this.bh) >= this.bp) continue;
                bi3 = bi2;
                n3 = n2;
                this.fU = n2;
                cx.i = bi3;
                if (!eq.I) {
                    if (bi3.cQ == 2 || cx.i != null && cx.i.cQ == 0 && !this.e(cx.i) && (this.cR == -1 || this.cR == 10 || eq.u.a())) {
                        cx.b().gU = cx.b().v;
                    } else if (cx.b().gU == cx.b().v) {
                        cx.b().gU = null;
                    }
                }
                fV = false;
                return;
            }
        }
        bi3 = null;
        n3 = -1;
        n4 = -1;
        for (n2 = 0; n2 < cx.k.a(); ++n2) {
            bi2 = (bi)cx.k.a(n2);
            if (bi2 == cx.g || bi2.db == 4 && bi2.cQ != 0 || !this.d(bi2) || bi2.cQ == 9 || bi2.cQ == 10 || bi2.w() || bi2.bY || !bi2.am() || dg.k(eq.u.m) && bi2.cQ == 0 && !bi2.aw() || this.c(bi2) && r != null) continue;
            if (cx.i != null && bi2 == cx.i) {
                n4 = n2;
            } else if ((bi3 == null || n4 >= 0) && bi.c(bi2.bg, bi2.bh, this.bg, this.bh) < this.bp) {
                bi3 = bi2;
                n3 = n2;
            }
            if (n4 < 0 || n3 <= n4) continue;
            this.fU = n2;
            cx.i = bi3;
            if (!eq.I) {
                if (bi3.cQ == 2 || cx.i.cQ == 0 && !this.e(cx.i) && (this.cR == -1 || this.cR == 10 || eq.u.a())) {
                    cx.b().gU = cx.b().v;
                } else if (cx.b().gU == cx.b().v) {
                    cx.b().gU = null;
                }
            }
            return;
        }
        if (bi3 != null) {
            cx.i = bi3;
            if (!eq.I) {
                if (bi3.cQ == 2 || cx.i.cQ == 0 && !this.e(cx.i) && (this.cR == -1 || this.cR == 10 || eq.u.a())) {
                    cx.b().gU = cx.b().v;
                } else if (cx.b().gU == cx.b().v) {
                    cx.b().gU = null;
                }
            }
        }
    }

    public void a(int n2, boolean bl2) {
        fw fw2;
        eq.q();
        if (this.db != 4 && cx.i != null && cx.i.cQ == 1 && cx.i.cT == 2) {
            if (n2 >= 0 && n2 <= 5) {
                gq.a().h((byte)n2);
            }
            return;
        }
        if (cx.i != null && cx.i.cQ == 1) {
            if (cx.i.s()) {
                if (cx.i.q().equals(this.cX)) {
                    cx.b().U.a();
                    return;
                }
                if (!cx.i.q().equals(this.cX)) {
                    if (this.cR != 0 && !this.v()) {
                        return;
                    }
                    if (this.cR == 11 ? !cx.i.u() : (this.cR == 12 ? !cx.i.t() : this.cR == 13 && !cx.i.u())) {
                        return;
                    }
                }
            }
            if (cx.i.az()) {
                cx.b().W.a();
                return;
            }
        }
        if (n2 == -1) {
            fw2 = new fw();
            fw2.a(0, fw.f, (byte)0);
        } else {
            fw2 = z[d][n2];
        }
        if (fw2.c == fw.f) {
            W = fw2.a;
        }
        if (fw2.c == fw.g) {
            aw aw2 = aw.a(4, fw2.a);
            if (aw2 != null && aw2.O < 2) {
                if (!(cl.v[aw2.O].c > 0 || aw2.O == 0 && this.bD == this.bE || aw2.O == 1 && this.bF == this.bG)) {
                    gq.a().f((short)aw2.V);
                    cl.v[aw2.O].c = 2000;
                    cl.v[aw2.O].d = 2000;
                    cl.v[aw2.O].b = s.a();
                }
            } else if (cx.i != null && cx.i.cQ == 2 && n2 == 2) {
                cx.b().v.a();
                return;
            }
            return;
        }
        if (cx.i == null) {
            if (fw2.c == fw.f && this.h(fw2.a, n2)) {
                gb gb2 = fz.e(fw2.a);
                if (gb2.e == 1 && (gb2.g == 1 || gb2.g == 2)) {
                    this.dl = null;
                    this.do = this.cP;
                    t t2 = new t("Player vec");
                    cc cc2 = new cc((short)this.cP, this.cQ);
                    t2.a(cc2);
                    this.dF.a(this, t2, (int)fw2.a, (byte)-1);
                }
            }
        } else {
            if (cx.i.cQ == 3 || cx.i.cQ == 4 || cx.i.cQ == 5 || cx.i.cQ == 7) {
                if (!cx.i.ea) {
                    gq.a().a((short)cx.i.cP, cx.i.cQ);
                    cx.i.ea = true;
                }
                return;
            }
            if (cx.i.cQ == 2 && n2 == 2) {
                cx.b().v.a();
                return;
            }
            if (this.db == 2 || this.db == 4 || this.R != null || this.bV) {
                if (this.db == 4 && cx.i.cQ == 0 && n2 == 2 && (this.cR == -1 || this.cR == 10 || eq.u.a())) {
                    cx.b().v.a();
                }
                return;
            }
            if (fw2.c == fw.f && this.h(fw2.a, n2)) {
                gb gb3 = fz.e(fw2.a);
                if (gb3.e == 1) {
                    if (this.a((int)gb3.g, (int)fw2.a, cx.i)) {
                        return;
                    }
                } else if (gb3.e == 0 && cx.i.db != 4 && cx.i.cQ != 2) {
                    if (this.e(cx.i)) {
                        this.b((int)fw2.a, bl2);
                        return;
                    }
                    if (cx.i.cQ == 1 && cx.i.dG == 7 && this.dm != null && cx.i.dm != null && this.dm.b == cx.i.dm.b) {
                        t t3 = new t("Player vec2");
                        cc cc3 = new cc((short)cx.i.cP, cx.i.cQ);
                        t3.a(cc3);
                        s.b("Att 1");
                        gq.a().a(t3, (byte)0);
                        if (p == 1) {
                            cl.aK();
                        }
                        return;
                    }
                }
            }
            if (cx.i != null && cx.i.cQ == 0 && n2 == 2 && !this.e(cx.i)) {
                if (cx.i.aw()) {
                    cx.b().V.a();
                } else if (this.cR == -1 || this.cR == 10 || eq.u.a()) {
                    cx.b().v.a();
                    return;
                }
            }
        }
    }

    public void b(int n2, boolean bl2) {
        this.dl = null;
        if (cx.i == null) {
            return;
        }
        this.do = cx.i.cP;
        t t2 = new t("Player vec8");
        cc cc2 = new cc((short)cx.i.cP, cx.i.cQ);
        t2.a(cc2);
        this.dF.a(this, t2, n2, (byte)-1);
        t = System.currentTimeMillis();
        if (cx.i.cQ == 1 && p == 0) {
            p = 1;
            fX = true;
            X = this.bg;
            Y = this.bh;
        }
    }

    public boolean h(int n2, int n3) {
        if (N[n2] - 1 < 0) {
            if (n3 >= 0) {
                if (n3 == 2) {
                    z[d][n3].a(0, fw.f, (byte)0);
                } else {
                    cl.z[cl.d][n3].c = fw.e;
                }
            }
            return false;
        }
        if (cl.u[n2].c > 0) {
            return false;
        }
        short s2 = fz.e((int)n2).l[cl.N[n2] + cl.O[n2] - 1].a;
        if (this.bF < s2) {
            return false;
        }
        if (this.fn == 0) {
            eq.c(fq.V);
            return false;
        }
        return this.cV != n2;
    }

    public t a(int n2, bi bi2) {
        t t2;
        block7: {
            gb gb2;
            byte by2;
            cc cc2;
            block6: {
                t2 = new t("Player vec7");
                cc2 = new cc((short)bi2.cP, bi2.cQ);
                t2.a(cc2);
                by2 = bi2.cQ;
                gb2 = fz.e(n2);
                if (N[gb2.b] == 0) {
                    return t2;
                }
                if (gb2.e != 1) break block6;
                this.dF.h = this.bK;
                this.dF.i = gb2.g;
                if (gb2.l[cl.N[gb2.b] + cl.O[gb2.b] - 1].j <= 0 || by2 != 0 && gb2.g != 3) break block7;
                byte by3 = 1;
                for (int i2 = 0; i2 < cx.k.a(); ++i2) {
                    bi bi3 = (bi)cx.k.a(i2);
                    if (bi3.cP == bi2.cP || bi3 == cx.g || by2 != bi3.cQ || bi3.db == 4 || by2 == 0 && (gb2.g == 3 && !this.e(bi3) || gb2.g == 2 && this.e(bi3))) continue;
                    if (bi.c(bi2.bg, bi2.bh, bi3.bg, bi3.bh) <= gb2.l[cl.N[gb2.b] + cl.O[gb2.b] - 1].f) {
                        cc2 = new cc((short)bi3.cP, bi3.cQ);
                        t2.a(cc2);
                        ++by3;
                    }
                    if (by3 < gb2.l[cl.N[gb2.b] + cl.O[gb2.b] - 1].j) continue;
                    return t2;
                }
                break block7;
            }
            if (gb2.l[cl.N[gb2.b] + cl.O[gb2.b] - 1].j > 1) {
                byte by4 = 1;
                for (int i3 = 0; i3 < cx.k.a(); ++i3) {
                    bi bi4 = (bi)cx.k.a(i3);
                    if (bi4.cP == bi2.cP || bi4 == cx.g || by2 != bi4.cQ || bi4.db == 4 || by2 == 0 && !this.e(bi4)) continue;
                    if (bi.c(bi2.bg, bi2.bh, bi4.bg, bi4.bh) <= gb2.l[cl.N[gb2.b] + cl.O[gb2.b] - 1].f) {
                        cc2 = new cc((short)bi4.cP, bi4.cQ);
                        t2.a(cc2);
                        ++by4;
                    }
                    if (by4 < gb2.l[cl.N[gb2.b] + cl.O[gb2.b] - 1].j) continue;
                    return t2;
                }
            }
        }
        return t2;
    }

    public void i(int n2, int n3) {
        if (n2 == 35) {
            for (int i2 = 0; i2 < M.length; ++i2) {
                cl.u[i2].c = 2000;
                cl.u[i2].d = 2000;
                cl.u[i2].b = s.a();
            }
        } else if (M[n3] == n2) {
            gb gb2;
            fy fy2 = fz.e((int)n3).l[N[n3] + O[n3] - 1];
            cl.u[n3].c = fy2.a();
            cl.u[n3].d = fy2.a();
            cl.u[n3].a = fw.f;
            cl.u[n3].b = s.a();
            if (fy2.a > 0) {
                this.bF -= fy2.a;
            }
            if ((gb2 = fz.e(n3)) != null && gb2.e == 0) {
                cl.u[n3].e = true;
            }
        }
    }

    public void j() {
        for (int i2 = 0; i2 < u.length; ++i2) {
            if (!cl.u[i2].e) continue;
            cl.u[i2].c = 0;
        }
    }

    public void k() {
        int n2;
        for (n2 = 0; n2 < u.length; ++n2) {
            if (u[n2] == null || cl.u[n2].c <= -150) continue;
            cl.u[n2].c -= (int)(s.a() - cl.u[n2].b);
            cl.u[n2].b = s.a();
        }
        for (n2 = 0; n2 < v.length; ++n2) {
            if (cl.v[n2].c <= -150) continue;
            cl.v[n2].c -= (int)(s.a() - cl.v[n2].b);
            cl.v[n2].b = s.a();
        }
    }

    public void m() {
        if (this.cV != -1) {
            this.cV = -1;
            this.dl = null;
            this.bn = this.bg;
            this.bo = this.bh;
            this.cG = 0;
            this.cH = 0;
        }
    }

    public boolean e(bi bi2) {
        if (bi2.aE()) {
            return true;
        }
        if (bi2.w()) {
            return false;
        }
        if (eq.u.a()) {
            return false;
        }
        if (bi2 == null) {
            return false;
        }
        if (this.el || this.bY) {
            return false;
        }
        if (bi2.em) {
            return true;
        }
        if (bi2.fh) {
            return true;
        }
        if (bi2.cQ == 0 && bi2.cU == 1) {
            if (bi2.cR >= 1 && bi2.cR <= 9 && this.cR >= 1 && this.cR <= 9 && bi2.cR == this.cR) {
                return false;
            }
            return bi2.dm == null || cx.g.dm == null || bi2.dm.b != cx.g.dm.b;
        }
        if (this.db == 4 || bi2.db == 4) {
            return false;
        }
        if (bi2.cQ == 0) {
            if (bi2.cR >= 1 && bi2.cR <= 9 && this.cR >= 1 && this.cR <= 9 && bi2.cR == this.cR) {
                return false;
            }
            if (this.cW >= 2000) {
                return false;
            }
            if (this.cR == 12 && (bi2.cR == 13 || bi2.cR == 11)) {
                return true;
            }
            if (this.cR == 12 && bi2.cR == 12) {
                return false;
            }
            if (this.cR == 13 && bi2.cR == 12) {
                return true;
            }
            if (this.cR == 13 && (bi2.cR == 13 || bi2.cR == 11)) {
                return false;
            }
            if (this.cR == 11 && bi2.cR == 12) {
                return true;
            }
            if (this.cR == 11 && (bi2.cR == 11 || bi2.cR == 13)) {
                return false;
            }
            if (this.cR == 10 && this.a((short)bi2.cP)) {
                return true;
            }
            if (bi2.cR == 0 || bi2.cR == 10) {
                return true;
            }
            if (bi2.cR != -1 && this.cR != -1 && this.cR != bi2.cR && this.cR != 10) {
                return true;
            }
            return bi2.bM > 10 && this.cR == 0;
        }
        if (e <= 0) {
            eq.c(fq.dY);
            return false;
        }
        return bi2.cQ != 1 || bi2.dG != 7 || this.dm == null || bi2.dm == null || this.dm.b != bi2.dm.b;
    }

    public boolean a(short s2) {
        for (int i2 = 0; i2 < Z.length; ++i2) {
            if (s2 != Z[i2]) continue;
            return true;
        }
        return false;
    }

    public void aF() {
        if (p == 0) {
            p = 1;
            X = this.bg;
            Y = this.bh;
            h = 60;
            fX = true;
        } else if (p == -1) {
            eq.av[25] = true;
            eq.av[5] = true;
            p = 1;
            X = this.bg;
            Y = this.bh;
            h = 60;
            fX = false;
        }
    }

    public void aG() {
        p = 1;
        X = this.bg;
        Y = this.bh;
        h = 60;
        fX = true;
    }

    public void aH() {
        if (cx.i == null) {
            return;
        }
        if (cx.i.cT == 2) {
            return;
        }
        if (cx.i.ak()) {
            cx.b().v.a();
            if (p == 1) {
                cl.aK();
            }
            eq.aa = false;
            return;
        }
        if (cx.i.cQ == 0) {
            if (this.e(cx.i)) {
                fw fw2 = z[d][ac];
                if (fw2.c != fw.f) {
                    for (int i2 = 0; i2 < z[d].length; ++i2) {
                        fw2 = z[d][i2];
                        if (fw2.c != fw.f) continue;
                        ac = (byte)i2;
                        if (p != 1) break;
                        cl.aK();
                        break;
                    }
                }
                this.a((int)ac, false);
            } else if (cx.i.aw()) {
                cx.b().V.a();
            } else if (this.cR == -1 || this.cR == 10 || eq.u.a()) {
                cx.b().v.a(cx.i.bg - de.aW.b, cx.i.bh - de.aW.c - cx.i.bm - 30, dg.Q, "");
                cx.b().v.y = cx.i.cP;
                cx.Y = (byte)60;
            }
            return;
        }
        if (cx.i.cQ == 4 || cx.i.cQ == 3 || cx.i.cQ == 5 || cx.i.cQ == 7) {
            if (!cx.i.ea) {
                gq.a().a((short)cx.i.cP, cx.i.cQ);
                cx.i.ea = true;
            }
            return;
        }
        if (cx.i.cQ == 1) {
            if (cx.i.db == 4) {
                return;
            }
            if (cx.i.az()) {
                cx.b().W.a();
                return;
            }
            if (!cx.i.s()) {
                this.aF();
            } else if (cx.i.s()) {
                if (cx.i.q().equals(this.cX)) {
                    cx.b().U.a();
                } else if (!cx.i.q().equals(this.cX)) {
                    if (this.cR == 0) {
                        this.aF();
                    } else if (this.cR == 11 || this.cR == 13) {
                        if (cx.i.u()) {
                            this.aF();
                        }
                    } else if (this.cR == 12 && cx.i.t()) {
                        this.aF();
                    }
                }
            }
        }
    }

    public void aI() {
        S = null;
        this.R = null;
        this.dI = null;
    }

    public void a(int n2) {
        if (p != -1 && (p = fX ? (byte)n2 : (byte)-1) == 0) {
            X = -1;
            Y = -1;
        }
    }

    public boolean a(int n2, int n3, bi bi2) {
        if (bi2 == null) {
            this.dl = null;
            this.do = this.cP;
            t t2 = new t("Player vec3");
            cc cc2 = new cc((short)this.cP, this.cQ);
            t2.a(cc2);
            this.dF.a(this, t2, n3, (byte)-1);
            return true;
        }
        if (n2 == 2) {
            this.dl = null;
            this.do = this.cP;
            t t3 = new t("Player vec4");
            cc cc3 = null;
            cc3 = bi2.db == 4 || bi2.cQ == 2 || this.cR == 0 || bi2.cR == 0 || bi2.cR == 10 || bi2.cR != -1 && this.cR != -1 && this.cR != bi2.cR ? new cc((short)this.cP, this.cQ) : new cc((short)bi2.cP, bi2.cQ);
            t3.a(cc3);
            this.dF.a(this, t3, n3, (byte)-1);
            return true;
        }
        if (n2 == 1) {
            this.dl = null;
            this.do = this.cP;
            t t4 = new t("Player vec5");
            cc cc4 = new cc((short)this.cP, this.cQ);
            t4.a(cc4);
            this.dF.a(this, t4, n3, (byte)-1);
            return true;
        }
        if (n2 == 3 && bi2.db != 4 && bi2.cQ != 2 && this.e(bi2)) {
            this.dl = null;
            this.do = bi2.cP;
            t t5 = new t("Player vec6");
            cc cc5 = new cc((short)bi2.cP, bi2.cQ);
            t5.a(cc5);
            this.dF.a(this, t5, n3, (byte)-1);
            return true;
        }
        return false;
    }

    public static boolean f(bi bi2) {
        if (bi2 == null) {
            return false;
        }
        return bi2.cQ == 0 && bi2.cU == 1 && (bi2.dm == null || cx.g.dm == null || bi2.dm.b != cx.g.dm.b);
    }

    public boolean aJ() {
        if (cx.i == null) {
            return false;
        }
        if (cx.i.cQ == 2) {
            return true;
        }
        if (cx.i.cQ == 1 && (cx.i.dm == null || cx.g.dm == null || cx.i.dm.b != cx.g.dm.b)) {
            return false;
        }
        return !this.e(cx.i);
    }

    public void U() {
        if (this.aw()) {
            this.bn = this.bg;
            this.bo = this.bh;
            this.dl = null;
            t t2 = new t();
            t2.a(new en(fq.hf, 4, this));
            t2.a(new en(fq.aC, 5, this));
            eq.a(fq.x, t2);
            return;
        }
        if (!this.N() || this.bX) {
            this.bn = this.bg;
            this.bo = this.bh;
            return;
        }
        if (this.fh) {
            return;
        }
        if (this.bg != this.bn) {
            this.bk = 0;
            this.db = 1;
            if (ez.f(this.bg - this.bn) > this.bq + this.aq()) {
                if (this.bg > this.bn) {
                    this.bj = -(this.bq + this.aq());
                    this.dd = this.dc;
                    this.dc = 2;
                } else {
                    this.bj = this.bq + this.aq();
                    this.dd = this.dc;
                    this.dc = 3;
                }
            } else if (ez.f(this.bg - this.bn) < this.bq + this.aq()) {
                if (this.bg > this.bn) {
                    this.bj = -ez.f(this.bg - this.bn);
                    this.dd = this.dc;
                    this.dc = 2;
                } else {
                    this.bj = ez.f(this.bg - this.bn);
                    this.dd = this.dc;
                    this.dc = 3;
                }
            } else if (this.bg > this.bn) {
                this.bj = -(this.bq + this.aq());
                this.dd = this.dc;
                this.dc = 2;
            } else {
                this.bj = this.bq + this.aq();
                this.dd = this.dc;
                this.dc = 3;
            }
        } else if (this.bh != this.bo) {
            this.bj = 0;
            this.db = 1;
            if (ez.f(this.bh - this.bo) > this.bq + this.aq()) {
                if (this.bh > this.bo) {
                    this.bk = -(this.bq + this.aq());
                    this.dd = this.dc;
                    this.dc = 1;
                } else {
                    this.bk = this.bq + this.aq();
                    this.dd = this.dc;
                    this.dc = 0;
                }
            } else if (ez.f(this.bh - this.bo) < this.bq + this.aq()) {
                if (this.bh > this.bo) {
                    this.bk = -ez.f(this.bh - this.bo);
                    this.dd = this.dc;
                    this.dc = 1;
                } else {
                    this.bk = ez.f(this.bh - this.bo);
                    this.dd = this.dc;
                    this.dc = 0;
                }
            } else if (this.bh > this.bo) {
                this.bk = -(this.bq + this.aq());
                this.dd = this.dc;
                this.dc = 1;
            } else {
                this.bk = this.bq + this.aq();
                this.dd = this.dc;
                this.dc = 0;
            }
        } else {
            this.bj = 0;
            this.bk = 0;
            this.db = 0;
        }
    }

    public void g(int n2, int n3) {
        y y2 = new y((byte)n2, n3);
        this.dX.a(y2);
    }

    public static void aK() {
        p = fX ? (byte)0 : (byte)-1;
    }

    public void au() {
        this.fY = null;
    }

    public void b(String string) {
        if (this.fY == null) {
            this.fY = new dz();
        }
        this.fY.a(string, this.dj);
        this.fY.d(this.bg, this.bh - this.bm - 30);
    }

    public boolean aw() {
        return this.fY != null;
    }

    static {
        d = 0;
        e = 0;
        f = 21;
        g = 0;
        h = 0;
        i = 0;
        k = false;
        l = false;
        m = false;
        n = true;
        o = false;
        p = 1;
        q = 0;
        s = false;
        u = new ap[f];
        v = new ap[3];
        w = 0;
        x = 0;
        y = s.a(2, 4);
        z = new fw[3][];
        A = (short)42;
        B = (short)20;
        C = (short)24;
        D = 0;
        for (int i2 = 0; i2 < z.length; ++i2) {
            cl.z[i2] = new fw[5];
        }
        M = new int[f];
        N = new int[f];
        O = new int[f];
        T = -1;
        U = -1;
        V = 0;
        W = 0;
        X = -1;
        Y = -1;
        Z = new short[0];
        ac = 0;
        fK = 0;
        fP = 0;
        fQ = 0;
        fS = (byte)-1;
        fT = 0;
        fV = false;
        fW = 0;
        fX = false;
    }
}

