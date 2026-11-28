package com.airbnb.lottie.compose;

import androidx.compose.runtime.Gyx10a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class LNd998w {
    public static final float eLbhX59K(com.airbnb.lottie.HicDZW hicDZW, JQAVH jqavh, float f10) {
        if (f10 >= 0.0f || hicDZW != null) {
            return (hicDZW != null && f10 < 0.0f) ? 1.0f : 0.0f;
        }
        return 1.0f;
    }

    public static final AAnYcst eszJ2B0a() {
        return new RFQ3AA8();
    }

    public static final Object ivfTYNl(AAnYcst aAnYcst, Continuation continuation) {
        com.airbnb.lottie.HicDZW hicDZWJAM6dcNA = aAnYcst.jAM6dcNA();
        aAnYcst.eTQUrp();
        Object objAXYSYCVY = AAnYcst.MY3jR.aXYSYCVY(aAnYcst, null, eLbhX59K(hicDZWJAM6dcNA, null, aAnYcst.uYRSwDm()), 1, false, continuation, 9, null);
        return objAXYSYCVY == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAXYSYCVY : Unit.INSTANCE;
    }

    public static final AAnYcst zDWsfFRp(androidx.compose.runtime.SFMiYa sFMiYa, int i10) {
        sFMiYa.myMyVU(2024497114);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(2024497114, i10, -1, "com.airbnb.lottie.compose.rememberLottieAnimatable (LottieAnimatable.kt:28)");
        }
        sFMiYa.myMyVU(-610207850);
        Object objSgXstV = sFMiYa.sgXstV();
        if (objSgXstV == androidx.compose.runtime.SFMiYa.eszJ2B0a.eszJ2B0a()) {
            objSgXstV = eszJ2B0a();
            sFMiYa.z3luKc(objSgXstV);
        }
        AAnYcst aAnYcst = (AAnYcst) objSgXstV;
        sFMiYa.bzHsCEa();
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.bzHsCEa();
        return aAnYcst;
    }
}
