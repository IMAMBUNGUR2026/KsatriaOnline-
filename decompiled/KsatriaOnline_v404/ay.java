/*
 * Decompiled with CFR 0.152.
 */
public class ay
extends au {
    public int a;
    public int b;
    public short c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int l;
    public int m;
    public int n;
    bi o;
    bi p;
    public az q = new az();
    byte r;
    private fd s;

    public void a(int n2) {
        this.q.a(n2);
    }

    public void a(int n2, int n3) {
        this.m = n2;
        this.n = n3;
    }

    public void a(int n2, int n3, int n4, int n5, short s2, bi bi2, bi bi3) {
        this.q.a(n2, n3, n4, bi2.aD(), bi3);
        this.b = n2;
        this.o = bi2;
        this.c = s2;
        if (n2 == 20) {
            n2 = 2;
        }
        this.d = n5;
        this.m = -1;
        this.n = -1;
        this.a = n5;
        this.k = false;
        this.s = new fd(s2);
        this.p = bi3;
    }

    public void b() {
        this.q.a();
        this.j = this.q.e;
        this.l = this.q.f;
        if (this.m != -1) {
            z z2 = new z(57, this.m, this.j, this.l);
            fb.a(z2);
        }
        if (this.q.n) {
            this.a();
        }
    }

    public void a() {
        if (this.n != -1) {
            if (this.a < 0) {
                cx.a("" + this.a, this.p.bg, this.p.bh - this.p.bm, 2, this.p.cP);
            }
            if (this.a > 0) {
                cx.a("+" + this.a, this.p.bg, this.p.bh - this.p.bm, 0, this.p.cP);
            }
            cx.a(57, this.n, this.j, this.l);
        }
        this.k = true;
    }

    public void a(n n2) {
        if (this.s != null) {
            this.s.c(this.r, this.j, this.l, this.q.m, 3, n2);
        }
    }

    public void c(int n2) {
        this.f = n2;
    }
}

