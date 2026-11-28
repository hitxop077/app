package J7;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public static final MY3jR eszJ2B0a = new MY3jR();

    public final I7.MY3jR eszJ2B0a(SparseIntArray[] sparseIntArrayArr) {
        int i10;
        int i11;
        SparseIntArray sparseIntArray;
        int i12 = 0;
        if (sparseIntArrayArr == null || (sparseIntArray = sparseIntArrayArr[0]) == null) {
            i10 = 0;
            i11 = 0;
        } else {
            int size = sparseIntArray.size();
            i10 = 0;
            i11 = 0;
            String str = "";
            int i13 = 0;
            while (i12 < size) {
                int iKeyAt = sparseIntArray.keyAt(i12);
                int iValueAt = sparseIntArray.valueAt(i12);
                str = str + "Time:" + iKeyAt + ":Count:" + iValueAt + "\n";
                i13 += iValueAt;
                F7.MY3jR mY3jR = F7.MY3jR.eszJ2B0a;
                if (iKeyAt > mY3jR.eszJ2B0a()) {
                    i11 += iValueAt;
                }
                if (iKeyAt > mY3jR.aXYSYCVY()) {
                    i10 += iValueAt;
                }
                i12++;
            }
            i12 = i13;
        }
        return new I7.MY3jR(i12, i10, i11);
    }
}
