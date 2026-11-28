package Dd;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public final String aXYSYCVY;
    public final boolean eszJ2B0a;

    public LNd998w(boolean z10, String str) {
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
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return this.eszJ2B0a == lNd998w.eszJ2B0a && Intrinsics.areEqual(this.aXYSYCVY, lNd998w.aXYSYCVY);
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
        return "BlacklistCheck(shouldSkip=" + this.eszJ2B0a + ", reason=" + this.aXYSYCVY + ")";
    }
}
