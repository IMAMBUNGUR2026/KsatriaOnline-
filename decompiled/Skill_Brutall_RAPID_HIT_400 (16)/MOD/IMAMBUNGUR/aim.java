/*
 * Decompiled with CFR 0.152.
 */
package MOD.IMAMBUNGUR;

import MOD.IMAMBUNGUR.menu;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class aim
implements Runnable {
    private static aim a;
    public String[] a;

    public static aim a() {
        if (a == null) {
            a = new aim();
        }
        return a;
    }

    @Override
    public final void run() {
        while (true) {
            Thread.sleep(menu.at);
            if (!menu.ab) continue;
            menu.auto = 1;
            bq.X = true;
            bq.o_();
        }
    }
}

