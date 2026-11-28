package q2br1ibc;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class U080F {
    public final VI3TfJlk[] eszJ2B0a = new VI3TfJlk[4];
    public final Matrix[] aXYSYCVY = new Matrix[4];
    public final Matrix[] eLbhX59K = new Matrix[4];
    public final PointF zDWsfFRp = new PointF();
    public final Path ivfTYNl = new Path();
    public final Path osx7Pl0E = new Path();
    public final VI3TfJlk dUI84 = new VI3TfJlk();
    public final float[] oZ7qYn = new float[2];
    public final float[] rjljd6i = new float[2];
    public final Path zPJpxWz = new Path();
    public final Path qLLw0g = new Path();
    public boolean q1ORKN = true;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void aXYSYCVY(VI3TfJlk vI3TfJlk, Matrix matrix, int i10);

        void eszJ2B0a(VI3TfJlk vI3TfJlk, Matrix matrix, int i10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class MY3jR {
        public static final U080F eszJ2B0a = new U080F();
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 {
        public final Path aXYSYCVY;
        public final RectF eLbhX59K;
        public final SFMiYa eszJ2B0a;
        public final float ivfTYNl;
        public final AAnYcst zDWsfFRp;

        public RFQ3AA8(SFMiYa sFMiYa, float f10, RectF rectF, AAnYcst aAnYcst, Path path) {
            this.zDWsfFRp = aAnYcst;
            this.eszJ2B0a = sFMiYa;
            this.ivfTYNl = f10;
            this.eLbhX59K = rectF;
            this.aXYSYCVY = path;
        }
    }

    public U080F() {
        for (int i10 = 0; i10 < 4; i10++) {
            this.eszJ2B0a[i10] = new VI3TfJlk();
            this.aXYSYCVY[i10] = new Matrix();
            this.eLbhX59K[i10] = new Matrix();
        }
    }

    public static U080F qLLw0g() {
        return MY3jR.eszJ2B0a;
    }

    public final void aXYSYCVY(RFQ3AA8 rfq3aa8, int i10) {
        this.oZ7qYn[0] = this.eszJ2B0a[i10].qLLw0g();
        this.oZ7qYn[1] = this.eszJ2B0a[i10].q1ORKN();
        this.aXYSYCVY[i10].mapPoints(this.oZ7qYn);
        if (i10 == 0) {
            Path path = rfq3aa8.aXYSYCVY;
            float[] fArr = this.oZ7qYn;
            path.moveTo(fArr[0], fArr[1]);
        } else {
            Path path2 = rfq3aa8.aXYSYCVY;
            float[] fArr2 = this.oZ7qYn;
            path2.lineTo(fArr2[0], fArr2[1]);
        }
        this.eszJ2B0a[i10].zDWsfFRp(this.aXYSYCVY[i10], rfq3aa8.aXYSYCVY);
        AAnYcst aAnYcst = rfq3aa8.zDWsfFRp;
        if (aAnYcst != null) {
            aAnYcst.eszJ2B0a(this.eszJ2B0a[i10], this.aXYSYCVY[i10], i10);
        }
    }

    public final LNd998w dUI84(int i10, SFMiYa sFMiYa) {
        if (i10 == 1) {
            return sFMiYa.q1ORKN();
        }
        if (i10 != 2) {
            return i10 != 3 ? sFMiYa.oyaOvpOs() : sFMiYa.jAM6dcNA();
        }
        return sFMiYa.zPJpxWz();
    }

    public final void eLbhX59K(RFQ3AA8 rfq3aa8, int i10) {
        int i11 = (i10 + 1) % 4;
        this.oZ7qYn[0] = this.eszJ2B0a[i10].rjljd6i();
        this.oZ7qYn[1] = this.eszJ2B0a[i10].zPJpxWz();
        this.aXYSYCVY[i10].mapPoints(this.oZ7qYn);
        this.rjljd6i[0] = this.eszJ2B0a[i11].qLLw0g();
        this.rjljd6i[1] = this.eszJ2B0a[i11].q1ORKN();
        this.aXYSYCVY[i11].mapPoints(this.rjljd6i);
        float[] fArr = this.oZ7qYn;
        float f10 = fArr[0];
        float[] fArr2 = this.rjljd6i;
        float fMax = Math.max(((float) Math.hypot(f10 - fArr2[0], fArr[1] - fArr2[1])) - 0.001f, 0.0f);
        float fRjljd6i = rjljd6i(rfq3aa8.eLbhX59K, i10);
        this.dUI84.uYRSwDm(0.0f, 0.0f);
        W7Cnq5 w7Cnq5ZPJpxWz = zPJpxWz(i10, rfq3aa8.eszJ2B0a);
        w7Cnq5ZPJpxWz.aXYSYCVY(fMax, fRjljd6i, rfq3aa8.ivfTYNl, this.dUI84);
        this.zPJpxWz.reset();
        this.dUI84.zDWsfFRp(this.eLbhX59K[i10], this.zPJpxWz);
        if (this.q1ORKN && (w7Cnq5ZPJpxWz.eszJ2B0a() || q1ORKN(this.zPJpxWz, i10) || q1ORKN(this.zPJpxWz, i11))) {
            Path path = this.zPJpxWz;
            path.op(path, this.osx7Pl0E, Path.Op.DIFFERENCE);
            this.oZ7qYn[0] = this.dUI84.qLLw0g();
            this.oZ7qYn[1] = this.dUI84.q1ORKN();
            this.eLbhX59K[i10].mapPoints(this.oZ7qYn);
            Path path2 = this.ivfTYNl;
            float[] fArr3 = this.oZ7qYn;
            path2.moveTo(fArr3[0], fArr3[1]);
            this.dUI84.zDWsfFRp(this.eLbhX59K[i10], this.ivfTYNl);
        } else {
            this.dUI84.zDWsfFRp(this.eLbhX59K[i10], rfq3aa8.aXYSYCVY);
        }
        AAnYcst aAnYcst = rfq3aa8.zDWsfFRp;
        if (aAnYcst != null) {
            aAnYcst.aXYSYCVY(this.dUI84, this.eLbhX59K[i10], i10);
        }
    }

    public final float eszJ2B0a(int i10) {
        return ((i10 + 1) % 4) * 90;
    }

    public void ivfTYNl(SFMiYa sFMiYa, float f10, RectF rectF, AAnYcst aAnYcst, Path path) {
        path.rewind();
        this.ivfTYNl.rewind();
        this.osx7Pl0E.rewind();
        this.osx7Pl0E.addRect(rectF, Path.Direction.CW);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(sFMiYa, f10, rectF, aAnYcst, path);
        for (int i10 = 0; i10 < 4; i10++) {
            uTIfLNK0(rfq3aa8, i10);
            uYRSwDm(i10);
        }
        for (int i11 = 0; i11 < 4; i11++) {
            aXYSYCVY(rfq3aa8, i11);
            eLbhX59K(rfq3aa8, i11);
        }
        path.close();
        this.ivfTYNl.close();
        if (this.ivfTYNl.isEmpty()) {
            return;
        }
        path.op(this.ivfTYNl, Path.Op.UNION);
    }

    public final N1vNRFSd oZ7qYn(int i10, SFMiYa sFMiYa) {
        if (i10 == 1) {
            return sFMiYa.qLLw0g();
        }
        if (i10 != 2) {
            return i10 != 3 ? sFMiYa.rtsRj() : sFMiYa.rJCQt16();
        }
        return sFMiYa.rjljd6i();
    }

    public final void osx7Pl0E(int i10, RectF rectF, PointF pointF) {
        if (i10 == 1) {
            pointF.set(rectF.right, rectF.bottom);
            return;
        }
        if (i10 == 2) {
            pointF.set(rectF.left, rectF.bottom);
        } else if (i10 != 3) {
            pointF.set(rectF.right, rectF.top);
        } else {
            pointF.set(rectF.left, rectF.top);
        }
    }

    public final boolean q1ORKN(Path path, int i10) {
        this.qLLw0g.reset();
        this.eszJ2B0a[i10].zDWsfFRp(this.aXYSYCVY[i10], this.qLLw0g);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.qLLw0g.computeBounds(rectF, true);
        path.op(this.qLLw0g, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        return !rectF.isEmpty() || (rectF.width() > 1.0f && rectF.height() > 1.0f);
    }

    public final float rjljd6i(RectF rectF, int i10) {
        float[] fArr = this.oZ7qYn;
        VI3TfJlk vI3TfJlk = this.eszJ2B0a[i10];
        fArr[0] = vI3TfJlk.eLbhX59K;
        fArr[1] = vI3TfJlk.zDWsfFRp;
        this.aXYSYCVY[i10].mapPoints(fArr);
        return (i10 == 1 || i10 == 3) ? Math.abs(rectF.centerX() - this.oZ7qYn[0]) : Math.abs(rectF.centerY() - this.oZ7qYn[1]);
    }

    public final void uTIfLNK0(RFQ3AA8 rfq3aa8, int i10) {
        oZ7qYn(i10, rfq3aa8.eszJ2B0a).aXYSYCVY(this.eszJ2B0a[i10], 90.0f, rfq3aa8.ivfTYNl, rfq3aa8.eLbhX59K, dUI84(i10, rfq3aa8.eszJ2B0a));
        float fEszJ2B0a = eszJ2B0a(i10);
        this.aXYSYCVY[i10].reset();
        osx7Pl0E(i10, rfq3aa8.eLbhX59K, this.zDWsfFRp);
        Matrix matrix = this.aXYSYCVY[i10];
        PointF pointF = this.zDWsfFRp;
        matrix.setTranslate(pointF.x, pointF.y);
        this.aXYSYCVY[i10].preRotate(fEszJ2B0a);
    }

    public final void uYRSwDm(int i10) {
        this.oZ7qYn[0] = this.eszJ2B0a[i10].rjljd6i();
        this.oZ7qYn[1] = this.eszJ2B0a[i10].zPJpxWz();
        this.aXYSYCVY[i10].mapPoints(this.oZ7qYn);
        float fEszJ2B0a = eszJ2B0a(i10);
        this.eLbhX59K[i10].reset();
        Matrix matrix = this.eLbhX59K[i10];
        float[] fArr = this.oZ7qYn;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.eLbhX59K[i10].preRotate(fEszJ2B0a);
    }

    public void zDWsfFRp(SFMiYa sFMiYa, float f10, RectF rectF, Path path) {
        ivfTYNl(sFMiYa, f10, rectF, null, path);
    }

    public final W7Cnq5 zPJpxWz(int i10, SFMiYa sFMiYa) {
        if (i10 == 1) {
            return sFMiYa.oZ7qYn();
        }
        if (i10 != 2) {
            return i10 != 3 ? sFMiYa.yxejkub() : sFMiYa.mTWLV();
        }
        return sFMiYa.uYRSwDm();
    }
}
