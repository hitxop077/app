package net.one97.paytm.design.v3.components;

import Kc.AAnYcst;
import Kc.Bv3FS;
import Kc.Lx1jI;
import Yc.XbU7b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.design.element.PaytmTextView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 >2\u00020\u0001:\u0001?B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u000f\u001a\u00020\u0006*\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\f2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u0006¢\u0006\u0004\b\u001d\u0010\u0013J\r\u0010\u001e\u001a\u00020\u0006¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\fH\u0002¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\fH\u0002¢\u0006\u0004\b'\u0010&J\u000f\u0010(\u001a\u00020\fH\u0002¢\u0006\u0004\b(\u0010&R\u0014\u0010+\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010/\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u00103\u001a\u0002008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0016\u0010\u0011\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00105R\u0016\u00108\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010;\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0016\u0010=\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u00105¨\u0006@"}, d2 = {"Lnet/one97/paytm/design/v3/components/PaytmStatusTextView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Landroid/content/res/TypedArray;", "typedArray", "", "zPJpxWz", "(Landroid/content/res/TypedArray;)V", "uTIfLNK0", "(I)I", "status", "setStatus", "(I)V", "", "text", "setStatusText", "(Ljava/lang/String;)V", "Landroid/graphics/drawable/Drawable;", "drawable", "setStatusDrawable", "(Landroid/graphics/drawable/Drawable;)V", "alignment", "setDrawableAlignment", "getStatus", "()I", "getStatusDrawable", "()Landroid/graphics/drawable/Drawable;", "Landroid/widget/ImageView;", "getStatusIconView", "()Landroid/widget/ImageView;", "q1ORKN", "()V", "qLLw0g", "uYRSwDm", "njNibPNp", "Landroid/widget/ImageView;", "statusIconView", "Lnet/one97/paytm/design/element/PaytmTextView;", "vo5p9AUA", "Lnet/one97/paytm/design/element/PaytmTextView;", "statusTextView", "Landroid/widget/LinearLayout;", "gmzPK", "Landroid/widget/LinearLayout;", "textContainer", "zYD7SXW6", "I", "xINpNt2d", "Ljava/lang/String;", "statusText", "fdmP9GD", "Landroid/graphics/drawable/Drawable;", "statusDrawable", "vskcqLTQ", "drawableAlignment", "pz7TsV", "MY3jR", "design_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PaytmStatusTextView extends ConstraintLayout {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public Drawable statusDrawable;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public final LinearLayout textContainer;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public final ImageView statusIconView;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public final PaytmTextView statusTextView;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public int drawableAlignment;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public String statusText;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public int status;
    public static final int dNE3s = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmStatusTextView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    private final int uTIfLNK0(int i10) {
        return (int) (i10 * getResources().getDisplayMetrics().density);
    }

    private final void zPJpxWz(TypedArray typedArray) {
        try {
            this.status = typedArray.getInt(Bv3FS.PaytmStatusTextView_status, 0);
            String string = typedArray.getString(Bv3FS.PaytmStatusTextView_statusText);
            if (string == null) {
                string = "";
            }
            this.statusText = string;
            this.statusDrawable = typedArray.getDrawable(Bv3FS.PaytmStatusTextView_statusDrawable);
            this.drawableAlignment = typedArray.getInt(Bv3FS.PaytmStatusTextView_drawableAlignment, 1);
            q1ORKN();
            qLLw0g();
        } finally {
            typedArray.recycle();
        }
    }

    public final int getStatus() {
        return this.status;
    }

    public final Drawable getStatusDrawable() {
        return this.statusDrawable;
    }

    public final ImageView getStatusIconView() {
        return this.statusIconView;
    }

    public final void q1ORKN() {
        this.statusTextView.setText(this.statusText);
        int i10 = this.status;
        if (i10 == 0) {
            this.statusTextView.setTextColor(XbU7b.eszJ2B0a.eLbhX59K(this, AAnYcst.textNeutralStrong));
        } else if (i10 == 1) {
            this.statusTextView.setTextColor(XbU7b.eszJ2B0a.eLbhX59K(this, AAnYcst.textNegativeStrong));
        } else if (i10 == 2) {
            this.statusTextView.setTextColor(XbU7b.eszJ2B0a.eLbhX59K(this, AAnYcst.textPositiveStrong));
        } else if (i10 == 3) {
            this.statusTextView.setTextColor(XbU7b.eszJ2B0a.eLbhX59K(this, AAnYcst.textNoticeStrong));
        }
        uYRSwDm();
    }

    public final void qLLw0g() {
        ViewGroup.LayoutParams layoutParams = this.statusIconView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
        ViewGroup.LayoutParams layoutParams3 = this.textContainer.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
        int i10 = this.drawableAlignment;
        if (i10 == 0) {
            layoutParams2.oyaOvpOs = -1;
            layoutParams2.bsO5Vo = -1;
            layoutParams4.oyaOvpOs = 0;
            layoutParams4.bsO5Vo = -1;
            layoutParams4.setMarginStart(0);
            layoutParams4.setMarginEnd(0);
        } else if (i10 == 1) {
            layoutParams2.oyaOvpOs = 0;
            layoutParams2.bsO5Vo = -1;
            layoutParams4.rtsRj = this.statusIconView.getId();
            layoutParams4.bsO5Vo = -1;
            layoutParams4.setMarginStart(uTIfLNK0(5));
            layoutParams4.setMarginEnd(0);
        } else if (i10 == 2) {
            layoutParams2.oyaOvpOs = -1;
            layoutParams2.bsO5Vo = 0;
            layoutParams4.oyaOvpOs = 0;
            layoutParams4.n84TFkA9 = this.statusIconView.getId();
            layoutParams4.setMarginStart(0);
            layoutParams4.setMarginEnd(uTIfLNK0(5));
        }
        this.statusIconView.setLayoutParams(layoutParams2);
        this.textContainer.setLayoutParams(layoutParams4);
    }

    public final void setDrawableAlignment(int alignment) {
        this.drawableAlignment = alignment;
        qLLw0g();
        uYRSwDm();
    }

    public final void setStatus(int status) {
        this.status = status;
        q1ORKN();
    }

    public final void setStatusDrawable(Drawable drawable) {
        this.statusDrawable = drawable;
        this.statusIconView.setImageDrawable(drawable);
        uYRSwDm();
    }

    public final void setStatusText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.statusText = text;
        this.statusTextView.setText(text);
    }

    public final void uYRSwDm() {
        this.statusIconView.setVisibility(this.status != 0 && this.drawableAlignment != 0 && this.statusDrawable != null ? 0 : 8);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public PaytmStatusTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ PaytmStatusTextView(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PaytmStatusTextView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
        this.statusText = "";
        this.drawableAlignment = 1;
        setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        ImageView imageView = new ImageView(context);
        imageView.setId(View.generateViewId());
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(uTIfLNK0(16), uTIfLNK0(16));
        layoutParams.rjljd6i = 0;
        layoutParams.q1ORKN = 0;
        layoutParams.oyaOvpOs = 0;
        imageView.setLayoutParams(layoutParams);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        this.statusIconView = imageView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(View.generateViewId());
        linearLayout.setOrientation(0);
        linearLayout.setGravity(16);
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams2.rjljd6i = 0;
        layoutParams2.q1ORKN = 0;
        layoutParams2.rtsRj = imageView.getId();
        layoutParams2.setMarginStart(uTIfLNK0(5));
        linearLayout.setLayoutParams(layoutParams2);
        this.textContainer = linearLayout;
        PaytmTextView paytmTextView = new PaytmTextView(context, null, 0, 0, 14, null);
        paytmTextView.setId(View.generateViewId());
        paytmTextView.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        paytmTextView.setTextAppearance(Lx1jI.Subtext_SemiBold_V3);
        this.statusTextView = paytmTextView;
        addView(imageView);
        addView(linearLayout);
        linearLayout.addView(paytmTextView);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Bv3FS.PaytmStatusTextView);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            zPJpxWz(typedArrayObtainStyledAttributes);
        }
    }
}
