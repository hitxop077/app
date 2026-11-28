package androidx.camera.view;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Rational;
import android.util.Size;
import nuw20tz.FjjWA4N;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AliKj1I extends FjjWA4N {
    public static final PointF ivfTYNl = new PointF(2.0f, 2.0f);
    public final JmXmcSi aXYSYCVY;
    public Rect eLbhX59K = null;
    public Matrix zDWsfFRp;

    public AliKj1I(JmXmcSi jmXmcSi) {
        this.aXYSYCVY = jmXmcSi;
    }

    @Override // nuw20tz.FjjWA4N
    public PointF eszJ2B0a(float f10, float f11) {
        float[] fArr = {f10, f11};
        synchronized (this) {
            try {
                Matrix matrix = this.zDWsfFRp;
                if (matrix == null) {
                    return ivfTYNl;
                }
                matrix.mapPoints(fArr);
                return new PointF(fArr[0], fArr[1]);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public void ivfTYNl(Rect rect) {
        eLbhX59K(new Rational(rect.width(), rect.height()));
        synchronized (this) {
            this.eLbhX59K = rect;
        }
    }

    public void zDWsfFRp(Size size, int i10) {
        Rect rect;
        irvr1b.LksRT6.aXYSYCVY();
        synchronized (this) {
            try {
                if (size.getWidth() != 0 && size.getHeight() != 0 && (rect = this.eLbhX59K) != null) {
                    this.zDWsfFRp = this.aXYSYCVY.eLbhX59K(size, i10, rect);
                    return;
                }
                this.zDWsfFRp = null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }
}
