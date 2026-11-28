package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.XbU7b;
import nxhfvpq.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Layer extends ConstraintHelper {
    public View[] aunfN;
    public ConstraintLayout bBHqyf;
    public float c7YX1WU9;
    public float cOkM2;
    public float ca3iT;
    public boolean gzG2nSGx;
    public float i2VlO;
    public boolean jac3rpKK;
    public float kEFka3;
    public float lw3QOa;
    public float lxTJQA;
    public float nhkrxQ;
    public float qLTwSRg;
    public float sRtu3PUY;
    public boolean unpHX;
    public float xnFvJEz;
    public float ytgMq;
    public float zigsCJW;

    public Layer(Context context) {
        super(context);
        this.i2VlO = Float.NaN;
        this.zigsCJW = Float.NaN;
        this.ca3iT = Float.NaN;
        this.xnFvJEz = 1.0f;
        this.cOkM2 = 1.0f;
        this.sRtu3PUY = Float.NaN;
        this.ytgMq = Float.NaN;
        this.lw3QOa = Float.NaN;
        this.qLTwSRg = Float.NaN;
        this.kEFka3 = Float.NaN;
        this.nhkrxQ = Float.NaN;
        this.gzG2nSGx = true;
        this.aunfN = null;
        this.lxTJQA = 0.0f;
        this.c7YX1WU9 = 0.0f;
    }

    public final void c1pvtY() {
        int i10;
        if (this.bBHqyf == null || (i10 = this.vo5p9AUA) == 0) {
            return;
        }
        View[] viewArr = this.aunfN;
        if (viewArr == null || viewArr.length != i10) {
            this.aunfN = new View[i10];
        }
        for (int i11 = 0; i11 < this.vo5p9AUA; i11++) {
            this.aunfN[i11] = this.bBHqyf.getViewById(this.njNibPNp[i11]);
        }
    }

    public final void eImdmIyv() {
        if (this.bBHqyf == null) {
            return;
        }
        if (this.aunfN == null) {
            c1pvtY();
        }
        sMxPLer();
        double radians = Float.isNaN(this.ca3iT) ? 0.0d : Math.toRadians(this.ca3iT);
        float fSin = (float) Math.sin(radians);
        float fCos = (float) Math.cos(radians);
        float f10 = this.xnFvJEz;
        float f11 = f10 * fCos;
        float f12 = this.cOkM2;
        float f13 = (-f12) * fSin;
        float f14 = f10 * fSin;
        float f15 = f12 * fCos;
        for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
            View view = this.aunfN[i10];
            int left = (view.getLeft() + view.getRight()) / 2;
            int top = (view.getTop() + view.getBottom()) / 2;
            float f16 = left - this.sRtu3PUY;
            float f17 = top - this.ytgMq;
            float f18 = (((f11 * f16) + (f13 * f17)) - f16) + this.lxTJQA;
            float f19 = (((f16 * f14) + (f15 * f17)) - f17) + this.c7YX1WU9;
            view.setTranslationX(f18);
            view.setTranslationY(f19);
            view.setScaleY(this.cOkM2);
            view.setScaleX(this.xnFvJEz);
            if (!Float.isNaN(this.ca3iT)) {
                view.setRotation(this.ca3iT);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.bBHqyf = (ConstraintLayout) getParent();
        if (this.unpHX || this.jac3rpKK) {
            int visibility = getVisibility();
            float elevation = getElevation();
            for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
                View viewById = this.bBHqyf.getViewById(this.njNibPNp[i10]);
                if (viewById != null) {
                    if (this.unpHX) {
                        viewById.setVisibility(visibility);
                    }
                    if (this.jac3rpKK && elevation > 0.0f) {
                        viewById.setTranslationZ(viewById.getTranslationZ() + elevation);
                    }
                }
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void rJCQt16(ConstraintLayout constraintLayout) {
        c1pvtY();
        this.sRtu3PUY = Float.NaN;
        this.ytgMq = Float.NaN;
        N1vNRFSd n1vNRFSdAXYSYCVY = ((ConstraintLayout.LayoutParams) getLayoutParams()).aXYSYCVY();
        n1vNRFSdAXYSYCVY.tF6en9aP(0);
        n1vNRFSdAXYSYCVY.tV9jQB5(0);
        sMxPLer();
        layout(((int) this.kEFka3) - getPaddingLeft(), ((int) this.nhkrxQ) - getPaddingTop(), ((int) this.lw3QOa) + getPaddingRight(), ((int) this.qLTwSRg) + getPaddingBottom());
        eImdmIyv();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void rjljd6i(ConstraintLayout constraintLayout) {
        oZ7qYn(constraintLayout);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void rtsRj(ConstraintLayout constraintLayout) {
        this.bBHqyf = constraintLayout;
        float rotation = getRotation();
        if (rotation != 0.0f) {
            this.ca3iT = rotation;
        } else {
            if (Float.isNaN(this.ca3iT)) {
                return;
            }
            this.ca3iT = rotation;
        }
    }

    public void sMxPLer() {
        if (this.bBHqyf == null) {
            return;
        }
        if (this.gzG2nSGx || Float.isNaN(this.sRtu3PUY) || Float.isNaN(this.ytgMq)) {
            if (!Float.isNaN(this.i2VlO) && !Float.isNaN(this.zigsCJW)) {
                this.ytgMq = this.zigsCJW;
                this.sRtu3PUY = this.i2VlO;
                return;
            }
            View[] viewArrUTIfLNK0 = uTIfLNK0(this.bBHqyf);
            int left = viewArrUTIfLNK0[0].getLeft();
            int top = viewArrUTIfLNK0[0].getTop();
            int right = viewArrUTIfLNK0[0].getRight();
            int bottom = viewArrUTIfLNK0[0].getBottom();
            for (int i10 = 0; i10 < this.vo5p9AUA; i10++) {
                View view = viewArrUTIfLNK0[i10];
                left = Math.min(left, view.getLeft());
                top = Math.min(top, view.getTop());
                right = Math.max(right, view.getRight());
                bottom = Math.max(bottom, view.getBottom());
            }
            this.lw3QOa = right;
            this.qLTwSRg = bottom;
            this.kEFka3 = left;
            this.nhkrxQ = top;
            if (Float.isNaN(this.i2VlO)) {
                this.sRtu3PUY = (left + right) / 2;
            } else {
                this.sRtu3PUY = this.i2VlO;
            }
            if (Float.isNaN(this.zigsCJW)) {
                this.ytgMq = (top + bottom) / 2;
            } else {
                this.ytgMq = this.zigsCJW;
            }
        }
    }

    @Override // android.view.View
    public void setElevation(float f10) {
        super.setElevation(f10);
        dUI84();
    }

    @Override // android.view.View
    public void setPivotX(float f10) {
        this.i2VlO = f10;
        eImdmIyv();
    }

    @Override // android.view.View
    public void setPivotY(float f10) {
        this.zigsCJW = f10;
        eImdmIyv();
    }

    @Override // android.view.View
    public void setRotation(float f10) {
        this.ca3iT = f10;
        eImdmIyv();
    }

    @Override // android.view.View
    public void setScaleX(float f10) {
        this.xnFvJEz = f10;
        eImdmIyv();
    }

    @Override // android.view.View
    public void setScaleY(float f10) {
        this.cOkM2 = f10;
        eImdmIyv();
    }

    @Override // android.view.View
    public void setTranslationX(float f10) {
        this.lxTJQA = f10;
        eImdmIyv();
    }

    @Override // android.view.View
    public void setTranslationY(float f10) {
        this.c7YX1WU9 = f10;
        eImdmIyv();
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
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.ConstraintLayout_Layout_android_visibility) {
                    this.unpHX = true;
                } else if (index == XbU7b.ConstraintLayout_Layout_android_elevation) {
                    this.jac3rpKK = true;
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public Layer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.i2VlO = Float.NaN;
        this.zigsCJW = Float.NaN;
        this.ca3iT = Float.NaN;
        this.xnFvJEz = 1.0f;
        this.cOkM2 = 1.0f;
        this.sRtu3PUY = Float.NaN;
        this.ytgMq = Float.NaN;
        this.lw3QOa = Float.NaN;
        this.qLTwSRg = Float.NaN;
        this.kEFka3 = Float.NaN;
        this.nhkrxQ = Float.NaN;
        this.gzG2nSGx = true;
        this.aunfN = null;
        this.lxTJQA = 0.0f;
        this.c7YX1WU9 = 0.0f;
    }

    public Layer(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.i2VlO = Float.NaN;
        this.zigsCJW = Float.NaN;
        this.ca3iT = Float.NaN;
        this.xnFvJEz = 1.0f;
        this.cOkM2 = 1.0f;
        this.sRtu3PUY = Float.NaN;
        this.ytgMq = Float.NaN;
        this.lw3QOa = Float.NaN;
        this.qLTwSRg = Float.NaN;
        this.kEFka3 = Float.NaN;
        this.nhkrxQ = Float.NaN;
        this.gzG2nSGx = true;
        this.aunfN = null;
        this.lxTJQA = 0.0f;
        this.c7YX1WU9 = 0.0f;
    }
}
