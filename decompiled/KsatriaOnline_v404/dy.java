/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;

public class dy
extends du {
    dy a;
    String b;
    String c = "";
    String d;
    int e;
    public static int f;
    public int g;
    int h = 0;
    int i;
    int j;
    int k;
    int l;
    int m;
    int n;
    byte o;
    boolean p = false;
    boolean q = false;
    public static byte r;
    public static final byte s = 0;
    public static final byte B = 1;
    public static final byte C = 2;
    public static final byte D = 3;
    public static final byte E = 4;
    public static final byte F = 5;
    public static final byte G = 6;
    public static final byte H = 7;
    public static final byte I = 8;
    public static final byte J = 9;
    public static final byte K = 10;
    public static final byte L = 11;
    public static final byte M = 12;
    public static final byte N = 13;
    public static final byte O = 14;
    public static final byte P = 15;
    t Q = new t("MsgChat cmdList");
    en R = new en(fq.ac, -1, this);
    en S = new en(fq.aC, 10, this);
    en T;
    en U;
    en V;
    public static fd W;
    fv X = new fv();
    dt Y;
    int Z = 0;
    int aa;
    int ab = 0;
    public static int ac;
    public static int ad;
    bk ae;
    public static int af;
    public static int[] ag;
    int ah = -1;
    byte[] ai = new byte[3];
    public static byte[] aj;
    public static t ak;
    int al;
    int am;
    int an;
    int ao = 0;
    public static int[][] ap;
    m aq = m.x;
    byte ar;
    int as = 1;
    short at = 0;
    long au = 0L;
    bg[] av;
    bg aw;
    int ax = 0;
    int ay;
    int[][] az;
    bg[] aA;
    int aB;
    int aC = 0;
    int aD = 0;
    byte aE = 0;
    public static final byte aF = 0;
    public static final byte aG = 1;
    public static int aH;
    public static int aI;
    public static int aJ;
    public static int aK;
    public static ci aL;
    public static byte aM;
    public static final byte aN = 0;
    public static final byte aO = 1;
    int aP;
    int aQ;
    boolean aR = false;
    int aS = 0;
    public static boolean aT;

    public void b(int n2, int n3) {
        eq.o();
        eq.n();
        switch (n2) {
            case -1: 
            case 7: {
                this.l();
                go.c = 0L;
                go.b = false;
                go.d = false;
                aT = false;
                break;
            }
            case 6: {
                cx.g.aI();
                eq.d.a();
                this.l();
                go.c = 0L;
                go.b = false;
                go.d = false;
                aT = false;
                break;
            }
            case 0: {
                if (eq.b != eq.d && eq.b != eq.f) {
                    if (dh.k) {
                        eq.d.a();
                        byte[] byArray = ez.a("user_pass");
                        if (byArray != null) {
                            try {
                                dc.m();
                            }
                            catch (Exception exception) {
                                // empty catch block
                            }
                            eq.r();
                            gq.a().a(dc.m.l(), dc.n.l(), er.a, "0", "0", "0", dh.j, gd.L);
                            cx.g.aI();
                            if (dm.l == null || ej.bg == null) {
                                gq.a().i((byte)61);
                            }
                            this.l();
                        } else {
                            eq.d.a();
                            this.l();
                        }
                    }
                } else {
                    if (eq.b != eq.d) {
                        eq.d.a();
                    }
                    this.l();
                }
                go.c = 0L;
                go.b = false;
                go.d = false;
                aT = false;
                break;
            }
            case 2: {
                gq.a().a((short)this.i, this.o, (byte)this.j);
                this.l();
                break;
            }
            case 1: {
                this.l();
                break;
            }
            case 3: {
                eq.g.a(eq.e);
                this.l();
                break;
            }
            case 4: {
                this.k();
                break;
            }
            case 5: {
                cl.l = true;
                cl.z[cl.d][4].c = fw.e;
                cl.z[cl.d][3].c = fw.e;
                bg.a((byte)1, af != 0);
                bg.a((byte)0, af != 0);
                bl.b();
                em.j();
                this.l();
                break;
            }
            case 8: {
                if (cl.S == null) {
                    return;
                }
                if (cx.g.cX.compareTo(cl.S.a) == 0) {
                    this.o();
                    break;
                }
                t t2 = new t("MsgChat menu");
                en en2 = new en(fq.bi, 8, this);
                t2.a(en2);
                en en3 = new en(fq.gg, 15, this);
                t2.a(en3);
                eq.t.a(t2, 2, fq.dG, false, null);
                break;
            }
            case 9: {
                int n4 = -1;
                if (this.ai[0] < (byte)(fq.hR[0].length - 1)) {
                    n4 = this.ai[0];
                }
                cl.r = new ak((byte)n4, this.ai[1], this.ai[2]);
                bl.b();
                this.l();
                break;
            }
            case 10: {
                if (this.k < 0 || this.k >= r) break;
                this.c(this.k);
                break;
            }
            case 11: {
                dy.n();
                this.l();
                break;
            }
            case 15: {
                this.l();
                gq.a().m((byte)n2);
                break;
            }
            case 16: {
                this.l();
                cx.g.ad();
                e.a().c();
                eq.d.a();
                cx.g = new cl(0, 0, "unname", 0, 0);
                dh.l = false;
                dh.m = false;
                break;
            }
            default: {
                this.l();
            }
        }
    }

    public void a(int n2, int n3) {
        eq.o();
        eq.n();
        cb cb2 = null;
        switch (n2) {
            case -1: {
                this.l();
                break;
            }
            case 6: {
                if (cl.S == null) {
                    return;
                }
                cb2 = (cb)cl.S.b.a(this.k);
                gq.a().b((byte)3, cb2.b);
                break;
            }
            case 7: {
                this.l();
                gq.a().b((byte)4, "");
                break;
            }
            case 8: {
                this.l();
                gq.a().b((byte)5, "");
                break;
            }
            case 9: {
                if (cl.S == null) {
                    return;
                }
                cb2 = (cb)cl.S.b.a(this.k);
                gq.a().a((byte)0, cb2.b);
                break;
            }
            case 2: {
                if (cl.S == null) {
                    return;
                }
                if (this.k < 0 || this.k >= cl.S.b.a()) break;
                cb2 = (cb)cl.S.b.a(this.k);
                eq.c(fq.by + cb2.b + "?", new en(fq.bm, 0, this));
                break;
            }
            case 3: {
                if (cl.S == null) {
                    return;
                }
                if (this.k < 0 || this.k >= cl.S.b.a()) break;
                eq.c(fq.bz, new en(fq.bm, 1, this));
                break;
            }
            case 10: {
                if (this.ae == null) {
                    return;
                }
                eq.c(fq.aO + this.ae.u, new en(fq.aC, 11, this));
                break;
            }
            case 11: {
                if (this.ae == null) {
                    return;
                }
                gq.a().a((short)this.ae.n, (byte)(!this.ae.t ? 1 : 0), (byte)2);
                ej.aU.a(true);
                if (cx.s.c_(9, 0)) break;
                this.l();
                this.l();
                break;
            }
            case 12: {
                if (this.c.length() <= 0) break;
                TemMidlet.openUrl(this.c);
                break;
            }
            case 14: {
                if (cl.S == null) {
                    return;
                }
                cb2 = (cb)cl.S.b.a(this.k);
                eq.i.a(cb2.b, "", "", (byte)0, true);
                eq.j();
                break;
            }
            case 15: {
                eq.i.a(fq.bd, "", "", (byte)0, true);
                eq.j();
                break;
            }
            case 16: {
                t t2 = new t("MsgChat vec");
                el el2 = new el(aw.ai, 0, fq.gK, -1, el.ba);
                el2.bM = aL;
                t2.a(el2);
                eq.D = new dl();
                eq.D.a = 0;
                eq.D.a(t2);
                eq.D.a(eq.b);
            }
        }
    }

    public void a() {
        cx.g.ae();
        this.gS = null;
        this.gT = null;
        this.gU = null;
        this.Q.b();
    }

    public void a(String string, en en2, boolean bl2) {
        int n2;
        this.a();
        if (en2 == null) {
            eq.x = null;
        }
        this.p = false;
        this.q = false;
        this.z = 0;
        this.t = eq.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        this.Q = new t("MsgChat cmdlist2");
        this.Q.a(en2);
        if (!bl2) {
            this.Q.a(this.R);
        }
        if (this.t < (n2 = this.Q.a()) * en.w + (n2 - 1) * 10 + 10) {
            this.t = n2 * en.w + (n2 - 1) * 10 + 10;
        }
        if (this.t > eq.ae) {
            this.t = eq.ae;
        }
        this.A = this.aq.b(string, this.t - 20);
        this.u = 15 * this.A.length + ac;
        this.v = eq.ag - this.t / 2;
        this.w = eq.af - eq.ai * 2 - this.u - 5;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(0);
    }

    public void a(String string, String string2, boolean bl2) {
        this.a();
        this.c = string2;
        this.p = false;
        this.q = false;
        this.z = 0;
        this.t = eq.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        this.Q = new t("MsgChat cmdlist3");
        en en2 = new en(fq.hf, 12, this);
        this.Q.a(en2);
        this.Q.a(this.R);
        int n2 = this.Q.a();
        if (this.t < n2 * en.w + (n2 - 1) * 10 + 10) {
            this.t = n2 * en.w + (n2 - 1) * 10 + 10;
        }
        if (this.t > eq.ae) {
            this.t = eq.ae;
        }
        this.A = this.aq.b(string, this.t - 20);
        this.u = 15 * this.A.length + ac;
        this.v = eq.ag - this.t / 2;
        this.w = eq.af - eq.ai * 2 - this.u - 5;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(0);
    }

    public void a(String string, en en2) {
        this.a();
        this.p = true;
        this.q = false;
        this.z = 0;
        this.t = eq.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        this.Q = new t("MsgChat cmdList7");
        this.aa = 0;
        if (en2 != null) {
            this.Q.a(en2);
            this.aa = en.x;
        }
        this.A = this.aq.b(string, this.t - 20);
        this.u = 15 * this.A.length + ac + this.aa;
        this.v = eq.ag - this.t / 2;
        this.w = eq.af - eq.ai * 2 - this.u - 5;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(0);
    }

    public void a(String string, t t2) {
        this.a();
        if (t2 == null || t2.a() <= 0) {
            eq.x = null;
        }
        this.p = false;
        this.q = false;
        this.z = 0;
        this.Q = t2;
        this.t = eq.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        int n2 = this.Q.a();
        if (this.t < 2 * en.w + 10) {
            this.t = 2 * en.w + 10;
        }
        if (this.t > eq.ae) {
            this.t = eq.ae;
        }
        int n3 = 0;
        if (this.Q.a() > 2) {
            n3 = en.x;
        }
        this.A = this.aq.b(string, this.t - 20);
        this.u = 15 * this.A.length + ac + n3;
        this.v = eq.ag - this.t / 2;
        this.w = eq.af - eq.ai * 2 - this.u - 5 + (n2 > 2 ? en.x + 5 : 0);
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(0);
    }

    public void a(String string, String string2, int n2, int n3, byte by2) {
        this.a();
        this.ab = 2;
        this.i = n2;
        this.j = n3;
        this.o = by2;
        this.q = true;
        en en2 = new en(fq.aA, 2);
        if (n3 == 1) {
            en2.a = fq.aB;
            this.Q.a(en2);
        } else {
            this.Q.a(en2);
            en en3 = new en(fq.ac, 1);
            if (by2 == 1) {
                this.Q.a(en3);
            }
        }
        this.b = string2;
        this.e = m.s.a(string2) + 20;
        this.p = false;
        this.z = 1;
        this.as = 1;
        this.t = eq.ae / 5 * 4;
        if (this.t > 200) {
            this.t = 200;
        }
        this.A = m.x.b(string, this.t - 20);
        this.u = eq.aj * (this.A.length + 1) + ac + 20 + (this.Q.a() > 2 ? en.x + 5 : 0);
        if (this.u > eq.af / 2 + 10) {
            this.u = eq.af / 2 + 10;
        }
        this.X.a(0, eq.aj * (this.A.length + 1) + 30 - this.u, 0, 0);
        this.v = eq.ag - this.t / 2;
        this.w = eq.ah - eq.ai - this.u / 2;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(0);
    }

    public void a(bk bk2) {
        this.a();
        this.ab = 2;
        this.b = bk2.u;
        this.ae = bk2;
        this.q = true;
        this.e = m.s.a(this.b) + 20;
        this.p = false;
        this.z = 1;
        this.as = 2;
        this.t = eq.ae / 5 * 4;
        if (this.t > 200) {
            this.t = 200;
        }
        en en2 = new en(fq.az, 3);
        this.Q.a(en2);
        this.Q.a(this.S);
        this.Q.a(this.R);
        if (!eq.I) {
            en en3;
            this.gT = en3 = new en(fq.al, -1, this);
        }
        this.A = m.x.b(bk2.C, this.t - 20);
        this.u = eq.aj * (this.A.length + 1) + ac + 15 + (this.Q.a() > 2 ? en.x + 5 : 0);
        if (!eq.I && this.u > eq.af * 6 / 7) {
            this.u = eq.af * 6 / 7;
        }
        this.X.a(0, eq.aj * (this.A.length + 1) + 45 - this.u + en.x * this.as, 0, 0);
        this.v = eq.ag - this.t / 2;
        this.w = eq.ah - this.u / 2;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(4);
    }

    public void b() {
        this.a();
        ad = 0;
        this.p = false;
        this.q = true;
        this.z = 2;
        this.Z = eq.ai + 5;
        this.t = eq.ae / 4 * 3;
        if (this.t > 180) {
            this.t = 180;
        }
        f = cl.S != null ? cl.S.b.a() : 0;
        this.u = this.Z * f + ac - 10 + eq.ai;
        en en2 = new en(fq.ar, 4);
        this.T = new en(fq.dG, 8);
        this.v = eq.ag - this.t / 2;
        this.w = eq.ah - eq.ai - this.u / 2 + (eq.I ? eq.ai : 0);
        en en3 = this.R;
        if (eq.I) {
            this.Q.a(this.T);
            this.b(4);
            en3.a(this.v + this.t - 12, this.w + 10, dg.N, "");
            this.Q.a(en3);
        } else {
            this.Q.a(this.T);
            this.Q.a(en2);
            this.b(0);
            this.gT = en3;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void c() {
        this.a();
        ad = 0;
        this.p = false;
        this.q = false;
        this.z = 4;
        this.Z = eq.ai;
        this.t = eq.ae;
        if (this.t > 220) {
            this.t = 220;
        }
        this.u = this.Z * 3 + ac + eq.ai - 5;
        if (!eq.I) {
            this.u -= en.x;
        }
        en en2 = new en("Ok", 5);
        this.v = eq.ag - this.t / 2;
        this.w = eq.ah - eq.ai - this.u / 2;
        en en3 = this.R;
        if (eq.I) {
            en3.a(this.v + this.t - 12, this.w + 10, dg.N, "");
            this.Q.a(en3);
            en2.a(this.v + this.t / 2, this.w + this.u - en.x + 7 - this.ab, null, en2.a);
            this.Q.a(en2);
        } else {
            this.gT = en3;
            this.gS = en2;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void f() {
        this.a();
        ad = 0;
        this.p = false;
        this.q = false;
        this.z = 7;
        this.Z = eq.ai;
        this.t = eq.ae;
        if (this.t > 220) {
            this.t = 220;
        }
        this.u = this.Z * 3 + ac - 5 + eq.ai;
        if (!eq.I) {
            this.u -= en.x;
        }
        en en2 = new en("Ok", 9);
        this.v = eq.ag - this.t / 2;
        this.w = eq.ah - eq.ai - this.u / 2;
        en en3 = this.R;
        if (eq.I) {
            en3.a(this.v + this.t - 12, this.w + 10, dg.N, "");
            this.Q.a(en3);
            en2.a(this.v + this.t / 2, this.w + this.u - en.x + 7 - this.ab, null, en2.a);
            this.Q.a(en2);
        } else {
            this.gT = en3;
            this.gS = en2;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void g() {
        this.a();
        ad = 0;
        this.p = false;
        this.q = false;
        this.z = 13;
        this.Z = eq.ai;
        this.t = eq.ae;
        if (this.t > 180) {
            this.t = 180;
        }
        this.u = this.Z * 2 + ac - 5 + eq.ai;
        if (!eq.I) {
            this.u -= en.x;
        }
        en en2 = new en("Ok", 11);
        this.v = eq.ag - this.t / 2;
        this.w = eq.ah - this.u / 2;
        en en3 = this.R;
        if (eq.I) {
            en3.a(this.v + this.t - 12, this.w + 10, dg.N, "");
            this.Q.a(en3);
            en2.a(this.v + this.t / 2, this.w + this.u - en.x + 7 - this.ab, null, en2.a);
            this.Q.a(en2);
        } else {
            this.gT = en3;
            this.gS = en2;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void a(String string, en en2, int n2, int n3, int n4, boolean bl2, int n5) {
        this.a();
        if (en2 == null) {
            eq.x = null;
        }
        this.p = false;
        this.q = false;
        this.z = 5;
        this.t = n5;
        this.U = en2;
        this.Q = new t("MsgChat cmdlist");
        this.U.a(eq.ag, eq.af - en.x / 2, null, this.U.a);
        this.Q.a(this.U);
        this.A = m.x.b(string, this.t - 4);
        this.u = eq.aj * this.A.length;
        this.v = n2;
        this.w = n3;
        if (n4 == 5 || n4 == 3 || n4 == 4 || n4 == 6) {
            this.w += this.u;
        }
        if (n4 == 8) {
            this.v -= this.t;
        }
        this.ah = n4;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void a(String string, en en2, boolean bl2, String string2) {
        int n2;
        this.a();
        if (en2 == null) {
            eq.x = null;
        }
        this.d = string2;
        this.p = false;
        this.q = false;
        this.z = 6;
        this.t = eq.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        this.Q = new t("MsgChat cmdlist4");
        this.Q.a(en2);
        if (!bl2) {
            this.Q.a(this.R);
        }
        if (!eq.I) {
            en en3 = new en(fq.al, -1, this);
            this.gT = en2;
        }
        if (this.t < (n2 = this.Q.a()) * en.w + (n2 - 1) * 10 + 10) {
            this.t = n2 * en.w + (n2 - 1) * 10 + 10;
        }
        if (this.t > eq.ae) {
            this.t = eq.ae;
        }
        this.A = m.x.b(string, this.t - 20);
        this.u = eq.aj * (this.A.length + 1) + en.x + 20;
        if (this.u > eq.af - eq.ai) {
            this.u = eq.af - eq.ai;
            this.v = eq.ag - this.t / 2;
            this.w = eq.ah - this.u / 2;
            this.Y = new dt(this.v, this.w, this.t, this.u, 0, 0, eq.aj * (this.A.length + 1) + en.x + 20 - this.u);
        } else {
            this.v = eq.ag - this.t / 2;
            this.w = eq.ah - this.u / 2;
            this.Y = new dt(this.v, this.w, this.t, this.u, 0, 0, 0);
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(eq.I ? 4 : 0);
    }

    public void i() {
        this.a();
        ad = 0;
        this.p = false;
        this.q = false;
        this.z = 8;
        this.Z = eq.ai;
        this.t = r * 60;
        if (this.t > 220) {
            this.t = 220;
        }
        this.ao = this.t / r;
        this.u = this.Z * 2 + eq.ai;
        this.v = eq.ag - this.t / 2;
        this.w = eq.ah - eq.ai - this.u / 2;
        if (eq.I) {
            this.R.a(this.v + this.t - 12, this.w + 10, dg.N, "");
            this.Q.a(this.R);
        } else {
            en en2;
            this.gS = en2 = new en(fq.ab, 10);
            this.gT = this.R;
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void a(String string, short s2) {
        this.a();
        this.p = false;
        this.q = false;
        this.z = 9;
        this.at = s2;
        this.au = eq.au;
        this.t = eq.ae - 30;
        if (this.t > 200) {
            this.t = 200;
        }
        this.Q = new t("MsgChat cmdlist5");
        this.Q.a(this.R);
        this.A = this.aq.b(string, this.t - 20);
        this.u = 15 * this.A.length + ac + this.aa;
        this.v = eq.ag - this.t / 2;
        this.w = eq.af - eq.ai * 2 - this.u - 5;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.b(0);
    }

    public void a(String string, String string2, bg[] bgArray, bg bg2) {
        ek.bN.b();
        this.a();
        this.p = false;
        this.q = false;
        this.d = string;
        this.av = bgArray;
        this.aw = bg2;
        this.ax = 0;
        this.ay = 0;
        this.z = 10;
        this.t = eq.ae - 30;
        if (this.t > 240) {
            this.t = 240;
        }
        this.Q = new t("MsgDiaLog cmdList2");
        this.A = this.aq.b(string2, this.t - 20);
        this.u = 15 * this.A.length + ac + 50;
        this.v = eq.ag - this.t / 2;
        this.w = eq.ah - this.u / 2;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.az = new int[bgArray.length + 1][2];
        int n2 = 0;
        if (bgArray.length > 4) {
            n2 = 30;
        } else if (bgArray.length > 2) {
            n2 = 15;
        }
        for (int i2 = 0; i2 < this.az.length; ++i2) {
            if (i2 == this.az.length - 1) {
                this.az[i2][0] = this.v + this.t / 2;
                this.az[i2][1] = this.w + this.u - eq.ai - 35;
                continue;
            }
            this.az[i2][0] = this.v + this.t / 6 + i2 % 2 * (this.t / 3) * 2;
            this.az[i2][1] = this.w + this.u - eq.ai - 35 + n2 - i2 / 2 * 30;
            ek.a(34, this.az[i2][0], this.az[i2][1]);
        }
    }

    public void a(String string, bg[] bgArray, String string2, byte by2, byte by3) {
        ek.bN.b();
        this.a();
        this.p = false;
        this.q = false;
        this.ar = by3;
        this.aE = by2;
        this.d = string;
        this.aA = bgArray;
        this.ax = 0;
        this.ay = 0;
        this.aC = 0;
        this.aD = 0;
        this.z = 11;
        this.t = eq.ae - 30;
        if (this.t > 240) {
            this.t = 240;
        }
        this.A = string2 != null ? this.aq.b(string2, this.t - 20) : null;
        this.Q = new t("MsgDiaLog cmdList3");
        this.u = ac + 60;
        if (this.A != null) {
            this.u += this.A.length * eq.aj;
        }
        this.v = eq.ag - this.t / 2;
        this.w = eq.ah - this.u / 2;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        this.aB = 55;
        if (this.aB * (bgArray.length - 1) > this.t - 30) {
            this.aB = 30;
        }
        int n2 = 0;
        if (bgArray.length % 2 == 0) {
            n2 = this.aB / 2;
        }
        n2 += (bgArray.length - 1) / 2 * this.aB;
        this.az = new int[this.aA.length][2];
        for (int i2 = 0; i2 < this.az.length; ++i2) {
            this.az[i2][0] = this.v + this.t / 2 - n2 + i2 * this.aB;
            this.az[i2][1] = this.w + this.u - eq.ai - 45;
        }
    }

    public void j() {
        this.d = fq.gc;
        aI = 0;
        aH = 20;
        this.a();
        this.p = false;
        this.q = false;
        this.z = 12;
        this.t = eq.ae - 30;
        if (this.t > 240) {
            this.t = 240;
        }
        aJ = this.t / 4 * 3;
        aK = 16;
        this.Q = new t("MsgDiaLog cmdList4");
        this.A = this.aq.b(fq.gC, this.t - 20);
        this.u = 30 + ac;
        this.v = eq.ag - this.t / 2;
        this.w = eq.ah - this.u / 2;
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
    }

    public void a(ci ci2, byte by2) {
        if (by2 != -1) {
            aM = by2;
        }
        aL = ci2;
        this.d = ci2.g;
        this.Z = eq.aj;
        this.a();
        this.p = false;
        this.q = false;
        this.z = 14;
        this.t = eq.ae - 30;
        aK = 8;
        if (this.t > 200) {
            this.t = 200;
        }
        aJ = this.t / 2;
        this.V = new en(fq.gK, 16, this);
        this.Q = new t("MsgDiaLog cmdList");
        this.Q.a(this.V);
        int n2 = (7 + ci2.k.length) * eq.aj + ac + 10;
        if (n2 > eq.af - eq.ai * 2) {
            this.u = eq.af - eq.ai * 2;
            this.v = eq.ag - this.t / 2;
            this.w = eq.ah - this.u / 2;
            this.Y = new dt(this.v, this.w, this.t, this.u, 0, 0, n2 - this.u);
        } else {
            this.u = n2;
            this.v = eq.ag - this.t / 2;
            this.w = eq.ah - this.u / 2;
            this.Y = new dt(this.v, this.w, this.t, this.u, 0, 0, 0);
        }
        this.x = (this.t - 6) / 32;
        this.y = (this.u - 6) / 32;
        if (eq.I) {
            this.b(4);
        }
        this.Q.a(this.R);
        if (eq.I) {
            this.R.a(this.v + this.t - 12, this.w + 10, dg.N, "");
        } else {
            this.b(0);
        }
    }

    public void b(int n2) {
        this.m = 0;
        if (this.Q.a() > 0) {
            int n3 = this.Q.a();
            if (n3 == 1) {
                this.aP = this.v + this.t / 2;
                this.aQ = 0;
            } else if (n3 == 2) {
                this.aQ = 10;
                this.aP = this.v + this.t / 2 - this.aQ / 2 - en.w / 2;
            } else {
                this.aQ = 10;
                this.aP = this.v + this.t / 2 - this.aQ / 2 - en.w / 2;
            }
            for (int i2 = 0; i2 < n3; ++i2) {
                en en2 = (en)this.Q.a(i2);
                en2.h = false;
                if (n3 == 3 && i2 == 2) {
                    en2.a(this.v + this.t / 2, this.w + this.u - en.x - (n3 - 1) / 2 * (en.x + 5) + 7 - this.ab + i2 / 2 * (en.x + 5) - (this.q ? 4 : 0) + n2, null, en2.a);
                } else {
                    en2.a(this.aP + i2 % 2 * (en.w + this.aQ), this.w + this.u - en.x - (n3 - 1) / 2 * (en.x + 5) + 7 - this.ab + i2 / 2 * (en.x + 5) - (this.q ? 4 : 0) + n2, null, en2.a);
                }
                if (i2 != 0) continue;
                en2.h = true;
            }
        }
    }

    public void b(n n2) {
        int n3;
        eq.a(n2);
        switch (this.z) {
            case 0: {
                ey.b(n2, this.v, this.w, this.t, this.u, 12);
                for (n3 = 0; n3 < this.A.length; ++n3) {
                    this.aq.a(n2, this.A[n3], eq.ae / 2, this.w + 12 + n3 * 15, 2, true);
                }
                if (!this.p) break;
                W.b(this.h % dy.W.c, eq.ag, this.w + 25 + this.A.length * 15, 0, 3, n2);
                break;
            }
            case 1: {
                ey.a(n2, this.v, this.w, this.t, this.u, true, (byte)0);
                if (eq.J) {
                    dw.a(n2, eq.ag - 32, this.w + 11, 64, 14, 2);
                } else {
                    for (n3 = 0; n3 < 2; ++n3) {
                        n2.a(dw.af[2], 0, 0, 32, 14, 0, eq.ag - 32 + n3 * 32, this.w + 11, 0, true);
                    }
                }
                m.s.a(n2, fq.aD, eq.ag, this.w + 12, 2, false);
                m.p.a(n2, this.b, this.v + 10, this.w + 27, 0, true);
                n2.a(this.v + 3, this.w + 39, this.t - 6, this.u - 55 - en.x * this.as);
                n2.e();
                n2.b(this.v + 3, this.w + 39, this.t - 6, this.u - 55 - en.x * this.as);
                n2.a(0, -this.X.c);
                for (n3 = 0; n3 < this.A.length; ++n3) {
                    m.w.a(n2, this.A[n3], this.v + 11, this.w + 27 + (n3 + 1) * eq.aj, 0, true);
                }
                n.a(n2);
                n2.d();
                n2.c();
                if (eq.I) break;
                this.l(n2);
                break;
            }
            case 2: {
                int n4;
                this.a(n2, this.v, this.w, this.t, this.u, fq.bd);
                int n5 = this.w + eq.ai + 3;
                n3 = 2;
                if (cl.S != null) {
                    if (!eq.I || ad > 0) {
                        n2.a(-4873075);
                        n2.c(this.v + 9, n5 - 2 + this.k * this.Z, this.t - 17, this.Z - 1, true);
                    }
                    if (cl.S != null) {
                        for (n4 = 0; n4 < cl.S.b.a(); ++n4) {
                            cb cb2 = (cb)cl.S.b.a(n4);
                            if (cb2.b.compareTo(cl.S.a) == 0) {
                                ey.a(n2, cb2.b + " " + fq.aq + cb2.a, this.v + 11, n5, 0, (byte)7, (byte)0);
                            } else {
                                m.s.a(n2, cb2.b + " " + fq.aq + cb2.a, this.v + 11, n5, 0, true);
                            }
                            if (cb2.b.compareTo(cx.g.cX) == 0) {
                                cb2.g = cx.g.bD;
                                cb2.h = cx.g.bE;
                            }
                            n2.a(0);
                            n2.c(this.v + 11, n5 + 14 - n3, 42, 4, true);
                            n2.a(-8714722);
                            n2.c(this.v + 12, n5 + 15 - n3, 40, 2, true);
                            n2.a(-579511);
                            n2.c(this.v + 12, n5 + 15 - n3, 40 * cb2.g / cb2.h, 2, true);
                            String string = "map";
                            if (dm.l != null && cb2.d < dm.l.length) {
                                string = dm.l[cb2.d];
                            }
                            m.x.a(n2, string + " - " + fq.dj + (cb2.c + 1), this.v + 11, n5 + 20 - n3 * 2, 0, true);
                            n5 += this.Z;
                            if (n4 >= cl.S.b.a() - 1) continue;
                            n2.a(ey.hK[4]);
                            n2.c(this.v + 12, n5 - 3, this.t - 24, 1, true);
                        }
                    }
                } else {
                    m.w.a(n2, fq.bf, this.v + this.t / 2, n5, 2, true);
                }
                super.b(n2);
                break;
            }
            case 4: {
                int n6;
                this.a(n2, this.v, this.w, this.t, this.u, fq.dq);
                int n4 = this.w + this.Z + 11;
                int n7 = this.v + 30 - (eq.I ? 10 : 0);
                n2.a(dw.ax[0]);
                for (int i2 = 0; i2 < fq.hy.length; ++i2) {
                    m.x.a(n2, fq.hy[i2], n7, n4, 0, true);
                    n6 = m.w.a(fq.hy[0]);
                    n2.c(n7 + n6, n4 - 3, 35, 18, true);
                    m.x.a(n2, "  " + ag[i2] + "%", n7 + 3 + n6, n4, 0, true);
                    n4 += this.Z;
                }
                m.x.a(n2, fq.hz[af], n7, n4, 0, true);
                if (!eq.I) {
                    n2.a(ey.hf, 0, 0, 12, 16, 4, n7 - 4 + eq.at % 3, this.w + this.Z + 17 + this.k * this.Z, 10, true);
                }
                eq.a(n2);
                this.k(n2);
                break;
            }
            case 5: {
                be.a(n2, this.v, this.w, this.t, this.u, this.ah, this.A);
                break;
            }
            case 6: {
                this.a(n2, this.v, this.w, this.t, this.u, this.d);
                n2.a(this.v, this.w + eq.ai + 2, this.t, this.u - eq.ai - en.x - 8);
                n2.e();
                n2.b(this.v, this.w + eq.ai + 2, this.t, this.u - eq.ai - en.x - 8);
                n2.a(0, -this.Y.i);
                for (int i3 = 0; i3 < this.A.length; ++i3) {
                    m.x.a(n2, this.A[i3], this.v + 8, this.w + eq.ai + 2 + i3 * eq.aj, 0, true);
                }
                n.a(n2);
                n2.d();
                n2.c();
                if (eq.I) break;
                this.l(n2);
                break;
            }
            case 7: {
                int n8;
                int n9;
                this.a(n2, this.v, this.w, this.t, this.u, fq.dq);
                int n10 = this.w + this.Z + 11;
                int n6 = this.v + 30 - (eq.I ? 10 : 0);
                n2.a(dw.ax[3]);
                for (n9 = 0; n9 < fq.hB.length; ++n9) {
                    m.s.a(n2, fq.hB[n9], n6, n10, 0, true);
                    n8 = m.s.a(fq.hB[n9]);
                    m.x.a(n2, "< " + fq.hR[n9][this.ai[n9]] + " >", n6 + 3 + n8, n10, 0, true);
                    n10 += this.Z;
                }
                if (!eq.I) {
                    n2.a(ey.hf, 0, 0, 12, 16, 4, n6 - 4 + eq.at % 3, this.w + this.Z + 17 + this.k * this.Z, 10, true);
                }
                eq.a(n2);
                this.k(n2);
                break;
            }
            case 8: {
                int n11;
                this.a(n2, this.v, this.w, this.t, this.u, fq.dq);
                int n9 = this.w + eq.ai + this.Z;
                int n8 = this.v + this.ao / 2;
                if (!eq.I) {
                    n2.a(-1054968);
                    n2.c(n8 - 12 + this.k * this.ao, n9 - 12, 24, 24, true);
                }
                for (n11 = 0; n11 < r; ++n11) {
                    gb gb2 = (gb)em.bd.a(ap[n11][2]);
                    gb2.a(n2, n8, n9, 3);
                    if (ap[n11][1] == 0) {
                        n2.a(ey.hh, 0, 0, 20, 20, 0, n8, n9, 3, true);
                    }
                    n8 += this.ao;
                }
                eq.a(n2);
                this.k(n2);
                break;
            }
            case 9: {
                int n11;
                ey.b(n2, this.v, this.w, this.t, this.u, 12);
                for (n11 = 0; n11 < this.A.length; ++n11) {
                    if (n11 == this.A.length - 1) {
                        this.aq.a(n2, this.A[n11] + " " + (this.at > 0 ? this.at + "" : "") + "'.", eq.ae / 2, this.w + 12 + n11 * 15, 2, true);
                        continue;
                    }
                    this.aq.a(n2, this.A[n11], eq.ae / 2, this.w + 12 + n11 * 15, 2, true);
                }
                break;
            }
            case 10: {
                int n11;
                this.a(n2, this.v, this.w, this.t, this.u, this.d);
                if (this.ax < 2) {
                    for (n11 = 0; n11 < this.az.length; ++n11) {
                        n2.a(ey.hk, this.az[n11][0], this.az[n11][1], 3, true);
                    }
                    if (this.ax == 0) {
                        for (n11 = 0; n11 < this.av.length; ++n11) {
                            if (this.ay < 4 || this.av[n11] == null) continue;
                            this.av[n11].a(n2, this.az[n11][0], this.az[n11][1], 21, 1, 0);
                        }
                    }
                } else if (this.ax == 2) {
                    for (n11 = 0; n11 < this.A.length; ++n11) {
                        m.x.a(n2, this.A[n11], this.v + 8, this.w + eq.ai + 2 + n11 * eq.aj, 0, true);
                    }
                    n11 = this.az.length - 1;
                    if (this.aw != null) {
                        this.aw.a(n2, this.az[n11][0], this.az[n11][1], 21, 1, 0);
                    }
                    n2.a(ey.hk, this.az[n11][0], this.az[n11][1], 3, true);
                }
                for (n11 = 0; n11 < ek.bN.a(); ++n11) {
                    ae ae2 = (ae)ek.bN.a(n11);
                    ae2.a(n2);
                }
                break;
            }
            case 11: {
                int n11;
                this.a(n2, this.v, this.w, this.t, this.u, this.d);
                if (this.A != null) {
                    for (n11 = 0; n11 < this.A.length; ++n11) {
                        m.x.a(n2, this.A[n11], this.v + 8, this.w + eq.ai + 2 + n11 * eq.aj, 0, true);
                    }
                }
                for (n11 = 0; n11 < this.az.length; ++n11) {
                    if (this.aC != -1 && n11 > this.aC) continue;
                    n2.a(ey.hk, this.az[n11][0], this.az[n11][1], 3, true);
                }
                for (n11 = 0; n11 < this.aA.length; ++n11) {
                    if (this.aA[n11].y == 0) continue;
                    this.aA[n11].a(n2, this.az[n11][0], this.az[n11][1], 21, 1, 0);
                    if (this.ar == 0) {
                        if (this.aA[n11].u != 3) continue;
                        dw.c(this.aA[n11].U).a(n2, this.aA[n11].g, this.az[n11][0], this.az[n11][1] + 14, 2, true);
                        continue;
                    }
                    if (n11 != 1) continue;
                    dw.c(this.aA[n11].U).a(n2, this.aA[n11].g, this.az[n11][0], this.az[n11][1] + 14, 2, true);
                }
                for (n11 = 0; n11 < ek.bN.a(); ++n11) {
                    ae ae3 = (ae)ek.bN.a(n11);
                    ae3.a(n2);
                }
                break;
            }
            case 12: {
                int n11;
                this.a(n2, this.v, this.w, this.t, this.u, this.d);
                for (n11 = 0; n11 < this.A.length; ++n11) {
                    m.x.a(n2, this.A[n11], this.v + 8, this.w + eq.ai + 4 + n11 * eq.aj, 0, true);
                }
                n11 = this.v + this.t / 2 - aJ / 2;
                int n12 = aK - 10;
                int n5 = this.w + this.u - n12 - 25;
                int n13 = n5 - 5;
                n2.a(2698542);
                n2.c(n11 - 4, n13 + 15, aJ + 2, n12, true);
                n2.c(n11 - 4 + 1, n13 + 14, aJ, 1, true);
                n2.c(n11 - 4 + 1, n13 + 15 + n12, aJ, 1, true);
                n2.a(0x2E3233);
                n2.c(n11 - 4 + 1, n13 + 15, aJ, n12, true);
                int n14 = 0;
                if (aH > 0 && aI > 0) {
                    n14 = aI * aJ / aH;
                    if (n14 <= 0) {
                        n14 = 1;
                    } else if (n14 > aJ) {
                        n14 = aJ;
                    }
                    n2.a(-6437568);
                    n2.c(n11 - 4 + 1, n13 + 15, n14, n12, true);
                }
                int n15 = aI * 100 / aH;
                m.s.a(n2, n15 + "%", this.v + this.t / 2, n13, 2, true);
                break;
            }
            case 13: {
                int n16;
                int n17;
                this.a(n2, this.v, this.w, this.t, this.u, fq.gG);
                int n18 = this.w + this.Z + 11;
                int n19 = this.v + 30 - (eq.I ? 10 : 0);
                n2.a(dw.ax[3]);
                for (n17 = 0; n17 < fq.hE.length; ++n17) {
                    m.s.a(n2, fq.hE[n17], n19, n18, 0, true);
                    n16 = m.s.a(fq.hE[n17]);
                    m.x.a(n2, "< " + (aj[n17] == 0 ? fq.db : fq.dc) + " >", n19 + 3 + n16, n18, 0, true);
                    n18 += this.Z;
                }
                if (!eq.I) {
                    n2.a(ey.hf, 0, 0, 12, 16, 4, n19 - 4 + eq.at % 3, this.w + this.Z + 17 + this.k * this.Z, 10, true);
                }
                eq.a(n2);
                this.k(n2);
                break;
            }
            case 14: {
                int n20;
                if (aL == null) {
                    return;
                }
                this.a(n2, this.v, this.w, this.t, this.u, this.d);
                int n17 = this.w + this.Z * 2;
                int n16 = this.v + 10;
                n2.a(this.v, this.w + eq.ai + 2, this.t, this.u - eq.ai - en.x - 8);
                n2.e();
                n2.b(this.v, this.w + eq.ai + 2, this.t, this.u - eq.ai - en.x - 8);
                n2.a(0, -this.Y.i);
                aL.a(n2, n16 + dw.aa / 2, n17 + dw.aa / 2 + dw.aa / 4, dw.aa, dw.aa / 2, 0, 1);
                m.x.a(n2, fq.ai + dy.aL.ac + " + " + dy.aL.aE / 10 + "," + dy.aL.aE % 10 + "%", n16 + 40, n17, 0, true);
                int n21 = dy.aL.aF / 24;
                int n22 = dy.aL.aF % 24;
                m.x.a(n2, fq.gI + n21 + "d " + n22 + "h", n16 + 40, n17 += eq.aj, 0, true);
                dw.b(aw.e[dy.aL.aO.a]).a(n2, aw.d[dy.aL.aO.a] + ": " + dy.aL.aO.b + "-" + dy.aL.aO.c, n16 + 40, n17 += eq.aj, 0, true);
                m.x.a(n2, fq.gK, n16 + 8, n17 += this.Z, 0, true);
                this.a(n2, dy.aL.aH, n16 + 65, n17 + 1, dy.aL.aI);
                n17 += this.Z;
                for (n20 = 0; n20 < fq.hG.length; ++n20) {
                    m.x.a(n2, fq.hG[n20], n16 + 8, n17, 0, true);
                    this.a(n2, dy.aL.aP[n20], n16 + 65, n17 + 1, dy.aL.aN);
                    n17 += this.Z;
                }
                for (n20 = 0; n20 < dy.aL.j.length; ++n20) {
                    if (dy.aL.j[n20].a <= 6) continue;
                    String string = aw.d[dy.aL.j[n20].a] + ": " + aw.a((int)aw.f[dy.aL.j[n20].a], dy.aL.j[n20].b);
                    dw.b(aw.e[dy.aL.j[n20].a]).a(n2, string, n16 + 8, n17, 0, true);
                    n17 += this.Z;
                }
                n.a(n2);
                n2.d();
                n2.c();
                eq.a(n2);
                this.k(n2);
            }
        }
        eq.a(n2);
        if (this.Q != null) {
            for (n3 = 0; n3 < this.Q.a(); ++n3) {
                en en2 = (en)this.Q.a(n3);
                en2.a(n2, en2.r, en2.s);
            }
        }
    }

    public void a(n n2, int n3, int n4, int n5, int n6) {
        n2.a(-14078674);
        n2.c(n4 - 4, n5 + 1, aJ + 2, aK, true);
        n2.c(n4 - 4 + 1, n5, aJ, 1, true);
        n2.c(n4 - 4 + 1, n5 + 1 + aK, aJ, 1, true);
        n2.a(-13749709);
        n2.c(n4 - 4 + 1, n5 + 1, aJ, aK, true);
        int n7 = 0;
        if (n3 * 100 / n6 > 0) {
            n7 = n3 * 100 / n6 * aJ / 100;
            if (n7 <= 0) {
                n7 = 1;
            } else if (n7 > aJ) {
                n7 = aJ;
            }
            n2.a(-6437568);
            n2.c(n4 - 4 + 1, n5 + 1, n7, aK, true);
        }
        m.s.a(n2, n3 + "", n4 + aJ / 2, n5, 2, true);
    }

    public void h() {
        Object object;
        if (this.p) {
            ++this.h;
            if (this.h > 1200) {
                if (e.a().b() && eq.b != eq.d && eq.b != eq.f) {
                    eq.a(fq.cA);
                } else {
                    object = new t("MsgDiaLog vec");
                    if (dh.k && eq.b != eq.d) {
                        ((t)object).a(new en(fq.dt, 0));
                    }
                    ((t)object).a(new en(fq.co, 6));
                    eq.a(fq.cO, (t)object);
                    go.b = true;
                    go.c = s.a() + 30000L;
                }
            }
        }
        if (this.z == 6 || this.z == 14) {
            this.Y.d();
        }
        if (go.b && go.c - s.a() <= 0L) {
            this.m();
        }
        this.a_();
        this.b_();
        if (this.z == 2) {
            if (cl.S != null) {
                if (cl.S.b.a() != f || f == -1) {
                    f = cl.S.b.a();
                    this.u = this.Z * f + ac - 10 + eq.ai;
                    this.w = eq.ah - eq.ai - this.u / 2 + (eq.I ? eq.ai : 0);
                    this.y = (this.u - 6) / 32;
                    this.Q.b();
                    object = new en(fq.ar, 4);
                    this.T = new en(fq.bi, 8);
                    if (cx.g.cX.compareTo(cl.S.a) == 0) {
                        this.T.a = fq.dG;
                    }
                    en en2 = this.R;
                    if (eq.I) {
                        this.Q.a(this.T);
                        this.b(4);
                        en2.a(this.v + this.t - 12, this.w + 10, dg.N, "");
                        this.Q.a(en2);
                    } else {
                        this.Q.a(this.T);
                        this.Q.a(object);
                        this.b(4);
                        this.gT = en2;
                    }
                }
                if (ad > 0) {
                    --ad;
                }
            } else {
                this.Q.b();
                object = this.R;
                if (eq.I) {
                    ((en)object).a(this.v + this.t - 6, this.w + 4, dg.N, "");
                    this.Q.a(object);
                } else {
                    this.gT = object;
                }
            }
        } else if (this.z == 3 || this.z == 6 || this.z == 14) {
            this.X.a();
        } else if (this.z == 9) {
            if ((eq.au - this.au) / 1000L > 1L) {
                this.au += 1000L;
                this.at = (short)(this.at - 1);
                if (this.at <= 0) {
                    this.R.a();
                }
            }
        } else if (this.z == 10) {
            ++this.ay;
            if (this.ax == 0) {
                if (this.ay == 30) {
                    this.ay = 0;
                    this.ax = 1;
                }
            } else if (this.ax == 1) {
                if (this.ay == 1) {
                    r.b(29, r.b);
                    for (int i2 = 0; i2 < this.az.length - 1; ++i2) {
                        ek.a(41, this.az[i2][0], this.az[i2][1], this.az[this.az.length - 1][0], this.az[this.az.length - 1][1], 1);
                    }
                }
                if (this.ay >= 16) {
                    r.b(26, r.b);
                    this.ax = 2;
                    this.ay = 0;
                    this.Q.a(this.R);
                    this.b(0);
                    ek.a(33, this.az[this.az.length - 1][0], this.az[this.az.length - 1][1]);
                    ek.a(34, this.az[this.az.length - 1][0], this.az[this.az.length - 1][1]);
                }
            } else if (this.ax == 2) {
                // empty if block
            }
            for (int i3 = 0; i3 < ek.bN.a(); ++i3) {
                ae ae2 = (ae)ek.bN.a(i3);
                ae2.d();
                if (!ae2.dt) continue;
                ek.bN.d(ae2);
            }
        } else if (this.z == 11) {
            ++this.ay;
            if (this.ax == 0) {
                if (this.aC >= 0 && this.ay % 5 == 1) {
                    ek.a(34, this.az[this.aC][0], this.az[this.aC][1]);
                    this.aC = this.aC < this.aA.length - 1 ? ++this.aC : -1;
                }
                if (this.ay > 5 && this.ay % 5 == 1) {
                    if (this.aE == 0) {
                        ek.a(33, this.az[this.aD][0], this.az[this.aD][1]);
                    }
                    this.aA[this.aD].y = 1;
                    if (this.aD < this.aA.length - 1) {
                        ++this.aD;
                        r.b(29, r.b);
                    } else {
                        r.b(29, r.b);
                        this.aD = -1;
                        this.aC = -1;
                        this.ay = 0;
                        this.ax = 1;
                        this.Q.a(this.R);
                        this.b(0);
                    }
                }
            }
            for (int i4 = 0; i4 < ek.bN.a(); ++i4) {
                ae ae3 = (ae)ek.bN.a(i4);
                ae3.d();
                if (!ae3.dt) continue;
                ek.bN.d(ae3);
            }
        } else if (this.z == 12) {
            if (e.a().b()) {
                if (aI >= aH && eq.at % 40 == 20) {
                    eq.a(fq.gD);
                }
            } else {
                eq.b(fq.cO, new en(fq.co, -1));
            }
        }
    }

    public void a_() {
        if (this.z == 1) {
            this.X.a();
            if (eq.ax[2]) {
                this.X.e -= eq.aj;
                if (this.X.e < 0) {
                    this.X.e = 0;
                }
                eq.g(2);
            } else if (eq.ax[8]) {
                this.X.e += eq.aj;
                if (this.X.e > this.X.g) {
                    this.X.e = this.X.g;
                }
                eq.g(8);
            }
        } else if (this.z == 2) {
            if (cl.S != null) {
                if (eq.ax[2]) {
                    --this.k;
                    eq.g(2);
                } else if (eq.ax[8]) {
                    ++this.k;
                    eq.g(8);
                }
                this.k = this.a(this.k, cl.S.b.a() - 1, true);
            } else {
                this.gS = null;
            }
        } else if (this.z == 6 || this.z == 14) {
            if (eq.ax[2]) {
                this.Y.h -= eq.aj;
                eq.g(2);
            } else if (eq.ax[8]) {
                this.Y.h += eq.aj;
                eq.g(8);
            }
            if (this.Y.h > this.Y.l) {
                this.Y.h = this.Y.l;
            }
            if (this.Y.h < 0) {
                this.Y.h = 0;
            }
        } else if (this.z == 4) {
            if (eq.ax[2]) {
                --this.k;
                eq.g(2);
            } else if (eq.ax[8]) {
                ++this.k;
                eq.g(8);
            }
            this.k = this.a(this.k, 2, true);
            if (eq.ax[4]) {
                switch (this.k) {
                    case 0: {
                        if (ag[0] <= 10) break;
                        ag[0] = ag[0] - 10;
                        break;
                    }
                    case 1: {
                        if (ag[1] <= 10) break;
                        ag[1] = ag[1] - 10;
                        break;
                    }
                    case 2: {
                        if (af != 1) break;
                        af = 0;
                    }
                }
                eq.g(4);
            } else if (eq.ax[6]) {
                switch (this.k) {
                    case 0: {
                        if (ag[0] >= 90) break;
                        ag[0] = ag[0] + 10;
                        break;
                    }
                    case 1: {
                        if (ag[1] >= 90) break;
                        ag[1] = ag[1] + 10;
                        break;
                    }
                    case 2: {
                        if (af != 0) break;
                        af = 1;
                    }
                }
                eq.g(6);
            }
        } else if (this.z == 7) {
            if (eq.ax[2]) {
                --this.k;
                eq.g(2);
            } else if (eq.ax[8]) {
                ++this.k;
                eq.g(8);
            }
            this.k = this.a(this.k, 2, true);
            if (eq.ax[4]) {
                if (this.ai[this.k] == 0) {
                    this.ai[this.k] = (byte)(fq.hR[this.k].length - 1);
                } else {
                    int n2 = this.k;
                    this.ai[n2] = (byte)(this.ai[n2] - 1);
                }
                eq.g(4);
            } else if (eq.ax[6]) {
                if (this.ai[this.k] == (byte)(fq.hR[this.k].length - 1)) {
                    this.ai[this.k] = 0;
                } else {
                    int n3 = this.k;
                    this.ai[n3] = (byte)(this.ai[n3] + 1);
                }
                eq.g(6);
            }
        } else if (this.z == 13) {
            if (eq.ax[2]) {
                --this.k;
                eq.g(2);
            } else if (eq.ax[8]) {
                ++this.k;
                eq.g(8);
            }
            this.k = this.a(this.k, 1, true);
            if (eq.ax[4]) {
                if (this.ai[this.k] == 0) {
                    this.ai[this.k] = 1;
                } else {
                    int n4 = this.k;
                    this.ai[n4] = (byte)(this.ai[n4] - 1);
                }
                eq.g(4);
            } else if (eq.ax[6]) {
                if (this.ai[this.k] == 1) {
                    this.ai[this.k] = 0;
                } else {
                    int n5 = this.k;
                    this.ai[n5] = (byte)(this.ai[n5] + 1);
                }
                eq.g(6);
            }
        } else if (this.z == 8) {
            if (eq.ax[4]) {
                --this.k;
                eq.g(4);
            } else if (eq.ax[6]) {
                ++this.k;
                eq.g(6);
            }
            this.k = this.a(this.k, r - 1, true);
        }
        if (this.Q != null) {
            int n6 = this.Q.a();
            if (!eq.I && n6 > 0) {
                en en2;
                int n7 = this.m--;
                if (eq.ax[4]) {
                    eq.g(4);
                } else if (eq.ax[6]) {
                    ++this.m;
                    eq.g(6);
                }
                this.m = this.a(this.m, n6 - 1, false);
                if (this.j == 2 && (en2 = (en)this.Q.a(this.m)) == this.R) {
                    this.m = 0;
                }
                if (n7 != this.m) {
                    for (int i2 = 0; i2 < n6; ++i2) {
                        en en3 = (en)this.Q.a(i2);
                        en3.h = i2 == this.m;
                    }
                }
            }
        }
        if (eq.ax[5]) {
            eq.g(5);
            if (this.Q != null && this.m < this.Q.a()) {
                ((en)this.Q.a(this.m)).a();
            }
        }
        super.a_();
    }

    public void b_() {
        int n2;
        int n3;
        if (this.z == 2) {
            if (cl.S != null && eq.b(this.v, this.w + eq.ai, this.t, this.u - eq.ai) && (n3 = (eq.aq - (this.w + eq.ai)) / this.Z) >= 0 && n3 <= cl.S.b.a() - 1) {
                r.b(42, r.b);
                this.k = n3;
                this.k = this.a(this.k, cl.S.b.a() - 1, false);
                ad = 3;
                this.k();
                eq.aa = false;
            }
        } else if (this.z == 4) {
            n3 = this.w + this.Z + 11;
            n2 = this.v + 30 - (eq.I ? 10 : 0) + m.w.a(fq.hy[0]);
            if (eq.b(n2, n3 - 5, 40, 20)) {
                r.b(42, r.b);
                ag[0] = ag[0] < 90 ? ag[0] + 10 : 10;
                eq.aa = false;
            } else if (eq.b(n2, n3 + this.Z - 5, 40, 20)) {
                r.b(42, r.b);
                ag[1] = ag[1] < 90 ? ag[1] + 10 : 10;
                eq.aa = false;
            } else if (eq.b(this.v + 30 - (eq.I ? 10 : 0), n3 + this.Z * 2, 120, 20)) {
                r.b(42, r.b);
                af = af == 0 ? 1 : 0;
                eq.aa = false;
            }
        } else if (this.z == 7) {
            n2 = this.v;
            n3 = this.w + this.Z + 11;
            if (eq.b(n2, n3 - 4, this.t, 20)) {
                r.b(42, r.b);
                this.ai[0] = this.ai[0] == (byte)(fq.hR[0].length - 1) ? (byte)0 : (byte)(this.ai[0] + 1);
                eq.aa = false;
            } else if (eq.b(n2, n3 + this.Z - 4, this.t, 20)) {
                r.b(42, r.b);
                this.ai[1] = this.ai[1] == (byte)(fq.hR[1].length - 1) ? (byte)0 : (byte)(this.ai[1] + 1);
                eq.aa = false;
            } else if (eq.b(n2, n3 + this.Z * 2, this.t, 20)) {
                r.b(42, r.b);
                this.ai[2] = this.ai[2] == (byte)(fq.hR[2].length - 1) ? (byte)0 : (byte)(this.ai[2] + 1);
                eq.aa = false;
            }
        } else if (this.z == 13) {
            n2 = this.v;
            n3 = this.w + this.Z + 11;
            if (eq.b(n2, n3 - 4, this.t, 20)) {
                r.b(42, r.b);
                dy.aj[0] = aj[0] == 1 ? (byte)0 : (byte)(aj[0] + 1);
                eq.aa = false;
            } else if (eq.b(n2, n3 + this.Z - 4, this.t, 20)) {
                r.b(42, r.b);
                dy.aj[1] = aj[1] == 1 ? (byte)0 : (byte)(aj[1] + 1);
                eq.aa = false;
            }
        } else if (this.z == 6 || this.z == 14) {
            this.Y.b();
        } else if (this.z == 8) {
            n3 = this.w + eq.ai + this.Z;
            n2 = this.v + this.ao / 2;
            for (int i2 = 0; i2 < r; ++i2) {
                if (!eq.b(n2 + i2 * this.ao - 20, n3 - 20, 40, 40)) continue;
                r.b(42, r.b);
                eq.aa = false;
                this.c(i2);
                break;
            }
        } else if (this.z == 5 && eq.b(0, 0, eq.ae, eq.af)) {
            this.U.a();
            eq.aa = false;
        }
        if (this.Q != null) {
            for (n3 = 0; n3 < this.Q.a(); ++n3) {
                en en2 = (en)this.Q.a(n3);
                en2.c();
            }
        }
    }

    public void k() {
        if (cl.S == null) {
            return;
        }
        cb cb2 = (cb)cl.S.b.a(this.k);
        if (cb2.b.compareTo(cx.g.cX) == 0) {
            return;
        }
        t t2 = new t("MsgDiaLog menu");
        en en2 = new en(fq.bk, 9, this);
        t2.a(en2);
        en en3 = new en(fq.ci, 14, this);
        t2.a(en3);
        if (cx.g.cX.compareTo(cl.S.a) == 0) {
            String string = cb2.b;
            if (string.length() > 8) {
                string = string.substring(0, 7) + "...";
            }
            en en4 = new en(fq.bF + string + " " + fq.bi, 6, this);
            t2.a(en4);
        }
        eq.t.a(t2, 2, cb2.b, false, null);
    }

    private void o() {
        en en2;
        Object object;
        if (cl.S == null) {
            return;
        }
        cb cb2 = (cb)cl.S.b.a(this.k);
        t t2 = new t("MsgChat menu2");
        if (cb2.b.compareTo(cx.g.cX) != 0) {
            object = cb2.b;
            if (((String)object).length() > 8) {
                object = ((String)object).substring(0, 7) + "...";
            }
            en2 = new en(fq.bF + " " + (String)object + " " + fq.bi, 6, this);
            t2.a(en2);
        }
        object = new en(fq.bi, 8, this);
        t2.a(object);
        en2 = new en(fq.bj, 7, this);
        t2.a(en2);
        en en3 = new en(fq.gg, 15, this);
        t2.a(en3);
        eq.t.a(t2, 2, fq.dG, false, null);
    }

    public void l() {
        if (eq.x != null) {
            eq.x = null;
        } else {
            eq.y = null;
        }
    }

    public void c(int n2) {
        if (ap[n2][1] == 0) {
            if (cl.N[ap[n2][0]] > 0) {
                dy.ap[n2][1] = 1;
                cl.q = 1;
            } else {
                eq.a(fq.bE);
            }
        } else {
            dy.ap[n2][1] = 0;
            cl.q = 0;
            for (int i2 = 0; i2 < ap.length; ++i2) {
                if (ap[i2][1] != 1) continue;
                cl.q = 1;
                break;
            }
        }
        bl.b();
    }

    public void m() {
        go.b = true;
        go.c = s.a() + 30000L;
        if (eq.b.u()) {
            if (dh.k) {
                eq.d.a();
                byte[] byArray = ez.a("user_pass");
                if (byArray != null) {
                    try {
                        dc.m();
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    eq.r();
                    gq.a().a(dc.m.l(), dc.n.l(), er.a, "0", "0", "0", dh.j, gd.L);
                    aT = true;
                    cx.g.aI();
                    if (dm.l == null || ej.bg == null) {
                        gq.a().i((byte)61);
                    }
                    this.l();
                } else {
                    eq.d.a();
                    this.l();
                }
            }
        } else {
            byte[] byArray = ez.a("user_pass");
            if (byArray != null) {
                try {
                    dc.m();
                }
                catch (Exception exception) {
                    // empty catch block
                }
                eq.r();
                gq.a().a(dc.m.l(), dc.n.l(), er.a, "0", "0", "0", dh.j, gd.L);
                aT = true;
                cx.g.aI();
                if (dm.l == null || ej.bg == null) {
                    gq.a().i((byte)61);
                }
                this.l();
            } else {
                eq.d.a();
                this.l();
            }
        }
        eq.a(fq.cp, new en(fq.ac, 7));
        eq.V = s.a();
    }

    public static void n() {
        if (aj != null) {
            r.f = aj[0] == 0;
            boolean bl2 = r.g = aj[1] == 0;
            if (!r.f) {
                r.b();
            } else if (dc.y == 0) {
                r.a(0, r.c, true);
            } else {
                r.a(1, r.c, true);
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            try {
                dataOutputStream.writeByte(aj[0]);
                dataOutputStream.writeByte(aj[1]);
                ez.a("isVolume", byteArrayOutputStream.toByteArray());
                dataOutputStream.close();
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    static {
        r = 0;
        ac = 52;
        ad = 0;
        af = 0;
        ag = new int[]{50, 50};
        aj = null;
        ak = new t("MsgDiaLog vecListEvent");
        aM = 0;
        aT = false;
    }
}

