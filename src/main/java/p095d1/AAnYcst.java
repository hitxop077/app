package p095d1;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst implements Cloneable {
    public final int gmzPK;
    public final int njNibPNp;
    public final int vo5p9AUA;
    public final int[] zYD7SXW6;

    public AAnYcst(int i10) {
        this(i10, i10);
    }

    public void aXYSYCVY() {
        int length = this.zYD7SXW6.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.zYD7SXW6[i10] = 0;
        }
    }

    /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
    public AAnYcst clone() {
        return new AAnYcst(this.njNibPNp, this.vo5p9AUA, this.gmzPK, (int[]) this.zYD7SXW6.clone());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AAnYcst)) {
            return false;
        }
        AAnYcst aAnYcst = (AAnYcst) obj;
        return this.njNibPNp == aAnYcst.njNibPNp && this.vo5p9AUA == aAnYcst.vo5p9AUA && this.gmzPK == aAnYcst.gmzPK && Arrays.equals(this.zYD7SXW6, aAnYcst.zYD7SXW6);
    }

    public final String eszJ2B0a(String str, String str2, String str3) {
        StringBuilder sb2 = new StringBuilder(this.vo5p9AUA * (this.njNibPNp + 1));
        for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
            for (int i11 = 0; i11 < this.njNibPNp; i11++) {
                sb2.append(ivfTYNl(i11, i10) ? str : str2);
            }
            sb2.append(str3);
        }
        return sb2.toString();
    }

    public int hashCode() {
        int i10 = this.njNibPNp;
        return (((((((i10 * 31) + i10) * 31) + this.vo5p9AUA) * 31) + this.gmzPK) * 31) + Arrays.hashCode(this.zYD7SXW6);
    }

    public boolean ivfTYNl(int i10, int i11) {
        return ((this.zYD7SXW6[(i11 * this.gmzPK) + (i10 / 32)] >>> (i10 & 31)) & 1) != 0;
    }

    public void jAM6dcNA(int i10, int i11, int i12, int i13) {
        if (i11 < 0 || i10 < 0) {
            throw new IllegalArgumentException("Left and top must be nonnegative");
        }
        if (i13 <= 0 || i12 <= 0) {
            throw new IllegalArgumentException("Height and width must be at least 1");
        }
        int i14 = i12 + i10;
        int i15 = i13 + i11;
        if (i15 > this.vo5p9AUA || i14 > this.njNibPNp) {
            throw new IllegalArgumentException("The region must fit inside the matrix");
        }
        while (i11 < i15) {
            int i16 = this.gmzPK * i11;
            for (int i17 = i10; i17 < i14; i17++) {
                int[] iArr = this.zYD7SXW6;
                int i18 = (i17 / 32) + i16;
                iArr[i18] = iArr[i18] | (1 << (i17 & 31));
            }
            i11++;
        }
    }

    public void mTWLV() {
        int iUYRSwDm = uYRSwDm();
        int iRjljd6i = rjljd6i();
        MY3jR mY3jR = new MY3jR(iUYRSwDm);
        MY3jR mY3jR2 = new MY3jR(iUYRSwDm);
        for (int i10 = 0; i10 < (iRjljd6i + 1) / 2; i10++) {
            mY3jR = zPJpxWz(i10, mY3jR);
            int i11 = (iRjljd6i - 1) - i10;
            mY3jR2 = zPJpxWz(i11, mY3jR2);
            mY3jR.rtsRj();
            mY3jR2.rtsRj();
            rtsRj(i10, mY3jR2);
            rtsRj(i11, mY3jR);
        }
    }

    public int[] oZ7qYn() {
        int i10 = this.njNibPNp;
        int i11 = this.vo5p9AUA;
        int i12 = -1;
        int i13 = -1;
        for (int i14 = 0; i14 < this.vo5p9AUA; i14++) {
            int i15 = 0;
            while (true) {
                int i16 = this.gmzPK;
                if (i15 < i16) {
                    int i17 = this.zYD7SXW6[(i16 * i14) + i15];
                    if (i17 != 0) {
                        if (i14 < i11) {
                            i11 = i14;
                        }
                        if (i14 > i13) {
                            i13 = i14;
                        }
                        int i18 = i15 << 5;
                        if (i18 < i10) {
                            int i19 = 0;
                            while ((i17 << (31 - i19)) == 0) {
                                i19++;
                            }
                            int i20 = i19 + i18;
                            if (i20 < i10) {
                                i10 = i20;
                            }
                        }
                        if (i18 + 31 > i12) {
                            int i21 = 31;
                            while ((i17 >>> i21) == 0) {
                                i21--;
                            }
                            int i22 = i18 + i21;
                            if (i22 > i12) {
                                i12 = i22;
                            }
                        }
                    }
                    i15++;
                }
            }
        }
        if (i12 < i10 || i13 < i11) {
            return null;
        }
        return new int[]{i10, i11, (i12 - i10) + 1, (i13 - i11) + 1};
    }

    public int[] osx7Pl0E() {
        int length = this.zYD7SXW6.length - 1;
        while (length >= 0 && this.zYD7SXW6[length] == 0) {
            length--;
        }
        if (length < 0) {
            return null;
        }
        int i10 = this.gmzPK;
        int i11 = length / i10;
        int i12 = (length % i10) << 5;
        int i13 = 31;
        while ((this.zYD7SXW6[length] >>> i13) == 0) {
            i13--;
        }
        return new int[]{i12 + i13, i11};
    }

    public String oyaOvpOs(String str, String str2) {
        return eszJ2B0a(str, str2, "\n");
    }

    public void rJCQt16(int i10, int i11) {
        int i12 = (i11 * this.gmzPK) + (i10 / 32);
        int[] iArr = this.zYD7SXW6;
        iArr[i12] = (1 << (i10 & 31)) | iArr[i12];
    }

    public int rjljd6i() {
        return this.vo5p9AUA;
    }

    public void rtsRj(int i10, MY3jR mY3jR) {
        int[] iArrRjljd6i = mY3jR.rjljd6i();
        int[] iArr = this.zYD7SXW6;
        int i11 = this.gmzPK;
        System.arraycopy(iArrRjljd6i, 0, iArr, i10 * i11, i11);
    }

    public String toString() {
        return oyaOvpOs("X ", "  ");
    }

    public int[] uTIfLNK0() {
        int[] iArr;
        int i10 = 0;
        int i11 = 0;
        while (true) {
            iArr = this.zYD7SXW6;
            if (i11 >= iArr.length || iArr[i11] != 0) {
                break;
            }
            i11++;
        }
        if (i11 == iArr.length) {
            return null;
        }
        int i12 = this.gmzPK;
        int i13 = i11 / i12;
        int i14 = (i11 % i12) << 5;
        while ((iArr[i11] << (31 - i10)) == 0) {
            i10++;
        }
        return new int[]{i14 + i10, i13};
    }

    public int uYRSwDm() {
        return this.njNibPNp;
    }

    public void zDWsfFRp(int i10, int i11) {
        int i12 = (i11 * this.gmzPK) + (i10 / 32);
        int[] iArr = this.zYD7SXW6;
        iArr[i12] = (1 << (i10 & 31)) ^ iArr[i12];
    }

    public MY3jR zPJpxWz(int i10, MY3jR mY3jR) {
        if (mY3jR == null || mY3jR.uYRSwDm() < this.njNibPNp) {
            mY3jR = new MY3jR(this.njNibPNp);
        } else {
            mY3jR.zDWsfFRp();
        }
        int i11 = i10 * this.gmzPK;
        for (int i12 = 0; i12 < this.gmzPK; i12++) {
            mY3jR.n84TFkA9(i12 << 5, this.zYD7SXW6[i11 + i12]);
        }
        return mY3jR;
    }

    public AAnYcst(int i10, int i11) {
        if (i10 <= 0 || i11 <= 0) {
            throw new IllegalArgumentException("Both dimensions must be greater than 0");
        }
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        int i12 = (i10 + 31) / 32;
        this.gmzPK = i12;
        this.zYD7SXW6 = new int[i12 * i11];
    }

    public AAnYcst(int i10, int i11, int i12, int[] iArr) {
        this.njNibPNp = i10;
        this.vo5p9AUA = i11;
        this.gmzPK = i12;
        this.zYD7SXW6 = iArr;
    }
}
