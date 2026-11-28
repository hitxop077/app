package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.util.AttributeSet;
import k09j3zn.NUIvmoc;
import org.xmlpull.v1.XmlPullParser;
import xg1i86h.W7Cnq5;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class PatternPathMotion extends PathMotion {
    public final Path aXYSYCVY = new Path();
    public final Matrix eLbhX59K = new Matrix();
    public Path eszJ2B0a;

    public PatternPathMotion(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NUIvmoc.qLLw0g);
        try {
            String strRjljd6i = Lx1jI.rjljd6i(typedArrayObtainStyledAttributes, (XmlPullParser) attributeSet, "patternPathData", 0);
            if (strRjljd6i == null) {
                throw new RuntimeException("pathData must be supplied for patternPathMotion");
            }
            eLbhX59K(W7Cnq5.ivfTYNl(strRjljd6i));
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public static float aXYSYCVY(float f10, float f11) {
        return (float) Math.sqrt((f10 * f10) + (f11 * f11));
    }

    public void eLbhX59K(Path path) {
        PathMeasure pathMeasure = new PathMeasure(path, false);
        float[] fArr = new float[2];
        pathMeasure.getPosTan(pathMeasure.getLength(), fArr, null);
        float f10 = fArr[0];
        float f11 = fArr[1];
        pathMeasure.getPosTan(0.0f, fArr, null);
        float f12 = fArr[0];
        float f13 = fArr[1];
        if (f12 == f10 && f13 == f11) {
            throw new IllegalArgumentException("pattern must not end at the starting point");
        }
        this.eLbhX59K.setTranslate(-f12, -f13);
        float f14 = f10 - f12;
        float f15 = f11 - f13;
        float fAXYSYCVY = 1.0f / aXYSYCVY(f14, f15);
        this.eLbhX59K.postScale(fAXYSYCVY, fAXYSYCVY);
        this.eLbhX59K.postRotate((float) Math.toDegrees(-Math.atan2(f15, f14)));
        path.transform(this.eLbhX59K, this.aXYSYCVY);
        this.eszJ2B0a = path;
    }

    @Override // androidx.transition.PathMotion
    public Path eszJ2B0a(float f10, float f11, float f12, float f13) {
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        float fAXYSYCVY = aXYSYCVY(f14, f15);
        double dAtan2 = Math.atan2(f15, f14);
        this.eLbhX59K.setScale(fAXYSYCVY, fAXYSYCVY);
        this.eLbhX59K.postRotate((float) Math.toDegrees(dAtan2));
        this.eLbhX59K.postTranslate(f10, f11);
        Path path = new Path();
        this.aXYSYCVY.transform(this.eLbhX59K, path);
        return path;
    }
}
