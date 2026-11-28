package androidx.compose.ui.graphics.colorspace;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class RkdvoZ {
    public final float aXYSYCVY;
    public final float eszJ2B0a;

    public RkdvoZ(float f10, float f11) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
    }

    public final float aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final float[] eLbhX59K() {
        float f10 = this.eszJ2B0a;
        float f11 = this.aXYSYCVY;
        return new float[]{f10 / f11, 1.0f, ((1.0f - f10) - f11) / f11};
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RkdvoZ)) {
            return false;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) obj;
        return Float.compare(this.eszJ2B0a, rkdvoZ.eszJ2B0a) == 0 && Float.compare(this.aXYSYCVY, rkdvoZ.aXYSYCVY) == 0;
    }

    public final float eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY);
    }

    public String toString() {
        return "WhitePoint(x=" + this.eszJ2B0a + ", y=" + this.aXYSYCVY + ')';
    }

    public RkdvoZ(float f10, float f11, float f12) {
        this(f10, f11, f12, f10 + f11 + f12);
    }

    public RkdvoZ(float f10, float f11, float f12, float f13) {
        this(f10 / f13, f11 / f13);
    }
}
