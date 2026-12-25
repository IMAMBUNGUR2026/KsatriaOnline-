/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.rms.RecordStore
 */
package MOD.IMAMBUNGUR;

import javax.microedition.rms.RecordStore;

public final class atkdiam {
    private static final int REC_DIAM = 2;
    private static final String STORE_NAME = "hfd_setting";
    private static int anchorX;
    private static int anchorY;
    private static boolean attackArmed;
    public static int delaySeconds;
    public static boolean isEnabled;
    private static boolean isStill;
    private static int lastMapId;
    public static int maxRadius;
    private static long nextAttackTick;
    private static boolean settingLoaded;
    private static long stillStartTime;

    static {
        isEnabled = false;
        delaySeconds = 6;
        maxRadius = 180;
        settingLoaded = false;
        lastMapId = -9999;
        isStill = false;
        stillStartTime = 0L;
        attackArmed = false;
        anchorX = -1;
        anchorY = -1;
        nextAttackTick = 0L;
    }

    private atkdiam() {
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static void ensureRecordCapacity(RecordStore recordStore, int n2) {
        try {
            while (true) {
                if (recordStore.getNumRecords() >= n2) {
                    return;
                }
                recordStore.addRecord(new byte[0], 0, 0);
            }
        }
        catch (Throwable throwable) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static void executeContinuousAttack(long l2) {
        int n2;
        int n3;
        try {
            if (atkdiam.isSafeZone()) {
                atkdiam.resetAttackState();
                return;
            }
            if (bq.o != 1) {
                bq.o = 1;
                if (anchorX != -1 && anchorY != -1) {
                    bq.R = anchorX;
                    bq.S = anchorY;
                }
            }
            bq.X = true;
            n3 = anchorX != -1 ? anchorX : cn.g.aY;
            n2 = anchorY != -1 ? anchorY : cn.g.aZ;
            if (cn.i != null) {
                if (cn.g.y()) return;
                if (!cn.g.b(cn.i)) return;
                if (cn.i.br <= 0 || cn.i.cF == 4 || cn.i.cK || cn.i.x()) {
                    cn.i = null;
                    cf.K = false;
                }
            }
            if (cn.i == null) {
                fa fa2 = atkdiam.findNearestValidMonster(n3, n2, maxRadius);
                if (fa2 == null) return;
                cn.i = fa2;
                cf.K = true;
                if (cn.g.y() || !cn.g.b(cn.i)) {
                    cn.i = null;
                    cf.K = false;
                    return;
                }
            }
        }
        catch (Throwable throwable) {
            return;
        }
        if (cn.i == null) return;
        long l3 = n2;
        long l4 = n3 = cn.i.aY - n3;
        long l5 = n3;
        if ((long)(n2 = cn.i.aZ - n2) * l3 + l4 * l5 > (long)maxRadius * (long)maxRadius) {
            cn.i = null;
            cf.K = false;
            return;
        }
        if (l2 < nextAttackTick) return;
        nextAttackTick = 400L + l2;
        if (cn.g.cF == 2) return;
        if (cn.g.cF == 4) return;
        cn.g.m_();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static fa findNearestValidMonster(int n2, int n3, int n4) {
        int n5;
        block7: {
            if (cn.g == null) return null;
            if (cn.j != null) break block7;
            return null;
        }
        Object object = null;
        long l2 = n4;
        l2 = (long)n4 * l2;
        try {
            n5 = cn.j.c();
            n4 = 0;
        }
        catch (Throwable throwable) {
            return null;
        }
        while (n4 < n5) {
            block8: {
                Object object2 = cn.j.a(n4);
                if (!(object2 instanceof fa) || (object2 = (fa)object2) == null) break block8;
                if (((fa)object2).cu != 1 || ((fa)object2).br <= 0 || ((fa)object2).cF == 4 || ((fa)object2).cK || ((fa)object2).x() || !cn.g.b((fa)object2)) break block8;
                int n6 = ((fa)object2).aY - n2;
                int n7 = ((fa)object2).aZ;
                long l3 = n6;
                long l4 = n6;
                long l5 = n7 -= n3;
                if ((l5 = (long)n7 * l5 + l3 * l4) < l2) {
                    l2 = l5;
                    object = object2;
                }
            }
            ++n4;
        }
        return object;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static int getMapId() {
        try {
            if (fu.q == null) return -1;
            return fu.q.d;
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return -1;
    }

    /*
     * Enabled aggressive block sorting
     */
    public static boolean handleChat(String string) {
        boolean bl2 = false;
        boolean bl3 = false;
        if (string.equals("diam on") || string.equals("/diam on") || string.equals("MOD/IMAMBUNGUR/atkdiam on") || string.equals("/MOD/IMAMBUNGUR/atkdiam on")) {
            isEnabled = true;
            atkdiam.saveSettings();
            atkdiam.resetAttackState();
            fu.c("Auto Diam: NYALA (6s)");
            return true;
        }
        if (string.equals("diam off") || string.equals("/diam off") || string.equals("MOD/IMAMBUNGUR/atkdiam off") || string.equals("/MOD/IMAMBUNGUR/atkdiam off")) {
            isEnabled = false;
            atkdiam.saveSettings();
            atkdiam.resetAttackState();
            fu.c("Auto Diam: MATI");
            return true;
        }
        if (!(string.equals("diam") || string.equals("/diam") || string.equals("MOD/IMAMBUNGUR/atkdiam"))) {
            if (!string.equals("/MOD/IMAMBUNGUR/atkdiam")) return bl3;
        }
        bl3 = isEnabled ? bl2 : true;
        isEnabled = bl3;
        atkdiam.saveSettings();
        atkdiam.resetAttackState();
        StringBuffer stringBuffer = new StringBuffer("Auto Diam: ");
        string = isEnabled ? "NYALA (6s)" : "MATI";
        fu.c(stringBuffer.append(string).toString());
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean isSafeZone() {
        boolean bl2 = true;
        int n2 = atkdiam.getMapId();
        if (n2 == 54) return false;
        if (n2 == 56) return false;
        if (n2 == 58) return false;
        if (n2 == 60) {
            return false;
        }
        boolean bl3 = bl2;
        if (cs.a()) return bl3;
        bl3 = bl2;
        if (n2 == 0) return bl3;
        bl3 = bl2;
        if (n2 == 1) return bl3;
        bl3 = bl2;
        if (n2 == 33) return bl3;
        bl3 = bl2;
        if (n2 == 34) return bl3;
        bl3 = bl2;
        if (n2 == 35) return bl3;
        bl3 = bl2;
        if (n2 == 67) return bl3;
        bl3 = bl2;
        if (n2 == 68) return bl3;
        bl3 = bl2;
        if (n2 == 69) return bl3;
        bl3 = bl2;
        if (n2 == 70) return bl3;
        bl3 = bl2;
        if (n2 == 82) return bl3;
        bl3 = bl2;
        if (n2 == 83) return bl3;
        bl3 = bl2;
        if (n2 == 84) return bl3;
        bl3 = bl2;
        if (n2 == 85) return bl3;
        bl3 = bl2;
        if (n2 == 86) return bl3;
        try {
            if (df.gE == null) return false;
            if (n2 < 0) return false;
        }
        catch (Throwable throwable) {
            return false;
        }
        if (n2 >= df.gE.length) return false;
        String string = df.gE[n2];
        if (string == null) return false;
        string = string.toLowerCase();
        bl3 = bl2;
        if (string.indexOf("th\u00e0nh ph\u1ed1 kho b\u00e1u") >= 0) return bl3;
        bl3 = bl2;
        if (string.indexOf("kota emas") >= 0) return bl3;
        bl3 = bl2;
        if (string.indexOf("th\u00e0nh ph\u1ed1 c\u1ea3ng") >= 0) return bl3;
        bl3 = bl2;
        if (string.indexOf("kota pelabuhan") >= 0) return bl3;
        bl3 = bl2;
        if (string.indexOf("s\u00f3i tr\u1eafng") >= 0) return bl3;
        bl3 = bl2;
        if (string.indexOf("serigala") >= 0) return bl3;
        bl3 = bl2;
        if (string.indexOf("l\u00e0ng nh\u1ecf") >= 0) return bl3;
        bl3 = bl2;
        if (string.indexOf("desa kecil") >= 0) return bl3;
        bl3 = bl2;
        if (string.indexOf("mua b\u00e1n") >= 0) return bl3;
        bl3 = bl2;
        if (string.indexOf("pasar") >= 0) return bl3;
        bl3 = bl2;
        if (string.indexOf("tuy\u1ebft") >= 0) return bl3;
        n2 = string.indexOf("salju");
        bl3 = bl2;
        if (n2 >= 0) return bl3;
        return false;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void loadSettings() {
        block35: {
            block33: {
                var0 /* !! */  = null;
                var1_6 /* !! */  = null;
                var2_9 = false;
                var3_10 = true;
                if (atkdiam.settingLoaded) lbl-1000:
                // 3 sources

                {
                    return;
                }
                atkdiam.settingLoaded = true;
                var1_6 /* !! */  = var4_11 = RecordStore.openRecordStore((String)"hfd_setting", (boolean)true);
                atkdiam.ensureRecordCapacity(var1_6 /* !! */ , 2);
                var0 /* !! */  = (RecordStore)var1_6 /* !! */ .getRecord(2);
                if (var0 /* !! */  == null) break block33;
                var5_13 = ((RecordStore)var0 /* !! */ ).length;
                if (var5_13 < 2) break block33;
                if (var0 /* !! */ [0] != true) break block35;
lbl19:
                // 2 sources

                while (true) {
                    block34: {
                        atkdiam.isEnabled = var3_10;
                        atkdiam.delaySeconds = (int)var0 /* !! */ [1];
                        var0 /* !! */  = var1_6 /* !! */ ;
                        if (atkdiam.delaySeconds > 0) break block34;
                        atkdiam.delaySeconds = 6;
                        var0 /* !! */  = var1_6 /* !! */ ;
                    }
lbl29:
                    // 5 sources

                    while (true) {
                        if (var0 /* !! */  == null) ** GOTO lbl-1000
                        try {
                            var0 /* !! */ .closeRecordStore();
                        }
                        catch (Throwable var1_7) {}
                        ** continue;
                        break;
                    }
                    break;
                }
            }
            var6_14 = new String(new char[]{'h', 'f', 'd', '_', 'a', 't', 'k', 'd', 'i', 'a', 'm'});
            var4_11 = RecordStore.openRecordStore((String)var6_14, (boolean)false);
            var0 /* !! */  = var1_6 /* !! */ ;
            if (var4_11 == null) ** GOTO lbl29
            if (var4_11.getNumRecords() <= 0 || (var0 /* !! */  = (RecordStore)var4_11.getRecord(1)) == null) ** GOTO lbl56
            var5_13 = ((RecordStore)var0 /* !! */ ).length;
            if (var5_13 < 2) ** GOTO lbl56
            var3_10 = var2_9;
            if (var0 /* !! */ [0] == true) {
                var3_10 = true;
            }
            atkdiam.isEnabled = var3_10;
            atkdiam.delaySeconds = (int)var0 /* !! */ [1];
            if (atkdiam.delaySeconds <= 0) {
                atkdiam.delaySeconds = 6;
            }
lbl56:
            // 5 sources

            var4_11.closeRecordStore();
            RecordStore.deleteRecordStore((String)var6_14);
lbl59:
            // 2 sources

            while (true) {
                atkdiam.saveSettings();
                break;
            }
            catch (Throwable var0_1) {}
            finally {
                var0 /* !! */  = var1_6 /* !! */ ;
                ** GOTO lbl29
            }
            catch (Throwable var1_8) lbl-1000:
            // 2 sources

            {
                while (true) {
                    if (var0 /* !! */  != null) {
                        var0 /* !! */ .closeRecordStore();
                    }
lbl71:
                    // 4 sources

                    throw var1_6 /* !! */ ;
                }
            }
            {
                catch (Throwable var0_2) {
                    ** continue;
                }
            }
            {
                catch (Throwable var0_3) {
                    ** continue;
                }
            }
            catch (Throwable var0_4) {
                var0 /* !! */  = var1_6 /* !! */ ;
            }
            catch (Throwable var0_5) {
                var0 /* !! */  = var1_6 /* !! */ ;
                ** continue;
            }
            catch (Throwable var4_12) {
                var0 /* !! */  = var1_6 /* !! */ ;
                var1_6 /* !! */  = var4_12;
                ** continue;
            }
        }
        var3_10 = false;
        ** while (true)
    }

    private static void resetAttackState() {
        attackArmed = false;
        isStill = false;
        stillStartTime = 0L;
        anchorX = -1;
        anchorY = -1;
        if (bq.o == 1) {
            bq.o = 0;
        }
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void saveSettings() {
        block17: {
            var0 = null;
            var1_4 = true;
            var0 = var2_5 /* !! */  = RecordStore.openRecordStore((String)"hfd_setting", (boolean)true);
            try {
                atkdiam.ensureRecordCapacity(var0, 2);
                var2_5 /* !! */  = (RecordStore)new byte[2];
                var3_10 = atkdiam.isEnabled;
                if (!var3_10) break block17;
            }
            catch (Throwable var2_8) {
                ** continue;
            }
lbl10:
            // 2 sources

            while (true) {
                var2_5 /* !! */ [0] = (RecordStore)((byte)var1_4);
                var2_5 /* !! */ [1] = (RecordStore)((byte)atkdiam.delaySeconds);
                var0.setRecord(2, (byte[])var2_5 /* !! */ , 0, ((RecordStore)var2_5 /* !! */ ).length);
lbl15:
                // 3 sources

                while (true) {
                    if (var0 == null) ** GOTO lbl19
                    var0.closeRecordStore();
lbl19:
                    // 3 sources

                    return;
                    break;
                }
                break;
            }
        }
        var1_4 = false;
        ** while (true)
        catch (Throwable var2_6) lbl-1000:
        // 2 sources

        {
            while (true) {
                if (var0 != null) {
                    var0.closeRecordStore();
                }
lbl29:
                // 4 sources

                throw var2_7;
            }
        }
        catch (Throwable var0_1) {
            var0 = null;
            ** GOTO lbl15
        }
        catch (Throwable var0_2) {
            ** continue;
        }
        {
            catch (Throwable var0_3) {
                ** continue;
            }
        }
        catch (Throwable var2_9) {
            ** continue;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void tick() {
        if (!settingLoaded) {
            atkdiam.loadSettings();
        }
        if (!isEnabled || cn.g == null) {
            if (!attackArmed) return;
            atkdiam.resetAttackState();
            return;
        }
        int n2 = atkdiam.getMapId();
        if (n2 != -1) {
            if (lastMapId == -9999) {
                lastMapId = n2;
            } else if (n2 != lastMapId) {
                lastMapId = n2;
                atkdiam.resetAttackState();
                return;
            }
        }
        if (atkdiam.isSafeZone()) {
            if (!attackArmed) return;
            atkdiam.resetAttackState();
            return;
        }
        if (cn.g.br <= 0 && cn.g.cF == 4) {
            if (!attackArmed) return;
            atkdiam.resetAttackState();
            return;
        }
        long l2 = System.currentTimeMillis();
        n2 = !fu.e(0) && !fu.e(1) && !fu.e(2) && !fu.e(3) ? 0 : 1;
        if (n2 != 0) {
            if (attackArmed) {
                atkdiam.resetAttackState();
                return;
            }
            isStill = false;
            stillStartTime = 0L;
            anchorX = -1;
            anchorY = -1;
            return;
        }
        if (!attackArmed) {
            if (!isStill) {
                isStill = true;
                stillStartTime = l2;
                return;
            }
            long l3 = stillStartTime;
            long l4 = delaySeconds;
            if (l2 - l3 < l4 * 1000L) return;
            attackArmed = true;
            anchorX = cn.g.aY;
            anchorY = cn.g.aZ;
            bq.R = anchorX;
            bq.S = anchorY;
            bq.o = 1;
            bq.X = true;
            fu.c(new StringBuffer("Auto Diam: Terpicu (").append(delaySeconds).append("s)").toString());
        }
        atkdiam.executeContinuousAttack(l2);
    }
}

