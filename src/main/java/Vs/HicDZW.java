package Vs;

import java.lang.reflect.Array;
import java.security.SecureRandom;
import kotlin.UByte;
import org.bouncycastle.crypto.LksRT6;

/* JADX INFO: loaded from: classes5.dex */
public abstract class HicDZW {
    public static short[][][] aXYSYCVY(short[][][] sArr) {
        short[][][] sArr2 = (short[][][]) Array.newInstance((Class<?>) short[].class, sArr.length, sArr[0].length);
        for (int i10 = 0; i10 < sArr.length; i10++) {
            for (int i11 = 0; i11 < sArr[0].length; i11++) {
                sArr2[i10][i11] = wt.MY3jR.uYRSwDm(sArr[i10][i11]);
            }
        }
        return sArr2;
    }

    public static byte[] dUI84(LksRT6 lksRT6, byte[] bArr, int i10) {
        int digestSize = lksRT6.getDigestSize();
        lksRT6.update(bArr, 0, bArr.length);
        byte[] bArr2 = new byte[digestSize];
        lksRT6.doFinal(bArr2, 0);
        if (i10 == digestSize) {
            return bArr2;
        }
        if (i10 < digestSize) {
            return wt.MY3jR.bsO5Vo(bArr2, i10);
        }
        byte[] bArrBsO5Vo = wt.MY3jR.bsO5Vo(bArr2, digestSize);
        while (true) {
            i10 -= digestSize;
            if (i10 < digestSize) {
                break;
            }
            lksRT6.update(bArr2, 0, digestSize);
            bArr2 = new byte[digestSize];
            lksRT6.doFinal(bArr2, 0);
            bArrBsO5Vo = wt.MY3jR.mTWLV(bArrBsO5Vo, bArr2);
        }
        if (i10 <= 0) {
            return bArrBsO5Vo;
        }
        lksRT6.update(bArr2, 0, digestSize);
        byte[] bArr3 = new byte[digestSize];
        lksRT6.doFinal(bArr3, 0);
        int length = bArrBsO5Vo.length;
        byte[] bArrBsO5Vo2 = wt.MY3jR.bsO5Vo(bArrBsO5Vo, length + i10);
        System.arraycopy(bArr3, 0, bArrBsO5Vo2, length, i10);
        return bArrBsO5Vo2;
    }

    public static short[][][] eLbhX59K(SecureRandom secureRandom, int i10, int i11, int i12, boolean z10) {
        byte[] bArr = new byte[z10 ? (((i11 + 1) * i11) / 2) * i10 : i10 * i11 * i12];
        secureRandom.nextBytes(bArr);
        short[][][] sArr = (short[][][]) Array.newInstance((Class<?>) Short.TYPE, i10, i11, i12);
        int i13 = 0;
        for (int i14 = 0; i14 < i11; i14++) {
            for (int i15 = 0; i15 < i12; i15++) {
                for (int i16 = 0; i16 < i10; i16++) {
                    if (!z10 || i14 <= i15) {
                        sArr[i16][i14][i15] = (short) (bArr[i13] & UByte.MAX_VALUE);
                        i13++;
                    }
                }
            }
        }
        return sArr;
    }

    public static short[][] eszJ2B0a(short[][] sArr) {
        short[][] sArr2 = new short[sArr.length][];
        for (int i10 = 0; i10 < sArr.length; i10++) {
            sArr2[i10] = wt.MY3jR.uYRSwDm(sArr[i10]);
        }
        return sArr2;
    }

    public static byte[] ivfTYNl(short[][] sArr) {
        int length = sArr.length;
        int length2 = sArr[0].length;
        byte[] bArr = new byte[length * length2];
        for (int i10 = 0; i10 < length2; i10++) {
            for (int i11 = 0; i11 < length; i11++) {
                bArr[(i10 * length) + i11] = (byte) sArr[i11][i10];
            }
        }
        return bArr;
    }

    public static int oZ7qYn(short[][] sArr, byte[] bArr, int i10) {
        int length = sArr.length;
        int length2 = sArr[0].length;
        for (int i11 = 0; i11 < length2; i11++) {
            for (int i12 = 0; i12 < length; i12++) {
                sArr[i12][i11] = (short) (bArr[(i11 * length) + i10 + i12] & UByte.MAX_VALUE);
            }
        }
        return length * length2;
    }

    public static byte[] osx7Pl0E(short[][][] sArr, boolean z10) {
        int length = sArr.length;
        short[][] sArr2 = sArr[0];
        int length2 = sArr2.length;
        int length3 = sArr2[0].length;
        byte[] bArr = new byte[z10 ? (((length2 + 1) * length2) / 2) * length : length * length2 * length3];
        int i10 = 0;
        for (int i11 = 0; i11 < length2; i11++) {
            for (int i12 = 0; i12 < length3; i12++) {
                for (short[][] sArr3 : sArr) {
                    if (!z10 || i11 <= i12) {
                        bArr[i10] = (byte) sArr3[i11][i12];
                        i10++;
                    }
                }
            }
        }
        return bArr;
    }

    public static int rjljd6i(short[][][] sArr, byte[] bArr, int i10, boolean z10) {
        short[][] sArr2 = sArr[0];
        int length = sArr2.length;
        int length2 = sArr2[0].length;
        int i11 = 0;
        for (int i12 = 0; i12 < length; i12++) {
            for (int i13 = 0; i13 < length2; i13++) {
                for (short[][] sArr3 : sArr) {
                    if (!z10 || i12 <= i13) {
                        sArr3[i12][i13] = (short) (bArr[i11 + i10] & UByte.MAX_VALUE);
                        i11++;
                    }
                }
            }
        }
        return i11;
    }

    public static short[][] zDWsfFRp(SecureRandom secureRandom, int i10, int i11) {
        byte[] bArr = new byte[i10 * i11];
        secureRandom.nextBytes(bArr);
        short[][] sArr = (short[][]) Array.newInstance((Class<?>) Short.TYPE, i10, i11);
        for (int i12 = 0; i12 < i11; i12++) {
            for (int i13 = 0; i13 < i10; i13++) {
                sArr[i13][i12] = (short) (bArr[(i12 * i10) + i13] & UByte.MAX_VALUE);
            }
        }
        return sArr;
    }
}
