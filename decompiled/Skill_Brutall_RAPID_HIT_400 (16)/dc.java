/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;

public final class dc
extends p {
    private int a;
    private int b;
    private int g;
    private int h;
    private int i;
    private int j;
    private e k;
    private et l = new et("List_Ip_Server_Screen vecchoice");

    public dc() {
        u.a = TemMidlet.c(fu.P);
        u.a(u.a, false);
        this.j = fu.ab;
        this.g = fu.X - 20;
        if (this.g > 180) {
            this.g = 180;
        }
        this.h = dx.b.length * this.j;
        int n2 = 0;
        if (this.h > fu.Y / 5 << 2) {
            n2 = this.h - (fu.Y / 5 << 2);
            this.h = fu.Y / 5 << 2;
        }
        this.a = fu.Z - this.g / 2;
        this.b = fu.aa - this.h / 2 + this.j / 2;
        this.l.d();
        int n3 = 0;
        while (n3 < dx.b.length) {
            this.l.a(new bt(dx.b[n3][0], 0, n3, (cg)this));
            ++n3;
        }
        if (fu.B) {
            this.i = -1;
        }
        this.k = new e(this.a, this.b, this.g, this.h, this.j, dx.b.length, n2, this.i, this.l);
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (l.a().c) {
                    l.a().c();
                }
                fu.I = (byte)n3;
                fu.b.c();
                boolean bl2 = fu.E;
                fu.E = fu.N[fu.I] == 0;
                if (fu.E != bl2) {
                    u.b();
                    fu.a(df.gl);
                }
                bs.b = fu.E;
                if (f.a) {
                    bs.b = false;
                    new t();
                    u.b();
                }
                if (cd.a) {
                    bs.b = false;
                    if (fu.I == 0) {
                        new eg();
                    } else if (fu.I == 1) {
                        new as();
                    }
                    u.b();
                }
                fu.b.a(fu.I);
            }
        }
    }

    public final void a(bx bx2) {
        Object object;
        gc.a(bx2);
        if (cf.X == 0) {
            bx2.a(cg.aB, 0, 0, 0);
        } else if (cf.X == 1) {
            cf.j(bx2);
        }
        cg.a(bx2, this.a, this.b - this.j, this.g, this.h + this.j, df.fF);
        bx2.d(this.a, this.b, this.g, this.h);
        bx2.a(0, -this.k.b);
        if (this.i > -1) {
            object = bx2;
            dc dc2 = this;
            ((bx)object).a(-3689060);
            ((bx)object).c(dc2.a + 5, dc2.b + dc2.i * dc2.j + dc2.j / 2 - 11, dc2.g - 10, 22);
        }
        int n2 = 0;
        while (n2 < this.l.c()) {
            object = (bt)this.l.a(n2);
            o.f.a(bx2, ((bt)object).a, this.a + this.g / 2, this.b + this.j / 2 + n2 * this.j - 6, 2, true);
            if (n2 < this.l.c() - 1) {
                bx2.a(cg.aL[4]);
                bx2.c(this.a + 8, this.b + (n2 + 1) * this.j - 1, this.g - 16, 1);
            }
            ++n2;
        }
    }

    public final void a() {
        this.k.a();
        this.i = this.k.a;
        if (this.i >= this.l.c()) {
            this.i = -1;
            this.k.a = -1;
        }
        gc.b();
    }
}

