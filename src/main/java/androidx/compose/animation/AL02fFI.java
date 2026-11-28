package androidx.compose.animation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AL02fFI implements androidx.compose.animation.core.AfGFIA {
    public final AliKj1I eszJ2B0a;

    public AL02fFI(fxz8mb.LNd998w lNd998w) {
        this.eszJ2B0a = new AliKj1I(VX4rr.eszJ2B0a(), lNd998w);
    }

    @Override // androidx.compose.animation.core.AfGFIA
    public float aXYSYCVY(long j10, float f10, float f11) {
        return this.eszJ2B0a.zDWsfFRp(f11).aXYSYCVY(j10 / 1000000);
    }

    @Override // androidx.compose.animation.core.AfGFIA
    public long eLbhX59K(float f10, float f11) {
        return this.eszJ2B0a.eLbhX59K(f11) * 1000000;
    }

    @Override // androidx.compose.animation.core.AfGFIA
    public float eszJ2B0a() {
        return 0.0f;
    }

    @Override // androidx.compose.animation.core.AfGFIA
    public float ivfTYNl(long j10, float f10, float f11) {
        return f10 + this.eszJ2B0a.zDWsfFRp(f11).eszJ2B0a(j10 / 1000000);
    }

    public final float osx7Pl0E(float f10) {
        return this.eszJ2B0a.aXYSYCVY(f10) * Math.signum(f10);
    }

    @Override // androidx.compose.animation.core.AfGFIA
    public float zDWsfFRp(float f10, float f11) {
        return f10 + osx7Pl0E(f11);
    }
}
