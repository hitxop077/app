package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FtzTzIH2 implements HUwff {
    public final int eszJ2B0a;

    public FtzTzIH2(int i10) {
        this.eszJ2B0a = i10;
    }

    @Override // androidx.compose.animation.core.HUwff
    public int dUI84() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.animation.core.HUwff
    public int eLbhX59K() {
        return 0;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a osx7Pl0E(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return j10 < ((long) dUI84()) * 1000000 ? gyx10a : gyx10a2;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a ivfTYNl(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return gyx10a3;
    }
}
