package net.one97.paytm.moneytransfer.eas.util;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.moneytransfer.NUIvmoc;
import net.one97.paytm.moneytransfer.databinding.JQAVH;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\fR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u0018\u0010)\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010+\u001a\u0004\u0018\u00010&8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010(R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lnet/one97/paytm/moneytransfer/eas/util/ProceedPaymentButton;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onFinishInflate", "()V", "", "text", "setPaymentHeaderText", "(Ljava/lang/String;)V", "setPaymentSubText", "res", "setPaymentHeaderDrawableStart", "(I)V", "Landroid/widget/TextView;", "getHeaderText", "()Landroid/widget/TextView;", "getSubHeaderText", "", "alpha", "setAlpha", "(F)V", "eszJ2B0a", "Lnet/one97/paytm/moneytransfer/databinding/JQAVH;", "njNibPNp", "Lnet/one97/paytm/moneytransfer/databinding/JQAVH;", "getMLayoutProceedPayment", "()Lnet/one97/paytm/moneytransfer/databinding/JQAVH;", "setMLayoutProceedPayment", "(Lnet/one97/paytm/moneytransfer/databinding/JQAVH;)V", "mLayoutProceedPayment", "Landroid/graphics/drawable/Drawable;", "vo5p9AUA", "Landroid/graphics/drawable/Drawable;", "mBackground", "gmzPK", "mForeground", "Landroid/content/res/ColorStateList;", "zYD7SXW6", "Landroid/content/res/ColorStateList;", "mBackgroundTint", "moneytransfer_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class ProceedPaymentButton extends LinearLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Drawable mForeground;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public JQAVH mLayoutProceedPayment;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Drawable mBackground;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public ColorStateList mBackgroundTint;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProceedPaymentButton(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static /* synthetic */ void setPaymentHeaderDrawableStart$default(ProceedPaymentButton proceedPaymentButton, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = NUIvmoc.ic_secure_lock;
        }
        proceedPaymentButton.setPaymentHeaderDrawableStart(i10);
    }

    public final void eszJ2B0a() {
        setMLayoutProceedPayment(JQAVH.eLbhX59K(LayoutInflater.from(getContext()), this, false));
        addView(getMLayoutProceedPayment().getRoot());
        this.mBackground = getBackground();
        this.mForeground = getForeground();
        this.mBackgroundTint = getBackgroundTintList();
    }

    public final TextView getHeaderText() {
        if (this.mLayoutProceedPayment != null) {
            return getMLayoutProceedPayment().vo5p9AUA;
        }
        return null;
    }

    public final JQAVH getMLayoutProceedPayment() {
        JQAVH jqavh = this.mLayoutProceedPayment;
        if (jqavh != null) {
            return jqavh;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mLayoutProceedPayment");
        return null;
    }

    public final TextView getSubHeaderText() {
        if (this.mLayoutProceedPayment != null) {
            return getMLayoutProceedPayment().gmzPK;
        }
        return null;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        eszJ2B0a();
    }

    @Override // android.view.View
    public void setAlpha(float alpha) {
        super.setAlpha(alpha);
        if (this.mLayoutProceedPayment != null) {
            getMLayoutProceedPayment().getRoot().setAlpha(alpha);
            getMLayoutProceedPayment().vo5p9AUA.setAlpha(alpha);
        }
    }

    public final void setMLayoutProceedPayment(JQAVH jqavh) {
        Intrinsics.checkNotNullParameter(jqavh, "<set-?>");
        this.mLayoutProceedPayment = jqavh;
    }

    public final void setPaymentHeaderDrawableStart(int res) {
        if (this.mLayoutProceedPayment != null) {
            getMLayoutProceedPayment().vo5p9AUA.setCompoundDrawablesWithIntrinsicBounds(res, 0, 0, 0);
        }
    }

    public final void setPaymentHeaderText(String text) {
        if (this.mLayoutProceedPayment == null || text == null || StringsKt.isBlank(text)) {
            return;
        }
        getMLayoutProceedPayment().vo5p9AUA.setText(text);
    }

    public final void setPaymentSubText(String text) {
        if (this.mLayoutProceedPayment == null || text == null || StringsKt.isBlank(text)) {
            return;
        }
        getMLayoutProceedPayment().gmzPK.setText(text);
        getMLayoutProceedPayment().gmzPK.setVisibility(0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ProceedPaymentButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ProceedPaymentButton(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProceedPaymentButton(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
