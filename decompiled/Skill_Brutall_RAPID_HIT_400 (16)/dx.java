/*
 * Decompiled with CFR 0.152.
 */
public final class dx {
    public static boolean a = false;
    public static String[][] b = new String[][]{{"Chi\u1ebfn Th\u1ea7n", "hs1.teamobi.com"}, {"R\u1ed3ng L\u1eeda", "hs2.teamobi.com"}, {"Global Server", "hsglobal.teamobi.com"}, {"Ph\u01b0\u1ee3ng Ho\u00e0ng", "hs3.teamobi.com"}, {"Nh\u00e2n M\u00e3", "hs5.teamobi.com"}, {"K\u00ec L\u00e2n (New)", "hs6.teamobi.com"}, {"Th\u00e1ch \u0110\u1ea5u", "hs4.teamobi.com"}};
    public static String[][] c = new String[][]{{"Chi\u1ebfn Th\u1ea7n", "hs1.teamobi.com"}, {"R\u1ed3ng L\u1eeda", "hs2.teamobi.com"}, {"Global Server", "hsglobal.teamobi.com"}, {"Ph\u01b0\u1ee3ng Ho\u00e0ng", "hs3.teamobi.com"}, {"Nh\u00e2n M\u00e3", "hs5.teamobi.com"}, {"K\u00ec L\u00e2n (New)", "hs6.teamobi.com"}, {"Th\u00e1ch \u0110\u1ea5u", "hs4.teamobi.com"}};
    public static int d;
    public static boolean e;
    public static boolean f;
    public static boolean g;
    public static boolean h;
    public static int i;
    public static boolean j;
    public static boolean k;

    static {
        String[][] stringArrayArray = new String[][]{{"Indo Naga", "hsindo.teamobi.com"}, {"Indo Garuda(new)", "hsindo.teamobi.com"}, {"Knight Age (ENG)", "hsglobal.teamobi.com"}};
        String[][] stringArrayArray2 = new String[][]{{"Fire Dragon (ENG)", "46.137.254.172"}, {"Sky Dragon (SPN)", "54.254.156.202"}, {"Knight Age (ENG)", "hsglobal.teamobi.com"}};
        e = false;
        f = false;
        g = false;
        h = true;
        i = 0;
        j = true;
        k = false;
    }

    public static long a() {
        return System.currentTimeMillis();
    }

    public static void b() {
        System.gc();
    }

    public static int[][] a(int n2, int n3) {
        int[][] nArray = new int[n2][n3];
        return nArray;
    }

    public static byte[][] b(int n2, int n3) {
        byte[][] byArray = new byte[4][n3];
        return byArray;
    }

    public static byte[][][] a(int n2, int n3, int n4) {
        byte[][][] byArray = new byte[4][3][2];
        return byArray;
    }

    public static String[] a(String object, String string) {
        et et2 = new et("mSys nodes");
        int n2 = object.indexOf(string);
        while (n2 >= 0) {
            et2.a(object.substring(0, n2));
            object = object.substring(n2 + string.length());
            n2 = object.indexOf(string);
        }
        et2.a(object);
        object = new String[et2.c()];
        if (et2.c() > 0) {
            int n3 = 0;
            while (n3 < et2.c()) {
                object[n3] = (String)et2.a(n3);
                ++n3;
            }
        }
        return object;
    }

    public static String c() {
        return "";
    }

    public static String d() {
        return "";
    }

    public static String e() {
        return "";
    }
}

