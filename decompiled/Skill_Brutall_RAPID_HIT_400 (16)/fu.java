/*
 * Decompiled with CFR 0.152.
 */
import MOD.IMAMBUNGUR.DoubleHit;
import MOD.IMAMBUNGUR.menu;
import com.silverknight.a;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;

public final class fu {
    public static di A;
    public static boolean B;
    public static boolean C;
    public static boolean D;
    public static boolean E;
    public static byte F;
    public static String G;
    public static byte H;
    public static byte I;
    public static short J;
    public static long K;
    public static int L;
    public static int[] M;
    public static int[] N;
    public static long O;
    public static String P;
    public static boolean Q;
    public static boolean R;
    public static boolean S;
    public static boolean T;
    public static boolean U;
    public static boolean V;
    public static boolean W;
    public static int X;
    public static int Y;
    public static int Z;
    public static p a;
    public static int aa;
    public static int ab;
    public static int ac;
    public static int ad;
    public static int ae;
    public static int af;
    public static int ag;
    public static int ah;
    public static int ai;
    public static int aj;
    public static long ak;
    public static boolean[] al;
    public static boolean[] am;
    private static u an;
    private static ev ap;
    private static boolean[] aq;
    private static int ar;
    private static et as;
    private static boolean at;
    private static long au;
    private static int av;
    public static bs b;
    public static cn c;
    public static eh d;
    public static ck e;
    public static do f;
    public static eu g;
    public static fg h;
    public static x i;
    public static eq j;
    public static dc k;
    public static fx l;
    public static dj m;
    public static by n;
    public static az o;
    public static fr p;
    public static cs q;
    public static ey r;
    public static da s;
    public static da t;
    public static er u;
    public static ev v;
    public static ev w;
    public static ev x;
    public static ed y;
    public static ea z;
    private bx ao;

