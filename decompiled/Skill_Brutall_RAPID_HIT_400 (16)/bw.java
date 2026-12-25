/*
 * Decompiled with CFR 0.152.
 */
public class bw {
    public static byte a = (byte)49;
    public static byte b = (byte)50;
    public static int c = 51;
    public static String[] d;
    public static byte[] e;
    public static byte[] f;
    public String g;
    public String h;
    public String i;
    public cz[] j;
    public String[] k;
    public String[] l;
    public int[] m;
    public int[] n;
    public int o;
    public int p;
    public long q;
    public static dg r;
    public int s = 60;
    public int t;
    public int u;
    public short v;
    public static ce w;
    public byte x = 0;
    public byte y = 0;
    public byte z = 0;
    public byte A;
    public byte B = 0;
    public byte C = 0;
    public long D = 0L;
    public byte E = 0;
    public int F = -1;
    public long G = -1L;
    public boolean H = false;
    public String[] I = new String[]{"", ""};
    public et J = new et("EffectSkill moreContenGem");
    public int K;
    public byte L;
    public int M;
    public int N = 0;
    public int O;
    public int P;
    public byte Q;
    public int R;
    public int S;
    public String T = "";
    public static el U;
    public static et V;
    public static et W;
    public static et X;
    public static et Y;
    public static et Z;
    public static et aa;
    public static et ab;
    public static el ac;
    public static el ad;
    public static el ae;
    public static el af;
    public static el ag;
    public static el ah;
    public static el ai;
    public static el aj;
    private static byte[] am;
    private byte an = 0;
    public bw ak;
    public static byte[] al;

    static {
        r = new dg();
        U = new el();
        V = new et("Item VecInvetoryPlayer");
        W = new et("Item VecChestPlayer");
        X = new et("Item VecPetContainer");
        Y = new et("Item VecClanInvetory");
        Z = new et("Item VecLotteryReward");
        aa = new et("Item Sell");
        ab = new et("Item Sell in store");
        ac = new el();
        ad = new el();
        ae = new el();
        af = new el();
        ag = new el();
        ah = new el();
        ai = new el();
        aj = new el();
        byte[] byArray = new byte[4];
        byArray[1] = 1;
        byArray[2] = 2;
        byArray[3] = 1;
        am = byArray;
    }

    private boolean f() {
        return this.F != -1;
    }

    public final long a() {
        return dx.a() - this.G;
    }

    public void a(bx bx2, int n2, int n3, int n4, int n5, int n6) {
        fe fe2 = null;
        if (this.g == null) {
            if (this.b()) {
                return;
            }
        } else {
            int n7;
            if (this.N > 0) {
                n7 = this.N;
                if (this.N >= 20 && this.N < 30) {
                    n7 = 6;
                } else if (this.N >= 30 && this.N < 40) {
                    n7 = 7;
                } else if (this.N >= 40 && this.N < 50) {
                    n7 = 8;
                }
                bx2.a(cg.as, 0, n7 - 1 << 5, n4 - 1, n4 - 1, 2, n2 - (n4 - 1) / 2, n3 - (n4 - 1) / 2, 0);
            }
            if (this.u == 6) {
                if (this.q <= 0L) {
                    bx2.a(cg.as, 0, 0, n4 - 1, n4 - 1, 2, n2 - (n4 - 1) / 2, n3 - (n4 - 1) / 2, 0);
                }
                ak.d(5, this.t).b(bx2, n2, n3, 0, 0);
                return;
            }
            if (this.u == 5) {
                fe2 = bk.f((short)this.t);
            } else if (this.u == 4) {
                fe2 = bk.e((short)this.t);
            } else if (this.u == 3) {
                fe2 = bk.d((short)this.t);
            } else if (this.u == 7) {
                fe2 = bk.g((short)this.t);
            } else if (this.u == 8) {
                fe2 = bk.i((short)this.O);
            } else if (this.u == 9) {
                fe2 = bk.k((short)this.t);
            }
            if (this.u != 6) {
                if (fe2 != null && fe2.a != null) {
                    if (aq.b(fe2.a.a) / 18 == 3) {
                        if (fu.aj % 6 == 0) {
                            n7 = am.length;
                            if (n7 == 0) {
                                n7 = 1;
                            }
                            this.an = (byte)((this.an + 1) % n7);
                        }
                        bx2.a(fe2.a, 0, am[this.an] * 18, 18, 18, 0, n2, n3, 3);
                    } else {
                        bx2.a(fe2.a, n2, n3, 3);
                    }
                } else {
                    bx2.a(cg.an, 0, fu.aj % 12 << 4, 16, 16, 0, n2, n3, 3);
                }
            }
            if (this.u == 3 && this.z > 0) {
                n7 = this.z;
                if (this.R == 7) {
                    n7 = this.z / 2;
                }
                r.a(n2, n3, n7, n4 - 4, bx2, n5);
            }
        }
        if (this.K > 1) {
            o.q.a(bx2, String.valueOf(this.K), n2 + n4 / 2 - 1 - n6, n3 + n4 / 2 - 9 - n6, 1, true);
        }
        if (this.B > 0) {
            bx2.a(cg.av, n2 + 4, n3 + 3, 0);
        }
        if (this.u == 3) {
            if (this.p > 0) {
                this.g();
            }
            if (this.f()) {
                this.h();
            }
        }
    }

