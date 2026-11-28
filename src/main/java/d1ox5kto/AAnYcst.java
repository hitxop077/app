package d1ox5kto;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public final class AAnYcst extends Drawable {
    public final Paint aXYSYCVY;
    public final Rect eLbhX59K;
    public final ValueAnimator.AnimatorUpdateListener eszJ2B0a = new MY3jR();
    public ValueAnimator ivfTYNl;
    public com.facebook.shimmer.MY3jR osx7Pl0E;
    public final Matrix zDWsfFRp;

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ValueAnimator.AnimatorUpdateListener {
        public MY3jR() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            AAnYcst.this.invalidateSelf();
        }
    }

    public AAnYcst() {
        Paint paint = new Paint();
        this.aXYSYCVY = paint;
        this.eLbhX59K = new Rect();
        this.zDWsfFRp = new Matrix();
        paint.setAntiAlias(true);
    }

    public void aXYSYCVY() {
        com.facebook.shimmer.MY3jR mY3jR;
        ValueAnimator valueAnimator = this.ivfTYNl;
        if (valueAnimator == null || valueAnimator.isStarted() || (mY3jR = this.osx7Pl0E) == null || !mY3jR.mTWLV || getCallback() == null) {
            return;
        }
        this.ivfTYNl.start();
    }

    public final void dUI84() {
        com.facebook.shimmer.MY3jR mY3jR;
        Shader radialGradient;
        Rect bounds = getBounds();
        int iWidth = bounds.width();
        int iHeight = bounds.height();
        if (iWidth == 0 || iHeight == 0 || (mY3jR = this.osx7Pl0E) == null) {
            return;
        }
        int iZDWsfFRp = mY3jR.zDWsfFRp(iWidth);
        int iEszJ2B0a = this.osx7Pl0E.eszJ2B0a(iHeight);
        com.facebook.shimmer.MY3jR mY3jR2 = this.osx7Pl0E;
        boolean z10 = true;
        if (mY3jR2.dUI84 != 1) {
            int i10 = mY3jR2.zDWsfFRp;
            if (i10 != 1 && i10 != 3) {
                z10 = false;
            }
            if (z10) {
                iZDWsfFRp = 0;
            }
            if (!z10) {
                iEszJ2B0a = 0;
            }
            float f10 = iEszJ2B0a;
            com.facebook.shimmer.MY3jR mY3jR3 = this.osx7Pl0E;
            radialGradient = new LinearGradient(0.0f, 0.0f, iZDWsfFRp, f10, mY3jR3.aXYSYCVY, mY3jR3.eszJ2B0a, Shader.TileMode.CLAMP);
        } else {
            float f11 = iEszJ2B0a / 2.0f;
            float fMax = (float) (((double) Math.max(iZDWsfFRp, iEszJ2B0a)) / Math.sqrt(2.0d));
            com.facebook.shimmer.MY3jR mY3jR4 = this.osx7Pl0E;
            radialGradient = new RadialGradient(iZDWsfFRp / 2.0f, f11, fMax, mY3jR4.aXYSYCVY, mY3jR4.eszJ2B0a, Shader.TileMode.CLAMP);
        }
        this.aXYSYCVY.setShader(radialGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        float fELbhX59K;
        float fELbhX59K2;
        if (this.osx7Pl0E == null || this.aXYSYCVY.getShader() == null) {
            return;
        }
        float fTan = (float) Math.tan(Math.toRadians(this.osx7Pl0E.uYRSwDm));
        float fHeight = this.eLbhX59K.height() + (this.eLbhX59K.width() * fTan);
        float fWidth = this.eLbhX59K.width() + (fTan * this.eLbhX59K.height());
        ValueAnimator valueAnimator = this.ivfTYNl;
        float f10 = 0.0f;
        float animatedFraction = valueAnimator != null ? valueAnimator.getAnimatedFraction() : 0.0f;
        int i10 = this.osx7Pl0E.zDWsfFRp;
        if (i10 != 1) {
            if (i10 == 2) {
                fELbhX59K2 = eLbhX59K(fWidth, -fWidth, animatedFraction);
            } else if (i10 != 3) {
                fELbhX59K2 = eLbhX59K(-fWidth, fWidth, animatedFraction);
            } else {
                fELbhX59K = eLbhX59K(fHeight, -fHeight, animatedFraction);
            }
            f10 = fELbhX59K2;
            fELbhX59K = 0.0f;
        } else {
            fELbhX59K = eLbhX59K(-fHeight, fHeight, animatedFraction);
        }
        this.zDWsfFRp.reset();
        this.zDWsfFRp.setRotate(this.osx7Pl0E.uYRSwDm, this.eLbhX59K.width() / 2.0f, this.eLbhX59K.height() / 2.0f);
        this.zDWsfFRp.postTranslate(f10, fELbhX59K);
        this.aXYSYCVY.getShader().setLocalMatrix(this.zDWsfFRp);
        canvas.drawRect(this.eLbhX59K, this.aXYSYCVY);
    }

    public final float eLbhX59K(float f10, float f11, float f12) {
        return f10 + ((f11 - f10) * f12);
    }

    public boolean eszJ2B0a() {
        ValueAnimator valueAnimator = this.ivfTYNl;
        return valueAnimator != null && valueAnimator.isStarted();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        com.facebook.shimmer.MY3jR mY3jR = this.osx7Pl0E;
        if (mY3jR != null) {
            return (mY3jR.yxejkub || mY3jR.rJCQt16) ? -3 : -1;
        }
        return -1;
    }

    public void ivfTYNl() {
        if (this.ivfTYNl == null || eszJ2B0a() || getCallback() == null) {
            return;
        }
        this.ivfTYNl.start();
    }

    public final void oZ7qYn() {
        boolean zIsStarted;
        if (this.osx7Pl0E == null) {
            return;
        }
        ValueAnimator valueAnimator = this.ivfTYNl;
        if (valueAnimator != null) {
            zIsStarted = valueAnimator.isStarted();
            this.ivfTYNl.cancel();
            this.ivfTYNl.removeAllUpdateListeners();
        } else {
            zIsStarted = false;
        }
        com.facebook.shimmer.MY3jR mY3jR = this.osx7Pl0E;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, (mY3jR.n84TFkA9 / mY3jR.oyaOvpOs) + 1.0f);
        this.ivfTYNl = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setRepeatMode(this.osx7Pl0E.rtsRj);
        this.ivfTYNl.setRepeatCount(this.osx7Pl0E.jAM6dcNA);
        ValueAnimator valueAnimator2 = this.ivfTYNl;
        com.facebook.shimmer.MY3jR mY3jR2 = this.osx7Pl0E;
        valueAnimator2.setDuration(mY3jR2.oyaOvpOs + mY3jR2.n84TFkA9);
        this.ivfTYNl.addUpdateListener(this.eszJ2B0a);
        if (zIsStarted) {
            this.ivfTYNl.start();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        this.eLbhX59K.set(0, 0, rect.width(), rect.height());
        dUI84();
        aXYSYCVY();
    }

    public void osx7Pl0E() {
        if (this.ivfTYNl == null || !eszJ2B0a()) {
            return;
        }
        this.ivfTYNl.cancel();
    }

    public void zDWsfFRp(com.facebook.shimmer.MY3jR mY3jR) {
        this.osx7Pl0E = mY3jR;
        if (mY3jR != null) {
            this.aXYSYCVY.setXfermode(new PorterDuffXfermode(this.osx7Pl0E.rJCQt16 ? PorterDuff.Mode.DST_IN : PorterDuff.Mode.SRC_IN));
        }
        dUI84();
        oZ7qYn();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i10) {
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }
}
