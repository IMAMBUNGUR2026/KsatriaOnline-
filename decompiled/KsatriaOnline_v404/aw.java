/*
 * Decompiled with CFR 0.152.
 */
public class aw {
    public static byte a = (byte)49;
    public static byte b = (byte)50;
    public static int c = 51;
    public static String[] d;
    public static byte[] e;
    public static byte[] f;
    public String g;
    public String h;
    public String i;
    public bf[] j;
    public String[] k;
    public String[] l;
    public int[] m;
    public int[] n;
    public int o;
    public int p;
    public long q;
    public static ad r;
    public int s = 60;
    public int t;
    public int u;
    public short v;
    public static fd w;
    int x = 16;
    public byte y = 0;
    public byte z = 0;
    public byte A = 0;
    public byte B;
    public byte C = 0;
    public byte D = 0;
    public long E = 0L;
    public byte F = 0;
    public byte G = 0;
    public int H = -1;
    public long I = -1L;
    public byte J = 0;
    public boolean K = false;
    public String[] L = new String[]{"", ""};
    public t M = new t("EffectSkill moreContenGem");
    public int N;
    public byte O;
    public static final byte P = 0;
    public static final byte Q = 1;
    public static final byte R = 2;
    public static final byte S = 6;
    public int T;
    public int U = 0;
    public int V;
    public int W;
    public int X;
    public int Y;
    public byte Z;
    public int aa;
    public int ab;
    public int ac;
    public String ad = "";
    public byte ae = (byte)-1;
    public byte af = 0;
    public String ag = "";
    public static o ah;
    public static t ai;
    public static t aj;
    public static t ak;
    public static t al;
    public static t am;
    public static t an;
    public static t ao;
    public static o ap;
    public static o aq;
    public static o ar;
    public static o as;
    public static o at;
    public static o au;
    public static o av;
    public static o aw;
    public static byte[] ax;
    public byte ay = 0;
    public aw az;
    public static byte[] aA;

    public boolean a() {
        return s.a() / 1000L - this.I > (long)this.H;
    }

    public boolean b() {
        return this.H != -1;
    }

    public long c() {
        return s.a() - this.I;
    }

    public static boolean a(int n2) {
        return n2 >= 8 && n2 <= 11;
    }

    public void a(short[] sArray) {
    }

    public static boolean b(int n2) {
        return n2 > 22 && n2 < 33;
    }

    public void a(n n2, int n3, int n4, int n5, int n6, int n7) {
        fi fi2 = null;
        if (this.g == null) {
            if (this.f()) {
                return;
            }
        } else {
            int n8;
            if (this.U > 0) {
                n8 = this.U;
                if (this.U >= 20 && this.U < 30) {
                    n8 = 6;
                } else if (this.U >= 30 && this.U < 40) {
                    n8 = 7;
                } else if (this.U >= 40 && this.U < 50) {
                    n8 = 8;
                }
                n2.a(ey.hn, 0, (n8 - 1) * 32, n5 - 1, n5 - 1, 2, n3 - (n5 - 1) / 2, n4 - (n5 - 1) / 2, 0, true);
            }
            if (this.u == 11) {
                if (this.af > 0) {
                    n2.a(ey.hn, 0, 0, n5 - 1, n5 - 1, 2, n3 - (n5 - 1) / 2, n4 - (n5 - 1) / 2, 0, true);
                }
                if (this.ae >= 0 && this.ae < ez.l.length && this.t >= 0 && this.t < ez.l[this.ae].length) {
                    ez.e(this.ae, this.t).b(n2, n3, n4, 0, 0);
                }
                return;
            }
            if (this.u == 6) {
                if (this.q <= 0L) {
                    n2.a(ey.hn, 0, 0, n5 - 1, n5 - 1, 2, n3 - (n5 - 1) / 2, n4 - (n5 - 1) / 2, 0, true);
                }
                ez.e(5, this.t).b(n2, n3, n4, 0, 0);
                return;
            }
            if (this.u == 5) {
                fi2 = ca.f((short)this.t);
            } else if (this.u == 4) {
                fi2 = ca.e((short)this.t);
            } else if (this.u == 3) {
                fi2 = ca.d((short)this.t);
            } else if (this.u == 7) {
                fi2 = ca.g((short)this.t);
            } else if (this.u == 8) {
                fi2 = ca.i((short)this.V);
            } else if (this.u == 9) {
                fi2 = ca.k((short)this.t);
            }
            if (this.u != 6) {
                if (fi2 != null && fi2.a != null) {
                    if (p.b(fi2.a.a) / 18 == 3) {
                        if (eq.at % 6 == 0) {
                            n8 = ax.length;
                            if (n8 == 0) {
                                n8 = 1;
                            }
                            this.ay = (byte)((this.ay + 1) % n8);
                        }
                        n2.a(fi2.a, 0, ax[this.ay] * 18, 18, 18, 0, n3, n4, 3, true);
                    } else {
                        n2.a(fi2.a, n3, n4, 3, true);
                    }
                } else {
                    n2.a(ey.hi, 0, eq.at % 12 * 16, 16, 16, 0, n3, n4, 3, true);
                }
            }
            if (this.u == 3 && this.A > 0) {
                n8 = this.A;
                if (this.ab == 7) {
                    n8 = this.A / 2;
                }
                r.a(n3, n4, n8, n5 - 4, n2, n6);
            }
        }
        if (this.N > 1) {
            m.J.a(n2, this.N + "", n3 + n5 / 2 - 1 - n7, n4 + n5 / 2 - 9 - n7, 1, true);
        }
        if (this.C > 0) {
            n2.a(ey.hq, n3 + 4, n4 + 3, 0, true);
        }
        if (this.u == 3) {
            if (this.p > 0) {
                this.d();
            }
            if (this.b()) {
                this.e();
            }
        }
    }

