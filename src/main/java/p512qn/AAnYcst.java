package p512qn;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst {
    public static final AAnYcst eszJ2B0a = new AAnYcst();

    public final boolean eszJ2B0a(String text, String regex, boolean z10) {
        Matcher matcher;
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(regex, "regex");
        Locale locale = Locale.ROOT;
        String lowerCase = regex.toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        Pattern patternCompile = Pattern.compile(lowerCase);
        if (z10) {
            matcher = patternCompile.matcher(text);
        } else {
            String lowerCase2 = text.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            matcher = patternCompile.matcher(lowerCase2);
        }
        if (matcher != null) {
            return matcher.find();
        }
        return false;
    }
}
