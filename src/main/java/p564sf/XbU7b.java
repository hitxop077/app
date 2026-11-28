package p564sf;

import androidx.compose.ui.text.ECK8f;
import androidx.compose.ui.text.Kuh1mAB7;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b {
    public final int eszJ2B0a = 7;
    public final int aXYSYCVY = 2;

    public final Pair eszJ2B0a(String inputNumber, boolean z10, String currentNumpadInput, String displayAmount, long j10) {
        long jEszJ2B0a;
        Intrinsics.checkNotNullParameter(inputNumber, "inputNumber");
        Intrinsics.checkNotNullParameter(currentNumpadInput, "currentNumpadInput");
        Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
        if (!z10) {
            String str = displayAmount;
            String strReplace$default = StringsKt.replace$default(str, ",", "", false, 4, (Object) null);
            if (StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) ".", false, 2, (Object) null)) {
                if (StringsKt.substringAfter$default(strReplace$default, '.', (String) null, 2, (Object) null).length() >= this.aXYSYCVY) {
                    return null;
                }
            } else if (strReplace$default.length() >= this.eszJ2B0a) {
                return null;
            }
            if (Intrinsics.areEqual(str, "0") && Intrinsics.areEqual(inputNumber, "0")) {
                return null;
            }
            if (Intrinsics.areEqual(str, "0")) {
                str = "";
                jEszJ2B0a = ECK8f.eszJ2B0a(0);
            } else {
                jEszJ2B0a = j10;
            }
            return new Pair(StringsKt.replaceRange((CharSequence) str, Kuh1mAB7.q1ORKN(jEszJ2B0a), Kuh1mAB7.qLLw0g(jEszJ2B0a), (CharSequence) inputNumber).toString(), Integer.valueOf(Kuh1mAB7.q1ORKN(jEszJ2B0a) + inputNumber.length()));
        }
        String strReplace$default2 = StringsKt.replace$default(currentNumpadInput, ",", "", false, 4, (Object) null);
        if (Intrinsics.areEqual(strReplace$default2, "0")) {
            return new Pair(inputNumber, -1);
        }
        if (StringsKt.contains$default((CharSequence) strReplace$default2, (CharSequence) ".", false, 2, (Object) null) && StringsKt.substringAfter$default(strReplace$default2, '.', (String) null, 2, (Object) null).length() >= this.aXYSYCVY) {
            return null;
        }
        if (StringsKt.contains$default((CharSequence) strReplace$default2, (CharSequence) ".", false, 2, (Object) null)) {
            if (StringsKt.substringBefore$default(strReplace$default2, '.', (String) null, 2, (Object) null).length() >= this.eszJ2B0a) {
                return null;
            }
            String str2 = currentNumpadInput + inputNumber;
            Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
            return new Pair(str2, -1);
        }
        if (strReplace$default2.length() >= this.eszJ2B0a) {
            return null;
        }
        String str3 = currentNumpadInput + inputNumber;
        Intrinsics.checkNotNullExpressionValue(str3, "toString(...)");
        return new Pair(str3, -1);
    }
}
