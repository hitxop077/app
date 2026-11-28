package net.one97.paytm.nativesdk.instruments.common;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.InfoBottomSheet;
import net.one97.paytm.nativesdk.databinding.LayoutHybridPaymentTextViewBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bR\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/common/HybridPaymentTextView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "binding", "Lnet/one97/paytm/nativesdk/databinding/LayoutHybridPaymentTextViewBinding;", "setAmount", "", "amount", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class HybridPaymentTextView extends ConstraintLayout {
    public static final int $stable = 8;
    private LayoutHybridPaymentTextViewBinding binding;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HybridPaymentTextView(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.binding = LayoutHybridPaymentTextViewBinding.inflate(LayoutInflater.from(context), this, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setAmount$lambda$0(HybridPaymentTextView hybridPaymentTextView, View view) {
        InfoBottomSheet.Companion companion = InfoBottomSheet.INSTANCE;
        String string = hybridPaymentTextView.getContext().getString(R.string.add_1_rs_info_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        InfoBottomSheet companion2 = companion.getInstance(string);
        Context context = hybridPaymentTextView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        FragmentManager supportFragmentManager = ((AppCompatActivity) context).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        companion2.show(supportFragmentManager, InfoBottomSheet.class.toString());
    }

    public final void setAmount(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        LayoutHybridPaymentTextViewBinding layoutHybridPaymentTextViewBinding = null;
        if (DirectPaymentBL.getInstance().isNeedToAddOneRupee()) {
            LayoutHybridPaymentTextViewBinding layoutHybridPaymentTextViewBinding2 = this.binding;
            if (layoutHybridPaymentTextViewBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutHybridPaymentTextViewBinding2 = null;
            }
            layoutHybridPaymentTextViewBinding2.ivAddAmountInfo.setVisibility(0);
            LayoutHybridPaymentTextViewBinding layoutHybridPaymentTextViewBinding3 = this.binding;
            if (layoutHybridPaymentTextViewBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutHybridPaymentTextViewBinding3 = null;
            }
            layoutHybridPaymentTextViewBinding3.ivAddAmountInfo.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.common.RFQ3AA8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    HybridPaymentTextView.setAmount$lambda$0(this.njNibPNp, view);
                }
            });
            LayoutHybridPaymentTextViewBinding layoutHybridPaymentTextViewBinding4 = this.binding;
            if (layoutHybridPaymentTextViewBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutHybridPaymentTextViewBinding4 = null;
            }
            layoutHybridPaymentTextViewBinding4.tvHybridPayText.setText(getContext().getString(R.string.pg_header_payment_info_remaining_amount, amount));
        } else {
            LayoutHybridPaymentTextViewBinding layoutHybridPaymentTextViewBinding5 = this.binding;
            if (layoutHybridPaymentTextViewBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutHybridPaymentTextViewBinding5 = null;
            }
            layoutHybridPaymentTextViewBinding5.ivAddAmountInfo.setVisibility(8);
            LayoutHybridPaymentTextViewBinding layoutHybridPaymentTextViewBinding6 = this.binding;
            if (layoutHybridPaymentTextViewBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutHybridPaymentTextViewBinding6 = null;
            }
            layoutHybridPaymentTextViewBinding6.tvHybridPayText.setText(getContext().getString(R.string.pg_header_payment_info_remaining_amount, amount));
            LayoutHybridPaymentTextViewBinding layoutHybridPaymentTextViewBinding7 = this.binding;
            if (layoutHybridPaymentTextViewBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                layoutHybridPaymentTextViewBinding7 = null;
            }
            layoutHybridPaymentTextViewBinding7.clHybridPayment.setContentDescription(getContext().getString(R.string.pg_desc_pay_remaining, amount));
        }
        LayoutHybridPaymentTextViewBinding layoutHybridPaymentTextViewBinding8 = this.binding;
        if (layoutHybridPaymentTextViewBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            layoutHybridPaymentTextViewBinding = layoutHybridPaymentTextViewBinding8;
        }
        layoutHybridPaymentTextViewBinding.clHybridPayment.setContentDescription(getContext().getString(R.string.pg_desc_pay_remaining, amount));
    }
}