    public void b(n n2, int n3, int n4, int n5, int n6, int n7) {
        fi fi2 = null;
        if (this.g == null) {
            if (this.f()) {
                return;
            }
        } else {
            int n8;
            if (this.U > 0) {
                n8 = this.U;
                if (this.U >= 20 && this.U < 30) {
                    n8 = 6;
                } else if (this.U >= 30 && this.U < 40) {
                    n8 = 7;
                } else if (this.U >= 40 && this.U < 50) {
                    n8 = 8;
                }
                n2.a(ey.hn, 0, (n8 - 1) * 32, n5 - 1, n5 - 1, 2, n3 - (n5 - 1) / 2, n4 - (n5 - 1) / 2, 0, true);
            }
            if (this.u == 11) {
                if (this.af > 0) {
                    n2.a(ey.hn, 0, 0, n5 - 1, n5 - 1, 2, n3 - (n5 - 1) / 2, n4 - (n5 - 1) / 2, 0, true);
                }
                if (this.ae >= 0 && this.ae < ez.l.length && this.t >= 0 && this.t < ez.l[this.ae].length) {
                    ez.e(this.ae, this.t).b(n2, n3, n4, 0, 0);
                }
                return;
            }
            if (this.u == 6) {
                if (this.q <= 0L) {
                    n2.a(ey.hn, 0, 0, n5 - 1, n5 - 1, 2, n3 - (n5 - 1) / 2, n4 - (n5 - 1) / 2, 0, true);
                }
                ez.e(5, this.t).b(n2, n3, n4, 0, 0);
                return;
            }
            if (this.u == 5) {
                fi2 = ca.f((short)this.t);
            } else if (this.u == 4) {
                fi2 = ca.e((short)this.t);
            } else if (this.u == 3) {
                fi2 = ca.d((short)this.t);
            } else if (this.u == 7) {
                fi2 = ca.g((short)this.t);
            } else if (this.u == 8) {
                fi2 = ca.i((short)this.V);
            } else if (this.u == 9) {
                fi2 = ca.k((short)this.t);
            }
            if (this.u != 6) {
                if (fi2 != null && fi2.a != null) {
                    if (p.b(fi2.a.a) / 18 == 3) {
                        if (eq.at % 6 == 0) {
                            n8 = ax.length;
                            if (n8 == 0) {
                                n8 = 1;
                            }
                            this.ay = (byte)((this.ay + 1) % n8);
                        }
                        n2.a(fi2.a, 0, ax[this.ay] * 18, 18, 18, 0, n3, n4, 3, true);
                    } else {
                        n2.a(fi2.a, n3, n4, 3, true);
                    }
                } else {
                    n2.a(ey.hi, 0, eq.at % 12 * 16, 16, 16, 0, n3, n4, 3, true);
                }
            }
            if (this.u == 3 && this.A > 0) {
                n8 = this.A;
                if (this.ab == 7) {
                    n8 = this.A / 2;
                }
                r.a(n3, n4, n8, n5 - 4, n2, n6);
            }
        }
        if (this.C > 0) {
            n2.a(ey.hq, n3 + 4, n4 + 3, 0, true);
        }
        if (this.u == 3) {
            if (this.p > 0) {
                this.d();
            }
            if (this.b()) {
                this.e();
            }
        }
    }

