package androidx.compose.foundation.layout;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class XR9Xco implements ANa7XE {
    public final ANa7XE aXYSYCVY;
    public final ANa7XE eLbhX59K;

    public XR9Xco(ANa7XE aNa7XE, ANa7XE aNa7XE2) {
        this.aXYSYCVY = aNa7XE;
        this.eLbhX59K = aNa7XE2;
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int aXYSYCVY(fxz8mb.LNd998w lNd998w) {
        return RangesKt.coerceAtLeast(this.aXYSYCVY.aXYSYCVY(lNd998w) - this.eLbhX59K.aXYSYCVY(lNd998w), 0);
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int eLbhX59K(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r) {
        return RangesKt.coerceAtLeast(this.aXYSYCVY.eLbhX59K(lNd998w, aXWzg4r) - this.eLbhX59K.eLbhX59K(lNd998w, aXWzg4r), 0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof XR9Xco)) {
            return false;
        }
        XR9Xco xR9Xco = (XR9Xco) obj;
        return Intrinsics.areEqual(xR9Xco.aXYSYCVY, this.aXYSYCVY) && Intrinsics.areEqual(xR9Xco.eLbhX59K, this.eLbhX59K);
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int eszJ2B0a(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r) {
        return RangesKt.coerceAtLeast(this.aXYSYCVY.eszJ2B0a(lNd998w, aXWzg4r) - this.eLbhX59K.eszJ2B0a(lNd998w, aXWzg4r), 0);
    }

    public int hashCode() {
        return (this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return '(' + this.aXYSYCVY + " - " + this.eLbhX59K + ')';
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int zDWsfFRp(fxz8mb.LNd998w lNd998w) {
        return RangesKt.coerceAtLeast(this.aXYSYCVY.zDWsfFRp(lNd998w) - this.eLbhX59K.zDWsfFRp(lNd998w), 0);
    }
}
