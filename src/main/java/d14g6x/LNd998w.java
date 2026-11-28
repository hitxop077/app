package d14g6x;

import java.security.MessageDigest;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public final class LNd998w implements wtq3v5k.XbU7b {
    public final wtq3v5k.XbU7b aXYSYCVY;
    public final wtq3v5k.XbU7b eLbhX59K;

    public LNd998w(wtq3v5k.XbU7b xbU7b, wtq3v5k.XbU7b xbU7b2) {
        this.aXYSYCVY = xbU7b;
        this.eLbhX59K = xbU7b2;
    }

    @Override // wtq3v5k.XbU7b
    public void aXYSYCVY(MessageDigest messageDigest) {
        this.aXYSYCVY.aXYSYCVY(messageDigest);
        this.eLbhX59K.aXYSYCVY(messageDigest);
    }

    @Override // wtq3v5k.XbU7b
    public boolean equals(Object obj) {
        if (obj instanceof LNd998w) {
            LNd998w lNd998w = (LNd998w) obj;
            if (this.aXYSYCVY.equals(lNd998w.aXYSYCVY) && this.eLbhX59K.equals(lNd998w.eLbhX59K)) {
                return true;
            }
        }
        return false;
    }

    @Override // wtq3v5k.XbU7b
    public int hashCode() {
        return (this.aXYSYCVY.hashCode() * 31) + this.eLbhX59K.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.aXYSYCVY + ", signature=" + this.eLbhX59K + '}';
    }
}
