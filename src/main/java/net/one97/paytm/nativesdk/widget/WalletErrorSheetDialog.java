package net.one97.paytm.nativesdk.widget;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.DirectPaymentBL;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.PayMethodType;
import net.one97.paytm.nativesdk.Utils.PaymentCalcUtils;
import net.one97.paytm.nativesdk.Utils.PaymentModeUtils;
import net.one97.paytm.nativesdk.databinding.WalletErrorSheetDialogBinding;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J&\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lnet/one97/paytm/nativesdk/widget/WalletErrorSheetDialog;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "binding", "Lnet/one97/paytm/nativesdk/databinding/WalletErrorSheetDialogBinding;", "getLayoutId", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class WalletErrorSheetDialog extends BaseBottomSheetDialogFragment {
    private WalletErrorSheetDialogBinding binding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0004\u001a\u00020\u0005¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/nativesdk/widget/WalletErrorSheetDialog$Companion;", "", "<init>", "()V", "getInstance", "Lnet/one97/paytm/nativesdk/widget/WalletErrorSheetDialog;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final WalletErrorSheetDialog getInstance() {
            return new WalletErrorSheetDialog();
        }

        private Companion() {
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.wallet_error_sheet_dialog;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        WalletErrorSheetDialogBinding walletErrorSheetDialogBinding = null;
        if (DirectPaymentBL.getInstance().isWalletInactiveForNewUserFlow()) {
            WalletErrorSheetDialogBinding walletErrorSheetDialogBinding2 = this.binding;
            if (walletErrorSheetDialogBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                walletErrorSheetDialogBinding2 = null;
            }
            TextView textView = walletErrorSheetDialogBinding2.tvWalletErrorDetail;
            int i10 = R.string.pg_wallet_deactivate_newuser_detail_new;
            int i11 = R.string.pg_configured_balance_display_name;
            textView.setText(getString(i10, getString(i11)));
            WalletErrorSheetDialogBinding walletErrorSheetDialogBinding3 = this.binding;
            if (walletErrorSheetDialogBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                walletErrorSheetDialogBinding3 = null;
            }
            walletErrorSheetDialogBinding3.tvWalletErrorHeadline.setText(getString(R.string.pg_wallet_deactivate_newuser_headline_new, getString(i11)));
        }
        if (PaymentModeUtils.isDebitCreditFrozen(DirectPaymentBL.getInstance().getInstrument(PaymentModeUtils.getWalletPaymodeKey()))) {
            WalletErrorSheetDialogBinding walletErrorSheetDialogBinding4 = this.binding;
            if (walletErrorSheetDialogBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                walletErrorSheetDialogBinding4 = null;
            }
            TextView textView2 = walletErrorSheetDialogBinding4.tvWalletErrorHeadline;
            int i12 = R.string.pg_wallet_deactivate_newuser_headline_new;
            int i13 = R.string.pg_configured_balance_display_name;
            textView2.setText(getString(i12, getString(i13)));
            WalletErrorSheetDialogBinding walletErrorSheetDialogBinding5 = this.binding;
            if (walletErrorSheetDialogBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                walletErrorSheetDialogBinding5 = null;
            }
            walletErrorSheetDialogBinding5.tvWalletErrorDetail.setText(getString(R.string.pg_wallet_deactivate_due_to_debit_credit_freeze_new, getString(i13)));
        }
        if (PaymentCalcUtils.isWalletLimitBreached(DirectPaymentBL.getInstance().getInstrument(PayMethodType.BALANCE))) {
            WalletErrorSheetDialogBinding walletErrorSheetDialogBinding6 = this.binding;
            if (walletErrorSheetDialogBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                walletErrorSheetDialogBinding6 = null;
            }
            TextView textView3 = walletErrorSheetDialogBinding6.tvWalletErrorHeadline;
            int i14 = R.string.pg_wallet_deactivate_limit_breach_headline_new;
            int i15 = R.string.pg_configured_balance_display_name;
            textView3.setText(getString(i14, getString(i15)));
            WalletErrorSheetDialogBinding walletErrorSheetDialogBinding7 = this.binding;
            if (walletErrorSheetDialogBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                walletErrorSheetDialogBinding7 = null;
            }
            walletErrorSheetDialogBinding7.tvWalletErrorDetail.setText(getString(R.string.pg_wallet_deactivate_limit_breach_text_new, getString(i15)));
        }
        WalletErrorSheetDialogBinding walletErrorSheetDialogBinding8 = this.binding;
        if (walletErrorSheetDialogBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            walletErrorSheetDialogBinding8 = null;
        }
        walletErrorSheetDialogBinding8.ivClose.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.widget.N1vNRFSd
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismiss();
            }
        });
        WalletErrorSheetDialogBinding walletErrorSheetDialogBinding9 = this.binding;
        if (walletErrorSheetDialogBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            walletErrorSheetDialogBinding = walletErrorSheetDialogBinding9;
        }
        walletErrorSheetDialogBinding.tvOkGotIt.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.widget.XbU7b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismiss();
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        WalletErrorSheetDialogBinding walletErrorSheetDialogBindingInflate = WalletErrorSheetDialogBinding.inflate(LayoutInflater.from(getContext()));
        this.binding = walletErrorSheetDialogBindingInflate;
        if (walletErrorSheetDialogBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            walletErrorSheetDialogBindingInflate = null;
        }
        setMView(walletErrorSheetDialogBindingInflate.getRoot());
        return getMView();
    }
}
