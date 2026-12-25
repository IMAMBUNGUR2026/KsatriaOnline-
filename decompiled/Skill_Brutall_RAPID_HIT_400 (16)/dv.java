/*
 * Decompiled with CFR 0.152.
 */
public final class dv
extends fa {
    private static byte[][] a;

    static {
        byte[][] byArrayArray = new byte[4][];
        byArrayArray[0] = new byte[]{5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6};
        byte[] byArray = new byte[12];
        byArray[6] = 1;
        byArray[7] = 1;
        byArray[8] = 1;
        byArray[9] = 1;
        byArray[10] = 1;
        byArray[11] = 1;
        byArrayArray[1] = byArray;
        byte[] byArray2 = new byte[12];
        byArray2[6] = 1;
        byArray2[7] = 1;
        byArray2[8] = 1;
        byArray2[9] = 1;
        byArray2[10] = 1;
        byArray2[11] = 1;
        byArrayArray[2] = byArray2;
        byte[] byArray3 = new byte[12];
        byArray3[6] = 1;
        byArray3[7] = 1;
        byArray3[8] = 1;
        byArray3[9] = 1;
        byArray3[10] = 1;
        byArray3[11] = 1;
        byArrayArray[3] = byArray3;
        a = byArrayArray;
    }

    public dv(byte by2, byte by3, int n2, int n3) {
        this.ee = by2;
        this.aY = n2;
        this.aZ = n3;
        this.cG = by3;
        this.cF = 0;
        this.cu = (byte)10;
    }

    public final void d_() {
        this.ef = (byte)(this.ef + 1);
        if (this.ef > a[this.cG].length - 1) {
            this.ef = 0;
        }
    }

    public final void a(bx bx2) {
        if (this.ee == -1) {
            return;
        }
        ce ce2 = ce.a(this.ee, 3, 5, 0);
        if (ce2 != null) {
            bx2.a(fa.db, this.aY, this.aZ - 8, 3);
            ce2.a(a[this.cG][this.ef], this.aY + this.ec, this.aZ - this.bo - this.bj + this.ed, this.cG > 2 ? 2 : 0, 33, bx2);
        }
    }
}

