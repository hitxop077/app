package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import k09j3zn.AliKj1I;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class ChangeScroll extends Transition {
    public static final String[] dUMDR3 = {"android:changeScroll:x", "android:changeScroll:y"};

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private void bJd1xA(AliKj1I aliKj1I) {
        aliKj1I.eszJ2B0a.put("android:changeScroll:x", Integer.valueOf(aliKj1I.aXYSYCVY.getScrollX()));
        aliKj1I.eszJ2B0a.put("android:changeScroll:y", Integer.valueOf(aliKj1I.aXYSYCVY.getScrollY()));
    }

    @Override // androidx.transition.Transition
    public String[] akPTh9t() {
        return dUMDR3;
    }

    @Override // androidx.transition.Transition
    public boolean dhljW() {
        return true;
    }

    @Override // androidx.transition.Transition
    public void mTWLV(AliKj1I aliKj1I) {
        bJd1xA(aliKj1I);
    }

    @Override // androidx.transition.Transition
    public void rtsRj(AliKj1I aliKj1I) {
        bJd1xA(aliKj1I);
    }

    @Override // androidx.transition.Transition
    public Animator sMxPLer(ViewGroup viewGroup, AliKj1I aliKj1I, AliKj1I aliKj1I2) {
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2 = null;
        if (aliKj1I == null || aliKj1I2 == null) {
            return null;
        }
        View view = aliKj1I2.aXYSYCVY;
        int iIntValue = ((Integer) aliKj1I.eszJ2B0a.get("android:changeScroll:x")).intValue();
        int iIntValue2 = ((Integer) aliKj1I2.eszJ2B0a.get("android:changeScroll:x")).intValue();
        int iIntValue3 = ((Integer) aliKj1I.eszJ2B0a.get("android:changeScroll:y")).intValue();
        int iIntValue4 = ((Integer) aliKj1I2.eszJ2B0a.get("android:changeScroll:y")).intValue();
        if (iIntValue != iIntValue2) {
            view.setScrollX(iIntValue);
            objectAnimatorOfInt = ObjectAnimator.ofInt(view, "scrollX", iIntValue, iIntValue2);
        } else {
            objectAnimatorOfInt = null;
        }
        if (iIntValue3 != iIntValue4) {
            view.setScrollY(iIntValue3);
            objectAnimatorOfInt2 = ObjectAnimator.ofInt(view, "scrollY", iIntValue3, iIntValue4);
        }
        return LNd998w.eLbhX59K(objectAnimatorOfInt, objectAnimatorOfInt2);
    }
}
