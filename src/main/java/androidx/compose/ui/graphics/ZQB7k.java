package androidx.compose.ui.graphics;

import android.graphics.Path;
import android.graphics.PathMeasure;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZQB7k implements WK4bFH {
    public final PathMeasure eszJ2B0a;

    public ZQB7k(PathMeasure pathMeasure) {
        this.eszJ2B0a = pathMeasure;
    }

    @Override // androidx.compose.ui.graphics.WK4bFH
    public void eLbhX59K(FjpcyPCD fjpcyPCD, boolean z10) {
        Path pathBsO5Vo;
        PathMeasure pathMeasure = this.eszJ2B0a;
        if (fjpcyPCD == null) {
            pathBsO5Vo = null;
        } else {
            if (!(fjpcyPCD instanceof Kuh1mAB7)) {
                throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
            }
            pathBsO5Vo = ((Kuh1mAB7) fjpcyPCD).bsO5Vo();
        }
        pathMeasure.setPath(pathBsO5Vo, z10);
    }

    @Override // androidx.compose.ui.graphics.WK4bFH
    public boolean eszJ2B0a(float f10, float f11, FjpcyPCD fjpcyPCD, boolean z10) {
        PathMeasure pathMeasure = this.eszJ2B0a;
        if (fjpcyPCD instanceof Kuh1mAB7) {
            return pathMeasure.getSegment(f10, f11, ((Kuh1mAB7) fjpcyPCD).bsO5Vo(), z10);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.ui.graphics.WK4bFH
    public float getLength() {
        return this.eszJ2B0a.getLength();
    }
}
