/*
 * Decompiled with CFR 0.152.
 */
public class bg
extends aw {
    public static final int aB = 8;
    public static final int aC = 67;

    public bg(int n2, int n3, String string, String string2, int n4, int n5, long l2, byte by2, byte by3, byte by4, byte by5) {
        this.V = n2;
        this.t = n3;
        this.g = string;
        this.O = by2;
        this.N = n4;
        this.u = n5;
        this.q = l2;
        this.Z = by3;
        this.y = by4;
        this.z = by5;
        this.a(string2);
        this.D = 0;
    }

    public bg l() {
        bg bg2 = new bg();
        bg2.V = this.V;
        bg2.t = this.t;
        bg2.g = this.g;
        bg2.O = this.O;
        bg2.N = this.N;
        bg2.u = this.u;
        bg2.q = this.q;
        bg2.Z = this.Z;
        bg2.y = this.Z;
        bg2.z = this.Z;
        if (this.h != null) {
            bg2.a(this.h);
        }
        this.D = 0;
        return bg2;
    }

    public void a(String string) {
        super.a(string);
    }

    public bg() {
    }

    public bg m() {
        bg bg2 = new bg();
        bg2.i = this.i;
        bg2.g = this.g;
        bg2.t = this.t;
        bg2.V = this.V;
        bg2.A = this.A;
        bg2.U = this.U;
        bg2.T = this.T;
        bg2.u = this.u;
        bg2.j = this.j;
        bg2.ab = this.ab;
        bg2.v = this.v;
        bg2.q = this.q;
        bg2.ac = this.ac;
        bg2.y = this.y;
        bg2.z = this.z;
        bg2.p = this.p;
        bg2.C = this.C;
        bg2.E = this.E;
        bg2.N = this.N;
        bg2.Z = this.Z;
        bg2.j = this.j;
        bg2.D = this.D;
        bg2.L = new String[]{"", ""};
        return bg2;
    }

    public static bg a(int n2, String string, int n3, byte by2, int n4, int n5, int n6, bf[] bfArray, int n7, boolean bl2, short s2, long l2, short s3, byte by3, byte by4, int n8, byte by5, byte by6) {
        return new bg(n2, string, n3, by2, n4, n5, n6, bfArray, n7, bl2, s2, l2, s3, by3, by4, n8, by5, by6);
    }

    public static bg a(int n2, String string, int n3, byte by2, int n4, int n5, int n6, bf[] bfArray, int n7, boolean bl2, short s2, long l2, short s3, byte by3, byte by4, int n8, byte by5, byte by6, int n9, long l3) {
        return new bg(n2, string, n3, by2, n4, n5, n6, bfArray, n7, bl2, s2, l2, s3, by3, by4, n8, by5, by6, n9, l3);
    }

    public bg(int n2, String string, int n3, byte by2, int n4, int n5, int n6, bf[] bfArray, int n7, boolean bl2, short s2, long l2, short s3, byte by3, byte by4, int n8, byte by5, byte by6, int n9, long l3) {
        this.i = string;
        this.g = string;
        this.t = n3;
        this.V = n2;
        this.A = by2;
        if (this.A > 0) {
            this.g = this.g + " +" + this.A;
        }
        this.U = n4;
        this.T = n5;
        this.u = n6;
        this.j = bfArray;
        this.ab = n7;
        this.v = s2;
        this.q = l2;
        this.ac = s3;
        this.y = by3;
        this.z = by4;
        this.p = n8;
        this.C = by6;
        this.H = n9;
        this.I = l3;
        this.E = n8 > 0 ? eq.au : 0L;
        this.Z = by5;
        if (this.j != null && this.j.length > 0 || this.q > 0L || this.E > 0L) {
            if (this.j != null && this.j.length > 0) {
                bfArray = ez.a(bfArray);
            }
            if (!bl2) {
                this.h();
            } else {
                this.g();
            }
        }
        this.D = (byte)10;
    }

    public bg(int n2, String string, int n3, byte by2, int n4, int n5, int n6, bf[] bfArray, int n7, boolean bl2, short s2, long l2, short s3, byte by3, byte by4, int n8, byte by5, byte by6) {
        this.i = string;
        this.g = string;
        this.t = n3;
        this.V = n2;
        this.A = by2;
        if (this.A > 0) {
            this.g = this.g + " +" + this.A;
        }
        this.U = n4;
        this.T = n5;
        this.u = n6;
        this.j = bfArray;
        this.ab = n7;
        this.v = s2;
        this.q = l2;
        this.ac = s3;
        this.y = by3;
        this.z = by4;
        this.p = n8;
        this.C = by6;
        this.E = n8 > 0 ? eq.au : 0L;
        this.Z = by5;
        if (this.j != null && this.j.length > 0 || this.q > 0L || this.E > 0L) {
            if (this.j != null && this.j.length > 0) {
                bfArray = ez.a(bfArray);
            }
            if (!bl2) {
                this.h();
            } else {
                this.g();
            }
        }
        this.D = (byte)10;
        this.L = new String[]{"", ""};
    }

    public static bg a(int n2, String string, int n3, byte by2, int n4, bf[] bfArray, boolean bl2, short s2, long l2, byte by3, byte by4, byte by5) {
        return new bg(n2, string, n3, by2, n4, bfArray, bl2, s2, l2, by3, by4, by5);
    }

    public static bg a(int n2, String string, byte by2, short s2, byte by3, byte[] byArray, long[] lArray, String[] stringArray, String[] stringArray2, byte[] byArray2) {
        int n3;
        bg bg2 = new bg();
        bg2.V = n2;
        bg2.v = (short)n2;
        bg2.g = string;
        bg2.t = s2;
        bg2.ae = by2;
        bg2.af = by3;
        bg2.u = 11;
        bg2.q = 0L;
        int n4 = lArray == null ? 0 : lArray.length;
        int n5 = stringArray2 == null ? 0 : stringArray2.length;
        bg2.k = new String[n4 + n5];
        bg2.m = new int[n4 + n5];
        bg2.s = 60;
        int n6 = m.s.a(string);
        if (n6 > bg2.s - 10) {
            bg2.s = n6 + 10;
        }
        for (int i2 = 0; i2 < n4; ++i2) {
            bg2.k[i2] = fq.bt + ": " + bg.a(lArray[i2]) + " " + stringArray[i2];
            n3 = 2;
            if (byArray[i2] == 1) {
                n3 = 5;
            } else if (byArray[i2] == 2) {
                n3 = 4;
            }
            bg2.m[i2] = n3;
            if (lArray[i2] <= bg2.q) continue;
            bg2.q = lArray[i2];
        }
        String string2 = "";
        for (n3 = 0; n3 < n5; ++n3) {
            bg2.k[n4 + n3] = stringArray2[n3];
            int n7 = byArray2[n3];
            if (n7 < 0 || n7 > 8) {
                n7 = 0;
            }
            bg2.m[n4 + n3] = n7;
            string2 = string2 + (n3 > 0 ? ", " : "") + stringArray2[n3];
        }
        bg2.ag = string2;
        for (n3 = 0; n3 < bg2.k.length; ++n3) {
            n6 = m.w.a(bg2.k[n3]);
            if (n6 <= bg2.s - 10) continue;
            bg2.s = n6 + 10;
        }
        bg2.l = null;
        bg2.n = null;
        return bg2;
    }

    public bg(int n2, String string, int n3, byte by2, int n4, bf[] bfArray, boolean bl2, short s2, long l2, byte by3, byte by4, byte by5) {
        this.g = string;
        this.t = n3;
        this.V = n2;
        this.A = by2;
        this.u = n4;
        this.j = bfArray;
        this.v = s2;
        this.q = l2;
        this.Z = by3;
        this.y = by4;
        this.z = by5;
        if (this.j != null) {
            bfArray = ez.a(bfArray);
            this.o();
        }
        this.D = 1;
    }

    public bg(int n2, long l2) {
        this.V = n2;
        this.q = l2;
        this.Z = 1;
        this.u = 8;
        this.g = fq.fu;
        this.a(fq.fv);
        this.D = 1;
    }

    public static bg b(int n2, String string, int n3, int n4, long l2, byte by2, String string2, int n5, byte by3, short s2, byte by4, byte by5) {
        return new bg(n2, string, n3, n4, l2, by2, string2, n5, by3, s2, by4, by5);
    }

    public bg n() {
        bg bg2 = new bg();
        bg2.g = this.g;
        bg2.t = this.t;
        bg2.V = this.V;
        bg2.u = this.u;
        bg2.q = this.q;
        bg2.Z = this.Z;
        bg2.Y = this.Y;
        bg2.y = this.y;
        bg2.z = this.z;
        bg2.h = this.h;
        bg2.B = this.B;
        if (this.h != null) {
            bg2.a(this.h);
        }
        bg2.D = (byte)2;
        return bg2;
    }

    public bg(int n2, String string, int n3, int n4, long l2, byte by2, String string2, int n5, byte by3, short s2, byte by4, byte by5) {
        this.g = string;
        this.t = n3;
        this.V = n2;
        this.u = n4;
        this.q = l2;
        this.Z = by2;
        this.Y = n5;
        this.N = s2;
        this.y = by4;
        this.z = by5;
        this.h = string2;
        this.B = by3;
        if (string2 != null) {
            this.a(string2);
        }
        this.D = (byte)2;
    }

    public bg(int n2, String string, int n3, String string2, byte by2, byte by3) {
        this.V = n2;
        this.t = n2;
        this.g = string;
        this.N = n3;
        this.u = 5;
        this.y = by2;
        this.z = by3;
        this.a(string2);
        this.D = (byte)3;
    }

    public bg(int n2, String string, int n3, int n4, byte by2, String string2, bf[] bfArray, byte by3, byte by4, short s2, byte by5, byte by6, byte by7) {
        this.V = n2;
        this.g = string;
        this.N = n3;
        this.t = n4;
        this.u = by2;
        this.U = by3;
        this.j = bfArray;
        this.T = by4;
        this.ac = s2;
        this.y = by6;
        this.z = by7;
        this.A = by5;
        if (this.A > 0) {
            this.g = this.g + " +" + this.A;
        }
        if (string2 != null) {
            this.a(string2);
        } else {
            this.h();
        }
        this.D = (byte)4;
    }

    public bg(String string, int n2, int n3, byte by2, byte by3, byte by4) {
        this.U = by4;
        this.g = string;
        this.N = n3;
        this.t = n2;
        this.u = by2;
        this.A = by3;
        if (this.A > 0) {
            this.g = this.g + " +" + this.A;
        }
    }

    public void o() {
        int n2;
        if (this.g == null) {
            this.g = null;
            return;
        }
        int n3 = this.j.length;
        this.k = new String[n3];
        this.m = new int[n3];
        int n4 = m.s.a(this.g);
        if (n4 > this.s - 10) {
            this.s = n4 + 10;
        }
        for (n2 = 0; n2 < n3; ++n2) {
            bf bf2 = this.j[n2];
            this.k[n2] = aw.d[bf2.a] + ": " + aw.a((int)aw.f[bf2.a], bf2.b);
            this.m[n2] = aw.e[bf2.a];
            n4 = m.w.a(this.k[n2]);
            if (n4 <= this.s - 10) continue;
            this.s = n4 + 10;
        }
        n2 = 0;
        if (++n2 > 0) {
            this.l = new String[n2];
            this.n = new int[n2];
            n2 = 0;
            if (this.q > 0L) {
                this.l[n2] = fq.bt + ": " + this.q + this.j();
                this.n[n2] = 2;
                ++n2;
            } else {
                this.l[n2] = fq.ex;
                this.n[n2] = 2;
                ++n2;
            }
        } else {
            this.l = null;
            this.n = null;
        }
    }

    public static String a(long l2) {
        String string = "" + l2;
        int n2 = string.length() / 3;
        if (string.length() % 3 == 0) {
            --n2;
        }
        for (int i2 = 0; i2 < n2; ++i2) {
            int n3 = string.length() - (i2 + 1) * 3 - i2;
            string = string.substring(0, n3) + "." + string.substring(n3, string.length());
        }
        return string;
    }

    public static String g(int n2) {
        if (n2 % 100 == 0) {
            return n2 / 100 + "";
        }
        if (n2 % 10 == 0) {
            return n2 / 100 + "." + n2 % 100 / 10;
        }
        return n2 / 100 + "." + n2 % 100 / 10 + "" + n2 % 10;
    }

    public void a(n n2) {
    }

    public void a(n n2, int n3, int n4, int n5) {
    }

    public void a(n n2, int n3, int n4, int n5, int n6, int n7) {
        super.a(n2, n3, n4, n5, n6, n7);
    }

    public void d(n n2, int n3, int n4, int n5, int n6, int n7) {
        super.b(n2, n3, n4, n5, n6, n7);
    }

    public void c(n n2, int n3, int n4, int n5, int n6, int n7) {
        super.c(n2, n3, n4, n5, n6, n7);
    }

    public static void a(byte by2, boolean bl2) {
        fw fw2 = null;
        if (by2 == 0) {
            fw2 = cl.z[cl.d][4];
        } else if (by2 == 1) {
            fw2 = cl.z[cl.d][3];
        }
        if (fw2 == null || fw2.c != fw.e) {
            fw2 = new fw();
            fw2.c = fw.e;
        }
        for (int i2 = 0; i2 < aw.ai.a(); ++i2) {
            bg bg2 = (bg)aw.ai.a(i2);
            if (bg2.u != 4 || bg2.O != by2 || !(fw2.a < bg2.V && bl2 || fw2.a > bg2.V && !bl2) && fw2.c != fw.e) continue;
            fw2.a(bg2.V, fw.g, by2);
        }
    }

    public void a(byte by2) {
        this.G = by2;
    }

    public void b(byte by2) {
        this.J = by2;
    }

    public boolean k() {
        return this.u == 7 && bi.c(this.V);
    }
}

