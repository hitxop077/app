package p596tg;

import Ac.RFQ3AA8;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p475pg.Country;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class W7Cnq5 {
    public static final MY3jR oZ7qYn = new MY3jR(null);
    public static final int rjljd6i = 8;
    public final String aXYSYCVY;
    public final int dUI84;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final int[] ivfTYNl;
    public final String osx7Pl0E;
    public final int[] zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final W7Cnq5 aXYSYCVY() {
            return new W7Cnq5("India", "IN", "91", new int[]{5, 5, 0}, new int[]{2, 0}, "^[6789]\\d{9}$");
        }

        public final int[] eLbhX59K(String str) {
            if (StringsKt.isBlank(str)) {
                return new int[0];
            }
            List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{RFQ3AA8.GTM_CONSTANTS_SEPERATER}, false, 0, 6, (Object) null);
            ArrayList arrayList = new ArrayList();
            Iterator it2 = listSplit$default.iterator();
            while (it2.hasNext()) {
                Integer intOrNull = StringsKt.toIntOrNull(StringsKt.trim((CharSequence) it2.next()).toString());
                if (intOrNull != null) {
                    arrayList.add(intOrNull);
                }
            }
            return CollectionsKt.toIntArray(arrayList);
        }

        public final W7Cnq5 eszJ2B0a(Country country) {
            Intrinsics.checkNotNullParameter(country, "country");
            return new W7Cnq5(country.getCountryName(), country.getIsoCode(), country.getIsdCode(), eLbhX59K(country.getPattern()), eLbhX59K(country.getDelimiters()), country.getRegex());
        }

        public MY3jR() {
        }
    }

    public W7Cnq5(String countryName, String isoCode, String isdCode, int[] patternGroups, int[] delimiterCodes, String regex) {
        Intrinsics.checkNotNullParameter(countryName, "countryName");
        Intrinsics.checkNotNullParameter(isoCode, "isoCode");
        Intrinsics.checkNotNullParameter(isdCode, "isdCode");
        Intrinsics.checkNotNullParameter(patternGroups, "patternGroups");
        Intrinsics.checkNotNullParameter(delimiterCodes, "delimiterCodes");
        Intrinsics.checkNotNullParameter(regex, "regex");
        this.eszJ2B0a = countryName;
        this.aXYSYCVY = isoCode;
        this.eLbhX59K = isdCode;
        this.zDWsfFRp = patternGroups;
        this.ivfTYNl = delimiterCodes;
        this.osx7Pl0E = regex;
        this.dUI84 = patternGroups.length == 0 ? 10 : ArraysKt.sum(patternGroups);
    }

    public final int[] aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final String dUI84() {
        return this.osx7Pl0E;
    }

    public final String eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, w7Cnq5.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, w7Cnq5.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, w7Cnq5.ivfTYNl) && Intrinsics.areEqual(this.osx7Pl0E, w7Cnq5.osx7Pl0E);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + Arrays.hashCode(this.zDWsfFRp)) * 31) + Arrays.hashCode(this.ivfTYNl)) * 31) + this.osx7Pl0E.hashCode();
    }

    public final int ivfTYNl() {
        return this.dUI84;
    }

    public final boolean oZ7qYn() {
        int[] iArr = this.zDWsfFRp;
        if (!(iArr.length == 0)) {
            for (int i10 : iArr) {
                if (i10 > 0) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int[] osx7Pl0E() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "LoginCountryRecord(countryName=" + this.eszJ2B0a + ", isoCode=" + this.aXYSYCVY + ", isdCode=" + this.eLbhX59K + ", patternGroups=" + Arrays.toString(this.zDWsfFRp) + ", delimiterCodes=" + Arrays.toString(this.ivfTYNl) + ", regex=" + this.osx7Pl0E + ")";
    }

    public final String zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
