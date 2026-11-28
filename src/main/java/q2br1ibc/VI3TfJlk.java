package q2br1ibc;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes.dex */
public class VI3TfJlk {
    public float aXYSYCVY;
    public float eLbhX59K;
    public float eszJ2B0a;
    public float ivfTYNl;
    public float osx7Pl0E;
    public boolean rjljd6i;
    public float zDWsfFRp;
    public final List dUI84 = new ArrayList();
    public final List oZ7qYn = new ArrayList();

    /* JADX INFO: compiled from: Obfuscated */
    public static class AAnYcst extends W7Cnq5 {
        public final LNd998w eLbhX59K;

        public AAnYcst(LNd998w lNd998w) {
            this.eLbhX59K = lNd998w;
        }

        @Override // q2br1ibc.VI3TfJlk.W7Cnq5
        public void eszJ2B0a(Matrix matrix, kpiek4.MY3jR mY3jR, int i10, Canvas canvas) {
            mY3jR.eszJ2B0a(canvas, matrix, new RectF(this.eLbhX59K.qLLw0g(), this.eLbhX59K.yxejkub(), this.eLbhX59K.q1ORKN(), this.eLbhX59K.zPJpxWz()), i10, this.eLbhX59K.uTIfLNK0(), this.eLbhX59K.uYRSwDm());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class LNd998w extends XbU7b {
        public static final RectF oZ7qYn = new RectF();
        public float aXYSYCVY;
        public float dUI84;
        public float eLbhX59K;
        public float ivfTYNl;
        public float osx7Pl0E;
        public float zDWsfFRp;

        public LNd998w(float f10, float f11, float f12, float f13) {
            rJCQt16(f10);
            n84TFkA9(f11);
            jAM6dcNA(f12);
            mTWLV(f13);
        }

        @Override // q2br1ibc.VI3TfJlk.XbU7b
        public void eszJ2B0a(Matrix matrix, Path path) {
            Matrix matrix2 = this.eszJ2B0a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = oZ7qYn;
            rectF.set(qLLw0g(), yxejkub(), q1ORKN(), zPJpxWz());
            path.arcTo(rectF, uTIfLNK0(), uYRSwDm(), false);
            path.transform(matrix);
        }

        public final void jAM6dcNA(float f10) {
            this.zDWsfFRp = f10;
        }

        public final void mTWLV(float f10) {
            this.ivfTYNl = f10;
        }

        public final void n84TFkA9(float f10) {
            this.eLbhX59K = f10;
        }

        public final void oyaOvpOs(float f10) {
            this.dUI84 = f10;
        }

        public final float q1ORKN() {
            return this.zDWsfFRp;
        }

        public final float qLLw0g() {
            return this.aXYSYCVY;
        }

        public final void rJCQt16(float f10) {
            this.aXYSYCVY = f10;
        }

        public final void rtsRj(float f10) {
            this.osx7Pl0E = f10;
        }

        public final float uTIfLNK0() {
            return this.osx7Pl0E;
        }

        public final float uYRSwDm() {
            return this.dUI84;
        }

        public final float yxejkub() {
            return this.eLbhX59K;
        }

        public final float zPJpxWz() {
            return this.ivfTYNl;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends W7Cnq5 {
        public final /* synthetic */ List eLbhX59K;
        public final /* synthetic */ Matrix zDWsfFRp;

        public MY3jR(List list, Matrix matrix) {
            this.eLbhX59K = list;
            this.zDWsfFRp = matrix;
        }

        @Override // q2br1ibc.VI3TfJlk.W7Cnq5
        public void eszJ2B0a(Matrix matrix, kpiek4.MY3jR mY3jR, int i10, Canvas canvas) {
            Iterator it2 = this.eLbhX59K.iterator();
            while (it2.hasNext()) {
                ((W7Cnq5) it2.next()).eszJ2B0a(this.zDWsfFRp, mY3jR, i10, canvas);
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends XbU7b {
        public float aXYSYCVY;
        public float eLbhX59K;

        @Override // q2br1ibc.VI3TfJlk.XbU7b
        public void eszJ2B0a(Matrix matrix, Path path) {
            Matrix matrix2 = this.eszJ2B0a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.aXYSYCVY, this.eLbhX59K);
            path.transform(matrix);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 extends W7Cnq5 {
        public final N1vNRFSd eLbhX59K;
        public final float ivfTYNl;
        public final float zDWsfFRp;

        public RFQ3AA8(N1vNRFSd n1vNRFSd, float f10, float f11) {
            this.eLbhX59K = n1vNRFSd;
            this.zDWsfFRp = f10;
            this.ivfTYNl = f11;
        }

        public float eLbhX59K() {
            return (float) Math.toDegrees(Math.atan((this.eLbhX59K.eLbhX59K - this.ivfTYNl) / (this.eLbhX59K.aXYSYCVY - this.zDWsfFRp)));
        }

        @Override // q2br1ibc.VI3TfJlk.W7Cnq5
        public void eszJ2B0a(Matrix matrix, kpiek4.MY3jR mY3jR, int i10, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.eLbhX59K.eLbhX59K - this.ivfTYNl, this.eLbhX59K.aXYSYCVY - this.zDWsfFRp), 0.0f);
            this.eszJ2B0a.set(matrix);
            this.eszJ2B0a.preTranslate(this.zDWsfFRp, this.ivfTYNl);
            this.eszJ2B0a.preRotate(eLbhX59K());
            mY3jR.aXYSYCVY(canvas, this.eszJ2B0a, rectF, i10);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class W7Cnq5 {
        public static final Matrix aXYSYCVY = new Matrix();
        public final Matrix eszJ2B0a = new Matrix();

        public final void aXYSYCVY(kpiek4.MY3jR mY3jR, int i10, Canvas canvas) {
            eszJ2B0a(aXYSYCVY, mY3jR, i10, canvas);
        }

        public abstract void eszJ2B0a(Matrix matrix, kpiek4.MY3jR mY3jR, int i10, Canvas canvas);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static abstract class XbU7b {
        public final Matrix eszJ2B0a = new Matrix();

        public abstract void eszJ2B0a(Matrix matrix, Path path);
    }

    public VI3TfJlk() {
        uYRSwDm(0.0f, 0.0f);
    }

    public final void aXYSYCVY(float f10) {
        if (dUI84() == f10) {
            return;
        }
        float fDUI84 = ((f10 - dUI84()) + 360.0f) % 360.0f;
        if (fDUI84 > 180.0f) {
            return;
        }
        LNd998w lNd998w = new LNd998w(rjljd6i(), zPJpxWz(), rjljd6i(), zPJpxWz());
        lNd998w.rtsRj(dUI84());
        lNd998w.oyaOvpOs(fDUI84);
        this.oZ7qYn.add(new AAnYcst(lNd998w));
        mTWLV(f10);
    }

    public final float dUI84() {
        return this.ivfTYNl;
    }

    public final void eLbhX59K(W7Cnq5 w7Cnq5, float f10, float f11) {
        aXYSYCVY(f10);
        this.oZ7qYn.add(w7Cnq5);
        mTWLV(f11);
    }

    public void eszJ2B0a(float f10, float f11, float f12, float f13, float f14, float f15) {
        LNd998w lNd998w = new LNd998w(f10, f11, f12, f13);
        lNd998w.rtsRj(f14);
        lNd998w.oyaOvpOs(f15);
        this.dUI84.add(lNd998w);
        AAnYcst aAnYcst = new AAnYcst(lNd998w);
        float f16 = f14 + f15;
        boolean z10 = f15 < 0.0f;
        if (z10) {
            f14 = (f14 + 180.0f) % 360.0f;
        }
        eLbhX59K(aAnYcst, f14, z10 ? (180.0f + f16) % 360.0f : f16);
        double d10 = f16;
        jAM6dcNA(((f10 + f12) * 0.5f) + (((f12 - f10) / 2.0f) * ((float) Math.cos(Math.toRadians(d10)))));
        rtsRj(((f11 + f13) * 0.5f) + (((f13 - f11) / 2.0f) * ((float) Math.sin(Math.toRadians(d10)))));
    }

    public boolean ivfTYNl() {
        return this.rjljd6i;
    }

    public final void jAM6dcNA(float f10) {
        this.eLbhX59K = f10;
    }

    public final void mTWLV(float f10) {
        this.ivfTYNl = f10;
    }

    public final void n84TFkA9(float f10) {
        this.aXYSYCVY = f10;
    }

    public final float oZ7qYn() {
        return this.osx7Pl0E;
    }

    public W7Cnq5 osx7Pl0E(Matrix matrix) {
        aXYSYCVY(oZ7qYn());
        return new MY3jR(new ArrayList(this.oZ7qYn), new Matrix(matrix));
    }

    public final void oyaOvpOs(float f10) {
        this.eszJ2B0a = f10;
    }

    public float q1ORKN() {
        return this.aXYSYCVY;
    }

    public float qLLw0g() {
        return this.eszJ2B0a;
    }

    public final void rJCQt16(float f10) {
        this.osx7Pl0E = f10;
    }

    public float rjljd6i() {
        return this.eLbhX59K;
    }

    public final void rtsRj(float f10) {
        this.zDWsfFRp = f10;
    }

    public void uTIfLNK0(float f10, float f11) {
        N1vNRFSd n1vNRFSd = new N1vNRFSd();
        n1vNRFSd.aXYSYCVY = f10;
        n1vNRFSd.eLbhX59K = f11;
        this.dUI84.add(n1vNRFSd);
        RFQ3AA8 rfq3aa8 = new RFQ3AA8(n1vNRFSd, rjljd6i(), zPJpxWz());
        eLbhX59K(rfq3aa8, rfq3aa8.eLbhX59K() + 270.0f, rfq3aa8.eLbhX59K() + 270.0f);
        jAM6dcNA(f10);
        rtsRj(f11);
    }

    public void uYRSwDm(float f10, float f11) {
        yxejkub(f10, f11, 270.0f, 0.0f);
    }

    public void yxejkub(float f10, float f11, float f12, float f13) {
        oyaOvpOs(f10);
        n84TFkA9(f11);
        jAM6dcNA(f10);
        rtsRj(f11);
        mTWLV(f12);
        rJCQt16((f12 + f13) % 360.0f);
        this.dUI84.clear();
        this.oZ7qYn.clear();
        this.rjljd6i = false;
    }

    public void zDWsfFRp(Matrix matrix, Path path) {
        int size = this.dUI84.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((XbU7b) this.dUI84.get(i10)).eszJ2B0a(matrix, path);
        }
    }

    public float zPJpxWz() {
        return this.zDWsfFRp;
    }
}
