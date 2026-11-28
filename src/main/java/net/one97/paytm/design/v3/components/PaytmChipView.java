package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.LNd998w;
import Kc.N1vNRFSd;
import Kc.RFQ3AA8;
import Pc.W7Cnq5;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.widget.Lx1jI;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kvnq9ju.MY3jR;
import net.one97.paytm.design.v3.components.PaytmChipView;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u0000 j2\u00020\u0001:\u0001kB'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\fJ\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u0011\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001a\u0010\u0014J\u000f\u0010\u001b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\fJ'\u0010 \u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\n2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c¢\u0006\u0004\b\"\u0010#J\u0017\u0010%\u001a\u00020\n2\u0006\u0010$\u001a\u00020\u000fH\u0016¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\n2\b\b\u0002\u0010'\u001a\u00020\u0006¢\u0006\u0004\b(\u0010)J#\u0010,\u001a\u00020\n*\u00020*2\b\u0010+\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001f\u001a\u00020\u0006¢\u0006\u0004\b,\u0010-J\u0019\u00100\u001a\u00020\n2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101R\u0014\u00104\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u0010:\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u0014\u0010=\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b;\u0010<R(\u0010B\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0018\n\u0004\b>\u0010<\u0012\u0004\bA\u0010\f\u001a\u0004\b?\u0010\u0014\"\u0004\b@\u0010)R\"\u0010F\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bC\u0010<\u001a\u0004\bD\u0010\u0014\"\u0004\bE\u0010)R$\u0010L\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010#R$\u0010P\u001a\u0004\u0018\u00010\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bM\u0010H\u001a\u0004\bN\u0010J\"\u0004\bO\u0010#R$\u0010V\u001a\u0004\u0018\u00010\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010\u0018\"\u0004\bT\u0010UR\"\u0010\u001f\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bW\u0010<\u001a\u0004\bX\u0010\u0014\"\u0004\bY\u0010)R\"\u0010\\\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010\u0011\"\u0004\b]\u0010&R$\u0010e\u001a\u0004\u0018\u00010^8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR*\u0010h\u001a\u00020\u000f2\u0006\u0010f\u001a\u00020\u000f8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\bg\u0010[\u001a\u0004\bh\u0010\u0011\"\u0004\bi\u0010&¨\u0006l"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmChipView;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "rjljd6i", "()V", "oZ7qYn", "(Landroid/util/AttributeSet;I)V", "", "osx7Pl0E", "()Z", "dUI84", "getChipHeight", "()I", "aXYSYCVY", "Landroid/graphics/drawable/Drawable;", "getOffsetBgSelectorDrawable", "()Landroid/graphics/drawable/Drawable;", "getBgSelectorDrawable", "getTextSelectorColor", "zPJpxWz", "", "text", "drawableStart", "iconPlacement", "setText", "(Ljava/lang/String;Landroid/graphics/drawable/Drawable;I)V", "setBadgeView", "(Ljava/lang/String;)V", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setEnabled", "(Z)V", "size", "eLbhX59K", "(I)V", "Landroid/widget/TextView;", "drawable", "setDrawableWithStateColor", "(Landroid/widget/TextView;Landroid/graphics/drawable/Drawable;I)V", "", "contentDescription", "setContentDescription", "(Ljava/lang/CharSequence;)V", "njNibPNp", "Landroid/widget/TextView;", "textView", "Lnet/one97/paytm/design/v3/components/PaytmBadgeV3;", "vo5p9AUA", "Lkotlin/Lazy;", "getBadgeView", "()Lnet/one97/paytm/design/v3/components/PaytmBadgeV3;", "badgeView", "gmzPK", "I", "textStyleId", "zYD7SXW6", "getChipType", "setChipType", "getChipType$annotations", "chipType", "xINpNt2d", "getSizeOfText", "setSizeOfText", "sizeOfText", "fdmP9GD", "Ljava/lang/String;", "getChipText", "()Ljava/lang/String;", "setChipText", "chipText", "vskcqLTQ", "getBadgeCount", "setBadgeCount", "badgeCount", "pz7TsV", "Landroid/graphics/drawable/Drawable;", "getChipIcon", "setChipIcon", "(Landroid/graphics/drawable/Drawable;)V", "chipIcon", "dNE3s", "getIconPlacement", "setIconPlacement", "i2VlO", "Z", "isDotted", "setDotted", "Landroid/content/res/ColorStateList;", "zigsCJW", "Landroid/content/res/ColorStateList;", "getRippleColor", "()Landroid/content/res/ColorStateList;", "setRippleColor", "(Landroid/content/res/ColorStateList;)V", "rippleColor", "value", "ca3iT", "isSelectedChip", "setSelectedChip", "bBHqyf", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmChipView extends LinearLayout {

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public boolean isSelectedChip;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public int iconPlacement;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public String chipText;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final int textStyleId;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public boolean isDotted;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final TextView textView;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Drawable chipIcon;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final Lazy badgeView;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public String badgeCount;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public int sizeOfText;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int chipType;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public ColorStateList rippleColor;
    public static final int xnFvJEz = 8;
    public static final int cOkM2 = RFQ3AA8.ripple_dark_color_selector;
    public static final int sRtu3PUY = RFQ3AA8.choice_chip_textcolor_selector_v3;
    public static final int ytgMq = RFQ3AA8.choice_chip_textcolor_selector_offset_v3;
    public static final int lw3QOa = N1vNRFSd.paytm_chip_solid_background;
    public static final int qLTwSRg = N1vNRFSd.paytm_chip_offset_background;
    public static final int kEFka3 = N1vNRFSd.paytm_chip_dotted_solid_background;
    public static final int nhkrxQ = N1vNRFSd.paytm_chip_dotted_offset_background;
    public static final int gzG2nSGx = LNd998w.chipMaxHeightV3;
    public static final int aunfN = LNd998w.chipMinHeightV3;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmChipView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final PaytmBadgeV3 getBadgeView() {
        return (PaytmBadgeV3) this.badgeView.getValue();
    }

    private final Drawable getBgSelectorDrawable() {
        return fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), this.chipType == 1 ? qLTwSRg : lw3QOa);
    }

    private final int getChipHeight() {
        return this.sizeOfText == 1 ? aunfN : gzG2nSGx;
    }

    private final Drawable getOffsetBgSelectorDrawable() {
        return fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), this.chipType == 1 ? nhkrxQ : kEFka3);
    }

    private final int getTextSelectorColor() {
        return this.chipType == 1 ? ytgMq : sRtu3PUY;
    }

    public static final PaytmBadgeV3 ivfTYNl(Context context) {
        PaytmBadgeV3 paytmBadgeV3 = new PaytmBadgeV3(context, null, 0, 0, 14, null);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        layoutParams.setMarginStart(W7Cnq5.aXYSYCVY(paytmBadgeV3, LNd998w.dimen_6dp));
        paytmBadgeV3.setLayoutParams(layoutParams);
        paytmBadgeV3.setVisibility(8);
        return paytmBadgeV3;
    }

    public static /* synthetic */ void zDWsfFRp(PaytmChipView paytmChipView, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = paytmChipView.sizeOfText;
        }
        paytmChipView.eLbhX59K(i10);
    }

    public final void aXYSYCVY() {
        if (this.isDotted) {
            setBackground(getOffsetBgSelectorDrawable());
        } else {
            setBackground(getBgSelectorDrawable());
        }
    }

    public final void dUI84() {
        setMinimumHeight(W7Cnq5.aXYSYCVY(this, getChipHeight()));
    }

    public final void eLbhX59K(int size) {
        this.sizeOfText = size;
        dUI84();
        int i10 = this.sizeOfText == 1 ? LNd998w.subtext_text_size : LNd998w.body_text_size;
        TextView textView = this.textView;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setTextSize(0, W7Cnq5.eszJ2B0a(context, i10));
    }

    public final String getBadgeCount() {
        return this.badgeCount;
    }

    public final Drawable getChipIcon() {
        return this.chipIcon;
    }

    public final String getChipText() {
        return this.chipText;
    }

    public final int getChipType() {
        return this.chipType;
    }

    public final int getIconPlacement() {
        return this.iconPlacement;
    }

    public final ColorStateList getRippleColor() {
        return this.rippleColor;
    }

    public final int getSizeOfText() {
        return this.sizeOfText;
    }

    public final void oZ7qYn(AttributeSet attrs, int defStyleAttr) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] PaytmChoiceChip_V3 = Bv3FS.PaytmChoiceChip_V3;
        Intrinsics.checkNotNullExpressionValue(PaytmChoiceChip_V3, "PaytmChoiceChip_V3");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, PaytmChoiceChip_V3, defStyleAttr, 0);
        this.iconPlacement = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmChoiceChip_V3_chipIconPlacement, 0);
        this.chipIcon = typedArrayObtainStyledAttributes.getDrawable(Bv3FS.PaytmChoiceChip_V3_chipIcon);
        this.chipType = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmChoiceChip_V3_chipType, 0);
        this.chipText = typedArrayObtainStyledAttributes.getString(Bv3FS.PaytmChoiceChip_V3_chipTextValue);
        this.badgeCount = typedArrayObtainStyledAttributes.getString(Bv3FS.PaytmChoiceChip_V3_chipBadgeCount);
        this.sizeOfText = typedArrayObtainStyledAttributes.getInt(Bv3FS.PaytmChoiceChip_V3_chipTextSize, 0);
        this.isDotted = typedArrayObtainStyledAttributes.getBoolean(Bv3FS.PaytmChoiceChip_V3_dottedStyle, false);
        setBadgeView(this.badgeCount);
        String str = this.chipText;
        if (str != null) {
            setText(str, this.chipIcon, this.iconPlacement);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final boolean osx7Pl0E() {
        return 1 == this.chipType;
    }

    public final void rjljd6i() {
        this.textView.setTextColor(fc6oya3h.RFQ3AA8.zDWsfFRp(getContext(), getTextSelectorColor()));
    }

    public final void setBadgeCount(String str) {
        this.badgeCount = str;
    }

    public final void setBadgeView(String text) {
        if (this.iconPlacement != 1 || this.chipIcon == null) {
            if (text == null || text.length() <= 0) {
                getBadgeView().setVisibility(8);
            } else {
                getBadgeView().setText(text);
                PaytmBadgeV3.setBadgeStyle$default(getBadgeView(), -100, osx7Pl0E(), 1, null, 0, 24, null);
                getBadgeView().setVisibility(0);
            }
        }
        zPJpxWz();
    }

    public final void setChipIcon(Drawable drawable) {
        this.chipIcon = drawable;
    }

    public final void setChipText(String str) {
        this.chipText = str;
    }

    public final void setChipType(int i10) {
        this.chipType = i10;
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence contentDescription) {
        super.setContentDescription(contentDescription);
        zPJpxWz();
    }

    public final void setDotted(boolean z10) {
        this.isDotted = z10;
    }

    public final void setDrawableWithStateColor(TextView textView, Drawable drawable, int i10) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        if (drawable != null) {
            Drawable drawableMutate = MY3jR.jAM6dcNA(drawable).mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            MY3jR.yxejkub(drawableMutate, fc6oya3h.RFQ3AA8.zDWsfFRp(textView.getContext(), getTextSelectorColor()));
            Context context = textView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int iEszJ2B0a = W7Cnq5.eszJ2B0a(context, LNd998w.dimen_16);
            drawableMutate.setBounds(0, 0, iEszJ2B0a, iEszJ2B0a);
            if (i10 == 0) {
                textView.setCompoundDrawables(drawableMutate, null, null, null);
            } else {
                textView.setCompoundDrawables(null, null, drawableMutate, null);
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        this.textView.setEnabled(enabled);
        this.textView.isEnabled();
        rjljd6i();
        getBadgeView().setEnabled(enabled);
        setBadgeView(this.badgeCount);
        zPJpxWz();
    }

    public final void setIconPlacement(int i10) {
        this.iconPlacement = i10;
    }

    public final void setRippleColor(ColorStateList colorStateList) {
        this.rippleColor = colorStateList;
    }

    public final void setSelectedChip(boolean z10) {
        this.isSelectedChip = z10;
        setSelected(z10);
        refreshDrawableState();
        rjljd6i();
        getBadgeView().setSelected(this.isSelectedChip);
        setBadgeView(this.badgeCount);
    }

    public final void setSizeOfText(int i10) {
        this.sizeOfText = i10;
    }

    public final void setText(String text, Drawable drawableStart, int iconPlacement) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.textView.setText(text);
        if (drawableStart != null) {
            setDrawableWithStateColor(this.textView, drawableStart, iconPlacement);
        }
        zPJpxWz();
    }

    public final void zPJpxWz() {
        CharSequence contentDescription = getContentDescription();
        String string = contentDescription != null ? contentDescription.toString() : null;
        if (string == null || StringsKt.isBlank(string)) {
            String str = this.chipText;
            if (str == null) {
                str = "";
            }
            String str2 = this.badgeCount;
            String str3 = str2 != null ? str2 : "";
            boolean z10 = this.chipIcon != null;
            boolean z11 = str3.length() > 0;
            StringBuilder sb2 = new StringBuilder();
            if (str.length() > 0) {
                sb2.append(str);
            }
            if (z10) {
                if (str.length() > 0) {
                    sb2.append(" with icon");
                } else {
                    sb2.append("Icon chip");
                }
            }
            if (z11) {
                if (str.length() <= 0 && !z10) {
                    sb2.append("Chip with badge " + str3);
                } else {
                    sb2.append(" and badge " + str3);
                }
            }
            if (this.isSelectedChip) {
                sb2.append(" (selected)");
            }
            if (str.length() == 0 && !z10 && !z11) {
                sb2.append("Chip");
            }
            super.setContentDescription(sb2.toString());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmChipView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaytmChipView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? g13xi.RFQ3AA8.chipStyle : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmChipView(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.badgeView = LazyKt.lazy(new Function0() { // from class: dd.AjKBk
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return PaytmChipView.ivfTYNl(context);
            }
        });
        int iOsx7Pl0E = Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(this, AAnYcst.paytmTextAppearanceBodyMedium);
        this.textStyleId = iOsx7Pl0E;
        setOrientation(0);
        setGravity(16);
        setPadding(W7Cnq5.zDWsfFRp(this, 12), W7Cnq5.zDWsfFRp(this, 8), W7Cnq5.zDWsfFRp(this, 12), W7Cnq5.zDWsfFRp(this, 8));
        TextView textView = new TextView(context);
        textView.setLayoutParams(new LinearLayout.LayoutParams(0, -2, 1.0f));
        textView.setCompoundDrawablePadding(W7Cnq5.zDWsfFRp(textView, 6));
        textView.setMaxLines(1);
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        this.textView = textView;
        oZ7qYn(attributeSet, i10);
        addView(textView);
        addView(getBadgeView());
        setClickable(true);
        setFocusable(true);
        this.rippleColor = fc6oya3h.RFQ3AA8.zDWsfFRp(context, cOkM2);
        Lx1jI.mTWLV(textView, iOsx7Pl0E);
        rjljd6i();
        zDWsfFRp(this, 0, 1, null);
        aXYSYCVY();
    }

    public static /* synthetic */ void getChipType$annotations() {
    }
}
