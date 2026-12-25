/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.OutputStream;

public final class cw {
    public aq a;
    public long b = 0L;
    public byte[] c = null;
    private byte[] d = null;

    public cw() {
    }

    public cw(aq aq2, byte[] byArray) {
        this.a = aq2;
        this.c = byArray;
    }

    public final ByteArrayOutputStream a() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            dataOutputStream.writeShort(0);
            dataOutputStream.writeInt((null).length);
            ((OutputStream)dataOutputStream).write(null);
            dataOutputStream.writeShort(this.c.length);
            ((OutputStream)dataOutputStream).write(this.c);
        }
        catch (Exception exception) {}
        return byteArrayOutputStream;
    }
}

