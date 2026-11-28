package p073ca;

import kotlin.jvm.internal.Intrinsics;
import p021ai.protectt.app.security.api.shouldnotobfuscated.dto.YEvqLi;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final String eLbhX59K;
    public final String eszJ2B0a;
    public final String zDWsfFRp;

    public MY3jR(String category, String severity, String label, String detail) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(severity, "severity");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.eszJ2B0a = category;
        this.aXYSYCVY = severity;
        this.eLbhX59K = label;
        this.zDWsfFRp = detail;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && Intrinsics.areEqual(this.eLbhX59K, mY3jR.eLbhX59K) && Intrinsics.areEqual(this.zDWsfFRp, mY3jR.zDWsfFRp);
    }

    public final int hashCode() {
        return this.zDWsfFRp.hashCode() + YEvqLi.ihueSqAL(this.eLbhX59K, YEvqLi.ihueSqAL(this.aXYSYCVY, this.eszJ2B0a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        return "FdNativeFinding(category=" + this.eszJ2B0a + ", severity=" + this.aXYSYCVY + ", label=" + this.eLbhX59K + ", detail=" + this.zDWsfFRp + ")";
    }
}
