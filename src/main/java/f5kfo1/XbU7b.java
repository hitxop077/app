package f5kfo1;

import android.graphics.RectF;
import android.text.Layout;
import android.text.SegmentFinder;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XbU7b {
    public static final XbU7b eszJ2B0a = new XbU7b();

    public static final boolean aXYSYCVY(Function2 function2, RectF rectF, RectF rectF2) {
        return ((Boolean) function2.invoke(rectF, rectF2)).booleanValue();
    }

    public final int[] eLbhX59K(FtRxP0tp ftRxP0tp, RectF rectF, int i10, final Function2<? super RectF, ? super RectF, Boolean> function2) {
        SegmentFinder segmentFinderEszJ2B0a;
        if (i10 == 1) {
            segmentFinderEszJ2B0a = hkbra00.MY3jR.eszJ2B0a.eszJ2B0a(new hkbra00.JQAVH(ftRxP0tp.z3luKc(), ftRxP0tp.ceTXybVl()));
        } else {
            AAnYcst.eszJ2B0a();
            segmentFinderEszJ2B0a = RFQ3AA8.eszJ2B0a(MY3jR.eszJ2B0a(ftRxP0tp.z3luKc(), ftRxP0tp.egsKh()));
        }
        return ftRxP0tp.rjljd6i().getRangeForRect(rectF, segmentFinderEszJ2B0a, new Layout.TextInclusionStrategy() { // from class: f5kfo1.N1vNRFSd
            @Override // android.text.Layout.TextInclusionStrategy
            public final boolean isSegmentInside(RectF rectF2, RectF rectF3) {
                return XbU7b.aXYSYCVY(function2, rectF2, rectF3);
            }
        });
    }
}
