package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.ToggleButton;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AppCompatToggleButton extends ToggleButton {
    public HicDZW gmzPK;
    public final LNd998w njNibPNp;
    public final VI3TfJlk vo5p9AUA;

    public AppCompatToggleButton(Context context) {
        this(context, null);
    }

    private HicDZW getEmojiTextViewHelper() {
        if (this.gmzPK == null) {
            this.gmzPK = new HicDZW(this);
        }
        return this.gmzPK;
    }

    @Override // android.widget.ToggleButton, android.widget.CompoundButton, android.widget.TextView, android.view.View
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

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().zDWsfFRp(z10);
    }

    @Override // android.widget.ToggleButton, android.view.View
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
    public void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
        if (vI3TfJlk != null) {
            vI3TfJlk.mTWLV();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
        VI3TfJlk vI3TfJlk = this.vo5p9AUA;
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

    public AppCompatToggleButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.buttonStyleToggle);
    }

    public AppCompatToggleButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        RNKsLmd.eszJ2B0a(this, getContext());
        LNd998w lNd998w = new LNd998w(this);
        this.njNibPNp = lNd998w;
        lNd998w.ivfTYNl(attributeSet, i10);
        VI3TfJlk vI3TfJlk = new VI3TfJlk(this);
        this.vo5p9AUA = vI3TfJlk;
        vI3TfJlk.uTIfLNK0(attributeSet, i10);
        getEmojiTextViewHelper().eLbhX59K(attributeSet, i10);
    }
}
