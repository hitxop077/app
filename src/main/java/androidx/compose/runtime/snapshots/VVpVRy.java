package androidx.compose.runtime.snapshots;

import kotlin.collections.ArraysKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class VVpVRy {
    public int[] aXYSYCVY = new int[16];
    public int[] eLbhX59K = new int[16];
    public int eszJ2B0a;
    public int ivfTYNl;
    public int[] zDWsfFRp;

    public VVpVRy() {
        int[] iArr = new int[16];
        int i10 = 0;
        while (i10 < 16) {
            int i11 = i10 + 1;
            iArr[i10] = i11;
            i10 = i11;
        }
        this.zDWsfFRp = iArr;
    }

    public final int aXYSYCVY() {
        int length = this.zDWsfFRp.length;
        if (this.ivfTYNl >= length) {
            int i10 = length * 2;
            int[] iArr = new int[i10];
            int i11 = 0;
            while (i11 < i10) {
                int i12 = i11 + 1;
                iArr[i11] = i12;
                i11 = i12;
            }
            ArraysKt.copyInto$default(this.zDWsfFRp, iArr, 0, 0, 0, 14, (Object) null);
            this.zDWsfFRp = iArr;
        }
        int i13 = this.ivfTYNl;
        this.ivfTYNl = this.zDWsfFRp[i13];
        return i13;
    }

    public final void dUI84(int i10) {
        int i11;
        int[] iArr = this.aXYSYCVY;
        int i12 = this.eszJ2B0a >> 1;
        while (i10 < i12) {
            int i13 = (i10 + 1) << 1;
            int i14 = i13 - 1;
            if (i13 >= this.eszJ2B0a || (i11 = iArr[i13]) >= iArr[i14]) {
                if (iArr[i14] >= iArr[i10]) {
                    return;
                }
                rjljd6i(i14, i10);
                i10 = i14;
            } else {
                if (i11 >= iArr[i10]) {
                    return;
                }
                rjljd6i(i13, i10);
                i10 = i13;
            }
        }
    }

    public final void eLbhX59K(int i10) {
        int[] iArr = this.aXYSYCVY;
        int length = iArr.length;
        if (i10 <= length) {
            return;
        }
        int i11 = length * 2;
        int[] iArr2 = new int[i11];
        int[] iArr3 = new int[i11];
        ArraysKt.copyInto$default(iArr, iArr2, 0, 0, 0, 14, (Object) null);
        ArraysKt.copyInto$default(this.eLbhX59K, iArr3, 0, 0, 0, 14, (Object) null);
        this.aXYSYCVY = iArr2;
        this.eLbhX59K = iArr3;
    }

    public final int eszJ2B0a(int i10) {
        eLbhX59K(this.eszJ2B0a + 1);
        int i11 = this.eszJ2B0a;
        this.eszJ2B0a = i11 + 1;
        int iAXYSYCVY = aXYSYCVY();
        this.aXYSYCVY[i11] = i10;
        this.eLbhX59K[i11] = iAXYSYCVY;
        this.zDWsfFRp[iAXYSYCVY] = i11;
        oZ7qYn(i11);
        return iAXYSYCVY;
    }

    public final int ivfTYNl(int i10) {
        return this.eszJ2B0a > 0 ? this.aXYSYCVY[0] : i10;
    }

    public final void oZ7qYn(int i10) {
        int[] iArr = this.aXYSYCVY;
        int i11 = iArr[i10];
        while (i10 > 0) {
            int i12 = ((i10 + 1) >> 1) - 1;
            if (iArr[i12] <= i11) {
                return;
            }
            rjljd6i(i12, i10);
            i10 = i12;
        }
    }

    public final void osx7Pl0E(int i10) {
        int i11 = this.zDWsfFRp[i10];
        rjljd6i(i11, this.eszJ2B0a - 1);
        this.eszJ2B0a--;
        oZ7qYn(i11);
        dUI84(i11);
        zDWsfFRp(i10);
    }

    public final void rjljd6i(int i10, int i11) {
        int[] iArr = this.aXYSYCVY;
        int[] iArr2 = this.eLbhX59K;
        int[] iArr3 = this.zDWsfFRp;
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
        int i13 = iArr2[i10];
        iArr2[i10] = iArr2[i11];
        iArr2[i11] = i13;
        iArr3[iArr2[i10]] = i10;
        iArr3[iArr2[i11]] = i11;
    }

    public final void zDWsfFRp(int i10) {
        this.zDWsfFRp[i10] = this.ivfTYNl;
        this.ivfTYNl = i10;
    }
}
