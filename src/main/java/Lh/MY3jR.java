package Lh;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class MY3jR {
    public final Boolean aXYSYCVY;
    public final String eszJ2B0a;

    public MY3jR(String str, Boolean bool) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = bool;
    }

    public final Boolean aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MY3jR)) {
            return false;
        }
        MY3jR mY3jR = (MY3jR) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, mY3jR.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, mY3jR.aXYSYCVY);
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.aXYSYCVY;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "DialogData(message=" + this.eszJ2B0a + ", isRetryable=" + this.aXYSYCVY + ")";
    }
}
