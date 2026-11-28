package Wk;

import Zk.CTAColorCodeConfig;
import Zk.CashbackStripConfig;
import Zk.FeedbackBottomSheetConfig;
import Zk.FeedbackConfig;
import Zk.PPSOverFlowMenuConfig;
import android.content.Context;
import android.graphics.Color;
import com.google.gson.Gson;
import com.paytm.sprint.sdk.SprintConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.postpaymentsdk.helper.IPostPaymentListener;
import net.one97.paytm.postpaymentsdk.helper.PostPaymentAppCommunicator;
import net.one97.paytm.postpaymentsdk.model.p002enum.PostPaymentCTATheme;
import p024al.CashbackStripAnimConfig;
import p024al.RedirectToHomePageConfig;
import p176fn.XDu.zkhTrzmEWKTQ;
import p205gl.O5Z56VT6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final boolean aB0u11() {
        return eszJ2B0a("pps_enable_mandate_v1_receiver_name_android", true);
    }

    public final int aNB31q() {
        return rJCQt16("post_payment_primary_card_logo_animation_duration");
    }

    public final int aXYSYCVY() {
        Integer bsAnimDuration = osx7Pl0E().getBsAnimDuration();
        int iIntValue = bsAnimDuration != null ? bsAnimDuration.intValue() : 0;
        if (iIntValue > 0) {
            return iIntValue;
        }
        return 1000;
    }

    public final int ajI4U() {
        int iRJCQt16 = rJCQt16("post_payment_show_full_screen_animation_translate_from_progress");
        if (iRJCQt16 > 0) {
            return iRJCQt16;
        }
        return 68;
    }

    public final boolean akPTh9t() {
        return eszJ2B0a("pps_processing_subtitle_visibility", false);
    }

    public final boolean asrpyB() {
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.getBooleanFromGTM("pps_show_bottomsheet_note_android", true);
        }
        return true;
    }

    public final boolean ax4dV(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "pps_three_dot_sf");
        }
        return false;
    }

    public final boolean bJd1xA(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "pps_showFallbackSubtitle");
        }
        return false;
    }

    public final List baBvqf() {
        List listSplit$default = StringsKt.split$default((CharSequence) rCZ0V("pps_sf_menu_deeplink_tags", "view_payment_details,change_tag,view_report_issue,report_an_issue"), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final boolean bsO5Vo() {
        return eszJ2B0a("pps_lite_processing_subtitle_visibility", true);
    }

    public final String bzHsCEa() {
        return rCZ0V("postpaid_cross_sell_error_codes_android", "U30-Z9");
    }

    public final String c1pvtY() {
        return rCZ0V("post_payment_processing_storefront_url_tpap", "https://storefront.paytm.com/v2/h/android-p2p-+-3p-p2m");
    }

    public final boolean cNOKsX(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "pps_enable_fast_processing_android");
        }
        return false;
    }

    public final boolean cSo0B(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "pps_shortcut_menu_v1");
        }
        return false;
    }

    public final int ceTXybVl() {
        Integer cashbackTopObjectAnimDuration = q1ORKN().getCashbackTopObjectAnimDuration();
        if (cashbackTopObjectAnimDuration != null) {
            return cashbackTopObjectAnimDuration.intValue();
        }
        return 0;
    }

    public final String cn2fu() {
        return rCZ0V("pps_share_deeplink_segment_two", "https://p.paytm.me/xCTH/passbook");
    }

    public final CashbackStripConfig d3penA() {
        try {
            Object objFromJson = new Gson().fromJson(rCZ0V("post_payment_cashback_config_classic", "{\"backgroundImage\": \"\",\"leftIcon\": \"\",\"leftShadowIcon\":\"\",\"rightChevronIcon\": \"\",\"enableShimmer\": true,\"shimmerSpeed\": 1500,\"overrideCashbackSDKText\": false}\n"), (Class<Object>) CashbackStripConfig.class);
            Intrinsics.checkNotNull(objFromJson);
            return (CashbackStripConfig) objFromJson;
        } catch (Exception e10) {
            e10.getMessage();
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(null, e10, "PostPaymentGTMHelper.getPostTxnCashBackStripClassicConfig", "gtm_parse", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.LOW);
            Object objFromJson2 = new Gson().fromJson("{\"backgroundImage\": \"\",\"leftIcon\": \"\",\"leftShadowIcon\":\"\",\"rightChevronIcon\": \"\",\"enableShimmer\": true,\"shimmerSpeed\": 1500,\"overrideCashbackSDKText\": false}\n", (Class<Object>) CashbackStripConfig.class);
            Intrinsics.checkNotNull(objFromJson2);
            return (CashbackStripConfig) objFromJson2;
        }
    }

    public final int dUI84() {
        Integer endDelay = osx7Pl0E().getEndDelay();
        int iIntValue = endDelay != null ? endDelay.intValue() : 0;
        if (iIntValue > 0) {
            return iIntValue;
        }
        return 2000;
    }

    public final String dhljW() {
        return rCZ0V("post_payment_notifications_screen_deeplink", "paytmmp://mini-app?aId=940542f833d04ec0a712172bb1ca6ea2&data=eyJwYXRoIjoiL2g1c2V0dGluZ3MvdjEvaW5kZXguaHRtbCMvbm90aWZpY2F0aW9ucyJ9");
    }

    public final boolean e13FQ6() {
        return eszJ2B0a("post_payment_share_text_visibility", false);
    }

    public final int eImdmIyv() {
        return jAM6dcNA("post_payment_rocket_animation_max_time", 5000);
    }

    public final int eLbhX59K() {
        Integer buttonAnimDuration = osx7Pl0E().getButtonAnimDuration();
        int iIntValue = buttonAnimDuration != null ? buttonAnimDuration.intValue() : 0;
        if (iIntValue > 0) {
            return iIntValue;
        }
        return 1800;
    }

    public final String eTQUrp() {
        return rCZ0V("pps_successRevampNavbarSFUrl", "https://storefront.paytm.com/v2/h/new-post-payment-screen");
    }

    public final int egsKh() {
        Integer cashbackAnimDuration = q1ORKN().getCashbackAnimDuration();
        if (cashbackAnimDuration != null) {
            return cashbackAnimDuration.intValue();
        }
        return 0;
    }

    public final boolean eszJ2B0a(String str, boolean z10) {
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.getBooleanFromGTM(str, z10);
        }
        return false;
    }

    public final CashbackStripConfig f4bPf() {
        try {
            Object objFromJson = new Gson().fromJson(rCZ0V("post_payment_cashback_config_pro", "{\"backgroundImage\": \"\",\"leftIcon\": \"\",\"leftShadowIcon\":\"\",\"rightChevronIcon\": \"\",\"enableShimmer\": true,\"shimmerSpeed\": 1500,\"overrideCashbackSDKText\": false}\n"), (Class<Object>) CashbackStripConfig.class);
            Intrinsics.checkNotNull(objFromJson);
            return (CashbackStripConfig) objFromJson;
        } catch (Exception e10) {
            e10.getMessage();
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(null, e10, "PostPaymentGTMHelper.getPostTxnCashBackStripProConfig", "gtm_parse", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.LOW);
            Object objFromJson2 = new Gson().fromJson("{\"backgroundImage\": \"\",\"leftIcon\": \"\",\"leftShadowIcon\":\"\",\"rightChevronIcon\": \"\",\"enableShimmer\": true,\"shimmerSpeed\": 1500,\"overrideCashbackSDKText\": false}\n", (Class<Object>) CashbackStripConfig.class);
            Intrinsics.checkNotNull(objFromJson2);
            return (CashbackStripConfig) objFromJson2;
        }
    }

    public final boolean fIz14cTt() {
        return eszJ2B0a("post_payment_processing_logos_position_below_payment_card", false);
    }

    public final int fk0tr() {
        Integer cashbackStartDelay = q1ORKN().getCashbackStartDelay();
        if (cashbackStartDelay != null) {
            return cashbackStartDelay.intValue();
        }
        return 0;
    }

    public final PPSOverFlowMenuConfig gA0EO() {
        try {
            Object objFromJson = new Gson().fromJson(O5Z56VT6.eszJ2B0a.z3luKc() ? rCZ0V("pps_action_menu_config_dark_mode", "{\"isEnable\":true,\"options\":[{\"type\":\"view_payment_details\",\"icon\":\"https://pwebassets.paytm.com/ocl-upi/MT/pps/icons/threeDot_dark_viewDetails.png\",\"stringKey\":\"jr_pps_view_payment_details\",\"deeplink\":\"paytmmp://cash_wallet?featuretype=cash_ledger&tab=payment_history&id=%s:tDate:%s&streamSource=UPI&openSource=PPS&popToRoot=false\"},{\"type\":\"view_report_issue\",\"icon\":\"https://pwebassets.paytm.com/ocl-upi/MT/pps/icons/threeDot_dark_ReportIssue.png\",\"stringKey\":\"jr_pps_report_issue\",\"deeplink\":\"paytmmp://csttree?featuretype=cst_issue&isOnusTxn=false&PI=UPI&urlType=launchBot&calledFrom=post_payment_screen&transactionId=%s&transactionDate=%s&showHomeOnBack=false&isTpap=true\"}]}") : rCZ0V("pps_action_menu_config", "{\"isEnable\":true,\"options\":[{\"type\":\"view_payment_details\",\"icon\":\"https://pwebassets.paytm.com/ocl-upi/MT/threedots/pps/ViewPaymentDetails.png\",\"stringKey\":\"jr_pps_view_payment_details\",\"deeplink\":\"paytmmp://cash_wallet?featuretype=cash_ledger&tab=payment_history&id=%s:tDate:%s&streamSource=UPI&openSource=PPS&popToRoot=false\"},{\"type\":\"view_report_issue\",\"icon\":\"https://pwebassets.paytm.com/ocl-upi/MT/threedots/pps/ReportIssue.png\",\"stringKey\":\"jr_pps_report_issue\",\"deeplink\":\"paytmmp://csttree?featuretype=cst_issue&isOnusTxn=false&PI=UPI&urlType=launchBot&calledFrom=post_payment_screen&transactionId=%s&transactionDate=%s&showHomeOnBack=false&isTpap=true\"}]}"), (Class<Object>) PPSOverFlowMenuConfig.class);
            Intrinsics.checkNotNull(objFromJson);
            return (PPSOverFlowMenuConfig) objFromJson;
        } catch (Exception e10) {
            e10.getMessage();
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(null, e10, "PostPaymentGTMHelper.getPostTxnActionMenuConfig", "gtm_parse", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.LOW);
            Object objFromJson2 = new Gson().fromJson("{\"isEnable\":true,\"options\":[{\"type\":\"view_payment_details\",\"icon\":\"https://pwebassets.paytm.com/ocl-upi/MT/threedots/pps/ViewPaymentDetails.png\",\"stringKey\":\"jr_pps_view_payment_details\",\"deeplink\":\"paytmmp://cash_wallet?featuretype=cash_ledger&tab=payment_history&id=%s:tDate:%s&streamSource=UPI&openSource=PPS&popToRoot=false\"},{\"type\":\"view_report_issue\",\"icon\":\"https://pwebassets.paytm.com/ocl-upi/MT/threedots/pps/ReportIssue.png\",\"stringKey\":\"jr_pps_report_issue\",\"deeplink\":\"paytmmp://csttree?featuretype=cst_issue&isOnusTxn=false&PI=UPI&urlType=launchBot&calledFrom=post_payment_screen&transactionId=%s&transactionDate=%s&showHomeOnBack=false&isTpap=true\"}]}", (Class<Object>) PPSOverFlowMenuConfig.class);
            Intrinsics.checkNotNull(objFromJson2);
            return (PPSOverFlowMenuConfig) objFromJson2;
        }
    }

    public final boolean gGesuy64(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "pps_screenshot_bottomsheet");
        }
        return false;
    }

    public final String gOqrBax() {
        return rCZ0V("postpaid_cross-sell_deeplink_android", "paytmmp://mini-app?aId=f3fa36bde9af49cfb8d4adc8f1738bab&data=ewogICJwYXRoIjogIi9sZW5kaW5nLWxvYy9pbmRleC5odG1sIiwKICAicGFyYW1zIjogIj9wcm9kdWN0VHlwZT1sb2MiLAogInNwYXJhbXMiOiB7CiAgICAic2hvd1RpdGxlQmFyIjogZmFsc2UsCiAgICAiY2FuUHVsbERvd24iOiBmYWxzZQogIH0KfQ==&utm_source=UPI_Txn_Declined_Page&utm_medium=Banner&utm_campaign=postpaid_acq_UPI_Txn_Declined_Page");
    }

    public final String gbFHS2() {
        return rCZ0V("pps_share_deeplink_segment_default", "https://p.paytm.me/xCTH/passbook");
    }

    public final boolean h50zL1N(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "pps_showReceiverDesc");
        }
        return false;
    }

    public final int hFmLjv() {
        Integer redirectionTimeSec = pXVfQS().getRedirectionTimeSec();
        if (redirectionTimeSec != null) {
            return redirectionTimeSec.intValue();
        }
        return 900;
    }

    public final int hOK23P5() {
        Integer rocketTranslationY = q1ORKN().getRocketTranslationY();
        if (rocketTranslationY != null) {
            return rocketTranslationY.intValue();
        }
        return 0;
    }

    public final long htsFy() {
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        long longFromGTM = ppsListener != null ? ppsListener.getLongFromGTM("pps_processing_animation_subtitle_interval", SprintConfig.DEFAULT_CACHE_TIMEOUT) : 5000L;
        return longFromGTM > 0 ? longFromGTM : SprintConfig.DEFAULT_CACHE_TIMEOUT;
    }

    public final String iQPti() {
        return rCZ0V("post_payment_silent_deb_deeplink", "paytmmp://mini-app?aId=cce79c95d1544eca9f20a2ba0f7a27db&data=eyJzcGFyYW1zIjp7ImxvYWRlcl9vcGFxdWVuZXNzIjowfSwicGF0aCI6Ii9oNS9sb2dpbi8jL3NpbGVudERlYiJ9");
    }

    public final int ivfTYNl() {
        Integer buttonAnimTargetValue = osx7Pl0E().getButtonAnimTargetValue();
        int iIntValue = buttonAnimTargetValue != null ? buttonAnimTargetValue.intValue() : 0;
        if (iIntValue != 0) {
            return iIntValue;
        }
        return -150;
    }

    public final int jAM6dcNA(String str, int i10) {
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        return ppsListener != null ? ppsListener.getIntFromGTM(str, i10) : i10;
    }

    public final String jNLC3lHE() {
        return rCZ0V("postpaid_cross_sell_logoURL_android", "");
    }

    public final int jdF33N() {
        return jAM6dcNA("pps_txn_timer_duration", 45);
    }

    public final boolean jwHWK() {
        return eszJ2B0a("pps_share_receipt_powered_by_logo", false);
    }

    public final boolean k1RnCK1W() {
        return eszJ2B0a("post_payment_cashback_strip_for_classic_enabled", false);
    }

    public final String kOOHmYh() {
        return rCZ0V("pps_processingAdsSFUrl", "https://storefront.paytm.com/v2/h/new-payment-processing-screen");
    }

    public final int m7KrVcu() {
        Integer timeTookLlDuration = q1ORKN().getTimeTookLlDuration();
        if (timeTookLlDuration != null) {
            return timeTookLlDuration.intValue();
        }
        return 0;
    }

    public final boolean mK94T() {
        return eszJ2B0a("post_payment_enable_home_redirection_for_null", false);
    }

    public final String mTWLV() {
        String deeplink = pXVfQS().getDeeplink();
        return deeplink == null ? "paytmmp://homepage_primary" : deeplink;
    }

    public final CashbackStripConfig myMyVU() {
        try {
            Object objFromJson = new Gson().fromJson(rCZ0V("post_payment_cashback_config_pro_max", "{\"backgroundImage\": \"\",\"leftIcon\": \"\",\"leftShadowIcon\":\"\",\"rightChevronIcon\": \"\",\"enableShimmer\": true,\"shimmerSpeed\": 1500,\"overrideCashbackSDKText\": false}\n"), (Class<Object>) CashbackStripConfig.class);
            Intrinsics.checkNotNull(objFromJson);
            return (CashbackStripConfig) objFromJson;
        } catch (Exception e10) {
            e10.getMessage();
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(null, e10, "PostPaymentGTMHelper.getPostTxnCashBackStripProMaxConfig", "gtm_parse", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.LOW);
            Object objFromJson2 = new Gson().fromJson("{\"backgroundImage\": \"\",\"leftIcon\": \"\",\"leftShadowIcon\":\"\",\"rightChevronIcon\": \"\",\"enableShimmer\": true,\"shimmerSpeed\": 1500,\"overrideCashbackSDKText\": false}\n", (Class<Object>) CashbackStripConfig.class);
            Intrinsics.checkNotNull(objFromJson2);
            return (CashbackStripConfig) objFromJson2;
        }
    }

    public final String n84TFkA9() {
        return rCZ0V("pps_lite_processing_animation_subtitle", "jr_pps_lite_processing_subtext_1,jr_pps_lite_processing_subtext_2,jr_pps_lite_processing_subtext_3,jr_pps_lite_processing_subtext_4,jr_pps_lite_processing_subtext_5,jr_pps_lite_processing_subtext_6,jr_pps_lite_processing_subtext_7,jr_pps_lite_processing_subtext_8,jr_pps_lite_processing_subtext_9,jr_pps_lite_processing_subtext_10");
    }

    public final boolean nZaGFW() {
        return eszJ2B0a("post_payment_processing_screen_bottom_theme_enabled", false);
    }

    public final int nyeBEo() {
        return jAM6dcNA("pps_haptic_intensity", 50);
    }

    public final boolean o2Yc6s8(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "share_segment2_v1");
        }
        return false;
    }

    public final String oFBLnx7() {
        return rCZ0V("post_payment_share_deeplink_url_for_paytm_users", "https://m.paytm.me/passbook_landing");
    }

    public final boolean oG3PNj() {
        return eszJ2B0a("pps_rive_tick_v1_hawkeye_android", true);
    }

    public final List oZ7qYn() {
        ArrayList<FeedbackConfig> feedbackInputs = osx7Pl0E().getFeedbackInputs();
        return feedbackInputs != null ? feedbackInputs : net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.supclA();
    }

    public final boolean oZuW0() {
        return eszJ2B0a("pps_enable_upi_masking_primary_card_android", true);
    }

    public final String oqgjooY() {
        return rCZ0V("post_payment_processing_screen_text", "Super-Fast, PIN-free payments");
    }

    public final FeedbackBottomSheetConfig osx7Pl0E() {
        try {
            Object objFromJson = new Gson().fromJson(rCZ0V("post_payment_bottomsheet_feedback_config", "{\"bs_start_delay\":3000,\"bs_end_delay\":2000,\"bs_anim_duration\":1000,\"bs_anim_reset_time_minutes\":10080,\"button_anim_target_value\":-150,\"button_anim_start_delay\":100,\"button_anim_duration\":1800,\"bs_feedback_inputs\":[{\"emojiUnicode\":\"👎\",\"isPositive\":false,\"position\":1},{\"emojiUnicode\":\"👍\",\"isPositive\":true,\"position\":2}]}"), (Class<Object>) FeedbackBottomSheetConfig.class);
            Intrinsics.checkNotNull(objFromJson);
            return (FeedbackBottomSheetConfig) objFromJson;
        } catch (Exception e10) {
            e10.getMessage();
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(null, e10, "PostPaymentGTMHelper.getBottomSheetFeedbackConfigData", "gtm_parse", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.LOW);
            return net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.sgCXktTD();
        }
    }

    public final int oyaOvpOs(PostPaymentCTATheme theme) {
        Intrinsics.checkNotNullParameter(theme, "theme");
        try {
            CTAColorCodeConfig cTAColorCodeConfig = (CTAColorCodeConfig) new Gson().fromJson(rCZ0V("post_payment_lite_add_money_color_code", "{\"PRIMARY_YELLOW\":\"#FF9D00\",\"PRIMARY_RED\":\"#FD5154\"}"), CTAColorCodeConfig.class);
            if (PostPaymentCTATheme.PRIMARY_RED == theme) {
                return Color.parseColor(cTAColorCodeConfig.getPrimaryRed());
            }
            return PostPaymentCTATheme.PRIMARY_YELLOW == theme ? Color.parseColor(cTAColorCodeConfig.getPrimaryYellow()) : O5Z56VT6.rJCQt16();
        } catch (Exception e10) {
            e10.getMessage();
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(null, e10, "PostPaymentGTMHelper.getLiteAddMoneyCtaColorCodeConfig", "gtm_parse", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.LOW);
            return net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.ax4dV(theme);
        }
    }

    public final boolean pGHyP(boolean z10) {
        if (z10) {
            return false;
        }
        return eszJ2B0a("pps_pc_divider_visibility_v2", true);
    }

    public final boolean pIeOLUO0() {
        return eszJ2B0a("pps_contextual_emi_pay_again_cta_android", false);
    }

    public final RedirectToHomePageConfig pXVfQS() {
        try {
            Object objFromJson = new Gson().fromJson(rCZ0V("pps_home_page_redirection_config_v1", "{\"deeplink\":\"paytmmp://homepage_primary\",\"redirection_time\":900}"), (Class<Object>) RedirectToHomePageConfig.class);
            Intrinsics.checkNotNull(objFromJson);
            return (RedirectToHomePageConfig) objFromJson;
        } catch (Exception e10) {
            e10.getMessage();
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(null, e10, "PostPaymentGTMHelper.getRedirectToHomePageFeatureConfigData", "gtm_parse", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.LOW);
            return net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.ixFdeR();
        }
    }

    public final boolean pfHToxF(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "share_segment1_v1");
        }
        return false;
    }

    public final boolean pv6OM(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "pps_processing_ads");
        }
        return false;
    }

    public final boolean pwNLHN6(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "upi_rive_animation_v2");
        }
        return false;
    }

    public final CashbackStripAnimConfig q1ORKN() {
        try {
            Object objFromJson = new Gson().fromJson(rCZ0V("post_payment_cashbackstrip_anim_config", "{\"rocket_start_delay\":2000,\"rocket_translation_y\":110,\"rocket_anim_duration\":2000,\"time_took_ll_duration\":2000,\"cashback_start_delay\":10,\"cashback_translation_y\":110,\"cashback_anim_duration\":2000,\"cashback_top_object_anim_duration\":2000}"), (Class<Object>) CashbackStripAnimConfig.class);
            Intrinsics.checkNotNull(objFromJson);
            return (CashbackStripAnimConfig) objFromJson;
        } catch (Exception e10) {
            e10.getMessage();
            net.one97.paytm.postpaymentsdk.util.MY3jR.eLbhX59K(null, e10, "PostPaymentGTMHelper.getCashbackStripAnimConfigData", "gtm_parse", net.one97.paytm.postpaymentsdk.util.MY3jR.EnumC1902MY3jR.LOW);
            return net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a.zgyCN88q();
        }
    }

    public final String qCP0O() {
        return rCZ0V("post_payment_share_text_amount", "200");
    }

    public final String qLLw0g() {
        return rCZ0V("post_payment_cashback_redirection_deeplink", "paytmmp://mini-app?aId=3e27a3eae1834d5c886e42594189574e&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhcmFtcyI6Ij9haWQ9YzE2ZmYwMjJiNGJkMTM3OGNhMDIyMTRlYzI2ZTQxMjUwZWQ1YjU0MiZ2ZXJ0aWNhbG5hbWU9Y2VudHJhbCZzY3JlZW5uYW1lPXNmcGFnZSZzZk5hbWU9bG95YWx0eS10ZXN0IiwicGF0aCI6Ii9oNWNvbW1vbi92Mi8jL3NmcGFnZS9zZmg1cGFnZSJ9&url=https://webappsstatic.paytm.com");
    }

    public final boolean r5PETn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "pps_share_receipt_revamp_v2");
        }
        return false;
    }

    public final String rCZ0V(String str, String str2) {
        String stringFromGTM;
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        return (ppsListener == null || (stringFromGTM = ppsListener.getStringFromGTM(str, str2)) == null) ? "" : stringFromGTM;
    }

    public final boolean rD35B() {
        return eszJ2B0a("pps_enable_upi_masking_sharereceipt_android", true);
    }

    public final boolean rE2D9ww() {
        return hFmLjv() > 0;
    }

    public final int rJCQt16(String str) {
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.getIntFromGTM(str);
        }
        return 0;
    }

    public final int rjljd6i() {
        Integer bsAnimResetTimeMinutes = osx7Pl0E().getBsAnimResetTimeMinutes();
        int iIntValue = bsAnimResetTimeMinutes != null ? bsAnimResetTimeMinutes.intValue() : 0;
        if (iIntValue > 0) {
            return iIntValue;
        }
        return 10080;
    }

    public final int rrOpSI() {
        Integer rocketStartDelay = q1ORKN().getRocketStartDelay();
        if (rocketStartDelay != null) {
            return rocketStartDelay.intValue();
        }
        return 0;
    }

    public final boolean rtsRj(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "pps_green_tick_v2");
        }
        return true;
    }

    public final String sMxPLer() {
        return rCZ0V("post_payment_mandate_bottom_nav_storefront_url_tpap", "https://storefront.paytm.com/v2/h/ump-money-transfer-post-txn-page");
    }

    public final int sVizei() {
        Integer rocketAnimDuration = q1ORKN().getRocketAnimDuration();
        if (rocketAnimDuration != null) {
            return rocketAnimDuration.intValue();
        }
        return 0;
    }

    public final boolean sgXstV() {
        return eszJ2B0a("post_payment_primary_card_logo_animation_enabled", false);
    }

    public final String supclA() {
        return rCZ0V("pps_share_deeplink_segment_one", "https://p.paytm.me/xCTH/passbook");
    }

    public final boolean sxIF4R1() {
        return eszJ2B0a("post_payment_show_upi_logo", true);
    }

    public final boolean tV9jQB5() {
        return eszJ2B0a("post_payment_send_hawk_eye_event", true);
    }

    public final boolean u4hrVG5i(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "hide_cashback_pills");
        }
        return false;
    }

    public final List uTIfLNK0() {
        List listSplit$default = StringsKt.split$default((CharSequence) rCZ0V("pps_check_balance_cta_titles_android", "check balance, balance"), new String[]{","}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    public final int uYRSwDm() {
        return jAM6dcNA("gtm_scroll_item_limit", 3);
    }

    public final String wZvYQ() {
        return rCZ0V("pps_processing_animation_subtitle", "jr_pps_processing_subtext_1,jr_pps_processing_subtext_2,jr_pps_processing_subtext_3,jr_pps_processing_subtext_4,jr_pps_processing_subtext_5,jr_pps_processing_subtext_6,jr_pps_processing_subtext_7,jr_pps_processing_subtext_8,jr_pps_processing_subtext_9,jr_pps_processing_subtext_10");
    }

    public final int wtGiK9b() {
        return jAM6dcNA("pps_haptic_intensity_v2", 50);
    }

    public final boolean xAepMXB(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return eszJ2B0a("pps_verified_merchant_logo", true);
    }

    public final String yRhi0ouT() {
        return rCZ0V("post_payment_silent_deb_aid", "cce79c95d1544eca9f20a2ba0f7a27db");
    }

    public final int ydGaB1bU() {
        return rJCQt16("post_payment_primary_card_logo_animation_delay");
    }

    public final String yiLiUsMh() {
        return rCZ0V("post_payment_sf_containers_visibility", "{\"data\": [{\"status\": \"Success\",\"value\": true},{\"status\": \"Failure\",\"value\": true},{\"status\": \"Pending\",\"value\": true},{\"status\": \"Deemed\",\"value\": true},{\"status\": \"Processing\",\"value\": false}]}");
    }

    public final String yxejkub() {
        return rCZ0V("post_payment_cashback_redirection_deeplink", "paytmmp://homepage_primary");
    }

    public final int z3luKc() {
        Integer cashbackTranslationY = q1ORKN().getCashbackTranslationY();
        if (cashbackTranslationY != null) {
            return cashbackTranslationY.intValue();
        }
        return 0;
    }

    public final int zDWsfFRp() {
        Integer buttonAnimStartDelay = osx7Pl0E().getButtonAnimStartDelay();
        int iIntValue = buttonAnimStartDelay != null ? buttonAnimStartDelay.intValue() : 0;
        if (iIntValue > 0) {
            return iIntValue;
        }
        return 100;
    }

    public final int zPJpxWz() {
        Integer startDelay = osx7Pl0E().getStartDelay();
        int iIntValue = startDelay != null ? startDelay.intValue() : 0;
        if (iIntValue > 0) {
            return iIntValue;
        }
        return 3000;
    }

    public final boolean zgyCN88q() {
        return eszJ2B0a("post_payment_show_direct_whatsapp_cta", false);
    }

    public final String zlPyDfl() {
        return rCZ0V("post_payment_share_deeplink_url", "https://p.paytm.me/xCTH/upi");
    }

    public final boolean sgCXktTD(Context context) {
        Intrinsics.checkNotNullParameter(context, zkhTrzmEWKTQ.oLKBvGHQLlarjpO);
        IPostPaymentListener ppsListener = PostPaymentAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.isFeatureApplicableForRollout(context, "postpaid_cross_sell");
        }
        return false;
    }
}
