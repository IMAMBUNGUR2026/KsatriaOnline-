/*
 * Decompiled with CFR 0.152.
 */
public final class fn
extends cg {
    public int a;
    public int b;
    public int c;
    public int d;
    public String e;
    public String f;
    public boolean g = false;

    public fn(int n2, int n3, String string, String string2) {
        this.a = n2;
        this.b = n3;
        this.e = string;
        this.f = string2;
    }

    /*
     * Unable to fully structure code
     */
    public final void a(int var1_1, int var2_2) {
        switch (var1_1) {
            case 1: {
                q.a().a((byte)var2_2, this.e);
                ** GOTO lbl29
            }
            case 2: {
                if (var2_2 == 1) {
                    q.a().b((byte)2, this.e);
                }
                this.g = true;
                fu.j();
                return;
            }
            case 3: {
                if (var2_2 == 1) {
                    q.a().a((byte)1, this.e, (byte)0, (short)0, 0);
                }
                this.g = true;
                fu.j();
                return;
            }
            case 4: {
                if (var2_2 == 1) {
                    q.a().c((byte)1, this.e);
                } else if (var2_2 == 2) {
                    q.a().a(this.e, (byte)1);
                }
                this.g = true;
                fu.j();
                return;
            }
            case 5: {
                if (var2_2 == 1) {
                    q.a().d((byte)11, this.e);
                }
lbl29:
                // 4 sources

                this.g = true;
                fu.j();
            }
        }
    }
}

