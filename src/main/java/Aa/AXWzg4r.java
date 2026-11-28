package Aa;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class AXWzg4r {
    public int aXYSYCVY;
    public int[] eszJ2B0a = new int[9];

    public final void aXYSYCVY(int i10) {
        while (i10 > 1) {
            int i11 = i10 >> 1;
            if (!dUI84(i11, i10)) {
                return;
            }
            oZ7qYn(i10, i11);
            i10 = i11;
        }
    }

    public final boolean dUI84(int i10, int i11) {
        int[] iArr = this.eszJ2B0a;
        return iArr[i10] > iArr[i11];
    }

    public void eLbhX59K(int i10) {
        if (i10 == -1) {
            throw new IllegalArgumentException("The NO_VALUE (-1) cannot be added to the queue.");
        }
        int i11 = this.aXYSYCVY + 1;
        this.aXYSYCVY = i11;
        int[] iArr = this.eszJ2B0a;
        if (i11 == iArr.length) {
            this.eszJ2B0a = Arrays.copyOf(iArr, ((iArr.length - 1) * 2) + 1);
        }
        int[] iArr2 = this.eszJ2B0a;
        int i12 = this.aXYSYCVY;
        iArr2[i12] = i10;
        aXYSYCVY(i12);
    }

    public boolean eszJ2B0a() {
        return this.aXYSYCVY == 0;
    }

    public void ivfTYNl(int i10) {
        int i11 = 1;
        while (true) {
            int i12 = this.aXYSYCVY;
            if (i11 > i12) {
                return;
            }
            int[] iArr = this.eszJ2B0a;
            if (iArr[i11] == i10) {
                this.aXYSYCVY = i12 - 1;
                iArr[i11] = iArr[i12];
                aXYSYCVY(i11);
                osx7Pl0E(i11);
                return;
            }
            i11++;
        }
    }

    public final void oZ7qYn(int i10, int i11) {
        int[] iArr = this.eszJ2B0a;
        int i12 = iArr[i10];
        iArr[i10] = iArr[i11];
        iArr[i11] = i12;
    }

    public final void osx7Pl0E(int i10) {
        while (true) {
            int i11 = i10 << 1;
            int i12 = this.aXYSYCVY;
            if (i11 > i12) {
                return;
            }
            if (i11 < i12) {
                int i13 = i11 + 1;
                if (dUI84(i11, i13)) {
                    i11 = i13;
                }
            }
            if (!dUI84(i10, i11)) {
                return;
            }
            oZ7qYn(i10, i11);
            i10 = i11;
        }
    }

    public int zDWsfFRp() {
        int i10 = this.aXYSYCVY;
        if (i10 == 0) {
            return -1;
        }
        int[] iArr = this.eszJ2B0a;
        int i11 = iArr[1];
        iArr[1] = iArr[i10];
        iArr[i10] = 0;
        this.aXYSYCVY = i10 - 1;
        osx7Pl0E(1);
        return i11;
    }
}
