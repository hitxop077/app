package bdf11f7;

import android.graphics.Path;
import android.graphics.PointF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class HicDZW extends j87p84j.MY3jR {
    public final j87p84j.MY3jR jAM6dcNA;
    public Path rJCQt16;

    public HicDZW(com.airbnb.lottie.HicDZW hicDZW, j87p84j.MY3jR mY3jR) {
        super(hicDZW, (PointF) mY3jR.aXYSYCVY, (PointF) mY3jR.eLbhX59K, mY3jR.zDWsfFRp, mY3jR.ivfTYNl, mY3jR.osx7Pl0E, mY3jR.dUI84, mY3jR.oZ7qYn);
        this.jAM6dcNA = mY3jR;
        zPJpxWz();
    }

    public Path qLLw0g() {
        return this.rJCQt16;
    }

    public void zPJpxWz() {
        Object obj;
        Object obj2;
        Object obj3 = this.eLbhX59K;
        boolean z10 = (obj3 == null || (obj2 = this.aXYSYCVY) == null || !((PointF) obj2).equals(((PointF) obj3).x, ((PointF) obj3).y)) ? false : true;
        Object obj4 = this.aXYSYCVY;
        if (obj4 == null || (obj = this.eLbhX59K) == null || z10) {
            return;
        }
        j87p84j.MY3jR mY3jR = this.jAM6dcNA;
        this.rJCQt16 = j05nfv3.Bv3FS.zDWsfFRp((PointF) obj4, (PointF) obj, mY3jR.yxejkub, mY3jR.mTWLV);
    }
}
