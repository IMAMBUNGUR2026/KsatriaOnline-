/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 */
package MOD.IMAMBUNGUR;

import MOD.IMAMBUNGUR.LevelLog;
import MOD.IMAMBUNGUR.aim;
import MOD.IMAMBUNGUR.atk;
import MOD.IMAMBUNGUR.menu;
import MOD.IMAMBUNGUR.pet;
import MOD.IMAMBUNGUR.upgrade;
import javax.microedition.lcdui.Canvas;

public abstract class tombol
extends Canvas {
    public void handleKeyPressed(int n2) {
    }

    public void handleKeyReleased(int n2) {
    }

    public void handleKeyRepeated(int n2) {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected void keyPressed(int n2) {
        if (n2 == -6) {
            menu.v();
            return;
        }
        if (n2 == -7) {
            menu.a();
            return;
        }
        if (menu.keyup && n2 == 56) {
            if (menu.ups) {
                menu.ups = false;
                fu.c("AUTO UPGRADE [OFF]");
                return;
            }
            menu.ups = true;
            new Thread(upgrade.a()).start();
            fu.c("AUTO UPGRADE [ON]");
            return;
        }
        if (n2 == 35) {
            menu.resetLog();
            fu.c("RESET DAMAGE DAN XP KE AWAL");
            return;
        }
        if (n2 == 49) {
            menu.manualMap();
            fu.c("KSATRIA ONLINE MOD BY IMAMBUNGUR");
            return;
        }
        if (n2 == 50) {
            menu.isAutoFarm = true;
            atk.mode = 2;
            atk.delay = 0;
            atk.sleep = false;
            atk.pending = false;
            atk.fire = 0;
            atk.lost = 0;
            atk.idle = 0;
            atk.apply();
            atk.armNow();
            atk.setStayHome();
            fu.c("AUTO STAY POSISI [ON]");
            return;
        }
        if (n2 == 51) {
            menu.isAutoFarm = false;
            atk.mode = 0;
            atk.delay = 0;
            atk.sleep = false;
            atk.pending = false;
            atk.fire = 0;
            atk.lost = 0;
            atk.idle = 0;
            atk.apply();
            atk.armNow();
            fu.c("AUTO STAY POSISI [OFF]");
            return;
        }
        if (n2 == 52) {
            if (menu.ab) {
                menu.ab = false;
                menu.isAutoFarm = false;
                menu.auto = (byte)-1;
                bq.X = false;
                fu.c("AUTO AIM BRUTALL [OFF]");
                return;
            }
            menu.ab = true;
            menu.isAutoFarm = true;
            new Thread(aim.a()).start();
            fu.c("AUTO AIM BRUTALL [ON]");
            menu.aimSpeed();
            return;
        }
        if (n2 == 48) {
            if (menu.feed) {
                menu.feed = false;
                fu.c("AUTO FEED [OFF]");
                return;
            }
            menu.feed = true;
            new Thread(pet.a()).start();
            fu.c("AUTO FEED [ON]");
            return;
        }
        if (n2 == 54) {
            LevelLog.toggle();
            return;
        }
        this.handleKeyPressed(n2);
    }

    protected void keyReleased(int n2) {
        this.handleKeyReleased(n2);
    }

    protected void keyRepeated(int n2) {
        this.handleKeyRepeated(n2);
    }
}

