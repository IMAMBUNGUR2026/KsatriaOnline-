/*
 * Decompiled with CFR 0.152.
 */
import MOD.IMAMBUNGUR.menu;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class za
implements Runnable {
    private static za a;
    public String[] a;

    public static za a() {
        if (a == null) {
            a = new za();
        }
        return a;
    }

    @Override
    public final void run() {
        int n2 = menu.matcmd;
        Thread.sleep(1200L);
        if (menu.matcmd == n2) {
            q.a().b((short)-125, (byte)-125, (byte)0);
        }
    }
}

