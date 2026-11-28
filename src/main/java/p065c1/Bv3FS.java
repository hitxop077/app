package p065c1;

import com.google.zxing.MY3jR;
import com.google.zxing.VI3TfJlk;
import java.util.HashMap;
import net.one97.paytm.common.entity.auth.WebLogin;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class Bv3FS extends JmXmcSi {
    public static String mTWLV(int i10, String str) {
        StringBuilder sb2 = new StringBuilder();
        String strSubstring = str.substring(i10);
        for (int i11 = 0; i11 < strSubstring.length(); i11++) {
            char cCharAt = strSubstring.charAt(i11);
            if (cCharAt != '(') {
                sb2.append(cCharAt);
            } else {
                if (yxejkub(i11, strSubstring) != null) {
                    break;
                }
                sb2.append('(');
            }
        }
        return sb2.toString();
    }

    public static String yxejkub(int i10, String str) {
        if (str.charAt(i10) != '(') {
            return null;
        }
        String strSubstring = str.substring(i10 + 1);
        StringBuilder sb2 = new StringBuilder();
        for (int i11 = 0; i11 < strSubstring.length(); i11++) {
            char cCharAt = strSubstring.charAt(i11);
            if (cCharAt == ')') {
                return sb2.toString();
            }
            if (cCharAt < '0' || cCharAt > '9') {
                return null;
            }
            sb2.append(cCharAt);
        }
        return sb2.toString();
    }

    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public Lx1jI rjljd6i(VI3TfJlk vI3TfJlk) {
        Lx1jI lx1jI;
        Lx1jI lx1jI2 = null;
        if (vI3TfJlk.aXYSYCVY() != MY3jR.RSS_EXPANDED) {
            return null;
        }
        String strELbhX59K = JmXmcSi.eLbhX59K(vI3TfJlk);
        HashMap map = new HashMap();
        int length = 0;
        String str = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        String str5 = null;
        String str6 = null;
        String str7 = null;
        String str8 = null;
        String str9 = null;
        String strSubstring = null;
        String strSubstring2 = null;
        String strSubstring3 = null;
        String strSubstring4 = null;
        while (length < strELbhX59K.length()) {
            String strYxejkub = yxejkub(length, strELbhX59K);
            if (strYxejkub == null) {
                return lx1jI2;
            }
            int length2 = length + strYxejkub.length() + 2;
            String strMTWLV = mTWLV(length2, strELbhX59K);
            length = length2 + strMTWLV.length();
            byte b10 = -1;
            switch (strYxejkub.hashCode()) {
                case 1536:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("00")) {
                        b10 = 0;
                    }
                    break;
                case 1537:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals(WebLogin.RESPONSE_CODE_SUCCESS)) {
                        b10 = 1;
                    }
                    break;
                case 1567:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("10")) {
                        b10 = 2;
                    }
                    break;
                case 1568:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("11")) {
                        b10 = 3;
                    }
                    break;
                case 1570:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("13")) {
                        b10 = 4;
                    }
                    break;
                case 1572:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("15")) {
                        b10 = 5;
                    }
                    break;
                case 1574:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("17")) {
                        b10 = 6;
                    }
                    break;
                case 1567966:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3100")) {
                        b10 = 7;
                    }
                    break;
                case 1567967:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3101")) {
                        b10 = 8;
                    }
                    break;
                case 1567968:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3102")) {
                        b10 = 9;
                    }
                    break;
                case 1567969:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3103")) {
                        b10 = 10;
                    }
                    break;
                case 1567970:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3104")) {
                        b10 = 11;
                    }
                    break;
                case 1567971:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3105")) {
                        b10 = 12;
                    }
                    break;
                case 1567972:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3106")) {
                        b10 = 13;
                    }
                    break;
                case 1567973:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3107")) {
                        b10 = 14;
                    }
                    break;
                case 1567974:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3108")) {
                        b10 = 15;
                    }
                    break;
                case 1567975:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3109")) {
                        b10 = 16;
                    }
                    break;
                case 1568927:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3200")) {
                        b10 = 17;
                    }
                    break;
                case 1568928:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3201")) {
                        b10 = 18;
                    }
                    break;
                case 1568929:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3202")) {
                        b10 = 19;
                    }
                    break;
                case 1568930:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3203")) {
                        b10 = 20;
                    }
                    break;
                case 1568931:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3204")) {
                        b10 = 21;
                    }
                    break;
                case 1568932:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3205")) {
                        b10 = 22;
                    }
                    break;
                case 1568933:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3206")) {
                        b10 = 23;
                    }
                    break;
                case 1568934:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3207")) {
                        b10 = 24;
                    }
                    break;
                case 1568935:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3208")) {
                        b10 = 25;
                    }
                    break;
                case 1568936:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3209")) {
                        b10 = 26;
                    }
                    break;
                case 1575716:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3920")) {
                        b10 = 27;
                    }
                    break;
                case 1575717:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3921")) {
                        b10 = 28;
                    }
                    break;
                case 1575718:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3922")) {
                        b10 = 29;
                    }
                    break;
                case 1575719:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3923")) {
                        b10 = 30;
                    }
                    break;
                case 1575747:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3930")) {
                        b10 = 31;
                    }
                    break;
                case 1575748:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3931")) {
                        b10 = 32;
                    }
                    break;
                case 1575749:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3932")) {
                        b10 = 33;
                    }
                    break;
                case 1575750:
                    lx1jI = lx1jI2;
                    if (strYxejkub.equals("3933")) {
                        b10 = 34;
                    }
                    break;
                default:
                    lx1jI = lx1jI2;
                    break;
            }
            switch (b10) {
                case 0:
                    str2 = strMTWLV;
                    continue;
                    lx1jI2 = lx1jI;
                    break;
                case 1:
                    str = strMTWLV;
                    continue;
                    lx1jI2 = lx1jI;
                    break;
                case 2:
                    str3 = strMTWLV;
                    continue;
                    lx1jI2 = lx1jI;
                    break;
                case 3:
                    str4 = strMTWLV;
                    continue;
                    lx1jI2 = lx1jI;
                    break;
                case 4:
                    str5 = strMTWLV;
                    continue;
                    lx1jI2 = lx1jI;
                    break;
                case 5:
                    str6 = strMTWLV;
                    continue;
                    lx1jI2 = lx1jI;
                    break;
                case 6:
                    str7 = strMTWLV;
                    continue;
                    lx1jI2 = lx1jI;
                    break;
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                    strSubstring = strYxejkub.substring(3);
                    str9 = "KG";
                    break;
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                    strSubstring = strYxejkub.substring(3);
                    str9 = "LB";
                    break;
                case 27:
                case 28:
                case 29:
                case 30:
                    strSubstring3 = strYxejkub.substring(3);
                    strSubstring2 = strMTWLV;
                    continue;
                    lx1jI2 = lx1jI;
                    break;
                case 31:
                case 32:
                case 33:
                case 34:
                    if (strMTWLV.length() < 4) {
                        return lx1jI;
                    }
                    strSubstring2 = strMTWLV.substring(3);
                    strSubstring4 = strMTWLV.substring(0, 3);
                    strSubstring3 = strYxejkub.substring(3);
                    continue;
                    lx1jI2 = lx1jI;
                    break;
                default:
                    map.put(strYxejkub, strMTWLV);
                    continue;
                    lx1jI2 = lx1jI;
                    break;
            }
            str8 = strMTWLV;
            lx1jI2 = lx1jI;
        }
        return new Lx1jI(strELbhX59K, str, str2, str3, str4, str5, str6, str7, str8, str9, strSubstring, strSubstring2, strSubstring3, strSubstring4, map);
    }
}
