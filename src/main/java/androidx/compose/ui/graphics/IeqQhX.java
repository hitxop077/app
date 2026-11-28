package androidx.compose.ui.graphics;

import android.graphics.RenderEffect;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class IeqQhX {
    public RenderEffect eszJ2B0a;

    public /* synthetic */ IeqQhX(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public abstract RenderEffect aXYSYCVY();

    public final RenderEffect eszJ2B0a() {
        RenderEffect renderEffect = this.eszJ2B0a;
        if (renderEffect != null) {
            return renderEffect;
        }
        RenderEffect renderEffectAXYSYCVY = aXYSYCVY();
        this.eszJ2B0a = renderEffectAXYSYCVY;
        return renderEffectAXYSYCVY;
    }

    public IeqQhX() {
    }
}
