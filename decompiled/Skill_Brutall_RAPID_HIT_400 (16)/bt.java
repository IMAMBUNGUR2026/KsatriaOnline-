/*
 * Decompiled with CFR 0.152.
 */
public final class bt {
    public String a;
    private String m = "";
    public String[] b;
    public dl c;
    public cg d;
    public byte e;
    public byte f = (byte)-1;
    public boolean g = false;
    private int n;
    private int o;
    private ce p;
    private ce q;
    private int r;
    private int s;
    private int t;
    private int u;
    private int v;
    public int h = -1;
    public int i = -1;
    private int w;
    private int x;
    private int y;
    public static int j = 70;
    public static int k = 24;
    public int l = 0;
    private Object z;
    private boolean A = false;

    public bt(String string, dl dl2) {
        this.a = string;
        this.c = null;
    }

    public bt(String string, int n2) {
        this.a = string;
        this.e = (byte)n2;
    }

    public bt(String string, int n2, cg cg2) {
        this.a = string;
        this.e = (byte)n2;
        this.d = cg2;
    }

    public bt(String string, int n2, int n3, cg cg2) {
        this.a = string;
        this.e = (byte)n2;
        this.f = (byte)n3;
        this.d = cg2;
    }

    public bt(String string, int n2, Object object, cg cg2) {
        this.a = string;
        this.e = (byte)43;
        this.d = cg2;
        this.z = object;
    }

    public final void a(ce ce2) {
        this.p = ce2;
        this.r = this.p.a;
        this.s = this.p.b;
        this.n = this.p.c;
        this.o = 0;
        if (fu.D) {
            this.t = o.j.a(this.a);
            return;
        }
        this.t = o.f.a(this.a);
    }

    public final void a(ce ce2, int n2, int n3) {
        this.p = ce2;
        this.r = this.p.a;
        this.s = this.p.b;
        this.n = n2;
        this.o = n3;
        if (fu.D) {
            this.t = o.j.a(this.a);
            return;
        }
        this.t = o.f.a(this.a);
    }

    public final void a(int n2, int n3, ce ce2, String string) {
        this.a = string;
        this.h = n2;
        this.i = n3;
        this.q = ce2;
        if (this.q != null) {
            this.u = this.q.a;
            this.v = this.q.b;
            if (this.u < 28) {
                this.u = 28;
            }
            if (this.v < 28) {
                this.v = 28;
                return;
            }
        } else {
            this.u = 70;
            this.v = k;
        }
    }

    public final void a(int n2, int n3, ce ce2, String string, int n4, int n5) {
        this.A = true;
        this.a = string;
        this.h = n2;
        this.i = n3;
        this.q = null;
        if (this.q != null) {
            this.u = this.q.a;
            this.v = this.q.b;
            if (this.u < 28) {
                this.u = 28;
            }
            if (this.v < 28) {
                this.v = 28;
                return;
            }
        } else {
            this.u = n4;
            this.v = n5;
        }
    }

    public final void b(int n2, int n3, ce ce2, String string, int n4, int n5) {
        this.a = "";
        this.m = string;
        this.h = n2;
        this.i = n3;
        this.x = 0;
        this.y = -32;
        this.q = ce2;
        if (this.q != null) {
            this.u = this.q.a;
            this.v = this.q.b;
            if (this.u < 28) {
                this.u = 28;
            }
            if (this.v < 28) {
                this.v = 28;
                return;
            }
        } else {
            this.u = 70;
            this.v = k;
        }
    }

    public final void a(int n2, int n3) {
        this.h = n2;
        this.i = n3;
    }

    public final void a() {
        block12: {
            block13: {
                if (!fu.p.a) break block12;
                if (fu.p.b == null) break block13;
                ei ei2 = fu.p.b;
                if (!(ei2.b >= ei2.a.length)) break block12;
            }
            fu.p.f();
        }
        if (this.c == null) {
            if (this.d != null) {
                if (this.z != null) {
                    this.d.a((int)this.e, this.z);
                } else {
                    this.d.a((int)this.e, this.f);
                }
            } else {
                if (fu.s != null) {
                    fu.s.b(this.e, this.f);
                    fu.T = false;
                    fu.m();
                    fu.l();
                    return;
                }
                if (d.b) {
                    d.b().b(this.e, this.f);
                    return;
                }
                if (fu.p.a) {
                    fu.a.a_(this.e, this.f);
                    return;
                }
                if (fu.t != null) {
                    fu.t.b(this.e, this.f);
                    return;
                }
                fu.a.b(this.e, this.f);
                return;
            }
        }
        fu.T = false;
        fu.m();
        fu.l();
    }

