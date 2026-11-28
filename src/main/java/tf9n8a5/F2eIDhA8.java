package tf9n8a5;

import android.content.pm.PackageInfo;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class F2eIDhA8 {
    public final PackageInfo aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;

    public F2eIDhA8(String packageName, PackageInfo packageInfo, String signature) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
        Intrinsics.checkNotNullParameter(signature, "signature");
        this.eszJ2B0a = packageName;
        this.aXYSYCVY = packageInfo;
        this.eLbhX59K = signature;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F2eIDhA8)) {
            return false;
        }
        F2eIDhA8 f2eIDhA8 = (F2eIDhA8) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, f2eIDhA8.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, f2eIDhA8.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, f2eIDhA8.eLbhX59K);
    }

    public final int hashCode() {
        return this.eLbhX59K.hashCode() + ((this.aXYSYCVY.hashCode() + (this.eszJ2B0a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "PackageDetail(packageName=" + this.eszJ2B0a + ", packageInfo=" + this.aXYSYCVY + ", signature=" + this.eLbhX59K + ")";
    }
}
