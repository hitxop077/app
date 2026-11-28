package p596tg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eLbhX59K;
        public final W7Cnq5 eszJ2B0a;
        public final boolean ivfTYNl;
        public final String zDWsfFRp;

        public MY3jR(W7Cnq5 country, String nameStart, String nameMatch, String nameEnd) {
            Intrinsics.checkNotNullParameter(country, "country");
            Intrinsics.checkNotNullParameter(nameStart, "nameStart");
            Intrinsics.checkNotNullParameter(nameMatch, "nameMatch");
            Intrinsics.checkNotNullParameter(nameEnd, "nameEnd");
            this.eszJ2B0a = country;
            this.aXYSYCVY = nameStart;
            this.eLbhX59K = nameMatch;
            this.zDWsfFRp = nameEnd;
            this.ivfTYNl = nameMatch.length() > 0;
        }

        public final String aXYSYCVY() {
            return this.zDWsfFRp;
        }

        public final String eLbhX59K() {
            return this.eLbhX59K;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
        }

        public final W7Cnq5 eszJ2B0a() {
            return this.eszJ2B0a;
        }

        public int hashCode() {
            return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + this.zDWsfFRp.hashCode();
        }

        public String toString() {
            return "Row(country=" + this.eszJ2B0a + ", nameStart=" + this.aXYSYCVY + ", nameMatch=" + this.eLbhX59K + ", nameEnd=" + this.zDWsfFRp + ")";
        }

        public final String zDWsfFRp() {
            return this.aXYSYCVY;
        }
    }

    public final List eszJ2B0a(List countries, String rawQuery) {
        MY3jR mY3jR;
        Intrinsics.checkNotNullParameter(countries, "countries");
        Intrinsics.checkNotNullParameter(rawQuery, "rawQuery");
        String lowerCase = StringsKt.trim((CharSequence) rawQuery).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() == 0) {
            List<W7Cnq5> list = countries;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
            for (W7Cnq5 w7Cnq5 : list) {
                arrayList.add(new MY3jR(w7Cnq5, w7Cnq5.eszJ2B0a(), "", ""));
            }
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = countries.iterator();
        while (it2.hasNext()) {
            W7Cnq5 w7Cnq6 = (W7Cnq5) it2.next();
            String lowerCase2 = w7Cnq6.eszJ2B0a().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            int iIndexOf$default = StringsKt.indexOf$default((CharSequence) lowerCase2, lowerCase, 0, false, 6, (Object) null);
            if (iIndexOf$default < 0) {
                mY3jR = null;
            } else {
                String strSubstring = w7Cnq6.eszJ2B0a().substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String strSubstring2 = w7Cnq6.eszJ2B0a().substring(iIndexOf$default, lowerCase.length() + iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                String strSubstring3 = w7Cnq6.eszJ2B0a().substring(iIndexOf$default + lowerCase.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                mY3jR = new MY3jR(w7Cnq6, strSubstring, strSubstring2, strSubstring3);
            }
            if (mY3jR != null) {
                arrayList2.add(mY3jR);
            }
        }
        return arrayList2;
    }
}
