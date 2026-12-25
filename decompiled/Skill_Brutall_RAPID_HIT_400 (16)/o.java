/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.IOException;

public final class o {
    private int s;
    private int t;
    private aq u;
    private String v;
    private int[][] w;
    private static String x = " 0123456789+-*='_?.,<>/[]{}!@#$%^&*():a\u00e1\u00e0\u1ea3\u00e3\u1ea1\u00e2\u1ea5\u1ea7\u1ea9\u1eab\u1ead\u0103\u1eaf\u1eb1\u1eb3\u1eb5\u1eb7bcd\u0111e\u00e9\u00e8\u1ebb\u1ebd\u1eb9\u00ea\u1ebf\u1ec1\u1ec3\u1ec5\u1ec7fghi\u00ed\u00ec\u1ec9\u0129\u1ecbjklmno\u00f3\u00f2\u1ecf\u00f5\u1ecd\u00f4\u1ed1\u1ed3\u1ed5\u1ed7\u1ed9\u01a1\u1edb\u1edd\u1edf\u1ee1\u1ee3pqrstu\u00fa\u00f9\u1ee7\u0169\u1ee5\u01b0\u1ee9\u1eeb\u1eed\u1eef\u1ef1vxy\u00fd\u1ef3\u1ef7\u1ef9\u1ef5zwA\u00c1\u00c0\u1ea2\u00c3\u1ea0\u0102\u1eb0\u1eae\u1eb2\u1eb4\u1eb6\u00c2\u1ea4\u1ea6\u1ea8\u1eaa\u1eacBCD\u0110E\u00c9\u00c8\u1eba\u1ebc\u1eb8\u00ca\u1ebe\u1ec0\u1ec2\u1ec4\u1ec6FGHI\u00cd\u00cc\u1ec8\u0128\u1ecaJKLMNO\u00d3\u00d2\u1ece\u00d5\u1ecc\u00d4\u1ed0\u1ed2\u1ed4\u1ed6\u1ed8\u01a0\u1eda\u1edc\u1ede\u1ee0\u1ee2PQRSTU\u00da\u00d9\u1ee6\u0168\u1ee4\u01af\u1ee8\u1eea\u1eec\u1eee\u1ef0VXY\u00dd\u1ef2\u1ef6\u1ef8\u1ef4ZW";
    public static o a;
    public static o b;
    public static o c;
    public static o d;
    public static o e;
    public static o f;
    public static o g;
    public static o h;
    public static o i;
    public static o j;
    public static o k;
    public static o l;
    public static o m;
    public static o n;
    public static o o;
    public static o p;
    public static o q;
    public static o r;
    private String y;

    public static void a() {
        a = new o(x, "/mfont/tahoma_7b_orange.png", "/mfont/tahoma_7b", 0);
        b = new o(x, "/mfont/tahoma_7b_blue.png", "/mfont/tahoma_7b", 0);
        c = new o(x, "/mfont/tahoma_7b_black.png", "/mfont/tahoma_7b", 0);
        d = new o(x, "/mfont/tahoma_7b_yellow.png", "/mfont/tahoma_7b", 0);
        e = new o(x, "/mfont/tahoma_7b_violet.png", "/mfont/tahoma_7b", 0);
        f = new o(x, "/mfont/tahoma_7b_white.png", "/mfont/tahoma_7b", 0);
        g = new o(x, "/mfont/tahoma_7b_green.png", "/mfont/tahoma_7b", 0);
        new o(x, "/mfont/tahoma_7b_brown.png", "/mfont/tahoma_7b", 0);
        h = new o(x, "/mfont/tahoma_7b_red.png", "/mfont/tahoma_7b", 0);
        i = new o(x, "/mfont/tahoma_7_black.png", "/mfont/tahoma_7", 0);
        j = new o(x, "/mfont/tahoma_7_white.png", "/mfont/tahoma_7", 0);
        k = new o(x, "/mfont/tahoma_7_yellow.png", "/mfont/tahoma_7", 0);
        l = new o(x, "/mfont/tahoma_7_orange.png", "/mfont/tahoma_7", 0);
        m = new o(x, "/mfont/tahoma_7_red.png", "/mfont/tahoma_7", 0);
        n = new o(x, "/mfont/tahoma_7_blue.png", "/mfont/tahoma_7", 0);
        o = new o(x, "/mfont/tahoma_7_green.png", "/mfont/tahoma_7", 0);
        p = new o(x, "/mfont/tahoma_7_violet.png", "/mfont/tahoma_7", 0);
        r = new o(x, "/mfont/tahoma_7_gray.png", "/mfont/tahoma_7", 0);
        new o(" 0123456789+-", "/mfont/number_yellow.png", "/mfont/number", 0);
        new o(" 0123456789+-", "/mfont/number_red.png", "/mfont/number", 0);
        new o(" 0123456789+-", "/mfont/number_green.png", "/mfont/number", 0);
        new o(" 0123456789+-", "/mfont/number_white.png", "/mfont/number", 0);
        new o(" 0123456789+-", "/mfont/number_orange.png", "/mfont/number", 0);
        q = new o(" 0123456789+-", "/mfont/number_yellow.png", "/mfont/number", 0);
    }

