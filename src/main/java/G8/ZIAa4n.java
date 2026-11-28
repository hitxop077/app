package G8;

import android.content.Context;
import android.text.TextUtils;
import com.paytmbank.paymentsBank.utils.PaymentsBankHelper;
import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class ZIAa4n {
    public static ZIAa4n eszJ2B0a;

    public static ZIAa4n eszJ2B0a(Context context) {
        if (eszJ2B0a == null) {
            eszJ2B0a = new ZIAa4n();
        }
        return eszJ2B0a;
    }

    public static ZIAa4n uTIfLNK0() {
        if (eszJ2B0a == null) {
            eszJ2B0a = new ZIAa4n();
        }
        return eszJ2B0a;
    }

    public String aXYSYCVY() {
        return eLbhX59K("pb_atm_rsa_key");
    }

    public String dUI84() {
        return eLbhX59K("bankscope_client_id_android");
    }

    public final String eLbhX59K(String str) {
        return PaymentsBankHelper.getImplListener().getStringFromGTM(str);
    }

    public String ivfTYNl() {
        return eLbhX59K("pb_passcode_rsa_key");
    }

    public String jAM6dcNA() {
        return eLbhX59K("leadAPIOnAppLaunch");
    }

    public boolean mTWLV() {
        return zDWsfFRp("bankIsWaitForAccurateLoc", true);
    }

    public String n84TFkA9() {
        return eLbhX59K("upi_bank_logo_url");
    }

    public String oZ7qYn() {
        return eLbhX59K("bankscope_secret_key_android");
    }

    public String osx7Pl0E() {
        return eLbhX59K("bank_scope_token_url");
    }

    public String oyaOvpOs() {
        String strELbhX59K = eLbhX59K("pb_login_token_encryption_secret_key");
        return TextUtils.isEmpty(strELbhX59K) ? "CinPmdLgQYZgPBXv" : strELbhX59K;
    }

    public String q1ORKN() {
        return eLbhX59K(CJRConstants.GTM_KEY_WALLET);
    }

    public String qLLw0g() {
        return eLbhX59K(CJRConstants.GTM_KEY_BASE_URL_KYC);
    }

    public Boolean rJCQt16() {
        return Boolean.valueOf(zDWsfFRp("is2fadevicebindingflowiAndroid", true));
    }

    public String rjljd6i() {
        return eLbhX59K(CJRConstants.GTM_KEY_AUTH);
    }

    public String rtsRj() {
        String strELbhX59K = eLbhX59K("setPasscodeValuesAndroid");
        return TextUtils.isEmpty(strELbhX59K) ? "featuretype=without_pass&open_screen=oauth_sdk&oauth_flow=set_passcode&callback_required=true" : strELbhX59K;
    }

    public Boolean uYRSwDm() {
        return Boolean.valueOf(zDWsfFRp("is_bank_scopetoken_enabled", true));
    }

    public Boolean yxejkub() {
        return Boolean.valueOf(zDWsfFRp("is_location_events_enabled", true));
    }

    public final boolean zDWsfFRp(String str, boolean z10) {
        return PaymentsBankHelper.getImplListener().getBooleanFromGTM(str, z10);
    }

    public String zPJpxWz() {
        return eLbhX59K(CJRConstants.GTM_KEY_BASE_URL_GOLDEN_GATE);
    }
}
