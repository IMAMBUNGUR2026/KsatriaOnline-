/*
 * Decompiled with CFR 0.152.
 */
public final class br
extends et {
    public static br a = new br();
    public static br b = new br();

    public final void a() {
        int n2 = this.c() - 1;
        while (n2 >= 0) {
            dy dy2 = (dy)this.a(n2);
            if (dy2 != null) {
                dy2.a();
                if (dy2.x) {
                    dy2.d();
                    this.b(n2);
                }
            }
            --n2;
        }
    }

    public final void a(bx bx2) {
        int n2 = 0;
        while (n2 < this.c()) {
            dy dy2 = (dy)this.a(n2);
            if (dy2 != null && !dy2.x) {
                dy2.a(bx2);
            }
            ++n2;
        }
    }

    public final void b() {
        int n2 = this.c() - 1;
        while (n2 >= 0) {
            dy dy2 = (dy)this.a(n2);
            if (dy2 != null) {
                dy2.x = true;
                dy2.d();
                this.b(n2);
            }
            --n2;
        }
    }

    public static void a(dy dy2) {
        b.a(dy2);
    }

    public static void b(dy dy2) {
        a.a(dy2);
    }
}

