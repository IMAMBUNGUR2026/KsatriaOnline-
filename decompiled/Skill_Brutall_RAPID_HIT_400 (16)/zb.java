/*
 * Decompiled with CFR 0.152.
 */
import MOD.IMAMBUNGUR.menu;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class zb
implements Runnable {
    private static zb a;
    public String[] a;

    public static zb a() {
        if (a == null) {
            a = new zb();
        }
        return a;
    }

    @Override
    public final void run() {
        int n2 = menu.matcmd;
        Thread.sleep(1600L);
        if (menu.matcmd == n2) {
            q.a().b((short)-125, (byte)-125, (byte)4);
        }
    }
}

