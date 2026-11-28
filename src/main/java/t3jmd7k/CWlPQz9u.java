package t3jmd7k;

import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class CWlPQz9u {
    public static boolean aXYSYCVY(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 3;
    }

    public static boolean eLbhX59K(XmlPullParser xmlPullParser, String str) {
        return aXYSYCVY(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    public static String eszJ2B0a(XmlPullParser xmlPullParser, String str) {
        int attributeCount = xmlPullParser.getAttributeCount();
        for (int i10 = 0; i10 < attributeCount; i10++) {
            if (xmlPullParser.getAttributeName(i10).equals(str)) {
                return xmlPullParser.getAttributeValue(i10);
            }
        }
        return null;
    }

    public static boolean ivfTYNl(XmlPullParser xmlPullParser, String str) {
        return zDWsfFRp(xmlPullParser) && xmlPullParser.getName().equals(str);
    }

    public static boolean zDWsfFRp(XmlPullParser xmlPullParser) {
        return xmlPullParser.getEventType() == 2;
    }
}
