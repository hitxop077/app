package com.paytmbank.walletnew.provider;

import android.content.Context;
import android.content.Intent;
import com.paytmbank.walletnew.paymentslimit.activity.AJRPaymentLimitHomePageNew;
import com.paytmbank.walletnew.paymentslimit.helper.PaymentsLimitHelper;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.deeplink.DeepLinkData;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u00020\u00052\n\u0010\u0006\u001a\u00060\u0007j\u0002`\bH\u0007J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u000e\u0010\u0006\u001a\n\u0018\u00010\u0007j\u0004\u0018\u0001`\bH\u0007¨\u0006\r"}, d2 = {"Lcom/paytmbank/walletnew/provider/WalletLimitDeepLinkHandler;", "", "<init>", "()V", "canHandleDeepLink", "", "deepLinkData", "Lnet/one97/paytm/deeplink/DeepLinkData;", "Lcom/paytmbank/walletnew/walletlibalias/WalletDeepLinkData;", "handleDeepLink", "Lcom/paytmbank/walletnew/provider/BankDeepLinkResult;", "context", "Landroid/content/Context;", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletLimitDeepLinkHandler {
    public static final WalletLimitDeepLinkHandler INSTANCE = new WalletLimitDeepLinkHandler();

    private WalletLimitDeepLinkHandler() {
    }

    @JvmStatic
    public static final boolean canHandleDeepLink(DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(deepLinkData, "deepLinkData");
        return StringsKt.equals$default(deepLinkData.getUrlType(), AddMoneyDeepLinkConstant.PAYMENT_LIMIT, false, 2, null);
    }

    @JvmStatic
    public static final BankDeepLinkResult handleDeepLink(Context context, DeepLinkData deepLinkData) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (deepLinkData == null) {
            return new BankDeepLinkResult.Error("Deeplink data is null");
        }
        PaymentsLimitHelper.getInstance();
        context.startActivity(new Intent(context, (Class<?>) AJRPaymentLimitHomePageNew.class));
        return BankDeepLinkResult.Success.INSTANCE;
    }
}
