/*
 * Decompiled with CFR 0.152.
 */
package MOD.IMAMBUNGUR;

public class atk {
    public static int delay;
    public static int fire;
    public static int idle;
    public static boolean init;
    public static long lastRapidTime;
    public static int lastX;
    public static int lastY;
    public static int lost;
    public static int mode;
    public static boolean pending;
    public static boolean rapid;
    public static boolean rapidLoop;
    public static boolean sleep;
    public static int stayX;
    public static int stayY;

    static {
        mode = 0;
        delay = 0;
        init = false;
        sleep = false;
        pending = false;
        fire = 0;
        lost = 0;
        idle = 0;
        lastX = 0;
        lastY = 0;
        stayX = 0;
        stayY = 0;
        rapid = true;
        rapidLoop = true;
        lastRapidTime = 0L;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean active() {
        if (fu.a != fu.c) return false;
        if (fu.s != null) return false;
        if (fu.t != null) return false;
        if (fu.p == null) return true;
        if (fu.p.a) return false;
        return true;
    }

    public static void apply() {
        bq.X = true;
        bq.o = 0;
        bq.O = 0;
    }

    public static void armNow() {
        if (cn.g != null) {
            lastX = cn.g.aY;
            lastY = cn.g.aZ;
            idle = 60;
            sleep = false;
            pending = false;
            fire = 0;
            lost = 0;
        }
    }

    public static void castSkill(int n2) {
        if (cn.g != null) {
            bq.X = true;
            bq.o = 1;
            cn.g.a(n2, true);
        }
    }

    public static void clearAutoSkill() {
        fu.am[11] = false;
        fu.al[11] = false;
        fu.am[21] = false;
        fu.al[21] = false;
    }

    public static void holdAutoSkill() {
        fu.am[11] = true;
        fu.al[11] = true;
        fu.am[21] = true;
        fu.al[21] = true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static String label() {
        if (mode == 1) return "Atack Auto";
        if (mode == 2) return "Atack Stay";
        if (mode == 3) return "Atack KC";
        return "Atack OFF";
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean nativeAttack() {
        boolean bl2 = true;
        if (cn.g == null) return false;
        cn.g.v();
        cn.i = null;
        cn.g.q();
        if (cn.i != null && cn.i != cn.g && cn.i.cu == 1 && cn.i.cx == 2 && cn.i.cF != 4 && !cn.i.dy && !cn.i.x()) {
            cn.g.m_();
            return bl2;
        }
        cn.i = null;
        return false;
    }

    public static void next() {
        mode = (mode + 1) % 4;
        delay = 0;
        sleep = false;
        pending = false;
        fire = 0;
        lost = 0;
        idle = 0;
        atk.apply();
        atk.armNow();
        if (mode == 1) {
            atk.nativeAttack();
            sleep = true;
            lost = 0;
        }
        if (mode == 2) {
            atk.setStayHome();
        }
    }

    public static void noChase() {
        if (cn.g != null) {
            bq.o = 0;
            cn.g.u();
        }
    }

    public static void returnStayHome() {
        if (cn.g != null) {
            bq.X = true;
            bq.o = 1;
            bq.R = stayX;
            bq.S = stayY;
        }
    }

    public static boolean selectKC() {
        boolean bl2;
        block7: {
            boolean bl3;
            bl2 = bl3 = false;
            if (cn.g == null) break block7;
            bl2 = bl3;
            if (cn.j == null) break block7;
            int n2 = Short.MAX_VALUE;
            fa fa2 = null;
            for (int i2 = 0; i2 < cn.j.c(); ++i2) {
                int n3;
                fa fa3;
                block8: {
                    fa fa4;
                    block9: {
                        fa4 = (fa)cn.j.a(i2);
                        fa3 = fa2;
                        n3 = n2;
                        if (fa4 == null) break block8;
                        fa3 = fa2;
                        n3 = n2;
                        if (fa4 == cn.g) break block8;
                        fa3 = fa2;
                        n3 = n2;
                        if (fa4.cF == 4) break block8;
                        fa3 = fa2;
                        n3 = n2;
                        if (fa4.dy) break block8;
                        fa3 = fa2;
                        n3 = n2;
                        if (fa4.x()) break block8;
                        fa3 = fa2;
                        n3 = n2;
                        if (!fa4.b()) break block8;
                        if (fa4.cu == 1) break block9;
                        fa3 = fa2;
                        n3 = n2;
                        if (fa4.cu != 0) break block8;
                        fa3 = fa2;
                        n3 = n2;
                        if (!cn.g.b(fa4)) break block8;
                    }
                    int n4 = fa.c(cn.g.aY, cn.g.aZ, fa4.aY, fa4.aZ);
                    fa3 = fa2;
                    n3 = n2;
                    if (n4 <= cn.g.bh) {
                        fa3 = fa2;
                        n3 = n2;
                        if (n4 < n2) {
                            fa3 = fa4;
                            n3 = n4;
                        }
                    }
                }
                fa2 = fa3;
                n2 = n3;
            }
            bl2 = bl3;
            if (fa2 != null) {
                cn.i = fa2;
                bl2 = true;
            }
        }
        return bl2;
    }

    public static boolean selectMonster() {
        boolean bl2;
        boolean bl3 = bl2 = false;
        if (cn.g != null) {
            bl3 = bl2;
            if (cn.j != null) {
                int n2 = Short.MAX_VALUE;
                fa fa2 = null;
                for (int i2 = 0; i2 < cn.j.c(); ++i2) {
                    fa fa3 = (fa)cn.j.a(i2);
                    fa fa4 = fa2;
                    int n3 = n2;
                    if (fa3 != null) {
                        fa4 = fa2;
                        n3 = n2;
                        if (fa3 != cn.g) {
                            fa4 = fa2;
                            n3 = n2;
                            if (fa3.cu == 1) {
                                fa4 = fa2;
                                n3 = n2;
                                if (fa3.cx == 2) {
                                    fa4 = fa2;
                                    n3 = n2;
                                    if (fa3.cF != 4) {
                                        fa4 = fa2;
                                        n3 = n2;
                                        if (!fa3.dy) {
                                            fa4 = fa2;
                                            n3 = n2;
                                            if (!fa3.x()) {
                                                int n4 = fa.c(cn.g.aY, cn.g.aZ, fa3.aY, fa3.aZ);
                                                fa4 = fa2;
                                                n3 = n2;
                                                if (n4 <= cn.g.bh * 3 / 2) {
                                                    fa4 = fa2;
                                                    n3 = n2;
                                                    if (n4 < n2) {
                                                        fa4 = fa3;
                                                        n3 = n4;
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    fa2 = fa4;
                    n2 = n3;
                }
                bl3 = bl2;
                if (fa2 != null) {
                    cn.i = fa2;
                    bl3 = true;
                }
            }
        }
        return bl3;
    }

    public static void setStayHome() {
        if (cn.g != null) {
            stayX = cn.g.aY;
            stayY = cn.g.aZ;
            lost = 0;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void skillKC() {
        if (++delay > 35) {
            delay = 0;
        }
        if (delay == 1) {
            atk.castSkill(0);
            return;
        }
        if (delay == 8) {
            atk.castSkill(1);
            return;
        }
        if (delay == 15) {
            atk.castSkill(2);
            return;
        }
        if (delay == 22) {
            atk.castSkill(3);
            return;
        }
        if (delay != 29) return;
        atk.castSkill(4);
    }

    public static void skillStay() {
        if (++delay > 3) {
            delay = 0;
        }
        int n2 = delay;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean sleepRetry() {
        boolean bl2 = true;
        if (!sleep) return false;
        if (atk.targetValid()) {
            lost = 0;
            return bl2;
        }
        if ((++lost == 60 || lost >= 200) && atk.nativeAttack()) {
            sleep = true;
            lost = 0;
            return bl2;
        }
        boolean bl3 = bl2;
        if (lost < 200) return bl3;
        cn.i = null;
        lost = 0;
        sleep = true;
        return bl2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean stationary() {
        boolean bl2;
        boolean bl3 = bl2 = false;
        if (cn.g == null) return bl3;
        if (cn.g.aY == lastX && cn.g.aZ == lastY) {
            if (++idle >= 60) return true;
            return bl2;
        }
        lastX = cn.g.aY;
        lastY = cn.g.aZ;
        idle = 0;
        sleep = false;
        pending = false;
        fire = 0;
        lost = 0;
        atk.apply();
        return bl2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean stayAttack() {
        if (atk.nativeAttack()) {
            atk.noChase();
            atk.returnStayHome();
            return true;
        }
        atk.returnStayHome();
        return false;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean targetValid() {
        boolean bl2 = true;
        if (cn.i == null) return false;
        if (cn.g == null) return false;
        if (cn.i == cn.g) return false;
        if (cn.i.cu != 1) return false;
        if (cn.i.cx != 2) return false;
        if (cn.i.cF == 4) return false;
        if (cn.i.dy) return false;
        if (cn.i.x()) return false;
        return bl2;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void tick() {
        if (!init) {
            init = true;
            atk.apply();
        }
        if (!atk.active()) return;
        if (cn.g == null) return;
        if (mode <= 0) return;
        if (mode != 2) {
            if (mode == 3) {
                if (!atk.selectKC()) return;
                atk.skillKC();
                return;
            }
            if (!atk.stationary()) return;
            if (atk.sleepRetry()) return;
            if (atk.nativeAttack()) {
                sleep = true;
                lost = 0;
                return;
            }
            sleep = true;
            lost = 0;
            return;
        }
        atk.returnStayHome();
        atk.noChase();
        if (++delay > 12) {
            delay = 0;
        }
        if (delay != 1) return;
        atk.stayAttack();
        atk.returnStayHome();
    }

    public static void triggerAutoSkill() {
        fu.am[11] = true;
        fu.al[11] = true;
        fu.am[21] = true;
        fu.al[21] = true;
        if (cn.g != null) {
            cn.g.a(0, true);
        }
    }
}

