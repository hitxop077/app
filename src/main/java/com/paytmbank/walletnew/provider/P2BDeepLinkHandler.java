package com.paytmbank.walletnew.provider;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.paytmbank.walletnew.p2b.view.activity.SendMoneyToBankActivity;
import com.paytmbank.walletnew.passbook.PassbookHelper;
import com.paytmbank.walletnew.utilitycommon.P2bListenerProvider;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0007J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0007¨\u0006\r"}, d2 = {"Lcom/paytmbank/walletnew/provider/P2BDeepLinkHandler;", "", "<init>", "()V", "canHandleDeepLink", "", "deepLinkData", "Lnet/one97/paytm/deeplink/DeepLinkData;", "Lcom/paytmbank/walletnew/walletlibalias/WalletDeepLinkData;", "handleDeepLink", "Lcom/paytmbank/walletnew/provider/BankDeepLinkResult;", "context", "Landroid/content/Context;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class P2BDeepLinkHandler {
    public static final P2BDeepLinkHandler INSTANCE = new P2BDeepLinkHandler();

    private P2BDeepLinkHandler() {
    }

    @JvmStatic
    public static final boolean canHandleDeepLink(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        if (StringsKt.equals$default(deepLinkData.getUrlType(), "cash_wallet", false, 2, null)) {
            String mFeatureType = deepLinkData.getMFeatureType();
            if (StringsKt.equals(mFeatureType, "wallet_to_ppb", true) || StringsKt.equals$default(mFeatureType, "send_money_bank", false, 2, null)) {
                return true;
            }
        }
        return false;
    }

    @JvmStatic
    public static final BankDeepLinkResult handleDeepLink(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (deepLinkData == null) {
            return new BankDeepLinkResult.Error("Deeplink data is null");
        }
        if (deepLinkData.getMDeepLinkUri() == null) {
            return new BankDeepLinkResult.Error("Deeplink uri is null");
        }
        P2bListenerProvider.INSTANCE.getInstance();
        Uri mDeepLinkUri = deepLinkData.getMDeepLinkUri();
        String queryParameter = mDeepLinkUri != null ? mDeepLinkUri.getQueryParameter("amount") : null;
        Uri mDeepLinkUri2 = deepLinkData.getMDeepLinkUri();
        String queryParameter2 = mDeepLinkUri2 != null ? mDeepLinkUri2.getQueryParameter("source") : null;
        Intent intent = new Intent(context, (Class<?>) SendMoneyToBankActivity.class);
        intent.putExtra("uam_add_money", true);
        if (queryParameter2 != null) {
            intent.putExtra("key_source", queryParameter2);
        }
        if (queryParameter != null) {
            intent.putExtra("amount", queryParameter);
        }
        PassbookHelper.getInstance();
        context.startActivity(intent);
        return BankDeepLinkResult.Success.INSTANCE;
    }
}
