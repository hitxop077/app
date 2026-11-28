package com.paytmbank.walletnew.passbook.spendanalytics.piechart;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.paytmbank.walletnew.MsY3Fb1M;
import com.paytmbank.walletnew.XbU7b;
import java.util.ArrayList;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractCircularGraphView extends View implements View.OnTouchListener {
    public boolean dNE3s;
    public float fdmP9GD;
    public final int gmzPK;
    public final int njNibPNp;
    public int pz7TsV;
    public final int vo5p9AUA;
    public Paint vskcqLTQ;
    public ArrayList xINpNt2d;
    public int zYD7SXW6;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst implements Animator.AnimatorListener {
        public AAnYcst() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            AbstractCircularGraphView.this.dNE3s = false;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            AbstractCircularGraphView abstractCircularGraphView = AbstractCircularGraphView.this;
            abstractCircularGraphView.dNE3s = false;
            abstractCircularGraphView.q1ORKN();
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
            AbstractCircularGraphView.this.dNE3s = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            AbstractCircularGraphView.this.dNE3s = true;
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ValueAnimator.AnimatorUpdateListener {
        public MY3jR() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            AbstractCircularGraphView abstractCircularGraphView = AbstractCircularGraphView.this;
            abstractCircularGraphView.pz7TsV = (int) fFloatValue;
            abstractCircularGraphView.invalidate();
        }
    }

    public AbstractCircularGraphView(Context context) {
        this(context, null);
    }

    public final int aXYSYCVY(int i10) {
        return (int) TypedValue.applyDimension(1, i10, getContext().getResources().getDisplayMetrics());
    }

    public abstract void dUI84(int i10, XbU7b xbU7b);

    public void eLbhX59K() {
        for (int i10 = 0; i10 < this.xINpNt2d.size(); i10++) {
            this.fdmP9GD += ((XbU7b) this.xINpNt2d.get(i10)).eszJ2B0a().floatValue();
        }
    }

    public final int eszJ2B0a(float f10, int i10, int i11) {
        float f11;
        if (i10 <= 0 || i11 <= 0 || f10 <= 0.0f) {
            if (i10 >= 0 || i11 <= 0 || f10 >= 0.0f) {
                if (i10 < 0 && i11 < 0 && f10 > 0.0f) {
                    f11 = 180.0f;
                } else if (i10 > 0 && i11 < 0 && f10 < 0.0f) {
                    f10 += 90.0f;
                    f11 = 270.0f;
                }
                f10 += f11;
            } else {
                f10 = f10 + 90.0f + 90.0f;
            }
        }
        return (int) (360.0f - f10);
    }

    public final void ivfTYNl(float f10, int i10, XbU7b xbU7b) {
        float fIvfTYNl;
        float fFloatValue = xbU7b.aXYSYCVY(this.fdmP9GD).floatValue() / 2.0f;
        float fDUI84 = f10 - xbU7b.dUI84();
        if (f10 > 270.0f || f10 < 90.0f) {
            fIvfTYNl = (f10 > 270.0f || f10 == 0.0f) ? (((this.pz7TsV - ((int) (f10 - 270.0f))) + fDUI84) - fFloatValue) % 360.0f : ((((this.pz7TsV - ((int) (f10 + 90.0f))) + fDUI84) - fFloatValue) % 360.0f) + 360.0f;
        } else {
            fIvfTYNl = (((this.pz7TsV + (270.0f - f10)) - (xbU7b.ivfTYNl() - f10)) + fFloatValue) % 360.0f;
        }
        float fAbs = Math.abs(this.pz7TsV - fIvfTYNl);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.pz7TsV, fIvfTYNl);
        valueAnimatorOfFloat.addUpdateListener(new MY3jR());
        valueAnimatorOfFloat.addListener(new AAnYcst());
        valueAnimatorOfFloat.setInterpolator(new AccelerateDecelerateInterpolator());
        valueAnimatorOfFloat.setDuration((long) (((fAbs * 1000.0f) / 360.0f) + 250.0f));
        valueAnimatorOfFloat.start();
    }

    public final void oZ7qYn(AttributeSet attributeSet) {
        Paint paint = new Paint(1);
        this.vskcqLTQ = paint;
        paint.setStyle(Paint.Style.STROKE);
        this.pz7TsV = 0;
        if (getContext().obtainStyledAttributes(attributeSet, MsY3Fb1M.WalletAbstractCircularGraphView).getBoolean(MsY3Fb1M.WalletAbstractCircularGraphView_walletisTouchEnabled, false)) {
            setOnTouchListener(this);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int i10;
        super.onDraw(canvas);
        ArrayList arrayList = this.xINpNt2d;
        if (arrayList == null || arrayList.size() == 0) {
            return;
        }
        RectF rectF = new RectF();
        float f10 = this.pz7TsV;
        int i11 = 0;
        while (i11 < this.xINpNt2d.size()) {
            XbU7b xbU7b = (XbU7b) this.xINpNt2d.get(i11);
            this.vskcqLTQ.setColor(xbU7b.eLbhX59K().intValue());
            float fFloatValue = xbU7b.aXYSYCVY(this.fdmP9GD).floatValue();
            if (i11 == this.zYD7SXW6) {
                int i12 = this.gmzPK;
                int i13 = this.vo5p9AUA;
                i10 = (i12 + (i13 >> 1)) - (i13 - this.njNibPNp);
            } else {
                i10 = this.gmzPK + (this.njNibPNp >> 1);
            }
            float f11 = i10;
            rectF.set(f11, f11, getWidth() - f11, getHeight() - f11);
            this.vskcqLTQ.setStrokeWidth(i11 == this.zYD7SXW6 ? this.vo5p9AUA : this.njNibPNp);
            canvas.drawArc(rectF, f10, fFloatValue, false, this.vskcqLTQ);
            f10 += fFloatValue;
            i11++;
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.dNE3s) {
            return false;
        }
        int x10 = (int) motionEvent.getX();
        int y10 = (int) motionEvent.getY();
        if (motionEvent.getAction() == 0) {
            performHapticFeedback(1);
            osx7Pl0E(x10, y10);
        }
        return false;
    }

    public final void osx7Pl0E(int i10, int i11) {
        int width = getWidth() >> 1;
        int i12 = i10 - width;
        int i13 = (i11 - width) * (-1);
        if (width < Math.sqrt((i12 * i12) + (i13 * i13))) {
            return;
        }
        float fEszJ2B0a = eszJ2B0a((float) Math.toDegrees(Math.atan(((double) i13) / ((double) i12))), i12, i13);
        this.pz7TsV = (this.pz7TsV + 360) % 360;
        q1ORKN();
        int i14 = this.pz7TsV;
        float f10 = i14;
        float f11 = f10 < fEszJ2B0a ? fEszJ2B0a - f10 : (360 - i14) + fEszJ2B0a;
        float fFloatValue = 0.0f;
        for (int i15 = 0; i15 < this.xINpNt2d.size(); i15++) {
            fFloatValue += ((XbU7b) this.xINpNt2d.get(i15)).aXYSYCVY(this.fdmP9GD).floatValue();
            if (fFloatValue >= f11) {
                zDWsfFRp(f11, fEszJ2B0a, i15, (XbU7b) this.xINpNt2d.get(i15));
                return;
            }
        }
    }

    public final void q1ORKN() {
        float fFloatValue = this.pz7TsV;
        for (int i10 = 0; i10 < this.xINpNt2d.size(); i10++) {
            XbU7b xbU7b = (XbU7b) this.xINpNt2d.get(i10);
            xbU7b.osx7Pl0E(fFloatValue);
            fFloatValue = (xbU7b.aXYSYCVY(this.fdmP9GD).floatValue() + fFloatValue) % 360.0f;
            xbU7b.zDWsfFRp(fFloatValue);
        }
    }

    public void qLLw0g() {
        this.zYD7SXW6 = -1;
        this.xINpNt2d.clear();
        this.fdmP9GD = 0.0f;
        this.pz7TsV = 0;
        this.dNE3s = false;
    }

    public void rjljd6i() {
        this.zYD7SXW6 = -1;
        invalidate();
    }

    public final void zDWsfFRp(float f10, float f11, int i10, XbU7b xbU7b) {
        this.zYD7SXW6 = i10;
        invalidate();
        dUI84(i10, xbU7b);
        ivfTYNl(f11, i10, xbU7b);
    }

    public void zPJpxWz(int i10) {
        ArrayList arrayList = this.xINpNt2d;
        if (arrayList == null) {
            throw new IllegalArgumentException("No record found");
        }
        if (i10 < 0 || i10 >= arrayList.size()) {
            throw new IllegalArgumentException("Invalid index");
        }
        this.zYD7SXW6 = i10;
        XbU7b xbU7b = (XbU7b) this.xINpNt2d.get(i10);
        if (xbU7b.dUI84() == xbU7b.ivfTYNl()) {
            q1ORKN();
        }
        ivfTYNl(xbU7b.dUI84() + 1.0f, i10, xbU7b);
        dUI84(i10, xbU7b);
    }

    public AbstractCircularGraphView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public AbstractCircularGraphView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.njNibPNp = aXYSYCVY(15);
        this.vo5p9AUA = aXYSYCVY(20);
        this.gmzPK = aXYSYCVY(10);
        this.zYD7SXW6 = -1;
        this.xINpNt2d = new ArrayList();
        this.fdmP9GD = 0.0f;
        oZ7qYn(attributeSet);
    }
}