    public void c(n n2, int n3, int n4, int n5, int n6, int n7) {
        fi fi2 = null;
        if (this.g == null) {
            if (this.f()) {
                return;
            }
        } else {
            int n8;
            if (this.U > 0) {
                n8 = this.U;
                if (this.U >= 20 && this.U < 30) {
                    n8 = 6;
                } else if (this.U >= 30 && this.U < 40) {
                    n8 = 7;
                } else if (this.U >= 40 && this.U < 50) {
                    n8 = 8;
                }
                n2.a(ey.hn, 0, (n8 - 1) * 32, n5 - 1, n5 - 1, 2, n3 - (n5 - 1) / 2, n4 - (n5 - 1) / 2, 0, true);
            }
            if (this.u == 11) {
                if (this.af > 0) {
                    n2.a(ey.hn, 0, 0, n5 - 1, n5 - 1, 2, n3 - (n5 - 1) / 2, n4 - (n5 - 1) / 2, 0, true);
                }
                if (this.ae >= 0 && this.ae < ez.l.length && this.t >= 0 && this.t < ez.l[this.ae].length) {
                    ez.e(this.ae, this.t).b(n2, n3, n4, 0, 0);
                }
                return;
            }
            if (this.u == 6) {
                if (this.q <= 0L) {
                    n2.a(ey.hn, 0, 0, n5 - 1, n5 - 1, 2, n3 - (n5 - 1) / 2, n4 - (n5 - 1) / 2, 0, true);
                }
                ez.e(5, this.t).b(n2, n3, n4, 0, 0);
                return;
            }
            if (this.u == 5) {
                fi2 = ca.f((short)this.t);
            } else if (this.u == 4) {
                fi2 = ca.e((short)this.t);
            } else if (this.u == 3) {
                fi2 = ca.d((short)this.t);
            } else if (this.u == 7) {
                fi2 = ca.g((short)this.t);
            } else if (this.u == 8) {
                fi2 = ca.i((short)this.V);
            } else if (this.u == 9) {
                fi2 = ca.k((short)this.t);
            }
            if (this.u != 6) {
                if (fi2 != null && fi2.a != null) {
                    if (p.b(fi2.a.a) / 18 == 3) {
                        if (eq.at % 10 == 0) {
                            n8 = ax.length;
                            if (n8 == 0) {
                                n8 = 1;
                            }
                            this.ay = (byte)((this.ay + 1) % n8);
                        }
                        n2.a(fi2.a, 0, ax[this.ay] * 18, 18, 18, 0, n3, n4, 3, true);
                    } else {
                        n2.a(fi2.a, n3, n4, 3, true);
                    }
                } else {
                    n2.a(ey.hi, 0, eq.at % 12 * 16, 16, 16, 0, n3, n4, 3, true);
                }
            }
            if (this.u == 3 && this.A > 0) {
                n8 = this.A;
                if (this.ab == 7) {
                    n8 = this.A / 2;
                }
                r.a(n3, n4, n8, n5 - 4, n2, n6);
            }
        }
        if (this.C > 0) {
            n2.a(ey.hq, n3 + 4, n4 + 3, 0, true);
        }
        if (this.u == 3) {
            if (this.p > 0) {
                this.d();
            }
            if (this.b()) {
                this.e();
            }
        }
    }

