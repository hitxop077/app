package nuw20tz;

import android.graphics.PointF;
import android.util.Rational;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class FjjWA4N {
    public Rational eszJ2B0a;

    public FjjWA4N() {
        this(null);
    }

    public final ZIAa4n aXYSYCVY(float f10, float f11, float f12) {
        PointF pointFEszJ2B0a = eszJ2B0a(f10, f11);
        return new ZIAa4n(pointFEszJ2B0a.x, pointFEszJ2B0a.y, f12, this.eszJ2B0a);
    }

    public void eLbhX59K(Rational rational) {
        this.eszJ2B0a = rational;
    }

    public abstract PointF eszJ2B0a(float f10, float f11);

    public FjjWA4N(Rational rational) {
        this.eszJ2B0a = rational;
    }
}
