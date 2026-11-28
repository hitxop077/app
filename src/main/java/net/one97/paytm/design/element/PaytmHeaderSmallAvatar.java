package net.one97.paytm.design.element;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.phoenix.provider.ThreatDetectionStatus;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001c\u001a\u00020\u0013¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010#¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\b2\b\b\u0001\u0010'\u001a\u00020\u0013¢\u0006\u0004\b(\u0010\u001eJ\u0017\u0010+\u001a\u00020\b2\b\u0010*\u001a\u0004\u0018\u00010)¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u0013H\u0016¢\u0006\u0004\b.\u0010\u001eJ\u0019\u00100\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b0\u0010&J\u0019\u00101\u001a\u00020\b2\b\u0010/\u001a\u0004\u0018\u00010#H\u0016¢\u0006\u0004\b1\u0010&J\r\u00102\u001a\u00020#¢\u0006\u0004\b2\u00103J!\u00107\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00106\u001a\u00020\u0013H\u0017¢\u0006\u0004\b7\u00108J+\u00107\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u00106\u001a\u00020\u00132\b\u00109\u001a\u0004\u0018\u00010\u000bH\u0017¢\u0006\u0004\b7\u0010:J\u0017\u0010=\u001a\u00020\b2\u0006\u0010<\u001a\u00020;H\u0016¢\u0006\u0004\b=\u0010>J\u0019\u00107\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b7\u0010?J#\u00107\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u0001042\b\u00109\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b7\u0010@J)\u00107\u001a\u00020\b2\b\u00105\u001a\u0004\u0018\u0001042\u0006\u0010A\u001a\u00020\u00132\u0006\u0010B\u001a\u00020\u0013H\u0016¢\u0006\u0004\b7\u0010CJ\u0019\u0010E\u001a\u00020\b2\b\u0010D\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\bE\u0010?J\u000f\u0010F\u001a\u00020\bH\u0016¢\u0006\u0004\bF\u0010\nJ\u0017\u0010G\u001a\u00020\b2\u0006\u00106\u001a\u00020\u0013H\u0016¢\u0006\u0004\bG\u0010\u001eJ\u001f\u0010J\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u0013H\u0016¢\u0006\u0004\bJ\u0010\u0017J\u0019\u0010K\u001a\u00020\b2\b\u0010D\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\bK\u0010?J\u001f\u0010L\u001a\u00020\b2\u0006\u0010H\u001a\u00020\u00132\u0006\u0010I\u001a\u00020\u0013H\u0016¢\u0006\u0004\bL\u0010\u0017J\u0017\u0010N\u001a\u00020\b2\u0006\u0010M\u001a\u00020\u0013H\u0016¢\u0006\u0004\bN\u0010\u001eJ\u0019\u0010Q\u001a\u00020\b2\b\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010T\u001a\u00020\b2\u0006\u0010S\u001a\u00020\u0013H\u0016¢\u0006\u0004\bT\u0010\u001eJ\u0017\u0010V\u001a\u00020\b2\u0006\u0010U\u001a\u00020\u0013H\u0016¢\u0006\u0004\bV\u0010\u001eR\u001b\u0010[\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bY\u0010ZR\u001b\u0010^\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\\\u0010X\u001a\u0004\b]\u0010ZR\u001b\u0010a\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b_\u0010X\u001a\u0004\b`\u0010ZR\u001b\u0010d\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bb\u0010X\u001a\u0004\bc\u0010ZR\u001b\u0010g\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\be\u0010X\u001a\u0004\bf\u0010ZR\u001c\u0010\u001c\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bh\u0010i\u0012\u0004\bj\u0010\nR\u001b\u0010o\u001a\u00020k8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bl\u0010X\u001a\u0004\bm\u0010nR\u001b\u0010t\u001a\u00020p8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010X\u001a\u0004\br\u0010sR\u0016\u0010w\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010v¨\u0006x"}, d2 = {"Lnet/one97/paytm/design/element/PaytmHeaderSmallAvatar;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "uYRSwDm", "()V", "Landroid/view/ViewGroup$LayoutParams;", "layoutParams", "zPJpxWz", "(Landroid/view/ViewGroup$LayoutParams;)V", "", "hexColor", "uTIfLNK0", "(Ljava/lang/String;)V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setDarkTheme", "(Z)V", "avatarPosition", "setAvatarPosition", "(I)V", "Landroid/graphics/Bitmap;", ThreatDetectionStatus.TYPE_BLOCK_MODE, "setAvatarImageFillBitmap", "(Landroid/graphics/Bitmap;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setAvatarImageFillDrawable", "(Landroid/graphics/drawable/Drawable;)V", "resId", "setAvatarImageFillResource", "Landroid/net/Uri;", "uri", "setAvatarImageFillURI", "(Landroid/net/Uri;)V", "color", "setBackgroundColor", "background", "setBackground", "setBackgroundDrawable", "getAvatarContentDrawable", "()Landroid/graphics/drawable/Drawable;", "Landroid/view/View;", "child", "index", "addView", "(Landroid/view/View;I)V", "params", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "", "elevation", "setElevation", "(F)V", "(Landroid/view/View;)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", p497q7.SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", SFConstants.VIEW, "removeView", "removeAllViews", "removeViewAt", "start", "count", "removeViews", "removeViewInLayout", "removeViewsInLayout", "resid", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "minHeight", "setMinimumHeight", "minWidth", "setMinimumWidth", "njNibPNp", "Lkotlin/Lazy;", "getToolbarHeightPx", "()I", "toolbarHeightPx", "vo5p9AUA", "getAvatarPaddingPx", "avatarPaddingPx", "gmzPK", "getToolbarPaddingTopPx", "toolbarPaddingTopPx", "zYD7SXW6", "getActionItemsPaddingDefaultPx", "actionItemsPaddingDefaultPx", "xINpNt2d", "getActionItemsPaddingTrailingPx", "actionItemsPaddingTrailingPx", "fdmP9GD", "I", "getAvatarPosition$annotations", "Lnet/one97/paytm/design/element/PaytmToolbar;", "vskcqLTQ", "getToolbar", "()Lnet/one97/paytm/design/element/PaytmToolbar;", "toolbar", "Lnet/one97/paytm/design/element/PaytmAvatarView;", "pz7TsV", "getAvatarView", "()Lnet/one97/paytm/design/element/PaytmAvatarView;", "avatarView", "dNE3s", "Z", "darkTheme", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmHeaderSmallAvatar extends FrameLayout {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public boolean darkTheme;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public int avatarPosition;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy toolbarPaddingTopPx;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy toolbarHeightPx;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy avatarView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy avatarPaddingPx;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy toolbar;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy actionItemsPaddingTrailingPx;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy actionItemsPaddingDefaultPx;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmHeaderSmallAvatar(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getActionItemsPaddingDefaultPx() {
        return ((Number) this.actionItemsPaddingDefaultPx.getValue()).intValue();
    }

    private final int getActionItemsPaddingTrailingPx() {
        return ((Number) this.actionItemsPaddingTrailingPx.getValue()).intValue();
    }

    private final int getAvatarPaddingPx() {
        return ((Number) this.avatarPaddingPx.getValue()).intValue();
    }

    private final PaytmAvatarView getAvatarView() {
        return (PaytmAvatarView) this.avatarView.getValue();
    }

    private final int getToolbarHeightPx() {
        return ((Number) this.toolbarHeightPx.getValue()).intValue();
    }

    private final int getToolbarPaddingTopPx() {
        return ((Number) this.toolbarPaddingTopPx.getValue()).intValue();
    }

    public static final int mTWLV(PaytmHeaderSmallAvatar paytmHeaderSmallAvatar) {
        return Pc.W7Cnq5.aXYSYCVY(paytmHeaderSmallAvatar, Kc.LNd998w.dimen_04);
    }

    public static final int oZ7qYn(PaytmHeaderSmallAvatar paytmHeaderSmallAvatar) {
        return Pc.W7Cnq5.aXYSYCVY(paytmHeaderSmallAvatar, Kc.LNd998w.header_avatar_actions_padding_end);
    }

    public static final PaytmAvatarView q1ORKN(Context context, PaytmHeaderSmallAvatar paytmHeaderSmallAvatar) {
        PaytmAvatarView paytmAvatarView = new PaytmAvatarView(context, null, 2, null);
        paytmAvatarView.setAvatarStyle(1, 0, 0);
        int avatarPaddingPx = paytmHeaderSmallAvatar.getAvatarPaddingPx();
        paytmAvatarView.setPadding(avatarPaddingPx, avatarPaddingPx, avatarPaddingPx, avatarPaddingPx);
        return paytmAvatarView;
    }

    public static final int qLLw0g(PaytmHeaderSmallAvatar paytmHeaderSmallAvatar) {
        return Pc.W7Cnq5.aXYSYCVY(paytmHeaderSmallAvatar, Kc.LNd998w.dimen_16);
    }

    public static final PaytmToolbar rJCQt16(Context context) {
        return new PaytmToolbar(context, null, 0, 6, null);
    }

    public static final int rjljd6i(PaytmHeaderSmallAvatar paytmHeaderSmallAvatar) {
        return Pc.W7Cnq5.aXYSYCVY(paytmHeaderSmallAvatar, Kc.LNd998w.dimen_64);
    }

    public static final int yxejkub(PaytmHeaderSmallAvatar paytmHeaderSmallAvatar) {
        return Pc.W7Cnq5.aXYSYCVY(paytmHeaderSmallAvatar, Kc.LNd998w.header_avatar_small_height);
    }

    public final Drawable getAvatarContentDrawable() {
        return getAvatarView().getAvatarContentDrawable();
    }

    public final PaytmToolbar getToolbar() {
        return (PaytmToolbar) this.toolbar.getValue();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            zPJpxWz(layoutParams);
        }
    }

    public final void setAvatarImageFillBitmap(Bitmap bm2) {
        getAvatarView().setAvatarImageFillBitmap(bm2);
    }

    public final void setAvatarImageFillDrawable(Drawable drawable) {
        getAvatarView().setAvatarImageFillDrawable(drawable);
    }

    public final void setAvatarImageFillResource(int resId) {
        getAvatarView().setAvatarImageFillResource(resId);
    }

    public final void setAvatarImageFillURI(Uri uri) {
        getAvatarView().setAvatarImageFillURI(uri);
    }

    public final void setAvatarPosition(int avatarPosition) {
        this.avatarPosition = avatarPosition;
        getToolbar().setNavigationIconEnabled$design_release(avatarPosition == 1);
        uYRSwDm();
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
        if (background instanceof ColorDrawable) {
            uTIfLNK0(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(((ColorDrawable) background).getColor()));
            super.setBackground(background);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        uTIfLNK0(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(color));
        super.setBackgroundColor(color);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
        if (background instanceof ColorDrawable) {
            uTIfLNK0(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(((ColorDrawable) background).getColor()));
            super.setBackgroundDrawable(background);
        }
    }

    public final void setDarkTheme(boolean enabled) {
        if (this.darkTheme != enabled) {
            this.darkTheme = enabled;
            getToolbar().setDarkTheme$design_release(enabled);
        }
    }

    public final void uTIfLNK0(String hexColor) {
        if (Intrinsics.areEqual(hexColor, "#00000000")) {
            return;
        }
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
    }

    public final void uYRSwDm() {
        Pair pair = this.avatarPosition == 0 ? new Pair(8388611, Integer.valueOf(getActionItemsPaddingDefaultPx())) : new Pair(8388613, Integer.valueOf(getActionItemsPaddingTrailingPx()));
        int iIntValue = ((Number) pair.component1()).intValue();
        int iIntValue2 = ((Number) pair.component2()).intValue();
        ViewGroup.LayoutParams layoutParams = getAvatarView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams) layoutParams).gravity = iIntValue | 16;
        getToolbar().setPaddingRelative(0, getToolbarPaddingTopPx(), iIntValue2, 0);
    }

    public final void zPJpxWz(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams.height != getToolbarHeightPx()) {
            layoutParams.height = getToolbarHeightPx();
        }
        if (getToolbar().getLayoutParams().height != getToolbarHeightPx()) {
            getToolbar().getLayoutParams().height = getToolbarHeightPx();
        }
    }

    public /* synthetic */ PaytmHeaderSmallAvatar(Context context, AttributeSet attributeSet, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmHeaderSmallAvatar(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.toolbarHeightPx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.PxxW8Q1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderSmallAvatar.yxejkub(this.njNibPNp));
            }
        });
        this.avatarPaddingPx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.KPH7ZX6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderSmallAvatar.qLLw0g(this.njNibPNp));
            }
        });
        this.toolbarPaddingTopPx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.S9Hj6Bxi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderSmallAvatar.mTWLV(this.njNibPNp));
            }
        });
        this.actionItemsPaddingDefaultPx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.KeEzd6Yp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderSmallAvatar.oZ7qYn(this.njNibPNp));
            }
        });
        this.actionItemsPaddingTrailingPx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.SvaBAkIt
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderSmallAvatar.rjljd6i(this.njNibPNp));
            }
        });
        this.toolbar = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.JnxaAci
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderSmallAvatar.rJCQt16(context);
            }
        });
        this.avatarView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.DfHk7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderSmallAvatar.q1ORKN(context, this);
            }
        });
        this.darkTheme = true;
        super.setElevation(0.0f);
        super.setMinimumHeight(getToolbarHeightPx());
        super.addView(getToolbar());
        super.addView(getAvatarView());
        int[] PaytmHeaderSmallAvatar = Kc.Bv3FS.PaytmHeaderSmallAvatar;
        Intrinsics.checkNotNullExpressionValue(PaytmHeaderSmallAvatar, "PaytmHeaderSmallAvatar");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmHeaderSmallAvatar, 0, 0);
        int i10 = typedArrayObtainStyledAttributes.getInt(Kc.Bv3FS.PaytmHeaderSmallAvatar_avatarPosition, 0);
        this.avatarPosition = i10;
        setAvatarPosition(i10);
        getAvatarView().setAvatarImageFillDrawable(typedArrayObtainStyledAttributes.getDrawable(Kc.Bv3FS.PaytmHeaderSmallAvatar_avatarImageFillSrc));
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(Kc.Bv3FS.PaytmHeaderSmallAvatar_dark, true);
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

    private static /* synthetic */ void getAvatarPosition$annotations() {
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
