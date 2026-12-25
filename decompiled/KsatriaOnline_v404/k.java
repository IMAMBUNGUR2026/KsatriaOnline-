/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Command
 *  javax.microedition.lcdui.CommandListener
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.lcdui.TextBox
 *  javax.microedition.midlet.MIDlet
 */
import com.silverknight.TemMidlet;
import javax.microedition.lcdui.Command;
import javax.microedition.lcdui.CommandListener;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.lcdui.TextBox;
import javax.microedition.midlet.MIDlet;

class k
implements CommandListener {
    private final TextBox a;
    private final j b;

    k(j j2, TextBox textBox) {
        this.b = j2;
        this.a = textBox;
    }

    public void commandAction(Command command, Displayable displayable) {
        j.ab = false;
        this.b.i = false;
        if (command.getLabel().equals("OK")) {
            this.b.b(this.a.getString());
            if (do.c) {
                if (do.a().a.l().length() > 0) {
                    cx.g.da = do.a().a.l();
                    gq.a().b(do.a().a.l());
                    do.a().a.b("");
                }
                do.c = false;
            } else if (eq.y != null && eq.y == eq.i) {
                dx.l.a();
            }
        }
        if (command.getLabel().equals("Cancel") && do.c) {
            do.c = false;
        }
        Display.getDisplay((MIDlet)TemMidlet.instance).setCurrent((Displayable)TemMidlet.temCanvas);
        TemMidlet.temCanvas.setFullScreenMode(true);
    }
}

