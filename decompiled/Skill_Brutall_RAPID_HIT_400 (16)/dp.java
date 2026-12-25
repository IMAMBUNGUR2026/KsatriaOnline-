/*
 * Decompiled with CFR 0.152.
 */
public final class dp {
    public byte a;
    public byte b;
    public int c = 0;
    public static el d = new el();

    public dp(byte by2) {
        switch (by2) {
            case 0: 
            case 2: 
            case 4: 
            case 6: 
            case 8: 
            case 10: 
            case 12: {
                this.a = (byte)50;
                this.b = (byte)(by2 / 2);
                break;
            }
            case 1: 
            case 3: 
            case 5: 
            case 7: 
            case 9: 
            case 11: 
            case 13: {
                this.a = (byte)50;
                this.b = (byte)(by2 / 2);
                break;
            }
            case 14: 
            case 16: 
            case 18: 
            case 20: 
            case 22: 
            case 24: 
            case 26: {
                this.a = 0;
                this.b = (byte)((by2 - 14) / 2);
                break;
            }
            case 15: 
            case 17: 
            case 19: 
            case 21: 
            case 23: 
            case 25: 
            case 27: {
                this.a = 0;
                this.b = (byte)((by2 - 14) / 2);
                break;
            }
            case 28: 
            case 30: {
                this.a = (byte)2;
                this.b = (byte)((by2 - 28) / 2);
                break;
            }
            case 29: 
            case 31: {
                this.a = (byte)2;
                this.b = (byte)((by2 - 28) / 2);
                break;
            }
            case 32: {
                this.a = (byte)71;
                this.b = 0;
                break;
            }
            case 33: {
                this.a = (byte)72;
                this.b = 0;
                break;
            }
            case 34: {
                this.a = (byte)73;
                this.b = 0;
                break;
            }
            case 35: {
                this.a = (byte)74;
                this.b = 0;
                break;
            }
            case 36: {
                this.a = (byte)75;
                this.b = 0;
                break;
            }
            case 37: {
                this.a = (byte)76;
                this.b = 0;
                break;
            }
            case 38: {
                this.a = (byte)77;
                this.b = 0;
                break;
            }
            case 39: {
                this.a = (byte)14;
                this.b = 0;
                break;
            }
            case 40: {
                this.a = (byte)78;
                this.b = 0;
                break;
            }
            case 41: {
                this.a = (byte)79;
                this.b = 0;
                break;
            }
            case 44: {
                this.a = (byte)93;
                this.b = 0;
                break;
            }
            case 45: {
                this.a = (byte)94;
                this.b = 0;
                break;
            }
            case 46: {
                this.a = (byte)95;
                this.b = 0;
                break;
            }
            case 47: {
                this.a = (byte)96;
                this.b = 0;
                break;
            }
            case 48: {
                this.a = (byte)97;
                this.b = 0;
                break;
            }
            case 49: {
                this.a = (byte)98;
                this.b = 0;
                break;
            }
            case 50: {
                this.a = (byte)99;
                this.b = 0;
                break;
            }
            case 51: {
                this.a = (byte)100;
                this.b = 0;
                break;
            }
            case 54: {
                this.a = (byte)104;
                this.b = 0;
                break;
            }
            case 55: {
                this.a = (byte)105;
                this.b = 0;
                break;
            }
            case 56: {
                this.a = (byte)106;
                this.b = 0;
                break;
            }
            case 59: {
                this.a = (byte)108;
                this.b = 0;
                break;
            }
            case 60: {
                break;
            }
            case 61: {
                this.a = (byte)113;
                this.b = 0;
                break;
            }
            case 62: {
                this.a = (byte)114;
                this.b = 0;
                break;
            }
            case 63: {
                this.a = (byte)115;
                this.b = 0;
                break;
            }
            case 64: {
                this.a = (byte)124;
                this.b = 0;
                break;
            }
            case 65: {
                this.a = (byte)125;
                this.b = 0;
                break;
            }
            case 66: {
                this.a = (byte)126;
                this.b = 0;
            }
        }
        try {
            this.c = Integer.parseInt(d.a("" + by2).toString());
            return;
        }
        catch (Exception exception) {
            this.c = 40;
            return;
        }
    }
}

