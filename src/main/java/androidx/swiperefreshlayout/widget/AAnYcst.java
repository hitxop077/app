package androidx.swiperefreshlayout.widget;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import p497q7.SFMiYa;
import wodoxfe.HicDZW;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public class AAnYcst extends Drawable implements Animatable {
    public boolean fdmP9GD;
    public Resources gmzPK;
    public final RFQ3AA8 njNibPNp;
    public float vo5p9AUA;
    public float xINpNt2d;
    public Animator zYD7SXW6;
    public static final Interpolator vskcqLTQ = new LinearInterpolator();
    public static final Interpolator pz7TsV = new u59z72tu.AAnYcst();
    public static final int[] dNE3s = {SFMiYa.QR_KEY_BLACK};

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ValueAnimator.AnimatorUpdateListener {
        public final /* synthetic */ RFQ3AA8 eszJ2B0a;

        public MY3jR(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AAnYcst.this.uYRSwDm(fFloatValue, this.eszJ2B0a);
            AAnYcst.this.aXYSYCVY(fFloatValue, this.eszJ2B0a, false);
            AAnYcst.this.invalidateSelf();
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class RFQ3AA8 {
        public final Paint aXYSYCVY;
        public float dUI84;
        public final Paint eLbhX59K;
        public final RectF eszJ2B0a = new RectF();
        public float ivfTYNl;
        public int jAM6dcNA;
        public float mTWLV;
        public int n84TFkA9;
        public float oZ7qYn;
        public float osx7Pl0E;
        public int oyaOvpOs;
        public float q1ORKN;
        public float qLLw0g;
        public float rJCQt16;
        public int[] rjljd6i;
        public int rtsRj;
        public float uTIfLNK0;
        public boolean uYRSwDm;
        public Path yxejkub;
        public final Paint zDWsfFRp;
        public int zPJpxWz;

        public RFQ3AA8() {
            Paint paint = new Paint();
            this.aXYSYCVY = paint;
            Paint paint2 = new Paint();
            this.eLbhX59K = paint2;
            Paint paint3 = new Paint();
            this.zDWsfFRp = paint3;
            this.ivfTYNl = 0.0f;
            this.osx7Pl0E = 0.0f;
            this.dUI84 = 0.0f;
            this.oZ7qYn = 5.0f;
            this.mTWLV = 1.0f;
            this.oyaOvpOs = 255;
            paint.setStrokeCap(Paint.Cap.SQUARE);
            paint.setAntiAlias(true);
            paint.setStyle(Paint.Style.STROKE);
            paint2.setStyle(Paint.Style.FILL);
            paint2.setAntiAlias(true);
            paint3.setColor(0);
        }

        public void aXYSYCVY(Canvas canvas, float f10, float f11, RectF rectF) {
            if (this.uYRSwDm) {
                Path path = this.yxejkub;
                if (path == null) {
                    Path path2 = new Path();
                    this.yxejkub = path2;
                    path2.setFillType(Path.FillType.EVEN_ODD);
                } else {
                    path.reset();
                }
                float fMin = Math.min(rectF.width(), rectF.height()) / 2.0f;
                float f12 = (this.jAM6dcNA * this.mTWLV) / 2.0f;
                this.yxejkub.moveTo(0.0f, 0.0f);
                this.yxejkub.lineTo(this.jAM6dcNA * this.mTWLV, 0.0f);
                Path path3 = this.yxejkub;
                float f13 = this.jAM6dcNA;
                float f14 = this.mTWLV;
                path3.lineTo((f13 * f14) / 2.0f, this.rtsRj * f14);
                this.yxejkub.offset((fMin + rectF.centerX()) - f12, rectF.centerY() + (this.oZ7qYn / 2.0f));
                this.yxejkub.close();
                this.eLbhX59K.setColor(this.n84TFkA9);
                this.eLbhX59K.setAlpha(this.oyaOvpOs);
                canvas.save();
                canvas.rotate(f10 + f11, rectF.centerX(), rectF.centerY());
                canvas.drawPath(this.yxejkub, this.eLbhX59K);
                canvas.restore();
            }
        }

        public void bsO5Vo(float f10) {
            this.osx7Pl0E = f10;
        }

        public void c1pvtY(boolean z10) {
            if (this.uYRSwDm != z10) {
                this.uYRSwDm = z10;
            }
        }

        public float dUI84() {
            return this.ivfTYNl;
        }

        public void eImdmIyv(float f10) {
            this.ivfTYNl = f10;
        }

        public int eLbhX59K() {
            return this.oyaOvpOs;
        }

        public void eTQUrp() {
            this.qLLw0g = this.ivfTYNl;
            this.q1ORKN = this.osx7Pl0E;
            this.uTIfLNK0 = this.dUI84;
        }

        public void eszJ2B0a(Canvas canvas, Rect rect) {
            RectF rectF = this.eszJ2B0a;
            float f10 = this.rJCQt16;
            float fMin = (this.oZ7qYn / 2.0f) + f10;
            if (f10 <= 0.0f) {
                fMin = (Math.min(rect.width(), rect.height()) / 2.0f) - Math.max((this.jAM6dcNA * this.mTWLV) / 2.0f, this.oZ7qYn / 2.0f);
            }
            rectF.set(rect.centerX() - fMin, rect.centerY() - fMin, rect.centerX() + fMin, rect.centerY() + fMin);
            float f11 = this.ivfTYNl;
            float f12 = this.dUI84;
            float f13 = (f11 + f12) * 360.0f;
            float f14 = ((this.osx7Pl0E + f12) * 360.0f) - f13;
            this.aXYSYCVY.setColor(this.n84TFkA9);
            this.aXYSYCVY.setAlpha(this.oyaOvpOs);
            float f15 = this.oZ7qYn / 2.0f;
            rectF.inset(f15, f15);
            canvas.drawCircle(rectF.centerX(), rectF.centerY(), rectF.width() / 2.0f, this.zDWsfFRp);
            float f16 = -f15;
            rectF.inset(f16, f16);
            canvas.drawArc(rectF, f13, f14, false, this.aXYSYCVY);
            aXYSYCVY(canvas, f13, f14, rectF);
        }

        public int ivfTYNl() {
            return this.rjljd6i[osx7Pl0E()];
        }

        public void jAM6dcNA(int i10) {
            this.n84TFkA9 = i10;
        }

        public void mK94T(float f10) {
            this.oZ7qYn = f10;
            this.aXYSYCVY.setStrokeWidth(f10);
        }

        public void mTWLV(float f10) {
            if (f10 != this.mTWLV) {
                this.mTWLV = f10;
            }
        }

        public void n84TFkA9(int[] iArr) {
            this.rjljd6i = iArr;
            oyaOvpOs(0);
        }

        public int oZ7qYn() {
            return this.rjljd6i[this.zPJpxWz];
        }

        public int osx7Pl0E() {
            return (this.zPJpxWz + 1) % this.rjljd6i.length;
        }

        public void oyaOvpOs(int i10) {
            this.zPJpxWz = i10;
            this.n84TFkA9 = this.rjljd6i[i10];
        }

        public void q1ORKN() {
            oyaOvpOs(osx7Pl0E());
        }

        public float qLLw0g() {
            return this.qLLw0g;
        }

        public void rJCQt16(float f10) {
            this.rJCQt16 = f10;
        }

        public float rjljd6i() {
            return this.q1ORKN;
        }

        public void rtsRj(ColorFilter colorFilter) {
            this.aXYSYCVY.setColorFilter(colorFilter);
        }

        public void sMxPLer(float f10) {
            this.dUI84 = f10;
        }

        public void uTIfLNK0() {
            this.qLLw0g = 0.0f;
            this.q1ORKN = 0.0f;
            this.uTIfLNK0 = 0.0f;
            eImdmIyv(0.0f);
            bsO5Vo(0.0f);
            sMxPLer(0.0f);
        }

        public void uYRSwDm(int i10) {
            this.oyaOvpOs = i10;
        }

        public void yxejkub(float f10, float f11) {
            this.jAM6dcNA = (int) f10;
            this.rtsRj = (int) f11;
        }

        public float zDWsfFRp() {
            return this.osx7Pl0E;
        }

        public float zPJpxWz() {
            return this.uTIfLNK0;
        }
    }

    public AAnYcst(Context context) {
        this.gmzPK = ((Context) HicDZW.dUI84(context)).getResources();
        RFQ3AA8 rfq3aa8 = new RFQ3AA8();
        this.njNibPNp = rfq3aa8;
        rfq3aa8.n84TFkA9(dNE3s);
        qLLw0g(2.5f);
        uTIfLNK0();
    }

    public void aXYSYCVY(float f10, RFQ3AA8 rfq3aa8, boolean z10) {
        float interpolation;
        float interpolation2;
        if (this.fdmP9GD) {
            eszJ2B0a(f10, rfq3aa8);
            return;
        }
        if (f10 != 1.0f || z10) {
            float fZPJpxWz = rfq3aa8.zPJpxWz();
            if (f10 < 0.5f) {
                interpolation = rfq3aa8.qLLw0g();
                interpolation2 = (pz7TsV.getInterpolation(f10 / 0.5f) * 0.79f) + 0.01f + interpolation;
            } else {
                float fQLLw0g = rfq3aa8.qLLw0g() + 0.79f;
                interpolation = fQLLw0g - (((1.0f - pz7TsV.getInterpolation((f10 - 0.5f) / 0.5f)) * 0.79f) + 0.01f);
                interpolation2 = fQLLw0g;
            }
            float f11 = fZPJpxWz + (0.20999998f * f10);
            float f12 = (f10 + this.xINpNt2d) * 216.0f;
            rfq3aa8.eImdmIyv(interpolation);
            rfq3aa8.bsO5Vo(interpolation2);
            rfq3aa8.sMxPLer(f11);
            oZ7qYn(f12);
        }
    }

    public void dUI84(float f10) {
        this.njNibPNp.sMxPLer(f10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Rect bounds = getBounds();
        canvas.save();
        canvas.rotate(this.vo5p9AUA, bounds.exactCenterX(), bounds.exactCenterY());
        this.njNibPNp.eszJ2B0a(canvas, bounds);
        canvas.restore();
    }

    public final int eLbhX59K(float f10, int i10, int i11) {
        int i12 = (i10 >> 24) & 255;
        int i13 = (i10 >> 16) & 255;
        int i14 = (i10 >> 8) & 255;
        int i15 = i10 & 255;
        return ((i12 + ((int) ((((i11 >> 24) & 255) - i12) * f10))) << 24) | ((i13 + ((int) ((((i11 >> 16) & 255) - i13) * f10))) << 16) | ((i14 + ((int) ((((i11 >> 8) & 255) - i14) * f10))) << 8) | (i15 + ((int) (f10 * ((i11 & 255) - i15))));
    }

    public final void eszJ2B0a(float f10, RFQ3AA8 rfq3aa8) {
        uYRSwDm(f10, rfq3aa8);
        float fFloor = (float) (Math.floor(rfq3aa8.zPJpxWz() / 0.8f) + 1.0d);
        rfq3aa8.eImdmIyv(rfq3aa8.qLLw0g() + (((rfq3aa8.rjljd6i() - 0.01f) - rfq3aa8.qLLw0g()) * f10));
        rfq3aa8.bsO5Vo(rfq3aa8.rjljd6i());
        rfq3aa8.sMxPLer(rfq3aa8.zPJpxWz() + ((fFloor - rfq3aa8.zPJpxWz()) * f10));
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.njNibPNp.eLbhX59K();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public boolean isRunning() {
        return this.zYD7SXW6.isRunning();
    }

    public void ivfTYNl(float f10) {
        this.njNibPNp.mTWLV(f10);
        invalidateSelf();
    }

    public final void oZ7qYn(float f10) {
        this.vo5p9AUA = f10;
    }

    public void osx7Pl0E(int... iArr) {
        this.njNibPNp.n84TFkA9(iArr);
        this.njNibPNp.oyaOvpOs(0);
        invalidateSelf();
    }

    public void q1ORKN(int i10) {
        if (i10 == 0) {
            rjljd6i(11.0f, 3.0f, 12.0f, 6.0f);
        } else {
            rjljd6i(7.5f, 2.5f, 10.0f, 5.0f);
        }
        invalidateSelf();
    }

    public void qLLw0g(float f10) {
        this.njNibPNp.mK94T(f10);
        invalidateSelf();
    }

    public final void rjljd6i(float f10, float f11, float f12, float f13) {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        float f14 = this.gmzPK.getDisplayMetrics().density;
        rfq3aa8.mK94T(f11 * f14);
        rfq3aa8.rJCQt16(f10 * f14);
        rfq3aa8.oyaOvpOs(0);
        rfq3aa8.yxejkub(f12 * f14, f13 * f14);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
        this.njNibPNp.uYRSwDm(i10);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.njNibPNp.rtsRj(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public void start() {
        this.zYD7SXW6.cancel();
        this.njNibPNp.eTQUrp();
        if (this.njNibPNp.zDWsfFRp() != this.njNibPNp.dUI84()) {
            this.fdmP9GD = true;
            this.zYD7SXW6.setDuration(666L);
            this.zYD7SXW6.start();
        } else {
            this.njNibPNp.oyaOvpOs(0);
            this.njNibPNp.uTIfLNK0();
            this.zYD7SXW6.setDuration(1332L);
            this.zYD7SXW6.start();
        }
    }

    @Override // android.graphics.drawable.Animatable
    public void stop() {
        this.zYD7SXW6.cancel();
        oZ7qYn(0.0f);
        this.njNibPNp.c1pvtY(false);
        this.njNibPNp.oyaOvpOs(0);
        this.njNibPNp.uTIfLNK0();
        invalidateSelf();
    }

    public final void uTIfLNK0() {
        RFQ3AA8 rfq3aa8 = this.njNibPNp;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new MY3jR(rfq3aa8));
        valueAnimatorOfFloat.setRepeatCount(-1);
        valueAnimatorOfFloat.setRepeatMode(1);
        valueAnimatorOfFloat.setInterpolator(vskcqLTQ);
        valueAnimatorOfFloat.addListener(new C0715AAnYcst(rfq3aa8));
        this.zYD7SXW6 = valueAnimatorOfFloat;
    }

    public void uYRSwDm(float f10, RFQ3AA8 rfq3aa8) {
        if (f10 > 0.75f) {
            rfq3aa8.jAM6dcNA(eLbhX59K((f10 - 0.75f) / 0.25f, rfq3aa8.oZ7qYn(), rfq3aa8.ivfTYNl()));
        } else {
            rfq3aa8.jAM6dcNA(rfq3aa8.oZ7qYn());
        }
    }

    public void zDWsfFRp(boolean z10) {
        this.njNibPNp.c1pvtY(z10);
        invalidateSelf();
    }

    public void zPJpxWz(float f10, float f11) {
        this.njNibPNp.eImdmIyv(f10);
        this.njNibPNp.bsO5Vo(f11);
        invalidateSelf();
    }

    /* JADX INFO: renamed from: androidx.swiperefreshlayout.widget.AAnYcst$AAnYcst, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Obfuscated */
    public class C0715AAnYcst implements Animator.AnimatorListener {
        public final /* synthetic */ RFQ3AA8 eszJ2B0a;

        public C0715AAnYcst(RFQ3AA8 rfq3aa8) {
            this.eszJ2B0a = rfq3aa8;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            AAnYcst.this.aXYSYCVY(1.0f, this.eszJ2B0a, true);
            this.eszJ2B0a.eTQUrp();
            this.eszJ2B0a.q1ORKN();
            AAnYcst aAnYcst = AAnYcst.this;
            if (!aAnYcst.fdmP9GD) {
                aAnYcst.xINpNt2d += 1.0f;
                return;
            }
            aAnYcst.fdmP9GD = false;
            animator.cancel();
            animator.setDuration(1332L);
            animator.start();
            this.eszJ2B0a.c1pvtY(false);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AAnYcst.this.xINpNt2d = 0.0f;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
        }
    }
}
