/*
 * Decompiled with CFR 0.152.
 */
public class z
extends ae {
    public static final byte a = 0;
    public static final byte b = 1;
    public static final byte c = 2;
    public static final byte d = 3;
    public static final byte e = 4;
    public static final byte f = 5;
    public static final byte g = 6;
    public static final byte h = 7;
    public static final byte i = 9;
    public static final byte j = 10;
    public static final byte k = 11;
    public static final byte l = 12;
    public static final byte m = 13;
    public static final byte n = 14;
    public static final byte o = 15;
    public static final byte p = 19;
    public static final byte q = 21;
    public static final byte r = 24;
    public static final byte s = 25;
    public static final byte t = 26;
    public static final byte u = 27;
    public static final byte v = 28;
    public static final byte w = 29;
    public static final byte x = 30;
    public static final byte y = 31;
    public static final byte z = 32;
    public static final byte A = 33;
    public static final byte B = 34;
    public static final byte C = 35;
    public static final byte D = 36;
    public static final byte E = 37;
    public static final byte F = 38;
    public static final byte G = 39;
    public static final byte H = 40;
    public static final byte I = 41;
    public static final byte J = 42;
    public static final byte K = 43;
    public static final byte L = 44;
    public static final byte M = 45;
    public static final byte N = 46;
    public static final byte O = 47;
    public static final byte P = 48;
    public static final byte Q = 49;
    public static final byte R = 50;
    public static final byte S = 51;
    public static final byte T = 52;
    public static final byte U = 53;
    public static final byte V = 54;
    public static final byte W = 55;
    public static final byte X = 56;
    public static final byte Y = 57;
    public static final byte Z = 58;
    t aa = new t("EffectEnd VecEffEnd");
    t ab = new t("EffectEnd VecSubEffEnd");
    int ac;
    int ad;
    int ae;
    int af;
    fn ag;
    public byte[] ah;
    int ai = 0;
    public long aj;
    public int ak = 2000;
    public x al;
    byte am;
    int an = 0;
    int ao;

    public z(int n2, int n3, int n4) {
        this.da = -1;
        this.cS = n2;
        this.cW = n3;
        this.cX = n4;
        switch (n2) {
            case 0: {
                this.do = new fd(53);
                this.cV = 6;
                break;
            }
            case 51: {
                this.do = new fd(140);
                this.cV = 6;
                break;
            }
            case 1: {
                this.do = new fd(29);
                this.cV = 3;
                break;
            }
            case 2: {
                this.do = new fd(18);
                this.cV = 4;
                break;
            }
            case 3: {
                this.do = new fd(27);
                this.cV = 15;
                for (int i2 = 0; i2 < 7; ++i2) {
                    fn fn2 = new fn();
                    fn2.c = n3 + ez.h(22);
                    fn2.d = n4 + ez.h(8);
                    fn2.o = ez.g(this.do.c);
                    this.aa.a(fn2);
                }
                break;
            }
            case 4: {
                this.do = new fd(4);
                this.cV = 5;
                break;
            }
            case 5: {
                this.do = new fd(51);
                this.cV = 6;
                break;
            }
            case 6: {
                this.do = new fd(52);
                this.cV = 4;
                break;
            }
            case 7: {
                this.do = new fd(54);
                this.cV = 4;
                break;
            }
            case 9: {
                if (eq.J) {
                    this.a();
                    return;
                }
                this.do = new fd(56);
                this.cV = ez.d(11, 15);
                int n5 = ez.d(3, 7);
                for (int i3 = 0; i3 < n5; ++i3) {
                    fn fn3 = new fn();
                    fn3.c = n3 + ez.h(5);
                    fn3.d = n4 + ez.h(7);
                    fn3.r = ez.g(this.do.c);
                    fn3.o = ez.g(2);
                    fn3.l = -ez.d(6, 9);
                    fn3.k = ez.d(1, 4);
                    if (i3 % 2 == 0) {
                        fn3.k = -fn3.k;
                    }
                    this.aa.a(fn3);
                }
                break;
            }
            case 10: {
                this.do = new fd(58);
                this.cV = 4;
                break;
            }
            case 11: {
                this.do = new fd(42);
                this.cV = 9;
                break;
            }
            case 12: {
                this.do = new fd(60);
                this.cV = 4;
                break;
            }
            case 13: {
                this.do = new fd(9);
                this.cV = 4;
                break;
            }
            case 14: 
            case 15: {
                if (eq.J) {
                    this.a();
                    return;
                }
                int n6 = 0;
                if (n2 == 14) {
                    this.do = new fd(1);
                    n6 = ez.d(7, 12);
                } else {
                    this.do = new fd(5);
                    n6 = ez.d(7, 12);
                }
                this.cV = 12;
                for (int i4 = 0; i4 < n6; ++i4) {
                    fn fn4 = new fn();
                    fn4.c = n3 + ez.h(4);
                    fn4.d = n4 + ez.h(5);
                    fn4.r = ez.g(this.do.c);
                    fn4.l = -ez.d(5, 9);
                    fn4.k = ez.d(0, 3);
                    if (i4 % 2 == 0) {
                        fn4.k = -fn4.k;
                    }
                    this.aa.a(fn4);
                }
                break;
            }
            case 26: {
                this.dj = -1;
                int n7 = ez.g(2);
                this.do = n7 == 0 ? new fd(90) : new fd(13);
                this.cV = ez.d(74, 85);
                this.a(20);
                break;
            }
            case 19: {
                if (eq.J) {
                    this.a();
                    return;
                }
                this.do = new fd(28);
                this.db = ez.g(2) == 0 ? 0 : 2;
                this.cV = 2;
                break;
            }
            case 21: 
            case 33: {
                int n8;
                if (this.cS == 33) {
                    this.do = new fd(2);
                    n8 = 30;
                    this.cV = 30;
                } else {
                    this.do = new fd(66);
                    n8 = 40;
                    this.cV = 12;
                }
                for (int i5 = 0; i5 < n8; ++i5) {
                    fn fn5 = new fn();
                    fn5.c = n3 + ez.h(10);
                    fn5.d = n4 - ez.h(8);
                    fn5.r = ez.g(this.do.c);
                    fn5.l = -ez.d(3, 11);
                    fn5.k = this.cS == 33 ? ez.d(0, 4) : ez.d(0, 3);
                    if (i5 % 2 == 0) {
                        fn5.k = -fn5.k;
                    }
                    this.aa.a(fn5);
                }
                break;
            }
            case 24: {
                this.do = new fd(12);
                this.cV = ez.d(18, 23);
                this.dj = -1;
                break;
            }
            case 25: 
            case 28: 
            case 40: {
                if (this.cS == 25) {
                    this.do = new fd(86);
                } else if (this.cS == 28) {
                    this.do = new fd(96);
                } else if (this.cS == 40) {
                    int n9 = eq.u.a(n3, n4);
                    if (n9 == 2 || n9 == -1) {
                        return;
                    }
                    this.do = new fd(19);
                }
                this.dj = -1;
                this.cV = ez.d(74, 85);
                this.a(20);
                break;
            }
            case 27: 
            case 30: {
                this.cV = 20;
                this.dj = -1;
                if (this.cS == 27) {
                    this.do = new fd(92);
                } else if (this.cS == 30) {
                    this.do = new fd(115);
                }
                int n10 = 0;
                while (n10 < 3) {
                    fn fn6 = new fn();
                    fn6.c = n3 + ez.h(3);
                    fn6.d = n4 + ez.h(3);
                    fn6.k = ez.g(2) == 0 ? (n10 % 2 == 0 ? ez.g(3) : -ez.g(3)) : ez.h(3);
                    fn6.l = -5;
                    fn6.q = ez.d(6, 12);
                    fn6.r = n10++;
                    this.aa.a(fn6);
                }
                break;
            }
            case 29: {
                this.do = new fd(105);
                this.cV = ez.d(11, 15);
                int n11 = ez.d(3, 6);
                for (int i6 = 0; i6 < n11; ++i6) {
                    fn fn7 = new fn();
                    fn7.c = n3 + ez.h(5);
                    fn7.d = n4 + ez.h(7);
                    fn7.r = ez.g(this.do.c);
                    fn7.o = ez.g(2);
                    fn7.l = -ez.d(6, 9);
                    fn7.k = ez.d(1, 4);
                    if (i6 % 2 == 0) {
                        fn7.k = -fn7.k;
                    }
                    this.aa.a(fn7);
                }
                break;
            }
            case 32: {
                this.c();
                break;
            }
            case 34: {
                this.do = new fd(14);
                this.cV = 18;
                break;
            }
            case 54: {
                this.do = new fd(144);
                this.cV = 10;
                break;
            }
            case 35: {
                this.do = new fd(122);
                this.cV = 6;
                break;
            }
            case 36: {
                this.do = new fd(4);
                this.cV = 10;
                break;
            }
            case 38: {
                this.do = new fd(65);
                this.dp = new fd(122);
                this.dq = new fd(14);
                this.cV = 12;
                break;
            }
            case 39: {
                this.cV = 55;
                break;
            }
            case 42: {
                this.do = new fd(7);
                this.dp = new fd(2);
                this.cV = 20;
                this.af = 0;
                for (int i7 = 0; i7 < 8; ++i7) {
                    int n12 = ez.d(4, 6);
                    fn fn8 = new fn();
                    fn8.c = n3 * 1000;
                    fn8.d = n4 * 1000;
                    fn8.k = ez.b(ez.e(this.af)) * n12;
                    fn8.l = ez.a(ez.e(this.af)) * n12;
                    this.af += 45;
                    this.aa.a(fn8);
                }
                break;
            }
            case 43: {
                this.do = new fd(124);
                this.cV = 10;
                break;
            }
            case 44: {
                this.do = new fd(70);
                this.cV = 4;
                break;
            }
            case 45: {
                this.do = new fd(63);
                this.cV = 8;
                break;
            }
            case 46: {
                this.do = new fd(86);
                this.dj = -1;
                this.cV = 6;
                break;
            }
            case 48: {
                this.do = new fd(134);
                this.cV = 8;
            }
        }
    }

    public z(int n2, int n3, int n4, int n5, byte by2) {
        this.da = -1;
        this.cS = n2;
        this.cW = n3;
        this.cX = n4;
        this.dd = n5;
        switch (n2) {
            case 55: {
                this.ah = new byte[]{0, 0, 0, 1, 1, 1, 2, 2, 2};
                int n6 = eq.u.a(n3, n4);
                if (n6 == 2 || n6 == -1) {
                    return;
                }
                this.do = new fd(145);
                this.dj = by2;
                break;
            }
            case 56: {
                this.do = new fd(152);
                this.dj = by2;
                this.cV = ez.d(20, 30);
                this.a(20);
                break;
            }
            case 58: {
                this.do = new fd(164);
                this.dj = by2;
                this.cV = ez.d(20, 30);
                this.a(20);
            }
        }
    }

    public z(int n2, int n3, int n4, int n5) {
        this.da = -1;
        this.cS = n2;
        this.cW = n4;
        this.cX = n5;
        this.do = new fd(n3);
        this.cV = this.do.b();
    }

    public z(int n2, int n3, int n4, long l2) {
        this.da = -1;
        this.cS = n2;
        this.cW = n3;
        this.cX = n4;
        switch (n2) {
            case 47: {
                this.aj = l2 + (long)this.ak;
                this.do = new fd(86);
                this.dj = -1;
                this.cV = ez.d(74, 85);
                this.a(20);
                break;
            }
            case 49: {
                this.aj = l2;
                this.al = new x(51, n3, n4, 0, 0, 0, 0);
                this.dj = -1;
                this.cV = 6;
                break;
            }
            case 50: {
                this.aj = l2;
                this.do = new fd(137);
                this.dj = -1;
                this.cV = 12;
            }
        }
    }

    public z(int n2, int n3, int n4, byte by2) {
        this.da = -1;
        this.cS = n2;
        this.am = by2;
        this.cW = n3;
        this.cX = n4;
    }

    public z(int n2, int n3, int n4, int n5, int n6, int n7) {
        this.cS = n2;
        this.cW = n3;
        this.cX = n4;
        this.cY = n5;
        this.cZ = n6;
        switch (n2) {
            case 31: {
                this.b();
                break;
            }
            case 37: {
                this.do = new fd(7);
                this.dp = new fd(2);
                this.cV = 100;
                this.ae = 40;
                this.af = 0;
                this.an = n7;
                this.ao = 360 / n7;
                break;
            }
            case 41: {
                this.do = new fd(7);
                this.dp = new fd(2);
                this.cV = 18;
            }
        }
    }

    public void a(n n2) {
        try {
            switch (this.cS) {
                case 0: 
                case 2: 
                case 5: 
                case 11: 
                case 35: 
                case 36: 
                case 51: 
                case 54: 
                case 57: {
                    if (this.do == null) break;
                    this.do.c(this.da / 2 % this.do.c, this.cW, this.cX, 0, 3, n2);
                    break;
                }
                case 34: {
                    if (this.do == null) break;
                    this.do.c(this.da / 3 % this.do.c, this.cW, this.cX, 0, 3, n2);
                    break;
                }
                case 3: {
                    for (int i2 = 0; i2 < this.aa.a(); ++i2) {
                        fn fn2 = (fn)this.aa.a(i2);
                        if (this.do == null) continue;
                        this.do.c((fn2.p + this.da) / 2 % this.do.c, fn2.c, fn2.d, 0, 3, n2);
                    }
                    break;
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
                    if (this.do == null) break;
                    this.do.c(this.da % this.do.c, this.cW, this.cX, 0, 3, n2);
                    break;
                }
                case 9: 
                case 27: 
                case 29: 
                case 30: {
                    for (int i3 = 0; i3 < this.aa.a(); ++i3) {
                        fn fn3 = (fn)this.aa.a(i3);
                        if (this.do == null) continue;
                        this.do.c(fn3.r, fn3.c, fn3.d, 0, 3, n2);
                    }
                    break;
                }
                case 14: 
                case 15: 
                case 21: {
                    for (int i4 = 0; i4 < this.aa.a(); ++i4) {
                        fn fn4 = (fn)this.aa.a(i4);
                        if (this.da < this.cV / 3 * 2) {
                            if (this.do == null) continue;
                            this.do.c(fn4.r, fn4.c, fn4.d, 0, 3, n2);
                            continue;
                        }
                        if (this.do == null) continue;
                        this.do.c(fn4.r == 0 ? 3 : fn4.r, fn4.c, fn4.d, 0, 3, n2);
                    }
                    break;
                }
                case 33: {
                    for (int i5 = 0; i5 < this.aa.a(); ++i5) {
                        fn fn5 = (fn)this.aa.a(i5);
                        if (this.do == null) continue;
                        this.do.c((fn5.r + fn5.p / 2) % this.do.c, fn5.c, fn5.d, 0, 3, n2);
                    }
                    break;
                }
                case 26: {
                    if (this.da < 2) {
                        if (this.do == null) break;
                        this.do.c(this.da, this.cW, this.cX, 0, 3, n2);
                        break;
                    }
                    if (this.da < this.cV - 4) {
                        if (this.do == null) break;
                        this.do.c(2, this.cW, this.cX, 0, 3, n2);
                        break;
                    }
                    if (this.da >= this.cV || this.do == null) break;
                    this.do.c((this.cV - 1 - this.da) / 2, this.cW, this.cX, 0, 3, n2);
                    break;
                }
                case 19: {
                    if (this.do == null) break;
                    this.do.c(this.db + this.da % this.do.c, this.cW - this.do.a / 2, this.cX - this.do.b / 2, 0, 0, n2);
                    break;
                }
                case 24: {
                    int n3 = 0;
                    if (this.da > this.cV - 5) {
                        n3 = (this.da - (this.cV - 4)) / 2;
                    }
                    if (n3 >= 3 || this.do == null) break;
                    this.do.c(n3, this.cW, this.cX, 0, 3, n2);
                    break;
                }
                case 25: 
                case 28: 
                case 40: 
                case 46: {
                    if (this.da > this.cV) break;
                    int n4 = 0;
                    if (this.da < 2) {
                        n4 = this.da;
                    }
                    n4 = this.da > this.cV - 5 ? (this.cV - 1 - this.da) / 2 : 2;
                    if (this.do != null) {
                        this.do.c(n4, this.cW, this.cX, 0, 3, n2);
                    }
                    break;
                }
                case 31: {
                    for (int i6 = 0; i6 < this.aa.a(); ++i6) {
                        fn fn6 = (fn)this.aa.a(i6);
                        if (this.dp == null) continue;
                        this.dp.c(fn6.p / 2, fn6.c, fn6.d, 0, 3, n2);
                    }
                    if (this.ae <= 5 || this.do == null) break;
                    this.do.c(this.ag.f, (this.ag.m + this.ag.k) / 1000, (this.ag.n + this.ag.l) / 1000, 0, 3, n2);
                    break;
                }
                case 32: {
                    if (this.dp == null) break;
                    this.dp.c(0, this.cW, this.cX - (this.da - this.cV / 2) * 2, 0, 3, n2);
                    break;
                }
                case 37: 
                case 41: 
                case 42: {
                    fn fn7;
                    int n5;
                    for (n5 = 0; n5 < this.aa.a(); ++n5) {
                        fn7 = (fn)this.aa.a(n5);
                        if (this.do == null) continue;
                        this.do.c(fn7.p / 2 % this.do.c, fn7.c / 1000, fn7.d / 1000, 0, 3, n2);
                    }
                    for (n5 = 0; n5 < this.ab.a(); ++n5) {
                        fn7 = (fn)this.ab.a(n5);
                        if (this.dp == null) continue;
                        this.dp.c(fn7.p / 2, fn7.c, fn7.d, 0, 3, n2);
                    }
                    break;
                }
                case 38: {
                    if (this.da < 6) {
                        if (this.do != null) {
                            this.do.c(this.da, this.cW, this.cX, 0, 3, n2);
                        }
                        if (this.dp == null) break;
                        this.dp.c(2 - this.da / 2, this.cW, this.cX, 0, 33, n2);
                        break;
                    }
                    if (this.dq == null) break;
                    this.dq.c(this.da - 6, this.cW, this.cX - 20, 0, 3, n2);
                    break;
                }
                case 43: {
                    if (this.do == null) break;
                    this.do.c(this.da / 2 % this.do.c, this.cW, this.cX, 0, 3, n2);
                    break;
                }
                case 47: {
                    if (this.aj - s.a() < 0L) break;
                    long l2 = (this.aj - s.a()) / 1000L;
                    int n6 = 0;
                    n6 = l2 >= 2L ? 2 : (l2 >= 1L ? 1 : 0);
                    if (this.do != null) {
                        this.do.c(n6, this.cW, this.cX, 0, 3, n2);
                    }
                    break;
                }
                case 49: {
                    if (this.al == null) break;
                    this.al.b(n2);
                    break;
                }
                case 48: 
                case 50: {
                    if (this.do == null) break;
                    this.do.c(this.da / 2 % this.do.c, this.cW, this.cX, 0, 3, n2);
                    break;
                }
                case 58: {
                    if (this.da > this.cV) break;
                    int n7 = 0;
                    if (this.da < 2) {
                        n7 = this.da;
                    }
                    n7 = this.da > this.cV - 5 ? (this.cV - 1 - this.da) / 2 : 2;
                    if (this.do != null) {
                        this.do.c(0, this.cW, this.cX, this.ai, 3, n2);
                    }
                    break;
                }
                case 56: {
                    if (this.da > this.cV) break;
                    int n8 = 0;
                    if (this.da < 2) {
                        n8 = this.da;
                    }
                    n8 = this.da > this.cV - 5 ? (this.cV - 1 - this.da) / 2 : 2;
                    if (this.do != null) {
                        this.do.c(n8, this.cW, this.cX, this.ai, 3, n2);
                    }
                    break;
                }
                case 55: {
                    try {
                        if (this.do != null) {
                            this.do.c(this.ah[this.da], this.cW, this.cX, this.ai, 3, n2);
                        }
                    }
                    catch (Exception exception) {
                        s.b("err mountdust f:" + this.ah.length + "  " + this.da);
                    }
                    break;
                }
            }
        }
        catch (Exception exception) {
            s.b("/ " + this.cS + exception.toString());
        }
    }

    public void d() {
        ++this.da;
        ++this.di;
        switch (this.cS) {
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
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 58: {
                if (this.dd == 2) {
                    this.ai = 4;
                } else if (this.dd == 3) {
                    this.ai = 7;
                }
                if (this.dd == 1) {
                    this.ai = 0;
                }
                if (this.dd == 0) {
                    this.ai = 3;
                }
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 56: {
                if (this.dd == 2) {
                    this.ai = 4;
                } else if (this.dd == 3) {
                    this.ai = 7;
                }
                if (this.dd == 1) {
                    this.ai = 0;
                }
                if (this.dd == 0) {
                    this.ai = 3;
                }
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 3: {
                for (int i2 = 0; i2 < this.aa.a(); ++i2) {
                    fn fn2 = (fn)this.aa.a(i2);
                    if (ez.g(3) != 0) continue;
                    fn2.c = this.cW + ez.h(22);
                    fn2.d = this.cX + ez.h(8);
                    fn2.p = ez.g(this.do.c);
                }
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 9: 
            case 14: 
            case 15: 
            case 29: {
                for (int i3 = 0; i3 < this.aa.a(); ++i3) {
                    fn fn3 = (fn)this.aa.a(i3);
                    fn3.a();
                    ++fn3.l;
                    if (this.da != this.cV || !cx.d(fn3.c, fn3.d)) continue;
                    cx.a(19, fn3.c, fn3.d);
                }
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 21: {
                for (int i4 = 0; i4 < this.aa.a(); ++i4) {
                    fn fn4 = (fn)this.aa.a(i4);
                    fn4.a();
                    if (fn4.l < 0) {
                        ++fn4.l;
                        continue;
                    }
                    fn4.l = 0;
                    fn4.k = 0;
                }
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 27: 
            case 30: {
                for (int i5 = 0; i5 < this.aa.a(); ++i5) {
                    fn fn5 = (fn)this.aa.a(i5);
                    ++fn5.p;
                    if (fn5.p < fn5.q) {
                        fn5.c += fn5.k;
                        fn5.d += fn5.l;
                    }
                    ++fn5.l;
                }
                if (this.da <= this.cV) break;
                this.a();
                break;
            }
            case 31: {
                for (int i6 = 0; i6 < this.aa.a(); ++i6) {
                    fn fn6 = (fn)this.aa.a(i6);
                    ++fn6.p;
                    if (fn6.p / 2 < 4) continue;
                    this.aa.d(fn6);
                    --i6;
                }
                this.ag.f = this.da / 2 % 2;
                if (this.da <= 4) break;
                if (this.ae > 5) {
                    this.ag.p += 14;
                    this.ag.l = ez.a(ez.e(this.ag.p % 360)) * this.ae;
                    this.ag.k = ez.b(ez.e(this.ag.p % 360)) * this.ae;
                    if (this.da % 2 == 0) {
                        --this.ae;
                        this.ag.p += 14;
                    }
                    fn fn7 = new fn();
                    fn7.c = (this.ag.m + this.ag.k) / 1000 + ez.c(-1, 2);
                    fn7.d = (this.ag.n + this.ag.l) / 1000 + ez.c(-1, 2);
                    this.aa.a(fn7);
                    break;
                }
                if (this.aa.a() != 0) break;
                this.a();
                break;
            }
            case 32: {
                if (this.da >= this.cV) {
                    this.a();
                }
                if (this.da >= this.cV / 2) break;
                for (int i7 = 0; i7 < this.aa.a(); ++i7) {
                    fn fn8 = (fn)this.aa.a(i7);
                    if (ez.g(3) != 0) continue;
                    if (fn8.q == 1) {
                        fn8.q = 0;
                        continue;
                    }
                    fn8.q = 1;
                    fn8.r = ez.g(4);
                }
                break;
            }
            case 33: {
                for (int i8 = 0; i8 < this.aa.a(); ++i8) {
                    fn fn9 = (fn)this.aa.a(i8);
                    fn9.a();
                    ++fn9.l;
                }
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 36: {
                if (this.da == 1) {
                    cx.a(14, this.cW, this.cX);
                }
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 37: {
                int n2;
                fn fn10;
                if (this.da % 3 == 0 && this.aa.a() < this.an && this.da < 50) {
                    fn fn11 = new fn();
                    fn11.c = this.cW * 1000;
                    fn11.d = this.cX * 1000;
                    fn11.k = ez.b(ez.e(this.af)) * 4;
                    fn11.l = ez.a(ez.e(this.af)) * 4;
                    fn11.m = this.cY * 1000;
                    fn11.n = this.cZ * 1000;
                    this.af += this.ao;
                    this.aa.a(fn11);
                    if (this.aa.a() == this.an) {
                        this.da = 50;
                    }
                }
                if (this.da == 80) {
                    for (int i9 = 0; i9 < this.aa.a(); ++i9) {
                        fn10 = (fn)this.aa.a(i9);
                        fn10.k = (fn10.m - fn10.c) / 8;
                        fn10.l = (fn10.n - fn10.d) / 8;
                        fn10.p = 100;
                    }
                }
                for (n2 = 0; n2 < this.aa.a(); ++n2) {
                    fn10 = (fn)this.aa.a(n2);
                    fn10.a();
                    if (fn10.p % 3 == 0) {
                        fn fn12 = new fn();
                        fn12.c = fn10.c / 1000 + ez.c(5, 12);
                        fn12.d = fn10.d / 1000 + ez.c(5, 12);
                        this.ab.a(fn12);
                    }
                    if (fn10.p == 10) {
                        fn10.k = 0;
                        fn10.l = 0;
                    }
                    if (fn10.p <= 108) continue;
                    this.aa.d(fn10);
                    --n2;
                }
                for (n2 = 0; n2 < this.ab.a(); ++n2) {
                    fn10 = (fn)this.ab.a(n2);
                    ++fn10.p;
                    if (fn10.p / 2 < 4) continue;
                    this.ab.d(fn10);
                    --n2;
                }
                if (this.da <= 80 || this.aa.a() != 0) break;
                ek.a(32, this.cY, this.cZ - 11);
                ek.a(33, this.cY, this.cZ);
                ek.a(34, this.cY, this.cZ);
                this.a();
                break;
            }
            case 38: {
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 39: {
                if (ez.g(2) == 0) {
                    cx.a(83, this.cW, this.cX, 400, (short)-1, (byte)0);
                }
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 41: {
                fn fn13;
                int n3;
                if (this.da == 1) {
                    fn fn14 = new fn();
                    fn14.c = this.cW * 1000;
                    fn14.d = this.cX * 1000;
                    fn14.m = this.cY * 1000;
                    fn14.n = this.cZ * 1000;
                    fn14.k = 0;
                    fn14.l = 0;
                    this.aa.a(fn14);
                }
                for (n3 = 0; n3 < this.aa.a(); ++n3) {
                    fn13 = (fn)this.aa.a(n3);
                    fn13.a();
                    if (fn13.p == 4) {
                        fn13.k = (fn13.m - fn13.c) / 12;
                        fn13.l = (fn13.n - fn13.d) / 12;
                    }
                    if (fn13.p % 3 == 0) {
                        fn fn15 = new fn();
                        fn15.c = fn13.c / 1000 + ez.c(5, 12);
                        fn15.d = fn13.d / 1000 + ez.c(5, 12);
                        this.ab.a(fn15);
                    }
                    if (fn13.p != 16) continue;
                    fn13.k = 0;
                    fn13.l = 0;
                    this.aa.d(fn13);
                    --n3;
                }
                for (n3 = 0; n3 < this.ab.a(); ++n3) {
                    fn13 = (fn)this.ab.a(n3);
                    ++fn13.p;
                    if (fn13.p / 2 < 4) continue;
                    this.ab.d(fn13);
                    --n3;
                }
                if (this.da < this.cV || this.ab.a() != 0 || this.aa.a() != 0) break;
                this.a();
                break;
            }
            case 42: {
                fn fn16;
                int n4;
                for (n4 = 0; n4 < this.aa.a(); ++n4) {
                    fn16 = (fn)this.aa.a(n4);
                    fn16.a();
                    if (fn16.p % 3 == 0) {
                        fn fn17 = new fn();
                        fn17.c = fn16.c / 1000 + ez.c(5, 12);
                        fn17.d = fn16.d / 1000 + ez.c(5, 12);
                        this.ab.a(fn17);
                    }
                    if (fn16.p != this.cV) continue;
                    fn16.k = 0;
                    fn16.l = 0;
                    this.aa.d(fn16);
                    --n4;
                }
                for (n4 = 0; n4 < this.ab.a(); ++n4) {
                    fn16 = (fn)this.ab.a(n4);
                    ++fn16.p;
                    if (fn16.p / 2 < 4) continue;
                    this.ab.d(fn16);
                    --n4;
                }
                if (this.da < this.cV || this.aa.a() != 0 || this.ab.a() != 0) break;
                this.a();
                break;
            }
            case 43: {
                if (this.da == 1) {
                    cx.a(14, this.cW, this.cX);
                }
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 45: {
                if (this.da == 1) {
                    cx.a(9, this.cW, this.cX + 20);
                    cx.a(46, this.cW, this.cX + 20);
                }
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 49: {
                if (this.al != null) {
                    this.al.d();
                }
                if (this.aj - s.a() >= 0L) break;
                this.a();
                cx.a(15, this.cW, this.cX);
                break;
            }
            case 47: 
            case 50: {
                if (this.aj - s.a() >= 0L) break;
                this.a();
                break;
            }
            case 48: {
                if (this.da < this.cV) break;
                this.a();
                break;
            }
            case 55: {
                if (this.da < 0) {
                    this.da = 0;
                }
                if (this.dd == 2) {
                    this.ai = 0;
                } else if (this.dd == 3) {
                    this.ai = 2;
                }
                if (this.dd == 1) {
                    this.ai = 3;
                }
                if (this.dd == 0) {
                    this.ai = 0;
                }
                if (this.da <= this.ah.length - 1) break;
                this.da = 0;
                this.a();
            }
        }
    }

    public void a() {
        this.dt = true;
        this.ds = true;
    }

    private void b() {
        this.do = new fd(7);
        this.dp = new fd(2);
        this.ac = this.cW * 1000;
        this.ad = this.cX * 1000;
        this.cV = 15;
        this.ae = bi.c(this.cY, this.cZ, this.cW, this.cX);
        this.af = ez.a(this.cW - this.cY, this.cX - this.cZ);
        this.ag = new fn(this.cY * 1000, this.cZ * 1000);
        this.ag.m = this.cY * 1000;
        this.ag.n = this.cZ * 1000;
        this.ag.p = this.af;
        this.ag.l = ez.a(ez.e(this.ag.p % 360)) * this.ae;
        this.ag.k = ez.b(ez.e(this.ag.p % 360)) * this.ae;
        this.ag.f = 0;
    }

    private void c() {
        this.dp = new fd(67);
        this.cV = 23;
    }

    public void a(int n2) {
        if (eq.J) {
            this.cV = ez.d(n2 - 4, n2 + 5);
        }
    }
}

