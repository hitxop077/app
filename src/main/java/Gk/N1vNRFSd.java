package Gk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class N1vNRFSd {
    public final boolean aXYSYCVY;
    public final String eszJ2B0a;

    public N1vNRFSd(String title, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.eszJ2B0a = title;
        this.aXYSYCVY = z10;
    }

    public final boolean aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof N1vNRFSd)) {
            return false;
        }
        N1vNRFSd n1vNRFSd = (N1vNRFSd) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, n1vNRFSd.eszJ2B0a) && this.aXYSYCVY == n1vNRFSd.aXYSYCVY;
    }

    public final String eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "PopularHeader(title=" + this.eszJ2B0a + ", titleVisibility=" + this.aXYSYCVY + ")";
    }
}
