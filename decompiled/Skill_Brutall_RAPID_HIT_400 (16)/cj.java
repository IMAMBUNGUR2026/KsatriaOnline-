/*
 * Decompiled with CFR 0.152.
 */
public final class cj
extends cg {
    private int f = fu.Z;
    private int g = fu.aa;
    private int h;
    public int a;
    private int i;
    private int j;
    public int b = 0;
    public String[] c;
    public String d;
    public static aq[] e = new aq[2];
    private boolean k = true;
    private int[] l = new int[]{-13427660, -16788};

    public final void a(String string, boolean bl2) {
        this.k = bl2;
        string = string.trim();
        this.i = o.i.a(string);
        if (this.i > 100) {
            this.i = 100;
        } else if (this.i < 20) {
            this.i = 20;
        }
        this.h = 8;
        this.d = string;
        this.c = o.i.a(string, this.i);
        this.a = this.c.length * fu.ac;
        if (this.c.length <= 2) {
            this.j = 80;
            return;
        }
        this.j = 140;
    }

    public final void a(bx bx2) {
        if (this.h > 0) {
            this.h -= 2;
        }
        try {
            int n2 = this.g - this.a + this.h;
            int n3 = this.f - this.i / 2;
            bx2.a(this.l[0]);
            bx2.c(n3 - 3, n2, this.i + 6, this.a);
            bx2.c(n3, n2 - 3, this.i, this.a + 6);
            bx2.a(this.l[1]);
            bx2.c(n3, n2 - 2, this.i, this.a + 4);
            bx2.c(n3 - 2, n2, this.i + 4, this.a);
            bx2.a(e[0], 0, 0, 3, 3, 0, n3 - 3, n2 - 3, 0);
            bx2.a(e[0], 0, 3, 3, 3, 0, n3 + this.i, n2 - 3, 0);
            bx2.a(e[0], 0, 9, 3, 3, 0, n3 - 3, n2 + this.a, 0);
            bx2.a(e[0], 0, 6, 3, 3, 0, n3 + this.i, n2 + this.a, 0);
            if (this.b == 1) {
                bx2.a(e[1], 0, 0, 7, 7, 3, n3 + this.i / 2 - 3, n2 - 9, 0);
            } else {
                bx2.a(e[1], n3 + this.i / 2 - 3, n2 + this.a + 2, 0);
            }
            if (this.c != null) {
                int n4 = 0;
                while (n4 < this.c.length) {
                    o.i.a(bx2, this.c[n4], n3 + this.i / 2, n2 + 1 + n4 * fu.ac, 2, false);
                    ++n4;
                }
                return;
            }
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
        }
    }

    public final void d(int n2, int n3) {
        this.f = n2;
        this.g = n3;
    }

    public final boolean b() {
        --this.j;
        return this.j <= 0 && this.k;
    }
}

