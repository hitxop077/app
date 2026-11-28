package net.one97.paytm.addmoney.bankmoneytransfer;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.paytmbank.bankCommon.data.bankscope.BankTokenManager;
import com.paytmbank.bankmt.moneytransfer.BankMtNavigator;
import com.paytmbank.networkmodule.PBCommonNetworkCall;
import com.paytmbank.payments.h5.bridge.BankTokenRefreshListener;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.Uax1Qkb;
import net.one97.paytm.auth.OAuthDataProviderImpl;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.deeplink.JmXmcSi;
import net.one97.paytm.deeplink.QChIE25g;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX INFO: renamed from: net.one97.paytm.addmoney.bankmoneytransfer.MY3jR$MY3jR, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class C1583MY3jR implements BankTokenRefreshListener {
        public final /* synthetic */ Context aXYSYCVY;
        public final /* synthetic */ DeepLinkData eszJ2B0a;

        public C1583MY3jR(DeepLinkData deepLinkData, Context context) {
            this.eszJ2B0a = deepLinkData;
            this.aXYSYCVY = context;
        }

        @Override // com.paytmbank.payments.h5.bridge.BankTokenRefreshListener
        public void onError(String errorMessage, boolean z10) {
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        }

        @Override // com.paytmbank.payments.h5.bridge.BankTokenRefreshListener
        public void onSuccess() {
            DeepLinkData deepLinkData = this.eszJ2B0a;
            if (deepLinkData != null) {
                BankMtNavigator.INSTANCE.startMTFromDeeplink(this.aXYSYCVY, deepLinkData);
            }
        }
    }

    public final JmXmcSi aXYSYCVY(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Uax1Qkb.eszJ2B0a.zDWsfFRp(context)) {
            Intent intent = new Intent();
            QChIE25g.eszJ2B0a.qLLw0g(intent, context, null);
            context.startActivity(intent);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        OAuthDataProviderImpl.INSTANCE.eszJ2B0a();
        BankMTCommunicator.INSTANCE.eszJ2B0a();
        BankTokenManager bankTokenManager = BankTokenManager.INSTANCE;
        PBCommonNetworkCall.VerticalId verticalId = PBCommonNetworkCall.VerticalId.PB_MONEY_TRANSFER;
        String token = bankTokenManager.getToken(verticalId);
        if (token == null || token.length() == 0) {
            bankTokenManager.initiateBankPasscode((Activity) context, verticalId, "", "", "", new C1583MY3jR(deepLinkData, context), false, false);
            return JmXmcSi.AAnYcst.eszJ2B0a;
        }
        if (deepLinkData == null) {
            return new JmXmcSi.MY3jR("deepLinkData is null");
        }
        BankMtNavigator.INSTANCE.startMTFromDeeplink(context, deepLinkData);
        return JmXmcSi.AAnYcst.eszJ2B0a;
    }

    public final boolean eszJ2B0a(DeepLinkData deepLinkData, Context context) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        Intrinsics.checkNotNullParameter(context, "context");
        return StringsKt.equals$default(deepLinkData.getUrlType(), "bank-moneytransfer", false, 2, null) || StringsKt.equals$default(deepLinkData.getUrlType(), "pb_moneytransfer", false, 2, null);
    }
}
