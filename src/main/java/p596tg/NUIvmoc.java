package p596tg;

import android.content.Context;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import p497q7.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class NUIvmoc {
    public static final NUIvmoc eszJ2B0a = new NUIvmoc();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final String aXYSYCVY;
        public final String eszJ2B0a;

        public MY3jR(String mobileDigits, String countryIso) {
            Intrinsics.checkNotNullParameter(mobileDigits, "mobileDigits");
            Intrinsics.checkNotNullParameter(countryIso, "countryIso");
            this.eszJ2B0a = mobileDigits;
            this.aXYSYCVY = countryIso;
        }

        public final String aXYSYCVY() {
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
            return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
        }

        public final String eszJ2B0a() {
            return this.aXYSYCVY;
        }

        public int hashCode() {
            return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
        }

        public String toString() {
            return "Hint(mobileDigits=" + this.eszJ2B0a + ", countryIso=" + this.aXYSYCVY + ")";
        }
    }

    public final MY3jR eszJ2B0a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strIQPti = Lx1jI.iQPti(context);
        String string = strIQPti != null ? StringsKt.trim((CharSequence) strIQPti).toString() : null;
        if (string == null) {
            string = "";
        }
        String strJdF33N = OAuthPreferenceHelper.eszJ2B0a.jdF33N();
        String string2 = strJdF33N != null ? StringsKt.trim((CharSequence) strJdF33N).toString() : null;
        String str = string2 != null ? string2 : "";
        if (string.length() == 0 || str.length() == 0) {
            return null;
        }
        String upperCase = str.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        return new MY3jR(string, upperCase);
    }
}
