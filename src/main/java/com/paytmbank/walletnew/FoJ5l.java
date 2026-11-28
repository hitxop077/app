package com.paytmbank.walletnew;

import android.text.Layout;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class FoJ5l {
    public static final Sh1NeVwP aXYSYCVY(Layout layout, int i10) {
        if (i10 < 0 || i10 >= layout.getLineCount()) {
            return null;
        }
        boolean z10 = layout.getParagraphDirection(i10) == 1;
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i10);
        if (Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_RIGHT")) {
            return Sh1NeVwP.RIGHT;
        }
        if (Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_LEFT")) {
            return Sh1NeVwP.LEFT;
        }
        if (Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_CENTER")) {
            return Sh1NeVwP.CENTER;
        }
        if (z10 && Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_NORMAL")) {
            return Sh1NeVwP.LEFT;
        }
        if (z10 && Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_OPPOSITE")) {
            return Sh1NeVwP.RIGHT;
        }
        return Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_NORMAL") ? Sh1NeVwP.RIGHT : Sh1NeVwP.LEFT;
    }

    public static final Sh1NeVwP eLbhX59K(Layout layout) {
        if (layout.getLineCount() == 0) {
            return Sh1NeVwP.LEFT;
        }
        IntRange intRangeUntil = RangesKt.until(0, layout.getLineCount());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (it2.hasNext()) {
            Sh1NeVwP sh1NeVwPAXYSYCVY = aXYSYCVY(layout, ((IntIterator) it2).nextInt());
            if (sh1NeVwPAXYSYCVY != null) {
                arrayList.add(sh1NeVwPAXYSYCVY);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        if (listDistinct.size() > 1) {
            return Sh1NeVwP.MIXED;
        }
        Sh1NeVwP sh1NeVwP = (Sh1NeVwP) CollectionsKt.firstOrNull(listDistinct);
        return sh1NeVwP == null ? Sh1NeVwP.LEFT : sh1NeVwP;
    }
}
