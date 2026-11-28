package androidx.compose.foundation;

import androidx.compose.ui.graphics.FjpcyPCD;
import androidx.compose.ui.graphics.Wg91SLQ;
import androidx.compose.ui.graphics.ZwLPSrZ;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public Wg91SLQ aXYSYCVY;
    public androidx.compose.ui.graphics.drawscope.MY3jR eLbhX59K;
    public ZwLPSrZ eszJ2B0a;
    public FjpcyPCD zDWsfFRp;

    public W7Cnq5(ZwLPSrZ zwLPSrZ, Wg91SLQ wg91SLQ, androidx.compose.ui.graphics.drawscope.MY3jR mY3jR, FjpcyPCD fjpcyPCD) {
        this.eszJ2B0a = zwLPSrZ;
        this.aXYSYCVY = wg91SLQ;
        this.eLbhX59K = mY3jR;
        this.zDWsfFRp = fjpcyPCD;
    }

    public final FjpcyPCD dUI84() {
        FjpcyPCD fjpcyPCD = this.zDWsfFRp;
        if (fjpcyPCD != null) {
            return fjpcyPCD;
        }
        FjpcyPCD fjpcyPCDEszJ2B0a = androidx.compose.ui.graphics.VX4rr.eszJ2B0a();
        this.zDWsfFRp = fjpcyPCDEszJ2B0a;
        return fjpcyPCDEszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, w7Cnq5.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, w7Cnq5.zDWsfFRp);
    }

    public int hashCode() {
        ZwLPSrZ zwLPSrZ = this.eszJ2B0a;
        int iHashCode = (zwLPSrZ == null ? 0 : zwLPSrZ.hashCode()) * 31;
        Wg91SLQ wg91SLQ = this.aXYSYCVY;
        int iHashCode2 = (iHashCode + (wg91SLQ == null ? 0 : wg91SLQ.hashCode())) * 31;
        androidx.compose.ui.graphics.drawscope.MY3jR mY3jR = this.eLbhX59K;
        int iHashCode3 = (iHashCode2 + (mY3jR == null ? 0 : mY3jR.hashCode())) * 31;
        FjpcyPCD fjpcyPCD = this.zDWsfFRp;
        return iHashCode3 + (fjpcyPCD != null ? fjpcyPCD.hashCode() : 0);
    }

    public String toString() {
        return "BorderCache(imageBitmap=" + this.eszJ2B0a + ", canvas=" + this.aXYSYCVY + ", canvasDrawScope=" + this.eLbhX59K + ", borderPath=" + this.zDWsfFRp + ')';
    }

    public /* synthetic */ W7Cnq5(ZwLPSrZ zwLPSrZ, Wg91SLQ wg91SLQ, androidx.compose.ui.graphics.drawscope.MY3jR mY3jR, FjpcyPCD fjpcyPCD, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : zwLPSrZ, (i10 & 2) != 0 ? null : wg91SLQ, (i10 & 4) != 0 ? null : mY3jR, (i10 & 8) != 0 ? null : fjpcyPCD);
    }
}
