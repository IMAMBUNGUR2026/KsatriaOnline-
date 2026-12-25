/*
 * Decompiled with CFR 0.152.
 */
public class gc {
    public int a = 0;
    public int b;
    boolean c = false;
    public static final byte d = 0;
    public static final byte e = 1;
    public static final byte f = 2;
    public static final byte g = 3;
    public static final byte h = 4;
    public static final byte i = 5;
    public static final byte j = 6;
    public static final byte k = 7;
    public static final byte l = 8;
    public static final byte m = 9;
    public static final byte n = 10;
    public static final byte o = 11;
    public static final byte p = 12;
    public static final byte q = 13;
    public static final byte r = 14;
    public static final byte s = 15;
    public static final byte t = 16;

    public void a(int n2) {
        this.a = n2;
        this.c = false;
        switch (this.a) {
            case 0: {
                this.b = 4;
                break;
            }
            case 1: {
                this.b = 6;
                break;
            }
            case 6: {
                this.b = 30;
                this.c = true;
                break;
            }
            case 2: {
                this.b = 12;
                break;
            }
            case 5: {
                this.b = 8;
                break;
            }
            case 10: {
                this.b = 22;
                this.c = true;
                break;
            }
            case 7: {
                this.b = 16;
                break;
            }
            case 8: {
                this.b = 10;
                break;
            }
            case 11: {
                this.b = 11;
                this.c = true;
                break;
            }
            case 16: {
                this.b = 6;
                this.c = true;
            }
        }
    }

    public void a(bi bi2) {
        switch (this.a) {
            case 3: {
                if (bi2.dn < 2) {
                    bi2.cv = 5;
                    bi2.fa = 4;
                    break;
                }
                bi2.q(1);
                bi2.fa = bi2.dn + 2;
                if (bi2.dn < 6) {
                    bi2.cv = 4;
                    break;
                }
                bi2.db = 0;
                bi2.cv = 0;
                bi2.bi = 0;
                bi2.fa = 0;
                break;
            }
            case 13: {
                if (bi2.dn < 12) {
                    bi2.cv = 5;
                    bi2.fa = 4;
                    break;
                }
                if (bi2.dn < 30) {
                    if (bi2.dn < 14) {
                        bi2.fa = bi2.dn - 8;
                        bi2.cv = 4;
                        break;
                    }
                    if (bi2.dn % 2 == 0) {
                        bi2.q(1);
                        bi2.fa = 4;
                        bi2.cv = 5;
                        break;
                    }
                    bi2.fa = 7;
                    bi2.cv = 4;
                    break;
                }
                bi2.db = 0;
                bi2.cv = 0;
                bi2.bi = 0;
                bi2.fa = 0;
                break;
            }
            case 15: {
                if (bi2.dn < 26) {
                    bi2.cv = 5;
                    bi2.fa = 4;
                    if (bi2.dn < 12) break;
                    bi2.q(1);
                    break;
                }
                if (bi2.dn < 30) {
                    bi2.fa = bi2.dn - 22;
                    bi2.cv = 4;
                    if (bi2.fa <= 7) break;
                    bi2.fa = 7;
                    break;
                }
                bi2.db = 0;
                bi2.cv = 0;
                bi2.bi = 0;
                bi2.fa = 0;
                break;
            }
            case 4: {
                if (bi2.dn < 4) {
                    bi2.cv = 4;
                    bi2.fa = 4;
                    break;
                }
                bi2.q(1);
                bi2.fa = bi2.dn;
                if (bi2.dn < 10) {
                    bi2.cv = 5;
                    break;
                }
                bi2.db = 0;
                bi2.cv = 0;
                bi2.bi = 0;
                bi2.fa = 0;
                break;
            }
            case 12: {
                if (bi2.dn < 30) break;
                bi2.db = 0;
                bi2.cv = 0;
                bi2.bi = 0;
                bi2.fa = 0;
                break;
            }
            case 14: {
                if (bi2.bK == 3) {
                    if (bi2.dn < 2) {
                        bi2.cv = 5;
                        bi2.fa = 4;
                        break;
                    }
                    bi2.q(1);
                    bi2.fa = bi2.dn + 2;
                    if (bi2.dn < 6) {
                        bi2.cv = 4;
                        break;
                    }
                    bi2.db = 0;
                    bi2.cv = 0;
                    bi2.bi = 0;
                    bi2.fa = 0;
                    break;
                }
                if (bi2.dn < 4) {
                    bi2.cv = 4;
                    bi2.fa = 4;
                    break;
                }
                bi2.q(1);
                bi2.fa = bi2.dn;
                if (bi2.dn < 8) {
                    bi2.cv = 5;
                    break;
                }
                bi2.db = 0;
                bi2.cv = 0;
                bi2.bi = 0;
                bi2.fa = 0;
                break;
            }
            case 9: {
                if (bi2.dn < 30) {
                    bi2.cv = 4;
                    if (bi2.bK == 3) {
                        bi2.cv = 5;
                    }
                    bi2.fa = 4;
                    break;
                }
                bi2.db = 0;
                bi2.cv = 0;
                bi2.bi = 0;
                bi2.fa = 0;
                break;
            }
            default: {
                if (bi2.dn < this.b) {
                    bi2.cv = 4;
                    if (this.c) {
                        bi2.cv = 5;
                    }
                    bi2.fa = 4;
                    if (bi2.fa <= 4) break;
                    bi2.fa = 4;
                    break;
                }
                bi2.q(1);
                bi2.fa = bi2.dn - (this.b - 4);
                if (bi2.dn < this.b + 4) {
                    bi2.cv = 5;
                    if (!this.c) break;
                    bi2.cv = 4;
                    break;
                }
                bi2.db = 0;
                bi2.cv = 0;
                bi2.bi = 0;
                bi2.fa = 0;
            }
        }
        ++bi2.dn;
    }
}