    public final void a(bx bx2, int n2, int n3, int n4, int n5) {
        fe fe2 = null;
        if (this.g == null) {
            if (this.b()) {
                return;
            }
        } else {
            int n6;
            if (this.N > 0) {
                n6 = this.N;
                if (this.N >= 20 && this.N < 30) {
                    n6 = 6;
                } else if (this.N >= 30 && this.N < 40) {
                    n6 = 7;
                } else if (this.N >= 40 && this.N < 50) {
                    n6 = 8;
                }
                bx2.a(cg.as, 0, n6 - 1 << 5, n4 - 1, n4 - 1, 2, n2 - (n4 - 1) / 2, n3 - (n4 - 1) / 2, 0);
            }
            if (this.u == 6) {
                if (this.q <= 0L) {
                    bx2.a(cg.as, 0, 0, n4 - 1, n4 - 1, 2, n2 - (n4 - 1) / 2, n3 - (n4 - 1) / 2, 0);
                }
                ak.d(5, this.t).b(bx2, n2, n3, 0, 0);
                return;
            }
            if (this.u == 5) {
                fe2 = bk.f((short)this.t);
            } else if (this.u == 4) {
                fe2 = bk.e((short)this.t);
            } else if (this.u == 3) {
                fe2 = bk.d((short)this.t);
            } else if (this.u == 7) {
                fe2 = bk.g((short)this.t);
            } else if (this.u == 8) {
                fe2 = bk.i((short)this.O);
            } else if (this.u == 9) {
                fe2 = bk.k((short)this.t);
            }
            if (this.u != 6) {
                if (fe2 != null && fe2.a != null) {
                    if (aq.b(fe2.a.a) / 18 == 3) {
                        if (fu.aj % 6 == 0) {
                            n6 = am.length;
                            if (n6 == 0) {
                                n6 = 1;
                            }
                            this.an = (byte)((this.an + 1) % n6);
                        }
                        bx2.a(fe2.a, 0, am[this.an] * 18, 18, 18, 0, n2, n3, 3);
                    } else {
                        bx2.a(fe2.a, n2, n3, 3);
                    }
                } else {
                    bx2.a(cg.an, 0, fu.aj % 12 << 4, 16, 16, 0, n2, n3, 3);
                }
            }
            if (this.u == 3 && this.z > 0) {
                n6 = this.z;
                if (this.R == 7) {
                    n6 = this.z / 2;
                }
                r.a(n2, n3, n6, n4 - 4, bx2, n5);
            }
        }
        if (this.B > 0) {
            bx2.a(cg.av, n2 + 4, n3 + 3, 0);
        }
        if (this.u == 3) {
            if (this.p > 0) {
                this.g();
            }
            if (this.f()) {
                this.h();
            }
        }
    }

