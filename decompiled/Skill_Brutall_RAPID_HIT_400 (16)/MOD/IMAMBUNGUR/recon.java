/*
 * Decompiled with CFR 0.152.
 */
package MOD.IMAMBUNGUR;

import MOD.IMAMBUNGUR.menu;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class recon
implements Runnable {
    private static recon a;
    public String[] a;

    public static recon a() {
        if (a == null) {
            a = new recon();
        }
        return a;
    }

    @Override
    public final void run() {
        int n2 = 0;
        while (n2 < 1) {
            Thread.sleep(3000L);
            if (!menu.recon) {
                cn.i = null;
                cn.g.q();
                cn.g.v();
                menu.dcsv = false;
            }
            q.a().b((short)-125, (byte)-125, (byte)4);
            q.a().b((short)-125, (byte)-125, (byte)0);
            ++n2;
        }
        return;
    }
}

