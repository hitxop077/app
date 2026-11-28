package androidx.compose.foundation.layout;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public final class RkdvoZ implements ANa7XE {
    public final int aXYSYCVY;
    public final int eLbhX59K;
    public final int ivfTYNl;
    public final int zDWsfFRp;

    public RkdvoZ(int i10, int i11, int i12, int i13) {
        this.aXYSYCVY = i10;
        this.eLbhX59K = i11;
        this.zDWsfFRp = i12;
        this.ivfTYNl = i13;
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int aXYSYCVY(fxz8mb.LNd998w lNd998w) {
        return this.eLbhX59K;
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int eLbhX59K(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r) {
        return this.zDWsfFRp;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RkdvoZ)) {
            return false;
        }
        RkdvoZ rkdvoZ = (RkdvoZ) obj;
        return this.aXYSYCVY == rkdvoZ.aXYSYCVY && this.eLbhX59K == rkdvoZ.eLbhX59K && this.zDWsfFRp == rkdvoZ.zDWsfFRp && this.ivfTYNl == rkdvoZ.ivfTYNl;
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int eszJ2B0a(fxz8mb.LNd998w lNd998w, fxz8mb.AXWzg4r aXWzg4r) {
        return this.aXYSYCVY;
    }

    public int hashCode() {
        return (((((this.aXYSYCVY * 31) + this.eLbhX59K) * 31) + this.zDWsfFRp) * 31) + this.ivfTYNl;
    }

    public String toString() {
        return "Insets(left=" + this.aXYSYCVY + ", top=" + this.eLbhX59K + ", right=" + this.zDWsfFRp + ", bottom=" + this.ivfTYNl + ')';
    }

    @Override // androidx.compose.foundation.layout.ANa7XE
    public int zDWsfFRp(fxz8mb.LNd998w lNd998w) {
        return this.ivfTYNl;
    }
}
