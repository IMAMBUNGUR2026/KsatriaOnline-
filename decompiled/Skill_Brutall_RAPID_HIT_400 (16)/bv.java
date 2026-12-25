/*
 * Decompiled with CFR 0.152.
 */
public final class bv {
    public static boolean a = false;
    public static long b = dx.a();
    public static boolean c = false;

    public static void a() {
        et et2 = new et("GlobalLogicHandler vec");
        if (x.g && fu.a != fu.b && fu.a != fu.d) {
            et2.a(new bt(df.cM, 0));
        }
        et2.a(new bt(df.bS, 6));
        fu.a(df.cl, et2);
        l.a().c();
        if (!c) {
            a = true;
            b = dx.a() + 30000L;
        } else {
            a = false;
            b = 0L;
        }
        if (cn.aQ) {
            a = false;
            b = 0L;
        }
        if (cn.g != null) {
            cn.g.N();
            if (bq.o == 1) {
                bq.o_();
            }
        }
    }
}

