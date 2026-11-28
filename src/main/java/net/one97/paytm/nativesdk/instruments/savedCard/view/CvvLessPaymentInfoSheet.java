package net.one97.paytm.nativesdk.instruments.savedCard.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.databinding.CvvLessPaymentInfoLayoutBinding;
import net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J&\u0010\n\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0017"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/savedCard/view/CvvLessPaymentInfoSheet;", "Lnet/one97/paytm/nativesdk/orflow/BaseBottomSheetDialogFragment;", "<init>", "()V", "cvvLessPaymentInfoSheetbinding", "Lnet/one97/paytm/nativesdk/databinding/CvvLessPaymentInfoLayoutBinding;", "getCvvLessPaymentInfoSheetbinding", "()Lnet/one97/paytm/nativesdk/databinding/CvvLessPaymentInfoLayoutBinding;", "setCvvLessPaymentInfoSheetbinding", "(Lnet/one97/paytm/nativesdk/databinding/CvvLessPaymentInfoLayoutBinding;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "getLayoutId", "", "initView", "", "Companion", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class CvvLessPaymentInfoSheet extends BaseBottomSheetDialogFragment {
    private static CvvLessPaymentInfoSheet cvvLessPaymentInfoSheet;
    public CvvLessPaymentInfoLayoutBinding cvvLessPaymentInfoSheetbinding;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* JADX INFO: compiled from: Obfuscated */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\n\u001a\u0004\u0018\u00010\u0005H\u0007R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lnet/one97/paytm/nativesdk/instruments/savedCard/view/CvvLessPaymentInfoSheet$Companion;", "", "<init>", "()V", "cvvLessPaymentInfoSheet", "Lnet/one97/paytm/nativesdk/instruments/savedCard/view/CvvLessPaymentInfoSheet;", "getCvvLessPaymentInfoSheet", "()Lnet/one97/paytm/nativesdk/instruments/savedCard/view/CvvLessPaymentInfoSheet;", "setCvvLessPaymentInfoSheet", "(Lnet/one97/paytm/nativesdk/instruments/savedCard/view/CvvLessPaymentInfoSheet;)V", "getInstance", "nativesdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final CvvLessPaymentInfoSheet getCvvLessPaymentInfoSheet() {
            return CvvLessPaymentInfoSheet.cvvLessPaymentInfoSheet;
        }

        @JvmStatic
        public final CvvLessPaymentInfoSheet getInstance() {
            setCvvLessPaymentInfoSheet(new CvvLessPaymentInfoSheet());
            return getCvvLessPaymentInfoSheet();
        }

        public final void setCvvLessPaymentInfoSheet(CvvLessPaymentInfoSheet cvvLessPaymentInfoSheet) {
            CvvLessPaymentInfoSheet.cvvLessPaymentInfoSheet = cvvLessPaymentInfoSheet;
        }

        private Companion() {
        }
    }

    @JvmStatic
    public static final CvvLessPaymentInfoSheet getInstance() {
        return INSTANCE.getInstance();
    }

    public final CvvLessPaymentInfoLayoutBinding getCvvLessPaymentInfoSheetbinding() {
        CvvLessPaymentInfoLayoutBinding cvvLessPaymentInfoLayoutBinding = this.cvvLessPaymentInfoSheetbinding;
        if (cvvLessPaymentInfoLayoutBinding != null) {
            return cvvLessPaymentInfoLayoutBinding;
        }
        Intrinsics.throwUninitializedPropertyAccessException("cvvLessPaymentInfoSheetbinding");
        return null;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public int getLayoutId() {
        return R.layout.cvv_less_payment_info_layout;
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment
    public void initView() {
        getCvvLessPaymentInfoSheetbinding().ivCvvLessCross.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.instruments.savedCard.view.AAnYcst
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.njNibPNp.dismissAllowingStateLoss();
            }
        });
    }

    @Override // net.one97.paytm.nativesdk.orflow.BaseBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        setCvvLessPaymentInfoSheetbinding(CvvLessPaymentInfoLayoutBinding.inflate(inflater));
        setMView(getCvvLessPaymentInfoSheetbinding().getRoot());
        return getMView();
    }

    public final void setCvvLessPaymentInfoSheetbinding(CvvLessPaymentInfoLayoutBinding cvvLessPaymentInfoLayoutBinding) {
        Intrinsics.checkNotNullParameter(cvvLessPaymentInfoLayoutBinding, "<set-?>");
        this.cvvLessPaymentInfoSheetbinding = cvvLessPaymentInfoLayoutBinding;
    }
}
