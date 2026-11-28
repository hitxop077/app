package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.view.B7egvu;
import g13xi.Bv3FS;
import g13xi.RFQ3AA8;
import jtlqyx5.AAnYcst;
import jtlqyx5.HicDZW;
import jtlqyx5.JQAVH;
import jtlqyx5.Lx1jI;
import jtlqyx5.N1vNRFSd;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class LinearProgressIndicator extends BaseProgressIndicator<LinearProgressIndicatorSpec> {
    public static final int sRtu3PUY = Bv3FS.Widget_MaterialComponents_LinearProgressIndicator;

    public LinearProgressIndicator(Context context) {
        this(context, null);
    }

    private void rtsRj() {
        JQAVH jqavh = new JQAVH((LinearProgressIndicatorSpec) this.njNibPNp);
        setIndeterminateDrawable(HicDZW.n84TFkA9(getContext(), (LinearProgressIndicatorSpec) this.njNibPNp, jqavh));
        setProgressDrawable(N1vNRFSd.sMxPLer(getContext(), (LinearProgressIndicatorSpec) this.njNibPNp, jqavh));
    }

    public int getIndeterminateAnimationType() {
        return ((LinearProgressIndicatorSpec) this.njNibPNp).oZ7qYn;
    }

    public int getIndicatorDirection() {
        return ((LinearProgressIndicatorSpec) this.njNibPNp).rjljd6i;
    }

    public int getTrackStopIndicatorSize() {
        return ((LinearProgressIndicatorSpec) this.njNibPNp).qLLw0g;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public LinearProgressIndicatorSpec rjljd6i(Context context, AttributeSet attributeSet) {
        return new LinearProgressIndicatorSpec(context, attributeSet);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        AAnYcst aAnYcst = this.njNibPNp;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) aAnYcst;
        boolean z11 = true;
        if (((LinearProgressIndicatorSpec) aAnYcst).rjljd6i != 1 && ((B7egvu.mK94T(this) != 1 || ((LinearProgressIndicatorSpec) this.njNibPNp).rjljd6i != 2) && (B7egvu.mK94T(this) != 0 || ((LinearProgressIndicatorSpec) this.njNibPNp).rjljd6i != 3))) {
            z11 = false;
        }
        linearProgressIndicatorSpec.zPJpxWz = z11;
    }

    @Override // android.widget.ProgressBar, android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        int paddingLeft = i10 - (getPaddingLeft() + getPaddingRight());
        int paddingTop = i11 - (getPaddingTop() + getPaddingBottom());
        HicDZW indeterminateDrawable = getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            indeterminateDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
        N1vNRFSd progressDrawable = getProgressDrawable();
        if (progressDrawable != null) {
            progressDrawable.setBounds(0, 0, paddingLeft, paddingTop);
        }
    }

    public void setIndeterminateAnimationType(int i10) {
        if (((LinearProgressIndicatorSpec) this.njNibPNp).oZ7qYn == i10) {
            return;
        }
        if (rJCQt16() && isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
        }
        AAnYcst aAnYcst = this.njNibPNp;
        ((LinearProgressIndicatorSpec) aAnYcst).oZ7qYn = i10;
        ((LinearProgressIndicatorSpec) aAnYcst).ivfTYNl();
        if (i10 == 0) {
            getIndeterminateDrawable().eImdmIyv(new Lx1jI((LinearProgressIndicatorSpec) this.njNibPNp));
        } else {
            getIndeterminateDrawable().eImdmIyv(new jtlqyx5.Bv3FS(getContext(), (LinearProgressIndicatorSpec) this.njNibPNp));
        }
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setIndicatorColor(int... iArr) {
        super.setIndicatorColor(iArr);
        ((LinearProgressIndicatorSpec) this.njNibPNp).ivfTYNl();
    }

    public void setIndicatorDirection(int i10) {
        AAnYcst aAnYcst = this.njNibPNp;
        ((LinearProgressIndicatorSpec) aAnYcst).rjljd6i = i10;
        LinearProgressIndicatorSpec linearProgressIndicatorSpec = (LinearProgressIndicatorSpec) aAnYcst;
        boolean z10 = true;
        if (i10 != 1 && ((B7egvu.mK94T(this) != 1 || ((LinearProgressIndicatorSpec) this.njNibPNp).rjljd6i != 2) && (B7egvu.mK94T(this) != 0 || i10 != 3))) {
            z10 = false;
        }
        linearProgressIndicatorSpec.zPJpxWz = z10;
        invalidate();
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setProgressCompat(int i10, boolean z10) {
        AAnYcst aAnYcst = this.njNibPNp;
        if (aAnYcst != null && ((LinearProgressIndicatorSpec) aAnYcst).oZ7qYn == 0 && isIndeterminate()) {
            return;
        }
        super.setProgressCompat(i10, z10);
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackCornerRadius(int i10) {
        super.setTrackCornerRadius(i10);
        ((LinearProgressIndicatorSpec) this.njNibPNp).ivfTYNl();
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i10) {
        AAnYcst aAnYcst = this.njNibPNp;
        if (((LinearProgressIndicatorSpec) aAnYcst).qLLw0g != i10) {
            ((LinearProgressIndicatorSpec) aAnYcst).qLLw0g = Math.min(i10, ((LinearProgressIndicatorSpec) aAnYcst).eszJ2B0a);
            ((LinearProgressIndicatorSpec) this.njNibPNp).ivfTYNl();
            invalidate();
        }
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, RFQ3AA8.linearProgressIndicatorStyle);
    }

    public LinearProgressIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, sRtu3PUY);
        rtsRj();
    }
}
