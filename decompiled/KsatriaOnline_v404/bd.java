/*
 * Decompiled with CFR 0.152.
 */
public class bd
extends ey {
    public int a;
    public int b;
    public int c;
    public int d;
    public String e;
    public String f;
    public static final byte g = 0;
    public static final byte h = 1;
    public static final byte i = 2;
    public static final byte j = 3;
    public static final byte k = 4;
    public static final byte l = 5;
    public boolean m = false;

    public bd(int n2, int n3, String string, String string2) {
        this.a = n2;
        this.b = n3;
        this.e = string;
        this.f = string2;
    }

    public void a(int n2, int n3) {
        switch (n2) {
            case 1: {
                gq.a().a((byte)n3, this.e);
                this.m = true;
                eq.l();
                break;
            }
            case 2: {
                if (n3 == 1) {
                    gq.a().b((byte)2, this.e);
                }
                this.m = true;
                eq.l();
                break;
            }
            case 3: {
                if (n3 == 1) {
                    gq.a().a((byte)1, this.e, (byte)0, (short)0, 0);
                }
                this.m = true;
                eq.l();
                break;
            }
            case 4: {
                if (n3 == 1) {
                    gq.a().c((byte)1, this.e);
                } else if (n3 == 2) {
                    gq.a().a(this.e, (byte)1);
                }
                this.m = true;
                eq.l();
                break;
            }
            case 5: {
                if (n3 == 1) {
                    gq.a().d((byte)11, this.e);
                }
                this.m = true;
                eq.l();
                break;
            }
        }
    }
}

