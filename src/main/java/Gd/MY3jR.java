package Gd;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.phoenix.provider.zRw.YiyAhAFssd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final String eLbhX59K(String rawHost) {
        Intrinsics.checkNotNullParameter(rawHost, "rawHost");
        String lowerCase = StringsKt.trim((CharSequence) rawHost).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() == 0) {
            return null;
        }
        if (lowerCase.charAt(lowerCase.length() - 1) == '.') {
            lowerCase = lowerCase.substring(0, lowerCase.length() - 1);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "substring(...)");
        }
        if (lowerCase.length() == 0) {
            return null;
        }
        return lowerCase;
    }

    public final boolean eszJ2B0a(char c10) {
        if ('a' <= c10 && c10 < '{') {
            return true;
        }
        if ('A' > c10 || c10 >= '[') {
            return ('0' <= c10 && c10 < ':') || c10 == '.' || c10 == '-' || c10 == '_';
        }
        return true;
    }

    public final boolean aXYSYCVY(String str) {
        Intrinsics.checkNotNullParameter(str, YiyAhAFssd.fVEfNGXmaZYc);
        if (str.length() > 0) {
            for (int i10 = 0; i10 < str.length(); i10++) {
                if (eszJ2B0a.eszJ2B0a(str.charAt(i10))) {
                }
            }
            return true;
        }
        return false;
    }
}
