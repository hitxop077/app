package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.CheckBox;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AppCompatCheckBox extends CheckBox implements androidx.core.widget.VVpVRy {
    public final VI3TfJlk gmzPK;
    public final XbU7b njNibPNp;
    public final LNd998w vo5p9AUA;
    public HicDZW zYD7SXW6;

    public AppCompatCheckBox(Context context) {
        this(context, null);
    }

    private HicDZW getEmojiTextViewHelper() {
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = new HicDZW(this);
        }
        return this.zYD7SXW6;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        LNd998w lNd998w = this.vo5p9AUA;
        if (lNd998w != null) {
            lNd998w.aXYSYCVY();
        }
        VI3TfJlk vI3TfJlk = this.gmzPK;
        if (vI3TfJlk != null) {
            vI3TfJlk.aXYSYCVY();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        LNd998w lNd998w = this.vo5p9AUA;
        if (lNd998w != null) {
            return lNd998w.eLbhX59K();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        LNd998w lNd998w = this.vo5p9AUA;
        if (lNd998w != null) {
            return lNd998w.zDWsfFRp();
        }
        return null;
    }

    @Override // androidx.core.widget.VVpVRy
    public ColorStateList getSupportButtonTintList() {
        XbU7b xbU7b = this.njNibPNp;
        if (xbU7b != null) {
            return xbU7b.aXYSYCVY();
        }
        return null;
    }

    public PorterDuff.Mode getSupportButtonTintMode() {
        XbU7b xbU7b = this.njNibPNp;
        if (xbU7b != null) {
            return xbU7b.eLbhX59K();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.gmzPK.zPJpxWz();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.gmzPK.qLLw0g();
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().zDWsfFRp(z10);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        LNd998w lNd998w = this.vo5p9AUA;
        if (lNd998w != null) {
            lNd998w.osx7Pl0E(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        LNd998w lNd998w = this.vo5p9AUA;
        if (lNd998w != null) {
            lNd998w.dUI84(i10);
        }
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(Drawable drawable) {
        super.setButtonDrawable(drawable);
        XbU7b xbU7b = this.njNibPNp;
        if (xbU7b != null) {
            xbU7b.ivfTYNl();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        VI3TfJlk vI3TfJlk = this.gmzPK;
        if (vI3TfJlk != null) {
            vI3TfJlk.mTWLV();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        VI3TfJlk vI3TfJlk = this.gmzPK;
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
        LNd998w lNd998w = this.vo5p9AUA;
        if (lNd998w != null) {
            lNd998w.rjljd6i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        LNd998w lNd998w = this.vo5p9AUA;
        if (lNd998w != null) {
            lNd998w.zPJpxWz(mode);
        }
    }

    @Override // androidx.core.widget.VVpVRy
    public void setSupportButtonTintList(ColorStateList colorStateList) {
        XbU7b xbU7b = this.njNibPNp;
        if (xbU7b != null) {
            xbU7b.osx7Pl0E(colorStateList);
        }
    }

    @Override // androidx.core.widget.VVpVRy
    public void setSupportButtonTintMode(PorterDuff.Mode mode) {
        XbU7b xbU7b = this.njNibPNp;
        if (xbU7b != null) {
            xbU7b.dUI84(mode);
        }
    }

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.gmzPK.sMxPLer(colorStateList);
        this.gmzPK.aXYSYCVY();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.gmzPK.c1pvtY(mode);
        this.gmzPK.aXYSYCVY();
    }

    public AppCompatCheckBox(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.checkboxStyle);
    }

    public AppCompatCheckBox(Context context, AttributeSet attributeSet, int i10) {
        super(I1KGSb0S.aXYSYCVY(context), attributeSet, i10);
        RNKsLmd.eszJ2B0a(this, getContext());
        XbU7b xbU7b = new XbU7b(this);
        this.njNibPNp = xbU7b;
        xbU7b.zDWsfFRp(attributeSet, i10);
        LNd998w lNd998w = new LNd998w(this);
        this.vo5p9AUA = lNd998w;
        lNd998w.ivfTYNl(attributeSet, i10);
        VI3TfJlk vI3TfJlk = new VI3TfJlk(this);
        this.gmzPK = vI3TfJlk;
        vI3TfJlk.uTIfLNK0(attributeSet, i10);
        getEmojiTextViewHelper().eLbhX59K(attributeSet, i10);
    }

    @Override // android.widget.CompoundButton
    public void setButtonDrawable(int i10) {
        setButtonDrawable(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
    }
}
