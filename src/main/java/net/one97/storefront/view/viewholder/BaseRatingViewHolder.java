package net.one97.storefront.view.viewholder;

import androidx.recyclerview.widget.RecyclerView;
import net.one97.storefront.modal.ratingreview.IRatingReviewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class BaseRatingViewHolder extends RecyclerView.GMtmhHQ {
    androidx.databinding.VI3TfJlk viewBinding;

    public BaseRatingViewHolder(androidx.databinding.VI3TfJlk vI3TfJlk) {
        super(vI3TfJlk.getRoot());
        this.viewBinding = vI3TfJlk;
    }

    public final void bind(IRatingReviewModel iRatingReviewModel) {
        doBinding(iRatingReviewModel);
        this.viewBinding.executePendingBindings();
    }

    public abstract void doBinding(IRatingReviewModel iRatingReviewModel);
}
