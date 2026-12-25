/*
 * Decompiled with CFR 0.152.
 */
public final class fq {
    public static int a = 0;
    public static el b;

    static {
        new et();
        b = new el();
    }

    public static em a(short s2, int n2) {
        em em2 = (em)b.a(String.valueOf(s2));
        short s3 = s2;
        if (em2 == null) {
            em2 = new em();
            b.a(String.valueOf(s2), em2);
            if (em2.a == null && s2 >= 0) {
                try {
                    em2.a = aq.a("/imgDataEff/" + s3 + ".png");
                }
                catch (Exception exception) {}
            }
            if (em2.a == null && dx.a() / 1000L > 30L) {
                q.a().a((byte)n2, s3);
            }
        } else {
            em2.b = fu.ak;
        }
        return em2;
    }

    public static void b(short s2, int n2) {
        em em2 = (em)b.a(String.valueOf(s2));
        short s3 = s2;
        if (em2 == null) {
            em2 = new em();
            b.a(String.valueOf(s2), em2);
            if (em2.a == null && s2 >= 0) {
                try {
                    em2.a = aq.a("/imgDataEff/" + s3 + ".png");
                }
                catch (Exception exception) {}
            }
            if (em2.a == null && dx.a() / 1000L > 30L) {
                q.a().a((byte)n2, s3);
            }
            em2.b = (int)(dx.a() / 1000L);
        }
    }

    public static void a() {
        Object object = b;
        object = ((el)object).a.keys();
        while (object.hasMoreElements()) {
            String string = (String)object.nextElement();
            em em2 = (em)b.a(string);
            if ((fu.ak - em2.b) / 1000L <= 60L) continue;
            b.a((Object)string);
        }
    }
}

