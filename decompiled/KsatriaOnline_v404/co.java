/*
 * Decompiled with CFR 0.152.
 */
public class co {
    short a;
    String b;
    private long f;
    private long g;
    public boolean c;
    int d;
    int e;

    public co(int n2, String string, int n3, int n4) {
        this.a = (short)n2;
        this.b = string;
        this.d = n3;
        this.e = n4;
        this.f = s.a();
        this.g = s.a();
    }

    public void a(n n2) {
        n2.a(ey.hd, this.d, this.e + eq.aj / 2, 3, false);
        m.s.a(n2, this.b + " : " + gd.b(this.a), this.d, this.e, 2, false);
    }

    public void a() {
        this.f = s.a();
        if (this.f - this.g >= 1000L) {
            this.g = s.a();
            this.a = (short)(this.a - 1);
        }
        if (this.a <= 0) {
            this.c = true;
        }
    }
}

