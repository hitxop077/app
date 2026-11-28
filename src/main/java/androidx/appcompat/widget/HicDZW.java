package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW {
    public final b23ek3.XbU7b aXYSYCVY;
    public final TextView eszJ2B0a;

    public HicDZW(TextView textView) {
        this.eszJ2B0a = textView;
        this.aXYSYCVY = new b23ek3.XbU7b(textView, false);
    }

    public boolean aXYSYCVY() {
        return this.aXYSYCVY.aXYSYCVY();
    }

    public void eLbhX59K(AttributeSet attributeSet, int i10) {
        TypedArray typedArrayObtainStyledAttributes = this.eszJ2B0a.getContext().obtainStyledAttributes(attributeSet, phbrmr.JQAVH.AppCompatTextView, i10, 0);
        try {
            int i11 = phbrmr.JQAVH.AppCompatTextView_emojiCompatEnabled;
            boolean z10 = typedArrayObtainStyledAttributes.hasValue(i11) ? typedArrayObtainStyledAttributes.getBoolean(i11, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            ivfTYNl(z10);
        } catch (Throwable th2) {
            typedArrayObtainStyledAttributes.recycle();
            throw th2;
        }
    }

    public InputFilter[] eszJ2B0a(InputFilter[] inputFilterArr) {
        return this.aXYSYCVY.eszJ2B0a(inputFilterArr);
    }

    public void ivfTYNl(boolean z10) {
        this.aXYSYCVY.zDWsfFRp(z10);
    }

    public TransformationMethod osx7Pl0E(TransformationMethod transformationMethod) {
        return this.aXYSYCVY.ivfTYNl(transformationMethod);
    }

    public void zDWsfFRp(boolean z10) {
        this.aXYSYCVY.eLbhX59K(z10);
    }
}
