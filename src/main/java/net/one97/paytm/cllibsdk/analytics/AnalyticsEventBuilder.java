package net.one97.paytm.cllibsdk.analytics;

import android.content.Context;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.cllibsdk.helper.CllibSdkAppCommunicator;
import net.one97.paytm.cllibsdk.helper.ICllibSdkListener;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003B\u0013\b\u0016\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u0010\u0010\r\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\b\u0010\u000f\u001a\u00020\u0005H\u0007J\u0010\u0010\u0010\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\b\u0010\u0011\u001a\u00020\u0005H\u0007J\u001a\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005J\u001e\u0010\u0015\u001a\u00020\u00002\u0016\u0010\u0016\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0017j\b\u0012\u0004\u0012\u00020\u0005`\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0013\u001a\u00020\u0014H\u0007J\u0010\u0010\u001a\u001a\u00020\u00002\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005J\b\u0010\u001b\u001a\u00020\u0005H\u0007J\u0010\u0010\u001c\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u0005J\b\u0010\u001d\u001a\u00020\u0005H\u0007J\u0010\u0010\u001e\u001a\u00020\u00002\b\u0010\u001e\u001a\u0004\u0018\u00010\u0005J\b\u0010\u001f\u001a\u00020\u0005H\u0007J\u0018\u0010 \u001a\u00020\u00002\u0006\u0010!\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0005J\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0007J\u0010\u0010&\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%J\u0010\u0010'\u001a\u00020#2\u0006\u0010(\u001a\u00020\bH\u0002R\u001a\u0010\u0007\u001a\u00020\bX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006)"}, d2 = {"Lnet/one97/paytm/cllibsdk/analytics/AnalyticsEventBuilder;", "", "<init>", "()V", "eventDescription", "", "(Ljava/lang/String;)V", "analyticsEvent", "Lnet/one97/paytm/cllibsdk/analytics/AnalyticsEvent;", "getAnalyticsEvent", "()Lnet/one97/paytm/cllibsdk/analytics/AnalyticsEvent;", "setAnalyticsEvent", "(Lnet/one97/paytm/cllibsdk/analytics/AnalyticsEvent;)V", "category", TxnTagBottomSheetV3.EVENT_CATEGORY, "getCategory", "action", "getAction", "label", "labelNum", "", "setLabels", "labelList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getLabel", "value", "getValue", "screenName", "getScreenName", SFMiYa.CST_NEW_FLOW_VERTICAL_ID, "getVerticalId", "addEvent", "key", ScanNPayPaymentsConstants.PAYMENT_TYPE_SEND, "", "context", "Landroid/content/Context;", "logMoneyTransferEvent", "logEventData", "analyticsEventObject", "cl-lib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AnalyticsEventBuilder {
    public AnalyticsEvent analyticsEvent;

    private AnalyticsEventBuilder() {
    }

    public static /* synthetic */ AnalyticsEventBuilder label$default(AnalyticsEventBuilder analyticsEventBuilder, int i10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = 1;
        }
        return analyticsEventBuilder.label(i10, str);
    }

    public final AnalyticsEventBuilder action(String action) {
        return addEvent("event_action", action);
    }

    public final AnalyticsEventBuilder addEvent(String key, String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (value != null && key.length() > 0 && value.length() > 0) {
            getAnalyticsEvent().addEvent(key, value);
        }
        return this;
    }

    public final AnalyticsEventBuilder category(String eventCategory) {
        return addEvent("event_category", eventCategory);
    }

    public final String getAction() {
        return String.valueOf(getAnalyticsEvent().getEventsMap().get("event_action"));
    }

    public final AnalyticsEvent getAnalyticsEvent() {
        AnalyticsEvent analyticsEvent = this.analyticsEvent;
        if (analyticsEvent != null) {
            return analyticsEvent;
        }
        Intrinsics.throwUninitializedPropertyAccessException("analyticsEvent");
        return null;
    }

    public final String getCategory() {
        return String.valueOf(getAnalyticsEvent().getEventsMap().get("event_category"));
    }

    public final String getLabel(int labelNum) {
        String str = "event_label";
        if (labelNum > 1) {
            str = "event_label" + labelNum;
        }
        Object obj = getAnalyticsEvent().getEventsMap().get(str);
        if (obj != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getScreenName() {
        return String.valueOf(getAnalyticsEvent().getEventsMap().get("screenName"));
    }

    public final String getValue() {
        return String.valueOf(getAnalyticsEvent().getEventsMap().get("event_value"));
    }

    public final String getVerticalId() {
        Map<String, Object> eventsMap = getAnalyticsEvent().getEventsMap();
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = "vertical_name".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return String.valueOf(eventsMap.get(lowerCase));
    }

    public final AnalyticsEventBuilder label(int labelNum, String label) {
        if (label == null) {
            return this;
        }
        String str = "event_label";
        if (labelNum > 1) {
            str = "event_label" + labelNum;
        }
        return addEvent(str, label);
    }

    public final void logMoneyTransferEvent(Context context) {
        verticalId(CJRCommonNetworkCall.VerticalId.TPAP_MONEYTRANSFER.value);
        send(context);
    }

    public final AnalyticsEventBuilder screenName(String screenName) {
        return addEvent("screenName", screenName);
    }

    public final void send(Context context) {
        if (context == null || !getAnalyticsEvent().isEventsAvailable()) {
            return;
        }
        ICllibSdkListener clibListener = CllibSdkAppCommunicator.getClibListener();
        if (clibListener != null) {
            clibListener.sendGTMEvents(context, this);
        }
        logEventData(getAnalyticsEvent());
    }

    public final void setAnalyticsEvent(AnalyticsEvent analyticsEvent) {
        Intrinsics.checkNotNullParameter(analyticsEvent, "<set-?>");
        this.analyticsEvent = analyticsEvent;
    }

    public final AnalyticsEventBuilder setLabels(ArrayList<String> labelList) {
        Intrinsics.checkNotNullParameter(labelList, "labelList");
        getAnalyticsEvent().setLabelList(labelList);
        return this;
    }

    public final AnalyticsEventBuilder value(String value) {
        return addEvent("event_value", value);
    }

    public final AnalyticsEventBuilder verticalId(String verticalId) {
        Locale locale = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
        String lowerCase = "vertical_name".toLowerCase(locale);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return addEvent(lowerCase, verticalId);
    }

    public AnalyticsEventBuilder(String str) {
        this();
        setAnalyticsEvent(new AnalyticsEvent(str == null ? "" : str));
    }

    private final void logEventData(AnalyticsEvent analyticsEventObject) {
    }
}
