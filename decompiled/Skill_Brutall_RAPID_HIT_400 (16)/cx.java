/*
 * Decompiled with CFR 0.152.
 */
public final class cx
extends dy {
    private et a = new et("EffectEnd VecEffEnd");
    private et b = new et("EffectEnd VecSubEffEnd");
    private int c;
    private int z;
    private eo A;
    private byte[] B;
    private int C = 0;
    private long D;
    private int E = 2000;
    private dr F;
    private int G = 0;
    private int H;

    public cx(int n2, int n3, int n4) {
        this.k = -1;
        this.d = n2;
        this.g = n3;
        this.h = n4;
        switch (n2) {
            case 0: {
                this.u = new ce(53);
                this.f = 6;
                return;
            }
            case 51: {
                this.u = new ce(140);
                this.f = 6;
                return;
            }
            case 1: {
                this.u = new ce(29);
                this.f = 3;
                return;
            }
            case 2: {
                this.u = new ce(18);
                this.f = 4;
                return;
            }
            case 3: {
                this.u = new ce(27);
                this.f = 15;
                n2 = 0;
                while (n2 < 7) {
                    eo eo2 = new eo();
                    new eo().a = n3 + ak.g(22);
                    eo2.b = n4 + ak.g(8);
                    eo2.m = ak.f(this.u.c);
                    this.a.a(eo2);
                    ++n2;
                }
                return;
            }
            case 4: {
                this.u = new ce(4);
                this.f = 5;
                return;
            }
            case 5: {
                this.u = new ce(51);
                this.f = 6;
                return;
            }
            case 6: {
                this.u = new ce(52);
                this.f = 4;
                return;
            }
            case 7: {
                this.u = new ce(54);
                this.f = 4;
                return;
            }
            case 9: {
                if (fu.C) {
                    this.b();
                    return;
                }
                this.u = new ce(56);
                this.f = ak.c(11, 15);
                n2 = ak.c(3, 7);
                int n5 = 0;
                while (n5 < n2) {
                    eo eo3 = new eo();
                    new eo().a = n3 + ak.g(5);
                    eo3.b = n4 + ak.g(7);
                    eo3.p = ak.f(this.u.c);
                    eo3.m = ak.f(2);
                    eo3.j = -ak.c(6, 9);
                    eo3.i = ak.c(1, 4);
                    if (n5 % 2 == 0) {
                        eo3.i = -eo3.i;
                    }
                    this.a.a(eo3);
                    ++n5;
                }
                return;
            }
            case 10: {
                this.u = new ce(58);
                this.f = 4;
                return;
            }
            case 11: {
                this.u = new ce(42);
                this.f = 9;
                return;
            }
            case 12: {
                this.u = new ce(60);
                this.f = 4;
                return;
            }
            case 13: {
                this.u = new ce(9);
                this.f = 4;
                return;
            }
            case 14: 
            case 15: {
                if (fu.C) {
                    this.b();
                    return;
                }
                int n6 = 0;
                if (n2 == 14) {
                    this.u = new ce(1);
                    n6 = ak.c(7, 12);
                } else {
                    this.u = new ce(5);
                    n6 = ak.c(7, 12);
                }
                this.f = 12;
                int n7 = 0;
                while (n7 < n6) {
                    eo eo4 = new eo();
                    new eo().a = n3 + ak.g(4);
                    eo4.b = n4 + ak.g(5);
                    eo4.p = ak.f(this.u.c);
                    eo4.j = -ak.c(5, 9);
                    eo4.i = ak.c(0, 3);
                    if (n7 % 2 == 0) {
                        eo4.i = -eo4.i;
                    }
                    this.a.a(eo4);
                    ++n7;
                }
                return;
            }
            case 26: {
                this.r = -1;
                int n8 = ak.f(2);
                this.u = n8 == 0 ? new ce(90) : new ce(13);
                this.f = ak.c(74, 85);
                this.a(20);
                return;
            }
            case 19: {
                if (fu.C) {
                    this.b();
                    return;
                }
                this.u = new ce(28);
                this.l = ak.f(2) == 0 ? 0 : 2;
                this.f = 2;
                return;
            }
            case 21: 
            case 33: {
                int n9;
                if (this.d == 33) {
                    this.u = new ce(2);
                    n9 = 30;
                    this.f = 30;
                } else {
                    this.u = new ce(66);
                    n9 = 40;
                    this.f = 12;
                }
                n2 = 0;
                while (n2 < n9) {
                    eo eo5 = new eo();
                    new eo().a = n3 + ak.g(10);
                    eo5.b = n4 - ak.g(8);
                    eo5.p = ak.f(this.u.c);
                    eo5.j = -ak.c(3, 11);
                    eo5.i = this.d == 33 ? ak.c(0, 4) : ak.c(0, 3);
                    if (n2 % 2 == 0) {
                        eo5.i = -eo5.i;
                    }
                    this.a.a(eo5);
                    ++n2;
                }
                return;
            }
            case 24: {
                this.u = new ce(12);
                this.f = ak.c(18, 23);
                this.r = -1;
                return;
            }
            case 25: 
            case 28: 
            case 40: {
                if (this.d == 25) {
                    this.u = new ce(86);
                } else if (this.d == 28) {
                    this.u = new ce(96);
                } else if (this.d == 40) {
                    n2 = fu.q.a(n3, n4);
                    if (n2 == 2 || n2 == -1) {
                        return;
                    }
                    this.u = new ce(19);
                }
                this.r = -1;
                this.f = ak.c(74, 85);
                this.a(20);
                return;
            }
            case 27: 
            case 30: {
                this.f = 20;
                this.r = -1;
                if (this.d == 27) {
                    this.u = new ce(92);
                } else if (this.d == 30) {
                    this.u = new ce(115);
                }
                n2 = 0;
                while (n2 < 3) {
                    eo eo6 = new eo();
                    new eo().a = n3 + ak.g(3);
                    eo6.b = n4 + ak.g(3);
                    eo6.i = ak.f(2) == 0 ? (n2 % 2 == 0 ? ak.f(3) : -ak.f(3)) : ak.g(3);
                    eo6.j = -5;
                    eo6.o = ak.c(6, 12);
                    eo6.p = n2++;
                    this.a.a(eo6);
                }
                return;
            }
            case 29: {
                this.u = new ce(105);
                this.f = ak.c(11, 15);
                n2 = ak.c(3, 6);
                int n10 = 0;
                while (n10 < n2) {
                    eo eo7 = new eo();
                    new eo().a = n3 + ak.g(5);
                    eo7.b = n4 + ak.g(7);
                    eo7.p = ak.f(this.u.c);
                    eo7.m = ak.f(2);
                    eo7.j = -ak.c(6, 9);
                    eo7.i = ak.c(1, 4);
                    if (n10 % 2 == 0) {
                        eo7.i = -eo7.i;
                    }
                    this.a.a(eo7);
                    ++n10;
                }
                return;
            }
            case 32: {
                v0.v = new ce(67);
                this.f = 23;
                return;
            }
            case 34: {
                this.u = new ce(14);
                this.f = 18;
                return;
            }
            case 54: {
                this.u = new ce(144);
                this.f = 10;
                return;
            }
            case 35: {
                this.u = new ce(122);
                this.f = 6;
                return;
            }
            case 36: {
                this.u = new ce(4);
                this.f = 10;
                return;
            }
            case 38: {
                this.u = new ce(65);
                this.v = new ce(122);
                this.w = new ce(14);
                this.f = 12;
                return;
            }
            case 39: {
                this.f = 55;
                return;
            }
            case 42: {
                this.u = new ce(7);
                this.v = new ce(2);
                this.f = 20;
                this.z = 0;
                int n11 = 0;
                while (n11 < 8) {
                    int n12 = ak.c(4, 6);
                    eo eo8 = new eo();
                    new eo().a = n3 * 1000;
                    eo8.b = n4 * 1000;
                    eo8.i = ak.b(ak.d(this.z)) * n12;
                    eo8.j = ak.a(ak.d(this.z)) * n12;
                    this.z += 45;
                    this.a.a(eo8);
                    ++n11;
                }
                return;
            }
            case 43: {
                this.u = new ce(124);
                this.f = 10;
                return;
            }
            case 44: {
                this.u = new ce(70);
                this.f = 4;
                return;
            }
            case 45: {
                this.u = new ce(63);
                this.f = 8;
                return;
            }
            case 46: {
                this.u = new ce(86);
                this.r = -1;
                this.f = 6;
                return;
            }
            case 48: {
                this.u = new ce(134);
                this.f = 8;
            }
        }
    }

    public cx(int n2, int n3, int n4, int n5, byte by2) {
        this.k = -1;
        this.d = n2;
        this.g = n3;
        this.h = n4;
        this.m = n5;
        switch (n2) {
            case 55: {
                byte[] byArray = new byte[9];
                byArray[3] = 1;
                byArray[4] = 1;
                byArray[5] = 1;
                byArray[6] = 2;
                byArray[7] = 2;
                byArray[8] = 2;
                this.B = byArray;
                n2 = fu.q.a(n3, n4);
                if (n2 == 2 || n2 == -1) {
                    return;
                }
                this.u = new ce(145);
                this.r = by2;
                return;
            }
            case 56: {
                this.u = new ce(152);
                this.r = by2;
                this.f = ak.c(20, 30);
                this.a(20);
                return;
            }
            case 58: {
                this.u = new ce(164);
                this.r = by2;
                this.f = ak.c(20, 30);
                this.a(20);
            }
        }
    }

    public cx(int n2, int n3, int n4, int n5) {
        this.k = -1;
        this.d = n2;
        this.g = n4;
        this.h = n5;
        this.u = new ce(n3);
        this.f = this.u.a();
    }

    public cx(int n2, int n3, int n4, long l2) {
        this.k = -1;
        this.d = n2;
        this.g = n3;
        this.h = n4;
        switch (n2) {
            case 47: {
                this.D = l2 + (long)this.E;
                this.u = new ce(86);
                this.r = -1;
                this.f = ak.c(74, 85);
                this.a(20);
                return;
            }
            case 49: {
                this.D = l2;
                this.F = new dr(51, n3, n4, 0, 0, 0, 0);
                this.r = -1;
                this.f = 6;
                return;
            }
            case 50: {
                this.D = l2;
                this.u = new ce(137);
                this.r = -1;
                this.f = 12;
            }
        }
    }

    public cx(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.d = n2;
        this.g = n3;
        this.h = n4;
        this.i = n5;
        this.j = n6;
        switch (n2) {
            case 31: {
                v0.u = new ce(7);
                this.v = new ce(2);
                this.f = 15;
                this.c = fa.c(this.i, this.j, this.g, this.h);
                this.z = ak.a(this.g - this.i, this.h - this.j);
                this.A = new eo(this.i * 1000, this.j * 1000);
                this.A.k = this.i * 1000;
                this.A.l = this.j * 1000;
                this.A.n = this.z;
                this.A.j = ak.a(ak.d(this.A.n % 360)) * this.c;
                this.A.i = ak.b(ak.d(this.A.n % 360)) * this.c;
                this.A.d = 0;
                return;
            }
            case 37: {
                this.u = new ce(7);
                this.v = new ce(2);
                this.f = 100;
                this.c = 40;
                this.z = 0;
                this.G = n7;
                this.H = 360 / n7;
                return;
            }
            case 41: {
                this.u = new ce(7);
                this.v = new ce(2);
                this.f = 18;
            }
        }
    }

    /*
     * Unable to fully structure code
     */
    public final void a(bx var1_1) {
        try {
            switch (this.d) {
                case 0: 
                case 2: 
                case 5: 
                case 11: 
                case 35: 
                case 36: 
                case 51: 
                case 54: 
                case 57: {
                    if (this.u != null) {
                        this.u.c(this.k / 2 % this.u.c, this.g, this.h, 0, 3, var1_1);
                        return;
                    }
                    break;
                }
                case 34: {
                    if (this.u != null) {
                        this.u.c(this.k / 3 % this.u.c, this.g, this.h, 0, 3, var1_1);
                        return;
                    }
                    break;
                }
                case 3: {
                    var2_2 = 0;
                    while (var2_2 < this.a.c()) {
                        var3_9 = (eo)this.a.a(var2_2);
                        if (this.u != null) {
                            this.u.c((var3_9.n + this.k) / 2 % this.u.c, var3_9.a, var3_9.b, 0, 3, var1_1);
                        }
                        ++var2_2;
                    }
                    return;
                }
                case 1: 
                case 4: 
                case 6: 
                case 7: 
                case 10: 
                case 12: 
                case 13: 
                case 44: 
                case 45: {
                    if (this.u != null) {
                        this.u.c(this.k % this.u.c, this.g, this.h, 0, 3, var1_1);
                        return;
                    }
                    break;
                }
                case 9: 
                case 27: 
                case 29: 
                case 30: {
                    var2_3 = 0;
                    while (var2_3 < this.a.c()) {
                        var3_10 = (eo)this.a.a(var2_3);
                        if (this.u != null) {
                            this.u.c(var3_10.p, var3_10.a, var3_10.b, 0, 3, var1_1);
                        }
                        ++var2_3;
                    }
                    return;
                }
                case 14: 
                case 15: 
                case 21: {
                    var2_4 = 0;
                    while (var2_4 < this.a.c()) {
                        var3_11 = (eo)this.a.a(var2_4);
                        if (this.k >= this.f / 3 << 1) ** GOTO lbl44
                        if (this.u == null) ** GOTO lbl52
                        v0 = this.u;
                        ** GOTO lbl-1000
lbl44:
                        // 1 sources

                        if (this.u != null) {
                            v0 = this.u;
                            ** if (var3_11.p != 0) goto lbl-1000
lbl-1000:
                            // 1 sources

                            {
                                v1 = 3;
                                ** GOTO lbl51
                            }
                        }
                        ** GOTO lbl52
lbl-1000:
                        // 2 sources

                        {
                            v1 = var3_11.p;
                        }
lbl51:
                        // 2 sources

                        v0.c(v1, var3_11.a, var3_11.b, 0, 3, var1_1);
lbl52:
                        // 3 sources

                        ++var2_4;
                    }
                    return;
                }
                case 33: {
                    var2_5 = 0;
                    while (var2_5 < this.a.c()) {
                        var3_12 = (eo)this.a.a(var2_5);
                        if (this.u != null) {
                            this.u.c((var3_12.p + var3_12.n / 2) % this.u.c, var3_12.a, var3_12.b, 0, 3, var1_1);
                        }
                        ++var2_5;
                    }
                    return;
                }
                case 26: {
                    if (this.k < 2) {
                        if (this.u != null) {
                            this.u.c(this.k, this.g, this.h, 0, 3, var1_1);
                            return;
                        }
                    } else if (this.k < this.f - 4) {
                        if (this.u != null) {
                            this.u.c(2, this.g, this.h, 0, 3, var1_1);
                            return;
                        }
                    } else if (this.k < this.f && this.u != null) {
                        this.u.c((this.f - 1 - this.k) / 2, this.g, this.h, 0, 3, var1_1);
                        return;
                    }
                    break;
                }
                case 19: {
                    if (this.u != null) {
                        this.u.c(this.l + this.k % this.u.c, this.g - this.u.a / 2, this.h - this.u.b / 2, 0, 0, var1_1);
                        return;
                    }
                    break;
                }
                case 24: {
                    var2_6 = 0;
                    if (this.k > this.f - 5) {
                        var2_6 = (this.k - (this.f - 4)) / 2;
                    }
                    if (var2_6 < 3 && this.u != null) {
                        this.u.c(var2_6, this.g, this.h, 0, 3, var1_1);
                        return;
                    }
                    break;
                }
                case 25: 
                case 28: 
                case 40: 
                case 46: {
                    if (this.k <= this.f) {
                        var3_13 = 0;
                        var3_13 = this.k > this.f - 5 ? (this.f - 1 - this.k) / 2 : 2;
                        if (this.u != null) {
                            this.u.c(var3_13, this.g, this.h, 0, 3, var1_1);
                            return;
                        }
                    }
                    break;
                }
                case 31: {
                    var3_14 = 0;
                    while (var3_14 < this.a.c()) {
                        var4_19 = (eo)this.a.a(var3_14);
                        if (this.v != null) {
                            this.v.c(var4_19.n / 2, var4_19.a, var4_19.b, 0, 3, var1_1);
                        }
                        ++var3_14;
                    }
                    if (this.c > 5 && this.u != null) {
                        this.u.c(this.A.d, (this.A.k + this.A.i) / 1000, (this.A.l + this.A.j) / 1000, 0, 3, var1_1);
                        return;
                    }
                    break;
                }
                case 32: {
                    if (this.v != null) {
                        this.v.c(0, this.g, this.h - (this.k - this.f / 2 << 1), 0, 3, var1_1);
                        return;
                    }
                    break;
                }
                case 37: 
                case 41: 
                case 42: {
                    var3_15 = 0;
                    while (var3_15 < this.a.c()) {
                        var4_20 = (eo)this.a.a(var3_15);
                        if (this.u != null) {
                            this.u.c(var4_20.n / 2 % this.u.c, var4_20.a / 1000, var4_20.b / 1000, 0, 3, var1_1);
                        }
                        ++var3_15;
                    }
                    var3_15 = 0;
                    while (var3_15 < this.b.c()) {
                        var4_20 = (eo)this.b.a(var3_15);
                        if (this.v != null) {
                            this.v.c(var4_20.n / 2, var4_20.a, var4_20.b, 0, 3, var1_1);
                        }
                        ++var3_15;
                    }
                    return;
                }
                case 38: {
                    if (this.k < 6) {
                        if (this.u != null) {
                            this.u.c(this.k, this.g, this.h, 0, 3, var1_1);
                        }
                        if (this.v != null) {
                            this.v.c(2 - this.k / 2, this.g, this.h, 0, 33, var1_1);
                            return;
                        }
                    } else if (this.w != null) {
                        this.w.c(this.k - 6, this.g, this.h - 20, 0, 3, var1_1);
                        return;
                    }
                    break;
                }
                case 43: {
                    if (this.u != null) {
                        this.u.c(this.k / 2 % this.u.c, this.g, this.h, 0, 3, var1_1);
                        return;
                    }
                    break;
                }
                case 47: {
                    if (this.D - dx.a() >= 0L) {
                        var3_16 = (this.D - dx.a()) / 1000L;
                        var2_7 = 0;
                        var2_7 = var3_16 >= 2L ? 2 : (var3_16 >= 1L ? 1 : 0);
                        if (this.u != null) {
                            this.u.c(var2_7, this.g, this.h, 0, 3, var1_1);
                            return;
                        }
                    }
                    break;
                }
                case 49: {
                    if (this.F != null) {
                        this.F.a(var1_1);
                        return;
                    }
                    break;
                }
                case 48: 
                case 50: {
                    if (this.u != null) {
                        this.u.c(this.k / 2 % this.u.c, this.g, this.h, 0, 3, var1_1);
                        return;
                    }
                    break;
                }
                case 58: {
                    if (this.k <= this.f) {
                        var3_17 = false;
                        if (this.u != null) {
                            this.u.c(0, this.g, this.h, this.C, 3, var1_1);
                            return;
                        }
                    }
                    break;
                }
                case 56: {
                    if (this.k <= this.f) {
                        var3_18 = 0;
                        var3_18 = this.k > this.f - 5 ? (this.f - 1 - this.k) / 2 : 2;
                        if (this.u != null) {
                            this.u.c(var3_18, this.g, this.h, this.C, 3, var1_1);
                            return;
                        }
                    }
                    break;
                }
                case 55: {
                    try {
                        if (this.u != null) {
                            this.u.c(this.B[this.k], this.g, this.h, this.C, 3, var1_1);
                            return;
                        }
                        break;
                    }
                    catch (Exception v2) {
                        "err mountdust f:" + this.B.length + "  " + this.k;
                        return;
                    }
                }
                default: {
                    return;
                }
            }
        }
        catch (Exception var2_8) {
            "/ " + this.d + var2_8.toString();
        }
    }

    public final void a() {
        ++this.k;
        ++this.q;
        switch (this.d) {
            case 0: 
            case 1: 
            case 2: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 10: 
            case 11: 
            case 12: 
            case 13: 
            case 19: 
            case 24: 
            case 25: 
            case 26: 
            case 28: 
            case 34: 
            case 35: 
            case 40: 
            case 44: 
            case 46: 
            case 51: 
            case 54: 
            case 57: {
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 58: {
                if (this.m == 2) {
                    this.C = 4;
                } else if (this.m == 3) {
                    this.C = 7;
                }
                if (this.m == 1) {
                    this.C = 0;
                }
                if (this.m == 0) {
                    this.C = 3;
                }
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 56: {
                if (this.m == 2) {
                    this.C = 4;
                } else if (this.m == 3) {
                    this.C = 7;
                }
                if (this.m == 1) {
                    this.C = 0;
                }
                if (this.m == 0) {
                    this.C = 3;
                }
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 3: {
                int n2 = 0;
                while (n2 < this.a.c()) {
                    eo eo2 = (eo)this.a.a(n2);
                    if (ak.f(3) == 0) {
                        eo2.a = this.g + ak.g(22);
                        eo2.b = this.h + ak.g(8);
                        eo2.n = ak.f(this.u.c);
                    }
                    ++n2;
                }
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 9: 
            case 14: 
            case 15: 
            case 29: {
                int n3 = 0;
                while (n3 < this.a.c()) {
                    eo eo3 = (eo)this.a.a(n3);
                    eo3.a();
                    ++eo3.j;
                    if (this.k == this.f && cn.d(eo3.a, eo3.b)) {
                        cn.a(19, eo3.a, eo3.b);
                    }
                    ++n3;
                }
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 21: {
                int n4 = 0;
                while (n4 < this.a.c()) {
                    eo eo4 = (eo)this.a.a(n4);
                    eo4.a();
                    if (eo4.j < 0) {
                        ++eo4.j;
                    } else {
                        eo4.j = 0;
                        eo4.i = 0;
                    }
                    ++n4;
                }
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 27: 
            case 30: {
                int n5 = 0;
                while (n5 < this.a.c()) {
                    eo eo5 = (eo)this.a.a(n5);
                    ++eo5.n;
                    if (eo5.n < eo5.o) {
                        eo5.a += eo5.i;
                        eo5.b += eo5.j;
                    }
                    ++eo5.j;
                    ++n5;
                }
                if (this.k <= this.f) break;
                this.b();
                return;
            }
            case 31: {
                int n6 = 0;
                while (n6 < this.a.c()) {
                    eo eo6 = (eo)this.a.a(n6);
                    ++eo6.n;
                    if (eo6.n / 2 >= 4) {
                        this.a.d(eo6);
                        --n6;
                    }
                    ++n6;
                }
                this.A.d = this.k / 2 % 2;
                if (this.k <= 4) break;
                if (this.c > 5) {
                    this.A.n += 14;
                    this.A.j = ak.a(ak.d(this.A.n % 360)) * this.c;
                    this.A.i = ak.b(ak.d(this.A.n % 360)) * this.c;
                    if (this.k % 2 == 0) {
                        --this.c;
                        this.A.n += 14;
                    }
                    eo eo7 = new eo();
                    new eo().a = (this.A.k + this.A.i) / 1000 + ak.b(-1, 2);
                    eo7.b = (this.A.l + this.A.j) / 1000 + ak.b(-1, 2);
                    this.a.a(eo7);
                    return;
                }
                if (this.a.c() != 0) break;
                this.b();
                return;
            }
            case 32: {
                if (this.k >= this.f) {
                    this.b();
                }
                if (this.k >= this.f / 2) break;
                int n7 = 0;
                while (n7 < this.a.c()) {
                    eo eo8 = (eo)this.a.a(n7);
                    if (ak.f(3) == 0) {
                        if (eo8.o == 1) {
                            eo8.o = 0;
                        } else {
                            eo8.o = 1;
                            eo8.p = ak.f(4);
                        }
                    }
                    ++n7;
                }
                return;
            }
            case 33: {
                int n8 = 0;
                while (n8 < this.a.c()) {
                    eo eo9 = (eo)this.a.a(n8);
                    eo9.a();
                    ++eo9.j;
                    ++n8;
                }
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 36: {
                if (this.k == 1) {
                    cn.a(14, this.g, this.h);
                }
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 37: {
                eo eo10;
                if (this.k % 3 == 0 && this.a.c() < this.G && this.k < 50) {
                    eo eo11 = new eo();
                    new eo().a = this.g * 1000;
                    eo11.b = this.h * 1000;
                    eo11.i = ak.b(ak.d(this.z)) << 2;
                    eo11.j = ak.a(ak.d(this.z)) << 2;
                    eo11.k = this.i * 1000;
                    eo11.l = this.j * 1000;
                    this.z += this.H;
                    this.a.a(eo11);
                    if (this.a.c() == this.G) {
                        this.k = 50;
                    }
                }
                if (this.k == 80) {
                    int n9 = 0;
                    while (n9 < this.a.c()) {
                        eo10 = (eo)this.a.a(n9);
                        ((eo)this.a.a(n9)).i = (eo10.k - eo10.a) / 8;
                        eo10.j = (eo10.l - eo10.b) / 8;
                        eo10.n = 100;
                        ++n9;
                    }
                }
                int n10 = 0;
                while (n10 < this.a.c()) {
                    eo10 = (eo)this.a.a(n10);
                    eo10.a();
                    if (eo10.n % 3 == 0) {
                        eo eo12 = new eo();
                        new eo().a = eo10.a / 1000 + ak.b(5, 12);
                        eo12.b = eo10.b / 1000 + ak.b(5, 12);
                        this.b.a(eo12);
                    }
                    if (eo10.n == 10) {
                        eo10.i = 0;
                        eo10.j = 0;
                    }
                    if (eo10.n > 108) {
                        this.a.d(eo10);
                        --n10;
                    }
                    ++n10;
                }
                n10 = 0;
                while (n10 < this.b.c()) {
                    eo10 = (eo)this.b.a(n10);
                    ++eo10.n;
                    if (eo10.n / 2 >= 4) {
                        this.b.d(eo10);
                        --n10;
                    }
                    ++n10;
                }
                if (this.k <= 80 || this.a.c() != 0) break;
                c.a(32, this.i, this.j - 11);
                c.a(33, this.i, this.j);
                c.a(34, this.i, this.j);
                this.b();
                return;
            }
            case 38: {
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 39: {
                if (ak.f(2) == 0) {
                    cn.a(83, this.g, this.h, 400, (short)-1, (byte)0);
                }
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 41: {
                eo eo13;
                if (this.k == 1) {
                    eo eo14 = new eo();
                    new eo().a = this.g * 1000;
                    eo14.b = this.h * 1000;
                    eo14.k = this.i * 1000;
                    eo14.l = this.j * 1000;
                    eo14.i = 0;
                    eo14.j = 0;
                    this.a.a(eo14);
                }
                int n11 = 0;
                while (n11 < this.a.c()) {
                    eo13 = (eo)this.a.a(n11);
                    eo13.a();
                    if (eo13.n == 4) {
                        eo13.i = (eo13.k - eo13.a) / 12;
                        eo13.j = (eo13.l - eo13.b) / 12;
                    }
                    if (eo13.n % 3 == 0) {
                        eo eo15 = new eo();
                        new eo().a = eo13.a / 1000 + ak.b(5, 12);
                        eo15.b = eo13.b / 1000 + ak.b(5, 12);
                        this.b.a(eo15);
                    }
                    if (eo13.n == 16) {
                        eo13.i = 0;
                        eo13.j = 0;
                        this.a.d(eo13);
                        --n11;
                    }
                    ++n11;
                }
                n11 = 0;
                while (n11 < this.b.c()) {
                    eo13 = (eo)this.b.a(n11);
                    ++eo13.n;
                    if (eo13.n / 2 >= 4) {
                        this.b.d(eo13);
                        --n11;
                    }
                    ++n11;
                }
                if (this.k < this.f || this.b.c() != 0 || this.a.c() != 0) break;
                this.b();
                return;
            }
            case 42: {
                eo eo16;
                int n12 = 0;
                while (n12 < this.a.c()) {
                    eo16 = (eo)this.a.a(n12);
                    eo16.a();
                    if (eo16.n % 3 == 0) {
                        eo eo17 = new eo();
                        new eo().a = eo16.a / 1000 + ak.b(5, 12);
                        eo17.b = eo16.b / 1000 + ak.b(5, 12);
                        this.b.a(eo17);
                    }
                    if (eo16.n == this.f) {
                        eo16.i = 0;
                        eo16.j = 0;
                        this.a.d(eo16);
                        --n12;
                    }
                    ++n12;
                }
                n12 = 0;
                while (n12 < this.b.c()) {
                    eo16 = (eo)this.b.a(n12);
                    ++eo16.n;
                    if (eo16.n / 2 >= 4) {
                        this.b.d(eo16);
                        --n12;
                    }
                    ++n12;
                }
                if (this.k < this.f || this.a.c() != 0 || this.b.c() != 0) break;
                this.b();
                return;
            }
            case 43: {
                if (this.k == 1) {
                    cn.a(14, this.g, this.h);
                }
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 45: {
                if (this.k == 1) {
                    cn.a(9, this.g, this.h + 20);
                    cn.a(46, this.g, this.h + 20);
                }
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 49: {
                if (this.F != null) {
                    this.F.a();
                }
                if (this.D - dx.a() >= 0L) break;
                this.b();
                cn.a(15, this.g, this.h);
                return;
            }
            case 47: 
            case 50: {
                if (this.D - dx.a() >= 0L) break;
                this.b();
                return;
            }
            case 48: {
                if (this.k < this.f) break;
                this.b();
                return;
            }
            case 55: {
                if (this.k < 0) {
                    this.k = 0;
                }
                if (this.m == 2) {
                    this.C = 0;
                } else if (this.m == 3) {
                    this.C = 2;
                }
                if (this.m == 1) {
                    this.C = 3;
                }
                if (this.m == 0) {
                    this.C = 0;
                }
                if (this.k <= this.B.length - 1) break;
                this.k = 0;
                this.b();
            }
        }
    }

    private void b() {
        this.y = true;
        this.x = true;
    }

    private void a(int n2) {
        if (fu.C) {
            this.f = ak.c(16, 25);
        }
    }
}

