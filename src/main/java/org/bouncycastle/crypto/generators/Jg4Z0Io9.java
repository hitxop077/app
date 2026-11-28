package org.bouncycastle.crypto.generators;

import Er.IMpOqqn;
import Gr.ECK8f;
import Or.VX4rr;
import com.paytm.network.utils.RedirectTrail;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Jg4Z0Io9 {
    public static void aXYSYCVY(byte[] bArr) {
        if (bArr != null) {
            wt.MY3jR.mK94T(bArr, (byte) 0);
        }
    }

    public static byte[] dUI84(byte[] bArr, byte[] bArr2, int i10) {
        O5Z56VT6 o5z56vt6 = new O5Z56VT6(IMpOqqn.mTWLV());
        o5z56vt6.init(bArr, bArr2, 1);
        return ((VX4rr) o5z56vt6.generateDerivedMacParameters(i10 * 8)).aXYSYCVY();
    }

    public static void eLbhX59K(int[] iArr) {
        if (iArr != null) {
            wt.MY3jR.wtGiK9b(iArr, 0);
        }
    }

    public static void eszJ2B0a(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int i10) {
        System.arraycopy(iArr, iArr.length - 16, iArr2, 0, 16);
        int length = iArr.length >>> 1;
        int i11 = 0;
        int i12 = 0;
        for (int i13 = i10 * 2; i13 > 0; i13--) {
            oZ7qYn(iArr2, iArr, i11, iArr3);
            ECK8f.yxejkub(8, iArr3, iArr2);
            System.arraycopy(iArr2, 0, iArr4, i12, 16);
            i12 = (length + i11) - i12;
            i11 += 16;
        }
    }

    public static byte[] ivfTYNl(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13) {
        int i14 = i11 * 128;
        byte[] bArrDUI84 = dUI84(bArr, bArr2, i12 * i14);
        int[] iArr = null;
        try {
            int length = bArrDUI84.length >>> 2;
            iArr = new int[length];
            wt.SFMiYa.uYRSwDm(bArrDUI84, 0, iArr);
            int i15 = 0;
            for (int i16 = i10 * i11; i10 - i15 > 2 && i16 > 1024; i16 >>>= 1) {
                i15++;
            }
            int i17 = i14 >>> 2;
            for (int i18 = 0; i18 < length; i18 += i17) {
                osx7Pl0E(iArr, i18, i10, i15, i11);
            }
            wt.SFMiYa.q1ORKN(iArr, bArrDUI84, 0);
            return dUI84(bArr, bArrDUI84, i13);
        } finally {
            aXYSYCVY(bArrDUI84);
            eLbhX59K(iArr);
        }
    }

    public static void oZ7qYn(int[] iArr, int[] iArr2, int i10, int[] iArr3) {
        for (int length = iArr3.length - 1; length >= 0; length--) {
            iArr3[length] = iArr[length] ^ iArr2[i10 + length];
        }
    }

    public static void osx7Pl0E(int[] iArr, int i10, int i11, int i12, int i13) {
        int i14 = i11 >>> i12;
        int i15 = 1 << i12;
        int i16 = i14 - 1;
        int iAXYSYCVY = wt.HicDZW.aXYSYCVY(i11) - i12;
        int i17 = i13 * 32;
        int[] iArr2 = new int[16];
        int[] iArr3 = new int[16];
        int[] iArr4 = new int[i17];
        int[] iArr5 = new int[i17];
        int[][] iArr6 = new int[i15][];
        try {
            System.arraycopy(iArr, i10, iArr5, 0, i17);
            int i18 = 0;
            while (i18 < i15) {
                int[] iArr7 = new int[i14 * i17];
                iArr6[i18] = iArr7;
                int i19 = iAXYSYCVY;
                int i20 = i15;
                int i21 = 0;
                for (int i22 = 0; i22 < i14; i22 += 2) {
                    System.arraycopy(iArr5, 0, iArr7, i21, i17);
                    int i23 = i21 + i17;
                    eszJ2B0a(iArr5, iArr2, iArr3, iArr4, i13);
                    System.arraycopy(iArr4, 0, iArr7, i23, i17);
                    i21 = i23 + i17;
                    eszJ2B0a(iArr4, iArr2, iArr3, iArr5, i13);
                }
                i18++;
                iAXYSYCVY = i19;
                i15 = i20;
            }
            int i24 = iAXYSYCVY;
            int i25 = i11 - 1;
            for (int i26 = 0; i26 < i11; i26++) {
                int i27 = iArr5[i17 - 16] & i25;
                System.arraycopy(iArr6[i27 >>> i24], (i27 & i16) * i17, iArr4, 0, i17);
                oZ7qYn(iArr4, iArr5, 0, iArr4);
                eszJ2B0a(iArr4, iArr2, iArr3, iArr5, i13);
            }
            System.arraycopy(iArr5, 0, iArr, i10, i17);
            zDWsfFRp(iArr6);
            zDWsfFRp(new int[][]{iArr5, iArr2, iArr3, iArr4});
        } catch (Throwable th2) {
            zDWsfFRp(iArr6);
            zDWsfFRp(new int[][]{iArr5, iArr2, iArr3, iArr4});
            throw th2;
        }
    }

    public static byte[] rjljd6i(byte[] bArr, byte[] bArr2, int i10, int i11, int i12, int i13) {
        if (bArr == null) {
            throw new IllegalArgumentException("Passphrase P must be provided.");
        }
        if (bArr2 == null) {
            throw new IllegalArgumentException("Salt S must be provided.");
        }
        if (i10 <= 1 || !zPJpxWz(i10)) {
            throw new IllegalArgumentException("Cost parameter N must be > 1 and a power of 2");
        }
        if (i11 == 1 && i10 >= 65536) {
            throw new IllegalArgumentException("Cost parameter N must be > 1 and < 65536.");
        }
        if (i11 < 1) {
            throw new IllegalArgumentException("Block size r must be >= 1.");
        }
        int i14 = IntCompanionObject.MAX_VALUE / (i11 * RedirectTrail.MAX_SERIALIZED_LEN);
        if (i12 >= 1 && i12 <= i14) {
            if (i13 >= 1) {
                return ivfTYNl(bArr, bArr2, i10, i11, i12, i13);
            }
            throw new IllegalArgumentException("Generated key length dkLen must be >= 1.");
        }
        throw new IllegalArgumentException("Parallelisation parameter p must be >= 1 and <= " + i14 + " (based on block size r of " + i11 + ")");
    }

    public static void zDWsfFRp(int[][] iArr) {
        for (int[] iArr2 : iArr) {
            eLbhX59K(iArr2);
        }
    }

    public static boolean zPJpxWz(int i10) {
        return (i10 & (i10 + (-1))) == 0;
    }
}
