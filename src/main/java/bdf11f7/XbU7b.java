package bdf11f7;

import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class XbU7b extends W7Cnq5 {
    public XbU7b(List list) {
        super(list);
    }

    public int jAM6dcNA(j87p84j.MY3jR mY3jR, float f10) {
        float f11;
        if (mY3jR.aXYSYCVY == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        int iOZ7qYn = mY3jR.eLbhX59K == null ? mY3jR.oZ7qYn() : mY3jR.ivfTYNl();
        j87p84j.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 != null) {
            f11 = f10;
            Integer num = (Integer) rfq3aa8.aXYSYCVY(mY3jR.dUI84, mY3jR.oZ7qYn.floatValue(), (Integer) mY3jR.aXYSYCVY, Integer.valueOf(iOZ7qYn), f11, ivfTYNl(), osx7Pl0E());
            if (num != null) {
                return num.intValue();
            }
        } else {
            f11 = f10;
        }
        return j05nfv3.Lx1jI.zPJpxWz(mY3jR.oZ7qYn(), iOZ7qYn, f11);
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
