package net.one97.paytm.nativesdk.network;

import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.model.NetworkResponse;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.common.model.SdkException;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J$\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\u000e\u0010\u0015\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/network/GenericApiContinuationHandlingCallback;", "Lcom/paytm/network/listener/PaytmCommonApiListener;", "callback", "Lnet/one97/paytm/nativesdk/network/response/NativeSDKApiCallBack;", "requestUrl", "", "<init>", "(Lnet/one97/paytm/nativesdk/network/response/NativeSDKApiCallBack;Ljava/lang/String;)V", "getCallback", "()Lnet/one97/paytm/nativesdk/network/response/NativeSDKApiCallBack;", SFMiYa.CST_CTA_CALL_ACTION, "Lcom/paytm/network/CJRCommonNetworkCall;", "onApiSuccess", "", "p0", "Lcom/paytm/network/model/IJRPaytmDataModel;", "handleErrorCode", "", "p1", "p2", "Lcom/paytm/network/model/NetworkCustomError;", "performRequest", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class GenericApiContinuationHandlingCallback implements PaytmCommonApiListener {
    private static final String TAG = "GenericApiContinuationHandlingCallback";
    private CJRCommonNetworkCall call;
    private final NativeSDKApiCallBack callback;
    private final String requestUrl;
    public static final int $stable = 8;

    public GenericApiContinuationHandlingCallback(NativeSDKApiCallBack callback, String str) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
        this.requestUrl = str;
    }

    public final NativeSDKApiCallBack getCallback() {
        return this.callback;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x009c  */
    /* JADX WARN: Code duplicated, block: B:42:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00e2 A[Catch: Exception -> 0x0120, TryCatch #0 {Exception -> 0x0120, blocks: (B:59:0x00d7, B:61:0x00e2, B:63:0x00ea, B:65:0x00f7, B:67:0x0101, B:68:0x010e, B:70:0x0118), top: B:95:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00ea A[Catch: Exception -> 0x0120, TryCatch #0 {Exception -> 0x0120, blocks: (B:59:0x00d7, B:61:0x00e2, B:63:0x00ea, B:65:0x00f7, B:67:0x0101, B:68:0x010e, B:70:0x0118), top: B:95:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x010e A[Catch: Exception -> 0x0120, TryCatch #0 {Exception -> 0x0120, blocks: (B:59:0x00d7, B:61:0x00e2, B:63:0x00ea, B:65:0x00f7, B:67:0x0101, B:68:0x010e, B:70:0x0118), top: B:95:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0118 A[Catch: Exception -> 0x0120, TRY_LEAVE, TryCatch #0 {Exception -> 0x0120, blocks: (B:59:0x00d7, B:61:0x00e2, B:63:0x00ea, B:65:0x00f7, B:67:0x0101, B:68:0x010e, B:70:0x0118), top: B:95:0x00d7 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x0122 A[DONT_INVERT, PHI: r2 r3 r5 r12 r13
  0x0122: PHI (r2v17 ??) = (r2v2 ??), (r2v2 ??), (r2v15 ??) binds: [B:43:0x00a0, B:93:0x0122, B:56:0x00c7] A[DONT_GENERATE, DONT_INLINE]
  0x0122: PHI (r3v10 ??) = (r3v0 ??), (r3v0 ??), (r3v9 ??) binds: [B:43:0x00a0, B:93:0x0122, B:56:0x00c7] A[DONT_GENERATE, DONT_INLINE]
  0x0122: PHI (r5v9 ??) = (r5v1 ??), (r5v2 ??), (r5v5 ??) binds: [B:43:0x00a0, B:93:0x0122, B:56:0x00c7] A[DONT_GENERATE, DONT_INLINE]
  0x0122: PHI (r12v6 ??) = (r12v15 ?? I:??[int, float, boolean, short, byte, char, OBJECT, ARRAY]), (r12v1 ??), (r12v2 ??) binds: [B:43:0x00a0, B:93:0x0122, B:56:0x00c7] A[DONT_GENERATE, DONT_INLINE]
  0x0122: PHI (r13v5 'p1' ??) = (r13v0 'p1' ??), (r13v0 'p1' ??), (r13v1 'p1' ??) binds: [B:43:0x00a0, B:93:0x0122, B:56:0x00c7] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0124  */
    /* JADX WARN: Code duplicated, block: B:77:0x0132 A[Catch: Exception -> 0x0135, TryCatch #3 {Exception -> 0x0135, blocks: (B:75:0x012b, B:77:0x0132, B:82:0x013b, B:84:0x013f, B:86:0x0143), top: B:101:0x012b }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0138  */
    /* JADX WARN: Code duplicated, block: B:82:0x013b A[Catch: Exception -> 0x0135, TryCatch #3 {Exception -> 0x0135, blocks: (B:75:0x012b, B:77:0x0132, B:82:0x013b, B:84:0x013f, B:86:0x0143), top: B:101:0x012b }] */
    /* JADX WARN: Code duplicated, block: B:84:0x013f A[Catch: Exception -> 0x0135, TryCatch #3 {Exception -> 0x0135, blocks: (B:75:0x012b, B:77:0x0132, B:82:0x013b, B:84:0x013f, B:86:0x0143), top: B:101:0x012b }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0143 A[Catch: Exception -> 0x0135, TRY_LEAVE, TryCatch #3 {Exception -> 0x0135, blocks: (B:75:0x012b, B:77:0x0132, B:82:0x013b, B:84:0x013f, B:86:0x0143), top: B:101:0x012b }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13, types: [java.lang.Exception] */
    /* JADX WARN: Type inference failed for: r0v14, types: [net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack] */
    /* JADX WARN: Type inference failed for: r0v24, types: [net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack] */
    /* JADX WARN: Type inference failed for: r0v9, types: [net.one97.paytm.nativesdk.common.model.CustomVolleyError] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v10, types: [com.paytm.network.model.NetworkResponse] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v20 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v22 */
    /* JADX WARN: Type inference failed for: r12v23 */
    /* JADX WARN: Type inference failed for: r12v24 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4 */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r13v0, types: [com.paytm.network.model.IJRPaytmDataModel] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [com.paytm.network.model.IJRPaytmDataModel] */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [com.paytm.network.model.NetworkResponse] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10, types: [net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18, types: [com.android.volley.VolleyError] */
    /* JADX WARN: Type inference failed for: r2v19, types: [net.one97.paytm.nativesdk.common.model.CustomVolleyError] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v9, types: [net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10, types: [net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v13, types: [com.android.volley.VolleyError, net.one97.paytm.nativesdk.common.model.CustomVolleyError] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v20 */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:56:0x00c7 -> B:73:0x0122). Please report as a decompilation issue!!! */
    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void handleErrorCode(int p10, IJRPaytmDataModel p11, NetworkCustomError p12) {
        ?? customVolleyError;
        ?? str;
        byte[] bArr;
        int i10;
        ?? e10;
        CustomVolleyError customVolleyError2;
        ?? customVolleyError3;
        NetworkResponse networkResponse;
        byte[] bArr2;
        if (p12 != null && (networkResponse = p12.networkResponse) != null && (bArr2 = networkResponse.data) != null) {
            new String(bArr2, Charsets.UTF_8);
        }
        if (p12 != null) {
            NetworkResponse networkResponse2 = p12.networkResponse;
        }
        ?? r12 = 0;
        r12 = 0;
        r12 = 0;
        r12 = 0;
        r12 = 0;
        r12 = 0;
        r12 = 0;
        r12 = 0;
        r12 = 0;
        r12 = 0;
        r12 = 0;
        NetworkResponse networkResponse3 = p12 != null ? p12.networkResponse : null;
        AnalyticsEventUtils.sendApiErrorGAEvent(p12, p11, this.requestUrl);
        NetworkCustomError.ErrorType errorType = p12 != null ? p12.getErrorType() : null;
        NetworkCustomError.ErrorType errorType2 = NetworkCustomError.ErrorType.TimeOutError;
        ?? r10 = "";
        if (errorType == errorType2) {
            HashMap map = new HashMap();
            map.put("screenName", "payment-gateway");
            map.put("event_category", "payment_gateway");
            map.put("vertical_name", DirectPaymentBL.getInstance().getVerticalName());
            map.put("event_action", SDKConstants.API_TIME_OUT);
            String str2 = this.requestUrl;
            if (str2 == null) {
                str2 = "";
            }
            customVolleyError3 = "event_label";
            map.put("event_label", str2);
            AnalyticsEventUtils.sendGaEvents(map);
        }
        if ((p12 != null ? p12.getErrorType() : null) == errorType2 && DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk()) {
            try {
                customVolleyError2 = new CustomVolleyError(networkResponse3, this.requestUrl, "");
                try {
                    customVolleyError2.setErrorMsg(SdkException.NETWORK_ERROR);
                    ?? r11 = this.callback;
                    customVolleyError3 = new CustomVolleyError();
                    r11.onErrorResponse(customVolleyError3, p11);
                    return;
                } catch (Exception e11) {
                    e = e11;
                    LogUtility.printStackTrace(TAG, e);
                    customVolleyError = customVolleyError2;
                    str = customVolleyError3;
                    if (networkResponse3 != null) {
                        bArr = networkResponse3.data;
                    } else {
                        bArr = null;
                    }
                    if (bArr != null) {
                        try {
                            byte[] data = networkResponse3.data;
                            Intrinsics.checkNotNullExpressionValue(data, "data");
                            str = new String(data, Charsets.UTF_8);
                            try {
                                i10 = networkResponse3.statusCode;
                                if (i10 != 401) {
                                }
                                e10 = new CustomVolleyError(String.valueOf(networkResponse3.statusCode));
                                try {
                                    e10.setErrorMsg(str);
                                } catch (Exception unused) {
                                }
                                try {
                                    e10.setUrl(this.requestUrl);
                                    if (PaytmSDK.getCallbackListener() != null) {
                                        if (SDKUtility.getTopActivity() instanceof InstrumentActivity) {
                                            PaytmSDK.getCallbackListener().onSessionExpire(e10);
                                            if (!SDKUtility.isAppInvokeFlow()) {
                                                this.callback.onErrorResponse(new CustomVolleyError(networkResponse3, this.requestUrl, (String) str), p11);
                                            }
                                        } else if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
                                            PaytmSDK.getCallbackListener().onSessionExpire(e10);
                                        }
                                    }
                                } catch (Exception unused2) {
                                }
                                customVolleyError = e10;
                            } catch (Exception unused3) {
                            }
                            r10 = str;
                        } catch (Exception unused4) {
                        }
                        if (customVolleyError == 0) {
                            customVolleyError = new CustomVolleyError(networkResponse3, this.requestUrl, (String) r10);
                        }
                        try {
                            e10 = this.callback;
                            e10.onErrorResponse(customVolleyError, p11);
                            if (p12 != null) {
                                p11 = p12.networkResponse;
                            } else {
                                p11 = r12;
                            }
                            if (p11 != 0) {
                                p11 = p12.networkResponse;
                                r12 = r12;
                                if (p11 != 0) {
                                    r12 = p11.data;
                                }
                                if (r12 != 0) {
                                    str = HawkEyeEvent.getInstance(PaytmSDK.getAppContext());
                                    String str3 = this.requestUrl;
                                    r12 = p12.networkResponse;
                                    str.logApiEvent(str3, "0", r12.statusCode, null, SDKConstants.EventType.ApiError);
                                }
                            }
                        } catch (Exception e12) {
                            e10 = e12;
                            r12 = e10;
                            LogUtility.printStackTrace(TAG, r12);
                        }
                    } else {
                        if (customVolleyError == 0) {
                            customVolleyError = new CustomVolleyError(networkResponse3, this.requestUrl, (String) r10);
                        }
                        e10 = this.callback;
                        e10.onErrorResponse(customVolleyError, p11);
                        if (p12 != null) {
                            p11 = p12.networkResponse;
                        } else {
                            p11 = r12;
                        }
                        if (p11 != 0) {
                            p11 = p12.networkResponse;
                            r12 = r12;
                            if (p11 != 0) {
                                r12 = p11.data;
                            }
                            if (r12 != 0) {
                                str = HawkEyeEvent.getInstance(PaytmSDK.getAppContext());
                                String str4 = this.requestUrl;
                                r12 = p12.networkResponse;
                                str.logApiEvent(str4, "0", r12.statusCode, null, SDKConstants.EventType.ApiError);
                            }
                        }
                    }
                }
            } catch (Exception e13) {
                e = e13;
                customVolleyError2 = null;
            }
        } else {
            customVolleyError = 0;
            str = customVolleyError3;
        }
        if (networkResponse3 != null) {
            bArr = networkResponse3.data;
        } else {
            bArr = null;
        }
        if (bArr != null) {
            byte[] data2 = networkResponse3.data;
            Intrinsics.checkNotNullExpressionValue(data2, "data");
            str = new String(data2, Charsets.UTF_8);
            i10 = networkResponse3.statusCode;
            if (i10 != 401 || i10 == 410 || i10 == 480 || i10 == 753 || i10 == 403) {
                e10 = new CustomVolleyError(String.valueOf(networkResponse3.statusCode));
                e10.setErrorMsg(str);
                e10.setUrl(this.requestUrl);
                if (PaytmSDK.getCallbackListener() != null) {
                    if (SDKUtility.getTopActivity() instanceof InstrumentActivity) {
                        PaytmSDK.getCallbackListener().onSessionExpire(e10);
                        if (!SDKUtility.isAppInvokeFlow() && !DirectPaymentBL.getInstance().isLinkPaymentFlow()) {
                            this.callback.onErrorResponse(new CustomVolleyError(networkResponse3, this.requestUrl, (String) str), p11);
                        }
                    } else if (DirectPaymentBL.getInstance().isPennyDropFlow()) {
                        PaytmSDK.getCallbackListener().onSessionExpire(e10);
                    }
                }
                customVolleyError = e10;
                r10 = str;
                if (customVolleyError == 0) {
                    customVolleyError = new CustomVolleyError(networkResponse3, this.requestUrl, (String) r10);
                }
                e10 = this.callback;
                e10.onErrorResponse(customVolleyError, p11);
                if (p12 != null) {
                    p11 = p12.networkResponse;
                } else {
                    p11 = r12;
                }
                if (p11 != 0) {
                    p11 = p12.networkResponse;
                    r12 = r12;
                    if (p11 != 0) {
                        r12 = p11.data;
                    }
                    if (r12 != 0) {
                        str = HawkEyeEvent.getInstance(PaytmSDK.getAppContext());
                        String str5 = this.requestUrl;
                        r12 = p12.networkResponse;
                        str.logApiEvent(str5, "0", r12.statusCode, null, SDKConstants.EventType.ApiError);
                    }
                }
            } else {
                r10 = str;
                if (customVolleyError == 0) {
                    customVolleyError = new CustomVolleyError(networkResponse3, this.requestUrl, (String) r10);
                }
                e10 = this.callback;
                e10.onErrorResponse(customVolleyError, p11);
                if (p12 != null) {
                    p11 = p12.networkResponse;
                } else {
                    p11 = r12;
                }
                if (p11 != 0) {
                    p11 = p12.networkResponse;
                    r12 = r12;
                    if (p11 != 0) {
                        r12 = p11.data;
                    }
                    if (r12 != 0) {
                        str = HawkEyeEvent.getInstance(PaytmSDK.getAppContext());
                        String str6 = this.requestUrl;
                        r12 = p12.networkResponse;
                        str.logApiEvent(str6, "0", r12.statusCode, null, SDKConstants.EventType.ApiError);
                    }
                }
            }
        } else {
            if (customVolleyError == 0) {
                customVolleyError = new CustomVolleyError(networkResponse3, this.requestUrl, (String) r10);
            }
            e10 = this.callback;
            e10.onErrorResponse(customVolleyError, p11);
            if (p12 != null) {
                p11 = p12.networkResponse;
            } else {
                p11 = r12;
            }
            if (p11 != 0) {
                p11 = p12.networkResponse;
                r12 = r12;
                if (p11 != 0) {
                    r12 = p11.data;
                }
                if (r12 != 0) {
                    str = HawkEyeEvent.getInstance(PaytmSDK.getAppContext());
                    String str7 = this.requestUrl;
                    r12 = p12.networkResponse;
                    str.logApiEvent(str7, "0", r12.statusCode, null, SDKConstants.EventType.ApiError);
                }
            }
        }
    }

    @Override // com.paytm.network.listener.PaytmCommonApiListener
    public void onApiSuccess(IJRPaytmDataModel p10) {
        Intrinsics.checkNotNullParameter(p10, "p0");
        this.callback.onResponse(p10);
    }

    public final void performRequest(CJRCommonNetworkCall call) {
        Intrinsics.checkNotNullParameter(call, "call");
        this.call = call;
        call.performNetworkRequest();
    }
}
