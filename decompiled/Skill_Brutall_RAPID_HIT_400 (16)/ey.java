/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
import javax.microedition.lcdui.Image;

public final class ey {
    public int a;
    public int b;
    public static int c = 1;
    public aw d = new aw();
    public static aq e;
    public static et f;
    public static eo g;

    static {
        f = new et("MiniMap vecNPC_Map");
    }

    public ey() {
        int[] nArray = new int[]{-15731219, -661753, -4539997, -1173963};
    }

    public final void a() {
        if (fu.X > 300 && fu.Y > 300) {
            c = 3;
        } else if (fu.X > 200 && fu.Y > 200) {
            c = 2;
        }
        this.a = 25;
        this.b = 20;
        if (this.a > fu.q.e) {
            this.a = fu.q.e;
        }
        if (this.b > fu.q.f) {
            this.b = fu.q.f;
        }
        if (fu.B) {
            cf.O = fu.X - fu.r.a * c - 55;
        }
        this.d.a((fu.q.e - this.a) * c, (fu.q.f - this.b) * c, (cn.g.aY / cs.l - this.a / 2) * c, (cn.g.aZ / cs.l - this.b / 2) * c);
        e = ey.a(c);
    }

    public final void a(bx bx2) {
        Object object;
        int n2;
        if (cf.j() || cf.k()) {
            return;
        }
        bx2.a(-9164782);
        bx2.c(-3, -3, this.a * c + 6, this.b * c + 6);
        bx2.a(-470164);
        bx2.c(-2, -2, this.a * c + 4, this.b * c + 4);
        bx2.a(-12052464);
        bx2.c(-1, -1, this.a * c + 2, this.b * c + 2);
        bx2.d(0, 0, this.a * c, this.b * c);
        bx2.a(-this.d.a, -this.d.b);
        if (e != null && ey.e.a != null) {
            bx2.a(e, 0, 0, 0);
        }
        if (cs.w == 2) {
            n2 = 0;
            while (n2 < cn.j.c()) {
                object = (fa)cn.j.a(n2);
                if (((fa)object).cu == 1) {
                    cg.aD.b(11, ((fa)object).aY / cs.l * c, ((fa)object).aZ / cs.l * c, 0, 3, bx2);
                }
                ++n2;
            }
        }
        n2 = 0;
        while (n2 < f.c()) {
            object = (fl)f.a(n2);
            cg.aD.b(((fl)object).d + 4, ((fl)object).b / cs.l * c, ((fl)object).c / cs.l * c, 0, 3, bx2);
            ++n2;
        }
        cg.aD.b(cn.g.cF == 4 ? 9 : cn.g.cG, cn.g.aY / cs.l * c, cn.g.aZ / cs.l * c, 0, 3, bx2);
        if (cs.k == 9) {
            bx2.a(367554);
        } else {
            bx2.a(-16776961);
        }
        if (bq.N != null) {
            n2 = 0;
            while (n2 < bq.N.b.c()) {
                object = (aj)bq.N.b.a(n2);
                if (((aj)object).b.compareTo(cn.g.cB) != 0 && ((aj)object).d == fu.q.d) {
                    cg.aD.b(10, ((aj)object).e / cs.l * c, ((aj)object).f / cs.l * c, 0, 3, bx2);
                }
                ++n2;
            }
        }
        if (g != null && ey.g.p == fu.q.d) {
            n2 = ey.g.a;
            int n3 = ey.g.b;
            if (n2 < this.d.a + 3) {
                n2 = this.d.a + 3;
            }
            if (n2 > this.d.a + this.a * c - 3) {
                n2 = this.d.a + this.a * c - 3;
            }
            if (n3 < this.d.b + 3) {
                n3 = this.d.b + 3;
            }
            if (n3 > this.d.b + this.b * c - 3) {
                n3 = this.d.b + this.b * c - 3;
            }
            ck.b.b(fu.aj / 2 % ck.b.c, n2, n3, 0, 3, bx2);
        }
    }

