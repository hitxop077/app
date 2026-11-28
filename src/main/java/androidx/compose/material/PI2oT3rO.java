package androidx.compose.material;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class PI2oT3rO {
    public final Object aXYSYCVY;
    public final float eLbhX59K;
    public final Object eszJ2B0a;

    public PI2oT3rO(Object obj, Object obj2, float f10) {
        this.eszJ2B0a = obj;
        this.aXYSYCVY = obj2;
        this.eLbhX59K = f10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PI2oT3rO)) {
            return false;
        }
        PI2oT3rO pI2oT3rO = (PI2oT3rO) obj;
        return Intrinsics.areEqual(this.eszJ2B0a, pI2oT3rO.eszJ2B0a) && Intrinsics.areEqual(this.aXYSYCVY, pI2oT3rO.aXYSYCVY) && this.eLbhX59K == pI2oT3rO.eLbhX59K;
    }

    public final Object eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        Object obj = this.eszJ2B0a;
        int iHashCode = (obj != null ? obj.hashCode() : 0) * 31;
        Object obj2 = this.aXYSYCVY;
        return ((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + Float.hashCode(this.eLbhX59K);
    }

    public String toString() {
        return "SwipeProgress(from=" + this.eszJ2B0a + ", to=" + this.aXYSYCVY + ", fraction=" + this.eLbhX59K + ')';
    }
}
