/*
 * Decompiled with CFR 0.152.
 */
public final class cu
extends au {
    private byte a = (byte)-1;
    private byte b = 0;
    private dr c;
    private int d;
    private ce e;
    private int[] f;
    private long g;

    public cu(int n2, int n3, int n4, String string, int n5, int n6, int n7, int n8) {
        int[] nArray = new int[12];
        nArray[1] = 30;
        nArray[2] = 60;
        nArray[3] = 90;
        nArray[4] = 120;
        nArray[5] = 150;
        nArray[6] = 180;
        nArray[7] = 210;
        nArray[8] = 240;
        nArray[9] = 270;
        nArray[10] = 300;
        nArray[11] = 330;
        this.f = nArray;
        this.g = 0L;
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
        this.by = (short)n8;
        this.M = 1;
        this.cG = 0;
        this.N = 5;
        this.be = -1;
        this.bd = -1;
        this.bi = 3;
        this.e = new ce(1);
        this.d = 120;
        this.C = 60;
        this.A = ak.c(50, 70);
        this.D = 50;
        this.bn = 0;
        this.bo = -2;
        this.cY = dx.a();
        if (this.B == 110) {
            this.a = (byte)52;
            this.d = 120;
            this.c = new dr(this.a, n5, n6, 0, 0, 1, 0);
        }
    }

    public final void a(int n2, int n3, short s2) {
        this.a = (byte)n2;
        this.c = new dr(this.a, this.aY, this.aZ, 0, 0, 1, 0);
        this.d = n3;
        this.by = s2;
    }

    public final void a(long l2) {
        this.g = l2;
    }

    public final boolean x() {
        return true;
    }

    public final void a(int n2) {
        this.by = (byte)n2;
        if (this.B == 110) {
            if (this.by == 1) {
                this.a = (byte)52;
                this.d = 120;
            }
            if (this.by == 2) {
                this.a = (byte)53;
                this.d = 130;
            } else if (this.by == 3) {
                this.a = (byte)54;
                this.d = 140;
            } else if (this.by == 4) {
                this.a = (byte)55;
                this.d = 150;
            }
            this.c = new dr(this.a, this.aY, this.aZ, 0, 0, 1, 0);
        }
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
        cu cu2 = this;
        this.b = (byte)(this.b + 1);
        if (this.b > 10) {
            this.b = 0;
        }
        if (this.c != null) {
            this.c.a();
        }
        boolean bl2 = false;
        if (this.cO != null) {
            if (cn.g.cO != null && this.cO.b == cn.g.cO.b) {
                bl2 = true;
            }
        } else if (this.R.equals(cn.g.cB)) {
            bl2 = true;
        }
        if (bl2) {
            this.bo = 10;
            int n2 = 0;
            while (n2 < this.f.length) {
                int n3 = n2;
                this.f[n3] = this.f[n3] + 1;
                if (this.f[n2] >= 360) {
                    this.f[n2] = 0;
                }
                ++n2;
            }
        }
    }

    public final void a(bx bx2) {
        if (this.c != null) {
            this.c.a(bx2);
        }
        boolean bl2 = false;
        if (this.cO != null) {
            if (cn.g.cO != null && this.cO.b == cn.g.cO.b) {
                bl2 = true;
            }
        } else if (this.R.equals(cn.g.cB)) {
            bl2 = true;
        }
        if (bl2) {
            this.a(bx2, this.aY - 1, this.aZ - this.bo - this.bj + this.bk - this.be - 20, 2);
            String string = null;
            long l2 = this.g - dx.a();
            string = cs.b(l2);
            if (!string.equals("")) {
                o.k.a(bx2, string, this.aY, this.aZ - this.bo - this.bj + this.bk - this.be - 40, 3, false);
            }
            o.k.a(bx2, String.valueOf(df.ad) + this.by, this.aY, this.aZ - this.bo - this.bj + this.bk - this.be - 55, 3, false);
            int n2 = 0;
            while (n2 < this.f.length) {
                if (this.e != null) {
                    this.e.c(this.b / 2 % this.e.c, ak.b(this.f[n2]) * this.d / 1024 + this.aY + 2, ak.a(this.f[n2]) * this.d / 1024 + this.aZ, 0, 3, bx2);
                }
                ++n2;
            }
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

