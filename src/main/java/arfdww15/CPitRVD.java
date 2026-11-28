package arfdww15;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class CPitRVD extends BcXKTU {
    public final long aXYSYCVY;
    public final int eszJ2B0a;

    public CPitRVD(int i10, long j10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = j10;
    }

    @Override // arfdww15.BcXKTU
    public final long aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof BcXKTU) {
            BcXKTU bcXKTU = (BcXKTU) obj;
            if (this.eszJ2B0a == bcXKTU.eszJ2B0a() && this.aXYSYCVY == bcXKTU.aXYSYCVY()) {
                return true;
            }
        }
        return false;
    }

    @Override // arfdww15.BcXKTU
    public final int eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public final int hashCode() {
        int i10 = this.eszJ2B0a ^ 1000003;
        long j10 = this.aXYSYCVY;
        return (i10 * 1000003) ^ ((int) (j10 ^ (j10 >>> 32)));
    }

    public final String toString() {
        return "EventRecord{eventType=" + this.eszJ2B0a + ", eventTimestamp=" + this.aXYSYCVY + "}";
    }
}
