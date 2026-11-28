package com.paytmbank.bankmt.moneytransfer.customview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.paytmbank.bankmt.PI2oT3rO;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\n2\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001d\u0010\fR\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/paytmbank/bankmt/moneytransfer/customview/BankMtProceedPayment;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "", "onFinishInflate", "()V", "", "text", "setPaymentHeaderText", "(Ljava/lang/String;)V", "setPaymentSubText", "res", "setPaymentHeaderDrawableStart", "(I)V", "Landroid/widget/TextView;", "getHeaderText", "()Landroid/widget/TextView;", "getSubHeaderText", "", "alpha", "setAlpha", "(F)V", "eszJ2B0a", "Lcom/paytmbank/bankmt/PI2oT3rO;", "njNibPNp", "Lcom/paytmbank/bankmt/PI2oT3rO;", "getMLayoutProceedPayment", "()Lcom/paytmbank/bankmt/PI2oT3rO;", "setMLayoutProceedPayment", "(Lcom/paytmbank/bankmt/PI2oT3rO;)V", "mLayoutProceedPayment", "bankmoneytransfer_consumerAppRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BankMtProceedPayment extends LinearLayout {

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public PI2oT3rO mLayoutProceedPayment;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BankMtProceedPayment(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void eszJ2B0a() {
        setMLayoutProceedPayment(PI2oT3rO.aXYSYCVY(LayoutInflater.from(getContext()), this, false));
        addView(getMLayoutProceedPayment().getRoot());
    }

    public final TextView getHeaderText() {
        if (this.mLayoutProceedPayment != null) {
            return getMLayoutProceedPayment().vo5p9AUA;
        }
        return null;
    }

    public final PI2oT3rO getMLayoutProceedPayment() {
        PI2oT3rO pI2oT3rO = this.mLayoutProceedPayment;
        if (pI2oT3rO != null) {
            return pI2oT3rO;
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

    public final void setMLayoutProceedPayment(PI2oT3rO pI2oT3rO) {
        Intrinsics.checkNotNullParameter(pI2oT3rO, "<set-?>");
        this.mLayoutProceedPayment = pI2oT3rO;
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
    public BankMtProceedPayment(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ BankMtProceedPayment(Context context, AttributeSet attributeSet, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i11 & 2) != 0 ? null : attributeSet, (i11 & 4) != 0 ? 0 : i10);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BankMtProceedPayment(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