    public void c(bx bx2, int n2, int n3, int n4, int n5, int n6) {
        fe fe2 = null;
        if (this.g == null) {
            if (this.b()) {
                return;
            }
        } else {
            int n7;
            if (this.N > 0) {
                n7 = this.N;
                if (this.N >= 20 && this.N < 30) {
                    n7 = 6;
                } else if (this.N >= 30 && this.N < 40) {
                    n7 = 7;
                } else if (this.N >= 40 && this.N < 50) {
                    n7 = 8;
                }
                bx2.a(cg.as, 0, n7 - 1 << 5, n4 - 1, n4 - 1, 2, n2 - (n4 - 1) / 2, n3 - (n4 - 1) / 2, 0);
            }
            if (this.u == 6) {
                if (this.q <= 0L) {
                    bx2.a(cg.as, 0, 0, n4 - 1, n4 - 1, 2, n2 - (n4 - 1) / 2, n3 - (n4 - 1) / 2, 0);
                }
                ak.d(5, this.t).b(bx2, n2, n3, 0, 0);
                return;
            }
            if (this.u == 5) {
                fe2 = bk.f((short)this.t);
            } else if (this.u == 4) {
                fe2 = bk.e((short)this.t);
            } else if (this.u == 3) {
                fe2 = bk.d((short)this.t);
            } else if (this.u == 7) {
                fe2 = bk.g((short)this.t);
            } else if (this.u == 8) {
                fe2 = bk.i((short)this.O);
            } else if (this.u == 9) {
                fe2 = bk.k((short)this.t);
            }
            if (this.u != 6) {
                if (fe2 != null && fe2.a != null) {
                    if (aq.b(fe2.a.a) / 18 == 3) {
                        if (fu.aj % 10 == 0) {
                            n7 = am.length;
                            if (n7 == 0) {
                                n7 = 1;
                            }
                            this.an = (byte)((this.an + 1) % n7);
                        }
                        bx2.a(fe2.a, 0, am[this.an] * 18, 18, 18, 0, n2, n3, 3);
                    } else {
                        bx2.a(fe2.a, n2, n3, 3);
                    }
                } else {
                    bx2.a(cg.an, 0, fu.aj % 12 << 4, 16, 16, 0, n2, n3, 3);
                }
            }
            if (this.u == 3 && this.z > 0) {
                n7 = this.z;
                if (this.R == 7) {
                    n7 = this.z / 2;
                }
                r.a(n2, n3, n7, n4 - 4, bx2, n5);
            }
        }
        if (this.B > 0) {
            bx2.a(cg.av, n2 + 4, n3 + 3, 0);
        }
        if (this.u == 3) {
            if (this.p > 0) {
                this.g();
            }
            if (this.f()) {
                this.h();
            }
        }
    }

    private void g() {
        if ((fu.ak - this.D) / 1000L >= 60L && !this.f()) {
            this.D += 60000L;
            --this.p;
            if (this.l != null) {
                if (this.p > 0) {
                    if (this.R == 14) {
                        this.l[0] = String.valueOf(df.fR) + cf.a(this.p);
                        return;
                    }
                    this.l[0] = String.valueOf(df.k) + cf.a(this.p);
                    return;
                }
                this.l[0] = "";
            }
        }
    }

    private void h() {
        if ((fu.ak - this.D) / 1000L >= 60L) {
            this.D += 60000L;
            int n2 = (int)((long)this.F - this.a() / 60000L);
            if (this.l != null) {
                if (n2 > 0) {
                    if (this.R == 14) {
                        this.l[0] = String.valueOf(df.fR) + cf.a(n2);
                        return;
                    }
                    this.l[0] = String.valueOf(df.k) + cf.a(n2);
                    return;
                }
                this.l[0] = "";
            }
        }
    }

