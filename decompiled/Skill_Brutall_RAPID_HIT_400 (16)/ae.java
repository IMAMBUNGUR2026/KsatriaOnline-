/*
 * Decompiled with CFR 0.152.
 */
public final class ae {
    public static void a() {
        cf.a();
        cg.av = aq.a("/interface/lock.img");
        cg.au = aq.a("/interface/glass.img");
        cg.ag = aq.a("/interface/hp_mp.img");
        cg.af = aq.a("/interface/infochar.img");
        cg.aj = aq.a("/interface/backinfo.img");
        cg.aF = new ce(aq.a("/interface/quest.img"), 12, 19);
        cg.al = aq.a("/interface/focusmap.img");
        cg.ah = aq.a("/interface/color_hp_mp.png");
        cg.ay = aq.a("/interface/color_hp_mpback.png");
        cg.am = aq.a("/interface/delayskill.img");
        cg.an = aq.a("/interface/loadimg.img");
        cg.ao = aq.a("/interface/eyedie.img");
        cg.ap = aq.a("/interface/hotkey.img");
        cg.aq = aq.a("/interface/hotkey2.img");
        cg.ar = aq.a("/interface/mess.img");
        cg.at = aq.a("/interface/gt.img");
        cg.as = aq.a("/interface/coloritem.img");
        cg.aE = new ce(aq.a("/interface/iconpk.png"), 12, 12);
        new ce(aq.a("/interface/ar.img"), 15, 15);
        cg.aD = new ce(aq.a("/interface/objminimap.png"), 7, 7);
        cg.aG = new ce(aq.a("/interface/screentab4.img"), 14, 14);
        cg.aC = new ce(aq.a("/interface/die_char.img"), 28, 42);
        int n2 = 0;
        while (n2 < cg.ab.length) {
            cg.ab[n2] = aq.a("/interface/tab" + n2 + ".img");
            ++n2;
        }
        cg.ac = aq.a(cg.ab[0].a);
        cg.ae = aq.a("/interface/textf.img");
        fa.cZ = aq.a("/interface/focus.img");
        fa.da = aq.a("/interface/newfocus.png");
        fa.db = aq.a("/shadow.png");
        fa.dc = aq.a("/shadow1.png");
        fa.dd = aq.a("/water.img");
        gc.c();
        cg.ak = aq.a("/interface/selected_hand.img");
        ah.c = new ce(aq.a("/interface/waiting.img"), 18, 18);
        bs.m = aq.a("/interface/logo.png");
        n2 = 0;
        while (n2 < fm.aP.length) {
            fm.aP[n2] = aq.a("/interface/screentab" + n2 + ".img");
            ++n2;
        }
        cg.ai = aq.a("/interface/popup.img");
        n2 = 0;
        while (n2 < cj.e.length) {
            cj.e[n2] = aq.a("/interface/chatpopup" + n2 + ".img");
            ++n2;
        }
        aq.a("/interface/infofocus.img");
        cf.l = aq.a("/interface/iconauto.img");
        cf.m = aq.a("/interface/iconxp.img");
        cf.s = new ce(aq.a("/interface/statusarea.png"), 11, 11);
        cf.u = new ce(aq.a("/interface/levelup.img"), 11, 11);
        ck.b = new ce(cg.al, 10, 10);
        cf.p = new ce(aq.a("/interface/focusingame.img"), 32, 11);
        cf.x = new ce(aq.a("/interface/event.img"), 22, 22);
        bw.w = new ce(aq.a("/interface/effitemdrop.img"), 15, 15);
        new ce(aq.a("/interface/monsample.img"), 36, 36);
        ce[] ceArray = new ce[1];
        eo.w = ceArray;
        ceArray[0] = new ce(aq.a("/interface/eff_inmap0.png"), 16, 16);
        fm.aQ = aq.a("/interface/sk_icn.png");
        fm.aR = aq.a("/interface/pk_icn.png");
        fm.aS = aq.a("/interface/arena_icn.png");
        cf.U = new ce(aq.a("/interface/iconarena.png"), 18, 18);
        if (!dx.h) {
            n2 = 0;
            while (n2 < cg.ad.length) {
                cg.ad[n2] = aq.a("/interface/hitscr" + n2 + ".png");
                ++n2;
            }
            n2 = 0;
            while (n2 < cf.P.length) {
                cf.P[n2] = aq.a(cg.ad[n2].a);
                cf.Q[n2] = aq.b(cg.ad[n2].a);
                ++n2;
            }
        }
        cg.aw = aq.a("/interface/rect.png");
        v.b = new ce[4];
        int[] nArray = new int[]{72, 112, 94, 105};
        int[] nArray2 = new int[]{74, 57, 54, 63};
        int n3 = 0;
        while (n3 < 4) {
            v.b[n3] = new ce(aq.a("/bg/nhabe" + (n3 + 1) + ".png"), nArray[n3], nArray2[n3]);
            ++n3;
        }
        cg.aI = new ce(143);
        cg.aJ = new ce(142);
        cg.aH = new ce(139);
        cg.ax = aq.a("/interface/imgselect_1.png");
        cg.aK = new ce(aq.a("/point/fgpass.png"), 14, 14);
        cg.az = aq.a("/interface/imghpsmall_back.png");
        cg.aA = aq.a("/interface/imghpsmall.png");
        cf.S = aq.a(cg.ay.a);
        cf.T = aq.a(cg.ah.a);
        ce[] ceArray2 = new ce[2];
        fa.ei = ceArray2;
        ceArray2[0] = new ce(150);
        fa.ei[1] = new ce(151);
        cg.aB = aq.a("/interface/18.png");
    }
}

