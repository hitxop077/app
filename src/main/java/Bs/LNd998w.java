package Bs;

import java.math.BigInteger;
import wt.HicDZW;

/* JADX INFO: loaded from: classes5.dex */
public class LNd998w implements XbU7b {
    public final N1vNRFSd aXYSYCVY;
    public final MY3jR eszJ2B0a;

    public LNd998w(MY3jR mY3jR, N1vNRFSd n1vNRFSd) {
        this.eszJ2B0a = mY3jR;
        this.aXYSYCVY = n1vNRFSd;
    }

    @Override // Bs.MY3jR
    public BigInteger aXYSYCVY() {
        return this.eszJ2B0a.aXYSYCVY();
    }

    @Override // Bs.XbU7b
    public N1vNRFSd eLbhX59K() {
        return this.aXYSYCVY;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LNd998w)) {
            return false;
        }
        LNd998w lNd998w = (LNd998w) obj;
        return this.eszJ2B0a.equals(lNd998w.eszJ2B0a) && this.aXYSYCVY.equals(lNd998w.aXYSYCVY);
    }

    @Override // Bs.MY3jR
    public int eszJ2B0a() {
        return this.eszJ2B0a.eszJ2B0a() * this.aXYSYCVY.aXYSYCVY();
    }

    public int hashCode() {
        return this.eszJ2B0a.hashCode() ^ HicDZW.eLbhX59K(this.aXYSYCVY.hashCode(), 16);
    }
}
