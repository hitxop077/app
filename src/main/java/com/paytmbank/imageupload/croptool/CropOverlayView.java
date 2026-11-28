package com.paytmbank.imageupload.croptool;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import java.util.Arrays;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class CropOverlayView extends View {
    public int aunfN;
    public int bBHqyf;
    public PBCropImageView.RFQ3AA8 c7YX1WU9;
    public float cOkM2;
    public final RectF ca3iT;
    public Paint dNE3s;
    public boolean egwiL;
    public Paint fdmP9GD;
    public final LNd998w gmzPK;
    public int gzG2nSGx;
    public Path i2VlO;
    public final Rect jac3rpKK;
    public N1vNRFSd kEFka3;
    public float lw3QOa;
    public float lxTJQA;
    public boolean nhkrxQ;
    public ScaleGestureDetector njNibPNp;
    public Paint pz7TsV;
    public float qLTwSRg;
    public float sRtu3PUY;
    public PBCropImageView.AAnYcst unpHX;
    public boolean vo5p9AUA;
    public Paint vskcqLTQ;
    public final RectF xINpNt2d;
    public int xnFvJEz;
    public float ytgMq;
    public MY3jR zYD7SXW6;
    public final float[] zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        public AAnYcst() {
        }

        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            RectF rectFMTWLV = CropOverlayView.this.gmzPK.mTWLV();
            float focusX = scaleGestureDetector.getFocusX();
            float focusY = scaleGestureDetector.getFocusY();
            float currentSpanY = scaleGestureDetector.getCurrentSpanY() / 2.0f;
            float currentSpanX = scaleGestureDetector.getCurrentSpanX() / 2.0f;
            float f10 = focusY - currentSpanY;
            float f11 = focusX - currentSpanX;
            float f12 = focusX + currentSpanX;
            float f13 = focusY + currentSpanY;
            if (f11 >= f12 || f10 > f13 || f11 < 0.0f || f12 > CropOverlayView.this.gmzPK.q1ORKN() || f10 < 0.0f || f13 > CropOverlayView.this.gmzPK.zPJpxWz()) {
                return true;
            }
            rectFMTWLV.set(f11, f10, f12, f13);
            CropOverlayView.this.gmzPK.ivfTYNl(rectFMTWLV);
            CropOverlayView.this.invalidate();
            return true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void a(boolean z10);
    }

    public CropOverlayView(Context context) {
        this(context, null);
    }

    public static Paint aXYSYCVY(int i10) {
        Paint paint = new Paint();
        paint.setColor(i10);
        return paint;
    }

    public static Paint eszJ2B0a(float f10, int i10) {
        if (f10 <= 0.0f) {
            return null;
        }
        Paint paint = new Paint();
        paint.setColor(i10);
        paint.setStrokeWidth(f10);
        paint.setStyle(Paint.Style.STROKE);
        paint.setAntiAlias(true);
        return paint;
    }

    public final void dUI84(boolean z10) {
        try {
            MY3jR mY3jR = this.zYD7SXW6;
            if (mY3jR != null) {
                mY3jR.a(z10);
            }
        } catch (Exception unused) {
        }
    }

    public void eLbhX59K() {
        RectF cropWindowRect = getCropWindowRect();
        uTIfLNK0(cropWindowRect);
        this.gmzPK.ivfTYNl(cropWindowRect);
    }

    public int getAspectRatioX() {
        return this.gzG2nSGx;
    }

    public int getAspectRatioY() {
        return this.aunfN;
    }

    public PBCropImageView.AAnYcst getCropShape() {
        return this.unpHX;
    }

    public RectF getCropWindowRect() {
        return this.gmzPK.mTWLV();
    }

    public PBCropImageView.RFQ3AA8 getGuidelines() {
        return this.c7YX1WU9;
    }

    public Rect getInitialCropWindowRect() {
        return this.jac3rpKK;
    }

    public void ivfTYNl(float f10, float f11, float f12, float f13) {
        this.gmzPK.zDWsfFRp(f10, f11, f12, f13);
    }

    public final boolean jAM6dcNA() {
        float[] fArr = this.zigsCJW;
        return (fArr[0] == fArr[6] || fArr[1] == fArr[7]) ? false : true;
    }

    public boolean mTWLV() {
        return this.nhkrxQ;
    }

    public void oZ7qYn(float[] fArr, int i10, int i11) {
        if (fArr == null || !Arrays.equals(this.zigsCJW, fArr)) {
            if (fArr == null) {
                Arrays.fill(this.zigsCJW, 0.0f);
            } else {
                System.arraycopy(fArr, 0, this.zigsCJW, 0, fArr.length);
            }
            this.bBHqyf = i10;
            this.xnFvJEz = i11;
            RectF rectFMTWLV = this.gmzPK.mTWLV();
            if (rectFMTWLV.width() == 0.0f || rectFMTWLV.height() == 0.0f) {
                zPJpxWz();
            }
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        osx7Pl0E(canvas);
        if (this.gmzPK.rtsRj()) {
            PBCropImageView.RFQ3AA8 rfq3aa8 = this.c7YX1WU9;
            if (rfq3aa8 == PBCropImageView.RFQ3AA8.ON) {
                rJCQt16(canvas);
            } else if (rfq3aa8 == PBCropImageView.RFQ3AA8.ON_TOUCH && this.kEFka3 != null) {
                rJCQt16(canvas);
            }
        }
        q1ORKN(canvas);
        yxejkub(canvas);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isEnabled()) {
            return false;
        }
        if (this.vo5p9AUA) {
            this.njNibPNp.onTouchEvent(motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            zDWsfFRp(motionEvent.getX(), motionEvent.getY());
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                qLLw0g(motionEvent.getX(), motionEvent.getY());
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        rtsRj();
        return true;
    }

    public final void osx7Pl0E(Canvas canvas) {
        RectF rectFMTWLV = this.gmzPK.mTWLV();
        float fMax = Math.max(RFQ3AA8.eTQUrp(this.zigsCJW), 0.0f);
        float fMax2 = Math.max(RFQ3AA8.wtGiK9b(this.zigsCJW), 0.0f);
        float fMin = Math.min(RFQ3AA8.nyeBEo(this.zigsCJW), getWidth());
        float fMin2 = Math.min(RFQ3AA8.eszJ2B0a(this.zigsCJW), getHeight());
        if (this.unpHX != PBCropImageView.AAnYcst.RECTANGLE) {
            this.i2VlO.reset();
            this.xINpNt2d.set(rectFMTWLV.left, rectFMTWLV.top, rectFMTWLV.right, rectFMTWLV.bottom);
            this.i2VlO.addOval(this.xINpNt2d, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.i2VlO, Region.Op.XOR);
            canvas.drawRect(fMax, fMax2, fMin, fMin2, this.dNE3s);
            canvas.restore();
            return;
        }
        if (!jAM6dcNA()) {
            canvas.drawRect(fMax, fMax2, fMin, rectFMTWLV.top, this.dNE3s);
            canvas.drawRect(fMax, rectFMTWLV.bottom, fMin, fMin2, this.dNE3s);
            canvas.drawRect(fMax, rectFMTWLV.top, rectFMTWLV.left, rectFMTWLV.bottom, this.dNE3s);
            canvas.drawRect(rectFMTWLV.right, rectFMTWLV.top, fMin, rectFMTWLV.bottom, this.dNE3s);
            return;
        }
        this.i2VlO.reset();
        Path path = this.i2VlO;
        float[] fArr = this.zigsCJW;
        path.moveTo(fArr[0], fArr[1]);
        Path path2 = this.i2VlO;
        float[] fArr2 = this.zigsCJW;
        path2.lineTo(fArr2[2], fArr2[3]);
        Path path3 = this.i2VlO;
        float[] fArr3 = this.zigsCJW;
        path3.lineTo(fArr3[4], fArr3[5]);
        Path path4 = this.i2VlO;
        float[] fArr4 = this.zigsCJW;
        path4.lineTo(fArr4[6], fArr4[7]);
        this.i2VlO.close();
        canvas.save();
        canvas.clipPath(this.i2VlO, Region.Op.INTERSECT);
        canvas.clipRect(rectFMTWLV, Region.Op.XOR);
        canvas.drawRect(fMax, fMax2, fMin, fMin2, this.dNE3s);
        canvas.restore();
    }

    public void oyaOvpOs() {
        if (this.egwiL) {
            setCropWindowRect(RFQ3AA8.aXYSYCVY);
            zPJpxWz();
            invalidate();
        }
    }

    public final void q1ORKN(Canvas canvas) {
        Paint paint = this.fdmP9GD;
        if (paint != null) {
            float strokeWidth = paint.getStrokeWidth();
            RectF rectFMTWLV = this.gmzPK.mTWLV();
            float f10 = strokeWidth / 2.0f;
            rectFMTWLV.inset(f10, f10);
            if (this.unpHX == PBCropImageView.AAnYcst.RECTANGLE) {
                canvas.drawRect(rectFMTWLV, this.fdmP9GD);
            } else {
                canvas.drawOval(rectFMTWLV, this.fdmP9GD);
            }
        }
    }

    public final void qLLw0g(float f10, float f11) {
        if (this.kEFka3 != null) {
            float f12 = this.qLTwSRg;
            RectF rectFMTWLV = this.gmzPK.mTWLV();
            if (rjljd6i(rectFMTWLV)) {
                f12 = 0.0f;
            }
            this.kEFka3.osx7Pl0E(rectFMTWLV, f10, f11, this.ca3iT, this.bBHqyf, this.xnFvJEz, f12, this.nhkrxQ, this.lxTJQA);
            this.gmzPK.ivfTYNl(rectFMTWLV);
            dUI84(true);
            invalidate();
        }
    }

    public final void rJCQt16(Canvas canvas) {
        if (this.pz7TsV != null) {
            Paint paint = this.fdmP9GD;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            RectF rectFMTWLV = this.gmzPK.mTWLV();
            rectFMTWLV.inset(strokeWidth, strokeWidth);
            float fWidth = rectFMTWLV.width() / 3.0f;
            float fHeight = rectFMTWLV.height() / 3.0f;
            if (this.unpHX != PBCropImageView.AAnYcst.OVAL) {
                float f10 = rectFMTWLV.left + fWidth;
                float f11 = rectFMTWLV.right - fWidth;
                canvas.drawLine(f10, rectFMTWLV.top, f10, rectFMTWLV.bottom, this.pz7TsV);
                canvas.drawLine(f11, rectFMTWLV.top, f11, rectFMTWLV.bottom, this.pz7TsV);
                float f12 = rectFMTWLV.top + fHeight;
                float f13 = rectFMTWLV.bottom - fHeight;
                canvas.drawLine(rectFMTWLV.left, f12, rectFMTWLV.right, f12, this.pz7TsV);
                canvas.drawLine(rectFMTWLV.left, f13, rectFMTWLV.right, f13, this.pz7TsV);
                return;
            }
            float fWidth2 = (rectFMTWLV.width() / 2.0f) - strokeWidth;
            float fHeight2 = (rectFMTWLV.height() / 2.0f) - strokeWidth;
            float f14 = rectFMTWLV.left + fWidth;
            float f15 = rectFMTWLV.right - fWidth;
            float fSin = (float) (((double) fHeight2) * Math.sin(Math.acos((fWidth2 - fWidth) / fWidth2)));
            canvas.drawLine(f14, (rectFMTWLV.top + fHeight2) - fSin, f14, (rectFMTWLV.bottom - fHeight2) + fSin, this.pz7TsV);
            canvas.drawLine(f15, (rectFMTWLV.top + fHeight2) - fSin, f15, (rectFMTWLV.bottom - fHeight2) + fSin, this.pz7TsV);
            float f16 = rectFMTWLV.top + fHeight;
            float f17 = rectFMTWLV.bottom - fHeight;
            float fCos = (float) (((double) fWidth2) * Math.cos(Math.asin((fHeight2 - fHeight) / fHeight2)));
            canvas.drawLine((rectFMTWLV.left + fWidth2) - fCos, f16, (rectFMTWLV.right - fWidth2) + fCos, f16, this.pz7TsV);
            canvas.drawLine((rectFMTWLV.left + fWidth2) - fCos, f17, (rectFMTWLV.right - fWidth2) + fCos, f17, this.pz7TsV);
        }
    }

    public final boolean rjljd6i(RectF rectF) {
        float f10;
        float f11;
        float fETQUrp = RFQ3AA8.eTQUrp(this.zigsCJW);
        float fWtGiK9b = RFQ3AA8.wtGiK9b(this.zigsCJW);
        float fNyeBEo = RFQ3AA8.nyeBEo(this.zigsCJW);
        float fEszJ2B0a = RFQ3AA8.eszJ2B0a(this.zigsCJW);
        if (!jAM6dcNA()) {
            this.ca3iT.set(fETQUrp, fWtGiK9b, fNyeBEo, fEszJ2B0a);
            return false;
        }
        float[] fArr = this.zigsCJW;
        float f12 = fArr[0];
        float f13 = fArr[1];
        float f14 = fArr[4];
        float f15 = fArr[5];
        float f16 = fArr[6];
        float f17 = fArr[7];
        if (f17 < f13) {
            f11 = fArr[3];
            if (f13 < f11) {
                f14 = fArr[2];
                f12 = f14;
                f10 = f16;
                f13 = f11;
                f11 = f15;
                f15 = f17;
            } else {
                f12 = fArr[2];
                f10 = f14;
                f14 = f12;
            }
        } else {
            float f18 = fArr[3];
            if (f13 > f18) {
                f10 = fArr[2];
                f14 = f16;
                f15 = f18;
                f11 = f13;
                f13 = f17;
            } else {
                f15 = f13;
                f13 = f15;
                f10 = f12;
                f12 = f16;
                f11 = f17;
            }
        }
        float f19 = (f11 - f15) / (f12 - f10);
        float f20 = (-1.0f) / f19;
        float f21 = f15 - (f19 * f10);
        float f22 = f15 - (f10 * f20);
        float f23 = f13 - (f19 * f14);
        float f24 = f13 - (f14 * f20);
        float fCenterY = rectF.centerY() - rectF.top;
        float fCenterX = rectF.centerX();
        float f25 = rectF.left;
        float f26 = fCenterY / (fCenterX - f25);
        float f27 = -f26;
        float f28 = rectF.top;
        float f29 = f28 - (f25 * f26);
        float f30 = rectF.right;
        float f31 = f28 - (f27 * f30);
        float f32 = f19 - f26;
        float f33 = (f29 - f21) / f32;
        float fMax = Math.max(fETQUrp, f33 < f30 ? f33 : fETQUrp);
        float f34 = (f29 - f22) / (f20 - f26);
        if (f34 >= rectF.right) {
            f34 = fMax;
        }
        float fMax2 = Math.max(fMax, f34);
        float f35 = f20 - f27;
        float f36 = (f31 - f24) / f35;
        float fMax3 = Math.max(fMax2, f36 < rectF.right ? f36 : fMax2);
        float f37 = (f31 - f22) / f35;
        if (f37 <= rectF.left) {
            f37 = fNyeBEo;
        }
        float fMin = Math.min(fNyeBEo, f37);
        float f38 = (f31 - f23) / (f19 - f27);
        if (f38 <= rectF.left) {
            f38 = fMin;
        }
        float fMin2 = Math.min(fMin, f38);
        float f39 = (f29 - f23) / f32;
        if (f39 <= rectF.left) {
            f39 = fMin2;
        }
        float fMin3 = Math.min(fMin2, f39);
        float fMax4 = Math.max(fWtGiK9b, Math.max((f19 * fMax3) + f21, (f20 * fMin3) + f22));
        float fMin4 = Math.min(fEszJ2B0a, Math.min((f20 * fMax3) + f24, (f19 * fMin3) + f23));
        RectF rectF2 = this.ca3iT;
        rectF2.left = fMax3;
        rectF2.top = fMax4;
        rectF2.right = fMin3;
        rectF2.bottom = fMin4;
        return true;
    }

    public final void rtsRj() {
        if (this.kEFka3 != null) {
            this.kEFka3 = null;
            dUI84(false);
            invalidate();
        }
    }

    public void setAspectRatioX(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
        }
        if (this.gzG2nSGx != i10) {
            this.gzG2nSGx = i10;
            this.lxTJQA = i10 / this.aunfN;
            if (this.egwiL) {
                zPJpxWz();
                invalidate();
            }
        }
    }

    public void setAspectRatioY(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
        }
        if (this.aunfN != i10) {
            this.aunfN = i10;
            this.lxTJQA = this.gzG2nSGx / i10;
            if (this.egwiL) {
                zPJpxWz();
                invalidate();
            }
        }
    }

    public void setCropShape(PBCropImageView.AAnYcst aAnYcst) {
        if (this.unpHX != aAnYcst) {
            this.unpHX = aAnYcst;
            invalidate();
        }
    }

    public void setCropWindowChangeListener(MY3jR mY3jR) {
        this.zYD7SXW6 = mY3jR;
    }

    public void setCropWindowRect(RectF rectF) {
        this.gmzPK.ivfTYNl(rectF);
    }

    public void setFixedAspectRatio(boolean z10) {
        if (this.nhkrxQ != z10) {
            this.nhkrxQ = z10;
            if (this.egwiL) {
                zPJpxWz();
                invalidate();
            }
        }
    }

    public void setGuidelines(PBCropImageView.RFQ3AA8 rfq3aa8) {
        if (this.c7YX1WU9 != rfq3aa8) {
            this.c7YX1WU9 = rfq3aa8;
            if (this.egwiL) {
                invalidate();
            }
        }
    }

    public void setInitialAttributeValues(e eVar) {
        this.gmzPK.osx7Pl0E(eVar);
        setCropShape(eVar.njNibPNp);
        setSnapRadius(eVar.vo5p9AUA);
        setGuidelines(eVar.zYD7SXW6);
        setFixedAspectRatio(eVar.ca3iT);
        setAspectRatioX(eVar.bBHqyf);
        setAspectRatioY(eVar.xnFvJEz);
        uYRSwDm(eVar.dNE3s);
        this.lw3QOa = eVar.gmzPK;
        this.ytgMq = eVar.zigsCJW;
        this.fdmP9GD = eszJ2B0a(eVar.cOkM2, eVar.sRtu3PUY);
        this.cOkM2 = eVar.lw3QOa;
        this.sRtu3PUY = eVar.qLTwSRg;
        this.vskcqLTQ = eszJ2B0a(eVar.ytgMq, eVar.kEFka3);
        this.pz7TsV = eszJ2B0a(eVar.nhkrxQ, eVar.gzG2nSGx);
        this.dNE3s = aXYSYCVY(eVar.aunfN);
    }

    public void setInitialCropWindowRect(Rect rect) {
        Rect rect2 = this.jac3rpKK;
        if (rect == null) {
            rect = RFQ3AA8.eszJ2B0a;
        }
        rect2.set(rect);
        if (this.egwiL) {
            zPJpxWz();
            invalidate();
            dUI84(false);
        }
    }

    public void setSnapRadius(float f10) {
        this.qLTwSRg = f10;
    }

    public final void uTIfLNK0(RectF rectF) {
        if (rectF.width() < this.gmzPK.yxejkub()) {
            float fYxejkub = (this.gmzPK.yxejkub() - rectF.width()) / 2.0f;
            rectF.left -= fYxejkub;
            rectF.right += fYxejkub;
        }
        if (rectF.height() < this.gmzPK.uYRSwDm()) {
            float fUYRSwDm = (this.gmzPK.uYRSwDm() - rectF.height()) / 2.0f;
            rectF.top -= fUYRSwDm;
            rectF.bottom += fUYRSwDm;
        }
        if (rectF.width() > this.gmzPK.q1ORKN()) {
            float fWidth = (rectF.width() - this.gmzPK.q1ORKN()) / 2.0f;
            rectF.left += fWidth;
            rectF.right -= fWidth;
        }
        if (rectF.height() > this.gmzPK.zPJpxWz()) {
            float fHeight = (rectF.height() - this.gmzPK.zPJpxWz()) / 2.0f;
            rectF.top += fHeight;
            rectF.bottom -= fHeight;
        }
        rjljd6i(rectF);
        if (this.ca3iT.width() > 0.0f && this.ca3iT.height() > 0.0f) {
            float fMax = Math.max(this.ca3iT.left, 0.0f);
            float fMax2 = Math.max(this.ca3iT.top, 0.0f);
            float fMin = Math.min(this.ca3iT.right, getWidth());
            float fMin2 = Math.min(this.ca3iT.bottom, getHeight());
            if (rectF.left < fMax) {
                rectF.left = fMax;
            }
            if (rectF.top < fMax2) {
                rectF.top = fMax2;
            }
            if (rectF.right > fMin) {
                rectF.right = fMin;
            }
            if (rectF.bottom > fMin2) {
                rectF.bottom = fMin2;
            }
        }
        if (!this.nhkrxQ || Math.abs(rectF.width() - (rectF.height() * this.lxTJQA)) <= 0.1d) {
            return;
        }
        if (rectF.width() > rectF.height() * this.lxTJQA) {
            float fAbs = Math.abs((rectF.height() * this.lxTJQA) - rectF.width()) / 2.0f;
            rectF.left += fAbs;
            rectF.right -= fAbs;
        } else {
            float fAbs2 = Math.abs((rectF.width() / this.lxTJQA) - rectF.height()) / 2.0f;
            rectF.top += fAbs2;
            rectF.bottom -= fAbs2;
        }
    }

    public boolean uYRSwDm(boolean z10) {
        if (this.vo5p9AUA == z10) {
            return false;
        }
        this.vo5p9AUA = z10;
        if (!z10 || this.njNibPNp != null) {
            return true;
        }
        this.njNibPNp = new ScaleGestureDetector(getContext(), new AAnYcst());
        return true;
    }

    public final void yxejkub(Canvas canvas) {
        if (this.vskcqLTQ != null) {
            Paint paint = this.fdmP9GD;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            float strokeWidth2 = this.vskcqLTQ.getStrokeWidth();
            float f10 = strokeWidth2 / 2.0f;
            float f11 = (this.unpHX == PBCropImageView.AAnYcst.RECTANGLE ? this.cOkM2 : 0.0f) + f10;
            RectF rectFMTWLV = this.gmzPK.mTWLV();
            rectFMTWLV.inset(f11, f11);
            float f12 = (strokeWidth2 - strokeWidth) / 2.0f;
            float f13 = f10 + f12;
            float f14 = rectFMTWLV.left - f12;
            float f15 = rectFMTWLV.top;
            canvas.drawLine(f14, f15 - f13, f14, f15 + this.sRtu3PUY, this.vskcqLTQ);
            float f16 = rectFMTWLV.left;
            float f17 = rectFMTWLV.top - f12;
            canvas.drawLine(f16 - f13, f17, f16 + this.sRtu3PUY, f17, this.vskcqLTQ);
            float f18 = rectFMTWLV.right + f12;
            float f19 = rectFMTWLV.top;
            canvas.drawLine(f18, f19 - f13, f18, f19 + this.sRtu3PUY, this.vskcqLTQ);
            float f20 = rectFMTWLV.right;
            float f21 = rectFMTWLV.top - f12;
            canvas.drawLine(f20 + f13, f21, f20 - this.sRtu3PUY, f21, this.vskcqLTQ);
            float f22 = rectFMTWLV.left - f12;
            float f23 = rectFMTWLV.bottom;
            canvas.drawLine(f22, f23 + f13, f22, f23 - this.sRtu3PUY, this.vskcqLTQ);
            float f24 = rectFMTWLV.left;
            float f25 = rectFMTWLV.bottom + f12;
            canvas.drawLine(f24 - f13, f25, f24 + this.sRtu3PUY, f25, this.vskcqLTQ);
            float f26 = rectFMTWLV.right + f12;
            float f27 = rectFMTWLV.bottom;
            canvas.drawLine(f26, f27 + f13, f26, f27 - this.sRtu3PUY, this.vskcqLTQ);
            float f28 = rectFMTWLV.right;
            float f29 = rectFMTWLV.bottom + f12;
            canvas.drawLine(f28 + f13, f29, f28 - this.sRtu3PUY, f29, this.vskcqLTQ);
        }
    }

    public final void zDWsfFRp(float f10, float f11) {
        N1vNRFSd n1vNRFSdELbhX59K = this.gmzPK.eLbhX59K(f10, f11, this.lw3QOa, this.unpHX);
        this.kEFka3 = n1vNRFSdELbhX59K;
        if (n1vNRFSdELbhX59K != null) {
            invalidate();
        }
    }

    public final void zPJpxWz() {
        float fMax = Math.max(RFQ3AA8.eTQUrp(this.zigsCJW), 0.0f);
        float fMax2 = Math.max(RFQ3AA8.wtGiK9b(this.zigsCJW), 0.0f);
        float fMin = Math.min(RFQ3AA8.nyeBEo(this.zigsCJW), getWidth());
        float fMin2 = Math.min(RFQ3AA8.eszJ2B0a(this.zigsCJW), getHeight());
        if (fMin <= fMax || fMin2 <= fMax2) {
            return;
        }
        RectF rectF = new RectF();
        this.egwiL = true;
        float f10 = this.ytgMq;
        float f11 = fMin - fMax;
        float f12 = f10 * f11;
        float f13 = fMin2 - fMax2;
        float f14 = f10 * f13;
        if (this.jac3rpKK.width() > 0 && this.jac3rpKK.height() > 0) {
            rectF.left = (this.jac3rpKK.left / this.gmzPK.jAM6dcNA()) + fMax;
            rectF.top = (this.jac3rpKK.top / this.gmzPK.rJCQt16()) + fMax2;
            rectF.right = rectF.left + (this.jac3rpKK.width() / this.gmzPK.jAM6dcNA());
            rectF.bottom = rectF.top + (this.jac3rpKK.height() / this.gmzPK.rJCQt16());
            rectF.left = Math.max(fMax, rectF.left);
            rectF.top = Math.max(fMax2, rectF.top);
            rectF.right = Math.min(fMin, rectF.right);
            rectF.bottom = Math.min(fMin2, rectF.bottom);
        } else if (!this.nhkrxQ || fMin <= fMax || fMin2 <= fMax2) {
            rectF.left = fMax + f12;
            rectF.top = fMax2 + f14;
            rectF.right = fMin - f12;
            rectF.bottom = fMin2 - f14;
        } else if (f11 / f13 > this.lxTJQA) {
            rectF.top = fMax2 + f14;
            rectF.bottom = fMin2 - f14;
            float width = getWidth() / 2.0f;
            this.lxTJQA = this.gzG2nSGx / this.aunfN;
            float fMax3 = Math.max(this.gmzPK.yxejkub(), rectF.height() * this.lxTJQA) / 2.0f;
            rectF.left = width - fMax3;
            rectF.right = width + fMax3;
        } else {
            rectF.left = fMax + f12;
            rectF.right = fMin - f12;
            float height = getHeight() / 2.0f;
            float fMax4 = Math.max(this.gmzPK.uYRSwDm(), rectF.width() / this.lxTJQA) / 2.0f;
            rectF.top = height - fMax4;
            rectF.bottom = height + fMax4;
        }
        uTIfLNK0(rectF);
        this.gmzPK.ivfTYNl(rectF);
    }

    public CropOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.gmzPK = new LNd998w();
        this.xINpNt2d = new RectF();
        this.i2VlO = new Path();
        this.zigsCJW = new float[8];
        this.ca3iT = new RectF();
        this.lxTJQA = this.gzG2nSGx / this.aunfN;
        this.jac3rpKK = new Rect();
    }
}
