package p454op;

import Ec.MY3jR;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.text.TextUtils;
import com.paytmmoney.lite.mod.util.PMConstants;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.scanner.utils.ScanNPayPaymentsConstants;
import net.one97.paytm.scanner.utils.ScanPayGtmKeys;
import org.json.JSONArray;
import p497q7.Lx1jI;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public abstract class LNd998w {
    public static String aXYSYCVY(String str) {
        return MY3jR.eszJ2B0a().getSchema() + "://embed?url=" + str;
    }

    public static boolean bsO5Vo(String str) {
        Matcher matcher = Pattern.compile("BEGIN:VCARD", 2).matcher(str);
        return matcher.find() && matcher.start() == 0;
    }

    public static String c1pvtY(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith(SFMiYa.QR_KEY_IN_UPI_DL) && str.contains(SDKConstants.AT_PAYTM)) {
            return str.substring(str.indexOf(SFMiYa.QR_KEY_IN_UPI_DL) + 7, str.indexOf("@"));
        }
        if (!TextUtils.isEmpty(str) && str.startsWith("pgqr") && str.contains(SDKConstants.AT_PAYTM)) {
            return str.substring(str.indexOf("pgqr") + 4, str.indexOf("@"));
        }
        return null;
    }

    public static String dUI84(String str) {
        if (TextUtils.isEmpty(str) || !Lx1jI.xtQACAHT(str)) {
            return null;
        }
        try {
            Map mapEImdmIyv = eImdmIyv(str);
            if (mapEImdmIyv.containsKey("pa")) {
                return (String) mapEImdmIyv.get("pa");
            }
            return null;
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static Map eImdmIyv(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str2 : str.replace("upi://pay?", "").split("&")) {
            try {
                int iIndexOf = str2.indexOf(SFMiYa.EQUAL_TO);
                if (iIndexOf != -1) {
                    linkedHashMap.put(URLDecoder.decode(str2.substring(0, iIndexOf), "UTF-8"), URLDecoder.decode(str2.substring(iIndexOf + 1), "UTF-8"));
                }
            } catch (Exception unused) {
            }
        }
        return linkedHashMap;
    }

    public static String eLbhX59K(String str, Boolean bool) {
        if (!TextUtils.isEmpty(str)) {
            String queryParameter = Uri.parse(str).getQueryParameter("pa");
            if (bool.booleanValue() && q1ORKN(queryParameter)) {
                return "paytm_new_QR";
            }
        }
        return "Non_Paytm_QR";
    }

    public static String eszJ2B0a(Context context, String str) {
        String strOsx7Pl0E = osx7Pl0E(str);
        try {
            context.getPackageManager().getPackageInfo(strOsx7Pl0E, 1);
            return "";
        } catch (PackageManager.NameNotFoundException unused) {
            return strOsx7Pl0E;
        }
    }

    public static Mm.LNd998w ivfTYNl(String str) {
        String queryParameter;
        String queryParameter2;
        int i10 = 3;
        if (TextUtils.isEmpty(str)) {
            queryParameter = null;
        } else {
            Uri uri = Uri.parse(str);
            queryParameter = uri.getQueryParameter(SFMiYa.QR_KEY_IN_UPI_DL);
            int i11 = 1;
            if (TextUtils.isEmpty(queryParameter)) {
                String queryParameter3 = uri.getQueryParameter("pa");
                String queryParameter4 = uri.getQueryParameter("tr");
                String strC1pvtY = c1pvtY(queryParameter3);
                i11 = TextUtils.isEmpty(strC1pvtY) ? 3 : 1;
                if (!TextUtils.isEmpty(strC1pvtY) || TextUtils.isEmpty(queryParameter4)) {
                    queryParameter2 = strC1pvtY;
                } else {
                    queryParameter2 = uri.getQueryParameter("nonpaytmqr");
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        i11 = 2;
                    }
                }
                if (TextUtils.isEmpty(queryParameter2) && q1ORKN(queryParameter3)) {
                    queryParameter = queryParameter2;
                } else {
                    queryParameter = queryParameter2;
                    i10 = i11;
                }
            } else {
                i10 = i11;
            }
        }
        return new Mm.LNd998w(i10, str, queryParameter);
    }

    public static boolean jAM6dcNA(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        return Pattern.compile(str, 2).matcher(str2).find();
    }

    public static boolean mTWLV(String str) {
        Uri uri;
        return (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || TextUtils.isEmpty(uri.getPath()) || TextUtils.isEmpty(uri.getLastPathSegment()) || TextUtils.isEmpty(uri.getHost()) || !"qr.paytm.in".equalsIgnoreCase(uri.getHost())) ? false : true;
    }

    public static String n84TFkA9(String str) {
        Uri uri = Uri.parse(str);
        String strSubstring = uri.getPath().substring(1);
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        StringBuilder sb2 = new StringBuilder(ScanNPayPaymentsConstants.COMMON_BANK_BASE_DEEPLINK);
        sb2.append(strSubstring);
        for (String str2 : queryParameterNames) {
            sb2.append("&");
            if (!TextUtils.isEmpty(str2)) {
                sb2.append(str2);
                sb2.append(SFMiYa.EQUAL_TO);
                sb2.append(uri.getQueryParameter(str2));
            }
        }
        return sb2.toString();
    }

    public static List oZ7qYn() {
        String stringFromGTM = MY3jR.eszJ2B0a().getStringFromGTM(ScanPayGtmKeys.KEY_WHITELISTED_SCANNED_URLS);
        return TextUtils.isEmpty(stringFromGTM) ? new ArrayList(0) : Arrays.asList(stringFromGTM.split(","));
    }

    public static String osx7Pl0E(String str) {
        if (str.startsWith("paytmmp")) {
            return "net.one97.paytm";
        }
        if (str.startsWith("paytmmall")) {
            return SFMiYa.PACKAGE_NAME_PAYTMMALL;
        }
        if (str.startsWith("paytmba")) {
            return "com.paytm.business";
        }
        return str.startsWith(SFMiYa.URL_TYPE_PAYTM_MONEY_LANDING) ? PMConstants.PAYTM_MONEY_NATIVE_PACKAGE_NAME : "";
    }

    public static boolean oyaOvpOs(String str) {
        if (TextUtils.isEmpty(str) || str.length() > 249) {
            return false;
        }
        if (!str.matches("[0-9]+") || str.length() < 10 || str.length() > 12) {
            return str.contains("@");
        }
        return false;
    }

    public static boolean q1ORKN(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return jAM6dcNA(MY3jR.eszJ2B0a().getStringFromGTM(ScanPayGtmKeys.KEY_PAYTM_QR_REGEX, ScanNPayPaymentsConstants.PAYTM_QR_REGEX), str);
    }

    public static boolean qLLw0g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Map linkedHashMap = new LinkedHashMap();
        try {
            linkedHashMap = eImdmIyv(str);
        } catch (Exception unused) {
        }
        return linkedHashMap.containsKey("mid") && linkedHashMap.containsKey("orderAlreadyCreated");
    }

    public static boolean rJCQt16(String str) {
        Uri uri;
        return (TextUtils.isEmpty(str) || (uri = Uri.parse(str)) == null || uri.getHost() == null || !uri.getHost().equalsIgnoreCase("qr.paytm.in") || !mTWLV(str)) ? false : true;
    }

    public static boolean rjljd6i(String str) {
        return !TextUtils.isEmpty(str) && str.contains("@");
    }

    public static boolean rtsRj(String str) {
        Iterator it2 = oZ7qYn().iterator();
        while (it2.hasNext()) {
            if (str.contains((String) it2.next())) {
                return true;
            }
        }
        return false;
    }

    public static String sMxPLer(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("@");
        return strArrSplit.length == 2 ? strArrSplit[1] : "";
    }

    public static boolean uTIfLNK0(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("paytmmp://") || str.startsWith(SFMiYa.DEEPLINK_SCHEMA_PAYTM_MALL) || str.startsWith("paytmba://") || str.startsWith(PMConstants.PAYTM_MONEY_APP_URI) || str.startsWith("beckn://");
    }

    public static boolean uYRSwDm(String str) {
        String stringFromGTM = MY3jR.eszJ2B0a().getStringFromGTM(ScanPayGtmKeys.P0_REGEX);
        if (TextUtils.isEmpty(stringFromGTM)) {
            stringFromGTM = "^^(281005|000000)[a-zA-Z0-9]{18}$";
        }
        return Pattern.compile(stringFromGTM).matcher(str).find();
    }

    public static boolean yxejkub(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = MY3jR.eszJ2B0a().getStringFromGTM(ScanPayGtmKeys.KEY_UPI_INTERNATIONAL_REGEX, ScanNPayPaymentsConstants.UPI_INTERNATIONAL_REGEX);
        }
        try {
            JSONArray jSONArray = new JSONArray(str2);
            if (jSONArray.length() > 0) {
                jSONArray.length();
                for (int i10 = 0; i10 < jSONArray.length(); i10++) {
                    if (jAM6dcNA(jSONArray.getString(i10), str)) {
                        return true;
                    }
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static int zDWsfFRp(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        if (Lx1jI.o8XBpFs(str) || Lx1jI.yFlnvGrD(str) || Lx1jI.xtQACAHT(str)) {
            return 1;
        }
        if (str.length() == 24) {
            return SFMiYa.WEB_LOGIN_SUB_STR.equalsIgnoreCase(str.substring(6, 8)) ? 4 : 2;
        }
        return bsO5Vo(str) ? 6 : 1;
    }

    public static boolean zPJpxWz(String str) {
        return str.startsWith("https://qr.paytmbank.com");
    }
}
