package net.one97.storefront.view.viewholder;

import android.widget.ImageView;
import android.widget.TextView;
import net.one97.storefront.R;
import net.one97.storefront.modal.ratingreview.IRatingReviewModel;
import net.one97.storefront.utils.ImageUtility;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class NoRatingVH extends BaseRatingViewHolder {
    public static final int VIEW_TYPE = 103;
    TextView noReview;

    public NoRatingVH(androidx.databinding.VI3TfJlk vI3TfJlk) {
        super(vI3TfJlk);
        this.noReview = (TextView) vI3TfJlk.getRoot().findViewById(R.id.no_reviews);
        ImageUtility.loadDrawableAsync((ImageView) vI3TfJlk.getRoot().findViewById(R.id.img_no_rating), vI3TfJlk.getRoot().getContext(), R.drawable.sf_ic_no_review);
    }

    public static int getLayout() {
        return R.layout.layout_no_rating_reviews_available;
    }

    @Override // net.one97.storefront.view.viewholder.BaseRatingViewHolder
    public void doBinding(IRatingReviewModel iRatingReviewModel) {
        if (this.noReview == null || getAdapterPosition() != 1) {
            return;
        }
        this.noReview.setText("No Reviews");
    }
}
