/*
 * Decompiled with CFR 0.152.
 */
import java.util.Enumeration;

public class at {
    public static int a = 0;
    private static at f;
    public static fd b;
    public static t c;
    public static o d;
    private boolean g = false;
    static byte e;

    public static at a() {
        return f == null ? (f = new at()) : f;
    }

    public void b() {
        if (!this.g) {
            at.c();
            at.d();
            this.g = true;
        }
    }

    public static void c() {
    }

    private static void a(byte[] byArray, byte[][] byArray2) {
    }

    public static void a(int n2, byte[] byArray) {
    }

    public static void a(byte by2, byte[] byArray) {
    }

    public static void d() {
    }

    public static void e() {
    }

    public static av a(short s2, int n2) {
        av av2 = (av)d.a(s2 + "");
        int n3 = s2 - a;
        if (av2 == null) {
            av2 = new av();
            av2.b = s2;
            av2.d = true;
            d.a(s2 + "", av2);
            if (av2.a == null && s2 >= a) {
                try {
                    av2.a = p.c("/imgDataEff/" + n3 + ".png");
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (av2.a == null && s.a() / 1000L - av2.e > 30L) {
                gq.a().a((byte)n2, (short)n3);
            }
        } else {
            av2.c = eq.au;
        }
        return av2;
    }

    public static void b(short s2, int n2) {
        av av2 = (av)d.a(s2 + "");
        int n3 = s2 - a;
        if (av2 == null) {
            av2 = new av();
            av2.b = s2;
            av2.d = true;
            d.a(s2 + "", av2);
            if (av2.a == null && s2 >= a) {
                try {
                    av2.a = p.c("/imgDataEff/" + n3 + ".png");
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (av2.a == null && s.a() / 1000L - av2.e > 30L) {
                gq.a().a((byte)n2, (short)n3);
            }
            av2.c = (int)(s.a() / 1000L);
        }
    }

    public static void f() {
        Enumeration enumeration = d.c();
        while (enumeration.hasMoreElements()) {
            String string = (String)enumeration.nextElement();
            av av2 = (av)d.a(string);
            if ((eq.au - av2.c) / 1000L <= 60L) continue;
            if (av2.a != null) {
                av2.a.a();
            }
            d.c(string);
        }
    }

    static {
        c = new t();
        d = new o();
        e = 0;
    }
}

