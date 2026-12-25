/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;

public class es {
    public static o a = new o();
    public static long b = 0L;
    public long c;
    public int d;
    public p e;

    public es(int n2) {
        this.d = n2;
        this.e = p.c("/eff/g" + n2 + ".png");
        if (this.e == null || this.e.a == null) {
            this.e = es.b(n2);
        }
        this.c = eq.au;
    }

    public es() {
    }

    public es(int n2, p p2) {
        this.d = n2;
        this.e = p2;
        this.c = eq.au;
    }

    public static p a(int n2) {
        es es2 = (es)a.a("" + n2);
        if (es2 == null) {
            es2 = new es(n2);
            a.a("" + n2, es2);
        } else {
            es2.c = eq.au;
        }
        return es2.e;
    }

    public static void a() {
        Enumeration enumeration = a.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            es es2 = (es)a.a(string);
            if ((eq.au - es2.c) / 1000L <= 60L) continue;
            if (es2.e != null) {
                es2.e.a();
            }
            a.c(string);
        }
    }

    public static void b() {
        Enumeration enumeration = a.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            Object object = a.a(string);
            es es2 = null;
            if (object != null) {
                es2 = (es)object;
            }
            if (es2 == null || es2.e == null) continue;
            es2.e.a();
        }
        a.a();
    }

    public static p b(int n2) {
        p p2 = new p();
        b = eq.au;
        gq.a().a((byte)110, (short)n2);
        return p2;
    }
}

