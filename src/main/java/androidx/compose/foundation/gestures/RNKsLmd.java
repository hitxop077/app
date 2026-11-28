package androidx.compose.foundation.gestures;

import androidx.compose.animation.VX4rr;
import androidx.compose.foundation.TPlO3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RNKsLmd {
    public static final RNKsLmd eszJ2B0a = new RNKsLmd();

    public final TPlO3 aXYSYCVY(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1809802212, i10, -1, "androidx.compose.foundation.gestures.ScrollableDefaults.overscrollEffect (Scrollable.kt:583)");
        }
        TPlO3 tPlO3EszJ2B0a = androidx.compose.foundation.RFQ3AA8.eszJ2B0a(sFMiYa, 0);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return tPlO3EszJ2B0a;
    }

    public final boolean eLbhX59K(fxz8mb.AXWzg4r aXWzg4r, AliKj1I aliKj1I, boolean z10) {
        return (aXWzg4r != fxz8mb.AXWzg4r.Rtl || aliKj1I == AliKj1I.Vertical) ? !z10 : z10;
    }

    public final H8UuVVi eszJ2B0a(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1107739818, i10, -1, "androidx.compose.foundation.gestures.ScrollableDefaults.flingBehavior (Scrollable.kt:570)");
        }
        androidx.compose.animation.core.RkdvoZ rkdvoZAXYSYCVY = VX4rr.aXYSYCVY(sFMiYa, 0);
        boolean zMTWLV = sFMiYa.mTWLV(rkdvoZAXYSYCVY);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new VVpVRy(rkdvoZAXYSYCVY, null, 2, 0 == true ? 1 : 0);
            sFMiYa.z3luKc(objSgXstV);
        }
        VVpVRy vVpVRy = (VVpVRy) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return vVpVRy;
    }
}
