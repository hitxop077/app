package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import k09j3zn.AliKj1I;
import k09j3zn.EY5bX;
import k09j3zn.SFMiYa;
import k09j3zn.U080F;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ChangeClipBounds extends Transition {
    public static final String[] dUMDR3 = {"android:clipBounds:clip"};
    public static final Rect utI2b6 = new Rect();

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR extends AnimatorListenerAdapter implements Transition.HicDZW {
        public final Rect aXYSYCVY;
        public final View eLbhX59K;
        public final Rect eszJ2B0a;

        public MY3jR(View view, Rect rect, Rect rect2) {
            this.eLbhX59K = view;
            this.eszJ2B0a = rect;
            this.aXYSYCVY = rect2;
        }

        @Override // androidx.transition.Transition.HicDZW
        public void aXYSYCVY(Transition transition) {
            View view = this.eLbhX59K;
            int i10 = SFMiYa.transition_clip;
            this.eLbhX59K.setClipBounds((Rect) view.getTag(i10));
            this.eLbhX59K.setTag(i10, null);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        @Override // androidx.transition.Transition.HicDZW
        public void osx7Pl0E(Transition transition) {
            Rect clipBounds = this.eLbhX59K.getClipBounds();
            if (clipBounds == null) {
                clipBounds = ChangeClipBounds.utI2b6;
            }
            this.eLbhX59K.setTag(SFMiYa.transition_clip, clipBounds);
            this.eLbhX59K.setClipBounds(this.aXYSYCVY);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator, boolean z10) {
            if (z10) {
                this.eLbhX59K.setClipBounds(this.eszJ2B0a);
            } else {
                this.eLbhX59K.setClipBounds(this.aXYSYCVY);
            }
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
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.transition.Transition
    public String[] akPTh9t() {
        return dUMDR3;
    }

    public final void bJd1xA(AliKj1I aliKj1I, boolean z10) {
        View view = aliKj1I.aXYSYCVY;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect clipBounds = z10 ? (Rect) view.getTag(SFMiYa.transition_clip) : null;
        if (clipBounds == null) {
            clipBounds = view.getClipBounds();
        }
        Rect rect = clipBounds != utI2b6 ? clipBounds : null;
        aliKj1I.eszJ2B0a.put("android:clipBounds:clip", rect);
        if (rect == null) {
            aliKj1I.eszJ2B0a.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // androidx.transition.Transition
    public boolean dhljW() {
        return true;
    }

    @Override // androidx.transition.Transition
    public void mTWLV(AliKj1I aliKj1I) {
        bJd1xA(aliKj1I, false);
    }

    @Override // androidx.transition.Transition
    public void rtsRj(AliKj1I aliKj1I) {
        bJd1xA(aliKj1I, true);
    }

    @Override // androidx.transition.Transition
    public Animator sMxPLer(ViewGroup viewGroup, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        if (aliKj1I == null || aliKj1I2 == null || !aliKj1I.eszJ2B0a.containsKey("android:clipBounds:clip") || !aliKj1I2.eszJ2B0a.containsKey("android:clipBounds:clip")) {
            return null;
        }
        Rect rect = (Rect) aliKj1I.eszJ2B0a.get("android:clipBounds:clip");
        Rect rect2 = (Rect) aliKj1I2.eszJ2B0a.get("android:clipBounds:clip");
        if (rect == null && rect2 == null) {
            return null;
        }
        Rect rect3 = rect == null ? (Rect) aliKj1I.eszJ2B0a.get("android:clipBounds:bounds") : rect;
        Rect rect4 = rect2 == null ? (Rect) aliKj1I2.eszJ2B0a.get("android:clipBounds:bounds") : rect2;
        if (rect3.equals(rect4)) {
            return null;
        }
        aliKj1I2.aXYSYCVY.setClipBounds(rect);
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(aliKj1I2.aXYSYCVY, (Property<View, V>) EY5bX.eLbhX59K, new U080F(new Rect()), rect3, rect4);
        MY3jR mY3jR = new MY3jR(aliKj1I2.aXYSYCVY, rect, rect2);
        objectAnimatorOfObject.addListener(mY3jR);
        eLbhX59K(mY3jR);
        return objectAnimatorOfObject;
    }
}
