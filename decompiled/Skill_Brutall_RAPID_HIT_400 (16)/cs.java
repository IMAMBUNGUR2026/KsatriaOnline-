/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

public final class cs {
    private static et y = new et("LoadMap vecMapItem");
    public static et a = new et("LoadMap vecPointChange");
    public static et b = new et("LoadMap mItemMap");
    public static int[] c;
    public int d;
    public int e;
    public int f;
    private int z;
    private int A;
    private int B;
    private int C = fu.X / l + 1;
    private int D = fu.Y / l + 1;
    public int g;
    public int h;
    public static byte i;
    private static byte E;
    public static byte j;
    public static int k;
    public static int l;
    public int[] m;
    public int[] n;
    public static int[] o;
    public byte[][] p;
    public static aq q;
    public static aq r;
    public static aq s;
    public static int t;
    public static byte u;
    public static byte v;
    public static byte w;
    private int F;
    private int G;
    private int H;
    private int I;
    public static et x;

    static {
        int[] nArray = new int[4];
        nArray[0] = 5;
        nArray[1] = 4;
        nArray[2] = 1;
        c = nArray;
        i = 0;
        E = 0;
        j = 1;
        k = -1;
        l = 24;
        t = 0;
        u = 0;
        v = (byte)10;
        w = 0;
        x = new et("LoadMap Thacnuoc");
    }

    public cs() {
        cs.d();
    }

    public static boolean a() {
        return cn.aQ;
    }

