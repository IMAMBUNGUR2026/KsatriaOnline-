/*
 * Decompiled with CFR 0.152.
 */
public class en {
    public String a;
    public String b = "";
    public String[] c;
    public dq d;
    public ey e;
    public byte f;
    public byte g = (byte)-1;
    public boolean h = false;
    int i;
    int j;
    fd k;
    fd l;
    int m;
    int n;
    int o;
    int p;
    int q;
    public int r = -1;
    public int s = -1;
    public int t;
    public int u;
    public int v;
    public static int w = 70;
    public static int x = 24;
    public int y = 0;
    public Object z;
    public boolean A = false;

    public en(String string, dq dq2) {
        this.a = string;
        this.d = dq2;
    }

    public en(String string, int n2) {
        this.a = string;
        this.f = (byte)n2;
    }

    public en(String string, int n2, ey ey2) {
        this.a = string;
        this.f = (byte)n2;
        this.e = ey2;
    }

    public en(String string, int n2, int n3, ey ey2) {
        this.a = string;
        this.f = (byte)n2;
        this.g = (byte)n3;
        this.e = ey2;
    }

    public en(String string, int n2, int n3) {
        this.a = string;
        this.f = (byte)n2;
        this.g = (byte)n3;
    }

    public en(String string, int n2, Object object, ey ey2) {
        this.a = string;
        this.f = (byte)n2;
        this.e = ey2;
        this.z = object;
    }

    public void a(fd fd2) {
        this.k = fd2;
        this.m = this.k.a;
        this.n = this.k.b;
        this.i = this.k.c;
        this.j = 0;
        this.o = eq.K ? m.x.a(this.a) : m.s.a(this.a);
    }

    public void a(fd fd2, int n2, int n3) {
        this.k = fd2;
        this.m = this.k.a;
        this.n = this.k.b;
        this.i = n2;
        this.j = n3;
        this.o = eq.K ? m.x.a(this.a) : m.s.a(this.a);
    }

    public void a(int n2, int n3, fd fd2, int n4, int n5) {
        this.r = n2;
        this.s = n3;
        this.k = fd2;
        this.m = this.k.a;
        this.n = this.k.b;
        this.i = n4;
        this.j = n5;
        if (this.l != null) {
            this.p = this.l.a;
            this.q = this.l.b;
            if (this.p < 28) {
                this.p = 28;
            }
            if (this.q < 28) {
                this.q = 28;
            }
        } else {
            this.p = 70;
            this.q = x;
        }
    }

    public void a(int n2, int n3, fd fd2, String string) {
        this.a = string;
        this.r = n2;
        this.s = n3;
        this.l = fd2;
        if (this.l != null) {
            this.p = this.l.a;
            this.q = this.l.b;
            if (this.p < 28) {
                this.p = 28;
            }
            if (this.q < 28) {
                this.q = 28;
            }
        } else {
            this.p = 70;
            this.q = x;
        }
    }

    public void a(int n2, int n3, fd fd2, String string, int n4, int n5) {
        this.A = true;
        this.a = string;
        this.r = n2;
        this.s = n3;
        this.l = fd2;
        if (this.l != null) {
            this.p = this.l.a;
            this.q = this.l.b;
            if (this.p < 28) {
                this.p = 28;
            }
            if (this.q < 28) {
                this.q = 28;
            }
        } else {
            this.p = n4;
            this.q = n5;
        }
    }

    public void b(int n2, int n3, fd fd2, String string, int n4, int n5) {
        this.a = "";
        this.b = string;
        this.r = n2;
        this.s = n3;
        this.u = n4;
        this.v = n5;
        this.l = fd2;
        if (this.l != null) {
            this.p = this.l.a;
            this.q = this.l.b;
            if (this.p < 28) {
                this.p = 28;
            }
            if (this.q < 28) {
                this.q = 28;
            }
        } else {
            this.p = 70;
            this.q = x;
        }
    }

    public void a(int n2, int n3) {
        this.r = n2;
        this.s = n3;
    }

    public void a() {
        if (eq.t.a && (eq.t.u == null || eq.t.u.a())) {
            eq.t.k();
        }
        if (this.d != null) {
            this.d.a();
            eq.aa = false;
            eq.o();
            eq.n();
            r.b(41, r.b);
        } else {
            r.b(41, r.b);
            if (this.e != null) {
                if (this.z != null) {
                    this.e.a((int)this.f, this.z);
                } else {
                    this.e.a((int)this.f, this.g);
                }
            } else {
                if (eq.x != null) {
                    eq.x.b(this.f, this.g);
                    eq.aa = false;
                    eq.o();
                    eq.n();
                    return;
                }
                if (do.c) {
                    do.a().b(this.f, this.g);
                    return;
                }
                if (eq.t.a) {
                    eq.b.c(this.f, this.g);
                    return;
                }
                if (eq.y != null) {
                    eq.y.b(this.f, this.g);
                    return;
                }
                eq.b.b(this.f, this.g);
                return;
            }
            eq.aa = false;
            eq.o();
            eq.n();
        }
    }

    public void b() {
    }

    public void a(n n2, int n3, int n4) {
        if (this.d()) {
            if (this.l != null) {
                this.l.b(this.t, this.r, this.s, 0, 3, n2);
            } else {
                this.b(n2, this.r, this.s);
            }
            this.a(n2, this.r, this.s - 6, 2);
        } else {
            if (this.l != null) {
                this.l.b(this.t, n3, n4, 0, 3, n2);
            } else {
                this.b(n2, n3, n4);
            }
            this.a(n2, n3, n4 - 6, 2);
        }
    }

