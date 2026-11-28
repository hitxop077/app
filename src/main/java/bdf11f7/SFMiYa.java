package bdf11f7;

import android.graphics.PointF;
import java.util.Collections;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public class SFMiYa extends MY3jR {
    public final MY3jR q1ORKN;
    public final MY3jR qLLw0g;
    public final PointF rjljd6i;
    public j87p84j.RFQ3AA8 uTIfLNK0;
    public j87p84j.RFQ3AA8 uYRSwDm;
    public final PointF zPJpxWz;

    public SFMiYa(MY3jR mY3jR, MY3jR mY3jR2) {
        super(Collections.EMPTY_LIST);
        this.rjljd6i = new PointF();
        this.zPJpxWz = new PointF();
        this.qLLw0g = mY3jR;
        this.q1ORKN = mY3jR2;
        uYRSwDm(osx7Pl0E());
    }

    @Override // bdf11f7.MY3jR
    /* JADX INFO: renamed from: jAM6dcNA, reason: merged with bridge method [inline-methods] */
    public PointF rjljd6i(j87p84j.MY3jR mY3jR, float f10) {
        Float f11;
        j87p84j.MY3jR mY3jRAXYSYCVY;
        j87p84j.MY3jR mY3jRAXYSYCVY2;
        Float f12 = null;
        if (this.uTIfLNK0 == null || (mY3jRAXYSYCVY2 = this.qLLw0g.aXYSYCVY()) == null) {
            f11 = null;
        } else {
            Float f13 = mY3jRAXYSYCVY2.oZ7qYn;
            j87p84j.RFQ3AA8 rfq3aa8 = this.uTIfLNK0;
            float f14 = mY3jRAXYSYCVY2.dUI84;
            f11 = (Float) rfq3aa8.aXYSYCVY(f14, f13 == null ? f14 : f13.floatValue(), (Float) mY3jRAXYSYCVY2.aXYSYCVY, (Float) mY3jRAXYSYCVY2.eLbhX59K, this.qLLw0g.zDWsfFRp(), this.qLLw0g.ivfTYNl(), this.qLLw0g.osx7Pl0E());
        }
        if (this.uYRSwDm != null && (mY3jRAXYSYCVY = this.q1ORKN.aXYSYCVY()) != null) {
            Float f15 = mY3jRAXYSYCVY.oZ7qYn;
            j87p84j.RFQ3AA8 rfq3aa9 = this.uYRSwDm;
            float f16 = mY3jRAXYSYCVY.dUI84;
            f12 = (Float) rfq3aa9.aXYSYCVY(f16, f15 == null ? f16 : f15.floatValue(), (Float) mY3jRAXYSYCVY.aXYSYCVY, (Float) mY3jRAXYSYCVY.eLbhX59K, this.q1ORKN.zDWsfFRp(), this.q1ORKN.ivfTYNl(), this.q1ORKN.osx7Pl0E());
        }
        if (f11 == null) {
            this.zPJpxWz.set(this.rjljd6i.x, 0.0f);
        } else {
            this.zPJpxWz.set(f11.floatValue(), 0.0f);
        }
        if (f12 == null) {
            PointF pointF = this.zPJpxWz;
            pointF.set(pointF.x, this.rjljd6i.y);
        } else {
            PointF pointF2 = this.zPJpxWz;
            pointF2.set(pointF2.x, f12.floatValue());
        }
        return this.zPJpxWz;
    }

    public void oyaOvpOs(j87p84j.RFQ3AA8 rfq3aa8) {
        j87p84j.RFQ3AA8 rfq3aa9 = this.uYRSwDm;
        if (rfq3aa9 != null) {
            rfq3aa9.eLbhX59K(null);
        }
        this.uYRSwDm = rfq3aa8;
        if (rfq3aa8 != null) {
            rfq3aa8.eLbhX59K(this);
        }
    }

    @Override // bdf11f7.MY3jR
    /* JADX INFO: renamed from: rJCQt16, reason: merged with bridge method [inline-methods] */
    public PointF oZ7qYn() {
        return rjljd6i(null, 0.0f);
    }

    public void rtsRj(j87p84j.RFQ3AA8 rfq3aa8) {
        j87p84j.RFQ3AA8 rfq3aa9 = this.uTIfLNK0;
        if (rfq3aa9 != null) {
            rfq3aa9.eLbhX59K(null);
        }
        this.uTIfLNK0 = rfq3aa8;
        if (rfq3aa8 != null) {
            rfq3aa8.eLbhX59K(this);
        }
    }

    @Override // bdf11f7.MY3jR
    public void uYRSwDm(float f10) {
        this.qLLw0g.uYRSwDm(f10);
        this.q1ORKN.uYRSwDm(f10);
        this.rjljd6i.set(((Float) this.qLLw0g.oZ7qYn()).floatValue(), ((Float) this.q1ORKN.oZ7qYn()).floatValue());
        for (int i10 = 0; i10 < this.eszJ2B0a.size(); i10++) {
            ((MY3jR.AAnYcst) this.eszJ2B0a.get(i10)).osx7Pl0E();
        }
    }
}
