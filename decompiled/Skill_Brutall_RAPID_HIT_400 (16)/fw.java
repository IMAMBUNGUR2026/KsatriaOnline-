/*
 * Decompiled with CFR 0.152.
 */
public final class fw
extends fa {
    private long a;
    private int b;
    private int c;

    public fw(int n2, byte by2, String string, int n3, int n4, short s2, byte by3) {
        this.ct = n2;
        this.cu = by2;
        this.cB = string;
        if (n3 < 48) {
            n3 = 48;
        }
        if (n3 > fu.q.g - 48) {
            n3 = fu.q.g - 48;
        }
        if (n4 < 48) {
            n4 = 48;
        }
        if (n4 > fu.q.h - 48) {
            n4 = fu.q.h - 48;
        }
        this.aY = n3;
        this.aZ = n4;
        this.cS = s2;
        this.cs = by3;
        this.bb = ak.b(1, 5);
        this.bc = -ak.c(3, 10);
        this.bi = 16;
        this.dV = ak.c(3, 9);
        this.a = fu.ak;
        this.b = 60;
        this.dy = false;
    }

    public final void a(bx bx2) {
        fe fe2 = null;
        switch (this.cu) {
            case 3: {
                fe2 = bk.d((short)this.cS);
                break;
            }
            case 4: {
                fe2 = bk.e((short)this.cS);
                break;
            }
            case 5: {
                fe2 = bk.f((short)this.cS);
                break;
            }
            case 7: {
                fe2 = bk.g((short)this.cS);
            }
        }
        if (fe2.a != null) {
            if (this.be == 0) {
                this.be = aq.b(fe2.a.a);
            }
            bx2.a(fe2.a, this.aY, this.aZ, 33);
            if (this.cu == 3 && this.cs > 1) {
                bw.w.b((this.cs - 1) * 3 + fu.aj / 3 % 3, this.aY + 6, this.aZ - 14, 0, 3, bx2);
            }
        }
        if (this.cV) {
            bx2.a(fa.dd, 0, fu.aj / 2 % 2 * 17, 28, 17, 0, this.aY, this.aZ - 2 + this.bk, 3);
        }
        if (cf.I) {
            byte by2 = 0;
            if (this.cu == 3) {
                by2 = this.cs;
            }
            this.a(bx2, (int)by2);
        }
    }

    public final void a(bx bx2, int n2, int n3) {
        fe fe2 = null;
        switch (this.cu) {
            case 3: {
                fe2 = bk.d((short)this.cS);
                break;
            }
            case 4: {
                fe2 = bk.e((short)this.cS);
                break;
            }
            case 5: {
                fe2 = bk.f((short)this.cS);
                break;
            }
            case 7: {
                fe2 = bk.g((short)this.cS);
            }
        }
        if (fe2.a != null) {
            if (this.be == 0) {
                this.be = aq.b(fe2.a.a);
            }
            bx2.a(fe2.a, n2 - 1, n3, 3);
        }
    }

    public final void a() {
        if (this.dV > 0) {
            this.aY += this.bb;
            this.aZ += this.bc;
            this.bc += 2;
            --this.dV;
        }
        if (this.dV == 0) {
            int n2 = fu.q.a(this.aY, this.aZ);
            if (n2 == 2) {
                this.cV = true;
            }
            this.cU = false;
            this.dV = -1;
        }
        if (this.cU) {
            ++this.c;
            this.aY += this.bb;
            this.aZ += this.bc;
            if (this.c >= this.bE) {
                this.cK = true;
                this.cU = false;
            }
        }
        if (this.dy) {
            ++this.dz;
            if (this.dz > 40) {
                this.dy = false;
                this.dz = 0;
            }
        }
        if ((fu.ak - this.a) / 1000L >= (long)this.b) {
            this.cK = true;
        }
    }
}

