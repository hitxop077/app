package p123e0;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class XbU7b {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public int aXYSYCVY;
        public int eLbhX59K;
        public int eszJ2B0a;

        public MY3jR(int i10, int i11, int i12) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = i11;
            this.eLbhX59K = i12;
        }

        public int aXYSYCVY() {
            return this.eLbhX59K;
        }

        public int eLbhX59K() {
            return this.aXYSYCVY;
        }

        public MY3jR eszJ2B0a(MY3jR mY3jR) {
            return new MY3jR(this.eszJ2B0a - mY3jR.zDWsfFRp(), this.aXYSYCVY - mY3jR.eLbhX59K(), this.eLbhX59K - mY3jR.aXYSYCVY());
        }

        public int zDWsfFRp() {
            return this.eszJ2B0a;
        }
    }

    public static MY3jR eszJ2B0a(SparseIntArray[] sparseIntArrayArr) {
        int i10;
        int i11;
        SparseIntArray sparseIntArray;
        int i12 = 0;
        if (sparseIntArrayArr == null || (sparseIntArray = sparseIntArrayArr[0]) == null) {
            i10 = 0;
            i11 = 0;
        } else {
            int i13 = 0;
            i10 = 0;
            i11 = 0;
            while (i12 < sparseIntArray.size()) {
                int iKeyAt = sparseIntArray.keyAt(i12);
                int iValueAt = sparseIntArray.valueAt(i12);
                i13 += iValueAt;
                if (iKeyAt > 700) {
                    i11 += iValueAt;
                }
                if (iKeyAt > 16) {
                    i10 += iValueAt;
                }
                i12++;
            }
            i12 = i13;
        }
        return new MY3jR(i12, i10, i11);
    }
}
