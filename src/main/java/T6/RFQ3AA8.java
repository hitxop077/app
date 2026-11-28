package T6;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public final class RFQ3AA8 {
    public final int aXYSYCVY;
    public final int eszJ2B0a;

    public RFQ3AA8(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }

    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RFQ3AA8)) {
            return false;
        }
        RFQ3AA8 rfq3aa8 = (RFQ3AA8) obj;
        return this.eszJ2B0a == rfq3aa8.eszJ2B0a && this.aXYSYCVY == rfq3aa8.aXYSYCVY;
    }

    public final int eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "ZoomState(zoom=" + this.eszJ2B0a + ", maxZoom=" + this.aXYSYCVY + ")";
    }
}
