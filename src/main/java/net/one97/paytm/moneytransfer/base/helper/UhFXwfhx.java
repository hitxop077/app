package net.one97.paytm.moneytransfer.base.helper;

import android.content.Context;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.pluginupi.common.gtm.UpiGTMLoader;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import net.one97.storefront.view.customviews.bonusextension.BonusExtensionDefaults;
import org.json.JSONObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class UhFXwfhx {
    public static UhFXwfhx bxY7oY;
    public static final MY3jR pOWyalWZ = new MY3jR(null);
    public static final int cSLNcU = 8;
    public static final Lazy hLnhOuCL = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.LNd998w
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.t6NhO2();
        }
    });
    public static final Lazy kD6QDVn = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.XaeRKn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.ouycaSm();
        }
    });
    public static final Lazy m9CVKvQy = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.Sk4GIh
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.uGNMI();
        }
    });
    public static final Lazy sjlceay = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.N1vNRFSd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.o8XBpFs();
        }
    });
    public static final Lazy c8t6q = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.XbU7b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.k85yoboL();
        }
    });
    public static final Lazy mam7B = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.W7Cnq5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.ytuWpJ();
        }
    });
    public static final Lazy rJf1uA1G = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.GU39Hcg
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.mpAwBV();
        }
    });
    public static final Lazy b1ka9 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.HicDZW
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.bbHLTg0();
        }
    });
    public static final Lazy smw6jwGK = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.JQAVH
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.znIff();
        }
    });
    public static final Lazy mVdmkF = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.Lx1jI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.fDw2PHn();
        }
    });
    public static final Lazy ewis9 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.U080F
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.iQJlO();
        }
    });
    public static final Lazy sgsBv = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.RkdvoZ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.eS7gMnr();
        }
    });
    public static final Lazy l7N8t = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.I1KGSb0S
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.leZeY();
        }
    });
    public static final Lazy um2Aw = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.ECK8f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.iqeJCB();
        }
    });
    public static final Lazy p9kPGd = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.CuakH3s9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.qTUhfZ();
        }
    });
    public static final Lazy mVyDwN = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.Wg91SLQ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.yRR2N();
        }
    });
    public static final Lazy qIyFhFZs = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.IDClkQ0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.tF6en9aP();
        }
    });
    public final String eszJ2B0a = "gtm_vpa_logo_base_url";
    public final String aXYSYCVY = "gtm_mcc_logo_base_url";
    public final String eLbhX59K = "gallery_scan_popup_limit_tpap";
    public final String zDWsfFRp = "gallery_scan_popup_enabled_tpap";
    public final String ivfTYNl = "referral_deeplink_tpap";
    public final String osx7Pl0E = "isIntermediateInviteScreenEnabled_tpap";
    public final String dUI84 = "miniCombinationAPITimeout_tpap";
    public final Lazy oZ7qYn = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.Bv3FS
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.lJEvO();
        }
    });
    public final String rjljd6i = "bankscope_secret_key_android_tpap";
    public final String zPJpxWz = "bank_scope_token_url_tpap";
    public final String qLLw0g = "mt_check_balance_eas_enabled_tpap";
    public final String q1ORKN = "ebd_gtm_key_acc_and_re_acc_no_copy_paste_tpap";
    public final String uTIfLNK0 = "ebd_gtm_key_find_ifsc_h5_page_tpap";
    public final String uYRSwDm = "toCheckInternet_tpap";
    public final String yxejkub = "mt_to_self_help_button_tpap";
    public final String mTWLV = "mt_p2p_to_new_self_account_screen_bank_list_info_tpap";
    public final String rJCQt16 = "key_international_tnc_link_tpap";
    public final String jAM6dcNA = "key_international_consent_enabled_tpap";
    public final String rtsRj = "key_international_consent_cb_enabled_tpap";
    public final String oyaOvpOs = "show_ineligible_offers";
    public final String n84TFkA9 = "disable_offers_for_disabled_instruments";
    public final String bsO5Vo = "show_applied_ui";
    public final String sMxPLer = "post_payment_clear_combination_cache_tpap";
    public final String c1pvtY = "post_payment_mandate_back_cta_url_tpap";
    public final String eImdmIyv = "post_payment_mandate_bottom_nav_storefront_url_tpap";
    public final String mK94T = "post_payment_show_full_screen_success_animation_tpap";
    public final String eTQUrp = "post_payment_full_screen_success_animation_percentage_tpap";
    public final String nyeBEo = "post_payment_processing_storefront_url_tpap";
    public final String wtGiK9b = "post_payment_show_upi_logo_tpap";
    public final String jdF33N = "post_payment_help_deep_link_tpap";
    public final String gA0EO = "post_payment_sf_containers_visibility_tpap";
    public final String fk0tr = "post_payment_dqr_chat_tpap";
    public final String z3luKc = "post_payment_bottom_nav_storefront_url_tpap";
    public final String egsKh = "collect_upi_gateway_base_url_tpap";
    public final String ceTXybVl = "https://tpaptransactionalbff-staging.paytm.com/";
    public final String d3penA = "https://upigateway.paytm.com/";
    public final String f4bPf = "bff_check_status_url_tpap";
    public final String myMyVU = "collect_upi_gateway_mini_stmt_v2_tpap";
    public final String sgXstV = "collect_isOrderDetailsShow_tpap";
    public final String ydGaB1bU = "mandate_authorize_v2_tpap";
    public final String aNB31q = "upi_bank_linking_show_congratulations_screen_android_tpap";
    public final String fIz14cTt = "to_self_gtm_show_bank_linking_congratulations_tpap";
    public final String sVizei = "to_self_bank_linking_mechanism_multibank_enabled_android_tpap";
    public final String m7KrVcu = "upi_bank_linking_mechanism_multibank_enabled_android_tpap";
    public final String rrOpSI = "payment_processing_logos_visibility_v2_tpap";
    public final String hOK23P5 = "mt_android_combination_post_api_meta_tpap";
    public final String yiLiUsMh = "mt_hms_banner_refresh_timer_tpap";
    public final String gOqrBax = "mtcombiantionmapper_ttl_sec_tpap";
    public final String bzHsCEa = "mtcombiantionmapper_intent_ttl_sec_tpap";
    public final String jNLC3lHE = "mt_scan_cxt_cache";
    public final String kOOHmYh = "mt_android_eas_source_fallback_priority_tpap";
    public final String wZvYQ = "mt_android_eas_source_fallback_priority_tpap_v2";
    public final String akPTh9t = "POSTPAID,CREDIT_LINE,UPICIRCLE,UPI_LITE,UPI_CC,UPI,OTHERS";
    public final String oqgjooY = "mt_iccw_fallback_config";
    public final String htsFy = "bank_detail_retry_count_tpap";
    public final String dhljW = "gtm_key_enable_p2p_bottomsheet_tpap";
    public final String pXVfQS = "mt_eas_error_codes_tpap_v2";
    public final String baBvqf = "mt_enable_to_section_for_p2m_tpap";
    public final String zlPyDfl = "pc_timers_segement1_tpap";
    public final String oFBLnx7 = "pc_timers_segement2_tpap";
    public final String gbFHS2 = "mt_pc_segment_tpap";
    public final String supclA = "payment_instrument_combination_default_fallback_timeout_sec_tpap";
    public final String cn2fu = "gtm_key_enable_3p_bottomsheet_tpap";
    public final String qCP0O = "verified_vpa_cache_limit_tpap";
    public final String e13FQ6 = "mt_eas_mcc_blocked_list_tpap";
    public final String ajI4U = "mt_android_utm_support_for_internal_intent_tpap";
    public final String yRhi0ouT = "mt_enable_receiver_drop_down_tpap";
    public final String iQPti = "pay_request_expire_time_threshold_in_sec_tpap";
    public final String rCZ0V = "mt_self_transfer_bank_control_flags";
    public final String pGHyP = ScanPayGtmKeys.KEY_WHITELISTED_CUSTIDS;
    public final String zgyCN88q = "chatMTV2CustIdEligibleValue";
    public final String ax4dV = "mt_self_transfer_chat_callback_enabled";
    public final String asrpyB = "gtm_eas_lite_reprioritization";
    public final String k1RnCK1W = "refresh_bank_health_timer";
    public final String pIeOLUO0 = "mt_cl_callback_polling_enabled";
    public final String cNOKsX = "mt_cl_callback_polling_duration_ms";
    public final String u4hrVG5i = "pps_recreation_fix";
    public final String aB0u11 = "pps_recreation_logging";
    public final String sgCXktTD = "pps_cred_check";
    public final String pv6OM = "eas_process_kill_save";
    public final String nZaGFW = "mt_show_bottomsheet_on_prefilled";
    public final String rE2D9ww = "mt_error_on_eas_v2_tpap";
    public final String oG3PNj = "mt_network_error_on_eas_v2_tpap";
    public final String gGesuy64 = "mt_eas_error_bottomsheet_non_dismissable_tpap";
    public final String jwHWK = "{\"data\": [{\"status\": \"Success\",\"value\": true},{\"status\": \"Failure\",\"value\": false},{\"status\": \"Pending\",\"value\": false},{\"status\": \"Deemed\",\"value\": false},{\"status\": \"Processing\",\"value\": false}]}";
    public final String r5PETn = "deb_retry_count_tpap";
    public final Lazy pfHToxF = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.H8UuVVi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.jAMNa31d();
        }
    });
    public final Lazy o2Yc6s8 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.RNKsLmd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.owktvLvb();
        }
    });
    public final Lazy cSo0B = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.ZTkvew3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.tLvuDX9();
        }
    });
    public final Lazy bJd1xA = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.D4KLUvX
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.pCNha();
        }
    });
    public final Lazy oZuW0 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.Ctz0A
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.hykDcAq();
        }
    });
    public final Lazy rD35B = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.HUx1xD
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.iH2Sq1o7();
        }
    });
    public final Lazy pwNLHN6 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.B7jyquGm
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.dSqtT();
        }
    });
    public final Lazy h50zL1N = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.IGWlX
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.jcL6PiUV();
        }
    });
    public final Lazy xAepMXB = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.Wl27nX2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.zqwV0();
        }
    });
    public final Lazy tV9jQB5 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.VVpVRy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.eeGvX4e();
        }
    });
    public final Lazy sxIF4R1 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.SFMiYa
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.hdY4U1I();
        }
    });
    public final String hFmLjv = "gtm_pps_legacy";
    public final String elpzZmY = "gtm_pweb_logo";
    public final Lazy rxiMtKDl = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.VI3TfJlk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.zY0gbzI();
        }
    });
    public final Lazy jQ1un5PA = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.Gyx10a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.i8UtiT();
        }
    });
    public final Lazy k85yoboL = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.NUIvmoc
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.vZ7b2();
        }
    });
    public final Lazy pjLCAo = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.O5Z56VT6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.vY04b();
        }
    });
    public final Lazy ixFdeR = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.AXWzg4r
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.hk3cm();
        }
    });
    public final String yeAakhkZ = "mt_add_bank_deeplink_url";
    public final String nCkWf = "mt_add_cc_deeplink_url";
    public final String wzitIAJ8 = "mt_cc_lite_reorder_min_am";
    public final String g6RGH0 = "mt_cc_lite_reorder_priority";
    public final String bYzRfh = "{\"CREDIT_LINE\":0,\"UPI_CC\":1,\"UPICIRCLE\":3,\"UPI_LITE\":2,\"OTHERS\":4}";
    public final String fDw2PHn = "mt_cc_lite_reorder_priority_v2";
    public final Map e0iijGfH = MapsKt.mapOf(TuplesKt.to(SDKConstants.AI_KEY_POSTPAID, 0), TuplesKt.to(SDKConstants.CREDIT_LINE_SUB, 1), TuplesKt.to("UPI_CC", 2), TuplesKt.to(SDKConstants.KEY_UPI_CIRCLE, 3), TuplesKt.to("UPI_LITE", 4), TuplesKt.to("UPI", 5), TuplesKt.to("OTHERS", 6));
    public final Lazy fJF5ikJ = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.JmXmcSi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.xaBTL6e();
        }
    });
    public final Lazy xtDvlagA = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.Jg4Z0Io9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.lLajV96G();
        }
    });
    public final Lazy kuaYnerb = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.XR9Xco
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.vtWRdB6();
        }
    });
    public final Lazy k3b39g5 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.LksRT6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.j7Fl83();
        }
    });
    public final Lazy r1Qlf = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.IMpOqqn
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.lfkSI();
        }
    });
    public final Lazy iQJlO = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.PGzD6265
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.rFPiQv6();
        }
    });
    public final Lazy pe41HzYS = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.AliKj1I
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.ywA25jds();
        }
    });
    public final Lazy iqeJCB = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.ItX6BnZf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.hFmLjv();
        }
    });
    public final String yRR2N = "successRevampNavbarSFUrl";
    public final String tF6en9aP = "p2mNavbarSFUrl";
    public final String leZeY = "p2mStorefrontProcessingSFUrl";
    public final String qTUhfZ = "gtmLiteCheckBalanceFix";
    public final Lazy eS7gMnr = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.GMtmhHQ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.aJzbOa5L();
        }
    });
    public final Lazy pCNha = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.ZKBAd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.eGN7m5();
        }
    });
    public final Lazy tLvuDX9 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.EY5bX
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.gUh8W();
        }
    });
    public final Lazy dSqtT = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.Qq2TyU2J
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.kYt7w();
        }
    });
    public final Lazy owktvLvb = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.AfGFIA
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.kwniG();
        }
    });
    public final Lazy jAMNa31d = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.UjGBKKw
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.rJZoEBN();
        }
    });
    public final Lazy iH2Sq1o7 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.QChIE25g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.rxiMtKDl();
        }
    });
    public final Lazy hykDcAq = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.UvR31Td
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.jQ1un5PA();
        }
    });
    public final Lazy ksKCnVS = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.O0DWnU
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.nTsRtF9();
        }
    });
    public final Lazy vBYu1 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.QLaNltKD
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.dQccS3();
        }
    });
    public final Lazy hdY4U1I = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.YcaGN
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.k3b39g5();
        }
    });
    public final Lazy q621agW = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.CWlPQz9u
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.ixFdeR();
        }
    });
    public final Lazy wsnPLH = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.BgOcqi
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.r1Qlf();
        }
    });
    public final Lazy mdZSo = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.FsJiNjAN
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.kuaYnerb();
        }
    });
    public final Lazy pRC4y = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.Kuh1mAB7
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.mtvoSHYx();
        }
    });
    public final Lazy n40GqHTQ = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.ZQB7k
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.xtQACAHT();
        }
    });
    public final Lazy ueK9oLv = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.AL02fFI
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.elpzZmY();
        }
    });
    public final Lazy vY04b = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.VX4rr
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.aaT6EaG();
        }
    });
    public final Lazy i8UtiT = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.ZnYtB8l
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.cS1hSU();
        }
    });
    public final Lazy vZ7b2 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.DrXCNOo9
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.rOicYIrx();
        }
    });
    public final Lazy hk3cm = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.B7egvu
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.mnnFu();
        }
    });
    public final Lazy p5ixf7A = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.Db8eU7XV
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.mbqfW();
        }
    });
    public final Lazy pYrsb = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.TPlO3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.hOufK();
        }
    });
    public final Lazy t6NhO2 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.Q5YIo
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.pjLCAo();
        }
    });
    public final Lazy bbHLTg0 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.IJQvNt
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.ksKCnVS();
        }
    });
    public final Lazy znIff = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.KpPYc30
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.vBYu1();
        }
    });
    public final Lazy mO2eijT = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.FtRxP0tp
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.mdZSo();
        }
    });
    public final Lazy kHUok5hr = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.PNhZ1c
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.q621agW();
        }
    });
    public final Lazy zY0gbzI = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.VaiTyLF
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.n40GqHTQ();
        }
    });
    public final Lazy fxjjp3L = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.ROakya
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.ygu2r();
        }
    });
    public final Lazy xaBTL6e = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.CPitRVD
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.pRC4y();
        }
    });
    public final Lazy lAA5v0F = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.BcXKTU
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.pYrsb();
        }
    });
    public final Lazy lLajV96G = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.AjKBk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.p5ixf7A();
        }
    });
    public final Lazy lRish = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.ZIAa4n
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.ueK9oLv();
        }
    });
    public final String vtWRdB6 = "https://pwebassets.paytm.com/ocl-upi/upi/mt/mt_education_widget_default_bg.png";
    public final String rOicYIrx = "https://pwebassets.paytm.com/ocl-upi/upi/mt/Group%201261158014%20(2).png";
    public final String dQccS3 = "verified_mc_logo";
    public final String rGuJugJ = "bioAuthInFallback_v3";
    public final Lazy aaT6EaG = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.FjjWA4N
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.yeAakhkZ();
        }
    });
    public final Lazy cS1hSU = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.OhhnIqrf
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.ahxwvx7();
        }
    });
    public final String hOufK = "TPAP_H5_bioauth_backend_error_codes";
    public final Lazy m8rcW6 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.MCUSO
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.bYzRfh();
        }
    });
    public final Lazy lJEvO = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.HUwff
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.g6RGH0();
        }
    });
    public final Lazy nTsRtF9 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.LzHtV
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.sxIF4R1();
        }
    });
    public final Lazy rJZoEBN = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.ANa7XE
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.nCkWf();
        }
    });
    public final Lazy gUh8W = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.CpUzy
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.wzitIAJ8();
        }
    });
    public final Lazy kYt7w = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.IvVqPzQ
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.m8rcW6();
        }
    });
    public final Lazy eGN7m5 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.PI2oT3rO
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.rGuJugJ();
        }
    });
    public final Lazy kwniG = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.IGmZk
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.mO2eijT();
        }
    });
    public final String eeGvX4e = "mt_postpaid_eligibility_auto_fetch";
    public final String uGNMI = "mt_postpaid_oauth_precheck_enabled";
    public final String o8XBpFs = "mt_postpaid_oauth_status_values";
    public final String zqwV0 = "mt_postpaid_eligibility_check_balance_api";
    public final String ouycaSm = "postpaid_transaction_eligibility_url";
    public final String jcL6PiUV = "https://staging.paytm.com";
    public final String ahxwvx7 = "https://paytm.com";
    public final String mnnFu = "/papi/lending-distribution-bff/marvel/get-transaction-eligibility";
    public final String mbqfW = "bio_activation_refresh_account_blocking";
    public final String aJzbOa5L = "bio_activation_success_auto_dismiss_seconds";
    public final Lazy ygu2r = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.FtzTzIH2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.e0iijGfH();
        }
    });
    public final Lazy mpAwBV = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.HTDmd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.fJF5ikJ();
        }
    });
    public final Lazy ytuWpJ = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.GJpNs6
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.pe41HzYS();
        }
    });
    public final Lazy mtvoSHYx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.EfnyevO
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.xtDvlagA();
        }
    });
    public final Lazy xtQACAHT = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.FOuNY
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.fxjjp3L();
        }
    });
    public final Lazy j7Fl83 = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.C7hy1o
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.lRish();
        }
    });
    public final Lazy ywA25jds = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.MNBnd
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.lAA5v0F();
        }
    });
    public final String rFPiQv6 = "mt_pps_scan_eligible";
    public final String lfkSI = "mt_pps_gold_eligible";
    public final Lazy nuVNgEgU = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.F2eIDhA8
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.wsnPLH();
        }
    });
    public final Lazy xh7Miikf = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.CadWAic
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.kHUok5hr();
        }
    });
    public final int jG8vLKI = iKLSkMU1("mtcombiantionmapper_ttl_sec_tpap", 15);
    public final int yFlnvGrD = iKLSkMU1("mtcombiantionmapper_intent_ttl_sec_tpap", 15);
    public final String roOlr = jMJwZ(rVVCuD(), "2,3,5,5,5,5,5,5,5,5,5,5,5");
    public final Lazy e6rmnLZn = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.moneytransfer.base.helper.MkXy0K3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return UhFXwfhx.oXeC8(this.njNibPNp);
        }
    });
    public final String nMgzJAb = jMJwZ(i79wcYC(), "paytmmp://cash_wallet?featuretype=money_transfer_enter_bankaccount");
    public final boolean wbdsoq = cC1u7(xAtQNfA(), true);
    public final String rjEcYLh = jMJwZ(iAHTCl(), "{\n\"connectTimeout\": 2000,\"writeTimeout\": 6000,\"readTimeout\": 6000,\"backOffMultiplier\": 1,\"retries\": 2,\"localTimeout\": 6000}");

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public /* synthetic */ MY3jR(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final String aXYSYCVY() {
            return (String) UhFXwfhx.mVdmkF.getValue();
        }

        public final String dUI84() {
            return (String) UhFXwfhx.l7N8t.getValue();
        }

        public final String eLbhX59K() {
            return (String) UhFXwfhx.ewis9.getValue();
        }

        public final String eszJ2B0a() {
            return (String) UhFXwfhx.c8t6q.getValue();
        }

        public final String ivfTYNl() {
            return (String) UhFXwfhx.mVyDwN.getValue();
        }

        public final String oZ7qYn() {
            return (String) UhFXwfhx.p9kPGd.getValue();
        }

        public final String osx7Pl0E() {
            return (String) UhFXwfhx.qIyFhFZs.getValue();
        }

        public final UhFXwfhx q1ORKN() {
            UhFXwfhx uhFXwfhx = UhFXwfhx.bxY7oY;
            if (uhFXwfhx != null) {
                return uhFXwfhx;
            }
            UhFXwfhx uhFXwfhx2 = new UhFXwfhx();
            UhFXwfhx.bxY7oY = uhFXwfhx2;
            return uhFXwfhx2;
        }

        public final String qLLw0g() {
            return (String) UhFXwfhx.smw6jwGK.getValue();
        }

        public final String rjljd6i() {
            return (String) UhFXwfhx.sgsBv.getValue();
        }

        public final String zDWsfFRp() {
            return (String) UhFXwfhx.um2Aw.getValue();
        }

        public final String zPJpxWz() {
            return (String) UhFXwfhx.b1ka9.getValue();
        }

        public MY3jR() {
        }
    }

    public static final String aJzbOa5L() {
        return ScanPayGtmKeys.KEY_MERCHANT_CAN_SEE_THE_PAYMENT_TEXT_ENABLED;
    }

    public static final String aaT6EaG() {
        return "show_silent_deb_single_psp_checkbox";
    }

    public static final String ahxwvx7() {
        return "mt_upi_replay_intent_sources";
    }

    public static final String bYzRfh() {
        return "bio_cta_anim_enabled_v2";
    }

    public static final String bbHLTg0() {
        return "mt_to_self_3dot_v2";
    }

    public static final String cS1hSU() {
        return "silent_deb_single_psp_default_consent_enabled";
    }

    public static final String dQccS3() {
        return "show_lite_header_icon";
    }

    public static final String dSqtT() {
        return "education_widget_cache_expiry_time";
    }

    public static final String e0iijGfH() {
        return "mt_check_status_cooldown_delay";
    }

    public static final String eGN7m5() {
        return "to_self_upi_lite_logo_url";
    }

    public static final String eS7gMnr() {
        return "new_eas_profile";
    }

    public static final String eeGvX4e() {
        return "mt_offline_event_eligible_api";
    }

    public static final String elpzZmY() {
        return "3dots_sfmenu_url";
    }

    public static final String fDw2PHn() {
        return "bottomsheet_perf_logging";
    }

    public static final String fJF5ikJ() {
        return "mt_cs_cooldown_v2";
    }

    public static final String fxjjp3L() {
        return "mt_pps_back_uth_config";
    }

    public static final String g6RGH0() {
        return "bio_cta_thin_anim_v2";
    }

    public static final String gUh8W() {
        return "to_self_upi_lite_check_balance_cta_visibility";
    }

    public static final String hFmLjv() {
        return "eas_show_notes";
    }

    public static final String hOufK() {
        return "show_suggestions_eas4";
    }

    public static final String hdY4U1I() {
        return "mt_is_pending_status_on_error";
    }

    public static final String hk3cm() {
        return "upi_rive_animation";
    }

    public static final String hykDcAq() {
        return "education_widget_ultra_background_url";
    }

    public static final String i8UtiT() {
        return "mt_enable_upi_lite_animation";
    }

    public static final String iH2Sq1o7() {
        return "education_widget_ultra_background_url_new_eas";
    }

    public static final String iQJlO() {
        return "eas_amount_decimal_formatting";
    }

    public static final String iqeJCB() {
        return "eas_intent_autoclick_all";
    }

    public static final String ixFdeR() {
        return "mt_status_lazy_load_time";
    }

    public static final String j7Fl83() {
        return ScanPayGtmKeys.KEY_REPEAT_CTA_CONFIGS;
    }

    public static final String jAMNa31d() {
        return "education_widget_icon_url";
    }

    public static final String jQ1un5PA() {
        return "mt_ebd_deeplink";
    }

    public static final String jcL6PiUV() {
        return "upi_api_event_excluded_error_code";
    }

    public static final String k3b39g5() {
        return "confee_fallback";
    }

    public static final String k85yoboL() {
        return "merchant_bottomsheet_branded";
    }

    public static final String kHUok5hr() {
        return "pa_custId_enbld";
    }

    public static final UhFXwfhx kTQyJgB() {
        return pOWyalWZ.q1ORKN();
    }

    public static final String kYt7w() {
        return "to_self_upi_lite_deeplink_url";
    }

    public static final String ksKCnVS() {
        return "eas_haptics_allowed";
    }

    public static final String kuaYnerb() {
        return "pc_intl_request_change";
    }

    public static final String kwniG() {
        return "to_self_upi_lite_low_balance_value";
    }

    public static final String lAA5v0F() {
        return "mt_pps_gold_deeplink";
    }

    public static final String lJEvO() {
        return "mt_task_segment";
    }

    public static final String lLajV96G() {
        return "gtm_pps_pending_message_config";
    }

    public static final String lRish() {
        return "mt_pps_scan_deeplink";
    }

    public static final String leZeY() {
        return "eas_intent_autoclick_single_v1";
    }

    public static final String lfkSI() {
        return "offlinePGProcessTrans_v3";
    }

    public static final String m8rcW6() {
        return "mt_eas_suggested_tags";
    }

    public static final String mO2eijT() {
        return "mt_eas_slider_threshold";
    }

    public static final String mbqfW() {
        return "use_calculator_animation";
    }

    public static final String mdZSo() {
        return "mt_eas_amount_3dots";
    }

    public static final String mnnFu() {
        return "use_amount_animation";
    }

    public static final String mpAwBV() {
        return "eas_new_scan_v2";
    }

    public static final String mtvoSHYx() {
        return "pps_receiver_title_prefix";
    }

    public static final String n40GqHTQ() {
        return "mt_eas_p2m_address_visibility";
    }

    public static final String nCkWf() {
        return "mt_bio_auth_max_timestamps";
    }

    public static final String nTsRtF9() {
        return "to_self_lite_logo_url";
    }

    public static final String o8XBpFs() {
        return "upi_api_event_error_local_txn_validity";
    }

    public static final String oXeC8(UhFXwfhx uhFXwfhx) {
        return uhFXwfhx.jMJwZ(uhFXwfhx.x2wCHV(), "RETRY_DOWNSTREAM_ERROR");
    }

    public static final String ouycaSm() {
        return "upi_api_event_excluded_error_code";
    }

    public static final String owktvLvb() {
        return "education_widget_icon_url_new_eas";
    }

    public static final String p5ixf7A() {
        return "hawkeye_event_chunking";
    }

    public static final String pCNha() {
        return "education_widget_background_url_new_eas";
    }

    public static final String pRC4y() {
        return "mt_eas_list_scrolling";
    }

    public static final String pYrsb() {
        return "hawkeye_logs_length";
    }

    public static final String pe41HzYS() {
        return "eas_compose_build_error_recovery";
    }

    public static final String pjLCAo() {
        return "amount_in_words";
    }

    public static final String q621agW() {
        return "mt_lite_edu_info_in_instruments";
    }

    public static final String qTUhfZ() {
        return "eas_intent_autoclick_start_delay_ms";
    }

    public static final String r1Qlf() {
        return "default_combination_config";
    }

    public static final String rFPiQv6() {
        return "offline_pg_merchant_transaction_status_URL_v2";
    }

    public static final String rGuJugJ() {
        return "show_select_type_message_label";
    }

    public static final String rJZoEBN() {
        return "to_self_show_subtitle";
    }

    public static final String rOicYIrx() {
        return "refresh_bank_health_url";
    }

    public static final String rxiMtKDl() {
        return "eas_global_header_type_retryable";
    }

    public static final String sxIF4R1() {
        return "bio_bg_anim_count_v2";
    }

    public static final String t6NhO2() {
        return "mt_ptl_bottomsheet_non_dismissable";
    }

    public static final String tF6en9aP() {
        return "eas_intent_autoclick_excluded_modes";
    }

    public static final String tLvuDX9() {
        return "education_widget_background_url";
    }

    public static final String uGNMI() {
        return "upi_api_event_eligible";
    }

    public static final String ueK9oLv() {
        return "mt_eas_amount_cursor";
    }

    public static final String vBYu1() {
        return "eas_haptics_intensity";
    }

    public static final String vY04b() {
        return "mt_enable_upi_lite_animation_for_cashier";
    }

    public static final String vZ7b2() {
        return "mt_lite_rive_animation_v2";
    }

    public static final String vtWRdB6() {
        return "mt_pps_sum_cta";
    }

    public static final String wsnPLH() {
        return "mt_eas_lite_slider_button_enabled_tpap";
    }

    public static final String wzitIAJ8() {
        return "upi_bio_auth_invite_suppress_cooldown_ms";
    }

    public static final String xaBTL6e() {
        return "gtm_pps_error_message_config";
    }

    public static final String xtDvlagA() {
        return "mt_check_status_cooldown_error_codes";
    }

    public static final String xtQACAHT() {
        return "self_sfbanner_url";
    }

    public static final String yRR2N() {
        return "eas_intent_autoclick_countdown_ms";
    }

    public static final String yeAakhkZ() {
        return "mt_bioauth_deregister_error_codes";
    }

    public static final String ygu2r() {
        return "mt_eas_dummy_ifsc";
    }

    public static final String ytuWpJ() {
        return "eas_new_self_v2";
    }

    public static final String ywA25jds() {
        return "merchant_transaction_status_polling_array";
    }

    public static final String zY0gbzI() {
        return "mt_txn_pending_response_code";
    }

    public static final String znIff() {
        return "mt_to_self_banner";
    }

    public static final String zqwV0() {
        return "mt_offline_event_error_local_txn_validity";
    }

    public final boolean a3NdtE() {
        return cC1u7(c7h0nDNJ(), false);
    }

    public final int aVvcBYIN() {
        return iKLSkMU1(hvhb3(), 10);
    }

    public final boolean aYNvW() {
        return cC1u7(this.pIeOLUO0, true);
    }

    public final String adXMZ() {
        return (String) this.m8rcW6.getValue();
    }

    public final long ahGz5t() {
        return iKLSkMU1(this.cNOKsX, 2000);
    }

    public final String aunfN() {
        return (String) this.pCNha.getValue();
    }

    public final int awwDYus() {
        return iKLSkMU1(this.k1RnCK1W, 15);
    }

    public final String b1ifR025() {
        return jMJwZ(this.ivfTYNl, "paytmmp://referral?tag=REFERRAL");
    }

    public final boolean b1ka9() {
        return cC1u7(adXMZ(), true);
    }

    public final String bBHqyf() {
        return (String) this.vBYu1.getValue();
    }

    public final boolean bHQIPFRl() {
        return cC1u7(this.osx7Pl0E, false);
    }

    public final int bJqVw() {
        return this.jG8vLKI;
    }

    public final boolean bPMWP() {
        return cC1u7(this.yxejkub, false);
    }

    public final boolean baCZg(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return mHsPVeZ1().contains(str);
    }

    public final String bx8pGa() {
        return jMJwZ(jZtQfzH(), "https://pwebassets.paytm.com/ocl-upi/MT/files/Frame_1597882411.png");
    }

    public final String bxY7oY() {
        return (String) this.nTsRtF9.getValue();
    }

    public final String c7YX1WU9() {
        return (String) this.tV9jQB5.getValue();
    }

    public final String c7h0nDNJ() {
        return (String) this.sxIF4R1.getValue();
    }

    public final int c8t6q() {
        return iKLSkMU1(bxY7oY(), 3);
    }

    public final boolean cC1u7(String str, boolean z10) {
        return SvaBAkIt.aXYSYCVY.eLbhX59K().getBooleanfromGTM(str, z10);
    }

    public final String cD2sVQK() {
        return (String) this.gUh8W.getValue();
    }

    public final boolean cHqesYC() {
        return cC1u7(this.oyaOvpOs, false);
    }

    public final String cOkM2() {
        return (String) this.i8UtiT.getValue();
    }

    public final boolean cVesuPTl() {
        return cC1u7(jbLylZb7(), false);
    }

    public final boolean cVvgdo() {
        return cC1u7(this.mK94T, false);
    }

    public final String cYUiV() {
        return jMJwZ(this.leZeY, "");
    }

    public final String ca3iT() {
        return (String) this.vZ7b2.getValue();
    }

    public final boolean catQJwg(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, this.lfkSI);
    }

    public final String cb8NZGY() {
        return jMJwZ(this.z3luKc, "https://storefront.paytm.com/v2/h/ump-money-transfer-post-txn-page");
    }

    public final String csdTuPIG() {
        return (String) this.ytuWpJ.getValue();
    }

    public final String d1Kf5() {
        return (String) this.rD35B.getValue();
    }

    public final float d2pAT() {
        float fQfNLGfG = qfNLGfG(this.eTQUrp);
        if (fQfNLGfG == 0.0f) {
            return 0.22f;
        }
        return fQfNLGfG > 1.0f ? fQfNLGfG * 0.01f : fQfNLGfG;
    }

    public final String dJso1() {
        return jMJwZ(rNBr2J6(), "https://storefront.paytm.com/v2/h/to-self-page");
    }

    public final String dNE3s() {
        return this.u4hrVG5i;
    }

    public final int dPwO8aR() {
        return iKLSkMU1(ioVdxLDA(), 30);
    }

    public final String dUMDR3() {
        return (String) this.k3b39g5.getValue();
    }

    public final String dalcauvV() {
        return jMJwZ(vZVj6pRS(), "https://storefront.paytm.com/v2/h/eas-three-dot-menu");
    }

    public final boolean dq5uT66() {
        return cC1u7(this.rGuJugJ, true);
    }

    public final String dqdxF() {
        return (String) this.o2Yc6s8.getValue();
    }

    public final boolean dtqdTx() {
        return cC1u7(this.aNB31q, false);
    }

    public final boolean dxmdhl6() {
        return cC1u7(this.ax4dV, false);
    }

    public final String e6J7pX() {
        return jMJwZ(this.rrOpSI, "{\"data\":[{\"logo\":\"upi\",\"value\":true},{\"logo\":\"rupay\",\"value\":true},{\"logo\":\"autopay\",\"value\":true}]}");
    }

    public final boolean eKMa02P() {
        return cC1u7(gmzPK(), false);
    }

    public final boolean eYV4OT() {
        return cC1u7(this.bsO5Vo, false);
    }

    public final List eeLOeo0r() {
        String strJMJwZ = jMJwZ(p7HVIC(), "U30-O4,U30-O2");
        if (StringsKt.isBlank(strJMJwZ)) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) strJMJwZ, new String[]{","}, false, 0, 6, (Object) null);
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

    public final ArrayList eexffCIX() {
        List listEmptyList;
        String strJMJwZ = jMJwZ(vzUOf(), "");
        if (strJMJwZ.length() == 0) {
            return new ArrayList();
        }
        List<String> listSplit = new Regex(",").split(strJMJwZ, 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                }
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        return new ArrayList(Arrays.asList(Arrays.copyOf(strArr, strArr.length)));
    }

    public final String egwiL() {
        return (String) this.hk3cm.getValue();
    }

    public final boolean ekiPo() {
        return cC1u7(this.sgCXktTD, false);
    }

    public final boolean ewis9() {
        return cC1u7(this.sMxPLer, false);
    }

    public final String f65E22u() {
        return jMJwZ(dqdxF(), this.rOicYIrx);
    }

    public final boolean f6F84m(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, fgJ48());
    }

    public final boolean fNlKEW8() {
        return cC1u7(this.aB0u11, false);
    }

    public final String fRUMnd() {
        return (String) this.kHUok5hr.getValue();
    }

    public final String fUgw8K() {
        String str;
        if (qH1ZRC()) {
            str = this.jcL6PiUV + this.mnnFu;
        } else {
            str = this.ahxwvx7 + this.mnnFu;
        }
        return jMJwZ(this.ouycaSm, str);
    }

    public final String fdmP9GD() {
        return (String) this.fJF5ikJ.getValue();
    }

    public final String fgJ48() {
        return (String) this.mpAwBV.getValue();
    }

    public final String fhDfH() {
        return jMJwZ(jG3Kcwxd(), "https://securegw-online.paytm.in/merchant-status/HANDLER_INTERNAL/TXNSTATUS/APP");
    }

    public final boolean fhuc3() {
        return cC1u7(hE6Cgm(), true);
    }

    public final boolean fl0uGCpi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, egwiL());
    }

    public final String fuOP47Cb() {
        return jMJwZ(this.zlPyDfl, qH1ZRC() ? "{\"timer\":{\"scan\":40000,\"intent\":40000,\"collect\":40000,\"custId\":40000,\"vpa\":40000,\"default\":40000}}" : "{\"timer\":{\"scan\":6000,\"intent\":6000,\"collect\":6000,\"custId\":6000,\"vpa\":6000,\"international\":15000,\"default\":6000}}");
    }

    public final int gCEutX() {
        return iKLSkMU1(this.supclA, 4);
    }

    public final String gQqCm() {
        return jMJwZ(this.hOK23P5, "{\"is_retry_enable\": true, \"retry_count\": 1 ,\"multiplier\": 0}");
    }

    public final int gSaZIdj() {
        return this.yFlnvGrD;
    }

    public final boolean gTWZq6s() {
        return this.wbdsoq;
    }

    public final String gW1Jxr() {
        return (String) this.mtvoSHYx.getValue();
    }

    public final int gWHlGdCk() {
        return iKLSkMU1(this.eLbhX59K, 2000);
    }

    public final int gYrer6() {
        return iKLSkMU1(lxTJQA(), 20);
    }

    public final String gmzPK() {
        return (String) this.xh7Miikf.getValue();
    }

    public final String gzG2nSGx() {
        return (String) this.dSqtT.getValue();
    }

    public final boolean h8vFiYqL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, sTQ00MK());
    }

    public final String hE6Cgm() {
        return (String) this.xaBTL6e.getValue();
    }

    public final String hPPIn() {
        return (String) this.p5ixf7A.getValue();
    }

    public final boolean hbAvDA5() {
        return cC1u7(tsE7SX(), false);
    }

    public final String hob1ko() {
        return this.pv6OM;
    }

    public final String hvhb3() {
        return (String) this.q621agW.getValue();
    }

    public final String i1TWm() {
        return jMJwZ(this.egsKh, qH1ZRC() ? this.ceTXybVl : this.d3penA);
    }

    public final String i2VlO() {
        return (String) this.j7Fl83.getValue();
    }

    public final String i79wcYC() {
        return (String) this.hykDcAq.getValue();
    }

    public final String iAHTCl() {
        return (String) this.wsnPLH.getValue();
    }

    public final String iAc5tE() {
        return jMJwZ(this.rCZ0V, "{\"mt_to_self_ppbl_enable_automatic_fetch_balance\":false,\"mt_to_self_proceed_to_eas\":false,\"mt_to_self_freeze_info_background\":\"#FFEBEF\", \"mt_to_self_show_freeze_banner\": true}");
    }

    public final int iKLSkMU1(String str, int i10) {
        return SvaBAkIt.aXYSYCVY.eLbhX59K().getIntfromGTM(str, i10);
    }

    public final String iSYsk6K() {
        return jMJwZ(xINpNt2d(), "{\n              \"scan\": { \"txnCount\": 5, \"days\": 30, \"txnTypes\": [4] },\n              \"gold_coin\": { \"txnCount\": 5, \"days\": 30, \"txnTypes\": [1, 4] }\n            }");
    }

    public final boolean idA9qq() {
        return cC1u7(this.mbqfW, false);
    }

    public final String ioVdxLDA() {
        return (String) this.pwNLHN6.getValue();
    }

    public final String iu8f9oI() {
        return this.rjEcYLh;
    }

    public final String j22Ow9vN() {
        return jMJwZ(this.jdF33N, "paytmmp://contactus");
    }

    public final String jG3Kcwxd() {
        return (String) this.iQJlO.getValue();
    }

    public final boolean jHUNSAOY(Context context, String featureName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.ivfTYNl(context, featureName);
    }

    public final String jHZuq() {
        return jMJwZ(this.pGHyP, "");
    }

    public final String jLPNJQ() {
        return jMJwZ(ca3iT(), qH1ZRC() ? "https://api-staging.paytm.com/combination/ext/v1/fetch/bank/health" : "https://upi.paytm.com/combination/ext/v1/fetch/bank/health");
    }

    public final String jMJwZ(String str, String str2) {
        String stringfromGTM = SvaBAkIt.aXYSYCVY.eLbhX59K().getStringfromGTM(str, str2);
        return stringfromGTM == null ? "" : stringfromGTM;
    }

    public final String jU0WYe() {
        return (String) this.iqeJCB.getValue();
    }

    public final String jZtQfzH() {
        return (String) this.bJd1xA.getValue();
    }

    public final String jac3rpKK() {
        return (String) this.cS1hSU.getValue();
    }

    public final String jbJcSKo() {
        return jMJwZ(this.eszJ2B0a, "https://pwebassets.paytm.com/ocl-upi/upi/images/merchant-logo/");
    }

    public final String jbLylZb7() {
        return (String) this.t6NhO2.getValue();
    }

    public final String jeZdGEk() {
        return this.nMgzJAb;
    }

    public final long jjhZYMmG() {
        return iKLSkMU1(this.yiLiUsMh, SDKConstants.DEFAULT_TIMEOUT_15);
    }

    public final boolean jm5yZfKh(String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            String string = StringsKt.trim((CharSequence) str).toString();
            ArrayList arrayListEexffCIX = eexffCIX();
            if (arrayListEexffCIX != null && arrayListEexffCIX.isEmpty()) {
                return false;
            }
            Iterator it2 = arrayListEexffCIX.iterator();
            while (it2.hasNext()) {
                if (StringsKt.equals(StringsKt.trim((CharSequence) it2.next()).toString(), string, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean jpIDt(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, csdTuPIG());
    }

    public final boolean k1LND7E1(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, this.rFPiQv6);
    }

    public final boolean k5jtefQd() {
        return cC1u7(this.sVizei, l67YuttP());
    }

    public final String kEFka3() {
        return (String) this.jAMNa31d.getValue();
    }

    public final String kZTVc() {
        return jMJwZ(this.eImdmIyv, "https://storefront.paytm.com/v2/h/ump-money-transfer-post-txn-page");
    }

    public final String kbvYIwF() {
        return (String) this.lRish.getValue();
    }

    public final Map kizXFy(String str) {
        try {
            if (!StringsKt.isBlank(str)) {
                JSONObject jSONObject = new JSONObject(str);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkedHashMap.put(next, Integer.valueOf(jSONObject.getInt(next)));
                }
                if (!linkedHashMap.isEmpty()) {
                    return linkedHashMap;
                }
            }
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
        }
        return this.e0iijGfH;
    }

    public final boolean l67YuttP() {
        return cC1u7(this.m7KrVcu, false);
    }

    public final int l7N8t() {
        return iKLSkMU1(pOWyalWZ.ivfTYNl(), 3000);
    }

    public final boolean lCjgB6Qn(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, w3z30k());
    }

    public final boolean lF33E() {
        return cC1u7(this.jNLC3lHE, true);
    }

    public final String lMYBjm1Z() {
        return this.roOlr;
    }

    public final int lOS5q() {
        return iKLSkMU1(this.iQPti, 60);
    }

    public final String ldrPnFf5() {
        return (String) this.ixFdeR.getValue();
    }

    public final boolean loUCr(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, this.zqwV0);
    }

    public final String lw3QOa() {
        return (String) this.oZ7qYn.getValue();
    }

    public final String lxTJQA() {
        return (String) this.owktvLvb.getValue();
    }

    public final String lyNDS() {
        return (String) this.lJEvO.getValue();
    }

    public final String m9CVKvQy() {
        return jMJwZ(this.yeAakhkZ, "paytmmp://upi?featuretype=bank_account_linking");
    }

    public final boolean mC2esWGU() {
        return cC1u7(neHFWC(), true);
    }

    public final boolean mEx3H(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, pOWyalWZ.rjljd6i());
    }

    public final List mHsPVeZ1() {
        List listSplit$default = StringsKt.split$default((CharSequence) jMJwZ(gW1Jxr(), "T01"), new String[]{","}, false, 0, 6, (Object) null);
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

    public final String mMP995() {
        return jMJwZ(pz7TsV(), "");
    }

    public final String mOqPmzTu() {
        return (String) this.e6rmnLZn.getValue();
    }

    public final boolean mVdmkF(String segment) {
        Intrinsics.checkNotNullParameter(segment, "segment");
        return cC1u7(segment, false);
    }

    public final String mVyDwN() {
        return jMJwZ(this.ydGaB1bU, "upi/v2/ext/mandate/authorize");
    }

    public final boolean mWpOmnr5() {
        return cC1u7(z4RQA(), false);
    }

    public final int mam7B() {
        return iKLSkMU1(puVo4fuE(), 5);
    }

    public final String mmRtg() {
        return jMJwZ(this.mTWLV, "{\"mt_self_transfer_show_other_bank_branch_address_info\":false,\"mt_self_transfer_show_account_verified_name_info\":false,\"mt_self_transfer_show_savings_or_current_account_type_info\":false}");
    }

    public final String n9X1Hwmn() {
        return jMJwZ(this.gA0EO, this.jwHWK);
    }

    public final String nDrscDv() {
        return (String) this.mdZSo.getValue();
    }

    public final String nQhc4EwB() {
        return jMJwZ(aunfN(), "https://assetscdn1.paytm.com/images/catalog/view_item/2952399/11558788396517.png");
    }

    public final int nZA6mbkU() {
        return iKLSkMU1(vo5p9AUA(), 75);
    }

    public final boolean nZssKt() {
        return cC1u7(this.sgXstV, false);
    }

    public final boolean ncaY0ovd(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, ldrPnFf5());
    }

    public final String neHFWC() {
        return (String) this.bbHLTg0.getValue();
    }

    public final boolean ngYtJ1cC() {
        return cC1u7("mt_pps_post_anim_refresh", false);
    }

    public final String nhkrxQ() {
        return (String) this.tLvuDX9.getValue();
    }

    public final String nimiGA() {
        return (String) this.jQ1un5PA.getValue();
    }

    public final String njNibPNp() {
        return this.oG3PNj;
    }

    public final boolean oBgel(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, sRtu3PUY());
    }

    public final boolean oTNo2() {
        return cC1u7(this.fIz14cTt, dtqdTx());
    }

    public final boolean oXxpXY() {
        return cC1u7(cOkM2(), false);
    }

    public final String ovlLw() {
        return jMJwZ(d1Kf5(), this.vtWRdB6);
    }

    public final String p6iT88D() {
        return jMJwZ(fdmP9GD(), "");
    }

    public final String p7HVIC() {
        return (String) this.aaT6EaG.getValue();
    }

    public final int p9kPGd() {
        return iKLSkMU1(pOWyalWZ.oZ7qYn(), 1500);
    }

    public final String pJRO5() {
        return jMJwZ(this.c1pvtY, "paytmmp://homepage_primary");
    }

    public final ArrayList pLwVUFgf() {
        List listEmptyList;
        String strJMJwZ = jMJwZ(this.e13FQ6, "6010,6013,7407,7408,7409,6011,6051,6211,7322,7800,7801,7995,7802,9406,4829,0000,6012");
        if (strJMJwZ.length() == 0) {
            return new ArrayList();
        }
        List<String> listSplit = new Regex(",").split(strJMJwZ, 0);
        if (listSplit.isEmpty()) {
            listEmptyList = CollectionsKt.emptyList();
        } else {
            ListIterator<String> listIterator = listSplit.listIterator(listSplit.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    listEmptyList = CollectionsKt.take(listSplit, listIterator.nextIndex() + 1);
                }
            }
            listEmptyList = CollectionsKt.emptyList();
        }
        String[] strArr = (String[]) listEmptyList.toArray(new String[0]);
        return new ArrayList(Arrays.asList(Arrays.copyOf(strArr, strArr.length)));
    }

    public final String pShAnnp() {
        return jMJwZ(this.myMyVU, "v2/ext/transaction/mini-stmt");
    }

    public final String pVONR3() {
        return this.nZaGFW;
    }

    public final boolean pWVfDNv(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, hPPIn());
    }

    public final String pdXyh7Bq() {
        return (String) this.k85yoboL.getValue();
    }

    public final boolean pl7gz() {
        return cC1u7(this.rtsRj, true);
    }

    public final List pnM8H() {
        String strJMJwZ = jMJwZ(jac3rpKK(), "UPIHELP");
        if (StringsKt.isBlank(strJMJwZ)) {
            return CollectionsKt.emptyList();
        }
        List listSplit$default = StringsKt.split$default((CharSequence) strJMJwZ, new String[]{","}, false, 0, 6, (Object) null);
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

    public final String puVo4fuE() {
        return (String) this.rJZoEBN.getValue();
    }

    public final String pz7TsV() {
        return (String) this.xtDvlagA.getValue();
    }

    public final boolean qH1ZRC() {
        net.one97.paytm.pluginupi.MY3jR mY3jR = net.one97.paytm.pluginupi.MY3jR.eszJ2B0a;
        if (mY3jR.osx7Pl0E() == null) {
            return false;
        }
        Boolean bool = Boolean.TRUE;
        Xj.RFQ3AA8 rfq3aa8Osx7Pl0E = mY3jR.osx7Pl0E();
        Intrinsics.checkNotNull(rfq3aa8Osx7Pl0E);
        return Intrinsics.areEqual(bool, rfq3aa8Osx7Pl0E.isStaging());
    }

    public final int qIFPdAS() {
        return iKLSkMU1(unpHX(), 10080);
    }

    public final String qIyFhFZs() {
        String str = this.f4bPf;
        String strOqgjooY = UpiGTMLoader.pv6OM().oqgjooY();
        Intrinsics.checkNotNullExpressionValue(strOqgjooY, "getDefaultBffCheckStatusUrl(...)");
        return jMJwZ(str, strOqgjooY);
    }

    public final String qLTwSRg() {
        return (String) this.ksKCnVS.getValue();
    }

    public final String qOG2riO() {
        return jMJwZ(zigsCJW(), Ae.AAnYcst.eszJ2B0a.osx7Pl0E());
    }

    public final int qfNLGfG(String str) {
        return SvaBAkIt.aXYSYCVY.eLbhX59K().getIntfromGTM(str, 0);
    }

    public final boolean qg4zObi(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, pOWyalWZ.zDWsfFRp());
    }

    public final String quq9gmL() {
        return (String) this.ygu2r.getValue();
    }

    public final long rIHX3(String str, long j10) {
        return SvaBAkIt.aXYSYCVY.eLbhX59K().qLLw0g(str, j10);
    }

    public final long rJf1uA1G() {
        return rIHX3(cD2sVQK(), BonusExtensionDefaults.MILLIS_PER_HOUR);
    }

    public final String rNBr2J6() {
        return (String) this.n40GqHTQ.getValue();
    }

    public final boolean rVUZ0kT() {
        return cC1u7(this.wtGiK9b, true);
    }

    public final String rVVCuD() {
        return (String) this.pe41HzYS.getValue();
    }

    public final boolean rezJjFJo(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, pOWyalWZ.dUI84());
    }

    public final String rmtav5sj() {
        return jMJwZ(this.dQccS3, "");
    }

    public final boolean rnrPz2FW(String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            String string = StringsKt.trim((CharSequence) str).toString();
            List listVuQglJb = vuQglJb();
            if ((listVuQglJb instanceof Collection) && listVuQglJb.isEmpty()) {
                return false;
            }
            Iterator it2 = listVuQglJb.iterator();
            while (it2.hasNext()) {
                if (StringsKt.equals((String) it2.next(), string, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final String rpQQ1bZ() {
        return jMJwZ(this.oFBLnx7, qH1ZRC() ? "{\"timer\":{\"scan\":20000,\"intent\":30000,\"collect\":30000,\"custId\":30000,\"vpa\":30000,\"default\":40000}}" : "{\"timer\":{\"scan\":6000,\"intent\":6000,\"collect\":6000,\"custId\":6000,\"vpa\":6000,\"international\":15000,\"default\":6000}}");
    }

    public final String rq4qoQ() {
        return this.rE2D9ww;
    }

    public final int s7zrvy2V() {
        return iKLSkMU1(wAaBOFLE(), 0);
    }

    public final String sKXAQ1t() {
        return jMJwZ(gzG2nSGx(), "paytmmp://mini-app?aId=7ee85e9b76c544f59ccc0c8b5fcdd655&data=eyJzcGFyYW1zIjp7ImNhblB1bGxEb3duIjpmYWxzZSwic2hvd1RpdGxlQmFyIjpmYWxzZSwicGF5dG1DaGFuZ2VTdGF0dXNCYXJDb2xvciI6IiNjZWVjZmYiLCJzdGF0dXNCYXJTdHlsZSI6MX0sInBhdGgiOiIvIy9tdC91cGktbGl0ZS9iYW5rLXNlbGVjdGlvbiJ9");
    }

    public final String sRtu3PUY() {
        return (String) this.pYrsb.getValue();
    }

    public final String sTQ00MK() {
        return (String) this.nuVNgEgU.getValue();
    }

    public final boolean sgsBv() {
        return cC1u7(nDrscDv(), false);
    }

    public final double sisiEl() {
        return iKLSkMU1(this.wzitIAJ8, 0);
    }

    public final int sjlceay() {
        return iKLSkMU1(this.aJzbOa5L, 2);
    }

    public final boolean smw6jwGK() {
        return cC1u7(lyNDS(), true);
    }

    public final boolean sxFvHXY() {
        return cC1u7(kEFka3(), true);
    }

    public final String t6vEnjR() {
        return jMJwZ(yTL1Gt(), "https://securegw-online.paytm.in/theia/api/v1/processTransaction");
    }

    public final String tEbMphw() {
        return (String) this.eS7gMnr.getValue();
    }

    public final boolean tGEOvI2() {
        return cC1u7(nhkrxQ(), true);
    }

    public final String tsE7SX() {
        return (String) this.pRC4y.getValue();
    }

    public final String tsmgBj0M() {
        return jMJwZ(this.pXVfQS, "{\"eas_surface_errors\":[{\"cta_list_multiple\":[{\"action\":\"try_another_account\",\"type\":\"primary\"},{\"action\":\"try_lower_amount\",\"type\":\"secondary\"},{\"action\":\"dismiss\",\"type\":\"tertiary\"}],\"cta_list_single\":[{\"action\":\"retry\",\"type\":\"primary\"}],\"error_code\":\"U30-Z9\"},{\"cta_list_multiple\":[{\"action\":\"reset_pin\",\"type\":\"primary\"},{\"action\":\"try_another_account\",\"type\":\"secondary\"},{\"action\":\"dismiss\",\"type\":\"tertiary\"}],\"cta_list_single\":[{\"action\":\"reset_pin\",\"type\":\"primary\"},{\"action\":\"retry\",\"type\":\"secondary\"}],\"error_code\":\"U30-Z6\"},{\"cta_list_multiple\":[{\"action\":\"retry\",\"type\":\"primary\"},{\"action\":\"dismiss\",\"type\":\"tertiary\"}],\"cta_list_single\":[{\"action\":\"retry\",\"type\":\"primary\"}],\"error_code\":\"U30-ZM\"},{\"cta_list_multiple\":[{\"action\":\"retry\",\"type\":\"primary\"},{\"action\":\"open_keyboard\",\"type\":\"tertiary\"}],\"cta_list_single\":[{\"action\":\"retry\",\"type\":\"primary\"}],\"error_code\":\"-1\"}]}");
    }

    public final int uahdTd() {
        return iKLSkMU1(quq9gmL(), 2);
    }

    public final Set um2Aw() {
        List listSplit$default = StringsKt.split$default((CharSequence) jMJwZ(pOWyalWZ.osx7Pl0E(), "UPI_LITE,UPICIRCLE"), new char[]{','}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default, 10));
        Iterator it2 = listSplit$default.iterator();
        while (it2.hasNext()) {
            String upperCase = StringsKt.trim((CharSequence) it2.next()).toString().toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            arrayList.add(upperCase);
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (((String) obj).length() > 0) {
                arrayList2.add(obj);
            }
        }
        return CollectionsKt.toSet(arrayList2);
    }

    public final String unpHX() {
        return (String) this.xAepMXB.getValue();
    }

    public final boolean ut8kMkOs(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, this.uGNMI);
    }

    public final String utI2b6() {
        return jMJwZ(qLTwSRg(), "");
    }

    public final String uvpAZ() {
        return jMJwZ(ytgMq(), "");
    }

    public final String v5dmPkk() {
        return jMJwZ(i2VlO(), "paytmmp://pay-scanqr?&utm_medium=pps_back_cta");
    }

    public final String v89owQ() {
        return jMJwZ(this.tF6en9aP, "https://storefront.paytm.com/v2/h/scan-pay-post-txn-page");
    }

    public final String v8p4FNN() {
        return jMJwZ(lw3QOa(), "");
    }

    public final int vOPeUOp() {
        return iKLSkMU1(this.zgyCN88q, 100);
    }

    public final int vX83xAS8() {
        return iKLSkMU1(this.r5PETn, 4);
    }

    public final String vZVj6pRS() {
        return (String) this.ueK9oLv.getValue();
    }

    public final String vdTItb1() {
        return this.jwHWK;
    }

    public final String verQq() {
        return jMJwZ(zYD7SXW6(), "504");
    }

    public final boolean vjNfR5j(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, pOWyalWZ.eLbhX59K());
    }

    public final String vo5p9AUA() {
        return (String) this.kwniG.getValue();
    }

    public final String vskcqLTQ() {
        return (String) this.ywA25jds.getValue();
    }

    public final List vuQglJb() {
        List listSplit$default = StringsKt.split$default((CharSequence) jMJwZ(this.o8XBpFs, "LIVE"), new String[]{","}, false, 0, 6, (Object) null);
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
        if (arrayList2.isEmpty()) {
            List listSplit$default2 = StringsKt.split$default((CharSequence) "LIVE", new String[]{","}, false, 0, 6, (Object) null);
            arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
            Iterator it3 = listSplit$default2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(StringsKt.trim((CharSequence) it3.next()).toString());
            }
        }
        return arrayList2;
    }

    public final Set vvJ24K() {
        String strJMJwZ = jMJwZ(this.hOufK, "INT-8013,INT-8014,INT-8015,INT-8016,ZM");
        List listSplit$default = StringsKt.split$default((CharSequence) (StringsKt.isBlank(strJMJwZ) ? "INT-8013,INT-8014,INT-8015,INT-8016,ZM" : strJMJwZ), new String[]{","}, false, 0, 6, (Object) null);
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
        return CollectionsKt.toSet(arrayList2);
    }

    public final String vzUOf() {
        return (String) this.fxjjp3L.getValue();
    }

    public final String w3z30k() {
        return (String) this.mO2eijT.getValue();
    }

    public final String w8CBmK() {
        return jMJwZ("oauth_set_device_lock_deeplink", "paytmmp://login?screen=verifyOrActivateOrSetAppLock&requestCode=%d&title=%s&verticalName=%s&isInvokedFromAppLockOnDemandFlow=%b");
    }

    public final String wAaBOFLE() {
        return (String) this.znIff.getValue();
    }

    public final String wF4dOnYr() {
        return jMJwZ(vskcqLTQ(), "paytmmp://mini-app?aId=3e27a3eae1834d5c886e42594189574e&data=eyJzcGFyYW1zIjp7InBheXRtU2hvd1RpdGxlQmFyIjpmYWxzZX0sInBhdGgiOiIvaDVjYXNoYmFjay92MS9pbmRleC5odG1sIy9nb2xkLXJlZGVtcHRpb24ifQ==");
    }

    public final boolean wPmIc() {
        return cC1u7(xnFvJEz(), false);
    }

    public final String x1WJE9FH() {
        return jMJwZ(dUMDR3(), "{\"UPI_DEEPLINK\":9,\"LINK_PAYMENT\":9}");
    }

    public final String x2wCHV() {
        return (String) this.iH2Sq1o7.getValue();
    }

    public final String x7Pg0Y() {
        return jMJwZ(this.aXYSYCVY, "https://pwebassets.paytm.com/ocl-upi/upi/images/merchant-logo/");
    }

    public final String xAtQNfA() {
        return (String) this.hdY4U1I.getValue();
    }

    public final p199gf.GU39Hcg xDFeab8G() {
        List listSplit$default = StringsKt.split$default((CharSequence) jMJwZ(this.oqgjooY, "18|12,13|6013"), new String[]{"|"}, false, 0, 6, (Object) null);
        try {
            if (listSplit$default.size() == 3 && !StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{","}, false, 0, 6, (Object) null).isEmpty() && !StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{","}, false, 0, 6, (Object) null).isEmpty() && !StringsKt.split$default((CharSequence) listSplit$default.get(2), new String[]{","}, false, 0, 6, (Object) null).isEmpty()) {
                List listSplit$default2 = StringsKt.split$default((CharSequence) listSplit$default.get(0), new String[]{","}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
                Iterator it2 = listSplit$default2.iterator();
                while (it2.hasNext()) {
                    arrayList.add(StringsKt.trim((CharSequence) it2.next()).toString());
                }
                List listSplit$default3 = StringsKt.split$default((CharSequence) listSplit$default.get(1), new String[]{","}, false, 0, 6, (Object) null);
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default3, 10));
                Iterator it3 = listSplit$default3.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(StringsKt.trim((CharSequence) it3.next()).toString());
                }
                List listSplit$default4 = StringsKt.split$default((CharSequence) listSplit$default.get(2), new String[]{","}, false, 0, 6, (Object) null);
                ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default4, 10));
                Iterator it4 = listSplit$default4.iterator();
                while (it4.hasNext()) {
                    arrayList3.add(StringsKt.trim((CharSequence) it4.next()).toString());
                }
                return new p199gf.GU39Hcg(arrayList, arrayList2, arrayList3);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public final String xINpNt2d() {
        return (String) this.xtQACAHT.getValue();
    }

    public final String xKNXp() {
        return jMJwZ(this.nyeBEo, "https://storefront.paytm.com/v2/h/android-p2p-+-3p-p2m");
    }

    public final String xcLzV() {
        return jMJwZ(this.gbFHS2, "1");
    }

    public final boolean xdu68() {
        return cC1u7(bBHqyf(), false);
    }

    public final String xnFvJEz() {
        return (String) this.eGN7m5.getValue();
    }

    public final boolean y2LsG() {
        return cC1u7(jU0WYe(), false);
    }

    public final String yTL1Gt() {
        return (String) this.r1Qlf.getValue();
    }

    public final ArrayList yTRok27e() {
        String strJMJwZ = jMJwZ(this.wZvYQ, this.akPTh9t);
        if (strJMJwZ.length() == 0) {
            return null;
        }
        List listSplit$default = StringsKt.split$default((CharSequence) strJMJwZ, new String[]{","}, false, 0, 6, (Object) null);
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
        LinkedHashSet linkedHashSet = new LinkedHashSet(arrayList2);
        if (linkedHashSet.isEmpty()) {
            return null;
        }
        return new ArrayList(linkedHashSet);
    }

    public final boolean yfybksym(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, this.eeGvX4e);
    }

    public final boolean yhZm6(String str) {
        if (str != null && !StringsKt.isBlank(str)) {
            String string = StringsKt.trim((CharSequence) str).toString();
            List listPnM8H = pnM8H();
            if ((listPnM8H instanceof Collection) && listPnM8H.isEmpty()) {
                return false;
            }
            Iterator it2 = listPnM8H.iterator();
            while (it2.hasNext()) {
                if (StringsKt.equals((String) it2.next(), string, true)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean ymaVJO(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, fRUMnd());
    }

    public final String ytgMq() {
        return (String) this.kYt7w.getValue();
    }

    public final String z4RQA() {
        return (String) this.zY0gbzI.getValue();
    }

    public final boolean z8FYmQ() {
        return cC1u7(kbvYIwF(), false);
    }

    public final boolean zECWbFJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, nimiGA());
    }

    public final boolean zJbzlQN() {
        return cC1u7(tEbMphw(), false);
    }

    public final boolean zQo6G(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return net.one97.paytm.pluginupi.common.utils.ECK8f.eszJ2B0a.zDWsfFRp(context, pdXyh7Bq());
    }

    public final String zYD7SXW6() {
        return (String) this.rxiMtKDl.getValue();
    }

    public final Map ziEMq() {
        try {
            return kizXFy(jMJwZ(this.fDw2PHn, ""));
        } catch (Exception e10) {
            net.one97.paytm.pluginupi.common.utils.ZKBAd.zDWsfFRp(e10);
            return this.e0iijGfH;
        }
    }

    public final String zigsCJW() {
        return (String) this.kuaYnerb.getValue();
    }

    public final String zmu1x() {
        return jMJwZ(c7YX1WU9(), "{\"sendCommonPayEvent\":false,\"sendAppPayEvent\":false,\"sendCheckStatusEvent\":false,\"sendCollectAuthEvent\":false}");
    }
}
