/*
 * Decompiled with CFR 0.152.
 */
public final class do
extends p {
    private String[] a;
    private int b;
    private int g;
    private int h = 0;
    private int i;
    private ei j = new ei();
    private static int[] k = null;
    private bt l;

    public static void b() {
        if (!fu.E && !f.a) {
            k = new int[3];
            return;
        }
        k = new int[2];
    }

    public final void g() {
        do do_ = cg2;
        if (do_.l == null) {
            do_.l = new bt(df.ab, -1, do_);
            do_.l.a = df.ab;
            do_.l.a(fu.Z, fu.Y - bt.k, null, do_.l.a);
            do_.aa = do_.l;
        }
        if (cg2.h >= k.length) {
            fu.c.c();
            fu.ae = fu.aa;
            cg2.h = 0;
            if (ex.a != null) {
                int n2 = 0;
                while (n2 < ex.a.c()) {
                    cg cg2 = (ex)ex.a.a(n2);
                    ((ex)cg2).b();
                    cn.g.cG = 1;
                    ++n2;
                }
            }
            return;
        }
        int n3 = 220;
        if (220 > fu.X) {
            n3 = fu.X - 10;
        }
        if (k[cg2.h] == 0) {
            cg2.a = o.f.a(df.gr[cg2.h], n3);
            cg2.b = 180 + cg2.a.length * fu.ac;
            cg2.i = 1;
            if (cg2.a.length < 4) {
                cg2.i = 2;
            }
        } else {
            cg2.j.a(df.gr[cg2.h], 0, fu.Z - n3 / 2, fu.aa, 220, o.f);
        }
        ++cg2.h;
    }

    public final void a(bx bx2) {
        bx2.a(0);
        bx2.c(0, 0, fu.X, fu.Y);
        bx2.d(0, fu.aa - 90, fu.X, 180);
        if (this.a != null) {
            int n2 = 0;
            while (n2 < this.a.length) {
                o.f.a(bx2, this.a[n2], fu.Z, fu.aa + 80 + n2 * fu.ac - this.g, 2, true);
                ++n2;
            }
        } else if (this.j.a != null) {
            this.j.a(bx2);
            fu.a(bx2);
            cg.a(bx2, df.ab, fu.Z, fu.Y - fu.ab / 2 - 4, 2);
        }
        super.a(bx2);
    }

    public final void a() {
        if (this.a != null) {
            this.g += this.i;
            if (this.g > this.b) {
                this.a = null;
                this.g();
                this.g = 0;
                return;
            }
        } else if (this.j.a != null) {
            this.j.b();
        }
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case -1: {
                this.h = k.length;
                this.g();
            }
        }
    }

    public final void d() {
        if (fu.al[5]) {
            this.h = k.length;
            this.g();
            fu.c(5);
        }
        if (this.j.a != null) {
            if (fu.am[5] && this.j.a()) {
                this.j.a = null;
                this.g();
                fu.d(5);
            }
            super.d();
        }
    }
}

