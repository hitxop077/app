package net.one97.paytm.postpaymentsdk.view.custom;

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
/* JADX INFO: loaded from: classes3.dex */
public abstract class RFQ3AA8 {
    public static final ZQB7k aXYSYCVY(Layout layout, int i10) {
        if (i10 < 0 || i10 >= layout.getLineCount()) {
            return null;
        }
        boolean z10 = layout.getParagraphDirection(i10) == 1;
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i10);
        if (Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_RIGHT")) {
            return ZQB7k.RIGHT;
        }
        if (Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_LEFT")) {
            return ZQB7k.LEFT;
        }
        if (paragraphAlignment == Layout.Alignment.ALIGN_CENTER) {
            return ZQB7k.CENTER;
        }
        if (z10 && paragraphAlignment == Layout.Alignment.ALIGN_NORMAL) {
            return ZQB7k.LEFT;
        }
        if (z10 && paragraphAlignment == Layout.Alignment.ALIGN_OPPOSITE) {
            return ZQB7k.RIGHT;
        }
        return paragraphAlignment == Layout.Alignment.ALIGN_NORMAL ? ZQB7k.RIGHT : ZQB7k.LEFT;
    }

    public static final ZQB7k eszJ2B0a(Layout layout) {
        Intrinsics.checkNotNullParameter(layout, "<this>");
        if (layout.getLineCount() == 0) {
            return ZQB7k.LEFT;
        }
        IntRange intRangeUntil = RangesKt.until(0, layout.getLineCount());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (it2.hasNext()) {
            ZQB7k zQB7kAXYSYCVY = aXYSYCVY(layout, ((IntIterator) it2).nextInt());
            if (zQB7kAXYSYCVY != null) {
                arrayList.add(zQB7kAXYSYCVY);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        if (listDistinct.size() > 1) {
            return ZQB7k.MIXED;
        }
        ZQB7k zQB7k = (ZQB7k) CollectionsKt.firstOrNull(listDistinct);
        return zQB7k == null ? ZQB7k.LEFT : zQB7k;
    }
}
