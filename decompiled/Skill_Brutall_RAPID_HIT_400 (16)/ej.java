/*
 * Decompiled with CFR 0.152.
 */
public final class ej {
    long a;
    boolean b = false;
    private boolean o = false;
    private int p;
    private int q;
    int c;
    int d;
    int e;
    private int r;
    long f;
    public boolean g = false;
    public int h;
    public int i;
    public byte[] j;
    public byte k;
    public cz[] l;
    public cz[] m;
    private ce s;
    et n;

    public ej(int n2, int n3) {
        byte[] byArray = new byte[9];
        byArray[3] = 1;
        byArray[4] = 1;
        byArray[5] = 1;
        byArray[6] = 2;
        byArray[7] = 2;
        byArray[8] = 2;
        this.j = byArray;
        this.l = null;
        this.m = null;
        this.n = new et("MainBuff VecEff");
        this.h = n2;
        this.f = dx.a() + (long)(n3 * 1000);
        switch (this.h) {
            case 11: {
                this.s = new ce(149);
                return;
            }
            case 12: {
                this.s = new ce(147);
                return;
            }
            case 13: {
                this.s = new ce(146);
                return;
            }
            case 14: {
                this.s = new ce(148);
            }
        }
    }

    public ej(int n2, int n3, int n4) {
        byte[] byArray = new byte[9];
        byArray[3] = 1;
        byArray[4] = 1;
        byArray[5] = 1;
        byArray[6] = 2;
        byArray[7] = 2;
        byArray[8] = 2;
        this.j = byArray;
        this.l = null;
        this.m = null;
        this.n = new et("MainBuff VecEff");
        this.h = n2;
        this.i = n4;
        this.a = fu.ak;
        this.e = n3;
        this.p = 0;
        this.q = 0;
        this.r = ak.f(9);
        switch (n2) {
            case 0: 
            case 2: 
            case 5: 
            case 7: {
                this.s = new ce(88);
                return;
            }
            case 1: 
            case 3: 
            case 6: 
            case 8: {
                this.s = new ce(89);
                return;
            }
            case 9: {
                this.b = true;
                return;
            }
            case 4: {
                this.b = true;
                if (n4 == 3) {
                    this.s = new ce(81);
                    this.r = 0;
                } else {
                    this.s = new ce(80);
                    this.r = n4;
                    if (n4 > 3) {
                        --this.r;
                    }
                }
                n2 = 0;
                while (n2 < 3) {
                    eo eo2 = new eo();
                    new eo().a = ak.g(16);
                    eo2.b = ak.g(10);
                    if (n4 == 3) {
                        eo2.i = ak.g(3);
                        eo2.j = ak.g(2);
                    }
                    this.n.a(eo2);
                    ++n2;
                }
                return;
            }
        }
        this.g = true;
    }

    public final void a(bx bx2, int n2, int n3) {
        if (this.g) {
            return;
        }
        switch (this.h) {
            case 0: 
            case 1: 
            case 5: 
            case 6: 
            case 10: {
                if (this.s == null) {
                    return;
                }
                this.s.c(2 - (fu.aj + this.r) / 3 % this.s.c, n2, n3, 0, 3, bx2);
                return;
            }
            case 2: 
            case 3: 
            case 7: 
            case 8: {
                if (this.s == null) {
                    return;
                }
                this.s.c((fu.aj + this.r) / 3 % this.s.c, n2, n3, 0, 3, bx2);
                return;
            }
            case 4: {
                if (this.s == null || this.n == null) {
                    return;
                }
                int n4 = 0;
                while (n4 < this.n.c()) {
                    eo eo2 = (eo)this.n.a(n4);
                    if (eo2 != null) {
                        this.s.c(this.r * 3 + eo2.n % this.s.c, n2 + eo2.a, n3 + eo2.b, 0, 3, bx2);
                    }
                    ++n4;
                }
                return;
            }
            case 9: {
                int n5 = this.n.c() - 1;
                while (n5 >= 0) {
                    ek ek2 = (ek)this.n.a(n5);
                    if (ek2 != null) {
                        int n6 = 0;
                        n6 = i.c[0][ek2.i];
                        bx2.a(n6);
                        bx2.a(ek2.a, ek2.b, ek2.c, ek2.d);
                        if (ek2.j) {
                            bx2.a(ek2.a + 1, ek2.b, ek2.c + 1, ek2.d);
                        }
                    }
                    --n5;
                }
                this.c = n2;
                this.d = n3;
                return;
            }
            case 11: 
            case 12: 
            case 13: 
            case 14: {
                if (this.s == null) break;
                this.s.c(this.j[this.k], n2, n3 - 2, 0, 3, bx2);
            }
        }
    }

    public static void a(int n2, int n3, fa fa2) {
        int n4 = 0;
        while (n4 < fa2.df.c()) {
            ej ej2 = (ej)fa2.df.a(n4);
            if (ej2.h == 4 && ej2.i == n2) {
                ej2.a = fu.ak;
                ej2.e = n3 * 1000;
                return;
            }
            ++n4;
        }
        fa2.b(4, n3 * 1000, n2);
    }

    public static ej a(int n2, int n3) {
        int n4 = 0;
        while (n4 < cn.g.df.c()) {
            ej ej2 = (ej)cn.g.df.a(n4);
            if (ej2.h == n2 && ej2.i == n3) {
                return ej2;
            }
            ++n4;
        }
        return null;
    }
}

