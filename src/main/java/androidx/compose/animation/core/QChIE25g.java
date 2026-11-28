package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class QChIE25g implements HicDZW {
    public static final int zDWsfFRp = 8;
    public final VX4rr aXYSYCVY;
    public final long eLbhX59K;
    public final AliKj1I eszJ2B0a;

    public /* synthetic */ QChIE25g(AliKj1I aliKj1I, VX4rr vX4rr, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aliKj1I, vX4rr, j10);
    }

    public final VX4rr dUI84() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj instanceof QChIE25g) {
            QChIE25g qChIE25g = (QChIE25g) obj;
            if (Intrinsics.areEqual(qChIE25g.eszJ2B0a, this.eszJ2B0a) && qChIE25g.aXYSYCVY == this.aXYSYCVY && KpPYc30.zDWsfFRp(qChIE25g.eLbhX59K, this.eLbhX59K)) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.compose.animation.core.HicDZW
    public Ctz0A eszJ2B0a(Wg91SLQ wg91SLQ) {
        return new IvVqPzQ(this.eszJ2B0a.eszJ2B0a(wg91SLQ), this.aXYSYCVY, this.eLbhX59K, null);
    }

    public int hashCode() {
        return (((this.eszJ2B0a.hashCode() * 31) + this.aXYSYCVY.hashCode()) * 31) + KpPYc30.ivfTYNl(this.eLbhX59K);
    }

    public final AliKj1I osx7Pl0E() {
        return this.eszJ2B0a;
    }

    public QChIE25g(AliKj1I aliKj1I, VX4rr vX4rr, long j10) {
        this.eszJ2B0a = aliKj1I;
        this.aXYSYCVY = vX4rr;
        this.eLbhX59K = j10;
    }
}
