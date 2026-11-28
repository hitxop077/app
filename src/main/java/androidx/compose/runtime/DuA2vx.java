package androidx.compose.runtime;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class DuA2vx {
    public static final int aNB31q(int[] iArr, int i10) {
        return iArr[i10 * 5];
    }

    public static final void akPTh9t(int[] iArr, int i10, int i11) {
        Gyx10a.sVizei(i11 >= 0 && i11 < 67108863);
        int i12 = (i10 * 5) + 1;
        iArr[i12] = i11 | (iArr[i12] & (-67108864));
    }

    public static final void bzHsCEa(int[] iArr, int i10, boolean z10) {
        int i11 = (i10 * 5) + 1;
        if (z10) {
            iArr[i11] = iArr[i11] | 67108864;
        } else {
            iArr[i11] = iArr[i11] & (-67108865);
        }
    }

    public static final int ceTXybVl(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 3];
    }

    public static final boolean d3penA(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 268435456) != 0;
    }

    public static final int egsKh(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 1];
    }

    public static final boolean f4bPf(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 134217728) != 0;
    }

    public static final int fIz14cTt(ArrayList arrayList, int i10, int i11) {
        int iYiLiUsMh = yiLiUsMh(arrayList, i10, i11);
        return iYiLiUsMh >= 0 ? iYiLiUsMh : -(iYiLiUsMh + 1);
    }

    public static final int fk0tr(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 4];
    }

    public static final int gA0EO(int i10) {
        switch (i10) {
            case 0:
                return 0;
            case 1:
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 1;
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static final int gOqrBax(int[] iArr, int i10) {
        int i11 = i10 * 5;
        return iArr[i11 + 4] + gA0EO(iArr[i11 + 1] >> 28);
    }

    public static final int hOK23P5(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 2];
    }

    public static final void jNLC3lHE(int[] iArr, int i10, int i11) {
        iArr[(i10 * 5) + 4] = i11;
    }

    public static final boolean jdF33N(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 67108864) != 0;
    }

    public static final void kOOHmYh(int[] iArr, int i10, int i11) {
        Gyx10a.sVizei(i11 >= 0);
        iArr[(i10 * 5) + 3] = i11;
    }

    public static final int m7KrVcu(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 4];
    }

    public static final boolean myMyVU(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 536870912) != 0;
    }

    public static final int nyeBEo(int[] iArr, int i10) {
        int i11 = i10 * 5;
        return i11 >= iArr.length ? iArr.length : iArr[i11 + 4] + gA0EO(iArr[i11 + 1] >> 29);
    }

    public static final void oqgjooY(int[] iArr, int i10, int i11) {
        iArr[(i10 * 5) + 2] = i11;
    }

    public static final int rrOpSI(int[] iArr, int i10) {
        int i11 = i10 * 5;
        return iArr[i11 + 4] + gA0EO(iArr[i11 + 1] >> 30);
    }

    public static final int sVizei(int[] iArr, int i10) {
        return iArr[(i10 * 5) + 1] & 67108863;
    }

    public static final void sgXstV(int[] iArr, int i10, int i11, boolean z10, boolean z11, boolean z12, int i12, int i13) {
        int i14 = z10 ? 1073741824 : 0;
        int i15 = z11 ? 536870912 : 0;
        int i16 = z12 ? 268435456 : 0;
        int i17 = i10 * 5;
        iArr[i17] = i11;
        iArr[i17 + 1] = i14 | i15 | i16;
        iArr[i17 + 2] = i12;
        iArr[i17 + 3] = 0;
        iArr[i17 + 4] = i13;
    }

    public static final void wZvYQ(int[] iArr, int i10, boolean z10) {
        int i11 = (i10 * 5) + 1;
        if (z10) {
            iArr[i11] = iArr[i11] | 134217728;
        } else {
            iArr[i11] = iArr[i11] & (-134217729);
        }
    }

    public static final boolean wtGiK9b(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 201326592) != 0;
    }

    public static final boolean ydGaB1bU(int[] iArr, int i10) {
        return (iArr[(i10 * 5) + 1] & 1073741824) != 0;
    }

    public static final int yiLiUsMh(ArrayList arrayList, int i10, int i11) {
        int size = arrayList.size() - 1;
        int i12 = 0;
        while (i12 <= size) {
            int i13 = (i12 + size) >>> 1;
            int iEszJ2B0a = ((LNd998w) arrayList.get(i13)).eszJ2B0a();
            if (iEszJ2B0a < 0) {
                iEszJ2B0a += i11;
            }
            int iCompare = Intrinsics.compare(iEszJ2B0a, i10);
            if (iCompare < 0) {
                i12 = i13 + 1;
            } else {
                if (iCompare <= 0) {
                    return i13;
                }
                size = i13 - 1;
            }
        }
        return -(i12 + 1);
    }

    public static final LNd998w z3luKc(ArrayList arrayList, int i10, int i11) {
        int iYiLiUsMh = yiLiUsMh(arrayList, i10, i11);
        if (iYiLiUsMh >= 0) {
            return (LNd998w) arrayList.get(iYiLiUsMh);
        }
        return null;
    }
}
