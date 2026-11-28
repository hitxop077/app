package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.modal.sfcommon.CJRRatingReview;
import net.one97.storefront.sfbaseviews.SFBaseImageView;
import net.one97.storefront.view.fragment.WriteAReviewBottomSheet;
import net.one97.storefront.view.viewmodel.StoreRatingViewModel;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FragmentReviewBinding extends VI3TfJlk {
    public final SFBaseImageView closeButton;
    public final EditText comment;
    public final TextView header;
    protected WriteAReviewBottomSheet mFragment;
    protected CJRRatingReview mRatingModel;
    protected StoreRatingViewModel mViewModel;
    public final RatingBar rating;

    public FragmentReviewBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, EditText editText, TextView textView, RatingBar ratingBar) {
        super(obj, view, i10);
        this.closeButton = sFBaseImageView;
        this.comment = editText;
        this.header = textView;
        this.rating = ratingBar;
    }

    public static FragmentReviewBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static FragmentReviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    public WriteAReviewBottomSheet getFragment() {
        return this.mFragment;
    }

    public CJRRatingReview getRatingModel() {
        return this.mRatingModel;
    }

    public StoreRatingViewModel getViewModel() {
        return this.mViewModel;
    }

    public abstract void setFragment(WriteAReviewBottomSheet writeAReviewBottomSheet);

    public abstract void setRatingModel(CJRRatingReview cJRRatingReview);

    public abstract void setViewModel(StoreRatingViewModel storeRatingViewModel);

    @Deprecated
    public static FragmentReviewBinding bind(View view, Object obj) {
        return (FragmentReviewBinding) VI3TfJlk.bind(obj, view, R.layout.fragment_review);
    }

    @Deprecated
    public static FragmentReviewBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (FragmentReviewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_review, viewGroup, z10, obj);
    }

    public static FragmentReviewBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static FragmentReviewBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (FragmentReviewBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.fragment_review, null, false, obj);
    }
}
