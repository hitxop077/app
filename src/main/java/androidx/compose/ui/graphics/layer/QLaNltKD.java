package androidx.compose.ui.graphics.layer;

import android.view.RenderNode;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QLaNltKD {
    public static final QLaNltKD eszJ2B0a = new QLaNltKD();

    public final int aXYSYCVY(RenderNode renderNode) {
        return renderNode.getSpotShadowColor();
    }

    public final void eLbhX59K(RenderNode renderNode, int i10) {
        renderNode.setAmbientShadowColor(i10);
    }

    public final int eszJ2B0a(RenderNode renderNode) {
        return renderNode.getAmbientShadowColor();
    }

    public final void zDWsfFRp(RenderNode renderNode, int i10) {
        renderNode.setSpotShadowColor(i10);
    }
}
