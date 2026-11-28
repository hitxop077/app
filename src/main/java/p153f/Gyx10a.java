package p153f;

import java.security.GeneralSecurityException;
import java.util.Arrays;
import kotlin.UByte;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Gyx10a {
    public static void aXYSYCVY(byte[] bArr, byte[] bArr2, int i10) {
        int iMin = Math.min(16, bArr2.length - i10);
        System.arraycopy(bArr2, i10, bArr, 0, iMin);
        bArr[iMin] = 1;
        if (iMin != 16) {
            Arrays.fill(bArr, iMin + 1, bArr.length, (byte) 0);
        }
    }

    public static long eLbhX59K(byte[] bArr, int i10, int i11) {
        return (zDWsfFRp(bArr, i10) >> i11) & 67108863;
    }

    public static byte[] eszJ2B0a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("The key length in bytes must be 32.");
        }
        long jELbhX59K = eLbhX59K(bArr, 0, 0) & 67108863;
        int i10 = 3;
        int i11 = 2;
        long jELbhX59K2 = eLbhX59K(bArr, 3, 2) & 67108611;
        long jELbhX59K3 = eLbhX59K(bArr, 6, 4) & 67092735;
        long jELbhX59K4 = eLbhX59K(bArr, 9, 6) & 66076671;
        long jELbhX59K5 = eLbhX59K(bArr, 12, 8) & 1048575;
        long j10 = jELbhX59K2 * 5;
        long j11 = jELbhX59K3 * 5;
        long j12 = jELbhX59K4 * 5;
        long j13 = jELbhX59K5 * 5;
        byte[] bArr3 = new byte[17];
        long j14 = 0;
        int i12 = 0;
        long j15 = 0;
        long j16 = 0;
        long j17 = 0;
        long j18 = 0;
        while (i12 < bArr2.length) {
            aXYSYCVY(bArr3, bArr2, i12);
            long jELbhX59K6 = j18 + eLbhX59K(bArr3, 0, 0);
            long jELbhX59K7 = j14 + eLbhX59K(bArr3, i10, i11);
            long jELbhX59K8 = j15 + eLbhX59K(bArr3, 6, 4);
            long jELbhX59K9 = j16 + eLbhX59K(bArr3, 9, 6);
            long j19 = jELbhX59K2;
            long jELbhX59K10 = j17 + (eLbhX59K(bArr3, 12, 8) | ((long) (bArr3[16] << 24)));
            long j20 = (jELbhX59K6 * jELbhX59K) + (jELbhX59K7 * j13) + (jELbhX59K8 * j12) + (jELbhX59K9 * j11) + (jELbhX59K10 * j10);
            long j21 = (jELbhX59K6 * j19) + (jELbhX59K7 * jELbhX59K) + (jELbhX59K8 * j13) + (jELbhX59K9 * j12) + (jELbhX59K10 * j11);
            long j22 = (jELbhX59K6 * jELbhX59K3) + (jELbhX59K7 * j19) + (jELbhX59K8 * jELbhX59K) + (jELbhX59K9 * j13) + (jELbhX59K10 * j12);
            long j23 = (jELbhX59K6 * jELbhX59K4) + (jELbhX59K7 * jELbhX59K3) + (jELbhX59K8 * j19) + (jELbhX59K9 * jELbhX59K) + (jELbhX59K10 * j13);
            long j24 = (jELbhX59K6 * jELbhX59K5) + (jELbhX59K7 * jELbhX59K4) + (jELbhX59K8 * jELbhX59K3) + (jELbhX59K9 * j19) + (jELbhX59K10 * jELbhX59K);
            long j25 = j21 + (j20 >> 26);
            long j26 = j22 + (j25 >> 26);
            j15 = j26 & 67108863;
            long j27 = j23 + (j26 >> 26);
            j16 = j27 & 67108863;
            long j28 = j24 + (j27 >> 26);
            j17 = j28 & 67108863;
            long j29 = (j20 & 67108863) + ((j28 >> 26) * 5);
            j18 = j29 & 67108863;
            j14 = (j25 & 67108863) + (j29 >> 26);
            i12 += 16;
            jELbhX59K2 = j19;
            i10 = 3;
            i11 = 2;
        }
        long j30 = j15 + (j14 >> 26);
        long j31 = j30 & 67108863;
        long j32 = j16 + (j30 >> 26);
        long j33 = j32 & 67108863;
        long j34 = j17 + (j32 >> 26);
        long j35 = j34 & 67108863;
        long j36 = j18 + ((j34 >> 26) * 5);
        long j37 = j36 & 67108863;
        long j38 = (j14 & 67108863) + (j36 >> 26);
        long j39 = j37 + 5;
        long j40 = j39 & 67108863;
        long j41 = (j39 >> 26) + j38;
        long j42 = j31 + (j41 >> 26);
        long j43 = j33 + (j42 >> 26);
        long j44 = j43 & 67108863;
        long j45 = (j35 + (j43 >> 26)) - 67108864;
        long j46 = j45 >> 63;
        long j47 = j37 & j46;
        long j48 = j38 & j46;
        long j49 = j31 & j46;
        long j50 = j33 & j46;
        long j51 = j35 & j46;
        long j52 = ~j46;
        long j53 = (j41 & 67108863 & j52) | j48;
        long j54 = (j42 & 67108863 & j52) | j49;
        long j55 = (j44 & j52) | j50;
        long j56 = j51 | (j45 & j52);
        long j57 = (j47 | (j40 & j52) | (j53 << 26)) & 4294967295L;
        long j58 = ((j53 >> 6) | (j54 << 20)) & 4294967295L;
        long j59 = ((j54 >> 12) | (j55 << 14)) & 4294967295L;
        long j60 = ((j55 >> 18) | (j56 << 8)) & 4294967295L;
        long jZDWsfFRp = j57 + zDWsfFRp(bArr, 16);
        long j61 = jZDWsfFRp & 4294967295L;
        long jZDWsfFRp2 = j58 + zDWsfFRp(bArr, 20) + (jZDWsfFRp >> 32);
        long j62 = jZDWsfFRp2 & 4294967295L;
        long jZDWsfFRp3 = j59 + zDWsfFRp(bArr, 24) + (jZDWsfFRp2 >> 32);
        long j63 = jZDWsfFRp3 & 4294967295L;
        long jZDWsfFRp4 = (j60 + zDWsfFRp(bArr, 28) + (jZDWsfFRp3 >> 32)) & 4294967295L;
        byte[] bArr4 = new byte[16];
        ivfTYNl(bArr4, j61, 0);
        ivfTYNl(bArr4, j62, 4);
        ivfTYNl(bArr4, j63, 8);
        ivfTYNl(bArr4, jZDWsfFRp4, 12);
        return bArr4;
    }

    public static void ivfTYNl(byte[] bArr, long j10, int i10) {
        int i11 = 0;
        while (i11 < 4) {
            bArr[i10 + i11] = (byte) (255 & j10);
            i11++;
            j10 >>= 8;
        }
    }

    public static void osx7Pl0E(byte[] bArr, byte[] bArr2, byte[] bArr3) throws GeneralSecurityException {
        if (!W7Cnq5.aXYSYCVY(eszJ2B0a(bArr, bArr2), bArr3)) {
            throw new GeneralSecurityException("invalid MAC");
        }
    }

    public static long zDWsfFRp(byte[] bArr, int i10) {
        return ((long) (((bArr[i10 + 3] & UByte.MAX_VALUE) << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16))) & 4294967295L;
    }
}
