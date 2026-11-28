package net.one97.paytm.postpaymentsdk.share.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b$\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0011\u0010\u0012JO\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u00062\u0006\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u0015H\u0002¢\u0006\u0004\b!\u0010\"R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R*\u00100\u001a\u00020\u00062\u0006\u0010)\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R*\u00107\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R*\u0010;\u001a\u00020\u00152\u0006\u0010)\u001a\u00020\u00158\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b8\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u00106R*\u0010B\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR*\u0010F\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010A¨\u0006G"}, d2 = {"Lnet/one97/paytm/postpaymentsdk/share/view/PaperCutWaveReceipt;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/graphics/Canvas;", "canvas", "", "onDraw", "(Landroid/graphics/Canvas;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Path;", "path", "", "startX", "startY", "endX", "waveCount", "actualWavelength", "amplitude", "", "isTopEdge", "aXYSYCVY", "(Landroid/graphics/Path;FFFIFFZ)V", "dp", "eszJ2B0a", "(F)F", "Landroid/graphics/Paint;", "njNibPNp", "Landroid/graphics/Paint;", "paint", "vo5p9AUA", "Landroid/graphics/Path;", "value", "gmzPK", "I", "getReceiptBackgroundColor", "()I", "setReceiptBackgroundColor", "(I)V", "receiptBackgroundColor", "zYD7SXW6", "F", "getWaveAmplitude", "()F", "setWaveAmplitude", "(F)V", "waveAmplitude", "xINpNt2d", "getWavelength", "setWavelength", "wavelength", "fdmP9GD", "Z", "getShowTopEdge", "()Z", "setShowTopEdge", "(Z)V", "showTopEdge", "vskcqLTQ", "getShowBottomEdge", "setShowBottomEdge", "showBottomEdge", "PaytmPps_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaperCutWaveReceipt extends FrameLayout {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean showTopEdge;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int receiptBackgroundColor;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Paint paint;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Path path;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean showBottomEdge;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public float wavelength;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public float waveAmplitude;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaperCutWaveReceipt(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void aXYSYCVY(Path path, float startX, float startY, float endX, int waveCount, float actualWavelength, float amplitude, boolean isTopEdge) {
        int i10 = waveCount;
        float f10 = endX > startX ? 1.0f : -1.0f;
        float f11 = isTopEdge ? 1.0f : -1.0f;
        if (f10 > 0.0f) {
            for (int i11 = 0; i11 < i10; i11++) {
                float f12 = i11 * actualWavelength;
                float f13 = f12 + (actualWavelength * 0.25f);
                float f14 = f12 + (actualWavelength * 0.75f);
                float f15 = startY + (f11 * amplitude);
                path.cubicTo(f13, startY, f13, f15, f12 + (actualWavelength * 0.5f), f15);
                path.cubicTo(f14, f15, f14, startY, f12 + actualWavelength, startY);
            }
            return;
        }
        while (true) {
            i10--;
            if (-1 >= i10) {
                return;
            }
            float f16 = (i10 + 1) * actualWavelength;
            float f17 = f16 - (actualWavelength * 0.25f);
            float f18 = f16 - (actualWavelength * 0.75f);
            float f19 = startY + (f11 * amplitude);
            path.cubicTo(f17, startY, f17, f19, f16 - (actualWavelength * 0.5f), f19);
            path.cubicTo(f18, f19, f18, startY, f16 - actualWavelength, startY);
        }
    }

    public final float eszJ2B0a(float dp2) {
        return dp2 * getResources().getDisplayMetrics().density;
    }

    public final int getReceiptBackgroundColor() {
        return this.receiptBackgroundColor;
    }

    public final boolean getShowBottomEdge() {
        return this.showBottomEdge;
    }

    public final boolean getShowTopEdge() {
        return this.showTopEdge;
    }

    public final float getWaveAmplitude() {
        return this.waveAmplitude;
    }

    public final float getWavelength() {
        return this.wavelength;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        PaperCutWaveReceipt paperCutWaveReceipt;
        float f10;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        float width = getWidth();
        float height = getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float fEszJ2B0a = eszJ2B0a(this.waveAmplitude);
        float fEszJ2B0a2 = eszJ2B0a(this.wavelength);
        this.path.reset();
        int iMax = Math.max(1, (int) (width / fEszJ2B0a2));
        float f11 = width / iMax;
        if (this.showTopEdge) {
            this.path.moveTo(0.0f, fEszJ2B0a);
            f10 = width;
            paperCutWaveReceipt = this;
            paperCutWaveReceipt.aXYSYCVY(this.path, 0.0f, fEszJ2B0a, f10, iMax, f11, fEszJ2B0a, true);
        } else {
            paperCutWaveReceipt = this;
            f10 = width;
            paperCutWaveReceipt.path.moveTo(0.0f, 0.0f);
            paperCutWaveReceipt.path.lineTo(f10, 0.0f);
        }
        if (paperCutWaveReceipt.showBottomEdge) {
            paperCutWaveReceipt.path.lineTo(f10, height - fEszJ2B0a);
        } else {
            paperCutWaveReceipt.path.lineTo(f10, height);
        }
        if (paperCutWaveReceipt.showBottomEdge) {
            paperCutWaveReceipt.aXYSYCVY(paperCutWaveReceipt.path, f10, height - fEszJ2B0a, 0.0f, iMax, f11, fEszJ2B0a, false);
            fEszJ2B0a = fEszJ2B0a;
        } else {
            paperCutWaveReceipt.path.lineTo(0.0f, height);
        }
        if (paperCutWaveReceipt.showTopEdge) {
            paperCutWaveReceipt.path.lineTo(0.0f, fEszJ2B0a);
        } else {
            paperCutWaveReceipt.path.lineTo(0.0f, 0.0f);
        }
        paperCutWaveReceipt.path.close();
        paperCutWaveReceipt.paint.setColor(paperCutWaveReceipt.receiptBackgroundColor);
        canvas.drawPath(paperCutWaveReceipt.path, paperCutWaveReceipt.paint);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        int iEszJ2B0a = (int) eszJ2B0a(this.waveAmplitude);
        int i10 = this.showTopEdge ? iEszJ2B0a : 0;
        if (!this.showBottomEdge) {
            iEszJ2B0a = 0;
        }
        setPadding(0, i10, 0, iEszJ2B0a);
    }

    public final void setReceiptBackgroundColor(int i10) {
        this.receiptBackgroundColor = i10;
        invalidate();
    }

    public final void setShowBottomEdge(boolean z10) {
        this.showBottomEdge = z10;
        requestLayout();
        invalidate();
    }

    public final void setShowTopEdge(boolean z10) {
        this.showTopEdge = z10;
        requestLayout();
        invalidate();
    }

    public final void setWaveAmplitude(float f10) {
        this.waveAmplitude = f10;
        requestLayout();
        invalidate();
    }

    public final void setWavelength(float f10) {
        this.wavelength = f10;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaperCutWaveReceipt(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaperCutWaveReceipt(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaperCutWaveReceipt(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint(1);
        this.paint = paint;
        this.path = new Path();
        this.receiptBackgroundColor = -1;
        this.waveAmplitude = 6.0f;
        this.wavelength = 25.0f;
        this.showTopEdge = true;
        this.showBottomEdge = true;
        setWillNotDraw(false);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(this.receiptBackgroundColor);
    }
}
