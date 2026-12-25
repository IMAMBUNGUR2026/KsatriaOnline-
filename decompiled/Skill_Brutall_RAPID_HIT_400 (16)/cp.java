/*
 * Decompiled with CFR 0.152.
 */
public final class cp {
    public float a;
    public float b;

    public cp() {
        this.a = 0.0f;
        this.b = 0.0f;
    }

    public cp(float f2, float f3) {
        this.a = f2;
        this.b = f3;
    }

    public final void a(cp cp2) {
        this.a = cp2.a;
        this.b = cp2.b;
    }

    public final cp a(float f2, float f3) {
        this.a += f2;
        this.b += f3;
        return this;
    }

    public final cp a() {
        cp cp2 = this;
        float f2 = ak.a(cp2.a * cp2.a + cp2.b * cp2.b);
        if (f2 != 0.0f) {
            this.a /= f2;
            this.b /= f2;
        }
        return this;
    }

    public static cp a(cp cp2, cp cp3) {
        float f2 = cp3.a - cp2.a;
        float f3 = cp3.b - cp2.b;
        return new cp(f2, f3);
    }
}

