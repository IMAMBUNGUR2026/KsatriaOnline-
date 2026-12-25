/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Random;

public class ez {
    private static short[] n;
    public static o a;
    public static String b;
    private static short[] o;
    private static int[] p;
    static int c;
    public static Random d;
    public static final int e = 0;
    public static final int f = 1;
    public static final int g = 2;
    public static final int h = 3;
    public static final int i = 4;
    public static final int j = 5;
    public static final int k = 6;
    public static am[][] l;
    public static cp[][][] m;

    public static final int a(int n2) {
        if (n2 >= 0 && n2 < 90) {
            return n[n2];
        }
        if (n2 >= 90 && n2 < 180) {
            return n[180 - n2];
        }
        if (n2 >= 180 && n2 < 270) {
            return -n[n2 - 180];
        }
        return -n[360 - n2];
    }

    public static final int b(int n2) {
        if (n2 >= 0 && n2 < 90) {
            return o[n2];
        }
        if (n2 >= 90 && n2 < 180) {
            return -o[180 - n2];
        }
        if (n2 >= 180 && n2 < 270) {
            return -o[n2 - 180];
        }
        return o[360 - n2];
    }

    public static final int c(int n2) {
        if (n2 >= 0 && n2 < 90) {
            return p[n2];
        }
        if (n2 >= 90 && n2 < 180) {
            return -p[180 - n2];
        }
        if (n2 >= 180 && n2 < 270) {
            return p[n2 - 180];
        }
        return -p[360 - n2];
    }

    public static final int d(int n2) {
        for (int i2 = 0; i2 <= 90; ++i2) {
            if (p[i2] < n2) continue;
            return i2;
        }
        return 0;
    }

    public static final int a(int n2, int n3) {
        int n4;
        if (n2 != 0) {
            int n5 = Math.abs((n3 << 10) / n2);
            n4 = ez.d(n5);
            if (n3 >= 0 && n2 < 0) {
                n4 = 180 - n4;
            }
            if (n3 < 0 && n2 < 0) {
                n4 = 180 + n4;
            }
            if (n3 < 0 && n2 >= 0) {
                n4 = 360 - n4;
            }
        } else {
            n4 = n3 > 0 ? 90 : 270;
        }
        return n4;
    }

    public static final int e(int n2) {
        if (n2 >= 360) {
            n2 %= 360;
        }
        if (n2 < 0) {
            n2 = 360 + n2 % 360;
        }
        return n2;
    }

    public static final int b(int n2, int n3) {
        int n4 = n3 - n2;
        if (n4 < -180) {
            return n4 + 360;
        }
        if (n4 > 180) {
            return n4 - 360;
        }
        return n4;
    }

    public static int f(int n2) {
        if (n2 < 0) {
            return -n2;
        }
        return n2;
    }

    public static int g(int n2) {
        return d.nextInt(n2);
    }

    public static int h(int n2) {
        int n3 = 0;
        while (n3 == 0) {
            n3 = d.nextInt() % n2;
        }
        return n3;
    }

    public static int c(int n2, int n3) {
        int n4 = n2 + d.nextInt(n3 - n2);
        if (ez.g(2) == 0) {
            n4 = -n4;
        }
        return n4;
    }

    public static int d(int n2, int n3) {
        return n2 + d.nextInt(n3 - n2);
    }

    public static int i(int n2) {
        int n3;
        if (n2 <= 0) {
            return 0;
        }
        int n4 = (n2 + 1) / 2;
        while (Math.abs((n3 = n4) - (n4 = n4 / 2 + n2 / (2 * n4))) > 1) {
        }
        return n4;
    }

    public static float a(float f2) {
        float f3;
        if (f2 <= 0.0f) {
            return 0.0f;
        }
        float f4 = (f2 + 1.0f) / 2.0f;
        while (Math.abs((f3 = f4) - (f4 = f4 / 2.0f + f2 / (2.0f * f4))) > 1.0f) {
        }
        return f4;
    }

    public static int a(int n2, int n3, int n4, int n5) {
        return ez.f(n2 - n4) + ez.f(n3 - n5);
    }

