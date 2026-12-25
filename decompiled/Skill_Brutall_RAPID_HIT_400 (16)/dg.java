/*
 * Decompiled with CFR 0.152.
 */
public final class dg {
    private int a = 1;
    private int[][] b = new int[][]{{-1, -1, -1052689, -1052689, -4079167, -4079167, -6250336}, {-14097665, -14097665, -14104585, -14104585, -14114080, -14114080, -14249063}, {-1280, -1280, -1251840, -1251840, -3949821, -3949821, -5594621}, {-423937, -423937, -1473281, -1473281, -3768833, -3768833, -5934642}, {-20158, -20158, -26313, -26313, -34787, -34787, -3179218}};
    private int[] c = new int[]{1, 1, 1, 1, 1};

    public final void a(int n2, int n3, int n4, int n5, bx bx2, int n6) {
        int n7;
        int n8;
        if (n4 <= 0) {
            return;
        }
        int n9 = n5;
        int n10 = (n4 - 1) % 5;
        bx2.a(this.b[n10][6]);
        bx2.b(n2 - n5 / 2 - n6, n3 - n5 / 2 - n6, n5, n5);
        int n11 = 0;
        while (n11 < this.c.length) {
            n8 = n2 - n9 / 2 + dg.b(fu.aj - n11 * this.a, n5);
            n7 = n3 - n9 / 2 + dg.a(fu.aj - n11 * this.a, n5);
            bx2.a(this.b[n10][n11]);
            bx2.c(n8 - this.c[n11] / 2 - n6, n7 - this.c[n11] / 2 - n6, this.c[n11], this.c[n11]);
            ++n11;
        }
        if (n4 >= 6 && n4 < 11) {
            n11 = 0;
            while (n11 < this.c.length) {
                n8 = n2 - n9 / 2 + dg.b(fu.aj - (n9 << 1) - n11 * this.a, n5);
                n7 = n3 - n9 / 2 + dg.a(fu.aj - (n9 << 1) - n11 * this.a, n5);
                bx2.a(this.b[n10][n11]);
                bx2.c(n8 - this.c[n11] / 2 - n6, n7 - this.c[n11] / 2 - n6, this.c[n11], this.c[n11]);
                ++n11;
            }
        }
        if (n4 >= 11) {
            n11 = 0;
            while (n11 < this.c.length) {
                n8 = n2 - n9 / 2 + dg.b(fu.aj - n9 * 13 / 10 - n11 * this.a, n5);
                n7 = n3 - n9 / 2 + dg.a(fu.aj - n9 * 13 / 10 - n11 * this.a, n5);
                bx2.a(this.b[n10][n11]);
                bx2.c(n8 - this.c[n11] / 2 - n6, n7 - this.c[n11] / 2 - n6, this.c[n11], this.c[n11]);
                ++n11;
            }
            n11 = 0;
            while (n11 < this.c.length) {
                n8 = n2 - n9 / 2 + dg.b(fu.aj - n9 * 13 / 5 - n11 * this.a, n5);
                n7 = n3 - n9 / 2 + dg.a(fu.aj - n9 * 13 / 5 - n11 * this.a, n5);
                bx2.a(this.b[n10][n11]);
                bx2.c(n8 - this.c[n11] / 2 - n6, n7 - this.c[n11] / 2 - n6, this.c[n11], this.c[n11]);
                ++n11;
            }
        }
    }

    private static int a(int n2, int n3) {
        if ((n2 %= n3 * 4) >= 0 && n2 < n3) {
            return 0;
        }
        if (n3 <= n2 && n2 < n3 << 1) {
            return n2 % n3;
        }
        if (n3 << 1 <= n2 && n2 < n3 * 3) {
            return n3;
        }
        return n3 - n2 % n3;
    }

    private static int b(int n2, int n3) {
        if ((n2 %= n3 * 4) >= 0 && n2 < n3) {
            return n2 % n3;
        }
        if (n3 <= n2 && n2 < n3 << 1) {
            return n3;
        }
        if (n3 << 1 <= n2 && n2 < n3 * 3) {
            return n3 - n2 % n3;
        }
        return 0;
    }
}

