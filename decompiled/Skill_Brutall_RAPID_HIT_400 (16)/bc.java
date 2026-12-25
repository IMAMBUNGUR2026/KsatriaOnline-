/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;

public final class bc {
    public static el a = new el();
    public el b = new el();
    public fz[] c;
    short[] d;

    public bc(int n2, byte[] byArray) {
        this.a(n2, byArray);
    }

    private void a(int n2, byte[] object) {
        try {
            InputStream inputStream = null;
            inputStream = object != null ? new ByteArrayInputStream((byte[])object) : aq.b("/eff_" + n2);
            object = n2 < 34 ? (Object)new DataInputStream(inputStream) : (Object)new DataInputStream(inputStream);
            int n3 = ((DataInputStream)object).readUnsignedByte();
            int n4 = 0;
            while (n4 < n3) {
                fh fh2 = new fh(((DataInputStream)object).readUnsignedByte(), ((DataInputStream)object).readUnsignedByte(), ((DataInputStream)object).readUnsignedByte(), ((DataInputStream)object).readUnsignedByte(), ((DataInputStream)object).readUnsignedByte());
                this.b.a("" + fh2.e, fh2);
                ++n4;
            }
            n4 = ((DataInputStream)object).readShort();
            this.c = new fz[n4];
            int n5 = 0;
            while (n5 < n4) {
                n3 = ((DataInputStream)object).readByte();
                this.c[n5] = new fz();
                this.c[n5].a = new ec[n3];
                int n6 = 0;
                while (n6 < n3) {
                    this.c[n5].a[n6] = new ec();
                    this.c[n5].a[n6].a = ((DataInputStream)object).readShort();
                    this.c[n5].a[n6].b = ((DataInputStream)object).readShort();
                    this.c[n5].a[n6].c = ((DataInputStream)object).readByte();
                    ++n6;
                }
                ++n5;
            }
            n5 = ((DataInputStream)object).readShort();
            this.d = new short[n5];
            n3 = 0;
            while (n3 < n5) {
                this.d[n3] = ((DataInputStream)object).readShort();
                ++n3;
            }
            ((DataInputStream)object).readByte();
            ((DataInputStream)object).readByte();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            String cfr_ignored_0 = "err effauto 2 id=" + n2;
            return;
        }
    }
}

