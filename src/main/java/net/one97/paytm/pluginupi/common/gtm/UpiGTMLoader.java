package net.one97.paytm.pluginupi.common.gtm;

import X7.bmQ.LXsi;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.google.android.exoplayer2.WRf.SMGb;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.paytm.android.pd.tomobilenew.reminders.ui.screen.composables.Yul.fsCaRAQgJwKsm;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.utils.ECK8f;
import net.one97.paytm.pluginupi.common.utils.O0DWnU;
import net.one97.paytm.pluginupi.selectbank.data.models.UpiPluginLogoDisplayInfo;
import p497q7.SFMiYa;
import p746yj.Qq2TyU2J;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes2.dex */
public class UpiGTMLoader {
    public Qq2TyU2J.MY3jR eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes6.dex */
    public static class MY3jR {
        public static final UpiGTMLoader eszJ2B0a = new UpiGTMLoader();
    }

    public static void cD2sVQK() {
        pv6OM();
    }

    public static UpiGTMLoader pv6OM() {
        return MY3jR.eszJ2B0a;
    }

    public int aB0u11() {
        return e13FQ6("upi_plugin_keys_bank_ifsc_list_count", 8);
    }

    public String aJzbOa5L() {
        return ajI4U("upi_plugin_cashback_base_url", ldrPnFf5() ? "https://upicashback-staging.paytm.com/" : "https://upicashback.paytm.com/");
    }

    public String aNB31q() {
        return ajI4U("combination_merchant_url", ldrPnFf5() ? "https://api-staging.paytm.com/combination/merchant/ext/v1/instruments" : "https://upi.paytm.com/combination/merchant/ext/v1/instruments");
    }

    public String aVvcBYIN() {
        return ajI4U("upi_plugin_account_provider_url", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/fetch/account-providers" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/fetch/account-providers");
    }

    public String aXYSYCVY() {
        return ajI4U("bio_auth_err_code_to_mpin_v2", "");
    }

    public String aaT6EaG() {
        return yRhi0ouT("upi_mandate_scheduled_list", "upi/ext/gateway/v1/mandate/scheduled");
    }

    public boolean adXMZ() {
        return qCP0O("auth_acsblty", false);
    }

    public String ahGz5t() {
        return ajI4U("upi_plugin_delete_bank_account_url", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/delete-bank-account" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/delete-bank-account");
    }

    public String ahxwvx7() {
        return ajI4U("upi_plugin_check_balance_status_url", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/bal-inq/check/status" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/bal-inq/check/status");
    }

    public final String ajI4U(String str, String str2) {
        String strQLLw0g = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.aXYSYCVY().qLLw0g(str, str2);
        return !TextUtils.isEmpty(strQLLw0g) ? strQLLw0g : str2;
    }

    public Boolean akPTh9t() {
        return Boolean.valueOf(qCP0O("upi_check_debit_card_pin_reset", false));
    }

