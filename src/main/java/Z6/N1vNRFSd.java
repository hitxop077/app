package Z6;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class N1vNRFSd {
    public final long aXYSYCVY;
    public final List eszJ2B0a;

    public N1vNRFSd(List barcodes, long j10) {
        Intrinsics.checkNotNullParameter(barcodes, "barcodes");
        this.eszJ2B0a = barcodes;
        this.aXYSYCVY = j10;
    }

    public final List aXYSYCVY() {
        return this.eszJ2B0a;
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

    public final long eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Long.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "ScannerResult(barcodes=" + this.eszJ2B0a + ", analysisTimeInMillis=" + this.aXYSYCVY + ")";
    }
}