    public final void a(bx bx2, int n2, int n3) {
        if (this.c()) {
            if (this.q != null) {
                this.q.b(this.w, this.h, this.i, 0, 3, bx2);
            } else {
                this.b(bx2, this.h, this.i);
            }
            this.a(bx2, this.h, this.i - 6, 2);
            return;
        }
        if (this.q != null) {
            this.q.b(this.w, n2, n3, 0, 3, bx2);
        } else {
            this.b(bx2, n2, n3);
        }
        this.a(bx2, n2, n3 - 6, 2);
    }

    public final void a(bx bx2, int n2, int n3, int n4) {
        if (this.a == null) {
            return;
        }
        n4 = 0;
        if (this.p != null) {
            this.p.b(this.o + fu.aj / 2 % this.n, n2 - this.r / 2 - this.t / 2, n3 + this.s / 2 - 3, 0, 3, bx2);
            n4 = this.r / 2;
        }
        if (!this.A) {
            if (fu.D) {
                o.j.a(bx2, this.a, n2 + n4, n3, 2, false);
                return;
            }
            cg.a(bx2, this.a, n2 + n4, n3, 2, (byte)0);
            return;
        }
        if (fu.D) {
            o.j.a(bx2, this.a, n2 + n4 + this.u / 2, n3 + this.v / 2 + 1, 2, false);
            return;
        }
        cg.a(bx2, this.a, n2 + n4 + this.u / 2, n3 + this.v / 2 + 1, 2, (byte)0);
    }

    public final void b(bx bx2, int n2, int n3, int n4) {
        if (this.w == 1 && this.m.length() > 0) {
            cg.a(bx2, this.m, n2 + this.x, n3 + this.y, 2, (byte)0);
        }
    }

    public final void c(bx bx2, int n2, int n3, int n4) {
        int n5 = 0;
        if (this.p != null) {
            if (n4 == 2) {
                this.p.b(this.o + fu.aj / 2 % this.n, n2 - this.r / 2 - this.t / 2, n3 + this.s / 2, 0, 3, bx2);
                n5 = this.r / 2;
            } else if (n4 == 0) {
                this.p.b(this.o + fu.aj / 2 % this.n, n2 + this.r / 2, n3 + this.s / 2, 0, 3, bx2);
                n5 = this.r + 6;
            }
        }
        if (fu.D) {
            o.j.a(bx2, this.a, n2 + n5, n3, n4, false);
            return;
        }
        cg.a(bx2, this.a, n2 + n5, n3, n4, (byte)7, (byte)0);
    }

    public final void a(bx bx2, int n2, int n3, int n4, int n5) {
        if (this.p != null) {
            n4 = this.o + this.w == 1 ? 1 : 0;
            if (n4 > this.n) {
                n4 = this.o - 1;
            }
            this.p.b(n4, n2, n3 + this.s / 2, 0, 3, bx2);
        }
    }

    public final void b() {
        if (!this.A) {
            if (this.c()) {
                this.w = fu.R || fu.U ? (fu.c(this.h - this.u / 2 - 5, this.i - this.v / 2 - 5, this.u + 10, this.v + 10) ? 1 : 0) : 0;
                if (fu.b(this.h - this.u / 2 - 5, this.i - this.v / 2 - 5, this.u + 10, this.v + 10)) {
                    this.a();
                    fu.T = false;
                    this.w = 0;
                    return;
                }
            }
        } else if (this.c()) {
            if (fu.R || fu.U) {
                if (fu.c(this.h - 5, this.i - 5, this.u + 10, this.v + 10)) {
                    this.g = true;
                    this.w = 1;
                } else {
                    this.w = 0;
                    this.g = false;
                }
            } else {
                this.w = 0;
                this.g = false;
            }
            if (fu.b(this.h - 5, this.i - 5, this.u + 10, this.v + 10)) {
                this.a();
                fu.T = false;
                this.w = 0;
                this.g = false;
            }
        }
    }

    public final void b(int n2, int n3) {
        if (this.c()) {
            if (fu.R || fu.U) {
                if (fu.c(this.h - this.u / 2 - 3 - n2, this.i - this.v / 2 - 3, this.u + 6, this.v + 6)) {
                    this.w = 1;
                    return;
                }
                this.w = 0;
                return;
            }
            this.w = 0;
        }
    }

    public final void b(bx bx2, int n2, int n3) {
        if (fu.B) {
            if (!this.A) {
                cf.r.b(this.w, n2, n3, 0, 3, bx2);
                return;
            }
            cg.a(bx2, n2, n3, this.u, this.v, this.g ? 1 : 2);
            return;
        }
        if (!this.A) {
            cg.a(bx2, n2 - j / 2, n3 - k / 2, j, k, this.g ? 1 : 2);
            return;
        }
        cg.a(bx2, n2, n3, this.u, this.v, this.g ? 1 : 2);
    }

    public final boolean c() {
        return this.h > 0 && this.i > 0;
    }
}

