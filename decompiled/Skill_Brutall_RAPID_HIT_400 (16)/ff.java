/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;

public final class ff {
    public static el a = new el();
    private byte c;
    private short d;
    public long b = 0L;
    private long e = 0L;
    private int[][] f;
    private int[][] g;
    private int[][] h;
    private int[][] i;
    private int[][] j;
    private int[][] k;
    private aq l = null;
    private static byte[][] m;

    static {
        byte[][] byArrayArray = new byte[7][];
        byte[] byArray = new byte[6];
        byArray[2] = 1;
        byArray[3] = 2;
        byArray[4] = 3;
        byArray[5] = 4;
        byArrayArray[0] = byArray;
        byte[] byArray2 = new byte[6];
        byArray2[2] = 1;
        byArray2[3] = 2;
        byArray2[4] = 3;
        byArray2[5] = 4;
        byArrayArray[1] = byArray2;
        byArrayArray[2] = new byte[6];
        byArrayArray[3] = new byte[6];
        byArrayArray[4] = new byte[6];
        byArrayArray[5] = new byte[6];
        byte[] byArray3 = new byte[6];
        byArray3[1] = 1;
        byArray3[3] = 1;
        byArray3[5] = 1;
        byArrayArray[6] = byArray3;
        m = byArrayArray;
    }

    private void a(byte by2, short s2) {
        DataInputStream dataInputStream;
        Object object;
        if (dx.j && this.e == 0L) {
            this.e = fu.ak;
            object = null;
            try {
                object = aq.a("/c/" + dq.a[by2] + "/b" + s2 + "_" + dq.a[by2] + ".png");
            }
            catch (Exception exception) {
                object = null;
            }
            if (object != null && ((aq)object).a != null) {
                dataInputStream = null;
                try {
                    dataInputStream = aq.b("/c/" + dq.a[by2] + "/b" + s2 + "_" + dq.a[by2] + "_data");
                }
                catch (Exception exception) {
                    // empty catch block
                }
                if (dataInputStream != null) {
                    this.l = object;
                    dq.a();
                    try {
                        int n2 = 0;
                        while (n2 < 3) {
                            by2 = 0;
                            while (by2 < this.f[n2].length) {
                                this.f[n2][by2] = ((InputStream)dataInputStream).read();
                                this.g[n2][by2] = ((InputStream)dataInputStream).read();
                                this.h[n2][by2] = ((InputStream)dataInputStream).read();
                                this.i[n2][by2] = ((InputStream)dataInputStream).read();
                                by2 = (byte)(by2 + 1);
                            }
                            ++n2;
                        }
                        n2 = 0;
                        while (n2 < 4) {
                            by2 = 0;
                            while (by2 < 6) {
                                this.j[n2][by2] = ak.a(dataInputStream);
                                this.k[n2][by2] = ak.a(dataInputStream);
                                by2 = (byte)(by2 + 1);
                            }
                            ++n2;
                        }
                        return;
                    }
                    catch (Exception exception) {
                        String cfr_ignored_0 = "loi ham char par" + exception.toString();
                        exception.printStackTrace();
                        return;
                    }
                }
            }
        }
        if ((object = (cw)a.a(String.valueOf(by2) + "_" + s2)) == null) {
            this.b = fu.ak;
            object = new cw();
            a.a(String.valueOf(by2) + "_" + s2, object);
            this.b(by2, s2);
            return;
        }
        if (((cw)object).a != null) {
            this.l = ((cw)object).a;
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(((cw)object).c);
            dataInputStream = new DataInputStream(byteArrayInputStream);
            dq.a();
            try {
                by2 = 0;
                while (by2 < 3) {
                    s2 = 0;
                    while (s2 < this.f[by2].length) {
                        this.f[by2][s2] = ((InputStream)dataInputStream).read();
                        this.g[by2][s2] = ((InputStream)dataInputStream).read();
                        this.h[by2][s2] = ((InputStream)dataInputStream).read();
                        this.i[by2][s2] = ((InputStream)dataInputStream).read();
                        s2 = (short)(s2 + 1);
                    }
                    by2 = (byte)(by2 + 1);
                }
                by2 = 0;
                while (by2 < 4) {
                    s2 = 0;
                    while (s2 < 6) {
                        this.j[by2][s2] = ak.a(dataInputStream);
                        this.k[by2][s2] = ak.a(dataInputStream);
                        s2 = (short)(s2 + 1);
                    }
                    by2 = (byte)(by2 + 1);
                }
            }
            catch (Exception exception) {
                Exception exception2 = exception;
                exception.printStackTrace();
            }
            a.a(object);
            return;
        }
        if ((fu.ak - this.b) / 1000L >= 15L) {
            this.b(by2, s2);
        }
    }

    public ff(byte by2, short s2) {
        this.c = by2;
        this.d = s2;
        this.j = dx.a(4, 6);
        this.k = dx.a(4, 6);
        int n2 = 0;
        switch (by2) {
            case 0: 
            case 1: {
                n2 = 5;
                break;
            }
            case 2: 
            case 3: 
            case 4: 
            case 5: {
                n2 = 1;
                break;
            }
            case 6: {
                n2 = 2;
            }
        }
        this.f = dx.a(4, n2);
        this.g = dx.a(4, n2);
        this.h = dx.a(4, n2);
        this.i = dx.a(4, n2);
        this.a(by2, s2);
    }

    public final void a(bx bx2, int n2, int n3, int n4, int n5) {
        try {
            if (this.c < 0) {
                return;
            }
            int n6 = n4;
            if (n6 > 2) {
                n6 = 2;
            }
            if (this.l != null && this.l.a != null) {
                int n7 = this.j[n4][n5];
                int n8 = this.k[n4][n5];
                if (n4 > 2) {
                    n7 = -this.j[n6][n5] - this.h[n6][m[this.c][n5]];
                    n8 = this.k[n6][n5];
                }
                bx2.a(this.l, this.f[n6][m[this.c][n5]], this.g[n6][m[this.c][n5]], this.h[n6][m[this.c][n5]], this.i[n6][m[this.c][n5]], n4 > 2 ? 2 : 0, n2 + n7, n3 + n8, 0);
                this.b = fu.ak;
                return;
            }
            this.a(this.c, this.d);
            return;
        }
        catch (Exception exception) {
            String cfr_ignored_0 = "loi day ne " + this.d;
            return;
        }
    }

    public final void b(bx bx2, int n2, int n3, int n4, int n5) {
        if (this.c < 0) {
            return;
        }
        if (this.l != null && this.l.a != null) {
            bx2.a(this.l, this.f[0][m[this.c][0]], this.g[0][m[this.c][0]], this.h[0][m[this.c][0]], this.i[0][m[this.c][0]], 0, n2 + this.j[0][0], n3 - this.i[0][m[this.c][0]] / 2, 0);
            this.b = fu.ak;
            return;
        }
        this.a(this.c, this.d);
        bx2.a(cg.an, 0, fu.aj % 12 << 4, 16, 16, 0, n2, n3, 3);
    }

    private void b(byte by2, short s2) {
        this.b = fu.ak;
        q.a().a(by2, s2);
    }
}

