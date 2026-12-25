/*
 * Decompiled with CFR 0.152.
 */
public final class eh
extends p {
    public boolean a = false;
    public boolean b = false;
    public boolean g = false;
    public static boolean h = false;
    private long j;
    private long k;
    public byte[] i;
    private static byte[] l;

    static {
        byte[] byArray = new byte[54];
        byArray[0] = 2;
        byArray[2] = 3;
        byArray[3] = 2;
        byArray[4] = 3;
        byArray[5] = 2;
        byArray[6] = 6;
        byArray[7] = 2;
        byArray[8] = 2;
        byArray[9] = 2;
        byArray[10] = 6;
        byArray[11] = 5;
        byArray[12] = 5;
        byArray[13] = 5;
        byArray[14] = 6;
        byArray[15] = 4;
        byArray[16] = 4;
        byArray[17] = 3;
        byArray[18] = 6;
        byArray[19] = 8;
        byArray[20] = 8;
        byArray[21] = 8;
        byArray[22] = 8;
        byArray[23] = 8;
        byArray[24] = 8;
        byArray[25] = 4;
        byArray[26] = 4;
        byArray[27] = 4;
        byArray[28] = 6;
        byArray[29] = 3;
        byArray[30] = 3;
        byArray[31] = 3;
        byArray[32] = 6;
        byArray[33] = 1;
        byArray[34] = 1;
        byArray[35] = 1;
        byArray[36] = 5;
        byArray[37] = 5;
        byArray[38] = 5;
        byArray[39] = 5;
        byArray[40] = 5;
        byArray[41] = 5;
        byArray[42] = 8;
        byArray[43] = 8;
        byArray[44] = 8;
        byArray[45] = 8;
        byArray[46] = 5;
        byArray[47] = 6;
        byArray[48] = 5;
        byArray[49] = 5;
        byArray[50] = 5;
        byArray[51] = 2;
        byArray[52] = 5;
        l = byArray;
    }

    public final void c() {
        dx.b();
        super.c();
        this.j = fu.ak;
        fu.A.a();
        cf.C = 0;
    }

    public final void a(bx bx2) {
        bx2.a(0);
        bx2.c(0, 0, fu.X, fu.Y);
        if (bs.m != null) {
            bx2.a(bs.m, fu.Z, fu.aa - 16, 3);
            bx2.a(cg.an, 0, fu.aj % 12 << 4, 16, 16, 0, fu.Z, fu.aa + aq.b(bs.m.a) / 2 - 9, 3);
            if (this.k > 0L) {
                o.j.a(bx2, String.valueOf(this.k), fu.Z, fu.aa + aq.b(bs.m.a) / 2 - 15, 2, false);
            }
        }
    }

    public final void a() {
        if ((fu.ak - this.j) / 1000L > 180L && fu.s != null) {
            fu.b(df.cl, new bt(df.bS, 0));
            if (cn.g != null) {
                cn.g.N();
            }
        }
        if (h && this.a && co.a && (di.a.c() <= 5 || (fu.ak - this.j) / 1000L > 45L)) {
            if (cn.q.d(0, -5)) {
                fu.f = new do();
                fu.f.g();
                fu.f.c();
            } else {
                cn.g.u();
                cn.g.cN = null;
                cn.g.N();
                fu.c.c();
                fu.c.g();
                if (co.c.length() > 0 && co.b) {
                    co.b = false;
                    fu.b(String.valueOf(df.cK) + "\n" + co.c, df.cJ);
                }
                fu.ae = fu.Y / 4 * 3;
                cf.h();
                if (this.b) {
                    cn.a(58, cn.g.ct, cn.g.cu, cn.g.ct, cn.g.cu, 0, cn.g.br);
                    cn.g.bF = true;
                }
                if (fu.q.d == 0 && cn.q.d(5, 8) && (fu.E || f.a)) {
                    cn.q.f();
                    cn.q.g();
                }
            }
            if (this.g) {
                cn.q.g();
                this.g = false;
            }
            x.g = true;
            q q2 = q.a();
            q2.o((byte)12);
            q2.b();
            q.a().g((byte)59);
            bj.a.d();
        }
        boolean bl2 = false;
        if (fu.K - dx.a() > 0L) {
            this.k = (fu.K - dx.a()) / 1000L;
        }
        if (fu.K - dx.a() <= 0L && fu.K > 0L) {
            bl2 = true;
        }
        if (bl2) {
            this.k = 0L;
            fu.K = 0L;
            fu.b.a(fu.I);
            x.h = true;
            x.i = true;
        }
        if (fu.O > 0L && (dx.a() - fu.O) / 1000L > 15L) {
            fu.O = 0L;
            fu.a(df.T, new bt(df.aa, 16));
        }
    }
}

