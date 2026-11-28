package net.one97.paytm.widget;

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
/* JADX INFO: loaded from: classes4.dex */
public abstract class RFQ3AA8 {
    public static final JmXmcSi aXYSYCVY(Layout layout, int i10) {
        if (i10 < 0 || i10 >= layout.getLineCount()) {
            return null;
        }
        boolean z10 = layout.getParagraphDirection(i10) == 1;
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(i10);
        if (Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_RIGHT")) {
            return JmXmcSi.RIGHT;
        }
        if (Intrinsics.areEqual(paragraphAlignment.name(), "ALIGN_LEFT")) {
            return JmXmcSi.LEFT;
        }
        if (paragraphAlignment == Layout.Alignment.ALIGN_CENTER) {
            return JmXmcSi.CENTER;
        }
        if (z10 && paragraphAlignment == Layout.Alignment.ALIGN_NORMAL) {
            return JmXmcSi.LEFT;
        }
        if (z10 && paragraphAlignment == Layout.Alignment.ALIGN_OPPOSITE) {
            return JmXmcSi.RIGHT;
        }
        return paragraphAlignment == Layout.Alignment.ALIGN_NORMAL ? JmXmcSi.RIGHT : JmXmcSi.LEFT;
    }

    public static final JmXmcSi eszJ2B0a(Layout layout) {
        Intrinsics.checkNotNullParameter(layout, "<this>");
        if (layout.getLineCount() == 0) {
            return JmXmcSi.LEFT;
        }
        IntRange intRangeUntil = RangesKt.until(0, layout.getLineCount());
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it2 = intRangeUntil.iterator();
        while (it2.hasNext()) {
            JmXmcSi jmXmcSiAXYSYCVY = aXYSYCVY(layout, ((IntIterator) it2).nextInt());
            if (jmXmcSiAXYSYCVY != null) {
                arrayList.add(jmXmcSiAXYSYCVY);
            }
        }
        List listDistinct = CollectionsKt.distinct(arrayList);
        if (listDistinct.size() > 1) {
            return JmXmcSi.MIXED;
        }
        JmXmcSi jmXmcSi = (JmXmcSi) CollectionsKt.firstOrNull(listDistinct);
        return jmXmcSi == null ? JmXmcSi.LEFT : jmXmcSi;
    }
}
