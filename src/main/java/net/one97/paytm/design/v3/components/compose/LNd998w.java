package net.one97.paytm.design.v3.components.compose;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public final class LNd998w {
    public final float aXYSYCVY;
    public final float eLbhX59K;
    public final float eszJ2B0a;
    public final float zDWsfFRp;

    public /* synthetic */ LNd998w(float f10, float f11, float f12, float f13, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10, f11, f12, f13);
    }

    public final float aXYSYCVY() {
        return this.eLbhX59K;
    }

    public final float eLbhX59K() {
        return this.eszJ2B0a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, lNd998w.eszJ2B0a) && fxz8mb.GU39Hcg.uTIfLNK0(this.aXYSYCVY, lNd998w.aXYSYCVY) && fxz8mb.GU39Hcg.uTIfLNK0(this.eLbhX59K, lNd998w.eLbhX59K) && fxz8mb.GU39Hcg.uTIfLNK0(this.zDWsfFRp, lNd998w.zDWsfFRp);
    }

    public final float eszJ2B0a() {
        return this.zDWsfFRp;
    }

    public int hashCode() {
        return (((((fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.aXYSYCVY)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.eLbhX59K)) * 31) + fxz8mb.GU39Hcg.uYRSwDm(this.zDWsfFRp);
    }

    public String toString() {
        return "ChipPadding(start=" + fxz8mb.GU39Hcg.yxejkub(this.eszJ2B0a) + ", top=" + fxz8mb.GU39Hcg.yxejkub(this.aXYSYCVY) + ", end=" + fxz8mb.GU39Hcg.yxejkub(this.eLbhX59K) + ", bottom=" + fxz8mb.GU39Hcg.yxejkub(this.zDWsfFRp) + ")";
    }

    public final float zDWsfFRp() {
        return this.aXYSYCVY;
    }

    public LNd998w(float f10, float f11, float f12, float f13) {
        this.eszJ2B0a = f10;
        this.aXYSYCVY = f11;
        this.eLbhX59K = f12;
        this.zDWsfFRp = f13;
    }
}
