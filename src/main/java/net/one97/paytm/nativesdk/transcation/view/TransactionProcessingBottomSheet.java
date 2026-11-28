package net.one97.paytm.nativesdk.transcation.view;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.databinding.FragmentTransactionProcessingBottomSheetBinding;
import net.one97.paytm.nativesdk.instruments.InstrumentActivity;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\fH\u0016J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J&\u0010\u0011\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0017\u001a\u00020\fH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lnet/one97/paytm/nativesdk/transcation/view/TransactionProcessingBottomSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "binding", "Lnet/one97/paytm/nativesdk/databinding/FragmentTransactionProcessingBottomSheetBinding;", "getLayoutId", "", "isBottomSheetCancelable", "", "isHideable", "initView", "", "onCreateDialog", "Landroid/app/Dialog;", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "initUI", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TransactionProcessingBottomSheet extends BaseBottomSheetDialogFragment {
    public static final int $stable = 8;
    private FragmentTransactionProcessingBottomSheetBinding binding;

    private final void initUI() {
        FragmentTransactionProcessingBottomSheetBinding fragmentTransactionProcessingBottomSheetBinding = this.binding;
        FragmentTransactionProcessingBottomSheetBinding fragmentTransactionProcessingBottomSheetBinding2 = null;
        if (fragmentTransactionProcessingBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionProcessingBottomSheetBinding = null;
        }
        fragmentTransactionProcessingBottomSheetBinding.ltvPaymentProcessing.setAnimation("Payments-Loader.json");
        FragmentTransactionProcessingBottomSheetBinding fragmentTransactionProcessingBottomSheetBinding3 = this.binding;
        if (fragmentTransactionProcessingBottomSheetBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionProcessingBottomSheetBinding3 = null;
        }
        fragmentTransactionProcessingBottomSheetBinding3.ltvPaymentProcessing.playAnimation();
        FragmentTransactionProcessingBottomSheetBinding fragmentTransactionProcessingBottomSheetBinding4 = this.binding;
        if (fragmentTransactionProcessingBottomSheetBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            fragmentTransactionProcessingBottomSheetBinding2 = fragmentTransactionProcessingBottomSheetBinding4;
        }
        fragmentTransactionProcessingBottomSheetBinding2.ltvPaymentProcessing.setRepeatCount(-1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onCreateDialog$lambda$1$lambda$0(TransactionProcessingBottomSheet transactionProcessingBottomSheet, DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
        if (i10 != 4 || keyEvent == null || keyEvent.getAction() != 1) {
            return false;
        }
        FragmentActivity fragmentActivityRequireActivity = transactionProcessingBottomSheet.requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (fragmentActivityRequireActivity instanceof InstrumentActivity) {
            ((InstrumentActivity) fragmentActivityRequireActivity).onBackPressed();
        }
        return true;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.fragment_transaction_processing_bottom_sheet;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        initUI();
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public boolean isBottomSheetCancelable() {
        return false;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public boolean isHideable() {
        return false;
    }

    @Override // com.google.android.material.bottomsheet.RFQ3AA8, androidx.appcompat.app.Gyx10a, androidx.fragment.app.VVpVRy
    public Dialog onCreateDialog(Bundle savedInstanceState) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: net.one97.paytm.nativesdk.transcation.view.MY3jR
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i10, KeyEvent keyEvent) {
                return TransactionProcessingBottomSheet.onCreateDialog$lambda$1$lambda$0(this.njNibPNp, dialogInterface, i10, keyEvent);
            }
        });
        return dialogOnCreateDialog;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentTransactionProcessingBottomSheetBinding fragmentTransactionProcessingBottomSheetBindingInflate = FragmentTransactionProcessingBottomSheetBinding.inflate(inflater, container, false);
        this.binding = fragmentTransactionProcessingBottomSheetBindingInflate;
        if (fragmentTransactionProcessingBottomSheetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            fragmentTransactionProcessingBottomSheetBindingInflate = null;
        }
        setMView(fragmentTransactionProcessingBottomSheetBindingInflate.getRoot());
        return getMView();
    }
}
