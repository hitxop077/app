package net.one97.paytm.nativesdk.app;

import java.util.ArrayList;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public interface VerifyPromoCallbackListener {
    void clearPromoCode(String str, PaytmSDKRequestClient.ApplyAnotherOfferListener applyAnotherOfferListener);

    void onPaymentIntentSelected(String str, ArrayList<PaymentIntent> arrayList, @Deprecated String str2, VerifyPromoResultListener verifyPromoResultListener);

    void onPromoSelected(String str, int i10, String str2, VerifyPromoResultListener verifyPromoResultListener);
}
