package net.one97.paytm.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.Editable;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextWatcher;
import android.text.method.SingleLineTransformationMethod;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class SFMiYa {
    public TextPaint aXYSYCVY;
    public float dUI84;
    public float eLbhX59K;
    public TextView eszJ2B0a;
    public float ivfTYNl;
    public boolean oZ7qYn;
    public float osx7Pl0E;
    public View.OnLayoutChangeListener q1ORKN;
    public TextWatcher qLLw0g;
    public boolean rjljd6i;
    public int zDWsfFRp;
    public ArrayList zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements TextWatcher {
        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
            SFMiYa.this.eLbhX59K();
        }

        public AAnYcst() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements View.OnLayoutChangeListener {
        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            SFMiYa.this.eLbhX59K();
        }

        public MY3jR() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface RFQ3AA8 {
        void zDWsfFRp(float f10, float f11);
    }

    public SFMiYa(TextView textView) {
        this.qLLw0g = new AAnYcst();
        this.q1ORKN = new MY3jR();
        float f10 = textView.getContext().getResources().getDisplayMetrics().scaledDensity;
        this.eszJ2B0a = textView;
        this.aXYSYCVY = new TextPaint();
        n84TFkA9(textView.getTextSize());
        this.zDWsfFRp = oZ7qYn(textView);
        this.ivfTYNl = f10 * 8.0f;
        this.osx7Pl0E = this.eLbhX59K;
        this.dUI84 = 0.5f;
    }

    public static int dUI84(CharSequence charSequence, TextPaint textPaint, float f10, float f11, DisplayMetrics displayMetrics) {
        textPaint.setTextSize(TypedValue.applyDimension(0, f10, displayMetrics));
        return new StaticLayout(charSequence, textPaint, (int) f11, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true).getLineCount();
    }

    public static SFMiYa ivfTYNl(TextView textView, AttributeSet attributeSet, int i10) {
        SFMiYa sFMiYa = new SFMiYa(textView);
        boolean z10 = true;
        if (attributeSet != null) {
            Context context = textView.getContext();
            int iZPJpxWz = (int) sFMiYa.zPJpxWz();
            float fQLLw0g = sFMiYa.qLLw0g();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.AutofitTextView, i10, 0);
            z10 = typedArrayObtainStyledAttributes.getBoolean(R.styleable.AutofitTextView_sizeToFit, true);
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(R.styleable.AutofitTextView_minTextSize, iZPJpxWz);
            float f10 = typedArrayObtainStyledAttributes.getFloat(R.styleable.AutofitTextView_precision, fQLLw0g);
            typedArrayObtainStyledAttributes.recycle();
            sFMiYa.rJCQt16(0, dimensionPixelSize).jAM6dcNA(f10);
        }
        sFMiYa.uTIfLNK0(z10);
        return sFMiYa;
    }

    public static int oZ7qYn(TextView textView) {
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (transformationMethod == null || !(transformationMethod instanceof SingleLineTransformationMethod)) {
            return textView.getMaxLines();
        }
        return 1;
    }

    public static float osx7Pl0E(CharSequence charSequence, TextPaint textPaint, float f10, int i10, float f11, float f12, float f13, DisplayMetrics displayMetrics) {
        StaticLayout staticLayout;
        int lineCount;
        CharSequence charSequence2;
        float lineWidth;
        float f14 = (f11 + f12) / 2.0f;
        textPaint.setTextSize(TypedValue.applyDimension(0, f14, displayMetrics));
        if (i10 != 1) {
            staticLayout = new StaticLayout(charSequence, textPaint, (int) f10, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            lineCount = staticLayout.getLineCount();
        } else {
            staticLayout = null;
            lineCount = 1;
        }
        StaticLayout staticLayout2 = staticLayout;
        if (lineCount <= i10) {
            if (lineCount < i10) {
                return osx7Pl0E(charSequence, textPaint, f10, i10, f14, f12, f13, displayMetrics);
            }
            if (i10 == 1) {
                charSequence2 = charSequence;
                lineWidth = textPaint.measureText(charSequence2, 0, charSequence.length());
            } else {
                charSequence2 = charSequence;
                lineWidth = 0.0f;
                for (int i11 = 0; i11 < lineCount; i11++) {
                    if (staticLayout2.getLineWidth(i11) > lineWidth) {
                        lineWidth = staticLayout2.getLineWidth(i11);
                    }
                }
            }
            float f15 = lineWidth;
            if (f12 - f11 >= f13) {
                if (f15 > f10) {
                    return osx7Pl0E(charSequence2, textPaint, f10, i10, f11, f14, f13, displayMetrics);
                }
                return f15 < f10 ? osx7Pl0E(charSequence, textPaint, f10, i10, f14, f12, f13, displayMetrics) : f14;
            }
        } else if (f12 - f11 >= f13) {
            return osx7Pl0E(charSequence, textPaint, f10, i10, f11, f14, f13, displayMetrics);
        }
        return f11;
    }

    public static void zDWsfFRp(TextView textView, TextPaint textPaint, float f10, float f11, int i10, float f12) {
        int width;
        if (i10 <= 0 || i10 == Integer.MAX_VALUE || (width = (textView.getWidth() - textView.getPaddingLeft()) - textView.getPaddingRight()) <= 0) {
            return;
        }
        CharSequence text = textView.getText();
        TransformationMethod transformationMethod = textView.getTransformationMethod();
        if (transformationMethod != null) {
            text = transformationMethod.getTransformation(text, textView);
        }
        Context context = textView.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        DisplayMetrics displayMetrics = system.getDisplayMetrics();
        textPaint.set(textView.getPaint());
        textPaint.setTextSize(f11);
        float fOsx7Pl0E = ((i10 != 1 || textPaint.measureText(text, 0, text.length()) <= ((float) width)) && dUI84(text, textPaint, f11, (float) width, displayMetrics) <= i10) ? f11 : osx7Pl0E(text, textPaint, width, i10, 0.0f, f11, f12, displayMetrics);
        if (fOsx7Pl0E < f10) {
            fOsx7Pl0E = f10;
        }
        textView.setTextSize(0, fOsx7Pl0E);
    }

    public SFMiYa aXYSYCVY(RFQ3AA8 rfq3aa8) {
        if (this.zPJpxWz == null) {
            this.zPJpxWz = new ArrayList();
        }
        this.zPJpxWz.add(rfq3aa8);
        return this;
    }

    public void bsO5Vo(int i10, float f10) {
        if (this.rjljd6i) {
            return;
        }
        Context context = this.eszJ2B0a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        n84TFkA9(TypedValue.applyDimension(i10, f10, system.getDisplayMetrics()));
    }

    public final void eLbhX59K() {
        float textSize = this.eszJ2B0a.getTextSize();
        this.rjljd6i = true;
        zDWsfFRp(this.eszJ2B0a, this.aXYSYCVY, this.ivfTYNl, this.osx7Pl0E, this.zDWsfFRp, this.dUI84);
        this.rjljd6i = false;
        float textSize2 = this.eszJ2B0a.getTextSize();
        if (textSize2 != textSize) {
            q1ORKN(textSize2, textSize);
        }
    }

    public SFMiYa jAM6dcNA(float f10) {
        if (this.dUI84 != f10) {
            this.dUI84 = f10;
            eLbhX59K();
        }
        return this;
    }

    public SFMiYa mTWLV(int i10, float f10) {
        Context context = this.eszJ2B0a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        rtsRj(TypedValue.applyDimension(i10, f10, system.getDisplayMetrics()));
        return this;
    }

    public final void n84TFkA9(float f10) {
        if (this.eLbhX59K != f10) {
            this.eLbhX59K = f10;
        }
    }

    public final void oyaOvpOs(float f10) {
        if (f10 != this.ivfTYNl) {
            this.ivfTYNl = f10;
            eLbhX59K();
        }
    }

    public final void q1ORKN(float f10, float f11) {
        ArrayList arrayList = this.zPJpxWz;
        if (arrayList == null) {
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((RFQ3AA8) it2.next()).zDWsfFRp(f10, f11);
        }
    }

    public float qLLw0g() {
        return this.dUI84;
    }

    public SFMiYa rJCQt16(int i10, float f10) {
        Context context = this.eszJ2B0a.getContext();
        Resources system = Resources.getSystem();
        if (context != null) {
            system = context.getResources();
        }
        oyaOvpOs(TypedValue.applyDimension(i10, f10, system.getDisplayMetrics()));
        return this;
    }

    public float rjljd6i() {
        return this.osx7Pl0E;
    }

    public final void rtsRj(float f10) {
        if (f10 != this.osx7Pl0E) {
            this.osx7Pl0E = f10;
            eLbhX59K();
        }
    }

    public SFMiYa uTIfLNK0(boolean z10) {
        if (this.oZ7qYn != z10) {
            this.oZ7qYn = z10;
            if (z10) {
                this.eszJ2B0a.addTextChangedListener(this.qLLw0g);
                this.eszJ2B0a.addOnLayoutChangeListener(this.q1ORKN);
                eLbhX59K();
                return this;
            }
            this.eszJ2B0a.removeTextChangedListener(this.qLLw0g);
            this.eszJ2B0a.removeOnLayoutChangeListener(this.q1ORKN);
            this.eszJ2B0a.setTextSize(0, this.eLbhX59K);
        }
        return this;
    }

    public SFMiYa uYRSwDm(int i10) {
        if (this.zDWsfFRp != i10) {
            this.zDWsfFRp = i10;
            eLbhX59K();
        }
        return this;
    }

    public SFMiYa yxejkub(float f10) {
        return mTWLV(2, f10);
    }

    public float zPJpxWz() {
        return this.ivfTYNl;
    }
}
