/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.InputStream;

public final class dr
extends z {
    private bc n;
    private int o = 0;
    private boolean p = true;
    private boolean q = false;
    private int r;
    private int s;
    private int t;
    private long u;
    public boolean a;
    private int v = -1;
    private int w = -1;
    private static long x = 0L;
    private static long y = 0L;
    private static long z = 0L;
    private static long A = 0L;
    private long B;
    private short C;
    private byte D = 0;
    public static el b = new el();
    private int E;
    private int F;
    private byte G;

    public dr(String stringArray) {
        this.c = 1;
        stringArray = o.a((String)stringArray, ";");
        this.d = Short.parseShort(stringArray[0]);
        this.e = Short.parseShort(stringArray[1]);
        this.h = Integer.parseInt(stringArray[2]) * cs.l;
        this.i = Integer.parseInt(stringArray[3]) * cs.l;
        this.f = Integer.parseInt(stringArray[4]);
        this.g = Integer.parseInt(stringArray[5]);
        this.r = Integer.parseInt(stringArray[6]);
        this.s = Integer.parseInt(stringArray[7]);
        this.j = 70;
        this.k = 70;
        this.b((byte[])null);
    }

    public dr(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        this.c = 1;
        this.d = (short)n2;
        this.e = (short)n2;
        this.h = n3;
        this.i = n4;
        this.f = n5;
        this.g = n6;
        this.r = n7;
        this.s = n8;
        this.j = 70;
        this.k = 70;
        this.E = 0;
        this.F = 0;
        this.b((byte[])null);
    }

    public dr(int n2, int n3, int n4, int n5, int n6, int n7, int n8, byte[] byArray, long l2, byte by2, int n9, int n10) {
        this.D = 1;
        this.c = (byte)2;
        this.d = (short)n2;
        this.e = (short)n2;
        this.h = n3;
        this.i = n4;
        this.f = n5;
        this.g = n6;
        this.r = n7;
        this.s = n8;
        this.j = 70;
        this.k = 70;
        this.B = l2;
        this.G = by2;
        this.E = n9;
        this.F = n10;
        this.a(byArray);
    }

    public dr(int n2, int n3, int n4, int n5, int n6, int n7, int n8, byte[] byArray) {
        this.D = 1;
        this.c = 1;
        this.d = (short)n2;
        this.e = (short)n2;
        this.h = n3;
        this.i = n4;
        this.f = 0;
        this.g = 0;
        this.r = n7;
        this.s = 0;
        this.j = 70;
        this.k = 70;
        this.E = 0;
        this.F = 0;
        this.a(byArray);
    }

    public dr(int n2, int n3, int n4, byte[] byArray) {
        this.D = 1;
        this.c = (byte)3;
        this.d = (short)n2;
        this.e = (short)n2;
        this.h = n3;
        this.i = n4;
        this.j = 70;
        this.k = 70;
        this.E = 0;
        this.F = 0;
        this.a(byArray);
    }

    private byte[] f() {
        byte[] byArray = null;
        try {
            byte[] byArray2 = ak.a("data_eff" + ((z)object).e);
            Object object = byArray2;
            if (byArray2 != null) {
                object = new ByteArrayInputStream((byte[])object);
                object = new DataInputStream((InputStream)object);
                byArray = new byte[((DataInputStream)object).readShort()];
                ((DataInputStream)object).read(byArray);
                ((FilterInputStream)object).close();
            }
        }
        catch (Exception exception) {}
        return byArray;
    }

    public dr(int n2, int n3, int n4, int n5, int n6, int n7, int n8, byte[] byArray, short s2) {
        this.D = 1;
        this.c = 1;
        this.d = (short)n2;
        this.e = (short)n2;
        this.h = n3;
        this.i = n4;
        this.f = 0;
        this.g = 0;
        this.r = n7;
        this.s = 5;
        this.j = 70;
        this.k = 70;
        this.E = 0;
        this.F = 0;
        this.C = s2;
        this.a(byArray);
    }

    private void a(byte[] object) {
        if (object != null && ((byte[])object).length > 0) {
            this.n = dr.a(this.e, object);
            this.u = fu.ak;
            this.p = true;
            this.q = true;
            this.g();
            return;
        }
        cb cb2 = (cb)b.a("" + this.e);
        object = cb2;
        if (cb2 == null) {
            Object object2 = this.f();
            if (object2 != null && ((byte[])object2).length > 0) {
                cb cb3 = new cb(this.e);
                object = cb3;
                byte[] byArray = object2;
                object2 = cb3;
                cb3.a = byArray;
                b.a(String.valueOf(this.e), object);
                this.n = dr.a(this.e, object.a);
                this.u = fu.ak;
                this.p = true;
                this.q = true;
                object.b = (int)(dx.a() / 1000L);
                this.g();
            } else {
                object = new cb(this.e);
                b.a(String.valueOf(this.e), object);
                cr.a(this.e);
                object.b = (int)(dx.a() / 1000L);
            }
        }
        if (object != null && object.a != null && object.a.length > 0) {
            this.n = dr.a(this.e, object.a);
            this.u = fu.ak;
            this.p = true;
            this.q = true;
            this.g();
        }
    }

    private void b(byte[] byArray) {
        this.n = dr.a(this.e, null);
        this.u = fu.ak;
        this.p = true;
        this.q = true;
        this.g();
    }

    private void b(bx bx2) {
        if (this.D == 1 && !this.q) {
            this.a((byte[])null);
            return;
        }
        try {
            if (this.n != null && this.p) {
                short s2 = this.n.d[this.t];
                int n2 = this.n.c[s2].a.length;
                int n3 = 0;
                while (n3 < n2) {
                    fh fh2 = (fh)this.n.b.a("" + this.n.c[s2].a[n3].c);
                    aq aq2 = cr.a(this.e);
                    if (fh2 != null && aq2 != null && aq2.a != null) {
                        bx2.a(aq2, fh2.a, fh2.b, fh2.c, fh2.d, 0, this.h + this.f + this.n.c[s2].a[n3].a, this.i + this.g + this.n.c[s2].a[n3].b, 0);
                    }
                    ++n3;
                }
                return;
            }
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "paint effauto null img1: " + exception.toString();
            this.p = false;
            this.q = false;
        }
    }

    public final void a(bx bx2) {
        if (this.D == 1 && !this.q) {
            this.a((byte[])null);
            return;
        }
        if (this.c == 3) {
            try {
                if (this.n != null && this.p) {
                    short s2 = this.n.d[this.t];
                    int n2 = this.n.c[s2].a.length;
                    int n3 = 0;
                    while (n3 < n2) {
                        fh fh2 = (fh)this.n.b.a("" + this.n.c[s2].a[n3].c);
                        aq aq2 = cr.a(this.e);
                        if (fh2 != null && aq2 != null && aq2.a != null) {
                            bx2.a(aq2, fh2.a, fh2.b, fh2.c, fh2.d, 0, this.h + this.f + this.n.c[s2].a[n3].a, this.i + this.g + this.n.c[s2].a[n3].b, 0);
                        }
                        ++n3;
                    }
                    return;
                }
            }
            catch (Exception exception) {
                String cfr_ignored_0 = "paint effauto null img1: " + exception.toString();
                this.p = false;
                this.q = false;
            }
            return;
        }
        if (this.c == 4) {
            this.b(bx2);
            return;
        }
        if (!(!fu.C && this.q && cs.i != cs.j || cf.k())) {
            return;
        }
        try {
            if (this.n != null && this.p) {
                short s3 = this.n.d[this.t];
                int n4 = this.n.c[s3].a.length;
                int n5 = 0;
                while (n5 < n4) {
                    fh fh3 = (fh)this.n.b.a("" + this.n.c[s3].a[n5].c);
                    aq aq3 = cr.a(this.e);
                    if (fh3 != null && aq3 != null && aq3.a != null) {
                        bx2.a(aq3, fh3.a, fh3.b, fh3.c, fh3.d, 0, this.h + this.f + this.n.c[s3].a[n5].a, this.i + this.g + this.n.c[s3].a[n5].b, 0);
                    }
                    ++n5;
                }
                return;
            }
        }
        catch (Exception exception) {
            String cfr_ignored_1 = "paint effauto null img1: " + this.e + " " + exception.toString() + " " + this.n.d.length;
            this.p = false;
            this.q = false;
        }
    }

    public final void a(bx bx2, int n2, int n3) {
        if (this.D == 1 && !this.q) {
            this.a((byte[])null);
            return;
        }
        if (fu.C || !this.q || cs.i == cs.j) {
            return;
        }
        try {
            if (this.n != null && this.p) {
                short s2 = this.n.d[this.t];
                int n4 = this.n.c[s2].a.length;
                int n5 = 0;
                while (n5 < n4) {
                    fh fh2 = (fh)this.n.b.a("" + this.n.c[s2].a[n5].c);
                    aq aq2 = cr.a(this.e);
                    if (fh2 != null && aq2 != null && aq2.a != null) {
                        bx2.a(aq2, fh2.a, fh2.b, fh2.c, fh2.d, 0, n2 + this.f + this.n.c[s2].a[n5].a + this.E, n3 + this.g + this.n.c[s2].a[n5].b + this.F, 0);
                    }
                    ++n5;
                }
                return;
            }
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "paint effauto null img " + this.e + " " + exception.toString();
            this.p = false;
            this.q = false;
        }
    }

    public final boolean c() {
        return this.B - dx.a() > 0L && this.G == 1;
    }

    public final boolean d() {
        return this.B - dx.a() > 0L && this.G == 2;
    }

    public final void a() {
        block45: {
            if (this.D == 1 && !this.q) {
                return;
            }
            try {
                if (this.c == 3) {
                    ++this.t;
                    if (this.t >= this.n.d.length - 1) {
                        this.t = 0;
                        this.a = true;
                    }
                    return;
                }
                if (!(!fu.C && this.q && cs.i != cs.j || cf.k())) {
                    return;
                }
                if (this.c == 2 && this.B - dx.a() < 0L) {
                    this.a = true;
                }
                if (this.e == 51) {
                    ++this.t;
                    if (this.t >= this.n.d.length - 1) {
                        this.t = this.n.d.length - 1;
                    }
                    break block45;
                }
                if (this.t >= this.n.d.length - 1) {
                    switch (this.r) {
                        case 0: {
                            ++this.o;
                            this.p = false;
                            if (this.o >= this.s) {
                                this.o = 0;
                                this.p = true;
                                this.t = 0;
                                break;
                            }
                            break block45;
                        }
                        case 1: {
                            this.t = 0;
                            break;
                        }
                        case 2: {
                            this.p = false;
                            if (fu.aj % 5 == 0 && (fu.ak - this.u) / 1000L > (long)this.s) {
                                this.u = fu.ak;
                                this.t = 0;
                                this.p = true;
                                break;
                            }
                            break block45;
                        }
                        case 3: {
                            if (this.C > 0 && ak.f(this.s) == 0) {
                                this.C = (short)(this.C - 1);
                                this.t = 0;
                                break;
                            }
                            if (this.C <= 0) {
                                this.a = true;
                                this.p = false;
                                this.q = false;
                                break;
                            }
                            break block45;
                        }
                        case 4: {
                            if (ak.f(this.s) != 0) break block45;
                            this.t = 0;
                            if (this.v < 0 || ak.f(this.w) != 0 || !this.b()) break block45;
                        }
                        default: {
                            break;
                        }
                    }
                    break block45;
                }
                ++this.t;
            }
            catch (Exception exception) {
                String cfr_ignored_0 = "eff=" + this.e + exception.toString();
                this.p = false;
                this.q = false;
            }
        }
        if (this.v == 48) {
            if (ak.f(this.w) == 0 && this.b()) {
                return;
            }
        } else if (this.v == 49) {
            if (this.t == 35 || this.t == 43 ? this.b() : this.t == 125 && this.b()) {
                return;
            }
        } else if (this.v == 52) {
            if (this.t == 50 && this.b()) {
                return;
            }
        } else if (this.v == 54) {
            if (this.t % 5 == 0 && this.b() && (fu.ak - z) / 100L > 48L) {
                z = fu.ak;
                return;
            }
        } else if (this.v == 53) {
            if (this.t % 5 == 0 && this.b() && (fu.ak - x) / 100L > 68L && fu.a == fu.c) {
                x = fu.ak;
                return;
            }
        } else if (this.v == 55) {
            if (this.t % 5 == 0 && this.b() && (fu.ak - y) / 100L > 28L) {
                y = fu.ak;
                return;
            }
        } else if (this.v == 50) {
            if (this.t == 30 && this.b()) {
                return;
            }
        } else if (this.v == 56 && this.t % 5 == 0 && this.b() && (fu.ak - A) / 100L > 48L) {
            A = fu.ak;
        }
    }

    private static bc a(int n2, byte[] byArray) {
        bc bc2 = (bc)bc.a.a("" + n2);
        if (bc2 == null) {
            bc2 = new bc(n2, byArray);
            bc.a.a(String.valueOf(n2), bc2);
        }
        return bc2;
    }

    public static aq a(int n2) {
        aq aq2 = new aq();
        q.a().a((byte)111, (short)n2);
        return aq2;
    }

    private void g() {
        switch (this.e) {
            case 7: {
                this.v = 48;
                this.w = 200;
                return;
            }
            case 29: {
                this.v = 47;
                this.w = 3;
                return;
            }
            case 11: {
                this.v = 49;
                this.w = 2;
                return;
            }
            case 9: 
            case 12: {
                this.v = 52;
                this.w = 2;
                return;
            }
            case 28: {
                this.v = 54;
                this.w = 2;
                return;
            }
            case 0: 
            case 15: 
            case 17: 
            case 18: 
            case 30: 
            case 32: {
                this.v = 53;
                this.w = 2;
                return;
            }
            case 19: 
            case 20: 
            case 31: {
                this.v = 55;
                this.w = 2;
                return;
            }
            case 6: {
                this.v = 50;
                this.w = 2;
                return;
            }
            case 22: {
                this.v = 56;
                this.w = 2;
            }
        }
    }

    public final void b(int n2) {
        this.l = (short)n2;
    }

    public static void e() {
        Object object = b;
        object = ((el)object).a.keys();
        while (object.hasMoreElements()) {
            String string = (String)object.nextElement();
            cb cb2 = (cb)b.a(string);
            if ((fu.ak - cb2.b) / 1000L <= 60L) continue;
            b.a((Object)string);
        }
    }
}

