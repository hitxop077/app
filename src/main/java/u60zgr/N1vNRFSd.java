package u60zgr;

import com.google.android.exoplayer2.IGWlX;
import com.google.common.collect.UhFXwfhx;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import t3jmd7k.CWlPQz9u;
import t3jmd7k.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class N1vNRFSd {
    public static final String[] eszJ2B0a = {"Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"};
    public static final String[] aXYSYCVY = {"Camera:MotionPhotoPresentationTimestampUs", "GCamera:MotionPhotoPresentationTimestampUs", "Camera:MicroVideoPresentationTimestampUs", "GCamera:MicroVideoPresentationTimestampUs"};
    public static final String[] eLbhX59K = {"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};

    public static AAnYcst aXYSYCVY(String str) throws XmlPullParserException, IOException {
        XmlPullParser xmlPullParserNewPullParser = XmlPullParserFactory.newInstance().newPullParser();
        xmlPullParserNewPullParser.setInput(new StringReader(str));
        xmlPullParserNewPullParser.next();
        if (!CWlPQz9u.ivfTYNl(xmlPullParserNewPullParser, "x:xmpmeta")) {
            throw IGWlX.createForMalformedContainer("Couldn't find xmp metadata", null);
        }
        UhFXwfhx uhFXwfhxOf = UhFXwfhx.of();
        long jIvfTYNl = -9223372036854775807L;
        do {
            xmlPullParserNewPullParser.next();
            if (CWlPQz9u.ivfTYNl(xmlPullParserNewPullParser, "rdf:Description")) {
                if (!zDWsfFRp(xmlPullParserNewPullParser)) {
                    return null;
                }
                jIvfTYNl = ivfTYNl(xmlPullParserNewPullParser);
                uhFXwfhxOf = eLbhX59K(xmlPullParserNewPullParser);
            } else if (CWlPQz9u.ivfTYNl(xmlPullParserNewPullParser, "Container:Directory")) {
                uhFXwfhxOf = osx7Pl0E(xmlPullParserNewPullParser, "Container", "Item");
            } else if (CWlPQz9u.ivfTYNl(xmlPullParserNewPullParser, "GContainer:Directory")) {
                uhFXwfhxOf = osx7Pl0E(xmlPullParserNewPullParser, "GContainer", "GContainerItem");
            }
        } while (!CWlPQz9u.eLbhX59K(xmlPullParserNewPullParser, "x:xmpmeta"));
        if (uhFXwfhxOf.isEmpty()) {
            return null;
        }
        return new AAnYcst(jIvfTYNl, uhFXwfhxOf);
    }

    public static UhFXwfhx eLbhX59K(XmlPullParser xmlPullParser) {
        for (String str : eLbhX59K) {
            String strEszJ2B0a = CWlPQz9u.eszJ2B0a(xmlPullParser, str);
            if (strEszJ2B0a != null) {
                return UhFXwfhx.of(new AAnYcst.MY3jR("image/jpeg", "Primary", 0L, 0L), new AAnYcst.MY3jR("video/mp4", "MotionPhoto", Long.parseLong(strEszJ2B0a), 0L));
            }
        }
        return UhFXwfhx.of();
    }

    public static AAnYcst eszJ2B0a(String str) {
        try {
            return aXYSYCVY(str);
        } catch (IGWlX | NumberFormatException | XmlPullParserException unused) {
            O5Z56VT6.rjljd6i("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
            return null;
        }
    }

    public static long ivfTYNl(XmlPullParser xmlPullParser) {
        for (String str : aXYSYCVY) {
            String strEszJ2B0a = CWlPQz9u.eszJ2B0a(xmlPullParser, str);
            if (strEszJ2B0a != null) {
                long j10 = Long.parseLong(strEszJ2B0a);
                if (j10 == -1) {
                    return -9223372036854775807L;
                }
                return j10;
            }
        }
        return -9223372036854775807L;
    }

    public static UhFXwfhx osx7Pl0E(XmlPullParser xmlPullParser, String str, String str2) throws XmlPullParserException, IOException {
        UhFXwfhx.MY3jR mY3jRBuilder = UhFXwfhx.builder();
        String strConcat = String.valueOf(str).concat(":Item");
        String strConcat2 = String.valueOf(str).concat(":Directory");
        do {
            xmlPullParser.next();
            if (CWlPQz9u.ivfTYNl(xmlPullParser, strConcat)) {
                String strConcat3 = String.valueOf(str2).concat(":Mime");
                String strConcat4 = String.valueOf(str2).concat(":Semantic");
                String strConcat5 = String.valueOf(str2).concat(":Length");
                String strConcat6 = String.valueOf(str2).concat(":Padding");
                String strEszJ2B0a = CWlPQz9u.eszJ2B0a(xmlPullParser, strConcat3);
                String strEszJ2B0a2 = CWlPQz9u.eszJ2B0a(xmlPullParser, strConcat4);
                String strEszJ2B0a3 = CWlPQz9u.eszJ2B0a(xmlPullParser, strConcat5);
                String strEszJ2B0a4 = CWlPQz9u.eszJ2B0a(xmlPullParser, strConcat6);
                if (strEszJ2B0a == null || strEszJ2B0a2 == null) {
                    return UhFXwfhx.of();
                }
                mY3jRBuilder.eszJ2B0a(new AAnYcst.MY3jR(strEszJ2B0a, strEszJ2B0a2, strEszJ2B0a3 != null ? Long.parseLong(strEszJ2B0a3) : 0L, strEszJ2B0a4 != null ? Long.parseLong(strEszJ2B0a4) : 0L));
            }
        } while (!CWlPQz9u.eLbhX59K(xmlPullParser, strConcat2));
        return mY3jRBuilder.ivfTYNl();
    }

    public static boolean zDWsfFRp(XmlPullParser xmlPullParser) {
        for (String str : eszJ2B0a) {
            String strEszJ2B0a = CWlPQz9u.eszJ2B0a(xmlPullParser, str);
            if (strEszJ2B0a != null) {
                return Integer.parseInt(strEszJ2B0a) == 1;
            }
        }
        return false;
    }
}
