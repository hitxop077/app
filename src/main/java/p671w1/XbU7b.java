package p671w1;

import com.google.zxing.JmXmcSi;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import kotlin.UByte;
import kotlin.io.encoding.Base64;
import p095d1.LNd998w;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class XbU7b {
    public static final byte[] eLbhX59K;
    public static final byte[] eszJ2B0a = {48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 38, 13, 9, 44, 58, 35, 45, 46, 36, 47, 43, 37, 42, Base64.padSymbol, 94, 0, 32, 0, 0, 0};
    public static final byte[] aXYSYCVY = {59, 60, 62, 64, 91, 92, 93, 95, 96, 126, 33, 13, 9, 44, 58, 10, 45, 46, 36, 47, 34, 124, 42, 40, 41, 63, 123, 125, 39, 0};
    public static final byte[] zDWsfFRp = new byte[128];
    public static final Charset ivfTYNl = StandardCharsets.ISO_8859_1;

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[RFQ3AA8.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[RFQ3AA8.TEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[RFQ3AA8.BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[RFQ3AA8.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        int i10 = 0;
        byte[] bArr = new byte[128];
        eLbhX59K = bArr;
        Arrays.fill(bArr, (byte) -1);
        int i11 = 0;
        while (true) {
            byte[] bArr2 = eszJ2B0a;
            if (i11 >= bArr2.length) {
                break;
            }
            byte b10 = bArr2[i11];
            if (b10 > 0) {
                eLbhX59K[b10] = (byte) i11;
            }
            i11++;
        }
        Arrays.fill(zDWsfFRp, (byte) -1);
        while (true) {
            byte[] bArr3 = aXYSYCVY;
            if (i10 >= bArr3.length) {
                return;
            }
            byte b11 = bArr3[i10];
            if (b11 > 0) {
                zDWsfFRp[b11] = (byte) i10;
            }
            i10++;
        }
    }

    public static int aXYSYCVY(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = 0;
        if (i10 < length) {
            char cCharAt = charSequence.charAt(i10);
            while (qLLw0g(cCharAt) && i10 < length) {
                i11++;
                i10++;
                if (i10 < length) {
                    cCharAt = charSequence.charAt(i10);
                }
            }
        }
        return i11;
    }

    /* JADX WARN: Code duplicated, block: B:73:0x00f4 A[EDGE_INSN: B:73:0x00f4->B:55:0x00f4 BREAK  A[LOOP:0: B:3:0x000f->B:90:0x000f], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x000f A[SYNTHETIC] */
    public static int dUI84(CharSequence charSequence, int i10, int i11, StringBuilder sb2, int i12) {
        StringBuilder sb3 = new StringBuilder(i11);
        int i13 = i12;
        int i14 = 0;
        while (true) {
            int i15 = i10 + i14;
            char cCharAt = charSequence.charAt(i15);
            if (i13 == 0) {
                if (zPJpxWz(cCharAt)) {
                    if (cCharAt == ' ') {
                        sb3.append((char) 26);
                    } else {
                        sb3.append((char) (cCharAt - 'A'));
                    }
                } else if (rjljd6i(cCharAt)) {
                    sb3.append((char) 27);
                    i13 = 1;
                } else if (q1ORKN(cCharAt)) {
                    sb3.append((char) 28);
                    i13 = 2;
                } else {
                    sb3.append((char) 29);
                    sb3.append((char) zDWsfFRp[cCharAt]);
                }
                i14++;
                if (i14 >= i11) {
                    break;
                    break;
                }
            } else {
                if (i13 != 1) {
                    if (i13 != 2) {
                        if (uTIfLNK0(cCharAt)) {
                            sb3.append((char) zDWsfFRp[cCharAt]);
                        } else {
                            sb3.append((char) 29);
                            i13 = 0;
                        }
                    } else if (q1ORKN(cCharAt)) {
                        sb3.append((char) eLbhX59K[cCharAt]);
                    } else if (zPJpxWz(cCharAt)) {
                        sb3.append((char) 28);
                        i13 = 0;
                    } else if (rjljd6i(cCharAt)) {
                        sb3.append((char) 27);
                        i13 = 1;
                    } else {
                        int i16 = i15 + 1;
                        if (i16 >= i11 || !uTIfLNK0(charSequence.charAt(i16))) {
                            sb3.append((char) 29);
                            sb3.append((char) zDWsfFRp[cCharAt]);
                        } else {
                            sb3.append((char) 25);
                            i13 = 3;
                        }
                    }
                } else if (rjljd6i(cCharAt)) {
                    if (cCharAt == ' ') {
                        sb3.append((char) 26);
                    } else {
                        sb3.append((char) (cCharAt - 'a'));
                    }
                } else if (zPJpxWz(cCharAt)) {
                    sb3.append((char) 27);
                    sb3.append((char) (cCharAt - 'A'));
                } else if (q1ORKN(cCharAt)) {
                    sb3.append((char) 28);
                    i13 = 2;
                } else {
                    sb3.append((char) 29);
                    sb3.append((char) zDWsfFRp[cCharAt]);
                }
                i14++;
                if (i14 >= i11) {
                    break;
                }
            }
        }
        int length = sb3.length();
        char cCharAt2 = 0;
        for (int i17 = 0; i17 < length; i17++) {
            if (i17 % 2 != 0) {
                cCharAt2 = (char) ((cCharAt2 * 30) + sb3.charAt(i17));
                sb2.append(cCharAt2);
            } else {
                cCharAt2 = sb3.charAt(i17);
            }
        }
        if (length % 2 != 0) {
            sb2.append((char) ((cCharAt2 * 30) + 29));
        }
        return i13;
    }

    public static int eLbhX59K(CharSequence charSequence, int i10) {
        int length = charSequence.length();
        int i11 = i10;
        while (i11 < length) {
            char cCharAt = charSequence.charAt(i11);
            int i12 = 0;
            while (i12 < 13 && qLLw0g(cCharAt) && i11 < length) {
                i12++;
                i11++;
                if (i11 < length) {
                    cCharAt = charSequence.charAt(i11);
                }
            }
            if (i12 < 13) {
                if (i12 <= 0) {
                    if (!uYRSwDm(charSequence.charAt(i11))) {
                        break;
                    }
                    i11++;
                }
            } else {
                return (i11 - i10) - i12;
            }
        }
        return i11 - i10;
    }

    public static int eszJ2B0a(String str, int i10, Charset charset) throws JmXmcSi {
        int i11;
        CharsetEncoder charsetEncoderNewEncoder = charset.newEncoder();
        int length = str.length();
        int i12 = i10;
        while (i12 < length) {
            char cCharAt = str.charAt(i12);
            int i13 = 0;
            while (i13 < 13 && qLLw0g(cCharAt) && (i11 = i12 + (i13 = i13 + 1)) < length) {
                cCharAt = str.charAt(i11);
            }
            if (i13 >= 13) {
                return i12 - i10;
            }
            char cCharAt2 = str.charAt(i12);
            if (!charsetEncoderNewEncoder.canEncode(cCharAt2)) {
                throw new JmXmcSi("Non-encodable character detected: " + cCharAt2 + " (Unicode: " + ((int) cCharAt2) + ')');
            }
            i12++;
        }
        return i12 - i10;
    }

    public static String ivfTYNl(String str, RFQ3AA8 rfq3aa8, Charset charset) throws JmXmcSi {
        LNd998w characterSetECIByName;
        StringBuilder sb2 = new StringBuilder(str.length());
        if (charset == null) {
            charset = ivfTYNl;
        } else if (!ivfTYNl.equals(charset) && (characterSetECIByName = LNd998w.getCharacterSetECIByName(charset.name())) != null) {
            oZ7qYn(characterSetECIByName.getValue(), sb2);
        }
        int length = str.length();
        int i10 = MY3jR.eszJ2B0a[rfq3aa8.ordinal()];
        if (i10 == 1) {
            dUI84(str, 0, length, sb2, 0);
        } else if (i10 == 2) {
            byte[] bytes = str.getBytes(charset);
            zDWsfFRp(bytes, 0, bytes.length, 1, sb2);
        } else if (i10 != 3) {
            int i11 = 0;
            int iDUI84 = 0;
            int i12 = 0;
            while (i11 < length) {
                int iAXYSYCVY = aXYSYCVY(str, i11);
                if (iAXYSYCVY >= 13) {
                    sb2.append((char) 902);
                    osx7Pl0E(str, i11, iAXYSYCVY, sb2);
                    i11 += iAXYSYCVY;
                    iDUI84 = 0;
                    i12 = 2;
                } else {
                    int iELbhX59K = eLbhX59K(str, i11);
                    if (iELbhX59K >= 5 || iAXYSYCVY == length) {
                        if (i12 != 0) {
                            sb2.append((char) 900);
                            iDUI84 = 0;
                            i12 = 0;
                        }
                        iDUI84 = dUI84(str, i11, iELbhX59K, sb2, iDUI84);
                        i11 += iELbhX59K;
                    } else {
                        int iEszJ2B0a = eszJ2B0a(str, i11, charset);
                        if (iEszJ2B0a == 0) {
                            iEszJ2B0a = 1;
                        }
                        int i13 = iEszJ2B0a + i11;
                        byte[] bytes2 = str.substring(i11, i13).getBytes(charset);
                        if (bytes2.length == 1 && i12 == 0) {
                            zDWsfFRp(bytes2, 0, 1, 0, sb2);
                        } else {
                            zDWsfFRp(bytes2, 0, bytes2.length, i12, sb2);
                            i12 = 1;
                            iDUI84 = 0;
                        }
                        i11 = i13;
                    }
                }
            }
        } else {
            sb2.append((char) 902);
            osx7Pl0E(str, 0, length, sb2);
        }
        return sb2.toString();
    }

    public static void oZ7qYn(int i10, StringBuilder sb2) throws JmXmcSi {
        if (i10 >= 0 && i10 < 900) {
            sb2.append((char) 927);
            sb2.append((char) i10);
        } else if (i10 < 810900) {
            sb2.append((char) 926);
            sb2.append((char) ((i10 / 900) - 1));
            sb2.append((char) (i10 % 900));
        } else {
            if (i10 >= 811800) {
                throw new JmXmcSi("ECI number not in valid range from 0..811799, but was ".concat(String.valueOf(i10)));
            }
            sb2.append((char) 925);
            sb2.append((char) (810900 - i10));
        }
    }

    public static void osx7Pl0E(String str, int i10, int i11, StringBuilder sb2) {
        StringBuilder sb3 = new StringBuilder((i11 / 3) + 1);
        BigInteger bigIntegerValueOf = BigInteger.valueOf(900L);
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(0L);
        int i12 = 0;
        while (i12 < i11) {
            sb3.setLength(0);
            int iMin = Math.min(44, i11 - i12);
            StringBuilder sb4 = new StringBuilder("1");
            int i13 = i10 + i12;
            sb4.append(str.substring(i13, i13 + iMin));
            BigInteger bigInteger = new BigInteger(sb4.toString());
            do {
                sb3.append((char) bigInteger.mod(bigIntegerValueOf).intValue());
                bigInteger = bigInteger.divide(bigIntegerValueOf);
            } while (!bigInteger.equals(bigIntegerValueOf2));
            for (int length = sb3.length() - 1; length >= 0; length--) {
                sb2.append(sb3.charAt(length));
            }
            i12 += iMin;
        }
    }

    public static boolean q1ORKN(char c10) {
        return eLbhX59K[c10] != -1;
    }

    public static boolean qLLw0g(char c10) {
        return c10 >= '0' && c10 <= '9';
    }

    public static boolean rjljd6i(char c10) {
        if (c10 != ' ') {
            return c10 >= 'a' && c10 <= 'z';
        }
        return true;
    }

    public static boolean uTIfLNK0(char c10) {
        return zDWsfFRp[c10] != -1;
    }

    public static boolean uYRSwDm(char c10) {
        if (c10 == '\t' || c10 == '\n' || c10 == '\r') {
            return true;
        }
        return c10 >= ' ' && c10 <= '~';
    }

    public static void zDWsfFRp(byte[] bArr, int i10, int i11, int i12, StringBuilder sb2) {
        int i13;
        if (i11 == 1 && i12 == 0) {
            sb2.append((char) 913);
        } else if (i11 % 6 == 0) {
            sb2.append((char) 924);
        } else {
            sb2.append((char) 901);
        }
        if (i11 >= 6) {
            char[] cArr = new char[5];
            i13 = i10;
            while ((i10 + i11) - i13 >= 6) {
                long j10 = 0;
                for (int i14 = 0; i14 < 6; i14++) {
                    j10 = (j10 << 8) + ((long) (bArr[i13 + i14] & UByte.MAX_VALUE));
                }
                for (int i15 = 0; i15 < 5; i15++) {
                    cArr[i15] = (char) (j10 % 900);
                    j10 /= 900;
                }
                for (int i16 = 4; i16 >= 0; i16--) {
                    sb2.append(cArr[i16]);
                }
                i13 += 6;
            }
        } else {
            i13 = i10;
        }
        while (i13 < i10 + i11) {
            sb2.append((char) (bArr[i13] & UByte.MAX_VALUE));
            i13++;
        }
    }

    public static boolean zPJpxWz(char c10) {
        if (c10 != ' ') {
            return c10 >= 'A' && c10 <= 'Z';
        }
        return true;
    }
}
