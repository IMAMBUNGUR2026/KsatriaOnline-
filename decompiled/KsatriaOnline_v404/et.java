/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;

public class et {
    public static o a = new o();
    public long b;
    int c;
    public p d;

    public et(int n2) {
        this.c = n2;
        this.d = p.c("/effauto/eff_" + n2 + ".png");
        if (this.d == null || this.d.a == null) {
            this.d = x.a(n2);
        }
        this.b = eq.au;
    }

    public static void a() {
        Enumeration enumeration = a.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            et et2 = (et)a.a(string);
            if ((eq.au - et2.b) / 1000L <= 60L) continue;
            if (et2.d != null) {
                et2.d.a();
            }
            a.c(string);
        }
    }

    public static p a(int n2) {
        et et2 = (et)a.a("" + n2);
        if (et2 == null) {
            et2 = new et(n2);
            a.a("" + n2, et2);
            if (et2 == null || et2.d == null) {
                gq.a().a((byte)111, (short)n2);
            }
        } else {
            et2.b = eq.au;
        }
        return et2.d;
    }

    public static p b(int n2) {
        et et2 = (et)a.a("" + n2);
        if (et2 == null) {
            et2 = new et(n2);
            a.a("" + n2, et2);
            if (et2 == null || et2.d == null) {
                gq.a().a((byte)7, (short)n2);
            }
        } else {
            et2.b = eq.au;
        }
        return et2.d;
    }

    public static void b() {
        Enumeration enumeration = a.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            Object object = a.a(string);
            et et2 = null;
            if (object != null) {
                et2 = (et)object;
            }
            if (et2 == null || et2.d == null) continue;
            et2.d.a();
        }
        a.a();
    }
}

