package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import com.android.volley.VolleyError;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.crypto.KeyUtils;
import net.one97.paytm.nativesdk.network.GenericApiContinuationHandlingCallback;
import net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack;
import net.one97.paytm.nativesdk.paymethods.datasource.GenericApiCall;
import net.one97.paytm.nativesdk.paymethods.model.publickey.Body;
import net.one97.paytm.nativesdk.paymethods.model.publickey.PublicKeyResponse;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/PublicKeyRequest;", "", "<init>", "()V", "executePTCRequest", "", "context", "Landroid/content/Context;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PublicKeyRequest {
    public static final int $stable = 0;

    public final void executePTCRequest(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (KeyUtils.INSTANCE.isTTLExpired()) {
            HashMap map = new HashMap();
            HashMap map2 = new HashMap();
            map.put("Content-Type", "application/json");
            NetworkUrlUtils.setLangCodeHeader(map);
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            if (DirectPaymentBL.getInstance().isPennyDropFlow() || DirectPaymentBL.getInstance().getRequestClient() != null) {
                jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.SSO);
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getSsoToken());
            } else {
                jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.TXN_TOKEN);
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getToken());
            }
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("mid", MerchantBL.getMerchantInstance().getMid());
            jSONObject.put(ScanNPayPaymentsConstants.HEAD, jSONObject2);
            jSONObject.put(ScanNPayPaymentsConstants.BODY, jSONObject3);
            String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(context, NativeSdkGtmLoader.getPublicKeyUrl(MerchantBL.getMerchantInstance().getMid()));
            GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, strAddAuthDefaultParams, jSONObject.toString(), new PublicKeyResponse(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.Utils.PublicKeyRequest.executePTCRequest.1
                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onResponse(IJRPaytmDataModel response) {
                    Body body;
                    if (!(response instanceof PublicKeyResponse) || (body = ((PublicKeyResponse) response).getBody()) == null || body.getKey().length() <= 0 || body.getKeyId().length() <= 0) {
                        return;
                    }
                    KeyUtils keyUtils = KeyUtils.INSTANCE;
                    keyUtils.saveTTLForPublicKey();
                    keyUtils.savePublicKey(body.getKey());
                    keyUtils.savePublicKeyId(body.getKeyId());
                }

                @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
                public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                }
            }, strAddAuthDefaultParams), map, false, SDKUtility.getDefaultTimeout(), 1, null, map2, CJRConstants.REQUEST_CODE_UPI_REGISTRATION, null);
        }
    }
}
