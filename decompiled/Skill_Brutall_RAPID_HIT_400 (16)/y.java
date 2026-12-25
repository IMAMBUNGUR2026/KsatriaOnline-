/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.InputStream;

public final class y
extends fm {
    private static int[][] b;
    private int c = 22;
    private int d;
    private int e;
    private bt f;
    private bt g;
    private bt h;
    private bt i;
    private bt j;
    private bt k;
    private dz l;
    private bp m;
    private et n;
    public static et a;
    private boolean o = false;
    private et p = new et();
    private int[] q;
    private int r;
    private int s;

    static {
        a = new et("TabSkillsNew vecPaintSkill");
    }

    public y(String string) {
        int[] nArray = new int[21];
        nArray[0] = 1;
        nArray[19] = -1;
        nArray[20] = -1;
        this.q = nArray;
        this.r = 4;
        this.K = (byte)3;
        this.X = string;
        this.V = this.L + fm.aM + fm.aN * 3 + fm.S % 8 / 2;
        this.W = 0 + fu.Y / 5 + fm.aM;
        b = dx.a(bq.f, 2);
        int n2 = this.W + fm.aM / 2 + fu.ac;
        int n3 = 0;
        while (n3 < bq.f) {
            if (n3 == 0) {
                y.b[n3][0] = this.V + fm.S / 2;
                y.b[n3][1] = n2;
                n2 += this.c << 1;
            } else {
                y.b[n3][1] = n2;
                if (n3 % 2 == 1) {
                    y.b[n3][0] = this.V + fm.S / 4;
                } else {
                    y.b[n3][0] = this.V + fm.S / 4 * 3;
                    n2 += this.c << 1;
                }
            }
            ++n3;
        }
        this.b();
        this.aT = new bt(df.ag, -1, this);
        if (fu.B) {
            this.aT.a = df.aa;
        }
        this.f = new bt(df.aC, 0, this);
        this.g = new bt(df.aD, 1, this);
        this.h = new bt(df.aD, 2, this);
        this.i = new bt(df.aR, 3, this);
        this.j = new bt(df.Z, 5, this);
        this.k = new bt(df.fy, 6, this);
        this.s = fm.S / 8;
        this.p.d();
    }

    public final void b() {
        fm.bi = 0;
        int n2 = b[bq.f - 1][1] - this.W + this.c - fm.T + 5;
        p.e.a(0, n2, 0, 0);
        this.m = new bp(this.V, this.W + fu.ac + 2, fm.S, fm.T - fu.ac - 2, 0, 0, p.e.f);
        if (!fu.B) {
            this.Z = this.aT;
            this.aa = this.j;
        }
        this.d = fu.B ? -1 : 0;
        this.aY = null;
    }

    public final void c() {
        if (this.o) {
            y.f();
            this.o = false;
        }
        fm.bi = 0;
        fm.aO = 0;
        this.d = fu.B ? -1 : 0;
        super.c();
    }

    public final void a(int n2, int n3) {
        if ((this.d == -1 || this.d > a.c() - 1) && n2 != -1) {
            return;
        }
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                ew ew2 = (ew)a.a(this.d);
                if (ew2.i > cn.g.by) {
                    fu.a(df.ca);
                    return;
                }
                if (bq.u == 1) {
                    fu.c(String.valueOf(df.aQ) + ew2.c, this.h);
                    break;
                }
                if (bq.u <= 0) break;
                int n4 = bq.u;
                if (n4 > 10 - bq.I[ew2.b]) {
                    n4 = 10 - bq.I[ew2.b];
                }
                this.l = new dz();
                this.l.a(String.valueOf(df.aO) + ew2.c + " (" + df.aP + n4 + ")", this.g, true, df.ds);
                fu.s = this.l;
                break;
            }
            case 1: {
                short s2 = 0;
                try {
                    s2 = Short.parseShort(this.l.a.j());
                }
                catch (Exception exception) {
                    s2 = 0;
                }
                if (s2 < 1) {
                    return;
                }
                q.a().a((byte)1, (byte)((ew)y.a.a((int)this.d)).b, s2);
                if (cn.q.d(8, 7)) {
                    ++cn.q.b;
                    cn.q.g();
                    break;
                }
                fu.j();
                break;
            }
            case 2: {
                fu.j();
                q.a().a((byte)1, (byte)((ew)y.a.a((int)this.d)).b, (short)1);
                if (cn.q.d(8, 7)) {
                    ++cn.q.b;
                    cn.q.g();
                }
                fm.bi = 0;
                break;
            }
            case 3: {
                et et2 = new et("TabSkillsNew menu");
                int n5 = 0;
                while (n5 < 5) {
                    bt bt2 = null;
                    bt2 = !fu.B ? (fj.h ? new bt(String.valueOf(df.ah) + cf.A[n5], 4, n5, (cg)this) : new bt(String.valueOf(df.ah) + cf.z[n5], 4, n5, (cg)this)) : new bt(String.valueOf(df.cf) + (n5 + 1), 4, n5, (cg)this);
                    et2.a(bt2);
                    ++n5;
                }
                fu.p.a(et2, 2, df.aR, false, null);
                break;
            }
            case 4: {
                ew ew3 = (ew)a.a(this.d);
                bq.w[bq.d][n3].a(ew3.b, 0, (byte)0);
                if (fu.B) {
                    y.f();
                    break;
                }
                this.o = true;
                break;
            }
            case 5: {
                if (this.d == -1) {
                    return;
                }
                new et("TabSkillsNew vecmenu");
                et et3 = null;
                et3 = this.h();
                if (et3 == null || et3.c() <= 0) break;
                fu.p.a(et3, 2, df.bC, false, null);
                break;
            }
            case 6: {
                q.a().c((byte)2, (byte)((ew)y.a.a((int)this.d)).b);
                this.p.d();
            }
        }
        super.a(n2, n3);
    }

    public final void a(et et2) {
        b = null;
        this.V = this.L + fm.aM + fm.aN * 3 + fm.S % 8 / 2;
        this.W = 0 + fu.Y / 5 + fm.aM;
        b = dx.a(bq.f, 2);
        int n2 = this.W + fm.aM / 2 + fu.ac;
        int n3 = 0;
        while (n3 < et2.c()) {
            ew ew2 = (ew)et2.a(n3);
            if (ew2 != null) {
                if (n3 == 0) {
                    y.b[n3][0] = this.V + fm.S / 2;
                    y.b[n3][1] = n2;
                    n2 += this.c << 1;
                } else {
                    y.b[n3][1] = n2;
                    if (ew2.l == 0) {
                        y.b[n3][0] = this.V + fm.S / 4;
                    } else if (ew2.l == 1) {
                        y.b[n3][0] = this.V + fm.S / 4 * 3;
                        if (n3 < et2.c() - 2) {
                            n2 += this.c << 1;
                        }
                    }
                }
            }
            ++n3;
        }
    }

    public final void a(bx bx2) {
        Object object;
        o.j.a(bx2, String.valueOf(df.an) + bq.u, this.V + 2, this.W + 3, 0, true);
        bx2.d(this.V, this.W + fu.ac + 2, fm.S, fm.T - 2 - fu.ac);
        bx2.a(0, -p.e.b);
        int n2 = 0;
        while (n2 < a.c()) {
            int n3 = n2;
            bx bx3 = bx2;
            object = this;
            bx3.a(fm.bf[6]);
            if (((y)object).q[n3] == 0) {
                bx3.c(b[n3][0], b[n3][1] + ((y)object).c, 1, (((y)object).r << 1) + ((y)object).c);
            } else if (((y)object).q[n3] == 1) {
                bx3.c(b[n3][0], b[n3][1] + ((y)object).c, 1, ((y)object).c / 2);
                bx3.c(b[n3][0] - 2 * ((y)object).s, b[n3][1] + ((y)object).c + ((y)object).c / 2, (((y)object).s << 2) + 1, 1);
                bx3.c(b[n3][0] - 2 * ((y)object).s, b[n3][1] + ((y)object).c + ((y)object).c / 2 + 1, 1, ((y)object).c / 2);
                bx3.c(b[n3][0] + 2 * ((y)object).s, b[n3][1] + ((y)object).c + ((y)object).c / 2 + 1, 1, ((y)object).c / 2);
            } else if (((y)object).q[n3] == 2) {
                bx3.c(b[n3][0], b[n3][1] + ((y)object).c, 1, ((y)object).r / 2);
                bx3.c(b[n3][0] - ((y)object).s, b[n3][1] + ((y)object).c + ((y)object).r / 2, (((y)object).s << 1) + 1, 1);
                bx3.c(b[n3][0] - ((y)object).s, b[n3][1] + ((y)object).c + ((y)object).r / 2 + 1, 1, ((y)object).r / 2 + 4);
                bx3.c(b[n3][0] + ((y)object).s, b[n3][1] + ((y)object).c + ((y)object).r / 2 + 1, 1, ((y)object).r / 2 + 4);
            }
            object = (ew)a.a(n2);
            if (object != null) {
                ((ew)object).a(bx2, b[n2][0], b[n2][1] + this.c / 2, 3);
                if (n2 == this.d && fm.aO == 1) {
                    bx2.a(cg.ax, b[n2][0] - this.c / 2 - 2, b[n2][1] - 2, 0);
                }
                if (((ew)object).i > cn.g.by) {
                    bx2.a(cg.am, 0, 0, 20, 20, 0, b[n2][0], b[n2][1] + this.c / 2, 3);
                }
                if (n2 != 0) {
                    cg.a(bx2, String.valueOf(bq.I[((ew)object).b]), b[n2][0] + this.c / 2 + 4, b[n2][1] + this.c / 2 - 12, 0);
                    if (bq.J[((ew)object).b] > 0) {
                        cg.a(bx2, "+" + bq.J[((ew)object).b], b[n2][0] + this.c / 2 + 4, b[n2][1] + this.c - 12, 0, (byte)1);
                    }
                }
            }
            ++n2;
        }
        n2 = 0;
        while (n2 < this.p.c()) {
            object = (dy)this.p.a(n2);
            ((dy)object).a(bx2);
            ++n2;
        }
        if ((!fu.p.a && fu.s == null || fm.aU > 0) && fm.aO == 1 && fm.bi > fm.aX) {
            this.a(bx2, false);
            if (this.n != null) {
                n2 = 0;
                while (n2 < this.n.c()) {
                    object = (bt)this.n.a(n2);
                    ((bt)object).a(bx2, ((bt)object).h, ((bt)object).i);
                    ++n2;
                }
            }
        }
    }

    public final void a() {
        block25: {
            try {
                Object object;
                int n2 = 0;
                while (n2 < this.p.c()) {
                    object = (dy)this.p.a(n2);
                    ((dy)object).a();
                    if (((dy)object).y) {
                        this.p.d(object);
                    }
                    ++n2;
                }
                if (fm.aO == 1) {
                    if (this.aY != null) {
                        this.aY.c();
                    }
                    if (fm.bi < fm.aX + 2 && ++fm.bi == fm.aX) {
                        y y2 = this;
                        if (y2.d >= bq.H.length || y2.d == -1) {
                            fm.bi = 0;
                        } else {
                            object = (ew)a.a(y2.d);
                            if (object == null) {
                                y2.bj = null;
                                y2.bl = null;
                                y2.aY = null;
                            } else {
                                y2.bp = ((ew)object).c;
                                if (bq.I[((ew)object).b] > 0) {
                                    y2.bp = String.valueOf(y2.bp) + " Lv" + (bq.I[((ew)object).b] + bq.J[((ew)object).b]);
                                }
                                y2.bj = ((ew)object).a();
                                y2.bl = null;
                                y2.aY = null;
                                if (fm.aU > 0) {
                                    int n3 = y2.bj.length;
                                    if (n3 * fu.ac > fm.U - y2.e) {
                                        y2.aY = new bp(fm.aV, fm.aW, fm.aU, fm.U, 0, 0, n3 * fu.ac - (fm.U - y2.e));
                                    } else if (fu.B) {
                                        y2.aY = new bp(fm.aV, fm.aW, fm.aU, fm.U - y2.e, 0, 0, 0);
                                    }
                                    y2.i();
                                } else {
                                    int n4 = b[y2.d][0];
                                    y2.bs = n4 - 45;
                                    if (y2.bs < 2) {
                                        y2.bs = 2;
                                    } else if (y2.bs + 92 > fu.X) {
                                        y2.bs = fu.X - 92;
                                    }
                                    y2.bq = 130;
                                    n4 = b[y2.d][1] - p.e.b;
                                    y2.bt = n4 < y2.W + fm.T / 2 ? n4 + y2.c + 2 + p.e.b : n4 + 1 - fu.ac * (y2.bj.length + 1) - y2.c / 2 + p.e.b;
                                    if (y2.bt - p.e.b + (y2.bj.length + 1) * fu.ac + 8 > fu.Y - fu.ab) {
                                        y2.bt = fu.Y - fu.ab - ((y2.bj.length + 1) * fu.ac + 8 - p.e.b);
                                    }
                                    if (y2.bt < p.e.b) {
                                        y2.bt = p.e.b;
                                    }
                                    if ((n4 = y2.bj.length) * fu.ac > fm.U) {
                                        y2.aY = new bp(y2.bs, y2.bt, y2.bq, fm.U, 0, 0, n4 * fu.ac - fm.U);
                                    }
                                }
                            }
                        }
                    }
                    if (fu.B) {
                        this.m.c();
                        return;
                    }
                    p.e.a();
                    if (this.bt < p.e.b + 4) {
                        this.bt = p.e.b + 4;
                        return;
                    }
                    break block25;
                }
                fm.bi = 0;
                return;
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void d() {
        super.d();
        if (fm.aO == 1) {
            int n2 = this.d;
            if (fu.am[2] || fu.am[8] || fu.am[4] || fu.am[6]) {
                ev.g = 10;
                if (this.d == -1) {
                    fu.m();
                    this.d = 0;
                    return;
                }
            }
            if (this.aY != null) {
                if (fu.am[2]) {
                    this.aY.e = this.aY.e > 0 ? (this.aY.e -= fu.ac) : 0;
                    fu.d(2);
                } else if (fu.am[8]) {
                    this.aY.e = this.aY.e < this.aY.g ? (this.aY.e += fu.ac) : this.aY.g;
                    fu.d(8);
                }
            } else if (fu.am[2]) {
                this.d -= 2;
                if (this.d < 0) {
                    this.d = 0;
                }
                ev.g = 10;
                fu.d(2);
            } else if (fu.am[8]) {
                ev.g = 10;
                this.d += 2;
                if (this.d > a.c() - 1) {
                    this.d = a.c() - 1;
                }
                fu.d(8);
            }
            if (fu.am[4]) {
                ev.g = 10;
                if (this.d % 2 == 1 || this.d == 0) {
                    fm.aO = 0;
                    this.d = 0;
                } else {
                    --this.d;
                }
                fu.d(4);
            } else if (fu.am[6]) {
                ev.g = 10;
                if (this.d < a.c() - 1) {
                    ++this.d;
                }
                fu.d(6);
            }
            if (this.d < 0) {
                this.d = -1;
                return;
            }
            this.d = cg.a(this.d, a.c() - 1, false);
            ew ew2 = null;
            if (this.d != n2 && this.d >= 0 && this.d <= a.c() - 1) {
                this.aY = null;
                this.i();
                fm.bi = 0;
                p.e.a(0, b[this.d][1] - this.W - fm.T / 2);
                ew2 = (ew)a.a(this.d);
            }
            if (!fu.B && ew2 != null) {
                if (this.aa == null) {
                    if (ew2.i <= cn.g.by && (bq.I[ew2.b] != 0 || bq.u > 0)) {
                        this.aa = this.j;
                        return;
                    }
                } else if (ew2.i > cn.g.by || bq.I[ew2.b] == 0 && bq.u == 0) {
                    this.aa = null;
                }
            }
        }
    }

    public final void e() {
        Object object;
        int n2 = 0;
        if (this.aY != null && fu.c(this.aY.c, this.aY.d, this.aY.a, this.aY.b)) {
            this.aY.a();
            n2 = 1;
        }
        if (fu.B && n2 == 0) {
            this.m.a();
            p.e.b = this.m.f;
        }
        if (fu.b(this.V, this.W, fm.S, fm.T) && n2 == 0) {
            n2 = 0;
            while (n2 < b.length) {
                if (fu.c(b[n2][0] - this.c / 2 - 2, b[n2][1] - 2 - p.e.b, this.c + 4, this.c + 4)) {
                    if (n2 != this.d) {
                        this.aY = null;
                        this.d = n2;
                        fm.bi = 0;
                    } else if (fm.aU == 0) {
                        if (this.d == -1) {
                            return;
                        }
                        new et("TabSkillsNew vecmenu2");
                        object = null;
                        object = this.h();
                        if (object != null && ((et)object).c() > 0) {
                            fu.p.a((et)object, 2, df.bC, false, null);
                        }
                    }
                    fu.T = false;
                    this.i();
                    break;
                }
                ++n2;
            }
            if (fm.aU == 0) {
                fm.bi = 0;
            }
            fu.T = false;
        }
        if (this.n != null && fm.aO == 1 && fm.bi > fm.aX) {
            n2 = 0;
            while (n2 < this.n.c()) {
                object = (bt)this.n.a(n2);
                ((bt)object).b();
                ++n2;
            }
        }
        super.e();
    }

    private et h() {
        et et2 = new et("TabSkillsNew menu2");
        ew ew2 = null;
        ew2 = (ew)a.a(this.d);
        if (this.d < 0 && this.d >= a.c()) {
            return et2;
        }
        if (bq.u > 0 && this.d > 0 && bq.I[ew2.b] < 10 && cn.g.by >= ew2.i) {
            et2.a(this.f);
        }
        if (ew2.e != 2 && bq.I[ew2.b] > 0) {
            if (et2.c() == 0 && fm.aU == 0) {
                this.i.a();
                return null;
            }
            et2.a(this.i);
        }
        et2.a(this.k);
        this.e = (et2.c() + 1) / 2 * bt.k;
        return et2;
    }

    public static void f() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            int n2 = 0;
            while (n2 < bq.w.length) {
                int n3 = 0;
                while (n3 < bq.w[0].length) {
                    ao ao2 = bq.w[n2][n3];
                    dataOutputStream.writeShort(ao2.a);
                    dataOutputStream.writeByte(ao2.b);
                    dataOutputStream.writeByte(ao2.c);
                    ++n3;
                }
                ++n2;
            }
            ak.a((byte)0, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    private void i() {
        if (fm.aU > 0 && fu.B && this.d >= 0) {
            this.n = this.h();
            this.b(this.n);
        }
    }

    /*
     * Unable to fully structure code
     */
    public static void a(byte[] var0) {
        if (var0 == null) {
            var0_1 = 0;
            while (var0_1 < bq.w[0].length) {
                bq.w[0][var0_1] = new ao();
                bq.w[1][var0_1] = new ao();
                bq.w[2][var0_1] = new ao();
                if (var0_1 == 2) {
                    bq.w[0][var0_1].a(0, 0, (byte)0);
                    bq.w[1][var0_1].a(0, 0, (byte)0);
                    bq.w[2][var0_1].a(0, 0, (byte)0);
                } else {
                    bq.w[0][var0_1].a(0, ao.d, (byte)0);
                    bq.w[1][var0_1].a(0, ao.d, (byte)0);
                    bq.w[2][var0_1].a(0, ao.d, (byte)0);
                }
                ++var0_1;
            }
            if (cn.g.by > 1) {
                j.a((byte)1, false);
                j.a((byte)0, false);
            }
            return;
        }
        var0 = new ByteArrayInputStream((byte[])var0);
        var0 = new DataInputStream((InputStream)var0);
        try {
            var1_2 = 0;
            while (var1_2 < bq.w.length) {
                var2_3 = 0;
                while (var2_3 < bq.w[0].length) {
                    bq.w[var1_2][var2_3] = new ao();
                    bq.w[var1_2][var2_3].a(var0.readShort(), var0.readByte(), var0.readByte());
                    ++var2_3;
                }
                ++var1_2;
            }
            return;
        }
        catch (Exception v0) {
            var2_4 = 0;
            ** while (var2_4 < bq.w[0].length)
        }
lbl-1000:
        // 1 sources

        {
            bq.w[0][var2_4] = new ao();
            bq.w[1][var2_4] = new ao();
            bq.w[2][var2_4] = new ao();
            if (var2_4 == 2) {
                bq.w[0][var2_4].a(0, 0, (byte)0);
                bq.w[1][var2_4].a(0, 0, (byte)0);
                bq.w[2][var2_4].a(0, 0, (byte)0);
            } else {
                bq.w[0][var2_4].a(0, ao.d, (byte)0);
                bq.w[1][var2_4].a(0, ao.d, (byte)0);
                bq.w[2][var2_4].a(0, ao.d, (byte)0);
            }
            ++var2_4;
            continue;
        }
lbl51:
        // 1 sources

        if (cn.g.by > 1) {
            j.a((byte)1, false);
            j.a((byte)0, false);
        }
    }
}

