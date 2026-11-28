package net.one97.paytm.widget;

import android.animation.Animator;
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
import net.one97.paytm.scannpay.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
public class ScanNPayCircularProgressBar extends View {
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
    public final Runnable njNibPNp;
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

    /* JADX INFO: compiled from: Obfuscated */
    public final class AAnYcst implements ValueAnimator.AnimatorUpdateListener {
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ScanNPayCircularProgressBar.this.setProgressInternal(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }

        public AAnYcst() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class LNd998w implements Animator.AnimatorListener {
        public boolean eszJ2B0a;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.eszJ2B0a = true;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (this.eszJ2B0a) {
                return;
            }
            ScanNPayCircularProgressBar scanNPayCircularProgressBar = ScanNPayCircularProgressBar.this;
            scanNPayCircularProgressBar.post(scanNPayCircularProgressBar.njNibPNp);
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            this.eszJ2B0a = false;
        }

        public LNd998w() {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class MY3jR {
        public static final /* synthetic */ int[] eszJ2B0a;

        static {
            int[] iArr = new int[Paint.Cap.values().length];
            eszJ2B0a = iArr;
            try {
                iArr[Paint.Cap.SQUARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                eszJ2B0a[Paint.Cap.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                eszJ2B0a[Paint.Cap.BUTT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class N1vNRFSd implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            ScanNPayCircularProgressBar scanNPayCircularProgressBar = ScanNPayCircularProgressBar.this;
            scanNPayCircularProgressBar.kEFka3 = !scanNPayCircularProgressBar.kEFka3;
            if (ScanNPayCircularProgressBar.this.kEFka3) {
                ScanNPayCircularProgressBar scanNPayCircularProgressBar2 = ScanNPayCircularProgressBar.this;
                scanNPayCircularProgressBar2.xnFvJEz = (scanNPayCircularProgressBar2.xnFvJEz + (ScanNPayCircularProgressBar.this.cOkM2 * 2.0f)) % 360.0f;
            }
            if (ScanNPayCircularProgressBar.this.xINpNt2d.isRunning()) {
                ScanNPayCircularProgressBar.this.xINpNt2d.cancel();
            }
            if (ScanNPayCircularProgressBar.this.nhkrxQ) {
                ScanNPayCircularProgressBar.this.xINpNt2d.start();
            }
        }

        public N1vNRFSd() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class RFQ3AA8 implements ValueAnimator.AnimatorUpdateListener {
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ScanNPayCircularProgressBar.this.ca3iT = ((Float) valueAnimator.getAnimatedValue()).floatValue();
            ScanNPayCircularProgressBar.this.invalidate();
        }

        public RFQ3AA8() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public final class XbU7b implements ValueAnimator.AnimatorUpdateListener {
        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            ScanNPayCircularProgressBar.this.bBHqyf = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        }

        public XbU7b() {
        }
    }

    public ScanNPayCircularProgressBar(Context context) throws Throwable {
        super(context);
        this.njNibPNp = new N1vNRFSd();
        this.vo5p9AUA = new RectF();
        this.gmzPK = new ValueAnimator();
        this.zYD7SXW6 = new ValueAnimator();
        this.xINpNt2d = new ValueAnimator();
        this.fdmP9GD = new Paint(1);
        this.vskcqLTQ = new Paint(1);
        rJCQt16(context, null, 0, 0);
    }

    public static Paint.Cap mTWLV(int i10) {
        if (i10 != 1) {
            return i10 != 2 ? Paint.Cap.BUTT : Paint.Cap.SQUARE;
        }
        return Paint.Cap.ROUND;
    }

    public static void q1ORKN(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException("Animation duration can't be negative");
        }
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

    public static void uTIfLNK0(float f10) {
        if (f10 < 0.0f || f10 > 180.0f) {
            throw new IllegalArgumentException("Indeterminate minimum angle value should be between 0 and 180 degrees (inclusive)");
        }
    }

    public static void uYRSwDm(float f10) {
        if (f10 < -360.0f || f10 > 360.0f) {
            throw new IllegalArgumentException("Start angle value should be between -360 and 360 degrees (inclusive)");
        }
    }

    public static void yxejkub(float f10) {
        if (f10 < 0.0f) {
            throw new IllegalArgumentException("Width can't be negative");
        }
    }

    public final void bsO5Vo() {
        if (this.zYD7SXW6.isRunning()) {
            this.zYD7SXW6.cancel();
        }
        if (this.xINpNt2d.isRunning()) {
            this.xINpNt2d.cancel();
        }
    }

    public float getMaximum() {
        return this.dNE3s;
    }

    public float getProgress() {
        return this.i2VlO;
    }

    public final void jAM6dcNA() {
        int width = getWidth();
        int height = getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }
        rtsRj(width, height);
    }

    public final void n84TFkA9() {
        if (!this.zYD7SXW6.isRunning()) {
            this.zYD7SXW6.start();
        }
        if (this.xINpNt2d.isRunning()) {
            return;
        }
        this.xINpNt2d.start();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.nhkrxQ = true;
        if (this.ytgMq) {
            n84TFkA9();
        }
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.nhkrxQ = false;
        bsO5Vo();
        sMxPLer();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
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
    public void onMeasure(int i10, int i11) {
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
        rtsRj(size, size2);
    }

    @Override // android.view.View
    public void onSizeChanged(int i10, int i11, int i12, int i13) {
        rtsRj(i10, i11);
    }

    @Override // android.view.View
    public void onVisibilityAggregated(boolean z10) {
        super.onVisibilityAggregated(z10);
        this.nhkrxQ = z10;
        if (this.ytgMq) {
            if (z10) {
                n84TFkA9();
            } else {
                bsO5Vo();
            }
        }
    }

    public final void oyaOvpOs() {
        Paint.Cap strokeCap = this.fdmP9GD.getStrokeCap();
        if (strokeCap == null) {
            this.sRtu3PUY = 0.0f;
            return;
        }
        int i10 = MY3jR.eszJ2B0a[strokeCap.ordinal()];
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [android.content.res.TypedArray] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v8, types: [android.content.res.TypedArray] */
    public final void rJCQt16(Context context, AttributeSet attributeSet, int i10, int i11) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        Paint paint = this.fdmP9GD;
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        this.vskcqLTQ.setStyle(style);
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.pz7TsV = Math.round(displayMetrics.density * 48.0f);
        ?? r10 = 1065353216;
        ?? r12 = 0;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        try {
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
                this.fdmP9GD.setStrokeCap(mTWLV(0));
                this.vskcqLTQ.setColor(p497q7.SFMiYa.QR_KEY_BLACK);
                this.vskcqLTQ.setStrokeWidth(Math.round(displayMetrics.density * 1.0f));
                this.zYD7SXW6.setDuration(1200L);
                this.xINpNt2d.setDuration(600L);
            } else {
                try {
                    typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.WalletCircularProgressBar, i10, i11);
                    try {
                        this.dNE3s = typedArrayObtainStyledAttributes.getFloat(R.styleable.WalletCircularProgressBar_maximum, 100.0f);
                        this.i2VlO = typedArrayObtainStyledAttributes.getFloat(R.styleable.WalletCircularProgressBar_progress, 0.0f);
                        float f10 = typedArrayObtainStyledAttributes.getFloat(R.styleable.WalletCircularProgressBar_startAngle, 270.0f);
                        uYRSwDm(f10);
                        this.zigsCJW = f10;
                        float f11 = typedArrayObtainStyledAttributes.getFloat(R.styleable.WalletCircularProgressBar_indeterminateMinimumAngle, 60.0f);
                        uTIfLNK0(f11);
                        this.cOkM2 = f11;
                        long integer = typedArrayObtainStyledAttributes.getInteger(R.styleable.WalletCircularProgressBar_progressAnimationDuration, 100);
                        q1ORKN(integer);
                        this.gmzPK.setDuration(integer);
                        long integer2 = typedArrayObtainStyledAttributes.getInteger(R.styleable.WalletCircularProgressBar_indeterminateRotationAnimationDuration, 1200);
                        q1ORKN(integer2);
                        this.zYD7SXW6.setDuration(integer2);
                        long integer3 = typedArrayObtainStyledAttributes.getInteger(R.styleable.WalletCircularProgressBar_indeterminateSweepAnimationDuration, p497q7.SFMiYa.REQUEST_CODE_SEND_FEEDBACK);
                        q1ORKN(integer3);
                        this.xINpNt2d.setDuration(integer3);
                        this.fdmP9GD.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.WalletCircularProgressBar_foregroundStrokeColor, -16776961));
                        this.vskcqLTQ.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.WalletCircularProgressBar_backgroundStrokeColor, p497q7.SFMiYa.QR_KEY_BLACK));
                        float dimension = typedArrayObtainStyledAttributes.getDimension(R.styleable.WalletCircularProgressBar_foregroundStrokeWidth, Math.round(displayMetrics.density * 3.0f));
                        yxejkub(dimension);
                        this.fdmP9GD.setStrokeWidth(dimension);
                        this.fdmP9GD.setStrokeCap(mTWLV(typedArrayObtainStyledAttributes.getInt(R.styleable.WalletCircularProgressBar_foreground_strokeCap, 0)));
                        float dimension2 = typedArrayObtainStyledAttributes.getDimension(R.styleable.WalletCircularProgressBar_backgroundStrokeWidth, Math.round(displayMetrics.density * 1.0f));
                        yxejkub(dimension2);
                        this.vskcqLTQ.setStrokeWidth(dimension2);
                        this.lw3QOa = typedArrayObtainStyledAttributes.getBoolean(R.styleable.WalletCircularProgressBar_animateProgress, true);
                        this.qLTwSRg = typedArrayObtainStyledAttributes.getBoolean(R.styleable.WalletCircularProgressBar_drawBackgroundStroke, false);
                        this.ytgMq = typedArrayObtainStyledAttributes.getBoolean(R.styleable.WalletCircularProgressBar_indeterminate, false);
                        r10 = typedArrayObtainStyledAttributes;
                    } catch (Exception e10) {
                        e = e10;
                        new net.one97.paytm.scanner.utils.JQAVH(Ec.MY3jR.eszJ2B0a()).aXYSYCVY(net.one97.paytm.scanner.utils.JmXmcSi.EXCEPTION, new net.one97.paytm.scanner.utils.LNd998w(net.one97.paytm.scanner.utils.XbU7b.EXCEPTION_ERROR, new net.one97.paytm.scanner.utils.W7Cnq5(e).eszJ2B0a(), null));
                        r10 = typedArrayObtainStyledAttributes;
                        if (typedArrayObtainStyledAttributes != null) {
                        }
                        this.gmzPK.setInterpolator(new DecelerateInterpolator());
                        this.gmzPK.addUpdateListener(new AAnYcst());
                        this.zYD7SXW6.setFloatValues(360.0f);
                        this.zYD7SXW6.setRepeatMode(1);
                        this.zYD7SXW6.setRepeatCount(-1);
                        this.zYD7SXW6.setInterpolator(new LinearInterpolator());
                        this.zYD7SXW6.addUpdateListener(new RFQ3AA8());
                        this.xINpNt2d.setFloatValues(360.0f - (this.cOkM2 * 2.0f));
                        this.xINpNt2d.setInterpolator(new DecelerateInterpolator());
                        this.xINpNt2d.addUpdateListener(new XbU7b());
                        this.xINpNt2d.addListener(new LNd998w());
                    }
                } catch (Exception e11) {
                    e = e11;
                    typedArrayObtainStyledAttributes = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (r12 != 0) {
                        r12.recycle();
                    }
                    throw th;
                }
                r10.recycle();
            }
            this.gmzPK.setInterpolator(new DecelerateInterpolator());
            this.gmzPK.addUpdateListener(new AAnYcst());
            this.zYD7SXW6.setFloatValues(360.0f);
            this.zYD7SXW6.setRepeatMode(1);
            this.zYD7SXW6.setRepeatCount(-1);
            this.zYD7SXW6.setInterpolator(new LinearInterpolator());
            this.zYD7SXW6.addUpdateListener(new RFQ3AA8());
            this.xINpNt2d.setFloatValues(360.0f - (this.cOkM2 * 2.0f));
            this.xINpNt2d.setInterpolator(new DecelerateInterpolator());
            this.xINpNt2d.addUpdateListener(new XbU7b());
            this.xINpNt2d.addListener(new LNd998w());
        } catch (Throwable th3) {
            th = th3;
            r12 = r10;
        }
    }

