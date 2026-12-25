/*
 * Decompiled with CFR 0.152.
 */
public class bj {
    public String a;
    public t b = new t("MainParty vecPartys");
    public boolean c = false;

    public bj(String string, short s2, int n2, byte by2) {
        this.a = string;
        this.b.b();
        this.c = false;
        this.a(string, s2, n2, by2);
    }

    public void a(String string, short s2, int n2, byte by2) {
        cb cb2 = new cb(string, s2, n2, by2);
        cb2.h = 10;
        cb2.g = 10;
        this.b.a(cb2);
    }

    public void a(String string) {
        for (int i2 = 0; i2 < this.b.a(); ++i2) {
            cb cb2 = (cb)this.b.a(i2);
            if (cb2.b.compareTo(string) != 0) continue;
            cb2.i = true;
            break;
        }
    }

    public void a(String string, int n2, int n3, int n4, int n5) {
        for (int i2 = 0; i2 < this.b.a(); ++i2) {
            cb cb2 = (cb)this.b.a(i2);
            if (cb2.b.compareTo(string) != 0) continue;
            cb2.e = n2;
            cb2.f = n3;
            if (n4 > n5) {
                n4 = n5;
            }
            cb2.g = n4;
            cb2.h = n5;
            break;
        }
    }

    public boolean a() {
        if (this.c) {
            this.b.b();
            return true;
        }
        for (int i2 = 0; i2 < this.b.a(); ++i2) {
            cb cb2 = (cb)this.b.a(i2);
            if (!cb2.i) continue;
            this.b.d(cb2);
            --i2;
        }
        return false;
    }

    public void b() {
        Object object;
        int n2;
        for (n2 = 0; n2 < this.b.a(); ++n2) {
            object = (cb)this.b.a(n2);
            ((cb)object).j = false;
        }
        block1: for (n2 = 0; n2 < cx.k.a(); ++n2) {
            object = (bi)cx.k.a(n2);
            if (((bi)object).cQ != 0 || object == cx.g) continue;
            ((bi)object).dv = false;
            for (int i2 = 0; i2 < this.b.a(); ++i2) {
                cb cb2 = (cb)this.b.a(i2);
                if (cb2.j || cb2.b.compareTo(((bi)object).cX) != 0) continue;
                ((bi)object).dv = true;
                cb2.j = true;
                continue block1;
            }
        }
    }

    public void a(bi bi2) {
        for (int i2 = 0; i2 < this.b.a(); ++i2) {
            cb cb2 = (cb)this.b.a(i2);
            if (cb2.b.compareTo(bi2.cX) != 0) continue;
            bi2.dv = true;
            break;
        }
    }
}

