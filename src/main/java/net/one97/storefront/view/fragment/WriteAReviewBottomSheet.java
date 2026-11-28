package net.one97.storefront.view.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.KpPYc30;
import net.one97.storefront.R;
import net.one97.storefront.databinding.FragmentReviewBinding;
import net.one97.storefront.modal.sfcommon.CJRRatingReview;
import net.one97.storefront.view.viewmodel.BaseViewModel;
import net.one97.storefront.view.viewmodel.StoreRatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class WriteAReviewBottomSheet extends p562sd.W7Cnq5 {
    @Override // androidx.fragment.app.VVpVRy, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.review_sheet_bottom_sheet);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        super.onCreateView(layoutInflater, viewGroup, bundle);
        FragmentReviewBinding fragmentReviewBinding = (FragmentReviewBinding) androidx.databinding.W7Cnq5.oZ7qYn(layoutInflater, R.layout.fragment_review, viewGroup, false);
        fragmentReviewBinding.setViewModel((StoreRatingViewModel) new KpPYc30(getActivity()).eszJ2B0a(StoreRatingViewModel.class));
        fragmentReviewBinding.setFragment(this);
        if (getArguments() != null) {
            fragmentReviewBinding.setRatingModel((CJRRatingReview) getArguments().getSerializable(BaseViewModel.KEY_RATING_MODEL));
        }
        if (getDialog() != null && getDialog().getWindow() != null) {
            getDialog().getWindow().setSoftInputMode(20);
        }
        return fragmentReviewBinding.getRoot();
    }
}
