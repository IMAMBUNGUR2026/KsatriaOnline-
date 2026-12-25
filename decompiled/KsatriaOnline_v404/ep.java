/*
 * Decompiled with CFR 0.152.
 */
public class ep {
    public static void a() {
        int n2;
        dg.a();
        ey.hq = p.c("/interface/lock.img");
        ey.hp = p.c("/interface/glass.img");
        ey.ha = p.c("/interface/hp_mp.img");
        ey.gZ = p.c("/interface/infochar.img");
        ey.hd = p.c("/interface/backinfo.img");
        ey.hB = new fd(p.c("/interface/quest.img"), 12, 19);
        ey.hg = p.c("/interface/focusmap.img");
        ey.hb = p.c("/interface/color_hp_mp.png");
        ey.ht = p.c("/interface/color_hp_mpback.png");
        ey.hh = p.c("/interface/delayskill.img");
        ey.hi = p.c("/interface/loadimg.img");
        ey.hj = p.c("/interface/eyedie.img");
        ey.hk = p.c("/interface/hotkey.img");
        ey.hl = p.c("/interface/hotkey2.img");
        ey.hm = p.c("/interface/mess.img");
        ey.ho = p.c("/interface/gt.img");
        ey.hn = p.c("/interface/coloritem.img");
        ey.hz = new fd(p.c("/interface/iconpk.png"), 12, 12);
        ey.hA = new fd(p.c("/interface/ar.img"), 15, 15);
        ey.hy = new fd(p.c("/interface/objminimap.png"), 7, 7);
        ey.hD = new fd(p.c("/interface/screentab4.img"), 14, 14);
        ey.hx = new fd(p.c("/interface/die_char.img"), 28, 42);
        for (n2 = 0; n2 < ey.gV.length; ++n2) {
            ey.gV[n2] = p.c("/interface/tab" + n2 + ".img");
        }
        ey.gW = p.a(ey.gV[0].a);
        ey.gY = p.c("/interface/textf.img");
        bi.dx = p.c("/interface/focus.img");
        bi.dy = p.c("/interface/newfocus.png");
        bi.dz = p.c("/shadow.png");
        bi.dA = p.c("/shadow1.png");
        bi.dB = p.c("/water.img");
        eu.c();
        ey.hf = p.c("/interface/selected_hand.img");
        dy.W = new fd(p.c("/interface/waiting.img"), 18, 18);
        dc.t = s.k ? p.c("/interface/logoip.png") : p.c("/interface/logo.png");
        for (n2 = 0; n2 < dw.af.length; ++n2) {
            dw.af[n2] = p.c("/interface/screentab" + n2 + ".img");
        }
        ey.hc = p.c("/interface/popup.img");
        for (n2 = 0; n2 < dz.j.length; ++n2) {
            dz.j[n2] = p.c("/interface/chatpopup" + n2 + ".img");
        }
        dg.C = p.c("/interface/infofocus.img");
        dg.D = p.c("/interface/iconauto.img");
        dg.E = p.c("/interface/iconxp.img");
        dg.M = new fd(p.c("/interface/statusarea.png"), 11, 11);
        dg.O = new fd(p.c("/interface/levelup.img"), 11, 11);
        dm.m = new fd(ey.hg, 10, 10);
        dg.I = new fd(p.c("/interface/focusingame.img"), 32, 11);
        dg.R = new fd(p.c("/interface/event.img"), 22, 22);
        aw.w = new fd(p.c("/interface/effitemdrop.img"), 15, 15);
        ey.hC = new fd(p.c("/interface/monsample.img"), 36, 36);
        fn.y = new fd[1];
        fn.y[0] = new fd(p.c("/interface/eff_inmap0.png"), 16, 16);
        dw.ag = p.c("/interface/sk_icn.png");
        dw.ah = p.c("/interface/pk_icn.png");
        dw.ai = p.c("/interface/arena_icn.png");
        dg.bg = new fd(p.c("/interface/iconarena.png"), 18, 18);
        if (!s.l) {
            for (n2 = 0; n2 < ey.gX.length; ++n2) {
                ey.gX[n2] = p.c("/interface/hitscr" + n2 + ".png");
            }
            for (n2 = 0; n2 < dg.aJ.length; ++n2) {
                dg.aJ[n2] = p.a(ey.gX[n2].a);
                dg.aK[n2] = p.b(ey.gX[n2].a);
            }
        }
        ey.hr = p.c("/interface/rect.png");
        ev.b = new fd[4];
        int[] nArray = new int[]{72, 112, 94, 105};
        int[] nArray2 = new int[]{74, 57, 54, 63};
        for (int i2 = 0; i2 < 4; ++i2) {
            ev.b[i2] = new fd(p.c("/bg/nhabe" + (i2 + 1) + ".png"), nArray[i2], nArray2[i2]);
        }
        ey.hF = new fd(143);
        ey.hG = new fd(142);
        ey.hE = new fd(139);
        ey.hs = p.c("/interface/imgselect_1.png");
        ey.hH = new fd(p.c("/point/fgpass.png"), 14, 14);
        ey.hu = p.c("/interface/imghpsmall_back.png");
        ey.hv = p.c("/interface/imghpsmall.png");
        dg.aM = p.a(ey.ht.a);
        dg.aN = p.a(ey.hb.a);
        bi.fA = new fd[2];
        bi.fA[0] = new fd(150);
        bi.fA[1] = new fd(151);
        ey.hw = p.c("/interface/18.png");
    }
}

