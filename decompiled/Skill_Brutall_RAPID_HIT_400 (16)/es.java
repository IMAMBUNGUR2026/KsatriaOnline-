/*
 * Decompiled with CFR 0.152.
 */
public final class es {
    public et a = new et("ChatDetail vecDetail");
    String b;
    String c;
    byte d = (byte)-1;
    boolean e = false;
    public fj f;
    public byte g = 0;
    int h = 0;
    private int i = 0;
    private byte j = 0;

    public es(String string, byte by2) {
        this.b = string;
        this.g = by2;
        if (this.g == 0) {
            this.f = new fj(fu.g.n + 5, fu.g.o + fu.g.m - (fj.c() + 5), fu.g.l - 10);
        } else if (this.g == 2) {
            this.c = string;
            this.b = df.aX;
        }
        if (string.compareTo(df.eW) == 0 || string.compareTo(df.cA) == 0 || string.compareTo(df.eV) == 0) {
            this.j = 1;
            return;
        }
        this.j = 0;
    }

    public final void a(String stringArray, String buArray) {
        if (stringArray.length() > 0) {
            buArray = es.a(stringArray = o.j.a((String)stringArray, fu.g.l - (fu.g.d << 1) - 8), this.b((String)buArray));
            if (buArray != null) {
                int n2 = 0;
                while (n2 < buArray.length) {
                    this.a.a(buArray[n2]);
                    ++n2;
                }
            }
            this.a();
            if (this.h > 0 && fu.t != null && fu.t == fu.g && eu.b != null && eu.b == this) {
                fu.g.a(stringArray.length);
            }
            if (eu.b != null && eu.b != this && this.b.compareTo(df.cA) != 0) {
                this.e = true;
                this.d = (byte)ak.c(1, 11);
            }
        }
    }

    public final void a(String buArray) {
        String string = "";
        if (this.f != null) {
            string = this.f.j();
        }
        if (string.length() > 0) {
            String[] stringArray = o.j.a(String.valueOf(cn.g.cB) + ": " + string, fu.g.l - (fu.g.d << 1) - 8);
            buArray = es.a(stringArray, this.b((String)buArray));
            if (buArray != null) {
                int n2 = 0;
                while (n2 < buArray.length) {
                    this.a.a(buArray[n2]);
                    ++n2;
                }
            }
            this.a();
            if (eu.b != null && eu.b == this) {
                fu.g.a(stringArray.length);
            }
            q.a().a(this.b, string);
        }
        if (this.f != null) {
            this.f.b("");
        }
    }

    public final void a() {
        this.h = this.a.c() * fu.ac - (fu.g.m - fm.aM - 10 - (this.g == 0 ? fj.c() + 2 : 0));
        if (this.h < 0) {
            this.h = 0;
        }
    }

    private static bu[] a(String[] stringArray, byte by2) {
        if (stringArray == null || stringArray.length == 0) {
            return null;
        }
        bu[] buArray = new bu[stringArray.length];
        int n2 = 0;
        while (n2 < stringArray.length) {
            buArray[n2] = new bu(stringArray[n2], by2);
            ++n2;
        }
        return buArray;
    }

    private byte b(String string) {
        byte by2 = 0;
        if (this.j == 1) {
            by2 = this.i % 2 == 0 ? (byte)0 : 5;
            ++this.i;
        } else {
            by2 = string.compareTo(cn.g.cB) == 0 ? (byte)5 : 0;
        }
        return by2;
    }
}

