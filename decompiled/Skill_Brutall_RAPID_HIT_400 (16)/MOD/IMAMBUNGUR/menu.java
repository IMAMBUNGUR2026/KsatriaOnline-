/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  lib.Thread
 */
package MOD.IMAMBUNGUR;

import MOD.IMAMBUNGUR.DoubleHit;
import MOD.IMAMBUNGUR.LevelLog;
import MOD.IMAMBUNGUR.atk;
import MOD.IMAMBUNGUR.atkdiam;
import MOD.IMAMBUNGUR.pet;
import MOD.IMAMBUNGUR.revive;
import java.util.Calendar;
import java.util.Date;

/*
 * Duplicate member names - consider using --renamedupmembers true
 * Illegal identifiers - consider using --renameillegalidents true
 */
public final class menu {
    static menu a;
    public static boolean ab;
    public static long at;
    public static byte auto;
    public static long cdfeed;
    public static long cdups;
    public static boolean dcsv;
    public static boolean dex;
    public static boolean drop;
    public static int equip;
    public static boolean feed;
    public static int highestDmg;
    public static int hitCount;
    public static boolean int;
    public static boolean isAutoFarm;
    public static boolean keyup;
    public static int lastDmg;
    public static int lastMapId;
    public static int lastOwnAtkTick;
    public static int lastXp;
    public static int lowestDmg;
    public static boolean matboot;
    public static int matcmd;
    public static boolean material;
    public static int noticeT;
    public static boolean purp;
    public static boolean recon;
    public static boolean revive;
    public static boolean skill;
    public static long sp;
    public static boolean str;
    public static int totalDmg;
    public static long totalXp;
    public static int trackHp;
    public static int trackId;
    public static fa trackTarget;
    public static int uplv;
    public static boolean ups;
    public static boolean vit;
    public static int xpCount;

    static {
        uplv = 15;
        matcmd = 0;
        cdfeed = 1000L;
        cdups = 5000L;
        sp = 30L;
        at = 2000L;
        totalXp = 0L;
        equip = -1;
        lastXp = 0;
        xpCount = 0;
        highestDmg = 0;
        lowestDmg = 0;
        auto = (byte)0;
        skill = true;
        revive = true;
        isAutoFarm = false;
        drop = true;
        dcsv = false;
        recon = false;
        ab = false;
        ups = false;
        keyup = false;
        matboot = false;
        material = false;
    }

    public static menu a() {
        if (a == null) {
            a = new menu();
        }
        return a;
    }

    public static void a() {
        et et2 = new et();
        menu.addTeleportItems(et2);
        et2.a(new bt("Area", -5));
        et2.a(new bt("Invite Group", -4));
        et2.a(new bt("Auto Upgrade", -10));
        et2.a(new bt("Manual Map", -27));
        et2.a(new bt("Game Speed", -31));
        et2.a(new bt("Auto Drop Material", -35));
        fu.p.a(et2, 2, "Menu", false, (et)null);
    }

