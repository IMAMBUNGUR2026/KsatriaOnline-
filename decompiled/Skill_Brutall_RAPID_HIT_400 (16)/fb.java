/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;

public final class fb {
    private et b = new et();
    private et c = new et();
    private bi[] d;
    private byte[] e;
    private String f = "";
    public byte a = 0;
    private static byte[][] g;

    static {
        byte[][] byArrayArray = new byte[2][];
        byte[] byArray = new byte[14];
        byArray[2] = 1;
        byArray[3] = 2;
        byArray[4] = 3;
        byArray[5] = 1;
        byArray[6] = 1;
        byArray[7] = 1;
        byArray[8] = 1;
        byArray[9] = 1;
        byArray[10] = 1;
        byArray[11] = 1;
        byArray[12] = 1;
        byArray[13] = 1;
        byArrayArray[0] = byArray;
        byArrayArray[1] = new byte[]{4, 4, 5, 6, 7, 5, 5, 5, 5, 5, 5, 5, 5, 5};
        g = byArrayArray;
        byte[] byArray2 = new byte[9];
        byArray2[2] = 1;
        byArray2[3] = 2;
        byArray2[4] = 3;
        byArray2[5] = 1;
        byArray2[6] = 1;
        byArray2[7] = 1;
        byArray2[8] = 1;
    }

    public fb(byte[] byArray, int n2) {
        this.a(byArray);
    }

