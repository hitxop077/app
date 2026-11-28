package Dd;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class XbU7b {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final boolean eszJ2B0a;
    public final String zDWsfFRp;

    public XbU7b(boolean z10, long j10, long j11, String str) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = j10;
        this.eLbhX59K = j11;
        this.zDWsfFRp = str;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final boolean eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XbU7b)) {
            return false;
        }
        XbU7b xbU7b = (XbU7b) obj;
        return this.eszJ2B0a == xbU7b.eszJ2B0a && this.aXYSYCVY == xbU7b.aXYSYCVY && this.eLbhX59K == xbU7b.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, xbU7b.zDWsfFRp);
    }

    public final long eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = ((((Boolean.hashCode(this.eszJ2B0a) * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K)) * 31;
        String str = this.zDWsfFRp;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "TimeWindowCheck(shouldReset=" + this.eszJ2B0a + ", elapsedTime=" + this.aXYSYCVY + ", windowTime=" + this.eLbhX59K + ", reason=" + this.zDWsfFRp + ")";
    }

    public final long zDWsfFRp() {
        return this.eLbhX59K;
    }
}