    public static void a(t t2) {
        ez.a(t2, 0, t2.a() - 1);
    }

    private static void a(t t2, int n2, int n3) {
        try {
            if (n3 - n2 <= 0) {
                return;
            }
            bi bi2 = (bi)t2.a(n3);
            int n4 = bi2.bz;
            int n5 = ez.a(t2, n2, n3, n4);
            ez.a(t2, n2, n5 - 1);
            ez.a(t2, n5 + 1, n3);
        }
        catch (Exception exception) {
            s.b("loi Cres 1");
            exception.printStackTrace();
        }
    }

    private static int a(t t2, int n2, int n3, int n4) {
        int n5 = n2 - 1;
        int n6 = n3;
        try {
            while (true) {
                if (((bi)t2.a((int)(++n5))).bz < n4) {
                    continue;
                }
                while (n6 > 0 && ((bi)t2.a((int)(--n6))).bz > n4) {
                }
                if (n5 >= n6) break;
                ez.b(t2, n5, n6);
            }
            ez.b(t2, n5, n3);
        }
        catch (Exception exception) {
            s.b("loi Cres 2");
            exception.printStackTrace();
        }
        return n5;
    }

    private static void b(t t2, int n2, int n3) {
        Object object = t2.a(n3);
        if (((bi)t2.a((int)n3)).bz != ((bi)t2.a((int)n2)).bz) {
            t2.a(t2.a(n2), n3);
            t2.a(object, n2);
        }
    }

    public static void b(t t2) {
        ez.c(t2, 0, t2.a() - 1);
    }

    private static void c(t t2, int n2, int n3) {
        try {
            if (n3 - n2 <= 0) {
                return;
            }
            ew ew2 = (ew)t2.a(n3);
            int n4 = ew2.I;
            int n5 = ez.b(t2, n2, n3, n4);
            ez.c(t2, n2, n5 - 1);
            ez.c(t2, n5 + 1, n3);
        }
        catch (Exception exception) {
            s.b("loi Cres 1");
            exception.printStackTrace();
        }
    }

    private static int b(t t2, int n2, int n3, int n4) {
        int n5 = n2 - 1;
        int n6 = n3;
        try {
            while (true) {
                if (((ew)t2.a((int)(++n5))).I < n4) {
                    continue;
                }
                while (n6 > 0 && ((ew)t2.a((int)(--n6))).I > n4) {
                }
                if (n5 >= n6) break;
                ez.d(t2, n5, n6);
            }
            ez.d(t2, n5, n3);
        }
        catch (Exception exception) {
            s.b("loi Cres 2");
            exception.printStackTrace();
        }
        return n5;
    }

    private static void d(t t2, int n2, int n3) {
        Object object = t2.a(n3);
        if (((ew)t2.a((int)n3)).I != ((ew)t2.a((int)n2)).I) {
            t2.a(t2.a(n2), n3);
            t2.a(object, n2);
        }
    }

    public static void a(ew[] ewArray) {
        ez.a(ewArray, 0, ewArray.length - 1);
    }

    private static void a(ew[] ewArray, int n2, int n3) {
        try {
            if (n3 - n2 <= 0) {
                return;
            }
            int n4 = ewArray[n3].I;
            int n5 = ez.a(ewArray, n2, n3, n4);
            ez.a(ewArray, n2, n5 - 1);
            ez.a(ewArray, n5 + 1, n3);
        }
        catch (Exception exception) {
            s.b("loi Cres 3");
            exception.printStackTrace();
        }
    }

    private static int a(ew[] ewArray, int n2, int n3, int n4) {
        int n5 = n2 - 1;
        int n6 = n3;
        try {
            while (true) {
                if (ewArray[++n5].I < n4) {
                    continue;
                }
                while (n6 > 0 && ewArray[--n6].I > n4) {
                }
                if (n5 >= n6) break;
                ez.b(ewArray, n5, n6);
            }
            ez.b(ewArray, n5, n3);
        }
        catch (Exception exception) {
            s.b("LOI PAINT partitionIt TRONG UTIL");
            exception.printStackTrace();
        }
        return n5;
    }

