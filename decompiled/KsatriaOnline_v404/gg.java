/*
 * Decompiled with CFR 0.152.
 */
public class gg {
    public int a;
    public int b;
    public static int c = 1;
    public fv d = new fv();
    public static p e;
    public static t f;
    public static fn g;
    int[] h = new int[]{-15731219, -661753, -4539997, -1173963};

    public void a() {
        if (eq.ae > 300 && eq.af > 300) {
            c = 3;
        } else if (eq.ae > 200 && eq.af > 200) {
            c = 2;
        }
        this.a = 25;
        this.b = 20;
        if (this.a > eq.u.o) {
            this.a = eq.u.o;
        }
        if (this.b > eq.u.p) {
            this.b = eq.u.p;
        }
        if (eq.I) {
            dg.aE = eq.ae - eq.v.a * c - 55;
        }
        this.d.a((eq.u.o - this.a) * c, (eq.u.p - this.b) * c, (cx.g.bg / gd.C - this.a / 2) * c, (cx.g.bh / gd.C - this.b / 2) * c);
        e = gg.a(c);
    }

    public void a(n n2) {
        Object object;
        int n3;
        if (cx.t.n() || cx.t.o()) {
            return;
        }
        n2.a(-9164782);
        n2.c(-3, -3, this.a * c + 6, this.b * c + 6, false);
        n2.a(-470164);
        n2.c(-2, -2, this.a * c + 4, this.b * c + 4, false);
        n2.a(-12052464);
        n2.c(-1, -1, this.a * c + 2, this.b * c + 2, false);
        n2.a(0, 0, this.a * c, this.b * c);
        n2.a(-this.d.b, -this.d.c);
        if (e != null && gg.e.a != null) {
            n2.a(e, 0, 0, 0, true);
        }
        if (gd.N == 2) {
            for (n3 = 0; n3 < cx.k.a(); ++n3) {
                object = (bi)cx.k.a(n3);
                if (((bi)object).cQ != 1) continue;
                ey.hy.b(11, ((bi)object).bg / gd.C * c, ((bi)object).bh / gd.C * c, 0, 3, n2);
            }
        }
        for (n3 = 0; n3 < f.a(); ++n3) {
            object = (by)f.a(n3);
            ey.hy.b(((by)object).d + 4, ((by)object).b / gd.C * c, ((by)object).c / gd.C * c, 0, 3, n2);
        }
        ey.hy.b(cx.g.db == 4 ? 9 : cx.g.dc, cx.g.bg / gd.C * c, cx.g.bh / gd.C * c, 0, 3, n2);
        if (gd.A == 9) {
            n2.a(367554);
        } else {
            n2.a(-16776961);
        }
        if (cl.S != null) {
            for (n3 = 0; n3 < cl.S.b.a(); ++n3) {
                object = (cb)cl.S.b.a(n3);
                if (((cb)object).b.compareTo(cx.g.cX) == 0 || ((cb)object).d != eq.u.m) continue;
                ey.hy.b(10, ((cb)object).e / gd.C * c, ((cb)object).f / gd.C * c, 0, 3, n2);
            }
        }
        if (g != null && gg.g.r == eq.u.m) {
            n3 = gg.g.c;
            int n4 = gg.g.d;
            if (n3 < this.d.b + 3) {
                n3 = this.d.b + 3;
            }
            if (n3 > this.d.b + this.a * c - 3) {
                n3 = this.d.b + this.a * c - 3;
            }
            if (n4 < this.d.c + 3) {
                n4 = this.d.c + 3;
            }
            if (n4 > this.d.c + this.b * c - 3) {
                n4 = this.d.c + this.b * c - 3;
            }
            dm.m.b(eq.at / 2 % dm.m.c, n3, n4, 0, 3, n2);
        }
        n2.c();
    }

    public static void a(by by2) {
        bi bi2 = bi.a(by2.a, (byte)2);
        if (bi2 != null) {
            gg.a(bi2);
            by2.d = bi2.cJ;
            f.a(by2);
        }
    }

