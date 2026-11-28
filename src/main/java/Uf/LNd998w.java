package Uf;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class LNd998w {
    public final int aXYSYCVY;
    public final int eszJ2B0a;

    public LNd998w(int i10, int i11) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return this.eszJ2B0a == lNd998w.eszJ2B0a && this.aXYSYCVY == lNd998w.aXYSYCVY;
    }

    public final boolean eszJ2B0a(int i10) {
        return i10 <= this.aXYSYCVY && this.eszJ2B0a <= i10;
    }

    public int hashCode() {
        return (Integer.hashCode(this.eszJ2B0a) * 31) + Integer.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "PercentageRange(start=" + this.eszJ2B0a + ", end=" + this.aXYSYCVY + ")";
    }
}
