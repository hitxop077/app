package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class UvR31Td {
    public final TypedArray aXYSYCVY;
    public TypedValue eLbhX59K;
    public final Context eszJ2B0a;

    public UvR31Td(Context context, TypedArray typedArray) {
        this.eszJ2B0a = context;
        this.aXYSYCVY = typedArray;
    }

    public static UvR31Td bsO5Vo(Context context, AttributeSet attributeSet, int[] iArr, int i10, int i11) {
        return new UvR31Td(context, context.obtainStyledAttributes(attributeSet, iArr, i10, i11));
    }

    public static UvR31Td n84TFkA9(Context context, AttributeSet attributeSet, int[] iArr) {
        return new UvR31Td(context, context.obtainStyledAttributes(attributeSet, iArr));
    }

    public static UvR31Td oyaOvpOs(Context context, int i10, int[] iArr) {
        return new UvR31Td(context, context.obtainStyledAttributes(i10, iArr));
    }

    public int aXYSYCVY(int i10, int i11) {
        return this.aXYSYCVY.getColor(i10, i11);
    }

    public void c1pvtY() {
        this.aXYSYCVY.recycle();
    }

    public Drawable dUI84(int i10) {
        int resourceId;
        return (!this.aXYSYCVY.hasValue(i10) || (resourceId = this.aXYSYCVY.getResourceId(i10, 0)) == 0) ? this.aXYSYCVY.getDrawable(i10) : epklhjf.MY3jR.aXYSYCVY(this.eszJ2B0a, resourceId);
    }

    public ColorStateList eLbhX59K(int i10) {
        int resourceId;
        ColorStateList colorStateListEszJ2B0a;
        return (!this.aXYSYCVY.hasValue(i10) || (resourceId = this.aXYSYCVY.getResourceId(i10, 0)) == 0 || (colorStateListEszJ2B0a = epklhjf.MY3jR.eszJ2B0a(this.eszJ2B0a, resourceId)) == null) ? this.aXYSYCVY.getColorStateList(i10) : colorStateListEszJ2B0a;
    }

    public boolean eszJ2B0a(int i10, boolean z10) {
        return this.aXYSYCVY.getBoolean(i10, z10);
    }

    public int ivfTYNl(int i10, int i11) {
        return this.aXYSYCVY.getDimensionPixelOffset(i10, i11);
    }

    public TypedArray jAM6dcNA() {
        return this.aXYSYCVY;
    }

    public CharSequence mTWLV(int i10) {
        return this.aXYSYCVY.getText(i10);
    }

    public Drawable oZ7qYn(int i10) {
        int resourceId;
        if (!this.aXYSYCVY.hasValue(i10) || (resourceId = this.aXYSYCVY.getResourceId(i10, 0)) == 0) {
            return null;
        }
        return W7Cnq5.aXYSYCVY().zDWsfFRp(this.eszJ2B0a, resourceId, true);
    }

    public int osx7Pl0E(int i10, int i11) {
        return this.aXYSYCVY.getDimensionPixelSize(i10, i11);
    }

    public int q1ORKN(int i10, int i11) {
        return this.aXYSYCVY.getInteger(i10, i11);
    }

    public int qLLw0g(int i10, int i11) {
        return this.aXYSYCVY.getInt(i10, i11);
    }

    public CharSequence[] rJCQt16(int i10) {
        return this.aXYSYCVY.getTextArray(i10);
    }

    public float rjljd6i(int i10, float f10) {
        return this.aXYSYCVY.getFloat(i10, f10);
    }

    public boolean rtsRj(int i10) {
        return this.aXYSYCVY.hasValue(i10);
    }

    public TypedValue sMxPLer(int i10) {
        return this.aXYSYCVY.peekValue(i10);
    }

    public int uTIfLNK0(int i10, int i11) {
        return this.aXYSYCVY.getLayoutDimension(i10, i11);
    }

    public int uYRSwDm(int i10, int i11) {
        return this.aXYSYCVY.getResourceId(i10, i11);
    }

    public String yxejkub(int i10) {
        return this.aXYSYCVY.getString(i10);
    }

    public float zDWsfFRp(int i10, float f10) {
        return this.aXYSYCVY.getDimension(i10, f10);
    }

    public Typeface zPJpxWz(int i10, int i11, z6zhp7pd.GU39Hcg.XbU7b xbU7b) {
        int resourceId = this.aXYSYCVY.getResourceId(i10, 0);
        if (resourceId == 0) {
            return null;
        }
        if (this.eLbhX59K == null) {
            this.eLbhX59K = new TypedValue();
        }
        return z6zhp7pd.GU39Hcg.rjljd6i(this.eszJ2B0a, resourceId, this.eLbhX59K, i11, xbU7b);
    }
}
