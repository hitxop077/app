package net.one97.paytm.nativesdk.paymethods.views.fragments;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.PaytmSDK;
import net.one97.paytm.nativesdk.Utils.AnalyticsEventUtils;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener;
import net.one97.paytm.nativesdk.common.model.CustomVolleyError;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.storefront.modal.sfcommon.Item;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0003\n\u0002\b\u0007\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0012\b\u0007\u0018\u0000 B2\u00020\u00012\u00020\u0002:\u0001BB\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000e\u001a\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0014\u001a\u00020\r2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0011J-\u0010\u001b\u001a\u00020\r2\b\u0010\u0017\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u000b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001d\u0010\u0011J\u0019\u0010\u001f\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u001f\u0010 J%\u0010$\u001a\u00020\r2\u0014\u0010#\u001a\u0010\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\"\u0018\u00010!H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010(\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J#\u0010,\u001a\u00020\r2\b\u0010*\u001a\u0004\u0018\u00010\u000b2\b\u0010+\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b,\u0010-J]\u00106\u001a\u00020\r2\b\u0010.\u001a\u0004\u0018\u00010\u000b2\b\u0010/\u001a\u0004\u0018\u00010\u000b2\b\u00100\u001a\u0004\u0018\u00010\u000b2\u0006\u00102\u001a\u0002012\b\u00103\u001a\u0004\u0018\u00010\u000b2\b\u00104\u001a\u0004\u0018\u00010\u000b2\b\u00105\u001a\u0004\u0018\u00010\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\rH\u0016¢\u0006\u0004\b8\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00109\u001a\u0004\b:\u0010;R\"\u0010<\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lnet/one97/paytm/nativesdk/paymethods/views/fragments/AppInvokeLifecycleListener;", "Landroidx/lifecycle/LksRT6;", "Lnet/one97/paytm/nativesdk/app/PaytmSDKCallbackListener;", "Lnet/one97/paytm/nativesdk/instruments/InstrumentActivity;", "activity", "<init>", "(Lnet/one97/paytm/nativesdk/instruments/InstrumentActivity;)V", "Landroid/content/Context;", "context", "getBaseContext", "(Landroid/content/Context;)Landroid/content/Context;", "", "s", "", "openScreenViaDeeplink", "(Landroid/content/Context;Ljava/lang/String;)V", "onDestroy", "()V", "Landroid/os/Bundle;", "inResponse", "onTransactionResponse", "(Landroid/os/Bundle;)V", "networkError", "className", "label", "", "throwable", "logException", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "onBackPressedCancelTransaction", "inErrorMessage", "onTransactionCancel", "(Ljava/lang/String;)V", "", "", "eventMap", "performGAOperation", "(Ljava/util/Map;)V", "Lnet/one97/paytm/nativesdk/common/model/CustomVolleyError;", "volleyError", "onSessionExpire", "(Lnet/one97/paytm/nativesdk/common/model/CustomVolleyError;)V", Item.KEY_TAG, "msg", "logCrashAnalytics", "(Ljava/lang/String;Ljava/lang/String;)V", "flowName", "uri", "responseTime", "", "responseCode", "mid", "customeMessage", "eventType", "logHawkEyeEvents", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)V", "onBackPressedFinish", "Lnet/one97/paytm/nativesdk/instruments/InstrumentActivity;", "getActivity", "()Lnet/one97/paytm/nativesdk/instruments/InstrumentActivity;", "mSDKCallbackListener", "Lnet/one97/paytm/nativesdk/app/PaytmSDKCallbackListener;", "getMSDKCallbackListener", "()Lnet/one97/paytm/nativesdk/app/PaytmSDKCallbackListener;", "setMSDKCallbackListener", "(Lnet/one97/paytm/nativesdk/app/PaytmSDKCallbackListener;)V", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppInvokeLifecycleListener implements androidx.lifecycle.LksRT6, PaytmSDKCallbackListener {
    private static final String TAG = "AppInvokeLifecycleListener";
    private final InstrumentActivity activity;
    private PaytmSDKCallbackListener mSDKCallbackListener;
    public static final int $stable = 8;

    public AppInvokeLifecycleListener(InstrumentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
        this.mSDKCallbackListener = PaytmSDK.getCallbackListener();
        PaytmSDK.setSDKCallbackListener(this);
    }

    public final InstrumentActivity getActivity() {
        return this.activity;
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public Context getBaseContext(Context context) {
        Context baseContext = this.mSDKCallbackListener.getBaseContext(context);
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return baseContext;
    }

    public final PaytmSDKCallbackListener getMSDKCallbackListener() {
        return this.mSDKCallbackListener;
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void logCrashAnalytics(String tag, String msg) {
        this.mSDKCallbackListener.logCrashAnalytics(tag, msg);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void logException(String className, String label, Throwable throwable) {
        this.mSDKCallbackListener.logException(className, label, throwable);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void logHawkEyeEvents(String flowName, String uri, String responseTime, int responseCode, String mid, String customeMessage, String eventType, Context context) {
        this.mSDKCallbackListener.logHawkEyeEvents(flowName, uri, responseTime, responseCode, mid, customeMessage, eventType, context);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void networkError() {
        this.mSDKCallbackListener.networkError();
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void onBackPressedCancelTransaction() {
        this.mSDKCallbackListener.onBackPressedCancelTransaction();
    }

    @androidx.lifecycle.I1KGSb0S(androidx.lifecycle.VI3TfJlk.MY3jR.ON_DESTROY)
    public final void onDestroy() {
        PaytmSDK.setSDKCallbackListener(this.mSDKCallbackListener);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void onSessionExpire(CustomVolleyError volleyError) {
        this.mSDKCallbackListener.onSessionExpire(volleyError);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void onTransactionCancel(String inErrorMessage) {
        this.mSDKCallbackListener.onTransactionCancel(inErrorMessage);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void onTransactionResponse(Bundle inResponse) {
        String string;
        String str;
        String str2;
        String str3 = SDKConstants.UNKNOWN;
        if (inResponse == null || (string = inResponse.getString(SDKConstants.RESPONSE, null)) == null) {
            this.mSDKCallbackListener.onTransactionResponse(inResponse);
            return;
        }
        try {
            String string2 = new JSONObject(string).getString("STATUS");
            if (string2 != null) {
                AnalyticsEventUtils.sendGaTransactionEvent(AnalyticsEventUtils.getEventParams("transaction_status", string2));
                if (TextUtils.isEmpty(DirectPaymentBL.getInstance().getPromoCodeBankOfferAI())) {
                    str2 = string2;
                } else {
                    str2 = string2 + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + DirectPaymentBL.getInstance().getPromoCodeBankOfferAI();
                }
                AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_TRANSACTION_STATUS_HIT, str2));
                this.activity.showOrderInfoFragment(inResponse, string2, false);
                PaytmSDK.setSDKCallbackListener(this.mSDKCallbackListener);
                return;
            }
            AnalyticsEventUtils.sendGaTransactionEvent(AnalyticsEventUtils.getEventParams("transaction_status", SDKConstants.UNKNOWN));
            if (TextUtils.isEmpty(DirectPaymentBL.getInstance().getPromoCodeBankOfferAI())) {
                str = SDKConstants.UNKNOWN;
            } else {
                str = SDKConstants.UNKNOWN + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + DirectPaymentBL.getInstance().getPromoCodeBankOfferAI();
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_TRANSACTION_STATUS_HIT, str));
            if (SDKUtility.isLinkPostScreenFlow(inResponse)) {
                SDKUtility.openLinkPostPaymentActivity(this.activity, inResponse);
            } else {
                this.mSDKCallbackListener.onTransactionResponse(inResponse);
            }
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            AnalyticsEventUtils.sendGaTransactionEvent(AnalyticsEventUtils.getEventParams("transaction_status", SDKConstants.UNKNOWN));
            if (!TextUtils.isEmpty(DirectPaymentBL.getInstance().getPromoCodeBankOfferAI())) {
                str3 = SDKConstants.UNKNOWN + Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER + DirectPaymentBL.getInstance().getPromoCodeBankOfferAI();
            }
            AnalyticsEventUtils.sendGaEvents(AnalyticsEventUtils.getAllInOneEventParamsBO(SDKConstants.AI_BO_TRANSACTION_STATUS_HIT, str3));
            if (SDKUtility.isLinkPostScreenFlow(inResponse)) {
                SDKUtility.openLinkPostPaymentActivity(this.activity, inResponse);
            } else {
                this.mSDKCallbackListener.onTransactionResponse(inResponse);
            }
        }
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void openScreenViaDeeplink(Context context, String s10) {
        this.mSDKCallbackListener.openScreenViaDeeplink(context, s10);
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void performGAOperation(Map<String, Object> eventMap) {
        this.mSDKCallbackListener.performGAOperation(eventMap);
    }

    public final void setMSDKCallbackListener(PaytmSDKCallbackListener paytmSDKCallbackListener) {
        Intrinsics.checkNotNullParameter(paytmSDKCallbackListener, "<set-?>");
        this.mSDKCallbackListener = paytmSDKCallbackListener;
    }

    @Override // net.one97.paytm.nativesdk.app.PaytmSDKCallbackListener
    public void onBackPressedFinish() {
    }
}
