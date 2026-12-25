/*
 * Decompiled with CFR 0.152.
 */
public class bz
extends bi {
    public short a;
    public short b;
    public short c;
    public short d;
    public short e;
    int f;
    int g;
    int h;
    int i = -1;
    int j = -1;
    int k;
    int l;
    cd m = null;
    p n;
    fd o;
    byte p = (byte)127;
    byte[] q;
    byte r;

    public bz(byte by2, short s2, short s3, byte by3, byte by4, byte by5, String string, String string2, short s4, short s5, byte by6, byte by7, byte[] byArray, byte[] byArray2, byte[] byArray3) {
        this.a = by2;
        this.bg = s2;
        this.bh = s3;
        this.k = by3;
        this.l = by4;
        this.f = by5;
        this.cX = string2;
        this.cY = string;
        this.b = by6;
        this.c = by7;
        this.d = s4;
        this.e = s5;
        this.dj = false;
        this.dg = false;
        String string3 = "npc_server" + this.a;
        this.n = p.a(byArray2, 0, byArray2.length, string3);
        this.o = new fd(this.n, p.a(this.n.a), p.b(this.n.a) / this.f);
        this.q = byArray3;
        eq.u.b(this.d - 12, this.e, this.b, this.c);
        if (this.a != this.p) {
            this.m = new cd(this.a, 0, this.cX, this.bg, this.bh);
            this.m.bK = 1;
            this.m.dc = 0;
            this.m.a((int)byArray[12], (int)byArray[13], (int)byArray[14]);
            this.m.b(byArray);
            gg.a(new by(by2, this.bg, this.bh));
            this.d();
            this.m.bg = this.bg + this.k;
            this.m.bh = this.bh + this.l;
            this.m.bn = this.m.bg;
            this.m.bo = this.m.bh;
            this.bm = p.b(this.n.a) + this.m.bm - 10;
            this.bD = 100;
            this.bE = 100;
            this.bM = 1;
        }
    }

    public void a(byte by2, short s2, short s3, byte by3, byte by4, byte by5, String string, String string2, short s4, short s5, byte by6, byte by7, byte[] byArray, byte[] byArray2, byte[] byArray3) {
        this.m = null;
        this.n = null;
        this.o = null;
        this.a = by2;
        this.bg = s2;
        this.bh = s3;
        this.k = by3;
        this.l = by4;
        this.f = by5;
        this.cX = string2;
        this.cY = string;
        this.b = by6;
        this.c = by7;
        this.d = s4;
        this.e = s5;
        this.dj = false;
        this.dg = false;
        String string3 = "npc_server" + this.a;
        this.n = p.a(byArray2, 0, byArray2.length, string3);
        this.o = new fd(this.n, p.a(this.n.a), p.b(this.n.a) / this.f);
        this.q = byArray3;
        eq.u.b(this.d - 12, this.e, this.b, this.c);
        if (this.a != this.p) {
            this.m = new cd(this.a, 0, this.cX, this.bg, this.bh);
            this.m.bK = 1;
            this.m.dc = 0;
            this.m.a((int)byArray[12], (int)byArray[13], (int)byArray[14]);
            this.m.b(byArray);
            gg.a(new by(by2, this.bg, this.bh));
            this.d();
            this.m.bg = this.bg + this.k;
            this.m.bh = this.bh + this.l;
            this.m.bn = this.m.bg;
            this.m.bo = this.m.bh;
            this.bm = p.b(this.n.a) + this.m.bm - 10;
        }
    }

    public void b(n n2) {
        if (this.o != null) {
            this.o.b(this.q[this.r], this.bg, this.bh, 0, 33, n2);
        }
        if (this.m != null) {
            this.m.b(n2);
            this.d(n2, 2);
        }
    }

    public void d(n n2, int n3) {
        m m2 = m.x;
        m2 = dw.b(n3);
        m2.a(n2, this.cY, this.m.bg, this.m.bh - 70, 2, false);
    }

    public void h() {
        this.r = (byte)(this.r + 1);
        if (this.r > this.q.length - 1) {
            this.r = 0;
        }
        if (this.da != null) {
            this.a(this.da, true);
            this.da = null;
        }
        if (this.dI != null) {
            this.dI.d(this.bg, this.bh - this.bm - 30);
            if (this.dI.a()) {
                this.dI = null;
            }
        }
        if (this.i >= 0 && eq.at % this.j == 0 && bi.a(this)) {
            if (this.i == 44) {
                if (this.e() >= 5) {
                    r.b(this.i, r.b);
                }
            } else {
                r.b(this.i, r.b);
            }
        }
    }

    public void a_(n n2, int n3, int n4) {
        fi fi2 = ca.a(this.a);
        if (fi2.a != null) {
            if (this.g <= 0) {
                if (this.bl < 0) {
                    this.bm = p.b(fi2.a.a) / this.f;
                    this.bl = p.a(fi2.a.a);
                }
                this.g = this.bl;
                this.h = this.bm;
                if (this.g > 26) {
                    this.g = 26;
                }
                if (this.h > 26) {
                    this.h = 26;
                }
            }
            n2.a(fi2.a, this.bl / 2 - this.g / 2, 0, this.g, this.h, 0, n3, n4, 3, false);
        }
    }

    public void h(n n2, int n3, int n4) {
        fi fi2 = ca.a((short)this.dr);
        if (fi2.a != null) {
            n2.a(fi2.a, n3, n4, 40, false);
        }
    }

    public boolean am() {
        return this.a != this.p;
    }

    public boolean ak() {
        return this.a != this.p;
    }

    public void e(n n2) {
    }

    public boolean an() {
        return true;
    }

    public int al() {
        return this.a;
    }

    public void ac() {
        if (this.ak()) {
            en en2;
            bi.a(cx.g, this);
            if (this.cK == 0) {
                gq.a().b((byte)this.al());
                return;
            }
            t t2 = new t("NPCserver menu");
            if (this.cY.length() > 0) {
                en2 = new en(this.cY, 4, this);
                t2.a(en2);
            }
            if (this.b()) {
                en2 = new en(fq.aD, 5, this);
                t2.a(en2);
            }
            eq.t.a(t2, this.cZ, this.cP, (byte)2, false, 0);
            r.b(39, r.b);
        }
    }

    public boolean b() {
        bk bk2;
        int n2;
        for (n2 = 0; n2 < bk.i.a(); ++n2) {
            bk2 = (bk)bk.i.a(n2);
            if (bk2.p != this.cP) continue;
            return true;
        }
        for (n2 = 0; n2 < bk.j.a(); ++n2) {
            bk2 = (bk)bk.j.a(n2);
            if (bk2.o != this.cP) continue;
            return true;
        }
        for (n2 = 0; n2 < bk.k.a(); ++n2) {
            bk2 = (bk)bk.k.a(n2);
            if (bk2.o != this.cP) continue;
            return true;
        }
        for (n2 = 0; n2 < bk.l.a(); ++n2) {
            bk2 = (bk)bk.l.a(n2);
            if (bk2.o != this.cP) continue;
            return true;
        }
        return false;
    }

    public void c() {
        en en2;
        bk bk2;
        int n2;
        t t2 = new t("NPCserver menu2");
        for (n2 = 0; n2 < bk.i.a(); ++n2) {
            bk2 = (bk)bk.i.a(n2);
            if (bk2.p != this.cP) continue;
            en2 = new en(bk2.u, 0, n2, (ey)this);
            en2.a(ey.hB, 1, 1);
            t2.a(en2);
        }
        for (n2 = 0; n2 < bk.j.a(); ++n2) {
            bk2 = (bk)bk.j.a(n2);
            if (bk2.o != this.cP) continue;
            en2 = new en(bk2.u, 1, n2, (ey)this);
            en2.a(ey.hB, 1, 3);
            t2.a(en2);
        }
        for (n2 = 0; n2 < bk.k.a(); ++n2) {
            bk2 = (bk)bk.k.a(n2);
            if (bk2.o != this.cP) continue;
            en2 = new en(bk2.u, 2, n2, (ey)this);
            en2.a(ey.hB, 1, 2);
            t2.a(en2);
        }
        for (n2 = 0; n2 < bk.l.a(); ++n2) {
            bk2 = (bk)bk.l.a(n2);
            if (bk2.o != this.cP) continue;
            en2 = new en(bk2.u, 3, n2, (ey)this);
            en2.a(ey.hB, 1, 2);
            t2.a(en2);
        }
        if (t2.a() == 0) {
            eq.o();
            eq.n();
            eq.t.k();
        } else {
            eq.t.k();
            eq.o();
            eq.n();
            eq.t.a(t2, 2, fq.aD, false, null);
        }
    }

    public void d() {
        switch (this.cP) {
            case -21: 
            case -5: {
                this.i = 43;
                this.j = 150;
                break;
            }
            case -36: 
            case -20: 
            case -3: {
                this.i = 44;
                this.j = 150;
                break;
            }
        }
    }

    public int e() {
        int n2 = 0;
        for (int i2 = 0; i2 < cx.k.a(); ++i2) {
            bi bi2 = (bi)cx.k.a(i2);
            if (bi2.cQ != 0 || bi.c(this.bg, this.bh, bi2.bg, bi2.bh) > 120) continue;
            ++n2;
        }
        return n2;
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (n3 < 0 || n3 > bk.i.a()) break;
                bk bk2 = (bk)bk.i.a(n3);
                bk2.a();
                break;
            }
            case 1: {
                if (n3 < 0 || n3 > bk.j.a()) break;
                bk bk3 = (bk)bk.j.a(n3);
                bk3.a();
                break;
            }
            case 2: {
                if (n3 < 0 || n3 > bk.k.a()) break;
                bk bk4 = (bk)bk.k.a(n3);
                bk4.b();
                break;
            }
            case 3: {
                if (n3 < 0 || n3 > bk.l.a()) break;
                bk bk5 = (bk)bk.l.a(n3);
                bk5.b();
                break;
            }
            case 4: {
                gq.a().b((byte)this.cP);
                break;
            }
            case 5: {
                this.c();
            }
        }
        super.a(n2, n3);
    }
}

