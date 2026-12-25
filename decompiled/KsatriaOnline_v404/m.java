/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.IOException;

public class m {
    public static final int a = 0;
    public static final byte b = 1;
    public static final byte c = 2;
    public static final byte d = 0;
    public static final byte e = 1;
    public static final byte f = 2;
    public static final byte g = 3;
    public static final byte h = 4;
    public static final byte i = 5;
    public static final byte j = 6;
    public static final byte k = 7;
    public static final byte l = 8;
    private int M;
    private int N;
    private p O;
    private String P;
    private int[][] Q;
    public static String m = " 0123456789+-*='_?.,<>/[]{}!@#$%^&*():a\u00e1\u00e0\u1ea3\u00e3\u1ea1\u00e2\u1ea5\u1ea7\u1ea9\u1eab\u1ead\u0103\u1eaf\u1eb1\u1eb3\u1eb5\u1eb7bcd\u0111e\u00e9\u00e8\u1ebb\u1ebd\u1eb9\u00ea\u1ebf\u1ec1\u1ec3\u1ec5\u1ec7fghi\u00ed\u00ec\u1ec9\u0129\u1ecbjklmno\u00f3\u00f2\u1ecf\u00f5\u1ecd\u00f4\u1ed1\u1ed3\u1ed5\u1ed7\u1ed9\u01a1\u1edb\u1edd\u1edf\u1ee1\u1ee3pqrstu\u00fa\u00f9\u1ee7\u0169\u1ee5\u01b0\u1ee9\u1eeb\u1eed\u1eef\u1ef1vxy\u00fd\u1ef3\u1ef7\u1ef9\u1ef5zwA\u00c1\u00c0\u1ea2\u00c3\u1ea0\u0102\u1eb0\u1eae\u1eb2\u1eb4\u1eb6\u00c2\u1ea4\u1ea6\u1ea8\u1eaa\u1eacBCD\u0110E\u00c9\u00c8\u1eba\u1ebc\u1eb8\u00ca\u1ebe\u1ec0\u1ec2\u1ec4\u1ec6FGHI\u00cd\u00cc\u1ec8\u0128\u1ecaJKLMNO\u00d3\u00d2\u1ece\u00d5\u1ecc\u00d4\u1ed0\u1ed2\u1ed4\u1ed6\u1ed8\u01a0\u1eda\u1edc\u1ede\u1ee0\u1ee2PQRSTU\u00da\u00d9\u1ee6\u0168\u1ee4\u01af\u1ee8\u1eea\u1eec\u1eee\u1ef0VXY\u00dd\u1ef2\u1ef6\u1ef8\u1ef4ZW";
    public static m n;
    public static m o;
    public static m p;
    public static m q;
    public static m r;
    public static m s;
    public static m t;
    public static m u;
    public static m v;
    public static m w;
    public static m x;
    public static m y;
    public static m z;
    public static m A;
    public static m B;
    public static m C;
    public static m D;
    public static m E;
    public static m F;
    public static m G;
    public static m H;
    public static m I;
    public static m J;
    public static m K;
    String L;

    public static void a() {
        n = new m(m, "/mfont/tahoma_7b_orange.png", "/mfont/tahoma_7b", 0);
        o = new m(m, "/mfont/tahoma_7b_blue.png", "/mfont/tahoma_7b", 0);
        p = new m(m, "/mfont/tahoma_7b_black.png", "/mfont/tahoma_7b", 0);
        q = new m(m, "/mfont/tahoma_7b_yellow.png", "/mfont/tahoma_7b", 0);
        r = new m(m, "/mfont/tahoma_7b_violet.png", "/mfont/tahoma_7b", 0);
        s = new m(m, "/mfont/tahoma_7b_white.png", "/mfont/tahoma_7b", 0);
        t = new m(m, "/mfont/tahoma_7b_green.png", "/mfont/tahoma_7b", 0);
        v = new m(m, "/mfont/tahoma_7b_brown.png", "/mfont/tahoma_7b", 0);
        u = new m(m, "/mfont/tahoma_7b_red.png", "/mfont/tahoma_7b", 0);
        w = new m(m, "/mfont/tahoma_7_black.png", "/mfont/tahoma_7", 0);
        x = new m(m, "/mfont/tahoma_7_white.png", "/mfont/tahoma_7", 0);
        y = new m(m, "/mfont/tahoma_7_yellow.png", "/mfont/tahoma_7", 0);
        z = new m(m, "/mfont/tahoma_7_orange.png", "/mfont/tahoma_7", 0);
        A = new m(m, "/mfont/tahoma_7_red.png", "/mfont/tahoma_7", 0);
        B = new m(m, "/mfont/tahoma_7_blue.png", "/mfont/tahoma_7", 0);
        C = new m(m, "/mfont/tahoma_7_green.png", "/mfont/tahoma_7", 0);
        D = new m(m, "/mfont/tahoma_7_violet.png", "/mfont/tahoma_7", 0);
        K = new m(m, "/mfont/tahoma_7_gray.png", "/mfont/tahoma_7", 0);
        E = new m(" 0123456789+-", "/mfont/number_yellow.png", "/mfont/number", 0);
        F = new m(" 0123456789+-", "/mfont/number_red.png", "/mfont/number", 0);
        G = new m(" 0123456789+-", "/mfont/number_green.png", "/mfont/number", 0);
        H = new m(" 0123456789+-", "/mfont/number_white.png", "/mfont/number", 0);
        I = new m(" 0123456789+-", "/mfont/number_orange.png", "/mfont/number", 0);
        J = new m(" 0123456789+-", "/mfont/number_yellow.png", "/mfont/number", 0);
    }

