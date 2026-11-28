package androidx.compose.material;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class UvR31Td implements GJpNs6 {
    public final float eszJ2B0a;

    public /* synthetic */ UvR31Td(float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof UvR31Td) && fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, ((UvR31Td) obj).eszJ2B0a);
    }

    @Override // androidx.compose.material.GJpNs6
    public float eszJ2B0a(fxz8mb.LNd998w lNd998w, float f10, float f11) {
        return f10 + (lNd998w.wsnPLH(this.eszJ2B0a) * Math.signum(f11 - f10));
    }

    public int hashCode() {
        return fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a);
    }

    public String toString() {
        return "FixedThreshold(offset=" + ((Object) fxz8mb.GU39Hcg.yxejkub(this.eszJ2B0a)) + ')';
    }

    public UvR31Td(float f10) {
        this.eszJ2B0a = f10;
    }
}
