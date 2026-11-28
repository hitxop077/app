package ot87kr17;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.compose.ui.graphics.vector.JQAVH;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.xmlpull.v1.XmlPullParser;
import z6zhp7pd.LNd998w;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class MY3jR {
    public int aXYSYCVY;
    public final JQAVH eLbhX59K;
    public final XmlPullParser eszJ2B0a;

    public MY3jR(XmlPullParser xmlPullParser, int i10) {
        this.eszJ2B0a = xmlPullParser;
        this.aXYSYCVY = i10;
        this.eLbhX59K = new JQAVH();
    }

    public final float aXYSYCVY(TypedArray typedArray, int i10, float f10) {
        float f11 = typedArray.getFloat(i10, f10);
        q1ORKN(typedArray.getChangingConfigurations());
        return f11;
    }

    public final float dUI84(TypedArray typedArray, String str, int i10, float f10) {
        float fOsx7Pl0E = Lx1jI.osx7Pl0E(typedArray, this.eszJ2B0a, str, i10, f10);
        q1ORKN(typedArray.getChangingConfigurations());
        return fOsx7Pl0E;
    }

    public final int eLbhX59K(TypedArray typedArray, int i10, int i11) {
        int i12 = typedArray.getInt(i10, i11);
        q1ORKN(typedArray.getChangingConfigurations());
        return i12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY;
    }

    public final float eszJ2B0a(TypedArray typedArray, int i10, float f10) {
        float dimension = typedArray.getDimension(i10, f10);
        q1ORKN(typedArray.getChangingConfigurations());
        return dimension;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Integer.hashCode(this.aXYSYCVY);
    }

    public final ColorStateList ivfTYNl(TypedArray typedArray, Resources.Theme theme, String str, int i10) {
        ColorStateList colorStateListELbhX59K = Lx1jI.eLbhX59K(typedArray, this.eszJ2B0a, theme, str, i10);
        q1ORKN(typedArray.getChangingConfigurations());
        return colorStateListELbhX59K;
    }

    public final int oZ7qYn(TypedArray typedArray, String str, int i10, int i11) {
        int iDUI84 = Lx1jI.dUI84(typedArray, this.eszJ2B0a, str, i10, i11);
        q1ORKN(typedArray.getChangingConfigurations());
        return iDUI84;
    }

    public final LNd998w osx7Pl0E(TypedArray typedArray, Resources.Theme theme, String str, int i10, int i11) {
        LNd998w lNd998wIvfTYNl = Lx1jI.ivfTYNl(typedArray, this.eszJ2B0a, theme, str, i10, i11);
        q1ORKN(typedArray.getChangingConfigurations());
        return lNd998wIvfTYNl;
    }

    public final void q1ORKN(int i10) {
        this.aXYSYCVY = i10 | this.aXYSYCVY;
    }

    public final TypedArray qLLw0g(Resources resources, Resources.Theme theme, AttributeSet attributeSet, int[] iArr) {
        TypedArray typedArrayQLLw0g = Lx1jI.qLLw0g(resources, theme, attributeSet, iArr);
        q1ORKN(typedArrayQLLw0g.getChangingConfigurations());
        return typedArrayQLLw0g;
    }

    public final String rjljd6i(TypedArray typedArray, int i10) {
        String string = typedArray.getString(i10);
        q1ORKN(typedArray.getChangingConfigurations());
        return string;
    }

    public String toString() {
        return "AndroidVectorParser(xmlParser=" + this.eszJ2B0a + ", config=" + this.aXYSYCVY + ')';
    }

    public final boolean zDWsfFRp(TypedArray typedArray, String str, int i10, boolean z10) {
        boolean zEszJ2B0a = Lx1jI.eszJ2B0a(typedArray, this.eszJ2B0a, str, i10, z10);
        q1ORKN(typedArray.getChangingConfigurations());
        return zEszJ2B0a;
    }

    public final XmlPullParser zPJpxWz() {
        return this.eszJ2B0a;
    }

    public /* synthetic */ MY3jR(XmlPullParser xmlPullParser, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(xmlPullParser, (i11 & 2) != 0 ? 0 : i10);
    }
}
