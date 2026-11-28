package z6zhp7pd;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.util.AttributeSet;
import android.util.StateSet;
import android.util.TypedValue;
import android.util.Xml;
import java.io.IOException;
import net.one97.storefront.widgets.component.model.TooltipItemAddressModel;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public abstract class RFQ3AA8 {
    public static final ThreadLocal eszJ2B0a = new ThreadLocal();

    public static ColorStateList aXYSYCVY(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException {
        String name = xmlPullParser.getName();
        if (name.equals("selector")) {
            return ivfTYNl(resources, xmlPullParser, attributeSet, theme);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid color state list tag " + name);
    }

    public static int dUI84(int i10, float f10, float f11) {
        boolean z10 = f11 >= 0.0f && f11 <= 100.0f;
        if (f10 == 1.0f && !z10) {
            return i10;
        }
        int iELbhX59K = znp7wap.MY3jR.eLbhX59K((int) ((Color.alpha(i10) * f10) + 0.5f), 0, 255);
        if (z10) {
            MY3jR mY3jRELbhX59K = MY3jR.eLbhX59K(i10);
            i10 = MY3jR.uTIfLNK0(mY3jRELbhX59K.zPJpxWz(), mY3jRELbhX59K.rjljd6i(), f11);
        }
        return (i10 & 16777215) | (iELbhX59K << 24);
    }

    public static TypedValue eLbhX59K() {
        ThreadLocal threadLocal = eszJ2B0a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue != null) {
            return typedValue;
        }
        TypedValue typedValue2 = new TypedValue();
        threadLocal.set(typedValue2);
        return typedValue2;
    }

    public static ColorStateList eszJ2B0a(Resources resources, XmlPullParser xmlPullParser, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
        do {
            next = xmlPullParser.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next == 2) {
            return aXYSYCVY(resources, xmlPullParser, attributeSetAsAttributeSet, theme);
        }
        throw new XmlPullParserException("No start tag found");
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0095  */
    public static ColorStateList ivfTYNl(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth;
        int color;
        float f10;
        int i10 = 1;
        int depth2 = xmlPullParser.getDepth() + 1;
        int[][] iArr = new int[20][];
        int[] iArrEszJ2B0a = new int[20];
        int i11 = 0;
        while (true) {
            int next = xmlPullParser.next();
            if (next == i10 || ((depth = xmlPullParser.getDepth()) < depth2 && next == 3)) {
                break;
            }
            if (next == 2 && depth <= depth2 && xmlPullParser.getName().equals(TooltipItemAddressModel.TYPE_ITEM)) {
                TypedArray typedArrayOZ7qYn = oZ7qYn(resources, theme, attributeSet, qojn7z.LNd998w.ColorStateListItem);
                int i12 = qojn7z.LNd998w.ColorStateListItem_android_color;
                int resourceId = typedArrayOZ7qYn.getResourceId(i12, -1);
                if (resourceId == -1 || osx7Pl0E(resources, resourceId)) {
                    color = typedArrayOZ7qYn.getColor(i12, -65281);
                } else {
                    try {
                        color = eszJ2B0a(resources, resources.getXml(resourceId), theme).getDefaultColor();
                    } catch (Exception unused) {
                        color = typedArrayOZ7qYn.getColor(qojn7z.LNd998w.ColorStateListItem_android_color, -65281);
                    }
                }
                int i13 = qojn7z.LNd998w.ColorStateListItem_android_alpha;
                float f11 = 1.0f;
                if (typedArrayOZ7qYn.hasValue(i13)) {
                    f11 = typedArrayOZ7qYn.getFloat(i13, 1.0f);
                } else {
                    int i14 = qojn7z.LNd998w.ColorStateListItem_alpha;
                    if (typedArrayOZ7qYn.hasValue(i14)) {
                        f11 = typedArrayOZ7qYn.getFloat(i14, 1.0f);
                    }
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    int i15 = qojn7z.LNd998w.ColorStateListItem_android_lStar;
                    if (typedArrayOZ7qYn.hasValue(i15)) {
                        f10 = typedArrayOZ7qYn.getFloat(i15, -1.0f);
                    } else {
                        f10 = typedArrayOZ7qYn.getFloat(qojn7z.LNd998w.ColorStateListItem_lStar, -1.0f);
                    }
                } else {
                    f10 = typedArrayOZ7qYn.getFloat(qojn7z.LNd998w.ColorStateListItem_lStar, -1.0f);
                }
                typedArrayOZ7qYn.recycle();
                int attributeCount = attributeSet.getAttributeCount();
                int[] iArr2 = new int[attributeCount];
                int i16 = 0;
                for (int i17 = 0; i17 < attributeCount; i17++) {
                    int attributeNameResource = attributeSet.getAttributeNameResource(i17);
                    if (attributeNameResource != 16843173 && attributeNameResource != 16843551 && attributeNameResource != qojn7z.MY3jR.alpha && attributeNameResource != qojn7z.MY3jR.lStar) {
                        int i18 = i16 + 1;
                        if (!attributeSet.getAttributeBooleanValue(i17, false)) {
                            attributeNameResource = -attributeNameResource;
                        }
                        iArr2[i16] = attributeNameResource;
                        i16 = i18;
                    }
                }
                int[] iArrTrimStateSet = StateSet.trimStateSet(iArr2, i16);
                iArrEszJ2B0a = W7Cnq5.eszJ2B0a(iArrEszJ2B0a, i11, dUI84(color, f11, f10));
                iArr = (int[][]) W7Cnq5.aXYSYCVY(iArr, i11, iArrTrimStateSet);
                i11++;
            }
            i10 = 1;
        }
        int[] iArr3 = new int[i11];
        int[][] iArr4 = new int[i11][];
        System.arraycopy(iArrEszJ2B0a, 0, iArr3, 0, i11);
        System.arraycopy(iArr, 0, iArr4, 0, i11);
        return new ColorStateList(iArr4, iArr3);
    }

    public static TypedArray oZ7qYn(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        return theme == null ? resources.obtainAttributes(attributeSet, iArr) : theme.obtainStyledAttributes(attributeSet, iArr, 0, 0);
    }

    public static boolean osx7Pl0E(Resources resources, int i10) {
        TypedValue typedValueELbhX59K = eLbhX59K();
        resources.getValue(i10, typedValueELbhX59K, true);
        int i11 = typedValueELbhX59K.type;
        return i11 >= 28 && i11 <= 31;
    }

    public static ColorStateList zDWsfFRp(Resources resources, int i10, Resources.Theme theme) {
        try {
            return eszJ2B0a(resources, resources.getXml(i10), theme);
        } catch (Exception unused) {
            return null;
        }
    }
}