    public final boolean b() {
        if (this.g == null) {
            fp fp2 = fp.a(this.v);
            if (fp2 != null && fp2.c != null) {
                v0.g = fp2.c;
                this.t = fp2.b;
                this.R = fp2.e;
                if (this.j == null) {
                    cz[] czArray = new cz[fp2.f.length];
                    int n2 = 0;
                    while (n2 < fp2.f.length) {
                        czArray[n2] = new cz(n2, fp2.f[n2]);
                        ++n2;
                    }
                    this.j = czArray;
                    this.c();
                }
                return false;
            }
            fp.a(this.v);
            fu.a(df.aE);
            return true;
        }
        return false;
    }

    public final void c() {
        int n2 = 0;
        int n3 = 0;
        while (n3 < this.j.length) {
            cz cz2 = this.j[n3];
            if (cz2.b > 0) {
                ++n2;
            }
            ++n3;
        }
        this.k = new String[n2];
        this.m = new int[n2];
        n2 = 0;
        n3 = o.f.a(this.g);
        if (n3 > this.s - 10) {
            this.s = n3 + 10;
        }
        int n4 = 0;
        while (n4 < this.j.length) {
            cz cz3 = this.j[n4];
            if (cz3.b > 0) {
                this.k[n2] = String.valueOf(d[n4]) + ": " + cz3.b;
                if (f[n4] == 1) {
                    int n5 = n2;
                    this.k[n5] = String.valueOf(this.k[n5]) + "%";
                }
                this.m[n2] = e[n4];
                int n6 = o.i.a(this.k[n2]);
                if (n6 > this.s - 10) {
                    this.s = n6 + 10;
                }
                ++n2;
            }
            ++n4;
        }
        if (this.s > 200 && fu.B) {
            this.s = 130;
        }
        this.i();
    }

