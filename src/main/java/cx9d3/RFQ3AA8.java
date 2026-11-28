package cx9d3;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RFQ3AA8 {
    public final float aXYSYCVY;
    public final long eLbhX59K;
    public final float eszJ2B0a;
    public final int zDWsfFRp;

    public RFQ3AA8(float f10, float f11, long j10, int i10) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = j10;
        this.zDWsfFRp = i10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return rfq3aa8.eszJ2B0a == this.eszJ2B0a && rfq3aa8.aXYSYCVY == this.aXYSYCVY && rfq3aa8.eLbhX59K == this.eLbhX59K && rfq3aa8.zDWsfFRp == this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Long.hashCode(this.eLbhX59K)) * 31) + Integer.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "RotaryScrollEvent(verticalScrollPixels=" + this.eszJ2B0a + ",horizontalScrollPixels=" + this.aXYSYCVY + ",uptimeMillis=" + this.eLbhX59K + ",deviceId=" + this.zDWsfFRp + ')';
    }
}
