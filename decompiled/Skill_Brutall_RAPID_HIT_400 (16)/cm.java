/*
 * Decompiled with CFR 0.152.
 */
final class cm
implements Runnable {
    private h a;

    cm(h h2) {
        this.a = h2;
    }

    public final void run() {
        try {
            Thread.sleep(20000L);
        }
        catch (InterruptedException interruptedException) {}
        h h2 = this.a;
        if (h2.a.d) {
            try {
                h2 = this.a;
                l.a(h2.a).a();
            }
            catch (Exception exception) {}
            l.j = true;
            h2 = this.a;
            this.a.a.d = false;
            h2 = this.a;
            this.a.a.c = false;
        }
    }
}

