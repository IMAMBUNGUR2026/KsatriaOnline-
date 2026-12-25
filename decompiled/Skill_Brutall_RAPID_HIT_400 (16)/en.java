/*
 * Decompiled with CFR 0.152.
 */
public final class en {
    public short a;
    public int b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;
    public int m;
    public long n;
    public byte o = 0;
    public dw[] p = null;
    public boolean q = false;

    public en(int n2, short s2, String string, byte by2) {
        this.b = n2;
        this.a = s2;
        this.c = string.toUpperCase();
        this.o = by2;
    }

    public final void a(String string, short s2, short s3, short s4, short s5, short s6, String string2, String string3, String string4, long l2, int n2, dw[] dwArray) {
        this.d = string;
        this.j = s2;
        this.m = s3;
        this.k = s4;
        this.h = s5;
        this.i = s6;
        this.e = string2;
        this.g = string3;
        this.f = string4;
        this.n = l2;
        this.l = n2;
        this.p = dwArray;
    }

    public final int a() {
        if (this.o == 127) {
            return 13;
        }
        if (this.o == 126) {
            return 7;
        }
        return -1;
    }

    public static String a(byte by2) {
        if (by2 >= 121 && by2 <= 127) {
            return df.gy[127 - by2];
        }
        return "";
    }
}

