package androidx.compose.foundation.layout;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LksRT6 implements ANa7XE {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float ivfTYNl;
    public final float zDWsfFRp;

    public /* synthetic */ LksRT6(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int aXYSYCVY(fxz8mb.LNd998w lNd998w) {
        return lNd998w.e0iijGfH(this.eLbhX59K);
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int eLbhX59K(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r) {
        return lNd998w.e0iijGfH(this.zDWsfFRp);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LksRT6)) {
            return false;
        }
        LksRT6 lksRT6 = (LksRT6) obj;
        return fxz8mb.GU39Hcg.uTIfLNK0(this.aXYSYCVY, lksRT6.aXYSYCVY) && fxz8mb.GU39Hcg.uTIfLNK0(this.eLbhX59K, lksRT6.eLbhX59K) && fxz8mb.GU39Hcg.uTIfLNK0(this.zDWsfFRp, lksRT6.zDWsfFRp) && fxz8mb.GU39Hcg.uTIfLNK0(this.ivfTYNl, lksRT6.ivfTYNl);
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int eszJ2B0a(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r) {
        return lNd998w.e0iijGfH(this.aXYSYCVY);
    }

    public int hashCode() {
        return (((((fxz8mb.GU39Hcg.uYRSwDm(this.aXYSYCVY) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.eLbhX59K)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.zDWsfFRp)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.ivfTYNl);
    }

    public String toString() {
        return "Insets(left=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.aXYSYCVY)) + ", top=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.eLbhX59K)) + ", right=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.zDWsfFRp)) + ", bottom=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.ivfTYNl)) + ')';
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int zDWsfFRp(fxz8mb.LNd998w lNd998w) {
        return lNd998w.e0iijGfH(this.ivfTYNl);
    }

    public LksRT6(float f10, float f11, float f12, float f13) {
        this.aXYSYCVY = f10;
        this.eLbhX59K = f11;
        this.zDWsfFRp = f12;
        this.ivfTYNl = f13;
    }
}