    static {
        new df();
        p = new fr();
        C = false;
        D = false;
        E = true;
        F = 0;
        G = "";
        H = (byte)-1;
        I = (byte)4;
        J = (short)-1;
        M = new int[]{19129, 19129, 19129, 19129, 19129, 19129, 19129, 19129};
        int[] nArray = new int[8];
        nArray[2] = 1;
        N = nArray;
        O = 0L;
        P = "http://knightageonline.com/srvip/";
        Q = false;
        R = false;
        S = false;
        T = false;
        U = false;
        V = false;
        W = false;
        ab = 25;
        ac = 14;
        ae = 0;
        ak = 0L;
        al = new boolean[30];
        aq = new boolean[30];
        am = new boolean[30];
        at = false;
        au = 0L;
        av = 0;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public fu() {
        Object object;
        Object object2;
        block23: {
            this.ao = new bx();
            F = 0;
            G = dx.c();
            fj.a(0);
            X = com.silverknight.a.a;
            Y = com.silverknight.a.b;
            Z = X / 2;
            aa = Y / 2;
            ak.b();
            o.a();
            cd.a();
            f.a();
            if (X < 200 || Y < 200) {
                D = true;
                if (bs.l == 1) {
                    bs.l = (byte)2;
                }
                bt.j = 56;
            }
            ad = 36;
            if (B) {
                ad = 40;
                as = new et("GameCanvas listPoint");
                bt.k = 30;
                bt.j = 80;
                ah.d = 58;
            } else if (D) {
                ad = 30;
            }
            A = new di();
            if (ak.a("isQty") != null) {
                fj.h = true;
            }
            try {
                object2 = ak.a("isLowDevice");
                if (object2 == null) break block23;
                object = new ByteArrayInputStream((byte[])object2);
                object2 = new DataInputStream;
                super((InputStream)object);
                if (((DataInputStream)object2).readByte() == 1) {
                    C = true;
                    break block23;
                }
                C = false;
            }
            catch (Exception exception) {}
        }
        try {
            object2 = ak.a("isIndexRes");
            if (object2 != null) {
                object = new ByteArrayInputStream((byte[])object2);
                object2 = new DataInputStream;
                super((InputStream)object);
                H = ((DataInputStream)object2).readByte();
            }
        }
        catch (Exception exception) {}
        try {
            J = 0;
        }
        catch (Exception exception) {}
        I = (byte)6;
        try {
            object = ak.a("isIndexServer");
            if (object != null) {
                I = (byte)object[0];
            }
        }
        catch (Exception exception) {}
        if (f.a) {
            I = 1;
            try {
                object = ak.a("isIndexServer");
                if (object != null) {
                    I = (byte)object[0];
                }
            }
            catch (Exception exception) {}
        }
        if (cd.a) {
            I = 0;
        }
        ae.a();
        p.d = new aw();
        p.e = new aw();
        q = new cs();
        r = new ey();
        b = new bs();
        c = new cn();
        d = new eh();
        e = new ck();
        u = new er();
        new fm();
        v = new ev();
        ap = new ev();
        g = new eu();
        i = new x();
        h = new fg();
        ct.a();
        an = object = new u();
        ((p)object).c();
        do.b();
    }

    public static void a() {
        b.b();
        c.h();
        ev.b();
        eu.b();
        i.b();
        h.b();
        cn.q.b();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void a(int n2, int n3) {
        af = n2 / bx.b;
        ag = n3 / bx.b;
        if (U) {
            as.a(new de(n2, n3));
            return;
        }
        if (ak.e(af - ah) < 15) {
            if (ak.e(ag - ai) < 15) return;
        }
        U = true;
    }

    public static void a(bx bx2) {
        bx2.a(-bx2.a(), -bx2.b());
        bx2.a(0, 0);
        bx2.d(0, 0, X, Y);
    }

    public static void a(eb eb2, byte by2) {
        ah ah2 = new ah();
        ah2.a(eb2, by2);
        t = ah2;
        if (eb2 != null) {
            q.a().c(fo.s, (short)eb2.O);
        }
    }

    public static void a(ex ex2) {
        ah ah2 = new ah();
        ah2.a(ex2);
        t = ah2;
    }

    public static void a(String string) {
        ah ah2 = new ah();
        ah2.a(string, new bt("Ok", -1), true);
        s = ah2;
    }

    public static void a(String string, byte by2) {
        ah ah2 = new ah();
        ah2.a(string, new bt("Ok", by2), true);
        s = ah2;
    }

    public static void a(String string, bt bt2) {
        ah ah2 = new ah();
        ah2.a(string, bt2);
        s = ah2;
    }

    public static void a(String string, et et2) {
        ah ah2 = new ah();
        ah2.a(string, et2);
        s = ah2;
    }

    public static void a(String string, String string2) {
        ah ah2 = new ah();
        ah2.a(string, string2);
        s = ah2;
    }

    public static void a(String string, String string2, int n2, int n3, byte by2) {
        ah ah2 = new ah();
        ah2.a(string, string2, n2, n3, by2);
        t = ah2;
    }

    public static void a(String string, String string2, j[] jArray, byte by2, byte by3) {
        if (string2 != null && string2.trim().length() == 0) {
            string2 = null;
        }
        ah ah2 = new ah();
        ah2.a(string, jArray, string2, by2, by3);
        s = ah2;
    }

    public static void a(String[] stringArray, bt bt2, short s2, short s3, String string) {
        dz dz2 = new dz();
        dz2.a(stringArray, bt2, s2, (short)-1, string);
        t = dz2;
    }

    public static void a(String[] stringArray, bt bt2, short s2, short s3, String string, String[] stringArray2, byte by2) {
        fu.j();
        dz dz2 = new dz();
        dz2.a(stringArray, bt2, s2, s3, string, stringArray2, by2);
        t = dz2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean a(int n2, int n3, int n4, int n5) {
        if (R) return fu.c(n2, n3, n4, n5);
        if (S) return fu.c(n2, n3, n4, n5);
        return false;
    }

    public static void b(int n2, int n3) {
        cf.N = true;
        R = true;
        U = false;
        T = false;
        S = false;
        W = false;
        if (a == r.b()) {
            V = true;
        }
        ah = n2 / bx.b;
        ai = n3 / bx.b;
        af = n2 / bx.b;
        ag = n3 / bx.b;
    }

    public static void b(String string) {
        au = dx.a();
        av = 0;
        if (string != null && string.length() > 0) {
            cn.k.a(string);
        }
    }

    public static void b(String string, bt bt2) {
        ah ah2 = new ah();
        ah2.a(string, bt2, true);
        s = ah2;
    }

    public static void b(String string, String string2) {
        ah ah2 = new ah();
        ah2.a(string, new bt(df.aa, -1), true, string2);
        s = ah2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean b(int n2, int n3, int n4, int n5) {
        if (T) return fu.c(n2, n3, n4, n5);
        return false;
    }

    public static void c() {
        ah ah2 = new ah();
        ah2.b();
        t = ah2;
    }

    public static void c(int n2) {
        S = false;
        R = false;
        fu.al[n2] = false;
    }

    public static void c(int n2, int n3) {
        if (!U && !W) {
            T = true;
        }
        fu.m();
        fu.l();
        R = false;
        S = true;
        U = false;
        V = true;
        W = false;
        af = n2 / bx.b;
        ag = n3 / bx.b;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void c(String string) {
        block6: {
            block5: {
                if (string == null || string.length() <= 0) break block5;
                if (o.i.a(string) <= 140) break block6;
                if (string != null && string.length() > 0) {
                    cn.l.a(string);
                }
            }
            return;
        }
        cn.r.G = string;
        cn.r.d = 10;
        cn.r.c = 0;
    }

    public static void c(String string, bt bt2) {
        ah ah2 = new ah();
        ah2.a(string, bt2, false);
        s = ah2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean c(int n2, int n3, int n4, int n5) {
        if (af < n2) return false;
        if (af > n2 + n4) return false;
        if (ag < n3) return false;
        if (ag > n3 + n5) return false;
        return true;
    }

    public static void d() {
        ah ah2 = new ah();
        ah2.c();
        s = ah2;
    }

    public static void d(int n2) {
        S = false;
        R = false;
        fu.am[n2] = false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean d(int n2, int n3, int n4, int n5) {
        if (ah < n2) return false;
        if (ah > n2 + n4) return false;
        if (ai < n3) return false;
        if (ai > n3 + n5) return false;
        return true;
    }

    public static void e() {
        ah ah2 = new ah();
        ah2.f();
        s = ah2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean e(int n2) {
        boolean bl2;
        boolean bl3 = true;
        switch (n2) {
            default: {
                return false;
            }
            case 1: {
                bl2 = bl3;
                if (am[2]) return bl2;
                if (!am[22]) return false;
                return bl3;
            }
            case 0: {
                bl2 = bl3;
                if (am[8]) return bl2;
                if (!am[28]) return false;
                return bl3;
            }
            case 2: {
                bl2 = bl3;
                if (am[4]) return bl2;
                if (!am[24]) return false;
                return bl3;
            }
            case 3: 
        }
        bl2 = bl3;
        if (am[6]) return bl2;
        if (!am[26]) return false;
        return bl3;
    }

    public static void f() {
        ah ah2 = new ah();
        ah2.g();
        s = ah2;
    }

    public static void g() {
        ah ah2 = new ah();
        ah2.h();
        t = ah2;
    }

    public static void h() {
        eu.f();
        g.c();
        t = g;
    }

    public static void i() {
        ah ah2 = new ah();
        ah2.i();
        s = ah2;
    }

    public static void j() {
        s = null;
        t = null;
        fu.m();
        fu.l();
        if (cn.q.a >= 0) {
            cn.q.c = 20;
        }
    }

    public static void k() {
        s = null;
    }

    public static void l() {
        S = false;
        R = false;
        int n2 = 0;
        while (n2 < 30) {
            fu.al[n2] = false;
            ++n2;
        }
        return;
    }

    public static void m() {
        S = false;
        R = false;
        int n2 = 0;
        while (n2 < 30) {
            fu.am[n2] = false;
            ++n2;
        }
        return;
    }

    public static void n() {
        fu.m();
        fu.l();
        R = false;
        S = false;
        int n2 = 0;
        while (true) {
            if (n2 >= 30) {
                T = false;
                U = false;
                V = false;
                R = false;
                return;
            }
            fu.aq[n2] = false;
            ++n2;
        }
    }

    public static void o() {
        if (!l.a().b()) {
            int n2;
            String string = dx.b[I][1];
            int n3 = n2 = 19129;
            if (f.a) {
                n3 = n2;
                if (I == 1) {
                    n3 = 19130;
                }
            }
            l.a().a(string, n3);
        }
    }

    public static int p() {
        return (int)(dx.a() / 1000L);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean q() {
        if (a == ap) return true;
        if (a == c) return true;
        if (a == v) return true;
        if (a == w) return true;
        if (a == x) return true;
        if (a == e) return true;
        if (a == y) return true;
        if (a == l) return true;
        if (a == h) return true;
        if (a == n) return true;
        if (a == az.b()) return true;
        if (a != ag.b()) return false;
        return true;
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(int n2) {
        if (fj.h && (n2 >= 48 && n2 <= 57 || n2 >= 65 && n2 <= 122 || n2 == 10 || n2 == 8 || n2 == 13 || n2 == 32)) {
            ar = n2;
        }
        cf.N = true;
        if (s != null) {
            s.e(n2);
        } else if (t != null) {
            t.e(n2);
        } else if (d.b) {
            d.b().a(n2);
        } else {
            a.a(n2);
        }
        if (fj.h) {
            if (ar == 114 || ar == 82) {
                fu.am[21] = true;
                fu.al[21] = true;
            } else if (ar == 116 || ar == 84) {
                fu.am[23] = true;
                fu.al[23] = true;
            } else if (ar == 121 || ar == 89) {
                fu.am[25] = true;
                fu.al[25] = true;
            } else if (ar == 117 || ar == 85) {
                fu.am[27] = true;
                fu.al[27] = true;
            } else if (ar == 105 || ar == 73) {
                fu.am[29] = true;
                fu.al[29] = true;
            }
        }
        switch (n2) {
            case -1: {
                fu.am[2] = true;
                fu.al[2] = true;
                return;
            }
            case -2: {
                fu.am[8] = true;
                fu.al[8] = true;
                return;
            }
            case -3: {
                fu.am[4] = true;
                fu.al[4] = true;
                return;
            }
            case -4: {
                fu.am[6] = true;
                fu.al[6] = true;
                return;
            }
            case -5: 
            case 10: {
                fu.am[5] = true;
                fu.al[5] = true;
                return;
            }
            case 48: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: 
            case 57: {
                fu.am[n2 - 28] = true;
                fu.al[n2 - 28] = true;
                return;
            }
            case 42: {
                fu.am[10] = true;
                fu.al[10] = true;
                return;
            }
            case 35: {
                fu.am[11] = true;
                fu.al[11] = true;
                return;
            }
            case -6: {
                fu.am[12] = true;
                fu.al[12] = true;
                return;
            }
            case -7: {
                fu.am[13] = true;
                fu.al[13] = true;
                return;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(bl bl2) {
        this.ao.a = bl2.a;
        a.a(this.ao);
        if (fu.q()) {
            cn.r.e(this.ao);
            cn.r.b(this.ao);
        }
        if (t != null) {
            t.a(this.ao);
        }
        if (s != null) {
            s.a(this.ao);
        } else if (fu.p.a) {
            p.b(this.ao);
        } else if (d.b) {
            d.b().a(this.ao);
        }
        fu.a(this.ao);
        if (ae > 0) {
            this.ao.a(0);
            this.ao.c(0, 0, X, Y);
        }
        menu.a(this.ao);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b() {
        int n2;
        DoubleHit.tickGameLoop();
        aj = n2 = aj + 1;
        if (n2 > 10000) {
            aj = 0;
        }
        if (aj % 5 == 0) {
            ak = dx.a();
        }
        if (ae > 0) {
            ae -= Y / 10;
        }
        if (fu.q()) {
            cn.r.f();
            cn.r.c();
            cn.r.e();
            cn.r.d();
        }
        menu.serangSaatDiam();
        if (s != null) {
            s.a();
        } else if (fu.p.a) {
            p.g();
            p.c();
        } else if (t != null) {
            t.a();
        } else if (d.b) {
            d.b().d();
            d.b().e();
        } else {
            a.d();
            a.e();
        }
        a.a();
        V = false;
        if (cn.S > 0) {
            cn.S = n2 = cn.S - 1;
            if (n2 == 0) {
                cn.M = false;
            }
        }
        if (au != 0L && dx.a() - au >= 600000L) {
            av = ak.f(df.gD.length);
            fu.b(new StringBuffer(String.valueOf(df.gk)).append(df.gD[av]).toString());
        }
        menu.tick();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b(int n2) {
        if (fj.h) {
            ar = 0;
        }
        switch (n2) {
            case -1: {
                fu.am[2] = false;
                fu.al[2] = false;
                return;
            }
            case -2: {
                fu.am[8] = false;
                fu.al[8] = false;
                return;
            }
            case -3: {
                fu.am[4] = false;
                fu.al[4] = false;
                return;
            }
            case -4: {
                fu.am[6] = false;
                fu.al[6] = false;
                return;
            }
            case -5: 
            case 10: {
                fu.am[5] = false;
                fu.al[5] = false;
                return;
            }
            case 48: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: 
            case 54: 
            case 55: 
            case 56: 
            case 57: {
                fu.am[n2 - 28] = false;
                return;
            }
            case 42: {
                fu.am[10] = false;
                return;
            }
            case 35: {
                fu.am[11] = false;
                return;
            }
            case -6: {
                fu.am[12] = false;
                return;
            }
            case -7: {
                fu.am[13] = false;
                return;
            }
        }
    }
}

