package b23ek3;

import android.graphics.Rect;
import android.text.method.TransformationMethod;
import android.view.View;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class GU39Hcg implements TransformationMethod {
    public final TransformationMethod njNibPNp;

    public GU39Hcg(TransformationMethod transformationMethod) {
        this.njNibPNp = transformationMethod;
    }

    public TransformationMethod eszJ2B0a() {
        return this.njNibPNp;
    }

    @Override // android.text.method.TransformationMethod
    public CharSequence getTransformation(CharSequence charSequence, View view) {
        if (view.isInEditMode()) {
            return charSequence;
        }
        TransformationMethod transformationMethod = this.njNibPNp;
        if (transformationMethod != null) {
            charSequence = transformationMethod.getTransformation(charSequence, view);
        }
        return (charSequence == null || androidx.emoji2.text.RFQ3AA8.eLbhX59K().dUI84() != 1) ? charSequence : androidx.emoji2.text.RFQ3AA8.eLbhX59K().jAM6dcNA(charSequence);
    }

    @Override // android.text.method.TransformationMethod
    public void onFocusChanged(View view, CharSequence charSequence, boolean z10, int i10, Rect rect) {
        TransformationMethod transformationMethod = this.njNibPNp;
        if (transformationMethod != null) {
            transformationMethod.onFocusChanged(view, charSequence, z10, i10, rect);
        }
    }
}