    public void d() {
        if ((eq.au - this.E) / 1000L >= 60L && !this.b()) {
            this.E += 60000L;
            --this.p;
            if (this.l != null) {
                this.l[0] = this.p > 0 ? (this.ab == 14 ? fq.gS + dg.a(this.p) : fq.k + dg.a(this.p)) : "";
            }
        }
    }

    public void e() {
        if ((eq.au - this.E) / 1000L >= 60L) {
            this.E += 60000L;
            int n2 = (int)((long)this.H - this.c() / 60000L);
            if (this.l != null) {
                this.l[0] = n2 > 0 ? (this.ab == 14 ? fq.gS + dg.a(n2) : fq.k + dg.a(n2)) : "";
            }
        }
    }

    public boolean f() {
        if (this.g == null) {
            fl fl2 = fl.a(this.v);
            if (fl2 != null && fl2.c != null) {
                this.a(fl2);
                return false;
            }
            fl.a(this.v);
            eq.a(fq.aN);
            return true;
        }
        return false;
    }

    public void a(fl fl2) {
        this.g = fl2.c;
        this.t = fl2.b;
        this.ab = fl2.f;
        if (this.j == null) {
            bf[] bfArray = new bf[fl2.i.length];
            for (int i2 = 0; i2 < fl2.i.length; ++i2) {
                bfArray[i2] = new bf(i2, fl2.i[i2]);
            }
            this.j = bfArray;
            this.g();
        }
    }

    public void g() {
        int n2;
        int n3 = 0;
        for (n2 = 0; n2 < this.j.length; ++n2) {
            bf bf2 = this.j[n2];
            if (bf2.b <= 0) continue;
            ++n3;
        }
        this.k = new String[n3];
        this.m = new int[n3];
        n3 = 0;
        n2 = m.s.a(this.g);
        if (n2 > this.s - 10) {
            this.s = n2 + 10;
        }
        for (int i2 = 0; i2 < this.j.length; ++i2) {
            bf bf3 = this.j[i2];
            if (bf3.b <= 0) continue;
            this.k[n3] = d[i2] + ": " + bf3.b;
            if (f[i2] == 1) {
                int n4 = n3;
                this.k[n4] = this.k[n4] + "%";
            }
            this.m[n3] = e[i2];
            n2 = m.w.a(this.k[n3]);
            if (n2 > this.s - 10) {
                this.s = n2 + 10;
            }
            ++n3;
        }
        if (this.s > 200 && eq.I) {
            this.s = 130;
        }
        this.i();
    }

