package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AppCompatTextView extends TextView {
    private final androidx.appcompat.widget.LNd998w mBackgroundTintHelper;
    private HicDZW mEmojiTextViewHelper;
    private boolean mIsSetTypefaceProcessing;
    private Future<wavr5b6k.VVpVRy> mPrecomputedTextFuture;
    private MY3jR mSuperCaller;
    private final U080F mTextClassifierHelper;
    private final VI3TfJlk mTextHelper;

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends RFQ3AA8 {
        public LNd998w() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.AAnYcst, androidx.appcompat.widget.AppCompatTextView.MY3jR
        public void qLLw0g(int i10, float f10) {
            AppCompatTextView.super.setLineHeight(i10, f10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        TextClassifier aXYSYCVY();

        void dUI84(int i10);

        int eLbhX59K();

        int eszJ2B0a();

        void ivfTYNl(int i10);

        void oZ7qYn(int[] iArr, int i10);

        int osx7Pl0E();

        int[] q1ORKN();

        void qLLw0g(int i10, float f10);

        void rjljd6i(int i10);

        void uTIfLNK0(TextClassifier textClassifier);

        void zDWsfFRp(int i10, int i11, int i12, int i13);

        int zPJpxWz();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends AAnYcst {
        public RFQ3AA8() {
            super();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.AAnYcst, androidx.appcompat.widget.AppCompatTextView.MY3jR
        public void ivfTYNl(int i10) {
            AppCompatTextView.super.setFirstBaselineToTopHeight(i10);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.AAnYcst, androidx.appcompat.widget.AppCompatTextView.MY3jR
        public void rjljd6i(int i10) {
            AppCompatTextView.super.setLastBaselineToBottomHeight(i10);
        }
    }

    public AppCompatTextView(Context context) {
        this(context, null);
    }

    private HicDZW getEmojiTextViewHelper() {
        if (this.mEmojiTextViewHelper == null) {
            this.mEmojiTextViewHelper = new HicDZW(this);
        }
        return this.mEmojiTextViewHelper;
    }

    @Override // android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        androidx.appcompat.widget.LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.aXYSYCVY();
        }
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.aXYSYCVY();
        }
    }

    @Override // android.widget.TextView
    public int getAutoSizeMaxTextSize() {
        if (AL02fFI.eLbhX59K) {
            return getSuperCaller().eLbhX59K();
        }
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            return vI3TfJlk.ivfTYNl();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeMinTextSize() {
        if (AL02fFI.eLbhX59K) {
            return getSuperCaller().eszJ2B0a();
        }
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            return vI3TfJlk.osx7Pl0E();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int getAutoSizeStepGranularity() {
        if (AL02fFI.eLbhX59K) {
            return getSuperCaller().osx7Pl0E();
        }
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            return vI3TfJlk.dUI84();
        }
        return -1;
    }

    @Override // android.widget.TextView
    public int[] getAutoSizeTextAvailableSizes() {
        if (AL02fFI.eLbhX59K) {
            return getSuperCaller().q1ORKN();
        }
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        return vI3TfJlk != null ? vI3TfJlk.oZ7qYn() : new int[0];
    }

    @Override // android.widget.TextView
    public int getAutoSizeTextType() {
        if (AL02fFI.eLbhX59K) {
            return getSuperCaller().zPJpxWz() == 1 ? 1 : 0;
        }
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            return vI3TfJlk.rjljd6i();
        }
        return 0;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return androidx.core.widget.Lx1jI.jAM6dcNA(super.getCustomSelectionActionModeCallback());
    }

    @Override // android.widget.TextView
    public int getFirstBaselineToTopHeight() {
        return androidx.core.widget.Lx1jI.aXYSYCVY(this);
    }

    @Override // android.widget.TextView
    public int getLastBaselineToBottomHeight() {
        return androidx.core.widget.Lx1jI.eLbhX59K(this);
    }

    public MY3jR getSuperCaller() {
        if (this.mSuperCaller == null) {
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 34) {
                this.mSuperCaller = new LNd998w();
            } else if (i10 >= 28) {
                this.mSuperCaller = new RFQ3AA8();
            } else if (i10 >= 26) {
                this.mSuperCaller = new AAnYcst();
            }
        }
        return this.mSuperCaller;
    }

    public ColorStateList getSupportBackgroundTintList() {
        androidx.appcompat.widget.LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            return lNd998w.eLbhX59K();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        androidx.appcompat.widget.LNd998w lNd998w = this.mBackgroundTintHelper;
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
    public CharSequence getText() {
        osx7Pl0E();
        return super.getText();
    }

    @Override // android.widget.TextView
    public TextClassifier getTextClassifier() {
        U080F u080f;
        return (Build.VERSION.SDK_INT >= 28 || (u080f = this.mTextClassifierHelper) == null) ? getSuperCaller().aXYSYCVY() : u080f.eszJ2B0a();
    }

    public wavr5b6k.VVpVRy.MY3jR getTextMetricsParamsCompat() {
        return androidx.core.widget.Lx1jI.dUI84(this);
    }

    public boolean isEmojiCompatEnabled() {
        return getEmojiTextViewHelper().aXYSYCVY();
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        this.mTextHelper.jAM6dcNA(this, inputConnectionOnCreateInputConnection, editorInfo);
        return JQAVH.eszJ2B0a(inputConnectionOnCreateInputConnection, editorInfo, this);
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i10 = Build.VERSION.SDK_INT;
        if (i10 < 30 || i10 >= 33 || !onCheckIsTextEditor()) {
            return;
        }
        ((InputMethodManager) getContext().getSystemService("input_method")).isActive(this);
    }

    @Override // android.widget.TextView, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.yxejkub(z10, i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i10, int i11) {
        osx7Pl0E();
        super.onMeasure(i10, i11);
    }

    @Override // android.widget.TextView
    public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        super.onTextChanged(charSequence, i10, i11, i12);
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk == null || AL02fFI.eLbhX59K || !vI3TfJlk.q1ORKN()) {
            return;
        }
        this.mTextHelper.eLbhX59K();
    }

    public final void osx7Pl0E() {
        Future<wavr5b6k.VVpVRy> future = this.mPrecomputedTextFuture;
        if (future != null) {
            try {
                this.mPrecomputedTextFuture = null;
                android.support.v4.media.MY3jR.eszJ2B0a(future.get());
                androidx.core.widget.Lx1jI.yxejkub(this, null);
            } catch (InterruptedException | ExecutionException unused) {
            }
        }
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z10) {
        super.setAllCaps(z10);
        getEmojiTextViewHelper().zDWsfFRp(z10);
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithConfiguration(int i10, int i11, int i12, int i13) throws IllegalArgumentException {
        if (AL02fFI.eLbhX59K) {
            getSuperCaller().zDWsfFRp(i10, i11, i12, i13);
            return;
        }
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.oyaOvpOs(i10, i11, i12, i13);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeUniformWithPresetSizes(int[] iArr, int i10) throws IllegalArgumentException {
        if (AL02fFI.eLbhX59K) {
            getSuperCaller().oZ7qYn(iArr, i10);
            return;
        }
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.n84TFkA9(iArr, i10);
        }
    }

    @Override // android.widget.TextView
    public void setAutoSizeTextTypeWithDefaults(int i10) {
        if (AL02fFI.eLbhX59K) {
            getSuperCaller().dUI84(i10);
            return;
        }
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.bsO5Vo(i10);
        }
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        androidx.appcompat.widget.LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.osx7Pl0E(drawable);
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i10) {
        super.setBackgroundResource(i10);
        androidx.appcompat.widget.LNd998w lNd998w = this.mBackgroundTintHelper;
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
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.mTWLV();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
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
        getEmojiTextViewHelper().ivfTYNl(z10);
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().eszJ2B0a(inputFilterArr));
    }

    @Override // android.widget.TextView
    public void setFirstBaselineToTopHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().ivfTYNl(i10);
        } else {
            androidx.core.widget.Lx1jI.qLLw0g(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLastBaselineToBottomHeight(int i10) {
        if (Build.VERSION.SDK_INT >= 28) {
            getSuperCaller().rjljd6i(i10);
        } else {
            androidx.core.widget.Lx1jI.q1ORKN(this, i10);
        }
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10) {
        androidx.core.widget.Lx1jI.uTIfLNK0(this, i10);
    }

    public void setPrecomputedText(wavr5b6k.VVpVRy vVpVRy) {
        androidx.core.widget.Lx1jI.yxejkub(this, vVpVRy);
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        androidx.appcompat.widget.LNd998w lNd998w = this.mBackgroundTintHelper;
        if (lNd998w != null) {
            lNd998w.rjljd6i(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        androidx.appcompat.widget.LNd998w lNd998w = this.mBackgroundTintHelper;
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
            getSuperCaller().uTIfLNK0(textClassifier);
        } else {
            u080f.aXYSYCVY(textClassifier);
        }
    }

    public void setTextFuture(Future<wavr5b6k.VVpVRy> future) {
        this.mPrecomputedTextFuture = future;
        if (future != null) {
            requestLayout();
        }
    }

    public void setTextMetricsParamsCompat(wavr5b6k.VVpVRy.MY3jR mY3jR) {
        androidx.core.widget.Lx1jI.rJCQt16(this, mY3jR);
    }

    @Override // android.widget.TextView
    public void setTextSize(int i10, float f10) {
        if (AL02fFI.eLbhX59K) {
            super.setTextSize(i10, f10);
            return;
        }
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.eTQUrp(i10, f10);
        }
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface, int i10) {
        if (this.mIsSetTypefaceProcessing) {
            return;
        }
        Typeface typefaceEszJ2B0a = (typeface == null || i10 <= 0) ? null : xg1i86h.Jg4Z0Io9.eszJ2B0a(getContext(), typeface, i10);
        this.mIsSetTypefaceProcessing = true;
        if (typefaceEszJ2B0a != null) {
            typeface = typefaceEszJ2B0a;
        }
        try {
            super.setTypeface(typeface, i10);
        } finally {
            this.mIsSetTypefaceProcessing = false;
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.textViewStyle);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int i10, float f10) {
        if (Build.VERSION.SDK_INT >= 34) {
            getSuperCaller().qLLw0g(i10, f10);
        } else {
            androidx.core.widget.Lx1jI.uYRSwDm(this, i10, f10);
        }
    }

    public AppCompatTextView(Context context, AttributeSet attributeSet, int i10) {
        super(I1KGSb0S.aXYSYCVY(context), attributeSet, i10);
        this.mIsSetTypefaceProcessing = false;
        this.mSuperCaller = null;
        RNKsLmd.eszJ2B0a(this, getContext());
        androidx.appcompat.widget.LNd998w lNd998w = new androidx.appcompat.widget.LNd998w(this);
        this.mBackgroundTintHelper = lNd998w;
        lNd998w.ivfTYNl(attributeSet, i10);
        VI3TfJlk vI3TfJlk = new VI3TfJlk(this);
        this.mTextHelper = vI3TfJlk;
        vI3TfJlk.uTIfLNK0(attributeSet, i10);
        vI3TfJlk.aXYSYCVY();
        this.mTextClassifierHelper = new U080F(this);
        getEmojiTextViewHelper().eLbhX59K(attributeSet, i10);
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesRelativeWithIntrinsicBounds(i10 != 0 ? epklhjf.MY3jR.aXYSYCVY(context, i10) : null, i11 != 0 ? epklhjf.MY3jR.aXYSYCVY(context, i11) : null, i12 != 0 ? epklhjf.MY3jR.aXYSYCVY(context, i12) : null, i13 != 0 ? epklhjf.MY3jR.aXYSYCVY(context, i13) : null);
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.mTWLV();
        }
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int i10, int i11, int i12, int i13) {
        Context context = getContext();
        setCompoundDrawablesWithIntrinsicBounds(i10 != 0 ? epklhjf.MY3jR.aXYSYCVY(context, i10) : null, i11 != 0 ? epklhjf.MY3jR.aXYSYCVY(context, i11) : null, i12 != 0 ? epklhjf.MY3jR.aXYSYCVY(context, i12) : null, i13 != 0 ? epklhjf.MY3jR.aXYSYCVY(context, i13) : null);
        VI3TfJlk vI3TfJlk = this.mTextHelper;
        if (vI3TfJlk != null) {
            vI3TfJlk.mTWLV();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements MY3jR {
        public AAnYcst() {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public TextClassifier aXYSYCVY() {
            return AppCompatTextView.super.getTextClassifier();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public void dUI84(int i10) {
            AppCompatTextView.super.setAutoSizeTextTypeWithDefaults(i10);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public int eLbhX59K() {
            return AppCompatTextView.super.getAutoSizeMaxTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public int eszJ2B0a() {
            return AppCompatTextView.super.getAutoSizeMinTextSize();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public void oZ7qYn(int[] iArr, int i10) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i10);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public int osx7Pl0E() {
            return AppCompatTextView.super.getAutoSizeStepGranularity();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public int[] q1ORKN() {
            return AppCompatTextView.super.getAutoSizeTextAvailableSizes();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public void uTIfLNK0(TextClassifier textClassifier) {
            AppCompatTextView.super.setTextClassifier(textClassifier);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public void zDWsfFRp(int i10, int i11, int i12, int i13) {
            AppCompatTextView.super.setAutoSizeTextTypeUniformWithConfiguration(i10, i11, i12, i13);
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public int zPJpxWz() {
            return AppCompatTextView.super.getAutoSizeTextType();
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public void ivfTYNl(int i10) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public void rjljd6i(int i10) {
        }

        @Override // androidx.appcompat.widget.AppCompatTextView.MY3jR
        public void qLLw0g(int i10, float f10) {
        }
    }
}
