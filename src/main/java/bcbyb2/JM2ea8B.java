package bcbyb2;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.chromium.support_lib_boundary.WebViewProviderFactoryBoundaryInterface;
import q202qs6s.PH.pJAFbdR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JM2ea8B {
    public static final String[] aXYSYCVY = {"GoogleConsent", "gdprApplies", "EnableAdvertiserConsentMode", "PolicyVersion", "PurposeConsents", "CmpSdkID"};
    public final Map eszJ2B0a;

    public JM2ea8B(Map map) {
        HashMap map2 = new HashMap();
        this.eszJ2B0a = map2;
        map2.putAll(map);
    }

    public static JM2ea8B eLbhX59K(SharedPreferences sharedPreferences) {
        HashMap map = new HashMap();
        String strOsx7Pl0E = osx7Pl0E(sharedPreferences, "IABTCF_VendorConsents");
        if (!WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR.equals(strOsx7Pl0E) && strOsx7Pl0E.length() > 754) {
            map.put("GoogleConsent", String.valueOf(strOsx7Pl0E.charAt(754)));
        }
        int iEszJ2B0a = eszJ2B0a(sharedPreferences, "IABTCF_gdprApplies");
        if (iEszJ2B0a != -1) {
            map.put("gdprApplies", String.valueOf(iEszJ2B0a));
        }
        int iEszJ2B0a2 = eszJ2B0a(sharedPreferences, "IABTCF_EnableAdvertiserConsentMode");
        if (iEszJ2B0a2 != -1) {
            map.put("EnableAdvertiserConsentMode", String.valueOf(iEszJ2B0a2));
        }
        int iEszJ2B0a3 = eszJ2B0a(sharedPreferences, "IABTCF_PolicyVersion");
        if (iEszJ2B0a3 != -1) {
            map.put("PolicyVersion", String.valueOf(iEszJ2B0a3));
        }
        String strOsx7Pl0E2 = osx7Pl0E(sharedPreferences, "IABTCF_PurposeConsents");
        if (!WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR.equals(strOsx7Pl0E2)) {
            map.put("PurposeConsents", strOsx7Pl0E2);
        }
        int iEszJ2B0a4 = eszJ2B0a(sharedPreferences, "IABTCF_CmpSdkID");
        if (iEszJ2B0a4 != -1) {
            map.put("CmpSdkID", String.valueOf(iEszJ2B0a4));
        }
        return new JM2ea8B(map);
    }

    public static int eszJ2B0a(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getInt(str, -1);
        } catch (ClassCastException unused) {
            return -1;
        }
    }

    public static String osx7Pl0E(SharedPreferences sharedPreferences, String str) {
        try {
            return sharedPreferences.getString(str, WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR);
        } catch (ClassCastException unused) {
            return WebViewProviderFactoryBoundaryInterface.MULTI_COOKIE_VALUE_SEPARATOR;
        }
    }

    public static String zDWsfFRp(String str, boolean z10) {
        if (!z10 || str.length() <= 4) {
            return str;
        }
        char[] charArray = str.toCharArray();
        int i10 = 1;
        while (i10 < 64) {
            if (charArray[4] == "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i10)) {
                charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(1 | i10);
                return String.valueOf(charArray);
            }
            i10++;
        }
        i10 = 0;
        charArray[4] = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(1 | i10);
        return String.valueOf(charArray);
    }

    public final Bundle aXYSYCVY() {
        if (!"1".equals(this.eszJ2B0a.get("GoogleConsent")) || !"1".equals(this.eszJ2B0a.get("gdprApplies")) || !"1".equals(this.eszJ2B0a.get("EnableAdvertiserConsentMode"))) {
            return Bundle.EMPTY;
        }
        int iRjljd6i = rjljd6i();
        if (iRjljd6i < 0) {
            return Bundle.EMPTY;
        }
        String str = (String) this.eszJ2B0a.get("PurposeConsents");
        if (TextUtils.isEmpty(str)) {
            return Bundle.EMPTY;
        }
        Bundle bundle = new Bundle();
        String str2 = "denied";
        if (str.length() > 0) {
            bundle.putString(MoZI6DVe.MY3jR.AD_STORAGE.zze, str.charAt(0) == '1' ? "granted" : "denied");
        }
        if (str.length() > 3) {
            bundle.putString(MoZI6DVe.MY3jR.AD_PERSONALIZATION.zze, (str.charAt(2) == '1' && str.charAt(3) == '1') ? "granted" : "denied");
        }
        if (str.length() > 6 && iRjljd6i >= 4) {
            String str3 = MoZI6DVe.MY3jR.AD_USER_DATA.zze;
            if (str.charAt(0) == '1' && str.charAt(6) == '1') {
                str2 = "granted";
            }
            bundle.putString(str3, str2);
        }
        return bundle;
    }

    public final String dUI84() {
        StringBuilder sb2 = new StringBuilder();
        for (String str : aXYSYCVY) {
            if (this.eszJ2B0a.containsKey(str)) {
                if (sb2.length() > 0) {
                    sb2.append(";");
                }
                sb2.append(str);
                sb2.append(p497q7.SFMiYa.EQUAL_TO);
                sb2.append((String) this.eszJ2B0a.get(str));
            }
        }
        return sb2.toString();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof JM2ea8B) {
            return dUI84().equalsIgnoreCase(((JM2ea8B) obj).dUI84());
        }
        return false;
    }

    public final int hashCode() {
        return dUI84().hashCode();
    }

    public final String ivfTYNl() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("1");
        int iOZ7qYn = oZ7qYn();
        if (iOZ7qYn < 0 || iOZ7qYn > 4095) {
            sb2.append("00");
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt((iOZ7qYn >> 6) & 63));
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iOZ7qYn & 63));
        }
        int iRjljd6i = rjljd6i();
        if (iRjljd6i < 0 || iRjljd6i > 63) {
            sb2.append("0");
        } else {
            sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(iRjljd6i));
        }
        f5zilcb.VVpVRy.eszJ2B0a(true);
        int i10 = "1".equals(this.eszJ2B0a.get("gdprApplies")) ? 2 : 0;
        int i11 = i10 | 4;
        if ("1".equals(this.eszJ2B0a.get("EnableAdvertiserConsentMode"))) {
            i11 = i10 | 12;
        }
        sb2.append("0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ-_".charAt(i11));
        return sb2.toString();
    }

    public final int rjljd6i() {
        try {
            String str = (String) this.eszJ2B0a.get("PolicyVersion");
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public final String toString() {
        return dUI84();
    }

    public final int oZ7qYn() {
        try {
            String str = (String) this.eszJ2B0a.get(pJAFbdR.UqtrhsyvuS);
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
