package p564sf;

import androidx.compose.ui.text.Kuh1mAB7;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Triple;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class AAnYcst {
    public final double aXYSYCVY(List list) {
        if (list.isEmpty()) {
            throw new NoSuchElementException("List is empty.");
        }
        return ((Number) list.remove(list.size() - 1)).doubleValue();
    }

    public final Triple eszJ2B0a(boolean z10, String currentNumpadInput, String displayAmount, long j10, List numpadCalculations) {
        int iQ1ORKN;
        String string;
        Character orNull;
        Intrinsics.checkNotNullParameter(currentNumpadInput, "currentNumpadInput");
        Intrinsics.checkNotNullParameter(displayAmount, "displayAmount");
        Intrinsics.checkNotNullParameter(numpadCalculations, "numpadCalculations");
        if (z10) {
            if (currentNumpadInput.length() > 0 && !Intrinsics.areEqual(currentNumpadInput, "0")) {
                String strDropLast = StringsKt.dropLast(currentNumpadInput, 1);
                return new Triple(strDropLast.length() != 0 ? strDropLast : "0", -1, Boolean.FALSE);
            }
            if (numpadCalculations.isEmpty()) {
                return null;
            }
            String strValueOf = String.valueOf(aXYSYCVY(numpadCalculations));
            if (StringsKt.endsWith$default(strValueOf, ".0", false, 2, (Object) null)) {
                strValueOf = StringsKt.dropLast(strValueOf, 2);
            }
            return numpadCalculations.isEmpty() ? new Triple(strValueOf, Integer.valueOf(strValueOf.length()), Boolean.TRUE) : new Triple(strValueOf, -1, Boolean.FALSE);
        }
        if ((Kuh1mAB7.oZ7qYn(j10) && Kuh1mAB7.uYRSwDm(j10) == 0) || Intrinsics.areEqual(displayAmount, "0")) {
            return null;
        }
        if (!Kuh1mAB7.oZ7qYn(j10)) {
            iQ1ORKN = Kuh1mAB7.q1ORKN(j10);
            string = StringsKt.replaceRange((CharSequence) displayAmount, Kuh1mAB7.q1ORKN(j10), Kuh1mAB7.qLLw0g(j10), (CharSequence) "").toString();
        } else if (Kuh1mAB7.uYRSwDm(j10) <= 0 || (orNull = StringsKt.getOrNull(displayAmount, Kuh1mAB7.uYRSwDm(j10) - 1)) == null || orNull.charValue() != ',') {
            iQ1ORKN = Kuh1mAB7.uYRSwDm(j10) - 1;
            string = StringsKt.removeRange((CharSequence) displayAmount, iQ1ORKN, Kuh1mAB7.uYRSwDm(j10)).toString();
        } else {
            iQ1ORKN = Kuh1mAB7.uYRSwDm(j10) - 2;
            string = StringsKt.removeRange((CharSequence) displayAmount, iQ1ORKN, Kuh1mAB7.uYRSwDm(j10)).toString();
        }
        return new Triple(string.length() != 0 ? string : "0", Integer.valueOf(iQ1ORKN), Boolean.FALSE);
    }
}
