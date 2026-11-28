package net.one97.paytm.passbook.consolidatedtags.domain.usecase;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public final class XbU7b {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int eszJ2B0a;
    public final List ivfTYNl;
    public final List zDWsfFRp;

    public XbU7b(int i10, int i11, int i12, List barSegments, List legendRows) {
        Intrinsics.checkNotNullParameter(barSegments, "barSegments");
        Intrinsics.checkNotNullParameter(legendRows, "legendRows");
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = i12;
        this.zDWsfFRp = barSegments;
        this.ivfTYNl = legendRows;
    }

    public final List aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final boolean dUI84() {
        return this.eszJ2B0a <= 0 && this.aXYSYCVY <= 0 && this.eLbhX59K <= 0;
    }

    public final int eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return this.eszJ2B0a == xbU7b.eszJ2B0a && this.aXYSYCVY == xbU7b.aXYSYCVY && this.eLbhX59K == xbU7b.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, xbU7b.ivfTYNl);
    }

    public final List eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY)) * 31) + Integer.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
    }

    public final int ivfTYNl() {
        return this.eszJ2B0a;
    }

    public final boolean osx7Pl0E() {
        return this.eszJ2B0a <= 0 || this.zDWsfFRp.isEmpty();
    }

    public String toString() {
        return "SpendSummaryComputed(totalSpent=" + this.eszJ2B0a + ", totalReceived=" + this.aXYSYCVY + ", totalInvested=" + this.eLbhX59K + ", barSegments=" + this.zDWsfFRp + ", legendRows=" + this.ivfTYNl + ")";
    }

    public final int zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
