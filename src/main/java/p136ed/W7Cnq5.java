package p136ed;

import net.one97.paytm.dynamic.module.mall.communicator.util.CJRConstants;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 {
    public static final W7Cnq5 eszJ2B0a = new W7Cnq5();
    public static final AAnYcst aXYSYCVY = XbU7b.zDWsfFRp();
    public static final int eLbhX59K = 8;

    public static final String aXYSYCVY() {
        return aXYSYCVY.getString(ScanPayGtmKeys.KEY_PREFERENCE_URL);
    }

    public static final String dUI84() {
        return aXYSYCVY.getString("leadAPIOnAppLaunch");
    }

    public static final String eLbhX59K() {
        return aXYSYCVY.getString(CJRConstants.GTM_KEY_AUTH);
    }

    public static final String eszJ2B0a() {
        return aXYSYCVY.getString("api_timeouts_url_tpap_v2", "https://webappsstatic.paytm.com/upi-config-android/v1/androidConfig.json");
    }

    public static final String ivfTYNl() {
        return aXYSYCVY.getString(CJRConstants.GTM_KEY_BASE_URL_KYC);
    }

    public static final String osx7Pl0E() {
        return aXYSYCVY.getString(CJRConstants.GTM_KEY_WALLET);
    }

    public static final String zDWsfFRp() {
        return aXYSYCVY.getString(CJRConstants.GTM_KEY_BASE_URL_GOLDEN_GATE);
    }
}
