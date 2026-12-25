/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;

public final class at {
    public et a = new et();
    private bi[] k;
    private byte[][] l;
    private byte[] m;
    private byte n;
    private byte o;
    public boolean b;
    public short c;
    public short d;
    public long e;
    int f;
    private int p;
    private int q;
    public int g;
    private byte r;
    public boolean h;
    public boolean i;
    private boolean s;
    public static el j = new el();
    private byte t;
    private long u;
    private long v;

    public at(byte[] byArray, short s2, int n2, int n3) {
        new et();
        this.l = new byte[][]{new byte[1], new byte[1], new byte[1], new byte[1]};
        this.f = 0;
        this.g = 112;
        this.f = s2;
        this.p = n2;
        this.q = n3;
        this.a(byArray);
    }

    public at(byte[] byArray, short s2, int n2, int n3, long l2, byte by2) {
        new et();
        this.l = new byte[][]{new byte[1], new byte[1], new byte[1], new byte[1]};
        this.f = 0;
        this.g = 112;
        this.f = s2;
        this.p = n2;
        this.q = n3;
        this.r = by2;
        this.v = l2;
        this.h = true;
        this.a(byArray);
    }

    public at(short s2, int n2, int n3, byte[] byArray) {
        new et();
        this.l = new byte[][]{new byte[1], new byte[1], new byte[1], new byte[1]};
        this.f = 0;
        this.g = 112;
        this.f = s2;
        this.c = (short)n2;
        this.d = (short)n3;
        this.a(null);
        this.i = true;
    }

    public at(int n2) {
        new et();
        this.l = new byte[][]{new byte[1], new byte[1], new byte[1], new byte[1]};
        this.f = 0;
        this.g = 112;
        this.f = n2;
    }

    private boolean f() {
        if (this.s) {
            return true;
        }
        this.a(null);
        return false;
    }

    public final void a(byte[] byArray) {
        try {
            Object object;
            if (byArray == null || byArray.length == 0) {
                object = (dk)j.a("" + this.f);
                if (object != null && ((dk)object).a != null) {
                    byArray = ((dk)object).a;
                    ((dk)object).b = fu.ak;
                }
                if (object == null) {
                    object = new dk();
                    j.a("" + this.f, object);
                    fq.b((short)this.f, this.g);
                    ((dk)object).b = (int)(dx.a() / 1000L);
                }
            }
            if (byArray != null && byArray.length > 0) {
                int n2;
                object = new DataInputStream(new ByteArrayInputStream(byArray));
                int n3 = ((DataInputStream)object).readByte();
                this.k = new bi[n3];
                int n4 = 0;
                while (n4 < n3) {
                    this.k[n4] = new bi(((DataInputStream)object).readUnsignedByte(), ((DataInputStream)object).readUnsignedByte(), ((DataInputStream)object).readUnsignedByte(), ((DataInputStream)object).readUnsignedByte(), ((DataInputStream)object).readUnsignedByte());
                    ++n4;
                }
                n4 = ((DataInputStream)object).readShort();
                n3 = 0;
                while (n3 < n4) {
                    n2 = ((DataInputStream)object).readByte();
                    et et2 = new et();
                    et et3 = new et();
                    int n5 = 0;
                    while (n5 < n2) {
                        fs fs2 = new fs(((DataInputStream)object).readShort(), ((DataInputStream)object).readShort(), ((DataInputStream)object).readByte());
                        new fs(((DataInputStream)object).readShort(), ((DataInputStream)object).readShort(), ((DataInputStream)object).readByte()).c = ((DataInputStream)object).readByte();
                        fs2.d = ((DataInputStream)object).readByte();
                        if (fs2.d == 0) {
                            et2.a(fs2);
                        } else {
                            et3.a(fs2);
                        }
                        ++n5;
                    }
                    this.a.a(new fk(et2, et3));
                    ++n3;
                }
                n3 = (short)((DataInputStream)object).readUnsignedByte();
                this.m = new byte[n3];
                n2 = 0;
                while (n2 < n3) {
                    this.m[n2] = (byte)((DataInputStream)object).readShort();
                    ++n2;
                }
                ((DataInputStream)object).readByte();
                n3 = ((DataInputStream)object).readByte();
                this.l[0] = new byte[n3];
                n2 = 0;
                while (n2 < n3) {
                    this.l[0][n2] = ((DataInputStream)object).readByte();
                    ++n2;
                }
                n3 = ((DataInputStream)object).readByte();
                this.l[1] = new byte[n3];
                n2 = 0;
                while (n2 < n3) {
                    this.l[1][n2] = ((DataInputStream)object).readByte();
                    ++n2;
                }
                n3 = ((DataInputStream)object).readByte();
                this.l[3] = new byte[n3];
                n2 = 0;
                while (n2 < n3) {
                    this.l[3][n2] = ((DataInputStream)object).readByte();
                    ++n2;
                }
                this.s = true;
                return;
            }
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
        }
    }

