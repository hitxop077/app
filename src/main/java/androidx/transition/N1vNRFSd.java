package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import k09j3zn.AliKj1I;
import k09j3zn.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public abstract class N1vNRFSd {
    public static Animator eszJ2B0a(View view, AliKj1I aliKj1I, int i10, int i11, float f10, float f11, float f12, float f13, TimeInterpolator timeInterpolator, Transition transition) {
        float f14;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        int[] iArr = (int[]) aliKj1I.aXYSYCVY.getTag(SFMiYa.transition_position);
        if (iArr != null) {
            f10 = (iArr[0] - i10) + translationX;
            f14 = (iArr[1] - i11) + translationY;
        } else {
            f14 = f11;
        }
        view.setTranslationX(f10);
        view.setTranslationY(f14);
        if (f10 == f12 && f14 == f13) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f10, f12), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f14, f13));
        MY3jR mY3jR = new MY3jR(view, aliKj1I.aXYSYCVY, translationX, translationY);
        transition.eLbhX59K(mY3jR);
        objectAnimatorOfPropertyValuesHolder.addListener(mY3jR);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends AnimatorListenerAdapter implements Transition.HicDZW {
        public final View aXYSYCVY;
        public final float dUI84;
        public int[] eLbhX59K;
        public final View eszJ2B0a;
        public float ivfTYNl;
        public boolean oZ7qYn;
        public final float osx7Pl0E;
        public float zDWsfFRp;

        public MY3jR(View view, View view2, float f10, float f11) {
            this.aXYSYCVY = view;
            this.eszJ2B0a = view2;
            this.osx7Pl0E = f10;
            this.dUI84 = f11;
            int i10 = SFMiYa.transition_position;
            int[] iArr = (int[]) view2.getTag(i10);
            this.eLbhX59K = iArr;
            if (iArr != null) {
                view2.setTag(i10, null);
            }
        }

        @Override // androidx.transition.Transition.HicDZW
        public void aXYSYCVY(Transition transition) {
            this.aXYSYCVY.setTranslationX(this.zDWsfFRp);
            this.aXYSYCVY.setTranslationY(this.ivfTYNl);
        }

        public final void eszJ2B0a() {
            if (this.eLbhX59K == null) {
                this.eLbhX59K = new int[2];
            }
            this.aXYSYCVY.getLocationOnScreen(this.eLbhX59K);
            this.eszJ2B0a.setTag(SFMiYa.transition_position, this.eLbhX59K);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void oZ7qYn(Transition transition, boolean z10) {
            if (this.oZ7qYn) {
                return;
            }
            this.eszJ2B0a.setTag(SFMiYa.transition_position, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.oZ7qYn = true;
            this.aXYSYCVY.setTranslationX(this.osx7Pl0E);
            this.aXYSYCVY.setTranslationY(this.dUI84);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                return;
            }
            this.aXYSYCVY.setTranslationX(this.osx7Pl0E);
            this.aXYSYCVY.setTranslationY(this.dUI84);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void osx7Pl0E(Transition transition) {
            eszJ2B0a();
            this.zDWsfFRp = this.aXYSYCVY.getTranslationX();
            this.ivfTYNl = this.aXYSYCVY.getTranslationY();
            this.aXYSYCVY.setTranslationX(this.osx7Pl0E);
            this.aXYSYCVY.setTranslationY(this.dUI84);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void q1ORKN(Transition transition) {
            this.oZ7qYn = true;
            this.aXYSYCVY.setTranslationX(this.osx7Pl0E);
            this.aXYSYCVY.setTranslationY(this.dUI84);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void rjljd6i(Transition transition) {
            oZ7qYn(transition, false);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void ivfTYNl(Transition transition) {
        }
    }
}
