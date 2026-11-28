package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import g13xi.Bv3FS;
import jtlqyx5.AAnYcst;
import jtlqyx5.HicDZW;
import jtlqyx5.N1vNRFSd;
import jtlqyx5.RFQ3AA8;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class CircularProgressIndicator extends BaseProgressIndicator<CircularProgressIndicatorSpec> {
    public static final int sRtu3PUY = Bv3FS.Widget_MaterialComponents_CircularProgressIndicator;

    public CircularProgressIndicator(Context context) {
        this(context, null);
    }

    public int getIndicatorDirection() {
        return ((CircularProgressIndicatorSpec) this.njNibPNp).zPJpxWz;
    }

    public int getIndicatorInset() {
        return ((CircularProgressIndicatorSpec) this.njNibPNp).rjljd6i;
    }

    public int getIndicatorSize() {
        return ((CircularProgressIndicatorSpec) this.njNibPNp).oZ7qYn;
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public CircularProgressIndicatorSpec rjljd6i(Context context, AttributeSet attributeSet) {
        return new CircularProgressIndicatorSpec(context, attributeSet);
    }

    public final void rtsRj() {
        RFQ3AA8 rfq3aa8 = new RFQ3AA8((CircularProgressIndicatorSpec) this.njNibPNp);
        setIndeterminateDrawable(HicDZW.oyaOvpOs(getContext(), (CircularProgressIndicatorSpec) this.njNibPNp, rfq3aa8));
        setProgressDrawable(N1vNRFSd.bsO5Vo(getContext(), (CircularProgressIndicatorSpec) this.njNibPNp, rfq3aa8));
    }

    public void setIndicatorDirection(int i10) {
        ((CircularProgressIndicatorSpec) this.njNibPNp).zPJpxWz = i10;
        invalidate();
    }

    public void setIndicatorInset(int i10) {
        AAnYcst aAnYcst = this.njNibPNp;
        if (((CircularProgressIndicatorSpec) aAnYcst).rjljd6i != i10) {
            ((CircularProgressIndicatorSpec) aAnYcst).rjljd6i = i10;
            invalidate();
        }
    }

    public void setIndicatorSize(int i10) {
        int iMax = Math.max(i10, getTrackThickness() * 2);
        AAnYcst aAnYcst = this.njNibPNp;
        if (((CircularProgressIndicatorSpec) aAnYcst).oZ7qYn != iMax) {
            ((CircularProgressIndicatorSpec) aAnYcst).oZ7qYn = iMax;
            ((CircularProgressIndicatorSpec) aAnYcst).ivfTYNl();
            requestLayout();
            invalidate();
        }
    }

    @Override // com.google.android.material.progressindicator.BaseProgressIndicator
    public void setTrackThickness(int i10) {
        super.setTrackThickness(i10);
        ((CircularProgressIndicatorSpec) this.njNibPNp).ivfTYNl();
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicator(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10, sRtu3PUY);
        rtsRj();
    }
}
