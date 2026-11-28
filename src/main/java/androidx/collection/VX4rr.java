package androidx.collection;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class VX4rr {
    public static final Object eszJ2B0a = new Object();

    public static final Object eLbhX59K(AL02fFI aL02fFI, int i10) {
        Object obj;
        Intrinsics.checkNotNullParameter(aL02fFI, "<this>");
        int iEszJ2B0a = z4fg5.MY3jR.eszJ2B0a(aL02fFI.vo5p9AUA, aL02fFI.zYD7SXW6, i10);
        if (iEszJ2B0a < 0 || (obj = aL02fFI.gmzPK[iEszJ2B0a]) == eszJ2B0a) {
            return null;
        }
        return obj;
    }

    public static final void zDWsfFRp(AL02fFI aL02fFI) {
        int i10 = aL02fFI.zYD7SXW6;
        int[] iArr = aL02fFI.vo5p9AUA;
        Object[] objArr = aL02fFI.gmzPK;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            Object obj = objArr[i12];
            if (obj != eszJ2B0a) {
                if (i12 != i11) {
                    iArr[i11] = iArr[i12];
                    objArr[i11] = obj;
                    objArr[i12] = null;
                }
                i11++;
            }
        }
        aL02fFI.njNibPNp = false;
        aL02fFI.zYD7SXW6 = i11;
    }
}
