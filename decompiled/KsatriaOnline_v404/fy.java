/*
 * Decompiled with CFR 0.152.
 */
public class fy {
    public short a;
    public short b;
    public short c;
    public short d;
    public short e;
    public short f;
    public int g;
    public int h;
    public byte i;
    public byte j;
    public bf[] k;

    public int a() {
        if (cx.g.I > 0) {
            return cx.g.I;
        }
        return this.g;
    }

    public String[] b() {
        String[] stringArray = null;
        int n2 = 0;
        if (this.a > 0) {
            ++n2;
        }
        if (this.h > 0) {
            ++n2;
        }
        if (this.i > 0) {
            ++n2;
        }
        if (this.b > 0) {
            ++n2;
        }
        if (this.c > 0) {
            ++n2;
        }
        if (this.d > 0) {
            ++n2;
        }
        if (this.g > 0) {
            ++n2;
        }
        stringArray = new String[n2];
        n2 = 0;
        if (this.a > 0) {
            stringArray[n2++] = fq.bG + this.a;
        }
        if (this.g > 0) {
            stringArray[n2++] = fq.bH + this.g / 1000 + "s";
        }
        if (this.h > 0) {
            stringArray[n2++] = fq.bI + this.h / 1000 + "s";
        }
        if (this.i > 0) {
            stringArray[n2++] = fq.bJ + this.i;
        }
        if (this.b > 0) {
            stringArray[n2++] = fq.bK + this.b / 1000 + "s";
        }
        if (this.c > 0) {
            stringArray[n2++] = fq.bL + this.c / 10 + "%";
        }
        if (this.d > 0) {
            stringArray[n2++] = fq.bM + this.d / 10 + "%";
        }
        return stringArray;
    }
}

