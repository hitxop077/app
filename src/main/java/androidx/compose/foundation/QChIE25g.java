package androidx.compose.foundation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class QChIE25g {
    public static /* synthetic */ androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return eszJ2B0a(jqavh, vVpVRy, z10);
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, androidx.compose.foundation.interaction.VVpVRy vVpVRy, boolean z10) {
        return jqavh.ivfTYNl(z10 ? new HoverableElement(vVpVRy) : androidx.compose.ui.JQAVH.eszJ2B0a);
    }
}
