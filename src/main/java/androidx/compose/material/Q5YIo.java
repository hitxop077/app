package androidx.compose.material;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class Q5YIo {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;

    public Q5YIo(float f10, float f11, float f12) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Q5YIo)) {
            return false;
        }
        Q5YIo q5YIo = (Q5YIo) obj;
        return this.eszJ2B0a == q5YIo.eszJ2B0a && this.aXYSYCVY == q5YIo.aXYSYCVY && this.eLbhX59K == q5YIo.eLbhX59K;
    }

    public final float eszJ2B0a(float f10) {
        float f11 = f10 < 0.0f ? this.aXYSYCVY : this.eLbhX59K;
        if (f11 == 0.0f) {
            return 0.0f;
        }
        float f12 = this.eszJ2B0a;
        float f13 = f10 / f12;
        if (f13 < -1.0f) {
            f13 = -1.0f;
        }
        if (f13 > 1.0f) {
            f13 = 1.0f;
        }
        return (f12 / f11) * ((float) Math.sin((f13 * 3.1415927f) / 2));
    }

    public int hashCode() {
        return (((Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "ResistanceConfig(basis=" + this.eszJ2B0a + ", factorAtMin=" + this.aXYSYCVY + ", factorAtMax=" + this.eLbhX59K + ')';
    }
}
