package com.paytmbank.ppssdk.helper;

import com.paytmbank.ppssdk.fileDownload.BankPPSFileDownloadUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u001c\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0019\u001a\u00020\u0005J\u0006\u0010\u001a\u001a\u00020\u0005J\u0006\u0010\u001b\u001a\u00020\u001cJ\u0006\u0010\u001d\u001a\u00020\u001cJ\u000e\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005J\u0018\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u0002J\u0018\u0010!\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010\"\u001a\u00020\u001cH\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u0005H\u0002J\u0018\u0010%\u001a\u00020$2\u0006\u0010\u001f\u001a\u00020\u00052\u0006\u0010 \u001a\u00020$H\u0002J\u0006\u0010&\u001a\u00020\u0005J\u0006\u0010'\u001a\u00020\u0005J\u0006\u0010(\u001a\u00020$J\u0006\u0010)\u001a\u00020$J\u0006\u0010*\u001a\u00020$J\u0006\u0010+\u001a\u00020$J\u0006\u0010,\u001a\u00020$J\u0006\u0010-\u001a\u00020$J\u0006\u0010.\u001a\u00020$J\u0006\u0010/\u001a\u00020\u001cJ\u0006\u00100\u001a\u00020$J\u0006\u00101\u001a\u00020$J\u0006\u00102\u001a\u00020\u0005J\u0006\u00103\u001a\u00020\u001cJ\u0006\u00104\u001a\u00020\u001cJ\u0006\u00105\u001a\u00020\u0005J\u0006\u00106\u001a\u00020$J\u0006\u00107\u001a\u00020\u001cJ\u0006\u00108\u001a\u00020\u0005J\u0006\u00109\u001a\u00020\u0005J\u0006\u0010:\u001a\u00020\u0005J\u0006\u0010;\u001a\u00020\u001cJ\u0006\u0010<\u001a\u00020\u0005J\u0006\u0010=\u001a\u00020\u0005J\u0006\u0010>\u001a\u00020\u0005J\u0006\u0010?\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006@"}, d2 = {"Lcom/paytmbank/ppssdk/helper/BankPPSMtPPSGTMHelper;", "", "<init>", "()V", "GTM_KEY_SHARE_DEEPLINK_URL", "", "GTM_KEY_SHARE_TEXT_AMOUNT", "GTM_POST_TXN_MAX_ANIMATION_TIME", "GTM_POST_TXN_ANIMATION_DURATION", "GTM_POST_TXN_ANIMATION_START_DELAY", "GTM_POST_TXN_HELP_VISIBILITY", "BANK_ICON__DEFAULT_URL", "BANK_PAYMENT_SUCCESS_DEFAULT_AUDIO_FILE_URL", "BANK_PAYMENT_GREEN_BG_URL", "BANK_PAYMENT_FULL_ANIM_URL", "GTM_POST_TXN_CASHBACK_ANIMATION_DURATION", "GTM_POST_TXN_CASHBACK_ANIMATION_START_DELAY", "GTM_POST_TXN_CASHBACK_ANIMATION_TRANSALATION_Y", "GTM_POST_TXN_ANIMATION_TRANSALATION_Y", "GTM_LOGOS_DEFAULT_DATA_P2P", "GTM_LOGOS_DEFAULT_DATA_P2M", "GTM_LOGOS_DEFAULT_DATA_WALLET", "GTM_POST_TXN_LOGO_ANIMATION_DURATION", "GTM_POST_TXN_LOGO_ANIMATION_ENABLED", "GTM_POST_TXN_LOGO_ANIMATION_DELAY", "getPostTxnSFContainerVisibility", "getPostTxnProcessingLogosVisibility", "getPostTxnProcessingLogosPositionBelowPaymentCard", "", "getPostTxnHelpVisibility", "getString", "key", "defaultValue", "getBoolean", "defaulValue", "getInt", "", "getIntWithDefault", "getShareTextAmount", "getShareDeeplinkUrl", "getMaxAnimationTime", "getPostTxnAnimationDuration", "getPostTxnAnimationStartDelay", "getPostTxnCashBackAnimationDuration", "getPostTxnAnimationCashBackAStartDelay", "getPostTxnAnimationCashBackTranslationY", "getPostTxnPrimaryCardLogoAnimationDuration", "getPostTxnPrimaryCardLogoAnimateEnabled", "getPostTxnPrimaryCardLogoAnimationDelay", "getPostTxnAnimationTranslationY", "getUpiBankLogoUrl", "showLogoPostPostPaymentScreen", "shouldSendHawkEyeEvent", "getShareDeeplinkUrlForPaytmUsers", "getShowFullScreenSuccessAnimationTranslateFromProgress", "getPPSRedirectionToHomeEnabledForDataIsNull", "getInstrumentationLogosVisiblityForP2P", "getInstrumentationLogosVisiblityForP2M", "getInstrumentationLogosVisiblityForWallet", "isProcessingBottomThemeEnabled", "getProcessingBottomThemeUrl", "getPaymentSuccessAudioFile", "getPaymentSuccessGreenBgUrl", "getPaymentSuccessFullAnimUrl", "paytmbankpps_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankPPSMtPPSGTMHelper {
    public static final int $stable = 0;
    public static final String GTM_LOGOS_DEFAULT_DATA_P2M = "{\"Upi\":{\"cardLogoUrl\":\"\",\"cardLogoUrlUltra\":\"\",\"cardVisibility\":true,\"headerLogoUrl\":\"\",\"headerLogoUrlUltra\":\"\",\"headerVisibility\":true},\"UpiCC\":{\"cardLogoUrl\":\"\",\"cardLogoUrlUltra\":\"\",\"cardVisibility\":true,\"headerLogoUrl\":\"\",\"headerLogoUrlUltra\":\"\",\"headerVisibility\":true},\"UpiLite\":{\"cardLogoUrl\":\"\",\"cardLogoUrlUltra\":\"\",\"cardVisibility\":true,\"headerLogoUrl\":\"\",\"headerLogoUrlUltra\":\"\",\"headerVisibility\":true},\"Wallet\":{\"cardLogoUrl\":\"\",\"cardLogoUrlUltra\":\"\",\"cardVisibility\":true,\"headerLogoUrl\":\"\",\"headerLogoUrlUltra\":\"\",\"headerVisibility\":true},\"CardPostpayEmiNB\":{\"cardLogoUrl\":\"\",\"cardLogoUrlUltra\":\"\",\"cardVisibility\":false,\"headerLogoUrl\":\"\",\"headerLogoUrlUltra\":\"\",\"headerVisibility\":true},\"PpblNetbanking\":{\"cardLogoUrl\":\"\",\"cardLogoUrlUltra\":\"\",\"cardVisibility\":true,\"headerLogoUrl\":\"\",\"headerLogoUrlUltra\":\"\",\"headerVisibility\":true}}";
    public static final String GTM_LOGOS_DEFAULT_DATA_P2P = "{\"Upi\":{\"cardLogoUrl\":\"\",\"cardLogoUrlUltra\":\"\",\"cardVisibility\":true,\"headerLogoUrl\":\"\",\"headerLogoUrlUltra\":\"\",\"headerVisibility\":true},\"UpiCC\":{\"cardLogoUrl\":\"\",\"cardLogoUrlUltra\":\"\",\"cardVisibility\":true,\"headerLogoUrl\":\"\",\"headerLogoUrlUltra\":\"\",\"headerVisibility\":true},\"UpiLite\":{\"cardLogoUrl\":\"\",\"cardLogoUrlUltra\":\"\",\"cardVisibility\":true,\"headerLogoUrl\":\"\",\"headerLogoUrlUltra\":\"\",\"headerVisibility\":true},\"ImpsNeftXfer\":{\"cardLogoUrl\":\"\",\"cardLogoUrlUltra\":\"\",\"cardVisibility\":true,\"headerLogoUrl\":\"\",\"headerLogoUrlUltra\":\"\",\"headerVisibility\":true},\"PpblNetbanking\":{\"cardLogoUrl\":\"\",\"cardLogoUrlUltra\":\"\",\"cardVisibility\":true,\"headerLogoUrl\":\"\",\"headerLogoUrlUltra\":\"\",\"headerVisibility\":true}}";
    public static final String GTM_LOGOS_DEFAULT_DATA_WALLET = "{\"Wallet\":{\"cardLogoUrl\":\"\",\"cardLogoUrlUltra\":\"\",\"cardVisibility\":true,\"headerLogoUrl\":\"\",\"headerLogoUrlUltra\":\"\",\"headerVisibility\":true}}";
    public static final BankPPSMtPPSGTMHelper INSTANCE = new BankPPSMtPPSGTMHelper();
    private static final String GTM_KEY_SHARE_DEEPLINK_URL = "bank_pps_mt_share_deeplink_url";
    private static final String GTM_KEY_SHARE_TEXT_AMOUNT = "bank_pps_mt_share_text_amount";
    private static final String GTM_POST_TXN_MAX_ANIMATION_TIME = "bank_pps_maxTimeShowAnimation";
    private static final String GTM_POST_TXN_ANIMATION_DURATION = "bank_pps_post_txn_animation_duration";
    private static final String GTM_POST_TXN_ANIMATION_START_DELAY = "bank_pps_post_txn_animation_start_delay";
    private static final String GTM_POST_TXN_HELP_VISIBILITY = zkhTrzmEWKTQ.IHBSwGwcXSo;
    private static final String BANK_ICON__DEFAULT_URL = "https://static.paytmbank.com/upi/images/bank-logo";
    private static final String BANK_PAYMENT_SUCCESS_DEFAULT_AUDIO_FILE_URL = BankPPSFileDownloadUtils.PAYMENT_SUCCESS_AUDIO_FILE_URL;
    private static final String BANK_PAYMENT_GREEN_BG_URL = BankPPSFileDownloadUtils.PAYMENT_SUCCESS_GREEN_BG_URL;
    private static final String BANK_PAYMENT_FULL_ANIM_URL = BankPPSFileDownloadUtils.PAYMENT_SUCCESS_FULL_ANIM_URL;
    private static final String GTM_POST_TXN_CASHBACK_ANIMATION_DURATION = "bank_pps_post_txn_cashback_animation_duration";
    private static final String GTM_POST_TXN_CASHBACK_ANIMATION_START_DELAY = "bank_pps_post_txn_cashback_animation_start_delay";
    private static final String GTM_POST_TXN_CASHBACK_ANIMATION_TRANSALATION_Y = "bank_pps_post_txn_cashback_animation_translation_y";
    private static final String GTM_POST_TXN_ANIMATION_TRANSALATION_Y = "bank_pps_post_txn_animation_translation_y";
    private static final String GTM_POST_TXN_LOGO_ANIMATION_DURATION = "bank_pps_post_txn_primary_card_logo_animation_duration";
    private static final String GTM_POST_TXN_LOGO_ANIMATION_ENABLED = "bank_pps_post_txn_primary_card_logo_animation_enabled";
    private static final String GTM_POST_TXN_LOGO_ANIMATION_DELAY = "bank_pps_post_txn_primary_card_logo_animation_delay";

    private BankPPSMtPPSGTMHelper() {
    }

    private final boolean getBoolean(String key, boolean defaulValue) {
        BankPPSIPPSListener ppsListener = BankPpsAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.getBooleanFromGTM(key, defaulValue);
        }
        return false;
    }

    private final int getInt(String key) {
        BankPPSIPPSListener ppsListener = BankPpsAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.getIntFromGTM(key);
        }
        return 0;
    }

    private final int getIntWithDefault(String key, int defaultValue) {
        BankPPSIPPSListener ppsListener = BankPpsAppCommunicator.getPpsListener();
        if (ppsListener != null) {
            return ppsListener.getIntFromGTM(key, defaultValue);
        }
        return 0;
    }

    public final String getInstrumentationLogosVisiblityForP2M() {
        return getString("bank_pps_post_txn_instrumentation_visibility_p2m_v2", GTM_LOGOS_DEFAULT_DATA_P2M);
    }

    public final String getInstrumentationLogosVisiblityForP2P() {
        return getString("bank_pps_post_txn_instrumentation_visibility_p2p_v2", GTM_LOGOS_DEFAULT_DATA_P2P);
    }

    public final String getInstrumentationLogosVisiblityForWallet() {
        return getString("bank_pps_post_txn_instrumentation_visibility_wallet_v2", GTM_LOGOS_DEFAULT_DATA_WALLET);
    }

    public final int getMaxAnimationTime() {
        return getIntWithDefault(GTM_POST_TXN_MAX_ANIMATION_TIME, 5000);
    }

    public final boolean getPPSRedirectionToHomeEnabledForDataIsNull() {
        return getBoolean("bank_pps_gtm_enable_home_redirection_for_null", false);
    }

    public final String getPaymentSuccessAudioFile() {
        return getString("bank_pps_payment_success_audio_file_url", BANK_PAYMENT_SUCCESS_DEFAULT_AUDIO_FILE_URL);
    }

    public final String getPaymentSuccessFullAnimUrl() {
        return getString("bank_pps_payment_success_full_anim_url", BANK_PAYMENT_FULL_ANIM_URL);
    }

    public final String getPaymentSuccessGreenBgUrl() {
        return getString("bank_pps_payment_success_green_bg_url", BANK_PAYMENT_GREEN_BG_URL);
    }

    public final int getPostTxnAnimationCashBackAStartDelay() {
        return getInt(GTM_POST_TXN_CASHBACK_ANIMATION_START_DELAY);
    }

    public final int getPostTxnAnimationCashBackTranslationY() {
        return getInt(GTM_POST_TXN_CASHBACK_ANIMATION_TRANSALATION_Y);
    }

    public final int getPostTxnAnimationDuration() {
        int intWithDefault = getIntWithDefault(GTM_POST_TXN_ANIMATION_DURATION, 1000);
        Integer numValueOf = Integer.valueOf(intWithDefault);
        if (intWithDefault <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 1000;
    }

    public final int getPostTxnAnimationStartDelay() {
        int intWithDefault = getIntWithDefault(GTM_POST_TXN_ANIMATION_START_DELAY, 5000);
        Integer numValueOf = Integer.valueOf(intWithDefault);
        if (intWithDefault <= 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return 5000;
    }

    public final int getPostTxnAnimationTranslationY() {
        return getIntWithDefault(GTM_POST_TXN_ANIMATION_TRANSALATION_Y, 100);
    }

    public final int getPostTxnCashBackAnimationDuration() {
        return getInt(GTM_POST_TXN_CASHBACK_ANIMATION_DURATION);
    }

    public final boolean getPostTxnHelpVisibility() {
        return getBoolean(GTM_POST_TXN_HELP_VISIBILITY, true);
    }

    public final boolean getPostTxnPrimaryCardLogoAnimateEnabled() {
        return getBoolean(GTM_POST_TXN_LOGO_ANIMATION_ENABLED, false);
    }

    public final int getPostTxnPrimaryCardLogoAnimationDelay() {
        return getInt(GTM_POST_TXN_LOGO_ANIMATION_DELAY);
    }

    public final int getPostTxnPrimaryCardLogoAnimationDuration() {
        return getInt(GTM_POST_TXN_LOGO_ANIMATION_DURATION);
    }

    public final boolean getPostTxnProcessingLogosPositionBelowPaymentCard() {
        return getBoolean("bank_pps_payment_processing_logos_position_below_payment_card", false);
    }

    public final String getPostTxnProcessingLogosVisibility() {
        return getString("bank_pps_payment_processing_logos_visibility", "{\"data\": [{\"logo\": \"pci_dss\",\"value\": true}, {\"logo\": \"upi\",\"value\": true}, {\"logo\": \"iso\",\"value\": true}]}");
    }

    public final String getPostTxnSFContainerVisibility() {
        return getString("bank_pps_sf_containers_visibility", "{\"data\": [{\"status\": \"Success\",\"value\": true},{\"status\": \"Failure\",\"value\": true},{\"status\": \"Pending\",\"value\": true},{\"status\": \"Deemed\",\"value\": true},{\"status\": \"Processing\",\"value\": false}]}");
    }

    public final String getProcessingBottomThemeUrl() {
        return getString("bank_pps_post_txn_processing_screen_bottom_theme_url_path");
    }

    public final String getShareDeeplinkUrl() {
        return getString(GTM_KEY_SHARE_DEEPLINK_URL, "https://p.paytmbank.me/xCTH/upi");
    }

    public final String getShareDeeplinkUrlForPaytmUsers() {
        return getString("bank_pps_mt_share_deeplink_url_for_paytm_users", "https://m.paytmbank.me/passbook_landing");
    }

    public final String getShareTextAmount() {
        return getString(GTM_KEY_SHARE_TEXT_AMOUNT, "200");
    }

    public final int getShowFullScreenSuccessAnimationTranslateFromProgress() {
        int intWithDefault = getIntWithDefault("bank_pps_show_full_screen_success_translate_from_progress", 68);
        if (intWithDefault > 0) {
            return intWithDefault;
        }
        return 68;
    }

    public final String getString(String key) {
        String stringFromGTM;
        Intrinsics.checkNotNullParameter(key, "key");
        BankPPSIPPSListener ppsListener = BankPpsAppCommunicator.getPpsListener();
        return (ppsListener == null || (stringFromGTM = ppsListener.getStringFromGTM(key)) == null) ? "" : stringFromGTM;
    }

    public final String getUpiBankLogoUrl() {
        String stringFromGTM;
        BankPPSIPPSListener ppsListener = BankPpsAppCommunicator.getPpsListener();
        return (ppsListener == null || (stringFromGTM = ppsListener.getStringFromGTM("bank_pps_upi_bank_logo_url", BANK_ICON__DEFAULT_URL)) == null) ? BANK_ICON__DEFAULT_URL : stringFromGTM;
    }

    public final boolean isProcessingBottomThemeEnabled() {
        return getBoolean("bank_pps_post_txn_bottom_screen_theme_enabled", false);
    }

    public final boolean shouldSendHawkEyeEvent() {
        return getBoolean("bank_pps_send_hawk_eye_event_pps_sdk", true);
    }

    public final boolean showLogoPostPostPaymentScreen() {
        return getBoolean("bank_pps_show_upi_logo_post_payment_screen", true);
    }

    private final String getString(String key, String defaultValue) {
        String stringFromGTM;
        BankPPSIPPSListener ppsListener = BankPpsAppCommunicator.getPpsListener();
        return (ppsListener == null || (stringFromGTM = ppsListener.getStringFromGTM(key, defaultValue)) == null) ? "" : stringFromGTM;
    }
}
