package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.core.view.B7egvu;
import kotlin.jvm.internal.LongCompanionObject;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class VI3TfJlk extends O5Z56VT6 {
    public static final boolean rtsRj = true;
    public final TimeInterpolator dUI84;
    public final int ivfTYNl;
    public ValueAnimator jAM6dcNA;
    public AccessibilityManager mTWLV;
    public AutoCompleteTextView oZ7qYn;
    public final int osx7Pl0E;
    public boolean q1ORKN;
    public final n61oxo9k.RFQ3AA8.MY3jR qLLw0g;
    public ValueAnimator rJCQt16;
    public final View.OnClickListener rjljd6i;
    public boolean uTIfLNK0;
    public boolean uYRSwDm;
    public long yxejkub;
    public final View.OnFocusChangeListener zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public MY3jR() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            VI3TfJlk.this.jAM6dcNA();
            VI3TfJlk.this.jAM6dcNA.start();
        }
    }

    public VI3TfJlk(NUIvmoc nUIvmoc) {
        super(nUIvmoc);
        this.rjljd6i = new View.OnClickListener() { // from class: com.google.android.material.textfield.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.d3penA();
            }
        };
        this.zPJpxWz = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.VVpVRy
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                VI3TfJlk.eImdmIyv(this.njNibPNp, view, z10);
            }
        };
        this.qLLw0g = new n61oxo9k.RFQ3AA8.MY3jR() { // from class: com.google.android.material.textfield.SFMiYa
            @Override // n61oxo9k.RFQ3AA8.MY3jR
            public final void onTouchExplorationStateChanged(boolean z10) {
                VI3TfJlk.sMxPLer(this.eszJ2B0a, z10);
            }
        };
        this.yxejkub = LongCompanionObject.MAX_VALUE;
        Context context = nUIvmoc.getContext();
        int i10 = g13xi.RFQ3AA8.motionDurationShort3;
        this.osx7Pl0E = rsd3jae.JQAVH.osx7Pl0E(context, i10, 67);
        this.ivfTYNl = rsd3jae.JQAVH.osx7Pl0E(nUIvmoc.getContext(), i10, 50);
        this.dUI84 = rsd3jae.JQAVH.dUI84(nUIvmoc.getContext(), g13xi.RFQ3AA8.motionEasingLinearInterpolator, dkax3h0.MY3jR.eszJ2B0a);
    }

    public static /* synthetic */ void bsO5Vo(VI3TfJlk vI3TfJlk) {
        boolean zIsPopupShowing = vI3TfJlk.oZ7qYn.isPopupShowing();
        vI3TfJlk.egsKh(zIsPopupShowing);
        vI3TfJlk.uTIfLNK0 = zIsPopupShowing;
    }

    public static /* synthetic */ void c1pvtY(VI3TfJlk vI3TfJlk, ValueAnimator valueAnimator) {
        vI3TfJlk.getClass();
        vI3TfJlk.zDWsfFRp.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void eImdmIyv(VI3TfJlk vI3TfJlk, View view, boolean z10) {
        vI3TfJlk.q1ORKN = z10;
        vI3TfJlk.jAM6dcNA();
        if (z10) {
            return;
        }
        vI3TfJlk.egsKh(false);
        vI3TfJlk.uTIfLNK0 = false;
    }

    public static /* synthetic */ void eTQUrp(VI3TfJlk vI3TfJlk) {
        vI3TfJlk.f4bPf();
        vI3TfJlk.egsKh(false);
    }

    private void fk0tr() {
        this.jAM6dcNA = gA0EO(this.osx7Pl0E, 0.0f, 1.0f);
        ValueAnimator valueAnimatorGA0EO = gA0EO(this.ivfTYNl, 1.0f, 0.0f);
        this.rJCQt16 = valueAnimatorGA0EO;
        valueAnimatorGA0EO.addListener(new MY3jR());
    }

    public static AutoCompleteTextView jdF33N(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    public static /* synthetic */ boolean mK94T(VI3TfJlk vI3TfJlk, View view, MotionEvent motionEvent) {
        vI3TfJlk.getClass();
        if (motionEvent.getAction() == 1) {
            if (vI3TfJlk.z3luKc()) {
                vI3TfJlk.uTIfLNK0 = false;
            }
            vI3TfJlk.d3penA();
            vI3TfJlk.f4bPf();
        }
        return false;
    }

    public static /* synthetic */ void sMxPLer(VI3TfJlk vI3TfJlk, boolean z10) {
        AutoCompleteTextView autoCompleteTextView = vI3TfJlk.oZ7qYn;
        if (autoCompleteTextView == null || Gyx10a.eszJ2B0a(autoCompleteTextView)) {
            return;
        }
        B7egvu.aB0u11(vI3TfJlk.zDWsfFRp, z10 ? 2 : 1);
    }

    public final void ceTXybVl() {
        this.oZ7qYn.setOnTouchListener(new View.OnTouchListener() { // from class: com.google.android.material.textfield.JQAVH
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return VI3TfJlk.mK94T(this.njNibPNp, view, motionEvent);
            }
        });
        if (rtsRj) {
            this.oZ7qYn.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.Lx1jI
                @Override // android.widget.AutoCompleteTextView.OnDismissListener
                public final void onDismiss() {
                    VI3TfJlk.eTQUrp(this.eszJ2B0a);
                }
            });
        }
        this.oZ7qYn.setThreshold(0);
    }

    public final void d3penA() {
        if (this.oZ7qYn == null) {
            return;
        }
        if (z3luKc()) {
            this.uTIfLNK0 = false;
        }
        if (this.uTIfLNK0) {
            this.uTIfLNK0 = false;
            return;
        }
        if (rtsRj) {
            egsKh(!this.uYRSwDm);
        } else {
            this.uYRSwDm = !this.uYRSwDm;
            jAM6dcNA();
        }
        if (!this.uYRSwDm) {
            this.oZ7qYn.dismissDropDown();
        } else {
            this.oZ7qYn.requestFocus();
            this.oZ7qYn.showDropDown();
        }
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public int eLbhX59K() {
        return g13xi.Lx1jI.exposed_dropdown_menu_content_description;
    }

    public final void egsKh(boolean z10) {
        if (this.uYRSwDm != z10) {
            this.uYRSwDm = z10;
            this.jAM6dcNA.cancel();
            this.rJCQt16.start();
        }
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void eszJ2B0a(Editable editable) {
        if (this.mTWLV.isTouchExplorationEnabled() && Gyx10a.eszJ2B0a(this.oZ7qYn) && !this.zDWsfFRp.hasFocus()) {
            this.oZ7qYn.dismissDropDown();
        }
        this.oZ7qYn.post(new Runnable() { // from class: com.google.android.material.textfield.U080F
            @Override // java.lang.Runnable
            public final void run() {
                VI3TfJlk.bsO5Vo(this.njNibPNp);
            }
        });
    }

    public final void f4bPf() {
        this.uTIfLNK0 = true;
        this.yxejkub = System.currentTimeMillis();
    }

    public final ValueAnimator gA0EO(int i10, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.dUI84);
        valueAnimatorOfFloat.setDuration(i10);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.HicDZW
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                VI3TfJlk.c1pvtY(this.eszJ2B0a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public View.OnFocusChangeListener ivfTYNl() {
        return this.zPJpxWz;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void mTWLV(View view, AccessibilityEvent accessibilityEvent) {
        if (!this.mTWLV.isEnabled() || Gyx10a.eszJ2B0a(this.oZ7qYn)) {
            return;
        }
        boolean z10 = (accessibilityEvent.getEventType() == 32768 || accessibilityEvent.getEventType() == 8) && this.uYRSwDm && !this.oZ7qYn.isPopupShowing();
        if (accessibilityEvent.getEventType() == 1 || z10) {
            d3penA();
            f4bPf();
        }
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void n84TFkA9() {
        AutoCompleteTextView autoCompleteTextView = this.oZ7qYn;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            if (rtsRj) {
                this.oZ7qYn.setOnDismissListener(null);
            }
        }
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public n61oxo9k.RFQ3AA8.MY3jR oZ7qYn() {
        return this.qLLw0g;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public View.OnClickListener osx7Pl0E() {
        return this.rjljd6i;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public boolean oyaOvpOs() {
        return true;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public boolean q1ORKN() {
        return true;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public boolean qLLw0g() {
        return this.q1ORKN;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public boolean rjljd6i(int i10) {
        return i10 != 0;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void rtsRj() {
        fk0tr();
        this.mTWLV = (AccessibilityManager) this.eLbhX59K.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public boolean uTIfLNK0() {
        return this.uYRSwDm;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void uYRSwDm(EditText editText) {
        this.oZ7qYn = jdF33N(editText);
        ceTXybVl();
        this.eszJ2B0a.setErrorIconDrawable((Drawable) null);
        if (!Gyx10a.eszJ2B0a(editText) && this.mTWLV.isTouchExplorationEnabled()) {
            B7egvu.aB0u11(this.zDWsfFRp, 2);
        }
        this.eszJ2B0a.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void yxejkub(View view, n61oxo9k.LksRT6 lksRT6) {
        if (!Gyx10a.eszJ2B0a(this.oZ7qYn)) {
            lksRT6.cNOKsX(Spinner.class.getName());
        }
        if (lksRT6.baBvqf()) {
            lksRT6.cSo0B(null);
        }
    }

    public final boolean z3luKc() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.yxejkub;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public int zDWsfFRp() {
        return rtsRj ? g13xi.XbU7b.mtrl_dropdown_arrow : g13xi.XbU7b.mtrl_ic_arrow_drop_down;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public boolean zPJpxWz() {
        return true;
    }
}
