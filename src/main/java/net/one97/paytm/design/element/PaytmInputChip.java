package net.one97.paytm.design.element;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.ColorFilter;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0010H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0018\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u0018\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0017\u001a\u00020\u00102\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0017¢\u0006\u0004\b\u0018\u0010\u001cJ\u0019\u0010\u0018\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u001dJ#\u0010\u0018\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u0018\u0010\u001eJ)\u0010\u0018\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001f\u001a\u00020\u00102\u0006\u0010 \u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0018\u0010!J\u0019\u0010$\u001a\u00020\b2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\b2\u0006\u0010*\u001a\u00020\u0010H\u0016¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020&H\u0016¢\u0006\u0004\b.\u0010)J\u0017\u00101\u001a\u00020\b2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00104\u001a\u00020\b2\u0006\u00103\u001a\u00020\u0010H\u0016¢\u0006\u0004\b4\u0010,J\u0017\u00106\u001a\u00020\b2\u0006\u00105\u001a\u00020\u0010H\u0016¢\u0006\u0004\b6\u0010,J\u0019\u00109\u001a\u00020\b2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010<\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b<\u0010%J\u0017\u0010>\u001a\u00020\b2\u0006\u0010=\u001a\u00020\u0010H\u0016¢\u0006\u0004\b>\u0010,J\u0017\u0010@\u001a\u00020\b2\u0006\u0010?\u001a\u00020/H\u0016¢\u0006\u0004\b@\u00102J\u0017\u0010B\u001a\u00020\b2\u0006\u0010A\u001a\u00020\u0010H\u0016¢\u0006\u0004\bB\u0010,J\u0019\u0010D\u001a\u00020\b2\b\u0010C\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\bD\u0010%J\u0017\u0010F\u001a\u00020\b2\u0006\u0010E\u001a\u00020\u0010H\u0016¢\u0006\u0004\bF\u0010,J\u0017\u0010H\u001a\u00020\b2\u0006\u0010G\u001a\u00020&H\u0016¢\u0006\u0004\bH\u0010)J\u0017\u0010J\u001a\u00020\b2\u0006\u0010I\u001a\u00020&H\u0016¢\u0006\u0004\bJ\u0010)J\u0017\u0010L\u001a\u00020\b2\u0006\u0010K\u001a\u00020\u0010H\u0016¢\u0006\u0004\bL\u0010,J/\u0010Q\u001a\u00020\b2\u0006\u0010M\u001a\u00020\u00102\u0006\u0010N\u001a\u00020\u00102\u0006\u0010O\u001a\u00020\u00102\u0006\u0010P\u001a\u00020\u0010H\u0016¢\u0006\u0004\bQ\u0010RJ/\u0010U\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u00102\u0006\u0010N\u001a\u00020\u00102\u0006\u0010T\u001a\u00020\u00102\u0006\u0010P\u001a\u00020\u0010H\u0016¢\u0006\u0004\bU\u0010RJ\u0017\u0010W\u001a\u00020\b2\u0006\u0010V\u001a\u00020/H\u0016¢\u0006\u0004\bW\u00102J\u000f\u0010X\u001a\u00020\bH\u0016¢\u0006\u0004\bX\u0010\nJ\u000f\u0010Y\u001a\u00020\bH\u0016¢\u0006\u0004\bY\u0010\nJ\u0019\u0010[\u001a\u00020\b2\b\u0010Z\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b[\u0010\u001dJ\u0017\u0010\\\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\\\u0010,J\u0019\u0010]\u001a\u00020\b2\b\u0010Z\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b]\u0010\u001dJ\u001f\u0010_\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u00102\u0006\u0010^\u001a\u00020\u0010H\u0016¢\u0006\u0004\b_\u0010\u0014J\u001f\u0010`\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u00102\u0006\u0010^\u001a\u00020\u0010H\u0016¢\u0006\u0004\b`\u0010\u0014J\u0017\u0010b\u001a\u00020\b2\u0006\u0010a\u001a\u00020&H\u0016¢\u0006\u0004\bb\u0010)J\u0017\u0010d\u001a\u00020\b2\u0006\u0010c\u001a\u00020&H\u0016¢\u0006\u0004\bd\u0010)J\u0015\u0010g\u001a\u00020\b2\u0006\u0010f\u001a\u00020e¢\u0006\u0004\bg\u0010hJ\r\u0010i\u001a\u00020e¢\u0006\u0004\bi\u0010jJ\u0017\u0010l\u001a\u00020\b2\b\u0010k\u001a\u0004\u0018\u00010\"¢\u0006\u0004\bl\u0010%J\r\u0010m\u001a\u00020\u0010¢\u0006\u0004\bm\u0010nJ\u000f\u0010o\u001a\u0004\u0018\u000107¢\u0006\u0004\bo\u0010pJ\r\u0010q\u001a\u00020\u0010¢\u0006\u0004\bq\u0010nJ\u000f\u0010s\u001a\u0004\u0018\u00010r¢\u0006\u0004\bs\u0010tR\u001b\u0010x\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010v\u001a\u0004\bw\u0010nR\u001b\u0010}\u001a\u00020y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010v\u001a\u0004\b{\u0010|R\u001d\u0010\u0081\u0001\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\r\n\u0004\b~\u0010v\u001a\u0005\b\u007f\u0010\u0080\u0001R\u001e\u0010\u0084\u0001\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0082\u0001\u0010v\u001a\u0005\b\u0083\u0001\u0010nR\u001e\u0010\u0087\u0001\u001a\u00020\u00108BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0085\u0001\u0010v\u001a\u0005\b\u0086\u0001\u0010n¨\u0006\u0088\u0001"}, d2 = {"Lnet/one97/paytm/design/element/PaytmInputChip;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "qLLw0g", "()V", "Landroid/widget/ImageView;", "imageView", "setDrawableDisabled", "(Landroid/widget/ImageView;)V", "setDrawableEnabled", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/view/View;", "child", "index", "addView", "(Landroid/view/View;I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", p497q7.SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "", "clickable", "setClickable", "(Z)V", "orientation", "setOrientation", "(I)V", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setEnabled", "", "alpha", "setAlpha", "(F)V", "color", "setBackgroundColor", "resid", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "divider", "setDividerDrawable", "padding", "setDividerPadding", "elevation", "setElevation", "length", "setFadingEdgeLength", "foreground", "setForeground", "gravity", "setGravity", "horizontalFadingEdgeEnabled", "setHorizontalFadingEdgeEnabled", "horizontalScrollBarEnabled", "setHorizontalScrollBarEnabled", "minHeight", "setMinimumHeight", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setPadding", "(IIII)V", "start", "end", "setPaddingRelative", "weightSum", "setWeightSum", "removeAllViews", "removeAllViewsInLayout", SFConstants.VIEW, "removeView", "removeViewAt", "removeViewInLayout", "count", "removeViews", "removeViewsInLayout", "verticalFadingEdgeEnabled", "setVerticalFadingEdgeEnabled", "verticalScrollBarEnabled", "setVerticalScrollBarEnabled", "", "text", "setChipText", "(Ljava/lang/String;)V", "getChipText", "()Ljava/lang/String;", "endIcon", "setChipEndIcon", "getChipEndIconVisibility", "()I", "getChipTextColors", "()Landroid/content/res/ColorStateList;", "getChipEndIconAlpha", "Landroid/graphics/ColorFilter;", "getChipEndIconColorFilter", "()Landroid/graphics/ColorFilter;", "njNibPNp", "Lkotlin/Lazy;", "getChipMinHeight", "chipMinHeight", "Lnet/one97/paytm/design/element/PaytmTextView;", "vo5p9AUA", "getChipTextView", "()Lnet/one97/paytm/design/element/PaytmTextView;", "chipTextView", "gmzPK", "getChipEndIcon", "()Landroid/widget/ImageView;", "chipEndIcon", "zYD7SXW6", "getIconSize", "iconSize", "xINpNt2d", "getIconMarginStart", "iconMarginStart", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmInputChip extends LinearLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy chipEndIcon;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy chipMinHeight;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy chipTextView;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy iconMarginStart;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy iconSize;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmInputChip(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final int dUI84(Context context) {
        return Pc.W7Cnq5.eszJ2B0a(context, Kc.LNd998w.chipMinHeight);
    }

    private final ImageView getChipEndIcon() {
        return (ImageView) this.chipEndIcon.getValue();
    }

    private final int getChipMinHeight() {
        return ((Number) this.chipMinHeight.getValue()).intValue();
    }

    private final PaytmTextView getChipTextView() {
        return (PaytmTextView) this.chipTextView.getValue();
    }

    private final int getIconMarginStart() {
        return ((Number) this.iconMarginStart.getValue()).intValue();
    }

    private final int getIconSize() {
        return ((Number) this.iconSize.getValue()).intValue();
    }

    public static final PaytmTextView oZ7qYn(Context context) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView.setTextColor(fc6oya3h.RFQ3AA8.zDWsfFRp(context, Kc.RFQ3AA8.chip_input_textcolor_selector));
        return paytmTextView;
    }

    public static final ImageView osx7Pl0E(Context context) {
        return new ImageView(context);
    }

    public static final int rjljd6i(Context context) {
        return Pc.W7Cnq5.eszJ2B0a(context, Kc.LNd998w.dimen_08);
    }

    private final void setDrawableDisabled(ImageView imageView) {
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
        imageView.setImageAlpha(128);
    }

    private final void setDrawableEnabled(ImageView imageView) {
        imageView.setColorFilter((ColorFilter) null);
        imageView.setImageAlpha(255);
    }

    public static final int zPJpxWz(Context context) {
        return Pc.W7Cnq5.eszJ2B0a(context, Kc.LNd998w.dimen_16);
    }

    public final int getChipEndIconAlpha() {
        return getChipEndIcon().getImageAlpha();
    }

    public final ColorFilter getChipEndIconColorFilter() {
        return getChipEndIcon().getColorFilter();
    }

    public final int getChipEndIconVisibility() {
        return getChipEndIcon().getVisibility();
    }

    public final String getChipText() {
        return getChipTextView().getText().toString();
    }

    public final ColorStateList getChipTextColors() {
        return getChipTextView().getTextColors();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, getChipMinHeight());
    }

    public final void qLLw0g() {
        ViewGroup.LayoutParams layoutParams = getChipEndIcon().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.height = getIconSize();
        layoutParams2.width = getIconSize();
        layoutParams2.gravity = 16;
        layoutParams2.setMarginStart(getIconMarginStart());
        getChipEndIcon().setLayoutParams(layoutParams2);
        setChipEndIcon(null);
    }

    public final void setChipEndIcon(Drawable endIcon) {
        if (endIcon == null) {
            getChipEndIcon().setVisibility(8);
        } else {
            getChipEndIcon().setImageDrawable(endIcon);
            getChipEndIcon().setVisibility(0);
        }
    }

    public final void setChipText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        getChipTextView().setText(text);
    }

    @Override // android.view.View
    public void setClickable(boolean clickable) {
        super.setClickable(true);
    }

    @Override // android.view.View
    public void setElevation(float elevation) {
        super.setElevation(0.0f);
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        getChipTextView().setEnabled(enabled);
        if (enabled) {
            setDrawableEnabled(getChipEndIcon());
        } else {
            setDrawableDisabled(getChipEndIcon());
        }
        super.setEnabled(enabled);
    }

    @Override // android.view.View
    public void setFadingEdgeLength(int length) {
        super.setFadingEdgeLength(0);
    }

    @Override // android.widget.LinearLayout
    public void setGravity(int gravity) {
        super.setGravity(16);
    }

    @Override // android.view.View
    public void setHorizontalFadingEdgeEnabled(boolean horizontalFadingEdgeEnabled) {
        super.setHorizontalFadingEdgeEnabled(false);
    }

    @Override // android.view.View
    public void setHorizontalScrollBarEnabled(boolean horizontalScrollBarEnabled) {
        super.setHorizontalScrollBarEnabled(false);
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
        super.setMinimumHeight(getChipMinHeight());
    }

    @Override // android.widget.LinearLayout
    public void setOrientation(int orientation) {
        super.setOrientation(0);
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

    @Override // android.view.View
    public void setVerticalScrollBarEnabled(boolean verticalScrollBarEnabled) {
        super.setVerticalScrollBarEnabled(false);
    }

    @Override // android.widget.LinearLayout
    public void setWeightSum(float weightSum) {
        super.setWeightSum(1.0f);
    }

    public /* synthetic */ PaytmInputChip(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmInputChip(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.chipMinHeight = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.O4Wup9pT
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmInputChip.dUI84(context));
            }
        });
        this.chipTextView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.A1EmNsWL
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmInputChip.oZ7qYn(context);
            }
        });
        this.chipEndIcon = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.AWBQ0Hz
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmInputChip.osx7Pl0E(context);
            }
        });
        this.iconSize = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.XVd5q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmInputChip.zPJpxWz(context));
            }
        });
        this.iconMarginStart = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.FgkUs1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmInputChip.rjljd6i(context));
            }
        });
        setClickable(true);
        setMinimumHeight(getChipMinHeight());
        setOrientation(0);
        setGravity(16);
        super.setBackground(fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.N1vNRFSd.paytm_inputchip_selector));
        super.addView(getChipTextView());
        super.addView(getChipEndIcon());
        qLLw0g();
        int[] PaytmInputChip = Kc.Bv3FS.PaytmInputChip;
        Intrinsics.checkNotNullExpressionValue(PaytmInputChip, "PaytmInputChip");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmInputChip, 0, 0);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(Kc.Bv3FS.PaytmInputChip_chipEndIcon);
        if (drawable == null) {
            getChipEndIcon().setVisibility(8);
        } else {
            getChipEndIcon().setImageDrawable(drawable);
            getChipEndIcon().setVisibility(0);
        }
        String string = typedArrayObtainStyledAttributes.getString(Kc.Bv3FS.PaytmInputChip_chipText);
        if (string != null) {
            setChipText(string);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
        super.addView(child, index);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        super.addView(child, index, params);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int index) {
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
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
    public void setBackgroundResource(int resid) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
    }

    @Override // android.widget.LinearLayout
    public void setDividerDrawable(Drawable divider) {
    }

    @Override // android.widget.LinearLayout
    public void setDividerPadding(int padding) {
    }

    @Override // android.view.View
    public void setForeground(Drawable foreground) {
    }

    @Override // android.view.ViewGroup
    public void removeViews(int start, int count) {
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int start, int count) {
    }
}
