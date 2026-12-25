/*
 * Decompiled with CFR 0.152.
 */
public class do
extends ey {
    public j a = new j();
    public static do b;
    public static boolean c;

    public static do a() {
        return b == null ? (b = new do()) : b;
    }

    public void b() {
        boolean bl2 = c = !c;
        if (c) {
            this.a.k();
        }
    }

    public void b(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.a.b("");
                c = false;
                if (eq.I) break;
                this.a.a(true);
                break;
            }
            case 1: {
                this.f();
            }
        }
    }

    protected do() {
        this.a.l = false;
        this.a.a(true);
        this.c();
        this.a.d = (eq.ae - this.a.f) / 2;
        this.a.e(70);
        this.a.a(fq.aE);
        if (!eq.I) {
            this.gS = new en(fq.ac, 0);
            this.gU = new en(fq.aE, 1);
            this.gT = this.a.a();
        }
    }

    public void c() {
        this.a.e = eq.af - en.x - this.a.h - 5;
        this.a.f = eq.ae - j.X * 2 - 10;
    }

    public void a(int n2) {
        this.a.d(n2);
    }

    public void a_() {
        this.a.h();
        super.a_();
    }

    public void b(n n2) {
        super.b(n2);
        if (!s.j) {
            this.a.b(n2);
        }
    }

    public void b_() {
        this.a.g();
        super.b_();
    }

    public void f() {
        if (this.a.l().length() > 0) {
            cx.g.da = this.a.l();
            gq.a().b(this.a.l());
            this.a.b("");
        }
        if (eq.I) {
            c = false;
        }
    }

    static {
        c = false;
    }
}

