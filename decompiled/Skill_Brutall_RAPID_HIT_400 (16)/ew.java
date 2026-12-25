/*
 * Decompiled with CFR 0.152.
 */
public final class ew {
    public static el a = new el();
    public int b;
    public String c;
    public String d;
    public byte e;
    public byte f;
    public byte g;
    public short h;
    public short i;
    public short j;
    public fd[] k;
    public byte l;
    private String[] m;

    public final void a(bx bx2, int n2, int n3, int n4) {
        fe fe2 = bk.h(((ew)((Object)fe2)).f);
        if (fe2.a != null) {
            bx2.a(fe2.a, n2, n3, 3);
            return;
        }
        bx2.a(cg.an, 0, fu.aj % 12 << 4, 16, 16, 0, n2, n3, 3);
    }

    public final String[] a() {
        block24: {
            if (this.m != null) break block24;
            if (cn.g.by < this.i) {
                String[] stringArray = o.j.a(this.d, fm.aU > 0 ? fm.aU - 10 : 126);
                this.m = new String[stringArray.length + 1];
                if (cn.g.by < this.i) {
                    this.m[0] = String.valueOf(df.bm) + df.ad + this.i;
                }
                int n2 = 1;
                while (n2 < this.m.length) {
                    this.m[n2] = stringArray[n2 - 1];
                    ++n2;
                }
            } else {
                String[] stringArray;
                int n3;
                int n4 = bq.I[this.b];
                if (n4 > 0) {
                    n4 += bq.J[this.b];
                }
                if ((n3 = n4 - 1) < 0) {
                    n3 = 0;
                }
                if (this.b == 0 || n3 >= 15) {
                    n3 = 0;
                }
                String[] stringArray2 = stringArray = this.k[n3];
                String[] stringArray3 = null;
                int n5 = 0;
                if (stringArray2.a > 0) {
                    ++n5;
                }
                if (stringArray2.h > 0) {
                    ++n5;
                }
                if (stringArray2.i > 0) {
                    ++n5;
                }
                if (stringArray2.b > 0) {
                    ++n5;
                }
                if (stringArray2.c > 0) {
                    ++n5;
                }
                if (stringArray2.d > 0) {
                    ++n5;
                }
                if (stringArray2.g > 0) {
                    ++n5;
                }
                stringArray3 = new String[n5];
                n5 = 0;
                if (stringArray2.a > 0) {
                    ++n5;
                    stringArray3[0] = String.valueOf(df.bn) + stringArray2.a;
                }
                if (stringArray2.g > 0) {
                    stringArray3[n5++] = String.valueOf(df.bo) + stringArray2.g / 1000 + "s";
                }
                if (stringArray2.h > 0) {
                    stringArray3[n5++] = String.valueOf(df.bp) + stringArray2.h / 1000 + "s";
                }
                if (stringArray2.i > 0) {
                    stringArray3[n5++] = String.valueOf(df.bq) + stringArray2.i;
                }
                if (stringArray2.b > 0) {
                    stringArray3[n5++] = String.valueOf(df.br) + stringArray2.b / 1000 + "s";
                }
                if (stringArray2.c > 0) {
                    stringArray3[n5++] = String.valueOf(df.bs) + stringArray2.c / 10 + "%";
                }
                if (stringArray2.d > 0) {
                    stringArray3[n5] = String.valueOf(df.bt) + stringArray2.d / 10 + "%";
                }
                stringArray2 = stringArray3;
                String[] stringArray4 = this.a(n3, bq.I[this.b] == 0);
                int n6 = stringArray2.length + stringArray4.length + stringArray.k.length;
                this.m = new String[n6];
                n6 = 0;
                n5 = 0;
                while (n5 < stringArray4.length) {
                    this.m[n6] = stringArray4[n5];
                    ++n6;
                    ++n5;
                }
                n5 = 0;
                while (n5 < stringArray2.length) {
                    this.m[n6] = stringArray2[n5];
                    ++n6;
                    ++n5;
                }
                n5 = 0;
                while (n5 < stringArray.k.length) {
                    this.m[n6] = String.valueOf(bw.d[stringArray.k[n5].a]) + ": " + bw.a((int)bw.f[stringArray.k[n5].a], stringArray.k[n5].b);
                    ++n6;
                    ++n5;
                }
            }
        }
        return this.m;
    }

    private String[] a(int n2, boolean bl2) {
        String[] stringArray = null;
        int n3 = 0;
        String[] stringArray2 = o.j.a(this.d, fm.aU > 0 ? fm.aU - 10 : 126);
        n3 = 0 + (stringArray2.length + 1);
        if (bl2) {
            ++n3;
        } else if (bq.I[this.b] < 10 && this.b != 0) {
            ++n3;
        }
        if (this.e == 1) {
            ++n3;
        }
        if (this.k[n2].f > 0) {
            ++n3;
        }
        stringArray = new String[n3];
        n3 = 0;
        if (bl2) {
            stringArray[0] = df.bl;
            ++n3;
        } else if (bq.I[this.b] < 10 && this.b != 0) {
            stringArray[0] = String.valueOf(df.dO) + this.k[n2].e;
            ++n3;
        }
        String string = "[" + df.bC + df.bA + "]";
        if (this.e == 1) {
            string = "[" + df.bC + df.bz + "]";
        } else if (this.e == 2) {
            string = "[" + df.bC + df.bB + "]";
        }
        stringArray[n3] = string;
        ++n3;
        int n4 = 0;
        while (n4 < stringArray2.length) {
            stringArray[n3] = stringArray2[n4];
            ++n3;
            ++n4;
        }
        if (this.e == 1) {
            String string2 = String.valueOf(df.cN) + " : ";
            switch (this.g) {
                case 0: {
                    string2 = String.valueOf(string2) + df.bw;
                    break;
                }
                case 1: {
                    string2 = String.valueOf(string2) + df.bv;
                    break;
                }
                case 2: {
                    string2 = String.valueOf(string2) + df.bx;
                    break;
                }
                case 3: {
                    string2 = String.valueOf(string2) + df.by;
                }
            }
            stringArray[n3++] = string2;
        }
        if (this.k[n2].f > 0) {
            stringArray[n3] = String.valueOf(df.bu) + this.k[n2].f;
        }
        return stringArray;
    }

    public static void b() {
        int n2 = 0;
        while (n2 < y.a.c()) {
            ew ew2 = (ew)y.a.a(n2);
            ((ew)y.a.a(n2)).m = null;
            ++n2;
        }
    }
}