    /*
     * Unable to fully structure code
     */
    public final void d() {
        if (this.g == null) {
            this.g = null;
            return;
        }
        var1_1 = 0;
        var2_2 = new et("EffectSkill tem");
        var3_3 = 0;
        while (var3_3 < this.j.length) {
            var4_4 = this.j[var3_3];
            if (bw.f[var4_4.a] == 4) {
                var5_6 = new dm(var4_4.b, var3_3);
                this.J.a(var5_6);
            } else {
                block28: {
                    var1_1 = bw.f[var4_4.a];
                    var5_7 = 0;
                    while (var5_7 < bw.al.length) {
                        if (var1_1 == bw.al[var5_7]) {
                            v0 = false;
                            break block28;
                        }
                        ++var5_7;
                    }
                    v0 = true;
                }
                if (v0) {
                    var2_2.a(var4_4);
                }
            }
            ++var3_3;
        }
        var1_1 = var2_2.c();
        this.k = new String[var1_1];
        this.m = new int[var1_1];
        var3_3 = o.f.a(this.g);
        if (var3_3 > this.s - 10) {
            this.s = var3_3 + 10;
        }
        var4_5 = 0;
        while (var4_5 < var1_1) {
            block30: {
                block31: {
                    block32: {
                        block29: {
                            var5_6 = (cz)var2_2.a(var4_5);
                            if (var5_6.b != 0) break block29;
                            this.k[var4_5] = bw.d[var5_6.a];
                            break block30;
                        }
                        if (this.R != 14) break block31;
                        if (var5_6.c <= 0) break block32;
                        this.k[var4_5] = String.valueOf(bw.d[var5_6.a]) + ": " + bw.a((int)bw.f[var5_6.a], var5_6.b) + "-" + var5_6.c;
                        break block30;
                    }
                    v1 = this.k;
                    v2 = var4_5;
                    v3 = new StringBuffer(String.valueOf(bw.d[var5_6.a])).append(": ");
                    ** GOTO lbl-1000
                }
                v1 = this.k;
                v2 = var4_5;
                v3 = new StringBuffer(String.valueOf(bw.d[var5_6.a])).append(": ");
                if (var5_6.a == 70) {
                    v4 = j.a((long)var5_6.b);
                } else lbl-1000:
                // 2 sources

                {
                    v4 = bw.a((int)bw.f[var5_6.a], var5_6.b);
                }
                v1[v2] = v3.append(v4).toString();
            }
            this.m[var4_5] = bw.e[var5_6.a];
            var3_3 = o.i.a(this.k[var4_5]);
            if (var3_3 > this.s - 10) {
                this.s = var3_3 + 10;
            }
            ++var4_5;
        }
        var4_5 = 0;
        if (this.p > 0) {
            ++var4_5;
        }
        var5_8 = this.f();
        var1_1 = (int)((long)this.F - this.a() / 60000L);
        if (var1_1 <= 0) {
            var5_8 = false;
        }
        if (var5_8) {
            ++var4_5;
        }
        if (this.q > 0L) {
            ++var4_5;
        }
        if (this.u == 3 && this.M < 4 && this.M > -1) {
            ++var4_5;
        }
        if (this.R != 14 && this.S > 0) {
            ++var4_5;
        }
        if (var4_5 > 0) {
            this.l = new String[var4_5];
            this.n = new int[var4_5];
            var4_5 = 0;
            if (this.p > 0) {
                this.n[0] = 6;
                this.l[0] = this.R == 14 ? String.valueOf(df.fR) + cf.a(this.p) : String.valueOf(df.k) + cf.a(this.p);
                var3_3 = o.i.a(this.l[0]);
                if (var3_3 > this.s - 10) {
                    this.s = var3_3 + 10;
                }
                ++var4_5;
            }
            if (var5_8) {
                this.n[var4_5] = 6;
                this.l[var4_5] = String.valueOf(df.k) + cf.a(var1_1);
                ++var4_5;
            }
            if (this.u == 3 && this.M < 4 && this.M > -1) {
                this.l[var4_5] = "[" + df.gp[this.M] + "]";
                this.n[var4_5] = this.M == cn.g.bx ? 0 : 6;
                ++var4_5;
            }
            if (this.q > 0L) {
                this.l[var4_5] = String.valueOf(df.bb) + ": " + this.q + this.e();
                this.n[var4_5] = 2;
                ++var4_5;
            }
            if (this.R != 14 && this.S > 0) {
                this.l[var4_5] = String.valueOf(df.bH) + this.S;
                this.n[var4_5] = 0;
                var3_3 = o.i.a(this.l[var4_5]);
                if (var3_3 > this.s - 10) {
                    this.s = var3_3 + 10;
                }
            }
        } else {
            this.l = null;
            this.n = null;
        }
        if (this.s > 200 && fu.B) {
            this.s = 130;
        }
        this.i();
    }

    private void i() {
        Object object;
        if (this.k == null || this.k != null && this.k.length == 1 || this.k.length == 0) {
            return;
        }
        if (this.u != 3) {
            return;
        }
        int n2 = this.s;
        et et2 = new et();
        String string = this.k[0];
        int n3 = this.m[0];
        int n4 = 1;
        while (n4 < this.k.length) {
            object = o.i.a(this.k[n4], n2);
            int n5 = 0;
            while (n5 < ((String[])object).length) {
                ci ci2 = new ci(object[n5], (byte)this.m[n4]);
                et2.a(ci2);
                ++n5;
            }
            ++n4;
        }
        this.k = new String[et2.c() + 1];
        this.m = new int[et2.c() + 1];
        this.k[0] = string;
        this.m[0] = n3;
        n4 = 0;
        while (n4 < et2.c()) {
            object = (ci)et2.a(n4);
            this.k[n4 + 1] = object.a;
            this.m[n4 + 1] = object.b;
            ++n4;
        }
    }

