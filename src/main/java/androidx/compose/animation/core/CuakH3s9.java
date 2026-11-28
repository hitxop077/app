package androidx.compose.animation.core;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CuakH3s9 implements EY5bX {
    public final float aXYSYCVY;
    public final Object eLbhX59K;
    public final float eszJ2B0a;

    public CuakH3s9(float f10, float f11, Object obj) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = obj;
    }

    public final float dUI84() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (obj instanceof CuakH3s9) {
            CuakH3s9 cuakH3s9 = (CuakH3s9) obj;
            if (cuakH3s9.eszJ2B0a == this.eszJ2B0a && cuakH3s9.aXYSYCVY == this.aXYSYCVY && Intrinsics.areEqual(cuakH3s9.eLbhX59K, this.eLbhX59K)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        Object obj = this.eLbhX59K;
        return ((((obj != null ? obj.hashCode() : 0) * 31) + Float.hashCode(this.eszJ2B0a)) * 31) + Float.hashCode(this.aXYSYCVY);
    }

    public final Object oZ7qYn() {
        return this.eLbhX59K;
    }

    public final float osx7Pl0E() {
        return this.eszJ2B0a;
    }

    @Override // androidx.compose.animation.core.HicDZW
    /* JADX INFO: renamed from: rjljd6i, reason: merged with bridge method [inline-methods] */
    public HUx1xD eszJ2B0a(Wg91SLQ wg91SLQ) {
        return new HUx1xD(this.eszJ2B0a, this.aXYSYCVY, JQAVH.aXYSYCVY(wg91SLQ, this.eLbhX59K));
    }

    public /* synthetic */ CuakH3s9(float f10, float f11, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 1.0f : f10, (i10 & 2) != 0 ? 1500.0f : f11, (i10 & 4) != 0 ? null : obj);
    }
}
