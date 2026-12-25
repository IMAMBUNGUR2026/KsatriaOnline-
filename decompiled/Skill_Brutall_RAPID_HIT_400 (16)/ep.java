/*
 * Decompiled with CFR 0.152.
 */
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;

public final class ep {
    public byte a;
    private ByteArrayOutputStream b = null;
    private DataOutputStream c = null;
    private ByteArrayInputStream d = null;
    private DataInputStream e = null;

    public ep() {
    }

    public ep(byte by2) {
        this.a = by2;
        this.b = new ByteArrayOutputStream();
        this.c = new DataOutputStream(this.b);
    }

    public ep(byte by2, byte[] byArray) {
        this.a = by2;
        this.d = new ByteArrayInputStream(byArray);
        this.e = new DataInputStream(this.d);
    }

    public final byte[] a() {
        return this.b.toByteArray();
    }

    public final DataInputStream b() {
        return this.e;
    }

    public final DataOutputStream c() {
        return this.c;
    }
}

