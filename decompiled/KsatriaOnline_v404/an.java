/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.FilterInputStream;

public class an {
    public t a = new t();
    public t b = new t();
    public cm[] c;
    public byte[] d;
    public short e;
    private short k;
    private short l;
    public String f = "";
    public byte g = 0;
    public byte h = 0;
    public static byte[][] i = new byte[][]{{0, 0, 1, 2, 3, 1, 1, 1, 1, 1, 1, 1, 1, 1}, {4, 4, 5, 6, 7, 5, 5, 5, 5, 5, 5, 5, 5, 5}};
    public static byte[] j = new byte[]{0, 0, 1, 2, 3, 1, 1, 1, 1};

    public an(byte[] byArray, int n2, boolean bl2) {
        this.e = (short)n2;
        this.a(byArray);
    }

    public an(byte[] byArray) {
        try {
            Object object;
            int n2;
            int n3;
            int n4;
            DataInputStream dataInputStream = new DataInputStream(new ByteArrayInputStream(byArray));
            int n5 = dataInputStream.readByte();
            this.c = new cm[n5];
            for (n4 = 0; n4 < n5; ++n4) {
                this.c[n4] = new cm(dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte(), dataInputStream.readUnsignedByte());
            }
            n4 = dataInputStream.readShort();
            for (n3 = 0; n3 < n4; ++n3) {
                n2 = dataInputStream.readByte();
                t t2 = new t();
                for (int i2 = 0; i2 < n2; ++i2) {
                    object = new cf(dataInputStream.readShort(), dataInputStream.readShort(), dataInputStream.readByte());
                    t2.a(object);
                }
                this.a.a(new as(t2));
            }
            n3 = dataInputStream.readShort();
            this.d = new byte[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                this.d[n2] = (byte)dataInputStream.readShort();
            }
            n2 = dataInputStream.readByte();
            byte by2 = dataInputStream.readByte();
            n3 = dataInputStream.readByte();
            byte[] byArray2 = new byte[n3];
            dataInputStream.read(byArray2);
            object = new ah(byArray2);
            this.b.a(object);
            n3 = dataInputStream.readByte();
            byArray2 = new byte[n3];
            dataInputStream.read(byArray2);
            object = new ah(byArray2);
            this.b.a(object);
            n3 = dataInputStream.readByte();
            byArray2 = new byte[n3];
            dataInputStream.read(byArray2);
            object = new ah(byArray2);
            this.b.a(object);
            n3 = dataInputStream.readByte();
            byArray2 = new byte[n3];
            dataInputStream.read(byArray2);
            object = new ah(byArray2);
            this.b.a(object);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void a(byte[] byArray) {
        short s2 = 0;
        FilterInputStream filterInputStream = null;
        ByteArrayInputStream byteArrayInputStream = null;
        this.a.b();
        this.b.b();
        try {
            int n2;
            int n3;
            byteArrayInputStream = new ByteArrayInputStream(byArray);
            filterInputStream = new DataInputStream(byteArrayInputStream);
            int n4 = ((DataInputStream)filterInputStream).readByte();
            this.c = new cm[n4];
            for (n3 = 0; n3 < n4; ++n3) {
                this.c[n3] = new cm(((DataInputStream)filterInputStream).readUnsignedByte(), ((DataInputStream)filterInputStream).readUnsignedByte(), ((DataInputStream)filterInputStream).readUnsignedByte(), ((DataInputStream)filterInputStream).readUnsignedByte(), ((DataInputStream)filterInputStream).readUnsignedByte());
            }
            n3 = 0;
            boolean bl2 = false;
            int n5 = -1000000;
            int n6 = ((DataInputStream)filterInputStream).readShort();
            for (n2 = 0; n2 < n6; ++n2) {
                int n7 = ((DataInputStream)filterInputStream).readByte();
                t t2 = new t();
                for (int i2 = 0; i2 < n7; ++i2) {
                    cf cf2 = new cf(((DataInputStream)filterInputStream).readShort(), ((DataInputStream)filterInputStream).readShort(), ((DataInputStream)filterInputStream).readByte());
                    cf2.c = ((DataInputStream)filterInputStream).readByte();
                    cf2.d = ((DataInputStream)filterInputStream).readByte();
                    t2.a(cf2);
                    if (n2 != 0) continue;
                    if (n5 < cf2.b + this.c[cf2.e].e) {
                        n5 = cf2.b + this.c[cf2.e].e;
                    }
                    if (n3 >= ez.f(cf2.b)) continue;
                    n3 = ez.f(cf2.b);
                }
                if (n2 == 0 && n5 <= -5) {
                    this.g = (byte)n5;
                }
                this.a.a(new as(t2, null));
            }
            this.k = this.c[0].d;
            this.l = (short)n3;
            s2 = ((DataInputStream)filterInputStream).readShort();
            this.d = new byte[s2];
            for (n2 = 0; n2 < s2; ++n2) {
                this.d[n2] = (byte)((DataInputStream)filterInputStream).readShort();
            }
            s2 = ((DataInputStream)filterInputStream).readByte();
            byte[] byArray2 = new byte[s2];
            ((DataInputStream)filterInputStream).read(byArray2);
            ah ah2 = new ah(byArray2);
            this.b.a(ah2);
            s2 = ((DataInputStream)filterInputStream).readByte();
            byArray2 = new byte[s2];
            ((DataInputStream)filterInputStream).read(byArray2);
            ah2 = new ah(byArray2);
            this.b.a(ah2);
            s2 = ((DataInputStream)filterInputStream).readByte();
            byArray2 = new byte[s2];
            ((DataInputStream)filterInputStream).read(byArray2);
            ah2 = new ah(byArray2);
            this.b.a(ah2);
            s2 = ((DataInputStream)filterInputStream).readByte();
            byArray2 = new byte[s2];
            ((DataInputStream)filterInputStream).read(byArray2);
            ah2 = new ah(byArray2);
            this.b.a(ah2);
            s2 = ((DataInputStream)filterInputStream).readByte();
            byArray2 = new byte[s2];
            ((DataInputStream)filterInputStream).read(byArray2);
            ah2 = new ah(byArray2);
            this.b.a(ah2);
            s2 = ((DataInputStream)filterInputStream).readByte();
            byArray2 = new byte[s2];
            ((DataInputStream)filterInputStream).read(byArray2);
            ah2 = new ah(byArray2);
            this.b.a(ah2);
            s2 = ((DataInputStream)filterInputStream).readByte();
            byArray2 = new byte[s2];
            ((DataInputStream)filterInputStream).read(byArray2);
            ah2 = new ah(byArray2);
            this.b.a(ah2);
            s2 = ((DataInputStream)filterInputStream).readByte();
            byArray2 = new byte[s2];
            ((DataInputStream)filterInputStream).read(byArray2);
            ah2 = new ah(byArray2);
            this.b.a(ah2);
            if (filterInputStream.available() > 0) {
                this.h = ((DataInputStream)filterInputStream).readByte();
                for (int i3 = 0; i3 < n6; ++i3) {
                    as as2 = (as)this.a.a(i3);
                    as2.d = ((DataInputStream)filterInputStream).readByte();
                    as2.e = ((DataInputStream)filterInputStream).readByte();
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            try {
                filterInputStream.close();
            }
            catch (Exception exception) {}
            try {
                byteArrayInputStream.close();
            }
            catch (Exception exception) {}
        }
    }

    public ah a(int n2) {
        return (ah)this.b.a(j[n2]);
    }

    public int a(int n2, int n3, int n4) {
        ah ah2 = (ah)this.b.a(i[n4][n3]);
        if (n2 < ah2.a.length) {
            return ah2.a[n2];
        }
        return 0;
    }

    public int a(int n2, int n3) {
        ah ah2 = (ah)this.b.a(j[n3]);
        if (n2 < ah2.a.length) {
            return ah2.a[n2];
        }
        return 0;
    }

    public void a(n n2, int n3, int n4, int n5, int n6, p p2) {
        if (p2 == null) {
            return;
        }
        n3 = 0;
        as as2 = (as)this.a.a(n3);
        try {
            for (int i2 = 0; i2 < as2.a.a(); ++i2) {
                cf cf2 = (cf)as2.a.a(i2);
                cm cm2 = this.c[cf2.e];
                int n7 = cf2.a;
                if (n6 == 2) {
                    n7 = -n7 - cm2.d;
                }
                n2.a(p2, cm2.b, cm2.c, cm2.d, cm2.e, n6, n4 + n7, n5 + cf2.b, 0, false);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void b(n n2, int n3, int n4, int n5, int n6, p p2) {
        if (p2 == null) {
            return;
        }
        as as2 = (as)this.a.a(n3);
        if (as2 == null || as2.b == null) {
            // empty if block
        }
        try {
            if (as2 != null) {
                for (int i2 = 0; i2 < as2.b.a(); ++i2) {
                    cf cf2 = (cf)as2.b.a(i2);
                    cm cm2 = this.c[cf2.e];
                    int n7 = cf2.a;
                    int n8 = cm2.d;
                    int n9 = cm2.e;
                    short s2 = cm2.b;
                    short s3 = cm2.c;
                    if (s2 > p.a(p2.a)) {
                        s2 = 0;
                    }
                    if (s3 > p.b(p2.a)) {
                        s3 = 0;
                    }
                    if (s2 + n8 > p.a(p2.a)) {
                        n8 = p.a(p2.a) - s2;
                    }
                    if (s3 + n9 > p.b(p2.a)) {
                        n9 = p.b(p2.a) - s3;
                    }
                    if (n6 == 2) {
                        n7 = -n7 - n8;
                    }
                    if (cf2.c != 1) {
                        n2.a(p2, s2, s3, n8, n9, n6, n4 + n7, n5 + cf2.b, 0, false);
                        continue;
                    }
                    n2.a(p2, s2, s3, n8, n9, n6 == 2 ? 0 : 2, n4 + n7, n5 + cf2.b, 0, false);
                }
            }
        }
        catch (Exception exception) {
            System.out.println("loi dataeff: " + this.f);
            exception.printStackTrace();
        }
    }

    public t a() {
        t t2 = new t();
        t t3 = (t)cg.ga.a("" + this.e);
        if (t3 != null) {
            t2 = t3;
        }
        return t2;
    }

    public ah b(int n2, int n3) {
        return (ah)this.b.a(i[n3][n2]);
    }
}

