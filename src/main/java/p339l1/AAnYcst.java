package p339l1;

import java.text.DecimalFormat;
import p095d1.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AAnYcst {
    public static final String[] eszJ2B0a = {"\nABCDEFGHIJKLMNOPQRSTUVWXYZ\ufffa\u001c\u001d\u001e\ufffb ￼\"#$%&'()*+,-./0123456789:\ufff1\ufff2\ufff3\ufff4\ufff8", "`abcdefghijklmnopqrstuvwxyz\ufffa\u001c\u001d\u001e\ufffb{￼}~\u007f;<=>?[\\]^_ ,./:@!|￼\ufff5\ufff6￼\ufff0\ufff2\ufff3\ufff4\ufff7", "ÀÁÂÃÄÅÆÇÈÉÊËÌÍÎÏÐÑÒÓÔÕÖ×ØÙÚ\ufffa\u001c\u001d\u001eÛÜÝÞßª¬±²³µ¹º¼½¾\u0080\u0081\u0082\u0083\u0084\u0085\u0086\u0087\u0088\u0089\ufff7 \ufff9\ufff3\ufff4\ufff8", "àáâãäåæçèéêëìíîïðñòóôõö÷øùú\ufffa\u001c\u001d\u001e\ufffbûüýþÿ¡¨«¯°´·¸»¿\u008a\u008b\u008c\u008d\u008e\u008f\u0090\u0091\u0092\u0093\u0094\ufff7 \ufff2\ufff9\ufff4\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\ufffa￼￼\u001b\ufffb\u001c\u001d\u001e\u001f\u009f ¢£¤¥¦§©\u00ad®¶\u0095\u0096\u0097\u0098\u0099\u009a\u009b\u009c\u009d\u009e\ufff7 \ufff2\ufff3\ufff9\ufff8", "\u0000\u0001\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017\u0018\u0019\u001a\u001b\u001c\u001d\u001e\u001f !\"#$%&'()*+,-./0123456789:;<=>?"};

    public static int aXYSYCVY(int i10, byte[] bArr) {
        int i11 = i10 - 1;
        return ((1 << (5 - (i11 % 6))) & bArr[i11 / 6]) == 0 ? 0 : 1;
    }

    public static int dUI84(byte[] bArr) {
        return zDWsfFRp(bArr, new byte[]{39, 40, 41, 42, 31, 32});
    }

    public static int eLbhX59K(byte[] bArr) {
        return zDWsfFRp(bArr, new byte[]{53, 54, 43, 44, 45, 46, 47, 48, 37, 38});
    }

    public static N1vNRFSd eszJ2B0a(byte[] bArr, int i10) {
        String strOZ7qYn;
        StringBuilder sb2 = new StringBuilder(144);
        if (i10 == 2 || i10 == 3) {
            if (i10 == 2) {
                strOZ7qYn = new DecimalFormat("0000000000".substring(0, dUI84(bArr))).format(osx7Pl0E(bArr));
            } else {
                strOZ7qYn = oZ7qYn(bArr);
            }
            DecimalFormat decimalFormat = new DecimalFormat("000");
            String str = decimalFormat.format(eLbhX59K(bArr));
            String str2 = decimalFormat.format(rjljd6i(bArr));
            sb2.append(ivfTYNl(bArr, 10, 84));
            if (sb2.toString().startsWith("[)>\u001e01\u001d")) {
                sb2.insert(9, strOZ7qYn + (char) 29 + str + (char) 29 + str2 + (char) 29);
            } else {
                sb2.insert(0, strOZ7qYn + (char) 29 + str + (char) 29 + str2 + (char) 29);
            }
        } else if (i10 == 4) {
            sb2.append(ivfTYNl(bArr, 1, 93));
        } else if (i10 == 5) {
            sb2.append(ivfTYNl(bArr, 1, 77));
        }
        return new N1vNRFSd(bArr, sb2.toString(), null, String.valueOf(i10));
    }

    public static String ivfTYNl(byte[] bArr, int i10, int i11) {
        StringBuilder sb2 = new StringBuilder();
        int i12 = i10;
        int i13 = -1;
        int i14 = 0;
        int i15 = 0;
        while (i12 < i10 + i11) {
            char cCharAt = eszJ2B0a[i14].charAt(bArr[i12]);
            switch (cCharAt) {
                case 65520:
                case 65521:
                case 65522:
                case 65523:
                case 65524:
                    i15 = i14;
                    i14 = cCharAt - 65520;
                    i13 = 1;
                    break;
                case 65525:
                    i13 = 2;
                    i15 = i14;
                    i14 = 0;
                    break;
                case 65526:
                    i13 = 3;
                    i15 = i14;
                    i14 = 0;
                    break;
                case 65527:
                    i13 = -1;
                    i14 = 0;
                    break;
                case 65528:
                    i13 = -1;
                    i14 = 1;
                    break;
                case 65529:
                    i13 = -1;
                    break;
                case 65530:
                default:
                    sb2.append(cCharAt);
                    break;
                case 65531:
                    int i16 = (bArr[i12 + 1] << 24) + (bArr[i12 + 2] << 18) + (bArr[i12 + 3] << 12) + (bArr[i12 + 4] << 6);
                    i12 += 5;
                    sb2.append(new DecimalFormat("000000000").format(i16 + bArr[i12]));
                    break;
            }
            int i17 = i13 - 1;
            if (i13 == 0) {
                i14 = i15;
            }
            i12++;
            i13 = i17;
        }
        while (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == 65532) {
            sb2.setLength(sb2.length() - 1);
        }
        return sb2.toString();
    }

    public static String oZ7qYn(byte[] bArr) {
        String[] strArr = eszJ2B0a;
        return String.valueOf(new char[]{strArr[0].charAt(zDWsfFRp(bArr, new byte[]{39, 40, 41, 42, 31, 32})), strArr[0].charAt(zDWsfFRp(bArr, new byte[]{33, 34, 35, 36, 25, 26})), strArr[0].charAt(zDWsfFRp(bArr, new byte[]{27, 28, 29, 30, 19, 20})), strArr[0].charAt(zDWsfFRp(bArr, new byte[]{21, 22, 23, 24, 13, 14})), strArr[0].charAt(zDWsfFRp(bArr, new byte[]{15, 16, 17, 18, 7, 8})), strArr[0].charAt(zDWsfFRp(bArr, new byte[]{9, 10, 11, 12, 1, 2}))});
    }

    public static int osx7Pl0E(byte[] bArr) {
        return zDWsfFRp(bArr, new byte[]{33, 34, 35, 36, 25, 26, 27, 28, 29, 30, 19, 20, 21, 22, 23, 24, 13, 14, 15, 16, 17, 18, 7, 8, 9, 10, 11, 12, 1, 2});
    }

    public static int rjljd6i(byte[] bArr) {
        return zDWsfFRp(bArr, new byte[]{55, 56, 57, 58, 59, 60, 49, 50, 51, 52});
    }

    public static int zDWsfFRp(byte[] bArr, byte[] bArr2) {
        if (bArr2.length == 0) {
            throw new IllegalArgumentException();
        }
        int iAXYSYCVY = 0;
        for (int i10 = 0; i10 < bArr2.length; i10++) {
            iAXYSYCVY += aXYSYCVY(bArr2[i10], bArr) << ((bArr2.length - i10) - 1);
        }
        return iAXYSYCVY;
    }
}
