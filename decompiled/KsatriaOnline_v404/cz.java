/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;

public class cz
extends de {
    int a;
    int b;
    int c;
    int d;
    int e;
    int f;
    dv g;
    t h = new t("List_Ip_Server_Screen vecchoice");

    public cz() {
        dd.b = TemMidlet.connectHTTP(eq.W);
        dd.a(dd.b, false);
        this.f = eq.ai;
        this.c = eq.ae - 20;
        if (this.c > 180) {
            this.c = 180;
        }
        this.d = s.c.length * this.f;
        int n2 = 0;
        if (this.d > eq.af / 5 * 4) {
            n2 = this.d - eq.af / 5 * 4;
            this.d = eq.af / 5 * 4;
        }
        this.a = eq.ag - this.c / 2;
        this.b = eq.ah - this.d / 2 + this.f / 2;
        this.h.b();
        for (int i2 = 0; i2 < s.c.length; ++i2) {
            this.h.a(new en(s.c[i2][0], 0, i2, (ey)this));
        }
        if (eq.I) {
            this.e = -1;
        }
        this.g = new dv(this.a, this.b, this.c, this.d, this.f, s.c.length, n2, this.e, this.h);
    }

    public void b() {
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                if (e.a().d) {
                    e.a().c();
                }
                eq.P = (byte)n3;
                eq.d.a();
                boolean bl2 = eq.L;
                boolean bl3 = eq.L = eq.U[eq.P] == 0;
                if (eq.L != bl2) {
                    dd.f();
                    eq.a(fq.hq);
                }
                dc.k = eq.L;
                if (a.a) {
                    dc.k = false;
                    eq.r = new fs();
                    dd.f();
                    if (s.q) {
                        // empty if block
                    }
                }
                if (b.a) {
                    dc.k = false;
                    if (eq.P == 0) {
                        eq.r = new fr();
                    } else if (eq.P == 1) {
                        eq.r = new ft();
                    }
                    dd.f();
                }
                eq.d.a(eq.P);
            }
        }
    }

    public void b(n n2) {
        eu.a(n2);
        if (dg.bm == 0) {
            if (!s.q) {
                n2.a(ey.hw, 0, 0, 0, false);
            }
        } else if (dg.bm == 1) {
            dg.m(n2);
        }
        eu.b(n2);
        this.a(n2, this.a, this.b - this.f, this.c, this.d + this.f, fq.gF);
        n2.a(this.a, this.b, this.c, this.d);
        n2.e();
        n2.b(this.a, this.b, this.c, this.d);
        n2.a(0, -this.g.i);
        if (this.e > -1) {
            this.a(n2);
        }
        for (int i2 = 0; i2 < this.h.a(); ++i2) {
            en en2 = (en)this.h.a(i2);
            m.s.a(n2, en2.a, this.a + this.c / 2, this.b + this.f / 2 + i2 * this.f - 6, 2, true);
            if (i2 >= this.h.a() - 1) continue;
            n2.a(ey.hK[4]);
            n2.c(this.a + 8, this.b + (i2 + 1) * this.f - 1, this.c - 16, 1, true);
        }
        n.a(n2);
        n2.d();
        n2.c();
    }

    public void a(n n2) {
        n2.a(-3689060);
        n2.c(this.a + 5, this.b + this.e * this.f + this.f / 2 - 11, this.c - 10, 22, false);
    }

    public void h() {
        this.g.c();
        this.e = this.g.g;
        if (this.e >= this.h.a()) {
            this.e = -1;
            this.g.g = -1;
        }
        eu.b();
    }
}

