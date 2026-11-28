package net.one97.paytm.nativesdk.trace;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.NetworkHandler.HawkEyeEvent;
import net.one97.paytm.nativesdk.PaytmSDK;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0014\n\u0002\u0010\u0002\n\u0002\b\n\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010!\u001a\u00020\"J\u000e\u0010#\u001a\u00020\"2\u0006\u0010$\u001a\u00020\rJ\u0016\u0010%\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010'\u001a\u00020\u0005J\u0016\u0010(\u001a\u00020\"2\u0006\u0010&\u001a\u00020\u00072\u0006\u0010)\u001a\u00020\u0005J\u000e\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0007X\u0086T¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lnet/one97/paytm/nativesdk/trace/NativeSdkLoadTimeTrace;", "", "<init>", "()V", "sdkLoadStartTime", "", "flowName", "", "getFlowName", "()Ljava/lang/String;", "setFlowName", "(Ljava/lang/String;)V", "defaultInstrumentNotSent", "", "TOTAL_LOAD_TIME", "TOTAL_LOAD_TIME_BOTTOMSHEET", "DEFAULT_INSTRUMENT_SELECTION", "INITIATE_CASHIER_ACTIVITY", "INSTRUMENT_ACTIVITY_CREATED", "ENTER_ACTIVITY_CREATED", "VIEWS_ADDED", "ADDED_VIEWS_IN_CATEGORY", "MERCHANT_CONFIG_API_ONRESPONSE", "MERCHANT_INFO_API_ONRESPONSE", "PAYMENT_OPTIONS_API_ONRESPONSE", "INSTRUMENTS_INFLATED", "INSTRUMENTS_INFLATED_BOTTOMSHEET", "UPI_PROFILE_RESPONSE", "AJRRECHARGE_ONCREATE", "HE_FLOW_NAME_ONUS", "HE_FLOW_NAME_OFFUS", "HE_FLOW_NAME_LINK", "HE_FLOW_NAME_DEFFERED", "nativeSdkLoadInit", "", "updateFlowName", "isOffus", "sendLoadTimeEvent", "eventName", "currentTime", "sendTimeTakenEvent", "timeTaken", "sendDefaultInstrumentEvent", "currentTimeMillis", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class NativeSdkLoadTimeTrace {
    public static final String ADDED_VIEWS_IN_CATEGORY = "added_views_in_category";
    public static final String AJRRECHARGE_ONCREATE = "ajrrecharge_oncreate";
    public static final String DEFAULT_INSTRUMENT_SELECTION = "default_instrument_selection";
    public static final String ENTER_ACTIVITY_CREATED = "enterAmount_activity_created";
    public static final String HE_FLOW_NAME_DEFFERED = "online_deferred_payments";
    public static final String HE_FLOW_NAME_LINK = "online_link_payments";
    public static final String HE_FLOW_NAME_OFFUS = "online_offus_payments";
    public static final String HE_FLOW_NAME_ONUS = "online_onus_payments";
    public static final String INITIATE_CASHIER_ACTIVITY = "initiate_cashier_activity";
    public static final String INSTRUMENTS_INFLATED = "instruments_inflated";
    public static final String INSTRUMENTS_INFLATED_BOTTOMSHEET = "instruments_inflated_bottomsheet";
    public static final String INSTRUMENT_ACTIVITY_CREATED = "instrument_activity_created";
    public static final String MERCHANT_CONFIG_API_ONRESPONSE = "config_api_onresponse";
    public static final String MERCHANT_INFO_API_ONRESPONSE = "info_api_onresponse";
    public static final String PAYMENT_OPTIONS_API_ONRESPONSE = "options_api_onresponse";
    public static final String TOTAL_LOAD_TIME = "total_load_done";
    public static final String TOTAL_LOAD_TIME_BOTTOMSHEET = "total_load_done_bottomsheet";
    public static final String UPI_PROFILE_RESPONSE = "upi_profile_response";
    public static final String VIEWS_ADDED = "views_added";
    private static long sdkLoadStartTime;
    public static final NativeSdkLoadTimeTrace INSTANCE = new NativeSdkLoadTimeTrace();
    private static String flowName = "online_payments";
    private static boolean defaultInstrumentNotSent = true;
    public static final int $stable = 8;

    private NativeSdkLoadTimeTrace() {
    }

    public final String getFlowName() {
        return flowName;
    }

    public final void nativeSdkLoadInit() {
        defaultInstrumentNotSent = true;
        sdkLoadStartTime = System.currentTimeMillis();
    }

    public final void sendDefaultInstrumentEvent(long currentTimeMillis) {
        if (defaultInstrumentNotSent) {
            sendLoadTimeEvent(DEFAULT_INSTRUMENT_SELECTION, currentTimeMillis);
            defaultInstrumentNotSent = false;
        }
    }

    public final void sendLoadTimeEvent(String eventName, long currentTime) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(currentTime - sdkLoadStartTime), 200, eventName, SDKConstants.EventType.LocalLog, flowName);
    }

    public final void sendTimeTakenEvent(String eventName, long timeTaken) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HawkEyeEvent.getInstance(PaytmSDK.getAppContext()).logApiEvent(SDKConstants.ONLINE_PG_TRANSACTION, String.valueOf(timeTaken), 200, eventName, SDKConstants.EventType.LocalLog, flowName);
    }

    public final void setFlowName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        flowName = str;
    }

    public final void updateFlowName(boolean isOffus) {
        if (DirectPaymentBL.getInstance().isLinkPaymentFlow()) {
            flowName = HE_FLOW_NAME_LINK;
        } else if (DirectPaymentBL.getInstance().isToCreateOrderPaytmSdk()) {
            flowName = HE_FLOW_NAME_DEFFERED;
        } else {
            flowName = isOffus ? HE_FLOW_NAME_OFFUS : HE_FLOW_NAME_ONUS;
        }
    }
}
