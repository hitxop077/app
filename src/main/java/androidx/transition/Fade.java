package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import k09j3zn.AliKj1I;
import k09j3zn.EY5bX;
import k09j3zn.NUIvmoc;
import k09j3zn.SFMiYa;
import z6zhp7pd.Lx1jI;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Fade extends Visibility {

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends AnimatorListenerAdapter implements Transition.HicDZW {
        public boolean aXYSYCVY = false;
        public final View eszJ2B0a;

        public MY3jR(View view) {
            this.eszJ2B0a = view;
        }

        @Override // androidx.transition.Transition.HicDZW
        public void aXYSYCVY(Transition transition) {
            this.eszJ2B0a.setTag(SFMiYa.transition_pause_alpha, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            EY5bX.osx7Pl0E(this.eszJ2B0a, 1.0f);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (this.eszJ2B0a.hasOverlappingRendering() && this.eszJ2B0a.getLayerType() == 0) {
                this.aXYSYCVY = true;
                this.eszJ2B0a.setLayerType(2, null);
            }
        }

        @Override // androidx.transition.Transition.HicDZW
        public void osx7Pl0E(Transition transition) {
            this.eszJ2B0a.setTag(SFMiYa.transition_pause_alpha, Float.valueOf(this.eszJ2B0a.getVisibility() == 0 ? EY5bX.aXYSYCVY(this.eszJ2B0a) : 0.0f));
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (this.aXYSYCVY) {
                this.eszJ2B0a.setLayerType(0, null);
            }
            if (z10) {
                return;
            }
            EY5bX.osx7Pl0E(this.eszJ2B0a, 1.0f);
            EY5bX.eszJ2B0a(this.eszJ2B0a);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void ivfTYNl(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void q1ORKN(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
        }

        @Override // androidx.transition.Transition.HicDZW
        public void uTIfLNK0(Transition transition, boolean z10) {
        }
    }

    public Fade(int i10) {
        sxIF4R1(i10);
    }

    public static float elpzZmY(AliKj1I aliKj1I, float f10) {
        Float f11;
        return (aliKj1I == null || (f11 = (Float) aliKj1I.eszJ2B0a.get("android:fade:transitionAlpha")) == null) ? f10 : f11.floatValue();
    }

    @Override // androidx.transition.Transition
    public boolean dhljW() {
        return true;
    }

    public final Animator hFmLjv(View view, float f10, float f11) {
        if (f10 == f11) {
            return null;
        }
        EY5bX.osx7Pl0E(view, f10);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, (Property<View, Float>) EY5bX.aXYSYCVY, f11);
        MY3jR mY3jR = new MY3jR(view);
        objectAnimatorOfFloat.addListener(mY3jR);
        rrOpSI().eLbhX59K(mY3jR);
        return objectAnimatorOfFloat;
    }

    @Override // androidx.transition.Visibility
    public Animator pwNLHN6(ViewGroup viewGroup, View view, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        EY5bX.eLbhX59K(view);
        return hFmLjv(view, elpzZmY(aliKj1I, 0.0f), 1.0f);
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void rtsRj(AliKj1I aliKj1I) {
        super.rtsRj(aliKj1I);
        Float fValueOf = (Float) aliKj1I.aXYSYCVY.getTag(SFMiYa.transition_pause_alpha);
        if (fValueOf == null) {
            fValueOf = aliKj1I.aXYSYCVY.getVisibility() == 0 ? Float.valueOf(EY5bX.aXYSYCVY(aliKj1I.aXYSYCVY)) : Float.valueOf(0.0f);
        }
        aliKj1I.eszJ2B0a.put("android:fade:transitionAlpha", fValueOf);
    }

    @Override // androidx.transition.Visibility
    public Animator xAepMXB(ViewGroup viewGroup, View view, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        EY5bX.eLbhX59K(view);
        Animator animatorHFmLjv = hFmLjv(view, elpzZmY(aliKj1I, 1.0f), 0.0f);
        if (animatorHFmLjv == null) {
            EY5bX.osx7Pl0E(view, elpzZmY(aliKj1I2, 1.0f));
        }
        return animatorHFmLjv;
    }

    public Fade() {
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, NUIvmoc.osx7Pl0E);
        sxIF4R1(Lx1jI.dUI84(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, oZuW0()));
        typedArrayObtainStyledAttributes.recycle();
    }
}
