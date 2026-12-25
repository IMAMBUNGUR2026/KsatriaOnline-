/*
 * Decompiled with CFR 0.152.
 */
public final class bj {
    public static et a = new et("EffectMonster listEffectMonster");
    private ce c;
    private ce d;
    private boolean e = true;
    private boolean f = false;
    private boolean g = true;
    private int h;
    private int i;
    private int j;
    private int k;
    private int l;
    private int m;
    private int n;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private int t;
    private fa u;
    private byte[] v;
    private byte[] w;
    public static boolean b = false;

    public bj() {
        byte[] byArray = new byte[8];
        byArray[2] = 1;
        byArray[3] = 1;
        byArray[4] = 2;
        byArray[5] = 2;
        byArray[6] = 3;
        byArray[7] = 3;
        this.v = byArray;
        this.w = new byte[8];
    }

    public static void a(au au2) {
        bj bj2 = new bj();
        new bj().o = au2.B;
        bj2.u = au2;
        if (bj2.u.q_()) {
            if (bj2.o == 89) {
                bj2.c = new ce(aq.a("/eff/g128.png"), 53, 49);
                bj2.d = v.b[0];
                bj2.l = -3;
                bj2.m = 70;
                bj2.s = 0;
                bj2.t = -bj2.d.b - 2;
            } else if (bj2.o == 90) {
                bj2.c = new ce(aq.a("/eff/g129.png"), 44, 44);
                bj2.d = v.b[1];
                bj2.l = 0;
                bj2.m = 30;
                bj2.s = 0;
                bj2.t = -bj2.d.b;
            } else if (bj2.o == 91) {
                bj2.c = new ce(aq.a("/eff/g130.png"), 50, 51);
                bj2.d = v.b[2];
                bj2.l = 0;
                bj2.m = 20;
                bj2.s = 5;
                bj2.t = -bj2.d.b;
            } else if (bj2.o == 92) {
                bj2.c = new ce(aq.a("/eff/g131.png"), 40, 40);
                bj2.d = v.b[3];
                bj2.l = 22;
                bj2.m = 22;
                bj2.s = 5;
                bj2.t = -bj2.d.b;
            }
            bj2.h = au2.aY;
            bj2.i = au2.aZ;
            bj2.k = -1;
            bj2.j = -1;
            bj2.k = au2.be;
            bj2.p = bj2.c.a;
            bj2.q = bj2.c.b;
            bj2.e = true;
            bj2.f = true;
            bj2.g = false;
            bj2.n = 0;
            bj2.r = 0;
            new ce(68);
            a.a(bj2);
        }
    }

    private void b() {
        if (this.g) {
            this.e = false;
        }
        if (!this.g) {
            this.g = true;
        }
    }

    public final void a() {
        if (this.f) {
            if (b) {
                byte[] byArray = new byte[8];
                byArray[2] = 1;
                byArray[3] = 1;
                byArray[4] = 2;
                byArray[5] = 2;
                byArray[6] = 3;
                byArray[7] = 3;
                if (this.v != byArray) {
                    byte[] byArray2 = new byte[8];
                    byArray2[2] = 1;
                    byArray2[3] = 1;
                    byArray2[4] = 2;
                    byArray2[5] = 2;
                    byArray2[6] = 3;
                    byArray2[7] = 3;
                    this.v = byArray2;
                }
            } else {
                byte[] byArray = new byte[12];
                byArray[3] = 1;
                byArray[4] = 1;
                byArray[5] = 1;
                byArray[6] = 2;
                byArray[7] = 2;
                byArray[8] = 2;
                byArray[9] = 3;
                byArray[10] = 3;
                byArray[11] = 3;
                if (this.v != byArray) {
                    byte[] byArray3 = new byte[12];
                    byArray3[3] = 1;
                    byArray3[4] = 1;
                    byArray3[5] = 1;
                    byArray3[6] = 2;
                    byArray3[7] = 2;
                    byArray3[8] = 2;
                    byArray3[9] = 3;
                    byArray3[10] = 3;
                    byArray3[11] = 3;
                    this.v = byArray3;
                }
            }
            if (this.u.br > 0) {
                ++this.n;
                if (this.n > this.v.length - 1) {
                    this.n = 0;
                }
                this.h = this.u.aY;
                this.i = this.u.aZ;
            } else {
                this.b();
            }
            if (cn.V != 0L && dx.a() - cn.V > 2700000L) {
                this.b();
            }
        }
    }

    public final void a(bx bx2) {
        try {
            if (this.e && this.c != null) {
                if (this.j < 0) {
                    this.j = this.u.bd;
                    this.k = this.u.be;
                }
                this.c.b(this.v[this.n], this.h - this.p / 2 + this.l, this.i - this.k - this.q + this.m, 0, bx2);
                return;
            }
        }
        catch (Exception exception) {
            this.e = false;
            this.f = false;
            this.g = false;
        }
    }

    public final void b(bx bx2) {
        try {
            if (this.g && this.d != null) {
                if (this.j < 0) {
                    this.j = this.u.bd;
                    this.k = this.u.be;
                }
                this.d.b(this.w[0], this.h - this.j / 2 + this.s, this.i + this.t, 0, bx2);
                return;
            }
        }
        catch (Exception exception) {
            this.e = false;
            this.f = false;
            this.g = false;
        }
    }
}

