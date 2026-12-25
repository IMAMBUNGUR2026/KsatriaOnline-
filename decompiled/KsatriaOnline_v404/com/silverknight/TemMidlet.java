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
    public static a temCanvas;
    public static TemMidlet instance;
    public static final byte DIVICE = 0;
    public static final byte NONE = 0;
    public static final byte NOKIA_STORE = 1;
    public static final byte GOOGLE_STORE = 2;
    public static byte currentIAPStore;
    public static boolean isBlockNOKIAStore;
    public static byte langServer;
    public static String[] google_productIds;
    public static String[] google_listGems;
    public static String[] google_productIds_US;
    public static String[] google_listGems_US;
    public static String[] google_productIds_GB;
    public static String[] google_listGems_GB;
    public static final String[] productIds;
    public static String[] listGems;

    public TemMidlet() {
        temCanvas = new a();
        instance = this;
        e.a().a(gp.e());
        Display.getDisplay((MIDlet)this).setCurrent((Displayable)temCanvas);
        temCanvas.a();
        ge.a.k = true;
    }

    protected void destroyApp(boolean bl2) {
        instance.notifyDestroyed();
    }

    protected void pauseApp() {
    }

    protected void startApp() {
    }

    public void destroy() {
        try {
            instance.destroyApp(true);
        }
        catch (MIDletStateChangeException mIDletStateChangeException) {
            mIDletStateChangeException.printStackTrace();
        }
    }

    public static byte[] encoding(byte[] byArray) {
        if (byArray != null) {
            for (int i2 = 0; i2 < byArray.length; ++i2) {
                byArray[i2] = ~byArray[i2];
            }
        }
        return byArray;
    }

    public static void saveRMS(String string, byte[] byArray) {
        byArray = TemMidlet.encoding(byArray);
        RecordStore recordStore = RecordStore.openRecordStore((String)string, (boolean)true);
        if (recordStore.getNumRecords() > 0) {
            recordStore.setRecord(1, byArray, 0, byArray.length);
        } else {
            recordStore.addRecord(byArray, 0, byArray.length);
        }
        recordStore.closeRecordStore();
    }

    public static byte[] loadRMS(String string) {
        byte[] byArray;
        try {
            RecordStore recordStore = RecordStore.openRecordStore((String)string, (boolean)false);
            byArray = recordStore.getRecord(1);
            recordStore.closeRecordStore();
        }
        catch (Exception exception) {
            return null;
        }
        return TemMidlet.encoding(byArray);
    }

    public static void openUrl(String string) {
        try {
            instance.platformRequest(string);
            instance.notifyDestroyed();
        }
        catch (Exception exception) {
            exception.printStackTrace();
        }
    }

    public static void delRMS() {
        try {
            String[] stringArray = RecordStore.listRecordStores();
            if (stringArray != null) {
                for (int i2 = 0; i2 < stringArray.length; ++i2) {
                    if (!ez.c(stringArray[i2])) continue;
                    RecordStore.deleteRecordStore((String)stringArray[i2]);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
    }

    public static String connectHTTP(String string) {
        try {
            HttpConnection httpConnection = (HttpConnection)Connector.open((String)string);
            httpConnection.setRequestMethod("GET");
            httpConnection.setRequestProperty("Content-Type", "//text plain");
            httpConnection.setRequestProperty("Connection", "close");
            if (httpConnection.getResponseCode() == 200) {
                String string2 = "";
                InputStream inputStream = httpConnection.openInputStream();
                int n2 = (int)httpConnection.getLength();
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

    public static void setProductIds() {
        TemMidlet.productIds[0] = "1270462";
    }

    public static void makePurchase(String string) {
    }

    public static void submitPurchase() {
    }

    public static void handleMessage(gl gl2) {
    }

    public void call(String string) {
        try {
            this.platformRequest("tel:" + string);
        }
        catch (ConnectionNotFoundException connectionNotFoundException) {
            s.b("loi roi " + connectionNotFoundException.toString());
        }
    }

    public static void handleAllMessage(gl gl2) {
    }

    static {
        currentIAPStore = 0;
        isBlockNOKIAStore = true;
        langServer = 0;
        google_productIds = new String[]{"hs_gold_10", "hs_gold_30", "hs_gold_70", "hs_gold_180", "hs_gold_380", "hs_gold_800"};
        google_listGems = new String[]{"24 Gems ($0.99)", "84 Gems ($2.99)", "150 Gems ($4.99)", "350 Gems ($9.99)", "1.000 Gems ($24.99)", "2.500 Gems ($49.99)"};
        google_productIds_US = new String[]{"hs_gold_10", "hs_gold_30", "hs_gold_70", "hs_gold_180", "hs_gold_380", "hs_gold_800"};
        google_listGems_US = new String[]{"24 Gems ($0.99)", "84 Gems ($2.99)", "150 Gems ($4.99)", "350 Gems ($9.99)", "1.000 Gems ($24.99)", "2.500 Gems ($49.99)"};
        google_productIds_GB = new String[]{"hs_gold_10", "hs_gold_30", "hs_gold_70", "hs_gold_180", "hs_gold_380", "hs_gold_800"};
        google_listGems_GB = new String[]{"24 Gems ($0.99)", "84 Gems ($2.99)", "150 Gems ($4.99)", "350 Gems ($9.99)", "1.000 Gems ($24.99)", "2.500 Gems ($49.99)"};
        productIds = new String[1];
        listGems = new String[]{"24 Gems"};
    }
}

