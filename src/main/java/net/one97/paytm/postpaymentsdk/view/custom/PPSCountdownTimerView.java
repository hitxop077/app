package net.one97.paytm.postpaymentsdk.view.custom;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import com.google.android.gms.dynamite.descriptors.com.google.mlkit.dynamite.barcode.ModuleDescriptor;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u000eJ/\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u000eJ\r\u0010\u001c\u001a\u00020\f¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001e\u0010\u001dJ\u001f\u0010!\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u0006H\u0014¢\u0006\u0004\b!\u0010\"J\u001f\u0010#\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b#\u0010\u000eJ\u0017\u0010$\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b$\u0010\u0018J\u0017\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\fH\u0002¢\u0006\u0004\b)\u0010\u001dJ\u000f\u0010*\u001a\u00020\fH\u0002¢\u0006\u0004\b*\u0010\u001dR\u0014\u0010-\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0016\u00100\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00102\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u0010/R\u0016\u0010\u001a\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u0010/R\u0016\u00106\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0018\u0010:\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0014\u0010>\u001a\u00020;8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010@\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b?\u00105R\u0014\u0010B\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bA\u00105R\u0014\u0010D\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bC\u00105R\u0014\u0010H\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010GR\u0014\u0010L\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010GR\u0014\u0010N\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010GR\u0014\u0010R\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bP\u0010QR\u0014\u0010T\u001a\u00020O8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010QR\u0014\u0010X\u001a\u00020U8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bV\u0010WR\u0014\u0010\\\u001a\u00020Y8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010^\u001a\u0004\u0018\u0001078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u00109R\u0016\u0010`\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u00105R\u0016\u0010b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010/R\u0014\u0010e\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bc\u0010dR\u0014\u0010g\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bf\u0010dR\u0014\u0010i\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bh\u0010dR\u0014\u0010k\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bj\u0010dR\u0014\u0010m\u001a\u00020\u00068BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bl\u0010d¨\u0006n"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/view/custom/PPSCountdownTimerView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "widthMeasureSpec", "heightMeasureSpec", "", "onMeasure", "(II)V", "w", "h", "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "currentSeconds", "totalSeconds", "qLLw0g", "oZ7qYn", "()V", "onDetachedFromWindow", "changedView", "visibility", "onVisibilityChanged", "(Landroid/view/View;I)V", "dUI84", "ivfTYNl", "", "targetProgress", "eLbhX59K", "(F)V", "rjljd6i", "osx7Pl0E", "njNibPNp", "Landroid/content/Context;", "tokenContext", "vo5p9AUA", "I", "remainingSeconds", "gmzPK", "previousSeconds", "zYD7SXW6", "xINpNt2d", "F", "progress", "Landroid/animation/ValueAnimator;", "fdmP9GD", "Landroid/animation/ValueAnimator;", "progressAnimator", "", "vskcqLTQ", "Ljava/lang/String;", "secLabel", "pz7TsV", "strokeWidth", "dNE3s", "horizontalPadding", "i2VlO", "verticalPadding", "Landroid/graphics/Paint;", "zigsCJW", "Landroid/graphics/Paint;", "backgroundPaint", "ca3iT", "trackPaint", "bBHqyf", "progressPaint", "xnFvJEz", "textPaint", "Landroid/graphics/Path;", "cOkM2", "Landroid/graphics/Path;", "borderPath", "sRtu3PUY", "progressPath", "Landroid/graphics/PathMeasure;", "ytgMq", "Landroid/graphics/PathMeasure;", "pathMeasure", "Landroid/graphics/RectF;", "lw3QOa", "Landroid/graphics/RectF;", "rectF", "qLTwSRg", "textScrollAnimator", "kEFka3", "textScrollProgress", "nhkrxQ", "previousTimeInSeconds", "getTextColor", "()I", "textColor", "getProgressColor", "progressColor", "getPillBackgroundColor", "pillBackgroundColor", "getTrackGradientColor1", "trackGradientColor1", "getTrackGradientColor2", "trackGradientColor2", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PPSCountdownTimerView extends View {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Paint progressPaint;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Path borderPath;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Paint trackPaint;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final float horizontalPadding;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public ValueAnimator progressAnimator;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int previousSeconds;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final float verticalPadding;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public float textScrollProgress;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final RectF rectF;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public int previousTimeInSeconds;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Context tokenContext;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final float strokeWidth;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public ValueAnimator textScrollAnimator;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Path progressPath;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public int remainingSeconds;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final String secLabel;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public float progress;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Paint textPaint;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final PathMeasure pathMeasure;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int totalSeconds;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Paint backgroundPaint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PPSCountdownTimerView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getPillBackgroundColor() {
        return p205gl.O5Z56VT6.eszJ2B0a.eImdmIyv();
    }

    private final int getProgressColor() {
        return p205gl.O5Z56VT6.eszJ2B0a.bsO5Vo(this.tokenContext);
    }

    private final int getTextColor() {
        return p205gl.O5Z56VT6.eszJ2B0a.kOOHmYh(this.tokenContext);
    }

    private final int getTrackGradientColor1() {
        return p205gl.O5Z56VT6.eszJ2B0a.eTQUrp();
    }

    private final int getTrackGradientColor2() {
        return p205gl.O5Z56VT6.eszJ2B0a.mK94T();
    }

    public static final void zDWsfFRp(PPSCountdownTimerView pPSCountdownTimerView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        pPSCountdownTimerView.progress = ((Float) animatedValue).floatValue();
        pPSCountdownTimerView.osx7Pl0E();
    }

    public static final void zPJpxWz(PPSCountdownTimerView pPSCountdownTimerView, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        pPSCountdownTimerView.textScrollProgress = ((Float) animatedValue).floatValue();
        pPSCountdownTimerView.osx7Pl0E();
    }

    public final void dUI84(int w10, int h10) {
        RectF rectF = this.rectF;
        float f10 = this.strokeWidth;
        float f11 = 2;
        float f12 = h10;
        rectF.set(f10 / f11, f10 / f11, w10 - (f10 / f11), f12 - (f10 / f11));
        float f13 = f12 / 2.0f;
        this.borderPath.reset();
        this.borderPath.addRoundRect(this.rectF, f13, f13, Path.Direction.CW);
        this.pathMeasure.setPath(this.borderPath, false);
    }

    public final void eLbhX59K(float targetProgress) {
        ValueAnimator valueAnimator = this.progressAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (Math.abs(this.progress - targetProgress) < 0.001f) {
            this.progress = targetProgress;
            osx7Pl0E();
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.progress, targetProgress);
        valueAnimatorOfFloat.setDuration(1000L);
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.F2eIDhA8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                PPSCountdownTimerView.zDWsfFRp(this.eszJ2B0a, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.start();
        this.progressAnimator = valueAnimatorOfFloat;
    }

    public final void ivfTYNl(Canvas canvas) {
        int i10;
        int i11;
        int i12 = this.remainingSeconds;
        int i13 = i12 / ModuleDescriptor.MODULE_VERSION;
        int i14 = (i12 / 1000) % 10;
        int i15 = (i12 / 100) % 10;
        int i16 = (i12 / 10) % 10;
        int i17 = i12 % 10;
        int i18 = this.previousTimeInSeconds;
        int i19 = i18 / ModuleDescriptor.MODULE_VERSION;
        int i20 = (i18 / 1000) % 10;
        int i21 = (i18 / 100) % 10;
        int i22 = (i18 / 10) % 10;
        int i23 = i18 % 10;
        String str = this.secLabel;
        float fMeasureText = this.textPaint.measureText("0");
        float fMeasureText2 = this.textPaint.measureText(str);
        int i24 = this.remainingSeconds;
        boolean z10 = i24 >= 10000;
        boolean z11 = i24 >= 1000;
        boolean z12 = i24 >= 100;
        boolean z13 = i24 >= 10;
        if (z10) {
            i10 = 5;
        } else if (z11) {
            i10 = 4;
        } else if (z12) {
            i10 = 3;
        } else {
            i10 = z13 ? 2 : 1;
        }
        float f10 = i10 * fMeasureText;
        float width = (getWidth() - (fMeasureText2 + f10)) / 2.0f;
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        float height = getHeight() / 2.0f;
        float f11 = fontMetrics.descent;
        float f12 = fontMetrics.ascent;
        float f13 = height - ((f11 + f12) / 2.0f);
        float f14 = f11 - f12;
        Paint paint = this.textPaint;
        Paint.Align align = Paint.Align.LEFT;
        paint.setTextAlign(align);
        this.textPaint.setAlpha(255);
        canvas.drawText(str, width + f10, f13, this.textPaint);
        this.textPaint.setTextAlign(Paint.Align.CENTER);
        canvas.save();
        canvas.clipPath(this.borderPath);
        float f15 = width + (fMeasureText / 2);
        if (z10) {
            ValueAnimator valueAnimator = this.textScrollAnimator;
            if (valueAnimator == null || !valueAnimator.isRunning() || i13 == i19) {
                this.textPaint.setAlpha(255);
                canvas.drawText(String.valueOf(i13), f15, f13, this.textPaint);
            } else {
                float f16 = this.textScrollProgress;
                float f17 = f16 * f14;
                float f18 = 255;
                this.textPaint.setAlpha((int) ((1 - f16) * f18));
                canvas.drawText(String.valueOf(i19), f15, f13 - f17, this.textPaint);
                this.textPaint.setAlpha((int) (f18 * this.textScrollProgress));
                canvas.drawText(String.valueOf(i13), f15, (f13 + f14) - f17, this.textPaint);
            }
            f15 += fMeasureText;
        }
        if (z11) {
            ValueAnimator valueAnimator2 = this.textScrollAnimator;
            if (valueAnimator2 == null || !valueAnimator2.isRunning() || i14 == i20) {
                this.textPaint.setAlpha(255);
                canvas.drawText(String.valueOf(i14), f15, f13, this.textPaint);
            } else {
                float f19 = this.textScrollProgress;
                float f20 = f19 * f14;
                float f21 = 255;
                this.textPaint.setAlpha((int) ((1 - f19) * f21));
                canvas.drawText(String.valueOf(i20), f15, f13 - f20, this.textPaint);
                this.textPaint.setAlpha((int) (f21 * this.textScrollProgress));
                canvas.drawText(String.valueOf(i14), f15, (f13 + f14) - f20, this.textPaint);
            }
            f15 += fMeasureText;
        }
        if (z12) {
            ValueAnimator valueAnimator3 = this.textScrollAnimator;
            if (valueAnimator3 == null || !valueAnimator3.isRunning() || i15 == i21) {
                this.textPaint.setAlpha(255);
                canvas.drawText(String.valueOf(i15), f15, f13, this.textPaint);
            } else {
                float f22 = this.textScrollProgress;
                float f23 = f22 * f14;
                float f24 = 255;
                this.textPaint.setAlpha((int) ((1 - f22) * f24));
                canvas.drawText(String.valueOf(i21), f15, f13 - f23, this.textPaint);
                this.textPaint.setAlpha((int) (f24 * this.textScrollProgress));
                canvas.drawText(String.valueOf(i15), f15, (f13 + f14) - f23, this.textPaint);
            }
            f15 += fMeasureText;
        }
        if (z13) {
            ValueAnimator valueAnimator4 = this.textScrollAnimator;
            if (valueAnimator4 == null || !valueAnimator4.isRunning() || i16 == i22) {
                this.textPaint.setAlpha(255);
                canvas.drawText(String.valueOf(i16), f15, f13, this.textPaint);
            } else {
                float f25 = this.textScrollProgress;
                float f26 = f25 * f14;
                float f27 = 255;
                this.textPaint.setAlpha((int) ((1 - f25) * f27));
                canvas.drawText(String.valueOf(i22), f15, f13 - f26, this.textPaint);
                this.textPaint.setAlpha((int) (f27 * this.textScrollProgress));
                canvas.drawText(String.valueOf(i16), f15, (f13 + f14) - f26, this.textPaint);
            }
            f15 += fMeasureText;
        }
        ValueAnimator valueAnimator5 = this.textScrollAnimator;
        if (valueAnimator5 == null || !valueAnimator5.isRunning() || i17 == i23) {
            i11 = 255;
            this.textPaint.setAlpha(255);
            canvas.drawText(String.valueOf(i17), f15, f13, this.textPaint);
        } else {
            float f28 = this.textScrollProgress;
            float f29 = f28 * f14;
            float f30 = 255;
            this.textPaint.setAlpha((int) ((1 - f28) * f30));
            canvas.drawText(String.valueOf(i23), f15, f13 - f29, this.textPaint);
            this.textPaint.setAlpha((int) (f30 * this.textScrollProgress));
            canvas.drawText(String.valueOf(i17), f15, (f13 + f14) - f29, this.textPaint);
            i11 = 255;
        }
        canvas.restore();
        this.textPaint.setTextAlign(align);
        this.textPaint.setAlpha(i11);
    }

    public final void oZ7qYn() {
        ValueAnimator valueAnimator = this.progressAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.progressAnimator = null;
        ValueAnimator valueAnimator2 = this.textScrollAnimator;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        this.textScrollAnimator = null;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        oZ7qYn();
        this.progress = 1.0f;
        this.textScrollProgress = 0.0f;
        this.remainingSeconds = 0;
        this.previousTimeInSeconds = 0;
        this.totalSeconds = 0;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        this.backgroundPaint.setShader(null);
        this.backgroundPaint.setColor(getPillBackgroundColor());
        this.progressPaint.setColor(getProgressColor());
        this.textPaint.setColor(getTextColor());
        float height = getHeight() / 2.0f;
        canvas.drawRoundRect(this.rectF, height, height, this.backgroundPaint);
        canvas.drawPath(this.borderPath, this.trackPaint);
        ivfTYNl(canvas);
        float length = this.pathMeasure.getLength() * this.progress;
        if (length > 1.0f) {
            this.progressPath.reset();
            this.pathMeasure.getSegment(0.0f, length, this.progressPath, true);
            canvas.drawPath(this.progressPath, this.progressPaint);
        }
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        float fMeasureText = this.textPaint.measureText(this.remainingSeconds + this.secLabel);
        Paint.FontMetrics fontMetrics = this.textPaint.getFontMetrics();
        float f10 = fontMetrics.descent - fontMetrics.ascent;
        float f11 = (float) 2;
        float f12 = fMeasureText + (this.horizontalPadding * f11);
        float f13 = this.strokeWidth;
        int iCoerceAtMost = (int) (f12 + (f13 * f11));
        int iCoerceAtMost2 = (int) (f10 + (this.verticalPadding * f11) + (f13 * f11));
        int mode = View.MeasureSpec.getMode(widthMeasureSpec);
        if (mode == Integer.MIN_VALUE) {
            iCoerceAtMost = RangesKt.coerceAtMost(iCoerceAtMost, View.MeasureSpec.getSize(widthMeasureSpec));
        } else if (mode == 1073741824) {
            iCoerceAtMost = View.MeasureSpec.getSize(widthMeasureSpec);
        }
        int mode2 = View.MeasureSpec.getMode(heightMeasureSpec);
        if (mode2 == Integer.MIN_VALUE) {
            iCoerceAtMost2 = RangesKt.coerceAtMost(iCoerceAtMost2, View.MeasureSpec.getSize(heightMeasureSpec));
        } else if (mode2 == 1073741824) {
            iCoerceAtMost2 = View.MeasureSpec.getSize(heightMeasureSpec);
        }
        setMeasuredDimension(iCoerceAtMost, iCoerceAtMost2);
    }

    @Override // android.view.View
    public void onSizeChanged(int w10, int h10, int oldw, int oldh) {
        super.onSizeChanged(w10, h10, oldw, oldh);
        dUI84(w10, h10);
        this.backgroundPaint.setShader(null);
        this.backgroundPaint.setColor(getPillBackgroundColor());
        this.trackPaint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, h10, new int[]{getTrackGradientColor1(), getTrackGradientColor2()}, new float[]{0.0f, 0.4f}, Shader.TileMode.CLAMP));
    }

    @Override // android.view.View
    public void onVisibilityChanged(View changedView, int visibility) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, visibility);
        if (visibility == 0 && Intrinsics.areEqual(changedView, this)) {
            osx7Pl0E();
        }
    }

    public final void osx7Pl0E() {
        if (isAttachedToWindow()) {
            invalidate();
        }
    }

    public final void qLLw0g(int currentSeconds, int totalSeconds) {
        int i10 = this.remainingSeconds;
        if (currentSeconds != i10) {
            this.previousTimeInSeconds = i10;
        }
        this.totalSeconds = totalSeconds;
        this.remainingSeconds = RangesKt.coerceAtLeast(currentSeconds, 0);
        eLbhX59K(totalSeconds > 0 ? currentSeconds / totalSeconds : 0.0f);
        if (i10 != currentSeconds) {
            rjljd6i();
            requestLayout();
        }
        osx7Pl0E();
    }

    public final void rjljd6i() {
        ValueAnimator valueAnimator = this.textScrollAnimator;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.textScrollProgress = 0.0f;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: net.one97.paytm.postpaymentsdk.view.custom.XaeRKn
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator2) {
                PPSCountdownTimerView.zPJpxWz(this.eszJ2B0a, valueAnimator2);
            }
        });
        valueAnimatorOfFloat.start();
        this.textScrollAnimator = valueAnimatorOfFloat;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PPSCountdownTimerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PPSCountdownTimerView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PPSCountdownTimerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.tokenContext = context;
        this.remainingSeconds = 30;
        this.previousSeconds = 30;
        this.totalSeconds = 30;
        this.progress = 1.0f;
        net.one97.paytm.postpaymentsdk.util.O5Z56VT6 o5z56vt6 = net.one97.paytm.postpaymentsdk.util.O5Z56VT6.eszJ2B0a;
        float fFIz14cTt = o5z56vt6.fIz14cTt(2.0f);
        this.strokeWidth = fFIz14cTt;
        this.horizontalPadding = o5z56vt6.fIz14cTt(20.0f);
        this.verticalPadding = o5z56vt6.fIz14cTt(8.0f);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        this.backgroundPaint = paint;
        Paint paint2 = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint2.setStyle(style);
        paint2.setStrokeWidth(fFIz14cTt);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint2.setStrokeCap(cap);
        this.trackPaint = paint2;
        Paint paint3 = new Paint(1);
        paint3.setStyle(style);
        paint3.setStrokeWidth(fFIz14cTt);
        paint3.setStrokeCap(cap);
        this.progressPaint = paint3;
        Paint paint4 = new Paint(1);
        paint4.setTextSize(getResources().getDisplayMetrics().scaledDensity * 14.0f);
        paint4.setLetterSpacing(0.14f);
        paint4.setTextAlign(Paint.Align.CENTER);
        this.textPaint = paint4;
        this.secLabel = " " + context.getString(Sk.GU39Hcg.pps_timer_sec_label);
        paint3.setColor(getProgressColor());
        paint4.setColor(getTextColor());
        Typeface typefaceOZ7qYn = z6zhp7pd.GU39Hcg.oZ7qYn(context, Kc.XbU7b.inter_bold);
        paint4.setTypeface(typefaceOZ7qYn == null ? Typeface.create("sans-serif", 1) : typefaceOZ7qYn);
        this.borderPath = new Path();
        this.progressPath = new Path();
        this.pathMeasure = new PathMeasure();
        this.rectF = new RectF();
        this.previousTimeInSeconds = 30;
    }
}
