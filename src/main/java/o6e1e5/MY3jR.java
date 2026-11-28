package o6e1e5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class MY3jR extends GU39Hcg {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final float zDWsfFRp;

    public MY3jR(float f10, float f11, float f12, float f13) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
    }

    @Override // o6e1e5.GU39Hcg, nuw20tz.QeEV5ji
    public float aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // o6e1e5.GU39Hcg, nuw20tz.QeEV5ji
    public float eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof GU39Hcg) {
            GU39Hcg gU39Hcg = (GU39Hcg) obj;
            if (Float.floatToIntBits(this.eszJ2B0a) == Float.floatToIntBits(gU39Hcg.zDWsfFRp()) && Float.floatToIntBits(this.aXYSYCVY) == Float.floatToIntBits(gU39Hcg.eszJ2B0a()) && Float.floatToIntBits(this.eLbhX59K) == Float.floatToIntBits(gU39Hcg.eLbhX59K()) && Float.floatToIntBits(this.zDWsfFRp) == Float.floatToIntBits(gU39Hcg.aXYSYCVY())) {
                return true;
            }
        }
        return false;
    }

    @Override // o6e1e5.GU39Hcg, nuw20tz.QeEV5ji
    public float eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return ((((((Float.floatToIntBits(this.eszJ2B0a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.aXYSYCVY)) * 1000003) ^ Float.floatToIntBits(this.eLbhX59K)) * 1000003) ^ Float.floatToIntBits(this.zDWsfFRp);
    }

    public String toString() {
        return "ImmutableZoomState{zoomRatio=" + this.eszJ2B0a + ", maxZoomRatio=" + this.aXYSYCVY + ", minZoomRatio=" + this.eLbhX59K + ", linearZoom=" + this.zDWsfFRp + "}";
    }

    @Override // o6e1e5.GU39Hcg, nuw20tz.QeEV5ji
    public float zDWsfFRp() {
        return this.eszJ2B0a;
    }
}
