package com.paytmbank.upgradeKyc.utils;

import C6.AAnYcst;
import S8.FsJiNjAN;
import S8.UjGBKKw;
import android.content.Context;
import com.paytmbank.upgradeKyc.helper.UpgradeKycHelper;
import com.paytmbank.upgradeKyc.manager.KYCDataManager;
import com.paytmbank.upgradeKyc.manager.KycStatusManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.Utils;
import p497q7.SFMiYa;
import p497q7.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b>\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201J\u0016\u00102\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201J\u000e\u00103\u001a\u0002042\u0006\u0010.\u001a\u00020/J\u000e\u00105\u001a\u0002042\u0006\u0010.\u001a\u00020/J\u0016\u00106\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u00107\u001a\u000201J\u0016\u00108\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u00107\u001a\u000201J\u000e\u00109\u001a\u0002042\u0006\u0010.\u001a\u00020/J\u0016\u0010:\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u0010;\u001a\u00020\u0005J\u0010\u0010<\u001a\u0004\u0018\u00010\u00052\u0006\u0010.\u001a\u00020/J\u0016\u0010=\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u0010;\u001a\u00020\u0005J\u0010\u0010>\u001a\u0004\u0018\u00010\u00052\u0006\u0010.\u001a\u00020/J\u000e\u0010?\u001a\u0002012\u0006\u0010.\u001a\u00020/J\u0016\u0010@\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u00107\u001a\u000201J\u0018\u0010A\u001a\u0002042\u0006\u0010.\u001a\u00020/2\b\u0010B\u001a\u0004\u0018\u00010\u0005J\u0010\u0010C\u001a\u0004\u0018\u00010\u00052\u0006\u0010.\u001a\u00020/J\u0016\u0010D\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u0010E\u001a\u00020-J\u000e\u0010F\u001a\u0002012\u0006\u0010G\u001a\u00020/J\u0016\u0010H\u001a\u0002042\u0006\u0010G\u001a\u00020/2\u0006\u0010I\u001a\u000201J\u000e\u0010J\u001a\u0002042\u0006\u0010K\u001a\u00020\u0005J\u000e\u0010L\u001a\u0002042\u0006\u0010M\u001a\u00020-J\u000e\u0010N\u001a\u0002042\u0006\u0010O\u001a\u00020-J\u0010\u0010P\u001a\u0004\u0018\u00010\u00052\u0006\u0010G\u001a\u00020/J\u0018\u0010Q\u001a\u0002042\u0006\u0010G\u001a\u00020/2\b\u0010R\u001a\u0004\u0018\u00010\u0005J\u0016\u0010S\u001a\u0002042\u0006\u0010G\u001a\u00020/2\u0006\u0010T\u001a\u00020\u0005J\u0015\u0010U\u001a\u0004\u0018\u00010-2\u0006\u0010G\u001a\u00020/¢\u0006\u0002\u0010VJ\u0016\u0010W\u001a\u0002042\u0006\u0010G\u001a\u00020/2\u0006\u0010X\u001a\u00020-J\u000e\u0010Y\u001a\u00020-2\u0006\u0010.\u001a\u00020/J\u000e\u0010Z\u001a\u00020-2\u0006\u0010.\u001a\u00020/J\u0016\u0010[\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u0010\\\u001a\u00020\u0005J\u0010\u0010]\u001a\u0004\u0018\u00010\u00052\u0006\u0010.\u001a\u00020/J\u0016\u0010^\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u0010\\\u001a\u00020\u0005J\u0010\u0010_\u001a\u0004\u0018\u00010\u00052\u0006\u0010.\u001a\u00020/J\u0015\u0010`\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020/¢\u0006\u0002\u0010VJ\u0016\u0010a\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u0010b\u001a\u00020-J\u000e\u0010c\u001a\u0002042\u0006\u0010d\u001a\u000201J\u000e\u0010e\u001a\u0002042\u0006\u0010f\u001a\u00020\u0005J\b\u0010g\u001a\u0004\u0018\u00010\u0005J\u0006\u0010h\u001a\u000201J\u0016\u0010i\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u000201J\u000e\u0010j\u001a\u0002042\u0006\u0010.\u001a\u00020/J\u0016\u0010k\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u00107\u001a\u000201J\u0016\u0010l\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u0010m\u001a\u00020\u0005J\u0010\u0010n\u001a\u0004\u0018\u00010\u00052\u0006\u0010.\u001a\u00020/J\u0016\u0010o\u001a\u0002042\u0006\u0010.\u001a\u00020/2\u0006\u0010p\u001a\u00020\u0005J\u0010\u0010q\u001a\u0004\u0018\u00010\u00052\u0006\u0010.\u001a\u00020/R\u0014\u0010\u0004\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u0007R\u0014\u0010\u000e\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0010\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0007R\u0014\u0010\u0012\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0007R\u0014\u0010\u0016\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0007R\u0014\u0010\u0018\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0007R\u000e\u0010\u001a\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\u00020\u0005X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b%\u0010\u0007R\u000e\u0010&\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000¨\u0006r"}, d2 = {"Lcom/paytmbank/upgradeKyc/utils/KycSharedPrefs;", "", "<init>", "()V", "KEY_MIN_KYC_POP_UP_N", "", "getKEY_MIN_KYC_POP_UP_N", "()Ljava/lang/String;", "KEY_FULL_KYC_POP_UP_N", "getKEY_FULL_KYC_POP_UP_N", "KEY_USER_AADHAAR_NUMBER", "getKEY_USER_AADHAAR_NUMBER", "KEY_USER_PAN_NUMBER", "getKEY_USER_PAN_NUMBER", "KEY_KYC_NAME", "getKEY_KYC_NAME", "KEY_FULL_KYC_NAME", "getKEY_FULL_KYC_NAME", "KEY_AADHAAR_VERIFIED", "getKEY_AADHAAR_VERIFIED", "KEY_IS_SHOWN_THIRD_PARTY_KEYBOARD_ALERT", "getKEY_IS_SHOWN_THIRD_PARTY_KEYBOARD_ALERT", "KEY_KYC_LAST_BOOT_COUNT", "getKEY_KYC_LAST_BOOT_COUNT", "KEY_WHEN_KEYBOARD_ALERT_SHOW", "getKEY_WHEN_KEYBOARD_ALERT_SHOW", "KEY_IS_MIN_KYC", "KEY_KYC_TYPE", "KEY_EXPIRY_TYPE", "KEY_KYC_PRIME_USER_STATUS", "KEY_KYC_APICALL_STATUS", "KEY_ISKYC_EXPIRED", "KEY_IS_PAN_SUBMITTED", "KEY_IS_PAN_VERIFIED", "KEY_IS_FORM60", "KEY_KYC_EXPIRY_DATE", "KEY_KYC_EXPIRED_POP_UP_N", "getKEY_KYC_EXPIRED_POP_UP_N", "KEY_KYC_IS_MINOR", "KEY_KYC_IS_MIN_KYC_ELIGIBLE", "KEY_IS_KYC_DONE", "KEY_AADHAAR_SUBMITTED_AS", "KEY_CST_PRIORITY_CUSTOMER_TIMESTAMP", "KYC_CREATION_TIME", "isMinKycPopToShow", "", "context", "Landroid/content/Context;", "conditionValue", "", "isFullKycPopToShow", "increaseMinKycPopNCount", "", "increaseFullKycPopNCount", "setMinKycPopUpCount", "value", "setFullKycPopUpCount", "clearAllData", "setAadhaarNumber", "number", "getAadhaarNumber", "setPanNumber", "getPanNumber", "getKYCUserStatus", "setKYCUserStatus", "setKYCType", SFMiYa.KEY_KYC_TYPE, "getKYCType", "setIsMinKYC", "isMinkyc", "getIsKycExpired", "ctx", "setIsKycExpired", "isKycExpired", "setIsPanSubmitted", "isPanSubmitted", "setIsPanVerified", "isPanVerified", "setIsForm60", "isForm60", "getKeyKycExpiryDate", "setKeyKycExpiryDate", "date", "setKeyKycIsMinor", "isMinor", "getIsMinKycEligible", "(Landroid/content/Context;)Ljava/lang/Boolean;", "setIsMinKycEligible", "minKycEligible", "getIsMinKyc", "isMinKycDone", "setKYCName", "name", "getKYCName", "setfullKYCName", "getFullKYCName", "isAadhaarVerified", "setAadhaarVerified", "status", "setIsKYCDone", "isKycDone", "setAadhaarSubmittedAs", "aadhaarSubmittedAs", "getAadhaarSubmittedAs", "getIsKYCDone", "isKycExpiredPopToShow", "increaseKycExpiredPopNCount", "setKycExpiredPopUpCount", "setKycCreationTime", "kycCreationTime", "getKycCreationTime", "setExpiryType", "expiryType", "getExpiryType", "kyc_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class KycSharedPrefs {
    public static final KycSharedPrefs INSTANCE = new KycSharedPrefs();
    private static final String KEY_MIN_KYC_POP_UP_N = "min_kyc_pop_n";
    private static final String KEY_FULL_KYC_POP_UP_N = "full_kyc_pop_n";
    private static final String KEY_USER_AADHAAR_NUMBER = "aadhaar_number";
    private static final String KEY_USER_PAN_NUMBER = SFMiYa.KEY_PAN_NUMBER;
    private static final String KEY_KYC_NAME = Utils.KEY_KYC_NAME;
    private static final String KEY_FULL_KYC_NAME = "bank_full_kyc_name";
    private static final String KEY_AADHAAR_VERIFIED = "aadhaar_verified";
    private static final String KEY_IS_SHOWN_THIRD_PARTY_KEYBOARD_ALERT = "isKycShownThirdPartyKeyboardAlert";
    private static final String KEY_KYC_LAST_BOOT_COUNT = "kycLastBootCount";
    private static final String KEY_WHEN_KEYBOARD_ALERT_SHOW = "whenKycKeyboardAlertShow";
    private static final String KEY_IS_MIN_KYC = "isMinKyc";
    private static final String KEY_KYC_TYPE = SFMiYa.KEY_KYC_TYPE;
    private static final String KEY_EXPIRY_TYPE = "expiryType";
    private static final String KEY_KYC_PRIME_USER_STATUS = SFMiYa.KEY_KYC_PRIME_USER_STATUS;
    private static final String KEY_KYC_APICALL_STATUS = "kycstsatusapicallstatus";
    private static final String KEY_ISKYC_EXPIRED = "isExpired";
    private static final String KEY_IS_PAN_SUBMITTED = "isPanSubmitted";
    private static final String KEY_IS_PAN_VERIFIED = "isPanVerified";
    private static final String KEY_IS_FORM60 = "isForm60";
    private static final String KEY_KYC_EXPIRY_DATE = "keyKycExpiryDate";
    private static final String KEY_KYC_EXPIRED_POP_UP_N = "kyc_expired_pop_n";
    private static final String KEY_KYC_IS_MINOR = "isMinor";
    private static final String KEY_KYC_IS_MIN_KYC_ELIGIBLE = "is_min_kyc_eligible";
    private static final String KEY_IS_KYC_DONE = "isKYCDone";
    private static final String KEY_AADHAAR_SUBMITTED_AS = "aadhaarSubmittedAs";
    private static final String KEY_CST_PRIORITY_CUSTOMER_TIMESTAMP = "cstPriorityCustomerTimestamp";
    private static final String KYC_CREATION_TIME = "kyccreationtime";

    private KycSharedPrefs() {
    }

    public final void clearAllData(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FsJiNjAN.MY3jR mY3jR = FsJiNjAN.eszJ2B0a;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        AAnYcst aAnYcstEszJ2B0a = mY3jR.eszJ2B0a(applicationContext, mY3jR.aXYSYCVY(), U080F.LAUNCH);
        aAnYcstEszJ2B0a.eTQUrp(KEY_KYC_PRIME_USER_STATUS, -1, false);
        aAnYcstEszJ2B0a.wtGiK9b(KEY_KYC_NAME, "", false);
        aAnYcstEszJ2B0a.wtGiK9b(KEY_FULL_KYC_NAME, "", false);
        aAnYcstEszJ2B0a.eImdmIyv(KEY_AADHAAR_VERIFIED, false, false);
        aAnYcstEszJ2B0a.oZ7qYn(KEY_KYC_IS_MIN_KYC_ELIGIBLE, false);
        aAnYcstEszJ2B0a.eTQUrp(KEY_ISKYC_EXPIRED, 0, false);
        aAnYcstEszJ2B0a.eImdmIyv(KEY_IS_MIN_KYC, false, false);
        aAnYcstEszJ2B0a.wtGiK9b(KEY_KYC_IS_MINOR, "", false);
        aAnYcstEszJ2B0a.wtGiK9b(KEY_KYC_TYPE, "", false);
        S8.AAnYcst aAnYcst = S8.AAnYcst.eszJ2B0a;
        aAnYcst.osx7Pl0E(context.getApplicationContext(), KEY_MIN_KYC_POP_UP_N, -1, false);
        aAnYcst.osx7Pl0E(context.getApplicationContext(), KEY_FULL_KYC_POP_UP_N, -1, false);
        aAnYcst.eLbhX59K(context.getApplicationContext(), KEY_KYC_EXPIRY_DATE, "", false);
        aAnYcst.eLbhX59K(context.getApplicationContext(), KEY_EXPIRY_TYPE, "", false);
        aAnYcst.zDWsfFRp(context.getApplicationContext(), KEY_IS_PAN_SUBMITTED, false);
        aAnYcst.zDWsfFRp(context.getApplicationContext(), KEY_IS_PAN_VERIFIED, false);
        aAnYcst.zDWsfFRp(context.getApplicationContext(), KEY_IS_FORM60, false);
        aAnYcst.zDWsfFRp(context.getApplicationContext(), KEY_CST_PRIORITY_CUSTOMER_TIMESTAMP, false);
        aAnYcst.zDWsfFRp(context.getApplicationContext(), KEY_IS_SHOWN_THIRD_PARTY_KEYBOARD_ALERT, true);
        aAnYcst.zDWsfFRp(context.getApplicationContext(), KEY_WHEN_KEYBOARD_ALERT_SHOW, true);
        KYCDataManager.INSTANCE.getInstance().onLogout();
        KycStatusManager.INSTANCE.getInstance().onLogout();
        UjGBKKw.zDWsfFRp.aXYSYCVY();
    }

    public final String getAadhaarNumber(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public final String getAadhaarSubmittedAs() {
        return null;
    }

    public final String getExpiryType(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public final String getFullKYCName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public final int getIsKYCDone() {
        return -1;
    }

    public final int getIsKycExpired(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return -1;
    }

    public final boolean getIsMinKyc(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    public final Boolean getIsMinKycEligible(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return null;
    }

    public final String getKEY_AADHAAR_VERIFIED() {
        return KEY_AADHAAR_VERIFIED;
    }

    public final String getKEY_FULL_KYC_NAME() {
        return KEY_FULL_KYC_NAME;
    }

    public final String getKEY_FULL_KYC_POP_UP_N() {
        return KEY_FULL_KYC_POP_UP_N;
    }

    public final String getKEY_IS_SHOWN_THIRD_PARTY_KEYBOARD_ALERT() {
        return KEY_IS_SHOWN_THIRD_PARTY_KEYBOARD_ALERT;
    }

    public final String getKEY_KYC_EXPIRED_POP_UP_N() {
        return KEY_KYC_EXPIRED_POP_UP_N;
    }

    public final String getKEY_KYC_LAST_BOOT_COUNT() {
        return KEY_KYC_LAST_BOOT_COUNT;
    }

    public final String getKEY_KYC_NAME() {
        return KEY_KYC_NAME;
    }

    public final String getKEY_MIN_KYC_POP_UP_N() {
        return KEY_MIN_KYC_POP_UP_N;
    }

    public final String getKEY_USER_AADHAAR_NUMBER() {
        return KEY_USER_AADHAAR_NUMBER;
    }

    public final String getKEY_USER_PAN_NUMBER() {
        return KEY_USER_PAN_NUMBER;
    }

    public final String getKEY_WHEN_KEYBOARD_ALERT_SHOW() {
        return KEY_WHEN_KEYBOARD_ALERT_SHOW;
    }

    public final String getKYCName(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public final String getKYCType(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public final int getKYCUserStatus(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return -1;
    }

    public final String getKeyKycExpiryDate(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return null;
    }

    public final String getKycCreationTime(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public final String getPanNumber(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public final void increaseFullKycPopNCount(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        S8.AAnYcst aAnYcst = S8.AAnYcst.eszJ2B0a;
        UpgradeKycHelper.Companion companion = UpgradeKycHelper.INSTANCE;
        Context applicationContext = companion.getUpgradeKycListener().getApplicationContext();
        String str = KEY_FULL_KYC_POP_UP_N;
        aAnYcst.osx7Pl0E(companion.getUpgradeKycListener().getApplicationContext(), str, aAnYcst.eszJ2B0a(applicationContext, str, 1, false) + 1, false);
    }

    public final void increaseKycExpiredPopNCount(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UpgradeKycHelper.INSTANCE.getUpgradeKycListenerForHome();
    }

    public final void increaseMinKycPopNCount(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        S8.AAnYcst aAnYcst = S8.AAnYcst.eszJ2B0a;
        UpgradeKycHelper.Companion companion = UpgradeKycHelper.INSTANCE;
        Context applicationContext = companion.getUpgradeKycListener().getApplicationContext();
        String str = KEY_MIN_KYC_POP_UP_N;
        aAnYcst.osx7Pl0E(companion.getUpgradeKycListener().getApplicationContext(), str, aAnYcst.eszJ2B0a(applicationContext, str, 1, false) + 1, false);
    }

    public final Boolean isAadhaarVerified(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    public final boolean isFullKycPopToShow(Context context, int conditionValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iEszJ2B0a = S8.AAnYcst.eszJ2B0a.eszJ2B0a(context.getApplicationContext(), KEY_FULL_KYC_POP_UP_N, -1, false);
        if (iEszJ2B0a == -1) {
            increaseFullKycPopNCount(context);
            return true;
        }
        if (iEszJ2B0a != conditionValue) {
            return false;
        }
        setFullKycPopUpCount(context, 0);
        return true;
    }

    public final boolean isKycExpiredPopToShow(Context context, int conditionValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        return false;
    }

    public final boolean isMinKycDone(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return getKYCUserStatus(context) == 1 && getIsKycExpired(context) == 0;
    }

    public final boolean isMinKycPopToShow(Context context, int conditionValue) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iEszJ2B0a = S8.AAnYcst.eszJ2B0a.eszJ2B0a(context.getApplicationContext(), KEY_MIN_KYC_POP_UP_N, -1, false);
        if (iEszJ2B0a == -1) {
            increaseMinKycPopNCount(context);
            return true;
        }
        if (iEszJ2B0a != conditionValue) {
            return false;
        }
        setMinKycPopUpCount(context, 0);
        return true;
    }

    public final void setAadhaarNumber(Context context, String number) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(number, "number");
    }

    public final void setAadhaarSubmittedAs(String aadhaarSubmittedAs) {
        Intrinsics.checkNotNullParameter(aadhaarSubmittedAs, "aadhaarSubmittedAs");
    }

    public final void setAadhaarVerified(Context context, boolean status) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setExpiryType(Context context, String expiryType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(expiryType, "expiryType");
    }

    public final void setFullKycPopUpCount(Context context, int value) {
        Intrinsics.checkNotNullParameter(context, "context");
        S8.AAnYcst.eszJ2B0a.osx7Pl0E(context.getApplicationContext(), KEY_FULL_KYC_POP_UP_N, value, false);
    }

    public final void setIsKycExpired(Context ctx, int isKycExpired) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public final void setIsMinKYC(Context context, boolean isMinkyc) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setIsMinKycEligible(Context ctx, boolean minKycEligible) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public final void setIsPanSubmitted(String isPanSubmitted) {
        Intrinsics.checkNotNullParameter(isPanSubmitted, "isPanSubmitted");
    }

    public final void setKYCName(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public final void setKYCType(Context context, String kycType) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setKYCUserStatus(Context context, int value) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setKeyKycExpiryDate(Context ctx, String date) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
    }

    public final void setKeyKycIsMinor(Context ctx, String isMinor) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(isMinor, "isMinor");
    }

    public final void setKycCreationTime(Context context, String kycCreationTime) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(kycCreationTime, "kycCreationTime");
    }

    public final void setKycExpiredPopUpCount(Context context, int value) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setMinKycPopUpCount(Context context, int value) {
        Intrinsics.checkNotNullParameter(context, "context");
        S8.AAnYcst.eszJ2B0a.osx7Pl0E(context.getApplicationContext(), KEY_MIN_KYC_POP_UP_N, value, false);
    }

    public final void setPanNumber(Context context, String number) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(number, "number");
    }

    public final void setfullKYCName(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    public final void setIsForm60(boolean isForm60) {
    }

    public final void setIsKYCDone(int isKycDone) {
    }

    public final void setIsPanVerified(boolean isPanVerified) {
    }
}
