package net.one97.storefront.widgets.component.utils;

import C6.AAnYcst;
import android.app.Activity;
import android.content.Context;
import android.text.Layout;
import android.widget.TextView;
import androidx.compose.ui.graphics.vector.aVy.lOwuPvixBgDWa;
import com.paytm.network.CJRCommonNetworkCall;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import net.one97.paytm.dynamic.module.mall.communicator.module.WXOAuthModule;
import net.one97.storefront.common.SFArtifact;
import net.one97.storefront.listeners.ISFCommunicationListener;
import net.one97.storefront.modal.sfcommon.Item;
import net.one97.storefront.modal.sfcommon.View;
import net.one97.storefront.utils.GAUtil;
import net.one97.storefront.utils.SFConstants;
import net.one97.storefront.utils.ViewHolderFactory;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\u0016\u0010(\u001a\u00020\t2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,J\u000e\u0010-\u001a\u00020*2\u0006\u0010+\u001a\u00020,J\u0016\u0010.\u001a\u00020\t2\u0006\u0010+\u001a\u00020,2\u0006\u0010/\u001a\u000200J\u000e\u00101\u001a\u0002002\u0006\u0010+\u001a\u00020,J\u0016\u00102\u001a\u00020\t2\u0006\u0010+\u001a\u00020,2\u0006\u0010/\u001a\u000200J\u000e\u00103\u001a\u0002002\u0006\u0010+\u001a\u00020,J\u000e\u00104\u001a\u0002052\u0006\u0010+\u001a\u00020,J\u000e\u00106\u001a\u0002052\u0006\u0010+\u001a\u00020,J\u000e\u00107\u001a\u00020*2\u0006\u0010+\u001a\u00020,J\u000e\u00108\u001a\u00020*2\u0006\u0010+\u001a\u00020,J\u000e\u00109\u001a\u0002052\u0006\u0010+\u001a\u00020,J\u0018\u0010:\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010/\u001a\u000200J\u0016\u0010;\u001a\u0002052\u0006\u0010+\u001a\u00020,2\u0006\u0010<\u001a\u000200J\u000e\u0010=\u001a\u0002052\u0006\u0010+\u001a\u00020,J\u0010\u0010>\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010,J\u0010\u0010?\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010,J\u0010\u0010@\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010,J \u0010A\u001a\u00020\t2\b\u0010+\u001a\u0004\u0018\u00010,2\u0006\u0010)\u001a\u00020*2\u0006\u0010B\u001a\u00020*J\u0010\u0010C\u001a\u00020\t2\b\u0010D\u001a\u0004\u0018\u00010EJ.\u0010F\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\b\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010EJ.\u0010J\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\b\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010EJ.\u0010K\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\b\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010EJB\u0010L\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020*2\b\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010E2\n\b\u0002\u0010M\u001a\u0004\u0018\u00010\u0005JJ\u0010N\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010O\u001a\u0004\u0018\u00010\u00052\b\u0010M\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020*2\b\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010EJ.\u0010P\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\b\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010EJ$\u0010Q\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010EJ&\u0010R\u001a\u00020\t2\b\u0010S\u001a\u0004\u0018\u00010T2\b\u0010U\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010V\u001a\u0004\u0018\u00010\u0005J\u001a\u0010R\u001a\u00020\t2\b\u0010S\u001a\u0004\u0018\u00010T2\b\u0010W\u001a\u0004\u0018\u00010XJ.\u0010Y\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\b\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010EJ.\u0010Z\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\b\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010EJ.\u0010[\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\b\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010EJ.\u0010\\\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\b\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010EJ.\u0010]\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\b\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010EJ6\u0010^\u001a\u00020\t2\b\u0010G\u001a\u0004\u0018\u00010\u00052\b\u0010H\u001a\u0004\u0018\u00010\u00052\u0006\u0010)\u001a\u00020*2\b\u0010I\u001a\u0004\u0018\u00010\u00052\b\u0010D\u001a\u0004\u0018\u00010ER\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006_"}, d2 = {"Lnet/one97/storefront/widgets/component/utils/AppRatingUtils;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "ellipsizeVisibleText", "", "textView", "Landroid/widget/TextView;", "USER_RATING", "LAST_GOOGLE_LAUNCH_TIMESTAMP", "LAST_CUSTOM_LAUNCH_TIMESTAMP", "PAYTM_RATING_SCREENNAME", "EVENT_ACTION_RATING_CTA_NOT_NOW", "EVENT_ACTION_RATING_CTA_CLICK", "EVENT_ACTION_INAPP_RATING_CTA_CLICK", "EVENT_ACTION_RATING_FEEDBACK_CTA_CLICK", "EVENT_CATEGORY_PAYTM_RATING", "EVENT_ACTION_RATE_ON_GOOGLE_POPUP", "EVENT_ACTION_FEEDBACK_CROSS_CLICK", "EVENT_ACTION_FEEDBACK_SUBMIT", "EVENT_ACTION_USER_RATING", "EVENT_ACTION_RATING_CROSS_CLICK", "EVENT_ACTION_TRIGGER_GOOGLE_RATING", "EVENT_ACTION_IMPRESSION", "EVENT_ACTION_INLINE_RATING_WIDGET_SUPPRESSED", "EVENT_ACTION_ORDER_SUCCESS", "EVENT_ACTION_FEEDBACK_IMPRESSION", "EVENT_LABEL_4", "EVENT_LABEL_5", "EVENT_LABEL_6", "DEFAULT_VERTICLE", "GOOGLE_RATING_DIALOG_THRESHOLD", "CUSTOM_WIDGET_5_STAR_COOLOFF_PERIOD", "SHOULD_ENABLE_QUESTIONAIRE_WIDGET", "ENABLE_PAYTM_RATING_DEBUG", "ENABLE_GOOGLE_RATING_DEBUG", "saveUserRating", "rating", "", "context", "Landroid/content/Context;", "getUserSavedRating", "saveLastGoogleLaunchTimestamp", "timestamp", "", "getLastGoogleLaunchTimestamp", "saveLastCustomLaunchTimestamp", "getLastCustomLaunchTimestamp", "isGoogleWidgetTimeoutOver", "", "isCustomWidgetCooloffOver", "shouldEnablePaytmRatingWidgetForDebug", "shouldEnableGoogleRatingWidgetForDebug", "shouldDisplayQuestionaireWidget", "saveAppRatingViewedTimestamp", "isViewedCoolOffOver", "viewedTimeInterval", "isInlineRatingRatedCooloffOver", "saveFiveStarRatingTimestamp", "saveLessThanFiveStarRatingTimestamp", "saveNotNowRatingTimestamp", "saveInlineRatingCooldownPref", "redirectThreshold", "fireInlineRatingWidgetSuppressedEvent", SFConstants.VIEW, "Lnet/one97/storefront/modal/sfcommon/View;", "fireCustomWidgetImpressionEvent", "verticalName", "category_key", "transactionDetail", "fireGoogleWidgetTriggerEvent", "fireRatingCrossClickedEvent", "fireUserRatingSelectionEvent", "userComment", "fireFeedbackSubmitEvent", "userFeedback", "fireFeedbackCrossClickedEvent", "fireOpenRateonplaystorePopupEvent", "fireRatingDeeplink", "activity", "Landroid/app/Activity;", "url", WXOAuthModule.OPEN_URL_PARAM_KEY_URL_TYPE, TooltipItemAddressModel.TYPE_ITEM, "Lnet/one97/storefront/modal/sfcommon/Item;", "firePlaystorePopupCTAClickEvent", "fireInAppRatingPopupCTAClickEvent", "fireRatingFeedbackCtaClickEvent", "firePlaystorePopupCTACancelEvent", "fireOrderSuccessEvent", "fireFeedbackImpressionEvent", "storefront_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class AppRatingUtils {
    public static final int $stable = 0;
    public static final AppRatingUtils INSTANCE = new AppRatingUtils();
    private static final String TAG = AppRatingUtils.class.getSimpleName();
    private static final String USER_RATING = "user_input_custom_rating";
    private static final String LAST_GOOGLE_LAUNCH_TIMESTAMP = "user_last_launch_google_popup";
    private static final String LAST_CUSTOM_LAUNCH_TIMESTAMP = "user_last_launch_custom_popup";
    private static final String PAYTM_RATING_SCREENNAME = "/paytm_rating_prompt";
    private static final String EVENT_ACTION_RATING_CTA_NOT_NOW = "playstore_rating_cta_not_now";
    private static final String EVENT_ACTION_RATING_CTA_CLICK = "playstore_rating_cta_click";
    private static final String EVENT_ACTION_INAPP_RATING_CTA_CLICK = "inapp_rating_cta_click";
    private static final String EVENT_ACTION_RATING_FEEDBACK_CTA_CLICK = "rating_feedback_cta_click";
    private static final String EVENT_CATEGORY_PAYTM_RATING = "paytm_rating";
    private static final String EVENT_ACTION_RATE_ON_GOOGLE_POPUP = lOwuPvixBgDWa.xzoT;
    private static final String EVENT_ACTION_FEEDBACK_CROSS_CLICK = "feedback_cross_click";
    private static final String EVENT_ACTION_FEEDBACK_SUBMIT = "feedback_submit";
    private static final String EVENT_ACTION_USER_RATING = "user_rating";
    private static final String EVENT_ACTION_RATING_CROSS_CLICK = "rating_cross_click";
    private static final String EVENT_ACTION_TRIGGER_GOOGLE_RATING = "trigger_google_rating";
    private static final String EVENT_ACTION_IMPRESSION = "impression";
    private static final String EVENT_ACTION_INLINE_RATING_WIDGET_SUPPRESSED = "inline_rating_widget_suppressed";
    private static final String EVENT_ACTION_ORDER_SUCCESS = "order_success";
    private static final String EVENT_ACTION_FEEDBACK_IMPRESSION = "feedback_impression";
    private static final String EVENT_LABEL_4 = "event_label4";
    private static final String EVENT_LABEL_5 = "event_label5";
    private static final String EVENT_LABEL_6 = "event_label6";
    private static final String DEFAULT_VERTICLE = "storefront";
    private static final String GOOGLE_RATING_DIALOG_THRESHOLD = "google_rating_dialog_threshold";
    private static final String CUSTOM_WIDGET_5_STAR_COOLOFF_PERIOD = "custom_5_star_cooloff";
    private static final String SHOULD_ENABLE_QUESTIONAIRE_WIDGET = "should_enable_question_widget";
    private static final String ENABLE_PAYTM_RATING_DEBUG = "enable_paytm_rating_debug";
    private static final String ENABLE_GOOGLE_RATING_DEBUG = "enable_google_rating_debug";

    private AppRatingUtils() {
    }

    public static /* synthetic */ void fireRatingDeeplink$default(AppRatingUtils appRatingUtils, Activity activity, String str, String str2, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        appRatingUtils.fireRatingDeeplink(activity, str, str2);
    }

    public static /* synthetic */ void fireUserRatingSelectionEvent$default(AppRatingUtils appRatingUtils, String str, String str2, int i10, String str3, View view, String str4, int i11, Object obj) {
        if ((i11 & 32) != 0) {
            str4 = null;
        }
        appRatingUtils.fireUserRatingSelectionEvent(str, str2, i10, str3, view, str4);
    }

    public final void ellipsizeVisibleText(final TextView textView) {
        int lineCount;
        CharSequence text;
        Intrinsics.checkNotNullParameter(textView, "textView");
        if (!textView.isLaidOut() || textView.isLayoutRequested()) {
            textView.addOnLayoutChangeListener(new android.view.View.OnLayoutChangeListener() { // from class: net.one97.storefront.widgets.component.utils.AppRatingUtils$ellipsizeVisibleText$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(android.view.View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    int lineCount2;
                    CharSequence text2;
                    view.removeOnLayoutChangeListener(this);
                    Layout layout = textView.getLayout();
                    if (layout == null || (lineCount2 = layout.getLineCount() - 1) < 0 || layout.getEllipsisCount(lineCount2) == 0 || (text2 = textView.getText()) == null) {
                        return;
                    }
                    int iCoerceIn = RangesKt.coerceIn(layout.getLineStart(lineCount2) + layout.getEllipsisStart(lineCount2), 0, text2.length());
                    textView.setContentDescription(text2);
                    textView.setText(((Object) StringsKt.trimEnd(text2.subSequence(0, iCoerceIn))) + "…");
                }
            });
            return;
        }
        Layout layout = textView.getLayout();
        if (layout == null || (lineCount = layout.getLineCount() - 1) < 0 || layout.getEllipsisCount(lineCount) == 0 || (text = textView.getText()) == null) {
            return;
        }
        int iCoerceIn = RangesKt.coerceIn(layout.getLineStart(lineCount) + layout.getEllipsisStart(lineCount), 0, text.length());
        textView.setContentDescription(text);
        textView.setText(((Object) StringsKt.trimEnd(text.subSequence(0, iCoerceIn))) + "…");
    }

    public final void fireCustomWidgetImpressionEvent(String verticalName, String category_key, String transactionDetail, View view) {
        String gaKey;
        String type;
        String storefrontId;
        Long id2;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_IMPRESSION);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = "";
        }
        map.put("event_label", type);
        map.put("vertical_name", verticalName != null ? verticalName : "");
        if (transactionDetail != null) {
            map.put(EVENT_LABEL_4, transactionDetail);
        }
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        if (view != null && (id2 = view.getId()) != null) {
            map.put("view_id", Long.valueOf(id2.longValue()));
        }
        if (view != null && (storefrontId = view.getStorefrontId()) != null) {
            map.put(GAUtil.STOREFRONT_ID, storefrontId);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
        saveAppRatingViewedTimestamp(SFArtifact.getInstance().getContext(), System.currentTimeMillis());
    }

    public final void fireFeedbackCrossClickedEvent(String verticalName, String category_key, String transactionDetail, View view) {
        String gaKey;
        String type;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_FEEDBACK_CROSS_CLICK);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = "";
        }
        map.put("event_label", type);
        map.put("vertical_name", verticalName != null ? verticalName : "");
        if (transactionDetail != null) {
            map.put(EVENT_LABEL_4, transactionDetail);
        }
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final void fireFeedbackImpressionEvent(String verticalName, String category_key, int rating, String transactionDetail, View view) {
        String gaKey;
        String type;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_FEEDBACK_IMPRESSION);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = "";
        }
        map.put("event_label", type);
        map.put("vertical_name", verticalName != null ? verticalName : "");
        map.put("event_label2", Integer.valueOf(rating));
        if (transactionDetail != null) {
            map.put(EVENT_LABEL_4, transactionDetail);
        }
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final void fireFeedbackSubmitEvent(String verticalName, String userFeedback, String userComment, String category_key, int rating, String transactionDetail, View view) {
        String gaKey;
        String type;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_FEEDBACK_SUBMIT);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = "";
        }
        map.put("event_label", type);
        map.put("vertical_name", verticalName != null ? verticalName : "");
        map.put("event_label2", Integer.valueOf(rating));
        if (userComment != null) {
            map.put(EVENT_LABEL_5, userComment);
        }
        if (userFeedback != null) {
            map.put(EVENT_LABEL_6, userFeedback);
        }
        if (transactionDetail != null) {
            map.put(EVENT_LABEL_4, transactionDetail);
        }
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final void fireGoogleWidgetTriggerEvent(String verticalName, String category_key, String transactionDetail, View view) {
        String gaKey;
        String type;
        String storefrontId;
        Long id2;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_TRIGGER_GOOGLE_RATING);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = "";
        }
        map.put("event_label", type);
        map.put("vertical_name", verticalName != null ? verticalName : "");
        if (transactionDetail != null) {
            map.put(EVENT_LABEL_4, transactionDetail);
        }
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        if (view != null && (id2 = view.getId()) != null) {
            map.put("view_id", Long.valueOf(id2.longValue()));
        }
        if (view != null && (storefrontId = view.getStorefrontId()) != null) {
            map.put(GAUtil.STOREFRONT_ID, storefrontId);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final void fireInAppRatingPopupCTAClickEvent(String verticalName, String category_key, String transactionDetail, View view) {
        String gaKey;
        String type;
        String storefrontId;
        Long id2;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_INAPP_RATING_CTA_CLICK);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = "";
        }
        map.put("event_label3", type);
        map.put("event_label", 5);
        map.put("vertical_name", verticalName != null ? verticalName : "");
        if (transactionDetail != null) {
            map.put(EVENT_LABEL_4, transactionDetail);
        }
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        if (view != null && (id2 = view.getId()) != null) {
            map.put("view_id", Long.valueOf(id2.longValue()));
        }
        if (view != null && (storefrontId = view.getStorefrontId()) != null) {
            map.put(GAUtil.STOREFRONT_ID, storefrontId);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0012  */
    public final void fireInlineRatingWidgetSuppressedEvent(View view) {
        String verticalName;
        String gaKey;
        String type;
        String storefrontId;
        Long id2;
        if (view == null || (verticalName = view.getVerticalName()) == null) {
            verticalName = "Paytm";
        } else {
            if (verticalName.length() <= 0) {
                verticalName = null;
            }
            if (verticalName == null) {
                verticalName = "Paytm";
            }
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_INLINE_RATING_WIDGET_SUPPRESSED);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = ViewHolderFactory.TYPE_INLINE_RATING;
        }
        map.put("event_label", type);
        map.put("vertical_name", verticalName);
        map.put("vertical_name", verticalName);
        if (view != null && (id2 = view.getId()) != null) {
            map.put("view_id", Long.valueOf(id2.longValue()));
        }
        if (view != null && (storefrontId = view.getStorefrontId()) != null) {
            map.put(GAUtil.STOREFRONT_ID, storefrontId);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final void fireOpenRateonplaystorePopupEvent(String verticalName, String category_key, View view) {
        String gaKey;
        String type;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_RATE_ON_GOOGLE_POPUP);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = "";
        }
        map.put("event_label", type);
        map.put("vertical_name", verticalName != null ? verticalName : "");
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final void fireOrderSuccessEvent(String verticalName, String category_key, String transactionDetail, View view) {
        String gaKey;
        String storefrontId;
        Long id2;
        String type;
        HashMap<String, Object> map = new HashMap<>();
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_ORDER_SUCCESS);
        String str = "";
        map.put("vertical_name", verticalName == null ? "" : verticalName);
        if (view != null && (type = view.getType()) != null) {
            str = type;
        }
        map.put("event_label", str);
        if (transactionDetail != null) {
            map.put(EVENT_LABEL_4, transactionDetail);
        }
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        if (view != null && (id2 = view.getId()) != null) {
            map.put("view_id", Long.valueOf(id2.longValue()));
        }
        if (view != null && (storefrontId = view.getStorefrontId()) != null) {
            map.put(GAUtil.STOREFRONT_ID, storefrontId);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final void firePlaystorePopupCTACancelEvent(String verticalName, String category_key, String transactionDetail, View view) {
        String gaKey;
        String type;
        String storefrontId;
        Long id2;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_RATING_CTA_NOT_NOW);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = "";
        }
        map.put("event_label", type);
        map.put("vertical_name", verticalName != null ? verticalName : "");
        if (transactionDetail != null) {
            map.put(EVENT_LABEL_4, transactionDetail);
        }
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        if (view != null && (id2 = view.getId()) != null) {
            map.put("view_id", Long.valueOf(id2.longValue()));
        }
        if (view != null && (storefrontId = view.getStorefrontId()) != null) {
            map.put(GAUtil.STOREFRONT_ID, storefrontId);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final void firePlaystorePopupCTAClickEvent(String verticalName, String category_key, String transactionDetail, View view) {
        String gaKey;
        String type;
        String storefrontId;
        Long id2;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_RATING_CTA_CLICK);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = "";
        }
        map.put("event_label", type);
        map.put("vertical_name", verticalName != null ? verticalName : "");
        if (transactionDetail != null) {
            map.put(EVENT_LABEL_4, transactionDetail);
        }
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        if (view != null && (id2 = view.getId()) != null) {
            map.put("view_id", Long.valueOf(id2.longValue()));
        }
        if (view != null && (storefrontId = view.getStorefrontId()) != null) {
            map.put(GAUtil.STOREFRONT_ID, storefrontId);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final void fireRatingCrossClickedEvent(String verticalName, String category_key, String transactionDetail, View view) {
        String gaKey;
        String type;
        String storefrontId;
        Long id2;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_RATING_CROSS_CLICK);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = "";
        }
        map.put("event_label", type);
        map.put("vertical_name", verticalName != null ? verticalName : "");
        if (transactionDetail != null) {
            map.put(EVENT_LABEL_4, transactionDetail);
        }
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        if (view != null && (id2 = view.getId()) != null) {
            map.put("view_id", Long.valueOf(id2.longValue()));
        }
        if (view != null && (storefrontId = view.getStorefrontId()) != null) {
            map.put(GAUtil.STOREFRONT_ID, storefrontId);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0027  */
    public final void fireRatingDeeplink(Activity activity, String url, String urlType) {
        ISFCommunicationListener communicationListener;
        if (activity == null || url == null || url.length() == 0 || (communicationListener = SFArtifact.getInstance().getCommunicationListener()) == null) {
            return;
        }
        Item item = new Item();
        if (urlType == null) {
            urlType = "embed";
        } else {
            if (urlType.length() <= 0) {
                urlType = null;
            }
            if (urlType == null) {
                urlType = "embed";
            }
        }
        item.setUrlType(urlType);
        item.setmUrl(url);
        communicationListener.handleDeepLink(activity, item);
    }

    public final void fireRatingFeedbackCtaClickEvent(String verticalName, String category_key, String transactionDetail, View view) {
        String gaKey;
        String type;
        String storefrontId;
        Long id2;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_RATING_FEEDBACK_CTA_CLICK);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = "";
        }
        map.put("event_label3", type);
        map.put("event_label", 0);
        map.put("vertical_name", verticalName != null ? verticalName : "");
        if (transactionDetail != null) {
            map.put(EVENT_LABEL_4, transactionDetail);
        }
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        if (view != null && (id2 = view.getId()) != null) {
            map.put("view_id", Long.valueOf(id2.longValue()));
        }
        if (view != null && (storefrontId = view.getStorefrontId()) != null) {
            map.put(GAUtil.STOREFRONT_ID, storefrontId);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final void fireUserRatingSelectionEvent(String verticalName, String category_key, int rating, String transactionDetail, View view, String userComment) {
        String gaKey;
        String type;
        String storefrontId;
        Long id2;
        HashMap<String, Object> map = new HashMap<>();
        map.put("event_category", EVENT_CATEGORY_PAYTM_RATING);
        map.put("event_action", EVENT_ACTION_USER_RATING);
        if (view == null || (gaKey = view.getGaKey()) == null) {
            gaKey = PAYTM_RATING_SCREENNAME;
        }
        map.put("screenName", gaKey);
        if (view == null || (type = view.getType()) == null) {
            type = "";
        }
        map.put("event_label3", type);
        map.put("vertical_name", verticalName != null ? verticalName : "");
        map.put("event_label", Integer.valueOf(rating));
        if (userComment != null) {
            map.put("event_label2", userComment);
        }
        if (transactionDetail != null) {
            map.put(EVENT_LABEL_4, transactionDetail);
        }
        if (verticalName == null) {
            verticalName = DEFAULT_VERTICLE;
        }
        map.put("vertical_name", verticalName);
        if (view != null && (id2 = view.getId()) != null) {
            map.put("view_id", Long.valueOf(id2.longValue()));
        }
        if (view != null && (storefrontId = view.getStorefrontId()) != null) {
            map.put(GAUtil.STOREFRONT_ID, storefrontId);
        }
        SFArtifact.getInstance().getCommunicationListener().sendCustomEventWithMap("custom_event", map, SFArtifact.getInstance().getContext());
    }

    public final long getLastCustomLaunchTimestamp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AAnYcst aAnYcstOsx7Pl0E = AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.HOME);
        String str = LAST_CUSTOM_LAUNCH_TIMESTAMP;
        aAnYcstOsx7Pl0E.rtsRj(str, 0L, false);
        return aAnYcstOsx7Pl0E.rtsRj(str, 0L, false);
    }

    public final long getLastGoogleLaunchTimestamp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AAnYcst aAnYcstOsx7Pl0E = AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.HOME);
        String str = LAST_GOOGLE_LAUNCH_TIMESTAMP;
        aAnYcstOsx7Pl0E.rtsRj(str, 0L, false);
        return aAnYcstOsx7Pl0E.rtsRj(str, 0L, false);
    }

    public final int getUserSavedRating(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AAnYcst aAnYcstOsx7Pl0E = AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.HOME);
        String str = USER_RATING;
        AAnYcst.jAM6dcNA(aAnYcstOsx7Pl0E, str, 0, false, 4, null);
        return aAnYcstOsx7Pl0E.rJCQt16(str, 0, false);
    }

    public final boolean isCustomWidgetCooloffOver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long gTMLong = SFArtifact.getInstance().getCommunicationListener().getGTMLong(CUSTOM_WIDGET_5_STAR_COOLOFF_PERIOD, 172800000L);
        long lastCustomLaunchTimestamp = getLastCustomLaunchTimestamp(context);
        System.currentTimeMillis();
        if (lastCustomLaunchTimestamp != 0) {
            int i10 = ((System.currentTimeMillis() - lastCustomLaunchTimestamp) > gTMLong ? 1 : ((System.currentTimeMillis() - lastCustomLaunchTimestamp) == gTMLong ? 0 : -1));
        }
        return lastCustomLaunchTimestamp == 0 || System.currentTimeMillis() - lastCustomLaunchTimestamp > gTMLong;
    }

    public final boolean isGoogleWidgetTimeoutOver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return System.currentTimeMillis() - getLastGoogleLaunchTimestamp(context) > SFArtifact.getInstance().getCommunicationListener().getGTMLong(GOOGLE_RATING_DIALOG_THRESHOLD, 7776000000L);
    }

    public final boolean isInlineRatingRatedCooloffOver(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long gTMLong = SFArtifact.getInstance().getCommunicationListener().getGTMLong("app_rating_5_star_time_gap", 0L);
        long gTMLong2 = SFArtifact.getInstance().getCommunicationListener().getGTMLong("app_rating_less_than_5_star_time_gap", 0L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jYdGaB1bU = Lx1jI.ydGaB1bU(context, SFMiYa.APP_RATING_5_STAR_TIMESTAMP);
        if (jYdGaB1bU != 0 && jCurrentTimeMillis - jYdGaB1bU < gTMLong) {
            return false;
        }
        long jYdGaB1bU2 = Lx1jI.ydGaB1bU(context, SFMiYa.APP_RATING_LESS_THAN_5_STAR_TIMESTAMP);
        return jYdGaB1bU2 == 0 || jCurrentTimeMillis - jYdGaB1bU2 >= gTMLong2;
    }

    public final boolean isViewedCoolOffOver(Context context, long viewedTimeInterval) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewedTimeInterval <= 0) {
            return true;
        }
        long jYdGaB1bU = Lx1jI.ydGaB1bU(context, SFConstants.APP_RATING_VIEWED_TIMESTAMP);
        return jYdGaB1bU == 0 || System.currentTimeMillis() - jYdGaB1bU >= viewedTimeInterval;
    }

    public final void saveAppRatingViewedTimestamp(Context context, long timestamp) {
        Lx1jI.qIyFhFZs(context, SFConstants.APP_RATING_VIEWED_TIMESTAMP, timestamp);
    }

    public final void saveFiveStarRatingTimestamp(Context context) {
        Lx1jI.qIyFhFZs(context, SFMiYa.APP_RATING_5_STAR_TIMESTAMP, System.currentTimeMillis());
        Lx1jI.qIyFhFZs(context, SFMiYa.APP_RATING_LESS_THAN_5_STAR_TIMESTAMP, 0L);
        Lx1jI.qIyFhFZs(context, SFMiYa.APP_RATING_NOT_NOW_TIMESTAMP, 0L);
    }

    public final void saveInlineRatingCooldownPref(Context context, int rating, int redirectThreshold) {
        if (rating >= redirectThreshold) {
            saveFiveStarRatingTimestamp(context);
        } else {
            saveLessThanFiveStarRatingTimestamp(context);
        }
    }

    public final void saveLastCustomLaunchTimestamp(Context context, long timestamp) {
        Intrinsics.checkNotNullParameter(context, "context");
        AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.HOME).nyeBEo(LAST_CUSTOM_LAUNCH_TIMESTAMP, timestamp, false);
    }

    public final void saveLastGoogleLaunchTimestamp(Context context, long timestamp) {
        Intrinsics.checkNotNullParameter(context, "context");
        AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.HOME).nyeBEo(LAST_GOOGLE_LAUNCH_TIMESTAMP, timestamp, false);
    }

    public final void saveLessThanFiveStarRatingTimestamp(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lx1jI.qIyFhFZs(context, SFMiYa.APP_RATING_5_STAR_TIMESTAMP, 0L);
        Lx1jI.qIyFhFZs(context, SFMiYa.APP_RATING_LESS_THAN_5_STAR_TIMESTAMP, jCurrentTimeMillis);
        Lx1jI.qIyFhFZs(context, SFMiYa.APP_RATING_NOT_NOW_TIMESTAMP, 0L);
    }

    public final void saveNotNowRatingTimestamp(Context context) {
        Lx1jI.qIyFhFZs(context, SFMiYa.APP_RATING_NOT_NOW_TIMESTAMP, System.currentTimeMillis());
        Lx1jI.qIyFhFZs(context, SFMiYa.APP_RATING_5_STAR_TIMESTAMP, 0L);
        Lx1jI.qIyFhFZs(context, SFMiYa.APP_RATING_LESS_THAN_5_STAR_TIMESTAMP, 0L);
    }

    public final void saveUserRating(int rating, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AAnYcst.aXYSYCVY.osx7Pl0E(context, CJRCommonNetworkCall.VerticalId.HOME).eTQUrp(USER_RATING, rating, false);
    }

    public final boolean shouldDisplayQuestionaireWidget(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ISFCommunicationListener communicationListener = SFArtifact.getInstance().getCommunicationListener();
        if (communicationListener != null) {
            return communicationListener.getGTMBoolean(SHOULD_ENABLE_QUESTIONAIRE_WIDGET, true);
        }
        return true;
    }

    public final int shouldEnableGoogleRatingWidgetForDebug(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SFArtifact.getInstance().getCommunicationListener().getGTMInt(ENABLE_GOOGLE_RATING_DEBUG, 0);
    }

    public final int shouldEnablePaytmRatingWidgetForDebug(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return SFArtifact.getInstance().getCommunicationListener().getGTMInt(ENABLE_PAYTM_RATING_DEBUG, 0);
    }

    public final void fireRatingDeeplink(Activity activity, Item item) {
        if (item == null) {
            return;
        }
        String urlType = item.getUrlType();
        if (urlType == null) {
            urlType = item.getmUrlType();
        }
        fireRatingDeeplink(activity, item.getMUrl(), urlType);
    }
}
