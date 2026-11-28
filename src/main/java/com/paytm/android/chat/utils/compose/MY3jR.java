package com.paytm.android.chat.utils.compose;

import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.H2DWl;
import androidx.compose.ui.graphics.OKFkKs;
import androidx.compose.ui.graphics.VX4rr;
import fu36n3.SFMiYa;
import fu36n3.VVpVRy;
import fxz8mb.AXWzg4r;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR implements H2DWl {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final boolean eszJ2B0a;
    public final float zDWsfFRp;

    public MY3jR(boolean z10, float f10, float f11, float f12) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = f10;
        this.eLbhX59K = f11;
        this.zDWsfFRp = f12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Float.compare(this.aXYSYCVY, mY3jR.aXYSYCVY) == 0 && Float.compare(this.eLbhX59K, mY3jR.eLbhX59K) == 0 && Float.compare(this.zDWsfFRp, mY3jR.zDWsfFRp) == 0;
    }

    @Override // androidx.compose.ui.graphics.H2DWl
    public OKFkKs eszJ2B0a(long j10, AXWzg4r layoutDirection, fxz8mb.LNd998w density) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Intrinsics.checkNotNullParameter(density, "density");
        float f10 = this.aXYSYCVY;
        float fRjljd6i = VVpVRy.rjljd6i(j10);
        float fDUI84 = VVpVRy.dUI84(j10);
        FjpcyPCD fjpcyPCDEszJ2B0a = VX4rr.eszJ2B0a();
        fjpcyPCDEszJ2B0a.reset();
        if (!this.eszJ2B0a) {
            fjpcyPCDEszJ2B0a.eszJ2B0a(f10, 0.0f);
        }
        fjpcyPCDEszJ2B0a.aXYSYCVY(fRjljd6i - f10, 0.0f);
        float f11 = 2 * f10;
        float f12 = fRjljd6i - f11;
        fjpcyPCDEszJ2B0a.uYRSwDm(fu36n3.JQAVH.aXYSYCVY(fu36n3.GU39Hcg.eszJ2B0a(f12, 0.0f), SFMiYa.eszJ2B0a(f11, f11)), 270.0f, 90.0f, false);
        fjpcyPCDEszJ2B0a.aXYSYCVY(fRjljd6i, fDUI84 - f10);
        float f13 = fDUI84 - f11;
        fjpcyPCDEszJ2B0a.uYRSwDm(fu36n3.JQAVH.aXYSYCVY(fu36n3.GU39Hcg.eszJ2B0a(f12, f13), SFMiYa.eszJ2B0a(f11, f11)), 0.0f, 90.0f, false);
        fjpcyPCDEszJ2B0a.aXYSYCVY(f10, fDUI84);
        fjpcyPCDEszJ2B0a.uYRSwDm(fu36n3.JQAVH.aXYSYCVY(fu36n3.GU39Hcg.eszJ2B0a(0.0f, f13), SFMiYa.eszJ2B0a(f11, f11)), 90.0f, 90.0f, false);
        if (this.eszJ2B0a) {
            fjpcyPCDEszJ2B0a.aXYSYCVY(0.0f, this.zDWsfFRp);
            fjpcyPCDEszJ2B0a.aXYSYCVY(-this.eLbhX59K, 10.0f);
            fjpcyPCDEszJ2B0a.uYRSwDm(fu36n3.JQAVH.aXYSYCVY(fu36n3.GU39Hcg.eszJ2B0a((-this.eLbhX59K) - 4.0f, 0.0f), SFMiYa.eszJ2B0a(10.0f, 10.0f)), 180.0f, 90.0f, false);
        } else {
            fjpcyPCDEszJ2B0a.aXYSYCVY(0.0f, f10);
            fjpcyPCDEszJ2B0a.uYRSwDm(fu36n3.JQAVH.aXYSYCVY(fu36n3.GU39Hcg.eszJ2B0a(0.0f, 0.0f), SFMiYa.eszJ2B0a(f11, f11)), 180.0f, 90.0f, false);
        }
        fjpcyPCDEszJ2B0a.close();
        return new OKFkKs.MY3jR(fjpcyPCDEszJ2B0a);
    }

    public int hashCode() {
        return (((((Boolean.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "LeftBubbleShape(shouldDrawArrow=" + this.eszJ2B0a + ", cornerShape=" + this.aXYSYCVY + ", arrowWidth=" + this.eLbhX59K + ", arrowHeight=" + this.zDWsfFRp + ")";
    }
}
