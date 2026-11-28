package com.paytmbank.bankCommon.prefs;

import G8.CPitRVD;
import G8.LzHtV;
import G8.PNhZ1c;
import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\b\n\u0002\b7\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0015\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0014J!\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ5\u0010 \u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00042\b\u0010\u001e\u001a\u0004\u0018\u00010\t2\b\u0010\u001f\u001a\u0004\u0018\u00010\t2\b\u0010\u0017\u001a\u0004\u0018\u00010\tH\u0007¢\u0006\u0004\b \u0010!J\u0019\u0010\"\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\"\u0010\u000bJ\u0019\u0010#\u001a\u0004\u0018\u00010\t2\u0006\u0010\u001d\u001a\u00020\u0004H\u0007¢\u0006\u0004\b#\u0010\u000bJ\u001f\u0010$\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\tH\u0007¢\u0006\u0004\b$\u0010\u0019J!\u0010&\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b&\u0010\u001cJ\u001f\u0010(\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010'\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b(\u0010\u0019J\u001d\u0010*\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\t¢\u0006\u0004\b*\u0010\u0019J\u001f\u0010+\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010)\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b+\u0010\u0019J\u0017\u0010,\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b,\u0010\u000bJ\u001d\u0010/\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010.\u001a\u00020-¢\u0006\u0004\b/\u00100J\u0015\u00101\u001a\u00020-2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b1\u00102J\u0015\u00103\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b3\u0010\bJ\u001d\u00105\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u00104\u001a\u00020-¢\u0006\u0004\b5\u00100J\u0015\u00106\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b6\u0010\u0014R\u0014\u00107\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b7\u00108R\u0014\u00109\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b9\u00108R\u0014\u0010:\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b:\u00108R\u0014\u0010;\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b;\u00108R\u0014\u0010<\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b<\u00108R\u0014\u0010=\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b=\u00108R\u0014\u0010>\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b>\u00108R\u0014\u0010?\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b?\u00108R\u0014\u0010@\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b@\u00108R\u0014\u0010A\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bA\u00108R\u0014\u0010B\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bB\u00108R\u0014\u0010C\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bC\u00108R\u0014\u0010D\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bD\u00108R\u0014\u0010E\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bE\u00108R\u0014\u0010F\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bF\u00108R\u0014\u0010G\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bG\u00108R\u0014\u0010H\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bH\u00108R\u0014\u0010I\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\bI\u00108R\u0014\u0010J\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\bJ\u00108R\u0014\u0010K\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\bK\u00108R\u0014\u0010L\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\bL\u00108R\u0014\u0010M\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\bM\u00108R\u0014\u0010N\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bN\u00108R\u0014\u0010O\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bO\u00108R\u0014\u0010P\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bP\u00108R\u0014\u0010Q\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\bQ\u00108R\u0016\u0010R\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u00108R\u0014\u0010S\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\bS\u00108R\u0014\u0010T\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\bT\u00108R\"\u0010U\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bU\u00108\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010Z\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u00108\u001a\u0004\b[\u0010W\"\u0004\b\\\u0010YR\"\u0010]\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b]\u00108\u001a\u0004\b^\u0010W\"\u0004\b_\u0010YR\u0014\u0010`\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b`\u00108R\u0014\u0010a\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\ba\u00108R\u0014\u0010b\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\bb\u00108R\u0014\u0010c\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\bc\u00108¨\u0006d"}, d2 = {"Lcom/paytmbank/bankCommon/prefs/BankSharedPrefs;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "isUserPasscodeSet", "(Landroid/content/Context;)Z", "", "getBankType", "(Landroid/content/Context;)Ljava/lang/String;", "status", "", "setPasscodeSet", "(Landroid/content/Context;Z)V", "LG8/CPitRVD;", "getBankAccStatus", "(Landroid/content/Context;)LG8/CPitRVD;", "setBankAccStatusNotApplied", "(Landroid/content/Context;)V", "setBankAccStatusProcessing", "setBankAccStatusIssued", "biometricStatus", "clearPreviousBiometricCaches", "(Landroid/content/Context;Ljava/lang/String;)V", "defval", "checkBioMetricSettings", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "applicationContext", "ivString", "encyptedData", "saveEncryptedData", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIv", "getEncryptedXCode", "updateBiometricSettings", "defaultPasscodeStatus", "get2FAPasscodeStatus", "passcodeStatus", "set2FAPasscodeStatus", "bankType", "setBankType", "setBankTypeOnly", "getBankTypeOnly", "", "count", "setLocationCount", "(Landroid/content/Context;I)V", "getLocationCount", "(Landroid/content/Context;)I", "isBankAccountIssued", "accStatus", "setBankAccStatus", "clearAllData", "KEY_BANK_LAST_BOOT_COUNT", "Ljava/lang/String;", "KEY_IS_BANK_USER", "KEY_NOMINEE", "KEY_AADHAAR", "KEY_PAN", "KEY_FORM60", "KEY_IS_PASSCODE_SET", "KEY_IS_BANK_KYC", "KEY_IS_BANK_LEAD", "KEY_ACC_STATUS", "KEY_OPEN_BANK_INVITE", "KEY_SHOW_BANK_POP_UP", "KEY_SHOW_ACTIVATE_PDC_POPUP", "KEY_SHOW_OPEN_BANK_BOTTOM_SHEET_COUNT", "KEY_BANK_TYPE", "KEY_TWO_FA_PASSCODE_STATUS", "PREF_KEY_WALLET_BALANCE", "KEY_PPB_CUSTOMER", "KEY_SHOW_BANK_TAB_POPUP_COUNT", "KEY_PAN_STATUS_LANDING", "SLFD_META_RESPONSE", "CAID", "KEY_ACC_NO", "SOURCE_SAVINGS", "SOURCE_ICA", "KEY_BANK_LAUNCH_COUNT", "source", "BANK_DRAWER_OPENED", "KEY_SHOWN_CW_ONCE", "BIOMETRIC_ENCYRPTION_DATA", "getBIOMETRIC_ENCYRPTION_DATA", "()Ljava/lang/String;", "setBIOMETRIC_ENCYRPTION_DATA", "(Ljava/lang/String;)V", "BIOMETRIC_ENCYRPTION_IV", "getBIOMETRIC_ENCYRPTION_IV", "setBIOMETRIC_ENCYRPTION_IV", "BIOMETRIC_IS_TURNED_ON", "getBIOMETRIC_IS_TURNED_ON", "setBIOMETRIC_IS_TURNED_ON", "KEY_IS_SHOWN_THIRD_PARTY_KEYBOARD_ALERT", "KEY_WHEN_KEYBOARD_ALERT_SHOW", "KEY_BANK_LOCATION_COUNT", "KEY_BANK_TYPE_ONLY", "paymentsbank_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankSharedPrefs {
    private static final String BANK_DRAWER_OPENED = "bankDrawerOpened";
    private static final String CAID = "caId";
    public static final String KEY_AADHAAR = "is_aadhaar";
    public static final String KEY_ACC_NO = "acc_nu";
    public static final String KEY_ACC_STATUS = "acc_status";
    public static final String KEY_BANK_LAST_BOOT_COUNT = "bankLastBootCount";
    private static final String KEY_BANK_LAUNCH_COUNT = "bank_launch_count";
    private static final String KEY_BANK_LOCATION_COUNT = "key_location_count";
    public static final String KEY_BANK_TYPE = "ppb_bank_type";
    private static final String KEY_BANK_TYPE_ONLY = "ppb_bank_type_only";
    public static final String KEY_FORM60 = "is_form60";
    public static final String KEY_IS_BANK_KYC = "is_bank_kyc";
    public static final String KEY_IS_BANK_LEAD = "is_bank_lead";
    public static final String KEY_IS_BANK_USER = "is_bank_user";
    public static final String KEY_IS_PASSCODE_SET = "is_passcode_set";
    private static final String KEY_IS_SHOWN_THIRD_PARTY_KEYBOARD_ALERT = "isShownThirdPartyKeyboardAlert";
    public static final String KEY_NOMINEE = "nominee_status";
    public static final String KEY_OPEN_BANK_INVITE = "open_bank_invite";
    public static final String KEY_PAN = "is_pan";
    private static final String KEY_PAN_STATUS_LANDING = "pan_status_landing";
    private static final String KEY_PPB_CUSTOMER = "ppb_customer";
    public static final String KEY_SHOWN_CW_ONCE = "pb_show_cash_withdrawal";
    public static final String KEY_SHOW_ACTIVATE_PDC_POPUP = "show_pdc_activate_popup";
    public static final String KEY_SHOW_BANK_POP_UP = "show_bank_pop_up";
    private static final String KEY_SHOW_BANK_TAB_POPUP_COUNT = "show_bank_tab_popup_count";
    public static final String KEY_SHOW_OPEN_BANK_BOTTOM_SHEET_COUNT = "show_open_bank_acc_bottom_sheet_count";
    public static final String KEY_TWO_FA_PASSCODE_STATUS = "passcode_two_fa_status";
    private static final String KEY_WHEN_KEYBOARD_ALERT_SHOW = "whenKeyboardAlertShow";
    public static final String PREF_KEY_WALLET_BALANCE = "pref_key_wallet_balance";
    private static final String SLFD_META_RESPONSE = "slfd_meta_response_s";
    public static final String SOURCE_ICA = "ICA";
    public static final BankSharedPrefs INSTANCE = new BankSharedPrefs();
    public static final String SOURCE_SAVINGS = "ISA";
    private static String source = SOURCE_SAVINGS;
    private static String BIOMETRIC_ENCYRPTION_DATA = "bioEncypData";
    private static String BIOMETRIC_ENCYRPTION_IV = "bioEncypIv";
    private static String BIOMETRIC_IS_TURNED_ON = "isTurnedOn";

    private BankSharedPrefs() {
    }

    @JvmStatic
    public static final String checkBioMetricSettings(Context context, String defval) {
        Intrinsics.checkNotNullParameter(context, "context");
        LzHtV lzHtV = LzHtV.eszJ2B0a;
        String str = BIOMETRIC_IS_TURNED_ON;
        if (defval == null) {
            defval = "";
        }
        return lzHtV.eLbhX59K(context, str, defval, true);
    }

    @JvmStatic
    public static final void clearPreviousBiometricCaches(Context context, String biometricStatus) {
        Intrinsics.checkNotNullParameter(context, "context");
        LzHtV lzHtV = LzHtV.eszJ2B0a;
        lzHtV.oZ7qYn(context, BIOMETRIC_ENCYRPTION_DATA, "", true);
        lzHtV.oZ7qYn(context, BIOMETRIC_ENCYRPTION_IV, "", true);
        lzHtV.oZ7qYn(context, BIOMETRIC_IS_TURNED_ON, biometricStatus, true);
    }

    @JvmStatic
    public static final CPitRVD getBankAccStatus(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iEszJ2B0a = LzHtV.eszJ2B0a.eszJ2B0a(context, KEY_ACC_STATUS, 0, true);
        CPitRVD cPitRVD = CPitRVD.NOT_APPLIED;
        if (iEszJ2B0a == cPitRVD.b()) {
            return cPitRVD;
        }
        CPitRVD cPitRVD2 = CPitRVD.PROCESSING;
        if (iEszJ2B0a == cPitRVD2.b()) {
            return cPitRVD2;
        }
        CPitRVD cPitRVD3 = CPitRVD.ISSUED;
        return iEszJ2B0a == cPitRVD3.b() ? cPitRVD3 : CPitRVD.DEFAULT;
    }

    @JvmStatic
    public static final String getBankType(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String strELbhX59K = LzHtV.eszJ2B0a.eLbhX59K(context, KEY_BANK_TYPE, SOURCE_SAVINGS, true);
        source = strELbhX59K;
        return strELbhX59K;
    }

    @JvmStatic
    public static final String getEncryptedXCode(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        String strELbhX59K = LzHtV.eszJ2B0a.eLbhX59K(applicationContext.getApplicationContext(), BIOMETRIC_ENCYRPTION_DATA, "", true);
        Intrinsics.checkNotNull(strELbhX59K);
        if (Intrinsics.areEqual(strELbhX59K, "")) {
            return null;
        }
        return strELbhX59K;
    }

    @JvmStatic
    public static final String getIv(Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        String strELbhX59K = LzHtV.eszJ2B0a.eLbhX59K(applicationContext.getApplicationContext(), BIOMETRIC_ENCYRPTION_IV, "", true);
        Intrinsics.checkNotNull(strELbhX59K);
        if (Intrinsics.areEqual(strELbhX59K, "")) {
            return null;
        }
        return strELbhX59K;
    }

    @JvmStatic
    public static final boolean isUserPasscodeSet(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LzHtV.eszJ2B0a.ivfTYNl(context, KEY_IS_PASSCODE_SET, false, true);
    }

    @JvmStatic
    public static final void saveEncryptedData(Context applicationContext, String ivString, String encyptedData, String biometricStatus) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        LzHtV lzHtV = LzHtV.eszJ2B0a;
        lzHtV.oZ7qYn(applicationContext.getApplicationContext(), BIOMETRIC_ENCYRPTION_DATA, encyptedData, true);
        lzHtV.oZ7qYn(applicationContext.getApplicationContext(), BIOMETRIC_ENCYRPTION_IV, ivString, true);
        lzHtV.oZ7qYn(applicationContext.getApplicationContext(), BIOMETRIC_IS_TURNED_ON, biometricStatus, true);
    }

    @JvmStatic
    public static final void setBankAccStatusIssued(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LzHtV.eszJ2B0a.osx7Pl0E(context, KEY_ACC_STATUS, 3, true);
    }

    @JvmStatic
    public static final void setBankAccStatusNotApplied(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LzHtV.eszJ2B0a.osx7Pl0E(context, KEY_ACC_STATUS, 1, true);
    }

    @JvmStatic
    public static final void setBankAccStatusProcessing(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LzHtV.eszJ2B0a.osx7Pl0E(context, KEY_ACC_STATUS, 2, true);
    }

    @JvmStatic
    public static final void setPasscodeSet(Context context, boolean status) {
        Intrinsics.checkNotNullParameter(context, "context");
        LzHtV.eszJ2B0a.rjljd6i(context, KEY_IS_PASSCODE_SET, status, true);
    }

    @JvmStatic
    public static final void updateBiometricSettings(Context applicationContext, String biometricStatus) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        Intrinsics.checkNotNullParameter(biometricStatus, "biometricStatus");
        LzHtV.eszJ2B0a.oZ7qYn(applicationContext.getApplicationContext(), BIOMETRIC_IS_TURNED_ON, biometricStatus, true);
    }

    public final void clearAllData(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        PNhZ1c.eszJ2B0a.eLbhX59K();
        LzHtV lzHtV = LzHtV.eszJ2B0a;
        lzHtV.rjljd6i(context, "is_bank_user", false, true);
        lzHtV.rjljd6i(context, KEY_IS_BANK_LEAD, false, true);
        lzHtV.rjljd6i(context, KEY_OPEN_BANK_INVITE, false, true);
        lzHtV.oZ7qYn(context, KEY_PAN, "N", true);
        lzHtV.oZ7qYn(context, KEY_FORM60, "N", true);
        lzHtV.oZ7qYn(context, KEY_NOMINEE, "N", true);
        lzHtV.oZ7qYn(context, KEY_AADHAAR, "N", true);
        lzHtV.rjljd6i(context, KEY_SHOW_BANK_POP_UP, true, true);
        lzHtV.osx7Pl0E(context, KEY_ACC_STATUS, CPitRVD.DEFAULT.b(), true);
        lzHtV.osx7Pl0E(context, KEY_SHOW_OPEN_BANK_BOTTOM_SHEET_COUNT, 1, true);
        lzHtV.rjljd6i(context, KEY_SHOW_ACTIVATE_PDC_POPUP, false, true);
        lzHtV.oZ7qYn(context, BIOMETRIC_ENCYRPTION_DATA, "", true);
        lzHtV.oZ7qYn(context, BIOMETRIC_ENCYRPTION_IV, "", true);
        lzHtV.oZ7qYn(context, BIOMETRIC_IS_TURNED_ON, "", true);
        lzHtV.zDWsfFRp(context, KEY_IS_SHOWN_THIRD_PARTY_KEYBOARD_ALERT, true);
        lzHtV.zDWsfFRp(context, KEY_WHEN_KEYBOARD_ALERT_SHOW, true);
        lzHtV.rjljd6i(context, KEY_IS_PASSCODE_SET, false, true);
        lzHtV.oZ7qYn(context, KEY_IS_BANK_KYC, "N", true);
        lzHtV.oZ7qYn(context, KEY_BANK_TYPE_ONLY, SOURCE_SAVINGS, true);
        lzHtV.oZ7qYn(context, KEY_TWO_FA_PASSCODE_STATUS, SDKConstants.UNKNOWN, true);
    }

    public final String get2FAPasscodeStatus(Context context, String defaultPasscodeStatus) {
        Intrinsics.checkNotNullParameter(context, "context");
        LzHtV lzHtV = LzHtV.eszJ2B0a;
        if (defaultPasscodeStatus == null) {
            defaultPasscodeStatus = "";
        }
        return lzHtV.eLbhX59K(context, KEY_TWO_FA_PASSCODE_STATUS, defaultPasscodeStatus, true);
    }

    public final String getBIOMETRIC_ENCYRPTION_DATA() {
        return BIOMETRIC_ENCYRPTION_DATA;
    }

    public final String getBIOMETRIC_ENCYRPTION_IV() {
        return BIOMETRIC_ENCYRPTION_IV;
    }

    public final String getBIOMETRIC_IS_TURNED_ON() {
        return BIOMETRIC_IS_TURNED_ON;
    }

    public final String getBankTypeOnly(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LzHtV.eszJ2B0a.eLbhX59K(context, KEY_BANK_TYPE_ONLY, SOURCE_SAVINGS, true);
    }

    public final int getLocationCount(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LzHtV.eszJ2B0a.eszJ2B0a(context, KEY_BANK_LOCATION_COUNT, 1, true);
    }

    public final boolean isBankAccountIssued(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LzHtV.eszJ2B0a.eszJ2B0a(context, KEY_ACC_STATUS, 0, true) == CPitRVD.ISSUED.b();
    }

    public final void set2FAPasscodeStatus(Context context, String passcodeStatus) {
        Intrinsics.checkNotNullParameter(context, "context");
        LzHtV.eszJ2B0a.oZ7qYn(context, KEY_TWO_FA_PASSCODE_STATUS, passcodeStatus, true);
    }

    public final void setBIOMETRIC_ENCYRPTION_DATA(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        BIOMETRIC_ENCYRPTION_DATA = str;
    }

    public final void setBIOMETRIC_ENCYRPTION_IV(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        BIOMETRIC_ENCYRPTION_IV = str;
    }

    public final void setBIOMETRIC_IS_TURNED_ON(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        BIOMETRIC_IS_TURNED_ON = str;
    }

    public final void setBankAccStatus(Context context, int accStatus) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (accStatus == CPitRVD.NOT_APPLIED.b()) {
            LzHtV.eszJ2B0a.osx7Pl0E(context, KEY_ACC_STATUS, 1, true);
        } else if (accStatus == CPitRVD.PROCESSING.b()) {
            LzHtV.eszJ2B0a.osx7Pl0E(context, KEY_ACC_STATUS, 2, true);
        } else if (accStatus == CPitRVD.ISSUED.b()) {
            LzHtV.eszJ2B0a.osx7Pl0E(context, KEY_ACC_STATUS, 3, true);
        }
    }

    public final void setBankType(Context context, String bankType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bankType, "bankType");
        source = bankType;
        LzHtV.eszJ2B0a.oZ7qYn(context, KEY_BANK_TYPE, bankType, true);
    }

    public final void setBankTypeOnly(Context context, String bankType) {
        Intrinsics.checkNotNullParameter(context, "context");
        LzHtV.eszJ2B0a.oZ7qYn(context, KEY_BANK_TYPE_ONLY, bankType, true);
    }

    public final void setLocationCount(Context context, int count) {
        Intrinsics.checkNotNullParameter(context, "context");
        LzHtV.eszJ2B0a.osx7Pl0E(context, KEY_BANK_LOCATION_COUNT, count, true);
    }
}
