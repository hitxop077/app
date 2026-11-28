package androidx.compose.foundation.lazy;

import androidx.compose.animation.core.EY5bX;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateItemElement;
import androidx.compose.runtime.ANdw3bYe;
import androidx.compose.runtime.AjKBk;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements RFQ3AA8 {
    public AjKBk eszJ2B0a = ANdw3bYe.eszJ2B0a(IntCompanionObject.MAX_VALUE);
    public AjKBk aXYSYCVY = ANdw3bYe.eszJ2B0a(IntCompanionObject.MAX_VALUE);

    @Override // androidx.compose.foundation.lazy.RFQ3AA8
    public androidx.compose.ui.JQAVH dUI84(androidx.compose.ui.JQAVH jqavh, float f10) {
        return jqavh.ivfTYNl(new ParentSizeElement(f10, this.eszJ2B0a, null, "fillParentMaxWidth", 4, null));
    }

    @Override // androidx.compose.foundation.lazy.RFQ3AA8
    public androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, EY5bX eY5bX, EY5bX eY5bX2, EY5bX eY5bX3) {
        return (eY5bX == null && eY5bX2 == null && eY5bX3 == null) ? jqavh : jqavh.ivfTYNl(new LazyLayoutAnimateItemElement(eY5bX, eY5bX2, eY5bX3));
    }

    @Override // androidx.compose.foundation.lazy.RFQ3AA8
    public androidx.compose.ui.JQAVH oZ7qYn(androidx.compose.ui.JQAVH jqavh, float f10) {
        return jqavh.ivfTYNl(new ParentSizeElement(f10, this.eszJ2B0a, this.aXYSYCVY, "fillParentMaxSize"));
    }

    @Override // androidx.compose.foundation.lazy.RFQ3AA8
    public androidx.compose.ui.JQAVH osx7Pl0E(androidx.compose.ui.JQAVH jqavh, float f10) {
        return jqavh.ivfTYNl(new ParentSizeElement(f10, null, this.aXYSYCVY, "fillParentMaxHeight", 2, null));
    }

    public final void rjljd6i(int i10, int i11) {
        this.eszJ2B0a.dUI84(i10);
        this.aXYSYCVY.dUI84(i11);
    }
}
