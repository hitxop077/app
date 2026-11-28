package net.one97.paytm.design.element;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b \b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\b\b\u0001\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u000f\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010\u001cJ\u000f\u0010 \u001a\u00020\u000eH\u0002¢\u0006\u0004\b \u0010\u001cJ\u000f\u0010!\u001a\u00020\u000eH\u0002¢\u0006\u0004\b!\u0010\u001cJ\u0013\u0010\"\u001a\u00020\u0006*\u00020\u0006H\u0002¢\u0006\u0004\b\"\u0010#R\u0016\u0010&\u001a\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0016\u0010,\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u00100\u001a\u00020-8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b.\u0010/R\u0016\u00104\u001a\u0002018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b2\u00103R\u001b\u00109\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u001b\u0010<\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u00108R\u001b\u0010?\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u00106\u001a\u0004\b>\u00108R\u001b\u0010B\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u00106\u001a\u0004\bA\u00108R\u001b\u0010E\u001a\u00020\u00068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u00106\u001a\u0004\bD\u00108R\u0014\u0010H\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010J\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010GR\u0014\u0010L\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bK\u0010GR\u0014\u0010N\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bM\u0010GR\u0014\u0010P\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bO\u0010G¨\u0006Q"}, d2 = {"Lnet/one97/paytm/design/element/PaytmFAB;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "getFabLabel", "()Ljava/lang/String;", "iconResId", "", "setFabIcon", "(I)V", "Landroid/graphics/drawable/Drawable;", "drawable", "(Landroid/graphics/drawable/Drawable;)V", "label", "setFabLabel", "(Ljava/lang/String;)V", "", "extended", "setExtendedFAB", "(Z)V", "rJCQt16", "()V", "mTWLV", "(Landroid/util/AttributeSet;)V", "rjljd6i", "oZ7qYn", "dUI84", "zPJpxWz", "(I)I", "njNibPNp", "Z", "isExtendedFAB", "vo5p9AUA", "Landroid/graphics/drawable/Drawable;", "fabIcon", "gmzPK", "Ljava/lang/String;", "fabLabel", "Landroid/widget/ImageView;", "zYD7SXW6", "Landroid/widget/ImageView;", "iconImageView", "Landroid/widget/TextView;", "xINpNt2d", "Landroid/widget/TextView;", "labelTextView", "fdmP9GD", "Lkotlin/Lazy;", "getFabCornerRadius", "()I", "fabCornerRadius", "vskcqLTQ", "getFabBackgroundColor", "fabBackgroundColor", "pz7TsV", "getFabIconColor", "fabIconColor", "dNE3s", "getFabTextColor", "fabTextColor", "i2VlO", "getFabTextAppearance", "fabTextAppearance", "zigsCJW", "I", "fabIconSize", "ca3iT", "fabPadding", "bBHqyf", "fabExtendedPadding", "xnFvJEz", "fabGap", "cOkM2", "fabMinSize", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmFAB extends LinearLayout {

    /* JADX INFO: renamed from: bBHqyf, reason: from kotlin metadata */
    public final int fabExtendedPadding;

    /* JADX INFO: renamed from: cOkM2, reason: from kotlin metadata */
    public final int fabMinSize;

    /* JADX INFO: renamed from: ca3iT, reason: from kotlin metadata */
    public final int fabPadding;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final Lazy fabTextColor;

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public final Lazy fabCornerRadius;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public String fabLabel;

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final Lazy fabTextAppearance;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public boolean isExtendedFAB;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public final Lazy fabIconColor;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Drawable fabIcon;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public final Lazy fabBackgroundColor;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public TextView labelTextView;

    /* JADX INFO: renamed from: xnFvJEz, reason: from kotlin metadata */
    public final int fabGap;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ImageView iconImageView;

    /* JADX INFO: renamed from: zigsCJW, reason: from kotlin metadata */
    public final int fabIconSize;

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR extends ViewOutlineProvider {
        public MY3jR() {
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(outline, "outline");
            outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), PaytmFAB.this.getFabCornerRadius());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmFAB(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int getFabBackgroundColor() {
        return ((Number) this.fabBackgroundColor.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getFabCornerRadius() {
        return ((Number) this.fabCornerRadius.getValue()).intValue();
    }

    private final int getFabIconColor() {
        return ((Number) this.fabIconColor.getValue()).intValue();
    }

    private final int getFabTextAppearance() {
        return ((Number) this.fabTextAppearance.getValue()).intValue();
    }

    private final int getFabTextColor() {
        return ((Number) this.fabTextColor.getValue()).intValue();
    }

    public static final int q1ORKN(PaytmFAB paytmFAB) {
        return Yc.N1vNRFSd.eszJ2B0a.zDWsfFRp(paytmFAB, Kc.AAnYcst.radiusMax);
    }

    public static final int qLLw0g(Context context) {
        return Yc.XbU7b.eszJ2B0a.aXYSYCVY(context, Kc.AAnYcst.backgroundPrimaryStrong, "PaytmFAB");
    }

    public static final int uTIfLNK0(Context context) {
        return Yc.XbU7b.eszJ2B0a.aXYSYCVY(context, Kc.AAnYcst.iconUniversalLight, "PaytmFAB");
    }

    public static final int uYRSwDm(PaytmFAB paytmFAB) {
        return Yc.N1vNRFSd.eszJ2B0a.osx7Pl0E(paytmFAB, Kc.AAnYcst.paytmTextAppearanceTitle4SemiBold);
    }

    public static final int yxejkub(Context context) {
        return Yc.XbU7b.eszJ2B0a.aXYSYCVY(context, Kc.AAnYcst.textUniversalLight, "PaytmFAB");
    }

    public final void dUI84() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -2;
            layoutParams.height = -2;
        } else {
            layoutParams = new LinearLayout.LayoutParams(-2, -2);
        }
        setLayoutParams(layoutParams);
        ImageView imageView = this.iconImageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconImageView");
            imageView = null;
        }
        ImageView imageView2 = this.iconImageView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconImageView");
            imageView2 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int i10 = this.fabIconSize;
        layoutParams2.width = i10;
        layoutParams2.height = i10;
        imageView.setLayoutParams(layoutParams2);
        TextView textView = this.labelTextView;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelTextView");
            textView = null;
        }
        textView.setVisibility(this.fabLabel.length() > 0 ? 0 : 8);
        ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams4 = layoutParams3 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.leftMargin = this.fabGap;
        }
        int i11 = this.fabExtendedPadding;
        int i12 = this.fabPadding;
        setPadding(i11, i12, i11, i12);
    }

    public final String getFabLabel() {
        return this.fabLabel;
    }

    public final void mTWLV(AttributeSet attrs) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int[] PaytmFAB = Kc.Bv3FS.PaytmFAB;
        Intrinsics.checkNotNullExpressionValue(PaytmFAB, "PaytmFAB");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, PaytmFAB, 0, 0);
        this.isExtendedFAB = typedArrayObtainStyledAttributes.getBoolean(Kc.Bv3FS.PaytmFAB_extendedFAB, false);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(Kc.Bv3FS.PaytmFAB_fabIcon, 0);
        if (resourceId != 0) {
            this.fabIcon = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), resourceId);
        }
        String string = typedArrayObtainStyledAttributes.getString(Kc.Bv3FS.PaytmFAB_fabLabel);
        if (string == null) {
            string = "";
        }
        this.fabLabel = string;
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void oZ7qYn() {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            int i10 = this.fabMinSize;
            layoutParams.width = i10;
            layoutParams.height = i10;
        } else {
            int i11 = this.fabMinSize;
            layoutParams = new LinearLayout.LayoutParams(i11, i11);
        }
        setLayoutParams(layoutParams);
        ImageView imageView = this.iconImageView;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconImageView");
            imageView = null;
        }
        ImageView imageView2 = this.iconImageView;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconImageView");
            imageView2 = null;
        }
        ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
        int i12 = this.fabIconSize;
        layoutParams2.width = i12;
        layoutParams2.height = i12;
        imageView.setLayoutParams(layoutParams2);
        TextView textView2 = this.labelTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelTextView");
        } else {
            textView = textView2;
        }
        textView.setVisibility(8);
        int i13 = this.fabPadding;
        setPadding(i13, i13, i13, i13);
    }

    public final void rJCQt16() {
        setOrientation(0);
        setGravity(16);
        ImageView imageView = new ImageView(getContext());
        int i10 = this.fabIconSize;
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i10, i10);
        layoutParams.gravity = 17;
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        this.iconImageView = imageView;
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 16;
        textView.setLayoutParams(layoutParams2);
        textView.setTextAppearance(getFabTextAppearance());
        this.labelTextView = textView;
        ImageView imageView2 = this.iconImageView;
        TextView textView2 = null;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconImageView");
            imageView2 = null;
        }
        addView(imageView2);
        TextView textView3 = this.labelTextView;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelTextView");
        } else {
            textView2 = textView3;
        }
        addView(textView2);
    }

    public final void rjljd6i() {
        setBackgroundColor(getFabBackgroundColor());
        setClipToOutline(true);
        setOutlineProvider(new MY3jR());
        ImageView imageView = this.iconImageView;
        TextView textView = null;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconImageView");
            imageView = null;
        }
        imageView.setImageDrawable(this.fabIcon);
        imageView.setImageTintList(ColorStateList.valueOf(getFabIconColor()));
        TextView textView2 = this.labelTextView;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelTextView");
        } else {
            textView = textView2;
        }
        textView.setText(this.fabLabel);
        textView.setTextColor(getFabTextColor());
        textView.setVisibility((!this.isExtendedFAB || this.fabLabel.length() <= 0) ? 8 : 0);
        if (this.isExtendedFAB) {
            dUI84();
        } else {
            oZ7qYn();
        }
    }

    public final void setExtendedFAB(boolean extended) {
        this.isExtendedFAB = extended;
        rjljd6i();
    }

    public final void setFabIcon(int iconResId) {
        this.fabIcon = fc6oya3h.RFQ3AA8.osx7Pl0E(getContext(), iconResId);
        ImageView imageView = this.iconImageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconImageView");
            imageView = null;
        }
        imageView.setImageDrawable(this.fabIcon);
    }

    public final void setFabLabel(String label) {
        Intrinsics.checkNotNullParameter(label, "label");
        this.fabLabel = label;
        TextView textView = this.labelTextView;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("labelTextView");
            textView = null;
        }
        textView.setText(this.fabLabel);
        if (this.isExtendedFAB) {
            TextView textView3 = this.labelTextView;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("labelTextView");
            } else {
                textView2 = textView3;
            }
            textView2.setVisibility(this.fabLabel.length() > 0 ? 0 : 8);
        }
    }

    public final int zPJpxWz(int i10) {
        return (int) (i10 * getResources().getDisplayMetrics().density);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmFAB(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaytmFAB(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    public final void setFabIcon(Drawable drawable) {
        this.fabIcon = drawable;
        ImageView imageView = this.iconImageView;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("iconImageView");
            imageView = null;
        }
        imageView.setImageDrawable(this.fabIcon);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmFAB(final Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.fabLabel = "";
        this.fabCornerRadius = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.HUwff
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmFAB.q1ORKN(this.njNibPNp));
            }
        });
        this.fabBackgroundColor = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.LzHtV
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmFAB.qLLw0g(context));
            }
        });
        this.fabIconColor = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.ANa7XE
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmFAB.uTIfLNK0(context));
            }
        });
        this.fabTextColor = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.CpUzy
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmFAB.yxejkub(context));
            }
        });
        this.fabTextAppearance = LazyKt.lazy(new Function0() { // from class: net.one97.paytm.design.element.IvVqPzQ
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(PaytmFAB.uYRSwDm(this.njNibPNp));
            }
        });
        this.fabIconSize = zPJpxWz(24);
        this.fabPadding = zPJpxWz(14);
        this.fabExtendedPadding = zPJpxWz(16);
        this.fabGap = zPJpxWz(8);
        this.fabMinSize = zPJpxWz(52);
        rJCQt16();
        mTWLV(attributeSet);
        rjljd6i();
    }
}
