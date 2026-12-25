/*
 * Decompiled with CFR 0.152.
 */
import MOD.IMAMBUNGUR.DoubleHit;
import MOD.IMAMBUNGUR.a;
import MOD.IMAMBUNGUR.dropItemBiru;
import MOD.IMAMBUNGUR.recon;
import MOD.IMAMBUNGUR.skillBuff;
import java.io.DataOutputStream;

public final class q
extends ef {
    private static q a;

    public static q a() {
        if (a == null) {
            a = new q();
        }
        return a;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2) {
        this.o((byte)23);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, byte by3) {
        this.o((byte)21);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, byte by3, et et2) {
        block4: {
            this.o((byte)40);
            try {
                this.b.c().writeByte(by2);
                this.b.c().writeByte(by3);
                this.b.c().writeByte(et2.c());
                for (by2 = 0; by2 < (by3 = (byte)et2.c()); by2 = (byte)(by2 + 1)) {
                    bf bf2 = (bf)et2.a(by2);
                    this.b.c().writeShort(bf2.a);
                }
                break block4;
            }
            catch (Exception exception) {}
            {
                continue;
                break;
            }
        }
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, byte by3, String string) {
        this.o((byte)69);
        try {
            this.b.c().writeByte(4);
            this.b.c().writeByte(by3);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, byte by3, short s2) {
        this.o((byte)22);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, byte by3, byte[] byArray) {
        byte by4 = 0;
        this.o((byte)55);
        this.b.c().writeByte(by2);
        this.b.c().writeByte(by3);
        by2 = byArray != null ? (byte)byArray.length : (byte)0;
        this.b.c().writeShort(by2);
        for (by3 = by4; by3 < by2; by3 = (byte)(by3 + 1)) {
            try {
                this.b.c().writeByte(byArray[by3]);
            }
            catch (Exception exception) {}
            continue;
            break;
        }
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, int n2) {
        this.o((byte)13);
        try {
            this.b.c().writeByte(0);
            this.b.c().writeInt(n2);
            Thread thread = new Thread(recon.a());
            thread.start();
            thread = new Thread(skillBuff.a());
            thread.start();
            thread = new Thread(dropItemBiru.a());
            thread.start();
        }
        catch (Exception exception) {}
        this.b();
        fu.a(df.aH, null);
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte var1_1, int var2_2, int var3_3, int var4_4, int var5_5) {
        block7: {
            this.o((byte)-100);
            switch (var1_1) {
                case 0: {
                    try {
                        this.b.c().writeByte(var1_1);
                        this.b.c().writeShort(var2_2);
                        this.b.c().writeShort(var3_3);
                        this.b.c().writeShort(var4_4);
                        this.b.c().writeShort(var5_5);
                    }
                    catch (Exception var6_6) {}
                    ** GOTO lbl16
                }
                case 1: {
                    this.b.c().writeByte(var1_1);
                    this.b.c().writeShort(var2_2);
                }
lbl16:
                // 4 sources

                default: {
                    break block7;
                }
                case 2: 
            }
            this.b.c().writeByte(var1_1);
            this.b.c().writeShort(var2_2);
            this.b.c().writeShort(var3_3);
        }
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, int n2, short s2) {
        this.o((byte)77);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeInt(n2);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, String string) {
        this.o((byte)35);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, String string, byte by3, byte by4, byte by5) {
        this.o((byte)14);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
            this.b.c().writeByte(by3);
            this.b.c().writeByte(by4);
            this.b.c().writeByte(by5);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte var1_1, String var2_2, byte var3_4, short var4_5, int var5_6) {
        this.o((byte)36);
        try {
            this.b.c().writeByte(var1_1);
        }
        catch (Exception var2_3) {
            ** GOTO lbl-1000
        }
        switch (var1_1) lbl-1000:
        // 5 sources

        {
            default: lbl-1000:
            // 2 sources

            {
                while (true) {
                    this.b();
                    return;
                }
            }
            case 0: 
            case 1: {
                this.b.c().writeUTF(var2_2);
                ** GOTO lbl-1000
            }
            case 2: 
            case 3: {
                this.b.c().writeByte(var3_4);
                this.b.c().writeShort(var4_5);
                ** GOTO lbl-1000
            }
            case 7: {
                this.b.c().writeInt(var5_6);
                ** GOTO lbl-1000
            }
            case 9: 
        }
        this.b.c().writeUTF(var2_2);
        ** while (true)
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, short s2) {
        this.o((byte)-52);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, short s2, byte by3) {
        this.o((byte)18);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, short s2, byte by3, short s3) {
        this.o((byte)65);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by3);
            this.b.c().writeShort(s3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(byte by2, short s2, short s3) {
        this.o((byte)24);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
            this.b.c().writeShort(s3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Exception decompiling
     */
    public final void a(int var1_1, et var2_2, String var3_4, short var4_5, int var5_6, byte var6_7) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 3[TRYBLOCK] [4 : 103->113)] java.lang.Exception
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
     * Unable to fully structure code
     */
    public final void a(et var1_1, byte var2_3) {
        this.o((byte)9);
        try {
            this.b.c().writeByte(var2_3);
            this.b.c().writeByte(var1_1.c());
            var2_3 = 0;
        }
        catch (Exception var1_2) {
            ** continue;
        }
        while (true) lbl-1000:
        // 2 sources

        {
            if (var2_3 < var1_1.c()) ** break block6
            dh.d();
lbl10:
            // 2 sources

            while (true) {
                this.b();
                return;
            }
            break;
        }
        {
            var3_4 = (bf)var1_1.a(var2_3);
            this.b.c().writeShort(var3_4.a);
            var2_3 = (byte)(var2_3 + 1);
            ** while (true)
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string) {
        if (DoubleHit.handleModChat(string)) {
            return;
        }
        if (DoubleHit.handleModChat(string)) return;
        if (string == null) return;
        if (string.trim().length() == 0) return;
        this.o((byte)27);
        try {
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {}
        this.b();
        fu.g.a(df.cA, new StringBuffer(String.valueOf(cn.g.cB)).append(": ").toString(), string, (byte)1, false);
        MOD.IMAMBUNGUR.a.a(string);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string, byte by2) {
        this.o((byte)49);
        try {
            this.b.c().writeUTF(string);
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String string, String string2) {
        if (string == null) return;
        if (string2 == null) {
            return;
        }
        this.o((byte)34);
        try {
            this.b.c().writeUTF(string);
            this.b.c().writeUTF(string2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(String object, String string, String string2, String string3, String string4, String string5, int n2, byte by2) {
        byte by3 = 1;
        this.o((byte)1);
        try {
            this.b.c().writeUTF((String)object);
            this.b.c().writeUTF(string);
            this.b.c().writeUTF(string2);
            this.b.c().writeUTF(string3);
            this.b.c().writeUTF(string4);
            this.b.c().writeUTF(string5);
            this.b.c().writeByte(bx.b);
            this.b.c().writeByte(0);
            this.b.c().writeInt(n2);
            this.b.c().writeByte(by2);
            object = this.b.c();
            by2 = fj.h ? (byte)1 : 0;
            ((DataOutputStream)object).writeByte(by2);
            this.b.c().writeByte(fu.H);
            this.b.c().writeByte(bs.l);
            object = this.b.c();
            by2 = fu.C ? by3 : (byte)0;
            ((DataOutputStream)object).writeByte(by2);
            this.b.c().writeShort(fu.J);
            this.b.c().writeUTF(fu.G);
            bv.a = false;
            bv.b = 0L;
            bv.c = false;
        }
        catch (Exception exception) {}
        this.b();
        if (n2 == -1) {
            fu.a(df.bT, new bt(df.aa, 7));
            fu.O = dx.a();
            return;
        }
        fu.a(df.dk, new bt(df.aa, 7));
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(short s2) {
        this.o((byte)5);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(short s2, byte by2) {
        this.o((byte)20);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(short s2, byte by2, byte by3) {
        this.o((byte)52);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by3);
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {}
        this.b();
        if (cn.q.d(0, -5)) {
            fc fc2 = cn.q;
            ++fc2.b;
            fc.a((byte)0, (byte)0);
            cn.q.g();
            return;
        }
        if (!cn.q.d(8, 10)) return;
        fu.j();
        cn.q.d = null;
        cn.q.f();
        cn.q.g();
        cn.q.c();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(short s2, short s3) {
        this.o((byte)4);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeShort(s3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(short s2, short s3, byte by2, byte by3) {
        this.o((byte)45);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeShort(s3);
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(short s2, short s3, et et2) {
        this.o((byte)-31);
        this.b.c().writeShort(s2);
        this.b.c().writeShort(s3);
        s3 = (byte)et2.c();
        this.b.c().writeByte(s3);
        for (s2 = 0; s2 < s3; s2 = (short)(s2 + 1)) {
            try {
                String string = (String)et2.a(s2);
                this.b.c().writeUTF(string);
            }
            catch (Exception exception) {
                exception.printStackTrace();
                break;
            }
            continue;
        }
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a(short s2, String[] stringArray) {
        block4: {
            this.o((byte)-53);
            try {
                int n2;
                this.b.c().writeShort(s2);
                this.b.c().writeByte(stringArray.length);
                for (s2 = 0; s2 < (n2 = stringArray.length); s2 = (short)(s2 + 1)) {
                    this.b.c().writeUTF(stringArray[s2]);
                }
                break block4;
            }
            catch (Exception exception) {}
            {
                continue;
                break;
            }
        }
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(byte by2) {
        this.o((byte)31);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(byte by2, byte by3) {
        this.o((byte)11);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(byte by2, byte by3, short s2) {
        this.o((byte)-91);
        try {
            this.b.c().writeByte(6);
            this.b.c().writeByte(by3);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(byte by2, int n2) {
        this.o((byte)69);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeInt(n2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(byte by2, String string) {
        this.o((byte)48);
        try {
            this.b.c().writeByte(by2);
            if (by2 != 0 && by2 != 5 && by2 != 4) {
                this.b.c().writeUTF(string);
            }
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(byte by2, short s2) {
        this.o((byte)73);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(byte by2, short s2, byte by3) {
        this.o((byte)67);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(byte by2, short s2, byte by3, short s3) {
        this.o((byte)44);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by3);
            this.b.c().writeShort(1);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(et et2, byte by2) {
        block4: {
            this.o((byte)6);
            try {
                int n2;
                this.b.c().writeByte(by2);
                this.b.c().writeByte(et2.c());
                for (by2 = 0; by2 < (n2 = et2.c()); by2 = (byte)(by2 + 1)) {
                    bf bf2 = (bf)et2.a(by2);
                    this.b.c().writeShort(bf2.a);
                }
                break block4;
            }
            catch (Exception exception) {}
            {
                continue;
                break;
            }
        }
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(String string) {
        this.o((byte)71);
        try {
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(short s2) {
        this.o((byte)-44);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void b(short s2, byte by2, byte by3) {
        new StringBuffer("Gui command -30 idNPC = ").append(s2).append(" , idMenu = ").append(by2).append(" , index = ").append(by3).toString();
        this.o((byte)-30);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c(byte by2) {
        this.o((byte)42);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c(byte by2, byte by3) {
        this.o((byte)22);
        try {
            this.b.c().writeByte(2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c(byte by2, int n2) {
        this.o((byte)69);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeInt(n2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c(byte by2, String string) {
        this.o((byte)68);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c(byte by2, short s2) {
        this.o((byte)44);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c(byte by2, short s2, byte by3) {
        this.o((byte)-105);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c(short s2) {
        this.o((byte)7);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void c(short s2, byte by2, byte by3) {
        this.o((byte)-32);
        try {
            this.b.c().writeShort(s2);
            this.b.c().writeByte(by2);
            this.b.c().writeByte(by3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void d(byte by2) {
        this.o((byte)51);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void d(byte by2, byte by3) {
        this.o((byte)-91);
        try {
            this.b.c().writeByte(by2);
            if (by2 == 1) {
                this.b.c().writeByte(by3);
            } else if (by2 == 2) {
                this.b.c().writeByte(by3);
            }
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void d(byte by2, String string) {
        this.o((byte)69);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void d(byte by2, short s2) {
        this.o((byte)-103);
        try {
            this.b.c().writeByte(0);
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void d(short s2) {
        this.o((byte)-51);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void e(byte by2) {
        this.o((byte)56);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void e(byte by2, String string) {
        this.o((byte)69);
        try {
            this.b.c().writeByte(14);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void e(short s2) {
        this.o((byte)32);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void f(byte by2) {
        byte by3 = 0;
        this.o((byte)-28);
        try {
            this.b.c().writeByte(cf.z[by2]);
            StringBuffer stringBuffer = new StringBuffer("so goi len");
            stringBuffer.append(by2).toString();
        }
        catch (Exception exception) {}
        this.b();
        if (fa.do.c() == 5) {
            fa.do.b(0);
        }
        if (!fu.B && fj.h) {
            fa.do.a(new StringBuffer().append(cf.A[by2]).toString());
        } else {
            fa.do.a(new StringBuffer().append(cf.z[by2]).toString());
        }
        fa.dp = "";
        by2 = by3;
        while (by2 < fa.do.c()) {
            fa.dp = new StringBuffer(String.valueOf(fa.dp)).append(fa.do.a(by2)).toString();
            by2 = (byte)(by2 + 1);
        }
        return;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void f(byte by2, String string) {
        this.o((byte)69);
        try {
            this.b.c().writeByte(18);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void f(short s2) {
        this.o((byte)28);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    public final void g(byte by2) {
        this.o(by2);
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void g(byte by2, String string) {
        this.o((byte)69);
        try {
            this.b.c().writeByte(by2);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void g(short s2) {
        this.o((byte)-106);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void h(byte by2) {
        this.o((byte)-97);
        try {
            this.b.c().writeByte(-1);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void h(byte by2, String string) {
        this.o((byte)-101);
        try {
            this.b.c().writeByte(0);
            this.b.c().writeUTF(string);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void h(short s2) {
        this.o((byte)-107);
        try {
            this.b.c().writeShort(s2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void i(byte by2) {
        this.o((byte)69);
        try {
            this.b.c().writeByte(8);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void j(byte by2) {
        this.o((byte)69);
        try {
            this.b.c().writeByte(21);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void k(byte by2) {
        this.o((byte)37);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void l(byte by2) {
        this.o((byte)-98);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void m(byte by2) {
        this.o((byte)-105);
        try {
            this.b.c().writeByte(3);
        }
        catch (Exception exception) {}
        this.b();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void n(byte by2) {
        this.o((byte)-110);
        try {
            this.b.c().writeByte(by2);
        }
        catch (Exception exception) {}
        this.b();
    }
}