    private static void b(ew[] ewArray, int n2, int n3) {
        ew ew2 = ewArray[n3];
        if (ewArray[n3].I != ewArray[n2].I) {
            ewArray[n3] = ewArray[n2];
            ewArray[n2] = ew2;
        }
    }

    public static bf[] a(bf[] bfArray) {
        int n2 = bfArray.length;
        for (int i2 = 0; i2 < n2 - 1; ++i2) {
            int n3 = i2;
            for (int i3 = i2 + 1; i3 < n2; ++i3) {
                if (bfArray[i3].a >= bfArray[n3].a) continue;
                n3 = i3;
            }
            if (n3 == i2) continue;
            bf bf2 = bfArray[i2];
            bfArray[i2] = bfArray[n3];
            bfArray[n3] = bf2;
        }
        return bfArray;
    }

    public static t c(t t2) {
        int n2 = t2.a();
        for (int i2 = 0; i2 < n2 - 1; ++i2) {
            int n3 = i2;
            for (int i3 = i2 + 1; i3 < n2; ++i3) {
                if (((gb)t2.a((int)i3)).b >= ((gb)t2.a((int)n3)).b) continue;
                n3 = i3;
            }
            if (n3 == i2) continue;
            ez.e(t2, i2, n3);
        }
        return t2;
    }

    public static t d(t t2) {
        int n2 = t2.a();
        for (int i2 = 0; i2 < n2 - 1; ++i2) {
            int n3 = i2;
            for (int i3 = i2 + 1; i3 < n2; ++i3) {
                if (((gb)t2.a((int)i3)).j >= ((gb)t2.a((int)n3)).j) continue;
                n3 = i3;
            }
            if (n3 == i2) continue;
            ez.e(t2, i2, n3);
        }
        return t2;
    }

    private static void e(t t2, int n2, int n3) {
        Object object = t2.a(n3);
        if (((gb)t2.a((int)n3)).j != ((gb)t2.a((int)n2)).j) {
            t2.a(t2.a(n2), n3);
            t2.a(object, n2);
        }
    }

    public static t e(t t2) {
        int n2 = t2.a();
        for (int i2 = 0; i2 < n2 - 1; ++i2) {
            int n3 = i2;
            for (int i3 = i2 + 1; i3 < n2; ++i3) {
                if (((bg)t2.a((int)i3)).D >= ((bg)t2.a((int)n3)).D) continue;
                n3 = i3;
            }
            if (n3 == i2) continue;
            ez.f(t2, i2, n3);
        }
        return t2;
    }

    private static void f(t t2, int n2, int n3) {
        Object object = t2.a(n3);
        t2.a(t2.a(n2), n3);
        t2.a(object, n2);
    }

    public static int a(InputStream inputStream) {
        byte[] byArray = new byte[1];
        try {
            inputStream.read(byArray, 0, 1);
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            s.c("loi Cres 5");
        }
        return byArray[0];
    }

    public static void a() {
        if (l == null) {
            return;
        }
        for (int i2 = 0; i2 < l.length; ++i2) {
            for (int i3 = 0; i3 < l[i2].length; ++i3) {
                if (l[i2][i3] == null || (eq.au - ez.l[i2][i3].d) / 1000L <= 60L) continue;
                ez.l[i2][i3] = null;
            }
        }
    }

    public static synchronized am e(int n2, int n3) {
        if (l[n2][n3] == null) {
            ez.l[n2][n3] = new am((byte)n2, (short)n3);
        }
        return l[n2][n3];
    }

