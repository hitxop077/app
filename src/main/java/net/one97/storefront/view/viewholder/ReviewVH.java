package net.one97.storefront.view.viewholder;

import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.common.RedirectorModel;
import net.one97.storefront.modal.ratingreview.CJRReviews;
import net.one97.storefront.modal.ratingreview.IRatingReviewModel;
import net.one97.storefront.view.adapter.StoreRatingAdapter;
import net.one97.storefront.view.viewmodel.ReviewVHViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class ReviewVH extends BaseRatingViewHolder {
    public static final int VIEW_TYPE = 101;
    private ReviewVHViewModel viewModel;

    public ReviewVH(androidx.databinding.VI3TfJlk vI3TfJlk, final StoreRatingAdapter storeRatingAdapter) {
        super(vI3TfJlk);
        ReviewVHViewModel reviewVHViewModel = new ReviewVHViewModel();
        this.viewModel = reviewVHViewModel;
        if (reviewVHViewModel.getRedirect() != null) {
            this.viewModel.getRedirect().addOnPropertyChangedCallback(new androidx.databinding.HicDZW.MY3jR() { // from class: net.one97.storefront.view.viewholder.ReviewVH.1
                @Override // androidx.databinding.HicDZW.MY3jR
                public void onPropertyChanged(androidx.databinding.HicDZW hicDZW, int i10) {
                    storeRatingAdapter.redirect((RedirectorModel) ((androidx.databinding.JQAVH) hicDZW).get(), null);
                }
            });
        }
        this.viewBinding.setVariable(BR.viewModel, this.viewModel);
        this.viewBinding.executePendingBindings();
    }

    public static int getLayout() {
        return R.layout.sf_item_reviews;
    }

    @Override // net.one97.storefront.view.viewholder.BaseRatingViewHolder
    public void doBinding(IRatingReviewModel iRatingReviewModel) {
        this.viewModel.setReviewModel((CJRReviews) iRatingReviewModel);
    }
}
