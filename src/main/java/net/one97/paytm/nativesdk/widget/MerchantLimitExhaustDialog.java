package net.one97.paytm.nativesdk.widget;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.OnSuccessListener;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.SDKUtility;
import net.one97.paytm.nativesdk.databinding.MerchantLimitExhaustDialogBinding;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;
import net.one97.paytm.nativesdk.paymethods.datasource.NativeSDKRepository;
import p021ai.protectt.app.security.attestation.RkpDetection;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\tH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/widget/MerchantLimitExhaustDialog;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "binding", "Lnet/one97/paytm/nativesdk/databinding/MerchantLimitExhaustDialogBinding;", "getLayoutId", "", "initView", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "isHideable", "", "isBottomSheetCancelable", "cancelOrder", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class MerchantLimitExhaustDialog extends BaseBottomSheetDialogFragment {
    public static final String TAG = "MerchantLimitExhaustDialog";
    private MerchantLimitExhaustDialogBinding binding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/widget/MerchantLimitExhaustDialog$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "getInstance", "Lnet/one97/paytm/nativesdk/widget/MerchantLimitExhaustDialog;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final MerchantLimitExhaustDialog getInstance() {
            return new MerchantLimitExhaustDialog();
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void cancelOrder() {
        NativeSDKRepository.INSTANCE.getInstance().notifyServerAboutCloseOrder(getContext(), new OnSuccessListener() { // from class: net.one97.paytm.nativesdk.widget.AAnYcst
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                MerchantLimitExhaustDialog.cancelOrder$lambda$1(this.eszJ2B0a, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void cancelOrder$lambda$1(MerchantLimitExhaustDialog merchantLimitExhaustDialog, Object obj) {
        SDKUtility.onTransactionDialogDismiss(merchantLimitExhaustDialog.getContext());
        merchantLimitExhaustDialog.dismissAllowingStateLoss();
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.merchant_limit_exhaust_dialog;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        MerchantLimitExhaustDialogBinding merchantLimitExhaustDialogBinding = this.binding;
        if (merchantLimitExhaustDialogBinding != null) {
            if (merchantLimitExhaustDialogBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                merchantLimitExhaustDialogBinding = null;
            }
            merchantLimitExhaustDialogBinding.tvOkGotIt.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.widget.MY3jR
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    this.njNibPNp.cancelOrder();
                }
            });
        }
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public boolean isBottomSheetCancelable() {
        return false;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public boolean isHideable() {
        return false;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        MerchantLimitExhaustDialogBinding merchantLimitExhaustDialogBindingInflate = MerchantLimitExhaustDialogBinding.inflate(inflater);
        this.binding = merchantLimitExhaustDialogBindingInflate;
        if (merchantLimitExhaustDialogBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            merchantLimitExhaustDialogBindingInflate = null;
        }
        setMView(merchantLimitExhaustDialogBindingInflate.getRoot());
        return getMView();
    }
}
