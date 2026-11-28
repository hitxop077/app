package androidx.compose.foundation.lazy.grid;

import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements ZKBAd {
    public long aXYSYCVY = fxz8mb.RFQ3AA8.aXYSYCVY(0, 0, 0, 0, 15, null);
    public float eLbhX59K;
    public final Function2 eszJ2B0a;
    public GMtmhHQ zDWsfFRp;

    public LNd998w(Function2 function2) {
        this.eszJ2B0a = function2;
    }

    @Override // androidx.compose.foundation.lazy.grid.ZKBAd
    public GMtmhHQ eszJ2B0a(fxz8mb.LNd998w lNd998w, long j10) {
        if (this.zDWsfFRp != null && fxz8mb.AAnYcst.osx7Pl0E(this.aXYSYCVY, j10) && this.eLbhX59K == lNd998w.getDensity()) {
            GMtmhHQ gMtmhHQ = this.zDWsfFRp;
            Intrinsics.checkNotNull(gMtmhHQ);
            return gMtmhHQ;
        }
        this.aXYSYCVY = j10;
        this.eLbhX59K = lNd998w.getDensity();
        GMtmhHQ gMtmhHQ2 = (GMtmhHQ) this.eszJ2B0a.invoke(lNd998w, fxz8mb.AAnYcst.eszJ2B0a(j10));
        this.zDWsfFRp = gMtmhHQ2;
        return gMtmhHQ2;
    }
}
