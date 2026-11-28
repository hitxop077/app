package androidx.paging;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa {
    public static final SFMiYa eszJ2B0a = new SFMiYa();

    public final void aXYSYCVY(androidx.recyclerview.widget.NUIvmoc callback, EY5bX oldList, EY5bX newList) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        int iMax = Math.max(oldList.eLbhX59K(), newList.eLbhX59K());
        int iMin = Math.min(oldList.eLbhX59K() + oldList.eszJ2B0a(), newList.eLbhX59K() + newList.eszJ2B0a());
        int i10 = iMin - iMax;
        if (i10 > 0) {
            callback.aXYSYCVY(iMax, i10);
            callback.eszJ2B0a(iMax, i10);
        }
        int iMin2 = Math.min(iMax, iMin);
        int iMax2 = Math.max(iMax, iMin);
        eszJ2B0a(callback, iMin2, iMax2, RangesKt.coerceAtMost(oldList.eLbhX59K(), newList.aXYSYCVY()), RangesKt.coerceAtMost(oldList.eLbhX59K() + oldList.eszJ2B0a(), newList.aXYSYCVY()), VVpVRy.ITEM_TO_PLACEHOLDER);
        eszJ2B0a(callback, iMin2, iMax2, RangesKt.coerceAtMost(newList.eLbhX59K(), oldList.aXYSYCVY()), RangesKt.coerceAtMost(newList.eLbhX59K() + newList.eszJ2B0a(), oldList.aXYSYCVY()), VVpVRy.PLACEHOLDER_TO_ITEM);
        int iAXYSYCVY = newList.aXYSYCVY() - oldList.aXYSYCVY();
        if (iAXYSYCVY > 0) {
            callback.eszJ2B0a(oldList.aXYSYCVY(), iAXYSYCVY);
        } else if (iAXYSYCVY < 0) {
            callback.aXYSYCVY(oldList.aXYSYCVY() + iAXYSYCVY, -iAXYSYCVY);
        }
    }

    public final void eszJ2B0a(androidx.recyclerview.widget.NUIvmoc nUIvmoc, int i10, int i11, int i12, int i13, Object obj) {
        int i14 = i10 - i12;
        if (i14 > 0) {
            nUIvmoc.eLbhX59K(i12, i14, obj);
        }
        int i15 = i13 - i11;
        if (i15 > 0) {
            nUIvmoc.eLbhX59K(i11, i15, obj);
        }
    }
}
