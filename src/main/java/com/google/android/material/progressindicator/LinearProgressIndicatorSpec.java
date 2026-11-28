package com.google.android.material.progressindicator;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.IMpOqqn;
import g13xi.RFQ3AA8;
import g13xi.VVpVRy;
import jtlqyx5.AAnYcst;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LinearProgressIndicatorSpec extends AAnYcst {
    public int oZ7qYn;
    public int qLLw0g;
    public int rjljd6i;
    public boolean zPJpxWz;

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, RFQ3AA8.linearProgressIndicatorStyle);
    }

    @Override // jtlqyx5.AAnYcst
    public void ivfTYNl() {
        super.ivfTYNl();
        if (this.qLLw0g < 0) {
            throw new IllegalArgumentException("Stop indicator size must be >= 0.");
        }
        if (this.oZ7qYn == 0) {
            if (this.aXYSYCVY > 0 && this.dUI84 == 0) {
                throw new IllegalArgumentException("Rounded corners without gap are not supported in contiguous indeterminate animation.");
            }
            if (this.eLbhX59K.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, LinearProgressIndicator.sRtu3PUY);
    }

    public LinearProgressIndicatorSpec(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context, attributeSet, VVpVRy.LinearProgressIndicator, RFQ3AA8.linearProgressIndicatorStyle, LinearProgressIndicator.sRtu3PUY, new int[0]);
        this.oZ7qYn = typedArrayRjljd6i.getInt(VVpVRy.LinearProgressIndicator_indeterminateAnimationType, 1);
        this.rjljd6i = typedArrayRjljd6i.getInt(VVpVRy.LinearProgressIndicator_indicatorDirectionLinear, 0);
        this.qLLw0g = Math.min(typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.LinearProgressIndicator_trackStopIndicatorSize, 0), this.eszJ2B0a);
        typedArrayRjljd6i.recycle();
        ivfTYNl();
        this.zPJpxWz = this.rjljd6i == 1;
    }
}
