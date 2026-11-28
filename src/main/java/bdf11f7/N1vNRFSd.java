package bdf11f7;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class N1vNRFSd extends W7Cnq5 {
    public final gvghbx0k.LNd998w rjljd6i;

    public N1vNRFSd(List list) {
        super(list);
        int iMax = 0;
        for (int i10 = 0; i10 < list.size(); i10++) {
            gvghbx0k.LNd998w lNd998w = (gvghbx0k.LNd998w) ((j87p84j.MY3jR) list.get(i10)).aXYSYCVY;
            if (lNd998w != null) {
                iMax = Math.max(iMax, lNd998w.osx7Pl0E());
            }
        }
        this.rjljd6i = new gvghbx0k.LNd998w(new float[iMax], new int[iMax]);
    }

    @Override // bdf11f7.MY3jR
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public gvghbx0k.LNd998w rjljd6i(j87p84j.MY3jR mY3jR, float f10) {
        this.rjljd6i.dUI84((gvghbx0k.LNd998w) mY3jR.aXYSYCVY, (gvghbx0k.LNd998w) mY3jR.eLbhX59K, f10);
        return this.rjljd6i;
    }
}
