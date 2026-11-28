package com.google.android.material.internal;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.transition.Transition;
import java.util.Map;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LksRT6 extends Transition {

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ TextView eszJ2B0a;

        public MY3jR(TextView textView) {
            this.eszJ2B0a = textView;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            this.eszJ2B0a.setScaleX(fFloatValue);
            this.eszJ2B0a.setScaleY(fFloatValue);
        }
    }

    private void bJd1xA(k09j3zn.AliKj1I aliKj1I) {
        View view = aliKj1I.aXYSYCVY;
        if (view instanceof TextView) {
            aliKj1I.eszJ2B0a.put("android:textscale:scale", Float.valueOf(((TextView) view).getScaleX()));
        }
    }

    @Override // androidx.transition.Transition
    public void mTWLV(k09j3zn.AliKj1I aliKj1I) {
        bJd1xA(aliKj1I);
    }

    @Override // androidx.transition.Transition
    public void rtsRj(k09j3zn.AliKj1I aliKj1I) {
        bJd1xA(aliKj1I);
    }

    @Override // androidx.transition.Transition
    public Animator sMxPLer(ViewGroup viewGroup, k09j3zn.AliKj1I aliKj1I, k09j3zn.AliKj1I aliKj1I2) {
        if (aliKj1I == null || aliKj1I2 == null || !(aliKj1I.aXYSYCVY instanceof TextView)) {
            return null;
        }
        View view = aliKj1I2.aXYSYCVY;
        if (!(view instanceof TextView)) {
            return null;
        }
        TextView textView = (TextView) view;
        Map map = aliKj1I.eszJ2B0a;
        Map map2 = aliKj1I2.eszJ2B0a;
        float fFloatValue = map.get("android:textscale:scale") != null ? ((Float) map.get("android:textscale:scale")).floatValue() : 1.0f;
        float fFloatValue2 = map2.get("android:textscale:scale") != null ? ((Float) map2.get("android:textscale:scale")).floatValue() : 1.0f;
        if (fFloatValue == fFloatValue2) {
            return null;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fFloatValue, fFloatValue2);
        valueAnimatorOfFloat.addUpdateListener(new MY3jR(textView));
        return valueAnimatorOfFloat;
    }
}
