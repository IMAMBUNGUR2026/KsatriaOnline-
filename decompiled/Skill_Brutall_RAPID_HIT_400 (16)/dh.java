/*
 * Decompiled with CFR 0.152.
 */
import java.util.Random;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class dh
extends ct {
    private static final int QUEUE_MAX = 4;
    private static Random RND;
    public static boolean damage;
    public static int h;
    private static short p;
    private static long q;
    private static byte[] qActive;
    private static byte[] qSlot;
    private static long[] qTime;
    private static byte[] qType;
    private static et[] qVec;
    private static long r;
    public byte g = (byte)-1;
    private fa i;
    private fa j;
    private int k;
    private int l;
    private int m;
    private int n;
    private et o;

    static {
        p = 0;
        q = 0L;
        h = 600;
        damage = true;
        qVec = new et[4];
        qSlot = new byte[4];
        qType = new byte[4];
        qTime = new long[4];
        qActive = new byte[4];
        RND = new Random();
    }

    public static void d() {
        r = System.currentTimeMillis();
    }

    /*
     * Enabled aggressive block sorting
     */
    private void d(int n2) {
        this.i.t();
        this.i.dg.a(this.l);
        this.i.cz = -1;
        this.i.cG = this.k == 53 ? 1 : ct.a(this.i, this.j);
        this.g();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean e() {
        if (System.currentTimeMillis() - r <= (long)h) return false;
        return true;
    }

    private void f() {
        if (this.i == cn.g && bq.o == 1 && bq.X) {
            this.j.dy = true;
            this.i.bf = this.i.aY;
            this.i.bg = this.i.aZ;
            this.i.cl = bq.R;
            this.i.cm = bq.S;
            this.i.cN = fu.c.a(this.i.cl / cs.l, this.i.cm / cs.l, this.i.aY / cs.l, this.i.aZ / cs.l, 20);
            bq.O = -1;
            bq.P = -1;
            if (this.i.cN != null && this.i.cN.length > 20) {
                this.i.cN = null;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    private void g() {
        if (this.i == cn.g) {
            cn.g.d(this.k, this.n);
        }
        switch (this.k) {
            case 23: 
            case 41: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 300, 0);
                return;
            }
            case 22: 
            case 36: 
            case 44: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 300, 3);
                return;
            }
            case 20: 
            case 46: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 300, 4);
                return;
            }
            case 18: 
            case 19: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 300, 1);
                return;
            }
            case 5: 
            case 21: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 400, 0);
                return;
            }
            case 27: 
            case 37: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 400, 3);
                return;
            }
            case 39: 
            case 51: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 400, 4);
                return;
            }
            case 24: 
            case 40: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 400, 1);
                return;
            }
            case 42: 
            case 43: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 600, 0);
                return;
            }
            case 14: 
            case 34: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 600, 3);
                return;
            }
            case 6: 
            case 47: 
            case 48: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 600, 4);
                return;
            }
            case 49: 
            case 50: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 400, 1);
                return;
            }
            case 52: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 600, 1);
                return;
            }
            case 53: {
                cn.a(30, this.i.ct, this.i.cu, this.o, 600, 1);
                return;
            }
            case 56: 
            case 61: 
            case 62: 
            case 66: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 300, 4);
                return;
            }
            case 54: 
            case 58: 
            case 64: 
            case 68: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 600, 0);
                return;
            }
            case 55: 
            case 59: 
            case 65: 
            case 69: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 600, 3);
                return;
            }
            case 57: 
            case 60: 
            case 63: 
            case 67: {
                cn.a(29, this.i.ct, this.i.cu, this.o, 400, 1);
                return;
            }
        }
    }

    private byte getIndex() {
        int n2;
        int n3 = n2 = this.n;
        if (n2 == 0) {
            n3 = RND.nextInt(2) + 1;
        }
        return (byte)n3;
    }

    private byte getRandom() {
        int n2;
        int n3 = this.n;
        Random random = RND;
        while ((n2 = random.nextInt(3)) != n3) {
        }
        return (byte)n2;
    }

    private byte getRandom12() {
        return (byte)(RND.nextInt(2) + 1);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static et kodeNuklir_SDDE-372() {
        et et2 = new et();
        if (cn.i == null || cn.i.br <= 0 || cn.i.cF == 4 || cn.i.dy || cn.i.x()) return et2;
        int n2 = 0;
        while (n2 < 20) {
            et2.a(new bf((short)cn.i.ct, cn.i.cu));
            ++n2;
        }
        return et2;
    }

    /*
     * Enabled aggressive block sorting
     */
    private static void scheduleCast(et et2, byte by2, byte by3, int n2) {
        long l2;
        long l3;
        block5: {
            l3 = System.currentTimeMillis();
            l2 = n2;
            for (n2 = 0; n2 < 4; ++n2) {
                if (qActive[n2] != 0) {
                    continue;
                }
                break block5;
            }
            n2 = -1;
        }
        int n3 = n2;
        if (n2 < 0) {
            int n4 = 0;
            long l4 = qTime[0];
            n2 = 1;
            while (true) {
                n3 = n4;
                if (n2 >= 4) break;
                long l5 = qTime[n2];
                if (l5 < l4) {
                    n4 = n2;
                    l4 = l5;
                }
                ++n2;
            }
        }
        dh.qVec[n3] = et2;
        dh.qSlot[n3] = by2;
        dh.qType[n3] = by3;
        dh.qTime[n3] = l3 + l2;
        dh.qActive[n3] = 1;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void tickDelayedCast() {
        if (damage) {
            long l2 = System.currentTimeMillis();
            for (int i2 = 0; i2 < 4; ++i2) {
                if (qActive[i2] != 1 || l2 < qTime[i2]) continue;
                if (qType[i2] == 1) {
                    q.a().a(qVec[i2], qSlot[i2]);
                } else {
                    q.a().b(qVec[i2], qSlot[i2]);
                }
                dh.qActive[i2] = 0;
                dh.qVec[i2] = null;
                dh.d();
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void a(fa fa2, et et2, int n2, byte by2) {
        if (et2 == null) return;
        if (et2.c() <= 0) {
            return;
        }
        if (n2 > ct.a[fa2.bx].length - 1) return;
        this.g = by2;
        this.i = fa2;
        bf bf2 = (bf)et2.a(0);
        this.j = fa.a(bf2.a, bf2.b);
        this.o = et2;
        if (this.i == null || this.i.cF == 4 || this.j == null || this.j.cF == 4) {
            fa2.cz = -1;
            fa2.cQ = -1;
            fa2.cR = null;
            return;
        }
        this.k = fa2.cu == 9 ? ct.a[6][n2] : ct.a[fa2.bx][n2];
        this.n = n2;
        fa2.cz = n2;
        this.l = ct.d[this.k];
        this.m = ct.e[this.k];
        if (fa2.bx == 3) {
            this.l /= 2;
            this.m /= 2;
        }
        if (fa2 == cn.g) {
            this.d(ct.b(n2));
            return;
        }
        this.d(ct.c[this.k]);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b() {
        if (this.i == null || this.j == null) {
            this.i.cz = -1;
            this.i.cQ = -1;
            this.i.cR = null;
            return;
        }
        this.i.bf = this.i.aY;
        this.i.bg = this.i.aZ;
        this.i.bb = 0;
        this.i.bc = 0;
        this.i.t();
        this.i.dg.a(this.l);
        this.i.cz = -1;
        this.i.cG = this.k == 53 ? 1 : ct.a(this.i, this.j);
        this.g();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void c() {
        if (this.i != null && this.j != null) {
            if (this.i.cu == 9) {
                if (this.g <= -1) return;
                cn.a(ct.f[this.k], this.i.ct, this.i.cu, this.o, (byte)ct.b[this.g][this.n], 500);
                ((s)this.i).a((byte)4);
                return;
            }
        } else {
            this.i.cz = -1;
            this.i.cQ = -1;
            this.i.cR = null;
            return;
        }
        if (this.i.cP != this.m) return;
        if (this.i == cn.g) {
            Object object = ct.c(this.n);
            if (fu.ak - q > (long)p) {
                p = ((ew)object).j;
                q = fu.ak;
                this.o = object = cn.g.a(this.n, this.j);
                if (this.g > -1) {
                    q.a().a((byte)this.n, this.j.cu, (et)object);
                } else {
                    byte by2 = damage;
                    if (by2 != 0) {
                        if (this.j.cu == by2) {
                            q.a().a((et)object, (byte)0);
                            q.a().a((et)object, this.getIndex());
                            dh.scheduleCast((et)object, this.getRandom12(), by2, 600);
                            dh.scheduleCast(dh.kodeNuklir_SDDE-372(), (byte)0, (byte)0, 100);
                        } else {
                            q.a().b((et)object, (byte)this.n);
                            dh.scheduleCast((et)object, this.getRandom(), (byte)0, 600);
                            dh.scheduleCast(dh.kodeNuklir_SDDE-372(), (byte)0, (byte)0, 100);
                        }
                    } else if (this.j.cu == 1) {
                        q.a().a((et)object, (byte)this.n);
                    } else if (this.j.cu == 0) {
                        q.a().b((et)object, (byte)this.n);
                    }
                }
            }
        }
        if (this.g > -1) {
            cn.a(ct.f[this.k], this.i.ct, this.i.cu, this.o, (byte)ct.b[this.g][this.n], 1250);
            return;
        }
        cn.a(ct.f[this.k], this.i.ct, this.i.cu, this.o);
    }
}

