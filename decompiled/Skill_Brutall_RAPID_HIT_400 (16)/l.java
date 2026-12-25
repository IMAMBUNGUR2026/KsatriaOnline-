/*
 * Decompiled with CFR 0.152.
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public final class l {
    private static l l = new l();
    private DataOutputStream m;
    public DataInputStream a;
    public bo b;
    private cl n;
    public boolean c;
    public boolean d;
    private final ax o = new ax(this);
    private Thread p;
    public Thread e;
    private int q;
    public int f;
    boolean g;
    public byte[] h = null;
    private byte r;
    private byte s;
    long i;
    public static boolean j;
    public static int k;

    static {
        k = 0;
    }

    public static l a() {
        return l;
    }

    public final boolean b() {
        return this.c;
    }

    public final void a(bo bo2) {
        this.b = bo2;
    }

    public final void a(String string, int n2) {
        System.out.println("------------IP host:" + string + "--port:" + n2);
        if (this.c || this.d) {
            return;
        }
        ax ax2 = this.o;
        if (ax2.a != null) {
            ax2.a.removeAllElements();
        }
        this.g = false;
        this.n = null;
        this.p = new Thread(new h(this, string, n2));
        this.p.start();
    }

    public final void a(ep ep2) {
        ax ax2 = ((l)((Object)ax2)).o;
        ax2.a.addElement(ep2);
    }

    private synchronized void b(ep object) {
        byte[] byArray = ((ep)object).a();
        try {
            if (this.g) {
                byte by2 = this.a(((ep)object).a);
                this.m.writeByte(by2);
            } else {
                this.m.writeByte(((ep)object).a);
            }
            if (byArray != null) {
                int n2;
                int n3 = byArray.length;
                if (this.g) {
                    n2 = this.a((byte)(n3 >> 8));
                    this.m.writeByte(n2);
                    n3 = this.a((byte)n3);
                    this.m.writeByte(n3);
                } else {
                    this.m.writeShort(n3);
                }
                if (this.g) {
                    n2 = 0;
                    while (n2 < byArray.length) {
                        byArray[n2] = this.a(byArray[n2]);
                        ++n2;
                    }
                }
                ((OutputStream)this.m).write(byArray);
                this.q += 5 + byArray.length;
            } else {
                this.m.writeShort(0);
                this.q += 5;
            }
            this.m.flush();
            return;
        }
        catch (IOException iOException) {
            object = iOException;
            iOException.printStackTrace();
            return;
        }
    }

    private byte a(byte by2) {
        byte by3 = this.s;
        this.s = (byte)(by3 + 1);
        by2 = (byte)(this.h[by3] & 0xFF ^ by2 & 0xFF);
        if (this.s >= this.h.length) {
            this.s = (byte)(this.s % this.h.length);
        }
        return by2;
    }

    public final void c() {
        this.d();
    }

    private void d() {
        ((l)((Object)exception2)).h = null;
        ((l)((Object)exception2)).r = 0;
        ((l)((Object)exception2)).s = 0;
        try {
            ((l)((Object)exception2)).c = false;
            ((l)((Object)exception2)).d = false;
            if (((l)((Object)exception2)).n != null) {
                ((l)((Object)exception2)).n.a();
                ((l)((Object)exception2)).n = null;
            }
            if (((l)((Object)exception2)).m != null) {
                ((l)((Object)exception2)).m.close();
                ((l)((Object)exception2)).m = null;
            }
            if (((l)((Object)exception2)).a != null) {
                ((l)((Object)exception2)).a.close();
                ((l)((Object)exception2)).a = null;
            }
            ((l)((Object)exception2)).e = null;
            System.gc();
            return;
        }
        catch (Exception exception) {
            Exception exception2 = exception;
            exception.printStackTrace();
            return;
        }
    }

    static cl a(l l2) {
        return l2.n;
    }

    static void a(l l2, cl cl2) {
        l2.n = cl2;
    }

    static void a(l l2, DataOutputStream dataOutputStream) {
        l2.m = dataOutputStream;
    }

    static ax b(l l2) {
        return l2.o;
    }

    static void a(l l2, ep ep2) {
        l2.b(ep2);
    }

    static void c(l l2) {
        l2.d();
    }

    static byte a(l l2, byte by2) {
        byte by3 = l2.r;
        l2.r = (byte)(by3 + 1);
        by2 = (byte)(l2.h[by3] & 0xFF ^ by2 & 0xFF);
        if (l2.r >= l2.h.length) {
            l2.r = (byte)(l2.r % l2.h.length);
        }
        return by2;
    }
}