    public void h() {
        int n2;
        Object object;
        int n3;
        if (this.g == null) {
            this.g = null;
            return;
        }
        int n4 = this.j.length;
        t t2 = new t("EffectSkill tem");
        for (n3 = 0; n3 < this.j.length; ++n3) {
            bf bf2 = this.j[n3];
            if (f[bf2.a] == 4) {
                object = new ff(bf2.b, n3);
                this.M.a(object);
                continue;
            }
            if (!aw.e(f[bf2.a])) continue;
            t2.a(bf2);
        }
        n4 = t2.a();
        this.k = new String[n4];
        this.m = new int[n4];
        n3 = m.s.a(this.g);
        if (n3 > this.s - 10) {
            this.s = n3 + 10;
        }
        for (n2 = 0; n2 < n4; ++n2) {
            object = (bf)t2.a(n2);
            if (((bf)object).b == 0) {
                this.k[n2] = d[((bf)object).a];
            } else if (this.ab == 14) {
                this.k[n2] = ((bf)object).c > 0 ? d[((bf)object).a] + ": " + aw.a((int)f[((bf)object).a], ((bf)object).b) + "-" + ((bf)object).c : d[((bf)object).a] + ": " + aw.a((int)f[((bf)object).a], ((bf)object).b);
            } else {
                this.k[n2] = d[((bf)object).a] + ": " + (((bf)object).a == 70 ? bg.a((long)((bf)object).b) : aw.a((int)f[((bf)object).a], ((bf)object).b));
                if (((bf)object).a == 70) {
                    this.F = 1;
                }
            }
            this.m[n2] = e[((bf)object).a];
            n3 = m.w.a(this.k[n2]);
            if (n3 <= this.s - 10) continue;
            this.s = n3 + 10;
        }
        n2 = 0;
        if (this.p > 0) {
            ++n2;
        }
        boolean bl2 = this.b();
        int n5 = (int)((long)this.H - this.c() / 60000L);
        if (n5 <= 0) {
            bl2 = false;
        }
        if (bl2) {
            ++n2;
        }
        if (this.q > 0L) {
            ++n2;
        }
        if (this.u == 3 && this.T < 4 && this.T > -1) {
            ++n2;
        }
        if (this.ab != 14 && this.ac > 0) {
            ++n2;
        }
        if (n2 > 0) {
            this.l = new String[n2];
            this.n = new int[n2];
            n2 = 0;
            if (this.p > 0) {
                this.n[n2] = 6;
                this.l[n2] = this.ab == 14 ? fq.gS + dg.a(this.p) : fq.k + dg.a(this.p);
                n3 = m.w.a(this.l[n2]);
                if (n3 > this.s - 10) {
                    this.s = n3 + 10;
                }
                ++n2;
            }
            if (bl2) {
                this.n[n2] = 6;
                this.l[n2] = fq.k + dg.a(n5);
                ++n2;
            }
            if (this.u == 3 && this.T < 4 && this.T > -1) {
                this.l[n2] = "[" + fq.hu[this.T] + "]";
                this.n[n2] = this.T == cx.g.bK ? 0 : 6;
                ++n2;
            }
            if (this.q > 0L) {
                this.l[n2] = fq.bt + ": " + this.q + this.j();
                this.n[n2] = 2;
                ++n2;
            }
            if (this.ab != 14 && this.ac > 0) {
                this.l[n2] = fq.cc + this.ac;
                this.n[n2] = 0;
                n3 = m.w.a(this.l[n2]);
                if (n3 > this.s - 10) {
                    this.s = n3 + 10;
                }
            }
        } else {
            this.l = null;
            this.n = null;
        }
        if (this.s > 200 && eq.I) {
            this.s = 130;
        }
        this.i();
    }

    public void i() {
        Object object;
        int n2;
        if (this.k == null || this.k != null && this.k.length == 1 || this.k.length == 0) {
            return;
        }
        if (this.u != 3) {
            return;
        }
        int n3 = this.s;
        t t2 = new t();
        String string = this.k[0];
        int n4 = this.m[0];
        for (n2 = 1; n2 < this.k.length; ++n2) {
            object = m.w.b(this.k[n2], n3);
            for (int i2 = 0; i2 < ((String[])object).length; ++i2) {
                aj aj2 = new aj(object[i2], (byte)this.m[n2]);
                t2.a(aj2);
            }
        }
        this.k = new String[t2.a() + 1];
        this.m = new int[t2.a() + 1];
        this.k[0] = string;
        this.m[0] = n4;
        for (n2 = 0; n2 < t2.a(); ++n2) {
            object = (aj)t2.a(n2);
            this.k[n2 + 1] = object.a;
            this.m[n2 + 1] = object.b;
        }
    }

    public static String a(int n2, int n3) {
        if (n2 == 1) {
            if (n3 % 100 == 0) {
                return n3 / 100 + "%";
            }
            if (n3 % 10 == 0) {
                return n3 / 100 + "." + n3 % 100 / 10 + "%";
            }
            return n3 / 100 + "." + n3 % 100 / 10 + "" + n3 % 10 + "%";
        }
        if (n2 == 2) {
            return n3 / 1000 + "," + n3 % 1000 / 100 + "s";
        }
        if (n2 == 3) {
            return n3 + "$";
        }
        if (n2 == 4) {
            return " ";
        }
        if (n2 == 6) {
            return n3 + " " + fq.cl;
        }
        if (n2 == 7) {
            return "";
        }
        return "" + n3;
    }

    public String j() {
        String string = " " + fq.cl;
        if (this.Z == 1) {
            string = " " + fq.cm;
        }
        return string;
    }

    public static aw a(int n2, short s2, t t2) {
        for (int i2 = 0; i2 < t2.a(); ++i2) {
            aw aw2 = (aw)t2.a(i2);
            if (aw2.V != s2 || aw2.u != n2) continue;
            return aw2;
        }
        return null;
    }

