/*
 * Decompiled with CFR 0.152.
 */
package MOD.IMAMBUNGUR;

import MOD.IMAMBUNGUR.atk;
import MOD.IMAMBUNGUR.menu;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 * Duplicate member names - consider using --renamedupmembers true
 */
public class skillArea {
    static skillArea a;
    public static long lastUse1;
    public static long lastUse2;
    public static long lastUse3;

    public static skillArea a() {
        if (a == null) {
            a = new skillArea();
        }
        return a;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static et kodeNuklir_SDDE-372() {
        et et2 = new et();
        if (cn.i == null || cn.i.br <= 0 || cn.i.cF == 4 || cn.i.dy || cn.i.x()) return et2;
        int n2 = 0;
        while (n2 < 20) {
            et2.a(new bf((short)cn.i.ct, cn.i.cu));
            ++n2;
        }
        return et2;
    }

    public static void preAttack(et et2, byte by2) {
        long l2;
        ew ew2 = ct.c(20);
        if (ew2 != null && fu.ak - lastUse1 <= (l2 = (long)ew2.j)) {
            q.a().a(et2, (byte)20);
            lastUse1 = fu.ak;
        }
        if (ct.c(0) != null && fu.ak - lastUse2 <= 1000L) {
            q.a().a(et2, (byte)0);
            lastUse2 = fu.ak;
        }
        if ((ew2 = ct.c(1)) != null && fu.ak - lastUse3 <= (l2 = (long)ew2.j)) {
            q.a().a(et2, (byte)1);
            lastUse3 = fu.ak;
        }
    }

    et a() {
        et et2 = new et();
        int n2 = 0;
        while (n2 < 5) {
            et2.a(new bf((short)cn.i.ct, cn.i.cu));
            ++n2;
        }
        return et2;
    }

    public final void a(et et2, byte by2) {
        if (!menu.skill || by2 < 1) {
            q.a().a(et2, by2);
            return;
        }
        int n2 = 0;
        while (true) {
            Object object;
            if (n2 >= cn.j.c()) {
                object = q.a();
                ((q)object).a(et2, by2);
                ((q)object).a(et2, by2);
                this.aa();
                return;
            }
            object = (fa)cn.j.a(n2);
            if (object != null && ((fa)object).cu == 1) {
                et2.a(new bf((short)((fa)object).ct, ((fa)object).cu));
            }
            ++n2;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void aa() {
        if (cn.i == null) return;
        et et2 = this.a();
        int n2 = 0;
        while (n2 < 3) {
            q.a().a(et2, (byte)n2);
            ++n2;
        }
        return;
    }

    et b() {
        et et2 = new et();
        int n2 = 0;
        while (n2 < 5) {
            et2.a(new bf((short)cn.i.ct, cn.i.cu));
            ++n2;
        }
        return et2;
    }

    public final void b(et et2, byte by2) {
        if (!menu.skill || by2 < 1) {
            q.a().b(et2, by2);
            return;
        }
        int n2 = 0;
        while (true) {
            Object object;
            if (n2 >= cn.j.c()) {
                object = q.a();
                ((q)object).b(et2, by2);
                ((q)object).b(et2, by2);
                this.bb();
                return;
            }
            object = (fa)cn.j.a(n2);
            if (object != null && ((fa)object).cu == 1) {
                et2.a(new bf((short)((fa)object).ct, ((fa)object).cu));
            }
            ++n2;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void bb() {
        if (cn.i == null) return;
        int n2 = 0;
        while (true) {
            if (n2 >= 1) {
                fa fa2 = cn.i;
                if (fa2 == null) return;
                n2 = fa2.ct;
                cn.a(n2, (byte)1);
                cn.a(n2, (byte)1);
                return;
            }
            q.a().b(skillArea.kodeNuklir_SDDE-372(), (byte)n2);
            atk.selectMonster();
            ++n2;
        }
    }

    et c() {
        et et2 = new et();
        int n2 = 0;
        while (n2 < 5) {
            et2.a(new bf((short)cn.i.ct, cn.i.cu));
            ++n2;
        }
        return et2;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void cc() {
        if (cn.i == null) return;
        int n2 = 0;
        while (true) {
            if (n2 >= 1) {
                fa fa2 = cn.i;
                if (fa2 == null) return;
                n2 = fa2.ct;
                cn.a(n2, (byte)1);
                cn.a(n2, (byte)1);
                return;
            }
            q.a().b(skillArea.kodeNuklir_SDDE-372(), (byte)n2);
            atk.selectMonster();
            ++n2;
        }
    }
}

