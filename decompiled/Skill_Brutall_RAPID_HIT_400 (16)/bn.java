/*
 * Decompiled with CFR 0.152.
 */
public final class bn
extends dy {
    private String a;
    private int b;
    private int c;
    private o z;
    private boolean A = false;

    public bn(String string, int n2, int n3, int n4) {
        this.A = false;
        this.a = string;
        this.g = n2;
        this.h = n3 + ak.g(5);
        this.b = n4;
        this.z = o.f;
        if (this.b < 0) {
            this.z = fm.b(-n4);
        } else {
            switch (n4) {
                case 1: {
                    this.z = o.o;
                    break;
                }
                case 2: 
                case 6: 
                case 7: 
                case 9: {
                    this.A = true;
                    break;
                }
                case 3: {
                    break;
                }
                case 4: {
                    break;
                }
                case 5: {
                    this.z = o.j;
                    break;
                }
                case 8: {
                    this.z = fm.a(n4);
                    break;
                }
                case 10: {
                    this.z = o.d;
                    break;
                }
                case 11: {
                    this.z = o.e;
                }
            }
        }
        if (this.A) {
            this.p = -ak.c(11, 14);
            this.c = ak.c(20, 25);
            return;
        }
        this.p = -ak.c(2, 4);
        this.c = ak.c(24, 32);
    }

    public bn(String string, int n2, int n3, int n4, int n5) {
        this.a = string;
        this.g = n2;
        this.h = n3 + ak.g(5);
        this.b = n4;
        this.z = o.f;
        this.p = -ak.c(11, 14);
        this.A = true;
        this.c = ak.c(20, 25);
        if (this.b < 0) {
            this.z = fm.b(-n5);
            return;
        }
        switch (n4) {
            case 8: {
                this.z = fm.a(n5);
            }
        }
    }

    public final void a(bx bx2) {
        switch (this.b) {
            case 2: {
                cg.a(bx2, this.a, this.g, this.h, 2);
                return;
            }
            case 6: {
                cg.a(bx2, this.a, this.g, this.h, 2, (byte)4);
                return;
            }
            case 7: {
                cg.a(bx2, this.a, this.g, this.h, 2, (byte)2);
                return;
            }
            case 4: {
                cg.a(bx2, this.a, this.g, this.h, 2, (byte)1);
                return;
            }
            case 3: {
                cg.a(bx2, this.a, this.g, this.h, 2, (byte)5);
                return;
            }
            case 1: 
            case 5: {
                this.z.a(bx2, this.a, this.g, this.h, 2, false);
                return;
            }
            case 9: {
                cg.a(bx2, this.a, this.g, this.h, 2, (byte)6);
                return;
            }
        }
        this.z.a(bx2, this.a, this.g, this.h, 2, false);
    }

    public final void a() {
        ++this.k;
        if (this.A) {
            ++this.p;
        }
        super.a();
        if (this.k >= this.c) {
            this.y = true;
        }
    }
}

