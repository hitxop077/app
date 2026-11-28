package androidx.constraintlayout.widget;

import android.content.Context;
import android.util.AttributeSet;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Group extends ConstraintHelper {
    public Group(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        dUI84();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void rJCQt16(ConstraintLayout constraintLayout) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) getLayoutParams();
        layoutParams.k1RnCK1W.tF6en9aP(0);
        layoutParams.k1RnCK1W.tV9jQB5(0);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void rjljd6i(ConstraintLayout constraintLayout) {
        oZ7qYn(constraintLayout);
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        dUI84();
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        dUI84();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void uYRSwDm(AttributeSet attributeSet) {
        super.uYRSwDm(attributeSet);
        this.xINpNt2d = false;
    }

    public Group(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Group(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
