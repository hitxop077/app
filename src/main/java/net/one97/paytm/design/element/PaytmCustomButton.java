package net.one97.paytm.design.element;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.airbnb.lottie.LottieAnimationView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.ItemViewHolderFactory;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b-\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b9\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0011J\u001f\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010!\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"J?\u0010(\u001a\u00020\u000b2\b\b\u0002\u0010#\u001a\u00020\u00142\b\b\u0002\u0010$\u001a\u00020\u00142\b\b\u0002\u0010%\u001a\u00020\u00162\b\b\u0002\u0010&\u001a\u00020\u00062\b\b\u0002\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u000b2\b\b\u0001\u0010*\u001a\u00020\u0014¢\u0006\u0004\b+\u0010,J\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010-\u001a\u00020\u0016H\u0016¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\u0014¢\u0006\u0004\b0\u00101J\r\u00102\u001a\u00020\u0014¢\u0006\u0004\b2\u00101J\u000f\u00103\u001a\u0004\u0018\u00010\u001f¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\u000e¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u0014H\u0016¢\u0006\u0004\b8\u0010,J\u0019\u0010:\u001a\u00020\u000b2\b\u00109\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b:\u0010\u001dJ\u0017\u0010<\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020\u001fH\u0016¢\u0006\u0004\b<\u0010=J\u0017\u0010?\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020\u0014H\u0016¢\u0006\u0004\b?\u0010,J\u0017\u0010A\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u0014H\u0016¢\u0006\u0004\bA\u0010,J\u0017\u0010C\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\u0014H\u0016¢\u0006\u0004\bC\u0010,J/\u0010H\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0006\u0010F\u001a\u00020\u00142\u0006\u0010G\u001a\u00020\u0014H\u0016¢\u0006\u0004\bH\u0010IJ/\u0010L\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u00142\u0006\u0010E\u001a\u00020\u00142\u0006\u0010K\u001a\u00020\u00142\u0006\u0010G\u001a\u00020\u0014H\u0016¢\u0006\u0004\bL\u0010IJ!\u0010P\u001a\u00020\u000b2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020\u0014H\u0017¢\u0006\u0004\bP\u0010QJ+\u0010P\u001a\u00020\u000b2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010O\u001a\u00020\u00142\b\u0010S\u001a\u0004\u0018\u00010RH\u0017¢\u0006\u0004\bP\u0010TJ\u0017\u0010W\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020UH\u0016¢\u0006\u0004\bW\u0010XJ\u0019\u0010P\u001a\u00020\u000b2\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bP\u0010YJ#\u0010P\u001a\u00020\u000b2\b\u0010N\u001a\u0004\u0018\u00010M2\b\u0010S\u001a\u0004\u0018\u00010RH\u0016¢\u0006\u0004\bP\u0010ZJ)\u0010P\u001a\u00020\u000b2\b\u0010N\u001a\u0004\u0018\u00010M2\u0006\u0010[\u001a\u00020\u00142\u0006\u0010\\\u001a\u00020\u0014H\u0016¢\u0006\u0004\bP\u0010]J\u0019\u0010_\u001a\u00020\u000b2\b\u0010^\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\b_\u0010YJ\u000f\u0010`\u001a\u00020\u000bH\u0016¢\u0006\u0004\b`\u0010\rJ\u0017\u0010a\u001a\u00020\u000b2\u0006\u0010O\u001a\u00020\u0014H\u0016¢\u0006\u0004\ba\u0010,J\u001f\u0010c\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u00142\u0006\u0010b\u001a\u00020\u0014H\u0016¢\u0006\u0004\bc\u0010dJ\u0019\u0010e\u001a\u00020\u000b2\b\u0010^\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\be\u0010YJ\u001f\u0010f\u001a\u00020\u000b2\u0006\u0010J\u001a\u00020\u00142\u0006\u0010b\u001a\u00020\u0014H\u0016¢\u0006\u0004\bf\u0010dJ\u0017\u0010h\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020\u0014H\u0016¢\u0006\u0004\bh\u0010,J\u0017\u0010j\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020UH\u0016¢\u0006\u0004\bj\u0010XR\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bk\u0010lR\u0016\u0010\b\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010lR\u001c\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bn\u0010o\u0012\u0004\bp\u0010\rR\u0016\u0010-\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010u\u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u0016\u0010w\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bv\u0010lR\u001c\u0010\u001e\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bx\u0010o\u0012\u0004\by\u0010\rR\u001b\u0010}\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u00101R\u001c\u0010\u0080\u0001\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b~\u0010{\u001a\u0004\b\u007f\u00101R\u001e\u0010\u0083\u0001\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010{\u001a\u0005\b\u0082\u0001\u00101R\u001e\u0010\u0086\u0001\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010{\u001a\u0005\b\u0085\u0001\u00101R\u0016\u0010\u0088\u0001\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0087\u0001\u0010oR\u0016\u0010\u008a\u0001\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0089\u0001\u0010oR\u001d\u0010\u000f\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u008b\u0001\u0010{\u001a\u0005\b\u008c\u0001\u00106R\u001d\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010{\u001a\u0005\b\u008e\u0001\u00106R \u0010\u0093\u0001\u001a\u00030\u008f\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0090\u0001\u0010{\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001R\u0018\u0010\u0095\u0001\u001a\u0004\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0094\u0001\u0010tR\u0018\u0010\u0097\u0001\u001a\u0004\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0096\u0001\u0010tR\u0018\u0010\u0099\u0001\u001a\u0004\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0098\u0001\u0010tR\u0018\u0010\u009b\u0001\u001a\u0004\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010tR\u0018\u0010\u009d\u0001\u001a\u0004\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010tR\u0018\u0010\u009f\u0001\u001a\u0004\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010tR\u0018\u0010¡\u0001\u001a\u0004\u0018\u00010\u001f8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0001\u0010tR \u0010¦\u0001\u001a\u00030¢\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b£\u0001\u0010{\u001a\u0006\b¤\u0001\u0010¥\u0001R \u0010«\u0001\u001a\u00030§\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¨\u0001\u0010{\u001a\u0006\b©\u0001\u0010ª\u0001R \u0010®\u0001\u001a\u00030§\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¬\u0001\u0010{\u001a\u0006\b\u00ad\u0001\u0010ª\u0001¨\u0006¯\u0001"}, d2 = {"Lnet/one97/paytm/design/element/PaytmCustomButton;", "Landroid/widget/RelativeLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "title", "subtitle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/String;Ljava/lang/String;)V", "", "rtsRj", "()V", "Lnet/one97/paytm/design/element/PaytmTextView;", "titleTextView", "q1ORKN", "(Lnet/one97/paytm/design/element/PaytmTextView;)V", "subtitleTextView", "qLLw0g", "", "emphasis", "", "isEnabled", "oyaOvpOs", "(IZ)V", "Landroid/content/res/ColorStateList;", "textColorState", "setTextColor", "(Landroid/content/res/ColorStateList;)V", "iconPosition", "Landroid/graphics/drawable/Drawable;", "iconResource", "n84TFkA9", "(ILandroid/graphics/drawable/Drawable;)V", "newEmphasis", "newIconPosition", "newEnabledState", "newTitle", "newSubtitle", "setButtonStyle", "(IIZLjava/lang/String;Ljava/lang/String;)V", "iconResourceId", "setIconResource", "(I)V", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setEnabled", "(Z)V", "getEmphasis", "()I", "getIconPosition", "getIconDrawable", "()Landroid/graphics/drawable/Drawable;", "getTitleText", "()Lnet/one97/paytm/design/element/PaytmTextView;", "gravity", "setGravity", "tintList", "setBackgroundTintList", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "color", "setBackgroundColor", "minWidth", "setMinimumWidth", "minHeight", "setMinimumHeight", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setPadding", "(IIII)V", "start", "end", "setPaddingRelative", "Landroid/view/View;", "child", "index", "addView", "(Landroid/view/View;I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "", "elevation", "setElevation", "(F)V", "(Landroid/view/View;)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", p497q7.SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", SFConstants.VIEW, "removeView", "removeAllViews", "removeViewAt", "count", "removeViews", "(II)V", "removeViewInLayout", "removeViewsInLayout", "resid", "setBackgroundResource", "alpha", "setAlpha", "njNibPNp", "Ljava/lang/String;", "vo5p9AUA", "gmzPK", "I", "getEmphasis$annotations", "zYD7SXW6", "Z", "xINpNt2d", "Landroid/graphics/drawable/Drawable;", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "fdmP9GD", "loaderFile", "vskcqLTQ", "getIconPosition$annotations", "pz7TsV", "Lkotlin/Lazy;", "getLargeIconPadding", "largeIconPadding", "dNE3s", "getLargeIconSize", "largeIconSize", "i2VlO", "getLargeSizeMinHeight", "largeSizeMinHeight", "zigsCJW", "getPaddingHorizontal", "paddingHorizontal", "ca3iT", "textAppearanceTitle4SemiBold", "bBHqyf", "textAppearanceCaptionRegular", "xnFvJEz", "getTitleTextView", "cOkM2", "getSubtitleTextView", "Lcom/airbnb/lottie/LottieAnimationView;", "sRtu3PUY", "getLottieAnimationView", "()Lcom/airbnb/lottie/LottieAnimationView;", "lottieAnimationView", "ytgMq", "backgroundBorder", "lw3QOa", "backgroundBorderDisabled", "qLTwSRg", "backgroundDrawable", "kEFka3", "backgroundDrawableDisabled", "nhkrxQ", "backgroundDrawableLowEmphasis", "gzG2nSGx", "backgroundRippleDark", "aunfN", "backgroundRippleLight", "Landroid/widget/ImageView;", "lxTJQA", "getTitleIcon", "()Landroid/widget/ImageView;", "titleIcon", "Landroid/widget/LinearLayout;", "c7YX1WU9", "getTitleView", "()Landroid/widget/LinearLayout;", "titleView", "unpHX", "getContainerLayout", "containerLayout", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmCustomButton extends RelativeLayout {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public final Drawable backgroundRippleLight;

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final int textAppearanceCaptionRegular;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final Lazy titleView;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lazy subtitleTextView;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final int textAppearanceTitle4SemiBold;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy largeIconSize;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String loaderFile;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int emphasis;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public final Drawable backgroundRippleDark;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy largeSizeMinHeight;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public final Drawable backgroundDrawableDisabled;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Drawable backgroundBorderDisabled;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public final Lazy titleIcon;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public final Drawable backgroundDrawableLowEmphasis;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy largeIconPadding;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public final Drawable backgroundDrawable;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy lottieAnimationView;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy containerLayout;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public String subtitle;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int iconPosition;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Drawable icon;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy titleTextView;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Drawable backgroundBorder;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public boolean enabled;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy paddingHorizontal;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmCustomButton(Context context) {
        this(context, null, null, null, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final PaytmTextView bsO5Vo(Context context, PaytmCustomButton paytmCustomButton) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmCustomButton.qLLw0g(paytmTextView);
        return paytmTextView;
    }

    public static final PaytmTextView c1pvtY(Context context, PaytmCustomButton paytmCustomButton) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmCustomButton.q1ORKN(paytmTextView);
        return paytmTextView;
    }

    public static final LinearLayout eImdmIyv(Context context, PaytmCustomButton paytmCustomButton) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        linearLayout.setMinimumHeight(paytmCustomButton.getLargeIconSize());
        return linearLayout;
    }

    private final LinearLayout getContainerLayout() {
        return (LinearLayout) this.containerLayout.getValue();
    }

    private final int getLargeIconPadding() {
        return ((Number) this.largeIconPadding.getValue()).intValue();
    }

    private final int getLargeIconSize() {
        return ((Number) this.largeIconSize.getValue()).intValue();
    }

    private final int getLargeSizeMinHeight() {
        return ((Number) this.largeSizeMinHeight.getValue()).intValue();
    }

    private final LottieAnimationView getLottieAnimationView() {
        return (LottieAnimationView) this.lottieAnimationView.getValue();
    }

    private final int getPaddingHorizontal() {
        return ((Number) this.paddingHorizontal.getValue()).intValue();
    }

    private final PaytmTextView getSubtitleTextView() {
        return (PaytmTextView) this.subtitleTextView.getValue();
    }

    private final ImageView getTitleIcon() {
        return (ImageView) this.titleIcon.getValue();
    }

    private final PaytmTextView getTitleTextView() {
        return (PaytmTextView) this.titleTextView.getValue();
    }

    private final LinearLayout getTitleView() {
        return (LinearLayout) this.titleView.getValue();
    }

    public static final int jAM6dcNA(PaytmCustomButton paytmCustomButton) {
        return Yc.N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmCustomButton, Kc.AAnYcst.customBtnHorizontalPadding);
    }

    public static final int mTWLV(PaytmCustomButton paytmCustomButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmCustomButton, Kc.LNd998w.btn_large_min_height);
    }

    public static final LottieAnimationView rJCQt16(Context context, PaytmCustomButton paytmCustomButton) {
        LottieAnimationView lottieAnimationView = new LottieAnimationView(context);
        lottieAnimationView.setLayoutParams(new RelativeLayout.LayoutParams(-1, paytmCustomButton.getLargeSizeMinHeight()));
        lottieAnimationView.setRepeatCount(-1);
        lottieAnimationView.setVisibility(8);
        return lottieAnimationView;
    }

    public static final ImageView sMxPLer(Context context, PaytmCustomButton paytmCustomButton) {
        ImageView imageView = new ImageView(context);
        imageView.setLayoutParams(new LinearLayout.LayoutParams(paytmCustomButton.getLargeIconSize(), paytmCustomButton.getLargeIconSize()));
        imageView.setVisibility(0);
        paytmCustomButton.setGravity(16);
        return imageView;
    }

    public static /* synthetic */ void setButtonStyle$default(PaytmCustomButton paytmCustomButton, int i10, int i11, boolean z10, String str, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i10 = paytmCustomButton.emphasis;
        }
        if ((i12 & 2) != 0) {
            i11 = paytmCustomButton.iconPosition;
        }
        if ((i12 & 4) != 0) {
            z10 = paytmCustomButton.enabled;
        }
        if ((i12 & 8) != 0) {
            str = paytmCustomButton.title;
        }
        if ((i12 & 16) != 0) {
            str2 = paytmCustomButton.subtitle;
        }
        String str3 = str2;
        boolean z11 = z10;
        int i13 = i10;
        paytmCustomButton.setButtonStyle(i13, i11, z11, str, str3);
    }

    private final void setTextColor(ColorStateList textColorState) {
        getTitleTextView().setText(this.title);
        getSubtitleTextView().setText(this.subtitle);
        getTitleTextView().setTextColor(textColorState);
        getSubtitleTextView().setTextColor(textColorState);
        getTitleIcon().setImageTintList(textColorState);
    }

    public static final LinearLayout uTIfLNK0(Context context, PaytmCustomButton paytmCustomButton) {
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        linearLayout.setClickable(true);
        linearLayout.setFocusable(true);
        linearLayout.addView(paytmCustomButton.getTitleView());
        linearLayout.addView(paytmCustomButton.getSubtitleTextView());
        return linearLayout;
    }

    public static final int uYRSwDm(PaytmCustomButton paytmCustomButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmCustomButton, Kc.LNd998w.btn_large_icon_padding);
    }

    public static final int yxejkub(PaytmCustomButton paytmCustomButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmCustomButton, Kc.LNd998w.btn_large_icon_size);
    }

    public final int getEmphasis() {
        return this.emphasis;
    }

    /* JADX INFO: renamed from: getIconDrawable, reason: from getter */
    public final Drawable getIcon() {
        return this.icon;
    }

    public final int getIconPosition() {
        return this.iconPosition;
    }

    public final PaytmTextView getTitleText() {
        return getTitleTextView();
    }

    public final void n84TFkA9(int iconPosition, Drawable iconResource) {
        if (iconPosition == 0) {
            LinearLayout titleView = getTitleView();
            titleView.removeAllViews();
            if (iconResource != null) {
                ViewGroup.LayoutParams layoutParams = getTitleIcon().getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.setMarginEnd(getLargeIconPadding());
                layoutParams2.setMarginStart(0);
                getTitleIcon().setLayoutParams(layoutParams2);
                getTitleIcon().setImageDrawable(iconResource);
                titleView.addView(getTitleIcon());
            }
            titleView.addView(getTitleTextView());
            return;
        }
        if (iconPosition != 1) {
            if (iconPosition != 2) {
                return;
            }
            LinearLayout titleView2 = getTitleView();
            titleView2.removeAllViews();
            titleView2.addView(getTitleTextView());
            return;
        }
        LinearLayout titleView3 = getTitleView();
        titleView3.removeAllViews();
        titleView3.addView(getTitleTextView());
        if (iconResource != null) {
            ViewGroup.LayoutParams layoutParams3 = getTitleIcon().getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
            layoutParams4.setMarginStart(getLargeIconPadding());
            layoutParams4.setMarginEnd(0);
            getTitleIcon().setLayoutParams(layoutParams4);
            getTitleIcon().setImageDrawable(iconResource);
            titleView3.addView(getTitleIcon());
        }
    }

    public final void oyaOvpOs(int emphasis, boolean isEnabled) {
        Drawable drawable;
        int i10;
        Drawable drawable2;
        Drawable drawable3 = this.backgroundDrawableLowEmphasis;
        if (emphasis == 0) {
            drawable2 = isEnabled ? this.backgroundDrawable : this.backgroundDrawableDisabled;
            i10 = isEnabled ? Kc.AAnYcst.textUniversalStrong : Kc.AAnYcst.textNeutralWeak;
            drawable = isEnabled ? this.backgroundRippleLight : null;
            this.loaderFile = "paytm_loader_inverse.lottie";
            getLottieAnimationView().pauseAnimation();
            getLottieAnimationView().setAnimation(this.loaderFile);
        } else {
            if (emphasis == 1) {
                drawable3 = isEnabled ? this.backgroundBorder : this.backgroundBorderDisabled;
            }
            int i11 = isEnabled ? Kc.AAnYcst.textPrimaryStrong : Kc.AAnYcst.textNeutralWeak;
            drawable = isEnabled ? this.backgroundRippleDark : null;
            this.loaderFile = "paytm_loader_brand.lottie";
            getLottieAnimationView().pauseAnimation();
            getLottieAnimationView().setAnimation(this.loaderFile);
            Drawable drawable4 = drawable3;
            i10 = i11;
            drawable2 = drawable4;
        }
        getLottieAnimationView().playAnimation();
        super.setBackground(drawable2);
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(this, i10));
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        setTextColor(colorStateListValueOf);
        getContainerLayout().setBackground(drawable);
    }

    public final void q1ORKN(PaytmTextView titleTextView) {
        titleTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2, 1.0f));
        Context context = titleTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        titleTextView.setTextAppearance(context, this.textAppearanceTitle4SemiBold);
        titleTextView.setTextColor(ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(titleTextView, Kc.AAnYcst.textUniversalStrong)));
        titleTextView.setText(this.title);
        titleTextView.setGravity(16);
        titleTextView.setMaxLines(1);
        titleTextView.setEllipsize(TextUtils.TruncateAt.END);
        titleTextView.setIncludeFontPadding(false);
    }

    public final void qLLw0g(PaytmTextView subtitleTextView) {
        subtitleTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        Context context = subtitleTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        subtitleTextView.setTextAppearance(context, this.textAppearanceCaptionRegular);
        subtitleTextView.setTextColor(ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(subtitleTextView, Kc.AAnYcst.textUniversalStrong)));
        subtitleTextView.setText(this.subtitle);
        subtitleTextView.setMaxLines(1);
        subtitleTextView.setEllipsize(TextUtils.TruncateAt.END);
        subtitleTextView.setIncludeFontPadding(false);
    }

    public final void rtsRj() {
        this.enabled = isEnabled();
        super.setMinimumHeight(getLargeSizeMinHeight());
        super.setBackground(this.backgroundDrawable);
        super.setBackgroundTintList(null);
        super.setPadding(getPaddingHorizontal(), 0, getPaddingHorizontal(), 0);
        super.setElevation(0.0f);
        setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
        setGravity(17);
        setElevation(0.0f);
        setStateListAnimator(null);
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
        Intrinsics.checkNotNullParameter(background, "background");
    }

    public final void setButtonStyle(int newEmphasis, int newIconPosition, boolean newEnabledState, String newTitle, String newSubtitle) {
        Intrinsics.checkNotNullParameter(newTitle, "newTitle");
        Intrinsics.checkNotNullParameter(newSubtitle, "newSubtitle");
        this.emphasis = newEmphasis;
        this.iconPosition = newIconPosition;
        this.enabled = newEnabledState;
        this.title = newTitle;
        this.subtitle = newSubtitle;
        if (!newEnabledState && getLottieAnimationView().getVisibility() == 0) {
            throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("PaytmCustomButton cannot show loader with disabled state.");
        }
        oyaOvpOs(this.emphasis, this.enabled);
        n84TFkA9(this.iconPosition, this.icon);
        requestLayout();
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        setButtonStyle$default(this, this.emphasis, this.iconPosition, enabled, null, null, 24, null);
    }

    @Override // android.widget.RelativeLayout
    public void setGravity(int gravity) {
        super.setGravity(17);
    }

    public final void setIconResource(int iconResourceId) {
        if (getLottieAnimationView().getVisibility() == 0) {
            throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("PaytmCustomButton cannot show icon with loader state.");
        }
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), iconResourceId);
        this.icon = drawableOsx7Pl0E;
        n84TFkA9(this.iconPosition, drawableOsx7Pl0E);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmCustomButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, null, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
    }

    public /* synthetic */ PaytmCustomButton(Context context, AttributeSet attributeSet, String str, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? "Label" : str, (i10 & 8) != 0 ? "Subtitle or Secondary Text" : str2);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmCustomButton(final Context context, AttributeSet attributeSet, String title, String subtitle) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subtitle, "subtitle");
        this.title = title;
        this.subtitle = subtitle;
        this.enabled = true;
        this.loaderFile = "paytm_loader_brand.lottie";
        this.iconPosition = 2;
        this.largeIconPadding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.ROakya
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmCustomButton.uYRSwDm(this.njNibPNp));
            }
        });
        this.largeIconSize = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.CPitRVD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmCustomButton.yxejkub(this.njNibPNp));
            }
        });
        this.largeSizeMinHeight = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.BcXKTU
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmCustomButton.mTWLV(this.njNibPNp));
            }
        });
        this.paddingHorizontal = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.AjKBk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmCustomButton.jAM6dcNA(this.njNibPNp));
            }
        });
        Yc.N1vNRFSd n1vNRFSd = Yc.N1vNRFSd.eszJ2B0a;
        this.textAppearanceTitle4SemiBold = n1vNRFSd.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceTitle4SemiBold);
        this.textAppearanceCaptionRegular = n1vNRFSd.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceCaptionRegular);
        this.titleTextView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.Wg91SLQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmCustomButton.c1pvtY(context, this);
            }
        });
        this.subtitleTextView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.ZIAa4n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmCustomButton.bsO5Vo(context, this);
            }
        });
        this.lottieAnimationView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.FjjWA4N
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmCustomButton.rJCQt16(context, this);
            }
        });
        this.backgroundBorder = fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.N1vNRFSd.button_border_background);
        this.backgroundBorderDisabled = fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.N1vNRFSd.button_border_background_disabled);
        this.backgroundDrawable = fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.N1vNRFSd.button_background);
        this.backgroundDrawableDisabled = fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.N1vNRFSd.button_background_disabled);
        this.backgroundDrawableLowEmphasis = fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.N1vNRFSd.button_background_low_emphasis);
        this.backgroundRippleDark = fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.N1vNRFSd.button_ripple_effect_dark);
        this.backgroundRippleLight = fc6oya3h.RFQ3AA8.osx7Pl0E(context, Kc.N1vNRFSd.button_ripple_effect_light);
        this.titleIcon = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.Ctz0A
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmCustomButton.sMxPLer(context, this);
            }
        });
        this.titleView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.OhhnIqrf
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmCustomButton.eImdmIyv(context, this);
            }
        });
        this.containerLayout = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.MCUSO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmCustomButton.uTIfLNK0(context, this);
            }
        });
        rtsRj();
        super.addView(getContainerLayout());
        super.addView(getLottieAnimationView());
        int[] PaytmCustomButton = Kc.Bv3FS.PaytmCustomButton;
        Intrinsics.checkNotNullExpressionValue(PaytmCustomButton, "PaytmCustomButton");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmCustomButton, 0, 0);
        this.icon = typedArrayObtainStyledAttributes.getDrawable(Kc.Bv3FS.PaytmCustomButton_iconResource);
        int i10 = typedArrayObtainStyledAttributes.getInt(Kc.Bv3FS.PaytmCustomButton_buttonEmphasis, 0);
        int i11 = typedArrayObtainStyledAttributes.getInt(Kc.Bv3FS.PaytmCustomButton_buttonIconPosition, 2);
        boolean zIsEnabled = isEnabled();
        String string = typedArrayObtainStyledAttributes.getString(Kc.Bv3FS.PaytmCustomButton_title);
        String str = string == null ? this.title : string;
        String string2 = typedArrayObtainStyledAttributes.getString(Kc.Bv3FS.PaytmCustomButton_subtitle);
        setButtonStyle(i10, i11, zIsEnabled, str, string2 == null ? this.subtitle : string2);
        typedArrayObtainStyledAttributes.recycle();
    }

    private static /* synthetic */ void getEmphasis$annotations() {
    }

    private static /* synthetic */ void getIconPosition$annotations() {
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
    public void setAlpha(float alpha) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tintList) {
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

    @Override // android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
    }

    @Override // android.view.View
    public void setPaddingRelative(int start, int top, int end, int bottom) {
    }
}
