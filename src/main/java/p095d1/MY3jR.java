package p095d1;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class MY3jR implements Cloneable {
    public int[] njNibPNp;
    public int vo5p9AUA;

    public MY3jR() {
        this.vo5p9AUA = 0;
        this.njNibPNp = new int[1];
    }

    public static int[] jAM6dcNA(int i10) {
        return new int[(i10 + 31) / 32];
    }

    public void aXYSYCVY(MY3jR mY3jR) {
        int i10 = mY3jR.vo5p9AUA;
        osx7Pl0E(this.vo5p9AUA + i10);
        for (int i11 = 0; i11 < i10; i11++) {
            eszJ2B0a(mY3jR.oZ7qYn(i11));
        }
    }

    public void bsO5Vo(int i10, byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            int i14 = 0;
            for (int i15 = 0; i15 < 8; i15++) {
                if (oZ7qYn(i10)) {
                    i14 |= 1 << (7 - i15);
                }
                i10++;
            }
            bArr[i11 + i13] = (byte) i14;
        }
    }

    public void eLbhX59K(int i10, int i11) {
        if (i11 < 0 || i11 > 32) {
            throw new IllegalArgumentException("Num bits must be between 0 and 32");
        }
        osx7Pl0E(this.vo5p9AUA + i11);
        while (i11 > 0) {
            boolean z10 = true;
            if (((i10 >> (i11 - 1)) & 1) != 1) {
                z10 = false;
            }
            eszJ2B0a(z10);
            i11--;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.vo5p9AUA == mY3jR.vo5p9AUA && Arrays.equals(this.njNibPNp, mY3jR.njNibPNp);
    }

    public void eszJ2B0a(boolean z10) {
        osx7Pl0E(this.vo5p9AUA + 1);
        if (z10) {
            int[] iArr = this.njNibPNp;
            int i10 = this.vo5p9AUA;
            int i11 = i10 / 32;
            iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
        }
        this.vo5p9AUA++;
    }

    public int hashCode() {
        return (this.vo5p9AUA * 31) + Arrays.hashCode(this.njNibPNp);
    }

    /* JADX INFO: renamed from: ivfTYNl, reason: merged with bridge method [inline-methods] */
    public MY3jR clone() {
        return new MY3jR((int[]) this.njNibPNp.clone(), this.vo5p9AUA);
    }

    public int mTWLV() {
        return (this.vo5p9AUA + 7) / 8;
    }

    public void n84TFkA9(int i10, int i11) {
        this.njNibPNp[i10 / 32] = i11;
    }

    public boolean oZ7qYn(int i10) {
        return ((1 << (i10 & 31)) & this.njNibPNp[i10 / 32]) != 0;
    }

    public final void osx7Pl0E(int i10) {
        if (i10 > (this.njNibPNp.length << 5)) {
            int[] iArrJAM6dcNA = jAM6dcNA(i10);
            int[] iArr = this.njNibPNp;
            System.arraycopy(iArr, 0, iArrJAM6dcNA, 0, iArr.length);
            this.njNibPNp = iArrJAM6dcNA;
        }
    }

    public void oyaOvpOs(int i10) {
        int[] iArr = this.njNibPNp;
        int i11 = i10 / 32;
        iArr[i11] = (1 << (i10 & 31)) | iArr[i11];
    }

    public boolean rJCQt16(int i10, int i11, boolean z10) {
        if (i11 < i10 || i10 < 0 || i11 > this.vo5p9AUA) {
            throw new IllegalArgumentException();
        }
        if (i11 == i10) {
            return true;
        }
        int i12 = i11 - 1;
        int i13 = i10 / 32;
        int i14 = i12 / 32;
        int i15 = i13;
        while (i15 <= i14) {
            int i16 = (2 << (i15 >= i14 ? 31 & i12 : 31)) - (1 << (i15 > i13 ? 0 : i10 & 31));
            int i17 = this.njNibPNp[i15] & i16;
            if (!z10) {
                i16 = 0;
            }
            if (i17 != i16) {
                return false;
            }
            i15++;
        }
        return true;
    }

    public int[] rjljd6i() {
        return this.njNibPNp;
    }

    public void rtsRj() {
        int[] iArr = new int[this.njNibPNp.length];
        int i10 = (this.vo5p9AUA - 1) / 32;
        int i11 = i10 + 1;
        for (int i12 = 0; i12 < i11; i12++) {
            long j10 = this.njNibPNp[i12];
            long j11 = ((j10 & 1431655765) << 1) | ((j10 >> 1) & 1431655765);
            long j12 = ((j11 & 858993459) << 2) | ((j11 >> 2) & 858993459);
            long j13 = ((j12 & 252645135) << 4) | ((j12 >> 4) & 252645135);
            long j14 = ((j13 & 16711935) << 8) | ((j13 >> 8) & 16711935);
            iArr[i10 - i12] = (int) (((j14 & 65535) << 16) | ((j14 >> 16) & 65535));
        }
        int i13 = this.vo5p9AUA;
        int i14 = i11 << 5;
        if (i13 != i14) {
            int i15 = i14 - i13;
            int i16 = iArr[0] >>> i15;
            for (int i17 = 1; i17 < i11; i17++) {
                int i18 = iArr[i17];
                iArr[i17 - 1] = i16 | (i18 << (32 - i15));
                i16 = i18 >>> i15;
            }
            iArr[i10] = i16;
        }
        this.njNibPNp = iArr;
    }

    public void sMxPLer(MY3jR mY3jR) {
        if (this.vo5p9AUA != mY3jR.vo5p9AUA) {
            throw new IllegalArgumentException("Sizes don't match");
        }
        int i10 = 0;
        while (true) {
            int[] iArr = this.njNibPNp;
            if (i10 >= iArr.length) {
                return;
            }
            iArr[i10] = iArr[i10] ^ mY3jR.njNibPNp[i10];
            i10++;
        }
    }

    public String toString() {
        int i10 = this.vo5p9AUA;
        StringBuilder sb2 = new StringBuilder(i10 + (i10 / 8) + 1);
        for (int i11 = 0; i11 < this.vo5p9AUA; i11++) {
            if ((i11 & 7) == 0) {
                sb2.append(' ');
            }
            sb2.append(oZ7qYn(i11) ? 'X' : '.');
        }
        return sb2.toString();
    }

    public int uTIfLNK0(int i10) {
        int i11 = this.vo5p9AUA;
        if (i10 >= i11) {
            return i11;
        }
        int i12 = i10 / 32;
        int i13 = (~((1 << (i10 & 31)) - 1)) & (~this.njNibPNp[i12]);
        while (i13 == 0) {
            i12++;
            int[] iArr = this.njNibPNp;
            if (i12 == iArr.length) {
                return this.vo5p9AUA;
            }
            i13 = ~iArr[i12];
        }
        int iNumberOfTrailingZeros = (i12 << 5) + Integer.numberOfTrailingZeros(i13);
        int i14 = this.vo5p9AUA;
        return iNumberOfTrailingZeros > i14 ? i14 : iNumberOfTrailingZeros;
    }

    public int uYRSwDm() {
        return this.vo5p9AUA;
    }

    public void zDWsfFRp() {
        int length = this.njNibPNp.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.njNibPNp[i10] = 0;
        }
    }

    public int zPJpxWz(int i10) {
        int i11 = this.vo5p9AUA;
        if (i10 >= i11) {
            return i11;
        }
        int i12 = i10 / 32;
        int i13 = (~((1 << (i10 & 31)) - 1)) & this.njNibPNp[i12];
        while (i13 == 0) {
            i12++;
            int[] iArr = this.njNibPNp;
            if (i12 == iArr.length) {
                return this.vo5p9AUA;
            }
            i13 = iArr[i12];
        }
        int iNumberOfTrailingZeros = (i12 << 5) + Integer.numberOfTrailingZeros(i13);
        int i14 = this.vo5p9AUA;
        return iNumberOfTrailingZeros > i14 ? i14 : iNumberOfTrailingZeros;
    }

    public MY3jR(int i10) {
        this.vo5p9AUA = i10;
        this.njNibPNp = jAM6dcNA(i10);
    }

    public MY3jR(int[] iArr, int i10) {
        this.njNibPNp = iArr;
        this.vo5p9AUA = i10;
    }
}
