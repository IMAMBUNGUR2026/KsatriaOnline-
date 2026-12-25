/*
 * Decompiled with CFR 0.152.
 */
public class z {
    public byte c;
    public short d;
    public short e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public short l;
    public int[][] m;

    public z() {
    }

    public z(short s2, short s3, int n2, int n3, int[][] nArray) {
        this.d = s2;
        this.e = s3;
        this.f = n2;
        this.g = n3;
        this.m = nArray;
    }

    public void a(bx bx2) {
    }

    public void a() {
    }

    public final boolean b() {
        if (this.k == 0 || this.j == 0) {
            fe fe2 = bk.b(this.d);
            if (fe2.a != null) {
                this.j = aq.a(fe2.a.a);
                this.k = aq.b(fe2.a.a);
            }
        }
        return this.h + this.f + this.j >= p.d.a && this.h + this.f - this.j <= p.d.a + fu.X && this.i + this.g + this.k >= p.d.b && this.i + this.g - this.k <= p.d.b + fu.Y;
    }
}

