/*
 * Decompiled with CFR 0.152.
 */
package MOD.IMAMBUNGUR;

import MOD.IMAMBUNGUR.b;
import MOD.IMAMBUNGUR.menu;

public class a {
    public static String a = null;
    public static String b = null;
    public static String c = null;

    /*
     * Enabled aggressive block sorting
     */
    public static void a(String string) {
        if (string.length() <= 0) return;
        if (string.equals("a")) {
            menu.a();
            return;
        }
        if (string.indexOf("chat.") != -1) {
            MOD.IMAMBUNGUR.b.a(string.substring(5, string.length()), "", "", new Byte(0), true);
            return;
        }
        if (string.indexOf("info.") == -1) return;
        q.a().a(string.substring(5, string.length()), (byte)new Byte(100));
    }
}

