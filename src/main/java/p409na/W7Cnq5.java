package p409na;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ku.XbU7b;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class W7Cnq5 extends VVpVRy {
    public final String ivfTYNl;
    public final String zDWsfFRp;
    public static final AAnYcst osx7Pl0E = new AAnYcst(null);
    public static final W7Cnq5 dUI84 = new W7Cnq5(XbU7b.ANY_MARKER, XbU7b.ANY_MARKER, null, 4, null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst {
        public /* synthetic */ AAnYcst(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 aXYSYCVY(String value) throws p409na.MY3jR {
            Intrinsics.checkNotNullParameter(value, "value");
            if (StringsKt.isBlank(value)) {
                return eszJ2B0a();
            }
            VVpVRy.MY3jR mY3jR = VVpVRy.eLbhX59K;
            Lx1jI lx1jI = (Lx1jI) CollectionsKt.last(AXWzg4r.zDWsfFRp(value));
            String strAXYSYCVY = lx1jI.aXYSYCVY();
            List listEszJ2B0a = lx1jI.eszJ2B0a();
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) strAXYSYCVY, '/', 0, false, 6, (Object) null);
            if (iIndexOf$default == -1) {
                if (Intrinsics.areEqual(StringsKt.trim((CharSequence) strAXYSYCVY).toString(), XbU7b.ANY_MARKER)) {
                    return W7Cnq5.osx7Pl0E.eszJ2B0a();
                }
                throw new p409na.MY3jR(value);
            }
            String strSubstring = strAXYSYCVY.substring(0, iIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            String string = StringsKt.trim((CharSequence) strSubstring).toString();
            if (string.length() == 0) {
                throw new p409na.MY3jR(value);
            }
            String strSubstring2 = strAXYSYCVY.substring(iIndexOf$default + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            String string2 = StringsKt.trim((CharSequence) strSubstring2).toString();
            if (StringsKt.contains$default((CharSequence) string, ' ', false, 2, (Object) null) || StringsKt.contains$default((CharSequence) string2, ' ', false, 2, (Object) null)) {
                throw new p409na.MY3jR(value);
            }
            if (string2.length() == 0 || StringsKt.contains$default((CharSequence) string2, '/', false, 2, (Object) null)) {
                throw new p409na.MY3jR(value);
            }
            return new W7Cnq5(string, string2, listEszJ2B0a);
        }

        public final W7Cnq5 eszJ2B0a() {
            return W7Cnq5.dUI84;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w {
        public static final LNd998w eszJ2B0a = new LNd998w();
        public static final W7Cnq5 aXYSYCVY = new W7Cnq5("text", XbU7b.ANY_MARKER, null, 4, null);
        public static final W7Cnq5 eLbhX59K = new W7Cnq5("text", "plain", null, 4, null);
        public static final W7Cnq5 zDWsfFRp = new W7Cnq5("text", "css", null, 4, null);
        public static final W7Cnq5 ivfTYNl = new W7Cnq5("text", "csv", null, 4, null);
        public static final W7Cnq5 osx7Pl0E = new W7Cnq5("text", "html", null, 4, null);
        public static final W7Cnq5 dUI84 = new W7Cnq5("text", "javascript", null, 4, null);
        public static final W7Cnq5 oZ7qYn = new W7Cnq5("text", "vcard", null, 4, null);
        public static final W7Cnq5 rjljd6i = new W7Cnq5("text", "xml", null, 4, null);
        public static final W7Cnq5 zPJpxWz = new W7Cnq5("text", "event-stream", null, 4, null);

        public final W7Cnq5 eszJ2B0a() {
            return eLbhX59K;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static final W7Cnq5 dUI84;
        public static final W7Cnq5 n84TFkA9;
        public static final W7Cnq5 uYRSwDm;
        public static final MY3jR eszJ2B0a = new MY3jR();
        public static final W7Cnq5 aXYSYCVY = new W7Cnq5("application", XbU7b.ANY_MARKER, null, 4, null);
        public static final W7Cnq5 eLbhX59K = new W7Cnq5("application", "atom+xml", null, 4, null);
        public static final W7Cnq5 zDWsfFRp = new W7Cnq5("application", "cbor", null, 4, null);
        public static final W7Cnq5 ivfTYNl = new W7Cnq5("application", "json", null, 4, null);
        public static final W7Cnq5 osx7Pl0E = new W7Cnq5("application", "hal+json", null, 4, null);
        public static final W7Cnq5 oZ7qYn = new W7Cnq5("application", "octet-stream", null, 4, null);
        public static final W7Cnq5 rjljd6i = new W7Cnq5("application", "rss+xml", null, 4, null);
        public static final W7Cnq5 zPJpxWz = new W7Cnq5("application", "soap+xml", null, 4, null);
        public static final W7Cnq5 qLLw0g = new W7Cnq5("application", "xml", null, 4, null);
        public static final W7Cnq5 q1ORKN = new W7Cnq5("application", "xml-dtd", null, 4, 0 == true ? 1 : 0);
        public static final W7Cnq5 uTIfLNK0 = new W7Cnq5("application", "yaml", null, 4, null);
        public static final W7Cnq5 yxejkub = new W7Cnq5("application", "gzip", null, 4, null);
        public static final W7Cnq5 mTWLV = new W7Cnq5("application", "x-www-form-urlencoded", null, 4, null);
        public static final W7Cnq5 rJCQt16 = new W7Cnq5("application", SFMiYa.ATTACHMENT_TYPE_PDF, null, 4, null);
        public static final W7Cnq5 jAM6dcNA = new W7Cnq5("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet", null, 4, null);
        public static final W7Cnq5 rtsRj = new W7Cnq5("application", "vnd.openxmlformats-officedocument.wordprocessingml.document", null, 4, 0 == true ? 1 : 0);
        public static final W7Cnq5 oyaOvpOs = new W7Cnq5("application", "vnd.openxmlformats-officedocument.presentationml.presentation", null, 4, null);
        public static final W7Cnq5 bsO5Vo = new W7Cnq5("application", "wasm", null, 4, null);
        public static final W7Cnq5 sMxPLer = new W7Cnq5("application", "problem+json", null, 4, null);
        public static final W7Cnq5 c1pvtY = new W7Cnq5("application", "problem+xml", null, 4, null);

        static {
            DefaultConstructorMarker defaultConstructorMarker = null;
            dUI84 = new W7Cnq5("application", "javascript", null, 4, defaultConstructorMarker);
            uYRSwDm = new W7Cnq5("application", "zip", null, 4, defaultConstructorMarker);
            n84TFkA9 = new W7Cnq5("application", "protobuf", null, 4, defaultConstructorMarker);
        }

        public final W7Cnq5 eszJ2B0a() {
            return oZ7qYn;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();
        public static final W7Cnq5 aXYSYCVY = new W7Cnq5("multipart", XbU7b.ANY_MARKER, null, 4, null);
        public static final W7Cnq5 eLbhX59K = new W7Cnq5("multipart", "mixed", null, 4, null);
        public static final W7Cnq5 zDWsfFRp = new W7Cnq5("multipart", "alternative", null, 4, null);
        public static final W7Cnq5 ivfTYNl = new W7Cnq5("multipart", "related", null, 4, null);
        public static final W7Cnq5 osx7Pl0E = new W7Cnq5("multipart", "form-data", null, 4, null);
        public static final W7Cnq5 dUI84 = new W7Cnq5("multipart", "signed", null, 4, null);
        public static final W7Cnq5 oZ7qYn = new W7Cnq5("multipart", "encrypted", null, 4, null);
        public static final W7Cnq5 rjljd6i = new W7Cnq5("multipart", "byteranges", null, 4, null);

        public final W7Cnq5 aXYSYCVY() {
            return osx7Pl0E;
        }

        public final boolean eszJ2B0a(CharSequence contentType) {
            Intrinsics.checkNotNullParameter(contentType, "contentType");
            return StringsKt.startsWith(contentType, (CharSequence) "multipart/", true);
        }
    }

    public W7Cnq5(String str, String str2, String str3, List list) {
        super(str3, list);
        this.zDWsfFRp = str;
        this.ivfTYNl = str2;
    }

    public final boolean dUI84(W7Cnq5 pattern) {
        boolean zEquals;
        Intrinsics.checkNotNullParameter(pattern, "pattern");
        if (!Intrinsics.areEqual(pattern.zDWsfFRp, XbU7b.ANY_MARKER) && !StringsKt.equals(pattern.zDWsfFRp, this.zDWsfFRp, true)) {
            return false;
        }
        if (!Intrinsics.areEqual(pattern.ivfTYNl, XbU7b.ANY_MARKER) && !StringsKt.equals(pattern.ivfTYNl, this.ivfTYNl, true)) {
            return false;
        }
        for (Bv3FS bv3FS : pattern.aXYSYCVY()) {
            String strEszJ2B0a = bv3FS.eszJ2B0a();
            String strAXYSYCVY = bv3FS.aXYSYCVY();
            if (!Intrinsics.areEqual(strEszJ2B0a, XbU7b.ANY_MARKER)) {
                String strELbhX59K = eLbhX59K(strEszJ2B0a);
                zEquals = Intrinsics.areEqual(strAXYSYCVY, XbU7b.ANY_MARKER) ? strELbhX59K != null : StringsKt.equals(strELbhX59K, strAXYSYCVY, true);
            } else if (!Intrinsics.areEqual(strAXYSYCVY, XbU7b.ANY_MARKER)) {
                List listAXYSYCVY = aXYSYCVY();
                if (!(listAXYSYCVY instanceof Collection) || !listAXYSYCVY.isEmpty()) {
                    Iterator it2 = listAXYSYCVY.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            if (StringsKt.equals(((Bv3FS) it2.next()).zDWsfFRp(), strAXYSYCVY, true)) {
                            }
                        }
                    }
                }
            }
            if (!zEquals) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return StringsKt.equals(this.zDWsfFRp, w7Cnq5.zDWsfFRp, true) && StringsKt.equals(this.ivfTYNl, w7Cnq5.ivfTYNl, true) && Intrinsics.areEqual(aXYSYCVY(), w7Cnq5.aXYSYCVY());
    }

    public int hashCode() {
        String str = this.zDWsfFRp;
        Locale locale = Locale.ROOT;
        String lowerCase = str.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        int iHashCode = lowerCase.hashCode();
        String lowerCase2 = this.ivfTYNl.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return iHashCode + (iHashCode * 31) + lowerCase2.hashCode() + (aXYSYCVY().hashCode() * 31);
    }

    public final String ivfTYNl() {
        return this.zDWsfFRp;
    }

    public final W7Cnq5 oZ7qYn(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        return osx7Pl0E(name, value) ? this : new W7Cnq5(this.zDWsfFRp, this.ivfTYNl, eszJ2B0a(), CollectionsKt.plus((Collection<? extends Bv3FS>) aXYSYCVY(), new Bv3FS(name, value)));
    }

    public final boolean osx7Pl0E(String str, String str2) {
        int size = aXYSYCVY().size();
        if (size != 0) {
            if (size != 1) {
                List<Bv3FS> listAXYSYCVY = aXYSYCVY();
                if ((listAXYSYCVY instanceof Collection) && listAXYSYCVY.isEmpty()) {
                    return false;
                }
                for (Bv3FS bv3FS : listAXYSYCVY) {
                    if (StringsKt.equals(bv3FS.eLbhX59K(), str, true) && StringsKt.equals(bv3FS.zDWsfFRp(), str2, true)) {
                        return true;
                    }
                }
                return false;
            }
            Bv3FS bv3FS2 = (Bv3FS) aXYSYCVY().get(0);
            if (StringsKt.equals(bv3FS2.eLbhX59K(), str, true) && StringsKt.equals(bv3FS2.zDWsfFRp(), str2, true)) {
                return true;
            }
        }
        return false;
    }

    public /* synthetic */ W7Cnq5(String str, String str2, List list, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? CollectionsKt.emptyList() : list);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public W7Cnq5(String contentType, String contentSubtype, List parameters) {
        this(contentType, contentSubtype, contentType + '/' + contentSubtype, parameters);
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(contentSubtype, "contentSubtype");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
    }
}
