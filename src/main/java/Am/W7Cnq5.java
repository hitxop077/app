package Am;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class W7Cnq5 {
    public final long aXYSYCVY;
    public final long eszJ2B0a;

    public W7Cnq5(long j10, long j11) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
    }

    public final long aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return this.eszJ2B0a == w7Cnq5.eszJ2B0a && this.aXYSYCVY == w7Cnq5.aXYSYCVY;
    }

    public final long eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (Long.hashCode(this.eszJ2B0a) * 31) + Long.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "ScannerEventTimestamps(scanOpenTime=" + this.eszJ2B0a + ", scannerStartTime=" + this.aXYSYCVY + ")";
    }
}
