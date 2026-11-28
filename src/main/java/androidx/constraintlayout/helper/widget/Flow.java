package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.RFQ3AA8;
import androidx.constraintlayout.widget.VirtualLayout;
import androidx.constraintlayout.widget.XbU7b;
import nxhfvpq.JQAVH;
import nxhfvpq.N1vNRFSd;
import nxhfvpq.VVpVRy;
import nxhfvpq.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Flow extends VirtualLayout {
    public W7Cnq5 ca3iT;

    public Flow(Context context) {
        super(context);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void mTWLV(N1vNRFSd n1vNRFSd, boolean z10) {
        this.ca3iT.iH2Sq1o7(z10);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper, android.view.View
    public void onMeasure(int i10, int i11) {
        sMxPLer(this.ca3iT, i10, i11);
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout
    public void sMxPLer(VVpVRy vVpVRy, int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        if (vVpVRy == null) {
            setMeasuredDimension(0, 0);
        } else {
            vVpVRy.n40GqHTQ(mode, size, mode2, size2);
            setMeasuredDimension(vVpVRy.hdY4U1I(), vVpVRy.vBYu1());
        }
    }

    public void setFirstHorizontalBias(float f10) {
        this.ca3iT.ahxwvx7(f10);
        requestLayout();
    }

    public void setFirstHorizontalStyle(int i10) {
        this.ca3iT.mnnFu(i10);
        requestLayout();
    }

    public void setFirstVerticalBias(float f10) {
        this.ca3iT.mbqfW(f10);
        requestLayout();
    }

    public void setFirstVerticalStyle(int i10) {
        this.ca3iT.aJzbOa5L(i10);
        requestLayout();
    }

    public void setHorizontalAlign(int i10) {
        this.ca3iT.ygu2r(i10);
        requestLayout();
    }

    public void setHorizontalBias(float f10) {
        this.ca3iT.mpAwBV(f10);
        requestLayout();
    }

    public void setHorizontalGap(int i10) {
        this.ca3iT.ytuWpJ(i10);
        requestLayout();
    }

    public void setHorizontalStyle(int i10) {
        this.ca3iT.mtvoSHYx(i10);
        requestLayout();
    }

    public void setLastHorizontalBias(float f10) {
        this.ca3iT.xtQACAHT(f10);
        requestLayout();
    }

    public void setLastHorizontalStyle(int i10) {
        this.ca3iT.j7Fl83(i10);
        requestLayout();
    }

    public void setLastVerticalBias(float f10) {
        this.ca3iT.ywA25jds(f10);
        requestLayout();
    }

    public void setLastVerticalStyle(int i10) {
        this.ca3iT.rFPiQv6(i10);
        requestLayout();
    }

    public void setMaxElementsWrap(int i10) {
        this.ca3iT.lfkSI(i10);
        requestLayout();
    }

    public void setOrientation(int i10) {
        this.ca3iT.nuVNgEgU(i10);
        requestLayout();
    }

    public void setPadding(int i10) {
        this.ca3iT.p5ixf7A(i10);
        requestLayout();
    }

    public void setPaddingBottom(int i10) {
        this.ca3iT.pYrsb(i10);
        requestLayout();
    }

    public void setPaddingLeft(int i10) {
        this.ca3iT.bbHLTg0(i10);
        requestLayout();
    }

    public void setPaddingRight(int i10) {
        this.ca3iT.znIff(i10);
        requestLayout();
    }

    public void setPaddingTop(int i10) {
        this.ca3iT.kHUok5hr(i10);
        requestLayout();
    }

    public void setVerticalAlign(int i10) {
        this.ca3iT.xh7Miikf(i10);
        requestLayout();
    }

    public void setVerticalBias(float f10) {
        this.ca3iT.jG8vLKI(f10);
        requestLayout();
    }

    public void setVerticalGap(int i10) {
        this.ca3iT.yFlnvGrD(i10);
        requestLayout();
    }

    public void setVerticalStyle(int i10) {
        this.ca3iT.roOlr(i10);
        requestLayout();
    }

    public void setWrapMode(int i10) {
        this.ca3iT.e6rmnLZn(i10);
        requestLayout();
    }

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void uYRSwDm(AttributeSet attributeSet) {
        super.uYRSwDm(attributeSet);
        this.ca3iT = new W7Cnq5();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.ConstraintLayout_Layout_android_orientation) {
                    this.ca3iT.nuVNgEgU(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_android_padding) {
                    this.ca3iT.p5ixf7A(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_android_paddingStart) {
                    this.ca3iT.mO2eijT(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_android_paddingEnd) {
                    this.ca3iT.t6NhO2(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_android_paddingLeft) {
                    this.ca3iT.bbHLTg0(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_android_paddingTop) {
                    this.ca3iT.kHUok5hr(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_android_paddingRight) {
                    this.ca3iT.znIff(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_android_paddingBottom) {
                    this.ca3iT.pYrsb(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_wrapMode) {
                    this.ca3iT.e6rmnLZn(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_horizontalStyle) {
                    this.ca3iT.mtvoSHYx(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_verticalStyle) {
                    this.ca3iT.roOlr(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_firstHorizontalStyle) {
                    this.ca3iT.mnnFu(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_lastHorizontalStyle) {
                    this.ca3iT.j7Fl83(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_firstVerticalStyle) {
                    this.ca3iT.aJzbOa5L(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_lastVerticalStyle) {
                    this.ca3iT.rFPiQv6(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_horizontalBias) {
                    this.ca3iT.mpAwBV(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_firstHorizontalBias) {
                    this.ca3iT.ahxwvx7(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_lastHorizontalBias) {
                    this.ca3iT.xtQACAHT(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_firstVerticalBias) {
                    this.ca3iT.mbqfW(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_lastVerticalBias) {
                    this.ca3iT.ywA25jds(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_verticalBias) {
                    this.ca3iT.jG8vLKI(typedArrayObtainStyledAttributes.getFloat(index, 0.5f));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_horizontalAlign) {
                    this.ca3iT.ygu2r(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_verticalAlign) {
                    this.ca3iT.xh7Miikf(typedArrayObtainStyledAttributes.getInt(index, 2));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_horizontalGap) {
                    this.ca3iT.ytuWpJ(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_verticalGap) {
                    this.ca3iT.yFlnvGrD(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_flow_maxElementsWrap) {
                    this.ca3iT.lfkSI(typedArrayObtainStyledAttributes.getInt(index, -1));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
        this.zYD7SXW6 = this.ca3iT;
        bsO5Vo();
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void yxejkub(RFQ3AA8.MY3jR mY3jR, JQAVH jqavh, ConstraintLayout.LayoutParams layoutParams, SparseArray sparseArray) {
        super.yxejkub(mY3jR, jqavh, layoutParams, sparseArray);
        if (jqavh instanceof W7Cnq5) {
            W7Cnq5 w7Cnq5 = (W7Cnq5) jqavh;
            int i10 = layoutParams.wZvYQ;
            if (i10 != -1) {
                w7Cnq5.nuVNgEgU(i10);
            }
        }
    }

    public Flow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public Flow(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }
}
