package com.google.common.base;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class RFQ3AA8 {
    public static int aXYSYCVY(char c10) {
        return (char) ((c10 | ' ') - 97);
    }

    public static boolean eLbhX59K(char c10) {
        return c10 >= 'a' && c10 <= 'z';
    }

    public static boolean eszJ2B0a(CharSequence charSequence, CharSequence charSequence2) {
        int iAXYSYCVY;
        int length = charSequence.length();
        if (charSequence == charSequence2) {
            return true;
        }
        if (length != charSequence2.length()) {
            return false;
        }
        for (int i10 = 0; i10 < length; i10++) {
            char cCharAt = charSequence.charAt(i10);
            char cCharAt2 = charSequence2.charAt(i10);
            if (cCharAt != cCharAt2 && ((iAXYSYCVY = aXYSYCVY(cCharAt)) >= 26 || iAXYSYCVY != aXYSYCVY(cCharAt2))) {
                return false;
            }
        }
        return true;
    }

    public static String ivfTYNl(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (zDWsfFRp(str.charAt(i10))) {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c10 = charArray[i10];
                    if (zDWsfFRp(c10)) {
                        charArray[i10] = (char) (c10 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    public static String osx7Pl0E(String str) {
        int length = str.length();
        int i10 = 0;
        while (i10 < length) {
            if (eLbhX59K(str.charAt(i10))) {
                char[] charArray = str.toCharArray();
                while (i10 < length) {
                    char c10 = charArray[i10];
                    if (eLbhX59K(c10)) {
                        charArray[i10] = (char) (c10 ^ ' ');
                    }
                    i10++;
                }
                return String.valueOf(charArray);
            }
            i10++;
        }
        return str;
    }

    public static boolean zDWsfFRp(char c10) {
        return c10 >= 'A' && c10 <= 'Z';
    }
}
