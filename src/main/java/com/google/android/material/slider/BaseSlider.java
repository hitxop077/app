package com.google.android.material.slider;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import android.widget.SeekBar;
import androidx.core.view.B7egvu;
import com.google.android.material.internal.IMpOqqn;
import com.google.android.material.internal.ItX6BnZf;
import com.google.android.material.internal.ZKBAd;
import com.google.android.material.slider.BaseSlider;
import g13xi.Bv3FS;
import g13xi.Lx1jI;
import g13xi.VVpVRy;
import java.math.BigDecimal;
import java.math.MathContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.IntCompanionObject;
import n61oxo9k.LksRT6;
import q2br1ibc.HicDZW;
import q2br1ibc.SFMiYa;
import rsd3jae.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
abstract class BaseSlider<S extends BaseSlider<S, L, T>, L, T> extends View {
    public int aunfN;
    public final List bBHqyf;
    public int c7YX1WU9;
    public boolean cOkM2;
    public boolean cYUiV;
    public final List ca3iT;
    public final AccessibilityManager dNE3s;
    public float dUMDR3;
    public final RectF e6J7pX;
    public int egwiL;
    public Drawable fUgw8K;
    public final Paint fdmP9GD;
    public int fhDfH;
    public ColorStateList fuOP47Cb;
    public ColorStateList gCEutX;
    public int gWHlGdCk;
    public final Paint gmzPK;
    public int gzG2nSGx;
    public int hPPIn;
    public LNd998w i2VlO;
    public int iAc5tE;
    public MotionEvent iKLSkMU1;
    public float iSYsk6K;
    public final RectF j22Ow9vN;
    public float jG3Kcwxd;
    public int jac3rpKK;
    public int jjhZYMmG;
    public int kEFka3;
    public int kTQyJgB;
    public int lMYBjm1Z;
    public final int lw3QOa;
    public int lxTJQA;
    public int mmRtg;
    public final HicDZW n9X1Hwmn;
    public int nhkrxQ;
    public final Paint njNibPNp;
    public int p6iT88D;
    public ColorStateList pJRO5;
    public float[] pLwVUFgf;
    public boolean pl7gz;
    public final N1vNRFSd pz7TsV;
    public ArrayList qIFPdAS;
    public int qLTwSRg;
    public float qfNLGfG;
    public int rIHX3;
    public int rNBr2J6;
    public int rVVCuD;
    public final Path rpQQ1bZ;
    public ValueAnimator sRtu3PUY;
    public ColorStateList t6vEnjR;
    public int tEbMphw;
    public int tsE7SX;
    public int unpHX;
    public float utI2b6;
    public ColorStateList v89owQ;
    public final Paint vo5p9AUA;
    public final Paint vskcqLTQ;
    public List vuQglJb;
    public int vzUOf;
    public boolean w8CBmK;
    public final ViewTreeObserver.OnScrollChangedListener wF4dOnYr;
    public boolean x7Pg0Y;
    public int xDFeab8G;
    public final Paint xINpNt2d;
    public int xKNXp;
    public final List xnFvJEz;
    public boolean yTL1Gt;
    public ValueAnimator ytgMq;
    public final Paint zYD7SXW6;
    public int zigsCJW;
    public static final int mMP995 = Bv3FS.Widget_MaterialComponents_Slider;
    public static final int v5dmPkk = g13xi.RFQ3AA8.motionDurationMedium4;
    public static final int qOG2riO = g13xi.RFQ3AA8.motionDurationShort3;
    public static final int b1ifR025 = g13xi.RFQ3AA8.motionEasingEmphasizedInterpolator;
    public static final int jLPNJQ = g13xi.RFQ3AA8.motionEasingEmphasizedAccelerateInterpolator;

