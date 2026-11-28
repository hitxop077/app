package net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.Utils.LogUtility;
import net.one97.paytm.nativesdk.databinding.FragmentDcEmiKnowMoreBinding;
import net.one97.storefront.utils.SFConstants;
import p021ai.protectt.app.security.attestation.RkpDetection;
import p562sd.W7Cnq5;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J-\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001a\u00020\u00128\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/ui/DCEmiDetailsFragment;", "Lsd/W7Cnq5;", "<init>", "()V", "", "closeBottomSheet", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", SFConstants.VIEW, "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lnet/one97/paytm/nativesdk/databinding/FragmentDcEmiKnowMoreBinding;", "viewBinding", "Lnet/one97/paytm/nativesdk/databinding/FragmentDcEmiKnowMoreBinding;", "getViewBinding", "()Lnet/one97/paytm/nativesdk/databinding/FragmentDcEmiKnowMoreBinding;", "setViewBinding", "(Lnet/one97/paytm/nativesdk/databinding/FragmentDcEmiKnowMoreBinding;)V", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DCEmiDetailsFragment extends W7Cnq5 {
    private static final String TAG = "DCEmiDetailsFragment";
    public FragmentDcEmiKnowMoreBinding viewBinding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/ui/DCEmiDetailsFragment$Companion;", "", "<init>", "()V", RkpDetection.RKP_TAG, "", "newInstance", "Lnet/one97/paytm/nativesdk/emi/mobilenumbereligibilitycheck/ui/DCEmiDetailsFragment;", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final DCEmiDetailsFragment newInstance() {
            return new DCEmiDetailsFragment(null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ DCEmiDetailsFragment(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void closeBottomSheet() {
        try {
            dismiss();
        } catch (Exception e10) {
            LogUtility.printStackTrace(TAG, e10);
        }
    }

    public final FragmentDcEmiKnowMoreBinding getViewBinding() {
        FragmentDcEmiKnowMoreBinding fragmentDcEmiKnowMoreBinding = this.viewBinding;
        if (fragmentDcEmiKnowMoreBinding != null) {
            return fragmentDcEmiKnowMoreBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setViewBinding(FragmentDcEmiKnowMoreBinding.inflate(inflater, container, false));
        setCancelable(false);
        return getViewBinding().getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        getViewBinding().btnOkay.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui.MY3jR
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.closeBottomSheet();
            }
        });
        getViewBinding().imgCancel.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.emi.mobilenumbereligibilitycheck.ui.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                this.njNibPNp.closeBottomSheet();
            }
        });
        getViewBinding().tvDcEmiPoints.setText(Html.fromHtml(getString(R.string.pg_dc_emi_bullated_points), 0));
    }

    public final void setViewBinding(FragmentDcEmiKnowMoreBinding fragmentDcEmiKnowMoreBinding) {
        Intrinsics.checkNotNullParameter(fragmentDcEmiKnowMoreBinding, "<set-?>");
        this.viewBinding = fragmentDcEmiKnowMoreBinding;
    }

    private DCEmiDetailsFragment() {
    }
}