    public static void a(int n2, byte by2) {
        bi bi2 = bi.a(n2, by2);
        if (bi2 != null) {
            by by3 = new by(n2, bi2.bg, bi2.bh);
            by3.d = 8;
            for (int i2 = 0; i2 < f.a(); ++i2) {
                by by4 = (by)f.a(i2);
                if (by4.a != n2 || by4.d != by3.d) continue;
                by4.b = by3.b;
                by4.c = by3.c;
                return;
            }
            f.a(by3);
        }
    }

    public static void a(bi bi2) {
        bk bk2;
        int n2;
        for (n2 = 0; n2 < bk.i.a(); ++n2) {
            bk2 = (bk)bk.i.a(n2);
            if (bk2.p != bi2.cP || bi2.cJ != 0 && bi2.cJ != 2) continue;
            bi2.cJ = 1;
        }
        for (n2 = 0; n2 < bk.j.a(); ++n2) {
            bk2 = (bk)bk.j.a(n2);
            if (bk2.o != bi2.cP) continue;
            bi2.cJ = 3;
        }
        for (n2 = 0; n2 < bk.k.a(); ++n2) {
            bk2 = (bk)bk.k.a(n2);
            if (bk2.o != bi2.cP || bi2.cJ != 0) continue;
            bi2.cJ = 2;
        }
        for (n2 = 0; n2 < bk.l.a(); ++n2) {
            bk2 = (bk)bk.l.a(n2);
            if (bk2.o != bi2.cP || bi2.cJ != 0) continue;
            bi2.cJ = 2;
        }
    }

    public void a(int n2, int n3, int n4) {
        if (g == null) {
            g = new fn();
        }
        gg.g.c = n2 * c - c / 2;
        gg.g.d = n3 * c - c / 2;
        gg.g.r = n4;
    }

    public static p a(int n2) {
        try {
            int n3;
            p p2 = p.a(eq.u.o * n2, eq.u.p * n2);
            l l2 = p2.b();
            if (eq.G != null) {
                l2.a.setColor(eq.G.v);
                l2.a.fillRect(0, 0, p2.a.getWidth(), p2.a.getHeight());
            }
            for (n3 = 0; n3 < eq.u.o; ++n3) {
                for (int i2 = 0; i2 < eq.u.p; ++i2) {
                    int n4 = eq.u.D[i2 * eq.u.o + n3] - 1;
                    if (n4 <= -1 || gd.J.a == null) continue;
                    l2.a.drawRegion(gd.J.a, 0 * n.b, n4 * 3 * n.b, n2 * n.b, n2 * n.b, 0, n3 * n2 * n.b, i2 * n2 * n.b, 0);
                }
            }
            block10: for (n3 = 0; n3 < gd.j.a(); ++n3) {
                fn fn2 = (fn)gd.j.a(n3);
                l2.a.setColor(-10621185);
                switch (fn2.p) {
                    case 0: {
                        l2.a.fillRect((fn2.c * n2 / gd.C - n2) * n.b, (fn2.d * n2 / gd.C - 2 * n2) * n.b, n2 * n.b, n2 * 4 * n.b);
                        continue block10;
                    }
                    case 1: {
                        l2.a.fillRect(fn2.c * n2 / gd.C * n.b, (fn2.d * n2 / gd.C - 2 * n2) * n.b, n2 * n.b, n2 * 4 * n.b);
                        continue block10;
                    }
                    case 2: {
                        l2.a.fillRect((fn2.c * n2 / gd.C - 2 * n2) * n.b, fn2.d * n2 / gd.C * n.b, 4 * n2 * n.b, n2 * n.b);
                        continue block10;
                    }
                    case 3: {
                        l2.a.fillRect((fn2.c * n2 / gd.C - 2 * n2) * n.b, fn2.d * n2 / gd.C * n.b, 4 * n2 * n.b, n2 * n.b);
                    }
                }
            }
            return p2;
        }
        catch (Exception exception) {
            s.b("--CreateMiniMap: " + exception.toString());
            return null;
        }
    }

    static {
        f = new t("MiniMap vecNPC_Map");
    }
}