    private void a(byte[] object) {
        int n2 = 0;
        FilterInputStream filterInputStream = null;
        ByteArrayInputStream byteArrayInputStream = null;
        this.b.d();
        this.c.d();
        try {
            try {
                byteArrayInputStream = new ByteArrayInputStream((byte[])object);
                filterInputStream = new DataInputStream(byteArrayInputStream);
                int n3 = ((DataInputStream)filterInputStream).readByte();
                this.d = new bi[n3];
                n2 = 0;
                while (n2 < n3) {
                    this.d[n2] = new bi(((DataInputStream)filterInputStream).readUnsignedByte(), ((DataInputStream)filterInputStream).readUnsignedByte(), ((DataInputStream)filterInputStream).readUnsignedByte(), ((DataInputStream)filterInputStream).readUnsignedByte(), ((DataInputStream)filterInputStream).readUnsignedByte());
                    ++n2;
                }
                n3 = -1000000;
                int n4 = ((DataInputStream)filterInputStream).readShort();
                int n5 = 0;
                while (n5 < n4) {
                    n2 = ((DataInputStream)filterInputStream).readByte();
                    et et2 = new et();
                    int n6 = 0;
                    while (n6 < n2) {
                        fs fs2 = new fs(((DataInputStream)filterInputStream).readShort(), ((DataInputStream)filterInputStream).readShort(), ((DataInputStream)filterInputStream).readByte());
                        new fs(((DataInputStream)filterInputStream).readShort(), ((DataInputStream)filterInputStream).readShort(), ((DataInputStream)filterInputStream).readByte()).c = ((DataInputStream)filterInputStream).readByte();
                        fs2.d = ((DataInputStream)filterInputStream).readByte();
                        et2.a(fs2);
                        if (n5 == 0 && n3 < fs2.b + this.d[fs2.e].d) {
                            n3 = fs2.b + this.d[fs2.e].d;
                        }
                        ++n6;
                    }
                    if (n5 == 0 && n3 <= -5) {
                        this.a = (byte)n3;
                    }
                    this.b.a(new fk(et2, null));
                    ++n5;
                }
                n2 = ((DataInputStream)filterInputStream).readShort();
                this.e = new byte[n2];
                n5 = 0;
                while (n5 < n2) {
                    this.e[n5] = (byte)((DataInputStream)filterInputStream).readShort();
                    ++n5;
                }
                byte by2 = ((DataInputStream)filterInputStream).readByte();
                n2 = by2;
                byte[] byArray = new byte[by2];
                ((DataInputStream)filterInputStream).read(byArray);
                ee ee2 = new ee(byArray);
                this.c.a(ee2);
                byte by3 = ((DataInputStream)filterInputStream).readByte();
                byArray = new byte[by3];
                ((DataInputStream)filterInputStream).read(byArray);
                ee ee3 = new ee(byArray);
                this.c.a(ee3);
                byte by4 = ((DataInputStream)filterInputStream).readByte();
                byArray = new byte[by4];
                ((DataInputStream)filterInputStream).read(byArray);
                ee ee4 = new ee(byArray);
                this.c.a(ee4);
                byte by5 = ((DataInputStream)filterInputStream).readByte();
                byArray = new byte[by5];
                ((DataInputStream)filterInputStream).read(byArray);
                ee ee5 = new ee(byArray);
                this.c.a(ee5);
                byte by6 = ((DataInputStream)filterInputStream).readByte();
                byArray = new byte[by6];
                ((DataInputStream)filterInputStream).read(byArray);
                ee ee6 = new ee(byArray);
                this.c.a(ee6);
                byte by7 = ((DataInputStream)filterInputStream).readByte();
                byArray = new byte[by7];
                ((DataInputStream)filterInputStream).read(byArray);
                ee ee7 = new ee(byArray);
                this.c.a(ee7);
                byte by8 = ((DataInputStream)filterInputStream).readByte();
                byArray = new byte[by8];
                ((DataInputStream)filterInputStream).read(byArray);
                ee ee8 = new ee(byArray);
                this.c.a(ee8);
                byte by9 = ((DataInputStream)filterInputStream).readByte();
                byArray = new byte[by9];
                ((DataInputStream)filterInputStream).read(byArray);
                ee ee9 = new ee(byArray);
                this.c.a(ee9);
                if (filterInputStream.available() > 0) {
                    ((DataInputStream)filterInputStream).readByte();
                    int n7 = 0;
                    while (n7 < n4) {
                        this.b.a(n7);
                        ((DataInputStream)filterInputStream).readByte();
                        ((DataInputStream)filterInputStream).readByte();
                        ++n7;
                    }
                }
            }
            catch (Exception exception) {
                object = exception;
                exception.printStackTrace();
                try {
                    filterInputStream.close();
                }
                catch (Exception exception2) {}
                try {
                    byteArrayInputStream.close();
                    return;
                }
                catch (Exception exception3) {
                    return;
                }
            }
        }
        catch (Throwable throwable) {
            try {
                filterInputStream.close();
            }
            catch (Exception exception) {}
            try {
                byteArrayInputStream.close();
            }
            catch (Exception exception) {}
            throw throwable;
        }
        try {
            filterInputStream.close();
        }
        catch (Exception exception) {}
        try {
            byteArrayInputStream.close();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    public final int a(int n2, int n3, int n4) {
        ee ee2 = (ee)((fb)((Object)ee2)).c.a(g[n4][n3]);
        if (n2 < ee2.a.length) {
            return ee2.a[n2];
        }
        return 0;
    }

    public final void a(bx bx2, int n2, int n3, int n4, int n5, aq aq2) {
        if (aq2 == null) {
            return;
        }
        fk fk2 = (fk)this.b.a(n2);
        if (fk2 != null) {
            fk2.getClass();
        }
        try {
            if (fk2 != null) {
                int n6 = 0;
                while (n6 < fk2.a.c()) {
                    int n7;
                    int n8;
                    int n9;
                    short s2;
                    short s3;
                    aq aq3;
                    bx bx3;
                    fs fs2 = (fs)fk2.a.a(n6);
                    bi bi2 = this.d[fs2.e];
                    int n10 = fs2.a;
                    int n11 = bi2.c;
                    int n12 = bi2.d;
                    short s4 = bi2.a;
                    short s5 = bi2.b;
                    if (s4 > aq.a(aq2.a)) {
                        s4 = 0;
                    }
                    if (s5 > aq.b(aq2.a)) {
                        s5 = 0;
                    }
                    if (s4 + n11 > aq.a(aq2.a)) {
                        n11 = aq.a(aq2.a) - s4;
                    }
                    if (s5 + n12 > aq.b(aq2.a)) {
                        n12 = aq.b(aq2.a) - s5;
                    }
                    if (n5 == 2) {
                        n10 = -n10 - n11;
                    }
                    if (fs2.c != 1) {
                        bx3 = bx2;
                        aq3 = aq2;
                        s3 = s4;
                        s2 = s5;
                        n9 = n11;
                        n8 = n12;
                        n7 = n5;
                    } else {
                        bx3 = bx2;
                        aq3 = aq2;
                        s3 = s4;
                        s2 = s5;
                        n9 = n11;
                        n8 = n12;
                        n7 = n5 == 2 ? 0 : 2;
                    }
                    bx3.a(aq3, s3, s2, n9, n8, n7, n3 + n10, n4 + fs2.b, 0);
                    ++n6;
                }
                return;
            }
        }
        catch (Exception exception) {
            System.out.println("loi dataeff: " + this.f);
            exception.printStackTrace();
        }
    }

    public final ee a(int n2, int n3) {
        return (ee)this.c.a(g[n3][n2]);
    }
}

