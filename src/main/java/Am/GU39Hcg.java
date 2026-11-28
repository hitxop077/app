package Am;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
public final class GU39Hcg {
    public final float aXYSYCVY;
    public final float eszJ2B0a;

    public GU39Hcg(float f10, float f11) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
    }

    public final float aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GU39Hcg)) {
            return false;
        }
        GU39Hcg gU39Hcg = (GU39Hcg) obj;
        return Float.compare(this.eszJ2B0a, gU39Hcg.eszJ2B0a) == 0 && Float.compare(this.aXYSYCVY, gU39Hcg.aXYSYCVY) == 0;
    }

    public final float eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "ZoomState(zoom=" + this.eszJ2B0a + ", maxZoom=" + this.aXYSYCVY + ")";
    }
}
