package p269io.netty.util.internal;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class H8UuVVi {
    public static final byte[] zDWsfFRp;
    public static final String eszJ2B0a = LksRT6.eLbhX59K("line.separator", "\n");
    public static final String[] aXYSYCVY = new String[256];
    public static final String[] eLbhX59K = new String[256];

    static {
        String str;
        int i10 = 0;
        while (true) {
            String[] strArr = aXYSYCVY;
            if (i10 >= strArr.length) {
                byte[] bArr = new byte[65536];
                zDWsfFRp = bArr;
                Arrays.fill(bArr, (byte) -1);
                bArr[48] = 0;
                bArr[49] = 1;
                bArr[50] = 2;
                bArr[51] = 3;
                bArr[52] = 4;
                bArr[53] = 5;
                bArr[54] = 6;
                bArr[55] = 7;
                bArr[56] = 8;
                bArr[57] = 9;
                bArr[65] = 10;
                bArr[66] = 11;
                bArr[67] = 12;
                bArr[68] = 13;
                bArr[69] = 14;
                bArr[70] = 15;
                bArr[97] = 10;
                bArr[98] = 11;
                bArr[99] = 12;
                bArr[100] = 13;
                bArr[101] = 14;
                bArr[102] = 15;
                return;
            }
            String hexString = Integer.toHexString(i10);
            if (i10 > 15) {
                str = hexString;
            } else {
                str = '0' + hexString;
            }
            strArr[i10] = str;
            eLbhX59K[i10] = hexString;
            i10++;
        }
    }

    public static byte aXYSYCVY(CharSequence charSequence, int i10) {
        int iELbhX59K = eLbhX59K(charSequence.charAt(i10));
        int iELbhX59K2 = eLbhX59K(charSequence.charAt(i10 + 1));
        if (iELbhX59K == -1 || iELbhX59K2 == -1) {
            throw new IllegalArgumentException(String.format("invalid hex byte '%s' at index %d of '%s'", charSequence.subSequence(i10, i10 + 2), Integer.valueOf(i10), charSequence));
        }
        return (byte) ((iELbhX59K << 4) + iELbhX59K2);
    }

    public static boolean dUI84(String str) {
        return str == null || str.isEmpty();
    }

    public static int eLbhX59K(char c10) {
        return zDWsfFRp[c10];
    }

    public static String eszJ2B0a(int i10) {
        return aXYSYCVY[i10 & 255];
    }

    public static int ivfTYNl(CharSequence charSequence, int i10) {
        while (i10 < charSequence.length()) {
            if (!Character.isWhitespace(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static String oZ7qYn(Class cls) {
        String name = ((Class) VVpVRy.eLbhX59K(cls, "clazz")).getName();
        int iLastIndexOf = name.lastIndexOf(46);
        return iLastIndexOf > -1 ? name.substring(iLastIndexOf + 1) : name;
    }

    public static int osx7Pl0E(CharSequence charSequence, int i10) {
        while (i10 < charSequence.length()) {
            if (Character.isWhitespace(charSequence.charAt(i10))) {
                return i10;
            }
            i10++;
        }
        return -1;
    }

    public static String rjljd6i(Object obj) {
        return obj == null ? "null_object" : oZ7qYn(obj.getClass());
    }

    public static boolean zDWsfFRp(CharSequence charSequence, char c10) {
        int length = charSequence.length();
        return length > 0 && charSequence.charAt(length - 1) == c10;
    }
}
