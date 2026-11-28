package bdf11f7;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Bv3FS extends W7Cnq5 {
    public final j87p84j.LNd998w rjljd6i;

    public Bv3FS(List list) {
        super(list);
        this.rjljd6i = new j87p84j.LNd998w();
    }

    @Override // bdf11f7.MY3jR
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public j87p84j.LNd998w rjljd6i(j87p84j.MY3jR mY3jR, float f10) {
        Object obj;
        float f11;
        Object obj2 = mY3jR.aXYSYCVY;
        if (obj2 == null || (obj = mY3jR.eLbhX59K) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        j87p84j.LNd998w lNd998w = (j87p84j.LNd998w) obj2;
        j87p84j.LNd998w lNd998w2 = (j87p84j.LNd998w) obj;
        j87p84j.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 != null) {
            f11 = f10;
            j87p84j.LNd998w lNd998w3 = (j87p84j.LNd998w) rfq3aa8.aXYSYCVY(mY3jR.dUI84, mY3jR.oZ7qYn.floatValue(), lNd998w, lNd998w2, f11, ivfTYNl(), osx7Pl0E());
            if (lNd998w3 != null) {
                return lNd998w3;
            }
        } else {
            f11 = f10;
        }
        this.rjljd6i.zDWsfFRp(j05nfv3.Lx1jI.rjljd6i(lNd998w.aXYSYCVY(), lNd998w2.aXYSYCVY(), f11), j05nfv3.Lx1jI.rjljd6i(lNd998w.eLbhX59K(), lNd998w2.eLbhX59K(), f11));
        return this.rjljd6i;
    }
}
