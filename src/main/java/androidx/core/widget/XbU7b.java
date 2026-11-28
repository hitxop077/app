package androidx.core.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Build;
import android.util.AttributeSet;
import android.widget.EdgeEffect;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class XbU7b {
    public final EdgeEffect eszJ2B0a;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst {
        public static float aXYSYCVY(EdgeEffect edgeEffect) {
            try {
                return edgeEffect.getDistance();
            } catch (Throwable unused) {
                return 0.0f;
            }
        }

        public static float eLbhX59K(EdgeEffect edgeEffect, float f10, float f11) {
            try {
                return edgeEffect.onPullDistance(f10, f11);
            } catch (Throwable unused) {
                edgeEffect.onPull(f10, f11);
                return 0.0f;
            }
        }

        public static EdgeEffect eszJ2B0a(Context context, AttributeSet attributeSet) {
            try {
                return new EdgeEffect(context, attributeSet);
            } catch (Throwable unused) {
                return new EdgeEffect(context);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static class MY3jR {
        public static void eszJ2B0a(EdgeEffect edgeEffect, float f10, float f11) {
            edgeEffect.onPull(f10, f11);
        }
    }

    public XbU7b(Context context) {
        this.eszJ2B0a = new EdgeEffect(context);
    }

    public static float eLbhX59K(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AAnYcst.aXYSYCVY(edgeEffect);
        }
        return 0.0f;
    }

    public static EdgeEffect eszJ2B0a(Context context, AttributeSet attributeSet) {
        return Build.VERSION.SDK_INT >= 31 ? AAnYcst.eszJ2B0a(context, attributeSet) : new EdgeEffect(context);
    }

    public static float oZ7qYn(EdgeEffect edgeEffect, float f10, float f11) {
        if (Build.VERSION.SDK_INT >= 31) {
            return AAnYcst.eLbhX59K(edgeEffect, f10, f11);
        }
        osx7Pl0E(edgeEffect, f10, f11);
        return f10;
    }

    public static void osx7Pl0E(EdgeEffect edgeEffect, float f10, float f11) {
        MY3jR.eszJ2B0a(edgeEffect, f10, f11);
    }

    public boolean aXYSYCVY(Canvas canvas) {
        return this.eszJ2B0a.draw(canvas);
    }

    public boolean dUI84(float f10) {
        this.eszJ2B0a.onPull(f10);
        return true;
    }

    public boolean ivfTYNl(int i10) {
        this.eszJ2B0a.onAbsorb(i10);
        return true;
    }

    public boolean rjljd6i() {
        this.eszJ2B0a.onRelease();
        return this.eszJ2B0a.isFinished();
    }

    public boolean zDWsfFRp() {
        return this.eszJ2B0a.isFinished();
    }

    public void zPJpxWz(int i10, int i11) {
        this.eszJ2B0a.setSize(i10, i11);
    }
}
