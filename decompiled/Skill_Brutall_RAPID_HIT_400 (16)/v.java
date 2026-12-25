/*
 * Decompiled with CFR 0.152.
 */
public final class v
extends z {
    public static boolean a = false;
    public static ce[] b;
    private static int[] n;
    private static int[] o;

    static {
        n = new int[]{420, 376, 290, 310};
        o = new int[]{188, 447, 426, 105};
    }

    public v(short s2, short s3, int n2, int n3, int[][] nArray) {
        super(s2, s3, n2, n3, nArray);
        this.c = 0;
    }

    public final void a(int n2, int n3) {
        this.h = n2;
        this.i = n3;
    }

    public final void a(bx bx2) {
        fe fe2 = bk.b(this.e);
        if (fe2.a != null) {
            bx2.a(fe2.a, this.h + this.f, this.i + this.g, 0);
        }
    }

    public static void b(bx bx2) {
        if (a) {
            if (fu.q.d == 58) {
                b[0].b(0, n[0], o[0], 0, bx2);
                return;
            }
            if (fu.q.d == 56) {
                b[1].b(0, n[1], o[1], 0, bx2);
                return;
            }
            if (fu.q.d == 54) {
                b[2].b(0, n[2], o[2], 0, bx2);
                return;
            }
            if (fu.q.d == 60) {
                b[3].b(0, n[3], o[3], 0, bx2);
            }
        }
    }
}

