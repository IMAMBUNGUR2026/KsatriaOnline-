/*
 * Decompiled with CFR 0.152.
 */
package MOD.IMAMBUNGUR;

import MOD.IMAMBUNGUR.atkdiam;

public final class DoubleHit {
    public static boolean enabled = false;
    private static long nextWalkCleaveTick = 0L;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void applyLocalCooldown(int n2) {
        try {
            if (bq.r == null) return;
            if (n2 < 0) return;
            if (n2 >= bq.r.length) return;
            if (bq.I == null) return;
            if (n2 >= bq.I.length) return;
            Object object = ct.c(n2);
            if (object == null) return;
            if (((ew)object).k == null) return;
            if (bq.J == null) return;
            int n3 = bq.I[n2] + bq.J[n2] - 1;
            if (n3 < 0) return;
            if (n3 >= ((ew)object).k.length) return;
            object = ((ew)object).k[n3];
            if (object == null) return;
            bq.r[n2].b = n3 = ((fd)object).a();
            bq.r[n2].c = n3;
            bq.r[n2].a = dx.a();
            if (cn.g == null) return;
            if (((fd)object).a <= 0) return;
            if (cn.g.bt < ((fd)object).a) return;
            bq bq2 = cn.g;
            bq2.bt -= ((fd)object).a;
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    /*
     * Unable to fully structure code
     */
    public static et buildCleavePayload(short var0, byte var1_1) {
        var2_2 = new et();
        if (var0 != -1) {
            var2_2.a(new bf(var0, var1_1));
            var2_2.a(new bf(var0, var1_1));
        }
        try {
            if (cn.j == null || cn.g == null) ** GOTO lbl11
            var3_3 = cn.j.c();
            var4_4 = 0;
        }
        catch (Throwable var5_6) {
            ** continue;
        }
        while (true) {
            block12: {
                if (var4_4 < var3_3) break block12;
lbl11:
                // 4 sources

                while (true) {
                    if (var2_2.c() == 0 && var0 != -1) {
                        var2_2.a(new bf(var0, var1_1));
                        var2_2.a(new bf(var0, var1_1));
                    }
                    return var2_2;
                }
            }
            var5_5 = cn.j.a(var4_4);
            if (!(var5_5 instanceof fa)) ** GOTO lbl30
            var5_5 = (fa)var5_5;
            break;
        }
        {
            if (var5_5.cu != 1 || var5_5.br <= 0 || var5_5.cF == 4 || var5_5.cK || var5_5.x() || !cn.g.b((fa)var5_5) || (long)(var7_8 = var5_5.aZ - cn.g.aZ) * (var12_11 = (long)var7_8) + (var8_9 = (long)(var6_7 = var5_5.aY - cn.g.aY)) * (var10_10 = (long)var6_7) > 48400L) ** GOTO lbl30
            if (var5_5.ct != var0 && !DoubleHit.containsId(var2_2, (short)var5_5.ct)) {
                var14_12 = new bf((short)var5_5.ct, 1);
                var2_2.a(var14_12);
                var14_12 = new bf((short)var5_5.ct, 1);
                var2_2.a(var14_12);
            }
lbl30:
            // 5 sources

            if ((var6_7 = var2_2.c()) >= 40) ** GOTO lbl11
            ++var4_4;
            continue;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static boolean containsId(et et2, short s2) {
        if (et2 == null) {
            return false;
        }
        int n2 = et2.c();
        int n3 = 0;
        while (n3 < n2) {
            bf bf2 = (bf)et2.a(n3);
            if (bf2 != null && bf2.a == s2) {
                return true;
            }
            ++n3;
        }
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void executeBurstStack(q q2, et et2, boolean bl2, byte by2) {
        if (q2 == null) return;
        if (et2 == null) return;
        if (et2.c() == 0) {
            return;
        }
        byte[] byArray = DoubleHit.getBurstSlots(by2);
        synchronized (q2) {
            int n2 = 0;
            block5: while (n2 < 1) {
                int n3 = 0;
                while (true) {
                    int n4;
                    if (n3 >= (n4 = byArray.length)) {
                        ++n2;
                        continue block5;
                    }
                    by2 = byArray[n3];
                    if (by2 > 0) {
                        if (bl2) {
                            q2.b(et2, by2);
                        } else {
                            q2.a(et2, by2);
                        }
                    }
                    ++n3;
                }
                break;
            }
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    public static byte[] getBurstSlots(byte by2) {
        byte[] byArray = new byte[3];
        byArray[1] = 1;
        byArray[2] = 2;
        if (by2 == 1) {
            byArray = new byte[3];
            byArray[1] = 2;
            byArray[2] = 1;
        } else if (by2 == 2) {
            byArray = new byte[3];
            byArray[1] = 1;
            byArray[2] = 2;
        }
        byte[] byArray2 = new byte[byArray.length];
        by2 = 0;
        while (by2 < byArray.length) {
            byte by3 = byArray[by2];
            if (by3 > 0) {
                if (DoubleHit.isSkillReady(by3)) {
                    DoubleHit.applyLocalCooldown(by3);
                    byArray2[by2] = by3;
                } else {
                    byArray2[by2] = 0;
                }
            } else {
                byArray2[by2] = 0;
            }
            by2 = (byte)(by2 + 1);
        }
        return byArray2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static boolean handleChat(String string) {
        boolean bl2 = false;
        if (string == null) {
            return bl2;
        }
        try {
            boolean bl3;
            string = string.trim().toLowerCase();
            if (string.equals("dh on") || string.equals("/dh on")) {
                enabled = true;
                fu.c("DoubleHit: NYALA");
                return true;
            }
            if (string.equals("dh off") || string.equals("/dh off")) {
                enabled = false;
                fu.c("DoubleHit: MATI");
                return true;
            }
            if (!string.equals("dh")) {
                bl3 = bl2;
                if (!string.equals("/dh")) return bl3;
            }
            bl3 = !enabled;
            enabled = bl3;
            StringBuffer stringBuffer = new StringBuffer("DoubleHit: ");
            bl3 = enabled;
            string = bl3 ? "NYALA" : "MATI";
            fu.c(stringBuffer.append(string).toString());
            return true;
        }
        catch (Throwable throwable) {
            return bl2;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean handleModChat(String string) {
        boolean bl2;
        boolean bl3 = true;
        if (string == null) {
            return false;
        }
        try {
            string = string.trim().toLowerCase();
            bl2 = bl3;
        }
        catch (Throwable throwable) {
            return false;
        }
        if (atkdiam.handleChat(string)) return bl2;
        bl2 = DoubleHit.handleChat(string);
        if (!bl2) return false;
        return bl3;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static boolean isSkillReady(int n2) {
        boolean bl2;
        block8: {
            block7: {
                bl2 = true;
                if (n2 == 0) {
                    return bl2;
                }
                try {
                    if (bq.r == null) return false;
                    if (n2 < 0) return false;
                }
                catch (Throwable throwable) {
                    return false;
                }
                if (n2 < bq.r.length) break block7;
                return false;
            }
            if (bq.I == null) return false;
            if (n2 >= bq.I.length) return false;
            if (bq.I[n2] > 0) break block8;
            return false;
        }
        ad ad2 = bq.r[n2];
        boolean bl3 = bl2;
        if (ad2 == null) return bl3;
        n2 = ad2.b;
        bl3 = bl2;
        if (n2 <= 0) return bl3;
        return false;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void sendA(q q2, et et2, byte by2) {
        Object object;
        byte by3;
        if (q2 == null) {
            return;
        }
        short s2 = -1;
        if (cn.i != null) {
            s2 = (short)cn.i.ct;
            by3 = cn.i.cu;
        } else if (et2 != null && et2.c() > 0 && (object = (bf)et2.a(0)) != null) {
            s2 = ((bf)object).a;
            by3 = ((bf)object).b;
        } else {
            by3 = 1;
        }
        et et3 = DoubleHit.buildCleavePayload(s2, by3);
        object = et2;
        if (et3 != null) {
            object = et3.c() == 0 ? et2 : et3;
        }
        synchronized (q2) {
            q2.a((et)object, by2);
        }
        if (!enabled) return;
        if (atkdiam.isSafeZone()) return;
        DoubleHit.executeBurstStack(q2, (et)object, false, by2);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void sendB(q q2, et et2, byte by2) {
        Object object;
        byte by3;
        if (q2 == null) {
            return;
        }
        short s2 = -1;
        if (cn.i != null) {
            s2 = (short)cn.i.ct;
            by3 = cn.i.cu;
        } else if (et2 != null && et2.c() > 0 && (object = (bf)et2.a(0)) != null) {
            s2 = ((bf)object).a;
            by3 = ((bf)object).b;
        } else {
            by3 = 0;
        }
        et et3 = DoubleHit.buildCleavePayload(s2, by3);
        object = et2;
        if (et3 != null) {
            object = et3.c() == 0 ? et2 : et3;
        }
        synchronized (q2) {
            q2.b((et)object, by2);
        }
        if (!enabled) return;
        if (atkdiam.isSafeZone()) return;
        DoubleHit.executeBurstStack(q2, (et)object, true, by2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public static void tick() {
        et et2;
        short s2;
        byte by2 = 1;
        if (!enabled) {
            return;
        }
        if (atkdiam.isSafeZone()) return;
        if (cn.g == null) return;
        if (cn.g.br <= 0) return;
        if (cn.g.cF == 4) return;
        long l2 = System.currentTimeMillis();
        if (l2 < nextWalkCleaveTick) return;
        nextWalkCleaveTick = l2 + 320L;
        q q2 = q.a();
        if (q2 == null) return;
        short s3 = s2 = -1;
        byte by3 = by2;
        if (cn.i != null) {
            s3 = s2;
            by3 = by2;
            if (cn.i.cu == 1) {
                s3 = s2;
                by3 = by2;
                if (cn.i.br > 0) {
                    s3 = s2;
                    by3 = by2;
                    if (cn.i.cF != 4) {
                        s3 = s2;
                        by3 = by2;
                        if (!cn.i.cK) {
                            s3 = s2;
                            by3 = by2;
                            if (!cn.i.x()) {
                                s3 = s2;
                                by3 = by2;
                                if (cn.g.b(cn.i)) {
                                    s3 = (short)cn.i.ct;
                                    by3 = cn.i.cu;
                                }
                            }
                        }
                    }
                }
            }
        }
        if ((et2 = DoubleHit.buildCleavePayload(s3, by3)) == null) return;
        if (et2.c() == 0) return;
        DoubleHit.executeBurstStack(q2, et2, false, (byte)0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void tickGameLoop() {
        try {
            atkdiam.tick();
        }
        catch (Throwable throwable) {}
        try {
            DoubleHit.tick();
        }
        catch (Throwable throwable) {}
        try {
            dh.tickDelayedCast();
            return;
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
    public static boolean trigger(fa object) {
        boolean bl2 = true;
        if (!enabled) return false;
        if (object == null) return false;
        if (cn.g == null) return false;
        if (atkdiam.isSafeZone()) {
            return false;
        }
        try {
            if (((fa)object).cF == 4) return false;
            if (((fa)object).cu != 1) return false;
            if (((fa)object).br <= 0) return false;
            short s2 = (short)((fa)object).ct;
            byte by2 = ((fa)object).cu;
            object = DoubleHit.buildCleavePayload(s2, by2);
            DoubleHit.sendA(q.a(), (et)object, (byte)1);
            return bl2;
        }
        catch (Throwable throwable) {
            return false;
        }
    }
}

