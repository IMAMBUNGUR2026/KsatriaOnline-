/*
 * Decompiled with CFR 0.152.
 */
public class bk
extends ey {
    public static final int a = 0;
    public static final int b = 1;
    public static final int c = 2;
    public static final int d = 3;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 0;
    public static final int h = 1;
    public static t i = new t("MainQuest vecQuestList");
    public static t j = new t("MainQuest vecQuestFinish");
    public static t k = new t("MainQuest vecQuestDoing_Main");
    public static t l = new t("MainQuest vecQuestDoing_Sub");
    public byte m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public boolean s = false;
    public boolean t;
    public String u;
    public String v;
    public String w;
    public String[] x;
    public String[] y;
    public String[] z;
    public String A;
    public String B;
    public String C;
    public short[] D;
    public short[] E;
    public short[] F;
    int G = 0;

    public bk(int n2, boolean bl2, String string, int n3, String string2, byte by2, String string3) {
        this.n = n2;
        this.t = bl2;
        this.p = n3;
        this.q = n3;
        this.u = string;
        this.A = string2;
        this.B = string3;
        this.m = by2;
        this.r = 0;
        this.y = m.a(string2, ">");
    }

    public bk(int n2, boolean bl2, String string, int n3, String string2, String string3) {
        this.n = n2;
        this.t = bl2;
        this.o = n3;
        this.q = n3;
        this.u = string;
        this.A = string2;
        this.B = string3;
        this.z = m.x.b(string3, dw.U - 35);
        this.r = 1;
        this.y = m.a(string2, ">");
    }

    public bk(int n2, boolean bl2, String string, String string2, byte by2, String string3, int n3, short[] sArray, short[] sArray2, short[] sArray3, int n4) {
        this.n = n2;
        this.t = bl2;
        this.o = n3;
        this.q = n3;
        this.u = string;
        this.m = by2;
        this.w = string3;
        this.B = string2;
        this.D = sArray;
        this.E = sArray2;
        this.F = sArray3;
    }

    public bk(int n2, boolean bl2, String string, String string2, int n3, String string3) {
        this.n = n2;
        this.t = bl2;
        this.u = string;
        this.w = string3;
        this.B = string2;
        this.o = n3;
        this.q = n3;
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (eq.t.u != null && !eq.t.u.b()) {
                    return;
                }
                this.d();
                break;
            }
            case 1: {
                String string;
                if (eq.t.u != null && !eq.t.u.b()) {
                    return;
                }
                bi bi2 = bi.a(this.q, (byte)2);
                if (bi2 != null) {
                    bi2.dI = null;
                }
                if ((string = this.B) == null) {
                    string = "sai roi";
                }
                cx.g.dI = null;
                if (this.m == 3) {
                    gq.a().a((short)this.n, (byte)(!this.t ? 1 : 0), (byte)1);
                } else {
                    eq.a(string, this.u, this.n, this.r, (byte)(!this.t ? 1 : 0));
                }
                cx.g.R = null;
                cx.b().gU = null;
                eq.o();
                eq.aa = false;
            }
        }
    }

    public void a() {
        this.G = 0;
        cx.g.R = this;
        this.d();
    }

    public void b() {
        if (this.w == null || bi.a(this.q, (byte)2) == null) {
            return;
        }
        bi.a((int)this.q, (byte)2).da = this.B;
    }

    public en c() {
        en en2 = null;
        en2 = this.G < this.y.length - 1 ? new en(fq.af, 0, this) : new en(fq.af, 1, this);
        return en2;
    }

    public void d() {
        if (bi.a(this.q, (byte)2) == null) {
            cx.g.R = null;
            return;
        }
        if (this.y[this.G].trim().startsWith("0")) {
            bi.a((int)this.q, (byte)2).dI = null;
            t t2 = new t("MainQuest menu");
            en en2 = this.c();
            t2.a(en2);
            eq.t.a(t2, this.y[this.G].substring(1, this.y[this.G].length()), cx.g.cP, (byte)0, true, 0);
        } else {
            cx.g.dI = null;
            t t3 = new t("MainQuest menu2");
            en en3 = this.c();
            t3.a(en3);
            eq.t.a(t3, this.y[this.G].substring(1, this.y[this.G].length()), this.q, (byte)2, true, 0);
        }
        ++this.G;
    }

    public static void a(int n2) {
        int n3;
        bk bk2;
        int n4;
        bh bh2 = (bh)bi.a(n2, (byte)1);
        if (bh2 == null) {
            return;
        }
        String string = "";
        for (n4 = 0; n4 < k.a(); ++n4) {
            bk2 = (bk)k.a(n4);
            if (bk2.m != 1) continue;
            for (n3 = 0; n3 < bk2.D.length; ++n3) {
                if (bk2.D[n3] != bh2.y || bk2.F[n3] >= bk2.E[n3]) continue;
                int n5 = n3;
                bk2.F[n5] = (short)(bk2.F[n5] + 1);
                if (string.length() > 0) {
                    string = string + " , ";
                }
                string = string + bk2.F[n3] + "/" + bk2.E[n3];
            }
        }
        for (n4 = 0; n4 < l.a(); ++n4) {
            bk2 = (bk)l.a(n4);
            if (bk2.m != 1) continue;
            for (n3 = 0; n3 < bk2.D.length; ++n3) {
                if (bk2.D[n3] != bh2.y || bk2.F[n3] >= bk2.E[n3]) continue;
                int n6 = n3;
                bk2.F[n6] = (short)(bk2.F[n6] + 1);
                if (string.length() > 0) {
                    string = string + " , ";
                }
                string = string + bk2.F[n3] + "/" + bk2.E[n3];
            }
        }
        if (string.length() > 0) {
            string = fq.eq + bh2.cX + ": " + string;
            eq.c(string);
        }
    }

    public static void a(int n2, String string) {
        int n3;
        bk bk2;
        int n4;
        String string2 = "";
        for (n4 = 0; n4 < k.a(); ++n4) {
            bk2 = (bk)k.a(n4);
            if (bk2.m != 0) continue;
            for (n3 = 0; n3 < bk2.D.length; ++n3) {
                if (bk2.D[n3] != n2 || bk2.F[n3] >= bk2.E[n3]) continue;
                int n5 = n3;
                bk2.F[n5] = (short)(bk2.F[n5] + 1);
                if (string2.length() > 0) {
                    string2 = string2 + " , ";
                }
                string2 = string2 + bk2.F[n3] + "/" + bk2.E[n3];
            }
        }
        for (n4 = 0; n4 < l.a(); ++n4) {
            bk2 = (bk)l.a(n4);
            if (bk2.m != 0) continue;
            for (n3 = 0; n3 < bk2.D.length; ++n3) {
                System.out.println(bk2.D[n3] + "  " + n2);
                if (bk2.D[n3] != n2 || bk2.F[n3] >= bk2.E[n3]) continue;
                int n6 = n3;
                bk2.F[n6] = (short)(bk2.F[n6] + 1);
                if (string2.length() > 0) {
                    string2 = string2 + " , ";
                }
                string2 = string2 + bk2.F[n3] + "/" + bk2.E[n3];
            }
        }
        if (string2.length() > 0) {
            string2 = fq.er + string + ": " + string2;
            eq.c(string2);
        }
    }
}

