/*
 * Decompiled with CFR 0.152.
 */
public final class i
extends dy {
    public static byte[][] a;
    private long z;
    private int A;
    private int B;
    private boolean C = true;
    private int D;
    private int E;
    private int F;
    private int G;
    private int H;
    private int I;
    private int J;
    private int K;
    private int L;
    private int[][] M;
    private int N;
    private int O;
    private int P;
    public static byte b;
    public static int[][] c;
    private int[] Q;
    private static int[][] R;
    private int S;
    private int T;
    private int U;
    private byte V;
    private et W = new et("EffectSkill VecEff");
    private et X = new et("EffectSkill VecSubEff");
    private byte[] Y;
    private byte[] Z;
    private byte[] aa;
    private int ab;
    private int ac;
    private int ad;
    private int ae;
    private fa af;
    private et ag;
    private boolean ah;
    private boolean ai;
    private int aj;
    private int ak;
    private int al;
    private int am;
    private int an;
    private byte[] ao;
    private int[] ap;
    private int aq;
    private int ar;
    private int as;
    private static int[][] at;
    private static int[][] au;
    private byte av;
    private int aw;
    private int ax;
    private int ay;
    private int[] az;
    private byte aA;
    private int[] aB;
    private int aC;
    private int aD;
    private boolean aE;
    private int aF;
    private int aG;

    static {
        byte[][] byArrayArray = new byte[5][];
        byte[] byArray = new byte[9];
        byArray[3] = 1;
        byArray[4] = 1;
        byArray[5] = 1;
        byArray[6] = 2;
        byArray[7] = 2;
        byArray[8] = 2;
        byArrayArray[0] = byArray;
        byte[] byArray2 = new byte[9];
        byArray2[3] = 1;
        byArray2[4] = 1;
        byArray2[5] = 1;
        byArray2[6] = 2;
        byArray2[7] = 2;
        byArray2[8] = 2;
        byArrayArray[1] = byArray2;
        byte[] byArray3 = new byte[9];
        byArray3[3] = 1;
        byArray3[4] = 1;
        byArray3[5] = 1;
        byArray3[6] = 2;
        byArray3[7] = 2;
        byArray3[8] = 2;
        byArrayArray[2] = byArray3;
        byte[] byArray4 = new byte[9];
        byArray4[3] = 1;
        byArray4[4] = 1;
        byArray4[5] = 1;
        byArray4[6] = 2;
        byArray4[7] = 2;
        byArray4[8] = 2;
        byArrayArray[3] = byArray4;
        byte[] byArray5 = new byte[9];
        byArray5[3] = 1;
        byArray5[4] = 1;
        byArray5[5] = 1;
        byArray5[6] = 2;
        byArray5[7] = 2;
        byArray5[8] = 2;
        byArrayArray[4] = byArray5;
        a = new byte[][]{new byte[0], {5, 5, 4}, {9, 9, 4}, {20, 20, 4}, {32, 32, 5}, {7, 7, 4}, {8, 8, 4}, {25, 25, 2}, {22, 30, 4}, {14, 15, 4}, {8, 8, 4}, {24, 19, 3}, {19, 13, 3}, {24, 24, 3}, {32, 32, 6}, {36, 30, 3}, {23, 32, 8}, {20, 20, 4}, {32, 32, 2}, {41, 17, 3}, {32, 14, 3}, {48, 48, 3}, {21, 34, 3}, {12, 12, 5}, {38, 38, 3}, new byte[0], {36, 30, 3}, {32, 31, 3}, {12, 12, 4}, {40, 31, 3}, {20, 18, 3}, {12, 13, 4}, {14, 14, 4}, {30, 37, 3}, new byte[0], new byte[0], {37, 40, 4}, {50, 24, 4}, {9, 12, 3}, new byte[0], {23, 33, 2}, {32, 32, 3}, {24, 24, 5}, new byte[0], new byte[0], {14, 11, 3}, new byte[0], {15, 15, 3}, {14, 11, 3}, new byte[0], {24, 35, 3}, {70, 70, 3}, {50, 46, 4}, {62, 64, 3}, {38, 38, 4}, new byte[0], {10, 10, 2}, {25, 25, 3}, {32, 32, 4}, {32, 32, 4}, {30, 32, 4}, {50, 50, 4}, new byte[0], {46, 50, 4}, new byte[0], {42, 27, 6}, {5, 5, 4}, {59, 17, 1}, {17, 23, 4}, new byte[0], {50, 50, 4}, {31, 31, 2}, {34, 38, 3}, new byte[0], {21, 17, 9}, {32, 22, 3}, new byte[0], new byte[0], new byte[0], new byte[0], {10, 10, 18}, {17, 10, 3}, new byte[0], {27, 32, 3}, new byte[0], {19, 45, 1}, {50, 26, 3}, {24, 30, 5}, {32, 14, 3}, {32, 14, 3}, {24, 14, 3}, {8, 5, 2}, {16, 16, 3}, new byte[0], {30, 14, 2}, {25, 45, 1}, {53, 28, 3}, {12, 12, 3}, {14, 14, 4}, {14, 14, 4}, {14, 14, 4}, {14, 14, 4}, {14, 14, 4}, {12, 12, 5}, {12, 12, 5}, {12, 11, 4}, {50, 25, 4}, {50, 25, 4}, {50, 25, 4}, {50, 25, 4}, {50, 25, 4}, {32, 30, 6}, {28, 15, 4}, {88, 60, 3}, {31, 31, 2}, {16, 16, 3}, {7, 7, 4}, {19, 45, 1}, {55, 55, 3}, {55, 55, 3}, {55, 55, 3}, {55, 55, 3}, {24, 40, 3}, {13, 13, 3}, {59, 64, 4}, {25, 25, 3}, {13, 13, 3}, {36, 30, 4}, {53, 24, 4}, {44, 44, 4}, {50, 51, 4}, {40, 40, 4}, {31, 23, 3}, {26, 24, 3}, {32, 32, 4}, {32, 24, 3}, {29, 20, 3}, {32, 32, 6}, {22, 19, 8}, {23, 25, 3}, {16, 21, 3}, {8, 8, 4}, {20, 15, 2}, {30, 20, 3}, {64, 57, 4}, {20, 20, 3}, {24, 16, 3}, {30, 20, 3}, {22, 16, 3}, {25, 17, 3}, {30, 30, 4}, {30, 30, 4}, {16, 16, 2}, {7, 7, 4}, {9, 9, 4}, {13, 13, 5}, {7, 7, 4}, {9, 9, 4}, {13, 13, 5}, {7, 7, 4}, {9, 9, 4}, {13, 13, 5}, {16, 16, 4}, {13, 22, 1}};
        c = new int[][]{{-466912, -479160, -1}, {-9732096, -4133256, -1}};
        R = new int[][]{{-4898304, -479160, -1, -1}, {-532951, -479160, -1, -1}, {-7294728, -479160, -1, -1}, {-5207896, -479160, -1, -1}, {-131200, -3420104, -1, -1}};
        at = new int[][]{{4, 11, 11, 15, 10, 7, 5, 6, 4, 3, 11, 13, 13, 13, 12, 15}, {14, 14, 16, 15, 18, 20, 22, 22, 23, 21, 9, 11, 9, 10, 9, 9}};
        au = new int[][]{{11, 9, 11, 11, 13, 14, 13, 14, 11, 13, 15, 14, 13, 13, 12, 15}, {9, 12, 12, 14, 14, 15, 13, 11, 13, 14, 9, 11, 9, 10, 9, 9}};
    }

    public i(int n2, int n3, int n4, int n5, byte by2) {
        byte[] byArray = new byte[8];
        byArray[0] = 4;
        byArray[1] = 3;
        byArray[2] = 2;
        byArray[3] = 1;
        byArray[5] = 7;
        byArray[6] = 6;
        byArray[7] = 5;
        byte[] byArray2 = new byte[24];
        byArray2[0] = 12;
        byArray2[1] = 11;
        byArray2[2] = 10;
        byArray2[3] = 9;
        byArray2[4] = 8;
        byArray2[5] = 7;
        byArray2[6] = 6;
        byArray2[7] = 5;
        byArray2[8] = 4;
        byArray2[9] = 3;
        byArray2[10] = 2;
        byArray2[11] = 1;
        byArray2[13] = 23;
        byArray2[14] = 22;
        byArray2[15] = 21;
        byArray2[16] = 20;
        byArray2[17] = 19;
        byArray2[18] = 18;
        byArray2[19] = 17;
        byArray2[20] = 16;
        byArray2[21] = 15;
        byArray2[22] = 14;
        byArray2[23] = 13;
        this.Y = byArray2;
        byte[] byArray3 = new byte[24];
        byArray3[2] = 2;
        byArray3[3] = 1;
        byArray3[4] = 1;
        byArray3[5] = 2;
        byArray3[8] = 2;
        byArray3[9] = 1;
        byArray3[10] = 1;
        byArray3[11] = 2;
        byArray3[14] = 2;
        byArray3[15] = 1;
        byArray3[16] = 1;
        byArray3[17] = 2;
        byArray3[20] = 2;
        byArray3[21] = 1;
        byArray3[22] = 1;
        byArray3[23] = 2;
        this.Z = byArray3;
        byte[] byArray4 = new byte[24];
        byArray4[0] = 2;
        byArray4[1] = 2;
        byArray4[2] = 3;
        byArray4[3] = 3;
        byArray4[4] = 3;
        byArray4[5] = 4;
        byArray4[6] = 5;
        byArray4[7] = 5;
        byArray4[8] = 5;
        byArray4[9] = 5;
        byArray4[10] = 5;
        byArray4[11] = 1;
        byArray4[17] = 7;
        byArray4[18] = 6;
        byArray4[19] = 6;
        byArray4[20] = 6;
        byArray4[21] = 6;
        byArray4[22] = 6;
        byArray4[23] = 2;
        this.aa = byArray4;
        this.ab = 0;
        this.ah = false;
        this.ao = new byte[]{40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40};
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
        this.ap = nArray;
        this.ax = 0;
        this.ay = 0;
        int[] nArray2 = new int[13];
        nArray2[7] = 1;
        nArray2[8] = 1;
        nArray2[9] = 1;
        nArray2[10] = 1;
        nArray2[11] = 1;
        nArray2[12] = 1;
        this.az = nArray2;
        this.aA = 0;
        int[] nArray3 = new int[9];
        nArray3[3] = 1;
        nArray3[4] = 1;
        nArray3[5] = 1;
        nArray3[6] = 2;
        nArray3[7] = 2;
        nArray3[8] = 2;
        this.aB = nArray3;
        this.aC = 0;
        this.aE = false;
        cn.a(14, n2, n3);
        cn.a(14, n2 + 24, n3);
        cn.a(14, n2 - 24, n3);
        cn.a(57, n2, n3);
        this.u = new ce(162);
        this.av = by2;
        this.g = n2;
        this.h = n3;
        this.aq = n4;
        this.ar = n5;
        this.o = this.aq == n2 ? 0 : (this.aq > n2 ? 1 : -1);
        this.p = -5;
        this.d = 124;
    }

    /*
     * Unable to fully structure code
     */
    public i(int var1_1, bf var2_4, et var3_10, int var4_19) {
        super();
        v0 = new byte[8];
        v0[0] = 4;
        v0[1] = 3;
        v0[2] = 2;
        v0[3] = 1;
        v0[5] = 7;
        v0[6] = 6;
        v0[7] = 5;
        v1 = new byte[24];
        v1[0] = 12;
        v1[1] = 11;
        v1[2] = 10;
        v1[3] = 9;
        v1[4] = 8;
        v1[5] = 7;
        v1[6] = 6;
        v1[7] = 5;
        v1[8] = 4;
        v1[9] = 3;
        v1[10] = 2;
        v1[11] = 1;
        v1[13] = 23;
        v1[14] = 22;
        v1[15] = 21;
        v1[16] = 20;
        v1[17] = 19;
        v1[18] = 18;
        v1[19] = 17;
        v1[20] = 16;
        v1[21] = 15;
        v1[22] = 14;
        v1[23] = 13;
        this.Y = v1;
        v2 = new byte[24];
        v2[2] = 2;
        v2[3] = 1;
        v2[4] = 1;
        v2[5] = 2;
        v2[8] = 2;
        v2[9] = 1;
        v2[10] = 1;
        v2[11] = 2;
        v2[14] = 2;
        v2[15] = 1;
        v2[16] = 1;
        v2[17] = 2;
        v2[20] = 2;
        v2[21] = 1;
        v2[22] = 1;
        v2[23] = 2;
        this.Z = v2;
        v3 = new byte[24];
        v3[0] = 2;
        v3[1] = 2;
        v3[2] = 3;
        v3[3] = 3;
        v3[4] = 3;
        v3[5] = 4;
        v3[6] = 5;
        v3[7] = 5;
        v3[8] = 5;
        v3[9] = 5;
        v3[10] = 5;
        v3[11] = 1;
        v3[17] = 7;
        v3[18] = 6;
        v3[19] = 6;
        v3[20] = 6;
        v3[21] = 6;
        v3[22] = 6;
        v3[23] = 2;
        this.aa = v3;
        this.ab = 0;
        this.ah = false;
        this.ao = new byte[]{40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40};
        v4 = new int[12];
        v4[1] = 30;
        v4[2] = 60;
        v4[3] = 90;
        v4[4] = 120;
        v4[5] = 150;
        v4[6] = 180;
        v4[7] = 210;
        v4[8] = 240;
        v4[9] = 270;
        v4[10] = 300;
        v4[11] = 330;
        this.ap = v4;
        this.ax = 0;
        this.ay = 0;
        v5 = new int[13];
        v5[7] = 1;
        v5[8] = 1;
        v5[9] = 1;
        v5[10] = 1;
        v5[11] = 1;
        v5[12] = 1;
        this.az = v5;
        this.aA = 0;
        v6 = new int[9];
        v6[3] = 1;
        v6[4] = 1;
        v6[5] = 1;
        v6[6] = 2;
        v6[7] = 2;
        v6[8] = 2;
        this.aB = v6;
        this.aC = 0;
        this.aE = false;
        if (!eh.h) {
            return;
        }
        this.A = var4_19;
        this.y = false;
        this.x = false;
        if (var3_10 == null || var3_10.c() == 0) {
            return;
        }
        this.ag = var3_10;
        this.B = -1;
        this.k = -1;
        this.U = 0;
        this.d = var1_1;
        this.z = fu.ak;
        this.af = fa.a(var2_4.a, var2_4.b);
        var2_4 = (bf)this.ag.a(0);
        this.s = fa.a(var2_4.a, var2_4.b);
        this.ah = false;
        if (this.af == null || this.s == null) {
            return;
        }
        if (this.d == 92 || this.d == 89) {
            this.g = this.s.aY;
            this.h = this.s.aZ - this.s.be / 2;
            this.i = this.af.aY;
            this.j = this.af.aZ - this.af.be / 2;
        } else {
            this.g = this.af.aY;
            this.h = this.af.aZ - this.af.be / 2;
            this.i = this.s.aY;
            this.j = this.s.aZ - this.s.be / 2;
        }
        if (this.d != 10 && this.d != 66 && this.d != 30 && this.d != 29 && this.d != 107) {
            this.af.cG = this.m = i.a(this.af, this.s);
        } else {
            this.m = this.af.cG;
        }
        this.V = (byte)-1;
        if (this.d != 41 && this.af == cn.g) {
            this.ah = true;
        }
        if (!fa.c(this.s) && !fa.c(this.af)) {
            this.y = true;
            return;
        }
        switch (var1_1) {
            case 0: {
                this.f = 60;
                switch (this.A) {
                    case 0: {
                        this.u = new ce(101);
                        break;
                    }
                    case 1: {
                        this.u = new ce(98);
                        break;
                    }
                    case 2: {
                        this.u = new ce(100);
                        break;
                    }
                    case 3: {
                        this.u = new ce(99);
                        break;
                    }
                    case 4: {
                        this.u = new ce(32);
                        break;
                    }
                    case 5: {
                        this.u = new ce(102);
                        break;
                    }
                    default: {
                        this.u = new ce(32);
                    }
                }
                this.n = 8000;
                var2_4 = this;
                if (var2_4.af == null) ** GOTO lbl-1000
                switch (var2_4.af.cG) {
                    case 0: {
                        var2_4.O = 90;
                        break;
                    }
                    case 1: {
                        var2_4.O = 270;
                        break;
                    }
                    case 2: {
                        var2_4.O = 180;
                        break;
                    }
                    case 3: lbl-1000:
                    // 2 sources

                    {
                        var2_4.O = 0;
                    }
                }
                var2_4.aD = 4096;
                var2_4.o = 0;
                var2_4.p = 0;
                var2_4.aC = 0;
                var2_4.F = var2_4.aD * ak.b(var2_4.O) >> 10;
                var2_4.G = var2_4.aD * ak.a(var2_4.O) >> 10;
                break;
            }
            case 41: {
                this.f = 60;
                this.u = this.A == 0 ? new ce(103) : new ce(104);
                this.n = 12000;
                var2_4 = this;
                if (var2_4.af == null) {
                    var2_4.O = 0;
                } else {
                    switch (var2_4.af.cG) {
                        case 0: {
                            var2_4.O = 0;
                            break;
                        }
                        case 1: {
                            var2_4.O = 180;
                            break;
                        }
                        case 2: {
                            var2_4.O = 90;
                            break;
                        }
                        case 3: {
                            var2_4.O = 270;
                        }
                    }
                }
                var2_4.aD = 6144;
                var2_4.o = 0;
                var2_4.p = 0;
                var2_4.aC = 0;
                var2_4.F = var2_4.aD * ak.b(var2_4.O) >> 10;
                var2_4.G = var2_4.aD * ak.a(var2_4.O) >> 10;
                break;
            }
            case 1: 
            case 38: 
            case 59: {
                this.n = 14;
                if (var1_1 == 38) {
                    this.B = this.af.bx == 2 ? 2 : 1;
                }
                if (var1_1 == 1) {
                    this.u = new ce(32);
                }
                if (var1_1 == 59) {
                    this.B = 13;
                    this.h += 10;
                    this.u = new ce(17);
                    this.v = new ce(24);
                }
                var2_5 = this.i - this.g;
                var3_11 = this.j - this.h;
                this.a(var2_5, var3_11, null);
                if (var1_1 != 59) break;
                this.V = (byte)this.f;
                break;
            }
            case 6: {
                this.ah = true;
                this.g();
                break;
            }
            case 10: {
                if (this.s != null) {
                    this.i = this.s.aY;
                    this.j = this.s.aZ;
                }
                this.f = 10;
                this.V = (byte)7;
                this.a(this.i + ak.g(20), p.d.b - 5, this.i, this.j, true);
                if (this.af != cn.g) {
                    cn.b(32);
                }
                cn.a(40, this.i, this.j + 10);
                break;
            }
            case 11: 
            case 108: 
            case 114: {
                this.B = 5;
                if (this.d == 114) {
                    this.u = new ce(24);
                    this.v = new ce(7);
                    this.w = new ce(9);
                } else {
                    this.u = new ce(30);
                    this.v = new ce(31);
                    this.w = new ce(40);
                }
                this.o = this.n = 14;
                var1_1 = 0;
                while (var1_1 < this.ag.c()) {
                    var2_4 = (bf)this.ag.a(var1_1);
                    if (var2_4 != null && (var3_10 = fa.a(var2_4.a, var2_4.b)) != null) {
                        var4_20 = this.a(var3_10.aY, var3_10.aZ);
                        this.W.a(var4_20);
                    }
                    ++var1_1;
                }
                break;
            }
            case 12: {
                this.B = 15;
                this.h();
                break;
            }
            case 14: 
            case 115: {
                this.V = (byte)18;
                if (this.d == 14) {
                    this.k();
                    break;
                }
                this.l();
                break;
            }
            case 20: 
            case 113: {
                this.B = 11;
                this.u = new ce(91);
                this.b(5);
                if (this.s != null) {
                    this.D = this.s.aY - 70;
                    this.i = this.s.aY;
                    this.j = this.s.aZ;
                } else {
                    this.D = this.i - 70;
                }
                this.E = p.d.b - ak.c(10, 20);
                this.n = 18;
                this.f = 20;
                this.V = (byte)11;
                this.m();
                break;
            }
            case 21: {
                this.B = this.af.bx == 0 ? 3 : 0;
                if (this.s != null) {
                    this.g = this.s.aY;
                    this.h = this.s.aZ - this.af.be / 2;
                } else {
                    this.g = this.i;
                    this.h = this.j;
                }
                this.as = ak.f(4);
                do {
                    this.ab = ak.f(4);
                } while (this.as == this.ab);
                this.u = new ce(118 + this.as);
                this.v = new ce(118 + this.ab);
                this.f = 6;
                break;
            }
            case 22: 
            case 31: {
                this.w();
                break;
            }
            case 23: {
                this.B = 12;
                this.z();
                break;
            }
            case 25: {
                this.B = 13;
                this.v();
                break;
            }
            case 26: {
                this.B = 5;
                this.u();
                break;
            }
            case 27: {
                this.n();
                break;
            }
            case 28: {
                this.B = 4;
                this.t();
                break;
            }
            case 29: {
                this.ah = true;
                this.S = this.af != null ? (this.af.bx == 1 ? 1 : 0) : 0;
                this.d(this.A);
                this.D = this.g * 1000;
                this.E = this.af != null ? (this.h - this.af.be / 2) * 1000 : this.j * 1000;
                this.f = 2;
                this.n = 5;
                this.ac = 10;
                this.ad = 20;
                this.a(this.n, this.ac, this.ad);
                break;
            }
            case 30: {
                this.ah = true;
                this.d(this.A);
                this.D = this.g * 1000;
                this.E = (this.h - this.af.be / 2) * 1000;
                this.u = this.af.bx == 3 ? new ce(6) : new ce(10);
                this.f = 5;
                this.p();
                break;
            }
            case 34: {
                this.u = new ce(33);
                this.v = new ce(18);
                this.f = 57;
                if (this.af == null || this.s == null) {
                    this.x = true;
                    return;
                }
                this.af.bF = true;
                this.af.bR = 0;
                if (this.af.c_()) {
                    cn.g.F = cn.g.aY;
                    cn.g.G = cn.g.aZ;
                }
                this.a(0, this.s);
                this.ae = 1;
                break;
            }
            case 40: {
                this.B = 10;
                this.s();
                break;
            }
            case 42: {
                this.ah = true;
                this.B = 26;
                this.B();
                break;
            }
            case 43: {
                this.ah = true;
                this.u = new ce(50);
                this.f = 11;
                this.h += this.af.be / 2;
                var1_1 = 0;
                while (var1_1 < 10) {
                    var2_4 = new eo();
                    var3_12 = ak.c(0, 180);
                    var2_4.a = 17 * ak.b(var3_12) / 1000;
                    var2_4.b = 15 * ak.a(var3_12) / 1000 - 5;
                    var2_4.o = ak.f(2);
                    var2_4.p = ak.f(4);
                    var2_4.h = 60;
                    this.W.a(var2_4);
                    ++var1_1;
                }
                break;
            }
            case 46: {
                this.B = 7;
                this.u = new ce(70);
                this.v = new ce(72);
                this.f = 15;
                if (this.s == null) break;
                this.i = this.s.aY;
                this.j = this.s.aZ;
                break;
            }
            case 47: 
            case 112: {
                this.B = 8;
                this.C();
                break;
            }
            case 49: {
                this.B = 14;
                this.u = new ce(23);
                this.v = new ce(24);
                this.E();
                if (this.s == null) break;
                this.i = this.s.aY;
                this.j = this.s.aZ - this.s.be / 2;
                break;
            }
            case 50: {
                this.D();
                if (this.s == null || this.s.cu != 9) break;
                this.B = 25;
                break;
            }
            case 125: {
                this.h = this.af.aZ - 100;
                this.V = (byte)3;
                this.u = new ce(21);
                this.v = new ce(59);
                this.f = 16;
                this.K = 240;
                this.J = 0;
                this.L = 4;
                break;
            }
            case 126: {
                this.h = this.af.aZ - 120;
                this.g -= 12;
                this.V = (byte)3;
                this.u = new ce(21);
                this.v = new ce(59);
                this.f = 16;
                this.K = 240;
                this.J = 0;
                this.L = 4;
                break;
            }
            case 106: {
                this.V = (byte)3;
                this.u = new ce(21);
                this.v = new ce(59);
                this.f = 16;
                this.K = 240;
                this.h -= 15;
                this.g -= 6;
                this.J = 0;
                this.L = 4;
                this.b(10);
                break;
            }
            case 105: {
                this.V = (byte)3;
                this.u = new ce(21);
                this.v = new ce(60);
                this.f = 16;
                this.h -= 12;
                this.b(10);
                break;
            }
            case 51: {
                this.V = (byte)3;
                this.u = new ce(21);
                this.v = new ce(59);
                this.f = 16;
                this.h += 7;
                this.b(10);
                break;
            }
            case 52: 
            case 54: {
                if (var1_1 == 52) {
                    this.B = 4;
                } else if (var1_1 == 54) {
                    this.B = 5;
                }
                this.u = new ce(83);
                this.v = new ce(68);
                this.f = 15;
                if (this.s == null) break;
                this.i = this.s.aY;
                this.j = this.s.aZ;
                break;
            }
            case 53: 
            case 78: 
            case 104: {
                if (var1_1 == 53) {
                    this.B = 6;
                    this.u = new ce(85);
                } else if (var1_1 == 78 || var1_1 == 104) {
                    this.u = new ce(117);
                    if (var1_1 == 104) {
                        this.s.F();
                    }
                }
                this.v = new ce(53);
                this.f = 20;
                var1_1 = 0;
                while (var1_1 < this.ag.c()) {
                    var2_4 = new eo();
                    var3_10 = (bf)this.ag.a(var1_1);
                    if (var3_10 != null && (var4_21 = fa.e(var3_10.a, var3_10.b)) != null) {
                        var2_4.a = var4_21.aY;
                        var2_4.b = var4_21.aZ + var4_21.bo;
                        this.W.a(var2_4);
                    }
                    ++var1_1;
                }
                break;
            }
            case 55: {
                this.B = 7;
                this.u = new ce(51);
                this.f = 12;
                if (this.s != null) {
                    this.i = this.s.aY;
                    this.j = this.s.aZ - this.s.be / 2;
                }
                this.V = (byte)5;
                break;
            }
            case 56: {
                this.u = this.A == 10 ? new ce(29) : new ce(22);
                this.h = this.af.aZ;
                this.f = 6;
                this.ah = true;
                break;
            }
            case 57: {
                this.B = this.af.bx == 2 || this.af.bx == 3 ? 30 : 31;
                this.ah = true;
                this.D = this.g * 1000;
                this.E = this.h * 1000;
                this.q();
                break;
            }
            case 58: {
                this.ah = true;
                this.h = this.af.aZ + this.af.bo;
                this.u = new ce(65);
                this.v = new ce(94);
                this.f = 8;
                break;
            }
            case 60: {
                this.B = 16;
                cs.t = 16;
                var1_1 = 0;
                while (var1_1 < this.ag.c()) {
                    var2_4 = (bf)this.ag.a(var1_1);
                    if (var2_4 != null && (var3_10 = fa.a(var2_4.a, var2_4.b)) != null) {
                        var4_22 = new eo();
                        new eo().a = var3_10.aY;
                        var4_22.b = var3_10.aZ + var3_10.bo;
                        this.W.a(var4_22);
                    }
                    ++var1_1;
                }
                this.f = 20;
                break;
            }
            case 61: 
            case 77: {
                if (var1_1 == 61) {
                    this.B = this.ag.c() > 1 ? 16 : 15;
                    this.u = new ce(71);
                    this.v = new ce(5);
                    this.w = new ce(92);
                } else if (var1_1 == 77) {
                    this.u = new ce(114);
                    this.v = new ce(116);
                    this.w = new ce(115);
                }
                this.o = this.n = 22;
                var1_1 = 0;
                while (var1_1 < this.ag.c()) {
                    var2_4 = (bf)this.ag.a(var1_1);
                    if (var2_4 != null && (var3_13 = fa.a(var2_4.a, var2_4.b)) != null) {
                        var4_19 = var3_13.aZ;
                        var3_14 = var3_13.aY;
                        var2_4 = this;
                        var5_25 = new eo();
                        var2_4.g = var3_14;
                        var2_4.h = p.d.b;
                        var3_14 = ak.e(var2_4.h - var4_19);
                        var2_4.f = var3_14 / var2_4.n;
                        if (var2_4.f == 0) {
                            var2_4.f = 1;
                        }
                        var2_4.G = var3_14 * 1000 / var2_4.f;
                        var5_25.b = var2_4.h;
                        var5_25.a = var2_4.g;
                        var5_25.i = 0;
                        var5_25.j = var2_4.G;
                        var5_25.n = var2_4.f;
                        var4_23 = var5_25;
                        var5_25.m = ak.f(2);
                        var4_23.s = new et("EffectSkill vecEffPoint");
                        var5_24 = ak.c(3, 7);
                        var6_32 = 0;
                        while (var6_32 < var5_24) {
                            var7_39 = new eo();
                            new eo().a = var4_23.a + ak.g(20);
                            var7_39.b = var4_23.b - 10 - ak.f(35);
                            var7_39.m = 0;
                            if (ak.f(6) == 0) {
                                var7_39.m = 1;
                            } else {
                                var7_39.p = ak.f(4);
                            }
                            var4_23.s.a(var7_39);
                            ++var6_32;
                        }
                        this.W.a(var4_23);
                    }
                    ++var1_1;
                }
                break;
            }
            case 62: {
                this.B = 20;
                this.h += 5;
                this.f = 20;
                this.V = (byte)10;
                this.u = new ce(47);
                this.n = 22;
                if (this.s == null) break;
                this.i = this.s.aY;
                this.j = this.s.aZ - this.s.be / 2;
                break;
            }
            case 63: {
                this.h += 8;
                this.u = new ce(74);
                if (this.s != null) {
                    this.i = this.s.aY;
                    this.j = this.s.aZ - this.s.be / 2;
                }
                this.f = 20;
                this.V = (byte)10;
                this.n = 16;
                break;
            }
            case 109: 
            case 110: {
                this.B = 16;
                this.B = 14;
                this.k = 0;
                this.u = this.d == 109 ? new ce(92) : new ce(115);
                var1_1 = (short)(this.i - this.g);
                var2_6 = (short)(this.j - this.h);
                this.J = (short)ak.a(var1_1, (int)var2_6);
                var3_15 = (Math.abs(var1_1) + Math.abs(var2_6)) / 20;
                if (var3_15 < 2) {
                    var3_15 = 2;
                }
                var4_19 = 0;
                while (var4_19 < var3_15) {
                    var5_26 = new eo();
                    new eo().a = this.g + var4_19 * var1_1 / var3_15;
                    var5_26.b = this.h + var4_19 * var2_6 / var3_15;
                    this.W.a(var5_26);
                    ++var4_19;
                }
                break;
            }
            case 64: {
                this.B = 14;
                this.k = -1;
                this.u = new ce(95);
                this.v = new ce(53);
                this.f = 20;
                var4_19 = 0;
                while (var4_19 < this.ag.c()) {
                    var5_27 = new eo();
                    var6_33 = (bf)this.ag.a(var4_19);
                    if (var6_33 != null && (var7_40 = fa.e(var6_33.a, var6_33.b)) != null) {
                        var5_27.a = var7_40.aY;
                        var5_27.b = var7_40.aZ + var7_40.bo;
                        this.W.a(var5_27);
                    }
                    ++var4_19;
                }
                break;
            }
            case 73: {
                this.h += 8;
                if (var1_1 == 73) {
                    this.u = new ce(48);
                    this.v = new ce(38);
                }
                this.n = 20;
                this.f = 40;
                break;
            }
            case 65: {
                this.B = 23;
                this.f = 2;
                this.ah = true;
                break;
            }
            case 66: {
                this.B = 22;
                this.af.cG = 1;
                this.f = 2;
                this.ah = true;
                break;
            }
            case 67: {
                this.ah = false;
                this.u = new ce(21);
                this.v = new ce(6);
                this.D = this.g;
                this.E = this.h;
                this.n = 18;
                if (this.s != null) {
                    var2_7 = this.s.aY - this.g;
                    var3_16 = this.s.aZ - this.s.be / 2 - this.h;
                } else {
                    var2_7 = this.i - this.g;
                    var3_16 = this.j - this.h;
                }
                this.a(var2_7, var3_16, null);
                break;
            }
            case 68: {
                this.g = this.s.aY;
                this.h = this.A == 0 ? this.s.aZ - this.s.be / 2 : this.s.aZ - this.s.be - 8;
                this.V = (byte)20;
                this.ah = true;
                if (this.A == 0) {
                    this.u = new ce(111);
                    this.f = 6;
                    break;
                }
                if (this.A != 1) break;
                this.u = new ce(112);
                this.f = 8;
                break;
            }
            case 69: {
                this.f = 16;
                this.ah = true;
                this.u = new ce(9);
                this.o = ak.g(2);
                this.p = -2;
                this.h -= ak.f(this.af.be / 2);
                break;
            }
            case 70: {
                this.ah = true;
                this.D = this.g * 1000;
                this.E = this.h * 1000;
                if (this.A >= 28) {
                    this.A -= 28;
                }
                this.r();
                break;
            }
            case 71: 
            case 75: {
                if (var1_1 == 71) {
                    this.u = new ce(36);
                    this.v = new ce(53);
                } else {
                    this.u = new ce(61);
                }
                this.f = 16;
                var4_19 = 0;
                while (var4_19 < this.ag.c()) {
                    var5_28 = new eo();
                    var6_34 = (bf)this.ag.a(var4_19);
                    if (var6_34 != null && (var7_41 = fa.e(var6_34.a, var6_34.b)) != null) {
                        var5_28.a = var7_41.aY;
                        var5_28.b = var7_41.aZ + var7_41.bo;
                        this.W.a(var5_28);
                    }
                    ++var4_19;
                }
                break;
            }
            case 72: 
            case 74: {
                this.n = 14;
                if (var1_1 == 72) {
                    this.u = new ce(45);
                    this.v = new ce(37);
                } else if (var1_1 == 74) {
                    this.u = new ce(63);
                }
                var4_19 = 0;
                while (var4_19 < this.ag.c()) {
                    var5_29 = (bf)this.ag.a(var4_19);
                    if (var5_29 != null && (var6_35 = fa.e(var5_29.a, var5_29.b)) != null) {
                        var2_8 = var6_35.aY - this.g;
                        var3_17 = var6_35.aZ - var6_35.be / 2 - this.h;
                        var7_42 = new ar();
                        var7_42 = this.a(var2_8, var3_17, var7_42, var6_35);
                        v7.a = this.g;
                        var7_42.b = this.h;
                        var1_1 = ak.a(var2_8, var3_17);
                        var7_42.e = this.c(var1_1);
                        this.W.a(var7_42);
                    }
                    ++var4_19;
                }
                this.f = 10;
                break;
            }
            case 76: {
                this.r = -1;
                this.v = new ce(113);
                this.u = new ce(81);
                this.f = 20;
                this.V = (byte)13;
                this.n = 5;
                var4_19 = 0;
                while (var4_19 < 16) {
                    var5_30 = new eo();
                    new eo().a = this.g * 1000;
                    var5_30.b = this.h * 1000;
                    var5_30.i = 2 * ak.b(var4_19 * 225 / 10) * this.n;
                    var5_30.j = ak.a(var4_19 * 225 / 10) * this.n;
                    var5_30.n = 0;
                    this.W.a(var5_30);
                    ++var4_19;
                }
                break;
            }
            case 79: {
                this.f = 1;
                this.ah = true;
                break;
            }
            case 82: 
            case 111: {
                this.B = 21;
                var4_19 = ak.a(this.i - this.g, this.j - this.h);
                var5_31 = ak.e(fa.c(this.g, this.h, this.i, this.j)) + 30;
                this.D = this.g + ak.b(var4_19) * var5_31 / 1000;
                this.E = this.h + ak.a(var4_19) * var5_31 / 1000;
                this.f = 10;
                this.V = (byte)7;
                this.b(0);
                this.a(this.g, this.h, this.D, this.E, true);
                cn.a(40, this.D, this.E + 10);
                break;
            }
            case 88: {
                this.f = 60;
                this.u = new ce(97);
                this.v = new ce(9);
                this.n = 8000;
                this.f();
                this.as = this.c(this.O);
                break;
            }
            case 89: {
                this.f = 60;
                this.u = new ce(10);
                this.v = new ce(10);
                this.n = 8000;
                this.f();
                this.as = this.c(this.O);
                break;
            }
            case 92: {
                this.f = 60;
                this.u = new ce(141);
                this.v = new ce(141);
                this.n = 8000;
                this.f();
                this.as = this.c(this.O);
                break;
            }
            case 90: {
                this.V = (byte)18;
                this.i();
                if (this.s == null || this.s.cu != 9) break;
                this.B = 36;
                break;
            }
            case 91: {
                this.V = (byte)18;
                this.j();
                if (this.s == null || this.s.cu != 9) break;
                this.B = 36;
                break;
            }
            case 93: {
                this.u = new ce(63);
                this.v = new ce(107);
                this.f = 60;
                var6_36 = 0;
                while (var6_36 < this.ag.c()) {
                    var7_43 = new eo();
                    var1_2 = (bf)this.ag.a(var6_36);
                    if (var1_2 != null && (var1_2 = fa.e(var1_2.a, var1_2.b)) != null) {
                        var7_43.a = this.g;
                        var7_43.b = this.h + this.U;
                        this.W.a(var7_43);
                    }
                    ++var6_36;
                }
                break;
            }
            case 95: {
                this.B = 21;
                var6_37 = ak.a(this.i - this.g, this.j - this.h);
                var7_44 = ak.e(fa.c(this.g, this.h, this.i, this.j));
                this.D = this.g + ak.b(var6_37) * var7_44 / 1000;
                this.E = this.h + ak.a(var6_37) * var7_44 / 1000;
                this.f = 10;
                this.V = (byte)7;
                this.b(0);
                this.aj = 0;
                this.ak = 50;
                this.a(this.g - this.aj, this.h - this.ak, this.D, this.E, true);
                cn.a(40, this.D, this.E + 20);
                break;
            }
            case 96: {
                this.f = 60;
                this.u = new ce(132);
                this.v = new ce(9);
                this.n = 8000;
                this.f();
                this.as = this.c(this.O);
                this.aj = 4;
                this.ak = -50;
                this.g += this.aj;
                this.h += this.ak;
                break;
            }
            case 97: {
                this.V = (byte)3;
                this.u = new ce(21);
                this.v = new ce(59);
                this.f = 16;
                this.aj = 0;
                this.ak = -86;
                this.g += this.aj;
                this.h += this.ak;
                break;
            }
            case 98: {
                this.y();
                break;
            }
            case 99: {
                if (this.af.cG == 3) {
                    this.aj = -10;
                    this.ak = -20;
                } else {
                    this.aj = 10;
                    this.ak = -20;
                }
                this.x();
                cn.a(48, this.af.aY + this.aj, this.af.aZ + this.ak);
            }
        }
        if (!this.ah && this.af != null && this.af.cu != 1) {
            var1_3 = 0;
            while (var1_3 < this.ag.c()) {
                var2_9 = (bf)this.ag.a(var1_3);
                if (var2_9 == null) {
                    this.ag.d(var2_9);
                    --var1_3;
                } else {
                    var3_18 = fa.a(var2_9.a, var2_9.b);
                    if (var3_18 == null) {
                        this.ag.d(var2_9);
                        --var1_3;
                    } else if (var3_18.cF != 4) {
                        var3_18.br = var2_9.d;
                        if (var3_18.br <= 0 && var3_18 != cn.g) {
                            var3_18.N();
                            var3_18.cF = 4;
                            var3_18.aW = fu.ak;
                            cn.a(11, var3_18.aY, var3_18.aZ);
                        }
                    }
                    if (this.ag.c() == 0) {
                        this.y = true;
                    }
                }
                ++var1_3;
            }
        }
        if (this.B >= 0 && this.af != cn.g) {
            cn.b(this.B);
        }
    }

    public i(int n2, int n3, int n4, int n5, short s2, byte by2) {
        byte[] byArray = new byte[8];
        byArray[0] = 4;
        byArray[1] = 3;
        byArray[2] = 2;
        byArray[3] = 1;
        byArray[5] = 7;
        byArray[6] = 6;
        byArray[7] = 5;
        byte[] byArray2 = new byte[24];
        byArray2[0] = 12;
        byArray2[1] = 11;
        byArray2[2] = 10;
        byArray2[3] = 9;
        byArray2[4] = 8;
        byArray2[5] = 7;
        byArray2[6] = 6;
        byArray2[7] = 5;
        byArray2[8] = 4;
        byArray2[9] = 3;
        byArray2[10] = 2;
        byArray2[11] = 1;
        byArray2[13] = 23;
        byArray2[14] = 22;
        byArray2[15] = 21;
        byArray2[16] = 20;
        byArray2[17] = 19;
        byArray2[18] = 18;
        byArray2[19] = 17;
        byArray2[20] = 16;
        byArray2[21] = 15;
        byArray2[22] = 14;
        byArray2[23] = 13;
        this.Y = byArray2;
        byte[] byArray3 = new byte[24];
        byArray3[2] = 2;
        byArray3[3] = 1;
        byArray3[4] = 1;
        byArray3[5] = 2;
        byArray3[8] = 2;
        byArray3[9] = 1;
        byArray3[10] = 1;
        byArray3[11] = 2;
        byArray3[14] = 2;
        byArray3[15] = 1;
        byArray3[16] = 1;
        byArray3[17] = 2;
        byArray3[20] = 2;
        byArray3[21] = 1;
        byArray3[22] = 1;
        byArray3[23] = 2;
        this.Z = byArray3;
        byte[] byArray4 = new byte[24];
        byArray4[0] = 2;
        byArray4[1] = 2;
        byArray4[2] = 3;
        byArray4[3] = 3;
        byArray4[4] = 3;
        byArray4[5] = 4;
        byArray4[6] = 5;
        byArray4[7] = 5;
        byArray4[8] = 5;
        byArray4[9] = 5;
        byArray4[10] = 5;
        byArray4[11] = 1;
        byArray4[17] = 7;
        byArray4[18] = 6;
        byArray4[19] = 6;
        byArray4[20] = 6;
        byArray4[21] = 6;
        byArray4[22] = 6;
        byArray4[23] = 2;
        this.aa = byArray4;
        this.ab = 0;
        this.ah = false;
        this.ao = new byte[]{40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40, 40};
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
        this.ap = nArray;
        this.ax = 0;
        this.ay = 0;
        int[] nArray2 = new int[13];
        nArray2[7] = 1;
        nArray2[8] = 1;
        nArray2[9] = 1;
        nArray2[10] = 1;
        nArray2[11] = 1;
        nArray2[12] = 1;
        this.az = nArray2;
        this.aA = 0;
        int[] nArray3 = new int[9];
        nArray3[3] = 1;
        nArray3[4] = 1;
        nArray3[5] = 1;
        nArray3[6] = 2;
        nArray3[7] = 2;
        nArray3[8] = 2;
        this.aB = nArray3;
        this.aC = 0;
        this.aE = false;
        this.d = n2;
        this.g = n3;
        this.h = n4;
        this.e = n5;
        this.z = fu.ak;
        switch (n2) {
            case 29: {
                this.ah = true;
                this.S = ak.f(2);
                this.D = n3 * 1000;
                this.E = n4 * 1000;
                this.f = ak.c(4, 6);
                this.n = 5;
                this.ac = 10;
                this.ad = 20;
                this.a(this.n, this.ac, this.ad);
                return;
            }
            case 69: {
                this.f = 16;
                this.ah = true;
                this.u = new ce(9);
                this.o = ak.g(2);
                this.p = -2;
                return;
            }
            case 80: {
                this.f = 16;
                this.ah = true;
                this.u = new ce(16);
                this.s = fa.a(s2, (byte)1);
                if (this.s != null) break;
                return;
            }
            case 81: {
                this.f = 30;
                this.ah = true;
                this.k();
                return;
            }
            case 83: {
                this.ah = true;
                this.f = 60;
                n2 = ak.f(3);
                if (n2 == 0) {
                    this.u = new ce(103);
                } else if (n2 == 1) {
                    this.u = new ce(104);
                } else if (n2 == 2) {
                    this.u = new ce(23);
                }
                this.i = this.g;
                this.j = this.h;
                this.g += ak.b(24, 48);
                this.h += ak.b(24, 48);
                switch (ak.f(4)) {
                    case 0: {
                        this.O = 0;
                        break;
                    }
                    case 1: {
                        this.O = 180;
                        break;
                    }
                    case 2: {
                        this.O = 90;
                        break;
                    }
                    case 3: {
                        this.O = 270;
                    }
                }
                this.aD = 6144;
                this.o = 0;
                this.p = 0;
                this.aC = 0;
                this.F = this.aD * ak.b(this.O) >> 10;
                this.G = this.aD * ak.a(this.O) >> 10;
                return;
            }
            case 84: {
                this.ah = true;
                this.S = ak.f(2);
                this.D = n3 * 1000;
                this.E = n4 * 1000;
                this.f = ak.c(6, 8);
                this.n = 2;
                this.ac = 10;
                this.ad = 20;
                this.a(this.n, this.ac, this.ad);
                return;
            }
            case 85: {
                this.e = n5 * 1000;
                this.ah = true;
                this.s = fa.a(s2, by2);
                if (this.s == null || this.s.cK || this.s.cL) {
                    this.c();
                    return;
                }
                this.S = ak.f(2);
                this.D = n3;
                this.E = n4;
                this.f = 5;
                return;
            }
            case 86: {
                this.u = new ce(30);
                this.v = new ce(31);
                this.w = new ce(40);
                this.ah = true;
                n2 = 0;
                while (n2 < by2) {
                    this.o = this.n = ak.c(5, 10);
                    eo eo2 = this.a(p.d.a + 20 + ak.f(fu.X * 5 / 4), p.d.b + 20 + ak.f(fu.Y * 5 / 4));
                    this.W.a(eo2);
                    ++n2;
                }
                return;
            }
            case 87: {
                this.u = new ce(11);
                this.s = fa.a(s2, by2);
                if (this.s == null || this.s.cK || this.s.cL) {
                    this.c();
                    return;
                }
                this.ah = true;
                this.f = 10;
                return;
            }
            case 102: {
                this.s = fa.a(s2, by2);
                if (this.s == null) {
                    return;
                }
                n3 = this.s.aY;
                n4 = this.s.aZ - 25;
                this.s.bb = 0;
                this.s.bc = 0;
                this.s.bf = n3;
                this.s.bg = n4;
                this.aw = this.s.cu == 1 ? 0 : 17;
                this.s.dJ = true;
                this.s.bN = dx.a() + (long)(n5 * 1000);
                return;
            }
            case 103: {
                this.s = fa.a(s2, by2);
                if (this.s == null) {
                    return;
                }
                this.u = new ce(27);
                this.P = 72;
                this.T = 20;
                this.U = 40;
                this.s.dM = true;
                this.s.bP = dx.a() + (long)(n5 * 1000);
                return;
            }
            case 107: {
                this.s = fa.a(s2, by2);
                if (this.s == null) {
                    return;
                }
                this.ah = true;
                this.S = ak.f(2);
                n3 = this.s.aY;
                n4 = this.s.aZ - 15;
                this.D = n3 * 1000;
                this.E = n4 * 1000;
                this.s.bf = n3;
                this.s.bg = n4;
                this.f = ak.c(4, 6);
                this.n = 5;
                this.ac = 10;
                this.ad = 20;
                this.a(this.n, this.ac, this.ad);
                this.s.dL = true;
                this.s.bO = dx.a() + (long)(n5 * 1000);
                return;
            }
            case 101: {
                this.s = fa.a(s2, by2);
                if (this.s == null) {
                    return;
                }
                this.ai = false;
                this.an = 10;
                n3 = this.s.aY;
                n4 = this.s.aZ;
                this.s.bb = 0;
                this.s.bc = 0;
                this.s.bf = n3;
                this.s.bg = n4;
                this.s.dK = true;
                this.s.bM = dx.a() + (long)(n5 * 1000);
                return;
            }
            case 94: {
                byte[] byArray5 = new byte[12];
                byArray5[3] = 1;
                byArray5[4] = 1;
                byArray5[5] = 1;
                byArray5[6] = 2;
                byArray5[7] = 2;
                byArray5[8] = 2;
                byArray5[9] = 3;
                byArray5[10] = 3;
                byArray5[11] = 3;
                this.t = byArray5;
                this.u = new ce(127);
                this.v = new ce(53);
                this.f = 60;
                this.s = fa.a(s2, by2);
                if (this.s == null) {
                    return;
                }
                n3 = this.s.aY;
                n4 = this.s.aZ;
                this.s.bb = 0;
                this.s.bc = 0;
                this.s.bf = n3;
                this.s.bg = n4;
                this.s.bH = true;
                this.s.bL = dx.a() + (long)(n5 * 1000);
                cs.t = 103;
                return;
            }
            case 100: {
                this.f = 60;
                this.s = fa.a(s2, by2);
                if (this.s == null) {
                    return;
                }
                n3 = this.s.aY;
                n4 = this.s.aZ;
                this.s.bb = 0;
                this.s.bc = 0;
                this.s.bf = n3;
                this.s.bg = n4;
                this.s.bI = true;
                this.s.bQ = dx.a() + (long)(n5 * 1000);
                this.r = -1;
                this.f = 6;
            }
        }
    }

    public final void a(bx bx2) {
        if (dx.h && !this.C) {
            return;
        }
        try {
            this.ax = 10;
            if (this.x) {
                return;
            }
            switch (this.d) {
                case 124: {
                    if (this.u == null) {
                        return;
                    }
                    this.u.c(this.k / 2 % this.u.c, this.g, this.h, 0, 3, bx2);
                    break;
                }
                case 0: 
                case 1: 
                case 80: {
                    if (this.u == null) {
                        return;
                    }
                    this.u.c(this.k / 2 % this.u.c, this.g, this.h, 0, 3, bx2);
                    break;
                }
                case 59: {
                    if (this.u == null) {
                        return;
                    }
                    if (this.k < this.f) {
                        this.u.c(this.k / 2 % this.u.c, this.g, this.h, 0, 3, bx2);
                        break;
                    }
                    this.v.c((this.k - this.f) / 2 % this.v.c, this.i, this.j, 0, 3, bx2);
                    break;
                }
                case 109: 
                case 110: {
                    this.u.c(this.k / 2 % this.u.c, this.g, this.h, 0, 3, bx2);
                    break;
                }
                case 103: {
                    int n2 = 0;
                    while (n2 < this.ao.length) {
                        this.u.c(this.k / 2 % this.u.c, ak.b(this.ap[n2]) * this.ao[n2] / 1024 + this.g + 2, ak.a(this.ap[n2]) * this.ao[n2] / 1024 + this.h - this.U - 20, 0, 3, bx2);
                        if (this.T <= 0) {
                            bx2.a(fa.db, ak.b(this.ap[n2]) * this.ao[n2] / 1024 + this.g + 2, ak.a(this.ap[n2]) * this.ao[n2] / 1024 + this.h - 10, 3);
                        }
                        ++n2;
                    }
                    break;
                }
                case 6: {
                    if (fu.aj % 2 == 0 && this.M != null && this.M.length > 0) {
                        int n3 = 0;
                        while (n3 < this.M.length) {
                            bx2.a(this.Q[n3 / 2]);
                            bx2.b(this.D / 1000, this.E / 1000, this.M[n3][0] / 1000, this.M[n3][1] / 1000, this.M[n3][2] / 1000, this.M[n3][3] / 1000);
                            ++n3;
                        }
                    }
                    break;
                }
                case 29: 
                case 84: 
                case 107: {
                    int n4 = 0;
                    while (n4 < this.W.c()) {
                        ek ek2 = (ek)this.W.a(n4);
                        if (ek2 != null) {
                            int n5 = 0;
                            if (n4 / 2 < this.Q.length) {
                                n5 = this.Q[n4 / 2];
                            }
                            bx2.a(n5);
                            bx2.a(ek2.a / 1000, ek2.b / 1000, ek2.c / 1000, ek2.d / 1000);
                            if (ek2.j) {
                                bx2.a(ek2.a / 1000 + 1, ek2.b / 1000, ek2.c / 1000 + 1, ek2.d / 1000);
                            }
                        }
                        ++n4;
                    }
                    break;
                }
                case 111: {
                    if (this.k % 5 < 2 || this.k % 5 == 3) {
                        eo eo2;
                        eo eo3;
                        int n6 = 1;
                        while (n6 < this.W.c()) {
                            eo3 = (eo)this.W.a(n6 - 1);
                            eo2 = (eo)this.W.a(n6);
                            bx2.a(16514254);
                            bx2.a(eo3.a / 1000, eo3.b / 1000 - 1, eo2.a / 1000, eo2.b / 1000 - 1);
                            bx2.a(eo3.a / 1000, eo3.b / 1000 + 1, eo2.a / 1000, eo2.b / 1000 + 1);
                            bx2.a(eo3.a / 1000, eo3.b / 1000 + 2, eo2.a / 1000, eo2.b / 1000 + 2);
                            bx2.a(16514254);
                            bx2.a(eo3.a / 1000, eo3.b / 1000, eo2.a / 1000, eo2.b / 1000);
                            ++n6;
                        }
                        n6 = 1;
                        while (n6 < this.X.c()) {
                            eo3 = (eo)this.X.a(n6 - 1);
                            eo2 = (eo)this.X.a(n6);
                            if (eo2.a != -1 && eo3.a != -1) {
                                bx2.a(16514254);
                                bx2.a(eo3.a / 1000, eo3.b / 1000, eo2.a / 1000, eo2.b / 1000);
                                bx2.a(eo3.a / 1000, eo3.b / 1000 + 1, eo2.a / 1000, eo2.b / 1000 + 1);
                            }
                            ++n6;
                        }
                    }
                    break;
                }
                case 10: 
                case 82: {
                    if (this.k % 5 < 2 || this.k % 5 == 3) {
                        eo eo4;
                        eo eo5;
                        int n7 = 1;
                        while (n7 < this.W.c()) {
                            eo5 = (eo)this.W.a(n7 - 1);
                            eo4 = (eo)this.W.a(n7);
                            bx2.a(-985352);
                            bx2.a(eo5.a / 1000, eo5.b / 1000 - 1, eo4.a / 1000, eo4.b / 1000 - 1);
                            bx2.a(eo5.a / 1000, eo5.b / 1000 + 1, eo4.a / 1000, eo4.b / 1000 + 1);
                            bx2.a(eo5.a / 1000, eo5.b / 1000 + 2, eo4.a / 1000, eo4.b / 1000 + 2);
                            bx2.a(-5708810);
                            bx2.a(eo5.a / 1000, eo5.b / 1000, eo4.a / 1000, eo4.b / 1000);
                            ++n7;
                        }
                        n7 = 1;
                        while (n7 < this.X.c()) {
                            eo5 = (eo)this.X.a(n7 - 1);
                            eo4 = (eo)this.X.a(n7);
                            if (eo4.a != -1 && eo5.a != -1) {
                                bx2.a(-985352);
                                bx2.a(eo5.a / 1000, eo5.b / 1000, eo4.a / 1000, eo4.b / 1000);
                                bx2.a(eo5.a / 1000, eo5.b / 1000 + 1, eo4.a / 1000, eo4.b / 1000 + 1);
                            }
                            ++n7;
                        }
                    }
                    break;
                }
                case 11: 
                case 86: 
                case 108: 
                case 114: {
                    eo eo6;
                    if (this.u == null) {
                        return;
                    }
                    int n8 = 0;
                    while (n8 < this.X.c()) {
                        eo6 = (eo)this.X.a(n8);
                        if (eo6.n / 2 <= 3) {
                            this.v.c(eo6.n / 2, eo6.a, eo6.b, 0, 3, bx2);
                        }
                        ++n8;
                    }
                    n8 = 0;
                    while (n8 < this.W.c()) {
                        eo6 = (eo)this.W.a(n8);
                        if (this.k < eo6.n) {
                            this.w.c(ak.f(2), eo6.a - 10, eo6.b + eo6.j * this.k / 1000 - 13, 0, 3, bx2);
                            this.u.c(eo6.d / 2 % this.u.c, eo6.a, eo6.b + eo6.j * this.k / 1000, 0, 3, bx2);
                        }
                        ++n8;
                    }
                    break;
                }
                case 12: {
                    if (this.f < -1) {
                        this.f = -1;
                    }
                    if (this.f != 0) {
                        eo eo7;
                        int n9 = this.W.c() / this.f + 2;
                        int n10 = n9 * this.k;
                        if (n10 > this.W.c()) {
                            n10 = this.W.c();
                        }
                        int n11 = 1;
                        while (n11 < n10) {
                            eo7 = (eo)this.W.a(n11 - 1);
                            eo eo8 = (eo)this.W.a(n11);
                            bx2.a(0);
                            if (this.k <= this.f - 1) {
                                bx2.a(eo7.a / 1000 - this.ac, eo7.b / 1000 - this.ad, eo8.a / 1000 - this.ac, eo8.b / 1000 - this.ad);
                                bx2.a(eo7.a / 1000 + this.ac, eo7.b / 1000 + this.ad, eo8.a / 1000 + this.ac, eo8.b / 1000 + this.ad);
                            }
                            if (this.k <= this.f - 2) {
                                bx2.a(eo7.a / 1000 + 2 * this.ac, eo7.b / 1000 + 2 * this.ad, eo8.a / 1000 + 2 * this.ac, eo8.b / 1000 + 2 * this.ad);
                            }
                            bx2.a(-12636649);
                            bx2.a(eo7.a / 1000, eo7.b / 1000, eo8.a / 1000, eo8.b / 1000);
                            ++n11;
                        }
                        if (this.k <= this.f - 2) {
                            int n12 = this.X.c() / this.f + 2;
                            n10 = n12 * this.k;
                            if (n10 > this.X.c()) {
                                n10 = this.X.c();
                            }
                            n11 = 1;
                            while (n11 < n10) {
                                eo7 = (eo)this.X.a(n11 - 1);
                                eo eo9 = (eo)this.X.a(n11);
                                if (eo9.a != -1 && eo7.a != -1) {
                                    bx2.a(0);
                                    bx2.a(eo7.a / 1000, eo7.b / 1000, eo9.a / 1000, eo9.b / 1000);
                                    bx2.a(eo7.a / 1000 + this.ac, eo7.b / 1000 + this.ad, eo9.a / 1000 + this.ac, eo9.b / 1000 + this.ad);
                                }
                                ++n11;
                            }
                        }
                    }
                    break;
                }
                case 14: 
                case 81: 
                case 115: {
                    if (this.u == null) {
                        return;
                    }
                    int n13 = 0;
                    while (n13 < this.W.c()) {
                        eo eo10 = (eo)this.W.a(n13);
                        if (eo10.n == 0) {
                            this.u.c(this.k % this.u.c, eo10.a / 1000, eo10.b / 1000, 0, 3, bx2);
                        } else if (eo10.n > 0) {
                            this.v.c((eo10.n - 1) / 2 % this.v.c, eo10.a / 1000, eo10.b / 1000 - 4 - eo10.n, 0, 3, bx2);
                        }
                        ++n13;
                    }
                    break;
                }
                case 20: 
                case 113: {
                    if (this.u == null) {
                        return;
                    }
                    int n14 = 0;
                    while (n14 < this.W.c()) {
                        eo eo11 = (eo)this.W.a(n14);
                        if (eo11 != null && !eo11.u) {
                            if (eo11.m == 0) {
                                if (this.d == 20) {
                                    bx2.a(-5324012);
                                } else {
                                    bx2.a(10549488);
                                }
                                bx2.a(eo11.a, eo11.b, eo11.a + 6, eo11.b + 8);
                                bx2.a(eo11.a, eo11.b, eo11.a + 5, eo11.b + 8);
                            } else if (eo11.m == 1 && eo11.n < 2 && this.d != 113) {
                                this.u.a(eo11.n, eo11.a, eo11.b - eo11.j / 2, 0, bx2);
                            }
                        }
                        ++n14;
                    }
                    break;
                }
                case 21: {
                    if (this.u == null) {
                        return;
                    }
                    this.u.c(this.k / 2 % 3, this.g, this.h, 0, 3, bx2);
                    this.v.c(this.k / 2 % 3, this.g, this.h, 0, 3, bx2);
                    break;
                }
                case 22: 
                case 31: 
                case 88: {
                    if (this.u == null) {
                        return;
                    }
                    if (this.d == 31 || this.d == 88) {
                        int n15 = 0;
                        while (n15 < this.W.c()) {
                            eo eo12 = (eo)this.W.a(n15);
                            this.v.c(eo12.n / 2 % this.v.c, eo12.a, eo12.b, this.ab, 3, bx2);
                            ++n15;
                        }
                    }
                    if (this.k < this.f) {
                        this.a(bx2, this.u, this.as, this.g, this.h, false);
                    }
                    break;
                }
                case 23: {
                    if (this.u == null) {
                        return;
                    }
                    int n16 = 0;
                    while (n16 < this.W.c()) {
                        eo eo13 = (eo)this.W.a(n16);
                        this.a(bx2, this.u, this.as, eo13.a, eo13.b, false);
                        ++n16;
                    }
                    break;
                }
                case 25: {
                    if (this.u == null) {
                        return;
                    }
                    int n17 = 0;
                    while (n17 < this.W.c()) {
                        eo eo14 = (eo)this.W.a(n17);
                        if (eo14 != null) {
                            this.v.c(eo14.n % this.v.c, eo14.a, eo14.b, this.ab, 3, bx2);
                        }
                        ++n17;
                    }
                    if (this.d == 25 && this.k < this.f) {
                        this.a(bx2, this.u, this.as, this.g, this.h, false);
                    }
                    break;
                }
                case 26: {
                    if (this.u == null) {
                        return;
                    }
                    int n18 = 0;
                    while (n18 < this.W.c()) {
                        eo eo15 = (eo)this.W.a(n18);
                        if (eo15.n < 7) {
                            this.u.c(eo15.n / 2 % this.u.c, eo15.a, eo15.b, 0, 3, bx2);
                        }
                        ++n18;
                    }
                    if (this.k >= this.f && this.k <= this.f + 5) {
                        this.v.c((this.k - this.f) / 2 % this.v.c, this.i, this.j - 5, 0, 3, bx2);
                    }
                    break;
                }
                case 27: {
                    int n19 = 0;
                    while (n19 < this.W.c()) {
                        eo eo16 = (eo)this.W.a(n19);
                        if (eo16.n < 3) {
                            this.u.c(eo16.n % this.u.c, eo16.a, eo16.b, 0, 3, bx2);
                        }
                        ++n19;
                    }
                    break;
                }
                case 28: {
                    if (this.u == null) {
                        return;
                    }
                    this.u.c(this.k / 2 % this.u.c, this.g, this.h - this.u.b, 0, 17, bx2);
                    break;
                }
                case 30: {
                    int n20 = 0;
                    while (n20 < this.W.c()) {
                        eo eo17 = (eo)this.W.a(n20);
                        if (eo17 != null && eo17.n < 5) {
                            if (eo17.n < 4) {
                                this.u.c(eo17.n % this.u.c, eo17.a / 1000, eo17.b / 1000, 0, 3, bx2);
                            } else {
                                this.u.c(3, eo17.a / 1000, eo17.b / 1000, 0, 3, bx2);
                            }
                        }
                        ++n20;
                    }
                    break;
                }
                case 34: {
                    if (this.u == null) {
                        return;
                    }
                    int n21 = 0;
                    while (n21 < this.W.c()) {
                        eo eo18 = (eo)this.W.a(n21);
                        int n22 = 0;
                        if (eo18.i < 0) {
                            n22 = 2;
                        }
                        this.u.c(eo18.n % this.u.c, eo18.a, eo18.b, n22, 3, bx2);
                        if (eo18.n % 3 != 2 && this.s != null) {
                            this.v.c(eo18.n % this.v.c, this.s.aY, this.s.aZ - this.s.be / 2, 0, 3, bx2);
                        }
                        ++n21;
                    }
                    break;
                }
                case 40: {
                    eo eo19;
                    if (this.u == null) {
                        return;
                    }
                    int n23 = 0;
                    while (n23 < this.W.c()) {
                        eo19 = (eo)this.W.a(n23);
                        if (eo19 != null) {
                            int n24 = (eo19.a + eo19.i) / 1000;
                            int n25 = (eo19.b + eo19.j) / 1000;
                            if (this.k / 2 % 2 == 0) {
                                this.a(bx2, this.u, eo19.p, n24, n25, false);
                            } else {
                                this.a(bx2, this.w, eo19.p, n24, n25, false);
                            }
                        }
                        ++n23;
                    }
                    n23 = 0;
                    while (n23 < this.X.c()) {
                        eo19 = (eo)this.X.a(n23);
                        this.v.c(this.k % this.v.c, eo19.a / 1000, eo19.b / 1000, 0, 3, bx2);
                        ++n23;
                    }
                    break;
                }
                case 41: 
                case 83: {
                    int n26 = 0;
                    while (n26 < this.W.c()) {
                        eo eo20 = (eo)this.W.a(n26);
                        this.u.c(eo20.n % this.u.c, eo20.a, eo20.b, 0, 3, bx2);
                        ++n26;
                    }
                    break;
                }
                case 42: {
                    this.u.c(this.k / 4 % this.u.c, this.g, this.h, 0, 3, bx2);
                    if (this.k < this.f / 2) {
                        int n27 = 0;
                        while (n27 < this.W.c()) {
                            eo eo21 = (eo)this.W.a(n27);
                            bx2.a(-1);
                            if (eo21.p == 1) {
                                bx2.a(-7309104);
                            }
                            if (eo21.o == 1) {
                                bx2.a(this.g + eo21.a, this.h + eo21.b, this.g + eo21.a, this.h + eo21.b - eo21.h);
                            }
                            if (eo21.p == 2) {
                                bx2.a(-7309104);
                                bx2.a(this.g + eo21.a + 1, this.h + eo21.b, this.g + eo21.a + 1, this.h + eo21.b - eo21.h);
                            }
                            ++n27;
                        }
                        break;
                    }
                    this.v.c(0, this.g, this.h - 50 - (this.k - this.f / 2 << 1), 0, 3, bx2);
                    break;
                }
                case 43: {
                    this.u.c(this.k / 2 % this.u.c, this.g, this.h - 10, 0, 3, bx2);
                    int n28 = 0;
                    while (n28 < this.W.c()) {
                        eo eo22 = (eo)this.W.a(n28);
                        bx2.a(-1);
                        if (eo22.p == 1) {
                            bx2.a(-7309104);
                        }
                        if (eo22.o == 1) {
                            bx2.a(this.g + eo22.a, this.h + eo22.b, this.g + eo22.a, this.h + eo22.b - eo22.h);
                        }
                        if (eo22.p == 2) {
                            bx2.a(-7309104);
                            bx2.a(this.g + eo22.a + 1, this.h + eo22.b, this.g + eo22.a + 1, this.h + eo22.b - eo22.h);
                        }
                        ++n28;
                    }
                    break;
                }
                case 46: {
                    if (this.u == null) {
                        return;
                    }
                    if (this.k < 3) {
                        if (this.s != null) {
                            this.u.c(this.k % this.u.c, this.i, this.j - this.s.be / 2, 0, 3, bx2);
                        }
                        break;
                    }
                    this.v.c(this.k / 2 % this.v.c, this.i, this.j + 5, ak.f(2) == 0 ? 0 : 2, 33, bx2);
                    break;
                }
                case 112: {
                    int n29 = 0;
                    while (n29 < this.W.c()) {
                        eo eo23 = (eo)this.W.a(n29);
                        if (eo23 != null && this.k >= eo23.o && this.k <= this.f - 3 + eo23.o) {
                            this.v.c((this.k / 3 + eo23.o) % this.v.c, eo23.a / 1000, eo23.b / 1000 + 4, eo23.m, 33, bx2);
                        }
                        ++n29;
                    }
                    break;
                }
                case 47: {
                    int n30 = 0;
                    while (n30 < this.W.c()) {
                        eo eo24 = (eo)this.W.a(n30);
                        if (eo24 != null && this.k >= eo24.o && this.k <= this.f - 3 + eo24.o) {
                            this.u.c(eo24.p, eo24.a / 1000, eo24.b / 1000, eo24.m, 33, bx2);
                            this.v.c((this.k / 3 + eo24.o) % this.v.c, eo24.a / 1000, eo24.b / 1000 + 4, eo24.m, 33, bx2);
                        }
                        ++n30;
                    }
                    break;
                }
                case 49: {
                    if (this.u == null) {
                        return;
                    }
                    if (this.k < 6) {
                        this.v.c(this.k / 2, this.D, this.E, 0, 3, bx2);
                    }
                    int n31 = 0;
                    while (n31 < this.W.c()) {
                        eo eo25 = (eo)this.W.a(n31);
                        this.u.c(eo25.n % this.u.c, eo25.a, eo25.b, 0, 3, bx2);
                        ++n31;
                    }
                    if (this.k >= this.f && this.k < this.f + 6) {
                        this.v.c((this.k - this.f) / 2, this.i, this.j, 0, 3, bx2);
                    }
                    break;
                }
                case 50: {
                    if (this.k < 3 && this.u != null) {
                        this.u.c(this.k % this.u.c, this.g, this.h, this.ab, this.as, bx2);
                    }
                    break;
                }
                case 125: {
                    int n32 = 0;
                    while (n32 < this.L) {
                        if (n32 == this.L - 1) {
                            bx2.a(720469);
                        } else {
                            bx2.a(-1);
                        }
                        bx2.a(this.g, this.h, this.D + n32 * this.F, this.E + n32 * this.G);
                        bx2.a(this.g - n32 * this.F, this.h - n32 * this.G, this.D - n32 * this.F, this.E - n32 * this.G);
                        ++n32;
                    }
                    break;
                }
                case 126: {
                    int n33 = 0;
                    while (n33 < this.L) {
                        if (n33 == this.L - 1) {
                            bx2.a(15771896);
                        } else {
                            bx2.a(-1);
                        }
                        bx2.a(this.g, this.h, this.D + n33 * this.F, this.E + n33 * this.G);
                        bx2.a(this.g - n33 * this.F, this.h - n33 * this.G, this.D - n33 * this.F, this.E - n33 * this.G);
                        ++n33;
                    }
                    break;
                }
                case 106: {
                    if (this.u == null) {
                        return;
                    }
                    this.u.c(this.k % this.u.c, this.g, this.h, 0, 3, bx2);
                    int n34 = 0;
                    while (n34 < this.L) {
                        if (n34 == this.L - 1) {
                            bx2.a(720469);
                        } else {
                            bx2.a(-1);
                        }
                        bx2.a(this.g + n34 * this.F, this.h + n34 * this.G, this.D + n34 * this.F, this.E + n34 * this.G);
                        bx2.a(this.g - n34 * this.F, this.h - n34 * this.G, this.D - n34 * this.F, this.E - n34 * this.G);
                        ++n34;
                    }
                    n34 = 0;
                    while (n34 < this.W.c()) {
                        eo eo26 = (eo)this.W.a(n34);
                        if (eo26 != null) {
                            this.v.c(eo26.n % this.v.c, eo26.a, eo26.b, 0, 3, bx2);
                        }
                        ++n34;
                    }
                    break;
                }
                case 105: {
                    int n35;
                    if (this.u == null) {
                        return;
                    }
                    if (this.k < this.f) {
                        this.u.c(this.k % this.u.c, this.g, this.h, 0, 3, bx2);
                        if (this.k > 8) {
                            n35 = this.f - this.k;
                            if (n35 < 1) {
                                n35 = 1;
                            }
                            int n36 = 0;
                            while (n36 < n35) {
                                if (n36 == n35 - 1) {
                                    bx2.a(720469);
                                } else {
                                    bx2.a(-1);
                                }
                                bx2.a(this.g + n36 * this.F, this.h + n36 * this.G, this.D + n36 * this.F, this.E + n36 * this.G);
                                bx2.a(this.g - n36 * this.F, this.h - n36 * this.G, this.D - n36 * this.F, this.E - n36 * this.G);
                                ++n36;
                            }
                        }
                    }
                    n35 = 0;
                    while (n35 < this.W.c()) {
                        eo eo27 = (eo)this.W.a(n35);
                        if (eo27 != null) {
                            this.v.c(eo27.n % this.v.c, eo27.a, eo27.b, 0, 3, bx2);
                        }
                        ++n35;
                    }
                    break;
                }
                case 51: {
                    int n37;
                    if (this.u == null) {
                        return;
                    }
                    if (this.k < this.f) {
                        this.u.c(this.k % this.u.c, this.g, this.h, 0, 3, bx2);
                        if (this.k > 8) {
                            n37 = this.f - this.k;
                            if (n37 < 1) {
                                n37 = 1;
                            }
                            int n38 = 0;
                            while (n38 < n37) {
                                if (n38 == n37 - 1) {
                                    bx2.a(-65536);
                                } else {
                                    bx2.a(-1);
                                }
                                bx2.a(this.g + n38 * this.F, this.h + n38 * this.G, this.D + n38 * this.F, this.E + n38 * this.G);
                                bx2.a(this.g - n38 * this.F, this.h - n38 * this.G, this.D - n38 * this.F, this.E - n38 * this.G);
                                ++n38;
                            }
                        }
                    }
                    n37 = 0;
                    while (n37 < this.W.c()) {
                        eo eo28 = (eo)this.W.a(n37);
                        if (eo28 != null) {
                            this.v.c(eo28.n % this.v.c, eo28.a, eo28.b, 0, 3, bx2);
                        }
                        ++n37;
                    }
                    break;
                }
                case 52: 
                case 54: {
                    if (this.u == null) {
                        return;
                    }
                    this.u.c(this.k / 2 % this.u.c, this.i, this.j, ak.f(2) == 0 ? 0 : 2, 33, bx2);
                    int n39 = 0;
                    while (n39 < this.W.c()) {
                        eo eo29 = (eo)this.W.a(n39);
                        this.v.c(eo29.n / 2 % this.v.c, eo29.a, eo29.b, 0, 3, bx2);
                        ++n39;
                    }
                    break;
                }
                case 53: 
                case 64: 
                case 78: 
                case 104: {
                    if (this.u == null) {
                        return;
                    }
                    int n40 = 0;
                    while (n40 < this.W.c()) {
                        eo eo30 = (eo)this.W.a(n40);
                        if (this.k <= this.f) {
                            int n41 = 0;
                            int n42 = 3;
                            if (this.k > this.f - 5) {
                                n41 = this.f - this.k;
                                n42 = 5;
                            } else {
                                n41 = 2;
                            }
                            bx2.a(this.u.d, 0, 0, this.u.a, this.u.b / n42 * (n41 + 1), 0, eo30.a, eo30.b, 33);
                            if (this.k < 3) {
                                this.v.c(this.k, eo30.a, eo30.b + 10, 0, 33, bx2);
                            }
                        }
                        ++n40;
                    }
                    break;
                }
                case 55: {
                    if (this.u == null) {
                        return;
                    }
                    if (this.k < 6) {
                        this.u.c(this.k / 2, this.i, this.j, 0, 3, bx2);
                    }
                    int n43 = 0;
                    while (n43 < this.W.c()) {
                        if (n43 < this.W.c()) {
                            ek ek3 = (ek)this.W.a(n43);
                            bx2.a(-7);
                            if (ek3.i == 1) {
                                bx2.a(-462656);
                            }
                            bx2.a(ek3.a, ek3.b, ek3.c, ek3.d);
                            if (ek3.j) {
                                bx2.a(-466864);
                                bx2.a(ek3.a + 1, ek3.b - 1, ek3.c + 1, ek3.d - 1);
                            }
                        }
                        ++n43;
                    }
                    break;
                }
                case 56: {
                    if (this.A == 10) {
                        this.u.c(this.k / 2 % this.u.c, this.g, this.h + 5, 0, 33, bx2);
                        break;
                    }
                    if (this.A == 11) {
                        this.u.c(this.k % this.u.c, this.g, this.h + 5, 0, 33, bx2);
                    }
                    break;
                }
                case 57: 
                case 70: {
                    int n44 = this.W.c() - 1;
                    while (n44 >= 0) {
                        ek ek4 = (ek)this.W.a(n44);
                        if (ek4 != null && ek4.g < 6) {
                            bx2.a(this.Q[n44]);
                            bx2.a(ek4.a / 1000, ek4.b / 1000, ek4.c / 1000, ek4.d / 1000);
                            if (ek4.j) {
                                bx2.a(ek4.a / 1000 + 1, ek4.b / 1000 + 1, ek4.c / 1000 + 1, ek4.d / 1000);
                            }
                        }
                        --n44;
                    }
                    break;
                }
                case 58: {
                    if (this.k < 2) {
                        bx2.a(-1);
                        bx2.c(this.g - 9, p.d.b, 18, (this.h - p.d.b) / 2 * (this.k + 1));
                        bx2.a(-7309104);
                        bx2.c(this.g - 10, p.d.b, 2, (this.h - p.d.b) / 2 * (this.k + 1));
                        bx2.c(this.g + 9, p.d.b, 2, (this.h - p.d.b) / 2 * (this.k + 1));
                    } else if (this.k < 8) {
                        bx2.a(-1);
                        bx2.c(this.g - 9 + (this.k - 2) / 2 * 3, p.d.b, 18 - (this.k - 2) / 2 * 6, this.h - p.d.b);
                        bx2.a(-7309104);
                        bx2.c(this.g - 10 + (this.k - 2) / 2 * 3, p.d.b, 2, this.h - p.d.b);
                        bx2.c(this.g + 9 - (this.k - 2) / 2 * 3, p.d.b, 2, this.h - p.d.b);
                    }
                    if (this.k > 1 && this.k < 11) {
                        this.u.c(3 + (this.k - 2) / 3, this.g, this.h + 5, 0, 33, bx2);
                    }
                    int n45 = 0;
                    while (n45 < this.W.c()) {
                        eo eo31 = (eo)this.W.a(n45);
                        this.v.c(this.k < 8 ? 0 : 1, eo31.a, eo31.b + 4, 0, 33, bx2);
                        ++n45;
                    }
                    break;
                }
                case 61: 
                case 77: {
                    if (this.u == null) {
                        return;
                    }
                    int n46 = 0;
                    while (n46 < this.W.c()) {
                        eo eo32 = (eo)this.W.a(n46);
                        if (this.k < eo32.n) {
                            int n47 = 0;
                            while (n47 < eo32.s.c()) {
                                eo eo33 = (eo)eo32.s.a(n47);
                                if (eo33.m == 1) {
                                    this.w.c(0, eo33.a, eo33.b + eo32.j * this.k / 1000, 0, 3, bx2);
                                } else {
                                    this.v.c(eo33.p, eo33.a, eo33.b + eo32.j * this.k / 1000, 0, 3, bx2);
                                }
                                ++n47;
                            }
                            this.u.c(eo32.m, eo32.a, eo32.b + eo32.j * this.k / 1000, 0, 3, bx2);
                        }
                        ++n46;
                    }
                    break;
                }
                case 62: {
                    if (this.u == null) {
                        return;
                    }
                    int n48 = 0;
                    while (n48 < this.W.c()) {
                        eo eo34 = (eo)this.W.a(n48);
                        if (eo34.n > 0) {
                            this.a(bx2, this.u, eo34.p, eo34.a, eo34.b, false);
                        }
                        ++n48;
                    }
                    break;
                }
                case 63: {
                    if (this.u == null) {
                        return;
                    }
                    int n49 = 0;
                    while (n49 < this.W.c()) {
                        eo eo35 = (eo)this.W.a(n49);
                        if (eo35.n > 0) {
                            this.a(bx2, this.u, eo35.p, eo35.a, eo35.b, false);
                        }
                        ++n49;
                    }
                    break;
                }
                case 73: {
                    eo eo36;
                    if (this.u == null) {
                        return;
                    }
                    int n50 = 0;
                    while (n50 < this.X.c()) {
                        eo36 = (eo)this.X.a(n50);
                        this.v.c(eo36.n / 2 % this.v.c, eo36.a, eo36.b, this.ab, 3, bx2);
                        ++n50;
                    }
                    n50 = 0;
                    while (n50 < this.W.c()) {
                        eo36 = (eo)this.W.a(n50);
                        if (eo36.n > 0) {
                            this.a(bx2, this.u, eo36.p, eo36.a, eo36.b, false);
                        }
                        ++n50;
                    }
                    break;
                }
                case 67: {
                    if (this.u == null) {
                        return;
                    }
                    this.u.c(this.k / 2, this.D, this.E, 0, 3, bx2);
                    if (this.k < this.f && this.v != null) {
                        this.v.c(this.k % this.v.c, this.g, this.h, 0, 3, bx2);
                    }
                    break;
                }
                case 68: {
                    if (this.k < this.f) {
                        if (this.A == 0) {
                            this.u.c(this.k, this.g, this.h, 0, 3, bx2);
                            break;
                        }
                        this.u.c(this.k / 2, this.g, this.h, 0, 3, bx2);
                    }
                    break;
                }
                case 69: {
                    this.u.c(this.k / 4 % this.u.c, this.g, this.h, 0, 3, bx2);
                    break;
                }
                case 71: {
                    if (this.k < 6) {
                        this.v.c(this.k / 2, this.g, this.h + this.af.be / 2, 0, 33, bx2);
                    }
                    int n51 = 0;
                    while (n51 < this.W.c()) {
                        eo eo37 = (eo)this.W.a(n51);
                        if (this.k <= this.f) {
                            int n52 = 0;
                            n52 = this.k < 3 ? this.k : (this.k > this.f - 3 ? this.f - this.k : ak.c(2, 4));
                            this.u.c(n52, eo37.a, eo37.b, 0, 33, bx2);
                            if (this.k < 6) {
                                this.v.c(this.k / 2, eo37.a, eo37.b + 10, 0, 33, bx2);
                            }
                        }
                        ++n51;
                    }
                    break;
                }
                case 72: {
                    if (this.u == null) {
                        return;
                    }
                    if (this.k < this.f) {
                        this.v.c(this.k / 2 % this.v.c, this.g, this.h, 0, 3, bx2);
                    }
                    int n53 = 0;
                    while (n53 < this.W.c()) {
                        ar ar2 = (ar)this.W.a(n53);
                        this.a(bx2, this.u, ar2.e, ar2.a, ar2.b, false);
                        ++n53;
                    }
                    break;
                }
                case 74: {
                    if (this.u == null) {
                        return;
                    }
                    if (this.k < this.f) {
                        this.u.c(this.k / 2 % this.u.c, this.g, this.h + this.af.be / 2, 0, 33, bx2);
                    }
                    int n54 = 0;
                    while (n54 < this.W.c()) {
                        ar ar3 = (ar)this.W.a(n54);
                        this.u.c(this.k / 2 % this.u.c, ar3.a, ar3.b, this.ab, 33, bx2);
                        ++n54;
                    }
                    break;
                }
                case 75: {
                    if (this.u == null) {
                        return;
                    }
                    int n55 = 0;
                    while (n55 < this.W.c()) {
                        eo eo38 = (eo)this.W.a(n55);
                        if (this.k <= this.f) {
                            int n56 = 0;
                            n56 = this.k < 5 ? this.k / 2 : (0 > this.f - 5 ? (this.f - this.k) / 2 : ak.c(2, 4));
                            this.u.c(n56, eo38.a, eo38.b, 0, 33, bx2);
                        }
                        ++n55;
                    }
                    break;
                }
                case 76: {
                    if (this.u == null) {
                        return;
                    }
                    if (this.k < 6) {
                        this.v.c(this.k / 2 % this.v.c, this.g, this.h, 0, 3, bx2);
                    }
                    int n57 = 0;
                    while (n57 < this.W.c()) {
                        eo eo39 = (eo)this.W.a(n57);
                        this.u.c(ak.f(3), eo39.a / 1000 + ak.g(5), eo39.b / 1000 + ak.g(5), 0, 3, bx2);
                        ++n57;
                    }
                    break;
                }
                case 85: {
                    if (!(this.s == null || this.s.cK || this.s.bF || this.s.cL)) {
                        int n58 = this.W.c() - 1;
                        while (n58 >= 0) {
                            ek ek5 = (ek)this.W.a(n58);
                            if (ek5 != null) {
                                int n59 = 0;
                                n59 = c[0][ek5.i];
                                bx2.a(n59);
                                bx2.a(ek5.a, ek5.b, ek5.c, ek5.d);
                                if (ek5.j) {
                                    bx2.a(ek5.a + 1, ek5.b, ek5.c + 1, ek5.d);
                                }
                            }
                            --n58;
                        }
                    }
                    break;
                }
                case 87: {
                    this.u.c(this.k / 2 % this.u.c, this.g, this.h, 0, 3, bx2);
                    break;
                }
                case 89: 
                case 92: {
                    if (this.u == null) {
                        return;
                    }
                    if (this.d == 89 || this.d == 92) {
                        int n60 = 0;
                        while (n60 < this.W.c()) {
                            eo eo40 = (eo)this.W.a(n60);
                            this.v.c(eo40.n / 2 % this.v.c, eo40.a, eo40.b, this.ab, 3, bx2);
                            ++n60;
                        }
                    }
                    if (this.k < this.f) {
                        this.a(bx2, this.u, this.as, this.g, this.h, false);
                    }
                    break;
                }
                case 90: {
                    this.b(bx2);
                    break;
                }
                case 91: {
                    this.c(bx2);
                    break;
                }
                case 93: {
                    if (this.k < 6) {
                        this.v.c(this.k / 2, this.g, this.h + this.af.be / 2, 0, 33, bx2);
                    }
                    int n61 = 0;
                    while (n61 < this.W.c()) {
                        eo eo41 = (eo)this.W.a(n61);
                        if (this.k <= this.f) {
                            int n62 = 0;
                            n62 = this.k < 3 ? this.k : (this.k > this.f - 3 ? this.f - this.k : ak.c(2, 4));
                            this.u.c(n62, eo41.a, eo41.b, 0, 33, bx2);
                        }
                        ++n61;
                    }
                    break;
                }
                case 101: {
                    if (this.ai) {
                        cg.aJ.c(this.az[this.ay], this.g - 8, this.h - (17 + (this.s.ee != -1 ? this.s.eb : 0)), 0, 33, bx2);
                    }
                    break;
                }
                case 102: {
                    cg.aI.c(this.aB[this.aA], this.g, this.h - (this.aw + (this.s.ee != -1 ? this.s.eb : 0)), 0, 33, bx2);
                    break;
                }
                case 94: {
                    if (this.k < 0) {
                        return;
                    }
                    if (this.u != null && this.s != null) {
                        this.u.c(this.t[this.k], this.s.aY + 2, this.s.aZ + 8, 0, 33, bx2);
                    }
                    break;
                }
                case 95: {
                    if (this.k % 5 < 2 || this.k % 5 == 3) {
                        eo eo42;
                        eo eo43;
                        int n63 = 1;
                        while (n63 < this.W.c()) {
                            eo43 = (eo)this.W.a(n63 - 1);
                            eo42 = (eo)this.W.a(n63);
                            bx2.a(-5498433);
                            bx2.a(eo43.a / 1000, eo43.b / 1000 - 1, eo42.a / 1000, eo42.b / 1000 - 1);
                            bx2.a(eo43.a / 1000, eo43.b / 1000 + 1, eo42.a / 1000, eo42.b / 1000 + 1);
                            bx2.a(eo43.a / 1000, eo43.b / 1000 + 2, eo42.a / 1000, eo42.b / 1000 + 2);
                            bx2.a(-1660952);
                            bx2.a(eo43.a / 1000, eo43.b / 1000, eo42.a / 1000, eo42.b / 1000);
                            ++n63;
                        }
                        n63 = 1;
                        while (n63 < this.X.c()) {
                            eo43 = (eo)this.X.a(n63 - 1);
                            eo42 = (eo)this.X.a(n63);
                            if (eo42.a != -1 && eo43.a != -1) {
                                bx2.a(-5498433);
                                bx2.a(eo43.a / 1000, eo43.b / 1000, eo42.a / 1000, eo42.b / 1000);
                                bx2.a(eo43.a / 1000, eo43.b / 1000 + 1, eo42.a / 1000, eo42.b / 1000 + 1);
                            }
                            ++n63;
                        }
                    }
                    break;
                }
                case 96: {
                    if (this.u == null) {
                        return;
                    }
                    if (this.d == 96) {
                        int n64 = 0;
                        while (n64 < this.W.c()) {
                            eo eo44 = (eo)this.W.a(n64);
                            this.v.c(eo44.n / 2 % this.v.c, eo44.a, eo44.b, this.ab, 3, bx2);
                            ++n64;
                        }
                    }
                    if (this.k < this.f) {
                        this.a(bx2, this.u, this.as, this.g, this.h, false);
                    }
                    break;
                }
                case 97: {
                    int n65;
                    if (this.u == null) {
                        return;
                    }
                    if (this.k < this.f) {
                        this.u.c(this.k % this.u.c, this.g, this.h, 0, 3, bx2);
                        if (this.k > 8) {
                            n65 = this.f - this.k;
                            if (n65 < 1) {
                                n65 = 1;
                            }
                            int n66 = 0;
                            while (n66 < n65) {
                                if (n66 == n65 - 1) {
                                    bx2.a(-2560);
                                } else {
                                    bx2.a(-1);
                                }
                                bx2.a(this.g + n66 * this.F, this.h + n66 * this.G, this.al + n66 * this.F, this.am + n66 * this.G);
                                bx2.a(this.g - n66 * this.F, this.h - n66 * this.G, this.al - n66 * this.F, this.am - n66 * this.G);
                                ++n66;
                            }
                        }
                    }
                    n65 = 0;
                    while (n65 < this.W.c()) {
                        eo eo45 = (eo)this.W.a(n65);
                        if (eo45 != null) {
                            this.v.c(eo45.n % this.v.c, eo45.a, eo45.b, 0, 3, bx2);
                        }
                        ++n65;
                    }
                    break;
                }
                case 98: {
                    if (this.u == null) {
                        return;
                    }
                    if (this.d == 98) {
                        int n67 = 0;
                        while (n67 < this.W.c()) {
                            eo eo46 = (eo)this.W.a(n67);
                            this.v.c(eo46.n / 2 % this.v.c, eo46.a, eo46.b, this.ab, 3, bx2);
                            ++n67;
                        }
                    }
                    if (this.k < this.f) {
                        this.a(bx2, this.u, this.as, this.g, this.h, false);
                    }
                    break;
                }
                case 99: {
                    if (this.u == null) {
                        return;
                    }
                    if (this.k < this.f) {
                        this.a(bx2, this.u, this.as, this.g, this.h, false);
                    }
                    break;
                }
            }
        }
        catch (Exception exception) {
            this.c();
        }
        this.ax = 0;
    }

    public final void a() {
        ++this.k;
        ++this.q;
        try {
            int n2;
            if (this.s != null) {
                this.H = this.s.aY;
                this.I = this.s.aZ - this.s.be / 2;
            }
            if (this.k == this.V && this.V > 0) {
                n2 = 1;
                if (dx.h && cf.d(fu.q.d)) {
                    n2 = 0;
                }
                if (!this.ah && n2 != 0) {
                    this.e();
                }
                this.b();
            }
            n2 = 1;
            switch (this.d) {
                case 124: {
                    this.g += this.o;
                    this.h += this.p;
                    if (this.p <= 5) {
                        ++this.p;
                    }
                    if (this.h + this.p > this.ar) {
                        this.x = true;
                        cs.t = 103;
                        boolean bl2 = false;
                        this.c();
                        int n3 = 0;
                        while (n3 < 16) {
                            int n4 = 24 * at[this.av][n3] + ak.c(10, 100);
                            n2 = 24 * au[this.av][n3] + ak.c(10, 100);
                            cn.a(36, n4, n2);
                            cn.a(9, n4, n2);
                            ++n3;
                        }
                    }
                    break;
                }
                case 0: {
                    this.F();
                    break;
                }
                case 1: 
                case 22: 
                case 38: {
                    if (fa.c(this.g, this.i, this.h, this.j) <= 8 || this.k >= this.f) {
                        if (this.d == 22) {
                            if (this.s != null) {
                                cn.a(7, this.i, this.j + this.s.be / 4);
                            }
                        } else if (this.d == 38) {
                            cn.a(2, this.i, this.j);
                        }
                        this.c();
                    }
                    break;
                }
                case 109: 
                case 110: {
                    eo eo2;
                    if (this.W.c() > 0 && (eo2 = (eo)this.W.a(0)) != null) {
                        this.g = eo2.a;
                        this.h = eo2.b;
                        this.W.d(eo2);
                    }
                    if (this.W.c() <= 0) {
                        this.c();
                        if (this.d == 109) {
                            cn.a(15, this.i, this.j + this.s.be / 4);
                            break;
                        }
                        cn.a(29, this.g + 3, this.h + this.p * this.k / 1000 + 10);
                    }
                    break;
                }
                case 59: {
                    if (this.k >= this.f + 6) {
                        this.c();
                    }
                    break;
                }
                case 31: {
                    if (this.k < this.f && this.k > 1) {
                        eo eo3 = new eo();
                        new eo().a = this.g - this.o;
                        eo3.b = this.h - this.p;
                        this.W.a(eo3);
                    } else if (this.W.c() == 0 && this.k >= this.f) {
                        this.c();
                    }
                    if (this.k == this.f && this.s != null) {
                        cn.a(36, this.i, this.j + this.s.be / 4);
                        cn.a(14, this.i, this.j + this.s.be / 4);
                    }
                    int n5 = 0;
                    while (n5 < this.W.c()) {
                        eo eo4 = (eo)this.W.a(n5);
                        ++eo4.n;
                        if (eo4.n / 2 > 3) {
                            this.W.d(eo4);
                            --n5;
                        }
                        ++n5;
                    }
                    break;
                }
                case 6: {
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 111: {
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 10: {
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 82: {
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 11: 
                case 86: 
                case 108: 
                case 114: {
                    eo eo5;
                    int n6 = 0;
                    while (n6 < this.W.c()) {
                        eo5 = (eo)this.W.a(n6);
                        if (this.k == eo5.n) {
                            if (this.d == 11) {
                                cs.t = 103;
                            }
                            if (this.d != 114) {
                                cn.a(0, eo5.a, eo5.b + eo5.j * this.k / 1000 - 5);
                                cn.a(9, eo5.a, eo5.b + eo5.j * this.k / 1000 + 5);
                                cn.a(26, eo5.a, eo5.b + eo5.j * this.k / 1000 + 10);
                            } else {
                                cn.a(49, eo5.a, eo5.b + eo5.j * this.k / 1000 + 10);
                                cn.a(28, eo5.a, eo5.b + eo5.j * this.k / 1000 + 10);
                            }
                        } else if (this.k < eo5.n) {
                            eo5.a += eo5.i;
                            n2 = 0;
                            if (ak.f(2) == 0) {
                                eo eo6 = new eo();
                                new eo().a = eo5.a - eo5.i;
                                eo6.b = eo5.b + eo5.j * (this.k - 1) / 1000;
                                this.X.a(eo6);
                            }
                        }
                        ++n6;
                    }
                    n6 = 0;
                    while (n6 < this.X.c()) {
                        eo5 = (eo)this.X.a(n6);
                        ++eo5.n;
                        if (eo5.n / 2 > 3 && this.ax == 0) {
                            this.X.d(eo5);
                            --n6;
                        }
                        ++n6;
                    }
                    if (n2 != 0) {
                        this.c();
                    }
                    break;
                }
                case 12: {
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 14: 
                case 81: 
                case 115: {
                    int n7 = 0;
                    while (n7 < this.W.c()) {
                        eo eo7 = (eo)this.W.a(n7);
                        if (eo7.n == 0) {
                            n2 = 0;
                            if (this.k >= this.f) {
                                eo7.n = 1;
                            } else {
                                int n8;
                                eo7.a += eo7.i;
                                eo7.b += eo7.j;
                                if (!(this.d != 14 && this.d != 115 && this.k <= 6 || (n8 = fu.q.a(eo7.a / 1000, eo7.b / 1000)) != -1 && n8 != 1 && dy.a(eo7.a / 1000, eo7.b / 1000, this.u.a, this.u.b))) {
                                    eo7.n = 1;
                                }
                            }
                        } else if (eo7.n > 0) {
                            ++eo7.n;
                            if ((eo7.n - 1) / 2 >= this.v.c) {
                                eo7.n = -1;
                                this.W.d(eo7);
                            }
                            n2 = 0;
                        }
                        ++n7;
                    }
                    if (n2 != 0) {
                        this.c();
                    }
                    break;
                }
                case 20: 
                case 113: {
                    int n9 = 0;
                    while (n9 < this.W.c()) {
                        eo eo8 = (eo)this.W.a(n9);
                        if (eo8.m == 0) {
                            eo8.a();
                            if (eo8.n >= eo8.o) {
                                eo8.m = 1;
                                eo8.n = 0;
                                if (!fu.C && ak.f(4) == 0) {
                                    cn.a(this.d == 20 ? 24 : 10, eo8.a, eo8.b);
                                }
                            }
                        } else if (eo8.m == 1) {
                            ++eo8.n;
                            if (eo8.n >= 2 && this.ax == 0) {
                                this.W.d(eo8);
                                --n9;
                            }
                        }
                        ++n9;
                    }
                    if (this.k < this.f) {
                        if (!fu.C || fu.aj % 2 == 0) {
                            this.E = p.d.b - ak.c(10, 20);
                            this.m();
                        }
                    } else if (this.W.c() == 0) {
                        this.c();
                    }
                    break;
                }
                case 21: {
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 26: {
                    int n10 = 0;
                    while (n10 < this.W.c()) {
                        eo eo9 = (eo)this.W.a(n10);
                        ++eo9.n;
                        if (eo9.n >= 7) {
                            this.W.d(eo9);
                            --n10;
                        }
                        ++n10;
                    }
                    if (this.k <= this.f) {
                        eo eo10 = new eo();
                        new eo().a = this.g;
                        eo10.b = this.h;
                        this.W.a(eo10);
                        break;
                    }
                    if (this.k == this.f + 1 && this.d == 26) {
                        cs.t = 103;
                    }
                    if (this.W.c() == 0 && this.k > this.f + 5) {
                        this.c();
                    }
                    break;
                }
                case 27: {
                    int n11 = 0;
                    while (n11 < this.W.c()) {
                        eo eo11 = (eo)this.W.a(n11);
                        ++eo11.n;
                        if (eo11.n >= 3) {
                            this.W.d(eo11);
                            --n11;
                        }
                        ++n11;
                    }
                    if (this.k < this.f) {
                        if (this.k == 0) {
                            cn.a(6, this.g, this.h);
                            this.b(this.g, this.i, this.h, this.j);
                        }
                        eo eo12 = new eo();
                        new eo().a = this.g;
                        eo12.b = this.h - 10;
                        this.W.a(eo12);
                    } else if (this.af != null) {
                        if (this.k == this.f) {
                            if (this.af.cF != 4 && this.af.cF != 3) {
                                this.af.cF = 2;
                                this.af.cP = 6;
                                this.af.ce = 5;
                            }
                        } else if (this.k == this.f + 5 && this.af.cF == 2) {
                            this.k = 0;
                            this.af.cF = 0;
                        }
                        if (this.af.bF) {
                            this.af.bF = false;
                        }
                        if (this.W.c() == 0) {
                            if (this.af.cF == 2) {
                                this.k = 0;
                                this.af.cF = 0;
                            }
                            this.c();
                            n11 = fu.q.a(this.af.aY, this.af.aZ);
                            this.af.cV = n11 == 2;
                        }
                    }
                    if (this.k == this.V && this.s != null) {
                        cn.a(5, this.s.aY, this.s.aZ - this.s.be / 2);
                    }
                    break;
                }
                case 28: {
                    if (this.k >= this.f) {
                        this.c();
                    }
                    if (this.k == 0) {
                        cn.a(9, this.i, this.j);
                        if (cn.d(this.i, this.j)) {
                            cn.a(1, this.i, this.j);
                        }
                    }
                    break;
                }
                case 23: {
                    int n12 = 0;
                    while (n12 < this.W.c()) {
                        eo eo13 = (eo)this.W.a(n12);
                        eo13.a();
                        if (eo13.n >= eo13.o) {
                            this.W.d(eo13);
                            --n12;
                        }
                        ++n12;
                    }
                    if (this.k >= this.f && this.W.c() == 0) {
                        if (this.s != null) {
                            cn.a(12, this.i, this.j + this.s.be / 4);
                        }
                        this.c();
                    }
                    if (this.k == 0) {
                        n12 = this.g;
                        int n13 = this.h;
                        switch (this.m) {
                            case 1: {
                                n13 -= 20;
                                break;
                            }
                            case 0: {
                                n13 += 20;
                                break;
                            }
                            case 2: {
                                n12 -= 20;
                                break;
                            }
                            case 3: {
                                n12 += 20;
                            }
                        }
                        cn.a(13, n12, n13);
                    }
                    break;
                }
                case 25: {
                    if (this.k == this.f && this.s != null) {
                        if (this.d == 25) {
                            cn.a(10, this.i, this.j);
                            cn.a(15, this.i, this.j + this.s.be / 4);
                        } else {
                            cn.a(4, this.i, this.j);
                            cn.a(14, this.i, this.j + this.s.be / 4);
                        }
                    }
                    if (this.k < this.f) {
                        eo eo14 = new eo();
                        new eo().a = this.g;
                        eo14.b = this.h;
                        this.W.a(eo14);
                    } else if (this.W.c() == 0 && this.k >= this.f) {
                        this.c();
                    }
                    int n14 = 0;
                    while (n14 < this.W.c()) {
                        eo eo15 = (eo)this.W.a(n14);
                        ++eo15.n;
                        if (eo15.n > 3) {
                            this.W.d(eo15);
                            ++eo15.n;
                            --n14;
                        }
                        ++n14;
                    }
                    break;
                }
                case 29: 
                case 84: {
                    int n15 = 0;
                    while (n15 < this.W.c()) {
                        ek ek2 = (ek)this.W.a(n15);
                        ek2.a();
                        if (this.k >= this.f && this.ax == 0) {
                            this.W.d(ek2);
                            --n15;
                        }
                        ++n15;
                    }
                    if (this.k >= this.f && this.ax == 0) {
                        if (fu.ak - this.z >= (long)this.e) {
                            if (this.ax == 0) {
                                this.W.d();
                            }
                            this.c();
                            break;
                        }
                        this.f = ak.c(4, 6);
                        this.k = 0;
                        this.a(this.n, this.ac, this.ad);
                    }
                    break;
                }
                case 30: {
                    int n16 = 0;
                    while (n16 < this.W.c()) {
                        eo eo16 = (eo)this.W.a(n16);
                        if (eo16.n < 5) {
                            eo16.a();
                            eo16.i += eo16.i / 5;
                            eo16.j += eo16.j / 5;
                        } else if (this.ax == 0) {
                            this.W.d(eo16);
                            --n16;
                        }
                        ++n16;
                    }
                    if (this.W.c() == 0) {
                        if (fu.ak - this.z > (long)this.e) {
                            this.c();
                            break;
                        }
                        this.p();
                    }
                    break;
                }
                case 34: {
                    Object object;
                    int n17 = 0;
                    while (n17 < this.W.c()) {
                        object = (eo)this.W.a(n17);
                        ((eo)object).a();
                        if (((eo)object).n >= 3) {
                            this.W.d(object);
                            --n17;
                        }
                        ++n17;
                    }
                    if (this.k == 3 && this.s != null) {
                        this.a(180, this.s);
                    }
                    if (this.k == 6) {
                        if (this.af != null) {
                            this.B = 9;
                            if (this.af != cn.g) {
                                cn.b(this.B);
                            }
                        }
                        if (this.ae >= this.ag.c()) {
                            this.k = 56;
                        } else {
                            fa fa2 = null;
                            if (this.ae < this.ag.c()) {
                                this.k = 0;
                                do {
                                    object = (bf)this.ag.a(this.ae);
                                    fa2 = fa.e(((bf)object).a, ((bf)object).b);
                                    if (fa2 != null) {
                                        if (fa2.cF == 4) {
                                            fa2 = null;
                                        } else {
                                            this.s = fa2;
                                            if (this.s != null) {
                                                this.a(0, this.s);
                                            }
                                        }
                                    }
                                    ++this.ae;
                                } while (fa2 == null && this.ae < this.ag.c());
                            }
                            if (this.ae >= this.ag.c() && fa2 == null) {
                                this.k = 56;
                            }
                        }
                    }
                    if (this.k == this.f - 1 && this.af != null) {
                        switch (this.af.cG) {
                            case 1: {
                                this.af.cG = 0;
                                break;
                            }
                            case 0: {
                                this.af.cG = 1;
                                break;
                            }
                            case 2: {
                                this.af.cG = 3;
                                break;
                            }
                            case 3: {
                                this.af.cG = 2;
                            }
                        }
                        if (this.af.cF != 4 && this.af.cF != 3) {
                            this.af.cF = 2;
                            this.af.cP = 6;
                            this.af.ce = 5;
                            this.af.dW = 6;
                        }
                        this.af.bF = false;
                    }
                    if (this.k >= this.f && this.W.c() == 0) {
                        this.c();
                        if (this.af != null && this.af.cF == 2) {
                            this.k = 0;
                            this.af.cF = 0;
                            if (this.af.c_()) {
                                cn.g.aY = cn.g.F;
                                cn.g.aZ = cn.g.G;
                                cn.g.N();
                                q.a().a((short)cn.g.aY, (short)cn.g.aZ);
                            }
                        }
                    }
                    break;
                }
                case 40: {
                    eo eo17;
                    int n18;
                    if (this.k <= 4) {
                        if (this.s != null && (this.i != this.s.aY || this.j != this.s.aZ - this.s.be / 2) && this.s.cF != 4) {
                            n18 = 0;
                            while (n18 < this.W.c()) {
                                eo17 = (eo)this.W.a(n18);
                                this.i = this.s.aY;
                                this.j = this.s.aZ - this.s.be / 2;
                                eo17.a = this.i * 1000;
                                eo17.b = this.j * 1000;
                                eo17.c = ak.d(eo17.c + 5);
                                eo17.i = ak.a(ak.d(eo17.c)) * this.N;
                                eo17.j = ak.b(ak.d(eo17.c)) * this.N;
                                int n19 = ak.a(-eo17.i, -eo17.j);
                                eo17.p = this.c(n19);
                                ++n18;
                            }
                        }
                    } else {
                        n18 = 0;
                        while (n18 < this.W.c()) {
                            eo17 = (eo)this.W.a(n18);
                            if (this.k % 3 == 0) {
                                eo17.i /= 2;
                                eo17.j /= 2;
                            }
                            if (this.k > 7) {
                                this.W.d();
                                cn.a(6, this.i, this.j);
                            }
                            ++n18;
                        }
                    }
                    n18 = 0;
                    while (n18 < this.X.c()) {
                        eo17 = (eo)this.X.a(n18);
                        eo17.a();
                        if (this.k > 16) {
                            this.X.d();
                            this.c();
                        }
                        ++n18;
                    }
                    break;
                }
                case 41: {
                    this.G();
                    int n20 = 0;
                    while (n20 < this.W.c()) {
                        eo eo18 = (eo)this.W.a(n20);
                        ++eo18.n;
                        if (eo18.n > 4) {
                            this.W.d(eo18);
                            --n20;
                        }
                        ++n20;
                    }
                    if (this.k >= this.f && this.W.c() == 0) {
                        this.c();
                    }
                    break;
                }
                case 42: {
                    if (this.af != null) {
                        this.g = this.af.aY;
                        this.h = this.af.aZ;
                    }
                    if (this.k == 0 && this.af != null) {
                        cn.a(43, this.af.ct, this.af.cu, this.ag);
                    }
                    if (this.k >= this.f) {
                        this.c();
                    }
                    if (this.k == this.f / 2) {
                        cn.a(21, this.g, this.h);
                    }
                    if (this.k < this.f / 2) {
                        int n21 = 0;
                        while (n21 < this.W.c()) {
                            eo eo19 = (eo)this.W.a(n21);
                            if (ak.f(3) == 0) {
                                if (eo19.o == 1) {
                                    eo19.o = 0;
                                } else {
                                    eo19.o = 1;
                                    eo19.p = ak.f(4);
                                }
                            }
                            ++n21;
                        }
                    }
                    break;
                }
                case 43: {
                    if (this.af != null) {
                        this.g = this.af.aY;
                        this.h = this.af.aZ;
                    }
                    if (this.k >= this.f) {
                        this.c();
                    }
                    int n22 = 0;
                    while (n22 < this.W.c()) {
                        eo eo20 = (eo)this.W.a(n22);
                        if (ak.f(3) == 0) {
                            if (eo20.o == 1) {
                                eo20.o = 0;
                            } else {
                                eo20.o = 1;
                                eo20.p = ak.f(4);
                            }
                        }
                        ++n22;
                    }
                    break;
                }
                case 46: {
                    if (this.s != null) {
                        if ((ak.e(this.i - this.s.aY) > 2 || ak.e(this.j - this.s.aZ) > 2) && ak.f(3) == 0) {
                            cn.a(24, this.i, this.j - 5);
                        }
                        this.i = this.s.aY;
                        this.j = this.s.aZ;
                    }
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 47: 
                case 112: {
                    int n23 = 0;
                    while (n23 < this.W.c()) {
                        eo eo21 = (eo)this.W.a(n23);
                        if (this.k == eo21.o) {
                            cn.a(26, eo21.a / 1000, eo21.b / 1000 - 5);
                        }
                        ++n23;
                    }
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 49: {
                    int n24 = 0;
                    while (n24 < this.W.c()) {
                        eo eo22 = (eo)this.W.a(n24);
                        ++eo22.n;
                        if (eo22.n >= 5) {
                            this.W.d(eo22);
                            --n24;
                        }
                        ++n24;
                    }
                    if (this.k < this.f) {
                        eo eo23 = new eo();
                        new eo().a = this.g;
                        eo23.b = this.h;
                        this.W.a(eo23);
                        break;
                    }
                    if (this.W.c() == 0 && this.k >= this.f + 6) {
                        this.c();
                    }
                    break;
                }
                case 50: {
                    if (this.k >= 6) {
                        this.c();
                    }
                    if (this.k == -1 || this.k >= 6) {
                        return;
                    }
                    if (this.af != null) {
                        if (this.k < 3) {
                            this.af.aY += this.D;
                            this.af.aZ += this.E;
                            break;
                        }
                        if (this.k < 6) {
                            this.af.aY -= this.D;
                            this.af.aZ -= this.E;
                        }
                    }
                    break;
                }
                case 125: 
                case 126: {
                    int n25;
                    this.D = ak.b(this.J) * this.K / 1024 + this.g;
                    this.E = ak.a(this.J) * this.K / 1024 + this.h;
                    eo eo24 = new eo();
                    new eo().a = this.D;
                    eo24.b = this.E;
                    this.W.a(eo24);
                    this.J += 20;
                    if (this.J >= 359) {
                        --this.L;
                        this.J = 359;
                    }
                    if (this.L <= 0) {
                        this.c();
                        n25 = 0;
                        while (n25 < this.ag.c()) {
                            bf bf2 = (bf)this.ag.a(n25);
                            if (bf2 != null) {
                                fa fa3 = fa.e(bf2.a, bf2.b);
                                cn.a(36, fa3.aY, fa3.aZ);
                                cn.a(9, fa3.aY, fa3.aZ);
                            }
                            ++n25;
                        }
                    }
                    n25 = 2;
                    if (this.s != null && this.af != null) {
                        n25 = this.af.cG = i.a(this.af, this.s);
                    }
                    if (n25 == 2 || n25 == 3) {
                        this.G = 1;
                        this.F = 0;
                    } else {
                        this.G = 0;
                        this.F = 1;
                    }
                    int n26 = 320;
                    if (320 < fu.Y) {
                        n26 = fu.Y;
                    }
                    if (n26 < fu.X) {
                        n26 = fu.X;
                    }
                    this.K = this.J > 60 && this.J < 120 ? this.h + ak.a(60) * n26 / 1000 : this.g + ak.b(0) * n26 / 1000;
                    int n27 = 0;
                    while (n27 < this.W.c()) {
                        eo24 = (eo)this.W.a(n27);
                        ++eo24.n;
                        if (eo24.n >= 4) {
                            this.W.d(eo24);
                            --n27;
                        }
                        ++n27;
                    }
                    if (this.J > 0 && this.J < 90) {
                        this.af.cG = 3;
                        break;
                    }
                    this.af.cG = 2;
                    break;
                }
                case 106: {
                    this.D = ak.b(this.J) * this.K / 1024 + this.g;
                    this.E = ak.a(this.J) * this.K / 1024 + this.h;
                    eo eo25 = new eo();
                    new eo().a = this.D;
                    eo25.b = this.E;
                    this.W.a(eo25);
                    this.J += 20;
                    if (this.J >= 180) {
                        --this.L;
                        this.J = 180;
                    }
                    if (this.L <= 0) {
                        this.c();
                    }
                    int n28 = 2;
                    if (this.s != null && this.af != null) {
                        n28 = this.af.cG = i.a(this.af, this.s);
                    }
                    if (n28 == 2 || n28 == 3) {
                        this.G = 1;
                        this.F = 0;
                    } else {
                        this.G = 0;
                        this.F = 1;
                    }
                    int n29 = 320;
                    if (320 < fu.Y) {
                        n29 = fu.Y;
                    }
                    if (n29 < fu.X) {
                        n29 = fu.X;
                    }
                    this.K = this.J > 60 && this.J < 120 ? this.h + ak.a(60) * n29 / 1000 : this.g + ak.b(0) * n29 / 1000;
                    n28 = 0;
                    while (n28 < this.W.c()) {
                        eo eo26 = (eo)this.W.a(n28);
                        ++eo26.n;
                        if (eo26.n >= 4) {
                            this.W.d(eo26);
                            --n28;
                        }
                        ++n28;
                    }
                    if (this.J > 0 && this.J < 90) {
                        this.af.cG = 3;
                        break;
                    }
                    this.af.cG = 2;
                    break;
                }
                case 51: 
                case 105: {
                    if (this.k >= this.f && this.W.c() == 0) {
                        this.c();
                    }
                    if (this.k < this.f) {
                        if (this.k == 8) {
                            int n30 = 2;
                            if (this.s != null && this.af != null) {
                                n30 = this.af.cG = i.a(this.af, this.s);
                            }
                            if (n30 == 2 || n30 == 3) {
                                this.G = 1;
                                this.F = 0;
                            } else {
                                this.G = 0;
                                this.F = 1;
                            }
                            if (this.s != null && this.af != null) {
                                int n31 = ak.a(this.s.aY - this.af.aY, this.s.aZ - this.af.aZ);
                                int n32 = 320;
                                if (320 < fu.Y) {
                                    n32 = fu.Y;
                                }
                                if (n32 < fu.X) {
                                    n32 = fu.X;
                                }
                                this.D = this.g + ak.b(n31) * n32 / 1000;
                                this.E = this.h + ak.a(n31) * n32 / 1000;
                                this.i = this.s.aY;
                                this.j = this.s.aZ - this.s.be / 2;
                            }
                        }
                        if (this.k > 8 && this.k % 3 == 2) {
                            eo eo27 = new eo();
                            new eo().a = this.i + ak.g(5);
                            eo27.b = this.j + ak.g(5);
                            this.W.a(eo27);
                        }
                    }
                    int n33 = 0;
                    while (n33 < this.W.c()) {
                        eo eo28 = (eo)this.W.a(n33);
                        ++eo28.n;
                        if (eo28.n >= 4) {
                            this.W.d(eo28);
                            --n33;
                        }
                        ++n33;
                    }
                    break;
                }
                case 52: 
                case 54: {
                    if (this.d == 54) {
                        if (this.k == 0) {
                            cn.a(3, this.i, this.j - 10);
                        }
                    } else if (this.d == 52 && this.k == 0) {
                        cn.a(14, this.i, this.j);
                    }
                    if (this.k < this.f && this.s != null) {
                        if ((ak.e(this.i - this.s.aY) > 2 || ak.e(this.j - this.s.aZ) > 2) && ak.f(3) == 0) {
                            eo eo29 = new eo();
                            new eo().a = this.i;
                            eo29.b = this.j - 5;
                            this.W.a(eo29);
                        }
                        this.i = this.s.aY;
                        this.j = this.s.aZ;
                    }
                    if (this.k >= this.f && this.W.c() == 0) {
                        this.c();
                    }
                    int n34 = 0;
                    while (n34 < this.W.c()) {
                        eo eo30 = (eo)this.W.a(n34);
                        ++eo30.n;
                        if (eo30.n / 2 >= 4) {
                            this.W.d(eo30);
                            --n34;
                        }
                        ++n34;
                    }
                    break;
                }
                case 53: 
                case 64: 
                case 71: 
                case 75: 
                case 78: 
                case 104: {
                    int n35 = 0;
                    while (n35 < this.W.c()) {
                        eo eo31 = (eo)this.W.a(n35);
                        if (this.k == 1) {
                            cs.t = 103;
                            if (this.d == 75) {
                                cn.a(15, eo31.a, eo31.b);
                            } else {
                                cn.a(9, eo31.a, eo31.b);
                            }
                            if (this.d == 64) {
                                cn.a(15, eo31.a, eo31.b);
                                cn.a(28, eo31.a, eo31.b - 2);
                            } else if (this.d == 53 || this.d == 78 || this.d == 104) {
                                cn.a(25, eo31.a, eo31.b - 2);
                            }
                        }
                        ++eo31.n;
                        ++n35;
                    }
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 55: {
                    int n36 = 0;
                    while (n36 < this.W.c()) {
                        ek ek3 = (ek)this.W.a(n36);
                        ek3.a();
                        if (ek3.g > ek3.h) {
                            this.W.d(ek3);
                            --n36;
                        }
                        ++n36;
                    }
                    if (this.k >= this.f) {
                        if (this.W.c() == 0) {
                            this.c();
                        }
                    } else {
                        n36 = 20;
                        if (this.s != null && !this.s.cK && !this.s.cL && this.s.cF != 4) {
                            this.i = this.s.aY;
                            this.j = this.s.aZ - this.s.be / 2;
                            n36 = this.s.be / 2;
                        }
                        int n37 = ak.c(2, 4);
                        int n38 = 0;
                        while (n38 < n37) {
                            int n39 = ak.c(10, 24);
                            n2 = ak.g(15);
                            int n40 = ak.b(6, 12);
                            ek ek4 = new ek();
                            if (this.m == 2 || this.m == 3) {
                                ek4.a = this.i + n2;
                                ek4.c = ek4.a + (n2 > 0 ? n39 : -n39);
                                ek4.b = ek4.d = this.j + ak.g(n36 + 10);
                                ek4.e = n40;
                            } else {
                                ek4.b = this.j + n2;
                                ek4.d = ek4.b + (n2 > 0 ? n39 : -n39);
                                ek4.a = ek4.c = this.i + ak.g(n36 + 10);
                                ek4.f = n40;
                            }
                            ek4.h = ak.c(2, 5);
                            ek4.j = ak.f(5) == 0;
                            ek4.i = ak.f(3);
                            this.W.a(ek4);
                            ++n38;
                        }
                    }
                    break;
                }
                case 56: {
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 57: 
                case 70: {
                    if (this.af != null && this.af.cF != 4) {
                        this.af.cF = 2;
                        this.af.bb = 0;
                        this.af.bc = 0;
                    }
                    int n41 = 0;
                    while (n41 < this.W.c()) {
                        ek ek5 = (ek)this.W.a(n41);
                        ek5.a();
                        ek5.a();
                        ek5.e += ek5.e / 5;
                        ek5.f += ek5.f / 5;
                        if (ek5.g >= 6 && this.ax == 0) {
                            this.W.d();
                            --n41;
                        }
                        ++n41;
                    }
                    if (this.W.c() == 0) {
                        if (fu.ak - this.z > (long)this.e) {
                            this.c();
                            break;
                        }
                        if (this.d == 57) {
                            this.q();
                            break;
                        }
                        if (this.d == 70) {
                            this.r();
                        }
                    }
                    break;
                }
                case 58: {
                    int n42;
                    if (this.k < this.f) {
                        if (this.k % 3 == 1) {
                            n42 = p.d.b + (this.h - p.d.b) % 30 - 30;
                            int n43 = 0;
                            while (n43 < 2) {
                                eo eo32 = new eo();
                                new eo().a = this.g;
                                eo32.b = n42 + n43 * 3;
                                eo32.j = 30;
                                this.W.a(eo32);
                                ++n43;
                            }
                        }
                        if (this.k >= this.f - 3 && this.af != null) {
                            this.af.bF = !this.af.bF;
                        }
                    } else if (this.af != null && this.af.bF) {
                        this.af.bF = false;
                    }
                    n42 = 0;
                    while (n42 < this.W.c()) {
                        eo eo33 = (eo)this.W.a(n42);
                        eo33.a();
                        if (eo33.b > this.h) {
                            this.W.d(eo33);
                            --n42;
                        }
                        ++n42;
                    }
                    if (this.k >= this.f && this.W.c() == 0) {
                        if (this.af != null) {
                            this.af.bF = false;
                        }
                        this.c();
                    }
                    break;
                }
                case 60: {
                    if (this.k == 0) {
                        int n44 = 0;
                        while (n44 < this.W.c()) {
                            eo eo34 = (eo)this.W.a(n44);
                            cn.a(9, eo34.a, eo34.b);
                            cn.a(25, eo34.a, eo34.b - 2);
                            ++n44;
                        }
                    }
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 61: 
                case 77: {
                    int n45 = 0;
                    while (n45 < this.W.c()) {
                        eo eo35 = (eo)this.W.a(n45);
                        int n46 = 0;
                        while (n46 < eo35.s.c()) {
                            eo eo36 = (eo)eo35.s.a(n46);
                            eo36.a += eo35.i;
                            ++n46;
                        }
                        if (this.k == eo35.n) {
                            cs.t = 105;
                            if (this.af != null && this.af != cn.g) {
                                cn.b(32);
                            }
                            cn.a(40, eo35.a, eo35.b + eo35.j * this.k / 1000 - 4 + 10);
                            if (this.d == 61) {
                                cn.a(27, eo35.a + 3, eo35.b + eo35.j * this.k / 1000 + 10);
                                cn.a(15, eo35.a, eo35.b + eo35.j * this.k / 1000);
                                cn.a(0, eo35.a, eo35.b + eo35.j * this.k / 1000);
                            } else if (this.d == 77) {
                                cn.a(30, eo35.a + 3, eo35.b + eo35.j * this.k / 1000 + 10);
                                cn.a(14, eo35.a, eo35.b + eo35.j * this.k / 1000);
                                cn.a(0, eo35.a, eo35.b + eo35.j * this.k / 1000);
                            }
                        } else if (this.k < eo35.n) {
                            eo35.a += eo35.i;
                            n2 = 0;
                        }
                        ++n45;
                    }
                    if (n2 != 0) {
                        this.c();
                    }
                    break;
                }
                case 62: {
                    int n47 = 0;
                    while (n47 < this.W.c()) {
                        eo eo37 = (eo)this.W.a(n47);
                        eo37.a();
                        if (eo37.n >= eo37.o) {
                            this.W.d(eo37);
                            --n47;
                        }
                        ++n47;
                    }
                    if (this.k >= this.f && this.W.c() == 0) {
                        this.c();
                    }
                    if (this.k % 3 == 0 && this.k < this.f) {
                        n47 = this.g;
                        int n48 = this.h;
                        switch (this.m) {
                            case 1: {
                                n48 -= 20;
                                break;
                            }
                            case 0: {
                                n48 += 20;
                                break;
                            }
                            case 2: {
                                n47 -= 20;
                                break;
                            }
                            case 3: {
                                n47 += 20;
                            }
                        }
                        cn.a(13, n47, n48);
                        this.A();
                    }
                    if (this.k % 5 == 4 && this.k < this.f && this.s != null && !this.s.cL && !this.s.cK && fa.c(this.s.aY, this.s.aZ - this.s.be / 2, this.i, this.j) <= 30) {
                        cn.a(12, this.H, this.I + this.s.be / 4);
                    }
                    break;
                }
                case 63: {
                    int n49 = 0;
                    while (n49 < this.W.c()) {
                        eo eo38 = (eo)this.W.a(n49);
                        eo38.a();
                        if (eo38.n >= eo38.o) {
                            this.W.d(eo38);
                            --n49;
                        }
                        ++n49;
                    }
                    if (this.k >= this.f && this.W.c() == 0) {
                        this.c();
                    }
                    if (this.k < this.f) {
                        if (this.s == null) {
                            if (this.k < this.f) {
                                this.k = this.f;
                            }
                        } else {
                            n49 = this.g;
                            int n50 = this.h;
                            switch (this.m) {
                                case 1: {
                                    n50 -= 20;
                                    break;
                                }
                                case 0: {
                                    n50 += 20;
                                    break;
                                }
                                case 2: {
                                    n49 -= 20;
                                    break;
                                }
                                case 3: {
                                    n49 += 20;
                                }
                            }
                            if (this.k % 3 == 0) {
                                cn.a(13, n49, n50);
                            }
                            this.b(this.i, this.j);
                        }
                    }
                    if (this.k % 5 == 4 && this.k < this.f && this.s != null) {
                        cn.a(7, this.i, this.j + this.s.be / 4);
                    }
                    break;
                }
                case 73: {
                    Object object;
                    int n51 = 0;
                    while (n51 < this.X.c()) {
                        object = (eo)this.X.a(n51);
                        ++((eo)object).n;
                        if (((eo)object).n / 2 > 3) {
                            this.X.d(object);
                            --n51;
                        }
                        ++n51;
                    }
                    n51 = 0;
                    while (n51 < this.W.c()) {
                        object = (eo)this.W.a(n51);
                        ((eo)object).a();
                        if (((eo)object).n >= ((eo)object).o) {
                            cn.a(12, ((eo)object).a, ((eo)object).b + 10);
                            this.W.d(object);
                            --n51;
                        } else if (((eo)object).n > 1) {
                            eo eo39 = new eo();
                            new eo().a = ((eo)object).a - ((eo)object).i;
                            eo39.b = ((eo)object).b - ((eo)object).j;
                            this.X.a(eo39);
                        }
                        ++n51;
                    }
                    if (this.k >= this.f) {
                        if (this.W.c() == 0 && this.X.c() == 0) {
                            this.c();
                        }
                    } else if (this.k % 4 == 0 && this.ae < this.ag.c()) {
                        if (this.ae >= this.ag.c()) {
                            this.k = this.f;
                            break;
                        }
                        fa fa4 = null;
                        if (this.ae < this.ag.c()) {
                            this.k = 0;
                            do {
                                if ((object = (bf)this.ag.a(this.ae)) != null && (fa4 = fa.e(((bf)object).a, ((bf)object).b)) != null) {
                                    if (fa4.cF == 4) {
                                        fa4 = null;
                                    } else {
                                        if (this.af != null) {
                                            this.af.cG = this.m = i.a(this.af, fa4);
                                            this.b(fa4.aY, fa4.aZ - fa4.be / 2);
                                            this.af.cP = 11;
                                        }
                                        int n52 = this.g;
                                        int n53 = this.h;
                                        switch (this.m) {
                                            case 1: {
                                                n53 -= 20;
                                                break;
                                            }
                                            case 0: {
                                                n53 += 20;
                                                break;
                                            }
                                            case 2: {
                                                n52 -= 20;
                                                break;
                                            }
                                            case 3: {
                                                n52 += 20;
                                            }
                                        }
                                        cn.a(13, n52, n53);
                                    }
                                }
                                ++this.ae;
                            } while (fa4 == null && this.ae < this.ag.c());
                        }
                        if (this.ae >= this.ag.c() && fa4 == null) {
                            this.k = this.f;
                        }
                    }
                    break;
                }
                case 66: {
                    int n54 = 0;
                    while (n54 < this.ag.c()) {
                        bf bf3 = (bf)this.ag.a(n54);
                        fa fa5 = fa.e(bf3.a, bf3.b);
                        if (fa5 != null) {
                            if (this.af != null) {
                                cn.a(10, this.af.ct, this.af.cu, (int)bf3.a, bf3.b, bf3.c, bf3.d);
                            }
                            cn.a(0, fa5.aY, fa5.aZ + 5);
                        }
                        ++n54;
                    }
                    this.c();
                    break;
                }
                case 67: {
                    if (this.k > 7 && this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 68: {
                    if (this.k >= this.f) {
                        this.c();
                        break;
                    }
                    if (this.s != null && !this.s.cL && !this.s.cK) {
                        if (this.s.cF == 4) {
                            this.k = this.f;
                            break;
                        }
                        this.g = this.s.aY;
                        if (this.A == 0) {
                            this.h = this.s.aZ - this.s.be / 2;
                            break;
                        }
                        this.h = this.s.aZ - this.s.be - 8;
                    }
                    break;
                }
                case 69: {
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 72: 
                case 74: {
                    int n55 = 0;
                    while (n55 < this.W.c()) {
                        ar ar2 = (ar)this.W.a(n55);
                        ar2.a();
                        if (ar2.d >= ar2.c) {
                            cn.a(12, ar2.a, ar2.b + 10);
                            this.W.d(ar2);
                            --n55;
                        }
                        ++n55;
                    }
                    if (this.W.c() == 0 && this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 76: {
                    int n56 = 0;
                    while (n56 < this.W.c()) {
                        eo eo40 = (eo)this.W.a(n56);
                        eo40.a += eo40.i;
                        eo40.b += eo40.j;
                        int n57 = fu.q.a(eo40.a / 1000, eo40.b / 1000);
                        if (n57 == -1 || n57 == 1 || !dy.a(eo40.a / 1000, eo40.b / 1000, this.u.a, this.u.b)) {
                            this.W.d(eo40);
                            --n56;
                        }
                        ++n56;
                    }
                    if (this.W.c() == 0 || this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 79: {
                    if (this.k == 0) {
                        int n58 = 0;
                        while (n58 < this.ag.c()) {
                            bf bf4 = (bf)this.ag.a(n58);
                            if (bf4 == null) {
                                this.ag.d(bf4);
                                --n58;
                            } else {
                                cn.a(12, this.af.ct, this.af.cu, (int)bf4.a, bf4.b, bf4.c, bf4.d);
                            }
                            ++n58;
                        }
                    }
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 80: {
                    if (this.s != null && !this.s.cL && !this.s.cK) {
                        if (this.k < this.f) {
                            if (this.k < 10) {
                                this.g = this.s.aY;
                                this.h = this.s.aZ - 70;
                                break;
                            }
                            this.p += 2;
                            if (this.k > 12) {
                                this.s.cF = 3;
                            }
                            this.s.bb = 0;
                            this.s.bc = 0;
                            break;
                        }
                        this.s.cF = 4;
                        this.s.br = 0;
                        cn.a(11, this.s.aY, this.s.aZ);
                        this.c();
                        break;
                    }
                    this.c();
                    break;
                }
                case 83: {
                    this.H();
                    int n59 = 0;
                    while (n59 < this.W.c()) {
                        eo eo41 = (eo)this.W.a(n59);
                        ++eo41.n;
                        if (eo41.n > 4) {
                            this.W.d(eo41);
                            --n59;
                        }
                        ++n59;
                    }
                    if (this.k >= this.f && this.W.c() == 0) {
                        this.c();
                    }
                    break;
                }
                case 85: {
                    int n60 = 0;
                    while (n60 < this.W.c()) {
                        ek ek6 = (ek)this.W.a(n60);
                        ek6.a();
                        if (ek6.g >= ek6.h) {
                            this.W.d(ek6);
                            --n60;
                        }
                        ++n60;
                    }
                    if (this.s != null && !this.s.cK && this.s.cF != 4 && !this.s.cL) {
                        this.D = this.s.aY;
                        this.E = this.s.aZ;
                        if (this.e > 0 && fu.ak - this.z >= (long)this.e) {
                            this.c();
                            break;
                        }
                        if (fu.aj % 2 == 0) {
                            this.o();
                        }
                    } else if (this.k > 20) {
                        this.c();
                    }
                    break;
                }
                case 87: {
                    if (this.s != null && !this.s.cK && this.s.cF != 4 && !this.s.cL) {
                        this.g = this.s.aY;
                        this.h = this.s.aZ - this.s.be / 2;
                        if (this.e > 0 && fu.ak - this.z >= (long)this.e) {
                            this.c();
                        }
                    } else if (this.k > 20) {
                        this.c();
                    }
                    break;
                }
                case 88: {
                    if (this.k < this.f) {
                        this.G();
                        this.as = this.c(this.O);
                    }
                    if (this.W.c() == 0 && this.k > this.f) {
                        this.c();
                    }
                    int n61 = 0;
                    while (n61 < this.W.c()) {
                        eo eo42 = (eo)this.W.a(n61);
                        ++eo42.n;
                        if (eo42.n / 2 > 3) {
                            this.W.d(eo42);
                            --n61;
                        }
                        ++n61;
                    }
                    if (this.k == this.f) {
                        cn.a(36, this.g, this.h - 15);
                        cn.a(14, this.g, this.h - 15);
                    }
                    break;
                }
                case 65: {
                    int n62 = 0;
                    while (n62 < this.ag.c()) {
                        bf bf5 = (bf)this.ag.a(n62);
                        fa fa6 = fa.e(bf5.a, bf5.b);
                        if (fa6 != null && this.af != null) {
                            cn.a(88, this.af.ct, this.af.cu, (int)bf5.a, bf5.b, bf5.c, bf5.d);
                        }
                        ++n62;
                    }
                    this.c();
                    break;
                }
                case 89: {
                    if (this.k < this.f) {
                        this.G();
                        this.as = this.c(this.O);
                    }
                    if (this.W.c() == 0 && this.k > this.f) {
                        this.y = true;
                        this.x = true;
                    }
                    int n63 = 0;
                    while (n63 < this.W.c()) {
                        eo eo43 = (eo)this.W.a(n63);
                        ++eo43.n;
                        if (eo43.n / 2 > 3) {
                            this.W.d(eo43);
                            --n63;
                        }
                        ++n63;
                    }
                    break;
                }
                case 92: {
                    if (this.k < this.f) {
                        this.G();
                        this.as = this.c(this.O);
                    }
                    if (this.W.c() == 0 && this.k > this.f) {
                        this.y = true;
                        this.x = true;
                    }
                    int n64 = 0;
                    while (n64 < this.W.c()) {
                        eo eo44 = (eo)this.W.a(n64);
                        ++eo44.n;
                        if (eo44.n / 2 > 3) {
                            this.W.d(eo44);
                            --n64;
                        }
                        ++n64;
                    }
                    break;
                }
                case 90: {
                    this.I();
                    break;
                }
                case 91: {
                    this.I();
                    break;
                }
                case 93: {
                    this.L();
                    break;
                }
                case 102: {
                    if (this.s != null) {
                        this.g = this.s.aY;
                        this.h = this.s.aZ - 25;
                    }
                    this.aA = (byte)(this.aA + 1);
                    if (this.aA > this.aB.length - 1) {
                        this.aA = 0;
                    }
                    if (!this.s.dJ || this.s == null || this.s != null && this.s.cK) {
                        this.x = true;
                    }
                    break;
                }
                case 103: {
                    if (this.s != null) {
                        this.g = this.s.aY;
                        this.h = this.s.aZ;
                    }
                    if (this.T >= 0) {
                        --this.T;
                    }
                    if (this.T <= 0) {
                        this.U = 10;
                        int n65 = 0;
                        while (n65 < this.ao.length) {
                            int n66 = n65;
                            this.ao[n66] = (byte)(this.ao[n66] + (byte)(this.P / 2));
                            int n67 = n65;
                            this.ap[n67] = this.ap[n67] + 5;
                            if (this.ap[n65] >= 360) {
                                this.ap[n65] = 0;
                            }
                            ++n65;
                        }
                        this.P /= 2;
                        if (this.P <= 0) {
                            this.P = 0;
                        }
                    }
                    if (!this.s.dM || this.s == null || this.s.br <= 0 || this.s != null && this.s.cK) {
                        this.x = true;
                    }
                    break;
                }
                case 107: {
                    int n68 = 0;
                    while (n68 < this.W.c()) {
                        ek ek7 = (ek)this.W.a(n68);
                        ek7.a();
                        if (this.k >= this.f && this.ax == 0) {
                            this.W.d(ek7);
                            --n68;
                        }
                        ++n68;
                    }
                    this.a(this.n, this.ac, this.ad);
                    if (fa.c(this.s.aY, this.s.aZ, cn.g.aY, cn.g.aZ) <= 240) {
                        cs.t = 3;
                    }
                    if (!this.s.dL || this.s == null || this.s.br <= 0 || this.s != null && this.s.cK) {
                        this.x = true;
                    }
                    break;
                }
                case 101: {
                    ++this.ay;
                    if (this.ay > this.az.length - 1) {
                        this.ay = 0;
                    }
                    if (this.an >= 0) {
                        --this.an;
                    }
                    if (this.an < 0) {
                        this.ai = true;
                    }
                    if (!this.s.dK || this.s == null || this.s.br <= 0 || this.s != null && this.s.cK) {
                        this.x = true;
                    }
                    break;
                }
                case 94: {
                    if (this.t == null) {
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
                        this.t = byArray;
                    }
                    if (this.k > this.t.length - 1) {
                        this.k = this.t.length - 6;
                    }
                    this.J();
                    break;
                }
                case 95: {
                    if (this.k >= this.f) {
                        this.c();
                    }
                    break;
                }
                case 96: {
                    if (this.k < this.f) {
                        this.G();
                        this.as = this.c(this.O);
                    }
                    if (this.W.c() == 0 && this.k > this.f) {
                        this.c();
                    }
                    int n69 = 0;
                    while (n69 < this.W.c()) {
                        eo eo45 = (eo)this.W.a(n69);
                        ++eo45.n;
                        if (eo45.n / 2 > 3) {
                            this.W.d(eo45);
                            --n69;
                        }
                        ++n69;
                    }
                    if (this.k == this.f && this.s != null) {
                        cn.a(45, this.s.aY, this.s.aZ - 20);
                    }
                    break;
                }
                case 97: {
                    if (this.k >= this.f && this.W.c() == 0) {
                        this.c();
                    }
                    if (this.k < this.f) {
                        if (this.k == 8) {
                            int n70 = 2;
                            if (this.s != null && this.af != null) {
                                n70 = this.af.cG = i.a(this.af, this.s);
                            }
                            if (n70 == 2 || n70 == 3) {
                                this.G = 1;
                                this.F = 0;
                            } else {
                                this.G = 0;
                                this.F = 1;
                            }
                            if (this.s != null && this.af != null) {
                                int n71 = ak.a(this.s.aY - this.af.aY, this.s.aZ - (this.af.aZ - this.af.be / 2 + 10));
                                int n72 = 320;
                                if (320 < fu.Y) {
                                    n72 = fu.Y;
                                }
                                if (n72 < fu.X) {
                                    n72 = fu.X;
                                }
                                this.D = this.g + ak.b(n71) * n72 / 1000;
                                this.E = this.h + ak.a(n71) * n72 / 1000;
                                this.i = this.s.aY;
                                this.j = this.s.aZ - this.s.be / 2;
                                this.al = this.s.aY;
                                this.am = this.s.aZ;
                                cn.a(0, this.al, this.am - this.s.be / 2);
                                cn.a(26, this.al, this.am);
                            }
                        }
                        if (this.k > 8 && this.k % 3 == 2) {
                            eo eo46 = new eo();
                            new eo().a = this.i + ak.g(5);
                            eo46.b = this.j + ak.g(5);
                            this.W.a(eo46);
                        }
                    }
                    int n73 = 0;
                    while (n73 < this.W.c()) {
                        eo eo47 = (eo)this.W.a(n73);
                        ++eo47.n;
                        if (eo47.n >= 4) {
                            this.W.d(eo47);
                            --n73;
                        }
                        ++n73;
                    }
                    break;
                }
                case 98: {
                    if (this.k < this.f && this.k > 1) {
                        eo eo48 = new eo();
                        new eo().a = this.g - this.o;
                        eo48.b = this.h - this.p;
                        this.W.a(eo48);
                    } else if (this.W.c() == 0 && this.k >= this.f) {
                        this.c();
                    }
                    if (this.k == this.f && this.s != null) {
                        cn.a(26, this.i, this.j + this.s.be / 2);
                        cn.a(14, this.i, this.j + this.s.be / 2);
                        cn.a(30, this.i, this.j + this.s.be / 2 + 10);
                    }
                    int n74 = 0;
                    while (n74 < this.W.c()) {
                        eo eo49 = (eo)this.W.a(n74);
                        ++eo49.n;
                        if (eo49.n / 2 > 3) {
                            this.W.d(eo49);
                            --n74;
                        }
                        ++n74;
                    }
                    break;
                }
                case 99: {
                    if (this.k < this.f && this.k > 1) {
                        eo eo50 = new eo();
                        new eo().a = this.g - this.o;
                        eo50.b = this.h - this.p;
                        this.W.a(eo50);
                    } else if (this.W.c() == 0 && this.k >= this.f) {
                        this.c();
                    }
                    if (this.k == this.f && this.s != null) {
                        cn.a(48, this.i, this.j + this.s.be / 4);
                    }
                    int n75 = 0;
                    while (n75 < this.W.c()) {
                        eo eo51 = (eo)this.W.a(n75);
                        ++eo51.n;
                        if (eo51.n / 2 > 3) {
                            this.W.d(eo51);
                            --n75;
                        }
                        ++n75;
                    }
                    break;
                }
                case 100: {
                    this.K();
                }
            }
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "Loi update Eff " + this.d + "  f=" + this.k;
            exception.printStackTrace();
            this.c();
        }
        super.a();
        if (this.k > 200 && this.e == 0) {
            this.c();
        }
    }

    private void b() {
        if (this.af == null) {
            return;
        }
        if (this.d == 27) {
            this.B = 9;
            if (this.af != cn.g) {
                cn.b(this.B);
                return;
            }
        } else if (this.d == 51) {
            this.B = 19;
            if (this.af != cn.g) {
                cn.b(this.B);
                return;
            }
        } else if (this.d == 125 || this.d == 126 || this.d == 97 || this.d == 106 || this.d == 105) {
            this.B = 13;
            if (this.af != cn.g) {
                cn.b(this.B);
                return;
            }
        } else if (this.d == 62) {
            this.B = 20;
            if (this.af != cn.g) {
                cn.b(this.B);
            }
        }
    }

    private static int a(fa fa2, fa fa3) {
        int n2 = fa2.aY - fa3.aY;
        int n3 = fa2.aZ - fa3.aZ;
        n3 = ak.e(n2) > ak.e(n3) ? (n2 > 0 ? 2 : 3) : (n3 > 0 ? 1 : 0);
        return n3;
    }

    private void b(int n2) {
        switch (this.m) {
            case 1: {
                this.h -= n2 + 10;
                return;
            }
            case 0: {
                this.h += n2 + 10;
                return;
            }
            case 2: {
                this.g -= n2 + 10;
                return;
            }
            case 3: {
                this.g += n2 + 10;
            }
        }
    }

    private int c(int n2) {
        int n3;
        if (n2 <= 15 || n2 > 345) {
            n3 = 12;
        } else {
            if ((n2 = (n2 - 15) / 15 + 1) > 24) {
                n2 = 24;
            }
            n3 = this.Y[n2];
        }
        return n3;
    }

    private void d(int n2) {
        switch (n2) {
            case 0: {
                switch (this.m) {
                    case 1: {
                        this.g += 8;
                        this.h += 40;
                        return;
                    }
                    case 0: {
                        this.g -= 8;
                        this.h += 20;
                        return;
                    }
                    case 2: {
                        this.g += 15;
                        this.h += 20;
                        return;
                    }
                    case 3: {
                        this.g -= 15;
                        this.h += 20;
                    }
                }
                return;
            }
            case 1: {
                switch (this.m) {
                    case 1: {
                        this.h += 10;
                        return;
                    }
                    case 0: {
                        this.h += 45;
                        return;
                    }
                    case 2: {
                        this.g -= 16;
                        this.h += 30;
                        return;
                    }
                    case 3: {
                        this.g += 18;
                        this.h += 30;
                    }
                }
                return;
            }
            case 3: {
                switch (this.m) {
                    case 1: {
                        this.g += 5;
                        this.h += 45;
                        return;
                    }
                    case 0: {
                        this.g += 8;
                        this.h += 25;
                        return;
                    }
                    case 2: {
                        this.g += 13;
                        this.h += 35;
                        return;
                    }
                    case 3: {
                        this.g -= 13;
                        this.h += 35;
                    }
                }
                return;
            }
            case 4: {
                switch (this.m) {
                    case 1: {
                        this.g += 15;
                        this.h += 33;
                        return;
                    }
                    case 0: {
                        this.g -= 15;
                        this.h += 17;
                        return;
                    }
                    case 2: {
                        this.g += 3;
                        this.h += 11;
                        return;
                    }
                    case 3: {
                        this.g -= 3;
                        this.h += 11;
                    }
                }
            }
        }
    }

    private void c() {
        if (this.d == 103) {
            return;
        }
        if (this.C && dx.h) {
            b = (byte)(b - 1);
        }
        if (this.W.c() > 0) {
            this.W.d();
        }
        if (this.X.c() > 0) {
            this.X.d();
        }
        boolean bl2 = true;
        if (dx.h && cf.d(fu.q.d)) {
            bl2 = false;
        }
        if (this.V == -1 && bl2) {
            this.e();
        }
        this.y = true;
        this.x = true;
        this.k = -1;
    }

    private void e() {
        if (this.af != null && this.af.ct != cn.g.ct && cf.k()) {
            return;
        }
        int n2 = 0;
        while (n2 < this.ag.c()) {
            fa fa2;
            bf bf2 = (bf)this.ag.a(n2);
            if (bf2 != null && (fa2 = fa.a(bf2.a, bf2.b)) != null && fa2 != null) {
                if (!this.ah) {
                    int n3 = 6;
                    if (bf2.c == 0) {
                        if (fa2 == cn.g) {
                            n3 = 7;
                        }
                        cn.a(df.cy, fa2.aY, fa2.aZ - fa2.be, n3, (int)bf2.a);
                    } else {
                        int n4;
                        if (this.af != null && (n4 = i.a(bf2.e, this.af, fa2, bf2.f)) != -1) {
                            n3 = n4;
                        }
                        if (this.d == 41) {
                            cn.a("+" + bf2.c, fa2.aY, fa2.aZ - fa2.be, this.A == 0 ? 3 : 4, (int)bf2.a);
                        } else {
                            cn.a("-" + bf2.c, fa2.aY, fa2.aZ - fa2.be, n3, (int)bf2.a);
                        }
                    }
                    if (fa2.cu == 1) {
                        fa2.br = bf2.d;
                        if (fa2.br <= 0) {
                            if (this.af != null) {
                                fa.a((au)fa2, this.af.ct, ak.f(3));
                            }
                            fa2.N();
                            fa2.cF = 4;
                            fa2.aW = fu.ak;
                            cn.a(11, fa2.aY, fa2.aZ);
                        }
                    }
                }
                if (this.d != 41 && this.d != 58 && this.d != 42 && (bf2.c > 0 || this.af != null && this.af == cn.g)) {
                    if (fa2.cu == 1) {
                        if (fa2.cF != 3) {
                            if (!fa2.dE) {
                                fa2.N();
                            }
                            fa2.cF = 3;
                            fa2.ba = 0;
                        }
                    } else if (fa2.cu == 0) {
                        if (fa2.ca != 3) {
                            if (this.af != null && this.af.cu == 0 && fa2.br > fa2.bs / 2 && bf2.c <= fa2.bs / 20) {
                                fa2.ca = 4;
                                fa2.bT = -6;
                            } else {
                                fa2.ca = 2;
                                fa2.bT = 0;
                            }
                        }
                        if (ak.f(5) == 0) {
                            fa2.bj = -ak.c(2, 5);
                        }
                        if (fa2 == cn.g) {
                            ak.f(3);
                        }
                    }
                }
            }
            ++n2;
        }
        if (!this.ah && this.af != null && this.af.cu != 9 && this.af.br <= 0 && this.af.cF != 4) {
            this.af.N();
            this.af.cF = 4;
            cn.a(11, this.af.aY, this.af.aZ);
        }
    }

    private void f() {
        switch (ak.f(4)) {
            case 0: {
                this.O = 90;
                break;
            }
            case 1: {
                this.O = 270;
                break;
            }
            case 2: {
                this.O = 180;
                break;
            }
            case 3: {
                this.O = 0;
            }
        }
        this.aD = 4096;
        this.o = 0;
        this.p = 0;
        this.aC = 0;
        this.F = this.aD * ak.b(this.O) >> 10;
        this.G = this.aD * ak.a(this.O) >> 10;
    }

    private ar a(int n2, int n3, ar ar2) {
        if (n3 == 0) {
            n3 = 1;
        }
        if (n2 == 0) {
            n2 = 1;
        }
        int n4 = 0;
        int n5 = 0;
        int n6 = fa.f(n2, n3) / this.n;
        if (n6 == 0) {
            n6 = 1;
        }
        n4 = n2 / n6;
        n5 = n3 / n6;
        if (ak.e(n4) > ak.e(n2)) {
            n4 = n2;
        }
        if (ak.e(n5) > ak.e(n3)) {
            n5 = n3;
        }
        if (this.s != null) {
            this.i = this.s.aY;
            this.j = this.s.aZ - this.s.be / 2;
        }
        if (ar2 != null) {
            ar2.f = n4;
            ar2.g = n5;
            ar2.c = n6;
        } else {
            this.f = n6;
            this.o = n4;
            this.p = n5;
        }
        return ar2;
    }

    private ar a(int n2, int n3, ar ar2, fa fa2) {
        if (n3 == 0) {
            n3 = 1;
        }
        if (n2 == 0) {
            n2 = 1;
        }
        int n4 = 0;
        int n5 = 0;
        int n6 = fa.f(n2, n3) / this.n;
        if (n6 == 0) {
            n6 = 1;
        }
        n4 = n2 / n6;
        n5 = n3 / n6;
        if (ak.e(n4) > ak.e(n2)) {
            n4 = n2;
        }
        if (ak.e(n5) > ak.e(n3)) {
            n5 = n3;
        }
        this.i = fa2.aY;
        this.j = fa2.aZ - fa2.be / 2;
        ar2.f = n4;
        ar2.g = n5;
        ar2.c = n6;
        return ar2;
    }

    private ar b(int n2, int n3, ar ar2) {
        if (n3 == 0) {
            n3 = 1;
        }
        if (n2 == 0) {
            n2 = 1;
        }
        int n4 = 0;
        int n5 = 0;
        int n6 = fa.f(n2, n3) / this.n;
        if (n6 == 0) {
            n6 = 1;
        }
        n4 = n2 / n6;
        n5 = n3 / n6;
        if (ak.e(n4) > ak.e(n2)) {
            n4 = n2;
        }
        if (ak.e(n5) > ak.e(n3)) {
            n5 = n3;
        }
        ar2.f = n4;
        ar2.g = n5;
        ar2.c = n6;
        return ar2;
    }

    private void g() {
        this.D = this.s.aY * 1000;
        this.E = this.s.aZ * 1000 - this.s.be / 2 * 1000;
        this.Q = new int[3];
        int n2 = 0;
        while (n2 < 3) {
            this.Q[n2] = c[0][ak.f(3)];
            ++n2;
        }
        this.f = ak.c(5, 9);
        this.M = dx.a(6, 4);
        n2 = 0;
        while (n2 < 3) {
            int n3 = ak.c(5 + n2 * 60, 55 + n2 * 60);
            int n4 = ak.c(20, 30);
            this.M[n2 << 1][0] = ak.a(ak.d(n3)) * n4 + this.D;
            this.M[n2 << 1][1] = ak.b(ak.d(n3)) * n4 + this.E;
            int n5 = n3 + ak.b(4, 12);
            int n6 = n4 + ak.b(3, 10);
            this.M[n2 << 1][2] = ak.a(ak.d(n5)) * n6 + this.D;
            this.M[n2 << 1][3] = ak.b(ak.d(n5)) * n6 + this.E;
            this.M[(n2 << 1) + 1][0] = ak.a(ak.d(n3 += 180)) * (n4 += ak.b(3, 10)) + this.D;
            this.M[(n2 << 1) + 1][1] = ak.b(ak.d(n3)) * n4 + this.E;
            n6 = n4 + ak.b(3, 10);
            this.M[(n2 << 1) + 1][2] = ak.a(ak.d(n5 += 180)) * n6 + this.D;
            this.M[(n2 << 1) + 1][3] = ak.b(ak.d(n5)) * n6 + this.E;
            ++n2;
        }
    }

    private void a(int n2, int n3, int n4, int n5, boolean bl2) {
        int n6 = 0;
        int n7 = 0;
        int n8 = 0;
        int n9 = fa.c(n2, n3, n4, n5) / 15 + ak.f(3);
        int n10 = ak.f(2);
        n7 = ak.a(n4 - n2, n5 - n3);
        int n11 = 0;
        int n12 = 0;
        while (n12 < n9) {
            eo eo2 = new eo();
            if (n12 == 0) {
                eo2.a = n2 * 1000;
                eo2.b = n3 * 1000;
            } else {
                eo eo3 = (eo)this.W.a(n12 - 1);
                n11 = 20 + ak.g(10);
                n8 = fa.c(eo3.a / 1000, eo3.b / 1000, n4, n5);
                if ((n8 < 25 || n12 == n9 - 1) && bl2) {
                    eo2.a = n4 * 1000;
                    eo2.b = n5 * 1000;
                    this.W.a(eo2);
                    return;
                }
                n8 = n7;
                n8 = bl2 ? (ak.e(n6) > 50 ? (n6 > 0 ? (n8 -= ak.c(5, 50)) : (n8 += ak.c(5, 50))) : (n12 % 2 == n10 ? (n8 -= ak.c(5, 50)) : (n8 += ak.c(5, 50)))) : (ak.e(n6) > 50 ? (n6 > 0 ? (n8 -= ak.c(5, 50)) : (n8 += ak.c(5, 50))) : (n12 % 2 == n10 ? (n8 -= ak.c(10, 40)) : (n8 += ak.c(10, 40))));
                n6 += n8 - n7;
                n8 = ak.d(n8);
                eo2.a = eo3.a + ak.b(n8) * n11;
                eo2.b = eo3.b + ak.a(n8) * n11;
                if (ak.f(6) < 5) {
                    this.X.a(eo2);
                    new eo();
                    eo eo4 = null;
                    eo4 = eo2;
                    int n13 = 0;
                    int n14 = 0;
                    int n15 = ak.c(3, 7);
                    int n16 = 0;
                    while (n16 < n15) {
                        n13 = 5 + ak.g(3);
                        n14 = n8;
                        n14 = n16 % 2 == n10 ? (n14 -= ak.c(10, 40)) : (n14 += ak.c(10, 40));
                        n14 = ak.d(n14);
                        eo eo5 = new eo();
                        new eo().a = eo4.a + ak.b(n14) * n13;
                        eo5.b = eo4.b + ak.a(n14) * n13;
                        this.X.a(eo5);
                        eo4 = eo5;
                        ++n16;
                    }
                    eo4.a = -1;
                    this.X.a(eo4);
                }
            }
            this.W.a(eo2);
            ++n12;
        }
    }

    private eo a(int n2, int n3) {
        eo eo2 = new eo();
        int n4 = ak.c(0, 40);
        int n5 = ak.c(20, 50);
        this.g = p.d.a - n4;
        n2 = ak.e(this.g - n2);
        this.f = ak.e(n2 / this.o);
        if (this.f == 0) {
            this.f = 1;
        }
        this.h = n3 - n2 * 1000 / ak.c(n5);
        n2 = ak.e(this.h - n3);
        this.G = n2 * 1000 / this.f;
        eo2.b = this.h;
        eo2.a = this.g;
        eo2.i = this.o;
        eo2.j = this.G;
        eo2.n = this.f;
        return eo2;
    }

    private void h() {
        cs.t = ak.c(6, 12);
        this.r = -1;
        this.f = 20;
        this.V = (byte)8;
        if (this.s != null) {
            this.i = this.s.aY;
            this.j = this.s.aZ - this.s.be / 2;
        }
        if (ak.e(this.g - this.i) > ak.e(this.h - this.j)) {
            this.ac = 0;
            this.ad = 1;
        } else {
            this.ac = 1;
            this.ad = 0;
        }
        int n2 = fa.c(this.g, this.h, this.i, this.j);
        int n3 = ak.a(this.i - this.g, this.j - this.h);
        int n4 = this.g + ak.b(n3) * (n2 += 24) / 1000;
        n2 = this.h + ak.a(n3) * n2 / 1000;
        this.a(this.g, this.h, n4, n2, false);
    }

    private void i() {
        this.u = new ce(57);
        this.v = new ce(3);
        this.f = 14;
        this.n = 6;
        int n2 = 0;
        while (n2 < 16) {
            eo eo2 = new eo();
            new eo().a = this.g * 1000;
            eo2.b = this.h * 1000;
            eo2.i = 2 * ak.b(n2 * 225 / 10) * this.n;
            eo2.j = 1 * ak.a(n2 * 225 / 10) * this.n;
            eo2.n = 0;
            this.W.a(eo2);
            int n3 = (this.g + eo2.i) * 100 - this.g;
            int n4 = (this.h + eo2.j) * 100 - this.h;
            n3 = ak.a(n3, n4);
            eo2.p = this.c(n3);
            ++n2;
        }
    }

    private void j() {
        this.u = new ce(125);
        this.v = new ce(3);
        this.f = 14;
        this.n = 5;
        int n2 = 0;
        while (n2 < 16) {
            eo eo2 = new eo();
            new eo().a = this.g * 1000;
            eo2.b = this.h * 1000;
            eo2.i = 2 * ak.b(n2 * 225 / 10) * this.n;
            eo2.j = ak.a(n2 * 225 / 10) * this.n;
            eo2.n = 0;
            this.W.a(eo2);
            int n3 = (this.g + eo2.i) * 100 - this.g;
            int n4 = (this.h + eo2.j) * 100 - this.h;
            n3 = ak.a(n3, n4);
            eo2.p = this.c(n3);
            ++n2;
        }
    }

    private void k() {
        this.u = new ce(41);
        this.v = new ce(42);
        this.f = 25;
        this.n = 5;
        int n2 = 0;
        while (n2 < 16) {
            eo eo2 = new eo();
            new eo().a = this.g * 1000;
            eo2.b = this.h * 1000;
            eo2.i = 2 * ak.b(n2 * 225 / 10) * this.n;
            eo2.j = 1 * ak.a(n2 * 225 / 10) * this.n;
            eo2.n = 0;
            this.W.a(eo2);
            ++n2;
        }
    }

    private void l() {
        this.u = new ce(29);
        this.v = new ce(42);
        this.f = 25;
        this.n = 5;
        int n2 = 0;
        while (n2 < 16) {
            eo eo2 = new eo();
            new eo().a = this.g * 1000;
            eo2.b = this.h * 1000;
            eo2.i = 2 * ak.b(n2 * 225 / 10) * this.n;
            eo2.j = 1 * ak.a(n2 * 225 / 10) * this.n;
            eo2.n = 0;
            this.W.a(eo2);
            ++n2;
        }
    }

    private void m() {
        if (this.k == -1) {
            this.W.d();
        }
        int n2 = 0;
        while (n2 < this.ag.c()) {
            Object object = (bf)this.ag.a(n2);
            if (object != null && (object = fa.a(((bf)object).a, ((bf)object).b)) != null) {
                int n3 = ak.c(1, 4);
                if (fu.C) {
                    n3 = ak.c(1, 3);
                }
                int n4 = 0;
                while (n4 < n3) {
                    this.n = ak.c(14, 18);
                    eo eo2 = new eo();
                    new eo().a = ((fa)object).aY - 70 + ak.g(15);
                    eo2.b = this.E;
                    int n5 = ((fa)object).aY - eo2.a + ak.g(30);
                    int n6 = ((fa)object).aZ - eo2.b + 8 + ak.g(10);
                    if (n6 / this.n > 8) {
                        this.n = n6 / 8;
                    }
                    ar ar2 = new ar();
                    ar2 = this.a(n5, n6, ar2);
                    eo2.i = ar2.f;
                    eo2.j = ar2.g;
                    eo2.o = ar2.c;
                    eo2.n = 0;
                    this.W.a(eo2);
                    ++n4;
                }
            }
            ++n2;
        }
    }

    private void n() {
        this.aF = this.af.aY;
        this.aG = this.af.aZ;
        if (this.af != null) {
            this.h += this.af.be / 2;
            this.af.bF = true;
            this.af.bR = 0;
        }
        this.u = new ce(50);
        this.n = 20;
        int n2 = 0;
        int n3 = 0;
        if (this.s != null) {
            n2 = this.s.aY - this.g;
            n3 = this.s.aZ - this.h;
        } else {
            n2 = this.i - this.g;
            n3 = this.j - this.h;
        }
        int n4 = fa.f(n2, n3);
        n2 = ak.a(n2, n3);
        n3 = n4;
        this.i = this.g + n3 * ak.b(n2) / 1000;
        this.j = this.h + n3 * ak.a(n2) / 1000;
        int n5 = this.i;
        int n6 = this.j;
        do {
            this.i = n5;
            this.j = n6;
            if (n3 > 120) {
                n4 = -1;
                continue;
            }
            n5 = this.g + (n3 += 10) * ak.b(n2) / 1000;
            n6 = this.h + n3 * ak.a(n2) / 1000;
            n4 = fu.q.a(this.i, this.j);
        } while (n4 != -1 && n4 != 1);
        n2 = this.i - this.g;
        n3 = this.j - this.h;
        if (n3 == 0) {
            n3 = 1;
        }
        if (n2 == 0) {
            n2 = 1;
        }
        n4 = 0;
        n5 = 0;
        n6 = fa.f(n2, n3) / this.n;
        if (n6 == 0) {
            n6 = 1;
        }
        n4 = n2 / n6;
        n5 = n3 / n6;
        if (ak.e(n4) > ak.e(n2)) {
            n4 = n2;
        }
        if (ak.e(n5) > ak.e(n3)) {
            n5 = n3;
        }
        this.o = n4;
        this.p = n5;
        this.f = n6;
        if (this.f > 0) {
            this.V = (byte)(this.f / 2);
        }
        if (this.af != null && this.s != null) {
            this.i = this.af.aY + (this.f - 1) * n4;
            if (this.s != null) {
                this.j = this.af.aZ + this.s.be / 4 + (this.f - 1) * n5;
                return;
            }
            this.j = this.af.aZ + (this.f - 1) * n5;
        }
    }

    private void a(int n2, int n3, int n4) {
        if (this.k == -1) {
            this.W.d();
        }
        this.Q = new int[4];
        if (n4 <= n3) {
            n4 = n3 + 1;
        }
        int n5 = 0;
        while (n5 < 4) {
            this.Q[n5] = ak.f(2) == 0 ? c[this.S][ak.f(3)] : c[this.S][2];
            ++n5;
        }
        n5 = 0;
        while (n5 < 4) {
            ek ek2 = new ek();
            int n6 = 45 + n5 * 45 - 5;
            int n7 = 5 + n5 * 45;
            if (n6 <= n7) {
                n6 = n7 + 1;
            }
            int n8 = ak.c(n3, n4);
            int n9 = ak.c(n2, n2 + 3);
            n7 = ak.c(n7, n6);
            n6 = ak.c(13, 23);
            boolean bl2 = ak.f(4) == 0;
            n7 = ak.d(n7);
            ek2.a(this.D - ak.a(n7) * (n8 + n6), this.E - ak.b(n7) * (n8 + n6), this.D - ak.a(n7) * n6, this.E - ak.b(n7) * n6, ak.a(n7) * n9, ak.b(n7) * n9, bl2);
            this.W.a(ek2);
            ek2 = new ek();
            n7 += 180 + ak.b(2, 5);
            n7 = ak.d(n7);
            ek2.a(this.D - ak.a(n7) * (n8 + n6), this.E - ak.b(n7) * (n8 + n6), this.D - ak.a(n7) * n6, this.E - ak.b(n7) * n6, ak.a(n7) * n9, ak.b(n7) * n9, bl2);
            this.W.a(ek2);
            ++n5;
        }
    }

    private void o() {
        int n2 = ak.c(1, 3);
        int n3 = 0;
        while (n3 < n2) {
            ek ek2 = new ek();
            int n4 = ak.c(3, 12);
            int n5 = 0;
            if (n4 <= 5) {
                ek2.h = 16;
                n5 = 2;
            } else if (n4 <= 8) {
                n5 = 4;
                ek2.h = 12;
            } else {
                n5 = 5;
                ek2.h = 9;
            }
            int n6 = this.D + ak.g(15);
            int n7 = this.E - ak.g(10);
            ek2.a(n6, n7, n6, n7 - n4, 0, -n5, false);
            ek2.i = ak.f(3);
            this.W.a(ek2);
            ++n3;
        }
    }

    private void p() {
        int n2 = ak.c(0, 45);
        int n3 = 0;
        while (n3 < 8) {
            eo eo2 = new eo();
            int n4 = n2 + n3 * 360 / 8;
            eo2.a = this.D - ak.a(ak.d(n4)) * 30;
            eo2.b = this.E - ak.b(ak.d(n4)) * 30;
            eo2.i = ak.a(ak.d(n4)) << 2;
            eo2.j = ak.b(ak.d(n4)) << 2;
            this.W.a(eo2);
            ++n3;
        }
    }

    private void q() {
        int n2 = this.A;
        if (n2 >= 9) {
            n2 = 4;
        } else if (n2 > 3 && n2 > 4 && n2 < 9) {
            n2 -= 5;
        }
        ak.f(4);
        this.Q = new int[12];
        int n3 = ak.c(0, 30);
        int n4 = 0;
        while (n4 < 12) {
            this.Q[n4] = R[n2][ak.f(3)];
            ek ek2 = new ek();
            int n5 = 5;
            int n6 = n3 + n4 * 360 / 12;
            int n7 = ak.c(20, 40);
            if (ak.f(3) == 0) {
                n5 = 8;
                n7 = ak.c(40, 55);
            }
            ek2.e = ak.a(ak.d(n6)) * n5;
            ek2.f = ak.b(ak.d(n6)) * n5;
            ek2.a = this.D - ak.a(ak.d(n6)) * n7;
            ek2.b = this.E - ak.b(ak.d(n6)) * n7;
            ek2.d = this.E - ak.b(ak.d(n6)) * (n7 + 6);
            ek2.c = this.D - ak.a(ak.d(n6)) * (n7 + 6);
            ek2.j = ak.f(3) == 0;
            this.W.a(ek2);
            ++n4;
        }
    }

    private void r() {
        int n2 = this.A;
        if (n2 > 3 && n2 > 4 && n2 < 9) {
            n2 -= 5;
        }
        ak.f(4);
        this.Q = new int[12];
        int n3 = ak.c(0, 30);
        int n4 = 0;
        while (n4 < 12) {
            this.Q[n4] = R[n2][ak.f(3)];
            ek ek2 = new ek();
            int n5 = 4;
            int n6 = n3 + n4 * 360 / 12;
            int n7 = ak.c(10, 25);
            if (ak.f(3) == 0) {
                n5 = 6;
                n7 = ak.c(20, 40);
            }
            ek2.e = ak.a(ak.d(n6)) * n5;
            ek2.f = ak.b(ak.d(n6)) * n5;
            ek2.a = this.D - ak.a(ak.d(n6)) * n7;
            ek2.b = this.E - ak.b(ak.d(n6)) * n7;
            ek2.d = this.E - ak.b(ak.d(n6)) * (n7 + 6);
            ek2.c = this.D - ak.a(ak.d(n6)) * (n7 + 6);
            ek2.j = ak.f(3) == 0;
            this.W.a(ek2);
            ++n4;
        }
    }

    private void a(int n2, fa fa2) {
        int n3 = 0;
        int n4 = 0;
        if (fa2 != null) {
            n3 = this.g - fa2.aY;
            n4 = this.h - (fa2.aZ - fa2.be / 2);
        } else {
            n3 = this.g - this.i;
            n4 = this.h - this.j;
        }
        int n5 = ak.d(ak.a(n3, n4) + n2);
        n2 = ak.d(ak.a(-n3, -n4) + n2);
        eo eo2 = new eo();
        if (fa2 != null) {
            eo2.a = fa2.aY + 50 * ak.b(n5) / 1000;
            eo2.b = fa2.aZ - fa2.be / 2 + 50 * ak.a(n5) / 1000;
        } else {
            eo2.a = this.i + 50 * ak.b(n5) / 1000;
            eo2.b = this.j + 50 * ak.a(n5) / 1000;
        }
        eo2.i = 30 * ak.b(n2) / 1000;
        eo2.j = 30 * ak.a(n2) / 1000;
        this.W.a(eo2);
    }

    private void s() {
        if (this.s != null) {
            this.i = this.s.aY;
            this.j = this.s.aZ - this.s.be / 2;
        }
        this.f = 20;
        this.n = 20;
        this.u = new ce(15);
        this.v = new ce(17);
        this.w = new ce(26);
        this.N = 32;
        int n2 = ak.f(360);
        int n3 = 0;
        while (n3 < 5) {
            eo eo2 = new eo();
            new eo().a = this.i * 1000;
            eo2.b = this.j * 1000;
            eo2.c = ak.d(n2 + n3 * 72);
            eo2.i = ak.a(ak.d(eo2.c)) * this.N;
            eo2.j = ak.b(ak.d(eo2.c)) * this.N;
            int n4 = ak.a(-eo2.i, -eo2.j);
            eo2.p = this.c(n4);
            this.W.a(eo2);
            eo eo3 = new eo();
            new eo().a = eo2.a + eo2.i;
            eo3.b = eo2.b + eo2.j;
            eo3.i = ak.a(ak.d(eo2.c + 180)) * 5;
            eo3.j = ak.b(ak.d(eo2.c + 180)) * 5;
            this.X.a(eo3);
            ++n3;
        }
    }

    private void t() {
        cs.t = 103;
        if (this.s != null) {
            this.g = this.s.aY;
            this.h = this.s.aZ + this.s.be / 4;
        } else {
            this.g = this.i;
            this.h = this.j;
        }
        this.u = new ce(53);
        this.n = 4;
        this.f = 6;
        if (this.f > 0) {
            this.V = (byte)(this.f / 2);
        }
        if (this.s != null) {
            this.i = this.s.aY;
            this.j = this.s.aZ - this.s.be / 4;
        }
    }

    private void u() {
        this.h += 10;
        if (this.m == 1) {
            this.h -= 5;
        }
        this.u = new ce(8);
        this.v = new ce(53);
        this.n = 14;
        this.b(10);
        int n2 = 0;
        int n3 = 0;
        if (this.s != null) {
            n2 = this.s.aY - this.g;
            n3 = this.s.aZ - this.h;
        } else {
            n2 = this.i - this.g;
            n3 = this.j - this.h;
        }
        this.a(n2, n3, null);
        if (this.m != 1) {
            eo eo2 = new eo();
            new eo().a = this.g;
            eo2.b = this.h;
            this.W.a(eo2);
        }
        if (this.s != null) {
            this.i = this.s.aY;
            this.j = this.s.aZ - this.s.be / 4;
        }
    }

    private void v() {
        this.h += 8;
        this.n = 12;
        int n2 = 0;
        int n3 = 0;
        if (this.s != null) {
            n2 = this.s.aY - this.g;
            n3 = this.s.aZ - this.s.be / 2 - this.h;
        } else {
            n2 = this.i - this.g;
            n3 = this.j - this.h;
        }
        this.h += 6;
        this.n = 16;
        this.u = new ce(57);
        this.v = new ce(3);
        int n4 = ak.a(n2, n3);
        this.as = this.c(n4);
        this.a(n2, n3, null);
        if (this.o >= 0) {
            this.ab = 0;
            return;
        }
        this.ab = 2;
    }

    private void w() {
        this.h += 5;
        if (this.d == 22) {
            this.B = 17;
            this.u = new ce(74);
            this.n = 22;
        } else if (this.d == 31) {
            this.B = 18;
            this.h += 3;
            this.u = new ce(97);
            this.v = new ce(31);
            this.n = 16;
        }
        int n2 = 0;
        int n3 = 0;
        if (this.s != null) {
            n2 = this.s.aY - this.g;
            n3 = this.s.aZ - this.s.be / 2 - this.h;
        } else {
            n2 = this.i - this.g;
            n3 = this.j - this.h;
        }
        this.a(n2, n3, null);
        n2 = ak.a(n2, n3);
        this.as = this.c(n2);
    }

    private void x() {
        this.h += 5;
        if (this.d == 99) {
            this.B = 34;
            this.h += 3;
            this.u = new ce(135);
            this.n = 16;
        }
        int n2 = 0;
        int n3 = 0;
        if (this.s != null) {
            n2 = this.s.aY - this.g;
            n3 = this.s.aZ - this.s.be / 2 - this.h;
        } else {
            n2 = this.i - this.g;
            n3 = this.j - this.h;
        }
        this.a(n2, n3, null);
        n2 = ak.a(n2, n3);
        this.as = this.c(n2);
    }

    private void y() {
        this.aj = 20;
        this.ak = -50;
        this.h += this.ak;
        this.g += this.aj;
        this.B = 32;
        this.u = new ce(133);
        this.v = new ce(31);
        this.n = 16;
        int n2 = 0;
        int n3 = 0;
        if (this.s != null) {
            n2 = this.s.aY - this.g;
            n3 = this.s.aZ - this.h;
        } else {
            n2 = this.i - this.g;
            n3 = this.j - this.h;
        }
        this.a(n2, n3, null);
        n2 = ak.a(n2, n3);
        this.as = this.c(n2);
    }

    private void b(int n2, int n3) {
        ar ar2 = new ar();
        this.b(n2 -= this.g, n3 -= this.h, ar2);
        eo eo2 = new eo();
        new eo().a = this.g;
        eo2.b = this.h;
        eo2.i = ar2.f;
        eo2.j = ar2.g;
        eo2.o = ar2.c;
        n2 = ak.a(n2, n3);
        eo2.p = this.c(n2);
        this.W.a(eo2);
    }

    private void z() {
        int n2;
        int n3;
        this.h += 5;
        this.f = 5;
        this.u = new ce(47);
        this.n = 22;
        if (this.s != null) {
            n3 = this.s.aY;
            n2 = this.s.aZ - this.s.be / 2;
        } else {
            n3 = this.i;
            n2 = this.j;
        }
        int n4 = ak.a(n3 - this.g, n2 - this.h);
        this.as = this.c(n4);
        n4 = 0;
        while (n4 < 4) {
            int n5 = n3 + ak.b(0, 13) - this.g;
            int n6 = n2 + ak.b(0, 13) - this.h;
            ar ar2 = new ar();
            this.a(n5, n6, ar2);
            eo eo2 = new eo();
            new eo().a = this.g;
            eo2.b = this.h;
            eo2.i = ar2.f;
            eo2.j = ar2.g;
            eo2.o = ar2.c;
            this.W.a(eo2);
            ++n4;
        }
    }

    private void A() {
        if (this.s == null) {
            if (this.k < this.f) {
                this.k = this.f;
            }
            return;
        }
        int n2 = ak.a(this.i - this.g, this.j - this.h);
        this.as = this.c(n2);
        n2 = 0;
        while (n2 < 6) {
            int n3 = this.i + ak.b(0, 35) - this.g;
            int n4 = this.j + ak.b(0, 35) - this.h;
            ar ar2 = new ar();
            this.b(n3, n4, ar2);
            eo eo2 = new eo();
            new eo().a = this.g;
            eo2.b = this.h;
            eo2.i = ar2.f;
            eo2.j = ar2.g;
            eo2.o = ar2.c + ak.f(2);
            eo2.p = this.as;
            this.W.a(eo2);
            ++n2;
        }
    }

    private void B() {
        this.r = -1;
        if (this.af != null) {
            this.h += this.af.be / 2;
        }
        this.u = new ce(65);
        this.v = new ce(67);
        this.f = 23;
        int n2 = 0;
        while (n2 < 10) {
            eo eo2 = new eo();
            int n3 = ak.c(180, 360);
            eo2.a = 17 * ak.b(n3) / 1000;
            eo2.b = 15 * ak.a(n3) / 1000 - 5;
            eo2.o = ak.f(2);
            eo2.p = ak.f(4);
            eo2.h = 50;
            this.W.a(eo2);
            ++n2;
        }
    }

    private void C() {
        this.V = (byte)4;
        this.u = this.d == 47 ? new ce(87) : new ce(127);
        this.v = new ce(75);
        if (this.af != null) {
            this.h = this.af.aZ;
        }
        if (this.s != null) {
            this.i = this.s.aY;
            this.j = this.s.aZ - this.s.be / 4;
        }
        this.f = 20;
        int n2 = this.g * 1000;
        int n3 = this.h * 1000;
        int n4 = 0;
        int n5 = 0;
        int n6 = ak.a(this.i - this.g, this.j - this.h);
        n4 = fa.f(this.i - this.g, this.j - this.h);
        if (n4 > 60) {
            n2 = this.g * 1000 + (n4 - 50) * ak.b(n6);
            n3 = this.h * 1000 + (n4 - 50) * ak.a(n6);
        }
        n4 = 18 * ak.b(n6);
        n5 = 18 * ak.a(n6);
        eo eo2 = new eo();
        new eo().o = 0;
        eo2.a = n2 + n4;
        eo2.b = n3 + n5;
        eo2.p = ak.f(5);
        if (this.m == 2) {
            eo2.m = 2;
        }
        this.W.a(eo2);
        n2 = 1;
        while (n2 < 6) {
            eo2 = new eo();
            new eo().o = n2 / 2;
            eo eo3 = (eo)this.W.a(n2 - 1);
            int cfr_ignored_0 = n2 % 2;
            eo2.a = eo3.a + n4;
            if (n6 > 1575 && n6 <= 3375) {
                int cfr_ignored_1 = n2 % 2;
                eo2.b = eo3.b + n5;
            } else {
                int cfr_ignored_2 = n2 % 2;
                eo2.b = eo3.b + n5;
            }
            eo2.m = 0;
            eo2.p = ak.f(5);
            if (this.m == 2) {
                eo2.m = 2;
            }
            this.W.a(eo2);
            ++n2;
        }
    }

    private void D() {
        this.n = 5;
        if (this.af != null && this.s != null && fa.c(this.af.aY, this.s.aZ, this.af.aZ, this.s.aZ) < 15) {
            this.n = 2;
        }
        switch (this.m) {
            case 2: {
                this.g -= this.n;
                this.D = -this.n;
                this.as = 10;
                this.ab = 2;
                break;
            }
            case 3: {
                this.g += this.n;
                this.D = this.n;
                this.as = 6;
                this.ab = 0;
                break;
            }
            case 1: {
                this.h -= this.n;
                this.E = -this.n;
                this.as = 33;
                this.ab = 6;
                break;
            }
            case 0: {
                this.h += this.n;
                this.E = this.n;
                this.as = 17;
                this.ab = 5;
            }
        }
        switch (this.A) {
            case 0: {
                this.u = new ce(106);
                break;
            }
            case 1: {
                this.u = new ce(107);
                break;
            }
            case 2: {
                this.u = new ce(108);
                break;
            }
            case 3: {
                this.u = new ce(109);
                break;
            }
            case 4: {
                this.u = new ce(110);
                break;
            }
            default: {
                this.u = new ce(106);
            }
        }
        this.f = 8;
    }

    private void E() {
        this.n = 12;
        int n2 = 0;
        int n3 = 0;
        if (this.s != null) {
            n2 = this.s.aY - this.g;
            n3 = this.s.aZ - this.h;
        } else {
            n2 = this.i - this.g;
            n3 = this.j - this.h;
        }
        this.a(n2, n3, null);
        this.D = this.g;
        this.E = this.h;
        this.E += 10;
        if (this.m == 1) {
            this.E -= 5;
        }
        int n4 = 10;
        i i2 = this;
        switch (i2.m) {
            case 1: {
                i2.E -= 20;
                return;
            }
            case 0: {
                i2.E += 20;
                return;
            }
            case 2: {
                i2.D -= 20;
                return;
            }
            case 3: {
                i2.D += 20;
            }
        }
    }

    private void F() {
        if (this.s == null) {
            this.c();
            return;
        }
        int n2 = this.s.aY - this.g;
        int n3 = this.s.aZ - (this.s.be >> 1) - this.h;
        ++this.aC;
        if (ak.e(n2) < 16 && ak.e(n3) < 16 || this.aC > this.f) {
            this.c();
            return;
        }
        int n4 = ak.a(n2, n3);
        if (Math.abs(n4 - this.O) < 90 || n2 * n2 + n3 * n3 > 4096) {
            this.O = Math.abs(n4 - this.O) < 15 ? n4 : (n4 - this.O >= 0 && n4 - this.O < 180 || n4 - this.O < -180 ? ak.d(this.O + 15) : ak.d(this.O - 15));
        }
        if (this.aD < 8192) {
            this.aD += 2048;
        }
        this.F = this.aD * ak.b(this.O) >> 10;
        this.G = this.aD * ak.a(this.O) >> 10;
        n2 += this.F;
        this.g += (n2 >>= 10);
        n2 = (n3 += this.G) >> 10;
        this.h += n2;
    }

    private void G() {
        int n2;
        int n3;
        eo eo2;
        if (this.d == 96) {
            eo2 = new eo();
            new eo().a = this.g;
            eo2.b = this.h;
            this.W.a(eo2);
        }
        if (this.d == 88) {
            eo2 = new eo();
            new eo().a = this.g;
            eo2.b = this.h;
            this.W.a(eo2);
        }
        if (this.s == null || this.s.cK || this.k >= this.f || this.s.cL) {
            this.k = this.f;
            return;
        }
        if (this.d == 92 || this.d == 89) {
            n3 = this.af.aY - this.g;
            n2 = this.af.aZ - (this.af.be >> 1) - this.h;
        } else {
            n3 = this.s.aY - this.g;
            n2 = this.s.aZ - (this.s.be >> 1) - this.h;
        }
        ++this.aC;
        if (ak.e(n3) < 16 && ak.e(n2) < 16 || this.aC > this.f) {
            this.k = this.f;
            return;
        }
        int n4 = ak.a(n3, n2);
        if (Math.abs(n4 - this.O) < 90 || n3 * n3 + n2 * n2 > 4096) {
            this.O = Math.abs(n4 - this.O) < 15 ? n4 : (n4 - this.O >= 0 && n4 - this.O < 180 || n4 - this.O < -180 ? ak.d(this.O + 15) : ak.d(this.O - 15));
        }
        if (this.aD < 8192) {
            this.aD += 3096;
        }
        this.F = this.aD * ak.b(this.O) >> 10;
        this.G = this.aD * ak.a(this.O) >> 10;
        n3 += this.F;
        this.g += (n3 >>= 10);
        n3 = (n2 += this.G) >> 10;
        this.h += n3;
        if (this.d != 88) {
            eo eo3 = new eo();
            new eo().a = this.g;
            eo3.b = this.h;
            this.W.a(eo3);
        }
    }

    private void H() {
        if (this.k >= this.f) {
            this.k = this.f;
            return;
        }
        int n2 = this.i - this.g;
        int n3 = this.j - this.h;
        ++this.aC;
        if (ak.e(n2) < 16 && ak.e(n3) < 16 || this.aC > this.f) {
            this.k = this.f;
            return;
        }
        int n4 = ak.a(n2, n3);
        if (Math.abs(n4 - this.O) < 90 || n2 * n2 + n3 * n3 > 4096) {
            this.O = Math.abs(n4 - this.O) < 15 ? n4 : (n4 - this.O >= 0 && n4 - this.O < 180 || n4 - this.O < -180 ? ak.d(this.O + 15) : ak.d(this.O - 15));
        }
        if (this.aD < 8192) {
            this.aD += 3096;
        }
        this.F = this.aD * ak.b(this.O) >> 10;
        this.G = this.aD * ak.a(this.O) >> 10;
        n2 += this.F;
        this.g += (n2 >>= 10);
        n2 = (n3 += this.G) >> 10;
        this.h += n2;
        eo eo2 = new eo();
        new eo().a = this.g;
        eo2.b = this.h;
        this.W.a(eo2);
    }

    private void b(bx bx2) {
        if (this.u == null) {
            return;
        }
        int n2 = 0;
        while (n2 < this.W.c()) {
            eo eo2 = (eo)this.W.a(n2);
            if (eo2.n < this.f) {
                this.a(bx2, this.u, eo2.p, eo2.a / 1000, eo2.b / 1000, false);
            }
            ++n2;
        }
    }

    private void c(bx bx2) {
        if (this.u == null) {
            return;
        }
        int n2 = 0;
        while (n2 < this.W.c()) {
            eo eo2 = (eo)this.W.a(n2);
            if (eo2.n < this.f) {
                this.a(bx2, this.u, eo2.p, eo2.a / 1000, eo2.b / 1000, false);
            }
            ++n2;
        }
    }

    private void I() {
        if (this.k >= this.f) {
            int n2 = 0;
            while (n2 < this.W.c()) {
                eo eo2 = (eo)this.W.a(n2);
                if (this.d == 90) {
                    cn.a(10, eo2.a / 1000, eo2.b / 1000);
                    cn.a(15, eo2.a / 1000, eo2.b / 1000 + this.s.be / 4);
                } else if (this.d == 91) {
                    cn.a(44, eo2.a / 1000, eo2.b / 1000);
                }
                ++n2;
            }
            this.c();
            return;
        }
        int n3 = 0;
        while (n3 < this.W.c()) {
            eo eo3 = (eo)this.W.a(n3);
            eo3.a += eo3.i;
            eo3.b += eo3.j;
            int n4 = fu.q.a(eo3.a / 1000, eo3.b / 1000);
            if (n4 == -1 || n4 == 1 || !dy.a(eo3.a / 1000, eo3.b / 1000, this.u.a, this.u.b)) {
                if (this.d == 90) {
                    cn.a(10, eo3.a / 1000, eo3.b / 1000);
                    cn.a(15, eo3.a / 1000, eo3.b / 1000 + this.s.be / 4);
                } else if (this.d == 91) {
                    cn.a(44, eo3.a / 1000, eo3.b / 1000);
                }
                this.W.d(eo3);
            }
            ++n3;
        }
    }

    private void a(bx bx2, ce ce2, int n2, int n3, int n4, boolean bl2) {
        int n5 = ce2.c / 3;
        ce2.c(n5 * this.Z[n2] + this.k % n5, n3, n4, this.aa[n2], 3, bx2);
    }

    private void b(int n2, int n3, int n4, int n5) {
        n2 = fu.q.a(n3, n5);
        if (n2 == 1 || n2 == -1) {
            this.af.bf = n3;
            this.af.bg = n5;
            this.af.aY = n3;
            this.af.aZ = n5;
            this.c();
            return;
        }
        if (this.af == null || this.af != cn.g) {
            this.af.bf = n3;
            this.af.bg = n5;
            this.af.aY = n3;
            this.af.aZ = n5;
            return;
        }
        this.af.bf = n3;
        this.af.bg = n5;
        this.af.aY = this.aF;
        this.af.aZ = this.aG;
        this.af.cj = n3;
        this.af.ck = n5;
        this.af.bl = n3;
        this.af.bm = n5;
    }

    public static int a(int[] nArray, fa fa2, fa fa3, int[] nArray2) {
        int n2 = -1;
        int n3 = 0;
        while (n3 < nArray.length) {
            switch (nArray[n3]) {
                case 2: 
                case 3: {
                    cn.b(41, fa3.ct, fa3.cu, fa2.ct, fa2.cu, nArray2[n3], fa2.br, (byte)(nArray[n3] - 2));
                    cn.a("-" + nArray2[n3], fa3.aY, fa3.aZ - fa3.be / 2, nArray[n3] == 2 ? 3 : 4);
                    break;
                }
                case 4: {
                    cn.a(6, fa3.ct, fa3.cu, fa3.ct, fa3.cu, nArray2[n3], fa2.br);
                    if (fa2 == cn.g) {
                        cn.a(df.dx, fa3.aY, fa3.aZ - fa3.be / 2, 7);
                        n2 = 7;
                        break;
                    }
                    cn.a(df.dx, fa3.aY, fa3.aZ - fa3.be / 2, 6);
                    break;
                }
                case 1: {
                    cn.a(29, fa3.aY, fa3.aZ - fa3.be / 2);
                    if (fa2 == cn.g) {
                        cn.a(df.dw, fa3.aY, fa3.aZ - fa3.be / 2, 7);
                        n2 = 7;
                        break;
                    }
                    cn.a(df.dw, fa3.aY, fa3.aZ - fa3.be / 2, 6);
                    break;
                }
                case 5: {
                    cn.a(67, fa3.ct, fa3.cu, fa2.ct, fa2.cu, nArray2[n3], fa2.br);
                    if (fa3 == cn.g) {
                        cn.a(df.fA, fa3.aY, fa3.aZ - fa3.be / 2, 7);
                    } else {
                        cn.a(df.fA, fa3.aY, fa3.aZ - fa3.be / 2, 6);
                    }
                    if (fa2.br > 0 || fa2.cF == 4) break;
                    fa2.N();
                    fa2.cF = 4;
                    fa2.aW = fu.ak;
                    cn.a(11, fa2.aY, fa2.aZ);
                }
            }
            ++n3;
        }
        return n2;
    }

    public static boolean a(int n2) {
        return n2 == 93 || n2 == 99 || n2 == 95 || n2 == 96 || n2 == 97 || n2 == 98 || n2 == 108 || n2 == 113 || n2 == 104 || n2 == 114 || n2 == 115;
    }

    private void J() {
        if (this.s != null) {
            if (this.k == 1) {
                cs.t = 103;
                cn.a(9, this.s.aY, this.s.aZ - 2);
                cn.a(47, this.s.aY, this.s.aZ, this.s.bL);
            }
            if (!this.s.bH || this.s != null && this.s.cK) {
                this.x = true;
            }
        }
    }

    private void K() {
        if (this.s != null && (this.s.cF == 4 || !this.s.bI || this.s == null || this.s != null && this.s.cK)) {
            this.x = true;
        }
    }

    private void L() {
        int n2 = 0;
        while (n2 < this.W.c()) {
            eo eo2 = (eo)this.W.a(n2);
            if (this.s == null) {
                this.c();
                return;
            }
            int n3 = this.s.aY - eo2.a;
            int n4 = this.s.aZ - (this.s.be >> 1) - eo2.b;
            ++this.aC;
            if (ak.e(n3) < 16 && ak.e(n4) < 16 || this.aC > this.f) {
                this.c();
                cn.a(45, this.s.aY, this.s.aZ - 20);
                return;
            }
            int n5 = ak.a(n3, n4);
            if (Math.abs(n5 - this.O) < 90 || n3 * n3 + n4 * n4 > 4096) {
                this.O = Math.abs(n5 - this.O) < 15 ? n5 : (n5 - this.O >= 0 && n5 - this.O < 180 || n5 - this.O < -180 ? ak.d(this.O + 15) : ak.d(this.O - 15));
            }
            if (this.aD < 8192) {
                this.aD += 2048;
            }
            this.F = this.aD * ak.b(this.O) >> 10;
            this.G = this.aD * ak.a(this.O) >> 10;
            n3 += this.F;
            eo2.a += (n3 >>= 10);
            n3 = (n4 += this.G) >> 10;
            eo2.b += n3;
            if (this.k % 2 == 0) {
                cn.a(9, eo2.a, eo2.b);
                cn.a(46, eo2.a, eo2.b - 2);
            }
            ++eo2.n;
            ++n2;
        }
        if (this.k >= this.f) {
            this.c();
        }
    }

    public final void a(short s2) {
        this.e = s2;
        this.g = this.s.aY;
        this.h = this.s.aZ;
        this.s.bb = 0;
        this.s.bc = 0;
        this.s.bf = this.g;
        this.s.bg = this.h;
        if (this.d == 101) {
            this.s.dK = true;
            this.s.bM = dx.a() + (long)(s2 * 1000);
            return;
        }
        if (this.d == 102) {
            this.s.dJ = true;
            this.s.bN = dx.a() + (long)(s2 * 1000);
            return;
        }
        if (this.d == 107) {
            this.s.bO = dx.a() + (long)(s2 * 1000);
            this.s.dL = true;
            return;
        }
        if (this.d == 103) {
            this.s.dM = true;
            this.s.bP = dx.a() + (long)(s2 * 1000);
            return;
        }
        if (this.d == 100) {
            this.s.bI = true;
            this.s.bQ = dx.a() + (long)(s2 * 1000);
            return;
        }
        this.s.bH = true;
        this.s.bL = dx.a() + (long)(s2 * 1000);
    }

    public final void a(short s2, byte by2) {
        this.af = fa.a(s2, by2);
    }
}

