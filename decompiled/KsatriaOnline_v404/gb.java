/*
 * Decompiled with CFR 0.152.
 */
public class gb {
    public static o a = new o();
    public int b;
    public String c;
    public String d;
    public byte e;
    public byte f;
    public byte g;
    public byte h;
    public short i;
    public short j;
    public short k;
    public fy[] l;
    public static final byte m = 0;
    public static final byte n = 1;
    public static final byte o = 2;
    public static final byte p = 0;
    public static final byte q = 1;
    public static final byte r = 2;
    public static final byte s = 3;
    public byte t;
    public String[] u;

    public void a() {
    }

    public void a(n n2, int n3, int n4, int n5) {
        fi fi2 = ca.h(this.f);
        if (fi2.a != null) {
            n2.a(fi2.a, n3, n4, n5, true);
        } else {
            n2.a(ey.hi, 0, eq.at % 12 * 16, 16, 16, 0, n3, n4, n5, true);
        }
    }

    public void b(n n2, int n3, int n4, int n5) {
        fi fi2 = ca.h(this.f);
        if (fi2.a != null) {
            n2.a(fi2.a, 1, 1, 18, 18, 0, n3, n4, n5, false);
        } else {
            n2.a(ey.hi, 0, eq.at % 12 * 16, 16, 16, 0, n3, n4, n5, false);
        }
    }

    public String[] b() {
        block10: {
            if (this.u != null) break block10;
            if (cx.g.bM < this.j) {
                String[] stringArray = m.x.b(this.d, dw.al > 0 ? dw.al - 10 : 126);
                this.u = new String[stringArray.length + 1];
                if (cx.g.bM < this.j) {
                    this.u[0] = fq.bF + fq.ai + this.j;
                }
                for (int i2 = 1; i2 < this.u.length; ++i2) {
                    this.u[i2] = stringArray[i2 - 1];
                }
            } else {
                int n2;
                int n3;
                int n4 = cl.N[this.b];
                if (n4 > 0) {
                    n4 += cl.O[this.b];
                }
                if ((n3 = n4 - 1) < 0) {
                    n3 = 0;
                }
                if (this.b == 0 || n3 >= 15) {
                    n3 = 0;
                }
                fy fy2 = this.l[n3];
                String[] stringArray = fy2.b();
                String[] stringArray2 = this.a(n3, cl.N[this.b] == 0);
                int n5 = stringArray.length + stringArray2.length + fy2.k.length;
                this.u = new String[n5];
                n5 = 0;
                for (n2 = 0; n2 < stringArray2.length; ++n2) {
                    this.u[n5] = stringArray2[n2];
                    ++n5;
                }
                for (n2 = 0; n2 < stringArray.length; ++n2) {
                    this.u[n5] = stringArray[n2];
                    ++n5;
                }
                for (n2 = 0; n2 < fy2.k.length; ++n2) {
                    this.u[n5] = aw.d[fy2.k[n2].a] + ": " + aw.a((int)aw.f[fy2.k[n2].a], fy2.k[n2].b);
                    ++n5;
                }
            }
        }
        return this.u;
    }

    public String[] a(int n2, boolean bl2) {
        String[] stringArray = null;
        int n3 = 0;
        String[] stringArray2 = m.x.b(this.d, dw.al > 0 ? dw.al - 10 : 126);
        n3 += stringArray2.length + 1;
        if (bl2) {
            ++n3;
        } else if (cl.N[this.b] < 10 && this.b != 0) {
            ++n3;
        }
        if (this.e == 1) {
            ++n3;
        }
        if (this.l[n2].f > 0) {
            ++n3;
        }
        stringArray = new String[n3];
        n3 = 0;
        if (bl2) {
            stringArray[n3] = fq.bE;
            ++n3;
        } else if (cl.N[this.b] < 10 && this.b != 0) {
            stringArray[n3] = fq.eH + this.l[n2].e;
            ++n3;
        }
        String string = "[" + fq.bX + fq.bV + "]";
        if (this.e == 1) {
            string = "[" + fq.bX + fq.bU + "]";
        } else if (this.e == 2) {
            string = "[" + fq.bX + fq.bW + "]";
        }
        stringArray[n3] = string;
        ++n3;
        for (int i2 = 0; i2 < stringArray2.length; ++i2) {
            stringArray[n3] = stringArray2[i2];
            ++n3;
        }
        if (this.e == 1) {
            String string2 = fq.dw + " : ";
            switch (this.g) {
                case 0: {
                    string2 = string2 + fq.bR;
                    break;
                }
                case 1: {
                    string2 = string2 + fq.bQ;
                    break;
                }
                case 2: {
                    string2 = string2 + fq.bS;
                    break;
                }
                case 3: {
                    string2 = string2 + fq.bT;
                }
            }
            stringArray[n3++] = string2;
        }
        if (this.l[n2].f > 0) {
            stringArray[n3++] = fq.bO + this.l[n2].f;
        }
        return stringArray;
    }

    public static void c() {
        for (int i2 = 0; i2 < em.bd.a(); ++i2) {
            gb gb2 = (gb)em.bd.a(i2);
            gb2.u = null;
        }
    }
}

