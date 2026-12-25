/*
 * Decompiled with CFR 0.152.
 */
public final class e {
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private int h;
    public int a;
    private int i;
    public int b;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int[] o = new int[3];
    private boolean p;
    private boolean q;
    private int r;
    private et s;
    private bt t = null;
    private int u;
    private int v;

    public e(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9, et et2) {
        this.g = n2;
        this.h = n3;
        this.c = n4;
        this.e = n5;
        this.d = n6;
        this.f = n7;
        this.a = n9;
        this.j = n8;
        this.s = et2;
    }

    public final void a() {
        int n2;
        bt bt2;
        e e2 = this;
        if (e2.r != 0 && !e2.p) {
            e2.i += e2.r / 100;
            if (e2.i < 0) {
                e2.i = 0;
            } else if (e2.i > e2.j) {
                e2.i = e2.j;
            } else {
                e2.b = e2.i;
            }
            e2.r = e2.r * 9 / 10;
            if (e2.r < 100 && e2.r > -100) {
                e2.r = 0;
            }
        }
        if (e2.b != e2.i && !e2.p) {
            e2.u = e2.i - e2.b << 2;
            e2.v += e2.u;
            e2.b += e2.v >> 4;
            e2.v &= 0xF;
        }
        e2 = this;
        boolean bl2 = false;
        if (fu.al[2] || fu.al[4]) {
            bl2 = true;
            --e2.a;
            if (e2.a < 0) {
                e2.a = e2.f - 1;
            }
            fu.c(2);
            fu.c(4);
        } else if (fu.al[8] || fu.al[6]) {
            bl2 = true;
            ++e2.a;
            if (e2.a > e2.f - 1) {
                e2.a = 0;
            }
            fu.c(6);
            fu.c(8);
        }
        if (bl2) {
            e2.i = (e2.a + 1) * e2.d - e2.e / 2;
            if (e2.i > e2.j) {
                e2.i = e2.j;
            }
            if (e2.i < 0) {
                e2.i = 0;
            }
            if (e2.a == e2.f - 1 || e2.a == 0) {
                e2.b = e2.i;
            }
        }
        if (fu.am[5] && e2.s != null && (bt2 = (bt)e2.s.a(e2.a)) != null) {
            if (bt2.c == null) {
                if (bt2.d != null) {
                    bt2.d.a((int)bt2.e, bt2.f);
                } else {
                    fu.a.a_(bt2.e, bt2.f);
                }
            }
            fu.m();
            fu.l();
        }
        if (fu.R) {
            if (!e2.p && fu.a(e2.g, e2.h, e2.c, e2.e)) {
                int n3 = 0;
                while (n3 < e2.o.length) {
                    e2.o[0] = fu.ag;
                    ++n3;
                }
                e2.n = fu.ag;
                e2.p = true;
                e2.q = e2.r != 0;
                e2.r = 0;
            } else if (e2.p) {
                int n4;
                ++e2.l;
                if (e2.l > 5 && e2.n == fu.ag && !e2.q) {
                    e2.n = -1000;
                    e2.a = (e2.i + fu.ag - e2.h) / e2.d;
                }
                if ((n4 = fu.ag - e2.o[0]) != 0 && e2.a != -1) {
                    e2.a = -1;
                }
                n2 = e2.o.length - 1;
                while (n2 > 0) {
                    e2.o[n2] = e2.o[n2 - 1];
                    --n2;
                }
                e2.o[0] = fu.ag;
                e2.i -= n4;
                if (e2.i < 0) {
                    e2.i = 0;
                }
                if (e2.i > e2.j) {
                    e2.i = e2.j;
                }
                if (e2.b < 0 || e2.b > e2.j) {
                    n4 /= 2;
                }
                e2.b -= n4;
            }
        }
        if (fu.V && e2.p) {
            int n5 = fu.ag - e2.o[0];
            fu.V = false;
            if (ak.e(n5) < 20 && ak.e(fu.ag - e2.n) < 20 && !e2.q) {
                e2.r = 0;
                e2.i = e2.b;
                e2.n = -1000;
                e2.a = (e2.i + fu.ag - e2.h) / e2.d;
                e2.l = 0;
                e2.m = 5;
            } else if (e2.a != -1 && e2.l > 5) {
                e2.l = 0;
                e2.m = 1;
            } else if (e2.a == -1 && !e2.q) {
                if (e2.b < 0) {
                    e2.i = 0;
                } else if (e2.b > e2.j) {
                    e2.i = e2.j;
                } else {
                    n2 = fu.ag - e2.o[0] + (e2.o[0] - e2.o[1]) + (e2.o[1] - e2.o[2]);
                    n2 = n2 > 10 ? 10 : (n2 < -10 ? -10 : 0);
                    e2.r = -n2 * 100;
                }
            }
            e2.p = false;
            e2.l = 0;
            fu.V = false;
        }
        if (((e)this).k != 0) {
            ((e)this).k >>= 1;
            if (((e)this).k < 0) {
                ((e)this).k = 0;
            }
        }
        if (((e)this).m > 0) {
            --((e)this).m;
            if (((e)this).m == 0 && ((e)this).a >= 0) {
                if (((e)this).s != null && (this = (bt)((e)this).s.a(((e)this).a)) != null) {
                    if (((bt)this).c == null) {
                        if (((bt)this).d != null) {
                            ((bt)this).d.a((int)((bt)this).e, ((bt)this).f);
                        } else {
                            fu.a.a_(((bt)this).e, ((bt)this).f);
                        }
                    }
                    fu.m();
                    fu.l();
                }
                fu.m();
                fu.l();
                fu.W = true;
                fu.T = false;
            }
        }
    }
}

