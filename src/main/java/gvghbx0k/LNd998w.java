package gvghbx0k;

import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w {
    public final int[] aXYSYCVY;
    public final float[] eszJ2B0a;

    public LNd998w(float[] fArr, int[] iArr) {
        this.eszJ2B0a = fArr;
        this.aXYSYCVY = iArr;
    }

    public LNd998w aXYSYCVY(float[] fArr) {
        int[] iArr = new int[fArr.length];
        for (int i10 = 0; i10 < fArr.length; i10++) {
            iArr[i10] = eLbhX59K(fArr[i10]);
        }
        return new LNd998w(fArr, iArr);
    }

    public void dUI84(LNd998w lNd998w, LNd998w lNd998w2, float f10) {
        int[] iArr;
        if (lNd998w.equals(lNd998w2)) {
            eszJ2B0a(lNd998w);
            return;
        }
        if (f10 <= 0.0f) {
            eszJ2B0a(lNd998w);
            return;
        }
        if (f10 >= 1.0f) {
            eszJ2B0a(lNd998w2);
            return;
        }
        if (lNd998w.aXYSYCVY.length != lNd998w2.aXYSYCVY.length) {
            throw new IllegalArgumentException("Cannot interpolate between gradients. Lengths vary (" + lNd998w.aXYSYCVY.length + " vs " + lNd998w2.aXYSYCVY.length + ")");
        }
        int i10 = 0;
        while (true) {
            iArr = lNd998w.aXYSYCVY;
            if (i10 >= iArr.length) {
                break;
            }
            this.eszJ2B0a[i10] = j05nfv3.Lx1jI.rjljd6i(lNd998w.eszJ2B0a[i10], lNd998w2.eszJ2B0a[i10], f10);
            this.aXYSYCVY[i10] = j05nfv3.LNd998w.eLbhX59K(f10, lNd998w.aXYSYCVY[i10], lNd998w2.aXYSYCVY[i10]);
            i10++;
        }
        int length = iArr.length;
        while (true) {
            float[] fArr = this.eszJ2B0a;
            if (length >= fArr.length) {
                return;
            }
            int[] iArr2 = lNd998w.aXYSYCVY;
            fArr[length] = fArr[iArr2.length - 1];
            int[] iArr3 = this.aXYSYCVY;
            iArr3[length] = iArr3[iArr2.length - 1];
            length++;
        }
    }

    public final int eLbhX59K(float f10) {
        int iBinarySearch = Arrays.binarySearch(this.eszJ2B0a, f10);
        if (iBinarySearch >= 0) {
            return this.aXYSYCVY[iBinarySearch];
        }
        int i10 = -(iBinarySearch + 1);
        if (i10 == 0) {
            return this.aXYSYCVY[0];
        }
        int[] iArr = this.aXYSYCVY;
        if (i10 == iArr.length - 1) {
            return iArr[iArr.length - 1];
        }
        float[] fArr = this.eszJ2B0a;
        int i11 = i10 - 1;
        float f11 = fArr[i11];
        return j05nfv3.LNd998w.eLbhX59K((f10 - f11) / (fArr[i10] - f11), iArr[i11], iArr[i10]);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            LNd998w lNd998w = (LNd998w) obj;
            if (Arrays.equals(this.eszJ2B0a, lNd998w.eszJ2B0a) && Arrays.equals(this.aXYSYCVY, lNd998w.aXYSYCVY)) {
                return true;
            }
        }
        return false;
    }

    public final void eszJ2B0a(LNd998w lNd998w) {
        int i10 = 0;
        while (true) {
            int[] iArr = lNd998w.aXYSYCVY;
            if (i10 >= iArr.length) {
                return;
            }
            this.eszJ2B0a[i10] = lNd998w.eszJ2B0a[i10];
            this.aXYSYCVY[i10] = iArr[i10];
            i10++;
        }
    }

    public int hashCode() {
        return (Arrays.hashCode(this.eszJ2B0a) * 31) + Arrays.hashCode(this.aXYSYCVY);
    }

    public float[] ivfTYNl() {
        return this.eszJ2B0a;
    }

    public int osx7Pl0E() {
        return this.aXYSYCVY.length;
    }

    public int[] zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
