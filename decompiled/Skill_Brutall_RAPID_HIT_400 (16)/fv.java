/*
 * Decompiled with CFR 0.152.
 */
public final class fv
extends au {
    public fv(int n2, int n3, int n4, String string, int n5, int n6, int n7, int n8) {
        this.cu = 1;
        this.di = 13;
        this.ct = n2;
        this.B = n3;
        this.F = n5;
        this.G = n6;
        this.aY = n5;
        this.aZ = n6;
        this.cB = string;
        this.bs = n7;
        this.br = n7;
        this.by = (byte)n8;
        this.M = 1;
        this.cG = 0;
        this.N = 5;
        this.be = -1;
        this.bd = -1;
        this.bi = 3;
        this.C = 60;
        this.A = ak.c(50, 70);
        this.D = 50;
        this.bn = 0;
        this.bo = -2;
        this.cY = dx.a();
    }

    public final void b_() {
    }

    public final void a() {
        long l2;
        long l3;
        super.a();
        if (!this.cW && (l3 = (l2 = dx.a()) - this.cY) >= 5000L) {
            this.cY = l2;
            q.a().c((short)this.ct);
        }
        this.a_();
    }

    public final boolean w() {
        return true;
    }

    public final void a(bx bx2) {
        if (this.dj) {
            return;
        }
        fe fe2 = bk.c((short)this.B);
        if (fe2 != null && fe2.a != null) {
            bx2.a(fe2.a, this.aY, this.aZ, 33);
        }
    }

    public final void h() {
    }

    public final void p_() {
    }

    public final void z() {
    }

    public final void A() {
    }
}

