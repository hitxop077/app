package Ut;

import java.io.UnsupportedEncodingException;
import ku.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {
    public static void aXYSYCVY(String str, boolean z10, boolean z11) {
        try {
            int length = str.getBytes("UTF-8").length;
            if (length < 1 || length > 65535) {
                throw new IllegalArgumentException(String.format("Invalid topic length, should be in range[%d, %d]!", 1, 65535));
            }
            if (!z10) {
                if (!z11 && str.startsWith("$share/")) {
                    throw new IllegalArgumentException("Shared Subscriptions are not allowed.");
                }
                if (AAnYcst.eszJ2B0a(str, "#+")) {
                    throw new IllegalArgumentException("The topic name MUST NOT contain any wildcard characters (#+)");
                }
                return;
            }
            if (AAnYcst.zDWsfFRp(str, new String[]{"#", XbU7b.ANY_NON_NULL_MARKER})) {
                return;
            }
            if (AAnYcst.eLbhX59K(str, "#") <= 1 && (!str.contains("#") || str.endsWith("/#"))) {
                eLbhX59K(str);
            } else {
                throw new IllegalArgumentException("Invalid usage of multi-level wildcard in topic string: " + str);
            }
        } catch (UnsupportedEncodingException e10) {
            throw new IllegalStateException(e10.getMessage());
        }
    }

    public static void eLbhX59K(String str) {
        char cCharAt = XbU7b.ANY_NON_NULL_MARKER.charAt(0);
        char cCharAt2 = "/".charAt(0);
        char[] charArray = str.toCharArray();
        int length = charArray.length;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 - 1;
            char c10 = i11 >= 0 ? charArray[i11] : (char) 0;
            int i12 = i10 + 1;
            char c11 = i12 < length ? charArray[i12] : (char) 0;
            if (charArray[i10] == cCharAt && ((c10 != cCharAt2 && c10 != 0) || (c11 != cCharAt2 && c11 != 0))) {
                throw new IllegalArgumentException(String.format("Invalid usage of single-level wildcard in topic string '%s'!", str));
            }
            i10 = i12;
        }
    }

    public static boolean eszJ2B0a(String str, String str2) {
        int length = str2.length();
        int length2 = str.length();
        aXYSYCVY(str, true, true);
        aXYSYCVY(str2, false, true);
        if (str.equals(str2)) {
            return true;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < length2 && i11 < length) {
            if (str.charAt(i10) != '#') {
                if ((str2.charAt(i11) == '/' && str.charAt(i10) != '/') || (str.charAt(i10) != '+' && str.charAt(i10) != '#' && str.charAt(i10) != str2.charAt(i11))) {
                    break;
                }
                if (str.charAt(i10) == '+') {
                    int i12 = i11 + 1;
                    while (i12 < length && str2.charAt(i12) != '/') {
                        i12 = i11 + 2;
                        i11++;
                    }
                } else if (str.charAt(i10) == '#') {
                    i11 = length - 1;
                }
                i10++;
                i11++;
            } else {
                i11 = length;
                i10 = length2;
                break;
            }
        }
        if (i11 == length && i10 == length2) {
            return true;
        }
        if (str.length() - i10 > 0 && i11 == length) {
            if (str2.charAt(i11 - 1) == '/' && str.charAt(i10) == '#') {
                return true;
            }
            if (str.length() - i10 > 1 && str.substring(i10, i10 + 2).equals("/#") && str.length() - str2.length() == 2 && str.substring(str.length() - 2, str.length()).equals("/#")) {
                return true;
            }
        }
        return false;
    }
}
