package Hn;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class LNd998w {
    public final Long aXYSYCVY;
    public final Long eszJ2B0a;

    public LNd998w(Long l10, Long l11) {
        this.eszJ2B0a = l10;
        this.aXYSYCVY = l11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY);
    }

    public int hashCode() {
        Long l10 = this.eszJ2B0a;
        int iHashCode = (l10 == null ? 0 : l10.hashCode()) * 31;
        Long l11 = this.aXYSYCVY;
        return iHashCode + (l11 != null ? l11.hashCode() : 0);
    }

    public String toString() {
        return "Timings(sanitizeTimeMs=" + this.eszJ2B0a + ", parseTimeMs=" + this.aXYSYCVY + ")";
    }
}
