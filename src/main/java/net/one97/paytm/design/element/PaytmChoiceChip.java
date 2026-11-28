package net.one97.paytm.design.element;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b2\b\u0007\u0018\u0000 d2\u00020\u0001:\u0001eB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\f\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\rJ\u0019\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010\u001dJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\rJ\u0019\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b#\u0010\u001dJ\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\rJ\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0014H\u0016¢\u0006\u0004\b&\u0010\u0017J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\rJ\u0017\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\rJ\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\rJ\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010\rJ\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\rJ\u0017\u0010.\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b.\u0010\rJ\u0017\u0010.\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b.\u00101J\u0017\u00103\u001a\u00020\u000b2\u0006\u00102\u001a\u00020/H\u0016¢\u0006\u0004\b3\u00101J\u0019\u00106\u001a\u00020\u000b2\b\u00105\u001a\u0004\u0018\u000104H\u0016¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u0010\rJ\u0019\u0010:\u001a\u00020\u000b2\b\u00109\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b:\u0010\u001dJ\u0017\u0010;\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\rJ\u0017\u0010=\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020\u0014H\u0016¢\u0006\u0004\b=\u0010\u0017J\u0017\u0010>\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b>\u0010\rJ\u0017\u0010@\u001a\u00020\u000b2\u0006\u0010?\u001a\u00020/H\u0016¢\u0006\u0004\b@\u00101J\u0019\u0010@\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\rJ\u0017\u0010B\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020/H\u0016¢\u0006\u0004\bB\u00101J\u0019\u0010C\u001a\u00020\u000b2\b\b\u0001\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\rJ\u0017\u0010D\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\bD\u0010\rJ\u0019\u0010F\u001a\u00020\u000b2\b\u0010E\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bF\u0010\u001dJ\u0017\u0010G\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\bG\u0010\rJ\u0017\u0010I\u001a\u00020\u000b2\u0006\u0010H\u001a\u00020\u0014H\u0016¢\u0006\u0004\bI\u0010\u0017J\u0017\u0010J\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\bJ\u0010\rJ/\u0010O\u001a\u00020\u000b2\u0006\u0010K\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\u00062\u0006\u0010M\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bO\u0010PJ/\u0010S\u001a\u00020\u000b2\u0006\u0010Q\u001a\u00020\u00062\u0006\u0010L\u001a\u00020\u00062\u0006\u0010R\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u0006H\u0016¢\u0006\u0004\bS\u0010PJ\u0019\u0010U\u001a\u00020\u000b2\b\u0010T\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bU\u0010\u001dJ\u0017\u0010V\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\bV\u0010\rJ\u0017\u0010X\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020\u0014H\u0016¢\u0006\u0004\bX\u0010\u0017J\u001f\u0010[\u001a\u00020\u000b2\u0006\u0010Y\u001a\u00020\u00142\u0006\u0010Z\u001a\u00020\u0014H\u0016¢\u0006\u0004\b[\u0010\\J\u0017\u0010^\u001a\u00020\u000b2\b\u0010]\u001a\u0004\u0018\u000104¢\u0006\u0004\b^\u00107J\u000f\u0010_\u001a\u0004\u0018\u000104¢\u0006\u0004\b_\u0010`R\u0014\u0010c\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006f"}, d2 = {"Lnet/one97/paytm/design/element/PaytmChoiceChip;", "Lnet/one97/paytm/design/element/PaytmChip;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "resId", "", "setTextAppearance", "(I)V", "(Landroid/content/Context;I)V", "id", "setTextAppearanceResource", "Lqphrm/LNd998w;", "textAppearance", "(Lqphrm/LNd998w;)V", "", "size", "setTextSize", "(F)V", Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL, "(IF)V", "Landroid/content/res/ColorStateList;", "colors", "setTextColor", "(Landroid/content/res/ColorStateList;)V", "color", "chipBackgroundColor", "setChipBackgroundColor", "setChipBackgroundColorResource", "chipStrokeColor", "setChipStrokeColor", "setChipStrokeColorResource", "minHeight", "setChipMinHeight", "setChipMinHeightResource", "maxPixels", "setMaxHeight", "minPixels", "setMinHeight", "setMinimumHeight", "setChipIconEnabledResource", "setChipIconVisible", "", "chipIconVisible", "(Z)V", "chipIconEnabled", "setChipIconEnabled", "Landroid/graphics/drawable/Drawable;", "chipIcon", "setChipIcon", "(Landroid/graphics/drawable/Drawable;)V", "setChipIconResource", "chipIconTint", "setChipIconTint", "setChipIconTintResource", "iconEndPadding", "setIconEndPadding", "setIconEndPaddingResource", "closeIconVisible", "setCloseIconVisible", "closeIconEnabled", "setCloseIconEnabled", "setCloseIconEnabledResource", "setCloseIconResource", "closeIconTint", "setCloseIconTint", "setCloseIconTintResource", "closeIconStartPadding", "setCloseIconStartPadding", "setCloseIconStartPaddingResource", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setPadding", "(IIII)V", "start", "end", "setPaddingRelative", "rippleColor", "setRippleColor", "setRippleColorResource", "letterSpacing", "setLetterSpacing", "add", "mult", "setLineSpacing", "(FF)V", "drawable", "setEndIcon", "getEndIcon", "()Landroid/graphics/drawable/Drawable;", "mmRtg", "I", "textStyleId", "iAc5tE", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmChoiceChip extends PaytmChip {

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public final int textStyleId;
    public static final int jjhZYMmG = Kc.RFQ3AA8.ripple_dark_color_selector;
    public static final int xDFeab8G = Kc.RFQ3AA8.choice_chip_textcolor_selector;
    public static final int kTQyJgB = Kc.RFQ3AA8.choice_chip_backgroundcolor_selector;
    public static final int qfNLGfG = Kc.RFQ3AA8.choice_chip_strokecolor_selector;
    public static final int iKLSkMU1 = Kc.LNd998w.chipMinHeight;
    public static final int pl7gz = Kc.LNd998w.body_text_size;
    public static final int dUMDR3 = Kc.LNd998w.dimen_08;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmChoiceChip(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final Drawable getEndIcon() {
        return getCloseIcon();
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipBackgroundColor(ColorStateList chipBackgroundColor) {
        if (chipBackgroundColor == null) {
            chipBackgroundColor = fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), kTQyJgB);
        }
        super.setChipBackgroundColor(chipBackgroundColor);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipBackgroundColorResource(int id2) {
        super.setChipBackgroundColorResource(kTQyJgB);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIcon(Drawable chipIcon) {
        super.setChipIcon(null);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconEnabled(boolean chipIconEnabled) {
        super.setChipIconEnabled(false);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconEnabledResource(int id2) {
        setChipIconVisible(false);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconVisible(int id2) {
        setChipIconVisible(false);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipMinHeight(float minHeight) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setChipMinHeight(Pc.W7Cnq5.eszJ2B0a(context, iKLSkMU1));
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipMinHeightResource(int id2) {
        super.setChipMinHeightResource(iKLSkMU1);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipStrokeColor(ColorStateList chipStrokeColor) {
        super.setChipStrokeColor(fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), qfNLGfG));
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipStrokeColorResource(int id2) {
        super.setChipStrokeColorResource(qfNLGfG);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconEnabled(boolean closeIconEnabled) {
        super.setCloseIconEnabled(true);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconEnabledResource(int id2) {
        setCloseIconEnabled(true);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconStartPadding(float closeIconStartPadding) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setCloseIconStartPadding(Pc.W7Cnq5.eszJ2B0a(context, dUMDR3));
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconStartPaddingResource(int id2) {
        super.setCloseIconStartPaddingResource(dUMDR3);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconTint(ColorStateList closeIconTint) {
        super.setCloseIconTint(fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), xDFeab8G));
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconTintResource(int id2) {
        super.setCloseIconTintResource(xDFeab8G);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconVisible(boolean closeIconVisible) {
        super.setCloseIconVisible(true);
    }

    public final void setEndIcon(Drawable drawable) {
        setCloseIcon(drawable);
    }

    @Override // com.google.android.material.chip.Chip
    public void setIconEndPadding(float iconEndPadding) {
        super.setIconEndPadding(0.0f);
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float letterSpacing) {
        super.setLetterSpacing(0.02f);
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float add, float mult) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setLineSpacing(Pc.W7Cnq5.eszJ2B0a(context, Kc.LNd998w.bodyLineSpacing), 1.0f);
    }

    @Override // android.widget.TextView
    public void setMaxHeight(int maxPixels) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setMaxHeight(Pc.W7Cnq5.eszJ2B0a(context, iKLSkMU1));
    }

    @Override // android.widget.TextView
    public void setMinHeight(int minPixels) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setMinHeight(Pc.W7Cnq5.eszJ2B0a(context, iKLSkMU1));
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setMinimumHeight(Pc.W7Cnq5.eszJ2B0a(context, iKLSkMU1));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PaytmChip.Companion companion = PaytmChip.INSTANCE;
        int iEszJ2B0a = Pc.W7Cnq5.eszJ2B0a(context, companion.eszJ2B0a());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        super.setPadding(iEszJ2B0a, 0, Pc.W7Cnq5.eszJ2B0a(context2, companion.eszJ2B0a()), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int start, int top, int end, int bottom) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        PaytmChip.Companion companion = PaytmChip.INSTANCE;
        int iEszJ2B0a = Pc.W7Cnq5.eszJ2B0a(context, companion.eszJ2B0a());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        super.setPaddingRelative(iEszJ2B0a, 0, Pc.W7Cnq5.eszJ2B0a(context2, companion.eszJ2B0a()), 0);
    }

    @Override // com.google.android.material.chip.Chip
    public void setRippleColor(ColorStateList rippleColor) {
        super.setRippleColor(fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), jjhZYMmG));
    }

    @Override // com.google.android.material.chip.Chip
    public void setRippleColorResource(int id2) {
        super.setRippleColorResource(jjhZYMmG);
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setTextAppearance(int resId) {
        super.setTextAppearance(this.textStyleId);
    }

    @Override // com.google.android.material.chip.Chip
    public void setTextAppearanceResource(int id2) {
        super.setTextAppearanceResource(this.textStyleId);
    }

    @Override // android.widget.TextView
    public void setTextColor(ColorStateList colors) {
        super.setTextColor(fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), xDFeab8G));
    }

    @Override // android.widget.TextView
    public void setTextSize(float size) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setTextSize(Pc.W7Cnq5.eszJ2B0a(context, pl7gz));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmChoiceChip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconVisible(boolean chipIconVisible) {
        super.setChipIconVisible(false);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconVisible(int id2) {
        setCloseIconVisible(true);
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setTextAppearance(Context context, int resId) {
        super.setTextAppearance(context, this.textStyleId);
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        super.setTextColor(fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), xDFeab8G));
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setTextSize(int unit, float size) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setTextSize(0, Pc.W7Cnq5.eszJ2B0a(context, pl7gz));
    }

    public /* synthetic */ PaytmChoiceChip(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? g13xi.RFQ3AA8.chipStyle : i10);
    }

    @Override // com.google.android.material.chip.Chip
    public void setTextAppearance(qphrm.LNd998w textAppearance) {
        super.setTextAppearance(new qphrm.LNd998w(getContext(), this.textStyleId));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmChoiceChip(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        int iOsx7Pl0E = Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceBodyMedium);
        this.textStyleId = iOsx7Pl0E;
        setChipIconVisible(false);
        setChipIconEnabled(false);
        setCloseIconVisible(true);
        setCloseIconEnabled(true);
        setChipMinHeightResource(iKLSkMU1);
        setChipBackgroundColor(fc6oya3h.RFQ3AA8.zDWsfFRp(context, kTQyJgB));
        setChipStrokeColor(fc6oya3h.RFQ3AA8.zDWsfFRp(context, qfNLGfG));
        setRippleColor(fc6oya3h.RFQ3AA8.zDWsfFRp(context, jjhZYMmG));
        setTextAppearance(iOsx7Pl0E);
        ColorStateList colorStateListZDWsfFRp = fc6oya3h.RFQ3AA8.zDWsfFRp(context, xDFeab8G);
        setTextColor(colorStateListZDWsfFRp);
        setCloseIconTint(colorStateListZDWsfFRp);
        setCloseIconStartPaddingResource(dUMDR3);
        int[] PaytmChoiceChip = Kc.Bv3FS.PaytmChoiceChip;
        Intrinsics.checkNotNullExpressionValue(PaytmChoiceChip, "PaytmChoiceChip");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmChoiceChip, i10, 0);
        setEndIcon(typedArrayObtainStyledAttributes.getDrawable(Kc.Bv3FS.PaytmChoiceChip_endIcon));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconResource(int id2) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconTint(ColorStateList chipIconTint) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconTintResource(int id2) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconResource(int id2) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setIconEndPaddingResource(int id2) {
    }
}
