package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class H8UuVVi implements ItX6BnZf {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final float ivfTYNl;
    public final float osx7Pl0E;
    public final float zDWsfFRp;

    public H8UuVVi(float f10, float f11, float f12, float f13) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
        if (!((Float.isNaN(f10) || Float.isNaN(f11) || Float.isNaN(f12) || Float.isNaN(f13)) ? false : true)) {
            AL02fFI.eszJ2B0a("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f10 + ", " + f11 + ", " + f12 + ", " + f13 + '.');
        }
        long jAXYSYCVY = androidx.compose.ui.graphics.Q5YIo.aXYSYCVY(0.0f, f11, f13, 1.0f, new float[5], 0);
        this.ivfTYNl = Float.intBitsToFloat((int) (jAXYSYCVY >> 32));
        this.osx7Pl0E = Float.intBitsToFloat((int) (jAXYSYCVY & 4294967295L));
    }

    public final void aXYSYCVY(float f10) {
        throw new IllegalArgumentException("The cubic curve with parameters (" + this.eszJ2B0a + ", " + this.aXYSYCVY + ", " + this.eLbhX59K + ", " + this.zDWsfFRp + ") has no solution at " + f10);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof H8UuVVi)) {
            return false;
        }
        H8UuVVi h8UuVVi = (H8UuVVi) obj;
        return this.eszJ2B0a == h8UuVVi.eszJ2B0a && this.aXYSYCVY == h8UuVVi.aXYSYCVY && this.eLbhX59K == h8UuVVi.eLbhX59K && this.zDWsfFRp == h8UuVVi.zDWsfFRp;
    }

    @Override // androidx.compose.animation.core.ItX6BnZf
    public float eszJ2B0a(float f10) {
        if (f10 > 0.0f && f10 < 1.0f) {
            float fIvfTYNl = androidx.compose.ui.graphics.Q5YIo.ivfTYNl(0.0f - f10, this.eszJ2B0a - f10, this.eLbhX59K - f10, 1.0f - f10);
            if (Float.isNaN(fIvfTYNl)) {
                aXYSYCVY(f10);
            }
            f10 = androidx.compose.ui.graphics.Q5YIo.eLbhX59K(this.aXYSYCVY, this.zDWsfFRp, fIvfTYNl);
            float f11 = this.ivfTYNl;
            float f12 = this.osx7Pl0E;
            if (f10 < f11) {
                f10 = f11;
            }
            if (f10 > f12) {
                return f12;
            }
        }
        return f10;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "CubicBezierEasing(a=" + this.eszJ2B0a + ", b=" + this.aXYSYCVY + ", c=" + this.eLbhX59K + ", d=" + this.zDWsfFRp + ')';
    }
}
