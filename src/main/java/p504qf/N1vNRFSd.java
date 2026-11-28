package p504qf;

import Je.JQAVH;
import com.paytm.network.CJRCommonNetworkCall;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.XR9Xco;
import net.one97.paytm.moneytransfer.base.helper.SvaBAkIt;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p138ef.GU39Hcg;
import p199gf.Bv3FS;
import p625uf.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class N1vNRFSd {
    public final JQAVH eszJ2B0a;

    public N1vNRFSd(JQAVH resourceProvider) {
        Intrinsics.checkNotNullParameter(resourceProvider, "resourceProvider");
        this.eszJ2B0a = resourceProvider;
    }

    public final boolean aXYSYCVY(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Double doubleOrNull = StringsKt.toDoubleOrNull(amount);
        return doubleOrNull != null && Intrinsics.areEqual(doubleOrNull, 1.0d);
    }

    public final boolean eLbhX59K(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        Double doubleOrNull = StringsKt.toDoubleOrNull(amount);
        return doubleOrNull != null && doubleOrNull.doubleValue() > 0.0d;
    }

    public final String eszJ2B0a(String str, boolean z10) {
        if (str != null && !StringsKt.isBlank(str) && eLbhX59K(str) && z10) {
            try {
                return aXYSYCVY(str) ? this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_amount_in_words_placeholder_singular, LNd998w.aXYSYCVY(str)) : this.eszJ2B0a.eszJ2B0a(XR9Xco.mt_amount_in_words_placeholder, LNd998w.aXYSYCVY(str));
            } catch (Exception e10) {
                Bv3FS bv3FSEszJ2B0a = GU39Hcg.qLLw0g.eszJ2B0a().aXYSYCVY(e10.getMessage() + "  :  " + str).zPJpxWz(ScanNPayPaymentsConstants.ADD_BEN_SUCCESS_EAS).oZ7qYn("AmountInWords").qLLw0g(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value).eszJ2B0a();
                SvaBAkIt.MY3jR mY3jR = SvaBAkIt.aXYSYCVY;
                mY3jR.eLbhX59K().rjljd6i(mY3jR.eLbhX59K().getApplicationContext(), bv3FSEszJ2B0a);
            }
        }
        return null;
    }
}
