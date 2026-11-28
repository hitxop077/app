package l1vhbl;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class H8UuVVi {
    public static final H8UuVVi eLbhX59K = new H8UuVVi(0, 0);
    public final long aXYSYCVY;
    public final long eszJ2B0a;

    public H8UuVVi(long j10, long j11) {
        this.eszJ2B0a = j10;
        this.aXYSYCVY = j11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && H8UuVVi.class == obj.getClass()) {
            H8UuVVi h8UuVVi = (H8UuVVi) obj;
            if (this.eszJ2B0a == h8UuVVi.eszJ2B0a && this.aXYSYCVY == h8UuVVi.aXYSYCVY) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((int) this.eszJ2B0a) * 31) + ((int) this.aXYSYCVY);
    }

    public String toString() {
        long j10 = this.eszJ2B0a;
        long j11 = this.aXYSYCVY;
        StringBuilder sb2 = new StringBuilder(60);
        sb2.append("[timeUs=");
        sb2.append(j10);
        sb2.append(", position=");
        sb2.append(j11);
        sb2.append("]");
        return sb2.toString();
    }
}
