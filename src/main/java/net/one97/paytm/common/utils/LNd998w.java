package net.one97.paytm.common.utils;

import android.content.Context;
import com.paytmbank.bankCommon.prefs.BankSharedPrefs;
import net.one97.paytm.scanner.utils.AXWzg4r;
import org.json.JSONException;
import org.json.JSONObject;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public enum LNd998w {
    INSTANCE;

    public static final String BENEFICIARY_SWIPE_DEMO_COUNT = "beneficiarySwipeDemoCount";
    public static final String CGCP_HEADER = "cgcpHeader";
    public static final String CLIENT_ID = "clientId";
    public static final String CONTACT_SYNC_CONCENT_ASKED = "contactSycnConcentAsked";
    public static final String CONTACT_SYNC_FISRT_TIME_LOCAL = "contact_sync_first_time_local";
    public static final String CONTACT_SYNC_FISRT_TIME_SERVER = "contact_sync_first_time_server";
    public static final String EVENT_LOG_SYNC = "eventLogSync";
    public static final String IS_SECURITY_DIALOG_NOT_ALLOWED = "securitydialog";
    public static final String KEY_CONTACT_PERMISSION_ASKED_COUNT = "contactPermissionAskedCount";
    public static final String KEY_INVALIDATE_CACHE_COUNTER = "p2m_invalidate_cache_counter";
    public static final String KEY_IS_PHONEBOOK_CLEANUP_REQUIRED = "mte_phonebookCleanupRequired";
    public static final String KEY_OAUTH_LOGIN_METHOD = "oauth_login_method";
    public static final String KEY_RECENT_PAY_MODE = "mte_recent_pay_mode";
    public static final String KEY_RECENT_PAY_MODE_OBJECT = "mte_recent_pay_mode_object";
    public static final String KEY_SHOW_TIP_BOTTOM_SHEET = "show_tip_bottom_sheet";
    public static final String KEY_TUTORIAL_BANNER_GRID = "mte_tutorial_banner_grid_count";
    public static final String KEY_TUTORIAL_BANNER_LIST = "mte_tutorial_banner_list_count";
    public static final String OPEN_ACCOUNT_CLOSE_COUNT = "openAccountCloseCount";
    public static final String OTP_COUNTER_CACHE = "otpCounterCache";
    public static final String SERVER_TIME = "serverTime";
    public static final String SHOW_UPI_BANNER = "showUpiTutorialBanner";
    public static final String TIME_INTERVAL = "timeInterval";
    public static final String UPI_SENDER_ONBOARDED = "is_upi_user";
    public static final String USER_DETAILV2_CACHE = "bankServiceCache";
    public static final String USER_DEVICE = "userDevice";
    public static final String VERSION = "version";
    public static final String WALLET_HAS_CONTACT_PERMISSION_ASKED_BEFORE = "walletHasContactPermissionAskedBefore";

    public static boolean canShowBannerForPinUnpinGrid(int i10) {
        return AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).rJCQt16(KEY_TUTORIAL_BANNER_GRID, 0, false) < i10;
    }

    public static boolean canShowBannerForPinUnpinList(int i10) {
        return AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).rJCQt16(KEY_TUTORIAL_BANNER_LIST, 0, false) < i10;
    }

    public static void clearPinUnpinBannerData() {
        C6.AAnYcst aAnYcstAXYSYCVY = AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext());
        aAnYcstAXYSYCVY.eTQUrp(KEY_TUTORIAL_BANNER_GRID, 0, false);
        aAnYcstAXYSYCVY.eTQUrp(KEY_TUTORIAL_BANNER_LIST, 0, false);
    }

    public static void dismissTutorialBannerForGrid(int i10) {
        AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).eTQUrp(KEY_TUTORIAL_BANNER_GRID, i10, false);
    }

    public static void dismissTutorialBannerForList(int i10) {
        AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).eTQUrp(KEY_TUTORIAL_BANNER_LIST, i10, false);
    }

    public static boolean getBoolean(String str, boolean z10) {
        return AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).qLLw0g(str, z10, false);
    }

    private static C6.AAnYcst getLaunchPref(Context context) {
        return AXWzg4r.eLbhX59K(context.getApplicationContext(), AXWzg4r.eszJ2B0a.eszJ2B0a(), U080F.LAUNCH);
    }

    public static int getRecentsCount(Context context) {
        return AXWzg4r.aXYSYCVY(context.getApplicationContext()).rJCQt16("mt_recents_count", 4, false);
    }

    public static long getScannerOpenTime(Context context) {
        return AXWzg4r.aXYSYCVY(context.getApplicationContext()).rtsRj("scannerOpenTime", 0L, false);
    }

    public static boolean hasContactPermissionAskedBefore(Context context) {
        return AXWzg4r.aXYSYCVY(context.getApplicationContext()).qLLw0g(WALLET_HAS_CONTACT_PERMISSION_ASKED_BEFORE, false, false);
    }

    public static void incrementTutorialBannerGridCount() {
        C6.AAnYcst aAnYcstAXYSYCVY = AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext());
        aAnYcstAXYSYCVY.eTQUrp(KEY_TUTORIAL_BANNER_GRID, aAnYcstAXYSYCVY.rJCQt16(KEY_TUTORIAL_BANNER_GRID, 0, false) + 1, false);
    }

    public static void incrementTutorialBannerListCount() {
        C6.AAnYcst aAnYcstAXYSYCVY = AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext());
        aAnYcstAXYSYCVY.eTQUrp(KEY_TUTORIAL_BANNER_LIST, aAnYcstAXYSYCVY.rJCQt16(KEY_TUTORIAL_BANNER_LIST, 0, false) + 1, false);
    }

    public static int invalidateCacheCounter() {
        return AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).rJCQt16(KEY_INVALIDATE_CACHE_COUNTER, 0, false);
    }

    public static boolean isPPBLAccountExist(Context context) {
        return AXWzg4r.aXYSYCVY(context).rJCQt16(BankSharedPrefs.KEY_ACC_STATUS, 0, true) == 3;
    }

    public static boolean isPhonebookCleanupRequired(Context context) {
        return AXWzg4r.eLbhX59K(context.getApplicationContext(), AXWzg4r.eszJ2B0a.eszJ2B0a(), U080F.LAUNCH).qLLw0g(KEY_IS_PHONEBOOK_CLEANUP_REQUIRED, true, false);
    }

    public static boolean isToContactSyncConsentAsked() {
        return AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).qLLw0g(CONTACT_SYNC_CONCENT_ASKED, false, false);
    }

    public static boolean isUPIOnboarded() {
        return AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).qLLw0g("is_upi_user", false, true);
    }

    public static void resetScannerOpenTime(Context context) {
        AXWzg4r.aXYSYCVY(context.getApplicationContext()).nyeBEo("scannerOpenTime", System.currentTimeMillis(), false);
    }

    public static void setBoolean(String str, boolean z10) {
        AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).eImdmIyv(str, z10, false);
    }

    public static void setContactSyncConsentAsked() {
        AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).eImdmIyv(CONTACT_SYNC_CONCENT_ASKED, true, false);
    }

    public static void setHasContactPermissionAskedBefore(Context context) {
        AXWzg4r.aXYSYCVY(context.getApplicationContext()).eImdmIyv(WALLET_HAS_CONTACT_PERMISSION_ASKED_BEFORE, true, false);
    }

    public static void setInvalidateInstrumentCacheCounter(int i10) {
        AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).eTQUrp(KEY_INVALIDATE_CACHE_COUNTER, i10, false);
    }

    public static void setPhonebookCleanupRequired(boolean z10, Context context) {
        AXWzg4r.eLbhX59K(context.getApplicationContext(), AXWzg4r.eszJ2B0a.eszJ2B0a(), U080F.LAUNCH).eImdmIyv(KEY_IS_PHONEBOOK_CLEANUP_REQUIRED, z10, false);
    }

    public static void setRecentsCount(Context context, int i10) {
        AXWzg4r.aXYSYCVY(context.getApplicationContext()).eTQUrp("mt_recents_count", i10, false);
    }

    public static void setShouldShowUpiBanner(Context context, boolean z10) {
        AXWzg4r.aXYSYCVY(context.getApplicationContext()).eImdmIyv(SHOW_UPI_BANNER, z10, false);
    }

    public static void setShowTipBottomSheetEverytime(boolean z10) {
        AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).eImdmIyv(KEY_SHOW_TIP_BOTTOM_SHEET, z10, false);
    }

    public static boolean shouldShowUPIBanner() {
        return AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext()).qLLw0g(SHOW_UPI_BANNER, true, false);
    }

    public static boolean showTipBottomSheetEverytime() {
        return AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).qLLw0g(KEY_SHOW_TIP_BOTTOM_SHEET, true, false);
    }

    public String getOauthLoginMethod() {
        String strBsO5Vo = AXWzg4r.aXYSYCVY(Ec.MY3jR.eszJ2B0a().getContext().getApplicationContext()).bsO5Vo("oauth_login_method", "", true);
        if (strBsO5Vo.equals("")) {
            return null;
        }
        return strBsO5Vo;
    }

    public String getRecentPayMode(Context context) {
        return getLaunchPref(context).bsO5Vo(KEY_RECENT_PAY_MODE, null, false);
    }

    public JSONObject getRecentPayModeObject(Context context) {
        try {
            return new JSONObject(getLaunchPref(context).bsO5Vo(KEY_RECENT_PAY_MODE_OBJECT, "{}", false));
        } catch (JSONException unused) {
            return null;
        }
    }

    public boolean isOTPCounterCacheNeedRefresh(Context context) {
        return System.currentTimeMillis() > getLaunchPref(context).rtsRj(OTP_COUNTER_CACHE, 0L, true) + 604800000;
    }

    public void resetUserDetailV2CachedTime(Context context) {
        AXWzg4r.aXYSYCVY(context.getApplicationContext()).nyeBEo(USER_DETAILV2_CACHE, System.currentTimeMillis(), true);
    }

    public void setBeneficiarySwipeDemoShownCount(Context context, int i10) {
        AXWzg4r.aXYSYCVY(context.getApplicationContext()).eTQUrp(BENEFICIARY_SWIPE_DEMO_COUNT, i10, true);
    }

    public void showSecFeatureModelPref(Context context, boolean z10) {
        AXWzg4r.aXYSYCVY(context.getApplicationContext()).eImdmIyv(IS_SECURITY_DIALOG_NOT_ALLOWED, z10, true);
    }

    public void storeCGCPHeader(Context context, String str) {
        getLaunchPref(context).wtGiK9b(CGCP_HEADER, str, true);
    }

    public void storeOfflineCounterCachedTime(Context context, long j10) {
        getLaunchPref(context).nyeBEo(OTP_COUNTER_CACHE, j10, true);
    }

    public void storeOfflineTimeCounter(Context context, long j10) {
        getLaunchPref(context).nyeBEo(TIME_INTERVAL, j10, true);
    }

    public void storeRecentPayMode(Context context, String str) {
        getLaunchPref(context).wtGiK9b(KEY_RECENT_PAY_MODE, str, false);
    }

    public void storeRecentPayModeObject(Context context, JSONObject jSONObject) {
        getLaunchPref(context).wtGiK9b(KEY_RECENT_PAY_MODE_OBJECT, jSONObject.toString(), false);
    }

    public void storeServerTime(Context context, long j10) {
        AXWzg4r.aXYSYCVY(context.getApplicationContext()).nyeBEo(SERVER_TIME, j10, true);
    }

    public void storeUserDeviceMap(Context context, String str) {
        getLaunchPref(context).wtGiK9b(USER_DEVICE, str, true);
    }
}
