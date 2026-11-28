package com.paytmbank.walletnew;

import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.listener.PBNetworkCommonApiListener;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class GNtmR extends PBCommonNetworkCallBuilder {
    public final PBCommonNetworkCallBuilder eszJ2B0a(PBNetworkCommonApiListener pBNetworkCommonApiListener) {
        PBCommonNetworkCallBuilder paytmBankCommonApiListener = setPaytmBankCommonApiListener(pBNetworkCommonApiListener);
        Intrinsics.checkNotNullExpressionValue(paytmBankCommonApiListener, "setPaytmBankCommonApiListener(...)");
        return paytmBankCommonApiListener;
    }
}
