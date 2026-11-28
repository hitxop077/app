package p558s8;

import com.google.android.exoplayer2.WRf.SMGb;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final int aXYSYCVY(String str, int i10, boolean z10) {
        if (!z10) {
            if (str != null) {
                switch (str.hashCode()) {
                    case -2085442254:
                        if (str.equals("gtmKeyMaxSMSFailureAllowed")) {
                            return 1;
                        }
                        break;
                    case -612623839:
                        if (str.equals("gtmDefaultDeBTimeout")) {
                            return 30;
                        }
                        break;
                    case -289691864:
                        if (str.equals("gtmDefaultDeBPollingThreshold")) {
                            return 15;
                        }
                        break;
                    case 212558528:
                        if (str.equals("gtmDefaultDeBPollingDelay")) {
                            return 3000;
                        }
                        break;
                }
            }
        } else if (str != null) {
            switch (str.hashCode()) {
                case -2085442254:
                    if (str.equals("gtmKeyMaxSMSFailureAllowed")) {
                        return 1;
                    }
                    break;
                case -612623839:
                    if (str.equals("gtmDefaultDeBTimeout")) {
                        return 30;
                    }
                    break;
                case -289691864:
                    if (str.equals("gtmDefaultDeBPollingThreshold")) {
                        return 15;
                    }
                    break;
                case 212558528:
                    if (str.equals("gtmDefaultDeBPollingDelay")) {
                        return 3000;
                    }
                    break;
            }
        }
        return i10;
    }

    public final boolean eszJ2B0a(String key, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(key, "key");
        return z10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final String eLbhX59K(String key, boolean z10, String defaultValue) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        String str = SMGb.blTm;
        if (!z10) {
            switch (key.hashCode()) {
                case -2001133091:
                    if (key.equals("oauthClientID")) {
                        return "bank-oauth-androidapp-default-prod";
                    }
                    break;
                case -1950340066:
                    if (key.equals("oauthInitiateDebUrl")) {
                        return "https://oauth.paytmbank.com/bank-oauth/ext/v1/workflow/initiate";
                    }
                    break;
                case -1804886866:
                    if (key.equals("oauthLoginTCUrl")) {
                        return "https://www.paytmbank.com/Terms%26Conditions";
                    }
                    break;
                case -1710904059:
                    if (key.equals("oauthDeviceBindingStatusUrl")) {
                        return "https://oauth.paytmbank.com/bank-oauth/ext/v1/workflow/execute";
                    }
                    break;
                case -1487357899:
                    if (key.equals("privacyPolicyUrl")) {
                        return "https://www.paytmbank.com/PrivacyPolicy";
                    }
                    break;
                case 679765070:
                    if (key.equals(str)) {
                        return "{\"upi_telco_icons\":{\"airtel\":\"\", \"vodafone\":\"\", \"jio\":\"\", \"mtnl\":\"\", \"idea\":\"\", \"bsnl\":\"\", \"rcom\":\"\"}}";
                    }
                    break;
                case 937194925:
                    if (key.equals("oauthInitiateV2ClientTokenUrl")) {
                        return "https://oauth.paytmbank.com/bank-oauth/ext/v2/client/token";
                    }
                    break;
                case 1403856445:
                    if (key.equals("oauthCountryList")) {
                        return "[{\"country\":\"Australia\",\"isd_code\":\"61\",\"iso_code\":\"AU\",\"pattern\":\"3-3-3\",\"regex\":\"^[45]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Canada\",\"isd_code\":\"1\",\"iso_code\":\"CA\",\"pattern\":\"3-3-4\",\"regex\":\"^[0-9]\\\\d{9}$\",\"delimiters\":\"1-2\"},{\"country\":\"Hong Kong\",\"isd_code\":\"852\",\"iso_code\":\"HK\",\"pattern\":\"4-4-0\",\"regex\":\"^[4-9]\\\\d{7}$\",\"delimiters\":\"2-0\"},{\"country\":\"India\",\"isd_code\":\"91\",\"iso_code\":\"IN\",\"pattern\":\"5-5-0\",\"regex\":\"^[6789]\\\\d{9}$\",\"delimiters\":\"2-0\"},{\"country\":\"Oman\",\"isd_code\":\"968\",\"iso_code\":\"OM\",\"pattern\":\"4-4-0\",\"regex\":\"^[79]\\\\d{7}$\",\"delimiters\":\"2-0\"},{\"country\":\"Qatar\",\"isd_code\":\"974\",\"iso_code\":\"QA\",\"pattern\":\"8-0-0\",\"regex\":\"^[3567]\\\\d{7}$\",\"delimiters\":\"0-0\"},{\"country\":\"Saudi Arabia\",\"isd_code\":\"966\",\"iso_code\":\"SA\",\"pattern\":\"2-7-0\",\"regex\":\"^[0-9]\\\\d{8}$\",\"delimiters\":\"2-0\"},{\"country\":\"Singapore\",\"isd_code\":\"65\",\"iso_code\":\"SG\",\"pattern\":\"4-4-0\",\"regex\":\"^[1-9]\\\\d{7}$\",\"delimiters\":\"2-0\"},{\"country\":\"United Arab Emirates\",\"isd_code\":\"971\",\"iso_code\":\"AE\",\"pattern\":\"2-3-4\",\"regex\":\"^[0-9]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"United Kingdom\",\"isd_code\":\"44\",\"iso_code\":\"GB\",\"pattern\":\"4-6-0\",\"regex\":\"^(7)\\\\d{9}$\",\"delimiters\":\"2-0\"},{\"country\":\"United States of America\",\"isd_code\":\"1\",\"iso_code\":\"US\",\"pattern\":\"3-3-4\",\"regex\":\"^[0-9]\\\\d{9}$\",\"delimiters\":\"1-3\"},{\"country\":\"Argentina\",\"isd_code\":\"54\",\"iso_code\":\"AR\",\"pattern\":\"10-0-0\",\"regex\":\"^[0-9]\\\\d{9}$\",\"delimiters\":\"0-0\"},{\"country\":\"Brazil\",\"isd_code\":\"55\",\"iso_code\":\"BR\",\"pattern\":\"2-5-4\",\"regex\":\"^\\\\d{2}9\\\\d{8}$\",\"delimiters\":\"2-3\"},{\"country\":\"China\",\"isd_code\":\"86\",\"iso_code\":\"CN\",\"pattern\":\"3-4-4\",\"regex\":\"^1[3-9]\\\\d{9}$\",\"delimiters\":\"2-2\"},{\"country\":\"France\",\"isd_code\":\"33\",\"iso_code\":\"FR\",\"pattern\":\"1-2-2-2-2\",\"regex\":\"^[67]\\\\d{8}$\",\"delimiters\":\"2-2-2-2\"},{\"country\":\"Germany\",\"isd_code\":\"49\",\"iso_code\":\"DE\",\"pattern\":\"\",\"regex\":\"^[0-9]+$\",\"delimiters\":\"0-0\"},{\"country\":\"Indonesia\",\"isd_code\":\"62\",\"iso_code\":\"ID\",\"pattern\":\"\",\"regex\":\"^8[0-9]+$\",\"delimiters\":\"0-0\"},{\"country\":\"Italy\",\"isd_code\":\"39\",\"iso_code\":\"IT\",\"pattern\":\"3-7\",\"regex\":\"^3\\\\d{9}$\",\"delimiters\":\"2-0\"},{\"country\":\"Japan\",\"isd_code\":\"81\",\"iso_code\":\"JP\",\"pattern\":\"2-3-4\",\"regex\":\"^\\\\d{9}$\",\"delimiters\":\"2-2\"},{\"country\":\"Republic of Korea\",\"isd_code\":\"82\",\"iso_code\":\"KR\",\"pattern\":\"2-4-4\",\"regex\":\"^1\\\\d{9}$\",\"delimiters\":\"2-2\"},{\"country\":\"Mexico\",\"isd_code\":\"52\",\"iso_code\":\"MX\",\"pattern\":\"10-0\",\"regex\":\"^[2-9]\\\\d{9}$\",\"delimiters\":\"0-0\"},{\"country\":\"Russia\",\"isd_code\":\"7\",\"iso_code\":\"RU\",\"pattern\":\"3-3-2-2\",\"regex\":\"^\\\\d{10}$\",\"delimiters\":\"2-3-3\"},{\"country\":\"South Africa\",\"isd_code\":\"27\",\"iso_code\":\"ZA\",\"pattern\":\"2-3-4\",\"regex\":\"^\\\\d{9}$\",\"delimiters\":\"2-2\"},{\"country\":\"Turkey\",\"isd_code\":\"90\",\"iso_code\":\"TR\",\"pattern\":\"3-3-2-2\",\"regex\":\"^5\\\\d{9}$\",\"delimiters\":\"2-2-2\"},{\"country\":\"Austria\",\"isd_code\":\"43\",\"iso_code\":\"AT\",\"pattern\":\"\",\"regex\":\"^6[0-9]+$\",\"delimiters\":\"0-0\"},{\"country\":\"Belgium\",\"isd_code\":\"32\",\"iso_code\":\"BE\",\"pattern\":\"3-2-2-2\",\"regex\":\"^4\\\\d{8}$\",\"delimiters\":\"2-2-2\"},{\"country\":\"Bulgaria\",\"isd_code\":\"359\",\"iso_code\":\"BG\",\"pattern\":\"\",\"regex\":\"^[0-9]+$\",\"delimiters\":\"0-0\"},{\"country\":\"Croatia\",\"isd_code\":\"385\",\"iso_code\":\"HR\",\"pattern\":\"9-0\",\"regex\":\"^9\\\\d{8}$\",\"delimiters\":\"0-0\"},{\"country\":\"Republic of Cyprus\",\"isd_code\":\"357\",\"iso_code\":\"CY\",\"pattern\":\"2-6\",\"regex\":\"^9\\\\d{7}$\",\"delimiters\":\"2-0\"},{\"country\":\"Czech Republic\",\"isd_code\":\"420\",\"iso_code\":\"CZ\",\"pattern\":\"3-3-3\",\"regex\":\"^[67]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Denmark\",\"isd_code\":\"45\",\"iso_code\":\"DK\",\"pattern\":\"2-2-2-2\",\"regex\":\"^\\\\d{8}$\",\"delimiters\":\"2-2-2\"},{\"country\":\"Estonia\",\"isd_code\":\"372\",\"iso_code\":\"EE\",\"pattern\":\"8-0\",\"regex\":\"^[58]\\\\d{7}$\",\"delimiters\":\"0-0\"},{\"country\":\"Finland\",\"isd_code\":\"358\",\"iso_code\":\"FI\",\"pattern\":\"\",\"regex\":\"^[45][0-9]+$\",\"delimiters\":\"0-0\"},{\"country\":\"Greece\",\"isd_code\":\"30\",\"iso_code\":\"GR\",\"pattern\":\"3-3-4\",\"regex\":\"^[6]\\\\d{9}$\",\"delimiters\":\"2-2\"},{\"country\":\"Hungary\",\"isd_code\":\"36\",\"iso_code\":\"HU\",\"pattern\":\"2-3-4\",\"regex\":\"^\\\\d{9}$\",\"delimiters\":\"2-2\"},{\"country\":\"Ireland\",\"isd_code\":\"353\",\"iso_code\":\"IE\",\"pattern\":\"2-3-4\",\"regex\":\"^[8]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Latvia\",\"isd_code\":\"371\",\"iso_code\":\"LV\",\"pattern\":\"3-2-3\",\"regex\":\"^[2]\\\\d{7}$\",\"delimiters\":\"2-2\"},{\"country\":\"Lithuania\",\"isd_code\":\"370\",\"iso_code\":\"LT\",\"pattern\":\"\",\"regex\":\"^[6][0-9]+$\",\"delimiters\":\"0-0\"},{\"country\":\"Luxembourg\",\"isd_code\":\"352\",\"iso_code\":\"LU\",\"pattern\":\"3-3-3\",\"regex\":\"^[6]\\\\d{1}[1]\\\\d{6}$\",\"delimiters\":\"2-2\"},{\"country\":\"Malta\",\"isd_code\":\"356\",\"iso_code\":\"MT\",\"pattern\":\"4-4\",\"regex\":\"^[79][9]\\\\d{6}$\",\"delimiters\":\"2-0\"},{\"country\":\"Netherlands\",\"isd_code\":\"31\",\"iso_code\":\"NL\",\"pattern\":\"1-4-4\",\"regex\":\"^[6]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Poland\",\"isd_code\":\"48\",\"iso_code\":\"PL\",\"pattern\":\"3-3-3\",\"regex\":\"^[45678]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Romania\",\"isd_code\":\"40\",\"iso_code\":\"RO\",\"pattern\":\"3-3-3\",\"regex\":\"^[7]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Slovenia\",\"isd_code\":\"386\",\"iso_code\":\"SI\",\"pattern\":\"8-0\",\"regex\":\"^[34567]\\\\d{7}$\",\"delimiters\":\"0-0\"},{\"country\":\"Spain\",\"isd_code\":\"34\",\"iso_code\":\"ES\",\"pattern\":\"3-3-3\",\"regex\":\"^[67]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Sweden\",\"isd_code\":\"46\",\"iso_code\":\"SE\",\"pattern\":\"\",\"regex\":\"^[7][0-9]+$\",\"delimiters\":\"0-0\"}]";
                    }
                    break;
                case 1773011136:
                    if (key.equals("oauthInitiateWorkflowUrl")) {
                        return "https://oauth.paytmbank.com/bank-oauth/ext/v1/workflow/initiate";
                    }
                    break;
                case 1926681403:
                    if (key.equals("oauthFetchUserDetailsUrl")) {
                        return "https://oauth.paytmbank.com/bank-oauth/ext/v2/user";
                    }
                    break;
                case 1954226834:
                    if (key.equals("oauthClientSecret")) {
                        return "d2a94e4b-840d-41e3-bb14-37e826ae7ad1";
                    }
                    break;
            }
        } else {
            switch (key.hashCode()) {
                case -2001133091:
                    if (key.equals("oauthClientID")) {
                        return "";
                    }
                    break;
                case -1950340066:
                    if (key.equals("oauthInitiateDebUrl")) {
                        return "https://oauth-ite.paytmbank.com/bank-oauth/ext/v1/workflow/initiate";
                    }
                    break;
                case -1804886866:
                    if (key.equals("oauthLoginTCUrl")) {
                        return "https://www.paytmbank.com/Terms%26Conditions";
                    }
                    break;
                case -1710904059:
                    if (key.equals("oauthDeviceBindingStatusUrl")) {
                        return "https://oauth-ite.paytmbank.com/bank-oauth/ext/v1/workflow/execute";
                    }
                    break;
                case -1487357899:
                    if (key.equals("privacyPolicyUrl")) {
                        return "https://www.paytmbank.com/PrivacyPolicy";
                    }
                    break;
                case 679765070:
                    if (key.equals(str)) {
                        return "{\"upi_telco_icons\":{\"airtel\":\"\", \"vodafone\":\"\", \"jio\":\"\", \"mtnl\":\"\", \"idea\":\"\", \"bsnl\":\"\", \"rcom\":\"\"}}";
                    }
                    break;
                case 937194925:
                    if (key.equals("oauthInitiateV2ClientTokenUrl")) {
                        return "https://oauth-ite.paytmbank.com/bank-oauth/ext/v2/client/token";
                    }
                    break;
                case 1403856445:
                    if (key.equals("oauthCountryList")) {
                        return "[{\"country\":\"Australia\",\"isd_code\":\"61\",\"iso_code\":\"AU\",\"pattern\":\"3-3-3\",\"regex\":\"^[45]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Canada\",\"isd_code\":\"1\",\"iso_code\":\"CA\",\"pattern\":\"3-3-4\",\"regex\":\"^[0-9]\\\\d{9}$\",\"delimiters\":\"1-2\"},{\"country\":\"Hong Kong\",\"isd_code\":\"852\",\"iso_code\":\"HK\",\"pattern\":\"4-4-0\",\"regex\":\"^[4-9]\\\\d{7}$\",\"delimiters\":\"2-0\"},{\"country\":\"India\",\"isd_code\":\"91\",\"iso_code\":\"IN\",\"pattern\":\"5-5-0\",\"regex\":\"^[6789]\\\\d{9}$\",\"delimiters\":\"2-0\"},{\"country\":\"Oman\",\"isd_code\":\"968\",\"iso_code\":\"OM\",\"pattern\":\"4-4-0\",\"regex\":\"^[79]\\\\d{7}$\",\"delimiters\":\"2-0\"},{\"country\":\"Qatar\",\"isd_code\":\"974\",\"iso_code\":\"QA\",\"pattern\":\"8-0-0\",\"regex\":\"^[3567]\\\\d{7}$\",\"delimiters\":\"0-0\"},{\"country\":\"Saudi Arabia\",\"isd_code\":\"966\",\"iso_code\":\"SA\",\"pattern\":\"2-7-0\",\"regex\":\"^[0-9]\\\\d{8}$\",\"delimiters\":\"2-0\"},{\"country\":\"Singapore\",\"isd_code\":\"65\",\"iso_code\":\"SG\",\"pattern\":\"4-4-0\",\"regex\":\"^[1-9]\\\\d{7}$\",\"delimiters\":\"2-0\"},{\"country\":\"United Arab Emirates\",\"isd_code\":\"971\",\"iso_code\":\"AE\",\"pattern\":\"2-3-4\",\"regex\":\"^[0-9]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"United Kingdom\",\"isd_code\":\"44\",\"iso_code\":\"GB\",\"pattern\":\"4-6-0\",\"regex\":\"^(7)\\\\d{9}$\",\"delimiters\":\"2-0\"},{\"country\":\"United States of America\",\"isd_code\":\"1\",\"iso_code\":\"US\",\"pattern\":\"3-3-4\",\"regex\":\"^[0-9]\\\\d{9}$\",\"delimiters\":\"1-3\"},{\"country\":\"Argentina\",\"isd_code\":\"54\",\"iso_code\":\"AR\",\"pattern\":\"10-0-0\",\"regex\":\"^[0-9]\\\\d{9}$\",\"delimiters\":\"0-0\"},{\"country\":\"Brazil\",\"isd_code\":\"55\",\"iso_code\":\"BR\",\"pattern\":\"2-5-4\",\"regex\":\"^\\\\d{2}9\\\\d{8}$\",\"delimiters\":\"2-3\"},{\"country\":\"China\",\"isd_code\":\"86\",\"iso_code\":\"CN\",\"pattern\":\"3-4-4\",\"regex\":\"^1[3-9]\\\\d{9}$\",\"delimiters\":\"2-2\"},{\"country\":\"France\",\"isd_code\":\"33\",\"iso_code\":\"FR\",\"pattern\":\"1-2-2-2-2\",\"regex\":\"^[67]\\\\d{8}$\",\"delimiters\":\"2-2-2-2\"},{\"country\":\"Germany\",\"isd_code\":\"49\",\"iso_code\":\"DE\",\"pattern\":\"\",\"regex\":\"^[0-9]+$\",\"delimiters\":\"0-0\"},{\"country\":\"Indonesia\",\"isd_code\":\"62\",\"iso_code\":\"ID\",\"pattern\":\"\",\"regex\":\"^8[0-9]+$\",\"delimiters\":\"0-0\"},{\"country\":\"Italy\",\"isd_code\":\"39\",\"iso_code\":\"IT\",\"pattern\":\"3-7\",\"regex\":\"^3\\\\d{9}$\",\"delimiters\":\"2-0\"},{\"country\":\"Japan\",\"isd_code\":\"81\",\"iso_code\":\"JP\",\"pattern\":\"2-3-4\",\"regex\":\"^\\\\d{9}$\",\"delimiters\":\"2-2\"},{\"country\":\"Republic of Korea\",\"isd_code\":\"82\",\"iso_code\":\"KR\",\"pattern\":\"2-4-4\",\"regex\":\"^1\\\\d{9}$\",\"delimiters\":\"2-2\"},{\"country\":\"Mexico\",\"isd_code\":\"52\",\"iso_code\":\"MX\",\"pattern\":\"10-0\",\"regex\":\"^[2-9]\\\\d{9}$\",\"delimiters\":\"0-0\"},{\"country\":\"Russia\",\"isd_code\":\"7\",\"iso_code\":\"RU\",\"pattern\":\"3-3-2-2\",\"regex\":\"^\\\\d{10}$\",\"delimiters\":\"2-3-3\"},{\"country\":\"South Africa\",\"isd_code\":\"27\",\"iso_code\":\"ZA\",\"pattern\":\"2-3-4\",\"regex\":\"^\\\\d{9}$\",\"delimiters\":\"2-2\"},{\"country\":\"Turkey\",\"isd_code\":\"90\",\"iso_code\":\"TR\",\"pattern\":\"3-3-2-2\",\"regex\":\"^5\\\\d{9}$\",\"delimiters\":\"2-2-2\"},{\"country\":\"Austria\",\"isd_code\":\"43\",\"iso_code\":\"AT\",\"pattern\":\"\",\"regex\":\"^6[0-9]+$\",\"delimiters\":\"0-0\"},{\"country\":\"Belgium\",\"isd_code\":\"32\",\"iso_code\":\"BE\",\"pattern\":\"3-2-2-2\",\"regex\":\"^4\\\\d{8}$\",\"delimiters\":\"2-2-2\"},{\"country\":\"Bulgaria\",\"isd_code\":\"359\",\"iso_code\":\"BG\",\"pattern\":\"\",\"regex\":\"^[0-9]+$\",\"delimiters\":\"0-0\"},{\"country\":\"Croatia\",\"isd_code\":\"385\",\"iso_code\":\"HR\",\"pattern\":\"9-0\",\"regex\":\"^9\\\\d{8}$\",\"delimiters\":\"0-0\"},{\"country\":\"Republic of Cyprus\",\"isd_code\":\"357\",\"iso_code\":\"CY\",\"pattern\":\"2-6\",\"regex\":\"^9\\\\d{7}$\",\"delimiters\":\"2-0\"},{\"country\":\"Czech Republic\",\"isd_code\":\"420\",\"iso_code\":\"CZ\",\"pattern\":\"3-3-3\",\"regex\":\"^[67]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Denmark\",\"isd_code\":\"45\",\"iso_code\":\"DK\",\"pattern\":\"2-2-2-2\",\"regex\":\"^\\\\d{8}$\",\"delimiters\":\"2-2-2\"},{\"country\":\"Estonia\",\"isd_code\":\"372\",\"iso_code\":\"EE\",\"pattern\":\"8-0\",\"regex\":\"^[58]\\\\d{7}$\",\"delimiters\":\"0-0\"},{\"country\":\"Finland\",\"isd_code\":\"358\",\"iso_code\":\"FI\",\"pattern\":\"\",\"regex\":\"^[45][0-9]+$\",\"delimiters\":\"0-0\"},{\"country\":\"Greece\",\"isd_code\":\"30\",\"iso_code\":\"GR\",\"pattern\":\"3-3-4\",\"regex\":\"^[6]\\\\d{9}$\",\"delimiters\":\"2-2\"},{\"country\":\"Hungary\",\"isd_code\":\"36\",\"iso_code\":\"HU\",\"pattern\":\"2-3-4\",\"regex\":\"^\\\\d{9}$\",\"delimiters\":\"2-2\"},{\"country\":\"Ireland\",\"isd_code\":\"353\",\"iso_code\":\"IE\",\"pattern\":\"2-3-4\",\"regex\":\"^[8]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Latvia\",\"isd_code\":\"371\",\"iso_code\":\"LV\",\"pattern\":\"3-2-3\",\"regex\":\"^[2]\\\\d{7}$\",\"delimiters\":\"2-2\"},{\"country\":\"Lithuania\",\"isd_code\":\"370\",\"iso_code\":\"LT\",\"pattern\":\"\",\"regex\":\"^[6][0-9]+$\",\"delimiters\":\"0-0\"},{\"country\":\"Luxembourg\",\"isd_code\":\"352\",\"iso_code\":\"LU\",\"pattern\":\"3-3-3\",\"regex\":\"^[6]\\\\d{1}[1]\\\\d{6}$\",\"delimiters\":\"2-2\"},{\"country\":\"Malta\",\"isd_code\":\"356\",\"iso_code\":\"MT\",\"pattern\":\"4-4\",\"regex\":\"^[79][9]\\\\d{6}$\",\"delimiters\":\"2-0\"},{\"country\":\"Netherlands\",\"isd_code\":\"31\",\"iso_code\":\"NL\",\"pattern\":\"1-4-4\",\"regex\":\"^[6]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Poland\",\"isd_code\":\"48\",\"iso_code\":\"PL\",\"pattern\":\"3-3-3\",\"regex\":\"^[45678]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Romania\",\"isd_code\":\"40\",\"iso_code\":\"RO\",\"pattern\":\"3-3-3\",\"regex\":\"^[7]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Slovenia\",\"isd_code\":\"386\",\"iso_code\":\"SI\",\"pattern\":\"8-0\",\"regex\":\"^[34567]\\\\d{7}$\",\"delimiters\":\"0-0\"},{\"country\":\"Spain\",\"isd_code\":\"34\",\"iso_code\":\"ES\",\"pattern\":\"3-3-3\",\"regex\":\"^[67]\\\\d{8}$\",\"delimiters\":\"2-2\"},{\"country\":\"Sweden\",\"isd_code\":\"46\",\"iso_code\":\"SE\",\"pattern\":\"\",\"regex\":\"^[7][0-9]+$\",\"delimiters\":\"0-0\"}]";
                    }
                    break;
                case 1773011136:
                    if (key.equals("oauthInitiateWorkflowUrl")) {
                        return "https://oauth-ite.paytmbank.com/bank-oauth/ext/v1/workflow/initiate";
                    }
                    break;
                case 1926681403:
                    if (key.equals("oauthFetchUserDetailsUrl")) {
                        return "https://oauth-ite.paytmbank.com/bank-oauth/ext/v2/user";
                    }
                    break;
                case 1954226834:
                    if (key.equals("oauthClientSecret")) {
                        return "";
                    }
                    break;
            }
        }
        return defaultValue;
    }
}
