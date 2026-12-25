/*
 * Decompiled with CFR 0.152.
 */
public class ci
extends aw {
    public byte aB;
    public byte aC;
    public int aD;
    public short aE;
    public int aF;
    public int aG;
    public short aH;
    public short aI;
    public short aJ;
    public short aK;
    public short aL;
    public short aM;
    public short aN;
    public bf aO;
    public short[] aP;
    public boolean aQ;

    public ci() {
    }

    public ci(int n2, String string, int n3, int n4, int n5, int n6, bf[] bfArray, int n7, short s2, int n8, byte by2, byte by3) {
        this.i = string;
        this.g = string;
        this.t = n3;
        this.V = n2;
        this.A = 0;
        if (this.A > 0) {
            this.g = this.g + " +" + this.A;
        }
        this.U = n4;
        this.T = n5;
        this.u = n6;
        this.j = bfArray;
        this.ab = n7;
        this.v = (short)-1;
        this.q = 0L;
        this.ac = s2;
        this.y = 0;
        this.z = 0;
        this.p = 0;
        this.E = this.p > 0 ? eq.au : 0L;
        this.Z = 0;
        this.aD = n8;
        if ((t)cg.ga.a("" + by3) != null) {
            this.aQ = true;
        }
        this.aC = by2;
        this.aB = by3;
        if (this.j != null && this.j.length > 0 || this.q > 0L || this.E > 0L) {
            if (this.j != null && this.j.length > 0) {
                bfArray = ez.a(bfArray);
            }
            this.h();
        }
        this.D = (byte)10;
        if (this.j != null && this.j.length > 0) {
            for (int i2 = 0; i2 < this.j.length; ++i2) {
                bf bf2 = this.j[i2];
                if (bf2.a > 6 || bf2.b <= 0) continue;
                this.aO = bf2;
            }
        }
    }

    public void a(int n2, String string, int n3, int n4, int n5, int n6, bf[] bfArray, int n7, short s2, int n8, byte by2, byte by3) {
        this.i = string;
        this.g = string;
        this.t = n3;
        this.V = n2;
        this.A = 0;
        if (this.A > 0) {
            this.g = this.g + " +" + this.A;
        }
        this.U = n4;
        this.T = n5;
        this.u = n6;
        this.j = bfArray;
        this.ab = n7;
        this.v = (short)-1;
        this.q = 0L;
        this.ac = s2;
        this.y = 0;
        this.z = 0;
        this.p = 0;
        this.E = this.p > 0 ? eq.au : 0L;
        this.Z = 0;
        this.aD = n8;
        this.aC = by2;
        this.aB = by3;
        if (this.j != null && this.j.length > 0 || this.q > 0L || this.E > 0L) {
            if (this.j != null && this.j.length > 0) {
                bfArray = ez.a(bfArray);
            }
            this.h();
        }
        this.D = (byte)10;
        if (this.j != null && this.j.length > 0) {
            for (int i2 = 0; i2 < this.j.length; ++i2) {
                bf bf2 = this.j[i2];
                if (bf2.a > 6 || bf2.b <= 0) continue;
                this.aO = bf2;
            }
        }
    }

    public void a(int n2, long l2) {
        this.H = n2;
        this.I = l2;
    }

    public void a(int n2, short s2, short s3, short s4, short s5, short s6, short s7, short s8, short s9) {
        this.aF = n2;
        this.aH = s2;
        this.aI = s7;
        this.aM = s3;
        this.aL = s4;
        this.aK = s5;
        this.aJ = s6;
        this.aN = s8;
        this.aE = s9;
        this.aP = new short[4];
        this.aP[0] = this.aM;
        this.aP[1] = this.aL;
        this.aP[2] = this.aK;
        this.aP[3] = this.aJ;
    }

    public void a(n n2, int n3, int n4, int n5, int n6, int n7) {
        super.a(n2, n3, n4, n5, n6, n7);
    }

    public void a(n n2, int n3, int n4, int n5, int n6, int n7, int n8) {
        fi fi2 = ca.l(this.aB);
        if (this.aQ) {
            if (fi2.a != null) {
                int n9 = 0;
                if (this.m()) {
                    n9 = 15;
                }
                n2.a(bi.dz, n3, n4 + 10, 3, true);
                this.a(n2, fi2, n3, n4 + n9);
                this.l();
            }
        } else {
            if (this.aD != 2) {
                n2.a(bi.dz, n3, n4 + 10, 3, true);
                n4 -= 10;
            }
            if (fi2.a != null) {
                int n10 = p.b(fi2.a.a) / this.aC;
                int n11 = p.a(fi2.a.a) / 2;
                n2.a(fi2.a, n11 * (this.g(n8) / 3), n10 * (this.g(n8) % 3), n11, n10, 0, n3, n4 + n6, 33, true);
            }
        }
    }

    public void l() {
        t t2 = new t();
        t t3 = (t)cg.ga.a("" + this.aB);
        if (t3 != null) {
            t2 = t3;
        }
        an an2 = null;
        if (t2.a() > 0) {
            an2 = (an)t2.a(0);
            int n2 = 0;
            this.aG = (byte)((this.aG + 1) % an2.b((int)n2, (int)0).a.length);
        }
    }

    public void a(n n2, fi fi2, int n3, int n4) {
        t t2 = new t();
        t t3 = (t)cg.ga.a("" + this.aB);
        if (t3 != null) {
            t2 = t3;
        }
        if (t2.a() == 0) {
            return;
        }
        try {
            an an2 = (an)t2.a(0);
            if (an2 != null) {
                int n5 = 0;
                int n6 = 0;
                t t4 = (t)cg.ga.a("" + this.aB);
                if (t4 != null && fi2 != null && fi2.a != null) {
                    an2.b(n2, an2.a(this.aG, n5, 0), n3, n4 - n6, 0, fi2.a);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public int g(int n2) {
        switch (this.aD) {
            case 0: {
                return cg.gj[n2][0][eq.at % cg.gj[n2][0].length];
            }
            case 1: {
                return cg.gh[n2][0][eq.at % cg.gh[n2][0].length];
            }
            case 2: {
                return cg.gg[n2][0][eq.at % cg.gg[n2][0].length];
            }
            case 3: {
                return cg.gk[n2][0][eq.at % cg.gk[n2][0].length];
            }
        }
        return cg.gf[n2][0][eq.at % cg.gf[n2][0].length];
    }

    public boolean m() {
        an an2;
        t t2 = new t();
        t t3 = (t)cg.ga.a("" + this.aB);
        if (t3 != null) {
            t2 = t3;
        }
        return (an2 = (an)t2.a(0)) != null && an2.g <= -5;
    }
}

