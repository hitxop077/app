package o6e1e5;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.Rational;
import androidx.camera.core.impl.GAJbYy;
import java.util.HashMap;
import java.util.Map;
import nuw20tz.Sk4GIh;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class O5Z56VT6 {
    public static RectF aXYSYCVY(boolean z10, int i10, RectF rectF, RectF rectF2) {
        boolean z11 = false;
        boolean z12 = i10 == 0 && !z10;
        boolean z13 = i10 == 90 && z10;
        if (z12 || z13) {
            return rectF2;
        }
        boolean z14 = i10 == 0 && z10;
        boolean z15 = i10 == 270 && !z10;
        if (z14 || z15) {
            return eLbhX59K(rectF2, rectF.centerX());
        }
        boolean z16 = i10 == 90 && !z10;
        boolean z17 = i10 == 180 && z10;
        if (z16 || z17) {
            return zDWsfFRp(rectF2, rectF.centerY());
        }
        boolean z18 = i10 == 180 && !z10;
        if (i10 == 270 && z10) {
            z11 = true;
        }
        if (z18 || z11) {
            return eLbhX59K(zDWsfFRp(rectF2, rectF.centerY()), rectF.centerX());
        }
        throw new IllegalArgumentException("Invalid argument: mirrored " + z10 + " rotation " + i10);
    }

    public static RectF dUI84(RectF rectF, Rational rational, int i10, boolean z10, int i11, int i12) {
        if (i10 == 3) {
            return rectF;
        }
        Matrix matrix = new Matrix();
        RectF rectF2 = new RectF(0.0f, 0.0f, rational.getNumerator(), rational.getDenominator());
        if (i10 == 0) {
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.START);
        } else if (i10 == 1) {
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.CENTER);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("Unexpected scale type: " + i10);
            }
            matrix.setRectToRect(rectF2, rectF, Matrix.ScaleToFit.END);
        }
        RectF rectF3 = new RectF();
        matrix.mapRect(rectF3, rectF2);
        return aXYSYCVY(oZ7qYn(z10, i11), i12, rectF, rectF3);
    }

    public static RectF eLbhX59K(RectF rectF, float f10) {
        return new RectF(ivfTYNl(rectF.right, f10), rectF.top, ivfTYNl(rectF.left, f10), rectF.bottom);
    }

    public static Map eszJ2B0a(Rect rect, boolean z10, Rational rational, int i10, int i11, int i12, Map map) {
        wodoxfe.HicDZW.aXYSYCVY(rect.width() > 0 && rect.height() > 0, "Cannot compute viewport crop rects zero sized sensor rect.");
        RectF rectF = new RectF(rect);
        HashMap map2 = new HashMap();
        RectF rectF2 = new RectF(rect);
        for (Map.Entry entry : map.entrySet()) {
            Matrix matrix = new Matrix();
            RectF rectF3 = new RectF(0.0f, 0.0f, ((GAJbYy) entry.getValue()).osx7Pl0E().getWidth(), ((GAJbYy) entry.getValue()).osx7Pl0E().getHeight());
            matrix.setRectToRect(rectF3, rectF, Matrix.ScaleToFit.CENTER);
            map2.put((Sk4GIh) entry.getKey(), matrix);
            RectF rectF4 = new RectF();
            matrix.mapRect(rectF4, rectF3);
            rectF2.intersect(rectF4);
        }
        RectF rectFDUI84 = dUI84(rectF2, jo3h9.AAnYcst.osx7Pl0E(i10, rational), i11, z10, i12, i10);
        HashMap map3 = new HashMap();
        RectF rectF5 = new RectF();
        Matrix matrix2 = new Matrix();
        for (Map.Entry entry2 : map2.entrySet()) {
            ((Matrix) entry2.getValue()).invert(matrix2);
            matrix2.mapRect(rectF5, rectFDUI84);
            Rect rect2 = new Rect();
            rectF5.round(rect2);
            map3.put((Sk4GIh) entry2.getKey(), rect2);
        }
        return map3;
    }

    public static float ivfTYNl(float f10, float f11) {
        return (f11 + f11) - f10;
    }

    public static boolean oZ7qYn(boolean z10, int i10) {
        return z10 ^ (i10 == 1);
    }

    public static float osx7Pl0E(float f10, float f11) {
        return (f11 + f11) - f10;
    }

    public static RectF zDWsfFRp(RectF rectF, float f10) {
        return new RectF(rectF.left, osx7Pl0E(rectF.bottom, f10), rectF.right, osx7Pl0E(rectF.top, f10));
    }
}
