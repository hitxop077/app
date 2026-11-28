package net.one97.storefront.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RatingBar;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.databinding.VI3TfJlk;
import androidx.databinding.W7Cnq5;
import net.one97.storefront.R;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AppRatingStarBinding extends VI3TfJlk {
    public final RatingBar appRatingBar;
    public final AppCompatImageButton buttonCross;
    public final AppCompatTextView tvLoveUsingPaytm;
    public final AppCompatTextView tvReview;

    public AppRatingStarBinding(Object obj, View view, int i10, RatingBar ratingBar, AppCompatImageButton appCompatImageButton, AppCompatTextView appCompatTextView, AppCompatTextView appCompatTextView2) {
        super(obj, view, i10);
        this.appRatingBar = ratingBar;
        this.buttonCross = appCompatImageButton;
        this.tvLoveUsingPaytm = appCompatTextView;
        this.tvReview = appCompatTextView2;
    }

    public static AppRatingStarBinding bind(View view) {
        W7Cnq5.dUI84();
        return bind(view, null);
    }

    public static AppRatingStarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, viewGroup, z10, null);
    }

    @Deprecated
    public static AppRatingStarBinding bind(View view, Object obj) {
        return (AppRatingStarBinding) VI3TfJlk.bind(obj, view, R.layout.app_rating_star);
    }

    @Deprecated
    public static AppRatingStarBinding inflate(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10, Object obj) {
        return (AppRatingStarBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.app_rating_star, viewGroup, z10, obj);
    }

    public static AppRatingStarBinding inflate(LayoutInflater layoutInflater) {
        W7Cnq5.dUI84();
        return inflate(layoutInflater, null);
    }

    @Deprecated
    public static AppRatingStarBinding inflate(LayoutInflater layoutInflater, Object obj) {
        return (AppRatingStarBinding) VI3TfJlk.inflateInternal(layoutInflater, R.layout.app_rating_star, null, false, obj);
    }
}
