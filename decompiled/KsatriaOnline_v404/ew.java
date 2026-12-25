/*
 * Decompiled with CFR 0.152.
 */
public class ew {
    public byte x;
    public static final byte y = 0;
    public static final byte z = 1;
    public static final byte A = 2;
    public static final byte B = 3;
    public static final byte C = 4;
    public short D;
    public short E;
    public int F;
    public int G;
    public int H;
    public int I;
    public int J;
    public int K;
    public short L;
    public int[][] M;
    p N;

    public ew() {
    }

    public void b(byte[] byArray) {
    }

    public ew(short s2, short s3, int n2, int n3, int[][] nArray) {
        this.D = s2;
        this.E = s3;
        this.F = n2;
        this.G = n3;
        this.M = nArray;
    }

    public void b(n n2) {
    }

    public void d() {
    }

    public boolean g() {
        if (this.K == 0 || this.J == 0) {
            fi fi2 = ca.b(this.D);
            if (fi2.a != null) {
                this.J = p.a(fi2.a.a);
                this.K = p.b(fi2.a.a);
            }
        }
        return this.H + this.F + this.J >= de.aW.b && this.H + this.F - this.J <= de.aW.b + eq.ae && this.I + this.G + this.K >= de.aW.c && this.I + this.G - this.K <= de.aW.c + eq.af;
    }
}

