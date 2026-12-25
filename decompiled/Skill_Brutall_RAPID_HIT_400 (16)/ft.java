/*
 * Decompiled with CFR 0.152.
 */
public final class ft {
    private byte a;
    private int b;
    private int c;
    private static aq[] d = null;
    private int e = 0;

    public ft() {
    }

    public ft(int n2, int n3, int n4) {
        this.b = n3;
        this.c = n4;
        this.a = (byte)n2;
        if (d == null) {
            d = new aq[9];
            int n5 = 0;
            while (n5 < d.length) {
                ft.d[n5] = aq.a("/tilethac" + n5 + ".png");
                ++n5;
            }
        }
    }

    public final void a(bx bx2) {
        if (d != null && this.a < d.length && d[this.a] != null) {
            bx2.a(d[this.a], 0, this.e * 24, 24, 24, 0, this.b, this.c, 0);
        }
    }

    public final void a() {
        if (fu.aj % 4 == 0) {
            this.e = (this.e + 1) % 4;
        }
    }
}

