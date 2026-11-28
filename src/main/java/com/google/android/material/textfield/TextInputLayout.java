package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityEvent;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.UvR31Td;
import androidx.core.view.B7egvu;
import androidx.customview.view.AbsSavedState;
import androidx.transition.Fade;
import com.google.android.material.internal.CheckableImageButton;
import java.util.Iterator;
import java.util.LinkedHashSet;
import net.one97.paytm.nativesdk.emiSubvention.utils.EmiUtil;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class TextInputLayout extends LinearLayout implements ViewTreeObserver.OnGlobalLayoutListener {
    public static final int cVvgdo = g13xi.Bv3FS.Widget_Design_TextInputLayout;
    public static final int[][] d2pAT = {new int[]{R.attr.state_pressed}, new int[0]};
    public Fade aunfN;
    public ValueAnimator b1ifR025;
    public boolean bBHqyf;
    public ColorStateList c7YX1WU9;
    public TextView cOkM2;
    public int cYUiV;
    public int ca3iT;
    public int dNE3s;
    public int dUMDR3;
    public int e6J7pX;
    public ColorStateList egwiL;
    public int fUgw8K;
    public int fdmP9GD;
    public Drawable fhDfH;
    public int fuOP47Cb;
    public int gCEutX;
    public StateListDrawable gWHlGdCk;
    public final NUIvmoc gmzPK;
    public int gzG2nSGx;
    public boolean hPPIn;
    public final JmXmcSi i2VlO;
    public q2br1ibc.HicDZW iAc5tE;
    public int iKLSkMU1;
    public int iSYsk6K;
    public ColorStateList j22Ow9vN;
    public final Rect jG3Kcwxd;
    public boolean jLPNJQ;
    public ColorStateList jac3rpKK;
    public q2br1ibc.HicDZW jjhZYMmG;
    public TextView kEFka3;
    public boolean kTQyJgB;
    public Typeface lMYBjm1Z;
    public CharSequence lw3QOa;
    public Fade lxTJQA;
    public final com.google.android.material.internal.AAnYcst mMP995;
    public boolean mmRtg;
    public int n9X1Hwmn;
    public ColorStateList nhkrxQ;
    public final FrameLayout njNibPNp;
    public int p6iT88D;
    public ColorStateList pJRO5;
    public final Rect pLwVUFgf;
    public int pl7gz;
    public int pz7TsV;
    public int qIFPdAS;
    public boolean qLTwSRg;
    public boolean qOG2riO;
    public final int qfNLGfG;
    public int rIHX3;
    public q2br1ibc.HicDZW rNBr2J6;
    public int rVVCuD;
    public int rpQQ1bZ;
    public int sRtu3PUY;
    public ColorStateList t6vEnjR;
    public CharSequence tEbMphw;
    public q2br1ibc.HicDZW tsE7SX;
    public ColorStateList unpHX;
    public int utI2b6;
    public boolean v5dmPkk;
    public Drawable v89owQ;
    public boolean vdTItb1;
    public final LksRT6 vo5p9AUA;
    public int vskcqLTQ;
    public int vuQglJb;
    public boolean vzUOf;
    public final LinkedHashSet w8CBmK;
    public boolean wF4dOnYr;
    public boolean x1WJE9FH;
    public final RectF x7Pg0Y;
    public q2br1ibc.SFMiYa xDFeab8G;
    public CharSequence xINpNt2d;
    public int xKNXp;
    public N1vNRFSd xnFvJEz;
    public Drawable yTL1Gt;
    public int ytgMq;
    public EditText zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public AAnYcst() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.gmzPK.oZ7qYn();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends androidx.core.view.MY3jR {
        public final TextInputLayout eszJ2B0a;

        public LNd998w(TextInputLayout textInputLayout) {
            this.eszJ2B0a = textInputLayout;
        }

        @Override // androidx.core.view.MY3jR
        public void onInitializeAccessibilityNodeInfo(View view, n61oxo9k.LksRT6 lksRT6) {
            super.onInitializeAccessibilityNodeInfo(view, lksRT6);
            EditText editText = this.eszJ2B0a.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.eszJ2B0a.getHint();
            CharSequence error = this.eszJ2B0a.getError();
            CharSequence placeholderText = this.eszJ2B0a.getPlaceholderText();
            int counterMaxLength = this.eszJ2B0a.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.eszJ2B0a.getCounterOverflowDescription();
            boolean zIsEmpty = TextUtils.isEmpty(text);
            boolean zIsEmpty2 = TextUtils.isEmpty(hint);
            boolean zRrOpSI = this.eszJ2B0a.rrOpSI();
            boolean zIsEmpty3 = TextUtils.isEmpty(error);
            boolean z10 = (zIsEmpty3 && TextUtils.isEmpty(counterOverflowDescription)) ? false : true;
            String string = !zIsEmpty2 ? hint.toString() : "";
            this.eszJ2B0a.vo5p9AUA.eTQUrp(lksRT6);
            if (!zIsEmpty) {
                lksRT6.fDw2PHn(text);
            } else if (!TextUtils.isEmpty(string)) {
                lksRT6.fDw2PHn(string);
                if (!zRrOpSI && placeholderText != null) {
                    lksRT6.fDw2PHn(string + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                lksRT6.fDw2PHn(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    lksRT6.cSo0B(string);
                } else {
                    if (!zIsEmpty) {
                        string = ((Object) text) + ", " + string;
                    }
                    lksRT6.fDw2PHn(string);
                }
                lksRT6.nCkWf(zIsEmpty);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            lksRT6.h50zL1N(counterMaxLength);
            if (z10) {
                if (zIsEmpty3) {
                    error = counterOverflowDescription;
                }
                lksRT6.jwHWK(error);
            }
            View viewOyaOvpOs = this.eszJ2B0a.i2VlO.oyaOvpOs();
            if (viewOyaOvpOs != null) {
                lksRT6.oZuW0(viewOyaOvpOs);
            }
            this.eszJ2B0a.gmzPK.uTIfLNK0().yxejkub(view, lksRT6);
        }

        @Override // androidx.core.view.MY3jR
        public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
            this.eszJ2B0a.gmzPK.uTIfLNK0().mTWLV(view, accessibilityEvent);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
        int eszJ2B0a(Editable editable);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements ValueAnimator.AnimatorUpdateListener {
        public RFQ3AA8() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.mMP995.u4hrVG5i(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new MY3jR();
        public CharSequence njNibPNp;
        public boolean vo5p9AUA;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eLbhX59K, reason: merged with bridge method [inline-methods] */
            public SavedState[] newArray(int i10) {
                return new SavedState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.njNibPNp) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            TextUtils.writeToParcel(this.njNibPNp, parcel, i10);
            parcel.writeInt(this.vo5p9AUA ? 1 : 0);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.njNibPNp = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.vo5p9AUA = parcel.readInt() == 1;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
        void eszJ2B0a(TextInputLayout textInputLayout);
    }

    public TextInputLayout(Context context) {
        this(context, null);
    }

    public static /* synthetic */ int aXYSYCVY(Editable editable) {
        if (editable != null) {
            return editable.length();
        }
        return 0;
    }

    public static void e13FQ6(Context context, TextView textView, int i10, int i11, boolean z10) {
        textView.setContentDescription(context.getString(z10 ? g13xi.Lx1jI.character_counter_overflowed_content_description : g13xi.Lx1jI.character_counter_content_description, Integer.valueOf(i10), Integer.valueOf(i11)));
    }

    public static Drawable egsKh(q2br1ibc.HicDZW hicDZW, int i10, int i11, int[][] iArr) {
        return new RippleDrawable(new ColorStateList(iArr, new int[]{rhrh7l5.MY3jR.zPJpxWz(i11, i10, 0.1f), i10}), hicDZW, hicDZW);
    }

    public static Drawable f4bPf(Context context, q2br1ibc.HicDZW hicDZW, int i10, int[][] iArr) {
        int iELbhX59K = rhrh7l5.MY3jR.eLbhX59K(context, g13xi.RFQ3AA8.colorSurface, "TextInputLayout");
        q2br1ibc.HicDZW hicDZW2 = new q2br1ibc.HicDZW(hicDZW.gA0EO());
        int iZPJpxWz = rhrh7l5.MY3jR.zPJpxWz(i10, iELbhX59K, 0.1f);
        hicDZW2.oqgjooY(new ColorStateList(iArr, new int[]{iZPJpxWz, 0}));
        hicDZW2.setTint(iELbhX59K);
        ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iZPJpxWz, iELbhX59K});
        q2br1ibc.HicDZW hicDZW3 = new q2br1ibc.HicDZW(hicDZW.gA0EO());
        hicDZW3.setTint(-1);
        return new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, hicDZW2, hicDZW3), hicDZW});
    }

    private Drawable getEditTextBoxBackground() {
        EditText editText = this.zYD7SXW6;
        if (!(editText instanceof AutoCompleteTextView) || Gyx10a.eszJ2B0a(editText)) {
            return this.tsE7SX;
        }
        int iZDWsfFRp = rhrh7l5.MY3jR.zDWsfFRp(this.zYD7SXW6, g13xi.RFQ3AA8.colorControlHighlight);
        int i10 = this.iKLSkMU1;
        if (i10 == 2) {
            return f4bPf(getContext(), this.tsE7SX, iZDWsfFRp, d2pAT);
        }
        if (i10 == 1) {
            return egsKh(this.tsE7SX, this.rVVCuD, iZDWsfFRp, d2pAT);
        }
        return null;
    }

    private Drawable getOrCreateFilledDropDownMenuBackground() {
        if (this.gWHlGdCk == null) {
            StateListDrawable stateListDrawable = new StateListDrawable();
            this.gWHlGdCk = stateListDrawable;
            stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, getOrCreateOutlinedDropDownMenuBackground());
            this.gWHlGdCk.addState(new int[0], z3luKc(false));
        }
        return this.gWHlGdCk;
    }

    private Drawable getOrCreateOutlinedDropDownMenuBackground() {
        if (this.rNBr2J6 == null) {
            this.rNBr2J6 = z3luKc(true);
        }
        return this.rNBr2J6;
    }

    private void setEditText(EditText editText) {
        if (this.zYD7SXW6 != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (getEndIconMode() != 3) {
            boolean z10 = editText instanceof TextInputEditText;
        }
        this.zYD7SXW6 = editText;
        int i10 = this.fdmP9GD;
        if (i10 != -1) {
            setMinEms(i10);
        } else {
            setMinWidth(this.pz7TsV);
        }
        int i11 = this.vskcqLTQ;
        if (i11 != -1) {
            setMaxEms(i11);
        } else {
            setMaxWidth(this.dNE3s);
        }
        this.mmRtg = false;
        bzHsCEa();
        setTextInputAccessibilityDelegate(new LNd998w(this));
        this.mMP995.rD35B(this.zYD7SXW6.getTypeface());
        this.mMP995.k1RnCK1W(this.zYD7SXW6.getTextSize());
        int i12 = Build.VERSION.SDK_INT;
        this.mMP995.rCZ0V(this.zYD7SXW6.getLetterSpacing());
        int gravity = this.zYD7SXW6.getGravity();
        this.mMP995.supclA((gravity & (-113)) | 48);
        this.mMP995.asrpyB(gravity);
        this.p6iT88D = B7egvu.eTQUrp(editText);
        this.zYD7SXW6.addTextChangedListener(new MY3jR(editText));
        if (this.pJRO5 == null) {
            this.pJRO5 = this.zYD7SXW6.getHintTextColors();
        }
        if (this.hPPIn) {
            if (TextUtils.isEmpty(this.tEbMphw)) {
                CharSequence hint = this.zYD7SXW6.getHint();
                this.xINpNt2d = hint;
                setHint(hint);
                this.zYD7SXW6.setHint((CharSequence) null);
            }
            this.vzUOf = true;
        }
        if (i12 >= 29) {
            yRhi0ouT();
        }
        if (this.cOkM2 != null) {
            qCP0O(this.zYD7SXW6.getText());
        }
        rCZ0V();
        this.i2VlO.osx7Pl0E();
        this.vo5p9AUA.bringToFront();
        this.gmzPK.bringToFront();
        wtGiK9b();
        this.gmzPK.cNOKsX();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        pIeOLUO0(false, true);
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.tEbMphw)) {
            return;
        }
        this.tEbMphw = charSequence;
        this.mMP995.cSo0B(charSequence);
        if (this.wF4dOnYr) {
            return;
        }
        jNLC3lHE();
    }

    private void setPlaceholderTextEnabled(boolean z10) {
        if (this.qLTwSRg == z10) {
            return;
        }
        if (z10) {
            zPJpxWz();
        } else {
            oqgjooY();
            this.kEFka3 = null;
        }
        this.qLTwSRg = z10;
    }

    public static void wZvYQ(ViewGroup viewGroup, boolean z10) {
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = viewGroup.getChildAt(i10);
            childAt.setEnabled(z10);
            if (childAt instanceof ViewGroup) {
                wZvYQ((ViewGroup) childAt, z10);
            }
        }
    }

    public final void aB0u11(Editable editable) {
        if (this.xnFvJEz.eszJ2B0a(editable) != 0 || this.wF4dOnYr) {
            myMyVU();
        } else {
            oFBLnx7();
        }
    }

    public boolean aNB31q() {
        return this.v5dmPkk;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i10, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.njNibPNp.addView(view, layoutParams2);
        this.njNibPNp.setLayoutParams(layoutParams);
        asrpyB();
        setEditText((EditText) view);
    }

    public final void ajI4U() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.cOkM2;
        if (textView != null) {
            dhljW(textView, this.bBHqyf ? this.sRtu3PUY : this.ytgMq);
            if (!this.bBHqyf && (colorStateList2 = this.c7YX1WU9) != null) {
                this.cOkM2.setTextColor(colorStateList2);
            }
            if (!this.bBHqyf || (colorStateList = this.unpHX) == null) {
                return;
            }
            this.cOkM2.setTextColor(colorStateList);
        }
    }

    public void akPTh9t() {
        this.vo5p9AUA.uTIfLNK0();
    }

    public final void asrpyB() {
        if (this.iKLSkMU1 != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.njNibPNp.getLayoutParams();
            int iBsO5Vo = bsO5Vo();
            if (iBsO5Vo != layoutParams.topMargin) {
                layoutParams.topMargin = iBsO5Vo;
                this.njNibPNp.requestLayout();
            }
        }
    }

    public final boolean ax4dV() {
        int iMax;
        if (this.zYD7SXW6 == null || this.zYD7SXW6.getMeasuredHeight() >= (iMax = Math.max(this.gmzPK.getMeasuredHeight(), this.vo5p9AUA.getMeasuredHeight()))) {
            return false;
        }
        this.zYD7SXW6.setMinimumHeight(iMax);
        return true;
    }

    public final boolean baBvqf() {
        return (this.gmzPK.z3luKc() || ((this.gmzPK.eTQUrp() && sgXstV()) || this.gmzPK.sMxPLer() != null)) && this.gmzPK.getMeasuredWidth() > 0;
    }

    public final int bsO5Vo() {
        float fJAM6dcNA;
        if (!this.hPPIn) {
            return 0;
        }
        int i10 = this.iKLSkMU1;
        if (i10 == 0) {
            fJAM6dcNA = this.mMP995.jAM6dcNA();
        } else {
            if (i10 != 2) {
                return 0;
            }
            fJAM6dcNA = this.mMP995.jAM6dcNA() / 2.0f;
        }
        return (int) fJAM6dcNA;
    }

    public final void bzHsCEa() {
        mTWLV();
        zgyCN88q();
        pv6OM();
        gbFHS2();
        qLLw0g();
        if (this.iKLSkMU1 != 0) {
            asrpyB();
        }
        htsFy();
    }

    public final boolean c1pvtY() {
        return this.dUMDR3 > -1 && this.rIHX3 != 0;
    }

    public final void cNOKsX() {
        EditText editText;
        if (this.kEFka3 == null || (editText = this.zYD7SXW6) == null) {
            return;
        }
        this.kEFka3.setGravity(editText.getGravity());
        this.kEFka3.setPadding(this.zYD7SXW6.getCompoundPaddingLeft(), this.zYD7SXW6.getCompoundPaddingTop(), this.zYD7SXW6.getCompoundPaddingRight(), this.zYD7SXW6.getCompoundPaddingBottom());
    }

    public final int ceTXybVl(int i10, boolean z10) {
        int compoundPaddingLeft;
        if (z10 || getPrefixText() == null) {
            compoundPaddingLeft = (!z10 || getSuffixText() == null) ? this.zYD7SXW6.getCompoundPaddingLeft() : this.gmzPK.eImdmIyv();
        } else {
            compoundPaddingLeft = this.vo5p9AUA.eLbhX59K();
        }
        return i10 + compoundPaddingLeft;
    }

    public final void cn2fu() {
        if (this.cOkM2 != null) {
            EditText editText = this.zYD7SXW6;
            qCP0O(editText == null ? null : editText.getText());
        }
    }

    public final int d3penA(int i10, boolean z10) {
        int compoundPaddingRight;
        if (z10 || getSuffixText() == null) {
            compoundPaddingRight = (!z10 || getPrefixText() == null) ? this.zYD7SXW6.getCompoundPaddingRight() : this.vo5p9AUA.eLbhX59K();
        } else {
            compoundPaddingRight = this.gmzPK.eImdmIyv();
        }
        return i10 - compoundPaddingRight;
    }

    public void dhljW(TextView textView, int i10) {
        try {
            androidx.core.widget.Lx1jI.mTWLV(textView, i10);
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
        } catch (Exception unused) {
        }
        androidx.core.widget.Lx1jI.mTWLV(textView, g13xi.Bv3FS.TextAppearance_AppCompat_Caption);
        textView.setTextColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), g13xi.LNd998w.design_error));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i10) {
        EditText editText = this.zYD7SXW6;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i10);
            return;
        }
        if (this.xINpNt2d != null) {
            boolean z10 = this.vzUOf;
            this.vzUOf = false;
            CharSequence hint = editText.getHint();
            this.zYD7SXW6.setHint(this.xINpNt2d);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i10);
                return;
            } finally {
                this.zYD7SXW6.setHint(hint);
                this.vzUOf = z10;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i10);
        onProvideAutofillVirtualStructure(viewStructure, i10);
        viewStructure.setChildCount(this.njNibPNp.getChildCount());
        for (int i11 = 0; i11 < this.njNibPNp.getChildCount(); i11++) {
            View childAt = this.njNibPNp.getChildAt(i11);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i11);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i10);
            if (childAt == this.zYD7SXW6) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.x1WJE9FH = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.x1WJE9FH = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        gA0EO(canvas);
        jdF33N(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.jLPNJQ) {
            return;
        }
        this.jLPNJQ = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.AAnYcst aAnYcst = this.mMP995;
        boolean zPfHToxF = aAnYcst != null ? aAnYcst.pfHToxF(drawableState) : false;
        if (this.zYD7SXW6 != null) {
            k1RnCK1W(B7egvu.yiLiUsMh(this) && isEnabled());
        }
        rCZ0V();
        pv6OM();
        if (zPfHToxF) {
            invalidate();
        }
        this.jLPNJQ = false;
    }

    public final void eImdmIyv() {
        if (nyeBEo()) {
            ((GU39Hcg) this.tsE7SX).asrpyB();
        }
    }

    public final Fade eTQUrp() {
        Fade fade = new Fade();
        fade.nZaGFW(rsd3jae.JQAVH.osx7Pl0E(getContext(), g13xi.RFQ3AA8.motionDurationShort2, 87));
        fade.oG3PNj(rsd3jae.JQAVH.dUI84(getContext(), g13xi.RFQ3AA8.motionEasingLinearInterpolator, dkax3h0.MY3jR.eszJ2B0a));
        return fade;
    }

    public boolean fIz14cTt() {
        return this.i2VlO.nyeBEo();
    }

    public final void fk0tr(boolean z10) {
        ValueAnimator valueAnimator = this.b1ifR025;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.b1ifR025.cancel();
        }
        if (z10 && this.qOG2riO) {
            q1ORKN(0.0f);
        } else {
            this.mMP995.u4hrVG5i(0.0f);
        }
        if (nyeBEo() && ((GU39Hcg) this.tsE7SX).ax4dV()) {
            eImdmIyv();
        }
        this.wF4dOnYr = true;
        myMyVU();
        this.vo5p9AUA.q1ORKN(true);
        this.gmzPK.egsKh(true);
    }

    public final void gA0EO(Canvas canvas) {
        if (this.hPPIn) {
            this.mMP995.q1ORKN(canvas);
        }
    }

    public final boolean gOqrBax() {
        return this.iKLSkMU1 == 1 && this.zYD7SXW6.getMinLines() <= 1;
    }

    public final void gbFHS2() {
        if (this.iKLSkMU1 == 1) {
            if (qphrm.RFQ3AA8.qLLw0g(getContext())) {
                this.pl7gz = getResources().getDimensionPixelSize(g13xi.N1vNRFSd.material_font_2_0_box_collapsed_padding_top);
            } else if (qphrm.RFQ3AA8.zPJpxWz(getContext())) {
                this.pl7gz = getResources().getDimensionPixelSize(g13xi.N1vNRFSd.material_font_1_3_box_collapsed_padding_top);
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.zYD7SXW6;
        return editText != null ? editText.getBaseline() + getPaddingTop() + bsO5Vo() : super.getBaseline();
    }

    public q2br1ibc.HicDZW getBoxBackground() {
        int i10 = this.iKLSkMU1;
        if (i10 == 1 || i10 == 2) {
            return this.tsE7SX;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.rVVCuD;
    }

    public int getBoxBackgroundMode() {
        return this.iKLSkMU1;
    }

    public int getBoxCollapsedPaddingTop() {
        return this.pl7gz;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return com.google.android.material.internal.ZKBAd.yxejkub(this) ? this.xDFeab8G.zPJpxWz().eszJ2B0a(this.x7Pg0Y) : this.xDFeab8G.q1ORKN().eszJ2B0a(this.x7Pg0Y);
    }

    public float getBoxCornerRadiusBottomStart() {
        return com.google.android.material.internal.ZKBAd.yxejkub(this) ? this.xDFeab8G.q1ORKN().eszJ2B0a(this.x7Pg0Y) : this.xDFeab8G.zPJpxWz().eszJ2B0a(this.x7Pg0Y);
    }

    public float getBoxCornerRadiusTopEnd() {
        return com.google.android.material.internal.ZKBAd.yxejkub(this) ? this.xDFeab8G.jAM6dcNA().eszJ2B0a(this.x7Pg0Y) : this.xDFeab8G.oyaOvpOs().eszJ2B0a(this.x7Pg0Y);
    }

    public float getBoxCornerRadiusTopStart() {
        return com.google.android.material.internal.ZKBAd.yxejkub(this) ? this.xDFeab8G.oyaOvpOs().eszJ2B0a(this.x7Pg0Y) : this.xDFeab8G.jAM6dcNA().eszJ2B0a(this.x7Pg0Y);
    }

    public int getBoxStrokeColor() {
        return this.rpQQ1bZ;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.j22Ow9vN;
    }

    public int getBoxStrokeWidth() {
        return this.utI2b6;
    }

    public int getBoxStrokeWidthFocused() {
        return this.qIFPdAS;
    }

    public int getCounterMaxLength() {
        return this.ca3iT;
    }

    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.zigsCJW && this.bBHqyf && (textView = this.cOkM2) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.unpHX;
    }

    public ColorStateList getCounterTextColor() {
        return this.c7YX1WU9;
    }

    public ColorStateList getCursorColor() {
        return this.jac3rpKK;
    }

    public ColorStateList getCursorErrorColor() {
        return this.egwiL;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.pJRO5;
    }

    public EditText getEditText() {
        return this.zYD7SXW6;
    }

    public CharSequence getEndIconContentDescription() {
        return this.gmzPK.q1ORKN();
    }

    public Drawable getEndIconDrawable() {
        return this.gmzPK.uYRSwDm();
    }

    public int getEndIconMinSize() {
        return this.gmzPK.yxejkub();
    }

    public int getEndIconMode() {
        return this.gmzPK.mTWLV();
    }

    public ImageView.ScaleType getEndIconScaleType() {
        return this.gmzPK.rJCQt16();
    }

    public CheckableImageButton getEndIconView() {
        return this.gmzPK.jAM6dcNA();
    }

    public CharSequence getError() {
        if (this.i2VlO.eTQUrp()) {
            return this.i2VlO.mTWLV();
        }
        return null;
    }

    public int getErrorAccessibilityLiveRegion() {
        return this.i2VlO.uYRSwDm();
    }

    public CharSequence getErrorContentDescription() {
        return this.i2VlO.yxejkub();
    }

    public int getErrorCurrentTextColors() {
        return this.i2VlO.rJCQt16();
    }

    public Drawable getErrorIconDrawable() {
        return this.gmzPK.rtsRj();
    }

    public CharSequence getHelperText() {
        if (this.i2VlO.nyeBEo()) {
            return this.i2VlO.rtsRj();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.i2VlO.n84TFkA9();
    }

    public CharSequence getHint() {
        if (this.hPPIn) {
            return this.tEbMphw;
        }
        return null;
    }

    public final float getHintCollapsedTextHeight() {
        return this.mMP995.jAM6dcNA();
    }

    public final int getHintCurrentCollapsedTextColor() {
        return this.mMP995.sMxPLer();
    }

    public ColorStateList getHintTextColor() {
        return this.t6vEnjR;
    }

    public N1vNRFSd getLengthCounter() {
        return this.xnFvJEz;
    }

    public int getMaxEms() {
        return this.vskcqLTQ;
    }

    public int getMaxWidth() {
        return this.dNE3s;
    }

    public int getMinEms() {
        return this.fdmP9GD;
    }

    public int getMinWidth() {
        return this.pz7TsV;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.gmzPK.n84TFkA9();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.gmzPK.bsO5Vo();
    }

    public CharSequence getPlaceholderText() {
        if (this.qLTwSRg) {
            return this.lw3QOa;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.gzG2nSGx;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.nhkrxQ;
    }

    public CharSequence getPrefixText() {
        return this.vo5p9AUA.eszJ2B0a();
    }

    public ColorStateList getPrefixTextColor() {
        return this.vo5p9AUA.aXYSYCVY();
    }

    public TextView getPrefixTextView() {
        return this.vo5p9AUA.zDWsfFRp();
    }

    public q2br1ibc.SFMiYa getShapeAppearanceModel() {
        return this.xDFeab8G;
    }

    public CharSequence getStartIconContentDescription() {
        return this.vo5p9AUA.ivfTYNl();
    }

    public Drawable getStartIconDrawable() {
        return this.vo5p9AUA.osx7Pl0E();
    }

    public int getStartIconMinSize() {
        return this.vo5p9AUA.dUI84();
    }

    public ImageView.ScaleType getStartIconScaleType() {
        return this.vo5p9AUA.oZ7qYn();
    }

    public CharSequence getSuffixText() {
        return this.gmzPK.sMxPLer();
    }

    public ColorStateList getSuffixTextColor() {
        return this.gmzPK.c1pvtY();
    }

    public TextView getSuffixTextView() {
        return this.gmzPK.mK94T();
    }

    public Typeface getTypeface() {
        return this.lMYBjm1Z;
    }

    public final boolean hOK23P5() {
        if (pXVfQS()) {
            return true;
        }
        return this.cOkM2 != null && this.bBHqyf;
    }

    public final void htsFy() {
        EditText editText = this.zYD7SXW6;
        if (editText instanceof AutoCompleteTextView) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
            if (autoCompleteTextView.getDropDownBackground() == null) {
                int i10 = this.iKLSkMU1;
                if (i10 == 2) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateOutlinedDropDownMenuBackground());
                } else if (i10 == 1) {
                    autoCompleteTextView.setDropDownBackgroundDrawable(getOrCreateFilledDropDownMenuBackground());
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0062  */
    public boolean iQPti() {
        boolean z10;
        if (this.zYD7SXW6 == null) {
            return false;
        }
        boolean z11 = true;
        if (zlPyDfl()) {
            int measuredWidth = this.vo5p9AUA.getMeasuredWidth() - this.zYD7SXW6.getPaddingLeft();
            if (this.fhDfH == null || this.xKNXp != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.fhDfH = colorDrawable;
                this.xKNXp = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrEszJ2B0a = androidx.core.widget.Lx1jI.eszJ2B0a(this.zYD7SXW6);
            Drawable drawable = drawableArrEszJ2B0a[0];
            Drawable drawable2 = this.fhDfH;
            if (drawable != drawable2) {
                androidx.core.widget.Lx1jI.zPJpxWz(this.zYD7SXW6, drawable2, drawableArrEszJ2B0a[1], drawableArrEszJ2B0a[2], drawableArrEszJ2B0a[3]);
                z10 = true;
            } else {
                z10 = false;
            }
        } else if (this.fhDfH != null) {
            Drawable[] drawableArrEszJ2B0a2 = androidx.core.widget.Lx1jI.eszJ2B0a(this.zYD7SXW6);
            androidx.core.widget.Lx1jI.zPJpxWz(this.zYD7SXW6, null, drawableArrEszJ2B0a2[1], drawableArrEszJ2B0a2[2], drawableArrEszJ2B0a2[3]);
            this.fhDfH = null;
            z10 = true;
        } else {
            z10 = false;
        }
        if (baBvqf()) {
            int measuredWidth2 = this.gmzPK.mK94T().getMeasuredWidth() - this.zYD7SXW6.getPaddingRight();
            CheckableImageButton checkableImageButtonQLLw0g = this.gmzPK.qLLw0g();
            if (checkableImageButtonQLLw0g != null) {
                measuredWidth2 = measuredWidth2 + checkableImageButtonQLLw0g.getMeasuredWidth() + androidx.core.view.XR9Xco.aXYSYCVY((ViewGroup.MarginLayoutParams) checkableImageButtonQLLw0g.getLayoutParams());
            }
            Drawable[] drawableArrEszJ2B0a3 = androidx.core.widget.Lx1jI.eszJ2B0a(this.zYD7SXW6);
            Drawable drawable3 = this.yTL1Gt;
            if (drawable3 != null && this.cYUiV != measuredWidth2) {
                this.cYUiV = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                androidx.core.widget.Lx1jI.zPJpxWz(this.zYD7SXW6, drawableArrEszJ2B0a3[0], drawableArrEszJ2B0a3[1], this.yTL1Gt, drawableArrEszJ2B0a3[3]);
                return true;
            }
            if (drawable3 == null) {
                ColorDrawable colorDrawable2 = new ColorDrawable();
                this.yTL1Gt = colorDrawable2;
                this.cYUiV = measuredWidth2;
                colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
            }
            Drawable drawable4 = drawableArrEszJ2B0a3[2];
            Drawable drawable5 = this.yTL1Gt;
            if (drawable4 != drawable5) {
                this.v89owQ = drawable4;
                androidx.core.widget.Lx1jI.zPJpxWz(this.zYD7SXW6, drawableArrEszJ2B0a3[0], drawableArrEszJ2B0a3[1], drawable5, drawableArrEszJ2B0a3[3]);
                return true;
            }
        } else if (this.yTL1Gt != null) {
            Drawable[] drawableArrEszJ2B0a4 = androidx.core.widget.Lx1jI.eszJ2B0a(this.zYD7SXW6);
            if (drawableArrEszJ2B0a4[2] == this.yTL1Gt) {
                androidx.core.widget.Lx1jI.zPJpxWz(this.zYD7SXW6, drawableArrEszJ2B0a4[0], drawableArrEszJ2B0a4[1], this.v89owQ, drawableArrEszJ2B0a4[3]);
            } else {
                z11 = z10;
            }
            this.yTL1Gt = null;
            return z11;
        }
        return z10;
    }

    public final Rect jAM6dcNA(Rect rect) {
        if (this.zYD7SXW6 == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.pLwVUFgf;
        boolean zYxejkub = com.google.android.material.internal.ZKBAd.yxejkub(this);
        rect2.bottom = rect.bottom;
        int i10 = this.iKLSkMU1;
        if (i10 == 1) {
            rect2.left = ceTXybVl(rect.left, zYxejkub);
            rect2.top = rect.top + this.pl7gz;
            rect2.right = d3penA(rect.right, zYxejkub);
            return rect2;
        }
        if (i10 != 2) {
            rect2.left = ceTXybVl(rect.left, zYxejkub);
            rect2.top = getPaddingTop();
            rect2.right = d3penA(rect.right, zYxejkub);
            return rect2;
        }
        rect2.left = rect.left + this.zYD7SXW6.getPaddingLeft();
        rect2.top = rect.top - bsO5Vo();
        rect2.right = rect.right - this.zYD7SXW6.getPaddingRight();
        return rect2;
    }

    public final void jNLC3lHE() {
        if (nyeBEo()) {
            RectF rectF = this.x7Pg0Y;
            this.mMP995.yxejkub(rectF, this.zYD7SXW6.getWidth(), this.zYD7SXW6.getGravity());
            if (rectF.width() <= 0.0f || rectF.height() <= 0.0f) {
                return;
            }
            yxejkub(rectF);
            rectF.offset(-getPaddingLeft(), ((-getPaddingTop()) - (rectF.height() / 2.0f)) + this.dUMDR3);
            ((GU39Hcg) this.tsE7SX).pIeOLUO0(rectF);
        }
    }

    public final void jdF33N(Canvas canvas) {
        q2br1ibc.HicDZW hicDZW;
        if (this.jjhZYMmG == null || (hicDZW = this.iAc5tE) == null) {
            return;
        }
        hicDZW.draw(canvas);
        if (this.zYD7SXW6.isFocused()) {
            Rect bounds = this.jjhZYMmG.getBounds();
            Rect bounds2 = this.iAc5tE.getBounds();
            float fFk0tr = this.mMP995.fk0tr();
            int iCenterX = bounds2.centerX();
            bounds.left = dkax3h0.MY3jR.eLbhX59K(iCenterX, bounds2.left, fFk0tr);
            bounds.right = dkax3h0.MY3jR.eLbhX59K(iCenterX, bounds2.right, fFk0tr);
            this.jjhZYMmG.draw(canvas);
        }
    }

    public void k1RnCK1W(boolean z10) {
        pIeOLUO0(z10, false);
    }

    public final void kOOHmYh() {
        if (!nyeBEo() || this.wF4dOnYr) {
            return;
        }
        eImdmIyv();
        jNLC3lHE();
    }

    public boolean m7KrVcu() {
        return this.hPPIn;
    }

    public final void mK94T(boolean z10) {
        ValueAnimator valueAnimator = this.b1ifR025;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.b1ifR025.cancel();
        }
        if (z10 && this.qOG2riO) {
            q1ORKN(1.0f);
        } else {
            this.mMP995.u4hrVG5i(1.0f);
        }
        this.wF4dOnYr = false;
        if (nyeBEo()) {
            jNLC3lHE();
        }
        u4hrVG5i();
        this.vo5p9AUA.q1ORKN(false);
        this.gmzPK.egsKh(false);
    }

    public final void mTWLV() {
        int i10 = this.iKLSkMU1;
        if (i10 == 0) {
            this.tsE7SX = null;
            this.iAc5tE = null;
            this.jjhZYMmG = null;
            return;
        }
        if (i10 == 1) {
            this.tsE7SX = new q2br1ibc.HicDZW(this.xDFeab8G);
            this.iAc5tE = new q2br1ibc.HicDZW();
            this.jjhZYMmG = new q2br1ibc.HicDZW();
        } else {
            if (i10 != 2) {
                throw new IllegalArgumentException(this.iKLSkMU1 + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            if (!this.hPPIn || (this.tsE7SX instanceof GU39Hcg)) {
                this.tsE7SX = new q2br1ibc.HicDZW(this.xDFeab8G);
            } else {
                this.tsE7SX = GU39Hcg.zgyCN88q(this.xDFeab8G);
            }
            this.iAc5tE = null;
            this.jjhZYMmG = null;
        }
    }

    public final void myMyVU() {
        TextView textView = this.kEFka3;
        if (textView == null || !this.qLTwSRg) {
            return;
        }
        textView.setText((CharSequence) null);
        androidx.transition.RFQ3AA8.aXYSYCVY(this.njNibPNp, this.lxTJQA);
        this.kEFka3.setVisibility(4);
    }

    public final Rect n84TFkA9(Rect rect) {
        if (this.zYD7SXW6 == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.pLwVUFgf;
        float fWtGiK9b = this.mMP995.wtGiK9b();
        rect2.left = rect.left + this.zYD7SXW6.getCompoundPaddingLeft();
        rect2.top = oyaOvpOs(rect, fWtGiK9b);
        rect2.right = rect.right - this.zYD7SXW6.getCompoundPaddingRight();
        rect2.bottom = rtsRj(rect, rect2, fWtGiK9b);
        return rect2;
    }

    public final boolean nyeBEo() {
        return this.hPPIn && !TextUtils.isEmpty(this.tEbMphw) && (this.tsE7SX instanceof GU39Hcg);
    }

    public final void oFBLnx7() {
        if (this.kEFka3 == null || !this.qLTwSRg || TextUtils.isEmpty(this.lw3QOa)) {
            return;
        }
        this.kEFka3.setText(this.lw3QOa);
        androidx.transition.RFQ3AA8.aXYSYCVY(this.njNibPNp, this.aunfN);
        this.kEFka3.setVisibility(0);
        this.kEFka3.bringToFront();
        announceForAccessibility(this.lw3QOa);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.mMP995.kOOHmYh(configuration);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        this.gmzPK.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        this.vdTItb1 = false;
        boolean zAx4dV = ax4dV();
        boolean zIQPti = iQPti();
        if (zAx4dV || zIQPti) {
            this.zYD7SXW6.post(new Runnable() { // from class: com.google.android.material.textfield.ZKBAd
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.zYD7SXW6.requestLayout();
                }
            });
        }
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        EditText editText = this.zYD7SXW6;
        if (editText != null) {
            Rect rect = this.jG3Kcwxd;
            com.google.android.material.internal.LNd998w.eszJ2B0a(this, editText, rect);
            supclA(rect);
            if (this.hPPIn) {
                this.mMP995.k1RnCK1W(this.zYD7SXW6.getTextSize());
                int gravity = this.zYD7SXW6.getGravity();
                this.mMP995.supclA((gravity & (-113)) | 48);
                this.mMP995.asrpyB(gravity);
                this.mMP995.baBvqf(jAM6dcNA(rect));
                this.mMP995.iQPti(n84TFkA9(rect));
                this.mMP995.akPTh9t();
                if (!nyeBEo() || this.wF4dOnYr) {
                    return;
                }
                jNLC3lHE();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        if (!this.vdTItb1) {
            this.gmzPK.getViewTreeObserver().addOnGlobalLayoutListener(this);
            this.vdTItb1 = true;
        }
        cNOKsX();
        this.gmzPK.cNOKsX();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.getSuperState());
        setError(savedState.njNibPNp);
        if (savedState.vo5p9AUA) {
            post(new AAnYcst());
        }
        requestLayout();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onRtlPropertiesChanged(int i10) {
        super.onRtlPropertiesChanged(i10);
        boolean z10 = i10 == 1;
        if (z10 != this.kTQyJgB) {
            float fEszJ2B0a = this.xDFeab8G.jAM6dcNA().eszJ2B0a(this.x7Pg0Y);
            float fEszJ2B0a2 = this.xDFeab8G.oyaOvpOs().eszJ2B0a(this.x7Pg0Y);
            q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = q2br1ibc.SFMiYa.eszJ2B0a().z3luKc(this.xDFeab8G.rtsRj()).myMyVU(this.xDFeab8G.rJCQt16()).bsO5Vo(this.xDFeab8G.qLLw0g()).eTQUrp(this.xDFeab8G.rjljd6i()).egsKh(fEszJ2B0a2).sgXstV(fEszJ2B0a).sMxPLer(this.xDFeab8G.q1ORKN().eszJ2B0a(this.x7Pg0Y)).nyeBEo(this.xDFeab8G.zPJpxWz().eszJ2B0a(this.x7Pg0Y)).uTIfLNK0();
            this.kTQyJgB = z10;
            setShapeAppearanceModel(sFMiYaUTIfLNK0);
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (pXVfQS()) {
            savedState.njNibPNp = getError();
        }
        savedState.vo5p9AUA = this.gmzPK.gA0EO();
        return savedState;
    }

    public final void oqgjooY() {
        TextView textView = this.kEFka3;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public final int oyaOvpOs(Rect rect, float f10) {
        return gOqrBax() ? (int) (rect.centerY() - (f10 / 2.0f)) : rect.top + this.zYD7SXW6.getCompoundPaddingTop();
    }

    public final void pGHyP() {
        B7egvu.ax4dV(this.zYD7SXW6, getEditTextBoxBackground());
    }

    public final void pIeOLUO0(boolean z10, boolean z11) {
        ColorStateList colorStateList;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.zYD7SXW6;
        boolean z12 = false;
        boolean z13 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.zYD7SXW6;
        if (editText2 != null && editText2.hasFocus()) {
            z12 = true;
        }
        ColorStateList colorStateList2 = this.pJRO5;
        if (colorStateList2 != null) {
            this.mMP995.dhljW(colorStateList2);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList3 = this.pJRO5;
            this.mMP995.dhljW(ColorStateList.valueOf(colorStateList3 != null ? colorStateList3.getColorForState(new int[]{-16842910}, this.iSYsk6K) : this.iSYsk6K));
        } else if (pXVfQS()) {
            this.mMP995.dhljW(this.i2VlO.jAM6dcNA());
        } else if (this.bBHqyf && (textView = this.cOkM2) != null) {
            this.mMP995.dhljW(textView.getTextColors());
        } else if (z12 && (colorStateList = this.t6vEnjR) != null) {
            this.mMP995.gbFHS2(colorStateList);
        }
        if (z13 || !this.v5dmPkk || (isEnabled() && z12)) {
            if (z11 || this.wF4dOnYr) {
                mK94T(z10);
                return;
            }
            return;
        }
        if (z11 || !this.wF4dOnYr) {
            fk0tr(z10);
        }
    }

    public boolean pXVfQS() {
        return this.i2VlO.q1ORKN();
    }

    public void pv6OM() {
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.tsE7SX == null || this.iKLSkMU1 == 0) {
            return;
        }
        boolean z10 = false;
        boolean z11 = isFocused() || ((editText2 = this.zYD7SXW6) != null && editText2.hasFocus());
        if (isHovered() || ((editText = this.zYD7SXW6) != null && editText.isHovered())) {
            z10 = true;
        }
        if (!isEnabled()) {
            this.rIHX3 = this.iSYsk6K;
        } else if (pXVfQS()) {
            if (this.j22Ow9vN != null) {
                sgCXktTD(z11, z10);
            } else {
                this.rIHX3 = getErrorCurrentTextColors();
            }
        } else if (!this.bBHqyf || (textView = this.cOkM2) == null) {
            if (z11) {
                this.rIHX3 = this.rpQQ1bZ;
            } else if (z10) {
                this.rIHX3 = this.fuOP47Cb;
            } else {
                this.rIHX3 = this.gCEutX;
            }
        } else if (this.j22Ow9vN != null) {
            sgCXktTD(z11, z10);
        } else {
            this.rIHX3 = textView.getCurrentTextColor();
        }
        if (Build.VERSION.SDK_INT >= 29) {
            yRhi0ouT();
        }
        this.gmzPK.ceTXybVl();
        akPTh9t();
        if (this.iKLSkMU1 == 2) {
            int i10 = this.dUMDR3;
            if (z11 && isEnabled()) {
                this.dUMDR3 = this.qIFPdAS;
            } else {
                this.dUMDR3 = this.utI2b6;
            }
            if (this.dUMDR3 != i10) {
                kOOHmYh();
            }
        }
        if (this.iKLSkMU1 == 1) {
            if (!isEnabled()) {
                this.rVVCuD = this.n9X1Hwmn;
            } else if (z10 && !z11) {
                this.rVVCuD = this.vuQglJb;
            } else if (z11) {
                this.rVVCuD = this.fUgw8K;
            } else {
                this.rVVCuD = this.e6J7pX;
            }
        }
        uTIfLNK0();
    }

    public void q1ORKN(float f10) {
        if (this.mMP995.fk0tr() == f10) {
            return;
        }
        if (this.b1ifR025 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.b1ifR025 = valueAnimator;
            valueAnimator.setInterpolator(rsd3jae.JQAVH.dUI84(getContext(), g13xi.RFQ3AA8.motionEasingEmphasizedInterpolator, dkax3h0.MY3jR.aXYSYCVY));
            this.b1ifR025.setDuration(rsd3jae.JQAVH.osx7Pl0E(getContext(), g13xi.RFQ3AA8.motionDurationMedium4, 167));
            this.b1ifR025.addUpdateListener(new RFQ3AA8());
        }
        this.b1ifR025.setFloatValues(this.mMP995.fk0tr(), f10);
        this.b1ifR025.start();
    }

    public void qCP0O(Editable editable) {
        int iEszJ2B0a = this.xnFvJEz.eszJ2B0a(editable);
        boolean z10 = this.bBHqyf;
        int i10 = this.ca3iT;
        if (i10 == -1) {
            this.cOkM2.setText(String.valueOf(iEszJ2B0a));
            this.cOkM2.setContentDescription(null);
            this.bBHqyf = false;
        } else {
            this.bBHqyf = iEszJ2B0a > i10;
            e13FQ6(getContext(), this.cOkM2, iEszJ2B0a, this.ca3iT, this.bBHqyf);
            if (z10 != this.bBHqyf) {
                ajI4U();
            }
            this.cOkM2.setText(wavr5b6k.MY3jR.eLbhX59K().zPJpxWz(getContext().getString(g13xi.Lx1jI.character_counter_pattern, Integer.valueOf(iEszJ2B0a), Integer.valueOf(this.ca3iT))));
        }
        if (this.zYD7SXW6 == null || z10 == this.bBHqyf) {
            return;
        }
        k1RnCK1W(false);
        pv6OM();
        rCZ0V();
    }

    public final void qLLw0g() {
        if (this.zYD7SXW6 == null || this.iKLSkMU1 != 1) {
            return;
        }
        if (qphrm.RFQ3AA8.qLLw0g(getContext())) {
            EditText editText = this.zYD7SXW6;
            B7egvu.gGesuy64(editText, B7egvu.gA0EO(editText), getResources().getDimensionPixelSize(g13xi.N1vNRFSd.material_filled_edittext_font_2_0_padding_top), B7egvu.jdF33N(this.zYD7SXW6), getResources().getDimensionPixelSize(g13xi.N1vNRFSd.material_filled_edittext_font_2_0_padding_bottom));
        } else if (qphrm.RFQ3AA8.zPJpxWz(getContext())) {
            EditText editText2 = this.zYD7SXW6;
            B7egvu.gGesuy64(editText2, B7egvu.gA0EO(editText2), getResources().getDimensionPixelSize(g13xi.N1vNRFSd.material_filled_edittext_font_1_3_padding_top), B7egvu.jdF33N(this.zYD7SXW6), getResources().getDimensionPixelSize(g13xi.N1vNRFSd.material_filled_edittext_font_1_3_padding_bottom));
        }
    }

    public void rCZ0V() {
        Drawable background;
        TextView textView;
        EditText editText = this.zYD7SXW6;
        if (editText == null || this.iKLSkMU1 != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (androidx.appcompat.widget.RkdvoZ.eszJ2B0a(background)) {
            background = background.mutate();
        }
        if (pXVfQS()) {
            background.setColorFilter(androidx.appcompat.widget.W7Cnq5.ivfTYNl(getErrorCurrentTextColors(), PorterDuff.Mode.SRC_IN));
        } else if (this.bBHqyf && (textView = this.cOkM2) != null) {
            background.setColorFilter(androidx.appcompat.widget.W7Cnq5.ivfTYNl(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            kvnq9ju.MY3jR.eLbhX59K(background);
            this.zYD7SXW6.refreshDrawableState();
        }
    }

    public final int rJCQt16() {
        return this.iKLSkMU1 == 1 ? rhrh7l5.MY3jR.rjljd6i(rhrh7l5.MY3jR.ivfTYNl(this, g13xi.RFQ3AA8.colorSurface, 0), this.rVVCuD) : this.rVVCuD;
    }

    public void rjljd6i(XbU7b xbU7b) {
        this.w8CBmK.add(xbU7b);
        if (this.zYD7SXW6 != null) {
            xbU7b.eszJ2B0a(this);
        }
    }

    public final boolean rrOpSI() {
        return this.wF4dOnYr;
    }

    public final int rtsRj(Rect rect, Rect rect2, float f10) {
        return gOqrBax() ? (int) (rect2.top + f10) : rect.bottom - this.zYD7SXW6.getCompoundPaddingBottom();
    }

    public final boolean sMxPLer() {
        return this.iKLSkMU1 == 2 && c1pvtY();
    }

    public boolean sVizei() {
        return this.qOG2riO;
    }

    public void setBoxBackgroundColor(int i10) {
        if (this.rVVCuD != i10) {
            this.rVVCuD = i10;
            this.e6J7pX = i10;
            this.fUgw8K = i10;
            this.vuQglJb = i10;
            uTIfLNK0();
        }
    }

    public void setBoxBackgroundColorResource(int i10) {
        setBoxBackgroundColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), i10));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.e6J7pX = defaultColor;
        this.rVVCuD = defaultColor;
        this.n9X1Hwmn = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.fUgw8K = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.vuQglJb = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        uTIfLNK0();
    }

    public void setBoxBackgroundMode(int i10) {
        if (i10 == this.iKLSkMU1) {
            return;
        }
        this.iKLSkMU1 = i10;
        if (this.zYD7SXW6 != null) {
            bzHsCEa();
        }
    }

    public void setBoxCollapsedPaddingTop(int i10) {
        this.pl7gz = i10;
    }

    public void setBoxCornerFamily(int i10) {
        this.xDFeab8G = this.xDFeab8G.bsO5Vo().fk0tr(i10, this.xDFeab8G.jAM6dcNA()).f4bPf(i10, this.xDFeab8G.oyaOvpOs()).n84TFkA9(i10, this.xDFeab8G.zPJpxWz()).mK94T(i10, this.xDFeab8G.q1ORKN()).uTIfLNK0();
        uTIfLNK0();
    }

    public void setBoxCornerRadii(float f10, float f11, float f12, float f13) {
        boolean zYxejkub = com.google.android.material.internal.ZKBAd.yxejkub(this);
        this.kTQyJgB = zYxejkub;
        float f14 = zYxejkub ? f11 : f10;
        if (!zYxejkub) {
            f10 = f11;
        }
        float f15 = zYxejkub ? f13 : f12;
        if (!zYxejkub) {
            f12 = f13;
        }
        q2br1ibc.HicDZW hicDZW = this.tsE7SX;
        if (hicDZW != null && hicDZW.d3penA() == f14 && this.tsE7SX.f4bPf() == f10 && this.tsE7SX.rtsRj() == f15 && this.tsE7SX.oyaOvpOs() == f12) {
            return;
        }
        this.xDFeab8G = this.xDFeab8G.bsO5Vo().egsKh(f14).sgXstV(f10).sMxPLer(f15).nyeBEo(f12).uTIfLNK0();
        uTIfLNK0();
    }

    public void setBoxCornerRadiiResources(int i10, int i11, int i12, int i13) {
        setBoxCornerRadii(getContext().getResources().getDimension(i10), getContext().getResources().getDimension(i11), getContext().getResources().getDimension(i13), getContext().getResources().getDimension(i12));
    }

    public void setBoxStrokeColor(int i10) {
        if (this.rpQQ1bZ != i10) {
            this.rpQQ1bZ = i10;
            pv6OM();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.gCEutX = colorStateList.getDefaultColor();
            this.iSYsk6K = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.fuOP47Cb = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            this.rpQQ1bZ = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        } else if (this.rpQQ1bZ != colorStateList.getDefaultColor()) {
            this.rpQQ1bZ = colorStateList.getDefaultColor();
        }
        pv6OM();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.j22Ow9vN != colorStateList) {
            this.j22Ow9vN = colorStateList;
            pv6OM();
        }
    }

    public void setBoxStrokeWidth(int i10) {
        this.utI2b6 = i10;
        pv6OM();
    }

    public void setBoxStrokeWidthFocused(int i10) {
        this.qIFPdAS = i10;
        pv6OM();
    }

    public void setBoxStrokeWidthFocusedResource(int i10) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i10));
    }

    public void setBoxStrokeWidthResource(int i10) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setCounterEnabled(boolean z10) {
        if (this.zigsCJW != z10) {
            if (z10) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.cOkM2 = appCompatTextView;
                appCompatTextView.setId(g13xi.W7Cnq5.textinput_counter);
                Typeface typeface = this.lMYBjm1Z;
                if (typeface != null) {
                    this.cOkM2.setTypeface(typeface);
                }
                this.cOkM2.setMaxLines(1);
                this.i2VlO.ivfTYNl(this.cOkM2, 2);
                androidx.core.view.XR9Xco.zDWsfFRp((ViewGroup.MarginLayoutParams) this.cOkM2.getLayoutParams(), getResources().getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_textinput_counter_margin_start));
                ajI4U();
                cn2fu();
            } else {
                this.i2VlO.wtGiK9b(this.cOkM2, 2);
                this.cOkM2 = null;
            }
            this.zigsCJW = z10;
        }
    }

    public void setCounterMaxLength(int i10) {
        if (this.ca3iT != i10) {
            if (i10 > 0) {
                this.ca3iT = i10;
            } else {
                this.ca3iT = -1;
            }
            if (this.zigsCJW) {
                cn2fu();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i10) {
        if (this.sRtu3PUY != i10) {
            this.sRtu3PUY = i10;
            ajI4U();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.unpHX != colorStateList) {
            this.unpHX = colorStateList;
            ajI4U();
        }
    }

    public void setCounterTextAppearance(int i10) {
        if (this.ytgMq != i10) {
            this.ytgMq = i10;
            ajI4U();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.c7YX1WU9 != colorStateList) {
            this.c7YX1WU9 = colorStateList;
            ajI4U();
        }
    }

    public void setCursorColor(ColorStateList colorStateList) {
        if (this.jac3rpKK != colorStateList) {
            this.jac3rpKK = colorStateList;
            yRhi0ouT();
        }
    }

    public void setCursorErrorColor(ColorStateList colorStateList) {
        if (this.egwiL != colorStateList) {
            this.egwiL = colorStateList;
            if (hOK23P5()) {
                yRhi0ouT();
            }
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.pJRO5 = colorStateList;
        this.t6vEnjR = colorStateList;
        if (this.zYD7SXW6 != null) {
            k1RnCK1W(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        wZvYQ(this, z10);
        super.setEnabled(z10);
    }

    public void setEndIconActivated(boolean z10) {
        this.gmzPK.ydGaB1bU(z10);
    }

    public void setEndIconCheckable(boolean z10) {
        this.gmzPK.aNB31q(z10);
    }

    public void setEndIconContentDescription(int i10) {
        this.gmzPK.fIz14cTt(i10);
    }

    public void setEndIconDrawable(int i10) {
        this.gmzPK.m7KrVcu(i10);
    }

    public void setEndIconMinSize(int i10) {
        this.gmzPK.hOK23P5(i10);
    }

    public void setEndIconMode(int i10) {
        this.gmzPK.yiLiUsMh(i10);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        this.gmzPK.gOqrBax(onClickListener);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.gmzPK.bzHsCEa(onLongClickListener);
    }

    public void setEndIconScaleType(ImageView.ScaleType scaleType) {
        this.gmzPK.jNLC3lHE(scaleType);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        this.gmzPK.kOOHmYh(colorStateList);
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        this.gmzPK.wZvYQ(mode);
    }

    public void setEndIconVisible(boolean z10) {
        this.gmzPK.akPTh9t(z10);
    }

    public void setError(CharSequence charSequence) {
        if (!this.i2VlO.eTQUrp()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.i2VlO.sMxPLer();
        } else {
            this.i2VlO.sVizei(charSequence);
        }
    }

    public void setErrorAccessibilityLiveRegion(int i10) {
        this.i2VlO.gA0EO(i10);
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.i2VlO.fk0tr(charSequence);
    }

    public void setErrorEnabled(boolean z10) {
        this.i2VlO.z3luKc(z10);
    }

    public void setErrorIconDrawable(int i10) {
        this.gmzPK.oqgjooY(i10);
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        this.gmzPK.dhljW(onClickListener);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.gmzPK.pXVfQS(onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.gmzPK.baBvqf(colorStateList);
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        this.gmzPK.zlPyDfl(mode);
    }

    public void setErrorTextAppearance(int i10) {
        this.i2VlO.egsKh(i10);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.i2VlO.ceTXybVl(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z10) {
        if (this.v5dmPkk != z10) {
            this.v5dmPkk = z10;
            k1RnCK1W(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (fIz14cTt()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!fIz14cTt()) {
                setHelperTextEnabled(true);
            }
            this.i2VlO.m7KrVcu(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.i2VlO.myMyVU(colorStateList);
    }

    public void setHelperTextEnabled(boolean z10) {
        this.i2VlO.f4bPf(z10);
    }

    public void setHelperTextTextAppearance(int i10) {
        this.i2VlO.d3penA(i10);
    }

    public void setHint(CharSequence charSequence) {
        if (this.hPPIn) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(EmiUtil.EMI_PLAN_REQUEST_CODE);
        }
    }

    public void setHintAnimationEnabled(boolean z10) {
        this.qOG2riO = z10;
    }

    public void setHintEnabled(boolean z10) {
        if (z10 != this.hPPIn) {
            this.hPPIn = z10;
            if (z10) {
                CharSequence hint = this.zYD7SXW6.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.tEbMphw)) {
                        setHint(hint);
                    }
                    this.zYD7SXW6.setHint((CharSequence) null);
                }
                this.vzUOf = true;
            } else {
                this.vzUOf = false;
                if (!TextUtils.isEmpty(this.tEbMphw) && TextUtils.isEmpty(this.zYD7SXW6.getHint())) {
                    this.zYD7SXW6.setHint(this.tEbMphw);
                }
                setHintInternal(null);
            }
            if (this.zYD7SXW6 != null) {
                asrpyB();
            }
        }
    }

    public void setHintTextAppearance(int i10) {
        this.mMP995.zlPyDfl(i10);
        this.t6vEnjR = this.mMP995.mTWLV();
        if (this.zYD7SXW6 != null) {
            k1RnCK1W(false);
            asrpyB();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.t6vEnjR != colorStateList) {
            if (this.pJRO5 == null) {
                this.mMP995.gbFHS2(colorStateList);
            }
            this.t6vEnjR = colorStateList;
            if (this.zYD7SXW6 != null) {
                k1RnCK1W(false);
            }
        }
    }

    public void setLengthCounter(N1vNRFSd n1vNRFSd) {
        this.xnFvJEz = n1vNRFSd;
    }

    public void setMaxEms(int i10) {
        this.vskcqLTQ = i10;
        EditText editText = this.zYD7SXW6;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxEms(i10);
    }

    public void setMaxWidth(int i10) {
        this.dNE3s = i10;
        EditText editText = this.zYD7SXW6;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMaxWidth(i10);
    }

    public void setMaxWidthResource(int i10) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    public void setMinEms(int i10) {
        this.fdmP9GD = i10;
        EditText editText = this.zYD7SXW6;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinEms(i10);
    }

    public void setMinWidth(int i10) {
        this.pz7TsV = i10;
        EditText editText = this.zYD7SXW6;
        if (editText == null || i10 == -1) {
            return;
        }
        editText.setMinWidth(i10);
    }

    public void setMinWidthResource(int i10) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i10));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i10) {
        this.gmzPK.gbFHS2(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i10) {
        this.gmzPK.cn2fu(i10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z10) {
        this.gmzPK.e13FQ6(z10);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.gmzPK.ajI4U(colorStateList);
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.gmzPK.yRhi0ouT(mode);
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.kEFka3 == null) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.kEFka3 = appCompatTextView;
            appCompatTextView.setId(g13xi.W7Cnq5.textinput_placeholder);
            B7egvu.aB0u11(this.kEFka3, 2);
            Fade fadeETQUrp = eTQUrp();
            this.aunfN = fadeETQUrp;
            fadeETQUrp.pfHToxF(67L);
            this.lxTJQA = eTQUrp();
            setPlaceholderTextAppearance(this.gzG2nSGx);
            setPlaceholderTextColor(this.nhkrxQ);
        }
        if (TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.qLTwSRg) {
                setPlaceholderTextEnabled(true);
            }
            this.lw3QOa = charSequence;
        }
        u4hrVG5i();
    }

    public void setPlaceholderTextAppearance(int i10) {
        this.gzG2nSGx = i10;
        TextView textView = this.kEFka3;
        if (textView != null) {
            androidx.core.widget.Lx1jI.mTWLV(textView, i10);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.nhkrxQ != colorStateList) {
            this.nhkrxQ = colorStateList;
            TextView textView = this.kEFka3;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.vo5p9AUA.uYRSwDm(charSequence);
    }

    public void setPrefixTextAppearance(int i10) {
        this.vo5p9AUA.yxejkub(i10);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.vo5p9AUA.mTWLV(colorStateList);
    }

    public void setShapeAppearanceModel(q2br1ibc.SFMiYa sFMiYa) {
        q2br1ibc.HicDZW hicDZW = this.tsE7SX;
        if (hicDZW == null || hicDZW.gA0EO() == sFMiYa) {
            return;
        }
        this.xDFeab8G = sFMiYa;
        uTIfLNK0();
    }

    public void setStartIconCheckable(boolean z10) {
        this.vo5p9AUA.rJCQt16(z10);
    }

    public void setStartIconContentDescription(int i10) {
        setStartIconContentDescription(i10 != 0 ? getResources().getText(i10) : null);
    }

    public void setStartIconDrawable(int i10) {
        setStartIconDrawable(i10 != 0 ? epklhjf.MY3jR.aXYSYCVY(getContext(), i10) : null);
    }

    public void setStartIconMinSize(int i10) {
        this.vo5p9AUA.oyaOvpOs(i10);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        this.vo5p9AUA.n84TFkA9(onClickListener);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.vo5p9AUA.bsO5Vo(onLongClickListener);
    }

    public void setStartIconScaleType(ImageView.ScaleType scaleType) {
        this.vo5p9AUA.sMxPLer(scaleType);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        this.vo5p9AUA.c1pvtY(colorStateList);
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        this.vo5p9AUA.eImdmIyv(mode);
    }

    public void setStartIconVisible(boolean z10) {
        this.vo5p9AUA.mK94T(z10);
    }

    public void setSuffixText(CharSequence charSequence) {
        this.gmzPK.iQPti(charSequence);
    }

    public void setSuffixTextAppearance(int i10) {
        this.gmzPK.rCZ0V(i10);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.gmzPK.pGHyP(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(LNd998w lNd998w) {
        EditText editText = this.zYD7SXW6;
        if (editText != null) {
            B7egvu.iQPti(editText, lNd998w);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.lMYBjm1Z) {
            this.lMYBjm1Z = typeface;
            this.mMP995.rD35B(typeface);
            this.i2VlO.ydGaB1bU(typeface);
            TextView textView = this.cOkM2;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    public final void sgCXktTD(boolean z10, boolean z11) {
        int defaultColor = this.j22Ow9vN.getDefaultColor();
        int colorForState = this.j22Ow9vN.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.j22Ow9vN.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z10) {
            this.rIHX3 = colorForState2;
        } else if (z11) {
            this.rIHX3 = colorForState;
        } else {
            this.rIHX3 = defaultColor;
        }
    }

    public boolean sgXstV() {
        return this.gmzPK.fk0tr();
    }

    public final void supclA(Rect rect) {
        q2br1ibc.HicDZW hicDZW = this.iAc5tE;
        if (hicDZW != null) {
            int i10 = rect.bottom;
            hicDZW.setBounds(rect.left, i10 - this.utI2b6, rect.right, i10);
        }
        q2br1ibc.HicDZW hicDZW2 = this.jjhZYMmG;
        if (hicDZW2 != null) {
            int i11 = rect.bottom;
            hicDZW2.setBounds(rect.left, i11 - this.qIFPdAS, rect.right, i11);
        }
    }

    public final void u4hrVG5i() {
        EditText editText = this.zYD7SXW6;
        aB0u11(editText == null ? null : editText.getText());
    }

    public final void uTIfLNK0() {
        q2br1ibc.HicDZW hicDZW = this.tsE7SX;
        if (hicDZW == null) {
            return;
        }
        q2br1ibc.SFMiYa sFMiYaGA0EO = hicDZW.gA0EO();
        q2br1ibc.SFMiYa sFMiYa = this.xDFeab8G;
        if (sFMiYaGA0EO != sFMiYa) {
            this.tsE7SX.setShapeAppearanceModel(sFMiYa);
        }
        if (sMxPLer()) {
            this.tsE7SX.supclA(this.dUMDR3, this.rIHX3);
        }
        int iRJCQt16 = rJCQt16();
        this.rVVCuD = iRJCQt16;
        this.tsE7SX.oqgjooY(ColorStateList.valueOf(iRJCQt16));
        uYRSwDm();
        zgyCN88q();
    }

    public final void uYRSwDm() {
        if (this.iAc5tE == null || this.jjhZYMmG == null) {
            return;
        }
        if (c1pvtY()) {
            this.iAc5tE.oqgjooY(this.zYD7SXW6.isFocused() ? ColorStateList.valueOf(this.gCEutX) : ColorStateList.valueOf(this.rIHX3));
            this.jjhZYMmG.oqgjooY(ColorStateList.valueOf(this.rIHX3));
        }
        invalidate();
    }

    public final void wtGiK9b() {
        Iterator it2 = this.w8CBmK.iterator();
        while (it2.hasNext()) {
            ((XbU7b) it2.next()).eszJ2B0a(this);
        }
    }

    public final void yRhi0ouT() {
        ColorStateList colorStateList;
        ColorStateList colorStateListDUI84 = this.jac3rpKK;
        if (colorStateListDUI84 == null) {
            colorStateListDUI84 = rhrh7l5.MY3jR.dUI84(getContext(), g13xi.RFQ3AA8.colorControlActivated);
        }
        EditText editText = this.zYD7SXW6;
        if (editText == null || editText.getTextCursorDrawable() == null) {
            return;
        }
        Drawable drawableMutate = kvnq9ju.MY3jR.jAM6dcNA(this.zYD7SXW6.getTextCursorDrawable()).mutate();
        if (hOK23P5() && (colorStateList = this.egwiL) != null) {
            colorStateListDUI84 = colorStateList;
        }
        kvnq9ju.MY3jR.yxejkub(drawableMutate, colorStateListDUI84);
    }

    public boolean ydGaB1bU() {
        return this.i2VlO.eTQUrp();
    }

    public boolean yiLiUsMh() {
        return this.vzUOf;
    }

    public final void yxejkub(RectF rectF) {
        float f10 = rectF.left;
        int i10 = this.qfNLGfG;
        rectF.left = f10 - i10;
        rectF.right += i10;
    }

    public final q2br1ibc.HicDZW z3luKc(boolean z10) {
        float dimensionPixelOffset = getResources().getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_shape_corner_size_small_component);
        float f10 = z10 ? dimensionPixelOffset : 0.0f;
        EditText editText = this.zYD7SXW6;
        float popupElevation = editText instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText).getPopupElevation() : getResources().getDimensionPixelOffset(g13xi.N1vNRFSd.m3_comp_outlined_autocomplete_menu_container_elevation);
        int dimensionPixelOffset2 = getResources().getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_exposed_dropdown_menu_popup_vertical_padding);
        q2br1ibc.SFMiYa sFMiYaUTIfLNK0 = q2br1ibc.SFMiYa.eszJ2B0a().egsKh(f10).sgXstV(f10).sMxPLer(dimensionPixelOffset).nyeBEo(dimensionPixelOffset).uTIfLNK0();
        EditText editText2 = this.zYD7SXW6;
        q2br1ibc.HicDZW hicDZWUTIfLNK0 = q2br1ibc.HicDZW.uTIfLNK0(getContext(), popupElevation, editText2 instanceof MaterialAutoCompleteTextView ? ((MaterialAutoCompleteTextView) editText2).getDropDownBackgroundTintList() : null);
        hicDZWUTIfLNK0.setShapeAppearanceModel(sFMiYaUTIfLNK0);
        hicDZWUTIfLNK0.dhljW(0, dimensionPixelOffset2, 0, dimensionPixelOffset2);
        return hicDZWUTIfLNK0;
    }

    public final void zPJpxWz() {
        TextView textView = this.kEFka3;
        if (textView != null) {
            this.njNibPNp.addView(textView);
            this.kEFka3.setVisibility(0);
        }
    }

    public void zgyCN88q() {
        EditText editText = this.zYD7SXW6;
        if (editText == null || this.tsE7SX == null) {
            return;
        }
        if ((this.mmRtg || editText.getBackground() == null) && this.iKLSkMU1 != 0) {
            pGHyP();
            this.mmRtg = true;
        }
    }

    public final boolean zlPyDfl() {
        return (getStartIconDrawable() != null || (getPrefixText() != null && getPrefixTextView().getVisibility() == 0)) && this.vo5p9AUA.getMeasuredWidth() > 0;
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.textInputStyle);
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        this.gmzPK.sVizei(charSequence);
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.gmzPK.rrOpSI(drawable);
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.gmzPK.htsFy(drawable);
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.gmzPK.supclA(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.gmzPK.qCP0O(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        this.vo5p9AUA.jAM6dcNA(charSequence);
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.vo5p9AUA.rtsRj(drawable);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i10) {
        int i11 = cVvgdo;
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, i11), attributeSet, i10);
        this.fdmP9GD = -1;
        this.vskcqLTQ = -1;
        this.pz7TsV = -1;
        this.dNE3s = -1;
        this.i2VlO = new JmXmcSi(this);
        this.xnFvJEz = new N1vNRFSd() { // from class: com.google.android.material.textfield.EY5bX
            @Override // com.google.android.material.textfield.TextInputLayout.N1vNRFSd
            public final int eszJ2B0a(Editable editable) {
                return TextInputLayout.aXYSYCVY(editable);
            }
        };
        this.jG3Kcwxd = new Rect();
        this.pLwVUFgf = new Rect();
        this.x7Pg0Y = new RectF();
        this.w8CBmK = new LinkedHashSet();
        com.google.android.material.internal.AAnYcst aAnYcst = new com.google.android.material.internal.AAnYcst(this);
        this.mMP995 = aAnYcst;
        this.vdTItb1 = false;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.njNibPNp = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        TimeInterpolator timeInterpolator = dkax3h0.MY3jR.eszJ2B0a;
        aAnYcst.bJd1xA(timeInterpolator);
        aAnYcst.jwHWK(timeInterpolator);
        aAnYcst.supclA(8388659);
        int[] iArr = g13xi.VVpVRy.TextInputLayout;
        int i12 = g13xi.VVpVRy.TextInputLayout_counterTextAppearance;
        int i13 = g13xi.VVpVRy.TextInputLayout_counterOverflowTextAppearance;
        int i14 = g13xi.VVpVRy.TextInputLayout_errorTextAppearance;
        int i15 = g13xi.VVpVRy.TextInputLayout_helperTextTextAppearance;
        int i16 = g13xi.VVpVRy.TextInputLayout_hintTextAppearance;
        UvR31Td uvR31TdZPJpxWz = com.google.android.material.internal.IMpOqqn.zPJpxWz(context2, attributeSet, iArr, i10, i11, i12, i13, i14, i15, i16);
        LksRT6 lksRT6 = new LksRT6(this, uvR31TdZPJpxWz);
        this.vo5p9AUA = lksRT6;
        this.hPPIn = uvR31TdZPJpxWz.eszJ2B0a(g13xi.VVpVRy.TextInputLayout_hintEnabled, true);
        setHint(uvR31TdZPJpxWz.mTWLV(g13xi.VVpVRy.TextInputLayout_android_hint));
        this.qOG2riO = uvR31TdZPJpxWz.eszJ2B0a(g13xi.VVpVRy.TextInputLayout_hintAnimationEnabled, true);
        this.v5dmPkk = uvR31TdZPJpxWz.eszJ2B0a(g13xi.VVpVRy.TextInputLayout_expandedHintEnabled, true);
        int i17 = g13xi.VVpVRy.TextInputLayout_android_minEms;
        if (uvR31TdZPJpxWz.rtsRj(i17)) {
            setMinEms(uvR31TdZPJpxWz.qLLw0g(i17, -1));
        } else {
            int i18 = g13xi.VVpVRy.TextInputLayout_android_minWidth;
            if (uvR31TdZPJpxWz.rtsRj(i18)) {
                setMinWidth(uvR31TdZPJpxWz.osx7Pl0E(i18, -1));
            }
        }
        int i19 = g13xi.VVpVRy.TextInputLayout_android_maxEms;
        if (uvR31TdZPJpxWz.rtsRj(i19)) {
            setMaxEms(uvR31TdZPJpxWz.qLLw0g(i19, -1));
        } else {
            int i20 = g13xi.VVpVRy.TextInputLayout_android_maxWidth;
            if (uvR31TdZPJpxWz.rtsRj(i20)) {
                setMaxWidth(uvR31TdZPJpxWz.osx7Pl0E(i20, -1));
            }
        }
        this.xDFeab8G = q2br1ibc.SFMiYa.ivfTYNl(context2, attributeSet, i10, i11).uTIfLNK0();
        this.qfNLGfG = context2.getResources().getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_textinput_box_label_cutout_padding);
        this.pl7gz = uvR31TdZPJpxWz.ivfTYNl(g13xi.VVpVRy.TextInputLayout_boxCollapsedPaddingTop, 0);
        this.utI2b6 = uvR31TdZPJpxWz.osx7Pl0E(g13xi.VVpVRy.TextInputLayout_boxStrokeWidth, context2.getResources().getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_textinput_box_stroke_width_default));
        this.qIFPdAS = uvR31TdZPJpxWz.osx7Pl0E(g13xi.VVpVRy.TextInputLayout_boxStrokeWidthFocused, context2.getResources().getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_textinput_box_stroke_width_focused));
        this.dUMDR3 = this.utI2b6;
        float fZDWsfFRp = uvR31TdZPJpxWz.zDWsfFRp(g13xi.VVpVRy.TextInputLayout_boxCornerRadiusTopStart, -1.0f);
        float fZDWsfFRp2 = uvR31TdZPJpxWz.zDWsfFRp(g13xi.VVpVRy.TextInputLayout_boxCornerRadiusTopEnd, -1.0f);
        float fZDWsfFRp3 = uvR31TdZPJpxWz.zDWsfFRp(g13xi.VVpVRy.TextInputLayout_boxCornerRadiusBottomEnd, -1.0f);
        float fZDWsfFRp4 = uvR31TdZPJpxWz.zDWsfFRp(g13xi.VVpVRy.TextInputLayout_boxCornerRadiusBottomStart, -1.0f);
        q2br1ibc.SFMiYa.AAnYcst aAnYcstBsO5Vo = this.xDFeab8G.bsO5Vo();
        if (fZDWsfFRp >= 0.0f) {
            aAnYcstBsO5Vo.egsKh(fZDWsfFRp);
        }
        if (fZDWsfFRp2 >= 0.0f) {
            aAnYcstBsO5Vo.sgXstV(fZDWsfFRp2);
        }
        if (fZDWsfFRp3 >= 0.0f) {
            aAnYcstBsO5Vo.nyeBEo(fZDWsfFRp3);
        }
        if (fZDWsfFRp4 >= 0.0f) {
            aAnYcstBsO5Vo.sMxPLer(fZDWsfFRp4);
        }
        this.xDFeab8G = aAnYcstBsO5Vo.uTIfLNK0();
        ColorStateList colorStateListAXYSYCVY = qphrm.RFQ3AA8.aXYSYCVY(context2, uvR31TdZPJpxWz, g13xi.VVpVRy.TextInputLayout_boxBackgroundColor);
        if (colorStateListAXYSYCVY != null) {
            int defaultColor = colorStateListAXYSYCVY.getDefaultColor();
            this.e6J7pX = defaultColor;
            this.rVVCuD = defaultColor;
            if (colorStateListAXYSYCVY.isStateful()) {
                this.n9X1Hwmn = colorStateListAXYSYCVY.getColorForState(new int[]{-16842910}, -1);
                this.fUgw8K = colorStateListAXYSYCVY.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                this.vuQglJb = colorStateListAXYSYCVY.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.fUgw8K = this.e6J7pX;
                ColorStateList colorStateListEszJ2B0a = epklhjf.MY3jR.eszJ2B0a(context2, g13xi.LNd998w.mtrl_filled_background_color);
                this.n9X1Hwmn = colorStateListEszJ2B0a.getColorForState(new int[]{-16842910}, -1);
                this.vuQglJb = colorStateListEszJ2B0a.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
        } else {
            this.rVVCuD = 0;
            this.e6J7pX = 0;
            this.n9X1Hwmn = 0;
            this.fUgw8K = 0;
            this.vuQglJb = 0;
        }
        int i21 = g13xi.VVpVRy.TextInputLayout_android_textColorHint;
        if (uvR31TdZPJpxWz.rtsRj(i21)) {
            ColorStateList colorStateListELbhX59K = uvR31TdZPJpxWz.eLbhX59K(i21);
            this.t6vEnjR = colorStateListELbhX59K;
            this.pJRO5 = colorStateListELbhX59K;
        }
        int i22 = g13xi.VVpVRy.TextInputLayout_boxStrokeColor;
        ColorStateList colorStateListAXYSYCVY2 = qphrm.RFQ3AA8.aXYSYCVY(context2, uvR31TdZPJpxWz, i22);
        this.rpQQ1bZ = uvR31TdZPJpxWz.aXYSYCVY(i22, 0);
        this.gCEutX = fc6oya3h.RFQ3AA8.eLbhX59K(context2, g13xi.LNd998w.mtrl_textinput_default_box_stroke_color);
        this.iSYsk6K = fc6oya3h.RFQ3AA8.eLbhX59K(context2, g13xi.LNd998w.mtrl_textinput_disabled_color);
        this.fuOP47Cb = fc6oya3h.RFQ3AA8.eLbhX59K(context2, g13xi.LNd998w.mtrl_textinput_hovered_box_stroke_color);
        if (colorStateListAXYSYCVY2 != null) {
            setBoxStrokeColorStateList(colorStateListAXYSYCVY2);
        }
        int i23 = g13xi.VVpVRy.TextInputLayout_boxStrokeErrorColor;
        if (uvR31TdZPJpxWz.rtsRj(i23)) {
            setBoxStrokeErrorColor(qphrm.RFQ3AA8.aXYSYCVY(context2, uvR31TdZPJpxWz, i23));
        }
        if (uvR31TdZPJpxWz.uYRSwDm(i16, -1) != -1) {
            setHintTextAppearance(uvR31TdZPJpxWz.uYRSwDm(i16, 0));
        }
        this.jac3rpKK = uvR31TdZPJpxWz.eLbhX59K(g13xi.VVpVRy.TextInputLayout_cursorColor);
        this.egwiL = uvR31TdZPJpxWz.eLbhX59K(g13xi.VVpVRy.TextInputLayout_cursorErrorColor);
        int iUYRSwDm = uvR31TdZPJpxWz.uYRSwDm(i14, 0);
        CharSequence charSequenceMTWLV = uvR31TdZPJpxWz.mTWLV(g13xi.VVpVRy.TextInputLayout_errorContentDescription);
        int iQLLw0g = uvR31TdZPJpxWz.qLLw0g(g13xi.VVpVRy.TextInputLayout_errorAccessibilityLiveRegion, 1);
        boolean zEszJ2B0a = uvR31TdZPJpxWz.eszJ2B0a(g13xi.VVpVRy.TextInputLayout_errorEnabled, false);
        int iUYRSwDm2 = uvR31TdZPJpxWz.uYRSwDm(i15, 0);
        boolean zEszJ2B0a2 = uvR31TdZPJpxWz.eszJ2B0a(g13xi.VVpVRy.TextInputLayout_helperTextEnabled, false);
        CharSequence charSequenceMTWLV2 = uvR31TdZPJpxWz.mTWLV(g13xi.VVpVRy.TextInputLayout_helperText);
        int iUYRSwDm3 = uvR31TdZPJpxWz.uYRSwDm(g13xi.VVpVRy.TextInputLayout_placeholderTextAppearance, 0);
        CharSequence charSequenceMTWLV3 = uvR31TdZPJpxWz.mTWLV(g13xi.VVpVRy.TextInputLayout_placeholderText);
        boolean zEszJ2B0a3 = uvR31TdZPJpxWz.eszJ2B0a(g13xi.VVpVRy.TextInputLayout_counterEnabled, false);
        setCounterMaxLength(uvR31TdZPJpxWz.qLLw0g(g13xi.VVpVRy.TextInputLayout_counterMaxLength, -1));
        this.ytgMq = uvR31TdZPJpxWz.uYRSwDm(i12, 0);
        this.sRtu3PUY = uvR31TdZPJpxWz.uYRSwDm(i13, 0);
        setBoxBackgroundMode(uvR31TdZPJpxWz.qLLw0g(g13xi.VVpVRy.TextInputLayout_boxBackgroundMode, 0));
        setErrorContentDescription(charSequenceMTWLV);
        setErrorAccessibilityLiveRegion(iQLLw0g);
        setCounterOverflowTextAppearance(this.sRtu3PUY);
        setHelperTextTextAppearance(iUYRSwDm2);
        setErrorTextAppearance(iUYRSwDm);
        setCounterTextAppearance(this.ytgMq);
        setPlaceholderText(charSequenceMTWLV3);
        setPlaceholderTextAppearance(iUYRSwDm3);
        int i24 = g13xi.VVpVRy.TextInputLayout_errorTextColor;
        if (uvR31TdZPJpxWz.rtsRj(i24)) {
            setErrorTextColor(uvR31TdZPJpxWz.eLbhX59K(i24));
        }
        int i25 = g13xi.VVpVRy.TextInputLayout_helperTextTextColor;
        if (uvR31TdZPJpxWz.rtsRj(i25)) {
            setHelperTextColor(uvR31TdZPJpxWz.eLbhX59K(i25));
        }
        int i26 = g13xi.VVpVRy.TextInputLayout_hintTextColor;
        if (uvR31TdZPJpxWz.rtsRj(i26)) {
            setHintTextColor(uvR31TdZPJpxWz.eLbhX59K(i26));
        }
        int i27 = g13xi.VVpVRy.TextInputLayout_counterTextColor;
        if (uvR31TdZPJpxWz.rtsRj(i27)) {
            setCounterTextColor(uvR31TdZPJpxWz.eLbhX59K(i27));
        }
        int i28 = g13xi.VVpVRy.TextInputLayout_counterOverflowTextColor;
        if (uvR31TdZPJpxWz.rtsRj(i28)) {
            setCounterOverflowTextColor(uvR31TdZPJpxWz.eLbhX59K(i28));
        }
        int i29 = g13xi.VVpVRy.TextInputLayout_placeholderTextColor;
        if (uvR31TdZPJpxWz.rtsRj(i29)) {
            setPlaceholderTextColor(uvR31TdZPJpxWz.eLbhX59K(i29));
        }
        NUIvmoc nUIvmoc = new NUIvmoc(this, uvR31TdZPJpxWz);
        this.gmzPK = nUIvmoc;
        boolean zEszJ2B0a4 = uvR31TdZPJpxWz.eszJ2B0a(g13xi.VVpVRy.TextInputLayout_android_enabled, true);
        uvR31TdZPJpxWz.c1pvtY();
        B7egvu.aB0u11(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            B7egvu.pv6OM(this, 1);
        }
        frameLayout.addView(lksRT6);
        frameLayout.addView(nUIvmoc);
        addView(frameLayout);
        setEnabled(zEszJ2B0a4);
        setHelperTextEnabled(zEszJ2B0a2);
        setErrorEnabled(zEszJ2B0a);
        setCounterEnabled(zEszJ2B0a3);
        setHelperText(charSequenceMTWLV2);
    }

    public void setHint(int i10) {
        setHint(i10 != 0 ? getResources().getText(i10) : null);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements TextWatcher {
        public int njNibPNp;
        public final /* synthetic */ EditText vo5p9AUA;

        public MY3jR(EditText editText) {
            this.vo5p9AUA = editText;
            this.njNibPNp = editText.getLineCount();
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.k1RnCK1W(!textInputLayout.x1WJE9FH);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.zigsCJW) {
                textInputLayout2.qCP0O(editable);
            }
            if (TextInputLayout.this.qLTwSRg) {
                TextInputLayout.this.aB0u11(editable);
            }
            int lineCount = this.vo5p9AUA.getLineCount();
            int i10 = this.njNibPNp;
            if (lineCount != i10) {
                if (lineCount < i10) {
                    int iETQUrp = B7egvu.eTQUrp(this.vo5p9AUA);
                    int i11 = TextInputLayout.this.p6iT88D;
                    if (iETQUrp != i11) {
                        this.vo5p9AUA.setMinimumHeight(i11);
                    }
                }
                this.njNibPNp = lineCount;
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
