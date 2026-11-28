package bdf11f7;

import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class Lx1jI extends W7Cnq5 {
    public final PointF rjljd6i;

    public Lx1jI(List list) {
        super(list);
        this.rjljd6i = new PointF();
    }

    @Override // bdf11f7.MY3jR
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public PointF zPJpxWz(j87p84j.MY3jR mY3jR, float f10, float f11, float f12) {
        Object obj;
        PointF pointF;
        Object obj2 = mY3jR.aXYSYCVY;
        if (obj2 == null || (obj = mY3jR.eLbhX59K) == null) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        PointF pointF2 = (PointF) obj2;
        PointF pointF3 = (PointF) obj;
        j87p84j.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 != null && (pointF = (PointF) rfq3aa8.aXYSYCVY(mY3jR.dUI84, mY3jR.oZ7qYn.floatValue(), pointF2, pointF3, f10, ivfTYNl(), osx7Pl0E())) != null) {
            return pointF;
        }
        PointF pointF4 = this.rjljd6i;
        float f13 = pointF2.x;
        float f14 = f13 + (f11 * (pointF3.x - f13));
        float f15 = pointF2.y;
        pointF4.set(f14, f15 + (f12 * (pointF3.y - f15)));
        return this.rjljd6i;
    }

    @Override // bdf11f7.MY3jR
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public PointF rjljd6i(j87p84j.MY3jR mY3jR, float f10) {
        return zPJpxWz(mY3jR, f10, f10, f10);
    }
}
