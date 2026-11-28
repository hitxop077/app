package net.one97.paytm.design.v3.components.compose;

import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.OKFkKs;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class GMtmhHQ implements H2DWl {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final int eszJ2B0a;
    public final float ivfTYNl;
    public final float zDWsfFRp;

    public /* synthetic */ GMtmhHQ(int i10, float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, f10, f11, f12, f13);
    }

    public final void aXYSYCVY(FjpcyPCD fjpcyPCD, float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f11 - f13;
        float f17 = f14 / 2.0f;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f15 - f17, 0.0f);
        float fCoerceAtMost = RangesKt.coerceAtMost(f17 + f15, f10);
        fjpcyPCD.eszJ2B0a(0.0f, f12);
        fjpcyPCD.jAM6dcNA(0.0f, 0.0f, f12, 0.0f);
        float f18 = f10 - f12;
        fjpcyPCD.aXYSYCVY(f18, 0.0f);
        fjpcyPCD.jAM6dcNA(f10, 0.0f, f10, f12);
        float f19 = f16 - f12;
        fjpcyPCD.aXYSYCVY(f10, f19);
        fjpcyPCD.jAM6dcNA(f10, f16, f18, f16);
        fjpcyPCD.aXYSYCVY(fCoerceAtMost, f16);
        fjpcyPCD.aXYSYCVY(f15, f11);
        fjpcyPCD.aXYSYCVY(fCoerceAtLeast, f16);
        fjpcyPCD.aXYSYCVY(f12, f16);
        fjpcyPCD.jAM6dcNA(0.0f, f16, 0.0f, f19);
        fjpcyPCD.aXYSYCVY(0.0f, f12);
    }

    public final void eLbhX59K(FjpcyPCD fjpcyPCD, float f10, float f11, float f12, float f13, float f14, float f15) {
        float f16 = f14 / 2.0f;
        float fCoerceAtLeast = RangesKt.coerceAtLeast(f15 - f16, 0.0f);
        float fCoerceAtMost = RangesKt.coerceAtMost(f16 + f15, f10);
        float f17 = f13 + f12;
        fjpcyPCD.eszJ2B0a(0.0f, f17);
        fjpcyPCD.jAM6dcNA(0.0f, f13, f12, f13);
        fjpcyPCD.aXYSYCVY(fCoerceAtLeast, f13);
        fjpcyPCD.aXYSYCVY(f15, 0.0f);
        fjpcyPCD.aXYSYCVY(fCoerceAtMost, f13);
        float f18 = f10 - f12;
        fjpcyPCD.aXYSYCVY(f18, f13);
        fjpcyPCD.jAM6dcNA(f10, f13, f10, f17);
        float f19 = f11 - f12;
        fjpcyPCD.aXYSYCVY(f10, f19);
        fjpcyPCD.jAM6dcNA(f10, f11, f18, f11);
        fjpcyPCD.aXYSYCVY(f12, f11);
        fjpcyPCD.jAM6dcNA(0.0f, f11, 0.0f, f19);
        fjpcyPCD.aXYSYCVY(0.0f, f17);
    }

    @Override // androidx.compose.ui.graphics.H2DWl
    public OKFkKs eszJ2B0a(long j10, fxz8mb.AXWzg4r layoutDirection, fxz8mb.LNd998w density) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(density, "density");
        return new OKFkKs.MY3jR(zDWsfFRp(j10, layoutDirection, density));
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:18:0x002e A[RETURN] */
    public final float ivfTYNl(float f10, float f11, float f12, fxz8mb.AXWzg4r aXWzg4r) {
        float f13 = f11 / 2.0f;
        float f14 = f10 - f13;
        float fCoerceIn = RangesKt.coerceIn(f12 + f13, f13, f14);
        float fCoerceIn2 = RangesKt.coerceIn((f10 - f12) - f13, f13, f14);
        float f15 = f10 / 2.0f;
        boolean z10 = aXWzg4r == fxz8mb.AXWzg4r.Rtl;
        int i10 = this.eszJ2B0a;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return f15;
                    }
                }
            }
            if (z10) {
                return fCoerceIn;
            }
            return fCoerceIn2;
        }
        if (z10) {
            return fCoerceIn2;
        }
        return fCoerceIn;
    }

    public final FjpcyPCD zDWsfFRp(long j10, fxz8mb.AXWzg4r aXWzg4r, fxz8mb.LNd998w lNd998w) {
        float fRjljd6i = fu36n3.VVpVRy.rjljd6i(j10);
        float fDUI84 = fu36n3.VVpVRy.dUI84(j10);
        float fCoerceAtMost = RangesKt.coerceAtMost(lNd998w.wsnPLH(this.aXYSYCVY), Math.min(fRjljd6i, fDUI84) / 2.0f);
        float fCoerceAtMost2 = RangesKt.coerceAtMost(lNd998w.wsnPLH(this.eLbhX59K), 0.4f * fRjljd6i);
        float fCoerceAtMost3 = RangesKt.coerceAtMost(lNd998w.wsnPLH(this.zDWsfFRp), 0.35f * fDUI84);
        float fIvfTYNl = ivfTYNl(fRjljd6i, fCoerceAtMost2, lNd998w.wsnPLH(this.ivfTYNl), aXWzg4r);
        FjpcyPCD fjpcyPCDEszJ2B0a = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
        int i10 = this.eszJ2B0a;
        if (i10 == 0 || i10 == 4 || i10 == 1) {
            eLbhX59K(fjpcyPCDEszJ2B0a, fRjljd6i, fDUI84, fCoerceAtMost, fCoerceAtMost3, fCoerceAtMost2, fIvfTYNl);
            return fjpcyPCDEszJ2B0a;
        }
        aXYSYCVY(fjpcyPCDEszJ2B0a, fRjljd6i, fDUI84, fCoerceAtMost, fCoerceAtMost3, fCoerceAtMost2, fIvfTYNl);
        return fjpcyPCDEszJ2B0a;
    }

    public GMtmhHQ(int i10, float f10, float f11, float f12, float f13) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = f10;
        this.eLbhX59K = f11;
        this.zDWsfFRp = f12;
        this.ivfTYNl = f13;
    }

    public /* synthetic */ GMtmhHQ(int i10, float f10, float f11, float f12, float f13, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i11 & 2) != 0 ? fxz8mb.GU39Hcg.qLLw0g(24) : f10, (i11 & 4) != 0 ? fxz8mb.GU39Hcg.qLLw0g(16) : f11, (i11 & 8) != 0 ? fxz8mb.GU39Hcg.qLLw0g(8) : f12, (i11 & 16) != 0 ? fxz8mb.GU39Hcg.qLLw0g(24) : f13, null);
    }
}
