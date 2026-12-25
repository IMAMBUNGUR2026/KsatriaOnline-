/*
 * Decompiled with CFR 0.152.
 */
public class ai
extends au {
    public static final int[] a = new int[]{0, 15, 37, 52, 75, 105, 127, 142, 165, 195, 217, 232, 255, 285, 307, 322, 345, 370};
    public int b;
    public int c;
    public int d = -1;
    private bi l;
    private int[] m;
    private int[] n;
    int e;
    int f;
    int g;
    private fd o;
    public static final byte[][] h = new byte[][]{new byte[0], new byte[0]};
    public static final int[] i = new int[]{0, 0, 0, 7, 6, 6, 6, 2, 2, 3, 3, 4, 5, 5, 5, 1};
    public static final byte[] j = new byte[]{0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0};
    private short p;

    public ai(int n2) {
    }

    public ai() {
    }

    public void a(int n2) {
    }

    public void a() {
        this.k = true;
    }

    public void a(n n2) {
        if (this.o != null) {
            this.o.c(this.e, this.m[this.g], this.n[this.g], this.f, 3, n2);
        }
    }

    public void a(int n2, int n3, int n4, int n5, short s2, bi bi2, bi bi3) {
    }

    public void a(int n2, int n3, int n4, int n5, short s2, bi bi2, bi bi3, int n6) {
        int n7;
        this.c = n6;
        this.c = s2;
        this.l = bi3;
        this.b = n5;
        int n8 = 0;
        int n9 = 0;
        n8 = bi3.bg - n3;
        n9 = bi3.bh + bi3.aB() - n4;
        if (n2 == 7) {
            n8 = bi3.bg + 10 - n3;
            n9 = bi3.bh + bi3.aB() - n4;
        } else if (n2 == 8) {
            n8 = bi3.bg - 10 - n3;
            n9 = bi3.bh - 10 + bi3.aB() - n4;
        }
        int n10 = (Math.abs(n8) + Math.abs(n9)) / 20;
        if (n10 < 2) {
            n10 = 2;
        }
        this.m = new int[n10];
        this.n = new int[n10];
        for (n7 = 1; n7 < n10; ++n7) {
            this.m[n7] = n3 + n7 * n8 / n10;
            this.n[n7] = n4 + n7 * n9 / n10;
        }
        n7 = ai.b(ez.a(n8, -n9));
        this.e = j[n7];
        this.f = i[n7];
    }

    public static int b(int n2) {
        for (int i2 = 0; i2 < a.length - 1; ++i2) {
            if (n2 < a[i2] || n2 > a[i2 + 1]) continue;
            if (i2 >= 16) {
                return 0;
            }
            return i2;
        }
        return 0;
    }

    public void b() {
        ++this.g;
        if (this.g >= this.m.length) {
            this.g = this.m.length;
        }
        if (this.g == this.m.length) {
            this.a();
            return;
        }
    }

    public void c(int n2) {
    }
}

