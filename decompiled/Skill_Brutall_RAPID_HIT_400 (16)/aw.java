/*
 * Decompiled with CFR 0.152.
 */
public final class aw {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    private int g;
    private int h;
    private int i;
    private int j;

    public final void a(int n2, int n3, int n4, int n5) {
        this.e = n2;
        this.f = n3;
        if (this.f < 0) {
            this.f = 0;
        }
        if (this.e < 0) {
            this.e = 0;
        }
        if (n4 > n2) {
            n4 = n2;
        }
        if (n4 < 0) {
            n4 = 0;
        }
        if (n5 > n3) {
            n5 = n3;
        }
        if (n5 < 0) {
            n5 = 0;
        }
        this.a = n4;
        this.b = n5;
        this.c = n4;
        this.d = n5;
    }

    public final void a(int n2, int n3) {
        this.c = n2;
        this.d = n3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void a() {
        if (cn.g.dQ) {
            if (fu.q.d != 19) return;
            if (this.b == 0) return;
            this.d = 0;
        }
        if (this.a != this.c) {
            this.g = this.c - this.a << 1;
            this.h += this.g;
            this.a += this.h >> 4;
            this.h &= 0xF;
            if (this.a < 0) {
                this.a = 0;
            }
            if (this.a > this.e) {
                this.a = this.e;
            }
        }
        if (this.b == this.d) return;
        this.i = this.d - this.b << 1;
        this.j += this.i;
        this.b += this.j >> 4;
        this.j &= 0xF;
        if (this.b < 0) {
            this.b = 0;
        }
        if (this.b <= this.f) return;
        this.b = this.f;
    }

    public final void b() {
        if (this.a != this.c) {
            this.g = this.c - this.a << 1;
            this.h += this.g;
            this.a += this.h >> 4;
            this.h &= 0xF;
        }
        if (this.b != this.d) {
            this.i = this.d - this.b << 1;
            this.j += this.i;
            this.b += this.j >> 4;
            this.j &= 0xF;
            if (this.b < 0) {
                this.b = 0;
            }
            if (this.b > this.f) {
                this.b = this.f;
            }
        }
    }
}

