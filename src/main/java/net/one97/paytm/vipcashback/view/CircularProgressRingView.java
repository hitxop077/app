package net.one97.paytm.vipcashback.view;

import Mp.LNd998w;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import fc6oya3h.RFQ3AA8;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0018\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ/\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0017R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR*\u0010'\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R*\u0010.\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R*\u00102\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+\"\u0004\b1\u0010-R*\u00106\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b3\u0010\"\u001a\u0004\b4\u0010$\"\u0004\b5\u0010&¨\u00067"}, d2 = {"Lnet/one97/paytm/vipcashback/view/CircularProgressRingView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "w", "h", "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/Paint;", "njNibPNp", "Landroid/graphics/Paint;", "trackPaint", "vo5p9AUA", "progressPaint", "Landroid/graphics/RectF;", "gmzPK", "Landroid/graphics/RectF;", "rectF", "", "value", "zYD7SXW6", "F", "getProgress", "()F", "setProgress", "(F)V", "progress", "xINpNt2d", "I", "getTrackColor", "()I", "setTrackColor", "(I)V", "trackColor", "fdmP9GD", "getProgressColor", "setProgressColor", "progressColor", "vskcqLTQ", "getRingThicknessPx", "setRingThicknessPx", "ringThicknessPx", "cashback_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CircularProgressRingView extends View {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int progressColor;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final RectF rectF;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Paint trackPaint;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Paint progressPaint;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public float ringThicknessPx;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int trackColor;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public float progress;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularProgressRingView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final float getProgress() {
        return this.progress;
    }

    public final int getProgressColor() {
        return this.progressColor;
    }

    public final float getRingThicknessPx() {
        return this.ringThicknessPx;
    }

    public final int getTrackColor() {
        return this.trackColor;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.rectF.isEmpty()) {
            return;
        }
        canvas.drawOval(this.rectF, this.trackPaint);
        float f10 = this.progress * 360.0f;
        if (f10 > 0.0f) {
            canvas.drawArc(this.rectF, -90.0f, f10, false, this.progressPaint);
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int w10, int h10, int oldw, int oldh) {
        super.onSizeChanged(w10, h10, oldw, oldh);
        if (w10 <= 0 || h10 <= 0) {
            return;
        }
        float fCoerceAtLeast = RangesKt.coerceAtLeast(4 * getResources().getDisplayMetrics().density, 1.0f);
        if (this.ringThicknessPx <= 0.0f) {
            setRingThicknessPx(fCoerceAtLeast);
        }
        float f10 = fCoerceAtLeast / 2.0f;
        this.rectF.set(f10, f10, w10 - f10, h10 - f10);
    }

    public final void setProgress(float f10) {
        this.progress = RangesKt.coerceIn(f10, 0.0f, 1.0f);
        invalidate();
    }

    public final void setProgressColor(int i10) {
        this.progressColor = i10;
        this.progressPaint.setColor(i10);
    }

    public final void setRingThicknessPx(float f10) {
        this.ringThicknessPx = f10;
        this.trackPaint.setStrokeWidth(f10);
        this.progressPaint.setStrokeWidth(f10);
    }

    public final void setTrackColor(int i10) {
        this.trackColor = i10;
        this.trackPaint.setColor(i10);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CircularProgressRingView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ CircularProgressRingView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircularProgressRingView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        Paint.Cap cap = Paint.Cap.ROUND;
        paint.setStrokeCap(cap);
        this.trackPaint = paint;
        Paint paint2 = new Paint(1);
        paint2.setStyle(style);
        paint2.setStrokeCap(cap);
        this.progressPaint = paint2;
        this.rectF = new RectF();
        setTrackColor(RFQ3AA8.eLbhX59K(context, LNd998w.color_E8EDF3));
        setProgressColor(RFQ3AA8.eLbhX59K(context, LNd998w.color_00B8F5));
    }
}
