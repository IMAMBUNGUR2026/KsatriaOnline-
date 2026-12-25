/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.TextBox
 *  javax.microedition.midlet.MIDlet
 */
import com.silverknight.TemMidlet;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextBox;
import javax.microedition.midlet.MIDlet;

public final class fj
extends cg {
    public int a;
    public int b;
    public int c;
    private int l = 0;
    public int d;
    public boolean e;
    private boolean m = false;
    public boolean f = true;
    private static int n = 1;
    private static int[] o = new int[]{18, 14, 11, 9, 6, 4, 2};
    private static String[] p = new String[]{" 0", ".,@?!_1\"/$-():*+<=>;%&~#%^&*{}[];'/1", "abc2\u00e2\u0103", "def3\u0111\u00ea", "ghi4", "jkl5", "mno6\u00f4\u01a1", "pqrs7", "tuv8\u01b0", "wxyz9", "*", "#"};
    private static String[] q = new String[]{"0", "1", "abc2", "def3", "ghi4", "jkl5", "mno6", "pqrs7", "tuv8", "wxyz9", "0", "0"};
    private static String[] r = new String[]{" 0", "er1", "ty2", "ui3", "df4", "gh5", "jk6", "cv7", "bn8", "m9", "0", "0", "qw!", "as?", "zx", "op.", "l,"};
    private String s = "";
    private String t = "";
    private String u = "";
    public int g = 0;
    private int v = 0;
    private int w = 500;
    private int x = 0;
    private static int y = -1984;
    private int z = 0;
    private int A = 0;
    private int B = 10;
    private int C = 0;
    public static boolean h;
    private static int D;
    private static int E;
    private static int F;
    public bt i;
    private String G = "";
    public String j = "";
    private String H = "";
    private int I = 0;
    public static boolean k;
    private int J = -1;
    private int K = 0;
    private int L = 0;
    private long M = 0L;
    private static String N;
    private int O = 0;
    private static int[][] P;

    static {
        D = 0;
        String[] stringArray = new String[]{"abc", "Abc", "ABC", "123"};
        E = 11;
        k = false;
        N = "a\u00e1\u00e0\u1ea3\u00e3\u1ea1\u00e2\u1ea5\u1ea7\u1ea9\u1eab\u1ead\u0103\u1eaf\u1eb1\u1eb3\u1eb5\u1eb7e\u00e9\u00e8\u1ebb\u1ebd\u1eb9\u00ea\u1ebf\u1ec1\u1ec3\u1ec5\u1ec7i\u00ed\u00ec\u1ec9\u0129\u1ecbo\u00f3\u00f2\u1ecf\u00f5\u1ecd\u00f4\u1ed1\u1ed3\u1ed5\u1ed7\u1ed9\u01a1\u1edb\u1edd\u1edf\u1ee1\u1ee3u\u00fa\u00f9\u1ee7\u0169\u1ee5\u01b0\u1ee9\u1eeb\u1eed\u1eef\u1ef1y\u00fd\u1ef3\u1ef7\u1ef9\u1ef5";
        P = new int[][]{{32, 48}, {49, 69}, {50, 84}, {51, 85}, {52, 68}, {53, 71}, {54, 74}, {55, 67}, {56, 66}, {57, 77}, {42, 128}, {35, 137}, {33, 113}, {63, 97}, {64, 121, 122}, {46, 111}, {44, 108}};
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (!this.e) break;
                this.m();
            }
        }
    }

    public static void a(int n2) {
        fj.p[0] = " 0";
        fj.p[10] = "*";
        fj.p[11] = "#";
        E = 35;
        F = 42;
    }

    public final void a(boolean bl2) {
        if (this.e != bl2) {
            D = 0;
        }
        y = -1984;
        fu.p();
        this.e = bl2;
    }

    public final bt b() {
        return this.i;
    }

    public static int c() {
        if (fu.B) {
            return 28;
        }
        return 20;
    }

    private void k() {
        this.i = new bt(df.V, 0, this);
    }

    public fj() {
        this.k();
        this.a(false);
        this.l();
    }

    public fj(int n2, int n3, int n4) {
        this.a = n2;
        this.b = n3;
        this.c = n4;
        this.l = 0;
        this.k();
        this.a(false);
        this.l();
    }

    public fj(int n2, int n3, int n4, int n5) {
        this.a = n2;
        this.b = n3;
        this.c = n4;
        this.l = 40;
        this.k();
        this.a(false);
        this.l();
    }

    private void l() {
        this.d = 20;
        if (fu.B) {
            this.d = 28;
        }
    }

    public final void a(String string) {
        this.H = string;
    }

    private void m() {
        if (this.g > 0 && this.s.length() > 0) {
            this.s = String.valueOf(this.s.substring(0, this.g - 1)) + this.s.substring(this.g, this.s.length());
            --this.g;
            this.f(0);
            this.o();
        }
    }

    private void f(int n2) {
        this.u = this.C == 2 ? this.t : this.s;
        int n3 = o.i.a(this.u.substring(0, this.g));
        if (n2 == -1) {
            if (n3 + this.x < 15 && this.g > 0 && this.g < this.u.length()) {
                this.x += o.i.a(this.u.substring(this.g, this.g + 1));
            }
        } else if (n2 == 1) {
            if (n3 + this.x > this.c - 25 && this.g < this.u.length() && this.g > 0) {
                this.x -= o.i.a(this.u.substring(this.g - 1, this.g));
            }
        } else {
            this.x = -(n3 - (this.c - 12));
        }
        if (this.x > 0) {
            this.x = 0;
            return;
        }
        if (this.x < 0 && this.x < -(n2 = o.i.a(this.u) - (this.c - 12))) {
            this.x = -n2;
        }
    }

    private void g(int n2) {
        if (!(this.C != 2 && this.C != 3 || n2 >= 48 && n2 <= 57 || n2 >= 65 && n2 <= 90 || n2 >= 97 && n2 <= 122)) {
            return;
        }
        if (this.s.length() < this.w) {
            String string = String.valueOf(this.s.substring(0, this.g)) + (char)n2;
            if (this.g < this.s.length()) {
                string = String.valueOf(string) + this.s.substring(this.g, this.s.length());
            }
            this.s = string;
            ++this.g;
            this.o();
            this.f(0);
        }
    }

    public final boolean b(int n2) {
        Object object;
        if (n2 == 8 || n2 == -8 || n2 == 204) {
            this.m();
            return true;
        }
        if (!fu.B && n2 >= 65 && n2 <= 122) {
            h = true;
            object = new byte[]{1};
            try {
                ak.a("isQty", (byte[])object);
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
        if (h) {
            if (n2 == 45) {
                if (n2 == y && this.z < o[n]) {
                    this.u = this.s = String.valueOf(this.s.substring(0, this.g - 1)) + '_';
                    this.o();
                    this.f(0);
                    y = -1984;
                    return false;
                }
                y = 45;
            }
            if (n2 >= 32) {
                this.g(n2);
                return false;
            }
        }
        if (!h && n2 == E) {
            if (++D > 3) {
                D = 0;
            }
            y = E;
            fu.p();
            this.z = 1;
            y = n2;
            return false;
        }
        if (n2 == F && this.C == 0) {
            this.n();
            return false;
        }
        if (n2 == 42) {
            n2 = 58;
        }
        if (n2 == 35) {
            n2 = 59;
        }
        if (n2 >= 48 && n2 <= 59) {
            if (this.C == 0 || this.C == 2 || this.C == 3) {
                object = null;
                object = this.C == 2 || this.C == 3 ? (Object)q : (Object)p;
                if (n2 == y) {
                    this.A = (this.A + 1) % object[n2 - 48].length();
                    char c2 = object[n2 - 48].charAt(this.A);
                    c2 = D == 0 ? Character.toLowerCase(c2) : (D == 1 ? Character.toUpperCase(c2) : (D == 2 ? Character.toUpperCase(c2) : object[n2 - 48].charAt(object[n2 - 48].length() - 1)));
                    object = String.valueOf(this.s.substring(0, this.g - 1)) + c2;
                    if (this.g < this.s.length()) {
                        object = String.valueOf(object) + this.s.substring(this.g, this.s.length());
                    }
                    this.s = object;
                    this.z = o[n];
                    this.o();
                } else if (this.s.length() < this.w) {
                    if (D == 1 && y != -1984) {
                        D = 0;
                    }
                    this.A = 0;
                    char c3 = object[n2 - 48].charAt(this.A);
                    c3 = D == 0 ? Character.toLowerCase(c3) : (D == 1 ? Character.toUpperCase(c3) : (D == 2 ? Character.toUpperCase(c3) : object[n2 - 48].charAt(object[n2 - 48].length() - 1)));
                    object = String.valueOf(this.s.substring(0, this.g)) + c3;
                    if (this.g < this.s.length()) {
                        object = String.valueOf(object) + this.s.substring(this.g, this.s.length());
                    }
                    this.s = object;
                    this.z = o[n];
                    ++this.g;
                    this.o();
                    this.f(0);
                }
                y = n2;
            } else if (this.C == 1) {
                this.g(n2);
                this.z = 1;
            }
        } else {
            this.A = 0;
            y = -1984;
            if (n2 == 14) {
                if (this.g > 0) {
                    --this.g;
                    this.f(0);
                    this.B = 10;
                    return false;
                }
            } else if (n2 == 15) {
                if (this.g < this.s.length()) {
                    ++this.g;
                    this.f(0);
                    this.B = 10;
                    return false;
                }
            } else {
                if (n2 == 19) {
                    this.m();
                    return false;
                }
                y = n2;
            }
        }
        return true;
    }

    private void n() {
        this.M = dx.a() / 100L;
        if (this.J == -1) {
            int n2 = this.g;
            while (n2 > 0) {
                char c2 = this.s.charAt(n2 - 1);
                int n3 = 0;
                while (n3 < N.length()) {
                    char c3 = N.charAt(n3);
                    if (c2 == c3) {
                        this.K = n3;
                        this.L = 0;
                        this.J = n2 - 1;
                        return;
                    }
                    ++n3;
                }
                --n2;
            }
            this.J = -1;
            return;
        }
        ++this.L;
        if (this.L >= 6) {
            this.L = 0;
        }
        String string = this.s.substring(0, this.J);
        String string2 = this.s.substring(this.J + 1);
        String string3 = N.substring(this.K + this.L, this.K + this.L + 1);
        this.s = String.valueOf(string) + string3 + string2;
    }

    public final void b(bx bx2) {
        int n2;
        fj fj2 = this;
        boolean bl2 = fj2.e;
        o o2 = o.i;
        int n3 = 0;
        if (this.C == 2) {
            this.u = this.t;
            n3 = 3;
        } else {
            this.u = this.s;
        }
        int n4 = 0;
        bx2.a(12621920);
        ++this.O;
        if (bl2 && (n2 = this.u.length()) > 0 && this.g > 0) {
            n4 = o.i.a(this.u.substring(0, this.g));
        }
        cg.a(bx2, this.a, this.b, this.c, this.d + 2, bl2);
        if (this.u.length() == 0) {
            n3 = 0;
            this.u = this.H;
            o2 = o.j;
        }
        o2.a(bx2, this.u, this.a + 4, this.b + this.d / 2 - 5 + n3, 0, true);
        if (bl2 && this.O % 16 > 12) {
            bx2.a(0);
            bx2.c(this.a + 3 + n4, this.b + this.d / 2 - 7, 1, 14);
        }
    }

    public final void a(bx bx2) {
        int n2;
        fj fj2 = this;
        boolean bl2 = fj2.e;
        o o2 = o.i;
        int n3 = 0;
        if (this.C == 2) {
            this.u = this.t;
            n3 = 3;
        } else {
            this.u = this.s;
        }
        int n4 = 0;
        bx2.a(12621920);
        ++this.O;
        if (bl2 && (n2 = this.u.length()) > 0 && this.g > 0) {
            n4 = o.i.a(this.u.substring(0, this.g));
        }
        cg.a(bx2, this.a, this.b, this.c, this.d + 2, bl2);
        bx2.d(this.a + 2, this.b + 2, this.c - 4, this.d - 3);
        n2 = bx2.a();
        int n5 = bx2.b();
        bx2.a(-this.I, 0);
        if (this.u.length() == 0) {
            n3 = 0;
            this.u = this.H;
            o2 = o.j;
        }
        o2.a(bx2, this.u, this.a + 4, this.b + this.d / 2 - 5 + n3, 0, true);
        if (bl2 && this.O % 16 > 12) {
            bx2.a(0);
            bx2.c(this.a + 3 + n4, this.b + this.d / 2 - 7, 1, 14);
        }
        bx2.d(0, 0, fu.X, fu.Y);
        fu.a(bx2);
        bx2.a(n2, n5);
    }

    public final boolean f() {
        return this.e;
    }

    private void o() {
        if (this.C == 2) {
            this.t = "";
            int n2 = 0;
            while (n2 < this.s.length()) {
                this.t = String.valueOf(this.t) + "*";
                ++n2;
            }
            if (this.z > 0 && this.g > 0) {
                this.t = String.valueOf(this.t.substring(0, this.g - 1)) + this.s.charAt(this.g - 1) + this.t.substring(this.g, this.t.length());
            }
        }
    }

    public final void g() {
        if (fu.T && fu.c(0, 0, fu.X, fu.Y - fu.ab / 2)) {
            if (fu.c(this.a, this.b - 6, this.c - this.l, this.d + 12)) {
                if (!this.e) {
                    this.e = true;
                    if (!k) {
                        k = true;
                        fu.T = false;
                        this.p();
                        return;
                    }
                } else if (!k) {
                    k = true;
                    fu.T = false;
                    this.p();
                    return;
                }
            } else if (this.f) {
                this.e = false;
            }
        }
    }

    public final void a() {
        block15: {
            block14: {
                if (!this.e) break block14;
                String string = this.C == 2 ? this.t : this.s;
                this.I = -this.c / 2 + this.g * 5 + 4;
                int n2 = o.i.a(string) - this.c + 8;
                if (this.I > n2) {
                    this.I = n2;
                }
                if (this.I >= 0) break block15;
            }
            this.I = 0;
        }
        ++this.v;
        if (this.z > 0) {
            --this.z;
            if (this.z == 0 || D > 2) {
                this.A = 0;
                if (this.e && D == 1 && y != E) {
                    D = 0;
                }
                y = -1984;
                this.o();
            }
        }
        if (this.B > 0) {
            --this.B;
        }
        if (this.J != -1 && dx.a() / 100L - this.M > 5L) {
            this.J = -1;
        }
        if (this.e) {
            if (fu.al[4]) {
                --this.g;
                if (this.g < 0) {
                    this.g = 0;
                }
                this.f(-1);
                fu.al[4] = false;
                return;
            }
            if (fu.al[6]) {
                ++this.g;
                fj fj2 = this;
                if (this.g > fj2.s.length()) {
                    fj2 = this;
                    this.g = fj2.s.length();
                }
                this.f(1);
                fu.al[6] = false;
            }
        }
    }

    public final void h() {
        if (!this.e) {
            this.e = true;
            if (!k) {
                k = true;
                fu.T = false;
                this.p();
                return;
            }
        } else if (!k) {
            k = true;
            fu.T = false;
            this.p();
            return;
        }
    }

    public final void i() {
        this.e = true;
        k = true;
        fu.T = false;
        this.p();
    }

    public final String j() {
        return this.s;
    }

    public final void b(String string) {
        if (string == null) {
            return;
        }
        y = -1984;
        this.z = 0;
        this.A = 0;
        this.s = string;
        this.u = string;
        this.o();
        this.g = string.length();
        this.f(0);
    }

    public final void c(int n2) {
        this.w = n2;
    }

    public final void d(int n2) {
        this.C = n2;
    }

    private void p() {
        Object object;
        TextBox textBox = new TextBox(this.j, this.G, 200, 0);
        textBox.addCommand(new Command("OK", 4, 0));
        textBox.addCommand(new Command("Cancel", 3, 0));
        textBox.setCommandListener((CommandListener)new g(this, textBox));
        try {
            if (this.C == 2) {
                textBox.setConstraints(65536);
            } else if (this.C == 1) {
                textBox.setConstraints(2);
            } else {
                textBox.setConstraints(0);
            }
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
        }
        object = this;
        textBox.setString(((fj)object).s);
        textBox.setMaxSize(this.w);
        Display.getDisplay((MIDlet)TemMidlet.b).setCurrent((Displayable)textBox);
    }
}

