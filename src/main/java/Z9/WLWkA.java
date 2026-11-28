package Z9;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class WLWkA {
    public final long aXYSYCVY;
    public final String eLbhX59K;
    public final long eszJ2B0a;
    public final String zDWsfFRp;

    public WLWkA(long j10, long j11, String perms, String path) {
        Intrinsics.checkNotNullParameter(perms, "perms");
        Intrinsics.checkNotNullParameter(path, "path");
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
        this.eLbhX59K = perms;
        this.zDWsfFRp = path;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WLWkA)) {
            return false;
        }
        WLWkA wLWkA = (WLWkA) obj;
        return this.eszJ2B0a == wLWkA.eszJ2B0a && this.aXYSYCVY == wLWkA.aXYSYCVY && Intrinsics.areEqual(this.eLbhX59K, wLWkA.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, wLWkA.zDWsfFRp);
    }

    public final int hashCode() {
        return this.zDWsfFRp.hashCode() + YEvqLi.ihueSqAL(this.eLbhX59K, (Long.hashCode(this.aXYSYCVY) + (Long.hashCode(this.eszJ2B0a) * 31)) * 31, 31);
    }

    public final String toString() {
        return "MapRegion(lo=" + this.eszJ2B0a + ", hi=" + this.aXYSYCVY + ", perms=" + this.eLbhX59K + ", path=" + this.zDWsfFRp + ")";
    }
}
