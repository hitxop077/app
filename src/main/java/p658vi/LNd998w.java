package p658vi;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public final class LNd998w {
    public final int aXYSYCVY;
    public final String eszJ2B0a;

    public LNd998w(String str, int i10) {
        this.eszJ2B0a = str;
        this.aXYSYCVY = i10;
    }

    public final int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && this.aXYSYCVY == lNd998w.aXYSYCVY;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        String str = this.eszJ2B0a;
        return ((str == null ? 0 : str.hashCode()) * 31) + Integer.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "PassbookAccountError(errorMessage=" + this.eszJ2B0a + ", httpCode=" + this.aXYSYCVY + ")";
    }

    public /* synthetic */ LNd998w(String str, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, i10);
    }
}
