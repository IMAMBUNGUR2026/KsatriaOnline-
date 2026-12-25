/*
 * Decompiled with CFR 0.152.
 */
public class db
extends de {
    public boolean a = false;
    public boolean b = false;
    public boolean c = false;
    public static boolean d = false;
    long e;
    long f;
    public byte[] g;
    public byte[] h;
    public byte[] i;
    public static byte[] j = new byte[]{2, 0, 3, 2, 3, 2, 6, 2, 2, 2, 6, 5, 5, 5, 6, 4, 4, 3, 6, 8, 8, 8, 8, 8, 8, 4, 4, 4, 6, 3, 3, 3, 6, 1, 1, 1, 5, 5, 5, 5, 5, 5, 8, 8, 8, 8, 5, 6, 5, 5, 5, 2, 5, 0};

    public void a() {
        s.c();
        super.a();
        this.e = eq.au;
        eq.H.a();
        dg.af = 0;
    }

    public void b(n n2) {
        n2.a(0);
        n2.c(0, 0, eq.ae, eq.af, false);
        if (dc.t != null) {
            n2.a(dc.t, eq.ag, eq.ah - 16, 3, false);
            n2.a(ey.hi, 0, eq.at % 12 * 16, 16, 16, 0, eq.ag, eq.ah + p.b(dc.t.a) / 2 - 9, 3, false);
            if (this.f > 0L) {
                m.x.a(n2, this.f + "", eq.ag, eq.ah + p.b(dc.t.a) / 2 - 15, 2, false);
            }
        }
    }

    public void h() {
        if ((eq.au - this.e) / 1000L > 180L && eq.x != null) {
            eq.b(fq.cO, new en(fq.co, 0));
            if (cx.g != null) {
                cx.g.ad();
            }
        } else if (eq.x == null) {
            // empty if block
        }
        if (d && this.a && bl.f && (gi.a.a() <= 5 || (eq.au - this.e) / 1000L > 45L)) {
            if (cx.s.c_(0, -5)) {
                eq.h = new dj();
                eq.h.g();
                eq.h.a();
            } else {
                cx.g.m();
                cx.g.dl = null;
                cx.g.ad();
                eq.e.a();
                eq.e.f();
                if (bl.h.length() > 0 && bl.g) {
                    bl.g = false;
                    eq.b(fq.dr + "\n" + bl.h, fq.dq);
                }
                eq.ao = eq.af / 4 * 3;
                dg.k();
                if (this.b) {
                    cx.a(58, cx.g.cP, cx.g.cQ, cx.g.cP, cx.g.cQ, 0, cx.g.bD);
                    cx.g.bV = true;
                }
                if (eq.u.m == 0 && cx.s.c_(5, 8) && (eq.L || a.a)) {
                    cx.s.d();
                    cx.s.e();
                }
            }
            if (this.c) {
                cx.s.e();
                this.c = false;
            }
            dh.k = true;
            gq.a().c();
            gq.a().i((byte)59);
            aa.a.b();
            this.b();
        }
        boolean bl2 = false;
        if (eq.R - s.a() > 0L) {
            this.f = (eq.R - s.a()) / 1000L;
        }
        if (eq.R - s.a() <= 0L && eq.R > 0L) {
            bl2 = true;
        }
        if (bl2) {
            this.f = 0L;
            eq.R = 0L;
            eq.d.a(eq.P);
            dh.l = true;
            dh.m = true;
        }
        if (eq.V > 0L && (s.a() - eq.V) / 1000L > 15L) {
            eq.V = 0L;
            eq.a(fq.U, new en(fq.ac, 16));
        }
    }

    private void b() {
        r.f();
        if (eq.u.m >= j.length - 1 || j[eq.u.m] < 0) {
            r.a(0, r.c, true);
        } else {
            r.a((int)j[eq.u.m], r.c, true);
        }
    }

    public static void a(gl gl2) {
        try {
            int n2 = gl2.b().readByte();
            for (int i2 = 0; i2 < n2; ++i2) {
                String string = gl2.b().readUTF();
                String string2 = gl2.b().readUTF();
                byte by2 = gl2.b().readByte();
                byte by3 = gl2.b().readByte();
                short s2 = gl2.b().readShort();
                short s3 = gl2.b().readShort();
                byte by4 = gl2.b().readByte();
                byte by5 = gl2.b().readByte();
                byte by6 = gl2.b().readByte();
                bx bx2 = new bx(string, string2, by2, by3, s2, s3, by4, by5, by6);
                bx2.dr = gl2.b().readByte() + 500;
                bx2.cZ = gl2.b().readUTF();
                bx2.cK = gl2.b().readByte();
                bx2.cQ = (byte)2;
                cx.a(bx2);
                gg.a(new by(by2, s2, s3));
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

