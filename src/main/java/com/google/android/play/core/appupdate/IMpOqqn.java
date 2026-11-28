package com.google.android.play.core.appupdate;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class IMpOqqn extends LNd998w.MY3jR {
    public boolean aXYSYCVY;
    public byte eLbhX59K;
    public int eszJ2B0a;

    @Override // com.google.android.play.core.appupdate.LNd998w.MY3jR
    public final LNd998w.MY3jR aXYSYCVY(boolean z10) {
        this.aXYSYCVY = z10;
        this.eLbhX59K = (byte) (this.eLbhX59K | 2);
        return this;
    }

    public final LNd998w.MY3jR eLbhX59K(int i10) {
        this.eszJ2B0a = i10;
        this.eLbhX59K = (byte) (this.eLbhX59K | 1);
        return this;
    }

    @Override // com.google.android.play.core.appupdate.LNd998w.MY3jR
    public final LNd998w eszJ2B0a() {
        if (this.eLbhX59K == 3) {
            return new AliKj1I(this.eszJ2B0a, this.aXYSYCVY, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.eLbhX59K & 1) == 0) {
            sb2.append(" appUpdateType");
        }
        if ((this.eLbhX59K & 2) == 0) {
            sb2.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
