package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.CheckedTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AppCompatCheckedTextView extends CheckedTextView {
    public final VI3TfJlk gmzPK;
    public final N1vNRFSd njNibPNp;
    public final LNd998w vo5p9AUA;
    public HicDZW zYD7SXW6;

    public AppCompatCheckedTextView(Context context) {
        this(context, null);
    }

    private HicDZW getEmojiTextViewHelper() {
        if (this.zYD7SXW6 == null) {
            this.zYD7SXW6 = new HicDZW(this);
        }
        return this.zYD7SXW6;
    }

    @Override // android.widget.CheckedTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        VI3TfJlk vI3TfJlk = this.gmzPK;
        if (vI3TfJlk != null) {
            vI3TfJlk.aXYSYCVY();
        }
        LNd998w lNd998w = this.vo5p9AUA;
        if (lNd998w != null) {
            lNd998w.aXYSYCVY();
        }
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        if (n1vNRFSd != null) {
            n1vNRFSd.eszJ2B0a();
        }
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.Lx1jI.jAM6dcNA(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCheckMarkTintList() {
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        if (n1vNRFSd != null) {
            return n1vNRFSd.aXYSYCVY();
        }
        return null;
    }

    public PorterDuff.Mode getSupportCheckMarkTintMode() {
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        if (n1vNRFSd != null) {
            return n1vNRFSd.eLbhX59K();
        }
        return null;
    }

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.gmzPK.zPJpxWz();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.gmzPK.qLLw0g();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return JQAVH.eszJ2B0a(super.onCreateInputConnection(editorInfo), editorInfo, this);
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

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(Drawable drawable) {
        super.setCheckMarkDrawable(drawable);
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        if (n1vNRFSd != null) {
            n1vNRFSd.ivfTYNl();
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.Lx1jI.rtsRj(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        getEmojiTextViewHelper().ivfTYNl(z10);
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

    public void setSupportCheckMarkTintList(ColorStateList colorStateList) {
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        if (n1vNRFSd != null) {
            n1vNRFSd.osx7Pl0E(colorStateList);
        }
    }

    public void setSupportCheckMarkTintMode(PorterDuff.Mode mode) {
        N1vNRFSd n1vNRFSd = this.njNibPNp;
        if (n1vNRFSd != null) {
            n1vNRFSd.dUI84(mode);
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

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        VI3TfJlk vI3TfJlk = this.gmzPK;
        if (vI3TfJlk != null) {
            vI3TfJlk.rJCQt16(context, i10);
        }
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.checkedTextViewStyle);
    }

    public AppCompatCheckedTextView(Context context, AttributeSet attributeSet, int i10) {
        super(I1KGSb0S.aXYSYCVY(context), attributeSet, i10);
        RNKsLmd.eszJ2B0a(this, getContext());
        VI3TfJlk vI3TfJlk = new VI3TfJlk(this);
        this.gmzPK = vI3TfJlk;
        vI3TfJlk.uTIfLNK0(attributeSet, i10);
        vI3TfJlk.aXYSYCVY();
        LNd998w lNd998w = new LNd998w(this);
        this.vo5p9AUA = lNd998w;
        lNd998w.ivfTYNl(attributeSet, i10);
        N1vNRFSd n1vNRFSd = new N1vNRFSd(this);
        this.njNibPNp = n1vNRFSd;
        n1vNRFSd.zDWsfFRp(attributeSet, i10);
        getEmojiTextViewHelper().eLbhX59K(attributeSet, i10);
    }

    @Override // android.widget.CheckedTextView
    public void setCheckMarkDrawable(int i10) {
        setCheckMarkDrawable(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
    }
}