    public void a(n n2, int n3, int n4, int n5) {
        if (this.a == null) {
            return;
        }
        int n6 = 0;
        if (this.k != null) {
            if (n5 == 2) {
                this.k.b(this.j + eq.at / 2 % this.i, n3 - this.m / 2 - this.o / 2, n4 + this.n / 2 - 3, 0, 3, n2);
                n6 = this.m / 2;
            } else if (n5 == 0) {
                this.k.b(this.j + eq.at / 2 % this.i, n3 + this.m / 2, n4 + this.n / 2 - 4, 0, 3, n2);
                n6 = this.m + 6;
            }
        }
        if (!this.A) {
            if (eq.K) {
                m.x.a(n2, this.a, n3 + n6, n4, n5, false);
            } else {
                ey.a(n2, this.a, n3 + n6, n4, n5, (byte)0);
            }
        } else if (eq.K) {
            m.x.a(n2, this.a, n3 + n6 + this.p / 2, n4 + this.q / 2 + 1, n5, false);
        } else {
            ey.a(n2, this.a, n3 + n6 + this.p / 2, n4 + this.q / 2 + 1, n5, (byte)0);
        }
    }

    public void b(n n2, int n3, int n4, int n5) {
        if (this.t == 1 && this.b.length() > 0) {
            ey.a(n2, this.b, n3 + this.u, n4 + this.v, n5, (byte)0);
        }
    }

    public void c(n n2, int n3, int n4, int n5) {
        int n6 = 0;
        if (this.k != null) {
            if (n5 == 2) {
                this.k.b(this.j + eq.at / 2 % this.i, n3 - this.m / 2 - this.o / 2, n4 + this.n / 2, 0, 3, n2);
                n6 = this.m / 2;
            } else if (n5 == 0) {
                this.k.b(this.j + eq.at / 2 % this.i, n3 + this.m / 2, n4 + this.n / 2, 0, 3, n2);
                n6 = this.m + 6;
            }
        }
        if (eq.K) {
            m.x.a(n2, this.a, n3 + n6, n4, n5, false);
        } else {
            ey.a(n2, this.a, n3 + n6, n4, n5, (byte)7, (byte)0);
        }
    }

    public void a(n n2, int n3, int n4, int n5, int n6) {
        if (this.k != null) {
            if (n6 == 0) {
                this.k.b(this.j + eq.at / 2 % this.i, n3, n4 + this.n / 2, 0, n5, n2);
            } else if (n6 == 1) {
                int n7;
                int n8 = n7 = this.j + this.t == 1 ? 1 : 0;
                if (n7 > this.i) {
                    n7 = this.j - 1;
                }
                this.k.b(n7, n3, n4 + this.n / 2, 0, n5, n2);
            } else {
                this.k.b(this.j, n3, n4 + this.n / 2, 0, n5, n2);
            }
        }
    }

    public void c() {
        if (!this.A) {
            if (this.d()) {
                this.t = eq.Y || eq.ab ? (eq.c(this.r - this.p / 2 - 5, this.s - this.q / 2 - 5, this.p + 10, this.q + 10) ? 1 : 0) : 0;
                if (eq.b(this.r - this.p / 2 - 5, this.s - this.q / 2 - 5, this.p + 10, this.q + 10)) {
                    this.a();
                    eq.aa = false;
                    this.t = 0;
                }
            }
        } else if (this.d()) {
            if (eq.Y || eq.ab) {
                if (eq.c(this.r - 5, this.s - 5, this.p + 10, this.q + 10)) {
                    this.h = true;
                    this.t = 1;
                } else {
                    this.t = 0;
                    this.h = false;
                }
            } else {
                this.t = 0;
                this.h = false;
            }
            if (eq.b(this.r - 5, this.s - 5, this.p + 10, this.q + 10)) {
                this.a();
                eq.aa = false;
                this.t = 0;
                this.h = false;
            }
        }
    }

    public void b(int n2, int n3) {
        if (this.d()) {
            this.t = eq.Y || eq.ab ? (eq.c(this.r - this.p / 2 - 3 - n2, this.s - this.q / 2 - 3 - n3, this.p + 6, this.q + 6) ? 1 : 0) : 0;
            if (eq.b(this.r - this.p / 2 - 3 - n2, this.s - this.q / 2 - 3 - n3, this.p + 6, this.q + 6)) {
                this.a();
                eq.aa = false;
                this.t = 0;
            }
        }
    }

    public void c(int n2, int n3) {
        if (this.d()) {
            this.t = eq.Y || eq.ab ? (eq.c(this.r - this.p / 2 - 3 - n2, this.s - this.q / 2 - 3 - n3, this.p + 6, this.q + 6) ? 1 : 0) : 0;
        }
    }

    public void b(n n2, int n3, int n4) {
        if (eq.I) {
            if (!this.A) {
                dg.L.b(this.t, n3, n4, 0, 3, n2);
            } else {
                ey.b(n2, n3, n4, this.p, this.q, this.h ? 1 : 2);
            }
        } else if (!this.A) {
            ey.b(n2, n3 - w / 2, n4 - x / 2, w, x, this.h ? 1 : 2);
        } else {
            ey.b(n2, n3, n4, this.p, this.q, this.h ? 1 : 2);
        }
    }

    public boolean d() {
        return this.r > 0 && this.s > 0;
    }
}

