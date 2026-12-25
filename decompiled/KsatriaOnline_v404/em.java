/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public class em
extends dw {
    public static int[][] aQ;
    int aR = 22;
    int aS;
    int aT;
    en aU;
    en aV;
    en aW;
    en aX;
    en aY;
    en aZ;
    ds ba;
    dt bb;
    t bc;
    public static t bd;
    boolean be = false;
    public t bf = new t();
    int[] bg = new int[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, -1, -1};
    int bh = 4;
    int bi;

    public em(String string) {
        this.a = (byte)3;
        this.Z = string;
        this.X = this.D + dw.aa + dw.ab * 3 + dw.U % 8 / 2;
        this.Y = this.E + eq.af / 5 + dw.aa;
        aQ = s.a(cl.f, 2);
        int n2 = this.Y + dw.aa / 2 + eq.aj;
        for (int i2 = 0; i2 < cl.f; ++i2) {
            if (i2 == 0) {
                em.aQ[i2][0] = this.X + dw.U / 2;
                em.aQ[i2][1] = n2;
                n2 += this.aR * 2;
                continue;
            }
            em.aQ[i2][1] = n2;
            if (i2 % 2 == 1) {
                em.aQ[i2][0] = this.X + dw.U / 4;
                continue;
            }
            em.aQ[i2][0] = this.X + dw.U / 4 * 3;
            n2 += this.aR * 2;
        }
        this.b();
        this.ak = new en(fq.al, -1, this);
        if (eq.I) {
            this.ak.a = fq.ac;
        }
        this.aU = new en(fq.aL, 0, this);
        this.aV = new en(fq.aM, 1, this);
        this.aW = new en(fq.aM, 2, this);
        this.aX = new en(fq.ba, 3, this);
        this.aY = new en(fq.ab, 5, this);
        this.aZ = new en(fq.gy, 6, this);
        this.bi = dw.U / 8;
        this.bf.b();
    }

    public void b() {
        dw.aC = 0;
        int n2 = aQ[cl.f - 1][1] - this.Y + this.aR - dw.V + 5;
        de.aX.a(0, n2, 0, 0);
        this.bb = new dt(this.X, this.Y + eq.aj + 2, dw.U, dw.V - eq.aj - 2, 0, 0, de.aX.g);
        if (!eq.I) {
            this.gT = this.ak;
            this.gU = this.aY;
        }
        this.aS = eq.I ? -1 : 0;
        this.ap = null;
    }

    public void c() {
        if (this.be) {
            em.j();
            this.be = false;
        }
        dw.aC = 0;
        dw.ac = 0;
        this.aS = eq.I ? -1 : 0;
        super.c();
    }

    public void a(int n2, int n3) {
        if ((this.aS == -1 || this.aS > bd.a() - 1) && n2 != -1) {
            return;
        }
        switch (n2) {
            case -1: {
                this.c();
                break;
            }
            case 0: {
                gb gb2 = (gb)bd.a(this.aS);
                if (gb2.j > cx.g.bM) {
                    eq.a(fq.cD);
                    return;
                }
                if (cl.x == 1) {
                    eq.c(fq.aZ + gb2.c, this.aW);
                    break;
                }
                if (cl.x <= 0) break;
                int n4 = cl.x;
                if (n4 > 10 - cl.N[gb2.b]) {
                    n4 = 10 - cl.N[gb2.b];
                }
                this.ba = new ds();
                this.ba.a(fq.aX + gb2.c + " (" + fq.aY + n4 + ")", this.aV, true, fq.ec);
                eq.x = this.ba;
                break;
            }
            case 1: {
                short s2 = 0;
                try {
                    s2 = Short.parseShort(this.ba.a.l());
                }
                catch (Exception exception) {
                    s2 = 0;
                }
                if (s2 < 1) {
                    return;
                }
                gq.a().a((byte)1, (byte)((gb)em.bd.a((int)this.aS)).b, s2);
                if (cx.s.c_(8, 7)) {
                    ++cx.s.b;
                    cx.s.e();
                    break;
                }
                eq.l();
                break;
            }
            case 2: {
                eq.l();
                gq.a().a((byte)1, (byte)((gb)em.bd.a((int)this.aS)).b, (short)1);
                if (cx.s.c_(8, 7)) {
                    ++cx.s.b;
                    cx.s.e();
                }
                dw.aC = 0;
                break;
            }
            case 3: {
                t t2 = new t("TabSkillsNew menu");
                for (int i2 = 0; i2 < 5; ++i2) {
                    en en2 = null;
                    en2 = !eq.I ? (j.E ? new en(fq.ap + dg.X[i2], 4, i2, (ey)this) : new en(fq.ap + dg.W[i2], 4, i2, (ey)this)) : new en(fq.cI + (i2 + 1), 4, i2, (ey)this);
                    t2.a(en2);
                }
                eq.t.a(t2, 2, fq.ba, false, null);
                break;
            }
            case 4: {
                gb gb3 = (gb)bd.a(this.aS);
                cl.z[cl.d][n3].a(gb3.b, fw.f, (byte)0);
                if (eq.I) {
                    em.j();
                    break;
                }
                this.be = true;
                break;
            }
            case 5: {
                if (this.aS == -1) {
                    return;
                }
                t t3 = new t("TabSkillsNew vecmenu");
                t3 = this.i();
                if (t3 == null || t3.a() <= 0) break;
                eq.t.a(t3, 2, fq.bX, false, null);
                break;
            }
            case 6: {
                gq.a().c((byte)2, (byte)((gb)em.bd.a((int)this.aS)).b);
                this.bf.b();
            }
        }
        super.a(n2, n3);
    }

    public void d(int n2) {
        if (n2 == 0) {
            r.b(27, r.b);
            this.bf.b();
            this.a(11, aQ[this.aS][0], aQ[this.aS][1] + this.aR / 2);
            this.a(69, aQ[this.aS][0], aQ[this.aS][1] + this.aR / 2, 300);
            this.a(69, aQ[this.aS][0], aQ[this.aS][1] + this.aR / 2, 300);
            eq.c(fq.h);
        } else {
            r.b(26, r.b);
            this.bf.b();
            this.a(32, aQ[this.aS][0], aQ[this.aS][1] + this.aR / 2);
            this.a(33, aQ[this.aS][0], aQ[this.aS][1] + this.aR / 2);
            this.a(34, aQ[this.aS][0], aQ[this.aS][1] + this.aR / 2);
            eq.c(fq.g);
        }
    }

    public void a(int n2, int n3, int n4) {
        z z2 = new z(n2, n3, n4);
        this.bf.a(z2);
    }

    public void a(int n2, int n3, int n4, int n5) {
        ac ac2 = new ac(n2, n3, n4, n5, 0, 0);
        this.bf.a(ac2);
    }

    public void b(t t2) {
        aQ = null;
        this.X = this.D + dw.aa + dw.ab * 3 + dw.U % 8 / 2;
        this.Y = this.E + eq.af / 5 + dw.aa;
        aQ = s.a(cl.f, 2);
        int n2 = this.Y + dw.aa / 2 + eq.aj;
        for (int i2 = 0; i2 < t2.a(); ++i2) {
            gb gb2 = (gb)t2.a(i2);
            if (gb2 == null) continue;
            if (i2 == 0) {
                em.aQ[i2][0] = this.X + dw.U / 2;
                em.aQ[i2][1] = n2;
                n2 += this.aR * 2;
                continue;
            }
            em.aQ[i2][1] = n2;
            if (gb2.t == 0) {
                em.aQ[i2][0] = this.X + dw.U / 4;
                continue;
            }
            if (gb2.t != 1) continue;
            em.aQ[i2][0] = this.X + dw.U / 4 * 3;
            if (i2 >= t2.a() - 2) continue;
            n2 += this.aR * 2;
        }
    }

    public void b(n n2) {
        Object object;
        int n3;
        m.x.a(n2, fq.av + cl.x, this.X + 2, this.Y + 3, 0, true);
        n2.a(this.X, this.Y + eq.aj + 2, dw.U, dw.V - 2 - eq.aj);
        n2.e();
        n2.b(this.X, this.Y + eq.aj + 2, dw.U, dw.V - 2 - eq.aj);
        n2.a(0, -de.aX.c);
        for (n3 = 0; n3 < bd.a(); ++n3) {
            this.b(n2, n3);
            object = (gb)bd.a(n3);
            if (object == null) continue;
            ((gb)object).a(n2, aQ[n3][0], aQ[n3][1] + this.aR / 2, 3);
            if (n3 == this.aS && dw.ac == 1) {
                n2.a(ey.hs, aQ[n3][0] - this.aR / 2 - 2, aQ[n3][1] - 2, 0, true);
            }
            if (((gb)object).j > cx.g.bM) {
                n2.a(ey.hh, 0, 0, 20, 20, 0, aQ[n3][0], aQ[n3][1] + this.aR / 2, 3, true);
            }
            if (n3 == 0) continue;
            ey.a(n2, cl.N[((gb)object).b] + "", aQ[n3][0] + this.aR / 2 + 4, aQ[n3][1] + this.aR / 2 - 12, 0);
            if (cl.O[((gb)object).b] <= 0) continue;
            ey.a(n2, "+" + cl.O[((gb)object).b], aQ[n3][0] + this.aR / 2 + 4, aQ[n3][1] + this.aR - 12, 0, (byte)1);
        }
        for (n3 = 0; n3 < this.bf.a(); ++n3) {
            object = (ae)this.bf.a(n3);
            ((ae)object).a(n2);
        }
        n.a(n2);
        n2.d();
        n2.c();
        if ((!eq.t.a && eq.x == null || dw.al > 0) && dw.ac == 1 && dw.aC > dw.ao) {
            this.a(n2, false);
            if (this.bc != null) {
                for (n3 = 0; n3 < this.bc.a(); ++n3) {
                    object = (en)this.bc.a(n3);
                    ((en)object).a(n2, ((en)object).r, ((en)object).s);
                }
            }
        }
    }

    public void b(n n2, int n3) {
        n2.a(dw.ax[6]);
        if (this.bg[n3] == 0) {
            n2.c(aQ[n3][0], aQ[n3][1] + this.aR, 1, this.bh * 2 + this.aR, true);
        } else if (this.bg[n3] == 1) {
            n2.c(aQ[n3][0], aQ[n3][1] + this.aR, 1, this.aR / 2, true);
            n2.c(aQ[n3][0] - 2 * this.bi, aQ[n3][1] + this.aR + this.aR / 2, this.bi * 4 + 1, 1, true);
            n2.c(aQ[n3][0] - 2 * this.bi, aQ[n3][1] + this.aR + this.aR / 2 + 1, 1, this.aR / 2, true);
            n2.c(aQ[n3][0] + 2 * this.bi, aQ[n3][1] + this.aR + this.aR / 2 + 1, 1, this.aR / 2, true);
        } else if (this.bg[n3] == 2) {
            n2.c(aQ[n3][0], aQ[n3][1] + this.aR, 1, this.bh / 2, true);
            n2.c(aQ[n3][0] - this.bi, aQ[n3][1] + this.aR + this.bh / 2, this.bi * 2 + 1, 1, true);
            n2.c(aQ[n3][0] - this.bi, aQ[n3][1] + this.aR + this.bh / 2 + 1, 1, this.bh / 2 + 4, true);
            n2.c(aQ[n3][0] + this.bi, aQ[n3][1] + this.aR + this.bh / 2 + 1, 1, this.bh / 2 + 4, true);
        }
    }

    public void h() {
        try {
            for (int i2 = 0; i2 < this.bf.a(); ++i2) {
                ae ae2 = (ae)this.bf.a(i2);
                ae2.d();
                if (!ae2.dt) continue;
                this.bf.d(ae2);
            }
            if (dw.ac == 1) {
                if (this.ap != null) {
                    this.ap.d();
                }
                if (dw.aC < dw.ao + 2 && ++dw.aC == dw.ao) {
                    this.g();
                }
                if (eq.I) {
                    this.bb.d();
                } else {
                    de.aX.a();
                    if (this.aN < de.aX.c + 4) {
                        this.aN = de.aX.c + 4;
                    }
                }
            } else {
                dw.aC = 0;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void a_() {
        super.a_();
        if (dw.ac == 1) {
            int n2 = this.aS;
            if (eq.ax[2] || eq.ax[8] || eq.ax[4] || eq.ax[6]) {
                dl.g = 10;
                if (this.aS == -1) {
                    eq.o();
                    this.aS = 0;
                    return;
                }
            }
            if (this.ap != null) {
                if (eq.ax[2]) {
                    this.ap.h = this.ap.h > 0 ? (this.ap.h -= eq.aj) : 0;
                    eq.g(2);
                } else if (eq.ax[8]) {
                    this.ap.h = this.ap.h < this.ap.l ? (this.ap.h += eq.aj) : this.ap.l;
                    eq.g(8);
                }
            } else if (eq.ax[2]) {
                this.aS -= 2;
                if (this.aS < 0) {
                    this.aS = 0;
                }
                dl.g = 10;
                eq.g(2);
            } else if (eq.ax[8]) {
                dl.g = 10;
                this.aS += 2;
                if (this.aS > bd.a() - 1) {
                    this.aS = bd.a() - 1;
                }
                eq.g(8);
            }
            if (eq.ax[4]) {
                dl.g = 10;
                if (this.aS % 2 == 1 || this.aS == 0) {
                    dw.ac = 0;
                    this.aS = 0;
                } else {
                    --this.aS;
                }
                eq.g(4);
            } else if (eq.ax[6]) {
                dl.g = 10;
                if (this.aS < bd.a() - 1) {
                    ++this.aS;
                }
                eq.g(6);
            }
            if (this.aS < 0) {
                this.aS = -1;
                return;
            }
            this.aS = this.a(this.aS, bd.a() - 1, false);
            gb gb2 = null;
            if (this.aS != n2 && this.aS >= 0 && this.aS <= bd.a() - 1) {
                this.ap = null;
                this.k();
                dw.aC = 0;
                de.aX.c(0, aQ[this.aS][1] - this.Y - dw.V / 2);
                gb2 = (gb)bd.a(this.aS);
            }
            if (!eq.I && gb2 != null) {
                if (this.gU == null) {
                    if (gb2.j <= cx.g.bM && (cl.N[gb2.b] != 0 || cl.x > 0)) {
                        this.gU = this.aY;
                    }
                } else if (gb2.j > cx.g.bM || cl.N[gb2.b] == 0 && cl.x == 0) {
                    this.gU = null;
                }
            }
        }
    }

    public void g() {
        int n2;
        if (this.aS >= cl.M.length || this.aS == -1) {
            dw.aC = 0;
            return;
        }
        gb gb2 = (gb)bd.a(this.aS);
        if (gb2 == null) {
            this.aD = null;
            this.aF = null;
            this.ap = null;
            return;
        }
        this.aJ = gb2.c;
        if (cl.N[gb2.b] > 0) {
            this.aJ = this.aJ + " Lv" + (cl.N[gb2.b] + cl.O[gb2.b]);
        }
        this.aD = gb2.b();
        this.aF = null;
        this.ap = null;
        if (dw.al > 0) {
            int n3 = this.aD.length;
            if (n3 * eq.aj > dw.W - this.aT) {
                this.ap = new dt(dw.am, dw.an, dw.al, dw.W, 0, 0, n3 * eq.aj - (dw.W - this.aT));
            } else if (eq.I) {
                this.ap = new dt(dw.am, dw.an, dw.al, dw.W - this.aT, 0, 0, 0);
            }
            this.k();
            return;
        }
        int n4 = aQ[this.aS][0];
        this.aM = n4 - 45;
        if (this.aM < 2) {
            this.aM = 2;
        } else if (this.aM + 92 > eq.ae) {
            this.aM = eq.ae - 92;
        }
        this.aK = 130;
        int n5 = aQ[this.aS][1] - de.aX.c;
        this.aN = n5 < this.Y + dw.V / 2 ? n5 + this.aR + 2 + de.aX.c : n5 + 1 - eq.aj * (this.aD.length + 1) - this.aR / 2 + de.aX.c;
        if (this.aN - de.aX.c + (this.aD.length + 1) * eq.aj + 8 > eq.af - eq.ai) {
            this.aN = eq.af - eq.ai - ((this.aD.length + 1) * eq.aj + 8 - de.aX.c);
        }
        if (this.aN < de.aX.c) {
            this.aN = de.aX.c;
        }
        if ((n2 = this.aD.length) * eq.aj > dw.W) {
            this.ap = new dt(this.aM, this.aN, this.aK, dw.W, 0, 0, n2 * eq.aj - dw.W);
        }
    }

    public void b_() {
        Object object;
        int n2;
        boolean bl2 = false;
        if (this.ap != null && eq.c(this.ap.e, this.ap.f, this.ap.a, this.ap.c)) {
            this.ap.b();
            bl2 = true;
        }
        if (eq.I && !bl2) {
            this.bb.b();
            de.aX.c = this.bb.i;
        }
        if (eq.b(this.X, this.Y, dw.U, dw.V) && !bl2) {
            for (n2 = 0; n2 < aQ.length; ++n2) {
                if (!eq.c(aQ[n2][0] - this.aR / 2 - 2, aQ[n2][1] - 2 - de.aX.c, this.aR + 4, this.aR + 4)) continue;
                if (n2 != this.aS) {
                    this.ap = null;
                    this.aS = n2;
                    dw.aC = 0;
                } else if (dw.al == 0) {
                    if (this.aS == -1) {
                        return;
                    }
                    object = new t("TabSkillsNew vecmenu2");
                    object = this.i();
                    if (object != null && ((t)object).a() > 0) {
                        eq.t.a((t)object, 2, fq.bX, false, null);
                    }
                }
                eq.aa = false;
                this.k();
                break;
            }
            if (dw.al == 0) {
                dw.aC = 0;
            }
            eq.aa = false;
        }
        if (this.bc != null && dw.ac == 1 && dw.aC > dw.ao) {
            for (n2 = 0; n2 < this.bc.a(); ++n2) {
                object = (en)this.bc.a(n2);
                ((en)object).c();
            }
        }
        super.b_();
    }

    public t i() {
        t t2 = new t("TabSkillsNew menu2");
        gb gb2 = null;
        gb2 = (gb)bd.a(this.aS);
        if (this.aS < 0 && this.aS >= bd.a()) {
            return t2;
        }
        if (cl.x > 0 && this.aS > 0 && cl.N[gb2.b] < 10 && cx.g.bM >= gb2.j) {
            t2.a(this.aU);
        }
        if (gb2.e != 2 && cl.N[gb2.b] > 0) {
            if (t2.a() == 0 && dw.al == 0) {
                this.aX.a();
                return null;
            }
            t2.a(this.aX);
        }
        t2.a(this.aZ);
        this.aT = (t2.a() + 1) / 2 * en.x;
        return t2;
    }

    public static void j() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            for (int i2 = 0; i2 < cl.z.length; ++i2) {
                for (int i3 = 0; i3 < cl.z[0].length; ++i3) {
                    fw fw2 = cl.z[i2][i3];
                    dataOutputStream.writeShort(fw2.a);
                    dataOutputStream.writeByte(fw2.c);
                    dataOutputStream.writeByte(fw2.d);
                }
            }
            ez.a((byte)0, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void k() {
        if (dw.al > 0 && eq.I && this.aS >= 0) {
            this.bc = this.i();
            this.a(this.bc);
        }
    }

    public static void a(byte[] byArray) {
        block10: {
            if (byArray == null) {
                for (int i2 = 0; i2 < cl.z[0].length; ++i2) {
                    cl.z[0][i2] = new fw();
                    cl.z[1][i2] = new fw();
                    cl.z[2][i2] = new fw();
                    if (i2 == 2) {
                        cl.z[0][i2].a(0, fw.f, (byte)0);
                        cl.z[1][i2].a(0, fw.f, (byte)0);
                        cl.z[2][i2].a(0, fw.f, (byte)0);
                        continue;
                    }
                    cl.z[0][i2].a(0, fw.e, (byte)0);
                    cl.z[1][i2].a(0, fw.e, (byte)0);
                    cl.z[2][i2].a(0, fw.e, (byte)0);
                }
                if (cx.g.bM > 1) {
                    bg.a((byte)1, false);
                    bg.a((byte)0, false);
                }
                return;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
            DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
            try {
                for (int i3 = 0; i3 < cl.z.length; ++i3) {
                    for (int i4 = 0; i4 < cl.z[0].length; ++i4) {
                        cl.z[i3][i4] = new fw();
                        cl.z[i3][i4].a(dataInputStream.readShort(), dataInputStream.readByte(), dataInputStream.readByte());
                    }
                }
            }
            catch (Exception exception) {
                for (int i5 = 0; i5 < cl.z[0].length; ++i5) {
                    cl.z[0][i5] = new fw();
                    cl.z[1][i5] = new fw();
                    cl.z[2][i5] = new fw();
                    if (i5 == 2) {
                        cl.z[0][i5].a(0, fw.f, (byte)0);
                        cl.z[1][i5].a(0, fw.f, (byte)0);
                        cl.z[2][i5].a(0, fw.f, (byte)0);
                        continue;
                    }
                    cl.z[0][i5].a(0, fw.e, (byte)0);
                    cl.z[1][i5].a(0, fw.e, (byte)0);
                    cl.z[2][i5].a(0, fw.e, (byte)0);
                }
                if (cx.g.bM <= 1) break block10;
                bg.a((byte)1, false);
                bg.a((byte)0, false);
            }
        }
    }

    static {
        bd = new t("TabSkillsNew vecPaintSkill");
    }
}

