/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.io.ConnectionNotFoundException
 *  javax.microedition.io.Connector
 *  javax.microedition.io.HttpConnection
 *  javax.microedition.lcdui.Display
 *  javax.microedition.lcdui.Displayable
 *  javax.microedition.midlet.MIDlet
 *  javax.microedition.midlet.MIDletStateChangeException
 *  javax.microedition.rms.RecordStore
 */
package com.silverknight;

import com.silverknight.a;
import java.io.IOException;
import java.io.InputStream;
import javax.microedition.io.ConnectionNotFoundException;
import javax.microedition.io.Connector;
import javax.microedition.io.HttpConnection;
import javax.microedition.lcdui.Display;
import javax.microedition.lcdui.Displayable;
import javax.microedition.midlet.MIDlet;
import javax.microedition.midlet.MIDletStateChangeException;
import javax.microedition.rms.RecordStore;

public class TemMidlet
extends MIDlet {
    public static a a;
    public static TemMidlet b;
    public static byte c;
    public static boolean d;
    public static byte e;
    public static String[] f;
    public static String[] g;
    public static final String[] h;
    public static String[] i;

    static {
        c = 0;
        d = true;
        e = 0;
        f = new String[]{"hs_gold_10", "hs_gold_30", "hs_gold_70", "hs_gold_180", "hs_gold_380", "hs_gold_800"};
        g = new String[]{"24 Gems ($0.99)", "84 Gems ($2.99)", "150 Gems ($4.99)", "350 Gems ($9.99)", "1.000 Gems ($24.99)", "2.500 Gems ($49.99)"};
        String[] stringArray = new String[]{"hs_gold_10", "hs_gold_30", "hs_gold_70", "hs_gold_180", "hs_gold_380", "hs_gold_800"};
        String[] stringArray2 = new String[]{"24 Gems ($0.99)", "84 Gems ($2.99)", "150 Gems ($4.99)", "350 Gems ($9.99)", "1.000 Gems ($24.99)", "2.500 Gems ($49.99)"};
        String[] stringArray3 = new String[]{"hs_gold_10", "hs_gold_30", "hs_gold_70", "hs_gold_180", "hs_gold_380", "hs_gold_800"};
        String[] stringArray4 = new String[]{"24 Gems ($0.99)", "84 Gems ($2.99)", "150 Gems ($4.99)", "350 Gems ($9.99)", "1.000 Gems ($24.99)", "2.500 Gems ($49.99)"};
        h = new String[1];
        i = new String[]{"24 Gems"};
    }

    public TemMidlet() {
        a = new a();
        b = this;
        l l2 = l.a();
        if (bo.a == null) {
            bo.a = new bo();
        }
        l2.a(bo.a);
        Display.getDisplay((MIDlet)this).setCurrent((Displayable)a);
        a.a();
    }

    protected void destroyApp(boolean bl2) {
        b.notifyDestroyed();
    }

    protected void pauseApp() {
    }

    protected void startApp() {
    }

    public static void a() {
        try {
            b.destroyApp(true);
            return;
        }
        catch (MIDletStateChangeException mIDletStateChangeException) {
            MIDletStateChangeException mIDletStateChangeException2 = mIDletStateChangeException;
            mIDletStateChangeException.printStackTrace();
            return;
        }
    }

    private static byte[] a(byte[] byArray) {
        if (byArray != null) {
            int n2 = 0;
            while (n2 < byArray.length) {
                byArray[n2] = ~byArray[n2];
                ++n2;
            }
        }
        return byArray;
    }

    public static void a(String string, byte[] byArray) {
        byArray = TemMidlet.a(byArray);
        if ((string = RecordStore.openRecordStore((String)string, (boolean)true)).getNumRecords() > 0) {
            string.setRecord(1, byArray, 0, byArray.length);
        } else {
            string.addRecord(byArray, 0, byArray.length);
        }
        string.closeRecordStore();
    }

    public static byte[] a(String string) {
        byte[] byArray;
        try {
            string = RecordStore.openRecordStore((String)string, (boolean)false);
            byArray = string.getRecord(1);
            string.closeRecordStore();
        }
        catch (Exception exception) {
            return null;
        }
        return TemMidlet.a(byArray);
    }

    public static void b(String object) {
        try {
            b.platformRequest((String)object);
            b.notifyDestroyed();
            return;
        }
        catch (Exception exception) {
            object = exception;
            exception.printStackTrace();
            return;
        }
    }

    public static void b() {
        try {
            String[] stringArray = RecordStore.listRecordStores();
            if (stringArray != null) {
                int n2 = 0;
                while (n2 < stringArray.length) {
                    if (ak.b(stringArray[n2])) {
                        RecordStore.deleteRecordStore((String)stringArray[n2]);
                    }
                    ++n2;
                }
                return;
            }
        }
        catch (Exception exception) {}
    }

    public static String c(String string) {
        try {
            string = (HttpConnection)Connector.open((String)string);
            string.setRequestMethod("GET");
            string.setRequestProperty("Content-Type", "//text plain");
            string.setRequestProperty("Connection", "close");
            if (string.getResponseCode() == 200) {
                String string2 = "";
                InputStream inputStream = string.openInputStream();
                int n2 = (int)string.getLength();
                if (n2 != -1) {
                    byte[] byArray = new byte[n2];
                    inputStream.read(byArray);
                    string2 = new String(byArray, "UTF-8");
                }
                string2 = string2.substring(1);
                return string2;
            }
        }
        catch (IOException iOException) {
            return null;
        }
        return null;
    }

    public final void d(String string) {
        try {
            this.platformRequest("tel:" + string);
            return;
        }
        catch (ConnectionNotFoundException connectionNotFoundException) {
            String cfr_ignored_0 = "loi roi " + connectionNotFoundException.toString();
            return;
        }
    }
}

