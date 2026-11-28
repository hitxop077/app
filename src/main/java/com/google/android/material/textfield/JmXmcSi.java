package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.B7egvu;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class JmXmcSi {
    public final int aXYSYCVY;
    public ColorStateList bsO5Vo;
    public boolean c1pvtY;
    public final Context dUI84;
    public TextView eImdmIyv;
    public final int eLbhX59K;
    public ColorStateList eTQUrp;
    public final int eszJ2B0a;
    public final TimeInterpolator ivfTYNl;
    public TextView jAM6dcNA;
    public int mK94T;
    public CharSequence mTWLV;
    public int n84TFkA9;
    public Typeface nyeBEo;
    public final TextInputLayout oZ7qYn;
    public final TimeInterpolator osx7Pl0E;
    public int oyaOvpOs;
    public Animator q1ORKN;
    public FrameLayout qLLw0g;
    public boolean rJCQt16;
    public LinearLayout rjljd6i;
    public CharSequence rtsRj;
    public CharSequence sMxPLer;
    public final float uTIfLNK0;
    public int uYRSwDm;
    public int yxejkub;
    public final TimeInterpolator zDWsfFRp;
    public int zPJpxWz;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends View.AccessibilityDelegate {
        public AAnYcst() {
        }

        @Override // android.view.View.AccessibilityDelegate
        public void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
            EditText editText = JmXmcSi.this.oZ7qYn.getEditText();
            if (editText != null) {
                accessibilityNodeInfo.setLabeledBy(editText);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public final /* synthetic */ TextView aXYSYCVY;
        public final /* synthetic */ int eLbhX59K;
        public final /* synthetic */ int eszJ2B0a;
        public final /* synthetic */ TextView zDWsfFRp;

        public MY3jR(int i10, TextView textView, int i11, TextView textView2) {
            this.eszJ2B0a = i10;
            this.aXYSYCVY = textView;
            this.eLbhX59K = i11;
            this.zDWsfFRp = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            JmXmcSi.this.uYRSwDm = this.eszJ2B0a;
            JmXmcSi.this.q1ORKN = null;
            TextView textView = this.aXYSYCVY;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.eLbhX59K == 1 && JmXmcSi.this.jAM6dcNA != null) {
                    JmXmcSi.this.jAM6dcNA.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.zDWsfFRp;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.zDWsfFRp.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.zDWsfFRp;
            if (textView != null) {
                textView.setVisibility(0);
                this.zDWsfFRp.setAlpha(0.0f);
            }
        }
    }

    public JmXmcSi(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.dUI84 = context;
        this.oZ7qYn = textInputLayout;
        this.uTIfLNK0 = context.getResources().getDimensionPixelSize(g13xi.N1vNRFSd.design_textinput_caption_translate_y);
        int i10 = g13xi.RFQ3AA8.motionDurationShort4;
        this.eszJ2B0a = rsd3jae.JQAVH.osx7Pl0E(context, i10, 217);
        this.aXYSYCVY = rsd3jae.JQAVH.osx7Pl0E(context, g13xi.RFQ3AA8.motionDurationMedium4, 167);
        this.eLbhX59K = rsd3jae.JQAVH.osx7Pl0E(context, i10, 167);
        int i11 = g13xi.RFQ3AA8.motionEasingEmphasizedDecelerateInterpolator;
        this.zDWsfFRp = rsd3jae.JQAVH.dUI84(context, i11, dkax3h0.MY3jR.zDWsfFRp);
        TimeInterpolator timeInterpolator = dkax3h0.MY3jR.eszJ2B0a;
        this.ivfTYNl = rsd3jae.JQAVH.dUI84(context, i11, timeInterpolator);
        this.osx7Pl0E = rsd3jae.JQAVH.dUI84(context, g13xi.RFQ3AA8.motionEasingLinearInterpolator, timeInterpolator);
    }

    public final void aNB31q(ViewGroup viewGroup, int i10) {
        if (i10 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    public final int bsO5Vo(boolean z10, int i10, int i11) {
        return z10 ? this.dUI84.getResources().getDimensionPixelSize(i10) : i11;
    }

    public void c1pvtY() {
        oZ7qYn();
        int i10 = this.uYRSwDm;
        if (i10 == 2) {
            this.yxejkub = 0;
        }
        rrOpSI(i10, this.yxejkub, fIz14cTt(this.eImdmIyv, ""));
    }

    public void ceTXybVl(ColorStateList colorStateList) {
        this.bsO5Vo = colorStateList;
        TextView textView = this.jAM6dcNA;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public void d3penA(int i10) {
        this.mK94T = i10;
        TextView textView = this.eImdmIyv;
        if (textView != null) {
            androidx.core.widget.Lx1jI.mTWLV(textView, i10);
        }
    }

    public final boolean dUI84() {
        return (this.rjljd6i == null || this.oZ7qYn.getEditText() == null) ? false : true;
    }

    public final boolean eImdmIyv(int i10) {
        return (i10 != 1 || this.jAM6dcNA == null || TextUtils.isEmpty(this.mTWLV)) ? false : true;
    }

    public boolean eTQUrp() {
        return this.rJCQt16;
    }

    public void egsKh(int i10) {
        this.n84TFkA9 = i10;
        TextView textView = this.jAM6dcNA;
        if (textView != null) {
            this.oZ7qYn.dhljW(textView, i10);
        }
    }

    public void f4bPf(boolean z10) {
        if (this.c1pvtY == z10) {
            return;
        }
        oZ7qYn();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.dUI84);
            this.eImdmIyv = appCompatTextView;
            appCompatTextView.setId(g13xi.W7Cnq5.textinput_helper_text);
            this.eImdmIyv.setTextAlignment(5);
            Typeface typeface = this.nyeBEo;
            if (typeface != null) {
                this.eImdmIyv.setTypeface(typeface);
            }
            this.eImdmIyv.setVisibility(4);
            B7egvu.pGHyP(this.eImdmIyv, 1);
            d3penA(this.mK94T);
            myMyVU(this.eTQUrp);
            ivfTYNl(this.eImdmIyv, 1);
            this.eImdmIyv.setAccessibilityDelegate(new AAnYcst());
        } else {
            c1pvtY();
            wtGiK9b(this.eImdmIyv, 1);
            this.eImdmIyv = null;
            this.oZ7qYn.rCZ0V();
            this.oZ7qYn.pv6OM();
        }
        this.c1pvtY = z10;
    }

    public final boolean fIz14cTt(TextView textView, CharSequence charSequence) {
        if (B7egvu.yiLiUsMh(this.oZ7qYn) && this.oZ7qYn.isEnabled()) {
            return (this.yxejkub == this.uYRSwDm && textView != null && TextUtils.equals(textView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public void fk0tr(CharSequence charSequence) {
        this.rtsRj = charSequence;
        TextView textView = this.jAM6dcNA;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    public void gA0EO(int i10) {
        this.oyaOvpOs = i10;
        TextView textView = this.jAM6dcNA;
        if (textView != null) {
            B7egvu.pGHyP(textView, i10);
        }
    }

    public void ivfTYNl(TextView textView, int i10) {
        if (this.rjljd6i == null && this.qLLw0g == null) {
            LinearLayout linearLayout = new LinearLayout(this.dUI84);
            this.rjljd6i = linearLayout;
            linearLayout.setOrientation(0);
            this.oZ7qYn.addView(this.rjljd6i, -1, -2);
            this.qLLw0g = new FrameLayout(this.dUI84);
            this.rjljd6i.addView(this.qLLw0g, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.oZ7qYn.getEditText() != null) {
                osx7Pl0E();
            }
        }
        if (mK94T(i10)) {
            this.qLLw0g.setVisibility(0);
            this.qLLw0g.addView(textView);
        } else {
            this.rjljd6i.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.rjljd6i.setVisibility(0);
        this.zPJpxWz++;
    }

    public ColorStateList jAM6dcNA() {
        TextView textView = this.jAM6dcNA;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    public final void jdF33N(int i10, int i11) {
        TextView textViewUTIfLNK0;
        TextView textViewUTIfLNK1;
        if (i10 == i11) {
            return;
        }
        if (i11 != 0 && (textViewUTIfLNK1 = uTIfLNK0(i11)) != null) {
            textViewUTIfLNK1.setVisibility(0);
            textViewUTIfLNK1.setAlpha(1.0f);
        }
        if (i10 != 0 && (textViewUTIfLNK0 = uTIfLNK0(i10)) != null) {
            textViewUTIfLNK0.setVisibility(4);
            if (i10 == 1) {
                textViewUTIfLNK0.setText((CharSequence) null);
            }
        }
        this.uYRSwDm = i11;
    }

    public void m7KrVcu(CharSequence charSequence) {
        oZ7qYn();
        this.sMxPLer = charSequence;
        this.eImdmIyv.setText(charSequence);
        int i10 = this.uYRSwDm;
        if (i10 != 2) {
            this.yxejkub = 2;
        }
        rrOpSI(i10, this.yxejkub, fIz14cTt(this.eImdmIyv, charSequence));
    }

    public boolean mK94T(int i10) {
        return i10 == 0 || i10 == 1;
    }

    public CharSequence mTWLV() {
        return this.mTWLV;
    }

    public void myMyVU(ColorStateList colorStateList) {
        this.eTQUrp = colorStateList;
        TextView textView = this.eImdmIyv;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    public int n84TFkA9() {
        TextView textView = this.eImdmIyv;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public boolean nyeBEo() {
        return this.c1pvtY;
    }

    public void oZ7qYn() {
        Animator animator = this.q1ORKN;
        if (animator != null) {
            animator.cancel();
        }
    }

    public void osx7Pl0E() {
        if (dUI84()) {
            EditText editText = this.oZ7qYn.getEditText();
            boolean zZPJpxWz = qphrm.RFQ3AA8.zPJpxWz(this.dUI84);
            LinearLayout linearLayout = this.rjljd6i;
            int i10 = g13xi.N1vNRFSd.material_helper_text_font_1_3_padding_horizontal;
            B7egvu.gGesuy64(linearLayout, bsO5Vo(zZPJpxWz, i10, B7egvu.gA0EO(editText)), bsO5Vo(zZPJpxWz, g13xi.N1vNRFSd.material_helper_text_font_1_3_padding_top, this.dUI84.getResources().getDimensionPixelSize(g13xi.N1vNRFSd.material_helper_text_default_padding_top)), bsO5Vo(zZPJpxWz, i10, B7egvu.jdF33N(editText)), 0);
        }
    }

    public View oyaOvpOs() {
        return this.eImdmIyv;
    }

    public boolean q1ORKN() {
        return eImdmIyv(this.yxejkub);
    }

    public final ObjectAnimator qLLw0g(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.uTIfLNK0, 0.0f);
        objectAnimatorOfFloat.setDuration(this.eszJ2B0a);
        objectAnimatorOfFloat.setInterpolator(this.zDWsfFRp);
        return objectAnimatorOfFloat;
    }

    public int rJCQt16() {
        TextView textView = this.jAM6dcNA;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    public final void rjljd6i(List list, boolean z10, TextView textView, int i10, int i11, int i12) {
        if (textView == null || !z10) {
            return;
        }
        if (i10 == i12 || i10 == i11) {
            ObjectAnimator objectAnimatorZPJpxWz = zPJpxWz(textView, i12 == i10);
            if (i10 == i12 && i11 != 0) {
                objectAnimatorZPJpxWz.setStartDelay(this.eLbhX59K);
            }
            list.add(objectAnimatorZPJpxWz);
            if (i12 != i10 || i11 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorQLLw0g = qLLw0g(textView);
            objectAnimatorQLLw0g.setStartDelay(this.eLbhX59K);
            list.add(objectAnimatorQLLw0g);
        }
    }

    public final void rrOpSI(int i10, int i11, boolean z10) {
        JmXmcSi jmXmcSi;
        if (i10 == i11) {
            return;
        }
        if (z10) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.q1ORKN = animatorSet;
            ArrayList arrayList = new ArrayList();
            jmXmcSi = this;
            jmXmcSi.rjljd6i(arrayList, this.c1pvtY, this.eImdmIyv, 2, i10, i11);
            jmXmcSi.rjljd6i(arrayList, jmXmcSi.rJCQt16, jmXmcSi.jAM6dcNA, 1, i10, i11);
            dkax3h0.AAnYcst.eszJ2B0a(animatorSet, arrayList);
            animatorSet.addListener(jmXmcSi.new MY3jR(i11, uTIfLNK0(i10), i10, uTIfLNK0(i11)));
            animatorSet.start();
        } else {
            jmXmcSi = this;
            jdF33N(i10, i11);
        }
        jmXmcSi.oZ7qYn.rCZ0V();
        jmXmcSi.oZ7qYn.k1RnCK1W(z10);
        jmXmcSi.oZ7qYn.pv6OM();
    }

    public CharSequence rtsRj() {
        return this.sMxPLer;
    }

    public void sMxPLer() {
        this.mTWLV = null;
        oZ7qYn();
        if (this.uYRSwDm == 1) {
            if (!this.c1pvtY || TextUtils.isEmpty(this.sMxPLer)) {
                this.yxejkub = 0;
            } else {
                this.yxejkub = 2;
            }
        }
        rrOpSI(this.uYRSwDm, this.yxejkub, fIz14cTt(this.jAM6dcNA, ""));
    }

    public void sVizei(CharSequence charSequence) {
        oZ7qYn();
        this.mTWLV = charSequence;
        this.jAM6dcNA.setText(charSequence);
        int i10 = this.uYRSwDm;
        if (i10 != 1) {
            this.yxejkub = 1;
        }
        rrOpSI(i10, this.yxejkub, fIz14cTt(this.jAM6dcNA, charSequence));
    }

    public final void sgXstV(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    public final TextView uTIfLNK0(int i10) {
        if (i10 == 1) {
            return this.jAM6dcNA;
        }
        if (i10 != 2) {
            return null;
        }
        return this.eImdmIyv;
    }

    public int uYRSwDm() {
        return this.oyaOvpOs;
    }

    public void wtGiK9b(TextView textView, int i10) {
        FrameLayout frameLayout;
        if (this.rjljd6i == null) {
            return;
        }
        if (!mK94T(i10) || (frameLayout = this.qLLw0g) == null) {
            this.rjljd6i.removeView(textView);
        } else {
            frameLayout.removeView(textView);
        }
        int i11 = this.zPJpxWz - 1;
        this.zPJpxWz = i11;
        aNB31q(this.rjljd6i, i11);
    }

    public void ydGaB1bU(Typeface typeface) {
        if (typeface != this.nyeBEo) {
            this.nyeBEo = typeface;
            sgXstV(this.jAM6dcNA, typeface);
            sgXstV(this.eImdmIyv, typeface);
        }
    }

    public CharSequence yxejkub() {
        return this.rtsRj;
    }

    public void z3luKc(boolean z10) {
        if (this.rJCQt16 == z10) {
            return;
        }
        oZ7qYn();
        if (z10) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(this.dUI84);
            this.jAM6dcNA = appCompatTextView;
            appCompatTextView.setId(g13xi.W7Cnq5.textinput_error);
            this.jAM6dcNA.setTextAlignment(5);
            Typeface typeface = this.nyeBEo;
            if (typeface != null) {
                this.jAM6dcNA.setTypeface(typeface);
            }
            egsKh(this.n84TFkA9);
            ceTXybVl(this.bsO5Vo);
            fk0tr(this.rtsRj);
            gA0EO(this.oyaOvpOs);
            this.jAM6dcNA.setVisibility(4);
            ivfTYNl(this.jAM6dcNA, 0);
        } else {
            sMxPLer();
            wtGiK9b(this.jAM6dcNA, 0);
            this.jAM6dcNA = null;
            this.oZ7qYn.rCZ0V();
            this.oZ7qYn.pv6OM();
        }
        this.rJCQt16 = z10;
    }

    public final ObjectAnimator zPJpxWz(TextView textView, boolean z10) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z10 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(z10 ? this.aXYSYCVY : this.eLbhX59K);
        objectAnimatorOfFloat.setInterpolator(z10 ? this.ivfTYNl : this.osx7Pl0E);
        return objectAnimatorOfFloat;
    }
}
