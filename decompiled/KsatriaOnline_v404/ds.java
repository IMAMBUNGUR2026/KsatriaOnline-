/*
 * Decompiled with CFR 0.152.
 */
public class ds
extends du {
    public j a;
    en b;
    j[] c;
    boolean d = false;
    boolean e;
    boolean f = false;
    long g;
    String h;
    String i;
    String j;
    short k = 0;
    short l = (short)-1;
    static int m = 0;
    static int n = 0;
    static int o;
    m p = m.x;
    dt q;
    String r;
    int s = 0;

    public ds() {
        this.b = new en(fq.ac, -1);
        n = 15;
        if (eq.I) {
            m = en.x + 5;
        }
    }

    public void a() {
        if (eq.x != null) {
            eq.x = null;
        } else {
            eq.y = null;
        }
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.a();
                break;
            }
            case 0: {
                String[] stringArray = new String[this.c.length];
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    stringArray[i2] = "";
                    if (this.c[i2].l().length() <= 0) continue;
                    stringArray[i2] = this.c[i2].l();
                }
                gq.a().a(this.k, stringArray);
                eq.a(fq.aQ, new en(fq.ac, -1));
                break;
            }
            case 1: {
                t t2 = new t();
                boolean bl2 = this.l == cx.a;
                for (int i3 = 0; i3 < this.c.length; ++i3) {
                    String string = "";
                    if (this.c[i3].l().length() > 0) {
                        string = this.c[i3].l();
                    }
                    t2.a(string);
                }
                if (bl2) {
                    t2.a(s.g());
                    t2.a(s.f());
                }
                gq.a().a(this.l, this.k, t2);
                this.a();
            }
        }
        super.b(n2, n3);
    }

    public void a(String string, en en2, boolean bl2, String string2) {
        this.d = false;
        this.f = false;
        this.gS = null;
        this.gT = null;
        this.gU = null;
        if (en2 == null) {
            eq.x = null;
        }
        this.t = eq.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        this.A = this.p.b(string, this.t - 20);
        this.h = string2;
        this.u = 15 * this.A.length + 10 + j.b() + eq.ai;
        this.u += m + n;
        this.v = eq.ag - this.t / 2;
        this.w = eq.af - eq.ai * 2 - this.u + 15;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.a = new j(this.v + 10, this.w + this.u - m - (j.b() + 8), this.t - 20);
        this.a.e(100);
        if (bl2) {
            this.a.f(1);
        }
        this.a.b("");
        if (eq.I) {
            en2.a(this.v + this.t / 2, this.w + this.u - en.x / 2 - 5, null, en2.a);
            this.b.a(this.v + this.t - 13, this.w + 10, dg.N, "");
            this.gT = this.b;
            this.gS = en2;
            this.a.V = string;
        } else {
            this.gU = en2;
            this.gS = this.b;
            this.a.a(true);
            this.gT = this.a.T;
        }
    }

    public void a(String[] stringArray, en en2, short s2, short s3, String string, String[] stringArray2, byte by2) {
        int n2;
        this.d = true;
        this.f = false;
        this.gS = null;
        this.gT = null;
        this.gU = null;
        this.c = null;
        o = 50;
        this.k = s2;
        this.l = s3;
        if (en2 == null) {
            eq.y = null;
        }
        this.t = eq.ae - 30;
        if (this.t > 140) {
            this.t = 140;
        }
        this.c = new j[stringArray.length];
        this.A = stringArray;
        this.h = string;
        if (this.c.length > 3) {
            this.e = true;
        }
        if (this.e) {
            this.t = eq.ae / 4 * 3;
            this.u = eq.af / 5 * 4;
            this.t = eq.ae - 30;
            if (this.t > 140) {
                this.t = 140;
            }
            if (this.u < 210) {
                this.u = 210;
            } else if (this.u > 280) {
                this.u = 280;
            }
            if (this.u < 210) {
                this.u = 210;
            } else if (this.u > 280) {
                this.u = 280;
            }
            this.v = eq.ag - this.t / 2;
            this.w = eq.ah - this.u / 2;
            if (this.w < 20) {
                this.w = 20;
            }
            if (eq.K) {
                this.w = 0;
            }
        } else {
            this.u = (j.b() + 18) * this.A.length + 6 + eq.ai;
            this.u += m + n;
            this.v = eq.ag - this.t / 2;
            this.w = eq.af - eq.ai * 2 - this.u + 15;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        for (n2 = 0; n2 < this.c.length; ++n2) {
            this.c[n2] = new j(this.v + 10, this.w + 8 + (j.b() + 18) * n2 + n + eq.ai, this.t - 20);
            this.c[n2].b("");
        }
        if (eq.I) {
            en2.a(this.v + this.t / 2, this.w + this.u - en.x / 2 - 5, null, en2.a);
            this.b.a(this.v + this.t - 13, this.w + 10, dg.N, "");
            if (eq.b != eq.l) {
                this.gT = this.b;
            }
            this.gS = en2;
        } else {
            this.gU = en2;
            this.gS = this.b;
        }
        if (!eq.I) {
            this.c[0].a(true);
            this.gT = this.c[0].T;
        }
        if (this.e) {
            de.aX.a(0, this.c.length * o - this.u + eq.ai + 30, 0, 0);
            this.q = new dt(this.v, this.w, this.t, this.u, o, 0, de.aX.g);
        }
        if (by2 == 0) {
            for (n2 = 0; n2 < this.c.length; ++n2) {
                this.c[n2].a(stringArray[n2]);
            }
        }
        for (n2 = 0; n2 < this.c.length; ++n2) {
            this.c[n2].b(stringArray2[n2]);
        }
    }

    public void a(String[] stringArray, en en2, short s2, short s3, String string) {
        this.d = true;
        this.f = false;
        this.gS = null;
        this.gT = null;
        this.gU = null;
        this.c = null;
        o = 50;
        this.k = s2;
        this.l = s3;
        if (en2 == null) {
            eq.y = null;
        }
        this.t = eq.ae - 30;
        if (this.t > 140) {
            this.t = 140;
        }
        this.c = new j[stringArray.length];
        this.A = stringArray;
        this.h = string;
        if (this.c.length > 3) {
            this.e = true;
        }
        if (this.e) {
            this.t = eq.ae / 4 * 3;
            this.u = eq.af / 5 * 4;
            this.t = eq.ae - 30;
            if (this.t > 140) {
                this.t = 140;
            }
            if (this.u < 210) {
                this.u = 210;
            } else if (this.u > 280) {
                this.u = 280;
            }
            if (this.u < 210) {
                this.u = 210;
            } else if (this.u > 280) {
                this.u = 280;
            }
            this.v = eq.ag - this.t / 2;
            this.w = eq.ah - this.u / 2;
            if (this.w < 20) {
                this.w = 20;
            }
            if (eq.K) {
                this.w = 0;
            }
        } else {
            this.u = (j.b() + 18) * this.A.length + 6 + eq.ai;
            this.u += m + n;
            this.v = eq.ag - this.t / 2;
            this.w = eq.af - eq.ai * 2 - this.u + 15;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            this.c[i2] = new j(this.v + 10, this.w + 8 + (j.b() + 18) * i2 + n + eq.ai, this.t - 20);
            this.c[i2].b("");
        }
        if (eq.I) {
            en2.a(this.v + this.t / 2, this.w + this.u - en.x / 2 - 5, null, en2.a);
            this.b.a(this.v + this.t - 13, this.w + 10, dg.N, "");
            this.gT = this.b;
            this.gS = en2;
        } else {
            this.gU = en2;
            this.gS = this.b;
        }
        if (!eq.I) {
            this.c[0].a(true);
            this.gT = this.c[0].T;
        }
        if (this.e) {
            de.aX.a(0, this.c.length * o - this.u + eq.ai + 30, 0, 0);
            this.q = new dt(this.v, this.w, this.t, this.u, o, 0, de.aX.g);
        }
    }

    public void a(String string, en en2, boolean bl2, int n2, long l2, String string2) {
        this.d = false;
        this.f = true;
        this.gS = null;
        this.gT = null;
        this.gU = null;
        if (en2 == null) {
            eq.x = null;
        }
        this.g = l2;
        this.i = string;
        this.h = "";
        this.j = string2;
        this.t = eq.ae / 3 * 2;
        if (this.t > 160) {
            this.t = 160;
        }
        String string3 = "";
        this.A = this.p.b(string + " " + string3, this.t - 20);
        this.u = 15 * this.A.length + 10 + j.b() + eq.ai;
        this.u += m + n;
        this.v = eq.ag - this.t / 2;
        this.w = eq.af - eq.ai * 2 - this.u + 15;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        int n3 = this.t - 100;
        if (n3 < 40) {
            n3 = 40;
        }
        this.a = new j(this.v + this.t / 2 - n3 / 2, this.w + this.u - m - (j.b() + 8), n3);
        if (bl2) {
            this.a.f(1);
        }
        if (n2 >= 0) {
            this.a.b("" + n2);
        }
        this.r = this.a.l();
        if (eq.I) {
            en2.a(this.v + this.t / 2, this.w + this.u - en.x / 2 - 5, null, en2.a);
            this.b.a(this.v + this.t - 12, this.w + 10, dg.N, "");
            this.gT = this.b;
            this.gS = en2;
        } else {
            this.gU = en2;
            this.gS = this.b;
            this.a.a(true);
            this.gT = this.a.T;
        }
    }

    public void a(String string, en en2, boolean bl2, int n2, long l2, String string2, String string3) {
        this.d = false;
        this.f = true;
        this.gS = null;
        this.gT = null;
        this.gU = null;
        if (en2 == null) {
            eq.x = null;
        }
        this.g = l2;
        this.i = string;
        this.h = string2;
        this.j = string3;
        this.t = eq.ae / 3 * 2;
        if (this.t > 160) {
            this.t = 160;
        }
        String string4 = "\n" + fq.bt + " " + l2 + " " + string3;
        this.A = this.p.b(string + " " + string4, this.t - 20);
        this.u = 15 * this.A.length + 10 + j.b() + eq.ai;
        this.u += m + n;
        this.v = eq.ag - this.t / 2;
        this.w = eq.af - eq.ai * 2 - this.u + 15;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        int n3 = this.t - 100;
        if (n3 < 40) {
            n3 = 40;
        }
        this.a = new j(this.v + this.t / 2 - n3 / 2, this.w + this.u - m - (j.b() + 8), n3);
        if (bl2) {
            this.a.f(1);
        }
        if (n2 >= 0) {
            this.a.b("" + n2);
        }
        this.r = this.a.l();
        if (eq.I) {
            en2.a(this.v + this.t / 2, this.w + this.u - en.x / 2 - 5, null, en2.a);
            this.b.a(this.v + this.t - 12, this.w + 10, dg.N, "");
            this.gT = this.b;
            this.gS = en2;
        } else {
            this.gU = en2;
            this.gS = this.b;
            this.a.a(true);
            this.gT = this.a.T;
        }
    }

    public void b(n n2) {
        eq.a(n2);
        this.a(n2, this.v, this.w, this.t, this.u, this.h);
        if (this.e) {
            n2.a(this.v + 10, this.w + eq.ai, this.t, this.u - o - 10);
            n2.e();
            n2.b(this.v + 10, this.w + eq.ai, this.t, this.u - o - 10);
            n2.a(0, -de.aX.c);
        }
        int n3 = this.w + n + eq.ai;
        if (this.d) {
            for (int i2 = 0; i2 < this.c.length; ++i2) {
                this.p.a(n2, this.A[i2], eq.ae / 2, n3 - 5 + i2 * (j.b() + 18), 2, true);
                if (this.e) {
                    this.c[i2].a(n2);
                    continue;
                }
                this.c[i2].b(n2);
            }
        } else {
            for (int i3 = 0; i3 < this.A.length; ++i3) {
                this.p.a(n2, this.A[i3], eq.ae / 2, n3 + i3 * 15 - 5, 2, true);
            }
            this.a.b(n2);
        }
        if (this.e) {
            n.a(n2);
            n2.d();
        }
        n2.c();
        eq.a(n2);
        super.k(n2);
    }

    public void b_(int n2) {
        if (this.d) {
            for (int i2 = 0; i2 < this.c.length; ++i2) {
                if (!this.c[i2].f()) continue;
                this.c[i2].d(n2);
                return;
            }
        } else {
            this.a.d(n2);
        }
        super.b_(n2);
    }

    public void h() {
        this.a_();
        this.b_();
        if (this.d) {
            for (int i2 = 0; i2 < this.c.length; ++i2) {
                this.c[i2].h();
            }
        } else if (this.a != null) {
            this.a.h();
            if (!eq.I && this.gT != this.a.T) {
                this.gT = this.a.T;
            }
            if (this.f && this.a.l().compareTo(this.r) != 0) {
                this.r = this.a.l();
                int n2 = 0;
                try {
                    n2 = Integer.parseInt(this.r);
                }
                catch (Exception exception) {
                    n2 = 0;
                }
                String string = "\n" + fq.bt + " " + this.g * (long)n2 + " " + this.j;
                this.A = this.p.b(this.i + " " + string, this.t - 20);
                this.u = 15 * this.A.length + 10 + j.b() + m + n + eq.ai;
                int n3 = this.t - 100;
                if (n3 < 40) {
                    n3 = 40;
                }
                this.v = eq.ag - this.t / 2;
                this.w = eq.af - eq.ai * 2 - this.u + 15;
                this.x = (this.t - 6) / 32;
                this.y = (this.u - 6) / 32;
                this.a.d = this.v + this.t / 2 - n3 / 2;
                this.a.e = this.w + this.u - (j.b() + 8) - m;
            }
        }
        super.h();
    }

    public void a_() {
        if (this.d) {
            int n2 = this.s;
            if (eq.ax[8]) {
                for (int i2 = 0; i2 < this.c.length; ++i2) {
                    if (!this.c[i2].f()) continue;
                    this.c[i2].a(false);
                    if (i2 < this.c.length - 1) {
                        this.c[i2 + 1].a(true);
                        this.s = i2 + 1;
                        if (eq.I) break;
                        this.gT = this.c[i2 + 1].T;
                        break;
                    }
                    this.c[0].a(true);
                    this.s = 0;
                    if (eq.I) break;
                    this.gT = this.c[0].T;
                    break;
                }
                eq.g(8);
            } else if (eq.ax[2]) {
                for (int i3 = 0; i3 < this.c.length; ++i3) {
                    if (!this.c[i3].f()) continue;
                    this.c[i3].a(false);
                    if (i3 > 0) {
                        this.c[i3 - 1].a(true);
                        this.s = i3 - 1;
                        break;
                    }
                    this.c[this.c.length - 1].a(true);
                    this.s = this.c.length - 1;
                    break;
                }
                eq.g(2);
            }
            this.s = this.a(this.s, this.c.length - 1, false);
            if (n2 != this.s) {
                de.aX.c(0, this.s * 40 - this.u / 2 + 40 + eq.ai);
            }
        }
        super.a_();
    }

    public void b_() {
        super.b_();
        if (this.d) {
            if (this.e) {
                if (eq.b(this.v, this.w + eq.ai, this.t, this.u - eq.ai)) {
                    int n2;
                    for (n2 = 0; n2 < this.c.length; ++n2) {
                        if (!this.c[n2].i) continue;
                        return;
                    }
                    n2 = (de.aX.c + eq.aq - this.w - eq.ai) / o;
                    if (n2 >= 0 && n2 < this.c.length) {
                        if (eq.I) {
                            this.c[n2].a(true);
                            this.c[n2].i();
                        } else {
                            this.c[n2].g();
                        }
                    }
                    eq.aa = false;
                }
            } else {
                for (int i2 = 0; i2 < this.c.length; ++i2) {
                    this.c[i2].g();
                }
            }
        } else if (this.a != null) {
            this.a.g();
        }
        if (this.e) {
            if (eq.I && this.q != null) {
                this.q.d();
            } else {
                de.aX.a();
            }
        }
        if (eq.I && this.q != null) {
            this.q.b();
            de.aX.c = this.q.i;
        }
    }

    public String[] b() {
        String[] stringArray = new String[this.c.length];
        for (int i2 = 0; i2 < this.c.length; ++i2) {
            stringArray[i2] = this.c[i2].l();
        }
        return stringArray;
    }
}