    /* JADX INFO: compiled from: Obfuscated */
    public class AAnYcst extends AnimatorListenerAdapter {
        public AAnYcst() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            ItX6BnZf itX6BnZfZPJpxWz = ZKBAd.zPJpxWz(BaseSlider.this);
            Iterator it2 = BaseSlider.this.ca3iT.iterator();
            while (it2.hasNext()) {
                itX6BnZfZPJpxWz.eszJ2B0a((fcamw5.MY3jR) it2.next());
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class MY3jR implements ValueAnimator.AnimatorUpdateListener {
        public MY3jR() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            Iterator it2 = BaseSlider.this.ca3iT.iterator();
            while (it2.hasNext()) {
                ((fcamw5.MY3jR) it2.next()).pv6OM(fFloatValue);
            }
            B7egvu.zlPyDfl(BaseSlider.this);
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class N1vNRFSd extends l3ox0gl.MY3jR {
        public final BaseSlider uYRSwDm;
        public final Rect yxejkub;

        public N1vNRFSd(BaseSlider baseSlider) {
            super(baseSlider);
            this.yxejkub = new Rect();
            this.uYRSwDm = baseSlider;
        }

        @Override // l3ox0gl.MY3jR
        public boolean eTQUrp(int i10, int i11, Bundle bundle) {
            if (!this.uYRSwDm.isEnabled()) {
                return false;
            }
            if (i11 != 4096 && i11 != 8192) {
                if (i11 == 16908349 && bundle != null && bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE")) {
                    if (this.uYRSwDm.iQPti(i10, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                        this.uYRSwDm.zgyCN88q();
                        this.uYRSwDm.postInvalidate();
                        oyaOvpOs(i10);
                        return true;
                    }
                }
                return false;
            }
            float fQ1ORKN = this.uYRSwDm.q1ORKN(20);
            if (i11 == 8192) {
                fQ1ORKN = -fQ1ORKN;
            }
            if (this.uYRSwDm.sVizei()) {
                fQ1ORKN = -fQ1ORKN;
            }
            if (!this.uYRSwDm.iQPti(i10, znp7wap.MY3jR.aXYSYCVY(this.uYRSwDm.getValues().get(i10).floatValue() + fQ1ORKN, this.uYRSwDm.getValueFrom(), this.uYRSwDm.getValueTo()))) {
                return false;
            }
            this.uYRSwDm.zgyCN88q();
            this.uYRSwDm.postInvalidate();
            oyaOvpOs(i10);
            return true;
        }

        @Override // l3ox0gl.MY3jR
        public void gA0EO(int i10, LksRT6 lksRT6) {
            lksRT6.aXYSYCVY(LksRT6.MY3jR.myMyVU);
            List<Float> values = this.uYRSwDm.getValues();
            float fFloatValue = values.get(i10).floatValue();
            float valueFrom = this.uYRSwDm.getValueFrom();
            float valueTo = this.uYRSwDm.getValueTo();
            if (this.uYRSwDm.isEnabled()) {
                if (fFloatValue > valueFrom) {
                    lksRT6.eszJ2B0a(8192);
                }
                if (fFloatValue < valueTo) {
                    lksRT6.eszJ2B0a(4096);
                }
            }
            lksRT6.jQ1un5PA(LksRT6.GU39Hcg.eszJ2B0a(1, valueFrom, valueTo, fFloatValue));
            lksRT6.cNOKsX(SeekBar.class.getName());
            StringBuilder sb2 = new StringBuilder();
            if (this.uYRSwDm.getContentDescription() != null) {
                sb2.append(this.uYRSwDm.getContentDescription());
                sb2.append(",");
            }
            String strETQUrp = this.uYRSwDm.eTQUrp(fFloatValue);
            String string = this.uYRSwDm.getContext().getString(Lx1jI.material_slider_value);
            if (values.size() > 1) {
                string = ydGaB1bU(i10);
            }
            sb2.append(String.format(Locale.US, "%s, %s", string, strETQUrp));
            lksRT6.pv6OM(sb2.toString());
            this.uYRSwDm.pGHyP(i10, this.yxejkub);
            lksRT6.zgyCN88q(this.yxejkub);
        }

        @Override // l3ox0gl.MY3jR
        public void jAM6dcNA(List list) {
            for (int i10 = 0; i10 < this.uYRSwDm.getValues().size(); i10++) {
                list.add(Integer.valueOf(i10));
            }
        }

        @Override // l3ox0gl.MY3jR
        public int rJCQt16(float f10, float f11) {
            for (int i10 = 0; i10 < this.uYRSwDm.getValues().size(); i10++) {
                this.uYRSwDm.pGHyP(i10, this.yxejkub);
                if (this.yxejkub.contains((int) f10, (int) f11)) {
                    return i10;
                }
            }
            return -1;
        }

        public final String ydGaB1bU(int i10) {
            if (i10 == this.uYRSwDm.getValues().size() - 1) {
                return this.uYRSwDm.getContext().getString(Lx1jI.material_slider_range_end);
            }
            return i10 == 0 ? this.uYRSwDm.getContext().getString(Lx1jI.material_slider_range_start) : "";
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class RFQ3AA8 {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[XbU7b.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[XbU7b.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[XbU7b.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[XbU7b.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                eszJ2B0a[XbU7b.BOTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static class SliderState extends View.BaseSavedState {
        public static final Parcelable.Creator<SliderState> CREATOR = new MY3jR();
        public ArrayList gmzPK;
        public float njNibPNp;
        public float vo5p9AUA;
        public boolean xINpNt2d;
        public float zYD7SXW6;

        /* JADX INFO: compiled from: Obfuscated */
        public class MY3jR implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: aXYSYCVY, reason: merged with bridge method [inline-methods] */
            public SliderState[] newArray(int i10) {
                return new SliderState[i10];
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: eszJ2B0a, reason: merged with bridge method [inline-methods] */
            public SliderState createFromParcel(Parcel parcel) {
                return new SliderState(parcel, null);
            }
        }

        public /* synthetic */ SliderState(Parcel parcel, MY3jR mY3jR) {
            this(parcel);
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeFloat(this.njNibPNp);
            parcel.writeFloat(this.vo5p9AUA);
            parcel.writeList(this.gmzPK);
            parcel.writeFloat(this.zYD7SXW6);
            parcel.writeBooleanArray(new boolean[]{this.xINpNt2d});
        }

        public SliderState(Parcelable parcelable) {
            super(parcelable);
        }

        public SliderState(Parcel parcel) {
            super(parcel);
            this.njNibPNp = parcel.readFloat();
            this.vo5p9AUA = parcel.readFloat();
            ArrayList arrayList = new ArrayList();
            this.gmzPK = arrayList;
            parcel.readList(arrayList, Float.class.getClassLoader());
            this.zYD7SXW6 = parcel.readFloat();
            this.xINpNt2d = parcel.createBooleanArray()[0];
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public enum XbU7b {
        BOTH,
        LEFT,
        RIGHT,
        NONE
    }

    public BaseSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, g13xi.RFQ3AA8.sliderStyle);
    }

    public static float wtGiK9b(ValueAnimator valueAnimator, float f10) {
        if (valueAnimator == null || !valueAnimator.isRunning()) {
            return f10;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        valueAnimator.cancel();
        return fFloatValue;
    }

    public static boolean ydGaB1bU(MotionEvent motionEvent) {
        return motionEvent.getToolType(0) == 3;
    }

    public final void aB0u11() {
        if (this.jG3Kcwxd > 0.0f && !rE2D9ww(this.utI2b6)) {
            throw new IllegalStateException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(this.jG3Kcwxd), Float.valueOf(this.dUMDR3), Float.valueOf(this.utI2b6)));
        }
    }

    public final boolean aNB31q(double d10) {
        double dDoubleValue = new BigDecimal(Double.toString(d10)).divide(new BigDecimal(Float.toString(this.jG3Kcwxd)), MathContext.DECIMAL64).doubleValue();
        return Math.abs(((double) Math.round(dDoubleValue)) - dDoubleValue) < 1.0E-4d;
    }

    public final boolean ajI4U(float f10) {
        return iQPti(this.rIHX3, f10);
    }

    public final boolean akPTh9t(int i10) {
        if (sVizei()) {
            i10 = i10 == Integer.MIN_VALUE ? IntCompanionObject.MAX_VALUE : -i10;
        }
        return wZvYQ(i10);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0042  */
    /* JADX WARN: Code duplicated, block: B:15:0x0053  */
    /* JADX WARN: Code duplicated, block: B:17:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x0074  */
    /* JADX WARN: Code duplicated, block: B:19:0x0088  */
    /* JADX WARN: Code duplicated, block: B:20:0x0097  */
    public final void asrpyB(Canvas canvas, Paint paint, RectF rectF, XbU7b xbU7b) {
        int i10;
        float fMax;
        int i11;
        int i12 = this.hPPIn;
        float f10 = i12 / 2.0f;
        float f11 = i12 / 2.0f;
        int[] iArr = RFQ3AA8.eszJ2B0a;
        int i13 = iArr[xbU7b.ordinal()];
        if (i13 != 1) {
            if (i13 == 2) {
                i10 = this.xDFeab8G;
            } else if (i13 == 3) {
                f10 = this.xDFeab8G;
            }
            paint.setStyle(Paint.Style.FILL);
            paint.setStrokeCap(Paint.Cap.BUTT);
            paint.setAntiAlias(true);
            this.rpQQ1bZ.reset();
            if (rectF.width() >= f10 + f11) {
                this.rpQQ1bZ.addRoundRect(rectF, fk0tr(f10, f11), Path.Direction.CW);
                canvas.drawPath(this.rpQQ1bZ, paint);
                return;
            }
            float fMin = Math.min(f10, f11);
            fMax = Math.max(f10, f11);
            canvas.save();
            this.rpQQ1bZ.addRoundRect(rectF, fMin, fMin, Path.Direction.CW);
            canvas.clipPath(this.rpQQ1bZ);
            i11 = iArr[xbU7b.ordinal()];
            if (i11 != 2) {
                RectF rectF2 = this.e6J7pX;
                float f12 = rectF.left;
                rectF2.set(f12, rectF.top, (2.0f * fMax) + f12, rectF.bottom);
            } else if (i11 != 3) {
                this.e6J7pX.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
            } else {
                RectF rectF3 = this.e6J7pX;
                float f13 = rectF.right;
                rectF3.set(f13 - (2.0f * fMax), rectF.top, f13, rectF.bottom);
            }
            canvas.drawRoundRect(this.e6J7pX, fMax, fMax, paint);
            canvas.restore();
        }
        i10 = this.xDFeab8G;
        f10 = i10;
        f11 = i10;
        paint.setStyle(Paint.Style.FILL);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        this.rpQQ1bZ.reset();
        if (rectF.width() >= f10 + f11) {
            this.rpQQ1bZ.addRoundRect(rectF, fk0tr(f10, f11), Path.Direction.CW);
            canvas.drawPath(this.rpQQ1bZ, paint);
            return;
        }
        float fMin2 = Math.min(f10, f11);
        fMax = Math.max(f10, f11);
        canvas.save();
        this.rpQQ1bZ.addRoundRect(rectF, fMin2, fMin2, Path.Direction.CW);
        canvas.clipPath(this.rpQQ1bZ);
        i11 = iArr[xbU7b.ordinal()];
        if (i11 != 2) {
            RectF rectF4 = this.e6J7pX;
            float f14 = rectF.left;
            rectF4.set(f14, rectF.top, (2.0f * fMax) + f14, rectF.bottom);
        } else if (i11 != 3) {
            this.e6J7pX.set(rectF.centerX() - fMax, rectF.top, rectF.centerX() + fMax, rectF.bottom);
        } else {
            RectF rectF5 = this.e6J7pX;
            float f15 = rectF.right;
            rectF5.set(f15 - (2.0f * fMax), rectF.top, f15, rectF.bottom);
        }
        canvas.drawRoundRect(this.e6J7pX, fMax, fMax, paint);
        canvas.restore();
    }

    public final void ax4dV() {
        int i10 = this.egwiL;
        if (i10 == 0 || i10 == 1) {
            if (this.rIHX3 == -1 || !isEnabled()) {
                eImdmIyv();
                return;
            } else {
                c1pvtY();
                return;
            }
        }
        if (i10 == 2) {
            eImdmIyv();
            return;
        }
        if (i10 != 3) {
            throw new IllegalArgumentException("Unexpected labelBehavior: " + this.egwiL);
        }
        if (isEnabled() && m7KrVcu()) {
            c1pvtY();
        } else {
            eImdmIyv();
        }
    }

    public boolean baBvqf() {
        if (this.rIHX3 != -1) {
            return true;
        }
        float fEgsKh = egsKh();
        float fOG3PNj = oG3PNj(fEgsKh);
        this.rIHX3 = 0;
        float fAbs = Math.abs(((Float) this.qIFPdAS.get(0)).floatValue() - fEgsKh);
        for (int i10 = 1; i10 < this.qIFPdAS.size(); i10++) {
            float fAbs2 = Math.abs(((Float) this.qIFPdAS.get(i10)).floatValue() - fEgsKh);
            float fOG3PNj2 = oG3PNj(((Float) this.qIFPdAS.get(i10)).floatValue());
            if (Float.compare(fAbs2, fAbs) > 0) {
                break;
            }
            boolean z10 = !sVizei() ? fOG3PNj2 - fOG3PNj >= 0.0f : fOG3PNj2 - fOG3PNj <= 0.0f;
            if (Float.compare(fAbs2, fAbs) < 0) {
                this.rIHX3 = i10;
            } else {
                if (Float.compare(fAbs2, fAbs) != 0) {
                    continue;
                } else {
                    if (Math.abs(fOG3PNj2 - fOG3PNj) < this.lw3QOa) {
                        this.rIHX3 = -1;
                        return false;
                    }
                    if (z10) {
                        this.rIHX3 = i10;
                    }
                }
            }
            fAbs = fAbs2;
        }
        return this.rIHX3 != -1;
    }

    public final void bsO5Vo(Canvas canvas, int i10, int i11, float f10, Drawable drawable) {
        canvas.save();
        canvas.translate((this.tEbMphw + ((int) (oqgjooY(f10) * i10))) - (drawable.getBounds().width() / 2.0f), i11 - (drawable.getBounds().height() / 2.0f));
        drawable.draw(canvas);
        canvas.restore();
    }

    public final void bzHsCEa(Canvas canvas) {
        if (!this.x7Pg0Y || this.jG3Kcwxd <= 0.0f) {
            return;
        }
        float[] fArrNyeBEo = nyeBEo();
        int iCeil = (int) Math.ceil(fArrNyeBEo[0] * ((this.pLwVUFgf.length / 2.0f) - 1.0f));
        int iFloor = (int) Math.floor(fArrNyeBEo[1] * ((this.pLwVUFgf.length / 2.0f) - 1.0f));
        if (iCeil > 0) {
            canvas.drawPoints(this.pLwVUFgf, 0, iCeil * 2, this.xINpNt2d);
        }
        if (iCeil <= iFloor) {
            canvas.drawPoints(this.pLwVUFgf, iCeil * 2, ((iFloor - iCeil) + 1) * 2, this.fdmP9GD);
        }
        int i10 = (iFloor + 1) * 2;
        float[] fArr = this.pLwVUFgf;
        if (i10 < fArr.length) {
            canvas.drawPoints(fArr, i10, fArr.length - i10, this.xINpNt2d);
        }
    }

    public final void c1pvtY() {
        if (!this.cOkM2) {
            this.cOkM2 = true;
            ValueAnimator valueAnimatorUYRSwDm = uYRSwDm(true);
            this.sRtu3PUY = valueAnimatorUYRSwDm;
            this.ytgMq = null;
            valueAnimatorUYRSwDm.start();
        }
        Iterator it2 = this.ca3iT.iterator();
        for (int i10 = 0; i10 < this.qIFPdAS.size() && it2.hasNext(); i10++) {
            if (i10 != this.rVVCuD) {
                supclA((fcamw5.MY3jR) it2.next(), ((Float) this.qIFPdAS.get(i10)).floatValue());
            }
        }
        if (!it2.hasNext()) {
            throw new IllegalStateException(String.format("Not enough labels(%d) to display all the values(%d)", Integer.valueOf(this.ca3iT.size()), Integer.valueOf(this.qIFPdAS.size())));
        }
        supclA((fcamw5.MY3jR) it2.next(), ((Float) this.qIFPdAS.get(this.rVVCuD)).floatValue());
    }

    public final void cNOKsX() {
        if (this.cYUiV) {
            sgCXktTD();
            pv6OM();
            aB0u11();
            nZaGFW();
            u4hrVG5i();
            gGesuy64();
            this.cYUiV = false;
        }
    }

    public final boolean ceTXybVl() {
        return this.gWHlGdCk > 0;
    }

    public final void cn2fu(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new IllegalArgumentException("At least one value must be set");
        }
        Collections.sort(arrayList);
        if (this.qIFPdAS.size() == arrayList.size() && this.qIFPdAS.equals(arrayList)) {
            return;
        }
        this.qIFPdAS = arrayList;
        this.cYUiV = true;
        this.rVVCuD = 0;
        zgyCN88q();
        yxejkub();
        rtsRj();
        postInvalidate();
    }

    public boolean d3penA() {
        return false;
    }

    public final void dhljW() {
        Iterator it2 = this.xnFvJEz.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
    }

    @Override // android.view.View
    public boolean dispatchHoverEvent(MotionEvent motionEvent) {
        return this.pz7TsV.qLLw0g(motionEvent) || super.dispatchHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        this.njNibPNp.setColor(gA0EO(this.fuOP47Cb));
        this.vo5p9AUA.setColor(gA0EO(this.gCEutX));
        this.xINpNt2d.setColor(gA0EO(this.t6vEnjR));
        this.fdmP9GD.setColor(gA0EO(this.pJRO5));
        this.vskcqLTQ.setColor(gA0EO(this.gCEutX));
        for (fcamw5.MY3jR mY3jR : this.ca3iT) {
            if (mY3jR.isStateful()) {
                mY3jR.setState(getDrawableState());
            }
        }
        if (this.n9X1Hwmn.isStateful()) {
            this.n9X1Hwmn.setState(getDrawableState());
        }
        this.zYD7SXW6.setColor(gA0EO(this.v89owQ));
        this.zYD7SXW6.setAlpha(63);
    }

    public final boolean e13FQ6() {
        return this.w8CBmK || !(getBackground() instanceof RippleDrawable);
    }

    public final void eImdmIyv() {
        if (this.cOkM2) {
            this.cOkM2 = false;
            ValueAnimator valueAnimatorUYRSwDm = uYRSwDm(false);
            this.ytgMq = valueAnimatorUYRSwDm;
            this.sRtu3PUY = null;
            valueAnimatorUYRSwDm.addListener(new AAnYcst());
            this.ytgMq.start();
        }
    }

    public final String eTQUrp(float f10) {
        if (d3penA()) {
            throw null;
        }
        return String.format(((float) ((int) f10)) == f10 ? "%.0f" : "%.2f", Float.valueOf(f10));
    }

    public final float egsKh() {
        float f10 = this.iSYsk6K;
        if (sVizei()) {
            f10 = 1.0f - f10;
        }
        float f11 = this.utI2b6;
        float f12 = this.dUMDR3;
        return (f10 * (f11 - f12)) + f12;
    }

    public final Drawable f4bPf(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        oZ7qYn(drawableNewDrawable);
        return drawableNewDrawable;
    }

    public final boolean fIz14cTt(MotionEvent motionEvent) {
        return !ydGaB1bU(motionEvent) && sgXstV();
    }

    public final float[] fk0tr(float f10, float f11) {
        return new float[]{f10, f10, f11, f11, f11, f11, f10, f10};
    }

    public final int gA0EO(ColorStateList colorStateList) {
        return colorStateList.getColorForState(getDrawableState(), colorStateList.getDefaultColor());
    }

    public final void gGesuy64() {
        float f10 = this.jG3Kcwxd;
        if (f10 == 0.0f) {
            return;
        }
        if (((int) f10) != f10) {
            String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "stepSize", Float.valueOf(f10));
        }
        float f11 = this.dUMDR3;
        if (((int) f11) != f11) {
            String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueFrom", Float.valueOf(f11));
        }
        float f12 = this.utI2b6;
        if (((int) f12) != f12) {
            String.format("Floating point value used for %s(%s). Using floats can have rounding errors which may result in incorrect values. Instead, consider using integers with a custom LabelFormatter to display the value correctly.", "valueTo", Float.valueOf(f12));
        }
    }

    public final void gOqrBax(Canvas canvas, int i10) {
        if (this.jjhZYMmG <= 0) {
            return;
        }
        if (this.qIFPdAS.size() >= 1) {
            ArrayList arrayList = this.qIFPdAS;
            float fFloatValue = ((Float) arrayList.get(arrayList.size() - 1)).floatValue();
            float f10 = this.utI2b6;
            if (fFloatValue < f10) {
                canvas.drawPoint(oG3PNj(f10), i10, this.vskcqLTQ);
            }
        }
        if (this.qIFPdAS.size() > 1) {
            float fFloatValue2 = ((Float) this.qIFPdAS.get(0)).floatValue();
            float f11 = this.dUMDR3;
            if (fFloatValue2 > f11) {
                canvas.drawPoint(oG3PNj(f11), i10, this.vskcqLTQ);
            }
        }
    }

    public final void gbFHS2(int i10) {
        LNd998w lNd998w = this.i2VlO;
        if (lNd998w == null) {
            this.i2VlO = new LNd998w(this, null);
        } else {
            removeCallbacks(lNd998w);
        }
        this.i2VlO.eszJ2B0a(i10);
        postDelayed(this.i2VlO, 200L);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public final int getAccessibilityFocusedVirtualViewId() {
        return this.pz7TsV.uTIfLNK0();
    }

    public int getActiveThumbIndex() {
        return this.rIHX3;
    }

    public int getFocusedThumbIndex() {
        return this.rVVCuD;
    }

    public int getHaloRadius() {
        return this.rNBr2J6;
    }

    public ColorStateList getHaloTintList() {
        return this.v89owQ;
    }

    public int getLabelBehavior() {
        return this.egwiL;
    }

    public float getMinSeparation() {
        return 0.0f;
    }

    public float getStepSize() {
        return this.jG3Kcwxd;
    }

    public float getThumbElevation() {
        return this.n9X1Hwmn.sMxPLer();
    }

    public int getThumbHeight() {
        return this.tsE7SX;
    }

    public int getThumbRadius() {
        return this.vzUOf / 2;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.n9X1Hwmn.fk0tr();
    }

    public float getThumbStrokeWidth() {
        return this.n9X1Hwmn.egsKh();
    }

    public ColorStateList getThumbTintList() {
        return this.n9X1Hwmn.c1pvtY();
    }

    public int getThumbTrackGapSize() {
        return this.gWHlGdCk;
    }

    public int getThumbWidth() {
        return this.vzUOf;
    }

    public int getTickActiveRadius() {
        return this.lMYBjm1Z;
    }

    public ColorStateList getTickActiveTintList() {
        return this.pJRO5;
    }

    public int getTickInactiveRadius() {
        return this.fhDfH;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.t6vEnjR;
    }

    public ColorStateList getTickTintList() {
        if (this.t6vEnjR.equals(this.pJRO5)) {
            return this.pJRO5;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.gCEutX;
    }

    public int getTrackHeight() {
        return this.hPPIn;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.fuOP47Cb;
    }

    public int getTrackInsideCornerSize() {
        return this.xDFeab8G;
    }

    public int getTrackSidePadding() {
        return this.tEbMphw;
    }

    public int getTrackStopIndicatorSize() {
        return this.jjhZYMmG;
    }

    public ColorStateList getTrackTintList() {
        if (this.fuOP47Cb.equals(this.gCEutX)) {
            return this.gCEutX;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.xKNXp;
    }

    public float getValueFrom() {
        return this.dUMDR3;
    }

    public float getValueTo() {
        return this.utI2b6;
    }

    public List<Float> getValues() {
        return new ArrayList(this.qIFPdAS);
    }

    public final void hOK23P5() {
        if (this.jG3Kcwxd <= 0.0f) {
            return;
        }
        cNOKsX();
        int iMin = Math.min((int) (((this.utI2b6 - this.dUMDR3) / this.jG3Kcwxd) + 1.0f), (this.xKNXp / this.lxTJQA) + 1);
        float[] fArr = this.pLwVUFgf;
        if (fArr == null || fArr.length != iMin * 2) {
            this.pLwVUFgf = new float[iMin * 2];
        }
        float f10 = this.xKNXp / (iMin - 1);
        for (int i10 = 0; i10 < iMin * 2; i10 += 2) {
            float[] fArr2 = this.pLwVUFgf;
            fArr2[i10] = this.tEbMphw + ((i10 / 2.0f) * f10);
            fArr2[i10 + 1] = uTIfLNK0();
        }
    }

    public final Boolean htsFy(int i10, KeyEvent keyEvent) {
        if (i10 == 61) {
            if (keyEvent.hasNoModifiers()) {
                return Boolean.valueOf(wZvYQ(1));
            }
            return keyEvent.isShiftPressed() ? Boolean.valueOf(wZvYQ(-1)) : Boolean.FALSE;
        }
        if (i10 != 66) {
            if (i10 != 81) {
                if (i10 == 69) {
                    wZvYQ(-1);
                    return Boolean.TRUE;
                }
                if (i10 != 70) {
                    switch (i10) {
                        case 21:
                            akPTh9t(-1);
                            return Boolean.TRUE;
                        case 22:
                            akPTh9t(1);
                            return Boolean.TRUE;
                        case 23:
                            break;
                        default:
                            return null;
                    }
                }
            }
            wZvYQ(1);
            return Boolean.TRUE;
        }
        this.rIHX3 = this.rVVCuD;
        postInvalidate();
        return Boolean.TRUE;
    }

    public final boolean iQPti(int i10, float f10) {
        this.rVVCuD = i10;
        if (Math.abs(f10 - ((Float) this.qIFPdAS.get(i10)).floatValue()) < 1.0E-4d) {
            return false;
        }
        this.qIFPdAS.set(i10, Float.valueOf(jdF33N(i10, f10)));
        jAM6dcNA(i10);
        return true;
    }

    public final void jAM6dcNA(int i10) {
        Iterator it2 = this.bBHqyf.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            ((Float) this.qIFPdAS.get(i10)).floatValue();
            throw null;
        }
        AccessibilityManager accessibilityManager = this.dNE3s;
        if (accessibilityManager == null || !accessibilityManager.isEnabled()) {
            return;
        }
        gbFHS2(i10);
    }

    public final boolean jNLC3lHE() {
        int iMax = this.qLTwSRg + Math.max(Math.max(Math.max((this.vzUOf / 2) - this.kEFka3, 0), Math.max((this.hPPIn - this.nhkrxQ) / 2, 0)), Math.max(Math.max(this.lMYBjm1Z - this.gzG2nSGx, 0), Math.max(this.fhDfH - this.aunfN, 0)));
        if (this.tEbMphw == iMax) {
            return false;
        }
        this.tEbMphw = iMax;
        if (!B7egvu.yiLiUsMh(this)) {
            return true;
        }
        k1RnCK1W(getWidth());
        return true;
    }

    public final float jdF33N(int i10, float f10) {
        float minSeparation = getMinSeparation();
        if (this.p6iT88D == 0) {
            minSeparation = rJCQt16(minSeparation);
        }
        if (sVizei()) {
            minSeparation = -minSeparation;
        }
        int i11 = i10 + 1;
        int i12 = i10 - 1;
        return znp7wap.MY3jR.aXYSYCVY(f10, i12 < 0 ? this.dUMDR3 : ((Float) this.qIFPdAS.get(i12)).floatValue() + minSeparation, i11 >= this.qIFPdAS.size() ? this.utI2b6 : ((Float) this.qIFPdAS.get(i11)).floatValue() - minSeparation);
    }

    public final void k1RnCK1W(int i10) {
        this.xKNXp = Math.max(i10 - (this.tEbMphw * 2), 0);
        hOK23P5();
    }

    public final boolean kOOHmYh() {
        int iMax = Math.max(this.unpHX, Math.max(this.hPPIn + getPaddingTop() + getPaddingBottom(), this.tsE7SX + getPaddingTop() + getPaddingBottom()));
        if (iMax == this.jac3rpKK) {
            return false;
        }
        this.jac3rpKK = iMax;
        return true;
    }

    public final boolean m7KrVcu() {
        Rect rect = new Rect();
        ZKBAd.rjljd6i(this).getHitRect(rect);
        return getLocalVisibleRect(rect);
    }

    public final void mK94T(int i10) {
        if (i10 == 1) {
            wZvYQ(IntCompanionObject.MAX_VALUE);
            return;
        }
        if (i10 == 2) {
            wZvYQ(Integer.MIN_VALUE);
        } else if (i10 == 17) {
            akPTh9t(IntCompanionObject.MAX_VALUE);
        } else {
            if (i10 != 66) {
                return;
            }
            akPTh9t(Integer.MIN_VALUE);
        }
    }

    public final void mTWLV(fcamw5.MY3jR mY3jR) {
        ItX6BnZf itX6BnZfZPJpxWz = ZKBAd.zPJpxWz(this);
        if (itX6BnZfZPJpxWz != null) {
            itX6BnZfZPJpxWz.eszJ2B0a(mY3jR);
            mY3jR.pIeOLUO0(ZKBAd.rjljd6i(this));
        }
    }

    public final void myMyVU() {
        this.njNibPNp.setStrokeWidth(this.hPPIn);
        this.vo5p9AUA.setStrokeWidth(this.hPPIn);
    }

    public final void n84TFkA9(Canvas canvas, int i10, int i11) {
        float[] fArrNyeBEo = nyeBEo();
        int i12 = this.tEbMphw;
        float f10 = i10;
        float f11 = i12 + (fArrNyeBEo[1] * f10);
        if (f11 < i12 + i10) {
            if (ceTXybVl()) {
                RectF rectF = this.j22Ow9vN;
                float f12 = f11 + this.gWHlGdCk;
                float f13 = i11;
                int i13 = this.hPPIn;
                rectF.set(f12, f13 - (i13 / 2.0f), this.tEbMphw + i10 + (i13 / 2.0f), f13 + (i13 / 2.0f));
                asrpyB(canvas, this.njNibPNp, this.j22Ow9vN, XbU7b.RIGHT);
            } else {
                this.njNibPNp.setStyle(Paint.Style.STROKE);
                this.njNibPNp.setStrokeCap(Paint.Cap.ROUND);
                float f14 = i11;
                canvas.drawLine(f11, f14, this.tEbMphw + i10, f14, this.njNibPNp);
            }
        }
        int i14 = this.tEbMphw;
        float f15 = (fArrNyeBEo[0] * f10) + i14;
        if (f15 > i14) {
            if (!ceTXybVl()) {
                this.njNibPNp.setStyle(Paint.Style.STROKE);
                this.njNibPNp.setStrokeCap(Paint.Cap.ROUND);
                float f16 = i11;
                canvas.drawLine(this.tEbMphw, f16, f15, f16, this.njNibPNp);
                return;
            }
            RectF rectF2 = this.j22Ow9vN;
            float f17 = this.tEbMphw;
            int i15 = this.hPPIn;
            float f18 = i11;
            rectF2.set(f17 - (i15 / 2.0f), f18 - (i15 / 2.0f), f15 - this.gWHlGdCk, f18 + (i15 / 2.0f));
            asrpyB(canvas, this.njNibPNp, this.j22Ow9vN, XbU7b.LEFT);
        }
    }

    public final void nZaGFW() {
        for (Float f10 : this.qIFPdAS) {
            if (f10.floatValue() < this.dUMDR3 || f10.floatValue() > this.utI2b6) {
                throw new IllegalStateException(String.format("Slider value(%s) must be greater or equal to valueFrom(%s), and lower or equal to valueTo(%s)", f10, Float.valueOf(this.dUMDR3), Float.valueOf(this.utI2b6)));
            }
            if (this.jG3Kcwxd > 0.0f && !rE2D9ww(f10.floatValue())) {
                throw new IllegalStateException(String.format("Value(%s) must be equal to valueFrom(%s) plus a multiple of stepSize(%s) when using stepSize(%s)", f10, Float.valueOf(this.dUMDR3), Float.valueOf(this.jG3Kcwxd), Float.valueOf(this.jG3Kcwxd)));
            }
        }
    }

    public final float[] nyeBEo() {
        float fFloatValue = ((Float) this.qIFPdAS.get(0)).floatValue();
        ArrayList arrayList = this.qIFPdAS;
        float fFloatValue2 = ((Float) arrayList.get(arrayList.size() - 1)).floatValue();
        if (this.qIFPdAS.size() == 1) {
            fFloatValue = this.dUMDR3;
        }
        float fOqgjooY = oqgjooY(fFloatValue);
        float fOqgjooY2 = oqgjooY(fFloatValue2);
        return sVizei() ? new float[]{fOqgjooY2, fOqgjooY} : new float[]{fOqgjooY, fOqgjooY2};
    }

    public final void oFBLnx7(Context context, AttributeSet attributeSet, int i10) {
        TypedArray typedArrayRjljd6i = IMpOqqn.rjljd6i(context, attributeSet, VVpVRy.Slider, i10, mMP995, new int[0]);
        this.zigsCJW = typedArrayRjljd6i.getResourceId(VVpVRy.Slider_labelStyle, Bv3FS.Widget_MaterialComponents_Tooltip);
        this.dUMDR3 = typedArrayRjljd6i.getFloat(VVpVRy.Slider_android_valueFrom, 0.0f);
        this.utI2b6 = typedArrayRjljd6i.getFloat(VVpVRy.Slider_android_valueTo, 1.0f);
        setValues(Float.valueOf(this.dUMDR3));
        this.jG3Kcwxd = typedArrayRjljd6i.getFloat(VVpVRy.Slider_android_stepSize, 0.0f);
        this.c7YX1WU9 = (int) Math.ceil(typedArrayRjljd6i.getDimension(VVpVRy.Slider_minTouchTargetSize, (float) Math.ceil(ZKBAd.dUI84(getContext(), 48))));
        int i11 = VVpVRy.Slider_trackColor;
        boolean zHasValue = typedArrayRjljd6i.hasValue(i11);
        int i12 = zHasValue ? i11 : VVpVRy.Slider_trackColorInactive;
        if (!zHasValue) {
            i11 = VVpVRy.Slider_trackColorActive;
        }
        ColorStateList colorStateListEszJ2B0a = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayRjljd6i, i12);
        if (colorStateListEszJ2B0a == null) {
            colorStateListEszJ2B0a = epklhjf.MY3jR.eszJ2B0a(context, g13xi.LNd998w.material_slider_inactive_track_color);
        }
        setTrackInactiveTintList(colorStateListEszJ2B0a);
        ColorStateList colorStateListEszJ2B0a2 = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayRjljd6i, i11);
        if (colorStateListEszJ2B0a2 == null) {
            colorStateListEszJ2B0a2 = epklhjf.MY3jR.eszJ2B0a(context, g13xi.LNd998w.material_slider_active_track_color);
        }
        setTrackActiveTintList(colorStateListEszJ2B0a2);
        this.n9X1Hwmn.oqgjooY(qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayRjljd6i, VVpVRy.Slider_thumbColor));
        int i13 = VVpVRy.Slider_thumbStrokeColor;
        if (typedArrayRjljd6i.hasValue(i13)) {
            setThumbStrokeColor(qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayRjljd6i, i13));
        }
        setThumbStrokeWidth(typedArrayRjljd6i.getDimension(VVpVRy.Slider_thumbStrokeWidth, 0.0f));
        ColorStateList colorStateListEszJ2B0a3 = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayRjljd6i, VVpVRy.Slider_haloColor);
        if (colorStateListEszJ2B0a3 == null) {
            colorStateListEszJ2B0a3 = epklhjf.MY3jR.eszJ2B0a(context, g13xi.LNd998w.material_slider_halo_color);
        }
        setHaloTintList(colorStateListEszJ2B0a3);
        this.x7Pg0Y = typedArrayRjljd6i.getBoolean(VVpVRy.Slider_tickVisible, true);
        int i14 = VVpVRy.Slider_tickColor;
        boolean zHasValue2 = typedArrayRjljd6i.hasValue(i14);
        int i15 = zHasValue2 ? i14 : VVpVRy.Slider_tickColorInactive;
        if (!zHasValue2) {
            i14 = VVpVRy.Slider_tickColorActive;
        }
        ColorStateList colorStateListEszJ2B0a4 = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayRjljd6i, i15);
        if (colorStateListEszJ2B0a4 == null) {
            colorStateListEszJ2B0a4 = epklhjf.MY3jR.eszJ2B0a(context, g13xi.LNd998w.material_slider_inactive_tick_marks_color);
        }
        setTickInactiveTintList(colorStateListEszJ2B0a4);
        ColorStateList colorStateListEszJ2B0a5 = qphrm.RFQ3AA8.eszJ2B0a(context, typedArrayRjljd6i, i14);
        if (colorStateListEszJ2B0a5 == null) {
            colorStateListEszJ2B0a5 = epklhjf.MY3jR.eszJ2B0a(context, g13xi.LNd998w.material_slider_active_tick_marks_color);
        }
        setTickActiveTintList(colorStateListEszJ2B0a5);
        setThumbTrackGapSize(typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Slider_thumbTrackGapSize, 0));
        setTrackStopIndicatorSize(typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Slider_trackStopIndicatorSize, 0));
        setTrackInsideCornerSize(typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Slider_trackInsideCornerSize, 0));
        int dimensionPixelSize = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Slider_thumbRadius, 0) * 2;
        int dimensionPixelSize2 = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Slider_thumbWidth, dimensionPixelSize);
        int dimensionPixelSize3 = typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Slider_thumbHeight, dimensionPixelSize);
        setThumbWidth(dimensionPixelSize2);
        setThumbHeight(dimensionPixelSize3);
        setHaloRadius(typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Slider_haloRadius, 0));
        setThumbElevation(typedArrayRjljd6i.getDimension(VVpVRy.Slider_thumbElevation, 0.0f));
        setTrackHeight(typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Slider_trackHeight, 0));
        setTickActiveRadius(typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Slider_tickRadiusActive, this.jjhZYMmG / 2));
        setTickInactiveRadius(typedArrayRjljd6i.getDimensionPixelSize(VVpVRy.Slider_tickRadiusInactive, this.jjhZYMmG / 2));
        setLabelBehavior(typedArrayRjljd6i.getInt(VVpVRy.Slider_labelBehavior, 0));
        if (!typedArrayRjljd6i.getBoolean(VVpVRy.Slider_android_enabled, true)) {
            setEnabled(false);
        }
        typedArrayRjljd6i.recycle();
    }

    public final float oG3PNj(float f10) {
        return (oqgjooY(f10) * this.xKNXp) + this.tEbMphw;
    }

    public final void oZ7qYn(Drawable drawable) {
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        if (intrinsicWidth == -1 && intrinsicHeight == -1) {
            drawable.setBounds(0, 0, this.vzUOf, this.tsE7SX);
        } else {
            float fMax = Math.max(this.vzUOf, this.tsE7SX) / Math.max(intrinsicWidth, intrinsicHeight);
            drawable.setBounds(0, 0, (int) (intrinsicWidth * fMax), (int) (intrinsicHeight * fMax));
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnScrollChangedListener(this.wF4dOnYr);
        Iterator it2 = this.ca3iT.iterator();
        while (it2.hasNext()) {
            rjljd6i((fcamw5.MY3jR) it2.next());
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        LNd998w lNd998w = this.i2VlO;
        if (lNd998w != null) {
            removeCallbacks(lNd998w);
        }
        this.cOkM2 = false;
        Iterator it2 = this.ca3iT.iterator();
        while (it2.hasNext()) {
            mTWLV((fcamw5.MY3jR) it2.next());
        }
        getViewTreeObserver().removeOnScrollChangedListener(this.wF4dOnYr);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.cYUiV) {
            cNOKsX();
            hOK23P5();
        }
        super.onDraw(canvas);
        int iUTIfLNK0 = uTIfLNK0();
        float fFloatValue = ((Float) this.qIFPdAS.get(0)).floatValue();
        ArrayList arrayList = this.qIFPdAS;
        float fFloatValue2 = ((Float) arrayList.get(arrayList.size() - 1)).floatValue();
        if (fFloatValue2 < this.utI2b6 || (this.qIFPdAS.size() > 1 && fFloatValue > this.dUMDR3)) {
            n84TFkA9(canvas, this.xKNXp, iUTIfLNK0);
        }
        if (fFloatValue2 > this.dUMDR3) {
            oyaOvpOs(canvas, this.xKNXp, iUTIfLNK0);
        }
        bzHsCEa(canvas);
        gOqrBax(canvas, iUTIfLNK0);
        if ((this.pl7gz || isFocused()) && isEnabled()) {
            yiLiUsMh(canvas, this.xKNXp, iUTIfLNK0);
        }
        ax4dV();
        sMxPLer(canvas, this.xKNXp, iUTIfLNK0);
    }

    @Override // android.view.View
    public void onFocusChanged(boolean z10, int i10, Rect rect) {
        super.onFocusChanged(z10, i10, rect);
        if (z10) {
            mK94T(i10);
            this.pz7TsV.f4bPf(this.rVVCuD);
        } else {
            this.rIHX3 = -1;
            this.pz7TsV.zDWsfFRp(this.rVVCuD);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        if (!isEnabled()) {
            return super.onKeyDown(i10, keyEvent);
        }
        if (this.qIFPdAS.size() == 1) {
            this.rIHX3 = 0;
        }
        if (this.rIHX3 == -1) {
            Boolean boolHtsFy = htsFy(i10, keyEvent);
            return boolHtsFy != null ? boolHtsFy.booleanValue() : super.onKeyDown(i10, keyEvent);
        }
        this.yTL1Gt |= keyEvent.isLongPress();
        Float fZPJpxWz = zPJpxWz(i10);
        if (fZPJpxWz != null) {
            if (ajI4U(((Float) this.qIFPdAS.get(this.rIHX3)).floatValue() + fZPJpxWz.floatValue())) {
                zgyCN88q();
                postInvalidate();
            }
            return true;
        }
        if (i10 != 23) {
            if (i10 == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return wZvYQ(1);
                }
                if (keyEvent.isShiftPressed()) {
                    return wZvYQ(-1);
                }
                return false;
            }
            if (i10 != 66) {
                return super.onKeyDown(i10, keyEvent);
            }
        }
        this.rIHX3 = -1;
        postInvalidate();
        return true;
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        this.yTL1Gt = false;
        return super.onKeyUp(i10, keyEvent);
    }

    @Override // android.view.View
    public void onMeasure(int i10, int i11) {
        super.onMeasure(i10, View.MeasureSpec.makeMeasureSpec(this.jac3rpKK + ((this.egwiL == 1 || qCP0O()) ? ((fcamw5.MY3jR) this.ca3iT.get(0)).getIntrinsicHeight() : 0), 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SliderState sliderState = (SliderState) parcelable;
        super.onRestoreInstanceState(sliderState.getSuperState());
        this.dUMDR3 = sliderState.njNibPNp;
        this.utI2b6 = sliderState.vo5p9AUA;
        cn2fu(sliderState.gmzPK);
        this.jG3Kcwxd = sliderState.zYD7SXW6;
        if (sliderState.xINpNt2d) {
            requestFocus();
        }
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SliderState sliderState = new SliderState(super.onSaveInstanceState());
        sliderState.njNibPNp = this.dUMDR3;
        sliderState.vo5p9AUA = this.utI2b6;
        sliderState.gmzPK = new ArrayList(this.qIFPdAS);
        sliderState.zYD7SXW6 = this.jG3Kcwxd;
        sliderState.xINpNt2d = hasFocus();
        return sliderState;
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        k1RnCK1W(i10);
        zgyCN88q();
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        MotionEvent motionEvent2;
        int i10;
        if (!isEnabled()) {
            return false;
        }
        float x10 = motionEvent.getX();
        float f10 = (x10 - this.tEbMphw) / this.xKNXp;
        this.iSYsk6K = f10;
        float fMax = Math.max(0.0f, f10);
        this.iSYsk6K = fMax;
        this.iSYsk6K = Math.min(1.0f, fMax);
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.qfNLGfG = x10;
            if (!fIz14cTt(motionEvent)) {
                getParent().requestDisallowInterceptTouchEvent(true);
                if (baBvqf()) {
                    requestFocus();
                    this.pl7gz = true;
                    rCZ0V();
                    zgyCN88q();
                    if (ceTXybVl()) {
                        int i11 = this.vzUOf;
                        this.mmRtg = i11;
                        this.iAc5tE = this.gWHlGdCk;
                        int iRound = Math.round(i11 * 0.5f);
                        int i12 = this.vzUOf - iRound;
                        setThumbWidth(iRound);
                        setThumbTrackGapSize(this.gWHlGdCk - (i12 / 2));
                    }
                    invalidate();
                    dhljW();
                }
            }
        } else if (actionMasked == 1) {
            this.pl7gz = false;
            motionEvent2 = this.iKLSkMU1;
            if (motionEvent2 != null && motionEvent2.getActionMasked() == 0 && Math.abs(this.iKLSkMU1.getX() - motionEvent.getX()) <= this.lw3QOa && Math.abs(this.iKLSkMU1.getY() - motionEvent.getY()) <= this.lw3QOa && baBvqf()) {
                dhljW();
            }
            if (this.rIHX3 != -1) {
                rCZ0V();
                zgyCN88q();
                if (ceTXybVl() && (i10 = this.mmRtg) != -1 && this.iAc5tE != -1) {
                    setThumbWidth(i10);
                    setThumbTrackGapSize(this.iAc5tE);
                }
                this.rIHX3 = -1;
                pXVfQS();
            }
            invalidate();
        } else if (actionMasked == 2) {
            if (!this.pl7gz) {
                if (fIz14cTt(motionEvent) && Math.abs(x10 - this.qfNLGfG) < this.lw3QOa) {
                    return false;
                }
                getParent().requestDisallowInterceptTouchEvent(true);
                dhljW();
            }
            if (baBvqf()) {
                this.pl7gz = true;
                rCZ0V();
                zgyCN88q();
                invalidate();
            }
        } else if (actionMasked == 3) {
            this.pl7gz = false;
            motionEvent2 = this.iKLSkMU1;
            if (motionEvent2 != null) {
                dhljW();
            }
            if (this.rIHX3 != -1) {
                rCZ0V();
                zgyCN88q();
                if (ceTXybVl()) {
                    setThumbWidth(i10);
                    setThumbTrackGapSize(this.iAc5tE);
                }
                this.rIHX3 = -1;
                pXVfQS();
            }
            invalidate();
        }
        setPressed(this.pl7gz);
        this.iKLSkMU1 = MotionEvent.obtain(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i10) {
        ItX6BnZf itX6BnZfZPJpxWz;
        super.onVisibilityChanged(view, i10);
        if (i10 == 0 || (itX6BnZfZPJpxWz = ZKBAd.zPJpxWz(this)) == null) {
            return;
        }
        Iterator it2 = this.ca3iT.iterator();
        while (it2.hasNext()) {
            itX6BnZfZPJpxWz.eszJ2B0a((fcamw5.MY3jR) it2.next());
        }
    }

    public final float oqgjooY(float f10) {
        float f11 = this.dUMDR3;
        float f12 = (f10 - f11) / (this.utI2b6 - f11);
        return sVizei() ? 1.0f - f12 : f12;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b5 A[SYNTHETIC] */
    public final void oyaOvpOs(Canvas canvas, int i10, int i11) {
        int i12;
        float[] fArrNyeBEo = nyeBEo();
        int i13 = this.tEbMphw;
        float f10 = i10;
        float f11 = i13 + (fArrNyeBEo[1] * f10);
        float fOG3PNj = i13 + (fArrNyeBEo[0] * f10);
        if (!ceTXybVl()) {
            this.vo5p9AUA.setStyle(Paint.Style.STROKE);
            this.vo5p9AUA.setStrokeCap(Paint.Cap.ROUND);
            float f12 = i11;
            canvas.drawLine(fOG3PNj, f12, f11, f12, this.vo5p9AUA);
            return;
        }
        XbU7b xbU7b = XbU7b.NONE;
        if (this.qIFPdAS.size() == 1) {
            xbU7b = sVizei() ? XbU7b.RIGHT : XbU7b.LEFT;
        }
        for (int i14 = 0; i14 < this.qIFPdAS.size(); i14++) {
            if (this.qIFPdAS.size() > 1) {
                if (i14 > 0) {
                    fOG3PNj = oG3PNj(((Float) this.qIFPdAS.get(i14 - 1)).floatValue());
                }
                float fOG3PNj2 = oG3PNj(((Float) this.qIFPdAS.get(i14)).floatValue());
                if (sVizei()) {
                    f11 = fOG3PNj;
                    fOG3PNj = fOG3PNj2;
                } else {
                    f11 = fOG3PNj2;
                }
            }
            int i15 = RFQ3AA8.eszJ2B0a[xbU7b.ordinal()];
            if (i15 != 1) {
                if (i15 == 2) {
                    fOG3PNj -= this.hPPIn / 2.0f;
                    i12 = this.gWHlGdCk;
                } else if (i15 == 3) {
                    fOG3PNj += this.gWHlGdCk;
                    f11 += this.hPPIn / 2.0f;
                }
                if (fOG3PNj >= f11) {
                    RectF rectF = this.j22Ow9vN;
                    float f13 = i11;
                    int i16 = this.hPPIn;
                    rectF.set(fOG3PNj, f13 - (i16 / 2.0f), f11, f13 + (i16 / 2.0f));
                    asrpyB(canvas, this.vo5p9AUA, this.j22Ow9vN, xbU7b);
                }
            } else {
                i12 = this.gWHlGdCk;
                fOG3PNj += i12;
            }
            f11 -= i12;
            if (fOG3PNj >= f11) {
                RectF rectF2 = this.j22Ow9vN;
                float f14 = i11;
                int i17 = this.hPPIn;
                rectF2.set(fOG3PNj, f14 - (i17 / 2.0f), f11, f14 + (i17 / 2.0f));
                asrpyB(canvas, this.vo5p9AUA, this.j22Ow9vN, xbU7b);
            }
        }
    }

    public void pGHyP(int i10, Rect rect) {
        int iOqgjooY = this.tEbMphw + ((int) (oqgjooY(getValues().get(i10).floatValue()) * this.xKNXp));
        int iUTIfLNK0 = uTIfLNK0();
        int iMax = Math.max(this.vzUOf / 2, this.c7YX1WU9 / 2);
        int iMax2 = Math.max(this.tsE7SX / 2, this.c7YX1WU9 / 2);
        rect.set(iOqgjooY - iMax, iUTIfLNK0 - iMax2, iOqgjooY + iMax, iUTIfLNK0 + iMax2);
    }

    public final void pIeOLUO0() {
        boolean zKOOHmYh = kOOHmYh();
        boolean zJNLC3lHE = jNLC3lHE();
        if (zKOOHmYh) {
            requestLayout();
        } else if (zJNLC3lHE) {
            postInvalidate();
        }
    }

    public final void pXVfQS() {
        Iterator it2 = this.xnFvJEz.iterator();
        if (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            throw null;
        }
    }

    public final void pv6OM() {
        if (this.utI2b6 <= this.dUMDR3) {
            throw new IllegalStateException(String.format("valueTo(%s) must be greater than valueFrom(%s)", Float.valueOf(this.utI2b6), Float.valueOf(this.dUMDR3)));
        }
    }

    public final float q1ORKN(int i10) {
        float fQLLw0g = qLLw0g();
        float f10 = (this.utI2b6 - this.dUMDR3) / fQLLw0g;
        float f11 = i10;
        return f10 <= f11 ? fQLLw0g : Math.round(f10 / f11) * fQLLw0g;
    }

    public final boolean qCP0O() {
        return this.egwiL == 3;
    }

    public final float qLLw0g() {
        float f10 = this.jG3Kcwxd;
        if (f10 == 0.0f) {
            return 1.0f;
        }
        return f10;
    }

    public final boolean rCZ0V() {
        return ajI4U(z3luKc());
    }

    public final boolean rE2D9ww(float f10) {
        return aNB31q(new BigDecimal(Float.toString(f10)).subtract(new BigDecimal(Float.toString(this.dUMDR3)), MathContext.DECIMAL64).doubleValue());
    }

    public final float rJCQt16(float f10) {
        if (f10 == 0.0f) {
            return 0.0f;
        }
        float f11 = (f10 - this.tEbMphw) / this.xKNXp;
        float f12 = this.dUMDR3;
        return (f11 * (f12 - this.utI2b6)) + f12;
    }

    public final void rjljd6i(fcamw5.MY3jR mY3jR) {
        mY3jR.sgCXktTD(ZKBAd.rjljd6i(this));
    }

    public final void rrOpSI(Resources resources) {
        this.unpHX = resources.getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_slider_widget_height);
        int dimensionPixelOffset = resources.getDimensionPixelOffset(g13xi.N1vNRFSd.mtrl_slider_track_side_padding);
        this.qLTwSRg = dimensionPixelOffset;
        this.tEbMphw = dimensionPixelOffset;
        this.kEFka3 = resources.getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_slider_thumb_radius);
        this.nhkrxQ = resources.getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_slider_track_height);
        int i10 = g13xi.N1vNRFSd.mtrl_slider_tick_radius;
        this.gzG2nSGx = resources.getDimensionPixelSize(i10);
        this.aunfN = resources.getDimensionPixelSize(i10);
        this.lxTJQA = resources.getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_slider_tick_min_spacing);
        this.kTQyJgB = resources.getDimensionPixelSize(g13xi.N1vNRFSd.mtrl_slider_label_padding);
    }

    public final void rtsRj() {
        Iterator it2 = this.bBHqyf.iterator();
        while (it2.hasNext()) {
            android.support.v4.media.MY3jR.eszJ2B0a(it2.next());
            Iterator it3 = this.qIFPdAS.iterator();
            if (it3.hasNext()) {
                ((Float) it3.next()).floatValue();
                throw null;
            }
        }
    }

    public final void sMxPLer(Canvas canvas, int i10, int i11) {
        Canvas canvas2;
        int i12;
        int i13;
        int i14 = 0;
        while (i14 < this.qIFPdAS.size()) {
            float fFloatValue = ((Float) this.qIFPdAS.get(i14)).floatValue();
            Drawable drawable = this.fUgw8K;
            if (drawable != null) {
                canvas2 = canvas;
                i12 = i10;
                i13 = i11;
                bsO5Vo(canvas2, i12, i13, fFloatValue, drawable);
            } else {
                canvas2 = canvas;
                i12 = i10;
                i13 = i11;
                if (i14 < this.vuQglJb.size()) {
                    bsO5Vo(canvas2, i12, i13, fFloatValue, (Drawable) this.vuQglJb.get(i14));
                } else {
                    if (!isEnabled()) {
                        canvas2.drawCircle(this.tEbMphw + (oqgjooY(fFloatValue) * i12), i13, getThumbRadius(), this.gmzPK);
                    }
                    bsO5Vo(canvas2, i12, i13, fFloatValue, this.n9X1Hwmn);
                }
            }
            i14++;
            canvas = canvas2;
            i10 = i12;
            i11 = i13;
        }
    }

    public final boolean sVizei() {
        return B7egvu.mK94T(this) == 1;
    }

    public void setActiveThumbIndex(int i10) {
        this.rIHX3 = i10;
    }

    public void setCustomThumbDrawable(int i10) {
        setCustomThumbDrawable(getResources().getDrawable(i10));
    }

    public void setCustomThumbDrawablesForValues(int... iArr) {
        Drawable[] drawableArr = new Drawable[iArr.length];
        for (int i10 = 0; i10 < iArr.length; i10++) {
            drawableArr[i10] = getResources().getDrawable(iArr[i10]);
        }
        setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // android.view.View
    public void setEnabled(boolean z10) {
        super.setEnabled(z10);
        setLayerType(z10 ? 0 : 2, null);
    }

    public void setFocusedThumbIndex(int i10) {
        if (i10 < 0 || i10 >= this.qIFPdAS.size()) {
            throw new IllegalArgumentException("index out of range");
        }
        this.rVVCuD = i10;
        this.pz7TsV.f4bPf(i10);
        postInvalidate();
    }

    public void setHaloRadius(int i10) {
        if (i10 == this.rNBr2J6) {
            return;
        }
        this.rNBr2J6 = i10;
        Drawable background = getBackground();
        if (e13FQ6() || !(background instanceof RippleDrawable)) {
            postInvalidate();
        } else {
            ojf0p.LNd998w.uTIfLNK0((RippleDrawable) background, this.rNBr2J6);
        }
    }

    public void setHaloRadiusResource(int i10) {
        setHaloRadius(getResources().getDimensionPixelSize(i10));
    }

    public void setHaloTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.v89owQ)) {
            return;
        }
        this.v89owQ = colorStateList;
        Drawable background = getBackground();
        if (!e13FQ6() && (background instanceof RippleDrawable)) {
            ((RippleDrawable) background).setColor(colorStateList);
            return;
        }
        this.zYD7SXW6.setColor(gA0EO(colorStateList));
        this.zYD7SXW6.setAlpha(63);
        invalidate();
    }

    public void setLabelBehavior(int i10) {
        if (this.egwiL != i10) {
            this.egwiL = i10;
            requestLayout();
        }
    }

    public void setSeparationUnit(int i10) {
        this.p6iT88D = i10;
        this.cYUiV = true;
        postInvalidate();
    }

    public void setStepSize(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException(String.format("The stepSize(%s) must be 0, or a factor of the valueFrom(%s)-valueTo(%s) range", Float.valueOf(f10), Float.valueOf(this.dUMDR3), Float.valueOf(this.utI2b6)));
        }
        if (this.jG3Kcwxd != f10) {
            this.jG3Kcwxd = f10;
            this.cYUiV = true;
            postInvalidate();
        }
    }

    public void setThumbElevation(float f10) {
        this.n9X1Hwmn.akPTh9t(f10);
    }

    public void setThumbElevationResource(int i10) {
        setThumbElevation(getResources().getDimension(i10));
    }

    public void setThumbHeight(int i10) {
        if (i10 == this.tsE7SX) {
            return;
        }
        this.tsE7SX = i10;
        this.n9X1Hwmn.setBounds(0, 0, this.vzUOf, i10);
        Drawable drawable = this.fUgw8K;
        if (drawable != null) {
            oZ7qYn(drawable);
        }
        Iterator it2 = this.vuQglJb.iterator();
        while (it2.hasNext()) {
            oZ7qYn((Drawable) it2.next());
        }
        pIeOLUO0();
    }

    public void setThumbHeightResource(int i10) {
        setThumbHeight(getResources().getDimensionPixelSize(i10));
    }

    public void setThumbRadius(int i10) {
        int i11 = i10 * 2;
        setThumbWidth(i11);
        setThumbHeight(i11);
    }

    public void setThumbRadiusResource(int i10) {
        setThumbRadius(getResources().getDimensionPixelSize(i10));
    }

    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.n9X1Hwmn.qCP0O(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i10) {
        if (i10 != 0) {
            setThumbStrokeColor(epklhjf.MY3jR.eszJ2B0a(getContext(), i10));
        }
    }

    public void setThumbStrokeWidth(float f10) {
        this.n9X1Hwmn.e13FQ6(f10);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i10) {
        if (i10 != 0) {
            setThumbStrokeWidth(getResources().getDimension(i10));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.n9X1Hwmn.c1pvtY())) {
            return;
        }
        this.n9X1Hwmn.oqgjooY(colorStateList);
        invalidate();
    }

    public void setThumbTrackGapSize(int i10) {
        if (this.gWHlGdCk == i10) {
            return;
        }
        this.gWHlGdCk = i10;
        invalidate();
    }

    public void setThumbWidth(int i10) {
        if (i10 == this.vzUOf) {
            return;
        }
        this.vzUOf = i10;
        this.n9X1Hwmn.setShapeAppearanceModel(SFMiYa.eszJ2B0a().rJCQt16(0, this.vzUOf / 2.0f).uTIfLNK0());
        this.n9X1Hwmn.setBounds(0, 0, this.vzUOf, this.tsE7SX);
        Drawable drawable = this.fUgw8K;
        if (drawable != null) {
            oZ7qYn(drawable);
        }
        Iterator it2 = this.vuQglJb.iterator();
        while (it2.hasNext()) {
            oZ7qYn((Drawable) it2.next());
        }
        pIeOLUO0();
    }

    public void setThumbWidthResource(int i10) {
        setThumbWidth(getResources().getDimensionPixelSize(i10));
    }

    public void setTickActiveRadius(int i10) {
        if (this.lMYBjm1Z != i10) {
            this.lMYBjm1Z = i10;
            this.fdmP9GD.setStrokeWidth(i10 * 2);
            pIeOLUO0();
        }
    }

    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.pJRO5)) {
            return;
        }
        this.pJRO5 = colorStateList;
        this.fdmP9GD.setColor(gA0EO(colorStateList));
        invalidate();
    }

    public void setTickInactiveRadius(int i10) {
        if (this.fhDfH != i10) {
            this.fhDfH = i10;
            this.xINpNt2d.setStrokeWidth(i10 * 2);
            pIeOLUO0();
        }
    }

    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.t6vEnjR)) {
            return;
        }
        this.t6vEnjR = colorStateList;
        this.xINpNt2d.setColor(gA0EO(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z10) {
        if (this.x7Pg0Y != z10) {
            this.x7Pg0Y = z10;
            postInvalidate();
        }
    }

    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.gCEutX)) {
            return;
        }
        this.gCEutX = colorStateList;
        this.vo5p9AUA.setColor(gA0EO(colorStateList));
        this.vskcqLTQ.setColor(gA0EO(this.gCEutX));
        invalidate();
    }

    public void setTrackHeight(int i10) {
        if (this.hPPIn != i10) {
            this.hPPIn = i10;
            myMyVU();
            pIeOLUO0();
        }
    }

    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.fuOP47Cb)) {
            return;
        }
        this.fuOP47Cb = colorStateList;
        this.njNibPNp.setColor(gA0EO(colorStateList));
        invalidate();
    }

    public void setTrackInsideCornerSize(int i10) {
        if (this.xDFeab8G == i10) {
            return;
        }
        this.xDFeab8G = i10;
        invalidate();
    }

    public void setTrackStopIndicatorSize(int i10) {
        if (this.jjhZYMmG == i10) {
            return;
        }
        this.jjhZYMmG = i10;
        this.vskcqLTQ.setStrokeWidth(i10);
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f10) {
        this.dUMDR3 = f10;
        this.cYUiV = true;
        postInvalidate();
    }

    public void setValueTo(float f10) {
        this.utI2b6 = f10;
        this.cYUiV = true;
        postInvalidate();
    }

    public void setValues(Float... fArr) {
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, fArr);
        cn2fu(arrayList);
    }

    public final void sgCXktTD() {
        if (this.dUMDR3 >= this.utI2b6) {
            throw new IllegalStateException(String.format("valueFrom(%s) must be smaller than valueTo(%s)", Float.valueOf(this.dUMDR3), Float.valueOf(this.utI2b6)));
        }
    }

    public final boolean sgXstV() {
        for (ViewParent parent = getParent(); parent instanceof ViewGroup; parent = parent.getParent()) {
            ViewGroup viewGroup = (ViewGroup) parent;
            if ((viewGroup.canScrollVertically(1) || viewGroup.canScrollVertically(-1)) && viewGroup.shouldDelayChildPressedState()) {
                return true;
            }
        }
        return false;
    }

    public final void supclA(fcamw5.MY3jR mY3jR, float f10) {
        mY3jR.nZaGFW(eTQUrp(f10));
        zlPyDfl(mY3jR, f10);
        ZKBAd.zPJpxWz(this).aXYSYCVY(mY3jR);
    }

    public final void u4hrVG5i() {
        float minSeparation = getMinSeparation();
        if (minSeparation < 0.0f) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal to 0", Float.valueOf(minSeparation)));
        }
        float f10 = this.jG3Kcwxd;
        if (f10 <= 0.0f || minSeparation <= 0.0f) {
            return;
        }
        if (this.p6iT88D != 1) {
            throw new IllegalStateException(String.format("minSeparation(%s) cannot be set as a dimension when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.jG3Kcwxd)));
        }
        if (minSeparation < f10 || !aNB31q(minSeparation)) {
            throw new IllegalStateException(String.format("minSeparation(%s) must be greater or equal and a multiple of stepSize(%s) when using stepSize(%s)", Float.valueOf(minSeparation), Float.valueOf(this.jG3Kcwxd), Float.valueOf(this.jG3Kcwxd)));
        }
    }

    public final int uTIfLNK0() {
        return (this.jac3rpKK / 2) + ((this.egwiL == 1 || qCP0O()) ? ((fcamw5.MY3jR) this.ca3iT.get(0)).getIntrinsicHeight() : 0);
    }

    public final ValueAnimator uYRSwDm(boolean z10) {
        int iOsx7Pl0E;
        TimeInterpolator timeInterpolatorDUI84;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(wtGiK9b(z10 ? this.ytgMq : this.sRtu3PUY, z10 ? 0.0f : 1.0f), z10 ? 1.0f : 0.0f);
        if (z10) {
            iOsx7Pl0E = JQAVH.osx7Pl0E(getContext(), v5dmPkk, 83);
            timeInterpolatorDUI84 = JQAVH.dUI84(getContext(), b1ifR025, dkax3h0.MY3jR.ivfTYNl);
        } else {
            iOsx7Pl0E = JQAVH.osx7Pl0E(getContext(), qOG2riO, 117);
            timeInterpolatorDUI84 = JQAVH.dUI84(getContext(), jLPNJQ, dkax3h0.MY3jR.eLbhX59K);
        }
        valueAnimatorOfFloat.setDuration(iOsx7Pl0E);
        valueAnimatorOfFloat.setInterpolator(timeInterpolatorDUI84);
        valueAnimatorOfFloat.addUpdateListener(new MY3jR());
        return valueAnimatorOfFloat;
    }

    public final boolean wZvYQ(int i10) {
        int i11 = this.rVVCuD;
        int iZDWsfFRp = (int) znp7wap.MY3jR.zDWsfFRp(((long) i11) + ((long) i10), 0L, this.qIFPdAS.size() - 1);
        this.rVVCuD = iZDWsfFRp;
        if (iZDWsfFRp == i11) {
            return false;
        }
        if (this.rIHX3 != -1) {
            this.rIHX3 = iZDWsfFRp;
        }
        zgyCN88q();
        postInvalidate();
        return true;
    }

    public final double yRhi0ouT(float f10) {
        float f11 = this.jG3Kcwxd;
        if (f11 <= 0.0f) {
            return f10;
        }
        int i10 = (int) ((this.utI2b6 - this.dUMDR3) / f11);
        return ((double) Math.round(f10 * i10)) / ((double) i10);
    }

    public final void yiLiUsMh(Canvas canvas, int i10, int i11) {
        Canvas canvas2;
        if (e13FQ6()) {
            int iOqgjooY = (int) (this.tEbMphw + (oqgjooY(((Float) this.qIFPdAS.get(this.rVVCuD)).floatValue()) * i10));
            if (Build.VERSION.SDK_INT < 28) {
                int i12 = this.rNBr2J6;
                canvas2 = canvas;
                canvas2.clipRect(iOqgjooY - i12, i11 - i12, iOqgjooY + i12, i12 + i11, Region.Op.UNION);
            } else {
                canvas2 = canvas;
            }
            canvas2.drawCircle(iOqgjooY, i11, this.rNBr2J6, this.zYD7SXW6);
        }
    }

    public final void yxejkub() {
        if (this.ca3iT.size() > this.qIFPdAS.size()) {
            List<fcamw5.MY3jR> listSubList = this.ca3iT.subList(this.qIFPdAS.size(), this.ca3iT.size());
            for (fcamw5.MY3jR mY3jR : listSubList) {
                if (B7egvu.hOK23P5(this)) {
                    mTWLV(mY3jR);
                }
            }
            listSubList.clear();
        }
        while (true) {
            if (this.ca3iT.size() >= this.qIFPdAS.size()) {
                break;
            }
            fcamw5.MY3jR mY3jRAsrpyB = fcamw5.MY3jR.asrpyB(getContext(), null, 0, this.zigsCJW);
            this.ca3iT.add(mY3jRAsrpyB);
            if (B7egvu.hOK23P5(this)) {
                rjljd6i(mY3jRAsrpyB);
            }
        }
        int i10 = this.ca3iT.size() != 1 ? 1 : 0;
        Iterator it2 = this.ca3iT.iterator();
        while (it2.hasNext()) {
            ((fcamw5.MY3jR) it2.next()).e13FQ6(i10);
        }
    }

    public final float z3luKc() {
        double dYRhi0ouT = yRhi0ouT(this.iSYsk6K);
        if (sVizei()) {
            dYRhi0ouT = 1.0d - dYRhi0ouT;
        }
        float f10 = this.utI2b6;
        float f11 = this.dUMDR3;
        return (float) ((dYRhi0ouT * ((double) (f10 - f11))) + ((double) f11));
    }

    public final Float zPJpxWz(int i10) {
        float fQ1ORKN = this.yTL1Gt ? q1ORKN(20) : qLLw0g();
        if (i10 == 21) {
            if (!sVizei()) {
                fQ1ORKN = -fQ1ORKN;
            }
            return Float.valueOf(fQ1ORKN);
        }
        if (i10 == 22) {
            if (sVizei()) {
                fQ1ORKN = -fQ1ORKN;
            }
            return Float.valueOf(fQ1ORKN);
        }
        if (i10 == 69) {
            return Float.valueOf(-fQ1ORKN);
        }
        if (i10 == 70 || i10 == 81) {
            return Float.valueOf(fQ1ORKN);
        }
        return null;
    }

    public final void zgyCN88q() {
        if (e13FQ6() || getMeasuredWidth() <= 0) {
            return;
        }
        Drawable background = getBackground();
        if (background instanceof RippleDrawable) {
            int iOqgjooY = (int) ((oqgjooY(((Float) this.qIFPdAS.get(this.rVVCuD)).floatValue()) * this.xKNXp) + this.tEbMphw);
            int iUTIfLNK0 = uTIfLNK0();
            int i10 = this.rNBr2J6;
            kvnq9ju.MY3jR.q1ORKN(background, iOqgjooY - i10, iUTIfLNK0 - i10, iOqgjooY + i10, iUTIfLNK0 + i10);
        }
    }

    public final void zlPyDfl(fcamw5.MY3jR mY3jR, float f10) {
        int iOqgjooY = (this.tEbMphw + ((int) (oqgjooY(f10) * this.xKNXp))) - (mY3jR.getIntrinsicWidth() / 2);
        int iUTIfLNK0 = uTIfLNK0() - (this.kTQyJgB + (this.tsE7SX / 2));
        mY3jR.setBounds(iOqgjooY, iUTIfLNK0 - mY3jR.getIntrinsicHeight(), mY3jR.getIntrinsicWidth() + iOqgjooY, iUTIfLNK0);
        Rect rect = new Rect(mY3jR.getBounds());
        com.google.android.material.internal.LNd998w.eLbhX59K(ZKBAd.rjljd6i(this), this, rect);
        mY3jR.setBounds(rect);
    }

    /* JADX INFO: compiled from: Obfuscated */
    public class LNd998w implements Runnable {
        public int njNibPNp;

        public LNd998w() {
            this.njNibPNp = -1;
        }

        public void eszJ2B0a(int i10) {
            this.njNibPNp = i10;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseSlider.this.pz7TsV.myMyVU(this.njNibPNp, 4);
        }

        public /* synthetic */ LNd998w(BaseSlider baseSlider, MY3jR mY3jR) {
            this();
        }
    }

    public BaseSlider(Context context, AttributeSet attributeSet, int i10) {
        super(v8wlk89.MY3jR.eLbhX59K(context, attributeSet, i10, mMP995), attributeSet, i10);
        this.ca3iT = new ArrayList();
        this.bBHqyf = new ArrayList();
        this.xnFvJEz = new ArrayList();
        this.cOkM2 = false;
        this.mmRtg = -1;
        this.iAc5tE = -1;
        this.pl7gz = false;
        this.qIFPdAS = new ArrayList();
        this.rIHX3 = -1;
        this.rVVCuD = -1;
        this.jG3Kcwxd = 0.0f;
        this.x7Pg0Y = true;
        this.yTL1Gt = false;
        this.rpQQ1bZ = new Path();
        this.j22Ow9vN = new RectF();
        this.e6J7pX = new RectF();
        HicDZW hicDZW = new HicDZW();
        this.n9X1Hwmn = hicDZW;
        this.vuQglJb = Collections.EMPTY_LIST;
        this.p6iT88D = 0;
        this.wF4dOnYr = new ViewTreeObserver.OnScrollChangedListener() { // from class: com.google.android.material.slider.MY3jR
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                this.njNibPNp.ax4dV();
            }
        };
        Context context2 = getContext();
        this.njNibPNp = new Paint();
        this.vo5p9AUA = new Paint();
        Paint paint = new Paint(1);
        this.gmzPK = paint;
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
        Paint paint2 = new Paint(1);
        this.zYD7SXW6 = paint2;
        paint2.setStyle(style);
        Paint paint3 = new Paint();
        this.xINpNt2d = paint3;
        Paint.Style style2 = Paint.Style.STROKE;
        paint3.setStyle(style2);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint3.setStrokeCap(cap);
        Paint paint4 = new Paint();
        this.fdmP9GD = paint4;
        paint4.setStyle(style2);
        paint4.setStrokeCap(cap);
        Paint paint5 = new Paint();
        this.vskcqLTQ = paint5;
        paint5.setStyle(style);
        paint5.setStrokeCap(cap);
        rrOpSI(context2.getResources());
        oFBLnx7(context2, attributeSet, i10);
        setFocusable(true);
        setClickable(true);
        hicDZW.gbFHS2(2);
        this.lw3QOa = ViewConfiguration.get(context2).getScaledTouchSlop();
        N1vNRFSd n1vNRFSd = new N1vNRFSd(this);
        this.pz7TsV = n1vNRFSd;
        B7egvu.iQPti(this, n1vNRFSd);
        this.dNE3s = (AccessibilityManager) getContext().getSystemService("accessibility");
    }

    public void setCustomThumbDrawable(Drawable drawable) {
        this.fUgw8K = f4bPf(drawable);
        this.vuQglJb.clear();
        postInvalidate();
    }

    public void setValues(List<Float> list) {
        cn2fu(new ArrayList(list));
    }

    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        this.fUgw8K = null;
        this.vuQglJb = new ArrayList();
        for (Drawable drawable : drawableArr) {
            this.vuQglJb.add(f4bPf(drawable));
        }
        postInvalidate();
    }

    public void setLabelFormatter(com.google.android.material.slider.AAnYcst aAnYcst) {
    }
}
