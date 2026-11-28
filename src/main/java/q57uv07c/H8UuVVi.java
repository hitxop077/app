package q57uv07c;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class H8UuVVi {
    public final float aXYSYCVY;
    public final int eszJ2B0a;

    public H8UuVVi(int i10, float f10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && H8UuVVi.class == obj.getClass()) {
            H8UuVVi h8UuVVi = (H8UuVVi) obj;
            if (this.eszJ2B0a == h8UuVVi.eszJ2B0a && Float.compare(h8UuVVi.aXYSYCVY, this.aXYSYCVY) == 0) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((527 + this.eszJ2B0a) * 31) + Float.floatToIntBits(this.aXYSYCVY);
    }
}
