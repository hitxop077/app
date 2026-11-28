package bdf11f7;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class LNd998w extends W7Cnq5 {
    public LNd998w(List list) {
        super(list);
    }

    public float jAM6dcNA(j87p84j.MY3jR mY3jR, float f10) {
        float f11;
        if (mY3jR.aXYSYCVY == null || mY3jR.eLbhX59K == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        j87p84j.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 != null) {
            f11 = f10;
            Float f12 = (Float) rfq3aa8.aXYSYCVY(mY3jR.dUI84, mY3jR.oZ7qYn.floatValue(), (Float) mY3jR.aXYSYCVY, (Float) mY3jR.eLbhX59K, f11, ivfTYNl(), osx7Pl0E());
            if (f12 != null) {
                return f12.floatValue();
            }
        } else {
            f11 = f10;
        }
        return j05nfv3.Lx1jI.rjljd6i(mY3jR.dUI84(), mY3jR.zDWsfFRp(), f11);
    }

    public float rJCQt16() {
        return jAM6dcNA(aXYSYCVY(), zDWsfFRp());
    }

    @Override // bdf11f7.MY3jR
    /* JADX INFO: renamed from: rtsRj, reason: merged with bridge method [inline-methods] */
    public Float rjljd6i(j87p84j.MY3jR mY3jR, float f10) {
        return Float.valueOf(jAM6dcNA(mY3jR, f10));
    }
}