    public static String a(int n2, int n3) {
        if (n2 == 1) {
            if (n3 % 100 == 0) {
                return String.valueOf(n3 / 100) + "%";
            }
            if (n3 % 10 == 0) {
                return String.valueOf(n3 / 100) + "." + n3 % 100 / 10 + "%";
            }
            return String.valueOf(n3 / 100) + "." + n3 % 100 / 10 + n3 % 10 + "%";
        }
        if (n2 == 2) {
            return String.valueOf(n3 / 1000) + "," + n3 % 1000 / 100 + "s";
        }
        if (n2 == 3) {
            return String.valueOf(n3) + "$";
        }
        if (n2 == 4) {
            return " ";
        }
        if (n2 == 6) {
            return String.valueOf(n3) + " " + df.bP;
        }
        if (n2 == 7) {
            return "";
        }
        return "" + n3;
    }

    public final String e() {
        String string = " " + df.bP;
        if (this.Q == 1) {
            string = " " + df.bQ;
        }
        return string;
    }

    public static bw a(int n2, short s2, et et2) {
        int n3 = 0;
        while (n3 < et2.c()) {
            bw bw2 = (bw)et2.a(n3);
            if (bw2.O == s2 && bw2.u == n2) {
                return bw2;
            }
            ++n3;
        }
        return null;
    }

    public static bw a(int n2, short s2) {
        int n3 = 0;
        while (n3 < V.c()) {
            bw bw2 = (bw)V.a(n3);
            if (bw2.O == s2 && bw2.u == n2) {
                return bw2;
            }
            ++n3;
        }
        return null;
    }

    public static j b(int n2) {
        j j2 = null;
        j2 = (j)fp.n.a(String.valueOf(n2));
        if (j2 != null) {
            return j2;
        }
        return null;
    }

    public static void c(int n2) {
        j j2 = new j();
        fp.n.a("" + n2, j2);
        q.a().g((short)n2);
    }

    public final void a(int n2, String string, int n3, int n4, long l2, byte by2, String string2, int n5, byte by3, byte by4, byte by5) {
        this.g = string;
        this.t = n3;
        this.O = n2;
        this.u = 7;
        this.q = l2;
        this.Q = by2;
        this.P = n5;
        this.x = by4;
        this.y = by5;
        this.h = string2;
        this.A = by3;
        if (string2 != null) {
            this.a(string2);
        }
        this.C = (byte)2;
    }

    public final void a(String string, int n2, int n3, long l2, byte by2, String string2, int n4, byte by3, byte by4, byte by5) {
        this.g = string;
        this.t = n2;
        this.u = 7;
        this.q = l2;
        this.Q = by2;
        this.P = n4;
        this.x = by4;
        this.y = by5;
        this.h = string2;
        this.A = by3;
        if (string2 != null) {
            this.a(string2);
        }
        this.C = (byte)2;
    }

    public void a(String string) {
        this.s = 86;
        if (fm.aU > 0) {
            this.s = fm.aU - 5;
        }
        this.k = o.i.a(string, this.s - 5);
        if (fm.aU == 0 && ((this.k.length + 1) * fu.ac > fu.Y / 4 * 3 || o.c.a(this.g) > 70)) {
            this.s = 120;
            this.k = o.i.a(string, this.s - 5);
        }
        this.m = new int[this.k.length];
        int n2 = 0;
        while (n2 < this.m.length) {
            this.m[n2] = 0;
            ++n2;
        }
        n2 = 0;
        if (this.q > 0L) {
            ++n2;
        }
        if (n2 > 0) {
            this.l = new String[1];
            this.n = new int[1];
            if (this.q > 0L) {
                this.l[0] = String.valueOf(df.bb) + ": " + j.a(this.q) + this.e();
                this.n[0] = 2;
            }
        } else {
            this.l = null;
            this.n = null;
        }
        if (this.s > 200 && fu.B) {
            this.s = 120;
        }
        this.i();
    }

    public final void d(int n2) {
        this.N = n2;
    }
}

