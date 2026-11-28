package com.paytmbank.walletnew.provider;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bJ&\u0010\u0004\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bJ\u0012\u0010\f\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bJ\u001e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bJ\u001c\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u000f\u001a\u00020\u00102\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0002¨\u0006\u0013"}, d2 = {"Lcom/paytmbank/walletnew/provider/WalletPassbookDeeplinkHandler;", "", "<init>", "()V", "canHandle", "", "deepLinkData", "Lnet/one97/paytm/deeplink/DeepLinkData;", "Lcom/paytmbank/walletnew/walletlibalias/WalletDeepLinkData;", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, "", "featureType", "isLoginRequired", "handleDeepLink", "Lcom/paytmbank/walletnew/provider/BankDeepLinkResult;", "context", "Landroid/content/Context;", "launchInitActivity", "", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletPassbookDeeplinkHandler {
    public static final WalletPassbookDeeplinkHandler INSTANCE = new WalletPassbookDeeplinkHandler();

    private WalletPassbookDeeplinkHandler() {
    }

    private final void launchInitActivity(Context context, DeepLinkData deepLinkData) {
        Intent intent = new Intent(context, (Class<?>) WalletPassbookInitActivity.class);
        intent.putExtra("EXTRA_DEEP_LINK_DATA", deepLinkData);
        intent.addFlags(268435456);
        context.startActivity(intent);
    }

    public final boolean canHandle(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return canHandle(deepLinkData.getUrlType(), deepLinkData.getMFeatureType(), deepLinkData);
    }

    public final BankDeepLinkResult handleDeepLink(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (deepLinkData == null || deepLinkData.getMDeepLinkUri() == null) {
            return new BankDeepLinkResult.Error("deeplink data is null or deeplink uri is null");
        }
        launchInitActivity(context, deepLinkData);
        return BankDeepLinkResult.Success.INSTANCE;
    }

    public final boolean isLoginRequired(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (StringsKt.equals(AddMoneyDeepLinkConstant.FEATURE_TYPE_RESET, deepLinkData.getMFeatureType(), true)) {
            return false;
        }
        return canHandle(deepLinkData);
    }

    public final boolean canHandle(String urlType, String featureType, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (StringsKt.equals("redeem_gv", urlType, true)) {
            return true;
        }
        if (StringsKt.equals("transaction_detail", urlType, true) && deepLinkData.getMDeepLinkUri() != null) {
            Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
            return StringsKt.equals("wallet", mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter("system") : null, true);
        }
        if (StringsKt.equals("passbook", urlType, true)) {
            return StringsKt.equals(featureType, AddMoneyDeepLinkConstant.FEATURE_TYPE_STATEMENT, true) || StringsKt.equals(featureType, AddMoneyDeepLinkConstant.FEATURE_TYPE_SPEND_ANALYTICS, true);
        }
        if (StringsKt.equals("cash_wallet", urlType, true)) {
            if (StringsKt.equals("cash_ledger", featureType, true) && deepLinkData.getMDeepLinkUri() != null) {
                Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
                String queryParameter = mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter("tab") : null;
                if (!TextUtils.isEmpty(queryParameter) && (StringsKt.equals(queryParameter, AddMoneyDeepLinkConstant.QUERY_PREPAID_WALLET, true) || StringsKt.equals(queryParameter, "gift_voucher", true) || StringsKt.equals(queryParameter, "fastag", true) || StringsKt.equals(queryParameter, "manage_fastag", true) || StringsKt.equals(queryParameter, AddMoneyDeepLinkConstant.QUERY_SUB_WALLET, true) || StringsKt.equals(queryParameter, "slfd_from_passbook", true))) {
                    return true;
                }
            }
            return false;
        }
        if (!StringsKt.equals("cash_wallet", urlType, true) || featureType == null) {
            return false;
        }
        return StringsKt.equals(featureType, "cash_ledger", true) || StringsKt.equals(featureType, "myorder", true) || StringsKt.equals(featureType, "send_money_bank", true) || StringsKt.equals(featureType, "wallet_to_ppb", true) || StringsKt.equals(featureType, AddMoneyDeepLinkConstant.FEATURE_TYPE_ACTIVE_WALLET, true) || StringsKt.equals(featureType, "passbook", true);
    }
}