    public m(String string, String string2, String string3, int n2) {
        try {
            this.P = string;
            this.M = n2;
            this.L = string2;
            DataInputStream dataInputStream = null;
            this.b();
            try {
                dataInputStream = p.e(string3);
                this.Q = new int[dataInputStream.readShort()][];
                for (int i2 = 0; i2 < this.Q.length; ++i2) {
                    this.Q[i2] = new int[4];
                    this.Q[i2][0] = dataInputStream.readShort();
                    this.Q[i2][1] = dataInputStream.readShort();
                    this.Q[i2][2] = dataInputStream.readShort();
                    this.Q[i2][3] = dataInputStream.readShort();
                }
                this.a(this.Q[this.Q.length - 1][3]);
            }
            catch (Exception exception) {
                try {
                    dataInputStream.close();
                }
                catch (IOException iOException) {
                    iOException.printStackTrace();
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            s.b("paht data:" + string2);
        }
    }

    public void b() {
        this.O = p.c(this.L);
    }

    public void c() {
        this.O = null;
    }

    public int d() {
        return this.N;
    }

    public void a(int n2) {
        this.N = n2;
    }

    public int a(String string) {
        int n2 = 0;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            int n3 = this.P.indexOf(string.charAt(i2));
            if (n3 == -1) {
                n3 = 0;
            }
            n2 += this.Q[n3][2] + this.M;
        }
        return n2;
    }

    public void a(n n2, String string, int n3, int n4, int n5, boolean bl2) {
        int n6 = string.length();
        int n7 = n5 == 0 ? n3 : (n5 == 1 ? n3 - this.a(string) : n3 - (this.a(string) >> 1));
        for (int i2 = 0; i2 < n6; ++i2) {
            int n8 = this.P.indexOf(string.charAt(i2));
            if (n8 == -1) {
                n8 = 0;
            }
            if (n8 > -1) {
                n2.a(this.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7, n4, 20, bl2);
            }
            n7 += this.Q[n8][2] + this.M;
        }
    }

    public void a(n n2, String string, int n3, int n4, int n5, m m2, boolean bl2) {
        int n6 = string.length();
        int n7 = n5 == 0 ? n3 : (n5 == 1 ? n3 - this.a(string) : n3 - (this.a(string) >> 1));
        for (int i2 = 0; i2 < n6; ++i2) {
            int n8 = this.P.indexOf(string.charAt(i2));
            if (n8 == -1) {
                n8 = 0;
            }
            if (n8 > -1) {
                n2.a(m2.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7 + 1, n4, 20, bl2);
                n2.a(m2.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7, n4 + 1, 20, bl2);
                n2.a(this.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7, n4, 20, bl2);
            }
            n7 += this.Q[n8][2] + this.M;
        }
    }

    public void a(n n2, String string, int n3, int n4, int n5, m m2, m m3, boolean bl2) {
        int n6 = string.length();
        int n7 = n5 == 0 ? n3 : (n5 == 1 ? n3 - this.a(string) : n3 - (this.a(string) >> 1));
        for (int i2 = 0; i2 < n6; ++i2) {
            int n8 = this.P.indexOf(string.charAt(i2));
            if (n8 == -1) {
                n8 = 0;
            }
            if (n8 > -1) {
                n2.a(m2.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7 + 1, n4, 20, bl2);
                n2.a(m3.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7, n4 + 1, 20, bl2);
                n2.a(this.O, this.Q[n8][0], this.Q[n8][1], this.Q[n8][2], this.Q[n8][3], 0, n7, n4, 20, bl2);
            }
            n7 += this.Q[n8][2] + this.M;
        }
    }

    public t a(String string, int n2) {
        t t2 = new t("mFont lines");
        String string2 = "";
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (string.charAt(i2) == '\n') {
                t2.a(string2);
                string2 = "";
                continue;
            }
            if (this.a(string2 = string2 + string.charAt(i2)) > n2) {
                int n3 = 0;
                for (n3 = string2.length() - 1; n3 >= 0 && string2.charAt(n3) != ' '; --n3) {
                }
                if (n3 < 0) {
                    n3 = string2.length() - 1;
                }
                t2.a(string2.substring(0, n3));
                i2 = i2 - (string2.length() - n3) + 1;
                string2 = "";
            }
            if (i2 != string.length() - 1 || string2.trim().equals("")) continue;
            t2.a(string2);
        }
        return t2;
    }

    public static String[] a(String string, String string2) {
        t t2 = new t("mFont nodes");
        int n2 = string.indexOf(string2);
        while (n2 >= 0) {
            t2.a(string.substring(0, n2));
            string = string.substring(n2 + string2.length());
            n2 = string.indexOf(string2);
        }
        t2.a(string);
        String[] stringArray = new String[t2.a()];
        if (t2.a() > 0) {
            for (int i2 = 0; i2 < t2.a(); ++i2) {
                stringArray[i2] = (String)t2.a(i2);
            }
        }
        return stringArray;
    }

    public String b(String string) {
        String string2 = "";
        boolean bl2 = false;
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (!bl2) {
                String string3 = string.substring(i2, string.length());
                string2 = this.b(string3, " ") ? string2 + string.charAt(i2) + "-" : string2 + string3;
                bl2 = true;
                continue;
            }
            if (string.charAt(i2) != ' ') continue;
            bl2 = false;
        }
        return string2;
    }

    public String[] b(String string, int n2) {
        t t2 = this.a(string, n2);
        String[] stringArray = new String[t2.a()];
        for (int i2 = 0; i2 < t2.a(); ++i2) {
            stringArray[i2] = t2.a(i2).toString();
        }
        return stringArray;
    }

    public boolean b(String string, String string2) {
        for (int i2 = 0; i2 < string.length(); ++i2) {
            if (!String.valueOf(string.charAt(i2)).equals(string2)) continue;
            return true;
        }
        return false;
    }
}

