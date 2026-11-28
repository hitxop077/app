package p596tg;

import android.content.Context;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class LNd998w {
    public static final List aXYSYCVY;
    public static final Map eLbhX59K;
    public static final LNd998w eszJ2B0a;
    public static final int zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final W7Cnq5 aXYSYCVY;
        public final String eLbhX59K;
        public final boolean eszJ2B0a;

        public MY3jR(boolean z10, W7Cnq5 country, String str) {
            Intrinsics.checkNotNullParameter(country, "country");
            this.eszJ2B0a = z10;
            this.aXYSYCVY = country;
            this.eLbhX59K = str;
        }

        public final String aXYSYCVY() {
            return this.eLbhX59K;
        }

        public final boolean eLbhX59K() {
            return this.eszJ2B0a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MY3jR)) {
                return false;
            }
            MY3jR mY3jR = (MY3jR) obj;
            return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K);
        }

        public final W7Cnq5 eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            int iHashCode = ((Boolean.hashCode(this.eszJ2B0a) * 31) + this.aXYSYCVY.hashCode()) * 31;
            String str = this.eLbhX59K;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            return "LaunchContext(showCountryPicker=" + this.eszJ2B0a + ", country=" + this.aXYSYCVY + ", sessionMobileDigits=" + this.eLbhX59K + ")";
        }
    }

    static {
        LNd998w lNd998w = new LNd998w();
        eszJ2B0a = lNd998w;
        List listListOf = CollectionsKt.listOf((Object[]) new W7Cnq5[]{W7Cnq5.oZ7qYn.aXYSYCVY(), lNd998w.ivfTYNl("Australia", "AU", "61", new int[]{3, 3, 3}, new int[]{2, 2}, "^[0-9]\\d{8}$"), lNd998w.ivfTYNl("Canada", "CA", "1", new int[]{3, 3, 4}, new int[]{1, 2}, "^[0-9]\\d{9}$"), lNd998w.ivfTYNl("Hong Kong", "HK", "852", new int[]{4, 4, 0}, new int[]{2, 0}, "^[0-9]\\d{7}$"), lNd998w.ivfTYNl("Oman", SDKConstants.KEY_MERCHANT_TYPE, "968", new int[]{4, 4, 0}, new int[]{2, 0}, "^[0-9]\\d{7}$"), lNd998w.ivfTYNl("Qatar", "QA", "974", new int[]{8, 0, 0}, new int[]{0, 0}, "^[3567]\\d{7}$"), lNd998w.ivfTYNl("Saudi Arabia", "SA", "966", new int[]{2, 7, 0}, new int[]{2, 0}, "^[0-9]\\d{8}$"), lNd998w.ivfTYNl("Singapore", "SG", "65", new int[]{4, 4, 0}, new int[]{2, 0}, "^[1-9]\\d{7}$"), lNd998w.ivfTYNl("United Arab Emirates", "AE", "971", new int[]{2, 3, 4}, new int[]{2, 2}, "^[0-9]\\d{8}$"), lNd998w.ivfTYNl("United Kingdom", "GB", "44", new int[]{4, 6, 0}, new int[]{2, 0}, "^(7)\\d{9}$"), lNd998w.ivfTYNl("United States of America", "US", "1", new int[]{3, 3, 4}, new int[]{1, 3}, "^[0-9]\\d{9}$"), lNd998w.ivfTYNl("France", "FR", "33", new int[]{1, 2, 2, 2, 2}, new int[]{1, 2}, "^[0-9]\\d{8}$"), lNd998w.ivfTYNl("Malaysia", "MY", SFMiYa.HOTEL_VIRTICAL_ID, new int[]{2, 3, 4}, new int[]{2, 2}, "^[0-9]\\d{8,9}$"), lNd998w.ivfTYNl("Argentina", "AR", "54", new int[]{10, 0, 0}, new int[]{0, 0}, "^[0-9]\\d{9}$")});
        aXYSYCVY = listListOf;
        List list = listListOf;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
        for (Object obj : list) {
            String upperCase = ((W7Cnq5) obj).zDWsfFRp().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            linkedHashMap.put(upperCase, obj);
        }
        eLbhX59K = linkedHashMap;
        zDWsfFRp = 8;
    }

    public final W7Cnq5 aXYSYCVY(String iso) {
        Intrinsics.checkNotNullParameter(iso, "iso");
        Map map = eLbhX59K;
        String upperCase = StringsKt.trim((CharSequence) iso).toString().toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        W7Cnq5 w7Cnq5 = (W7Cnq5) map.get(upperCase);
        return w7Cnq5 == null ? W7Cnq5.oZ7qYn.aXYSYCVY() : w7Cnq5;
    }

    public final MY3jR eLbhX59K(Context context) {
        String strAXYSYCVY;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        boolean zEszJ2B0a = GU39Hcg.eszJ2B0a.eszJ2B0a(context);
        NUIvmoc.MY3jR mY3jREszJ2B0a = NUIvmoc.eszJ2B0a.eszJ2B0a(context);
        W7Cnq5 w7Cnq5AXYSYCVY = N1vNRFSd.eszJ2B0a.aXYSYCVY(zDWsfFRp(context, zEszJ2B0a, mY3jREszJ2B0a));
        String str = null;
        if (mY3jREszJ2B0a != null && (strAXYSYCVY = mY3jREszJ2B0a.aXYSYCVY()) != null && (string = StringsKt.trim((CharSequence) strAXYSYCVY).toString()) != null && string.length() > 0) {
            str = string;
        }
        return new MY3jR(zEszJ2B0a, w7Cnq5AXYSYCVY, str);
    }

    public final List eszJ2B0a() {
        return aXYSYCVY;
    }

    public final W7Cnq5 ivfTYNl(String str, String str2, String str3, int[] iArr, int[] iArr2, String str4) {
        return new W7Cnq5(str, str2, str3, iArr, iArr2, str4);
    }

    public final String zDWsfFRp(Context context, boolean z10, NUIvmoc.MY3jR mY3jR) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strAXYSYCVY = Gyx10a.eszJ2B0a.aXYSYCVY(context);
        if (strAXYSYCVY != null) {
            return strAXYSYCVY;
        }
        if (mY3jR != null) {
            return mY3jR.eszJ2B0a();
        }
        return !z10 ? "IN" : AAnYcst.eszJ2B0a.aXYSYCVY(context, eszJ2B0a());
    }
}
