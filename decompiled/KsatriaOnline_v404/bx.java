/*
 * Decompiled with CFR 0.152.
 */
public class bx
extends bi {
    public short a;
    public short b;
    public short c;
    int d;
    int e;
    int f;
    int g = -1;
    int h = -1;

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

    public bx(String string, String string2, byte by2, byte by3, short s2, short s3, byte by4, byte by5, byte by6) {
        this.cX = string;
        this.cY = string2;
        this.cP = by2;
        this.a = by3;
        this.bg = s2 + 12;
        this.bh = s3;
        this.b = by4;
        this.c = by5;
        this.d = by6;
        this.bD = 100;
        this.bE = 100;
        this.by = 0;
        eq.u.a(s2, s3 - 24, by4, by5);
        this.d();
    }

    public void b(n n2) {
        if (this.a != -1) {
            fi fi2 = ca.a(this.a);
            if (fi2.a != null) {
                if (this.bl == 0) {
                    this.bm = p.b(fi2.a.a) / this.d;
                    this.bl = p.a(fi2.a.a);
                }
                n2.a(fi2.a, 0, eq.at / 7 % this.d * this.bm, this.bl, this.bm, 0, this.bg, this.bh, 33, false);
            }
        }
        if (cx.i == null || cx.i != null && this != cx.i || dg.ax) {
            this.d(n2, 0);
        }
    }

    public void h() {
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
        if (this.dQ && this.df < 70) {
            int n2;
            int n3;
            int n4;
            ++this.df;
            if (ez.g(3) == 1) {
                if (ez.g(2) == 1) {
                    gd.K = 103;
                }
                n4 = ez.d(1, 3);
                for (n3 = 0; n3 < n4; ++n3) {
                    n2 = ez.h(25);
                    int n5 = ez.h(30);
                    cx.a(36, this.bg + n2, this.bh + n5 - this.bm / 2);
                    if (ez.g(3) != 1) continue;
                    cx.a(9, this.bg + n2, this.bh + n5 - this.bm / 2);
                }
            }
            if (this.df >= 70) {
                for (n4 = 0; n4 < 6; ++n4) {
                    n3 = ez.h(25);
                    n2 = ez.h(30);
                    cx.a(36, this.bg + n3, this.bh + n2 - this.bm / 2);
                    if (ez.g(3) != 1) continue;
                    cx.a(9, this.bg + n3, this.bh + n2 - this.bm / 2);
                }
                cx.a(81, this.bg, this.bh - 20, 200, (short)0, (byte)0);
                this.dg = true;
                this.dQ = false;
            }
        }
        if (this.g >= 0 && eq.at % this.h == 0 && bi.a(this)) {
            if (this.g == 44) {
                if (this.e() >= 5) {
                    r.b(this.g, r.b);
                }
            } else {
                r.b(this.g, r.b);
            }
        }
    }

    public void a_(n n2, int n3, int n4) {
        fi fi2 = ca.a(this.a);
        if (fi2.a != null) {
            if (this.e <= 0) {
                if (this.bl < 0) {
                    this.bm = p.b(fi2.a.a) / this.d;
                    this.bl = p.a(fi2.a.a);
                }
                this.e = this.bl;
                this.f = this.bm;
                if (this.e > 26) {
                    this.e = 26;
                }
                if (this.f > 26) {
                    this.f = 26;
                }
            }
            n2.a(fi2.a, this.bl / 2 - this.e / 2, 0, this.e, this.f, 0, n3, n4, 3, false);
        }
    }

    public void h(n n2, int n3, int n4) {
        fi fi2 = ca.a((short)this.dr);
        if (fi2.a != null) {
            n2.a(fi2.a, n3, n4, 40, false);
        }
    }

    public boolean ak() {
        return true;
    }

    public void ac() {
        en en2;
        bi.a(cx.g, this);
        if (this.cK == 0) {
            gq.a().b((byte)this.cP);
            return;
        }
        t t2 = new t("NPC menu");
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
        t t2 = new t("NPC menu2");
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
                this.g = 43;
                this.h = 150;
                break;
            }
            case -36: 
            case -20: 
            case -3: {
                this.g = 44;
                this.h = 150;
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
}

