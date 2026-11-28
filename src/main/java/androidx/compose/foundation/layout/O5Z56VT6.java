package androidx.compose.foundation.layout;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class O5Z56VT6 implements NUIvmoc {
    public static final O5Z56VT6 eszJ2B0a = new O5Z56VT6();

    @Override // androidx.compose.foundation.layout.NUIvmoc
    public androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.RFQ3AA8.AAnYcst aAnYcst) {
        return jqavh.ivfTYNl(new HorizontalAlignElement(aAnYcst));
    }

    @Override // androidx.compose.foundation.layout.NUIvmoc
    public androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, float f10, boolean z10) {
        if (f10 > 0.0d) {
            return jqavh.ivfTYNl(new LayoutWeightElement(RangesKt.coerceAtMost(f10, Float.MAX_VALUE), z10));
        }
        throw new IllegalArgumentException(("invalid weight " + f10 + "; must be greater than zero").toString());
    }
}
