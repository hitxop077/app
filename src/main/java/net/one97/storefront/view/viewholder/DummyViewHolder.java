package net.one97.storefront.view.viewholder;

import android.view.View;
import net.one97.storefront.R;
import net.one97.storefront.modal.ratingreview.IRatingReviewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public class DummyViewHolder extends BaseRatingViewHolder {
    public static final int VIEW_TYPE = 105;
    private View root;

    public DummyViewHolder(androidx.databinding.VI3TfJlk vI3TfJlk) {
        super(vI3TfJlk);
        this.root = vI3TfJlk.getRoot().findViewById(R.id.root);
    }

    public static int getLayout() {
        return R.layout.sf_item_reviews;
    }

    @Override // net.one97.storefront.view.viewholder.BaseRatingViewHolder
    public void doBinding(IRatingReviewModel iRatingReviewModel) {
        this.root.setVisibility(4);
    }
}
