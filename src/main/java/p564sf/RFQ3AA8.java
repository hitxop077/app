package p564sf;

import androidx.compose.ui.text.Kuh1mAB7;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class RFQ3AA8 {
    public final Pair eszJ2B0a(boolean z10, String currentNumpadInput, String displayAmount, long j10) {
        Intrinsics.checkNotNullParameter(currentNumpadInput, "currentNumpadInput");
        Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
        if (z10) {
            if (!StringsKt.contains$default((CharSequence) currentNumpadInput, (CharSequence) ".", false, 2, (Object) null) && currentNumpadInput.length() != 0 && !Intrinsics.areEqual(currentNumpadInput, "0")) {
                String str = currentNumpadInput + ".";
                Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
                return new Pair(str, -1);
            }
        } else if (!StringsKt.contains$default((CharSequence) displayAmount, (CharSequence) ".", false, 2, (Object) null) && !Intrinsics.areEqual(displayAmount, "0")) {
            return new Pair(StringsKt.replaceRange((CharSequence) displayAmount, Kuh1mAB7.q1ORKN(j10), Kuh1mAB7.qLLw0g(j10), (CharSequence) ".").toString(), Integer.valueOf(Kuh1mAB7.q1ORKN(j10) + 1));
        }
        return null;
    }
}