    public static void a(fl fl2) {
        fa fa2 = fa.a(fl2.a, (byte)2);
        if (fa2 != null) {
            ex ex2;
            fa fa3 = fa2;
            int n2 = 0;
            while (n2 < ex.a.c()) {
                ex2 = (ex)ex.a.a(n2);
                if (ex2.h == fa3.ct && (fa3.cn == 0 || fa3.cn == 2)) {
                    fa3.cn = 1;
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < ex.b.c()) {
                ex2 = (ex)ex.b.a(n2);
                if (ex2.g == fa3.ct) {
                    fa3.cn = 3;
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < ex.c.c()) {
                ex2 = (ex)ex.c.a(n2);
                if (ex2.g == fa3.ct && fa3.cn == 0) {
                    fa3.cn = 2;
                }
                ++n2;
            }
            n2 = 0;
            while (n2 < ex.d.c()) {
                ex2 = (ex)ex.d.a(n2);
                if (ex2.g == fa3.ct && fa3.cn == 0) {
                    fa3.cn = 2;
                }
                ++n2;
            }
            fl2.d = fa2.cn;
            f.a(fl2);
        }
    }

    public static void a(int n2, byte by2) {
        Object object = fa.a(n2, (byte)1);
        if (object != null) {
            object = new fl(n2, ((fa)object).aY, ((fa)object).aZ);
            new fl(n2, ((fa)object).aY, ((fa)object).aZ).d = 8;
            int n3 = 0;
            while (n3 < f.c()) {
                fl fl2 = (fl)f.a(n3);
                if (fl2.a == n2 && fl2.d == ((fl)object).d) {
                    fl2.b = ((fl)object).b;
                    fl2.c = ((fl)object).c;
                    return;
                }
                ++n3;
            }
            f.a(object);
        }
    }

    public static void a(int n2, int n3, int n4) {
        if (g == null) {
            g = new eo();
        }
        ey.g.a = 51 * c - c / 2;
        ey.g.b = 2 * c - c / 2;
        ey.g.p = n4;
    }

    public static aq a(int n2) {
        try {
            int n3 = fu.q.f * n2;
            int n4 = fu.q.e * n2;
            aq aq2 = new aq();
            new aq().a = Image.createImage((int)(n4 * bx.b), (int)(n3 * bx.b));
            Object object = aq2;
            bl bl2 = new bl();
            new bl().a = ((aq)object).a.getGraphics();
            object = bl2;
            if (fu.z != null) {
                ((bl)object).a.setColor(fu.z.a);
                ((bl)object).a.fillRect(0, 0, aq2.a.getWidth(), aq2.a.getHeight());
            }
            int n5 = 0;
            while (n5 < fu.q.e) {
                int n6 = 0;
                while (n6 < fu.q.f) {
                    int n7 = fu.q.m[n6 * fu.q.e + n5] - 1;
                    if (n7 > -1 && cs.s.a != null) {
                        ((bl)object).a.drawRegion(cs.s.a, 0 * bx.b, n7 * 3 * bx.b, n2 * bx.b, n2 * bx.b, 0, n5 * n2 * bx.b, n6 * n2 * bx.b, 0);
                    }
                    ++n6;
                }
                ++n5;
            }
            n5 = 0;
            while (n5 < cs.a.c()) {
                eo eo2 = (eo)cs.a.a(n5);
                ((bl)object).a.setColor(-10621185);
                switch (eo2.n) {
                    case 0: {
                        ((bl)object).a.fillRect((eo2.a * n2 / cs.l - n2) * bx.b, (eo2.b * n2 / cs.l - n2 * 2) * bx.b, n2 * bx.b, (n2 << 2) * bx.b);
                        break;
                    }
                    case 1: {
                        ((bl)object).a.fillRect(eo2.a * n2 / cs.l * bx.b, (eo2.b * n2 / cs.l - n2 * 2) * bx.b, n2 * bx.b, (n2 << 2) * bx.b);
                        break;
                    }
                    case 2: {
                        ((bl)object).a.fillRect((eo2.a * n2 / cs.l - n2 * 2) * bx.b, eo2.b * n2 / cs.l * bx.b, n2 * 4 * bx.b, n2 * bx.b);
                        break;
                    }
                    case 3: {
                        ((bl)object).a.fillRect((eo2.a * n2 / cs.l - n2 * 2) * bx.b, eo2.b * n2 / cs.l * bx.b, n2 * 4 * bx.b, n2 * bx.b);
                    }
                }
                ++n5;
            }
            return aq2;
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "--CreateMiniMap: " + exception.toString();
            return null;
        }
    }
}

