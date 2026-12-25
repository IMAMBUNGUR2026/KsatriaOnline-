/*
 * Decompiled with CFR 0.152.
 */
public class v
extends ae {
    public static final int[] a = new int[]{0, 0, 0, 7, 6, 6, 6, 2, 2, 3, 3, 4, 5, 5, 5, 1};
    public static final byte[] b = new byte[]{0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0, 1, 2, 1, 0};
    public static final int[] c = new int[]{0, 15, 37, 52, 75, 105, 127, 142, 165, 195, 217, 232, 255, 285, 307, 322, 345, 370};
    int d;
    int e;
    int f;
    int g;
    int h;
    int i;
    bi j;
    ao k;
    int l;
    short m;

    v(int n2, int n3, bi bi2, int n4, int n5, int n6) {
        this.cW = n2;
        this.cX = n3;
        this.j = bi2;
        this.g = bi2.bg;
        this.h = bi2.bh;
        this.a();
        this.m = (short)500;
        if (b[this.i] == 0) {
            this.k = new ao(n4, this.l);
        } else if (b[this.i] == 1) {
            this.k = new ao(n5, this.l);
        } else if (b[this.i] == 2) {
            this.k = new ao(n6, this.l);
        }
    }

    v(int n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        this.cW = n2;
        this.cX = n3;
        this.g = n4;
        this.h = n5;
        this.g = this.j.bg;
        this.h = this.j.bh;
        this.a();
        this.m = (short)50;
        if (b[this.i] == 0) {
            this.k = new ao(n6, this.l);
        } else if (b[this.i] == 1) {
            this.k = new ao(n7, this.l);
        } else if (b[this.i] == 2) {
            this.k = new ao(n8, this.l);
        }
    }

    public void a() {
        this.d = this.g - this.cW;
        this.e = this.h - 0 - this.cX;
        this.f = ez.a(this.d, this.e);
        this.df = 1 * ez.b(this.f) >> 10;
        this.dg = 1 * ez.a(this.f) >> 10;
        this.i = v.a(ez.a(this.d, -this.e));
        this.l = a[this.i];
    }

    public static int a(int n2) {
        for (int i2 = 0; i2 < c.length - 1; ++i2) {
            if (n2 < c[i2] || n2 > c[i2 + 1]) continue;
            if (i2 >= 16) {
                return 0;
            }
            return i2;
        }
        return 0;
    }

    public void a(n n2) {
        this.k.a(n2, this.cW, this.cX);
        this.k.c(n2, this.cW, this.cX);
    }

    public void d() {
        if (this.k != null) {
            this.k.e();
        }
        this.cW += this.df;
        this.cX += this.dg;
        this.m = (short)(this.m - 1);
        if (this.m < 0) {
            this.ds = true;
        }
    }
}

