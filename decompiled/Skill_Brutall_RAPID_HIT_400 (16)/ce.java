/*
 * Decompiled with CFR 0.152.
 */
public final class ce {
    public int a;
    public int b;
    public int c;
    public aq d;
    private int e = -1;
    private int f;
    private static el g = new el();

    public ce(aq aq2, int n2, int n3) {
        if (aq2 != null) {
            this.d = aq2;
            this.a = n2;
            this.b = n3;
            this.c = aq.b(aq2.a) / n3;
        }
    }

    public final int a() {
        return this.c;
    }

    public ce(int n2) {
        this.e = n2;
        this.a = i.a[n2][0];
        this.b = i.a[n2][1];
        this.c = i.a[n2][2];
    }

    public static ce a(short s2, int n2, int n3, int n4) {
        ce ce2 = (ce)g.a("" + s2);
        if (ce2 == null) {
            ce2 = new ce(s2, 3, 5, 0);
            g.a("" + s2, ce2);
        } else if (ce2.d == null) {
            fe fe2 = bk.n(s2);
            if (fe2 != null && fe2.a != null) {
                ce2.d = fe2.a;
                ce2.f = 5;
                ce2.a = aq.a(ce2.d.a) / 3;
                ce2.b = aq.b(ce2.d.a) / 5;
                if (ce2.d != null || ce2.d.a != null) {
                    ce2.c = 15;
                }
            }
        } else {
            ce2.f = 5;
            ce2.a = aq.a(ce2.d.a) / 3;
            ce2.b = aq.b(ce2.d.a) / 5;
            if (ce2.d != null || ce2.d.a != null) {
                ce2.c = 15;
            }
        }
        return ce2;
    }

    private ce(int n2, int n3, int n4, int n5) {
        this.e = n2;
        this.f = n4;
        fe fe2 = bk.n((short)n2);
        if (fe2 != null && fe2.a != null) {
            this.d = fe2.a;
            this.a = aq.a(this.d.a) / n3;
            this.b = aq.b(this.d.a) / n4;
            if (this.d != null || this.d.a != null) {
                this.c = n3 * n4 - n5;
            }
        }
    }

    public final void a(int n2, int n3, int n4, int n5, int n6, bx bx2) {
        if (n2 >= 0 && n2 < this.c) {
            try {
                n6 = 0;
                int n7 = 0;
                n6 = n2 / this.f * this.a;
                n7 = n2 % this.f * this.b;
                bx2.a(this.d, n6, n7, this.a, this.b, n5, n3, n4, 33);
                return;
            }
            catch (Exception exception) {}
        }
    }

    public final void b(int n2, int n3, int n4, int n5, int n6, bx bx2) {
        if (this.d == null) {
            aq aq2 = ay.a(this.e);
            if (aq2 != null) {
                this.d = aq2;
            }
            if (aq2.a != null) {
                this.c = aq.b(this.d.a) / this.b;
                return;
            }
        } else if (n2 >= 0 && n2 < this.c && this.d != null && this.d.a != null) {
            bx2.a(this.d, 0, n2 * this.b, this.a, this.b, n5, n3, n4, n6);
        }
    }

    public final void c(int n2, int n3, int n4, int n5, int n6, bx bx2) {
        aq aq2 = ay.a(this.e);
        if (aq2 != null && aq2.a != null) {
            if (n2 > this.c) {
                n2 = this.c;
            }
            if ((n2 *= this.b) > this.b * (this.c - 1) || n2 < 0) {
                n2 = this.b * (this.c - 1);
            }
            bx2.a(aq2, 0, n2, this.a, this.b, n5, n3, n4, n6);
        }
    }

    public final void a(int n2, int n3, int n4, int n5, bx bx2) {
        aq aq2 = ay.a(this.e);
        if (aq2 != null && aq2.a != null) {
            if (n2 > this.c) {
                n2 = this.c;
            }
            if ((n2 *= this.b) > this.b * (this.c - 1) || n2 < 0) {
                n2 = this.b * (this.c - 1);
            }
            bx2.a(aq2, 0, n2, this.a, this.b, 0, n3, n4, 0);
        }
    }

    public final void b(int n2, int n3, int n4, int n5, bx bx2) {
        if (this.d == null) {
            aq aq2 = ay.a(this.e);
            if (aq2 != null) {
                this.d = aq2;
            }
            if (this.d.a != null) {
                this.c = aq.b(this.d.a) / this.b;
                return;
            }
        } else if (n2 >= 0 && n2 < this.c && this.d.a != null) {
            bx2.a(this.d, 0, n2 * this.b, this.a, this.b, 0, n3, n4, 0);
        }
    }
}

