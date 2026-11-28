package androidx.transition;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Path;
import android.util.AttributeSet;
import k09j3zn.NUIvmoc;
import org.xmlpull.v1.XmlPullParser;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ArcMotion extends PathMotion {
    public static final float dUI84 = (float) Math.tan(Math.toRadians(35.0d));
    public float aXYSYCVY;
    public float eLbhX59K;
    public float eszJ2B0a;
    public float ivfTYNl;
    public float osx7Pl0E;
    public float zDWsfFRp;

    public ArcMotion(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.eszJ2B0a = 0.0f;
        this.aXYSYCVY = 0.0f;
        this.eLbhX59K = 70.0f;
        this.zDWsfFRp = 0.0f;
        this.ivfTYNl = 0.0f;
        this.osx7Pl0E = dUI84;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NUIvmoc.zPJpxWz);
        XmlPullParser xmlPullParser = (XmlPullParser) attributeSet;
        zDWsfFRp(Lx1jI.osx7Pl0E(typedArrayObtainStyledAttributes, xmlPullParser, "minimumVerticalAngle", 1, 0.0f));
        eLbhX59K(Lx1jI.osx7Pl0E(typedArrayObtainStyledAttributes, xmlPullParser, "minimumHorizontalAngle", 0, 0.0f));
        aXYSYCVY(Lx1jI.osx7Pl0E(typedArrayObtainStyledAttributes, xmlPullParser, "maximumAngle", 2, 70.0f));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float ivfTYNl(float f10) {
        if (f10 < 0.0f || f10 > 90.0f) {
            throw new IllegalArgumentException("Arc must be between 0 and 90 degrees");
        }
        return (float) Math.tan(Math.toRadians(f10 / 2.0f));
    }

    public void aXYSYCVY(float f10) {
        this.eLbhX59K = f10;
        this.osx7Pl0E = ivfTYNl(f10);
    }

    public void eLbhX59K(float f10) {
        this.eszJ2B0a = f10;
        this.zDWsfFRp = ivfTYNl(f10);
    }

    @Override // androidx.transition.PathMotion
    public Path eszJ2B0a(float f10, float f11, float f12, float f13) {
        float f14;
        float f15;
        float f16;
        Path path = new Path();
        path.moveTo(f10, f11);
        float f17 = f12 - f10;
        float f18 = f13 - f11;
        float f19 = (f17 * f17) + (f18 * f18);
        float f20 = (f10 + f12) / 2.0f;
        float f21 = (f11 + f13) / 2.0f;
        float f22 = 0.25f * f19;
        boolean z10 = f11 > f13;
        if (Math.abs(f17) < Math.abs(f18)) {
            float fAbs = Math.abs(f19 / (f18 * 2.0f));
            if (z10) {
                f15 = fAbs + f13;
                f14 = f12;
            } else {
                f15 = fAbs + f11;
                f14 = f10;
            }
            f16 = this.ivfTYNl;
        } else {
            float f23 = f19 / (f17 * 2.0f);
            if (z10) {
                f15 = f11;
                f14 = f23 + f10;
            } else {
                f14 = f12 - f23;
                f15 = f13;
            }
            f16 = this.zDWsfFRp;
        }
        float f24 = f22 * f16 * f16;
        float f25 = f20 - f14;
        float f26 = f21 - f15;
        float f27 = (f25 * f25) + (f26 * f26);
        float f28 = this.osx7Pl0E;
        float f29 = f22 * f28 * f28;
        if (f27 >= f24) {
            f24 = f27 > f29 ? f29 : 0.0f;
        }
        if (f24 != 0.0f) {
            float fSqrt = (float) Math.sqrt(f24 / f27);
            f14 = ((f14 - f20) * fSqrt) + f20;
            f15 = f21 + (fSqrt * (f15 - f21));
        }
        path.cubicTo((f10 + f14) / 2.0f, (f11 + f15) / 2.0f, (f14 + f12) / 2.0f, (f15 + f13) / 2.0f, f12, f13);
        return path;
    }

    public void zDWsfFRp(float f10) {
        this.aXYSYCVY = f10;
        this.ivfTYNl = ivfTYNl(f10);
    }
}
