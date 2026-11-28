package com.paytmbank.upgradeKyc.helper;

import S8.RNKsLmd;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class MY3jR {
    public static final C1281MY3jR eszJ2B0a = new C1281MY3jR(null);

    /* JADX INFO: renamed from: com.paytmbank.upgradeKyc.helper.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1281MY3jR {
        public /* synthetic */ C1281MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final RNKsLmd eszJ2B0a() {
            CJRCommonNetworkCallBuilder verticalId = new RNKsLmd().setContext(UpgradeKycHelper.INSTANCE.getUpgradeKycListener().getApplicationContext()).setVerticalId(CJRCommonNetworkCall.VerticalId.KYC);
            Intrinsics.checkNotNull(verticalId, "null cannot be cast to non-null type com.paytmbank.upgradeKyc.kycwrapper.KYCCJRCommonNetworkCallBuilder");
            return (RNKsLmd) verticalId;
        }

        public C1281MY3jR() {
        }
    }
}
