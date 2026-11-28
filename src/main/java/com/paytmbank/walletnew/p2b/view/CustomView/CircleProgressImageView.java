package com.paytmbank.walletnew.p2b.view.CustomView;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.paytmbank.walletnew.MsY3Fb1M;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public class CircleProgressImageView extends AppCompatImageView {
    public static final ImageView.ScaleType hPPIn = ImageView.ScaleType.FIT_CENTER;
    public static final Bitmap.Config tEbMphw = Bitmap.Config.ARGB_8888;
    public static float vzUOf = 0.805f;
    public boolean aunfN;
    public int bBHqyf;
    public boolean c7YX1WU9;
    public float cOkM2;
    public Bitmap ca3iT;
    public int dNE3s;
    public Context egwiL;
    public final Paint fdmP9GD;
    public final Matrix gmzPK;
    public boolean gzG2nSGx;
    public int i2VlO;
    public boolean jac3rpKK;
    public ColorFilter kEFka3;
    public float lw3QOa;
    public boolean lxTJQA;
    public boolean nhkrxQ;
    public final RectF njNibPNp;
    public int pz7TsV;
    public ValueAnimator qLTwSRg;
    public float sRtu3PUY;
    public boolean unpHX;
    public final RectF vo5p9AUA;
    public float vskcqLTQ;
    public final Paint xINpNt2d;
    public int xnFvJEz;
    public float ytgMq;
    public final Paint zYD7SXW6;
    public int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ValueAnimator.AnimatorUpdateListener {
        public MY3jR() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            CircleProgressImageView.this.setValueWithNoAnimation(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public CircleProgressImageView(Context context) {
        super(context);
        this.njNibPNp = new RectF();
        this.vo5p9AUA = new RectF();
        this.gmzPK = new Matrix();
        this.zYD7SXW6 = new Paint(1);
        this.xINpNt2d = new Paint(1);
        this.fdmP9GD = new Paint(1);
        this.vskcqLTQ = 0.0f;
        this.pz7TsV = SFMiYa.QR_KEY_BLACK;
        this.dNE3s = 0;
        this.i2VlO = 0;
        this.zigsCJW = -16776961;
        this.lw3QOa = 0.0f;
        this.jac3rpKK = false;
        zPJpxWz();
    }

    public static int osx7Pl0E(int i10, int i11) {
        int mode = View.MeasureSpec.getMode(i10);
        int size = View.MeasureSpec.getSize(i10);
        if (mode != Integer.MIN_VALUE) {
            return mode != 1073741824 ? i11 : size;
        }
        return Math.min(i11, size);
    }

    public static int zDWsfFRp(float f10, Context context) {
        return context == null ? (int) f10 : (int) (f10 * (context.getResources().getDisplayMetrics().densityDpi / 160.0f));
    }

    public final Bitmap dUI84(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        try {
            Bitmap bitmapCreateBitmap = drawable instanceof ColorDrawable ? Bitmap.createBitmap(2, 2, tEbMphw) : Bitmap.createBitmap(zDWsfFRp(70.0f, this.egwiL), zDWsfFRp(70.0f, this.egwiL), tEbMphw);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            return bitmapCreateBitmap;
        } catch (Exception unused) {
            return null;
        }
    }

    public int getBorderColor() {
        return this.pz7TsV;
    }

    public int getBorderWidth() {
        return this.dNE3s;
    }

    @Override // android.widget.ImageView
    public ColorFilter getColorFilter() {
        return this.kEFka3;
    }

    @Deprecated
    public int getFillColor() {
        return this.i2VlO;
    }

    @Override // android.widget.ImageView
    public ImageView.ScaleType getScaleType() {
        return hPPIn;
    }

    public final void oZ7qYn() {
        Paint paint = this.zYD7SXW6;
        if (paint != null) {
            paint.setColorFilter(this.kEFka3);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        if (this.unpHX) {
            super.onDraw(canvas);
            return;
        }
        canvas.save();
        canvas.rotate(this.vskcqLTQ, this.njNibPNp.centerX(), this.njNibPNp.centerY());
        if (this.dNE3s > 0) {
            this.xINpNt2d.setColor(this.pz7TsV);
            canvas2 = canvas;
            canvas2.drawArc(this.vo5p9AUA, 0.0f, 360.0f, true, this.xINpNt2d);
        } else {
            canvas2 = canvas;
        }
        this.xINpNt2d.setColor(this.zigsCJW);
        float f10 = (this.lw3QOa / 100.0f) * 360.0f;
        RectF rectF = this.vo5p9AUA;
        if (this.lxTJQA) {
            f10 = -f10;
        }
        canvas2.drawArc(rectF, 0.0f, f10, false, this.xINpNt2d);
        canvas2.restore();
        canvas2.drawCircle(this.njNibPNp.centerX(), this.njNibPNp.centerY(), this.sRtu3PUY, this.zYD7SXW6);
        if (this.i2VlO != 0) {
            canvas2.drawCircle(this.njNibPNp.centerX(), this.njNibPNp.centerY(), this.sRtu3PUY, this.fdmP9GD);
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i10, int i11) {
        setMeasuredDimension(osx7Pl0E(i10, zDWsfFRp(70.0f, this.egwiL)), osx7Pl0E(i11, zDWsfFRp(70.0f, this.egwiL)));
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        q1ORKN();
    }

    public final void q1ORKN() {
        int i10;
        if (!this.nhkrxQ) {
            this.gzG2nSGx = true;
            return;
        }
        if (getWidth() == 0 && getHeight() == 0) {
            return;
        }
        this.zYD7SXW6.setAntiAlias(true);
        this.zYD7SXW6.setColor(0);
        this.xINpNt2d.setStyle(Paint.Style.STROKE);
        this.xINpNt2d.setAntiAlias(true);
        this.xINpNt2d.setColor(this.pz7TsV);
        this.xINpNt2d.setStrokeWidth(this.dNE3s);
        this.xINpNt2d.setStrokeCap(Paint.Cap.ROUND);
        this.fdmP9GD.setStyle(Paint.Style.FILL);
        this.fdmP9GD.setAntiAlias(true);
        this.fdmP9GD.setColor(this.i2VlO);
        this.xnFvJEz = getHeight();
        this.bBHqyf = getWidth();
        this.vo5p9AUA.set(rjljd6i());
        this.ytgMq = Math.min((this.vo5p9AUA.height() - this.dNE3s) / 2.0f, (this.vo5p9AUA.width() - this.dNE3s) / 2.0f);
        this.njNibPNp.set(this.vo5p9AUA);
        if (!this.aunfN && (i10 = this.dNE3s) > 0) {
            float f10 = i10;
            this.njNibPNp.inset(f10, f10);
        }
        float fMin = Math.min(this.njNibPNp.height() / 2.0f, this.njNibPNp.width() / 2.0f);
        this.sRtu3PUY = fMin;
        if (this.cOkM2 > 1.0f) {
            this.cOkM2 = 1.0f;
        }
        this.sRtu3PUY = fMin * this.cOkM2;
        oZ7qYn();
        invalidate();
    }

    public final void qLLw0g() {
        if (this.unpHX) {
            this.ca3iT = null;
        } else {
            this.ca3iT = dUI84(getDrawable());
        }
        q1ORKN();
    }

    public final RectF rjljd6i() {
        int width = (getWidth() - getPaddingLeft()) - getPaddingRight();
        int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
        int iMin = Math.min(width, height);
        float paddingLeft = getPaddingLeft() + ((width - iMin) / 2.0f);
        float paddingTop = getPaddingTop() + ((height - iMin) / 2.0f);
        float f10 = iMin;
        return new RectF(getBorderWidth() + paddingLeft, getBorderWidth() + paddingTop, (paddingLeft + f10) - getBorderWidth(), (paddingTop + f10) - getBorderWidth());
    }

    @Override // android.widget.ImageView
    public void setAdjustViewBounds(boolean z10) {
        if (z10) {
            throw new IllegalArgumentException("adjustViewBounds not supported.");
        }
    }

    public void setBorderColor(int i10) {
        if (i10 == this.pz7TsV) {
            return;
        }
        this.pz7TsV = i10;
        this.xINpNt2d.setColor(i10);
        invalidate();
    }

    @Deprecated
    public void setBorderColorResource(int i10) {
        setBorderColor(getContext().getResources().getColor(i10));
    }

    public void setBorderOverlay(boolean z10) {
        if (z10 == this.aunfN) {
            return;
        }
        this.aunfN = z10;
        q1ORKN();
    }

    public void setBorderProgressColor(int i10) {
        if (i10 == this.zigsCJW) {
            return;
        }
        this.zigsCJW = i10;
        invalidate();
    }

    public void setBorderWidth(int i10) {
        if (i10 == this.dNE3s) {
            return;
        }
        this.dNE3s = i10;
        q1ORKN();
    }

    @Override // android.widget.ImageView
    public void setColorFilter(ColorFilter colorFilter) {
        if (colorFilter == this.kEFka3) {
            return;
        }
        this.kEFka3 = colorFilter;
        oZ7qYn();
        invalidate();
    }

    public void setDisableCircularTransformation(boolean z10) {
        if (this.unpHX == z10) {
            return;
        }
        this.unpHX = z10;
        qLLw0g();
    }

    @Deprecated
    public void setFillColor(int i10) {
        if (i10 == this.i2VlO) {
            return;
        }
        this.i2VlO = i10;
        this.fdmP9GD.setColor(i10);
        invalidate();
    }

    @Deprecated
    public void setFillColorResource(int i10) {
        setFillColor(getContext().getResources().getColor(i10));
    }

    @Override // android.view.View
    public void setPadding(int i10, int i11, int i12, int i13) {
        super.setPadding(i10, i11, i12, i13);
        q1ORKN();
    }

    @Override // android.view.View
    public void setPaddingRelative(int i10, int i11, int i12, int i13) {
        super.setPaddingRelative(i10, i11, i12, i13);
        q1ORKN();
    }

    public void setProgressAnimationState(boolean z10) {
        this.jac3rpKK = z10;
    }

    public void setProgressAnimatorInterpolator(TimeInterpolator timeInterpolator) {
        this.qLTwSRg.setInterpolator(timeInterpolator);
    }

    @Override // android.widget.ImageView
    public void setScaleType(ImageView.ScaleType scaleType) {
        if (scaleType != hPPIn) {
            throw new IllegalArgumentException(String.format("ScaleType %s not supported.", scaleType));
        }
    }

    public void setValue(float f10) {
        if (!this.jac3rpKK) {
            setValueWithNoAnimation(f10, false);
            return;
        }
        if (this.qLTwSRg.isRunning()) {
            this.qLTwSRg.cancel();
        }
        this.qLTwSRg.setFloatValues(this.lw3QOa, f10);
        this.qLTwSRg.start();
    }

    public void setValueWithNoAnimation(float f10) {
        setValueWithNoAnimation(f10, false);
    }

    public final void zPJpxWz() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, this.lw3QOa);
        this.qLTwSRg = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(100L);
        this.qLTwSRg.addUpdateListener(new MY3jR());
        super.setScaleType(hPPIn);
        this.nhkrxQ = true;
        this.gzG2nSGx = true;
        q1ORKN();
        this.gzG2nSGx = false;
    }

    public void setValueWithNoAnimation(float f10, boolean z10) {
        this.lw3QOa = f10;
        invalidate();
    }

    public CircleProgressImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.egwiL = context;
    }

    public CircleProgressImageView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = new RectF();
        this.vo5p9AUA = new RectF();
        this.gmzPK = new Matrix();
        this.zYD7SXW6 = new Paint(1);
        this.xINpNt2d = new Paint(1);
        this.fdmP9GD = new Paint(1);
        this.vskcqLTQ = 0.0f;
        this.pz7TsV = SFMiYa.QR_KEY_BLACK;
        this.dNE3s = 0;
        this.i2VlO = 0;
        this.zigsCJW = -16776961;
        this.lw3QOa = 0.0f;
        this.jac3rpKK = false;
        this.egwiL = context;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, MsY3Fb1M.P2bCircleProgreesImageView, i10, 0);
        this.dNE3s = typedArrayObtainStyledAttributes.getDimensionPixelSize(MsY3Fb1M.P2bCircleProgreesImageView_p2b_border_width, 0);
        this.pz7TsV = typedArrayObtainStyledAttributes.getColor(MsY3Fb1M.P2bCircleProgreesImageView_p2b_border_color, SFMiYa.QR_KEY_BLACK);
        this.aunfN = typedArrayObtainStyledAttributes.getBoolean(MsY3Fb1M.P2bCircleProgreesImageView_p2b_border_overlay, false);
        this.lxTJQA = typedArrayObtainStyledAttributes.getBoolean(MsY3Fb1M.P2bCircleProgreesImageView_p2b_draw_anticlockwise, false);
        this.c7YX1WU9 = typedArrayObtainStyledAttributes.getBoolean(MsY3Fb1M.P2bCircleProgreesImageView_p2b_enable_touch, false);
        this.i2VlO = typedArrayObtainStyledAttributes.getColor(MsY3Fb1M.P2bCircleProgreesImageView_p2b_fill_color, 0);
        this.cOkM2 = typedArrayObtainStyledAttributes.getFloat(MsY3Fb1M.P2bCircleProgreesImageView_p2b_centercircle_diammterer, vzUOf);
        this.zigsCJW = typedArrayObtainStyledAttributes.getColor(MsY3Fb1M.P2bCircleProgreesImageView_p2b_progress_color, -16776961);
        this.vskcqLTQ = typedArrayObtainStyledAttributes.getFloat(MsY3Fb1M.P2bCircleProgreesImageView_p2b_progress_startAngle, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
        zPJpxWz();
    }
}
