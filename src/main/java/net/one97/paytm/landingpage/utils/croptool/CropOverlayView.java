package net.one97.paytm.landingpage.utils.croptool;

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
/* JADX INFO: loaded from: classes12.dex */
public class CropOverlayView extends View {
    public int aunfN;
    public int bBHqyf;
    public CropImageView.LNd998w c7YX1WU9;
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
    public CropImageView.RFQ3AA8 unpHX;
    public boolean vo5p9AUA;
    public Paint vskcqLTQ;
    public final RectF xINpNt2d;
    public int xnFvJEz;
    public float ytgMq;
    public MY3jR zYD7SXW6;
    public final float[] zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends ScaleGestureDetector.SimpleOnScaleGestureListener {
        @Override // android.view.ScaleGestureDetector.SimpleOnScaleGestureListener, android.view.ScaleGestureDetector.OnScaleGestureListener
        public boolean onScale(ScaleGestureDetector scaleGestureDetector) {
            RectF rectFOZ7qYn = CropOverlayView.this.gmzPK.oZ7qYn();
            float focusX = scaleGestureDetector.getFocusX();
            float focusY = scaleGestureDetector.getFocusY();
            float currentSpanY = scaleGestureDetector.getCurrentSpanY() / 2.0f;
            float currentSpanX = scaleGestureDetector.getCurrentSpanX() / 2.0f;
            float f10 = focusY - currentSpanY;
            float f11 = focusX - currentSpanX;
            float f12 = focusX + currentSpanX;
            float f13 = focusY + currentSpanY;
            if (f11 >= f12 || f10 > f13 || f11 < 0.0f || f12 > CropOverlayView.this.gmzPK.eLbhX59K() || f10 < 0.0f || f13 > CropOverlayView.this.gmzPK.aXYSYCVY()) {
                return true;
            }
            rectFOZ7qYn.set(f11, f10, f12, f13);
            CropOverlayView.this.gmzPK.oyaOvpOs(rectFOZ7qYn);
            CropOverlayView.this.invalidate();
            return true;
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public interface MY3jR {
        void eszJ2B0a(boolean z10);
    }

    public CropOverlayView(Context context) {
        this(context, null);
    }

    public static Paint qLLw0g(float f10, int i10) {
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

    public static Paint zPJpxWz(int i10) {
        Paint paint = new Paint();
        paint.setColor(i10);
        return paint;
    }

    public final boolean aXYSYCVY(RectF rectF) {
        float f10;
        float f11;
        float fBsO5Vo = RFQ3AA8.bsO5Vo(this.zigsCJW);
        float fC1pvtY = RFQ3AA8.c1pvtY(this.zigsCJW);
        float fSMxPLer = RFQ3AA8.sMxPLer(this.zigsCJW);
        float fRJCQt16 = RFQ3AA8.rJCQt16(this.zigsCJW);
        if (!uYRSwDm()) {
            this.ca3iT.set(fBsO5Vo, fC1pvtY, fSMxPLer, fRJCQt16);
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
            float f18 = fArr[3];
            if (f13 < f18) {
                f14 = fArr[2];
                f12 = f14;
                f13 = f15;
                f11 = f16;
                f15 = f18;
                f10 = f17;
            } else {
                f12 = fArr[2];
                f11 = f14;
                f14 = f12;
                f15 = f13;
                f13 = f18;
                f10 = f15;
            }
        } else {
            f10 = fArr[3];
            if (f13 > f10) {
                f11 = fArr[2];
                f14 = f16;
                f15 = f17;
            } else {
                f11 = f12;
                f10 = f13;
                f12 = f16;
                f13 = f17;
            }
        }
        float f19 = (f13 - f10) / (f12 - f11);
        float f20 = (-1.0f) / f19;
        float f21 = f10 - (f19 * f11);
        float f22 = f10 - (f11 * f20);
        float f23 = f15 - (f19 * f14);
        float f24 = f15 - (f14 * f20);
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
        float fMax = Math.max(fBsO5Vo, f33 < f30 ? f33 : fBsO5Vo);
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
            f37 = fSMxPLer;
        }
        float fMin = Math.min(fSMxPLer, f37);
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
        float fMax4 = Math.max(fC1pvtY, Math.max((f19 * fMax3) + f21, (f20 * fMin3) + f22));
        float fMin4 = Math.min(fRJCQt16, Math.min((f20 * fMax3) + f24, (f19 * fMin3) + f23));
        RectF rectF2 = this.ca3iT;
        rectF2.left = fMax3;
        rectF2.top = fMax4;
        rectF2.right = fMin3;
        rectF2.bottom = fMin4;
        return true;
    }

    public final void dUI84(Canvas canvas) {
        if (this.pz7TsV != null) {
            Paint paint = this.fdmP9GD;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            RectF rectFOZ7qYn = this.gmzPK.oZ7qYn();
            rectFOZ7qYn.inset(strokeWidth, strokeWidth);
            float fWidth = rectFOZ7qYn.width() / 3.0f;
            float fHeight = rectFOZ7qYn.height() / 3.0f;
            if (this.unpHX != CropImageView.RFQ3AA8.OVAL) {
                float f10 = rectFOZ7qYn.left + fWidth;
                float f11 = rectFOZ7qYn.right - fWidth;
                canvas.drawLine(f10, rectFOZ7qYn.top, f10, rectFOZ7qYn.bottom, this.pz7TsV);
                canvas.drawLine(f11, rectFOZ7qYn.top, f11, rectFOZ7qYn.bottom, this.pz7TsV);
                float f12 = rectFOZ7qYn.top + fHeight;
                float f13 = rectFOZ7qYn.bottom - fHeight;
                canvas.drawLine(rectFOZ7qYn.left, f12, rectFOZ7qYn.right, f12, this.pz7TsV);
                canvas.drawLine(rectFOZ7qYn.left, f13, rectFOZ7qYn.right, f13, this.pz7TsV);
                return;
            }
            float fWidth2 = (rectFOZ7qYn.width() / 2.0f) - strokeWidth;
            float fHeight2 = (rectFOZ7qYn.height() / 2.0f) - strokeWidth;
            float f14 = rectFOZ7qYn.left + fWidth;
            float f15 = rectFOZ7qYn.right - fWidth;
            float fSin = (float) (((double) fHeight2) * Math.sin(Math.acos((fWidth2 - fWidth) / fWidth2)));
            canvas.drawLine(f14, (rectFOZ7qYn.top + fHeight2) - fSin, f14, (rectFOZ7qYn.bottom - fHeight2) + fSin, this.pz7TsV);
            canvas.drawLine(f15, (rectFOZ7qYn.top + fHeight2) - fSin, f15, (rectFOZ7qYn.bottom - fHeight2) + fSin, this.pz7TsV);
            float f16 = rectFOZ7qYn.top + fHeight;
            float f17 = rectFOZ7qYn.bottom - fHeight;
            float fCos = (float) (((double) fWidth2) * Math.cos(Math.asin((fHeight2 - fHeight) / fHeight2)));
            canvas.drawLine((rectFOZ7qYn.left + fWidth2) - fCos, f16, (rectFOZ7qYn.right - fWidth2) + fCos, f16, this.pz7TsV);
            canvas.drawLine((rectFOZ7qYn.left + fWidth2) - fCos, f17, (rectFOZ7qYn.right - fWidth2) + fCos, f17, this.pz7TsV);
        }
    }

    public final void eLbhX59K(boolean z10) {
        try {
            MY3jR mY3jR = this.zYD7SXW6;
            if (mY3jR != null) {
                mY3jR.eszJ2B0a(z10);
            }
        } catch (Exception unused) {
        }
    }

    public int getAspectRatioX() {
        return this.gzG2nSGx;
    }

    public int getAspectRatioY() {
        return this.aunfN;
    }

    public CropImageView.RFQ3AA8 getCropShape() {
        return this.unpHX;
    }

    public RectF getCropWindowRect() {
        return this.gmzPK.oZ7qYn();
    }

    public CropImageView.LNd998w getGuidelines() {
        return this.c7YX1WU9;
    }

    public Rect getInitialCropWindowRect() {
        return this.jac3rpKK;
    }

    public final void ivfTYNl(Canvas canvas) {
        Paint paint = this.fdmP9GD;
        if (paint != null) {
            float strokeWidth = paint.getStrokeWidth();
            RectF rectFOZ7qYn = this.gmzPK.oZ7qYn();
            float f10 = strokeWidth / 2.0f;
            rectFOZ7qYn.inset(f10, f10);
            if (this.unpHX == CropImageView.RFQ3AA8.RECTANGLE) {
                canvas.drawRect(rectFOZ7qYn, this.fdmP9GD);
            } else {
                canvas.drawOval(rectFOZ7qYn, this.fdmP9GD);
            }
        }
    }

    public void jAM6dcNA() {
        if (this.egwiL) {
            setCropWindowRect(RFQ3AA8.aXYSYCVY);
            q1ORKN();
            invalidate();
        }
    }

    public final void mTWLV(float f10, float f11) {
        if (this.kEFka3 != null) {
            float f12 = this.qLTwSRg;
            RectF rectFOZ7qYn = this.gmzPK.oZ7qYn();
            if (aXYSYCVY(rectFOZ7qYn)) {
                f12 = 0.0f;
            }
            this.kEFka3.uTIfLNK0(rectFOZ7qYn, f10, f11, this.ca3iT, this.bBHqyf, this.xnFvJEz, f12, this.nhkrxQ, this.lxTJQA);
            this.gmzPK.oyaOvpOs(rectFOZ7qYn);
            eLbhX59K(true);
            invalidate();
        }
    }

    public final void oZ7qYn(RectF rectF) {
        if (rectF.width() < this.gmzPK.ivfTYNl()) {
            float fIvfTYNl = (this.gmzPK.ivfTYNl() - rectF.width()) / 2.0f;
            rectF.left -= fIvfTYNl;
            rectF.right += fIvfTYNl;
        }
        if (rectF.height() < this.gmzPK.zDWsfFRp()) {
            float fZDWsfFRp = (this.gmzPK.zDWsfFRp() - rectF.height()) / 2.0f;
            rectF.top -= fZDWsfFRp;
            rectF.bottom += fZDWsfFRp;
        }
        if (rectF.width() > this.gmzPK.eLbhX59K()) {
            float fWidth = (rectF.width() - this.gmzPK.eLbhX59K()) / 2.0f;
            rectF.left += fWidth;
            rectF.right -= fWidth;
        }
        if (rectF.height() > this.gmzPK.aXYSYCVY()) {
            float fHeight = (rectF.height() - this.gmzPK.aXYSYCVY()) / 2.0f;
            rectF.top += fHeight;
            rectF.bottom -= fHeight;
        }
        aXYSYCVY(rectF);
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

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        CropImageView.LNd998w lNd998w;
        super.onDraw(canvas);
        zDWsfFRp(canvas);
        if (this.gmzPK.n84TFkA9() && ((lNd998w = this.c7YX1WU9) == CropImageView.LNd998w.ON || (lNd998w == CropImageView.LNd998w.ON_TOUCH && this.kEFka3 != null))) {
            dUI84(canvas);
        }
        ivfTYNl(canvas);
        osx7Pl0E(canvas);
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
            yxejkub(motionEvent.getX(), motionEvent.getY());
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                mTWLV(motionEvent.getX(), motionEvent.getY());
                getParent().requestDisallowInterceptTouchEvent(true);
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        getParent().requestDisallowInterceptTouchEvent(false);
        rJCQt16();
        return true;
    }

    public final void osx7Pl0E(Canvas canvas) {
        if (this.vskcqLTQ != null) {
            Paint paint = this.fdmP9GD;
            float strokeWidth = paint != null ? paint.getStrokeWidth() : 0.0f;
            float strokeWidth2 = this.vskcqLTQ.getStrokeWidth();
            float f10 = strokeWidth2 / 2.0f;
            float f11 = (this.unpHX == CropImageView.RFQ3AA8.RECTANGLE ? this.cOkM2 : 0.0f) + f10;
            RectF rectFOZ7qYn = this.gmzPK.oZ7qYn();
            rectFOZ7qYn.inset(f11, f11);
            float f12 = (strokeWidth2 - strokeWidth) / 2.0f;
            float f13 = f10 + f12;
            float f14 = rectFOZ7qYn.left;
            float f15 = rectFOZ7qYn.top;
            canvas.drawLine(f14 - f12, f15 - f13, f14 - f12, f15 + this.sRtu3PUY, this.vskcqLTQ);
            float f16 = rectFOZ7qYn.left;
            float f17 = rectFOZ7qYn.top;
            canvas.drawLine(f16 - f13, f17 - f12, f16 + this.sRtu3PUY, f17 - f12, this.vskcqLTQ);
            float f18 = rectFOZ7qYn.right;
            float f19 = rectFOZ7qYn.top;
            canvas.drawLine(f18 + f12, f19 - f13, f18 + f12, f19 + this.sRtu3PUY, this.vskcqLTQ);
            float f20 = rectFOZ7qYn.right;
            float f21 = rectFOZ7qYn.top;
            canvas.drawLine(f20 + f13, f21 - f12, f20 - this.sRtu3PUY, f21 - f12, this.vskcqLTQ);
            float f22 = rectFOZ7qYn.left;
            float f23 = rectFOZ7qYn.bottom;
            canvas.drawLine(f22 - f12, f23 + f13, f22 - f12, f23 - this.sRtu3PUY, this.vskcqLTQ);
            float f24 = rectFOZ7qYn.left;
            float f25 = rectFOZ7qYn.bottom;
            canvas.drawLine(f24 - f13, f25 + f12, f24 + this.sRtu3PUY, f25 + f12, this.vskcqLTQ);
            float f26 = rectFOZ7qYn.right;
            float f27 = rectFOZ7qYn.bottom;
            canvas.drawLine(f26 + f12, f27 + f13, f26 + f12, f27 - this.sRtu3PUY, this.vskcqLTQ);
            float f28 = rectFOZ7qYn.right;
            float f29 = rectFOZ7qYn.bottom;
            canvas.drawLine(f28 + f13, f29 + f12, f28 - this.sRtu3PUY, f29 + f12, this.vskcqLTQ);
        }
    }

    public final void q1ORKN() {
        float fMax = Math.max(RFQ3AA8.bsO5Vo(this.zigsCJW), 0.0f);
        float fMax2 = Math.max(RFQ3AA8.c1pvtY(this.zigsCJW), 0.0f);
        float fMin = Math.min(RFQ3AA8.sMxPLer(this.zigsCJW), getWidth());
        float fMin2 = Math.min(RFQ3AA8.rJCQt16(this.zigsCJW), getHeight());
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
            rectF.left = (this.jac3rpKK.left / this.gmzPK.qLLw0g()) + fMax;
            rectF.top = (this.jac3rpKK.top / this.gmzPK.zPJpxWz()) + fMax2;
            rectF.right = rectF.left + (this.jac3rpKK.width() / this.gmzPK.qLLw0g());
            rectF.bottom = rectF.top + (this.jac3rpKK.height() / this.gmzPK.zPJpxWz());
            rectF.left = Math.max(fMax, rectF.left);
            rectF.top = Math.max(fMax2, rectF.top);
            rectF.right = Math.min(fMin, rectF.right);
            rectF.bottom = Math.min(fMin2, rectF.bottom);
        } else if (!this.nhkrxQ) {
            rectF.left = fMax + f12;
            rectF.top = fMax2 + f14;
            rectF.right = fMin - f12;
            rectF.bottom = fMin2 - f14;
        } else if (f11 / f13 > this.lxTJQA) {
            rectF.top = fMax2 + f14;
            rectF.bottom = fMin2 - f14;
            float width = getWidth() / 2.0f;
            this.lxTJQA = this.gzG2nSGx / this.aunfN;
            float fMax3 = Math.max(this.gmzPK.ivfTYNl(), rectF.height() * this.lxTJQA) / 2.0f;
            rectF.left = width - fMax3;
            rectF.right = width + fMax3;
        } else {
            rectF.left = fMax + f12;
            rectF.right = fMin - f12;
            float height = getHeight() / 2.0f;
            float fMax4 = Math.max(this.gmzPK.zDWsfFRp(), rectF.width() / this.lxTJQA) / 2.0f;
            rectF.top = height - fMax4;
            rectF.bottom = height + fMax4;
        }
        oZ7qYn(rectF);
        this.gmzPK.oyaOvpOs(rectF);
    }

    public final void rJCQt16() {
        if (this.kEFka3 != null) {
            this.kEFka3 = null;
            eLbhX59K(false);
            invalidate();
        }
    }

    public void rjljd6i() {
        RectF cropWindowRect = getCropWindowRect();
        oZ7qYn(cropWindowRect);
        this.gmzPK.oyaOvpOs(cropWindowRect);
    }

    public boolean rtsRj(boolean z10) {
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

    public void setAspectRatioX(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("Cannot set aspect ratio value to a number less than or equal to 0.");
        }
        if (this.gzG2nSGx != i10) {
            this.gzG2nSGx = i10;
            this.lxTJQA = i10 / this.aunfN;
            if (this.egwiL) {
                q1ORKN();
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
                q1ORKN();
                invalidate();
            }
        }
    }

    public void setBounds(float[] fArr, int i10, int i11) {
        if (fArr == null || !Arrays.equals(this.zigsCJW, fArr)) {
            if (fArr == null) {
                Arrays.fill(this.zigsCJW, 0.0f);
            } else {
                System.arraycopy(fArr, 0, this.zigsCJW, 0, fArr.length);
            }
            this.bBHqyf = i10;
            this.xnFvJEz = i11;
            RectF rectFOZ7qYn = this.gmzPK.oZ7qYn();
            if (rectFOZ7qYn.width() == 0.0f || rectFOZ7qYn.height() == 0.0f) {
                q1ORKN();
            }
        }
    }

    public void setCropShape(CropImageView.RFQ3AA8 rfq3aa8) {
        if (this.unpHX != rfq3aa8) {
            this.unpHX = rfq3aa8;
            invalidate();
        }
    }

    public void setCropWindowChangeListener(MY3jR mY3jR) {
        this.zYD7SXW6 = mY3jR;
    }

    public void setCropWindowLimits(float f10, float f11, float f12, float f13) {
        this.gmzPK.mTWLV(f10, f11, f12, f13);
    }

    public void setCropWindowRect(RectF rectF) {
        this.gmzPK.oyaOvpOs(rectF);
    }

    public void setFixedAspectRatio(boolean z10) {
        if (this.nhkrxQ != z10) {
            this.nhkrxQ = z10;
            if (this.egwiL) {
                q1ORKN();
                invalidate();
            }
        }
    }

    public void setGuidelines(CropImageView.LNd998w lNd998w) {
        if (this.c7YX1WU9 != lNd998w) {
            this.c7YX1WU9 = lNd998w;
            if (this.egwiL) {
                invalidate();
            }
        }
    }

    public void setInitialAttributeValues(CropImageOptions cropImageOptions) {
        this.gmzPK.rJCQt16(cropImageOptions);
        setCropShape(cropImageOptions.njNibPNp);
        setSnapRadius(cropImageOptions.vo5p9AUA);
        setGuidelines(cropImageOptions.zYD7SXW6);
        setFixedAspectRatio(cropImageOptions.ca3iT);
        setAspectRatioX(cropImageOptions.bBHqyf);
        setAspectRatioY(cropImageOptions.xnFvJEz);
        rtsRj(cropImageOptions.dNE3s);
        this.lw3QOa = cropImageOptions.gmzPK;
        this.ytgMq = cropImageOptions.zigsCJW;
        this.fdmP9GD = qLLw0g(cropImageOptions.cOkM2, cropImageOptions.sRtu3PUY);
        this.cOkM2 = cropImageOptions.lw3QOa;
        this.sRtu3PUY = cropImageOptions.qLTwSRg;
        this.vskcqLTQ = qLLw0g(cropImageOptions.ytgMq, cropImageOptions.kEFka3);
        this.pz7TsV = qLLw0g(cropImageOptions.nhkrxQ, cropImageOptions.gzG2nSGx);
        this.dNE3s = zPJpxWz(cropImageOptions.aunfN);
    }

    public void setInitialCropWindowRect(Rect rect) {
        Rect rect2 = this.jac3rpKK;
        if (rect == null) {
            rect = RFQ3AA8.eszJ2B0a;
        }
        rect2.set(rect);
        if (this.egwiL) {
            q1ORKN();
            invalidate();
            eLbhX59K(false);
        }
    }

    public void setMaxCropResultSize(int i10, int i11) {
        this.gmzPK.jAM6dcNA(i10, i11);
    }

    public void setMinCropResultSize(int i10, int i11) {
        this.gmzPK.rtsRj(i10, i11);
    }

    public void setSnapRadius(float f10) {
        this.qLTwSRg = f10;
    }

    public boolean uTIfLNK0() {
        return this.nhkrxQ;
    }

    public final boolean uYRSwDm() {
        float[] fArr = this.zigsCJW;
        return (fArr[0] == fArr[6] || fArr[1] == fArr[7]) ? false : true;
    }

    public final void yxejkub(float f10, float f11) {
        N1vNRFSd n1vNRFSdOsx7Pl0E = this.gmzPK.osx7Pl0E(f10, f11, this.lw3QOa, this.unpHX);
        this.kEFka3 = n1vNRFSdOsx7Pl0E;
        if (n1vNRFSdOsx7Pl0E != null) {
            invalidate();
        }
    }

    public final void zDWsfFRp(Canvas canvas) {
        RectF rectFOZ7qYn = this.gmzPK.oZ7qYn();
        float fMax = Math.max(RFQ3AA8.bsO5Vo(this.zigsCJW), 0.0f);
        float fMax2 = Math.max(RFQ3AA8.c1pvtY(this.zigsCJW), 0.0f);
        float fMin = Math.min(RFQ3AA8.sMxPLer(this.zigsCJW), getWidth());
        float fMin2 = Math.min(RFQ3AA8.rJCQt16(this.zigsCJW), getHeight());
        if (this.unpHX != CropImageView.RFQ3AA8.RECTANGLE) {
            this.i2VlO.reset();
            this.xINpNt2d.set(rectFOZ7qYn.left, rectFOZ7qYn.top, rectFOZ7qYn.right, rectFOZ7qYn.bottom);
            this.i2VlO.addOval(this.xINpNt2d, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.i2VlO, Region.Op.XOR);
            canvas.drawRect(fMax, fMax2, fMin, fMin2, this.dNE3s);
            canvas.restore();
            return;
        }
        if (!uYRSwDm()) {
            canvas.drawRect(fMax, fMax2, fMin, rectFOZ7qYn.top, this.dNE3s);
            canvas.drawRect(fMax, rectFOZ7qYn.bottom, fMin, fMin2, this.dNE3s);
            canvas.drawRect(fMax, rectFOZ7qYn.top, rectFOZ7qYn.left, rectFOZ7qYn.bottom, this.dNE3s);
            canvas.drawRect(rectFOZ7qYn.right, rectFOZ7qYn.top, fMin, rectFOZ7qYn.bottom, this.dNE3s);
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
        canvas.clipRect(rectFOZ7qYn, Region.Op.XOR);
        canvas.drawRect(fMax, fMax2, fMin, fMin2, this.dNE3s);
        canvas.restore();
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
