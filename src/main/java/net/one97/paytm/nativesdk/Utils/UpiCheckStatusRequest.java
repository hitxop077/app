package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.VolleyRequestQueue;
import net.one97.paytm.nativesdk.network.GenericApiContinuationHandlingCallback;
import net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack;
import net.one97.paytm.nativesdk.paymethods.datasource.GenericApiCall;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.P3PostPaymentApiResponse;
import net.one97.paytm.nativesdk.paymethods.model.P3PostPaymentCheckStatusResponse;
import net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\t\u0010\nJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u001a\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0016J\u0006\u0010\u0017\u001a\u00020\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/UpiCheckStatusRequest;", "", "context", "Landroid/content/Context;", SDKConstants.SEQUENCE_NUMBER, "", "callback", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Callback;", "Lnet/one97/paytm/nativesdk/paymethods/model/UpiCheckStatusResponse;", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Callback;)V", "getContext", "()Landroid/content/Context;", "getSeqNo", "()Ljava/lang/String;", "getCallback", "()Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Callback;", "executeUpiCheckStatusRequest", "", "executeUpiMandateCheckStatusRequest", "executeRequest", "request", "Lcom/android/volley/Request;", "executePostPaymentCheckStatusRequest", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UpiCheckStatusRequest {
    public static final int $stable = 8;
    private final NativeSDKRepository.Callback<UpiCheckStatusResponse> callback;
    private final Context context;
    private final String seqNo;

    public UpiCheckStatusRequest(Context context, String seqNo, NativeSDKRepository.Callback<UpiCheckStatusResponse> callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(seqNo, "seqNo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.context = context;
        this.seqNo = seqNo;
        this.callback = callback;
    }

    public final void executePostPaymentCheckStatusRequest() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map.put("Content-Type", "application/json");
        map.put(SDKConstants.CHANNEL, "paytm");
        NetworkUrlUtils.setSSOTokenHeader("channel-token", map);
        map2.put("requestTimestamp", String.valueOf(System.currentTimeMillis()));
        map2.put(SDKConstants.REQUEST_ID, CryptoIdUtils.generateRequestIdForCheckStatus());
        map2.put("flowType", "UPI_CIRCLE");
        map2.put(SDKConstants.txnId, this.seqNo);
        map2.put("channelCode", "paytm");
        map2.put(SDKConstants.DEVICE_ID, p497q7.Lx1jI.q621agW(this.context, null));
        map2.put("txnAmount", MerchantBL.getMerchantInstance().getAmount());
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getP3PostPaymentCheckStatusUrl());
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, strAddAuthDefaultParams, "", new P3PostPaymentCheckStatusResponse(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.Utils.UpiCheckStatusRequest.executePostPaymentCheckStatusRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                NativeSDKRepository.Callback<UpiCheckStatusResponse> callback = UpiCheckStatusRequest.this.getCallback();
                P3PostPaymentCheckStatusResponse p3PostPaymentCheckStatusResponse = errorInfo instanceof P3PostPaymentCheckStatusResponse ? (P3PostPaymentCheckStatusResponse) errorInfo : null;
                callback.onErrorResponse(error, p3PostPaymentCheckStatusResponse != null ? p3PostPaymentCheckStatusResponse.getAppCheckStatusResponse() : null);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                P3PostPaymentApiResponse apiResponse;
                String status;
                P3PostPaymentCheckStatusResponse p3PostPaymentCheckStatusResponse = response instanceof P3PostPaymentCheckStatusResponse ? (P3PostPaymentCheckStatusResponse) response : null;
                UpiCheckStatusResponse appCheckStatusResponse = p3PostPaymentCheckStatusResponse != null ? p3PostPaymentCheckStatusResponse.getAppCheckStatusResponse() : null;
                if (p3PostPaymentCheckStatusResponse == null || (apiResponse = p3PostPaymentCheckStatusResponse.getApiResponse()) == null || (status = apiResponse.getStatus()) == null || !StringsKt.equals(status, "SUCCESS", true) || appCheckStatusResponse == null) {
                    UpiCheckStatusRequest.this.getCallback().onErrorResponse(null, appCheckStatusResponse);
                } else {
                    UpiCheckStatusRequest.this.getCallback().onResponse(appCheckStatusResponse);
                }
            }
        }, strAddAuthDefaultParams), map, false, SDKUtility.getDefaultTimeout(), 0, CJRCommonNetworkCall.MethodType.GET, map2, 32, null);
    }

    public final void executeRequest(Context context, Request<?> request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        if (NetworkUrlUtils.isNetworkAvailable(context)) {
            VolleyRequestQueue.getInstance(context).addToRequestQueue(request);
        }
    }

    public final void executeUpiCheckStatusRequest() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map.put("Content-Type", "application/json");
        map.put(SDKConstants.CHANNEL, "paytm");
        NetworkUrlUtils.setSSOTokenHeader("channel-token", map);
        map2.put(SDKConstants.UPI_MOBILE_QUERY_PARAM, DeviceInfoUtils.getMobile(this.context));
        map2.put(SDKConstants.DEVICE_ID, p497q7.Lx1jI.q621agW(this.context, null));
        String str = this.seqNo;
        if (str != null) {
            map2.put(SDKConstants.txnId, str);
        }
        map2.put(SDKConstants.REQUEST_ID, CryptoIdUtils.generateRequestIdForCheckStatus());
        map2.put("channelCode", "paytm");
        map2.put("requestTimestamp", String.valueOf(System.currentTimeMillis()));
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getUpiCheckStatusRequestUrl());
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, strAddAuthDefaultParams, "", new UpiCheckStatusResponse(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.Utils.UpiCheckStatusRequest.executeUpiCheckStatusRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                NativeSDKRepository.Callback<UpiCheckStatusResponse> callback = UpiCheckStatusRequest.this.getCallback();
                Intrinsics.checkNotNull(errorInfo, "null cannot be cast to non-null type net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse");
                callback.onErrorResponse(error, (UpiCheckStatusResponse) errorInfo);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                if (response instanceof UpiCheckStatusResponse) {
                    UpiCheckStatusRequest.this.getCallback().onResponse(response);
                }
            }
        }, strAddAuthDefaultParams), map, false, SDKUtility.getDefaultTimeout(), 0, CJRCommonNetworkCall.MethodType.GET, map2, 32, null);
    }

    public final void executeUpiMandateCheckStatusRequest() throws JSONException {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        map.put("Content-Type", "application/json");
        map.put(SDKConstants.CHANNEL, "paytm");
        NetworkUrlUtils.setSSOTokenHeader("channel-token", map);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(SDKConstants.UPI_MOBILE_QUERY_PARAM, DeviceInfoUtils.getMobile(this.context));
        jSONObject.put(SDKConstants.DEVICE_ID, p497q7.Lx1jI.q621agW(this.context, null));
        String str = this.seqNo;
        if (str != null) {
            jSONObject.put(SDKConstants.txnId, str);
        }
        jSONObject.put("channelCode", "paytm");
        map2.put(SDKConstants.REQUEST_ID, CryptoIdUtils.generateRequestIdForCheckStatus());
        map2.put("requestTimestamp", String.valueOf(System.currentTimeMillis()));
        String strAddAuthDefaultParams = NetworkUrlUtils.addAuthDefaultParams(this.context, NativeSdkGtmLoader.getUpiMandateCheckStatusRequestUrl());
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, strAddAuthDefaultParams, jSONObject.toString(), new UpiCheckStatusResponse(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 262143, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.Utils.UpiCheckStatusRequest.executeUpiMandateCheckStatusRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                NativeSDKRepository.Callback<UpiCheckStatusResponse> callback = UpiCheckStatusRequest.this.getCallback();
                Intrinsics.checkNotNull(errorInfo, "null cannot be cast to non-null type net.one97.paytm.nativesdk.paymethods.model.UpiCheckStatusResponse");
                callback.onErrorResponse(error, (UpiCheckStatusResponse) errorInfo);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                if (response instanceof UpiCheckStatusResponse) {
                    UpiCheckStatusRequest.this.getCallback().onResponse(response);
                }
            }
        }, strAddAuthDefaultParams), map, false, SDKUtility.getDefaultTimeout(), 0, null, map2, CJRConstants.REQUEST_CODE_UPI_REGISTRATION, null);
    }

    public final NativeSDKRepository.Callback<UpiCheckStatusResponse> getCallback() {
        return this.callback;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getSeqNo() {
        return this.seqNo;
    }
}
