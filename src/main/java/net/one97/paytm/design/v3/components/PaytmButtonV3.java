package net.one97.paytm.design.v3.components;

import Ac.RFQ3AA8;
import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.LNd998w;
import Pc.W7Cnq5;
import Yc.N1vNRFSd;
import Yc.XbU7b;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ViewGroup;
import com.google.android.material.button.MaterialButton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.v3.components.PaytmButtonV3;
import net.one97.storefront.utils.SFConstants;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0007\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\bE\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0017\u0010\u0014J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u001c\u0010\u001aJ5\u0010!\u001a\u00020\n2\b\b\u0002\u0010\u001d\u001a\u00020\u00062\b\b\u0002\u0010\u001e\u001a\u00020\u00062\b\b\u0002\u0010\u001f\u001a\u00020\u00062\b\b\u0002\u0010 \u001a\u00020\u000e¢\u0006\u0004\b!\u0010\"J\r\u0010#\u001a\u00020\u0006¢\u0006\u0004\b#\u0010$J\r\u0010%\u001a\u00020\u0006¢\u0006\u0004\b%\u0010$J\r\u0010&\u001a\u00020\u0006¢\u0006\u0004\b&\u0010$J\u0017\u0010(\u001a\u00020\n2\u0006\u0010'\u001a\u00020\u0006H\u0016¢\u0006\u0004\b(\u0010\u0014J7\u0010.\u001a\u00020\n2\b\u0010*\u001a\u0004\u0018\u00010)2\b\u0010+\u001a\u0004\u0018\u00010)2\b\u0010,\u001a\u0004\u0018\u00010)2\b\u0010-\u001a\u0004\u0018\u00010)H\u0016¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\b1\u0010\u0014J\u0019\u00104\u001a\u00020\n2\b\u00103\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\b4\u00105J\u0017\u00107\u001a\u00020\n2\u0006\u00106\u001a\u00020)H\u0016¢\u0006\u0004\b7\u00108J\u0017\u0010:\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\b:\u0010\u0014J\u0017\u0010<\u001a\u00020\n2\u0006\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b<\u0010\u0014J\u0017\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\u0014J\u0017\u0010@\u001a\u00020\n2\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\u0014J\u0017\u0010A\u001a\u00020\n2\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010\u0014J!\u0010A\u001a\u00020\n2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u00100\u001a\u00020\u0006H\u0016¢\u0006\u0004\bA\u0010BJ\u0019\u0010D\u001a\u00020\n2\b\u0010C\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\bD\u00105J\u0017\u0010F\u001a\u00020\n2\u0006\u0010E\u001a\u00020\u000eH\u0016¢\u0006\u0004\bF\u0010\u001aJ\u0017\u0010H\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bH\u0010\u0014J\u0017\u0010J\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010\u0014J\u0017\u0010L\u001a\u00020\n2\u0006\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\bL\u0010\u0014J\u0017\u0010N\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u0006H\u0016¢\u0006\u0004\bN\u0010\u0014J\u0017\u0010O\u001a\u00020\n2\u0006\u0010G\u001a\u00020\u0006H\u0016¢\u0006\u0004\bO\u0010\u0014J\u0017\u0010P\u001a\u00020\n2\u0006\u0010I\u001a\u00020\u0006H\u0016¢\u0006\u0004\bP\u0010\u0014J\u0017\u0010R\u001a\u00020\n2\u0006\u0010Q\u001a\u00020\u0006H\u0016¢\u0006\u0004\bR\u0010\u0014J\u0017\u0010S\u001a\u00020\n2\u0006\u0010M\u001a\u00020\u0006H\u0016¢\u0006\u0004\bS\u0010\u0014J\u0017\u0010U\u001a\u00020\n2\u0006\u0010T\u001a\u00020\u0006H\u0016¢\u0006\u0004\bU\u0010\u0014J\u0017\u0010W\u001a\u00020\n2\u0006\u0010V\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010\u0014J\u0019\u0010Y\u001a\u00020\n2\b\u0010X\u001a\u0004\u0018\u000102H\u0016¢\u0006\u0004\bY\u00105J\u0017\u0010[\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020ZH\u0016¢\u0006\u0004\b[\u0010\\J\u001f\u0010[\u001a\u00020\n2\u0006\u0010]\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020ZH\u0016¢\u0006\u0004\b[\u0010^J\u0017\u0010D\u001a\u00020\n2\u0006\u00109\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\u0014J\u0017\u0010`\u001a\u00020\n2\u0006\u0010_\u001a\u00020\u0006H\u0016¢\u0006\u0004\b`\u0010\u0014J/\u0010a\u001a\u00020\n2\u0006\u0010*\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\u0006\u0010,\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\ba\u0010bJ/\u0010e\u001a\u00020\n2\u0006\u0010c\u001a\u00020\u00062\u0006\u0010+\u001a\u00020\u00062\u0006\u0010d\u001a\u00020\u00062\u0006\u0010-\u001a\u00020\u0006H\u0016¢\u0006\u0004\be\u0010bJ\u0017\u0010g\u001a\u00020\n2\u0006\u0010f\u001a\u00020\u0006H\u0016¢\u0006\u0004\bg\u0010\u0014J\u0017\u0010i\u001a\u00020\n2\u0006\u0010h\u001a\u00020\u000eH\u0016¢\u0006\u0004\bi\u0010\u001aJ\u0019\u0010l\u001a\u00020\n2\b\u0010k\u001a\u0004\u0018\u00010jH\u0016¢\u0006\u0004\bl\u0010mR\u001c\u0010\r\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bn\u0010o\u0012\u0004\bp\u0010\fR\u001c\u0010\u0012\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bq\u0010o\u0012\u0004\br\u0010\fR\u0016\u0010\u001b\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010tR\u001c\u0010\u0015\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\f\n\u0004\bu\u0010o\u0012\u0004\bv\u0010\fR\u001b\u0010z\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\by\u0010$R\u001b\u0010}\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b{\u0010x\u001a\u0004\b|\u0010$R\u001c\u0010\u0080\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b~\u0010x\u001a\u0004\b\u007f\u0010$R\u001e\u0010\u0083\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0081\u0001\u0010x\u001a\u0005\b\u0082\u0001\u0010$R\u001e\u0010\u0086\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0084\u0001\u0010x\u001a\u0005\b\u0085\u0001\u0010$R\u001e\u0010\u0089\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0087\u0001\u0010x\u001a\u0005\b\u0088\u0001\u0010$R\u001e\u0010\u008c\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u008a\u0001\u0010x\u001a\u0005\b\u008b\u0001\u0010$R\u001e\u0010\u008f\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u008d\u0001\u0010x\u001a\u0005\b\u008e\u0001\u0010$R\u001e\u0010\u0092\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0090\u0001\u0010x\u001a\u0005\b\u0091\u0001\u0010$R\u001e\u0010\u0095\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0093\u0001\u0010x\u001a\u0005\b\u0094\u0001\u0010$R\u001e\u0010\u0098\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0096\u0001\u0010x\u001a\u0005\b\u0097\u0001\u0010$R\u001e\u0010\u009b\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u0099\u0001\u0010x\u001a\u0005\b\u009a\u0001\u0010$R\u001e\u0010\u009e\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u009c\u0001\u0010x\u001a\u0005\b\u009d\u0001\u0010$R\u001e\u0010¡\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b\u009f\u0001\u0010x\u001a\u0005\b \u0001\u0010$R\u001e\u0010¤\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b¢\u0001\u0010x\u001a\u0005\b£\u0001\u0010$R\u001e\u0010§\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b¥\u0001\u0010x\u001a\u0005\b¦\u0001\u0010$R\u001e\u0010ª\u0001\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\u000e\n\u0005\b¨\u0001\u0010x\u001a\u0005\b©\u0001\u0010$R\u0016\u0010¬\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b«\u0001\u0010oR\u0016\u0010®\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u00ad\u0001\u0010o¨\u0006¯\u0001"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmButtonV3;", "Lcom/google/android/material/button/MaterialButton;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "myMyVU", "()V", "buttonType", "", "isEnabled", "f4bPf", "(IZ)V", "size", "setSizeProperties", "(I)V", "iconPosition", "setIconProperties", "setButtonSizeForIconOnly", "isSizeLarge", "setMeasurement", "(Z)V", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setEnabled", "newButtonType", "newSize", "newIconPosition", "newEnabledState", "setButtonStyle", "(IIIZ)V", "getSize", "()I", "getButtonType", "getIconPosition", "gravity", "setGravity", "Landroid/graphics/drawable/Drawable;", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setCompoundDrawables", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "resId", "setBackgroundResource", "Landroid/content/res/ColorStateList;", "tintList", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "background", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "color", "setBackgroundColor", "cornerRadius", "setCornerRadius", "iconSize", "setIconSize", "iconPadding", "setIconPadding", "setTextAppearance", "(Landroid/content/Context;I)V", "colors", "setTextColor", "allCaps", "setAllCaps", "pixels", "setWidth", "minPixels", "setMinWidth", "minWidth", "setMinimumWidth", "maxPixels", "setMaxWidth", "setHeight", "setMinHeight", "minHeight", "setMinimumHeight", "setMaxHeight", "lineHeight", "setLineHeight", "minLines", "setMinLines", "iconTint", "setIconTint", "", "setTextSize", "(F)V", RFQ3AA8.GTM_EVENT_UNIT_LABEL, "(IF)V", "iconGravity", "setIconGravity", "setPadding", "(IIII)V", "start", "end", "setPaddingRelative", "maxLines", "setMaxLines", "singleLine", "setSingleLine", "Landroid/text/TextUtils$TruncateAt;", "where", "setEllipsize", "(Landroid/text/TextUtils$TruncateAt;)V", "nhkrxQ", "I", "getButtonType$annotations", "gzG2nSGx", "getSize$annotations", "aunfN", "Z", "lxTJQA", "getIconPosition$annotations", "c7YX1WU9", "Lkotlin/Lazy;", "getV3CornerRadius", "v3CornerRadius", "unpHX", "getLargeIconPadding", "largeIconPadding", "jac3rpKK", "getLargeIconSize", "largeIconSize", "egwiL", "getLargePaddingHorizontal", "largePaddingHorizontal", "hPPIn", "getMediumPaddingHorizontal", "mediumPaddingHorizontal", "tEbMphw", "getMediumPaddingVertical", "mediumPaddingVertical", "vzUOf", "getSmallIconPadding", "smallIconPadding", "tsE7SX", "getMediumIconPadding", "mediumIconPadding", "rNBr2J6", "getSmallIconSize", "smallIconSize", "gWHlGdCk", "getLargeIconOnlyPadding", "largeIconOnlyPadding", "mmRtg", "getIconOnlyPadding", "iconOnlyPadding", "iAc5tE", "getSmallIconOnlyPadding", "smallIconOnlyPadding", "jjhZYMmG", "getLargeSizeMinHeight", "largeSizeMinHeight", "xDFeab8G", "getMediumSizeMinHeight", "mediumSizeMinHeight", "kTQyJgB", "getSmallPaddingHorizontal", "smallPaddingHorizontal", "qfNLGfG", "getSmallPaddingVertical", "smallPaddingVertical", "iKLSkMU1", "getSmallSizeMinHeight", "smallSizeMinHeight", "pl7gz", "textAppearanceTitle4SemiBold", "dUMDR3", "textAppearanceSubtextSemiBold", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmButtonV3 extends MaterialButton {

    /* JADX INFO: renamed from: aunfN, reason: from kotlin metadata */
    public boolean enabled;

    /* JADX INFO: renamed from: c7YX1WU9, reason: from kotlin metadata */
    public final Lazy v3CornerRadius;

    /* JADX INFO: renamed from: dUMDR3, reason: from kotlin metadata */
    public final int textAppearanceSubtextSemiBold;

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final Lazy largePaddingHorizontal;

    /* JADX INFO: renamed from: gWHlGdCk, reason: from kotlin metadata */
    public final Lazy largeIconOnlyPadding;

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
    public int buttonType;

    /* JADX INFO: renamed from: pl7gz, reason: from kotlin metadata */
    public final int textAppearanceTitle4SemiBold;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public final Lazy smallPaddingVertical;

    /* JADX INFO: renamed from: rNBr2J6, reason: from kotlin metadata */
    public final Lazy smallIconSize;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public final Lazy mediumPaddingVertical;

    /* JADX INFO: renamed from: tsE7SX, reason: from kotlin metadata */
    public final Lazy mediumIconPadding;

    /* JADX INFO: renamed from: unpHX, reason: from kotlin metadata */
    public final Lazy largeIconPadding;

    /* JADX INFO: renamed from: vzUOf, reason: from kotlin metadata */
    public final Lazy smallIconPadding;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public final Lazy mediumSizeMinHeight;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmButtonV3(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final int aNB31q(PaytmButtonV3 paytmButtonV3) {
        return W7Cnq5.aXYSYCVY(paytmButtonV3, LNd998w.btn_small_icon_size);
    }

    public static final int ceTXybVl(PaytmButtonV3 paytmButtonV3) {
        return N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmButtonV3, AAnYcst.btnMediumVerticalPadding);
    }

    public static final int d3penA(PaytmButtonV3 paytmButtonV3) {
        return W7Cnq5.aXYSYCVY(paytmButtonV3, LNd998w.btn_medium_min_height);
    }

    public static final int eTQUrp(PaytmButtonV3 paytmButtonV3) {
        return W7Cnq5.aXYSYCVY(paytmButtonV3, LNd998w.btn_large_icon_padding);
    }

    public static final int egsKh(PaytmButtonV3 paytmButtonV3) {
        return N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmButtonV3, AAnYcst.btnMediumHorizontalPadding);
    }

    public static final int fIz14cTt(PaytmButtonV3 paytmButtonV3) {
        return N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmButtonV3, AAnYcst.btnSmallHorizontalPadding);
    }

    public static final int fk0tr(PaytmButtonV3 paytmButtonV3) {
        return W7Cnq5.aXYSYCVY(paytmButtonV3, LNd998w.btn_large_min_height);
    }

    public static final int gA0EO(PaytmButtonV3 paytmButtonV3) {
        return N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmButtonV3, AAnYcst.btnLargeHorizontalPadding);
    }

    private final int getIconOnlyPadding() {
        return ((Number) this.iconOnlyPadding.getValue()).intValue();
    }

    private final int getLargeIconOnlyPadding() {
        return ((Number) this.largeIconOnlyPadding.getValue()).intValue();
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

    private final int getV3CornerRadius() {
        return ((Number) this.v3CornerRadius.getValue()).intValue();
    }

    public static final int jdF33N(PaytmButtonV3 paytmButtonV3) {
        return W7Cnq5.aXYSYCVY(paytmButtonV3, LNd998w.btn_large_icon_size);
    }

    public static final int m7KrVcu(PaytmButtonV3 paytmButtonV3) {
        return W7Cnq5.aXYSYCVY(paytmButtonV3, LNd998w.btn_small_min_height);
    }

    private final void myMyVU() {
        this.enabled = isEnabled();
        setGravity(17);
        setAllCaps(false);
        super.setMinimumWidth(W7Cnq5.aXYSYCVY(this, LNd998w.btn_small_min_height));
        setInsetTop(0);
        setInsetBottom(0);
        setElevation(0.0f);
        setStateListAnimator(null);
        setSingleLine(true);
        setEllipsize(TextUtils.TruncateAt.END);
    }

    public static final int nyeBEo(PaytmButtonV3 paytmButtonV3) {
        return W7Cnq5.aXYSYCVY(paytmButtonV3, LNd998w.btn_large_icon_padding);
    }

    public static final int rrOpSI(PaytmButtonV3 paytmButtonV3) {
        return W7Cnq5.aXYSYCVY(paytmButtonV3, LNd998w.v3_btn_corner_radius);
    }

    public static final int sVizei(PaytmButtonV3 paytmButtonV3) {
        return N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmButtonV3, AAnYcst.btnSmallVerticalPadding);
    }

    private final void setButtonSizeForIconOnly(int size) {
        int largeSizeMinHeight;
        int largeSizeMinHeight2;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            if (size != 0) {
                largeSizeMinHeight2 = size != 1 ? getSmallSizeMinHeight() : getMediumSizeMinHeight();
            } else {
                largeSizeMinHeight2 = getLargeSizeMinHeight();
            }
            layoutParams.width = largeSizeMinHeight2;
        }
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 != null) {
            if (size != 0) {
                largeSizeMinHeight = size != 1 ? getSmallSizeMinHeight() : getMediumSizeMinHeight();
            } else {
                largeSizeMinHeight = getLargeSizeMinHeight();
            }
            layoutParams2.height = largeSizeMinHeight;
        }
    }

    public static /* synthetic */ void setButtonStyle$default(PaytmButtonV3 paytmButtonV3, int i10, int i11, int i12, boolean z10, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = paytmButtonV3.buttonType;
        }
        if ((i13 & 2) != 0) {
            i11 = paytmButtonV3.size;
        }
        if ((i13 & 4) != 0) {
            i12 = paytmButtonV3.iconPosition;
        }
        if ((i13 & 8) != 0) {
            z10 = paytmButtonV3.enabled;
        }
        paytmButtonV3.setButtonStyle(i10, i11, i12, z10);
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
            if (this.iconPosition == 3) {
                setMeasurement(false);
                setButtonSizeForIconOnly(0);
            } else {
                setMeasurement(true);
            }
            super.setMinimumHeight(getLargeSizeMinHeight());
            super.setCornerRadius(getV3CornerRadius());
            super.setTextAppearance(getContext(), this.textAppearanceTitle4SemiBold);
        } else if (size == 1) {
            if (this.iconPosition == 3) {
                setButtonSizeForIconOnly(1);
            } else {
                setMeasurement(false);
                super.setTextAppearance(getContext(), this.textAppearanceSubtextSemiBold);
            }
            super.setMinimumHeight(getMediumSizeMinHeight());
            super.setCornerRadius(getV3CornerRadius());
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
            super.setCornerRadius(getV3CornerRadius());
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

    public static final int sgXstV(PaytmButtonV3 paytmButtonV3) {
        return W7Cnq5.aXYSYCVY(paytmButtonV3, LNd998w.btn_small_icon_only_padding);
    }

    public static final int wtGiK9b(PaytmButtonV3 paytmButtonV3) {
        return W7Cnq5.aXYSYCVY(paytmButtonV3, LNd998w.btn_large_icon_padding);
    }

    public static final int ydGaB1bU(PaytmButtonV3 paytmButtonV3) {
        return W7Cnq5.aXYSYCVY(paytmButtonV3, LNd998w.btn_small_icon_padding);
    }

    public static final int z3luKc(PaytmButtonV3 paytmButtonV3) {
        return W7Cnq5.aXYSYCVY(paytmButtonV3, LNd998w.btn_medium_icon_padding);
    }

    public final void f4bPf(int buttonType, boolean isEnabled) {
        int i10;
        int i11;
        int i12;
        setStrokeWidth(0);
        if (buttonType == 0) {
            i10 = isEnabled ? AAnYcst.backgroundPrimaryStrong : AAnYcst.backgroundNeutralWeak;
            i11 = isEnabled ? AAnYcst.textUniversalLight : AAnYcst.textNeutralMedium;
            i12 = AAnYcst.iconPrimaryMedium;
        } else if (buttonType == 1) {
            setStrokeColor(ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(this, isEnabled ? AAnYcst.borderPrimaryStrong : AAnYcst.borderNeutralWeak)));
            setStrokeWidth(W7Cnq5.aXYSYCVY(this, LNd998w.btn_border_stroke_width));
            i10 = AAnYcst.backgroundNeutralInverse;
            i11 = isEnabled ? AAnYcst.textPrimaryStrong : AAnYcst.textNeutralWeak;
            i12 = AAnYcst.buttonBackgroundPressedSecondary;
        } else if (buttonType != 3) {
            i10 = AAnYcst.transparent;
            i11 = isEnabled ? AAnYcst.textPrimaryMedium : AAnYcst.textNeutralWeak;
            i12 = AAnYcst.buttonBackgroundPressedTertiary;
        } else {
            setStrokeColor(ColorStateList.valueOf(XbU7b.eszJ2B0a.eLbhX59K(this, AAnYcst.borderOffset2Strong)));
            setStrokeWidth(W7Cnq5.aXYSYCVY(this, LNd998w.btn_border_stroke_width));
            i10 = this.enabled ? AAnYcst.backgroundOffset2Medium : AAnYcst.backgroundOffset2Weak;
            i11 = isEnabled ? AAnYcst.textPrimaryStrong : AAnYcst.textNeutralWeak;
            i12 = AAnYcst.buttonBackgroundPressedTonal;
        }
        XbU7b xbU7b = XbU7b.eszJ2B0a;
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(xbU7b.eLbhX59K(this, i11));
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        super.setBackgroundTintList(ColorStateList.valueOf(xbU7b.eLbhX59K(this, i10)));
        super.setTextColor(colorStateListValueOf);
        super.setIconTint(colorStateListValueOf);
        if (this.enabled) {
            super.setRippleColor(ColorStateList.valueOf(xbU7b.eLbhX59K(this, i12)));
        }
    }

    public final int getButtonType() {
        return this.buttonType;
    }

    public final int getIconPosition() {
        return this.iconPosition;
    }

    public final int getSize() {
        return this.size;
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void setAllCaps(boolean allCaps) {
        super.setAllCaps(false);
    }

    @Override // com.google.android.material.button.MaterialButton, android.view.View
    public void setBackground(Drawable background) {
        Intrinsics.checkNotNullParameter(background, "background");
    }

    public final void setButtonStyle(int newButtonType, int newSize, int newIconPosition, boolean newEnabledState) {
        this.buttonType = newButtonType;
        this.size = newSize;
        this.iconPosition = newIconPosition;
        this.enabled = newEnabledState;
        setSizeProperties(newSize);
        setIconProperties(this.iconPosition);
        f4bPf(this.buttonType, this.enabled);
        requestLayout();
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt where) {
        super.setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean enabled) {
        setButtonStyle(this.buttonType, this.size, this.iconPosition, enabled);
    }

    @Override // android.widget.TextView
    public void setGravity(int gravity) {
        super.setGravity(17);
    }

    @Override // com.google.android.material.button.MaterialButton
    public void setIconGravity(int iconGravity) {
        super.setIconGravity(iconGravity);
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
    public void setMaxLines(int maxLines) {
        super.setMaxLines(1);
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean singleLine) {
        super.setSingleLine(true);
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int resId) {
        super.setTextAppearance(getContext(), this.textAppearanceTitle4SemiBold);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmButtonV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void setTextAppearance(Context context, int resId) {
        super.setTextAppearance(context, this.textAppearanceTitle4SemiBold);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        f4bPf(this.buttonType, this.enabled);
    }

    @Override // androidx.appcompat.widget.AppCompatButton, android.widget.TextView
    public void setTextSize(int unit, float size) {
    }

    public /* synthetic */ PaytmButtonV3(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? AAnYcst.materialButtonStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmButtonV3(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.enabled = true;
        this.iconPosition = 2;
        this.v3CornerRadius = LazyKt.lazy(new Function0() { // from class: dd.ZQB7k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.rrOpSI(this.njNibPNp));
            }
        });
        this.largeIconPadding = LazyKt.lazy(new Function0() { // from class: dd.VaiTyLF
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.wtGiK9b(this.njNibPNp));
            }
        });
        this.largeIconSize = LazyKt.lazy(new Function0() { // from class: dd.ROakya
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.jdF33N(this.njNibPNp));
            }
        });
        this.largePaddingHorizontal = LazyKt.lazy(new Function0() { // from class: dd.AL02fFI
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.gA0EO(this.njNibPNp));
            }
        });
        this.mediumPaddingHorizontal = LazyKt.lazy(new Function0() { // from class: dd.VX4rr
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.egsKh(this.njNibPNp));
            }
        });
        this.mediumPaddingVertical = LazyKt.lazy(new Function0() { // from class: dd.ZnYtB8l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.ceTXybVl(this.njNibPNp));
            }
        });
        this.smallIconPadding = LazyKt.lazy(new Function0() { // from class: dd.DrXCNOo9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.ydGaB1bU(this.njNibPNp));
            }
        });
        this.mediumIconPadding = LazyKt.lazy(new Function0() { // from class: dd.B7egvu
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.z3luKc(this.njNibPNp));
            }
        });
        this.smallIconSize = LazyKt.lazy(new Function0() { // from class: dd.Db8eU7XV
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.aNB31q(this.njNibPNp));
            }
        });
        this.largeIconOnlyPadding = LazyKt.lazy(new Function0() { // from class: dd.TPlO3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.nyeBEo(this.njNibPNp));
            }
        });
        this.iconOnlyPadding = LazyKt.lazy(new Function0() { // from class: dd.Q5YIo
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.eTQUrp(this.njNibPNp));
            }
        });
        this.smallIconOnlyPadding = LazyKt.lazy(new Function0() { // from class: dd.CuakH3s9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.sgXstV(this.njNibPNp));
            }
        });
        this.largeSizeMinHeight = LazyKt.lazy(new Function0() { // from class: dd.IJQvNt
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.fk0tr(this.njNibPNp));
            }
        });
        this.mediumSizeMinHeight = LazyKt.lazy(new Function0() { // from class: dd.D4KLUvX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.d3penA(this.njNibPNp));
            }
        });
        this.smallPaddingHorizontal = LazyKt.lazy(new Function0() { // from class: dd.KpPYc30
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.fIz14cTt(this.njNibPNp));
            }
        });
        this.smallPaddingVertical = LazyKt.lazy(new Function0() { // from class: dd.FtRxP0tp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.sVizei(this.njNibPNp));
            }
        });
        this.smallSizeMinHeight = LazyKt.lazy(new Function0() { // from class: dd.PNhZ1c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmButtonV3.m7KrVcu(this.njNibPNp));
            }
        });
        N1vNRFSd n1vNRFSd = N1vNRFSd.eszJ2B0a;
        this.textAppearanceTitle4SemiBold = n1vNRFSd.osx7Pl0E(this, AAnYcst.paytmTextAppearanceTitle4SemiBold);
        this.textAppearanceSubtextSemiBold = n1vNRFSd.osx7Pl0E(this, AAnYcst.paytmTextAppearanceSubTextSemiBold);
        myMyVU();
        int[] PaytmButtonV3 = Bv3FS.PaytmButtonV3;
        Intrinsics.checkNotNullExpressionValue(PaytmButtonV3, "PaytmButtonV3");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmButtonV3, 0, 0);
        setButtonStyle(typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmButtonV3_v3buttonType, 0), typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmButtonV3_v3buttonSize, 0), typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmButtonV3_v3buttonIconPosition, 2), isEnabled());
        typedArrayObtainStyledAttributes.recycle();
    }

    private static /* synthetic */ void getButtonType$annotations() {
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
