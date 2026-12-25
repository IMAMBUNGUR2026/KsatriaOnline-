/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Canvas
 *  javax.microedition.lcdui.Graphics
 */
package com.silverknight;

import java.util.Vector;
import javax.microedition.lcdui.Canvas;
import javax.microedition.lcdui.Graphics;

public class a
extends Canvas
implements Runnable {
    public static a a;
    public static eq b;
    public static l c;
    public static int d;
    public static int e;
    public static Vector f;

    public a() {
        a = this;
        this.setFullScreenMode(true);
        e = this.getHeight();
        d = this.getWidth();
        this.a(d, e);
        eq.I = this.hasPointerEvents();
        b = new eq();
        new Thread(ge.a).start();
    }

    private void a(int n2, int n3) {
        n.b = 1;
        d = (d + n.b - 1) / n.b;
        e = (e + n.b - 1) / n.b;
    }

    public void a() {
        new Thread(this).start();
    }

    protected void paint(Graphics graphics) {
        com.silverknight.a.c.a = graphics;
        b.a(c);
    }

    protected void b() {
        b.c();
    }

    public void run() {
        while (true) {
            long l2 = s.a();
            this.b();
            this.repaint();
            this.serviceRepaints();
            long l3 = s.a() - l2;
            try {
                if (l3 < 40L) {
                    Thread.sleep(40L - l3);
                    continue;
                }
                s.c(l3 + "  >>>>>>>>");
                Thread.sleep(1L);
                eq.au = s.a();
            }
            catch (InterruptedException interruptedException) {
            }
        }
    }

    protected void keyPressed(int n2) {
        b.c(n2);
    }

    protected void keyReleased(int n2) {
        b.d(n2);
    }

    protected void pointerDragged(int n2, int n3) {
        b.a(n2, n3);
    }

    protected void pointerPressed(int n2, int n3) {
        b.b(n2, n3);
    }

    protected void pointerReleased(int n2, int n3) {
        b.c(n2, n3);
    }

    static {
        c = new l();
    }
}

