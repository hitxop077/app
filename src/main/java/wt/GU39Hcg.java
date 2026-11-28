package wt;

/* JADX INFO: loaded from: classes5.dex */
public abstract class GU39Hcg {
    public static boolean aXYSYCVY(String str) {
        return eszJ2B0a(str, 0, str.length(), 10, 2, false, 0, 32);
    }

    public static boolean dUI84(String str) {
        int iIndexOf = str.indexOf("/");
        if (iIndexOf < 1) {
            return false;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        return osx7Pl0E(strSubstring) && (osx7Pl0E(strSubstring2) || aXYSYCVY(strSubstring2));
    }

    public static boolean eLbhX59K(String str, int i10, int i11) {
        return eszJ2B0a(str, i10, i11, 10, 3, true, 0, 255);
    }

    public static boolean eszJ2B0a(String str, int i10, int i11, int i12, int i13, boolean z10, int i14, int i15) {
        int i16 = i11 - i10;
        if ((i16 > i13) || (i16 < 1)) {
            return false;
        }
        if (((i16 > 1) && (!z10)) && Character.digit(str.charAt(i10), i12) <= 0) {
            return false;
        }
        int i17 = 0;
        while (i10 < i11) {
            int i18 = i10 + 1;
            int iDigit = Character.digit(str.charAt(i10), i12);
            if (iDigit < 0) {
                return false;
            }
            i17 = (i17 * i12) + iDigit;
            i10 = i18;
        }
        return (i17 >= i14) & (i17 <= i15);
    }

    public static boolean ivfTYNl(String str, int i10, int i11) {
        return eszJ2B0a(str, i10, i11, 16, 4, true, 0, 65535);
    }

    public static boolean oZ7qYn(String str) {
        int iIndexOf;
        if (str.length() == 0) {
            return false;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt != ':' && Character.digit(cCharAt, 16) < 0) {
            return false;
        }
        String str2 = str + p497q7.SFMiYa.COLON;
        int i10 = 0;
        int i11 = 0;
        boolean z10 = false;
        while (i10 < str2.length() && (iIndexOf = str2.indexOf(58, i10)) >= i10) {
            if (i11 == 8) {
                return false;
            }
            if (i10 != iIndexOf) {
                String strSubstring = str2.substring(i10, iIndexOf);
                if (iIndexOf == str2.length() - 1 && strSubstring.indexOf(46) > 0) {
                    i11++;
                    if (i11 == 8 || !osx7Pl0E(strSubstring)) {
                        return false;
                    }
                } else if (!ivfTYNl(str2, i10, iIndexOf)) {
                    return false;
                }
            } else {
                if (iIndexOf != 1 && iIndexOf != str2.length() - 1 && z10) {
                    return false;
                }
                z10 = true;
            }
            i10 = iIndexOf + 1;
            i11++;
        }
        return i11 == 8 || z10;
    }

    public static boolean osx7Pl0E(String str) {
        int length = str.length();
        if (length < 7 || length > 15) {
            return false;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < 3; i11++) {
            int iIndexOf = str.indexOf(46, i10);
            if (!eLbhX59K(str, i10, iIndexOf)) {
                return false;
            }
            i10 = iIndexOf + 1;
        }
        return eLbhX59K(str, i10, length);
    }

    public static boolean rjljd6i(String str) {
        int iIndexOf = str.indexOf("/");
        if (iIndexOf < 1) {
            return false;
        }
        String strSubstring = str.substring(0, iIndexOf);
        String strSubstring2 = str.substring(iIndexOf + 1);
        return oZ7qYn(strSubstring) && (oZ7qYn(strSubstring2) || zDWsfFRp(strSubstring2));
    }

    public static boolean zDWsfFRp(String str) {
        return eszJ2B0a(str, 0, str.length(), 10, 3, false, 1, 128);
    }
}
