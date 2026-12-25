/*
 * Decompiled with CFR 0.152.
 */
public final class d
extends cg {
    public fj a = new fj();
    private static d c;
    public static boolean b;

    static {
        b = false;
    }

    public static d b() {
        if (c == null) {
            c = new d();
            return c;
        }
        return c;
    }

    public final void c() {
        if (b = !b) {
            this.a.i();
        }
    }

    public final void b(int n2, int n3) {
        switch (n2) {
            case 0: {
                this.a.b("");
                b = false;
                if (fu.B) break;
                this.a.a(true);
                return;
            }
            case 1: {
                if (this.a.j().length() > 0) {
                    cn.g.cE = this.a.j();
                    q.a().a(this.a.j());
                    this.a.b("");
                }
                if (!fu.B) break;
                b = false;
            }
        }
    }

    protected d() {
        this.a.f = false;
        this.a.a(true);
        d d2 = this;
        this.a.b = fu.Y - bt.k - d2.a.d - 5;
        d2.a.c = fu.X - 10;
        this.a.a = (fu.X - this.a.c) / 2;
        this.a.c(70);
        this.a.a(df.av);
        if (!fu.B) {
            this.Y = new bt(df.aa, 0);
            this.aa = new bt(df.av, 1);
            this.Z = this.a.b();
        }
    }

    public final void a(int n2) {
        this.a.b(n2);
    }

    public final void d() {
        this.a.a();
        super.d();
    }

    public final void a(bx bx2) {
        super.a(bx2);
        this.a.a(bx2);
    }

    public final void e() {
        this.a.g();
        super.e();
    }
}

