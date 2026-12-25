/*
 * Decompiled with CFR 0.152.
 */
public class fd {
    public int a;
    public int b;
    public int c;
    public p d;
    public int e = -1;
    public int f;
    public int g;
    public static o h = new o();
    boolean i = false;

    public fd(p p2, int n2, int n3) {
        if (p2 != null) {
            this.d = p2;
            this.a = n2;
            this.b = n3;
            this.c = p.b(p2.a) / n3;
        }
    }

    public void a() {
        if (this.d != null) {
            this.d.a();
        }
    }

    public int b() {
        return this.c;
    }

    public fd(int n2) {
        this.e = n2;
        this.a = ac.bm[n2][0];
        this.b = ac.bm[n2][1];
        this.c = ac.bm[n2][2];
    }

    public static fd a(String string, int n2, int n3) {
        return new fd(fc.a(string), n2, n3);
    }

    public fd(p p2, int n2, int n3, int n4) {
        p p3 = p2;
        this.f = n2;
        this.g = n3;
        this.a = p.a(p3.a) / n2;
        this.b = p.b(p3.a) / n3;
        this.c = n2 * n3 - n4;
    }

    public static fd a(short s2, int n2, int n3, int n4) {
        fd fd2 = (fd)h.a("" + s2);
        if (fd2 == null) {
            fd2 = new fd(s2, n2, n3, n4);
            h.a("" + s2, fd2);
        } else if (fd2.d == null) {
            fi fi2 = ca.o(s2);
            if (fi2 != null && fi2.a != null) {
                fd2.d = fi2.a;
                fd2.f = n2;
                fd2.g = n3;
                fd2.a = p.a(fd2.d.a) / n2;
                fd2.b = p.b(fd2.d.a) / n3;
                if (fd2.d != null || fd2.d.a != null) {
                    fd2.c = n2 * n3 - n4;
                }
            }
        } else {
            fd2.f = n2;
            fd2.g = n3;
            fd2.a = p.a(fd2.d.a) / n2;
            fd2.b = p.b(fd2.d.a) / n3;
            if (fd2.d != null || fd2.d.a != null) {
                fd2.c = n2 * n3 - n4;
            }
        }
        return fd2;
    }

    public fd(int n2, int n3, int n4, int n5, int n6) {
        this.e = n2;
        this.i = true;
        this.f = n3;
        this.g = n4;
        p p2 = p.c("/vantieu/bo.png");
        fi fi2 = new fi(p2);
        if (fi2 != null && fi2.a != null) {
            this.d = fi2.a;
            this.a = p.a(this.d.a) / n3;
            this.b = p.b(this.d.a) / n4;
            if (this.d != null || this.d.a != null) {
                this.c = n3 * n4 - n5;
            }
        }
    }

    public fd(int n2, int n3, int n4, int n5) {
        this.e = n2;
        this.i = true;
        this.f = n3;
        this.g = n4;
        fi fi2 = ca.o((short)n2);
        if (fi2 != null && fi2.a != null) {
            this.d = fi2.a;
            this.a = p.a(this.d.a) / n3;
            this.b = p.b(this.d.a) / n4;
            if (this.d != null || this.d.a != null) {
                this.c = n3 * n4 - n5;
            }
        }
    }

    public void a(int n2, int n3, int n4, int n5, int n6, n n7) {
        if (n2 >= 0 && n2 < this.c) {
            try {
                int n8 = 0;
                int n9 = n2 * this.b;
                n8 = n2 / this.g * this.a;
                n9 = n2 % this.g * this.b;
                n7.a(this.d, n8, n9, this.a, this.b, n5, n3, n4, n6, true);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    public void b(int n2, int n3, int n4, int n5, int n6, n n7) {
        if (this.d == null) {
            p p2 = es.a(this.e);
            if (p2 != null) {
                this.d = p2;
            }
            if (p2.a != null) {
                this.c = p.b(this.d.a) / this.b;
            }
        } else if (n2 >= 0 && n2 < this.c && this.d != null && this.d.a != null) {
            n7.a(this.d, 0, n2 * this.b, this.a, this.b, n5, n3, n4, n6, true);
        }
    }

    public void c(int n2, int n3, int n4, int n5, int n6, n n7) {
        p p2 = es.a(this.e);
        if (p2 != null && p2.a != null) {
            int n8;
            if (n2 > this.c) {
                n2 = this.c;
            }
            if ((n8 = n2 * this.b) > this.b * (this.c - 1) || n8 < 0) {
                n8 = this.b * (this.c - 1);
            }
            n7.a(p2, 0, n8, this.a, this.b, n5, n3, n4, n6, true);
        }
    }

    public void a(int n2, int n3, int n4, int n5, n n6) {
        p p2 = es.a(this.e);
        if (p2 != null && p2.a != null) {
            int n7;
            if (n2 > this.c) {
                n2 = this.c;
            }
            if ((n7 = n2 * this.b) > this.b * (this.c - 1) || n7 < 0) {
                n7 = this.b * (this.c - 1);
            }
            n6.a(p2, 0, n7, this.a, this.b, n5, n3, n4, 0, true);
        }
    }

    public void b(int n2, int n3, int n4, int n5, n n6) {
        if (this.d == null) {
            p p2 = es.a(this.e);
            if (p2 != null) {
                this.d = p2;
            }
            if (this.d.a != null) {
                this.c = p.b(this.d.a) / this.b;
            }
        } else if (n2 >= 0 && n2 < this.c && this.d.a != null) {
            n6.a(this.d, 0, n2 * this.b, this.a, this.b, n5, n3, n4, 0, true);
        }
    }

    public void c(int n2, int n3, int n4, int n5, n n6) {
        if (this.d == null) {
            p p2 = es.a(this.e);
            if (p2 != null) {
                this.d = p2;
            }
            if (this.d.a != null) {
                this.c = p.b(this.d.a) / this.b;
            }
        } else if (n2 >= 0 && n2 < this.c && this.d.a != null) {
            n6.a(this.d, n2 * this.a, n3 * this.b, this.a, this.b, 0, n4, n5, 0, true);
        }
    }
}

