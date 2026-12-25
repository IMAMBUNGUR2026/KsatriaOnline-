/*
 * Decompiled with CFR 0.152.
 */
public class fu {
    public float a;
    public float b;

    public fu() {
        this.a = 0.0f;
        this.b = 0.0f;
    }

    public fu(float f2, float f3) {
        this.a = f2;
        this.b = f3;
    }

    public void a(fu fu2) {
        this.a = fu2.a;
        this.b = fu2.b;
    }

    public fu b(fu fu2) {
        this.a -= fu2.a;
        this.b -= fu2.b;
        return this;
    }

    public fu c(fu fu2) {
        this.a += fu2.a;
        this.b += fu2.b;
        return this;
    }

    public fu a(float f2, float f3) {
        this.a += f2;
        this.b += f3;
        return this;
    }

    public fu d(fu fu2) {
        this.a += fu2.a;
        this.b += fu2.b;
        return this;
    }

    public float a() {
        return ez.a(this.a * this.a + this.b * this.b);
    }

    public fu b() {
        float f2 = this.a();
        if (f2 != 0.0f) {
            this.a /= f2;
            this.b /= f2;
        }
        return this;
    }

    public static float a(fu fu2, fu fu3) {
        float f2 = fu3.a - fu2.a;
        float f3 = fu3.b - fu2.b;
        return ez.a(f2 * f2 + f3 * f3);
    }

    public static fu b(fu fu2, fu fu3) {
        float f2 = fu3.a - fu2.a;
        float f3 = fu3.b - fu2.b;
        return new fu(f2, f3);
    }
}

