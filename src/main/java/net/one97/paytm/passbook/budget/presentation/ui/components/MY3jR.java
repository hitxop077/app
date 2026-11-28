package net.one97.paytm.passbook.budget.presentation.ui.components;

import androidx.compose.ui.text.input.B7egvu;
import androidx.compose.ui.text.input.ZnYtB8l;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class MY3jR implements B7egvu {

    /* JADX INFO: renamed from: net.one97.paytm.passbook.budget.presentation.ui.components.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1725MY3jR implements androidx.compose.ui.text.input.AfGFIA {
        public final /* synthetic */ String aXYSYCVY;
        public final /* synthetic */ String eLbhX59K;

        public C1725MY3jR(String str, String str2) {
            this.aXYSYCVY = str;
            this.eLbhX59K = str2;
        }

        @Override // androidx.compose.ui.text.input.AfGFIA
        public int aXYSYCVY(int i10) {
            String strOsx7Pl0E;
            int iCoerceIn = RangesKt.coerceIn(i10, 0, this.aXYSYCVY.length());
            if (iCoerceIn == 0) {
                return 0;
            }
            String strSubstring = this.aXYSYCVY.substring(0, iCoerceIn);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Double doubleOrNull = StringsKt.toDoubleOrNull(strSubstring);
            if (doubleOrNull != null && (strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(doubleOrNull.doubleValue())) != null) {
                strSubstring = strOsx7Pl0E;
            }
            return RangesKt.coerceIn(strSubstring.length(), 0, this.eLbhX59K.length());
        }

        @Override // androidx.compose.ui.text.input.AfGFIA
        public int eszJ2B0a(int i10) {
            int iCoerceIn = RangesKt.coerceIn(i10, 0, this.eLbhX59K.length());
            if (iCoerceIn == 0) {
                return 0;
            }
            String strTake = StringsKt.take(this.eLbhX59K, iCoerceIn);
            int i11 = 0;
            for (int i12 = 0; i12 < strTake.length(); i12++) {
                char cCharAt = strTake.charAt(i12);
                if (Character.isDigit(cCharAt) || cCharAt == '.') {
                    i11++;
                }
            }
            return RangesKt.coerceIn(i11, 0, this.aXYSYCVY.length());
        }
    }

    @Override // androidx.compose.ui.text.input.B7egvu
    public ZnYtB8l eszJ2B0a(androidx.compose.ui.text.LNd998w text) {
        String strOsx7Pl0E;
        Intrinsics.checkNotNullParameter(text, "text");
        String strQLLw0g = text.qLLw0g();
        if (strQLLw0g.length() == 0) {
            return new ZnYtB8l(text, androidx.compose.ui.text.input.AfGFIA.eszJ2B0a.eszJ2B0a());
        }
        Double doubleOrNull = StringsKt.toDoubleOrNull(strQLLw0g);
        String str = (doubleOrNull == null || (strOsx7Pl0E = net.one97.paytm.passbook.utility.NUIvmoc.osx7Pl0E(doubleOrNull.doubleValue())) == null) ? strQLLw0g : strOsx7Pl0E;
        return Intrinsics.areEqual(str, strQLLw0g) ? new ZnYtB8l(new androidx.compose.ui.text.LNd998w(str, null, null, 6, null), androidx.compose.ui.text.input.AfGFIA.eszJ2B0a.eszJ2B0a()) : new ZnYtB8l(new androidx.compose.ui.text.LNd998w(str, null, null, 6, null), new C1725MY3jR(strQLLw0g, str));
    }
}