    private static void d() {
        try {
            DataInputStream dataInputStream = aq.b("/table_item");
            short s2 = dataInputStream.readShort();
            short s3 = 0;
            while (s3 < s2) {
                short s4 = dataInputStream.readShort();
                dataInputStream.readByte();
                short s5 = dataInputStream.readShort();
                short s6 = dataInputStream.readShort();
                int n2 = dataInputStream.readByte();
                int[][] nArray = dx.a(n2, 2);
                int n3 = 0;
                while (n3 < n2) {
                    nArray[n3][0] = dataInputStream.readByte();
                    nArray[n3][1] = dataInputStream.readByte();
                    ++n3;
                }
                y.a(new z(s3, s4, s5, s6, nArray));
                s3 = (short)(s3 + 1);
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static void a(byte[] object) {
        try {
            y.d();
            object = new ByteArrayInputStream((byte[])object);
            DataInputStream dataInputStream = new DataInputStream((InputStream)object);
            object = dataInputStream;
            short s2 = dataInputStream.readShort();
            short s3 = 0;
            while (s3 < s2) {
                short s4 = ((DataInputStream)object).readShort();
                ((DataInputStream)object).readByte();
                short s5 = ((DataInputStream)object).readShort();
                short s6 = ((DataInputStream)object).readShort();
                int n2 = ((DataInputStream)object).readByte();
                int[][] nArray = dx.a(n2, 2);
                int n3 = 0;
                while (n3 < n2) {
                    nArray[n3][0] = ((DataInputStream)object).readByte();
                    nArray[n3][1] = ((DataInputStream)object).readByte();
                    ++n3;
                }
                y.a(new z(s3, s4, s5, s6, nArray));
                s3 = (short)(s3 + 1);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final void b(byte[] object) {
        try {
            x.d();
            object = new ByteArrayInputStream((byte[])object);
            DataInputStream dataInputStream = new DataInputStream((InputStream)object);
            this.e = dataInputStream.readByte();
            this.f = dataInputStream.readByte();
            byte by2 = dataInputStream.readByte();
            if (k != by2) {
                k = by2;
                q = null;
                r = null;
                s = null;
                q = aq.a("/tile" + k + ".png");
                if (q == null || cs.q.a == null) {
                    q = cs.a((byte)100, (short)k);
                }
                if (q == null || cs.q.a == null) {
                    q.a().d((short)(k + 10400));
                }
                if ((r = aq.a("/tilewater" + k + ".png")) == null || cs.r.a == null) {
                    r = cs.a((byte)102, (short)k);
                }
                if (r == null || cs.r.a == null) {
                    q.a().d((short)(k + 10500));
                }
                if ((s = aq.a("/tile_small" + k + ".png")) == null || cs.s.a == null) {
                    s = cs.a((byte)101, (short)k);
                }
                if (s == null || cs.s.a == null) {
                    q.a().d((short)(k + 10600));
                }
                DataInputStream dataInputStream2 = aq.b("/tile_map_info_" + k);
                this.G = ((InputStream)dataInputStream2).read();
                this.F = ((InputStream)dataInputStream2).read();
                if (cs.e()) {
                    if (k == 9) {
                        this.G = 127;
                        this.F = 19;
                        this.H = 19;
                        this.I = 26;
                    } else if (k == 10) {
                        this.G = 127;
                        this.F = 5;
                        this.H = 4;
                        this.I = 25;
                    } else if (k == 11) {
                        this.G = 127;
                        this.F = 21;
                        this.H = 20;
                        this.I = 37;
                    } else if (k == 12) {
                        this.G = 127;
                        this.F = 34;
                        this.H = 35;
                        this.I = 44;
                    } else if (k == 13) {
                        this.G = 0;
                        this.F = 47;
                        this.H = 0;
                        this.I = 0;
                    } else if (k == 14) {
                        this.G = 0;
                        this.F = 26;
                        this.H = 0;
                        this.I = 0;
                    } else if (k == 15) {
                        this.G = 0;
                        this.F = 9;
                        this.H = 0;
                        this.I = 0;
                    } else if (k == 16) {
                        this.G = 0;
                        this.F = 42;
                        this.H = 0;
                        this.I = 0;
                    }
                }
            }
            this.g = this.e * l;
            this.h = this.f * l;
            this.z = this.g - fu.X;
            this.A = this.h - fu.Y;
            p.d.a(this.z, this.A, cn.g.aY - fu.Z, cn.g.aZ - fu.aa);
            this.m = new int[this.e * this.f];
            this.n = new int[this.e * this.f];
            this.p = new byte[this.e][this.f];
            this.B = this.e * this.f;
            int n2 = 0;
            while (n2 < this.e * this.f) {
                byte by3 = dataInputStream.readByte();
                this.m[n2] = by3;
                if (!cs.e()) {
                    this.n[n2] = by3 >= this.F || by3 == 0 ? 1 : (by3 >= this.G ? 2 : 0);
                } else {
                    ft ft2;
                    if (k == 9) {
                        if (by3 == 27 || by3 == 28 || by3 == 29 || by3 == 30 || by3 == 31) {
                            ft2 = new ft(by3 - 27, n2 % this.e * 24, n2 / this.e * 24);
                            x.a(ft2);
                        }
                    } else if (k == 10) {
                        if (by3 == 18 || by3 == 19) {
                            ft2 = new ft(by3 - 18 + 5, n2 % this.e * 24, n2 / this.e * 24);
                            x.a(ft2);
                        }
                    } else if (k == 11 && (by3 == 38 || by3 == 39)) {
                        ft2 = new ft(by3 - 38 + 7, n2 % this.e * 24, n2 / this.e * 24);
                        x.a(ft2);
                    }
                    this.n[n2] = by3 >= this.F || by3 == 0 ? 1 : 0;
                }
                ++n2;
            }
            i = 0;
            return;
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
            return;
        }
    }

    public final void c(byte[] object) {
        try {
            int n2;
            int n3;
            Object object2;
            int n4;
            object = new ByteArrayInputStream((byte[])object);
            object = new DataInputStream((InputStream)object);
            b.d();
            int n5 = ((DataInputStream)object).readShort();
            int n6 = 0;
            while (n6 < n5) {
                n4 = ((DataInputStream)object).readShort();
                z z2 = cs.b(n4);
                if (z2 == null) {
                    z2 = cs.b(85);
                }
                object2 = new v(z2.d, z2.e, z2.f, z2.g, z2.m);
                n3 = ((DataInputStream)object).readShort();
                n2 = ((DataInputStream)object).readShort();
                if (!fu.C || z2.m.length > 0) {
                    this.a(n3, n2, z2.m);
                    ((v)object2).a(n3 * l, n2 * l);
                    b.a(object2);
                }
                ++n6;
            }
            if (((FilterInputStream)object).available() > 0 && !fu.C) {
                n6 = ((DataInputStream)object).readShort();
                n4 = 0;
                while (n4 < n6) {
                    int n7 = ((DataInputStream)object).readByte();
                    object2 = "";
                    n3 = 0;
                    while (n3 < n7) {
                        object2 = String.valueOf(object2) + (char)((DataInputStream)object).readByte();
                        ++n3;
                    }
                    n7 = ((DataInputStream)object).readByte();
                    String string = "";
                    n2 = 0;
                    while (n2 < n7) {
                        string = String.valueOf(string) + (char)((DataInputStream)object).readByte();
                        ++n2;
                    }
                    if (!dx.h) {
                        b.a(cn.a((String)object2, string));
                    }
                    ++n4;
                }
            }
            ak.b(b);
            return;
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void a(bx bx2) {
        try {
            int n2 = p.d.a / l - 1;
            int n3 = p.d.b / l - 1;
            if (n2 < 0) {
                n2 = 0;
            }
            if (n3 < 0) {
                n3 = 0;
            }
            int n4 = n2 + this.C + 2;
            int n5 = n3 + this.D + 2;
            if (n4 > this.e) {
                n4 = this.e;
            }
            if (n5 > this.f) {
                n5 = this.f;
            }
            while (n2 < n4) {
                int n6 = n3;
                while (n6 < n5) {
                    if (!eh.h) break;
                    int n7 = this.m[n6 * this.e + n2] - 1;
                    if (!cs.e()) {
                        if (n7 >= this.G - 1 && n7 < this.F - 1 && (fu.aj % 14 < 7 && n2 % 2 == 0 || fu.aj % 14 > 7 && n2 % 2 != 0)) {
                            if (r != null && cs.r.a != null) {
                                bx2.a(r, (n7 - (this.G - 1)) / 10 * l, (n7 - (this.G - 1)) % 10 * l, l, l, 0, n2 * l, n6 * l, 0);
                            }
                        } else if (n7 > -1 && q != null && cs.q.a != null) {
                            bx2.a(q, 0, n7 * l, l, l, 0, n2 * l, n6 * l, 0);
                        }
                    } else if (n7 >= this.H - 1 && n7 < this.I && (fu.aj % 14 < 7 && n2 % 2 == 0 || fu.aj % 14 > 7 && n2 % 2 != 0)) {
                        if (r != null && cs.r.a != null) {
                            bx2.a(r, (n7 - (this.H - 1)) / 10 * l, (n7 - (this.H - 1)) % 10 * l, l, l, 0, n2 * l, n6 * l, 0);
                        }
                    } else if (n7 > -1 && q != null && cs.q.a != null) {
                        bx2.a(q, 0, n7 * l, l, l, 0, n2 * l, n6 * l, 0);
                    }
                    ++n6;
                }
                ++n2;
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final int a(int n2, int n3) {
        int n4 = n3 / l * this.e + n2 / l;
        if (n4 > this.B || n2 < 0 || n2 >= this.z + fu.X || n3 < 0 || n3 >= this.A + fu.Y) {
            return 1;
        }
        return this.n[n4];
    }

    public final int b(int n2, int n3) {
        return n3 / l * this.e + n2 / l;
    }

    private static z b(int n2) {
        int n3 = 0;
        while (n3 < y.c()) {
            z z2 = (z)y.a(n3);
            if (z2.d == n2) {
                return z2;
            }
            ++n3;
        }
        return null;
    }

    private void a(int n2, int n3, int[][] nArray) {
        try {
            int n4 = 0;
            while (n4 < nArray.length) {
                if (n2 + nArray[n4][0] >= 0 && n2 + nArray[n4][0] < this.e && n3 + nArray[n4][1] >= 0 && n3 + nArray[n4][1] < this.f) {
                    this.n[(n3 + nArray[n4][1]) * this.e + (n2 + nArray[n4][0])] = 1;
                }
                ++n4;
            }
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    public final void a(int n2, int n3, int n4, int n5) {
        if (this.e == 0) {
            this.e = 1;
        }
        n2 = this.b(n2, n3);
        n3 = 0;
        while (n3 < n4) {
            int n6 = 0;
            while (n6 < n5) {
                if (n2 % this.e - n4 / 2 + n3 >= 0 && n2 % this.e - n4 / 2 + n3 < this.e && n2 / this.e - n5 / 2 + n6 >= 0 && n2 / this.e - n5 / 2 < this.f) {
                    this.n[(n2 / this.e - n5 / 2 + n6) * this.e + (n2 % this.e - n4 / 2 + n3)] = 1;
                }
                ++n6;
            }
            ++n3;
        }
    }

    public final void b(int n2, int n3, int n4, int n5) {
        if (this.e == 0) {
            this.e = 1;
        }
        n2 = this.b(n2, n3);
        n3 = 0;
        while (n3 < n4) {
            int n6 = 0;
            while (n6 < n5) {
                if (n2 % this.e - n4 / 2 + n3 >= 0 && n2 % this.e - n4 / 2 + n3 < this.e && n2 / this.e - n5 / 2 + n6 >= 0 && n2 / this.e - n5 / 2 < this.f) {
                    this.n[(n2 / this.e - n5 / 2 + n6) * this.e + (n2 % this.e + n3)] = 1;
                }
                ++n6;
            }
            ++n3;
        }
    }

    public static byte b() {
        return (byte)(u + 1);
    }

    public static String c() {
        String string = null;
        long l2 = (cn.U - dx.a()) / 1000L;
        if (l2 <= 0L) {
            return "";
        }
        long l3 = l2 / 3600L;
        long l4 = l2 / 60L;
        long l5 = l2;
        string = l3 > 0L ? String.valueOf(l3) + "h" + l2 % 3600L / 60L + "'" : (l4 > 0L ? String.valueOf(l4) + "p" + l2 % 60L + "s" : String.valueOf(l5) + "s");
        return String.valueOf(cn.T) + string;
    }

    private static aq a(byte by2, short s2) {
        aq aq2 = new aq();
        q.a().a(by2, s2);
        return aq2;
    }

    private static boolean e() {
        return k >= 9;
    }

    public static String a(long l2) {
        String string = null;
        long l3 = (l2 + 3600000L - dx.a()) / 1000L;
        if (l3 <= 0L) {
            return "";
        }
        long l4 = l3 / 60L;
        long l5 = l3;
        string = l4 > 0L ? (l4 < 10L ? (l3 % 60L >= 0L && l3 % 60L < 10L ? "0" + l4 + ":" + "0" + l3 % 60L : "0" + l4 + ":" + l3 % 60L) : (l3 % 60L >= 0L && l3 % 60L < 10L ? String.valueOf(l4) + ":" + "0" + l3 % 60L : String.valueOf(l4) + ":" + l3 % 60L)) : (l5 < 10L ? "0" + l5 + "s" : String.valueOf(l5) + "s");
        return string;
    }

    public static String b(long l2) {
        int n2 = (int)(l2 / 1000L) % 60;
        int n3 = (int)(l2 / 60000L % 60L);
        int n4 = (int)(l2 / 3600000L % 24L);
        if (n2 <= 0 && n4 <= 0 && n3 <= 0) {
            return "0h: 0': 0";
        }
        return String.valueOf(n4) + "h: " + n3 + "': " + n2;
    }

    public static String a(long l2, int n2) {
        String string = null;
        long l3 = (l2 + (long)(n2 * 1000) - dx.a()) / 1000L;
        if (l3 <= 0L) {
            return "";
        }
        long l4 = l3 / 60L;
        long l5 = l3;
        string = l4 > 0L ? (l4 < 10L ? (l3 % 60L >= 0L && l3 % 60L < 10L ? "0" + l4 + ":" + "0" + l3 % 60L : "0" + l4 + ":" + l3 % 60L) : (l3 % 60L >= 0L && l3 % 60L < 10L ? String.valueOf(l4) + ":" + "0" + l3 % 60L : String.valueOf(l4) + ":" + l3 % 60L)) : (l5 < 10L ? "0" + l5 + "s" : String.valueOf(l5) + "s");
        return string;
    }

    public static String a(int n2) {
        int n3 = n2 % 60;
        int n4 = (n2 /= 60) % 60;
        if ((n2 /= 60) > 0) {
            return String.valueOf(n2) + ":" + n4;
        }
        if (n4 > 0) {
            return String.valueOf(n4) + ":" + n3;
        }
        if (n3 < 10) {
            return "0:" + n3;
        }
        return String.valueOf(n3);
    }
}

