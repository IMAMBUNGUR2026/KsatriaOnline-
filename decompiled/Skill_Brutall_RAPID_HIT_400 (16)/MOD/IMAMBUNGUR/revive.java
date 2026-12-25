/*
 * Decompiled with CFR 0.152.
 */
package MOD.IMAMBUNGUR;

import MOD.IMAMBUNGUR.menu;

/*
 * Duplicate member names - consider using --renamedupmembers true
 */
public final class revive
implements Runnable {
    private static revive a = null;
    private static boolean b = false;
    private static long c = 2000L;
    private static boolean d = false;
    public String[] a;

    public static revive a() {
        if (a == null) {
            a = new revive();
        }
        return a;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean c(int n2) {
        if (n2 != -78) return false;
        revive.d();
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void d() {
        if (menu.revive) {
            menu.revive = false;
            d = false;
            fu.c("AUTO REVIVE OFF");
            return;
        }
        menu.revive = true;
        d = false;
        revive.h();
        fu.c("AUTO REVIVE ON");
    }

    public static void h() {
        if (menu.revive && revive.k() && !b) {
            b = true;
            new Thread(revive.a()).start();
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String i() {
        if (!menu.revive) return "Auto Revive [OFF]";
        return "Auto Revive [ON]";
    }

    private static void j() {
        if (revive.k() && cn.g != null) {
            cn.g.v();
            cn.i = null;
            cn.g.q();
            if (cn.i != null) {
                cn.g.m_();
            }
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean k() {
        boolean bl2 = false;
        if (cn.g == null) {
            return bl2;
        }
        String string = cn.g.cB;
        boolean bl3 = bl2;
        if (string == null) return bl3;
        bl3 = bl2;
        if ("unname".equals(string)) return bl3;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean l() {
        if (!revive.k()) return false;
        if (cn.g == null) return false;
        if (cn.g.br > 0) return false;
        if (cn.g.cF != 4) return false;
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    @Override
    public final void run() {
        Thread.sleep(500L);
        while (true) {
            if (!menu.revive) {
                d = false;
                b = false;
                return;
            }
            if (!revive.k()) {
                d = false;
                b = false;
                return;
            }
            if (c < 1000L) {
                Thread.sleep(1000L);
                continue;
            }
            if (!revive.l()) {
                if (cn.g != null) {
                    if (cn.g.br <= 0) {
                        Thread.sleep(500L);
                        continue;
                    }
                    if (d) {
                        d = false;
                        revive.j();
                    }
                    Thread.sleep(500L);
                    continue;
                }
                Thread.sleep(1000L);
                continue;
            }
            Thread.sleep(c);
            if (!menu.revive || !revive.l()) continue;
            q.a().b((short)-51, (byte)0, (byte)0);
            q.a().c((short)cn.g.ct, (byte)8, (byte)1);
            d = true;
        }
    }
}

