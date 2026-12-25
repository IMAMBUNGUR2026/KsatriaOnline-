/*
 * Decompiled with CFR 0.152.
 */
public final class m
extends fm {
    private int a;
    private int b;
    private int c;
    private int d;
    private int e = 20;
    private int f = 0;
    private int g = 30;
    private bt h;
    private bt i;
    private bt j;
    private bt k;
    private int l = 0;
    private dz m;
    private bp n;
    private String o = "";

    public m(String string) {
        this.K = (byte)2;
        this.X = string;
        if (fu.B) {
            this.e = 22;
        }
        if (fu.Y <= 200) {
            this.e = 18;
        }
        this.f = this.e - 20;
        this.V = this.L + fm.aM + fm.aN * 3;
        this.W = 0 + fu.Y / 5 + fm.aM;
        this.a = fm.S / 4;
        this.b();
        this.aT = new bt(df.ag, -1, this);
        if (fu.B) {
            this.aT.a = df.aa;
        }
        this.h = new bt(df.aC, 0, this);
        this.k = new bt(df.aD, 3, this);
        this.i = new bt(df.aD, 1, this);
        this.j = new bt(df.aD, 2, this);
    }

    public final void b() {
        int n2 = this.W + 4 + fu.ac + this.e * df.gq.length + 2;
        int n3 = fm.T - (fu.ac + 2 + this.e * df.gq.length);
        this.c = cn.g.L.length * fu.ac - n3 + 5;
        this.n = new bp(this.V, n2, fm.S, n3, 0, 0, this.c);
        if (fm.aU > 0) {
            this.n.c = fm.aV;
            this.n.d = fm.aW + fm.aM;
            this.n.a = fm.aU;
            this.n.b = fm.T - fm.aM;
            this.n.g = cn.g.L.length * fu.ac - this.N + fm.aM + 10;
        }
        if (this.c < 0) {
            this.c = 0;
        }
        p.e.a(0, this.n.g, 0, 0);
        if (!fu.B) {
            this.Z = this.aT;
            if (bq.t > 0) {
                this.aa = this.h;
            }
        }
        this.l = 0;
        super.b();
        if (fu.D) {
            n2 = 0;
            while (n2 < cn.g.L.length) {
                cz cz2 = cn.g.L[n2];
                if (cz2.a < 23 || cz2.a > 26) {
                    this.o = String.valueOf(this.o) + bw.d[cz2.a] + ": " + bw.a((int)bw.f[cz2.a], cz2.b) + "\n";
                }
                ++n2;
            }
        }
    }

    public final void c() {
        fm.aO = 0;
        this.b = 0;
        super.c();
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                if (bq.t == 1) {
                    fu.c(String.valueOf(df.aN) + df.gq[this.b] + df.cb + this.c(1), this.j);
                    break;
                }
                if (bq.t <= 0) break;
                this.m = new dz();
                this.m.a(String.valueOf(df.aO) + df.gq[this.b] + " (" + df.aP + bq.t + ") ", this.k, true, df.bC);
                fu.s = this.m;
                break;
            }
            case 1: {
                short s2 = 0;
                try {
                    s2 = Short.parseShort(this.m.a.j());
                }
                catch (Exception exception) {
                    s2 = 0;
                }
                if (s2 < 1) {
                    return;
                }
                if (s2 > bq.t) {
                    fu.a(String.valueOf(df.cB) + bq.t);
                    break;
                }
                q.a().a((byte)0, (byte)this.b, s2);
                fu.j();
                if (!cn.q.d(7, 6)) break;
                ++cn.q.b;
                cn.q.g();
                break;
            }
            case 2: {
                q.a().a((byte)0, (byte)this.b, (short)1);
                if (cn.q.d(7, 6)) {
                    ++cn.q.b;
                }
                fu.j();
                break;
            }
            case 3: {
                short s3 = 0;
                try {
                    s3 = Short.parseShort(this.m.a.j());
                }
                catch (Exception exception) {
                    s3 = 0;
                }
                if (s3 < 1) {
                    return;
                }
                if (s3 > bq.t) {
                    fu.a(String.valueOf(df.cB) + bq.t);
                    break;
                }
                fu.c(String.valueOf(s3) + df.cc + df.gq[this.b] + df.cb + this.c(s3), this.i);
            }
        }
        super.a(n2, n3);
    }

    public final void a(bx bx2) {
        int n2;
        int n3 = this.W + 4;
        int n4 = this.V + 4;
        o.j.a(bx2, String.valueOf(df.am) + bq.t, n4, n3, 0, false);
        n3 += fu.ac + 2;
        int n5 = 0;
        while (n5 < df.gq.length) {
            n2 = this.V + this.a - this.a / 4 + this.g;
            int n6 = n3 + this.e * n5 + this.f;
            if (fu.C) {
                fm.c(bx2, n2 + 2 - this.f / 2, n6 - 1 - this.f / 2, 24 + this.f, 13 + this.f, 4);
            } else {
                bx2.a(fm.aP[12], 0, 0, 24 + this.f, 13 + this.f, 0, n2 + 2 - this.f / 2, n6 - 1 - this.f / 2, 0);
            }
            o.f.a(bx2, String.valueOf(df.gq[n5]) + ":", n2 - this.f / 2 - this.g - this.a / 2 - (fu.D ? 4 : 0), n6, 0, true);
            o.f.a(bx2, String.valueOf(bq.v[0][n5]), n2 + 14, n6, 2, true);
            if (bq.v[1][n5] > 0) {
                o.b.a(bx2, "+" + bq.v[1][n5], n2 + 26 + this.f, n6, 0, false);
            }
            ++n5;
        }
        bx2.a(fm.bf[3]);
        if (!(this.b == 4 || this.l <= 0 && fu.B || fm.aO != 1)) {
            n5 = this.V + this.a - this.a / 4 + this.g + 2 - this.f / 2;
            n2 = n3 + this.e * this.b + this.f / 2 - 1;
            bx2.b(n5, n2, 24 + this.f, 13 + this.f);
        }
        n3 += this.e * df.gq.length;
        if (fm.aU > 0) {
            o.f.a(bx2, df.bL, fm.aV + fm.aU / 2, fm.aW + fm.aM / 4, 2, false);
        }
        if (fm.aU > 0) {
            fu.a(bx2);
            bx2.d(fm.aV, fm.aW + fm.aM + 4, fm.aU, this.N - fm.aM - 6);
            bx2.a(fm.aV, fm.aW + fm.aM);
            bx2.a(0, -p.e.b);
            n4 = 4;
            n3 = 4;
        } else {
            if (!fu.D && this.b == 4) {
                if (p.e.b > 0) {
                    bx2.a(fm.aP[7], 0, 0, 13, 8, 0, this.V + fm.S - 16, n3 - 2 + fu.aj % 3, 0);
                }
                if (p.e.b < p.e.f) {
                    bx2.a(fm.aP[7], 0, 8, 13, 8, 0, this.V + fm.S - 16, this.W + fm.T - 10 - fu.aj % 3, 0);
                }
            }
            if (!fu.D) {
                bx2.d(this.V, n3 - 5, fm.S, this.W + fm.T - n3 + 3);
                bx2.a(0, -p.e.b);
            }
        }
        if (!fu.D) {
            int n7 = 0;
            while (n7 < cn.g.L.length) {
                cz cz2 = cn.g.L[n7];
                if (cz2.a < 23 || cz2.a > 26) {
                    int n8;
                    Object object;
                    o o2 = null;
                    o2 = fm.a(bw.e[cz2.a]);
                    String string = String.valueOf(bw.d[cz2.a]) + ": " + bw.a((int)bw.f[cz2.a], cz2.b);
                    o2.a(bx2, string, n4, n3, 0, true);
                    n2 = 0;
                    if (cn.g.df != null) {
                        int n9 = 0;
                        while (n9 < cn.g.df.c()) {
                            object = (ej)cn.g.df.a(n9);
                            if (((ej)object).l != null) {
                                n8 = 0;
                                while (n8 < ((ej)object).l.length) {
                                    if (cz2.a == ((ej)object).l[n8].a) {
                                        n2 += ((ej)object).l[n8].b;
                                    }
                                    ++n8;
                                }
                            }
                            ++n9;
                        }
                    }
                    if (n2 != 0) {
                        String string2 = null;
                        object = o.o;
                        if (n2 > 0) {
                            string2 = " +" + bw.a((int)bw.f[cz2.a], n2);
                        } else {
                            string2 = " " + bw.a((int)bw.f[cz2.a], n2);
                            object = o.m;
                        }
                        n8 = o.j.a(string);
                        ((o)object).a(bx2, " " + string2, n4 + n8, n3, 0, true);
                    }
                    n3 += fu.ac;
                }
                ++n7;
            }
            return;
        }
        o.f.a(bx2, df.bL, n4 + fm.S / 2, n3 - fu.ac / 2, 2, true);
    }

    public final void a() {
        if (fu.B) {
            this.n.c();
            this.n.a();
            p.e.b = this.n.f;
        } else {
            p.e.a();
        }
        if (!fu.B) {
            if (bq.t > 0 && this.b != 4) {
                if (this.aa == null) {
                    this.aa = this.h;
                }
            } else if (this.aa != null) {
                this.aa = null;
            }
        }
        if (this.l > 0 && fu.s == null) {
            --this.l;
        }
    }

    public final void d() {
        if (fm.aO == 1) {
            if (this.b == 4) {
                if (fu.D) {
                    this.b = 3;
                    fu.b(this.o, df.bL);
                } else if (fu.am[2]) {
                    this.d -= fu.ac;
                    if (this.d < 0) {
                        this.b = 3;
                    }
                    fu.d(2);
                    p.e.a(0, this.d);
                } else if (fu.am[8]) {
                    this.d += fu.ac;
                    if (this.d > this.c) {
                        this.d = this.c;
                    }
                    fu.d(8);
                    p.e.a(0, this.d);
                }
            } else {
                if (fu.am[2]) {
                    --this.b;
                    fu.d(2);
                } else if (fu.am[8]) {
                    ++this.b;
                    fu.d(8);
                } else if (fu.am[4] || fu.am[6]) {
                    fm.aO = 0;
                    fu.d(4);
                    fu.d(6);
                }
                int n2 = df.gq.length - 1;
                if (this.c > 0) {
                    ++n2;
                }
                this.b = cg.a(this.b, n2, false);
                this.d = 0;
            }
        }
        super.d();
    }

    public final void e() {
        if (fu.T) {
            int n2 = 0;
            while (n2 < 4) {
                int n3 = this.V + this.a - this.a / 4 + this.g;
                int n4 = this.W + fu.ac + 4 + this.e * n2 + this.f + 2;
                if (fu.c(n3 - 2 - this.f / 2, n4 - 5 - this.f / 2, 32 + this.f, 21 + this.f)) {
                    this.b = n2;
                    this.h.a();
                    fu.T = false;
                    this.l = 10;
                    break;
                }
                ++n2;
            }
        }
        super.e();
    }

    private String c(int n2) {
        String string = "";
        switch (this.b) {
            case 0: {
                string = String.valueOf(string) + "\n" + df.cZ + m.d(2, n2);
                string = String.valueOf(string) + "\n" + df.da + m.d(20, n2);
                if (cn.g.bx == 0) {
                    string = String.valueOf(string) + "\n" + df.db + "+" + n2 * 4;
                    string = String.valueOf(string) + "\n" + df.dc + "+" + n2 * 4;
                    break;
                }
                if (cn.g.bx != 1) break;
                string = String.valueOf(string) + "\n" + df.db + "+" + n2 * 4;
                string = String.valueOf(string) + "\n" + df.dd + "+" + n2 * 4;
                break;
            }
            case 1: {
                string = String.valueOf(string) + "\n" + df.df + m.d(2, n2);
                string = String.valueOf(string) + "\n" + df.dg + m.d(10, n2);
                if (cn.g.bx == 3) {
                    string = String.valueOf(string) + "\n" + df.dg + "+" + n2 * 22;
                    break;
                }
                if (cn.g.bx == 1) {
                    string = String.valueOf(string) + "\n" + df.dg + "+" + n2 * 22;
                    break;
                }
                string = String.valueOf(string) + "\n" + df.dg + "+" + n2 * 20;
                break;
            }
            case 2: {
                string = String.valueOf(string) + "\n" + df.dz + m.d(2, n2);
                if (cn.g.bx == 0) {
                    string = String.valueOf(string) + "\n" + df.dA + "+" + n2 * 320;
                    break;
                }
                if (cn.g.bx == 2) {
                    string = String.valueOf(string) + "\n" + df.dA + "+" + n2 * 310;
                    string = String.valueOf(string) + "\n" + df.bn + "+" + n2 * 1;
                    break;
                }
                string = String.valueOf(string) + "\n" + df.dA + "+" + n2 * 300;
                if (cn.g.bx != 2) break;
                string = String.valueOf(string) + "\n" + df.dB + m.d(5, n2);
                break;
            }
            case 3: {
                string = String.valueOf(string) + "\n" + df.dC + m.d(2, n2);
                if (cn.g.bx == 2) {
                    string = String.valueOf(string) + "\n" + df.bn + "+" + n2 * 11;
                    string = String.valueOf(string) + "\n" + df.db + "+" + n2 * 4;
                    string = String.valueOf(string) + "\n" + df.dD + "+" + n2 * 4;
                    string = String.valueOf(string) + "\n" + df.db + m.d(18, n2);
                    string = String.valueOf(string) + "\n" + df.dD + m.d(18, n2);
                    break;
                }
                if (cn.g.bx == 3) {
                    string = String.valueOf(string) + "\n" + df.bn + "+" + n2 * 11;
                    string = String.valueOf(string) + "\n" + df.db + "+" + n2 * 4;
                    string = String.valueOf(string) + "\n" + df.de + "+" + n2 * 4;
                    string = String.valueOf(string) + "\n" + df.db + m.d(18, n2);
                    string = String.valueOf(string) + "\n" + df.de + m.d(18, n2);
                    break;
                }
                string = String.valueOf(string) + "\n" + df.bn + "+" + n2 * 10;
            }
        }
        return string;
    }

    private static String d(int n2, int n3) {
        String string = null;
        string = (n2 *= n3) % 100 == 0 ? "+" + n2 / 100 + "%" : (n2 % 10 == 0 ? "+" + n2 / 100 + "." + n2 % 100 / 10 + "%" : "+" + n2 / 100 + "." + n2 % 100 / 10 + n2 % 10 + "%");
        return string;
    }
}

