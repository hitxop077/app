package net.one97.paytm.nativesdk.app;

import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public interface VerifyPromoResultListener {
    void onNonPromoError(String str);

    void onVerifyPromoError(String str);

    void onVerifyPromoNetworkError(PaytmSDKRequestClient.ApiResponseError apiResponseError);

    void onVerifyPromoSuccess(CJPayMethodResponse cJPayMethodResponse, boolean z10, PaytmSDKRequestClient.VerifyResponseData verifyResponseData);
}
