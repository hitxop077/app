package net.one97.paytm.design.element;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b/\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0017\u0010\u0015J\u0017\u0010\u001a\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001c\u0010\u000eJ\u0017\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001e\u0010\fJ\u0015\u0010 \u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010\fJ\u0017\u0010!\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b!\u0010\fJ\u0017\u0010$\u001a\u00020\n2\b\u0010#\u001a\u0004\u0018\u00010\"¢\u0006\u0004\b$\u0010%J\u0015\u0010&\u001a\u00020\n2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b&\u0010\u001bJ\u001f\u0010)\u001a\u00020\n2\u0006\u0010'\u001a\u00020\"2\u0006\u0010(\u001a\u00020\"H\u0014¢\u0006\u0004\b)\u0010*J\u0017\u0010-\u001a\u00020\n2\b\u0010,\u001a\u0004\u0018\u00010+¢\u0006\u0004\b-\u0010.J\u0017\u00101\u001a\u00020\n2\b\u00100\u001a\u0004\u0018\u00010/¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\n2\b\b\u0001\u0010#\u001a\u00020\"¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\n2\b\u00106\u001a\u0004\u0018\u000105¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020\"H\u0016¢\u0006\u0004\b:\u00104J\u0019\u0010<\u001a\u00020\n2\b\u0010;\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b<\u00102J\u0019\u0010=\u001a\u00020\n2\b\u0010;\u001a\u0004\u0018\u00010/H\u0016¢\u0006\u0004\b=\u00102J\r\u0010>\u001a\u00020/¢\u0006\u0004\b>\u0010?J\u000f\u0010@\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\bB\u0010AJ\u000f\u0010C\u001a\u0004\u0018\u00010/¢\u0006\u0004\bC\u0010?J!\u0010G\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010F\u001a\u00020\"H\u0017¢\u0006\u0004\bG\u0010HJ+\u0010G\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010F\u001a\u00020\"2\b\u0010J\u001a\u0004\u0018\u00010IH\u0017¢\u0006\u0004\bG\u0010KJ\u0017\u0010N\u001a\u00020\n2\u0006\u0010M\u001a\u00020LH\u0016¢\u0006\u0004\bN\u0010OJ\u0019\u0010G\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bG\u0010PJ#\u0010G\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010J\u001a\u0004\u0018\u00010IH\u0016¢\u0006\u0004\bG\u0010QJ)\u0010G\u001a\u00020\n2\b\u0010E\u001a\u0004\u0018\u00010D2\u0006\u0010R\u001a\u00020\"2\u0006\u0010S\u001a\u00020\"H\u0016¢\u0006\u0004\bG\u0010TJ\u0019\u0010V\u001a\u00020\n2\b\u0010U\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bV\u0010PJ\u000f\u0010W\u001a\u00020\nH\u0016¢\u0006\u0004\bW\u0010\u000eJ\u0017\u0010X\u001a\u00020\n2\u0006\u0010F\u001a\u00020\"H\u0016¢\u0006\u0004\bX\u00104J\u001f\u0010[\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\"2\u0006\u0010Z\u001a\u00020\"H\u0016¢\u0006\u0004\b[\u0010*J\u0019\u0010\\\u001a\u00020\n2\b\u0010U\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\b\\\u0010PJ\u001f\u0010]\u001a\u00020\n2\u0006\u0010Y\u001a\u00020\"2\u0006\u0010Z\u001a\u00020\"H\u0016¢\u0006\u0004\b]\u0010*J\u0017\u0010_\u001a\u00020\n2\u0006\u0010^\u001a\u00020\"H\u0016¢\u0006\u0004\b_\u00104J\u0019\u0010b\u001a\u00020\n2\b\u0010a\u001a\u0004\u0018\u00010`H\u0016¢\u0006\u0004\bb\u0010cJ\u0017\u0010e\u001a\u00020\n2\u0006\u0010d\u001a\u00020\"H\u0016¢\u0006\u0004\be\u00104J\u0017\u0010g\u001a\u00020\n2\u0006\u0010f\u001a\u00020\"H\u0016¢\u0006\u0004\bg\u00104R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bh\u0010iR\u001b\u0010n\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u001b\u0010q\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010k\u001a\u0004\bp\u0010mR\u001b\u0010t\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010k\u001a\u0004\bs\u0010mR\u0018\u0010v\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bu\u0010iR\u001b\u0010y\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010k\u001a\u0004\bx\u0010mR\u001b\u0010|\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bz\u0010k\u001a\u0004\b{\u0010mR\u001c\u0010\u0080\u0001\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b}\u0010k\u001a\u0004\b~\u0010\u007fR\u001e\u0010\u0083\u0001\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010k\u001a\u0005\b\u0082\u0001\u0010\u007fR\u001e\u0010\u0086\u0001\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010k\u001a\u0005\b\u0085\u0001\u0010\u007fR\u001e\u0010\u0089\u0001\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010k\u001a\u0005\b\u0088\u0001\u0010\u007fR\u001e\u0010\u008c\u0001\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010k\u001a\u0005\b\u008b\u0001\u0010mR\u0019\u0010\u008f\u0001\u001a\u00020\u000f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u008e\u0001R \u0010\u0094\u0001\u001a\u00030\u0090\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0091\u0001\u0010k\u001a\u0006\b\u0092\u0001\u0010\u0093\u0001R\u001e\u0010\u0013\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0095\u0001\u0010k\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001R\u001e\u0010\u0016\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0098\u0001\u0010k\u001a\u0006\b\u0099\u0001\u0010\u0097\u0001R\u001f\u0010\u009d\u0001\u001a\u00030\u009a\u00018BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u009b\u0001\u0010k\u001a\u0005\bC\u0010\u009c\u0001R \u0010¢\u0001\u001a\u00030\u009e\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u009f\u0001\u0010k\u001a\u0006\b \u0001\u0010¡\u0001R\u0019\u0010¥\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001¨\u0006¦\u0001"}, d2 = {"Lnet/one97/paytm/design/element/PaytmHeaderRegularAvatar;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "title", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/String;)V", "", "c1pvtY", "(Ljava/lang/String;)V", "mTWLV", "()V", "Landroidx/constraintlayout/widget/ConstraintLayout;", "rtsRj", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "Lnet/one97/paytm/design/element/PaytmTextView;", "titleTextView", "n84TFkA9", "(Lnet/one97/paytm/design/element/PaytmTextView;)V", "subtitleTextView", "oyaOvpOs", "", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "gA0EO", "(Z)V", "rJCQt16", "hexColor", "sMxPLer", "text", "setTitle", "setSubtitle", "", "resId", "setTitleIcon", "(Ljava/lang/Integer;)V", "setDarkTheme", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "Landroid/graphics/Bitmap;", "bitmap", "setAvatarImageFillBitmap", "(Landroid/graphics/Bitmap;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setAvatarImageFillDrawable", "(Landroid/graphics/drawable/Drawable;)V", "setAvatarImageFillResource", "(I)V", "Landroid/net/Uri;", "uri", "setAvatarImageFillURI", "(Landroid/net/Uri;)V", "color", "setBackgroundColor", "background", "setBackground", "setBackgroundDrawable", "getAvatarContentDrawable", "()Landroid/graphics/drawable/Drawable;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getTitleIcon", "Landroid/view/View;", "child", "index", "addView", "(Landroid/view/View;I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "", "elevation", "setElevation", "(F)V", "(Landroid/view/View;)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", p497q7.SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", SFConstants.VIEW, "removeView", "removeAllViews", "removeViewAt", "start", "count", "removeViews", "removeViewInLayout", "removeViewsInLayout", "resid", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "minHeight", "setMinimumHeight", "minWidth", "setMinimumWidth", "njNibPNp", "Ljava/lang/String;", "vo5p9AUA", "Lkotlin/Lazy;", "getToolbarHeightPx", "()I", "toolbarHeightPx", "gmzPK", "getToolbarEndMarginPx", "toolbarEndMarginPx", "zYD7SXW6", "getContentMarginTopPx", "contentMarginTopPx", "xINpNt2d", "subtitle", "fdmP9GD", "getTextAppearanceTitle3Bold", "textAppearanceTitle3Bold", "vskcqLTQ", "getTextAppearanceTitleBodyMedium", "textAppearanceTitleBodyMedium", "pz7TsV", "getTitleTextColorDark", "()Landroid/content/res/ColorStateList;", "titleTextColorDark", "dNE3s", "getSubtitleTextColorDark", "subtitleTextColorDark", "i2VlO", "getTitleTextColorLight", "titleTextColorLight", "zigsCJW", "getSubtitleTextColorLight", "subtitleTextColorLight", "ca3iT", "getHeaderPadding", "headerPadding", "bBHqyf", "Landroidx/constraintlayout/widget/ConstraintLayout;", "contentLayout", "Lnet/one97/paytm/design/element/PaytmToolbar;", "xnFvJEz", "getToolbar", "()Lnet/one97/paytm/design/element/PaytmToolbar;", "toolbar", "cOkM2", "getTitleTextView", "()Lnet/one97/paytm/design/element/PaytmTextView;", "sRtu3PUY", "getSubtitleTextView", "Landroid/widget/ImageView;", "ytgMq", "()Landroid/widget/ImageView;", "titleIcon", "Lnet/one97/paytm/design/element/PaytmAvatarView;", "lw3QOa", "getAvatarView", "()Lnet/one97/paytm/design/element/PaytmAvatarView;", "avatarView", "qLTwSRg", "Z", "darkTheme", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmHeaderRegularAvatar extends FrameLayout {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public ConstraintLayout contentLayout;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final Lazy titleTextView;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy headerPadding;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy subtitleTextColorDark;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy textAppearanceTitle3Bold;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy toolbarEndMarginPx;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy titleTextColorLight;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Lazy avatarView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy titleTextColorDark;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean darkTheme;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public final Lazy subtitleTextView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy toolbarHeightPx;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy textAppearanceTitleBodyMedium;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String subtitle;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final Lazy toolbar;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public final Lazy titleIcon;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy contentMarginTopPx;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy subtitleTextColorLight;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmHeaderRegularAvatar(Context context) {
        this(context, null, null, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final int bsO5Vo(PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        return Pc.W7Cnq5.aXYSYCVY(paytmHeaderRegularAvatar, Kc.LNd998w.dimen_04);
    }

    public static final PaytmTextView ceTXybVl(Context context, PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmHeaderRegularAvatar.n84TFkA9(paytmTextView);
        return paytmTextView;
    }

    public static final int d3penA(PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        return Pc.W7Cnq5.aXYSYCVY(paytmHeaderRegularAvatar, Kc.LNd998w.dimen_06);
    }

    public static final int eImdmIyv(PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        return Yc.N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmHeaderRegularAvatar, Kc.AAnYcst.headerPadding);
    }

    public static final ColorStateList eTQUrp(PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        return ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderRegularAvatar, Kc.AAnYcst.textLightMediumEmphasis));
    }

    public static final ColorStateList egsKh(PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        return ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderRegularAvatar, Kc.AAnYcst.textUniversalStrong));
    }

    public static final int f4bPf(PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        return Pc.W7Cnq5.aXYSYCVY(paytmHeaderRegularAvatar, Kc.LNd998w.header_height_default);
    }

    public static final ImageView fk0tr(Context context) {
        ImageView imageView = new ImageView(context);
        int i10 = Kc.LNd998w.dimen_16;
        imageView.setLayoutParams(new FrameLayout.LayoutParams(Pc.W7Cnq5.aXYSYCVY(imageView, i10), Pc.W7Cnq5.aXYSYCVY(imageView, i10)));
        imageView.setVisibility(8);
        return imageView;
    }

    private final PaytmAvatarView getAvatarView() {
        return (PaytmAvatarView) this.avatarView.getValue();
    }

    private final int getContentMarginTopPx() {
        return ((Number) this.contentMarginTopPx.getValue()).intValue();
    }

    private final int getHeaderPadding() {
        return ((Number) this.headerPadding.getValue()).intValue();
    }

    private final ColorStateList getSubtitleTextColorDark() {
        return (ColorStateList) this.subtitleTextColorDark.getValue();
    }

    private final ColorStateList getSubtitleTextColorLight() {
        return (ColorStateList) this.subtitleTextColorLight.getValue();
    }

    private final PaytmTextView getSubtitleTextView() {
        return (PaytmTextView) this.subtitleTextView.getValue();
    }

    private final int getTextAppearanceTitle3Bold() {
        return ((Number) this.textAppearanceTitle3Bold.getValue()).intValue();
    }

    private final int getTextAppearanceTitleBodyMedium() {
        return ((Number) this.textAppearanceTitleBodyMedium.getValue()).intValue();
    }

    private final ImageView getTitleIcon() {
        return (ImageView) this.titleIcon.getValue();
    }

    private final ColorStateList getTitleTextColorDark() {
        return (ColorStateList) this.titleTextColorDark.getValue();
    }

    private final ColorStateList getTitleTextColorLight() {
        return (ColorStateList) this.titleTextColorLight.getValue();
    }

    private final PaytmTextView getTitleTextView() {
        return (PaytmTextView) this.titleTextView.getValue();
    }

    private final int getToolbarEndMarginPx() {
        return ((Number) this.toolbarEndMarginPx.getValue()).intValue();
    }

    private final int getToolbarHeightPx() {
        return ((Number) this.toolbarHeightPx.getValue()).intValue();
    }

    public static final PaytmAvatarView jAM6dcNA(Context context) {
        PaytmAvatarView paytmAvatarView = new PaytmAvatarView(context, null, 2, null);
        paytmAvatarView.setAvatarStyle(1, 1, 0);
        return paytmAvatarView;
    }

    public static final int jdF33N(PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        return Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderRegularAvatar, Kc.AAnYcst.paytmTextAppearanceBodyMedium);
    }

    public static final ColorStateList mK94T(PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        return ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderRegularAvatar, Kc.AAnYcst.textNeutralMedium));
    }

    public static final PaytmToolbar myMyVU(Context context, PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        PaytmToolbar paytmToolbar = new PaytmToolbar(context, null, 0, 6, null);
        paytmToolbar.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        paytmToolbar.setNavigationIconEnabled$design_release(true);
        paytmToolbar.setPaddingRelative(paytmHeaderRegularAvatar.getHeaderPadding(), 0, paytmHeaderRegularAvatar.getToolbarEndMarginPx(), 0);
        return paytmToolbar;
    }

    public static final PaytmTextView nyeBEo(Context context, PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmHeaderRegularAvatar.oyaOvpOs(paytmTextView);
        return paytmTextView;
    }

    public static final int wtGiK9b(PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        return Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderRegularAvatar, Kc.AAnYcst.paytmTextAppearanceTitle3Bold);
    }

    public static final ColorStateList z3luKc(PaytmHeaderRegularAvatar paytmHeaderRegularAvatar) {
        return ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderRegularAvatar, Kc.AAnYcst.textNeutralStrong));
    }

    public final void c1pvtY(String title) {
        if (title == null || title.length() == 0) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        this.title = title;
        getTitleTextView().setText(title);
    }

    public final void gA0EO(boolean enabled) {
        getTitleTextView().setTextColor(enabled ? getTitleTextColorDark() : getTitleTextColorLight());
        getSubtitleTextView().setTextColor(enabled ? getSubtitleTextColorDark() : getSubtitleTextColorLight());
    }

    public final Drawable getAvatarContentDrawable() {
        return getAvatarView().getAvatarContentDrawable();
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final PaytmToolbar getToolbar() {
        return (PaytmToolbar) this.toolbar.getValue();
    }

    public final void mTWLV() {
        this.contentLayout = rtsRj();
        PaytmToolbar toolbar = getToolbar();
        ConstraintLayout constraintLayout = this.contentLayout;
        ConstraintLayout constraintLayout2 = null;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
            constraintLayout = null;
        }
        toolbar.addView(constraintLayout);
        ConstraintLayout constraintLayout3 = this.contentLayout;
        if (constraintLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
        } else {
            constraintLayout2 = constraintLayout3;
        }
        ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.appcompat.widget.Toolbar.LayoutParams");
        ((ViewGroup.MarginLayoutParams) ((Toolbar.LayoutParams) layoutParams)).topMargin = getContentMarginTopPx();
    }

    public final void n84TFkA9(PaytmTextView titleTextView) {
        titleTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        Context context = titleTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        titleTextView.setTextAppearance(context, getTextAppearanceTitle3Bold());
        titleTextView.setTextColor(getTitleTextColorDark());
        titleTextView.setText(this.title);
        titleTextView.setSingleLine();
        titleTextView.setEllipsize(TextUtils.TruncateAt.END);
        titleTextView.setIncludeFontPadding(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        rJCQt16();
    }

    public final void oyaOvpOs(PaytmTextView subtitleTextView) {
        subtitleTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        Context context = subtitleTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        subtitleTextView.setTextAppearance(context, getTextAppearanceTitleBodyMedium());
        subtitleTextView.setTextColor(getSubtitleTextColorDark());
        subtitleTextView.setText(this.subtitle);
        subtitleTextView.setSingleLine();
        subtitleTextView.setEllipsize(TextUtils.TruncateAt.END);
        subtitleTextView.setIncludeFontPadding(false);
    }

    public final void rJCQt16() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if ((layoutParams2 == null || layoutParams2.height != getToolbarHeightPx()) && (layoutParams = getLayoutParams()) != null) {
            layoutParams.height = getToolbarHeightPx();
        }
        if (getToolbar().getLayoutParams().height != getToolbarHeightPx()) {
            getToolbar().getLayoutParams().height = getToolbarHeightPx();
        }
    }

    public final ConstraintLayout rtsRj() {
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        constraintLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        PaytmAvatarView avatarView = getAvatarView();
        constraintLayout.addView(avatarView);
        Yc.AAnYcst.mTWLV(avatarView, 0, 1, null);
        Yc.AAnYcst.oyaOvpOs(avatarView);
        Yc.AAnYcst.qLLw0g(avatarView, getTitleTextView(), 0, 2, null);
        Yc.AAnYcst.uYRSwDm(avatarView, 2);
        Yc.AAnYcst.uTIfLNK0(avatarView, 0.0f);
        PaytmTextView titleTextView = getTitleTextView();
        constraintLayout.addView(titleTextView);
        Yc.AAnYcst.rJCQt16(titleTextView, getAvatarView(), Pc.W7Cnq5.aXYSYCVY(titleTextView, Kc.LNd998w.dimen_12));
        Yc.AAnYcst.qLLw0g(titleTextView, getTitleIcon(), 0, 2, null);
        Yc.AAnYcst.oyaOvpOs(titleTextView);
        Yc.AAnYcst.osx7Pl0E(titleTextView, getSubtitleTextView(), 0, 2, null);
        Yc.AAnYcst.dUI84(titleTextView, true);
        Yc.AAnYcst.mK94T(titleTextView, 2);
        PaytmTextView subtitleTextView = getSubtitleTextView();
        constraintLayout.addView(subtitleTextView);
        Yc.AAnYcst.rtsRj(subtitleTextView, getTitleTextView(), 0, 2, null);
        Yc.AAnYcst.rjljd6i(subtitleTextView, 0, 1, null);
        Yc.AAnYcst.bsO5Vo(subtitleTextView, getTitleTextView(), 0, 2, null);
        Yc.AAnYcst.aXYSYCVY(subtitleTextView);
        Yc.AAnYcst.dUI84(subtitleTextView, true);
        Yc.AAnYcst.uTIfLNK0(subtitleTextView, 0.0f);
        ImageView titleIcon = getTitleIcon();
        constraintLayout.addView(titleIcon);
        Yc.AAnYcst.rJCQt16(titleIcon, getTitleTextView(), Pc.W7Cnq5.aXYSYCVY(titleIcon, Kc.LNd998w.dimen_08));
        Yc.AAnYcst.rjljd6i(titleIcon, 0, 1, null);
        Yc.AAnYcst.c1pvtY(titleIcon, getTitleTextView(), 0, 2, null);
        Yc.AAnYcst.zDWsfFRp(titleIcon, getTitleTextView(), 0, 2, null);
        return constraintLayout;
    }

    public final void sMxPLer(String hexColor) {
        if (Intrinsics.areEqual(hexColor, "#00000000")) {
            return;
        }
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
    }

    public final void setAvatarImageFillBitmap(Bitmap bitmap) {
        getAvatarView().setAvatarImageFillBitmap(bitmap);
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

    @Override // android.view.View
    public void setBackground(Drawable background) {
        if (background instanceof ColorDrawable) {
            sMxPLer(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(((ColorDrawable) background).getColor()));
            super.setBackground(background);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        sMxPLer(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(color));
        super.setBackgroundColor(color);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
        if (background instanceof ColorDrawable) {
            sMxPLer(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(((ColorDrawable) background).getColor()));
            super.setBackgroundDrawable(background);
        }
    }

    public final void setDarkTheme(boolean enabled) {
        if (this.darkTheme != enabled) {
            this.darkTheme = enabled;
            getToolbar().setDarkTheme$design_release(enabled);
            gA0EO(enabled);
        }
    }

    public final void setSubtitle(String text) {
        this.subtitle = text;
        getSubtitleTextView().setText(this.subtitle);
        getSubtitleTextView().setVisibility((text == null || text.length() == 0) ? 8 : 0);
    }

    public final void setTitle(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.title = text;
        getTitleTextView().setText(this.title);
    }

    public final void setTitleIcon(Integer resId) {
        getTitleIcon().setImageResource(resId != null ? resId.intValue() : 0);
        getTitleIcon().setVisibility(resId == null ? 8 : 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmHeaderRegularAvatar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
    }

    /* JADX INFO: renamed from: getTitleIcon, reason: collision with other method in class */
    public final Drawable m1960getTitleIcon() {
        return getTitleIcon().getDrawable();
    }

    public /* synthetic */ PaytmHeaderRegularAvatar(Context context, AttributeSet attributeSet, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? null : str);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmHeaderRegularAvatar(final Context context, AttributeSet attributeSet, String str) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.title = str;
        this.toolbarHeightPx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.Sk4GIh
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderRegularAvatar.f4bPf(this.njNibPNp));
            }
        });
        this.toolbarEndMarginPx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.I8loLBkM
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderRegularAvatar.d3penA(this.njNibPNp));
            }
        });
        this.contentMarginTopPx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.SiyNFU
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderRegularAvatar.bsO5Vo(this.njNibPNp));
            }
        });
        this.textAppearanceTitle3Bold = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.LV4CzgpJ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderRegularAvatar.wtGiK9b(this.njNibPNp));
            }
        });
        this.textAppearanceTitleBodyMedium = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.GAJbYy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderRegularAvatar.jdF33N(this.njNibPNp));
            }
        });
        this.titleTextColorDark = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.UhFXwfhx
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderRegularAvatar.z3luKc(this.njNibPNp);
            }
        });
        this.subtitleTextColorDark = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.OTtpwH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderRegularAvatar.mK94T(this.njNibPNp);
            }
        });
        this.titleTextColorLight = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.QeEV5ji
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderRegularAvatar.egsKh(this.njNibPNp);
            }
        });
        this.subtitleTextColorLight = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.S104V
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderRegularAvatar.eTQUrp(this.njNibPNp);
            }
        });
        this.headerPadding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.Xad7syi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderRegularAvatar.eImdmIyv(this.njNibPNp));
            }
        });
        this.toolbar = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.MHwrO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderRegularAvatar.myMyVU(context, this);
            }
        });
        this.titleTextView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.DuA2vx
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderRegularAvatar.ceTXybVl(context, this);
            }
        });
        this.subtitleTextView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.ArqY6z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderRegularAvatar.nyeBEo(context, this);
            }
        });
        this.titleIcon = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.ANdw3bYe
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderRegularAvatar.fk0tr(context);
            }
        });
        this.avatarView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.EzDLb
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderRegularAvatar.jAM6dcNA(context);
            }
        });
        this.darkTheme = true;
        super.setElevation(0.0f);
        super.setMinimumHeight(getToolbarHeightPx());
        super.addView(getToolbar());
        mTWLV();
        int[] PaytmHeaderRegularAvatar = Kc.Bv3FS.PaytmHeaderRegularAvatar;
        Intrinsics.checkNotNullExpressionValue(PaytmHeaderRegularAvatar, "PaytmHeaderRegularAvatar");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmHeaderRegularAvatar, 0, 0);
        c1pvtY(typedArrayObtainStyledAttributes.getString(Kc.Bv3FS.PaytmHeaderRegularAvatar_title));
        this.subtitle = typedArrayObtainStyledAttributes.getString(Kc.Bv3FS.PaytmHeaderRegularAvatar_subtitle);
        getSubtitleTextView().setText(this.subtitle);
        getAvatarView().setAvatarImageFillDrawable(typedArrayObtainStyledAttributes.getDrawable(Kc.Bv3FS.PaytmHeaderRegularAvatar_avatarImageFillSrc));
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(Kc.Bv3FS.PaytmHeaderRegularAvatar_titleIconSrc);
        if (drawable != null) {
            getTitleIcon().setImageDrawable(drawable);
            getTitleIcon().setVisibility(0);
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(Kc.Bv3FS.PaytmHeaderRegularAvatar_dark, true);
        this.darkTheme = z10;
        if (!z10) {
            getToolbar().setDarkTheme$design_release(false);
            gA0EO(false);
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
