/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;

public class eq {
    com.silverknight.a a;
    public static de b;
    public static dd c;
    public static dc d;
    public static cx e;
    public static db f;
    public static dm g;
    public static dj h;
    public static dx i;
    public static cw j;
    public static dh k;
    public static cv l;
    public static cz m;
    public static cy n;
    public static eo o;
    public static cu p;
    public static gh q;
    public static fq r;
    n s = new n();
    public static fm t;
    public static gd u;
    public static gg v;
    public static eq w;
    public static du x;
    public static du y;
    public static gr z;
    public static dw A;
    public static dl B;
    public static dl C;
    public static dl D;
    public static dl E;
    public static ct F;
    public static ex G;
    public static gi H;
    public static boolean I;
    public static boolean J;
    public static boolean K;
    public static boolean L;
    public static byte M;
    public static String N;
    public static byte O;
    public static byte P;
    public static short Q;
    public static long R;
    public static int S;
    public static int[] T;
    public static int[] U;
    public static long V;
    public static String W;
    public static boolean X;
    public static boolean Y;
    public static boolean Z;
    public static boolean aa;
    public static boolean ab;
    public static boolean ac;
    public static boolean ad;
    public static int ae;
    public static int af;
    public static int ag;
    public static int ah;
    public static int ai;
    public static int aj;
    public static int ak;
    public static int al;
    public static int am;
    public static int an;
    public static int ao;
    public static int ap;
    public static int aq;
    public static int ar;
    public static int as;
    public static int at;
    public static long au;
    public static boolean[] av;
    public static boolean[] aw;
    public static boolean[] ax;
    public static int ay;
    public static t az;
    public static boolean aA;
    public static long aB;
    public static int aC;

