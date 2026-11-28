package androidx.compose.material.ripple;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class W7Cnq5 {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final float zDWsfFRp;

    public W7Cnq5(float f10, float f11, float f12, float f13) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
    }

    public final float aXYSYCVY() {
        return this.aXYSYCVY;
    }

    public final float eLbhX59K() {
        return this.eLbhX59K;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W7Cnq5)) {
            return false;
        }
        W7Cnq5 w7Cnq5 = (W7Cnq5) obj;
        return this.eszJ2B0a == w7Cnq5.eszJ2B0a && this.aXYSYCVY == w7Cnq5.aXYSYCVY && this.eLbhX59K == w7Cnq5.eLbhX59K && this.zDWsfFRp == w7Cnq5.zDWsfFRp;
    }

    public final float eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp);
    }

    public String toString() {
        return "RippleAlpha(draggedAlpha=" + this.eszJ2B0a + ", focusedAlpha=" + this.aXYSYCVY + ", hoveredAlpha=" + this.eLbhX59K + ", pressedAlpha=" + this.zDWsfFRp + ')';
    }

    public final float zDWsfFRp() {
        return this.zDWsfFRp;
    }
}