    public final void rtsRj(int i10, int i11) {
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
        oyaOvpOs();
    }

    public final void sMxPLer() {
        if (this.gmzPK.isRunning()) {
            this.gmzPK.cancel();
        }
    }

    public void setAnimateProgress(boolean z10) {
        this.lw3QOa = z10;
    }

    public void setBackgroundStrokeColor(int i10) {
        this.fdmP9GD.setColor(i10);
        invalidate();
    }

    public void setBackgroundStrokeWidth(float f10) {
        yxejkub(f10);
        this.vskcqLTQ.setStrokeWidth(f10);
        jAM6dcNA();
        invalidate();
    }

    public void setDrawBackgroundStroke(boolean z10) {
        this.qLTwSRg = z10;
        jAM6dcNA();
        invalidate();
    }

    public void setForegroundStrokeCap(Paint.Cap cap) {
        this.fdmP9GD.setStrokeCap(cap);
        oyaOvpOs();
        invalidate();
    }

    public void setForegroundStrokeColor(int i10) {
        this.fdmP9GD.setColor(i10);
        invalidate();
    }

    public void setForegroundStrokeWidth(float f10) {
        yxejkub(f10);
        this.fdmP9GD.setStrokeWidth(f10);
        jAM6dcNA();
        invalidate();
    }

