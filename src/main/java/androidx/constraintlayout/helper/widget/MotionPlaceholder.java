package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import androidx.constraintlayout.widget.VirtualLayout;
import nxhfvpq.Bv3FS;
import nxhfvpq.HicDZW;
import nxhfvpq.VVpVRy;
import nxhfvpq.XbU7b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class MotionPlaceholder extends VirtualLayout {
    public Bv3FS ca3iT;

    public MotionPlaceholder(Context context) {
        super(context);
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

    @Override // androidx.constraintlayout.widget.VirtualLayout, androidx.constraintlayout.widget.ConstraintHelper
    public void uYRSwDm(AttributeSet attributeSet) {
        super.uYRSwDm(attributeSet);
        this.zYD7SXW6 = new Bv3FS();
        bsO5Vo();
    }

    public MotionPlaceholder(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MotionPlaceholder(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
    }

    @Override // androidx.constraintlayout.widget.ConstraintHelper
    public void n84TFkA9(XbU7b xbU7b, HicDZW hicDZW, SparseArray sparseArray) {
    }
}
