package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AliKj1I {
    public static final AliKj1I eszJ2B0a = new AliKj1I();

    public final float aXYSYCVY(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return LNd998w.eszJ2B0a.aXYSYCVY(edgeEffect);
        }
        return 0.0f;
    }

    public final void eLbhX59K(EdgeEffect edgeEffect, int i10) {
        if (Build.VERSION.SDK_INT >= 31) {
            edgeEffect.onAbsorb(i10);
        } else if (edgeEffect.isFinished()) {
            edgeEffect.onAbsorb(i10);
        }
    }

    public final EdgeEffect eszJ2B0a(Context context) {
        return Build.VERSION.SDK_INT >= 31 ? LNd998w.eszJ2B0a.eszJ2B0a(context, null) : new UjGBKKw(context);
    }

    public final void ivfTYNl(EdgeEffect edgeEffect, float f10) {
        if (edgeEffect instanceof UjGBKKw) {
            ((UjGBKKw) edgeEffect).eszJ2B0a(f10);
        } else {
            edgeEffect.onRelease();
        }
    }

    public final float zDWsfFRp(EdgeEffect edgeEffect, float f10, float f11) {
        if (Build.VERSION.SDK_INT >= 31) {
            return LNd998w.eszJ2B0a.eLbhX59K(edgeEffect, f10, f11);
        }
        edgeEffect.onPull(f10, f11);
        return f10;
    }
}
