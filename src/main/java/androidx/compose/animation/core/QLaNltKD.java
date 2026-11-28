package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class QLaNltKD {
    public static /* synthetic */ int aXYSYCVY(androidx.collection.VVpVRy vVpVRy, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 2) != 0) {
            i11 = 0;
        }
        if ((i13 & 4) != 0) {
            i12 = vVpVRy.aXYSYCVY();
        }
        return eszJ2B0a(vVpVRy, i10, i11, i12);
    }

    public static final int eszJ2B0a(androidx.collection.VVpVRy vVpVRy, int i10, int i11, int i12) {
        if (!(i11 <= i12)) {
            AL02fFI.eszJ2B0a("fromIndex(" + i11 + ") > toIndex(" + i12 + ')');
        }
        if (i11 < 0) {
            throw new IndexOutOfBoundsException("Index out of range: " + i11);
        }
        if (i12 > vVpVRy.aXYSYCVY()) {
            throw new IndexOutOfBoundsException("Index out of range: " + i12);
        }
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int iEszJ2B0a = vVpVRy.eszJ2B0a(i14);
            if (iEszJ2B0a < i10) {
                i11 = i14 + 1;
            } else {
                if (iEszJ2B0a <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return -(i11 + 1);
    }
}
