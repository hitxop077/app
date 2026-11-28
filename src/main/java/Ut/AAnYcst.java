package Ut;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AAnYcst {
    public static boolean aXYSYCVY(CharSequence charSequence, char[] cArr) {
        if (osx7Pl0E(charSequence) || dUI84(cArr)) {
            return false;
        }
        int length = charSequence.length();
        int length2 = cArr.length;
        int i10 = length - 1;
        int i11 = length2 - 1;
        for (int i12 = 0; i12 < length; i12++) {
            char cCharAt = charSequence.charAt(i12);
            for (int i13 = 0; i13 < length2; i13++) {
                if (cArr[i13] == cCharAt) {
                    if (!Character.isHighSurrogate(cCharAt) || i13 == i11) {
                        return true;
                    }
                    if (i12 < i10 && cArr[i13 + 1] == charSequence.charAt(i12 + 1)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean dUI84(char[] cArr) {
        return cArr == null || cArr.length == 0;
    }

    public static int eLbhX59K(CharSequence charSequence, CharSequence charSequence2) {
        int length = 0;
        if (osx7Pl0E(charSequence) || osx7Pl0E(charSequence2)) {
            return 0;
        }
        int i10 = 0;
        while (true) {
            int iIvfTYNl = ivfTYNl(charSequence, charSequence2, length);
            if (iIvfTYNl == -1) {
                return i10;
            }
            i10++;
            length = iIvfTYNl + charSequence2.length();
        }
    }

    public static boolean eszJ2B0a(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence2 == null) {
            return false;
        }
        return aXYSYCVY(charSequence, oZ7qYn(charSequence2));
    }

    public static int ivfTYNl(CharSequence charSequence, CharSequence charSequence2, int i10) {
        return charSequence.toString().indexOf(charSequence2.toString(), i10);
    }

    public static char[] oZ7qYn(CharSequence charSequence) {
        if (charSequence instanceof String) {
            return ((String) charSequence).toCharArray();
        }
        int length = charSequence.length();
        char[] cArr = new char[charSequence.length()];
        for (int i10 = 0; i10 < length; i10++) {
            cArr[i10] = charSequence.charAt(i10);
        }
        return cArr;
    }

    public static boolean osx7Pl0E(CharSequence charSequence) {
        return charSequence == null || charSequence.length() == 0;
    }

    public static boolean zDWsfFRp(CharSequence charSequence, CharSequence[] charSequenceArr) {
        boolean z10 = charSequence == null && charSequenceArr == null;
        if (charSequenceArr == null) {
            return z10;
        }
        for (CharSequence charSequence2 : charSequenceArr) {
            z10 = z10 || charSequence2.equals(charSequence);
        }
        return z10;
    }
}
