package p227hc;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.android.volley.VolleyError;
import com.paytm.contactsSdk.ContactsSdk;
import com.paytm.integrity.standard.StandardIntegrity;
import com.paytm.network.CJRCommonNetworkCall;
import com.paytm.network.listener.PaytmCommonApiListener;
import com.paytm.network.model.IJRPaytmDataModel;
import com.paytm.network.model.NetworkCustomError;
import com.paytm.network.utils.NetworkModule;
import com.paytm.notification.GU39Hcg;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import com.paytmbank.upgradeKyc.utils.KycSharedPrefs;
import com.paytmbank.walletnew.passbook.statementDownload.activity.StatementDownloadActivity;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
import com.paytmbank.walletnew.utilitycommon.CJRWalletManager;
import java.util.HashMap;
import java.util.concurrent.Executors;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import net.one97.paytm.app.CJRJarvisApplication;
import net.one97.paytm.app.U080F;
import net.one97.paytm.common.entity.shopping.CJRHomePageItem;
import net.one97.paytm.deeplink.ChatDeepLinkHandler;
import net.one97.paytm.deeplink.FtRxP0tp;
import net.one97.paytm.deeplink.PDDeeplinkHandler;
import net.one97.paytm.deeplink.UjGBKKw;
import net.one97.paytm.eventflux.EventType;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.oauth.OauthModule;
import net.one97.paytm.oauth.utils.HicDZW;
import net.one97.paytm.oauth.utils.OAuthPreferenceHelper;
import net.one97.paytm.pluginupi.common.utils.ZTkvew3;
import net.one97.paytm.pps.Jg4Z0Io9;
import net.one97.paytm.referral.utility.CommonUtility;
import net.one97.paytm.searchv2.storage.db.RecentSearchDatabase;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.utils.BgOcqi;
import net.one97.paytm.utils.Bv3FS;
import net.one97.paytm.utils.CPitRVD;
import net.one97.paytm.utils.O0DWnU;
import net.one97.paytm.utils.PGzD6265;
import net.one97.paytm.utils.S9Hj6Bxi;
import net.one97.storefront.utils.SFCacheUtils;
import net.one97.storefront.utils.SFUtils;
import p021ai.protectt.app.security.main.AppProtecttInteractor;
import p475pg.Gyx10a;
import p497q7.AliKj1I;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class LNd998w {
    public static void dUI84(Activity activity) {
        C6.AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(activity.getApplicationContext());
        aAnYcstAXYSYCVY.oZ7qYn(SFMiYa.PASSBOOK_SUBWALLET_OFFLINE, true);
        aAnYcstAXYSYCVY.oZ7qYn("passbook_offline", true);
        net.one97.paytm.passbook.AAnYcst.aXYSYCVY().deleteUthCacheData(true);
        p263ii.AAnYcst.eszJ2B0a.eszJ2B0a(p263ii.MY3jR.LOG_OUT, false, "", Boolean.TRUE);
    }

    public static void eLbhX59K(Activity activity) {
        C6.AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(activity.getApplicationContext());
        aAnYcstAXYSYCVY.wtGiK9b("sso_token=", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("wallet_sso_token=", null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.ENCRYPTED_SSO_TOKEN, null, true);
        OauthModule.ivfTYNl();
    }

    public static void ivfTYNl(Activity activity) {
        C6.AAnYcst aAnYcstYxejkub = C6.AAnYcst.yxejkub(activity.getApplicationContext(), CJRCommonNetworkCall.VerticalId.CASHBACK);
        aAnYcstYxejkub.eTQUrp("scratch_card_count", -1, false);
        aAnYcstYxejkub.eImdmIyv("has_next", false, false);
        aAnYcstYxejkub.rJCQt16("scratch_card_count", -1, false);
        aAnYcstYxejkub.qLLw0g("has_next", false, false);
    }

    public static void jAM6dcNA(Activity activity) {
        yxejkub(activity, "signOutH5", null, null, null);
        rtsRj(activity, false);
    }

    public static void mTWLV(Activity activity, boolean z10, VolleyError volleyError) {
        yxejkub(activity, "signOut", "" + z10, volleyError, null);
    }

    public static void oZ7qYn() {
        try {
            Jg4Z0Io9.oyaOvpOs(null);
        } catch (Exception unused) {
        }
    }

    public static void osx7Pl0E(Context context) {
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(context.getApplicationContext());
        aAnYcstEszJ2B0a.wtGiK9b("h5_referrer_name", "", false);
        aAnYcstEszJ2B0a.wtGiK9b("h5_referrer_custid", "", false);
    }

    public static void oyaOvpOs(final Activity activity, boolean z10, NetworkCustomError networkCustomError) {
        yxejkub(activity, "signOutNetworkCustomError", "" + z10, networkCustomError, null);
        Lx1jI.pv6OM(activity.getApplicationContext());
        ContactsSdk.INSTANCE.onLogout();
        eLbhX59K(activity);
        JQAVH.eszJ2B0a.ceTXybVl(activity);
        uTIfLNK0(activity);
        BgOcqi.aXYSYCVY(activity);
        try {
            Ac.AAnYcst.zDWsfFRp(activity);
        } catch (Exception unused) {
        }
        Intent intent = new Intent();
        intent.setAction("paytm_app_logout");
        aedbszp.MY3jR.aXYSYCVY(activity).zDWsfFRp(intent);
        OAuthPreferenceHelper.eszJ2B0a.pXVfQS(true);
        OauthModule.uTIfLNK0().publishEventFluxEvent(EventType.OAUTH_USER_LOGGED_IN, false);
        HicDZW.eszJ2B0a.sVizei(-1L);
        new CJRHomePageItem().setUrl(CPitRVD.aXYSYCVY(activity.getApplicationContext()).bsO5Vo("home_url", "", true));
        com.paytm.taskpilot.JQAVH.oZ7qYn(activity.getApplicationContext()).eLbhX59K("remove_expired_item");
        SFCacheUtils.deleteAllItems(new MY3jR());
        SFCacheUtils.deleteAllRecentCacheItems(new AAnYcst());
        SFUtils.INSTANCE.deleteAllCachedCTItems(new RFQ3AA8());
        net.one97.paytm.homepage.utils.MY3jR.eLbhX59K().eszJ2B0a();
        Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: hc.RFQ3AA8
            @Override // java.lang.Runnable
            public final void run() {
                RecentSearchDatabase.INSTANCE.eLbhX59K(activity.getApplicationContext()).bsO5Vo().deleteAllItem();
            }
        });
        Ac.AAnYcst.eLbhX59K(activity, SFMiYa.FILE_HEADER_FREQUENT_ORDER_LIST);
        net.one97.paytm.common.utils.RFQ3AA8.eszJ2B0a.eszJ2B0a();
        Vj.MY3jR.oZ7qYn(activity).zPJpxWz(true);
        p540rl.MY3jR.aXYSYCVY(activity, "upi_recent_txns");
        p540rl.MY3jR.aXYSYCVY(activity, Ac.RFQ3AA8.GTM_QUICK_PAY_VALUE);
        PGzD6265.ceTXybVl(activity, false);
        On.MY3jR.eszJ2B0a(activity);
        On.LNd998w.eszJ2B0a();
        On.RFQ3AA8.eszJ2B0a().eLbhX59K(false);
        q1ORKN(activity);
        dUI84(activity);
        rjljd6i(activity);
        zPJpxWz(activity);
        if (!AliKj1I.eszJ2B0a()) {
            Bv3FS.eszJ2B0a(activity, true);
        }
        PGzD6265.ivfTYNl(activity);
        net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().eLbhX59K();
        CommonUtility.eszJ2B0a.rjljd6i();
        aedbszp.MY3jR.aXYSYCVY(activity).zDWsfFRp(new Intent("action_update_login_status"));
        try {
            GU39Hcg.aXYSYCVY.nyeBEo();
        } catch (Exception unused2) {
        }
        try {
            AppProtecttInteractor.INSTANCE.updateCustRefIdAPI("");
        } catch (Exception unused3) {
        }
        oZ7qYn();
        try {
            p066c2.MY3jR.rjljd6i();
            UjGBKKw.qLLw0g().osx7Pl0E(activity);
        } catch (Exception unused4) {
        }
        NetworkModule.clearCache(activity);
        NetworkModule.setUserAgent(S9Hj6Bxi.eszJ2B0a.zDWsfFRp(activity));
    }

    public static void q1ORKN(Activity activity) {
        O0DWnU.jAM6dcNA(activity, "0");
        O0DWnU.yxejkub(activity, 0);
        O0DWnU.mTWLV(activity, null);
        ((CJRJarvisApplication) activity.getApplication()).setFrequentOrderList(null);
    }

    public static void qLLw0g(Context context) {
        C6.AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(context.getApplicationContext());
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_common_token", true);
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_token_creation_time", true);
        aAnYcstAXYSYCVY.oZ7qYn("upi_plugin_list_keys_response", true);
        aAnYcstAXYSYCVY.oZ7qYn("pps_success_txn_bucket", false);
        aAnYcstAXYSYCVY.oZ7qYn("pps_failed_txn_bucket", false);
        aAnYcstAXYSYCVY.oZ7qYn(AddMoneyConstants.PREF_KEY_IS_SAME_DEVICE, true);
        aAnYcstAXYSYCVY.oZ7qYn("is_upi_user", true);
        aAnYcstAXYSYCVY.oZ7qYn("upi_profile_status", false);
        aAnYcstAXYSYCVY.oZ7qYn("is_upi_profile_status_null", false);
        aAnYcstAXYSYCVY.oZ7qYn("is_profile_exist", true);
        aAnYcstAXYSYCVY.oZ7qYn("is_bank_account_added", true);
        aAnYcstAXYSYCVY.oZ7qYn("is_mpin_set", true);
        aAnYcstAXYSYCVY.oZ7qYn("is_select_bank_time", true);
        aAnYcstAXYSYCVY.oZ7qYn("is_select_bank_interval", true);
    }

    public static void rJCQt16(final Activity activity, boolean z10, VolleyError volleyError, boolean z11) {
        yxejkub(activity, "signOut", "" + z10, volleyError, "" + z11);
        if (activity != null) {
            Lx1jI.pv6OM(activity.getApplicationContext());
            ContactsSdk.INSTANCE.onLogout();
            eLbhX59K(activity);
            JQAVH.eszJ2B0a.ceTXybVl(activity);
            uTIfLNK0(activity);
            osx7Pl0E(activity);
            BgOcqi.aXYSYCVY(activity);
            try {
                Ac.AAnYcst.zDWsfFRp(activity);
            } catch (Exception unused) {
            }
            Intent intent = new Intent();
            intent.setAction("paytm_app_logout");
            aedbszp.MY3jR.aXYSYCVY(activity).zDWsfFRp(intent);
            if (!Lx1jI.j7Fl83(activity)) {
                Executors.newSingleThreadExecutor().execute(new Runnable() { // from class: hc.AAnYcst
                    @Override // java.lang.Runnable
                    public final void run() {
                        RecentSearchDatabase.INSTANCE.eLbhX59K(activity.getApplicationContext()).bsO5Vo().deleteAllItem();
                    }
                });
            }
            OAuthPreferenceHelper.eszJ2B0a.pXVfQS(true);
            OauthModule.uTIfLNK0().publishEventFluxEvent(EventType.OAUTH_USER_LOGGED_IN, false);
            HicDZW.eszJ2B0a.sVizei(-1L);
            new CJRHomePageItem().setUrl(CPitRVD.aXYSYCVY(activity.getApplicationContext()).bsO5Vo("home_url", "", true));
            com.paytm.taskpilot.JQAVH.oZ7qYn(activity.getApplicationContext()).eLbhX59K("remove_expired_item");
            SFCacheUtils.deleteAllItems(new C1395LNd998w());
            SFCacheUtils.deleteAllRecentCacheItems(new N1vNRFSd());
            SFUtils.INSTANCE.deleteAllCachedCTItems(new XbU7b());
            net.one97.paytm.homepage.utils.MY3jR.eLbhX59K().eszJ2B0a();
            Ac.AAnYcst.eLbhX59K(activity, SFMiYa.FILE_HEADER_FREQUENT_ORDER_LIST);
            net.one97.paytm.common.utils.RFQ3AA8.eszJ2B0a.eszJ2B0a();
            Vj.MY3jR.oZ7qYn(activity).zPJpxWz(true);
            p540rl.MY3jR.aXYSYCVY(activity, "upi_recent_txns");
            p540rl.MY3jR.aXYSYCVY(activity, Ac.RFQ3AA8.GTM_QUICK_PAY_VALUE);
            PGzD6265.ceTXybVl(activity, false);
            On.MY3jR.eszJ2B0a(activity);
            On.LNd998w.eszJ2B0a();
            On.RFQ3AA8.eszJ2B0a().eLbhX59K(false);
            net.one97.paytm.deeplink.RFQ3AA8.eLbhX59K();
            FtRxP0tp.aXYSYCVY(activity);
            q1ORKN(activity);
            dUI84(activity);
            rjljd6i(activity);
            zPJpxWz(activity);
            if (!AliKj1I.eszJ2B0a()) {
                Bv3FS.eszJ2B0a(activity, true);
            }
            PGzD6265.ivfTYNl(activity);
            net.one97.paytm.quickpay.manager.MY3jR.osx7Pl0E().eLbhX59K();
            aedbszp.MY3jR.aXYSYCVY(activity).zDWsfFRp(new Intent("action_update_login_status"));
            try {
                GU39Hcg.aXYSYCVY.nyeBEo();
            } catch (Exception unused2) {
            }
            try {
                AppProtecttInteractor.INSTANCE.updateCustRefIdAPI("");
            } catch (Exception unused3) {
            }
            oZ7qYn();
            try {
                p066c2.MY3jR.rjljd6i();
                UjGBKKw.qLLw0g().osx7Pl0E(activity);
            } catch (Exception unused4) {
            }
            ChatDeepLinkHandler.eszJ2B0a.jNLC3lHE(activity);
            PDDeeplinkHandler.eszJ2B0a.oyaOvpOs(activity);
            if (!z11) {
                p594te.MY3jR.sMxPLer(activity);
            }
            NetworkModule.clearCache(activity);
            NetworkModule.setUserAgent(S9Hj6Bxi.eszJ2B0a.zDWsfFRp(activity));
            Ac.HicDZW.osx7Pl0E("logged_out");
            CommonUtility.eszJ2B0a.rjljd6i();
            StandardIntegrity.ivfTYNl(activity).aXYSYCVY(P5.MY3jR.LOGOUT);
        }
    }

    public static void rjljd6i(Activity activity) {
        CPitRVD.aXYSYCVY(activity.getApplicationContext()).oZ7qYn(SFMiYa.BANK_PASSBOOK_OFFLINE, true);
    }

    public static void rtsRj(Activity activity, boolean z10) {
        yxejkub(activity, "signOutH5", null, null, "" + z10);
        rJCQt16(activity, false, null, z10);
    }

    public static void uTIfLNK0(Activity activity) {
        C6.AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(activity.getApplicationContext());
        C6.AAnYcst aAnYcstEszJ2B0a = CPitRVD.eszJ2B0a(activity.getApplicationContext());
        aAnYcstAXYSYCVY.wtGiK9b("first name", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("default_address_pincode", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("last name", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("email", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("mobile", null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_DOB, null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_GENDER, null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_USER_IMAGE, null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_PROFILE_IMAGE, null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_PAN_NUMBER, null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_PAN_NUMBER_TIME_STAMP, null, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.KEY_PROFILE_PIC_UPDATE, true, true);
        aAnYcstEszJ2B0a.eImdmIyv(SFMiYa.KEY_IS_PRIME, true, false);
        aAnYcstEszJ2B0a.eImdmIyv(SFMiYa.KEY_IS_PASSWORD_SET, false, false);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_ENTITY_MERCHANT_ID, null, true);
        aAnYcstAXYSYCVY.wtGiK9b("userType", null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_USER_TYPE_MERCHANT, null, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.KEY_ACCEPT_MONEY_BANK_SEL, false, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.PREF_MERCHANT_QR_ID, null, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.KEY_IS_MERCHANT_ACTIVE, true, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.KEY_DO_MERCHANT_HAS_PERMISSION, false, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_ENTITY_MERCHANT_NAME, null, true);
        aAnYcstAXYSYCVY.wtGiK9b("aadhar", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("pan", null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_KYC_FIRST_NAME, null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_KYC_LAST_NAME, null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_KYC_GENDER, null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_KYC_DOB, null, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.KEY_IS_ADHAR_VERIFIED, false, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.KEY_IS_PAN_VERIFIED, false, true);
        net.one97.paytm.common.utils.LNd998w lNd998w = net.one97.paytm.common.utils.LNd998w.INSTANCE;
        aAnYcstAXYSYCVY.eImdmIyv(net.one97.paytm.common.utils.LNd998w.CONTACT_SYNC_FISRT_TIME_LOCAL, true, true);
        aAnYcstAXYSYCVY.eImdmIyv(net.one97.paytm.common.utils.LNd998w.CONTACT_SYNC_FISRT_TIME_SERVER, true, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.KEY_IS_FIRST_TIME_CHAT, true, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.KEY_IS_CHAT_SYNCED, false, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.KEY_IS_WELCOME_SCREEN_SHOWN, false, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.KEY_IS_CONTACT_SYNCED, false, true);
        aAnYcstAXYSYCVY.oZ7qYn("imei", true);
        aAnYcstAXYSYCVY.wtGiK9b("simSerial", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("display_name", null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.PREF_MERCHANT_QR_ID, null, true);
        aAnYcstAXYSYCVY.eTQUrp(net.one97.paytm.common.utils.LNd998w.OPEN_ACCOUNT_CLOSE_COUNT, 0, true);
        aAnYcstAXYSYCVY.wtGiK9b(net.one97.paytm.common.utils.LNd998w.USER_DEVICE, null, true);
        aAnYcstAXYSYCVY.wtGiK9b("version", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("clientId", null, true);
        aAnYcstAXYSYCVY.nyeBEo(net.one97.paytm.common.utils.LNd998w.TIME_INTERVAL, 60L, true);
        aAnYcstAXYSYCVY.nyeBEo(net.one97.paytm.common.utils.LNd998w.OTP_COUNTER_CACHE, 0L, true);
        aAnYcstAXYSYCVY.nyeBEo(net.one97.paytm.common.utils.LNd998w.EVENT_LOG_SYNC, 0L, true);
        aAnYcstAXYSYCVY.wtGiK9b(net.one97.paytm.common.utils.LNd998w.CGCP_HEADER, null, true);
        aAnYcstAXYSYCVY.wtGiK9b(net.one97.paytm.common.utils.LNd998w.CGCP_HEADER, null, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.KEY_SEARCH_COOKIE, null, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.PREF_KEY_MALL_TAB_CLICK, false, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.CART_FAILED_PROMO_MAP, null, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.IS_APPLY_PROMO_FAILED, false, true);
        aAnYcstAXYSYCVY.eTQUrp(SFMiYa.KEY_POSTPAID_INIT_POPUP_COUNT_SHOWN, 0, true);
        aAnYcstAXYSYCVY.eTQUrp(SFMiYa.KEY_PAYTM_GOLD_INIT_POPUP_COUNT_SHOWN, 0, true);
        aAnYcstAXYSYCVY.eTQUrp(net.one97.paytm.common.utils.LNd998w.KEY_CONTACT_PERMISSION_ASKED_COUNT, -1, true);
        aAnYcstAXYSYCVY.nyeBEo(StatementDownloadActivity.KEY_STATEMENT_DOWNLOAD_TIMESTAMP, 0L, true);
        aAnYcstAXYSYCVY.eTQUrp(StatementDownloadActivity.KEY_DOWNLOAD_COUNT, 0, true);
        aAnYcstAXYSYCVY.wtGiK9b(net.one97.paytm.common.utils.LNd998w.KEY_RECENT_PAY_MODE, null, false);
        aAnYcstAXYSYCVY.wtGiK9b(net.one97.paytm.common.utils.LNd998w.KEY_RECENT_PAY_MODE_OBJECT, "{}", false);
        aAnYcstAXYSYCVY.nyeBEo(SFMiYa.MERCHANT_CONTEXT, 0L, true);
        aAnYcstAXYSYCVY.nyeBEo(SFMiYa.SYSTEM_SYC_TIME, 0L, true);
        aAnYcstAXYSYCVY.nyeBEo(SFMiYa.PRIME_STATUS_SYC_TIME, 0L, true);
        aAnYcstAXYSYCVY.oZ7qYn(SFMiYa.PREF_KEY_IS_UPI_PROFILE_TIP_CLICKED, true);
        aAnYcstAXYSYCVY.nyeBEo("language_suggest_popup_timestamp", 0L, true);
        aAnYcstAXYSYCVY.wtGiK9b("language_suggest_push_locale", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("userId", null, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.KEY_PHONE_NO_ADDED, false, true);
        aAnYcstAXYSYCVY.wtGiK9b("product_id", "", true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.CREDIT_URL, "", true);
        aAnYcstAXYSYCVY.nyeBEo(SFMiYa.CREDIT_CACHE_TIME, 0L, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.IS_RESELLER_USER, false, true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.IS_MERCHANT_USER, false, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.SELECTED_USER_PROFILE, SFMiYa.RFQ3AA8.CONSUMER.name(), true);
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.USERINFO_MIN_KYC, false, true);
        aAnYcstAXYSYCVY.wtGiK9b("merchant_id", null, true);
        aAnYcstEszJ2B0a.wtGiK9b("smstodaydate", "", false);
        aAnYcstEszJ2B0a.eTQUrp("smsglobalCount", 0, false);
        aAnYcstEszJ2B0a.eTQUrp("smstodaycount", 0, false);
        aAnYcstAXYSYCVY.nyeBEo("crash_time_in_ms", 0L, false);
        aAnYcstAXYSYCVY.eTQUrp("exception_count", 0, false);
        aAnYcstAXYSYCVY.eImdmIyv("clearcachestatus", true, false);
        aAnYcstEszJ2B0a.eImdmIyv("af_logs_send_one_time", true, false);
        aAnYcstEszJ2B0a.wtGiK9b("appEventTriggerdState1", "", false);
        aAnYcstEszJ2B0a.wtGiK9b("appEventTriggerdState2", "", false);
        aAnYcstEszJ2B0a.wtGiK9b("appsflyerEventResponse", "", false);
        aAnYcstEszJ2B0a.wtGiK9b("h5_referral_unique_link", "", false);
        aAnYcstEszJ2B0a.eImdmIyv("SCRATCH_CARD_LOCAL_COUNT_STATUS", false, false);
        aAnYcstEszJ2B0a.nyeBEo("scratch_card_widget_cache_key", 0L, false);
        net.one97.paytm.common.utils.LNd998w.clearPinUnpinBannerData();
        aAnYcstAXYSYCVY.eImdmIyv(SFMiYa.SP_IS_LOYALTY_USER, false, true);
        aAnYcstAXYSYCVY.wtGiK9b(SFMiYa.SP_LOYALTY_USER_TIER, "", true);
        p484pp.MY3jR.eszJ2B0a(activity);
        zDWsfFRp();
        KycSharedPrefs.INSTANCE.clearAllData(activity);
        O0DWnU.eszJ2B0a(activity);
        p594te.MY3jR.wtGiK9b(activity);
        OAuthPreferenceHelper.eszJ2B0a.aXYSYCVY();
        ivfTYNl(activity);
        CJRWalletManager.userLogout();
        net.one97.paytm.bank.appmanager.MY3jR.zDWsfFRp();
    }

    public static void uYRSwDm(Context context, VolleyError volleyError) {
        try {
            Ac.AAnYcst.eLbhX59K(context.getApplicationContext(), "favorite_number_list");
            if (p497q7.LNd998w.dhljW(context)) {
                HashMap map = new HashMap();
                if (volleyError != null && (volleyError instanceof U080F)) {
                    U080F u080f = (U080F) volleyError;
                    if (!TextUtils.isEmpty(u080f.getUrl())) {
                        map.put(SFMiYa.X_CONSUMER_SOURCE, u080f.getUrl());
                    }
                    if (!TextUtils.isEmpty(u080f.getMessage())) {
                        map.put(SFMiYa.X_CONSUMER_MESSAGE, u080f.getMessage());
                    } else if (!TextUtils.isEmpty(u080f.getAlertMessage())) {
                        map.put(SFMiYa.X_CONSUMER_MESSAGE, u080f.getAlertMessage());
                    }
                }
                OauthModule.osx7Pl0E(map, new W7Cnq5(), Boolean.FALSE);
            }
        } catch (Exception e10) {
            if (Lx1jI.jAM6dcNA) {
                e10.getMessage();
            }
        }
    }

    public static void yxejkub(Context context, String str, String str2, Exception exc, String str3) {
        StringBuilder sb2 = new StringBuilder("context : " + context);
        if (str2 != null) {
            sb2.append(" isSessionTimeOut : ");
            sb2.append(str2);
        }
        if (exc != null) {
            sb2.append(" error : ");
            sb2.append(exc.toString());
        } else {
            sb2.append(" error : ");
            sb2.append(SFMiYa.ORDER_SUMMARY_STATUS_NULL);
        }
        if (str3 != null) {
            sb2.append(" isLoginCalled : ");
            sb2.append(str3);
        }
        OauthModule.uTIfLNK0().logHawEyeEvent(new Gyx10a(str, LNd998w.class.getSimpleName(), sb2.toString(), "", "cjr_signout_invoked", 200, CJRCommonNetworkCall.VerticalId.AUTH.name()));
    }

    public static void zDWsfFRp() {
        C6.AAnYcst aAnYcstAXYSYCVY = CPitRVD.aXYSYCVY(CJRJarvisApplication.getAppContext());
        aAnYcstAXYSYCVY.eImdmIyv("is_bank_user", false, true);
        aAnYcstAXYSYCVY.eImdmIyv(BankSharedPrefs.KEY_IS_PASSCODE_SET, false, true);
        aAnYcstAXYSYCVY.eImdmIyv(BankSharedPrefs.KEY_IS_BANK_LEAD, false, true);
        aAnYcstAXYSYCVY.eImdmIyv(BankSharedPrefs.KEY_OPEN_BANK_INVITE, false, true);
        aAnYcstAXYSYCVY.wtGiK9b(BankSharedPrefs.KEY_IS_BANK_KYC, "N", true);
        aAnYcstAXYSYCVY.wtGiK9b(BankSharedPrefs.KEY_PAN, "N", true);
        aAnYcstAXYSYCVY.wtGiK9b(BankSharedPrefs.KEY_FORM60, "N", true);
        aAnYcstAXYSYCVY.wtGiK9b(BankSharedPrefs.KEY_NOMINEE, "N", true);
        aAnYcstAXYSYCVY.wtGiK9b(BankSharedPrefs.KEY_AADHAAR, "N", true);
        aAnYcstAXYSYCVY.eImdmIyv(BankSharedPrefs.KEY_SHOW_BANK_POP_UP, true, true);
        aAnYcstAXYSYCVY.eTQUrp(BankSharedPrefs.KEY_ACC_STATUS, net.one97.paytm.utils.MY3jR.DEFAULT.getNumVal(), true);
        aAnYcstAXYSYCVY.eTQUrp(BankSharedPrefs.KEY_SHOW_OPEN_BANK_BOTTOM_SHEET_COUNT, 1, true);
        aAnYcstAXYSYCVY.eImdmIyv(BankSharedPrefs.KEY_SHOW_ACTIVATE_PDC_POPUP, false, true);
        aAnYcstAXYSYCVY.wtGiK9b("bioEncypData", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("bioEncypIv", null, true);
        aAnYcstAXYSYCVY.wtGiK9b("isTurnedOn", null, true);
        aAnYcstAXYSYCVY.eTQUrp("bank_cersai_launch_count", 0, true);
        aAnYcstAXYSYCVY.eTQUrp("bank_nominee_launch_count", 0, true);
        aAnYcstAXYSYCVY.wtGiK9b(BankSharedPrefs.KEY_TWO_FA_PASSCODE_STATUS, SDKConstants.UNKNOWN, true);
    }

    public static void zPJpxWz(Context context) {
        Je.GU39Hcg.nyeBEo(context);
        ZTkvew3.jNLC3lHE(context);
        qLLw0g(context);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Continuation {
        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public CoroutineContext get$context() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
        }
    }

    /* JADX INFO: renamed from: hc.LNd998w$LNd998w, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C1395LNd998w implements Continuation {
        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public CoroutineContext get$context() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Continuation {
        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public CoroutineContext get$context() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class N1vNRFSd implements Continuation {
        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public CoroutineContext get$context() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Continuation {
        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public CoroutineContext get$context() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class W7Cnq5 implements PaytmCommonApiListener {
        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void onApiSuccess(IJRPaytmDataModel iJRPaytmDataModel) {
        }

        @Override // com.paytm.network.listener.PaytmCommonApiListener
        public void handleErrorCode(int i10, IJRPaytmDataModel iJRPaytmDataModel, NetworkCustomError networkCustomError) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class XbU7b implements Continuation {
        @Override // kotlin.coroutines.Continuation
        /* JADX INFO: renamed from: getContext */
        public CoroutineContext get$context() {
            return EmptyCoroutineContext.INSTANCE;
        }

        @Override // kotlin.coroutines.Continuation
        public void resumeWith(Object obj) {
        }
    }
}
