package p065c1;

import com.google.zxing.MY3jR;
import com.google.zxing.VI3TfJlk;
import java.util.regex.Pattern;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AfGFIA extends JmXmcSi {
    public static final Pattern ivfTYNl = Pattern.compile("[IOQ]");
    public static final Pattern osx7Pl0E = Pattern.compile("[A-Z0-9]{17}");

    public static int jAM6dcNA(char c10) {
        if (c10 >= 'E' && c10 <= 'H') {
            return c10 + 1915;
        }
        if (c10 >= 'J' && c10 <= 'N') {
            return c10 + 1914;
        }
        if (c10 == 'P') {
            return SFMiYa.REQUEST_CODE_AUTHENTICATE_SAVED_SELECTED_POSTPAID;
        }
        if (c10 >= 'R' && c10 <= 'T') {
            return c10 + 1912;
        }
        if (c10 >= 'V' && c10 <= 'Y') {
            return c10 + 1911;
        }
        if (c10 >= '1' && c10 <= '9') {
            return c10 + 1952;
        }
        if (c10 < 'A' || c10 > 'D') {
            throw new IllegalArgumentException();
        }
        return c10 + 1945;
    }

    public static boolean mTWLV(CharSequence charSequence) {
        int i10 = 0;
        int iN84TFkA9 = 0;
        while (i10 < charSequence.length()) {
            int i11 = i10 + 1;
            iN84TFkA9 += n84TFkA9(i11) * oyaOvpOs(charSequence.charAt(i10));
            i10 = i11;
        }
        return charSequence.charAt(8) == yxejkub(iN84TFkA9 % 11);
    }

    public static int n84TFkA9(int i10) {
        if (i10 > 0 && i10 <= 7) {
            return 9 - i10;
        }
        if (i10 == 8) {
            return 10;
        }
        if (i10 == 9) {
            return 0;
        }
        if (i10 < 10 || i10 > 17) {
            throw new IllegalArgumentException();
        }
        return 19 - i10;
    }

    public static int oyaOvpOs(char c10) {
        if (c10 >= 'A' && c10 <= 'I') {
            return c10 - '@';
        }
        if (c10 >= 'J' && c10 <= 'R') {
            return c10 - 'I';
        }
        if (c10 >= 'S' && c10 <= 'Z') {
            return c10 - 'Q';
        }
        if (c10 < '0' || c10 > '9') {
            throw new IllegalArgumentException();
        }
        return c10 - '0';
    }

    public static String rJCQt16(CharSequence charSequence) {
        char cCharAt = charSequence.charAt(0);
        char cCharAt2 = charSequence.charAt(1);
        if (cCharAt == '9') {
            if (cCharAt2 >= 'A' && cCharAt2 <= 'E') {
                return "BR";
            }
            if (cCharAt2 < '3' || cCharAt2 > '9') {
                return null;
            }
            return "BR";
        }
        if (cCharAt == 'S') {
            if (cCharAt2 >= 'A' && cCharAt2 <= 'M') {
                return "UK";
            }
            if (cCharAt2 < 'N' || cCharAt2 > 'T') {
                return null;
            }
            return "DE";
        }
        if (cCharAt == 'Z') {
            if (cCharAt2 < 'A' || cCharAt2 > 'R') {
                return null;
            }
            return "IT";
        }
        switch (cCharAt) {
            case '1':
            case '4':
            case '5':
                return "US";
            case '2':
                return "CA";
            case '3':
                if (cCharAt2 < 'A' || cCharAt2 > 'W') {
                    return null;
                }
                return "MX";
            default:
                switch (cCharAt) {
                    case 'J':
                        if (cCharAt2 < 'A' || cCharAt2 > 'T') {
                            return null;
                        }
                        return "JP";
                    case 'K':
                        if (cCharAt2 < 'L' || cCharAt2 > 'R') {
                            return null;
                        }
                        return "KO";
                    case 'L':
                        return "CN";
                    case 'M':
                        if (cCharAt2 < 'A' || cCharAt2 > 'E') {
                            return null;
                        }
                        return "IN";
                    default:
                        switch (cCharAt) {
                            case 'V':
                                if (cCharAt2 >= 'F' && cCharAt2 <= 'R') {
                                    return "FR";
                                }
                                if (cCharAt2 < 'S' || cCharAt2 > 'W') {
                                    return null;
                                }
                                return "ES";
                            case 'W':
                                return "DE";
                            case 'X':
                                if (cCharAt2 == '0') {
                                    return "RU";
                                }
                                if (cCharAt2 < '3' || cCharAt2 > '9') {
                                    return null;
                                }
                                return "RU";
                            default:
                                return null;
                        }
                }
        }
    }

    public static char yxejkub(int i10) {
        if (i10 < 10) {
            return (char) (i10 + 48);
        }
        if (i10 == 10) {
            return 'X';
        }
        throw new IllegalArgumentException();
    }

    @Override // p065c1.JmXmcSi
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public Qq2TyU2J rjljd6i(VI3TfJlk vI3TfJlk) {
        if (vI3TfJlk.aXYSYCVY() != MY3jR.CODE_39) {
            return null;
        }
        String strTrim = ivfTYNl.matcher(vI3TfJlk.osx7Pl0E()).replaceAll("").trim();
        if (!osx7Pl0E.matcher(strTrim).matches()) {
            return null;
        }
        try {
            if (!mTWLV(strTrim)) {
                return null;
            }
            String strSubstring = strTrim.substring(0, 3);
            return new Qq2TyU2J(strTrim, strSubstring, strTrim.substring(3, 9), strTrim.substring(9, 17), rJCQt16(strSubstring), strTrim.substring(3, 8), jAM6dcNA(strTrim.charAt(9)), strTrim.charAt(10), strTrim.substring(11));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
