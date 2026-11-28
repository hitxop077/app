package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AutoCompleteTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AppCompatAutoCompleteTextView extends AutoCompleteTextView {
    public static final int[] zYD7SXW6 = {R.attr.popupBackground};
    public final GU39Hcg gmzPK;
    public final LNd998w njNibPNp;
    public final VI3TfJlk vo5p9AUA;

    public AppCompatAutoCompleteTextView(Context context) {
        this(context, null);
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

    public void eszJ2B0a(GU39Hcg gU39Hcg) {
        KeyListener keyListener = getKeyListener();
        if (gU39Hcg.aXYSYCVY(keyListener)) {
            boolean zIsFocusable = super.isFocusable();
            boolean zIsClickable = super.isClickable();
            boolean zIsLongClickable = super.isLongClickable();
            int inputType = super.getInputType();
            KeyListener keyListenerEszJ2B0a = gU39Hcg.eszJ2B0a(keyListener);
            if (keyListenerEszJ2B0a == keyListener) {
                return;
            }
            super.setKeyListener(keyListenerEszJ2B0a);
            super.setRawInputType(inputType);
            super.setFocusable(zIsFocusable);
            super.setClickable(zIsClickable);
            super.setLongClickable(zIsLongClickable);
        }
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

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return this.gmzPK.ivfTYNl(JQAVH.eszJ2B0a(super.onCreateInputConnection(editorInfo), editorInfo, this), editorInfo);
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.Lx1jI.rtsRj(this, callback));
    }

    @Override // android.widget.AutoCompleteTextView
    public void setDropDownBackgroundResource(int i10) {
        setDropDownBackgroundDrawable(epklhjf.MY3jR.aXYSYCVY(getContext(), i10));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.gmzPK.osx7Pl0E(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.gmzPK.eszJ2B0a(keyListener));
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

    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.autoCompleteTextViewStyle);
    }

    public AppCompatAutoCompleteTextView(Context context, AttributeSet attributeSet, int i10) {
        super(I1KGSb0S.aXYSYCVY(context), attributeSet, i10);
        RNKsLmd.eszJ2B0a(this, getContext());
        UvR31Td uvR31TdBsO5Vo = UvR31Td.bsO5Vo(getContext(), attributeSet, zYD7SXW6, i10, 0);
        if (uvR31TdBsO5Vo.rtsRj(0)) {
            setDropDownBackgroundDrawable(uvR31TdBsO5Vo.dUI84(0));
        }
        uvR31TdBsO5Vo.c1pvtY();
        LNd998w lNd998w = new LNd998w(this);
        this.njNibPNp = lNd998w;
        lNd998w.ivfTYNl(attributeSet, i10);
        VI3TfJlk vI3TfJlk = new VI3TfJlk(this);
        this.vo5p9AUA = vI3TfJlk;
        vI3TfJlk.uTIfLNK0(attributeSet, i10);
        vI3TfJlk.aXYSYCVY();
        GU39Hcg gU39Hcg = new GU39Hcg(this);
        this.gmzPK = gU39Hcg;
        gU39Hcg.zDWsfFRp(attributeSet, i10);
        eszJ2B0a(gU39Hcg);
    }
}
