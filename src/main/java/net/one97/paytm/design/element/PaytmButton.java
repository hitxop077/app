package net.one97.paytm.design.element;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.google.android.material.button.MaterialButton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b)\n\u0002\u0010\u0007\n\u0002\bM\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ5\u0010!\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\u000e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010$J\u0017\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0014J7\u0010.\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010)2\b\u0010-\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0014J\u0019\u00104\u001a\u00020\n2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u00020)H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b:\u0010\u0014J\u0017\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\u0014J\u0017\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0014J\u0017\u0010@\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\u0014J\u0017\u0010A\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010\u0014J!\u0010A\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\bD\u00105J\u0017\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u000eH\u0016¢\u0006\u0004\bF\u0010\u001aJ\u0017\u0010H\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bH\u0010\u0014J\u0017\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010\u0014J\u0017\u0010L\u001a\u00020\n2\u0006\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\bL\u0010\u0014J\u0017\u0010N\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u0006H\u0016¢\u0006\u0004\bN\u0010\u0014J\u0017\u0010O\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bO\u0010\u0014J\u0017\u0010P\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u0006H\u0016¢\u0006\u0004\bP\u0010\u0014J\u0017\u0010R\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\u0006H\u0016¢\u0006\u0004\bR\u0010\u0014J\u0017\u0010S\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u0006H\u0016¢\u0006\u0004\bS\u0010\u0014J\u0017\u0010U\u001a\u00020\n2\u0006\u0010T\u001a\u00020\u0006H\u0016¢\u0006\u0004\bU\u0010\u0014J\u0017\u0010W\u001a\u00020\n2\u0006\u0010V\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010\u0014J\u0017\u0010Y\u001a\u00020\n2\u0006\u0010X\u001a\u00020\u0006H\u0016¢\u0006\u0004\bY\u0010\u0014J\u0019\u0010[\u001a\u00020\n2\b\u0010Z\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b[\u00105J\u0017\u0010]\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\\H\u0016¢\u0006\u0004\b]\u0010^J\u001f\u0010]\u001a\u00020\n2\u0006\u0010_\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\\H\u0016¢\u0006\u0004\b]\u0010`J\u0017\u0010D\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\u0014J\u0017\u0010b\u001a\u00020\n2\u0006\u0010a\u001a\u00020\u0006H\u0016¢\u0006\u0004\bb\u0010\u0014J/\u0010c\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\bc\u0010dJ/\u0010g\u001a\u00020\n2\u0006\u0010e\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\u0006\u0010f\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\bg\u0010dR\u001c\u0010\r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bh\u0010i\u0012\u0004\bj\u0010\fR\u001c\u0010\u0012\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bk\u0010i\u0012\u0004\bl\u0010\fR\u0016\u0010\u001b\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001c\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bo\u0010i\u0012\u0004\bp\u0010\fR\u001b\u0010t\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bq\u0010r\u001a\u0004\bs\u0010$R\u001b\u0010w\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bu\u0010r\u001a\u0004\bv\u0010$R\u001b\u0010z\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bx\u0010r\u001a\u0004\by\u0010$R\u001b\u0010}\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010r\u001a\u0004\b|\u0010$R\u001c\u0010\u0080\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b~\u0010r\u001a\u0004\b\u007f\u0010$R\u001e\u0010\u0083\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010r\u001a\u0005\b\u0082\u0001\u0010$R\u001e\u0010\u0086\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010r\u001a\u0005\b\u0085\u0001\u0010$R\u001e\u0010\u0089\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010r\u001a\u0005\b\u0088\u0001\u0010$R\u001e\u0010\u008c\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010r\u001a\u0005\b\u008b\u0001\u0010$R\u001e\u0010\u008f\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010r\u001a\u0005\b\u008e\u0001\u0010$R\u001e\u0010\u0092\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010r\u001a\u0005\b\u0091\u0001\u0010$R\u001e\u0010\u0095\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010r\u001a\u0005\b\u0094\u0001\u0010$R\u001e\u0010\u0098\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010r\u001a\u0005\b\u0097\u0001\u0010$R\u001e\u0010\u009b\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010r\u001a\u0005\b\u009a\u0001\u0010$R\u001e\u0010\u009e\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010r\u001a\u0005\b\u009d\u0001\u0010$R\u001e\u0010¡\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010r\u001a\u0005\b \u0001\u0010$R\u001e\u0010¤\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b¢\u0001\u0010r\u001a\u0005\b£\u0001\u0010$R\u0016\u0010¦\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b¥\u0001\u0010iR\u0016\u0010¨\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b§\u0001\u0010i¨\u0006©\u0001"}, d2 = {"Lnet/one97/paytm/design/element/PaytmButton;", "Lcom/google/android/material/button/MaterialButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "f4bPf", "()V", "emphasis", "", "isEnabled", "myMyVU", "(IZ)V", "size", "setSizeProperties", "(I)V", "iconPosition", "setIconProperties", "setButtonSizeForIconOnly", "isSizeLarge", "setMeasurement", "(Z)V", p497q7.SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setEnabled", "newEmphasis", "newSize", "newIconPosition", "newEnabledState", "setButtonStyle", "(IIIZ)V", "getSize", "()I", "getEmphasis", "getIconPosition", "gravity", "setGravity", "Landroid/graphics/drawable/Drawable;", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setCompoundDrawables", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tintList", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "color", "setBackgroundColor", "cornerRadius", "setCornerRadius", "iconSize", "setIconSize", "iconPadding", "setIconPadding", "setTextAppearance", "(Landroid/content/Context;I)V", "colors", "setTextColor", "allCaps", "setAllCaps", "pixels", "setWidth", "minPixels", "setMinWidth", "minWidth", "setMinimumWidth", "maxPixels", "setMaxWidth", "setHeight", "setMinHeight", "minHeight", "setMinimumHeight", "setMaxHeight", "lineHeight", "setLineHeight", "minLines", "setMinLines", "maxLines", "setMaxLines", "iconTint", "setIconTint", "", "setTextSize", "(F)V", Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL, "(IF)V", "iconGravity", "setIconGravity", "setPadding", "(IIII)V", "start", "end", "setPaddingRelative", "nhkrxQ", "I", "getEmphasis$annotations", "gzG2nSGx", "getSize$annotations", "aunfN", "Z", "lxTJQA", "getIconPosition$annotations", "c7YX1WU9", "Lkotlin/Lazy;", "getLargeCornerRadius", "largeCornerRadius", "unpHX", "getLargeIconPadding", "largeIconPadding", "jac3rpKK", "getLargeIconSize", "largeIconSize", "egwiL", "getLargePaddingHorizontal", "largePaddingHorizontal", "hPPIn", "getMediumPaddingHorizontal", "mediumPaddingHorizontal", "tEbMphw", "getMediumPaddingVertical", "mediumPaddingVertical", "vzUOf", "getSmallCornerRadius", "smallCornerRadius", "tsE7SX", "getSmallIconPadding", "smallIconPadding", "rNBr2J6", "getMediumIconPadding", "mediumIconPadding", "gWHlGdCk", "getSmallIconSize", "smallIconSize", "mmRtg", "getIconOnlyPadding", "iconOnlyPadding", "iAc5tE", "getSmallIconOnlyPadding", "smallIconOnlyPadding", "jjhZYMmG", "getLargeSizeMinHeight", "largeSizeMinHeight", "xDFeab8G", "getMediumSizeMinHeight", "mediumSizeMinHeight", "kTQyJgB", "getSmallPaddingHorizontal", "smallPaddingHorizontal", "qfNLGfG", "getSmallPaddingVertical", "smallPaddingVertical", "iKLSkMU1", "getSmallSizeMinHeight", "smallSizeMinHeight", "pl7gz", "textAppearanceTitle4SemiBold", "dUMDR3", "textAppearanceSubtextSemiBold", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmButton extends MaterialButton {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public boolean enabled;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final Lazy largeCornerRadius;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public final int textAppearanceSubtextSemiBold;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final Lazy largePaddingHorizontal;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public final Lazy smallIconSize;

    /* JADX INFO: renamed from: gzG2nSGx, reason: from kotlin metadata */
    public int size;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final Lazy mediumPaddingHorizontal;

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public final Lazy smallIconOnlyPadding;

    /* JADX INFO: renamed from: iKLSkMU1, reason: from kotlin metadata */
    public final Lazy smallSizeMinHeight;

    /* JADX INFO: renamed from: jac3rpKK, reason: from kotlin metadata */
    public final Lazy largeIconSize;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public final Lazy largeSizeMinHeight;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public final Lazy smallPaddingHorizontal;

    /* JADX INFO: renamed from: lxTJQA, reason: from kotlin metadata */
    public int iconPosition;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public final Lazy iconOnlyPadding;

    /* JADX INFO: renamed from: nhkrxQ, reason: from kotlin metadata */
    public int emphasis;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public final int textAppearanceTitle4SemiBold;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public final Lazy smallPaddingVertical;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final Lazy mediumIconPadding;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final Lazy mediumPaddingVertical;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public final Lazy smallIconPadding;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy largeIconPadding;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final Lazy smallCornerRadius;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public final Lazy mediumSizeMinHeight;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmButton(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final int aNB31q(PaytmButton paytmButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmButton, Kc.LNd998w.btn_small_icon_padding);
    }

    public static final int ceTXybVl(PaytmButton paytmButton) {
        return Yc.N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmButton, Kc.AAnYcst.btnMediumVerticalPadding);
    }

    public static final int d3penA(PaytmButton paytmButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmButton, Kc.LNd998w.btn_medium_min_height);
    }

    public static final int eTQUrp(PaytmButton paytmButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmButton, Kc.LNd998w.btn_large_icon_padding);
    }

    public static final int egsKh(PaytmButton paytmButton) {
        return Yc.N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmButton, Kc.AAnYcst.btnMediumHorizontalPadding);
    }

    public static final int fIz14cTt(PaytmButton paytmButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmButton, Kc.LNd998w.btn_small_icon_size);
    }

    public static final int fk0tr(PaytmButton paytmButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmButton, Kc.LNd998w.btn_large_min_height);
    }

    public static final int gA0EO(PaytmButton paytmButton) {
        return Yc.N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmButton, Kc.AAnYcst.btnLargeHorizontalPadding);
    }

    private final int getIconOnlyPadding() {
        return ((Number) this.iconOnlyPadding.getValue()).intValue();
    }

    private final int getLargeCornerRadius() {
        return ((Number) this.largeCornerRadius.getValue()).intValue();
    }

    private final int getLargeIconPadding() {
        return ((Number) this.largeIconPadding.getValue()).intValue();
    }

    private final int getLargeIconSize() {
        return ((Number) this.largeIconSize.getValue()).intValue();
    }

    private final int getLargePaddingHorizontal() {
        return ((Number) this.largePaddingHorizontal.getValue()).intValue();
    }

    private final int getLargeSizeMinHeight() {
        return ((Number) this.largeSizeMinHeight.getValue()).intValue();
    }

    private final int getMediumIconPadding() {
        return ((Number) this.mediumIconPadding.getValue()).intValue();
    }

    private final int getMediumPaddingHorizontal() {
        return ((Number) this.mediumPaddingHorizontal.getValue()).intValue();
    }

    private final int getMediumPaddingVertical() {
        return ((Number) this.mediumPaddingVertical.getValue()).intValue();
    }

    private final int getMediumSizeMinHeight() {
        return ((Number) this.mediumSizeMinHeight.getValue()).intValue();
    }

    private final int getSmallCornerRadius() {
        return ((Number) this.smallCornerRadius.getValue()).intValue();
    }

    private final int getSmallIconOnlyPadding() {
        return ((Number) this.smallIconOnlyPadding.getValue()).intValue();
    }

    private final int getSmallIconPadding() {
        return ((Number) this.smallIconPadding.getValue()).intValue();
    }

    private final int getSmallIconSize() {
        return ((Number) this.smallIconSize.getValue()).intValue();
    }

    private final int getSmallPaddingHorizontal() {
        return ((Number) this.smallPaddingHorizontal.getValue()).intValue();
    }

    private final int getSmallPaddingVertical() {
        return ((Number) this.smallPaddingVertical.getValue()).intValue();
    }

    private final int getSmallSizeMinHeight() {
        return ((Number) this.smallSizeMinHeight.getValue()).intValue();
    }

    public static final int jdF33N(PaytmButton paytmButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmButton, Kc.LNd998w.btn_large_icon_size);
    }

    public static final int m7KrVcu(PaytmButton paytmButton) {
        return Yc.N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmButton, Kc.AAnYcst.btnSmallVerticalPadding);
    }

    public static final int nyeBEo(PaytmButton paytmButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmButton, Kc.LNd998w.btn_large_corner_radius);
    }

    public static final int rrOpSI(PaytmButton paytmButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmButton, Kc.LNd998w.btn_small_min_height);
    }

    public static final int sVizei(PaytmButton paytmButton) {
        return Yc.N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmButton, Kc.AAnYcst.btnSmallHorizontalPadding);
    }

    private final void setButtonSizeForIconOnly(int size) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = size == 1 ? getMediumSizeMinHeight() : getSmallSizeMinHeight();
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = size == 1 ? getMediumSizeMinHeight() : getSmallSizeMinHeight();
        }
    }

    public static /* synthetic */ void setButtonStyle$default(PaytmButton paytmButton, int i10, int i11, int i12, boolean z10, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = paytmButton.emphasis;
        }
        if ((i13 & 2) != 0) {
            i11 = paytmButton.size;
        }
        if ((i13 & 4) != 0) {
            i12 = paytmButton.iconPosition;
        }
        if ((i13 & 8) != 0) {
            z10 = paytmButton.enabled;
        }
        paytmButton.setButtonStyle(i10, i11, i12, z10);
    }

    private final void setIconProperties(int iconPosition) {
        int mediumIconPadding;
        super.setIconSize(this.size == 0 ? getLargeIconSize() : getSmallIconSize());
        if (iconPosition == 0 || iconPosition == 1) {
            int i10 = this.size;
            if (i10 == 0) {
                mediumIconPadding = getLargeIconPadding();
            } else {
                mediumIconPadding = i10 == 1 ? getMediumIconPadding() : getSmallIconPadding();
            }
            super.setIconPadding(mediumIconPadding);
        } else {
            super.setIconPadding(0);
        }
        if (iconPosition == 0) {
            super.setIconGravity(2);
            return;
        }
        if (iconPosition == 1) {
            super.setIconGravity(4);
            return;
        }
        if (iconPosition == 2) {
            setIcon(null);
        } else if (iconPosition != 3) {
            setIcon(null);
        } else {
            setText("");
        }
    }

    private final void setMeasurement(boolean isSizeLarge) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = isSizeLarge ? -1 : -2;
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = -2;
        }
    }

    private final void setSizeProperties(int size) {
        if (size == 0) {
            setMeasurement(true);
            super.setMinimumHeight(getLargeSizeMinHeight());
            super.setCornerRadius(getLargeCornerRadius());
            super.setTextAppearance(getContext(), this.textAppearanceTitle4SemiBold);
        } else if (size == 1) {
            if (this.iconPosition == 3) {
                setButtonSizeForIconOnly(1);
            } else {
                setMeasurement(false);
                super.setTextAppearance(getContext(), this.textAppearanceSubtextSemiBold);
            }
            super.setMinimumHeight(getMediumSizeMinHeight());
            super.setCornerRadius(getSmallCornerRadius());
        } else if (size != 2) {
            setSizeProperties(0);
        } else {
            if (this.iconPosition == 3) {
                setButtonSizeForIconOnly(2);
            } else {
                setMeasurement(false);
                super.setTextAppearance(getContext(), this.textAppearanceSubtextSemiBold);
            }
            super.setMinimumHeight(getSmallSizeMinHeight());
            super.setCornerRadius(getSmallCornerRadius());
        }
        if (size == 1) {
            int iconOnlyPadding = this.iconPosition == 3 ? getIconOnlyPadding() : getMediumPaddingHorizontal();
            int iconOnlyPadding2 = this.iconPosition == 3 ? getIconOnlyPadding() : getMediumPaddingVertical();
            super.setPadding(iconOnlyPadding, iconOnlyPadding2, iconOnlyPadding, iconOnlyPadding2);
        } else {
            if (size != 2) {
                super.setPadding(getLargePaddingHorizontal(), 0, getLargePaddingHorizontal(), 0);
                return;
            }
            int smallIconOnlyPadding = this.iconPosition == 3 ? getSmallIconOnlyPadding() : getSmallPaddingHorizontal();
            int smallIconOnlyPadding2 = this.iconPosition == 3 ? getSmallIconOnlyPadding() : getSmallPaddingVertical();
            super.setPadding(smallIconOnlyPadding, smallIconOnlyPadding2, smallIconOnlyPadding, smallIconOnlyPadding2);
        }
    }

    public static final int sgXstV(PaytmButton paytmButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmButton, Kc.LNd998w.btn_small_corner_radius);
    }

    public static final int wtGiK9b(PaytmButton paytmButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmButton, Kc.LNd998w.btn_large_icon_padding);
    }

    public static final int ydGaB1bU(PaytmButton paytmButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmButton, Kc.LNd998w.btn_small_icon_only_padding);
    }

    public static final int z3luKc(PaytmButton paytmButton) {
        return Pc.W7Cnq5.aXYSYCVY(paytmButton, Kc.LNd998w.btn_medium_icon_padding);
    }

    public final void f4bPf() {
        this.enabled = isEnabled();
        setGravity(17);
        setAllCaps(false);
        super.setMinimumWidth(Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.btn_small_min_height));
        setInsetTop(0);
        setInsetBottom(0);
        setElevation(0.0f);
        setStateListAnimator(null);
    }

    public final int getEmphasis() {
        return this.emphasis;
    }

    public final int getIconPosition() {
        return this.iconPosition;
    }

    public final int getSize() {
        return this.size;
    }

    public final void myMyVU(int emphasis, boolean isEnabled) {
        int i10;
        int i11;
        int i12;
        setStrokeWidth(0);
        if (emphasis == 0) {
            i10 = isEnabled ? Kc.AAnYcst.backgroundPrimaryStrong : Kc.AAnYcst.backgroundNeutralWeak;
            i11 = isEnabled ? Kc.AAnYcst.textUniversalStrong : Kc.AAnYcst.textNeutralMedium;
            i12 = Kc.AAnYcst.bgButtonPressed;
        } else if (emphasis != 1) {
            if (this.size != 0) {
                setStrokeColor(ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(this, isEnabled ? Kc.AAnYcst.borderNeutralMedium : Kc.AAnYcst.borderNeutralWeak)));
                setStrokeWidth(Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.btn_border_stroke_width));
            }
            i10 = Kc.AAnYcst.backgroundNeutralInverse;
            if (isEnabled) {
                i11 = this.size == 0 ? Kc.AAnYcst.textPrimaryStrong : Kc.AAnYcst.textNeutralStrong;
            } else {
                i11 = Kc.AAnYcst.textNeutralMedium;
            }
            i12 = Kc.AAnYcst.backgroundPrimaryWeak;
        } else {
            setStrokeColor(ColorStateList.valueOf(Yc.XbU7b.eszJ2B0a.eLbhX59K(this, isEnabled ? Kc.AAnYcst.borderPrimaryStrong : Kc.AAnYcst.borderNeutralWeak)));
            setStrokeWidth(Pc.W7Cnq5.aXYSYCVY(this, Kc.LNd998w.btn_border_stroke_width));
            i10 = Kc.AAnYcst.transparent;
            i11 = isEnabled ? Kc.AAnYcst.textPrimaryStrong : Kc.AAnYcst.textNeutralWeak;
            i12 = Kc.AAnYcst.backgroundPrimaryWeak;
        }
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(xbU7b.eLbhX59K(this, i11));
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        super.setBackgroundTintList(ColorStateList.valueOf(xbU7b.eLbhX59K(this, i10)));
        super.setTextColor(colorStateListValueOf);
        super.setIconTint(colorStateListValueOf);
        if (this.enabled) {
            super.setRippleColor(ColorStateList.valueOf(xbU7b.eLbhX59K(this, i12)));
        }
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void setAllCaps(boolean allCaps) {
        super.setAllCaps(false);
    }

    @Override // com.google.android.material.button.MaterialButton, android.view.View
    public void setBackground(Drawable background) {
        Intrinsics.checkNotNullParameter(background, "background");
    }

    public final void setButtonStyle(int newEmphasis, int newSize, int newIconPosition, boolean newEnabledState) {
        this.emphasis = newEmphasis;
        this.size = newSize;
        this.iconPosition = newIconPosition;
        this.enabled = newEnabledState;
        if (newSize == 0 && newIconPosition == 3) {
            throw Yc.RFQ3AA8.eszJ2B0a.aXYSYCVY("Does not support large size with icon only configuration");
        }
        setSizeProperties(newSize);
        setIconProperties(this.iconPosition);
        myMyVU(this.emphasis, this.enabled);
        requestLayout();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean enabled) {
        setButtonStyle(this.emphasis, this.size, this.iconPosition, enabled);
    }

    @Override // android.widget.TextView
    public void setGravity(int gravity) {
        super.setGravity(17);
    }

    @Override // com.google.android.material.button.MaterialButton
    public void setIconPadding(int iconPadding) {
        int mediumIconPadding;
        int i10 = this.size;
        if (i10 == 0) {
            mediumIconPadding = getLargeIconPadding();
        } else {
            mediumIconPadding = i10 == 1 ? getMediumIconPadding() : getSmallIconPadding();
        }
        super.setIconPadding(mediumIconPadding);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int resId) {
        super.setTextAppearance(getContext(), this.textAppearanceTitle4SemiBold);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void setTextAppearance(Context context, int resId) {
        super.setTextAppearance(context, this.textAppearanceTitle4SemiBold);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        myMyVU(this.emphasis, this.enabled);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void setTextSize(int unit, float size) {
    }

    public /* synthetic */ PaytmButton(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? Kc.AAnYcst.materialButtonStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.enabled = true;
        this.iconPosition = 2;
        this.largeCornerRadius = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.YcaGN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.nyeBEo(this.njNibPNp));
            }
        });
        this.largeIconPadding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.Q5YIo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.wtGiK9b(this.njNibPNp));
            }
        });
        this.largeIconSize = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.CuakH3s9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.jdF33N(this.njNibPNp));
            }
        });
        this.largePaddingHorizontal = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.CWlPQz9u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.gA0EO(this.njNibPNp));
            }
        });
        this.mediumPaddingHorizontal = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.BgOcqi
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.egsKh(this.njNibPNp));
            }
        });
        this.mediumPaddingVertical = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.FsJiNjAN
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.ceTXybVl(this.njNibPNp));
            }
        });
        this.smallCornerRadius = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.Kuh1mAB7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.sgXstV(this.njNibPNp));
            }
        });
        this.smallIconPadding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.ECK8f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.aNB31q(this.njNibPNp));
            }
        });
        this.mediumIconPadding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.ZTkvew3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.z3luKc(this.njNibPNp));
            }
        });
        this.smallIconSize = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.ZQB7k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.fIz14cTt(this.njNibPNp));
            }
        });
        this.iconOnlyPadding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.AL02fFI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.eTQUrp(this.njNibPNp));
            }
        });
        this.smallIconOnlyPadding = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.VX4rr
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.ydGaB1bU(this.njNibPNp));
            }
        });
        this.largeSizeMinHeight = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.ZnYtB8l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.fk0tr(this.njNibPNp));
            }
        });
        this.mediumSizeMinHeight = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.DrXCNOo9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.d3penA(this.njNibPNp));
            }
        });
        this.smallPaddingHorizontal = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.B7egvu
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.sVizei(this.njNibPNp));
            }
        });
        this.smallPaddingVertical = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.Db8eU7XV
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.m7KrVcu(this.njNibPNp));
            }
        });
        this.smallSizeMinHeight = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.TPlO3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButton.rrOpSI(this.njNibPNp));
            }
        });
        Yc.N1vNRFSd n1vNRFSd = Yc.N1vNRFSd.eszJ2B0a;
        this.textAppearanceTitle4SemiBold = n1vNRFSd.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceTitle4SemiBold);
        this.textAppearanceSubtextSemiBold = n1vNRFSd.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceSubTextSemiBold);
        f4bPf();
        int[] PaytmButton = Kc.Bv3FS.PaytmButton;
        Intrinsics.checkNotNullExpressionValue(PaytmButton, "PaytmButton");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmButton, 0, 0);
        setButtonStyle(typedArrayObtainStyledAttributes.getInt(Kc.Bv3FS.PaytmButton_emphasis, 0), typedArrayObtainStyledAttributes.getInt(Kc.Bv3FS.PaytmButton_size, 0), typedArrayObtainStyledAttributes.getInt(Kc.Bv3FS.PaytmButton_iconPosition, 2), isEnabled());
        typedArrayObtainStyledAttributes.recycle();
    }

    private static /* synthetic */ void getEmphasis$annotations() {
    }

    private static /* synthetic */ void getIconPosition$annotations() {
    }

    private static /* synthetic */ void getSize$annotations() {
    }

    @Override // com.google.android.material.button.MaterialButton, android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // com.google.android.material.button.MaterialButton, androidx.appcompat.widget.AppCompatButton, android.view.View
    public void setBackgroundResource(int resId) {
    }

    @Override // com.google.android.material.button.MaterialButton, android.view.View
    public void setBackgroundTintList(ColorStateList tintList) {
    }

    @Override // com.google.android.material.button.MaterialButton
    public void setCornerRadius(int cornerRadius) {
    }

    @Override // android.widget.TextView
    public void setHeight(int pixels) {
    }

    @Override // com.google.android.material.button.MaterialButton
    public void setIconGravity(int iconGravity) {
    }

    @Override // com.google.android.material.button.MaterialButton
    public void setIconSize(int iconSize) {
    }

    @Override // com.google.android.material.button.MaterialButton
    public void setIconTint(ColorStateList iconTint) {
    }

    @Override // android.widget.TextView
    public void setLineHeight(int lineHeight) {
    }

    @Override // android.widget.TextView
    public void setMaxHeight(int maxPixels) {
    }

    @Override // android.widget.TextView
    public void setMaxLines(int maxLines) {
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int maxPixels) {
    }

    @Override // android.widget.TextView
    public void setMinHeight(int minPixels) {
    }

    @Override // android.widget.TextView
    public void setMinLines(int minLines) {
    }

    @Override // android.widget.TextView
    public void setMinWidth(int minPixels) {
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
    }

    @Override // android.view.View
    public void setMinimumWidth(int minWidth) {
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
    }

    @Override // android.widget.TextView
    public void setTextSize(float size) {
    }

    @Override // android.widget.TextView
    public void setWidth(int pixels) {
    }

    @Override // android.widget.TextView
    public void setCompoundDrawables(Drawable left, Drawable top, Drawable right, Drawable bottom) {
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int start, int top, int end, int bottom) {
    }
}
