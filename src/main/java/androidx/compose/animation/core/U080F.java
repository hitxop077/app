package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class U080F extends Gyx10a {
    public float aXYSYCVY;
    public float eLbhX59K;
    public float eszJ2B0a;
    public final int zDWsfFRp;

    public U080F(float f10, float f11, float f12) {
        super(null);
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = 3;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public int aXYSYCVY() {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof U080F)) {
            return false;
        }
        U080F u080f = (U080F) obj;
        return u080f.eszJ2B0a == this.eszJ2B0a && u080f.aXYSYCVY == this.aXYSYCVY && u080f.eLbhX59K == this.eLbhX59K;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public float eszJ2B0a(int i10) {
        if (i10 == 0) {
            return this.eszJ2B0a;
        }
        if (i10 == 1) {
            return this.aXYSYCVY;
        }
        if (i10 != 2) {
            return 0.0f;
        }
        return this.eLbhX59K;
    }

    public int hashCode() {
        return (((Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K);
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public void ivfTYNl(int i10, float f10) {
        if (i10 == 0) {
            this.eszJ2B0a = f10;
        } else if (i10 == 1) {
            this.aXYSYCVY = f10;
        } else {
            if (i10 != 2) {
                return;
            }
            this.eLbhX59K = f10;
        }
    }

    @Override // androidx.compose.animation.core.Gyx10a
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public U080F eLbhX59K() {
        return new U080F(0.0f, 0.0f, 0.0f);
    }

    public String toString() {
        return "AnimationVector3D: v1 = " + this.eszJ2B0a + ", v2 = " + this.aXYSYCVY + ", v3 = " + this.eLbhX59K;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public void zDWsfFRp() {
        this.eszJ2B0a = 0.0f;
        this.aXYSYCVY = 0.0f;
        this.eLbhX59K = 0.0f;
    }
}
