package Sh;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class RFQ3AA8 {
    public static final LNd998w aXYSYCVY(String fullText) {
        Intrinsics.checkNotNullParameter(fullText, "fullText");
        String string = StringsKt.trim((CharSequence) fullText).toString();
        if (string.length() == 0) {
            return new LNd998w("", null);
        }
        int iIndexOf$default = StringsKt.indexOf$default((CharSequence) string, ' ', 0, false, 6, (Object) null);
        if (iIndexOf$default == -1) {
            return new LNd998w(string, null);
        }
        String strSubstring = string.substring(0, iIndexOf$default);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strSubstring2 = string.substring(iIndexOf$default + 1);
        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
        String string2 = StringsKt.trim((CharSequence) strSubstring2).toString();
        return (!eszJ2B0a(strSubstring) || string2.length() <= 0) ? new LNd998w(string, null) : new LNd998w(string2, strSubstring);
    }

    public static final boolean eszJ2B0a(String str) {
        if (str.length() == 0) {
            return false;
        }
        int iCodePointAt = str.codePointAt(0);
        return Character.getType(iCodePointAt) == 28 || Character.charCount(iCodePointAt) > 1;
    }
}