    public static void a(int n2, int n3, int n4) {
        block18: {
            try {
                InputStream inputStream;
                Object object;
                Object object2;
                bi.fc[n2][n3][n4] = new cq();
                if (s.n) {
                    object2 = new String[]{"kiem/", "songkiem/", "phapsu/", "sung/"};
                    object = null;
                    try {
                        object = p.c("/weapon/" + object2[n2] + n3 + ".img");
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    if (object != null && ((p)object).a != null) {
                        inputStream = null;
                        try {
                            inputStream = p.e("/weapon/" + object2[n2] + n3 + "_data");
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                        if (inputStream != null) {
                            bi.fc[n2][n3][n4].a = object;
                            for (int i2 = 0; i2 < 4; ++i2) {
                                for (int i3 = 0; i3 < 3; ++i3) {
                                    bi.fc[n2][n3][n4].b[i2][i3][0] = (byte)inputStream.read();
                                    bi.fc[n2][n3][n4].b[i2][i3][1] = (byte)inputStream.read();
                                }
                                bi.fc[n2][n3][n4].c[i2][0] = (byte)inputStream.read();
                                bi.fc[n2][n3][n4].c[i2][1] = (byte)inputStream.read();
                            }
                            bi.fc[n2][n3][n4].d = p.b(bi.fc[n2][n3][n4].a.a);
                            return;
                        }
                    }
                }
                if ((object2 = (String[])a.a(n2 + "_" + n3)) == null) {
                    object2 = new fj();
                    a.a(n2 + "_" + n3, object2);
                    object2.f = eq.au;
                    ez.a((byte)n2, (short)n3);
                    bi.fc[n2][n3][n4] = null;
                    break block18;
                }
                if (object2.a != null) {
                    bi.fc[n2][n3][n4].a = object2.a;
                    inputStream = new ByteArrayInputStream(object2.g);
                    object = new DataInputStream(inputStream);
                    fc.a();
                    try {
                        for (int i4 = 0; i4 < 4; ++i4) {
                            for (int i5 = 0; i5 < 3; ++i5) {
                                bi.fc[n2][n3][n4].b[i4][i5][0] = (byte)((InputStream)object).read();
                                bi.fc[n2][n3][n4].b[i4][i5][1] = (byte)((InputStream)object).read();
                            }
                            bi.fc[n2][n3][n4].c[i4][0] = (byte)((InputStream)object).read();
                            bi.fc[n2][n3][n4].c[i4][1] = (byte)((InputStream)object).read();
                        }
                        bi.fc[n2][n3][n4].d = p.b(bi.fc[n2][n3][n4].a.a);
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                    a.c(object2);
                    break block18;
                }
                if ((eq.au - object2.f) / 1000L >= 15L) {
                    ez.a((byte)n2, (short)n3);
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
                s.b("loi Cres 7");
            }
        }
        fc.a();
    }

    public static void a(byte by2, short s2) {
        fj fj2 = (fj)a.a(by2 + "_" + s2);
        if (fj2 != null) {
            fj2.f = eq.au;
        }
        gq.a().a((byte)(by2 + 50), s2);
    }

    public static cp b(int n2, int n3, int n4) {
        try {
            String[] stringArray = new String[]{"kiem/", "songkiem/", "phapsu/", "sung/"};
            ez.m[n2][n3][n4] = new cp();
            ez.m[n2][n3][n4].g = p.c("/wps/" + stringArray[n2] + n3 + ".img");
            DataInputStream dataInputStream = p.e("/wps/" + stringArray[n2] + n3 + "_data");
            if (dataInputStream != null) {
                for (int i2 = 0; i2 < 4; ++i2) {
                    for (int i3 = 0; i3 < 8; ++i3) {
                        ez.m[n2][n3][n4].a[i2][i3] = ((InputStream)dataInputStream).read();
                        ez.m[n2][n3][n4].b[i2][i3] = ((InputStream)dataInputStream).read();
                        ez.m[n2][n3][n4].c[i2][i3] = ez.a(dataInputStream);
                        ez.m[n2][n3][n4].d[i2][i3] = ez.a(dataInputStream);
                        ez.m[n2][n3][n4].e[i2][i3] = ((InputStream)dataInputStream).read();
                        ez.m[n2][n3][n4].f[i2][i3] = ((InputStream)dataInputStream).read();
                    }
                }
            }
            fc.a();
        }
        catch (IOException iOException) {
            ez.m[n2][n3][n4] = null;
            s.b("loi Cres 8");
            iOException.printStackTrace();
        }
        return m[n2][n3][n4];
    }

    public static cq c(int n2, int n3, int n4) {
        if (bi.fc[n2][n3][n4] == null) {
            ge.a.a(n2, n3, n4);
        }
        return bi.fc[n2][n3][n4];
    }

    public static cp d(int n2, int n3, int n4) {
        if (m[n3][n4] == null) {
            ge.a.a(n3, n4);
        }
        return m[n2][n3][n4];
    }

    public static byte[] a(byte[] byArray) {
        if (byArray != null) {
            for (int i2 = 0; i2 < byArray.length; ++i2) {
                byArray[i2] = ~byArray[i2];
            }
        }
        return byArray;
    }

    public static void a(String string, byte[] byArray) {
        TemMidlet.saveRMS(string, byArray);
    }

    public static byte[] a(String string) {
        return TemMidlet.loadRMS(string);
    }

    public static String b(String string) {
        byte[] byArray = ez.a(string);
        if (byArray == null) {
            return null;
        }
        try {
            String string2 = new String(byArray, "UTF-8");
            return string2;
        }
        catch (Exception exception) {
            return new String(byArray);
        }
    }

    public static void a(String string, String string2) {
        try {
            ez.a(string, string2.getBytes("UTF-8"));
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void a(byte by2, byte[] byArray) {
        gq.a().a((byte)0, by2, byArray);
    }

    public static void b(String string, String string2) {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeUTF(string2);
            ez.a(string, byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static boolean a(int n2, int n3, int n4, int n5, int n6, int n7, int n8, int n9) {
        return n2 <= n5 && n3 >= n4 && n6 <= n9 && n7 >= n8;
    }

    public static boolean c(String string) {
        return string.compareTo("isLowDevice") != 0 && string.compareTo("isQty") != 0 && string.compareTo("user_pass") != 0 && string.compareTo("isIndexPart") != 0 && string.compareTo("isIndexServer") != 0;
    }

    public static int f(int n2, int n3) {
        int n4 = d.nextInt(2);
        if (n4 == 0) {
            return n2;
        }
        return n3;
    }

    public static int j(int n2) {
        return d.nextInt(n2);
    }

    public static void b() {
        try {
            byte[] byArray = ez.a("taitho");
            if (byArray != null) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
                DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                dg.aA = dataInputStream.readByte();
                dg.p = dg.aA == 0 ? 55 : 85;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static void c() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(dg.aA);
            ez.a("taitho", byteArrayOutputStream.toByteArray());
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static void d() {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeByte(s.g);
            ez.a(b, byteArrayOutputStream.toByteArray());
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    static {
        int n2;
        n = new short[]{0, 18, 36, 54, 71, 89, 107, 125, 143, 160, 178, 195, 213, 230, 248, 265, 282, 299, 316, 333, 350, 367, 384, 400, 416, 433, 449, 465, 481, 496, 512, 527, 543, 558, 573, 587, 602, 616, 630, 644, 658, 672, 685, 698, 711, 724, 737, 749, 761, 773, 784, 796, 807, 818, 828, 839, 849, 859, 868, 878, 887, 896, 904, 912, 920, 928, 935, 943, 949, 956, 962, 968, 974, 979, 984, 989, 994, 998, 1002, 1005, 1008, 1011, 1014, 1016, 1018, 1020, 1022, 1023, 1023, 1024, 1024};
        a = new o();
        b = "region_Rms";
        o = new short[91];
        p = new int[91];
        for (n2 = 0; n2 <= 90; ++n2) {
            ez.o[n2] = n[90 - n2];
            ez.p[n2] = o[n2] == 0 ? Integer.MAX_VALUE : (n[n2] << 10) / o[n2];
        }
        c = 1;
        d = new Random();
        l = new am[7][];
        for (n2 = 0; n2 < l.length; ++n2) {
            ez.l[n2] = new am[256];
        }
        m = new cp[4][5][3];
    }
}

