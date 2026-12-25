/*
 * Decompiled with CFR 0.152.
 */
public final class ei {
    private boolean c = false;
    public String[] a;
    private int d;
    private int e;
    private int f;
    public int b;
    private int g;
    private int h;
    private o i;

    public final void a(String string, int n2, int n3, int n4, int n5, o o2) {
        this.i = o2;
        this.d = n3;
        this.e = n4;
        this.g = n5;
        if (this.g > fu.X - 10) {
            this.g = fu.X - 10;
        }
        this.a = o2.a(string, this.g);
        this.h = this.d;
        this.c = true;
        this.f = 0;
        this.b = 0;
    }

    public final boolean a() {
        if (this.b < this.a.length) {
            this.b = this.a.length;
            this.f = 0;
            return false;
        }
        this.b = 0;
        this.f = 0;
        return true;
    }

    public final void b() {
        if (this.c && this.b < this.a.length) {
            this.f += 2;
            if (this.f >= this.a[this.b].length()) {
                this.f = 0;
                ++this.b;
            }
        }
    }

    public final void a(bx bx2) {
        int n2 = 0;
        n2 = this.e;
        int n3 = 0;
        while (n3 < this.b) {
            this.i.a(bx2, this.a[n3], this.h, n2 + n3 * fu.ac, 0, false);
            ++n3;
        }
        if (this.b < this.a.length) {
            this.i.a(bx2, this.a[this.b].substring(0, this.f), this.h, n2 + this.b * fu.ac, 0, false);
        }
    }

    public final void a(bx bx2, int n2) {
        int n3 = 0;
        n3 = this.e;
        if (n2 == 2) {
            n2 = 0;
            while (n2 < this.b) {
                this.i.a(bx2, this.a[n2], this.h + this.g / 2, n3 + n2 * fu.ac, 2, false);
                ++n2;
            }
            if (this.b < this.a.length) {
                this.i.a(bx2, this.a[this.b].substring(0, this.f), this.h + this.g / 2, n3 + this.b * fu.ac, 2, false);
                return;
            }
        } else {
            n2 = 0;
            while (n2 < this.b) {
                this.i.a(bx2, this.a[n2], this.h, n3 + n2 * fu.ac, 0, false);
                ++n2;
            }
            if (this.b < this.a.length) {
                this.i.a(bx2, this.a[this.b].substring(0, this.f), this.h, n3 + this.b * fu.ac, 0, false);
            }
        }
    }
}

