package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.TextView;
import androidx.core.view.B7egvu;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.IntCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Gyx10a {
    public static final RectF q1ORKN = new RectF();
    public static ConcurrentHashMap uTIfLNK0 = new ConcurrentHashMap();
    public TextPaint oZ7qYn;
    public final LNd998w qLLw0g;
    public final TextView rjljd6i;
    public final Context zPJpxWz;
    public int eszJ2B0a = 0;
    public boolean aXYSYCVY = false;
    public float eLbhX59K = -1.0f;
    public float zDWsfFRp = -1.0f;
    public float ivfTYNl = -1.0f;
    public int[] osx7Pl0E = new int[0];
    public boolean dUI84 = false;

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends LNd998w {
        @Override // androidx.appcompat.widget.Gyx10a.LNd998w
        public void eszJ2B0a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection((TextDirectionHeuristic) Gyx10a.uTIfLNK0(textView, "getTextDirectionHeuristic", TextDirectionHeuristics.FIRSTSTRONG_LTR));
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w {
        public boolean aXYSYCVY(TextView textView) {
            return ((Boolean) Gyx10a.uTIfLNK0(textView, "getHorizontallyScrolling", Boolean.FALSE)).booleanValue();
        }

        public abstract void eszJ2B0a(StaticLayout.Builder builder, TextView textView);
    }

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public static final class MY3jR {
        public static StaticLayout eszJ2B0a(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11, TextView textView, TextPaint textPaint, LNd998w lNd998w) {
            StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequence, 0, charSequence.length(), textPaint, i10);
            StaticLayout.Builder hyphenationFrequency = builderObtain.setAlignment(alignment).setLineSpacing(textView.getLineSpacingExtra(), textView.getLineSpacingMultiplier()).setIncludePad(textView.getIncludeFontPadding()).setBreakStrategy(textView.getBreakStrategy()).setHyphenationFrequency(textView.getHyphenationFrequency());
            if (i11 == -1) {
                i11 = IntCompanionObject.MAX_VALUE;
            }
            hyphenationFrequency.setMaxLines(i11);
            try {
                lNd998w.eszJ2B0a(builderObtain, textView);
            } catch (ClassCastException unused) {
            }
            return builderObtain.build();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends AAnYcst {
        @Override // androidx.appcompat.widget.Gyx10a.LNd998w
        public boolean aXYSYCVY(TextView textView) {
            return textView.isHorizontallyScrollable();
        }

        @Override // androidx.appcompat.widget.Gyx10a.AAnYcst, androidx.appcompat.widget.Gyx10a.LNd998w
        public void eszJ2B0a(StaticLayout.Builder builder, TextView textView) {
            builder.setTextDirection(textView.getTextDirectionHeuristic());
        }
    }

    public Gyx10a(TextView textView) {
        this.rjljd6i = textView;
        this.zPJpxWz = textView.getContext();
        if (Build.VERSION.SDK_INT >= 29) {
            this.qLLw0g = new RFQ3AA8();
        } else {
            this.qLLw0g = new AAnYcst();
        }
    }

    public static Method qLLw0g(String str) {
        try {
            Method declaredMethod = (Method) uTIfLNK0.get(str);
            if (declaredMethod == null && (declaredMethod = TextView.class.getDeclaredMethod(str, null)) != null) {
                declaredMethod.setAccessible(true);
                uTIfLNK0.put(str, declaredMethod);
            }
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    public static Object uTIfLNK0(Object obj, String str, Object obj2) {
        try {
            return qLLw0g(str).invoke(obj, null);
        } catch (Exception unused) {
            return obj2;
        }
    }

    public final int[] aXYSYCVY(int[] iArr) {
        int length = iArr.length;
        if (length != 0) {
            Arrays.sort(iArr);
            ArrayList arrayList = new ArrayList();
            for (int i10 : iArr) {
                if (i10 > 0 && Collections.binarySearch(arrayList, Integer.valueOf(i10)) < 0) {
                    arrayList.add(Integer.valueOf(i10));
                }
            }
            if (length != arrayList.size()) {
                int size = arrayList.size();
                int[] iArr2 = new int[size];
                for (int i11 = 0; i11 < size; i11++) {
                    iArr2[i11] = ((Integer) arrayList.get(i11)).intValue();
                }
                return iArr2;
            }
        }
        return iArr;
    }

    public final void bsO5Vo(TypedArray typedArray) {
        int length = typedArray.length();
        int[] iArr = new int[length];
        if (length > 0) {
            for (int i10 = 0; i10 < length; i10++) {
                iArr[i10] = typedArray.getDimensionPixelSize(i10, -1);
            }
            this.osx7Pl0E = aXYSYCVY(iArr);
            sMxPLer();
        }
    }

    public final boolean c1pvtY(int i10, RectF rectF) {
        CharSequence transformation;
        CharSequence text = this.rjljd6i.getText();
        TransformationMethod transformationMethod = this.rjljd6i.getTransformationMethod();
        if (transformationMethod != null && (transformation = transformationMethod.getTransformation(text, this.rjljd6i)) != null) {
            text = transformation;
        }
        int maxLines = this.rjljd6i.getMaxLines();
        q1ORKN(i10);
        StaticLayout staticLayoutZDWsfFRp = zDWsfFRp(text, (Layout.Alignment) uTIfLNK0(this.rjljd6i, "getLayoutAlignment", Layout.Alignment.ALIGN_NORMAL), Math.round(rectF.right), maxLines);
        return (maxLines == -1 || (staticLayoutZDWsfFRp.getLineCount() <= maxLines && staticLayoutZDWsfFRp.getLineEnd(staticLayoutZDWsfFRp.getLineCount() - 1) == text.length())) && ((float) staticLayoutZDWsfFRp.getHeight()) <= rectF.bottom;
    }

    public int dUI84() {
        return Math.round(this.zDWsfFRp);
    }

    public final boolean eImdmIyv() {
        return !(this.rjljd6i instanceof AppCompatEditText);
    }

    public final void eLbhX59K() {
        this.eszJ2B0a = 0;
        this.zDWsfFRp = -1.0f;
        this.ivfTYNl = -1.0f;
        this.eLbhX59K = -1.0f;
        this.osx7Pl0E = new int[0];
        this.aXYSYCVY = false;
    }

    public void eszJ2B0a() {
        if (uYRSwDm()) {
            if (this.aXYSYCVY) {
                if (this.rjljd6i.getMeasuredHeight() <= 0 || this.rjljd6i.getMeasuredWidth() <= 0) {
                    return;
                }
                int measuredWidth = this.qLLw0g.aXYSYCVY(this.rjljd6i) ? 1048576 : (this.rjljd6i.getMeasuredWidth() - this.rjljd6i.getTotalPaddingLeft()) - this.rjljd6i.getTotalPaddingRight();
                int height = (this.rjljd6i.getHeight() - this.rjljd6i.getCompoundPaddingBottom()) - this.rjljd6i.getCompoundPaddingTop();
                if (measuredWidth <= 0 || height <= 0) {
                    return;
                }
                RectF rectF = q1ORKN;
                synchronized (rectF) {
                    try {
                        rectF.setEmpty();
                        rectF.right = measuredWidth;
                        rectF.bottom = height;
                        float fIvfTYNl = ivfTYNl(rectF);
                        if (fIvfTYNl != this.rjljd6i.getTextSize()) {
                            oyaOvpOs(0, fIvfTYNl);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
            this.aXYSYCVY = true;
        }
    }

    public final int ivfTYNl(RectF rectF) {
        int length = this.osx7Pl0E.length;
        if (length == 0) {
            throw new IllegalStateException("No available text sizes to choose from.");
        }
        int i10 = 1;
        int i11 = length - 1;
        int i12 = 0;
        while (i10 <= i11) {
            int i13 = (i10 + i11) / 2;
            if (c1pvtY(this.osx7Pl0E[i13], rectF)) {
                int i14 = i13 + 1;
                i12 = i10;
                i10 = i14;
            } else {
                i12 = i13 - 1;
                i11 = i12;
            }
        }
        return this.osx7Pl0E[i12];
    }

    public void jAM6dcNA(int i10) {
        if (eImdmIyv()) {
            if (i10 == 0) {
                eLbhX59K();
                return;
            }
            if (i10 != 1) {
                throw new IllegalArgumentException("Unknown auto-size text type: " + i10);
            }
            DisplayMetrics displayMetrics = this.zPJpxWz.getResources().getDisplayMetrics();
            mK94T(TypedValue.applyDimension(2, 12.0f, displayMetrics), TypedValue.applyDimension(2, 112.0f, displayMetrics), 1.0f);
            if (n84TFkA9()) {
                eszJ2B0a();
            }
        }
    }

    public final void mK94T(float f10, float f11, float f12) {
        if (f10 <= 0.0f) {
            throw new IllegalArgumentException("Minimum auto-size text size (" + f10 + "px) is less or equal to (0px)");
        }
        if (f11 <= f10) {
            throw new IllegalArgumentException("Maximum auto-size text size (" + f11 + "px) is less or equal to minimum auto-size text size (" + f10 + "px)");
        }
        if (f12 <= 0.0f) {
            throw new IllegalArgumentException("The auto-size step granularity (" + f12 + "px) is less or equal to (0px)");
        }
        this.eszJ2B0a = 1;
        this.zDWsfFRp = f10;
        this.ivfTYNl = f11;
        this.eLbhX59K = f12;
        this.dUI84 = false;
    }

    public void mTWLV(int i10, int i11, int i12, int i13) {
        if (eImdmIyv()) {
            DisplayMetrics displayMetrics = this.zPJpxWz.getResources().getDisplayMetrics();
            mK94T(TypedValue.applyDimension(i13, i10, displayMetrics), TypedValue.applyDimension(i13, i11, displayMetrics), TypedValue.applyDimension(i13, i12, displayMetrics));
            if (n84TFkA9()) {
                eszJ2B0a();
            }
        }
    }

    public final boolean n84TFkA9() {
        if (eImdmIyv() && this.eszJ2B0a == 1) {
            if (!this.dUI84 || this.osx7Pl0E.length == 0) {
                int iFloor = ((int) Math.floor((this.ivfTYNl - this.zDWsfFRp) / this.eLbhX59K)) + 1;
                int[] iArr = new int[iFloor];
                for (int i10 = 0; i10 < iFloor; i10++) {
                    iArr[i10] = Math.round(this.zDWsfFRp + (i10 * this.eLbhX59K));
                }
                this.osx7Pl0E = aXYSYCVY(iArr);
            }
            this.aXYSYCVY = true;
        } else {
            this.aXYSYCVY = false;
        }
        return this.aXYSYCVY;
    }

    public int oZ7qYn() {
        return Math.round(this.eLbhX59K);
    }

    public int osx7Pl0E() {
        return Math.round(this.ivfTYNl);
    }

    public void oyaOvpOs(int i10, float f10) {
        Context context = this.zPJpxWz;
        rtsRj(TypedValue.applyDimension(i10, f10, (context == null ? Resources.getSystem() : context.getResources()).getDisplayMetrics()));
    }

    public void q1ORKN(int i10) {
        TextPaint textPaint = this.oZ7qYn;
        if (textPaint == null) {
            this.oZ7qYn = new TextPaint();
        } else {
            textPaint.reset();
        }
        this.oZ7qYn.set(this.rjljd6i.getPaint());
        this.oZ7qYn.setTextSize(i10);
    }

    public void rJCQt16(int[] iArr, int i10) {
        if (eImdmIyv()) {
            int length = iArr.length;
            if (length > 0) {
                int[] iArrCopyOf = new int[length];
                if (i10 == 0) {
                    iArrCopyOf = Arrays.copyOf(iArr, length);
                } else {
                    DisplayMetrics displayMetrics = this.zPJpxWz.getResources().getDisplayMetrics();
                    for (int i11 = 0; i11 < length; i11++) {
                        iArrCopyOf[i11] = Math.round(TypedValue.applyDimension(i10, iArr[i11], displayMetrics));
                    }
                }
                this.osx7Pl0E = aXYSYCVY(iArrCopyOf);
                if (!sMxPLer()) {
                    throw new IllegalArgumentException("None of the preset sizes is valid: " + Arrays.toString(iArr));
                }
            } else {
                this.dUI84 = false;
            }
            if (n84TFkA9()) {
                eszJ2B0a();
            }
        }
    }

    public int[] rjljd6i() {
        return this.osx7Pl0E;
    }

    public final void rtsRj(float f10) {
        if (f10 != this.rjljd6i.getPaint().getTextSize()) {
            this.rjljd6i.getPaint().setTextSize(f10);
            boolean zIsInLayout = this.rjljd6i.isInLayout();
            if (this.rjljd6i.getLayout() != null) {
                this.aXYSYCVY = false;
                try {
                    Method methodQLLw0g = qLLw0g("nullLayouts");
                    if (methodQLLw0g != null) {
                        methodQLLw0g.invoke(this.rjljd6i, null);
                    }
                } catch (Exception unused) {
                }
                if (zIsInLayout) {
                    this.rjljd6i.forceLayout();
                } else {
                    this.rjljd6i.requestLayout();
                }
                this.rjljd6i.invalidate();
            }
        }
    }

    public final boolean sMxPLer() {
        int[] iArr = this.osx7Pl0E;
        int length = iArr.length;
        boolean z10 = length > 0;
        this.dUI84 = z10;
        if (z10) {
            this.eszJ2B0a = 1;
            this.zDWsfFRp = iArr[0];
            this.ivfTYNl = iArr[length - 1];
            this.eLbhX59K = -1.0f;
        }
        return z10;
    }

    public boolean uYRSwDm() {
        return eImdmIyv() && this.eszJ2B0a != 0;
    }

    public void yxejkub(AttributeSet attributeSet, int i10) {
        int resourceId;
        Context context = this.zPJpxWz;
        int[] iArr = phbrmr.JQAVH.AppCompatTextView;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        TextView textView = this.rjljd6i;
        B7egvu.ajI4U(textView, textView.getContext(), iArr, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        int i11 = phbrmr.JQAVH.AppCompatTextView_autoSizeTextType;
        if (typedArrayObtainStyledAttributes.hasValue(i11)) {
            this.eszJ2B0a = typedArrayObtainStyledAttributes.getInt(i11, 0);
        }
        int i12 = phbrmr.JQAVH.AppCompatTextView_autoSizeStepGranularity;
        float dimension = typedArrayObtainStyledAttributes.hasValue(i12) ? typedArrayObtainStyledAttributes.getDimension(i12, -1.0f) : -1.0f;
        int i13 = phbrmr.JQAVH.AppCompatTextView_autoSizeMinTextSize;
        float dimension2 = typedArrayObtainStyledAttributes.hasValue(i13) ? typedArrayObtainStyledAttributes.getDimension(i13, -1.0f) : -1.0f;
        int i14 = phbrmr.JQAVH.AppCompatTextView_autoSizeMaxTextSize;
        float dimension3 = typedArrayObtainStyledAttributes.hasValue(i14) ? typedArrayObtainStyledAttributes.getDimension(i14, -1.0f) : -1.0f;
        int i15 = phbrmr.JQAVH.AppCompatTextView_autoSizePresetSizes;
        if (typedArrayObtainStyledAttributes.hasValue(i15) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(i15, 0)) > 0) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(resourceId);
            bsO5Vo(typedArrayObtainTypedArray);
            typedArrayObtainTypedArray.recycle();
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!eImdmIyv()) {
            this.eszJ2B0a = 0;
            return;
        }
        if (this.eszJ2B0a == 1) {
            if (!this.dUI84) {
                DisplayMetrics displayMetrics = this.zPJpxWz.getResources().getDisplayMetrics();
                if (dimension2 == -1.0f) {
                    dimension2 = TypedValue.applyDimension(2, 12.0f, displayMetrics);
                }
                if (dimension3 == -1.0f) {
                    dimension3 = TypedValue.applyDimension(2, 112.0f, displayMetrics);
                }
                if (dimension == -1.0f) {
                    dimension = 1.0f;
                }
                mK94T(dimension2, dimension3, dimension);
            }
            n84TFkA9();
        }
    }

    public StaticLayout zDWsfFRp(CharSequence charSequence, Layout.Alignment alignment, int i10, int i11) {
        return MY3jR.eszJ2B0a(charSequence, alignment, i10, i11, this.rjljd6i, this.oZ7qYn, this.qLLw0g);
    }

    public int zPJpxWz() {
        return this.eszJ2B0a;
    }
}
