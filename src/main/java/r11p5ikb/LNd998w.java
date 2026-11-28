package r11p5ikb;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class LNd998w implements AAnYcst {
    public final float eszJ2B0a;

    public /* synthetic */ LNd998w(float f10, DefaultConstructorMarker defaultConstructorMarker) {
        this(f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof LNd998w) && fxz8mb.GU39Hcg.uTIfLNK0(this.eszJ2B0a, ((LNd998w) obj).eszJ2B0a);
    }

    @Override // r11p5ikb.AAnYcst
    public float eszJ2B0a(long j10, fxz8mb.LNd998w lNd998w) {
        return lNd998w.wsnPLH(this.eszJ2B0a);
    }

    public int hashCode() {
        return fxz8mb.GU39Hcg.uYRSwDm(this.eszJ2B0a);
    }

    public String toString() {
        return "CornerSize(size = " + this.eszJ2B0a + ".dp)";
    }

    public LNd998w(float f10) {
        this.eszJ2B0a = f10;
    }
}
