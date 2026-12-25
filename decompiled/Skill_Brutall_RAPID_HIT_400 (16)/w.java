/*
 * Decompiled with CFR 0.152.
 */
public final class w {
    public String a;
    public et b = new et("MainParty vecPartys");
    private boolean c = false;

    public w(String string, short s2, int n2, byte by2) {
        this.a = string;
        this.b.d();
        this.c = false;
        this.a(string, s2, n2, by2);
    }

    public final void a(String object, short s2, int n2, byte by2) {
        object = new aj((String)object, s2, n2, by2);
        v0.h = 10;
        ((aj)object).g = 10;
        this.b.a(object);
    }

    public final void a(String string, int n2, int n3, int n4, int n5) {
        int n6 = 0;
        while (n6 < this.b.c()) {
            aj aj2 = (aj)this.b.a(n6);
            if (aj2.b.compareTo(string) == 0) {
                aj2.e = n2;
                aj2.f = n3;
                if (n4 > n5) {
                    n4 = n5;
                }
                aj2.g = n4;
                aj2.h = n5;
                return;
            }
            ++n6;
        }
    }
}

