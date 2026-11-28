package com.paytmbank.ppssdk.widget;

import M8.A1EmNsWL;
import R8.AliKj1I;
import R8.IMpOqqn;
import R8.ItX6BnZf;
import R8.LksRT6;
import R8.PGzD6265;
import R8.RkdvoZ;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public class BankPPSCircularProgressBar extends View {
    public float bBHqyf;
    public float cOkM2;
    public float ca3iT;
    public float dNE3s;
    public final Paint fdmP9GD;
    public final ValueAnimator gmzPK;
    public float i2VlO;
    public boolean kEFka3;
    public boolean lw3QOa;
    public boolean nhkrxQ;
    public final AliKj1I njNibPNp;
    public int pz7TsV;
    public boolean qLTwSRg;
    public float sRtu3PUY;
    public final RectF vo5p9AUA;
    public final Paint vskcqLTQ;
    public final ValueAnimator xINpNt2d;
    public float xnFvJEz;
    public boolean ytgMq;
    public final ValueAnimator zYD7SXW6;
    public float zigsCJW;

    public BankPPSCircularProgressBar(Context context) {
        super(context);
        this.njNibPNp = new AliKj1I(this);
        this.vo5p9AUA = new RectF();
        this.gmzPK = new ValueAnimator();
        this.zYD7SXW6 = new ValueAnimator();
        this.xINpNt2d = new ValueAnimator();
        this.fdmP9GD = new Paint(1);
        this.vskcqLTQ = new Paint(1);
        ivfTYNl(context, null, 0, 0);
    }

    private void setProgressAnimated(float f10) {
        this.gmzPK.setFloatValues(this.i2VlO, f10);
        this.gmzPK.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setProgressInternal(float f10) {
        this.i2VlO = f10;
        invalidate();
    }

    public static void zDWsfFRp(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException("Animation duration can't be negative");
        }
    }

    public final void aXYSYCVY() {
        Paint.Cap strokeCap = this.fdmP9GD.getStrokeCap();
        if (strokeCap == null) {
            this.sRtu3PUY = 0.0f;
            return;
        }
        int i10 = LksRT6.eszJ2B0a[strokeCap.ordinal()];
        if (i10 != 1 && i10 != 2) {
            this.sRtu3PUY = 0.0f;
            return;
        }
        float fWidth = this.vo5p9AUA.width() / 2.0f;
        if (fWidth != 0.0f) {
            this.sRtu3PUY = ((this.fdmP9GD.getStrokeWidth() * 90.0f) / 3.1415927f) / fWidth;
        } else {
            this.sRtu3PUY = 0.0f;
        }
    }

    public final void dUI84() {
        if (this.zYD7SXW6.isRunning()) {
            this.zYD7SXW6.cancel();
        }
        if (this.xINpNt2d.isRunning()) {
            this.xINpNt2d.cancel();
        }
    }

    public final void eLbhX59K(int i10, int i11) {
        float fMax = this.qLTwSRg ? Math.max(this.fdmP9GD.getStrokeWidth(), this.vskcqLTQ.getStrokeWidth()) : this.fdmP9GD.getStrokeWidth();
        if (i10 > i11) {
            float f10 = (i10 - i11) / 2.0f;
            float f11 = fMax / 2.0f;
            this.vo5p9AUA.set(f10 + f11 + 1.0f, f11 + 1.0f, ((i10 - f10) - f11) - 1.0f, (i11 - f11) - 1.0f);
        } else if (i10 < i11) {
            float f12 = (i11 - i10) / 2.0f;
            float f13 = fMax / 2.0f;
            this.vo5p9AUA.set(f13 + 1.0f, f12 + f13 + 1.0f, (i10 - f13) - 1.0f, ((i11 - f12) - f13) - 1.0f);
        } else {
            float f14 = fMax / 2.0f;
            float f15 = f14 + 1.0f;
            this.vo5p9AUA.set(f15, f15, (i10 - f14) - 1.0f, (i11 - f14) - 1.0f);
        }
        aXYSYCVY();
    }

    public float getMaximum() {
        return this.dNE3s;
    }

    public float getProgress() {
        return this.i2VlO;
    }

    public final void ivfTYNl(Context context, AttributeSet attributeSet, int i10, int i11) {
        float f10;
        Paint.Cap cap;
        Paint paint = this.fdmP9GD;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.vskcqLTQ.setStyle(style);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.pz7TsV = Math.round(displayMetrics.density * 48.0f);
        if (attributeSet == null) {
            this.dNE3s = 100.0f;
            this.i2VlO = 0.0f;
            this.zigsCJW = 270.0f;
            this.cOkM2 = 60.0f;
            this.gmzPK.setDuration(100L);
            this.ytgMq = false;
            this.lw3QOa = true;
            this.qLTwSRg = false;
            this.fdmP9GD.setColor(-16776961);
            this.fdmP9GD.setStrokeWidth(Math.round(displayMetrics.density * 3.0f));
            this.fdmP9GD.setStrokeCap(Paint.Cap.BUTT);
            this.vskcqLTQ.setColor(SFMiYa.QR_KEY_BLACK);
            this.vskcqLTQ.setStrokeWidth(Math.round(displayMetrics.density * 1.0f));
            this.zYD7SXW6.setDuration(1200L);
            this.xINpNt2d.setDuration(600L);
            f10 = 360.0f;
        } else {
            TypedArray typedArray = null;
            try {
                f10 = 360.0f;
                TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, A1EmNsWL.BankPPSCircularProgressBar, i10, i11);
                this.dNE3s = typedArrayObtainStyledAttributes.getFloat(A1EmNsWL.BankPPSCircularProgressBar_bankPPSmaximum, 100.0f);
                this.i2VlO = typedArrayObtainStyledAttributes.getFloat(A1EmNsWL.BankPPSCircularProgressBar_bankPPSprogress, 0.0f);
                float f11 = typedArrayObtainStyledAttributes.getFloat(A1EmNsWL.BankPPSCircularProgressBar_bankPPSstartAngle, 270.0f);
                if (f11 < -360.0f || f11 > 360.0f) {
                    throw new IllegalArgumentException("Start angle value should be between -360 and 360 degrees (inclusive)");
                }
                this.zigsCJW = f11;
                float f12 = typedArrayObtainStyledAttributes.getFloat(A1EmNsWL.BankPPSCircularProgressBar_bankPPSindeterminateMinimumAngle, 60.0f);
                if (f12 < 0.0f || f12 > 180.0f) {
                    throw new IllegalArgumentException("Indeterminate minimum angle value should be between 0 and 180 degrees (inclusive)");
                }
                this.cOkM2 = f12;
                long integer = typedArrayObtainStyledAttributes.getInteger(A1EmNsWL.BankPPSCircularProgressBar_bankPPSprogressAnimationDuration, 100);
                zDWsfFRp(integer);
                this.gmzPK.setDuration(integer);
                long integer2 = typedArrayObtainStyledAttributes.getInteger(A1EmNsWL.BankPPSCircularProgressBar_bankPPSindeterminateRotationAnimationDuration, 1200);
                zDWsfFRp(integer2);
                this.zYD7SXW6.setDuration(integer2);
                long integer3 = typedArrayObtainStyledAttributes.getInteger(A1EmNsWL.BankPPSCircularProgressBar_bankPPSindeterminateSweepAnimationDuration, SFMiYa.REQUEST_CODE_SEND_FEEDBACK);
                zDWsfFRp(integer3);
                this.xINpNt2d.setDuration(integer3);
                this.fdmP9GD.setColor(typedArrayObtainStyledAttributes.getColor(A1EmNsWL.BankPPSCircularProgressBar_bankPPSforegroundStrokeColor, -16776961));
                this.vskcqLTQ.setColor(typedArrayObtainStyledAttributes.getColor(A1EmNsWL.BankPPSCircularProgressBar_bankPPSbackgroundStrokeColor, SFMiYa.QR_KEY_BLACK));
                float dimension = typedArrayObtainStyledAttributes.getDimension(A1EmNsWL.BankPPSCircularProgressBar_bankPPSforegroundStrokeWidth, Math.round(displayMetrics.density * 3.0f));
                if (dimension < 0.0f) {
                    throw new IllegalArgumentException("Width can't be negative");
                }
                this.fdmP9GD.setStrokeWidth(dimension);
                Paint paint2 = this.fdmP9GD;
                int i12 = typedArrayObtainStyledAttributes.getInt(A1EmNsWL.BankPPSCircularProgressBar_bankPPSForegroundStrokeCap, 0);
                if (i12 != 1) {
                    cap = i12 != 2 ? Paint.Cap.BUTT : Paint.Cap.SQUARE;
                } else {
                    cap = Paint.Cap.ROUND;
                }
                paint2.setStrokeCap(cap);
                float dimension2 = typedArrayObtainStyledAttributes.getDimension(A1EmNsWL.BankPPSCircularProgressBar_bankPPSbackgroundStrokeWidth, Math.round(displayMetrics.density * 1.0f));
                if (dimension2 < 0.0f) {
                    throw new IllegalArgumentException("Width can't be negative");
                }
                this.vskcqLTQ.setStrokeWidth(dimension2);
                this.lw3QOa = typedArrayObtainStyledAttributes.getBoolean(A1EmNsWL.BankPPSCircularProgressBar_bankPPSanimateProgress, true);
                this.qLTwSRg = typedArrayObtainStyledAttributes.getBoolean(A1EmNsWL.BankPPSCircularProgressBar_bankPPSdrawBackgroundStroke, false);
                this.ytgMq = typedArrayObtainStyledAttributes.getBoolean(A1EmNsWL.BankPPSCircularProgressBar_bankPPSindeterminate, false);
                typedArrayObtainStyledAttributes.recycle();
            } catch (Throwable th2) {
                if (0 != 0) {
                    typedArray.recycle();
                }
                throw th2;
            }
        }
        this.gmzPK.setInterpolator(new DecelerateInterpolator());
        this.gmzPK.addUpdateListener(new RkdvoZ(this));
        this.zYD7SXW6.setFloatValues(f10);
        this.zYD7SXW6.setRepeatMode(1);
        this.zYD7SXW6.setRepeatCount(-1);
        this.zYD7SXW6.setInterpolator(new LinearInterpolator());
        this.zYD7SXW6.addUpdateListener(new IMpOqqn(this));
        this.xINpNt2d.setFloatValues(f10 - (this.cOkM2 * 2.0f));
        this.xINpNt2d.setInterpolator(new DecelerateInterpolator());
        this.xINpNt2d.addUpdateListener(new ItX6BnZf(this));
        this.xINpNt2d.addListener(new PGzD6265(this));
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.nhkrxQ = true;
        if (this.ytgMq) {
            osx7Pl0E();
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.nhkrxQ = false;
        dUI84();
        if (this.gmzPK.isRunning()) {
            this.gmzPK.cancel();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f10;
        float f11;
        if (this.qLTwSRg) {
            canvas.drawOval(this.vo5p9AUA, this.vskcqLTQ);
        }
        if (this.ytgMq) {
            float f12 = this.ca3iT;
            float f13 = this.bBHqyf;
            float f14 = this.xnFvJEz;
            float f15 = this.cOkM2;
            if (this.kEFka3) {
                f11 = f12 - f14;
                f10 = f13 + f15;
            } else {
                f11 = (f12 + f13) - f14;
                f10 = (360.0f - f13) - f15;
            }
        } else {
            float f16 = this.dNE3s;
            float f17 = this.i2VlO;
            float f18 = this.zigsCJW;
            f10 = Math.abs(f17) < Math.abs(f16) ? (f17 / f16) * 360.0f : 360.0f;
            f11 = f18;
        }
        float f19 = this.sRtu3PUY;
        if (f19 != 0.0f && Math.abs(f10) != 360.0f) {
            if (f10 > 0.0f) {
                f11 += f19;
                f10 -= f19 * 2.0f;
            } else if (f10 < 0.0f) {
                f11 -= f19;
                f10 += f19 * 2.0f;
            }
        }
        canvas.drawArc(this.vo5p9AUA, f11, f10, false, this.fdmP9GD);
    }

    @Override // android.view.View
    public final void onMeasure(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        int mode2 = View.MeasureSpec.getMode(i11);
        int size2 = View.MeasureSpec.getSize(i11);
        int i12 = this.pz7TsV;
        int iMax = Math.max(getSuggestedMinimumWidth(), i12);
        int iMax2 = Math.max(getSuggestedMinimumHeight(), i12);
        if (mode == Integer.MIN_VALUE) {
            size = Math.min(iMax, size);
        } else if (mode != 1073741824) {
            size = iMax;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(iMax2, size2);
        } else if (mode2 != 1073741824) {
            size2 = iMax2;
        }
        setMeasuredDimension(size, size2);
        eLbhX59K(size, size2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i10, int i11, int i12, int i13) {
        eLbhX59K(i10, i11);
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z10) {
        super.onVisibilityAggregated(z10);
        this.nhkrxQ = z10;
        if (this.ytgMq) {
            if (z10) {
                osx7Pl0E();
            } else {
                dUI84();
            }
        }
    }

    public final void osx7Pl0E() {
        if (!this.zYD7SXW6.isRunning()) {
            this.zYD7SXW6.start();
        }
        if (this.xINpNt2d.isRunning()) {
            return;
        }
        this.xINpNt2d.start();
    }

    public void setAnimateProgress(boolean z10) {
        this.lw3QOa = z10;
    }

    public void setBackgroundStrokeColor(int i10) {
        this.fdmP9GD.setColor(i10);
        invalidate();
    }

    public void setBackgroundStrokeWidth(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Width can't be negative");
        }
        this.vskcqLTQ.setStrokeWidth(f10);
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            eLbhX59K(width, height);
        }
        invalidate();
    }

    public void setDrawBackgroundStroke(boolean z10) {
        this.qLTwSRg = z10;
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            eLbhX59K(width, height);
        }
        invalidate();
    }

    public void setForegroundStrokeCap(Paint.Cap cap) {
        this.fdmP9GD.setStrokeCap(cap);
        aXYSYCVY();
        invalidate();
    }

    public void setForegroundStrokeColor(int i10) {
        this.fdmP9GD.setColor(i10);
        invalidate();
    }

    public void setForegroundStrokeWidth(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Width can't be negative");
        }
        this.fdmP9GD.setStrokeWidth(f10);
        int width = getWidth();
        int height = getHeight();
        if (width > 0 && height > 0) {
            eLbhX59K(width, height);
        }
        invalidate();
    }

    public void setIndeterminate(boolean z10) {
        dUI84();
        this.ytgMq = z10;
        invalidate();
        if (this.nhkrxQ && z10) {
            osx7Pl0E();
        }
    }

    public void setIndeterminateMinimumAngle(float f10) {
        if (f10 < 0.0f || f10 > 180.0f) {
            throw new IllegalArgumentException("Indeterminate minimum angle value should be between 0 and 180 degrees (inclusive)");
        }
        dUI84();
        this.cOkM2 = f10;
        this.xINpNt2d.setFloatValues(360.0f - (f10 * 2.0f));
        invalidate();
        if (this.nhkrxQ && this.ytgMq) {
            osx7Pl0E();
        }
    }

    public void setIndeterminateRotationAnimationDuration(long j10) {
        zDWsfFRp(j10);
        dUI84();
        this.zYD7SXW6.setDuration(j10);
        invalidate();
        if (this.nhkrxQ && this.ytgMq) {
            osx7Pl0E();
        }
    }

    public void setIndeterminateSweepAnimationDuration(long j10) {
        zDWsfFRp(j10);
        dUI84();
        this.xINpNt2d.setDuration(j10);
        invalidate();
        if (this.nhkrxQ && this.ytgMq) {
            osx7Pl0E();
        }
    }

    public void setMaximum(float f10) {
        this.dNE3s = f10;
        invalidate();
    }

    public void setProgress(float f10) {
        if (this.ytgMq) {
            this.i2VlO = f10;
            return;
        }
        if (this.gmzPK.isRunning()) {
            this.gmzPK.cancel();
        }
        if (this.nhkrxQ && this.lw3QOa) {
            setProgressAnimated(f10);
        } else {
            setProgressInternal(f10);
        }
    }

    public void setProgressAnimationDuration(long j10) {
        zDWsfFRp(j10);
        if (this.nhkrxQ && this.gmzPK.isRunning()) {
            this.gmzPK.end();
        }
        this.gmzPK.setDuration(j10);
    }

    public void setStartAngle(float f10) {
        if (f10 < -360.0f || f10 > 360.0f) {
            throw new IllegalArgumentException("Start angle value should be between -360 and 360 degrees (inclusive)");
        }
        this.zigsCJW = f10;
        invalidate();
    }

    public BankPPSCircularProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.njNibPNp = new AliKj1I(this);
        this.vo5p9AUA = new RectF();
        this.gmzPK = new ValueAnimator();
        this.zYD7SXW6 = new ValueAnimator();
        this.xINpNt2d = new ValueAnimator();
        this.fdmP9GD = new Paint(1);
        this.vskcqLTQ = new Paint(1);
        ivfTYNl(context, attributeSet, 0, 0);
    }

    public BankPPSCircularProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new AliKj1I(this);
        this.vo5p9AUA = new RectF();
        this.gmzPK = new ValueAnimator();
        this.zYD7SXW6 = new ValueAnimator();
        this.xINpNt2d = new ValueAnimator();
        this.fdmP9GD = new Paint(1);
        this.vskcqLTQ = new Paint(1);
        ivfTYNl(context, attributeSet, i10, 0);
    }
}
