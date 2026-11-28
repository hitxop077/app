package Dd;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class MY3jR {
    public final long aXYSYCVY;
    public final long eLbhX59K;
    public final Ed.LNd998w eszJ2B0a;
    public final String ivfTYNl;
    public final String zDWsfFRp;

    public MY3jR(Ed.LNd998w platformContext, long j10, long j11, String currentPageName, String aid) {
        Intrinsics.checkNotNullParameter(platformContext, "platformContext");
        Intrinsics.checkNotNullParameter(currentPageName, "currentPageName");
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.eszJ2B0a = platformContext;
        this.aXYSYCVY = j10;
        this.eLbhX59K = j11;
        this.zDWsfFRp = currentPageName;
        this.ivfTYNl = aid;
    }

    public final String aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public final long eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && this.aXYSYCVY == mY3jR.aXYSYCVY && this.eLbhX59K == mY3jR.eLbhX59K && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp) && Intrinsics.areEqual(this.ivfTYNl, mY3jR.ivfTYNl);
    }

    public final String eszJ2B0a() {
        return this.ivfTYNl;
    }

    public int hashCode() {
        return (((((((this.eszJ2B0a.hashCode() * 31) + Long.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K)) * 31) + this.zDWsfFRp.hashCode()) * 31) + this.ivfTYNl.hashCode();
    }

    public final Ed.LNd998w ivfTYNl() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "AppResetContext(platformContext=" + this.eszJ2B0a + ", lastBackgroundTime=" + this.aXYSYCVY + ", currentTime=" + this.eLbhX59K + ", currentPageName=" + this.zDWsfFRp + ", aid=" + this.ivfTYNl + ")";
    }

    public final long zDWsfFRp() {
        return this.aXYSYCVY;
    }
}
