package Hn;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class N1vNRFSd {
    public final boolean aXYSYCVY;
    public final String eszJ2B0a;

    public N1vNRFSd(String section, boolean z10) {
        Intrinsics.checkNotNullParameter(section, "section");
        this.eszJ2B0a = section;
        this.aXYSYCVY = z10;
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

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Boolean.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "TraceMarker(section=" + this.eszJ2B0a + ", begin=" + this.aXYSYCVY + ")";
    }
}
