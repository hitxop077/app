package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.RadioButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AppCompatRadioButton extends RadioButton implements androidx.core.widget.VVpVRy {
    private HicDZW mAppCompatEmojiTextHelper;
    private final LNd998w mBackgroundTintHelper;
    private final XbU7b mCompoundButtonHelper;
    private final VI3TfJlk mTextHelper;

    public AppCompatRadioButton(Context context) {
        this(context, null);
    }

    private HicDZW getEmojiTextViewHelper() {
        if (this.mAppCompatEmojiTextHelper == null) {
            this.mAppCompatEmojiTextHelper = new HicDZW(this);
        }
        return this.mAppCompatEmojiTextHelper;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.aXYSYCVY();
        }
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.aXYSYCVY();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            return lNd998w.eLbhX59K();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            return lNd998w.zDWsfFRp();
        }
        return null;
    }

    @Override // androidx.core.widget.VVpVRy
    public ColorStateList getSupportButtonTintList() {
        XbU7b xbU7b = this.mCompoundButtonHelper;
        if (xbU7b != null) {
            return xbU7b.aXYSYCVY();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        XbU7b xbU7b = this.mCompoundButtonHelper;
        if (xbU7b != null) {
            return xbU7b.eLbhX59K();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.zPJpxWz();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.qLLw0g();
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().aXYSYCVY();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().zDWsfFRp(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.osx7Pl0E(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.dUI84(i10);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        XbU7b xbU7b = this.mCompoundButtonHelper;
        if (xbU7b != null) {
            xbU7b.ivfTYNl();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.mTWLV();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.mTWLV();
        }
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().ivfTYNl(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().eszJ2B0a(inputFilterArr));
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.rjljd6i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.zPJpxWz(mode);
        }
    }

    @Override // androidx.core.widget.VVpVRy
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        XbU7b xbU7b = this.mCompoundButtonHelper;
        if (xbU7b != null) {
            xbU7b.osx7Pl0E(colorStateList);
        }
    }

    @Override // androidx.core.widget.VVpVRy
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        XbU7b xbU7b = this.mCompoundButtonHelper;
        if (xbU7b != null) {
            xbU7b.dUI84(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.sMxPLer(colorStateList);
        this.mTextHelper.aXYSYCVY();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.c1pvtY(mode);
        this.mTextHelper.aXYSYCVY();
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.radioButtonStyle);
    }

    public AppCompatRadioButton(Context context, AttributeSet attributeSet, int i10) {
        super(I1KGSb0S.aXYSYCVY(context), attributeSet, i10);
        RNKsLmd.eszJ2B0a(this, getContext());
        XbU7b xbU7b = new XbU7b(this);
        this.mCompoundButtonHelper = xbU7b;
        xbU7b.zDWsfFRp(attributeSet, i10);
        LNd998w lNd998w = new LNd998w(this);
        this.mBackgroundTintHelper = lNd998w;
        lNd998w.ivfTYNl(attributeSet, i10);
        VI3TfJlk vI3TfJlk = new VI3TfJlk(this);
        this.mTextHelper = vI3TfJlk;
        vI3TfJlk.uTIfLNK0(attributeSet, i10);
        getEmojiTextViewHelper().eLbhX59K(attributeSet, i10);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
    }
}
