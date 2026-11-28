package Rp;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final boolean eLbhX59K;
    public final String eszJ2B0a;
    public final boolean zDWsfFRp;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MY3jR(String buildType, String clientType) {
        this(buildType, clientType, false, false, 12, null);
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        Intrinsics.checkNotNullParameter(clientType, "clientType");
    }

    public final String aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean eLbhX59K() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY) && this.eLbhX59K == mY3jR.eLbhX59K && this.zDWsfFRp == mY3jR.zDWsfFRp;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + Boolean.hashCode(this.eLbhX59K)) * 31) + Boolean.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "KmpCashbackConfig(buildType=" + this.eszJ2B0a + ", clientType=" + this.aXYSYCVY + ", isSampleApp=" + this.eLbhX59K + ", isMockUrl=" + this.zDWsfFRp + ')';
    }

    public final boolean zDWsfFRp() {
        return this.eLbhX59K;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MY3jR(String buildType, String clientType, boolean z10) {
        this(buildType, clientType, z10, false, 8, null);
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        Intrinsics.checkNotNullParameter(clientType, "clientType");
    }

    public MY3jR(String buildType, String clientType, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(buildType, "buildType");
        Intrinsics.checkNotNullParameter(clientType, "clientType");
        this.eszJ2B0a = buildType;
        this.aXYSYCVY = clientType;
        this.eLbhX59K = z10;
        this.zDWsfFRp = z11;
    }

    public /* synthetic */ MY3jR(String str, String str2, boolean z10, boolean z11, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? false : z11);
    }
}
