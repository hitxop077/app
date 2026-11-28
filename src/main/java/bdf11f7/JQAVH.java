package bdf11f7;

import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class JQAVH extends W7Cnq5 {
    public final PathMeasure q1ORKN;
    public final float[] qLLw0g;
    public final PointF rjljd6i;
    public HicDZW uTIfLNK0;
    public final float[] zPJpxWz;

    public JQAVH(List list) {
        super(list);
        this.rjljd6i = new PointF();
        this.zPJpxWz = new float[2];
        this.qLLw0g = new float[2];
        this.q1ORKN = new PathMeasure();
    }

    @Override // bdf11f7.MY3jR
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public PointF rjljd6i(j87p84j.MY3jR mY3jR, float f10) {
        float f11;
        HicDZW hicDZW = (HicDZW) mY3jR;
        Path pathQLLw0g = hicDZW.qLLw0g();
        j87p84j.RFQ3AA8 rfq3aa8 = this.ivfTYNl;
        if (rfq3aa8 == null || mY3jR.oZ7qYn == null) {
            f11 = f10;
        } else {
            f11 = f10;
            PointF pointF = (PointF) rfq3aa8.aXYSYCVY(hicDZW.dUI84, hicDZW.oZ7qYn.floatValue(), (PointF) hicDZW.aXYSYCVY, (PointF) hicDZW.eLbhX59K, ivfTYNl(), f11, osx7Pl0E());
            if (pointF != null) {
                return pointF;
            }
        }
        if (pathQLLw0g == null) {
            return (PointF) mY3jR.aXYSYCVY;
        }
        if (this.uTIfLNK0 != hicDZW) {
            this.q1ORKN.setPath(pathQLLw0g, false);
            this.uTIfLNK0 = hicDZW;
        }
        float length = this.q1ORKN.getLength();
        float f12 = f11 * length;
        this.q1ORKN.getPosTan(f12, this.zPJpxWz, this.qLLw0g);
        PointF pointF2 = this.rjljd6i;
        float[] fArr = this.zPJpxWz;
        pointF2.set(fArr[0], fArr[1]);
        if (f12 < 0.0f) {
            PointF pointF3 = this.rjljd6i;
            float[] fArr2 = this.qLLw0g;
            pointF3.offset(fArr2[0] * f12, fArr2[1] * f12);
        } else if (f12 > length) {
            PointF pointF4 = this.rjljd6i;
            float[] fArr3 = this.qLLw0g;
            float f13 = f12 - length;
            pointF4.offset(fArr3[0] * f13, fArr3[1] * f13);
        }
        return this.rjljd6i;
    }
}
