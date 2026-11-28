package f3xyot;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import com.airbnb.lottie.FsJiNjAN;
import com.airbnb.lottie.QChIE25g;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class U080F implements bdf11f7.MY3jR.AAnYcst, Lx1jI, VVpVRy {
    public final bdf11f7.MY3jR dUI84;
    public final String eLbhX59K;
    public final QChIE25g ivfTYNl;
    public final bdf11f7.MY3jR oZ7qYn;
    public final bdf11f7.MY3jR osx7Pl0E;
    public boolean qLLw0g;
    public final boolean zDWsfFRp;
    public final Path eszJ2B0a = new Path();
    public final RectF aXYSYCVY = new RectF();
    public final AAnYcst rjljd6i = new AAnYcst();
    public bdf11f7.MY3jR zPJpxWz = null;

    public U080F(QChIE25g qChIE25g, qj7xas.AAnYcst aAnYcst, gvghbx0k.Bv3FS bv3FS) {
        this.eLbhX59K = bv3FS.eLbhX59K();
        this.zDWsfFRp = bv3FS.osx7Pl0E();
        this.ivfTYNl = qChIE25g;
        bdf11f7.MY3jR mY3jREszJ2B0a = bv3FS.zDWsfFRp().eszJ2B0a();
        this.osx7Pl0E = mY3jREszJ2B0a;
        bdf11f7.MY3jR mY3jREszJ2B0a2 = bv3FS.ivfTYNl().eszJ2B0a();
        this.dUI84 = mY3jREszJ2B0a2;
        bdf11f7.LNd998w lNd998wEszJ2B0a = bv3FS.aXYSYCVY().eszJ2B0a();
        this.oZ7qYn = lNd998wEszJ2B0a;
        aAnYcst.rjljd6i(mY3jREszJ2B0a);
        aAnYcst.rjljd6i(mY3jREszJ2B0a2);
        aAnYcst.rjljd6i(lNd998wEszJ2B0a);
        mY3jREszJ2B0a.eszJ2B0a(this);
        mY3jREszJ2B0a2.eszJ2B0a(this);
        lNd998wEszJ2B0a.eszJ2B0a(this);
    }

    private void zDWsfFRp() {
        this.qLLw0g = false;
        this.ivfTYNl.invalidateSelf();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0025  */
    /* JADX WARN: Code duplicated, block: B:12:0x0029  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[SYNTHETIC] */
    @Override // f3xyot.RFQ3AA8
    public void dUI84(List list, List list2) {
        for (int i10 = 0; i10 < list.size(); i10++) {
            RFQ3AA8 rfq3aa8 = (RFQ3AA8) list.get(i10);
            if (rfq3aa8 instanceof JmXmcSi) {
                JmXmcSi jmXmcSi = (JmXmcSi) rfq3aa8;
                if (jmXmcSi.zPJpxWz() == gvghbx0k.AXWzg4r.MY3jR.SIMULTANEOUSLY) {
                    this.rjljd6i.eszJ2B0a(jmXmcSi);
                    jmXmcSi.eszJ2B0a(this);
                } else if (rfq3aa8 instanceof Gyx10a) {
                    this.zPJpxWz = ((Gyx10a) rfq3aa8).zDWsfFRp();
                }
            } else if (rfq3aa8 instanceof Gyx10a) {
                this.zPJpxWz = ((Gyx10a) rfq3aa8).zDWsfFRp();
            }
        }
    }

    @Override // h7sblt.XbU7b
    public void eLbhX59K(h7sblt.N1vNRFSd n1vNRFSd, int i10, List list, h7sblt.N1vNRFSd n1vNRFSd2) {
        j05nfv3.Lx1jI.qLLw0g(n1vNRFSd, i10, list, n1vNRFSd2, this);
    }

    @Override // h7sblt.XbU7b
    public void eszJ2B0a(Object obj, j87p84j.RFQ3AA8 rfq3aa8) {
        if (obj == FsJiNjAN.q1ORKN) {
            this.dUI84.yxejkub(rfq3aa8);
        } else if (obj == FsJiNjAN.uYRSwDm) {
            this.osx7Pl0E.yxejkub(rfq3aa8);
        } else if (obj == FsJiNjAN.uTIfLNK0) {
            this.oZ7qYn.yxejkub(rfq3aa8);
        }
    }

    @Override // f3xyot.RFQ3AA8
    public String getName() {
        return this.eLbhX59K;
    }

    @Override // f3xyot.VVpVRy
    public Path getPath() {
        bdf11f7.MY3jR mY3jR;
        if (this.qLLw0g) {
            return this.eszJ2B0a;
        }
        this.eszJ2B0a.reset();
        if (this.zDWsfFRp) {
            this.qLLw0g = true;
            return this.eszJ2B0a;
        }
        PointF pointF = (PointF) this.dUI84.oZ7qYn();
        float f10 = pointF.x / 2.0f;
        float f11 = pointF.y / 2.0f;
        bdf11f7.MY3jR mY3jR2 = this.oZ7qYn;
        float fRJCQt16 = mY3jR2 == null ? 0.0f : ((bdf11f7.LNd998w) mY3jR2).rJCQt16();
        if (fRJCQt16 == 0.0f && (mY3jR = this.zPJpxWz) != null) {
            fRJCQt16 = Math.min(((Float) mY3jR.oZ7qYn()).floatValue(), Math.min(f10, f11));
        }
        float fMin = Math.min(f10, f11);
        if (fRJCQt16 > fMin) {
            fRJCQt16 = fMin;
        }
        PointF pointF2 = (PointF) this.osx7Pl0E.oZ7qYn();
        this.eszJ2B0a.moveTo(pointF2.x + f10, (pointF2.y - f11) + fRJCQt16);
        this.eszJ2B0a.lineTo(pointF2.x + f10, (pointF2.y + f11) - fRJCQt16);
        if (fRJCQt16 > 0.0f) {
            RectF rectF = this.aXYSYCVY;
            float f12 = pointF2.x;
            float f13 = fRJCQt16 * 2.0f;
            float f14 = pointF2.y;
            rectF.set((f12 + f10) - f13, (f14 + f11) - f13, f12 + f10, f14 + f11);
            this.eszJ2B0a.arcTo(this.aXYSYCVY, 0.0f, 90.0f, false);
        }
        this.eszJ2B0a.lineTo((pointF2.x - f10) + fRJCQt16, pointF2.y + f11);
        if (fRJCQt16 > 0.0f) {
            RectF rectF2 = this.aXYSYCVY;
            float f15 = pointF2.x;
            float f16 = pointF2.y;
            float f17 = fRJCQt16 * 2.0f;
            rectF2.set(f15 - f10, (f16 + f11) - f17, (f15 - f10) + f17, f16 + f11);
            this.eszJ2B0a.arcTo(this.aXYSYCVY, 90.0f, 90.0f, false);
        }
        this.eszJ2B0a.lineTo(pointF2.x - f10, (pointF2.y - f11) + fRJCQt16);
        if (fRJCQt16 > 0.0f) {
            RectF rectF3 = this.aXYSYCVY;
            float f18 = pointF2.x;
            float f19 = pointF2.y;
            float f20 = fRJCQt16 * 2.0f;
            rectF3.set(f18 - f10, f19 - f11, (f18 - f10) + f20, (f19 - f11) + f20);
            this.eszJ2B0a.arcTo(this.aXYSYCVY, 180.0f, 90.0f, false);
        }
        this.eszJ2B0a.lineTo((pointF2.x + f10) - fRJCQt16, pointF2.y - f11);
        if (fRJCQt16 > 0.0f) {
            RectF rectF4 = this.aXYSYCVY;
            float f21 = pointF2.x;
            float f22 = fRJCQt16 * 2.0f;
            float f23 = pointF2.y;
            rectF4.set((f21 + f10) - f22, f23 - f11, f21 + f10, (f23 - f11) + f22);
            this.eszJ2B0a.arcTo(this.aXYSYCVY, 270.0f, 90.0f, false);
        }
        this.eszJ2B0a.close();
        this.rjljd6i.aXYSYCVY(this.eszJ2B0a);
        this.qLLw0g = true;
        return this.eszJ2B0a;
    }

    @Override // bdf11f7.MY3jR.AAnYcst
    public void osx7Pl0E() {
        zDWsfFRp();
    }
}
