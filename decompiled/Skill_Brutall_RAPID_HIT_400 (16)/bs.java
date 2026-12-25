/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;

public final class bs
extends p {
    private int r = 0;
    public int a = 0;
    private int s = 10;
    private int t;
    private int u;
    private int v;
    private static boolean w = true;
    public static boolean b = true;
    public static fj g;
    public static fj h;
    public static String i;
    public static String j;
    public static int k;
    public static byte l;
    public static aq m;
    public static String n;
    private String[] x;
    public static String o;
    public static int p;
    public static int q;
    private bt y;
    private bt z;
    private bt A;
    private bt B;
    private bt C;
    private bt D;
    private bt E;
    private bt F;
    private bt G;
    private bt H;
    private bt I;
    private bt J;
    private bt K;
    private bt L;
    private int M;
    private int N;
    private int O;
    private boolean P = true;

    static {
        i = "";
        j = "";
        k = 0;
        l = 1;
        String[] stringArray = new String[]{"anh Tr\u00ed", "ku Ng\u00e2n", "Server"};
        o = null;
        p = 0;
    }

    public bs() {
        if (fu.Y < 240) {
            this.r = 10;
        }
        this.v = fu.aa - 30 + this.r;
        if (fu.Y - this.v < 160) {
            this.v = fu.Y - 160 + this.r + 20;
        }
        if (fu.B) {
            this.u = fu.Z + 40;
            this.s = 10;
            this.M = fu.aa - 50;
        } else {
            this.u = fu.X / 2;
        }
        q = o.k.a(df.G);
        if (f.a || cd.a) {
            b = false;
        }
        if (fu.N[fu.I] != 0) {
            b = false;
        }
        if (this.u < 130) {
            this.u = 130 + fu.Z / 2;
        }
        if (fu.B) {
            g = new fj(fu.Z - this.u / 2 + 15, this.M + this.s + this.s / 2, this.u - 30);
            h = new fj(fu.Z - this.u / 2 + 15, this.M + (this.s << 1) + this.s / 2 + bs.g.d, this.u - 30, 40);
        } else {
            g = new fj(fu.Z - this.u / 2 + 15, this.v + this.s + this.s / 2, this.u - 30);
            h = new fj(fu.Z - this.u / 2 + 15, this.v + (this.s << 1) + this.s / 2 + bs.g.d, this.u - 30);
        }
        g.a(df.W);
        h.a(df.X);
        h.d(2);
        if (!fu.B) {
            g.a(true);
        }
        this.y = new bt(df.fY, 0);
        this.B = new bt(df.fT, 1);
        this.C = new bt(df.fT, 1);
        this.F = new bt("OK", 2);
        this.G = new bt(df.Y, 3);
        this.D = new bt(df.fY, 4);
        this.E = new bt(df.fZ, 5, this);
        this.A = new bt(String.valueOf(df.fH) + ": " + dx.b[fu.I][0], 6, this);
        this.H = new bt(df.bX, 7, this);
        this.I = new bt(df.dI, 8, this);
        this.J = new bt(df.fG, 9, this);
        this.K = new bt(df.G, 23, this);
        this.z = new bt(String.valueOf(df.bS) + " Game", -1, this);
        if (fu.Y < 240) {
            this.r = -15;
        }
        this.x = o.i.a(df.bZ, this.u - 20);
        this.a(false);
    }

    public final void c() {
        try {
            gc.a();
            p = ak.f(2);
            super.c();
            if (w) {
                Object object = ak.a("local_server");
                if (object != null) {
                    object = new ByteArrayInputStream((byte[])object);
                    object = new DataInputStream((InputStream)object);
                    try {
                        object.readByte();
                    }
                    catch (IOException iOException) {
                        object = iOException;
                        iOException.printStackTrace();
                    }
                }
                if ((object = ak.a("user_pass")) != null) {
                    try {
                        bs.i();
                    }
                    catch (IOException iOException) {
                        object = iOException;
                        iOException.printStackTrace();
                    }
                    fu.o();
                    if (i.length() > 0) {
                        bs.a(i, j);
                    } else if (g.j().length() > 0) {
                        bs.a(g.j(), h.j());
                    }
                }
            } else {
                Object object = ak.a("user_pass");
                if (object != null) {
                    try {
                        bs.i();
                    }
                    catch (IOException iOException) {
                        object = iOException;
                        iOException.printStackTrace();
                    }
                }
            }
            w = false;
            this.a = 0;
            this.j();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void k() {
        et et2 = new et();
        int n2 = 0;
        while (n2 < df.gG.length) {
            bt bt2 = new bt(df.gG[n2], 27, n2, (cg)this);
            et2.a(bt2);
            ++n2;
        }
        fu.p.b(et2, 2, df.f, false, null);
    }

    private void l() {
        et et2 = new et();
        int n2 = 0;
        while (n2 < df.gF.length) {
            bt bt2 = new bt(df.gF[n2], 24, n2, (cg)this);
            et2.a(bt2);
            ++n2;
        }
        fu.p.b(et2, 2, df.f, false, null);
    }

    private static void a(String string, String string2) {
        if (g.j().intern() == "doiip" && h.j().equals("master")) {
            fu.P = "http://hiepsionline.com/srvip2/";
            fu.a("Da doi ip thanh cong");
            return;
        }
        q.a().a(string, string2, k.a, "0", "0", "0", -1, (byte)-1);
        if (ck.a == null || ds.b == null) {
            q.a().g((byte)61);
        }
    }

    public final void b() {
        g.a(df.W);
        h.a(df.X);
        bs.g.i.a = df.V;
        bs.h.i.a = df.V;
        this.y.a = df.fY;
        this.B.a = df.fT;
        this.C.a = df.fT;
        this.D.a = df.fY;
        this.F.a = "OK";
        if (!fu.B) {
            this.G.a = df.Y;
        }
        this.z.a = df.bS;
        this.H.a = df.bX;
        this.I.a = df.dI;
        this.J.a = df.fG;
        this.m();
        this.x = o.i.a(df.bZ, this.u - 20);
    }

    public final void a(bx bx2) {
        gc.a(bx2);
        gc.b(bx2);
        if (this.P) {
            if (this.a != 1 && m != null) {
                if (fu.B) {
                    bx2.a(m, fu.Z, fu.aa - fu.aa / 2, 3);
                } else {
                    bx2.a(m, fu.Z, fu.aa - 60 - fu.aa / 8, 3);
                }
            }
            gc.c(bx2);
            switch (this.a) {
                case 0: {
                    this.E.b(bx2, this.E.h, this.E.i);
                    this.A.b(bx2, this.A.h, this.A.i);
                    this.E.a(bx2, this.E.h, this.E.i - 6, 2);
                    this.A.a(bx2, this.A.h, this.A.i - 6, 2);
                    break;
                }
                case 1: {
                    if (fu.B) {
                        cg.a(bx2, fu.Z - this.u / 2, this.M - 5, this.u, this.t + 5, true, (byte)14);
                    } else {
                        cg.a(bx2, fu.Z - this.u / 2, this.v - 5, this.u, this.t + 5, true, (byte)14);
                    }
                    g.a(bx2);
                    h.a(bx2);
                    this.H.a(bx2, this.H.h, this.H.i - 6, 3, 1);
                }
            }
        }
        fu.a(bx2);
        o.k.a(bx2, "version: " + k.a, fu.X - 2, 2, 1, false);
        if (cf.X == 0) {
            bx2.a(cg.aB, 0, 0, 0);
        } else if (cf.X == 1) {
            cf.j(bx2);
        }
        if (b) {
            o.k.a(bx2, df.G, fu.X, 15, 1, false);
            bx2.a(16514362);
            bx2.c(fu.X - q, 25, q, 1);
        }
        super.a(bx2);
    }

    public final void a() {
        if (k < 20 && (k += 4) > 20) {
            k = 20;
        }
        if (this.a != 0) {
            g.a();
            h.a();
        } else {
            this.m();
        }
        this.P = !fu.p.a;
        gc.b();
    }

    public final void d() {
        if (fu.am[8]) {
            if (g.f()) {
                g.a(false);
                if (!fu.B) {
                    h.a(true);
                }
            } else if (h.f()) {
                if (!fu.B) {
                    g.a(true);
                }
                h.a(false);
            }
            fu.d(8);
        } else if (fu.am[2]) {
            if (g.f()) {
                g.a(false);
                if (!fu.B) {
                    h.a(true);
                }
            } else if (h.f()) {
                if (!fu.B) {
                    g.a(true);
                }
                h.a(false);
            }
            fu.d(2);
        }
        if (!fu.B) {
            this.Z = g.f() ? g.b() : (h.f() ? h.b() : null);
        }
        super.d();
    }

    public final void e() {
        if (this.a != 0) {
            g.g();
            h.g();
        }
        if (this.a == 1) {
            this.H.b();
        } else if (this.a == 0) {
            this.A.b();
            this.E.b();
        }
        super.e();
    }

    public final void a(int n2) {
        if (g.f()) {
            g.b(n2);
        } else if (h.f()) {
            h.b(n2);
        }
        super.a(n2);
    }

    public static void g() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeUTF(g.j());
            dataOutputStream.writeUTF(h.j());
            ak.a("user_pass", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void h() {
        try {
            byte[] byArray = new byte[]{fu.I};
            ak.a("isIndexServer", byArray);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void i() {
        Object object = ak.a("user_pass");
        if (object == null) {
            return;
        }
        object = new ByteArrayInputStream((byte[])object);
        object = new DataInputStream((InputStream)object);
        g.b(object.readUTF());
        h.b(object.readUTF());
        object = g.j();
        if (object.length() >= 10) {
            object = object.substring(0, 10);
        }
        if (object.compareTo("knightauto") == 0) {
            i = g.j();
            j = h.j();
            g.b("");
            h.b("");
        }
    }

    public final void j() {
        switch (this.a) {
            case 0: {
                if (fu.Y < 240) {
                    this.r = 10;
                }
                g.a(false);
                h.a(false);
                this.Y = !fu.B ? this.G : null;
                if (g.j().length() > 0) {
                    this.aa = this.y;
                    return;
                }
                if (i.length() > 0) {
                    this.aa = this.D;
                    return;
                }
                this.aa = this.B;
                return;
            }
            case 1: {
                if (!fu.B) {
                    g.a(true);
                    h.a(false);
                }
                this.Y = this.C;
                this.aa = this.F;
                this.a(false);
                if (fu.Y < 240) {
                    this.r = 10;
                }
                k = 0;
                return;
            }
            case 2: {
                this.Y = null;
                this.aa = null;
            }
        }
    }

    private void a(boolean bl2) {
        int n2;
        int n3;
        this.t = (bs.g.d << 1) + (this.s << 2);
        this.t = fu.B ? (this.t += bt.k + 3) : (this.t += fu.aa / 8);
        int n4 = this.v + this.t - bt.k / 2 - this.s;
        if (n4 + bt.k / 2 > fu.Y) {
            n3 = fu.Y - bt.k / 2;
        }
        if ((n2 = this.M + this.t - bt.k / 2 - this.s) + bt.k / 2 > fu.Y) {
            n2 = fu.Y - bt.k / 2;
        }
        this.N = 160;
        this.O = 25;
        if (fu.B) {
            this.F.a(fu.Z - bt.j / 2 - 5, n2, null, this.F.a);
            int n5 = bs.h.a + bs.h.c - cg.aK.a / 2 - 10;
            this.H.a(n5, n2 - 37, cg.aK, this.H.a);
            this.H.a(cg.aK, 2, 0);
            this.C.a(fu.Z + bt.j / 2 + 5, n2, null, this.C.a);
            this.D.a(fu.Z - this.N / 2, n3 - 80, null, this.D.a, this.N, this.O);
            this.y.a(fu.Z - this.N / 2, n3 - 80, null, this.y.a, this.N, this.O);
            this.B.a(fu.Z - this.N / 2, n3 - 80, null, this.B.a, this.N, this.O);
            this.E.a(fu.Z - this.N / 2, n3 - 45, null, this.E.a, this.N, this.O);
            this.A.a(fu.Z - this.N / 2, n3 - 10, null, this.A.a, this.N, this.O);
            return;
        }
        this.N = 140;
        this.E.a(fu.Z - this.N / 2, n3 - 60, null, this.E.a, this.N, this.O);
        this.A.a(fu.Z - this.N / 2, n3 - 20, null, this.A.a, this.N, this.O);
    }

    public final void b(int n2, int n3) {
        switch (n2) {
            case 0: {
                fu.o();
                bs.a(g.j(), h.j());
                bv.b = 0L;
                bv.c = false;
                bv.a = false;
                ah.k = false;
                return;
            }
            case 1: {
                fu.o();
                bs.a("1", "1");
                return;
            }
            case 2: {
                this.a = 0;
                this.j();
                return;
            }
            case 3: {
                et et2 = new et();
                if (this.a == 0) {
                    if (!fu.B) {
                        et2.a(this.E);
                        et2.a(this.A);
                        et2.a(this.H);
                        et2.a(this.K);
                    }
                    this.I.a = fu.C ? String.valueOf(df.cx) + df.dI : String.valueOf(df.cw) + df.dI;
                    et2.a(this.I);
                }
                et2.a(this.z);
                fu.p.a(et2, 2, df.cW, false, null);
                return;
            }
            case 4: {
                fu.o();
                bs.a(i, j);
            }
        }
    }

    public final void a_(int n2, int n3) {
        super.a_(n2, n3);
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                fu.c(df.bR, new bt(df.bS, 10, this));
                break;
            }
            case 5: {
                this.a = 1;
                this.j();
                bv.b = 0L;
                bv.c = false;
                bv.a = false;
                ah.k = false;
                break;
            }
            case 6: {
                fu.k = new dc();
                fu.k.c();
                bv.b = 0L;
                bv.c = false;
                bv.a = false;
                ah.k = false;
                break;
            }
            case 7: {
                String string = null;
                string = f.a ? "http://ksatriaonline.indonaga.com/forum/app/index.php?for=event&do=changepass" : (fu.I == 2 ? "http://forum.knightageonline.com/app/index.php?for=event&do=resetpass&lang=en" : (cd.a ? "http://knightandmagic.com/forum/app/index.php?for=event&do=resetpass" : "http://forum.knightageonline.com/app/index.php?for=event&do=resetpass&lang=store"));
                fu.a(df.bV, string);
                break;
            }
            case 8: {
                fu.C = !fu.C;
                byte by2 = (byte)(fu.C ? 1 : 0);
                Object object = new byte[]{by2};
                try {
                    ak.a("isLowDevice", object);
                }
                catch (Exception exception) {
                    object = exception;
                    exception.printStackTrace();
                }
                break;
            }
            case 9: {
                fu.f();
                break;
            }
            case 10: {
                k.a();
                break;
            }
            case 21: {
                fu.c(String.valueOf(df.fO) + k.a + "\n" + df.fP, new bt(df.fQ, 22, this));
                break;
            }
            case 22: {
                TemMidlet.b("http://teamobi.com/terms.htm");
                break;
            }
            case 23: {
                TemMidlet.b.d(df.F);
                break;
            }
            case 24: {
                if (n3 == 0) {
                    dx.b = dx.c;
                    new df();
                    f.a = false;
                    cd.a = false;
                    fu.I = (byte)5;
                    dx.d = 0;
                }
                if (n3 == 1) {
                    f.a = true;
                    cd.a = false;
                    f.a();
                    dx.d = 1;
                    fu.I = 1;
                }
                if (n3 == 2) {
                    cd.a = true;
                    f.a = false;
                    cd.a();
                    dx.d = 2;
                    fu.I = 0;
                }
                ak.d();
                u.b();
                this.m();
                this.L.a = df.f;
                break;
            }
            case 25: {
                this.l();
                break;
            }
            case 26: {
                this.k();
                break;
            }
            case 27: {
                if (n3 == 0) {
                    dx.b = dx.c;
                    new df();
                    f.a = false;
                    cd.a = false;
                    fu.I = (byte)4;
                    dx.d = 0;
                }
                if (n3 == 1) {
                    cd.a = true;
                    f.a = false;
                    cd.a();
                    dx.d = 1;
                    fu.I = 0;
                }
                ak.d();
                u.b();
                this.m();
                this.L.a = df.f;
            }
        }
        super.a(n2, n3);
    }

    private void m() {
        if (this.A.a != String.valueOf(df.fH) + ": " + dx.b[fu.I][0]) {
            this.A.a = String.valueOf(df.fH) + ": " + dx.b[fu.I][0];
        }
        if (fu.B) {
            if (g.j().length() > 0) {
                if (this.E.a != df.ga) {
                    this.E.a = df.ga;
                }
                if (g.j().length() > 13) {
                    String string = null;
                    string = !g.j().equals(n) ? String.valueOf(df.fY) + ": " + g.j().substring(0, 12) + "..." : df.fT;
                    if (this.y.a != string) {
                        this.y.a = string;
                    }
                    if (this.D.a != string) {
                        this.D.a = string;
                        return;
                    }
                } else if (this.y.a != String.valueOf(df.fY) + ": " + g.j()) {
                    this.y.a = String.valueOf(df.fY) + ": " + g.j();
                    this.D.a = String.valueOf(df.fY) + ": " + g.j();
                    return;
                }
            } else if (i.length() > 0) {
                if (this.E.a != df.ga) {
                    this.E.a = df.ga;
                    return;
                }
            } else if (this.E.a != df.fZ) {
                this.E.a = df.fZ;
                return;
            }
        } else if (g.j().length() > 0) {
            if (g.j().length() > 8) {
                String string = String.valueOf(df.W) + ": " + g.j().substring(0, 8) + "...";
                if (this.E.a != string) {
                    this.E.a = string;
                    return;
                }
            } else if (this.E.a != String.valueOf(df.W) + ": " + g.j()) {
                this.E.a = String.valueOf(df.W) + ": " + g.j();
                return;
            }
        } else if (i.length() > 0) {
            if (this.E.a != df.ga) {
                this.E.a = df.ga;
                return;
            }
        } else if (this.E.a != df.fZ) {
            this.E.a = df.fZ;
        }
    }

    public final void a(byte by2) {
        block7: {
            try {
                i = g.j();
                j = h.j();
                ((cg)object).aa = i.length() > 0 ? ((bs)object).D : ((bs)object).B;
                Object object = ak.a("isIndexServer");
                Object object2 = by2;
                if (object != null) {
                    object2 = object[0];
                }
                if (object2 != by2) break block7;
                byte[] byArray = ak.a("user_pass");
                object = byArray;
                if (byArray == null) break block7;
                try {
                    bs.i();
                }
                catch (IOException iOException) {
                    object = iOException;
                    iOException.printStackTrace();
                }
                fu.o();
                if (i.length() > 0) {
                    bs.a(i, j);
                    return;
                }
                if (g.j().length() > 0) {
                    bs.a(g.j(), h.j());
                    return;
                }
            }
            catch (Exception exception) {}
        }
    }
}

