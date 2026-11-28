package net.one97.paytm.common.widgets;

import android.R;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.Transformation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
public class DotProgressBar extends View {
    public int bBHqyf;
    public int cOkM2;
    public float ca3iT;
    public ValueAnimator dNE3s;
    public float fdmP9GD;
    public Paint gmzPK;
    public float i2VlO;
    public int njNibPNp;
    public ValueAnimator pz7TsV;
    public int sRtu3PUY;
    public Paint vo5p9AUA;
    public boolean vskcqLTQ;
    public long xINpNt2d;
    public int xnFvJEz;
    public boolean ytgMq;
    public Paint zYD7SXW6;
    public float zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements ValueAnimator.AnimatorUpdateListener {
        public AAnYcst() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DotProgressBar.this.zYD7SXW6.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w extends Animation {
        @Override // android.view.animation.Animation
        public void applyTransformation(float f10, Transformation transformation) {
            super.applyTransformation(f10, transformation);
            DotProgressBar dotProgressBar = DotProgressBar.this;
            dotProgressBar.fdmP9GD = (dotProgressBar.zigsCJW - DotProgressBar.this.i2VlO) * f10;
            DotProgressBar.this.invalidate();
        }

        public LNd998w() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ValueAnimator.AnimatorUpdateListener {
        public MY3jR() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            DotProgressBar.this.gmzPK.setColor(((Integer) valueAnimator.getAnimatedValue()).intValue());
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class RFQ3AA8 extends net.one97.paytm.common.widgets.AAnYcst {
        public RFQ3AA8() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
            DotProgressBar.this.bBHqyf++;
            if (DotProgressBar.this.bBHqyf == DotProgressBar.this.njNibPNp) {
                DotProgressBar.this.bBHqyf = 0;
            }
            DotProgressBar.this.pz7TsV.start();
            if (!DotProgressBar.this.vskcqLTQ) {
                DotProgressBar.this.dNE3s.start();
            }
            DotProgressBar.this.vskcqLTQ = false;
        }
    }

    public DotProgressBar(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.vskcqLTQ = true;
        this.ytgMq = false;
        oyaOvpOs(attributeSet);
        rtsRj();
    }

    private void setDotPosition(int i10) {
        this.bBHqyf = i10;
    }

    public final void bsO5Vo() {
        clearAnimation();
        postInvalidate();
    }

    public int getAnimationDirection() {
        return this.sRtu3PUY;
    }

    public final void jAM6dcNA(Canvas canvas, float f10) {
        float f11 = 0.0f;
        for (int i10 = this.njNibPNp - 1; i10 >= 0; i10--) {
            mTWLV(canvas, i10, f11, f10);
            f11 += this.i2VlO * 3.0f;
        }
    }

    public final void mTWLV(Canvas canvas, int i10, float f10, float f11) {
        int i11 = this.bBHqyf;
        if (i11 == i10) {
            yxejkub(canvas, f10, f11);
            return;
        }
        if ((i10 == this.njNibPNp - 1 && i11 == 0 && !this.vskcqLTQ) || i11 - 1 == i10) {
            uYRSwDm(canvas, f10, f11);
        } else {
            uTIfLNK0(canvas, f10);
        }
    }

    public final void n84TFkA9() {
        LNd998w lNd998w = new LNd998w();
        lNd998w.setDuration(this.xINpNt2d);
        lNd998w.setRepeatCount(-1);
        lNd998w.setInterpolator(new LinearInterpolator());
        lNd998w.setAnimationListener(new RFQ3AA8());
        startAnimation(lNd998w);
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        n84TFkA9();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        bsO5Vo();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.sRtu3PUY < 0) {
            jAM6dcNA(canvas, this.fdmP9GD);
        } else {
            rJCQt16(canvas, this.fdmP9GD);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, i11);
        setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
        if (this.i2VlO <= 0.0f) {
            if (getMeasuredHeight() > getMeasuredWidth()) {
                this.i2VlO = (getMeasuredWidth() / this.njNibPNp) / 4;
            } else {
                this.i2VlO = getMeasuredHeight() / 4;
            }
        }
        float f10 = this.i2VlO;
        this.zigsCJW = (f10 / 3.0f) + f10;
        int i12 = this.njNibPNp;
        float f11 = (i12 * f10 * 2.0f) + (f10 * (i12 - 1));
        if (this.ytgMq) {
            this.ca3iT = 10.0f;
        } else {
            this.ca3iT = ((getMeasuredWidth() - f11) / 2.0f) + this.i2VlO;
        }
    }

    public final void oyaOvpOs(AttributeSet attributeSet) {
        if (attributeSet == null) {
            setDotAmount(5);
            setAnimationTime(getResources().getInteger(R.integer.config_mediumAnimTime));
            setStartColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), U080F.light_blue_A700));
            setEndColor(fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), U080F.light_blue_A400));
            setAnimationDirection(1);
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(attributeSet, Jg4Z0Io9.DotProgressBar, 0, 0);
        try {
            setDotAmount(typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.DotProgressBar_amount, 3));
            setDotRadius(typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.DotProgressBar_circleSize, 8));
            long integer = typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.DotProgressBar_duration, getResources().getInteger(R.integer.config_mediumAnimTime));
            this.xINpNt2d = integer;
            setAnimationTime(integer);
            setStartColor(typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.DotProgressBar_startColor, fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), U080F.light_blue_A700)));
            setEndColor(typedArrayObtainStyledAttributes.getInteger(Jg4Z0Io9.DotProgressBar_endColor, fc6oya3h.RFQ3AA8.eLbhX59K(getContext(), U080F.light_blue_A400)));
            setAnimationDirection(typedArrayObtainStyledAttributes.getInt(Jg4Z0Io9.DotProgressBar_animationDirectionbundle, 1));
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public final void rJCQt16(Canvas canvas, float f10) {
        float f11 = 0.0f;
        for (int i10 = 0; i10 < this.njNibPNp; i10++) {
            mTWLV(canvas, i10, f11, f10);
            f11 += this.i2VlO * 3.0f;
        }
    }

    public final void rtsRj() {
        Paint paint = new Paint(5);
        this.vo5p9AUA = paint;
        paint.setColor(this.xnFvJEz);
        this.vo5p9AUA.setStrokeJoin(Paint.Join.ROUND);
        this.vo5p9AUA.setStrokeCap(Paint.Cap.ROUND);
        this.vo5p9AUA.setStrokeWidth(20.0f);
        this.gmzPK = new Paint(this.vo5p9AUA);
        this.zYD7SXW6 = new Paint(this.vo5p9AUA);
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.xnFvJEz, this.cOkM2);
        this.pz7TsV = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(this.xINpNt2d);
        this.pz7TsV.setEvaluator(new ArgbEvaluator());
        this.pz7TsV.addUpdateListener(new MY3jR());
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(this.cOkM2, this.xnFvJEz);
        this.dNE3s = valueAnimatorOfInt2;
        valueAnimatorOfInt2.setDuration(this.xINpNt2d);
        this.dNE3s.setEvaluator(new ArgbEvaluator());
        this.dNE3s.addUpdateListener(new AAnYcst());
    }

    public void setAnimationDirection(int i10) {
        this.sRtu3PUY = i10;
    }

    public void setAnimationTime(long j10) {
        this.xINpNt2d = j10;
    }

    public void setDotAmount(int i10) {
        this.njNibPNp = i10;
    }

    public void setDotRadius(int i10) {
        this.i2VlO = i10;
    }

    public void setEndColor(int i10) {
        this.cOkM2 = i10;
    }

    public void setStartColor(int i10) {
        this.xnFvJEz = i10;
    }

    @Override // android.view.View
    public void setVisibility(int i10) {
        super.setVisibility(i10);
        if (i10 == 8 || i10 == 4) {
            bsO5Vo();
        } else {
            n84TFkA9();
        }
    }

    public void setXCoordinateChange(boolean z10) {
        this.ytgMq = z10;
    }

    public void setxCoordinate(float f10) {
        this.ca3iT = f10;
    }

    public final void uTIfLNK0(Canvas canvas, float f10) {
        canvas.drawCircle(this.ca3iT + f10, getMeasuredHeight() / 2, this.i2VlO, this.vo5p9AUA);
    }

    public final void uYRSwDm(Canvas canvas, float f10, float f11) {
        canvas.drawCircle(this.ca3iT + f10, getMeasuredHeight() / 2, this.zigsCJW - f11, this.zYD7SXW6);
    }

    public final void yxejkub(Canvas canvas, float f10, float f11) {
        canvas.drawCircle(this.ca3iT + f10, getMeasuredHeight() / 2, this.i2VlO + f11, this.gmzPK);
    }

    public DotProgressBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.vskcqLTQ = true;
        this.ytgMq = false;
        oyaOvpOs(attributeSet);
        rtsRj();
    }

    public DotProgressBar(Context context) {
        super(context);
        this.vskcqLTQ = true;
        this.ytgMq = false;
        oyaOvpOs(null);
        rtsRj();
    }
}