    private o(String object, String string, String string2, int n2) {
        try {
            ((o)((Object)iOException2)).v = object;
            ((o)((Object)iOException2)).s = 0;
            ((o)((Object)iOException2)).y = string;
            object = null;
            Object object2 = iOException2;
            ((o)((Object)iOException2)).u = aq.a(((o)object2).y);
            try {
                object = aq.b(string2);
                ((o)((Object)iOException2)).w = new int[((DataInputStream)object).readShort()][];
                int n3 = 0;
                while (n3 < ((o)((Object)iOException2)).w.length) {
                    ((o)((Object)iOException2)).w[n3] = new int[4];
                    ((o)((Object)iOException2)).w[n3][0] = ((DataInputStream)object).readShort();
                    ((o)((Object)iOException2)).w[n3][1] = ((DataInputStream)object).readShort();
                    ((o)((Object)iOException2)).w[n3][2] = ((DataInputStream)object).readShort();
                    ((o)((Object)iOException2)).w[n3][3] = ((DataInputStream)object).readShort();
                    ++n3;
                }
                int n4 = ((o)((Object)iOException2)).w[((o)((Object)iOException2)).w.length - 1][3];
                object2 = iOException2;
                ((o)((Object)iOException2)).t = n4;
                return;
            }
            catch (Exception exception) {
                try {
                    ((FilterInputStream)object).close();
                    return;
                }
                catch (IOException iOException) {
                    IOException iOException2 = iOException;
                    iOException.printStackTrace();
                    return;
                }
            }
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            String cfr_ignored_0 = "paht data:" + string;
            return;
        }
    }

    public final int a(String string) {
        int n2 = 0;
        int n3 = 0;
        while (n3 < string.length()) {
            int n4 = this.v.indexOf(string.charAt(n3));
            if (n4 == -1) {
                n4 = 0;
            }
            n2 += this.w[n4][2] + this.s;
            ++n3;
        }
        return n2;
    }

    public final void a(bx bx2, String string, int n2, int n3, int n4, boolean n5) {
        n5 = string.length();
        n4 = n4 == 0 ? n2 : (n4 == 1 ? n2 - this.a(string) : n2 - (this.a(string) >> 1));
        int n6 = 0;
        while (n6 < n5) {
            n2 = this.v.indexOf(string.charAt(n6));
            if (n2 == -1) {
                n2 = 0;
            }
            if (n2 > -1) {
                bx2.a(this.u, this.w[n2][0], this.w[n2][1], this.w[n2][2], this.w[n2][3], 0, n4, n3, 20);
            }
            n4 += this.w[n2][2] + this.s;
            ++n6;
        }
    }

    public static String[] a(String object, String string) {
        et et2 = new et("mFont nodes");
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

    public final String[] a(String stringArray, int n2) {
        et et2 = new et("mFont lines");
        String string = "";
        int n3 = 0;
        while (n3 < stringArray.length()) {
            if (stringArray.charAt(n3) == '\n') {
                et2.a(string);
                string = "";
            } else {
                if (((o)((Object)et3)).a(string = String.valueOf(string) + stringArray.charAt(n3)) > n2) {
                    int n4 = 0;
                    n4 = string.length() - 1;
                    while (n4 >= 0) {
                        if (string.charAt(n4) == ' ') break;
                        --n4;
                    }
                    if (n4 < 0) {
                        n4 = string.length() - 1;
                    }
                    et2.a(string.substring(0, n4));
                    n3 = n3 - (string.length() - n4) + 1;
                    string = "";
                }
                if (n3 == stringArray.length() - 1 && !string.trim().equals("")) {
                    et2.a(string);
                }
            }
            ++n3;
        }
        et et3 = et2;
        stringArray = new String[et3.c()];
        n2 = 0;
        while (n2 < et3.c()) {
            stringArray[n2] = et3.a(n2).toString();
            ++n2;
        }
        return stringArray;
    }
}

