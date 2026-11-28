package zsk6x03x;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.util.Property;
import android.view.View;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import java.util.ArrayList;
import q2br1ibc.HicDZW;
import q2br1ibc.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LNd998w extends com.google.android.material.floatingactionbutton.MY3jR {
    public StateListAnimator aNB31q;

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends HicDZW {
        public MY3jR(SFMiYa sFMiYa) {
            super(sFMiYa);
        }

        @Override // q2br1ibc.HicDZW, android.graphics.drawable.Drawable
        public boolean isStateful() {
            return true;
        }
    }

    public LNd998w(FloatingActionButton floatingActionButton, kpiek4.AAnYcst aAnYcst) {
        super(floatingActionButton, aAnYcst);
    }

    @Override // com.google.android.material.floatingactionbutton.MY3jR
    public void c1pvtY(ColorStateList colorStateList, PorterDuff.Mode mode, ColorStateList colorStateList2, int i10) {
        Drawable layerDrawable;
        HicDZW hicDZWQCP0O = qCP0O();
        this.aXYSYCVY = hicDZWQCP0O;
        hicDZWQCP0O.setTintList(colorStateList);
        if (mode != null) {
            this.aXYSYCVY.setTintMode(mode);
        }
        this.aXYSYCVY.sVizei(this.sMxPLer.getContext());
        if (i10 > 0) {
            this.zDWsfFRp = gbFHS2(i10, colorStateList);
            layerDrawable = new LayerDrawable(new Drawable[]{(Drawable) wodoxfe.HicDZW.dUI84(this.zDWsfFRp), (Drawable) wodoxfe.HicDZW.dUI84(this.aXYSYCVY)});
        } else {
            this.zDWsfFRp = null;
            layerDrawable = this.aXYSYCVY;
        }
        RippleDrawable rippleDrawable = new RippleDrawable(zmj5nmx.AAnYcst.zDWsfFRp(colorStateList2), layerDrawable, null);
        this.eLbhX59K = rippleDrawable;
        this.ivfTYNl = rippleDrawable;
    }

    public final Animator cn2fu(float f10, float f11) {
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.play(ObjectAnimator.ofFloat(this.sMxPLer, "elevation", f10).setDuration(0L)).with(ObjectAnimator.ofFloat(this.sMxPLer, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, f11).setDuration(100L));
        animatorSet.setInterpolator(com.google.android.material.floatingactionbutton.MY3jR.jdF33N);
        return animatorSet;
    }

    @Override // com.google.android.material.floatingactionbutton.MY3jR
    public boolean f4bPf() {
        return false;
    }

    @Override // com.google.android.material.floatingactionbutton.MY3jR
    public void fk0tr(float f10, float f11, float f12) {
        if (this.sMxPLer.getStateListAnimator() == this.aNB31q) {
            StateListAnimator stateListAnimatorSupclA = supclA(f10, f11, f12);
            this.aNB31q = stateListAnimatorSupclA;
            this.sMxPLer.setStateListAnimator(stateListAnimatorSupclA);
        }
        if (wZvYQ()) {
            baBvqf();
        }
    }

    @Override // com.google.android.material.floatingactionbutton.MY3jR
    public void gOqrBax(ColorStateList colorStateList) {
        Drawable drawable = this.eLbhX59K;
        if (drawable instanceof RippleDrawable) {
            ((RippleDrawable) drawable).setColor(zmj5nmx.AAnYcst.zDWsfFRp(colorStateList));
        } else {
            super.gOqrBax(colorStateList);
        }
    }

    public RFQ3AA8 gbFHS2(int i10, ColorStateList colorStateList) {
        Context context = this.sMxPLer.getContext();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8((SFMiYa) wodoxfe.HicDZW.dUI84(this.eszJ2B0a));
        rfq3aa8.ivfTYNl(fc6oya3h.RFQ3AA8.eLbhX59K(context, g13xi.LNd998w.design_fab_stroke_top_outer_color), fc6oya3h.RFQ3AA8.eLbhX59K(context, g13xi.LNd998w.design_fab_stroke_top_inner_color), fc6oya3h.RFQ3AA8.eLbhX59K(context, g13xi.LNd998w.design_fab_stroke_end_inner_color), fc6oya3h.RFQ3AA8.eLbhX59K(context, g13xi.LNd998w.design_fab_stroke_end_outer_color));
        rfq3aa8.zDWsfFRp(i10);
        rfq3aa8.eLbhX59K(colorStateList);
        return rfq3aa8;
    }

    @Override // com.google.android.material.floatingactionbutton.MY3jR
    public void jAM6dcNA(Rect rect) {
        if (this.c1pvtY.eLbhX59K()) {
            super.jAM6dcNA(rect);
        } else if (oqgjooY()) {
            rect.set(0, 0, 0, 0);
        } else {
            int sizeDimension = (this.qLLw0g - this.sMxPLer.getSizeDimension()) / 2;
            rect.set(sizeDimension, sizeDimension, sizeDimension, sizeDimension);
        }
    }

    public HicDZW qCP0O() {
        return new MY3jR((SFMiYa) wodoxfe.HicDZW.dUI84(this.eszJ2B0a));
    }

    public final StateListAnimator supclA(float f10, float f11, float f12) {
        StateListAnimator stateListAnimator = new StateListAnimator();
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.MY3jR.ceTXybVl, cn2fu(f10, f12));
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.MY3jR.d3penA, cn2fu(f10, f11));
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.MY3jR.f4bPf, cn2fu(f10, f11));
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.MY3jR.myMyVU, cn2fu(f10, f11));
        AnimatorSet animatorSet = new AnimatorSet();
        ArrayList arrayList = new ArrayList();
        arrayList.add(ObjectAnimator.ofFloat(this.sMxPLer, "elevation", f10).setDuration(0L));
        if (Build.VERSION.SDK_INT <= 24) {
            FloatingActionButton floatingActionButton = this.sMxPLer;
            arrayList.add(ObjectAnimator.ofFloat(floatingActionButton, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, floatingActionButton.getTranslationZ()).setDuration(100L));
        }
        arrayList.add(ObjectAnimator.ofFloat(this.sMxPLer, (Property<FloatingActionButton, Float>) View.TRANSLATION_Z, 0.0f).setDuration(100L));
        animatorSet.playSequentially((Animator[]) arrayList.toArray(new Animator[0]));
        animatorSet.setInterpolator(com.google.android.material.floatingactionbutton.MY3jR.jdF33N);
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.MY3jR.sgXstV, animatorSet);
        stateListAnimator.addState(com.google.android.material.floatingactionbutton.MY3jR.ydGaB1bU, cn2fu(0.0f, 0.0f));
        return stateListAnimator;
    }

    @Override // com.google.android.material.floatingactionbutton.MY3jR
    public float uTIfLNK0() {
        return this.sMxPLer.getElevation();
    }

    @Override // com.google.android.material.floatingactionbutton.MY3jR
    public boolean wZvYQ() {
        return this.c1pvtY.eLbhX59K() || !oqgjooY();
    }

    @Override // com.google.android.material.floatingactionbutton.MY3jR
    public void wtGiK9b() {
        baBvqf();
    }

    @Override // com.google.android.material.floatingactionbutton.MY3jR
    public void dhljW() {
    }

    @Override // com.google.android.material.floatingactionbutton.MY3jR
    public void eTQUrp() {
    }

    @Override // com.google.android.material.floatingactionbutton.MY3jR
    public void gA0EO(int[] iArr) {
    }
}
