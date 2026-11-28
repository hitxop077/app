package bdf11f7;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class AAnYcst extends W7Cnq5 {
    public AAnYcst(List list) {
        super(list);
    }

    public int jAM6dcNA(j87p84j.MY3jR mY3jR, float f10) {
        float f11;
        Float f12;
        if (mY3jR.aXYSYCVY == null || mY3jR.eLbhX59K == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        j87p84j.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 == null || (f12 = mY3jR.oZ7qYn) == null) {
            f11 = f10;
        } else {
            f11 = f10;
            Integer num = (Integer) rfq3aa8.aXYSYCVY(mY3jR.dUI84, f12.floatValue(), (Integer) mY3jR.aXYSYCVY, (Integer) mY3jR.eLbhX59K, f11, ivfTYNl(), osx7Pl0E());
            if (num != null) {
                return num.intValue();
            }
        }
        return j05nfv3.LNd998w.eLbhX59K(j05nfv3.Lx1jI.aXYSYCVY(f11, 0.0f, 1.0f), ((Integer) mY3jR.aXYSYCVY).intValue(), ((Integer) mY3jR.eLbhX59K).intValue());
    }

    public int rJCQt16() {
        return jAM6dcNA(aXYSYCVY(), zDWsfFRp());
    }

    @Override // bdf11f7.MY3jR
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public Integer rjljd6i(j87p84j.MY3jR mY3jR, float f10) {
        return Integer.valueOf(jAM6dcNA(mY3jR, f10));
    }
}
