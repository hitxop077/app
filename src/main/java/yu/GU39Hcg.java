package yu;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public final class GU39Hcg {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;

    public GU39Hcg(String packageName, String appName, String reason) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        Intrinsics.checkNotNullParameter(appName, "appName");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.eszJ2B0a = packageName;
        this.aXYSYCVY = appName;
        this.eLbhX59K = reason;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, gU39Hcg.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, gU39Hcg.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, gU39Hcg.eLbhX59K);
    }

    public final int hashCode() {
        return this.eLbhX59K.hashCode() + YEvqLi.ihueSqAL(this.aXYSYCVY, this.eszJ2B0a.hashCode() * 31, 31);
    }

    public final String toString() {
        return "DetectionResult(packageName=" + this.eszJ2B0a + ", appName=" + this.aXYSYCVY + ", reason=" + this.eLbhX59K + ")";
    }
}
