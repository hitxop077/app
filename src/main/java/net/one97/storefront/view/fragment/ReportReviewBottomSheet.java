package net.one97.storefront.view.fragment;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.KpPYc30;
import net.one97.storefront.R;
import net.one97.storefront.databinding.FragmentReportBinding;
import net.one97.storefront.modal.ratingreview.CJRReviews;
import net.one97.storefront.view.viewmodel.BaseViewModel;
import net.one97.storefront.view.viewmodel.StoreRatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ReportReviewBottomSheet extends p562sd.W7Cnq5 {
    StoreRatingViewModel viewModel;

    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.review_sheet_bottom_sheet);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        if (getActivity() != null) {
            this.viewModel = (StoreRatingViewModel) new KpPYc30(getActivity()).eszJ2B0a(StoreRatingViewModel.class);
        }
        FragmentReportBinding fragmentReportBinding = (FragmentReportBinding) androidx.databinding.W7Cnq5.oZ7qYn(layoutInflater, R.layout.fragment_report, viewGroup, false);
        fragmentReportBinding.setFragment(this);
        fragmentReportBinding.setViewModel(this.viewModel);
        return fragmentReportBinding.getRoot();
    }

    @Override // androidx.fragment.app.VVpVRy, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        this.viewModel.getShowReviewSuccess().set(0);
    }

    public void onReportClick() {
        if (getArguments() == null || getActivity() == null) {
            return;
        }
        if (this.viewModel.getShowReviewSuccess().get() != 0) {
            dismiss();
        } else {
            this.viewModel.reportReview((CJRReviews) getArguments().getSerializable(BaseViewModel.KEY_REVIEW_MODEL));
        }
    }
}
