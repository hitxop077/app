package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Constraints extends ViewGroup {
    public RFQ3AA8 njNibPNp;

    public Constraints(Context context) {
        super(context);
        super.setVisibility(8);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateDefaultLayoutParams() {
        return new LayoutParams(-2, -2);
    }

    public RFQ3AA8 getConstraintSet() {
        if (this.njNibPNp == null) {
            this.njNibPNp = new RFQ3AA8();
        }
        this.njNibPNp.jAM6dcNA(this);
        return this.njNibPNp;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new ConstraintLayout.LayoutParams(layoutParams);
    }

    public Constraints(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        eLbhX59K(attributeSet);
        super.setVisibility(8);
    }

    public Constraints(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        eLbhX59K(attributeSet);
        super.setVisibility(8);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LayoutParams extends ConstraintLayout.LayoutParams {
        public float aB0u11;
        public float cNOKsX;
        public float gGesuy64;
        public float jwHWK;
        public float nZaGFW;
        public float o2Yc6s8;
        public float oG3PNj;
        public float pfHToxF;
        public float pv6OM;
        public float r5PETn;
        public float rE2D9ww;
        public float sgCXktTD;
        public boolean u4hrVG5i;

        public LayoutParams(int i10, int i11) {
            super(i10, i11);
            this.cNOKsX = 1.0f;
            this.u4hrVG5i = false;
            this.aB0u11 = 0.0f;
            this.sgCXktTD = 0.0f;
            this.pv6OM = 0.0f;
            this.nZaGFW = 0.0f;
            this.rE2D9ww = 1.0f;
            this.oG3PNj = 1.0f;
            this.gGesuy64 = 0.0f;
            this.jwHWK = 0.0f;
            this.r5PETn = 0.0f;
            this.pfHToxF = 0.0f;
            this.o2Yc6s8 = 0.0f;
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.cNOKsX = 1.0f;
            this.u4hrVG5i = false;
            this.aB0u11 = 0.0f;
            this.sgCXktTD = 0.0f;
            this.pv6OM = 0.0f;
            this.nZaGFW = 0.0f;
            this.rE2D9ww = 1.0f;
            this.oG3PNj = 1.0f;
            this.gGesuy64 = 0.0f;
            this.jwHWK = 0.0f;
            this.r5PETn = 0.0f;
            this.pfHToxF = 0.0f;
            this.o2Yc6s8 = 0.0f;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, XbU7b.ConstraintSet);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.ConstraintSet_android_alpha) {
                    this.cNOKsX = typedArrayObtainStyledAttributes.getFloat(index, this.cNOKsX);
                } else if (index == XbU7b.ConstraintSet_android_elevation) {
                    this.aB0u11 = typedArrayObtainStyledAttributes.getFloat(index, this.aB0u11);
                    this.u4hrVG5i = true;
                } else if (index == XbU7b.ConstraintSet_android_rotationX) {
                    this.pv6OM = typedArrayObtainStyledAttributes.getFloat(index, this.pv6OM);
                } else if (index == XbU7b.ConstraintSet_android_rotationY) {
                    this.nZaGFW = typedArrayObtainStyledAttributes.getFloat(index, this.nZaGFW);
                } else if (index == XbU7b.ConstraintSet_android_rotation) {
                    this.sgCXktTD = typedArrayObtainStyledAttributes.getFloat(index, this.sgCXktTD);
                } else if (index == XbU7b.ConstraintSet_android_scaleX) {
                    this.rE2D9ww = typedArrayObtainStyledAttributes.getFloat(index, this.rE2D9ww);
                } else if (index == XbU7b.ConstraintSet_android_scaleY) {
                    this.oG3PNj = typedArrayObtainStyledAttributes.getFloat(index, this.oG3PNj);
                } else if (index == XbU7b.ConstraintSet_android_transformPivotX) {
                    this.gGesuy64 = typedArrayObtainStyledAttributes.getFloat(index, this.gGesuy64);
                } else if (index == XbU7b.ConstraintSet_android_transformPivotY) {
                    this.jwHWK = typedArrayObtainStyledAttributes.getFloat(index, this.jwHWK);
                } else if (index == XbU7b.ConstraintSet_android_translationX) {
                    this.r5PETn = typedArrayObtainStyledAttributes.getFloat(index, this.r5PETn);
                } else if (index == XbU7b.ConstraintSet_android_translationY) {
                    this.pfHToxF = typedArrayObtainStyledAttributes.getFloat(index, this.pfHToxF);
                } else if (index == XbU7b.ConstraintSet_android_translationZ) {
                    this.o2Yc6s8 = typedArrayObtainStyledAttributes.getFloat(index, this.o2Yc6s8);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void eLbhX59K(AttributeSet attributeSet) {
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }
}
