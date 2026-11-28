package p784zs;

import As.AAnYcst;
import java.security.SecureRandom;
import kotlin.UByte;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class MY3jR {

    /* JADX INFO: renamed from: zs.MY3jR$MY3jR, reason: collision with other inner class name */
    public static class C2408MY3jR {
        public static final C2408MY3jR eszJ2B0a = new C2408MY3jR();
    }

    public static int aXYSYCVY(byte[] bArr, int i10) {
        return (bArr[i10 + 3] << 24) | (bArr[i10] & UByte.MAX_VALUE) | ((bArr[i10 + 1] & UByte.MAX_VALUE) << 8) | ((bArr[i10 + 2] & UByte.MAX_VALUE) << 16);
    }

    public static void dUI84(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        int[] iArr = new int[8];
        eLbhX59K(bArr, i10, iArr);
        int[] iArrZPJpxWz = AAnYcst.zPJpxWz();
        AAnYcst.uTIfLNK0(bArr2, i11, iArrZPJpxWz);
        int[] iArrZPJpxWz2 = AAnYcst.zPJpxWz();
        AAnYcst.rjljd6i(iArrZPJpxWz, 0, iArrZPJpxWz2, 0);
        int[] iArrZPJpxWz3 = AAnYcst.zPJpxWz();
        iArrZPJpxWz3[0] = 1;
        int[] iArrZPJpxWz4 = AAnYcst.zPJpxWz();
        iArrZPJpxWz4[0] = 1;
        int[] iArrZPJpxWz5 = AAnYcst.zPJpxWz();
        int[] iArrZPJpxWz6 = AAnYcst.zPJpxWz();
        int[] iArrZPJpxWz7 = AAnYcst.zPJpxWz();
        int i13 = 254;
        int i14 = 1;
        while (true) {
            AAnYcst.eLbhX59K(iArrZPJpxWz4, iArrZPJpxWz5, iArrZPJpxWz6, iArrZPJpxWz4);
            AAnYcst.eLbhX59K(iArrZPJpxWz2, iArrZPJpxWz3, iArrZPJpxWz5, iArrZPJpxWz2);
            AAnYcst.jdF33N(iArrZPJpxWz6, iArrZPJpxWz2, iArrZPJpxWz6);
            AAnYcst.jdF33N(iArrZPJpxWz4, iArrZPJpxWz5, iArrZPJpxWz4);
            AAnYcst.f4bPf(iArrZPJpxWz5, iArrZPJpxWz5);
            AAnYcst.f4bPf(iArrZPJpxWz2, iArrZPJpxWz2);
            AAnYcst.sgXstV(iArrZPJpxWz5, iArrZPJpxWz2, iArrZPJpxWz7);
            AAnYcst.wtGiK9b(iArrZPJpxWz7, 121666, iArrZPJpxWz3);
            AAnYcst.eszJ2B0a(iArrZPJpxWz3, iArrZPJpxWz2, iArrZPJpxWz3);
            AAnYcst.jdF33N(iArrZPJpxWz3, iArrZPJpxWz7, iArrZPJpxWz3);
            AAnYcst.jdF33N(iArrZPJpxWz2, iArrZPJpxWz5, iArrZPJpxWz2);
            AAnYcst.eLbhX59K(iArrZPJpxWz6, iArrZPJpxWz4, iArrZPJpxWz4, iArrZPJpxWz5);
            AAnYcst.f4bPf(iArrZPJpxWz4, iArrZPJpxWz4);
            AAnYcst.f4bPf(iArrZPJpxWz5, iArrZPJpxWz5);
            AAnYcst.jdF33N(iArrZPJpxWz5, iArrZPJpxWz, iArrZPJpxWz5);
            i13--;
            int i15 = (iArr[i13 >>> 5] >>> (i13 & 31)) & 1;
            int i16 = i14 ^ i15;
            AAnYcst.q1ORKN(i16, iArrZPJpxWz2, iArrZPJpxWz4);
            AAnYcst.q1ORKN(i16, iArrZPJpxWz3, iArrZPJpxWz5);
            if (i13 < 3) {
                break;
            } else {
                i14 = i15;
            }
        }
        for (int i17 = 0; i17 < 3; i17++) {
            osx7Pl0E(iArrZPJpxWz2, iArrZPJpxWz3);
        }
        AAnYcst.eImdmIyv(iArrZPJpxWz3, iArrZPJpxWz3);
        AAnYcst.jdF33N(iArrZPJpxWz2, iArrZPJpxWz3, iArrZPJpxWz2);
        AAnYcst.fk0tr(iArrZPJpxWz2);
        AAnYcst.oyaOvpOs(iArrZPJpxWz2, bArr3, i12);
    }

    public static void eLbhX59K(byte[] bArr, int i10, int[] iArr) {
        for (int i11 = 0; i11 < 8; i11++) {
            iArr[i11] = aXYSYCVY(bArr, (i11 * 4) + i10);
        }
        iArr[0] = iArr[0] & (-8);
        int i12 = iArr[7] & IntCompanionObject.MAX_VALUE;
        iArr[7] = i12;
        iArr[7] = i12 | 1073741824;
    }

    public static boolean eszJ2B0a(byte[] bArr, int i10, byte[] bArr2, int i11, byte[] bArr3, int i12) {
        dUI84(bArr, i10, bArr2, i11, bArr3, i12);
        return !wt.MY3jR.eszJ2B0a(bArr3, i12, 32);
    }

    public static void ivfTYNl(byte[] bArr, int i10, byte[] bArr2, int i11) {
        oZ7qYn(bArr, i10, bArr2, i11);
    }

    public static void oZ7qYn(byte[] bArr, int i10, byte[] bArr2, int i11) {
        int[] iArrZPJpxWz = AAnYcst.zPJpxWz();
        int[] iArrZPJpxWz2 = AAnYcst.zPJpxWz();
        AAnYcst.ydGaB1bU(C2408MY3jR.eszJ2B0a, bArr, i10, iArrZPJpxWz, iArrZPJpxWz2);
        AAnYcst.eLbhX59K(iArrZPJpxWz2, iArrZPJpxWz, iArrZPJpxWz, iArrZPJpxWz2);
        AAnYcst.eImdmIyv(iArrZPJpxWz2, iArrZPJpxWz2);
        AAnYcst.jdF33N(iArrZPJpxWz, iArrZPJpxWz2, iArrZPJpxWz);
        AAnYcst.fk0tr(iArrZPJpxWz);
        AAnYcst.oyaOvpOs(iArrZPJpxWz, bArr2, i11);
    }

    public static void osx7Pl0E(int[] iArr, int[] iArr2) {
        int[] iArrZPJpxWz = AAnYcst.zPJpxWz();
        int[] iArrZPJpxWz2 = AAnYcst.zPJpxWz();
        AAnYcst.eLbhX59K(iArr, iArr2, iArrZPJpxWz, iArrZPJpxWz2);
        AAnYcst.f4bPf(iArrZPJpxWz, iArrZPJpxWz);
        AAnYcst.f4bPf(iArrZPJpxWz2, iArrZPJpxWz2);
        AAnYcst.jdF33N(iArrZPJpxWz, iArrZPJpxWz2, iArr);
        AAnYcst.sgXstV(iArrZPJpxWz, iArrZPJpxWz2, iArrZPJpxWz);
        AAnYcst.wtGiK9b(iArrZPJpxWz, 121666, iArr2);
        AAnYcst.eszJ2B0a(iArr2, iArrZPJpxWz2, iArr2);
        AAnYcst.jdF33N(iArr2, iArrZPJpxWz, iArr2);
    }

    public static void zDWsfFRp(SecureRandom secureRandom, byte[] bArr) {
        if (bArr.length != 32) {
            throw new IllegalArgumentException("k");
        }
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & 248);
        byte b10 = (byte) (bArr[31] & ByteCompanionObject.MAX_VALUE);
        bArr[31] = b10;
        bArr[31] = (byte) (b10 | 64);
    }
}
