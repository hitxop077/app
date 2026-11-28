package net.one97.paytm.nativesdk.Utils;

import android.content.Context;
import com.android.volley.Request;
import com.android.volley.VolleyError;
import com.google.gson.Gson;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.NetworkHandler.VolleyRequestQueue;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.instruments.upicollect.models.ExtendInfo;
import net.one97.paytm.nativesdk.network.GenericApiContinuationHandlingCallback;
import net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack;
import net.one97.paytm.nativesdk.paymethods.datasource.GenericApiCall;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.Body;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo;
import net.one97.paytm.nativesdk.paymethods.model.processtransaction.ResultInfo;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0015\u001a\u00020\u0016J\u0018\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002J\u0012\u0010\u001a\u001a\u00020\u00052\b\u0010\u001b\u001a\u0004\u0018\u00010\u0005H\u0002J\u001a\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0002\u001a\u00020\u00032\n\u0010\u001d\u001a\u0006\u0012\u0002\b\u00030\u001eR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006 "}, d2 = {"Lnet/one97/paytm/nativesdk/Utils/ProcessTransactionRequest;", "", "context", "Landroid/content/Context;", "requestBodyJson", "", "callback", "Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Callback;", "Lnet/one97/paytm/nativesdk/paymethods/model/processtransaction/ProcessTransactionInfo;", "addSimSubscriptionID", "", "<init>", "(Landroid/content/Context;Ljava/lang/String;Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Callback;Z)V", "getContext", "()Landroid/content/Context;", "getRequestBodyJson", "()Ljava/lang/String;", "getCallback", "()Lnet/one97/paytm/nativesdk/paymethods/datasource/NativeSDKRepository$Callback;", "getAddSimSubscriptionID", "()Z", "executePTCRequest", "", "logPTCEvent", "url", "requestBody", "getRequestBody", "token", "executeRequest", "request", "Lcom/android/volley/Request;", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProcessTransactionRequest {
    private static final String TAG = "ProcessTransactionRequest";
    private final boolean addSimSubscriptionID;
    private final NativeSDKRepository.Callback<ProcessTransactionInfo> callback;
    private final Context context;
    private final String requestBodyJson;
    public static final int $stable = 8;

    public ProcessTransactionRequest(Context context, String str, NativeSDKRepository.Callback<ProcessTransactionInfo> callback, boolean z10) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.context = context;
        this.requestBodyJson = str;
        this.callback = callback;
        this.addSimSubscriptionID = z10;
    }

    private final String getRequestBody(String token) {
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject(this.requestBodyJson);
        ExtendInfo extendInfo = new ExtendInfo();
        if (MerchantBL.getMerchantInstance().isFromAllInOneSDK()) {
            extendInfo.setSdkType(SDKConstants.AIO_SDK_PG);
        }
        try {
            if (jSONObject3.has(SDKConstants.KEY_PAYER_CMID)) {
                extendInfo.setPayerCmid(jSONObject3.getString(SDKConstants.KEY_PAYER_CMID));
                jSONObject3.remove(SDKConstants.KEY_PAYER_CMID);
            }
            extendInfo.setUseInvestmentAsFundingSource(Boolean.valueOf(MerchantBL.getMerchantInstance().isUseFDasPaymode()));
            jSONObject3.put(SDKConstants.EXTEND_INF0, new JSONObject(new Gson().toJson(extendInfo)));
            if (DirectPaymentBL.getInstance().isHashGeneratedForPostpaidTransaction()) {
                jSONObject2.put("requestTimestamp", DirectPaymentBL.getInstance().getTimeStampAtHashGeneration());
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(jCurrentTimeMillis);
                jSONObject2.put("requestTimestamp", sb2.toString());
            }
            if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
                jSONObject2.put(SDKConstants.TOKEN_TYPE, SDKConstants.SSO);
                jSONObject2.put("token", MerchantBL.getMerchantInstance().getSsoToken());
            } else {
                jSONObject2.put("txnToken", token);
            }
            jSONObject2.put(SDKConstants.VERSION, "1.0");
            jSONObject2.put("channelId", "WAP");
            jSONObject3.put("orderId", MerchantBL.getMerchantInstance().getOrderId());
            if (SDKUtility.isOnusAndPcfEnabledAndAddMoneyEnabled()) {
                jSONObject3.put(SDKConstants.IS_ONUS_ADD_MONEY_PCF_DISABLED, true);
            }
            HashMap<String, Object> extraParamsPTC = DirectPaymentBL.getInstance().getExtraParamsPTC();
            if (extraParamsPTC != null && !extraParamsPTC.isEmpty()) {
                for (Map.Entry<String, Object> entry : extraParamsPTC.entrySet()) {
                    jSONObject3.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put(SDKConstants.HEAD, jSONObject2);
            jSONObject.put(SDKConstants.BODY, jSONObject3);
        } catch (JSONException e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        String string = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final void logPTCEvent(String url, String requestBody) {
        JSONObject jSONObject = new JSONObject(requestBody);
        jSONObject.getJSONObject(ScanNPayPaymentsConstants.BODY).remove("cardInfo");
        jSONObject.getJSONObject(ScanNPayPaymentsConstants.BODY).remove("oneClickInfo");
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(url, String.valueOf(System.currentTimeMillis()), 1, jSONObject.toString(), SDKConstants.EventType.ApiLog);
        LogUtility.d("-PTC-Request", jSONObject.toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v3, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v4, types: [T, java.lang.String] */
    public final void executePTCRequest() {
        ?? processTranscationUrl;
        String mid = MerchantBL.getMerchantInstance().getMid();
        String token = MerchantBL.getMerchantInstance().getToken();
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        if (this.addSimSubscriptionID) {
            map2.put(SDKConstants.SIM_SUBSCRIPTION_ID, DeviceInfoUtils.getSimRegisterInfo(this.context));
        }
        if (DirectPaymentBL.getInstance().isPluginTransaction()) {
            map2.put(SDKConstants.KEY_SDK_NAME, DirectPaymentBL.getInstance().getSdkName());
            map2.put("sdkVersion", DirectPaymentBL.getInstance().getSdkVersion());
        }
        map.put("Content-Type", "application/json");
        if (this.addSimSubscriptionID) {
            map2.put(SDKConstants.SIM_SUBSCRIPTION_ID, DeviceInfoUtils.getSimRegisterInfo(this.context));
        }
        NetworkUrlUtils.setLangCodeHeader(map);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
            processTranscationUrl = NativeSdkGtmLoader.getProcessTransactionUrl(mid);
        } else {
            String orderId = MerchantBL.getMerchantInstance().getOrderId();
            Intrinsics.checkNotNullExpressionValue(orderId, "getOrderId(...)");
            processTranscationUrl = NativeSdkGtmLoader.getProcessTranscationUrl(mid, orderId);
        }
        objectRef.element = processTranscationUrl;
        objectRef.element = NetworkUrlUtils.addAuthDefaultParams(this.context, processTranscationUrl);
        String requestBody = getRequestBody(token);
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, (String) objectRef.element, requestBody, new ProcessTransactionInfo(null, null, 3, null), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.Utils.ProcessTransactionRequest.executePTCRequest.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
                NativeSDKRepository.Callback<ProcessTransactionInfo> callback = this.getCallback();
                Intrinsics.checkNotNull(errorInfo, "null cannot be cast to non-null type net.one97.paytm.nativesdk.paymethods.model.processtransaction.ProcessTransactionInfo");
                callback.onErrorResponse(error, (ProcessTransactionInfo) errorInfo);
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
                ResultInfo resultInfo;
                ResultInfo resultInfo2;
                if (response instanceof ProcessTransactionInfo) {
                    ProcessTransactionInfo processTransactionInfo = (ProcessTransactionInfo) response;
                    Body body = processTransactionInfo.getBody();
                    if ((body != null ? body.getResultInfo() : null) == null) {
                        AnalyticsEventUtils.sendApiErrorGAEvent(null, response, objectRef.element);
                        this.getCallback().onErrorResponse(null, response);
                        return;
                    }
                    Body body2 = processTransactionInfo.getBody();
                    if (!Intrinsics.areEqual((body2 == null || (resultInfo2 = body2.getResultInfo()) == null) ? null : resultInfo2.getResultCode(), "0000")) {
                        Body body3 = processTransactionInfo.getBody();
                        if (!Intrinsics.areEqual((body3 == null || (resultInfo = body3.getResultInfo()) == null) ? null : resultInfo.getResultStatus(), "S")) {
                            AnalyticsEventUtils.sendApiErrorGAEvent(null, response, objectRef.element);
                            this.getCallback().onErrorResponse(null, response);
                            return;
                        }
                    }
                    this.getCallback().onResponse(response);
                }
            }
        }, (String) objectRef.element), map, false, SDKUtility.getDefaultTimeout(), 0, null, map2, CJRConstants.REQUEST_CODE_UPI_REGISTRATION, null);
        logPTCEvent((String) objectRef.element, requestBody);
    }

    public final void executeRequest(Context context, Request<?> request) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        if (NetworkUrlUtils.isNetworkAvailable(context)) {
            VolleyRequestQueue.getInstance(context).addToRequestQueue(request);
        }
    }

    public final boolean getAddSimSubscriptionID() {
        return this.addSimSubscriptionID;
    }

    public final NativeSDKRepository.Callback<ProcessTransactionInfo> getCallback() {
        return this.callback;
    }

    public final Context getContext() {
        return this.context;
    }

    public final String getRequestBodyJson() {
        return this.requestBodyJson;
    }
}
