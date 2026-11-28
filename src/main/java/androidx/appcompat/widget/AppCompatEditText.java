package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.Editable;
import android.text.method.KeyListener;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.DragEvent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.EditText;
import androidx.core.view.B7egvu;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatEditText extends EditText implements androidx.core.view.UjGBKKw {
    private final GU39Hcg mAppCompatEmojiEditTextHelper;
    private final LNd998w mBackgroundTintHelper;
    private final androidx.core.widget.Bv3FS mDefaultOnReceiveContentListener;
    private MY3jR mSuperCaller;
    private final U080F mTextClassifierHelper;
    private final VI3TfJlk mTextHelper;

    /* JADX INFO: compiled from: Obfuscated */
    /* JADX INFO: loaded from: classes7.dex */
    public class MY3jR {
        public MY3jR() {
        }

        public void aXYSYCVY(TextClassifier textClassifier) {
            AppCompatEditText.super.setTextClassifier(textClassifier);
        }

        public TextClassifier eszJ2B0a() {
            return AppCompatEditText.super.getTextClassifier();
        }
    }

    public AppCompatEditText(Context context) {
        this(context, null);
    }

    private MY3jR getSuperCaller() {
        if (this.mSuperCaller == null) {
            this.mSuperCaller = new MY3jR();
        }
        return this.mSuperCaller;
    }

    @Override // android.widget.TextView, android.view.View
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

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.Lx1jI.jAM6dcNA(super.getCustomSelectionActionModeCallback());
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

    public ColorStateList getSupportCompoundDrawablesTintList() {
        return this.mTextHelper.zPJpxWz();
    }

    public PorterDuff.Mode getSupportCompoundDrawablesTintMode() {
        return this.mTextHelper.qLLw0g();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        U080F u080f;
        return (Build.VERSION.SDK_INT >= 28 || (u080f = this.mTextClassifierHelper) == null) ? getSuperCaller().eszJ2B0a() : u080f.eszJ2B0a();
    }

    public void initEmojiKeyListener(GU39Hcg gU39Hcg) {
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

    public boolean isEmojiCompatEnabled() {
        return this.mAppCompatEmojiEditTextHelper.eLbhX59K();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        String[] strArrWtGiK9b;
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.jAM6dcNA(this, inputConnectionOnCreateInputConnection, editorInfo);
        InputConnection inputConnectionEszJ2B0a = JQAVH.eszJ2B0a(inputConnectionOnCreateInputConnection, editorInfo, this);
        if (inputConnectionEszJ2B0a != null && Build.VERSION.SDK_INT <= 30 && (strArrWtGiK9b = B7egvu.wtGiK9b(this)) != null) {
            yve55m.RFQ3AA8.zDWsfFRp(editorInfo, strArrWtGiK9b);
            inputConnectionEszJ2B0a = yve55m.N1vNRFSd.eLbhX59K(this, inputConnectionEszJ2B0a, editorInfo);
        }
        return this.mAppCompatEmojiEditTextHelper.ivfTYNl(inputConnectionEszJ2B0a, editorInfo);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        if (VVpVRy.eszJ2B0a(this, dragEvent)) {
            return true;
        }
        return super.onDragEvent(dragEvent);
    }

    @Override // androidx.core.view.UjGBKKw
    public androidx.core.view.LNd998w onReceiveContent(androidx.core.view.LNd998w lNd998w) {
        return this.mDefaultOnReceiveContentListener.eszJ2B0a(this, lNd998w);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i10) {
        if (VVpVRy.aXYSYCVY(this, i10)) {
            return true;
        }
        return super.onTextContextMenuItem(i10);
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

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(androidx.core.widget.Lx1jI.rtsRj(this, callback));
    }

    public void setEmojiCompatEnabled(boolean z10) {
        this.mAppCompatEmojiEditTextHelper.osx7Pl0E(z10);
    }

    @Override // android.widget.TextView
    public void setKeyListener(KeyListener keyListener) {
        super.setKeyListener(this.mAppCompatEmojiEditTextHelper.eszJ2B0a(keyListener));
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

    public void setSupportCompoundDrawablesTintList(ColorStateList colorStateList) {
        this.mTextHelper.sMxPLer(colorStateList);
        this.mTextHelper.aXYSYCVY();
    }

    public void setSupportCompoundDrawablesTintMode(PorterDuff.Mode mode) {
        this.mTextHelper.c1pvtY(mode);
        this.mTextHelper.aXYSYCVY();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(Context context, int i10) {
        super.setTextAppearance(context, i10);
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.rJCQt16(context, i10);
        }
    }

    @Override // android.widget.TextView
    public void setTextClassifier(TextClassifier textClassifier) {
        U080F u080f;
        if (Build.VERSION.SDK_INT >= 28 || (u080f = this.mTextClassifierHelper) == null) {
            getSuperCaller().aXYSYCVY(textClassifier);
        } else {
            u080f.aXYSYCVY(textClassifier);
        }
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, phbrmr.MY3jR.editTextStyle);
    }

    @Override // android.widget.EditText, android.widget.TextView
    public Editable getText() {
        return Build.VERSION.SDK_INT >= 28 ? super.getText() : super.getEditableText();
    }

    public AppCompatEditText(Context context, AttributeSet attributeSet, int i10) {
        super(I1KGSb0S.aXYSYCVY(context), attributeSet, i10);
        RNKsLmd.eszJ2B0a(this, getContext());
        LNd998w lNd998w = new LNd998w(this);
        this.mBackgroundTintHelper = lNd998w;
        lNd998w.ivfTYNl(attributeSet, i10);
        VI3TfJlk vI3TfJlk = new VI3TfJlk(this);
        this.mTextHelper = vI3TfJlk;
        vI3TfJlk.uTIfLNK0(attributeSet, i10);
        vI3TfJlk.aXYSYCVY();
        this.mTextClassifierHelper = new U080F(this);
        this.mDefaultOnReceiveContentListener = new androidx.core.widget.Bv3FS();
        GU39Hcg gU39Hcg = new GU39Hcg(this);
        this.mAppCompatEmojiEditTextHelper = gU39Hcg;
        gU39Hcg.zDWsfFRp(attributeSet, i10);
        initEmojiKeyListener(gU39Hcg);
    }
}