    public static aw a(int n2, short s2) {
        for (int i2 = 0; i2 < ai.a(); ++i2) {
            aw aw2 = (aw)ai.a(i2);
            if (aw2.V != s2 || aw2.u != n2) continue;
            return aw2;
        }
        return null;
    }

    public static aw b(int n2, short s2) {
        for (int i2 = 0; i2 < aj.a(); ++i2) {
            aw aw2 = (aw)aj.a(i2);
            if (aw2.V != s2 || aw2.u != n2) continue;
            return aw2;
        }
        return null;
    }

    public static bg c(int n2) {
        bg bg2 = null;
        bg2 = (bg)fl.X.a(n2 + "");
        if (bg2 != null) {
            return bg2;
        }
        return null;
    }

    public static void d(int n2) {
        bg bg2 = new bg();
        fl.X.a("" + n2, bg2);
        gq.a().h((short)n2);
    }

    public boolean k() {
        return false;
    }

    public void a(int n2, String string, int n3, int n4, long l2, byte by2, String string2, int n5, byte by3, short s2, byte by4, byte by5) {
        this.g = string;
        this.t = n3;
        this.V = n2;
        this.u = n4;
        this.q = l2;
        this.Z = by2;
        this.Y = n5;
        this.y = by4;
        this.z = by5;
        this.h = string2;
        this.B = by3;
        if (string2 != null) {
            this.a(string2);
        }
        this.D = (byte)2;
    }

    public void a(String string, int n2, int n3, long l2, byte by2, String string2, int n4, byte by3, short s2, byte by4, byte by5) {
        this.g = string;
        this.t = n2;
        this.u = n3;
        this.q = l2;
        this.Z = by2;
        this.Y = n4;
        this.y = by4;
        this.z = by5;
        this.h = string2;
        this.B = by3;
        if (string2 != null) {
            this.a(string2);
        }
        this.D = (byte)2;
    }

    public void a(String string) {
        int n2;
        this.s = 86;
        if (dw.al > 0) {
            this.s = dw.al - 5;
        }
        this.k = m.w.b(string, this.s - 5);
        if (dw.al == 0 && ((this.k.length + 1) * eq.aj > eq.af / 4 * 3 || m.p.a(this.g) > 70)) {
            this.s = 120;
            this.k = m.w.b(string, this.s - 5);
        }
        this.m = new int[this.k.length];
        for (n2 = 0; n2 < this.m.length; ++n2) {
            this.m[n2] = 0;
        }
        n2 = 0;
        if (this.q > 0L) {
            ++n2;
        }
        if (n2 > 0) {
            this.l = new String[n2];
            this.n = new int[n2];
            if (this.q > 0L) {
                this.l[n2 - 1] = fq.bt + ": " + bg.a(this.q) + this.j();
                this.n[n2 - 1] = 2;
            }
        } else {
            this.l = null;
            this.n = null;
        }
        if (this.s > 200 && eq.I) {
            this.s = 120;
        }
        this.i();
    }

    public static boolean e(int n2) {
        for (int i2 = 0; i2 < aA.length; ++i2) {
            if (n2 != aA[i2]) continue;
            return false;
        }
        return true;
    }

    public void f(int n2) {
        this.U = n2;
    }

    public void a(int n2, int n3, int n4) {
        this.j = new bf[n2];
        for (int i2 = 0; i2 < n2; ++i2) {
            this.j[i2] = new bf(n4, n3);
        }
    }

    static {
        r = new ad();
        ah = new o();
        ai = new t("Item VecInvetoryPlayer");
        aj = new t("Item VecChestPlayer");
        ak = new t("Item VecPetContainer");
        al = new t("Item VecClanInvetory");
        am = new t("Item VecLotteryReward");
        an = new t("Item Sell");
        ao = new t("Item Sell in store");
        ap = new o();
        aq = new o();
        ar = new o();
        as = new o();
        at = new o();
        au = new o();
        av = new o();
        aw = new o();
        ax = new byte[]{0, 1, 2, 1};
    }
}

