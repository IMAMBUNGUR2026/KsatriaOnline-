/*
 * Decompiled with CFR 0.152.
 */
public final class eo {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g = 0;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public int q;
    public int r;
    public et s;
    public String t;
    public boolean u = false;
    public boolean v = false;
    public static ce[] w;

    public eo() {
    }

    public eo(int n2, int n3) {
        this.a = n2;
        this.b = n3;
    }

    public final void a() {
        ++this.n;
        this.a += this.i;
        this.b += this.j;
    }

    public final void a(bx bx2) {
        if (!this.u) {
            int n2 = 0;
            if (this.v && this.n >= this.r) {
                n2 = 1;
            }
            w[this.g].b(this.p / 2 + n2, this.a, this.b, this.m, 3, bx2);
        }
    }

    public final void b() {
        boolean bl2 = true;
        if (this.g == 0 && cn.m.c() < 10) {
            bl2 = false;
        }
        if (!bl2) {
            return;
        }
        ++this.n;
        if (this.q > 1) {
            ++this.p;
            if (this.p / 2 >= this.q) {
                this.p = 0;
            }
        }
        if (this.n >= this.o) {
            this.u = true;
        }
    }
}