    public String asrpyB() {
        String strAjI4U = ajI4U("mt_contextual_pay_intent_h5_page_url", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2UsIkFDVElWSVRZX0ZPUldBUkRfUkVTVUxUIjp0cnVlLCJGT1JXQVJEX0NPTlRFWFRfRk9SX05FV19UQVNLIjp0cnVlfSwicGFyYW1zIjoiP2VuY29kZWRfZGF0YT0iLCJwYXRoIjoiLyMvbXQvY29udGV4dHVhbC1lbWkvZGV0YWlscyJ9");
        if (strAjI4U == null || strAjI4U.trim().isEmpty()) {
            return null;
        }
        return strAjI4U + "&method=intent&encoded_data=";
    }

    public void aunfN(Qq2TyU2J.MY3jR mY3jR) {
        this.eszJ2B0a = mY3jR;
    }

    public boolean ax4dV() {
        return qCP0O("upi_h5_lap_master_flag_v2", false);
    }

    public String b1ka9() {
        return cSLNcU() + ajI4U("upi_lite_sync_url_path_tpap", "upi/ext/txn/lite/v2/sync");
    }

    public boolean bBHqyf() {
        return qCP0O("upi_plugin_gtm_mapper_seeding_enable_master", false);
    }

    public String bJd1xA() {
        return ajI4U("gtm_key_mt_lite_balance_config", "{\"rangeList\":[{\"range\":\"0-1\",\"lowerLimit\":0,\"upperLimit\":0.99,\"definition\":\"too low\"},{\"range\":\"1-10\",\"lowerLimit\":1,\"upperLimit\":9.99,\"definition\":\"very very low\"},{\"range\":\"10-50\",\"lowerLimit\":10,\"upperLimit\":49.99,\"definition\":\"very low\"},{\"range\":\"50-100\",\"lowerLimit\":50,\"upperLimit\":99.99,\"definition\":\"low\"},{\"range\":\"100-200\",\"lowerLimit\":100,\"upperLimit\":199.99,\"definition\":\"less adequate\"},{\"range\":\"200-500\",\"lowerLimit\":200,\"upperLimit\":499.99,\"definition\":\"adequate\"},{\"range\":\"500-1000\",\"lowerLimit\":500,\"upperLimit\":999.99,\"definition\":\"more than adequate\"},{\"range\":\"1000-2000\",\"lowerLimit\":1000,\"upperLimit\":2000,\"definition\":\"way more than adequate\"}]}");
    }

    public String bJqVw() {
        return ajI4U("upi_plugin_block_user_request_list_url_tpap", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/v1/fetch/user/spam-vpa" : "https://tpappms-staging1.paytm.com/upi/ext/meta/v1/fetch/user/spam-vpa");
    }

    public int bYzRfh() {
        return e13FQ6("mt_flux_sender_priority", 1);
    }

    public String baBvqf() {
        return ajI4U("upi_default_intervals", "100,150,200,400,800,1600");
    }

    public String bbHLTg0() {
        return ajI4U("pps_success_green_tick_url_v2", "https://pwebassets.paytm.com/ocl-upi/upi/files/payment_success_flower.json");
    }

    public int bsO5Vo() {
        return e13FQ6("arqc_callback_lock_max_time", 4000);
    }

    public String bx8pGa() {
        return ajI4U("upi_plugin_set_default_account_url_tpap", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/app/v1/set-default-account" : "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/set-default-account");
    }

    public String bxY7oY() {
        return ajI4U("upi_plugin_bank_logo_url", "https://pwebassets.paytm.com/ocl-upi/upi/images/bank-logo/");
    }

    public String bzHsCEa() {
        return ajI4U("upi_plugin_create_profile_full_url", xINpNt2d().booleanValue() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/user/create-profile" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/user/create-profile");
    }

    public String c1pvtY() {
        return ajI4U("upi_plugin_auto_lite_pay_url", ldrPnFf5() ? "https://upisecurev2-staging.paytm.com/upi/ext/txn/v1/tpap/mandate/search-lite-mandate" : "https://upi.paytm.com/switch/upi/ext/txn/v1/tpap/mandate/search-lite-mandate");
    }

    public boolean c7YX1WU9() {
        return qCP0O("handle_sync_in_arqc", false);
    }

    public boolean c7h0nDNJ(Context context) {
        return ECK8f.eszJ2B0a.zDWsfFRp(context, "lite_refresh_keys");
    }

    public String c8t6q() {
        return ajI4U("upi_lite_onboarding_deeplink", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvaW5kZXguaHRtbCNtdC91cGktbGl0ZS9iYW5rLXNlbGVjdGlvbiJ9");
    }

    public List cC1u7() {
        try {
            String strAjI4U = ajI4U("upi_plugin_change_mobile_cta_hide_error_codes", "['1006', '91', 'XY', 'AJ', '96']");
            if (strAjI4U.isEmpty()) {
                return Collections.EMPTY_LIST;
            }
            return (List) new Gson().fromJson(strAjI4U, new TypeToken<List<String>>() { // from class: net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader.5
            }.getType());
        } catch (Exception unused) {
            return Collections.EMPTY_LIST;
        }
    }

    public String cNOKsX() {
        return ajI4U("mandate_intent_stack_url", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZSwgIkFDVElWSVRZX0ZPUldBUkRfUkVTVUxUIjp0cnVlLCJGT1JXQVJEX0NPTlRFWFRfRk9SX05FV19UQVNLIjp0cnVlfSwicGF0aCI6Ii8jL210L2F1dG9tYXRpYy1wYXltZW50cy9lbnRlci1hbW91bnQifQ&method=intent&encoded_data=");
    }

    public boolean cOkM2() {
        return qCP0O("is_white_listed_for_retries", false);
    }

    public String cS1hSU() {
        return ajI4U("upi_api_service_action", (ldrPnFf5() ? "https://tpappms-staging1.paytm.com/" : "https://upi.paytm.com/pms/") + "upi/ext/meta/app/v1/account/service/action");
    }

    public String cSLNcU() {
        return ldrPnFf5() ? ajI4U("upi_lite_stage_base_url_tpap", "https://upisecure-staging.paytm.com/") : ajI4U("upiLiteSwitchBaseUrl", "https://upi.paytm.com/txn/switch/");
    }

    public String cSo0B() {
        return ajI4U("upi_plugin_lite_auto_pay_transaction_status_url", ldrPnFf5() ? "https://upisecure-staging.paytm.com/upi/ext/txn/v1/mandate/lite/transaction/status" : "https://upi.paytm.com/switch/upi/ext/txn/v1/mandate/lite/transaction/status");
    }

    public boolean ca3iT() {
        return qCP0O("upi_plugin_is_sms_ifsc_based_popular_LAP_enable", true);
    }

    public String ceTXybVl() {
        return ajI4U("capture_lite_error_for_resp_code", "U30,U30-AE");
    }

    public String cn2fu() {
        return ajI4U("wallet_balance_api", "https://trust.paytmbank.com/service/checkUserBalance");
    }

    public boolean csdTuPIG() {
        return qCP0O("error_message_shown_nonsupport_bank_ipo", true);
    }

    public boolean d1Kf5() {
        return qCP0O("list_keys_error_non_blocking", true);
    }

    public int d3penA() {
        return e13FQ6("mt_check_status_cooldown_delay", 2);
    }

    public boolean dNE3s() {
        return qCP0O("upi_show_smart_transfer_on_congratulation_screen", false);
    }

    public String dPwO8aR() {
        return ajI4U("upi_secure_base_url_tpap", ldrPnFf5() ? "https://upisecure-staging.paytm.com/" : "https://upi.paytm.com/txn/switch/");
    }

    public String dQccS3(String str) {
        return ajI4U(str, "");
    }

    public String dSqtT() {
        return ajI4U("upi_plugin_generate_otp_url", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/app/v1/generate-otp" : "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/generate-otp");
    }

    public boolean dUI84() {
        return qCP0O("clServiceInit2", false);
    }

    public String dalcauvV() {
        return ajI4U("upi_collect_request_lighter_api_tpap", "v1/ext/transaction/pending/collect");
    }

    public int dhljW() {
        return e13FQ6("upi_default_cm_timeout", 3000);
    }

    public boolean dqdxF() {
        return qCP0O("upi_level_up_enabled", true);
    }

    public Boolean e0iijGfH() {
        return Boolean.valueOf(qCP0O("upi_npci_config_enable_user_authentication", false));
    }

    public final int e13FQ6(String str, int i10) {
        return net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.aXYSYCVY().c1pvtY(str, i10);
    }

    public String e6rmnLZn() {
        return ajI4U("upi_international_activation_deeplink", ldrPnFf5() ? "paytmmp://mini-app?aId=5b3eb6b7d4294a2ebb5d01a6350d11ad&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvIy9tdC9pbnRlcm5hdGlvbmFsLXVwaSJ9&url=https://webappsstatic.paytmdgt.io/moneytransfer-staging/#/mt/international-upi" : "paytmmp://mini-app?aId=7ee85e9b76c544f59ccc0c8b5fcdd655&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/c291cmNlPXNjYW4iLCJwYXRoIjoiLyMvbXQvaW50ZXJuYXRpb25hbC11cGkifQ==");
    }

    public int eGN7m5() {
        return e13FQ6("mt_success_txn_bucket_count", 0);
    }

    public String eImdmIyv() {
        return ajI4U("upi_plugin_availability_url", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/user/availability" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/user/availability");
    }

    public int eLbhX59K() {
        return e13FQ6("bio_max_error_count_v2", 3);
    }

    public String eS7gMnr() {
        return ajI4U("sec_shield_url", "paytmmp://login?screen=verifyOrActivateOrSetAppLock&requestCode=5656&title=Add%20an%20extra%20layer%20of%20security&verticalName=TPAP_MONEYTRANSFER&isInvokedFromAppLockOnDemandFlow=true&appLockRequestId=5656");
    }

    public String eTQUrp() {
        return ajI4U("upi_bank_ifsc_url", ldrPnFf5() ? "https://api-staging.paytm.com/phs/ext/v1/bank/details/fetchByIfsc" : "https://upi.paytm.com/phs/ext/v1/bank/details/fetchByIfsc");
    }

    public String eeGvX4e() {
        return ajI4U("post_txn_timer_start_time", "10");
    }

    public String eeLOeo0r() {
        return ajI4U("upi_plugin_cst_deeplink", "paytmmp://contactus");
    }

    public String eexffCIX() {
        return ajI4U("upi_send_money_lower_limit", "1");
    }

    public String egsKh() {
        return ajI4U("capture_event_response_code", SDKConstants.PG_UPI_CLEAN_TOKEN_ERROR_DEFAULT);
    }

    public boolean egwiL() {
        return qCP0O("shw_app_acsblty", false);
    }

    public String elpzZmY() {
        return ajI4U("mandate_collect_url", ldrPnFf5() ? "https://upisecure-staging.paytm.com//upi/ext/txn/v3/mandate-collect-auth" : "https://upi.paytm.com/switch//upi/ext/txn/v3/mandate-collect-auth");
    }

    public double eszJ2B0a() {
        try {
            return Double.parseDouble(ajI4U("mt_bio_activation_max_amount", "10000"));
        } catch (NumberFormatException unused) {
            return 10000.0d;
        }
    }

    public String ewis9() {
        return ajI4U("staticMerchantLogo_tpap", "https://pwebassets.paytm.com/ocl-upi/upi/images/merchant-logo/");
    }

    public String f65E22u() {
        return ajI4U("upi_check_status_polling_limit", "2,3,5,5,5,5,5,5,5,5,5,5,5");
    }

    public String fDw2PHn() {
        return ajI4U("upi_onboarding_manage_vpa_h5_page_deeplink", "");
    }

    public String fIz14cTt() {
        return ajI4U("gtm_key_combination_get_url_tpap", ldrPnFf5() ? "https://api-staging.paytm.com/upi-pc/ext/v1/payment/combinations" : "https://upi.paytm.com/upi-pc/ext/v1/payment/combinations");
    }

    public Boolean fJF5ikJ() {
        return Boolean.valueOf(qCP0O("upi_npci_config_authentication_required_flag", false));
    }

    public boolean fRUMnd() {
        return qCP0O("lite_sync_off_main_thread", false);
    }

    public boolean fdmP9GD() {
        return qCP0O("hawkeye_api_tracking_key", false);
    }

    public boolean fgJ48(Context context) {
        return ECK8f.eszJ2B0a.zDWsfFRp(context, "mt_cs_cooldown_v2");
    }

    public String fk0tr() {
        return ajI4U("blockedPSPs_tpap", "");
    }

    public String fxjjp3L() {
        return ajI4U("upi_plugin_profile_url", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/user/profile" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/user/profile");
    }

    public int g6RGH0() {
        return e13FQ6("mt_flux_receiver_priority", 1);
    }

    public String gA0EO() {
        return ajI4U("bio_activation_refresh_accounts_url", (ldrPnFf5() ? "https://tpappms-staging1.paytm.com/" : "https://upi.paytm.com/pms/") + "upi/ext/meta/app/v1/user/refresh-account");
    }

    public String[] gGesuy64() {
        return ajI4U("mpin_integrity_verticals", "TPAP_MONEYTRANSFER,TPAP_UPI,NATIVE_SDK,PAYMENTS,H5").split(",");
    }

    public String gOqrBax() {
        return ajI4U("upi_plugin_create_profile_status_full_url", xINpNt2d().booleanValue() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/user/create-profile/status" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/user/create-profile/status");
    }

    public int gSaZIdj() {
        return e13FQ6("upi_plugin_no_of_sms_ifsc_bank_applied", 0);
    }

    public int gUh8W() {
        return e13FQ6("gtm_key_silent_deb_delay", 60000);
    }

    public boolean gW1Jxr() {
        return qCP0O("cl_mpin_trust_recovery", false);
    }

    public List gWHlGdCk(String str) {
        try {
            String strAjI4U = ajI4U(str, "");
            if (strAjI4U.isEmpty()) {
                return Collections.EMPTY_LIST;
            }
            return (List) new Gson().fromJson(strAjI4U, new TypeToken<List<String>>() { // from class: net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader.2
            }.getType());
        } catch (Exception unused) {
            return Collections.EMPTY_LIST;
        }
    }

    public String gbFHS2() {
        return ajI4U("upi_excluded_status", "SUCCESS,PENDING,success");
    }

    public boolean gmzPK() {
        return qCP0O("is_share_receipt", false);
    }

    public boolean gzG2nSGx() {
        return qCP0O("upi_plugin_api_tracking_pulse_enabled", true);
    }

    public String h50zL1N() {
        return ajI4U("pps_processing_lite_splash_anim", "https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_splash_animation.json");
    }

    public boolean hE6Cgm() {
        return qCP0O("mandate_intent_switch_to_old_impl", false);
    }

    public String hFmLjv() {
        return ajI4U("mandate_collect_check_status_url", !ldrPnFf5() ? "https://upi.paytm.com/switch//upi/ext/txn/v2/mandate/transaction/status" : "https://upisecure-staging.paytm.com//upi/ext/txn/v2/mandate/transaction/status");
    }

    public String hLnhOuCL() {
        return ajI4U("upi_lite_create_check_status_url_tpap", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/lite/create/status" : "https://upi.paytm.com/pms/upi/ext/meta/app/lite/create/status");
    }

    public String hOK23P5() {
        return ajI4U("upi_create_mapper_status_url", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/cm-id/create/check/status" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/cm-id/create/check/status");
    }

    public String hOufK() {
        return ajI4U("upi_api_service_action_status", (ldrPnFf5() ? "https://tpappms-staging1.paytm.com/" : "https://upi.paytm.com/pms/") + "upi/ext/meta/app/v1/account/service/action/check/status");
    }

    public boolean hPPIn() {
        return qCP0O("upi_plugin_show_automatically_bank_linking_consent_flow", true);
    }

    public int hk3cm() {
        return e13FQ6("mt_sse_first_poll_delay_sec", 0);
    }

    public boolean hob1ko() {
        return qCP0O("error_message_shown_paytm_limit_ipo", true);
    }

    public int htsFy() {
        return e13FQ6("upi_default_api_network_connection_timeout", 4000);
    }

    public int hvhb3() {
        return e13FQ6("verify_vpa_retry_count", 2);
    }

    public String hykDcAq() {
        return ajI4U("paymentWidgetChatDeeplink", "paytmmp://chat?featuretype=start_chat&groupChannelUrl=");
    }

    public boolean i2VlO() {
        return qCP0O("upi_plugin_logo_visibility_on_lap_header", false);
    }

    public String i79wcYC() {
        return ajI4U("upi_plugin_set_mpin_asyn_tpap", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/app/v1/set-mpin" : "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/set-mpin");
    }

    public long i8UtiT() {
        return e13FQ6("upi_gtm_mapper_seeding_poll_time", 500);
    }

    public boolean iAHTCl(String str) {
        if (str != null && !str.isEmpty()) {
            Iterator it2 = f4bPf().iterator();
            while (it2.hasNext()) {
                if (((String) it2.next()).trim().equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    public String iH2Sq1o7() {
        return ajI4U("upi_psp_priority_list", "");
    }

    public String iQJlO() {
        return ajI4U("upi_npci_otp_retry_threshold", "2");
    }

    public List iQPti() {
        String strAjI4U = ajI4U("both_supported_android_devices", "");
        if (TextUtils.isEmpty(strAjI4U)) {
            return Collections.EMPTY_LIST;
        }
        String[] strArrSplit = strAjI4U.split(",");
        ArrayList arrayList = new ArrayList();
        for (String str : strArrSplit) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                arrayList.add(strTrim);
            }
        }
        return arrayList;
    }

    public boolean ioVdxLDA(Context context) {
        return ECK8f.eszJ2B0a.zDWsfFRp(context, "gold_coin_banner_intent");
    }

    public boolean iqeJCB() {
        return qCP0O("upi_poll_config_create_mapper", false);
    }

    public List iu8f9oI() {
        try {
            String strAjI4U = ajI4U("upi_plugin_need_help_cta_hide_error_codes", "");
            if (strAjI4U.isEmpty()) {
                return Collections.EMPTY_LIST;
            }
            return (List) new Gson().fromJson(strAjI4U, new TypeToken<List<String>>() { // from class: net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader.4
            }.getType());
        } catch (Exception unused) {
            return Collections.EMPTY_LIST;
        }
    }

    public String ivfTYNl() {
        return ajI4U("bio_auth_ifsc_check_bal_denylist", "");
    }

    public String ixFdeR() {
        return ajI4U("upi_plugin_gtm_mapper_seeding_url", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/user/create/cm-id" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/user/create/cm-id");
    }

    public String j7Fl83() {
        return ajI4U("upi_plugin_collect_request_url", "");
    }

    public String jAM6dcNA() {
        return ajI4U("android_intent_calling_package", "com.google.android.gms");
    }

    public int jAMNa31d() {
        return e13FQ6("gtm_key_overall_silent_deb_delay", 0);
    }

    public String jG8vLKI() {
        return yRhi0ouT("upi_generate_referral_code_tpap", "ext/cashback/referral/generate/link");
    }

    public String jHZuq() {
        return yRhi0ouT("upi_plugin_link_bank_account_url", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/app/v1/user/link-bank-account" : "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/user/link-bank-account");
    }

    public String jNLC3lHE() {
        return ajI4U("upi_create_recurring_mandate_tpap", "upi/v2/ext/recurring/mandate/create");
    }

    public long jQ1un5PA() {
        return e13FQ6("mandate_upi_max_limit", 5000);
    }

    public String jU0WYe() {
        return ajI4U("upi_secure_base_url_tpap", ldrPnFf5() ? "https://upisecure-staging.paytm.com/" : "https://upi.paytm.com/switch/");
    }

    public boolean jZtQfzH(Context context) {
        return ECK8f.eszJ2B0a.zDWsfFRp(context, "fallback_cache_only_enabled");
    }

    public boolean jac3rpKK() {
        return qCP0O("upi_should_show_bank_select_description_message", true);
    }

    public int jbLylZb7() {
        return e13FQ6("validate_vpa_timeout_sec", 30);
    }

    public String jcL6PiUV() {
        return yRhi0ouT("upi_update_mandate", "upi/v1/ext/mandate/update");
    }

    public String jdF33N() {
        return ajI4U("bharatQRCodeUnique", "A000000524");
    }

    public String jeZdGEk() {
        return ajI4U("upi_send_money_upper_limit", "100000");
    }

    public boolean jwHWK() {
        return qCP0O("upi_plugin_mock_is_international_number", false);
    }

    public String k1RnCK1W() {
        return ajI4U("mt_contextual_pay_h5_page_url", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXJhbXMiOiI/ZW5jb2RlZF9kYXRhPSIsInBhdGgiOiIvIy9tdC9jb250ZXh0dWFsLWVtaS9kZXRhaWxzIn0=") + "&method=scan&encoded_data=";
    }

    public String k3b39g5() {
        return ajI4U("upi_npci_forgot_pin_recovery_feature", SDKConstants.FALSE);
    }

    public long k85yoboL() {
        return e13FQ6("mandate_redirect_time_miles", 5000);
    }

    public String kD6QDVn() {
        return ajI4U("upi_lite_create_url_tpap", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/lite/create" : "https://upi.paytm.com/pms/upi/ext/meta/app/lite/create");
    }

    public String kEFka3() {
        return ajI4U("network_error_code", "-1");
    }

    public String kHUok5hr() {
        return ajI4U("post_txn_processing_screen_bottom_theme_url", "");
    }

    public String kOOHmYh() {
        return ajI4U("upi_plugin_create_signature", "");
    }

    public String kYt7w() {
        return ajI4U("upi_status_denied_codes", "429, 401");
    }

    public boolean kbvYIwF() {
        return qCP0O("upi_plugin_is_multi_bank_linking_enabled", true);
    }

    public String ksKCnVS() {
        return ajI4U("paymentWidgetCtaTextColors", "#21C179,#00B8F5,#FF9D00,#FD5154");
    }

    public String kuaYnerb() {
        return ajI4U("upi_plugin_npci_resend_aadhaar_otp_limit", "2");
    }

    public String kwniG() {
        return ajI4U("post_txn_timer_duration", "45");
    }

    public boolean l7N8t() {
        return qCP0O("upi_plugin_intent_flow_new_experience", false);
    }

    public String lAA5v0F() {
        return ajI4U("gtm_key_recurring_create_mandate_url", ldrPnFf5() ? "https://api-staging.paytm.com/upi/v2/ext/recurring/mandate/create" : "https://upi.paytm.com/switch/upi/v2/ext/recurring/mandate/create");
    }

    public String lJEvO() {
        return ajI4U("mt_android_setup_new_deeplink_url", "");
    }

    public String lLajV96G() {
        return ajI4U("upi_recurring_update_mandate_tpap", "upi/v1/ext/recurring/mandate/update");
    }

    public String lOS5q(Context context) {
        return ECK8f.eszJ2B0a.zDWsfFRp(context, "polling_strategy_v2") ? ovlLw() : f65E22u();
    }

    public String lRish() {
        return ajI4U("upi_plugin_refresh_tag_bank_pill", "banks");
    }

    public boolean ldrPnFf5() {
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        return mY3jR.osx7Pl0E() != null && Boolean.TRUE.equals(mY3jR.osx7Pl0E().isStaging());
    }

    public boolean leZeY() {
        return qCP0O("upi_poll_config_get_token", false);
    }

    public String lfkSI() {
        return ajI4U("upi_plugin_deb_break_reason", "X-Application-Deb-Failure-Reason");
    }

    public String lw3QOa() {
        O0DWnU.eszJ2B0a("MT_SDK", "Mapper Deeplink Type 3");
        return ajI4U("upi_gtm_mapper_seeding_h5_type3_deeplink", "");
    }

    public boolean lxTJQA() {
        return qCP0O("handle_should_block_user_on_threshold", true);
    }

    public boolean lyNDS() {
        return qCP0O("bqr_code_exception_handling", true);
    }

    public int m7KrVcu() {
        return e13FQ6("upi_plugin_multi_bank_linking_count_1032_onwards", 2);
    }

    public float m8rcW6() {
        try {
            return Float.parseFloat(ajI4U("upi_plugin_aotp_set_pin_animation_speed", "1.5"));
        } catch (Exception unused) {
            return 1.5f;
        }
    }

    public String m9CVKvQy() {
        return cSLNcU() + ajI4U("upi_lite_deregister_lite_url_path_tpap", "upi/ext/txn/lite/v1/deregister");
    }

    public List mHsPVeZ1() {
        String strAjI4U = ajI4U("tpap_upi_plugin_logo_screen_list_v2", "[\n  {\n    \"screen\": \"benefits\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"congratulations\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"lapBottom\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"ebdLapBottom\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"aotpDebitCardSelection\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"debitCardDetails\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"aotpDetails\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"mblBottomSheet\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  }\n]");
        TypeToken<List<UpiPluginLogoDisplayInfo>> typeToken = new TypeToken<List<UpiPluginLogoDisplayInfo>>() { // from class: net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader.3
        };
        try {
            return (List) new Gson().fromJson(strAjI4U, typeToken.getType());
        } catch (Exception unused) {
            return (List) new Gson().fromJson("[\n  {\n    \"screen\": \"benefits\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"congratulations\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"lapBottom\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"ebdLapBottom\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"aotpDebitCardSelection\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"debitCardDetails\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"aotpDetails\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  },\n  {\n    \"screen\": \"mblBottomSheet\",\n    \"enabled\": true,\n    \"ultraThemeUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Dark/Powered%20by%20UPI%20dark@3x.png\",\n    \"imageLogoUrl\": \"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/upi_ob/Light/Powered%20By%20UPI%20Light@3x.png\"\n  }\n]", typeToken.getType());
        }
    }

    public String mK94T() {
        return ajI4U("upi_plugin_fetch_bank_ifsc_details_url", ldrPnFf5() ? "https://wallet-staging.paytmbank.com/service/getBank" : "https://trust.paytmbank.com/service/getBank");
    }

    public int mO2eijT() {
        return e13FQ6("mt_sse_shadow_sec", 30);
    }

    public String mTWLV() {
        return ajI4U("pp_know_more_url", "paytmmp://mini-app?aId=e97e4c9d1bbf460d85e3936bd57b197f&data=eyJwYXJhbXMiOiI/c2ZOYW1lPWFjY2Vzc2liaWxpdHktaGVscC1wYWdlJnRpdGxlPUFjY2Vzc2liaWxpdHkiLCJwYXRoIjoiL3YxL2luZGV4Lmh0bWwjL3NmaDVwYWdlIn0=");
    }

    public String mVdmkF() {
        return ajI4U("upi_plugin_spam_vpa_url_tpap", !ldrPnFf5() ? "https://upi.paytm.com/pms/Paytm_UPI/upi/spam-vpa" : "https://tpappms-staging1.paytm.com/Paytm_UPI/upi/spam-vpa");
    }

    public String mVyDwN() {
        return yRhi0ouT("upi_plugin_auto_link_consent_url", "");
    }

    public String mam7B() {
        return ajI4U("upi_lite_check_status_polling_limit", "2,3,5,5,5,5,5,5,5,5,5,5,5");
    }

    public String mbqfW() {
        return ajI4U("upi_capture_event_tpap", "v1/ext/capture/event");
    }

    public String mdZSo() {
        return yRhi0ouT("upi_mandate_pending_approval_list", "upi/ext/gateway/v1/mandate/pending/approval");
    }

    public boolean mmRtg() {
        return qCP0O("upi_plugin_availability_with_refresh", false);
    }

    public String mnnFu() {
        return ajI4U("upi_plugin_check_balance_v4_url", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/bal-inq" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/bal-inq");
    }

    public String mpAwBV() {
        return ajI4U("upi_check_va_tpap", ldrPnFf5() ? "https://upisecure-staging.paytm.com/Paytm_UPI/upi/check-va" : "https://upi.paytm.com/switch/Paytm_UPI/upi/check-va");
    }

    public String mtvoSHYx() {
        return yRhi0ouT("upi_plugin_claim_referral_cashback_tpap", "ext/cashback/referral/generate");
    }

    public String myMyVU() {
        return ajI4U("mt_circle_execution_url_tpap", !ldrPnFf5() ? "https://upi.paytm.com/switch/upi/v1/ext/circle/execution" : "https://upisecure-staging.paytm.com/upi/v1/ext/circle/execution");
    }

    public int n40GqHTQ() {
        return e13FQ6("pendingTransactionTimeLimit", 10);
    }

    public int n84TFkA9() {
        return e13FQ6("shield_cool_off_seconds", -1);
    }

    public int nCkWf() {
        return e13FQ6("upi_plugin_max_qr_add_amount", 100000);
    }

    public boolean nDrscDv(Context context) {
        return ECK8f.eszJ2B0a.zDWsfFRp(context, "cl_unbind");
    }

    public String nMgzJAb() {
        return ajI4U("upiTerms", "1. Refer a friend and get ₹50 cashback after they complete their 1st Money Transfer of minimum ₹10 on Paytm using BHIM UPI. You can earn upto ₹10,000.<br>2. Referrer(Person who sends the invite) will be eligible for cashback if they have already linked their bank account through Paytm and completed a Money Transfer of minimum ₹10 before sending the invite.<br>3. Each Referee(Person who has received the invite) gets ₹20 after they complete 2 Money Transfers of minimum ₹10 on Paytm using BHIM UPI<br>4. Referee will be eligible for cashback if all of the below conditions are met--<br>&nbsp;&nbsp;a. Referee shouldn’t be on Paytm UPI before clicking on invite link<br>&nbsp;&nbsp;b. Referee should have clicked on shared invite and link their bank account on Paytm<br>&nbsp;&nbsp;c. Referee should have linked any of their non-paytm account to Paytm<br>&nbsp;&nbsp;d. Referee should have completed 2 Money Transfers of minimum ₹10 on Paytm<br>5. Referee gets ₹20 cashback within 7 days after they are eligible for cashback<br>6. If a person is referred by multiple Paytm users, referral will be linked to the Paytm user whose shared link was clicked by the referee before signing up from Paytm BHIM UPI.<br>7. If a person was referred by multiple Paytm users and more than one referral link was clicked, referral will be attributed to the link which was clicked first.<br>8. Cashback won’t be processed if you have not completed your KYC. Ignore if KYC already done.<br>9. In cases where Paytm is not able to credit cashback because paytm is not created or KYC is not completed, Goldback will be credited for the same amount.Goldback is a cashback where instead of Paytm cash in your paytm, digital gold is given.Refer detailed terms <a href='https://paytm.com/offer/goldback'>here</a><br>10. Paytm reserves its sole right to change offer terms or stop the offer without any prior notice to customers.<br>11. This offer is valid on Paytm Android version 7.2.0 & above and iOS version 7.2.1 and above.");
    }

    public Boolean nTsRtF9() {
        return Boolean.valueOf(qCP0O("pps_show_full_screen_success_animation_v2", false));
    }

    public int nZaGFW() {
        return e13FQ6("mt_integrity_repeat_elapsed_time", SDKConstants.DEFAULT_TIMEOUT_15);
    }

    public boolean neHFWC(Context context) {
        return ECK8f.eszJ2B0a.zDWsfFRp(context, "list_keys_rotation_v2");
    }

    public String nhkrxQ() {
        return ajI4U("gtm_key_paytm_ifsc", AddMoneyConstants.SENDER_BANK_IFSC);
    }

    public boolean nimiGA() {
        if (Build.VERSION.SDK_INT > 30) {
            return false;
        }
        return qCP0O("os11_overlay", false);
    }

    public boolean njNibPNp() {
        return qCP0O("upi_is_progressbar_enabled", false);
    }

    public String nuVNgEgU() {
        return ajI4U("upi_gateway_base_url_tpap", ldrPnFf5() ? "https://tpaptransactionalbff-staging.paytm.com/" : "https://upi.paytm.com/bff/");
    }

    public String nyeBEo() {
        return ajI4U("upi_plugin_base_url", ldrPnFf5() ? "https://upisecure-staging.paytm.com/Paytm_UPI/upi/" : "");
    }

    public int o2Yc6s8() {
        return e13FQ6("upi_plugin_keys_list_retry_count", 2);
    }

    public Boolean o8XBpFs() {
        return Boolean.valueOf(qCP0O("upi_plugin_aotp_is_default_cb_enable", false));
    }

    public int oFBLnx7() {
        return e13FQ6("upi_default_api_network_write_timeout", 60000);
    }

    public String oG3PNj() {
        return ajI4U("mt_integrity_enabled_tags", "LitePay,CommonPay,LiteTopUp,CollectAuth");
    }

    public boolean oZ7qYn() {
        return qCP0O("gtm_key_show_default_ppbl_error", false);
    }

    public int oZuW0() {
        return net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.aXYSYCVY().c1pvtY("upi_lite_key_rotation_days", 29);
    }

    public String oqgjooY() {
        return ajI4U("upi_bff_status_url", !ldrPnFf5() ? "https://upi.paytm.com/p3/v1/post/payment/check/status" : "https://upisecure-staging.paytm.com/p3/v1/post/payment/check/status");
    }

    public boolean osx7Pl0E() {
        return qCP0O("changeLiteTxnId", false);
    }

    public String ouycaSm() {
        return ajI4U("upi_user_preference_tpap", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/app/v1/user/preferences" : "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/user/preferences");
    }

    public String ovlLw() {
        return ajI4U("polling_without_delay", "0,0,1,1,2,3,5,8,10,12,13");
    }

    public String owktvLvb() {
        return ajI4U("upi_plugin_generate_otp_status_url", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/app/v1/generate-otp/check/status" : "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/generate-otp/check/status");
    }

    public List oyaOvpOs() {
        String strAjI4U = ajI4U("android_intent_extra_referral_value", "LIVE_CAMERA");
        return (strAjI4U == null || strAjI4U.isEmpty()) ? Collections.singletonList("LIVE_CAMERA") : Arrays.asList(strAjI4U.split(","));
    }

    public String p5ixf7A() {
        return ajI4U("pps_success_audio_url", "https://pwebassets.paytm.com/ocl-upi/upi/files/payment_success.wav");
    }

    public String p7HVIC() {
        return ajI4U("upi_h5_deeplink_for_mt_setting", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2UsInNob3dCYWNrQnV0dG9uIjpmYWxzZX0sInBhdGgiOiIvIy9tdC9zZXR0aW5ncy9sYW5kaW5nIn0=");
    }

    public int p9kPGd() {
        return net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.aXYSYCVY().c1pvtY("upi_npci_token_expiration_duration", 30);
    }

    public Qq2TyU2J.MY3jR pCNha() {
        return this.eszJ2B0a;
    }

    public String pGHyP() {
        return ajI4U("upi_native_source_array", "");
    }

    public String pIeOLUO0() {
        return ajI4U("mandate_intent_tpap", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvIy9tdC9hdXRvbWF0aWMtcGF5bWVudHMvZW50ZXItYW1vdW50In0=&method=intent&encoded_data=");
    }

    public String pOWyalWZ() {
        return ajI4U("upi_lite_auto_pay_url_tpap", ldrPnFf5() ? "https://upisecure-staging.paytm.com/upi/v2/ext/recurring/mandate/create" : "https://upi.paytm.com/switch/upi/v2/ext/recurring/mandate/create");
    }

    public long pRC4y() {
        return e13FQ6("pending_request_time_threshold_miles", 1000);
    }

    public boolean pVONR3() {
        return qCP0O("cl_app_registration_fix_v2", false);
    }

    public int pXVfQS() {
        return e13FQ6("upi_default_cm_timeout_v2", 3000);
    }

    public String pYrsb() {
        return ajI4U("pps_success_full_screen_anim_url", "https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/pps_success_animation_fast.json");
    }

    public boolean pdXyh7Bq() {
        return qCP0O("is_payment_summary_card", false);
    }

    public boolean pe41HzYS() {
        return qCP0O("upi_poll_config_check_balance", true);
    }

    public List pfHToxF(String str, List list) {
        try {
            if (list == null) {
                return Collections.EMPTY_LIST;
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append("[");
            for (int i10 = 0; i10 < list.size(); i10++) {
                sb2.append((String) list.get(i10));
                if (i10 < list.size() - 1) {
                    sb2.append(", ");
                }
            }
            sb2.append("]");
            String strAjI4U = ajI4U(str, sb2.toString());
            if (strAjI4U.isEmpty()) {
                return Collections.EMPTY_LIST;
            }
            return (List) new Gson().fromJson(strAjI4U, new TypeToken<List<String>>() { // from class: net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader.1
            }.getType());
        } catch (Exception unused) {
            return Collections.EMPTY_LIST;
        }
    }

    public String pjLCAo() {
        return ajI4U("upi_plugin_transaction_status_url", !ldrPnFf5() ? "https://upi.paytm.com/switch/upi/ext/txn/v2/transaction/status" : "https://upisecure-staging.paytm.com/upi/ext/txn/v2/transaction/status");
    }

    public String puVo4fuE() {
        return ajI4U("upi_lap_h5_deeplink", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2UsInNob3dCYWNrQnV0dG9uIjpmYWxzZX0sInBhdGgiOiIvIy9tdC9zZXR0aW5ncy9sYW5kaW5nIn0=");
    }

    public String pwNLHN6() {
        return ajI4U("pps_processing_lite_ultra_anim", "{\n  \"lite_in_animation\": \"https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_in_anim_ultra.json\",\n  \"lite_looping_animation\": \"https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_looping_anim_ultra.json\",\n  \"lite_success_tick_animation\": \"https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_success_tick_anim_ultra.json\"\n}");
    }

    public boolean pz7TsV() {
        return qCP0O("hawkeye_extra_param_key", true);
    }

    public boolean q1ORKN() {
        return qCP0O("upi_plugin_enable_fetch_internationalisation_details", true);
    }

    public String q621agW() {
        return ajI4U("mt_android_poweredby_logo_customized_tpap", "{\"ebd\":{\"enabled\":true,\"ultraThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/p2p/Dark/Frame%201261157435@3x.png\",\"lightThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/Powered%20by%20UPI_3x.png\",\"stripEnabled\":false,\"stripColor\":\"\",\"containerMaxHeight\":14},\"eas\":{\"enabled\":true,\"ultraThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/p2p/Dark/Frame%201261157435@3x.png\",\"lightThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/Powered%20by%20UPI_3x.png\",\"stripEnabled\":false,\"stripColor\":\"\",\"containerMaxHeight\":14},\"easBottomsheet\":{\"enabled\":true,\"ultraThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/p2p/Dark/Frame%201261157435@3x.png\",\"lightThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/Powered%20by%20UPI_3x.png\",\"stripEnabled\":false,\"stripColor\":\"\",\"containerMaxHeight\":14},\"easBottomSheetTransparent\":{\"enabled\":true,\"ultraThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/Powered%20by%20UPI%20_%20Paytm.png\",\"lightThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/Powered%20by%20UPI%20_%20Paytm.png\",\"stripEnabled\":false,\"stripColor\":\"\",\"containerMaxHeight\":14},\"toSelf\":{\"enabled\":true,\"ultraThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/p2p/Dark/Frame%201261157435@3x.png\",\"lightThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/Powered%20by%20UPI_3x.png\",\"stripEnabled\":true,\"stripColor\":\"#E7F1F8\",\"containerMaxHeight\":16},\"paymentRequest\":{\"enabled\":true,\"ultraThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/p2p/Dark/Frame%201261157435@3x.png\",\"lightThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/Powered%20by%20UPI_3x.png\",\"stripEnabled\":true,\"stripColor\":\"#E7F1F8\",\"containerMaxHeight\":16},\"blockedUsers\":{\"enabled\":true,\"ultraThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/p2p/Dark/Frame%201261157435@3x.png\",\"lightThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/Powered%20by%20UPI_3x.png\",\"stripEnabled\":true,\"stripColor\":\"#E7F1F8\",\"containerMaxHeight\":16},\"intentBottomsheet\":{\"enabled\":true,\"ultraThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/ultra/p2p/Dark/Frame%201261157435@3x.png\",\"lightThemeUrl\":\"https://pwebassets.paytm.com/ocl-upi/powered_by/Powered%20by%20UPI_3x.png\",\"stripEnabled\":true,\"stripColor\":\"#E7F1F8\",\"containerMaxHeight\":16}}");
    }

    public final boolean qCP0O(String str, boolean z10) {
        return net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.aXYSYCVY().bsO5Vo(str, z10);
    }

    public int qIyFhFZs() {
        return e13FQ6("upi_plugin_lap_max_top_row_item", 4);
    }

    public boolean qLLw0g() {
        return qCP0O("upi_plugin_enable_fetch_credit_card_accounts", true);
    }

    public int qLTwSRg() {
        return e13FQ6("maxPSPToOnboardExcludingPaytm", 3);
    }

    public boolean qTUhfZ() {
        return qCP0O("upi_poll_config_set_mpin", false);
    }

    public Boolean quq9gmL() {
        return Boolean.valueOf(qCP0O("upi_activate_challenge_logging", false));
    }

    public String r1Qlf() {
        return ajI4U("upi_npci_otp_retry_feature", "true");
    }

    public String r5PETn() {
        return yRhi0ouT("upi_mandate_timeline", "upi/ext/gateway/v1/mandate/journey");
    }

    public String rCZ0V() {
        return ajI4U("gold_coin_banner_url", "https://pwebassets.paytm.com/ocl-upi/MT/files/intent_gold_coin_banner.json");
    }

    public String rD35B() {
        return ajI4U("pps_processing_lite_anim", "{\n  \"lite_in_animation\": \"https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_in_animation.json\",\n  \"lite_looping_animation\": \"https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_looping_animation.json\",\n  \"lite_success_tick_animation\": \"https://pwebassets.paytm.com/ocl-upi/MT/animations/pps/lite_success_tick_animation.json\"\n}");
    }

    public int rE2D9ww() {
        return e13FQ6("integrity_amount", 0);
    }

    public String rFPiQv6() {
        return ajI4U("gtm_key_upi_creation_config", null);
    }

    public String rGuJugJ() {
        return ajI4U("upi_sse_url", !ldrPnFf5() ? "https://upi.paytm.com/p3/upi/ext/txn/v1/transaction/subscribe" : "https://upisecure-staging.paytm.com/p3/upi/ext/txn/v1/transaction/subscribe");
    }

    public String rJCQt16() {
        return ajI4U("upi_plugin_bank_account_added_flyer_url", ldrPnFf5() ? "https://storefront-staging.paytm.com/v2/h/flyout-screen-02" : "https://storefront.paytm.com/v2/h/flyout-screen-02");
    }

    public boolean rJZoEBN() {
        return qCP0O("upi_plugin_show_skip", true);
    }

    public String rJf1uA1G() {
        return cSLNcU() + ajI4U("upi_lite_sync_lite_check_status_url_tpap", "upi/ext/txn/lite/v1/sync/check-status");
    }

    public int rNBr2J6() {
        return e13FQ6("toBeOnboardedPSPCountExcludingPaytm", 1);
    }

    public int rOicYIrx(String str) {
        return e13FQ6(str, -1);
    }

    public String rjEcYLh() {
        return cSLNcU() + ajI4U("lite_pay_url_tpap", "upi/ext/txn/lite/v2/app-pay");
    }

    public boolean rjljd6i() {
        return qCP0O("disable_bio_auth_v2", false);
    }

    public String roOlr() {
        return ajI4U("upi_plugin_token_url_v2", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/get/token" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/get/token");
    }

    public boolean rq4qoQ() {
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() == null || mY3jR.osx7Pl0E().getApplicationContext() == null) {
            return false;
        }
        return ECK8f.eszJ2B0a.ivfTYNl(mY3jR.osx7Pl0E().getApplicationContext(), "mt_sse_4");
    }

    public String rrOpSI() {
        return yRhi0ouT("upi_create_mandate", "upi/v1/ext/mandate/create");
    }

    public String rtsRj() {
        return ajI4U("android_intent_extra_referral", "com.google.android.gms.UPI_QR_SOURCE");
    }

    public String rxiMtKDl() {
        return ajI4U("mandateDeferredAmount", "5000");
    }

    public String sMxPLer() {
        return yRhi0ouT("upi_mandate_authorize_v2", "upi/v2/ext/mandate/authorize");
    }

    public String sRtu3PUY() {
        O0DWnU.eszJ2B0a("MT_SDK", "Mapper Deeplink Type 1");
        return ajI4U("upi_gtm_mapper_seeding_h5_type1_deeplink", "");
    }

    public boolean sTQ00MK() {
        return true;
    }

    public String sVizei() {
        return ajI4U("paymentCombinationsv2", ldrPnFf5() ? "https://transfer-ite.paytm.com/v2/ext/users/{userID}/payment-combinations" : "https://transfer.paytm.com/v2/ext/users/{userID}/payment-combinations");
    }

    public String sgCXktTD() {
        return ajI4U("upi_init_allowed_codes", "504");
    }

    public String sgXstV() {
        return ajI4U("cl_mpin_trust_recovery_error_codes", "1008");
    }

    public String sgsBv() {
        return ajI4U("upi_meta_link", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2V9LCJwYXRoIjoiLyMvbXQvbnBjaS11cGktb25ib2FyZGluZyJ9&method=intent&encoded_data=");
    }

    public String sisiEl() {
        return ajI4U("upi_plugin_deregister_profile_tpap", "");
    }

    public String sjlceay() {
        return ajI4U("gtm_key_mt_lite_max_limit", SFMiYa.SERVER_ERROR_500);
    }

    public String smw6jwGK() {
        return cSLNcU() + ajI4U("upi_lite_top_up_url_path_tpap", "upi/ext/txn/lite/v1/topup");
    }

    public int supclA() {
        return e13FQ6("mt_failed_txn_bucket_count", 0);
    }

    public String sxIF4R1() {
        return ajI4U("bio_thin_bg", "https://pwebassets.paytm.com/ocl-upi/MT/files/bio_cta_bg_thin.json");
    }

    public String t6NhO2() {
        return ajI4U("pps_success_green_tick_url", "https://pwebassets.paytm.com/ocl-upi/upi/files/payment_success_green_bg.json");
    }

    public boolean tEbMphw(String str) {
        O0DWnU.eszJ2B0a("MT_SDK", "Source::" + str);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return !((List) new Gson().fromJson(ajI4U("upi_gtm_mapper_seeding_sources_type2", "['TO_SELF','P2P_EAS','P2M,MANDATE','TO_BANK','AccountDetails','Paytm_PG','auth']"), new TypeToken<List<String>>() { // from class: net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader.7
            }.getType())).contains(str);
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean tF6en9aP() {
        return qCP0O("upi_poll_config_generate_otp", false);
    }

    public Boolean tLvuDX9() {
        return Boolean.valueOf(qCP0O("upi_reset_default_selected_first_tpap", true));
    }

    public String tV9jQB5() {
        return ajI4U("bio_thick_bg", "https://pwebassets.paytm.com/ocl-upi/MT/files/bio_cta_bg_thick.json");
    }

    public boolean tsE7SX(String str) {
        O0DWnU.eszJ2B0a("MT_SDK", "Source::" + str);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return !((List) new Gson().fromJson(ajI4U("upi_gtm_mapper_seeding_sources_type3", "['TO_SELF','P2P_EAS','P2M,MANDATE','TO_BANK','AccountDetails','Paytm_PG']"), new TypeToken<List<String>>() { // from class: net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader.8
            }.getType())).contains(str);
        } catch (Exception unused) {
            return false;
        }
    }

    public String tsmgBj0M() {
        return ajI4U("txn_check_status_tpap", !ldrPnFf5() ? "https://upi.paytm.com/txn/switch/upi/ext/txn/v6/transaction/status" : "https://upisecure-staging.paytm.com/upi/ext/txn/v6/transaction/status");
    }

    public String u4hrVG5i() {
        return ajI4U("mandate_scan_tpap", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvIy9tdC9hdXRvbWF0aWMtcGF5bWVudHMvZW50ZXItYW1vdW50In0=&method=scan&encoded_data=");
    }

    public Boolean uGNMI() {
        return Boolean.valueOf(qCP0O("upi_plugin_set_pin_is_aadhaar_enabled", true));
    }

    public boolean uTIfLNK0() {
        return qCP0O("force_biometric_available_and_ready", false);
    }

    public String uYRSwDm() {
        return ajI4U("upi_aotp_date_formatter", "yyyy-MM-dd");
    }

    public String uahdTd() {
        return yRhi0ouT("upi_plugin_list_bank_account_url", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/app/v1/user/list-account" : "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/user/list-account");
    }

    public long ueK9oLv() {
        return e13FQ6("upi_gtm_mapper_seeding_poll_start_delay", 500);
    }

    public int um2Aw() {
        return e13FQ6("upi_npci_list_keys_expiration_duration_v2", 7);
    }

    public boolean unpHX() {
        return qCP0O("should_ignore_old_cache_control_to_show_interstitial", false);
    }

    public String vBYu1() {
        return ajI4U("PaymentWidgetSFIDOfHome", "55486");
    }

    public boolean vOPeUOp() {
        return qCP0O("upi_plugin_is_show_zero_account_caution_popup", true);
    }

    public String vX83xAS8() {
        return ajI4U("upi_refresh_accounts_url_tpap", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/app/v1/user/refresh-account" : "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/user/refresh-account");
    }

    public int vY04b() {
        return e13FQ6("upi_gtm_mapper_seeding_poll_max_tries", 2);
    }

    public String vZ7b2() {
        return ajI4U("upi_h5_port_mapper_deeplink", "paytmmp://mini-app?aId=bf0fde1e742c426bbaacadab0e33b09e&data=eyJzcGFyYW1zIjp7InNob3dUaXRsZUJhciI6ZmFsc2UsInBob2VuaXhQb3B1cCI6dHJ1ZSwibG9hZGVyX29wYXF1ZW5lc3MiOjAsInJlbmRlcldpdGhpblNhZmVBcmVhIjpmYWxzZX0sInBhcmFtcyI6Ij9pc3RiZz10cnVlIiwicGF0aCI6Ii8jL210L3F1aWNrLWludGVyc3RpdGlhbC9tb2RhbCJ9&utm_source=home_quick_interstitial");
    }

    public String vZVj6pRS() {
        return ajI4U("upi_plugin_validate_address_tpap", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/app/v1/validate/address" : "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/validate/address");
    }

    public Boolean vo5p9AUA() {
        return Boolean.valueOf(net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.aXYSYCVY().bsO5Vo("recurring_mandate_enabled", false));
    }

    public boolean vskcqLTQ() {
        return qCP0O("pulse_api_tracking_key", true);
    }

    public int vtWRdB6() {
        return e13FQ6("sync_lite_remotely_retry_count", 2);
    }

    public String vvJ24K() {
        return ajI4U("upi_plugin_block_user_vpa_url_tpap", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/app/v2/spam-vpa" : "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v2/spam-vpa");
    }

    public boolean vzUOf(String str) {
        O0DWnU.eszJ2B0a("MT_SDK", "Source::" + str);
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return !((List) new Gson().fromJson(ajI4U("upi_gtm_mapper_seeding_sources_type1", "['TO_SELF','P2P_EAS','P2M,MANDATE','TO_BANK','AccountDetails','Paytm_PG','auth']"), new TypeToken<List<String>>() { // from class: net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader.6
            }.getType())).contains(str);
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean w3z30k() {
        return true;
    }

    public boolean wAaBOFLE(Context context) {
        return ECK8f.eszJ2B0a.zDWsfFRp(context, "rotate_lite_keys");
    }

    public int wZvYQ() {
        return e13FQ6("upi_plugin_days_for_multi_bank_link", 90);
    }

    public String wbdsoq() {
        return ajI4U("upi_plugin_list_keys", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/list-keys" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/list-keys");
    }

    public String[] wsnPLH() {
        String strAjI4U = ajI4U("paytm_protect_blacklisted_verticals", "");
        return (strAjI4U == null || strAjI4U.trim().isEmpty()) ? new String[0] : strAjI4U.split(",");
    }

    public String wtGiK9b() {
        return ajI4U("bharatQRCodeStartArray", "");
    }

    public int wzitIAJ8() {
        return net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.aXYSYCVY().c1pvtY("upi_max_vpa_allowed", 2);
    }

    public String x2wCHV() {
        return ajI4U("upi_plugin_set_mpin_async_status_tpap", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/app/v1/set-mpin/check/status" : "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/set-mpin/check/status");
    }

    public List xAepMXB() {
        String strAjI4U = ajI4U("lite_recoverable_error_codes", "U31-AE,U31-IK");
        if (TextUtils.isEmpty(strAjI4U)) {
            return Collections.EMPTY_LIST;
        }
        String[] strArrSplit = strAjI4U.split(",");
        ArrayList arrayList = new ArrayList();
        for (String str : strArrSplit) {
            String strTrim = str.trim();
            if (!strTrim.isEmpty()) {
                arrayList.add(strTrim);
            }
        }
        return arrayList;
    }

    public boolean xAtQNfA() {
        return qCP0O("eas_add_message_first", false);
    }

    public final Boolean xINpNt2d() {
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        return Boolean.valueOf(mY3jR.osx7Pl0E() != null && Boolean.TRUE.equals(mY3jR.osx7Pl0E().isStaging()));
    }

    public String xaBTL6e() {
        return ajI4U("psp_name_temp", "");
    }

    public String xh7Miikf() {
        return ajI4U("upi_plugin_gateway_pending_request_url", "upi/ext/txn/v2/transaction/get-pending-request");
    }

    public boolean xnFvJEz(String str) {
        if (str != null && !str.isEmpty()) {
            for (String str2 : wsnPLH()) {
                if (str.equals(str2.trim())) {
                    return true;
                }
            }
        }
        return false;
    }

    public String xtDvlagA() {
        return ajI4U("upi_plugin_npci_resend_aadhaar_otp_feature", "true");
    }

    public String xtQACAHT() {
        return ajI4U("upi_collect_auth_tpap", ldrPnFf5() ? "https://upisecure-staging.paytm.com/upi/ext/txn/v3/collect-auth" : "https://upi.paytm.com/txn/switch/upi/ext/txn/v3/collect-auth");
    }

    public String yFlnvGrD() {
        return ajI4U("upi_plugin_token_url_status_v2", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/get/token/checkStatus" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/get/token/checkStatus");
    }

    public boolean yRR2N() {
        return qCP0O("upi_poll_config_create_profile", false);
    }

    public final String yRhi0ouT(String str, String str2) {
        String strELbhX59K = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a.aXYSYCVY().eLbhX59K(str, str2);
        return !TextUtils.isEmpty(strELbhX59K) ? strELbhX59K : str2;
    }

    public String yTRok27e() {
        return ajI4U("upi_plugin_validate_address_url", "");
    }

    public String ydGaB1bU() {
        return ajI4U("gtm_key_combination_international_get_url", ldrPnFf5() ? "https://api-staging.paytm.com/combination/ext/v2/payment/combinations" : "https://upi.paytm.com/combination/ext/v2/payment/combinations");
    }

    public String yeAakhkZ() {
        return ajI4U("upi_plugin_gtm_mapper_seeding_status_url", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/user/create/cm-id/check/status" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/user/create/cm-id/check/status");
    }

    public String ygu2r() {
        return ajI4U("upi_plugin_change_mpin_url", !ldrPnFf5() ? "https://upi.paytm.com/pms/upi/ext/meta/app/v1/change-mpin" : "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/change-mpin");
    }

    public String yiLiUsMh() {
        return ajI4U("upi_create_mapper_url", ldrPnFf5() ? "https://tpappms-staging1.paytm.com/upi/ext/meta/app/v1/cm-id/create" : "https://upi.paytm.com/pms/upi/ext/meta/app/v1/cm-id/create");
    }

    public String ytgMq() {
        O0DWnU.eszJ2B0a("MT_SDK", "Mapper Deeplink Type 2");
        return ajI4U("upi_gtm_mapper_seeding_h5_type2_deeplink", "");
    }

    public String ytuWpJ() {
        return ajI4U("gtm_key_mt_circle_max_limit", SFMiYa.SERVER_ERROR_500);
    }

    public String ywA25jds() {
        return ajI4U("mt_common_pay_request_async_url_tpap", !ldrPnFf5() ? "https://upi.paytm.com/txn/switch/upi/ext/txn/v3/common-pay-request-async" : "https://upisecure-staging.paytm.com/upi/ext/txn/v3/common-pay-request-async");
    }

    public String yxejkub() {
        return ajI4U("acc_credtype", "pay,collect,mandate");
    }

    public String z3luKc() {
        return ajI4U("mandate_post_txn_bottom_bar", ldrPnFf5() ? "https://storefront-staging.paytm.com/v2/h/ump-money-transfer-post-txn-page" : "https://storefront.paytm.com/v2/h/ump-money-transfer-post-txn-page");
    }

    public boolean z4RQA() {
        return qCP0O("mid_parsing_change", false);
    }

    public String zDWsfFRp() {
        return ajI4U("bio_auth_err_msg_to_mpin_v2", "");
    }

    public boolean zPJpxWz() {
        return qCP0O("bq_mc_ifsc", true);
    }

    public String zY0gbzI(String str) {
        return ajI4U(str, "{\"data\":[{\"screen\":\"collect_request_pop_up_hp\",\"value\":\"RESTRICTED\"},{\"screen\":\"upi_automatic_payments\",\"value\":\"RESTRICTED\"},{\"screen\":\"ipo_bid_requests\",\"value\":\"RESTRICTED\"},{\"screen\":\"enter_bank_details\",\"value\":\"RESTRICTED\"},{\"screen\":\"find_ifsc\",\"value\":\"RESTRICTED\"},{\"screen\":\"to_self\",\"value\":\"ALLOWED\"},{\"screen\":\"mandate_enter_amount\",\"value\":\"RESTRICTED\"},{\"screen\":\"collect_post_payment\",\"value\":\"RESTRICTED\"},{\"screen\":\"mt_enter_amount\",\"value\":\"ALLOWED\"}]}");
    }

    public boolean zYD7SXW6() {
        return qCP0O("mt_is_cl_single_top", false);
    }

    public boolean zgyCN88q() {
        return qCP0O("upi_open_lap_directly_from_benefit", true);
    }

    public boolean ziEMq() {
        return qCP0O("upi_plugin_is_show_new_lap", true);
    }

    public boolean zigsCJW() {
        return qCP0O("upi_plugin_is_sms_ifsc_list_banks_first", true);
    }

    public int zlPyDfl() {
        return e13FQ6("upi_default_api_network_read_timeout", 60000);
    }

    public int znIff() {
        return e13FQ6("mt_sse_keep_alive_sec", 15);
    }

    public String zqwV0() {
        return ajI4U("mandate_upi_passbook_deeplink", "");
    }

    public UpiGTMLoader() {
    }

    public List f4bPf() {
        return Arrays.asList(ajI4U("mt_check_status_cooldown_error_codes", LXsi.LOuxzbuNHOVqXW).split(","));
    }

    public String gQqCm() {
        return ajI4U("offlineUpiPromotionalText", SMGb.lwjaIli);
    }

    public String hdY4U1I() {
        return ajI4U("paytm_lighter_api_tpap", ldrPnFf5() ? fsCaRAQgJwKsm.rzpZDqeZ : "https://upi.paytm.com/bff/upi/ext/gateway/v3/transaction/pending/txn");
    }
}