    public eq() {
        DataInputStream dataInputStream;
        ByteArrayInputStream byteArrayInputStream;
        byte[] byArray;
        w = this;
        this.a = TemMidlet.temCanvas;
        M = 0;
        N = s.d();
        j.a_(0);
        this.s();
        ez.b();
        m.a();
        b.a();
        a.a();
        if (ae < 200 || af < 200) {
            K = true;
            if (dc.r == 1) {
                dc.r = (byte)2;
            }
            en.w = 56;
        }
        an = 36;
        if (I) {
            an = 40;
            az = new t("GameCanvas listPoint");
            en.x = 30;
            en.w = 80;
            dy.ac = 58;
        } else if (K) {
            an = 30;
        }
        H = new gi();
        if (ez.a("isQty") != null) {
            j.E = true;
        }
        try {
            byArray = ez.a("isLowDevice");
            if (byArray != null) {
                byteArrayInputStream = new ByteArrayInputStream(byArray);
                dataInputStream = new DataInputStream(byteArrayInputStream);
                byte by2 = dataInputStream.readByte();
                J = by2 == 1;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            byArray = ez.a("isIndexRes");
            if (byArray != null) {
                byteArrayInputStream = new ByteArrayInputStream(byArray);
                dataInputStream = new DataInputStream(byteArrayInputStream);
                O = dataInputStream.readByte();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        try {
            Q = 0;
        }
        catch (Exception exception) {
            // empty catch block
        }
        P = (byte)6;
        try {
            byArray = ez.a("isIndexServer");
            if (byArray != null) {
                P = byArray[0];
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (a.a) {
            P = 1;
            try {
                byArray = ez.a("isIndexServer");
                if (byArray != null) {
                    P = byArray[0];
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        if (b.a) {
            P = 0;
        }
        ep.a();
        de.aW = new fv();
        de.aX = new fv();
        u = new gd();
        v = new gg();
        d = new dc();
        e = new cx();
        f = new db();
        g = new dm();
        z = new gr();
        A = new dw();
        B = new dl();
        E = new dl();
        i = new dx();
        k = new dh();
        j = new cw();
        fz.j();
        c = new dd();
        c.a();
        dj.b();
    }

    public static void a() {
        d.i();
        e.g();
        B.b();
        i.a();
        k.f();
        j.b();
        cx.s.a();
    }

    public void a(l l2) {
        this.s.a = l2.a;
        b.b(this.s);
        if (this.b()) {
            cx.t.f(this.s);
            cx.t.c(this.s);
        }
        if (y != null) {
            y.b(this.s);
        }
        if (x != null) {
            x.b(this.s);
        } else if (eq.t.a) {
            t.a(this.s);
        } else if (do.c) {
            do.a().b(this.s);
        }
        eq.a(this.s);
        if (ao > 0) {
            this.s.a(0);
            this.s.c(0, 0, ae, af, false);
        }
        if (aA) {
            m.w.a(this.s, "sv test", 10, af - 10, 0, false);
        }
    }

    public boolean b() {
        return b == E || b == e || b == B || b == C || b == D || b == g || b == F || b == n || b == j || b == p || b == gh.b() || b == da.b();
    }

    public void c() {
        if (++at > 10000) {
            at = 0;
        }
        if (at % 5 == 0) {
            au = s.a();
        }
        if (ao > 0) {
            ao -= af / 10;
        }
        if (this.b()) {
            cx.t.h();
            cx.t.e();
            cx.t.g();
            cx.t.f();
        }
        if (x != null) {
            x.h();
        } else if (eq.t.a) {
            t.l();
            t.g();
        } else if (y != null) {
            y.h();
        } else if (do.c) {
            do.a().a_();
            do.a().b_();
        } else {
            b.a_();
            b.b_();
        }
        b.h();
        ac = false;
        if (cx.af > 0 && --cx.af == 0) {
            cx.Z = false;
        }
        this.u();
    }

    public static void a(n n2) {
        n2.a(-n2.a(), -n2.b());
        n2.a(0, 0);
        n2.a(0, 0, ae, af);
    }

    public static void a(String string) {
        dy dy2 = new dy();
        dy2.a(string, new en("Ok", -1), true);
        x = dy2;
    }

    public static void d() {
        dr dr2 = new dr();
        dr2.a(fq.hJ, 60, 1, "1.01%");
        x = dr2;
    }

    public static void a(String string, byte by2) {
        dy dy2 = new dy();
        dy2.a(string, new en("Ok", by2), true);
        x = dy2;
    }

    public static void a(String string, String string2) {
        dy dy2 = new dy();
        dy2.a(string, string2, false);
        x = dy2;
    }

    public static void b(String string, String string2) {
        dy dy2 = new dy();
        dy2.a(string, new en(fq.ac, -1), true, string2);
        x = dy2;
    }

    public static void a(String string, en en2) {
        dy dy2 = new dy();
        dy2.a(string, en2);
        x = dy2;
    }

    public static void a(String string, t t2) {
        dy dy2 = new dy();
        dy2.a(string, t2);
        x = dy2;
    }

    public static void b(String string, en en2) {
        dy dy2 = new dy();
        dy2.a(string, en2, true);
        x = dy2;
    }

    public static void c(String string, en en2) {
        dy dy2 = new dy();
        dy2.a(string, en2, false);
        x = dy2;
    }

    public static void a(String string, String string2, int n2, int n3, byte by2) {
        dy dy2 = new dy();
        dy2.a(string, string2, n2, n3, by2);
        y = dy2;
    }

    public static void a(bk bk2) {
        dy dy2 = new dy();
        dy2.a(bk2);
        y = dy2;
    }

    public static void e() {
        dy dy2 = new dy();
        dy2.b();
        y = dy2;
    }

    public static void f() {
        dy dy2 = new dy();
        dy2.c();
        x = dy2;
    }

    public static void g() {
        dy dy2 = new dy();
        dy2.f();
        x = dy2;
    }

    public static void h() {
        dy dy2 = new dy();
        dy2.g();
        x = dy2;
    }

    public static void i() {
        dy dy2 = new dy();
        dy2.i();
        y = dy2;
    }

    public static void j() {
        i.j();
        i.b();
        y = i;
    }

    public static void a(String[] stringArray, en en2, short s2, short s3, String string) {
        ds ds2 = new ds();
        ds2.a(stringArray, en2, s2, s3, string);
        y = ds2;
    }

    public static void a(String[] stringArray, en en2, short s2, short s3, String string, String[] stringArray2, byte by2) {
        eq.l();
        ds ds2 = new ds();
        ds2.a(stringArray, en2, s2, s3, string, stringArray2, by2);
        y = ds2;
    }

    public static void a(String string, short s2) {
        dy dy2 = new dy();
        dy2.a(string, s2);
        y = dy2;
    }

    public static void a(String string, String string2, bg[] bgArray, bg bg2) {
        dy dy2 = new dy();
        dy2.a(string, string2, bgArray, bg2);
        x = dy2;
    }

    public static void a(String string, String string2, bg[] bgArray, byte by2, byte by3) {
        if (string2 != null && string2.trim().length() == 0) {
            string2 = null;
        }
        dy dy2 = new dy();
        dy2.a(string, bgArray, string2, by2, by3);
        x = dy2;
    }

    public static void k() {
        dy dy2 = new dy();
        dy2.j();
        x = dy2;
    }

    public static void a(ci ci2, byte by2) {
        dy dy2 = new dy();
        dy2.a(ci2, by2);
        y = dy2;
        if (ci2 != null) {
            gq.a().c(el.bo, (short)ci2.V);
        }
    }

    public static void l() {
        x = null;
        y = null;
        eq.o();
        eq.n();
        if (cx.s.a >= 0) {
            cx.s.e = 20;
        }
    }

    public static void m() {
        x = null;
    }

    public static void b(String string) {
        eq.v();
        if (string != null && string.length() > 0) {
            cx.l.a(string);
        }
    }

    public static void c(String string) {
        if (string != null && string.length() > 0) {
            if (m.w.a(string) > 140) {
                eq.d(string);
            } else {
                cx.t.au = string;
                cx.t.m = 10;
                cx.t.k = 0;
            }
        }
    }

    public static void d(String string) {
        if (string != null && string.length() > 0) {
            cx.m.a(string);
        }
    }

    public void a(int n2) {
        dg.aD = au;
        dg.aC = true;
        if (x != null) {
            x.b_(n2);
        } else if (y != null) {
            y.b_(n2);
        } else if (do.c) {
            do.a().a(n2);
        } else {
            b.b(n2);
        }
        if (j.E) {
            if (ay == 114 || ay == 82) {
                eq.ax[21] = true;
                eq.av[21] = true;
            } else if (ay == 116 || ay == 84) {
                eq.ax[23] = true;
                eq.av[23] = true;
            } else if (ay == 121 || ay == 89) {
                eq.ax[25] = true;
                eq.av[25] = true;
            } else if (ay == 117 || ay == 85) {
                eq.ax[27] = true;
                eq.av[27] = true;
            } else if (ay == 105 || ay == 73) {
                eq.ax[29] = true;
                eq.av[29] = true;
            }
        }
        switch (n2) {
            case -1: {
                eq.ax[2] = true;
                eq.av[2] = true;
                return;
            }
            case -2: {
                eq.ax[8] = true;
                eq.av[8] = true;
                return;
            }
            case -3: {
                eq.ax[4] = true;
                eq.av[4] = true;
                return;
            }
            case -4: {
                eq.ax[6] = true;
                eq.av[6] = true;
                return;
            }
            case -5: 
            case 10: {
                eq.ax[5] = true;
                eq.av[5] = true;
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
                eq.ax[n2 - 28] = true;
                eq.av[n2 - 28] = true;
                return;
            }
            case 42: {
                eq.ax[10] = true;
                eq.av[10] = true;
                return;
            }
            case 35: {
                eq.ax[11] = true;
                eq.av[11] = true;
                return;
            }
            case -6: {
                eq.ax[12] = true;
                eq.av[12] = true;
                return;
            }
            case -7: {
                eq.ax[13] = true;
                eq.av[13] = true;
                return;
            }
        }
    }

    public void b(int n2) {
        switch (n2) {
            case -1: {
                eq.ax[2] = false;
                eq.av[2] = false;
                return;
            }
            case -2: {
                eq.ax[8] = false;
                eq.av[8] = false;
                return;
            }
            case -3: {
                eq.ax[4] = false;
                eq.av[4] = false;
                return;
            }
            case -4: {
                eq.ax[6] = false;
                eq.av[6] = false;
                return;
            }
            case -5: 
            case 10: {
                eq.ax[5] = false;
                eq.av[5] = false;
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
                eq.ax[n2 - 28] = false;
                return;
            }
            case 42: {
                eq.ax[10] = false;
                return;
            }
            case 35: {
                eq.ax[11] = false;
                return;
            }
            case -6: {
                eq.ax[12] = false;
                return;
            }
            case -7: {
                eq.ax[13] = false;
                return;
            }
        }
    }

    public void c(int n2) {
        if (j.E && (n2 >= 48 && n2 <= 57 || n2 >= 65 && n2 <= 122 || n2 == 10 || n2 == 8 || n2 == 13 || n2 == 32)) {
            ay = n2;
        }
        this.a(n2);
    }

    public void d(int n2) {
        if (j.E) {
            ay = 0;
        }
        this.b(n2);
    }

    public static boolean e(int n2) {
        return av[n2];
    }

    public void a(int n2, int n3) {
        ap = n2 / n.b;
        aq = n3 / n.b;
        if (ab) {
            az.a(new fp(n2, n3));
        } else if (ez.f(ap - ar) >= 15 || ez.f(aq - as) >= 15) {
            ab = true;
        }
    }

    public void b(int n2, int n3) {
        dg.aD = au;
        dg.aC = true;
        Y = true;
        ab = false;
        aa = false;
        Z = false;
        ad = false;
        if (b == df.f()) {
            ac = true;
        }
        ar = n2 / n.b;
        as = n3 / n.b;
        ap = n2 / n.b;
        aq = n3 / n.b;
    }

    public void c(int n2, int n3) {
        if (!ab && !ad) {
            aa = true;
        }
        eq.o();
        eq.n();
        Y = false;
        Z = true;
        ab = false;
        ac = true;
        ad = false;
        ap = n2 / n.b;
        aq = n3 / n.b;
    }

    public static void n() {
        Z = false;
        Y = false;
        for (int i2 = 0; i2 < 30; ++i2) {
            eq.av[i2] = false;
        }
    }

    public static void f(int n2) {
        Z = false;
        Y = false;
        eq.av[n2] = false;
    }

    public static void o() {
        Z = false;
        Y = false;
        for (int i2 = 0; i2 < 30; ++i2) {
            eq.ax[i2] = false;
        }
    }

    public static void g(int n2) {
        Z = false;
        Y = false;
        eq.ax[n2] = false;
    }

    public static void p() {
        Y = false;
        Z = false;
        for (int i2 = 0; i2 < 30; ++i2) {
            eq.aw[i2] = false;
        }
    }

    public static void q() {
        eq.o();
        eq.n();
        eq.p();
        aa = false;
        ab = false;
        ac = false;
        Y = false;
    }

    public static void r() {
        if (!e.a().b()) {
            if (dc.w != null) {
                e.a().a(dc.w, 19129);
            } else {
                int n2;
                String string = s.c[P][1];
                if (aA) {
                    n2 = T[P];
                    string = "192.168.1.188";
                }
                n2 = 19129;
                if (a.a && P == 1) {
                    n2 = 19130;
                }
                e.a().a(string, n2);
            }
        }
    }

    public void s() {
        ae = com.silverknight.a.d;
        af = com.silverknight.a.e;
        ag = ae / 2;
        ah = af / 2;
    }

    public static int t() {
        return (int)(s.a() / 1000L);
    }

    public static boolean a(int n2, int n3, int n4, int n5) {
        if (!Y && !Z) {
            return false;
        }
        return eq.c(n2, n3, n4, n5);
    }

    public static boolean b(int n2, int n3, int n4, int n5) {
        if (!aa) {
            return false;
        }
        return eq.c(n2, n3, n4, n5);
    }

    public static boolean c(int n2, int n3, int n4, int n5) {
        return ap >= n2 && ap <= n2 + n4 && aq >= n3 && aq <= n3 + n5;
    }

    public static boolean d(int n2, int n3, int n4, int n5) {
        return ar >= n2 && ar <= n2 + n4 && as >= n3 && as <= n3 + n5;
    }

    public static boolean h(int n2) {
        switch (n2) {
            case 1: {
                if (!ax[2] && !ax[22]) break;
                return true;
            }
            case 0: {
                if (!ax[8] && !ax[28]) break;
                return true;
            }
            case 2: {
                if (!ax[4] && !ax[24]) break;
                return true;
            }
            case 3: {
                if (!ax[6] && !ax[26]) break;
                return true;
            }
        }
        return false;
    }

    public void i(int n2) {
        switch (n2) {
            case 1: {
                eq.ax[2] = false;
                eq.ax[22] = false;
                break;
            }
            case 0: {
                eq.ax[8] = false;
                eq.ax[28] = false;
                break;
            }
            case 2: {
                eq.ax[4] = false;
                eq.ax[24] = false;
                break;
            }
            case 3: {
                eq.ax[6] = false;
                eq.ax[26] = false;
            }
        }
    }

    public void u() {
        if (aB != 0L && s.a() - aB >= 600000L) {
            aC = ez.g(fq.hI.length);
            eq.b(fq.hp + fq.hI[aC]);
        }
    }

    public static void v() {
        aB = s.a();
        aC = 0;
    }

    static {
        r = new fq();
        t = new fm();
        J = false;
        K = false;
        L = true;
        M = 0;
        N = "";
        O = (byte)-1;
        P = (byte)4;
        Q = (short)-1;
        T = new int[]{19129, 19129, 19129, 19129, 19129, 19129, 19129, 19129};
        U = new int[]{0, 0, 1, 0, 0, 0, 0, 0};
        V = 0L;
        W = "http://knightageonline.com/srvip/";
        X = false;
        Y = false;
        Z = false;
        aa = false;
        ab = false;
        ac = false;
        ad = false;
        ai = 25;
        aj = 14;
        ao = 0;
        au = 0L;
        av = new boolean[30];
        aw = new boolean[30];
        ax = new boolean[30];
        aA = false;
        aB = 0L;
        aC = 0;
    }
}

