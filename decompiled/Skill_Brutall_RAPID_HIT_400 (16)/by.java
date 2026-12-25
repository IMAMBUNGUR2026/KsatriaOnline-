/*
 * Decompiled with CFR 0.152.
 */
public final class by
extends p {
    public static boolean a = true;
    private int b;
    private int g;
    private int h;
    private int i;
    private int j;
    private en k;
    private String[] l;
    private String[] m;
    private byte n;
    private bt o;
    private bt p;
    private bt q;
    private bt r;
    private bt s;
    private bt t;
    private bt u;
    private bt v;
    private bt w;
    private bt x;
    private bt y;
    private bt z;
    private bt A;
    private bt B;
    private dz C;
    private bp D;
    private aw E = new aw();
    private byte[] F;
    private byte G;

    public by() {
        byte[] byArray = new byte[4];
        byArray[1] = 1;
        byArray[2] = 2;
        byArray[3] = 1;
        this.F = byArray;
        this.G = 0;
        this.j = 0;
        if (fu.B) {
            this.j = bt.k;
        }
        this.b(180);
    }

    private void b(int n2) {
        this.h = n2;
        this.i = n2;
        if (this.i > fu.Y - 20) {
            this.i = fu.Y - 20;
        }
        if (this.h > fu.X - 20) {
            this.h = fu.X - 20;
        }
        this.b = fu.Z - this.h / 2;
        this.g = fu.aa - this.i / 2;
    }

    public final void a(p p2) {
        super.a(p2);
        fu.j();
    }

    public final void a(en en2, byte by2) {
        this.n = by2;
        this.k = en2;
        if (this.k == null) {
            this.c.a(this.c.c);
            return;
        }
        this.b();
        this.x = new bt(df.aa, -1, this);
        this.p = new bt(df.eH, 2, this);
        if (by2 == 1) {
            this.p.a = df.eR;
            this.Y = this.p;
        } else if (by2 == 0) {
            this.o = new bt(df.Y, 0, this);
            this.q = new bt(String.valueOf(df.eI) + df.bP, 3, this);
            this.r = new bt(String.valueOf(df.eI) + df.bQ, 4, this);
            this.s = new bt(String.valueOf(df.bL) + " " + df.bv, 6, this);
            this.t = new bt(df.cX, 7, this);
            this.u = new bt(df.eL, 8, this);
            this.v = new bt(df.eM, 9, this);
            this.w = new bt(df.eN, 2, this);
            this.y = new bt(df.eU, 11, this);
            this.z = new bt(df.eX, 12, this);
            this.A = new bt(df.eY, 13, this);
            this.B = new bt(String.valueOf(df.dy) + " " + df.eF, 14, this);
            this.Y = this.o;
        }
        this.Z = this.x;
        if (fu.B) {
            this.Y.a(this.b + this.h / 2, this.g + this.h - bt.k / 2 - 4, cf.r, this.Y.a);
            this.Z.a(this.b + this.h - 12, this.g + 10, cf.t, "");
        }
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.c.a(this.c.c);
                return;
            }
            case 0: {
                et et2 = new et("Clan_Screen menu");
                if (this.n == 1) {
                    et2.a(this.p);
                    et2.a(null);
                } else if (this.n == 0) {
                    if (cn.g.cO == null || cn.g.cO.q) {
                        this.c.a(this.c.c);
                        fu.a(df.eZ);
                        return;
                    }
                    et2.a(this.p);
                    et2.a(this.s);
                    et2.a(this.z);
                    en en2 = cn.g.cO;
                    if (en2.o == 127 || en2.o == 126 || en2.o == 125) {
                        et2.a(this.t);
                        et2.a(this.B);
                    }
                    et2.a(this.q);
                    et2.a(this.r);
                    if (cn.g.cO.o != 127) {
                        et2.a(this.y);
                    }
                }
                fu.p.a(et2, 2, df.cX, false, null);
                return;
            }
            case 1: {
                q.a().b((byte)0, this.k.b);
                fu.a(df.bW);
                return;
            }
            case 2: {
                q.a().b((byte)13, this.k.b);
                fu.a(df.aE, new bt(df.aa, -1));
                return;
            }
            case 3: {
                this.C = new dz();
                this.C.a(df.eJ, new bt(df.eI, 5, 6, (cg)this), true, String.valueOf(df.eI) + df.bP);
                fu.s = this.C;
                return;
            }
            case 4: {
                this.C = new dz();
                this.C.a(df.eK, new bt(df.eI, 5, 7, (cg)this), true, String.valueOf(df.eI) + df.bQ);
                fu.s = this.C;
                return;
            }
            case 5: {
                n2 = 0;
                try {
                    n2 = Integer.parseInt(this.C.a.j());
                }
                catch (Exception exception) {
                    return;
                }
                if (n2 <= 0) break;
                q.a().c((byte)n3, n2);
                fu.a(df.aH);
                return;
            }
            case 6: {
                q.a().e((byte)14, cn.g.cB);
                fu.a(df.aE, new bt(df.aa, -1));
                return;
            }
            case 7: {
                if (cn.g.cO == null || cn.g.cO.q) {
                    this.c.a(this.c.c);
                    fu.a(df.eZ);
                    return;
                }
                if (cn.g.cO.o == 127) {
                    et et3 = new et("Clan_Screen menu2");
                    et3.a(this.w);
                    et3.a(this.u);
                    et3.a(this.v);
                    et3.a(this.A);
                    fu.p.a(et3, 2, df.cX, false, null);
                    return;
                }
                this.w.a();
                return;
            }
            case 8: {
                this.C = new dz();
                this.C.a(df.eO, new bt(df.aA, 10, 16, (cg)this), false, String.valueOf(df.aA) + " " + df.eP);
                fu.s = this.C;
                return;
            }
            case 9: {
                this.C = new dz();
                this.C.a(df.eO, new bt(df.aA, 10, 17, (cg)this), false, String.valueOf(df.aA) + " " + df.eQ);
                fu.s = this.C;
                return;
            }
            case 10: {
                String string = this.C.a.j();
                if (string == null) break;
                q.a().g((byte)n3, string);
                fu.a(df.aH);
                return;
            }
            case 11: {
                fu.c(df.fB, new bt(df.eU, 15, this));
                return;
            }
            case 12: {
                fu.g.a(df.eW, "", "", (byte)0, true);
                fu.h();
                return;
            }
            case 13: {
                this.C = new dz();
                this.C.a(df.eO, new bt(df.aA, 10, 2, (cg)this), false, String.valueOf(df.aA) + " " + df.ex);
                fu.s = this.C;
                return;
            }
            case 14: {
                q.a().j((byte)21);
                fu.a(df.aH);
                return;
            }
            case 15: {
                q.a().f((byte)18, cn.g.cB);
                this.c.a(this.c.c);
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
        int n3 = this.g;
        int n4 = this.b;
        cg.a(bx2, n4, n3, this.h, this.i, df.eF);
        bx2.d(this.b, n3 += fu.ab + 2, this.h, this.i - fu.ab - this.j - 5);
        bx2.a(0, -this.E.b);
        cg.a(bx2, this.k.d, this.b + this.h / 2, n3 + 4, 2);
        o.f.a(bx2, df.eG, n4 += 5, n3 += fu.ac + fu.ac / 2, 0, true);
        fe fe2 = bk.i(this.k.a);
        if (fe2.a != null) {
            if (aq.b(fe2.a.a) / 18 == 3) {
                if (fu.aj % 6 == 0) {
                    n2 = this.F.length;
                    if (n2 == 0) {
                        n2 = 1;
                    }
                    this.G = (byte)((this.G + 1) % n2);
                }
                bx2.a(fe2.a, 0, this.F[this.G] * 18, 18, 18, 0, n4 + 70, n3 + 6, 3);
            } else {
                bx2.a(fe2.a, n4 + 70, n3 + 6, 3);
            }
        }
        o.f.a(bx2, this.k.c, n4 + 78, n3, 0, true);
        o.f.a(bx2, String.valueOf(df.ad) + this.k.j + " +" + this.k.m / 10 + "," + this.k.m % 10 + "%" + "    " + df.dN + ": " + this.k.k, n4, n3 += fu.ac, 0, true);
        o.f.a(bx2, String.valueOf(df.j) + this.k.h + "/" + this.k.i, n4, n3 += fu.ac, 0, true);
        o.f.a(bx2, String.valueOf(df.gy[0]) + ": " + this.k.f, n4, n3 += fu.ac, 0, true);
        n3 += fu.ac;
        n2 = 0;
        while (n2 < this.l.length) {
            o.j.a(bx2, this.l[n2], n4, n3, 0, true);
            n3 += fu.ac;
            ++n2;
        }
        o.f.a(bx2, String.valueOf(df.fc) + j.a(this.k.n), n4, n3, 0, true);
        o.f.a(bx2, String.valueOf(df.fd) + j.a((long)this.k.l), n4, n3 += fu.ac, 0, true);
        if (this.k.p != null) {
            n2 = 0;
            while (n2 < this.k.p.length) {
                n3 += 20;
                fe2 = bk.j(this.k.p[n2].a);
                if (fe2.a != null) {
                    bx2.a(fe2.a, n4 + 9, n3 + 5, 3);
                }
                o.k.a(bx2, String.valueOf(this.k.p[n2].b), n4 + 16, n3 + 4, 2, true);
                o.f.a(bx2, ": " + this.k.p[n2].c, n4 + 22, n3, 0, true);
                ++n2;
            }
            n3 += 5;
        }
        n3 += fu.ac;
        n2 = 0;
        while (n2 < this.m.length) {
            o.j.a(bx2, this.m[n2], n4, n3, 0, true);
            n3 += fu.ac;
            ++n2;
        }
        if (fu.a == this && !fu.p.a && fu.s == null && fu.t == null) {
            super.a(bx2);
        }
    }

    private void b() {
        if (this.k.e.length() > 100) {
            this.b(220);
        } else if (this.k.g.length() > 100) {
            this.b(220);
        }
        this.l = o.j.a(this.k.e, this.h - 10);
        this.m = o.j.a(this.k.g, this.h - 10);
        int n2 = fu.ab + 2 + (6 + this.m.length + this.l.length) * fu.ac;
        if (this.k.p != null) {
            n2 += 20 * this.k.p.length + 5;
        }
        this.D = n2 > this.i - fu.ab - this.j - 5 ? new bp(this.b, this.g, this.h, this.i, 0, 0, n2 - (this.i - fu.ab - this.j - 5)) : new bp(this.b, this.g, this.h, this.i, 0, 0, 0);
        this.E.a(0, this.D.g, 0, 0);
        a = false;
    }

    public final void a() {
        if (this.c != null) {
            this.c.a();
        }
        if (a) {
            this.b();
            a = false;
        }
        if (fu.B) {
            this.D.c();
            this.E.b = this.D.f;
        } else {
            this.E.a();
        }
        super.a();
    }

    public final void d() {
        if (this.E.f > 0) {
            if (fu.am[2]) {
                if (this.E.d > 0) {
                    this.E.d -= fu.ac;
                }
                if (this.E.d < 0) {
                    this.E.d = 0;
                }
                fu.d(2);
            } else if (fu.am[8]) {
                if (this.E.d < this.E.f) {
                    this.E.d += fu.ac;
                }
                if (this.E.d > this.E.f) {
                    this.E.d = this.E.f;
                }
                fu.d(2);
            }
        }
        super.d();
    }

    public final void e() {
        if (fu.B) {
            this.D.a();
        }
        super.e();
    }
}

