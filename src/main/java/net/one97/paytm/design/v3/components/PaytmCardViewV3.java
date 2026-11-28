package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.LNd998w;
import Pc.W7Cnq5;
import Yc.GU39Hcg;
import Yc.N1vNRFSd;
import Yc.RFQ3AA8;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import com.google.android.material.card.MaterialCardView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.design.v3.components.PaytmCardViewV3;
import p012a8.QSF.unxpZGuGQEiNMG;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000e\u0010\fJ\u0019\u0010\u0011\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0014\u001a\u00020\n2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0017\u0010\u0015J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\u0017\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0019\u0010\u0015J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010#\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b#\u0010\u0015J\u0019\u0010$\u001a\u00020\n2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0004\b$\u0010!J\u0017\u0010'\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\n2\u0006\u0010&\u001a\u00020%H\u0016¢\u0006\u0004\b)\u0010(J\u0017\u0010+\u001a\u00020\n2\u0006\u0010*\u001a\u00020%H\u0016¢\u0006\u0004\b+\u0010(J\u0019\u0010.\u001a\u00020\n2\b\u0010-\u001a\u0004\u0018\u00010,H\u0016¢\u0006\u0004\b.\u0010/R\u001b\u00104\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R*\u0010;\u001a\u00020%2\u0006\u00105\u001a\u00020%8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010(¨\u0006<"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmCardViewV3;", "Lcom/google/android/material/card/MaterialCardView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "uYRSwDm", "()V", "uTIfLNK0", "yxejkub", "Landroid/content/res/ColorStateList;", "tint", "setBackgroundTintList", "(Landroid/content/res/ColorStateList;)V", "color", "setCardBackgroundColor", "(I)V", "strokeColor", "setStrokeColor", "strokeWidth", "setStrokeWidth", "", "radius", "setRadius", "(F)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setBackground", "(Landroid/graphics/drawable/Drawable;)V", "resid", "setBackgroundResource", "setBackgroundDrawable", "", "clickable", "setClickable", "(Z)V", "setLongClickable", "dragged", "setDragged", "", "contentDescription", "setContentDescription", "(Ljava/lang/CharSequence;)V", "lw3QOa", "Lkotlin/Lazy;", "getCardPadding", "()I", "cardPadding", "value", "qLTwSRg", "Z", "getShowStrokedBorder", "()Z", "setShowStrokedBorder", "showStrokedBorder", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmCardViewV3 extends MaterialCardView {

    /* JADX INFO: renamed from: lw3QOa, reason: from kotlin metadata */
    public final Lazy cardPadding;

    /* JADX INFO: renamed from: qLTwSRg, reason: from kotlin metadata */
    public boolean showStrokedBorder;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmCardViewV3(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getCardPadding() {
        return ((Number) this.cardPadding.getValue()).intValue();
    }

    public static final int q1ORKN(PaytmCardViewV3 paytmCardViewV3) {
        return N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmCardViewV3, AAnYcst.cardPadding);
    }

    private final void uTIfLNK0() {
        super.setClickable(false);
        super.setLongClickable(false);
        super.setDragged(false);
    }

    private final void uYRSwDm() {
        super.setStrokeWidth(W7Cnq5.aXYSYCVY(this, LNd998w.card_view_stroke_width));
        super.setRadius(W7Cnq5.aXYSYCVY(this, LNd998w.card_view_corner_radius));
        super.setContentPadding(getCardPadding(), getCardPadding(), getCardPadding(), getCardPadding());
    }

    public final boolean getShowStrokedBorder() {
        return this.showStrokedBorder;
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList tint) {
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        super.setBackgroundTintList(tint);
    }

    @Override // com.google.android.material.card.MaterialCardView, androidx.cardview.widget.CardView
    public void setCardBackgroundColor(int color) {
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        super.setCardBackgroundColor(color);
    }

    @Override // android.view.View
    public void setContentDescription(CharSequence contentDescription) {
        super.setContentDescription(contentDescription);
        yxejkub();
    }

    public final void setShowStrokedBorder(boolean z10) {
        this.showStrokedBorder = z10;
        super.setStrokeWidth(z10 ? W7Cnq5.aXYSYCVY(this, LNd998w.card_view_stroke_width) : 0);
        invalidate();
        yxejkub();
    }

    @Override // com.google.android.material.card.MaterialCardView
    public void setStrokeColor(int strokeColor) {
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        super.setStrokeColor(strokeColor);
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmCardViewV3(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaytmCardViewV3(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? AAnYcst.materialCardViewStyle : i10);
    }

    private final void yxejkub() {
        String string;
        CharSequence contentDescription = getContentDescription();
        if (contentDescription != null) {
            string = contentDescription.toString();
        } else {
            string = null;
        }
        if (string != null && !StringsKt.isBlank(string)) {
            return;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Card");
        if (this.showStrokedBorder) {
            sb2.append(" with border");
        }
        if (getChildCount() > 0) {
            sb2.append(unxpZGuGQEiNMG.qqZVoZrDISWa);
        }
        super.setContentDescription(sb2.toString());
    }

    @Override // com.google.android.material.card.MaterialCardView, androidx.cardview.widget.CardView
    public void setCardBackgroundColor(ColorStateList color) {
        if (color != null) {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
            super.setCardBackgroundColor(color);
        }
    }

    @Override // com.google.android.material.card.MaterialCardView
    public void setStrokeColor(ColorStateList strokeColor) {
        if (strokeColor != null) {
            RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
            super.setStrokeColor(strokeColor);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmCardViewV3(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.cardPadding = LazyKt.lazy(new Function0() { // from class: dd.CPitRVD
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmCardViewV3.q1ORKN(this.njNibPNp));
            }
        });
        this.showStrokedBorder = true;
        GU39Hcg.eszJ2B0a.eszJ2B0a(context);
        uYRSwDm();
        uTIfLNK0();
        int[] PaytmCardView = Bv3FS.PaytmCardView;
        Intrinsics.checkNotNullExpressionValue(PaytmCardView, "PaytmCardView");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, PaytmCardView, i10, 0);
        setShowStrokedBorder(typedArrayObtainStyledAttributes.getBoolean(Bv3FS.PaytmCardView_showStrokedBorder, true));
        typedArrayObtainStyledAttributes.recycle();
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
    }

    @Override // com.google.android.material.card.MaterialCardView, android.view.View
    public void setBackground(Drawable drawable) {
    }

    @Override // com.google.android.material.card.MaterialCardView, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
    }

    @Override // android.view.View
    public void setBackgroundResource(int resid) {
    }

    @Override // com.google.android.material.card.MaterialCardView, android.view.View
    public void setClickable(boolean clickable) {
    }

    @Override // com.google.android.material.card.MaterialCardView
    public void setDragged(boolean dragged) {
    }

    @Override // android.view.View
    public void setLongClickable(boolean clickable) {
    }

    @Override // com.google.android.material.card.MaterialCardView, androidx.cardview.widget.CardView
    public void setRadius(float radius) {
    }

    @Override // com.google.android.material.card.MaterialCardView
    public void setStrokeWidth(int strokeWidth) {
    }
}
