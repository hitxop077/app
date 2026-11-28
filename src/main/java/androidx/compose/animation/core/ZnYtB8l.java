package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class ZnYtB8l implements EY5bX {
    public final AliKj1I aXYSYCVY;
    public final VX4rr eLbhX59K;
    public final int eszJ2B0a;
    public final long zDWsfFRp;

    public /* synthetic */ ZnYtB8l(int i10, AliKj1I aliKj1I, VX4rr vX4rr, long j10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, aliKj1I, vX4rr, j10);
    }

    public boolean equals(Object obj) {
        if (obj instanceof ZnYtB8l) {
            ZnYtB8l znYtB8l = (ZnYtB8l) obj;
            if (znYtB8l.eszJ2B0a == this.eszJ2B0a && Intrinsics.areEqual(znYtB8l.aXYSYCVY, this.aXYSYCVY) && znYtB8l.eLbhX59K == this.eLbhX59K && KpPYc30.zDWsfFRp(znYtB8l.zDWsfFRp, this.zDWsfFRp)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((((this.eszJ2B0a * 31) + this.aXYSYCVY.hashCode()) * 31) + this.eLbhX59K.hashCode()) * 31) + KpPYc30.ivfTYNl(this.zDWsfFRp);
    }

    @Override // androidx.compose.animation.core.HicDZW
    /* JADX INFO: renamed from: osx7Pl0E, reason: merged with bridge method [inline-methods] */
    public LzHtV eszJ2B0a(Wg91SLQ wg91SLQ) {
        return new IGmZk(this.eszJ2B0a, this.aXYSYCVY.eszJ2B0a(wg91SLQ), this.eLbhX59K, this.zDWsfFRp, null);
    }

    public ZnYtB8l(int i10, AliKj1I aliKj1I, VX4rr vX4rr, long j10) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = aliKj1I;
        this.eLbhX59K = vX4rr;
        this.zDWsfFRp = j10;
    }
}