    public final void a(bx bx2, int n2, int n3) {
        if (!this.f()) {
            return;
        }
        if (this.n < this.a.c()) {
            fk fk2 = (fk)this.a.a(this.n);
            try {
                et et2 = null;
                et2 = fk2.b;
                int n4 = 0;
                while (n4 < et2.c()) {
                    fs fs2 = (fs)et2.a(n4);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        short s2 = fs2.a;
                        int n5 = bi2.c;
                        int n6 = bi2.d;
                        short s3 = bi2.a;
                        short s4 = bi2.b;
                        int n7 = aq.a(em2.a.a);
                        int n8 = aq.b(em2.a.a);
                        if (s3 > n7) {
                            s3 = 0;
                        }
                        if (s4 > n8) {
                            s4 = 0;
                        }
                        if (s3 + n5 > n7) {
                            n5 = n7 - s3;
                        }
                        if (s4 + n6 > n8) {
                            n6 = n8 - s4;
                        }
                        bx2.a(em2.a, s3, s4, n5, n6, fs2.c == 1 ? 2 : 0, n2 + s2 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n4;
                }
                return;
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void b(bx bx2, int n2, int n3) {
        if (!this.f()) {
            return;
        }
        if (this.n < this.a.c()) {
            Object object = (fk)this.a.a(this.n);
            try {
                object = ((fk)object).a;
                int n4 = 0;
                while (n4 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n4);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        short s2 = fs2.a;
                        int n5 = bi2.c;
                        int n6 = bi2.d;
                        short s3 = bi2.a;
                        short s4 = bi2.b;
                        int n7 = aq.a(em2.a.a);
                        int n8 = aq.b(em2.a.a);
                        if (s3 > n7) {
                            s3 = 0;
                        }
                        if (s4 > n8) {
                            s4 = 0;
                        }
                        if (s3 + n5 > n7) {
                            n5 = n7 - s3;
                        }
                        if (s4 + n6 > n8) {
                            n6 = n8 - s4;
                        }
                        bx2.a(em2.a, s3, s4, n5, n6, fs2.c == 1 ? 2 : 0, n2 + s2 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n4;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void a(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).a;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void b(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).a;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void c(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).a;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void d(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).a;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void e(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).a;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void f(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).a;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void g(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).a;
                n5 = 0;
                while (n5 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n5);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        short s2 = fs2.a;
                        int n6 = bi2.c;
                        int n7 = bi2.d;
                        short s3 = bi2.a;
                        short s4 = bi2.b;
                        int n8 = aq.a(em2.a.a);
                        int n9 = aq.b(em2.a.a);
                        if (s3 > n8) {
                            s3 = 0;
                        }
                        if (s4 > n9) {
                            s4 = 0;
                        }
                        if (s3 + n6 > n8) {
                            n6 = n8 - s3;
                        }
                        if (s4 + n7 > n9) {
                            n7 = n9 - s4;
                        }
                        n8 = fs2.c == 1 ? 2 : 0;
                        bx2.a(em2.a, s3, s4, n6, n7, n8, n2 + s2 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n5;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void h(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).a;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void i(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).b;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void j(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).b;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void k(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).b;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void l(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).b;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void m(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).b;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void n(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).b;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void o(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).b;
                n5 = 0;
                while (n5 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n5);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        short s2 = fs2.a;
                        int n6 = bi2.c;
                        int n7 = bi2.d;
                        short s3 = bi2.a;
                        short s4 = bi2.b;
                        int n8 = aq.a(em2.a.a);
                        int n9 = aq.b(em2.a.a);
                        if (s3 > n8) {
                            s3 = 0;
                        }
                        if (s4 > n9) {
                            s4 = 0;
                        }
                        if (s3 + n6 > n8) {
                            n6 = n8 - s3;
                        }
                        if (s4 + n7 > n9) {
                            n7 = n9 - s4;
                        }
                        n8 = fs2.c == 1 ? 2 : 0;
                        bx2.a(em2.a, s3, s4, n6, n7, n8, n2 + s2 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n5;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final void p(bx bx2, int n2, int n3, int n4, int n5) {
        if (!this.f()) {
            return;
        }
        if (n4 < this.a.c()) {
            Object object = (fk)this.a.a(n4);
            try {
                object = ((fk)object).b;
                int n6 = 0;
                while (n6 < ((et)object).c()) {
                    fs fs2 = (fs)((et)object).a(n6);
                    bi bi2 = this.k[fs2.e];
                    em em2 = fq.a((short)this.f, this.g);
                    if (em2 != null && em2.a != null) {
                        int n7 = fs2.a;
                        int n8 = bi2.c;
                        int n9 = bi2.d;
                        short s2 = bi2.a;
                        short s3 = bi2.b;
                        int n10 = aq.a(em2.a.a);
                        int n11 = aq.b(em2.a.a);
                        if (s2 > n10) {
                            s2 = 0;
                        }
                        if (s3 > n11) {
                            s3 = 0;
                        }
                        if (s2 + n8 > n10) {
                            n8 = n10 - s2;
                        }
                        if (s3 + n9 > n11) {
                            n9 = n11 - s3;
                        }
                        int n12 = n10 = fs2.c == 1 ? 2 : 0;
                        if (n5 == 2 || n5 == 6) {
                            n10 = n10 == 2 ? 0 : 2;
                            n7 = -(n7 + n8);
                        }
                        bx2.a(em2.a, s2, s3, n8, n9, n10, n2 + n7 + this.p, n3 + fs2.b + this.q, 0);
                    }
                    ++n6;
                }
                return;
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
            }
        }
    }

    public final boolean a() {
        return this.r == 1;
    }

    public final boolean b() {
        return this.r == 2;
    }

    public final boolean c() {
        return this.r == 17;
    }

    public final void d() {
        try {
            if (!((at)((Object)exception2)).f()) {
                return;
            }
            if (((at)((Object)exception2)).h && ((at)((Object)exception2)).v - dx.a() < 0L) {
                ((at)((Object)exception2)).b = true;
            }
            ((at)((Object)exception2)).o = (byte)(((at)((Object)exception2)).o + 1);
            if (((at)((Object)exception2)).o >= ((at)((Object)exception2)).m.length) {
                if (((at)((Object)exception2)).i) {
                    ((at)((Object)exception2)).b = true;
                }
                if (((at)((Object)exception2)).h) {
                    ((at)((Object)exception2)).o = 0;
                }
                if (!((at)((Object)exception2)).h && dx.a() - ((at)((Object)exception2)).u > (long)(((at)((Object)exception2)).t * 1000)) {
                    ((at)((Object)exception2)).o = 0;
                    ((at)((Object)exception2)).u = dx.a();
                    ((at)((Object)exception2)).t = (byte)ak.c(1, 8);
                }
            }
            if (((at)((Object)exception2)).o > 0 && ((at)((Object)exception2)).o < ((at)((Object)exception2)).m.length) {
                ((at)((Object)exception2)).n = ((at)((Object)exception2)).m[((at)((Object)exception2)).o];
                return;
            }
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
        }
    }

    public static void e() {
        Object object = j;
        object = ((el)object).a.keys();
        while (object.hasMoreElements()) {
            String string = (String)object.nextElement();
            dk dk2 = (dk)j.a(string);
            if ((fu.ak - dk2.b) / 1000L <= 60L) continue;
            j.a((Object)string);
        }
    }
}

