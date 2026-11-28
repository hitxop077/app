package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatButton extends Button {
    public HicDZW gmzPK;
    public final LNd998w njNibPNp;
    public final VI3TfJlk vo5p9AUA;

    public AppCompatButton(Context context) {
        this(context, null);
    }

    private HicDZW getEmojiTextViewHelper() {
        if (this.gmzPK == null) {
            this.gmzPK = new HicDZW(this);
        }
        return this.gmzPK;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            lNd998w.aXYSYCVY();
        }
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            vI3TfJlk.aXYSYCVY();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AL02fFI.eLbhX59K) {
            return super.getAutoSizeMaxTextSize();
        }
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            return vI3TfJlk.ivfTYNl();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AL02fFI.eLbhX59K) {
            return super.getAutoSizeMinTextSize();
        }
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            return vI3TfJlk.osx7Pl0E();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AL02fFI.eLbhX59K) {
            return super.getAutoSizeStepGranularity();
        }
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            return vI3TfJlk.dUI84();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AL02fFI.eLbhX59K) {
            return super.getAutoSizeTextAvailableSizes();
        }
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        return vI3TfJlk != null ? vI3TfJlk.oZ7qYn() : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (AL02fFI.eLbhX59K) {
            return super.getAutoSizeTextType() == 1 ? 1 : 0;
        }
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            return vI3TfJlk.rjljd6i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.Lx1jI.jAM6dcNA(super.getCustomSelectionActionModeCallback());
    }

    public ColorStateList getSupportBackgroundTintList() {
        LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            return lNd998w.eLbhX59K();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            return lNd998w.zDWsfFRp();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.vo5p9AUA.zPJpxWz();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.vo5p9AUA.qLLw0g();
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(Button.class.getName());
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(Button.class.getName());
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            vI3TfJlk.yxejkub(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk == null || AL02fFI.eLbhX59K || !vI3TfJlk.q1ORKN()) {
            return;
        }
        this.vo5p9AUA.eLbhX59K();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().zDWsfFRp(z10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        if (AL02fFI.eLbhX59K) {
            super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
            return;
        }
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            vI3TfJlk.oyaOvpOs(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) throws IllegalArgumentException {
        if (AL02fFI.eLbhX59K) {
            super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
            return;
        }
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            vI3TfJlk.n84TFkA9(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (AL02fFI.eLbhX59K) {
            super.setAutoSizeTextTypeWithDefaults(i10);
            return;
        }
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            vI3TfJlk.bsO5Vo(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            lNd998w.osx7Pl0E(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            lNd998w.dUI84(i10);
        }
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.Lx1jI.rtsRj(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().ivfTYNl(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().eszJ2B0a(inputFilterArr));
    }

    public void setSupportAllCaps(boolean z10) {
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            vI3TfJlk.rtsRj(z10);
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            lNd998w.rjljd6i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        LNd998w lNd998w = this.njNibPNp;
        if (lNd998w != null) {
            lNd998w.zPJpxWz(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.vo5p9AUA.sMxPLer(colorStateList);
        this.vo5p9AUA.aXYSYCVY();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.vo5p9AUA.c1pvtY(mode);
        this.vo5p9AUA.aXYSYCVY();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            vI3TfJlk.rJCQt16(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (AL02fFI.eLbhX59K) {
            super.setTextSize(i10, f10);
            return;
        }
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            vI3TfJlk.eTQUrp(i10, f10);
        }
    }

    public AppCompatButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.buttonStyle);
    }

    public AppCompatButton(Context context, AttributeSet attributeSet, int i10) {
        super(I1KGSb0S.aXYSYCVY(context), attributeSet, i10);
        RNKsLmd.eszJ2B0a(this, getContext());
        LNd998w lNd998w = new LNd998w(this);
        this.njNibPNp = lNd998w;
        lNd998w.ivfTYNl(attributeSet, i10);
        VI3TfJlk vI3TfJlk = new VI3TfJlk(this);
        this.vo5p9AUA = vI3TfJlk;
        vI3TfJlk.uTIfLNK0(attributeSet, i10);
        vI3TfJlk.aXYSYCVY();
        getEmojiTextViewHelper().eLbhX59K(attributeSet, i10);
    }
}
