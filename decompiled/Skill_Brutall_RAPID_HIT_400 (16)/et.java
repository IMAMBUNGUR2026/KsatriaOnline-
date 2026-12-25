/*
 * Decompiled with CFR 0.152.
 */
import java.util.Vector;

public class et {
    private Vector a = new Vector();

    public et() {
    }

    public et(String string) {
    }

    public final void a(Object object) {
        this.a.addElement(object);
    }

    public final boolean b(Object object) {
        return this.a.contains(object);
    }

    public final int c() {
        if (this.a == null) {
            return 0;
        }
        return this.a.size();
    }

    public final Object a(int n2) {
        if (n2 > -1 && n2 < this.a.size()) {
            return this.a.elementAt(n2);
        }
        return null;
    }

    public final void a(Object object, int n2) {
        if (n2 > -1 && n2 < this.a.size()) {
            this.a.setElementAt(object, n2);
        }
    }

    public final int c(Object object) {
        return this.a.indexOf(object);
    }

    public final void b(int n2) {
        if (n2 > -1 && n2 < this.a.size()) {
            this.a.removeElementAt(n2);
        }
    }

    public final void d(Object object) {
        this.a.removeElement(object);
    }

    public final void d() {
        this.a.removeAllElements();
    }

    public final void b(Object object, int n2) {
        this.a.insertElementAt(object, n2);
    }
}

