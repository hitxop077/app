package p274it.sephiroth.android.library.imagezoom;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class ImageViewTouchBase extends ImageView {
    public RectF aunfN;
    public final float[] bBHqyf;
    public int cOkM2;
    public final Matrix ca3iT;
    public float dNE3s;
    public Runnable fdmP9GD;
    public Matrix gmzPK;
    public RectF gzG2nSGx;
    public boolean i2VlO;
    public final int kEFka3;
    public boolean lw3QOa;
    public RectF nhkrxQ;
    public p044bb.AAnYcst njNibPNp;
    public float pz7TsV;
    public boolean qLTwSRg;
    public PointF sRtu3PUY;
    public Matrix vo5p9AUA;
    public boolean vskcqLTQ;
    public Handler xINpNt2d;
    public int xnFvJEz;
    public LNd998w ytgMq;
    public Matrix zYD7SXW6;
    public boolean zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Runnable {
        public final /* synthetic */ double fdmP9GD;
        public final /* synthetic */ double gmzPK;
        public double njNibPNp = 0.0d;
        public double vo5p9AUA = 0.0d;
        public final /* synthetic */ double xINpNt2d;
        public final /* synthetic */ long zYD7SXW6;

        public AAnYcst(double d10, long j10, double d11, double d12) {
            this.gmzPK = d10;
            this.zYD7SXW6 = j10;
            this.xINpNt2d = d11;
            this.fdmP9GD = d12;
        }

        @Override // java.lang.Runnable
        public void run() {
            double dMin = Math.min(this.gmzPK, System.currentTimeMillis() - this.zYD7SXW6);
            double dEszJ2B0a = ImageViewTouchBase.this.njNibPNp.eszJ2B0a(dMin, 0.0d, this.xINpNt2d, this.gmzPK);
            double dEszJ2B0a2 = ImageViewTouchBase.this.njNibPNp.eszJ2B0a(dMin, 0.0d, this.fdmP9GD, this.gmzPK);
            ImageViewTouchBase.this.oyaOvpOs(dEszJ2B0a - this.njNibPNp, dEszJ2B0a2 - this.vo5p9AUA);
            this.njNibPNp = dEszJ2B0a;
            this.vo5p9AUA = dEszJ2B0a2;
            if (dMin < this.gmzPK) {
                ImageViewTouchBase.this.xINpNt2d.post(this);
                return;
            }
            ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
            RectF rectFOZ7qYn = imageViewTouchBase.oZ7qYn(imageViewTouchBase.gmzPK, true, true);
            float f10 = rectFOZ7qYn.left;
            if (f10 == 0.0f && rectFOZ7qYn.top == 0.0f) {
                return;
            }
            ImageViewTouchBase.this.sMxPLer(f10, rectFOZ7qYn.top);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum LNd998w {
        NONE,
        FIT_TO_SCREEN,
        FIT_IF_BIGGER
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements Runnable {
        public final /* synthetic */ float gmzPK;
        public final /* synthetic */ Drawable njNibPNp;
        public final /* synthetic */ Matrix vo5p9AUA;
        public final /* synthetic */ float zYD7SXW6;

        public MY3jR(Drawable drawable, Matrix matrix, float f10, float f11) {
            this.njNibPNp = drawable;
            this.vo5p9AUA = matrix;
            this.gmzPK = f10;
            this.zYD7SXW6 = f11;
        }

        @Override // java.lang.Runnable
        public void run() {
            ImageViewTouchBase.this.setImageDrawable(this.njNibPNp, this.vo5p9AUA, this.gmzPK, this.zYD7SXW6);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface N1vNRFSd {
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 implements Runnable {
        public final /* synthetic */ float fdmP9GD;
        public final /* synthetic */ float gmzPK;
        public final /* synthetic */ float njNibPNp;
        public final /* synthetic */ long vo5p9AUA;
        public final /* synthetic */ float xINpNt2d;
        public final /* synthetic */ float zYD7SXW6;

        public RFQ3AA8(float f10, long j10, float f11, float f12, float f13, float f14) {
            this.njNibPNp = f10;
            this.vo5p9AUA = j10;
            this.gmzPK = f11;
            this.zYD7SXW6 = f12;
            this.xINpNt2d = f13;
            this.fdmP9GD = f14;
        }

        @Override // java.lang.Runnable
        public void run() {
            float fMin = Math.min(this.njNibPNp, System.currentTimeMillis() - this.vo5p9AUA);
            ImageViewTouchBase.this.nyeBEo(this.zYD7SXW6 + ((float) ImageViewTouchBase.this.njNibPNp.aXYSYCVY(fMin, 0.0d, this.gmzPK, this.njNibPNp)), this.xINpNt2d, this.fdmP9GD);
            if (fMin < this.njNibPNp) {
                ImageViewTouchBase.this.xINpNt2d.post(this);
                return;
            }
            ImageViewTouchBase imageViewTouchBase = ImageViewTouchBase.this;
            imageViewTouchBase.rtsRj(imageViewTouchBase.getScale());
            ImageViewTouchBase.this.aXYSYCVY(true, true);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface XbU7b {
    }

    public ImageViewTouchBase(Context context) {
        this(context, null);
    }

    public void aXYSYCVY(boolean z10, boolean z11) {
        if (getDrawable() == null) {
            return;
        }
        RectF rectFOZ7qYn = oZ7qYn(this.gmzPK, z10, z11);
        float f10 = rectFOZ7qYn.left;
        if (f10 == 0.0f && rectFOZ7qYn.top == 0.0f) {
            return;
        }
        bsO5Vo(f10, rectFOZ7qYn.top);
    }

    public void bsO5Vo(float f10, float f11) {
        if (f10 == 0.0f && f11 == 0.0f) {
            return;
        }
        this.gmzPK.postTranslate(f10, f11);
        setImageMatrix(getImageViewMatrix());
    }

    public void c1pvtY(float f10, float f11, double d10) {
        this.xINpNt2d.post(new AAnYcst(d10, System.currentTimeMillis(), f10, f11));
    }

    public RectF dUI84(Matrix matrix) {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return null;
        }
        Matrix matrixZPJpxWz = zPJpxWz(matrix);
        this.nhkrxQ.set(0.0f, 0.0f, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        matrixZPJpxWz.mapRect(this.nhkrxQ);
        return this.nhkrxQ;
    }

    public void eImdmIyv(RectF rectF, RectF rectF2) {
        if (rectF == null) {
            return;
        }
        if (rectF.top >= 0.0f && rectF.bottom <= this.cOkM2) {
            rectF2.top = 0.0f;
        }
        if (rectF.left >= 0.0f && rectF.right <= this.xnFvJEz) {
            rectF2.left = 0.0f;
        }
        float f10 = rectF.top;
        if (rectF2.top + f10 >= 0.0f && rectF.bottom > this.cOkM2) {
            rectF2.top = (int) (0.0f - f10);
        }
        float f11 = rectF.bottom;
        float f12 = rectF2.top + f11;
        int i10 = this.cOkM2;
        if (f12 <= i10 && rectF.top < 0.0f) {
            rectF2.top = (int) (i10 - f11);
        }
        float f13 = rectF.left;
        if (rectF2.left + f13 >= 0.0f) {
            rectF2.left = (int) (0.0f - f13);
        }
        float f14 = rectF.right;
        float f15 = rectF2.left + f14;
        int i11 = this.xnFvJEz;
        if (f15 <= i11) {
            rectF2.left = (int) (i11 - f14);
        }
    }

    public float eLbhX59K() {
        Drawable drawable = getDrawable();
        if (drawable == null) {
            return 1.0f;
        }
        return Math.max(drawable.getIntrinsicWidth() / this.xnFvJEz, drawable.getIntrinsicHeight() / this.cOkM2) * 8.0f;
    }

    public void eTQUrp(float f10, float f11) {
        PointF center = getCenter();
        wtGiK9b(f10, center.x, center.y, f11);
    }

    public void eszJ2B0a(Drawable drawable, Matrix matrix, float f10, float f11) {
        if (drawable != null) {
            super.setImageDrawable(drawable);
        } else {
            this.vo5p9AUA.reset();
            super.setImageDrawable(null);
        }
        if (f10 == -1.0f || f11 == -1.0f) {
            this.dNE3s = -1.0f;
            this.pz7TsV = -1.0f;
            this.zigsCJW = false;
            this.i2VlO = false;
        } else {
            float fMin = Math.min(f10, f11);
            float fMax = Math.max(fMin, f11);
            this.dNE3s = fMin;
            this.pz7TsV = fMax;
            this.zigsCJW = true;
            this.i2VlO = true;
            LNd998w lNd998w = this.ytgMq;
            if (lNd998w == LNd998w.FIT_TO_SCREEN || lNd998w == LNd998w.FIT_IF_BIGGER) {
                if (fMin >= 1.0f) {
                    this.zigsCJW = false;
                    this.dNE3s = -1.0f;
                }
                if (fMax <= 1.0f) {
                    this.i2VlO = true;
                    this.pz7TsV = -1.0f;
                }
            }
        }
        if (matrix != null) {
            this.zYD7SXW6 = new Matrix(matrix);
        }
        this.qLTwSRg = true;
        requestLayout();
    }

    public float getBaseScale() {
        return q1ORKN(this.vo5p9AUA);
    }

    public RectF getBitmapRect() {
        return dUI84(this.gmzPK);
    }

    public PointF getCenter() {
        return this.sRtu3PUY;
    }

    public Matrix getDisplayMatrix() {
        return new Matrix(this.gmzPK);
    }

    public LNd998w getDisplayType() {
        return this.ytgMq;
    }

    public Matrix getImageViewMatrix() {
        return zPJpxWz(this.gmzPK);
    }

    public float getMaxScale() {
        if (this.pz7TsV == -1.0f) {
            this.pz7TsV = eLbhX59K();
        }
        return this.pz7TsV;
    }

    public float getMinScale() {
        if (this.dNE3s == -1.0f) {
            this.dNE3s = zDWsfFRp();
        }
        return this.dNE3s;
    }

    @Override // android.view.View
    public float getRotation() {
        return 0.0f;
    }

    public float getScale() {
        return q1ORKN(this.gmzPK);
    }

    public void mK94T(float f10) {
        if (f10 > getMaxScale()) {
            f10 = getMaxScale();
        }
        if (f10 < getMinScale()) {
            f10 = getMinScale();
        }
        PointF center = getCenter();
        nyeBEo(f10, center.x, center.y);
    }

    public void n84TFkA9(float f10, float f11, float f12) {
        this.gmzPK.postScale(f10, f10, f11, f12);
        setImageMatrix(getImageViewMatrix());
    }

    public void nyeBEo(float f10, float f11, float f12) {
        if (f10 > getMaxScale()) {
            f10 = getMaxScale();
        }
        n84TFkA9(f10 / getScale(), f11, f12);
        jAM6dcNA(getScale());
        aXYSYCVY(true, true);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0041  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    public RectF oZ7qYn(Matrix matrix, boolean z10, boolean z11) {
        float f10;
        float f11;
        float f12;
        if (getDrawable() == null) {
            return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
        }
        this.gzG2nSGx.set(0.0f, 0.0f, 0.0f, 0.0f);
        RectF rectFDUI84 = dUI84(matrix);
        float fHeight = rectFDUI84.height();
        float fWidth = rectFDUI84.width();
        if (z11) {
            int i10 = this.cOkM2;
            float f13 = i10;
            if (fHeight < f13) {
                f10 = ((f13 - fHeight) / 2.0f) - rectFDUI84.top;
            } else {
                float f14 = rectFDUI84.top;
                if (f14 > 0.0f) {
                    f10 = -f14;
                } else {
                    float f15 = rectFDUI84.bottom;
                    if (f15 < f13) {
                        f10 = i10 - f15;
                    } else {
                        f10 = 0.0f;
                    }
                }
            }
        } else {
            f10 = 0.0f;
        }
        if (z10) {
            float f16 = this.xnFvJEz;
            if (fWidth < f16) {
                f16 = (f16 - fWidth) / 2.0f;
                f12 = rectFDUI84.left;
            } else {
                float f17 = rectFDUI84.left;
                if (f17 > 0.0f) {
                    f11 = -f17;
                } else {
                    f12 = rectFDUI84.right;
                    if (f12 >= f16) {
                        f11 = 0.0f;
                    }
                }
            }
            f11 = f16 - f12;
        } else {
            f11 = 0.0f;
        }
        this.gzG2nSGx.set(f11, f10, 0.0f, 0.0f);
        return this.gzG2nSGx;
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        int i14;
        int i15;
        float fRjljd6i;
        super.onLayout(z10, i10, i11, i12, i13);
        if (z10) {
            int i16 = this.xnFvJEz;
            int i17 = this.cOkM2;
            int i18 = i12 - i10;
            this.xnFvJEz = i18;
            int i19 = i13 - i11;
            this.cOkM2 = i19;
            i14 = i18 - i16;
            i15 = i19 - i17;
            PointF pointF = this.sRtu3PUY;
            pointF.x = i18 / 2.0f;
            pointF.y = i19 / 2.0f;
        } else {
            i14 = 0;
            i15 = 0;
        }
        Runnable runnable = this.fdmP9GD;
        if (runnable != null) {
            this.fdmP9GD = null;
            runnable.run();
        }
        Drawable drawable = getDrawable();
        if (drawable == null) {
            if (this.qLTwSRg) {
                yxejkub(drawable);
            }
            if (z10 || this.qLTwSRg || this.lw3QOa) {
                rJCQt16(i10, i11, i12, i13);
            }
            if (this.qLTwSRg) {
                this.qLTwSRg = false;
            }
            if (this.lw3QOa) {
                this.lw3QOa = false;
                return;
            }
            return;
        }
        if (z10 || this.lw3QOa || this.qLTwSRg) {
            rjljd6i(this.ytgMq);
            float fQ1ORKN = q1ORKN(this.vo5p9AUA);
            float scale = getScale();
            float fRjljd6i2 = 1.0f;
            float fMin = Math.min(1.0f, 1.0f / fQ1ORKN);
            qLLw0g(drawable, this.vo5p9AUA);
            float fQ1ORKN2 = q1ORKN(this.vo5p9AUA);
            if (this.qLTwSRg || this.lw3QOa) {
                Matrix matrix = this.zYD7SXW6;
                if (matrix != null) {
                    this.gmzPK.set(matrix);
                    this.zYD7SXW6 = null;
                    fRjljd6i = getScale();
                } else {
                    this.gmzPK.reset();
                    fRjljd6i = rjljd6i(this.ytgMq);
                }
                fRjljd6i2 = fRjljd6i;
                setImageMatrix(getImageViewMatrix());
                if (fRjljd6i2 != getScale()) {
                    mK94T(fRjljd6i2);
                }
            } else if (z10) {
                if (!this.zigsCJW) {
                    this.dNE3s = -1.0f;
                }
                if (!this.i2VlO) {
                    this.pz7TsV = -1.0f;
                }
                setImageMatrix(getImageViewMatrix());
                bsO5Vo(-i14, -i15);
                if (this.vskcqLTQ) {
                    fRjljd6i2 = ((double) Math.abs(scale - fMin)) > 0.001d ? (fQ1ORKN / fQ1ORKN2) * scale : 1.0f;
                    mK94T(fRjljd6i2);
                } else {
                    fRjljd6i2 = rjljd6i(this.ytgMq);
                    mK94T(fRjljd6i2);
                }
            }
            this.vskcqLTQ = false;
            if (fRjljd6i2 > getMaxScale() || fRjljd6i2 < getMinScale()) {
                mK94T(fRjljd6i2);
            }
            aXYSYCVY(true, true);
            if (this.qLTwSRg) {
                yxejkub(drawable);
            }
            if (z10 || this.qLTwSRg || this.lw3QOa) {
                rJCQt16(i10, i11, i12, i13);
            }
            if (this.lw3QOa) {
                this.lw3QOa = false;
            }
            if (this.qLTwSRg) {
                this.qLTwSRg = false;
            }
        }
    }

    public void oyaOvpOs(double d10, double d11) {
        RectF bitmapRect = getBitmapRect();
        this.aunfN.set((float) d10, (float) d11, 0.0f, 0.0f);
        eImdmIyv(bitmapRect, this.aunfN);
        RectF rectF = this.aunfN;
        bsO5Vo(rectF.left, rectF.top);
        aXYSYCVY(true, true);
    }

    public float q1ORKN(Matrix matrix) {
        return uTIfLNK0(matrix, 0);
    }

    public void qLLw0g(Drawable drawable, Matrix matrix) {
        float f10 = this.xnFvJEz;
        float f11 = this.cOkM2;
        float intrinsicWidth = drawable.getIntrinsicWidth();
        float intrinsicHeight = drawable.getIntrinsicHeight();
        matrix.reset();
        if (intrinsicWidth > f10 || intrinsicHeight > f11) {
            float fMin = Math.min(f10 / intrinsicWidth, f11 / intrinsicHeight);
            matrix.postScale(fMin, fMin);
            matrix.postTranslate((f10 - (intrinsicWidth * fMin)) / 2.0f, (f11 - (intrinsicHeight * fMin)) / 2.0f);
        } else {
            float fMin2 = Math.min(f10 / intrinsicWidth, f11 / intrinsicHeight);
            matrix.postScale(fMin2, fMin2);
            matrix.postTranslate((f10 - (intrinsicWidth * fMin2)) / 2.0f, (f11 - (intrinsicHeight * fMin2)) / 2.0f);
        }
    }

    public void rJCQt16(int i10, int i11, int i12, int i13) {
        osx7Pl0E(i10, i11, i12, i13);
    }

    public float rjljd6i(LNd998w lNd998w) {
        if (lNd998w == LNd998w.FIT_TO_SCREEN) {
            return 1.0f;
        }
        return lNd998w == LNd998w.FIT_IF_BIGGER ? Math.min(1.0f, 1.0f / q1ORKN(this.vo5p9AUA)) : 1.0f / q1ORKN(this.vo5p9AUA);
    }

    public void sMxPLer(float f10, float f11) {
        oyaOvpOs(f10, f11);
    }

    public void setDisplayType(LNd998w lNd998w) {
        if (lNd998w != this.ytgMq) {
            this.vskcqLTQ = false;
            this.ytgMq = lNd998w;
            this.lw3QOa = true;
            requestLayout();
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        setImageBitmap(bitmap, null, -1.0f, -1.0f);
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        setImageDrawable(drawable, null, -1.0f, -1.0f);
    }

    @Override // android.widget.ImageView
    public void setImageMatrix(Matrix matrix) {
        Matrix imageMatrix = getImageMatrix();
        boolean z10 = (matrix == null && !imageMatrix.isIdentity()) || !(matrix == null || imageMatrix.equals(matrix));
        super.setImageMatrix(matrix);
        if (z10) {
            mTWLV();
        }
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i10) {
        setImageDrawable(getContext().getResources().getDrawable(i10));
    }

    public void setMaxScale(float f10) {
        this.pz7TsV = f10;
    }

    public void setMinScale(float f10) {
        this.dNE3s = f10;
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType == ImageView.ScaleType.MATRIX) {
            super.setScaleType(scaleType);
        }
    }

    public float uTIfLNK0(Matrix matrix, int i10) {
        matrix.getValues(this.bBHqyf);
        return this.bBHqyf[i10];
    }

    public void uYRSwDm(Context context, AttributeSet attributeSet, int i10) {
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public void wtGiK9b(float f10, float f11, float f12, float f13) {
        if (f10 > getMaxScale()) {
            f10 = getMaxScale();
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        float scale = getScale();
        Matrix matrix = new Matrix(this.gmzPK);
        matrix.postScale(f10, f10, f11, f12);
        RectF rectFOZ7qYn = oZ7qYn(matrix, true, true);
        this.xINpNt2d.post(new RFQ3AA8(f13, jCurrentTimeMillis, f10 - scale, scale, f11 + (rectFOZ7qYn.left * f10), f12 + (rectFOZ7qYn.top * f10)));
    }

    public void yxejkub(Drawable drawable) {
        ivfTYNl(drawable);
    }

    public float zDWsfFRp() {
        if (getDrawable() == null) {
            return 1.0f;
        }
        return Math.min(1.0f, 1.0f / q1ORKN(this.vo5p9AUA));
    }

    public Matrix zPJpxWz(Matrix matrix) {
        this.ca3iT.set(this.vo5p9AUA);
        this.ca3iT.postConcat(matrix);
        return this.ca3iT;
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void setImageBitmap(Bitmap bitmap, Matrix matrix, float f10, float f11) {
        if (bitmap != null) {
            setImageDrawable(new p074cb.MY3jR(bitmap), matrix, f10, f11);
        } else {
            setImageDrawable(null, matrix, f10, f11);
        }
    }

    public void setImageDrawable(Drawable drawable, Matrix matrix, float f10, float f11) {
        if (getWidth() <= 0) {
            this.fdmP9GD = new MY3jR(drawable, matrix, f10, f11);
        } else {
            eszJ2B0a(drawable, matrix, f10, f11);
        }
    }

    public ImageViewTouchBase(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new p044bb.MY3jR();
        this.vo5p9AUA = new Matrix();
        this.gmzPK = new Matrix();
        this.xINpNt2d = new Handler();
        this.fdmP9GD = null;
        this.vskcqLTQ = false;
        this.pz7TsV = -1.0f;
        this.dNE3s = -1.0f;
        this.ca3iT = new Matrix();
        this.bBHqyf = new float[9];
        this.xnFvJEz = -1;
        this.cOkM2 = -1;
        this.sRtu3PUY = new PointF();
        this.ytgMq = LNd998w.NONE;
        this.kEFka3 = 200;
        this.nhkrxQ = new RectF();
        this.gzG2nSGx = new RectF();
        this.aunfN = new RectF();
        uYRSwDm(context, attributeSet, i10);
    }

    public void mTWLV() {
    }

    public void ivfTYNl(Drawable drawable) {
    }

    public void jAM6dcNA(float f10) {
    }

    public void rtsRj(float f10) {
    }

    public void setOnDrawableChangedListener(N1vNRFSd n1vNRFSd) {
    }

    public void setOnLayoutChangeListener(XbU7b xbU7b) {
    }

    public void osx7Pl0E(int i10, int i11, int i12, int i13) {
    }
}
