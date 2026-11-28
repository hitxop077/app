package androidx.compose.material3;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class FjjWA4N {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;

    public /* synthetic */ FjjWA4N(float f10, float f11, float f12, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12);
    }

    public final float aXYSYCVY() {
        return fxz8mb.GU39Hcg.qLLw0g(this.eszJ2B0a + this.aXYSYCVY);
    }

    public final float eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FjjWA4N)) {
            return false;
        }
        FjjWA4N fjjWA4N = (FjjWA4N) obj;
        return fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, fjjWA4N.eszJ2B0a) && fxz8mb.GU39Hcg.uTIfLNK0(this.aXYSYCVY, fjjWA4N.aXYSYCVY) && fxz8mb.GU39Hcg.uTIfLNK0(this.eLbhX59K, fjjWA4N.eLbhX59K);
    }

    public final float eszJ2B0a() {
        return this.eszJ2B0a;
    }

    public int hashCode() {
        return (((fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.aXYSYCVY)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.eLbhX59K);
    }

    public String toString() {
        return "TabPosition(left=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.eszJ2B0a)) + ", right=" + ((Object) fxz8mb.GU39Hcg.yxejkub(aXYSYCVY())) + ", width=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.aXYSYCVY)) + ", contentWidth=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.eLbhX59K)) + ')';
    }

    public FjjWA4N(float f10, float f11, float f12) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
    }
}
