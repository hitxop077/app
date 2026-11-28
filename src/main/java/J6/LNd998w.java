package J6;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class LNd998w {
    public final long aXYSYCVY;
    public final List eszJ2B0a;

    public LNd998w(List barcodes, long j10) {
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
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, lNd998w.eszJ2B0a) && this.aXYSYCVY == lNd998w.aXYSYCVY;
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
