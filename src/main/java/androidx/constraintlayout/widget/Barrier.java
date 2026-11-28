package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.SparseArray;
import nxhfvpq.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class Barrier extends ConstraintHelper {
    public nxhfvpq.MY3jR ca3iT;
    public int i2VlO;
    public int zigsCJW;

    public Barrier(Context context) {
        super(context);
        super.setVisibility(8);
    }

    public boolean getAllowsGoneWidget() {
        return this.ca3iT.hykDcAq();
    }

    public int getMargin() {
        return this.ca3iT.vBYu1();
    }

    public int getType() {
        return this.i2VlO;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void mTWLV(nxhfvpq.N1vNRFSd n1vNRFSd, boolean z10) {
        sMxPLer(n1vNRFSd, this.i2VlO, z10);
    }

    public final void sMxPLer(nxhfvpq.N1vNRFSd n1vNRFSd, int i10, boolean z10) {
        this.zigsCJW = i10;
        if (z10) {
            int i11 = this.i2VlO;
            if (i11 == 5) {
                this.zigsCJW = 1;
            } else if (i11 == 6) {
                this.zigsCJW = 0;
            }
        } else {
            int i12 = this.i2VlO;
            if (i12 == 5) {
                this.zigsCJW = 0;
            } else if (i12 == 6) {
                this.zigsCJW = 1;
            }
        }
        if (n1vNRFSd instanceof nxhfvpq.MY3jR) {
            ((nxhfvpq.MY3jR) n1vNRFSd).mdZSo(this.zigsCJW);
        }
    }

    public void setAllowsGoneWidget(boolean z10) {
        this.ca3iT.wsnPLH(z10);
    }

    public void setDpMargin(int i10) {
        this.ca3iT.pRC4y((int) ((i10 * getResources().getDisplayMetrics().density) + 0.5f));
    }

    public void setMargin(int i10) {
        this.ca3iT.pRC4y(i10);
    }

    public void setType(int i10) {
        this.i2VlO = i10;
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void uYRSwDm(AttributeSet attributeSet) {
        super.uYRSwDm(attributeSet);
        this.ca3iT = new nxhfvpq.MY3jR();
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, XbU7b.ConstraintLayout_Layout);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i10 = 0; i10 < indexCount; i10++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i10);
                if (index == XbU7b.ConstraintLayout_Layout_barrierDirection) {
                    setType(typedArrayObtainStyledAttributes.getInt(index, 0));
                } else if (index == XbU7b.ConstraintLayout_Layout_barrierAllowsGoneWidgets) {
                    this.ca3iT.wsnPLH(typedArrayObtainStyledAttributes.getBoolean(index, true));
                } else if (index == XbU7b.ConstraintLayout_Layout_barrierMargin) {
                    this.ca3iT.pRC4y(typedArrayObtainStyledAttributes.getDimensionPixelSize(index, 0));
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
        if (jqavh instanceof nxhfvpq.MY3jR) {
            nxhfvpq.MY3jR mY3jR2 = (nxhfvpq.MY3jR) jqavh;
            sMxPLer(mY3jR2, mY3jR.ivfTYNl.oFBLnx7, ((nxhfvpq.XbU7b) jqavh.ydGaB1bU()).fxjjp3L());
            mY3jR2.wsnPLH(mY3jR.ivfTYNl.iQPti);
            mY3jR2.pRC4y(mY3jR.ivfTYNl.gbFHS2);
        }
    }

    public Barrier(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        super.setVisibility(8);
    }

    public Barrier(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        super.setVisibility(8);
    }
}
