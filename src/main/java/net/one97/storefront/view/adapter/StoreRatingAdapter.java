package net.one97.storefront.view.adapter;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.databinding.ObservableDouble;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import net.one97.storefront.common.RedirectorModel;
import net.one97.storefront.modal.ratingreview.CJRReviews;
import net.one97.storefront.modal.ratingreview.IRatingReviewModel;
import net.one97.storefront.modal.sfcommon.CJRRatingReview;
import net.one97.storefront.view.viewholder.BaseRatingViewHolder;
import net.one97.storefront.view.viewholder.DummyViewHolder;
import net.one97.storefront.view.viewholder.NoRatingVH;
import net.one97.storefront.view.viewholder.RatingVH;
import net.one97.storefront.view.viewholder.ReviewVH;
import net.one97.storefront.view.viewmodel.StoreRatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class StoreRatingAdapter extends RecyclerView.GU39Hcg {
    private List<IRatingReviewModel> reviews;
    private StoreRatingViewModel storeRatingViewModel;

    public StoreRatingAdapter(StoreRatingViewModel storeRatingViewModel) {
        this.storeRatingViewModel = storeRatingViewModel;
    }

    private int getLayout(int i10) {
        if (i10 == 100) {
            return RatingVH.getLayout();
        }
        if (i10 != 101) {
            return i10 != 105 ? NoRatingVH.getLayout() : DummyViewHolder.getLayout();
        }
        return ReviewVH.getLayout();
    }

    private BaseRatingViewHolder getViewHolder(int i10, androidx.databinding.VI3TfJlk vI3TfJlk) {
        if (i10 == 100) {
            return new RatingVH(vI3TfJlk, this);
        }
        if (i10 != 101) {
            return i10 != 105 ? new NoRatingVH(vI3TfJlk) : new DummyViewHolder(vI3TfJlk);
        }
        return new ReviewVH(vI3TfJlk, this);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemCount() {
        List<IRatingReviewModel> list = this.reviews;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public int getItemViewType(int i10) {
        return this.reviews.get(i10).getViewType();
    }

    public ObservableDouble getStoreRating() {
        return this.storeRatingViewModel.getRatingValue();
    }

    public void redirect(RedirectorModel redirectorModel, IRatingReviewModel iRatingReviewModel) {
        if (redirectorModel == null) {
            return;
        }
        if (redirectorModel.getRequest() == 1001) {
            this.storeRatingViewModel.openReviewScreen((CJRRatingReview) iRatingReviewModel);
        } else if (redirectorModel.getRequest() == 1002) {
            this.storeRatingViewModel.hitAPIForRatingReview((CJRRatingReview) iRatingReviewModel, redirectorModel);
        } else if (redirectorModel.getRequest() == 1003) {
            this.storeRatingViewModel.reportReview(redirectorModel);
        }
    }

    public void updateList(List<IRatingReviewModel> list) {
        this.reviews = list;
        notifyDataSetChanged();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public void onBindViewHolder(BaseRatingViewHolder baseRatingViewHolder, int i10) {
        IRatingReviewModel iRatingReviewModel = this.reviews.get(i10);
        if (iRatingReviewModel instanceof CJRReviews) {
            iRatingReviewModel.setLastItem(i10 == getItemCount() + (-2));
        }
        baseRatingViewHolder.bind(iRatingReviewModel);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.GU39Hcg
    public BaseRatingViewHolder onCreateViewHolder(ViewGroup viewGroup, int i10) {
        return getViewHolder(i10, androidx.databinding.W7Cnq5.oZ7qYn(LayoutInflater.from(viewGroup.getContext()), getLayout(i10), viewGroup, false));
    }
}
