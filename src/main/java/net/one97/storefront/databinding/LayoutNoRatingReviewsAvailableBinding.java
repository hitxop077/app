package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;
import net.one97.storefront.sfbaseviews.SFBaseImageView;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class LayoutNoRatingReviewsAvailableBinding extends VI3TfJlk {
    public final SFBaseImageView imgNoRating;
    public final LinearLayout noRatingView;
    public final TextView noReviews;

    public LayoutNoRatingReviewsAvailableBinding(Object obj, View view, int i10, SFBaseImageView sFBaseImageView, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i10);
        this.imgNoRating = sFBaseImageView;
        this.noRatingView = linearLayout;
        this.noReviews = textView;
    }

    public static LayoutNoRatingReviewsAvailableBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static LayoutNoRatingReviewsAvailableBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static LayoutNoRatingReviewsAvailableBinding bind(View view, Object obj) {
        return (LayoutNoRatingReviewsAvailableBinding) VI3TfJlk.bind(obj, view, R.layout.layout_no_rating_reviews_available);
    }

    @Deprecated
    public static LayoutNoRatingReviewsAvailableBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (LayoutNoRatingReviewsAvailableBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_no_rating_reviews_available, viewGroup, z10, obj);
    }

    public static LayoutNoRatingReviewsAvailableBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static LayoutNoRatingReviewsAvailableBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (LayoutNoRatingReviewsAvailableBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.layout_no_rating_reviews_available, null, false, obj);
    }
}
