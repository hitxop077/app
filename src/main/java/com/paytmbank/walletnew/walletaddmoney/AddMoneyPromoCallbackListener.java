package com.paytmbank.walletnew.walletaddmoney;

import java.util.ArrayList;
import kotlin.Metadata;
import net.one97.paytm.nativesdk.app.PaytmSDKRequestClient;
import net.one97.paytm.nativesdk.app.VerifyPromoResultListener;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.emiSubvention.EMIConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bg\u0018\u00002\u00020\u0001J.\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH&JB\u0010\u000b\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u001a\u0010\f\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\nH&J\u001c\u0010\u0011\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u0017"}, d2 = {"Lcom/paytmbank/walletnew/walletaddmoney/AddMoneyPromoCallbackListener;", "", "onPromoSelected", "", "promoCode", "", "manualPromoCode", "", "paymentFilters", "listener", "Lnet/one97/paytm/nativesdk/app/VerifyPromoResultListener;", "onPaymentIntentSelected", EMIConstants.PAYMENT_INTENT, "Ljava/util/ArrayList;", "Lnet/one97/paytm/nativesdk/common/model/PaymentIntent;", "Lkotlin/collections/ArrayList;", "enableUpiPsp", "clearPromoCode", "callbackListener", "Lnet/one97/paytm/nativesdk/app/PaytmSDKRequestClient$ApplyAnotherOfferListener;", "onPromoSearchActivityDestroy", "p0", "", "addmoney_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface AddMoneyPromoCallbackListener {
    void clearPromoCode(String promoCode, PaytmSDKRequestClient.ApplyAnotherOfferListener callbackListener);

    void onPaymentIntentSelected(String promoCode, ArrayList<PaymentIntent> paymentIntent, String enableUpiPsp, VerifyPromoResultListener listener);

    void onPromoSearchActivityDestroy(boolean p10);

    void onPromoSelected(String promoCode, int manualPromoCode, String paymentFilters, VerifyPromoResultListener listener);
}
