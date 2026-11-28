package androidx.compose.material.ripple;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.QwG7ExJ;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class N1vNRFSd extends XbU7b {
    public /* synthetic */ N1vNRFSd(boolean z10, float f10, QwG7ExJ qwG7ExJ, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, f10, qwG7ExJ);
    }

    @Override // androidx.compose.material.ripple.XbU7b
    public VVpVRy eszJ2B0a(androidx.compose.foundation.interaction.Lx1jI lx1jI, boolean z10, float f10, QwG7ExJ qwG7ExJ, QwG7ExJ qwG7ExJ2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.rJCQt16(331259447);
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(331259447, i10, -1, "androidx.compose.material.ripple.PlatformRipple.rememberUpdatedRippleInstance (Ripple.android.kt:92)");
        }
        ViewGroup viewGroupIvfTYNl = NUIvmoc.ivfTYNl((View) sFMiYa.gA0EO(AndroidCompositionLocals_androidKt.qLLw0g()));
        boolean zMTWLV = ((((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(lx1jI)) || (i10 & 6) == 4) | ((((458752 & i10) ^ 196608) > 131072 && sFMiYa.mTWLV(this)) || (i10 & 196608) == 131072) | sFMiYa.mTWLV(viewGroupIvfTYNl);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            Object mY3jR = new MY3jR(z10, f10, qwG7ExJ, qwG7ExJ2, viewGroupIvfTYNl, null);
            sFMiYa.z3luKc(mY3jR);
            objSgXstV = mY3jR;
        }
        MY3jR mY3jR2 = (MY3jR) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return mY3jR2;
    }

    public N1vNRFSd(boolean z10, float f10, QwG7ExJ qwG7ExJ) {
        super(z10, f10, qwG7ExJ, null);
    }
}
