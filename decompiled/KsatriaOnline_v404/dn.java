/*
 * Decompiled with CFR 0.152.
 */
public class dn {
    public t a = new t("ChatDetail vecDetail");
    String b;
    String c;
    byte d = (byte)-1;
    boolean e = false;
    public j f;
    public byte g = 0;
    public static final byte h = 0;
    public static final byte i = 1;
    public static final byte j = 2;
    int k = 0;
    int l = 0;
    byte m = 0;
    public static final byte n = 0;
    public static final byte o = 1;

    public dn(String string, byte by2) {
        this.b = string;
        this.g = by2;
        if (this.g == 0) {
            this.f = new j(eq.i.v + 5, eq.i.w + eq.i.u - (j.b() + 5), eq.i.t - 10);
            this.f.aa = false;
        } else if (this.g == 2) {
            this.c = string;
            this.b = fq.bk;
        }
        this.m = string.compareTo(fq.fT) == 0 || string.compareTo(fq.dg) == 0 || string.compareTo(fq.fS) == 0 ? (byte)1 : 0;
    }

    public void a(String string, String string2) {
        if (string.length() > 0) {
            String[] stringArray = m.x.b(string, eq.i.t - eq.i.F * 2 - 8);
            bm[] bmArray = this.a(stringArray, this.b(string2));
            if (bmArray != null) {
                for (int i2 = 0; i2 < bmArray.length; ++i2) {
                    this.a.a(bmArray[i2]);
                }
            }
            this.a();
            if (this.k > 0 && eq.y != null && eq.y == eq.i && dx.k != null && dx.k == this) {
                eq.i.b(stringArray.length);
            }
            if (dx.k != null && dx.k != this && this.b.compareTo(fq.dg) != 0) {
                this.e = true;
                this.d = (byte)ez.d(1, 11);
            }
        }
    }

    public void a(String string) {
        String string2 = "";
        if (this.f != null) {
            string2 = this.f.l();
        }
        if (string2.length() > 0) {
            String[] stringArray = m.x.b(cx.g.cX + ": " + string2, eq.i.t - eq.i.F * 2 - 8);
            bm[] bmArray = this.a(stringArray, this.b(string));
            if (bmArray != null) {
                for (int i2 = 0; i2 < bmArray.length; ++i2) {
                    this.a.a(bmArray[i2]);
                }
            }
            this.a();
            if (dx.k != null && dx.k == this) {
                eq.i.b(stringArray.length);
            }
            gq.a().a(this.b, string2);
        }
        if (this.f != null) {
            this.f.b("");
        }
    }

    public void a() {
        this.k = this.a.a() * eq.aj - (eq.i.u - dw.aa - 10 - (this.g == 0 ? j.b() + 2 : 0));
        if (this.k < 0) {
            this.k = 0;
        }
    }

    public bm[] a(String[] stringArray, byte by2) {
        if (stringArray == null || stringArray.length == 0) {
            return null;
        }
        bm[] bmArray = new bm[stringArray.length];
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            bmArray[i2] = new bm(stringArray[i2], by2);
        }
        return bmArray;
    }

    private byte b(String string) {
        byte by2 = 0;
        if (this.m == 1) {
            by2 = this.l % 2 == 0 ? (byte)0 : 5;
            ++this.l;
        } else {
            by2 = string.compareTo(cx.g.cX) == 0 ? (byte)5 : 0;
        }
        return by2;
    }
}

