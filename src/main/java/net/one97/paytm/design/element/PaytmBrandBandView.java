package net.one97.paytm.design.element;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0011\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u0010J\u0019\u0010\u0016\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\r2\u0006\u0010\u0019\u001a\u00020\rH\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001cH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\n2\b\u0010%\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010*\u001a\u00020\n2\u0006\u0010)\u001a\u00020(H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020(H\u0016¢\u0006\u0004\b-\u0010+J\u0017\u0010/\u001a\u00020\n2\u0006\u0010.\u001a\u00020 H\u0016¢\u0006\u0004\b/\u0010#J\u0017\u00100\u001a\u00020\n2\u0006\u0010,\u001a\u00020(H\u0016¢\u0006\u0004\b0\u0010+J\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010\u0010J\u0017\u00104\u001a\u00020\n2\u0006\u00103\u001a\u00020(H\u0016¢\u0006\u0004\b4\u0010+J\u0017\u00106\u001a\u00020\n2\u0006\u00105\u001a\u00020(H\u0016¢\u0006\u0004\b6\u0010+J\u0019\u00108\u001a\u00020\n2\b\u00107\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b8\u0010\fJ\u0019\u00109\u001a\u00020\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b9\u0010\u0017J\u0019\u0010<\u001a\u00020\n2\b\u0010;\u001a\u0004\u0018\u00010:H\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\n2\u0006\u0010>\u001a\u00020\rH\u0016¢\u0006\u0004\b?\u0010\u0010J/\u0010D\u001a\u00020\n2\u0006\u0010@\u001a\u00020\r2\u0006\u0010A\u001a\u00020\r2\u0006\u0010B\u001a\u00020\r2\u0006\u0010C\u001a\u00020\rH\u0016¢\u0006\u0004\bD\u0010EJ/\u0010H\u001a\u00020\n2\u0006\u0010F\u001a\u00020\r2\u0006\u0010A\u001a\u00020\r2\u0006\u0010G\u001a\u00020\r2\u0006\u0010C\u001a\u00020\rH\u0016¢\u0006\u0004\bH\u0010ER\u001b\u0010M\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010QR\u001b\u0010V\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bS\u0010J\u001a\u0004\bT\u0010UR\u001b\u0010Y\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010J\u001a\u0004\bX\u0010UR\u001b\u0010\\\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bZ\u0010J\u001a\u0004\b[\u0010U¨\u0006]"}, d2 = {"Lnet/one97/paytm/design/element/PaytmBrandBandView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/drawable/Drawable;", "background", "", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "", "resid", "setBackgroundResource", "(I)V", "setBackgroundDrawable", "color", "setBackgroundColor", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "", "alpha", "setAlpha", "(F)V", "Landroid/graphics/Rect;", "clipBounds", "setClipBounds", "(Landroid/graphics/Rect;)V", "", "clipToOutline", "setClipToOutline", "(Z)V", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setDuplicateParentStateEnabled", "elevation", "setElevation", "setEnabled", "length", "setFadingEdgeLength", "horizontalFadingEdgeEnabled", "setHorizontalFadingEdgeEnabled", "verticalFadingEdgeEnabled", "setVerticalFadingEdgeEnabled", "foreground", "setForeground", "setForegroundTintList", "Landroid/view/ViewGroup$LayoutParams;", "params", "setLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)V", "minHeight", "setMinimumHeight", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setPadding", "(IIII)V", "start", "end", "setPaddingRelative", "njNibPNp", "Lkotlin/Lazy;", "getStrokeWidth", "()F", "strokeWidth", "Landroid/graphics/Paint;", "vo5p9AUA", "getBrandColorPaint", "()Landroid/graphics/Paint;", "brandColorPaint", "gmzPK", "getPrimaryColor", "()I", "primaryColor", "zYD7SXW6", "getSecondaryColor", "secondaryColor", "xINpNt2d", "getViewHeightPx", "viewHeightPx", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmBrandBandView extends View {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy primaryColor;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy strokeWidth;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy brandColorPaint;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy viewHeightPx;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy secondaryColor;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmBrandBandView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final int dUI84(Context context) {
        return fc6oya3h.RFQ3AA8.eLbhX59K(context, Kc.RFQ3AA8.brand_primary);
    }

    private final Paint getBrandColorPaint() {
        return (Paint) this.brandColorPaint.getValue();
    }

    private final int getPrimaryColor() {
        return ((Number) this.primaryColor.getValue()).intValue();
    }

    private final int getSecondaryColor() {
        return ((Number) this.secondaryColor.getValue()).intValue();
    }

    private final float getStrokeWidth() {
        return ((Number) this.strokeWidth.getValue()).floatValue();
    }

    private final int getViewHeightPx() {
        return ((Number) this.viewHeightPx.getValue()).intValue();
    }

    public static final int oZ7qYn(Context context) {
        return fc6oya3h.RFQ3AA8.eLbhX59K(context, Kc.RFQ3AA8.brand_secondary);
    }

    public static final Paint osx7Pl0E(PaytmBrandBandView paytmBrandBandView) {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(paytmBrandBandView.getStrokeWidth());
        return paint;
    }

    public static final float rjljd6i(PaytmBrandBandView paytmBrandBandView) {
        return Pc.W7Cnq5.aXYSYCVY(paytmBrandBandView, Kc.LNd998w.dimen_08);
    }

    public static final int zPJpxWz(PaytmBrandBandView paytmBrandBandView) {
        return Pc.W7Cnq5.aXYSYCVY(paytmBrandBandView, Kc.LNd998w.dimen_16);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        float strokeWidth = getStrokeWidth() / 2;
        getBrandColorPaint().setColor(getPrimaryColor());
        canvas.drawLine(0.0f, strokeWidth, getMeasuredWidth(), strokeWidth, getBrandColorPaint());
        float strokeWidth2 = getStrokeWidth() + strokeWidth;
        getBrandColorPaint().setColor(getSecondaryColor());
        canvas.drawLine(0.0f, strokeWidth2, getMeasuredWidth(), strokeWidth2, getBrandColorPaint());
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        getLayoutParams().height = getViewHeightPx();
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
        super.setBackground(null);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
        super.setBackgroundDrawable(null);
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
        super.setBackgroundResource(0);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
        super.setBackgroundTintList(null);
    }

    @Override // android.view.View
    public void setClipBounds(Rect clipBounds) {
        super.setClipBounds(null);
    }

    @Override // android.view.View
    public void setClipToOutline(boolean clipToOutline) {
        super.setClipToOutline(false);
    }

    @Override // android.view.View
    public void setDuplicateParentStateEnabled(boolean enabled) {
        super.setDuplicateParentStateEnabled(false);
    }

    @Override // android.view.View
    public void setElevation(float elevation) {
        super.setElevation(0.0f);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(true);
    }

    @Override // android.view.View
    public void setFadingEdgeLength(int length) {
        super.setFadingEdgeLength(0);
    }

    @Override // android.view.View
    public void setForeground(Drawable foreground) {
        super.setForeground(null);
    }

    @Override // android.view.View
    public void setForegroundTintList(ColorStateList tint) {
        super.setForegroundTintList(null);
    }

    @Override // android.view.View
    public void setHorizontalFadingEdgeEnabled(boolean horizontalFadingEdgeEnabled) {
        super.setHorizontalFadingEdgeEnabled(false);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams params) {
        if (params != null) {
            params.height = getViewHeightPx();
        }
        super.setLayoutParams(params);
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
        super.setMinimumHeight(getViewHeightPx());
    }

    @Override // android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
        super.setPadding(0, 0, 0, 0);
    }

    @Override // android.view.View
    public void setPaddingRelative(int start, int top, int end, int bottom) {
        super.setPaddingRelative(0, 0, 0, 0);
    }

    @Override // android.view.View
    public void setVerticalFadingEdgeEnabled(boolean verticalFadingEdgeEnabled) {
        super.setVerticalFadingEdgeEnabled(false);
    }

    public /* synthetic */ PaytmBrandBandView(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmBrandBandView(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.strokeWidth = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.UjGBKKw
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(PaytmBrandBandView.rjljd6i(this.njNibPNp));
            }
        });
        this.brandColorPaint = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.QChIE25g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmBrandBandView.osx7Pl0E(this.njNibPNp);
            }
        });
        this.primaryColor = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.UvR31Td
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmBrandBandView.dUI84(context));
            }
        });
        this.secondaryColor = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.O0DWnU
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmBrandBandView.oZ7qYn(context));
            }
        });
        this.viewHeightPx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.QLaNltKD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmBrandBandView.zPJpxWz(this.njNibPNp));
            }
        });
        setMinimumHeight(getViewHeightPx());
        setBackground(null);
        setBackgroundTintList(null);
        setForeground(null);
        setForegroundTintList(null);
        setPadding(0, 0, 0, 0);
    }

    @Override // android.view.View
    public void setAlpha(float alpha) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }
}
