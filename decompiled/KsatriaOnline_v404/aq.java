/*
 * Decompiled with CFR 0.152.
 */
public class aq
extends bi {
    public static o a = new o();
    public short b;
    public long c = -1L;
    byte d = 0;
    public byte e = 0;

    public aq(int n2) {
        this.b = (short)n2;
    }

    public void a(n n2, int n3, int n4) {
        av av2;
        an an2 = (an)a.a(this.b + "");
        if (an2 != null && (av2 = at.a((short)(this.b + 8700), 112)) != null && av2.a != null) {
            byte[] byArray = aq.a(this.b);
            an2.a(n2, byArray[this.d], n3, n4, 0, av2.a);
        }
    }

    public static void a(byte[][] byArray) {
        for (int i2 = 0; i2 < byArray.length; ++i2) {
            an an2 = new an(byArray[i2]);
            a.a(i2 + "", an2);
        }
    }

    public static byte[] a(int n2) {
        an an2 = (an)a.a(n2 + "");
        if (an2 != null) {
            return an2.d;
        }
        return null;
    }

    public boolean a() {
        if (this.c == -1L) {
            return false;
        }
        return System.currentTimeMillis() - this.c >= 0L && this.d == 0;
    }

    public void h() {
        try {
            byte[] byArray = aq.a(this.b);
            if (byArray != null) {
                this.d = (byte)((this.d + 1) % byArray.length);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        if (this.a()) {
            this.dg = true;
        }
    }

    public void b(n n2) {
        av av2;
        an an2 = (an)a.a(this.b + "");
        if (an2 != null && (av2 = at.a((short)(this.b + 8700), 112)) != null && av2.a != null) {
            byte[] byArray = aq.a(this.b);
            an2.a(n2, byArray[this.d], this.bg, this.bh, 0, av2.a);
        }
    }

    public void a(short s2, short s3) {
    }
}

