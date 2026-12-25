/*
 * Decompiled with CFR 0.152.
 */
import java.util.Hashtable;

public final class el {
    public Hashtable a = new Hashtable();

    public final Object a(String string) {
        return this.a.get(string);
    }

    public final void a(String string, Object object) {
        if (this.a.containsKey(string)) {
            this.a.remove(string);
        }
        this.a.put(string, object);
    }

    public final void a(Object object) {
        this.a.remove(object);
    }
}

