/*
 * Decompiled with CFR 0.152.
 */
import java.io.IOException;
import java.util.Vector;

final class ax
implements Runnable {
    public final Vector a;
    private l b;

    public ax(l l2) {
        this.b = l2;
        this.a = new Vector();
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void run() {
        try {
            while (true) {
                if (!this.b.c) {
                    return;
                }
                if (this.b.g) {
                    while (this.a.size() > 0) {
                        ep ep2 = (ep)this.a.elementAt(0);
                        this.a.removeElementAt(0);
                        l.a(this.b, ep2);
                    }
                }
                try {
                    Thread.sleep(10L);
                }
                catch (InterruptedException interruptedException) {
                    // empty catch block
                }
            }
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
    }
}

