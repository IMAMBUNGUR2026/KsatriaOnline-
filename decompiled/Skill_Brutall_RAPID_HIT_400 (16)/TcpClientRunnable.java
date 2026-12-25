/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.Connector
 *  javax.microedition.io.SocketConnection
 */
import java.io.DataInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import javax.microedition.io.Connector;
import javax.microedition.io.SocketConnection;

public class TcpClientRunnable
implements Runnable {
    private String host = "hantu.rdpkoi.biz.id";
    private int port = 3000;
    private byte[] data;

    public TcpClientRunnable(byte[] byArray) {
        this.data = byArray;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void run() {
        SocketConnection socketConnection = null;
        OutputStream outputStream = null;
        InputStream inputStream = null;
        DataInputStream dataInputStream = null;
        try {
            StringBuffer stringBuffer = new StringBuffer("socket://");
            stringBuffer.append(this.host);
            stringBuffer.append(":");
            stringBuffer.append(this.port);
            String string = stringBuffer.toString();
            socketConnection = (SocketConnection)Connector.open((String)string);
            outputStream = socketConnection.openOutputStream();
            outputStream.write(this.data);
            outputStream.flush();
            inputStream = socketConnection.openInputStream();
            dataInputStream = new DataInputStream(inputStream);
            byte by2 = dataInputStream.readByte();
            byte[] byArray = new byte[by2];
            System.out.println("panjang byte : " + by2);
            dataInputStream.readFully(byArray);
            Thread.sleep(2000L);
            for (int i2 = 0; i2 < byArray.length; ++i2) {
                Thread.sleep(700L);
                System.out.println("Received: " + byArray[i2]);
                q.a().f(byArray[i2]);
            }
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
        finally {
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
            }
            catch (Exception exception) {}
            try {
                if (outputStream != null) {
                    outputStream.close();
                }
            }
            catch (Exception exception) {}
            try {
                if (socketConnection != null) {
                    socketConnection.close();
                }
            }
            catch (Exception exception) {}
        }
    }
}

