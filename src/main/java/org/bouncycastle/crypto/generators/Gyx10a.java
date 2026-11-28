package org.bouncycastle.crypto.generators;

import Or.Db8eU7XV;
import Or.VX4rr;
import kotlin.UByte;
import org.bouncycastle.crypto.IMpOqqn;
import org.bouncycastle.crypto.LksRT6;
import org.bouncycastle.crypto.RNKsLmd;

/* JADX INFO: loaded from: classes5.dex */
public class Gyx10a extends RNKsLmd {
    public int aXYSYCVY;
    public int eLbhX59K;
    public LksRT6 eszJ2B0a;

    public Gyx10a(LksRT6 lksRT6) {
        this.eszJ2B0a = lksRT6;
        if (lksRT6 instanceof IMpOqqn) {
            this.aXYSYCVY = lksRT6.getDigestSize();
            this.eLbhX59K = ((IMpOqqn) lksRT6).getByteLength();
        } else {
            throw new IllegalArgumentException("Digest " + lksRT6.getAlgorithmName() + " unsupported");
        }
    }

    public final void adjust(byte[] bArr, int i10, byte[] bArr2) {
        int i11 = (bArr2[bArr2.length - 1] & UByte.MAX_VALUE) + (bArr[(bArr2.length + i10) - 1] & UByte.MAX_VALUE) + 1;
        bArr[(bArr2.length + i10) - 1] = (byte) i11;
        int i12 = i11 >>> 8;
        for (int length = bArr2.length - 2; length >= 0; length--) {
            int i13 = i10 + length;
            int i14 = i12 + (bArr2[length] & UByte.MAX_VALUE) + (bArr[i13] & UByte.MAX_VALUE);
            bArr[i13] = (byte) i14;
            i12 = i14 >>> 8;
        }
    }

    public final byte[] generateDerivedKey(int i10, int i11) {
        byte[] bArr;
        byte[] bArr2;
        int i12;
        int i13 = this.eLbhX59K;
        byte[] bArr3 = new byte[i13];
        byte[] bArr4 = new byte[i11];
        int i14 = 0;
        for (int i15 = 0; i15 != i13; i15++) {
            bArr3[i15] = (byte) i10;
        }
        byte[] bArr5 = this.salt;
        int i16 = 1;
        if (bArr5 == null || bArr5.length == 0) {
            bArr = new byte[0];
        } else {
            int i17 = this.eLbhX59K;
            int length = i17 * (((bArr5.length + i17) - 1) / i17);
            bArr = new byte[length];
            for (int i18 = 0; i18 != length; i18++) {
                byte[] bArr6 = this.salt;
                bArr[i18] = bArr6[i18 % bArr6.length];
            }
        }
        byte[] bArr7 = this.password;
        if (bArr7 == null || bArr7.length == 0) {
            bArr2 = new byte[0];
        } else {
            int i19 = this.eLbhX59K;
            int length2 = i19 * (((bArr7.length + i19) - 1) / i19);
            bArr2 = new byte[length2];
            for (int i20 = 0; i20 != length2; i20++) {
                byte[] bArr8 = this.password;
                bArr2[i20] = bArr8[i20 % bArr8.length];
            }
        }
        int length3 = bArr.length + bArr2.length;
        byte[] bArr9 = new byte[length3];
        System.arraycopy(bArr, 0, bArr9, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr9, bArr.length, bArr2.length);
        int i21 = this.eLbhX59K;
        byte[] bArr10 = new byte[i21];
        int i22 = this.aXYSYCVY;
        int i23 = ((i11 + i22) - 1) / i22;
        byte[] bArr11 = new byte[i22];
        int i24 = 1;
        while (i24 <= i23) {
            this.eszJ2B0a.update(bArr3, i14, i13);
            this.eszJ2B0a.update(bArr9, i14, length3);
            this.eszJ2B0a.doFinal(bArr11, i14);
            for (int i25 = i16; i25 < this.iterationCount; i25++) {
                this.eszJ2B0a.update(bArr11, i14, i22);
                this.eszJ2B0a.doFinal(bArr11, i14);
            }
            for (int i26 = i14; i26 != i21; i26++) {
                bArr10[i26] = bArr11[i26 % i22];
            }
            int i27 = i14;
            while (true) {
                int i28 = this.eLbhX59K;
                if (i27 == length3 / i28) {
                    break;
                }
                adjust(bArr9, i28 * i27, bArr10);
                i27++;
            }
            if (i24 == i23) {
                int i29 = i24 - 1;
                int i30 = this.aXYSYCVY;
                int i31 = i29 * i30;
                int i32 = i11 - (i29 * i30);
                i12 = 0;
                System.arraycopy(bArr11, 0, bArr4, i31, i32);
            } else {
                i12 = 0;
                System.arraycopy(bArr11, 0, bArr4, (i24 - 1) * this.aXYSYCVY, i22);
            }
            i24++;
            i14 = i12;
            i16 = 1;
        }
        return bArr4;
    }

    @Override // org.bouncycastle.crypto.RNKsLmd
    public org.bouncycastle.crypto.JQAVH generateDerivedMacParameters(int i10) {
        int i11 = i10 / 8;
        return new VX4rr(generateDerivedKey(3, i11), 0, i11);
    }

    @Override // org.bouncycastle.crypto.RNKsLmd
    public org.bouncycastle.crypto.JQAVH generateDerivedParameters(int i10) {
        int i11 = i10 / 8;
        return new VX4rr(generateDerivedKey(1, i11), 0, i11);
    }

    @Override // org.bouncycastle.crypto.RNKsLmd
    public org.bouncycastle.crypto.JQAVH generateDerivedParameters(int i10, int i11) {
        int i12 = i10 / 8;
        int i13 = i11 / 8;
        byte[] bArrGenerateDerivedKey = generateDerivedKey(1, i12);
        return new Db8eU7XV(new VX4rr(bArrGenerateDerivedKey, 0, i12), generateDerivedKey(2, i13), 0, i13);
    }
}
