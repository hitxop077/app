package net.one97.paytm.nativesdk.instruments.debitCreditcard.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.databinding.BioAuthBottomSheetBinding;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0002\u0015\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH\u0016J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0010\u0010\u0014\u001a\u00020\u00132\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/BioAuthBottomSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "binding", "Lnet/one97/paytm/nativesdk/databinding/BioAuthBottomSheetBinding;", "listener", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/BioAuthBottomSheet$IBioAuthBottomSheetListener;", "getLayoutId", "", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "initView", "", "setListener", "IBioAuthBottomSheetListener", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class BioAuthBottomSheet extends BaseBottomSheetDialogFragment {
    private BioAuthBottomSheetBinding binding;
    private IBioAuthBottomSheetListener listener;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0007¨\u0006\u0006"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/BioAuthBottomSheet$Companion;", "", "<init>", "()V", "newInstance", "Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/BioAuthBottomSheet;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final BioAuthBottomSheet newInstance() {
            return new BioAuthBottomSheet();
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0004À\u0006\u0001"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/debitCreditcard/view/BioAuthBottomSheet$IBioAuthBottomSheetListener;", "", "onGotIt", "", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public interface IBioAuthBottomSheetListener {
        void onGotIt();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$0(BioAuthBottomSheet bioAuthBottomSheet, View view) {
        IBioAuthBottomSheetListener iBioAuthBottomSheetListener = bioAuthBottomSheet.listener;
        if (iBioAuthBottomSheetListener != null) {
            iBioAuthBottomSheetListener.onGotIt();
        }
        bioAuthBottomSheet.dismissAllowingStateLoss();
    }

    @JvmStatic
    public static final BioAuthBottomSheet newInstance() {
        return INSTANCE.newInstance();
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.bio_auth_bottom_sheet;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        BioAuthBottomSheetBinding bioAuthBottomSheetBinding = this.binding;
        if (bioAuthBottomSheetBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bioAuthBottomSheetBinding = null;
        }
        bioAuthBottomSheetBinding.btnBioAuthGotIt.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.debitCreditcard.view.LNd998w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BioAuthBottomSheet.initView$lambda$0(this.njNibPNp, view);
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        BioAuthBottomSheetBinding bioAuthBottomSheetBindingInflate = BioAuthBottomSheetBinding.inflate(inflater, container, false);
        this.binding = bioAuthBottomSheetBindingInflate;
        if (bioAuthBottomSheetBindingInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            bioAuthBottomSheetBindingInflate = null;
        }
        setMView(bioAuthBottomSheetBindingInflate.getRoot());
        return getMView();
    }

    public final void setListener(IBioAuthBottomSheetListener listener) {
        this.listener = listener;
    }
}
