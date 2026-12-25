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

final class g
implements CommandListener {
    private fj a;
    private final TextBox b;

    g(fj fj2, TextBox textBox) {
        this.a = fj2;
        this.b = textBox;
    }

    public final void commandAction(Command command, Displayable displayable) {
        fj.k = false;
        this.a.e = false;
        if (command.getLabel().equals("OK")) {
            this.a.b(this.b.getString());
            if (d.b) {
                if (d.b().a.j().length() > 0) {
                    cn.g.cE = d.b().a.j();
                    q.a().a(d.b().a.j());
                    d.b().a.b("");
                }
                d.b = false;
            } else if (fu.t != null && fu.t == fu.g) {
                eu.c.a();
            }
        }
        if (command.getLabel().equals("Cancel") && d.b) {
            d.b = false;
        }
        Display.getDisplay((MIDlet)TemMidlet.b).setCurrent((Displayable)TemMidlet.a);
        TemMidlet.a.setFullScreenMode(true);
    }
}

