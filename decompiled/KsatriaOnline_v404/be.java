/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public class be
extends ey {
    public int a = -1;
    public int b = -5;
    public int c = -2;
    public int d = 0;
    public int e = 0;
    en f = new en(fq.af, 0, this);
    en g = new en(fq.hf, 0, this);
    public static final byte h = 0;
    public static final byte i = 1;
    public static final byte j = 0;
    public static final byte k = 1;
    public static final byte l = -1;
    public static final byte m = 0;
    public static final byte n = 1;
    public static final byte o = 2;
    public static final byte p = 3;
    public static final byte q = 4;
    public static final byte r = 5;
    public static final byte s = 6;
    public static final byte t = 7;
    public static final byte u = 8;
    public fn v;
    public fd w;
    String[] x;
    public static int[] y = new int[]{-13427660, -16788};
    boolean z;

    public void a() {
        this.f.a = fq.af;
        this.g.a = fq.hf;
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                ++this.b;
                this.e();
                break;
            }
            case 1: {
                eq.m();
                this.v = null;
                this.a = -1;
                this.b = 0;
                this.e();
                this.b();
            }
        }
    }

    public void a(byte[] byArray) {
        if (byArray == null) {
            this.a = 0;
            this.b = -5;
        }
    }

    public void b(byte[] byArray) {
        this.v = null;
        if (byArray == null) {
            this.a = 0;
            this.b = -5;
            return;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
        try {
            this.a = dataInputStream.readByte();
            this.b = dataInputStream.readByte();
        }
        catch (Exception exception) {
            this.a = -1;
            this.b = 0;
        }
        if (eq.b != eq.f) {
            this.e();
        }
    }

    public void b() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(this.a);
            dataOutputStream.writeByte(this.b);
            ez.a((byte)1, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void a(byte by2, byte by3) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(by2);
            dataOutputStream.writeByte(by3);
            ez.a((byte)1, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(0);
            ez.a((byte)2, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void d() {
        ++this.a;
        this.b = 0;
    }

    public void e() {
        if (eq.u.m != 0) {
            return;
        }
        if (cx.aa) {
            return;
        }
        this.f.a = fq.af;
        this.c = -2;
        if (this.f()) {
            this.b();
        }
        if (!eq.L && !a.a) {
            if (this.a == 0 && this.b == 1) {
                this.a = 0;
                this.b = 2;
                this.b();
            }
            if (this.a == 1 && this.b == 8) {
                this.a = 1;
                this.b = 9;
                this.b();
            }
            if (this.a == 2 && this.b == 6) {
                this.a = 2;
                this.b = 7;
                this.b();
            }
            if (this.a == 2 && this.b == 11) {
                this.a = 4;
                this.b = 9;
                this.b();
            }
            if (this.a == 7 && this.b == 1) {
                this.a = 8;
                this.b = 0;
                this.b();
            }
            if (this.a == 6 && this.b == 1) {
                this.a = 6;
                this.b = 2;
                this.b();
            }
        }
        String[][] stringArray = fq.hP;
        if (eq.I) {
            block0 : switch (this.a) {
                case 0: {
                    if (this.b == 2) {
                        eq.m();
                        if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                            dy dy2 = new dy();
                            dy2.a(fq.hQ[this.a][this.b], this.f, dg.p - 45, dg.q - dg.x - 5, 2, false, 90);
                            eq.x = dy2;
                        }
                        return;
                    }
                    if (this.b != 3) break;
                    stringArray = fq.hQ;
                    break;
                }
                case 1: {
                    if (this.b == 0) {
                        eq.m();
                        if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                            dy dy3 = new dy();
                            dy3.a(fq.hQ[this.a][this.b], this.f, dg.al - 40, dg.am - 40, 2, false, 80);
                            eq.x = dy3;
                        }
                        return;
                    }
                    if (this.b == 8) {
                        eq.m();
                        if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                            dy dy4 = new dy();
                            dy4.a(fq.hQ[this.a][this.b], this.f, dg.ab[0][0], dg.ab[0][1] + 22, 3, false, 90);
                            eq.x = dy4;
                        }
                        return;
                    }
                    if (this.b != 9) break;
                    eq.m();
                    if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                        this.v = new fn();
                        this.v.c = dg.ab[0][0];
                        this.v.g = 80;
                        this.x = m.w.b(fq.hQ[this.a][this.b], this.v.g);
                        this.v.h = this.x.length * eq.aj;
                        this.v.d = dg.ab[0][1] + 22 + this.v.h;
                        this.v.q = 3;
                        this.v.o = 1;
                        this.v.r = 1;
                    }
                    return;
                }
                case 2: {
                    switch (this.b) {
                        case 2: 
                        case 3: 
                        case 7: {
                            stringArray = fq.hQ;
                            break block0;
                        }
                        case 4: 
                        case 9: 
                        case 10: {
                            eq.m();
                            if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                                this.v = new fn();
                                this.v.c = dw.a().D + dw.aa + dw.ab * 4;
                                this.v.g = 80;
                                this.x = m.w.b(fq.hQ[this.a][this.b], this.v.g);
                                this.v.h = this.x.length * eq.aj;
                                this.v.d = dw.a().E + eq.af / 5 + dw.aa * 2 + this.v.h;
                                this.v.q = 3;
                                this.v.o = 1;
                                this.v.r = 1;
                            }
                            this.c = 0;
                            return;
                        }
                    }
                    break;
                }
                case 3: {
                    switch (this.b) {
                        case 4: {
                            if (!eq.L && !a.a) {
                                eq.m();
                                int n2 = 3;
                                for (int i2 = 0; i2 < aw.ai.a(); ++i2) {
                                    bg bg2 = (bg)aw.ai.a(i2);
                                    if (bg2.u != 3) continue;
                                    n2 = i2 + 1;
                                    break;
                                }
                                s.b("index " + n2);
                                if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                                    this.v = new fn();
                                    this.v.c = dw.a().D + dw.aa * n2 - 40 + dw.ab * 4;
                                    this.v.g = 80;
                                    this.x = m.w.b(fq.hQ[this.a][this.b], this.v.g);
                                    this.v.h = this.x.length * eq.aj;
                                    this.v.d = dw.a().E + eq.af / 5 + dw.aa * 2 + this.v.h;
                                    this.v.q = 5;
                                    this.v.o = 1;
                                    this.v.r = 1;
                                }
                                this.c = 0;
                            } else {
                                eq.m();
                                if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                                    this.v = new fn();
                                    this.v.c = dw.a().D + dw.aa * 3 - 40 + dw.ab * 4;
                                    this.v.g = 80;
                                    this.x = m.w.b(fq.hQ[this.a][this.b], this.v.g);
                                    this.v.h = this.x.length * eq.aj;
                                    this.v.d = dw.a().E + eq.af / 5 + dw.aa * 2 + this.v.h;
                                    this.v.q = 5;
                                    this.v.o = 1;
                                    this.v.r = 1;
                                }
                                this.c = 0;
                            }
                            return;
                        }
                        case 8: {
                            stringArray = fq.hQ;
                        }
                    }
                    break;
                }
                case 4: {
                    if (this.b != 9) break;
                    eq.m();
                    if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                        this.v = new fn();
                        this.v.c = dl.h;
                        this.v.d = dl.i - en.x;
                        this.v.g = 80;
                        this.x = m.w.b(fq.hQ[this.a][this.b], this.v.g);
                        this.v.h = this.x.length * eq.aj;
                        this.v.q = 0;
                        this.v.o = 1;
                        this.v.r = 1;
                    }
                    this.c = -1;
                    return;
                }
                case 5: {
                    switch (this.b) {
                        case 1: {
                            eq.m();
                            if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                                dy dy5 = new dy();
                                dy5.a(fq.hQ[this.a][this.b], this.f, eq.ae - 96, eq.v.b * gg.c + 16, 5, false, 90);
                                eq.x = dy5;
                            }
                            return;
                        }
                        case 2: {
                            eq.m();
                            if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                                dy dy6 = new dy();
                                dy6.a(fq.hQ[this.a][this.b], this.f, eq.ae - 96, eq.v.b * gg.c + 16, 6, false, 90);
                                eq.x = dy6;
                            }
                            eq.v.a(51, 2, eq.u.m);
                            return;
                        }
                        case 4: {
                            eq.m();
                            if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                                dy dy7 = new dy();
                                dy7.a(fq.hQ[this.a][this.b], this.f, eq.ae - eq.v.a * gg.c - 96, 45, 4, false, 90);
                                eq.x = dy7;
                            }
                            return;
                        }
                        case 5: {
                            eq.m();
                            if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                                dy dy8 = new dy();
                                dy8.a(fq.hQ[this.a][this.b], this.f, dg.ab[3][0] - 96 + 25, dg.ab[3][1] - 10, 1, false, 90);
                                eq.x = dy8;
                            }
                            return;
                        }
                        case 6: {
                            eq.m();
                            if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                                dy dy9 = new dy();
                                dy9.a(fq.hQ[this.a][this.b], this.f, dg.ab[2][0] - 96 + 25, dg.ab[2][1] - 10, 1, false, 90);
                                eq.x = dy9;
                            }
                            return;
                        }
                        case 7: {
                            eq.m();
                            if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                                dy dy10 = new dy();
                                dy10.a(fq.hQ[this.a][this.b], this.f, dg.ab[1][0], dg.ab[1][1] + 45, 3, false, 90);
                                eq.x = dy10;
                            }
                            return;
                        }
                    }
                    break;
                }
                case 6: {
                    if (this.b != 2) break;
                    eq.m();
                    if (this.b < fq.hQ[this.a].length && fq.hQ[this.a][this.b].length() > 0) {
                        this.v = new fn();
                        this.v.c = dg.ab[0][0];
                        this.v.g = 80;
                        this.x = m.w.b(fq.hQ[this.a][this.b], this.v.g);
                        this.v.h = this.x.length * eq.aj;
                        this.v.d = dg.ab[0][1] + this.v.h + 22;
                        this.v.q = 3;
                        this.v.o = 1;
                        this.v.r = 1;
                    }
                    return;
                }
                case 7: {
                    switch (this.b) {
                        case 6: 
                        case 9: {
                            stringArray = fq.hQ;
                        }
                    }
                    break;
                }
                case 8: {
                    if (this.b != 7) break;
                    stringArray = fq.hQ;
                    break;
                }
                case 9: {
                    if (this.b != 1 && this.b != 5) break;
                    stringArray = fq.hQ;
                }
            }
        }
        switch (this.a) {
            case 0: {
                this.a(stringArray);
                break;
            }
            case 1: {
                this.b(stringArray);
                break;
            }
            case 2: {
                this.k(stringArray);
                break;
            }
            case 3: {
                this.c(stringArray);
                break;
            }
            case 4: {
                this.d(stringArray);
                break;
            }
            case 5: {
                this.e(stringArray);
                break;
            }
            case 6: {
                this.f(stringArray);
                break;
            }
            case 7: {
                this.g(stringArray);
                break;
            }
            case 8: {
                this.l(stringArray);
                break;
            }
            case 9: {
                this.h(stringArray);
            }
        }
    }

    public boolean f() {
        switch (this.a) {
            case 0: {
                if (this.b != 0) break;
                return true;
            }
            case 1: {
                if (this.b != 1 && this.b != 9) break;
                return true;
            }
            case 2: {
                if (this.b != 4 && this.b != 9) break;
                return true;
            }
            case 3: {
                if (this.b != 4 && this.b != 8) break;
                return true;
            }
            case 5: {
                if (this.b != 0 && this.b != 8) break;
                return true;
            }
            case 6: {
                if (this.b != 2 && this.b != 0) break;
                return true;
            }
            case 7: {
                if (this.b != 6 && this.b != 9) break;
                return true;
            }
            case 8: {
                if (this.b != 7 && this.b != 10) break;
                return true;
            }
            case 9: {
                if (this.b != 1 && this.b != 7) break;
                return true;
            }
        }
        return false;
    }

    public boolean c_(int n2, int n3) {
        return this.a == n2 && this.b == n3;
    }

    public void g() {
        if (this.a >= 0) {
            if (this.e > 0) {
                --this.e;
                if (this.e == 1) {
                    if (eq.x == null && eq.y == null) {
                        this.e();
                    } else {
                        this.e = 20;
                    }
                }
            }
            switch (this.a) {
                case 0: {
                    if (this.b == -4 || this.b == -2) {
                        ++this.d;
                        if (eq.x != null) {
                            eq.m();
                            this.e = -1;
                        }
                        if (cx.g.dl == null && this.d > 10) {
                            ++this.b;
                            this.e();
                        }
                    }
                    if (this.b == -3) {
                        if (eq.x != null) {
                            eq.m();
                        }
                        ++this.d;
                        if (this.d > 60) {
                            ++this.b;
                            this.e();
                            this.d = 0;
                        }
                    }
                    if (this.b != 5 || this.v == null || ez.f(cx.g.bg - this.v.c) >= 10 || ez.f(cx.g.bh - this.v.d) >= 10) break;
                    this.v = null;
                    this.d();
                    this.e();
                    break;
                }
                case 2: {
                    if (eq.t.a || this.b != 10) break;
                    this.b = 9;
                    break;
                }
                case 5: {
                    if (this.b != 0) break;
                    ++this.d;
                    if (this.d < 20) break;
                    ++this.b;
                    this.e();
                }
            }
        }
    }

    public void a(n n2) {
        if (this.a != 2 && this.a != 3 && this.a != 4 && this.a != 7 && this.a != 8 && (this.a != 9 || this.b == 0) && this.v != null && this.v.o == 0 && this.w != null) {
            this.w.b(eq.at / 2 % this.w.c, this.v.c, this.v.d, 0, 3, n2);
        }
    }

    public void c(n n2) {
        if (this.a != 2 && this.a != 3 && this.a != 4 && this.a != 7 && this.a != 8 && (this.a != 9 || this.b == 0) && this.v != null && this.v.o == 1) {
            if (this.v.r == 0) {
                if (this.w != null) {
                    this.w.b(eq.at / 2 % this.w.c, this.v.c, this.v.d, 0, 3, n2);
                }
            } else if (this.v.r == 1) {
                be.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
            }
        }
    }

    public int i() {
        switch (this.a) {
            case 1: {
                if (this.b != 9) break;
                return 0;
            }
            case 2: {
                if (this.b == 4) {
                    return 0;
                }
                if (this.b == 9) {
                    return 1;
                }
                if (this.b != 10) break;
                return 4;
            }
            case 3: {
                if (this.b != 4) break;
                return 0;
            }
            case 6: {
                if (this.b != 2) break;
                return 0;
            }
        }
        return -1;
    }

    public void a(n n2, aw aw2, byte by2) {
        if (this.c != by2 && this.c != -1) {
            return;
        }
        switch (this.a) {
            case 2: {
                if (!(eq.L || a.a || this.b != 4 && this.b != 9)) {
                    return;
                }
                if (this.b != 4 && this.b != 9 || aw2 == null || aw2.u != 4 || aw2.O != 0 || this.v == null) break;
                eq.a(n2);
                be.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
                break;
            }
            case 3: {
                if (this.b == 4 && aw2 != null && aw2.u == 3 && aw2.ab == 6 && this.v != null) {
                    eq.a(n2);
                    be.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
                }
                if (this.b != 8 || this.v == null) break;
                eq.a(n2);
                be.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
                break;
            }
            case 4: {
                if (this.b != 9 || this.v == null) break;
                eq.a(n2);
                be.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
                break;
            }
            case 7: {
                if (this.b != 6 && this.b != 9 || this.v == null) break;
                eq.a(n2);
                be.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
                break;
            }
            case 8: {
                if (this.b != 7 || this.v == null) break;
                eq.a(n2);
                be.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
                break;
            }
            case 9: {
                if (this.b != 1 || this.v == null) break;
                eq.a(n2);
                be.a(n2, this.v.c, this.v.d, this.v.g, this.v.h, this.v.q, this.x);
            }
        }
    }

    public static void a(n n2, int n3, int n4, int n5, int n6, int n7, String[] stringArray) {
        int n8 = n4 - n6;
        int n9 = n3;
        n2.a(y[0]);
        n2.c(n9 - 3, n8, n5 + 6, n6, false);
        n2.c(n9, n8 - 3, n5, n6 + 6, false);
        n2.a(y[1]);
        n2.c(n9 - 2, n8 - 2, n5 + 4, n6 + 4, false);
        n2.a(dz.j[0], 0, 0, 3, 3, 0, n9 - 3, n8 - 3, 0, false);
        n2.a(dz.j[0], 0, 3, 3, 3, 0, n9 + n5, n8 - 3, 0, false);
        n2.a(dz.j[0], 0, 9, 3, 3, 0, n9 - 3, n8 + n6, 0, false);
        n2.a(dz.j[0], 0, 6, 3, 3, 0, n9 + n5, n8 + n6, 0, false);
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            m.w.a(n2, stringArray[i2], n9 + n5 / 2, n8 + 1 + i2 * eq.aj, 2, false);
        }
        switch (n7) {
            case 0: {
                n2.a(ey.hf, n3, n4 + 2 + eq.at / 2 % 4, 0, false);
                break;
            }
            case 1: {
                n2.a(ey.hf, n3 + n5, n4 + 2 + eq.at / 2 % 4, 24, false);
                break;
            }
            case 2: {
                if (!(eq.L || a.a || cx.s.a != 8 || cx.s.b != 3 && cx.s.b != 2)) {
                    return;
                }
                n2.a(ey.hf, n3 + n5 / 2, n4 + 2 + eq.at / 2 % 4, 17, false);
                break;
            }
            case 3: {
                n2.a(ey.hf, 0, 0, 12, 16, 1, n3, n4 - n6 - 20 + 2 + eq.at / 2 % 4, 0, false);
                break;
            }
            case 4: {
                n2.a(ey.hf, 0, 0, 12, 16, 1, n3 + n5, n4 - n6 - 20 + 2 + eq.at / 2 % 4, 24, false);
                break;
            }
            case 5: {
                n2.a(ey.hf, 0, 0, 12, 16, 1, n3 + n5 / 2, n4 - n6 - 20 + 2 + eq.at / 2 % 4, 17, false);
                break;
            }
            case 7: {
                n2.a(ey.hf, 0, 0, 12, 16, 5, n3 + eq.at / 2 % 4, n4 - n6 / 2, 10, false);
                break;
            }
            case 8: {
                n2.a(ey.hf, 0, 0, 12, 16, 4, n3 + n5 + 1 + eq.at / 2 % 4, n4 - n6 / 2, 6, false);
            }
        }
    }

    public void a(String[][] stringArray) {
        switch (this.b) {
            case -5: {
                break;
            }
            case -4: {
                this.d = 0;
                this.c();
                cl.m = true;
                cx.g.dl = null;
                cx.g.ad();
                cx.g.bn = cx.g.bg;
                cx.g.bo = cx.g.bh;
                cx.g.cG = 0;
                cx.g.cH = 0;
                cx.g.dl = eq.e.a(10, 16, cx.g.bg / gd.C, cx.g.bh / gd.C, 40);
                break;
            }
            case -3: {
                cl.m = true;
                cx.g.dl = null;
                cx.g.ad();
                cx.g.dc = 2;
                cx.g.da = "...";
                this.d = 0;
                break;
            }
            case -2: {
                this.d = 0;
                cl.m = true;
                cx.g.ad();
                cx.g.bn = cx.g.bg;
                cx.g.bo = cx.g.bh;
                cx.g.cG = 0;
                cx.g.cH = 0;
                cx.g.dl = eq.e.a(24 + ez.h(3), 21 + ez.h(3), cx.g.bg / gd.C, cx.g.bh / gd.C, 40);
                break;
            }
            case -1: {
                t t2 = new t("MainHelp menu");
                t2.a(this.g);
                en en2 = new en(fq.hg, 1, this);
                t2.a(en2);
                eq.a(fq.dQ, t2);
                break;
            }
            case 4: {
                int n2;
                int n3;
                int n4;
                if (cl.m) {
                    cl.m = false;
                }
                if (!cl.n) {
                    cl.n = true;
                }
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    n4 = eq.ae - 30;
                    if (n4 > 200) {
                        n4 = 200;
                    }
                    n3 = eq.ag - n4 / 2;
                    n2 = eq.af - eq.ai * 2;
                    dy dy2 = new dy();
                    dy2.a(stringArray[this.a][this.b], this.f, n3, n2, -1, false, n4);
                    eq.x = dy2;
                }
                n4 = 80;
                n3 = 0;
                n2 = 0;
                do {
                    ++n3;
                    int n5 = cx.g.bg + ez.c(40, n4);
                    int n6 = cx.g.bh + ez.c(40, n4);
                    int n7 = eq.u.a(n5, n6);
                    if (cx.e(n5, n6) && n7 != -1 && n7 != 1) {
                        n2 = 1;
                        this.v = new fn();
                        this.v.c = n5;
                        this.v.d = n6;
                        this.v.o = 0;
                        this.v.r = 0;
                        this.w = dg.I;
                    }
                    if (n3 <= 10) continue;
                    n4 += 10;
                    n3 = 0;
                } while (n2 == 0);
                break;
            }
            case 5: {
                eq.m();
                break;
            }
            default: {
                eq.m();
                this.j(stringArray);
            }
        }
    }

    public void b(String[][] stringArray) {
        switch (this.b) {
            case 2: {
                eq.m();
                break;
            }
            case 5: {
                eq.m();
                break;
            }
            case 9: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                this.v = new fn();
                this.v.c = 3;
                this.v.d = eq.af - eq.ai - 14;
                this.v.g = 80;
                this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                this.v.h = this.x.length * eq.aj;
                this.v.q = 2;
                this.v.o = 1;
                this.v.r = 1;
                break;
            }
            default: {
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                int n2 = eq.ae - 30;
                if (n2 > 200) {
                    n2 = 200;
                }
                int n3 = eq.ag - n2 / 2;
                int n4 = eq.af - eq.ai * 2;
                dy dy2 = new dy();
                dy2.a(stringArray[this.a][this.b], this.f, n3, n4, -1, false, n2);
                eq.x = dy2;
            }
        }
    }

    private void k(String[][] stringArray) {
        switch (this.b) {
            case 0: {
                eq.m();
                this.a(0, stringArray);
                break;
            }
            case 1: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy2 = new dy();
                dy2.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.aa + dw.ab * 3, dw.a().E + eq.af / 5 + dw.aa * 2 + 22, 5, false, 90);
                eq.x = dy2;
                break;
            }
            case 2: 
            case 3: 
            case 7: 
            case 8: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy3 = new dy();
                dy3.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.aa + dw.ab * 4, dw.a().E + eq.af / 5 + dw.aa * 2 + 22, 3, false, 90);
                eq.x = dy3;
                break;
            }
            case 4: {
                eq.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fn();
                    this.v.c = eq.ag - 40;
                    this.v.d = eq.af - eq.ai - 14;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * eq.aj;
                    this.v.q = 2;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = 0;
                break;
            }
            case 5: 
            case 6: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy4 = new dy();
                dy4.a(stringArray[this.a][this.b], this.f, eq.ag - 45, dw.a().E + eq.af / 5 + dw.aa * 2 + 22, 6, false, 90);
                eq.x = dy4;
                break;
            }
            case 9: {
                eq.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fn();
                    this.v.c = eq.ag - 40;
                    this.v.d = eq.af - eq.ai - 14;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * eq.aj;
                    this.v.q = 2;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = 0;
                break;
            }
            case 10: {
                this.c = 0;
                break;
            }
            case 11: 
            case 12: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy5 = new dy();
                dy5.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.aa * 2 + dw.ab * 4, dw.a().E + eq.af / 5 + dw.aa * 2 + 22, 3, false, 90);
                eq.x = dy5;
                break;
            }
            case 13: {
                this.d();
                this.e();
                break;
            }
        }
    }

    public void c(String[][] stringArray) {
        switch (this.b) {
            case 0: 
            case 1: 
            case 2: 
            case 3: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy2 = new dy();
                dy2.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.aa * 3 - 40 + dw.ab * 4, dw.a().E + eq.af / 5 + dw.aa * 2 + 22, 5, false, 90);
                eq.x = dy2;
                break;
            }
            case 4: {
                eq.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fn();
                    this.v.c = eq.ag - 40;
                    this.v.d = eq.af - eq.ai - 14;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * eq.aj;
                    this.v.q = 2;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = 0;
                break;
            }
            case 5: 
            case 6: {
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy3 = new dy();
                dy3.a(stringArray[this.a][this.b], this.f, eq.ag - 45, dw.a().E + eq.af / 5 + dw.aa * 2 + 22, 6, false, 90);
                eq.x = dy3;
                break;
            }
            case 7: {
                eq.m();
                this.a(1, stringArray);
                break;
            }
            case 8: {
                eq.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fn();
                    this.v.c = dw.a().D + dw.ab + dw.ab / 2;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * eq.aj;
                    this.v.d = dw.a().E + eq.af / 5 + dw.aa * 2 + 16 + this.v.h;
                    this.v.q = 3;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = -1;
                break;
            }
        }
    }

    public void d(String[][] stringArray) {
        switch (this.b) {
            case 0: 
            case 4: 
            case 5: 
            case 6: 
            case 7: 
            case 8: {
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy2 = new dy();
                dy2.a(stringArray[this.a][this.b], this.f, eq.ag - 45, dw.a().E + eq.af / 5 + dw.aa * 2 + 22, 6, false, 90);
                eq.x = dy2;
                break;
            }
            case 1: {
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy3 = new dy();
                dy3.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.aa + dw.ab * 3 + dw.U / 5 * 2 + eh.aV + 16, dw.a().E + eq.af / 5 + dw.aa * 2 + dw.V / 12 * 8 / 2, 7, false, 90);
                eq.x = dy3;
                break;
            }
            case 2: {
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy4 = new dy();
                dy4.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.aa + dw.ab * 3 + dw.U / 5 * 2 + eh.aV - 16, dw.a().E + eq.af / 5 + dw.aa * 2 + dw.V / 12 * 8 / 2, 8, false, 90);
                eq.x = dy4;
                break;
            }
            case 3: {
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy5 = new dy();
                dy5.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.U / 2, dw.a().E + eq.af / 5 + dw.aa + dw.V - dw.aa * 2 - dw.ab - 20, 2, false, 90);
                eq.x = dy5;
                break;
            }
            case 9: {
                eq.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fn();
                    this.v.c = eq.ae - 83;
                    this.v.d = eq.af - eq.ai - 14;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * eq.aj;
                    this.v.q = 2;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = -1;
                break;
            }
        }
    }

    public void e(String[][] stringArray) {
        switch (this.b) {
            case 0: {
                if (!eq.L && !a.a) break;
                eq.m();
                this.v = null;
                cx.g.da = fq.ds;
                this.d = 0;
                break;
            }
            case 1: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy2 = new dy();
                dy2.a(stringArray[this.a][this.b], this.f, eq.ae - 96, eq.af - 23 - eq.v.b * gg.c - 16, 2, false, 90);
                eq.x = dy2;
                break;
            }
            case 2: {
                eq.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    dy dy3 = new dy();
                    dy3.a(stringArray[this.a][this.b], this.f, eq.ae - 96, eq.af - 23 - eq.v.b * gg.c - 16, -1, false, 90);
                    eq.x = dy3;
                }
                eq.v.a(51, 2, eq.u.m);
                break;
            }
            case 3: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy4 = new dy();
                dy4.a(stringArray[this.a][this.b], this.f, 3, 60, 5, false, 90);
                eq.x = dy4;
                break;
            }
            case 4: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy5 = new dy();
                dy5.a(stringArray[this.a][this.b], this.f, eq.ae - 93, 45, 5, false, 90);
                eq.x = dy5;
                break;
            }
            case 5: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy6 = new dy();
                dy6.a(stringArray[this.a][this.b], this.f, eq.ae - 93, eq.af - eq.ai, 2, false, 90);
                eq.x = dy6;
                break;
            }
            case 6: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy7 = new dy();
                dy7.a(stringArray[this.a][this.b], this.f, eq.ag - 45, eq.af - eq.ai - 14 - 25, 2, false, 90);
                eq.x = dy7;
                break;
            }
            case 7: {
                eq.m();
                this.j(stringArray);
                break;
            }
            case 8: {
                if (!eq.L && !a.a) {
                    if (this.z) break;
                    eq.m();
                    this.v = null;
                    cx.g.da = fq.ds;
                    this.d = 0;
                    eq.m();
                    this.z = true;
                    break;
                }
                eq.m();
                break;
            }
        }
    }

    public void f(String[][] stringArray) {
        switch (this.b) {
            case 0: 
            case 1: {
                this.j(stringArray);
                break;
            }
            case 2: {
                eq.m();
                this.i(stringArray);
                break;
            }
        }
    }

    public void g(String[][] stringArray) {
        switch (this.b) {
            case 0: {
                eq.m();
                this.a(2, stringArray);
                break;
            }
            case 1: 
            case 2: 
            case 3: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy2 = new dy();
                int n2 = 20;
                if (eq.I) {
                    n2 = 24;
                }
                dy2.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.U / 2, n2 * fq.hv.length + dw.a().E + eq.af / 5 + dw.aa + 20, 5, false, 90);
                eq.x = dy2;
                break;
            }
            case 4: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy3 = new dy();
                int n3 = 20;
                if (eq.I) {
                    n3 = 24;
                }
                dy3.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.U / 2, n3 * fq.hv.length + dw.a().E + eq.af / 5 + dw.aa, 2, false, 90);
                eq.x = dy3;
                break;
            }
            case 5: 
            case 7: 
            case 8: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy4 = new dy();
                dy4.a(stringArray[this.a][this.b], this.f, eq.ag - 45, dw.a().E + eq.af / 5 + dw.aa * 2 + 22, 6, false, 90);
                eq.x = dy4;
                break;
            }
            case 6: {
                eq.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    int n4 = dw.a().D + dw.U / 4 + 30;
                    int n5 = dw.a().E + eq.aj + eq.af / 5 + 4 + (eq.I ? 4 : 0);
                    this.v = new fn();
                    this.v.c = n4;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * eq.aj;
                    this.v.d = n5;
                    this.v.q = 2;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = 2;
                break;
            }
            case 9: {
                eq.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fn();
                    this.v.c = dw.a().D + dw.ab + dw.ab / 2;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * eq.aj;
                    this.v.d = dw.a().E + eq.af / 5 + dw.aa + dw.aa * 3 + 16 + this.v.h;
                    this.v.q = 3;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = -1;
                break;
            }
        }
    }

    private void l(String[][] stringArray) {
        switch (this.b) {
            case 0: {
                if (!eq.L && !a.a) {
                    eq.m();
                    this.a(3, stringArray);
                    eq.B.a = 3;
                    break;
                }
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy2 = new dy();
                dy2.a(stringArray[this.a][this.b], this.f, eq.ag - 45, dw.a().E + eq.af / 5 + dw.aa * 2 + 22, 6, false, 90);
                eq.x = dy2;
                break;
            }
            case 4: {
                if (!eq.L && !a.a) {
                    eq.m();
                    this.a = -1;
                    this.b = 0;
                    this.b();
                    break;
                }
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy3 = new dy();
                dy3.a(stringArray[this.a][this.b], this.f, eq.ag - 45, dw.a().E + eq.af / 5 + dw.aa * 2 + 22, 6, false, 90);
                eq.x = dy3;
                break;
            }
            case 5: 
            case 6: 
            case 8: 
            case 9: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy4 = new dy();
                dy4.a(stringArray[this.a][this.b], this.f, eq.ag - 45, dw.a().E + eq.af / 5 + dw.aa * 2 + 22, 6, false, 90);
                eq.x = dy4;
                break;
            }
            case 1: {
                if (!eq.L && !a.a) {
                    eq.m();
                    this.a(4, stringArray);
                    eq.B.a = 4;
                    break;
                }
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy5 = new dy();
                dy5.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.ab + dw.U / 2 + dw.U / 8, dw.a().E + eq.af / 5 + dw.aa + dw.V / 2, 7, false, 90);
                eq.x = dy5;
                break;
            }
            case 2: {
                if (!eq.L && !a.a) {
                    eq.m();
                    if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                    dy dy6 = new dy();
                    dy6.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.ab + dw.U / 2 + dw.U / 8, dw.a().E + eq.af / 5 + dw.aa + dw.V / 2, 2, false, 90);
                    eq.x = dy6;
                    break;
                }
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy7 = new dy();
                dy7.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.ab + dw.U / 2 + dw.U / 8, dw.a().E + eq.af / 5 + dw.aa + dw.V / 2, 7, false, 90);
                eq.x = dy7;
                break;
            }
            case 3: {
                if (!eq.L && !a.a) {
                    eq.m();
                    if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                    dy dy8 = new dy();
                    dy8.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.ab + dw.U / 4 * 3, dw.a().E + eq.af / 5 + dw.aa + dw.V / 2, 2, false, 90);
                    eq.x = dy8;
                    break;
                }
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy9 = new dy();
                dy9.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.ab + dw.U / 4 * 3, dw.a().E + eq.af / 5 + dw.aa + dw.V / 2, 8, false, 90);
                eq.x = dy9;
                break;
            }
            case 7: {
                eq.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fn();
                    this.v.c = dw.a().D + dw.ab + dw.ab / 2 + dw.U / 8 * 3;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * eq.aj;
                    this.v.d = dw.a().E + eq.af / 5 + dw.aa;
                    this.v.q = -1;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = 3;
                break;
            }
            case 10: {
                eq.m();
            }
        }
    }

    public void h(String[][] stringArray) {
        switch (this.b) {
            case 0: {
                eq.m();
                this.j(stringArray);
                break;
            }
            case 1: {
                eq.m();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.v = new fn();
                    this.v.c = dw.a().D + dw.ab + dw.ab / 2;
                    this.v.g = 80;
                    this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
                    this.v.h = this.x.length * eq.aj;
                    this.v.d = dw.a().E + eq.af / 5 + dw.aa * 5 + 16 + this.v.h;
                    this.v.q = 3;
                    this.v.o = 1;
                    this.v.r = 1;
                }
                this.c = -1;
                break;
            }
            case 2: 
            case 5: 
            case 6: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy2 = new dy();
                dy2.a(stringArray[this.a][this.b], this.f, eq.ag - 45, dw.a().E + eq.af / 5 + dw.aa * 2 + 22, 6, false, 90);
                eq.x = dy2;
                break;
            }
            case 3: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy3 = new dy();
                dy3.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.aa + dw.U / 4 - 45, dw.a().E + dw.aa + eq.af / 5 + 22, 5, false, 90);
                eq.x = dy3;
                break;
            }
            case 4: {
                eq.m();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                dy dy4 = new dy();
                dy4.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.aa + dw.U / 4 * 3 - 45, dw.a().E + dw.aa + eq.af / 5 + 22, 5, false, 90);
                eq.x = dy4;
                break;
            }
            case 7: {
                eq.m();
                this.a = -1;
                this.b = 0;
                this.b();
            }
        }
    }

    public void i(String[][] stringArray) {
        if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
            this.v = new fn();
            this.v.c = 3;
            this.v.d = eq.af - eq.ai - 14;
            this.v.g = 80;
            this.x = m.w.b(stringArray[this.a][this.b], this.v.g);
            this.v.h = this.x.length * eq.aj;
            this.v.q = 2;
            this.v.o = 1;
            this.v.r = 1;
        }
    }

    public void j(String[][] stringArray) {
        if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
            int n2 = eq.ae - 30;
            if (n2 > 200) {
                n2 = 200;
            }
            int n3 = eq.ag - n2 / 2;
            int n4 = eq.af - eq.ai * 2;
            dy dy2 = new dy();
            dy2.a(stringArray[this.a][this.b], this.f, n3, n4, -1, false, n2);
            eq.x = dy2;
        }
    }

    public void a(int n2, String[][] stringArray) {
        eq.m();
        if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
            dy dy2 = new dy();
            dy2.a(stringArray[this.a][this.b], this.f, dw.a().D + dw.ab + dw.ab / 2, dw.a().E + eq.af / 5 + dw.aa + 16 + n2 * dw.aa, 3, false, 90);
            eq.x = dy2;
        }
    }
}

