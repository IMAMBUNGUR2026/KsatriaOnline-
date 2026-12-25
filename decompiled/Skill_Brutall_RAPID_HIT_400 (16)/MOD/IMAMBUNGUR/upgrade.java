/*
 * Decompiled with CFR 0.152.
 */
package MOD.IMAMBUNGUR;

import MOD.IMAMBUNGUR.menu;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class upgrade
implements Runnable {
    private static upgrade a;
    public String[] a;

    public static upgrade a() {
        if (a == null) {
            a = new upgrade();
        }
        return a;
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public final void run() {
        int n2 = 0;
        while (true) {
            block5: {
                block3: {
                    block4: {
                        if (!menu.ups) break block3;
                        if ((int)menu.cdups > 0) break block4;
                        fu.a("AUTO UPGRADE HAS BEEN STOPPED! \n(COOLDOWN MUST BE GREATER THAN 0) \nCooldown has been set to 5sec");
                        menu.ups = false;
                        menu.cdups = 5000L;
                        break block3;
                    }
                    Thread.sleep(menu.cdups);
                    q.a().b((byte)2, (short)0, (byte)0);
                    Thread.sleep(7000L);
                    fu.p.f();
                    if (c.l.z != menu.uplv) break block5;
                }
                menu.ups = false;
                fu.a("AUTO UPGRADE HAS BEEN STOPPED!");
                return;
            }
            ++n2;
        }
    }
}

