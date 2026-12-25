/*
 * Decompiled with CFR 0.152.
 */
final class h
implements Runnable {
    private final String b;
    private final int c;
    final l a;

    h(l l2, String string, int n2) {
        this.a = l2;
        this.b = string;
        this.c = n2;
    }

    public final void run() {
        l.j = false;
        new Thread(new cm(this)).start();
        this.a.d = true;
        Thread.currentThread().setPriority(1);
        this.a.c = true;
        try {
            int n2 = this.c;
            String string = this.b;
            h h2 = this;
            l.a(h2.a, new cl(string, n2));
            l.a(h2.a, l.a(h2.a).b());
            h2.a.a = l.a(h2.a).c();
            new Thread(l.b(h2.a)).start();
            h2.a.e = new Thread(new al(h2.a));
            h2.a.e.start();
            h2.a.i = dx.a();
            l.a(h2.a, new ep(-40));
            h2.a.d = false;
            return;
        }
        catch (Exception exception) {
            try {
                Thread.sleep(500L);
            }
            catch (InterruptedException interruptedException) {}
            if (l.j) {
                return;
            }
            if (this.a.b != null) {
                this.a.c();
            }
            return;
        }
    }
}

