package P7;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class W7Cnq5 {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final int ivfTYNl;
    public final long zDWsfFRp;

    public W7Cnq5(String flowName, String uri, String str, long j10, int i10) {
        Intrinsics.checkNotNullParameter(flowName, "flowName");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.eszJ2B0a = flowName;
        this.aXYSYCVY = uri;
        this.eLbhX59K = str;
        this.zDWsfFRp = j10;
        this.ivfTYNl = i10;
    }

    public final String aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final String eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, w7Cnq5.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, w7Cnq5.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, w7Cnq5.eLbhX59K) && this.zDWsfFRp == w7Cnq5.zDWsfFRp && this.ivfTYNl == w7Cnq5.ivfTYNl;
    }

    public final int eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        int iHashCode = ((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31;
        String str = this.eLbhX59K;
        return ((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Long.hashCode(this.zDWsfFRp)) * 31) + Integer.hashCode(this.ivfTYNl);
    }

    public final String ivfTYNl() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return "TrueTimeHawkEyeEvent(flowName=" + this.eszJ2B0a + ", uri=" + this.aXYSYCVY + ", errorMsg=" + this.eLbhX59K + ", metricTotalTime=" + this.zDWsfFRp + ", connectTimeOut=" + this.ivfTYNl + ")";
    }

    public final long zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
