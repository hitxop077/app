package qgkgfg9t;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import f5kfo1.VaiTyLF;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public void drawLeadingMargin(Canvas canvas, Paint paint, int i10, int i11, int i12, int i13, int i14, CharSequence charSequence, int i15, int i16, boolean z10, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i15)) != layout.getLineCount() - 1 || !VaiTyLF.uTIfLNK0(layout, lineForOffset)) {
            return;
        }
        float fEszJ2B0a = LNd998w.eszJ2B0a(layout, lineForOffset, paint) + LNd998w.eLbhX59K(layout, lineForOffset, paint);
        if (fEszJ2B0a == 0.0f) {
            return;
        }
        Intrinsics.checkNotNull(canvas);
        canvas.translate(fEszJ2B0a, 0.0f);
    }

    @Override // android.text.style.LeadingMarginSpan
    public int getLeadingMargin(boolean z10) {
        return 0;
    }
}
