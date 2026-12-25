/*
 * Decompiled with CFR 0.152.
 */
import MOD.IMAMBUNGUR.menu;
import com.silverknight.TemMidlet;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FilterOutputStream;
import java.io.IOException;
import java.io.InputStream;

public final class er
extends cg {
    public static byte a = (byte)100;
    private static byte d = 0;
    private static byte e = 1;
    private static byte f = (byte)2;
    private static byte g = (byte)3;
    private static byte h = (byte)4;
    private static byte i = (byte)5;
    private static byte j = (byte)6;
    private static byte k = (byte)7;
    private static byte l = (byte)8;
    private static byte m = (byte)9;
    private static byte n = (byte)10;
    private static byte o = (byte)11;
    private static byte p = (byte)12;
    private static byte q = (byte)13;
    private static byte r = (byte)14;
    private static byte s = (byte)15;
    private static byte t = (byte)16;
    private static byte u = (byte)17;
    private static byte v = (byte)18;
    private static byte w = (byte)19;
    private static byte x = (byte)20;
    private short b;
    private byte c;
    private String y = "";
    private String z = "";

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void A(ep object) {
        byte by2 = 0;
        try {
            byte by3 = ((ep)object).b().readByte();
            int n2 = ((ep)object).b().readShort();
            short s2 = ((ep)object).b().readShort();
            short s3 = ((ep)object).b().readShort();
            String string = ((ep)object).b().readUTF();
            if (by3 == 3 || by3 == 4 || by3 == 7) {
                by2 = ((ep)object).b().readByte();
            }
            int n3 = ((ep)object).b().readShort();
            object = fa.a(n2, (byte)1);
            if (object != null && !((fa)object).cK) {
                n2 = ((fa)object).aY;
                n3 = ((fa)object).aZ;
                object = new fw(s3, by3, string, n2, n3, s2, by2);
                cn.a((fa)object);
                return;
            }
            object = fa.a(n3, (byte)0);
            if (object == null) return;
            n2 = ((fa)object).aY;
            n3 = ((fa)object).aZ;
            object = new fw(s3, by3, string, n2, n3, s2, by2);
            cn.a((fa)object);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void B(ep object) {
        try {
            byte by2 = ((ep)object).b().readByte();
            short s2 = ((ep)object).b().readShort();
            short s3 = ((ep)object).b().readShort();
            fa fa2 = fa.e(s2, by2);
            if (fa2 == null) return;
            if (fa2.cK) {
                return;
            }
            if (by2 == 5 && s3 == cn.g.ct) {
                ex.a(fa2.cS, fa2.cB);
            }
            if ((object = fa.a(s3, (byte)0)) != null && !((fa)object).cK) {
                if (!fu.C || fa2 == cn.g) {
                    if (fa2.cu == 3 && fa2.cs > 0) {
                        cn.a(fa2.cB, ((fa)object).aY, ((fa)object).aZ - ((fa)object).be / 2, (int)(-fa2.cs), (int)s3);
                    } else {
                        cn.a(fa2.cB, ((fa)object).aY, ((fa)object).aZ - ((fa)object).be / 2, 5, (int)s3);
                    }
                }
                fa2.i(((fa)object).aY, ((fa)object).aZ - ((fa)object).be / 2);
                fa2.cU = true;
                return;
            }
        }
        catch (Exception exception) {
            return;
        }
        fa2.cK = true;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void C(ep object) {
        try {
            short s2 = ((ep)object).b().readShort();
            String string = ((ep)object).b().readUTF();
            byte by2 = ((ep)object).b().readByte();
            byte by3 = ((ep)object).b().readByte();
            byte by4 = ((ep)object).b().readByte();
            short s3 = ((ep)object).b().readShort();
            int n2 = ((ep)object).b().readByte();
            Object object2 = new int[n2];
            Object object3 = new byte[n2];
            int n3 = 0;
            while (true) {
                if (n3 >= n2) {
                    object = new fp(s2, string, by2, by3, by4, s3, (int[])object2, (byte[])object3);
                    object3 = fp.o;
                    object2 = new StringBuffer;
                    ((StringBuffer)object2)();
                    ((el)object3).a(((StringBuffer)object2).append(s2).toString(), object);
                    return;
                }
                object3[n3] = ((ep)object).b().readByte();
                object2[n3] = ((ep)object).b().readInt();
                ++n3;
            }
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static void D(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [12[UNCONDITIONALDOLOOP]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void E(ep object) {
        fa fa2;
        block24: {
            int n2;
            short s2;
            block26: {
                block25: {
                    block21: {
                        block23: {
                            byte by2;
                            block22: {
                                try {
                                    bw bw2;
                                    ev.g = 5;
                                    by2 = ((ep)object).b().readByte();
                                    s2 = ((ep)object).b().readShort();
                                    short s3 = ((ep)object).b().readShort();
                                    fa2 = fa.a(s2, by2);
                                    if (fa2 == null) return;
                                    if (fa2.cK) {
                                        return;
                                    }
                                    if (s3 != -1 && fa2 == cn.g && (bw2 = bw.a(4, s3)) != null) {
                                        --bw2.K;
                                        if (bw2.K <= 0) {
                                            bw.V.d(bw2);
                                        }
                                    }
                                    if ((n2 = ((ep)object).b().readByte()) != 0) break block21;
                                    fa2.bs = ((ep)object).b().readInt();
                                    fa2.br = ((ep)object).b().readInt();
                                    n2 = ((ep)object).b().readInt();
                                    if (fa2.br <= 0) break block22;
                                    if (fa2.cF != 4) break block23;
                                    fa2.N();
                                    fa2.cF = 0;
                                    fa2.df.d();
                                    if (fa2 == cn.g) {
                                        q.a().a((short)cn.g.aY, (short)cn.g.aZ);
                                    }
                                    break block23;
                                }
                                catch (Exception exception) {
                                    return;
                                }
                            }
                            fa2.br = 0;
                            fa2.bt = 0;
                            if (fa2.cF != 4) {
                                if (by2 == 1) {
                                    fa.a((au)fa2, cn.g.ct, ak.f(3));
                                } else {
                                    fa2.N();
                                    fa2.cF = 4;
                                    fa2.aW = fu.ak;
                                    fa2.ba = 0;
                                    cn.a(11, fa2.aY, fa2.aZ);
                                }
                            }
                        }
                        if (fu.C && fa2 != cn.g) break block24;
                        if (n2 > 0) {
                            object = new StringBuffer("+");
                            cn.a(((StringBuffer)object).append(n2).toString(), fa2.aY, fa2.aZ - fa2.be / 2, 3, (int)s2);
                            break block24;
                        } else if (n2 < 0) {
                            object = new StringBuffer();
                            cn.a(((StringBuffer)object).append(n2).toString(), fa2.aY, fa2.aZ - fa2.be / 2, 3, (int)s2);
                        }
                        break block24;
                    }
                    if (n2 != 1) break block25;
                    fa2.bu = ((ep)object).b().readInt();
                    fa2.bt = ((ep)object).b().readInt();
                    n2 = ((ep)object).b().readInt();
                    if (!fu.C || fa2 == cn.g) {
                        if (n2 > 0) {
                            object = new StringBuffer("+");
                            cn.a(((StringBuffer)object).append(n2).toString(), fa2.aY, fa2.aZ - fa2.be / 2, 4, (int)s2);
                            break block24;
                        } else if (n2 < 0) {
                            object = new StringBuffer();
                            cn.a(((StringBuffer)object).append(n2).toString(), fa2.aY, fa2.aZ - fa2.be / 2, 3, (int)s2);
                        }
                    }
                    break block24;
                }
                if (n2 != 2) break block26;
                fa2.bs = ((ep)object).b().readInt();
                fa2.br = ((ep)object).b().readInt();
                n2 = ((ep)object).b().readInt();
                if (!fu.C) {
                    if (n2 > 0) {
                        object = new StringBuffer("+");
                        cn.a(((StringBuffer)object).append(n2).toString(), fa2.aY, fa2.aZ - fa2.be / 2, 3, (int)s2);
                        break block24;
                    } else if (n2 < 0) {
                        object = new StringBuffer();
                        cn.a(((StringBuffer)object).append(n2).toString(), fa2.aY, fa2.aZ - fa2.be / 2, 6, (int)s2);
                    }
                }
                break block24;
            }
            if (n2 == 3) {
                fa2.br = ((ep)object).b().readInt();
                n2 = ((ep)object).b().readInt();
                object = new StringBuffer();
                cn.a(((StringBuffer)object).append(n2).toString(), fa2.aY, fa2.aZ - fa2.be / 2, 9, (int)s2);
                cn.a(0, fa2.aY, fa2.aZ + (fa2.bc << 1) / 1000 - 5);
                cn.a(9, fa2.aY, fa2.aZ + (fa2.bc << 1) / 1000 + 5);
                cn.a(4, fa2.aY, fa2.aZ);
            }
        }
        if (bq.N == null) return;
        bq.N.a(fa2.cB, fa2.aY, fa2.aZ, fa2.br, fa2.bs);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void F(ep object) {
        try {
            fa fa2 = fa.a(((ep)object).b().readShort(), ((ep)object).b().readByte());
            if (fa2 == null) return;
            if (fa2.cK) return;
            String string = ((ep)object).b().readUTF();
            if (string == null) return;
            if (string.trim().length() == 0) {
                return;
            }
            fa2.cE = string;
            eu eu2 = fu.g;
            object = df.cA;
            StringBuffer stringBuffer = new StringBuffer(String.valueOf(fa2.cB));
            eu2.a((String)object, stringBuffer.append(": ").toString(), string, (byte)1, false);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void G(ep object) {
        String string;
        try {
            string = ((ep)object).b().readUTF();
            object = ((ep)object).b().readUTF();
            if (object == null) return;
            if (((String)object).trim().length() == 0) {
                return;
            }
            if (string.compareTo(df.cA) == 0) {
                eu eu2 = fu.g;
                StringBuffer stringBuffer = new StringBuffer(String.valueOf(df.ex));
                eu2.a(string, stringBuffer.append(": ").toString(), (String)object, (byte)1, false);
                return;
            }
        }
        catch (Exception exception) {
            return;
        }
        if (string.compareTo(df.eV) == 0) {
            fu.g.a(string, "", (String)object, (byte)1, false);
            return;
        }
        if (string.compareTo(df.eW) == 0) {
            fu.g.a(string, "", (String)object, (byte)0, false);
            return;
        }
        if (string.compareTo(df.aT) == 0) {
            fu.g.a(string, "", (String)object, (byte)0, false);
            return;
        }
        eu eu3 = fu.g;
        StringBuffer stringBuffer = new StringBuffer(String.valueOf(string));
        eu3.a(string, stringBuffer.append(": ").toString(), (String)object, (byte)0, false);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void H(ep var0) {
        block18: {
            try {
                var1_2 = df.be;
                var2_3 = var0.b().readByte();
                if (var2_3 == 0) {
                    var0 = var0.b().readUTF();
                    fu.h.a((String)var0, (byte)1, df.eq, 0);
                    return;
                }
                if (var2_3 != 4) {
                    if (var2_3 != 1) return;
                }
                if (var2_3 == 4) {
                    var1_2 = var0.b().readUTF();
                    var0.b().readByte();
                }
                var3_4 = var2_3 == 4 ? var0.b().readUnsignedByte() : 1;
                var4_5 = new StringBuffer("friend sizelist= ");
                var4_5.append(var3_4).append(" type=").append(var2_3).toString();
                var4_5 = new et("ReadMessenge vec6");
                var5_6 = 0;
lbl20:
                // 2 sources

                while (true) {
                    block19: {
                        if (var5_6 < var3_4) break block18;
                        if (var2_3 != 4) break block19;
                        ag.b.d();
                        ag.b().j = 0;
                        ag.b = var4_5;
                        ag.b().a = var4_5;
                        ag.b().a((byte)0);
                        ag.b().k();
                        ag.b().h();
                        ag.b().i();
                        ag.b().j();
                        ag.b().h = var1_2;
                        ag.b().i = (byte)99;
                        ag.g = true;
                        if (fu.a == ag.b()) ** GOTO lbl120
                        if (fu.a.c == ag.b()) ** GOTO lbl118
                        ag.b().a(fu.a);
                    }
lbl39:
                    // 3 sources

                    while (true) {
                        fu.j();
                        return;
                    }
                    break;
                }
            }
            catch (Exception var0_1) {
                return;
            }
        }
        var6_7 = new StringBuffer("friend list i=");
        var6_7.append(var5_6).toString();
        var7_8 = var0.b().readUTF();
        var6_7 = new StringBuffer("friendname list i=");
        var6_7.append((String)var7_8).toString();
        var8_9 = var0.b().readByte();
        var9_10 = var0.b().readByte();
        var10_11 = var0.b().readByte();
        var6_7 = new StringBuffer("friendhair list i=");
        var6_7.append(var10_11).toString();
        var11_12 = var0.b().readShort();
        var12_13 = var0.b().readByte();
        var6_7 = new StringBuffer("frienditemsize list i=");
        var6_7.append(var12_13).toString();
        var13_14 = new byte[12];
        var6_7 = new StringBuffer("friend11 list i=");
        var6_7.append(var5_6).toString();
        var14_15 = 0;
        block6: while (true) {
            block20: {
                if (var14_15 < var13_14.length) break block20;
                var14_15 = 0;
lbl72:
                // 2 sources

                while (true) {
                    if (var14_15 < var12_13) break block6;
                    var6_7 = new StringBuffer("friend22 list i=");
                    var6_7.append(var5_6).toString();
                    var15_16 = var0.b().readByte();
                    var6_7 = new fa(0, 0, (String)var7_8, 0, 0);
                    var16_17 = var0.b().readShort();
                    if (var16_17 >= 0) {
                        var6_7.cO = var7_8 = new en(0, var16_17, var0.b().readUTF(), var0.b().readByte());
                    }
                    var7_8 = new StringBuffer("friend33 list i=");
                    var7_8.append(var5_6).toString();
                    var6_7.a((int)var8_9, (int)var9_10, (int)var10_11);
                    var6_7.cw = var15_16;
                    var6_7.by = var11_12;
                    var6_7.a(var13_14);
                    var7_8 = new StringBuffer(String.valueOf(df.ad));
                    var6_7.cD = var7_8.append(var11_12).toString();
                    var7_8 = new StringBuffer("friend44 list i=");
                    var7_8.append(var5_6).toString();
                    if (var2_3 == 1) {
                        var7_8 = new StringBuffer(String.valueOf(var6_7.cB));
                        fu.c(var7_8.append(df.dM).toString());
                        ag.b.a(var6_7);
                        if (ag.b().j == 0) {
                            ag.b().h();
                            ag.b().i();
                            ag.b().j();
                        }
lbl102:
                        // 4 sources

                        while (true) {
                            var6_7 = new StringBuffer("ok i roi i=");
                            var6_7.append(var5_6).toString();
                            ++var5_6;
                            ** continue;
                            break;
                        }
                    }
                    ** GOTO lbl-1000
                    break;
                }
            }
            var13_14[var14_15] = -1;
            ++var14_15;
        }
        var13_14[var0.b().readByte()] = var15_16 = var0.b().readByte();
        ++var14_15;
        ** while (true)
lbl-1000:
        // 1 sources

        {
            var4_5.a(var6_7);
            ** continue;
lbl118:
            // 1 sources

            ag.b().a(fu.c);
            ** GOTO lbl39
lbl120:
            // 1 sources

            fu.j();
            ** continue;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void I(ep object) {
        try {
            byte by2 = ((ep)object).b().readByte();
            long l2 = dx.a();
            fu.K = (long)(by2 * 1000) + l2;
            cn.g.N();
            l.a().c();
            cn.g = object = new bq(0, 0, "unname", 0, 0);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void J(ep var0) {
        var1_3 = 0;
        fu.a(var0.b().readUTF());
        try {
            var1_3 = var2_4 = var0.b().readByte();
lbl6:
            // 2 sources

            while (true) {
                if (var1_3 != 0) break block8;
                break;
            }
        }
        catch (Exception var0_1) {
            ** continue;
        }
        {
            block8: {
                bv.c = false;
            }
            if (var1_3 != 1) ** GOTO lbl16
            bv.c = true;
lbl16:
            // 2 sources

            return;
        }
        catch (Exception var0_2) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void K(ep object) {
        try {
            boolean bl2 = ((ep)object).b().readBoolean();
            object = ((ep)object).b().readUTF();
            if (bl2) {
                fu.b.a = 0;
                fu.b.j();
            }
            fu.a((String)object);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void N(ep ep2) {
        try {
            byte by2 = ep2.b().readByte();
            byte by3 = ep2.b().readByte();
            short s2 = ep2.b().readShort();
            int n2 = ep2.b().readByte();
            int n3 = ep2.b().readInt();
            short s3 = ep2.b().readShort();
            byte by4 = ep2.b().readByte();
            Object object = by3 == 6 ? fa.a(s2, (byte)9) : (by3 == 4 ? fa.a(s2, (byte)1) : fa.a(s2, (byte)0));
            Object object2 = fa.a(s3, by4);
            if (object != null && !object.cK && object != cn.g && by2 == 0 && object.cF != 4 && object.cF != 2) {
                if (object2 != null) {
                    if (by3 == 4 && object2 == object && !((fa)object2).cK) {
                        cn.b(ct.a[by3][n2], object.ct, object.cu, object.ct, object.cu, 0, object.br, (byte)ct.b[by3][n2]);
                    }
                } else {
                    et et2 = new et("ReadMessenge vec");
                    bf bf2 = new bf((short)object.ct, object.cu);
                    et2.a(bf2);
                    if (by3 == 6) {
                        ((s)object).a((byte)2);
                    }
                    object.dh.a((fa)object, et2, n2, by3);
                }
            }
            if (object2 == null) return;
            if (((fa)object2).cK) return;
            ((fa)object2).b(ct.b[by3][n2], n3, 0);
            if (object2 != cn.g) return;
            object2 = ej.a(ct.b[by3][n2], 0);
            if (object2 == null) return;
            ep2.b().readByte();
            n2 = ep2.b().readByte();
            ((ej)object2).m = new cz[n2];
            object = new cz[n2];
            n2 = 0;
            while (true) {
                if (n2 >= ((cz[])object).length) {
                    ((ej)object2).m = object;
                    return;
                }
                object[n2] = new cz(ep2.b().readUnsignedByte(), ep2.b().readInt());
                ++n2;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void P(ep object) {
        try {
            short s2 = ((ep)object).b().readShort();
            short s3 = ((ep)object).b().readShort();
            short s4 = ((ep)object).b().readShort();
            byte by2 = ((ep)object).b().readByte();
            object = fa.a(s2, (byte)0);
            fa fa2 = fa.a(s3, by2);
            if (fa2 != null && !fa2.cK && by2 == 0) {
                fa2.cA = s4;
            }
            if (object == null) return;
            if (((fa)object).cK) return;
            if (((fa)object).cF == 4) {
                return;
            }
            ((fa)object).br = 0;
            ((fa)object).N();
            ((fa)object).cF = 4;
            ((fa)object).aW = fu.ak;
            cn.a(11, ((fa)object).aY, ((fa)object).aZ);
            if (cn.g != object) return;
            if (cf.b(fu.q.d)) return;
            if (cs.w == 1) {
                cn.b().aa = bq.c;
                bq.c.a(fu.Z, fu.Y - bt.k / 2 - 2, null, bq.c.a);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        {
            if (cs.w == 2) {
                cn.b().aa = bq.b;
                bq.b.a(fu.Z, fu.Y - bt.k / 2 - 2, null, bq.b.a);
                return;
            }
            if (cf.j()) return;
            cn.b().Y = bq.b;
            cn.b().Z = bq.c;
            bq.b.a(bt.j / 2, fu.Y - bt.k / 2 - 2, null, bq.b.a);
            bq.c.a(fu.X - bt.j / 2, fu.Y - bt.k / 2 - 2, null, bq.c.a);
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void Q(ep object) {
        try {
            short s2 = ((ep)object).b().readShort();
            byte by2 = ((ep)object).b().readByte();
            fa fa2 = fa.a(s2, (byte)0);
            if (fa2 == null) return;
            if (fa2.cK) return;
            fa2.cv = by2;
            if (fa2 != cn.g) return;
            cn.g.cA = ((ep)object).b().readShort();
            object = new StringBuffer(String.valueOf(df.cx));
            object = ((StringBuffer)object).append(" ").append(df.cv).toString();
            if (cn.g.cv != 0) {
                object = new StringBuffer(String.valueOf(df.cw));
                object = ((StringBuffer)object).append(" ").append(df.cv).toString();
            }
            cn.b().D.a = object;
            if (by2 <= 0) return;
            q.a().c((byte)2, "");
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static void R(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 4[TRYBLOCK] [6 : 216->225)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    public static void S(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 12[TRYBLOCK] [15 : 830->863)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void T(ep ep2) {
        try {
            byte by2 = ep2.b().readByte();
            fa fa2 = fa.a(ep2.b().readShort(), by2);
            if (fa2 == null) return;
            if (fa2.cK) return;
            ej.a(ep2.b().readByte(), ep2.b().readByte(), fa2);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void U(ep ep2) {
        try {
            eh.h = false;
            if (fu.a != fu.d) {
                fu.d.c();
            }
            cn.l();
            eh.h = true;
            cs.u = ep2.b().readByte();
            cn.g.aY = ep2.b().readShort() * 24;
            cn.g.aZ = ep2.b().readShort() * 24;
            cn.g.u();
            cn.g.cN = null;
            cn.g.N();
            if (cn.h != null) {
                cn.h.aY = cn.g.aY;
                cn.h.aZ = cn.g.aZ;
                cn.h.c();
            }
            fu.j();
            fu.m();
            fu.d.b = false;
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void V(ep object) {
        int n2 = 0;
        try {
            byte by2;
            cs.v = by2 = ((ep)object).b().readByte();
            cs.o = new int[by2];
            String[] stringArray = new String[cs.v];
            int n3 = 0;
            while (true) {
                if (n3 >= cs.v) break;
                cs.o[n3] = ((ep)object).b().readByte();
                byte by3 = ((ep)object).b().readByte();
                if (by3 != 0) {
                    cs.o[n3] = by3;
                }
                ++n3;
            }
            n3 = 0;
            while (true) {
                if (n3 >= cs.v) break;
                stringArray[n3] = ((ep)object).b().readUTF();
                ++n3;
            }
            object = df.aE;
            bt bt2 = new bt(df.aa, -1);
            fu.a((String)object, bt2);
            object = new et("ReadMessenge menu4");
            n3 = n2;
            while (true) {
                if (n3 >= cs.v) {
                    fu.p.a((et)object, 2, df.cY, false, null);
                    fu.j();
                    return;
                }
                bt2 = new bt(stringArray[n3], 13, n3, (cg)cn.b());
                bt2.a(cf.s, 1, cs.o[n3]);
                ((et)object).a(bt2);
                ++n3;
            }
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void W(ep ep2) {
        fa fa2;
        byte by2;
        block11: {
            short s2;
            block12: {
                try {
                    by2 = ep2.b().readByte();
                    s2 = ep2.b().readShort();
                    fa2 = fa.e(s2, by2);
                    if (fa2 == null) return;
                    if (fa2.cK) return;
                    if (by2 != 1) break block11;
                    if (fa2.cx == 4) {
                        if (ep2.b().readByte() == 0) {
                            fa2.dq = true;
                            fa2.bi = 6;
                            return;
                        }
                        fa2.cL = true;
                        return;
                    }
                    if (fa2.cx != 3) break block12;
                    if (ep2.b().readByte() == 0) {
                        fa2.dq = true;
                        fa2.bi = 6;
                        return;
                    }
                }
                catch (Exception exception) {
                    exception.printStackTrace();
                    return;
                }
                fa2.cL = true;
                return;
            }
            if (fa2.cx != 2) {
                fa2.cL = true;
                return;
            }
            if (ep2.b().readByte() == 1) {
                cn.a(80, fa2.aY, fa2.aZ - 70, 200, s2, (byte)1);
                fa2.cL = true;
                return;
            }
            fa2.cL = true;
            fa.de = null;
            return;
        }
        if (by2 == 2) {
            if (ep2.b().readByte() == 1) {
                fa2.dq = true;
                cs.i = cs.j;
                return;
            }
            cn.a(35, fa2.aY, fa2.aZ - 20);
            fa2.cL = true;
            return;
        }
        if (by2 == 0) {
            cn.a(35, fa2.aY, fa2.aZ - 20);
        }
        fa2.cL = true;
    }

    /*
     * Handled impossible loop by adding 'first' condition
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void X(ep object) {
        try {
            byte by2 = ((ep)object).b().readByte();
            short s2 = ((ep)object).b().readShort();
            byte[] byArray = null;
            boolean bl2 = true;
            while (true) {
                int n2;
                block7: {
                    block6: {
                        block5: {
                            if (!bl2 || (bl2 = false)) break block5;
                            if (s2 <= 0) break block6;
                            byArray = new byte[s2];
                            n2 = 0;
                        }
                        if (n2 < byArray.length) break block7;
                    }
                    object = new StringBuffer("nhan k=");
                    ((StringBuffer)object).append(by2).append("   di=").append(s2).toString();
                    co.a(by2, byArray);
                    return;
                }
                byArray[n2] = ((ep)object).b().readByte();
                ++n2;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void Y(ep ep2) {
        int n2;
        int n3;
        try {
            n3 = ep2.b().readByte();
            bq.T = new short[n3];
            n2 = 0;
        }
        catch (Exception exception) {
            return;
        }
        while (true) {
            if (n2 >= n3) {
                return;
            }
            bq.T[n2] = ep2.b().readShort();
            ++n2;
            continue;
            break;
        }
    }

    /*
     * Exception decompiling
     */
    public static void Z(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 4[TRYBLOCK] [6 : 220->280)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static byte a(short s2, int n2) {
        byte by2 = 0;
        int n3 = 0;
        while (n3 < bw.V.c()) {
            bw bw2 = (bw)bw.V.a(n3);
            if (bw2 != null && bw2.u == 7 && bw2.O == s2 && bw2.K >= n2) {
                return 1;
            }
            ++n3;
        }
        return by2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void a(ep object) {
        try {
            fu.j();
            c.B = 1;
            c.C = ((ep)object).b().readByte();
            c.F = ((ep)object).b().readUTF();
            c.G.d();
            short s2 = ((ep)object).b().readShort();
            byte by2 = ((ep)object).b().readByte();
            if (s2 == -1) return;
            if (by2 != 7) return;
            object = bw.b(s2);
            if (object != null) {
                c.l = object;
                return;
            }
            c.l = object = new j();
            ((bw)object).O = s2;
            c.l.u = 7;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Exception decompiling
     */
    private static void a(ep var0, byte var1_2, byte var2_3) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 6[TRYBLOCK] [7 : 174->246)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    private void a(ep var1_1, et var2_3, byte var3_4) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 19[TRYBLOCK] [21 : 1032->1086)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aA(ep object) {
        int n2;
        int n3;
        int n4;
        try {
            fu.J = ((ep)object).b().readShort();
            n4 = ((ep)object).b().readShort();
            n3 = 0;
            n2 = 0;
        }
        catch (Exception exception) {
            return;
        }
        while (true) {
            int n5;
            if (n2 >= n4) {
                if (n3 > 0) {
                    fu.i();
                    ah.h = 0;
                    ah.g = n3;
                }
                object = new StringBuffer("==========");
                ((StringBuffer)object).append(fu.J).toString();
                return;
            }
            byte by2 = ((ep)object).b().readByte();
            short s2 = ((ep)object).b().readShort();
            int n6 = ((ep)object).b().readInt();
            try {
                Object object2 = new StringBuffer("img_data_char_");
                Object object3 = ak.a(((StringBuffer)object2).append(by2).append("_").append(s2).toString());
                if (object3 == null) {
                    n6 = 1;
                } else {
                    object2 = new ByteArrayInputStream((byte[])object3);
                    object3 = new DataInputStream;
                    ((DataInputStream)object3)((InputStream)object2);
                    n5 = ((DataInputStream)object3).readShort();
                    n6 = n6 != n5 ? 1 : 0;
                }
                n5 = n3;
                if (n6 != 0) {
                    q.a().a(by2, s2);
                    n5 = n3 + 1;
                }
            }
            catch (Exception exception) {
                n5 = n3;
            }
            ++n2;
            n3 = n5;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aB(ep object) {
        try {
            switch (((ep)object).b().readByte()) {
                case 0: {
                    byte by2 = ((ep)object).b().readByte();
                    object = fa.a(((ep)object).b().readShort(), (byte)0);
                    if (object == null) return;
                    ((fa)object).ee = by2;
                    return;
                }
                case 1: {
                    byte by3 = ((ep)object).b().readByte();
                    byte by4 = ((ep)object).b().readByte();
                    short s2 = ((ep)object).b().readShort();
                    short s3 = ((ep)object).b().readShort();
                    object = fa.a(s2, (byte)1);
                    if (object == null) return;
                    ((fa)object).a((int)by4, (int)s3, by3);
                    return;
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void aC(ep ep2) {
        int n2;
        Object object;
        int n3;
        try {
            n3 = ep2.b().readByte();
            object = new StringBuffer("size = ");
            ((StringBuffer)object).append(n3).toString();
            n2 = 0;
        }
        catch (Exception exception) {
            return;
        }
        while (true) {
            if (n2 >= n3) {
                return;
            }
            byte by2 = ep2.b().readByte();
            ep2.b().readByte();
            short s2 = ep2.b().readShort();
            object = dp.d;
            StringBuffer stringBuffer = new StringBuffer();
            String string = stringBuffer.append(by2).toString();
            Short s3 = new Short(s2);
            ((el)object).a(string, s3);
            ++n2;
            continue;
            break;
        }
    }

    /*
     * Exception decompiling
     */
    public static void aD(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 2[TRYBLOCK] [2 : 196->208)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aE(ep var0) {
        block13: {
            block12: {
                try {
                    var1_2 = var0.b().readByte();
                    if (var1_2 == 0) {
                        bw.Z.d();
                        var2_3 = var0.b().readByte();
                        var1_2 = 0;
lbl7:
                        // 2 sources

                        while (true) {
                            if (var1_2 >= var2_3) {
                                var0 = new et("ReadMessenge vec13");
                                var3_4 = new bb(df.fU, bw.Z, 0);
                                var0.a(var3_4);
                                var3_4 = new ev();
                                fu.w = var3_4;
                                var3_4.a = 0;
                                fu.w.a((et)var0);
                                fu.w.a(cn.b());
                                fu.j();
                                return;
                            }
                            var4_5 = var0.b().readByte();
                            if (var4_5 != 3) break block12;
                            var5_6 = var0.b().readUTF();
                            var6_7 = var0.b().readByte();
                            var7_8 = var0.b().readShort();
                            var8_9 = var0.b().readByte();
                            var9_10 = var0.b().readShort();
                            var10_11 = var0.b().readByte();
                            var11_14 = var0.b().readShort();
                            var12_15 = var0.b().readByte();
                            var13_16 = var0.b().readByte();
                            var14_17 = new cz[var13_16];
                            var15_18 = 0;
                            break;
                        }
                    }
                    ** GOTO lbl73
                }
                catch (Exception var0_1) {
                    var0_1.printStackTrace();
                    return;
                }
                while (true) {
                    if (var15_18 < var13_16) ** GOTO lbl-1000
                    var3_4 = new j(var7_8, (String)var5_6, var9_10, var10_11, var12_15, var6_7, var4_5, var14_17, var8_9, false, -1, 0L, var11_14, 0, 0, -1, 0, 0);
                    bw.Z.a(var3_4);
lbl41:
                    // 5 sources

                    while (true) {
                        ++var1_2;
                        ** continue;
                        break;
                    }
lbl-1000:
                    // 1 sources

                    {
                        var14_17[var15_18] = new cz(var0.b().readUnsignedByte(), var0.b().readInt());
                        ++var15_18;
                        continue;
                    }
                    break;
                }
            }
            if (var4_5 != 4) break block13;
            {
                var15_18 = var0.b().readShort();
                var6_7 = var0.b().readShort();
                var3_4 = fp.m;
                var5_6 = new StringBuffer();
                var3_4 = (fp)var3_4.a(var5_6.append(var15_18).toString());
                var5_6 = new j(var15_18, var3_4.b, var3_4.c, var3_4.j, (int)var6_7, 4, var3_4.h, var3_4.i, var3_4.g, 0, 0);
                bw.Z.a(var5_6);
                ** GOTO lbl41
            }
        }
        if (var4_5 != 7) ** GOTO lbl41
        {
            block14: {
                var15_18 = var0.b().readShort();
                var11_14 = var0.b().readShort();
                var3_4 = bw.b(var15_18);
                if (var3_4 == null) break block14;
                var3_4 = j.a(var15_18, var3_4.g, var3_4.t, 7, var3_4.q, var3_4.Q, var3_4.h, var3_4.P, var3_4.A, var11_14, (byte)0, (byte)0);
                bw.Z.a(var3_4);
                ** GOTO lbl41
            }
            var3_4 = new j();
            var3_4.O = var15_18;
            var3_4.u = 7;
            var3_4.K = var11_14;
            bw.Z.a(var3_4);
            ** continue;
lbl73:
            // 1 sources

            if (var1_2 == 1) {
                var1_2 = var0.b().readByte();
                var10_12 = var0.b().readByte();
                bb.a((byte)1);
                bb.b(var10_12);
                bb.a = false;
                var0 = new StringBuffer("itemIndex = ");
                var0.append(var1_2).toString();
                var0 = new StringBuffer("posIndex = ");
                var0.append(var10_12).toString();
                return;
            }
            if (var1_2 != 2) return;
            if (var0.b().readByte() == 1) {
                var0.b().readByte();
                bb.b(var0.b().readByte());
                bb.b = true;
                return;
            }
            var10_13 = var0.b().readByte();
            var0.b().readByte();
            bb.b(var10_13);
            bb.b = false;
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void aF(ep object) {
        try {
            String string = ((ep)object).b().readUTF();
            String string2 = ((ep)object).b().readUTF();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            object = new DataOutputStream(byteArrayOutputStream);
            ((DataOutputStream)object).writeUTF(string);
            ((DataOutputStream)object).writeUTF(string2);
            ak.a("user_pass", byteArrayOutputStream.toByteArray());
            ((FilterOutputStream)object).close();
            bs.n = string;
            bs.g.b(string);
            bs.h.b(string2);
            bs.i = string;
            bs.j = string2;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aG(ep ep2) {
        try {
            byte by2 = ep2.b().readByte();
            byte by3 = ep2.b().readByte();
            short s2 = ep2.b().readShort();
            byte by4 = ep2.b().readByte();
            cn.r.a(by2, by3, s2);
            if (by4 != 0) return;
            cn.V = ep2.b().readLong();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aH(ep object) {
        byte by2;
        int n2 = 0;
        try {
            by2 = ((ep)object).b().readByte();
            if (by2 == 0) {
                n2 = ((ep)object).b().readShort();
                short s2 = ((ep)object).b().readShort();
                object = fa.a(n2, (byte)0);
                if (object == null) return;
                ((fa)object).dH = s2;
                return;
            }
            if (by2 == 1) {
                v.a = true;
                return;
            }
        }
        catch (Exception exception) {
            return;
        }
        if (by2 != 2) return;
        int n3 = ((ep)object).b().readShort();
        by2 = ((ep)object).b().readByte();
        object = fa.a(n3, (byte)1);
        if (object == null) return;
        if (by2 == 0) return;
        n3 = ((fa)object).aY;
        int n4 = ((fa)object).aZ;
        if (by2 == 57) {
            n2 = 2;
        }
        ((fa)object).a(by2, n3, n4, 0, 0, n2, 0);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aI(ep var0) {
        try {
            switch (var0.b().readByte()) {
                case 0: {
                    if (var0.b().readByte() == 1) {
                        bj.b = true;
                        break;
                    }
                    bj.b = false;
                    break;
                }
                case 1: {
                    var1_2 = var0.b().readShort();
                    if ((var0 = fa.a(var0.b().readShort(), (byte)0)) == null) return;
                    var0.bA = var1_2;
                    break;
                }
                case 2: {
                    var2_3 = var0.b().readByte();
                    if ((var0 = fa.a(var0.b().readShort(), (byte)0)) == null) return;
                    if (var2_3 == 1) {
                        var0.dI = true;
                        return;
                    }
                    var0.dI = false;
                    return;
                }
            }
lbl22:
            // 5 sources

            return;
        }
        catch (Exception var0_1) {
            ** GOTO lbl22
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aJ(ep var0) {
        block13: {
            block11: {
                block12: {
                    try {
                        var1_2 = var0.b().readShort();
                        var2_3 = var0.b().readShort();
                        var3_4 = var0.b().readShort();
                        var4_5 = var0.b().readShort();
                        var5_6 = var0.b().readByte();
                        var6_7 = var0.b().readByte();
                        var7_8 = var0.b().readByte();
                        var8_9 = var0.b().readByte();
                        var9_10 = var0.b().readByte();
                        var10_11 = var0.b().readUTF();
                        var11_12 = var0.b().readUTF();
                        var12_13 = var0.b().readByte();
                        var13_14 = new byte[var0.b().readByte()];
                        var14_15 = 0;
                        while (true) {
                            if (var14_15 >= var13_14.length) {
                                var15_16 = new byte[var0.b().readShort()];
                                var14_15 = 0;
lbl20:
                                // 2 sources

                                while (true) {
                                    if (var14_15 < var15_16.length) break block11;
                                    var16_17 = new byte[var0.b().readByte()];
                                    var14_15 = 0;
                                    break block12;
                                    break;
                                }
                            }
                            var13_14[var14_15] = (byte)var0.b().readShort();
                            ++var14_15;
                        }
                    }
                    catch (Exception var0_1) {
                        var0_1.printStackTrace();
                        return;
                    }
                }
lbl32:
                // 2 sources

                while (true) {
                    if (var14_15 < var16_17.length) ** GOTO lbl-1000
                    var17_18 = var0.b().readByte();
                    var14_15 = 0;
lbl36:
                    // 2 sources

                    while (true) {
                        if (var14_15 >= cn.j.c()) {
                            var0 = new bd(var12_13, var1_2, var2_3, var7_8, var8_9, var9_10, var10_11, var11_12, var3_4, var4_5, var5_6, var6_7, var13_14, var15_16, var16_17);
                            var0.ct = var17_18;
                            cn.j.a(var0);
                            return;
                        }
                        ** GOTO lbl-1000
                        break;
                    }
                    break;
                }
            }
            var15_16[var14_15] = var0.b().readByte();
            ++var14_15;
            ** while (true)
lbl-1000:
            // 1 sources

            {
                var16_17[var14_15] = var0.b().readByte();
                ++var14_15;
                ** continue;
            }
lbl-1000:
            // 1 sources

            {
                var0 = (fa)cn.j.a(var14_15);
                if (!var0.j_() || var0.ct != var17_18) break block13;
                var0.a(var12_13, var1_2, var2_3, var7_8, var8_9, var9_10, var10_11, var11_12, var3_4, var4_5, var5_6, var6_7, var13_14, var15_16, var16_17);
                return;
            }
        }
        ++var14_15;
        ** while (true)
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aK(ep ep2) {
        try {
            byte by2 = ep2.b().readByte();
            short s2 = ep2.b().readShort();
            cn.g.dQ = true;
            if (by2 == 0) {
                cn.r.V = true;
                n.b().a(s2);
                return;
            }
            if (by2 != 2) return;
            n.b().b = true;
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aL(ep object) {
        try {
            switch (((ep)object).b().readByte()) {
                case 0: {
                    short s2 = ((ep)object).b().readShort();
                    int n2 = ((ep)object).b().readInt();
                    int n3 = ((ep)object).b().readInt();
                    object = fa.a(s2, (byte)0);
                    if (object == null) return;
                    ((fa)object).bt = n2;
                    ((fa)object).bu = n3;
                    return;
                }
                case 1: {
                    byte by2 = ((ep)object).b().readByte();
                    long l2 = dx.a() / 1000L;
                    cf.R = (long)by2 + l2;
                    return;
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aM(ep var0) {
        block18: {
            try {
                switch (var0.b().readByte()) {
                    case 1: {
                        var1_2 = var0.b().readShort();
                        var0 = var0.b().readUTF();
                        var2_5 = cn.a(var1_2);
                        if (var2_5 == null) break;
                        var2_5.b((String)var0);
                        break;
                    }
                    case 2: {
                        var1_3 = var0.b().readShort();
                        var0 = cn.a(var1_3);
                        if (cn.g != null && var1_3 == cn.g.ct) {
                            bw.ab.d();
                            bw.aa.d();
                        }
                        if (var0 == null) break;
                        var0.k_();
                        break;
                    }
                    case 3: {
                        bw.aa.d();
                        var3_7 = var0.b().readByte();
                        var4_8 = 0;
                        break block18;
                    }
                }
lbl24:
                // 7 sources

                return;
            }
            catch (Exception var0_1) {
                ** GOTO lbl24
            }
        }
        while (true) {
            block19: {
                if (var4_8 >= var3_7) ** continue;
                var5_9 = var0.b().readByte();
                if (var5_9 != 3) ** GOTO lbl49
                var1_4 = var0.b().readShort();
                var6_10 = var0.b().readUTF();
                var7_11 = var0.b().readByte();
                var8_12 = var0.b().readByte();
                var9_13 = var0.b().readShort();
                var10_14 = var0.b().readByte();
                var11_15 = var0.b().readShort();
                var12_16 = var0.b().readByte();
                var13_17 = var0.b().readByte();
                var2_6 /* !! */  = new cz[var13_17];
                var14_18 = 0;
                while (true) {
                    block20: {
                        if (var14_18 < var13_17) break block20;
                        var2_6 /* !! */  = j.a(var1_4, (String)var6_10, var9_13, var10_14, var12_16, var7_11, 3, var2_6 /* !! */ , var8_12, false, var1_4, 0L, var11_15, (byte)0, (byte)0, 0, var0.b().readByte(), (byte)0);
                        var2_6 /* !! */ .H = true;
                        bw.aa.a(var2_6 /* !! */ );
lbl49:
                        // 2 sources

                        if (var5_9 == 7) {
                            var14_18 = var0.b().readShort();
                            var1_4 = var0.b().readShort();
                            var10_14 = var0.b().readByte();
                            var15_19 = var0.b().readByte();
                            var16_20 = var0.b().readLong();
                            var2_6 /* !! */  = bw.b(var14_18);
                            if (var2_6 /* !! */  == null) break;
                            var2_6 /* !! */  = j.a(var14_18, var2_6 /* !! */ .g, var2_6 /* !! */ .t, 7, var16_20, (byte)0, var2_6 /* !! */ .h, var2_6 /* !! */ .P, var2_6 /* !! */ .A, var1_4, var10_14, var15_19);
                            var2_6 /* !! */ .H = true;
                            bw.aa.a(var2_6 /* !! */ );
                        }
                        break block19;
                    }
                    var2_6 /* !! */ [var14_18] = new cz(var0.b().readUnsignedByte(), var0.b().readInt());
                    ++var14_18;
                }
                {
                    var2_6 /* !! */  = new j();
                    var2_6 /* !! */ .O = var14_18;
                    var2_6 /* !! */ .K = var1_4;
                    var2_6 /* !! */ .x = var10_14;
                    var2_6 /* !! */ .y = var15_19;
                    var2_6 /* !! */ .q = var16_20;
                    var2_6 /* !! */ .Q = 0;
                    var2_6 /* !! */ .H = true;
                    var2_6 /* !! */ .u = 7;
                    bw.c(var14_18);
                    bw.aa.a(var2_6 /* !! */ );
                }
            }
            if (var5_9 == 4) {
                var1_4 = var0.b().readShort();
                var13_17 = var0.b().readShort();
                var16_20 = var0.b().readInt();
                var18_21 = fp.b(var1_4);
                if (var18_21 != null) {
                    var14_18 = var18_21.a;
                    var5_9 = var18_21.b;
                    var2_6 /* !! */  = var18_21.c;
                    var6_10 = new StringBuffer(String.valueOf(var18_21.j));
                    var19_22 = new j(var14_18, var5_9, (String)var2_6 /* !! */ , var6_10.append(". ").append(df.bb).append(" ").append(j.a(var16_20)).append(" ").append(df.bP).toString(), (int)var13_17, 4, var16_20, var18_21.i, var18_21.g, 0, 0);
                    bw.aa.a(var19_22);
                }
            }
            ++var4_8;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aN(ep object) {
        try {
            switch (((ep)object).b().readByte()) {
                case 0: {
                    short s2 = ((ep)object).b().readShort();
                    object = ((ep)object).b().readUTF();
                    fa fa2 = cn.b(s2);
                    if (fa2 == null) return;
                    fa2.a((String)object);
                    return;
                }
                case 1: {
                    short s3 = ((ep)object).b().readShort();
                    short s4 = ((ep)object).b().readShort();
                    cn.r.a = s3;
                    cn.r.b = s4;
                    return;
                }
                case 2: {
                    short s5 = ((ep)object).b().readShort();
                    short s6 = ((ep)object).b().readShort();
                    short s7 = ((ep)object).b().readShort();
                    short s8 = ((ep)object).b().readShort();
                    int n2 = ((ep)object).b().readByte();
                    fa fa3 = cn.c(s5);
                    if (fa3 == null) return;
                    int n3 = 0;
                    while (n3 < n2) {
                        s5 = ((ep)object).b().readShort();
                        int n4 = ((ep)object).b().readInt();
                        fa fa4 = cn.c(s5);
                        if (fa4 != null) {
                            cn.a(15, fa3, fa4, fa3.aY, fa3.aZ, n4, s6, s7, s8);
                        }
                        ++n3;
                    }
                    return;
                }
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aO(ep var0) {
        var1_2 = 0;
        var2_3 = 0;
        try {
            switch (var0.b().readByte()) {
                case 0: {
                    var1_2 = var0.b().readInt();
                    var0 = var0.b().readUTF();
                    cf.Y = var1_2;
                    cf.Z = var0;
                    ** break;
                }
                case 1: {
                    cn.aM.d();
                    var3_4 = var0.b().readByte();
                    var1_2 = var2_3;
                    while (var1_2 < var3_4) {
                        var2_3 = var0.b().readShort();
                        var4_5 = var0.b().readUTF();
                        if (var2_3 > 0) {
                            var5_6 = new dn(var2_3, var4_5, fu.X / 2, fu.ac + 10 + fu.ac * var1_2);
                            cn.aM.a(var5_6);
                        }
                        ++var1_2;
                    }
                    return;
                }
                case 2: {
                    var2_3 = var0.b().readByte();
                    if (var2_3 > 0) {
                        cn.aR = new String[var2_3];
                        while (var1_2 < var2_3) {
                            cn.aR[var1_2] = var0.b().readUTF();
                            ++var1_2;
                        }
                        return;
                    }
                    cn.aR = null;
                    return;
                }
            }
lbl36:
            // 3 sources

            return;
        }
        catch (Exception var0_1) {
            ** GOTO lbl36
        }
    }

    /*
     * Exception decompiling
     */
    public static void aP(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 4[TRYBLOCK] [5 : 131->189)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aQ(ep object) {
        try {
            short s2 = ((ep)object).b().readShort();
            short s3 = ((ep)object).b().readShort();
            long l2 = ((ep)object).b().readLong();
            String string = ((ep)object).b().readUTF();
            String string2 = ((ep)object).b().readUTF();
            byte by2 = ((ep)object).b().readByte();
            byte by3 = ((ep)object).b().readByte();
            byte by4 = ((ep)object).b().readByte();
            short s4 = ((ep)object).b().readShort();
            byte by5 = ((ep)object).b().readByte();
            byte by6 = ((ep)object).b().readByte();
            object = fp.n;
            StringBuffer stringBuffer = new StringBuffer(String.valueOf(s2));
            object = (j)((el)object).a(stringBuffer.toString());
            if (object != null) {
                ((bw)object).a(s2, string, s3, 7, l2, by3, string2, s4, by2, by4, by5);
                ((bw)object).d(by6);
            }
            int n2 = 0;
            while (true) {
                if (n2 >= bw.V.c()) {
                    return;
                }
                object = (j)bw.V.a(n2);
                if (object != null && ((bw)object).u == 7 && ((bw)object).O == s2) {
                    ((bw)object).a(s2, string, s3, 7, l2, by3, string2, s4, by2, by4, by5);
                    ((bw)object).d(by6);
                }
                ++n2;
            }
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static eb aS(ep object) {
        int n2;
        cz[] czArray;
        int n3;
        short s2;
        short s3;
        short s4;
        short s5;
        short s6;
        short s7;
        short s8;
        int n4;
        byte by2;
        byte by3;
        byte by4;
        byte by5;
        short s9;
        short s10;
        short s11;
        byte by6;
        String string;
        try {
            string = ((ep)object).b().readUTF();
            by6 = ((ep)object).b().readByte();
            s11 = ((ep)object).b().readShort();
            s10 = ((ep)object).b().readShort();
            s9 = ((ep)object).b().readShort();
            by5 = ((ep)object).b().readByte();
            by4 = ((ep)object).b().readByte();
            by3 = ((ep)object).b().readByte();
            by2 = ((ep)object).b().readByte();
            n4 = ((ep)object).b().readInt();
            s8 = ((ep)object).b().readShort();
            s7 = ((ep)object).b().readShort();
            s6 = ((ep)object).b().readShort();
            s5 = ((ep)object).b().readShort();
            s4 = ((ep)object).b().readShort();
            s3 = ((ep)object).b().readShort();
            s2 = ((ep)object).b().readShort();
            n3 = ((ep)object).b().readByte();
            czArray = new cz[n3];
            n2 = 0;
        }
        catch (Exception exception) {
            return null;
        }
        while (true) {
            if (n2 >= n3) {
                object = new eb(s11, string, by5, by2, by6, 9, czArray, 14, s10, by5, by3, by4);
                ((eb)object).a(n4, s8, s6, s5, s4, s3, s7, s2, s9);
                return object;
            }
            czArray[n2] = new cz(((ep)object).b().readUnsignedByte(), ((ep)object).b().readInt(), ((ep)object).b().readInt());
            ++n2;
            continue;
            break;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static j aT(ep object) {
        int n2;
        cz[] czArray;
        int n3;
        byte by2;
        byte by3;
        byte by4;
        short s2;
        byte by5;
        short s3;
        byte by6;
        short s4;
        byte by7;
        String string;
        try {
            string = ((ep)object).b().readUTF();
            by7 = ((ep)object).b().readByte();
            s4 = ((ep)object).b().readShort();
            by6 = ((ep)object).b().readByte();
            s3 = ((ep)object).b().readShort();
            by5 = ((ep)object).b().readByte();
            s2 = ((ep)object).b().readShort();
            by4 = ((ep)object).b().readByte();
            by3 = ((ep)object).b().readByte();
            by2 = ((ep)object).b().readByte();
            n3 = ((ep)object).b().readByte();
            czArray = new cz[n3];
            n2 = 0;
        }
        catch (Exception exception) {
            return null;
        }
        while (true) {
            if (n2 >= n3) {
                n2 = ((ep)object).b().readInt();
                byte by8 = ((ep)object).b().readByte();
                return new j(s4, string, s3, by5, by4, by7, 3, czArray, by6, false, -1, 0L, s2, by3, by2, n2, 0, by8);
            }
            czArray[n2] = new cz(((ep)object).b().readUnsignedByte(), ((ep)object).b().readInt());
            ++n2;
            continue;
            break;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void aa(ep ep2) {
        try {
            bq.e = ep2.b().readInt();
            bq.i = ep2.b().readInt();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ab(ep ep2) {
        try {
            fa fa2 = fa.a(ep2.b().readByte(), (byte)2);
            if (fa2 == null) return;
            if (fa2.cK) return;
            fa2.cE = ep2.b().readUTF();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ac(ep ep2) {
        String string;
        String string2;
        try {
            string2 = ep2.b().readUTF();
            string = ep2.b().readUTF();
            byte by2 = ep2.b().readByte();
            if (cn.g != null && cn.g.cF != 2 && cn.g.cF != 4) {
                cn.g.N();
                cn.g.cN = null;
            }
            if (by2 == 15) {
                fu.a(string2, by2);
                return;
            }
            if (string.length() == 0) {
                fu.c(string2);
                return;
            }
        }
        catch (Exception exception) {
            return;
        }
        fu.a(string2, string);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    public static void ad(ep var0) {
        block22: {
            block23: {
                block21: {
                    var1_2 = var0.b().readUnsignedByte();
                    var2_3 /* !! */  = new String[var1_2];
                    var3_4 = 0;
                    block12: while (true) {
                        if (var3_4 >= var1_2) {
                            ck.a = var2_3 /* !! */ ;
                            var1_2 = var0.b().readByte();
                            var2_3 /* !! */  = new String[var1_2];
                            var3_4 = 0;
lbl12:
                            // 2 sources

                            while (true) {
                                if (var3_4 < var1_2) break block12;
                                ds.b = var2_3 /* !! */ ;
                                var1_2 = var0.b().readByte();
                                c.j = new String[var1_2];
                                c.q = new short[var1_2];
                                c.p = new int[var1_2];
                                var3_4 = 0;
lbl21:
                                // 2 sources

                                while (true) {
                                    if (var3_4 < var1_2) break block21;
                                    var4_5 = var0.b().readByte();
                                    c.k = new b[var4_5];
                                    var3_4 = 0;
lbl27:
                                    // 2 sources

                                    while (true) {
                                        if (var3_4 >= var4_5) lbl-1000:
                                        // 2 sources

                                        {
                                            return;
                                        }
                                        break block22;
                                        break;
                                    }
                                    break;
                                }
                                break;
                            }
                        }
                        var2_3 /* !! */ [var3_4] = var0.b().readUTF();
                        ++var3_4;
                        continue;
                        break;
                    }
                    var2_3 /* !! */ [var3_4] = var0.b().readUTF();
                    ++var3_4;
                    ** continue;
                }
                c.q[var3_4] = var0.b().readShort();
                var2_3 /* !! */  = bw.b(c.q[var3_4]);
                if (var2_3 /* !! */  == null) break block23;
                c.j[var3_4] = var2_3 /* !! */ .g;
            }
            ++var3_4;
            ** while (true)
        }
        var2_3 /* !! */  = c.k;
        var5_6 = new b();
        var2_3 /* !! */ [var3_4] = var5_6;
        try {
            var0.b().readByte();
            c.k[var3_4].c = var0.b().readInt();
            c.k[var3_4].d = var0.b().readShort();
            c.k[var3_4].e = new byte[4];
            var1_2 = 0;
        }
        catch (Exception var0_1) {
            var0_1.printStackTrace();
            ** continue;
        }
        while (true) {
            if (var1_2 >= 4) {
                ++var3_4;
                ** continue;
            }
            c.k[var3_4].e[var1_2] = var0.b().readByte();
            ++var1_2;
            continue;
            break;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void ae(ep ep2) {
        try {
            bq.A = ep2.b().readByte();
            bq.j = fu.ak;
            bq.g = ep2.b().readShort();
            return;
        }
        catch (IOException iOException) {
            iOException.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void af(ep object) {
        block22: {
            Object object2;
            Object object3;
            short s2;
            byte by2;
            block21: {
                block23: {
                    try {
                        by2 = ((ep)object).b().readByte();
                        s2 = ((ep)object).b().readShort();
                        object3 = new StringBuffer();
                        ((StringBuffer)object3).append(s2).toString();
                        object2 = new byte[((ep)object).b().readInt()];
                        ((ep)object).b().read((byte[])object2);
                        int n2 = ((ep)object).b().available() > 0 ? ((ep)object).b().available() : 0;
                        object3 = new byte[1];
                        if (n2 > 0) {
                            object3 = new byte[n2];
                            ((ep)object).b().read((byte[])object3);
                        }
                        if (by2 >= 100) break block21;
                        object = aq.a((byte[])object2);
                        if (by2 < 50) {
                            object2 = ff.a;
                            StringBuffer stringBuffer = new StringBuffer(String.valueOf(by2));
                            if ((object2 = (cw)((el)object2).a(stringBuffer.append("_").append(s2).toString())) == null) {
                                object2 = new cw((aq)object, (byte[])object3);
                                object = ff.a;
                                object3 = new StringBuffer(String.valueOf(by2));
                                ((el)object).a(((StringBuffer)object3).append("_").append(s2).toString(), object2);
                                break block22;
                            } else {
                                ((cw)object2).a = object;
                                ((cw)object2).c = (byte[])object3;
                            }
                            break block22;
                        }
                        object2 = ak.a;
                        StringBuffer stringBuffer = new StringBuffer(String.valueOf(by2 - 50));
                        if ((object2 = (cw)((el)object2).a(stringBuffer.append("_").append(s2).toString())) != null) break block23;
                        object2 = new cw((aq)object, (byte[])object3);
                        object = ak.a;
                        object3 = new StringBuffer(String.valueOf(by2 - 50));
                        ((el)object).a(((StringBuffer)object3).append("_").append(s2).toString(), object2);
                        break block22;
                    }
                    catch (Exception exception) {
                        new StringBuffer("loi ne ").append(exception.toString()).toString();
                        return;
                    }
                }
                ((cw)object2).a = object;
                ((cw)object2).c = (byte[])object3;
                break block22;
            }
            if (by2 == 110) {
                object3 = ay.a;
                object = new StringBuffer();
                if ((object = (ay)((el)object3).a(((StringBuffer)object).append(s2).toString())) != null) {
                    ((ay)object).b = fu.ak;
                    ((ay)object).c = aq.a((byte[])object2);
                }
            } else if (by2 == 111) {
                el el2 = cr.a;
                object = new StringBuffer();
                if ((object = (cr)el2.a(((StringBuffer)object).append(s2).toString())) != null) {
                    ((cr)object).b = fu.ak;
                    ((cr)object).c = aq.a((byte[])object2);
                }
                object = dr.b;
                object2 = new StringBuffer();
                if ((object = (cb)((el)object).a(((StringBuffer)object2).append(s2).toString())) != null) {
                    object2 = new StringBuffer("data_eff");
                    ak.a(((StringBuffer)object2).append(s2).toString(), (byte[])object3);
                    ((cb)object).b = fu.ak;
                    ((cb)object).a = (byte[])object3;
                }
            } else if (by2 == 112) {
                object = fq.b;
                StringBuffer stringBuffer = new StringBuffer();
                if ((object = (em)((el)object).a(stringBuffer.append(s2).toString())) != null) {
                    ((em)object).b = fu.ak;
                    ((em)object).a = aq.a((byte[])object2);
                }
                object = at.j;
                object2 = new StringBuffer();
                if ((object = (dk)((el)object).a(((StringBuffer)object2).append(s2).toString())) != null) {
                    ((dk)object).b = fu.ak;
                    ((dk)object).a = (byte[])object3;
                }
            } else if (by2 == 113) {
                object = fq.b;
                StringBuffer stringBuffer = new StringBuffer();
                if ((object = (em)((el)object).a(stringBuffer.append(s2).toString())) != null) {
                    ((em)object).b = fu.ak;
                    ((em)object).a = aq.a((byte[])object2);
                }
                if ((object = fa.g(s2)) != null) {
                    ((at)object).a((byte[])object3);
                }
            }
        }
        ++ah.h;
    }

    /*
     * Exception decompiling
     */
    public static void ag(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 8[TRYBLOCK] [8 : 223->232)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void ai(ep ep2) {
        try {
            if (fu.H != -1) {
                TemMidlet.b();
            }
            ak.a("isIndexRes", new byte[]{ep2.b().readByte()});
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void am(ep object) {
        short s2;
        block16: {
            try {
                s2 = ((ep)object).b().readByte();
                if (s2 != 0) break block16;
                short s3 = ((ep)object).b().readShort();
                s2 = ((ep)object).b().readByte();
                if (s2 == 3) {
                    bw bw2 = bw.a((int)s2, s3);
                    if (bw2 != null && c.B == 0) {
                        c.l = j.a(s3, bw2.i, bw2.t, bw2.z, bw2.N, bw2.M, s2, bw2.j, bw2.R, false, bw2.v, bw2.q, (short)bw2.S, bw2.x, bw2.y, 0, (byte)0, (byte)0);
                    }
                } else {
                    c.D = true;
                }
                if (c.B == 0) {
                    c.z = object = ((ep)object).b().readUTF();
                    c.A = object;
                    return;
                }
            }
            catch (Exception exception) {
                return;
            }
            c.A = ((ep)object).b().readUTF();
            return;
        }
        if (s2 == 1) {
            if (((ep)object).b().readByte() == 3) {
                c.l = null;
            } else {
                c.D = false;
            }
            if (c.B == 0) {
                c.z = object = ((ep)object).b().readUTF();
                c.A = object;
                return;
            }
            c.A = ((ep)object).b().readUTF();
            return;
        }
        if (s2 == 2) {
            fu.j();
            c.B = 1;
            c.C = ((ep)object).b().readByte();
            c.F = ((ep)object).b().readUTF();
            object = new StringBuffer("thanh cong hay that bai=");
            ((StringBuffer)object).append(c.C).toString();
            return;
        }
        if (s2 == 3) {
            fu.j();
            object = ((ep)object).b().readUTF();
            fu.p.a(null, (String)object, fr.f, (byte)2, false, 0);
            return;
        }
        if (s2 == 4) {
            j j2;
            short s4 = ((ep)object).b().readShort();
            s2 = ((ep)object).b().readShort();
            Object object2 = ((ep)object).b().readUTF();
            byte by2 = ((ep)object).b().readByte();
            if ((object = bw.a((int)by2, s4)) == null) return;
            c.l = object = j.a(s4, ((bw)object).i, ((bw)object).t, ((bw)object).z, ((bw)object).N, ((bw)object).M, by2, ((bw)object).j, ((bw)object).R, false, ((bw)object).v, ((bw)object).q, (short)((bw)object).S, ((bw)object).x, ((bw)object).y, 0, (byte)0, (byte)0);
            ((bw)object).ak = null;
            c.l.I = dx.a((String)object2, "|");
            object = bw.b(c.l.O);
            if (object != null) {
                c.l.g = ((bw)object).g;
            }
            if ((j2 = bw.b(s2)) == null) {
                object = new j();
                ((bw)object).O = s2;
                ((bw)object).u = 7;
                c.l.ak = object;
                return;
            }
            s2 = j2.u == 7 && fa.f(j2.O) ? (short)1 : 0;
            if (s2 == 0) return;
            object2 = c.l;
            object = new j();
            ((bw)object).i = j2.i;
            ((bw)object).g = j2.g;
            ((bw)object).t = j2.t;
            ((bw)object).O = j2.O;
            ((bw)object).z = j2.z;
            ((bw)object).N = j2.N;
            ((bw)object).M = j2.M;
            ((bw)object).u = j2.u;
            ((bw)object).j = j2.j;
            ((bw)object).R = j2.R;
            ((bw)object).v = j2.v;
            ((bw)object).q = j2.q;
            ((bw)object).S = j2.S;
            ((bw)object).x = j2.x;
            ((bw)object).y = j2.y;
            ((bw)object).p = j2.p;
            ((bw)object).B = j2.B;
            ((bw)object).D = j2.D;
            ((bw)object).K = j2.K;
            ((bw)object).Q = j2.Q;
            ((bw)object).j = j2.j;
            ((bw)object).C = j2.C;
            ((bw)object).I = new String[]{"", ""};
            ((bw)object2).ak = object;
            return;
        }
        if (s2 == 5) {
            fu.j();
            c.B = 1;
            c.C = ((ep)object).b().readByte();
            c.F = ((ep)object).b().readUTF();
            return;
        }
        if (s2 != 6) return;
        c.l = null;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void ao(ep ep2) {
        try {
            if (ep2.b().readByte() == 0) {
                String string = ep2.b().readUTF();
                short s2 = ep2.b().readShort();
                fu.h.a(string, (byte)4, df.ev, s2);
            }
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static void aq(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 2[TRYBLOCK] [2 : 108->296)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ar(ep object) {
        try {
            ((ep)object).b().readByte();
            short s2 = ((ep)object).b().readShort();
            short s3 = ((ep)object).b().readShort();
            object = fa.a(((ep)object).b().readByte(), (byte)2);
            if (object == null) return;
            if (((fa)object).cK) return;
            ((fa)object).br = s2;
            ((fa)object).bs = s3;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void at(ep ep2) {
        try {
            String string = ep2.b().readUTF();
            byte by2 = ep2.b().readByte();
            if (by2 == 0) {
                fu.c(string);
                return;
            }
            if (by2 != 1) return;
            fu.b(string);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static void au(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 3[TRYBLOCK] [3 : 194->266)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void av(ep var0) {
        try {
            block15: {
                var1_2 = var0.b().readByte();
                if (var1_2 == -1) {
                    var2_3 = 0;
                    while (true) {
                        if (var2_3 >= cn.p.c()) {
                            return;
                        }
                        var0 = (ca)cn.p.a(var2_3);
                        if (var0.a == 0 || var0.a == 2 || var0.a == 1 || var0.a == 4) {
                            var0.b();
                        }
                        ++var2_3;
                    }
                }
                var3_6 = var0.b().readShort();
                var4_7 = var0.b().readShort();
                if (var4_7 == 0) break block15;
                if (var1_2 != 0 && var1_2 != 2 && var1_2 != 1) {
                    if (var1_2 != 4) return;
                }
                var2_5 = 0;
                ** GOTO lbl-1000
            }
            var2_4 = 0;
            while (var2_4 < cn.p.c()) {
                var0 = (ca)cn.p.a(var2_4);
                if (var0.a == var1_2) {
                    var0.c = true;
                    return;
                }
                ++var2_4;
            }
            return;
        }
        catch (Exception var0_1) {
            return;
        }
lbl-1000:
        // 1 sources

        {
            while (true) {
                block17: {
                    block16: {
                        if (var2_5 >= cn.p.c()) break block16;
                        var0 = (ca)cn.p.a(var2_5);
                        if (var0.a != var1_2) break block17;
                        var0.c = true;
                    }
                    cn.a(var1_2, true, (int)var3_6, (int)var4_7);
                    return;
                }
                ++var2_5;
            }
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void aw(ep object) {
        try {
            byte by2 = ((ep)object).b().readByte();
            short s2 = ((ep)object).b().readShort();
            String string = ((ep)object).b().readUTF();
            byte by3 = ((ep)object).b().readByte();
            object = fa.a(s2, by2);
            if (object == null) return;
            if (((fa)object).cK) return;
            cn.a(string, ((fa)object).aY, ((fa)object).aZ - ((fa)object).be / 2, 8, (int)by3, (int)s2);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void ax(ep object) {
        int n2;
        block15: {
            int n3;
            try {
                n2 = ((ep)object).b().readByte();
                if (n2 != 0) break block15;
                c.w = ((ep)object).b().readInt();
                c.v = ((ep)object).b().readUTF();
                c.t = ((ep)object).b().readInt();
                c.x = ((ep)object).b().readShort();
                c.u = ((ep)object).b().readInt();
                n3 = ((ep)object).b().readByte();
                c.s = new b[n3];
                n2 = 0;
                while (true) {
                    if (n2 >= n3) {
                        c.r = new int[n3];
                        n2 = 0;
                        break;
                    }
                    short s2 = ((ep)object).b().readShort();
                    short s3 = ((ep)object).b().readShort();
                    c.s[n2] = new b(s2, s3);
                    ++n2;
                }
            }
            catch (Exception exception) {
                return;
            }
            while (true) {
                int n4;
                if (n2 >= c.s.length) {
                    return;
                }
                object = bw.b(c.s[n2].a);
                n3 = n4 = 0;
                if (object != null) {
                    object = bw.a(((bw)object).u, (short)((bw)object).O);
                    n3 = n4;
                    if (object != null) {
                        n3 = ((bw)object).K;
                    }
                }
                c.r[n2] = n3;
                ++n2;
            }
        }
        if (n2 == 1) {
            Object object2 = ((ep)object).b().readUTF();
            c.o = null;
            object = new et("ReadMessenge vec12");
            fm fm2 = new fo(bw.V, 0, df.dy, -1, fo.g);
            ((et)object).a(fm2);
            fm2 = new c((String)object2, c.c);
            ((et)object).a(fm2);
            fu.w = object2 = new ev();
            ((ev)object2).a = 1;
            fu.w.a((et)object);
            fu.w.a(cn.b());
            fu.j();
            fm2.b();
            return;
        }
        if (n2 == 2) {
            short s4 = ((ep)object).b().readShort();
            if (s4 == -1) {
                c.o = null;
                return;
            }
            object = bw.a(3, s4);
            if (object == null) return;
            if (c.B != 0) return;
            c.o = j.a(s4, ((bw)object).i, ((bw)object).t, ((bw)object).z, ((bw)object).N, ((bw)object).M, 3, ((bw)object).j, ((bw)object).R, false, ((bw)object).v, ((bw)object).q, (short)((bw)object).S, ((bw)object).x, ((bw)object).y, 0, (byte)0, (byte)0);
            return;
        }
        if (n2 == 5) {
            fu.j();
            c.F = ((ep)object).b().readUTF();
            c.y = ((ep)object).b().readShort();
            c.B = 1;
            return;
        }
        if (n2 == 4) {
            fu.j();
            object = ((ep)object).b().readUTF();
            fu.p.a(null, (String)object, fr.f, (byte)2, false, 0);
            return;
        }
        if (n2 != 6) return;
        c.o = null;
        c.s = null;
        c.t = 0;
        c.u = 0;
        c.v = "";
        c.w = 0;
        c.x = 0;
        c.y = 0;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void ay(ep ep2) {
        byte by2;
        byte by3;
        String string;
        String string2 = ep2.b().readUTF();
        int n2 = ep2.b().readByte();
        j[] jArray = new j[n2];
        int n3 = 0;
        while (true) {
            if (n3 >= n2) {
                string = ep2.b().readUTF();
                by3 = ep2.b().readByte();
                by2 = ep2.b().readByte();
                if (n2 != 0) break;
                return;
            }
            jArray[n3] = new j(ep2.b().readUTF(), ep2.b().readShort(), ep2.b().readInt(), ep2.b().readByte(), ep2.b().readByte(), ep2.b().readByte());
            ++n3;
            continue;
            break;
        }
        try {
            fu.a(string2, string, jArray, by3, by2);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void az(ep object) {
        try {
            fu.J = ((ep)object).b().readShort();
            short s2 = ((ep)object).b().readShort();
            fu.i();
            ah.h = 0;
            ah.g = s2;
            object = new StringBuffer("==========");
            ((StringBuffer)object).append(fu.J).toString();
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    private static String b(short s2, int n2) {
        int n3 = 0;
        while (n3 < bw.V.c()) {
            bw bw2 = (bw)bw.V.a(n3);
            if (bw2 != null && bw2.u == 7 && bw2.O == s2) {
                return new StringBuffer(String.valueOf(bw2.K)).append("/").append(n2).toString();
            }
            ++n3;
        }
        return new StringBuffer("0/").append(n2).toString();
    }

    /*
     * Exception decompiling
     */
    public static void b(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 30[TRYBLOCK] [56 : 1208->1222)] java.io.IOException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void c(ep var0) {
        block5: while (true) {
            block15: {
                block16: {
                    try lbl-1000:
                    // 4 sources

                    {
                        while (true) {
                            if (var0.b().available() <= 0) {
                                return;
                            }
                            var1_2 = var0.b().readByte();
                            var2_3 = var0.b().readShort();
                            var3_4 = var0.b().readShort();
                            var4_5 = var0.b().readShort();
                            var5_6 = var0.b().readShort();
                            var6_7 = var0.b().readByte();
                            if (!eh.h) continue;
                            if (var6_7 != 127) {
                                var7_8 = fa.a(var3_4, var1_2);
                                if (var7_8 != null) break block15;
                                if (var1_2 == 1) {
                                    au.a(var3_4, var4_5, var5_6, var2_3);
                                    q.a().c(var3_4);
                                    continue;
                                }
                            }
                            ** GOTO lbl88
                            break;
                        }
                    }
                    catch (Exception var0_1) {
                        return;
                    }
                    if (var1_2 != 0) break block16;
                    var8_9 = new bm(var3_4, var1_2, "", var4_5, var5_6);
                    var8_9.cG = ak.f(4);
                    var8_9.a((byte[])null);
                    cn.a(var8_9);
                    q.a().a(var3_4);
                    var8_9.bV = fu.ak;
                    ** GOTO lbl-1000
                }
                if (var1_2 != 2) ** GOTO lbl-1000
                var8_9 = new bm(var3_4, var1_2, "", var4_5, var5_6);
                var8_9.cp = true;
                cn.a(var8_9);
                q.a().b(var3_4);
                ** continue;
            }
            if (var7_8.cK != false) return;
            if (var7_8 != cn.g) ** GOTO lbl-1000
            if (ak.e(cn.g.aY - var4_5) <= 24 && ak.e(cn.g.aZ - var5_6) <= 24) ** GOTO lbl-1000
            bq.m = true;
            bq.n = false;
            cn.g.bf = cn.g.aY;
            cn.g.bg = cn.g.aZ;
            cn.g.cl = var4_5;
            cn.g.cm = var5_6;
            cn.g.cN = fu.c.a(var4_5 / cs.l, var5_6 / cs.l, cn.g.aY / cs.l, cn.g.aZ / cs.l, 20);
lbl-1000:
            // 2 sources

            {
                while (true) {
                    if (cn.g.cN != null && cn.g.cN.length < 20) continue block5;
                    var7_8.aY = var4_5;
                    var7_8.aZ = var5_6;
                    cn.g.cN = null;
                    bq.m = false;
                    bq.n = true;
                    continue block5;
                    break;
                }
                catch (Exception var8_10) {
                    var7_8.aY = var4_5;
                    var7_8.aZ = var5_6;
                    cn.g.cN = null;
                    bq.m = false;
                    bq.n = true;
                }
            }
            ** continue;
lbl-1000:
            // 1 sources

            {
                if (var7_8.cu == 1) {
                    var7_8.bf = var4_5;
                    var7_8.bg = var5_6;
                    var7_8.dD = true;
                    if (var6_7 == 126) {
                        if (var7_8.dO != 1) {
                            cn.a(54, var7_8.aY, var7_8.aZ - 20);
                        }
                        var7_8.aY = var7_8.bf;
                        var7_8.aZ = var7_8.bg;
                        var7_8.dD = false;
                        var7_8.dO = (byte)-1;
                        continue;
                    }
                    if (var6_7 != 125) continue;
                    var7_8.dO = 0;
                    continue;
                }
                if (var7_8.cF == 2 || var7_8.cF == 4 || var7_8.cz != -1) continue;
                var7_8.bf = var4_5;
                var7_8.bg = var5_6;
                if (bq.N == null) continue;
                bq.N.a(var7_8.cB, var4_5, var5_6, var7_8.br, var7_8.bs);
                continue;
lbl88:
                // 1 sources

                if (var6_7 != 127) continue;
                var8_9 = fa.a(var3_4, var1_2);
                if (var8_9 != null) {
                    if (var8_9.cK != false) return;
                    var8_9.dZ = true;
                    var8_9.ea = var5_6;
                    continue;
                }
                if (var1_2 != 0) continue;
                var7_8 = new bm(var3_4, var1_2, "", var4_5, var5_6);
                var7_8.cG = ak.f(4);
                var7_8.a((byte[])null);
                cn.a(var7_8);
                q.a().a(var3_4);
                var7_8.bV = fu.ak;
                var8_9.dZ = true;
                var8_9.ea = var5_6;
                continue;
            }
            break;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void d(ep object) {
        int n2 = 0;
        try {
            short s2 = ((ep)object).b().readShort();
            Object object2 = ((ep)object).b().readUTF();
            int n3 = ((ep)object).b().readInt();
            int n4 = ((ep)object).b().readInt();
            short s3 = ((ep)object).b().readShort();
            short s4 = ((ep)object).b().readShort();
            short s5 = ((ep)object).b().readShort();
            ((ep)object).b().readByte();
            ((ep)object).b().readByte();
            ((ep)object).b().readUTF();
            short s6 = ((ep)object).b().readShort();
            fa fa2 = fa.a(s2, (byte)2);
            if (fa2 == null) return;
            if (fa2.cK) {
                return;
            }
            fa2.cB = object2;
            fa2.aY = s4;
            fa2.aZ = s5;
            fa2.bf = s4;
            fa2.bg = s5;
            fa2.by = s3;
            fa2.bs = n3;
            fa2.br = n4;
            fa2.bv = n3 / 10;
            fa2.cS = s6;
            fa2.cu = (byte)2;
            if (s6 != -1) {
                byte by2 = ((ep)object).b().readByte();
                n3 = ((ep)object).b().readShort();
                fa2.dB = by2;
                fa2.cT = n3;
                return;
            }
            fa2.a((int)((ep)object).b().readByte(), (int)((ep)object).b().readByte(), (int)((ep)object).b().readByte());
            object2 = new byte[12];
            n3 = 0;
            while (true) {
                if (n3 >= ((Object)object2).length) break;
                object2[n3] = -1;
                ++n3;
            }
            n4 = ((ep)object).b().readByte();
            n3 = n2;
            while (true) {
                if (n3 >= n4) {
                    fa2.a((byte[])object2);
                    s3 = ((ep)object).b().readShort();
                    if (s3 == -1) break;
                    n3 = ((ep)object).b().readInt();
                    object2 = ((ep)object).b().readUTF();
                    byte by3 = ((ep)object).b().readByte();
                    fa2.cO = object = new en(n3, s3, (String)object2, by3);
                    return;
                }
                object2[((ep)object).b().readByte()] = ((ep)object).b().readByte();
                ++n3;
            }
            fa2.cO = null;
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static void e(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 37[TRYBLOCK] [44 : 933->969)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void f(ep ep2) {
        boolean bl2 = false;
        try {
            Object object;
            short s2;
            int n2 = ep2.b().readShort();
            int n3 = ep2.b().readUnsignedByte();
            short s3 = ep2.b().readShort();
            short s4 = ep2.b().readShort();
            int n4 = ep2.b().readInt();
            int n5 = ep2.b().readInt();
            byte by2 = ep2.b().readByte();
            int n6 = ep2.b().readInt();
            au au2 = (au)fa.a(n2, (byte)1);
            if (au2 == null) return;
            if (au2.cK) {
                return;
            }
            au2.by = (short)n3;
            au2.bf = s3;
            au2.bg = s4;
            au2.br = n4;
            au2.bs = n5;
            au2.cW = true;
            au2.a(n3);
            au2.dA = n6;
            if (n6 == -2) {
                au2.cx = 1;
            }
            if (n6 == -3) {
                ep2.b().readUTF();
                au2.cx = (byte)2;
                fa.do.d();
                fa.dp = "";
                cn.i = au2;
                fu.c(df.dH);
            }
            if (n6 == -4) {
                au2.cx = (byte)3;
                au2.H = ep2.b().readShort();
                au2.I = ep2.b().readShort();
            }
            if (n6 == -5) {
                au2.cx = (byte)4;
                au2.H = ep2.b().readShort();
                au2.I = ep2.b().readShort();
            }
            if ((s2 = ep2.b().readShort()) >= 0) {
                n2 = ep2.b().readInt();
                au2.cO = object = new en(n2, s2, ep2.b().readUTF(), ep2.b().readByte());
            } else {
                au2.cO = null;
            }
            au2.dn = object = new dp(by2);
            if (au2.br <= 0) {
                au2.br = 0;
                au2.bt = 0;
                if (au2.cF != 4) {
                    fa.a(au2, cn.g.ct, ak.f(3));
                }
            }
            if (au2.di == 7) {
                ey.a(au2.ct, (byte)1);
                au2.cB = ep2.b().readUTF();
            }
            s4 = ep2.b().readByte();
            n2 = ep2.b().readByte();
            n6 = ep2.b().readByte();
            if (s4 == 1) {
                bl2 = true;
            }
            au2.dE = bl2;
            au2.bi = n2;
            au2.cG = n6;
            au2.R = object = ep2.b().readUTF();
            if (!((String)object).equals("") || au2.l_()) {
                au2.d(n2);
            }
            long l2 = ep2.b().readLong();
            au2.cs = ep2.b().readByte();
            au2.a(l2);
            bj.a(au2);
            return;
        }
        catch (Exception exception) {
            new StringBuffer("loi cho nay ne monsterinfo ").append(exception.toString()).toString();
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void g(ep object) {
        try {
            short s2 = ((ep)object).b().readShort();
            if (s2 == cn.g.ct) {
                return;
            }
            object = fa.a(s2, (byte)0);
            if (object != null && !((fa)object).cK) {
                s s3 = (s)fa.a(((fa)object).ct, (byte)9);
                if (s3 != null) {
                    cn.a(35, s3.aY, s3.aZ - 20);
                    s3.cL = true;
                }
                cn.a(35, ((fa)object).aY, ((fa)object).aZ - 20);
                ((fa)object).cL = true;
            }
            if ((object = fa.a(s2, (byte)1)) == null) return;
            if (((fa)object).cK) return;
            cn.a(35, ((fa)object).aY, ((fa)object).aZ - 20);
            ((fa)object).cL = true;
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static void h(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 11[TRYBLOCK] [19 : 552->598)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Exception decompiling
     */
    public static void j(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 15[TRYBLOCK] [19 : 662->670)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void k(ep object) {
        try {
            short s2 = ((ep)object).b().readShort();
            short s3 = ((ep)object).b().readShort();
            fa fa2 = fa.a(s3, (byte)1);
            if (cn.q.d(1, 2) && s2 == cn.g.ct) {
                object = cn.q;
                ++((fc)object).b;
                cn.q.g();
                bq.o = (byte)-1;
            }
            if (fa2 == null) return;
            if (fa2.cK) {
                return;
            }
            if (fa2.br != 0) {
                fa2.br = 0;
            }
            fa2.dx = 100;
            if (fa2.cF == 4 || fa2.dj) {
                if (fa2.cx != 0) {
                    fa2.cK = true;
                    if (fa2.cx == 2) {
                        fa.de = null;
                    }
                }
                fa2.aW = fu.ak;
                return;
            }
            fa2.br = 0;
            if (fa2.cx != 0) {
                fa2.cK = true;
                if (fa2.cx == 2) {
                    fa.de = null;
                }
            } else {
                fa.a((au)fa2, (int)s2, ak.f(3));
            }
            if (s2 != cn.g.ct) return;
            if (fa2.dA < 0) return;
            ex.a(s3);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void l(ep ep2) {
        int n2 = 0;
        try {
            byte by2 = ep2.b().readByte();
            int n3 = ep2.b().readShort();
            byte by3 = ep2.b().readByte();
            int n4 = ep2.b().readByte();
            et et2 = new et("ReadMessenge vecObjectBeAttacked");
            while (true) {
                Object object;
                Object object2;
                if (n2 >= n4) {
                    object2 = (s)fa.a(n3, (byte)9);
                    object = fa.a(n3, (byte)0);
                    n2 = ep2.b().readInt();
                    n3 = ep2.b().readInt();
                    if (object != null) {
                        ((fa)object).br = n2;
                        ((fa)object).bt = n3;
                    }
                    if (object2 == null) return;
                    ((au)object2).Q = et2;
                    ((s)object2).a((byte)2);
                    ((s)object2).b(by2);
                    return;
                }
                short s2 = ep2.b().readShort();
                int n5 = ep2.b().readInt();
                int n6 = ep2.b().readInt();
                object = new dp(14);
                object2 = new bf(s2, by3, (dp)object);
                ((bf)object2).a(n5, n6);
                object = fa.a(s2, by3);
                if (object != null && !((fa)object).cK) {
                    et2.a(object2);
                }
                ++n2;
            }
        }
        catch (Exception exception) {
            new StringBuffer("loi ham pet attack ").append(exception.toString()).toString();
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static void m(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * java.lang.UnsupportedOperationException
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.considerAsDoLoopStart(LoopIdentifier.java:383)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.LoopIdentifier.identifyLoops1(LoopIdentifier.java:65)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:681)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void n(ep object) {
        Object object2;
        Object object3;
        short s2;
        try {
            s2 = ((ep)object).b().readShort();
            object3 = new StringBuffer();
            ((StringBuffer)object3).append(s2).toString();
            object3 = new byte[((ep)object).b().available()];
            ((ep)object).b().read((byte[])object3);
            if (s2 == 9999) {
                fa.de = aq.a((byte[])object3);
                return;
            }
            if (bk.m(s2)) {
                object = di.a;
                object2 = new an(s2, (byte[])object3);
                ((et)object).a(object2);
            }
            object = aq.a((byte[])object3);
            if (s2 >= 13000) {
                object3 = bw.ac;
                object2 = new StringBuffer();
                object2 = ((StringBuffer)object2).append(s2 - 2000).toString();
                fe fe2 = new fe((aq)object);
                ((el)object3).a((String)object2, fe2);
                return;
            }
            if (s2 >= 10700) {
                object3 = bw.aj;
                object2 = new StringBuffer();
                String string = ((StringBuffer)object2).append(s2 - 10700).toString();
                object2 = new fe((aq)object);
                ((el)object3).a(string, object2);
                return;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
        if (s2 >= 10600) {
            cs.s = object;
            fu.r.a();
            return;
        }
        if (s2 >= 10500) {
            cs.r = object;
            return;
        }
        if (s2 >= 10400) {
            cs.q = object;
            return;
        }
        if (s2 >= 10200) {
            object3 = s.x;
            object2 = new StringBuffer();
            String string = ((StringBuffer)object2).append(s2 - 10200).toString();
            object2 = new fe((aq)object);
            ((el)object3).a(string, object2);
            return;
        }
        if (s2 >= 10000) {
            object3 = bw.ai;
            object2 = new StringBuffer();
            String string = ((StringBuffer)object2).append(s2 - 10000).toString();
            object2 = new fe((aq)object);
            ((el)object3).a(string, object2);
            return;
        }
        if (s2 >= 9500) {
            object3 = bw.ah;
            object2 = new StringBuffer();
            String string = ((StringBuffer)object2).append(s2 - 9500).toString();
            object2 = new fe((aq)object);
            ((el)object3).a(string, object2);
            return;
        }
        if (s2 >= 7000) {
            object3 = bw.ag;
            object2 = new StringBuffer();
            object2 = ((StringBuffer)object2).append(s2 - 7000).toString();
            fe fe3 = new fe((aq)object);
            ((el)object3).a((String)object2, fe3);
            return;
        }
        if (s2 >= 6000) {
            object3 = ew.a;
            object2 = new StringBuffer();
            String string = ((StringBuffer)object2).append(s2 - 6000).toString();
            object2 = new fe((aq)object);
            ((el)object3).a(string, object2);
            return;
        }
        if (s2 >= 5500) {
            object3 = bw.af;
            object2 = new StringBuffer();
            object2 = ((StringBuffer)object2).append(s2 - 5500).toString();
            fe fe4 = new fe((aq)object);
            ((el)object3).a((String)object2, fe4);
            return;
        }
        if (s2 >= 5000) {
            object3 = bw.ae;
            object2 = new StringBuffer();
            object2 = ((StringBuffer)object2).append(s2 - 5000).toString();
            fe fe5 = new fe((aq)object);
            ((el)object3).a((String)object2, fe5);
            return;
        }
        if (s2 >= 4000) {
            object3 = bw.ad;
            object2 = new StringBuffer();
            object2 = ((StringBuffer)object2).append(s2 - 4000).toString();
            fe fe6 = new fe((aq)object);
            ((el)object3).a((String)object2, fe6);
            return;
        }
        if (s2 >= 3000) {
            object3 = cn.o;
            object2 = new StringBuffer();
            object2 = ((StringBuffer)object2).append(s2 - 3000).toString();
            fe fe7 = new fe((aq)object);
            ((el)object3).a((String)object2, fe7);
            return;
        }
        if (s2 >= 2000) {
            object3 = bw.ac;
            object2 = new StringBuffer();
            String string = ((StringBuffer)object2).append(s2 - 2000).toString();
            object2 = new fe((aq)object);
            ((el)object3).a(string, object2);
            return;
        }
        if (s2 >= 1000) {
            object3 = au.K;
            object2 = new StringBuffer();
            String string = ((StringBuffer)object2).append(s2 - 1000).toString();
            object2 = new fe((aq)object);
            ((el)object3).a(string, object2);
            return;
        }
        object3 = cn.n;
        object2 = new StringBuffer();
        String string = ((StringBuffer)object2).append(s2).toString();
        object2 = new fe((aq)object);
        ((el)object3).a(string, object2);
    }

    /*
     * Exception decompiling
     */
    public static void p(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 7[TRYBLOCK] [14 : 377->386)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void q(ep object) {
        short s2;
        Object object2;
        byte by2;
        byte by3;
        byte by4;
        CharSequence charSequence;
        Object object3;
        long l2;
        int n2 = ((ep)object).b().readShort();
        int n3 = 0;
        while (true) {
            if (n3 >= n2) break;
            short s3 = ((ep)object).b().readShort();
            short s4 = ((ep)object).b().readShort();
            l2 = ((ep)object).b().readLong();
            object3 = ((ep)object).b().readUTF();
            charSequence = ((ep)object).b().readUTF();
            by4 = ((ep)object).b().readByte();
            by3 = ((ep)object).b().readByte();
            by2 = ((ep)object).b().readByte();
            short s5 = ((ep)object).b().readShort();
            boolean bl2 = ((ep)object).b().readBoolean();
            object2 = new fp(s3, s4, l2, (String)object3, (String)charSequence, by4, by3, by2, s5, bl2);
            object3 = fp.m;
            charSequence = new StringBuffer();
            ((el)object3).a(((StringBuffer)charSequence).append(s3).toString(), object2);
            ++n3;
        }
        n2 = ((ep)object).b().readUnsignedByte();
        bw.d = new String[n2];
        bw.e = new byte[n2];
        bw.f = new byte[n2];
        n3 = 0;
        while (true) {
            if (n3 >= n2) break;
            bw.d[n3] = ((ep)object).b().readUTF();
            bw.e[n3] = ((ep)object).b().readByte();
            bw.f[n3] = ((ep)object).b().readByte();
            ++n3;
        }
        n2 = ((ep)object).b().readShort();
        n3 = 0;
        while (true) {
            if (n3 >= n2) {
                fo.u = ((ep)object).b().readShort();
                fo.v = ((ep)object).b().readShort();
                fo.w = ((ep)object).b().readShort();
                fo.x = ((ep)object).b().readShort();
                fo.y = ((ep)object).b().readShort();
                fo.z = ((ep)object).b().readShort();
                fo.A = ((ep)object).b().readShort();
                fo.B = ((ep)object).b().readByte();
                bs.l = 0;
                n2 = ((ep)object).b().readByte();
                object2 = new StringBuffer("size pet template = ");
                ((StringBuffer)object2).append(n2).toString();
                n3 = 0;
                break;
            }
            short s6 = ((ep)object).b().readShort();
            short s7 = ((ep)object).b().readShort();
            l2 = ((ep)object).b().readLong();
            object2 = ((ep)object).b().readUTF();
            object3 = ((ep)object).b().readUTF();
            by4 = ((ep)object).b().readByte();
            by3 = ((ep)object).b().readByte();
            by2 = ((ep)object).b().readByte();
            s2 = ((ep)object).b().readShort();
            byte by5 = ((ep)object).b().readByte();
            byte by6 = ((ep)object).b().readByte();
            object2 = j.a(s6, (String)object2, s7, 7, l2, by3, (String)object3, s2, by4, (short)1, by2, by5);
            ((bw)object2).d(by6);
            object3 = fp.n;
            charSequence = new StringBuffer();
            ((el)object3).a(((StringBuffer)charSequence).append(s6).toString(), object2);
            ++n3;
        }
        while (true) {
            if (n3 >= n2) {
                n2 = ((ep)object).b().readByte();
                fa.dG = new short[n2];
                break;
            }
            s2 = ((ep)object).b().readShort();
            by2 = ((ep)object).b().readByte();
            object2 = fp.p;
            object3 = new StringBuffer();
            charSequence = ((StringBuffer)object3).append(s2).toString();
            object3 = new Byte(by2);
            ((el)object2).a((String)charSequence, object3);
            ++n3;
            continue;
            break;
        }
        for (n3 = 0; n3 < n2; ++n3) {
            try {
                fa.dG[n3] = ((ep)object).b().readShort();
                continue;
            }
            catch (Exception exception) {}
            break;
        }
        try {
            cf.X = ((ep)object).b().readByte();
        }
        catch (Exception exception) {
            cf.X = 0;
        }
        try {
            n2 = ((ep)object).b().readByte();
            cn.b = new short[n2];
            n3 = 0;
        }
        catch (Exception exception) {
            try {
                cn.b = new short[0];
                return;
            }
            catch (Exception exception2) {
                l.a().c();
                object = new et("ReadMessenge vec7");
                if (x.g && fu.a != fu.b) {
                    ((et)object).a(new bt(df.cM, 0));
                }
                ((et)object).a(new bt(df.bS, 6));
                fu.a(df.cl, (et)object);
                exception2.printStackTrace();
                return;
            }
        }
        while (true) {
            if (n3 >= n2) {
                return;
            }
            cn.b[n3] = (short)((ep)object).b().readUnsignedByte();
            ++n3;
            continue;
            break;
        }
    }

    /*
     * Exception decompiling
     */
    public static void r(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 43[TRYBLOCK] [44 : 1061->1067)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void s(ep object) {
        try {
            int n2;
            bs.g();
            bs.h();
            Object object2 = new bq(0, 0, "unname", 0, 0);
            cn.g = object2;
            bw.V.d();
            bw.W.d();
            x.a.d();
            int n3 = ((ep)object).b().readByte();
            et et2 = new et("ReadMessenge vList");
            int n4 = n2 = (fu.X - 150) / 4;
            int n5 = 0;
            block4: while (true) {
                if (n5 >= n3) {
                    fu.i.a(et2);
                    if (n3 == 0) {
                        fu.j = object = new eq();
                        ((eq)object).a((byte)0);
                        return;
                    }
                    fu.i.c();
                    return;
                }
                int n6 = fu.aa;
                int n7 = ((ep)object).b().readInt();
                Object object3 = ((ep)object).b().readUTF();
                byte by2 = ((ep)object).b().readByte();
                byte by3 = ((ep)object).b().readByte();
                byte by4 = ((ep)object).b().readByte();
                byte by5 = ((ep)object).b().readByte();
                object2 = new byte[12];
                int n8 = 0;
                while (true) {
                    if (n8 >= ((Object)object2).length) break;
                    object2[n8] = -1;
                    ++n8;
                }
                n8 = 0;
                while (true) {
                    if (n8 >= by5) {
                        short s2 = ((ep)object).b().readShort();
                        byte by6 = ((ep)object).b().readByte();
                        ((ep)object).b().readByte();
                        ((ep)object).b().readByte();
                        bm bm2 = new bm(n7, 0, (String)object3, 0, 0);
                        short s3 = ((ep)object).b().readShort();
                        if (s3 >= 0) {
                            bm2.cO = object3 = new en(0, s3, ((ep)object).b().readUTF(), ((ep)object).b().readByte());
                        }
                        bm2.bx = by6;
                        bm2.a((int)by2, (int)by4, (int)by3);
                        bm2.a((byte[])object2);
                        bm2.by = s2;
                        bm2.aY = n4 + 25;
                        bm2.aZ = n6 - 25 - (n5 + 1) % 2 * 20 + 50;
                        et2.a(bm2);
                        n4 = n2 + 50 + n4;
                        ++n5;
                        continue block4;
                    }
                    object2[((ep)object).b().readByte()] = ((ep)object).b().readByte();
                    ++n8;
                }
                break;
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void t(ep ep2) {
        try {
            int n2 = ep2.b().readByte();
            int n3 = 0;
            while (true) {
                if (n3 >= n2) {
                    return;
                }
                String string = ep2.b().readUTF();
                String string2 = ep2.b().readUTF();
                byte by2 = ep2.b().readByte();
                byte by3 = ep2.b().readByte();
                short s2 = ep2.b().readShort();
                short s3 = ep2.b().readShort();
                byte by4 = ep2.b().readByte();
                byte by5 = ep2.b().readByte();
                byte by6 = ep2.b().readByte();
                Object object = fa.a(by2, (byte)2);
                if (object == null) {
                    object = new ez(string, string2, by2, by3, s2, s3, by4, by5, by6);
                } else {
                    ((fa)object).cB = string;
                    ((fa)object).cC = string2;
                    ((fa)object).cS = by3;
                    ((fa)object).aY = s2;
                    ((fa)object).aZ = s3;
                }
                ((fa)object).cK = false;
                ((fa)object).cT = ep2.b().readByte() + 500;
                ((fa)object).cD = ep2.b().readUTF();
                ((fa)object).co = ep2.b().readByte();
                boolean bl2 = ep2.b().readByte() == 1;
                ((fa)object).bG = bl2;
                ((fa)object).cu = (byte)2;
                cn.a((fa)object);
                object = new fl(by2, s2, s3);
                ey.a((fl)object);
                if (by2 == -52) {
                    object = new dv(0, 2, s2 + 48, s3 + 10);
                    if (!cn.j.b(object)) {
                        cn.a((fa)object);
                    }
                    if (!cn.j.b(object = new dv(2, 0, s2 + 43, s3 - 4))) {
                        cn.a((fa)object);
                    }
                    if (!cn.j.b(object = new dv(3, 3, s2 - 18, s3 + 7))) {
                        cn.a((fa)object);
                    }
                }
                ++n3;
            }
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public static void u(ep var0) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 7[TRYBLOCK] [7 : 124->166)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void v(ep object) {
        try {
            short s2 = ((ep)object).b().readShort();
            byte by2 = ((ep)object).b().readByte();
            int n2 = ((ep)object).b().readByte();
            et et2 = new et("ReadMessenge cmd");
            int n3 = 0;
            while (true) {
                if (n3 >= n2) {
                    object = ((ep)object).b().readUTF();
                    fu.p.a(et2, 2, by2, s2, (String)object);
                    return;
                }
                bt bt2 = new bt(((ep)object).b().readUTF(), null);
                et2.a(bt2);
                ++n3;
            }
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void w(ep ep2) {
        int n2;
        int n3;
        try {
            n3 = ep2.b().readByte();
            af.c = new cz[n3];
            af.d = new cz[n3];
            n2 = 0;
        }
        catch (Exception exception) {
            return;
        }
        while (true) {
            if (n2 >= n3) {
                return;
            }
            int n4 = ep2.b().readUnsignedByte();
            int n5 = ep2.b().readInt();
            cz cz2 = new cz(n4, n5);
            if (cz2.a >= 16 && cz2.a <= 20) {
                af.e[cz2.a - 16] = j.a(cz2.b);
            }
            af.c[n2] = cz2;
            af.d[n2] = cz2;
            ++n2;
            continue;
            break;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void x(ep object) {
        try {
            short s2 = ((ep)object).b().readShort();
            fa fa2 = fa.a(s2, (byte)0);
            if (fa2 == null) return;
            if (fa2.cK) return;
            fa2.bz = ((ep)object).b().readShort();
            int n2 = ((ep)object).b().readInt();
            menu.logXp(n2);
            if (fu.C) {
                if (fa2 != cn.g) return;
            }
            object = new StringBuffer(String.valueOf(n2));
            cn.a(((StringBuffer)object).append("xp").toString(), fa2.aY, fa2.aZ - fa2.be, 1, (int)s2);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static void y(ep ep2) {
        try {
            short s2 = ep2.b().readShort();
            fa fa2 = fa.a(s2, (byte)0);
            if (fa2 == null) return;
            if (fa2.cK) return;
            fa2.by = ep2.b().readByte();
            cn.a(42, (int)s2, (byte)0, (int)s2, (byte)0, 0, 0);
            if (fa2 != cn.g) return;
            if (!cn.q.d(5, 8)) return;
            cn.q.f();
            cn.q.g();
            if (bq.o != -1) return;
            bq.o = 0;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public static void z(ep ep2) {
        try {
            byte[] byArray = new byte[ep2.b().readShort()];
            ep2.b().read(byArray);
            cs.a(byArray);
            cn.aM.d();
            cf.Y = -1;
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void L(ep var1_1) {
        block32: {
            block31: {
                var2_3 = null;
                try {
                    var3_4 = var1_1.b().readByte();
                    if (var3_4 == 0) {
                        bq.N = var1_1 = new w(cn.g.cB, cn.g.by, fu.q.d, cs.b());
                        fu.a(df.ck);
                    } else if (var3_4 == 1) {
                        this.y = var1_1.b().readUTF();
                        fu.h.a(this.y, (byte)2, df.er, 0);
                    } else {
                        if (var3_4 == 2) {
                            var4_5 = var1_1.b().readByte();
                            var3_4 = 0;
                            break block31;
                        }
                        if (var3_4 == 3) {
                            fu.a(df.ch);
                            bq.N = null;
                        } else if (var3_4 == 4) {
                            fu.a(df.ci);
                            bq.N = null;
                        } else if (var3_4 == 5) {
                            fu.a(df.cj);
                            bq.N = null;
                        }
                    }
lbl27:
                    // 8 sources

                    while (true) {
                        if (bq.N == null) return;
                        var1_1 = bq.N;
                        var3_4 = 0;
                        while (true) {
                            if (var3_4 >= var1_1.b.c()) {
                                var3_4 = 0;
                                break;
                            }
                            ((aj)var1_1.b.a((int)var3_4)).j = false;
                            ++var3_4;
                        }
lbl38:
                        // 2 sources

                        while (true) {
                            if (var3_4 >= cn.j.c()) {
                                return;
                            }
                            var2_3 = (fa)cn.j.a(var3_4);
                            if (var2_3.cu == 0 && var2_3 != cn.g) {
                                var2_3.cX = false;
                                var4_5 = 0;
                                break block32;
                            }
                            ** GOTO lbl68
                            break;
                        }
                        break;
                    }
                }
                catch (Exception var1_2) {
                    return;
                }
            }
            while (true) {
                if (var3_4 >= var4_5) {
                    bq.N = var2_3;
                    ah.a = -1;
                    ** continue;
                }
                if (var3_4 == 0) {
                    var2_3 = new w(var1_1.b().readUTF(), var1_1.b().readShort(), var1_1.b().readUnsignedByte(), var1_1.b().readByte());
                } else {
                    var2_3.a(var1_1.b().readUTF(), var1_1.b().readShort(), var1_1.b().readUnsignedByte(), var1_1.b().readByte());
                }
                ++var3_4;
            }
        }
        while (true) {
            if (var4_5 >= var1_1.b.c()) ** GOTO lbl68
            {
                block33: {
                    var5_6 = (aj)var1_1.b.a(var4_5);
                    if (var5_6.j || var5_6.b.compareTo(var2_3.cB) != 0) break block33;
                    var2_3.cX = true;
                    var5_6.j = true;
lbl68:
                    // 3 sources

                    ++var3_4;
                    ** continue;
                }
                ++var4_5;
                continue;
            }
            break;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void M(ep object) {
        byte by2;
        block21: {
            cz[] czArray;
            byte by3;
            byte by4;
            short s2;
            byte by5;
            String string;
            short s3;
            Object object2;
            short s4;
            short s5;
            byte by6;
            byte by7;
            block22: {
                cz[] czArray2;
                byte by8;
                short s6;
                byte by9;
                byte by10;
                block23: {
                    try {
                        by2 = ((ep)object).b().readByte();
                        if (by2 == 0) {
                            this.z = ((ep)object).b().readUTF();
                            fu.h.a(this.z, (byte)3, df.es, 0);
                            return;
                        }
                        if (by2 == 1) {
                            ed ed2;
                            object = ((ep)object).b().readUTF();
                            fu.y = ed2 = new ed();
                            ed2.a((String)object);
                            fu.y.a(fu.a);
                            return;
                        }
                        if (by2 != 2 && by2 != 3) break block21;
                        by7 = ((ep)object).b().readByte();
                        by6 = ((ep)object).b().readByte();
                        s5 = ((ep)object).b().readShort();
                        s4 = ((ep)object).b().readShort();
                        short s7 = 1;
                        by10 = 0;
                        by9 = 0;
                        s6 = 0;
                        by8 = 0;
                        object2 = "";
                        String string2 = null;
                        czArray2 = null;
                        if (by6 == 4) {
                            s3 = ((ep)object).b().readShort();
                            object2 = fp.m;
                            object = new StringBuffer();
                            object = (fp)((el)object2).a(((StringBuffer)object).append(s5).toString());
                            string = ((fp)object).j;
                            object2 = ((fp)object).c;
                            by5 = by8;
                            s2 = s6;
                            by4 = by9;
                            by3 = by10;
                            czArray = czArray2;
                            break block22;
                        }
                        if (by6 == 3) {
                            String string3 = ((ep)object).b().readUTF();
                            by10 = ((ep)object).b().readByte();
                            by8 = ((ep)object).b().readByte();
                            s6 = ((ep)object).b().readShort();
                            by9 = ((ep)object).b().readByte();
                            int n2 = ((ep)object).b().readByte();
                            czArray2 = new cz[n2];
                            int n3 = 0;
                            while (true) {
                                object2 = string3;
                                s3 = s7;
                                string = string2;
                                czArray = czArray2;
                                by3 = by10;
                                by4 = by8;
                                s2 = s6;
                                by5 = by9;
                                if (n3 < n2) {
                                    czArray2[n3] = new cz(((ep)object).b().readUnsignedByte(), ((ep)object).b().readInt());
                                    ++n3;
                                    continue;
                                }
                                break block22;
                                break;
                            }
                        }
                        s3 = s7;
                        string = string2;
                        czArray = czArray2;
                        by3 = by10;
                        by4 = by9;
                        s2 = s6;
                        by5 = by8;
                        if (by6 != 7) break block22;
                        s3 = ((ep)object).b().readShort();
                        object = bw.b(s5);
                        if (object == null) break block23;
                        string = ((bw)object).h;
                        object2 = ((bw)object).g;
                        czArray = czArray2;
                        by3 = by10;
                        by4 = by9;
                        s2 = s6;
                        by5 = by8;
                        break block22;
                    }
                    catch (Exception exception) {
                        return;
                    }
                }
                string = "";
                object2 = "";
                czArray = czArray2;
                by3 = by10;
                by4 = by9;
                s2 = s6;
                by5 = by8;
            }
            object = new j(s5, (String)object2, s3, s4, by6, string, czArray, by3, by4, s2, by5, 0, 0);
            ed.a((j)object, by2, by7);
            return;
        }
        if (by2 == 4) {
            fu.y.h = ((ep)object).b().readByte();
            if (fu.y.h == 1) {
                fu.y.aa = null;
                fu.y.Y = null;
            }
            if (fu.y.h != 2) return;
            fu.y.aa = null;
            fu.y.Y = fu.y.i;
            fu.y.b();
            return;
        }
        if (by2 == 5) {
            byte by11 = ((ep)object).b().readByte();
            if (by11 == 0) {
                bt bt2;
                fu.y.Y = null;
                fu.y.Z = null;
                object = fu.y;
                ((cg)object).aa = bt2 = new bt(df.at, 8);
                fu.y.b();
                fu.y.b = 0;
                object = new StringBuffer(String.valueOf(df.cQ));
                fu.a(((StringBuffer)object).append(fu.y.a).append(df.cR).toString());
                return;
            }
            if (by11 == 1) {
                fu.y.b = 1;
                return;
            }
            if (by11 != 2) return;
            if (fu.y.c.c != null) {
                fu.y.c.a(fu.y.c.c);
            } else {
                fu.y.c.c();
            }
            fu.y = null;
            fu.a(df.cr);
            return;
        }
        if (by2 == 6) {
            if (fu.y.c.c != null) {
                fu.y.c.a(fu.y.c.c);
            } else {
                fu.y.c.c();
            }
            fu.y = null;
            fu.a(df.cn);
            return;
        }
        if (by2 == 7) {
            fu.y.g[1] = ((ep)object).b().readInt();
            return;
        }
        if (by2 == 8) {
            fu.y.g[0] = ((ep)object).b().readInt();
            return;
        }
        if (by2 != 9) return;
        fu.y.j[1] = object = ((ep)object).b().readUTF();
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void O(ep ep2) {
        try {
            er.a(ep2, (byte)0, (byte)0);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     */
    @Override
    public final void a(int n2, int n3) {
        switch (n2) {
            case 0: {
                q.a().a((byte)1, this.z, (byte)0, (short)0, 0);
                fu.j();
                return;
            }
            case 1: {
                q.a().b((byte)2, this.y);
                fu.j();
                return;
            }
            case 2: {
                fu.j();
                if (n3 < 0) return;
                q.a().c(this.b, this.c, (byte)n3);
                return;
            }
            case 3: {
                byte by2;
                fa.cr = by2 = (byte)(fa.cr + 1);
                if (by2 >= fa.cq.length - 1) {
                    fu.p.a(null, fa.cq[fa.cq.length - 1], n3, (byte)2, false, 2);
                    return;
                }
                et et2 = new et("ReadMessenge menu");
                et2.a(new bt(df.ab, 3, n3, (cg)this));
                fu.p.a(et2, fa.cq[fa.cr], n3, (byte)2, false, 2);
                return;
            }
            case 4: {
                fu.p.f();
                q.a().b((byte)2, (short)0);
                fu.a(df.aH, new bt(df.aa, -1));
                return;
            }
        }
    }

    /*
     * Exception decompiling
     */
    public final void aR(ep var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 1[TRYBLOCK] [2 : 140->197)] java.lang.Exception
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void ah(ep object) {
        String string;
        String[] stringArray;
        short s2;
        int n2 = 0;
        try {
            s2 = ((ep)object).b().readShort();
            int n3 = ((ep)object).b().readByte();
            stringArray = new String[n3];
            while (true) {
                block5: {
                    if (n2 < n3) break block5;
                    string = ((ep)object).b().readUTF();
                    object = ((ep)object).b().readUTF();
                    if (s2 == 1) {
                        fu.j();
                        bt bt2 = new bt(string, 0);
                        fu.a(stringArray, bt2, s2, (short)-1, (String)object);
                        return;
                    }
                    break;
                }
                stringArray[n2] = ((ep)object).b().readUTF();
                ++n2;
            }
        }
        catch (Exception exception) {
            return;
        }
        {
            fu.j();
            bt bt3 = new bt(string, 0);
            fu.a(stringArray, bt3, s2, (short)-1, (String)object);
            return;
        }
    }

    public final void aj(ep ep2) {
        this.a(ep2, bw.W, (byte)9);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void ak(ep var1_1) {
        block19: {
            block21: {
                block20: {
                    var2_3 = 0;
                    try {
                        var1_1.b().readByte();
                        var3_4 = var1_1.b().readByte();
                        var4_5 = var1_1.b().readByte();
                        var5_6 = bw.X;
                        if (var3_4 != 0) break block19;
                        fp.a(var4_5, var5_6);
                        if (var4_5 == 3) {
                            var1_1.b().readByte();
                            var3_4 = var1_1.b().readByte();
                            break block20;
                        }
                        if (var4_5 != 9) return;
                        break block21;
                    }
                    catch (Exception var1_2) {
                        return;
                    }
                }
                while (true) {
                    if (var2_3 >= var3_4) {
                        return;
                    }
                    var5_6.a(er.aT((ep)var1_1));
                    ++var2_3;
                }
            }
            var1_1.b().readByte();
            var3_4 = var1_1.b().readByte();
            var2_3 = 0;
            while (true) {
                if (var2_3 < var3_4) ** GOTO lbl-1000
                if (cn.X == false) return;
                var2_3 = 0;
                while (var2_3 < bw.X.c()) {
                    var6_7 = (eb)var5_6.a(var2_3);
                    var7_10 = (s)fa.a(var6_7.O, (byte)9);
                    if (fu.t != null && fu.t.p == 14 && ah.j == 0) {
                        var1_1 = new StringBuffer(" Id item pet in MsgDialog = ");
                        var1_1.append(ah.i.O).toString();
                        if (ah.i.O == var6_7.O) {
                            ah.i = var6_7;
                        }
                    }
                    if (var7_10 == null) {
                        cn.a(s.a((short)var6_7.ao, var6_7.O, var6_7.an, var6_7.am));
                    }
                    ++var2_3;
                }
                return;
lbl-1000:
                // 1 sources

                {
                    var5_6.a(er.aS((ep)var1_1));
                    ++var2_3;
                    continue;
                }
                break;
            }
        }
        if (var3_4 == 1) {
            if (var4_5 == 3) {
                var2_3 = var1_1.b().readByte();
                var1_1 = er.aT((ep)var1_1);
                var6_8 = bw.a(var2_3, (short)var1_1.O, var5_6);
                if (var6_8 == null) {
                    var5_6.a(var1_1);
                    return;
                }
                var5_6.a(var1_1, var5_6.c(var6_8));
                return;
            }
            if (var4_5 != 9) return;
            var2_3 = var1_1.b().readByte();
            var6_9 = er.aS((ep)var1_1);
            var1_1 = bw.a(var2_3, (short)var6_9.O, var5_6);
            if (var1_1 == null) {
                var5_6.a(var6_9);
            } else {
                var5_6.a(var6_9, var5_6.c(var1_1));
            }
            if (cn.X == false) return;
            cn.a(s.a((short)var6_9.ao, var6_9.O, var6_9.an, var6_9.am));
            return;
        }
        if (var3_4 != 2) return;
        if ((var1_1 = bw.a(var1_1.b().readByte(), var1_1.b().readShort(), var5_6)) != null) {
            var5_6.d(var1_1);
        }
        if ((var1_1 = (eb)var1_1) == null) return;
        if (var1_1.ao < 0) return;
        var1_1 = (s)fa.e(var1_1.O, 9);
        if (var1_1 == null) return;
        cn.j.d(var1_1);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void al(ep object) {
        try {
            fu.j();
            this.b = ((ep)object).b().readShort();
            this.c = ((ep)object).b().readByte();
            String string = ((ep)object).b().readUTF();
            object = new et("ReadMessenge vec4");
            bt bt2 = new bt("Ok", 2, 1, (cg)this);
            ((et)object).a(bt2);
            bt2 = new bt(df.at, 2, 0, (cg)this);
            ((et)object).a(bt2);
            fu.a(string, (et)object);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void an(ep object) {
        short s2;
        try {
            s2 = ((ep)object).b().readByte();
            if (s2 == 0) {
                short s3 = ((ep)object).b().readShort();
                s2 = ((ep)object).b().readByte();
                object = bw.a(3, s3);
                if (object == null) return;
                if (s2 == 1) {
                    c.m = j.a(s3, ((bw)object).i, ((bw)object).t, ((bw)object).z, ((bw)object).N, ((bw)object).M, 3, ((bw)object).j, ((bw)object).R, false, ((bw)object).v, ((bw)object).q, (short)((bw)object).S, ((bw)object).x, ((bw)object).y, 0, (byte)0, (byte)0);
                    return;
                }
                if (s2 != 0) return;
                c.n = j.a(s3, ((bw)object).i, ((bw)object).t, ((bw)object).z, ((bw)object).N, ((bw)object).M, 3, ((bw)object).j, ((bw)object).R, false, ((bw)object).v, ((bw)object).q, (short)((bw)object).S, ((bw)object).x, ((bw)object).y, 0, (byte)0, (byte)0);
                return;
            }
        }
        catch (Exception exception) {
            return;
        }
        if (s2 == 1) {
            fu.j();
            s2 = ((ep)object).b().readShort();
            if (c.m == null) return;
            if (c.n == null) return;
            object = new et("ReadMessenge menu3");
            Object object2 = new bt(df.fl, 4, this);
            ((et)object).a(object2);
            fr fr2 = fu.p;
            object2 = new StringBuffer(String.valueOf(df.fm));
            fr2.a((et)object, ((StringBuffer)object2).append(c.m.g).append(df.fn).append(c.n.g).append("? ").append(df.fk).append(": ").append(s2).append(" ").append(df.bQ).append(".").toString(), fr.f, (byte)2, false, 0);
            return;
        }
        if (s2 == 2) {
            fu.j();
            c.F = ((ep)object).b().readUTF();
            c.B = 1;
            return;
        }
        if (s2 != 3) return;
        fu.j();
        object = ((ep)object).b().readUTF();
        fu.p.a(null, (String)object, fr.f, (byte)2, false, 0);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void ap(ep object) {
        try {
            byte by2 = ((ep)object).b().readByte();
            Object object2 = fa.a(by2, (byte)2);
            if (object2 == null) return;
            if (((fa)object2).cK) {
                return;
            }
            fa.cq = o.a(((ep)object).b().readUTF(), "\b");
            fa.cr = 0;
            object2 = new et("ReadMessenge menu2");
            object = new bt(df.ab, 3, by2, (cg)this);
            ((et)object2).a(object);
            fu.p.a((et)object2, fa.cq[0], by2, (byte)2, false, 2);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Exception decompiling
     */
    public final void as(ep var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [8[UNCONDITIONALDOLOOP], 7[UNCONDITIONALDOLOOP]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void i(ep ep2) {
        try {
            er.a(ep2, (byte)0, (byte)1);
            return;
        }
        catch (Exception exception) {
            exception.printStackTrace();
            return;
        }
    }

    public final void o(ep ep2) {
        this.a(ep2, bw.V, (byte)0);
    }
}

