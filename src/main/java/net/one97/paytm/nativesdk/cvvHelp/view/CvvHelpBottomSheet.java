package net.one97.paytm.nativesdk.cvvHelp.view;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.W7Cnq5;
import net.one97.paytm.nativesdk.R;
import net.one97.paytm.nativesdk.common.view.fragment.CustomBottomSheetDialogFragment;
import net.one97.paytm.nativesdk.cvvHelp.model.CvvHelpModel;
import net.one97.paytm.nativesdk.cvvHelp.utils.CvvHelpCard;
import net.one97.paytm.nativesdk.databinding.CvvHelpLayoutBinding;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes13.dex */
public class CvvHelpBottomSheet extends CustomBottomSheetDialogFragment {
    private CvvHelpLayoutBinding binding;
    private CvvHelpCard cvvHelpCard;

    /* JADX INFO: renamed from: net.one97.paytm.nativesdk.cvvHelp.view.CvvHelpBottomSheet$2, reason: invalid class name */
    /* JADX INFO: compiled from: Obfuscated */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$net$one97$paytm$nativesdk$cvvHelp$utils$CvvHelpCard;

        static {
            int[] iArr = new int[CvvHelpCard.values().length];
            $SwitchMap$net$one97$paytm$nativesdk$cvvHelp$utils$CvvHelpCard = iArr;
            try {
                iArr[CvvHelpCard.NON_AMEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$net$one97$paytm$nativesdk$cvvHelp$utils$CvvHelpCard[CvvHelpCard.AMEX.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static CvvHelpBottomSheet getInstance(CvvHelpCard cvvHelpCard) {
        CvvHelpBottomSheet cvvHelpBottomSheet = new CvvHelpBottomSheet();
        cvvHelpBottomSheet.cvvHelpCard = cvvHelpCard;
        return cvvHelpBottomSheet;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.binding = (CvvHelpLayoutBinding) W7Cnq5.oZ7qYn(layoutInflater, R.layout.cvv_help_layout, viewGroup, false);
        int i10 = AnonymousClass2.$SwitchMap$net$one97$paytm$nativesdk$cvvHelp$utils$CvvHelpCard[this.cvvHelpCard.ordinal()];
        if (i10 == 1) {
            this.binding.setCvvHelpModel(new CvvHelpModel(getContext().getResources().getString(R.string.pg_native_what_is_cvv), getContext().getResources().getString(R.string.pg_native_three_digit), Boolean.FALSE));
        } else if (i10 == 2) {
            this.binding.setCvvHelpModel(new CvvHelpModel(getContext().getResources().getString(R.string.pg_native_what_is_cvv), getContext().getResources().getString(R.string.pg_native_four_digit), Boolean.TRUE));
        }
        return this.binding.getRoot();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        this.binding.btnProceed.setOnClickListener(new View.OnClickListener() { // from class: net.one97.paytm.nativesdk.cvvHelp.view.CvvHelpBottomSheet.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                CvvHelpBottomSheet.this.dismissAllowingStateLoss();
            }
        });
    }
}
