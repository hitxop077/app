package com.paytm.android.chat.ui.utils;

import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.OKFkKs;
import androidx.compose.ui.graphics.VX4rr;
import fu36n3.SFMiYa;
import fxz8mb.AXWzg4r;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 implements H2DWl {
    public final float eszJ2B0a;

    public /* synthetic */ RFQ3AA8(float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10);
    }

    @Override // androidx.compose.ui.graphics.H2DWl
    /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
    public OKFkKs.MY3jR eszJ2B0a(long j10, AXWzg4r layoutDirection, fxz8mb.LNd998w density) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(density, "density");
        FjpcyPCD fjpcyPCDEszJ2B0a = VX4rr.eszJ2B0a();
        int iRoundToInt = MathKt.roundToInt(fu36n3.VVpVRy.rjljd6i(j10) / density.wsnPLH(this.eszJ2B0a));
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(j10) / iRoundToInt;
        long jEszJ2B0a = SFMiYa.eszJ2B0a(fRjljd6i / 2, fu36n3.VVpVRy.dUI84(j10));
        for (int i10 = 0; i10 < iRoundToInt; i10++) {
            FjpcyPCD.rtsRj(fjpcyPCDEszJ2B0a, fu36n3.JQAVH.aXYSYCVY(fu36n3.GU39Hcg.eszJ2B0a(i10 * fRjljd6i, 0.0f), jEszJ2B0a), null, 2, null);
        }
        fjpcyPCDEszJ2B0a.close();
        return new OKFkKs.MY3jR(fjpcyPCDEszJ2B0a);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof RFQ3AA8) && fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, ((RFQ3AA8) obj).eszJ2B0a);
    }

    public int hashCode() {
        return fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a);
    }

    public String toString() {
        return "DottedShape(step=" + fxz8mb.GU39Hcg.yxejkub(this.eszJ2B0a) + ")";
    }

    public RFQ3AA8(float f10) {
        this.eszJ2B0a = f10;
    }
}
