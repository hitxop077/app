package G8;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.paytmbank.paymentsBank.utils.DeeplinkManager;
import com.paytmbank.paymentsBank.utils.PBUtils;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import com.paytmbank.upgradeKyc.helper.GTMConstants;
import n6gcj6.sMYe.vCeOCsg;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class FOuNY {
    public static String aXYSYCVY(String str) {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("pb_h5_bankOnboarding_deeplink");
        if (!PBUtils.INSTANCE.isEmpty(stringFromGTM)) {
            return TextUtils.isEmpty(str) ? stringFromGTM : stringFromGTM.concat("&accountStatus=".concat(str));
        }
        if (TextUtils.isEmpty(str)) {
            return DeeplinkManager.deeplinkSchemaName() + "common_kyc?featuretype=common_mini&open_screen=bankOnboarding";
        }
        return DeeplinkManager.deeplinkSchemaName() + "common_kyc?featuretype=common_mini&open_screen=bankOnboarding".concat("&accountStatus=".concat(str));
    }

    public static boolean bsO5Vo() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("isBankOpenWifiCheckEnable", true);
    }

    public static boolean c1pvtY() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("isBankTbJCheckEnable", false);
    }

    public static String dUI84() {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("pbH5ForgotPasscodeUrl");
        if (URLUtil.isValidUrl(stringFromGTM)) {
            return stringFromGTM;
        }
        return (PaymentsBankHelper.getImplListener().getBuildConfigBuildType() == null || !PaymentsBankHelper.getImplListener().getBuildConfigBuildType().equalsIgnoreCase(SDKConstants.KEY_STAGING_API)) ? "https://bankapp-home.paytmbank.com/ppbl/forgot-passcode" : "https://bankapp-ite.paytmbank.com/ppbl/forgot-passcode";
    }

    public static boolean eImdmIyv() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("bankEnableTemperingCheck", false);
    }

    public static String eLbhX59K() {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("dbt_index");
        if (URLUtil.isValidUrl(stringFromGTM)) {
            return stringFromGTM;
        }
        return (PaymentsBankHelper.getImplListener().getBuildConfigBuildType() == null || !PaymentsBankHelper.getImplListener().getBuildConfigBuildType().equalsIgnoreCase(SDKConstants.KEY_STAGING_API)) ? "https://dbt.paytmbank.com" : "https://dbt-ite.paytmbank.com";
    }

    public static boolean eTQUrp() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("pb_is_wallet_enabled_if_bank_acc_not_found", false);
    }

    public static String eszJ2B0a() {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("fetchBankStatus");
        if (URLUtil.isValidUrl(stringFromGTM)) {
            return stringFromGTM;
        }
        return (PaymentsBankHelper.getImplListener().getBuildConfigBuildType() == null || !PaymentsBankHelper.getImplListener().getBuildConfigBuildType().equalsIgnoreCase(SDKConstants.KEY_STAGING_API)) ? "https://veneer.paytmbank.com/middleware-veneer/ext/v1/login/prerequisite" : "https://veneer-ite.paytmbank.com/middleware-veneer/ext/v1/login/prerequisite";
    }

    public static String ivfTYNl() {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("pbDebitCardUrl");
        if (PBUtils.INSTANCE.isEmpty(stringFromGTM)) {
            return (PaymentsBankHelper.getImplListener().getBuildConfigBuildType() == null || !PaymentsBankHelper.getImplListener().getBuildConfigBuildType().equalsIgnoreCase(SDKConstants.KEY_STAGING_API)) ? "https://bankapp-home.paytmbank.com/ppbl/debitcard" : "https://bankapp-ite.paytmbank.com/ppbl/debitcard";
        }
        return stringFromGTM;
    }

    public static boolean jAM6dcNA() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("isdevicebindingflowOnLoginAndroid", true);
    }

    public static boolean mK94T() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("pbopenH5ForgotPasscodeflowAndroid", false);
    }

    public static boolean mTWLV() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("showAccountOpeningFromWallet_Android", false);
    }

    public static boolean n84TFkA9() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("isLogRootedCheckEnableV2", false);
    }

    public static String nyeBEo() {
        return DeeplinkManager.deeplinkSchemaName() + "cst_flow?featuretype=vertical_detail&verticalId=4&templateId=6";
    }

    public static String oZ7qYn() {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("pbH5RemittanceUrl");
        if (URLUtil.isValidUrl(stringFromGTM)) {
            return stringFromGTM;
        }
        return (PaymentsBankHelper.getImplListener().getBuildConfigBuildType() == null || !PaymentsBankHelper.getImplListener().getBuildConfigBuildType().equalsIgnoreCase(SDKConstants.KEY_STAGING_API)) ? "https://bankapp-home.paytmbank.com/ppbl/remittance/check" : "https://bankapp-ite.paytmbank.com/ppbl/remittance/check";
    }

    public static boolean oyaOvpOs() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("isBankBootCheckEnable", true);
    }

    public static String q1ORKN() {
        return PaymentsBankHelper.getImplListener().getStringFromGTM(GTMConstants.BANK_ROOT_CHECK_M3_KEY_LIST);
    }

    public static String qLLw0g() {
        return PaymentsBankHelper.getImplListener().getStringFromGTM(GTMConstants.BANK_ROOT_CHECK_M2_KEY_LIST);
    }

    public static boolean rJCQt16() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("isBankDevicebindingEnabled", true);
    }

    public static String rjljd6i() {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("pbH5HomeUrl");
        if (PBUtils.INSTANCE.isEmpty(stringFromGTM)) {
            return (PaymentsBankHelper.getImplListener().getBuildConfigBuildType() == null || !PaymentsBankHelper.getImplListener().getBuildConfigBuildType().equalsIgnoreCase(SDKConstants.KEY_STAGING_API)) ? "https://bankapp-home.paytmbank.com/ppbl/home" : "https://bankapp-ite.paytmbank.com/ppbl/home";
        }
        return stringFromGTM;
    }

    public static boolean rtsRj() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("showBiometricLogin", false);
    }

    public static boolean sMxPLer() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("bankEnableRootedCheckV2", false);
    }

    public static String uTIfLNK0() {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("bankStatusBarColor");
        return PBUtils.INSTANCE.isEmpty(stringFromGTM) ? "#FAFAFA" : stringFromGTM;
    }

    public static String uYRSwDm() {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("pbH5UrlWithoutPass");
        if (URLUtil.isValidUrl(stringFromGTM)) {
            return stringFromGTM;
        }
        return (PaymentsBankHelper.getImplListener().getBuildConfigBuildType() == null || !PaymentsBankHelper.getImplListener().getBuildConfigBuildType().equalsIgnoreCase(SDKConstants.KEY_STAGING_API)) ? "https://bankapp-home.paytmbank.com/ppbl/withoutpass" : "https://bankapp-ite.paytmbank.com/ppbl/withoutpass";
    }

    public static boolean yxejkub() {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM("showAccountOpeningFromPassbook_Android", false);
    }

    public static String zDWsfFRp(String str) {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("pb_wallet_landing_page_deeplink");
        if (!PBUtils.INSTANCE.isEmpty(stringFromGTM)) {
            if (TextUtils.isEmpty(str)) {
                return stringFromGTM;
            }
            return stringFromGTM.concat("&isBankAccountIssued" + str.equalsIgnoreCase("ISSUED"));
        }
        if (TextUtils.isEmpty(str)) {
            return DeeplinkManager.deeplinkSchemaName() + p497q7.SFMiYa.APP_LINK_URL_TYPE_PAYTM_WALLET_COPY;
        }
        return DeeplinkManager.deeplinkSchemaName() + "cash_wallet?featuretype=add_money&isBankAccountIssued" + str.equalsIgnoreCase("ISSUED");
    }

    public static String zPJpxWz() {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM("pbH5PrepaidCardUrl");
        if (URLUtil.isValidUrl(stringFromGTM)) {
            return stringFromGTM;
        }
        return (PaymentsBankHelper.getImplListener().getBuildConfigBuildType() == null || !PaymentsBankHelper.getImplListener().getBuildConfigBuildType().equalsIgnoreCase(SDKConstants.KEY_STAGING_API)) ? "https://bankapp-home.paytmbank.com/ppbl/card/common" : "https://bankapp-ite.paytmbank.com/ppbl/card/common";
    }

    public static String osx7Pl0E() {
        String stringFromGTM = PaymentsBankHelper.getImplListener().getStringFromGTM(vCeOCsg.utCAiAtt);
        if (PBUtils.INSTANCE.isEmpty(stringFromGTM)) {
            if (PaymentsBankHelper.getImplListener().getBuildConfigBuildType() != null && PaymentsBankHelper.getImplListener().getBuildConfigBuildType().equalsIgnoreCase(SDKConstants.KEY_STAGING_API)) {
                return "https://bankapp-ite.paytmbank.com/ppbl/fd";
            }
            return "https://bankapp-home.paytmbank.com/ppbl/fd";
        }
        return stringFromGTM;
    }
}
