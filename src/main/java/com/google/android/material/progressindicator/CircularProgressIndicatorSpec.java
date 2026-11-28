package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.IMpOqqn;
import g13xi.N1vNRFSd;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import jtlqyx5.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CircularProgressIndicatorSpec extends AAnYcst {
    public int oZ7qYn;
    public int rjljd6i;
    public int zPJpxWz;

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, RFQ3AA8.circularProgressIndicatorStyle);
    }

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, CircularProgressIndicator.sRtu3PUY);
    }

    public CircularProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(N1vNRFSd.mtrl_progress_circular_size_medium);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(N1vNRFSd.mtrl_progress_circular_inset_medium);
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context, attributeSet, VVpVRy.CircularProgressIndicator, i10, i11, new int[0]);
        this.oZ7qYn = Math.max(qphrm.RFQ3AA8.zDWsfFRp(context, typedArrayRjljd6i, VVpVRy.CircularProgressIndicator_indicatorSize, dimensionPixelSize), this.eszJ2B0a * 2);
        this.rjljd6i = qphrm.RFQ3AA8.zDWsfFRp(context, typedArrayRjljd6i, VVpVRy.CircularProgressIndicator_indicatorInset, dimensionPixelSize2);
        this.zPJpxWz = typedArrayRjljd6i.getInt(VVpVRy.CircularProgressIndicator_indicatorDirectionCircular, 0);
        typedArrayRjljd6i.recycle();
        ivfTYNl();
    }
}
