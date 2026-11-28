package p721xn;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class MY3jR {
    public static /* synthetic */ boolean aXYSYCVY(String str, String str2, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return eszJ2B0a(str, str2, z10);
    }

    public static final void eLbhX59K(String str, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (str != null) {
            StringsKt.isBlank(str);
        }
    }

    public static final boolean eszJ2B0a(String str, String str2, boolean z10) {
        Matcher matcher;
        if (str != null && str2 != null) {
            Locale locale = Locale.ROOT;
            String lowerCase = str2.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            Pattern patternCompile = Pattern.compile(lowerCase);
            if (patternCompile != null) {
                if (z10) {
                    matcher = patternCompile.matcher(str);
                    Intrinsics.checkNotNull(matcher);
                } else {
                    String lowerCase2 = str.toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                    matcher = patternCompile.matcher(lowerCase2);
                    Intrinsics.checkNotNull(matcher);
                }
                return matcher.find();
            }
        }
        return false;
    }

    public static /* synthetic */ void ivfTYNl(String str, String str2, Throwable th2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            th2 = null;
        }
        zDWsfFRp(str, str2, th2);
    }

    public static final void zDWsfFRp(String str, String message, Throwable th2) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (str != null) {
            StringsKt.isBlank(str);
        }
    }
}
