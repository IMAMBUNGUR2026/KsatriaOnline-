/*
 * Decompiled with CFR 0.152.
 */
public final class j
extends bw {
    public j(int n2, int n3, String string, String string2, int n4, int n5, long l2, byte by2, byte by3, byte by4, byte by5) {
        this.O = n2;
        this.t = n3;
        this.g = string;
        this.L = by2;
        this.K = n4;
        this.u = n5;
        this.q = l2;
        this.Q = by3;
        this.x = by4;
        this.y = by5;
        String string3 = string2;
        j j2 = this;
        super.a(string3);
        this.C = 0;
    }

    public final void a(String string) {
        super.a(string);
    }

    public j() {
    }

    public static j a(int n2, String string, int n3, byte by2, int n4, int n5, int n6, cz[] czArray, int n7, boolean bl2, short s2, long l2, short s3, byte by3, byte by4, int n8, byte by5, byte by6) {
        return new j(n2, string, n3, by2, n4, n5, n6, czArray, n7, false, s2, l2, s3, by3, by4, n8, by5, by6);
    }

    public j(int n2, String string, int n3, byte by2, int n4, int n5, int n6, cz[] czArray, int n7, boolean bl2, short s2, long l2, short s3, byte by3, byte by4, int n8, byte by5, byte by6, int n9, long l3) {
        this.i = string;
        this.g = string;
        this.t = n3;
        this.O = n2;
        this.z = by2;
        if (this.z > 0) {
            this.g = String.valueOf(this.g) + " +" + this.z;
        }
        this.N = n4;
        this.M = n5;
        this.u = n6;
        this.j = czArray;
        this.R = n7;
        this.v = s2;
        this.q = l2;
        this.S = s3;
        this.x = by3;
        this.y = by4;
        this.p = n8;
        this.B = by6;
        this.F = n9;
        this.G = l3;
        this.D = n8 > 0 ? fu.ak : 0L;
        this.Q = by5;
        if (this.j != null && this.j.length > 0 || this.q > 0L || this.D > 0L) {
            if (this.j != null && this.j.length > 0) {
                ak.a(czArray);
            }
            if (!bl2) {
                this.d();
            } else {
                this.c();
            }
        }
        this.C = (byte)10;
    }

    public j(int n2, String string, int n3, byte by2, int n4, int n5, int n6, cz[] czArray, int n7, boolean bl2, short s2, long l2, short s3, byte by3, byte by4, int n8, byte by5, byte by6) {
        this.i = string;
        this.g = string;
        this.t = n3;
        this.O = n2;
        this.z = by2;
        if (this.z > 0) {
            this.g = String.valueOf(this.g) + " +" + this.z;
        }
        this.N = n4;
        this.M = n5;
        this.u = n6;
        this.j = czArray;
        this.R = n7;
        this.v = s2;
        this.q = l2;
        this.S = s3;
        this.x = by3;
        this.y = by4;
        this.p = n8;
        this.B = by6;
        this.D = n8 > 0 ? fu.ak : 0L;
        this.Q = by5;
        if (this.j != null && this.j.length > 0 || this.q > 0L || this.D > 0L) {
            if (this.j != null && this.j.length > 0) {
                ak.a(czArray);
            }
            if (!bl2) {
                this.d();
            } else {
                this.c();
            }
        }
        this.C = (byte)10;
        this.I = new String[]{"", ""};
    }

    public j(int n2, String string, int n3, byte by2, int n4, cz[] czArray, short s2, long l2, byte by3, byte by4, byte by5) {
        this.g = string;
        this.t = n3;
        this.O = n2;
        this.z = by2;
        this.u = n4;
        this.j = czArray;
        this.v = s2;
        this.q = l2;
        this.Q = by3;
        this.x = by4;
        this.y = by5;
        if (this.j != null) {
            ak.a(czArray);
            j j2 = this;
            if (j2.g == null) {
                j2.g = null;
            } else {
                int n5 = j2.j.length;
                j2.k = new String[n5];
                j2.m = new int[n5];
                n3 = o.f.a(j2.g);
                if (n3 > j2.s - 10) {
                    j2.s = n3 + 10;
                }
                by2 = 0;
                while (by2 < n5) {
                    cz cz2 = j2.j[by2];
                    j2.k[by2] = String.valueOf(bw.d[cz2.a]) + ": " + bw.a((int)bw.f[cz2.a], cz2.b);
                    j2.m[by2] = bw.e[cz2.a];
                    n3 = o.i.a(j2.k[by2]);
                    if (n3 > j2.s - 10) {
                        j2.s = n3 + 10;
                    }
                    by2 = (byte)(by2 + 1);
                }
                j2.l = new String[1];
                j2.n = new int[1];
                if (j2.q > 0L) {
                    j2.l[0] = String.valueOf(df.bb) + ": " + j2.q + j2.e();
                    j2.n[0] = 2;
                } else {
                    j2.l[0] = df.dL;
                    j2.n[0] = 2;
                }
            }
        }
        this.C = 1;
    }

    public j(int n2, long l2) {
        this.O = n2;
        this.q = l2;
        this.Q = 1;
        this.u = 8;
        this.g = df.ez;
        String string = df.eA;
        j j2 = this;
        super.a(string);
        this.C = 1;
    }

    public static j a(int n2, String string, int n3, int n4, long l2, byte by2, String string2, int n5, byte by3, short s2, byte by4, byte by5) {
        return new j(n2, string, n3, 7, l2, by2, string2, n5, by3, s2, by4, by5);
    }

    private j(int n2, String string, int n3, int n4, long l2, byte by2, String string2, int n5, byte by3, short s2, byte by4, byte by5) {
        this.g = string;
        this.t = n3;
        this.O = n2;
        this.u = n4;
        this.q = l2;
        this.Q = by2;
        this.P = n5;
        this.K = s2;
        this.x = by4;
        this.y = by5;
        this.h = string2;
        this.A = by3;
        if (string2 != null) {
            string = string2;
            j j2 = this;
            super.a(string);
        }
        this.C = (byte)2;
    }

    public j(int n2, String string, int n3, String string2, byte by2, byte by3) {
        this.O = n2;
        this.t = n2;
        this.g = string;
        this.K = n3;
        this.u = 5;
        this.x = by2;
        this.y = by3;
        string = string2;
        j j2 = this;
        super.a(string);
        this.C = (byte)3;
    }

    public j(int n2, String string, int n3, int n4, byte by2, String string2, cz[] czArray, byte by3, byte by4, short s2, byte by5, byte by6, byte by7) {
        this.O = n2;
        this.g = string;
        this.K = n3;
        this.t = n4;
        this.u = by2;
        this.N = by3;
        this.j = czArray;
        this.M = by4;
        this.S = s2;
        this.x = 0;
        this.y = 0;
        this.z = by5;
        if (this.z > 0) {
            this.g = String.valueOf(this.g) + " +" + this.z;
        }
        if (string2 != null) {
            this.a(string2);
        } else {
            this.d();
        }
        this.C = (byte)4;
    }

    public j(String string, int n2, int n3, byte by2, byte by3, byte by4) {
        this.N = by4;
        this.g = string;
        this.K = n3;
        this.t = n2;
        this.u = by2;
        this.z = by3;
        if (this.z > 0) {
            this.g = String.valueOf(this.g) + " +" + this.z;
        }
    }

    public static String a(long l2) {
        String string = "" + l2;
        int n2 = string.length() / 3;
        if (string.length() % 3 == 0) {
            --n2;
        }
        int n3 = 0;
        while (n3 < n2) {
            int n4 = string.length() - (n3 + 1) * 3 - n3;
            string = String.valueOf(string.substring(0, n4)) + "." + string.substring(n4, string.length());
            ++n3;
        }
        return string;
    }

    public static String a(int n2) {
        if (n2 % 100 == 0) {
            return String.valueOf(n2 / 100);
        }
        if (n2 % 10 == 0) {
            return String.valueOf(n2 / 100) + "." + n2 % 100 / 10;
        }
        return String.valueOf(n2 / 100) + "." + n2 % 100 / 10 + n2 % 10;
    }

    public final void a(bx bx2, int n2, int n3, int n4, int n5, int n6) {
        super.a(bx2, n2, n3, n4, n5, n6);
    }

    public final void b(bx bx2, int n2, int n3, int n4, int n5, int n6) {
        super.a(bx2, n2, n3, 21, 1);
    }

    public final void c(bx bx2, int n2, int n3, int n4, int n5, int n6) {
        super.c(bx2, n2, n3, n4, n5, n6);
    }

    public static void a(byte by2, boolean bl2) {
        ao ao2 = null;
        if (by2 == 0) {
            ao2 = bq.w[bq.d][4];
        } else if (by2 == 1) {
            ao2 = bq.w[bq.d][3];
        }
        if (ao2 == null || ao2.b != ao.d) {
            ao2 = new ao();
            new ao().b = ao.d;
        }
        int n2 = 0;
        while (n2 < bw.V.c()) {
            j j2 = (j)bw.V.a(n2);
            if (j2.u == 4 && j2.L == by2 && (ao2.a < j2.O && bl2 || ao2.a > j2.O && !bl2 || ao2.b == ao.d)) {
                ao2.a(j2.O, ao.f, by2);
            }
            ++n2;
        }
    }
}