    public void setIndeterminate(boolean z10) {
        bsO5Vo();
        this.ytgMq = z10;
        invalidate();
        if (this.nhkrxQ && z10) {
            n84TFkA9();
        }
    }

    public void setIndeterminateMinimumAngle(float f10) {
        uTIfLNK0(f10);
        bsO5Vo();
        this.cOkM2 = f10;
        this.xINpNt2d.setFloatValues(360.0f - (f10 * 2.0f));
        invalidate();
        if (this.nhkrxQ && this.ytgMq) {
            n84TFkA9();
        }
    }

    public void setIndeterminateRotationAnimationDuration(long j10) {
        q1ORKN(j10);
        bsO5Vo();
        this.zYD7SXW6.setDuration(j10);
        invalidate();
        if (this.nhkrxQ && this.ytgMq) {
            n84TFkA9();
        }
    }

    public void setIndeterminateSweepAnimationDuration(long j10) {
        q1ORKN(j10);
        bsO5Vo();
        this.xINpNt2d.setDuration(j10);
        invalidate();
        if (this.nhkrxQ && this.ytgMq) {
            n84TFkA9();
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
        sMxPLer();
        if (this.nhkrxQ && this.lw3QOa) {
            setProgressAnimated(f10);
        } else {
            setProgressInternal(f10);
        }
    }

    public void setProgressAnimationDuration(long j10) {
        q1ORKN(j10);
        if (this.nhkrxQ && this.gmzPK.isRunning()) {
            this.gmzPK.end();
        }
        this.gmzPK.setDuration(j10);
    }

    public void setStartAngle(float f10) {
        uYRSwDm(f10);
        this.zigsCJW = f10;
        invalidate();
    }

    public ScanNPayCircularProgressBar(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        this.njNibPNp = new N1vNRFSd();
        this.vo5p9AUA = new RectF();
        this.gmzPK = new ValueAnimator();
        this.zYD7SXW6 = new ValueAnimator();
        this.xINpNt2d = new ValueAnimator();
        this.fdmP9GD = new Paint(1);
        this.vskcqLTQ = new Paint(1);
        rJCQt16(context, attributeSet, 0, 0);
    }

    public ScanNPayCircularProgressBar(Context context, AttributeSet attributeSet, int i10) throws Throwable {
        super(context, attributeSet, i10);
        this.njNibPNp = new N1vNRFSd();
        this.vo5p9AUA = new RectF();
        this.gmzPK = new ValueAnimator();
        this.zYD7SXW6 = new ValueAnimator();
        this.xINpNt2d = new ValueAnimator();
        this.fdmP9GD = new Paint(1);
        this.vskcqLTQ = new Paint(1);
        rJCQt16(context, attributeSet, i10, 0);
    }
}
