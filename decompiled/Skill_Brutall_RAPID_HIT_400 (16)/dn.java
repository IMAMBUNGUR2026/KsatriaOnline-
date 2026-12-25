/*
 * Decompiled with CFR 0.152.
 */
public final class dn {
    private short b;
    private String c;
    private long d;
    private long e;
    public boolean a;
    private int f;
    private int g;

    public dn(int n2, String string, int n3, int n4) {
        this.b = (short)n2;
        this.c = string;
        this.f = n3;
        this.g = n4;
        this.d = dx.a();
        this.e = dx.a();
    }

    public final void a(bx bx2) {
        bx2.a(cg.aj, this.f, this.g + fu.ac / 2, 3);
        o.f.a(bx2, String.valueOf(this.c) + " : " + cs.a(this.b), this.f, this.g, 2, false);
    }

    public final void a() {
        this.d = dx.a();
        if (this.d - this.e >= 1000L) {
            this.e = dx.a();
            this.b = (short)(this.b - 1);
        }
        if (this.b <= 0) {
            this.a = true;
        }
    }
}

