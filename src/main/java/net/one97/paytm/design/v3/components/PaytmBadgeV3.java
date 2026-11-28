package net.one97.paytm.design.v3.components;

import Ac.RFQ3AA8;
import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.LNd998w;
import Kc.Lx1jI;
import Kc.N1vNRFSd;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.google.android.material.textview.MaterialTextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import ku.XbU7b;
import net.one97.paytm.design.v3.components.PaytmBadgeV3;
import net.one97.storefront.utils.SFConstants;
import p176fn.XDu.zkhTrzmEWKTQ;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u0007\n\u0002\b,\n\u0002\u0018\u0002\n\u0002\b*\b\u0007\u0018\u00002\u00020\u0001B1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u001b\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\rJ\u000f\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J#\u0010\u001d\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001f\u0010\rJ\u001f\u0010\"\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\"\u0010#J#\u0010(\u001a\u00020\u000b2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J;\u0010,\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00062\u0006\u0010*\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u00062\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010+\u001a\u00020\u0006¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020\u0017¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0006¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\u0017¢\u0006\u0004\b3\u0010\u0019J\r\u00104\u001a\u00020\u0006¢\u0006\u0004\b4\u00102J\u0017\u00106\u001a\u00020\u000b2\u0006\u00105\u001a\u00020\u0017H\u0016¢\u0006\u0004\b6\u00100J\u0019\u00109\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u000107H\u0016¢\u0006\u0004\b9\u0010:J!\u00109\u001a\u00020\u000b2\b\u00108\u001a\u0004\u0018\u0001072\u0006\u0010;\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010<J\u0017\u0010>\u001a\u00020\u000b2\u0006\u0010=\u001a\u00020\u0017H\u0016¢\u0006\u0004\b>\u00100J\u0017\u0010@\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010C\u001a\u00020\u000b2\u0006\u0010B\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010AJ\u0017\u0010E\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u0006H\u0016¢\u0006\u0004\bE\u0010AJ\u001f\u0010I\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u00062\u0006\u0010H\u001a\u00020GH\u0016¢\u0006\u0004\bI\u0010JJ\u001f\u0010L\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\bL\u0010MJ\u0017\u0010O\u001a\u00020\u000b2\u0006\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bO\u0010AJ/\u0010T\u001a\u00020\u000b2\u0006\u0010P\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u00062\u0006\u0010S\u001a\u00020\u0006H\u0016¢\u0006\u0004\bT\u0010UJ/\u0010X\u001a\u00020\u000b2\u0006\u0010V\u001a\u00020\u00062\u0006\u0010Q\u001a\u00020\u00062\u0006\u0010W\u001a\u00020\u00062\u0006\u0010S\u001a\u00020\u0006H\u0016¢\u0006\u0004\bX\u0010UJ7\u0010Y\u001a\u00020\u000b2\b\u0010P\u001a\u0004\u0018\u00010\u001a2\b\u0010Q\u001a\u0004\u0018\u00010\u001a2\b\u0010R\u001a\u0004\u0018\u00010\u001a2\b\u0010S\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bY\u0010ZJ\u0017\u0010\\\u001a\u00020\u000b2\u0006\u0010[\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\\\u0010AJ\u0017\u0010]\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u0006H\u0016¢\u0006\u0004\b]\u0010AJ\u0019\u0010_\u001a\u00020\u000b2\b\u0010^\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b_\u0010`J\u0019\u0010a\u001a\u00020\u000b2\b\u0010^\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\ba\u0010`J\u0017\u0010c\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020\u0006H\u0016¢\u0006\u0004\bc\u0010AJ\u0017\u0010d\u001a\u00020\u000b2\u0006\u0010b\u001a\u00020\u0006H\u0016¢\u0006\u0004\bd\u0010AJ\u0017\u0010f\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\u0006H\u0016¢\u0006\u0004\bf\u0010AJ\u0017\u0010h\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020\u0006H\u0016¢\u0006\u0004\bh\u0010AJ\u0017\u0010j\u001a\u00020\u000b2\u0006\u0010i\u001a\u00020\u0006H\u0016¢\u0006\u0004\bj\u0010AJ\u0017\u0010l\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020\u0006H\u0016¢\u0006\u0004\bl\u0010AJ\u0017\u0010m\u001a\u00020\u000b2\u0006\u0010e\u001a\u00020\u0006H\u0016¢\u0006\u0004\bm\u0010AJ\u0017\u0010n\u001a\u00020\u000b2\u0006\u0010g\u001a\u00020\u0006H\u0016¢\u0006\u0004\bn\u0010AJ\u0017\u0010p\u001a\u00020\u000b2\u0006\u0010o\u001a\u00020\u0006H\u0016¢\u0006\u0004\bp\u0010AJ\u0017\u0010q\u001a\u00020\u000b2\u0006\u0010k\u001a\u00020\u0006H\u0016¢\u0006\u0004\bq\u0010AJ\u0017\u0010s\u001a\u00020\u000b2\u0006\u0010r\u001a\u00020\u0006H\u0016¢\u0006\u0004\bs\u0010AJ\u0019\u0010v\u001a\u00020\u000b2\b\u0010u\u001a\u0004\u0018\u00010tH\u0016¢\u0006\u0004\bv\u0010wJ\u0017\u0010y\u001a\u00020\u000b2\b\u0010x\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\by\u0010`J\u0017\u0010{\u001a\u00020\u000b2\b\u0010z\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b{\u0010`J\r\u0010|\u001a\u00020\u000b¢\u0006\u0004\b|\u0010\rJ\u0019\u0010~\u001a\u00020\u000b2\b\u0010}\u001a\u0004\u0018\u00010$H\u0016¢\u0006\u0004\b~\u0010\u007fR \u0010\u0083\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u000f\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u0012\u0005\b\u0082\u0001\u0010\rR\u0019\u0010\u0086\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0084\u0001\u0010\u0085\u0001R \u0010\u0089\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u000f\n\u0006\b\u0087\u0001\u0010\u0081\u0001\u0012\u0005\b\u0088\u0001\u0010\rR \u0010\u008c\u0001\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u000f\n\u0006\b\u008a\u0001\u0010\u0081\u0001\u0012\u0005\b\u008b\u0001\u0010\rR\u0019\u0010\u008e\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008d\u0001\u0010\u0085\u0001R\u001b\u0010\u0091\u0001\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u008f\u0001\u0010\u0090\u0001R\u0019\u0010\u0093\u0001\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0092\u0001\u0010\u0085\u0001R\u0017\u0010\u0095\u0001\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0094\u0001\u0010\u0081\u0001R \u0010\u009a\u0001\u001a\u00020G8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R \u0010\u009d\u0001\u001a\u00020G8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u009b\u0001\u0010\u0097\u0001\u001a\u0006\b\u009c\u0001\u0010\u0099\u0001¨\u0006\u009e\u0001"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmBadgeV3;", "Lcom/google/android/material/textview/MaterialTextView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "defStyleRes", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;II)V", "", "oyaOvpOs", "()V", "eImdmIyv", "rtsRj", "Lkotlin/Pair;", "getBgTextColor", "()Lkotlin/Pair;", "", "getProcessedText", "()Ljava/lang/String;", "n84TFkA9", "", "rJCQt16", "()Z", "Landroid/graphics/drawable/Drawable;", "drawable", "isStartIcon", "bsO5Vo", "(Landroid/graphics/drawable/Drawable;Z)V", "c1pvtY", "widthMeasureSpec", "heightMeasureSpec", "onMeasure", "(II)V", "", "text", "Landroid/widget/TextView$BufferType;", "type", "setText", "(Ljava/lang/CharSequence;Landroid/widget/TextView$BufferType;)V", "isMuted", "iconPosition", "setBadgeStyle", "(IZILandroid/graphics/drawable/Drawable;I)V", "disabled", "setDisabled", "(Z)V", "getBadgeContext", "()I", "getBadgeIsMuted", "getBadgeType", "singleLine", "setSingleLine", "Landroid/graphics/Typeface;", "tf", "setTypeface", "(Landroid/graphics/Typeface;)V", "style", "(Landroid/graphics/Typeface;I)V", "allCaps", "setAllCaps", "lines", "setLines", "(I)V", "minLines", "setMinLines", "maxLines", "setMaxLines", RFQ3AA8.GTM_EVENT_UNIT_LABEL, "", "size", "setTextSize", "(IF)V", "resId", "setTextAppearance", "(Landroid/content/Context;I)V", "gravity", "setGravity", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setPadding", "(IIII)V", "start", "end", "setPaddingRelative", "setCompoundDrawables", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "pad", "setCompoundDrawablePadding", "setBackgroundResource", "background", "setBackgroundDrawable", "(Landroid/graphics/drawable/Drawable;)V", "setBackground", "color", "setBackgroundColor", "setTextColor", "pixels", "setWidth", "minPixels", "setMinWidth", "minWidth", "setMinimumWidth", "maxPixels", "setMaxWidth", "setHeight", "setMinHeight", "minHeight", "setMinimumHeight", "setMaxHeight", "lineHeight", "setLineHeight", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "startDrawable", "setStartIcon", "endDrawable", "setEndIcon", "yxejkub", "contentDescription", "setContentDescription", "(Ljava/lang/CharSequence;)V", "njNibPNp", "I", "getBadgeContext$annotations", "badgeContext", "vo5p9AUA", "Z", "badgeIsMuted", "gmzPK", "getBadgeType$annotations", "badgeType", "zYD7SXW6", "getBadgeIconPosition$annotations", "badgeIconPosition", "xINpNt2d", "badgeIsDisabled", "fdmP9GD", "Landroid/graphics/drawable/Drawable;", "badgeDrawable", "vskcqLTQ", "isBadgeUIUpdated", "pz7TsV", "textAppearanceCaption", "dNE3s", "Lkotlin/Lazy;", "getDimen", "()F", "dimen", "i2VlO", "getPaddingForDrawable", "paddingForDrawable", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmBadgeV3 extends MaterialTextView {

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy dimen;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Drawable badgeDrawable;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public int badgeType;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy paddingForDrawable;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public int badgeContext;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final int textAppearanceCaption;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public boolean badgeIsMuted;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public boolean isBadgeUIUpdated;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public boolean badgeIsDisabled;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int badgeIconPosition;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmBadgeV3(Context context) {
        this(context, null, 0, 0, 14, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void eImdmIyv() {
        Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
    }

    private final Pair<Integer, Integer> getBgTextColor() {
        int i10;
        int i11;
        if (this.badgeIsDisabled) {
            return new Pair<>(Integer.valueOf(AAnYcst.backgroundNeutralWeak), Integer.valueOf(AAnYcst.textUniversalLight));
        }
        int i12 = this.badgeContext;
        if (i12 != -100) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        if (i12 != 4) {
                            if (this.badgeIsMuted) {
                                i10 = AAnYcst.backgroundOffset2Medium;
                                i11 = AAnYcst.textPrimaryMedium;
                            } else {
                                i10 = AAnYcst.backgroundPrimaryMedium;
                                i11 = AAnYcst.textUniversalLight;
                            }
                        } else if (this.badgeIsMuted) {
                            i10 = AAnYcst.backgroundNoticeWeak;
                            i11 = AAnYcst.badgeTextHighlight;
                        } else {
                            i10 = AAnYcst.badgeBackgroundHighlight;
                            i11 = AAnYcst.badgeTextHighlight;
                        }
                    } else if (this.badgeIsMuted) {
                        i10 = AAnYcst.backgroundPositiveWeak;
                        i11 = AAnYcst.textPositiveStrong;
                    } else {
                        i10 = AAnYcst.backgroundPositiveStrong;
                        i11 = AAnYcst.textUniversalLight;
                    }
                } else if (this.badgeIsMuted) {
                    i10 = AAnYcst.backgroundNoticeWeak;
                    i11 = AAnYcst.textNoticeStrong;
                } else {
                    i10 = AAnYcst.backgroundNoticeStrong;
                    i11 = AAnYcst.textUniversalLight;
                }
            } else if (this.badgeIsMuted) {
                i10 = AAnYcst.backgroundNegativeWeak;
                i11 = AAnYcst.textNegativeStrong;
            } else {
                i10 = AAnYcst.backgroundNegativeStrong;
                i11 = AAnYcst.textUniversalLight;
            }
        } else if (this.badgeIsMuted) {
            i10 = Kc.RFQ3AA8.chip_only_offset_badge_background;
            i11 = Kc.RFQ3AA8.chip_only_offset_badge_text_color;
        } else {
            i10 = Kc.RFQ3AA8.chip_only_badge_background;
            i11 = Kc.RFQ3AA8.chip_only_badge_text_color;
        }
        if (this.badgeType == 2) {
            i11 = i10;
        }
        return new Pair<>(Integer.valueOf(i10), Integer.valueOf(i11));
    }

    private final String getProcessedText() {
        String string;
        if (rJCQt16()) {
            CharSequence text = getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            if (text.length() > 0) {
                CharSequence text2 = getText();
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                if (Intrinsics.areEqual(String.valueOf(StringsKt.last(text2)), XbU7b.ANY_NON_NULL_MARKER)) {
                    CharSequence text3 = getText();
                    Intrinsics.checkNotNullExpressionValue(text3, "getText(...)");
                    CharSequence text4 = getText();
                    Intrinsics.checkNotNullExpressionValue(text4, "getText(...)");
                    string = text3.subSequence(0, StringsKt.getLastIndex(text4)).toString();
                } else {
                    string = getText().toString();
                }
                try {
                    return Integer.parseInt(string) > 99 ? "99+" : getText().toString();
                } catch (NumberFormatException unused) {
                    return getText().toString();
                }
            }
        }
        return getText().toString();
    }

    public static final float jAM6dcNA(Context context) {
        return context.getResources().getDimension(LNd998w.dimen_2dp);
    }

    public static final float mTWLV(Context context) {
        return context.getResources().getDimension(LNd998w.dimen_12);
    }

    private final void n84TFkA9() {
        if (getLayoutParams() != null) {
            if (!rJCQt16()) {
                getLayoutParams().width = -2;
                getLayoutParams().height = -2;
                int iRoundToInt = MathKt.roundToInt(getResources().getDimension(LNd998w.dimen_08));
                int iRoundToInt2 = MathKt.roundToInt(getResources().getDimension(LNd998w.dimen_04));
                super.setPadding(iRoundToInt, iRoundToInt2, iRoundToInt, iRoundToInt2);
                return;
            }
            int iRoundToInt3 = this.badgeType == 1 ? MathKt.roundToInt(getResources().getDimension(LNd998w.dimen_20)) : MathKt.roundToInt(getResources().getDimension(LNd998w.dimen_6dp));
            super.setPadding(0, 0, 0, 0);
            int iMax = Math.max(getMeasuredWidth(), getMeasuredHeight());
            if (iMax < iRoundToInt3) {
                setMeasuredDimension(iRoundToInt3, iRoundToInt3);
            } else {
                setMeasuredDimension(iMax, iMax);
            }
        }
    }

    private final void oyaOvpOs() {
        eImdmIyv();
        rtsRj();
        n84TFkA9();
    }

    private final void rtsRj() {
        this.isBadgeUIUpdated = true;
        Pair<Integer, Integer> bgTextColor = getBgTextColor();
        int iIntValue = bgTextColor.getFirst().intValue();
        int iIntValue2 = bgTextColor.getSecond().intValue();
        Drawable drawableOsx7Pl0E = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), rJCQt16() ? N1vNRFSd.badge_count_background_v3 : N1vNRFSd.badge_background_v3);
        if (drawableOsx7Pl0E == null) {
            return;
        }
        Drawable drawableMutate = drawableOsx7Pl0E.mutate();
        Intrinsics.checkNotNull(drawableMutate, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) drawableMutate;
        if (this.badgeContext == -100) {
            gradientDrawable.setColor(fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), iIntValue));
            super.setTextColor(fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), iIntValue2));
        } else {
            Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
            gradientDrawable.setColor(xbU7b.eLbhX59K(this, iIntValue));
            super.setTextColor(xbU7b.eLbhX59K(this, iIntValue2));
        }
        super.setBackgroundDrawable(gradientDrawable);
        setText(getProcessedText());
        setLines(1);
        setTextSize(2, 10.0f);
        yxejkub();
        int i10 = this.badgeIconPosition;
        if (i10 == 0) {
            setStartIcon(this.badgeDrawable);
        } else if (i10 == 1) {
            setEndIcon(this.badgeDrawable);
        } else if (i10 == 2) {
            yxejkub();
        }
        setGravity(17);
        invalidate();
        this.isBadgeUIUpdated = false;
    }

    public static /* synthetic */ void sMxPLer(PaytmBadgeV3 paytmBadgeV3, Drawable drawable, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        paytmBadgeV3.bsO5Vo(drawable, z10);
    }

    public static /* synthetic */ void setBadgeStyle$default(PaytmBadgeV3 paytmBadgeV3, int i10, boolean z10, int i11, Drawable drawable, int i12, int i13, Object obj) {
        if ((i13 & 8) != 0) {
            drawable = null;
        }
        Drawable drawable2 = drawable;
        if ((i13 & 16) != 0) {
            i12 = 2;
        }
        paytmBadgeV3.setBadgeStyle(i10, z10, i11, drawable2, i12);
    }

    public final void bsO5Vo(Drawable drawable, boolean isStartIcon) {
        if (drawable == null || rJCQt16()) {
            return;
        }
        drawable.setBounds(0, 0, (int) getDimen(), (int) getDimen());
        if (this.badgeContext == -100) {
            drawable.setTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), getBgTextColor().getSecond().intValue()));
        } else {
            Context context = getContext();
            Yc.RFQ3AA8 rfq3aa8 = Yc.RFQ3AA8.eszJ2B0a;
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            drawable.setTintList(fc6oya3h.RFQ3AA8.zDWsfFRp(context, rfq3aa8.zDWsfFRp(context2, getBgTextColor().getSecond().intValue())));
        }
        if (isStartIcon) {
            setCompoundDrawables(drawable, null, null, null);
        } else {
            setCompoundDrawables(null, null, drawable, null);
        }
        setCompoundDrawablePadding((int) getPaddingForDrawable());
    }

    public final int getBadgeContext() {
        return this.badgeContext;
    }

    public final boolean getBadgeIsMuted() {
        return this.badgeIsMuted;
    }

    public final int getBadgeType() {
        return this.badgeType;
    }

    public final float getDimen() {
        return ((Number) this.dimen.getValue()).floatValue();
    }

    public final float getPaddingForDrawable() {
        return ((Number) this.paddingForDrawable.getValue()).floatValue();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
        n84TFkA9();
    }

    public final boolean rJCQt16() {
        int i10 = this.badgeType;
        return i10 == 1 || i10 == 2;
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setAllCaps(boolean allCaps) {
        super.setAllCaps(false);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
        super.setBackgroundTintList(tint);
    }

    public final void setBadgeStyle(int context, boolean isMuted, int type, Drawable drawable, int iconPosition) {
        this.badgeContext = context;
        this.badgeIsMuted = isMuted;
        this.badgeType = type;
        this.badgeDrawable = drawable;
        this.badgeIconPosition = iconPosition;
        oyaOvpOs();
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int pad) {
        super.setCompoundDrawablePadding(pad);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setCompoundDrawables(Drawable left, Drawable top, Drawable right, Drawable bottom) {
        if (rJCQt16()) {
            super.setCompoundDrawables(null, null, null, null);
        } else {
            super.setCompoundDrawables(left, top, right, bottom);
        }
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence contentDescription) {
        super.setContentDescription(contentDescription);
        c1pvtY();
    }

    public final void setDisabled(boolean disabled) {
        this.badgeIsDisabled = disabled;
        oyaOvpOs();
    }

    public final void setEndIcon(Drawable endDrawable) {
        bsO5Vo(endDrawable, false);
    }

    @Override // android.widget.TextView
    public void setGravity(int gravity) {
        super.setGravity(17);
    }

    @Override // android.widget.TextView
    public void setLines(int lines) {
        super.setLines(1);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int maxLines) {
        super.setMaxLines(1);
    }

    @Override // android.widget.TextView
    public void setMinLines(int minLines) {
        super.setMinLines(1);
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean singleLine) {
        super.setSingleLine(true);
    }

    public final void setStartIcon(Drawable startDrawable) {
        sMxPLer(this, startDrawable, false, 2, null);
    }

    @Override // android.widget.TextView
    public void setText(CharSequence text, TextView.BufferType type) {
        super.setText(text, type);
        if (!this.isBadgeUIUpdated) {
            oyaOvpOs();
        }
        c1pvtY();
    }

    @Override // com.google.android.material.textview.MaterialTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextAppearance(Context context, int resId) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.setTextAppearance(context, this.textAppearanceCaption);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTextSize(int unit, float size) {
        super.setTextSize(2, 10.0f);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf2) {
        super.setTypeface(Typeface.SANS_SERIF);
    }

    public final void yxejkub() {
        this.badgeDrawable = null;
        super.setCompoundDrawables(null, null, null, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmBadgeV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public void setTypeface(Typeface tf2, int style) {
        super.setTypeface(Typeface.SANS_SERIF, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmBadgeV3(Context context, AttributeSet attributeSet, int i10) {
        this(context, attributeSet, i10, 0, 8, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final void c1pvtY() {
        String string;
        String str;
        CharSequence contentDescription = getContentDescription();
        if (contentDescription != null) {
            string = contentDescription.toString();
        } else {
            string = null;
        }
        if (string != null && !StringsKt.isBlank(string)) {
            return;
        }
        int i10 = this.badgeType;
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    str = "Badge";
                } else {
                    int i11 = this.badgeContext;
                    if (i11 != -100) {
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 == 3) {
                                    str = zkhTrzmEWKTQ.UbmF;
                                } else if (i11 != 4) {
                                    str = "Indicator";
                                } else {
                                    str = "Highlight indicator";
                                }
                            } else {
                                str = "Notice indicator";
                            }
                        } else {
                            str = "Negative indicator";
                        }
                    } else {
                        str = "Chip indicator";
                    }
                }
            } else {
                String string2 = getText().toString();
                if (string2.length() > 0) {
                    str = "Badge with count " + string2;
                } else {
                    str = "Count badge";
                }
            }
        } else {
            String string3 = getText().toString();
            if (string3.length() > 0) {
                str = "Badge: " + string3;
            } else {
                str = "Text badge";
            }
        }
        super.setContentDescription(str);
    }

    public /* synthetic */ PaytmBadgeV3(Context context, AttributeSet attributeSet, int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i12 & 2) != 0 ? null : attributeSet, (i12 & 4) != 0 ? R.attr.textViewStyle : i10, (i12 & 8) != 0 ? Lx1jI.Caption : i11);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmBadgeV3(final Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        Intrinsics.checkNotNullParameter(context, "context");
        this.badgeIconPosition = 2;
        int iOsx7Pl0E = Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(this, AAnYcst.paytmTextAppearanceCaptionRegular);
        this.textAppearanceCaption = iOsx7Pl0E;
        if (attributeSet != null) {
            setTextAppearance(context, iOsx7Pl0E);
            setGravity(17);
        }
        int[] PaytmBadge_V3 = Bv3FS.PaytmBadge_V3;
        Intrinsics.checkNotNullExpressionValue(PaytmBadge_V3, "PaytmBadge_V3");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmBadge_V3, 0, 0);
        String string = typedArrayObtainStyledAttributes.getString(Bv3FS.PaytmBadge_V3_badgeContext);
        this.badgeContext = string != null ? Integer.parseInt(string) : 0;
        this.badgeIsMuted = typedArrayObtainStyledAttributes.getBoolean(Bv3FS.PaytmBadge_V3_badgeIsMuted, false);
        this.badgeType = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmBadge_V3_badgeType, 0);
        this.badgeIconPosition = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmBadge_V3_badgeIconPosition, 2);
        oyaOvpOs();
        typedArrayObtainStyledAttributes.recycle();
        setLines(1);
        setSingleLine();
        setEllipsize(TextUtils.TruncateAt.END);
        setBackgroundTintList(null);
        this.dimen = LazyKt.lazy(new Function0() { // from class: dd.UjGBKKw
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(PaytmBadgeV3.mTWLV(context));
            }
        });
        this.paddingForDrawable = LazyKt.lazy(new Function0() { // from class: dd.QChIE25g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(PaytmBadgeV3.jAM6dcNA(context));
            }
        });
    }

    private static /* synthetic */ void getBadgeContext$annotations() {
    }

    private static /* synthetic */ void getBadgeIconPosition$annotations() {
    }

    private static /* synthetic */ void getBadgeType$annotations() {
    }

    @Override // android.view.View
    public void setBackground(Drawable background) {
    }

    @Override // android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void setBackgroundDrawable(Drawable background) {
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    public void setBackgroundResource(int resId) {
    }

    @Override // android.widget.TextView
    public void setHeight(int pixels) {
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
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
    public void setWidth(int pixels) {
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int start, int top, int end, int bottom) {
    }
}
