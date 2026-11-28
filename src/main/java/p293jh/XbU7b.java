package p293jh;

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
/* JADX INFO: loaded from: classes13.dex */
public abstract class XbU7b {
    public static final RFQ3AA8 aXYSYCVY(Layout layout) {
        if (layout.getLineCount() == 0) {
            return RFQ3AA8.LEFT;
        }
        IntRange intRangeUntil = RangesKt.until(0, layout.getLineCount());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (it2.hasNext()) {
            RFQ3AA8 rfq3aa8ELbhX59K = eLbhX59K(layout, ((IntIterator) it2).nextInt());
            if (rfq3aa8ELbhX59K != null) {
                arrayList.add(rfq3aa8ELbhX59K);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        if (listDistinct.size() > 1) {
            return RFQ3AA8.MIXED;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) CollectionsKt.firstOrNull(listDistinct);
        return rfq3aa8 == null ? RFQ3AA8.LEFT : rfq3aa8;
    }

    public static final RFQ3AA8 eLbhX59K(Layout layout, int i10) {
        if (i10 < 0 || i10 >= layout.getLineCount()) {
            return null;
        }
        boolean z10 = layout.getParagraphDirection(i10) == 1;
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i10);
        if (Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_RIGHT")) {
            return RFQ3AA8.RIGHT;
        }
        if (Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_LEFT")) {
            return RFQ3AA8.LEFT;
        }
        if (Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_CENTER")) {
            return RFQ3AA8.CENTER;
        }
        if (z10 && Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_NORMAL")) {
            return RFQ3AA8.LEFT;
        }
        if (z10 && Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_OPPOSITE")) {
            return RFQ3AA8.RIGHT;
        }
        return Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_NORMAL") ? RFQ3AA8.RIGHT : RFQ3AA8.LEFT;
    }
}
