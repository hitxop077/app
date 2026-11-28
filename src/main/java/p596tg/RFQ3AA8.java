package p596tg;

import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import p261ig.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class RFQ3AA8 {
    public static final RFQ3AA8 eszJ2B0a = new RFQ3AA8();

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int eszJ2B0a(String isoCode) {
        Intrinsics.checkNotNullParameter(isoCode, "isoCode");
        String upperCase = isoCode.toUpperCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
        switch (upperCase.hashCode()) {
            case 2084:
                if (upperCase.equals("AE")) {
                    return U080F.oauth_login_flag_uae;
                }
                break;
            case 2097:
                if (upperCase.equals("AR")) {
                    return U080F.oauth_login_flag_argentina;
                }
                break;
            case 2100:
                if (upperCase.equals("AU")) {
                    return U080F.oauth_login_flag_australia;
                }
                break;
            case 2142:
                if (upperCase.equals("CA")) {
                    return U080F.oauth_login_flag_canada;
                }
                break;
            case 2252:
                if (upperCase.equals("FR")) {
                    return U080F.oauth_login_flag_france;
                }
                break;
            case 2267:
                if (upperCase.equals("GB")) {
                    return U080F.oauth_login_flag_uk;
                }
                break;
            case 2307:
                if (upperCase.equals("HK")) {
                    return U080F.oauth_login_flag_hongkong;
                }
                break;
            case 2341:
                if (upperCase.equals("IN")) {
                    return U080F.oauth_login_flag_india;
                }
                break;
            case 2476:
                if (upperCase.equals("MY")) {
                    return U080F.oauth_login_flag_malaysia;
                }
                break;
            case 2526:
                if (upperCase.equals(SDKConstants.KEY_MERCHANT_TYPE)) {
                    return U080F.oauth_login_flag_oman;
                }
                break;
            case 2576:
                if (upperCase.equals("QA")) {
                    return U080F.oauth_login_flag_qatar;
                }
                break;
            case 2638:
                if (upperCase.equals("SA")) {
                    return U080F.oauth_login_flag_saudi;
                }
                break;
            case 2644:
                if (upperCase.equals("SG")) {
                    return U080F.oauth_login_flag_singapore;
                }
                break;
            case 2718:
                if (upperCase.equals("US")) {
                    return U080F.oauth_login_flag_usa;
                }
                break;
        }
        return U080F.oauth_login_flag_unknown_default;
    }
}
