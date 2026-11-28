package com.google.android.material.timepicker;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.ZKBAd;
import g13xi.Bv3FS;
import g13xi.N1vNRFSd;
import g13xi.VVpVRy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.one97.storefront.utils.SFConstants;
import rsd3jae.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
class ClockHandView extends View {
    public final Paint bBHqyf;
    public final int cOkM2;
    public final float ca3iT;
    public boolean dNE3s;
    public float fdmP9GD;
    public final ValueAnimator gmzPK;
    public final List i2VlO;
    public int kEFka3;
    public double lw3QOa;
    public final int njNibPNp;
    public final int pz7TsV;
    public int qLTwSRg;
    public float sRtu3PUY;
    public final TimeInterpolator vo5p9AUA;
    public boolean vskcqLTQ;
    public float xINpNt2d;
    public final RectF xnFvJEz;
    public boolean ytgMq;
    public boolean zYD7SXW6;
    public final int zigsCJW;

    /* JADX INFO: compiled from: Obfuscated */
    public interface AAnYcst {
        void eLbhX59K(float f10, boolean z10);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR extends AnimatorListenerAdapter {
        public MY3jR() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            animator.end();
        }
    }

    public ClockHandView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.materialClockStyle);
    }

    public static /* synthetic */ void eszJ2B0a(ClockHandView clockHandView, ValueAnimator valueAnimator) {
        clockHandView.getClass();
        clockHandView.yxejkub(((Float) valueAnimator.getAnimatedValue()).floatValue(), true);
    }

    public void aXYSYCVY(AAnYcst aAnYcst) {
        this.i2VlO.add(aAnYcst);
    }

    public float dUI84() {
        return this.sRtu3PUY;
    }

    public final void eLbhX59K(float f10, float f11) {
        this.kEFka3 = xthhf.MY3jR.eszJ2B0a((float) (getWidth() / 2), (float) (getHeight() / 2), f10, f11) > ((float) oZ7qYn(2)) + ZKBAd.dUI84(getContext(), 12) ? 1 : 2;
    }

    public RectF ivfTYNl() {
        return this.xnFvJEz;
    }

    public void mTWLV(boolean z10) {
        if (this.dNE3s && !z10) {
            this.kEFka3 = 1;
        }
        this.dNE3s = z10;
        invalidate();
    }

    public final int oZ7qYn(int i10) {
        return i10 == 2 ? Math.round(this.qLTwSRg * 0.66f) : this.qLTwSRg;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        zDWsfFRp(canvas);
    }

    @Override // android.view.View
    public void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        super.onLayout(z10, i10, i11, i12, i13);
        if (this.gmzPK.isRunning()) {
            return;
        }
        uTIfLNK0(dUI84());
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        boolean z11;
        boolean z12;
        int actionMasked = motionEvent.getActionMasked();
        float x10 = motionEvent.getX();
        float y10 = motionEvent.getY();
        if (actionMasked == 0) {
            this.xINpNt2d = x10;
            this.fdmP9GD = y10;
            this.vskcqLTQ = true;
            this.ytgMq = false;
            z10 = true;
            z11 = false;
            z12 = false;
        } else if (actionMasked == 1 || actionMasked == 2) {
            int i10 = (int) (x10 - this.xINpNt2d);
            int i11 = (int) (y10 - this.fdmP9GD);
            this.vskcqLTQ = (i10 * i10) + (i11 * i11) > this.pz7TsV;
            z11 = this.ytgMq;
            boolean z13 = actionMasked == 1;
            if (this.dNE3s) {
                eLbhX59K(x10, y10);
            }
            z12 = z13;
            z10 = false;
        } else {
            z11 = false;
            z10 = false;
            z12 = false;
        }
        this.ytgMq |= qLLw0g(x10, y10, z11, z10, z12);
        return true;
    }

    public final int osx7Pl0E(float f10, float f11) {
        int degrees = (int) Math.toDegrees(Math.atan2(f11 - (getHeight() / 2), f10 - (getWidth() / 2)));
        int i10 = degrees + 90;
        return i10 < 0 ? degrees + SFConstants.REMINDER_ANIMATION_SMALL_TO_BIG_DURATION : i10;
    }

    public void q1ORKN(int i10) {
        this.qLTwSRg = i10;
        invalidate();
    }

    public final boolean qLLw0g(float f10, float f11, boolean z10, boolean z11, boolean z12) {
        float fOsx7Pl0E = osx7Pl0E(f10, f11);
        boolean z13 = false;
        boolean z14 = dUI84() != fOsx7Pl0E;
        if (z11 && z14) {
            return true;
        }
        if (!z14 && !z10) {
            return false;
        }
        if (z12 && this.zYD7SXW6) {
            z13 = true;
        }
        uYRSwDm(fOsx7Pl0E, z13);
        return true;
    }

    public int rjljd6i() {
        return this.zigsCJW;
    }

    public void uTIfLNK0(float f10) {
        uYRSwDm(f10, false);
    }

    public void uYRSwDm(float f10, boolean z10) {
        ValueAnimator valueAnimator = this.gmzPK;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z10) {
            yxejkub(f10, false);
            return;
        }
        Pair pairZPJpxWz = zPJpxWz(f10);
        this.gmzPK.setFloatValues(((Float) pairZPJpxWz.first).floatValue(), ((Float) pairZPJpxWz.second).floatValue());
        this.gmzPK.setDuration(this.njNibPNp);
        this.gmzPK.setInterpolator(this.vo5p9AUA);
        this.gmzPK.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.google.android.material.timepicker.MY3jR
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                ClockHandView.eszJ2B0a(this.eszJ2B0a, valueAnimator2);
            }
        });
        this.gmzPK.addListener(new MY3jR());
        this.gmzPK.start();
    }

    public final void yxejkub(float f10, boolean z10) {
        float f11 = f10 % 360.0f;
        this.sRtu3PUY = f11;
        this.lw3QOa = Math.toRadians(f11 - 90.0f);
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        float fOZ7qYn = oZ7qYn(this.kEFka3);
        float fCos = width + (((float) Math.cos(this.lw3QOa)) * fOZ7qYn);
        float fSin = height + (fOZ7qYn * ((float) Math.sin(this.lw3QOa)));
        RectF rectF = this.xnFvJEz;
        int i10 = this.zigsCJW;
        rectF.set(fCos - i10, fSin - i10, fCos + i10, fSin + i10);
        Iterator it2 = this.i2VlO.iterator();
        while (it2.hasNext()) {
            ((AAnYcst) it2.next()).eLbhX59K(f11, z10);
        }
        invalidate();
    }

    public final void zDWsfFRp(Canvas canvas) {
        int height = getHeight() / 2;
        int width = getWidth() / 2;
        int iOZ7qYn = oZ7qYn(this.kEFka3);
        float f10 = width;
        float f11 = iOZ7qYn;
        float fCos = (((float) Math.cos(this.lw3QOa)) * f11) + f10;
        float f12 = height;
        float fSin = (f11 * ((float) Math.sin(this.lw3QOa))) + f12;
        this.bBHqyf.setStrokeWidth(0.0f);
        canvas.drawCircle(fCos, fSin, this.zigsCJW, this.bBHqyf);
        double dSin = Math.sin(this.lw3QOa);
        double dCos = Math.cos(this.lw3QOa);
        double d10 = iOZ7qYn - this.zigsCJW;
        this.bBHqyf.setStrokeWidth(this.cOkM2);
        canvas.drawLine(f10, f12, width + ((int) (dCos * d10)), height + ((int) (d10 * dSin)), this.bBHqyf);
        canvas.drawCircle(f10, f12, this.ca3iT, this.bBHqyf);
    }

    public final Pair zPJpxWz(float f10) {
        float fDUI84 = dUI84();
        if (Math.abs(fDUI84 - f10) > 180.0f) {
            if (fDUI84 > 180.0f && f10 < 180.0f) {
                f10 += 360.0f;
            }
            if (fDUI84 < 180.0f && f10 > 180.0f) {
                fDUI84 += 360.0f;
            }
        }
        return new Pair(Float.valueOf(fDUI84), Float.valueOf(f10));
    }

    public ClockHandView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.gmzPK = new ValueAnimator();
        this.i2VlO = new ArrayList();
        Paint paint = new Paint();
        this.bBHqyf = paint;
        this.xnFvJEz = new RectF();
        this.kEFka3 = 1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, VVpVRy.ClockHandView, i10, Bv3FS.Widget_MaterialComponents_TimePicker_Clock);
        this.njNibPNp = JQAVH.osx7Pl0E(context, g13xi.RFQ3AA8.motionDurationLong2, 200);
        this.vo5p9AUA = JQAVH.dUI84(context, g13xi.RFQ3AA8.motionEasingEmphasizedInterpolator, dkax3h0.MY3jR.aXYSYCVY);
        this.qLTwSRg = typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.ClockHandView_materialCircleRadius, 0);
        this.zigsCJW = typedArrayObtainStyledAttributes.getDimensionPixelSize(VVpVRy.ClockHandView_selectorSize, 0);
        Resources resources = getResources();
        this.cOkM2 = resources.getDimensionPixelSize(N1vNRFSd.material_clock_hand_stroke_width);
        this.ca3iT = resources.getDimensionPixelSize(N1vNRFSd.material_clock_hand_center_dot_radius);
        int color = typedArrayObtainStyledAttributes.getColor(VVpVRy.ClockHandView_clockHandColor, 0);
        paint.setAntiAlias(true);
        paint.setColor(color);
        uTIfLNK0(0.0f);
        this.pz7TsV = ViewConfiguration.get(context).getScaledTouchSlop();
        B7egvu.aB0u11(this, 2);
        typedArrayObtainStyledAttributes.recycle();
    }
}
