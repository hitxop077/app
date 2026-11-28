package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.text.QChIE25g;
import androidx.compose.ui.text.style.AXWzg4r;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AAnYcst {
    public static final int aXYSYCVY(boolean z10, int i10, int i11) {
        if (z10 || !AXWzg4r.ivfTYNl(i10, AXWzg4r.eszJ2B0a.aXYSYCVY())) {
            return RangesKt.coerceAtLeast(i11, 1);
        }
        return 1;
    }

    public static final int eLbhX59K(long j10, boolean z10, int i10, float f10) {
        int iQ1ORKN = ((z10 || AXWzg4r.ivfTYNl(i10, AXWzg4r.eszJ2B0a.aXYSYCVY())) && fxz8mb.AAnYcst.oZ7qYn(j10)) ? fxz8mb.AAnYcst.q1ORKN(j10) : IntCompanionObject.MAX_VALUE;
        return fxz8mb.AAnYcst.uYRSwDm(j10) == iQ1ORKN ? iQ1ORKN : RangesKt.coerceIn(QChIE25g.eszJ2B0a(f10), fxz8mb.AAnYcst.uYRSwDm(j10), iQ1ORKN);
    }

    public static final long eszJ2B0a(long j10, boolean z10, int i10, float f10) {
        return fxz8mb.AAnYcst.aXYSYCVY.aXYSYCVY(0, eLbhX59K(j10, z10, i10, f10), 0, fxz8mb.AAnYcst.qLLw0g(j10));
    }
}
