package androidx.compose.foundation.layout;

import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class BcXKTU implements CPitRVD {
    public static final BcXKTU eszJ2B0a = new BcXKTU();

    @Override // androidx.compose.foundation.layout.CPitRVD
    public androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.layout.VI3TfJlk vI3TfJlk) {
        return jqavh.ivfTYNl(new WithAlignmentLineElement(vI3TfJlk));
    }

    @Override // androidx.compose.foundation.layout.CPitRVD
    public androidx.compose.ui.JQAVH eLbhX59K(androidx.compose.ui.JQAVH jqavh, androidx.compose.ui.RFQ3AA8.InterfaceC0503RFQ3AA8 interfaceC0503RFQ3AA8) {
        return jqavh.ivfTYNl(new VerticalAlignElement(interfaceC0503RFQ3AA8));
    }

    @Override // androidx.compose.foundation.layout.CPitRVD
    public androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, float f10, boolean z10) {
        if (f10 > 0.0d) {
            return jqavh.ivfTYNl(new LayoutWeightElement(RangesKt.coerceAtMost(f10, Float.MAX_VALUE), z10));
        }
        throw new IllegalArgumentException(("invalid weight " + f10 + "; must be greater than zero").toString());
    }

    @Override // androidx.compose.foundation.layout.CPitRVD
    public androidx.compose.ui.JQAVH zDWsfFRp(androidx.compose.ui.JQAVH jqavh) {
        return aXYSYCVY(jqavh, androidx.compose.ui.layout.AAnYcst.eszJ2B0a());
    }
}
