/*
 * Decompiled with CFR 0.152.
 */
public class fp {
    public int a;
    public int b;
    public int c;
    public byte d = 0;
    public short e = (short)-1;

    public fp() {
        this.a = 0;
        this.b = 0;
    }

    public fp(int n2, int n3) {
        this.a = n2;
        this.b = n3;
    }

    public fp(int n2, int n3, int n4) {
        this.a = n2;
        this.b = n3;
        this.c = n4;
    }

    public boolean a(int n2, int n3) {
        return ez.f(n2 - this.a) <= n3;
    }

    public boolean b(int n2, int n3) {
        return ez.f(n2 - this.b) <= n3;
    }
}

