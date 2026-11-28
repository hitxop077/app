package S0;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.regex.Pattern;
import net.one97.paytm.nativesdk.Constants.SDKConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class W7Cnq5 {
    public static final Pattern eszJ2B0a = Pattern.compile(",");

    public static Map aXYSYCVY(Uri uri) {
        String strSubstring;
        String encodedQuery = uri.getEncodedQuery();
        if (encodedQuery == null || encodedQuery.isEmpty()) {
            return null;
        }
        Map mapELbhX59K = eLbhX59K(encodedQuery);
        EnumMap enumMap = new EnumMap(com.google.zxing.N1vNRFSd.class);
        for (com.google.zxing.N1vNRFSd n1vNRFSd : com.google.zxing.N1vNRFSd.values()) {
            if (n1vNRFSd != com.google.zxing.N1vNRFSd.CHARACTER_SET && n1vNRFSd != com.google.zxing.N1vNRFSd.NEED_RESULT_POINT_CALLBACK && n1vNRFSd != com.google.zxing.N1vNRFSd.POSSIBLE_FORMATS && (strSubstring = (String) mapELbhX59K.get(n1vNRFSd.name())) != null) {
                if (n1vNRFSd.getValueType().equals(Object.class)) {
                    enumMap.put(n1vNRFSd, strSubstring);
                } else if (n1vNRFSd.getValueType().equals(Void.class)) {
                    enumMap.put(n1vNRFSd, Boolean.TRUE);
                } else if (n1vNRFSd.getValueType().equals(String.class)) {
                    enumMap.put(n1vNRFSd, strSubstring);
                } else if (n1vNRFSd.getValueType().equals(Boolean.class)) {
                    if (strSubstring.isEmpty()) {
                        enumMap.put(n1vNRFSd, Boolean.TRUE);
                    } else if ("0".equals(strSubstring) || SDKConstants.FALSE.equalsIgnoreCase(strSubstring) || "no".equalsIgnoreCase(strSubstring)) {
                        enumMap.put(n1vNRFSd, Boolean.FALSE);
                    } else {
                        enumMap.put(n1vNRFSd, Boolean.TRUE);
                    }
                } else if (n1vNRFSd.getValueType().equals(int[].class)) {
                    if (!strSubstring.isEmpty() && strSubstring.charAt(strSubstring.length() - 1) == ',') {
                        strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                    }
                    String[] strArrSplit = eszJ2B0a.split(strSubstring);
                    int[] iArr = new int[strArrSplit.length];
                    for (int i10 = 0; i10 < strArrSplit.length; i10++) {
                        try {
                            iArr[i10] = Integer.parseInt(strArrSplit[i10]);
                        } catch (NumberFormatException unused) {
                            n1vNRFSd.toString();
                            String str = strArrSplit[i10];
                            iArr = null;
                        }
                    }
                    if (iArr != null) {
                        enumMap.put(n1vNRFSd, iArr);
                    }
                } else {
                    n1vNRFSd.toString();
                    Objects.toString(n1vNRFSd.getValueType());
                }
            }
        }
        enumMap.toString();
        return enumMap;
    }

    public static Map eLbhX59K(String str) {
        String strDecode;
        HashMap map = new HashMap();
        int i10 = 0;
        while (i10 < str.length()) {
            if (str.charAt(i10) == '&') {
                i10++;
            } else {
                int iIndexOf = str.indexOf(38, i10);
                int iIndexOf2 = str.indexOf(61, i10);
                String strDecode2 = "";
                if (iIndexOf < 0) {
                    if (iIndexOf2 < 0) {
                        strDecode = Uri.decode(str.substring(i10).replace('+', ' '));
                    } else {
                        String strDecode3 = Uri.decode(str.substring(i10, iIndexOf2).replace('+', ' '));
                        strDecode2 = Uri.decode(str.substring(iIndexOf2 + 1).replace('+', ' '));
                        strDecode = strDecode3;
                    }
                    if (map.containsKey(strDecode)) {
                        break;
                    }
                    map.put(strDecode, strDecode2);
                    return map;
                }
                if (iIndexOf2 < 0 || iIndexOf2 > iIndexOf) {
                    String strDecode4 = Uri.decode(str.substring(i10, iIndexOf).replace('+', ' '));
                    if (!map.containsKey(strDecode4)) {
                        map.put(strDecode4, "");
                    }
                } else {
                    String strDecode5 = Uri.decode(str.substring(i10, iIndexOf2).replace('+', ' '));
                    String strDecode6 = Uri.decode(str.substring(iIndexOf2 + 1, iIndexOf).replace('+', ' '));
                    if (!map.containsKey(strDecode5)) {
                        map.put(strDecode5, strDecode6);
                    }
                }
                i10 = iIndexOf + 1;
            }
        }
        return map;
    }

    public static Map eszJ2B0a(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null || extras.isEmpty()) {
            return null;
        }
        EnumMap enumMap = new EnumMap(com.google.zxing.N1vNRFSd.class);
        for (com.google.zxing.N1vNRFSd n1vNRFSd : com.google.zxing.N1vNRFSd.values()) {
            if (n1vNRFSd != com.google.zxing.N1vNRFSd.CHARACTER_SET && n1vNRFSd != com.google.zxing.N1vNRFSd.NEED_RESULT_POINT_CALLBACK && n1vNRFSd != com.google.zxing.N1vNRFSd.POSSIBLE_FORMATS) {
                String strName = n1vNRFSd.name();
                if (extras.containsKey(strName)) {
                    if (n1vNRFSd.getValueType().equals(Void.class)) {
                        enumMap.put(n1vNRFSd, Boolean.TRUE);
                    } else {
                        Object obj = extras.get(strName);
                        if (n1vNRFSd.getValueType().isInstance(obj)) {
                            enumMap.put(n1vNRFSd, obj);
                        } else {
                            n1vNRFSd.toString();
                            Objects.toString(obj);
                        }
                    }
                }
            }
        }
        enumMap.toString();
        return enumMap;
    }
}
