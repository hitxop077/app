package z6zhp7pd;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import net.one97.paytm.common.widgets.ylg.jGfEYZZVjlBl;
import org.xmlpull.v1.XmlPullParser;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class Lx1jI {
    public static int aXYSYCVY(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, int i11) {
        return !zPJpxWz(xmlPullParser, str) ? i11 : typedArray.getColor(i10, i11);
    }

    public static int dUI84(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, int i11) {
        return !zPJpxWz(xmlPullParser, str) ? i11 : typedArray.getInt(i10, i11);
    }

    public static boolean eszJ2B0a(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, boolean z10) {
        return !zPJpxWz(xmlPullParser, str) ? z10 : typedArray.getBoolean(i10, z10);
    }

    public static LNd998w ivfTYNl(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i10, int i11) {
        if (zPJpxWz(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i10, typedValue);
            int i12 = typedValue.type;
            if (i12 >= 28 && i12 <= 31) {
                return LNd998w.aXYSYCVY(typedValue.data);
            }
            LNd998w lNd998wDUI84 = LNd998w.dUI84(typedArray.getResources(), typedArray.getResourceId(i10, 0), theme);
            if (lNd998wDUI84 != null) {
                return lNd998wDUI84;
            }
        }
        return LNd998w.aXYSYCVY(i11);
    }

    public static int oZ7qYn(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, int i11) {
        return !zPJpxWz(xmlPullParser, str) ? i11 : typedArray.getResourceId(i10, i11);
    }

    public static float osx7Pl0E(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10, float f10) {
        return !zPJpxWz(xmlPullParser, str) ? f10 : typedArray.getFloat(i10, f10);
    }

    public static TypedArray qLLw0g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static String rjljd6i(TypedArray typedArray, XmlPullParser xmlPullParser, String str, int i10) {
        if (zPJpxWz(xmlPullParser, str)) {
            return typedArray.getString(i10);
        }
        return null;
    }

    public static ColorStateList zDWsfFRp(TypedValue typedValue) {
        return ColorStateList.valueOf(typedValue.data);
    }

    public static boolean zPJpxWz(XmlPullParser xmlPullParser, String str) {
        return xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", str) != null;
    }

    public static ColorStateList eLbhX59K(TypedArray typedArray, XmlPullParser xmlPullParser, Resources.Theme theme, String str, int i10) {
        if (zPJpxWz(xmlPullParser, str)) {
            TypedValue typedValue = new TypedValue();
            typedArray.getValue(i10, typedValue);
            int i11 = typedValue.type;
            if (i11 != 2) {
                if (i11 >= 28 && i11 <= 31) {
                    return zDWsfFRp(typedValue);
                }
                return RFQ3AA8.zDWsfFRp(typedArray.getResources(), typedArray.getResourceId(i10, 0), theme);
            }
            throw new UnsupportedOperationException("Failed to resolve attribute at index " + i10 + jGfEYZZVjlBl.EsvmZHObYrCG + typedValue);
        }
        return null;
    }
}
