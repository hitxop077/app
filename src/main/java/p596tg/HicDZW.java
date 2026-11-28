package p596tg;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class HicDZW {
    public static final HicDZW eszJ2B0a = new HicDZW();

    public final int aXYSYCVY(String previousDisplay, int i10, String formattedDisplay) {
        Intrinsics.checkNotNullParameter(previousDisplay, "previousDisplay");
        Intrinsics.checkNotNullParameter(formattedDisplay, "formattedDisplay");
        if (formattedDisplay.length() == 0) {
            return 0;
        }
        String strTake = StringsKt.take(previousDisplay, RangesKt.coerceIn(i10, 0, previousDisplay.length()));
        int i11 = 0;
        for (int i12 = 0; i12 < strTake.length(); i12++) {
            if (Character.isDigit(strTake.charAt(i12))) {
                i11++;
            }
        }
        if (i11 <= 0) {
            return 0;
        }
        int i13 = 0;
        for (int i14 = 0; i14 < formattedDisplay.length(); i14++) {
            if (Character.isDigit(formattedDisplay.charAt(i14))) {
                i13++;
            }
        }
        int iCoerceAtMost = RangesKt.coerceAtMost(i11, i13);
        int i15 = 0;
        int i16 = 0;
        for (int i17 = 0; i17 < formattedDisplay.length(); i17++) {
            i15++;
            if (Character.isDigit(formattedDisplay.charAt(i17)) && (i16 = i16 + 1) == iCoerceAtMost) {
                return i15;
            }
        }
        return eszJ2B0a(formattedDisplay);
    }

    public final int eszJ2B0a(String str) {
        int i10 = -1;
        int length = str.length() - 1;
        if (length >= 0) {
            while (true) {
                int i11 = length - 1;
                if (Character.isDigit(str.charAt(length))) {
                    i10 = length;
                    break;
                }
                if (i11 < 0) {
                    break;
                }
                length = i11;
            }
        }
        if (i10 < 0) {
            return 0;
        }
        return i10 + 1;
    }
}
