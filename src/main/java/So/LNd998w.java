package So;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final String eszJ2B0a;

    public LNd998w(String ipoNotificationTitle, String ipoNotificationDetail) {
        Intrinsics.checkNotNullParameter(ipoNotificationTitle, "ipoNotificationTitle");
        Intrinsics.checkNotNullParameter(ipoNotificationDetail, "ipoNotificationDetail");
        this.eszJ2B0a = ipoNotificationTitle;
        this.aXYSYCVY = ipoNotificationDetail;
    }

    public final String aXYSYCVY() {
        return this.eszJ2B0a;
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

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode();
    }

    public String toString() {
        return "IPONotificationModel(ipoNotificationTitle=" + this.eszJ2B0a + ", ipoNotificationDetail=" + this.aXYSYCVY + ")";
    }
}
