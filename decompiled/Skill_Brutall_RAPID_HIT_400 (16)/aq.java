/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.microedition.lcdui.Image
 */
import java.io.DataInputStream;
import java.io.IOException;
import javax.microedition.lcdui.Image;

public final class aq {
    public Image a;

    private static aq c(String string) {
        aq aq2 = new aq();
        string = "/x" + bx.b + string;
        try {
            DataInputStream dataInputStream = null;
            dataInputStream = new DataInputStream("".getClass().getResourceAsStream(string));
            int n2 = dataInputStream.available();
            byte[] byArray = new byte[n2];
            dataInputStream.read(byArray, 0, n2);
            int n3 = 0;
            while (n3 < byArray.length) {
                byArray[n3] = (byte)(byArray[n3] ^ 3);
                ++n3;
            }
            aq2.a = Image.createImage((byte[])byArray, (int)0, (int)n2);
        }
        catch (IOException iOException) {
            String cfr_ignored_0 = "IOException :" + iOException.getMessage();
        }
        catch (IllegalArgumentException illegalArgumentException) {
            String cfr_ignored_1 = String.valueOf(string) + " IllegalArgumentException :" + illegalArgumentException.getMessage();
        }
        catch (NullPointerException nullPointerException) {
            String cfr_ignored_2 = String.valueOf(string) + " NullPointerException :" + ((Throwable)nullPointerException).getMessage();
        }
        if (aq2.a == null) {
            return null;
        }
        return aq2;
    }

    public static aq a(String charSequence) {
        String string;
        String string2 = "png";
        Object object = "img";
        String string3 = "";
        String string4 = "";
        int n2 = ((String)charSequence).lastIndexOf(46);
        if (n2 > 0) {
            string3 = ((String)charSequence).substring(n2 + 1, ((String)charSequence).length());
            string4 = ((String)charSequence).substring(0, n2 + 1);
        }
        if (string3.compareTo((String)object) == 0) {
            charSequence = new StringBuffer(string4);
            ((StringBuffer)charSequence).append(string2);
            string = ((StringBuffer)charSequence).toString();
        } else {
            string = charSequence;
        }
        charSequence = string;
        object = "";
        int n3 = ((String)charSequence).lastIndexOf(46);
        if (n3 > 0) {
            object = ((String)charSequence).substring(n3 + 1, ((String)charSequence).length());
        }
        if (((String)object).compareTo("img") == 0) {
            return aq.c((String)charSequence);
        }
        object = new aq();
        try {
            ((aq)object).a = Image.createImage((String)("/x" + bx.b + (String)charSequence));
        }
        catch (Exception exception) {}
        if (((aq)object).a == null) {
            return null;
        }
        return object;
    }

    public static DataInputStream b(String string) {
        DataInputStream dataInputStream = null;
        dataInputStream = new DataInputStream("".getClass().getResourceAsStream(string));
        return dataInputStream;
    }

    public static aq a(byte[] byArray) {
        aq aq2 = new aq();
        new aq().a = Image.createImage((byte[])byArray, (int)0, (int)byArray.length);
        return aq2;
    }

    public static int a(Image image) {
        return image.getWidth() / bx.b;
    }

    public static int b(Image image) {
        return image.getHeight() / bx.b;
    }
}

