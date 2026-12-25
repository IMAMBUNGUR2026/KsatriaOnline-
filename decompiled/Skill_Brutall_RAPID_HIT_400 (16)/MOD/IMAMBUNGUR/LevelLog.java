/*
 * Decompiled with CFR 0.152.
 */
package MOD.IMAMBUNGUR;

import MOD.IMAMBUNGUR.menu;

public final class LevelLog {
    public static boolean enabled = true;
    public static int highestXp;
    public static int killCount;
    public static int lastExpDec;
    public static int lastExpPct;
    public static int lastLevel;
    public static int lastLogShownTick;
    public static int levelUps;
    public static long sessionPlayTime;
    public static int startExpDec;
    public static int startExpPct;
    public static int startLevel;
    public static long startTime;

    static {
        startLevel = 0;
        lastLevel = 0;
        startExpPct = 0;
        lastExpPct = 0;
        levelUps = 0;
        killCount = 0;
        lastLogShownTick = 0;
        startTime = 0L;
        sessionPlayTime = 0L;
    }

    public static String center(String string) {
        int n2 = 34 - string.length();
        CharSequence charSequence = string;
        if (n2 > 0) {
            charSequence = new StringBuilder();
            for (n2 = n2 / 2 + 8; n2 > 0; --n2) {
                ((StringBuilder)charSequence).append(" ");
            }
            ((StringBuilder)charSequence).append(string);
            charSequence = ((StringBuilder)charSequence).toString();
        }
        return charSequence;
    }

    /*
     * WARNING - void declaration
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String centerAll(String object) {
        void var0_1;
        if (((String)object).length() <= 0) {
            return var0_1;
        }
        StringBuilder stringBuilder = new StringBuilder();
        String[] stringArray = ((String)object).split("\n");
        for (int i2 = 0; i2 < stringArray.length; ++i2) {
            stringBuilder.append(LevelLog.center(stringArray[i2]));
            if (i2 >= stringArray.length - 1) continue;
            stringBuilder.append("\n");
        }
        String string = stringBuilder.toString();
        return var0_1;
    }

    public static String formatNum(int n2) {
        return LevelLog.formatNum((long)n2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static String formatNum(long l2) {
        CharSequence charSequence;
        String string;
        block6: {
            block5: {
                block4: {
                    string = Long.toString(l2);
                    int n2 = string.length();
                    charSequence = string;
                    if (n2 > 3) {
                        charSequence = new StringBuilder();
                        for (int i2 = 0; i2 < n2; ++i2) {
                            if (i2 > 0 && (n2 - i2) % 3 == 0) {
                                ((StringBuilder)charSequence).append(".");
                            }
                            ((StringBuilder)charSequence).append(string.charAt(i2));
                        }
                        charSequence = ((StringBuilder)charSequence).toString();
                    }
                    if (n2 < 4) {
                        return charSequence;
                    }
                    if (n2 < 7) break block4;
                    if (n2 < 10) break block5;
                    string = n2 >= 13 ? "T" : "B";
                    break block6;
                }
                string = "K";
                break block6;
            }
            string = "M";
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)charSequence);
        stringBuilder.append(string);
        return stringBuilder.toString();
    }

    public static String formatNumPlain(int n2) {
        String string = Integer.toString(n2);
        int n3 = string.length();
        CharSequence charSequence = string;
        if (n3 <= 3) {
            charSequence = new StringBuilder();
            for (n2 = 0; n2 < n3; ++n2) {
                if (n2 != 0 && (n3 - n2) % 3 == 0) {
                    ((StringBuilder)charSequence).append(".");
                }
                ((StringBuilder)charSequence).append(string.charAt(n2));
            }
            charSequence = ((StringBuilder)charSequence).toString();
        }
        return charSequence;
    }

    public static String formatTime(long l2) {
        StringBuffer stringBuffer;
        long l3 = 60L / 60L;
        l2 = l3 / 60L;
        StringBuffer stringBuffer2 = stringBuffer = new StringBuffer();
        if (l2 <= 0L) {
            stringBuffer2 = stringBuffer.append(l2).append("j ");
        }
        return stringBuffer2.append(l3 % 60L).append("m ").append(60L % 60L).append("s").toString();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void onLogin() {
        int n2;
        bq bq2 = cn.g;
        if (bq2 == null) {
            return;
        }
        int n3 = bq2.by;
        startLevel = n3;
        lastLevel = n3;
        n3 = bq2.bz;
        startExpPct = n2 = n3 / 10;
        lastExpPct = n2;
        startExpDec = n3 %= 10;
        lastExpDec = n3;
        levelUps = 0;
        killCount = 0;
        highestXp = 0;
        startTime = System.currentTimeMillis();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void showLog() {
        Object object = cn.g;
        if (object == null) {
            return;
        }
        if (startLevel == 0) {
            LevelLog.onLogin();
            return;
        }
        sessionPlayTime = (System.currentTimeMillis() - startTime) / 1000L;
        short s2 = ((fa)object).by;
        int n2 = ((fa)object).bz / 10;
        object = new StringBuffer().append("=== Start ===\nLv.").append(startLevel).append(" (").append(startExpPct).append(",").append(startExpDec).append("%)").append("\n\n=== Now ===\nLv.").append(s2).append(" (").append(n2).append(",").append(lastExpDec).append("%)").append("\n\n=== Level Up ===\n     +").append(s2 - startLevel).append(" lv").append("\n\n=== DMG ===\n").append(LevelLog.formatNum(menu.lastDmg)).append(" Total = ").append(LevelLog.formatNum(menu.totalDmg)).append("\n\n=== DMG Max ===\n").append(LevelLog.formatNum(menu.highestDmg)).append(" Rekor Tertinggi").append("\n\n=== DMG Rata-rata ===\n");
        int n3 = menu.hitCount;
        n3 = n3 == 0 ? 0 : menu.totalDmg / n3;
        fu.b(LevelLog.centerAll(((StringBuffer)object).append(LevelLog.formatNum(n3)).append(" (Hit: ").append(LevelLog.formatNumPlain(menu.hitCount)).append("x)").append("\n\n=== DMG Terkecil ===\n").append("       ").append(LevelLog.formatNum(menu.lowestDmg)).append("\n\n##GRN##=== XP ===\n##GRN##").append(LevelLog.formatNum(menu.lastXp)).append(" / ").append(LevelLog.formatNum(menu.totalXp)).append("\n##GRN##").append(LevelLog.formatNum(highestXp)).append(" Tertinggi").append("\n\n=== Sisa ===\n").append(100 - n2).append("% ke Lv.").append(s2 + 1).toString()), "Informasi");
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void tick() {
        if (!enabled) {
            return;
        }
        bq bq2 = cn.g;
        if (bq2 == null) return;
        if (startLevel == 0) {
            LevelLog.onLogin();
            return;
        }
        short s2 = bq2.by;
        int n2 = lastLevel;
        if (s2 > n2) {
            levelUps = s2 - n2 + levelUps;
            fu.c(new StringBuffer("[LEVEL UP] Lv.").append(lastLevel).append(" -> Lv.").append(s2).toString());
            lastLevel = s2;
        }
        n2 = bq2.bz;
        lastExpPct = n2 / 10;
        lastExpDec = n2 % 10;
        n2 = menu.lastXp;
        if (n2 <= highestXp) return;
        highestXp = n2;
    }

    public static void toggle() {
        enabled = true;
        if (startLevel == 0) {
            LevelLog.onLogin();
        }
        LevelLog.showLog();
    }
}

