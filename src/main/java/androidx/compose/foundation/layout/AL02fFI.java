package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class AL02fFI implements ANa7XE {
    public final ANa7XE aXYSYCVY;
    public final int eLbhX59K;

    public /* synthetic */ AL02fFI(ANa7XE aNa7XE, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(aNa7XE, i10);
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int aXYSYCVY(fxz8mb.LNd998w lNd998w) {
        if (IGmZk.rjljd6i(this.eLbhX59K, IGmZk.eszJ2B0a.osx7Pl0E())) {
            return this.aXYSYCVY.aXYSYCVY(lNd998w);
        }
        return 0;
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int eLbhX59K(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r) {
        if (IGmZk.rjljd6i(this.eLbhX59K, aXWzg4r == fxz8mb.AXWzg4r.Ltr ? IGmZk.eszJ2B0a.eLbhX59K() : IGmZk.eszJ2B0a.zDWsfFRp())) {
            return this.aXYSYCVY.eLbhX59K(lNd998w, aXWzg4r);
        }
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AL02fFI)) {
            return false;
        }
        AL02fFI aL02fFI = (AL02fFI) obj;
        return Intrinsics.areEqual(this.aXYSYCVY, aL02fFI.aXYSYCVY) && IGmZk.oZ7qYn(this.eLbhX59K, aL02fFI.eLbhX59K);
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int eszJ2B0a(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r) {
        if (IGmZk.rjljd6i(this.eLbhX59K, aXWzg4r == fxz8mb.AXWzg4r.Ltr ? IGmZk.eszJ2B0a.eszJ2B0a() : IGmZk.eszJ2B0a.aXYSYCVY())) {
            return this.aXYSYCVY.eszJ2B0a(lNd998w, aXWzg4r);
        }
        return 0;
    }

    public int hashCode() {
        return (this.aXYSYCVY.hashCode() * 31) + IGmZk.zPJpxWz(this.eLbhX59K);
    }

    public String toString() {
        return '(' + this.aXYSYCVY + " only " + ((Object) IGmZk.q1ORKN(this.eLbhX59K)) + ')';
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int zDWsfFRp(fxz8mb.LNd998w lNd998w) {
        if (IGmZk.rjljd6i(this.eLbhX59K, IGmZk.eszJ2B0a.ivfTYNl())) {
            return this.aXYSYCVY.zDWsfFRp(lNd998w);
        }
        return 0;
    }

    public AL02fFI(ANa7XE aNa7XE, int i10) {
        this.aXYSYCVY = aNa7XE;
        this.eLbhX59K = i10;
    }
}
