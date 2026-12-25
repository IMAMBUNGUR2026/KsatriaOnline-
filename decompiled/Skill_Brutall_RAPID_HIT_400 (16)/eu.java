/*
 * Decompiled with CFR 0.152.
 */
public final class eu
extends da {
    private int e;
    private int f;
    private int g;
    private int h;
    private int i;
    private byte j = (byte)5;
    private static int k = 0;
    private int r;
    public static et a = new et("MsgChat vecChatTab");
    private static String[] s;
    public static es b;
    public static bt c;
    private static bt t;
    private static bt u;
    private static bt v;
    private static bt w;
    private static bt x;
    private boolean y;
    private boolean z;
    private ga A = new ga();
    private bp B;
    private aw C = new aw();
    private int D = fm.aM;
    int d = fm.aN;
    private int E;
    private int F;
    private int G;

    public eu() {
        this.l = fu.X / 4 * 3;
        if (this.l < 160) {
            this.l = 160;
        } else if (this.l > 240) {
            this.l = 240;
        }
        this.m = fu.Y - (bt.k << 1) - 16;
        if (this.m > 240) {
            this.m = 240;
        }
        this.G = (this.m - 3 * this.D) / fu.ac + 5;
        this.n = fu.Z - this.l / 2;
        this.o = fu.aa - this.m / 2;
        this.C.a(0, 0, 0, 0);
        this.e = this.D * 3;
        if (this.e > 70) {
            this.e = 70;
        }
        if (this.D < 20) {
            this.j = (byte)4;
        }
        this.f = (this.l - this.e - 20) / (this.D - 1) + 1;
        this.g = k - this.f / 2;
        if (this.g < 0) {
            this.g = 0;
        }
        this.h = this.g + this.f;
        if (this.h > a.c()) {
            this.h = a.c();
        }
        this.i = (this.l - (this.f - 1) * (this.D - 1) - this.e) / 2;
        c = new bt(df.av, 0, this);
        t = new bt(df.ax, 1, this);
        u = new bt(df.cE, -1, this);
        v = new bt(df.Y, 2, this);
        w = new bt(df.bJ, 3, this);
        x = new bt(df.bK, 4, this);
        this.B = new bp(this.n, this.o + this.D, this.l, this.m - 3 * this.D, 0, 0, 0);
        int n2 = fm.bf[9];
        int n3 = this.m - this.D - fj.c() - 25;
        int n4 = this.o + this.D + 10;
        int n5 = this.n + this.l - 6;
        ga ga2 = this.A;
        this.A.a = n5;
        ga2.b = n4;
        ga2.c = n3;
        ga2.d = n2;
        ga2.f = n3 - fm.aM;
        this.c();
    }

    public static void b() {
        eu.c.a = df.av;
        eu.t.a = df.ax;
        eu.u.a = df.cE;
        eu.v.a = df.Y;
        eu.w.a = df.bJ;
        eu.x.a = df.bK;
    }

    public final void c() {
        if (a.c() != 0) {
            if (b == null && a.c() > 0) {
                if (k < 0 || k >= a.c()) {
                    k = 0;
                }
                b = (es)a.a(k);
                this.h();
            }
            if (b != null) {
                this.h();
            }
            if (fu.B) {
                v.a(this.n + this.l - 12, this.o - 14, cf.t, "");
            }
            this.Y = v;
        }
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                fu.j();
                break;
            }
            case 0: {
                b.a(cn.g.cB);
                break;
            }
            case 1: {
                if (k < 0 || k >= a.c()) {
                    return;
                }
                Object object = (es)a.a(k);
                if (object == null) break;
                object = fg.a(((es)object).b, (byte)0);
                if (object != null) {
                    ((fn)object).g = true;
                }
                a.b(k);
                if (k > 0) {
                    --k;
                }
                if (a.c() == 0) {
                    b = null;
                    this.Y = null;
                    this.aa = null;
                    this.Z = u;
                    break;
                }
                this.h();
                break;
            }
            case 2: {
                if (fu.B && a.c() == 1) {
                    fu.j();
                    return;
                }
                et et2 = new et("MsgChat menu");
                if (k > 0) {
                    et2.a(t);
                }
                et2.a(u);
                fu.p.a(et2, 2, df.bM, false, null);
                break;
            }
            case 3: {
                q.a().a((byte)1, eu.b.c);
                t.a();
                break;
            }
            case 4: {
                q.a().a((byte)2, eu.b.c);
                t.a();
            }
        }
        super.a(n2, n3);
    }

    public final void a(bx bx2) {
        int n2;
        int n3;
        int n4;
        fu.a(bx2);
        cg.b(bx2, this.n - 10, this.o - fu.ab - 6, this.l + 20, this.m + fu.ab + 12, 0);
        bx bx3 = bx2;
        eu eu2 = this;
        if (fu.C) {
            fm.c(bx3, eu2.n, eu2.o + eu2.D, eu2.l, eu2.m - eu2.D, 2);
        } else {
            int n5 = eu2.m - eu2.D;
            n4 = eu2.l / 32;
            n3 = n5 / 32;
            n2 = 0;
            while (n2 <= n4) {
                n5 = 0;
                while (n5 <= n3) {
                    if (n2 == n4) {
                        if (n5 == n3) {
                            bx3.a(fm.aP[2], eu2.n + eu2.l - 32, eu2.o + eu2.m - 32, 0);
                        } else {
                            bx3.a(fm.aP[2], eu2.n + eu2.l - 32, eu2.o + eu2.D + (n5 << 5), 0);
                        }
                    } else if (n5 == n3) {
                        bx3.a(fm.aP[2], eu2.n + (n2 << 5), eu2.o + eu2.m - 32, 0);
                    } else {
                        bx3.a(fm.aP[2], eu2.n + (n2 << 5), eu2.o + eu2.D + (n5 << 5), 0);
                    }
                    ++n5;
                }
                ++n2;
            }
        }
        cg.a(bx2, df.bM, this.n + this.l / 2, this.o - fu.ab + fu.ab / 4, 2, 0);
        int n6 = this.n + this.i;
        n2 = this.o + this.d;
        if (a.c() > 0 && b != null) {
            if (this.g > 0) {
                bx2.a(fm.aP[13], 0, this.y && fu.aj % 6 < 3 ? 16 : 0, 13, 8, 6, n6 - 6, n2 + (this.d << 1), 3);
            }
            bx2.a(fm.bf[7]);
            int n7 = this.g;
            while (n7 < k) {
                es es2 = (es)a.a(n7);
                this.a(bx2, n6, n2, this.D, this.D, es2.e, es2.d);
                o.i.a(bx2, s[n7], n6 + this.D / 2, n2 + this.D / 2 - 7, 2, true);
                n6 += this.D - 1;
                ++n7;
            }
            this.r = n6;
            n6 += this.e - 1;
            n7 = k + 1;
            while (n7 < this.h) {
                es es3 = (es)a.a(n7);
                this.a(bx2, n6, n2, this.D, this.D, es3.e, es3.d);
                o.i.a(bx2, s[n7], n6 + this.D / 2, n2 + this.D / 2 - 7, 2, true);
                n6 += this.D - 1;
                ++n7;
            }
            if (this.h < a.c()) {
                bx2.a(fm.aP[13], 0, this.z && fu.aj % 6 < 3 ? 24 : 8, 13, 8, 6, n6 + 7, n2 + (this.d << 1), 3);
            }
            n4 = this.e;
            int n8 = n2 - 1;
            n7 = this.r;
            bx bx4 = bx2;
            if (fu.C) {
                fm.c(bx4, n7, n8, n4, 32, 2);
            } else {
                n3 = 0;
                while (n3 <= n4 / 32) {
                    if (n3 == 0) {
                        bx4.a(fm.aP[9], n7, n8, 0);
                    } else if (n3 == n4 / 32) {
                        bx4.a(fm.aP[9], 0, 0, 32, 32, 2, n7 + n4 - 32, n8, 0);
                    } else {
                        bx4.a(fm.aP[2], n7 + (n3 << 5), n8, 0);
                    }
                    ++n3;
                }
            }
            Object object = null;
            object = o.f.a(eu.b.b) < this.e - 4 ? eu.b.b : String.valueOf(eu.b.b.substring(0, this.j - 1 << 1)) + "..";
            o o2 = o.f;
            o2.a(bx2, (String)object, this.r + this.e / 2, n2 + this.D / 2 - 7, 2, true);
            bx2.d(this.n, n2 += this.D, this.l, this.m - this.D - 7 - (eu.b.g == 0 ? 17 : 0));
            bx2.a(0, -this.C.b);
            this.E = this.C.b / fu.ac - 2;
            if (this.E < 0) {
                this.E = 0;
            }
            this.F = this.E + this.G;
            int n9 = this.E;
            while (n9 <= this.F) {
                if (n9 < eu.b.a.c() && n9 >= 0) {
                    object = (bu)eu.b.a.a(n9);
                    fm.a(((bu)object).b).a(bx2, ((bu)object).a, this.n + this.d, n2 + 2 + n9 * fu.ac, 0, true);
                }
                ++n9;
            }
            fu.a(bx2);
            if (this.C.f > 0) {
                object = bx2;
                ga ga2 = this.A;
                ((bx)object).a(ga2.d);
                ((bx)object).c(ga2.a - 2, ga2.b - 1, 3, 1);
                ((bx)object).c(ga2.a - 3, ga2.b, 1, ga2.c - 1);
                ((bx)object).c(ga2.a + 1, ga2.b, 1, ga2.c - 1);
                ((bx)object).c(ga2.a - 2, ga2.b + ga2.c - 1, 3, 1);
                ((bx)object).c(ga2.a - 2, ga2.b + ga2.e, 3, fm.aM);
            }
            if (eu.b.g == 0) {
                eu.b.f.a(bx2);
            }
        } else {
            o.j.a(bx2, df.aw, this.n + this.l / 2, (n2 += this.D) + 2, 2, true);
        }
        super.a(bx2);
    }

    public final void d() {
        if (a.c() > 0 && b != null) {
            int n2 = k++;
            if (fu.am[4]) {
                if (k != 0) {
                    --k;
                }
                fu.d(4);
            } else if (fu.am[6]) {
                fu.d(6);
            }
            k = cg.a(k, a.c() - 1, true);
            if (fu.am[2]) {
                this.C.d -= fu.ac;
                if (this.C.d < 0) {
                    this.C.d = 0;
                }
                fu.d(2);
            } else if (fu.am[8]) {
                this.C.d += fu.ac;
                if (this.C.d > this.C.f) {
                    this.C.d = this.C.f;
                }
                fu.d(8);
            }
            if (n2 != k) {
                this.h();
            }
        }
        super.d();
    }

    public final void a() {
        if (fu.B) {
            this.B.a();
            this.C.b = this.B.f;
        }
        this.y = false;
        this.z = false;
        if (a.c() > 0 && b != null) {
            int n2 = 0;
            while (n2 < a.c()) {
                if (n2 < this.g || n2 >= this.h) {
                    es es2 = (es)a.a(n2);
                    if (es2.e) {
                        if (n2 < this.g) {
                            this.y = true;
                        } else {
                            this.z = true;
                        }
                    }
                }
                ++n2;
            }
            if (a.c() == 0) {
                k = 0;
            }
            if (this.C.f > 0) {
                int n3 = this.C.f;
                int n4 = this.C.b;
                ga ga2 = this.A;
                this.A.e = n4 * ga2.f / n3;
            }
            if (fu.B) {
                this.B.c();
            } else {
                this.C.a();
                this.C.a();
            }
            if (eu.b.g == 0) {
                eu.b.f.a();
            }
        } else if (b == null && a.c() > 0) {
            k = 0;
            b = (es)a.a(k);
            this.h();
        }
        this.d();
        this.e();
        super.a();
    }

    public final void e(int n2) {
        if (a.c() > 0 && b != null && eu.b.g == 0) {
            eu.b.f.b(n2);
        }
        super.e(n2);
    }

    private static void g() {
        s = new String[a.c()];
        int n2 = 0;
        while (n2 < s.length) {
            es es2 = (es)a.a(n2);
            eu.s[n2] = es2.b.length() <= 4 ? es2.b : es2.b.substring(0, 4);
            ++n2;
        }
    }

    public final void a(int n2) {
        if (fu.B) {
            this.B.g = eu.b.h;
            if (this.B.f + this.m / 4 > this.B.g && this.B.g > 0) {
                this.B.e += fu.ac * n2;
                return;
            }
        } else {
            this.C.f = eu.b.h;
            if (this.C.b + this.m / 4 > this.C.f) {
                this.C.d += fu.ac * n2;
            }
        }
    }

    private void h() {
        b = (es)a.a(k);
        if (this.Y == null) {
            this.Y = v;
        }
        if (eu.b.g == 0) {
            eu.b.f.b("");
            if (!fu.B) {
                eu.b.f.a(true);
                this.aa = c;
                this.Z = eu.b.f.b();
            }
        } else if (eu.b.g == 2) {
            this.aa = w;
            this.Z = x;
        } else {
            this.aa = null;
            this.Z = null;
        }
        if (eu.b.d > 0) {
            eu.b.d = (byte)-1;
            eu.b.e = false;
        }
        if (eu.b.h > 0) {
            int n2 = eu.b.h - this.m / 4;
            if (n2 < 0) {
                n2 = 0;
            }
            if (fu.B) {
                this.B.g = eu.b.h;
                this.B.e = eu.b.h;
            } else {
                this.C.a(0, eu.b.h, 0, n2);
                this.C.d = eu.b.h;
            }
        } else if (!fu.B) {
            this.C.a(0, 0, 0, 0);
        } else {
            this.B.g = 0;
            this.B.e = 0;
        }
        this.g = k - this.f / 2;
        if (this.g < 0) {
            this.g = 0;
        }
        this.h = this.g + this.f;
        if (this.h > a.c()) {
            this.h = a.c();
            this.g = this.h - this.f;
            if (this.g < 0) {
                this.g = 0;
            }
        }
        eu.g();
        ev.g = 10;
    }

    public final void e() {
        if (a.c() > 0 && b != null) {
            if (eu.b.g == 0) {
                eu.b.f.g();
            }
            if (fu.T) {
                int n2 = this.n;
                int n3 = this.o;
                int n4 = (n2 += this.i) + (this.f - 1) * (this.D - 1) + this.e;
                int n5 = k;
                if (fu.c(this.n, n3, this.l, this.D)) {
                    if (fu.af < this.r && fu.af > n2) {
                        n5 = k + (fu.af - this.r) / (this.D - 1) - 1;
                        ev.g = 10;
                    } else if (fu.af > this.r + this.e && fu.af < n4) {
                        n5 = k + (fu.af - this.r - this.e) / (this.D - 1) + 1;
                    } else if (fu.af < n2) {
                        n5 = k - this.f;
                    } else if (fu.af > n4) {
                        n5 = k + this.f;
                    }
                }
                if ((n5 = cg.a(n5, a.c() - 1, false)) != k) {
                    k = n5;
                    this.h();
                    fu.T = false;
                    ev.g = 10;
                }
            }
        }
        super.e();
    }

    public final void a(String string, String string2, String string3, byte by2, boolean bl2) {
        String[] stringArray;
        int n2 = 0;
        while (n2 < a.c()) {
            stringArray = (String[])a.a(n2);
            if (stringArray.b.compareTo(string) == 0) {
                if (bl2) {
                    k = n2;
                }
                if (string3.length() > 0) {
                    stringArray.a(String.valueOf(string2) + string3, string);
                    String[] stringArray2 = o.j.a(string3, fu.h.a / 5 << 1);
                    fu.h.a(string, (byte)0, stringArray2[0], 0);
                }
                return;
            }
            ++n2;
        }
        es es2 = new es(string, by2);
        if (by2 == 0) {
            es2.a(String.valueOf(df.bd) + string, string);
        }
        if (string3.length() > 0) {
            es2.a(String.valueOf(string2) + string3, string);
            stringArray = o.j.a(string3, fu.h.a / 2);
            fu.h.a(string, (byte)0, stringArray[0], 0);
        }
        a.a(es2);
        eu.g();
        stringArray2.g = k - stringArray2.f / 2;
        if (stringArray2.g < 0) {
            stringArray2.g = 0;
        }
        stringArray2.h = stringArray2.g + stringArray2.f;
        if (stringArray2.h > a.c()) {
            stringArray2.h = a.c();
            stringArray2.g = stringArray2.h - stringArray2.f;
            if (stringArray2.g < 0) {
                stringArray2.g = 0;
            }
        }
        if (bl2) {
            k = a.c() - 1;
        }
    }

    private void a(bx bx2, int n2, int n3, int n4, int n5, boolean bl2, int n6) {
        if (bl2 && (n6 + fu.aj) % 8 < 4) {
            ev.g = 10;
            if (fu.C) {
                fm.c(bx2, n2 + 1, n3 + 1, n4 - 2, n5 - this.d - 1, 3);
            } else {
                bx2.a(fm.aP[10], 0, 0, n4 - 2, n5 - this.d - 1, 0, n2 + 1, n3 + 1, 0);
            }
        }
        bx2.c(n2, n3 + 1, 1, n5 - 1);
        bx2.c(n2 + 1, n3, n4 - 2, 1);
        bx2.c(n2 + n4 - 1, n3 + 1, 1, n5 - 1);
    }

    public static void a(String string) {
        int n2 = 0;
        while (n2 < a.c()) {
            es es2 = (es)a.a(n2);
            if (es2.b.compareTo(string) == 0) {
                k = n2;
                return;
            }
            ++n2;
        }
    }

    public static void f() {
        int n2 = 0;
        while (n2 < a.c()) {
            es es2 = (es)a.a(n2);
            int n3 = es2.a.c();
            if (n3 > 80) {
                int n4 = 0;
                while (n4 < n3 - 80) {
                    es2.a.b(n2);
                    ++n4;
                }
                es2.a();
            }
            ++n2;
        }
    }
}

