package p119dr;

import kotlin.jvm.internal.Intrinsics;
import p090cr.BgOcqi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class W7Cnq5 {
    public static final int aXYSYCVY(BgOcqi bgOcqi, int i10) {
        Intrinsics.checkNotNullParameter(bgOcqi, "<this>");
        int iEszJ2B0a = eszJ2B0a(bgOcqi.getDirectory$okio(), i10 + 1, 0, bgOcqi.getSegments$okio().length);
        return iEszJ2B0a >= 0 ? iEszJ2B0a : ~iEszJ2B0a;
    }

    public static final int eszJ2B0a(int[] iArr, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i13 = i12 - 1;
        while (i11 <= i13) {
            int i14 = (i11 + i13) >>> 1;
            int i15 = iArr[i14];
            if (i15 < i10) {
                i11 = i14 + 1;
            } else {
                if (i15 <= i10) {
                    return i14;
                }
                i13 = i14 - 1;
            }
        }
        return (-i11) - 1;
    }
}
