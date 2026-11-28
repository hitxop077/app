package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class SFMiYa extends Gyx10a {
    public float aXYSYCVY;
    public final int eLbhX59K;
    public float eszJ2B0a;

    public SFMiYa(float f10, float f11) {
        super(null);
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = 2;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public int aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final float dUI84() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SFMiYa)) {
            return false;
        }
        SFMiYa sFMiYa = (SFMiYa) obj;
        return sFMiYa.eszJ2B0a == this.eszJ2B0a && sFMiYa.aXYSYCVY == this.aXYSYCVY;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public float eszJ2B0a(int i10) {
        if (i10 == 0) {
            return this.eszJ2B0a;
        }
        if (i10 != 1) {
            return 0.0f;
        }
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY);
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public void ivfTYNl(int i10, float f10) {
        if (i10 == 0) {
            this.eszJ2B0a = f10;
        } else {
            if (i10 != 1) {
                return;
            }
            this.aXYSYCVY = f10;
        }
    }

    @Override // androidx.compose.animation.core.Gyx10a
    /* JADX INFO: renamed from: oZ7qYn, reason: merged with bridge method [inline-methods] */
    public SFMiYa eLbhX59K() {
        return new SFMiYa(0.0f, 0.0f);
    }

    public final float osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "AnimationVector2D: v1 = " + this.eszJ2B0a + ", v2 = " + this.aXYSYCVY;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public void zDWsfFRp() {
        this.eszJ2B0a = 0.0f;
        this.aXYSYCVY = 0.0f;
    }
}
