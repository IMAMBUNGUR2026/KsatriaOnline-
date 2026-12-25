/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.InputStream;
import java.io.OutputStream;

public final class fc
extends cg {
    public int a = -1;
    public int b = -5;
    private int e = -2;
    private int f = 0;
    public int c = 0;
    private bt g = new bt(df.ab, 0, this);
    private bt h = new bt(df.gb, 0, this);
    public eo d;
    private ce i;
    private String[] j;
    private static int[] k = new int[]{-13427660, -16788};
    private boolean l;

    public final void b() {
        this.g.a = df.ab;
        this.h.a = df.gb;
    }

    public final void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                ++this.b;
                this.g();
                return;
            }
            case 1: {
                fu.k();
                this.d = null;
                this.a = -1;
                this.b = 0;
                this.g();
                this.c();
            }
        }
    }

    public final void a(byte[] byArray) {
        if (byArray == null) {
            this.a = 0;
            this.b = -5;
        }
    }

    public final void b(byte[] object) {
        this.d = null;
        if (object == null) {
            this.a = 0;
            this.b = -5;
            return;
        }
        object = new ByteArrayInputStream((byte[])object);
        object = new DataInputStream((InputStream)object);
        try {
            this.a = ((DataInputStream)object).readByte();
            this.b = ((DataInputStream)object).readByte();
        }
        catch (Exception exception) {
            this.a = -1;
            this.b = 0;
        }
        if (fu.a != fu.d) {
            this.g();
        }
    }

    public final void c() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(this.a);
            dataOutputStream.writeByte(this.b);
            ak.a((byte)1, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public static void a(byte by2, byte by3) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeByte(0);
            dataOutputStream.writeByte(0);
            ak.a((byte)1, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void f() {
        ++this.a;
        this.b = 0;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public final void g() {
        block172: {
            block171: {
                if (fu.q.d != 0) {
                    return;
                }
                if (cn.N) {
                    return;
                }
                this.g.a = df.ab;
                this.e = -2;
                var1_1 /* !! */  = this;
                switch (this.a) {
                    case 0: {
                        if (var1_1 /* !! */ .b == 0) {
                            v0 = true;
                            break;
                        }
                        ** GOTO lbl53
                    }
                    case 1: {
                        if (var1_1 /* !! */ .b == 1 || var1_1 /* !! */ .b == 9) {
                            v0 = true;
                            break;
                        }
                        ** GOTO lbl53
                    }
                    case 2: {
                        if (var1_1 /* !! */ .b == 4 || var1_1 /* !! */ .b == 9) {
                            v0 = true;
                            break;
                        }
                        ** GOTO lbl53
                    }
                    case 3: {
                        if (var1_1 /* !! */ .b == 4 || var1_1 /* !! */ .b == 8) {
                            v0 = true;
                            break;
                        }
                        ** GOTO lbl53
                    }
                    case 5: {
                        if (var1_1 /* !! */ .b == 0 || var1_1 /* !! */ .b == 8) {
                            v0 = true;
                            break;
                        }
                        ** GOTO lbl53
                    }
                    case 6: {
                        if (var1_1 /* !! */ .b == 2 || var1_1 /* !! */ .b == 0) {
                            v0 = true;
                            break;
                        }
                        ** GOTO lbl53
                    }
                    case 7: {
                        if (var1_1 /* !! */ .b == 6 || var1_1 /* !! */ .b == 9) {
                            v0 = true;
                            break;
                        }
                        ** GOTO lbl53
                    }
                    case 8: {
                        if (var1_1 /* !! */ .b == 7 || var1_1 /* !! */ .b == 10) {
                            v0 = true;
                            break;
                        }
                        ** GOTO lbl53
                    }
                    case 9: {
                        if (var1_1 /* !! */ .b == 1 || var1_1 /* !! */ .b == 7) {
                            v0 = true;
                            break;
                        }
                    }
lbl53:
                    // 11 sources

                    default: {
                        v0 = false;
                    }
                }
                if (v0) {
                    this.c();
                }
                if (!fu.E && !f.a) {
                    if (this.a == 0 && this.b == 1) {
                        this.a = 0;
                        this.b = 2;
                        this.c();
                    }
                    if (this.a == 1 && this.b == 8) {
                        this.a = 1;
                        this.b = 9;
                        this.c();
                    }
                    if (this.a == 2 && this.b == 6) {
                        this.a = 2;
                        this.b = 7;
                        this.c();
                    }
                    if (this.a == 2 && this.b == 11) {
                        this.a = 4;
                        this.b = 9;
                        this.c();
                    }
                    if (this.a == 7 && this.b == 1) {
                        this.a = 8;
                        this.b = 0;
                        this.c();
                    }
                    if (this.a == 6 && this.b == 1) {
                        this.a = 6;
                        this.b = 2;
                        this.c();
                    }
                }
                var1_1 /* !! */  = df.gJ;
                if (!fu.B) break block171;
                block11 : switch (this.a) {
                    case 0: {
                        if (this.b == 2) {
                            fu.k();
                            if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                                var1_1 /* !! */  = new ah();
                                var1_1 /* !! */ .a(df.gK[this.a][this.b], this.g, cf.e - 45, cf.f - cf.j - 5, 2, 90);
                                fu.s = var1_1 /* !! */ ;
                            }
                            return;
                        }
                        if (this.b != 3) break;
                        ** GOTO lbl278
                    }
                    case 1: {
                        if (this.b == 0) {
                            fu.k();
                            if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                                var1_1 /* !! */  = new ah();
                                var1_1 /* !! */ .a(df.gK[this.a][this.b], this.g, cf.D - 40, cf.E - 40, 2, 80);
                                fu.s = var1_1 /* !! */ ;
                            }
                            return;
                        }
                        if (this.b == 8) {
                            fu.k();
                            if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                                var1_1 /* !! */  = new ah();
                                var1_1 /* !! */ .a(df.gK[this.a][this.b], this.g, cf.B[0][0], cf.B[0][1] + 22, 3, 90);
                                fu.s = var1_1 /* !! */ ;
                            }
                            return;
                        }
                        if (this.b != 9) break;
                        fu.k();
                        if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                            this.d = new eo();
                            this.d.a = cf.B[0][0];
                            this.d.e = 80;
                            this.j = o.i.a(df.gK[this.a][this.b], this.d.e);
                            this.d.f = this.j.length * fu.ac;
                            this.d.b = cf.B[0][1] + 22 + this.d.f;
                            this.d.o = 3;
                            this.d.m = 1;
                            this.d.p = 1;
                        }
                        return;
                    }
                    case 2: {
                        switch (this.b) {
                            case 2: 
                            case 3: 
                            case 7: {
                                var1_1 /* !! */  = df.gK;
                                break block11;
                            }
                            case 4: 
                            case 9: 
                            case 10: {
                                fu.k();
                                if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                                    this.d = new eo();
                                    this.d.a = fm.g().L + fm.aM + (fm.aN << 2);
                                    this.d.e = 80;
                                    this.j = o.i.a(df.gK[this.a][this.b], this.d.e);
                                    this.d.f = this.j.length * fu.ac;
                                    fm.g();
                                    this.d.b = 0 + fu.Y / 5 + (fm.aM << 1) + this.d.f;
                                    this.d.o = 3;
                                    this.d.m = 1;
                                    this.d.p = 1;
                                }
                                this.e = 0;
                                return;
                            }
                        }
                        break;
                    }
                    case 3: {
                        switch (this.b) {
                            case 4: {
                                if (!fu.E && !f.a) {
                                    fu.k();
                                    var1_2 = 3;
                                    var2_3 = 0;
                                    while (var2_3 < bw.V.c()) {
                                        var3_29 = (j)bw.V.a(var2_3);
                                        if (var3_29.u == 3) {
                                            var1_2 = var2_3 + 1;
                                            break;
                                        }
                                        ++var2_3;
                                    }
                                    "index " + var1_2;
                                    if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                                        this.d = new eo();
                                        this.d.a = fm.g().L + fm.aM * var1_2 - 40 + (fm.aN << 2);
                                        this.d.e = 80;
                                        this.j = o.i.a(df.gK[this.a][this.b], this.d.e);
                                        this.d.f = this.j.length * fu.ac;
                                        fm.g();
                                        this.d.b = 0 + fu.Y / 5 + (fm.aM << 1) + this.d.f;
                                        this.d.o = 5;
                                        this.d.m = 1;
                                        this.d.p = 1;
                                    }
                                    this.e = 0;
                                    return;
                                }
                                fu.k();
                                if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                                    this.d = new eo();
                                    this.d.a = fm.g().L + fm.aM * 3 - 40 + (fm.aN << 2);
                                    this.d.e = 80;
                                    this.j = o.i.a(df.gK[this.a][this.b], this.d.e);
                                    this.d.f = this.j.length * fu.ac;
                                    fm.g();
                                    this.d.b = 0 + fu.Y / 5 + (fm.aM << 1) + this.d.f;
                                    this.d.o = 5;
                                    this.d.m = 1;
                                    this.d.p = 1;
                                }
                                this.e = 0;
                                return;
                            }
                            case 8: {
                                var1_1 /* !! */  = df.gK;
                            }
                        }
                        break;
                    }
                    case 4: {
                        if (this.b != 9) break;
                        fu.k();
                        if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                            this.d = new eo();
                            this.d.a = ev.h;
                            this.d.b = ev.i - bt.k;
                            this.d.e = 80;
                            this.j = o.i.a(df.gK[this.a][this.b], this.d.e);
                            this.d.f = this.j.length * fu.ac;
                            this.d.o = 0;
                            this.d.m = 1;
                            this.d.p = 1;
                        }
                        this.e = -1;
                        return;
                    }
                    case 5: {
                        switch (this.b) {
                            case 1: {
                                fu.k();
                                if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                                    var1_1 /* !! */  = new ah();
                                    var1_1 /* !! */ .a(df.gK[this.a][this.b], this.g, fu.X - 96, fu.r.b * ey.c + 16, 5, 90);
                                    fu.s = var1_1 /* !! */ ;
                                }
                                return;
                            }
                            case 2: {
                                fu.k();
                                if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                                    var1_1 /* !! */  = new ah();
                                    var1_1 /* !! */ .a(df.gK[this.a][this.b], this.g, fu.X - 96, fu.r.b * ey.c + 16, 6, 90);
                                    fu.s = var1_1 /* !! */ ;
                                }
                                ey.a(51, 2, fu.q.d);
                                return;
                            }
                            case 4: {
                                fu.k();
                                if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                                    var1_1 /* !! */  = new ah();
                                    var1_1 /* !! */ .a(df.gK[this.a][this.b], this.g, fu.X - fu.r.a * ey.c - 96, 45, 4, 90);
                                    fu.s = var1_1 /* !! */ ;
                                }
                                return;
                            }
                            case 5: {
                                fu.k();
                                if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                                    var1_1 /* !! */  = new ah();
                                    var1_1 /* !! */ .a(df.gK[this.a][this.b], this.g, cf.B[3][0] - 96 + 25, cf.B[3][1] - 10, 1, 90);
                                    fu.s = var1_1 /* !! */ ;
                                }
                                return;
                            }
                            case 6: {
                                fu.k();
                                if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                                    var1_1 /* !! */  = new ah();
                                    var1_1 /* !! */ .a(df.gK[this.a][this.b], this.g, cf.B[2][0] - 96 + 25, cf.B[2][1] - 10, 1, 90);
                                    fu.s = var1_1 /* !! */ ;
                                }
                                return;
                            }
                            case 7: {
                                fu.k();
                                if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                                    var1_1 /* !! */  = new ah();
                                    var1_1 /* !! */ .a(df.gK[this.a][this.b], this.g, cf.B[1][0], cf.B[1][1] + 45, 3, 90);
                                    fu.s = var1_1 /* !! */ ;
                                }
                                return;
                            }
                        }
                        break;
                    }
                    case 6: {
                        if (this.b != 2) break;
                        fu.k();
                        if (this.b < df.gK[this.a].length && df.gK[this.a][this.b].length() > 0) {
                            this.d = new eo();
                            this.d.a = cf.B[0][0];
                            this.d.e = 80;
                            this.j = o.i.a(df.gK[this.a][this.b], this.d.e);
                            this.d.f = this.j.length * fu.ac;
                            this.d.b = cf.B[0][1] + this.d.f + 22;
                            this.d.o = 3;
                            this.d.m = 1;
                            this.d.p = 1;
                        }
                        return;
                    }
                    case 7: {
                        switch (this.b) {
                            case 6: 
                            case 9: {
                                var1_1 /* !! */  = df.gK;
                            }
                        }
                        break;
                    }
                    case 8: {
                        if (this.b != 7) break;
                        ** GOTO lbl278
                    }
                    case 9: {
                        if (this.b != 1 && this.b != 5) break;
lbl278:
                        // 3 sources

                        var1_1 /* !! */  = df.gK;
                    }
                }
            }
            block42 : switch (this.a) {
                case 0: {
                    super.a(var1_1 /* !! */ );
                    return;
                }
                case 1: {
                    v1 = this;
                    this = var1_1 /* !! */ ;
                    var1_1 /* !! */  = v1;
                    switch (v1.b) {
                        case 2: {
                            fu.k();
                            break block42;
                        }
                        case 5: {
                            fu.k();
                            break block42;
                        }
                        case 9: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var1_1 /* !! */ .d = new eo();
                            var1_1 /* !! */ .d.a = 3;
                            var1_1 /* !! */ .d.b = fu.Y - fu.ab - 14;
                            var1_1 /* !! */ .d.e = 80;
                            var1_1 /* !! */ .j = o.i.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .d.e);
                            var1_1 /* !! */ .d.f = var1_1 /* !! */ .j.length * fu.ac;
                            var1_1 /* !! */ .d.o = 2;
                            var1_1 /* !! */ .d.m = 1;
                            var1_1 /* !! */ .d.p = 1;
                            break block42;
                        }
                        default: {
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_4 = fu.X - 30;
                            if (var2_4 > 200) {
                                var2_4 = 200;
                            }
                            var3_30 = fu.Z - var2_4 / 2;
                            var4_35 = fu.Y - (fu.ab << 1);
                            var5_36 = new ah();
                            var5_36.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .g, var3_30, var4_35, -1, var2_4);
                            fu.s = var5_36;
                        }
                    }
                    return;
                }
                case 2: {
                    v2 = this;
                    this = var1_1 /* !! */ ;
                    var1_1 /* !! */  = v2;
                    switch (v2.b) {
                        case 0: {
                            fu.k();
                            super.a(0, this);
                            break block42;
                        }
                        case 1: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_5 = new ah();
                            v3 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v4 = var1_1 /* !! */ .g;
                            v5 = fm.g().L + fm.aM + fm.aN * 3;
                            fm.g();
                            var2_5.a(v3, v4, v5, 0 + fu.Y / 5 + (fm.aM << 1) + 22, 5, 90);
                            fu.s = var2_5;
                            break block42;
                        }
                        case 2: 
                        case 3: 
                        case 7: 
                        case 8: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_6 = new ah();
                            v6 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v7 = var1_1 /* !! */ .g;
                            v8 = fm.g().L + fm.aM + (fm.aN << 2);
                            fm.g();
                            var2_6.a(v6, v7, v8, 0 + fu.Y / 5 + (fm.aM << 1) + 22, 3, 90);
                            fu.s = var2_6;
                            break block42;
                        }
                        case 4: {
                            fu.k();
                            if (var1_1 /* !! */ .b < this[var1_1 /* !! */ .a].length && this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() > 0) {
                                var1_1 /* !! */ .d = new eo();
                                var1_1 /* !! */ .d.a = fu.Z - 40;
                                var1_1 /* !! */ .d.b = fu.Y - fu.ab - 14;
                                var1_1 /* !! */ .d.e = 80;
                                var1_1 /* !! */ .j = o.i.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .d.e);
                                var1_1 /* !! */ .d.f = var1_1 /* !! */ .j.length * fu.ac;
                                var1_1 /* !! */ .d.o = 2;
                                var1_1 /* !! */ .d.m = 1;
                                var1_1 /* !! */ .d.p = 1;
                            }
                            var1_1 /* !! */ .e = 0;
                            break block42;
                        }
                        case 5: 
                        case 6: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_7 = new ah();
                            v9 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v10 = var1_1 /* !! */ .g;
                            fm.g();
                            var2_7.a(v9, v10, fu.Z - 45, 0 + fu.Y / 5 + (fm.aM << 1) + 22, 6, 90);
                            fu.s = var2_7;
                            break block42;
                        }
                        case 9: {
                            fu.k();
                            if (var1_1 /* !! */ .b < this[var1_1 /* !! */ .a].length && this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() > 0) {
                                var1_1 /* !! */ .d = new eo();
                                var1_1 /* !! */ .d.a = fu.Z - 40;
                                var1_1 /* !! */ .d.b = fu.Y - fu.ab - 14;
                                var1_1 /* !! */ .d.e = 80;
                                var1_1 /* !! */ .j = o.i.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .d.e);
                                var1_1 /* !! */ .d.f = var1_1 /* !! */ .j.length * fu.ac;
                                var1_1 /* !! */ .d.o = 2;
                                var1_1 /* !! */ .d.m = 1;
                                var1_1 /* !! */ .d.p = 1;
                            }
                            var1_1 /* !! */ .e = 0;
                            break block42;
                        }
                        case 10: {
                            var1_1 /* !! */ .e = 0;
                            break block42;
                        }
                        case 11: 
                        case 12: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_8 = new ah();
                            v11 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v12 = var1_1 /* !! */ .g;
                            v13 = fm.g().L + (fm.aM << 1) + (fm.aN << 2);
                            fm.g();
                            var2_8.a(v11, v12, v13, 0 + fu.Y / 5 + (fm.aM << 1) + 22, 3, 90);
                            fu.s = var2_8;
                            break block42;
                        }
                        case 13: {
                            var1_1 /* !! */ .f();
                            var1_1 /* !! */ .g();
                        }
                    }
                    return;
                }
                case 3: {
                    v14 = this;
                    this = var1_1 /* !! */ ;
                    var1_1 /* !! */  = v14;
                    switch (v14.b) {
                        case 0: 
                        case 1: 
                        case 2: 
                        case 3: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_9 = new ah();
                            v15 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v16 = var1_1 /* !! */ .g;
                            v17 = fm.g().L + fm.aM * 3 - 40 + (fm.aN << 2);
                            fm.g();
                            var2_9.a(v15, v16, v17, 0 + fu.Y / 5 + (fm.aM << 1) + 22, 5, 90);
                            fu.s = var2_9;
                            break block42;
                        }
                        case 4: {
                            fu.k();
                            if (var1_1 /* !! */ .b < this[var1_1 /* !! */ .a].length && this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() > 0) {
                                var1_1 /* !! */ .d = new eo();
                                var1_1 /* !! */ .d.a = fu.Z - 40;
                                var1_1 /* !! */ .d.b = fu.Y - fu.ab - 14;
                                var1_1 /* !! */ .d.e = 80;
                                var1_1 /* !! */ .j = o.i.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .d.e);
                                var1_1 /* !! */ .d.f = var1_1 /* !! */ .j.length * fu.ac;
                                var1_1 /* !! */ .d.o = 2;
                                var1_1 /* !! */ .d.m = 1;
                                var1_1 /* !! */ .d.p = 1;
                            }
                            var1_1 /* !! */ .e = 0;
                            break block42;
                        }
                        case 5: 
                        case 6: {
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_10 = new ah();
                            v18 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v19 = var1_1 /* !! */ .g;
                            fm.g();
                            var2_10.a(v18, v19, fu.Z - 45, 0 + fu.Y / 5 + (fm.aM << 1) + 22, 6, 90);
                            fu.s = var2_10;
                            break block42;
                        }
                        case 7: {
                            fu.k();
                            super.a(1, this);
                            break block42;
                        }
                        case 8: {
                            fu.k();
                            if (var1_1 /* !! */ .b < this[var1_1 /* !! */ .a].length && this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() > 0) {
                                var1_1 /* !! */ .d = new eo();
                                var1_1 /* !! */ .d.a = fm.g().L + fm.aN + fm.aN / 2;
                                var1_1 /* !! */ .d.e = 80;
                                var1_1 /* !! */ .j = o.i.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .d.e);
                                var1_1 /* !! */ .d.f = var1_1 /* !! */ .j.length * fu.ac;
                                v20 = var1_1 /* !! */ .d;
                                fm.g();
                                v20.b = 0 + fu.Y / 5 + (fm.aM << 1) + 16 + var1_1 /* !! */ .d.f;
                                var1_1 /* !! */ .d.o = 3;
                                var1_1 /* !! */ .d.m = 1;
                                var1_1 /* !! */ .d.p = 1;
                            }
                            var1_1 /* !! */ .e = -1;
                        }
                    }
                    return;
                }
                case 4: {
                    v21 = this;
                    this = var1_1 /* !! */ ;
                    var1_1 /* !! */  = v21;
                    switch (v21.b) {
                        case 0: 
                        case 4: 
                        case 5: 
                        case 6: 
                        case 7: 
                        case 8: {
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_11 = new ah();
                            v22 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v23 = var1_1 /* !! */ .g;
                            fm.g();
                            var2_11.a(v22, v23, fu.Z - 45, 0 + fu.Y / 5 + (fm.aM << 1) + 22, 6, 90);
                            fu.s = var2_11;
                            break block42;
                        }
                        case 1: {
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_12 = new ah();
                            v24 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v25 = var1_1 /* !! */ .g;
                            v26 = fm.g().L + fm.aM + fm.aN * 3 + (fm.S / 5 << 1) + af.b + 16;
                            fm.g();
                            var2_12.a(v24, v25, v26, 0 + fu.Y / 5 + (fm.aM << 1) + (fm.T / 12 << 3) / 2, 7, 90);
                            fu.s = var2_12;
                            break block42;
                        }
                        case 2: {
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_13 = new ah();
                            v27 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v28 = var1_1 /* !! */ .g;
                            v29 = fm.g().L + fm.aM + fm.aN * 3 + (fm.S / 5 << 1) + af.b - 16;
                            fm.g();
                            var2_13.a(v27, v28, v29, 0 + fu.Y / 5 + (fm.aM << 1) + (fm.T / 12 << 3) / 2, 8, 90);
                            fu.s = var2_13;
                            break block42;
                        }
                        case 3: {
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_14 = new ah();
                            v30 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v31 = var1_1 /* !! */ .g;
                            v32 = fm.g().L + fm.S / 2;
                            fm.g();
                            var2_14.a(v30, v31, v32, 0 + fu.Y / 5 + fm.aM + fm.T - (fm.aM << 1) - fm.aN - 20, 2, 90);
                            fu.s = var2_14;
                            break block42;
                        }
                        case 9: {
                            fu.k();
                            if (var1_1 /* !! */ .b < this[var1_1 /* !! */ .a].length && this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() > 0) {
                                var1_1 /* !! */ .d = new eo();
                                var1_1 /* !! */ .d.a = fu.X - 83;
                                var1_1 /* !! */ .d.b = fu.Y - fu.ab - 14;
                                var1_1 /* !! */ .d.e = 80;
                                var1_1 /* !! */ .j = o.i.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .d.e);
                                var1_1 /* !! */ .d.f = var1_1 /* !! */ .j.length * fu.ac;
                                var1_1 /* !! */ .d.o = 2;
                                var1_1 /* !! */ .d.m = 1;
                                var1_1 /* !! */ .d.p = 1;
                            }
                            var1_1 /* !! */ .e = -1;
                        }
                    }
                    return;
                }
                case 5: {
                    v33 = this;
                    this = var1_1 /* !! */ ;
                    var1_1 /* !! */  = v33;
                    switch (v33.b) {
                        case 0: {
                            if (!fu.E && !f.a) break;
                            fu.k();
                            var1_1 /* !! */ .d = null;
                            cn.g.cE = df.cL;
                            var1_1 /* !! */ .f = 0;
                            break block42;
                        }
                        case 1: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_15 = new ah();
                            var2_15.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .g, fu.X - 96, fu.Y - 23 - fu.r.b * ey.c - 16, 2, 90);
                            fu.s = var2_15;
                            break block42;
                        }
                        case 2: {
                            fu.k();
                            if (var1_1 /* !! */ .b < this[var1_1 /* !! */ .a].length && this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() > 0) {
                                var2_16 = new ah();
                                var2_16.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .g, fu.X - 96, fu.Y - 23 - fu.r.b * ey.c - 16, -1, 90);
                                fu.s = var2_16;
                            }
                            ey.a(51, 2, fu.q.d);
                            break block42;
                        }
                        case 3: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_17 = new ah();
                            var2_17.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .g, 3, 60, 5, 90);
                            fu.s = var2_17;
                            break block42;
                        }
                        case 4: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_18 = new ah();
                            var2_18.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .g, fu.X - 93, 45, 5, 90);
                            fu.s = var2_18;
                            break block42;
                        }
                        case 5: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_19 = new ah();
                            var2_19.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .g, fu.X - 93, fu.Y - fu.ab, 2, 90);
                            fu.s = var2_19;
                            break block42;
                        }
                        case 6: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_20 = new ah();
                            var2_20.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .g, fu.Z - 45, fu.Y - fu.ab - 14 - 25, 2, 90);
                            fu.s = var2_20;
                            break block42;
                        }
                        case 7: {
                            fu.k();
                            super.c(this);
                            break block42;
                        }
                        case 8: {
                            if (!fu.E && !f.a) {
                                if (var1_1 /* !! */ .l) break;
                                fu.k();
                                var1_1 /* !! */ .d = null;
                                cn.g.cE = df.cL;
                                var1_1 /* !! */ .f = 0;
                                fu.k();
                                var1_1 /* !! */ .l = true;
                                break block42;
                            }
                            fu.k();
                        }
                    }
                    return;
                }
                case 6: {
                    v34 = this;
                    this = var1_1 /* !! */ ;
                    var1_1 /* !! */  = v34;
                    switch (v34.b) {
                        case 0: 
                        case 1: {
                            super.c(this);
                            break block42;
                        }
                        case 2: {
                            fu.k();
                            var3_31 = this;
                            var2_21 = var1_1 /* !! */ ;
                            if (var1_1 /* !! */ .b >= var3_31[var2_21.a].length || var3_31[var2_21.a][var2_21.b].length() <= 0) break;
                            var2_21.d = new eo();
                            var2_21.d.a = 3;
                            var2_21.d.b = fu.Y - fu.ab - 14;
                            var2_21.d.e = 80;
                            var2_21.j = o.i.a(var3_31[var2_21.a][var2_21.b], var2_21.d.e);
                            var2_21.d.f = var2_21.j.length * fu.ac;
                            var2_21.d.o = 2;
                            var2_21.d.m = 1;
                            var2_21.d.p = 1;
                        }
                    }
                    return;
                }
                case 7: {
                    v35 = this;
                    this = var1_1 /* !! */ ;
                    var1_1 /* !! */  = v35;
                    switch (v35.b) {
                        case 0: {
                            fu.k();
                            super.a(2, this);
                            break block42;
                        }
                        case 1: 
                        case 2: 
                        case 3: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_22 = new ah();
                            var3_32 = 20;
                            if (fu.B) {
                                var3_32 = 24;
                            }
                            v36 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v37 = var1_1 /* !! */ .g;
                            v38 = fm.g().L + fm.S / 2;
                            v39 = var3_32 * df.gq.length;
                            fm.g();
                            var2_22.a(v36, v37, v38, v39 + fu.Y / 5 + fm.aM + 20, 5, 90);
                            fu.s = var2_22;
                            break block42;
                        }
                        case 4: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_23 = new ah();
                            var3_33 = 20;
                            if (fu.B) {
                                var3_33 = 24;
                            }
                            v40 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v41 = var1_1 /* !! */ .g;
                            v42 = fm.g().L + fm.S / 2;
                            v43 = var3_33 * df.gq.length;
                            fm.g();
                            var2_23.a(v40, v41, v42, v43 + fu.Y / 5 + fm.aM, 2, 90);
                            fu.s = var2_23;
                            break block42;
                        }
                        case 5: 
                        case 7: 
                        case 8: {
                            fu.k();
                            if (var1_1 /* !! */ .b >= this[var1_1 /* !! */ .a].length || this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() <= 0) break;
                            var2_24 = new ah();
                            v44 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                            v45 = var1_1 /* !! */ .g;
                            fm.g();
                            var2_24.a(v44, v45, fu.Z - 45, 0 + fu.Y / 5 + (fm.aM << 1) + 22, 6, 90);
                            fu.s = var2_24;
                            break block42;
                        }
                        case 6: {
                            fu.k();
                            if (var1_1 /* !! */ .b < this[var1_1 /* !! */ .a].length && this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() > 0) {
                                var2_25 = fm.g().L + fm.S / 4 + 30;
                                fm.g();
                                var3_34 = 0 + fu.ac + fu.Y / 5 + 4 + (fu.B != false ? 4 : 0);
                                var1_1 /* !! */ .d = new eo();
                                var1_1 /* !! */ .d.a = var2_25;
                                var1_1 /* !! */ .d.e = 80;
                                var1_1 /* !! */ .j = o.i.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .d.e);
                                var1_1 /* !! */ .d.f = var1_1 /* !! */ .j.length * fu.ac;
                                var1_1 /* !! */ .d.b = var3_34;
                                var1_1 /* !! */ .d.o = 2;
                                var1_1 /* !! */ .d.m = 1;
                                var1_1 /* !! */ .d.p = 1;
                            }
                            var1_1 /* !! */ .e = 2;
                            break block42;
                        }
                        case 9: {
                            fu.k();
                            if (var1_1 /* !! */ .b < this[var1_1 /* !! */ .a].length && this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() > 0) {
                                var1_1 /* !! */ .d = new eo();
                                var1_1 /* !! */ .d.a = fm.g().L + fm.aN + fm.aN / 2;
                                var1_1 /* !! */ .d.e = 80;
                                var1_1 /* !! */ .j = o.i.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .d.e);
                                var1_1 /* !! */ .d.f = var1_1 /* !! */ .j.length * fu.ac;
                                v46 = var1_1 /* !! */ .d;
                                fm.g();
                                v46.b = 0 + fu.Y / 5 + fm.aM + fm.aM * 3 + 16 + var1_1 /* !! */ .d.f;
                                var1_1 /* !! */ .d.o = 3;
                                var1_1 /* !! */ .d.m = 1;
                                var1_1 /* !! */ .d.p = 1;
                            }
                            var1_1 /* !! */ .e = -1;
                        }
                    }
                    return;
                }
                case 8: {
                    super.b(var1_1 /* !! */ );
                    return;
                }
                case 9: {
                    v47 = this;
                    this = var1_1 /* !! */ ;
                    var1_1 /* !! */  = v47;
                    switch (v47.b) {
                        case 0: {
                            fu.k();
                            super.c(this);
                            return;
                        }
                        case 1: {
                            fu.k();
                            if (var1_1 /* !! */ .b < this[var1_1 /* !! */ .a].length && this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() > 0) {
                                var1_1 /* !! */ .d = new eo();
                                var1_1 /* !! */ .d.a = fm.g().L + fm.aN + fm.aN / 2;
                                var1_1 /* !! */ .d.e = 80;
                                var1_1 /* !! */ .j = o.i.a(this[var1_1 /* !! */ .a][var1_1 /* !! */ .b], var1_1 /* !! */ .d.e);
                                var1_1 /* !! */ .d.f = var1_1 /* !! */ .j.length * fu.ac;
                                v48 = var1_1 /* !! */ .d;
                                fm.g();
                                v48.b = 0 + fu.Y / 5 + fm.aM * 5 + 16 + var1_1 /* !! */ .d.f;
                                var1_1 /* !! */ .d.o = 3;
                                var1_1 /* !! */ .d.m = 1;
                                var1_1 /* !! */ .d.p = 1;
                            }
                            var1_1 /* !! */ .e = -1;
                            return;
                        }
                        case 2: 
                        case 5: 
                        case 6: {
                            fu.k();
                            if (var1_1 /* !! */ .b < this[var1_1 /* !! */ .a].length && this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() > 0) {
                                var2_26 = new ah();
                                v49 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                                v50 = var1_1 /* !! */ .g;
                                fm.g();
                                var2_26.a(v49, v50, fu.Z - 45, 0 + fu.Y / 5 + (fm.aM << 1) + 22, 6, 90);
                                fu.s = var2_26;
                                return;
                            }
                            break block172;
                        }
                        case 3: {
                            fu.k();
                            if (var1_1 /* !! */ .b < this[var1_1 /* !! */ .a].length && this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() > 0) {
                                var2_27 = new ah();
                                v51 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                                v52 = var1_1 /* !! */ .g;
                                v53 = fm.g().L + fm.aM + fm.S / 4 - 45;
                                fm.g();
                                var2_27.a(v51, v52, v53, 0 + fm.aM + fu.Y / 5 + 22, 5, 90);
                                fu.s = var2_27;
                                return;
                            }
                            break block172;
                        }
                        case 4: {
                            fu.k();
                            if (var1_1 /* !! */ .b < this[var1_1 /* !! */ .a].length && this[var1_1 /* !! */ .a][var1_1 /* !! */ .b].length() > 0) {
                                var2_28 = new ah();
                                v54 = this[var1_1 /* !! */ .a][var1_1 /* !! */ .b];
                                v55 = var1_1 /* !! */ .g;
                                v56 = fm.g().L + fm.aM + fm.S / 4 * 3 - 45;
                                fm.g();
                                var2_28.a(v54, v55, v56, 0 + fm.aM + fu.Y / 5 + 22, 5, 90);
                                fu.s = var2_28;
                                return;
                            }
                            break block172;
                        }
                        case 7: {
                            fu.k();
                            var1_1 /* !! */ .a = -1;
                            var1_1 /* !! */ .b = 0;
                            var1_1 /* !! */ .c();
                        }
                    }
                }
            }
        }
    }

    public final boolean d(int n2, int n3) {
        return this.a == n2 && this.b == n3;
    }

    public final void h() {
        if (this.a >= 0) {
            if (this.c > 0) {
                --this.c;
                if (this.c == 1) {
                    if (fu.s == null && fu.t == null) {
                        this.g();
                    } else {
                        this.c = 20;
                    }
                }
            }
            switch (this.a) {
                case 0: {
                    if (this.b == -4 || this.b == -2) {
                        ++this.f;
                        if (fu.s != null) {
                            fu.k();
                            this.c = -1;
                        }
                        if (cn.g.cN == null && this.f > 10) {
                            ++this.b;
                            this.g();
                        }
                    }
                    if (this.b == -3) {
                        if (fu.s != null) {
                            fu.k();
                        }
                        ++this.f;
                        if (this.f > 60) {
                            ++this.b;
                            this.g();
                            this.f = 0;
                        }
                    }
                    if (this.b != 5 || this.d == null || ak.e(cn.g.aY - this.d.a) >= 10 || ak.e(cn.g.aZ - this.d.b) >= 10) break;
                    this.d = null;
                    this.f();
                    this.g();
                    return;
                }
                case 2: {
                    if (fu.p.a || this.b != 10) break;
                    this.b = 9;
                    return;
                }
                case 5: {
                    if (this.b != 0) break;
                    ++this.f;
                    if (this.f < 20) break;
                    ++this.b;
                    this.g();
                }
            }
        }
    }

    public final void b(bx bx2) {
        if (this.a != 2 && this.a != 3 && this.a != 4 && this.a != 7 && this.a != 8 && (this.a != 9 || this.b == 0) && this.d != null && this.d.m == 0 && this.i != null) {
            this.i.b(fu.aj / 2 % this.i.c, this.d.a, this.d.b, 0, 3, bx2);
        }
    }

    public final void e(bx bx2) {
        if (this.a != 2 && this.a != 3 && this.a != 4 && this.a != 7 && this.a != 8 && (this.a != 9 || this.b == 0) && this.d != null && this.d.m == 1) {
            if (this.d.p == 0) {
                if (this.i != null) {
                    this.i.b(fu.aj / 2 % this.i.c, this.d.a, this.d.b, 0, 3, bx2);
                    return;
                }
            } else if (this.d.p == 1) {
                fc.a(bx2, this.d.a, this.d.b, this.d.e, this.d.f, this.d.o, this.j);
            }
        }
    }

    public final int i() {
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

    public final void a(bx bx2, bw bw2, byte by2) {
        if (this.e != by2 && this.e != -1) {
            return;
        }
        switch (this.a) {
            case 2: {
                if (!(fu.E || f.a || this.b != 4 && this.b != 9)) {
                    return;
                }
                if (this.b != 4 && this.b != 9 || bw2 == null || bw2.u != 4 || bw2.L != 0 || this.d == null) break;
                fu.a(bx2);
                fc.a(bx2, this.d.a, this.d.b, this.d.e, this.d.f, this.d.o, this.j);
                return;
            }
            case 3: {
                if (this.b == 4 && bw2 != null && bw2.u == 3 && bw2.R == 6 && this.d != null) {
                    fu.a(bx2);
                    fc.a(bx2, this.d.a, this.d.b, this.d.e, this.d.f, this.d.o, this.j);
                }
                if (this.b != 8 || this.d == null) break;
                fu.a(bx2);
                fc.a(bx2, this.d.a, this.d.b, this.d.e, this.d.f, this.d.o, this.j);
                return;
            }
            case 4: {
                if (this.b != 9 || this.d == null) break;
                fu.a(bx2);
                fc.a(bx2, this.d.a, this.d.b, this.d.e, this.d.f, this.d.o, this.j);
                return;
            }
            case 7: {
                if (this.b != 6 && this.b != 9 || this.d == null) break;
                fu.a(bx2);
                fc.a(bx2, this.d.a, this.d.b, this.d.e, this.d.f, this.d.o, this.j);
                return;
            }
            case 8: {
                if (this.b != 7 || this.d == null) break;
                fu.a(bx2);
                fc.a(bx2, this.d.a, this.d.b, this.d.e, this.d.f, this.d.o, this.j);
                return;
            }
            case 9: {
                if (this.b != 1 || this.d == null) break;
                fu.a(bx2);
                fc.a(bx2, this.d.a, this.d.b, this.d.e, this.d.f, this.d.o, this.j);
            }
        }
    }

    public static void a(bx bx2, int n2, int n3, int n4, int n5, int n6, String[] stringArray) {
        int n7 = n3 - n5;
        int n8 = n2;
        bx2.a(k[0]);
        bx2.c(n8 - 3, n7, n4 + 6, n5);
        bx2.c(n8, n7 - 3, n4, n5 + 6);
        bx2.a(k[1]);
        bx2.c(n8 - 2, n7 - 2, n4 + 4, n5 + 4);
        bx2.a(cj.e[0], 0, 0, 3, 3, 0, n8 - 3, n7 - 3, 0);
        bx2.a(cj.e[0], 0, 3, 3, 3, 0, n8 + n4, n7 - 3, 0);
        bx2.a(cj.e[0], 0, 9, 3, 3, 0, n8 - 3, n7 + n5, 0);
        bx2.a(cj.e[0], 0, 6, 3, 3, 0, n8 + n4, n7 + n5, 0);
        int n9 = 0;
        while (n9 < stringArray.length) {
            o.i.a(bx2, stringArray[n9], n8 + n4 / 2, n7 + 1 + n9 * fu.ac, 2, false);
            ++n9;
        }
        switch (n6) {
            case 0: {
                bx2.a(cg.ak, n2, n3 + 2 + fu.aj / 2 % 4, 0);
                return;
            }
            case 1: {
                bx2.a(cg.ak, n2 + n4, n3 + 2 + fu.aj / 2 % 4, 24);
                return;
            }
            case 2: {
                if (!(fu.E || f.a || cn.q.a != 8 || cn.q.b != 3 && cn.q.b != 2)) {
                    return;
                }
                bx2.a(cg.ak, n2 + n4 / 2, n3 + 2 + fu.aj / 2 % 4, 17);
                return;
            }
            case 3: {
                bx2.a(cg.ak, 0, 0, 12, 16, 1, n2, n3 - n5 - 20 + 2 + fu.aj / 2 % 4, 0);
                return;
            }
            case 4: {
                bx2.a(cg.ak, 0, 0, 12, 16, 1, n2 + n4, n3 - n5 - 20 + 2 + fu.aj / 2 % 4, 24);
                return;
            }
            case 5: {
                bx2.a(cg.ak, 0, 0, 12, 16, 1, n2 + n4 / 2, n3 - n5 - 20 + 2 + fu.aj / 2 % 4, 17);
                return;
            }
            case 7: {
                bx2.a(cg.ak, 0, 0, 12, 16, 5, n2 + fu.aj / 2 % 4, n3 - n5 / 2, 10);
                return;
            }
            case 8: {
                bx2.a(cg.ak, 0, 0, 12, 16, 4, n2 + n4 + 1 + fu.aj / 2 % 4, n3 - n5 / 2, 6);
            }
        }
    }

    private void a(String[][] object) {
        switch (((fc)object2).b) {
            case -5: {
                return;
            }
            case -4: {
                ((fc)object2).f = 0;
                Object object2 = new ByteArrayOutputStream();
                object = new DataOutputStream((OutputStream)object2);
                try {
                    ((DataOutputStream)object).writeByte(0);
                    ak.a((byte)2, ((ByteArrayOutputStream)object2).toByteArray());
                    ((FilterOutputStream)object).close();
                }
                catch (Exception exception) {}
                bq.m = true;
                cn.g.cN = null;
                cn.g.N();
                cn.g.bf = cn.g.aY;
                cn.g.bg = cn.g.aZ;
                cn.g.cl = 0;
                cn.g.cm = 0;
                cn.g.cN = fu.c.a(10, 16, cn.g.aY / cs.l, cn.g.aZ / cs.l, 40);
                return;
            }
            case -3: {
                bq.m = true;
                cn.g.cN = null;
                cn.g.N();
                cn.g.cG = 2;
                cn.g.cE = "...";
                ((fc)object2).f = 0;
                return;
            }
            case -2: {
                ((fc)object2).f = 0;
                bq.m = true;
                cn.g.N();
                cn.g.bf = cn.g.aY;
                cn.g.bg = cn.g.aZ;
                cn.g.cl = 0;
                cn.g.cm = 0;
                cn.g.cN = fu.c.a(24 + ak.g(3), 21 + ak.g(3), cn.g.aY / cs.l, cn.g.aZ / cs.l, 40);
                return;
            }
            case -1: {
                object = new et("MainHelp menu");
                ((et)object).a(((fc)object2).h);
                Object object2 = new bt(df.gc, 1, (cg)object2);
                ((et)object).a(object2);
                fu.a(df.dh, (et)object);
                return;
            }
            case 4: {
                int n2;
                int n3;
                int n4;
                if (bq.m) {
                    bq.m = false;
                }
                if (!bq.n) {
                    bq.n = true;
                }
                if (((fc)object2).b < object[((fc)object2).a].length && ((String)object[((fc)object2).a][((fc)object2).b]).length() > 0) {
                    n4 = fu.X - 30;
                    if (n4 > 200) {
                        n4 = 200;
                    }
                    n3 = fu.Z - n4 / 2;
                    n2 = fu.Y - (fu.ab << 1);
                    ah ah2 = new ah();
                    ah2.a((String)object[((fc)object2).a][((fc)object2).b], ((fc)object2).g, n3, n2, -1, n4);
                    fu.s = ah2;
                }
                n4 = 80;
                n3 = 0;
                n2 = 0;
                do {
                    ++n3;
                    int n5 = cn.g.aY + ak.b(40, n4);
                    int n6 = cn.g.aZ + ak.b(40, n4);
                    int n7 = fu.q.a(n5, n6);
                    if (cn.e(n5, n6) && n7 != -1 && n7 != 1) {
                        n2 = 1;
                        ((fc)object2).d = new eo();
                        ((fc)object2).d.a = n5;
                        ((fc)object2).d.b = n6;
                        ((fc)object2).d.m = 0;
                        ((fc)object2).d.p = 0;
                        ((fc)object2).i = cf.p;
                    }
                    if (n3 <= 10) continue;
                    n4 += 10;
                    n3 = 0;
                } while (n2 == 0);
                return;
            }
            case 5: {
                fu.k();
                return;
            }
        }
        fu.k();
        ((fc)object2).c((String[][])object);
    }

    private void b(String[][] stringArray) {
        switch (this.b) {
            case 0: {
                if (!fu.E && !f.a) {
                    fu.k();
                    this.a(3, stringArray);
                    fu.v.a = 3;
                    return;
                }
                fu.k();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                ah ah2 = new ah();
                String string = stringArray[this.a][this.b];
                fm.g();
                ah2.a(string, this.g, fu.Z - 45, 0 + fu.Y / 5 + (fm.aM << 1) + 22, 6, 90);
                fu.s = ah2;
                return;
            }
            case 4: {
                if (!fu.E && !f.a) {
                    fu.k();
                    this.a = -1;
                    this.b = 0;
                    this.c();
                    return;
                }
                fu.k();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                ah ah3 = new ah();
                String string = stringArray[this.a][this.b];
                fm.g();
                ah3.a(string, this.g, fu.Z - 45, 0 + fu.Y / 5 + (fm.aM << 1) + 22, 6, 90);
                fu.s = ah3;
                return;
            }
            case 5: 
            case 6: 
            case 8: 
            case 9: {
                fu.k();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                ah ah4 = new ah();
                String string = stringArray[this.a][this.b];
                fm.g();
                ah4.a(string, this.g, fu.Z - 45, 0 + fu.Y / 5 + (fm.aM << 1) + 22, 6, 90);
                fu.s = ah4;
                return;
            }
            case 1: {
                if (!fu.E && !f.a) {
                    fu.k();
                    this.a(4, stringArray);
                    fu.v.a = 4;
                    return;
                }
                fu.k();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                ah ah5 = new ah();
                String string = stringArray[this.a][this.b];
                int n2 = fm.g().L + fm.aN + fm.S / 2 + fm.S / 8;
                fm.g();
                ah5.a(string, this.g, n2, 0 + fu.Y / 5 + fm.aM + fm.T / 2, 7, 90);
                fu.s = ah5;
                return;
            }
            case 2: {
                if (!fu.E && !f.a) {
                    fu.k();
                    if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                    ah ah6 = new ah();
                    String string = stringArray[this.a][this.b];
                    int n3 = fm.g().L + fm.aN + fm.S / 2 + fm.S / 8;
                    fm.g();
                    ah6.a(string, this.g, n3, 0 + fu.Y / 5 + fm.aM + fm.T / 2, 2, 90);
                    fu.s = ah6;
                    return;
                }
                fu.k();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                ah ah7 = new ah();
                String string = stringArray[this.a][this.b];
                int n4 = fm.g().L + fm.aN + fm.S / 2 + fm.S / 8;
                fm.g();
                ah7.a(string, this.g, n4, 0 + fu.Y / 5 + fm.aM + fm.T / 2, 7, 90);
                fu.s = ah7;
                return;
            }
            case 3: {
                if (!fu.E && !f.a) {
                    fu.k();
                    if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                    ah ah8 = new ah();
                    String string = stringArray[this.a][this.b];
                    int n5 = fm.g().L + fm.aN + fm.S / 4 * 3;
                    fm.g();
                    ah8.a(string, this.g, n5, 0 + fu.Y / 5 + fm.aM + fm.T / 2, 2, 90);
                    fu.s = ah8;
                    return;
                }
                fu.k();
                if (this.b >= stringArray[this.a].length || stringArray[this.a][this.b].length() <= 0) break;
                ah ah9 = new ah();
                String string = stringArray[this.a][this.b];
                int n6 = fm.g().L + fm.aN + fm.S / 4 * 3;
                fm.g();
                ah9.a(string, this.g, n6, 0 + fu.Y / 5 + fm.aM + fm.T / 2, 8, 90);
                fu.s = ah9;
                return;
            }
            case 7: {
                fu.k();
                if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
                    this.d = new eo();
                    this.d.a = fm.g().L + fm.aN + fm.aN / 2 + fm.S / 8 * 3;
                    this.d.e = 80;
                    this.j = o.i.a(stringArray[this.a][this.b], this.d.e);
                    this.d.f = this.j.length * fu.ac;
                    fm.g();
                    this.d.b = 0 + fu.Y / 5 + fm.aM;
                    this.d.o = -1;
                    this.d.m = 1;
                    this.d.p = 1;
                }
                this.e = 3;
                return;
            }
            case 10: {
                fu.k();
            }
        }
    }

    private void c(String[][] stringArray) {
        if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
            int n2 = fu.X - 30;
            if (n2 > 200) {
                n2 = 200;
            }
            int n3 = fu.Z - n2 / 2;
            int n4 = fu.Y - (fu.ab << 1);
            ah ah2 = new ah();
            ah2.a(stringArray[this.a][this.b], this.g, n3, n4, -1, n2);
            fu.s = ah2;
        }
    }

    private void a(int n2, String[][] stringArray) {
        fu.k();
        if (this.b < stringArray[this.a].length && stringArray[this.a][this.b].length() > 0) {
            ah ah2 = new ah();
            String string = stringArray[this.a][this.b];
            int n3 = fm.g().L + fm.aN + fm.aN / 2;
            fm.g();
            ah2.a(string, this.g, n3, 0 + fu.Y / 5 + fm.aM + 16 + n2 * fm.aM, 3, 90);
            fu.s = ah2;
        }
    }
}

