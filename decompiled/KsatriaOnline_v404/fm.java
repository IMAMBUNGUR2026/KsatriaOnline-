/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;

public class fm
extends ey {
    public boolean a;
    public t b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public static int k;
    public static int l;
    public static int m;
    public static int n;
    public static int o;
    public static int p;
    int q;
    int r;
    String s = "";
    String[] t;
    public ea u;
    public static boolean v;
    public static boolean w;
    public static boolean x;
    public static boolean y;
    public static byte z;
    public static final byte A = 0;
    public static final byte B = 1;
    public static final byte C = 2;
    t D;
    public static bi E;
    int F;
    int G;
    public static int H;
    byte I;
    byte J = 0;
    int K;
    int L;
    boolean M;
    public boolean N = false;
    int O;
    boolean P = false;
    en Q;
    en R;
    public en S;
    int T;
    int U;
    public int V;
    int W = 0;
    boolean X = false;
    private int aa;
    private int ab;
    private int[] ac = new int[3];
    private boolean ad;
    private boolean ae;
    private int af;
    private int ag;
    int Y;
    int Z;

    public void a(t t2, int n2, String string, boolean bl2, t t3) {
        y = false;
        this.N = false;
        this.af = 0;
        this.u = null;
        this.gT = null;
        z = 0;
        w = bl2;
        this.D = t3;
        this.d = 0;
        if (w && (this.D == null || this.D.a() == 0)) {
            return;
        }
        this.s = string;
        v = false;
        this.M = false;
        this.c = 0;
        this.q = n2;
        if (t2 == null || t2.a() == 0) {
            return;
        }
        this.b = t2;
        this.a = true;
        if (n2 == -1) {
            this.b.a(new en(fq.ac, 1, this));
            this.j = 0;
            this.g = 60;
            this.h = 60;
            for (int i2 = 0; i2 < t2.a(); ++i2) {
                en en2 = (en)t2.a(i2);
                int n3 = m.y.a(en2.a);
                if (n3 <= this.g - 8) continue;
                en2.c = m.q.b(en2.a, this.g - 8);
            }
            this.V = t2.a() * this.g - 1;
            if (this.V > eq.ae - 2) {
                this.V = eq.ae - 2;
            }
            this.e = eq.ag - this.V / 2;
            if (this.e < 1) {
                this.e = 1;
            }
            this.f = eq.af - this.h - (eq.ai + 1);
            if (eq.I) {
                this.f -= 3;
            }
            this.f += 27;
            this.i = this.f;
            o = this.b.a() * this.g - eq.ae;
            if (o < 0) {
                o = 0;
            }
            k = 0;
            l = 0;
            p = 50;
        } else {
            if (w) {
                E = (bi)this.D.a(0);
            }
            this.g = eq.ai;
            if (eq.I) {
                this.g = 32;
            }
            this.r = eq.af / 4 * 3 / this.g - (bl2 ? 2 : 1);
            if (eq.I) {
                ++this.r;
            }
            this.V = eq.ae / 3;
            if (this.V < m.s.a(string) + 30) {
                this.V = m.s.a(string) + 30;
            }
            this.j = eq.ai;
            if (bl2) {
                this.j += this.g;
            }
            int n4 = 120;
            int n5 = 30;
            if (bl2) {
                n5 = 50;
            }
            for (int i3 = 0; i3 < t2.a(); ++i3) {
                en en3 = (en)t2.a(i3);
                int n6 = m.s.a(en3.a) + n5;
                if (n6 <= n4) continue;
                n4 = n6;
            }
            if (this.V < n4) {
                this.V = n4;
            }
            if (this.V > eq.ae) {
                this.V = eq.ae;
            }
            k = 0;
            l = 0;
            en en4 = null;
            en4 = eq.I ? new en(fq.ac, 1, this) : new en(fq.al, 1, this);
            if (t2.a() > this.r) {
                this.h = this.r * this.g + 8;
                o = (t2.a() - this.r) * this.g;
            } else {
                this.h = t2.a() * this.g + 8;
                o = 0;
            }
            this.f();
            this.i = this.f;
            if (en4 != null) {
                if (eq.I) {
                    en4.a(this.e + this.V - 11, this.f - this.j + eq.ai / 2 - 2, dg.N, "");
                }
                this.gT = en4;
            }
        }
        if (eq.I) {
            this.c = -1;
        }
        y = true;
        this.b();
    }

    public void b(t t2, int n2, String string, boolean bl2, t t3) {
        this.N = true;
        y = false;
        this.af = 0;
        this.u = null;
        this.gT = null;
        z = 0;
        w = bl2;
        this.D = t3;
        this.d = 0;
        if (w && (this.D == null || this.D.a() == 0)) {
            return;
        }
        this.s = string;
        v = false;
        this.M = false;
        this.c = 0;
        this.q = n2;
        if (t2 == null || t2.a() == 0) {
            return;
        }
        this.b = t2;
        this.a = true;
        if (n2 == -1) {
            this.b.a(new en(fq.ac, 1, this));
            this.j = 0;
            this.g = 60;
            this.h = 60;
            for (int i2 = 0; i2 < t2.a(); ++i2) {
                en en2 = (en)t2.a(i2);
                int n3 = m.y.a(en2.a);
                if (n3 <= this.g - 8) continue;
                en2.c = m.q.b(en2.a, this.g - 8);
            }
            this.V = t2.a() * this.g - 1;
            if (this.V > eq.ae - 2) {
                this.V = eq.ae - 2;
            }
            this.e = eq.ag - this.V / 2;
            if (this.e < 1) {
                this.e = 1;
            }
            this.f = eq.af - this.h - (eq.ai + 1);
            if (eq.I) {
                this.f -= 3;
            }
            this.f += 27;
            this.i = this.f;
            o = this.b.a() * this.g - eq.ae;
            if (o < 0) {
                o = 0;
            }
            k = 0;
            l = 0;
            p = 50;
        } else {
            if (w) {
                E = (bi)this.D.a(0);
            }
            this.g = eq.ai;
            if (eq.I) {
                this.g = 32;
            }
            this.r = eq.af / 4 * 3 / this.g - (bl2 ? 2 : 1);
            if (eq.I) {
                ++this.r;
            }
            this.V = eq.ae / 3;
            if (this.V < m.s.a(string) + 30) {
                this.V = m.s.a(string) + 30;
            }
            this.j = eq.ai;
            if (bl2) {
                this.j += this.g;
            }
            int n4 = 120;
            int n5 = 30;
            if (bl2) {
                n5 = 50;
            }
            for (int i3 = 0; i3 < t2.a(); ++i3) {
                en en3 = (en)t2.a(i3);
                int n6 = m.s.a(en3.a) + n5;
                if (n6 <= n4) continue;
                n4 = n6;
            }
            if (this.V < n4) {
                this.V = n4;
            }
            if (this.V > eq.ae) {
                this.V = eq.ae;
            }
            k = 0;
            l = 0;
            en en4 = null;
            en4 = eq.I ? new en(fq.ac, 1, this) : new en(fq.al, 1, this);
            if (t2.a() > this.r) {
                this.h = this.r * this.g + 8;
                o = (t2.a() - this.r) * this.g;
            } else {
                this.h = t2.a() * this.g + 8;
                o = 0;
            }
            this.f();
            this.i = this.f;
            if (en4 != null) {
                if (eq.I) {
                    en4.a(this.e + this.V - 11, this.f - this.j + eq.ai / 2 - 2, dg.N, "");
                }
                this.gT = en4;
            }
        }
        if (eq.I) {
            this.c = -1;
        }
        y = true;
        this.b();
    }

    public void c(t t2, int n2, String string, boolean bl2, t t3) {
        y = false;
        this.N = false;
        this.af = 0;
        this.u = null;
        this.gT = null;
        z = 0;
        w = bl2;
        this.D = t3;
        this.d = 0;
        if (w && (this.D == null || this.D.a() == 0)) {
            return;
        }
        this.s = string;
        v = false;
        this.M = false;
        this.c = 0;
        this.q = n2;
        if (t2 == null || t2.a() == 0) {
            return;
        }
        this.b = t2;
        this.a = true;
        if (n2 == -1) {
            this.b.a(new en(fq.ac, 1, this));
            this.j = 0;
            this.g = 60;
            this.h = 60;
            for (int i2 = 0; i2 < t2.a(); ++i2) {
                en en2 = (en)t2.a(i2);
                int n3 = m.y.a(en2.a);
                if (n3 <= this.g - 8) continue;
                en2.c = m.q.b(en2.a, this.g - 8);
            }
            this.V = t2.a() * this.g - 1;
            if (this.V > eq.ae - 2) {
                this.V = eq.ae - 2;
            }
            this.e = eq.ag - this.V / 2;
            if (this.e < 1) {
                this.e = 1;
            }
            this.f = eq.af - this.h - (eq.ai + 1);
            if (eq.I) {
                this.f -= 3;
            }
            this.f += 27;
            this.i = this.f;
            o = this.b.a() * this.g - eq.ae;
            if (o < 0) {
                o = 0;
            }
            k = 0;
            l = 0;
            p = 50;
        } else {
            if (w) {
                E = (bi)this.D.a(0);
            }
            this.g = eq.ai;
            if (eq.I) {
                this.g = 32;
            }
            this.r = eq.af / 4 * 3 / this.g - (bl2 ? 2 : 1);
            if (eq.I) {
                ++this.r;
            }
            this.V = eq.ae / 3;
            if (this.V < m.s.a(string) + 30) {
                this.V = m.s.a(string) + 30;
            }
            this.j = eq.ai;
            if (bl2) {
                this.j += this.g;
            }
            int n4 = 120;
            int n5 = 30;
            if (bl2) {
                n5 = 50;
            }
            for (int i3 = 0; i3 < t2.a(); ++i3) {
                en en3 = (en)t2.a(i3);
                int n6 = m.s.a(en3.a) + n5;
                if (n6 <= n4) continue;
                n4 = n6;
            }
            if (this.V < n4) {
                this.V = n4;
            }
            if (this.V > eq.ae) {
                this.V = eq.ae;
            }
            k = 0;
            l = 0;
            en en4 = null;
            en4 = eq.I ? new en(fq.ac, 1, this) : new en(fq.al, 1, this);
            if (t2.a() > this.r) {
                this.h = this.r * this.g + 8;
                o = (t2.a() - this.r) * this.g;
            } else {
                this.h = t2.a() * this.g + 8;
                o = 0;
            }
            this.f();
            this.i = this.f;
            if (en4 != null) {
                if (eq.I) {
                    en4.a(this.e + this.V - 11, this.f - this.j + eq.ai / 2 - 2, dg.N, "");
                }
                this.gT = en4;
            }
        }
        if (eq.I) {
            this.c = -1;
        }
        y = true;
        this.b();
    }

    public void a(t t2, int n2, int n3, int n4, String string) {
        y = false;
        this.N = false;
        this.af = 0;
        this.gT = null;
        this.u = null;
        w = false;
        this.D = null;
        if (t2 == null) {
            return;
        }
        this.s = string;
        v = false;
        z = 0;
        this.c = 0;
        this.F = n3;
        this.G = n4;
        this.q = n2;
        this.M = false;
        this.a = true;
        this.b = new t("Menu2 menuItem2");
        this.g = eq.ai;
        if (eq.I) {
            this.g = 32;
        }
        this.r = eq.af / 4 * 3 / this.g - 1;
        if (eq.I) {
            ++this.r;
        }
        this.V = eq.ae / 3;
        this.j = this.g;
        int n5 = 120;
        if (n5 < m.s.a(string) + 30) {
            n5 = m.s.a(string) + 30;
        }
        for (int i2 = 0; i2 < t2.a(); ++i2) {
            en en2 = (en)t2.a(i2);
            en en3 = new en(en2.a, 2, this);
            int n6 = m.s.a(en2.a) + 20;
            if (n6 > n5) {
                n5 = n6;
            }
            this.b.a(en3);
        }
        en en4 = null;
        en4 = eq.I ? new en(fq.ac, 1, this) : new en(fq.al, 1, this);
        this.V = n5;
        if (this.V > eq.ae) {
            this.V = eq.ae;
        }
        if (this.b.a() > this.r) {
            this.h = this.r * this.g + 8;
            o = (this.b.a() - this.r) * this.g;
        } else {
            this.h = this.b.a() * this.g + 8;
            o = 0;
        }
        k = 0;
        l = 0;
        this.f();
        this.i = this.f;
        if (en4 != null) {
            if (eq.I) {
                en4.a(this.e + this.V - 11, this.f - this.j + eq.ai / 2 - 2, dg.N, "");
            }
            this.gT = en4;
        }
        if (eq.I) {
            this.c = -1;
        }
        y = true;
        this.b();
    }

    public void a(t t2, String string, int n2, byte by2, boolean bl2, int n3) {
        y = false;
        this.N = false;
        this.af = 0;
        this.gT = null;
        z = 1;
        this.d = 0;
        this.s = string;
        v = false;
        this.M = false;
        w = false;
        this.G = n2;
        H = n2;
        this.I = by2;
        this.O = n3;
        this.c = 0;
        this.b = t2 == null || t2.a() == 0 ? new t("Menu2 menuItem3") : t2;
        this.a = true;
        this.g = eq.ai;
        if (eq.I) {
            this.g = 32;
        }
        this.r = 0;
        this.V = eq.ae - 10;
        if (this.V > 300) {
            this.V = 300;
        }
        this.t = m.w.b(string, this.V - 20);
        this.j = eq.ai;
        k = 0;
        l = 0;
        int n4 = this.t.length;
        if (!bl2) {
            this.b.a(new en(fq.ac, 1, this));
        } else if (n4 == 1) {
            n4 = 2;
        }
        this.h = (n4 + 2) * eq.aj + ((this.b.a() - 1) / 2 + 1) * (en.x + 5) + 5;
        o = 0;
        this.e = eq.ag - this.V / 2;
        this.i = this.f = eq.af - this.h - 10;
        this.u = new ea();
        this.u.a(string, 0, this.e + 10, this.f + 10 + eq.aj, this.V - 20, m.x);
        this.c();
        if (eq.I) {
            this.c = -1;
        }
        y = true;
        this.b();
    }

    public void a() {
        en en2;
        this.P = dg.ax;
        this.J = 1;
        y = false;
        this.N = false;
        this.af = 0;
        this.gT = null;
        z = (byte)2;
        this.d = 0;
        this.s = "";
        v = false;
        this.M = false;
        w = false;
        this.c = 0;
        this.V = eq.ae - 40;
        this.a = true;
        this.g = 40;
        k = 0;
        l = 0;
        this.K = 0;
        this.h = 40;
        this.L = (byte)(this.V / this.h);
        this.b = new t("Menu2 menuItems");
        en en3 = new en(fq.dq, 3, 2, (ey)this);
        en en4 = new en(fq.da, 4, 4, (ey)this);
        en en5 = new en(fq.cZ, 5, 3, (ey)this);
        en en6 = new en(fq.fk, 6, 0, (ey)this);
        en en7 = new en(fq.bw, 7, 1, (ey)this);
        this.S = new en(fq.hr, 14, 10, (ey)this);
        if (c.a) {
            this.Q = new en(fq.hS, 8, 5, (ey)this);
            this.Q.a = c.b == 1 ? fq.hT : (n.b == 1 ? fq.hT : fq.hS);
        } else {
            this.R = new en(fq.dD + "/" + fq.dC, 8, 5, (ey)this);
        }
        en en8 = new en(fq.ev, 11, 9, (ey)this);
        en en9 = new en(fq.do, 12, 8, (ey)this);
        this.b.a(this.S);
        this.b.a(en6);
        this.b.a(en7);
        if (cx.g.dm != null) {
            en2 = new en(fq.fA, 9, 6, (ey)this);
            this.b.a(en2);
        }
        if (cl.S != null) {
            en2 = new en(fq.bd, 10, 7, (ey)this);
            this.b.a(en2);
        }
        this.b.a(en3);
        this.b.a(en5);
        if (!s.i()) {
            this.b.a(en8);
        }
        this.b.a(en4);
        if (c.a) {
            this.b.a(this.Q);
        } else {
            this.b.a(this.R);
        }
        this.b.a(en9);
        if (this.L > this.b.a()) {
            this.L = this.b.a();
        }
        this.V = this.L * this.h;
        o = 0;
        this.e = !this.P ? eq.ag - this.V / 2 : 20;
        this.i = this.f = eq.af - 40;
        if (eq.I) {
            this.c = -1;
        }
        y = true;
        for (int i2 = 0; i2 < this.b.a(); ++i2) {
            en en10 = (en)this.b.a(i2);
            en10.b(this.e + this.h / 2 + i2 * this.h, this.f + this.h / 2, dg.S[en10.g], en10.a, 0, -32);
        }
        o = (this.b.a() - this.L) * this.h;
        this.c = -1;
        this.b();
    }

    public void b() {
        for (int i2 = 0; i2 < this.ac.length; ++i2) {
            this.ac[i2] = 0;
        }
        this.aa = 0;
        this.ab = 0;
        this.ad = false;
        this.ae = false;
        this.af = 0;
        this.ag = 0;
    }

    public void c() {
        int n2 = this.b.a();
        if (n2 == 1) {
            this.T = this.e + this.V / 2;
            this.U = 0;
        } else if (n2 == 2) {
            this.U = 20;
            this.T = this.e + this.V / 2 - this.U / 2 - en.w / 2;
        } else {
            this.U = 20;
            this.T = this.e + this.V / 2 - this.U / 2 - en.w / 2;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            en en2 = (en)this.b.a(i2);
            if (n2 == 3 && i2 == 2) {
                en2.a(this.e + this.V / 2, this.f + this.h - en.x - (n2 - 1) / 2 * (en.x + 5) + 7 + i2 / 2 * (en.x + 5), null, en2.a);
            } else {
                en2.a(this.T + i2 % 2 * (en.w + this.U), this.f + this.h - en.x - (n2 - 1) / 2 * (en.x + 5) + 7 + i2 / 2 * (en.x + 5), null, en2.a);
            }
            if (i2 != 0) continue;
            en2.h = true;
        }
    }

    public void f() {
        switch (this.q) {
            case 0: {
                this.e = 2;
                this.f = eq.af - eq.ai - this.h - 2;
                if (!eq.I) break;
                this.f += eq.ai;
                break;
            }
            case 1: {
                this.e = eq.ae - this.V - 2;
                this.f = eq.af - eq.ai - this.h - 2;
                if (!eq.I) break;
                this.f += eq.ai;
                break;
            }
            case 2: 
            case 4: {
                this.e = eq.ag - this.V / 2;
                this.f = eq.af / 2 - this.h / 2 - 2 + this.g / 2 + 6;
                break;
            }
            case 3: {
                this.e = 2;
                this.f = 2;
            }
        }
    }

    public void a(int n2, int n3) {
        t t2 = aw.ai;
        switch (n2) {
            case 0: {
                this.a = false;
                en en2 = (en)this.b.a(this.c);
                this.a(en2);
                break;
            }
            case 2: {
                gq.a().b((short)this.G, (byte)this.F, (byte)this.c);
                this.a = false;
                eq.aa = false;
                break;
            }
            case 3: {
                this.a = false;
                cx.b().q();
                break;
            }
            case 4: {
                this.a = false;
                cx.b().L.a();
                break;
            }
            case 5: {
                this.a = false;
                cx.b().K.a();
                break;
            }
            case 6: {
                this.a = false;
                ed.bj.a();
                break;
            }
            case 7: {
                cx.b().I.a();
                break;
            }
            case 8: {
                if (c.a) {
                    eq.c(fq.hU, new en(fq.ab, 13, this));
                    break;
                }
                ed.bk.a();
                break;
            }
            case 9: {
                ed.bl.a();
                break;
            }
            case 10: {
                cx.b().D.a();
                break;
            }
            case 11: {
                if (s.h()) {
                    t t3 = new t("Menu2 vec2");
                    for (int i2 = 0; i2 < TemMidlet.google_listGems.length; ++i2) {
                        en en3 = new en(TemMidlet.google_listGems[i2], 20, i2, (ey)this);
                        en3.a(ey.hD, 1, 1);
                        t3.a(en3);
                    }
                    eq.t.a(t3, 2, fq.ev, false, null);
                    break;
                }
                if (TemMidlet.currentIAPStore == 1) {
                    t t4 = new t("Menu2 vec");
                    for (int i3 = 0; i3 < TemMidlet.listGems.length; ++i3) {
                        en en4 = new en(TemMidlet.listGems[i3], 20, i3, (ey)this);
                        en4.a(ey.hD, 1, 1);
                        t4.a(en4);
                    }
                    eq.t.a(t4, 2, fq.ev, false, null);
                    break;
                }
                if (TemMidlet.currentIAPStore == 2) {
                    if (b.a) {
                        if (eq.S > 0) {
                            t t5 = new t("Menu2 vec2");
                            for (int i4 = 0; i4 < TemMidlet.google_listGems.length; ++i4) {
                                en en5 = new en(TemMidlet.google_listGems[i4], 20, i4, (ey)this);
                                en5.a(ey.hD, 1, 1);
                                t5.a(en5);
                            }
                            eq.t.a(t5, 2, fq.ev, false, null);
                            return;
                        }
                        if (eq.S <= 0) {
                            eq.a(fq.l);
                            return;
                        }
                    }
                    t t6 = new t("Menu2 vec2");
                    for (int i5 = 0; i5 < TemMidlet.google_listGems.length; ++i5) {
                        en en6 = new en(TemMidlet.google_listGems[i5], 20, i5, (ey)this);
                        en6.a(ey.hD, 1, 1);
                        t6.a(en6);
                    }
                    eq.t.a(t6, 2, fq.ev, false, null);
                    break;
                }
                gq.a().i((byte)-56);
                eq.a(fq.aQ);
                break;
            }
            case 12: {
                cx.g.ad();
                e.a().c();
                eq.d.a();
                cx.g = new cl(0, 0, "unname", 0, 0);
                break;
            }
            case 20: {
                if (s.h()) {
                    TemMidlet.makePurchase(TemMidlet.google_productIds[n3]);
                    break;
                }
                if (TemMidlet.currentIAPStore == 1) {
                    if (TemMidlet.isBlockNOKIAStore) {
                        eq.a("Comming soon !");
                        break;
                    }
                    if (TemMidlet.isBlockNOKIAStore) break;
                    eq.a(fq.aQ, new en(fq.ac, -1));
                    TemMidlet.makePurchase(TemMidlet.productIds[0]);
                    break;
                }
                if (TemMidlet.currentIAPStore != 2) break;
                TemMidlet.makePurchase(TemMidlet.google_productIds[n3]);
                break;
            }
            case 1: {
                this.k();
                break;
            }
            case 13: {
                if (n.b > 1) {
                    // empty if block
                }
                c.a();
                break;
            }
            case 14: {
                t t7 = new t("Menu2 vecngua");
                this.a = false;
                if (cx.g.fn != -1) {
                    ed.bm.a();
                    break;
                }
                for (int i6 = 0; i6 < t2.a(); ++i6) {
                    bg bg2 = (bg)t2.a(i6);
                    if (bg2 == null || bg2.u != 4 || !this.a((short)bg2.V)) continue;
                    t7.a(bg2);
                }
                if (t7.a() > 0) {
                    cx.b().a(t7);
                    break;
                }
                eq.a(fq.T);
            }
        }
        super.a(n2, n3);
    }

    public boolean a(short s2) {
        return s2 == 62 || s2 == 63 || s2 == 64 || s2 == 65 || s2 == 66;
    }

    public void g() {
        if (!x) {
            return;
        }
        if (!this.a) {
            return;
        }
        boolean bl2 = false;
        if (w) {
            if (eq.av[2]) {
                bl2 = true;
                --this.c;
                if (this.c < 0) {
                    this.c = this.b.a() - 1;
                }
                eq.f(2);
            } else if (eq.av[8]) {
                bl2 = true;
                ++this.c;
                if (this.c > this.b.a() - 1) {
                    this.c = 0;
                }
                eq.f(8);
            }
            int n2 = this.d--;
            if (eq.av[4]) {
                eq.f(4);
            }
            if (eq.av[6]) {
                ++this.d;
                eq.f(6);
            }
            this.d = this.a(this.d, this.D.a() - 1, true);
            if (this.d != n2) {
                E = (bi)this.D.a(this.d);
            }
        } else if (z == 1) {
            int n3 = this.c;
            if (eq.ax[4] || eq.ax[2]) {
                --this.c;
                eq.g(4);
                eq.g(2);
            } else if (eq.ax[6] || eq.ax[8]) {
                ++this.c;
                eq.g(6);
                eq.g(8);
            }
            this.c = this.a(this.c, this.b.a() - 1, false);
            if (n3 != this.c) {
                for (int i2 = 0; i2 < this.b.a(); ++i2) {
                    en en2 = (en)this.b.a(i2);
                    en2.h = i2 == this.c;
                }
            }
            if (eq.ax[5]) {
                eq.g(5);
                if (this.c < this.b.a() && this.c >= 0) {
                    ((en)this.b.a(this.c)).a();
                }
            }
        } else if (z == 0) {
            if (eq.av[2] || eq.av[4]) {
                bl2 = true;
                --this.c;
                if (this.c < 0) {
                    this.c = this.b.a() - 1;
                }
                eq.f(2);
                eq.f(4);
            } else if (eq.av[8] || eq.av[6]) {
                bl2 = true;
                ++this.c;
                if (this.c > this.b.a() - 1) {
                    this.c = 0;
                }
                eq.f(6);
                eq.f(8);
            }
        }
        if (bl2) {
            k = this.q == -1 ? this.c * this.g + this.g - eq.ae / 2 : (this.c + 1) * this.g - this.h / 2;
            if (k > o) {
                k = o;
            }
            if (k < 0) {
                k = 0;
            }
            if (this.c == this.b.a() - 1 || this.c == 0) {
                l = k;
            }
        }
        if (z == 0) {
            if (this.q == -1) {
                this.i();
            } else {
                this.m();
            }
            if (eq.aa && !eq.c(this.e - 5, this.i - 5 - this.j, this.V + 10, this.h + 10 + this.j) && !this.N) {
                this.k();
            }
        } else if (z == 2) {
            this.i();
            if (eq.aa && !eq.c(this.e - 5, this.f - 5, this.V + 10, this.h + 10)) {
                this.J = (byte)-1;
            }
        }
        super.a_();
    }

    public void i() {
        int n2;
        int n3;
        if (eq.Y) {
            if (!this.ad && eq.a(this.e, this.f, this.V, this.h)) {
                for (n3 = 0; n3 < this.ac.length; ++n3) {
                    this.ac[0] = eq.ap;
                }
                this.ab = eq.ap;
                this.ad = true;
                this.ae = this.ag != 0;
                this.ag = 0;
            } else if (this.ad) {
                ++this.aa;
                if (this.aa > 5 && this.ab == eq.ap && !this.ae) {
                    this.ab = -1000;
                    this.c = (k + eq.ap - this.e) / this.g;
                }
                if ((n3 = eq.ap - this.ac[0]) != 0 && this.c != -1) {
                    this.c = -1;
                }
                for (n2 = this.ac.length - 1; n2 > 0; --n2) {
                    this.ac[n2] = this.ac[n2 - 1];
                }
                this.ac[0] = eq.ap;
                if ((k -= n3) < 0) {
                    k = 0;
                }
                if (k > o) {
                    k = o;
                }
                if (l < 0 || l > o) {
                    n3 /= 2;
                }
                l -= n3;
            }
        }
        if (eq.ac && this.ad) {
            n3 = eq.ap - this.ac[0];
            eq.ac = false;
            if (ez.f(n3) < 20 && ez.f(eq.ap - this.ab) < 20 && !this.ae) {
                this.ag = 0;
                k = l;
                this.ab = -1000;
                this.c = (k + eq.ap - this.e) / this.g;
                this.aa = 0;
                this.af = 1;
            } else if (this.c != -1 && this.aa > 5) {
                this.aa = 0;
                this.af = 1;
            } else if (this.c == -1 && !this.ae) {
                if (l < 0) {
                    k = 0;
                } else if (l > o) {
                    k = o;
                } else {
                    n2 = eq.ap - this.ac[0] + (this.ac[0] - this.ac[1]) + (this.ac[1] - this.ac[2]);
                    n2 = n2 > 10 ? 10 : (n2 < -10 ? -10 : 0);
                    this.ag = -n2 * 100;
                }
            }
            this.ad = false;
            this.aa = 0;
            eq.ac = false;
        }
        if (eq.Z && this.ad) {
            this.ad = false;
        }
    }

    private void m() {
        int n2;
        en en2;
        if (eq.av[5]) {
            eq.o();
            eq.n();
            this.k();
            en2 = (en)this.b.a(this.c);
            this.a(en2);
        } else if (eq.av[12]) {
            eq.o();
            eq.n();
            this.k();
            en2 = (en)this.b.a(this.c);
            this.a(en2);
        }
        if (eq.aa && w) {
            int n3 = this.d--;
            if (eq.c(this.e + 13 - 14, this.i - this.j + eq.ai + this.g / 2 - 14, 28, 28)) {
                eq.aa = false;
            }
            if (eq.c(this.e + this.V - 13 - 14, this.i - this.j + eq.ai + this.g / 2 - 14, 28, 28)) {
                ++this.d;
                eq.aa = false;
            }
            this.d = this.a(this.d, this.D.a() - 1, true);
            if (this.d != n3) {
                E = (bi)this.D.a(this.d);
            }
        }
        if (eq.Y) {
            if (!this.ad && eq.a(this.e, this.f, this.V, this.h)) {
                for (int i2 = 0; i2 < this.ac.length; ++i2) {
                    this.ac[0] = eq.aq;
                }
                this.ab = eq.aq;
                this.ad = true;
                this.ae = this.ag != 0;
                this.ag = 0;
            } else if (this.ad) {
                int n4;
                ++this.aa;
                if (this.aa > 5 && this.ab == eq.aq && !this.ae) {
                    this.ab = -1000;
                    this.c = (k + eq.aq - this.f) / this.g;
                }
                if ((n4 = eq.aq - this.ac[0]) != 0 && this.c != -1) {
                    this.c = -1;
                }
                for (n2 = this.ac.length - 1; n2 > 0; --n2) {
                    this.ac[n2] = this.ac[n2 - 1];
                }
                this.ac[0] = eq.aq;
                if ((k -= n4) < 0) {
                    k = 0;
                }
                if (k > o) {
                    k = o;
                }
                if (l < 0 || l > o) {
                    n4 /= 2;
                }
                l -= n4;
            }
        }
        if (eq.ac && this.ad) {
            int n5 = eq.aq - this.ac[0];
            eq.ac = false;
            if (ez.f(n5) < 20 && ez.f(eq.aq - this.ab) < 20 && !this.ae && eq.aa) {
                this.ag = 0;
                k = l;
                this.ab = -1000;
                this.c = (k + eq.aq - this.f) / this.g;
                this.aa = 0;
                this.af = 1;
            } else if (this.c != -1 && this.aa > 5) {
                this.aa = 0;
                this.af = 1;
            } else if (this.c == -1 && !this.ae) {
                if (l < 0) {
                    k = 0;
                } else if (l > o) {
                    k = o;
                } else {
                    n2 = eq.aq - this.ac[0] + (this.ac[0] - this.ac[1]) + (this.ac[1] - this.ac[2]);
                    n2 = n2 > 10 ? 10 : (n2 < -10 ? -10 : 0);
                    this.ag = -n2 * 100;
                }
            }
            this.ad = false;
            this.aa = 0;
            eq.ac = false;
        }
        if (eq.Z && this.ad) {
            this.ad = false;
        }
    }

    public void j() {
        if (this.ag != 0 && !this.ad) {
            if ((k += this.ag / 100) < 0) {
                k = 0;
            } else if (k > o) {
                k = o;
            } else {
                l = k;
            }
            this.ag = this.ag * 9 / 10;
            if (this.ag < 100 && this.ag > -100) {
                this.ag = 0;
            }
        }
        if (l != k && !this.ad) {
            this.Y = k - l << 2;
            this.Z += this.Y;
            l += this.Z >> 4;
            this.Z &= 0xF;
        }
    }

    public void a(n n2) {
        eq.a(n2);
        if (!y) {
            return;
        }
        if (z == 1) {
            this.c(n2);
        } else if (z == 0) {
            int n3;
            ey.b(n2, this.e - 6, this.i - this.j - 6, this.V + 12, this.h + this.j + 12, 0);
            ey.a(n2, this.e, this.i, this.V, this.h, (byte)2);
            m.p.a(n2, this.s, this.e + this.V / 2, this.i - this.j + eq.ai / 4, 2, true);
            if (w) {
                if (eq.J) {
                    dw.a(n2, this.e, this.f - this.j + eq.ai + 2, this.V, this.g - 4, 1);
                } else {
                    for (n3 = 0; n3 <= this.V / 32; ++n3) {
                        if (n3 < this.V / 32) {
                            n2.a(dw.af[1], 0, 0, 32, this.g - 4, 0, this.e + n3 * 32, this.i - this.j + eq.ai + 2, 0, true);
                            continue;
                        }
                        n2.a(dw.af[1], 0, 0, 32, this.g - 4, 0, this.e + this.V - 32, this.i - this.j + eq.ai + 2, 0, true);
                    }
                }
                if (this.D.a() > 1) {
                    n2.a(dw.af[7], 0, 16, 13, 8, 6, this.e + 8 - eq.at % 3, this.i - this.j + eq.ai + this.g / 2, 3, true);
                    n2.a(dw.af[7], 0, 24, 13, 8, 6, this.e + this.V - 8 + eq.at % 3, this.i - this.j + eq.ai + this.g / 2, 3, true);
                }
                ey.a(n2, fm.E.cX, this.e + this.V / 2 + 13, this.i - this.j + eq.ai + this.g / 4 + 3, 2, 2);
                n3 = m.p.a(fm.E.cX) / 2 + 1;
                E.a_(n2, this.e + this.V / 2 - n3 - 2, this.i - this.j + eq.ai + this.g / 4 + 8);
            }
            if (!x) {
                return;
            }
            if (this.q == -1) {
                n2.a(this.e + 2, this.i + 2, this.V - 4, this.h - 4);
                n2.e();
                n2.b(this.e + 2, this.i + 2, this.V - 4, this.h - 4);
                n2.a(-l, 0);
                for (n3 = 0; n3 < this.b.a(); ++n3) {
                    String[] stringArray;
                    if (n3 == this.c) {
                        n2.a(ey.hK[3]);
                        n2.b(this.e + n3 * this.g + 3, this.i + 3, this.g - 8, this.h - 6, 6, 6, true);
                    }
                    if ((stringArray = ((en)this.b.a((int)n3)).c) == null) {
                        stringArray = new String[]{((en)this.b.a((int)n3)).a};
                    }
                    int n4 = this.i + (this.h - stringArray.length * 14) / 2 + 1;
                    for (int i2 = 0; i2 < stringArray.length; ++i2) {
                        if (n3 == this.c) {
                            m.s.a(n2, stringArray[i2], this.e + n3 * this.g + this.g / 2 - 1, n4 + i2 * 14, 2, true);
                            continue;
                        }
                        m.p.a(n2, stringArray[i2], this.e + n3 * this.g + this.g / 2 - 1, n4 + i2 * 14, 2, true);
                    }
                }
                n.a(n2);
                n2.d();
                n2.c();
            } else {
                int n5;
                int n6;
                n2.a(this.e + 3, this.f + 3, this.V - 6, this.h - 6);
                n2.e();
                n2.b(this.e + 3, this.f + 3, this.V - 6, this.h - 6);
                n2.a(0, -l);
                n2.a(ey.hK[4]);
                if (this.q == 2 || this.q == 4) {
                    for (n3 = 0; n3 < this.b.a() - 1; ++n3) {
                        n2.a(ey.hK[4]);
                        n2.c(this.e + 8, this.f + 3 + this.g + n3 * this.g, this.V - 16, 1, true);
                    }
                }
                if ((n3 = l / this.g - 1) < 0) {
                    n3 = 0;
                }
                if ((n6 = n3 + this.r + 2) > this.b.a() && (n3 = (n6 = this.b.a()) - this.r - 2) < 0) {
                    n3 = 0;
                }
                if (this.c > -1) {
                    this.c(n2, this.e + 3, this.f + 3 + this.c * this.g, this.V - 6, this.g + 1);
                }
                for (n5 = n3; n5 < n6; ++n5) {
                    en en2 = (en)this.b.a(n5);
                    if (this.q == 2) {
                        en2.c(n2, this.e + this.V / 2, this.f + 6 + this.g / 4 + n5 * this.g, 2);
                        continue;
                    }
                    if (this.q == 0 || this.q == 3) {
                        en2.c(n2, this.e + 6, this.f + 6 + this.g / 4 + n5 * this.g, 0);
                        continue;
                    }
                    if (this.q == 1) {
                        en2.c(n2, this.e + this.V - 6, this.f + 6 + this.g / 4 + n5 * this.g, 1);
                        continue;
                    }
                    if (this.q != 4) continue;
                    en2.c(n2, this.e + 10, this.f + 6 + this.g / 4 + n5 * this.g, 0);
                }
                n.a(n2);
                n2.d();
                n2.c();
                eq.a(n2);
                if (cx.s.a >= 0 && v && (n5 = cx.s.i()) >= 0) {
                    be.a(n2, this.e - 6 - 70, this.f + 16 + n5 * this.g - eq.aj, 70, eq.aj, -1, fq.hA);
                    n2.a(ey.hf, 0, 0, 12, 16, 4, this.e + 4 + eq.at / 2 % 4, this.f + 14 + n5 * this.g, 10, true);
                }
                if (!this.N) {
                    this.k(n2);
                }
            }
        } else if (z == 2) {
            en en3;
            int n7;
            if (this.P) {
                n2.a(dg.B[4], 0, 0, 20, 16, 0, this.e - 20, this.f + this.h - 16, 0, true);
                n2.a(dg.B[4], 20, 0, 20, 16, 0, this.e + this.K, this.f + this.h - 16, 0, true);
                if (this.K == this.h) {
                    n2.a(dg.G, 20, 0, 20, 40, 2, this.e, this.f, 0, true);
                    n2.a(dg.G, 20, 0, 20, 40, 0, this.e + 20, this.f, 0, true);
                } else {
                    for (n7 = 0; n7 < this.K; n7 += this.h) {
                        if (n7 == 0) {
                            n2.a(dg.G, 0, 0, 40, 40, 2, this.e, this.f, 0, true);
                            continue;
                        }
                        if (n7 + this.h >= this.K) {
                            n2.a(dg.G, 0, 0, 40, 40, 0, this.e + n7, this.f, 0, true);
                            continue;
                        }
                        n2.a(dg.G, 0, 20, 40, 40, 0, this.e + n7, this.f, 0, true);
                    }
                }
                n2.a(this.e + 5, this.f - 20, this.K - 10, this.h + 20);
                n2.e();
                n2.b(this.e + 5, this.f - 20, this.K - 10, this.h + 20);
            } else {
                n2.a(dg.B[4], 0, 0, 20, 16, 0, this.e + this.V / 2 - this.K / 2 - 20, this.f + this.h - 16, 0, true);
                n2.a(dg.B[4], 20, 0, 20, 16, 0, this.e + this.V / 2 + this.K / 2, this.f + this.h - 16, 0, true);
                if (this.K == this.h) {
                    n2.a(dg.G, 20, 0, 20, 40, 2, this.e + this.V / 2 - 20, this.f, 0, true);
                    n2.a(dg.G, 20, 0, 20, 40, 0, this.e + this.V / 2, this.f, 0, true);
                } else {
                    for (n7 = 0; n7 < this.K; n7 += this.h) {
                        if (n7 == 0) {
                            n2.a(dg.G, 0, 0, 40, 40, 2, this.e + this.V / 2 - this.K / 2 + n7, this.f, 0, true);
                            continue;
                        }
                        if (n7 + this.h >= this.K) {
                            n2.a(dg.G, 0, 0, 40, 40, 0, this.e + this.V / 2 - this.K / 2 + n7, this.f, 0, true);
                            continue;
                        }
                        n2.a(dg.G, 0, 20, 40, 40, 0, this.e + this.V / 2 - this.K / 2 + n7, this.f, 0, true);
                    }
                }
                n2.e();
                n2.a(this.e + this.V / 2 - this.K / 2 + 5, this.f - 20, this.K - 10, this.h + 20);
                n2.b(this.e + this.V / 2 - this.K / 2 + 5, this.f - 20, this.K - 10, this.h + 20);
            }
            n2.a(-l, 0);
            for (n7 = 0; n7 < this.b.a(); ++n7) {
                en3 = (en)this.b.a(n7);
                en3.a(n2, en3.r, en3.s);
            }
            eq.a(n2);
            n2.a(-l, 0);
            for (n7 = 0; n7 < this.b.a(); ++n7) {
                en3 = (en)this.b.a(n7);
                en3.b(n2, en3.r, en3.s, 2);
            }
            n.a(n2);
            n2.d();
            n2.c();
        }
    }

    private void c(n n2) {
        int n3 = this.e + 6;
        int n4 = this.f + 8;
        ey.b(n2, this.e, this.i, this.V, this.h, 12);
        bi bi2 = bi.a(this.G, this.I);
        if (bi2 == null) {
            return;
        }
        bi2.h(n2, this.e + this.V - 10, this.f);
        ey.a(n2, bi2.cX, n3 + 10, n4, 0);
        if (this.u != null) {
            this.u.a(n2, this.O);
        }
        eq.a(n2);
        for (int i2 = 0; i2 < this.b.a(); ++i2) {
            en en2 = (en)this.b.a(i2);
            en2.a(n2, en2.r, en2.s);
        }
    }

    public void k() {
        this.a = false;
        this.N = false;
        eq.aa = false;
        eq.ac = false;
        eq.ad = true;
    }

    public void l() {
        int n2;
        if (this.J > 0) {
            this.J = (byte)(this.J + 1);
            if (this.K < this.V) {
                this.K += this.h;
                if (this.K >= this.V) {
                    this.K = this.V;
                    this.J = 0;
                }
            }
        } else if (this.J < 0) {
            this.J = (byte)(this.J - 1);
            if (this.K > 0) {
                this.K -= this.h;
                if (this.K <= 0) {
                    this.K = 0;
                    this.J = 0;
                    this.k();
                }
            }
        }
        if (!y) {
            return;
        }
        this.j();
        if (z == 1) {
            if (this.u != null) {
                this.u.c();
            }
            for (n2 = 0; n2 < this.b.a(); ++n2) {
                en en2 = (en)this.b.a(n2);
                en2.c();
            }
        } else if (z == 2 && !eq.ab && this.J == 0) {
            for (n2 = 0; n2 < this.b.a(); ++n2) {
                en en3 = (en)this.b.a(n2);
                en3.c(l, 0);
            }
        }
        if (this.i > this.f) {
            n2 = this.i - this.f >> 1;
            if (n2 < 1) {
                n2 = 1;
            }
            this.i -= n2;
        }
        if (p != 0 && (p >>= 1) < 0) {
            p = 0;
        }
        if (this.af > 0) {
            --this.af;
            if (this.af == 0) {
                this.a = false;
                if (this.c >= 0) {
                    en en4 = (en)this.b.a(this.c);
                    this.a(en4);
                    eq.o();
                    eq.n();
                    eq.ad = true;
                    eq.aa = false;
                }
            }
        }
        super.b_();
    }

    public void a(en en2) {
        if (en2 != null) {
            if (en2.d != null) {
                en2.d.a();
            } else if (en2.e != null) {
                en2.e.a((int)en2.f, en2.g);
            } else {
                eq.b.c(en2.f, en2.g);
            }
            eq.aa = false;
            r.b(42, r.b);
        }
    }

    static {
        v = false;
        w = false;
        x = true;
        y = true;
        E = null;
    }
}

