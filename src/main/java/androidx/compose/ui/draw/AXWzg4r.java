package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.LuF0Mbnr;
import androidx.compose.ui.graphics.XHtY1tQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class AXWzg4r {
    public static /* synthetic */ androidx.compose.ui.JQAVH aXYSYCVY(androidx.compose.ui.JQAVH jqavh, float f10, H2DWl h2DWl, boolean z10, long j10, long j11, int i10, Object obj) {
        boolean z11;
        H2DWl h2DWlEszJ2B0a = (i10 & 2) != 0 ? LuF0Mbnr.eszJ2B0a() : h2DWl;
        if ((i10 & 4) != 0) {
            z11 = false;
            if (fxz8mb.GU39Hcg.zPJpxWz(f10, fxz8mb.GU39Hcg.qLLw0g(0)) > 0) {
                z11 = true;
            }
        } else {
            z11 = z10;
        }
        return eszJ2B0a(jqavh, f10, h2DWlEszJ2B0a, z11, (i10 & 8) != 0 ? XHtY1tQ.eszJ2B0a() : j10, (i10 & 16) != 0 ? XHtY1tQ.eszJ2B0a() : j11);
    }

    public static final androidx.compose.ui.JQAVH eszJ2B0a(androidx.compose.ui.JQAVH jqavh, float f10, H2DWl h2DWl, boolean z10, long j10, long j11) {
        return (fxz8mb.GU39Hcg.zPJpxWz(f10, fxz8mb.GU39Hcg.qLLw0g((float) 0)) > 0 || z10) ? jqavh.ivfTYNl(new ShadowGraphicsLayerElement(f10, h2DWl, z10, j10, j11, null)) : jqavh;
    }
}
