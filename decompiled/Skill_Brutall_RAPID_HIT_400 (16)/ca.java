/*
 * Decompiled with CFR 0.152.
 */
public final class ca
extends dy {
    public byte a = 0;
    private int z = 0;
    private int A;
    private int B;
    public et b = new et("AnimateEffect list");
    public boolean c;
    private static int C = 5;
    private static int D;
    private static int E;
    private aq F;

    static {
        E = ak.g(2);
    }

    public final void b() {
        this.c = true;
    }

    public ca(byte by2, boolean bl2, int n2, int n3) {
        this.A = n3;
        this.B = (int)(fu.ak / 1000L);
        this.a = by2;
        n3 = 1;
        switch (by2) {
            case 0: {
                break;
            }
            case 1: {
                n3 = 3;
                this.F = aq.a("/efleaf.img");
                break;
            }
            case 2: {
                n3 = 2;
                this.F = aq.a("/efsnow.img");
                break;
            }
            case 3: {
                this.F = aq.a("/efhoa.img");
                break;
            }
            case 4: {
                n3 = 12;
                break;
            }
            case 5: {
                this.c = true;
                return;
            }
        }
        this.z = n2 > 0 ? n2 : (n2 == -1 ? fu.X * fu.Y / (n3 * 8 * 200) : (n2 == -2 ? fu.X * fu.Y / (n3 * 6 * 200) : (n2 == -3 ? fu.X * fu.Y / (n3 * 3 * 200) : (n2 == -4 ? fu.X * fu.Y / (n3 * 2 * 200) : 10))));
        if (by2 != 4) {
            n2 = 0;
            while (n2 < this.z) {
                eo eo2 = null;
                if (bl2) {
                    eo2 = new eo((p.d.a - fu.Z + ak.f(fu.X << 1)) * 10, (p.d.b - (fu.Y << 1) + ak.f(fu.Y << 1)) * 10);
                } else {
                    eo2 = new eo();
                    this.a(eo2);
                }
                eo2.f = by2 == 2 || this.a == 3 ? ak.f(3) : ak.f(4);
                if (by2 == 5) {
                    eo2.i = ak.c(2, 8);
                    eo2.j = ak.c(2, 12);
                }
                eo2.h = 16 + (ak.f(3) << 2);
                eo2.d = ak.c(-1, 1);
                eo2.g = ak.f(eo2.h);
                eo2.p = ak.f(2);
                eo2.m = by2 == 2 ? (int)((byte)ak.f(6)) : (by2 == 1 ? (int)((byte)ak.f(4)) : (int)((byte)ak.f(20)));
                this.b.a(eo2);
                ++n2;
            }
        }
    }

    public final void a(bx bx2) {
        fu.a(bx2);
        bx2.a(-p.d.a, -p.d.b);
        switch (this.a) {
            case 0: {
                bx2.a(-2236963);
                int n2 = 0;
                while (n2 < this.z) {
                    eo eo2 = (eo)this.b.a(n2);
                    if (eo2.a / 10 > p.d.a && eo2.a / 10 < p.d.a + fu.X && eo2.b / 10 > p.d.b) {
                        bx2.c(eo2.a / 10, eo2.b / 10, 1, eo2.f + 2);
                    }
                    ++n2;
                }
                return;
            }
            case 1: {
                if (this.F != null) {
                    int n3 = 0;
                    while (n3 < this.z) {
                        eo eo3 = (eo)this.b.a(n3);
                        if (eo3.a / 10 > p.d.a && eo3.a / 10 < p.d.a + fu.X && eo3.b / 10 > p.d.b) {
                            if (ak.f(6) == 0) {
                                eo3.m = (byte)ak.f(4);
                            }
                            bx2.a(this.F, 0, eo3.m * 10, 16, 10, 0, eo3.a / 10, eo3.b / 10, 3);
                        }
                        ++n3;
                    }
                }
                return;
            }
            case 3: {
                int n4 = 0;
                if (this.F != null) {
                    int n5 = 0;
                    while (n5 < this.z) {
                        eo eo4 = (eo)this.b.a(n5);
                        if (eo4.a / 10 > p.d.a && eo4.a / 10 < p.d.a + fu.X && eo4.b / 10 > p.d.b) {
                            n4 = 2 - eo4.f + 1;
                            if (n4 < 2) {
                                n4 = eo4.m / 10;
                            }
                            bx2.a(this.F, 0, n4 * 10, 10, 10, 0, eo4.a / 10, eo4.b / 10, 3);
                            ++eo4.m;
                            if (eo4.m >= 20) {
                                eo4.m = 0;
                            }
                        }
                        ++n5;
                    }
                }
                return;
            }
            case 2: {
                if (this.F != null) {
                    int n6 = 0;
                    while (n6 < this.z) {
                        eo eo5 = (eo)this.b.a(n6);
                        if (eo5.a / 10 > p.d.a && eo5.a / 10 < p.d.a + fu.X && eo5.b / 10 > p.d.b) {
                            bx2.a(this.F, 0, 7 * eo5.m, 7, 7, 0, eo5.a / 10, eo5.b / 10, 3);
                        }
                        ++n6;
                    }
                }
                return;
            }
            case 5: 
        }
    }

    public static void c() {
        int n2 = 1;
        if (fu.aj % 6 == 3) {
            n2 = ak.f(15);
        }
        if (n2 == 0 && C == 5) {
            C = 5 + ak.f(20);
            D = 50 + ak.f(100);
        }
        if (D > 0) {
            --D;
        }
        if (D == 0 && C > 5 && fu.aj % 4 == 2) {
            --C;
        }
    }

    public final void a() {
        if (this.A > 0 && fu.ak / 1000L - (long)this.B > (long)this.A) {
            this.c = true;
        }
        switch (this.a) {
            case 0: {
                int n2 = 0;
                while (n2 < this.z) {
                    eo eo2 = (eo)this.b.a(n2);
                    eo2.b += (eo2.f + 1) * 15 + (3 - eo2.f) * 3;
                    ++eo2.c;
                    eo2.a += (3 - eo2.f + 1 << 1) + C * E;
                    if (eo2.b / 10 < p.d.b - fu.Z || eo2.b / 10 > p.d.b + (fu.Y + fu.aa) - (4 - eo2.f) * 50 || eo2.a / 10 < p.d.a - fu.Z || eo2.a / 10 > p.d.a + fu.X + fu.Z) {
                        this.a(eo2);
                    }
                    ++n2;
                }
                return;
            }
            case 1: {
                int n3 = 0;
                while (n3 < this.z) {
                    eo eo3 = (eo)this.b.a(n3);
                    eo3.b += 15;
                    eo3.a += eo3.d * 10 + C * E;
                    ++eo3.g;
                    if (eo3.g >= eo3.h) {
                        eo3.g = 0;
                    }
                    if (eo3.b / 10 < p.d.b - fu.Z || eo3.b / 10 > p.d.b + (fu.Y + fu.aa) - (4 - eo3.f) * 50 || eo3.a / 10 < p.d.a - fu.Z || eo3.a / 10 > p.d.a + fu.X + fu.Z) {
                        this.a(eo3);
                    }
                    ++n3;
                }
                return;
            }
            case 3: {
                int n4 = 0;
                while (n4 < this.z) {
                    eo eo4 = (eo)this.b.a(n4);
                    eo4.b += (eo4.f + 2) * 5;
                    eo4.a += (eo4.f + 1 << 1) + C * E;
                    if (eo4.b / 10 < p.d.b - fu.Z || eo4.b / 10 > p.d.b + (fu.Y + fu.aa) - (4 - eo4.f) * 50 || eo4.a / 10 < p.d.a - fu.Z || eo4.a / 10 > p.d.a + fu.X + fu.Z) {
                        this.a(eo4);
                    }
                    ++n4;
                }
                return;
            }
            case 2: {
                int n5 = 0;
                while (n5 < this.z) {
                    eo eo5 = (eo)this.b.a(n5);
                    eo5.b += (eo5.f + 4) * 3;
                    eo5.a += (eo5.f + 1 << 1) + C * E;
                    if ((eo5.b / 10 < p.d.b - fu.Z || eo5.b / 10 > p.d.b + (fu.Y + fu.aa) - (4 - eo5.f) * 50 || eo5.a / 10 < p.d.a - fu.Z || eo5.a / 10 > p.d.a + fu.X + fu.Z) && ak.f(40) == 0) {
                        this.a(eo5);
                    }
                    ++n5;
                }
                return;
            }
            case 4: {
                if (ak.f(250) < this.z) {
                    int n6 = ak.c(1, 3);
                    cn.a(86, 0, 0, 0, (short)0, (byte)n6);
                }
                return;
            }
            case 5: {
                int n7 = 0;
                while (n7 < this.b.c()) {
                    eo eo6 = (eo)this.b.a(n7);
                    eo6.b += eo6.j;
                    eo6.a += eo6.i * E;
                    if (eo6.b / 10 < p.d.b - fu.Z || eo6.b / 10 > p.d.b + (fu.Y + fu.aa) || eo6.a / 10 < p.d.a - fu.Z || eo6.a / 10 > p.d.a + fu.X + fu.Z) {
                        this.b.d(eo6);
                        --n7;
                    }
                    ++n7;
                }
                if (this.A > 0 && fu.ak / 1000L - (long)this.B > (long)this.A || this.c || ak.f(350) >= 0) break;
                eo eo7 = null;
                eo7 = new eo();
                this.a(eo7);
                eo7.f = ak.f(4);
                eo7.h = 16 + (ak.f(3) << 2);
                eo7.d = ak.c(-1, 1);
                eo7.g = ak.f(eo7.h);
                eo7.p = ak.f(2);
                eo7.m = (byte)ak.f(20);
                eo7.i = ak.c(2, 8);
                eo7.j = ak.c(2, 12);
                this.b.a(eo7);
            }
        }
    }

    private void a(eo eo2) {
        if (this.c) {
            this.b.d(eo2);
            this.z = this.b.c();
            if (this.b.c() == 0) {
                return;
            }
        } else {
            if (this.a == 5) {
                eo2.b = (p.d.b - fu.aa + ak.f(fu.Y / 2)) * 10;
                eo2.a = E > 0 ? (p.d.a - fu.Z + ak.f(fu.X)) * 10 : (p.d.a + fu.Z + ak.f(fu.X)) * 10;
                eo2.p = ak.f(2);
                eo2.i = ak.c(2, 8);
                eo2.j = ak.c(2, 12);
            } else {
                eo2.b = (p.d.b - fu.aa + ak.f(fu.Y << 1)) * 10;
                eo2.a = (p.d.a - fu.Z + ak.f(fu.X << 1)) * 10;
            }
            if (this.a == 2 || this.a == 3) {
                eo2.f = ak.f(3);
                return;
            }
            if (this.a == 0) {
                eo2.f = ak.c(1, 5);
                return;
            }
            eo2.f = ak.f(4);
        }
    }
}

