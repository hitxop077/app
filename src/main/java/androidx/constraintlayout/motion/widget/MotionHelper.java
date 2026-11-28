package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.XbU7b;
import java.util.HashMap;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MotionHelper extends ConstraintHelper implements MotionLayout.Lx1jI {
    public View[] bBHqyf;
    public float ca3iT;
    public boolean i2VlO;
    public boolean zigsCJW;

    public MotionHelper(Context context) {
        super(context);
        this.i2VlO = false;
        this.zigsCJW = false;
    }

    public boolean c1pvtY() {
        return this.zigsCJW;
    }

    public boolean eImdmIyv() {
        return this.i2VlO;
    }

    public float getProgress() {
        return this.ca3iT;
    }

    public boolean sMxPLer() {
        return false;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void uYRSwDm(AttributeSet attributeSet) {
        super.uYRSwDm(attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.MotionHelper);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.MotionHelper_onShow) {
                    this.i2VlO = typedArrayObtainStyledAttributes.getBoolean(index, this.i2VlO);
                } else if (index == XbU7b.MotionHelper_onHide) {
                    this.zigsCJW = typedArrayObtainStyledAttributes.getBoolean(index, this.zigsCJW);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void setProgress(float f10) {
        this.ca3iT = f10;
        int i10 = 0;
        if (this.vo5p9AUA > 0) {
            this.bBHqyf = uTIfLNK0((ConstraintLayout) getParent());
            while (i10 < this.vo5p9AUA) {
                setProgress(this.bBHqyf[i10], f10);
                i10++;
            }
            return;
        }
        ViewGroup viewGroup = (ViewGroup) getParent();
        int childCount = viewGroup.getChildCount();
        while (i10 < childCount) {
            View childAt = viewGroup.getChildAt(i10);
            if (!(childAt instanceof MotionHelper)) {
                setProgress(childAt, f10);
            }
            i10++;
        }
    }

    public MotionHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i2VlO = false;
        this.zigsCJW = false;
        uYRSwDm(attributeSet);
    }

    public MotionHelper(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.i2VlO = false;
        this.zigsCJW = false;
        uYRSwDm(attributeSet);
    }

    public void eTQUrp(Canvas canvas) {
    }

    public void mK94T(MotionLayout motionLayout) {
    }

    public void nyeBEo(Canvas canvas) {
    }

    public void aXYSYCVY(MotionLayout motionLayout, int i10) {
    }

    public void setProgress(View view, float f10) {
    }

    public void wtGiK9b(MotionLayout motionLayout, HashMap map) {
    }

    @Override // androidx.constraintlayout.motion.widget.MotionLayout.Lx1jI
    public void eLbhX59K(MotionLayout motionLayout, int i10, int i11) {
    }

    public void eszJ2B0a(MotionLayout motionLayout, int i10, int i11, float f10) {
    }
}
