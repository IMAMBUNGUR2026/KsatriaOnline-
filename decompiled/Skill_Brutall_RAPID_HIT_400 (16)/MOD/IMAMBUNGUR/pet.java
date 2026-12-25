/*
 * Decompiled with CFR 0.152.
 */
package MOD.IMAMBUNGUR;

import MOD.IMAMBUNGUR.menu;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class pet
implements Runnable {
    private static pet a = null;
    public String[] a;

    public static pet a() {
        if (a == null) {
            a = new pet();
        }
        return a;
    }

    private static void a(short s2) {
        for (int i2 = 0; i2 < 15; ++i2) {
            q.a().a((short)5, s2, (byte)4, (byte)1);
            Thread.sleep(60L);
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public final void run() {
        int n2 = 0;
        while (menu.feed) {
            if (n2 >= 2) {
                menu.feed = false;
                fu.b("AUTO FEED STOPPED!");
                return;
            }
            if ((int)menu.cdfeed <= 0) {
                fu.c("AUTO FEED BERHENTI! Cooldown dikembalikan ke default 2 sec.");
                menu.feed = false;
                menu.cdfeed = 2000L;
                return;
            }
            if (n2 != 0) {
                Thread.sleep(menu.cdfeed);
            }
            if (menu.dex) {
                pet.a((short)48);
            }
            if (menu.int) {
                pet.a((short)49);
            }
            if (menu.vit) {
                pet.a((short)50);
            }
            if (menu.str) {
                pet.a((short)51);
            }
            Thread.sleep(200L);
            for (int i2 = bw.V.c() - 1; i2 >= 0; --i2) {
                int n3;
                bw bw2 = (bw)bw.V.a(i2);
                if (bw2.u != 3 || (n3 = bw2.N) < 1 || !(menu.purp ? n3 <= 4 : n3 <= 3) || bw2.z > 2) continue;
                q.a().a((short)2, (short)bw2.O, (byte)bw2.u, (byte)1);
                Thread.sleep(80L);
            }
            ++n2;
        }
        return;
    }
}

