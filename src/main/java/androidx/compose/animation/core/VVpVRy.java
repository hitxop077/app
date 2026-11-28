package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VVpVRy extends Gyx10a {
    public final int aXYSYCVY;
    public float eszJ2B0a;

    public VVpVRy(float f10) {
        super(null);
        this.eszJ2B0a = f10;
        this.aXYSYCVY = 1;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public int aXYSYCVY() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    /* JADX INFO: renamed from: dUI84, reason: merged with bridge method [inline-methods] */
    public VVpVRy eLbhX59K() {
        return new VVpVRy(0.0f);
    }

    public boolean equals(Object obj) {
        return (obj instanceof VVpVRy) && ((VVpVRy) obj).eszJ2B0a == this.eszJ2B0a;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public float eszJ2B0a(int i10) {
        if (i10 == 0) {
            return this.eszJ2B0a;
        }
        return 0.0f;
    }

    public int hashCode() {
        return Float.hashCode(this.eszJ2B0a);
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public void ivfTYNl(int i10, float f10) {
        if (i10 == 0) {
            this.eszJ2B0a = f10;
        }
    }

    public final float osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public String toString() {
        return "AnimationVector1D: value = " + this.eszJ2B0a;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public void zDWsfFRp() {
        this.eszJ2B0a = 0.0f;
    }
}
