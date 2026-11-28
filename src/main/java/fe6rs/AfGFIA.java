package fe6rs;

import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AfGFIA {
    public static final String aXYSYCVY(String str, XmlPullParser xmlPullParser, QLaNltKD qLaNltKD) {
        for (int i10 = 0; i10 < xmlPullParser.getAttributeCount(); i10++) {
            if (xmlPullParser.getAttributeName(i10).equals(str)) {
                return xmlPullParser.getAttributeValue(i10);
            }
        }
        return null;
    }

    public static final void eLbhX59K(XmlPullParser xmlPullParser, QLaNltKD qLaNltKD) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 != 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    public static final CWlPQz9u eszJ2B0a(XmlPullParser xmlPullParser, QLaNltKD qLaNltKD) {
        while (xmlPullParser.next() != 1) {
            try {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("splits")) {
                        while (xmlPullParser.next() != 3) {
                            if (xmlPullParser.getEventType() == 2) {
                                if (xmlPullParser.getName().equals("module")) {
                                    String strAXYSYCVY = aXYSYCVY("name", xmlPullParser, qLaNltKD);
                                    if (strAXYSYCVY != null) {
                                        while (xmlPullParser.next() != 3) {
                                            if (xmlPullParser.getEventType() == 2) {
                                                if (xmlPullParser.getName().equals("language")) {
                                                    while (xmlPullParser.next() != 3) {
                                                        if (xmlPullParser.getEventType() == 2) {
                                                            if (xmlPullParser.getName().equals("entry")) {
                                                                String strAXYSYCVY2 = aXYSYCVY("key", xmlPullParser, qLaNltKD);
                                                                String strAXYSYCVY3 = aXYSYCVY("split", xmlPullParser, qLaNltKD);
                                                                eLbhX59K(xmlPullParser, qLaNltKD);
                                                                if (strAXYSYCVY2 != null && strAXYSYCVY3 != null) {
                                                                    qLaNltKD.eszJ2B0a(strAXYSYCVY, strAXYSYCVY2, strAXYSYCVY3);
                                                                }
                                                            } else {
                                                                eLbhX59K(xmlPullParser, qLaNltKD);
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    eLbhX59K(xmlPullParser, qLaNltKD);
                                                }
                                            }
                                        }
                                    } else {
                                        eLbhX59K(xmlPullParser, qLaNltKD);
                                    }
                                } else {
                                    eLbhX59K(xmlPullParser, qLaNltKD);
                                }
                            }
                        }
                    } else {
                        eLbhX59K(xmlPullParser, qLaNltKD);
                    }
                }
            } catch (IOException | IllegalStateException | XmlPullParserException unused) {
                return null;
            }
        }
        return qLaNltKD.aXYSYCVY();
    }
}
