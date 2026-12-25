/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Graphics
 */
package com.silverknight;

import MOD.IMAMBUNGUR.menu;
import MOD.IMAMBUNGUR.tombol;
import javax.microedition.lcdui.Graphics;

public final class a
extends tombol
implements Runnable {
    public static int a;
    public static int b;
    private static fu c;
    private static bl d;

    static {
        d = new bl();
    }

    public a() {
        this.setFullScreenMode(true);
        b = this.getHeight();
        a = this.getWidth();
        bx.b = 1;
        a = (a + bx.b - 1) / bx.b;
        b = (b + bx.b - 1) / bx.b;
        fu.B = this.hasPointerEvents();
        c = new fu();
        new Thread(du.a).start();
    }

    public final void a() {
        new Thread(this).start();
    }

    @Override
    public final void handleKeyPressed(int n2) {
        c.a(n2);
    }

    @Override
    public final void handleKeyReleased(int n2) {
        c.b(n2);
    }

    protected final void paint(Graphics graphics) {
        com.silverknight.a.d.a = graphics;
        c.a(d);
    }

    protected final void pointerDragged(int n2, int n3) {
        fu.a(n2, n3);
    }

    protected final void pointerPressed(int n2, int n3) {
        fu.b(n2, n3);
    }

    protected final void pointerReleased(int n2, int n3) {
        fu.c(n2, n3);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Override
    public final void run() {
        while (true) {
            long l2 = dx.a();
            c.b();
            this.repaint();
            this.serviceRepaints();
            l2 = dx.a() - l2;
            try {
                if (l2 < menu.sp) {
                    Thread.sleep(menu.sp - l2);
                }
            }
            catch (InterruptedException interruptedException) {}
            continue;
            StringBuffer stringBuffer = new StringBuffer(String.valueOf(l2));
            stringBuffer.append("  >>>>>>>>").toString();
            Thread.sleep(1L);
            fu.ak = dx.a();
        }
    }
}

