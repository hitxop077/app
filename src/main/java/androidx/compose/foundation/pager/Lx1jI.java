package androidx.compose.foundation.pager;

import androidx.compose.animation.VX4rr;
import androidx.compose.animation.core.GJpNs6;
import androidx.compose.foundation.gestures.CWlPQz9u;
import androidx.compose.ui.platform.CuakH3s9;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.IntCompanionObject;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Lx1jI {
    public static final Lx1jI eszJ2B0a = new Lx1jI();

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends Lambda implements Function3 {
        final /* synthetic */ fxz8mb.AXWzg4r $layoutDirection;
        final /* synthetic */ float $snapPositionalThreshold;
        final /* synthetic */ AliKj1I $state;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public MY3jR(AliKj1I aliKj1I, fxz8mb.AXWzg4r aXWzg4r, float f10) {
            super(3);
            this.$state = aliKj1I;
            this.$layoutDirection = aXWzg4r;
            this.$snapPositionalThreshold = f10;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            return invoke(((Number) obj).floatValue(), ((Number) obj2).floatValue(), ((Number) obj3).floatValue());
        }

        public final Float invoke(float f10, float f11, float f12) {
            return Float.valueOf(androidx.compose.foundation.gestures.snapping.W7Cnq5.zDWsfFRp(this.$state, this.$layoutDirection, this.$snapPositionalThreshold, f10, f11, f12));
        }
    }

    public final androidx.compose.ui.input.nestedscroll.MY3jR aXYSYCVY(AliKj1I aliKj1I, androidx.compose.foundation.gestures.AliKj1I aliKj1I2, androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(877583120, i10, -1, "androidx.compose.foundation.pager.PagerDefaults.pageNestedScrollConnection (Pager.kt:350)");
        }
        boolean z10 = ((((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(aliKj1I)) || (i10 & 6) == 4) | ((((i10 & 112) ^ 48) > 32 && sFMiYa.mTWLV(aliKj1I2)) || (i10 & 48) == 32);
        Object objSgXstV = sFMiYa.sgXstV();
        if (z10 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = new androidx.compose.foundation.pager.MY3jR(aliKj1I, aliKj1I2);
            sFMiYa.z3luKc(objSgXstV);
        }
        androidx.compose.foundation.pager.MY3jR mY3jR = (androidx.compose.foundation.pager.MY3jR) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return mY3jR;
    }

    public final CWlPQz9u eszJ2B0a(AliKj1I aliKj1I, IMpOqqn iMpOqqn, androidx.compose.animation.core.RkdvoZ rkdvoZ, androidx.compose.animation.core.HicDZW hicDZW, float f10, androidx.compose.runtime.SFMiYa sFMiYa, int i10, int i11) {
        boolean z10 = true;
        if ((i11 & 2) != 0) {
            iMpOqqn = IMpOqqn.eszJ2B0a.eszJ2B0a(1);
        }
        if ((i11 & 4) != 0) {
            rkdvoZ = VX4rr.aXYSYCVY(sFMiYa, 0);
        }
        if ((i11 & 8) != 0) {
            hicDZW = androidx.compose.animation.core.JQAVH.q1ORKN(0.0f, 400.0f, Float.valueOf(GJpNs6.aXYSYCVY(IntCompanionObject.INSTANCE)), 1, null);
        }
        if ((i11 & 16) != 0) {
            f10 = 0.5f;
        }
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.rrOpSI(1559769181, i10, -1, "androidx.compose.foundation.pager.PagerDefaults.flingBehavior (Pager.kt:301)");
        }
        if (0.0f > f10 || f10 > 1.0f) {
            throw new IllegalArgumentException(("snapPositionalThreshold should be a number between 0 and 1. You've specified " + f10).toString());
        }
        Object obj = (fxz8mb.LNd998w) sFMiYa.gA0EO(CuakH3s9.ivfTYNl());
        fxz8mb.AXWzg4r aXWzg4r = (fxz8mb.AXWzg4r) sFMiYa.gA0EO(CuakH3s9.q1ORKN());
        boolean zMTWLV = ((((i10 & 14) ^ 6) > 4 && sFMiYa.mTWLV(aliKj1I)) || (i10 & 6) == 4) | sFMiYa.mTWLV(rkdvoZ) | sFMiYa.mTWLV(hicDZW);
        if ((((i10 & 112) ^ 48) <= 32 || !sFMiYa.mTWLV(iMpOqqn)) && (i10 & 48) != 32) {
            z10 = false;
        }
        boolean zMTWLV2 = zMTWLV | z10 | sFMiYa.mTWLV(obj) | sFMiYa.mTWLV(aXWzg4r);
        Object objSgXstV = sFMiYa.sgXstV();
        if (zMTWLV2 || objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = androidx.compose.foundation.gestures.snapping.HicDZW.q1ORKN(androidx.compose.foundation.gestures.snapping.W7Cnq5.eszJ2B0a(aliKj1I, iMpOqqn, new MY3jR(aliKj1I, aXWzg4r, f10)), rkdvoZ, hicDZW);
            sFMiYa.z3luKc(objSgXstV);
        }
        CWlPQz9u cWlPQz9u = (CWlPQz9u) objSgXstV;
        if (androidx.compose.runtime.Gyx10a.d3penA()) {
            androidx.compose.runtime.Gyx10a.m7KrVcu();
        }
        return cWlPQz9u;
    }
}
