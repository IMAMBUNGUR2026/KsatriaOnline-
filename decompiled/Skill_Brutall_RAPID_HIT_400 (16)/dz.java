/*
 * Decompiled with CFR 0.152.
 */
public final class dz
extends da {
    public fj a;
    private bt b;
    private fj[] c;
    private boolean d = false;
    private boolean e;
    private boolean f = false;
    private long g;
    private String h;
    private String i;
    private String j;
    private short k = 0;
    private short r = (short)-1;
    private static int s = 0;
    private static int t = 0;
    private static int u;
    private o v = o.j;
    private bp w;
    private String x;
    private int y = 0;

    public dz() {
        this.b = new bt(df.aa, -1);
        t = 15;
        if (fu.B) {
            s = bt.k + 5;
        }
    }

    private static void c() {
        if (fu.s != null) {
            fu.s = null;
            return;
        }
        fu.t = null;
    }

    public final void b(int n2, int n3) {
        switch (n2) {
            case -1: {
                dz.c();
                break;
            }
            case 0: {
                String[] stringArray = new String[this.c.length];
                int n4 = 0;
                while (n4 < stringArray.length) {
                    stringArray[n4] = "";
                    if (this.c[n4].j().length() > 0) {
                        stringArray[n4] = this.c[n4].j();
                    }
                    ++n4;
                }
                q.a().a(this.k, stringArray);
                fu.a(df.aH, new bt(df.aa, -1));
                break;
            }
            case 1: {
                et et2 = new et();
                boolean bl2 = this.r == cn.a;
                int n5 = 0;
                while (n5 < this.c.length) {
                    String string = "";
                    if (this.c[n5].j().length() > 0) {
                        string = this.c[n5].j();
                    }
                    et2.a(string);
                    ++n5;
                }
                if (bl2) {
                    et2.a(dx.e());
                    et2.a(dx.d());
                }
                q.a().a(this.r, this.k, et2);
                dz.c();
            }
        }
        super.b(n2, n3);
    }

    public final void a(String string, bt bt2, boolean bl2, String string2) {
        this.d = false;
        this.f = false;
        this.Y = null;
        this.Z = null;
        this.aa = null;
        if (bt2 == null) {
            fu.s = null;
        }
        this.l = fu.X - 30;
        if (this.l > 200) {
            this.l = 200;
        }
        this.q = this.v.a(string, this.l - 20);
        this.h = string2;
        this.m = 15 * this.q.length + 10 + fj.c() + fu.ab;
        this.m += s + t;
        this.n = fu.Z - this.l / 2;
        this.o = fu.Y - (fu.ab << 1) - this.m + 15;
        this.a = new fj(this.n + 10, this.o + this.m - s - (fj.c() + 8), this.l - 20);
        this.a.c(100);
        if (bl2) {
            this.a.d(1);
        }
        this.a.b("");
        if (fu.B) {
            bt2.a(this.n + this.l / 2, this.o + this.m - bt.k / 2 - 5, null, bt2.a);
            this.b.a(this.n + this.l - 13, this.o + 10, cf.t, "");
            this.Z = this.b;
            this.Y = bt2;
            this.a.j = string;
            return;
        }
        this.aa = bt2;
        this.Y = this.b;
        this.a.a(true);
        this.Z = this.a.i;
    }

    public final void a(String[] stringArray, bt bt2, short s2, short s3, String string, String[] stringArray2, byte by2) {
        this.d = true;
        this.f = false;
        this.Y = null;
        this.Z = null;
        this.aa = null;
        this.c = null;
        u = 50;
        this.k = s2;
        this.r = s3;
        if (bt2 == null) {
            fu.t = null;
        }
        this.l = fu.X - 30;
        if (this.l > 140) {
            this.l = 140;
        }
        this.c = new fj[stringArray.length];
        this.q = stringArray;
        this.h = string;
        if (this.c.length > 3) {
            this.e = true;
        }
        if (this.e) {
            this.l = fu.X / 4 * 3;
            this.m = fu.Y / 5 << 2;
            this.l = fu.X - 30;
            if (this.l > 140) {
                this.l = 140;
            }
            if (this.m < 210) {
                this.m = 210;
            } else if (this.m > 280) {
                this.m = 280;
            }
            if (this.m < 210) {
                this.m = 210;
            } else if (this.m > 280) {
                this.m = 280;
            }
            this.n = fu.Z - this.l / 2;
            this.o = fu.aa - this.m / 2;
            if (this.o < 20) {
                this.o = 20;
            }
            if (fu.D) {
                this.o = 0;
            }
        } else {
            this.m = (fj.c() + 18) * this.q.length + 6 + fu.ab;
            this.m += s + t;
            this.n = fu.Z - this.l / 2;
            this.o = fu.Y - (fu.ab << 1) - this.m + 15;
        }
        s2 = 0;
        while (s2 < this.c.length) {
            this.c[s2] = new fj(this.n + 10, this.o + 8 + (fj.c() + 18) * s2 + t + fu.ab, this.l - 20);
            this.c[s2].b("");
            s2 = (short)(s2 + 1);
        }
        if (fu.B) {
            bt2.a(this.n + this.l / 2, this.o + this.m - bt.k / 2 - 5, null, bt2.a);
            this.b.a(this.n + this.l - 13, this.o + 10, cf.t, "");
            if (fu.a != fu.j) {
                this.Z = this.b;
            }
            this.Y = bt2;
        } else {
            this.aa = bt2;
            this.Y = this.b;
        }
        if (!fu.B) {
            this.c[0].a(true);
            this.Z = this.c[0].i;
        }
        if (this.e) {
            p.e.a(0, this.c.length * u - this.m + fu.ab + 30, 0, 0);
            this.w = new bp(this.n, this.o, this.l, this.m, u, 0, p.e.f);
        }
        if (by2 == 0) {
            s2 = 0;
            while (s2 < this.c.length) {
                this.c[s2].a(stringArray[s2]);
                s2 = (short)(s2 + 1);
            }
        }
        s2 = 0;
        while (s2 < this.c.length) {
            this.c[s2].b(stringArray2[s2]);
            s2 = (short)(s2 + 1);
        }
    }

    public final void a(String[] stringArray, bt bt2, short s2, short s3, String string) {
        this.d = true;
        this.f = false;
        this.Y = null;
        this.Z = null;
        this.aa = null;
        this.c = null;
        u = 50;
        this.k = s2;
        this.r = s3;
        if (bt2 == null) {
            fu.t = null;
        }
        this.l = fu.X - 30;
        if (this.l > 140) {
            this.l = 140;
        }
        this.c = new fj[stringArray.length];
        this.q = stringArray;
        this.h = string;
        if (this.c.length > 3) {
            this.e = true;
        }
        if (this.e) {
            this.l = fu.X / 4 * 3;
            this.m = fu.Y / 5 << 2;
            this.l = fu.X - 30;
            if (this.l > 140) {
                this.l = 140;
            }
            if (this.m < 210) {
                this.m = 210;
            } else if (this.m > 280) {
                this.m = 280;
            }
            if (this.m < 210) {
                this.m = 210;
            } else if (this.m > 280) {
                this.m = 280;
            }
            this.n = fu.Z - this.l / 2;
            this.o = fu.aa - this.m / 2;
            if (this.o < 20) {
                this.o = 20;
            }
            if (fu.D) {
                this.o = 0;
            }
        } else {
            this.m = (fj.c() + 18) * this.q.length + 6 + fu.ab;
            this.m += s + t;
            this.n = fu.Z - this.l / 2;
            this.o = fu.Y - (fu.ab << 1) - this.m + 15;
        }
        int n2 = 0;
        while (n2 < this.c.length) {
            this.c[n2] = new fj(this.n + 10, this.o + 8 + (fj.c() + 18) * n2 + t + fu.ab, this.l - 20);
            this.c[n2].b("");
            ++n2;
        }
        if (fu.B) {
            bt2.a(this.n + this.l / 2, this.o + this.m - bt.k / 2 - 5, null, bt2.a);
            this.b.a(this.n + this.l - 13, this.o + 10, cf.t, "");
            this.Z = this.b;
            this.Y = bt2;
        } else {
            this.aa = bt2;
            this.Y = this.b;
        }
        if (!fu.B) {
            this.c[0].a(true);
            this.Z = this.c[0].i;
        }
        if (this.e) {
            p.e.a(0, this.c.length * u - this.m + fu.ab + 30, 0, 0);
            this.w = new bp(this.n, this.o, this.l, this.m, u, 0, p.e.f);
        }
    }

    public final void a(String string, bt bt2, boolean bl2, int n2, long l2, String string2) {
        this.d = false;
        this.f = true;
        this.Y = null;
        this.Z = null;
        this.aa = null;
        if (bt2 == null) {
            fu.s = null;
        }
        this.g = 0L;
        this.i = string;
        this.h = "";
        this.j = string2;
        this.l = fu.X / 3 << 1;
        if (this.l > 160) {
            this.l = 160;
        }
        String string3 = "";
        this.q = this.v.a(String.valueOf(string) + " " + string3, this.l - 20);
        this.m = 15 * this.q.length + 10 + fj.c() + fu.ab;
        this.m += s + t;
        this.n = fu.Z - this.l / 2;
        this.o = fu.Y - (fu.ab << 1) - this.m + 15;
        int n3 = this.l - 100;
        if (n3 < 40) {
            n3 = 40;
        }
        this.a = new fj(this.n + this.l / 2 - n3 / 2, this.o + this.m - s - (fj.c() + 8), n3);
        this.x = this.a.j();
        if (fu.B) {
            bt2.a(this.n + this.l / 2, this.o + this.m - bt.k / 2 - 5, null, bt2.a);
            this.b.a(this.n + this.l - 12, this.o + 10, cf.t, "");
            this.Z = this.b;
            this.Y = bt2;
            return;
        }
        this.aa = bt2;
        this.Y = this.b;
        this.a.a(true);
        this.Z = this.a.i;
    }

    public final void a(String string, bt bt2, boolean bl2, int n2, long l2, String string2, String string3) {
        this.d = false;
        this.f = true;
        this.Y = null;
        this.Z = null;
        this.aa = null;
        if (bt2 == null) {
            fu.s = null;
        }
        this.g = l2;
        this.i = string;
        this.h = string2;
        this.j = string3;
        this.l = fu.X / 3 << 1;
        if (this.l > 160) {
            this.l = 160;
        }
        String string4 = "\n" + df.bb + " " + l2 + " " + string3;
        this.q = this.v.a(String.valueOf(string) + " " + string4, this.l - 20);
        this.m = 15 * this.q.length + 10 + fj.c() + fu.ab;
        this.m += s + t;
        this.n = fu.Z - this.l / 2;
        this.o = fu.Y - (fu.ab << 1) - this.m + 15;
        int n3 = this.l - 100;
        if (n3 < 40) {
            n3 = 40;
        }
        this.a = new fj(this.n + this.l / 2 - n3 / 2, this.o + this.m - s - (fj.c() + 8), n3);
        this.a.d(1);
        this.x = this.a.j();
        if (fu.B) {
            bt2.a(this.n + this.l / 2, this.o + this.m - bt.k / 2 - 5, null, bt2.a);
            this.b.a(this.n + this.l - 12, this.o + 10, cf.t, "");
            this.Z = this.b;
            this.Y = bt2;
            return;
        }
        this.aa = bt2;
        this.Y = this.b;
        this.a.a(true);
        this.Z = this.a.i;
    }

    public final void a(bx bx2) {
        fu.a(bx2);
        cg.a(bx2, this.n, this.o, this.l, this.m, this.h);
        if (this.e) {
            bx2.d(this.n + 10, this.o + fu.ab, this.l, this.m - u - 10);
            bx2.a(0, -p.e.b);
        }
        int n2 = this.o + t + fu.ab;
        if (this.d) {
            int n3 = 0;
            while (n3 < this.c.length) {
                this.v.a(bx2, this.q[n3], fu.X / 2, n2 - 5 + n3 * (fj.c() + 18), 2, true);
                if (this.e) {
                    this.c[n3].b(bx2);
                } else {
                    this.c[n3].a(bx2);
                }
                ++n3;
            }
        } else {
            int n4 = 0;
            while (n4 < this.q.length) {
                this.v.a(bx2, this.q[n4], fu.X / 2, n2 + n4 * 15 - 5, 2, true);
                ++n4;
            }
            this.a.a(bx2);
        }
        fu.a(bx2);
        super.c(bx2);
    }

    public final void e(int n2) {
        if (this.d) {
            int n3 = 0;
            while (n3 < this.c.length) {
                if (this.c[n3].f()) {
                    this.c[n3].b(n2);
                    return;
                }
                ++n3;
            }
        } else {
            this.a.b(n2);
        }
        super.e(n2);
    }

    public final void a() {
        this.d();
        this.e();
        if (this.d) {
            int n2 = 0;
            while (n2 < this.c.length) {
                this.c[n2].a();
                ++n2;
            }
        } else if (this.a != null) {
            this.a.a();
            if (!fu.B && this.Z != this.a.i) {
                this.Z = this.a.i;
            }
            if (this.f && this.a.j().compareTo(this.x) != 0) {
                this.x = this.a.j();
                int n3 = 0;
                try {
                    n3 = Integer.parseInt(this.x);
                }
                catch (Exception exception) {
                    n3 = 0;
                }
                String string = "\n" + df.bb + " " + this.g * (long)n3 + " " + this.j;
                this.q = this.v.a(String.valueOf(this.i) + " " + string, this.l - 20);
                this.m = 15 * this.q.length + 10 + fj.c() + s + t + fu.ab;
                int n4 = this.l - 100;
                if (n4 < 40) {
                    n4 = 40;
                }
                this.n = fu.Z - this.l / 2;
                this.o = fu.Y - (fu.ab << 1) - this.m + 15;
                this.a.a = this.n + this.l / 2 - n4 / 2;
                this.a.b = this.o + this.m - (fj.c() + 8) - s;
            }
        }
        super.a();
    }

    public final void d() {
        if (this.d) {
            int n2 = this.y;
            if (fu.am[8]) {
                int n3 = 0;
                while (n3 < this.c.length) {
                    if (this.c[n3].f()) {
                        this.c[n3].a(false);
                        if (n3 < this.c.length - 1) {
                            this.c[n3 + 1].a(true);
                            this.y = n3 + 1;
                            if (fu.B) break;
                            this.Z = this.c[n3 + 1].i;
                            break;
                        }
                        this.c[0].a(true);
                        this.y = 0;
                        if (fu.B) break;
                        this.Z = this.c[0].i;
                        break;
                    }
                    ++n3;
                }
                fu.d(8);
            } else if (fu.am[2]) {
                int n4 = 0;
                while (n4 < this.c.length) {
                    if (this.c[n4].f()) {
                        this.c[n4].a(false);
                        if (n4 > 0) {
                            this.c[n4 - 1].a(true);
                            this.y = n4 - 1;
                            break;
                        }
                        this.c[this.c.length - 1].a(true);
                        this.y = this.c.length - 1;
                        break;
                    }
                    ++n4;
                }
                fu.d(2);
            }
            this.y = cg.a(this.y, this.c.length - 1, false);
            if (n2 != this.y) {
                p.e.a(0, this.y * 40 - this.m / 2 + 40 + fu.ab);
            }
        }
        super.d();
    }

    public final void e() {
        super.e();
        if (this.d) {
            if (this.e) {
                if (fu.b(this.n, this.o + fu.ab, this.l, this.m - fu.ab)) {
                    int n2 = 0;
                    while (n2 < this.c.length) {
                        if (this.c[n2].e) {
                            return;
                        }
                        ++n2;
                    }
                    n2 = (p.e.b + fu.ag - this.o - fu.ab) / u;
                    if (n2 >= 0 && n2 < this.c.length) {
                        if (fu.B) {
                            this.c[n2].a(true);
                            this.c[n2].h();
                        } else {
                            this.c[n2].g();
                        }
                    }
                    fu.T = false;
                }
            } else {
                int n3 = 0;
                while (n3 < this.c.length) {
                    this.c[n3].g();
                    ++n3;
                }
            }
        } else if (this.a != null) {
            this.a.g();
        }
        if (this.e) {
            if (fu.B && this.w != null) {
                this.w.c();
            } else {
                p.e.a();
            }
        }
        if (fu.B && this.w != null) {
            this.w.a();
            p.e.b = this.w.f;
        }
    }

    public final String[] b() {
        String[] stringArray = new String[this.c.length];
        int n2 = 0;
        while (n2 < this.c.length) {
            stringArray[n2] = this.c[n2].j();
            ++n2;
        }
        return stringArray;
    }
}

