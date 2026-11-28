package net.one97.paytm.nativesdk.orflow;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.MerchantBL;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.Utils.VerticalFeeUtility;
import net.one97.paytm.nativesdk.common.model.Body;
import net.one97.paytm.nativesdk.common.model.CJPayMethodResponse;
import net.one97.paytm.nativesdk.common.model.GroupedMerchantPayOption;
import net.one97.paytm.nativesdk.common.model.PaymentIntent;
import net.one97.paytm.nativesdk.common.model.PaymentModes;
import net.one97.paytm.nativesdk.common.model.VerticalFeeDisplayModel;
import net.one97.paytm.nativesdk.orflow.promo.PromoHelper;
import net.one97.paytm.passbook.tags.v3.TxnTagBottomSheetV3;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u000b\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018J\u000e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001cJ$\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\"J\u001c\u0010#\u001a\u00020\u00052\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\"H\u0002J2\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\"2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005JB\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\"2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u00052\u0006\u0010*\u001a\u00020\u00052\u0006\u0010+\u001a\u00020\u0005J\u0006\u0010,\u001a\u00020\u001eR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006-"}, d2 = {"Lnet/one97/paytm/nativesdk/orflow/Utility;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "PROMO_SCREEN_NAME", "EVENT_CATEGORY_PROMOCODE", "EVENT_CATEGORY_BANKOFFER", "ACTION_PROMOCODE_CLICKED", "ACTION_OFFERDETAIL_CLICKED", "ACTION_OFFERDETAIL_LOADED", "ACTION_PROMOCODE_ENTERED", "ACTION_APPLY_CLICKED", "ACTION_APPLY_OFFER_CLICK", "ACTION_SAVEDINSTRUMENT_LOADED", "ACTION_RETRY_PAYMENT_CLICK", "ACTION_OTHER_PAY_OPTION_CLICK", "ACTION_PAYMENT_REJECTED_POPUP", "ACTION_APPLY_ANOTHER_OFFER", "VERTICAL_NAME_MALL", "shouldShowNBOnlySheet", "", "cjPayMethodResponse", "Lnet/one97/paytm/nativesdk/common/model/CJPayMethodResponse;", "getDensity", "", "activity", "Landroid/app/Activity;", "sendBankOffersEvent", "", "context", "Landroid/content/Context;", "eventmap", "", "convertToStringEvent", "eventMap", "getBankOfferEventParams", TxnTagBottomSheetV3.EVENT_CATEGORY, "eventAction", "eventLabel", "eventLabel2", "eventLabel3", "eventLabel4", "updateTxnAmountPaymentIntent", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class Utility {
    public static final int $stable = 0;
    public static final String ACTION_APPLY_ANOTHER_OFFER = "apply_another_offer_click";
    public static final String ACTION_APPLY_CLICKED = "apply_clicked";
    public static final String ACTION_APPLY_OFFER_CLICK = "apply_offer_clicked";
    public static final String ACTION_OFFERDETAIL_CLICKED = "offer_details_clicked";
    public static final String ACTION_OFFERDETAIL_LOADED = "offer_details_loaded";
    public static final String ACTION_OTHER_PAY_OPTION_CLICK = "use_other_payment_options_clicked";
    public static final String ACTION_PAYMENT_REJECTED_POPUP = "payment_rejected_popup_load";
    public static final String ACTION_PROMOCODE_CLICKED = "enter_promocode_clicked";
    public static final String ACTION_PROMOCODE_ENTERED = "promocode_entered";
    public static final String ACTION_RETRY_PAYMENT_CLICK = "retry_payment_clicked";
    public static final String ACTION_SAVEDINSTRUMENT_LOADED = "saved_instrument_loaded";
    public static final String EVENT_CATEGORY_BANKOFFER = "bank_offer";
    public static final String EVENT_CATEGORY_PROMOCODE = "promocode";
    public static final Utility INSTANCE = new Utility();
    public static final String PROMO_SCREEN_NAME = "central_have_a_promocode";
    private static final String TAG = "Utility";
    public static final String VERTICAL_NAME_MALL = "mall";

    private Utility() {
    }

    private final String convertToStringEvent(Map<String, ? extends Object> eventMap) {
        String str = "";
        try {
            for (Map.Entry<String, ? extends Object> entry : eventMap.entrySet()) {
                String key = entry.getKey();
                str = str + ((Object) key) + " " + entry.getValue();
            }
            return str;
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
            return "";
        }
    }

    public final Map<String, Object> getBankOfferEventParams(String eventCategory, String eventAction, String eventLabel, String eventLabel2) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(eventLabel2, "eventLabel2");
        HashMap map = new HashMap();
        map.put("screenName", PROMO_SCREEN_NAME);
        if (!TextUtils.isEmpty(eventCategory)) {
            map.put("event_category", eventCategory);
        }
        if (!TextUtils.isEmpty(eventAction)) {
            map.put("event_action", eventAction);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            map.put("event_label2", eventLabel2);
        }
        return map;
    }

    public final float getDensity(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.density;
    }

    public final void sendBankOffersEvent(Context context, Map<String, ? extends Object> eventmap) {
        Intrinsics.checkNotNullParameter(eventmap, "eventmap");
        PromoHelper.INSTANCE.getInstance().performGAOperation(context, eventmap);
        LogUtility.d("GA Event:: ", convertToStringEvent(eventmap));
    }

    public final boolean shouldShowNBOnlySheet(CJPayMethodResponse cjPayMethodResponse) {
        Body body;
        GroupedMerchantPayOption merchantPayOption;
        ArrayList<PaymentModes> paymentModes;
        return (cjPayMethodResponse == null || (body = cjPayMethodResponse.getBody()) == null || (merchantPayOption = body.getMerchantPayOption()) == null || (paymentModes = merchantPayOption.getPaymentModes()) == null || paymentModes.size() > 1 || !StringsKt.equals("NET_BANKING", paymentModes.get(0).getPaymentMode(), true)) ? false : true;
    }

    public final void updateTxnAmountPaymentIntent() {
        Double platformFee;
        PromoHelper.Companion companion = PromoHelper.INSTANCE;
        ArrayList<PaymentIntent> paymentIntent = companion.getInstance().getPaymentIntent();
        if (paymentIntent != null) {
            try {
                if (paymentIntent.size() > 0) {
                    paymentIntent.get(0).setTxnAmount(Double.parseDouble(MerchantBL.getMerchantInstance().getAmount()));
                    if (VerticalFeeUtility.INSTANCE.isPlatformFeeApplicable()) {
                        PaymentIntent paymentIntent2 = paymentIntent.get(0);
                        VerticalFeeDisplayModel platformFeeDetails = companion.getInstance().getPlatformFeeDetails();
                        paymentIntent2.setPlatformFee((platformFeeDetails == null || (platformFee = platformFeeDetails.getPlatformFee()) == null) ? 0.0d : platformFee.doubleValue());
                    }
                }
            } catch (Exception e10) {
                LogUtility.printStackTrace(TAG, e10);
            }
        }
    }

    public final Map<String, Object> getBankOfferEventParams(String eventCategory, String eventAction, String eventLabel, String eventLabel2, String eventLabel3, String eventLabel4) {
        Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
        Intrinsics.checkNotNullParameter(eventAction, "eventAction");
        Intrinsics.checkNotNullParameter(eventLabel, "eventLabel");
        Intrinsics.checkNotNullParameter(eventLabel2, "eventLabel2");
        Intrinsics.checkNotNullParameter(eventLabel3, "eventLabel3");
        Intrinsics.checkNotNullParameter(eventLabel4, "eventLabel4");
        HashMap map = new HashMap();
        map.put("screenName", PROMO_SCREEN_NAME);
        if (!TextUtils.isEmpty(eventCategory)) {
            map.put("event_category", eventCategory);
        }
        if (!TextUtils.isEmpty(eventAction)) {
            map.put("event_action", eventAction);
        }
        if (!TextUtils.isEmpty(eventLabel)) {
            map.put("event_label", eventLabel);
        }
        if (!TextUtils.isEmpty(eventLabel2)) {
            map.put("event_label2", eventLabel2);
        }
        if (!TextUtils.isEmpty(eventLabel3)) {
            map.put("event_label3", eventLabel3);
        }
        if (!TextUtils.isEmpty(eventLabel4)) {
            map.put("event_label4", eventLabel4);
        }
        return map;
    }
}
