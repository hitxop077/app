package net.one97.paytm.design.element;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b#\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0014\u0010\nJ\u000f\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0015\u0010\nJ\u000f\u0010\u0016\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0016\u0010\nJ\u000f\u0010\u0017\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0017\u0010\nJ\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\nJ\u0017\u0010$\u001a\u00020#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u00182\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b&\u0010'J\r\u0010)\u001a\u00020(¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b-\u0010,J\r\u0010.\u001a\u00020\u0018¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\b2\b\u00100\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b1\u0010\u001fJ\u0017\u00103\u001a\u00020\b2\b\u00102\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b3\u0010\u001fJ\u0015\u00105\u001a\u00020\b2\u0006\u00104\u001a\u00020\u0018¢\u0006\u0004\b5\u0010\u001bJ\u0015\u00106\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b6\u0010\u001bJ\u0017\u00109\u001a\u00020\b2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J\u0019\u0010=\u001a\u00020\b2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b=\u0010>J\u0019\u0010?\u001a\u00020\b2\b\u0010<\u001a\u0004\u0018\u00010;H\u0016¢\u0006\u0004\b?\u0010>J!\u0010B\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u00010!2\u0006\u0010A\u001a\u000207H\u0017¢\u0006\u0004\bB\u0010CJ+\u0010B\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u00010!2\u0006\u0010A\u001a\u0002072\b\u0010E\u001a\u0004\u0018\u00010DH\u0017¢\u0006\u0004\bB\u0010FJ\u0017\u0010H\u001a\u00020\b2\u0006\u0010G\u001a\u00020#H\u0016¢\u0006\u0004\bH\u0010IJ\u0019\u0010B\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\bB\u0010JJ#\u0010B\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u00010!2\b\u0010E\u001a\u0004\u0018\u00010DH\u0016¢\u0006\u0004\bB\u0010KJ)\u0010B\u001a\u00020\b2\b\u0010@\u001a\u0004\u0018\u00010!2\u0006\u0010L\u001a\u0002072\u0006\u0010M\u001a\u000207H\u0016¢\u0006\u0004\bB\u0010NJ\u0019\u0010O\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\bO\u0010JJ\u000f\u0010P\u001a\u00020\bH\u0016¢\u0006\u0004\bP\u0010\nJ\u0017\u0010Q\u001a\u00020\b2\u0006\u0010A\u001a\u000207H\u0016¢\u0006\u0004\bQ\u0010:J\u001f\u0010T\u001a\u00020\b2\u0006\u0010R\u001a\u0002072\u0006\u0010S\u001a\u000207H\u0016¢\u0006\u0004\bT\u0010UJ\u0019\u0010V\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0016¢\u0006\u0004\bV\u0010JJ\u001f\u0010W\u001a\u00020\b2\u0006\u0010R\u001a\u0002072\u0006\u0010S\u001a\u000207H\u0016¢\u0006\u0004\bW\u0010UJ\u0017\u0010Y\u001a\u00020\b2\u0006\u0010X\u001a\u000207H\u0016¢\u0006\u0004\bY\u0010:J\u0019\u0010\\\u001a\u00020\b2\b\u0010[\u001a\u0004\u0018\u00010ZH\u0016¢\u0006\u0004\b\\\u0010]J\u0017\u0010_\u001a\u00020\b2\u0006\u0010^\u001a\u000207H\u0016¢\u0006\u0004\b_\u0010:J\u0017\u0010a\u001a\u00020\b2\u0006\u0010`\u001a\u000207H\u0016¢\u0006\u0004\ba\u0010:J\u000f\u0010b\u001a\u00020\bH\u0002¢\u0006\u0004\bb\u0010\nR\u001b\u0010g\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010d\u001a\u0004\be\u0010fR\u001b\u0010j\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010d\u001a\u0004\bi\u0010fR\u001b\u0010n\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bk\u0010d\u001a\u0004\bl\u0010mR\u001b\u0010q\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bo\u0010d\u001a\u0004\bp\u0010mR\u001b\u0010t\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\br\u0010d\u001a\u0004\bs\u0010mR\u001b\u0010w\u001a\u00020Z8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010d\u001a\u0004\bv\u0010mR\u001b\u0010z\u001a\u0002078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010d\u001a\u0004\by\u0010fR\u001b\u0010}\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010d\u001a\u0004\b|\u0010*R\u001e\u0010\u0082\u0001\u001a\u00020~8BX\u0082\u0084\u0002¢\u0006\u000e\n\u0004\b\u007f\u0010d\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001f\u0010\u0086\u0001\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0083\u0001\u0010d\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001f\u0010\u0089\u0001\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0087\u0001\u0010d\u001a\u0006\b\u0088\u0001\u0010\u0085\u0001R\u001f\u0010\u008c\u0001\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008a\u0001\u0010d\u001a\u0006\b\u008b\u0001\u0010\u0085\u0001R\u001f\u0010\u008f\u0001\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008d\u0001\u0010d\u001a\u0006\b\u008e\u0001\u0010\u0085\u0001R\u001b\u0010\u0092\u0001\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0090\u0001\u0010\u0091\u0001R\u001a\u00100\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0093\u0001\u0010\u0091\u0001R\u0018\u00104\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001b\u0010\u0098\u0001\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0096\u0001\u0010\u0097\u0001R\u0019\u0010\u009a\u0001\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0099\u0001\u0010\u0095\u0001R\u0019\u0010\u009d\u0001\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0019\u0010 \u0001\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u009e\u0001\u0010\u009f\u0001¨\u0006¡\u0001"}, d2 = {"Lnet/one97/paytm/design/element/PaytmHeaderDefault;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "mTWLV", "()V", "Lnet/one97/paytm/design/element/PaytmTextView;", "titleTextView", "sMxPLer", "(Lnet/one97/paytm/design/element/PaytmTextView;)V", "subtitleTextView", "bsO5Vo", "Landroidx/constraintlayout/widget/ConstraintLayout;", "n84TFkA9", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "yxejkub", "jAM6dcNA", "jdF33N", "rJCQt16", "", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "f4bPf", "(Z)V", "", "hexColor", "mK94T", "(Ljava/lang/String;)V", "rtsRj", "Landroid/view/View;", SFConstants.VIEW, "", "eImdmIyv", "(Landroid/view/View;)F", "nyeBEo", "(Landroid/view/View;)Z", "Lnet/one97/paytm/design/element/PaytmToolbar;", "getToolbar", "()Lnet/one97/paytm/design/element/PaytmToolbar;", "getTitle", "()Ljava/lang/String;", "getSubTitle", "getisExtended", "()Z", "title", "setTitle", "text", "setSubtitle", "isExtended", "setExtended", "setDarkTheme", "", "color", "setBackgroundColor", "(I)V", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "setBackgroundDrawable", "child", "index", "addView", "(Landroid/view/View;I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "elevation", "setElevation", "(F)V", "(Landroid/view/View;)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", p497q7.SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", "removeView", "removeAllViews", "removeViewAt", "start", "count", "removeViews", "(II)V", "removeViewInLayout", "removeViewsInLayout", "resid", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "minHeight", "setMinimumHeight", "minWidth", "setMinimumWidth", "getUserLayout", "njNibPNp", "Lkotlin/Lazy;", "getTextAppearanceTitle3Bold", "()I", "textAppearanceTitle3Bold", "vo5p9AUA", "getTextAppearanceTitleBodyMedium", "textAppearanceTitleBodyMedium", "gmzPK", "getTitleTextColorDark", "()Landroid/content/res/ColorStateList;", "titleTextColorDark", "zYD7SXW6", "getSubtitleTextColorDark", "subtitleTextColorDark", "xINpNt2d", "getTitleTextColorLight", "titleTextColorLight", "fdmP9GD", "getSubtitleTextColorLight", "subtitleTextColorLight", "vskcqLTQ", "getHeaderPadding", "headerPadding", "pz7TsV", "getPaytmToolbar", "paytmToolbar", "Landroid/widget/ScrollView;", "dNE3s", "getExtendedLayout", "()Landroid/widget/ScrollView;", "extendedLayout", "i2VlO", "getTitleCollapsedTv", "()Lnet/one97/paytm/design/element/PaytmTextView;", "titleCollapsedTv", "zigsCJW", "getSubtitleCollapsedTv", "subtitleCollapsedTv", "ca3iT", "getTitleTv", "titleTv", "bBHqyf", "getSubtitleTv", "subtitleTv", "xnFvJEz", "Ljava/lang/String;", "subTitle", "cOkM2", "sRtu3PUY", "Z", "ytgMq", "Landroid/view/View;", "userLayout", "lw3QOa", "darkTheme", "qLTwSRg", "Landroidx/constraintlayout/widget/ConstraintLayout;", "contentLayout", "kEFka3", "Landroid/widget/LinearLayout;", "containerLayout", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmHeaderDefault extends LinearLayout {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final Lazy subtitleTv;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public String title;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final Lazy titleTv;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy extendedLayout;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy subtitleTextColorLight;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy titleTextColorDark;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy titleCollapsedTv;

    /* JADX INFO: renamed from: kEFka3, reason: from kotlin metadata */
    public LinearLayout containerLayout;

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public boolean darkTheme;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final Lazy textAppearanceTitle3Bold;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy paytmToolbar;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public ConstraintLayout contentLayout;

    /* JADX INFO: renamed from: sRtu3PUY, reason: from kotlin metadata */
    public boolean isExtended;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy textAppearanceTitleBodyMedium;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy headerPadding;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy titleTextColorLight;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public String subTitle;

    /* JADX INFO: renamed from: ytgMq, reason: from kotlin metadata */
    public View userLayout;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy subtitleTextColorDark;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final Lazy subtitleCollapsedTv;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmHeaderDefault(final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.textAppearanceTitle3Bold = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.IDClkQ0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderDefault.ceTXybVl(this.njNibPNp));
            }
        });
        this.textAppearanceTitleBodyMedium = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.FOuNY
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderDefault.d3penA(this.njNibPNp));
            }
        });
        this.titleTextColorDark = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.C7hy1o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderDefault.sgXstV(this.njNibPNp);
            }
        });
        this.subtitleTextColorDark = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.MNBnd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderDefault.fk0tr(this.njNibPNp);
            }
        });
        this.titleTextColorLight = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.XaeRKn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderDefault.ydGaB1bU(this.njNibPNp);
            }
        });
        this.subtitleTextColorLight = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.F2eIDhA8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderDefault.z3luKc(this.njNibPNp);
            }
        });
        this.headerPadding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.CadWAic
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmHeaderDefault.eTQUrp(this.njNibPNp));
            }
        });
        this.paytmToolbar = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.PI2oT3rO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderDefault.wtGiK9b(context, this);
            }
        });
        this.extendedLayout = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.IGmZk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderDefault.c1pvtY(context);
            }
        });
        this.titleCollapsedTv = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.FtzTzIH2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderDefault.myMyVU(context, this);
            }
        });
        this.subtitleCollapsedTv = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.HTDmd
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderDefault.gA0EO(context, this);
            }
        });
        this.titleTv = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.GJpNs6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderDefault.aNB31q(context, this);
            }
        });
        this.subtitleTv = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.EfnyevO
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmHeaderDefault.egsKh(context, this);
            }
        });
        this.darkTheme = true;
        setOrientation(1);
        super.addView(getPaytmToolbar());
        mTWLV();
        int[] PaytmHeaderDefault = Kc.Bv3FS.PaytmHeaderDefault;
        Intrinsics.checkNotNullExpressionValue(PaytmHeaderDefault, "PaytmHeaderDefault");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmHeaderDefault, 0, 0);
        String string = typedArrayObtainStyledAttributes.getString(Kc.Bv3FS.PaytmHeaderDefault_title);
        if (string != null) {
            setTitle(string);
        }
        String string2 = typedArrayObtainStyledAttributes.getString(Kc.Bv3FS.PaytmHeaderDefault_subtitle);
        if (string2 != null) {
            setSubtitle(string2);
        }
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(Kc.Bv3FS.PaytmHeaderDefault_dark, true);
        this.darkTheme = z10;
        if (!z10) {
            getPaytmToolbar().setDarkTheme$design_release(false);
            f4bPf(false);
        }
        typedArrayObtainStyledAttributes.recycle();
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.background}, 0, 0);
        if (typedArrayObtainStyledAttributes2.getDrawable(0) == null) {
            super.setBackgroundColor(Yc.XbU7b.eszJ2B0a.eLbhX59K(this, Kc.AAnYcst.backgroundNeutralInverse));
        }
        typedArrayObtainStyledAttributes2.recycle();
    }

    public static final PaytmTextView aNB31q(Context context, PaytmHeaderDefault paytmHeaderDefault) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        paytmTextView.setTextAppearance(context, Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderDefault, Kc.AAnYcst.paytmTextAppearanceTitle1Bold));
        paytmTextView.setTextColor(ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderDefault, Kc.AAnYcst.textNeutralStrong)));
        paytmTextView.setMaxLines(2);
        paytmTextView.setEllipsize(TextUtils.TruncateAt.END);
        return paytmTextView;
    }

    public static final ScrollView c1pvtY(Context context) {
        return new ScrollView(context);
    }

    public static final int ceTXybVl(PaytmHeaderDefault paytmHeaderDefault) {
        return Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderDefault, Kc.AAnYcst.paytmTextAppearanceTitle3Bold);
    }

    public static final int d3penA(PaytmHeaderDefault paytmHeaderDefault) {
        return Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderDefault, Kc.AAnYcst.paytmTextAppearanceBodyMedium);
    }

    public static final int eTQUrp(PaytmHeaderDefault paytmHeaderDefault) {
        return Yc.N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmHeaderDefault, Kc.AAnYcst.headerPadding);
    }

    public static final PaytmTextView egsKh(Context context, PaytmHeaderDefault paytmHeaderDefault) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        paytmTextView.setPadding(0, Pc.W7Cnq5.aXYSYCVY(paytmHeaderDefault, Kc.LNd998w.dimen_04), 0, 0);
        paytmTextView.setTextAppearance(context, Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmHeaderDefault, Kc.AAnYcst.paytmTextAppearanceBodyMedium));
        paytmTextView.setTextColor(ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderDefault, Kc.AAnYcst.textNeutralMedium)));
        paytmTextView.setMaxLines(2);
        paytmTextView.setEllipsize(TextUtils.TruncateAt.END);
        return paytmTextView;
    }

    public static final ColorStateList fk0tr(PaytmHeaderDefault paytmHeaderDefault) {
        return ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderDefault, Kc.AAnYcst.textNeutralMedium));
    }

    public static final PaytmTextView gA0EO(Context context, PaytmHeaderDefault paytmHeaderDefault) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmHeaderDefault.bsO5Vo(paytmTextView);
        return paytmTextView;
    }

    private final ScrollView getExtendedLayout() {
        return (ScrollView) this.extendedLayout.getValue();
    }

    private final int getHeaderPadding() {
        return ((Number) this.headerPadding.getValue()).intValue();
    }

    private final PaytmToolbar getPaytmToolbar() {
        return (PaytmToolbar) this.paytmToolbar.getValue();
    }

    private final PaytmTextView getSubtitleCollapsedTv() {
        return (PaytmTextView) this.subtitleCollapsedTv.getValue();
    }

    private final ColorStateList getSubtitleTextColorDark() {
        return (ColorStateList) this.subtitleTextColorDark.getValue();
    }

    private final ColorStateList getSubtitleTextColorLight() {
        return (ColorStateList) this.subtitleTextColorLight.getValue();
    }

    private final PaytmTextView getSubtitleTv() {
        return (PaytmTextView) this.subtitleTv.getValue();
    }

    private final int getTextAppearanceTitle3Bold() {
        return ((Number) this.textAppearanceTitle3Bold.getValue()).intValue();
    }

    private final int getTextAppearanceTitleBodyMedium() {
        return ((Number) this.textAppearanceTitleBodyMedium.getValue()).intValue();
    }

    private final PaytmTextView getTitleCollapsedTv() {
        return (PaytmTextView) this.titleCollapsedTv.getValue();
    }

    private final ColorStateList getTitleTextColorDark() {
        return (ColorStateList) this.titleTextColorDark.getValue();
    }

    private final ColorStateList getTitleTextColorLight() {
        return (ColorStateList) this.titleTextColorLight.getValue();
    }

    private final PaytmTextView getTitleTv() {
        return (PaytmTextView) this.titleTv.getValue();
    }

    private final void getUserLayout() {
        if (this.userLayout == null) {
            this.userLayout = getChildAt(1);
        }
    }

    public static final PaytmTextView myMyVU(Context context, PaytmHeaderDefault paytmHeaderDefault) {
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmHeaderDefault.sMxPLer(paytmTextView);
        return paytmTextView;
    }

    public static final void oyaOvpOs(PaytmHeaderDefault paytmHeaderDefault, View view, int i10, int i11, int i12, int i13) {
        PaytmTextView titleCollapsedTv = paytmHeaderDefault.getTitleCollapsedTv();
        LinearLayout linearLayout = paytmHeaderDefault.containerLayout;
        LinearLayout linearLayout2 = null;
        if (linearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
            linearLayout = null;
        }
        titleCollapsedTv.setAlpha(1.0f - paytmHeaderDefault.eImdmIyv(linearLayout));
        PaytmTextView subtitleCollapsedTv = paytmHeaderDefault.getSubtitleCollapsedTv();
        LinearLayout linearLayout3 = paytmHeaderDefault.containerLayout;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
        } else {
            linearLayout2 = linearLayout3;
        }
        subtitleCollapsedTv.setAlpha(1.0f - paytmHeaderDefault.eImdmIyv(linearLayout2));
    }

    public static final ColorStateList sgXstV(PaytmHeaderDefault paytmHeaderDefault) {
        return ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderDefault, Kc.AAnYcst.textNeutralStrong));
    }

    public static final PaytmToolbar wtGiK9b(Context context, PaytmHeaderDefault paytmHeaderDefault) {
        PaytmToolbar paytmToolbar = new PaytmToolbar(context, null, 0, 6, null);
        paytmToolbar.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        paytmToolbar.setNavigationIconEnabled$design_release(true);
        paytmToolbar.setPaddingRelative(paytmHeaderDefault.getHeaderPadding(), 0, paytmHeaderDefault.getHeaderPadding(), 0);
        return paytmToolbar;
    }

    public static final ColorStateList ydGaB1bU(PaytmHeaderDefault paytmHeaderDefault) {
        return ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderDefault, Kc.AAnYcst.textUniversalStrong));
    }

    public static final ColorStateList z3luKc(PaytmHeaderDefault paytmHeaderDefault) {
        return ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(paytmHeaderDefault, Kc.AAnYcst.textLightMediumEmphasis));
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
        if (this.subTitle != null && getChildCount() >= 2) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        super.addView(child, index);
    }

    public final void bsO5Vo(PaytmTextView subtitleTextView) {
        subtitleTextView.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        Context context = subtitleTextView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        subtitleTextView.setTextAppearance(context, getTextAppearanceTitleBodyMedium());
        subtitleTextView.setTextColor(getSubtitleTextColorDark());
        subtitleTextView.setText(this.subTitle);
        subtitleTextView.setSingleLine();
        subtitleTextView.setEllipsize(TextUtils.TruncateAt.END);
        subtitleTextView.setVisibility(8);
        subtitleTextView.setIncludeFontPadding(false);
    }

    public final float eImdmIyv(View view) {
        if (!view.isShown()) {
            return 0.0f;
        }
        Rect rect = new Rect();
        view.getLocalVisibleRect(rect);
        int iWidth = rect.width() * rect.height();
        int width = view.getWidth() * view.getHeight();
        if (iWidth == width) {
            return nyeBEo(view) ? 1.0f : 0.0f;
        }
        return iWidth / width;
    }

    public final void f4bPf(boolean enabled) {
        getTitleCollapsedTv().setTextColor(enabled ? getTitleTextColorDark() : getTitleTextColorLight());
        getSubtitleCollapsedTv().setTextColor(enabled ? getSubtitleTextColorDark() : getSubtitleTextColorLight());
        getTitleTv().setTextColor(enabled ? getTitleTextColorDark() : getTitleTextColorLight());
        getSubtitleTv().setTextColor(enabled ? getSubtitleTextColorDark() : getSubtitleTextColorLight());
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final PaytmToolbar getToolbar() {
        return getPaytmToolbar();
    }

    /* JADX INFO: renamed from: getisExtended, reason: from getter */
    public final boolean getIsExtended() {
        return this.isExtended;
    }

    public final void jAM6dcNA() {
        String str = this.title;
        if (str == null || str.length() == 0) {
            if (this.isExtended) {
                jdF33N();
                throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Extended Header Default without Title is not supported");
            }
            String str2 = this.subTitle;
            if (str2 != null && str2.length() != 0) {
                throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Header Default with Subtitle and without Title is not supported");
            }
        }
        if (!this.isExtended) {
            jdF33N();
            return;
        }
        super.removeView(getExtendedLayout());
        jdF33N();
        yxejkub();
        rtsRj();
    }

    public final void jdF33N() {
        super.removeView(getExtendedLayout());
        getUserLayout();
        super.removeView(this.userLayout);
        View view = this.userLayout;
        if (view != null) {
            if (view.getParent() != null) {
                ViewParent parent = view.getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(view);
                }
            }
            super.addView(view);
        }
        getTitleCollapsedTv().setText(this.title);
        getSubtitleCollapsedTv().setText(this.subTitle);
        getTitleCollapsedTv().setAlpha(1.0f);
        getSubtitleCollapsedTv().setAlpha(1.0f);
    }

    public final void mK94T(String hexColor) {
        if (Intrinsics.areEqual(hexColor, "#00000000")) {
            return;
        }
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
    }

    public final void mTWLV() {
        this.contentLayout = n84TFkA9();
        PaytmToolbar paytmToolbar = getPaytmToolbar();
        ConstraintLayout constraintLayout = this.contentLayout;
        if (constraintLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentLayout");
            constraintLayout = null;
        }
        paytmToolbar.addView(constraintLayout);
    }

    public final ConstraintLayout n84TFkA9() {
        ConstraintLayout constraintLayout = new ConstraintLayout(getContext());
        constraintLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
        PaytmTextView titleCollapsedTv = getTitleCollapsedTv();
        constraintLayout.addView(titleCollapsedTv);
        Yc.AAnYcst.mTWLV(titleCollapsedTv, 0, 1, null);
        Yc.AAnYcst.oyaOvpOs(titleCollapsedTv);
        Yc.AAnYcst.osx7Pl0E(titleCollapsedTv, getSubtitleCollapsedTv(), 0, 2, null);
        Yc.AAnYcst.dUI84(titleCollapsedTv, true);
        Yc.AAnYcst.mK94T(titleCollapsedTv, 2);
        PaytmTextView subtitleCollapsedTv = getSubtitleCollapsedTv();
        constraintLayout.addView(subtitleCollapsedTv);
        Yc.AAnYcst.rtsRj(subtitleCollapsedTv, getTitleCollapsedTv(), 0, 2, null);
        Yc.AAnYcst.rjljd6i(subtitleCollapsedTv, 0, 1, null);
        Yc.AAnYcst.bsO5Vo(subtitleCollapsedTv, getTitleCollapsedTv(), 0, 2, null);
        Yc.AAnYcst.aXYSYCVY(subtitleCollapsedTv);
        Yc.AAnYcst.dUI84(subtitleCollapsedTv, true);
        Yc.AAnYcst.uTIfLNK0(subtitleCollapsedTv, 0.0f);
        return constraintLayout;
    }

    public final boolean nyeBEo(View view) {
        Rect rect = new Rect();
        getExtendedLayout().getHitRect(rect);
        return view.getLocalVisibleRect(rect);
    }

    public final void rJCQt16() {
        String str;
        String str2 = this.subTitle;
        if (str2 != null && str2.length() != 0 && ((str = this.title) == null || str.length() == 0)) {
            jdF33N();
            throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Header Default with Subtitle and without Title is not supported");
        }
        if (!this.isExtended) {
            jdF33N();
            return;
        }
        super.removeView(getExtendedLayout());
        jdF33N();
        yxejkub();
    }

    public final void rtsRj() {
        getExtendedLayout().setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: net.one97.paytm.design.element.HUx1xD
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i10, int i11, int i12, int i13) {
                PaytmHeaderDefault.oyaOvpOs(this.eszJ2B0a, view, i10, i11, i12, i13);
            }
        });
    }

    public final void sMxPLer(PaytmTextView titleTextView) {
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

    @Override // android.view.View
    public void setBackground(Drawable background) {
        if (background instanceof ColorDrawable) {
            mK94T(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(((ColorDrawable) background).getColor()));
            super.setBackground(background);
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
        mK94T(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(color));
        super.setBackgroundColor(color);
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable background) {
        if (background instanceof ColorDrawable) {
            mK94T(Yc.RFQ3AA8.eszJ2B0a.eszJ2B0a(((ColorDrawable) background).getColor()));
            super.setBackgroundDrawable(background);
        }
    }

    public final void setDarkTheme(boolean enabled) {
        if (this.darkTheme != enabled) {
            this.darkTheme = enabled;
            getPaytmToolbar().setDarkTheme$design_release(enabled);
            f4bPf(enabled);
        }
    }

    public final void setExtended(boolean isExtended) {
        this.isExtended = isExtended;
        String str = this.title;
        if (str == null || str.length() == 0) {
            throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Extended Header configuration without Title is not supported");
        }
        if (!isExtended) {
            jdF33N();
        } else {
            yxejkub();
            rtsRj();
        }
    }

    public final void setSubtitle(String text) {
        this.subTitle = text;
        getSubtitleCollapsedTv().setText(this.subTitle);
        getSubtitleCollapsedTv().setVisibility((text == null || text.length() == 0) ? 8 : 0);
        rJCQt16();
    }

    public final void setTitle(String title) {
        this.title = title;
        getTitleCollapsedTv().setText(title);
        jAM6dcNA();
    }

    public final void yxejkub() {
        try {
            getExtendedLayout().removeAllViews();
            getExtendedLayout().setNestedScrollingEnabled(false);
            getTitleCollapsedTv().setAlpha(0.0f);
            getSubtitleCollapsedTv().setAlpha(0.0f);
            LinearLayout linearLayout = new LinearLayout(getContext());
            linearLayout.setOrientation(1);
            LinearLayout linearLayout2 = new LinearLayout(getContext());
            linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
            linearLayout2.setOrientation(1);
            int i10 = Kc.LNd998w.dimen_16;
            linearLayout2.setPadding(Pc.W7Cnq5.aXYSYCVY(linearLayout2, i10), 0, Pc.W7Cnq5.aXYSYCVY(linearLayout2, i10), Pc.W7Cnq5.aXYSYCVY(linearLayout2, i10));
            this.containerLayout = linearLayout2;
            getTitleTv().setText(this.title);
            LinearLayout linearLayout3 = null;
            if (getTitleTv().getParent() != null) {
                ViewParent parent = getTitleTv().getParent();
                ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
                if (viewGroup != null) {
                    viewGroup.removeView(getTitleTv());
                }
            }
            LinearLayout linearLayout4 = this.containerLayout;
            if (linearLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
                linearLayout4 = null;
            }
            linearLayout4.addView(getTitleTv());
            if (this.subTitle != null) {
                getSubtitleTv().setText(this.subTitle);
                if (getSubtitleTv().getParent() != null) {
                    ViewParent parent2 = getSubtitleTv().getParent();
                    ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
                    if (viewGroup2 != null) {
                        viewGroup2.removeView(getSubtitleTv());
                    }
                }
                LinearLayout linearLayout5 = this.containerLayout;
                if (linearLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
                    linearLayout5 = null;
                }
                linearLayout5.addView(getSubtitleTv());
            }
            getUserLayout();
            super.removeView(this.userLayout);
            View view = this.userLayout;
            if ((view != null ? view.getParent() : null) != null) {
                View view2 = this.userLayout;
                ViewParent parent3 = view2 != null ? view2.getParent() : null;
                ViewGroup viewGroup3 = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.userLayout);
                }
            }
            LinearLayout linearLayout6 = this.containerLayout;
            if (linearLayout6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("containerLayout");
            } else {
                linearLayout3 = linearLayout6;
            }
            linearLayout.addView(linearLayout3);
            View view3 = this.userLayout;
            if (view3 != null) {
                linearLayout.addView(view3);
            }
            getExtendedLayout().addView(linearLayout);
            super.addView(getExtendedLayout());
        } catch (Exception unused) {
            throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Extended Header should be a parent container and it should have 1 child to render.");
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        if (this.subTitle != null && getChildCount() >= 2) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        super.addView(child, index, params);
    }

    @Override // android.view.ViewGroup
    public void addView(View child) {
        if (this.subTitle != null && getChildCount() >= 2) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        super.addView(child);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
        if (this.subTitle != null && getChildCount() >= 2) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        super.addView(child, params);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
        if (this.subTitle != null && getChildCount() >= 2) {
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        }
        super.addView(child, width, height);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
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
