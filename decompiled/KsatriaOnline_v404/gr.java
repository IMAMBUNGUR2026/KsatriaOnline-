/*
 * Decompiled with CFR 0.152.
 */
import com.silverknight.TemMidlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;

public class gr
extends ey {
    short a;
    byte b;
    public static final byte c = 0;
    public static final byte d = 1;
    public static final byte e = 2;
    public static final byte f = 3;
    public static byte g = (byte)100;
    public static byte h = 0;
    public static byte i = 1;
    public static byte j = (byte)2;
    public static byte k = (byte)3;
    public static byte l = (byte)4;
    public static byte m = (byte)5;
    public static byte n = (byte)6;
    public static byte o = (byte)7;
    public static byte p = (byte)8;
    public static byte q = (byte)9;
    public static byte r = (byte)10;
    public static byte s = (byte)11;
    public static byte t = (byte)12;
    public static byte u = (byte)13;
    public static byte v = (byte)14;
    public static byte w = (byte)15;
    public static byte x = (byte)16;
    public static byte y = (byte)17;
    public static byte z = (byte)18;
    public static byte A = (byte)19;
    public static byte B = (byte)20;
    public static byte C = (byte)21;
    String D = "";
    String E = "";

    public void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                gq.a().a((byte)1, this.E, (byte)0, (short)0, 0);
                eq.l();
                break;
            }
            case 1: {
                gq.a().b((byte)2, this.D);
                eq.l();
                break;
            }
            case 2: {
                eq.l();
                if (n3 < 0) break;
                gq.a().c(this.a, this.b, (byte)n3);
                break;
            }
            case 3: {
                bi.cN = (byte)(bi.cN + 1);
                if (bi.cN >= bi.cM.length - 1) {
                    eq.t.a(null, bi.cM[bi.cM.length - 1], n3, (byte)2, false, 2);
                    break;
                }
                t t2 = new t("ReadMessenge menu");
                en en2 = new en(fq.af, 3, n3, (ey)this);
                t2.a(en2);
                eq.t.a(t2, bi.cM[bi.cN], n3, (byte)2, false, 2);
                break;
            }
            case 4: {
                eq.t.k();
                gq.a().b((byte)2, (short)0);
                eq.a(fq.aQ, new en(fq.ac, -1));
                break;
            }
            case 20: {
                if (s.h()) {
                    TemMidlet.makePurchase(TemMidlet.google_productIds[n3]);
                    break;
                }
                if (TemMidlet.currentIAPStore == 2) {
                    TemMidlet.makePurchase(TemMidlet.google_productIds[n3]);
                    break;
                }
                if (TemMidlet.currentIAPStore != 1) break;
                if (TemMidlet.isBlockNOKIAStore) {
                    eq.a("Comming soon !");
                    break;
                }
                if (TemMidlet.isBlockNOKIAStore) break;
                eq.a(fq.aQ, new en(fq.ac, -1));
                TemMidlet.makePurchase(TemMidlet.productIds[0]);
            }
        }
    }

    public void a(gl gl2) {
        try {
            eq.l();
            ek.bC = 1;
            ek.bD = gl2.b().readByte();
            ek.bO = gl2.b().readUTF();
            ek.bQ.b();
            short s2 = gl2.b().readShort();
            byte by2 = gl2.b().readByte();
            if (s2 != -1 && by2 == 7) {
                bg bg2 = aw.c(s2);
                if (bg2 != null) {
                    ek.bm = bg2;
                } else {
                    ek.bm = new bg();
                    ek.bm.V = s2;
                    ek.bm.u = 7;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void b(gl gl2) {
        try {
            int n2;
            int n3;
            short s2;
            short s3 = gl2.b().readShort();
            String string = gl2.b().readUTF();
            string = string.toLowerCase();
            int n4 = gl2.b().readInt();
            int n5 = gl2.b().readInt();
            int n6 = gl2.b().readInt();
            int n7 = gl2.b().readInt();
            byte by2 = gl2.b().readByte();
            byte by3 = gl2.b().readByte();
            byte by4 = gl2.b().readByte();
            byte by5 = gl2.b().readByte();
            if (cx.g == null) {
                cx.g = new cl(s3, 0, string.toLowerCase(), 50, 50);
            }
            cx.g.a((int)by2, (int)by4, (int)by5);
            byte by6 = gl2.b().readByte();
            bf[] bfArray = new bf[by6];
            int n8 = 0;
            for (s2 = 0; s2 < cx.g.P.length; ++s2) {
                cx.g.P[s2] = "0";
            }
            for (s2 = 0; s2 < by6; ++s2) {
                bfArray[s2] = er.a.equals("1.1.0") ? new bf(gl2.b().readUnsignedByte(), gl2.b().readUnsignedShort()) : new bf(gl2.b().readUnsignedByte(), gl2.b().readInt());
                if (bfArray[s2].a >= 16 && bfArray[s2].a <= 20) {
                    cx.g.P[bfArray[s2].a - 16] = bg.g(bfArray[s2].b);
                }
                if (bfArray[s2].a < 23 || bfArray[s2].a > 26) continue;
                ++n8;
            }
            if (n8 == 0) {
                cx.g.Q = bfArray;
            } else {
                cx.g.Q = new bf[by6 - n8];
                n8 = 0;
                for (s2 = 0; s2 < bfArray.length; ++s2) {
                    if (bfArray[s2].a >= 23 && bfArray[s2].a <= 26) continue;
                    cx.g.Q[n8] = new bf(bfArray[s2].a, bfArray[s2].b);
                    ++n8;
                }
            }
            cx.g.bM = gl2.b().readShort();
            cx.g.bN = gl2.b().readShort();
            cl.w = gl2.b().readShort();
            cl.x = gl2.b().readShort();
            for (s2 = 0; s2 < cl.y[0].length; ++s2) {
                cl.y[0][s2] = gl2.b().readShort();
            }
            for (s2 = 0; s2 < cl.y[0].length; ++s2) {
                cl.y[1][s2] = gl2.b().readShort();
            }
            cl.N = new int[cl.f];
            for (s2 = 0; s2 < cl.f; ++s2) {
                cl.N[s2] = gl2.b().readByte();
            }
            for (s2 = 0; s2 < cl.f; ++s2) {
                cl.O[s2] = gl2.b().readByte();
            }
            for (s2 = 0; s2 < cl.f; ++s2) {
                n3 = -1;
                boolean bl2 = true;
                if (cl.N[s2] > 0) {
                    if (s2 < 9) {
                        for (n2 = 0; n2 < 3; ++n2) {
                            fw fw2 = cl.z[cl.d][n2];
                            if (fw2 == null) continue;
                            if (n3 == -1) {
                                if (fw2.c != fw.e) continue;
                                n3 = n2;
                                bl2 = false;
                                continue;
                            }
                            if (fw2.c != fw.f || fw2.a != s2) continue;
                            n3 = -1;
                            break;
                        }
                    }
                } else {
                    bl2 = false;
                }
                if (n3 != -1) {
                    cl.z[cl.d][n3].a(s2, fw.f, (byte)0);
                }
                if (bl2) break;
            }
            cx.g.cR = gl2.b().readByte();
            cx.g.cW = gl2.b().readShort();
            cl.A = gl2.b().readByte();
            el.bQ = (byte)(cl.A / 42);
            s2 = gl2.b().readShort();
            if (s2 >= 0) {
                n3 = gl2.b().readInt();
                cx.g.dm = new bb(n3, s2, gl2.b().readUTF(), gl2.b().readByte());
            }
            cx.ah = gl2.b().readUTF();
            cx.ai = gl2.b().readLong();
            gb.c();
            cx.g.cQ = 0;
            cx.g.cX = string.toLowerCase();
            cx.g.cP = s3;
            cx.g.bD = n4;
            if (cx.g.bD > 0 && cx.g.db == 4) {
                cx.g.ad();
                cx.g.fa = 0;
                cx.g.db = 0;
                cx.g.dD.b();
                gq.a().a((short)cx.g.bg, (short)cx.g.bh);
            }
            cx.g.bE = n5;
            cx.g.bH = n5 / 10;
            cx.g.bF = n6;
            cx.g.bG = n7;
            cx.g.bK = by3;
            cx.g.fa = 0;
            if (!cl.k) {
                cw.p.b();
                cw.q.b();
                if (!cx.k.equals(cx.g)) {
                    cx.a(cx.g);
                }
                cx.g.c();
                cl.k = true;
                dx.i.b();
                eq.i.a(fq.dg, "", fq.eI, (byte)1, false);
                cl.Z = new short[0];
                bl.a();
                gq.a().i((byte)59);
                dg.t = 0;
                cx.l.b();
                cx.m.b();
                cx.t.at = null;
                cx.t.au = null;
                cx.t.av = null;
                cl.D = 0;
                if (cx.g.bM == 1) {
                    cl.p = (byte)-1;
                }
                gq.a().a((byte)1, (byte)4, (byte[])null);
                gq.a().a((byte)1, (byte)3, (byte[])null);
                TemMidlet.submitPurchase();
            }
            dw.aC = 0;
            n3 = gl2.b().readByte();
            short[] sArray = new short[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                sArray[n2] = -1;
                sArray[n2] = gl2.b().readShort();
            }
            cx.g.eh = sArray;
            eq.S = gl2.b().readByte();
            n2 = -1;
            try {
                n2 = gl2.b().readShort();
            }
            catch (Exception exception) {
                n2 = -1;
                exception.printStackTrace();
            }
            cx.g.aT = (short)n2;
            try {
                byte by7 = gl2.b().readByte();
                cx.g.eW = by7 == 1;
            }
            catch (Exception exception) {
                // empty catch block
            }
            int n9 = -1;
            try {
                n9 = gl2.b().readShort();
            }
            catch (Exception exception) {
                n9 = -1;
            }
            cx.g.aU = (short)n9;
            int n10 = -1;
            try {
                n10 = gl2.b().readShort();
            }
            catch (Exception exception) {
                n10 = -1;
            }
            cx.g.aV = (short)n10;
            int n11 = -1;
            try {
                n11 = gl2.b().readShort();
            }
            catch (Exception exception) {
                n11 = -1;
            }
            cx.g.aW = (short)n11;
            int n12 = -1;
            try {
                n12 = gl2.b().readShort();
            }
            catch (Exception exception) {
                n12 = -1;
            }
            cx.g.aX = (short)n12;
            int n13 = -1;
            try {
                n13 = gl2.b().readShort();
            }
            catch (Exception exception) {
                n12 = -1;
            }
            cx.g.aY = (short)n13;
            int n14 = -1;
            try {
                n14 = gl2.b().readShort();
            }
            catch (Exception exception) {
                n14 = -1;
            }
            cx.g.aZ = (short)n14;
            int n15 = -1;
            try {
                n15 = gl2.b().readShort();
            }
            catch (Exception exception) {
                // empty catch block
            }
            cx.g.ba = (short)n15;
            int n16 = -1;
            try {
                n16 = gl2.b().readShort();
            }
            catch (Exception exception) {
                // empty catch block
            }
            cx.g.bb = (short)n16;
            int n17 = -1;
            try {
                n17 = gl2.b().readShort();
            }
            catch (Exception exception) {
                // empty catch block
            }
            cx.g.bc = (short)n17;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public void c(gl gl2) {
        try {
            while (gl2.b().available() > 0) {
                cd cd2;
                bi bi2;
                byte by2 = gl2.b().readByte();
                short s2 = gl2.b().readShort();
                short s3 = gl2.b().readShort();
                short s4 = gl2.b().readShort();
                short s5 = gl2.b().readShort();
                byte by3 = gl2.b().readByte();
                if (!db.d) continue;
                if (by3 != 127) {
                    bi2 = bi.a(s3, by2);
                    if (bi2 == null) {
                        if (by2 == 1) {
                            bh.a(s3, (int)s4, (int)s5, (int)s2);
                            gq.a().c(s3);
                            continue;
                        }
                        if (by2 == 0) {
                            cd2 = new cd(s3, by2, "", s4, s5);
                            cd2.dc = ez.g(4);
                            cd2.a((byte[])null);
                            cx.a(cd2);
                            gq.a().a(s3);
                            cd2.cm = eq.au;
                            continue;
                        }
                        if (by2 != 2) continue;
                        cd2 = new cd(s3, by2, "", s4, s5);
                        cd2.cL = true;
                        cx.a(cd2);
                        gq.a().b(s3);
                        continue;
                    }
                    if (bi2.dg) {
                        return;
                    }
                    if (bi2 == cx.g) {
                        if (ez.f(cx.g.bg - s4) > 24 || ez.f(cx.g.bh - s5) > 24) {
                            cl.m = true;
                            cl.n = false;
                            cx.g.bn = cx.g.bg;
                            cx.g.bo = cx.g.bh;
                            cx.g.cG = s4;
                            cx.g.cH = s5;
                            try {
                                cx.g.dl = eq.e.a(s4 / gd.C, s5 / gd.C, cx.g.bg / gd.C, cx.g.bh / gd.C, 20);
                            }
                            catch (Exception exception) {
                                bi2.bg = s4;
                                bi2.bh = s5;
                                cx.g.dl = null;
                                cl.m = false;
                                cl.n = true;
                            }
                        }
                        if (cx.g.dl != null && cx.g.dl.length < 20) continue;
                        bi2.bg = s4;
                        bi2.bh = s5;
                        cx.g.dl = null;
                        cl.m = false;
                        cl.n = true;
                        continue;
                    }
                    if (bi2.cQ == 1) {
                        bi2.bn = s4;
                        bi2.bo = s5;
                        bi2.ef = true;
                        if (by3 == 126) {
                            if (bi2.et != 1) {
                                cx.a(54, bi2.bg, bi2.bh - 20);
                            }
                            bi2.bg = bi2.bn;
                            bi2.bh = bi2.bo;
                            bi2.ef = false;
                            bi2.et = (byte)-1;
                            continue;
                        }
                        if (by3 != 125) continue;
                        bi2.et = 0;
                        continue;
                    }
                    if (bi2.db == 2 || bi2.db == 4 || bi2.cV != -1) continue;
                    bi2.bn = s4;
                    bi2.bo = s5;
                    bi2.bO = 0;
                    if (cl.S == null) continue;
                    cl.S.a(bi2.cX, s4, s5, bi2.bD, bi2.bE);
                    continue;
                }
                if (by3 != 127) continue;
                bi2 = bi.a(s3, by2);
                if (bi2 != null) {
                    if (bi2.dg) {
                        return;
                    }
                    bi2.fh = true;
                    bi2.fi = s4;
                    bi2.fj = s5;
                    continue;
                }
                if (by2 != 0) continue;
                cd2 = new cd(s3, by2, "", s4, s5);
                cd2.dc = ez.g(4);
                cd2.a((byte[])null);
                cx.a(cd2);
                gq.a().a(s3);
                cd2.cm = eq.au;
                bi2.fh = true;
                bi2.fi = s4;
                bi2.fj = s5;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void d(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            String string = gl2.b().readUTF();
            int n2 = gl2.b().readInt();
            int n3 = gl2.b().readInt();
            short s3 = gl2.b().readShort();
            short s4 = gl2.b().readShort();
            short s5 = gl2.b().readShort();
            byte by2 = gl2.b().readByte();
            byte by3 = gl2.b().readByte();
            String string2 = gl2.b().readUTF();
            short s6 = gl2.b().readShort();
            bi bi2 = bi.a(s2, (byte)2);
            if (bi2 == null || bi2.dg) {
                s.a("New npc is null");
                return;
            }
            bi2.cX = string;
            bi2.bg = s4;
            bi2.bh = s5;
            bi2.bn = s4;
            bi2.bo = s5;
            bi2.bM = s3;
            bi2.bE = n2;
            bi2.bD = n3;
            bi2.bH = n2 / 10;
            bi2.dq = s6;
            bi2.cQ = (byte)2;
            if (s6 == -1) {
                int n4;
                short s7;
                short s8;
                byte by4 = gl2.b().readByte();
                byte by5 = gl2.b().readByte();
                byte by6 = gl2.b().readByte();
                bi2.a((int)by4, (int)by5, (int)by6);
                byte[] byArray = new byte[12];
                for (s8 = 0; s8 < byArray.length; ++s8) {
                    byArray[s8] = -1;
                }
                s8 = gl2.b().readByte();
                for (s7 = 0; s7 < s8; ++s7) {
                    byte by7;
                    n4 = gl2.b().readByte();
                    byArray[n4] = by7 = gl2.b().readByte();
                }
                bi2.a(byArray);
                s7 = gl2.b().readShort();
                if (s7 != -1) {
                    n4 = gl2.b().readInt();
                    String string3 = gl2.b().readUTF();
                    byte by8 = gl2.b().readByte();
                    bi2.dm = new bb(n4, s7, string3, by8);
                } else {
                    bi2.dm = null;
                }
            } else {
                byte by9 = gl2.b().readByte();
                short s9 = gl2.b().readShort();
                bi2.ed = by9;
                bi2.dr = s9;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void e(gl gl2) {
        try {
            boolean bl2;
            int n2;
            int n3;
            int n4;
            int n5;
            short s2 = gl2.b().readShort();
            String string = gl2.b().readUTF();
            string = string.toLowerCase();
            short s3 = gl2.b().readShort();
            short s4 = gl2.b().readShort();
            byte by3 = gl2.b().readByte();
            byte by4 = gl2.b().readByte();
            byte by5 = gl2.b().readByte();
            byte by6 = gl2.b().readByte();
            byte by7 = gl2.b().readByte();
            short s5 = gl2.b().readShort();
            int n6 = gl2.b().readInt();
            int n7 = gl2.b().readInt();
            byte by8 = gl2.b().readByte();
            short s6 = gl2.b().readShort();
            bi bi2 = bi.a(s2, (byte)0);
            if (bi2 == null || bi2.dg) {
                return;
            }
            if (by4 == -126 && string.endsWith(",")) {
                bi2.dk = true;
                string = string.substring(0, string.length() - 1);
            }
            bi2.cX = string;
            bi2.bn = s3;
            bi2.bo = s4;
            bi2.bK = by3;
            bi2.fa = 0;
            bi2.bM = s5;
            bi2.bE = n7;
            bi2.bD = n6;
            bi2.cR = by8;
            bi2.bH = n7 / 10;
            bi2.cW = s6;
            bi2.es = by4;
            if (bi2.ak()) {
                bi2.cY = bi2.cX;
                bi2.cZ = fq.cf;
                gg.a(new by(bi2.es, s3, s4));
            }
            if (by4 == -126) {
                bi2.cU = 1;
            }
            bi2.a((int)by5, (int)by6, (int)by7);
            if (cl.S != null) {
                cl.S.a(bi2);
            }
            if (bi2.bD <= 0) {
                bi2.bD = 0;
                bi2.bF = 0;
                bi2.ad();
                bi2.db = 4;
                bi2.be = eq.au;
            }
            byte[] byArray = new byte[12];
            short[][] sArrayArray = new short[12][];
            for (n5 = 0; n5 < sArrayArray.length; ++n5) {
                sArrayArray[n5] = new short[3];
            }
            for (n5 = 0; n5 < sArrayArray.length; ++n5) {
                for (n4 = 0; n4 < sArrayArray[n5].length; ++n4) {
                    sArrayArray[n5][n4] = -1;
                }
            }
            for (n5 = 0; n5 < byArray.length; ++n5) {
                byArray[n5] = -1;
            }
            n5 = gl2.b().readByte();
            bi2.ay();
            for (n4 = 0; n4 < n5; ++n4) {
                int bi3;
                n3 = gl2.b().readByte();
                byArray[n3] = n2 = gl2.b().readByte();
                int by2 = gl2.b().readByte();
                for (bi3 = 0; bi3 < by2; ++bi3) {
                    sArrayArray[n3][bi3] = gl2.b().readShort();
                }
                bi3 = gl2.b().readShort();
                if (bi3 == -1) continue;
                if (n3 == 0) {
                    bi2.g(1, bi3);
                    continue;
                }
                if (n3 == 2) {
                    bi2.g(0, bi3);
                    continue;
                }
                if (n3 != 1) continue;
                bi2.g(2, bi3);
            }
            bi2.a(byArray);
            bi2.a(sArrayArray);
            n4 = gl2.b().readShort();
            if (n4 >= 0) {
                n3 = gl2.b().readInt();
                bi2.dm = new bb(n3, (short)n4, gl2.b().readUTF(), gl2.b().readByte());
            } else {
                bi2.dm = null;
            }
            n3 = gl2.b().readByte();
            if (n3 >= 0) {
                cg bl22;
                n2 = gl2.b().readByte();
                byte sArray = gl2.b().readByte();
                bi bi3 = cx.b(bi2);
                if (bi3 != null) {
                    cx.k.d(bi3);
                }
                if ((bl22 = cg.a(bi2, (short)n3, sArray, (byte)n2)) != null) {
                    cx.a(bl22);
                }
            }
            n2 = gl2.b().readByte();
            short[] sArray = new short[n2];
            for (int exception = 0; exception < n2; ++exception) {
                sArray[exception] = -1;
                sArray[exception] = gl2.b().readShort();
            }
            bi2.eh = sArray;
            try {
                bi2.bP = gl2.b().readShort();
            }
            catch (Exception by9) {
                // empty catch block
            }
            byte by2 = gl2.b().readByte();
            bi2.ca = bl2 = gl2.b().readBoolean();
            bi2.fn = by2;
            byte by9 = gl2.b().readByte();
            byte by10 = gl2.b().readByte();
            bi2.ex = by9;
            bi2.ey = by10;
            int n8 = -1;
            try {
                n8 = gl2.b().readShort();
            }
            catch (Exception by12) {
                n8 = -1;
            }
            bi2.aT = (short)n8;
            try {
                byte exception = gl2.b().readByte();
                bi2.eW = exception == 1;
            }
            catch (Exception n10) {
                // empty catch block
            }
            int n9 = -1;
            try {
                n9 = gl2.b().readShort();
            }
            catch (Exception n11) {
                n9 = -1;
            }
            bi2.aU = (short)n9;
            int n10 = -1;
            try {
                n10 = gl2.b().readShort();
            }
            catch (Exception n12) {
                n10 = -1;
            }
            bi2.aV = (short)n10;
            int n11 = -1;
            try {
                n11 = gl2.b().readShort();
            }
            catch (Exception n13) {
                n11 = -1;
            }
            bi2.aW = (short)n11;
            int n12 = -1;
            try {
                n12 = gl2.b().readShort();
            }
            catch (Exception n14) {
                n12 = -1;
            }
            bi2.aX = (short)n12;
            int n13 = -1;
            try {
                n13 = gl2.b().readShort();
            }
            catch (Exception n15) {
                n13 = -1;
            }
            bi2.aY = (short)n13;
            int n14 = -1;
            try {
                n14 = gl2.b().readShort();
            }
            catch (Exception n16) {
                n14 = -1;
            }
            bi2.aZ = (short)n14;
            int n15 = -1;
            try {
                n15 = gl2.b().readShort();
            }
            catch (Exception n17) {
                // empty catch block
            }
            bi2.ba = (short)n15;
            int n16 = -1;
            try {
                n16 = gl2.b().readShort();
            }
            catch (Exception n18) {
                // empty catch block
            }
            bi2.bb = (short)n16;
            int n17 = -1;
            try {
                n17 = gl2.b().readShort();
            }
            catch (Exception exception) {
                // empty catch block
            }
            bi2.bc = (short)n17;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void f(gl gl2) {
        try {
            String string;
            int n2;
            short s2;
            short s3 = gl2.b().readShort();
            int n3 = gl2.b().readUnsignedByte();
            short s4 = gl2.b().readShort();
            short s5 = gl2.b().readShort();
            int n4 = gl2.b().readInt();
            int n5 = gl2.b().readInt();
            byte by2 = gl2.b().readByte();
            int n6 = gl2.b().readInt();
            bh bh2 = (bh)bi.a(s3, (byte)1);
            if (bh2 == null || bh2.dg) {
                return;
            }
            bh2.bM = (short)n3;
            bh2.bn = s4;
            bh2.bo = s5;
            bh2.bD = n4;
            bh2.bE = n5;
            bh2.du = true;
            bh2.a(n3);
            bh2.ec = n6;
            if (n6 == -2) {
                bh2.cT = 1;
            }
            if (n6 == -3) {
                String string2 = gl2.b().readUTF();
                bh2.cT = (byte)2;
                bi.dO.b();
                bi.dP = "";
                cx.i = bh2;
                eq.c(fq.et);
            }
            if (n6 == -4) {
                bh2.cT = (byte)3;
                bh2.F = gl2.b().readShort();
                bh2.G = gl2.b().readShort();
            }
            if (n6 == -5) {
                bh2.cT = (byte)4;
                bh2.F = gl2.b().readShort();
                bh2.G = gl2.b().readShort();
            }
            if ((s2 = gl2.b().readShort()) >= 0) {
                n2 = gl2.b().readInt();
                bh2.dm = new bb(n2, s2, gl2.b().readUTF(), gl2.b().readByte());
            } else {
                bh2.dm = null;
            }
            bh2.dN = new ga(by2);
            if (bh2.bD <= 0) {
                bh2.bD = 0;
                bh2.bF = 0;
                if (bh2.db != 4) {
                    bi.a(bh2, cx.g.cP, ez.g(3));
                }
            }
            if (bh2.dG == 7) {
                gg.a(bh2.cP, (byte)1);
                bh2.cX = gl2.b().readUTF();
            }
            n2 = gl2.b().readByte();
            byte by3 = gl2.b().readByte();
            byte by4 = gl2.b().readByte();
            bh2.eg = n2 == 1;
            bh2.bq = by3;
            bh2.dc = by4;
            bh2.aa = string = gl2.b().readUTF();
            if (!string.equals("") || bh2.az()) {
                bh2.d(by3);
            }
            long l2 = gl2.b().readLong();
            bh2.cO = gl2.b().readByte();
            bh2.a(l2);
            aa.a(bh2);
        }
        catch (Exception exception) {
            s.b("loi cho nay ne monsterinfo " + exception.toString());
            exception.printStackTrace();
        }
    }

    public void g(gl gl2) {
        try {
            bi bi2;
            short s2 = gl2.b().readShort();
            if (s2 == cx.g.cP) {
                return;
            }
            bi bi3 = bi.a(s2, (byte)0);
            if (bi3 != null && !bi3.dg) {
                bi2 = (cg)bi.a(bi3.cP, (byte)9);
                if (bi2 != null) {
                    cx.a(35, bi2.bg, bi2.bh - 20);
                    bi2.dj = true;
                }
                cx.a(35, bi3.bg, bi3.bh - 20);
                bi3.dj = true;
            }
            if ((bi2 = bi.a(s2, (byte)1)) != null && !bi2.dg) {
                cx.a(35, bi2.bg, bi2.bh - 20);
                bi2.dj = true;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void h(gl gl2) {
        block24: {
            boolean bl2 = false;
            try {
                short s2;
                eq.e.av = 0;
                eq.e.ay = false;
                cx.t.a = (short)-1;
                cx.t.b = (short)-1;
                db.d = false;
                if (cl.p > -1) {
                    cl.aK();
                }
                if (eq.b != eq.f) {
                    eq.f.a();
                }
                cx.r();
                cx.t();
                eq.u.m = gl2.b().readShort();
                eq.g.a(eq.u.m);
                cx.t.a(eq.u.m, s.a(), 30);
                cx.g.bg = gl2.b().readShort() * 24;
                cx.g.bh = gl2.b().readShort() * 24;
                cx.g.cD = cx.g.bg;
                cx.g.cE = cx.g.bh;
                cx.g.m();
                cx.g.dl = null;
                cx.g.ad();
                if (cx.h != null) {
                    cx.h.bg = cx.g.bg;
                    cx.h.bh = cx.g.bh;
                    cx.h.aG();
                }
                eq.u.n = gl2.b().readShort();
                eq.u.B = gl2.b().readUTF();
                short s3 = gl2.b().readShort();
                byte[] byArray = null;
                if (s3 > 0) {
                    byArray = new byte[s3];
                    gl2.b().read(byArray);
                }
                eq.u.b(byArray);
                byte by2 = gl2.b().readByte();
                if (by2 >= 0) {
                    s2 = gl2.b().readShort();
                    eq.G = new ex();
                    eq.G.a(by2, s2);
                } else {
                    eq.G = null;
                }
                s2 = gl2.b().readShort();
                eq.f.g = null;
                if (s2 > 0) {
                    eq.f.g = new byte[s2];
                    gl2.b().read(eq.f.g);
                    eq.u.c(eq.f.g);
                }
                cx.g.ev = false;
                if (eq.u.m == 19) {
                    cx.t.bj = new x(50, 1080, 96, 0, 0, 1, 0);
                } else if (eq.u.m == 67) {
                    cx.t.bj = new x(50, 360, 672, 0, 0, 1, 0);
                }
                bl2 = true;
                gd.j.b();
                int n2 = gl2.b().readByte();
                for (int i2 = 0; i2 < n2; ++i2) {
                    fn fn2 = new fn();
                    fn2.c = gl2.b().readShort();
                    fn2.d = gl2.b().readShort();
                    fn2.v = gl2.b().readUTF();
                    int n3 = 100;
                    if (fn2.c < n3) {
                        fn2.o = 0;
                        fn2.m = fn2.c - 8;
                        fn2.n = fn2.d - 18;
                        fn2.p = 0;
                        fn2.k = -1;
                    } else if (fn2.c > eq.u.o * gd.C - n3) {
                        fn2.o = 1;
                        fn2.p = 1;
                        fn2.m = fn2.c + 8;
                        fn2.n = fn2.d - 18;
                        fn2.k = 1;
                    } else if (fn2.d < eq.u.o * gd.C / 2) {
                        fn2.d -= 10;
                        fn2.o = 2;
                        fn2.p = 2;
                        fn2.m = fn2.c;
                        fn2.n = fn2.d + 10;
                        fn2.l = -1;
                    } else {
                        fn2.o = 3;
                        fn2.p = 2;
                        fn2.m = fn2.c;
                        fn2.n = fn2.d - 20;
                        fn2.l = 1;
                    }
                    gd.j.a(fn2);
                }
                try {
                    eq.v.a();
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                }
                byte by3 = gl2.b().readByte();
                gd.L = gl2.b().readByte();
                eq.l();
                eq.o();
                eq.f.b = false;
                if (by3 == 1) {
                    eq.f.b = true;
                }
                cx.al = (gd.N = gl2.b().readByte()) == 3;
                db.d = true;
                eq.R = 0L;
                eq.V = 0L;
                try {
                    cx.ar = gl2.b().readBoolean();
                    cx.aq = gl2.b().readBoolean();
                }
                catch (Exception exception) {
                    cx.aq = false;
                    cx.ar = false;
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
                if (!bl2) break block24;
                db.d = true;
            }
        }
    }

    public void i(gl gl2) {
        try {
            this.a(gl2, (byte)0, (byte)1);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void j(gl gl2) {
        block30: {
            bi bi2 = null;
            try {
                byte by2;
                byte by3;
                short s2;
                short s4;
                short s5;
                byte by6;
                int n2;
                int n3;
                int n4;
                short s6 = gl2.b().readShort();
                bi2 = bi.a(s6, (byte)0);
                if (bi2 == null || bi2.dg) {
                    return;
                }
                int n5 = gl2.b().readByte();
                byte[] byArray = new byte[n5];
                for (n4 = 0; n4 < byArray.length; ++n4) {
                    byArray[n4] = -1;
                }
                if (bi2 == cx.g) {
                    aw.ah.a();
                    if (cx.h != null) {
                        cx.k.d(cx.h);
                    }
                    for (n4 = 0; n4 < bi2.fy.length; ++n4) {
                        bi2.fy[n4] = -1;
                    }
                }
                n4 = 0;
                bi2.ay();
                for (n3 = 0; n3 < n5; ++n3) {
                    n2 = gl2.b().readByte();
                    if (n2 > -1) {
                        int n6;
                        byte by4;
                        String string = gl2.b().readUTF();
                        by6 = gl2.b().readByte();
                        byte by7 = gl2.b().readByte();
                        s5 = gl2.b().readShort();
                        s4 = gl2.b().readByte();
                        byte by5 = gl2.b().readByte();
                        s2 = gl2.b().readShort();
                        by3 = gl2.b().readByte();
                        byArray[n3] = s4;
                        by2 = gl2.b().readByte();
                        bf[] by10 = new bf[by2];
                        for (by4 = 0; by4 < by2; ++by4) {
                            n6 = gl2.b().readUnsignedByte();
                            int bf3 = gl2.b().readInt();
                            by10[by4] = new bf(n6, bf3);
                            if (n2 != 8 || n6 != 67) continue;
                            n4 = 1;
                        }
                        by4 = gl2.b().readByte();
                        bg bg2 = bg.a(n2, string, s5, by5, by3, by6, 3, by10, by7, false, (short)-1, 0L, s2, (byte)0, (byte)0, 0, (byte)0, by4);
                        if (bi2 == cx.g) {
                            aw.ah.a("" + n2, bg2);
                            if (bg2.M.a() > 0) {
                                for (n6 = 0; n6 < bg2.M.a(); ++n6) {
                                    ff bf4 = (ff)bg2.M.a(n6);
                                    if (bf4.a >= 23 && bf4.a <= 27) {
                                        bi2.fy[n6] = 0;
                                        continue;
                                    }
                                    if (bf4.a >= 28 && bf4.a <= 32) {
                                        bi2.fy[n6] = 1;
                                        continue;
                                    }
                                    if (bf4.a != -1) continue;
                                    bi2.fy[n6] = -1;
                                }
                            }
                        }
                        if (by7 == 1) {
                            for (n6 = 0; n6 < by10.length; ++n6) {
                                bf s7 = by10[n6];
                                if (s7.a != 71) continue;
                                bi2.g(2, s7.b);
                            }
                        }
                        if (by7 == 0) {
                            for (n6 = 0; n6 < by10.length; ++n6) {
                                bf bf2 = by10[n6];
                                if (bf2.a != 71) continue;
                                bi2.g(1, bf2.b);
                            }
                        }
                        if (by7 != 2) continue;
                        for (n6 = 0; n6 < by10.length; ++n6) {
                            bf bf3 = by10[n6];
                            if (bf3.a != 71) continue;
                            bi2.g(0, bf3.b);
                        }
                        continue;
                    }
                    byArray[n3] = -1;
                }
                bi2.ca = n4;
                n3 = 9;
                n2 = 14;
                byte by8 = gl2.b().readByte();
                s.a("petId=" + by8);
                byte by9 = 0;
                by6 = 6;
                if (by8 > -1) {
                    int n7;
                    int n8;
                    String string = gl2.b().readUTF();
                    s5 = gl2.b().readByte();
                    s4 = gl2.b().readShort();
                    short s3 = gl2.b().readShort();
                    s2 = gl2.b().readByte();
                    by9 = by3 = gl2.b().readByte();
                    by6 = by2 = gl2.b().readByte();
                    byte by5 = gl2.b().readByte();
                    int n9 = gl2.b().readInt();
                    short s7 = gl2.b().readShort();
                    short s8 = gl2.b().readShort();
                    short s9 = gl2.b().readShort();
                    short s10 = gl2.b().readShort();
                    short s11 = gl2.b().readShort();
                    short s12 = gl2.b().readShort();
                    short s13 = gl2.b().readShort();
                    int n10 = gl2.b().readByte();
                    bf[] bfArray = new bf[n10];
                    for (int i2 = 0; i2 < n10; ++i2) {
                        n8 = gl2.b().readUnsignedByte();
                        n7 = gl2.b().readInt();
                        int n11 = gl2.b().readInt();
                        bfArray[i2] = new bf(n8, n7, n11);
                    }
                    ci ci2 = new ci(by8, string, s2, by5, s5, n3, bfArray, n2, s4, s2, by2, by3);
                    ci2.a(n9, s7, s9, s10, s11, s12, s8, s13, s3);
                    n8 = gl2.b().readByte();
                    if (n8 == 1) {
                        n7 = gl2.b().readInt();
                        String string2 = gl2.b().readUTF();
                        ci2.a(n7, Long.parseLong(string2));
                    }
                    if (bi2 == cx.g) {
                        aw.ah.a("" + by8, ci2);
                    }
                    byArray[5] = s2;
                    if (eq.y != null && eq.y.z == 14 && dy.aM == 1) {
                        dy.aL = ci2;
                    }
                }
                bi2.b(byArray);
                if (bi2.equals(cx.g)) {
                    cg cg2 = null;
                    if (cx.g.cu != -1) {
                        cg2 = cg.a(cx.g, (short)cx.g.cu, by6, by9);
                    }
                    if ((cx.h = cg2) != null) {
                        cx.a(cx.h);
                    }
                }
                byte by11 = gl2.b().readByte();
                short[] sArray = new short[by11];
                for (s4 = 0; s4 < by11; ++s4) {
                    sArray[s4] = -1;
                    sArray[s4] = gl2.b().readShort();
                }
                bi2.eh = sArray;
            }
            catch (Exception exception) {
                s.b("loi char wearing");
                s.c(">>>>>>>>>>>> wearing ");
                if (cx.g == null) {
                    return;
                }
                if (bi2 == cx.g) break block30;
                bi2.dg = true;
            }
        }
    }

    public void k(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            short s3 = gl2.b().readShort();
            bi bi2 = bi.a(s3, (byte)1);
            if (cx.s.c_(1, 2) && s2 == cx.g.cP) {
                ++cx.s.b;
                cx.s.e();
                cl.p = (byte)-1;
            }
            if (bi2 == null || bi2.dg) {
                return;
            }
            if (bi2.bD != 0) {
                bi2.bD = 0;
            }
            bi2.dZ = 100;
            if (bi2.db == 4 || bi2.dH) {
                if (bi2.cT != 0) {
                    bi2.dg = true;
                    if (bi2.cT == 2) {
                        bi.dC = null;
                    }
                }
                bi2.be = eq.au;
            } else {
                bi2.bD = 0;
                if (bi2.cT != 0) {
                    bi2.dg = true;
                    if (bi2.cT == 2) {
                        bi.dC = null;
                    }
                } else {
                    bi.a((bh)bi2, s2, ez.g(3));
                }
                if (s2 == cx.g.cP && bi2.ec >= 0) {
                    bk.a(s3);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void l(gl gl2) {
        try {
            int n2;
            int n3;
            s.a("--- Pet Attack Message --- ");
            byte by2 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            byte by3 = gl2.b().readByte();
            int n4 = gl2.b().readByte();
            t t2 = new t("ReadMessenge vecObjectBeAttacked");
            for (int i2 = 0; i2 < n4; ++i2) {
                short s3 = gl2.b().readShort();
                n3 = gl2.b().readInt();
                n2 = gl2.b().readInt();
                ga ga2 = new ga(14);
                cc cc2 = new cc(s3, by3, ga2);
                cc2.a(n3, n2);
                bi bi2 = bi.a(s3, by3);
                if (bi2 == null || bi2.dg) continue;
                t2.a(cc2);
            }
            cg cg2 = (cg)bi.a(s2, (byte)9);
            bi bi3 = bi.a(s2, (byte)0);
            n3 = gl2.b().readInt();
            n2 = gl2.b().readInt();
            if (bi3 != null) {
                bi3.bD = n3;
                bi3.bF = n2;
            }
            if (cg2 != null) {
                cg2.Y = t2;
                cg2.b((byte)2);
                cg2.c(by2);
            }
        }
        catch (Exception exception) {
            s.b("loi ham pet attack " + exception.toString());
        }
    }

    public void m(gl gl2) {
        int n2 = -1;
        int n3 = -1;
        try {
            n2 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            bh bh2 = (bh)bi.a(s2, (byte)1);
            if (bh2 == null || bh2.dg) {
                return;
            }
            boolean bl2 = bh2.c_();
            if (bh2.db == 4) {
                if (bh2.ec < 0) {
                    return;
                }
                bh2.g();
            }
            bh2.ef = false;
            bh2.bj = 0;
            bh2.bk = 0;
            if (n2 == 1) {
                int n4;
                Object object;
                int n5 = gl2.b().readInt();
                byte by2 = gl2.b().readByte();
                n3 = gl2.b().readByte();
                bh2.bD = n5;
                if (n3 <= 0) {
                    return;
                }
                if (bh2.Y != null && bh2.Y.a() > 0) {
                    object = (cc)bh2.Y.a(0);
                    bh2.do = ((cc)object).a;
                    if (bh2.dN == null) {
                        bh2.dN = new ga(14);
                    }
                    if (!bl2) {
                        ((cc)object).h = bh2.dN;
                    }
                    bh2.n();
                    bh2.m();
                }
                object = new t("ReadMessenge vecBe");
                boolean bl3 = false;
                t t2 = new t("ReadMessenge allPlayerDie");
                for (n4 = 0; n4 < n3; ++n4) {
                    short s3 = gl2.b().readShort();
                    int n6 = gl2.b().readInt();
                    int n7 = gl2.b().readInt();
                    byte by3 = gl2.b().readByte();
                    ga ga2 = new ga(by3);
                    cc cc2 = new cc(s3, by2, ga2);
                    cc2.a(n6, n7);
                    int n8 = gl2.b().readByte();
                    cc2.f = new int[n8];
                    cc2.g = new int[n8];
                    for (int i2 = 0; i2 < n8; ++i2) {
                        cc2.f[i2] = gl2.b().readByte();
                        cc2.g[i2] = gl2.b().readInt();
                    }
                    bi bi2 = bi.a(s3, by2);
                    if (bi2 == null || bi2.dg) continue;
                    ((t)object).a(cc2);
                    if (bi2.bD > 0) {
                        bi2.bD = n7;
                    }
                    if (bi2.cP == cx.g.cP) {
                        int n9 = cx.g.bE;
                        int n10 = n7 / n9 * 100;
                        cx.g.a((byte)4, n10 > 20);
                    }
                    if (bi2.bD > 0) continue;
                    bl3 = true;
                    t2.a(bi2);
                }
                bh2.Y = object;
                bh2.bD = n5;
                bh2.ds = true;
                bh2.V = 3000;
                bh2.X = eq.au;
                if (bl3 || bh2.cT == 1 || bh2.cT == 2) {
                    cc cc3 = (cc)bh2.Y.a(0);
                    bh2.do = cc3.a;
                    if (bh2.dN == null) {
                        bh2.dN = new ga(14);
                    }
                    if (!bl2) {
                        cc3.h = bh2.dN;
                    }
                    bh2.n();
                    bh2.m();
                }
                for (n4 = 0; n4 < t2.a(); ++n4) {
                    bi bi3 = (bi)t2.a(n4);
                    bi3.ad();
                    bi3.db = 4;
                    bi3.be = eq.au;
                    bi3.bi = 0;
                    cx.a(11, bi3.bg, bi3.bh);
                }
            } else if (n2 == 0) {
                if (bh2.Y != null && bh2.Y.a() > 0) {
                    cc cc4 = (cc)bh2.Y.a(0);
                    bh2.do = cc4.a;
                    if (bh2.dN == null) {
                        bh2.dN = new ga(14);
                    }
                    if (!bl2) {
                        cc4.h = bh2.dN;
                    }
                    bh2.n();
                    bh2.m();
                }
                bh2.ds = false;
                bh2.dl = null;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            s.c(n2 + " istarget");
            s.c(n3 + " size");
        }
    }

    public void n(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            String string = "" + s2;
            byte[] byArray = new byte[gl2.b().available()];
            gl2.b().read(byArray);
            if (s2 == 9999) {
                bi.dC = p.a(byArray, 0, byArray.length, string);
                return;
            }
            if (ca.n(s2)) {
                gi.a.a(new cr(s2, byArray));
            }
            p p2 = p.a(byArray, 0, byArray.length, string);
            if (s2 >= 13000) {
                aw.ap.a("" + (s2 - 2000), new fi(p2));
            } else if (s2 >= 10700) {
                aw.aw.a("" + (s2 - 10700), new fi(p2));
            } else if (s2 >= 10600) {
                gd.J = p2;
                eq.v.a();
            } else if (s2 >= 10500) {
                gd.I = p2;
            } else if (s2 >= 10400) {
                gd.H = p2;
            } else if (s2 >= 10200) {
                cg.gG.a("" + (s2 - 10200), new fi(p2));
            } else if (s2 >= 10000) {
                aw.av.a("" + (s2 - 10000), new fi(p2));
            } else if (s2 >= 9500) {
                aw.au.a("" + (s2 - 9500), new fi(p2));
            } else if (s2 >= 7000) {
                aw.at.a("" + (s2 - 7000), new fi(p2));
            } else if (s2 >= 6000) {
                gb.a.a("" + (s2 - 6000), new fi(p2));
            } else if (s2 >= 5500) {
                aw.as.a("" + (s2 - 5500), new fi(p2));
            } else if (s2 >= 5000) {
                aw.ar.a("" + (s2 - 5000), new fi(p2));
            } else if (s2 >= 4000) {
                aw.aq.a("" + (s2 - 4000), new fi(p2));
            } else if (s2 >= 3000) {
                cx.q.a("" + (s2 - 3000), new fi(p2));
            } else if (s2 >= 2000) {
                aw.ap.a("" + (s2 - 2000), new fi(p2));
            } else if (s2 >= 1000) {
                bh.M.a("" + (s2 - 1000), new fi(p2));
            } else {
                cx.p.a("" + s2, new fi(p2));
            }
        }
        catch (Exception exception) {
            s.b("loi ham load img ");
            exception.printStackTrace();
        }
    }

    public void o(gl gl2) {
        this.a(gl2, aw.ai, (byte)0);
    }

    public static byte a(short s2, int n2) {
        for (int i2 = 0; i2 < aw.ai.a(); ++i2) {
            aw aw2 = (aw)aw.ai.a(i2);
            if (aw2 == null || aw2.u != 7 || aw2.V != s2 || aw2.N < n2) continue;
            return 1;
        }
        return 0;
    }

    public static String b(short s2, int n2) {
        for (int i2 = 0; i2 < aw.ai.a(); ++i2) {
            aw aw2 = (aw)aw.ai.a(i2);
            if (aw2 == null || aw2.u != 7 || aw2.V != s2) continue;
            return aw2.N + "/" + n2;
        }
        return "0/" + n2;
    }

    public void p(gl gl2) {
        try {
            int n2 = 8;
            String string = "";
            boolean bl2 = false;
            String string2 = gl2.b().readUTF();
            byte by2 = gl2.b().readByte();
            el.br = false;
            if (by2 < 0) {
                bi bi2 = bi.a(by2, (byte)2);
                if (bi2 != null && !bi2.dg) {
                    bi2.da = string2;
                }
            } else {
                int n3;
                int n4;
                short s2;
                int n5;
                eq.a(fq.aN);
                int n6 = gl2.b().readShort();
                t t2 = new t("ReadMessenge vectorInfoNPC");
                byte by4 = el.aQ;
                byte by5 = el.aQ;
                if (by2 == y) {
                    bl2 = true;
                    by5 = el.bg;
                    for (n5 = 0; n5 < n6; ++n5) {
                        byte by3;
                        byte by6;
                        short s3;
                        s2 = gl2.b().readByte();
                        if (s2 == 3) {
                            byte by7;
                            s3 = gl2.b().readShort();
                            String string3 = gl2.b().readUTF();
                            by6 = gl2.b().readByte();
                            by3 = gl2.b().readByte();
                            short l5 = gl2.b().readShort();
                            byte bg19 = gl2.b().readByte();
                            short lArray = gl2.b().readShort();
                            byte by17 = gl2.b().readByte();
                            n4 = gl2.b().readByte();
                            bf[] n12 = new bf[n4];
                            for (by7 = 0; by7 < n4; ++by7) {
                                int n9 = gl2.b().readUnsignedByte();
                                n3 = gl2.b().readInt();
                                n12[by7] = new bf(n9, n3);
                            }
                            by7 = gl2.b().readByte();
                            bg bg9 = bg.a(s3, string3, l5, bg19, by17, by6, 3, n12, by3, false, s3, 0L, lArray, (byte)0, (byte)0, 0, by7, (byte)0);
                            t2.a(bg9);
                        }
                        if (s2 == 7) {
                            s3 = gl2.b().readShort();
                            short s6 = gl2.b().readShort();
                            by6 = gl2.b().readByte();
                            by3 = gl2.b().readByte();
                            long n10 = gl2.b().readLong();
                            bg bfArray = aw.c(s3);
                            if (bfArray != null) {
                                bg stringArray = bg.b(s3, bfArray.g, bfArray.t, 7, n10, (byte)0, bfArray.h, bfArray.Y, bfArray.B, s6, by6, by3);
                                t2.a(stringArray);
                            } else {
                                bg bg10 = new bg();
                                bg10.V = s3;
                                bg10.N = s6;
                                bg10.y = by6;
                                bg10.z = by3;
                                bg10.q = n10;
                                bg10.Z = 0;
                                bg10.u = 7;
                                aw.d(s3);
                                t2.a(bg10);
                            }
                        }
                        if (s2 != 4) continue;
                        s3 = gl2.b().readShort();
                        short s7 = gl2.b().readShort();
                        long l3 = gl2.b().readLong();
                        fl by19 = fl.b(s3);
                        if (by19 == null) continue;
                        bg bg2 = new bg(by19.a, by19.b, by19.c, by19.p, s7, 4, l3, by19.o, 0, 0, 0);
                        t2.a(bg2);
                    }
                    el.bO = n5 = gl2.b().readShort();
                } else if (by2 == u) {
                    by5 = el.bc;
                    for (n5 = 0; n5 < n6; ++n5) {
                        byte by8;
                        s2 = gl2.b().readShort();
                        String string4 = gl2.b().readUTF();
                        byte by11 = gl2.b().readByte();
                        byte by12 = gl2.b().readByte();
                        short s3 = gl2.b().readShort();
                        long n18 = gl2.b().readLong();
                        short bg20 = gl2.b().readShort();
                        byte i3 = gl2.b().readByte();
                        n4 = gl2.b().readByte();
                        bf[] bfArray = new bf[n4];
                        for (by8 = 0; by8 < n4; ++by8) {
                            int n7 = gl2.b().readUnsignedByte();
                            n3 = gl2.b().readInt();
                            bfArray[by8] = new bf(n7, n3);
                        }
                        by8 = gl2.b().readByte();
                        bg i2 = bg.a(s2, string4, s3, (byte)0, i3, by11, 3, bfArray, by12, false, s2, n18, bg20, (byte)0, (byte)0, 0, by8, (byte)0);
                        t2.a(i2);
                    }
                } else if (by2 == h) {
                    for (n5 = 0; n5 < n6; ++n5) {
                        s2 = gl2.b().readShort();
                        fl fl3 = fl.b(s2);
                        if (fl3 == null) continue;
                        bg bg8 = new bg(fl3.a, fl3.b, fl3.c, fl3.p, 1, 4, fl3.n, fl3.o, fl3.m, 0, 0);
                        t2.a(bg8);
                    }
                } else if (by2 == i || by2 == r || by2 == g) {
                    if (by2 == r) {
                        by5 = el.aY;
                    }
                    for (n5 = 0; n5 < n6; ++n5) {
                        byte by9;
                        s2 = gl2.b().readShort();
                        String string5 = gl2.b().readUTF();
                        byte by15 = gl2.b().readByte();
                        byte by16 = gl2.b().readByte();
                        short aw2 = gl2.b().readShort();
                        long l2 = gl2.b().readLong();
                        short s4 = gl2.b().readShort();
                        byte by10 = gl2.b().readByte();
                        n4 = gl2.b().readByte();
                        bf[] bfArray = new bf[n4];
                        for (by9 = 0; by9 < n4; ++by9) {
                            int n8 = gl2.b().readUnsignedByte();
                            n3 = gl2.b().readInt();
                            bfArray[by9] = new bf(n8, n3);
                        }
                        by9 = gl2.b().readByte();
                        bg bg3 = bg.a(s2, string5, aw2, (byte)0, by10, by15, 3, bfArray, by16, false, s2, l2, s4, (byte)0, (byte)0, 0, by9, (byte)0);
                        if (by2 == g) {
                            bg3.ad = gl2.b().readUTF();
                        }
                        t2.a(bg3);
                    }
                    if (by2 == g) {
                        string = gl2.b().readUTF();
                    }
                } else if (by2 == C) {
                    by5 = el.bk;
                    for (n5 = 0; n5 < n6; ++n5) {
                        s2 = gl2.b().readShort();
                        String string6 = gl2.b().readUTF();
                        byte by18 = gl2.b().readByte();
                        short s10 = gl2.b().readShort();
                        byte aw3 = gl2.b().readByte();
                        int n9 = gl2.b().readUnsignedByte();
                        byte[] byArray = new byte[n9];
                        long[] lArray = new long[n9];
                        String[] stringArray = new String[n9];
                        for (n4 = 0; n4 < n9; ++n4) {
                            byArray[n4] = gl2.b().readByte();
                            lArray[n4] = gl2.b().readLong();
                            stringArray[n4] = gl2.b().readUTF();
                        }
                        n4 = gl2.b().readUnsignedByte();
                        String[] stringArray2 = new String[n4];
                        byte[] byArray2 = new byte[n4];
                        for (int i2 = 0; i2 < n4; ++i2) {
                            stringArray2[i2] = gl2.b().readUTF();
                            byArray2[i2] = gl2.b().readByte();
                        }
                        t2.a(bg.a(s2, string6, by18, s10, aw3, byArray, lArray, stringArray, stringArray2, byArray2));
                    }
                    if (el.a(string2, t2)) {
                        eq.l();
                        return;
                    }
                } else if (by2 == j) {
                    by5 = el.aR;
                    for (n5 = 0; n5 < n6; ++n5) {
                        s2 = gl2.b().readShort();
                        String string7 = gl2.b().readUTF();
                        short s11 = gl2.b().readShort();
                        long l6 = gl2.b().readLong();
                        byte by11 = gl2.b().readByte();
                        int n10 = gl2.b().readByte();
                        bf[] bfArray = new bf[n10];
                        for (int i3 = 0; i3 < n10; ++i3) {
                            n4 = gl2.b().readUnsignedByte();
                            int n11 = gl2.b().readInt();
                            bfArray[i3] = new bf(n4, n11);
                        }
                        bg bg4 = bg.a(s2, string7, s11, (byte)0, 6, bfArray, false, s2, l6, by11, (byte)0, (byte)0);
                        t2.a(bg4);
                    }
                } else if (by2 == k) {
                    by4 = el.aS;
                    n2 = 9;
                    if (aw.aj.a() == 0) {
                        gq.a().a((byte)-1, (short)0, (byte)0, (short)0);
                    }
                    t2 = aw.aj;
                } else if (by2 == s) {
                    by4 = el.aZ;
                    n2 = 13;
                    by5 = el.aZ;
                } else if (by2 == l) {
                    n2 = 8;
                    for (n5 = 0; n5 < n6; ++n5) {
                        bg bg11;
                        s2 = gl2.b().readShort();
                        bg bg12 = aw.c(s2);
                        if (bg12 != null) {
                            bg11 = bg.b(s2, bg12.g, bg12.t, 7, bg12.q, bg12.Z, bg12.h, (short)bg12.Y, bg12.B, (short)1, bg12.y, bg12.z);
                            t2.a(bg11);
                            continue;
                        }
                        bg11 = new bg();
                        bg11.V = s2;
                        bg11.u = 7;
                        t2.a(bg11);
                    }
                } else if (by2 == m || by2 == t) {
                    by4 = el.aT;
                    n2 = 10;
                    if (by2 == t) {
                        el.br = true;
                    }
                } else if (by2 == A) {
                    by4 = el.bi;
                    n2 = 10;
                } else if (by2 == B) {
                    by4 = el.bj;
                    n2 = 10;
                } else if (by2 == z) {
                    by4 = el.bh;
                    n2 = 10;
                } else if (by2 == w) {
                    by4 = el.be;
                    n2 = 10;
                } else if (by2 == x) {
                    by4 = el.bf;
                    n2 = 10;
                } else if (by2 == v) {
                    by4 = el.bd;
                    n2 = 10;
                } else if (by2 == n || by2 == o) {
                    n2 = 8;
                    by5 = el.aU;
                    for (n5 = 0; n5 < n6; ++n5) {
                        s2 = 0;
                        if (by2 == o) {
                            s2 = el.by;
                        }
                        bg bg13 = new bg(gl2.b().readShort(), s2);
                        t2.a(bg13);
                    }
                } else if (by2 == p) {
                    n2 = 8;
                    by5 = el.aQ;
                    for (n5 = 0; n5 < n6; ++n5) {
                        s2 = gl2.b().readShort();
                        fl fl4 = fl.b(s2);
                        if (fl4 == null) continue;
                        bg bg14 = new bg(fl4.a, fl4.b, fl4.c, fl4.p, 1, 4, fl4.n, fl4.o, fl4.m, 0, 0);
                        t2.a(bg14);
                    }
                } else if (by2 == q) {
                    by4 = el.aW;
                    n2 = 10;
                }
                t t3 = new t("ReadMessenge vec11");
                if (by2 != n && by2 != o && by2 != p) {
                    el el2 = new el(aw.ai, 0, fq.ek, -1, by4);
                    el2.bP = bl2;
                    t3.a(el2);
                }
                dw dw2 = null;
                if (by2 == m || by2 == t) {
                    dw2 = new ek(string2, ek.aR);
                    boolean bl3 = dw2.as = by2 == t;
                    if (by2 == t) {
                        el.br = true;
                    }
                    ek.bm = null;
                    ek.bn = null;
                    ek.bo = null;
                    for (int i4 = 0; i4 < ek.br.length; ++i4) {
                        aw s13;
                        bg bg15 = aw.c(ek.br[i4]);
                        int n13 = 0;
                        if (bg15 != null && (s13 = aw.a(bg15.u, (short)bg15.V)) != null) {
                            n13 = s13.N;
                        }
                        ek.bq[i4] = n13;
                    }
                } else if (by2 == v) {
                    dw2 = new ek(string2, ek.aU);
                    ek.bQ.b();
                    ek.bm = null;
                    ek.bn = null;
                    ek.bo = null;
                    for (int i5 = 0; i5 < ek.br.length; ++i5) {
                        aw aw6;
                        bg bg16 = aw.c(ek.br[i5]);
                        int n14 = 0;
                        if (bg16 != null && (aw6 = aw.a(bg16.u, (short)bg16.V)) != null) {
                            n14 = aw6.N;
                        }
                        ek.bq[i5] = n14;
                    }
                } else if (by2 == x) {
                    dw2 = new ek(string2, ek.aW);
                    ek.bQ.b();
                    ek.bm = null;
                    ek.bn = null;
                    ek.bo = null;
                    for (int i6 = 0; i6 < ek.br.length; ++i6) {
                        aw aw7;
                        bg bg17 = aw.c(ek.br[i6]);
                        int n15 = 0;
                        if (bg17 != null && (aw7 = aw.a(bg17.u, (short)bg17.V)) != null) {
                            n15 = aw7.N;
                        }
                        ek.bq[i6] = n15;
                    }
                } else if (by2 == A) {
                    int n16;
                    dw2 = new ek(string2, ek.aX);
                    dw2.av = true;
                    ek.bQ.b();
                    ek.bm = null;
                    ek.bn = null;
                    ek.bo = null;
                    for (n16 = 0; n16 < ek.br.length; ++n16) {
                        aw aw8;
                        bg bg18 = aw.c(ek.br[n16]);
                        int n17 = 0;
                        if (bg18 != null && (aw8 = aw.a(bg18.u, (short)bg18.V)) != null) {
                            n17 = aw8.N;
                        }
                        ek.bq[n16] = n17;
                    }
                    n16 = gl2.b().readByte();
                    ek.bQ.b();
                    for (int i7 = 0; i7 < n16; ++i7) {
                        short s12 = gl2.b().readShort();
                        short s5 = gl2.b().readShort();
                        int n12 = 7;
                        if (s12 == -1 || n12 != 7) continue;
                        ek.bc[i7] = gr.a(s12, s5);
                        ek.bb[i7] = gr.b(s12, s5);
                        bg bg5 = aw.c(s12);
                        if (bg5 != null) {
                            ek.bQ.a(bg5);
                        }
                        if (bg5 != null) continue;
                        bg bg6 = new bg();
                        bg6.V = s12;
                        bg6.u = 7;
                        ek.bQ.a(bg6);
                    }
                } else if (by2 == B) {
                    dw2 = new ek(string2, ek.aX);
                    dw2.aw = true;
                    ek.bQ.b();
                    ek.bm = null;
                    ek.bn = null;
                    ek.bo = null;
                    for (int i8 = 0; i8 < ek.br.length; ++i8) {
                        aw aw2;
                        bg bg21 = aw.c(ek.br[i8]);
                        int n19 = 0;
                        if (bg21 != null && (aw2 = aw.a(bg21.u, (short)bg21.V)) != null) {
                            n19 = aw2.N;
                        }
                        ek.bq[i8] = n19;
                    }
                } else if (by2 == z) {
                    dw2 = new ek(string2, ek.aX);
                    ek.bQ.b();
                    ek.bm = null;
                    ek.bn = null;
                    ek.bo = null;
                    for (int i9 = 0; i9 < ek.br.length; ++i9) {
                        aw aw3;
                        bg bg22 = aw.c(ek.br[i9]);
                        int n20 = 0;
                        if (bg22 != null && (aw3 = aw.a(bg22.u, (short)bg22.V)) != null) {
                            n20 = aw3.N;
                        }
                        ek.bq[i9] = n20;
                    }
                } else if (by2 == w) {
                    dw2 = new ek(string2, ek.aV);
                    ek.bQ.b();
                    ek.bm = null;
                    ek.bn = null;
                    ek.bo = null;
                    for (int i10 = 0; i10 < ek.br.length; ++i10) {
                        aw aw4;
                        bg bg23 = aw.c(ek.br[i10]);
                        int n21 = 0;
                        if (bg23 != null && (aw4 = aw.a(bg23.u, (short)bg23.V)) != null) {
                            n21 = aw4.N;
                        }
                        ek.bq[i10] = n21;
                    }
                } else if (by2 == q) {
                    dw2 = new ek(string2, ek.aS);
                    ek.bm = null;
                    ek.bn = null;
                    ek.bo = null;
                } else {
                    dw2 = new el(t2, (byte)n2, string2, by2, by5);
                    if (by2 == g) {
                        dw2.a(string);
                    }
                }
                t3.a(dw2);
                eq.C = new dl();
                eq.C.a = by2 != n && by2 != o && by2 != p ? 1 : 0;
                eq.C.a(t3);
                eq.C.a(cx.b());
                eq.l();
                if (by2 == m || by2 == q || by2 == t) {
                    dw2.b();
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void q(gl gl2) {
        try {
            int n2;
            int exception;
            int by2;
            byte by4;
            int n4;
            short s2;
            int n5;
            int n6 = gl2.b().readShort();
            for (n5 = 0; n5 < n6; ++n5) {
                s2 = gl2.b().readShort();
                n4 = gl2.b().readShort();
                long l2 = gl2.b().readLong();
                String string = gl2.b().readUTF();
                String string2 = gl2.b().readUTF();
                byte by5 = gl2.b().readByte();
                byte by6 = gl2.b().readByte();
                by4 = gl2.b().readByte();
                short by3 = gl2.b().readShort();
                by2 = gl2.b().readBoolean();
                fl s4 = new fl(s2, (short)n4, l2, string, string2, by5, by6, by4, by3, by2 != 0);
                fl.W.a("" + s2, s4);
            }
            n5 = gl2.b().readUnsignedByte();
            aw.d = new String[n5];
            aw.e = new byte[n5];
            aw.f = new byte[n5];
            for (s2 = 0; s2 < n5; ++s2) {
                aw.d[s2] = gl2.b().readUTF();
                aw.e[s2] = gl2.b().readByte();
                aw.f[s2] = gl2.b().readByte();
            }
            s2 = gl2.b().readShort();
            for (n4 = 0; n4 < s2; ++n4) {
                short s3 = gl2.b().readShort();
                exception = gl2.b().readShort();
                long l3 = gl2.b().readLong();
                String string = gl2.b().readUTF();
                String string3 = gl2.b().readUTF();
                by4 = gl2.b().readByte();
                byte by3 = gl2.b().readByte();
                by2 = gl2.b().readByte();
                short s4 = gl2.b().readShort();
                byte by5 = gl2.b().readByte();
                byte by6 = gl2.b().readByte();
                bg bg2 = bg.b(s3, string, exception, 7, l3, by3, string3, s4, by4, (short)1, by2, by5);
                bg2.f(by6);
                fl.X.a("" + s3, bg2);
            }
            el.bs = gl2.b().readShort();
            el.bt = gl2.b().readShort();
            el.bu = gl2.b().readShort();
            el.bv = gl2.b().readShort();
            el.bw = gl2.b().readShort();
            el.bx = gl2.b().readShort();
            el.by = gl2.b().readShort();
            el.bz = gl2.b().readByte();
            dc.r = 0;
            n4 = gl2.b().readByte();
            s.a("size pet template = " + n4);
            for (n2 = 0; n2 < n4; ++n2) {
                exception = gl2.b().readShort();
                byte by9 = gl2.b().readByte();
                fl.aa.a("" + exception, new Byte(by9));
            }
            try {
                n2 = gl2.b().readByte();
                bi.ei = new short[n2];
                for (exception = 0; exception < n2; ++exception) {
                    bi.ei[exception] = gl2.b().readShort();
                }
            }
            catch (Exception exception2) {
                s.b("----Err Readmess:-- itemTemplate");
            }
            byte by10 = 0;
            try {
                dg.bm = by10 = gl2.b().readByte();
            }
            catch (Exception n7) {
                dg.bm = 0;
            }
            try {
                int exception3 = gl2.b().readByte();
                cx.f = new short[exception3];
                for (int i2 = 0; i2 < exception3; ++i2) {
                    cx.f[i2] = (short)gl2.b().readUnsignedByte();
                }
            }
            catch (Exception exception4) {
                cx.f = new short[0];
            }
        }
        catch (Exception exception) {
            e.a().c();
            t t2 = new t("ReadMessenge vec7");
            if (dh.k && eq.b != eq.d) {
                t2.a(new en(fq.dt, 0));
            }
            t2.a(new en(fq.co, 6));
            eq.a(fq.cO, t2);
            exception.printStackTrace();
        }
    }

    public void r(gl gl2) {
        try {
            byte[] byArray;
            Object object;
            int n2;
            Object object2;
            int n3;
            int n4;
            int n5;
            int n6;
            int n7;
            int n8 = gl2.b().readShort();
            for (n7 = 0; n7 < n8; ++n7) {
                n6 = gl2.b().readShort();
                String string = gl2.b().readUTF();
                n5 = gl2.b().readUnsignedByte();
                n4 = gl2.b().readInt();
                n3 = gl2.b().readByte();
                object2 = new al(n6, n5, n4, n3, string);
                bh.N.a(object2);
            }
            n7 = gl2.b().readByte();
            bw.m = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by2 = gl2.b().readByte();
                bw.m[n6] = new byte[by2];
                for (n5 = 0; n5 < by2; ++n5) {
                    bw.m[n6][n5] = gl2.b().readByte();
                }
            }
            n7 = gl2.b().readByte();
            bw.n = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by3 = gl2.b().readByte();
                bw.n[n6] = new byte[by3];
                for (n5 = 0; n5 < by3; ++n5) {
                    bw.n[n6][n5] = gl2.b().readByte();
                }
            }
            n7 = gl2.b().readByte();
            bw.o = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by4 = gl2.b().readByte();
                bw.o[n6] = new byte[by4];
                for (n5 = 0; n5 < by4; ++n5) {
                    bw.o[n6][n5] = gl2.b().readByte();
                }
            }
            n7 = gl2.b().readByte();
            bw.p = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by5 = gl2.b().readByte();
                bw.p[n6] = new byte[by5];
                for (n5 = 0; n5 < by5; ++n5) {
                    bw.p[n6][n5] = gl2.b().readByte();
                }
            }
            n7 = gl2.b().readByte();
            bw.r = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by6 = gl2.b().readByte();
                bw.r[n6] = new byte[by6];
                for (n5 = 0; n5 < by6; ++n5) {
                    bw.r[n6][n5] = gl2.b().readByte();
                }
            }
            n7 = gl2.b().readByte();
            bw.s = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by7 = gl2.b().readByte();
                bw.s[n6] = new byte[by7];
                for (n5 = 0; n5 < by7; ++n5) {
                    bw.s[n6][n5] = gl2.b().readByte();
                }
            }
            n7 = gl2.b().readByte();
            bw.t = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by8 = gl2.b().readByte();
                bw.t[n6] = new byte[by8];
                for (n5 = 0; n5 < by8; ++n5) {
                    bw.t[n6][n5] = gl2.b().readByte();
                }
            }
            n7 = gl2.b().readByte();
            bw.u = new byte[n7][];
            for (n6 = 0; n6 < n7; ++n6) {
                byte by9 = gl2.b().readByte();
                bw.u[n6] = new byte[by9];
                for (n5 = 0; n5 < by9; ++n5) {
                    bw.u[n6][n5] = gl2.b().readByte();
                }
            }
            n7 = gl2.b().readByte();
            bw.l = new byte[n7];
            for (n6 = 0; n6 < n7; ++n6) {
                bw.l[n6] = gl2.b().readByte();
            }
            n6 = gl2.b().readByte();
            aw.aA = new byte[n6];
            for (n2 = 0; n2 < n6; ++n2) {
                aw.aA[n2] = gl2.b().readByte();
            }
            try {
                n2 = gl2.b().readByte();
                cg.gH = new byte[n2];
                for (n5 = 0; n5 < n2; ++n5) {
                    cg.gH[n5] = gl2.b().readByte();
                }
            }
            catch (Exception exception) {
                cg.gH = new byte[]{2, 1, 0, 2, 0, 1};
            }
            try {
                byte by10 = gl2.b().readByte();
                fl.U = new int[by10];
                for (n5 = 0; n5 < by10; ++n5) {
                    fl.U[n5] = gl2.b().readByte();
                }
            }
            catch (Exception exception) {
                fl.U = new int[]{-1, 0, 3, 4, 5, 12, 2, 1, 6, 4, 7, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2, -2};
            }
            try {
                byte by11 = gl2.b().readByte();
                fl.V = new int[by11];
                for (n5 = 0; n5 < by11; ++n5) {
                    fl.V[n5] = gl2.b().readByte();
                }
            }
            catch (Exception exception) {
                fl.V = new int[]{1, 7, 6, 2, -1, 4, 8, 10, 0, 0, 0, 0, 5};
            }
            try {
                byte by12 = gl2.b().readByte();
                bh.ab = new short[by12];
                for (n5 = 0; n5 < by12; ++n5) {
                    bh.ab[n5] = gl2.b().readShort();
                }
            }
            catch (Exception exception) {
                bh.ab = new short[]{104, 103, 105, 106, 135};
            }
            try {
                byte by13 = gl2.b().readByte();
                cl.J = new byte[by13];
                for (n5 = 0; n5 < by13; ++n5) {
                    cl.J[n5] = gl2.b().readByte();
                }
            }
            catch (Exception exception) {
                cl.J = null;
            }
            try {
                byte by14 = gl2.b().readByte();
                for (n5 = 0; n5 < by14; ++n5) {
                    n4 = gl2.b().readByte();
                    n3 = gl2.b().readShort();
                    if (n3 <= 0) continue;
                    object2 = new byte[n3];
                    for (int i2 = 0; i2 < n3; ++i2) {
                        object2[i2] = gl2.b().readByte();
                    }
                    t t2 = new t();
                    an an2 = new an((byte[])object2, n4, true);
                    t2.a(an2);
                    cg.ga.a("" + n4, t2);
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
            try {
                n5 = gl2.b().readShort();
                object = new byte[n5][];
                for (n4 = 0; n4 < n5; ++n4) {
                    n3 = gl2.b().readByte();
                    object[n4] = new byte[n3];
                    for (int i3 = 0; i3 < n3; ++i3) {
                        object[n4][i3] = gl2.b().readByte();
                    }
                }
            }
            catch (Exception exception) {
                object = null;
            }
            if (object != null) {
                ac.bm = object;
            }
            byte by15 = 0;
            try {
                by15 = gl2.b().readByte();
                byArray = new byte[by15];
                for (n3 = 0; n3 < by15; ++n3) {
                    byArray[n3] = gl2.b().readByte();
                }
            }
            catch (Exception exception) {
                byArray = null;
            }
            if (byArray != null) {
                bw.q = byArray;
                by15 = 0;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void s(gl gl2) {
        try {
            int n2;
            dc.k();
            dc.l();
            cx.g = new cl(0, 0, "unname", 0, 0);
            aw.ai.b();
            aw.aj.b();
            dh.f.b();
            int n3 = gl2.b().readByte();
            t t2 = new t("ReadMessenge vList");
            int n4 = n2 = (eq.ae - 150) / 4;
            for (int i2 = 0; i2 < n3; ++i2) {
                byte by2;
                int n5;
                int n6 = eq.ah - 25 - 20 * ((i2 + 1) % 2);
                int n7 = gl2.b().readInt();
                String string = gl2.b().readUTF();
                byte by3 = gl2.b().readByte();
                byte by4 = gl2.b().readByte();
                byte by5 = gl2.b().readByte();
                byte by6 = gl2.b().readByte();
                byte[] byArray = new byte[12];
                for (n5 = 0; n5 < byArray.length; ++n5) {
                    byArray[n5] = -1;
                }
                for (n5 = 0; n5 < by6; ++n5) {
                    byte by7;
                    by2 = gl2.b().readByte();
                    byArray[by2] = by7 = gl2.b().readByte();
                }
                n5 = gl2.b().readShort();
                by2 = gl2.b().readByte();
                gl2.b().readByte();
                gl2.b().readByte();
                cd cd2 = new cd(n7, 0, string, 0, 0);
                short s2 = gl2.b().readShort();
                if (s2 >= 0) {
                    cd2.dm = new bb(0, s2, gl2.b().readUTF(), gl2.b().readByte());
                }
                cd2.bK = by2;
                cd2.a((int)by3, (int)by5, (int)by4);
                cd2.a(byArray);
                cd2.bM = (short)n5;
                cd2.bg = n4 + 25;
                cd2.bh = n6 + 50;
                n4 += 50 + n2;
                t2.a(cd2);
            }
            eq.k.a(t2);
            if (n3 == 0) {
                eq.l = new cv();
                eq.l.a((byte)0);
            } else {
                eq.k.a();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void t(gl gl2) {
        try {
            int n2 = gl2.b().readByte();
            for (int i2 = 0; i2 < n2; ++i2) {
                String string = gl2.b().readUTF();
                String string2 = gl2.b().readUTF();
                byte by2 = gl2.b().readByte();
                byte by3 = gl2.b().readByte();
                short s2 = gl2.b().readShort();
                short s3 = gl2.b().readShort();
                byte by4 = gl2.b().readByte();
                byte by5 = gl2.b().readByte();
                byte by6 = gl2.b().readByte();
                bi bi2 = bi.a(by2, (byte)2);
                boolean bl2 = true;
                if (bi2 == null) {
                    bi2 = new bx(string, string2, by2, by3, s2, s3, by4, by5, by6);
                } else {
                    bl2 = false;
                    bi2.cX = string;
                    bi2.cY = string2;
                    bi2.dq = by3;
                    bi2.bg = s2;
                    bi2.bh = s3;
                }
                bi2.dg = false;
                bi2.dr = gl2.b().readByte() + 500;
                bi2.cZ = gl2.b().readUTF();
                bi2.cK = gl2.b().readByte();
                bi2.bW = gl2.b().readByte() == 1;
                bi2.cQ = (byte)2;
                cx.a(bi2);
                gg.a(new by(by2, s2, s3));
                if (by2 != -52) continue;
                bv bv2 = new bv(0, 2, s2 + 48, s3 + 10);
                if (!cx.k.b(bv2)) {
                    cx.a(bv2);
                }
                bv2 = null;
                bv2 = new bv(2, 0, s2 + 43, s3 - 4);
                if (!cx.k.b(bv2)) {
                    cx.a(bv2);
                }
                bv2 = null;
                bv2 = new bv(3, 3, s2 - 18, s3 + 7);
                if (cx.k.b(bv2)) continue;
                cx.a(bv2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void u(gl gl2) {
        try {
            int n2;
            short s2;
            int n3;
            byte by2 = gl2.b().readByte();
            if (by2 < 3) {
                n3 = gl2.b().readByte();
                s2 = 0;
                n2 = 0;
                byte by3 = 0;
                byte by4 = 0;
                String string = "";
                bk bk2 = null;
                if (by2 == 0) {
                    bk.i.b();
                } else if (by2 == 1) {
                    bk.j.b();
                } else if (by2 == 2) {
                    bk.k.b();
                    bk.l.b();
                }
                block7: for (int n4 = 0; n4 < n3; n4 = (int)((byte)(n4 + 1))) {
                    s2 = gl2.b().readShort();
                    n2 = gl2.b().readBoolean();
                    string = gl2.b().readUTF();
                    switch (by2) {
                        case 0: {
                            byte by5 = gl2.b().readByte();
                            String string2 = gl2.b().readUTF();
                            by3 = gl2.b().readByte();
                            String string3 = gl2.b().readUTF();
                            bk2 = new bk(s2, n2 != 0, string, by5, string2, by3, string3);
                            bk.i.a(bk2);
                            continue block7;
                        }
                        case 1: {
                            by4 = gl2.b().readByte();
                            String string4 = gl2.b().readUTF();
                            String string5 = gl2.b().readUTF();
                            bk2 = new bk((int)s2, n2 != 0, string, by4, string4, string5);
                            bk.j.a(bk2);
                            continue block7;
                        }
                        case 2: {
                            byte by6;
                            short[] sArray;
                            short[] sArray2;
                            short[] sArray3;
                            by3 = gl2.b().readByte();
                            String string6 = gl2.b().readUTF();
                            String string7 = gl2.b().readUTF();
                            by4 = gl2.b().readByte();
                            if (by3 == 0) {
                                byte by7 = gl2.b().readByte();
                                sArray3 = new short[by7];
                                sArray2 = new short[by7];
                                sArray = new short[by7];
                                for (by6 = 0; by6 < by7; by6 = (byte)(by6 + 1)) {
                                    sArray3[by6] = gl2.b().readShort();
                                    sArray[by6] = gl2.b().readShort();
                                    sArray2[by6] = gl2.b().readShort();
                                }
                                bk2 = new bk(s2, n2 != 0, string, string7, by3, string6, by4, sArray3, sArray2, sArray, 0);
                            } else if (by3 == 1) {
                                byte by8 = gl2.b().readByte();
                                sArray3 = new short[by8];
                                sArray2 = new short[by8];
                                sArray = new short[by8];
                                for (by6 = 0; by6 < by8; by6 = (byte)(by6 + 1)) {
                                    sArray3[by6] = gl2.b().readShort();
                                    sArray[by6] = gl2.b().readShort();
                                    sArray2[by6] = gl2.b().readShort();
                                }
                                bk2 = new bk(s2, n2 != 0, string, string7, by3, string6, by4, sArray3, sArray2, sArray, 1);
                            } else if (by3 == 2) {
                                by4 = gl2.b().readByte();
                                String string8 = gl2.b().readUTF();
                                bk2 = new bk((int)s2, n2 != 0, string, string7, by4, string8);
                            }
                            if (bk2 == null) continue block7;
                            if (n2) {
                                bk.k.a(bk2);
                                continue block7;
                            }
                            bk.l.a(bk2);
                        }
                    }
                }
                if (by2 != 0 && (by2 == 1 || by2 == 2)) {
                    ((dw)eq.B.b.a(4)).b();
                }
            } else {
                n3 = gl2.b().readByte();
                s2 = gl2.b().readByte();
            }
            for (n3 = 0; n3 < cx.k.a(); ++n3) {
                bi bi2 = (bi)cx.k.a(n3);
                if (bi2.cQ != 2) continue;
                if (by2 == 0) {
                    if (bi2.cJ == 1) {
                        bi2.cJ = 0;
                    }
                } else if (by2 == 1) {
                    if (bi2.cJ == 3) {
                        bi2.cJ = 0;
                    }
                } else if (by2 == 2 && bi2.cJ == 2) {
                    bi2.cJ = 0;
                }
                for (n2 = 0; n2 < bk.i.a(); n2 += 1) {
                    bk bk3 = (bk)bk.i.a(n2);
                    if (bk3.p != bi2.cP || bi2.cJ == 3) continue;
                    bi2.cJ = 1;
                }
                for (n2 = 0; n2 < bk.j.a(); n2 += 1) {
                    bk bk4 = (bk)bk.j.a(n2);
                    if (bk4.o != bi2.cP) continue;
                    bi2.cJ = 3;
                }
                for (n2 = 0; n2 < bk.k.a(); n2 += 1) {
                    bk bk5 = (bk)bk.k.a(n2);
                    if (bk5.o != bi2.cP || bi2.cJ != 0) continue;
                    bi2.cJ = 2;
                }
                for (n2 = 0; n2 < bk.l.a(); n2 += 1) {
                    bk bk6 = (bk)bk.l.a(n2);
                    if (bk6.o != bi2.cP || bi2.cJ != 0) continue;
                    bi2.cJ = 2;
                }
            }
            for (n3 = 0; n3 < gg.f.a(); ++n3) {
                bi bi3;
                by by9 = (by)gg.f.a(n3);
                if (by2 == 0) {
                    if (by9.d == 1) {
                        by9.d = 0;
                    }
                } else if (by2 == 1) {
                    if (by9.d == 3) {
                        by9.d = 0;
                    }
                } else if (by2 == 2 && by9.d == 2) {
                    by9.d = 0;
                }
                if ((bi3 = bi.a(by9.a, (byte)2)) == null || bi3.dg) continue;
                by9.d = bi3.cJ;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void v(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            byte by2 = gl2.b().readByte();
            int n2 = gl2.b().readByte();
            t t2 = new t("ReadMessenge cmd");
            for (int i2 = 0; i2 < n2; ++i2) {
                en en2 = new en(gl2.b().readUTF(), null);
                t2.a(en2);
            }
            String string = gl2.b().readUTF();
            eq.t.a(t2, 2, by2, s2, string);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void w(gl gl2) {
        try {
            int n2 = gl2.b().readByte();
            eh.aZ = new bf[n2];
            eh.ba = new bf[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                int n3 = gl2.b().readUnsignedByte();
                int n4 = gl2.b().readInt();
                bf bf2 = new bf(n3, n4);
                if (bf2.a >= 16 && bf2.a <= 20) {
                    eh.bd[bf2.a - 16] = bg.g(bf2.b);
                }
                eh.aZ[i2] = bf2;
                eh.ba[i2] = bf2;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void x(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            bi bi2 = bi.a(s2, (byte)0);
            if (bi2 != null && !bi2.dg) {
                bi2.bN = gl2.b().readShort();
                int n2 = gl2.b().readInt();
                if (!eq.J || bi2 == cx.g) {
                    cx.a(n2 + "xp", bi2.bg, bi2.bh - bi2.bm, 1, (int)s2);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void y(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            bi bi2 = bi.a(s2, (byte)0);
            if (bi2 != null && !bi2.dg) {
                bi2.bM = gl2.b().readByte();
                cx.a(42, (int)s2, (byte)0, (int)s2, (byte)0, 0, 0);
                if (bi2 == cx.g && cx.s.c_(5, 8)) {
                    cx.s.d();
                    cx.s.e();
                    if (cl.p == -1) {
                        cl.p = 0;
                    }
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void z(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            byte[] byArray = new byte[s2];
            gl2.b().read(byArray);
            gd.a(byArray);
            cx.an.b();
            dg.bn = -1;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void A(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            short s3 = gl2.b().readShort();
            short s4 = gl2.b().readShort();
            String string = gl2.b().readUTF();
            byte by3 = 0;
            if (by2 == 3 || by2 == 4 || by2 == 7) {
                by3 = gl2.b().readByte();
            }
            short s5 = gl2.b().readShort();
            bi bi2 = bi.a(s2, (byte)1);
            if (bi2 != null && !bi2.dg) {
                int n2 = bi2.bg;
                int n3 = bi2.bh;
                ax ax2 = new ax(s4, by2, string, n2, n3, s3, by3);
                cx.a(ax2);
            } else {
                bi bi3 = bi.a(s5, (byte)0);
                if (bi3 != null) {
                    int n4 = bi3.bg;
                    int n5 = bi3.bh;
                    ax ax3 = new ax(s4, by2, string, n4, n5, s3, by3);
                    cx.a(ax3);
                    return;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void B(gl gl2) {
        try {
            bi bi2;
            byte by2 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            short s3 = gl2.b().readShort();
            bi bi3 = bi.a_(s2, by2);
            if (bi3 == null || bi3.dg) {
                return;
            }
            if (by2 == 5 && s3 == cx.g.cP) {
                bk.a(bi3.dq, bi3.cX);
            }
            if ((bi2 = bi.a(s3, (byte)0)) != null && !bi2.dg) {
                if (!eq.J || bi3 == cx.g) {
                    if (bi3.cQ == 3 && bi3.cO > 0) {
                        cx.a(bi3.cX, bi2.bg, bi2.bh - bi2.bm / 2, (int)(-bi3.cO), (int)s3);
                    } else {
                        cx.a(bi3.cX, bi2.bg, bi2.bh - bi2.bm / 2, 5, (int)s3);
                    }
                }
                bi3.f(bi2.bg, bi2.bh - bi2.bm / 2);
                bi3.ds = true;
            } else {
                bi3.dg = true;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void C(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            String string = gl2.b().readUTF();
            byte by2 = gl2.b().readByte();
            byte by3 = gl2.b().readByte();
            byte by4 = gl2.b().readByte();
            short s3 = gl2.b().readShort();
            int n2 = gl2.b().readByte();
            int[] nArray = new int[n2];
            byte[] byArray = new byte[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                byArray[i2] = gl2.b().readByte();
                nArray[i2] = gl2.b().readInt();
            }
            fl fl2 = new fl(s2, string, by2, by3, by4, s3, nArray, byArray);
            fl.Z.a("" + s2, fl2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void D(gl gl2) {
        try {
            int n2;
            int n3;
            dy.r = 0;
            t t2 = new t("ReadMessenge vec14");
            int n4 = gl2.b().readByte();
            for (n3 = 0; n3 < n4; ++n3) {
                gb gb2 = new gb();
                gb2.b = gl2.b().readByte();
                gb2.f = gl2.b().readByte();
                gb2.c = gl2.b().readUTF();
                gb2.e = gl2.b().readByte();
                if (gb2.e == 1) {
                    dy.r = (byte)(dy.r + 1);
                }
                gb2.i = gl2.b().readShort();
                gb2.d = gl2.b().readUTF();
                gb2.g = gl2.b().readByte();
                gb2.h = gl2.b().readByte();
                n2 = gl2.b().readByte();
                gb2.l = new fy[n2];
                for (int i2 = 0; i2 < n2; ++i2) {
                    gb2.l[i2] = new fy();
                    gb2.l[i2].a = gl2.b().readShort();
                    gb2.l[i2].e = gl2.b().readShort();
                    if (i2 == 0) {
                        gb2.j = gb2.l[i2].e;
                    }
                    gb2.l[i2].g = gl2.b().readInt();
                    gb2.l[i2].h = gl2.b().readInt();
                    gb2.l[i2].i = gl2.b().readByte();
                    gb2.l[i2].b = gl2.b().readShort();
                    gb2.l[i2].c = gl2.b().readShort();
                    gb2.l[i2].d = gl2.b().readShort();
                    int n5 = gl2.b().readByte();
                    gb2.l[i2].k = new bf[n5];
                    for (int i3 = 0; i3 < n5; ++i3) {
                        gb2.l[i2].k[i3] = new bf(gl2.b().readUnsignedByte(), gl2.b().readInt());
                    }
                    gb2.l[i2].j = gl2.b().readByte();
                    gb2.l[i2].f = gl2.b().readShort();
                }
                gb2.k = gl2.b().readShort();
                gb2.t = gl2.b().readByte();
                t2.a(gb2);
            }
            t2 = ez.c(t2);
            em.bd = ez.d(t2);
            fz.c(cx.g.bK);
            cx.g.aa.b(em.bd);
            eq.f.a = true;
            dy.ap = s.a(dy.r, 3);
            n3 = 0;
            for (n2 = 0; n2 < em.bd.a(); ++n2) {
                gb gb3 = (gb)em.bd.a(n2);
                if (gb3.e != 1) continue;
                dy.ap[n3][0] = gb3.b;
                dy.ap[n3][1] = 0;
                dy.ap[n3][2] = n2;
                ++n3;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void E(gl gl2) {
        try {
            byte by2;
            dl.g = 5;
            byte by3 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            short s3 = gl2.b().readShort();
            aw aw2 = null;
            bi bi2 = bi.a(s2, by3);
            if (bi2 == null || bi2.dg) {
                return;
            }
            if (s3 != -1 && bi2 == cx.g && (aw2 = aw.a(4, s3)) != null) {
                --aw2.N;
                if (aw2.N <= 0) {
                    aw.ai.d(aw2);
                }
            }
            if ((by2 = gl2.b().readByte()) == 0) {
                bi2.bE = gl2.b().readInt();
                bi2.bD = gl2.b().readInt();
                int n2 = gl2.b().readInt();
                if (bi2.bD > 0) {
                    if (bi2.db == 4) {
                        bi2.ad();
                        bi2.db = 0;
                        bi2.dD.b();
                        if (bi2 == cx.g) {
                            gq.a().a((short)cx.g.bg, (short)cx.g.bh);
                        }
                    }
                } else {
                    bi2.bD = 0;
                    bi2.bF = 0;
                    if (bi2.db != 4) {
                        if (by3 == 1) {
                            bi.a((bh)bi2, cx.g.cP, ez.g(3));
                        } else {
                            bi2.ad();
                            bi2.db = 4;
                            bi2.be = eq.au;
                            bi2.bi = 0;
                            cx.a(11, bi2.bg, bi2.bh);
                        }
                    }
                }
                if (!eq.J || bi2 == cx.g) {
                    if (n2 > 0) {
                        cx.a("+" + n2, bi2.bg, bi2.bh - bi2.bm / 2, 3, (int)s2);
                    } else if (n2 < 0) {
                        cx.a("" + n2, bi2.bg, bi2.bh - bi2.bm / 2, 3, (int)s2);
                    }
                }
            } else if (by2 == 1) {
                bi2.bG = gl2.b().readInt();
                bi2.bF = gl2.b().readInt();
                int n3 = gl2.b().readInt();
                if (!eq.J || bi2 == cx.g) {
                    if (n3 > 0) {
                        cx.a("+" + n3, bi2.bg, bi2.bh - bi2.bm / 2, 4, (int)s2);
                    } else if (n3 < 0) {
                        cx.a("" + n3, bi2.bg, bi2.bh - bi2.bm / 2, 3, (int)s2);
                    }
                }
            } else if (by2 == 2) {
                bi2.bE = gl2.b().readInt();
                bi2.bD = gl2.b().readInt();
                int n4 = gl2.b().readInt();
                if (!eq.J) {
                    if (n4 > 0) {
                        s.a("dzo day ---");
                        cx.a("+" + n4, bi2.bg, bi2.bh - bi2.bm / 2, 3, (int)s2);
                    } else if (n4 < 0) {
                        s.a("hoac dzo day ---");
                        cx.a("" + n4, bi2.bg, bi2.bh - bi2.bm / 2, 6, (int)s2);
                    }
                }
            } else if (by2 == 3) {
                bi2.bD = gl2.b().readInt();
                int n5 = gl2.b().readInt();
                cx.a("" + n5, bi2.bg, bi2.bh - bi2.bm / 2, 9, (int)s2);
                cx.a(0, bi2.bg, bi2.bh + bi2.bk * 2 / 1000 - 5);
                cx.a(9, bi2.bg, bi2.bh + bi2.bk * 2 / 1000 + 5);
                cx.a(4, bi2.bg, bi2.bh);
            }
            if (cl.S != null) {
                cl.S.a(bi2.cX, bi2.bg, bi2.bh, bi2.bD, bi2.bE);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void F(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            byte by2 = gl2.b().readByte();
            bi bi2 = bi.a(s2, by2);
            if (bi2 != null && !bi2.dg) {
                String string = gl2.b().readUTF();
                if (string == null || string.trim().length() == 0) {
                    return;
                }
                bi2.da = string;
                eq.i.a(fq.dg, bi2.cX + ": ", string, (byte)1, false);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void G(gl gl2) {
        try {
            String string = gl2.b().readUTF();
            String string2 = gl2.b().readUTF();
            if (string2 == null || string2.trim().length() == 0) {
                return;
            }
            if (string.compareTo(fq.dg) == 0) {
                eq.i.a(string, fq.fs + ": ", string2, (byte)1, false);
            } else if (string.compareTo(fq.fS) == 0) {
                eq.i.a(string, "", string2, (byte)1, false);
            } else if (string.compareTo(fq.fT) == 0) {
                eq.i.a(string, "", string2, (byte)0, false);
            } else if (string.compareTo(fq.bd) == 0) {
                eq.i.a(string, "", string2, (byte)0, false);
            } else {
                eq.i.a(string, string + ": ", string2, (byte)0, false);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void H(gl gl2) {
        try {
            s.a("friend list");
            String string = fq.bw;
            byte by2 = gl2.b().readByte();
            if (by2 == 0) {
                String string2 = gl2.b().readUTF();
                eq.j.a(string2, (byte)1, fq.fl, 0);
            } else if (by2 == 4 || by2 == 1) {
                int n2 = -1;
                if (by2 == 4) {
                    string = gl2.b().readUTF();
                    n2 = gl2.b().readByte();
                }
                int n3 = 1;
                if (by2 == 4) {
                    n3 = gl2.b().readUnsignedByte();
                }
                s.a("friend sizelist= " + n3 + " type=" + by2);
                t t2 = new t("ReadMessenge vec6");
                for (int i2 = 0; i2 < n3; ++i2) {
                    short s2;
                    int n4;
                    s.a("friend list i=" + i2);
                    String string3 = gl2.b().readUTF();
                    s.a("friendname list i=" + string3);
                    byte by3 = gl2.b().readByte();
                    byte by4 = gl2.b().readByte();
                    byte by5 = gl2.b().readByte();
                    s.a("friendhair list i=" + by5);
                    short s3 = gl2.b().readShort();
                    byte by6 = gl2.b().readByte();
                    s.a("frienditemsize list i=" + by6);
                    byte[] byArray = new byte[12];
                    s.a("friend11 list i=" + i2);
                    for (n4 = 0; n4 < byArray.length; ++n4) {
                        byArray[n4] = -1;
                    }
                    for (n4 = 0; n4 < by6; ++n4) {
                        byte by7 = gl2.b().readByte();
                        s2 = gl2.b().readByte();
                        byArray[s2] = by7;
                    }
                    s.a("friend22 list i=" + i2);
                    n4 = gl2.b().readByte();
                    bi bi2 = new bi(0, 0, string3, 0, 0);
                    s2 = gl2.b().readShort();
                    if (s2 >= 0) {
                        bi2.dm = new bb(0, s2, gl2.b().readUTF(), gl2.b().readByte());
                    }
                    s.a("friend33 list i=" + i2);
                    bi2.a((int)by3, (int)by4, (int)by5);
                    bi2.cS = (byte)n4;
                    bi2.bM = s3;
                    bi2.a(byArray);
                    bi2.cZ = fq.ai + s3;
                    s.a("friend44 list i=" + i2);
                    if (by2 == 1) {
                        eq.c(bi2.cX + fq.ey);
                        da.c.a(bi2);
                        if (da.b().P == 0) {
                            da.b().i();
                            da.b().j();
                            da.b().k();
                        }
                    } else {
                        t2.a(bi2);
                    }
                    s.a("ok i roi i=" + i2);
                }
                if (by2 == 4) {
                    da.c.b();
                    da.b().P = 0;
                    da.c = t2;
                    da.b().b = t2;
                    da.b().a((byte)0);
                    da.b().l();
                    da.b().i();
                    da.b().j();
                    da.b().k();
                    da.b().N = string;
                    da.b().O = (byte)99;
                    da.e = true;
                    if (eq.b != da.b()) {
                        if (eq.b.aV != da.b()) {
                            da.b().a(eq.b);
                        } else {
                            da.b().a(eq.e);
                        }
                    } else {
                        eq.l();
                    }
                    s.a("ok load");
                }
                eq.l();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void I(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            eq.R = s.a() + (long)(by2 * 1000);
            cx.g.ad();
            e.a().c();
            cx.g = new cl(0, 0, "unname", 0, 0);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void J(gl gl2) {
        try {
            String string = gl2.b().readUTF();
            eq.a(string);
            byte by2 = 0;
            try {
                by2 = gl2.b().readByte();
            }
            catch (Exception exception) {
                by2 = 0;
            }
            if (by2 == 0) {
                go.d = false;
            }
            if (by2 == 1) {
                go.d = true;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void K(gl gl2) {
        try {
            boolean bl2 = gl2.b().readBoolean();
            String string = gl2.b().readUTF();
            if (bl2) {
                eq.d.e = 0;
                eq.d.o();
            }
            eq.a(string);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void L(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            if (by2 == 0) {
                cl.S = new bj(cx.g.cX, cx.g.bM, eq.u.m, gd.d());
                eq.a(fq.cN);
            } else if (by2 == 1) {
                this.D = gl2.b().readUTF();
                eq.j.a(this.D, (byte)2, fq.fm, 0);
            } else if (by2 == 2) {
                bj bj2 = null;
                int n2 = gl2.b().readByte();
                for (int i2 = 0; i2 < n2; ++i2) {
                    if (i2 == 0) {
                        bj2 = new bj(gl2.b().readUTF(), gl2.b().readShort(), gl2.b().readUnsignedByte(), gl2.b().readByte());
                        continue;
                    }
                    bj2.a(gl2.b().readUTF(), gl2.b().readShort(), gl2.b().readUnsignedByte(), gl2.b().readByte());
                }
                cl.S = bj2;
                dy.f = -1;
            } else if (by2 == 3) {
                eq.a(fq.cK);
                cl.S = null;
            } else if (by2 == 4) {
                eq.a(fq.cL);
                cl.S = null;
            } else if (by2 == 5) {
                eq.a(fq.cM);
                cl.S = null;
            }
            if (cl.S != null) {
                cl.S.b();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void M(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            if (by2 == 0) {
                this.E = gl2.b().readUTF();
                eq.j.a(this.E, (byte)3, fq.fn, 0);
            } else if (by2 == 1) {
                String string = gl2.b().readUTF();
                eq.F = new ct();
                eq.F.a(string);
                eq.F.a(eq.b);
            } else if (by2 == 2 || by2 == 3) {
                Object object;
                byte by3 = gl2.b().readByte();
                byte by4 = gl2.b().readByte();
                short s2 = gl2.b().readShort();
                short s3 = gl2.b().readShort();
                short s4 = 1;
                byte by5 = 0;
                byte by6 = 0;
                short s5 = 0;
                byte by7 = 0;
                String string = "";
                String string2 = null;
                bf[] bfArray = null;
                if (by4 == 4) {
                    s4 = gl2.b().readShort();
                    object = (fl)fl.W.a("" + s2);
                    string2 = ((fl)object).p;
                    string = ((fl)object).c;
                } else if (by4 == 3) {
                    string = gl2.b().readUTF();
                    by5 = gl2.b().readByte();
                    by6 = gl2.b().readByte();
                    s5 = gl2.b().readShort();
                    by7 = gl2.b().readByte();
                    int n2 = gl2.b().readByte();
                    bfArray = new bf[n2];
                    for (int i2 = 0; i2 < n2; ++i2) {
                        int n3 = gl2.b().readUnsignedByte();
                        int n4 = gl2.b().readInt();
                        bfArray[i2] = new bf(n3, n4);
                    }
                } else if (by4 == 7) {
                    s4 = gl2.b().readShort();
                    bg bg2 = aw.c(s2);
                    if (bg2 != null) {
                        string2 = bg2.h;
                        string = bg2.g;
                    } else {
                        string2 = "";
                        string = "";
                    }
                }
                object = new bg(s2, string, s4, s3, by4, string2, bfArray, by5, by6, s5, by7, 0, 0);
                ct.a((bg)object, by2, by3);
            } else if (by2 == 4) {
                eq.F.u = gl2.b().readByte();
                if (eq.F.u == 1) {
                    eq.F.gU = null;
                    eq.F.gS = null;
                }
                if (eq.F.u == 2) {
                    eq.F.gU = null;
                    eq.F.gS = eq.F.z;
                    eq.F.b();
                }
            } else if (by2 == 5) {
                byte by8 = gl2.b().readByte();
                if (by8 == 0) {
                    eq.F.gS = null;
                    eq.F.gT = null;
                    eq.F.gU = new en(fq.aC, 8);
                    eq.F.b();
                    eq.F.r = 0;
                    eq.a(fq.dz + eq.F.p + fq.dA);
                } else if (by8 == 1) {
                    eq.F.r = 1;
                } else if (by8 == 2) {
                    if (eq.F.aV.aV != null) {
                        eq.F.aV.a(eq.F.aV.aV);
                    } else {
                        eq.F.aV.a();
                    }
                    eq.F = null;
                    eq.a(fq.cV);
                }
            } else if (by2 == 6) {
                if (eq.F.aV.aV != null) {
                    eq.F.aV.a(eq.F.aV.aV);
                } else {
                    eq.F.aV.a();
                }
                eq.F = null;
                eq.a(fq.cQ);
            } else if (by2 == 7) {
                eq.F.s[1] = gl2.b().readInt();
            } else if (by2 == 8) {
                eq.F.s[0] = gl2.b().readInt();
            } else if (by2 == 9) {
                String string;
                eq.F.H[1] = string = gl2.b().readUTF();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void N(gl gl2) {
        try {
            bf[] bfArray;
            Object object;
            byte by2 = gl2.b().readByte();
            byte by3 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            byte by4 = gl2.b().readByte();
            int n2 = gl2.b().readInt();
            short s3 = gl2.b().readShort();
            byte by5 = gl2.b().readByte();
            bi bi2 = null;
            bi2 = by3 == 6 ? bi.a(s2, (byte)9) : (by3 == 4 ? bi.a(s2, (byte)1) : bi.a(s2, (byte)0));
            bi bi3 = bi.a(s3, by5);
            if (bi2 != null && !bi2.dg && bi2 != cx.g && by2 == 0 && bi2.db != 4 && bi2.db != 2) {
                if (bi3 != null) {
                    if (by3 == 4 && bi3 == bi2 && !bi3.dg) {
                        cx.a(fz.am[by3][by4], bi2.cP, bi2.cQ, bi2.cP, bi2.cQ, 0, bi2.bD, (byte)fz.an[by3][by4], 850);
                    }
                } else {
                    object = new t("ReadMessenge vec");
                    cc cc2 = new cc((short)bi2.cP, bi2.cQ);
                    ((t)object).a(cc2);
                    if (by3 == 6) {
                        bfArray = (bf[])bi2;
                        bfArray.b((byte)2);
                    }
                    bi2.dF.a(bi2, (t)object, (int)by4, by3);
                }
            }
            if (bi3 != null && !bi3.dg) {
                bi3.b(fz.an[by3][by4], n2, 0);
                if (bi3 == cx.g && (object = ba.a(fz.an[by3][by4], 0)) != null) {
                    ((ba)object).o = gl2.b().readByte();
                    byte by6 = gl2.b().readByte();
                    ((ba)object).s = new bf[by6];
                    bfArray = new bf[by6];
                    for (int i2 = 0; i2 < bfArray.length; ++i2) {
                        bfArray[i2] = new bf(gl2.b().readUnsignedByte(), gl2.b().readInt());
                    }
                    ((ba)object).s = bfArray;
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void O(gl gl2) {
        try {
            this.a(gl2, (byte)0, (byte)0);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void P(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            short s3 = gl2.b().readShort();
            short s4 = gl2.b().readShort();
            byte by2 = gl2.b().readByte();
            bi bi2 = bi.a(s2, (byte)0);
            bi bi3 = bi.a(s3, by2);
            if (bi3 != null && !bi3.dg && by2 == 0) {
                bi3.cW = s4;
            }
            if (bi2 == null || bi2.dg || bi2.db == 4) {
                return;
            }
            bi2.bD = 0;
            bi2.ad();
            bi2.db = 4;
            bi2.be = eq.au;
            cx.a(11, bi2.bg, bi2.bh);
            if (cx.g == bi2 && !cx.t.e(eq.u.m)) {
                if (gd.N == 1) {
                    cx.b().gU = cl.c;
                    cl.c.a(eq.ag, eq.af - en.x / 2 - 2, null, cl.c.a);
                } else if (gd.N == 2) {
                    cx.b().gU = cl.b;
                    cl.b.a(eq.ag, eq.af - en.x / 2 - 2, null, cl.b.a);
                } else if (!cx.t.n()) {
                    cx.b().gS = cl.b;
                    cx.b().gT = cl.c;
                    cl.b.a(en.w / 2, eq.af - en.x / 2 - 2, null, cl.b.a);
                    cl.c.a(eq.ae - en.w / 2, eq.af - en.x / 2 - 2, null, cl.c.a);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void Q(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            byte by2 = gl2.b().readByte();
            bi bi2 = bi.a(s2, (byte)0);
            if (bi2 != null && !bi2.dg) {
                bi2.cR = by2;
                if (bi2 == cx.g) {
                    cx.g.cW = gl2.b().readShort();
                    String string = fq.dc + " " + fq.da;
                    if (cx.g.cR != 0) {
                        string = fq.db + " " + fq.da;
                    }
                    cx.b().L.a = string;
                    if (by2 > 0) {
                        gq.a().c((byte)2, "");
                    }
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void a(gl gl2, byte by2, byte by3) {
        try {
            bi bi2;
            int n2;
            int n3;
            int n4;
            int n5;
            if (!db.d) {
                return;
            }
            short s2 = gl2.b().readShort();
            bi bi3 = bi.a(s2, by2);
            if (bi3 == null || bi3.dg) {
                return;
            }
            byte by4 = gl2.b().readByte();
            int n6 = gl2.b().readByte();
            if (n6 <= 0) {
                return;
            }
            t t2 = new t("ReadMessenge vec5");
            for (n5 = 0; n5 < n6; ++n5) {
                int n7;
                int n8;
                n4 = gl2.b().readShort();
                cc cc2 = new cc((short)n4, by3);
                n3 = gl2.b().readInt();
                n2 = gl2.b().readInt();
                cc2.a(n3, n2);
                if (n4 == cx.g.cP) {
                    n8 = cx.g.bE;
                    n7 = n3 / n8 * 100;
                    cx.g.a((byte)4, n7 > 20);
                }
                n8 = gl2.b().readByte();
                cc2.f = new int[n8];
                cc2.g = new int[n8];
                for (n7 = 0; n7 < n8; ++n7) {
                    cc2.f[n7] = gl2.b().readByte();
                    cc2.g[n7] = gl2.b().readInt();
                }
                bi2 = bi.a(cc2.a, by3);
                if (bi2 == null || bi2.dg) continue;
                t2.a(cc2);
            }
            n5 = gl2.b().readInt();
            n4 = gl2.b().readInt();
            byte by5 = gl2.b().readByte();
            n3 = gl2.b().readInt();
            if (s2 == cx.g.cP) {
                for (n2 = 0; n2 < t2.a(); ++n2) {
                    int n9;
                    cc cc3 = (cc)t2.a(n2);
                    bi2 = bi.a(cc3.a, by3);
                    if (bi2 == null || bi2.dg) continue;
                    int n10 = 2;
                    if (bi3 != null && !bi3.dg && (n9 = ac.a(cc3.f, bi3, bi2, cc3.g)) != -1) {
                        n10 = n9;
                    }
                    if (bi2.cP != cx.g.cP) {
                        if (cc3.c == 0) {
                            n10 = 6;
                            cx.a(fq.dd, bi2.bg, bi2.bh - bi2.bm, n10, bi2.cP);
                        } else {
                            cx.a("-" + cc3.c, bi2.bg, bi2.bh - bi2.bm, n10, bi2.cP);
                        }
                        if (n3 > 0) {
                            cx.a("-" + n3, bi2.bg, bi2.bh - bi2.bm, (int)by5, bi2.cP);
                        }
                    }
                    bi2.bD = cc3.d;
                    if (bi2.cQ != 1 || bi2.bD > 0) continue;
                    bi.a((bh)bi2, s2, ez.g(3));
                    if (bi2.ec < 0) continue;
                    bk.a(bi2.cP);
                }
            } else if (bi3 != null && !bi3.dg && t2.a() > 0) {
                bi3.dl = null;
                bi3.dp = t2;
                bi3.dF.a(bi3, t2, (int)by4, (byte)-1);
            }
            if (bi3 != null && !bi3.dg) {
                bi3.bD = n5;
                bi3.bF = n4;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void R(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            switch (by2) {
                case 0: {
                    Object object;
                    int n2;
                    byte by3;
                    String string = gl2.b().readUTF();
                    short s2 = gl2.b().readShort();
                    String string2 = gl2.b().readUTF();
                    byte by4 = gl2.b().readByte();
                    byte[] byArray = new byte[by4];
                    for (by3 = 0; by3 < byArray.length; ++by3) {
                        byArray[by3] = -1;
                    }
                    eo.a.a();
                    for (by3 = 0; by3 < by4; ++by3) {
                        n2 = gl2.b().readByte();
                        if (n2 > -1) {
                            byte by5;
                            String string3 = gl2.b().readUTF();
                            byte by6 = gl2.b().readByte();
                            byte by7 = gl2.b().readByte();
                            short s3 = gl2.b().readShort();
                            byte by8 = gl2.b().readByte();
                            byte by9 = gl2.b().readByte();
                            short s4 = gl2.b().readShort();
                            byte by10 = gl2.b().readByte();
                            byArray[by3] = by8;
                            byte by11 = gl2.b().readByte();
                            bf[] bfArray = new bf[by11];
                            for (by5 = 0; by5 < by11; ++by5) {
                                int n3 = gl2.b().readUnsignedByte();
                                int n4 = gl2.b().readInt();
                                bfArray[by5] = new bf(n3, n4);
                            }
                            by5 = gl2.b().readByte();
                            object = bg.a(n2, string3, s3, by9, by10, by6, 3, bfArray, by7, false, (short)-1, 0L, s4, (byte)0, (byte)0, 0, (byte)0, (byte)0);
                            ((bg)object).a(by5);
                            eo.a.a("" + n2, object);
                            continue;
                        }
                        byArray[by3] = -1;
                    }
                    by3 = gl2.b().readByte();
                    n2 = gl2.b().readByte();
                    object = new String[n2];
                    for (int i2 = 0; i2 < n2; ++i2) {
                        object[i2] = gl2.b().readUTF();
                    }
                    if (eq.o == null) {
                        eq.o = new eo();
                    }
                    eq.o.a(by3);
                    eq.o.aY = string;
                    eq.o.C = s2;
                    eq.o.D = string2;
                    eq.o.E = object;
                    eq.o.a(eq.b);
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void S(gl gl2) {
        try {
            Object object;
            byte by2;
            byte by3;
            int n2;
            short s4;
            byte by4;
            byte by5;
            short s5;
            short s6;
            short s7;
            byte by6;
            short s8;
            bi bi2 = new bi();
            bi2.cP = gl2.b().readShort();
            bi2.cX = gl2.b().readUTF();
            bi2.bK = gl2.b().readByte();
            bi2.co = gl2.b().readByte();
            bi2.cr = gl2.b().readByte();
            bi2.cs = gl2.b().readByte();
            bi2.bM = gl2.b().readShort();
            bi2.bD = gl2.b().readInt();
            bi2.bE = gl2.b().readInt();
            bi2.cR = gl2.b().readByte();
            bi2.cW = gl2.b().readShort();
            byte by7 = gl2.b().readByte();
            byte[] byArray = new byte[by7];
            for (s8 = 0; s8 < byArray.length; ++s8) {
                byArray[s8] = -1;
            }
            cy.c.a();
            for (s8 = 0; s8 < by7; ++s8) {
                by6 = gl2.b().readByte();
                if (by6 > -1) {
                    String string = gl2.b().readUTF();
                    s7 = gl2.b().readByte();
                    s6 = gl2.b().readByte();
                    s5 = gl2.b().readShort();
                    by5 = gl2.b().readByte();
                    by4 = gl2.b().readByte();
                    s4 = gl2.b().readShort();
                    n2 = gl2.b().readByte();
                    byArray[s8] = by5;
                    by3 = gl2.b().readByte();
                    bf[] bfArray = new bf[by3];
                    for (by2 = 0; by2 < by3; ++by2) {
                        int s3 = gl2.b().readUnsignedByte();
                        int n3 = gl2.b().readInt();
                        bfArray[by2] = new bf(s3, n3);
                    }
                    by2 = gl2.b().readByte();
                    object = bg.a(by6, string, s5, by4, n2, s7, 3, bfArray, s6, false, (short)-1, 0L, s4, (byte)0, (byte)0, 0, (byte)0, (byte)0);
                    ((bg)object).a(by2);
                    cy.c.a("" + by6, object);
                    continue;
                }
                byArray[s8] = -1;
            }
            bi2.b(byArray);
            s8 = gl2.b().readShort();
            if (s8 >= 0) {
                bi2.dm = new bb(0, s8, gl2.b().readUTF(), gl2.b().readByte());
                bi2.dm.d = gl2.b().readUTF();
            }
            if ((by6 = gl2.b().readByte()) > -1) {
                object = gl2.b().readUTF();
                byte by8 = gl2.b().readByte();
                s7 = gl2.b().readShort();
                s6 = gl2.b().readShort();
                s5 = gl2.b().readByte();
                by5 = gl2.b().readByte();
                by4 = gl2.b().readByte();
                s4 = gl2.b().readByte();
                n2 = gl2.b().readInt();
                by3 = gl2.b().readShort();
                short s9 = gl2.b().readShort();
                by2 = gl2.b().readShort();
                short s2 = gl2.b().readShort();
                short s3 = gl2.b().readShort();
                short s10 = gl2.b().readShort();
                short s11 = gl2.b().readShort();
                int n4 = gl2.b().readByte();
                bf[] bfArray = new bf[n4];
                for (int i2 = 0; i2 < n4; ++i2) {
                    int n5 = gl2.b().readUnsignedByte();
                    int n6 = gl2.b().readInt();
                    int n7 = gl2.b().readInt();
                    bfArray[i2] = new bf(n5, n6, n7);
                }
                ci ci2 = new ci(by6, (String)object, s5, s4, by8, 9, bfArray, 14, s7, s5, by4, by5);
                ci2.a(n2, by3, by2, s2, s3, s10, s9, s11, s6);
                cy.c.a("" + by6, ci2);
                byArray[5] = s5;
                cy.a = ci2;
            } else {
                cy.a = null;
            }
            cy.b = bi2;
            byte by9 = gl2.b().readByte();
            if (eq.n == null) {
                eq.n = new cy();
            }
            eq.n.a(by9);
            eq.n.a(eq.b);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void T(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            bi bi2 = bi.a(s2, by2);
            if (bi2 != null && !bi2.dg) {
                byte by3 = gl2.b().readByte();
                byte by4 = gl2.b().readByte();
                ba.a(by3, by4, bi2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void U(gl gl2) {
        try {
            s.a("nhan change Area");
            db.d = false;
            if (eq.b != eq.f) {
                eq.f.a();
            }
            cx.t();
            db.d = true;
            gd.L = gl2.b().readByte();
            cx.g.bg = gl2.b().readShort() * 24;
            cx.g.bh = gl2.b().readShort() * 24;
            cx.g.m();
            cx.g.dl = null;
            cx.g.ad();
            if (cx.h != null) {
                cx.h.bg = cx.g.bg;
                cx.h.bh = cx.g.bh;
                cx.h.aG();
            }
            eq.l();
            eq.o();
            eq.f.b = false;
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void V(gl gl2) {
        try {
            int n2;
            int n3;
            gd.M = gl2.b().readByte();
            gd.F = new int[gd.M];
            String[] stringArray = new String[gd.M];
            for (n3 = 0; n3 < gd.M; ++n3) {
                gd.F[n3] = gl2.b().readByte();
                n2 = gl2.b().readByte();
                if (n2 == 0) continue;
                gd.F[n3] = n2;
            }
            for (n3 = 0; n3 < gd.M; ++n3) {
                stringArray[n3] = gl2.b().readUTF();
            }
            eq.a(fq.aN, new en(fq.ac, -1));
            cx.aD = false;
            t t2 = new t("ReadMessenge menu4");
            for (n2 = 0; n2 < gd.M; ++n2) {
                en en2 = new en(stringArray[n2], 13, n2, (ey)cx.b());
                en2.a(dg.M, 1, gd.F[n2]);
                t2.a(en2);
            }
            eq.t.a(t2, 2, fq.dH, false, null);
            eq.l();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void W(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            bi bi2 = bi.a_(s2, by2);
            if (bi2 != null && !bi2.dg) {
                if (by2 == 1) {
                    if (bi2.cT == 4) {
                        byte by3 = gl2.b().readByte();
                        if (by3 == 0) {
                            bi2.dQ = true;
                            bi2.bq = 6;
                        } else {
                            bi2.dj = true;
                        }
                    } else if (bi2.cT == 3) {
                        byte by4 = gl2.b().readByte();
                        if (by4 == 0) {
                            bi2.dQ = true;
                            bi2.bq = 6;
                        } else {
                            bi2.dj = true;
                        }
                    } else if (bi2.cT == 2) {
                        byte by5 = gl2.b().readByte();
                        if (by5 == 1) {
                            cx.a(80, bi2.bg, bi2.bh - 70, 200, s2, (byte)1);
                            bi2.dj = true;
                            return;
                        }
                        bi2.dj = true;
                        bi.dC = null;
                    } else {
                        bi2.dj = true;
                    }
                } else if (by2 == 2) {
                    byte by6 = gl2.b().readByte();
                    if (by6 == 1) {
                        bi2.dQ = true;
                        gd.x = gd.z;
                    } else {
                        cx.a(35, bi2.bg, bi2.bh - 20);
                        bi2.dj = true;
                    }
                } else {
                    if (by2 == 0) {
                        cx.a(35, bi2.bg, bi2.bh - 20);
                    }
                    bi2.dj = true;
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void X(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            byte[] byArray = null;
            if (s2 > 0) {
                byArray = new byte[s2];
                for (int i2 = 0; i2 < byArray.length; ++i2) {
                    byArray[i2] = gl2.b().readByte();
                }
            }
            s.a("nhan k=" + by2 + "   di=" + s2);
            bl.a(by2, byArray);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void Y(gl gl2) {
        try {
            int n2 = gl2.b().readByte();
            cl.Z = new short[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                cl.Z[i2] = gl2.b().readShort();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void Z(gl gl2) {
        try {
            int n2;
            s.a("list server");
            String string = "List";
            byte by2 = gl2.b().readByte();
            string = gl2.b().readUTF();
            byte by3 = gl2.b().readByte();
            int n3 = gl2.b().readInt();
            int n4 = gl2.b().readUnsignedByte();
            t t2 = new t("ReadMessenge vec8");
            if (by2 == 3) {
                for (n2 = 0; n2 < n4; ++n2) {
                    String string2 = gl2.b().readUTF();
                    int n5 = gl2.b().readInt();
                    short s2 = gl2.b().readShort();
                    String string3 = gl2.b().readUTF();
                    String string4 = gl2.b().readUTF();
                    bb bb2 = new bb(n5, s2, string3, 122);
                    bb2.d = string2;
                    bb2.e = string4;
                    bb2.k = n3 > n4 && n2 == n4 - 1 ? n3 : n2;
                    t2.a(bb2);
                }
            } else {
                for (n2 = 0; n2 < n4; ++n2) {
                    int n6;
                    String string5 = gl2.b().readUTF();
                    byte by4 = gl2.b().readByte();
                    byte by5 = gl2.b().readByte();
                    byte by6 = gl2.b().readByte();
                    short s3 = gl2.b().readShort();
                    byte by7 = gl2.b().readByte();
                    byte[] byArray = new byte[12];
                    for (n6 = 0; n6 < byArray.length; ++n6) {
                        byArray[n6] = -1;
                    }
                    for (n6 = 0; n6 < by7; ++n6) {
                        byte by8 = gl2.b().readByte();
                        byte by9 = gl2.b().readByte();
                        byArray[by9] = by8;
                    }
                    n6 = gl2.b().readByte();
                    String string6 = gl2.b().readUTF();
                    bi bi2 = new bi(0, 0, string5, 0, 0);
                    short s4 = gl2.b().readShort();
                    if (s4 >= 0) {
                        bi2.dm = new bb(0, s4, gl2.b().readUTF(), gl2.b().readByte());
                    }
                    bi2.a((int)by4, (int)by5, (int)by6);
                    bi2.cS = (byte)n6;
                    bi2.bM = s3;
                    bi2.a(byArray);
                    bi2.cZ = string6;
                    bi2.bS = n3 > n4 && n2 == n4 - 1 ? n3 : n2;
                    t2.a(bi2);
                }
            }
            if (t2.a() == 0) {
                return;
            }
            if (by2 == 1) {
                if (n3 > n4) {
                    bi bi3 = new bi(0, 0, "...", 0, 0);
                    bi3.bS = -1;
                    t2.b(bi3, n4 - 1);
                }
            } else if (by2 == 3) {
                if (n3 > n4) {
                    bb bb3 = new bb(0, -1, "...", 122);
                    bb3.k = -1;
                    t2.b(bb3, n4 - 1);
                }
            } else if (by2 == 6 && n3 > n4) {
                bi bi4 = new bi(0, 0, "...", 0, 0);
                bi4.bS = -1;
                t2.b(bi4, n4 - 1);
            }
            da.b().b = t2;
            da.b().a(by2);
            da.b().l();
            da.b().i();
            da.b().j();
            da.b().k();
            da.b().N = string;
            da.b().O = by3;
            if (eq.b != da.b()) {
                if (eq.b.aV != da.b()) {
                    da.b().a(eq.b);
                } else {
                    da.b().a(eq.e);
                }
            } else {
                eq.l();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void aa(gl gl2) {
        try {
            cl.e = gl2.b().readInt();
            cl.i = gl2.b().readInt();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ab(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            bi bi2 = bi.a(by2, (byte)2);
            if (bi2 != null && !bi2.dg) {
                bi2.da = gl2.b().readUTF();
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ac(gl gl2) {
        try {
            String string = gl2.b().readUTF();
            String string2 = gl2.b().readUTF();
            byte by2 = gl2.b().readByte();
            if (cx.g != null && cx.g.db != 2 && cx.g.db != 4) {
                cx.g.ad();
                cx.g.dl = null;
            }
            if (by2 == 15) {
                eq.a(string, by2);
            } else if (string2.length() == 0) {
                eq.a(string);
            } else {
                eq.a(string, string2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ad(gl gl2) {
        try {
            int n2;
            int n3;
            int n4;
            int n5 = gl2.b().readUnsignedByte();
            String[] stringArray = new String[n5];
            for (n4 = 0; n4 < n5; ++n4) {
                stringArray[n4] = gl2.b().readUTF();
            }
            dm.l = stringArray;
            n4 = gl2.b().readByte();
            String[] stringArray2 = new String[n4];
            for (n3 = 0; n3 < n4; ++n3) {
                stringArray2[n3] = gl2.b().readUTF();
            }
            ej.bg = stringArray2;
            n3 = gl2.b().readByte();
            ek.bi = new String[n3];
            ek.br = new short[n3];
            ek.bq = new int[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                ek.br[n2] = gl2.b().readShort();
                bg bg2 = aw.c(ek.br[n2]);
                if (bg2 == null) continue;
                ek.bi[n2] = bg2.g;
            }
            n2 = gl2.b().readByte();
            ek.bl = new dp[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                ek.bl[i2] = new dp();
                ek.bl[i2].c = gl2.b().readByte();
                ek.bl[i2].e = gl2.b().readInt();
                ek.bl[i2].f = gl2.b().readShort();
                ek.bl[i2].g = new byte[4];
                for (int i3 = 0; i3 < 4; ++i3) {
                    ek.bl[i2].g[i3] = gl2.b().readByte();
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void ae(gl gl2) {
        try {
            byte by2;
            cl.D = by2 = gl2.b().readByte();
            cl.j = eq.au;
            cl.g = gl2.b().readShort();
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public void af(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            String string = "" + s2;
            int n2 = gl2.b().readInt();
            byte[] byArray = new byte[n2];
            gl2.b().read(byArray);
            int n3 = 0;
            if (gl2.b().available() > 0) {
                n3 = gl2.b().available();
            }
            byte[] byArray2 = new byte[1];
            if (n3 > 0) {
                byArray2 = new byte[n3];
                gl2.b().read(byArray2);
            }
            if (by2 < 100) {
                p p2 = p.a(byArray, 0, 0, string);
                if (by2 < 50) {
                    fj fj2 = (fj)am.a.a(by2 + "_" + s2);
                    if (fj2 == null) {
                        fj2 = new fj(p2, byArray2);
                        am.a.a(by2 + "_" + s2, fj2);
                    } else {
                        fj2.a = p2;
                        fj2.g = byArray2;
                    }
                } else {
                    fj fj3 = (fj)ez.a.a(by2 - 50 + "_" + s2);
                    if (fj3 == null) {
                        fj3 = new fj(p2, byArray2);
                        ez.a.a(by2 - 50 + "_" + s2, fj3);
                    } else {
                        fj3.a = p2;
                        fj3.g = byArray2;
                    }
                }
            } else if (by2 == 110) {
                es es2 = (es)es.a.a("" + s2);
                if (es2 != null) {
                    es2.c = eq.au;
                    es2.e = p.a(byArray, 0, 0, string);
                }
            } else if (by2 == 111) {
                w w2;
                et et2 = (et)et.a.a("" + s2);
                if (et2 != null) {
                    et2.b = eq.au;
                    et2.d = p.a(byArray, 0, 0, string);
                }
                if ((w2 = (w)x.t.a("" + s2)) != null) {
                    ez.a("data_eff" + s2, byArray2);
                    w2.c = eq.au;
                    w2.a(byArray2);
                }
            } else if (by2 == 112) {
                ar ar2;
                av av2 = (av)at.d.a("" + (s2 + at.a));
                if (av2 != null) {
                    av2.c = eq.au;
                    av2.a = p.a(byArray, 0, 0, string);
                }
                if ((ar2 = (ar)ao.z.a("" + (s2 + at.a))) != null) {
                    ar2.b = eq.au;
                    ar2.a(byArray2);
                }
            } else if (by2 == 113) {
                ao ao2;
                av av3 = (av)at.d.a("" + (s2 + at.a));
                if (av3 != null) {
                    av3.c = eq.au;
                    av3.a = p.a(byArray, 0, 0, string);
                }
                if ((ao2 = bi.l(s2)) != null) {
                    ao2.a(byArray2);
                }
            }
            ++dy.aI;
        }
        catch (Exception exception) {
            s.b("loi ne " + exception.toString());
        }
    }

    public void ag(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            if (by2 != 100) {
                if (by2 == 4) {
                    int n2;
                    short s2 = gl2.b().readShort();
                    byte[] byArray = new byte[s2];
                    for (n2 = 0; n2 < byArray.length; ++n2) {
                        byArray[n2] = gl2.b().readByte();
                    }
                    n2 = gl2.b().readShort();
                    int n3 = gl2.b().readByte();
                    for (int i2 = 0; i2 < n3; ++i2) {
                        byte by3;
                        short s3 = gl2.b().readShort();
                        bi bi2 = cx.a(s3, by3 = gl2.b().readByte());
                        if (bi2 == null) continue;
                        x x2 = new x(n2, bi2.bg, bi2.bh, byArray);
                        cx.ak.a(x2);
                    }
                } else if (by2 == 3) {
                    short s4 = gl2.b().readShort();
                    byte by4 = gl2.b().readByte();
                    int n4 = gl2.b().readUnsignedByte();
                    bi bi3 = bi.a(s4, by4);
                    if (bi3 != null) {
                        bi3.s(n4);
                    }
                } else if (by2 == 101) {
                    short s5 = gl2.b().readShort();
                    for (int i3 = 0; i3 < gd.k.a(); ++i3) {
                        ew ew2 = (ew)gd.k.a(i3);
                        if (ew2 == null || ew2.L != s5) continue;
                        gd.k.d(ew2);
                    }
                } else {
                    int n5;
                    short s6 = gl2.b().readShort();
                    byte[] byArray = new byte[s6];
                    for (n5 = 0; n5 < byArray.length; ++n5) {
                        byArray[n5] = gl2.b().readByte();
                    }
                    n5 = gl2.b().readByte();
                    byte by5 = gl2.b().readByte();
                    int n6 = gl2.b().readUnsignedByte();
                    switch (by2) {
                        case 0: {
                            short s7 = gl2.b().readShort();
                            byte by6 = gl2.b().readByte();
                            byte by7 = gl2.b().readByte();
                            short s8 = gl2.b().readShort();
                            byte by8 = gl2.b().readByte();
                            long l2 = (long)(s8 * 1000) + s.a();
                            bi bi4 = bi.a(s7, by6);
                            if (bi4 == null) break;
                            bi4.a(n6, bi4.bg, bi4.bh, 0, 0, 0, 0, byArray, by7, l2, by8, n5, by5);
                            break;
                        }
                        case 1: {
                            Object object;
                            short s9 = gl2.b().readShort();
                            short s10 = gl2.b().readShort();
                            byte by9 = gl2.b().readByte();
                            byte by10 = gl2.b().readByte();
                            short s11 = gl2.b().readShort();
                            short s12 = gl2.b().readShort();
                            byte by11 = gl2.b().readByte();
                            if (by10 != 0 && s11 != 0 && (object = bi.a(s11, by11)) != null) {
                                ((bi)object).bm = by10;
                            }
                            if (by9 == 3) {
                                object = new x(n6, s9, s10, 0, 0, by9, 5, byArray, s12);
                                cx.ak.a(object);
                                break;
                            }
                            if (by11 == 1) {
                                for (int i4 = 0; i4 < gd.k.a(); ++i4) {
                                    ew ew3 = (ew)gd.k.a(i4);
                                    if (ew3 == null || ew3.L != s11) continue;
                                    return;
                                }
                                x x3 = new x(n6, s9, s10, 0, 0, by9, 0, byArray);
                                x3.b(s11);
                                gd.k.a(x3);
                                eq.u.a(s9, s10, n5, by5);
                                ez.b(gd.k);
                                break;
                            }
                            object = new x(n6, s9, s10, 0, 0, by9, 0, byArray);
                            ((x)object).b(s11);
                            gd.k.a(object);
                            eq.u.a(s9, s10, n5, by5);
                            ez.b(gd.k);
                            break;
                        }
                        case 2: {
                            short s13 = gl2.b().readShort();
                            byte by12 = gl2.b().readByte();
                            byte by13 = gl2.b().readByte();
                            int n7 = gl2.b().readInt();
                            if (by13 == 17) {
                                if (n7 < 0) {
                                    cx.g.a(n6, byArray, n5, by5);
                                    break;
                                }
                                if (n7 <= 0) break;
                                long l3 = (long)n7 + s.a();
                                cx.g.a(n6, byArray, n5, (int)by5, l3, by13);
                                break;
                            }
                            bi bi5 = bi.a(s13, by12);
                            if (bi5 == null) break;
                            if (n7 < 0) {
                                bi5.a(n6, byArray, n5, (int)by5);
                                break;
                            }
                            if (n7 > 0) {
                                long l4 = (long)n7 + s.a();
                                bi5.a(n6, byArray, n5, (int)by5, l4, by13);
                                break;
                            }
                            bi5.b(n6, byArray, n5, by5, 0L, by13);
                        }
                    }
                }
            } else if (by2 == 100) {
                bi bi6;
                short s14 = gl2.b().readShort();
                int n8 = gl2.b().readUnsignedByte();
                byte by14 = gl2.b().readByte();
                byte by15 = gl2.b().readByte();
                if ((by14 == 0 || by14 == 1) && (bi6 = bi.a(s14, by14)) != null) {
                    if (by15 == 0) {
                        for (int i5 = 0; i5 < bi6.dV.a(); ++i5) {
                            x x4 = (x)bi6.dV.a(i5);
                            if (x4 == null || x4.E != n8) continue;
                            bi6.dV.d(x4);
                        }
                    } else if (by15 == 1) {
                        for (int i6 = 0; i6 < bi6.dW.a(); ++i6) {
                            x x5 = (x)bi6.dW.a(i6);
                            if (x5 == null || x5.E != n8) continue;
                            bi6.dW.d(x5);
                        }
                    }
                }
            }
        }
        catch (Exception exception) {
            s.b("loadImageDataAutoEff loi  " + exception.toString());
        }
    }

    public void ah(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            int n2 = gl2.b().readByte();
            String[] stringArray = new String[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                stringArray[i2] = gl2.b().readUTF();
            }
            String string = gl2.b().readUTF();
            String string2 = gl2.b().readUTF();
            if (s2 == 1) {
                eq.l();
                eq.a(stringArray, new en(string, 0), s2, (short)-1, string2);
            } else if (s.h()) {
                t t2 = new t("ReadMessenge vec9");
                for (int i3 = 0; i3 < TemMidlet.google_listGems.length; ++i3) {
                    en en2 = new en(TemMidlet.google_listGems[i3], 20, i3, (ey)this);
                    en2.a(ey.hD, 1, 1);
                    t2.a(en2);
                }
                eq.t.a(t2, 2, fq.ev, false, null);
            } else if (TemMidlet.currentIAPStore == 2) {
                t t3 = new t("ReadMessenge vec9");
                for (int i4 = 0; i4 < TemMidlet.google_listGems.length; ++i4) {
                    en en3 = new en(TemMidlet.google_listGems[i4], 20, i4, (ey)this);
                    en3.a(ey.hD, 1, 1);
                    t3.a(en3);
                }
                eq.t.a(t3, 2, fq.ev, false, null);
            } else if (TemMidlet.currentIAPStore == 1) {
                t t4 = new t("ReadMessenge vec10");
                for (int i5 = 0; i5 < TemMidlet.listGems.length; ++i5) {
                    en en4 = new en(TemMidlet.listGems[i5], 20, i5, (ey)this);
                    en4.a(ey.hD, 1, 1);
                    t4.a(en4);
                }
                eq.t.a(t4, 2, fq.ev, false, null);
            } else if (TemMidlet.currentIAPStore == 0) {
                eq.l();
                eq.a(stringArray, new en(string, 0), s2, (short)-1, string2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ai(gl gl2) {
        try {
            if (eq.O != -1) {
                TemMidlet.delRMS();
            }
            byte by2 = gl2.b().readByte();
            byte[] byArray = new byte[]{by2};
            ez.a("isIndexRes", byArray);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aj(gl gl2) {
        this.a(gl2, aw.aj, (byte)9);
    }

    private ci aU(gl gl2) {
        try {
            int n2 = 9;
            int n3 = 14;
            String string = gl2.b().readUTF();
            byte by2 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            short s3 = gl2.b().readShort();
            short s4 = gl2.b().readShort();
            byte by3 = gl2.b().readByte();
            byte by4 = gl2.b().readByte();
            byte by5 = gl2.b().readByte();
            byte by6 = gl2.b().readByte();
            int n4 = gl2.b().readInt();
            short s5 = gl2.b().readShort();
            short s6 = gl2.b().readShort();
            short s7 = gl2.b().readShort();
            short s8 = gl2.b().readShort();
            short s9 = gl2.b().readShort();
            short s10 = gl2.b().readShort();
            short s11 = gl2.b().readShort();
            int n5 = gl2.b().readByte();
            bf[] bfArray = new bf[n5];
            for (int i2 = 0; i2 < n5; ++i2) {
                int n6 = gl2.b().readUnsignedByte();
                int n7 = gl2.b().readInt();
                int n8 = gl2.b().readInt();
                bfArray[i2] = new bf(n6, n7, n8);
            }
            ci ci2 = new ci(s2, string, by3, by6, by2, n2, bfArray, n3, s3, by3, by5, by4);
            ci2.a(n4, s5, s7, s8, s9, s10, s6, s11, s4);
            return ci2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    private bg aV(gl gl2) {
        try {
            int n2;
            int n3 = 3;
            String string = gl2.b().readUTF();
            byte by3 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            byte by4 = gl2.b().readByte();
            short s3 = gl2.b().readShort();
            byte by5 = gl2.b().readByte();
            short s4 = gl2.b().readShort();
            byte by6 = gl2.b().readByte();
            byte by7 = gl2.b().readByte();
            byte by8 = gl2.b().readByte();
            int n4 = gl2.b().readByte();
            bf[] bfArray = new bf[n4];
            for (n2 = 0; n2 < n4; ++n2) {
                int by2 = gl2.b().readUnsignedByte();
                int bg2 = gl2.b().readInt();
                bfArray[n2] = new bf(by2, bg2);
            }
            n2 = gl2.b().readInt();
            byte by2 = gl2.b().readByte();
            bg bg2 = new bg(s2, string, s3, by5, by6, by3, n3, bfArray, by4, false, -1, 0L, s4, by7, by8, n2, 0, by2);
            return bg2;
        }
        catch (Exception exception) {
            return null;
        }
    }

    public void ak(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            byte by3 = gl2.b().readByte();
            byte by4 = gl2.b().readByte();
            byte by5 = 0;
            t t2 = aw.ak;
            if (by3 == 0) {
                fl.a(by4, t2);
                if (by4 == 3) {
                    by5 = gl2.b().readByte();
                    int n2 = gl2.b().readByte();
                    for (int i2 = 0; i2 < n2; ++i2) {
                        bg bg2 = this.aV(gl2);
                        t2.a(bg2);
                    }
                } else if (by4 == 9) {
                    ci ci2;
                    int n3;
                    by5 = gl2.b().readByte();
                    int n4 = gl2.b().readByte();
                    for (n3 = 0; n3 < n4; ++n3) {
                        ci2 = this.aU(gl2);
                        t2.a(ci2);
                    }
                    if (cx.al) {
                        for (n3 = 0; n3 < aw.ak.a(); ++n3) {
                            ci2 = (ci)t2.a(n3);
                            cg cg2 = (cg)bi.a(ci2.V, (byte)9);
                            if (eq.y != null && eq.y.z == 14 && dy.aM == 0) {
                                s.a(" Id item pet in MsgDialog = " + dy.aL.V);
                                if (dy.aL.V == ci2.V) {
                                    dy.aL = ci2;
                                }
                            }
                            if (cg2 != null) continue;
                            cg cg3 = cg.a((short)ci2.aD, ci2.V, ci2.aC, ci2.aB);
                            cx.a(cg3);
                        }
                    }
                }
            } else if (by3 == 1) {
                if (by4 == 3) {
                    by5 = gl2.b().readByte();
                    bg bg3 = this.aV(gl2);
                    aw aw2 = aw.a(by5, (short)bg3.V, t2);
                    if (aw2 == null) {
                        t2.a(bg3);
                    } else {
                        t2.a(bg3, t2.c(aw2));
                    }
                } else if (by4 == 9) {
                    by5 = gl2.b().readByte();
                    ci ci3 = this.aU(gl2);
                    aw aw3 = aw.a(by5, (short)ci3.V, t2);
                    if (aw3 == null) {
                        t2.a(ci3);
                    } else {
                        t2.a(ci3, t2.c(aw3));
                    }
                    if (cx.al) {
                        cg cg4 = cg.a((short)ci3.aD, ci3.V, ci3.aC, ci3.aB);
                        cx.a(cg4);
                    }
                }
            } else if (by3 == 2) {
                cg cg5;
                ci ci4;
                short s2;
                by5 = gl2.b().readByte();
                aw aw4 = aw.a(by5, s2 = gl2.b().readShort(), t2);
                if (aw4 != null) {
                    t2.d(aw4);
                }
                if ((ci4 = (ci)aw4) != null && ci4.aD >= 0 && (cg5 = (cg)bi.a_(ci4.V, 9)) != null) {
                    cx.k.d(cg5);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void al(gl gl2) {
        try {
            eq.l();
            this.a = gl2.b().readShort();
            this.b = gl2.b().readByte();
            String string = gl2.b().readUTF();
            t t2 = new t("ReadMessenge vec4");
            t2.a(new en("Ok", 2, 1, (ey)this));
            t2.a(new en(fq.aC, 2, 0, (ey)this));
            eq.a(string, t2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void a(gl gl2, t t2, byte by2) {
        block56: {
            try {
                byte by3;
                byte by4;
                byte by5;
                block57: {
                    block59: {
                        int n2;
                        block58: {
                            s.a("<<<<<<<<< update inventory >>>>>>>>>>>>");
                            fl.e = false;
                            if (by2 == 9) {
                                cl.B = gl2.b().readByte();
                            }
                            by5 = gl2.b().readByte();
                            by4 = gl2.b().readByte();
                            if (by2 == 0) {
                                long l2 = gl2.b().readLong();
                                n2 = gl2.b().readInt();
                                cx.g.bR = l2;
                                cx.g.bQ = n2;
                            }
                            by3 = 0;
                            if (by5 == 0) {
                                fl.a(by4, t2);
                                if (by4 == 4) {
                                    by3 = gl2.b().readByte();
                                    byte by6 = gl2.b().readByte();
                                    for (n2 = 0; n2 < by6; ++n2) {
                                        short s2 = gl2.b().readShort();
                                        short s3 = gl2.b().readShort();
                                        byte by7 = gl2.b().readByte();
                                        byte by8 = gl2.b().readByte();
                                        fl fl2 = (fl)fl.W.a("" + s2);
                                        s.a("content=" + fl2.p);
                                        bg bg2 = new bg(s2, fl2.b, fl2.c, fl2.p, s3, by3, fl2.n, fl2.o, fl2.m, by7, by8);
                                        t2.a(bg2);
                                    }
                                    if (by2 == 0) {
                                        bg.a((byte)1, false);
                                        bg.a((byte)0, false);
                                    }
                                } else if (by4 == 3) {
                                    by3 = gl2.b().readByte();
                                    byte by9 = gl2.b().readByte();
                                    s.a("size item=" + by9);
                                    for (n2 = 0; n2 < by9; ++n2) {
                                        int n3;
                                        byte by10;
                                        int n4;
                                        String string = gl2.b().readUTF();
                                        byte by11 = gl2.b().readByte();
                                        short s4 = gl2.b().readShort();
                                        byte by12 = gl2.b().readByte();
                                        short s5 = gl2.b().readShort();
                                        byte by13 = gl2.b().readByte();
                                        short s6 = gl2.b().readShort();
                                        byte by14 = gl2.b().readByte();
                                        byte by15 = gl2.b().readByte();
                                        byte by16 = gl2.b().readByte();
                                        int n5 = gl2.b().readByte();
                                        bf[] bfArray = new bf[n5];
                                        for (n4 = 0; n4 < n5; ++n4) {
                                            by10 = gl2.b().readUnsignedByte();
                                            n3 = gl2.b().readInt();
                                            bfArray[n4] = new bf(by10, n3);
                                        }
                                        n4 = gl2.b().readInt();
                                        by10 = gl2.b().readByte();
                                        n3 = gl2.b().readByte();
                                        int n6 = -1;
                                        String string2 = "-1";
                                        if (n3 == 1) {
                                            n6 = gl2.b().readInt();
                                            string2 = gl2.b().readUTF();
                                        }
                                        byte by17 = gl2.b().readByte();
                                        bg bg3 = null;
                                        bg3 = new bg(s4, string, s5, by13, by14, by11, by3, bfArray, by12, false, -1, 0L, s6, by15, by16, n4, 0, by10, n6, Long.parseLong(string2));
                                        bg3.b(by17);
                                        t2.a(bg3);
                                    }
                                } else if (by4 == 5) {
                                    by3 = gl2.b().readByte();
                                    byte by18 = gl2.b().readByte();
                                    s.a("size item quest=" + by18);
                                    for (n2 = 0; n2 < by18; ++n2) {
                                        short s7 = gl2.b().readShort();
                                        String string = gl2.b().readUTF();
                                        short s8 = gl2.b().readShort();
                                        String string3 = fq.eK;
                                        byte by19 = gl2.b().readByte();
                                        byte by20 = gl2.b().readByte();
                                        bg bg4 = new bg(s7, string, (int)s8, string3, by19, by20);
                                        t2.a(bg4);
                                    }
                                } else if (by4 == 7) {
                                    by3 = gl2.b().readByte();
                                    byte by21 = gl2.b().readByte();
                                    s.a("size material=" + by21);
                                    for (n2 = 0; n2 < by21; ++n2) {
                                        bg bg5;
                                        short s9 = gl2.b().readShort();
                                        short s10 = gl2.b().readShort();
                                        byte by22 = gl2.b().readByte();
                                        byte by23 = gl2.b().readByte();
                                        bg bg6 = aw.c(s9);
                                        if (bg6 != null) {
                                            bg5 = bg.b(s9, bg6.g, bg6.t, 7, bg6.q, bg6.Z, bg6.h, bg6.Y, bg6.B, s10, by22, by23);
                                            t2.a(bg5);
                                            continue;
                                        }
                                        bg5 = new bg();
                                        bg5.V = s9;
                                        bg5.N = s10;
                                        bg5.y = by22;
                                        bg5.z = by23;
                                        bg5.u = 7;
                                        aw.d(s9);
                                        t2.a(bg5);
                                    }
                                }
                                if (by2 == 0 && by4 != 3) {
                                    el.bA = true;
                                }
                                break block56;
                            }
                            if (by5 != 1) break block57;
                            if (by4 != 4) break block58;
                            by3 = gl2.b().readByte();
                            short s11 = gl2.b().readShort();
                            n2 = gl2.b().readShort();
                            byte by24 = gl2.b().readByte();
                            byte by25 = gl2.b().readByte();
                            aw aw2 = aw.a(by3, s11, t2);
                            if (aw2 != null) {
                                aw2.N = n2;
                                aw2.y = by24;
                                aw2.z = by25;
                            } else {
                                fl fl3 = (fl)fl.W.a("" + s11);
                                bg bg7 = new bg(s11, fl3.b, fl3.c, fl3.p, n2, by3, fl3.n, fl3.o, fl3.m, by24, by25);
                                t2.a(bg7);
                            }
                            if (by2 != 0) break block59;
                            bg.a((byte)1, false);
                            bg.a((byte)0, false);
                            if (!cx.s.c_(1, 5)) break block59;
                            ++cx.s.b;
                            cx.s.e();
                            break block59;
                        }
                        if (by4 == 3) {
                            int n7;
                            by3 = gl2.b().readByte();
                            String string = gl2.b().readUTF();
                            n2 = gl2.b().readByte();
                            short s12 = gl2.b().readShort();
                            aw aw3 = aw.a(by3, s12, t2);
                            byte by26 = gl2.b().readByte();
                            short s13 = gl2.b().readShort();
                            byte by27 = gl2.b().readByte();
                            short s14 = gl2.b().readShort();
                            byte by28 = gl2.b().readByte();
                            byte by29 = gl2.b().readByte();
                            byte by30 = gl2.b().readByte();
                            int n8 = gl2.b().readByte();
                            bf[] bfArray = new bf[n8];
                            for (n7 = 0; n7 < n8; ++n7) {
                                bfArray[n7] = new bf(gl2.b().readUnsignedByte(), gl2.b().readInt());
                            }
                            n7 = gl2.b().readInt();
                            byte by31 = gl2.b().readByte();
                            byte by32 = gl2.b().readByte();
                            int n9 = -1;
                            String string4 = "-1";
                            if (by32 == 1) {
                                n9 = gl2.b().readInt();
                                string4 = gl2.b().readUTF();
                            }
                            byte by33 = gl2.b().readByte();
                            bg bg8 = bg.a(s12, string, s13, by27, by28, n2, by3, bfArray, by26, false, (short)-1, 0L, s14, by29, by30, n7, (byte)0, by31, n9, Long.parseLong(string4));
                            bg8.b(by33);
                            if (aw3 == null) {
                                t2.a(bg8);
                            } else {
                                t2.a(bg8, t2.c(aw3));
                            }
                        } else if (by4 == 9) {
                            by3 = gl2.b().readByte();
                            ci ci2 = this.aU(gl2);
                            aw aw4 = aw.a(by3, (short)ci2.V, t2);
                            if (aw4 == null) {
                                t2.a(ci2);
                            } else {
                                s.a("replace pet");
                                t2.a(ci2, t2.c(aw4));
                            }
                        } else if (by4 == 5) {
                            by3 = gl2.b().readByte();
                            short s15 = gl2.b().readShort();
                            String string = gl2.b().readUTF();
                            short s16 = gl2.b().readShort();
                            String string5 = fq.eK;
                            byte by34 = gl2.b().readByte();
                            byte by35 = gl2.b().readByte();
                            aw aw5 = aw.a(by3, s15, t2);
                            if (aw5 == null) {
                                bg bg9 = new bg(s15, string, (int)s16, string5, by34, by35);
                                t2.a(bg9);
                            } else {
                                aw5.N = s16;
                                aw5.y = by34;
                                aw5.z = by35;
                            }
                        } else if (by4 == 7) {
                            bg bg10;
                            by3 = gl2.b().readByte();
                            short s17 = gl2.b().readShort();
                            n2 = gl2.b().readShort();
                            byte by36 = gl2.b().readByte();
                            byte by37 = gl2.b().readByte();
                            aw aw6 = aw.a(by3, s17, t2);
                            if (aw6 != null) {
                                aw6.N = n2;
                                aw6.y = by36;
                                aw6.z = by37;
                            } else {
                                bg bg11 = aw.c(s17);
                                if (bg11 != null) {
                                    aw6 = bg.b(s17, bg11.g, bg11.t, 7, bg11.q, bg11.Z, bg11.h, bg11.z, bg11.B, (short)n2, by36, by37);
                                    t2.a(aw6);
                                } else {
                                    bg10 = new bg();
                                    bg10.V = s17;
                                    bg10.N = n2;
                                    bg10.y = by36;
                                    bg10.z = by37;
                                    bg10.u = 7;
                                    aw.d(s17);
                                    t2.a(bg10);
                                }
                            }
                            if (by2 == 0) {
                                for (int i2 = 0; i2 < ek.br.length; ++i2) {
                                    aw aw7;
                                    bg10 = aw.c(ek.br[i2]);
                                    int n10 = 0;
                                    if (bg10 != null && (aw7 = aw.a(bg10.u, (short)bg10.V)) != null) {
                                        n10 = aw7.N;
                                    }
                                    ek.bq[i2] = n10;
                                }
                            }
                        }
                    }
                    if (by2 == 0) {
                        if (cx.s.a == 1 && cx.s.b == 5) {
                            ++cx.s.b;
                            cx.s.e();
                        }
                        if (by4 != 3) {
                            el.bA = true;
                        }
                    }
                    break block56;
                }
                if (by5 == 2) {
                    short s18;
                    by3 = gl2.b().readByte();
                    aw aw8 = aw.a(by3, s18 = gl2.b().readShort(), t2);
                    if (aw8 != null) {
                        t2.d(aw8);
                    }
                    if (by2 == 0) {
                        if (by4 == 4) {
                            bg.a((byte)1, false);
                            bg.a((byte)0, false);
                        } else if (by4 == 7 && by2 == 0) {
                            for (int i3 = 0; i3 < ek.br.length; ++i3) {
                                aw aw9;
                                bg bg12 = aw.c(ek.br[i3]);
                                int n11 = 0;
                                if (bg12 != null && (aw9 = aw.a(bg12.u, (short)bg12.V)) != null) {
                                    n11 = aw9.N;
                                }
                                ek.bq[i3] = n11;
                            }
                        }
                    }
                }
            }
            catch (Exception exception) {
                exception.printStackTrace();
            }
        }
        fl.e = true;
        dw.aC = 0;
    }

    public void am(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            if (by2 == 0) {
                short s2 = gl2.b().readShort();
                byte by3 = gl2.b().readByte();
                if (by3 == 3) {
                    aw aw2 = aw.a((int)by3, s2);
                    if (aw2 != null && ek.bC == 0) {
                        ek.bm = bg.a(s2, aw2.i, aw2.t, aw2.A, aw2.U, aw2.T, by3, aw2.j, aw2.ab, false, aw2.v, aw2.q, (short)aw2.ac, aw2.y, aw2.z, 0, (byte)0, (byte)0);
                    }
                } else {
                    ek.bE = true;
                }
                ek.bB = ek.bC == 0 ? (ek.bA = gl2.b().readUTF()) : gl2.b().readUTF();
            } else if (by2 == 1) {
                byte by4 = gl2.b().readByte();
                if (by4 == 3) {
                    ek.bm = null;
                } else {
                    ek.bE = false;
                }
                ek.bB = ek.bC == 0 ? (ek.bA = gl2.b().readUTF()) : gl2.b().readUTF();
            } else if (by2 == 2) {
                eq.l();
                ek.bC = 1;
                ek.bD = gl2.b().readByte();
                ek.bO = gl2.b().readUTF();
                s.c("thanh cong hay that bai=" + ek.bD);
            } else if (by2 == 3) {
                eq.l();
                String string = gl2.b().readUTF();
                eq.t.a(null, string, fm.H, (byte)2, false, 0);
            } else if (by2 == 4) {
                short s3 = gl2.b().readShort();
                short s4 = gl2.b().readShort();
                String string = gl2.b().readUTF();
                byte by5 = gl2.b().readByte();
                aw aw3 = aw.a((int)by5, s3);
                if (aw3 != null) {
                    short s5;
                    bg bg2;
                    ek.bm = bg.a(s3, aw3.i, aw3.t, aw3.A, aw3.U, aw3.T, by5, aw3.j, aw3.ab, false, aw3.v, aw3.q, (short)aw3.ac, aw3.y, aw3.z, 0, (byte)0, (byte)0);
                    ek.bm.az = null;
                    ek.bm.L = s.a(string, "|");
                    bg bg3 = aw.c(ek.bm.V);
                    if (bg3 != null) {
                        ek.bm.g = bg3.g;
                    }
                    if ((bg2 = aw.c(s5 = s4)) != null) {
                        if (bg2.k()) {
                            ek.bm.az = bg2.m();
                        }
                    } else {
                        bg bg4 = new bg();
                        bg4.V = s5;
                        bg4.u = 7;
                        ek.bm.az = bg4;
                    }
                }
            } else if (by2 == 5) {
                eq.l();
                ek.bC = 1;
                ek.bD = gl2.b().readByte();
                ek.bO = gl2.b().readUTF();
            } else if (by2 == 6) {
                ek.bm = null;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void an(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            if (by2 == 0) {
                short s2 = gl2.b().readShort();
                byte by3 = gl2.b().readByte();
                aw aw2 = aw.a(3, s2);
                if (aw2 != null) {
                    if (by3 == 1) {
                        ek.bn = bg.a(s2, aw2.i, aw2.t, aw2.A, aw2.U, aw2.T, 3, aw2.j, aw2.ab, false, aw2.v, aw2.q, (short)aw2.ac, aw2.y, aw2.z, 0, (byte)0, (byte)0);
                    } else if (by3 == 0) {
                        ek.bo = bg.a(s2, aw2.i, aw2.t, aw2.A, aw2.U, aw2.T, 3, aw2.j, aw2.ab, false, aw2.v, aw2.q, (short)aw2.ac, aw2.y, aw2.z, 0, (byte)0, (byte)0);
                    }
                } else {
                    s.a("k le no null=");
                }
            } else if (by2 == 1) {
                eq.l();
                short s3 = gl2.b().readShort();
                if (ek.bn == null || ek.bo == null) {
                    return;
                }
                t t2 = new t("ReadMessenge menu3");
                t2.a(new en(fq.gi, 4, this));
                eq.t.a(t2, fq.gj + ek.bn.g + fq.gk + ek.bo.g + "? " + fq.gh + ": " + s3 + " " + fq.cm + ".", fm.H, (byte)2, false, 0);
            } else if (by2 == 2) {
                eq.l();
                ek.bO = gl2.b().readUTF();
                ek.bC = 1;
            } else if (by2 == 3) {
                eq.l();
                String string = gl2.b().readUTF();
                eq.t.a(null, string, fm.H, (byte)2, false, 0);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ao(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            if (by2 == 0) {
                String string = gl2.b().readUTF();
                short s2 = gl2.b().readShort();
                eq.j.a(string, (byte)4, fq.fq, s2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ap(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            bi bi2 = bi.a(by2, (byte)2);
            if (bi2 == null || bi2.dg) {
                return;
            }
            String string = gl2.b().readUTF();
            bi.cM = m.a(string, "\b");
            bi.cN = 0;
            t t2 = new t("ReadMessenge menu2");
            en en2 = new en(fq.af, 3, by2, (ey)this);
            t2.a(en2);
            eq.t.a(t2, bi.cM[0], (int)by2, (byte)2, false, 2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aq(gl gl2) {
        block36: {
            try {
                byte by2 = gl2.b().readByte();
                String string = "";
                String string2 = "";
                long l2 = 0L;
                int n2 = 0;
                byte by3 = 122;
                short s2 = 0;
                block1 : switch (by2) {
                    case 10: {
                        string = gl2.b().readUTF();
                        eq.j.a(string, (byte)5, fq.fz, 0);
                        break;
                    }
                    case 14: {
                        string = gl2.b().readUTF();
                        short s3 = gl2.b().readShort();
                        by3 = gl2.b().readByte();
                        l2 = gl2.b().readLong();
                        n2 = gl2.b().readInt();
                        eq.a(fq.fO + ": " + string + " " + fq.ai + s3 + "\n" + fq.fP + bb.a(by3) + "\n" + fq.fF + fq.cl + ": " + l2 + "\n" + fq.fF + fq.cm + ": " + n2);
                        break;
                    }
                    case 15: {
                        byte by4 = gl2.b().readByte();
                        byte by5 = gl2.b().readByte();
                        if (by5 == 0) {
                            int n3 = gl2.b().readInt();
                            s2 = gl2.b().readShort();
                            string2 = gl2.b().readUTF();
                            string = gl2.b().readUTF();
                            short s4 = gl2.b().readShort();
                            short s5 = gl2.b().readShort();
                            short s6 = gl2.b().readShort();
                            short s7 = gl2.b().readShort();
                            short s8 = gl2.b().readShort();
                            String string3 = gl2.b().readUTF();
                            String string4 = gl2.b().readUTF();
                            String string5 = gl2.b().readUTF();
                            l2 = gl2.b().readLong();
                            n2 = gl2.b().readInt();
                            byte by6 = gl2.b().readByte();
                            bn[] bnArray = null;
                            if (by6 > 0) {
                                bnArray = new bn[by6];
                                for (int i2 = 0; i2 < bnArray.length; ++i2) {
                                    bnArray[i2] = new bn(gl2.b().readByte(), gl2.b().readByte(), gl2.b().readUTF());
                                }
                            }
                            if (by4 == 0) {
                                if (cx.g.dm == null) {
                                    cx.g.dm = new bb(n3, s2, string2, 122);
                                }
                                cx.g.dm.a(string, s4, s5, s6, s7, s8, string4, string5, string3, l2, n2, bnArray);
                                if (eq.p == null) {
                                    eq.p = new cu();
                                }
                                eq.p.a(cx.g.dm, by4);
                                eq.p.a(eq.b);
                            } else {
                                bb bb2 = new bb(n3, s2, string2, 122);
                                bb2.a(string, s4, s5, s6, s7, s8, string4, string5, string3, l2, n2, bnArray);
                                if (eq.p == null) {
                                    eq.p = new cu();
                                }
                                eq.p.a(bb2, by4);
                                eq.p.a(eq.b);
                            }
                            eq.l();
                            break;
                        }
                        if (by5 == 1) {
                            if (cx.g.dm == null) break;
                            cx.g.dm.n = gl2.b().readLong();
                            cx.g.dm.l = gl2.b().readInt();
                            break;
                        }
                        if (by5 == 2) {
                            if (cx.g.dm == null) break;
                            cx.g.dm.g = gl2.b().readUTF();
                            cu.a = true;
                            break;
                        }
                        if (by5 != 3 || cx.g.dm == null) break;
                        cx.g.dm.e = gl2.b().readUTF();
                        cu.a = true;
                        break;
                    }
                    case 19: {
                        short s9 = gl2.b().readShort();
                        String string6 = gl2.b().readUTF();
                        int n4 = gl2.b().readInt();
                        if (n4 != -1) {
                            string = gl2.b().readUTF();
                            string2 = gl2.b().readUTF();
                            s2 = gl2.b().readShort();
                            by3 = gl2.b().readByte();
                        }
                        bi bi2 = null;
                        if (s9 != 32000 && (bi2 = bi.a(s9, (byte)0)) != null) {
                            if (n4 == -1) {
                                if (bi2.dm != null) {
                                    bi2.dm.W = true;
                                }
                            } else if (bi2.dm == null) {
                                bi2.dm = new bb(n4, s2, string2, by3);
                            } else {
                                bi2.dm.b = n4;
                                bi2.dm.a = s2;
                                bi2.dm.c = string2.toUpperCase();
                                bi2.dm.o = by3;
                            }
                        }
                        if (eq.b != da.b() || da.b().P != 4) break;
                        for (int i3 = 0; i3 < da.b().b.a(); ++i3) {
                            bi bi3 = (bi)da.b().b.a(i3);
                            if (bi3.cX.compareTo(string6) != 0) continue;
                            if (bi3.dm != null) {
                                if (n4 == -1) {
                                    bi3.dm.o = (byte)121;
                                    break block1;
                                }
                                bi3.dm.o = by3;
                                break block1;
                            }
                            break block36;
                        }
                        break;
                    }
                    case 20: {
                        String string7 = gl2.b().readUTF();
                        eq.a(string7);
                        break;
                    }
                    case 21: {
                        byte by7 = gl2.b().readByte();
                        if (by7 == 3) {
                            aw.al.b();
                            int n5 = gl2.b().readShort();
                            for (int i4 = 0; i4 < n5; ++i4) {
                                short s10 = gl2.b().readShort();
                                short s11 = gl2.b().readShort();
                                fl fl2 = (fl)fl.W.a("" + s10);
                                bg bg2 = new bg(s10, fl2.b, fl2.c, fl2.p, s11, 4, fl2.n, fl2.o, fl2.m, 0, 0);
                                aw.al.a(bg2);
                            }
                            t t2 = new t("ReadMessenge vec3");
                            el el2 = new el(aw.al, 12, fq.fT, -1, el.aQ);
                            t2.a(el2);
                            eq.C = new dl();
                            eq.C.a = 0;
                            eq.C.a(t2);
                            eq.C.a(cx.b());
                            eq.l();
                            break;
                        }
                        if (by7 == 2) {
                            short s12 = gl2.b().readShort();
                            aw aw2 = aw.a(4, s12, aw.al);
                            if (aw2 != null) {
                                aw.al.d(aw2);
                            }
                            break;
                        }
                        if (by7 != 0) break;
                        short s13 = gl2.b().readShort();
                        short s14 = gl2.b().readShort();
                        aw aw3 = aw.a(4, s13, aw.al);
                        if (aw3 != null) {
                            aw3.N = s14;
                            break;
                        }
                        fl fl3 = (fl)fl.W.a("" + s13);
                        bg bg3 = new bg(s13, fl3.b, fl3.c, fl3.p, s14, 4, fl3.n, fl3.o, fl3.m, 0, 0);
                        aw.al.a(bg3);
                        break;
                    }
                    case 22: {
                        if (cx.g.dm == null) break;
                        cx.g.dm.p = gl2.b().readByte();
                        cx.g.dm.q = gl2.b().readShort();
                    }
                }
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    public void ar(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            short s3 = gl2.b().readShort();
            byte by3 = gl2.b().readByte();
            bi bi2 = bi.a(by3, (byte)2);
            if (bi2 != null && !bi2.dg) {
                bi2.bD = s2;
                bi2.bE = s3;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void as(gl gl2) {
        try {
            int n2;
            eq.l();
            this.a = gl2.b().readShort();
            this.b = gl2.b().readByte();
            String string = gl2.b().readUTF();
            int n3 = gl2.b().readByte();
            String[] stringArray = new String[n3];
            String[] stringArray2 = new String[n3];
            byte by2 = 1;
            byte[] byArray = new byte[n3];
            for (n2 = 0; n2 < n3; ++n2) {
                stringArray[n2] = gl2.b().readUTF();
                byArray[n2] = gl2.b().readByte();
                stringArray2[n2] = "";
            }
            try {
                for (n2 = 0; n2 < n3; ++n2) {
                    stringArray2[n2] = gl2.b().readUTF();
                }
                by2 = gl2.b().readByte();
            }
            catch (Exception exception) {
                // empty catch block
            }
            eq.a(stringArray, new en("OK", 1), this.b, this.a, string, stringArray2, by2);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void at(gl gl2) {
        try {
            String string = gl2.b().readUTF();
            byte by2 = gl2.b().readByte();
            if (by2 == 0) {
                eq.c(string);
            } else if (by2 == 1) {
                eq.b(string);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void au(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            byte by3 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            short s3 = gl2.b().readShort();
            byte by4 = gl2.b().readByte();
            short s4 = gl2.b().readShort();
            bi bi2 = bi.a(s2, by3);
            s.a("Effect from server type = " + bi2.cX);
            if (by2 >= 0 && bi2 != null && !bi2.dg) {
                switch (by2) {
                    case 0: {
                        cx.a(38, bi2.bg, bi2.bh - 20);
                        break;
                    }
                    case 1: {
                        for (int i2 = 0; i2 < fb.b.a(); ++i2) {
                            ae ae2 = (ae)fb.b.a(i2);
                            if (ae2.cS != 85 || ae2.dl == null || ae2.dl.cP != s2) continue;
                            if (s3 == 0) {
                                ae2.dt = true;
                            }
                            return;
                        }
                        cx.a(85, bi2.bg, bi2.bh, (int)s3, s2, by3);
                        break;
                    }
                    case 2: {
                        for (int i3 = 0; i3 < fb.b.a(); ++i3) {
                            ae ae3 = (ae)fb.b.a(i3);
                            if (ae3.cS != 87 || ae3.dl == null || ae3.dl.cP != s2 || s3 != 0) continue;
                            ae3.dt = true;
                            return;
                        }
                        cx.a(87, bi2.bg, bi2.bh, (int)s3, s2, by3);
                        break;
                    }
                    case 3: {
                        cx.a(43, bi2.bg, bi2.bh);
                        if (by4 <= 0) break;
                        gd.K = by4;
                        break;
                    }
                    case 4: {
                        cx.b(94, bi2.bg, bi2.bh, s3, s2, by3, s4, (byte)1, false);
                        if (by4 <= 0) break;
                        gd.K = by4;
                        break;
                    }
                    case 5: {
                        cx.b(100, bi2.bg, bi2.bh, s3, s2, by3, s4, (byte)1, false);
                        if (by4 <= 0) break;
                        gd.K = by4;
                        break;
                    }
                    case 6: {
                        cx.b(101, bi2.bg, bi2.bh, s3, s2, by3, s4, (byte)1, false);
                        if (by4 <= 0) break;
                        gd.K = by4;
                        break;
                    }
                    case 7: {
                        cx.b(102, bi2.bg, bi2.bh, s3, s2, by3, s4, (byte)1, false);
                        if (by4 <= 0) break;
                        gd.K = by4;
                        break;
                    }
                    case 8: {
                        cx.b(107, bi2.bg, bi2.bh, s3, s2, by3, s4, (byte)1, false);
                        if (by4 <= 0) break;
                        gd.K = by4;
                        break;
                    }
                    case 9: {
                        bi2.n();
                        cx.b(103, bi2.bg, bi2.bh, s3, s2, by3, s4, (byte)1, false);
                        if (by4 <= 0) break;
                        gd.K = by4;
                        break;
                    }
                    case 10: {
                        bi2.e(12, (int)s3);
                        if (by4 <= 0) break;
                        gd.K = by4;
                        break;
                    }
                    case 11: {
                        bi2.e(13, (int)s3);
                        if (by4 <= 0) break;
                        gd.K = by4;
                        break;
                    }
                    case 12: {
                        bi2.e(11, (int)s3);
                        if (by4 <= 0) break;
                        gd.K = by4;
                        break;
                    }
                    case 13: {
                        bi2.e(14, (int)s3);
                        if (by4 <= 0) break;
                        gd.K = by4;
                    }
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void av(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            if (by2 == -1) {
                for (int i2 = 0; i2 < cx.r.a(); ++i2) {
                    u u2 = (u)cx.r.a(i2);
                    if (u2.g != 0 && u2.g != 2 && u2.g != 1 && u2.g != 4) continue;
                    u2.b();
                }
            } else {
                short s2 = gl2.b().readShort();
                short s3 = gl2.b().readShort();
                if (s3 == 0) {
                    for (int i3 = 0; i3 < cx.r.a(); ++i3) {
                        u u3 = (u)cx.r.a(i3);
                        if (u3.g != by2) continue;
                        u3.m = true;
                        return;
                    }
                } else if (by2 == 0 || by2 == 2 || by2 == 1 || by2 == 4) {
                    for (int i4 = 0; i4 < cx.r.a(); ++i4) {
                        u u4 = (u)cx.r.a(i4);
                        if (u4.g != by2) continue;
                        u4.m = true;
                        break;
                    }
                    cx.a(by2, true, (int)s2, (int)s3);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aw(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            String string = gl2.b().readUTF();
            byte by3 = gl2.b().readByte();
            bi bi2 = bi.a(s2, by2);
            if (bi2 != null && !bi2.dg) {
                cx.a(string, bi2.bg, bi2.bh - bi2.bm / 2, 8, (int)by3, (int)s2);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ax(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            if (by2 == 0) {
                int n2;
                int n3;
                ek.bx = gl2.b().readInt();
                ek.bw = gl2.b().readUTF();
                ek.bu = gl2.b().readInt();
                ek.by = gl2.b().readShort();
                ek.bv = gl2.b().readInt();
                int n4 = gl2.b().readByte();
                ek.bt = new dp[n4];
                for (n3 = 0; n3 < n4; ++n3) {
                    short s2 = gl2.b().readShort();
                    n2 = gl2.b().readShort();
                    ek.bt[n3] = new dp(s2, (short)n2);
                }
                ek.bs = new int[n4];
                for (n3 = 0; n3 < ek.bt.length; ++n3) {
                    aw aw2;
                    bg bg2 = aw.c(ek.bt[n3].a);
                    n2 = 0;
                    if (bg2 != null && (aw2 = aw.a(bg2.u, (short)bg2.V)) != null) {
                        n2 = aw2.N;
                    }
                    ek.bs[n3] = n2;
                }
            } else if (by2 == 1) {
                String string = gl2.b().readUTF();
                ek.bp = null;
                t t2 = new t("ReadMessenge vec12");
                el el2 = new el(aw.ai, 0, fq.ek, -1, el.aX);
                t2.a(el2);
                ek ek2 = null;
                ek2 = new ek(string, ek.aT);
                t2.a(ek2);
                eq.C = new dl();
                eq.C.a = 1;
                eq.C.a(t2);
                eq.C.a(cx.b());
                eq.l();
                ((dw)ek2).b();
            } else if (by2 == 2) {
                short s3 = gl2.b().readShort();
                if (s3 == -1) {
                    ek.bp = null;
                } else {
                    aw aw3 = aw.a(3, s3);
                    if (aw3 != null && ek.bC == 0) {
                        ek.bp = bg.a(s3, aw3.i, aw3.t, aw3.A, aw3.U, aw3.T, 3, aw3.j, aw3.ab, false, aw3.v, aw3.q, (short)aw3.ac, aw3.y, aw3.z, 0, (byte)0, (byte)0);
                    }
                }
            } else if (by2 == 5) {
                eq.l();
                ek.bO = gl2.b().readUTF();
                ek.bz = gl2.b().readShort();
                ek.bC = 1;
            } else if (by2 == 4) {
                eq.l();
                String string = gl2.b().readUTF();
                eq.t.a(null, string, fm.H, (byte)2, false, 0);
            } else if (by2 == 6) {
                ek.bp = null;
                ek.bt = null;
                ek.bu = 0;
                ek.bv = 0;
                ek.bw = "";
                ek.bx = 0;
                ek.by = 0;
                ek.bz = 0;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void ay(gl gl2) {
        s.a("<<<<<<<<< mo ruong >>>>>>>>>>>>");
        try {
            String string = gl2.b().readUTF();
            int n2 = gl2.b().readByte();
            bg[] bgArray = new bg[n2];
            for (int i2 = 0; i2 < n2; ++i2) {
                String string2 = gl2.b().readUTF();
                short by2 = gl2.b().readShort();
                int n3 = gl2.b().readInt();
                byte by3 = gl2.b().readByte();
                byte by4 = gl2.b().readByte();
                byte by5 = gl2.b().readByte();
                bgArray[i2] = new bg(string2, by2, n3, by3, by4, by5);
            }
            String string3 = gl2.b().readUTF();
            byte by6 = gl2.b().readByte();
            byte by7 = gl2.b().readByte();
            if (n2 == 0) {
                return;
            }
            eq.a(string, string3, bgArray, by6, by7);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void az(gl gl2) {
        s.a("--------- Nhan message -57");
        try {
            eq.Q = gl2.b().readShort();
            short s2 = gl2.b().readShort();
            eq.k();
            dy.aI = 0;
            dy.aH = s2;
            s.a("==========" + eq.Q);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void aA(gl gl2) {
        s.a(" -------------------- Nhan message - 54");
        try {
            eq.Q = gl2.b().readShort();
            int n2 = gl2.b().readShort();
            int n3 = 0;
            for (int i2 = 0; i2 < n2; ++i2) {
                byte by2 = gl2.b().readByte();
                short s2 = gl2.b().readShort();
                int n4 = gl2.b().readInt();
                byte[] byArray = null;
                try {
                    boolean bl2 = false;
                    byArray = ez.a("img_data_char_" + by2 + "_" + s2);
                    if (byArray == null) {
                        bl2 = true;
                    } else {
                        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byArray);
                        DataInputStream dataInputStream = new DataInputStream(byteArrayInputStream);
                        short s3 = dataInputStream.readShort();
                        if (n4 != s3) {
                            bl2 = true;
                        }
                    }
                    if (!bl2) continue;
                    gq.a().a(by2, s2);
                    ++n3;
                    continue;
                }
                catch (Exception exception) {
                    // empty catch block
                }
            }
            if (n3 > 0) {
                eq.k();
                dy.aI = 0;
                dy.aH = n3;
            }
            s.a("==========" + eq.Q);
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aB(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            switch (by2) {
                case 0: {
                    byte by3 = gl2.b().readByte();
                    short s2 = gl2.b().readShort();
                    bi bi2 = bi.a(s2, (byte)0);
                    if (bi2 == null) break;
                    bi2.fn = by3;
                    break;
                }
                case 1: {
                    byte by4 = gl2.b().readByte();
                    byte by5 = gl2.b().readByte();
                    short s3 = gl2.b().readShort();
                    short s4 = gl2.b().readShort();
                    bi bi3 = bi.a(s3, (byte)1);
                    if (bi3 == null) break;
                    bi3.a((int)by5, (int)s4, by4);
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aC(gl gl2) {
        try {
            int n2 = gl2.b().readByte();
            s.a("size = " + n2);
            for (int i2 = 0; i2 < n2; ++i2) {
                byte by2 = gl2.b().readByte();
                byte by3 = gl2.b().readByte();
                short s2 = gl2.b().readShort();
                ga.P.a("" + by2, new Short(s2));
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aD(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            byte by3 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            short s3 = gl2.b().readShort();
            short s4 = gl2.b().readShort();
            byte by4 = gl2.b().readByte();
            byte by5 = gl2.b().readByte();
            byte by6 = gl2.b().readByte();
            byte by7 = gl2.b().readByte();
            byte by8 = gl2.b().readByte();
            byte by9 = gl2.b().readByte();
            bh bh2 = (bh)bi.a(s2, by3);
            block1 : switch (by2) {
                case 0: {
                    bh2.bq = 8;
                    bh2.bn = s3;
                    bh2.bo = s4;
                    bh2.ee = true;
                    break;
                }
                case 1: {
                    switch (by4) {
                        case 0: {
                            cx.a(38, bh2.bg, bh2.bh - 20);
                            break;
                        }
                        case 1: {
                            cx.a(85, bh2.bg, bh2.bh, (int)by5, s2, by3);
                            break;
                        }
                        case 2: {
                            cx.a(87, bh2.bg, bh2.bh, (int)by5, s2, by3);
                            break;
                        }
                        case 3: {
                            cx.a(36, bh2.bg, bh2.bh);
                        }
                    }
                    bh2.bg = s3;
                    bh2.bh = s4;
                    switch (by6) {
                        case 0: {
                            cx.a(38, bh2.bg, bh2.bh - 20);
                            break block1;
                        }
                        case 1: {
                            cx.a(85, bh2.bg, bh2.bh, (int)by7, s2, by3);
                            break block1;
                        }
                        case 2: {
                            cx.a(87, bh2.bg, bh2.bh, (int)by7, s2, by3);
                            break block1;
                        }
                        case 3: {
                            bh2.ee = true;
                        }
                    }
                    break;
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void aE(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            short s3 = gl2.b().readShort();
            short s4 = gl2.b().readShort();
            int n2 = gl2.b().readInt();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aF(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            if (by2 == 0) {
                aw.am.b();
                int n2 = gl2.b().readByte();
                for (int i2 = 0; i2 < n2; ++i2) {
                    short s2;
                    byte by3 = gl2.b().readByte();
                    if (by3 == 3) {
                        String string = gl2.b().readUTF();
                        s2 = gl2.b().readByte();
                        short s3 = gl2.b().readShort();
                        byte by4 = gl2.b().readByte();
                        short s4 = gl2.b().readShort();
                        byte by5 = gl2.b().readByte();
                        short s5 = gl2.b().readShort();
                        byte by6 = gl2.b().readByte();
                        int n3 = gl2.b().readByte();
                        bf[] bfArray = new bf[n3];
                        for (int i3 = 0; i3 < n3; ++i3) {
                            int n4 = gl2.b().readUnsignedByte();
                            int n5 = gl2.b().readInt();
                            bfArray[i3] = new bf(n4, n5);
                        }
                        bg bg2 = new bg(s3, string, s4, by5, by6, s2, by3, bfArray, by4, false, -1, 0L, s5, 0, 0, -1, 0, 0);
                        aw.am.a(bg2);
                        continue;
                    }
                    if (by3 == 4) {
                        short s6 = gl2.b().readShort();
                        s2 = gl2.b().readShort();
                        fl fl2 = (fl)fl.W.a("" + s6);
                        bg bg3 = new bg(s6, fl2.b, fl2.c, fl2.p, s2, 4, fl2.n, fl2.o, fl2.m, 0, 0);
                        aw.am.a(bg3);
                        continue;
                    }
                    if (by3 != 7) continue;
                    short s7 = gl2.b().readShort();
                    s2 = gl2.b().readShort();
                    bg bg4 = aw.c(s7);
                    if (bg4 != null) {
                        bg bg5 = bg.b(s7, bg4.g, bg4.t, 7, bg4.q, bg4.Z, bg4.h, bg4.Y, bg4.B, s2, (byte)0, (byte)0);
                        aw.am.a(bg5);
                        continue;
                    }
                    bg bg6 = new bg();
                    bg6.V = s7;
                    bg6.u = 7;
                    bg6.N = s2;
                    aw.am.a(bg6);
                }
                t t2 = new t("ReadMessenge vec13");
                eg eg2 = new eg(fq.gW, aw.am, 0);
                t2.a(eg2);
                eq.C = new dl();
                eq.C.a = 0;
                eq.C.a(t2);
                eq.C.a(cx.b());
                eq.l();
            } else if (by2 == 1) {
                byte by7 = gl2.b().readByte();
                byte by8 = gl2.b().readByte();
                eg.a((byte)1);
                eg.b(by8);
                eg.aS = false;
                s.a("itemIndex = " + by7);
                s.a("posIndex = " + by8);
            } else if (by2 == 2) {
                byte by9 = gl2.b().readByte();
                if (by9 == 1) {
                    byte by10 = gl2.b().readByte();
                    byte by11 = gl2.b().readByte();
                    eg.b(by11);
                    eg.aT = true;
                } else {
                    byte by12 = gl2.b().readByte();
                    byte by13 = gl2.b().readByte();
                    eg.b(by12);
                    eg.aT = false;
                }
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void aG(gl gl2) {
        try {
            String string = gl2.b().readUTF();
            String string2 = gl2.b().readUTF();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
            dataOutputStream.writeUTF(string);
            dataOutputStream.writeUTF(string2);
            ez.a("user_pass", byteArrayOutputStream.toByteArray());
            dataOutputStream.close();
            dc.u = string;
            dc.m.b(string);
            dc.n.b(string2);
            dc.o = string;
            dc.p = string2;
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aH(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            byte by3 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            byte by4 = gl2.b().readByte();
            cx.t.a(by2, by3, s2);
            if (by4 == 0) {
                long l2;
                cx.aj = l2 = gl2.b().readLong();
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void aI(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            if (by2 == 0) {
                short s2 = gl2.b().readShort();
                short s3 = gl2.b().readShort();
                bi bi2 = bi.a(s2, (byte)0);
                if (bi2 != null) {
                    bi2.ej = s3;
                }
            } else if (by2 == 1) {
                ev.a = true;
            } else if (by2 == 2) {
                short s4 = gl2.b().readShort();
                byte by3 = gl2.b().readByte();
                bi bi3 = bi.a(s4, (byte)1);
                if (bi3 != null && by3 != 0) {
                    bi3.a(by3, bi3.bg, bi3.bh, 0, 0, by3 == 57 ? 2 : 0, 0);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aJ(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            switch (by2) {
                case 0: {
                    byte by3 = gl2.b().readByte();
                    if (by3 == 1) {
                        aa.x = true;
                        break;
                    }
                    aa.x = false;
                    break;
                }
                case 1: {
                    short s2 = gl2.b().readShort();
                    short s3 = gl2.b().readShort();
                    bi bi2 = bi.a(s3, (byte)0);
                    if (bi2 == null) break;
                    bi2.bP = s2;
                    break;
                }
                case 2: {
                    byte by4 = gl2.b().readByte();
                    short s4 = gl2.b().readShort();
                    bi bi3 = bi.a(s4, (byte)0);
                    if (bi3 == null) break;
                    if (by4 == 1) {
                        bi3.ek = true;
                        break;
                    }
                    bi3.ek = false;
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aK(gl gl2) {
        try {
            int n2;
            int n3;
            int n4;
            short s2 = gl2.b().readShort();
            short s3 = gl2.b().readShort();
            short s4 = gl2.b().readShort();
            short s5 = gl2.b().readShort();
            byte by2 = gl2.b().readByte();
            byte by3 = gl2.b().readByte();
            byte by4 = gl2.b().readByte();
            byte by5 = gl2.b().readByte();
            byte by6 = gl2.b().readByte();
            String string = gl2.b().readUTF();
            String string2 = gl2.b().readUTF();
            byte by7 = gl2.b().readByte();
            byte by8 = gl2.b().readByte();
            byte[] byArray = new byte[by8];
            for (n4 = 0; n4 < byArray.length; ++n4) {
                byArray[n4] = (byte)gl2.b().readShort();
            }
            n4 = gl2.b().readShort();
            byte[] byArray2 = new byte[n4];
            for (n3 = 0; n3 < byArray2.length; ++n3) {
                byArray2[n3] = gl2.b().readByte();
            }
            n3 = gl2.b().readByte();
            byte[] byArray3 = new byte[n3];
            for (n2 = 0; n2 < byArray3.length; ++n2) {
                byArray3[n2] = gl2.b().readByte();
            }
            n2 = gl2.b().readByte();
            for (int i2 = 0; i2 < cx.k.a(); ++i2) {
                bi bi2 = (bi)cx.k.a(i2);
                if (!bi2.an() || bi2.cP != n2) continue;
                bi2.a(by7, s2, s3, by4, by5, by6, string, string2, s4, s5, by2, by3, byArray, byArray2, byArray3);
                return;
            }
            bz bz2 = new bz(by7, s2, s3, by4, by5, by6, string, string2, s4, s5, by2, by3, byArray, byArray2, byArray3);
            bz2.cP = n2;
            cx.k.a(bz2);
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public void aL(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            short s2 = gl2.b().readShort();
            cx.g.ev = true;
            if (by2 == 0) {
                cx.t.bi = true;
                di.b().a(s2);
            } else if (by2 == 2) {
                di.b().k = true;
            }
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
        }
    }

    public void aM(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            switch (by2) {
                case 0: {
                    short s2 = gl2.b().readShort();
                    int n2 = gl2.b().readInt();
                    int n3 = gl2.b().readInt();
                    bi bi2 = bi.a(s2, (byte)0);
                    if (bi2 == null) break;
                    bi2.bF = n2;
                    bi2.bG = n3;
                    break;
                }
                case 1: {
                    byte by3 = gl2.b().readByte();
                    dg.aL = s.a() / 1000L + (long)by3;
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aN(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            switch (by2) {
                case 1: {
                    short s2 = gl2.b().readShort();
                    String string = gl2.b().readUTF();
                    bi bi2 = cx.a(s2);
                    if (bi2 == null) break;
                    bi2.b(string);
                    break;
                }
                case 2: {
                    short s3 = gl2.b().readShort();
                    bi bi3 = cx.a(s3);
                    if (cx.g != null && s3 == cx.g.cP) {
                        aw.ao.b();
                        aw.an.b();
                    }
                    if (bi3 == null) break;
                    bi3.au();
                    break;
                }
                case 3: {
                    aw.an.b();
                    int n2 = gl2.b().readByte();
                    for (int i2 = 0; i2 < n2; ++i2) {
                        byte by3;
                        byte by4;
                        short s4;
                        byte by5 = gl2.b().readByte();
                        if (by5 == 3) {
                            byte by6;
                            s4 = gl2.b().readShort();
                            String string = gl2.b().readUTF();
                            by4 = gl2.b().readByte();
                            by3 = gl2.b().readByte();
                            short s5 = gl2.b().readShort();
                            byte by7 = gl2.b().readByte();
                            short s6 = gl2.b().readShort();
                            byte by8 = gl2.b().readByte();
                            byte by9 = gl2.b().readByte();
                            bf[] bfArray = new bf[by9];
                            for (by6 = 0; by6 < by9; ++by6) {
                                int n3 = gl2.b().readUnsignedByte();
                                int n4 = gl2.b().readInt();
                                bfArray[by6] = new bf(n3, n4);
                            }
                            by6 = gl2.b().readByte();
                            bg bg2 = bg.a(s4, string, s5, by7, by8, by4, 3, bfArray, by3, false, s4, 0L, s6, (byte)0, (byte)0, 0, by6, (byte)0);
                            bg2.K = true;
                            aw.an.a(bg2);
                        }
                        if (by5 == 7) {
                            s4 = gl2.b().readShort();
                            short s7 = gl2.b().readShort();
                            by4 = gl2.b().readByte();
                            by3 = gl2.b().readByte();
                            long l2 = gl2.b().readLong();
                            bg bg3 = aw.c(s4);
                            if (bg3 != null) {
                                bg bg4 = bg.b(s4, bg3.g, bg3.t, 7, l2, (byte)0, bg3.h, bg3.Y, bg3.B, s7, by4, by3);
                                bg4.K = true;
                                aw.an.a(bg4);
                            } else {
                                bg bg5 = new bg();
                                bg5.V = s4;
                                bg5.N = s7;
                                bg5.y = by4;
                                bg5.z = by3;
                                bg5.q = l2;
                                bg5.Z = 0;
                                bg5.K = true;
                                bg5.u = 7;
                                aw.d(s4);
                                aw.an.a(bg5);
                            }
                        }
                        if (by5 != 4) continue;
                        s4 = gl2.b().readShort();
                        short s8 = gl2.b().readShort();
                        long l3 = gl2.b().readInt();
                        fl fl2 = fl.b(s4);
                        if (fl2 == null) continue;
                        bg bg6 = new bg(fl2.a, fl2.b, fl2.c, fl2.p + ". " + fq.bt + " " + bg.a(l3) + " " + fq.cl, s8, 4, l3, fl2.o, fl2.m, 0, 0);
                        aw.an.a(bg6);
                    }
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aO(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            switch (by2) {
                case 0: {
                    short s2 = gl2.b().readShort();
                    String string = gl2.b().readUTF();
                    bi bi2 = cx.b(s2);
                    if (bi2 == null) break;
                    bi2.c(string);
                    break;
                }
                case 1: {
                    short s3 = gl2.b().readShort();
                    short s4 = gl2.b().readShort();
                    cx.t.a = s3;
                    cx.t.b = s4;
                    break;
                }
                case 2: {
                    short s5 = gl2.b().readShort();
                    short s6 = gl2.b().readShort();
                    short s7 = gl2.b().readShort();
                    short s8 = gl2.b().readShort();
                    int n2 = gl2.b().readByte();
                    bi bi3 = cx.c(s5);
                    if (bi3 == null) break;
                    for (int i2 = 0; i2 < n2; ++i2) {
                        short s9 = gl2.b().readShort();
                        int n3 = gl2.b().readInt();
                        bi bi4 = cx.c(s9);
                        if (bi4 == null) continue;
                        cx.a(15, bi3, bi4, bi3.bg, bi3.bh, n3, s6, s7, (int)s8);
                    }
                    break;
                }
                case 3: {
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aP(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            switch (by2) {
                case 0: {
                    int n2 = gl2.b().readInt();
                    String string = gl2.b().readUTF();
                    dg.bn = n2;
                    dg.bo = string;
                    break;
                }
                case 1: {
                    cx.an.b();
                    int n3 = gl2.b().readByte();
                    for (int i2 = 0; i2 < n3; ++i2) {
                        short s2 = gl2.b().readShort();
                        String string = gl2.b().readUTF();
                        if (s2 <= 0) continue;
                        co co2 = new co(s2, string, eq.ae / 2, eq.aj + 10 + i2 * eq.aj);
                        cx.an.a(co2);
                    }
                    break;
                }
                case 2: {
                    int n4 = gl2.b().readByte();
                    if (n4 > 0) {
                        cx.as = new String[n4];
                        for (int i3 = 0; i3 < n4; ++i3) {
                            cx.as[i3] = gl2.b().readUTF();
                        }
                        break;
                    }
                    cx.as = null;
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aQ(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            switch (by2) {
                case 0: {
                    ek.bQ.b();
                    int n2 = gl2.b().readByte();
                    short s2 = gl2.b().readShort();
                    for (int i2 = 0; i2 < n2; ++i2) {
                        bg bg2 = aw.c(s2);
                        if (bg2 != null) {
                            ek.bQ.a(bg2);
                            continue;
                        }
                        bg bg3 = new bg();
                        bg3.V = s2;
                        ek.bm.u = 7;
                        ek.bQ.a(bg3);
                    }
                    break;
                }
                case 1: {
                    ek.bQ.b();
                    break;
                }
                case 2: {
                    eq.l();
                    ek.bC = 1;
                    ek.bD = gl2.b().readByte();
                    ek.bO = gl2.b().readUTF();
                    ek.bQ.b();
                    short s3 = gl2.b().readShort();
                    byte by3 = gl2.b().readByte();
                    if (s3 == -1 || by3 != 7) break;
                    bg bg4 = aw.c(s3);
                    if (bg4 != null) {
                        ek.bm = bg4;
                        break;
                    }
                    ek.bm = new bg();
                    ek.bm.V = s3;
                    ek.bm.u = 7;
                    break;
                }
                case 3: {
                    int n2;
                    int n4;
                    eq.l();
                    ek.bC = 1;
                    ek.bm = null;
                    ek.bD = gl2.b().readByte();
                    ek.bO = gl2.b().readUTF();
                    ek.bQ.b();
                    if (ek.bD != 3) break;
                    byte by5 = gl2.b().readByte();
                    String string = gl2.b().readUTF();
                    byte by6 = gl2.b().readByte();
                    short s4 = gl2.b().readShort();
                    byte by7 = gl2.b().readByte();
                    short s5 = gl2.b().readShort();
                    byte by8 = gl2.b().readByte();
                    short s6 = gl2.b().readShort();
                    byte by9 = gl2.b().readByte();
                    byte by10 = gl2.b().readByte();
                    byte by11 = gl2.b().readByte();
                    int n5 = gl2.b().readByte();
                    bf[] bfArray = new bf[n5];
                    for (n4 = 0; n4 < n5; ++n4) {
                        int by4 = gl2.b().readUnsignedByte();
                        n2 = gl2.b().readInt();
                        bfArray[n4] = new bf(by4, n2);
                    }
                    n4 = gl2.b().readInt();
                    byte by3 = gl2.b().readByte();
                    n2 = gl2.b().readByte();
                    int n3 = -1;
                    String string2 = "-1";
                    if (n2 == 1) {
                        n3 = gl2.b().readInt();
                        string2 = gl2.b().readUTF();
                    }
                    byte by4 = gl2.b().readByte();
                    bg bg2 = null;
                    bg2 = new bg(s4, string, s5, by8, by9, by6, by5, bfArray, by7, false, -1, 0L, s6, by10, by11, n4, 0, by3, n3, Long.parseLong(string2));
                    bg2.b(by4);
                    ek.bm = bg2;
                    break;
                }
                case 4: {
                    int n7 = gl2.b().readByte();
                    ek.bQ.b();
                    for (int i3 = 0; i3 < n7; ++i3) {
                        short s7 = gl2.b().readShort();
                        short s8 = gl2.b().readShort();
                        int n8 = 7;
                        if (s7 == -1 || n8 != 7) continue;
                        ek.bc[i3] = gr.a(s7, s8);
                        ek.bb[i3] = gr.b(s7, s8);
                        bg bg6 = aw.c(s7);
                        if (bg6 != null) {
                            ek.bQ.a(bg6);
                            continue;
                        }
                        bg bg7 = new bg();
                        bg7.V = s7;
                        bg7.u = 7;
                        ek.bQ.a(bg7);
                    }
                    break;
                }
                case 5: {
                    eq.l();
                    ek.bC = 1;
                    ek.bm = null;
                    ek.bD = gl2.b().readByte();
                    ek.bO = gl2.b().readUTF();
                    ek.bQ.b();
                    short s9 = gl2.b().readShort();
                    aw aw2 = aw.a(3, s9);
                    if (aw2 == null) break;
                    ek.bm = bg.a(s9, aw2.i, aw2.t, aw2.A, aw2.U, aw2.T, 3, aw2.j, aw2.ab, false, aw2.v, aw2.q, (short)aw2.ac, aw2.y, aw2.z, 0, (byte)0, (byte)0);
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aR(gl gl2) {
        try {
            short s2 = gl2.b().readShort();
            short s3 = gl2.b().readShort();
            long l2 = gl2.b().readLong();
            String string = gl2.b().readUTF();
            String string2 = gl2.b().readUTF();
            byte by2 = gl2.b().readByte();
            byte by3 = gl2.b().readByte();
            byte by4 = gl2.b().readByte();
            short s4 = gl2.b().readShort();
            byte by5 = gl2.b().readByte();
            byte by6 = gl2.b().readByte();
            bg bg2 = (bg)fl.X.a(s2 + "");
            if (bg2 != null) {
                bg2.a(s2, string, s3, 7, l2, by3, string2, s4, by2, (short)1, by4, by5);
                bg2.f(by6);
            }
            for (int i2 = 0; i2 < aw.ai.a(); ++i2) {
                bg bg3 = (bg)aw.ai.a(i2);
                if (bg3 == null || bg3.u != 7 || bg3.V != s2) continue;
                bg3.a(s2, string, s3, 7, l2, by3, string2, s4, by2, (short)1, by4, by5);
                bg3.f(by6);
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aS(gl gl2) {
        try {
            byte by2 = gl2.b().readByte();
            switch (by2) {
                case 0: {
                    eq.e.ay = false;
                    eq.e.ax = gl2.b().readInt();
                    eq.e.at = gl2.b().readShort();
                    eq.e.au = gl2.b().readShort();
                    eq.e.av = gl2.b().readShort();
                    eq.e.aw = gl2.b().readShort();
                    break;
                }
                case 1: {
                    eq.e.ax = gl2.b().readInt();
                    eq.e.ay = true;
                    break;
                }
                case 2: {
                    byte by3 = gl2.b().readByte();
                    short s2 = gl2.b().readShort();
                    short s3 = gl2.b().readShort();
                    String string = gl2.b().readUTF();
                    byte by4 = 0;
                    if (by3 == 3 || by3 == 4 || by3 == 7) {
                        by4 = gl2.b().readByte();
                    }
                    short s4 = gl2.b().readShort();
                    short s5 = gl2.b().readShort();
                    ax ax2 = new ax(s3, by3, string, s4, s5, s2, by4);
                    cx.a(ax2);
                    break;
                }
                case 3: {
                    int n2 = gl2.b().readInt();
                    eq.e.az = null;
                    if (n2 > 0) {
                        byte[] byArray = new byte[n2];
                        if (n2 > 0) {
                            for (int i2 = 0; i2 < n2; ++i2) {
                                byArray[i2] = gl2.b().readByte();
                            }
                            eq.e.az = p.a(byArray, 0, byArray.length, "");
                            eq.e.aC = true;
                        }
                        break;
                    }
                    eq.e.az = null;
                    cx.g.I = -1;
                    break;
                }
                case 4: {
                    cx.g.j();
                    cx.g.I = gl2.b().readInt();
                    break;
                }
                case 5: {
                    byte by5 = gl2.b().readByte();
                    if (by5 != 1) break;
                    this.a();
                    break;
                }
                case 6: {
                    int n3 = gl2.b().readInt();
                    String string = gl2.b().readUTF();
                    if (n3 > 0) {
                        long l2 = s.a() + (long)(n3 * 1000);
                        cx.aA = new fa(l2, string);
                    }
                    if (n3 >= 0) break;
                    cx.aA = null;
                    break;
                }
                case 7: {
                    short s6 = gl2.b().readShort();
                    short s7 = gl2.b().readShort();
                    short s8 = gl2.b().readShort();
                    ao ao2 = new ao(s6, (int)s7, (int)s8, null);
                    cx.aB.a(ao2);
                    break;
                }
                case 8: {
                    short s9 = gl2.b().readShort();
                    byte by6 = gl2.b().readByte();
                    short s10 = gl2.b().readShort();
                    if (by6 == 0) {
                        bi bi2 = cx.a(s10);
                        if (bi2 != null) {
                            ao ao3 = new ao(s9, bi2.bg, bi2.bh, null);
                            cx.aB.a(ao3);
                        }
                    } else {
                        bi bi3 = cx.b(s10);
                        if (bi3 != null) {
                            ao ao4 = new ao(s9, bi3.bg, bi3.bh, null);
                            cx.aB.a(ao4);
                        }
                    }
                    break;
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public void aT(gl gl2) {
    }

    public void a() {
        try {
            cx.i = null;
            cx.g.e();
            cx.g.aG();
        }
        catch (Exception exception) {
            // empty catch block
        }
    }
}

