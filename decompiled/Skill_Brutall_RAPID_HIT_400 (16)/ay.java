/*
 * Decompiled with CFR 0.152.
 */
public final class ay {
    public static el a = new el();
    public long b;
    public aq c;

    private ay(int n2) {
        this.c = aq.a("/eff/g" + n2 + ".png");
        if (this.c == null || this.c.a == null) {
            aq aq2 = new aq();
            q.a().a((byte)110, (short)n2);
            this.c = aq2;
        }
        this.b = fu.ak;
    }

    public ay() {
    }

    public static aq a(int n2) {
        ay ay2 = (ay)a.a("" + n2);
        if (ay2 == null) {
            ay2 = new ay(n2);
            a.a("" + n2, ay2);
        } else {
            ay2.b = fu.ak;
        }
        return ay2.c;
    }

    public static void a() {
        Object object = a;
        object = ((el)object).a.keys();
        while (object.hasMoreElements()) {
            String string = (String)object.nextElement();
            ay ay2 = (ay)a.a(string);
            if ((fu.ak - ay2.b) / 1000L <= 60L) continue;
            a.a((Object)string);
        }
    }
}

