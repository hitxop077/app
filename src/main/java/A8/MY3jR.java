package A8;

import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class MY3jR {
    public static final PBCommonNetworkCallBuilder eszJ2B0a(PBCommonNetworkCallBuilder pBCommonNetworkCallBuilder, PBNetworkCommonApiListener listener) {
        Intrinsics.checkNotNullParameter(pBCommonNetworkCallBuilder, "<this>");
        Intrinsics.checkNotNullParameter(listener, "listener");
        PBCommonNetworkCallBuilder paytmBankCommonApiListener = pBCommonNetworkCallBuilder.setPaytmBankCommonApiListener(listener);
        Intrinsics.checkNotNullExpressionValue(paytmBankCommonApiListener, "setPaytmBankCommonApiListener(...)");
        return paytmBankCommonApiListener;
    }
}
