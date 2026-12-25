/*
 * Decompiled with CFR 0.152.
 */
package MOD.IMAMBUNGUR;

import MOD.IMAMBUNGUR.menu;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class dropItemBiru
implements Runnable {
    private static dropItemBiru a;
    public String[] a;

    public static void Drop() {
        int n2 = 0;
        while (n2 < bw.V.c()) {
            if (menu.drop) {
                bw bw2 = (bw)bw.V.a(n2);
                if (bw2.u == 3 && (bw2.N == 0 || bw2.N == 1) && bw2.z == 0) {
                    q.a().a((byte)bw2.u, (short)bw2.O, (byte)2);
                }
            }
            ++n2;
        }
        return;
    }

    public static dropItemBiru a() {
        if (a == null) {
            a = new dropItemBiru();
        }
        return a;
    }

    @Override
    public final void run() {
        while (true) {
            Thread.sleep(1200L);
            dropItemBiru.Drop();
        }
    }
}

