package z6zhp7pd;

import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.LinearGradient;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.graphics.SweepGradient;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class XbU7b {
    public static Shader aXYSYCVY(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (!name.equals("gradient")) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid gradient color tag " + name);
        }
        TypedArray typedArrayQLLw0g = Lx1jI.qLLw0g(resources, theme, attributeSet, qojn7z.LNd998w.GradientColor);
        float fOsx7Pl0E = Lx1jI.osx7Pl0E(typedArrayQLLw0g, xmlPullParser, "startX", qojn7z.LNd998w.GradientColor_android_startX, 0.0f);
        float fOsx7Pl0E2 = Lx1jI.osx7Pl0E(typedArrayQLLw0g, xmlPullParser, "startY", qojn7z.LNd998w.GradientColor_android_startY, 0.0f);
        float fOsx7Pl0E3 = Lx1jI.osx7Pl0E(typedArrayQLLw0g, xmlPullParser, "endX", qojn7z.LNd998w.GradientColor_android_endX, 0.0f);
        float fOsx7Pl0E4 = Lx1jI.osx7Pl0E(typedArrayQLLw0g, xmlPullParser, "endY", qojn7z.LNd998w.GradientColor_android_endY, 0.0f);
        float fOsx7Pl0E5 = Lx1jI.osx7Pl0E(typedArrayQLLw0g, xmlPullParser, "centerX", qojn7z.LNd998w.GradientColor_android_centerX, 0.0f);
        float fOsx7Pl0E6 = Lx1jI.osx7Pl0E(typedArrayQLLw0g, xmlPullParser, "centerY", qojn7z.LNd998w.GradientColor_android_centerY, 0.0f);
        int iDUI84 = Lx1jI.dUI84(typedArrayQLLw0g, xmlPullParser, "type", qojn7z.LNd998w.GradientColor_android_type, 0);
        int iAXYSYCVY = Lx1jI.aXYSYCVY(typedArrayQLLw0g, xmlPullParser, "startColor", qojn7z.LNd998w.GradientColor_android_startColor, 0);
        boolean zZPJpxWz = Lx1jI.zPJpxWz(xmlPullParser, "centerColor");
        int iAXYSYCVY2 = Lx1jI.aXYSYCVY(typedArrayQLLw0g, xmlPullParser, "centerColor", qojn7z.LNd998w.GradientColor_android_centerColor, 0);
        int iAXYSYCVY3 = Lx1jI.aXYSYCVY(typedArrayQLLw0g, xmlPullParser, "endColor", qojn7z.LNd998w.GradientColor_android_endColor, 0);
        int iDUI85 = Lx1jI.dUI84(typedArrayQLLw0g, xmlPullParser, "tileMode", qojn7z.LNd998w.GradientColor_android_tileMode, 0);
        float fOsx7Pl0E7 = Lx1jI.osx7Pl0E(typedArrayQLLw0g, xmlPullParser, "gradientRadius", qojn7z.LNd998w.GradientColor_android_gradientRadius, 0.0f);
        typedArrayQLLw0g.recycle();
        MY3jR mY3jREszJ2B0a = eszJ2B0a(eLbhX59K(resources, xmlPullParser, attributeSet, theme), iAXYSYCVY, iAXYSYCVY3, zZPJpxWz, iAXYSYCVY2);
        if (iDUI84 != 1) {
            return iDUI84 != 2 ? new LinearGradient(fOsx7Pl0E, fOsx7Pl0E2, fOsx7Pl0E3, fOsx7Pl0E4, mY3jREszJ2B0a.eszJ2B0a, mY3jREszJ2B0a.aXYSYCVY, zDWsfFRp(iDUI85)) : new SweepGradient(fOsx7Pl0E5, fOsx7Pl0E6, mY3jREszJ2B0a.eszJ2B0a, mY3jREszJ2B0a.aXYSYCVY);
        }
        if (fOsx7Pl0E7 > 0.0f) {
            return new RadialGradient(fOsx7Pl0E5, fOsx7Pl0E6, fOsx7Pl0E7, mY3jREszJ2B0a.eszJ2B0a, mY3jREszJ2B0a.aXYSYCVY, zDWsfFRp(iDUI85));
        }
        throw new XmlPullParserException("<gradient> tag requires 'gradientRadius' attribute with radial type");
    }

    public static MY3jR eLbhX59K(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int depth2 = xmlPullParser.getDepth() + 1;
        ArrayList arrayList = new ArrayList(20);
        ArrayList arrayList2 = new ArrayList(20);
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals(TooltipItemAddressModel.TYPE_ITEM)) {
                TypedArray typedArrayQLLw0g = Lx1jI.qLLw0g(resources, theme, attributeSet, qojn7z.LNd998w.GradientColorItem);
                int i10 = qojn7z.LNd998w.GradientColorItem_android_color;
                boolean zHasValue = typedArrayQLLw0g.hasValue(i10);
                int i11 = qojn7z.LNd998w.GradientColorItem_android_offset;
                boolean zHasValue2 = typedArrayQLLw0g.hasValue(i11);
                if (!zHasValue || !zHasValue2) {
                    throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'color' attribute and a 'offset' attribute!");
                }
                int color = typedArrayQLLw0g.getColor(i10, 0);
                float f10 = typedArrayQLLw0g.getFloat(i11, 0.0f);
                typedArrayQLLw0g.recycle();
                arrayList2.add(Integer.valueOf(color));
                arrayList.add(Float.valueOf(f10));
            }
        }
        if (arrayList2.size() > 0) {
            return new MY3jR(arrayList2, arrayList);
        }
        return null;
    }

    public static MY3jR eszJ2B0a(MY3jR mY3jR, int i10, int i11, boolean z10, int i12) {
        if (mY3jR != null) {
            return mY3jR;
        }
        return z10 ? new MY3jR(i10, i12, i11) : new MY3jR(i10, i11);
    }

    public static Shader.TileMode zDWsfFRp(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? Shader.TileMode.CLAMP : Shader.TileMode.MIRROR;
        }
        return Shader.TileMode.REPEAT;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public final float[] aXYSYCVY;
        public final int[] eszJ2B0a;

        public MY3jR(List list, List list2) {
            int size = list.size();
            this.eszJ2B0a = new int[size];
            this.aXYSYCVY = new float[size];
            for (int i10 = 0; i10 < size; i10++) {
                this.eszJ2B0a[i10] = ((Integer) list.get(i10)).intValue();
                this.aXYSYCVY[i10] = ((Float) list2.get(i10)).floatValue();
            }
        }

        public MY3jR(int i10, int i11) {
            this.eszJ2B0a = new int[]{i10, i11};
            this.aXYSYCVY = new float[]{0.0f, 1.0f};
        }

        public MY3jR(int i10, int i11, int i12) {
            this.eszJ2B0a = new int[]{i10, i11, i12};
            this.aXYSYCVY = new float[]{0.0f, 0.5f, 1.0f};
        }
    }
}
