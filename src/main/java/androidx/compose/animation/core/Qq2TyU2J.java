package androidx.compose.animation.core;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface Qq2TyU2J extends HicDZW {
    float aXYSYCVY(long j10, float f10, float f11, float f12);

    long eLbhX59K(float f10, float f11, float f12);

    float ivfTYNl(long j10, float f10, float f11, float f12);

    default float zDWsfFRp(float f10, float f11, float f12) {
        return aXYSYCVY(eLbhX59K(f10, f11, f12), f10, f11, f12);
    }

    @Override // androidx.compose.animation.core.HicDZW
    default ANa7XE eszJ2B0a(Wg91SLQ wg91SLQ) {
        return new ANa7XE(this);
    }
}
