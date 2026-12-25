/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connector
 *  javax.microedition.io.SocketConnection
 */
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;

public final class cl {
    private SocketConnection a;

    public cl(String string, int n2) {
        try {
            ((cl)((Object)iOException2)).a = (SocketConnection)Connector.open((String)("socket://" + string + ":" + n2));
            return;
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return;
        }
    }

    public final void a() {
        try {
            if (((cl)((Object)iOException2)).a != null) {
                ((cl)((Object)iOException2)).a.close();
                return;
            }
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
        }
    }

    public final DataOutputStream b() {
        try {
            return ((cl)((Object)iOException2)).a.openDataOutputStream();
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return null;
        }
    }

    public final DataInputStream c() {
        try {
            return ((cl)((Object)iOException2)).a.openDataInputStream();
        }
        catch (IOException iOException) {
            IOException iOException2 = iOException;
            iOException.printStackTrace();
            return null;
        }
    }
}

