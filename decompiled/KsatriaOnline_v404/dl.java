/*
 * Decompiled with CFR 0.152.
 */
public class dl
extends de {
    public int a = 0;
    public t b = new t("TabScreenNew VecTabScreen");
    public static en c;
    public static en d;
    public static final int e = 0;
    public static final int f = 1;
    public static int g;
    public static int h;
    public static int i;

    public dl() {
        d = new en(fq.ac, 0, this);
        h = eq.ae - 20;
        i = 17;
        if (eq.I) {
            d.a(h, i, dg.N, "");
        }
    }

    public void b() {
        if (!eq.I) {
            dl.d.a = fq.ac;
        }
    }

    public void a() {
        s.c("goi ham co truyen lastScreen");
    }

    public void a(de de2) {
        g = 10;
        if (cx.s.c_(6, 2)) {
            this.a = 2;
        }
        if (eq.I) {
            dw.ac = 1;
            dw dw2 = this.g();
            dw2.b();
            dw.aC = 0;
            this.gT = d;
        } else {
            dw.ac = 0;
        }
        super.a();
        eq.b.aV = de2;
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (this.aV == null || this.aV == eq.b || eq.b == eq.B) {
                    eq.e.a();
                } else {
                    this.aV.a(this.aV.aV);
                }
                if (!cx.s.c_(4, 9)) break;
                cx.s.d();
                cx.s.e();
            }
        }
    }

    public void a(t t2) {
        this.b.b();
        this.b = t2;
    }

    public void b(n n2) {
        dw dw2 = this.g();
        eq.a(n2);
        dw.a().a(n2, dw2.Z, this.a, this.b, dw2.S);
        dw2.b(n2);
        eq.a(n2);
        if (!eq.t.a && eq.x == null && eq.y == null && eq.b == this) {
            if (eq.I) {
                super.k(n2);
            } else if (dw.ac == 0) {
                this.l(n2);
            } else {
                dw2.l(n2);
            }
        } else {
            g = 10;
        }
        if (cx.s.a >= 0 && !eq.t.a && eq.x == null && eq.y == null && dw2.a != 0) {
            cx.s.a(n2, null, dw2.a);
        }
    }

    public void h() {
        if (this.aV == eq.e) {
            this.aV.h();
        }
        dw dw2 = this.g();
        if (!eq.t.a && eq.x == null && eq.b == this) {
            dw2.h();
        }
        if (eq.t.a || eq.x != null) {
            g = 10;
        } else if (g > 0) {
            --g;
        }
    }

    private dw g() {
        return (dw)this.b.a(this.a);
    }

    public void a_() {
        if (eq.t.a || eq.x != null || eq.y != null) {
            return;
        }
        if (dw.ac == 0) {
            g = 10;
            this.gS = null;
            this.gU = null;
            this.gT = d;
            int n2 = this.a--;
            if (eq.ax[2]) {
                eq.o();
                if (ek.bR) {
                    ek.bo = null;
                    ek.bn = null;
                    ek.bp = null;
                    ek.bR = false;
                }
            } else if (eq.ax[8]) {
                ++this.a;
                eq.o();
                if (ek.bR) {
                    ek.bo = null;
                    ek.bn = null;
                    ek.bp = null;
                    ek.bR = false;
                }
            } else if (eq.ax[4] || eq.ax[6]) {
                eq.o();
                eq.n();
                this.f();
            }
            this.a = this.a(this.a, this.b.a() - 1, true);
            if (n2 != this.a) {
                de.aX.c = 0;
            }
            dw dw2 = this.g();
            if (dw2.a == 7 || dw2.a == 11) {
                dw2.b();
            }
            if (cx.s.c_(3, 8)) {
                if (dw2.a == 1) {
                    dw2.b();
                    cx.s.d();
                    cx.s.e();
                }
            } else if (cx.s.c_(7, 9)) {
                if (dw2.a == 3) {
                    dw2.b();
                    cx.s.d();
                    cx.s.e();
                }
            } else if (cx.s.c_(9, 1) && dw2.a == 4) {
                dw2.b();
                ++cx.s.b;
                cx.s.e();
            }
            super.a_();
        } else {
            dw dw3 = this.g();
            if (!eq.t.a && eq.x == null) {
                dw3.a_();
            }
        }
    }

    public void b_() {
        if (eq.t.a || eq.x != null || eq.y != null) {
            return;
        }
        dw dw2 = this.g();
        if (dw2.a == 10 && ek.bC != 0) {
            return;
        }
        if (eq.b(dw.a().D, dw.a().E + eq.af / 5, dw.aa + dw.ab * 2, dw.aa * this.b.a())) {
            int n2 = (eq.aq - (dw.a().E + eq.af / 5)) / dw.aa;
            if ((n2 = this.a(n2, this.b.a() - 1, false)) != this.a) {
                if (ek.bR) {
                    ek.bo = null;
                    ek.bn = null;
                    ek.bp = null;
                    ek.bR = false;
                }
                g = 10;
                this.a = n2;
                this.f();
                dw2 = this.g();
                if (cx.s.c_(3, 8)) {
                    if (dw2.a == 1) {
                        cx.s.d();
                        cx.s.e();
                    }
                } else if (cx.s.c_(7, 9)) {
                    if (dw2.a == 3) {
                        cx.s.d();
                        cx.s.e();
                    }
                } else if (cx.s.c_(9, 1) && dw2.a == 4) {
                    ++cx.s.b;
                    cx.s.e();
                }
                r.b(41, r.b);
            }
            eq.aa = false;
        }
        dw2.b_();
        super.b_();
    }

    public void f() {
        dw.ac = 1;
        dw dw2 = this.g();
        dw2.b();
    }

    public void b(int n2) {
        dw dw2 = this.g();
        dw2.b_(n2);
        super.b(n2);
    }

    public void b(t t2) {
    }

    static {
        g = 0;
    }
}

