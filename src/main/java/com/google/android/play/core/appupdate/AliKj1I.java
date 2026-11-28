package com.google.android.play.core.appupdate;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AliKj1I extends LNd998w {
    public final boolean aXYSYCVY;
    public final int eszJ2B0a;

    public /* synthetic */ AliKj1I(int i10, boolean z10, PGzD6265 pGzD6265) {
        this.eszJ2B0a = i10;
        this.aXYSYCVY = z10;
    }

    @Override // com.google.android.play.core.appupdate.LNd998w
    public final int aXYSYCVY() {
        return this.eszJ2B0a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof LNd998w) {
            LNd998w lNd998w = (LNd998w) obj;
            if (this.eszJ2B0a == lNd998w.aXYSYCVY() && this.aXYSYCVY == lNd998w.eszJ2B0a()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.google.android.play.core.appupdate.LNd998w
    public final boolean eszJ2B0a() {
        return this.aXYSYCVY;
    }

    public final int hashCode() {
        return ((this.eszJ2B0a ^ 1000003) * 1000003) ^ (true != this.aXYSYCVY ? 1237 : 1231);
    }

    public final String toString() {
        return "AppUpdateOptions{appUpdateType=" + this.eszJ2B0a + ", allowAssetPackDeletion=" + this.aXYSYCVY + "}";
    }
}
