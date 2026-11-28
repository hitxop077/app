package p164fa;

import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class RFQ3AA8 {
    public static final char[] eszJ2B0a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    public static String aXYSYCVY(byte[] bArr) {
        char[] cArr = new char[bArr.length * 2];
        int i10 = 0;
        for (byte b10 : bArr) {
            int i11 = i10 + 1;
            char[] cArr2 = eszJ2B0a;
            cArr[i10] = cArr2[(b10 >>> 4) & 15];
            i10 += 2;
            cArr[i11] = cArr2[b10 & 15];
        }
        return new String(cArr);
    }

    public static byte[] eLbhX59K(String str) {
        int length = str.length();
        byte[] bArr = new byte[(length + 1) / 2];
        int i10 = 1;
        int i11 = 0;
        if (length % 2 == 1) {
            bArr[0] = (byte) eszJ2B0a(str.charAt(0));
            i11 = 1;
        } else {
            i10 = 0;
        }
        while (i10 < length) {
            int i12 = i10 + 1;
            int iEszJ2B0a = eszJ2B0a(str.charAt(i10)) << 4;
            i10 += 2;
            bArr[i11] = (byte) (eszJ2B0a(str.charAt(i12)) | iEszJ2B0a);
            i11++;
        }
        return bArr;
    }

    public static int eszJ2B0a(char c10) {
        if (c10 >= '0' && c10 <= '9') {
            return c10 - '0';
        }
        if (c10 >= 'A' && c10 <= 'F') {
            return c10 - '7';
        }
        if (c10 < 'a' || c10 > 'f') {
            throw new IllegalArgumentException("invalid hex digit");
        }
        return c10 - 'W';
    }

    public static String zDWsfFRp(byte[] bArr) {
        StringBuffer stringBuffer = new StringBuffer(bArr.length * 2);
        for (int i10 = 0; i10 < bArr.length; i10++) {
            if ((bArr[i10] & UByte.MAX_VALUE) < 16) {
                stringBuffer.append("0");
            }
            stringBuffer.append(Long.toString(bArr[i10] & UByte.MAX_VALUE, 16));
        }
        return stringBuffer.toString();
    }
}