    public static void a(int n2) {
        q.a().a((byte)n2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void a(int n2, int n3) {
        switch (n2) {
            case -35: {
                if (material) {
                    material = false;
                    ++matcmd;
                    new Thread(zb.a()).start();
                    new Thread(za.a()).start();
                    fu.c("Auto Material OFF");
                } else {
                    material = true;
                    ++matcmd;
                    new Thread(zb.a()).start();
                    new Thread(za.a()).start();
                    fu.c("Auto Material ON");
                }
                menu.drop();
                return;
            }
            case -34: {
                if (revive) {
                    revive = false;
                    MOD.IMAMBUNGUR.revive.d = false;
                    fu.c("AUTO REVIVE OFF");
                    return;
                }
                revive = true;
                MOD.IMAMBUNGUR.revive.d = true;
                MOD.IMAMBUNGUR.revive.h();
                fu.c("AUTO REVIVE ON");
                return;
            }
            case -33: {
                fu.c(new StringBuffer().append("Speed: ").append((at += 200L) / 200L).append(" sec").toString());
                menu.aimSpeed();
                return;
            }
            case -32: {
                fu.c(new StringBuffer().append("Speed: ").append((at -= 200L) / 200L).append(" sec").toString());
                menu.aimSpeed();
                return;
            }
            case -31: {
                menu.gameSpeed();
                return;
            }
            case -30: {
                fu.c(new StringBuffer().append("Speed: ").append(++sp / 1L).append(" sec").toString());
                menu.gameSpeed();
                return;
            }
            case -29: {
                fu.c(new StringBuffer().append("Speed: ").append(--sp / 1L).append(" sec").toString());
                menu.gameSpeed();
                return;
            }
            case -28: {
                menu.selectMap(n3);
                return;
            }
            case -27: {
                menu.manualMap();
                return;
            }
            case -10: {
                menu.autoUpgrade();
                return;
            }
            case -11: {
                fu.c(new StringBuffer().append("Cooldown: ").append((cdups += 1000L) / 1000L).append(" sec").toString());
                menu.autoUpgrade();
                return;
            }
            case -12: {
                fu.c(new StringBuffer().append("Cooldown: ").append((cdups -= 1000L) / 1000L).append(" sec").toString());
                menu.autoUpgrade();
                return;
            }
            case -7: {
                ++uplv;
                menu.autoUpgrade();
                return;
            }
            case -8: {
                --uplv;
                menu.autoUpgrade();
                return;
            }
            case -9: {
                n2 = uplv;
                uplv = 0;
                fu.c("Reset");
                menu.autoUpgrade();
                return;
            }
            case -6: {
                if (keyup) {
                    keyup = false;
                    fu.c("AUTO UP KEY OFF");
                    menu.autoUpgrade();
                    return;
                }
                keyup = true;
                fu.c("AUTO UP KEY ON");
                menu.autoUpgrade();
                return;
            }
            case -5: {
                menu.a(-43);
                return;
            }
            case -4: {
                menu.inviteGroup();
                return;
            }
            case -3: {
                menu.a(-10);
                return;
            }
            case -2: {
                menu.a(-33);
                return;
            }
            case -1: {
                menu.a(-55);
                return;
            }
            case -24: {
                menu.toggleItemOren();
                return;
            }
            case -23: {
                if (str) {
                    str = false;
                    fu.c("STR CANDY OFF");
                    menu.v();
                    return;
                }
                str = true;
                fu.c("STR CANDY ON");
                menu.v();
                return;
            }
            case -22: {
                if (vit) {
                    vit = false;
                    fu.c("VIT CANDY OFF");
                    menu.v();
                    return;
                }
                vit = true;
                fu.c("VIT CANDY ON");
                menu.v();
                return;
            }
            case -21: {
                if (int) {
                    int = false;
                    fu.c("INT CANDY OFF");
                    menu.v();
                    return;
                }
                int = true;
                fu.c("INT CANDY ON");
                menu.v();
                return;
            }
            case -20: {
                if (dex) {
                    dex = false;
                    fu.c("DEX CANDY OFF");
                    menu.v();
                    return;
                }
                dex = true;
                fu.c("DEX CANDY ON");
                menu.v();
                return;
            }
            case -17: {
                menu.toggleFeed();
                return;
            }
            case -15: {
                menu.v();
                return;
            }
            case -26: 
            case -16: {
                menu.a();
                return;
            }
        }
    }

    public static void a(bx bx2) {
        menu.a().b(bx2);
    }

    /*
     * Enabled aggressive block sorting
     */
    private static void addTeleportItems(et et2) {
        if (cn.j != null) {
            boolean bl2 = false;
            boolean bl3 = false;
            boolean bl4 = false;
            for (int i2 = 0; i2 < cn.j.c(); ++i2) {
                Object object = cn.j.a(i2);
                boolean bl5 = bl2;
                boolean bl6 = bl3;
                boolean bl7 = bl4;
                if (object != null) {
                    object = (fa)object;
                    bl5 = bl2;
                    bl6 = bl3;
                    bl7 = bl4;
                    if (((fa)object).cu == 2) {
                        if (((fa)object).ct == -10) {
                            bl5 = bl2;
                            bl6 = bl3;
                            bl7 = bl4;
                            if (!bl4) {
                                et2.a(new bt("Teleport 1", -3));
                                bl7 = true;
                                bl6 = bl3;
                                bl5 = bl2;
                            }
                        } else if (((fa)object).ct == -33) {
                            bl5 = bl2;
                            bl6 = bl3;
                            bl7 = bl4;
                            if (!bl3) {
                                et2.a(new bt("Teleport 2", -2));
                                bl6 = true;
                                bl5 = bl2;
                                bl7 = bl4;
                            }
                        } else {
                            bl5 = bl2;
                            bl6 = bl3;
                            bl7 = bl4;
                            if (((fa)object).ct == -55) {
                                bl5 = bl2;
                                bl6 = bl3;
                                bl7 = bl4;
                                if (!bl2) {
                                    et2.a(new bt("Teleport 3", -1));
                                    bl5 = true;
                                    bl6 = bl3;
                                    bl7 = bl4;
                                }
                            }
                        }
                    }
                }
                bl2 = bl5;
                bl3 = bl6;
                bl4 = bl7;
            }
        }
    }

    public static void aimSpeed() {
        et et2 = new et();
        et2.a(new bt("<~ Back", -16));
        et2.a(new bt(new StringBuffer().append("Speed: ").append(at / 1L).toString(), -25));
        et2.a(new bt("<Kurang", -32));
        et2.a(new bt("Tambah>", -33));
        fu.p.a(et2, 2, "Edit AIM Speed  ", false, (et)null);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void autoUpgrade() {
        et et2 = new et();
        et2.a(new bt("<~ Back", -26));
        et2.a(new bt(new StringBuffer().append("Max Upgrade Lv: ").append(uplv).toString(), -25));
        String string = keyup ? "Auto Upgrade Key 8 [OFF]" : "Auto Upgrade Key 8 [ON]";
        et2.a(new bt(string, -6));
        et2.a(new bt("Upgrade Level: +1", -7));
        et2.a(new bt("Upgrade Level: -1", -8));
        et2.a(new bt("Cooldown +1sec", -11));
        et2.a(new bt("Cooldown -1sec", -12));
        et2.a(new bt("Reset to 15", -9));
        fu.p.a(et2, 2, "Auto Upgrade ", false, null);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void drop() {
        if (matboot) {
            return;
        }
        matboot = true;
        if (material) return;
        ++matcmd;
        new Thread(zb.a()).start();
        new Thread(za.a()).start();
    }

    public static void gameSpeed() {
        et et2 = new et();
        et2.a(new bt("<~ Back", -16));
        et2.a(new bt(new StringBuffer().append("Speed: ").append(sp / 1L).toString(), -25));
        et2.a(new bt("<Kurang", -29));
        et2.a(new bt("Tambah>", -30));
        fu.p.a(et2, 2, "Edit Game Speed  ", false, (et)null);
    }

    public static void inviteGroup() {
        fu.a("INVITE ALL DONE");
        int n2 = 0;
        while (n2 < cn.j.c()) {
            fa fa2 = (fa)cn.j.a(n2);
            if (fa2 != cn.g && fa2.cu == 0) {
                q.a().b((byte)1, fa2.cB);
            }
            ++n2;
        }
        return;
    }

    public static void logXp(int n2) {
        lastXp = n2;
        totalXp += (long)n2;
        ++xpCount;
    }

    public static void manualMap() {
        et et2 = new et();
        for (int i2 = 0; i2 < cs.a.c(); ++i2) {
            eo eo2 = (eo)cs.a.a(i2);
            et2.a(new bt(eo2.t, -28, eo2.m + 50, null));
        }
        et2.a(new bt("<~ Back", -16));
        fu.p.a(et2, 2, "Menu Map", false, (et)null);
    }

    public static void resetLog() {
        highestDmg = 0;
        lowestDmg = 0;
        lastDmg = 0;
        totalDmg = 0;
        hitCount = 0;
        lastXp = 0;
        xpCount = 0;
        trackHp = 0;
        trackId = 0;
        trackTarget = null;
        lastOwnAtkTick = 0;
        lastMapId = -1;
        totalXp = 0L;
        LevelLog.onLogin();
        fu.c("DMG & XP LOG RESET");
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void selectMap(int n2) {
        int n3 = 0;
        while (n3 < cs.a.c()) {
            eo eo2 = (eo)cs.a.a(n3);
            if (eo2.m + 50 == n2) {
                short[] sArray;
                cn.g.bf = cn.g.aY;
                cn.g.bg = cn.g.aZ;
                short[] sArray2 = sArray = fu.c.a((short)(eo2.a / cs.l), (short)(eo2.b / cs.l), cn.g.aY / cs.l, cn.g.aZ / cs.l, 30000);
                if (sArray != null) {
                    sArray2 = sArray;
                    if (sArray.length > 30000) {
                        sArray2 = null;
                    }
                }
                cn.g.cN = sArray2;
                bq.O = eo2.a;
                bq.P = eo2.b;
                bq.Q = 9;
            }
            ++n3;
        }
        return;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void serangSaatDiam() {
        if (fu.aj % 200 != 0 || !isAutoFarm || cn.g.cF != 0) return;
        cs cs2 = fu.q;
        if (cs.a()) return;
        if (cn.i == null || cn.i.cx == 2 || cn.i.cu != 1 || cn.i.cF == 4) {
            cn.i = null;
            return;
        }
        for (int i2 = 0; i2 < 3; ++i2) {
            cn.g.a(i2, true);
            bq.o = 1;
            bq.X = true;
            if (!isAutoFarm || cn.h != null && cn.h.br > 0 && cn.h.cF != 4) continue;
            cn.g.q();
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void tick() {
        int n2;
        if (cn.g != null) {
            LevelLog.tick();
        }
        if ((n2 = noticeT) > 0) {
            noticeT = n2 - 1;
        }
        if ((n2 = fu.q.d) != lastMapId) {
            lastMapId = n2;
            trackHp = 0;
            trackId = 0;
            lastOwnAtkTick = 0;
            trackTarget = null;
        } else {
            fa fa2 = cn.i;
            if (fa2 != null) {
                if (fa2 == trackTarget) {
                    n2 = fu.aj - lastOwnAtkTick;
                    if (n2 >= 0 && n2 < 60 && (n2 = fa2.br) > 0 && fa2.cF != 4) {
                        int n3 = trackHp;
                        if (n3 != 0 && (n3 -= n2) > 0) {
                            lastDmg = n3;
                            totalDmg = n3 + totalDmg;
                            ++hitCount;
                            int n4 = lastDmg;
                            n3 = lowestDmg;
                            if (n3 == 0 || n4 < n3) {
                                lowestDmg = n4;
                            }
                            if (n4 > highestDmg) {
                                highestDmg = n4;
                            }
                        }
                        trackHp = n2;
                    }
                } else {
                    trackTarget = fa2;
                    trackHp = fa2.br;
                }
            }
        }
        atk.tick();
    }

    public static String time() {
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return new StringBuffer("Time: ").append(String.valueOf(calendar.get(11))).append(":").append(String.valueOf(calendar.get(12))).append(":").append(String.valueOf(calendar.get(13))).toString();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void toggleFeed() {
        if (feed) {
            feed = false;
            fu.c("AUTO FEED OFF");
            return;
        }
        feed = true;
        new lib.Thread((Runnable)pet.a()).start();
        fu.c("AUTO FEED ON");
    }

    /*
     * Enabled aggressive block sorting
     */
    private static void toggleItemOren() {
        if (purp) {
            purp = false;
            equip = -1;
            fu.c("ITEM OREN OFF");
        } else {
            purp = true;
            equip = 4;
            fu.c("ITEM OREN ON");
        }
        menu.v();
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void v() {
        et et2 = new et();
        String string = purp ? "Item Oren [OFF]" : "Item Oren [ON]";
        et2.a(new bt(string, -24));
        string = dex ? "Dex Candy [OFF]" : "Dex Candy [ON]";
        et2.a(new bt(string, -20));
        string = int ? "Int Candy [OFF]" : "Int Candy [ON]";
        et2.a(new bt(string, -21));
        string = vit ? "Vit Candy [OFF]" : "Vit Candy [ON]";
        et2.a(new bt(string, -22));
        string = str ? "Str Candy [OFF]" : "Str Candy [ON]";
        et2.a(new bt(string, -23));
        fu.p.a(et2, 2, "Auto Feed Pet", false, (et)null);
    }

    public static String wc() {
        Date date = new Date();
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        return new StringBuffer("World Channel - ").append(String.valueOf(calendar.get(11))).append(":").append(String.valueOf(calendar.get(12))).append(":").append(String.valueOf(calendar.get(13))).append(" - ").toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void b(bx bx2) {
        o.f.a(bx2, new StringBuffer("DMG: ").append(lastDmg).toString(), 5, 145, 0, false);
        o.f.a(bx2, new StringBuffer("XP: ").append(lastXp).toString(), 5, 155, 0, false);
        if (fu.p.a) return;
        int n2 = 0;
        int n3 = 0;
        while (true) {
            if (n2 >= cn.j.c()) {
                o.f.a(bx2, "Player: ".concat(String.valueOf(n3)), 5, 105, 0, false);
                o.b.a(bx2, menu.time(), 5, 95, 0, false);
                o.f.a(bx2, "Map ID: ".concat(String.valueOf(fu.q.d)), 5, 115, 0, false);
                Object object = o.f;
                Object object2 = new StringBuffer("ATKDiam: ");
                String string = atkdiam.isEnabled ? "ON" : "OFF";
                ((o)object).a(bx2, ((StringBuffer)object2).append(string).toString(), 5, 125, 0, false);
                object2 = o.f;
                object = new StringBuffer("DoubleHit: ");
                string = DoubleHit.enabled ? "ON" : "OFF";
                ((o)object2).a(bx2, ((StringBuffer)object).append(string).toString(), 5, 135, 0, false);
                return;
            }
            int n4 = n3;
            if (((fa)cn.j.a((int)n2)).cu == 0) {
                n4 = n3 + 1;
            }
            ++n2;
            n3 = n4;
        }
    }
}

