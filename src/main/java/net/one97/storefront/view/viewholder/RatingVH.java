package net.one97.storefront.view.viewholder;

import net.one97.storefront.BR;
import net.one97.storefront.R;
import net.one97.storefront.common.RedirectorModel;
import net.one97.storefront.modal.ratingreview.IRatingReviewModel;
import net.one97.storefront.modal.sfcommon.CJRRatingReview;
import net.one97.storefront.view.adapter.StoreRatingAdapter;
import net.one97.storefront.view.viewmodel.RatingVHViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class RatingVH extends BaseRatingViewHolder {
    public static final int VIEW_TYPE = 100;
    private RatingVHViewModel viewModel;

    public RatingVH(androidx.databinding.VI3TfJlk vI3TfJlk, final StoreRatingAdapter storeRatingAdapter) {
        super(vI3TfJlk);
        RatingVHViewModel ratingVHViewModel = new RatingVHViewModel(storeRatingAdapter.getStoreRating());
        this.viewModel = ratingVHViewModel;
        if (ratingVHViewModel.getRedirect() != null) {
            this.viewModel.getRedirect().addOnPropertyChangedCallback(new androidx.databinding.HicDZW.MY3jR() { // from class: net.one97.storefront.view.viewholder.RatingVH.1
                @Override // androidx.databinding.HicDZW.MY3jR
                public void onPropertyChanged(androidx.databinding.HicDZW hicDZW, int i10) {
                    storeRatingAdapter.redirect((RedirectorModel) ((androidx.databinding.JQAVH) hicDZW).get(), RatingVH.this.viewModel.getRatingReview());
                }
            });
        }
        this.viewBinding.setVariable(BR.viewModel, this.viewModel);
        this.viewBinding.executePendingBindings();
    }

    public static int getLayout() {
        return R.layout.item_rating;
    }

    @Override // net.one97.storefront.view.viewholder.BaseRatingViewHolder
    public void doBinding(IRatingReviewModel iRatingReviewModel) {
        this.viewModel.setRatingReview((CJRRatingReview) iRatingReviewModel);
    }
}
