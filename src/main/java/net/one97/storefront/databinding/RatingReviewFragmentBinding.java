package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.view.adapter.StoreRatingAdapter;
import net.one97.storefront.view.viewmodel.StoreRatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class RatingReviewFragmentBinding extends VI3TfJlk {
    protected StoreRatingAdapter mAdapter;
    protected StoreRatingViewModel mModel;

    public RatingReviewFragmentBinding(Object obj, View view, int i10) {
        super(obj, view, i10);
    }

    public static RatingReviewFragmentBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static RatingReviewFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public StoreRatingAdapter getAdapter() {
        return this.mAdapter;
    }

    public StoreRatingViewModel getModel() {
        return this.mModel;
    }

    public abstract void setAdapter(StoreRatingAdapter storeRatingAdapter);

    public abstract void setModel(StoreRatingViewModel storeRatingViewModel);

    @Deprecated
    public static RatingReviewFragmentBinding bind(View view, Object obj) {
        return (RatingReviewFragmentBinding) VI3TfJlk.bind(obj, view, R.layout.rating_review_fragment);
    }

    @Deprecated
    public static RatingReviewFragmentBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (RatingReviewFragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.rating_review_fragment, viewGroup, z10, obj);
    }

    public static RatingReviewFragmentBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static RatingReviewFragmentBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (RatingReviewFragmentBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.rating_review_fragment, null, false, obj);
    }
}
