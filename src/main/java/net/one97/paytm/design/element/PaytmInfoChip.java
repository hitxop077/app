package net.one97.paytm.design.element;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.storefront.utils.SFConstants;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\b\u001b\b\u0007\u0018\u0000 t2\u00020\u0001:\u0001uB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\f\u001a\u00020\u000b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\n\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0010\u0010\rJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0017¢\u0006\u0004\b\f\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0019J\u0019\u0010\u001c\u001a\u00020\u000b2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u001c\u0010\rJ\u0019\u0010 \u001a\u00020\u000b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b \u0010\u001dJ\u0017\u0010!\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b!\u0010\rJ\u0019\u0010#\u001a\u00020\u000b2\b\u0010\"\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\b#\u0010\u001dJ\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b$\u0010\rJ\u0017\u0010&\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0014H\u0016¢\u0006\u0004\b&\u0010\u0017J\u0017\u0010'\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b'\u0010\rJ\u0017\u0010)\u001a\u00020\u000b2\u0006\u0010(\u001a\u00020\u0006H\u0016¢\u0006\u0004\b)\u0010\rJ\u0017\u0010+\u001a\u00020\u000b2\u0006\u0010*\u001a\u00020\u0006H\u0016¢\u0006\u0004\b+\u0010\rJ\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u0006H\u0016¢\u0006\u0004\b,\u0010\rJ\u0017\u0010-\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b-\u0010\rJ\u0017\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0016¢\u0006\u0004\b0\u00101J\u0017\u00102\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b2\u0010\rJ\u0017\u00102\u001a\u00020\u000b2\u0006\u00103\u001a\u00020.H\u0016¢\u0006\u0004\b2\u00101J\u0017\u00105\u001a\u00020\u000b2\u0006\u00104\u001a\u00020\u0014H\u0016¢\u0006\u0004\b5\u0010\u0017J\u0017\u00106\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b6\u0010\rJ\u0017\u00108\u001a\u00020\u000b2\u0006\u00107\u001a\u00020.H\u0016¢\u0006\u0004\b8\u00101J\u0017\u00108\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b8\u0010\rJ\u0017\u0010:\u001a\u00020\u000b2\u0006\u00109\u001a\u00020.H\u0016¢\u0006\u0004\b:\u00101J\u0017\u0010;\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b;\u0010\rJ\u0019\u0010>\u001a\u00020\u000b2\b\u0010=\u001a\u0004\u0018\u00010<H\u0016¢\u0006\u0004\b>\u0010?J\u0017\u0010@\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b@\u0010\rJ\u0019\u0010B\u001a\u00020\u000b2\b\u0010A\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bB\u0010\u001dJ\u0017\u0010C\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\bC\u0010\rJ\u0017\u0010E\u001a\u00020\u000b2\u0006\u0010D\u001a\u00020\u0014H\u0016¢\u0006\u0004\bE\u0010\u0017J\u0017\u0010F\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\bF\u0010\rJ/\u0010K\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u00062\u0006\u0010I\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0006H\u0016¢\u0006\u0004\bK\u0010LJ/\u0010O\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020\u00062\u0006\u0010H\u001a\u00020\u00062\u0006\u0010N\u001a\u00020\u00062\u0006\u0010J\u001a\u00020\u0006H\u0016¢\u0006\u0004\bO\u0010LJ\u0019\u0010Q\u001a\u00020\u000b2\b\u0010P\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0004\bQ\u0010\u001dJ\u0017\u0010R\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\bR\u0010\rJ\u0017\u0010T\u001a\u00020\u000b2\u0006\u0010S\u001a\u00020\u0014H\u0016¢\u0006\u0004\bT\u0010\u0017J\u001f\u0010W\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020\u00142\u0006\u0010V\u001a\u00020\u0014H\u0016¢\u0006\u0004\bW\u0010XJ\u000f\u0010Y\u001a\u00020.H\u0016¢\u0006\u0004\bY\u0010ZJ\u0019\u0010]\u001a\u00020\u000b2\b\u0010\\\u001a\u0004\u0018\u00010[H\u0016¢\u0006\u0004\b]\u0010^J\u0017\u0010`\u001a\u00020\u000b2\u0006\u0010_\u001a\u00020\u0006H\u0002¢\u0006\u0004\b`\u0010\rR0\u0010i\u001a\u00020\u00062\u0006\u0010a\u001a\u00020\u00068\u0006@FX\u0086\u000e¢\u0006\u0018\n\u0004\bb\u0010c\u0012\u0004\bg\u0010h\u001a\u0004\bd\u0010e\"\u0004\bf\u0010\rR\u0014\u0010k\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010cR\u0014\u0010m\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bl\u0010cR\u0014\u0010o\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bn\u0010cR\u0014\u0010q\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010cR\u0014\u0010s\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\br\u0010c¨\u0006v"}, d2 = {"Lnet/one97/paytm/design/element/PaytmInfoChip;", "Lnet/one97/paytm/design/element/PaytmChip;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "resId", "", "setTextAppearance", "(I)V", "(Landroid/content/Context;I)V", "id", "setTextAppearanceResource", "Lqphrm/LNd998w;", "textAppearance", "(Lqphrm/LNd998w;)V", "", "size", "setTextSize", "(F)V", Ac.RFQ3AA8.GTM_EVENT_UNIT_LABEL, "(IF)V", "Landroid/content/res/ColorStateList;", "colors", "setTextColor", "(Landroid/content/res/ColorStateList;)V", "color", "chipBackgroundColor", "setChipBackgroundColor", "setChipBackgroundColorResource", "chipStrokeColor", "setChipStrokeColor", "setChipStrokeColorResource", "minHeight", "setChipMinHeight", "setChipMinHeightResource", "maxPixels", "setMaxHeight", "minPixels", "setMinHeight", "setMinimumHeight", "setChipIconEnabledResource", "", "chipIconEnabled", "setChipIconEnabled", "(Z)V", "setChipIconVisible", "chipIconVisible", "iconEndPadding", "setIconEndPadding", "setIconEndPaddingResource", "closeIconVisible", "setCloseIconVisible", "closeIconEnabled", "setCloseIconEnabled", "setCloseIconEnabledResource", "Landroid/graphics/drawable/Drawable;", "closeIcon", "setCloseIcon", "(Landroid/graphics/drawable/Drawable;)V", "setCloseIconResource", "closeIconTint", "setCloseIconTint", "setCloseIconTintResource", "closeIconStartPadding", "setCloseIconStartPadding", "setCloseIconStartPaddingResource", SFConstants.LEFT, SFConstants.TOP, SFConstants.RIGHT, "bottom", "setPadding", "(IIII)V", "start", "end", "setPaddingRelative", "rippleColor", "setRippleColor", "setRippleColorResource", "letterSpacing", "setLetterSpacing", "add", "mult", "setLineSpacing", "(FF)V", "isClickable", "()Z", "Landroid/text/TextUtils$TruncateAt;", "where", "setEllipsize", "(Landroid/text/TextUtils$TruncateAt;)V", "typeValue", "myMyVU", "value", "mmRtg", "I", "getInfoType", "()I", "setInfoType", "getInfoType$annotations", "()V", "infoType", "iAc5tE", "textColorId", "jjhZYMmG", "bgOutlineColorId", "xDFeab8G", "bgOffsetColorId", "kTQyJgB", "strokeColorId", "qfNLGfG", "textStyleId", "iKLSkMU1", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmInfoChip extends PaytmChip {

    /* JADX INFO: renamed from: iAc5tE, reason: from kotlin metadata */
    public final int textColorId;

    /* JADX INFO: renamed from: jjhZYMmG, reason: from kotlin metadata */
    public final int bgOutlineColorId;

    /* JADX INFO: renamed from: kTQyJgB, reason: from kotlin metadata */
    public final int strokeColorId;

    /* JADX INFO: renamed from: mmRtg, reason: from kotlin metadata */
    public int infoType;

    /* JADX INFO: renamed from: qfNLGfG, reason: from kotlin metadata */
    public final int textStyleId;

    /* JADX INFO: renamed from: xDFeab8G, reason: from kotlin metadata */
    public final int bgOffsetColorId;
    public static final int pl7gz = 8;
    public static final int dUMDR3 = Kc.LNd998w.infoChipMinHeight;
    public static final int utI2b6 = Kc.LNd998w.subtext_text_size;
    public static final int qIFPdAS = Kc.LNd998w.dimen_04;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmInfoChip(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final int getInfoType() {
        return this.infoType;
    }

    @Override // android.view.View
    public boolean isClickable() {
        return false;
    }

    public final void myMyVU(int typeValue) {
        if (typeValue == 0) {
            super.setChipBackgroundColor(ColorStateList.valueOf(this.bgOutlineColorId));
        } else if (typeValue != 1) {
            setInfoType(0);
        } else {
            super.setChipBackgroundColor(ColorStateList.valueOf(this.bgOffsetColorId));
        }
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconEnabled(boolean chipIconEnabled) {
        super.setChipIconEnabled(true);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconEnabledResource(int id2) {
        setChipIconEnabled(true);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconVisible(int id2) {
        setChipIconVisible(true);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipMinHeight(float minHeight) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setChipMinHeight(Pc.W7Cnq5.eszJ2B0a(context, dUMDR3));
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipMinHeightResource(int id2) {
        super.setChipMinHeightResource(dUMDR3);
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipStrokeColor(ColorStateList chipStrokeColor) {
        super.setChipStrokeColor(ColorStateList.valueOf(this.strokeColorId));
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipStrokeColorResource(int id2) {
        setChipStrokeColor(ColorStateList.valueOf(this.strokeColorId));
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIcon(Drawable closeIcon) {
        super.setCloseIcon(null);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconEnabled(boolean closeIconEnabled) {
        super.setCloseIconEnabled(false);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconEnabledResource(int id2) {
        setCloseIconEnabled(false);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconStartPadding(float closeIconStartPadding) {
        super.setCloseIconStartPadding(0.0f);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconTint(ColorStateList closeIconTint) {
        super.setCloseIconTint(null);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconTintResource(int id2) {
        setCloseIconTint(null);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconVisible(boolean closeIconVisible) {
        super.setCloseIconVisible(false);
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt where) {
        super.setEllipsize(TextUtils.TruncateAt.END);
    }

    @Override // com.google.android.material.chip.Chip
    public void setIconEndPadding(float iconEndPadding) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setIconEndPadding(Pc.W7Cnq5.eszJ2B0a(context, qIFPdAS));
    }

    @Override // com.google.android.material.chip.Chip
    public void setIconEndPaddingResource(int id2) {
        super.setIconEndPaddingResource(qIFPdAS);
    }

    public final void setInfoType(int i10) {
        this.infoType = i10;
        myMyVU(i10);
    }

    @Override // android.widget.TextView
    public void setLetterSpacing(float letterSpacing) {
        super.setLetterSpacing(0.03f);
    }

    @Override // android.widget.TextView
    public void setLineSpacing(float add, float mult) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setLineSpacing(Pc.W7Cnq5.eszJ2B0a(context, Kc.LNd998w.infoChipLineSpacing), 1.0f);
    }

    @Override // android.widget.TextView
    public void setMaxHeight(int maxPixels) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setMaxHeight(Pc.W7Cnq5.eszJ2B0a(context, dUMDR3));
    }

    @Override // android.widget.TextView
    public void setMinHeight(int minPixels) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setMinHeight(Pc.W7Cnq5.eszJ2B0a(context, dUMDR3));
    }

    @Override // android.view.View
    public void setMinimumHeight(int minHeight) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setMinimumHeight(Pc.W7Cnq5.eszJ2B0a(context, dUMDR3));
    }

    @Override // android.widget.TextView, android.view.View
    public void setPadding(int left, int top, int right, int bottom) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setPadding(left, 0, Pc.W7Cnq5.eszJ2B0a(context, PaytmChip.INSTANCE.eszJ2B0a()), 0);
    }

    @Override // android.widget.TextView, android.view.View
    public void setPaddingRelative(int start, int top, int end, int bottom) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setPaddingRelative(start, 0, Pc.W7Cnq5.eszJ2B0a(context, PaytmChip.INSTANCE.eszJ2B0a()), 0);
    }

    @Override // com.google.android.material.chip.Chip
    public void setRippleColor(ColorStateList rippleColor) {
        super.setRippleColor(null);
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
        super.setTextColor(ColorStateList.valueOf(this.textColorId));
    }

    @Override // android.widget.TextView
    public void setTextSize(float size) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setTextSize(Pc.W7Cnq5.eszJ2B0a(context, utI2b6));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmInfoChip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipIconVisible(boolean chipIconVisible) {
        super.setChipIconVisible(true);
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconVisible(int id2) {
        setCloseIconVisible(false);
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setTextAppearance(Context context, int resId) {
        super.setTextAppearance(context, this.textStyleId);
    }

    @Override // android.widget.TextView
    public void setTextColor(int color) {
        super.setTextColor(ColorStateList.valueOf(this.textColorId));
    }

    @Override // com.google.android.material.chip.Chip, android.widget.TextView
    public void setTextSize(int unit, float size) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        super.setTextSize(0, Pc.W7Cnq5.eszJ2B0a(context, utI2b6));
    }

    public /* synthetic */ PaytmInfoChip(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? g13xi.RFQ3AA8.chipStyle : i10);
    }

    @Override // com.google.android.material.chip.Chip
    public void setTextAppearance(qphrm.LNd998w textAppearance) {
        super.setTextAppearance(new qphrm.LNd998w(getContext(), this.textStyleId));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmInfoChip(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        Yc.XbU7b xbU7b = Yc.XbU7b.eszJ2B0a;
        int iELbhX59K = xbU7b.eLbhX59K(this, Kc.AAnYcst.textNeutralStrong);
        this.textColorId = iELbhX59K;
        this.bgOutlineColorId = xbU7b.eLbhX59K(this, Kc.AAnYcst.backgroundNeutralInverse);
        this.bgOffsetColorId = xbU7b.eLbhX59K(this, Kc.AAnYcst.backgroundOffsetWeak);
        int iELbhX59K2 = xbU7b.eLbhX59K(this, Kc.AAnYcst.borderNeutralWeak);
        this.strokeColorId = iELbhX59K2;
        int iOsx7Pl0E = Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(this, Kc.AAnYcst.paytmTextAppearanceSubTextMedium);
        this.textStyleId = iOsx7Pl0E;
        setChipIconVisible(true);
        setChipIconEnabled(true);
        setCloseIconVisible(false);
        setCloseIconEnabled(false);
        setEllipsize(TextUtils.TruncateAt.END);
        setChipMinHeightResource(dUMDR3);
        setChipStrokeColor(ColorStateList.valueOf(iELbhX59K2));
        setClickable(false);
        setRippleColor(null);
        setTextAppearance(iOsx7Pl0E);
        setTextColor(ColorStateList.valueOf(iELbhX59K));
        setIconEndPaddingResource(qIFPdAS);
        int[] PaytmInfoChip = Kc.Bv3FS.PaytmInfoChip;
        Intrinsics.checkNotNullExpressionValue(PaytmInfoChip, "PaytmInfoChip");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmInfoChip, i10, 0);
        setInfoType(typedArrayObtainStyledAttributes.getInt(Kc.Bv3FS.PaytmInfoChip_type, 0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public static /* synthetic */ void getInfoType$annotations() {
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipBackgroundColor(ColorStateList chipBackgroundColor) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setChipBackgroundColorResource(int id2) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconResource(int id2) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setCloseIconStartPaddingResource(int id2) {
    }

    @Override // com.google.android.material.chip.Chip
    public void setRippleColorResource(int id2) {
    }
}
