package net.one97.paytm.design.element;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u0017\u0010\u001a\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u00020\n2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001c\u0010\u001bJ0\u0010\"\u001a\u00020\n2!\u0010!\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u001e\u0012\b\b\u001f\u0012\u0004\b\b( \u0012\u0004\u0012\u00020\n0\u001d¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\r¢\u0006\u0004\b%\u0010\u0010J\u0019\u0010(\u001a\u00020\n2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\rH\u0016¢\u0006\u0004\b*\u0010\u0010J\u0017\u0010,\u001a\u00020\n2\u0006\u0010+\u001a\u00020\rH\u0016¢\u0006\u0004\b,\u0010\u0010J\u0017\u0010.\u001a\u00020\n2\u0006\u0010-\u001a\u00020\rH\u0016¢\u0006\u0004\b.\u0010\u0010J\u0017\u00100\u001a\u00020\n2\u0006\u0010/\u001a\u00020\rH\u0016¢\u0006\u0004\b0\u0010\u0010J\u0017\u00102\u001a\u00020\n2\u0006\u00101\u001a\u00020\rH\u0016¢\u0006\u0004\b2\u0010\u0010J\u0017\u00105\u001a\u00020\n2\u0006\u00104\u001a\u000203H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020\n2\u0006\u00107\u001a\u000203H\u0016¢\u0006\u0004\b8\u00106J\u0017\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0011H\u0016¢\u0006\u0004\b:\u0010;J\u0019\u0010>\u001a\u00020\n2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u0011H\u0016¢\u0006\u0004\bA\u0010;J\u0019\u0010D\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bD\u0010EJ\u0019\u0010F\u001a\u00020\n2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bF\u0010?J\u0019\u0010H\u001a\u00020\n2\b\u0010G\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\bH\u0010?J\u0017\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u0011H\u0016¢\u0006\u0004\bJ\u0010;J\u0019\u0010K\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u00010BH\u0016¢\u0006\u0004\bK\u0010EJ/\u0010P\u001a\u00020\n2\u0006\u0010L\u001a\u00020\u00112\u0006\u0010M\u001a\u00020\u00112\u0006\u0010N\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u0011H\u0016¢\u0006\u0004\bP\u0010QJ/\u0010T\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u00112\u0006\u0010M\u001a\u00020\u00112\u0006\u0010S\u001a\u00020\u00112\u0006\u0010O\u001a\u00020\u0011H\u0016¢\u0006\u0004\bT\u0010QJ\u0017\u0010V\u001a\u00020\n2\u0006\u0010U\u001a\u00020\u0011H\u0016¢\u0006\u0004\bV\u0010;J\u0017\u0010X\u001a\u00020\n2\u0006\u0010W\u001a\u00020\u0011H\u0016¢\u0006\u0004\bX\u0010;J!\u0010\\\u001a\u00020\n2\b\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010[\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\\\u0010]J+\u0010\\\u001a\u00020\n2\b\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010[\u001a\u00020\u00112\b\u0010_\u001a\u0004\u0018\u00010^H\u0017¢\u0006\u0004\b\\\u0010`J\u0019\u0010\\\u001a\u00020\n2\b\u0010Z\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\b\\\u0010aJ#\u0010\\\u001a\u00020\n2\b\u0010Z\u001a\u0004\u0018\u00010Y2\b\u0010_\u001a\u0004\u0018\u00010^H\u0017¢\u0006\u0004\b\\\u0010bJ)\u0010\\\u001a\u00020\n2\b\u0010Z\u001a\u0004\u0018\u00010Y2\u0006\u0010c\u001a\u00020\u00112\u0006\u0010d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\\\u0010eJ\u000f\u0010f\u001a\u00020\nH\u0016¢\u0006\u0004\bf\u0010\fJ\u000f\u0010g\u001a\u00020\nH\u0016¢\u0006\u0004\bg\u0010\fJ\u0019\u0010i\u001a\u00020\n2\b\u0010h\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\bi\u0010aJ\u0017\u0010j\u001a\u00020\n2\u0006\u0010[\u001a\u00020\u0011H\u0016¢\u0006\u0004\bj\u0010;J\u0019\u0010k\u001a\u00020\n2\b\u0010h\u001a\u0004\u0018\u00010YH\u0016¢\u0006\u0004\bk\u0010aJ\u001f\u0010m\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u00112\u0006\u0010l\u001a\u00020\u0011H\u0016¢\u0006\u0004\bm\u0010\u0015J\u001f\u0010n\u001a\u00020\n2\u0006\u0010R\u001a\u00020\u00112\u0006\u0010l\u001a\u00020\u0011H\u0016¢\u0006\u0004\bn\u0010\u0015J\u0017\u0010p\u001a\u00020\n2\u0006\u0010o\u001a\u00020\rH\u0016¢\u0006\u0004\bp\u0010\u0010J\u0017\u0010r\u001a\u00020\n2\u0006\u0010q\u001a\u00020\u0011H\u0016¢\u0006\u0004\br\u0010;J\u000f\u0010s\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bs\u0010tJ\r\u0010u\u001a\u00020B¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\bw\u0010tJ\r\u0010x\u001a\u00020B¢\u0006\u0004\bx\u0010vJ\r\u0010y\u001a\u00020\u0011¢\u0006\u0004\by\u0010zJ\r\u0010{\u001a\u00020\u0011¢\u0006\u0004\b{\u0010zJ\r\u0010}\u001a\u00020|¢\u0006\u0004\b}\u0010~R\u001b\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001b\u0010\u0084\u0001\u001a\u0004\u0018\u00010\u007f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0083\u0001\u0010\u0081\u0001R!\u0010\u008a\u0001\u001a\u00030\u0085\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R!\u0010\u008d\u0001\u001a\u00030\u0085\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008b\u0001\u0010\u0087\u0001\u001a\u0006\b\u008c\u0001\u0010\u0089\u0001R!\u0010\u0092\u0001\u001a\u00030\u008e\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008f\u0001\u0010\u0087\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R \u0010\u0096\u0001\u001a\u00020Y8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0087\u0001\u001a\u0006\b\u0094\u0001\u0010\u0095\u0001R\u001f\u0010\u0099\u0001\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u0097\u0001\u0010\u0087\u0001\u001a\u0005\b\u0098\u0001\u0010zR\u001f\u0010\u009c\u0001\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u009a\u0001\u0010\u0087\u0001\u001a\u0005\b\u009b\u0001\u0010zR\u001f\u0010\u009f\u0001\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\u000f\n\u0006\b\u009d\u0001\u0010\u0087\u0001\u001a\u0005\b\u009e\u0001\u0010z¨\u0006 \u0001"}, d2 = {"Lnet/one97/paytm/design/element/PaytmListItemSwitch;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "title", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;Ljava/lang/String;)V", "", "sMxPLer", "()V", "", "isSubtitleTextValid", "eTQUrp", "(Z)V", "", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setEnabled", "", "content", "setTitle", "(Ljava/lang/CharSequence;)V", "setSubtitle", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "isChecked", "functionality", "setListItemClickListener", "(Lkotlin/jvm/functions/Function1;)V", "show", "setSeparatorVisibility", "Landroid/view/View$OnClickListener;", "l", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "setNestedScrollingEnabled", "horizontalScrollBarEnabled", "setHorizontalScrollBarEnabled", "verticalScrollBarEnabled", "setVerticalScrollBarEnabled", "horizontalFadingEdgeEnabled", "setHorizontalFadingEdgeEnabled", "verticalFadingEdgeEnabled", "setVerticalFadingEdgeEnabled", "", "alpha", "setAlpha", "(F)V", "elevation", "setElevation", "color", "setBackgroundColor", "(I)V", "Landroid/graphics/drawable/Drawable;", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "resid", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "setBackgroundDrawable", "foreground", "setForeground", "gravity", "setForegroundGravity", "setForegroundTintList", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setPadding", "(IIII)V", "start", "end", "setPaddingRelative", "minHeight", "setMinimumHeight", "value", "setMinHeight", "Landroid/view/View;", "child", "index", "addView", "(Landroid/view/View;I)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;ILandroid/view/ViewGroup$LayoutParams;)V", "(Landroid/view/View;)V", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", p497q7.SFMiYa.WIDTH, "height", "(Landroid/view/View;II)V", "removeAllViews", "removeAllViewsInLayout", SFConstants.VIEW, "removeView", "removeViewAt", "removeViewInLayout", "count", "removeViews", "removeViewsInLayout", "isScrollContainer", "setScrollContainer", "scrollBarSize", "setScrollBarSize", "getTitleText", "()Ljava/lang/CharSequence;", "getTitleTextColors", "()Landroid/content/res/ColorStateList;", "getSubtitleText", "getSubtitleTextColors", "getSubtitleVisibility", "()I", "getSeparatorVisibility", "Landroid/graphics/drawable/ColorDrawable;", "getSeparatorColor", "()Landroid/graphics/drawable/ColorDrawable;", "Landroid/text/Spannable;", "njNibPNp", "Landroid/text/Spannable;", "titleSpannable", "vo5p9AUA", "subtitleSpannable", "Lnet/one97/paytm/design/element/PaytmTextView;", "gmzPK", "Lkotlin/Lazy;", "getTitleTextView", "()Lnet/one97/paytm/design/element/PaytmTextView;", "titleTextView", "zYD7SXW6", "getSubtitleTextView", "subtitleTextView", "Lnet/one97/paytm/design/element/PaytmSwitch;", "xINpNt2d", "getPaytmSwitch", "()Lnet/one97/paytm/design/element/PaytmSwitch;", "paytmSwitch", "fdmP9GD", "getSeparatorView", "()Landroid/view/View;", "separatorView", "vskcqLTQ", "getMargin", "margin", "pz7TsV", "getLayoutMinHeight", "layoutMinHeight", "dNE3s", "getSubTitleTopMargin", "subTitleTopMargin", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmListItemSwitch extends ConstraintLayout {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy subTitleTopMargin;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy separatorView;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final Lazy titleTextView;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Spannable titleSpannable;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy layoutMinHeight;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Spannable subtitleSpannable;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy margin;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public final Lazy paytmSwitch;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public final Lazy subtitleTextView;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmListItemSwitch(Context context) {
        this(context, null, null, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void bsO5Vo(PaytmListItemSwitch paytmListItemSwitch, Function1 function1, View view) {
        paytmListItemSwitch.getPaytmSwitch().performClick();
        function1.invoke(Boolean.valueOf(paytmListItemSwitch.getPaytmSwitch().isChecked()));
    }

    public static final int c1pvtY(Context context) {
        return Pc.W7Cnq5.eszJ2B0a(context, Kc.LNd998w.dimen_04);
    }

    public static final PaytmTextView eImdmIyv(PaytmListItemSwitch paytmListItemSwitch) {
        return (PaytmTextView) paytmListItemSwitch.findViewById(Kc.W7Cnq5.listItemSwitchSubtitle);
    }

    private final int getLayoutMinHeight() {
        return ((Number) this.layoutMinHeight.getValue()).intValue();
    }

    private final int getMargin() {
        return ((Number) this.margin.getValue()).intValue();
    }

    private final PaytmSwitch getPaytmSwitch() {
        Object value = this.paytmSwitch.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PaytmSwitch) value;
    }

    private final View getSeparatorView() {
        Object value = this.separatorView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final int getSubTitleTopMargin() {
        return ((Number) this.subTitleTopMargin.getValue()).intValue();
    }

    private final PaytmTextView getSubtitleTextView() {
        Object value = this.subtitleTextView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PaytmTextView) value;
    }

    private final PaytmTextView getTitleTextView() {
        Object value = this.titleTextView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (PaytmTextView) value;
    }

    public static final int jAM6dcNA(Context context) {
        return Pc.W7Cnq5.eszJ2B0a(context, Kc.LNd998w.dimen_64);
    }

    public static final PaytmTextView mK94T(PaytmListItemSwitch paytmListItemSwitch) {
        return (PaytmTextView) paytmListItemSwitch.findViewById(Kc.W7Cnq5.listItemSwitchTitle);
    }

    public static final View n84TFkA9(PaytmListItemSwitch paytmListItemSwitch) {
        return paytmListItemSwitch.findViewById(Kc.W7Cnq5.listItemSwitchSeparator);
    }

    public static final PaytmSwitch oyaOvpOs(PaytmListItemSwitch paytmListItemSwitch) {
        return (PaytmSwitch) paytmListItemSwitch.findViewById(Kc.W7Cnq5.listItemSwitch);
    }

    public static final int rtsRj(Context context) {
        return Pc.W7Cnq5.eszJ2B0a(context, Kc.LNd998w.dimen_16);
    }

    private final void sMxPLer() {
        super.setMinHeight(getLayoutMinHeight());
        super.setElevation(0.0f);
        super.setBackgroundDrawable(fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), Kc.N1vNRFSd.paytm_listitem_background));
        super.setBackgroundTintList(null);
        super.setScrollContainer(false);
        super.setScrollBarSize(0);
        super.setPadding(0, 0, 0, 0);
        super.setPaddingRelative(0, 0, 0, 0);
    }

    public final void eTQUrp(boolean isSubtitleTextValid) {
        ViewGroup.LayoutParams layoutParams = getSubtitleTextView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = getTitleTextView().getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        if (isSubtitleTextValid) {
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = getMargin();
            ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = 0;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = getSubTitleTopMargin();
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = getMargin();
            getSubtitleTextView().setVisibility(0);
            return;
        }
        ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = getMargin();
        ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin = getMargin();
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = 0;
        getSubtitleTextView().setVisibility(8);
    }

    public final ColorDrawable getSeparatorColor() {
        Drawable background = getSeparatorView().getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.ColorDrawable");
        return (ColorDrawable) background;
    }

    public final int getSeparatorVisibility() {
        return getSeparatorView().getVisibility();
    }

    public final CharSequence getSubtitleText() {
        return getSubtitleTextView().getText();
    }

    public final ColorStateList getSubtitleTextColors() {
        ColorStateList textColors = getSubtitleTextView().getTextColors();
        Intrinsics.checkNotNullExpressionValue(textColors, "getTextColors(...)");
        return textColors;
    }

    public final int getSubtitleVisibility() {
        return getSubtitleTextView().getVisibility();
    }

    public final CharSequence getTitleText() {
        return getTitleTextView().getText();
    }

    public final ColorStateList getTitleTextColors() {
        ColorStateList textColors = getTitleTextView().getTextColors();
        Intrinsics.checkNotNullExpressionValue(textColors, "getTextColors(...)");
        return textColors;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        if (getLayoutParams().height != -2) {
            getLayoutParams().height = -2;
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        CharSequence charSequenceValueOf = this.titleSpannable;
        if (charSequenceValueOf != null) {
            if (!enabled) {
                charSequenceValueOf = String.valueOf(getTitleText());
            }
            setTitle(charSequenceValueOf);
        }
        CharSequence charSequenceValueOf2 = this.subtitleSpannable;
        if (charSequenceValueOf2 != null) {
            if (!enabled) {
                charSequenceValueOf2 = String.valueOf(getSubtitleText());
            }
            setSubtitle(charSequenceValueOf2);
        }
        getTitleTextView().setEnabled(enabled);
        getSubtitleTextView().setEnabled(enabled);
        getPaytmSwitch().setEnabled(enabled);
    }

    @Override // android.view.View
    public void setHorizontalFadingEdgeEnabled(boolean horizontalFadingEdgeEnabled) {
        super.setHorizontalFadingEdgeEnabled(false);
    }

    @Override // android.view.View
    public void setHorizontalScrollBarEnabled(boolean horizontalScrollBarEnabled) {
        super.setHorizontalScrollBarEnabled(false);
    }

    public final void setListItemClickListener(final Function1<? super Boolean, Unit> functionality) {
        Intrinsics.checkNotNullParameter(functionality, "functionality");
        super.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.design.element.Pjwub
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PaytmListItemSwitch.bsO5Vo(this.njNibPNp, functionality, view);
            }
        });
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
        super.setMinimumHeight(getLayoutMinHeight());
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean enabled) {
        super.setNestedScrollingEnabled(false);
    }

    public final void setSeparatorVisibility(boolean show) {
        getSeparatorView().setVisibility(show ? 0 : 8);
    }

    public final void setSubtitle(CharSequence content) {
        String string;
        String string2;
        Spannable spannable = this.subtitleSpannable;
        String str = "";
        if (spannable == null || (string = spannable.toString()) == null) {
            string = "";
        }
        if (content != null && (string2 = content.toString()) != null) {
            str = string2;
        }
        if (Intrinsics.areEqual(string, str)) {
            getSubtitleTextView().setText(content);
        } else {
            CharSequence string3 = null;
            this.subtitleSpannable = content != null ? Yc.LNd998w.aXYSYCVY(content) : null;
            PaytmTextView subtitleTextView = getSubtitleTextView();
            if (isEnabled()) {
                string3 = content;
            } else if (content != null) {
                string3 = content.toString();
            }
            subtitleTextView.setText(string3);
        }
        eTQUrp(!(content == null || content.length() == 0));
        invalidate();
    }

    public final void setTitle(CharSequence content) {
        String string;
        String string2;
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
        Spannable spannable = this.titleSpannable;
        String str = "";
        if (spannable == null || (string = spannable.toString()) == null) {
            string = "";
        }
        if (content != null && (string2 = content.toString()) != null) {
            str = string2;
        }
        if (Intrinsics.areEqual(string, str)) {
            getTitleTextView().setText(content);
            return;
        }
        this.titleSpannable = content != null ? Yc.LNd998w.aXYSYCVY(content) : null;
        PaytmTextView titleTextView = getTitleTextView();
        if (!isEnabled()) {
            content = String.valueOf(content);
        }
        titleTextView.setText(content);
    }

    @Override // android.view.View
    public void setVerticalFadingEdgeEnabled(boolean verticalFadingEdgeEnabled) {
        super.setVerticalFadingEdgeEnabled(false);
    }

    @Override // android.view.View
    public void setVerticalScrollBarEnabled(boolean verticalScrollBarEnabled) {
        super.setVerticalScrollBarEnabled(false);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmListItemSwitch(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, null, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index) {
    }

    public /* synthetic */ PaytmListItemSwitch(Context context, AttributeSet attributeSet, String str, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i10 & 2) != 0 ? null : attributeSet, (i10 & 4) != 0 ? null : str);
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int width, int height) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmListItemSwitch(final Context context, AttributeSet attributeSet, String str) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.titleTextView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.TEyEX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmListItemSwitch.mK94T(this.njNibPNp);
            }
        });
        this.subtitleTextView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.IWF8xU2q
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmListItemSwitch.eImdmIyv(this.njNibPNp);
            }
        });
        this.paytmSwitch = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.Ncz6mJ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmListItemSwitch.oyaOvpOs(this.njNibPNp);
            }
        });
        this.separatorView = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.CkUmZ9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmListItemSwitch.n84TFkA9(this.njNibPNp);
            }
        });
        this.margin = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.Kb9URZ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmListItemSwitch.rtsRj(context));
            }
        });
        this.layoutMinHeight = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.QwG7ExJ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmListItemSwitch.jAM6dcNA(context));
            }
        });
        this.subTitleTopMargin = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.JyjRhy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmListItemSwitch.c1pvtY(context));
            }
        });
        LayoutInflater.from(context).inflate(Kc.GU39Hcg.paytmlistitem_switch, this);
        sMxPLer();
        int[] PaytmListItemSwitch = Kc.Bv3FS.PaytmListItemSwitch;
        Intrinsics.checkNotNullExpressionValue(PaytmListItemSwitch, "PaytmListItemSwitch");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmListItemSwitch, 0, 0);
        CharSequence text = typedArrayObtainStyledAttributes.getText(Kc.Bv3FS.PaytmListItemSwitch_title);
        setTitle(str == null ? text != null ? text.toString() : null : str);
        CharSequence text2 = typedArrayObtainStyledAttributes.getText(Kc.Bv3FS.PaytmListItemSwitch_subtitle);
        setSubtitle(text2 != null ? text2.toString() : null);
        setSeparatorVisibility(typedArrayObtainStyledAttributes.getBoolean(Kc.Bv3FS.PaytmListItemSwitch_showSeparator, true));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public void addView(View child, int index, ViewGroup.LayoutParams params) {
        super.addView(child, index, params);
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void addView(View child, ViewGroup.LayoutParams params) {
        super.addView(child, params);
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
    public void setForeground(Drawable foreground) {
    }

    @Override // android.view.View
    public void setForegroundGravity(int gravity) {
    }

    @Override // android.view.View
    public void setForegroundTintList(ColorStateList tint) {
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout
    public void setMinHeight(int value) {
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener l10) {
    }

    @Override // android.view.View
    public void setScrollBarSize(int scrollBarSize) {
    }

    @Override // android.view.View
    public void setScrollContainer(boolean isScrollContainer) {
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
