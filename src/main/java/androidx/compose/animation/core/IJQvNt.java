package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class IJQvNt implements HicDZW {
    public final long aXYSYCVY;
    public final HicDZW eszJ2B0a;

    public IJQvNt(HicDZW hicDZW, long j10) {
        this.eszJ2B0a = hicDZW;
        this.aXYSYCVY = j10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IJQvNt)) {
            return false;
        }
        IJQvNt iJQvNt = (IJQvNt) obj;
        return iJQvNt.aXYSYCVY == this.aXYSYCVY && Intrinsics.areEqual(iJQvNt.eszJ2B0a, this.eszJ2B0a);
    }

    @Override // androidx.compose.animation.core.HicDZW
    public Ctz0A eszJ2B0a(Wg91SLQ wg91SLQ) {
        return new D4KLUvX(this.eszJ2B0a.eszJ2B0a(wg91SLQ), this.aXYSYCVY);
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Long.hashCode(this.aXYSYCVY);
    }
}
