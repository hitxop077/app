package net.one97.paytm.design.element;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\u000b2\b\b\u0001\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001f\u0010\rJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\rJ\u0019\u0010$\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b$\u0010%J\u0019\u0010&\u001a\u00020\u000b2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0016¢\u0006\u0004\b&\u0010%J\r\u0010'\u001a\u00020\"¢\u0006\u0004\b'\u0010(J!\u0010,\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010+\u001a\u00020\u0006H\u0017¢\u0006\u0004\b,\u0010-J+\u0010,\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u0010+\u001a\u00020\u00062\b\u0010.\u001a\u0004\u0018\u00010\u000eH\u0017¢\u0006\u0004\b,\u0010/J\u0017\u00102\u001a\u00020\u000b2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u0019\u0010,\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b,\u00104J#\u0010,\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010.\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b,\u00105J)\u0010,\u001a\u00020\u000b2\b\u0010*\u001a\u0004\u0018\u00010)2\u0006\u00106\u001a\u00020\u00062\u0006\u00107\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u00108J\u0019\u0010:\u001a\u00020\u000b2\b\u00109\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b:\u00104J\u000f\u0010;\u001a\u00020\u000bH\u0016¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020\u0006H\u0016¢\u0006\u0004\b=\u0010\rJ\u001f\u0010@\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\u0019J\u0019\u0010A\u001a\u00020\u000b2\b\u00109\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\bA\u00104J\u001f\u0010B\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u00062\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\bB\u0010\u0019J\u0017\u0010D\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\rJ\u0019\u0010G\u001a\u00020\u000b2\b\u0010F\u001a\u0004\u0018\u00010EH\u0016¢\u0006\u0004\bG\u0010HJ\u0017\u0010J\u001a\u00020\u000b2\u0006\u0010I\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010\rJ\u0017\u0010L\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\bL\u0010\rR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010NR\u001b\u0010S\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u001b\u0010V\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010P\u001a\u0004\bU\u0010RR\u001b\u0010[\u001a\u00020W8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bX\u0010P\u001a\u0004\bY\u0010ZR\u001b\u0010`\u001a\u00020\\8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b]\u0010P\u001a\u0004\b^\u0010_R\u0016\u0010c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006d"}, d2 = {"Lnet/one97/paytm/design/element/PaytmHeaderLogo;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "logoResId", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/Integer;)V", "xmlResId", "", "dUI84", "(I)V", "Landroid/view/ViewGroup$LayoutParams;", "layoutParams", "osx7Pl0E", "(Landroid/view/ViewGroup$LayoutParams;)V", "", "hexColor", "oZ7qYn", "(Ljava/lang/String;)V", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setDarkTheme", "(Z)V", "resId", "setLogo", "color", "setBackgroundColor", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "setBackgroundDrawable", "getLogo", "()Landroid/graphics/drawable/Drawable;", "Landroid/view/View;", "child", "index", "addView", "(Landroid/view/View;I)V", "params", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "", "elevation", "setElevation", "(F)V", "(Landroid/view/View;)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", p497q7.SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", SFConstants.VIEW, "removeView", "removeAllViews", "()V", "removeViewAt", "start", "count", "removeViews", "removeViewInLayout", "removeViewsInLayout", "resid", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "minHeight", "setMinimumHeight", "minWidth", "setMinimumWidth", "njNibPNp", "Ljava/lang/Integer;", "vo5p9AUA", "Lkotlin/Lazy;", "getToolbarHeightPx", "()I", "toolbarHeightPx", "gmzPK", "getActionItemsPaddingDefaultPx", "actionItemsPaddingDefaultPx", "Lnet/one97/paytm/design/element/PaytmToolbar;", "zYD7SXW6", "getToolbar", "()Lnet/one97/paytm/design/element/PaytmToolbar;", "toolbar", "Landroid/widget/ImageView;", "xINpNt2d", "getLogoView", "()Landroid/widget/ImageView;", "logoView", "fdmP9GD", "Z", "darkTheme", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmHeaderLogo extends FrameLayout {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public boolean darkTheme;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy actionItemsPaddingDefaultPx;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Integer logoResId;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy toolbarHeightPx;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy logoView;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy toolbar;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmHeaderLogo(Context context) {
        this(context, null, null, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getActionItemsPaddingDefaultPx() {
        return ((Number) this.actionItemsPaddingDefaultPx.getValue()).intValue();
    }

    private final ImageView getLogoView() {
        return (ImageView) this.logoView.getValue();
    }

    private final int getToolbarHeightPx() {
        return ((Number) this.toolbarHeightPx.getValue()).intValue();
    }

    public static final int ivfTYNl(PaytmHeaderLogo paytmHeaderLogo) {
        return Pc.W7Cnq5.aXYSYCVY(paytmHeaderLogo, Kc.LNd998w.header_avatar_actions_padding_end);
    }

    public static final PaytmToolbar qLLw0g(Context context, PaytmHeaderLogo paytmHeaderLogo) {
        PaytmToolbar paytmToolbar = new PaytmToolbar(context, null, 0, 6, null);
        paytmToolbar.setNavigationIconEnabled$design_release(true);
        paytmToolbar.setMaxMenuItems$design_release(1);
        paytmToolbar.setPaddingRelative(paytmToolbar.getPaddingStart(), paytmToolbar.getPaddingTop(), paytmHeaderLogo.getActionItemsPaddingDefaultPx(), paytmToolbar.getPaddingBottom());
        return paytmToolbar;
    }

    public static final ImageView rjljd6i(Context context) {
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = 1;
        return imageView;
    }

    public static final int zPJpxWz(PaytmHeaderLogo paytmHeaderLogo) {
        return Pc.W7Cnq5.aXYSYCVY(paytmHeaderLogo, Kc.LNd998w.header_height_default);
    }

    public final void dUI84(int xmlResId) {
        if (xmlResId > 0) {
            setLogo(xmlResId);
            return;
        }
        Integer num = this.logoResId;
        if (num != null) {
            setLogo(num.intValue());
        } else {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
    }

    public final Drawable getLogo() {
        Drawable drawable = getLogoView().getDrawable();
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        return drawable;
    }

    public final PaytmToolbar getToolbar() {
        return (PaytmToolbar) this.toolbar.getValue();
    }

    public final void oZ7qYn(String hexColor) {
        if (Intrinsics.areEqual(hexColor, "#00000000")) {
            return;
        }
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            osx7Pl0E(layoutParams);
        }
    }

    public final void osx7Pl0E(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams.height != getToolbarHeightPx()) {
            layoutParams.height = getToolbarHeightPx();
        }
        if (getToolbar().getLayoutParams().height != getToolbarHeightPx()) {
            getToolbar().getLayoutParams().height = getToolbarHeightPx();
        }
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
        if (background instanceof ColorDrawable) {
            oZ7qYn(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(((ColorDrawable) background).getColor()));
            super.setBackground(background);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        oZ7qYn(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(color));
        super.setBackgroundColor(color);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
        if (background instanceof ColorDrawable) {
            oZ7qYn(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(((ColorDrawable) background).getColor()));
            super.setBackgroundDrawable(background);
        }
    }

    public final void setDarkTheme(boolean enabled) {
        if (this.darkTheme != enabled) {
            this.darkTheme = enabled;
            getToolbar().setDarkTheme$design_release(enabled);
        }
    }

    public final void setLogo(int resId) {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        getLogoView().setImageResource(resId);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmHeaderLogo(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
    }

    public /* synthetic */ PaytmHeaderLogo(Context context, AttributeSet attributeSet, Integer num, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? null : num);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmHeaderLogo(final Context context, AttributeSet attributeSet, Integer num) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.logoResId = num;
        this.toolbarHeightPx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.MkXy0K3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderLogo.zPJpxWz(this.njNibPNp));
            }
        });
        this.actionItemsPaddingDefaultPx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.B7jyquGm
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderLogo.ivfTYNl(this.njNibPNp));
            }
        });
        this.toolbar = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.IGWlX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderLogo.qLLw0g(context, this);
            }
        });
        this.logoView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.Wl27nX2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderLogo.rjljd6i(context);
            }
        });
        this.darkTheme = true;
        super.setElevation(0.0f);
        super.setMinimumHeight(getToolbarHeightPx());
        super.addView(getToolbar());
        super.addView(getLogoView());
        super.setBackgroundTintList(null);
        int[] PaytmHeaderLogo = Kc.Bv3FS.PaytmHeaderLogo;
        Intrinsics.checkNotNullExpressionValue(PaytmHeaderLogo, "PaytmHeaderLogo");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmHeaderLogo, 0, 0);
        dUI84(typedArrayObtainStyledAttributes.getResourceId(Kc.Bv3FS.PaytmHeaderLogo_logo, -1));
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(Kc.Bv3FS.PaytmHeaderLogo_dark, true);
        this.darkTheme = z10;
        if (!z10) {
            getToolbar().setDarkTheme$design_release(false);
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.background}, 0, 0);
        if (typedArrayObtainStyledAttributes2.getDrawable(0) == null) {
            super.setBackgroundColor(Yc.XbU7b.eszJ2B0a.eLbhX59K(this, Kc.AAnYcst.backgroundNeutralInverse));
        }
        typedArrayObtainStyledAttributes2.recycle();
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

    @Override // android.view.View
    public void setMinimumWidth(int minWidth) {
    }

    @Override // android.view.ViewGroup
    public void removeViews(int start, int count) {
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int start, int count) {
    }
}
