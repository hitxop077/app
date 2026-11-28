package androidx.compose.animation.core;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class D4KLUvX implements Ctz0A {
    public final long aXYSYCVY;
    public final Ctz0A eszJ2B0a;

    public D4KLUvX(Ctz0A ctz0A, long j10) {
        this.eszJ2B0a = ctz0A;
        this.aXYSYCVY = j10;
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public long aXYSYCVY(Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        return this.eszJ2B0a.aXYSYCVY(gyx10a, gyx10a2, gyx10a3) + this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof D4KLUvX)) {
            return false;
        }
        D4KLUvX d4KLUvX = (D4KLUvX) obj;
        return d4KLUvX.aXYSYCVY == this.aXYSYCVY && Intrinsics.areEqual(d4KLUvX.eszJ2B0a, this.eszJ2B0a);
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public boolean eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a();
    }

    public int hashCode() {
        return (this.eszJ2B0a.hashCode() * 31) + Long.hashCode(this.aXYSYCVY);
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a ivfTYNl(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        long j11 = this.aXYSYCVY;
        return j10 < j11 ? gyx10a3 : this.eszJ2B0a.ivfTYNl(j10 - j11, gyx10a, gyx10a2, gyx10a3);
    }

    @Override // androidx.compose.animation.core.Ctz0A
    public Gyx10a osx7Pl0E(long j10, Gyx10a gyx10a, Gyx10a gyx10a2, Gyx10a gyx10a3) {
        long j11 = this.aXYSYCVY;
        return j10 < j11 ? gyx10a : this.eszJ2B0a.osx7Pl0E(j10 - j11, gyx10a, gyx10a2, gyx10a3);
    }
}
