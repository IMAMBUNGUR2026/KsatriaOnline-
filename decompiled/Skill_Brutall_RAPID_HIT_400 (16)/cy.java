/*
 * Decompiled with CFR 0.152.
 */
public final class cy {
    private long b;
    private int c;
    public boolean a;
    private String d = "";
    private int e;
    private int f;

    public cy(long l2, String string) {
        this.d = string;
        this.b = l2;
        this.c = 60;
        this.e = (int)(this.b - dx.a());
    }

    public final void a(bx bx2, int n2, int n3) {
        int n4 = 0;
        long l2 = this.b - dx.a();
        n4 = (int)(60L - l2 * (long)this.c / (long)this.e);
        bx2.a(cg.ay, 0, 0, 62, 9, 0, n2, n3, 0);
        bx2.a(cg.ah, 0, 7, n4, 7, 0, n2 + 1, n3 + 1, 0);
        o.i.a(bx2, this.d, n2 + this.c / 2 + 1, n3 - 10 + 1 - 3, 2, false);
        o.j.a(bx2, this.d, n2 + this.c / 2, n3 - 10 - 3, 2, false);
        o.f.a(bx2, this.f + "%", n2 + this.c / 2, n3 - 1, 2, false);
    }

    public final void a() {
        long l2 = this.b - dx.a();
        this.f = (int)(100L - l2 * 100L / (long)this.e);
        if (this.b - dx.a() <= 0L) {
            this.a = true;
        }
    }
}

