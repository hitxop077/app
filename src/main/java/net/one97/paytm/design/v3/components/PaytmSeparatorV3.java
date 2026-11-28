package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.LNd998w;
import Pc.W7Cnq5;
import Yc.XbU7b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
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
import net.one97.paytm.design.v3.components.PaytmSeparatorV3;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0014\u0010\fJ\u0015\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0019\u0010 \u001a\u00020\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b \u0010\u001cJ\u0017\u0010\"\u001a\u00020\n2\u0006\u0010!\u001a\u00020\rH\u0016¢\u0006\u0004\b\"\u0010\u001fJ\u0019\u0010%\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\n2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u0019\u0010-\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.J\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020\u0015H\u0016¢\u0006\u0004\b0\u0010\u0018J\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0015H\u0016¢\u0006\u0004\b2\u0010\u0018J\u0017\u00104\u001a\u00020\n2\u0006\u00103\u001a\u00020'H\u0016¢\u0006\u0004\b4\u0010*J\u0017\u00105\u001a\u00020\n2\u0006\u00101\u001a\u00020\u0015H\u0016¢\u0006\u0004\b5\u0010\u0018J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u00020\rH\u0016¢\u0006\u0004\b7\u0010\u001fJ\u0017\u00109\u001a\u00020\n2\u0006\u00108\u001a\u00020\u0015H\u0016¢\u0006\u0004\b9\u0010\u0018J\u0017\u0010;\u001a\u00020\n2\u0006\u0010:\u001a\u00020\u0015H\u0016¢\u0006\u0004\b;\u0010\u0018J\u0019\u0010=\u001a\u00020\n2\b\u0010<\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b=\u0010\u001cJ\u0019\u0010>\u001a\u00020\n2\b\u0010$\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b>\u0010&J\u0019\u0010A\u001a\u00020\n2\b\u0010@\u001a\u0004\u0018\u00010?H\u0016¢\u0006\u0004\bA\u0010BJ\u0017\u0010D\u001a\u00020\n2\u0006\u0010C\u001a\u00020\rH\u0016¢\u0006\u0004\bD\u0010\u001fJ/\u0010I\u001a\u00020\n2\u0006\u0010E\u001a\u00020\r2\u0006\u0010F\u001a\u00020\r2\u0006\u0010G\u001a\u00020\r2\u0006\u0010H\u001a\u00020\rH\u0016¢\u0006\u0004\bI\u0010JJ/\u0010M\u001a\u00020\n2\u0006\u0010K\u001a\u00020\r2\u0006\u0010F\u001a\u00020\r2\u0006\u0010L\u001a\u00020\r2\u0006\u0010H\u001a\u00020\rH\u0016¢\u0006\u0004\bM\u0010JR\u001b\u0010S\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0016\u0010V\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0014\u0010Y\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bW\u0010XR\u0014\u0010[\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bZ\u0010XR\u0016\u0010]\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010XR\u0014\u0010_\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010XR\u0014\u0010a\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b`\u0010XR\u0016\u0010c\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010X¨\u0006d"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmSeparatorV3;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Landroid/graphics/Canvas;", "canvas", "", "aXYSYCVY", "(Landroid/graphics/Canvas;)V", "", "getSeparatorBgColor", "()I", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "onDraw", "", "isEnabled", "setHairlineEnabled", "(Z)V", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "resid", "setBackgroundResource", "(I)V", "setBackgroundDrawable", "color", "setBackgroundColor", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "", "alpha", "setAlpha", "(F)V", "Landroid/graphics/Rect;", "clipBounds", "setClipBounds", "(Landroid/graphics/Rect;)V", "clipToOutline", "setClipToOutline", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setDuplicateParentStateEnabled", "elevation", "setElevation", "setEnabled", "length", "setFadingEdgeLength", "horizontalFadingEdgeEnabled", "setHorizontalFadingEdgeEnabled", "verticalFadingEdgeEnabled", "setVerticalFadingEdgeEnabled", "foreground", "setForeground", "setForegroundTintList", "Landroid/view/ViewGroup$LayoutParams;", "params", "setLayoutParams", "(Landroid/view/ViewGroup$LayoutParams;)V", "minHeight", "setMinimumHeight", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setPadding", "(IIII)V", "start", "end", "setPaddingRelative", "Landroid/graphics/Paint;", "njNibPNp", "Lkotlin/Lazy;", "getSeparatorPaint", "()Landroid/graphics/Paint;", "separatorPaint", "vo5p9AUA", "Z", "isHairline", "gmzPK", "I", "hairlineHeightPx", "zYD7SXW6", "blockHeightPx", "xINpNt2d", "viewHeightPx", "fdmP9GD", "hairlineBgColor", "vskcqLTQ", "blockBgColor", "pz7TsV", "separatorBgColor", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmSeparatorV3 extends View {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final int hairlineBgColor;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int hairlineHeightPx;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy separatorPaint;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public int separatorBgColor;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean isHairline;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final int blockBgColor;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int viewHeightPx;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final int blockHeightPx;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmSeparatorV3(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final Paint eLbhX59K() {
        Paint paint = new Paint();
        paint.setStyle(Paint.Style.STROKE);
        return paint;
    }

    private final Paint getSeparatorPaint() {
        return (Paint) this.separatorPaint.getValue();
    }

    public final void aXYSYCVY(Canvas canvas) {
        float f10 = this.viewHeightPx;
        float f11 = f10 / 2;
        this.separatorBgColor = this.isHairline ? this.hairlineBgColor : this.blockBgColor;
        getSeparatorPaint().setColor(this.separatorBgColor);
        getSeparatorPaint().setStrokeWidth(f10);
        canvas.drawLine(0.0f, f11, getMeasuredWidth(), f11, getSeparatorPaint());
    }

    public final int getSeparatorBgColor() {
        return this.separatorBgColor;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        aXYSYCVY(canvas);
        super.onDraw(canvas);
    }

    @Override // android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        this.viewHeightPx = this.isHairline ? this.hairlineHeightPx : this.blockHeightPx;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int i10 = this.viewHeightPx;
        layoutParams.height = i10;
        super.setMinimumHeight(i10);
        setMeasuredDimension(widthMeasureSpec, this.viewHeightPx);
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

    public final void setHairlineEnabled(boolean isEnabled) {
        if (this.isHairline == isEnabled) {
            return;
        }
        this.isHairline = isEnabled;
        requestLayout();
    }

    @Override // android.view.View
    public void setHorizontalFadingEdgeEnabled(boolean horizontalFadingEdgeEnabled) {
        super.setHorizontalFadingEdgeEnabled(false);
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams params) {
        if (params != null) {
            params.height = this.viewHeightPx;
        }
        super.setLayoutParams(params);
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

    public /* synthetic */ PaytmSeparatorV3(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmSeparatorV3(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.separatorPaint = LazyKt.lazy(new Function0() { // from class: dd.SvaBAkIt
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmSeparatorV3.eLbhX59K();
            }
        });
        this.isHairline = true;
        int iAXYSYCVY = W7Cnq5.aXYSYCVY(this, LNd998w.dimen_01);
        this.hairlineHeightPx = iAXYSYCVY;
        int iAXYSYCVY2 = W7Cnq5.aXYSYCVY(this, LNd998w.dimen_12);
        this.blockHeightPx = iAXYSYCVY2;
        this.viewHeightPx = iAXYSYCVY;
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        int iELbhX59K = xbU7b.eLbhX59K(this, AAnYcst.borderNeutralWeak);
        this.hairlineBgColor = iELbhX59K;
        int iELbhX59K2 = xbU7b.eLbhX59K(this, AAnYcst.backgroundOffset2Medium);
        this.blockBgColor = iELbhX59K2;
        this.separatorBgColor = iELbhX59K;
        super.setBackground(null);
        super.setBackgroundTintList(null);
        super.setForeground(null);
        super.setForegroundTintList(null);
        super.setElevation(0.0f);
        super.setVerticalFadingEdgeEnabled(false);
        super.setHorizontalFadingEdgeEnabled(false);
        setPadding(0, 0, 0, 0);
        int[] PaytmSeparator = Bv3FS.PaytmSeparator;
        Intrinsics.checkNotNullExpressionValue(PaytmSeparator, "PaytmSeparator");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmSeparator, 0, 0);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(Bv3FS.PaytmSeparator_isHairline, true);
        this.isHairline = z10;
        iAXYSYCVY = z10 ? iAXYSYCVY : iAXYSYCVY2;
        this.viewHeightPx = iAXYSYCVY;
        super.setMinimumHeight(iAXYSYCVY);
        this.separatorBgColor = this.isHairline ? iELbhX59K : iELbhX59K2;
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.View
    public void setAlpha(float alpha) {
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
    }

    @Override // android.view.View
    public void setElevation(float elevation) {
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
    }
}
