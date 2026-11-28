package com.paytm.utility.imagelib.compose.core;

import androidx.compose.runtime.Gyx10a;
import androidx.compose.runtime.SFMiYa;
import androidx.compose.ui.graphics.ZwLPSrZ;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AAnYcst {
    public static final androidx.compose.ui.graphics.painter.LNd998w eszJ2B0a(MY3jR source, SFMiYa sFMiYa, int i10) {
        androidx.compose.ui.graphics.painter.LNd998w lNd998wDUI84;
        Intrinsics.checkNotNullParameter(source, "source");
        sFMiYa.rJCQt16(1691057590);
        if (Gyx10a.d3penA()) {
            Gyx10a.rrOpSI(1691057590, i10, -1, "com.paytm.utility.imagelib.compose.core.rememberPainter (ImageSource.kt:53)");
        }
        if (source instanceof MY3jR.C1241MY3jR) {
            sFMiYa.rJCQt16(442728919);
            MY3jR.C1241MY3jR c1241MY3jR = (MY3jR.C1241MY3jR) source;
            ZwLPSrZ zwLPSrZEszJ2B0a = c1241MY3jR.eszJ2B0a();
            sFMiYa.rJCQt16(1122660235);
            boolean zMTWLV = sFMiYa.mTWLV(zwLPSrZEszJ2B0a);
            Object objSgXstV = sFMiYa.sgXstV();
            if (zMTWLV || objSgXstV == SFMiYa.eszJ2B0a.eszJ2B0a()) {
                androidx.compose.ui.graphics.painter.MY3jR mY3jR = new androidx.compose.ui.graphics.painter.MY3jR(c1241MY3jR.eszJ2B0a(), 0L, 0L, 6, null);
                sFMiYa.z3luKc(mY3jR);
                objSgXstV = mY3jR;
            }
            lNd998wDUI84 = (androidx.compose.ui.graphics.painter.MY3jR) objSgXstV;
            sFMiYa.uYRSwDm();
            sFMiYa.uYRSwDm();
        } else {
            if (!(source instanceof MY3jR.AAnYcst)) {
                sFMiYa.rJCQt16(1122659041);
                sFMiYa.uYRSwDm();
                throw new NoWhenBranchMatchedException();
            }
            sFMiYa.rJCQt16(1122667099);
            lNd998wDUI84 = p677w7.LNd998w.dUI84(((MY3jR.AAnYcst) source).eszJ2B0a(), sFMiYa, 0);
            sFMiYa.uYRSwDm();
        }
        if (Gyx10a.d3penA()) {
            Gyx10a.m7KrVcu();
        }
        sFMiYa.uYRSwDm();
        return lNd998wDUI84;
    }
}
