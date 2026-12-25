/*
 * Decompiled with CFR 0.152.
 */
package MOD.IMAMBUNGUR;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class skillBuff
implements Runnable {
    private static skillBuff a;
    public String[] a;

    public static skillBuff a() {
        if (a == null) {
            a = new skillBuff();
        }
        return a;
    }

    @Override
    public final void run() {
        while (true) {
            Thread.sleep(600L);
            q.a().a((byte)13, (byte)0, (et)null);
            q.a().a((byte)14, (byte)0, (et)null);
            q.a().a((byte)18, (byte)0, (et)null);
        }
    }
}

