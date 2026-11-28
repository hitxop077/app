package net.one97.paytm.recharge.widgets.widget;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.recharge.widgets.widget.CJRProceedWidgetWithConvFeeV8;
import p391mm.AAnYcst;
import p391mm.RFQ3AA8;
import p497q7.SFMiYa;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0015\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0016\u0010\u0015R\u0018\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u0019R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0018\u0010$\u001a\u0004\u0018\u00010!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lnet/one97/paytm/recharge/widgets/widget/CJRProceedWidgetWithConvFeeV8;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "(Landroid/content/Context;)V", "Landroid/view/View$OnClickListener;", "l", "", "setOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", SFMiYa.DEFAULT_RECHARGE_CLP_DATA_ADDON, "setEnabled", "(Z)V", "", "text", "setProceedBtnText", "(Ljava/lang/String;)V", "setConvFeeText", "Landroid/widget/TextView;", "njNibPNp", "Landroid/widget/TextView;", "txt_conv_fee", "vo5p9AUA", "txt_amount", "Landroid/widget/RelativeLayout;", "gmzPK", "Landroid/widget/RelativeLayout;", "btn", "Lnet/one97/paytm/recharge/widgets/widget/CJRRechargeLottieAnimationView;", "zYD7SXW6", "Lnet/one97/paytm/recharge/widgets/widget/CJRRechargeLottieAnimationView;", "loading_three_dots_lav", "recharge_widgets_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CJRProceedWidgetWithConvFeeV8 extends LinearLayout {

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public RelativeLayout btn;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public TextView txt_conv_fee;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public TextView txt_amount;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public CJRRechargeLottieAnimationView loading_three_dots_lav;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CJRProceedWidgetWithConvFeeV8(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        setLayoutParams(new ViewGroup.LayoutParams(-1, -2));
        LayoutInflater.from(context).inflate(RFQ3AA8.v8_widget_proceed_btn_with_conv_fee, (ViewGroup) this, true);
        this.btn = (RelativeLayout) findViewById(AAnYcst.lyt_proceed_btn);
        this.loading_three_dots_lav = (CJRRechargeLottieAnimationView) findViewById(AAnYcst.loading_three_dots_lav);
        this.txt_conv_fee = (TextView) findViewById(AAnYcst.txt_conv_fee);
        this.txt_amount = (TextView) findViewById(AAnYcst.txt_amount);
        setGravity(17);
        setDescendantFocusability(131072);
    }

    public static final void aXYSYCVY(View.OnClickListener onClickListener, CJRProceedWidgetWithConvFeeV8 cJRProceedWidgetWithConvFeeV8, View view) {
        if (onClickListener != null) {
            onClickListener.onClick(cJRProceedWidgetWithConvFeeV8);
        }
    }

    public final void setConvFeeText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.txt_conv_fee;
        if (textView != null) {
            textView.setText(text);
        }
        if (TextUtils.isEmpty(text)) {
            TextView textView2 = this.txt_conv_fee;
            if (textView2 != null) {
                textView2.setVisibility(8);
                return;
            }
            return;
        }
        TextView textView3 = this.txt_conv_fee;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean enabled) {
        super.setEnabled(enabled);
        RelativeLayout relativeLayout = this.btn;
        if (relativeLayout != null) {
            relativeLayout.setEnabled(enabled);
        }
        RelativeLayout relativeLayout2 = this.btn;
        if (relativeLayout2 != null) {
            relativeLayout2.setClickable(enabled);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(final View.OnClickListener l10) {
        RelativeLayout relativeLayout = this.btn;
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: qm.AAnYcst
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    CJRProceedWidgetWithConvFeeV8.aXYSYCVY(l10, this, view);
                }
            });
        }
    }

    public final void setProceedBtnText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = this.txt_amount;
        if (textView != null) {
            textView.setText(text);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CJRProceedWidgetWithConvFeeV8(Context context) {
        this(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
