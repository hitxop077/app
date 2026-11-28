package com.paytmbank.walletnew;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.CJRCommonNetworkCallBuilder;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.networkmodule.PBCommonNetworkCallBuilder;
import com.paytmbank.walletnew.utilitycommon.AddMoneyListenerProvider;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class XpQK7 {
    public static final MY3jR eszJ2B0a = new MY3jR(null);

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final GNtmR aXYSYCVY() {
            PBCommonNetworkCallBuilder screenName = new GNtmR().setContext(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext()).setType(PBCommonNetworkCall.MethodType.POST).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-AddMoney");
            Intrinsics.checkNotNull(screenName, "null cannot be cast to non-null type com.paytmbank.walletnew.walletwrapper.BaseCJRCommonNetworkCallBuilder");
            return (GNtmR) screenName;
        }

        public final CJRCommonNetworkCallBuilder eLbhX59K() {
            CJRCommonNetworkCallBuilder screenName = new CJRCommonNetworkCallBuilder().setContext(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext()).setType(CJRCommonNetworkCall.MethodType.POST).setVerticalId(CJRCommonNetworkCall.VerticalId.WALLET).setUserFacing(CJRCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-AddMoney");
            Intrinsics.checkNotNull(screenName, "null cannot be cast to non-null type com.paytm.network.CJRCommonNetworkCallBuilder");
            return screenName;
        }

        public final GNtmR eszJ2B0a() {
            PBCommonNetworkCallBuilder screenName = new GNtmR().setContext(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext()).setType(PBCommonNetworkCall.MethodType.GET).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-AddMoney");
            Intrinsics.checkNotNull(screenName, "null cannot be cast to non-null type com.paytmbank.walletnew.walletwrapper.BaseCJRCommonNetworkCallBuilder");
            return (GNtmR) screenName;
        }

        public final GNtmR zDWsfFRp() {
            PBCommonNetworkCallBuilder screenName = new GNtmR().setContext(AddMoneyListenerProvider.INSTANCE.getAddMoneyListener().getApplicationContext()).setType(PBCommonNetworkCall.MethodType.PUT).setVerticalId(PBCommonNetworkCall.VerticalId.PB_WALLET).setUserFacing(PBCommonNetworkCall.UserFacing.SILENT).setScreenName("BankWallet-AddMoney");
            Intrinsics.checkNotNull(screenName, "null cannot be cast to non-null type com.paytmbank.walletnew.walletwrapper.BaseCJRCommonNetworkCallBuilder");
            return (GNtmR) screenName;
        }

        public MY3jR() {
        }
    }

    public static final GNtmR eszJ2B0a() {
        return eszJ2B0a.aXYSYCVY();
    }
}
