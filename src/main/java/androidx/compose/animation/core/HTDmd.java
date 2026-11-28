package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class HTDmd implements HUwff {
    public final int aXYSYCVY;
    public final ItX6BnZf eLbhX59K;
    public final int eszJ2B0a;
    public final ANa7XE zDWsfFRp;

    public HTDmd(int i10, int i11, ItX6BnZf itX6BnZf) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = i11;
        this.eLbhX59K = itX6BnZf;
        this.zDWsfFRp = new ANa7XE(new I1KGSb0S(eLbhX59K(), dUI84(), itX6BnZf));
    }

    @Override // androidx.compose.animation.core.HUwff
    public int dUI84() {
        return this.aXYSYCVY;
    }

    @Override // androidx.compose.animation.core.HUwff
    public int eLbhX59K() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a ivfTYNl(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return this.zDWsfFRp.ivfTYNl(j10, gyx10a, gyx10a2, gyx10a3);
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a osx7Pl0E(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return this.zDWsfFRp.osx7Pl0E(j10, gyx10a, gyx10a2, gyx10a3);
    }
}
