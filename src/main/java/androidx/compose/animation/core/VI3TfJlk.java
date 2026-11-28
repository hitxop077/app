package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class VI3TfJlk extends Gyx10a {
    public float aXYSYCVY;
    public float eLbhX59K;
    public float eszJ2B0a;
    public final int ivfTYNl;
    public float zDWsfFRp;

    public VI3TfJlk(float f10, float f11, float f12, float f13) {
        super(null);
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
        this.ivfTYNl = 4;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public int aXYSYCVY() {
        return this.ivfTYNl;
    }

    public final float dUI84() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof VI3TfJlk)) {
            return false;
        }
        VI3TfJlk vI3TfJlk = (VI3TfJlk) obj;
        return vI3TfJlk.eszJ2B0a == this.eszJ2B0a && vI3TfJlk.aXYSYCVY == this.aXYSYCVY && vI3TfJlk.eLbhX59K == this.eLbhX59K && vI3TfJlk.zDWsfFRp == this.zDWsfFRp;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public float eszJ2B0a(int i10) {
        if (i10 == 0) {
            return this.eszJ2B0a;
        }
        if (i10 == 1) {
            return this.aXYSYCVY;
        }
        if (i10 == 2) {
            return this.eLbhX59K;
        }
        if (i10 != 3) {
            return 0.0f;
        }
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((Float.hashCode(this.eszJ2B0a) * 31) + Float.hashCode(this.aXYSYCVY)) * 31) + Float.hashCode(this.eLbhX59K)) * 31) + Float.hashCode(this.zDWsfFRp);
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public void ivfTYNl(int i10, float f10) {
        if (i10 == 0) {
            this.eszJ2B0a = f10;
            return;
        }
        if (i10 == 1) {
            this.aXYSYCVY = f10;
        } else if (i10 == 2) {
            this.eLbhX59K = f10;
        } else {
            if (i10 != 3) {
                return;
            }
            this.zDWsfFRp = f10;
        }
    }

    public final float oZ7qYn() {
        return this.eLbhX59K;
    }

    public final float osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public final float rjljd6i() {
        return this.zDWsfFRp;
    }

    public String toString() {
        return "AnimationVector4D: v1 = " + this.eszJ2B0a + ", v2 = " + this.aXYSYCVY + ", v3 = " + this.eLbhX59K + ", v4 = " + this.zDWsfFRp;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    public void zDWsfFRp() {
        this.eszJ2B0a = 0.0f;
        this.aXYSYCVY = 0.0f;
        this.eLbhX59K = 0.0f;
        this.zDWsfFRp = 0.0f;
    }

    @Override // androidx.compose.animation.core.Gyx10a
    /* JADX INFO: renamed from: zPJpxWz, reason: merged with bridge method [inline-methods] */
    public VI3TfJlk eLbhX59K() {
        return new VI3TfJlk(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
