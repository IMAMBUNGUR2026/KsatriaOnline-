/*
 * Decompiled with CFR 0.152.
 */
public final class cr {
    public static el a = new el();
    public long b;
    public aq c;

    private cr(int n2) {
        this.c = aq.a("/effauto/eff_" + n2 + ".png");
        if (this.c == null || this.c.a == null) {
            this.c = dr.a(n2);
        }
        this.b = fu.ak;
    }

    public static void a() {
        Object object = a;
        object = ((el)object).a.keys();
        while (object.hasMoreElements()) {
            String string = (String)object.nextElement();
            cr cr2 = (cr)a.a(string);
            if ((fu.ak - cr2.b) / 1000L <= 60L) continue;
            a.a((Object)string);
        }
    }

    public static aq a(int n2) {
        cr cr2 = (cr)a.a("" + n2);
        if (cr2 == null) {
            cr2 = new cr(n2);
            a.a("" + n2, cr2);
            if (cr2.c == null) {
                q.a().a((byte)111, (short)n2);
            }
        } else {
            cr2.b = fu.ak;
        }
        return cr2.c;
    }
}

