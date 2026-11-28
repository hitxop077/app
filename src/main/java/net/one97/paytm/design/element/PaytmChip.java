package net.one97.paytm.design.element;

import android.animation.StateListAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.google.android.material.chip.Chip;
import com.paytmbank.walletnew.utilitycommon.AddMoneyConstants;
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
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b,\n\u0002\u0010\r\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u0098\u00012\u00020\u0001:\u0002\u0099\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0012\u0010\u000eJ\u0019\u0010\u0014\u001a\u00020\f2\b\b\u0001\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\f2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001a\u0010\u0015J\u0017\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u0015J\u0019\u0010\u001e\u001a\u00020\f2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b \u0010\u0015J\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\u0015J\u0017\u0010#\u001a\u00020\f2\u0006\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b%\u0010\u0015J\u0017\u0010'\u001a\u00020\f2\u0006\u0010&\u001a\u00020\nH\u0016¢\u0006\u0004\b'\u0010\u000eJ\u0017\u0010)\u001a\u00020\f2\u0006\u0010(\u001a\u00020!H\u0016¢\u0006\u0004\b)\u0010$J\u0017\u0010*\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b*\u0010\u0015J\u0017\u0010,\u001a\u00020\f2\u0006\u0010+\u001a\u00020!H\u0016¢\u0006\u0004\b,\u0010$J\u0017\u0010-\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\u0015J\u0017\u0010/\u001a\u00020\f2\u0006\u0010.\u001a\u00020!H\u0016¢\u0006\u0004\b/\u0010$J\u0017\u00100\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b0\u0010\u0015J\u0017\u00102\u001a\u00020\f2\u0006\u00101\u001a\u00020!H\u0016¢\u0006\u0004\b2\u0010$J\u0019\u00104\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b4\u0010\u001fJ\u0017\u00106\u001a\u00020\f2\u0006\u00105\u001a\u00020!H\u0016¢\u0006\u0004\b6\u0010$J\u0017\u00107\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b7\u0010\u0015J\u0017\u00109\u001a\u00020\f2\u0006\u00108\u001a\u00020\u0006H\u0016¢\u0006\u0004\b9\u0010\u0015J\u0019\u0010:\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\b:\u0010\u001fJ7\u0010?\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010\u00162\b\u0010<\u001a\u0004\u0018\u00010\u00162\b\u0010=\u001a\u0004\u0018\u00010\u00162\b\u0010>\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b?\u0010@J7\u0010C\u001a\u00020\f2\b\u0010A\u001a\u0004\u0018\u00010\u00162\b\u0010<\u001a\u0004\u0018\u00010\u00162\b\u0010B\u001a\u0004\u0018\u00010\u00162\b\u0010>\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bC\u0010@J7\u0010D\u001a\u00020\f2\b\u0010A\u001a\u0004\u0018\u00010\u00162\b\u0010<\u001a\u0004\u0018\u00010\u00162\b\u0010B\u001a\u0004\u0018\u00010\u00162\b\u0010>\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bD\u0010@J/\u0010D\u001a\u00020\f2\u0006\u0010A\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00062\u0006\u0010B\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010EJ7\u0010F\u001a\u00020\f2\b\u0010;\u001a\u0004\u0018\u00010\u00162\b\u0010<\u001a\u0004\u0018\u00010\u00162\b\u0010=\u001a\u0004\u0018\u00010\u00162\b\u0010>\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bF\u0010@J/\u0010F\u001a\u00020\f2\u0006\u0010;\u001a\u00020\u00062\u0006\u0010<\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u00062\u0006\u0010>\u001a\u00020\u0006H\u0016¢\u0006\u0004\bF\u0010EJ\u0017\u0010H\u001a\u00020\f2\u0006\u0010G\u001a\u00020!H\u0016¢\u0006\u0004\bH\u0010$J\u0017\u0010I\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\bI\u0010\u0015J\u0017\u0010K\u001a\u00020\f2\u0006\u0010J\u001a\u00020\nH\u0016¢\u0006\u0004\bK\u0010\u000eJ\u0017\u0010M\u001a\u00020\f2\u0006\u0010L\u001a\u00020\u0006H\u0016¢\u0006\u0004\bM\u0010\u0015J\u0019\u0010P\u001a\u00020\f2\b\u0010O\u001a\u0004\u0018\u00010NH\u0016¢\u0006\u0004\bP\u0010QJ#\u0010P\u001a\u00020\f2\b\u0010O\u001a\u0004\u0018\u00010N2\b\u0010R\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bP\u0010SJ\u0017\u0010U\u001a\u00020\f2\u0006\u0010T\u001a\u00020!H\u0016¢\u0006\u0004\bU\u0010$J\u0017\u0010W\u001a\u00020\f2\u0006\u0010V\u001a\u00020\u0006H\u0016¢\u0006\u0004\bW\u0010\u0015J\u0019\u0010Y\u001a\u00020\f2\b\u0010X\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\bY\u0010\u0019J\u0019\u0010Z\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bZ\u0010\u001fJ\u0017\u0010\\\u001a\u00020\f2\u0006\u0010[\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\\\u0010\u0015J\u0017\u0010^\u001a\u00020\f2\u0006\u0010]\u001a\u00020\u0006H\u0016¢\u0006\u0004\b^\u0010\u0015J\u0017\u0010`\u001a\u00020\f2\u0006\u0010_\u001a\u00020\u0006H\u0016¢\u0006\u0004\b`\u0010\u0015J\u0017\u0010b\u001a\u00020\f2\u0006\u0010a\u001a\u00020\u0006H\u0016¢\u0006\u0004\bb\u0010\u0015J\u0017\u0010d\u001a\u00020\f2\u0006\u0010c\u001a\u00020\u0006H\u0016¢\u0006\u0004\bd\u0010\u0015J\u000f\u0010e\u001a\u00020\nH\u0016¢\u0006\u0004\be\u0010fJ\u0019\u0010i\u001a\u00020\f2\b\u0010h\u001a\u0004\u0018\u00010gH\u0016¢\u0006\u0004\bi\u0010jJ!\u0010i\u001a\u00020\f2\b\u0010h\u001a\u0004\u0018\u00010g2\u0006\u0010k\u001a\u00020\u0006H\u0016¢\u0006\u0004\bi\u0010lJ\u0017\u0010n\u001a\u00020\f2\u0006\u0010m\u001a\u00020\u0006H\u0016¢\u0006\u0004\bn\u0010\u0015J\u0019\u0010o\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\bo\u0010\u001fJ\u0017\u0010q\u001a\u00020\f2\u0006\u0010p\u001a\u00020\u0006H\u0016¢\u0006\u0004\bq\u0010\u0015J\u0017\u0010s\u001a\u00020\f2\u0006\u0010r\u001a\u00020\u0006H\u0016¢\u0006\u0004\bs\u0010\u0015J\u0019\u0010t\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u00010\u001cH\u0016¢\u0006\u0004\bt\u0010\u001fJ\u0019\u0010u\u001a\u00020\f2\b\u00103\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\bu\u0010\u001fJ\u0017\u0010w\u001a\u00020\f2\u0006\u0010v\u001a\u00020!H\u0016¢\u0006\u0004\bw\u0010$J\u0017\u0010x\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\bx\u0010\u0015J\u0017\u0010z\u001a\u00020\f2\u0006\u0010y\u001a\u00020!H\u0016¢\u0006\u0004\bz\u0010$J\u0017\u0010{\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b{\u0010\u0015J\u0017\u0010}\u001a\u00020\f2\u0006\u0010|\u001a\u00020!H\u0016¢\u0006\u0004\b}\u0010$J\u0017\u0010~\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b~\u0010\u0015J\u0019\u0010\u0080\u0001\u001a\u00020\f2\u0006\u0010\u007f\u001a\u00020!H\u0016¢\u0006\u0005\b\u0080\u0001\u0010$J\u0019\u0010\u0081\u0001\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0005\b\u0081\u0001\u0010\u0015J\u001e\u0010\u0084\u0001\u001a\u00020\f2\n\u0010\u0083\u0001\u001a\u0005\u0018\u00010\u0082\u0001H\u0016¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J\u001e\u0010\u0088\u0001\u001a\u00020\f2\n\u0010\u0087\u0001\u001a\u0005\u0018\u00010\u0086\u0001H\u0016¢\u0006\u0006\b\u0088\u0001\u0010\u0089\u0001J\u0012\u0010\u008a\u0001\u001a\u00020\fH\u0002¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J\u0012\u0010\u008c\u0001\u001a\u00020\fH\u0002¢\u0006\u0006\b\u008c\u0001\u0010\u008b\u0001J\u0012\u0010\u008d\u0001\u001a\u00020\fH\u0002¢\u0006\u0006\b\u008d\u0001\u0010\u008b\u0001R \u0010\u0092\u0001\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001R!\u0010\u0097\u0001\u001a\u00030\u0093\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0094\u0001\u0010\u008f\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001¨\u0006\u009a\u0001"}, d2 = {"Lnet/one97/paytm/design/element/PaytmChip;", "Lcom/google/android/material/chip/Chip;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "checkable", "", "setCheckable", "(Z)V", "checkedIconVisible", "setCheckedIconVisible", "checkedIconEnabled", "setCheckedIconEnabled", "id", "setCheckedIconEnabledResource", "(I)V", "Landroid/graphics/drawable/Drawable;", "checkedIcon", "setCheckedIcon", "(Landroid/graphics/drawable/Drawable;)V", "setCheckableResource", "setCheckedIconResource", "Landroid/content/res/ColorStateList;", "checkedIconTint", "setCheckedIconTint", "(Landroid/content/res/ColorStateList;)V", "setCheckedIconTintResource", "", "chipStrokeWidth", "setChipStrokeWidth", "(F)V", "setChipStrokeWidthResource", "flag", "setEnsureMinTouchTargetSize", "closeIconSize", "setCloseIconSize", "setCloseIconSizeResource", "textStartPadding", "setTextStartPadding", "setTextStartPaddingResource", "textEndPadding", "setTextEndPadding", "setTextEndPaddingResource", "alpha", "setAlpha", "tint", "setButtonTintList", "chipIconSize", "setChipIconSize", "setChipIconSizeResource", "pad", "setCompoundDrawablePadding", "setCompoundDrawableTintList", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setCompoundDrawables", "(Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;Landroid/graphics/drawable/Drawable;)V", "start", "end", "setCompoundDrawablesRelative", "setCompoundDrawablesRelativeWithIntrinsicBounds", "(IIII)V", "setCompoundDrawablesWithIntrinsicBounds", "chipCornerRadius", "setChipCornerRadius", "setChipCornerRadiusResource", "elegant", "setElegantTextHeight", "ems", "setEms", "", AddMoneyConstants.THIRD_PARTY_ERROR, "setError", "(Ljava/lang/CharSequence;)V", ItemViewHolderFactory.ITEM_VIEW_TYPE_ICON, "(Ljava/lang/CharSequence;Landroid/graphics/drawable/Drawable;)V", "elevation", "setElevation", "length", "setFadingEdgeLength", "foreground", "setForeground", "setForegroundTintList", "pixels", "setHeight", "lines", "setLines", "lineHeight", "setLineHeight", "maxLines", "setMaxLines", "minLines", "setMinLines", "isSingleLine", "()Z", "Landroid/graphics/Typeface;", "tf", "setTypeface", "(Landroid/graphics/Typeface;)V", "style", "(Landroid/graphics/Typeface;I)V", "resId", "setButtonDrawable", "setSupportButtonTintList", "color", "setBackgroundColor", "resid", "setBackgroundResource", "setBackgroundTintList", "setSupportBackgroundTintList", "iconStartPadding", "setIconStartPadding", "setIconStartPaddingResource", "chipStartPadding", "setChipStartPadding", "setChipStartPaddingResource", "chipEndPadding", "setChipEndPadding", "setChipEndPaddingResource", "closeIconEndPadding", "setCloseIconEndPadding", "setCloseIconEndPaddingResource", "Landroid/view/View$OnClickListener;", "listener", "setOnCloseIconClickListener", "(Landroid/view/View$OnClickListener;)V", "Landroid/animation/StateListAnimator;", "stateListAnimator", "setStateListAnimator", "(Landroid/animation/StateListAnimator;)V", "ceTXybVl", "()V", "f4bPf", "d3penA", "egwiL", "Lkotlin/Lazy;", "getChipStrokeWidthPx", "()F", "chipStrokeWidthPx", "Lq2br1ibc/SFMiYa;", "hPPIn", "getChipChoiceShapeAppearanceModel", "()Lq2br1ibc/SFMiYa;", "chipChoiceShapeAppearanceModel", "tEbMphw", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public class PaytmChip extends Chip {

    /* JADX INFO: renamed from: egwiL, reason: from kotlin metadata */
    public final Lazy chipStrokeWidthPx;

    /* JADX INFO: renamed from: hPPIn, reason: from kotlin metadata */
    public final Lazy chipChoiceShapeAppearanceModel;

    /* JADX INFO: renamed from: tEbMphw, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int vzUOf = 8;
    public static final int tsE7SX = Kc.LNd998w.chipStrokeWidth;
    public static final int rNBr2J6 = Kc.LNd998w.chipIconSize;
    public static final int gWHlGdCk = Kc.LNd998w.chipStartEndPadding;

    /* JADX INFO: renamed from: net.one97.paytm.design.element.PaytmChip$MY3jR, reason: from kotlin metadata */
    /* JADX INFO: compiled from: Obfuscated */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int eszJ2B0a() {
            return PaytmChip.gWHlGdCk;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmChip(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final float egsKh(Context context) {
        return Pc.W7Cnq5.eszJ2B0a(context, tsE7SX);
    }

    private final q2br1ibc.SFMiYa getChipChoiceShapeAppearanceModel() {
        return (q2br1ibc.SFMiYa) this.chipChoiceShapeAppearanceModel.getValue();
    }

    private final float getChipStrokeWidthPx() {
        return ((Number) this.chipStrokeWidthPx.getValue()).floatValue();
    }

    public static final q2br1ibc.SFMiYa z3luKc(Context context) {
        return q2br1ibc.SFMiYa.eszJ2B0a().rJCQt16(0, Pc.W7Cnq5.eszJ2B0a(context, Kc.LNd998w.chipCornerRadius)).uTIfLNK0();
    }

    public final void ceTXybVl() {
        setCheckable(true);
        setCheckedIconVisible(false);
        setChipStrokeWidthResource(tsE7SX);
        setEnsureMinTouchTargetSize(false);
        int i10 = gWHlGdCk;
        setChipStartPaddingResource(i10);
        setChipEndPaddingResource(i10);
        setShapeAppearanceModel(getChipChoiceShapeAppearanceModel());
        setStateListAnimator(null);
    }

    public final void d3penA() {
        setTextStartPadding(0.0f);
        setTextEndPadding(0.0f);
    }

    public final void f4bPf() {
        setCloseIconEndPadding(0.0f);
        int i10 = rNBr2J6;
        setCloseIconSizeResource(i10);
        setChipIconSizeResource(i10);
        setOnCloseIconClickListener(null);
    }

    @Override // android.widget.TextView
    public boolean isSingleLine() {
        return true;
    }

    @Override // com.google.android.material.chip.Chip
    public void setCheckable(boolean checkable) {
        super.setCheckable(true);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCheckedIcon(Drawable checkedIcon) {
        super.setCheckedIcon(null);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCheckedIconEnabled(boolean checkedIconEnabled) {
        super.setCheckedIconEnabled(false);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCheckedIconEnabledResource(int id2) {
        setCheckedIconEnabled(false);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCheckedIconVisible(boolean checkedIconVisible) {
        super.setCheckedIconVisible(false);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipEndPadding(float chipEndPadding) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setChipEndPadding(Pc.W7Cnq5.eszJ2B0a(context, gWHlGdCk));
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipEndPaddingResource(int id2) {
        super.setChipEndPaddingResource(gWHlGdCk);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconSize(float chipIconSize) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setChipIconSize(Pc.W7Cnq5.eszJ2B0a(context, rNBr2J6));
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconSizeResource(int id2) {
        super.setChipIconSizeResource(rNBr2J6);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipStartPadding(float chipStartPadding) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setChipStartPadding(Pc.W7Cnq5.eszJ2B0a(context, gWHlGdCk));
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipStartPaddingResource(int id2) {
        super.setChipStartPaddingResource(gWHlGdCk);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipStrokeWidth(float chipStrokeWidth) {
        super.setChipStrokeWidth(getChipStrokeWidthPx());
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipStrokeWidthResource(int id2) {
        super.setChipStrokeWidthResource(tsE7SX);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconEndPadding(float closeIconEndPadding) {
        super.setCloseIconEndPadding(0.0f);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconEndPaddingResource(int id2) {
        setCloseIconEndPadding(0.0f);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconSize(float closeIconSize) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setCloseIconSize(Pc.W7Cnq5.eszJ2B0a(context, rNBr2J6));
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconSizeResource(int id2) {
        super.setCloseIconSizeResource(rNBr2J6);
    }

    @Override // android.widget.TextView
    public void setElegantTextHeight(boolean elegant) {
        super.setElegantTextHeight(false);
    }

    @Override // com.google.android.material.chip.Chip, android.view.View
    public void setElevation(float elevation) {
        super.setElevation(0.0f);
    }

    @Override // com.google.android.material.chip.Chip
    public void setEnsureMinTouchTargetSize(boolean flag) {
        super.setEnsureMinTouchTargetSize(false);
    }

    @Override // android.view.View
    public void setFadingEdgeLength(int length) {
        super.setFadingEdgeLength(0);
    }

    @Override // android.view.View
    public void setForeground(Drawable foreground) {
        super.setForeground(null);
    }

    @Override // com.google.android.material.chip.Chip
    public void setIconStartPadding(float iconStartPadding) {
        super.setIconStartPadding(0.0f);
    }

    @Override // com.google.android.material.chip.Chip
    public void setIconStartPaddingResource(int id2) {
        setIconStartPadding(0.0f);
    }

    @Override // android.widget.TextView
    public void setLineHeight(int lineHeight) {
        super.setLineHeight(0);
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setLines(int lines) {
        super.setLines(1);
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setMaxLines(int maxLines) {
        super.setMaxLines(1);
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setMinLines(int minLines) {
        super.setMinLines(1);
    }

    @Override // com.google.android.material.chip.Chip
    public void setOnCloseIconClickListener(View.OnClickListener listener) {
        super.setOnCloseIconClickListener(null);
    }

    @Override // android.view.View
    public void setStateListAnimator(StateListAnimator stateListAnimator) {
        super.setStateListAnimator(null);
    }

    @Override // com.google.android.material.chip.Chip
    public void setTextEndPadding(float textEndPadding) {
        super.setTextEndPadding(0.0f);
    }

    @Override // com.google.android.material.chip.Chip
    public void setTextEndPaddingResource(int id2) {
        setTextEndPadding(0.0f);
    }

    @Override // com.google.android.material.chip.Chip
    public void setTextStartPadding(float textStartPadding) {
        super.setTextStartPadding(0.0f);
    }

    @Override // com.google.android.material.chip.Chip
    public void setTextStartPaddingResource(int id2) {
        setTextStartPadding(0.0f);
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf2) {
        super.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmChip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.chip.Chip
    public void setCheckedIconVisible(int id2) {
        setCheckedIconVisible(false);
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable start, Drawable top, Drawable end, Drawable bottom) {
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(Drawable left, Drawable top, Drawable right, Drawable bottom) {
    }

    @Override // android.widget.TextView
    public void setError(CharSequence error, Drawable icon) {
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface tf2, int style) {
        super.setTypeface(Typeface.create(Typeface.SANS_SERIF, 0), 0);
    }

    public /* synthetic */ PaytmChip(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? g13xi.RFQ3AA8.chipStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmChip(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.chipStrokeWidthPx = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.D4KLUvX
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Float.valueOf(PaytmChip.egsKh(context));
            }
        });
        this.chipChoiceShapeAppearanceModel = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.KpPYc30
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmChip.z3luKc(context);
            }
        });
        ceTXybVl();
        f4bPf();
        d3penA();
    }

    @Override // android.view.View
    public void setAlpha(float alpha) {
    }

    @Override // com.google.android.material.chip.Chip, android.view.View
    public void setBackgroundColor(int color) {
    }

    @Override // com.google.android.material.chip.Chip, androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int resid) {
    }

    @Override // com.google.android.material.chip.Chip, android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton
    public void setButtonDrawable(int resId) {
    }

    @Override // android.widget.CompoundButton
    public void setButtonTintList(ColorStateList tint) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setCheckableResource(int id2) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setCheckedIconResource(int id2) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setCheckedIconTint(ColorStateList checkedIconTint) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setCheckedIconTintResource(int id2) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipCornerRadius(float chipCornerRadius) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipCornerRadiusResource(int id2) {
    }

    @Override // android.widget.TextView
    public void setCompoundDrawablePadding(int pad) {
    }

    @Override // android.widget.TextView
    public void setCompoundDrawableTintList(ColorStateList tint) {
    }

    @Override // android.widget.TextView
    public void setEms(int ems) {
    }

    @Override // android.widget.TextView
    public void setError(CharSequence error) {
    }

    @Override // android.view.View
    public void setForegroundTintList(ColorStateList tint) {
    }

    @Override // android.widget.TextView
    public void setHeight(int pixels) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox
    public void setSupportBackgroundTintList(ColorStateList tint) {
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, androidx.core.widget.VVpVRy
    public void setSupportButtonTintList(ColorStateList tint) {
    }

    @Override // com.google.android.material.chip.Chip, androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawables(Drawable left, Drawable top, Drawable right, Drawable bottom) {
    }

    @Override // com.google.android.material.chip.Chip, androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public void setCompoundDrawablesRelative(Drawable start, Drawable top, Drawable end, Drawable bottom) {
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setCompoundDrawablesRelativeWithIntrinsicBounds(int start, int top, int end, int bottom) {
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setCompoundDrawablesWithIntrinsicBounds(int left, int top, int right, int bottom) {
    }
}
