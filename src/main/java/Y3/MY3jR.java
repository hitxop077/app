package Y3;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class MY3jR {
    public final String aXYSYCVY;
    public final boolean eszJ2B0a;

    public MY3jR(boolean z10, String str) {
        this.eszJ2B0a = z10;
        this.aXYSYCVY = str;
    }

    public final boolean aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return this.eszJ2B0a == mY3jR.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.eszJ2B0a) * 31;
        String str = this.aXYSYCVY;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "CbStreakWidgetData(show=" + this.eszJ2B0a + ", campaignId=" + this.aXYSYCVY + ")";
    }
}
