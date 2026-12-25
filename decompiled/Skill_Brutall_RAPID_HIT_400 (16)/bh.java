/*
 * Decompiled with CFR 0.152.
 */
public final class bh
implements Runnable {
    private int a = -1;
    private int b = -1;
    private int c = -1;
    private int d = -1;
    private int e = -1;

    public final void a(int n2, int n3, int n4) {
        if (this.c == -1 && this.d == -1) {
            this.c = n2;
            this.d = n3;
            this.e = n4;
        }
    }

    public final void run() {
        while (true) {
            try {
                Thread.sleep(500L);
            }
            catch (InterruptedException interruptedException) {
                InterruptedException interruptedException2 = interruptedException;
                interruptedException.printStackTrace();
            }
            if (this.a != -1 && this.b != -1) {
                ak.b(0, this.a, this.b);
                this.a = -1;
                this.b = -1;
            }
            if (this.c == -1 || this.d == -1) continue;
            ak.a(this.c, this.d, this.e);
            this.c = -1;
            this.d = -1;
        }
    }
}

