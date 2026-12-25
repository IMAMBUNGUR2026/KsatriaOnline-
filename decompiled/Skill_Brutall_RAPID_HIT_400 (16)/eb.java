/*
 * Decompiled with CFR 0.152.
 */
public final class eb
extends bw {
    public byte am;
    public byte an;
    public int ao;
    public short ap;
    public int aq;
    private int aw;
    public short ar;
    public short as;
    private short ax;
    private short ay;
    private short az;
    private short aA;
    public short at;
    public cz au;
    public short[] av;
    private boolean aB;

    public eb() {
    }

    public eb(int n2, String object, int n3, int n4, int n5, int n6, cz[] czArray, int n7, short s2, int n8, byte by2, byte by3) {
        this.i = object;
        this.g = object;
        this.t = n3;
        this.O = n2;
        this.z = 0;
        if (this.z > 0) {
            this.g = String.valueOf(this.g) + " +" + this.z;
        }
        this.N = n4;
        this.M = n5;
        this.u = 9;
        this.j = czArray;
        this.R = 14;
        this.v = (short)-1;
        this.q = 0L;
        this.S = s2;
        this.x = 0;
        this.y = 0;
        this.p = 0;
        this.D = this.p > 0 ? fu.ak : 0L;
        this.Q = 0;
        this.ao = n8;
        if ((et)s.b.a("" + by3) != null) {
            this.aB = true;
        }
        this.an = by2;
        this.am = by3;
        if (this.j != null && this.j.length > 0 || this.q > 0L || this.D > 0L) {
            if (this.j != null && this.j.length > 0) {
                ak.a(czArray);
            }
            this.d();
        }
        this.C = (byte)10;
        if (this.j != null && this.j.length > 0) {
            n2 = 0;
            while (n2 < this.j.length) {
                object = this.j[n2];
                if (((cz)object).a <= 6 && ((cz)object).b > 0) {
                    this.au = object;
                }
                ++n2;
            }
        }
    }

    public final void a(int n2, short s2, short s3, short s4, short s5, short s6, short s7, short s8, short s9) {
        this.aq = n2;
        this.ar = s2;
        this.as = s7;
        this.aA = s3;
        this.az = s4;
        this.ay = s5;
        this.ax = s6;
        this.at = s8;
        this.ap = s9;
        this.av = new short[4];
        this.av[0] = this.aA;
        this.av[1] = this.az;
        this.av[2] = this.ay;
        this.av[3] = this.ax;
    }

    public final void a(bx bx2, int n2, int n3, int n4, int n5, int n6) {
        super.a(bx2, n2, n3, n4, n5, n6);
    }

    public final void b(bx bx2, int n2, int n3, int n4, int n5) {
        fe fe2 = bk.l(this.am);
        if (this.aB) {
            if (fe2.a != null) {
                fb fb2;
                int n6 = 0;
                eb eb2 = this;
                Object object = new et();
                Object object2 = (et)s.b.a("" + eb2.am);
                if (object2 != null) {
                    object = object2;
                }
                if ((fb2 = (fb)((et)object).a(0)) != null && fb2.a <= -5) {
                    n6 = 15;
                }
                bx2.a(fa.db, n2, n3 + 10, 3);
                int n7 = n3 + n6;
                int n8 = n2;
                object2 = fe2;
                object = bx2;
                eb2 = this;
                Object object3 = new et();
                et et2 = (et)s.b.a("" + eb2.am);
                if (et2 != null) {
                    object3 = et2;
                }
                if (((et)object3).c() != 0) {
                    try {
                        object3 = (fb)((et)object3).a(0);
                        if (object3 != null && (et2 = (et)s.b.a("" + eb2.am)) != null && object2 != null && ((fe)object2).a != null) {
                            ((fb)object3).a((bx)object, ((fb)object3).a(eb2.aw, 0, 0), n8, n7, 0, ((fe)object2).a);
                        }
                    }
                    catch (Exception exception) {}
                }
                eb2 = this;
                object = new et();
                object2 = (et)s.b.a("" + eb2.am);
                if (object2 != null) {
                    object = object2;
                }
                fb fb3 = null;
                if (((et)object).c() > 0) {
                    fb3 = (fb)((et)object).a(0);
                    eb2.aw = (byte)((eb2.aw + 1) % fb3.a((int)0, (int)0).a.length);
                }
                return;
            }
        } else {
            if (this.ao != 2) {
                bx2.a(fa.db, n2, n3 + 10, 3);
                n3 -= 10;
            }
            if (fe2.a != null) {
                int n9 = aq.b(fe2.a.a) / this.an;
                int n10 = aq.a(fe2.a.a) / 2;
                bx2.a(fe2.a, n10 * (this.a(n5) / 3), n9 * (this.a(n5) % 3), n10, n9, 0, n2, n3 + n4, 33);
            }
        }
    }

    private int a(int n2) {
        switch (this.ao) {
            case 0: {
                return s.f[n2][0][fu.aj % s.f[n2][0].length];
            }
            case 1: {
                return s.e[n2][0][fu.aj % s.e[n2][0].length];
            }
            case 2: {
                return s.d[n2][0][fu.aj % s.d[n2][0].length];
            }
            case 3: {
                return s.g[n2][0][fu.aj % s.g[n2][0].length];
            }
        }
        return s.c[n2][0][fu.aj % s.c[n2][0].length];
    }
}

