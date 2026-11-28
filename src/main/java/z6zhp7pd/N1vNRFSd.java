package z6zhp7pd;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.Base64;
import android.util.Xml;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n0wir8t.U080F;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class N1vNRFSd {

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public interface AAnYcst {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public final int aXYSYCVY;
        public final boolean eLbhX59K;
        public final String eszJ2B0a;
        public final int ivfTYNl;
        public final int osx7Pl0E;
        public final String zDWsfFRp;

        public LNd998w(String str, int i10, boolean z10, String str2, int i11, int i12) {
            this.eszJ2B0a = str;
            this.aXYSYCVY = i10;
            this.eLbhX59K = z10;
            this.zDWsfFRp = str2;
            this.ivfTYNl = i11;
            this.osx7Pl0E = i12;
        }

        public int aXYSYCVY() {
            return this.osx7Pl0E;
        }

        public int eLbhX59K() {
            return this.ivfTYNl;
        }

        public String eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int ivfTYNl() {
            return this.aXYSYCVY;
        }

        public boolean osx7Pl0E() {
            return this.eLbhX59K;
        }

        public String zDWsfFRp() {
            return this.zDWsfFRp;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static int eszJ2B0a(TypedArray typedArray, int i10) {
            return typedArray.getType(i10);
        }
    }

    /* JADX INFO: renamed from: z6zhp7pd.N1vNRFSd$N1vNRFSd, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class C2393N1vNRFSd implements AAnYcst {
        public final int aXYSYCVY;
        public final int eLbhX59K;
        public final List eszJ2B0a;
        public final String zDWsfFRp;

        public C2393N1vNRFSd(List list, int i10, int i11, String str) {
            this.eszJ2B0a = list;
            this.eLbhX59K = i10;
            this.aXYSYCVY = i11;
            this.zDWsfFRp = str;
        }

        public List aXYSYCVY() {
            return this.eszJ2B0a;
        }

        public String eLbhX59K() {
            return this.zDWsfFRp;
        }

        public int eszJ2B0a() {
            return this.eLbhX59K;
        }

        public int zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements AAnYcst {
        public final LNd998w[] eszJ2B0a;

        public RFQ3AA8(LNd998w[] lNd998wArr) {
            this.eszJ2B0a = lNd998wArr;
        }

        public LNd998w[] eszJ2B0a() {
            return this.eszJ2B0a;
        }
    }

    public static AAnYcst aXYSYCVY(XmlPullParser xmlPullParser, Resources resources) {
        int next;
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return ivfTYNl(xmlPullParser, resources);
        }
        throw new XmlPullParserException("No start tag found");
    }

    public static LNd998w dUI84(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), qojn7z.LNd998w.FontFamilyFont);
        int i10 = qojn7z.LNd998w.FontFamilyFont_fontWeight;
        if (!typedArrayObtainAttributes.hasValue(i10)) {
            i10 = qojn7z.LNd998w.FontFamilyFont_android_fontWeight;
        }
        int i11 = typedArrayObtainAttributes.getInt(i10, 400);
        int i12 = qojn7z.LNd998w.FontFamilyFont_fontStyle;
        if (!typedArrayObtainAttributes.hasValue(i12)) {
            i12 = qojn7z.LNd998w.FontFamilyFont_android_fontStyle;
        }
        boolean z10 = 1 == typedArrayObtainAttributes.getInt(i12, 0);
        int i13 = qojn7z.LNd998w.FontFamilyFont_ttcIndex;
        if (!typedArrayObtainAttributes.hasValue(i13)) {
            i13 = qojn7z.LNd998w.FontFamilyFont_android_ttcIndex;
        }
        int i14 = qojn7z.LNd998w.FontFamilyFont_fontVariationSettings;
        if (!typedArrayObtainAttributes.hasValue(i14)) {
            i14 = qojn7z.LNd998w.FontFamilyFont_android_fontVariationSettings;
        }
        String string = typedArrayObtainAttributes.getString(i14);
        int i15 = typedArrayObtainAttributes.getInt(i13, 0);
        int i16 = qojn7z.LNd998w.FontFamilyFont_font;
        if (!typedArrayObtainAttributes.hasValue(i16)) {
            i16 = qojn7z.LNd998w.FontFamilyFont_android_font;
        }
        int resourceId = typedArrayObtainAttributes.getResourceId(i16, 0);
        String string2 = typedArrayObtainAttributes.getString(i16);
        typedArrayObtainAttributes.recycle();
        while (xmlPullParser.next() != 3) {
            oZ7qYn(xmlPullParser);
        }
        return new LNd998w(string2, i11, z10, string, i15, resourceId);
    }

    public static List eLbhX59K(Resources resources, int i10) {
        if (i10 == 0) {
            return Collections.EMPTY_LIST;
        }
        TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(i10);
        try {
            if (typedArrayObtainTypedArray.length() == 0) {
                return Collections.EMPTY_LIST;
            }
            ArrayList arrayList = new ArrayList();
            if (eszJ2B0a(typedArrayObtainTypedArray, 0) == 1) {
                for (int i11 = 0; i11 < typedArrayObtainTypedArray.length(); i11++) {
                    int resourceId = typedArrayObtainTypedArray.getResourceId(i11, 0);
                    if (resourceId != 0) {
                        arrayList.add(rjljd6i(resources.getStringArray(resourceId)));
                    }
                }
            } else {
                arrayList.add(rjljd6i(resources.getStringArray(i10)));
            }
            return arrayList;
        } finally {
            typedArrayObtainTypedArray.recycle();
        }
    }

    public static int eszJ2B0a(TypedArray typedArray, int i10) {
        return MY3jR.eszJ2B0a(typedArray, i10);
    }

    public static AAnYcst ivfTYNl(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        xmlPullParser.require(2, null, "font-family");
        if (xmlPullParser.getName().equals("font-family")) {
            return osx7Pl0E(xmlPullParser, resources);
        }
        oZ7qYn(xmlPullParser);
        return null;
    }

    public static void oZ7qYn(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i10 = 1;
        while (i10 > 0) {
            int next = xmlPullParser.next();
            if (next == 2) {
                i10++;
            } else if (next == 3) {
                i10--;
            }
        }
    }

    public static AAnYcst osx7Pl0E(XmlPullParser xmlPullParser, Resources resources) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), qojn7z.LNd998w.FontFamily);
        String string = typedArrayObtainAttributes.getString(qojn7z.LNd998w.FontFamily_fontProviderAuthority);
        String string2 = typedArrayObtainAttributes.getString(qojn7z.LNd998w.FontFamily_fontProviderPackage);
        String string3 = typedArrayObtainAttributes.getString(qojn7z.LNd998w.FontFamily_fontProviderQuery);
        String string4 = typedArrayObtainAttributes.getString(qojn7z.LNd998w.FontFamily_fontProviderFallbackQuery);
        int resourceId = typedArrayObtainAttributes.getResourceId(qojn7z.LNd998w.FontFamily_fontProviderCerts, 0);
        int integer = typedArrayObtainAttributes.getInteger(qojn7z.LNd998w.FontFamily_fontProviderFetchStrategy, 1);
        int integer2 = typedArrayObtainAttributes.getInteger(qojn7z.LNd998w.FontFamily_fontProviderFetchTimeout, 500);
        String string5 = typedArrayObtainAttributes.getString(qojn7z.LNd998w.FontFamily_fontProviderSystemFontFamily);
        typedArrayObtainAttributes.recycle();
        if (string == null || string2 == null) {
            ArrayList arrayList = new ArrayList();
            while (xmlPullParser.next() != 3) {
                if (xmlPullParser.getEventType() == 2) {
                    if (xmlPullParser.getName().equals("font")) {
                        arrayList.add(dUI84(xmlPullParser, resources));
                    } else {
                        oZ7qYn(xmlPullParser);
                    }
                }
            }
            if (arrayList.isEmpty()) {
                return null;
            }
            return new RFQ3AA8((LNd998w[]) arrayList.toArray(new LNd998w[0]));
        }
        List listELbhX59K = eLbhX59K(resources, resourceId);
        ArrayList arrayList2 = new ArrayList();
        while (xmlPullParser.next() != 3) {
            if (xmlPullParser.getEventType() == 2) {
                if (xmlPullParser.getName().equals("fallback")) {
                    arrayList2.add(zDWsfFRp(xmlPullParser, resources, string, string2, listELbhX59K));
                } else {
                    oZ7qYn(xmlPullParser);
                }
            }
        }
        if (!arrayList2.isEmpty()) {
            return new C2393N1vNRFSd(arrayList2, integer, integer2, string5);
        }
        if (string3 == null) {
            throw new IllegalArgumentException("The provider font XML requires query attribute or fallback children.");
        }
        arrayList2.add(new sctyryv.N1vNRFSd(string, string2, string3, listELbhX59K, null, null));
        if (string4 != null) {
            arrayList2.add(new sctyryv.N1vNRFSd(string, string2, string4, listELbhX59K, null, null));
        }
        return new C2393N1vNRFSd(arrayList2, integer, integer2, string5);
    }

    public static List rjljd6i(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            arrayList.add(Base64.decode(str, 0));
        }
        return arrayList;
    }

    public static sctyryv.N1vNRFSd zDWsfFRp(XmlPullParser xmlPullParser, Resources resources, String str, String str2, List list) throws Exception {
        TypedArray typedArrayObtainAttributes = resources.obtainAttributes(Xml.asAttributeSet(xmlPullParser), qojn7z.LNd998w.FontFamilyProviderFallback);
        try {
            String string = typedArrayObtainAttributes.getString(qojn7z.LNd998w.FontFamilyProviderFallback_fontProviderQuery);
            String string2 = typedArrayObtainAttributes.getString(qojn7z.LNd998w.FontFamilyProviderFallback_fontProviderSystemFontFamily);
            String string3 = typedArrayObtainAttributes.getString(qojn7z.LNd998w.FontFamilyProviderFallback_fontVariationSettings);
            if (string == null) {
                throw new XmlPullParserException("query attribute must be set in fallback element");
            }
            while (xmlPullParser.next() != 3) {
                oZ7qYn(xmlPullParser);
            }
            sctyryv.N1vNRFSd n1vNRFSd = new sctyryv.N1vNRFSd(str, str2, string, list, string2, string3);
            U080F.eszJ2B0a(typedArrayObtainAttributes);
            return n1vNRFSd;
        } catch (Throwable th2) {
            if (typedArrayObtainAttributes == null) {
                throw th2;
            }
            try {
                U080F.eszJ2B0a(typedArrayObtainAttributes);
                throw th2;
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
                throw th2;
            }
        }
    }
}
