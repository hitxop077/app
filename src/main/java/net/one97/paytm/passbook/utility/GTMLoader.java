package net.one97.paytm.passbook.utility;

import Hg.LightDarkModel;
import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.paytm.sprint.sdk.SprintConfig;
import com.paytmbank.walletnew.passbook.utility.CJRConstants;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.passbook.config.AutoRefreshConfig;
import net.one97.paytm.passbook.config.DownloadStatementConfig;
import net.one97.paytm.passbook.uthdetails.FeedbackCTA;
import net.one97.paytm.passbook.uthdetails.FeedbackDetail;
import net.one97.paytm.passbook.uthlisting.data.model.CacheDeleteConfig;
import net.one97.storefront.utils.SFConstants;
import p202gi.Memory;
import p202gi.Range;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class GTMLoader {
    public static final GTMLoader eszJ2B0a = new GTMLoader();

    public static /* synthetic */ String ydGaB1bU(GTMLoader gTMLoader, String str, String str2, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        return gTMLoader.sgXstV(str, str2);
    }

    public final String aB0u11() {
        return sgXstV("passbook_postpaidActiveLogo", aXYSYCVY("https://pwebassets.paytm.com/ocl-upi/upi/images/bank-logo/175049_postpaid.png", "https://pwebassets.paytm.com/ocl-upi/upi/images/bank-logo/175049_postpaid.png"));
    }

    public final boolean aJzbOa5L() {
        return q1ORKN("passbook_isLocationPermissionTransactionCtaEnabled", true);
    }

    public final String aNB31q() {
        return pjLCAo("passbook_listApiForChat", "https://upi.paytm.com/pth/ext/chat/v4/listing");
    }

    public final String aXYSYCVY(String str, String str2) {
        return StringsKt.trimIndent("\n        {\n          \"lightModeValue\": \"" + str + "\",\n          \"darkModeValue\": \"" + str2 + "\"\n        }\n    ");
    }

    public final boolean aaT6EaG() {
        return q1ORKN("getUthMetadataActiveSearchValue", true);
    }

    public final boolean ahxwvx7() {
        return q1ORKN("passbook_cst_deeplink_enabled_pth", true);
    }

    public final String ajI4U() {
        return pjLCAo("passbook_toolbar_click_deeplink", "");
    }

    public final int akPTh9t() {
        return myMyVU("passbookDelayTimeDeltaApi", 1000);
    }

    public final String asrpyB() {
        return pjLCAo("passbook_landing_banner_url", "https://storefront.paytm.com/v2/h/passbook-home");
    }

    public final int ax4dV() {
        return myMyVU("passbook_landing_banner_position_v2", -1);
    }

    public final boolean b1ka9() {
        return q1ORKN("passbook_txn_diff_log_enabled", true);
    }

    public final int bJd1xA() {
        return myMyVU("passbook_searchAPICooldownTime", 0);
    }

    public final int bYzRfh() {
        return myMyVU("passbook_tag_detail_info_reminder_minutes", 10080);
    }

    public final int baBvqf() {
        return myMyVU("passbookPageSizeForCache", 8);
    }

    public final String bbHLTg0() {
        return pjLCAo("passbook_UpiPbSettingsDeeplink", "paytmmp://upi_landing?source=%2Fupi_passbook&flowName=upi_passbook_settings");
    }

    public final String bsO5Vo() {
        return pjLCAo("passbook_deeplinkNoTransaction", "paytmmp://mini-app?aId=ea138d54553442149d159a00a05ff92b&data=eyJzcGFyYW1zIjp7InBheXRtU2hvd1RpdGxlQmFyIjpmYWxzZSwibG9hZGVyX29wYXF1ZW5lc3MiOjAsInBob2VuaXhQb3B1cCI6dHJ1ZSwicmVuZGVyV2l0aGluU2FmZUFyZWEiOmZhbHNlfSwicGFyYW1zIjoiP29mZmVyX3RhZz1PQl9SQ18xNE9DVCZzZk5hbWU9b2ItcmVkLWNhcnBldCZ1dG1fc291cmNlPXBhc3Nib29rIiwicGF0aCI6Ii9oNWdyb3d0aC92MS9pbmRleC5odG1sIy9yZWQtY2FycGV0In0=");
    }

    public final String bzHsCEa() {
        return pjLCAo("passbook_pps_flow_whitelisted_vertical", "TPAP_MONEYTRANSFER");
    }

    public final int c1pvtY() {
        return myMyVU("passbookDefaultTimeout", 60000);
    }

    public final boolean c8t6q() {
        return q1ORKN("passbook_isTagRippleEffectEnabled", true);
    }

    public final boolean cNOKsX() {
        return q1ORKN("pbUTHToolbarAnimationEnabled", false);
    }

    public final String cS1hSU() {
        return RNKsLmd.eszJ2B0a.baBvqf("passbook_pthMetadataApiV4", "https://upi.paytm.com/pth/ext/v4/metaData");
    }

    public final boolean cSLNcU() {
        return q1ORKN("passbook_is_sticky_search_cta_enabled", true);
    }

    public final long cSo0B() {
        return net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getIntFromGTM("passbook_scratch_card_request_time", 300);
    }

    public final String ceTXybVl() {
        return pjLCAo("passbook_userTagSummaryApiV2", "https://upi.paytm.com/pth/ext/v2/tag/getUserTagsSummary");
    }

    public final String cn2fu() {
        return pjLCAo("passbook_singleApiUrlV2", "https://upi.paytm.com/passbook-accounts/ext/v2/instruments");
    }

    public final String d3penA() {
        return pjLCAo("passbook_hide_receive_money_option_ifsc_list", p497q7.SFMiYa.PAYTM_IFSC);
    }

    public final int dQccS3() {
        return myMyVU("uth_mapperSeeding_android_timeInterval", 1440);
    }

    public final boolean dSqtT() {
        return q1ORKN("passbook_transform_upi_ids_enabled_for_filters", true);
    }

    public final String dUI84() {
        return sgXstV("passbook_addUpiCreditAccountLogoV4", aXYSYCVY("https://tpap-logo.paytm.com/passbook/singleAPIlogos/images/add_rupay_updated.png", "https://tpap-logo.paytm.com/passbook/singleAPIlogos/images/add_rupay_updated.png"));
    }

    public final String dhljW() {
        return sgXstV("passbook_roll_hide_anim", aXYSYCVY("https://tpap-logo.paytm.com/passbook/app/Roll&Hide_Animation.json", "https://pwebassets.paytm.com/ocl-upi/uth/files/Scroll_DarkMode.lottie"));
    }

    public final String e0iijGfH() {
        return pjLCAo("passbook_tag_h5_search_deeplink", "paytmmp://mini-app?aId=7ee85e9b76c544f59ccc0c8b5fcdd655&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXRoIjoiLyMvcGIvdGFnIn0");
    }

    public final int e13FQ6() {
        return myMyVU("passbookTimeIntervalCrunchToHitReconApiInTminiusMinutes", 60);
    }

    public final boolean e6rmnLZn() {
        return q1ORKN("passbook_uthRefundDetailsEnabled", true);
    }

    public final boolean eGN7m5() {
        return q1ORKN("passbookApiTimeoutEnabled", true);
    }

    public final DownloadStatementConfig eImdmIyv() {
        Object downloadStatementConfig = new DownloadStatementConfig(Long.valueOf(SFConstants.SF_INFO_BAR_SWITCHING_DELAY), Long.valueOf(p497q7.SFMiYa.ANIM_VIEWPAGER_DELAY), 3, Boolean.FALSE, "");
        Object objGOqrBax = gOqrBax(new TypeToken<DownloadStatementConfig>() { // from class: net.one97.paytm.passbook.utility.GTMLoader$special$$inlined$getObjectElseDefault$default$1
        }, "passbook_upi_statement_config_Android_v2", "");
        if (objGOqrBax != null) {
            downloadStatementConfig = objGOqrBax;
        }
        return (DownloadStatementConfig) downloadStatementConfig;
    }

    public final String eLbhX59K() {
        return pjLCAo("passbook_addAcDeeplink", "paytmmp://upi?featuretype=bank_account_linking&source=Passbook&flowName=AddAccount&srcVal=Passbook");
    }

    public final String eS7gMnr() {
        String strPjLCAo = pjLCAo("passbook_UthDetailCtaOrderSection2", "");
        return TextUtils.isEmpty(strPjLCAo) ? "PAY_AGAIN,ORDER,CHAT" : strPjLCAo;
    }

    public final boolean eTQUrp() {
        return q1ORKN("passbook_download_statement_enabled", true);
    }

    public final boolean eeGvX4e() {
        return q1ORKN("passbook_isClearCacheEnabled", true);
    }

    public final String egsKh() {
        return pjLCAo("passbook_userTagSummaryApi", "https://upi.paytm.com/pth/ext/v1/tag/getUserTagsSummary");
    }

    public final String elpzZmY() {
        return pjLCAo("passbook_business_expense_tag_name", "💼 Business Expense");
    }

    public final boolean ewis9() {
        return q1ORKN("passbook_upiPthSearchEnabled", true);
    }

    public final String f4bPf() {
        return pjLCAo("passbook_hide_txn_audio_url_android_v3", "https://tpap-logo.paytm.com/passbook/app/Hide_Sound.mp3");
    }

    public final int fDw2PHn() {
        return myMyVU("passbook_tag_edit_max_age_days", 45);
    }

    public final int fIz14cTt() {
        return myMyVU("localTxnValidityInMinsForPPSToPassbookEventModel", 10080);
    }

    public final String fJF5ikJ() {
        return pjLCAo("passbook_tag_h5_search_deeplink_param", "&tag=");
    }

    public final String fk0tr() {
        return pjLCAo("passbook_getBudgetApi", "https://upi.paytm.com/pth/ext/v1/budget/getDetails");
    }

    public final String fxjjp3L() {
        return pjLCAo("passUpiSendMoneyDeeplinkV2", "paytmmp://cash_wallet?featuretype=money_transfer_bankaccount");
    }

    public final int g6RGH0() {
        return myMyVU("passbook_tag_detail_info_push_minutes", 1440);
    }

    public final int gA0EO() {
        return myMyVU("passbook_feature_reminder_minutes", 10080);
    }

    public final String gGesuy64() {
        return sgXstV("passbook_ripple_anim", aXYSYCVY("https://pwebassets.paytm.com/ocl-upi/uth/files/Optimized_Blue_Ripple_Circles.json", "https://pwebassets.paytm.com/ocl-upi/uth/files/Optimized_Blue_Ripple_Circles.json"));
    }

    public final Object gOqrBax(TypeToken typeToken, String str, String str2) {
        Object objM429constructorimpl;
        if (str2 == null) {
            str2 = "";
        }
        String strPjLCAo = pjLCAo(str, str2);
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(RNKsLmd.eszJ2B0a.zgyCN88q().fromJson(strPjLCAo, typeToken.getType()));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        if (Result.m435isFailureimpl(objM429constructorimpl)) {
            return null;
        }
        return objM429constructorimpl;
    }

    public final boolean gUh8W() {
        return q1ORKN("passbook_isAdEnabledOnUthDetails", true);
    }

    public final String gbFHS2() {
        return pjLCAo("passbook_rupee_debit_symbol", "- ");
    }

    public final String h50zL1N() {
        return pjLCAo("passbook_search_hidden_payments_deeplink", "paytmmp://cash_wallet?featuretype=cash_ledger&tab=hidden_txns&source=pb_home");
    }

    public final String hFmLjv() {
        return pjLCAo("passbook_set_cc_pin_deeplink", "paytmmp://upi?featuretype=resetPin&ac=accRefId&source=Passbook&flowName=SetPin");
    }

    public final boolean hLnhOuCL() {
        return q1ORKN("passbook_tag_details_tooltip_enabled", false);
    }

    public final String hOK23P5() {
        return sgXstV("passbook_spend_summary_header_anim", aXYSYCVY("https://pwebassets.paytm.com/ocl-upi/uth/files/MonthlyAiSpendSummary_Final.lottie", "https://pwebassets.paytm.com/ocl-upi/uth/files/SpendAnalyticsDarkM.lottie"));
    }

    public final String hOufK() {
        return RNKsLmd.eszJ2B0a.baBvqf("passbook_pthReconApi", "https://upi.paytm.com/pth/ext/v1/recon");
    }

    public final int hdY4U1I() {
        return myMyVU("pbUTHToolbarAnimationPlayCount", 1);
    }

    public final String hk3cm() {
        return pjLCAo("passbook_upiLinkedAcNameDelimiter", Ac.RFQ3AA8.GTM_CONSTANTS_SEPERATER);
    }

    public final String htsFy() {
        return sgXstV("passbook_hide_edu_anim", aXYSYCVY("https://pwebassets.paytm.com/ocl-upi/uth/files/HidePayment_Educational_LightM.lottie", "https://pwebassets.paytm.com/ocl-upi/uth/files/HidePayment__Educational_DarkM.lottie"));
    }

    public final String hykDcAq() {
        return pjLCAo("passbook_swipe_items_tag_details", "EDIT_TAG,PAY_AGAIN,HIDE");
    }

    public final String i8UtiT() {
        return pjLCAo("passbook_upiCreditLineRelinkDeeplink", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2UsInNob3dCYWNrQnV0dG9uIjpmYWxzZX0sInBhdGgiOiIvIy9tdC9jcmVkaXRsaW5lL2xhcCJ9");
    }

    public final String iH2Sq1o7() {
        return pjLCAo("passbook_swipe_items_v3", "EDIT_TAG,PAY_AGAIN,HIDE");
    }

    public final String iQJlO() {
        return pjLCAo("passbook_txnGetTagUrlV2", "https://upi.paytm.com/pth/ext/v2/tag/getTags");
    }

    public final boolean iQPti() {
        return q1ORKN("passbook_by_pass_auth_flow", false);
    }

    public final long iqeJCB() {
        return myMyVU("passbook_tooltip_auto_dismiss_ms", 3000);
    }

    public final String ivfTYNl() {
        return pjLCAo("passbook_addMoneyDeeplinkV2", "paytmmp://pay?pmsAccRefId=");
    }

    public final String ixFdeR() {
        return pjLCAo("passbook_successRespCodes", "0,00,0000");
    }

    public final boolean j7Fl83() {
        return q1ORKN("passbook_is_on_device_search_on", true);
    }

    public final boolean jAM6dcNA() {
        return q1ORKN("passbook_clear_data_v3_issue", true);
    }

    public final String jAMNa31d() {
        return pjLCAo("passbook_txn_banner_url", "");
    }

    public final boolean jG8vLKI() {
        return q1ORKN("passbook_fallback_use_display_bank_name", false);
    }

    public final int jNLC3lHE() {
        return myMyVU("passbook_ptl_query_default_limit", 10);
    }

    public final String jQ1un5PA() {
        return pjLCAo("passbook_spends_summary_banner_url", "");
    }

    public final boolean jcL6PiUV() {
        return q1ORKN("isDateEnabledInFilters", true);
    }

    public final int jdF33N() {
        return myMyVU("passbook_feature_push_minutes", 1440);
    }

    public final int jwHWK(String rolloutGTMKey) {
        Intrinsics.checkNotNullParameter(rolloutGTMKey, "rolloutGTMKey");
        return myMyVU(rolloutGTMKey, -1);
    }

    public final String k1RnCK1W() {
        return pjLCAo("pbPtrConfiguration", "");
    }

    public final String k3b39g5() {
        return pjLCAo("passbook_tagSummaryApi", "https://upi.paytm.com/pth/ext/v1/tag/tagSummary");
    }

    public final int k85yoboL() {
        return myMyVU("passbook_StorageThresholdForBackgroundCache", 200);
    }

    public final boolean kD6QDVn() {
        return q1ORKN("passbook_syncCacheAnalytics", true);
    }

    public final String kHUok5hr() {
        return pjLCAo("passbook_upiRelinkDeeplink", "paytmmp://upi_bank_link&srcVal=Passbook");
    }

    public final int kOOHmYh() {
        return myMyVU("passbook_pthCacheRolloutPercentage", 0);
    }

    public final boolean kYt7w() {
        return q1ORKN("passbookApiPulseEnabled", true);
    }

    public final String ksKCnVS() {
        return sgXstV("passbook_UpiPbFooterLogos_v2", aXYSYCVY("https://tpap-logo.paytm.com/uth/FL.png", "https://tpap-logo.paytm.com/uth/FLD.png"));
    }

    public final String kuaYnerb() {
        return pjLCAo("passbook_tagSummaryDeeplink", "paytmmp://cash_wallet?featuretype=cash_ledger&tab=tags_summary_details");
    }

    public final boolean kwniG() {
        return q1ORKN("passbook_blueTickVerifiedTooltipEnabled", true);
    }

    public final boolean l7N8t() {
        return q1ORKN("passbook_upi_powered_logo_enabled", true);
    }

    public final String lAA5v0F() {
        return pjLCAo("passbook_upiTxnListUrlV4", "https://upi.paytm.com/pth/ext/v4/upi/listing");
    }

    public final boolean lJEvO() {
        return q1ORKN("passbook_v3_txn_log_enabled", true);
    }

    public final boolean lLajV96G() {
        return q1ORKN("passbook_useCachedPaginationParamsForFilters", false);
    }

    public final String lRish() {
        return pjLCAo("passbook_uthDetailAdBannerUrlV2", "https://storefront.paytm.com/v2/h/passbook-detail-txn-page");
    }

    public final String leZeY() {
        String strPjLCAo = pjLCAo("passbookTransactionDetailCtaOrderBottom", "");
        return TextUtils.isEmpty(strPjLCAo) ? "LOCATION,HELP" : strPjLCAo;
    }

    public final boolean lfkSI() {
        return q1ORKN("isPPSOfflineDetailPageEnabled", true);
    }

    public final String m7KrVcu() {
        return pjLCAo("passbook_minDateEpochForCCTxns", "1727721000");
    }

    public final String m8rcW6() {
        return pjLCAo("passbook_uthTxnListUrlV4", "https://upi.paytm.com/pth/ext/v4/listing");
    }

    public final boolean m9CVKvQy() {
        return q1ORKN("is_tag_feature_enabled_v3", true);
    }

    public final String mK94T() {
        return pjLCAo("passbook_download_statement_deeplink", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2UsImxvYWRlcl9vcGFxdWVuZXNzIjowfSwicGFyYW1zIjoiP3NvdXJjZT1zZWFyY2ggcGFnZSIsInBhdGgiOiIvIy9wYi91cGktc3RhdGVtZW50In0=");
    }

    public final String mO2eijT() {
        return pjLCAo("passUpiReceiveMoneyDeeplink", "paytmmp://cash_wallet?featuretype=cash_ledger&tab=upi&showUpiDefaultBankAlert=true");
    }

    public final String mTWLV() {
        return pjLCAo("passbook_cst_deeplink_pth", "paytmmp://csttree?transactionId=%s&featuretype=cst_issue&isTxnDeeplink=1&cstentity=upi&client=paytm");
    }

    public final boolean mVdmkF() {
        return q1ORKN("passUPIPoweredIconEnabled", true);
    }

    public final boolean mVyDwN() {
        return q1ORKN("passbook_upiPassbookSettingsCtaEnabled", true);
    }

    public final boolean mam7B() {
        return q1ORKN("passToolbarShareEnabled", true);
    }

    public final boolean mbqfW() {
        return q1ORKN("passbook_invalidate_version_log_enabled", true);
    }

    public final String mdZSo() {
        return pjLCAo("passbook_upiCircleDeeplink", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXRoIjoiLyMvbXQvdXBpLWNpcmNsZSJ9&utm_source=passbook_accounts");
    }

    public final boolean mnnFu() {
        return q1ORKN("passbook_is_hawkeye_logging_enabled", true);
    }

    public final int mpAwBV() {
        return myMyVU("isMainFiltersVisibleCount", 0);
    }

    public final boolean mtvoSHYx() {
        return q1ORKN("passbook_offline_status_check_enabled", true);
    }

    public final int myMyVU(String str, int i10) {
        return net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getIntFromGTM(str, i10);
    }

    public final String n40GqHTQ() {
        return pjLCAo("passbook_upiCircleOnboardingDeeplink", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXRoIjoiLyMvbXQvdXBpLWNpcmNsZSJ9&utm_source=passbook");
    }

    public final String n84TFkA9() {
        return pjLCAo("passbook_dateTimeOutputFormatDetail", "hh:mm a, dd MMMM yyyy");
    }

    public final int nCkWf() {
        return myMyVU("passbook_tagBSHeightFactor", 75);
    }

    public final boolean nMgzJAb() {
        return q1ORKN("pbIsRightAnimationInSearchVisible", false);
    }

    public final String nTsRtF9(String whitelistedUsersKey) {
        Intrinsics.checkNotNullParameter(whitelistedUsersKey, "whitelistedUsersKey");
        return pjLCAo(whitelistedUsersKey, "");
    }

    public final int nZaGFW() {
        return myMyVU("passbook_get_recent_api_retry_counter", 1);
    }

    public final boolean nuVNgEgU() {
        return q1ORKN("passbook_fallback_show_add_money", false);
    }

    public final boolean nyeBEo() {
        return q1ORKN("passbook_edit_tag_recommended_first", false);
    }

    public final long o2Yc6s8() {
        return net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getIntFromGTM("passbook_cb_sc_fetch_delay", 0);
    }

    public final boolean o8XBpFs() {
        return q1ORKN("passbook_clear_offline_local_txns_enabled", false);
    }

    public final String oFBLnx7() {
        return pjLCAo("passbook_rupee_credit_symbol", "+ ");
    }

    public final String oG3PNj() {
        return pjLCAo("passbook_offline_status_response_codes", "T01");
    }

    public final AutoRefreshConfig oZ7qYn() {
        Object autoRefreshConfig = new AutoRefreshConfig(Boolean.TRUE, Long.valueOf(SprintConfig.DEFAULT_CACHE_TIMEOUT), 1000L);
        Object objGOqrBax = gOqrBax(new TypeToken<AutoRefreshConfig>() { // from class: net.one97.paytm.passbook.utility.GTMLoader$special$$inlined$getObjectElseDefault$default$2
        }, "passbook_auto_refresh_config", "");
        if (objGOqrBax != null) {
            autoRefreshConfig = objGOqrBax;
        }
        return (AutoRefreshConfig) autoRefreshConfig;
    }

    public final int oZuW0() {
        return myMyVU("passbook_searchAPIRetryCooldownLimit", SDKConstants.DEFAULT_TIMEOUT);
    }

    public final FeedbackDetail oqgjooY() {
        Boolean bool = Boolean.FALSE;
        Object lNd998w = new FeedbackDetail(2, 4, bool, CollectionsKt.listOf((Object[]) new FeedbackCTA[]{new FeedbackCTA("1F44D", Boolean.TRUE, "true"), new FeedbackCTA("1F44E", bool, SDKConstants.FALSE)}));
        Object objGOqrBax = gOqrBax(new TypeToken<FeedbackDetail>() { // from class: net.one97.paytm.passbook.utility.GTMLoader$special$$inlined$getObjectElseDefault$default$3
        }, "passbook_feedback_config_Android", "");
        if (objGOqrBax != null) {
            lNd998w = objGOqrBax;
        }
        return (FeedbackDetail) lNd998w;
    }

    public final String osx7Pl0E() {
        return pjLCAo("passbook_addUpiCreditAccountDeeplink", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2UsInNob3dCYWNrQnV0dG9uIjpmYWxzZX0sInBhdGgiOiIvIy9tdC9oNS1jYy1sYXAifQ==&invocation_source=Passbook");
    }

    public final boolean ouycaSm() {
        return q1ORKN("passbook_is_cross_sell_tab_view_disabled", true);
    }

    public final int owktvLvb() {
        return myMyVU("passbook_txn_banner_position", -1);
    }

    public final String oyaOvpOs() {
        return pjLCAo("passbook_configureBudgetApi", "https://upi.paytm.com/pth/ext/v1/budget/configure");
    }

    public final String p5ixf7A() {
        return pjLCAo("passbook_upiLiteDeeplink", "paytmmp://mini-app?aId=7ee85e9b76c544f59ccc0c8b5fcdd655&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZSwicGF5dG1DaGFuZ2VTdGF0dXNCYXJDb2xvciI6IiNjZWVjZmYiLCJzdGF0dXNCYXJTdHlsZSI6MX0sInBhdGgiOiIvIy9tdC91cGktbGl0ZS9iYW5rLXNlbGVjdGlvbiJ9");
    }

    public final boolean p9kPGd() {
        return q1ORKN("passbook_instrument_cache_enabled", true);
    }

    public final String pCNha() {
        return pjLCAo("passbookTransactionDetailCtaOrderSection3", "VIEW_UPI_LITE");
    }

    public final int pGHyP() {
        return myMyVU("passbook_pnInitialLoaderDelay", 500);
    }

    public final String pIeOLUO0() {
        return pjLCAo("passbook_txn_category", CJRConstants.PASS_PH_MONEY_RECEIVED);
    }

    public final boolean pOWyalWZ() {
        return q1ORKN("passbook_spend_summary_db_first_enabled", true);
    }

    public final String pRC4y() {
        return sgXstV("passbook_upiCircleLogo", aXYSYCVY("https://tpap-logo.paytm.com/passbook/singleAPIlogos/images/pocketmoney_logo_pb.png", "https://tpap-logo.paytm.com/passbook/singleAPIlogos/images/pocketmoney_logo_pb.png"));
    }

    public final String pXVfQS() {
        return pjLCAo("passbook_hide_unHide_ApiUrl", "https://upi.paytm.com/pth/ext/v1/toggleVisibility");
    }

    public final String pYrsb() {
        return sgXstV("passbook_upilite_logo", aXYSYCVY("https://tpap-logo.paytm.com/passbook/singleAPIlogos/images/upi_lite_updated.png", "https://tpap-logo.paytm.com/passbook/singleAPIlogos/images/upi_lite_updated.png"));
    }

    public final String pe41HzYS() {
        return pjLCAo("passbook_txnSaveTagsUrl", "https://upi.paytm.com/pth/ext/v1/tag/updateTags");
    }

    public final boolean pfHToxF() {
        return q1ORKN("passbook_cb_gratification_enabled", true);
    }

    public final String pjLCAo(String str, String str2) {
        return net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getStringFromGTM(str, str2);
    }

    public final String pv6OM() {
        return sgXstV("passbook_postpaidOnboardingLogoV4", aXYSYCVY("https://tpap-logo.paytm.com/passbook/singleAPIlogos/images/Postpaid_updated.png", "https://tpap-logo.paytm.com/passbook/singleAPIlogos/images/Postpaid_updated.png"));
    }

    public final String pwNLHN6() {
        return pjLCAo("passbook_search_download_statement_deeplink", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2UsImxvYWRlcl9vcGFxdWVuZXNzIjowfSwicGFyYW1zIjoiP3NvdXJjZT1zZWFyY2ggcGFnZSIsInBhdGgiOiIvIy9wYi91cGktc3RhdGVtZW50In0=");
    }

    public final boolean q1ORKN(String str, boolean z10) {
        return net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getBooleanFromGTM(str, z10);
    }

    public final String q621agW() {
        return pjLCAo("passbook_updateApiForChat", "https://upi.paytm.com/pth/ext/chat/v4/updates");
    }

    public final int qCP0O() {
        return myMyVU("passbook_reconIntervalInMinutes", 10080);
    }

    public final boolean qIyFhFZs() {
        return q1ORKN("passbook_is_uth_listing_api_call_active", true);
    }

    public final boolean qLLw0g() {
        return q1ORKN("passbook_bankQuickFilterEnabled", false);
    }

    public final String qTUhfZ() {
        return pjLCAo("passbookTransactionDetailCtaOrderSection1V2", "SPLIT_BILL,MANAGE_AUTOMATIC_PAYMENT,CONVERSION_DETAILS,MANAGE_UPI_CIRCLE");
    }

    public final String r1Qlf() {
        return pjLCAo("passbook_tags_congratulations_confetti_lottie_url", "https://pwebassets.paytm.com/ocl-upi/uth/files/Confetti_Masked.json");
    }

    public final String r5PETn(String rolloutGTMKey) {
        Intrinsics.checkNotNullParameter(rolloutGTMKey, "rolloutGTMKey");
        return pjLCAo(rolloutGTMKey, "");
    }

    public final boolean rCZ0V() {
        return q1ORKN("passbook_home_toolbar_bg_anim_enabled", false);
    }

    public final int rD35B() {
        return myMyVU("passbook_searchAPIRetryCooldownTime", SDKConstants.DEFAULT_TIMEOUT_15);
    }

    public final String rE2D9ww() {
        return sgXstV("passbook_zero_state_giftbox", aXYSYCVY("https://pwebassets.paytm.com/ocl-upi/uth/files/zero_state_giftbox.png", "https://pwebassets.paytm.com/ocl-upi/uth/files/zero_state_giftbox.png"));
    }

    public final boolean rFPiQv6() {
        return q1ORKN("isPPSOfflineDetailMaskingEnabled", true);
    }

    public final boolean rGuJugJ() {
        return q1ORKN("getUthMetadataActiveFiltersValue", true);
    }

    public final CacheDeleteConfig rJCQt16() {
        Object cacheDeleteConfig = new CacheDeleteConfig(new Memory(500.0d), new Range(1000, 1500), 10080);
        Object objGOqrBax = gOqrBax(new TypeToken<CacheDeleteConfig>() { // from class: net.one97.paytm.passbook.utility.GTMLoader$special$$inlined$getObjectElseDefault$default$4
        }, "passbook_cache_delete_config", "");
        if (objGOqrBax != null) {
            cacheDeleteConfig = objGOqrBax;
        }
        return (CacheDeleteConfig) cacheDeleteConfig;
    }

    public final boolean rJZoEBN() {
        return q1ORKN("isAccountsEnabledInFilters", true);
    }

    public final boolean rJf1uA1G() {
        return q1ORKN("passbook_transactionDetailCtaCheckBalance", true);
    }

    public final String rOicYIrx() {
        return RNKsLmd.eszJ2B0a.baBvqf("passbook_pthUpdatesApiV4", "https://upi.paytm.com/pth/ext/v4/updates");
    }

    public final boolean rjEcYLh() {
        return q1ORKN("passbook_isShowGoOnlineBadge", false);
    }

    public final int rjljd6i() {
        return myMyVU("passbook_average_cache_process_time", 5000);
    }

    public final boolean roOlr() {
        return q1ORKN(CJRConstants.PASS_PICTURE_FROM_COMS_ANDROID, true);
    }

    public final int rrOpSI() {
        return myMyVU("passbook_getMinUthDetailScreenLandingCountForTagsAnimation", 5);
    }

    public final String rtsRj() {
        return pjLCAo("passbook_clicking_coin_audio_url_v2", "");
    }

    public final String rxiMtKDl() {
        return pjLCAo("passbook_investment_tag_name", "🪙 Investment");
    }

    public final int sMxPLer() {
        return myMyVU("passbook_defaultPageSizeForChat", 2);
    }

    public final p080ch.MY3jR sVizei() {
        Object mY3jR = new p080ch.MY3jR("1", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2UsInBob2VuaXhQb3B1cCI6dHJ1ZSwibG9hZGVyX29wYXF1ZW5lc3MiOjAsInJlbmRlcldpdGhpblNhZmVBcmVhIjpmYWxzZX0sInBhcmFtcyI6Ij9pc3RiZz10cnVlIiwicGF0aCI6Ii8jL210L3VwaS1tYXBwZXItbW9kYWwifQ==&utm_source=passbook", "https://tpap-logo.paytm.com/passbook/app/mapper_widget.png");
        Object objGOqrBax = gOqrBax(new TypeToken<p080ch.MY3jR>() { // from class: net.one97.paytm.passbook.utility.GTMLoader$special$$inlined$getObjectElseDefault$default$5
        }, "uth_mapperSeeding_info_config", "");
        if (objGOqrBax != null) {
            mY3jR = objGOqrBax;
        }
        return (p080ch.MY3jR) mY3jR;
    }

    public final String sgCXktTD() {
        return pjLCAo("passbook_postpaidOnboardingDeeplink", "paytmmp://mini-app?aId=f3fa36bde9af49cfb8d4adc8f1738bab&data=ewogICJwYXRoIjogIi9sZW5kaW5nLWxvYy9pbmRleC5odG1sIiwKICAicGFyYW1zIjogIj9wcm9kdWN0VHlwZT1sb2MiLAogInNwYXJhbXMiOiB7CiAgICAic2hvd1RpdGxlQmFyIjogZmFsc2UsCiAgICAiY2FuUHVsbERvd24iOiBmYWxzZQogIH0KfQ==&utm_source=Balance&HistoryPPYourAccountSquare&utm_medium=Balance&History&utm_campaign=Balance&HistoryPPYourAccountSquare_PP_ACQ");
    }

    public final String sgXstV(String gtmKey, String defaultValue) {
        Object objM429constructorimpl;
        Object objM429constructorimpl2;
        Intrinsics.checkNotNullParameter(gtmKey, "gtmKey");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(pjLCAo(gtmKey, defaultValue));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM429constructorimpl = Result.m429constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl);
        Object obj = defaultValue;
        if (!Result.m435isFailureimpl(objM429constructorimpl)) {
            obj = objM429constructorimpl;
        }
        try {
            objM429constructorimpl2 = Result.m429constructorimpl((LightDarkModel) Ph.LNd998w.osx7Pl0E().fromJson((String) obj, new TypeToken<LightDarkModel>() { // from class: net.one97.paytm.passbook.utility.GTMLoader$getLightOrDarkUrlFromGTM$type$1
            }.getType()));
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            objM429constructorimpl2 = Result.m429constructorimpl(ResultKt.createFailure(th3));
        }
        Result.m432exceptionOrNullimpl(objM429constructorimpl2);
        String lightModeValue = null;
        if (Result.m435isFailureimpl(objM429constructorimpl2)) {
            objM429constructorimpl2 = null;
        }
        LightDarkModel sFMiYa = (LightDarkModel) objM429constructorimpl2;
        if (BgOcqi.eszJ2B0a.osx7Pl0E()) {
            if (sFMiYa != null) {
                lightModeValue = sFMiYa.getDarkModeValue();
            }
        } else if (sFMiYa != null) {
            lightModeValue = sFMiYa.getLightModeValue();
        }
        return lightModeValue == null ? "" : lightModeValue;
    }

    public final boolean sgsBv() {
        return q1ORKN("passbook_uthDetailIdsSingleLineEnabled", true);
    }

    public final boolean sjlceay() {
        return q1ORKN("passbook_is_tag_h5_search_enabled", true);
    }

    public final boolean smw6jwGK() {
        return q1ORKN("passbook_upiPthFilterEnabled", true);
    }

    public final boolean supclA() {
        return q1ORKN("passbookShowAnimation", true);
    }

    public final String sxIF4R1() {
        return pjLCAo("passbook_search_orders_bookings_deeplink", "paytmmp://cash_wallet?featuretype=passbook&tab=passbook_search_filter&verticalName=Gift%20Cards%20%26%20Deals%2CTravel%2CMovies%20%26%20Events%2CRecharges%20%26%20Bill%20Payments%2CPaytm%20Stores%2CInsurance%2CPaytm%20Gold%2CShopping");
    }

    public final String t6NhO2() {
        return pjLCAo("passbook_upiPassbookAdBannerUrl", "https://storefront.paytm.com/v2/h/upi-passbook-ad");
    }

    public final int tF6en9aP() {
        return myMyVU("passbook_total_worker_time", 300000);
    }

    public final String tLvuDX9() {
        return pjLCAo("passbook_transactionDetailTimelineCta", "CHECK_BALANCE,SET_MPIN,RESET_MPIN");
    }

    public final String tV9jQB5() {
        return pjLCAo("passbook_search_monthly_spend_deeplink", "paytmmp://cash_wallet?featuretype=cash_ledger&tab=user_tags_summary&source=pb_home");
    }

    public final String u4hrVG5i() {
        return pjLCAo("passbook_postpaidActiveDeeplink", "paytmmp://mini-app?aId=f3fa36bde9af49cfb8d4adc8f1738bab&data=ewogICJwYXRoIjogIi9sZW5kaW5nLWxvYy9pbmRleC5odG1sIiwKICAicGFyYW1zIjogIj9wcm9kdWN0VHlwZT1sb2MiLAogInNwYXJhbXMiOiB7CiAgICAic2hvd1RpdGxlQmFyIjogZmFsc2UsCiAgICAiY2FuUHVsbERvd24iOiBmYWxzZQogIH0KfQ==&utm_source=Balance&HistoryPPYourAccountSquare&utm_medium=Balance&History&utm_campaign=Balance&HistoryPPYourAccountSquare_PP_Spends");
    }

    public final boolean uGNMI() {
        return q1ORKN("passbook_chat_profile_on_uth_enabled_v2", true);
    }

    public final String uTIfLNK0() {
        return pjLCAo("passbook_budget_congratulations_confetti_lottie_url", "https://pwebassets.paytm.com/ocl-upi/uth/files/Confetti_Masked.json");
    }

    public final String uYRSwDm() {
        return pjLCAo("passbook_budget_reminder_banner_url", "");
    }

    public final String ueK9oLv() {
        return sgXstV("passbook_upiCircleOnboardingLogoV4", aXYSYCVY("https://tpap-logo.paytm.com/passbook/singleAPIlogos/images/setup_pocketmoney_updated.png", "https://tpap-logo.paytm.com/passbook/singleAPIlogos/images/setup_pocketmoney_updated.png"));
    }

    public final boolean um2Aw() {
        return q1ORKN("pbIsAdEnabledOnUpiPassbook", true);
    }

    public final String vBYu1() {
        return pjLCAo("passbook_pthDetailsApi", "https://upi.paytm.com/pth/ext/v3");
    }

    public final String vY04b() {
        return pjLCAo("passbook_upiCreditCardRelinkDeeplink", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2UsInNob3dCYWNrQnV0dG9uIjpmYWxzZX0sInBhdGgiOiIvIy9tdC9oNS1jYy1sYXAifQ==");
    }

    public final String vZ7b2() {
        return pjLCAo("passbook_upiHelpDeeplink", "paytmmp://cst_flow?featuretype=vertical_detail&verticalId=5");
    }

    public final String vtWRdB6() {
        return pjLCAo("passbook_uthHistoryListingBackgroundcURLV4", "https://upi.paytm.com/pth-v2/pth/ext/v4/bg/listing");
    }

    public final int wZvYQ() {
        return myMyVU("passbook_checkBalanceEducationDisplayCount", 1);
    }

    public final boolean wbdsoq() {
        return q1ORKN("passbook_isSearchFiltersV2Enabled", true);
    }

    public final String wsnPLH() {
        return pjLCAo("passbook_upiCCTxnListUrlV4", "https://upi.paytm.com/pth/ext/v4/upi_cc/listing");
    }

    public final String wtGiK9b() {
        return net.one97.paytm.passbook.AAnYcst.aXYSYCVY().getStringFromGTM("passbook_edu_widget_priority_v2", "txn_swipe_item,monthly_spend,three_dot_menu");
    }

    public final int wzitIAJ8() {
        return myMyVU("passbook_clickable_auto_dismiss_duration", 6000);
    }

    public final int xAepMXB() {
        return myMyVU("getSearchMinimumTypedCharacterValue", 4);
    }

    public final String xaBTL6e() {
        return pjLCAo("passbook_UpiPbDefaultBankStripDeeplink", "paytmmp://upi_landing?source=%2Fupi_passbook&flowName=upi_passbook_default_bank");
    }

    public final boolean xh7Miikf() {
        return q1ORKN("passbook_fallback_show_primary_tag", false);
    }

    public final int xtDvlagA() {
        return myMyVU("passbook_tag_min_count_show_tap_payment", 5);
    }

    public final boolean xtQACAHT() {
        return q1ORKN("passbook_is_on_device_filter_on", true);
    }

    public final boolean yFlnvGrD() {
        return q1ORKN("passbook_toolbar_click_enabled", true);
    }

    public final long yRR2N() {
        return myMyVU("passbook_tooltip_delay_ms", 1000);
    }

    public final int yRhi0ouT() {
        return myMyVU("passbookTxnAnimationGap", 5);
    }

    public final int yeAakhkZ() {
        return myMyVU("passbook_syncCacheAnalyticsReEmitDelaySeconds", p497q7.SFMiYa.SMS_UPLOAD_FREQUENCY);
    }

    public final boolean ygu2r() {
        return q1ORKN("passbook_isLoginCustIDLogEnabled", true);
    }

    public final String yiLiUsMh() {
        return pjLCAo("passbook_no_budget_response_codes", "4101");
    }

    public final boolean ytuWpJ() {
        return q1ORKN("passbook_offline_pending_count_pulse_enabled", true);
    }

    public final boolean ywA25jds() {
        return q1ORKN("passbook_uthOriginalDetailsEnabled", true);
    }

    public final boolean yxejkub() {
        return q1ORKN("passbook_set_cc_pin_deeplink", false);
    }

    public final String z3luKc() {
        return sgXstV("passbook_powered_by_upi_logo_v2", aXYSYCVY("https://tpap-logo.paytm.com/uth/images/category-logo/ultra_powered_by_UPI.png", "https://tpap-logo.paytm.com/uth/images/category-logo/ultra_powered_by_UPI.png"));
    }

    public final String zDWsfFRp() {
        return sgXstV("passbook_addAccountLogoV4", aXYSYCVY("https://tpap-logo.paytm.com/passbook/singleAPIlogos/images/add_bank_updated.png", "https://tpap-logo.paytm.com/passbook/singleAPIlogos/images/add_bank_updated.png"));
    }

    public final int zPJpxWz() {
        return myMyVU("passbook_getBackToTopCtaPosition", 20);
    }

    public final String zY0gbzI() {
        return sgXstV("passbook_UpiPbReceiveMoneyDeeplink", aXYSYCVY("paytmmp://profile_card", "paytmmp://profile_card?storefront_ui_type=dark"));
    }

    public final boolean zgyCN88q() {
        return q1ORKN("passbook_is_upi_order_logic_enabled", true);
    }

    public final int zlPyDfl() {
        return myMyVU("passbookRetryCountForDeltaApi", 3);
    }

    public final String znIff() {
        return pjLCAo("passUpiPersonalLoan", "paytmmp://personal-loan?utm_source=PL_Banner&utm_medium=PL_dailybanner_UPI_Passbook&utm_campaign=PL_12012022_UPI_Passbook_Page");
    }

    public final boolean zqwV0() {
        return q1ORKN("passbook_consolidated_tags_enabled", true);
    }
}
