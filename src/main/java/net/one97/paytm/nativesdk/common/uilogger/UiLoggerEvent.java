package net.one97.paytm.nativesdk.common.uilogger;

import android.content.Context;
import android.os.Build;
import com.android.volley.VolleyError;
import com.google.gson.JsonObject;
import com.paytm.network.model.IJRPaytmDataModel;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.Gtm.NativeSdkGtmLoader;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.common.helpers.GTMLoader;
import net.one97.paytm.nativesdk.common.model.BaseDataModel;
import net.one97.paytm.nativesdk.network.GenericApiContinuationHandlingCallback;
import net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack;
import net.one97.paytm.nativesdk.paymethods.datasource.GenericApiCall;
import net.one97.paytm.nativesdk.transcation.PayUtility;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.paytm.batch.manager.RFQ3AA8;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p724xq.AAnYcst;
import p753yq.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\u0007\u001a\u00020\u00052\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u000e\u001a\u00020\r2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0018\u001a\u00020\u00142\u0014\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0004¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\u00020\u00142\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR*\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R$\u0010$\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\n\"\u0004\b&\u0010'R$\u0010(\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010\u001d\u001a\u0004\b)\u0010\n\"\u0004\b*\u0010'R$\u0010+\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b+\u0010\u001d\u001a\u0004\b,\u0010\n\"\u0004\b-\u0010'R$\u0010.\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010\u001d\u001a\u0004\b/\u0010\n\"\u0004\b0\u0010'R$\u00101\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010\u001d\u001a\u0004\b2\u0010\n\"\u0004\b3\u0010'R*\u00105\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u0001048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u00106\u001a\u0004\b7\u00108\"\u0004\b9\u0010:¨\u0006;"}, d2 = {"Lnet/one97/paytm/nativesdk/common/uilogger/UiLoggerEvent;", "", "<init>", "()V", "", "", "custom", "buildRequestBodyWithParams", "(Ljava/util/Map;)Ljava/lang/String;", "getUiLoggerUrl", "()Ljava/lang/String;", "additionalParam", "eventType", "Lyq/MY3jR;", "getUILoggerEventData", "(Ljava/util/Map;Ljava/lang/String;)Lyq/MY3jR;", "Landroid/content/Context;", "context", "orderId", "mid", "", "initializeLogger", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V", "eventMap", "sendLog", "(Ljava/util/Map;)V", "sendUILoggerEvent", "(Ljava/util/Map;Ljava/lang/String;)V", RkpDetection.RKP_TAG, "Ljava/lang/String;", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "getContext", "()Ljava/lang/ref/WeakReference;", "setContext", "(Ljava/lang/ref/WeakReference;)V", "mOrderId", "getMOrderId", "setMOrderId", "(Ljava/lang/String;)V", "mMid", "getMMid", "setMMid", "sdkFlow", "getSdkFlow", "setSdkFlow", "eventAction", "getEventAction", "setEventAction", "custSDKVersion", "getCustSDKVersion", "setCustSDKVersion", "Lnet/paytm/batch/manager/RFQ3AA8;", "batch", "Lnet/paytm/batch/manager/RFQ3AA8;", "getBatch", "()Lnet/paytm/batch/manager/RFQ3AA8;", "setBatch", "(Lnet/paytm/batch/manager/RFQ3AA8;)V", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class UiLoggerEvent {
    public static final int $stable;
    public static final UiLoggerEvent INSTANCE = new UiLoggerEvent();
    private static final String TAG = "UiLoggerEvent";
    private static RFQ3AA8 batch;
    private static WeakReference<Context> context;
    private static String custSDKVersion;
    private static String eventAction;
    private static String mMid;
    private static String mOrderId;
    private static String sdkFlow;

    static {
        LogUtility.d(TAG, "Singleton UiLogger Invoked");
        $stable = 8;
    }

    private UiLoggerEvent() {
    }

    private final String buildRequestBodyWithParams(Map<String, ? extends Object> custom) {
        JsonObject jsonObject = new JsonObject();
        try {
            if (mMid != null) {
                jsonObject.addProperty(SDKConstants.MID, mMid);
            }
            String str = mOrderId;
            if (str != null) {
                jsonObject.addProperty("ORDER_ID", str);
            }
            jsonObject.addProperty("deviceModel", Build.MANUFACTURER + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + Build.MODEL);
            jsonObject.addProperty("os", "android");
            jsonObject.addProperty("osVersion", Integer.valueOf(Build.VERSION.SDK_INT));
            jsonObject.addProperty("timestamp", Long.valueOf(System.currentTimeMillis()));
            jsonObject.addProperty("flow", "CustomUI");
            jsonObject.addProperty(PayUtility.PLATFORM, "SDK");
            jsonObject.addProperty("deviceType", "SmartPhone");
            jsonObject.addProperty(TxnTagBottomSheetV3.EVENT_CATEGORY, SDKConstants.CUI_EVENT_CATEGORY);
            jsonObject.addProperty("eventAction", eventAction);
            jsonObject.addProperty("env", "cust_ui_sdk_prod");
            jsonObject.addProperty("sdkVersion", "CUI_" + custSDKVersion);
            jsonObject.addProperty("PaytmAppVersion", "Android_" + PaytmSDK.getAppVersion());
            if (custom != null) {
                for (String str2 : custom.keySet()) {
                    Object obj = custom.get(str2);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
                    jsonObject.addProperty(str2, (String) obj);
                }
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final MY3jR getUILoggerEventData(Map<String, ? extends Object> additionalParam, String eventType) {
        HashMap map = new HashMap();
        map.put(SDKConstants.LOG_TIME_STAMP, String.valueOf(System.currentTimeMillis()));
        map.putAll(additionalParam);
        MY3jR mY3jR = new MY3jR(null, null, null, null, null, 31, null);
        mY3jR.yxejkub(eventType);
        mY3jR.rJCQt16(mMid);
        mY3jR.jAM6dcNA(mOrderId);
        mY3jR.uYRSwDm(SDKConstants.UI_LOGGER_ENV);
        mY3jR.mTWLV(map);
        return mY3jR;
    }

    private final String getUiLoggerUrl() {
        String UILOGGER_API_URL = NativeSdkGtmLoader.UILOGGER_API_URL;
        Intrinsics.checkNotNullExpressionValue(UILOGGER_API_URL, "UILOGGER_API_URL");
        return UILOGGER_API_URL;
    }

    public final RFQ3AA8 getBatch() {
        return batch;
    }

    public final WeakReference<Context> getContext() {
        return context;
    }

    public final String getCustSDKVersion() {
        return custSDKVersion;
    }

    public final String getEventAction() {
        return eventAction;
    }

    public final String getMMid() {
        return mMid;
    }

    public final String getMOrderId() {
        return mOrderId;
    }

    public final String getSdkFlow() {
        return sdkFlow;
    }

    public final void initializeLogger(Context context2, String orderId, String mid) {
        Intrinsics.checkNotNullParameter(context2, "context");
        context = new WeakReference<>(context2.getApplicationContext());
        mOrderId = orderId;
        mMid = mid;
        if (batch == null) {
            batch = new RFQ3AA8.MY3jR(null, 1, 0 == true ? 1 : 0).aXYSYCVY(context2);
        }
    }

    public final synchronized void sendLog(Map<String, ? extends Object> eventMap) {
        GenericApiCall.genericApiCall$default(GenericApiCall.INSTANCE, getUiLoggerUrl(), buildRequestBodyWithParams(eventMap), new BaseDataModel(), new GenericApiContinuationHandlingCallback(new NativeSDKApiCallBack() { // from class: net.one97.paytm.nativesdk.common.uilogger.UiLoggerEvent.sendLog.1
            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onResponse(IJRPaytmDataModel response) {
            }

            @Override // net.one97.paytm.nativesdk.network.response.NativeSDKApiCallBack
            public void onErrorResponse(VolleyError error, IJRPaytmDataModel errorInfo) {
            }
        }, getUiLoggerUrl()), null, false, 0, 0, null, null, 1008, null);
    }

    public final void sendUILoggerEvent(Map<String, ? extends Object> additionalParam, String eventType) {
        Intrinsics.checkNotNullParameter(additionalParam, "additionalParam");
        AAnYcst aAnYcst = AAnYcst.eszJ2B0a;
        aAnYcst.dUI84(MerchantBL.getMerchantInstance().getMerchantType() == SDKConstants.MerchantType.P ? NativeSdkGtmLoader.PG_UILogger_URL_PPSL : NativeSdkGtmLoader.PG_UILogger_URL);
        String PG_UILogger_BATCH_SIZE = SDKConstants.PG_UILogger_BATCH_SIZE;
        Intrinsics.checkNotNullExpressionValue(PG_UILogger_BATCH_SIZE, "PG_UILogger_BATCH_SIZE");
        Integer num = GTMLoader.getInt(PG_UILogger_BATCH_SIZE);
        aAnYcst.ivfTYNl(num != null ? num.intValue() : 8);
        String PG_UILogger_BATCH_TIME = SDKConstants.PG_UILogger_BATCH_TIME;
        Intrinsics.checkNotNullExpressionValue(PG_UILogger_BATCH_TIME, "PG_UILogger_BATCH_TIME");
        Integer num2 = GTMLoader.getInt(PG_UILogger_BATCH_TIME);
        aAnYcst.osx7Pl0E((num2 != null ? num2.intValue() : 30) * 1000);
        RFQ3AA8 rfq3aa8 = batch;
        if (rfq3aa8 != null) {
            rfq3aa8.zDWsfFRp(getUILoggerEventData(additionalParam, eventType));
        }
    }

    public final void setBatch(RFQ3AA8 rfq3aa8) {
        batch = rfq3aa8;
    }

    public final void setContext(WeakReference<Context> weakReference) {
        context = weakReference;
    }

    public final void setCustSDKVersion(String str) {
        custSDKVersion = str;
    }

    public final void setEventAction(String str) {
        eventAction = str;
    }

    public final void setMMid(String str) {
        mMid = str;
    }

    public final void setMOrderId(String str) {
        mOrderId = str;
    }

    public final void setSdkFlow(String str) {
        sdkFlow = str;
    }
}
