package androidx.compose.ui.input.pointer;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XR9Xco {
    public static /* synthetic */ androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, Jg4Z0Io9 jg4Z0Io9, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return eszJ2B0a(jqavh, jg4Z0Io9, z10);
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, Jg4Z0Io9 jg4Z0Io9, boolean z10) {
        return jqavh.ivfTYNl(new PointerHoverIconModifierElement(jg4Z0Io9, z10));
    }
}
