/*
 * Decompiled with CFR 0.152.
 */
public final class ex
extends cg {
    public static et a = new et("MainQuest vecQuestList");
    public static et b = new et("MainQuest vecQuestFinish");
    public static et c = new et("MainQuest vecQuestDoing_Main");
    public static et d = new et("MainQuest vecQuestDoing_Sub");
    public byte e;
    public int f;
    public int g;
    public int h;
    public int i;
    private int r;
    public boolean j;
    public String k;
    public String l;
    private String[] s;
    public String[] m;
    private String t;
    public String n;
    public short[] o;
    public short[] p;
    public short[] q;
    private int u = 0;

    public ex(int n2, boolean bl2, String string, int n3, String string2, byte by2, String string3) {
        this.f = n2;
        this.j = bl2;
        this.h = n3;
        this.i = n3;
        this.k = string;
        this.t = string3;
        this.e = by2;
        this.r = 0;
        this.s = o.a(string2, ">");
    }

    public ex(int n2, boolean bl2, String string, int n3, String string2, String string3) {
        this.f = n2;
        this.j = bl2;
        this.g = n3;
        this.i = n3;
        this.k = string;
        this.t = string3;
        this.m = o.j.a(string3, fm.S - 35);
        this.r = 1;
        this.s = o.a(string2, ">");
    }

    public ex(int n2, boolean bl2, String string, String string2, byte by2, String string3, int n3, short[] sArray, short[] sArray2, short[] sArray3) {
        this.f = n2;
        this.j = bl2;
        this.g = n3;
        this.i = n3;
        this.k = string;
        this.e = by2;
        this.l = string3;
        this.t = string2;
        this.o = sArray;
        this.p = sArray2;
        this.q = sArray3;
    }

    public ex(int n2, boolean bl2, String string, String string2, int n3, String string3) {
        this.f = n2;
        this.j = bl2;
        this.k = string;
        this.l = string3;
        this.t = string2;
        this.g = n3;
        this.i = n3;
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (fu.p.b != null && !fu.p.b.a()) {
                    return;
                }
                this.g();
                return;
            }
            case 1: {
                if (fu.p.b != null && !fu.p.b.a()) {
                    return;
                }
                Object object = fa.a(this.i, (byte)2);
                if (object != null) {
                    ((fa)object).dk = null;
                }
                if ((object = this.t) == null) {
                    object = "sai roi";
                }
                cn.g.dk = null;
                if (this.e == 3) {
                    q.a().a((short)this.f, (byte)(!this.j ? 1 : 0), (byte)1);
                } else {
                    fu.a((String)object, this.k, this.f, this.r, (byte)(!this.j ? 1 : 0));
                }
                cn.g.M = null;
                cn.b().aa = null;
                fu.m();
                fu.T = false;
            }
        }
    }

    public final void b() {
        this.u = 0;
        cn.g.M = this;
        this.g();
    }

    public final void c() {
        if (this.l == null || fa.a(this.i, (byte)2) == null) {
            return;
        }
        fa.a((int)this.i, (byte)2).cE = this.t;
    }

    private bt f() {
        bt bt2 = null;
        bt2 = this.u < this.s.length - 1 ? new bt(df.ab, 0, this) : new bt(df.ab, 1, this);
        return bt2;
    }

    private void g() {
        if (fa.a(this.i, (byte)2) == null) {
            cn.g.M = null;
            return;
        }
        if (this.s[this.u].trim().startsWith("0")) {
            fa.a((int)this.i, (byte)2).dk = null;
            et et2 = new et("MainQuest menu");
            bt bt2 = this.f();
            et2.a(bt2);
            fu.p.a(et2, this.s[this.u].substring(1, this.s[this.u].length()), cn.g.ct, (byte)0, true, 0);
        } else {
            cn.g.dk = null;
            et et3 = new et("MainQuest menu2");
            bt bt3 = this.f();
            et3.a(bt3);
            fu.p.a(et3, this.s[this.u].substring(1, this.s[this.u].length()), this.i, (byte)2, true, 0);
        }
        ++this.u;
    }

    public static void a(int n2) {
        int n3;
        ex ex2;
        au au2 = (au)fa.a(n2, (byte)1);
        if (au2 == null) {
            return;
        }
        String string = "";
        int n4 = 0;
        while (n4 < c.c()) {
            ex2 = (ex)c.a(n4);
            if (ex2.e == 1) {
                n3 = 0;
                while (n3 < ex2.o.length) {
                    if (ex2.o[n3] == au2.B && ex2.q[n3] < ex2.p[n3]) {
                        int n5 = n3;
                        ex2.q[n5] = (short)(ex2.q[n5] + 1);
                        if (string.length() > 0) {
                            string = String.valueOf(string) + " , ";
                        }
                        string = String.valueOf(string) + ex2.q[n3] + "/" + ex2.p[n3];
                    }
                    ++n3;
                }
            }
            ++n4;
        }
        n4 = 0;
        while (n4 < d.c()) {
            ex2 = (ex)d.a(n4);
            if (ex2.e == 1) {
                n3 = 0;
                while (n3 < ex2.o.length) {
                    if (ex2.o[n3] == au2.B && ex2.q[n3] < ex2.p[n3]) {
                        int n6 = n3;
                        ex2.q[n6] = (short)(ex2.q[n6] + 1);
                        if (string.length() > 0) {
                            string = String.valueOf(string) + " , ";
                        }
                        string = String.valueOf(string) + ex2.q[n3] + "/" + ex2.p[n3];
                    }
                    ++n3;
                }
            }
            ++n4;
        }
        if (string.length() > 0) {
            string = String.valueOf(df.dE) + au2.cB + ": " + string;
            fu.c(string);
        }
    }

    public static void a(int n2, String string) {
        int n3;
        ex ex2;
        String string2 = "";
        int n4 = 0;
        while (n4 < c.c()) {
            ex2 = (ex)c.a(n4);
            if (ex2.e == 0) {
                n3 = 0;
                while (n3 < ex2.o.length) {
                    if (ex2.o[n3] == n2 && ex2.q[n3] < ex2.p[n3]) {
                        int n5 = n3;
                        ex2.q[n5] = (short)(ex2.q[n5] + 1);
                        if (string2.length() > 0) {
                            string2 = String.valueOf(string2) + " , ";
                        }
                        string2 = String.valueOf(string2) + ex2.q[n3] + "/" + ex2.p[n3];
                    }
                    ++n3;
                }
            }
            ++n4;
        }
        n4 = 0;
        while (n4 < d.c()) {
            ex2 = (ex)d.a(n4);
            if (ex2.e == 0) {
                n3 = 0;
                while (n3 < ex2.o.length) {
                    System.out.println(String.valueOf(ex2.o[n3]) + "  " + n2);
                    if (ex2.o[n3] == n2 && ex2.q[n3] < ex2.p[n3]) {
                        int n6 = n3;
                        ex2.q[n6] = (short)(ex2.q[n6] + 1);
                        if (string2.length() > 0) {
                            string2 = String.valueOf(string2) + " , ";
                        }
                        string2 = String.valueOf(string2) + ex2.q[n3] + "/" + ex2.p[n3];
                    }
                    ++n3;
                }
            }
            ++n4;
        }
        if (string2.length() > 0) {
            string2 = String.valueOf(df.dF) + string + ": " + string2;
            fu.c(string2);
        }
    }
}

