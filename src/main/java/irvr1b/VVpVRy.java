package irvr1b;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy {
    public final long aXYSYCVY;
    public final long eszJ2B0a;

    public VVpVRy(long j10, long j11) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
    }

    public long aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public long eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public String toString() {
        return this.eszJ2B0a + "/" + this.aXYSYCVY;
    }

    public VVpVRy(double d10) {
        this((long) (d10 * 10000.0d), 10000L);
    }
}
