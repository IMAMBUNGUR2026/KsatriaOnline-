/*
 * Decompiled with CFR 0.152.
 */
public final class dd
extends bz {
    private int d;
    private int e;
    private int f;
    public int b;
    public int c;
    private fa g;
    private ab h = new ab();
    private ce i;

    public final void a(int n2, int n3, int n4, int n5, short s2, fa fa2, fa fa3) {
        fa fa4 = fa3;
        int n6 = fa2.V();
        ab ab2 = this.h;
        this.h.e = n3;
        ab2.f = n4;
        ab2.h = fa4;
        ab2.k = false;
        switch (n6) {
            case 0: {
                ab2.a = 90;
                break;
            }
            case 1: {
                ab2.a = 270;
                break;
            }
            case 2: {
                ab2.a = 180;
                break;
            }
            case 3: {
                ab2.a = 0;
            }
        }
        ab2.d = (short)15360;
        ab2.i = 0;
        ab2.b = ab2.d * ak.b(ab2.a) >> 10;
        ab2.c = ab2.d * ak.a(ab2.a) >> 10;
        this.b = -1;
        this.c = -1;
        this.d = n5;
        this.a = false;
        this.i = new ce(s2);
        this.g = fa3;
    }

    public final void a() {
        Object object = this.h;
        if (((ab)object).h == null) {
            ((ab)object).k = true;
        } else {
            int n2 = ((ab)object).h.aY - ((ab)object).e;
            int n3 = ((ab)object).h.aZ - (((ab)object).h.U() >> 1) - ((ab)object).f;
            ++((ab)object).i;
            if (ak.e(n2) < 16 && ak.e(n3) < 16) {
                ((ab)object).k = true;
            } else {
                int n4 = ak.a(n2, n3);
                if (Math.abs(n4 - ((ab)object).a) < 90 || n2 * n2 + n3 * n3 > 4096) {
                    ((ab)object).a = Math.abs(n4 - ((ab)object).a) < 15 ? n4 : (n4 - ((ab)object).a >= 0 && n4 - ((ab)object).a < 180 || n4 - ((ab)object).a < -180 ? ak.d(((ab)object).a + 15) : ak.d(((ab)object).a - 15));
                }
                if (((ab)object).d < 8192) {
                    ((ab)object).d = (short)(((ab)object).d + 1024);
                }
                ((ab)object).b = ((ab)object).d * ak.b(((ab)object).a) >> 10;
                ((ab)object).c = ((ab)object).d * ak.a(((ab)object).a) >> 10;
                n2 += ((ab)object).b;
                ((ab)object).e += (n2 >>= 10);
                n3 += ((ab)object).c;
                ((ab)object).f += (n3 >>= 10);
                ((ab)object).g = ch.a(ak.a(n2, -n3));
                ((ab)object).j = ch.b[((ab)object).g];
            }
        }
        this.e = this.h.e;
        this.f = this.h.f;
        if (this.b != -1) {
            object = new cx(57, this.b, this.e, this.f);
            br.a((dy)object);
        }
        if (this.h.k) {
            object = this;
            if (((dd)object).c != -1) {
                if (((dd)object).d < 0) {
                    cn.a("" + ((dd)object).d, ((dd)object).g.aY, ((dd)object).g.aZ - ((dd)object).g.be, 2, ((dd)object).g.ct);
                }
                if (((dd)object).d > 0) {
                    cn.a("+" + ((dd)object).d, ((dd)object).g.aY, ((dd)object).g.aZ - ((dd)object).g.be, 0, ((dd)object).g.ct);
                }
                cn.a(57, ((dd)object).c, ((dd)object).e, ((dd)object).f);
            }
            ((bz)object).a = true;
        }
    }

    public final void a(bx bx2) {
        if (this.i != null) {
            this.i.c(0, this.e, this.f, this.h.j, 3, bx2);
        }
    }
}

