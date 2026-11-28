package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class CuakH3s9 implements Q5YIo {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final float zDWsfFRp;

    public /* synthetic */ CuakH3s9(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    @Override // androidx.compose.foundation.layout.Q5YIo
    public float aXYSYCVY() {
        return this.zDWsfFRp;
    }

    @Override // androidx.compose.foundation.layout.Q5YIo
    public float eLbhX59K(fxz8mb.AXWzg4r aXWzg4r) {
        return aXWzg4r == fxz8mb.AXWzg4r.Ltr ? this.eLbhX59K : this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CuakH3s9)) {
            return false;
        }
        CuakH3s9 cuakH3s9 = (CuakH3s9) obj;
        return fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, cuakH3s9.eszJ2B0a) && fxz8mb.GU39Hcg.uTIfLNK0(this.aXYSYCVY, cuakH3s9.aXYSYCVY) && fxz8mb.GU39Hcg.uTIfLNK0(this.eLbhX59K, cuakH3s9.eLbhX59K) && fxz8mb.GU39Hcg.uTIfLNK0(this.zDWsfFRp, cuakH3s9.zDWsfFRp);
    }

    @Override // androidx.compose.foundation.layout.Q5YIo
    public float eszJ2B0a(fxz8mb.AXWzg4r aXWzg4r) {
        return aXWzg4r == fxz8mb.AXWzg4r.Ltr ? this.eszJ2B0a : this.eLbhX59K;
    }

    public int hashCode() {
        return (((((fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.aXYSYCVY)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.eLbhX59K)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.zDWsfFRp);
    }

    public String toString() {
        return "PaddingValues(start=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.eszJ2B0a)) + ", top=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.aXYSYCVY)) + ", end=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.eLbhX59K)) + ", bottom=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.zDWsfFRp)) + ')';
    }

    @Override // androidx.compose.foundation.layout.Q5YIo
    public float zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public CuakH3s9(float f10, float f11, float f12, float f13) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f11 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f12 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f13 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
    }
}
