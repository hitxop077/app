package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.Editable;
import android.view.View;
import android.widget.EditText;
import easypay.manager.Constants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class XbU7b extends O5Z56VT6 {
    public final TimeInterpolator dUI84;
    public final int ivfTYNl;
    public final TimeInterpolator oZ7qYn;
    public final int osx7Pl0E;
    public AnimatorSet q1ORKN;
    public final View.OnFocusChangeListener qLLw0g;
    public EditText rjljd6i;
    public ValueAnimator uTIfLNK0;
    public final View.OnClickListener zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            XbU7b.this.aXYSYCVY.akPTh9t(false);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public MY3jR() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            XbU7b.this.aXYSYCVY.akPTh9t(true);
        }
    }

    public XbU7b(NUIvmoc nUIvmoc) {
        super(nUIvmoc);
        this.zPJpxWz = new View.OnClickListener() { // from class: com.google.android.material.textfield.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                XbU7b.bsO5Vo(this.njNibPNp, view);
            }
        };
        this.qLLw0g = new View.OnFocusChangeListener() { // from class: com.google.android.material.textfield.AAnYcst
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z10) {
                XbU7b xbU7b = this.njNibPNp;
                xbU7b.eTQUrp(xbU7b.gA0EO());
            }
        };
        Context context = nUIvmoc.getContext();
        int i10 = g13xi.RFQ3AA8.motionDurationShort3;
        this.ivfTYNl = rsd3jae.JQAVH.osx7Pl0E(context, i10, 100);
        this.osx7Pl0E = rsd3jae.JQAVH.osx7Pl0E(nUIvmoc.getContext(), i10, Constants.ACTION_PASSWORD_VIEWER_WITHOUT_SUBMIT_BTN);
        this.dUI84 = rsd3jae.JQAVH.dUI84(nUIvmoc.getContext(), g13xi.RFQ3AA8.motionEasingLinearInterpolator, dkax3h0.MY3jR.eszJ2B0a);
        this.oZ7qYn = rsd3jae.JQAVH.dUI84(nUIvmoc.getContext(), g13xi.RFQ3AA8.motionEasingEmphasizedInterpolator, dkax3h0.MY3jR.zDWsfFRp);
    }

    public static /* synthetic */ void bsO5Vo(XbU7b xbU7b, View view) {
        EditText editText = xbU7b.rjljd6i;
        if (editText == null) {
            return;
        }
        Editable text = editText.getText();
        if (text != null) {
            text.clear();
        }
        xbU7b.jAM6dcNA();
    }

    public static /* synthetic */ void c1pvtY(XbU7b xbU7b, ValueAnimator valueAnimator) {
        xbU7b.getClass();
        xbU7b.zDWsfFRp.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
    }

    public static /* synthetic */ void eImdmIyv(XbU7b xbU7b, ValueAnimator valueAnimator) {
        xbU7b.getClass();
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        xbU7b.zDWsfFRp.setScaleX(fFloatValue);
        xbU7b.zDWsfFRp.setScaleY(fFloatValue);
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public View.OnFocusChangeListener dUI84() {
        return this.qLLw0g;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public int eLbhX59K() {
        return g13xi.Lx1jI.clear_text_end_icon_content_description;
    }

    public final void eTQUrp(boolean z10) {
        boolean z11 = this.aXYSYCVY.fk0tr() == z10;
        if (z10 && !this.q1ORKN.isRunning()) {
            this.uTIfLNK0.cancel();
            this.q1ORKN.start();
            if (z11) {
                this.q1ORKN.end();
                return;
            }
            return;
        }
        if (z10) {
            return;
        }
        this.q1ORKN.cancel();
        this.uTIfLNK0.start();
        if (z11) {
            this.uTIfLNK0.end();
        }
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void eszJ2B0a(Editable editable) {
        if (this.aXYSYCVY.sMxPLer() != null) {
            return;
        }
        eTQUrp(gA0EO());
    }

    public final boolean gA0EO() {
        EditText editText = this.rjljd6i;
        if (editText != null) {
            return (editText.hasFocus() || this.zDWsfFRp.hasFocus()) && this.rjljd6i.getText().length() > 0;
        }
        return false;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public View.OnFocusChangeListener ivfTYNl() {
        return this.qLLw0g;
    }

    public final void jdF33N() {
        ValueAnimator valueAnimatorWtGiK9b = wtGiK9b();
        ValueAnimator valueAnimatorNyeBEo = nyeBEo(0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        this.q1ORKN = animatorSet;
        animatorSet.playTogether(valueAnimatorWtGiK9b, valueAnimatorNyeBEo);
        this.q1ORKN.addListener(new MY3jR());
        ValueAnimator valueAnimatorNyeBEo2 = nyeBEo(1.0f, 0.0f);
        this.uTIfLNK0 = valueAnimatorNyeBEo2;
        valueAnimatorNyeBEo2.addListener(new AAnYcst());
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void n84TFkA9() {
        EditText editText = this.rjljd6i;
        if (editText != null) {
            editText.post(new Runnable() { // from class: com.google.android.material.textfield.LNd998w
                @Override // java.lang.Runnable
                public final void run() {
                    this.njNibPNp.eTQUrp(true);
                }
            });
        }
    }

    public final ValueAnimator nyeBEo(float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(this.dUI84);
        valueAnimatorOfFloat.setDuration(this.ivfTYNl);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.RFQ3AA8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                XbU7b.c1pvtY(this.eszJ2B0a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public View.OnClickListener osx7Pl0E() {
        return this.zPJpxWz;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void rJCQt16(boolean z10) {
        if (this.aXYSYCVY.sMxPLer() == null) {
            return;
        }
        eTQUrp(z10);
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void rtsRj() {
        jdF33N();
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public void uYRSwDm(EditText editText) {
        this.rjljd6i = editText;
        this.eszJ2B0a.setEndIconVisible(gA0EO());
    }

    public final ValueAnimator wtGiK9b() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.oZ7qYn);
        valueAnimatorOfFloat.setDuration(this.osx7Pl0E);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.textfield.N1vNRFSd
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                XbU7b.eImdmIyv(this.eszJ2B0a, valueAnimator);
            }
        });
        return valueAnimatorOfFloat;
    }

    @Override // com.google.android.material.textfield.O5Z56VT6
    public int zDWsfFRp() {
        return g13xi.XbU7b.mtrl_ic_cancel;
    }
}
